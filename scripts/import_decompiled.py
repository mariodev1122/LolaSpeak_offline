#!/usr/bin/env python3
"""Import Apktool resources and JADX sources into the LolaSpeak Android Studio project."""

from __future__ import annotations

import argparse
import re
import shutil
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
MAIN = ROOT / "app" / "src" / "main"

DEFAULT_APK_ROOT = Path(r"d:\LSH_Root\WORK\DebugApk\lolaspeak_v12.12.1_x64_xxhdpi")

RES_SKIP_NAMES = {
    "public.xml",
}

MANIFEST_STRIP_ATTRS = (
    "package",
    "android:compileSdkVersion",
    "android:compileSdkVersionCodename",
    "android:requiredSplitTypes",
    "android:splitTypes",
    "android:platformBuildVersionCode",
    "android:platformBuildVersionName",
)


def copy_tree(src: Path, dst: Path, *, skip_names: set[str] | None = None) -> int:
    skip_names = skip_names or set()
    count = 0
    if not src.is_dir():
        return 0
    for path in src.rglob("*"):
        if not path.is_file():
            continue
        if path.name in skip_names:
            continue
        rel = path.relative_to(src)
        if "databinding" in rel.parts:
            continue
        target = dst / rel
        target.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(path, target)
        count += 1
    return count


def merge_res_overlay(base_res: Path, overlay_res: Path) -> int:
    """Merge density-split drawables/mipmaps only (skip values* — library attrs dummies)."""
    count = 0
    if not overlay_res.is_dir():
        return 0
    for path in overlay_res.rglob("*"):
        if not path.is_file() or path.name in RES_SKIP_NAMES:
            continue
        rel = path.relative_to(overlay_res)
        if rel.parts and rel.parts[0].startswith("values"):
            continue
        target = base_res / rel
        target.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(path, target)
        count += 1
    return count


def clean_manifest(src: Path, dst: Path) -> None:
    text = src.read_text(encoding="utf-8")
    if 'xmlns:tools=' not in text:
        text = text.replace(
            '<manifest xmlns:android="http://schemas.android.com/apk/res/android"',
            '<manifest xmlns:android="http://schemas.android.com/apk/res/android"\n'
            '    xmlns:tools="http://schemas.android.com/tools"',
            1,
        )
    for attr in MANIFEST_STRIP_ATTRS:
        text = re.sub(rf'\s+{re.escape(attr)}="[^"]*"', "", text)
    dst.write_text(text, encoding="utf-8")


def extract_jni(apk_path: Path, jni_root: Path) -> int:
    count = 0
    with zipfile.ZipFile(apk_path) as apk:
        for name in apk.namelist():
            if not name.startswith("lib/") or not name.endswith(".so"):
                continue
            _, abi, filename = name.split("/", 2)
            target = jni_root / abi / filename
            target.parent.mkdir(parents=True, exist_ok=True)
            target.write_bytes(apk.read(name))
            count += 1
    return count


def extract_missing_drawables(apk_path: Path, res_dst: Path) -> int:
    """Copy binary drawables Apktool sometimes skips from the raw APK zip."""
    count = 0
    with zipfile.ZipFile(apk_path) as apk:
        for name in apk.namelist():
            if not name.startswith("res/drawable") or name.endswith("/"):
                continue
            filename = Path(name).name
            if not filename.startswith("notification_icon_") and filename != "tooltip_arrow_white.xml":
                continue
            target = res_dst / "drawable" / filename
            if target.exists():
                continue
            target.parent.mkdir(parents=True, exist_ok=True)
            target.write_bytes(apk.read(name))
            count += 1
    return count


def import_all(apk_root: Path, *, force: bool) -> None:
    apktool_base = apk_root / "base"
    apktool_xxhdpi = apk_root / "split_config.xxhdpi"
    jadx_sources = apk_root / "jadx" / "sources" / "com" / "lolaspeak" / "lolaspeak"
    native_apk = apk_root / "split_config.x86_64.apk"
    base_apk = apk_root / "base.apk"

    for required in (apktool_base, jadx_sources, native_apk):
        if not required.exists():
            raise SystemExit(f"Missing required input: {required}")

    res_dst = MAIN / "res"
    java_dst = MAIN / "java" / "com" / "lolaspeak" / "lolaspeak"
    assets_dst = MAIN / "assets"
    jni_dst = MAIN / "jniLibs"
    manifest_dst = MAIN / "AndroidManifest.xml"

    if force:
        for path in (res_dst, java_dst, assets_dst, jni_dst):
            if path.exists():
                shutil.rmtree(path)

    res_dst.mkdir(parents=True, exist_ok=True)
    res_count = copy_tree(apktool_base / "res", res_dst, skip_names=RES_SKIP_NAMES)
    overlay_count = merge_res_overlay(res_dst, apktool_xxhdpi / "res")

    assets_count = copy_tree(apktool_base / "assets", assets_dst)
    java_count = copy_tree(jadx_sources, java_dst)
    jni_count = extract_jni(native_apk, jni_dst)
    clean_manifest(apktool_base / "AndroidManifest.xml", manifest_dst)
    missing_drawables = extract_missing_drawables(base_apk, res_dst)

    print(f"Imported {res_count} base res files (+{overlay_count} xxhdpi overlay)")
    print(f"Extracted {missing_drawables} binary drawables missing from Apktool output")
    print(f"Imported {assets_count} asset files")
    print(f"Imported {java_count} Java sources from com.lolaspeak.lolaspeak")
    print(f"Imported {jni_count} native libraries from split_config.x86_64.apk")
    print(f"Wrote {manifest_dst.relative_to(ROOT)}")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--apk-root",
        type=Path,
        default=DEFAULT_APK_ROOT,
        help="Folder containing apktool/jadx output and split APKs",
    )
    parser.add_argument(
        "--force",
        action="store_true",
        help="Remove existing res/java/assets/jniLibs before import",
    )
    args = parser.parse_args()
    import_all(args.apk_root.resolve(), force=args.force)


if __name__ == "__main__":
    main()
