#!/usr/bin/env python3
"""Hoist Kotlin WhenMappings from inner classes to the outer type (javac requirement)."""

from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA_ROOT = ROOT / "app" / "src" / "main" / "java"

WHEN_START = re.compile(
    r"^(\s*)public static final /\* synthetic \*/ class WhenMappings\b"
)
OUTER_WHEN = re.compile(
    r"^    public static final /\* synthetic \*/ class WhenMappings\b"
)
CLASS_LINE = re.compile(
    r"^public (?:abstract )?(?:final )?(?:/\*[^*]*\*/ )?class \w+"
)


def find_block_end(lines: list[str], start: int) -> int:
    depth = 0
    for i in range(start, len(lines)):
        depth += lines[i].count("{") - lines[i].count("}")
        if i > start and depth == 0:
            return i
    raise ValueError(f"Unterminated block at line {start + 1}")


def outer_class_insertion(lines: list[str]) -> int:
    for i, line in enumerate(lines):
        if CLASS_LINE.search(line):
            depth = 0
            start = i
            for j in range(i, len(lines)):
                depth += lines[j].count("{") - lines[j].count("}")
                if depth == 0 and j > start:
                    return j
    raise ValueError("No outer class found")


def hoist_when_mappings(text: str) -> tuple[str, int]:
    if "WhenMappings1" in text:
        return text, 0

    lines = text.splitlines(keepends=True)
    has_outer = any(OUTER_WHEN.match(line) for line in lines)
    pending: list[tuple[str, str]] = []
    changed = 0
    hoist_index = 1 if has_outer else 0
    i = 0

    while i < len(lines):
        m = WHEN_START.match(lines[i])
        if not m or len(m.group(1)) < 8:
            i += 1
            continue

        end = find_block_end(lines, i)
        block = "".join(lines[i : end + 1])
        inner_indent = m.group(1)
        class_name = "WhenMappings" if hoist_index == 0 else f"WhenMappings{hoist_index}"

        outer_block = block.replace(inner_indent, "    ", 1).replace(inner_indent + "    ", "    ")
        if class_name != "WhenMappings":
            outer_block = outer_block.replace("class WhenMappings", f"class {class_name}", 1)
            block = block.replace("WhenMappings.", f"{class_name}.")

        del lines[i : end + 1]
        pending.append((class_name, outer_block))
        hoist_index += 1
        changed += 1

    if not pending:
        return text, 0

    insert_at = outer_class_insertion(lines)
    insertion = ["\n"] + [block + "\n" for _, block in pending]
    lines[insert_at:insert_at] = insertion
    return "".join(lines), changed


def main() -> None:
    total = 0
    files = 0
    for path in JAVA_ROOT.rglob("*.java"):
        text = path.read_text(encoding="utf-8", errors="replace")
        if "class WhenMappings" not in text:
            continue
        new_text, count = hoist_when_mappings(text)
        if count:
            path.write_text(new_text, encoding="utf-8", newline="\n")
            files += 1
            total += count
            print(f"Hoisted {count} in {path.relative_to(ROOT)}")
    print(f"Updated {files} files ({total} hoists)")


if __name__ == "__main__":
    main()
