# Android-lite: VLC

android.jar: /tmp/android-34.jar
assets: 117 files in the APK, 0 under names that start with a dot
own APK kept for native code: 10M
dex2jar: 6 dex files -> 33388 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 4247 shared return tails copied onto their paths in 2683 methods
ctorfix: 13 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1690 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 33386 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; threads given Android's stack size: 1; native methods with no stand-in: 590
compat: 32 missing methods rewritten, 29 without helper, 27 classes absent from the rt
java resources: 62 files from the APK added to app.jar
coverage: 99.5% (112381 of 112998 framework uses), 79 missing classes, 229 missing members
type limit: already in MobiVM's compiler
sootcheck: 34030 classes, 218540 methods read, 0 MobiVM can't read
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
lx: translated and assembled on Linux (136M for both iPhone and Simulator)
autostub: 118 classes generated (97 overrides inherited from the runtime), 232 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 137
timed out: the main thread's stack at 150 s
"main" RUNNABLE
	at lab.droid.headless.NativeBench.threads0(Native Method)
	at lab.droid.headless.NativeBench.stuck(NativeBench.java:149)
	at lab.droid.headless.Main.main(Main.java:90)
[60.041s] Safepoint "ThreadDump", Time since last: 53713055881 ns, Reaching safepoint: 28418 ns, Cleanup: 4500 ns, At safepoint: 18239 ns, Total: 51157 ns
[150.043s] Safepoint "ThreadDump", Time since last: 90001577096 ns, Reaching safepoint: 7103 ns, Cleanup: 4484 ns, At safepoint: 316174 ns, Total: 327761 ns
[200.117s] Safepoint "PrintThreads", Time since last: 50072655715 ns, Reaching safepoint: 7759 ns, Cleanup: 9320 ns, At safepoint: 687208 ns, Total: 704287 ns
[200.117s] Safepoint "PrintJNI", Time since last: 30234 ns, Reaching safepoint: 804 ns, Cleanup: 428 ns, At safepoint: 2372 ns, Total: 3604 ns
[200.117s] Safepoint "FindDeadlocks", Time since last: 18934 ns, Reaching safepoint: 536 ns, Cleanup: 156 ns, At safepoint: 2788 ns, Total: 3480 ns
OpenJDK 64-Bit Server VM warning: Archived non-system classes are disabled because the java.system.class.loader property is specified (value = "lab.droid.headless.BenchLoader"). To use archived non-system classes, this property must not be set
bench: 4 of the app's libraries in memory
bench: 4 native libraries; 121 native methods bound by name, 0 without a Java side here
lx: JNI_OnLoad libvlc.so -> 0x10002
lx: JNI_OnLoad libmla.so -> 0x10002

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
