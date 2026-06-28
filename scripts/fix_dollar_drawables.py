#!/usr/bin/env python3
"""Rename Apktool $gradient drawables to valid Android resource names."""

from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
RES = ROOT / "app" / "src" / "main" / "res"
DRAWABLE = RES / "drawable"

REF_PATTERN = re.compile(r"@drawable/\$([a-zA-Z0-9_]+)")


def main() -> None:
    renamed = 0
    for path in sorted(DRAWABLE.glob("$*.xml")):
        new_name = path.name[1:]  # drop leading $
        target = path.with_name(new_name)
        if target.exists() and target != path:
            raise SystemExit(f"Conflict: {target.name} already exists")
        path.rename(target)
        renamed += 1

    updated_files = 0
    updated_refs = 0
    for path in RES.rglob("*.xml"):
        text = path.read_text(encoding="utf-8")
        new_text, count = REF_PATTERN.subn(r"@drawable/\1", text)
        if count:
            path.write_text(new_text, encoding="utf-8")
            updated_files += 1
            updated_refs += count

    print(f"Renamed {renamed} drawable files")
    print(f"Updated {updated_refs} references in {updated_files} files")


if __name__ == "__main__":
    main()
