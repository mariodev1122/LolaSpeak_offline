#!/usr/bin/env python3
"""Remove AndroidX/Material resources bundled in the APK (provided by Maven deps)."""

from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
RES = ROOT / "app" / "src" / "main" / "res"

# File-name prefixes from merged library resources in release APKs.
LIBRARY_PREFIXES = (
    "abc_",
    "mtrl_",
    "m3_",
    "design_",
    "notification_template_",
    "notification_bg_",
    "notification_action_",
    "notification_tile_",
    "notification_media_",
    "select_dialog_",
    "support_simple_spinner",
    "material_ic_",
    "material_clock",
    "material_timepicker",
    "material_calendar",
    "material_textinput",
    "material_slider",
    "material_button",
    "material_chip",
    "material_card",
    "material_divider",
    "material_cursor",
    "material_emphasis",
    "material_on_",
    "material_person",
    "material_radial",
    "material_motion",
    "material_helper",
    "material_filled",
    "material_outlined",
    "test_",
)

LIBRARY_EXACT = {
    "values/public.xml",
}

VALUES_STRIP_PATTERNS = (
    re.compile(r"^\s*<style name=\"(Platform\.|Widget\.AppCompat|Widget\.Material|Base\.Widget\.|TextAppearance\.AppCompat|TextAppearance\.Material).*\".*"),
    re.compile(r"^\s*<style name=\"(RtlOverlay\.|Animation\.AppCompat|Animation\.Material).*\".*"),
)


def is_library_file(rel: Path) -> bool:
    rel_posix = rel.as_posix()
    if rel_posix in LIBRARY_EXACT:
        return True
    name = rel.name
    return any(name.startswith(prefix) for prefix in LIBRARY_PREFIXES)


def strip_library_values(path: Path) -> bool:
    if path.parent.name != "values" or path.name not in {"styles.xml", "themes.xml", "colors.xml", "dimens.xml"}:
        return False
    lines = path.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    kept: list[str] = []
    skip_block = False
    changed = False
    for line in lines:
        if any(p.match(line) for p in VALUES_STRIP_PATTERNS):
            skip_block = line.strip().endswith("/>") is False and "</style>" not in line
            changed = True
            continue
        if skip_block:
            if "</style>" in line:
                skip_block = False
            changed = True
            continue
        kept.append(line)
    if changed:
        path.write_text("".join(kept), encoding="utf-8")
    return changed


def main() -> None:
    removed = 0
    apktool_attrs = RES / "values" / "attrs.xml"
    if apktool_attrs.is_file() and apktool_attrs.stat().st_size > 500_000:
        apktool_attrs.unlink()
        removed += 1

    for path in sorted(RES.rglob("*")):
        if not path.is_file():
            continue
        rel = path.relative_to(RES)
        if is_library_file(rel):
            path.unlink()
            removed += 1

    # Drop empty resource directories.
    for path in sorted(RES.rglob("*"), reverse=True):
        if path.is_dir() and not any(path.iterdir()):
            path.rmdir()

    print(f"Removed {removed} bundled library resource files")


if __name__ == "__main__":
    main()
