SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.net.VpnService.<init>
- android.net.VpnService.onBind()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.mullvad.mullvadvpn density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/mullvad: ManagementService connection state: Closed
droid-missing: android.net.VpnService.<init>
I/mullvad: MullvadVpnService: onCreate
I/mullvad: Start daemon
I/mullvad: MullvadVpnService: Daemon initialized
I/mullvad: Start management service
I/mullvad: onBind: Intent { act=null cmp=net.mullvad.mullvadvpn/.app.service.MullvadVpnService }, bindCount: 1
droid-missing: android.net.VpnService.onBind()
I/mullvad: DaemonScreenEvent: Remove
I/mullvad: ManagementService connection state: Failed
E/mullvad: Get version info error
E/mullvad: Failed to fetch subscribe to events
java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
	at cn4.c(Unknown Source)
	at cn4.b(Unknown Source)
	at ho1.d(Unknown Source)
	at ho1.a(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at k82.a(Unknown Source)
	at an4.b(Unknown Source)
	at vm4.f(Unknown Source)
	at sm4.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	Suppressed: java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
		... 19 more
	Suppressed: java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
		... 19 more
	Suppressed: java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
		... 19 more
	Suppressed: java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
		... 19 more
	Suppressed: java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
		... 19 more

I/mullvad: Device is offline
E/mullvad: Get version info error
E/mullvad: Failed to fetch subscribe to events
java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
	at cn4.c(Unknown Source)
	at cn4.b(Unknown Source)
	at ho1.d(Unknown Source)
	at ho1.a(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at k82.a(Unknown Source)
	at an4.b(Unknown Source)
	at vm4.f(Unknown Source)
	at sm4.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	Suppressed: java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
		... 19 more
	Suppressed: java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
		... 19 more
	Suppressed: java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
		... 19 more

D/ProfileInstaller: Installing profile for net.mullvad.mullvadvpn
E/mullvad: Get version info error
E/mullvad: Failed to fetch subscribe to events
java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
	at cn4.c(Unknown Source)
	at cn4.b(Unknown Source)
	at ho1.d(Unknown Source)
	at ho1.a(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at k82.a(Unknown Source)
	at an4.b(Unknown Source)
	at vm4.f(Unknown Source)
	at sm4.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	Suppressed: java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
		... 19 more
	Suppressed: java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
		... 19 more

```
