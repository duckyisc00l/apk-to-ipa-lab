SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.app.Activity.registerScreenCaptureCallback()
- android.app.Activity.unregisterScreenCaptureCallback()
- android.media.audiofx.AcousticEchoCanceler.isAvailable()
- android.media.audiofx.NoiseSuppressor.isAvailable()

## Exploring (taps on the app's screens)
- tap 'Be yourself in every' -> nothing changed
- tap 'message.' -> nothing changed
- tap 'Continue' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 7.5 ms, worst 13.6 ms over 3 taps
- frame rate after taps: 59.6 fps (2 of 270 frames dropped)

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
I/JobRunner: [JOB::af129f21-b8b5-4d1b-a21e-ae8fb7440617][StickerDownloadJob][JobRunner-Core-1] Running job. (Time Since Submission: 454 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::1e0eef41-33f4-42d9-873d-5fc4d9795054][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 31 ms. (Time Since Submission: 458 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::76d00d16-700d-4f41-a60c-0b5642070d9d][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 454 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::10ea56d1-3fac-419f-b44c-454217bd0f3e][StickerDownloadJob][JobRunner-Temp-4] Running job. (Time Since Submission: 451 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ac62e83b-32aa-48f2-8862-ccfbdd24baaa][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 73 ms. (Time Since Submission: 464 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/FontVersion: Wrote version 2 to disk.
W/FontManifest: Failed to load manifest from disk
java.io.FileNotFoundException: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_story-fonts/9f24f196-4b14-4159-a111-4fcf6fab7442/.manifest (No such file or directory)
	at java.base/java.io.FileInputStream.open0(Native Method)
	at java.base/java.io.FileInputStream.open(FileInputStream.java:216)
	at java.base/java.io.FileInputStream.<init>(FileInputStream.java:157)
	at kotlin.text.StringsKt__IndentKt.createFor(Unknown Source)
	at org.thoughtcrime.securesms.util.EncryptedStreamUtils.getInputStream(Unknown Source)
	at org.thoughtcrime.securesms.fonts.FontManifest$Companion.fromDisk(Unknown Source)
	at org.thoughtcrime.securesms.fonts.FontManifest$Companion.get(Unknown Source)
	at org.thoughtcrime.securesms.fonts.Fonts.resolveFont(Unknown Source)
	at org.thoughtcrime.securesms.jobs.FontDownloaderJob.onRun(Unknown Source)
	at org.thoughtcrime.securesms.jobs.BaseJob.run(Unknown Source)
	at org.thoughtcrime.securesms.jobmanager.JobRunner.run(Unknown Source)
	at org.thoughtcrime.securesms.jobmanager.JobRunner.run(Unknown Source)

I/JobRunner: [JOB::b17d52c7-94f6-4665-af52-577c4eef6db2][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 44 ms. (Time Since Submission: 468 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::14305c3c-0577-4adb-8a59-009a8109abcf][StickerDownloadJob][JobRunner-Temp-2] Running job. (Time Since Submission: 457 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ae00d240-6e4a-45b1-80a8-8af30a73db7c][StickerDownloadJob][JobRunner-Core-2] Job finished with result SUCCESS in 33 ms. (Time Since Submission: 467 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::29813790-9354-4c47-b74e-3e1770d843f0][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 461 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::60d0a144-79ab-4ea9-8e8a-6894ad4d06fe][StickerDownloadJob][JobRunner-Core-4] Job finished with result SUCCESS in 40 ms. (Time Since Submission: 471 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::320d41a9-7c22-46ae-99f0-0ad5285b7c54][StickerDownloadJob][JobRunner-Core-4] Running job. (Time Since Submission: 462 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::58b12450-ed23-4190-a170-a16056f11120][StickerDownloadJob][JobRunner-Core-2] Running job. (Time Since Submission: 465 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::bad1b684-bc25-4c4b-885b-801c2c795cf4][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 24 ms. (Time Since Submission: 476 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::65f897d7-2bdf-4424-bbfe-8c3316fccd7d][StickerDownloadJob][JobRunner-Temp-8] Running job. (Time Since Submission: 468 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::5f895124-a265-4e2a-b00d-d735a02d3fbc][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 24 ms. (Time Since Submission: 476 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::4fc5595f-017b-49c9-9752-b81e7bc8eec8][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 50 ms. (Time Since Submission: 480 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::af129f21-b8b5-4d1b-a21e-ae8fb7440617][StickerDownloadJob][JobRunner-Core-1] Job finished with result SUCCESS in 24 ms. (Time Since Submission: 478 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::a4592230-9e27-485b-b95b-9e731cd1cfcf][StickerDownloadJob][JobRunner-Temp-7] Running job. (Time Since Submission: 473 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b74e7c41-3203-43ea-86e3-a8392df8aef9][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 476 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::c40d1696-4b78-447d-987a-a86f9a5dd64b][StickerDownloadJob][JobRunner-Core-1] Running job. (Time Since Submission: 479 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::10ea56d1-3fac-419f-b44c-454217bd0f3e][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 47 ms. (Time Since Submission: 498 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ca54a734-2745-49f5-b4f8-b998e8daf13d][StickerDownloadJob][JobRunner-Temp-4] Running job. (Time Since Submission: 499 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::14305c3c-0577-4adb-8a59-009a8109abcf][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 45 ms. (Time Since Submission: 502 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::d120fb58-2b9f-48b4-965d-feff16e39392][StickerDownloadJob][JobRunner-Temp-2] Running job. (Time Since Submission: 504 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::76d00d16-700d-4f41-a60c-0b5642070d9d][StickerDownloadJob][JobRunner-Temp-1] Job finished with result SUCCESS in 56 ms. (Time Since Submission: 510 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::320d41a9-7c22-46ae-99f0-0ad5285b7c54][StickerDownloadJob][JobRunner-Core-4] Job finished with result SUCCESS in 44 ms. (Time Since Submission: 506 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::58b12450-ed23-4190-a170-a16056f11120][StickerDownloadJob][JobRunner-Core-2] Job finished with result SUCCESS in 43 ms. (Time Since Submission: 508 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::e784fa95-618e-4589-92c6-109d53b798cc][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 509 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::f4b4aa90-36e5-462a-95fd-4d09e46b7d92][StickerDownloadJob][JobRunner-Core-2] Running job. (Time Since Submission: 510 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::c40d1696-4b78-447d-987a-a86f9a5dd64b][StickerDownloadJob][JobRunner-Core-1] Job finished with result SUCCESS in 33 ms. (Time Since Submission: 512 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::024c2e7a-86d6-4679-9d3f-25d8702b9618][StickerDownloadJob][JobRunner-Core-4] Running job. (Time Since Submission: 511 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::29813790-9354-4c47-b74e-3e1770d843f0][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 51 ms. (Time Since Submission: 512 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::0d8c1406-5e17-448e-8126-7c06f566bc13][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 512 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::a4592230-9e27-485b-b95b-9e731cd1cfcf][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 42 ms. (Time Since Submission: 515 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::2ec53ade-8072-4911-a8cf-29aa0f353a91][StickerDownloadJob][JobRunner-Core-1] Running job. (Time Since Submission: 515 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b74e7c41-3203-43ea-86e3-a8392df8aef9][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 41 ms. (Time Since Submission: 517 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::4bfa84df-cc72-41d6-935f-dc90a73aa039][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 517 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::860afbbc-e2fa-4e25-a155-8b5957c0053f][StickerDownloadJob][JobRunner-Temp-7] Running job. (Time Since Submission: 519 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::65f897d7-2bdf-4424-bbfe-8c3316fccd7d][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 57 ms. (Time Since Submission: 525 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/DownloadLatestEmojiData: Version does not support our density.
I/JobRunner: [JOB::982f4f3b-b5fd-46aa-8d07-c8bbe4d48169][StickerDownloadJob][JobRunner-Temp-8] Running job. (Time Since Submission: 532 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ca54a734-2745-49f5-b4f8-b998e8daf13d][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 42 ms. (Time Since Submission: 541 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::e784fa95-618e-4589-92c6-109d53b798cc][StickerDownloadJob][JobRunner-Temp-1] Job finished with result SUCCESS in 37 ms. (Time Since Submission: 546 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::a81f7f99-78ac-4cea-baf8-05a2ba3c790a][StickerDownloadJob][JobRunner-Temp-4] Running job. (Time Since Submission: 547 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::f4b4aa90-36e5-462a-95fd-4d09e46b7d92][StickerDownloadJob][JobRunner-Core-2] Job finished with result SUCCESS in 38 ms. (Time Since Submission: 548 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b9a629cb-3109-4bad-adbf-2687b174cccb][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 548 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::2ec53ade-8072-4911-a8cf-29aa0f353a91][StickerDownloadJob][JobRunner-Core-1] Job finished with result SUCCESS in 34 ms. (Time Since Submission: 549 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::6bcabdde-1e1e-4ac3-bedd-57d3b4a6ca75][StickerDownloadJob][JobRunner-Core-1] Running job. (Time Since Submission: 533 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/EglBaseWrapper: Pinned root EGL org.thoughtcrime.securesms.components.webrtc.EglBaseWrapper@22390ac0
W/AudioDeviceConfig: No RemoteConfig.callingAudioDeviceConfig found! Using default.
droid-missing: android.media.audiofx.AcousticEchoCanceler.isAvailable()
W/AudioDeviceConfig: Device does not implement AcousticEchoCanceler, overriding config!
droid-missing: android.media.audiofx.NoiseSuppressor.isAvailable()
I/JobRunner: [JOB::0d8c1406-5e17-448e-8126-7c06f566bc13][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 42 ms. (Time Since Submission: 554 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/AudioDeviceConfig: Device does not implement NoiseSuppressor, overriding config!
W/AudioDeviceConfig: Device does not implement FEATURE_AUDIO_LOW_LATENCY, overriding config!
I/CallManager: createCallManager():
I/JobRunner: [JOB::0ece439f-1ad3-4f30-8331-dd231b512bc2][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 530 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::024c2e7a-86d6-4679-9d3f-25d8702b9618][StickerDownloadJob][JobRunner-Core-4] Job finished with result SUCCESS in 46 ms. (Time Since Submission: 557 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Loaded manifest.
D/Fonts: Getting Script for LATIN
D/Fonts: Loaded script for locale.
W/FontFileMap: Couldn't read names file.
W/RingRtcUtil: No supported video/x-vnd.on2.vp9 hardware encoder found
D/Fonts: Could not find a task in progress. Returning new async.
I/JobRunner: [JOB::860afbbc-e2fa-4e25-a155-8b5957c0053f][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 42 ms. (Time Since Submission: 561 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Getting Script for LATIN
I/JobRunner: [JOB::d120fb58-2b9f-48b4-965d-feff16e39392][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 60 ms. (Time Since Submission: 564 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::0ece439f-1ad3-4f30-8331-dd231b512bc2][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 10 ms. (Time Since Submission: 540 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/FontVersion: Timeout interval not exceeded, using what we have.
I/FontVersion: Deleting 0 files
D/Fonts: Loaded manifest.
W/RingRtcUtil: No supported video/x-vnd.on2.vp9 hardware decoder found
D/Fonts: Getting Script for LATIN
D/Fonts: Loaded script for locale.
W/RingRtcUtil: No supported video/hevc hardware encoder found
I/JobRunner: [JOB::982f4f3b-b5fd-46aa-8d07-c8bbe4d48169][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 36 ms. (Time Since Submission: 568 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/FontFileMap: Couldn't read names file.
D/Fonts: Could not find a task in progress. Returning new async.
D/Fonts: Getting Script for LATIN
I/CallManager: createCallManager(): deviceVideoConfig: VideoConfig{enableHardwareVp9Encode=false, enableHardwareVp9Decode=false, enableSoftwareVp9Encode=true, enableSoftwareVp9Decode=true, enableHardwareH265Encode=false, enableHardwareH265Decode=true}
I/FontVersion: Timeout interval not exceeded, using what we have.
I/FontVersion: Deleting 0 files
D/Fonts: Loaded manifest.
D/Fonts: Getting Script for LATIN
D/Fonts: Loaded script for locale.
W/FontFileMap: Couldn't read names file.
D/Fonts: Could not find a task in progress. Returning new async.
I/FontVersion: Timeout interval not exceeded, using what we have.
I/FontVersion: Deleting 0 files
D/Fonts: Loaded manifest.
D/Fonts: Getting Script for LATIN
D/Fonts: Loaded script for locale.
W/FontFileMap: Couldn't read names file.
D/Fonts: Could not find a task in progress. Returning new async.
I/JobRunner: [JOB::4bfa84df-cc72-41d6-935f-dc90a73aa039][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 56 ms. (Time Since Submission: 573 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/FontVersion: Timeout interval not exceeded, using what we have.
I/FontVersion: Deleting 0 files
D/Fonts: Getting Script for LATIN
D/StorageSyncHelper: Registration still ongoing. Ignore sync request.
I/JobRunner: [JOB::6bcabdde-1e1e-4ac3-bedd-57d3b4a6ca75][StickerDownloadJob][JobRunner-Core-1] Job finished with result SUCCESS in 22 ms. (Time Since Submission: 555 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Loaded manifest.
D/Fonts: Getting Script for LATIN
D/Fonts: Loaded script for locale.
I/JobRunner: [JOB::a81f7f99-78ac-4cea-baf8-05a2ba3c790a][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 28 ms. (Time Since Submission: 575 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::60772f4b-66d4-4040-a788-bfe8219d72ef][StickerDownloadJob][JobRunner-Core-1] Running job. (Time Since Submission: 556 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/CallManager: createPeerConnectionFactory(): audioConfig: AudioConfig{useOboe=false, useSoftwareAec=true, useSoftwareNs=true, useInputLowLatency=false, useInputVoiceComm=true}
I/JobRunner: [JOB::89259375-e6f7-45c8-a4e6-488cddb33ce8][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 557 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::8bcde78f-b278-456f-bbe3-febb15a77a3e][StickerDownloadJob][JobRunner-Temp-4] Running job. (Time Since Submission: 558 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b054c36e-117e-4062-97a2-01d0bb598a32][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 559 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::c3ba7366-f05b-49d7-9ec6-18c1e3af3a05][StickerDownloadJob][JobRunner-Temp-8] Running job. (Time Since Submission: 560 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/FontFileMap: Couldn't read names file.
D/Fonts: Could not find a task in progress. Returning new async.
I/JobRunner: [JOB::f405c134-53c9-4962-951b-7c782574fd2b][StickerDownloadJob][JobRunner-Temp-2] Running job. (Time Since Submission: 561 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ff824076-2478-4101-9671-a99810685d24][StickerDownloadJob][JobRunner-Temp-7] Running job. (Time Since Submission: 562 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::107eb882-1c37-4046-8686-22fd7a29deda][StickerDownloadJob][JobRunner-Core-2] Running job. (Time Since Submission: 562 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::2b2cbe91-6d3f-4928-95e8-5e225752a3cd][StickerDownloadJob][JobRunner-Core-4] Running job. (Time Since Submission: 563 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b9a629cb-3109-4bad-adbf-2687b174cccb][StickerDownloadJob][JobRunner-Temp-1] Job finished with result SUCCESS in 43 ms. (Time Since Submission: 591 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::37aca0b1-4d0c-4b82-8a46-d257fccb2760][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 572 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/warn_current_thread_is_deadlocked.cc: (line 19): Probable deadlock:

W/warn_current_thread_is_deadlocked.cc: (line 20): #00 pc 00264382 /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bb/droid/libringrtc_rffi.so Java_J_N_MDTAP0Nk
#01 pc 00263e3a /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bb/droid/libringrtc_rffi.so Java_J_N_MDTAP0Nk
#02 pc 00263ca2 /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bb/droid/libringrtc_rffi.so Java_J_N_MDTAP0Nk
#03 pc 00608bbe /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bb/droid/libringrtc_rffi.so Java_J_N_MmrhYXo_00024
#04 pc 006082e6 /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bb/droid/libringrtc_rffi.so Java_J_N_MmrhYXo_00024
#05 pc 0059fae6 /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bb/droid/libringrtc_rffi.so Java_J_N_MPIcGg4d
#06 pc 005a0316 /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bb/droid/libringrtc_rffi.so Java_J_N_MYxXRfyc


I/JobRunner: [JOB::60772f4b-66d4-4040-a788-bfe8219d72ef][StickerDownloadJob][JobRunner-Core-1] Job finished with result SUCCESS in 36 ms. (Time Since Submission: 592 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/CallManager: createPeerConnectionFactory(): audioConfig: AudioConfig{useOboe=false, useSoftwareAec=true, useSoftwareNs=true, useInputLowLatency=false, useInputVoiceComm=true}
I/JobRunner: [JOB::89259375-e6f7-45c8-a4e6-488cddb33ce8][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 36 ms. (Time Since Submission: 593 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/CallManager: CallManager():
I/ringrtc: call_manager.rs:656: RingRTC v2.77.0
I/ringrtc: call_manager.rs:661: WebRTC v8037h
W/FontFileMap: Couldn't read names file.
D/FontFileMap: Creating a new font file map.
I/JobRunner: [JOB::8139b9fb-334e-4734-90a3-0e84dc649fb1][StickerDownloadJob][JobRunner-Core-1] Running job. (Time Since Submission: 602 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b054c36e-117e-4062-97a2-01d0bb598a32][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 45 ms. (Time Since Submission: 604 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::83324408-b35b-42b4-8d6f-a7f1106b8a80][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 603 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::851570de-c264-44d2-a43b-c72481a7e328][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 605 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::c3ba7366-f05b-49d7-9ec6-18c1e3af3a05][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 54 ms. (Time Since Submission: 614 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/SignalCallManager: [call-manager-init] egl: 3866, call-manager: 68, total: 3964 on signal-bounded-1
I/CallManager: addAsset(): by content
I/ringrtc: call_manager.rs:714: Adding asset for asset group opus-dred
I/CallingAssets: Registered calling asset: calling-dred_weights-1_6_1-f4aed08a.bin
I/JobRunner: [JOB::626e3c05-ac1d-4cf7-84ce-639527c2a2c8][CallingAssetsDownloadJob][JobRunner-Temp-3] Job finished with result SUCCESS in 687 ms. (Time Since Submission: 4052 ms, Lifespan: 259200000 ms, Run Attempt: 1/5, Queue: null)
D/Fonts: Getting Script for LATIN
I/JobRunner: [JOB::f405c134-53c9-4962-951b-7c782574fd2b][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 83 ms. (Time Since Submission: 644 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/FontFileMap: Couldn't read names file.
D/FontFileMap: Creating a new font file map.
I/JobRunner: [JOB::8855128e-3c1e-4ede-97e1-ffe4fc572628][StickerDownloadJob][JobRunner-Temp-8] Running job. (Time Since Submission: 646 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::851570de-c264-44d2-a43b-c72481a7e328][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 43 ms. (Time Since Submission: 648 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::a03fefe6-f5cb-4fdb-a847-1fd4750b5591][StickerDownloadJob][JobRunner-Temp-2] Running job. (Time Since Submission: 648 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::cd2ab750-dc9d-4886-ae9a-ed6803bf7aa8][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 650 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::fbab41d3-9761-40a9-9119-7d40a3becc23][StickerDownloadJob][JobRunner-Temp-3] Running job. (Time Since Submission: 651 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::8139b9fb-334e-4734-90a3-0e84dc649fb1][StickerDownloadJob][JobRunner-Core-1] Job finished with result SUCCESS in 56 ms. (Time Since Submission: 658 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::16f24668-b8e5-423c-982f-6e22d8be964e][StickerDownloadJob][JobRunner-Core-1] Running job. (Time Since Submission: 659 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ff824076-2478-4101-9671-a99810685d24][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 104 ms. (Time Since Submission: 666 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::18ac2c76-42b8-428d-abf6-390c26414af0][StickerDownloadJob][JobRunner-Temp-7] Running job. (Time Since Submission: 665 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::83324408-b35b-42b4-8d6f-a7f1106b8a80][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 67 ms. (Time Since Submission: 670 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/FontFileMap: Couldn't read names file.
D/FontFileMap: Creating a new font file map.
I/JobRunner: [JOB::1a80a3ab-beae-4234-897f-e81f7833afaf][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 671 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Finished download, ********-****-****-****-*********3b6
D/Fonts: Getting Script for LATIN
I/JobRunner: [JOB::37aca0b1-4d0c-4b82-8a46-d257fccb2760][StickerDownloadJob][JobRunner-Temp-1] Job finished with result SUCCESS in 103 ms. (Time Since Submission: 675 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Finished download, ********-****-****-****-*********e52
I/JobRunner: [JOB::40d17d01-ae3b-4222-ab6d-de8c3fd58f85][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 676 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::8bcde78f-b278-456f-bbe3-febb15a77a3e][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 120 ms. (Time Since Submission: 678 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Finished download, ********-****-****-****-*********db0
I/JobRunner: [JOB::107eb882-1c37-4046-8686-22fd7a29deda][StickerDownloadJob][JobRunner-Core-2] Job finished with result SUCCESS in 119 ms. (Time Since Submission: 681 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::4963f252-34b3-4e6c-99d6-756ab7ad8d3a][StickerDownloadJob][JobRunner-Temp-4] Running job. (Time Since Submission: 682 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::2b2cbe91-6d3f-4928-95e8-5e225752a3cd][StickerDownloadJob][JobRunner-Core-4] Job finished with result SUCCESS in 136 ms. (Time Since Submission: 699 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::a03fefe6-f5cb-4fdb-a847-1fd4750b5591][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 51 ms. (Time Since Submission: 699 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::fbab41d3-9761-40a9-9119-7d40a3becc23][StickerDownloadJob][JobRunner-Temp-3] Job finished with result SUCCESS in 49 ms. (Time Since Submission: 700 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/FontFileMap: Modifying existing font file map.
D/Fonts: Finished download, ********-****-****-****-*********4ab
I/JobRunner: [JOB::16f24668-b8e5-423c-982f-6e22d8be964e][StickerDownloadJob][JobRunner-Core-1] Job finished with result SUCCESS in 50 ms. (Time Since Submission: 709 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/FontFileMap: Modifying existing font file map.
I/JobRunner: [JOB::8855128e-3c1e-4ede-97e1-ffe4fc572628][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 70 ms. (Time Since Submission: 716 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::cd2ab750-dc9d-4886-ae9a-ed6803bf7aa8][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 67 ms. (Time Since Submission: 717 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::88fb79cb-5a7f-4d5f-8c9d-1e589cc6c0e6][StickerDownloadJob][JobRunner-Core-2] Running job. (Time Since Submission: 717 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::9477f08e-b591-4934-a7cd-978f67fdd206][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 720 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::4963f252-34b3-4e6c-99d6-756ab7ad8d3a][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 41 ms. (Time Since Submission: 723 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Finished download, ********-****-****-****-*********02f
I/JobRunner: [JOB::a23e744d-7e09-4e0e-997a-bcc751214ae0][FontDownloaderJob][JobRunner-Temp-5] Job finished with result SUCCESS in 774 ms. (Time Since Submission: 4142 ms, Lifespan: 2592000000 ms, Run Attempt: 1/Unlimited, Queue: null)
I/JobRunner: [JOB::1a80a3ab-beae-4234-897f-e81f7833afaf][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 64 ms. (Time Since Submission: 735 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::88fb79cb-5a7f-4d5f-8c9d-1e589cc6c0e6][StickerDownloadJob][JobRunner-Core-2] Job finished with result SUCCESS in 23 ms. (Time Since Submission: 740 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::40d17d01-ae3b-4222-ab6d-de8c3fd58f85][StickerDownloadJob][JobRunner-Temp-1] Job finished with result SUCCESS in 66 ms. (Time Since Submission: 742 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::18ac2c76-42b8-428d-abf6-390c26414af0][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 77 ms. (Time Since Submission: 742 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::9477f08e-b591-4934-a7cd-978f67fdd206][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 32 ms. (Time Since Submission: 752 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobManager: onConstraintMet(StickersNotDownloadingConstraint)
W/EmojiFiles: Could not read current emoji version from disk.
java.io.FileNotFoundException: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_emoji/.version (No such file or directory)
	at java.base/java.io.FileInputStream.open0(Native Method)
	at java.base/java.io.FileInputStream.open(FileInputStream.java:216)
	at java.base/java.io.FileInputStream.<init>(FileInputStream.java:157)
	at kotlin.text.StringsKt__IndentKt.createFor(Unknown Source)
	at org.signal.emoji.EmojiFilesKt.getInputStream(Unknown Source)
	at org.signal.emoji.EmojiFilesKt.access$getInputStream(Unknown Source)
	at org.signal.emoji.EmojiFiles$Version$Companion.readVersion(Unknown Source)
	at org.signal.emoji.EmojiFiles$Version$Companion.readVersion$default(Unknown Source)
	at org.signal.emoji.EmojiFiles$Version$Companion.readVersion(Unknown Source)
	at org.signal.emoji.EmojiFiles$Version.readVersion(Unknown Source)
	at org.thoughtcrime.securesms.jobs.DownloadLatestEmojiDataJob.clearOldEmojiData(Unknown Source)
	at org.thoughtcrime.securesms.jobs.DownloadLatestEmojiDataJob.onRun(Unknown Source)
	at org.thoughtcrime.securesms.jobs.BaseJob.run(Unknown Source)
	at org.thoughtcrime.securesms.jobmanager.JobRunner.run(Unknown Source)
	at org.thoughtcrime.securesms.jobmanager.JobRunner.run(Unknown Source)

D/EmojiFiles: Version does not exist.
D/DownloadLatestEmojiData: Deleting old folders of emoji data
D/EmojiFiles: Verifying all name files exist.
D/EmojiFiles: All names exist? true
I/JobRunner: [JOB::47e7ebd6-7ac7-41dc-aa40-5956739db946][DownloadLatestEmojiDataJob][JobRunner-Core-3] Job finished with result SUCCESS in 4731 ms. (Time Since Submission: 4773 ms, Lifespan: 86400000 ms, Run Attempt: 1/5, Queue: EmojiDownloadJobs)
D/ProfileInstaller: Installing profile for org.thoughtcrime.securesms
D/MemoryTracker: The system increased our app JVM heap from 164626432 (157.00 MiB) to 231735296 (221.00 MiB)
W/FrameRateTracker: Bad frame! Took 252 ms (15 dropped frames, or 3.95 FPS)
W/FrameRateTracker: Bad frame! Took 2147 ms (128 dropped frames, or 0.47 FPS)
D/MemoryTracker: Used memory has decreased from 156359568 (149.12 MiB) to 112766728 (107.54 MiB)
D/RegistrationRepository: [saveFlowState] Saving flow state: RegistrationFlowState(backStack=Welcome, Permissions(nextRoute=PhoneNumberEntry), sessionMetadata=null, sessionE164=null, submittedVerificationCode=null, accountEntropyPool=null, aci=null, storageCapable=false, isPhoneNumberlessAccount=false, temporaryMasterKey=null, preExistingRegistrationData=null, doNotAttemptRecoveryPassword=false, pendingRestoreOption=null, unverifiedRestoredAep=null, restoreMethodToken=null, lastSmsVerificationCodeRequest=null, lastCallVerificationCodeRequest=null, isRestoringNavigation=false)
W/RegistrationRepository: [saveFlowState] Failed to save flow state.
java.lang.NullPointerException: Cannot invoke "String.startsWith(String)" because "<parameter1>" is null
	at android.net.Uri$Builder.appendEncodedPath(Uri.java:104)
	at android.net.Uri$Builder.appendPath(Uri.java:103)
	at org.signal.core.util.contentproviders.BlobProvider.buildUri(Unknown Source)
	at org.signal.core.util.contentproviders.BlobProvider.writeBlobSpecToDiskAsync(Unknown Source)
	at org.signal.core.util.contentproviders.BlobProvider.writeBlobSpecToDisk(Unknown Source)
	at org.thoughtcrime.securesms.registration.v2.AppRegistrationStorageController$writeRegistrationData$2.invokeSuspend(Unknown Source)
	at org.thoughtcrime.securesms.registration.v2.AppRegistrationStorageController$writeRegistrationData$2.invoke(Unknown Source)
	at org.thoughtcrime.securesms.registration.v2.AppRegistrationStorageController$writeRegistrationData$2.invoke(Unknown Source)
	at okio.Okio__JvmOkioKt.startUndspatched(Unknown Source)
	at kotlinx.coroutines.AwaitKt.withContext(Unknown Source)
	at org.thoughtcrime.securesms.registration.v2.AppRegistrationStorageController.writeRegistrationData(Unknown Source)
	at org.thoughtcrime.securesms.registration.v2.AppRegistrationStorageController.access$writeRegistrationData(Unknown Source)
	at org.thoughtcrime.securesms.registration.v2.AppRegistrationStorageController$updateInProgressRegistrationData$2.invokeSuspend(Unknown Source)
	at org.thoughtcrime.securesms.registration.v2.AppRegistrationStorageController$updateInProgressRegistrationData$2.invoke(Unknown Source)
	at org.thoughtcrime.securesms.registration.v2.AppRegistrationStorageController$updateInProgressRegistrationData$2.invoke(Unknown Source)
	at okio.Okio__JvmOkioKt.startUndspatched(Unknown Source)
	at kotlinx.coroutines.AwaitKt.withContext(Unknown Source)
	at org.thoughtcrime.securesms.registration.v2.AppRegistrationStorageController.updateInProgressRegistrationData(Unknown Source)
	at org.signal.core.ui.compose.Tooltips$Popup$4$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.ResumeUndispatchedRunnable.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

```
