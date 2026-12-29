# Android-lite: wVLC

android.jar: /tmp/android-34.jar
assets: 117 files in the APK, 0 under names that start with a dot
own APK kept for native code: 10M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 33388 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 4247 shared return tails copied onto their paths in 2683 methods
ctorfix: 13 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1690 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 33386 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; threads given Android's stack size: 1; native methods with no stand-in: 590
compat: 32 missing methods rewritten, 29 without helper, 27 classes absent from the rt
java resources: 62 files from the APK added to app.jar
coverage: 99.4% (112373 of 112998 framework uses), 85 missing classes, 228 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.animation.TimeAnimator (17)
- android.media.tv.TvContract (17)
- android.location.GnssStatus (15)
- android.media.browse.MediaBrowser (13)
- android.app.Presentation (12)
- android.media.RemoteControlClient (10)
- android.speech.SpeechRecognizer (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.print.PrintAttributes$Builder (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.security.KeyPairGeneratorSpec$Builder (7)
- android.print.PrintAttributes (6)
- android.print.PrintDocumentInfo$Builder (6)
- android.print.pdf.PrintedPdfDocument (6)
- android.graphics.RegionIterator (5)
- android.app.SharedElementCallback (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 218540 app methods have code the JVM cannot map
autostub: 126 classes generated (103 overrides inherited from the runtime), 231 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 137
timed out: the main thread's stack at 150 s
"main" RUNNABLE
	at lab.droid.headless.NativeBench.threads0(Native Method)
	at lab.droid.headless.NativeBench.stuck(NativeBench.java:138)
	at lab.droid.headless.Main.main(Main.java:86)
[60.064s] Safepoint "ThreadDump", Time since last: 54835706801 ns, Reaching safepoint: 28838 ns, Cleanup: 5208 ns, At safepoint: 19070 ns, Total: 53116 ns
[150.062s] Safepoint "ThreadDump", Time since last: 89998062967 ns, Reaching safepoint: 6504 ns, Cleanup: 5648 ns, At safepoint: 383181 ns, Total: 395333 ns
[200.184s] Safepoint "PrintThreads", Time since last: 50120814671 ns, Reaching safepoint: 23022 ns, Cleanup: 10104 ns, At safepoint: 941936 ns, Total: 975062 ns
[200.184s] Safepoint "PrintJNI", Time since last: 62036 ns, Reaching safepoint: 2303 ns, Cleanup: 1656 ns, At safepoint: 4112 ns, Total: 8071 ns
[200.184s] Safepoint "FindDeadlocks", Time since last: 34574 ns, Reaching safepoint: 936 ns, Cleanup: 456 ns, At safepoint: 5679 ns, Total: 7071 ns
OpenJDK 64-Bit Server VM warning: Archived non-system classes are disabled because the java.system.class.loader property is specified (value = "lab.droid.headless.BenchLoader"). To use archived non-system classes, this property must not be set
bench: 4 of the app's libraries in memory
bench: 2 Android functions they import aren't there: __pthread_cleanup_push __pthread_cleanup_pop
bench: 4 native libraries; 121 native methods bound by name, 0 without a Java side here
lx: JNI_OnLoad libvlc.so -> 0x10002
lx: JNI_OnLoad libmla.so -> 0x10002

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
