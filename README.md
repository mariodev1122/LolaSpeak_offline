# Lola Speak — rebuild from APK

Fresh Android Studio project for **com.lolaspeak.lolaspeak** (v12.12.1), rebuilt from the original APK instead of patching a broken JADX dump in place.

## Source APK

Place split APKs here (not committed):

```
original/
  base.apk
  split_config.x86_64.apk    # native libs
  split_config.xxhdpi.apk    # density resources (optional)
```

Known path on this machine:

`d:\LSH_Root\WORK\DebugApk\lolaspeak_v12.12.1_x64_xxhdpi\`

## Workflow (high level)

1. **Extract metadata** — library versions, AGP/Kotlin pins  
   `python scripts/extract_apk_versions.py original/base.apk`
2. **Decompile** — Apktool for resources/manifest; JADX for app Java/Kotlin only  
3. **Import** — `python scripts/import_decompiled.py --force`
4. **Post-process** — library res removal, `$` drawables, attrs, manifest merger, metadata fixes  
5. **Pin dependencies** — versions from APK metadata in `gradle/libs.versions.toml`  
6. **Iterate compile** — `.\gradlew.bat assembleDebug`

See [docs/DECOMPILE_WORKFLOW.md](docs/DECOMPILE_WORKFLOW.md) for the full step-by-step plan.

## Related folders

| Path | Purpose |
|------|---------|
| `LolaSpeak/` (this repo) | Clean rebuild |
| `LolaSpeakProj/` | Previous fix-in-place attempt (keep for reference) |
| `DebugApk/` | Original APK splits + Apktool/JADX output |

## Requirements

- Android Studio / JDK 17+
- Apktool, JADX
- Python 3 (helper scripts in `scripts/`)
