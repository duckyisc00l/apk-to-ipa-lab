SUMMARY: PASS

## Steps
- `wait 1500` -> ok
- `shot 01-start` -> saved 01-start.png
- `dump 01-start` -> saved 01-start.tree.txt
- `expect text:Translated from Android` -> PASS
- `expect text:Count: 0` -> PASS
- `tap text:+1` -> ok
- `tap text:+1` -> ok
- `tap text:+1` -> ok
- `expect text:Count: 3` -> PASS
- `tap text:Say hi` -> ok
- `expect text:Type a name first` -> PASS
- `type class:EditText Jordan` -> ok
- `tap text:Say hi` -> ok
- `expect text:Hi Jordan!` -> PASS
- `tap text:Dark card` -> ok
- `shot 02-dark` -> saved 02-dark.png
- `tap text:L` -> ok
- `tap text:Reset` -> ok
- `expect text:Reset the counter?` -> PASS
- `shot 03-dialog` -> saved 03-dialog.png
- `tap text:OK` -> ok
- `expect text:Count: 0` -> PASS
- `tap text:Open list` -> ok
- `wait 500` -> ok
- `expect text:Banana` -> PASS
- `shot 04-list` -> saved 04-list.png
- `tap text:Banana` -> ok
- `wait 500` -> ok
- `expect text:Picked: Banana` -> PASS
- `tap text:Draw dots` -> ok
- `wait 500` -> ok
- `tap class:DotView` -> ok
- `shot 05-draw` -> saved 05-draw.png
- `back` -> ok
- `wait 500` -> ok
- `expect text:Picked: Banana` -> PASS
- `tap text:Small` -> ok
- `wait 300` -> ok
- `shot 06-spinner` -> saved 06-spinner.png
- `tap text:Large` -> ok
- `expect text:Large` -> PASS
- `expectnot text:Small` -> PASS
- `wait 300` -> ok
- `tap text:About` -> ok
- `expect text:Lab Check lab.droid.check` -> PASS
- `tap text:OK` -> ok
- `shot 07-end` -> saved 07-end.png
- `tap text:Notes` -> ok
- `wait 500` -> ok
- `expect text:First note from SQLite` -> PASS
- `expect text:Stars: 3` -> PASS
- `expect text:1 note, version 2` -> PASS
- `type class:EditText Milk and bread` -> ok
- `tap text:Add note` -> ok
- `wait 300` -> ok
- `expect text:Milk and bread` -> PASS
- `expect text:2 notes, version 2` -> PASS
- `shot 08-notes` -> saved 08-notes.png
- `long text:First note from SQLite` -> ok
- `wait 300` -> ok
- `expectnot text:First note from SQLite` -> PASS
- `expect text:1 note, version 2` -> PASS
- `back` -> ok
- `wait 300` -> ok
- `tap text:Notes` -> ok
- `wait 300` -> ok
- `expect text:Milk and bread` -> PASS
- `shot 09-notes-again` -> saved 09-notes-again.png
- `back` -> ok
- `wait 300` -> ok
- `tap text:3D` -> ok
- `wait 2000` -> ok
- `expect text:3D frames: 30+` -> PASS
- `shot 10-gl` -> saved 10-gl.png
- `back` -> ok
- `wait 300` -> ok
- `tap text:Typing` -> ok
- `wait 500` -> ok
- `tap text:Open terminal` -> ok
- `keys ls\b\bpwd\n` -> ok (typed into TermView)
- `expect text:term: pwd/` -> PASS
- `tap text:Open search` -> ok
- `keys cafe\b\bfé` -> ok (typed into FieldView)
- `expect text:field: café (cursor 4)` -> PASS
- `keys \n` -> ok (typed into FieldView)
- `expect text:searched: café` -> PASS
- `shot 11-typing` -> saved 11-typing.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 13 views measured
- one-view relayout: 0.01 ms, 6 views measured

## Notes (system actions)
- GL context ES 2
- GL surface in GLSurfaceView (depth 16, stencil 0)
- GL surface released after 39 frames

## Log (last 200 lines)
```
droid: start lab.droid.check density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/LabCheck: obb dir /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/Android/obb/lab.droid.check: []
audio: pcm stream 44100 Hz, 1 ch, buffer 1764 frames
I/LabCheck: audiotrack played 11025 of 11025 frames
audio: decoder audio/mpeg 44100 Hz x1
I/LabCheck: mediacodec output {sample-rate=44100, pcm-encoding=2, mime=audio/raw, channel-count=1}
I/LabCheck: mediacodec decoded 21 mp3 frames to 24192 samples, peak 0
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/tone.wav
I/LabCheck: mediaplayer ready, duration 250 ms
droid-toast: Type a name first
droid-toast: Hello, Jordan
headless: GL context ES 2
headless: GL surface in GLSurfaceView (depth 16, stencil 0)
headless: GL frame 1 (10 GL calls so far)
headless: GL surface released after 39 frames
bench: keyboard up for lab.droid.check.TypingActivity$TermView (input type 0x0, action 0)
bench: keyboard up for lab.droid.check.TypingActivity$FieldView (input type 0x1, action 3)
```
