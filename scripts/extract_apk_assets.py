#!/usr/bin/env python3
"""Extract native libs and other missing build inputs from the original APK."""

from __future__ import annotations

import argparse
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JNI_LIBS = ROOT / "app" / "src" / "main" / "jniLibs"
ASSETS = ROOT / "app" / "src" / "main" / "assets"


def find_apk(explicit: Path | None) -> Path | None:
    if explicit and explicit.is_file():
        return explicit
    for directory in (ROOT / "original", ROOT):
        matches = sorted(directory.glob("*.apk"), key=lambda p: p.stat().st_mtime, reverse=True)
        if matches:
            return matches[0]
    return None


def extract(apk_path: Path, jni: bool, assets: bool) -> None:
    with zipfile.ZipFile(apk_path) as apk:
        if jni:
            for name in apk.namelist():
                if not name.startswith("lib/") or not name.endswith(".so"):
                    continue
                _, abi, filename = name.split("/", 2)
                target = JNI_LIBS / abi / filename
                target.parent.mkdir(parents=True, exist_ok=True)
                target.write_bytes(apk.read(name))
                print(f"Extracted {target.relative_to(ROOT)}")

        if assets:
            prefix = "assets/"
            for name in apk.namelist():
                if not name.startswith(prefix) or name.endswith("/"):
                    continue
                rel = name[len(prefix) :]
                target = ASSETS / rel
                target.parent.mkdir(parents=True, exist_ok=True)
                target.write_bytes(apk.read(name))
                print(f"Extracted {target.relative_to(ROOT)}")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("apk", nargs="?", help="Path to APK")
    parser.add_argument("--jni", action="store_true", help="Extract lib/**/*.so to app/src/main/jniLibs")
    parser.add_argument("--assets", action="store_true", help="Extract assets/** to app/src/main/assets")
    args = parser.parse_args()

    if not args.jni and not args.assets:
        parser.error("Pass --jni and/or --assets")

    apk_path = find_apk(Path(args.apk).resolve() if args.apk else None)
    if not apk_path:
        print("No APK found. Put it in original/ or pass the path explicitly.")
        raise SystemExit(1)

    print(f"Using APK: {apk_path}")
    extract(apk_path, jni=args.jni, assets=args.assets)


if __name__ == "__main__":
    main()
