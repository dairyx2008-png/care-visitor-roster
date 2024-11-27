# Visitors and faces: enrol and identify

![arm64](https://img.shields.io/badge/ABI-arm64--v8a-lightgrey) ![Kotlin](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![MIT](https://img.shields.io/badge/license-MIT-green)

## Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Policy reference](#policy-reference)
- [Build and run](#build-and-run)
- [See also](#see-also)

## Overview

Keeps a small on-device gallery of visitors: enrol someone once, then ask who is this for any photo.

`FaceGallery.get(context)` gives the SQLite-backed gallery. `enroll` runs the SDK's quality and duplicate checks, and `identify` does a 1:N search with liveness gating on. A hit has to clear the match limit, otherwise it is reported as no match.

## Architecture

```
  photo --> FaceDetector --> FaceGallery.enroll --> SQLite (on device)
  photo --> FaceGallery.identify (1:N, liveness on) --> best match or none
```

Files:

- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `PeopleRepo.kt`
- `Policy.kt`
- `Ui.kt`

## Policy reference

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.80 | similarity needed to count as the same visitor |
| `Policy.LIVENESS` | 0.50 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 20 | seconds before the same visitor can trigger again |
| `Policy.MAX_FAILS` | 3 | failed tries before it hands over to a person |

## Build and run

- [ ] The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- [ ] Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- [ ] Sync Gradle in Android Studio (JDK 17).
- [ ] Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
- [ ] Enrol one person from a photo, then use *Who is this?* with a different photo of them.

## See also

- Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.
- Need the document step as well? See [idv-agent](https://github.com/faceonlive/idv-agent), an identity-verification agent from FaceOnLive that runs document, liveness and face match as one flow.
