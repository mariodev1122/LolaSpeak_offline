#!/usr/bin/env python3
"""Generate a Postman collection from NetworkApiService.kt."""

from __future__ import annotations

import json
import re
import uuid
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SERVICE_FILE = ROOT / "app/src/main/java/com/lolaspeak/lolaspeak/networking/NetworkApiService.kt"
OUTPUT_DIR = ROOT / "postman"
COLLECTION_FILE = OUTPUT_DIR / "LolaSpeak.postman_collection.json"
ENVIRONMENT_FILE = OUTPUT_DIR / "LolaSpeak.postman_environment.json"

BASE_URL = "https://lolametaverse.com:88"
HTTP_METHODS = ("GET", "POST", "PUT", "DELETE", "PATCH")

BODY_PLACEHOLDERS = {
    "ActivityTimeResponseData": {"time_in_seconds": 120},
    "FcmTokenData": {"token": "your-fcm-token", "device": "ANDROID"},
    "AddWordToCollectionRequest": {"word_id": 1},
    "AiContentGenerateRequest": {"prompt": "example prompt"},
    "EpisodeProgressRequest": {"episode_id": 1, "quality": 80},
    "SelectWordsRequest": {"word_ids": [1, 2, 3]},
    "WordsPracticeRequest": {"pack_id": 1},
    "LanguageRequest": {"language": "en"},
    "UsernameRequest": {"username": "test_user"},
}


def new_id() -> str:
    return str(uuid.uuid4())


def sample_for(key: str) -> str:
    samples = {
        "id": "1",
        "code": "PROMO123",
        "packId": "1",
        "wordId": "1",
        "chatId": "1",
        "episodeId": "1",
        "courseId": "1",
        "unitId": "1",
        "topic_id": "1",
        "chat_id": "1",
        "task_id": "1",
        "item_id": "1",
        "sectionId": "1",
        "tipId": "1",
        "videoId": "1",
        "challengeId": "1",
        "category_id": "1",
        "phraseId": "1",
        "purchase_id": "purchase-id",
        "chatDifficulty": "beginner",
        "currentItemType": "episode",
        "currentItemState": "started",
        "sort_by": "created_desc",
        "is_user": "0",
        "program_id": "1",
        "p": "0",
        "collaborative": "0",
        "use_word_from_widget": "0",
        "ab_test_state": "default",
        "secs_from_gmt": "0",
        "source": "episode",
    }
    return samples.get(key, "1")


def parse_endpoints(source: str) -> list[dict]:
    lines = source.splitlines()
    endpoints: list[dict] = []
    i = 0
    while i < len(lines):
        line = lines[i].strip()
        method = None
        path = None
        is_multipart = False

        for http in HTTP_METHODS:
            match = re.match(rf'@{http}\("([^"]+)"\)', line)
            if match:
                method = http
                path = match.group(1)
                break

        if method:
            j = i - 1
            while j >= 0:
                prev = lines[j].strip()
                if prev.startswith("@Multipart"):
                    is_multipart = True
                if prev.startswith("@") and not prev.startswith("@Multipart"):
                    break
                j -= 1

            i += 1
            while i < len(lines) and not lines[i].strip().startswith("suspend fun"):
                if lines[i].strip().startswith("@Multipart"):
                    is_multipart = True
                i += 1

            if i >= len(lines):
                break

            fun_match = re.match(r"suspend fun (\w+)\((.*)", lines[i].strip())
            if not fun_match:
                i += 1
                continue

            name = fun_match.group(1)
            params_buffer = fun_match.group(2)
            while i < len(lines) and ")" not in params_buffer:
                i += 1
                params_buffer += " " + lines[i].strip()
            params_text = params_buffer.split(")", 1)[0]

            if not path.startswith("/"):
                path = "/" + path

            path_params: list[dict] = []
            query_params: list[dict] = []
            body_type = None

            for path_match in re.finditer(r'@Path\("([^"]+)"\)', params_text):
                key = path_match.group(1)
                path_params.append({"key": key, "value": sample_for(key), "description": key})

            for query_match in re.finditer(r'@Query\("([^"]+)"\)', params_text):
                key = query_match.group(1)
                query_params.append(
                    {"key": key, "value": sample_for(key), "description": key, "disabled": False}
                )

            body_match = re.search(r"@Body\s+\w+\s*:\s*([\w?]+)", params_text)
            if body_match:
                body_type = body_match.group(1).replace("?", "")

            if "@Part" in params_text or "@PartMap" in params_text:
                is_multipart = True

            url_path = re.sub(r"\{(\w+)\}", r"{{\1}}", path)

            endpoints.append(
                {
                    "name": name,
                    "method": method,
                    "path": path,
                    "url_path": url_path,
                    "path_params": path_params,
                    "query_params": query_params,
                    "body_type": body_type,
                    "multipart": is_multipart,
                }
            )

        i += 1

    return endpoints


