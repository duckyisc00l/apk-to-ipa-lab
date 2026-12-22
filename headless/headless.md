SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start com.unity3d.player.UnityPlayerActivity: java.lang.UnsatisfiedLinkError: 'void com.unity3d.player.UnityPlayer.nativeRestartActivityIndicator()'

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 17 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.bhalut.tropicalpuzzle density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Unity: Unable to find main
droid-crash: start com.unity3d.player.UnityPlayerActivity: java.lang.UnsatisfiedLinkError: 'void com.unity3d.player.UnityPlayer.nativeRestartActivityIndicator()'
	at com.unity3d.player.UnityPlayer.nativeRestartActivityIndicator(Native Method)
	at com.unity3d.player.UnityPlayer.resume(Unknown Source)
	at com.unity3d.player.UnityPlayerActivity.onResume(Unknown Source)
	at android.app.Activity.performResume(Activity.java:105)
	at android.app.Activity.performCreate(Activity.java:89)
	at lab.droid.Droid$10.run(Droid.java:178)
	at lab.droid.Droid.guard(Droid.java:322)
	at lab.droid.Droid.create(Droid.java:162)
	at lab.droid.Droid$9.run(Droid.java:156)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

```
