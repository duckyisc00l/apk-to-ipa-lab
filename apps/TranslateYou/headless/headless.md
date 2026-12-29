SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 3 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.speech.SpeechRecognizer.isRecognitionAvailable()

## Exploring (taps on the app's screens)
- tap 'Enter text' -> opened a menu or pop-up; keyboard came up, typed text showed
- tap 'Auto' -> opened a dialog
- tap 'English' -> opened a dialog
- tap 'Translate You' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.08 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 16.7 ms, worst 29.8 ms over 4 taps
- frame rate after taps: 59.8 fps (1 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.bnyro.translate density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/engine: Mozhi
I/OkHttp: --> GET https://mozhi.aryak.me/api/target_languages/?engine=google
I/OkHttp: --> END GET
droid-missing: android.speech.SpeechRecognizer.isRecognitionAvailable()
bench: keyboard up for r6 (input type 0x28001, action 6)
bench: keyboard up for r6 (input type 0x28001, action 6)
D/ProfileInstaller: Installing profile for com.bnyro.translate
bench: keyboard up for r6 (input type 0x28001, action 6)
bench: keyboard up for r6 (input type 0x28001, action 6)
I/OkHttp: <-- HTTP FAILED: java.net.SocketException: Network is unreachable. https://mozhi.aryak.me/api/target_languages/?engine=google (10261ms)
E/Fetching languages: java.net.SocketException: Network is unreachable
droid-toast: Network is unreachable
I/OkHttp: --> POST https://mozhi.aryak.me/api/translate/
I/OkHttp: Content-Type: multipart/form-data; boundary=6e110b27-cb98-4970-996e-3a224bc199b0
I/OkHttp: Content-Length: 715
I/OkHttp: 
I/OkHttp: --6e110b27-cb98-4970-996e-3a224bc199b0
Content-Disposition: form-data; name="engine"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

google
--6e110b27-cb98-4970-996e-3a224bc199b0
Content-Disposition: form-data; name="from"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

auto
--6e110b27-cb98-4970-996e-3a224bc199b0
Content-Disposition: form-data; name="to"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

en
--6e110b27-cb98-4970-996e-3a224bc199b0
Content-Disposition: form-data; name="text"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

a
--6e110b27-cb98-4970-996e-3a224bc199b0--

I/OkHttp: --> END POST (715-byte body)
I/OkHttp: --> POST https://mozhi.aryak.me/api/translate/
I/OkHttp: Content-Type: multipart/form-data; boundary=2d41a892-8753-4881-9d84-97e2ec859afe
I/OkHttp: Content-Length: 715
I/OkHttp: 
I/OkHttp: --2d41a892-8753-4881-9d84-97e2ec859afe
Content-Disposition: form-data; name="engine"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

google
--2d41a892-8753-4881-9d84-97e2ec859afe
Content-Disposition: form-data; name="from"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

auto
--2d41a892-8753-4881-9d84-97e2ec859afe
Content-Disposition: form-data; name="to"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

en
--2d41a892-8753-4881-9d84-97e2ec859afe
Content-Disposition: form-data; name="text"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

a
--2d41a892-8753-4881-9d84-97e2ec859afe--

I/OkHttp: --> END POST (715-byte body)
```
