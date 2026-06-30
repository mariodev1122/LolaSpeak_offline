# Decompile workflow — Lola Speak v12.12.1

Clean rebuild of **com.lolaspeak.lolaspeak** from split APKs. Outputs live under `DebugApk/`; the Android Studio project is `LolaSpeak/`.

## Source APKs

```
d:\LSH_Root\WORK\DebugApk\lolaspeak_v12.12.1_x64_xxhdpi\
  base.apk                  # DEX, manifest, most resources, assets
  split_config.xxhdpi.apk   # density drawables (not values/)
  split_config.x86_64.apk   # native .so libraries
```

## Tools

| Tool | Path | Role |
|------|------|------|
| Apktool 3.0.2 | `D:\LSH_Root\Dev-Tools\ApkTool\apktool.bat` | `res/`, manifest, assets, smali |
| JADX 1.5.1 | `D:\LSH_Root\Dev-Tools\jadx\bin\jadx.bat` | Java sources (`--no-res`) |
| Python 3 | system | Helper scripts in `scripts/` |

## One-time decompile (DebugApk folder)

```powershell
$root = "d:\LSH_Root\WORK\DebugApk\lolaspeak_v12.12.1_x64_xxhdpi"

# Resources / manifest / assets
apktool d -f -o "$root\base" "$root\base.apk"
apktool d -f -o "$root\split_config.xxhdpi" "$root\split_config.xxhdpi.apk"

# Java (app package only — copy step filters to com.lolaspeak.lolaspeak)
jadx --no-res -d "$root\jadx" "$root\base.apk"
```

Apktool output for `base/` and `split_config.xxhdpi/` is already present on this machine.

## Import into LolaSpeak (repeatable)

From the project root:

```powershell
cd D:\LSH_Root\WORK\Workspace\LoalSpeakProj\LolaSpeak

# 1. Import res / manifest / assets / jniLibs / JADX sources
python scripts/import_decompiled.py --force

# 2. Strip bundled AndroidX/Material resources (Maven provides these)
python scripts/remove_library_resources.py

# 3. Apktool artifact fixes
python scripts/fix_dollar_drawables.py
python scripts/generate_app_attrs.py
python scripts/fix_manifest_merger.py
python scripts/fix_metadata_constants.py
python scripts/restore_debugmetadata_l_arrays.py

# 4. Build
.\gradlew.bat assembleDebug
```

### What each import step does

| Step | Source | Destination |
|------|--------|---------------|
| Apktool base | `base/res`, `base/assets`, `base/AndroidManifest.xml` | `app/src/main/res`, `assets`, manifest |
| xxhdpi split | drawables/mipmaps only (skips `values*`) | merged into `res/` |
| JADX | `jadx/sources/com/lolaspeak/lolaspeak/**` | `app/src/main/java/...` |
| x86_64 split | `lib/**/*.so` | `app/src/main/jniLibs/` |
| APK zip fallback | binary drawables Apktool skips (e.g. `notification_icon_gift.png`) | `res/drawable/` |

Third-party code is **not** imported — dependencies are declared in `gradle/libs.versions.toml` (versions extracted from APK metadata).

## Pin dependency versions

```powershell
python scripts/extract_apk_versions.py "d:\LSH_Root\WORK\DebugApk\lolaspeak_v12.12.1_x64_xxhdpi\base.apk"
python scripts/extract_apk_versions.py "...\base.apk" --json > docs/apk_versions.json
```

Key pins from v12.12.1:

- AGP **8.11.1**, Kotlin **2.2.20**
- `minSdk` **29**, `targetSdk` / `compileSdk` **36**
- `versionCode` **607**, `versionName` **12.12.1**

## Current build status

After Kotlin restore (2026-06-29):

- Manifest merge: **passes** (with `tools:replace` overrides)
- Resource linking: **passes**
- `@Metadata` Java → Kotlin: **1,656 files converted**; **0** `@Metadata` `.java` remain
- Synthetic `$` coroutine/lambda `.java` removed: **625**
- Non-`@Metadata` `.java` kept: **33** (practice module, custom views, `LocalStorage`, etc.)
- Kotlin compile: **many errors** — automated JADX→Kotlin output needs IDE polish and manual fixes

Next iteration loop:

1. Polish `.kt` files in Android Studio (J2K / manual edits) starting with high-traffic modules
2. Convert or rewrite the remaining **33** plain `.java` files if desired
3. Add `google-services.json` when Firebase integration is needed
4. Resolve duplicate native libs (`libvosk.so`, `libjnidispatch.so`) — prefer Maven vosk-android and exclude bundled copies if needed

## Related paths

| Path | Purpose |
|------|---------|
| `LolaSpeak/` | This clean rebuild |
| `LolaSpeakProj/` | Previous fix-in-place attempt (reference only) |
| `DebugApk/lolaspeak_v12.12.1_x64_xxhdpi/` | Original APKs + Apktool/JADX cache |
