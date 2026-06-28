#!/usr/bin/env python3
"""Add manifest merger overrides required when Maven deps replace bundled SDK manifests."""

from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
MANIFEST = ROOT / "app" / "src" / "main" / "AndroidManifest.xml"

ACTIVITY_OPEN = re.compile(r"<activity\b[^>]*>", re.MULTILINE)
CONFIG_CHANGES = re.compile(r'android:configChanges="[^"]*"')
BILLING_META = re.compile(
    r'(<meta-data\b[^>]*android:name="com\.google\.android\.play\.billingclient\.version"[^>]*android:value="[^"]*")(\s*/>)'
)


def fix_activity_tag(tag: str) -> str:
    if "tools:replace" in tag or "android:configChanges" not in tag:
        return tag
    if tag.endswith("/>"):
        return tag[:-2] + ' tools:replace="android:configChanges"/>'
    return tag[:-1] + ' tools:replace="android:configChanges">'


def fix_billing_meta(text: str) -> str:
    def repl(match: re.Match[str]) -> str:
        body, end = match.group(1), match.group(2)
        if "tools:replace" in body:
            return match.group(0)
        return f'{body} tools:replace="android:value"{end}'

    return BILLING_META.sub(repl, text)


def main() -> None:
    text = MANIFEST.read_text(encoding="utf-8")
    text = re.sub(r'\s+android:extractNativeLibs="[^"]*"', "", text, count=1)
    text = ACTIVITY_OPEN.sub(lambda m: fix_activity_tag(m.group(0)), text)
    text = fix_billing_meta(text)
    MANIFEST.write_text(text, encoding="utf-8")
    count = text.count('tools:replace="android:configChanges"')
    print(f"Patched {MANIFEST.relative_to(ROOT)} ({count} activity overrides)")


if __name__ == "__main__":
    main()
