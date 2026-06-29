#!/usr/bin/env python3
"""Fix common JADX decompilation artifacts that break javac."""

from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA_ROOT = ROOT / "app" / "src" / "main" / "java"

JADX_TYPE_WARN = re.compile(
    r"JADX WARN: Type inference failed for: \w+, types: \[([^\]]+)\]"
)
INFER_FAILED_FOR = re.compile(
    r"JADX WARN: Type inference failed for: (\w+).*?types: \[([^\]]+)\]"
)
QUESTION_NEW = re.compile(r"final \?\? (\w+) = new ([\w.$]+(?:<[^>]+>)?)")
QUESTION_THIS = re.compile(r"\?\? (\w+) = this\.")


def simple_name(fqcn: str) -> str:
    return fqcn.rsplit(".", 1)[-1]


def fix_question_marks(text: str) -> tuple[str, int]:
    count = 0
    lines = text.splitlines(keepends=True)
    out: list[str] = []
    pending_type: str | None = None

    for line in lines:
        m = JADX_TYPE_WARN.search(line)
        if m:
            pending_type = simple_name(m.group(1).strip())

        if "??" in line:
            if m_new := QUESTION_NEW.search(line):
                var, typ = m_new.group(1), m_new.group(2)
                line = QUESTION_NEW.sub(f"final {typ} {var} = new {typ}", line, count=1)
                count += 1
            elif pending_type and "??" in line:
                line = line.replace("??", pending_type, 1)
                count += 1
            elif m_this := QUESTION_THIS.search(line):
                var = m_this.group(1)
                line = QUESTION_THIS.sub(f"View {var} = this.", line, count=1)
                count += 1
            pending_type = None
        out.append(line)

    return "".join(out), count


def fix_grammar_result_nativeness(text: str) -> tuple[str, int]:
    if "class Nativeness" not in text or "boolean native;" not in text:
        return text, 0

    start = text.index("class Nativeness")
    end = text.index("\n    public final boolean isCorrectGrammar()", start)
    block = text[start:end]

    block = block.replace(
        "        private final boolean native;\n",
        '        @SerializedName("native")\n        private final boolean isNative;\n',
        1,
    )
    block = block.replace("nativeness.native", "nativeness.isNative")
    block = block.replace("this.native == nativeness.native", "this.isNative == nativeness.isNative")
    block = block.replace("Boolean.hashCode(this.native)", "Boolean.hashCode(this.isNative)")
    block = block.replace(
        ', native=" + this.native + ", nativePhrase=',
        ', native=" + this.isNative + ", nativePhrase=',
    )
    block = block.replace("this.native = z;", "this.isNative = z;")
    block = block.replace("return this.native;", "return this.isNative;")
    block = block.replace("return this.native ||", "return this.isNative ||")

    if block == text[start:end]:
        return text, 0
    return text[:start] + block + text[end:], 1


def process_file(path: Path) -> tuple[int, int]:
    text = path.read_text(encoding="utf-8", errors="replace")
    q_count = 0
    n_count = 0

    if "??" in text:
        text, q_count = fix_question_marks(text)

    if path.name == "GrammarResult.java":
        text, n_count = fix_grammar_result_nativeness(text)

    if q_count or n_count:
        path.write_text(text, encoding="utf-8", newline="\n")
    return q_count, n_count


def main() -> None:
    q_total = 0
    n_total = 0
    files = 0

    for path in JAVA_ROOT.rglob("*.java"):
        q_count, n_count = process_file(path)
        if q_count or n_count:
            files += 1
            q_total += q_count
            n_total += n_count
            print(f"Patched {path.relative_to(ROOT)} (??={q_count}, native={n_count})")

    print(f"Updated {files} files ({q_total} ?? fixes, {n_total} native fixes)")


if __name__ == "__main__":
    main()
