#!/usr/bin/env python3
"""Restore integer constants in @DebugMetadata l= arrays (line numbers)."""

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1] / "app" / "src" / "main" / "java"

L_RESTORE = {
    '"frozen"': "LockFreeTaskQueueCore.FROZEN_SHIFT",
    '"mdta"': "MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT",
    '"mdta64"': "MdtaMetadataEntry.TYPE_INDICATOR_UNSIGNED_INT64",
    '"ait"': "AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID",
    '"ts"': "TsExtractor.TS_SYNC_BYTE",
    '"pdf417"': "PDF417Common.MAX_ROWS_IN_BARCODE",
    '"http_max"': "HttpStatusCodeRange.DEFAULT_MAX",
    '"layout_editor_absoluteX"': "ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX",
    '"dts_hd"': "TsExtractor.TS_STREAM_TYPE_DTS_HD",
    '"e_ac3"': "TsExtractor.TS_STREAM_TYPE_E_AC3",
}

L_PATTERN = re.compile(r"l = \{([^}]+)\}")


def fix_line(line: str) -> tuple[str, int]:
    if "@DebugMetadata" not in line or "l = {" not in line:
        return line, 0

    count = 0

    def replacer(match: re.Match[str]) -> str:
        nonlocal count
        content = match.group(1)
        new_content = content
        for bad, good in L_RESTORE.items():
            if bad in new_content:
                new_content = new_content.replace(bad, good)
                count += 1
        return f"l = {{{new_content}}}"

    return L_PATTERN.sub(replacer, line), count


def main() -> None:
    total_files = 0
    total = 0
    for path in ROOT.rglob("*.java"):
        lines = path.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
        changed = False
        new_lines = []
        file_count = 0
        for line in lines:
            new_line, n = fix_line(line)
            file_count += n
            if n:
                changed = True
            new_lines.append(new_line)
        if changed:
            path.write_text("".join(new_lines), encoding="utf-8", newline="\n")
            total_files += 1
            total += file_count
    print(f"Restored l= arrays in {total_files} files ({total} replacements)")


if __name__ == "__main__":
    main()
