SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.telephony.PhoneStateListener.<init>
- system service phone
- BitmapShader

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.siggen density 3.0 screen 1170x2289
audio: pcm stream 48000 Hz, 1 ch, buffer 1920 frames
droid-missing: android.telephony.PhoneStateListener.<init>
droid-missing: system service phone
droid-missing: BitmapShader
audio: pcm peak 1.0 after 3 writes
```