def folder_name(path: str) -> str:
    parts = [p for p in path.strip("/").split("/") if p and not p.startswith("api") and not re.fullmatch(r"v\d+", p)]
    return parts[0].replace("_", " ").title() if parts else "General"


def body_for(body_type: str | None) -> tuple[str | None, str | None]:
    if not body_type:
        return None, None
    payload = BODY_PLACEHOLDERS.get(body_type, {"example": True})
    return "raw", json.dumps(payload, indent=2)


def make_request_item(endpoint: dict, display_name: str) -> dict:
    headers = [{"key": "Content-Type", "value": "application/json"}]
    body_mode, body_raw = body_for(endpoint["body_type"])

    url = "{{baseUrl}}" + endpoint["url_path"]
    if endpoint["query_params"]:
        query = "&".join(f"{q['key']}={q['value']}" for q in endpoint["query_params"])
        url = f"{url}?{query}"

    request: dict = {
        "method": endpoint["method"],
        "header": headers,
        "url": url,
    }

    if endpoint["multipart"]:
        request["header"] = []
        request["body"] = {
            "mode": "formdata",
            "formdata": [
                {"key": "audio", "type": "file", "src": [], "description": "Optional audio file"},
                {"key": "video", "type": "file", "src": [], "description": "Optional video file"},
                {"key": "preview", "type": "file", "src": [], "description": "Optional preview file"},
                {"key": "params", "value": "{}", "type": "text", "description": "Additional form fields"},
            ],
        }
    elif body_mode == "raw":
        request["body"] = {"mode": "raw", "raw": body_raw, "options": {"raw": {"language": "json"}}}

    description = f"Generated from NetworkApiService.{endpoint['name']}"
    if endpoint["body_type"]:
        description += f"\nBody model: `{endpoint['body_type']}`"

    return {
        "name": display_name,
        "request": request,
        "response": [],
        "description": description,
    }


def unique_name(endpoint: dict, counts: dict[str, int]) -> str:
    base = endpoint["name"]
    counts[base] = counts.get(base, 0) + 1
    if counts[base] == 1:
        return base
    suffix = endpoint["method"] + " " + endpoint["path"]
    return f"{base} ({suffix})"


def build_collection(endpoints: list[dict]) -> dict:
    folders: dict[str, list[dict]] = {}
    name_counts: dict[str, int] = {}
    for endpoint in endpoints:
        folders.setdefault(folder_name(endpoint["path"]), []).append(endpoint)

    return {
        "info": {
            "_postman_id": new_id(),
            "name": "LolaSpeak API",
            "description": (
                "Auto-generated from NetworkApiService.kt.\n\n"
                "Auth: Bearer Firebase ID token (see TokenInterceptor).\n"
                "Set authToken in the environment before calling protected endpoints."
            ),
            "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json",
        },
        "auth": {
            "type": "bearer",
            "bearer": [{"key": "token", "value": "{{authToken}}", "type": "string"}],
        },
        "variable": [
            {"key": "baseUrl", "value": BASE_URL, "type": "string"},
            {"key": "authToken", "value": "", "type": "string"},
        ],
        "item": [
            {
                "name": folder,
                "item": [
                    make_request_item(ep, unique_name(ep, name_counts))
                    for ep in sorted(folders[folder], key=lambda e: (e["path"], e["name"]))
                ],
            }
            for folder in sorted(folders)
        ],
    }


def build_environment() -> dict:
    return {
        "id": new_id(),
        "name": "LolaSpeak",
        "values": [
            {"key": "baseUrl", "value": BASE_URL, "type": "default", "enabled": True},
            {"key": "authToken", "value": "", "type": "secret", "enabled": True},
        ],
        "_postman_variable_scope": "environment",
    }


def main() -> None:
    source = SERVICE_FILE.read_text(encoding="utf-8")
    endpoints = parse_endpoints(source)
    OUTPUT_DIR.mkdir(parents=True, exist_ok=True)
    COLLECTION_FILE.write_text(json.dumps(build_collection(endpoints), indent=2), encoding="utf-8")
    ENVIRONMENT_FILE.write_text(json.dumps(build_environment(), indent=2), encoding="utf-8")
    print(f"Generated {len(endpoints)} requests")
    print(f"Collection: {COLLECTION_FILE}")
    print(f"Environment: {ENVIRONMENT_FILE}")


if __name__ == "__main__":
    main()
