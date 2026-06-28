#!/usr/bin/env python3
"""Extract library versions and build artifacts from an original APK."""

from __future__ import annotations

import argparse
import json
import re
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DEFAULT_APK_DIRS = (
    ROOT / "original",
    ROOT,
)

VERSION_FILE = re.compile(r"^META-INF/(.+)\.version$")
PROPS_FILE = re.compile(r"^([a-z0-9-]+)\.properties$", re.I)
USER_AGENT = re.compile(r'userAgent\s*=\s*"([^"]+)"')
FRAMEWORK_VERSION = re.compile(r'frameworkVersion\s*=\s*"([^"]+)"')
SDK_BUILD = re.compile(r'BUILD\s*=\s*"([^"]+)"')
MIXPANEL = re.compile(r'MIXPANEL_VERSION\s*=\s*"([^"]+)"')
APPSFLYER = re.compile(r'return\s+"(\d+\.\d+\.\d+)";\s*\n\s*}\s*\n\s*public static String getCurrencyIso4217Code\(\)')
MEDIA3 = re.compile(r'VERSION\s*=\s*"(AndroidXMedia3/[^"]+)"')
GSON = re.compile(r'VERSION\s*=\s*"(\d+\.\d+\.\d+)"')


def find_apk(path: Path | None) -> Path | None:
    if path and path.is_file():
        return path
    for directory in DEFAULT_APK_DIRS:
        if not directory.is_dir():
            continue
        matches = sorted(directory.glob("*.apk"), key=lambda p: p.stat().st_mtime, reverse=True)
        if matches:
            return matches[0]
    return None


def read_dex_strings(apk: zipfile.ZipFile) -> list[str]:
    strings: list[str] = []
    for name in apk.namelist():
        if not name.startswith("classes") or not name.endswith(".dex"):
            continue
        data = apk.read(name)
        for match in re.finditer(rb"[\x20-\x7e]{4,}", data):
            text = match.group(0).decode("ascii", errors="ignore")
            if any(token in text for token in ("okhttp/", "AndroidXMedia3/", "BUILD", "frameworkVersion")):
                strings.append(text)
    return strings


def extract_from_apk(apk_path: Path) -> dict:
    result: dict = {
        "apk": str(apk_path),
        "androidx_versions": {},
        "properties": {},
        "kotlin_tooling": None,
        "app_metadata": {},
        "dex_hints": {},
        "native_libs": {},
        "billing_manifest_hint": None,
    }

    with zipfile.ZipFile(apk_path) as apk:
        for name in apk.namelist():
            if match := VERSION_FILE.match(name):
                key = match.group(1).replace("_", ".")
                value = apk.read(name).decode("utf-8", errors="replace").strip()
                result["androidx_versions"][key] = value
                continue

            base = Path(name).name
            if base == "kotlin-tooling-metadata.json":
                result["kotlin_tooling"] = json.loads(apk.read(name))
                continue

            if name == "META-INF/com/android/build/gradle/app-metadata.properties":
                for line in apk.read(name).decode("utf-8", errors="replace").splitlines():
                    if "=" in line:
                        k, v = line.split("=", 1)
                        result["app_metadata"][k.strip()] = v.strip()
                continue

            if match := PROPS_FILE.match(name):
                props: dict[str, str] = {}
                for line in apk.read(name).decode("utf-8", errors="replace").splitlines():
                    if "=" in line and not line.startswith("#"):
                        k, v = line.split("=", 1)
                        props[k.strip()] = v.strip()
                if "version" in props:
                    result["properties"][match.group(1)] = props["version"]
                continue

            if name.startswith("lib/") and name.endswith(".so"):
                abi = name.split("/")[1]
                lib = Path(name).name
                result["native_libs"].setdefault(abi, []).append(lib)

        dex_strings = read_dex_strings(apk)
        joined = "\n".join(dex_strings)
        if m := USER_AGENT.search(joined):
            result["dex_hints"]["okhttp"] = m.group(1).replace("okhttp/", "")
        if m := FRAMEWORK_VERSION.search(joined):
            result["dex_hints"]["frameworkVersion"] = m.group(1)
        if m := SDK_BUILD.search(joined):
            result["dex_hints"]["facebook_sdk"] = m.group(1)
        if m := MIXPANEL.search(joined):
            result["dex_hints"]["mixpanel"] = m.group(1)
        if m := MEDIA3.search(joined):
            result["dex_hints"]["media3"] = m.group(1).replace("AndroidXMedia3/", "")
        if m := GSON.search(joined):
            result["dex_hints"]["gson"] = m.group(1)

        try:
            manifest = apk.read("AndroidManifest.xml")
            if b"billingclient.version" in manifest:
                result["billing_manifest_hint"] = "present (binary XML; use aapt/apkanalyzer for exact value)"
        except KeyError:
            pass

    return result


def print_report(data: dict) -> None:
    print(f"APK: {data['apk']}\n")

    if data["app_metadata"]:
        print("Gradle / AGP (app-metadata.properties):")
        for k, v in sorted(data["app_metadata"].items()):
            print(f"  {k}: {v}")
        print()

    if data["kotlin_tooling"]:
        print("Kotlin tooling:")
        print(f"  buildPluginVersion: {data['kotlin_tooling'].get('buildPluginVersion')}")
        print(f"  buildSystemVersion: {data['kotlin_tooling'].get('buildSystemVersion')}")
        print()

    if data["properties"]:
        print("Root *.properties versions:")
        for k, v in sorted(data["properties"].items()):
            print(f"  {k}: {v}")
        print()

    if data["dex_hints"]:
        print("Strings found in DEX:")
        for k, v in sorted(data["dex_hints"].items()):
            print(f"  {k}: {v}")
        print()

    interesting = [
        "androidx.core_core-ktx",
        "androidx.appcompat_appcompat",
        "com.google.android.material_material",
        "androidx.fragment_fragment-ktx",
        "androidx.activity_activity-ktx",
        "androidx.lifecycle_lifecycle-runtime-ktx",
        "androidx.media3_media3-common",
        "androidx.room_room-runtime",
        "androidx.work_work-runtime-ktx",
        "kotlinx_coroutines_android",
    ]
    print("Selected AndroidX META-INF versions:")
    for key in interesting:
        if key in data["androidx_versions"]:
            print(f"  {key}: {data['androidx_versions'][key]}")
    print(f"  (... {len(data['androidx_versions'])} total .version files)")
    print()

    if data["native_libs"]:
        print("Native libraries (jniLibs to restore):")
        for abi, libs in sorted(data["native_libs"].items()):
            print(f"  {abi}: {len(libs)} .so files")
            for lib in sorted(libs)[:8]:
                print(f"    - {lib}")
            if len(libs) > 8:
                print(f"    ... and {len(libs) - 8} more")
        print()


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("apk", nargs="?", help="Path to APK (default: newest *.apk in original/ or project root)")
    parser.add_argument("--json", action="store_true", help="Print JSON instead of a human report")
    args = parser.parse_args()

    apk_path = find_apk(Path(args.apk).resolve() if args.apk else None)
    if not apk_path:
        print("No APK found.")
        print("Place the file at one of:")
        print(f"  {ROOT / 'original' / 'lolaspeak.apk'}")
        print(f"  {ROOT / 'lolaspeak.apk'}")
        print("Then run: python scripts/extract_apk_versions.py")
        raise SystemExit(1)

    data = extract_from_apk(apk_path)
    if args.json:
        print(json.dumps(data, indent=2))
    else:
        print_report(data)


if __name__ == "__main__":
    main()
