SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.media.AudioManager.getAudioDevicesForAttributes()
- audio effects (Loudness Enhancer): settings kept, the sound is not changed

## Exploring (taps on the app's screens)
- tap 'History' -> nothing changed
- tap 'Stats' -> nothing changed
- tap 'GET INTO THE SPIRIT' -> nothing changed
- tap 'The holiday season' -> nothing changed
- tap 'Christmas Hits' -> the screen changed
- tap '89 songs' -> nothing changed
- tap 'Shuffle' -> the screen changed
- tap 'Radio' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.zionhuang.music density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ExoPlayerImpl: Init 16eccb2e [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 126945f9 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
W/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
I/MediaController: Init 6ebf0f36 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
I/MediaController: Init 1cb37ee4 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: audio effects (Loudness Enhancer): settings kept, the sound is not changed
D/ProfileInstaller: Installing profile for com.zionhuang.music
E/LoadTask: Unexpected exception loading stream
  D1.X: Unknown error
      at L2.I.h(Unknown Source)
      at J1.F.c(Unknown Source)
      at J1.G.c(Unknown Source)
      at W1.J.a(Unknown Source)
      at Z1.j.run(Unknown Source)
      at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
      at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
      at java.base/java.lang.Thread.run(Thread.java:840)
  Caused by: T4.e: Client request(POST https://music.youtube.com/youtubei/v1/player?key=AIzaSyAOghZGza2MQSZkY_zfZ370N-PUdXEo8AI&prettyPrint=false) invalid: 400 Bad Request. Text: "{
    "error": {
      "code": 400,
      "message": "Precondition check failed.",
      "errors": [
        {
          "message": "Precondition check failed.",
          "domain": "global",
          "reason": "failedPrecondition"
        }
      ],
      "status": "FAILED_PRECONDITION"
    }
  }
  "
      at T4.i.q(Unknown Source)
      at y5.a.j(Unknown Source)
      at Q5.J.run(Unknown Source)
      at H3.t.run(Unknown Source)
      at Y5.i.run(Unknown Source)
      at Y5.a.run(Unknown Source)

E/ExoPlayerImplInternal: Playback error
  N1.l: Source error
      at N1.l.c(Unknown Source)
      at N1.E.j(Unknown Source)
      at N1.E.handleMessage(Unknown Source)
      at android.os.Handler.dispatchMessage(Handler.java:83)
      at android.os.Handler$Task.run(Handler.java:38)
      at android.os.Looper.loop(Looper.java:39)
      at android.os.HandlerThread.run(HandlerThread.java:14)
  Caused by: Z1.l: Unexpected X: Unknown error
      at Z1.j.run(Unknown Source)
      at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
      at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
      at java.base/java.lang.Thread.run(Thread.java:840)
  Caused by: D1.X: Unknown error
      at L2.I.h(Unknown Source)
      at J1.F.c(Unknown Source)
      at J1.G.c(Unknown Source)
      at W1.J.a(Unknown Source)
      ... 4 more
  Caused by: T4.e: Client request(POST https://music.youtube.com/youtubei/v1/player?key=AIzaSyAOghZGza2MQSZkY_zfZ370N-PUdXEo8AI&prettyPrint=false) invalid: 400 Bad Request. Text: "{
    "error": {
      "code": 400,
      "message": "Precondition check failed.",
      "errors": [
        {
          "message": "Precondition check failed.",
          "domain": "global",
          "reason": "failedPrecondition"
        }
      ],
      "status": "FAILED_PRECONDITION"
    }
  }
  "
      at T4.i.q(Unknown Source)
      at y5.a.j(Unknown Source)
      at Q5.J.run(Unknown Source)
      at H3.t.run(Unknown Source)
      at Y5.i.run(Unknown Source)
      at Y5.a.run(Unknown Source)

```
