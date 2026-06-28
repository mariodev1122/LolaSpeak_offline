#!/usr/bin/env python3
"""Replace invalid constant references in @Metadata/@DebugMetadata annotation arrays."""

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1] / "app" / "src" / "main" / "java"
LOLASPEAK = ROOT / "com" / "lolaspeak"

EXTERNAL = {
    "InAppPurchaseConstants.METHOD_TO_STRING": "toString",
    "InAppPurchaseConstants.METHOD_SET_LISTENER": "setListener",
    "Request.JsonKeys.FRAGMENT": "fragment",
    "ServiceSpecificExtraArgs.CastExtraArgs.LISTENER": "listener",
    "ViewHierarchyConstants.VIEW_KEY": "view",
    "ViewHierarchyConstants.SEARCH": "search",
    "ViewHierarchyConstants.DIMENSION_WIDTH_KEY": "width",
    "ViewHierarchyConstants.DIMENSION_HEIGHT_KEY": "height",
    "ViewHierarchyConstants.DIMENSION_TOP_KEY": "top",
    "ViewHierarchyConstants.DIMENSION_LEFT_KEY": "left",
    "ViewHierarchyConstants.DIMENSION_SCROLL_OFFSET_KEY": "scrollOffset",
    "ViewHierarchyConstants.CLASS_NAME_KEY": "classname",
    "ViewHierarchyConstants.TEXT_KEY": "text",
    "ViewHierarchyConstants.HINT_KEY": "hint",
    "ViewHierarchyConstants.TAG_KEY": "tag",
    "ViewHierarchyConstants.DIMENSION_VISIBILITY_KEY": "visibility",
    "FirebaseAnalytics.Param.CONTENT": "content",
    "FirebaseAnalytics.Param.PRICE": "price",
    "FirebaseAnalytics.Param.DISCOUNT": "discount",
    "FirebaseAnalytics.Param.ITEM_ID": "item_id",
    "FirebaseAnalytics.Param.ITEM_NAME": "item_name",
    "HttpHeaders.AUTHORIZATION": "Authorization",
    "ExifInterface.GPS_DIRECTION_TRUE": "T",
    "androidx.media3.extractor.text.ttml.TtmlNode.RIGHT": "right",
    "androidx.media3.extractor.text.ttml.TtmlNode.RUBY_BASE": "ruby_base",
    "androidx.media3.extractor.text.ttml.TtmlNode.TAG_P": "p",
    "TtmlNode.RIGHT": "right",
    "TtmlNode.RUBY_BASE": "ruby_base",
    "TtmlNode.TAG_P": "p",
    "CmcdData.OBJECT_TYPE_AUDIO_ONLY": "a",
    "CmcdData.OBJECT_TYPE_INIT_SEGMENT": "i",
    "CmcdData.OBJECT_TYPE_MANIFEST": "m",
    "CmcdData.STREAM_TYPE_LIVE": "l",
    "CmcdData.STREAMING_FORMAT_HLS": "h",
    "MimeTypes.BASE_TYPE_AUDIO": "audio",
    "NotificationCompat.CATEGORY_ERROR": "err",
    "NotificationCompat.CATEGORY_EVENT": "event",
    "NotificationCompat.CATEGORY_SERVICE": "service",
    "SentryBaseEvent.JsonKeys.USER": "user",
    "SentryEvent.JsonKeys.EXCEPTION": "exception",
    "SentryLogEvent.JsonKeys.ATTRIBUTES": "attributes",
    "SentryEnvelopeItemHeader.JsonKeys.LENGTH": "length",
    "SentryReplayEvent.JsonKeys.URLS": "urls",
    "SentryStackFrame.JsonKeys.SYMBOL": "symbol",
    "SentryThread.JsonKeys.CURRENT": "current",
    "Session.JsonKeys.ATTRS": "attrs",
    "Device.JsonKeys.LOCALE": "locale",
    "Device.JsonKeys.MANUFACTURER": "manufacturer",
    "Device.JsonKeys.ORIENTATION": "orientation",
    "User.JsonKeys.USERNAME": "username",
    "DebugImage.JsonKeys.UUID": "uuid",
    "DebugMeta.JsonKeys.IMAGES": "images",
    "DiagnosticsEntry.PROPERTIES_KEY": "properties",
    "DiscardedEvent.JsonKeys.REASON": "reason",
    "Mechanism.JsonKeys.META": "meta",
    "Response.TYPE": "type",
    "RRWebSpanEvent.JsonKeys.END_TIMESTAMP": "end_timestamp",
    "RRWebVideoEvent.JsonKeys.SEGMENT_ID": "segment_id",
    "ViewHierarchyNode.JsonKeys.CHILDREN": "children",
    "ProfilingTraceData.TRUNCATION_REASON_NORMAL": "normal",
    "ProfileMeasurement.UNIT_PERCENT": "percent",
    "com.sun.jna.Callback.METHOD_NAME": "callback",
    "AppsFlyerProperties.CURRENCY_CODE": "currencyCode",
    "BaseGmsClient.KEY_PENDING_INTENT": "pending_intent",
    "Constants.ScionAnalytics.PARAM_LABEL": "label",
    "EmailAuthProvider.EMAIL_LINK_SIGN_IN_METHOD": "emailLink",
    "RemoteConfigComponent.ACTIVATE_FILE_NAME": "activate",
    "RemoteConfigComponent.FETCH_FILE_NAME": "fetch",
    "RemoteConfigConstants.RequestFieldKey.APP_VERSION": "appVersion",
    "RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE": "countryCode",
    "RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE": "languageCode",
    "ShareConstants.ACTION": "ACTION",
    "ShareConstants.MEDIA": "MEDIA",
    "ShareConstants.MEDIA_URI": "MEDIA_URI",
    "ShareConstants.VIDEO_URL": "VIDEO_URL",
    "ShareInternalUtility.STAGING_PARAM": "staging",
    "LoginLogger.EVENT_EXTRAS_FAILURE": "failure",
    "LoginLogger.EVENT_PARAM_METHOD_RESULT_SKIPPED": "skipped",
    "MPConstants.Flags.FLAGS_KEY": "flags",
    "MPDbAdapter.KEY_TOKEN": "token",
    "SDKConstants.PARAM_CONTEXT_MAX_SIZE": "context_max_size",
    "SDKConstants.PARAM_CONTEXT_MIN_SIZE": "context_min_size",
    "SDKConstants.PARAM_END_TIME": "end_time",
    "SDKConstants.PARAM_INTENT": "intent",
    "SDKConstants.PARAM_USER_ID": "user_id",
    "AppMeasurementSdk.ConditionalUserProperty.ACTIVE": "active",
    "TypedValues.AttributesType.S_TARGET": "target",
    "TypedValues.CycleType.S_WAVE_OFFSET": "waveOffset",
}

