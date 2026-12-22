SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.telecom.PhoneAccountHandle.<init>
- android.telecom.PhoneAccount$Builder.<init>
- android.telecom.PhoneAccount$Builder.setCapabilities()
- android.telecom.PhoneAccount$Builder.setHighlightColor()
- android.telecom.PhoneAccount$Builder.addSupportedUriScheme()
- android.telecom.PhoneAccount$Builder.build()
- android.telecom.TelecomManager.registerPhoneAccount()
- android.app.BroadcastOptions.makeBasic()

## Exploring (taps on the app's screens)
- tap 'All' -> nothing changed
- tap 'Groups' -> the screen changed
- tap 'Feeds' -> the screen changed
- tap 'Search or add' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 70 views measured
- one-view relayout: 0.48 ms, 64 views measured

## Speed on the bench (taps)
- tap response: median 1.3 ms, worst 13.7 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start cx.ring density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/y21: loadNativeLibrary
W/y21: System.loadLibrary
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.telecom.PhoneAccountHandle.<init>
droid-missing: android.telecom.PhoneAccount$Builder.<init>
droid-missing: android.telecom.PhoneAccount$Builder.setCapabilities()
droid-missing: android.telecom.PhoneAccount$Builder.setHighlightColor()
droid-missing: android.telecom.PhoneAccount$Builder.addSupportedUriScheme()
droid-missing: android.telecom.PhoneAccount$Builder.build()
droid-missing: android.telecom.TelecomManager.registerPhoneAccount()
D/a: Registered Telecom API with handle android.telecom.PhoneAccountHandle@78f0b870
D/a: bootstrapDaemon
D/a: bootstrapDaemon: START
I/mx0: Starting daemon ...
I/DRingService: onCreate
W/JamiApplicationUnifiedPush: onCreate()
D/UnifiedPush: DBStore version 1
D/rb: Copied file: ringtones/1 AfroNigeria.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/1 AfroNigeria.opus
D/rb: Copied file: ringtones/10 UrbanTrap.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/10 UrbanTrap.opus
D/rb: Copied file: ringtones/2 AfroNigeria.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/2 AfroNigeria.opus
D/rb: Copied file: ringtones/3 AcousticGuitar.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/3 AcousticGuitar.opus
D/rb: Copied file: ringtones/4 ElectricGuitar.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/4 ElectricGuitar.opus
D/rb: Copied file: ringtones/5 AcousticIndia.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/5 AcousticIndia.opus
D/rb: Copied file: ringtones/6 RingSoft.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/6 RingSoft.opus
D/rb: Copied file: ringtones/7 RingTribal.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/7 RingTribal.opus
D/rb: Copied file: ringtones/8 RingFirefly.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/8 RingFirefly.opus
D/rb: Copied file: ringtones/9 ElectroCloud.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/9 ElectroCloud.opus
D/UnifiedPush: Creating unifiedpush-connector
D/op3: Package=cx.ring
D/UnifiedPush: Generating WebPushKeys
droid-missing: android.app.BroadcastOptions.makeBasic()
E/JamiApplicationUnifiedPush: Can't start service
java.lang.NullPointerException: Cannot invoke "android.app.BroadcastOptions.setShareIdentityEnabled(boolean)" because "<parameter1>" is null
	at gc.e(Unknown Source)
	at ag4.e(Unknown Source)
	at ag4.d(Unknown Source)
	at op3.q(Unknown Source)
	at xh2.f(Unknown Source)
	at op3.t(Unknown Source)
	at op3.r(Unknown Source)
	at cx.ring.application.a.l(Unknown Source)
	at cx.ring.client.HomeActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/HomeActivity: No conversation Restored
D/HomeActivity: handleIntent: Intent { act=android.intent.action.MAIN cmp=cx.ring/.client.HomeActivity }
D/HomeActivity: onStart
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/RecyclerView: No adapter attached; skipping layout
I/ww1: connectivityChange() true
I/v5: setAccountsActive() running… true
D/a: onServiceConnected: cx.ring.service.DRingService
D/a: onServiceConnected: cx.ring.service.DRingService
I/DaemonNetworkMonitor: Default network changed to 100
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for cx.ring
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
```
