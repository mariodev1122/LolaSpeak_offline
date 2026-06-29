#!/usr/bin/env python3
"""Remove duplicate explicit getters that JADX emits alongside Kotlin property accessors."""

from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA_ROOT = ROOT / "app" / "src" / "main" / "java"

GETTER = re.compile(
    r"\n        public final [\w<>, ?]+ get(\w+)\(\) \{\n            return this\.(\w+);\n        \}\n",
    re.MULTILINE,
)


def fix_file(text: str) -> tuple[str, int]:
    count = 0
    seen: set[tuple[str, str]] = set()

    def repl(match: re.Match[str]) -> str:
        nonlocal count
        name, field = match.group(1), match.group(2)
        key = (name, field)
        if key in seen:
            count += 1
            return "\n"
        seen.add(key)
        return match.group(0)

    for match in GETTER.finditer(text):
        seen.add((match.group(1), match.group(2)))
    seen.clear()

    new_text = GETTER.sub(repl, text)
    return new_text, count


def main() -> None:
    total = 0
    files = 0
    for path in JAVA_ROOT.rglob("*.java"):
        text = path.read_text(encoding="utf-8", errors="replace")
        new_text, count = fix_file(text)
        if count:
            path.write_text(new_text, encoding="utf-8", newline="\n")
            files += 1
            total += count
            print(f"Removed {count} duplicate getters in {path.relative_to(ROOT)}")
    print(f"Updated {files} files ({total} getters removed)")


if __name__ == "__main__":
    main()
