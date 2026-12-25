SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 20000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 50% 61%` -> ok
- `wait 4000` -> ok
- `shot 1-menu` -> saved 1-menu.png
- `tapxy 50% 45%` -> ok
- `wait 2000` -> ok
- `tapxy 50% 45%` -> ok
- `wait 2000` -> ok
- `shot 2-playing` -> saved 2-playing.png
- `wait 3000` -> ok
- `shot 3-later` -> saved 3-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 245 in SurfaceView 1170x2289, 59 colours on screen

## Missing Android features hit
- android.media.AudioManager.startBluetoothSco()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)
- ads start (test devices , child -1, under age -1, rating , consent false, tracking prompt false)
- ads load interstitial 1 ca-app-pub-3940256099942544/4411468910
- ads load rewarded 2 ca-app-pub-3940256099942544/1712485313

## Log (last 200 lines)
```
droid: start fr.solodesign.jumpball density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: full screen on
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid-missing: android.media.AudioManager.startBluetoothSco()
audio: pcm stream 24000 Hz, 2 ch, buffer 2048 frames
audio: pcm peak 0.0 after 3 writes
audio: pcm peak 0.0 after 30 writes
droid-gms: ads: no iPhone ad codes were given to the converter, so Google's test ads show (they earn nothing)
droid-ads: starting Google's iPhone ads kit (app ca-app-pub-3940256099942544~1458002511)
headless: ads start (test devices , child -1, under age -1, rating , consent false, tracking prompt false)
droid-ads: iPhone ads kit started
droid-ads: interstitial ca-app-pub-6517994178251080/2372633151 -> ca-app-pub-3940256099942544/4411468910
headless: ads load interstitial 1 ca-app-pub-3940256099942544/4411468910
droid-ads: rewarded ca-app-pub-6517994178251080/9721807424 -> ca-app-pub-3940256099942544/1712485313
headless: ads load rewarded 2 ca-app-pub-3940256099942544/1712485313
droid-ads: interstitial loaded
droid-ads: rewarded loaded
audio: pcm peak 0.08 after 300 writes
```
