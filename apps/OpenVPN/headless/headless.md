SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit
- android.net.VpnService.<init>
- android.net.VpnService.isAlwaysOn()

## Exploring (taps on the app's screens)
- tap 'Profiles' -> nothing changed
- tap 'Graph' -> the screen changed
- tap 'Settings' -> the screen changed
- tap 'FAQ' -> the screen changed; error: droid-crash: posted: java.lang.NoClassDefFoundError: Could not initialize class de.blinkt.openvpn.core.NativeUtils
- tap 'About' -> the screen changed
- tap 'Application behaviour' -> nothing changed
- tap 'Show log window' -> nothing changed
- tap 'OpenVPN 3 Core' -> nothing changed
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: posted: java.lang.NoClassDefFoundError: Could not initialize class de.blinkt.openvpn.core.NativeUtils

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 53 views measured
- one-view relayout: 0.13 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 1.3 ms, worst 40.2 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.blinkt.openvpn density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.blinkt.openvpn
droid-missing: android.net.VpnService.<init>
droid-missing: android.net.VpnService.isAlwaysOn()
droid-crash: posted: java.lang.NoClassDefFoundError: Could not initialize class de.blinkt.openvpn.core.NativeUtils
	at de.blinkt.openvpn.fragments.AboutFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.lambda$performCreateView$6$androidx_fragment_app_Fragment(Unknown Source)
	at androidx.fragment.app.Fragment$$ExternalSyntheticLambda18.run(Unknown Source)
	at androidx.fragment.app.FragmentTracer.trace(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execSingleAction(Unknown Source)
	at androidx.fragment.app.BackStackRecord.commitNow(Unknown Source)
	at androidx.viewpager2.adapter.FragmentStateAdapter.placeFragmentInViewHolder(Unknown Source)
	at androidx.viewpager2.adapter.FragmentStateAdapter.onViewAttachedToWindow(Unknown Source)
	at androidx.viewpager2.adapter.FragmentStateAdapter.onViewAttachedToWindow(Unknown Source)
	at androidx.recyclerview.widget.RecyclerView.dispatchChildAttached(Unknown Source)
	at androidx.recyclerview.widget.RecyclerView$6.addView(Unknown Source)
	at androidx.recyclerview.widget.ChildHelper.addView(Unknown Source)
	at androidx.recyclerview.widget.RecyclerView$LayoutManager.addViewInt(Unknown Source)
	at androidx.recyclerview.widget.RecyclerView$LayoutManager.addView(Unknown Source)
	at androidx.recyclerview.widget.RecyclerView$LayoutManager.addView(Unknown Source)
	at androidx.recyclerview.widget.LinearLayoutManager.layoutChunk(Unknown Source)
	at androidx.recyclerview.widget.LinearLayoutManager.fill(Unknown Source)
	at androidx.recyclerview.widget.LinearLayoutManager.scrollBy(Unknown Source)
	at androidx.recyclerview.widget.LinearLayoutManager.scrollHorizontallyBy(Unknown Source)
	at androidx.recyclerview.widget.RecyclerView.scrollStep(Unknown Source)
	at androidx.recyclerview.widget.RecyclerView$SmoothScroller.onAnimation(Unknown Source)
	at androidx.recyclerview.widget.RecyclerView$ViewFlinger.run(Unknown Source)
	at lab.droid.Droid.guard(Droid.java:355)
	at android.view.View$26.run(View.java:1020)
	at lab.droid.Frames.frame(Frames.java:58)
	at lab.droid.Frames$1.run(Frames.java:46)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.explore(Main.java:223)
	at lab.droid.headless.Main.main(Main.java:89)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no ovpnutil in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.blinkt.openvpn.core.NativeUtils.<clinit>(Unknown Source)
	at de.blinkt.openvpn.core.VpnStatus.logInformation(Unknown Source)
	at de.blinkt.openvpn.core.VpnStatus.<clinit>(Unknown Source)
	at de.blinkt.openvpn.core.OpenVPNStatusService.onCreate(Unknown Source)
	at lab.droid.Services$1.run(Services.java:29)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Services.get(Services.java:29)
	at lab.droid.Services$5.run(Services.java:66)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

```
