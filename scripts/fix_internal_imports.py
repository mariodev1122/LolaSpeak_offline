#!/usr/bin/env python3
"""Fix JADX imports and API references that use non-public Kotlin/Android internals."""

from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA_ROOT = ROOT / "app" / "src" / "main" / "java"

REPLACEMENTS = [
    (
        "import kotlinx.coroutines.BuildersKt__Builders_commonKt;",
        "import kotlinx.coroutines.BuildersKt;",
    ),
    (
        "BuildersKt__Builders_commonKt.launch$default",
        "BuildersKt.launch",
    ),
    (
        "import com.mixpanel.android.mpmetrics.MPDbAdapter;",
        "import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys;",
    ),
    (
        "MPDbAdapter.",
        "MixpanelDbKeys.",
    ),
]


def main() -> None:
    files = 0
    for path in JAVA_ROOT.rglob("*.java"):
        text = path.read_text(encoding="utf-8", errors="replace")
        original = text
        for old, new in REPLACEMENTS:
            text = text.replace(old, new)
        if text != original:
            path.write_text(text, encoding="utf-8", newline="\n")
            files += 1
    print(f"Patched imports/API refs in {files} files")


if __name__ == "__main__":
    main()
