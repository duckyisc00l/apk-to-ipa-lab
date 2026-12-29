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
- tap response: median 7.3 ms, worst 13.3 ms over 3 taps
- frame rate after taps: 59.3 fps (3 of 270 frames dropped)

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
I/JobRunner: [JOB::a2bd1575-f2f9-4f87-97cf-da43bf3cc806][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 455 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::2f6eed38-4ab3-47ae-a82a-c52388503c73][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 41 ms. (Time Since Submission: 456 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::eeb465b0-e8d0-44a6-8bea-ff381b7beef7][StickerDownloadJob][JobRunner-Temp-8] Running job. (Time Since Submission: 456 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::1c92b4dd-7e51-4dec-8b18-740054385d36][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 50 ms. (Time Since Submission: 457 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::eb83dcc5-7c92-4b09-b128-638da27ed722][StickerDownloadJob][JobRunner-Temp-5] Job finished with result SUCCESS in 35 ms. (Time Since Submission: 458 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::06a06e6a-25e1-4a99-ae31-e66e0a62e8e8][StickerDownloadJob][JobRunner-Temp-5] Running job. (Time Since Submission: 457 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/DownloadLatestEmojiData: Version does not support our density.
I/JobRunner: [JOB::0543e6e7-45a5-438b-801e-a9ca61503fc8][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 36 ms. (Time Since Submission: 459 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::553b27c5-3ef4-46b7-bf1a-db9dc22c3395][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 462 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::6bf146a8-af7b-407e-bd8a-1c2c798f1602][StickerDownloadJob][JobRunner-Temp-2] Running job. (Time Since Submission: 464 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::704f9fed-0877-4d9e-871c-b5cd9447b337][StickerDownloadJob][JobRunner-Temp-3] Job finished with result SUCCESS in 34 ms. (Time Since Submission: 465 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::97b8c730-fc07-476e-be48-90ae43852fd0][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 29 ms. (Time Since Submission: 466 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::913bc642-c1eb-4dbe-8342-d47c7ea9ef2b][StickerDownloadJob][JobRunner-Temp-3] Running job. (Time Since Submission: 471 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b5971363-8108-4489-bc10-82aa558c22d2][StickerDownloadJob][JobRunner-Temp-7] Running job. (Time Since Submission: 472 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::d612de40-2068-4c0e-bea8-9d544f832442][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 55 ms. (Time Since Submission: 475 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::f1f96da1-7d20-4209-88f2-82732e799f00][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 474 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::553b27c5-3ef4-46b7-bf1a-db9dc22c3395][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 12 ms. (Time Since Submission: 474 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::329f5264-6a48-4305-af43-133bd0f1c383][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 473 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::9978fc4f-1ee1-43ab-b3fe-75cdd8bbf8b8][StickerDownloadJob][JobRunner-Temp-10] Job finished with result SUCCESS in 40 ms. (Time Since Submission: 479 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::a277e338-9aad-49cd-8867-00a384884923][StickerDownloadJob][JobRunner-Core-2] Job finished with result SUCCESS in 37 ms. (Time Since Submission: 482 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::52e43098-5c9b-4d58-8acb-11ebd4bc59d7][StickerDownloadJob][JobRunner-Core-2] Running job. (Time Since Submission: 478 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::a2bd1575-f2f9-4f87-97cf-da43bf3cc806][StickerDownloadJob][JobRunner-Temp-1] Job finished with result SUCCESS in 33 ms. (Time Since Submission: 488 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::6673ceaf-1da1-429f-ae30-210cc8d8c241][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 60 ms. (Time Since Submission: 489 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::eeb465b0-e8d0-44a6-8bea-ff381b7beef7][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 35 ms. (Time Since Submission: 491 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::8f920f88-814f-4412-819c-15384c31beb6][StickerDownloadJob][JobRunner-Core-4] Job finished with result SUCCESS in 57 ms. (Time Since Submission: 491 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::77e6f2a0-4b15-4379-980e-fccf54b0fbfe][StickerDownloadJob][JobRunner-Temp-10] Running job. (Time Since Submission: 487 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::02ef57cf-f08b-4a9b-9f54-53dfb2fafbdd][StickerDownloadJob][JobRunner-Temp-8] Running job. (Time Since Submission: 486 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b5971363-8108-4489-bc10-82aa558c22d2][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 20 ms. (Time Since Submission: 492 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::06a06e6a-25e1-4a99-ae31-e66e0a62e8e8][StickerDownloadJob][JobRunner-Temp-5] Job finished with result SUCCESS in 35 ms. (Time Since Submission: 492 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::09465a3d-1f32-4254-98c0-3c3d6007c64d][StickerDownloadJob][JobRunner-Temp-7] Running job. (Time Since Submission: 487 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::1d9f422f-893e-4252-b64b-35a8f871ba17][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 488 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::4fd6d44e-f1a4-49d3-8f9c-27742d80e394][StickerDownloadJob][JobRunner-Temp-4] Running job. (Time Since Submission: 488 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::f1f96da1-7d20-4209-88f2-82732e799f00][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 22 ms. (Time Since Submission: 496 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::913bc642-c1eb-4dbe-8342-d47c7ea9ef2b][StickerDownloadJob][JobRunner-Temp-3] Job finished with result SUCCESS in 27 ms. (Time Since Submission: 498 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::10a6f448-ed0f-4f17-8176-30eb836c10a6][StickerDownloadJob][JobRunner-Temp-5] Running job. (Time Since Submission: 491 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::329f5264-6a48-4305-af43-133bd0f1c383][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 24 ms. (Time Since Submission: 497 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::1fbffc17-706a-4318-8afa-fce9f720632b][StickerDownloadJob][JobRunner-Temp-3] Running job. (Time Since Submission: 493 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::6bf146a8-af7b-407e-bd8a-1c2c798f1602][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 36 ms. (Time Since Submission: 500 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::77b4e199-c2b6-49d8-96ec-72646970c7b7][StickerDownloadJob][JobRunner-Temp-2] Running job. (Time Since Submission: 494 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::77e9d43e-3451-45ae-9b89-840d0f0b8d2e][StickerDownloadJob][JobRunner-Core-4] Running job. (Time Since Submission: 495 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::7dd21ab8-9525-473a-ac06-767cccf83174][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 497 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::bbcd9d9f-af76-4826-93f6-4eabc57bf030][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 501 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Loaded manifest.
I/JobRunner: [JOB::10a6f448-ed0f-4f17-8176-30eb836c10a6][StickerDownloadJob][JobRunner-Temp-5] Job finished with result SUCCESS in 15 ms. (Time Since Submission: 506 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Getting Script for LATIN
D/Fonts: Loaded script for locale.
I/JobRunner: [JOB::a20fa525-0e6b-445e-b6cf-8369ceebfe7b][StickerDownloadJob][JobRunner-Temp-5] Running job. (Time Since Submission: 502 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/FontFileMap: Couldn't read names file.
D/Fonts: Could not find a task in progress. Returning new async.
I/JobRunner: [JOB::4fd6d44e-f1a4-49d3-8f9c-27742d80e394][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 22 ms. (Time Since Submission: 510 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::00c91bbe-9ef3-4d35-b9a9-760852ea4b83][StickerDownloadJob][JobRunner-Temp-4] Running job. (Time Since Submission: 504 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::02ef57cf-f08b-4a9b-9f54-53dfb2fafbdd][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 25 ms. (Time Since Submission: 511 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::0b149234-ea40-4208-86a7-590745b01fa2][StickerDownloadJob][JobRunner-Temp-8] Running job. (Time Since Submission: 506 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::1fbffc17-706a-4318-8afa-fce9f720632b][StickerDownloadJob][JobRunner-Temp-3] Job finished with result SUCCESS in 21 ms. (Time Since Submission: 514 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::1cc6a660-beba-41fa-aeab-83898e073a6c][StickerDownloadJob][JobRunner-Temp-3] Running job. (Time Since Submission: 509 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Getting Script for LATIN
I/FontVersion: Timeout interval not exceeded, using what we have.
I/FontVersion: Deleting 0 files
I/JobRunner: [JOB::77b4e199-c2b6-49d8-96ec-72646970c7b7][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 23 ms. (Time Since Submission: 517 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::2acebe87-d214-4bc0-98ab-c0d03a6a0673][StickerDownloadJob][JobRunner-Temp-2] Running job. (Time Since Submission: 512 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::7dd21ab8-9525-473a-ac06-767cccf83174][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 22 ms. (Time Since Submission: 519 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Loaded manifest.
D/Fonts: Getting Script for LATIN
D/Fonts: Loaded script for locale.
I/JobRunner: [JOB::44311715-3394-4df0-9704-7113079ffbb8][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 514 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/FontFileMap: Couldn't read names file.
D/Fonts: Could not find a task in progress. Returning new async.
D/Fonts: Getting Script for LATIN
I/FontVersion: Timeout interval not exceeded, using what we have.
I/FontVersion: Deleting 0 files
D/Fonts: Loaded manifest.
I/JobRunner: [JOB::77e9d43e-3451-45ae-9b89-840d0f0b8d2e][StickerDownloadJob][JobRunner-Core-4] Job finished with result SUCCESS in 27 ms. (Time Since Submission: 522 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::4490093e-a636-4326-b625-616562ea28e6][StickerDownloadJob][JobRunner-Core-4] Running job. (Time Since Submission: 517 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Getting Script for LATIN
D/Fonts: Loaded script for locale.
W/FontFileMap: Couldn't read names file.
D/Fonts: Could not find a task in progress. Returning new async.
D/Fonts: Getting Script for LATIN
I/FontVersion: Timeout interval not exceeded, using what we have.
I/FontVersion: Deleting 0 files
D/Fonts: Loaded manifest.
D/Fonts: Getting Script for LATIN
D/Fonts: Loaded script for locale.
W/FontFileMap: Couldn't read names file.
D/Fonts: Could not find a task in progress. Returning new async.
I/FontVersion: Timeout interval not exceeded, using what we have.
D/Fonts: Getting Script for LATIN
I/JobRunner: [JOB::1d9f422f-893e-4252-b64b-35a8f871ba17][StickerDownloadJob][JobRunner-Temp-1] Job finished with result SUCCESS in 40 ms. (Time Since Submission: 528 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::574f594b-07a3-4f69-9e28-6f3dabeaed99][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 522 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::52e43098-5c9b-4d58-8acb-11ebd4bc59d7][StickerDownloadJob][JobRunner-Core-2] Job finished with result SUCCESS in 57 ms. (Time Since Submission: 535 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::659879e8-3553-4433-9850-9a3333a64bfa][StickerDownloadJob][JobRunner-Core-2] Running job. (Time Since Submission: 526 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::a20fa525-0e6b-445e-b6cf-8369ceebfe7b][StickerDownloadJob][JobRunner-Temp-5] Job finished with result SUCCESS in 26 ms. (Time Since Submission: 528 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/FontVersion: Deleting 0 files
D/Fonts: Loaded manifest.
D/Fonts: Getting Script for LATIN
D/Fonts: Loaded script for locale.
W/FontFileMap: Couldn't read names file.
D/Fonts: Could not find a task in progress. Returning new async.
I/JobRunner: [JOB::6bf60af9-65ad-4786-b2c2-ef9d03db600d][StickerDownloadJob][JobRunner-Temp-5] Running job. (Time Since Submission: 531 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::00c91bbe-9ef3-4d35-b9a9-760852ea4b83][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 28 ms. (Time Since Submission: 532 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::6dcefd44-406e-43b3-8d02-d3a14cdf156e][StickerDownloadJob][JobRunner-Temp-4] Running job. (Time Since Submission: 533 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::bbcd9d9f-af76-4826-93f6-4eabc57bf030][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 41 ms. (Time Since Submission: 542 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::0b149234-ea40-4208-86a7-590745b01fa2][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 32 ms. (Time Since Submission: 538 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::81d9ddb1-1e77-4c51-83c0-e91297c34941][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 539 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b9016f4b-2f5b-4412-b85d-2eec39817eba][StickerDownloadJob][JobRunner-Temp-8] Running job. (Time Since Submission: 542 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::09465a3d-1f32-4254-98c0-3c3d6007c64d][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 65 ms. (Time Since Submission: 552 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::bf88ce5a-3138-4cf3-9181-625c62fe778a][StickerDownloadJob][JobRunner-Temp-7] Running job. (Time Since Submission: 546 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/FontFileMap: Couldn't read names file.
D/FontFileMap: Creating a new font file map.
I/JobRunner: [JOB::1cc6a660-beba-41fa-aeab-83898e073a6c][StickerDownloadJob][JobRunner-Temp-3] Job finished with result SUCCESS in 39 ms. (Time Since Submission: 548 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/FontFileMap: Couldn't read names file.
D/FontFileMap: Creating a new font file map.
I/JobRunner: [JOB::77e6f2a0-4b15-4379-980e-fccf54b0fbfe][StickerDownloadJob][JobRunner-Temp-10] Job finished with result SUCCESS in 74 ms. (Time Since Submission: 561 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ac31d264-e4e0-4907-9c6b-c8fd9b706d5c][StickerDownloadJob][JobRunner-Temp-3] Running job. (Time Since Submission: 550 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::04233ae0-f250-48dd-ad0d-823164d10668][StickerDownloadJob][JobRunner-Temp-10] Running job. (Time Since Submission: 506 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::44311715-3394-4df0-9704-7113079ffbb8][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 40 ms. (Time Since Submission: 554 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::4490093e-a636-4326-b625-616562ea28e6][StickerDownloadJob][JobRunner-Core-4] Job finished with result SUCCESS in 38 ms. (Time Since Submission: 555 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::2acebe87-d214-4bc0-98ab-c0d03a6a0673][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 47 ms. (Time Since Submission: 559 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::366ef10a-72ca-401b-9542-10f99a5d2677][StickerDownloadJob][JobRunner-Temp-2] Running job. (Time Since Submission: 514 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/FontFileMap: Couldn't read names file.
D/FontFileMap: Creating a new font file map.
I/JobRunner: [JOB::92fb4cf0-f7fb-4b8d-a084-24a35992afdb][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 514 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Finished download, ********-****-****-****-*********572
D/Fonts: Getting Script for LATIN
I/JobRunner: [JOB::1a46e72d-f47d-4174-b653-ba3f5a6127f3][StickerDownloadJob][JobRunner-Core-4] Running job. (Time Since Submission: 515 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Finished download, ********-****-****-****-*********5f1
I/JobRunner: [JOB::574f594b-07a3-4f69-9e28-6f3dabeaed99][StickerDownloadJob][JobRunner-Temp-1] Job finished with result SUCCESS in 42 ms. (Time Since Submission: 564 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Finished download, ********-****-****-****-*********98d
I/JobRunner: [JOB::659879e8-3553-4433-9850-9a3333a64bfa][StickerDownloadJob][JobRunner-Core-2] Job finished with result SUCCESS in 40 ms. (Time Since Submission: 566 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ce3f9fe6-f230-4837-8fea-aea516a82601][StickerDownloadJob][JobRunner-Core-2] Running job. (Time Since Submission: 521 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::d1728942-2483-428d-9e4e-e211e6f7febe][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 523 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::6bf60af9-65ad-4786-b2c2-ef9d03db600d][StickerDownloadJob][JobRunner-Temp-5] Job finished with result SUCCESS in 39 ms. (Time Since Submission: 570 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::e8c5ffe6-6911-4c3a-b562-8ecf94c09d4e][StickerDownloadJob][JobRunner-Temp-5] Running job. (Time Since Submission: 525 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::6dcefd44-406e-43b3-8d02-d3a14cdf156e][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 39 ms. (Time Since Submission: 572 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::81d9ddb1-1e77-4c51-83c0-e91297c34941][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 36 ms. (Time Since Submission: 575 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::e915fd62-dc71-4cc9-9533-1e49a050addc][StickerDownloadJob][JobRunner-Temp-4] Running job. (Time Since Submission: 530 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b9016f4b-2f5b-4412-b85d-2eec39817eba][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 36 ms. (Time Since Submission: 578 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ede258e3-84e5-4a12-b787-f5ae1732a9a4][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 533 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::eee59132-667c-4737-941f-106871b74bc9][StickerDownloadJob][JobRunner-Temp-8] Running job. (Time Since Submission: 535 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::bf88ce5a-3138-4cf3-9181-625c62fe778a][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 35 ms. (Time Since Submission: 581 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::0f6d2652-171c-4f52-8a68-f1afd2f8c23b][StickerDownloadJob][JobRunner-Temp-7] Running job. (Time Since Submission: 535 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
W/FontFileMap: Couldn't read names file.
D/FontFileMap: Creating a new font file map.
I/JobRunner: [JOB::04233ae0-f250-48dd-ad0d-823164d10668][StickerDownloadJob][JobRunner-Temp-10] Job finished with result SUCCESS in 30 ms. (Time Since Submission: 536 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/Fonts: Finished download, ********-****-****-****-*********07c
I/JobRunner: [JOB::4d1d5c8d-fc51-4e69-a4c1-ab8bd2836764][StickerDownloadJob][JobRunner-Temp-10] Running job. (Time Since Submission: 536 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ac31d264-e4e0-4907-9c6b-c8fd9b706d5c][StickerDownloadJob][JobRunner-Temp-3] Job finished with result SUCCESS in 32 ms. (Time Since Submission: 582 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::96ac7952-f064-4a49-a930-0b568ced98ff][StickerDownloadJob][JobRunner-Temp-3] Running job. (Time Since Submission: 537 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::1a46e72d-f47d-4174-b653-ba3f5a6127f3][StickerDownloadJob][JobRunner-Core-4] Job finished with result SUCCESS in 25 ms. (Time Since Submission: 540 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::0cfad951-bc74-47db-8412-bf3cf7bd5091][StickerDownloadJob][JobRunner-Core-4] Running job. (Time Since Submission: 539 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::92fb4cf0-f7fb-4b8d-a084-24a35992afdb][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 28 ms. (Time Since Submission: 542 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::366ef10a-72ca-401b-9542-10f99a5d2677][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 40 ms. (Time Since Submission: 554 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::1ad2ea22-98e3-459d-b2d1-254fcc157368][StickerDownloadJob][JobRunner-Temp-2] Running job. (Time Since Submission: 560 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::2f5dd0f5-ac6e-42ab-a766-4ecbe95271cb][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 562 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::d1728942-2483-428d-9e4e-e211e6f7febe][StickerDownloadJob][JobRunner-Temp-1] Job finished with result SUCCESS in 48 ms. (Time Since Submission: 571 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ce3f9fe6-f230-4837-8fea-aea516a82601][StickerDownloadJob][JobRunner-Core-2] Job finished with result SUCCESS in 50 ms. (Time Since Submission: 571 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::e8c5ffe6-6911-4c3a-b562-8ecf94c09d4e][StickerDownloadJob][JobRunner-Temp-5] Job finished with result SUCCESS in 47 ms. (Time Since Submission: 572 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::39434f2f-265e-49ae-adfb-00bbe084e0a0][StickerDownloadJob][JobRunner-Temp-5] Running job. (Time Since Submission: 571 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::6dcc52bf-535a-4c96-aed8-f022ead98f86][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 572 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::773c64e2-1847-4e0d-9372-32868da44a7d][StickerDownloadJob][JobRunner-Core-2] Running job. (Time Since Submission: 573 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/FontFileMap: Modifying existing font file map.
D/Fonts: Finished download, ********-****-****-****-*********69a
I/JobRunner: [JOB::7f445f6d-63cd-4c98-b895-8e6275c077a7][FontDownloaderJob][JobRunner-Core-3] Job finished with result SUCCESS in 657 ms. (Time Since Submission: 1496 ms, Lifespan: 2592000000 ms, Run Attempt: 1/Unlimited, Queue: null)
I/JobRunner: [JOB::e915fd62-dc71-4cc9-9533-1e49a050addc][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 53 ms. (Time Since Submission: 583 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::9d1023c5-74bd-49fb-9e77-0230ccdbd72b][StickerDownloadJob][JobRunner-Temp-4] Running job. (Time Since Submission: 581 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ad3bde96-18df-4640-ab87-f342b8f3edaa][StickerDownloadJob][JobRunner-Core-3] Running job. (Time Since Submission: 583 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::4d1d5c8d-fc51-4e69-a4c1-ab8bd2836764][StickerDownloadJob][JobRunner-Temp-10] Job finished with result SUCCESS in 50 ms. (Time Since Submission: 586 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::0f6d2652-171c-4f52-8a68-f1afd2f8c23b][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 52 ms. (Time Since Submission: 587 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b6fb7f64-94f8-41ec-9d11-10a1d6680dce][StickerDownloadJob][JobRunner-Temp-10] Running job. (Time Since Submission: 587 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::f1f0a771-2aee-44d2-a99a-ccc45a0fa983][StickerDownloadJob][JobRunner-Temp-7] Running job. (Time Since Submission: 588 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::0cfad951-bc74-47db-8412-bf3cf7bd5091][StickerDownloadJob][JobRunner-Core-4] Job finished with result SUCCESS in 50 ms. (Time Since Submission: 589 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ede258e3-84e5-4a12-b787-f5ae1732a9a4][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 59 ms. (Time Since Submission: 592 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::f413e60e-3c85-46b7-b058-cff0a2e99378][StickerDownloadJob][JobRunner-Core-4] Running job. (Time Since Submission: 591 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::fdbfd824-c1b3-4e30-897a-53a5eec6dcc1][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 592 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::eee59132-667c-4737-941f-106871b74bc9][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 61 ms. (Time Since Submission: 596 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::2f5dd0f5-ac6e-42ab-a766-4ecbe95271cb][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 33 ms. (Time Since Submission: 595 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::1ad2ea22-98e3-459d-b2d1-254fcc157368][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 35 ms. (Time Since Submission: 595 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::6dcc52bf-535a-4c96-aed8-f022ead98f86][StickerDownloadJob][JobRunner-Temp-1] Job finished with result SUCCESS in 24 ms. (Time Since Submission: 596 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::96ac7952-f064-4a49-a930-0b568ced98ff][StickerDownloadJob][JobRunner-Temp-3] Job finished with result SUCCESS in 61 ms. (Time Since Submission: 598 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::773c64e2-1847-4e0d-9372-32868da44a7d][StickerDownloadJob][JobRunner-Core-2] Job finished with result SUCCESS in 26 ms. (Time Since Submission: 599 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::39434f2f-265e-49ae-adfb-00bbe084e0a0][StickerDownloadJob][JobRunner-Temp-5] Job finished with result SUCCESS in 30 ms. (Time Since Submission: 601 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ad3bde96-18df-4640-ab87-f342b8f3edaa][StickerDownloadJob][JobRunner-Core-3] Job finished with result SUCCESS in 19 ms. (Time Since Submission: 602 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::9d1023c5-74bd-49fb-9e77-0230ccdbd72b][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 22 ms. (Time Since Submission: 603 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::f1f0a771-2aee-44d2-a99a-ccc45a0fa983][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 17 ms. (Time Since Submission: 605 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::f413e60e-3c85-46b7-b058-cff0a2e99378][StickerDownloadJob][JobRunner-Core-4] Job finished with result SUCCESS in 16 ms. (Time Since Submission: 607 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::fdbfd824-c1b3-4e30-897a-53a5eec6dcc1][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 19 ms. (Time Since Submission: 611 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b6fb7f64-94f8-41ec-9d11-10a1d6680dce][StickerDownloadJob][JobRunner-Temp-10] Job finished with result SUCCESS in 43 ms. (Time Since Submission: 630 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobManager: onConstraintMet(StickersNotDownloadingConstraint)
W/EmojiFiles: Could not read current emoji version from disk.
java.io.FileNotFoundException: /tmp/wide/Signal/out/headless/data/app_emoji/.version (No such file or directory)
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
I/JobRunner: [JOB::3cae3df0-c7f6-488d-8867-155fdcef18d4][DownloadLatestEmojiDataJob][JobRunner-Core-1] Job finished with result SUCCESS in 2011 ms. (Time Since Submission: 2038 ms, Lifespan: 86400000 ms, Run Attempt: 1/5, Queue: EmojiDownloadJobs)
D/MemoryTracker: The system increased our app JVM heap from 164626432 (157.00 MiB) to 239075328 (228.00 MiB)
D/ProfileInstaller: Installing profile for org.thoughtcrime.securesms
W/FrameRateTracker: Bad frame! Took 2133 ms (128 dropped frames, or 0.47 FPS)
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

D/MemoryTracker: Used memory has decreased from 108233752 (103.22 MiB) to 94338312 (89.97 MiB)
```
