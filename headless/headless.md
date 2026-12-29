SUMMARY: PASS

## Steps
- `wait 12000` -> ok
- `shot 01-checks` -> saved 01-checks.png
- `dump 01-checks` -> saved 01-checks.tree.txt
- `notifytap Check notification | Reply | hi from the bench` -> ok
- `wait 800` -> ok
- `notifytap Check notification | Mark done` -> ok
- `wait 800` -> ok
- `notifytap Check notification` -> ok
- `wait 1500` -> ok
- `shot 02-tapped` -> saved 02-tapped.png
- `dump 02-tapped` -> saved 02-tapped.tree.txt
- `expect text:PASS notification tap` -> PASS
- `back` -> ok
- `wait 800` -> ok
- `tile 0` -> ok
- `wait 2500` -> ok
- `sms +15550100 | You WIN a free cruise, reply YES` -> junk
- `sms Bank | Your code is 123456, good for ten minutes and longer than one part of a text message can hold` -> allowed
- `pad connect` -> ok
- `pad A` -> ok
- `pad stick 0.6 0` -> ok
- `wait 500` -> ok
- `dump 03-all` -> saved 03-all.tree.txt
- `expectnot text:FAIL` -> PASS
- `expect text:PASS notification posted` -> PASS
- `expect text:PASS notification reply` -> PASS
- `expect text:PASS notification button` -> PASS
- `expect text:PASS haptics` -> PASS
- `expect text:PASS alarm clock` -> PASS
- `expect text:PASS alarm` -> PASS
- `expect text:PASS job` -> PASS
- `expect text:PASS work` -> PASS
- `expect text:PASS biometric` -> PASS
- `expect text:PASS keyguard` -> PASS
- `expect text:PASS sms send` -> PASS
- `expect text:PASS contacts query` -> PASS
- `expect text:PASS contact pick` -> PASS
- `expect text:PASS calendar query` -> PASS
- `expect text:PASS calendar delete` -> PASS
- `expect text:PASS calendar insert intent` -> PASS
- `expect text:PASS speech` -> PASS
- `expect text:PASS speech intent` -> PASS
- `expect text:PASS print` -> PASS
- `expect text:PASS foreground service` -> PASS
- `expect text:PASS tile click` -> PASS
- `expect text:PASS spam filter junk` -> PASS
- `expect text:PASS spam filter clean` -> PASS
- `expect text:PASS gamepad connect` -> PASS
- `expect text:PASS gamepad button` -> PASS
- `expect text:PASS gamepad stick` -> PASS
- `expect text:PASS bonjour find` -> PASS
- `expect text:PASS bonjour announce` -> PASS
- `expect text:PASS bluetooth scan` -> PASS
- `expect text:PASS bluetooth read` -> PASS
- `expect text:PASS bluetooth notify` -> PASS

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 47 views measured
- one-view relayout: 0.09 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.featcheck density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
headless: notification Check notification / Tap me, or use a button [Mark done, Reply]
I/FeatCheck: PASS notification posted: with 2 buttons
headless: feature haptic tap 4
headless: feature vibration [0, 80, 60, 120]
headless: feature haptic tap 0
I/FeatCheck: PASS haptics: feedback true, amplitude control true
headless: feature alarm clock Tue Dec 29 22:45:25 UTC 2026
droid: alarm clock at Tue Dec 29 22:45:25 UTC 2026 (iPhone alarm)
I/FeatCheck: PASS alarm clock: next at Tue Dec 29 22:45:25 UTC 2026
headless: feature alarm clock cleared
droid: alarm clock cleared (iPhone alarm)
I/FeatCheck: PASS work: WorkManager ran the worker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e980bc67-a0d0-4f7e-b728-7918dcc66bcb, tags={ lab.featcheck.Worker1 } ]
I/FeatCheck: INFO biometric available: yes
headless: feature unlock asked: Unlock Feat Check. Confirm it's you
I/FeatCheck: PASS biometric: type 2
I/FeatCheck: PASS job: ran job 42
I/FeatCheck: PASS alarm: rang
headless: feature unlock asked: Confirm. Enter your passcode (passcode allowed)
I/FeatCheck: INFO tile listening: label Feat tile, state 1
I/FeatCheck: PASS keyguard: result -1
droid: text to [+15550100] goes to the Messages compose sheet for the person to send
headless: feature text compose sheet to [+15550100]: Hello from Feat Check
I/FeatCheck: PASS sms send: the person sent it
I/FeatCheck: PASS contacts query: 2 numbers: Ada Lovelace +44 20 7946 0123; Alan Turing +44 161 496 0000; 
headless: feature contact picker (phone)
I/FeatCheck: PASS contact pick: Ada Lovelace Ada Lovelace from content://com.android.contacts/data/121870806261418
I/FeatCheck: INFO calendar events this week: 1: Dentist; 
headless: feature calendar insert: Feat Check event
I/FeatCheck: PASS calendar query: inserted content://com.android.calendar/events/76280296311360
I/FeatCheck: PASS calendar delete: removed it again
headless: feature event editor: Lunch with Ada at Wed Dec 30 21:45:26 UTC 2026
D/ProfileInstaller: Installing profile for lab.featcheck
I/FeatCheck: PASS calendar insert intent: result -1
headless: feature speech listening
I/FeatCheck: INFO speech partial: [hello from]
I/FeatCheck: PASS speech: heard: [hello from the bench, hello from the bank]
headless: feature dictation sheet: Say something
I/FeatCheck: PASS speech intent: heard: [hello from the bench]
headless: feature brightness 0.8
I/FeatCheck: INFO brightness: asked for 0.8
headless: live activity 42 Feat Check download / 0% of 3 files
droid: print Feat Check page: 6552 bytes of PDF to the print sheet
headless: feature print sheet: Feat Check page, 6552 bytes of PDF
headless: feature bonjour search _ipp._tcp.
headless: feature bonjour announce Feat Check _featcheck._tcp. port 41234
I/FeatCheck: INFO bonjour search: _ipp._tcp
I/FeatCheck: PASS bonjour announce: as Feat Check
I/FeatCheck: PASS bonjour find: Bench ipp at /127.0.0.1:8631
headless: feature bonjour search stopped
I/FeatCheck: PASS print: the print sheet took the page
headless: feature bluetooth scan
headless: feature bluetooth scan stopped
I/FeatCheck: PASS bluetooth scan: D6:D1:5D:DD:91:A5 Bench HR rssi -58
headless: feature bluetooth connect 8F3C2A10-0000-4000-8000-000000000001
I/FeatCheck: PASS bluetooth read: battery 87%
headless: feature bluetooth notify 1 true
I/FeatCheck: PASS bluetooth notify: heart rate 73
headless: feature bluetooth disconnect
headless: feature bluetooth disconnect
notification 7: a1 -> broadcast Intent { act=lab.featcheck.REPLY cmp=lab.featcheck/.Receiver (has extras) }
I/FeatCheck: PASS notification reply: typed: hi from the bench
headless: live activity 42 Feat Check download / 50% of 3 files
notification 7: a0 -> broadcast Intent { act=lab.featcheck.DONE cmp=lab.featcheck/.Receiver }
I/FeatCheck: PASS notification button: Mark done ran
notification 7: tap -> activity Intent { act=android.intent.action.VIEW cmp=lab.featcheck/.TapActivity (has extras) }
I/FeatCheck: PASS notification tap: opened TapActivity
headless: live activity 42 ended
I/FeatCheck: PASS foreground service: ran to 100% and ended
I/FeatCheck: PASS tile click: now on
I/FeatCheck: PASS spam filter junk: blocked +15550100: You WIN a free cruise, reply YES
headless: spam filter: junk for +15550100
I/FeatCheck: PASS spam filter clean: let through Bank: 93 characters
headless: spam filter: allowed for Bank
droid: game controller 10 connected: Xbox Wireless Controller (player 1)
I/FeatCheck: PASS gamepad connect: Xbox Wireless Controller, player 1
I/FeatCheck: PASS gamepad button: A from device 10
I/FeatCheck: PASS gamepad stick: left stick x 0.6
```