CONST_DEF = re.compile(
    r"(?:public|private)\s+static\s+final\s+String\s+(\w+)\s*=\s*\"((?:\\.|[^\"\\])*)\""
)

ANNOTATION_MARKERS = (
    "@Metadata",
    "@DebugMetadata",
    "d2 = {",
    "n = {",
    "InAppPurchaseConstants.",
    "ViewHierarchyConstants.",
    "TtmlNode.",
    "Response.TYPE",
    "EmailAuthProvider.",
)


def build_constant_map() -> dict[str, str]:
    mapping: dict[str, str] = dict(EXTERNAL)
    for path in LOLASPEAK.rglob("*.java"):
        text = path.read_text(encoding="utf-8", errors="replace")
        package = ""
        m = re.search(r"package\s+([\w.]+);", text)
        if m:
            package = m.group(1)
        class_name = path.stem
        fqcn = f"{package}.{class_name}" if package else class_name

        for name, value in CONST_DEF.findall(text):
            for key in (f"{class_name}.{name}", f"{fqcn}.{name}"):
                mapping[key] = value

    return mapping


def should_fix_line(line: str) -> bool:
    return any(marker in line for marker in ANNOTATION_MARKERS)


def fix_string_array(line: str, attr: str, mapping: dict[str, str]) -> tuple[str, int]:
    pattern = re.compile(rf"({re.escape(attr)} = \{{)([^}}]+)(\}})")
    match = pattern.search(line)
    if not match:
        return line, 0

    prefix, content, suffix = match.group(1), match.group(2), match.group(3)
    count = 0
    new_content = content
    for key in sorted(mapping.keys(), key=len, reverse=True):
        if key not in new_content:
            continue
        repl = f'"{mapping[key]}"'
        new_content, n = re.subn(rf"(?<![\w\"]){re.escape(key)}(?![\w\"])", repl, new_content)
        count += n

    if count == 0:
        return line, 0
    return line[: match.start()] + prefix + new_content + suffix + line[match.end() :], count


def fix_line(line: str, mapping: dict[str, str]) -> tuple[str, int]:
    if "@Metadata" in line:
        new_line, count = fix_string_array(line, "d2", mapping)
        return new_line, count

    if "@DebugMetadata" in line:
        new_line, count = fix_string_array(line, "n", mapping)
        return new_line, count

    if not should_fix_line(line):
        return line, 0

    count = 0
    new_line = line
    for key in sorted(mapping.keys(), key=len, reverse=True):
        if key not in new_line:
            continue
        repl = f'"{mapping[key]}"'
        new_line, n = re.subn(rf"(?<![\w\"]){re.escape(key)}(?![\w\"])", repl, new_line)
        count += n
    return new_line, count


def main() -> None:
    mapping = build_constant_map()
    total_files = 0
    total_replacements = 0
    unresolved: set[str] = set()

    for path in ROOT.rglob("*.java"):
        lines = path.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
        if not any("@Metadata" in line or "@DebugMetadata" in line for line in lines):
            continue

        changed = False
        new_lines = []
        file_count = 0
        for line in lines:
            new_line, count = fix_line(line, mapping)
            file_count += count
            if count:
                changed = True
            new_lines.append(new_line)
            if should_fix_line(line):
                for ref in re.findall(
                    r"(?<![\w\"])([A-Z][\w]*(?:\.[A-Z][\w]*)+)(?![\w\"])", new_line
                ):
                    if ref not in mapping and not ref.startswith("Lcom/lolaspeak"):
                        unresolved.add(ref)

        if changed:
            path.write_text("".join(new_lines), encoding="utf-8", newline="\n")
            total_files += 1
            total_replacements += file_count

    print(f"Updated {total_files} files with {total_replacements} replacements")
    if unresolved:
        print(f"Unresolved references ({len(unresolved)}):")
        for ref in sorted(unresolved)[:80]:
            print(f"  {ref}")


if __name__ == "__main__":
    main()
