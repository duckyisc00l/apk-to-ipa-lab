# Android-lite: AdAway

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 6047 classes
ctorfix: 3 interface-method calls fixed in 3 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 365 with too small a max stack
ctorfix: 2 constructors put back in 2 classes
app classes: 6044 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 3
compat: 18 missing methods rewritten, 3 without helper, 8 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 98.6% (37891 of 38423 framework uses), 40 missing classes, 241 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.transition.TransitionSet (17)
- android.view.FrameMetrics (16)
- android.net.VpnService$Builder (14)
- android.system.OsConstants (11)
- android.system.StructPollfd (10)
- android.net.VpnService (6)
- android.view.KeyCharacterMap (6)
- android.app.ApplicationExitInfo (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputConnectionWrapper (5)
- android.app.AppOpsManager (4)
- android.security.NetworkSecurityPolicy (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.inputmethod.InputContentInfo (4)
- android.app.DownloadManager (3)
- android.app.DownloadManager$Request (3)
- android.os.FileObserver (3)
- android.system.Os (3)
- android.view.ContentInfo (3)
autostub: 53 classes generated (50 overrides inherited from the runtime), 241 members added

## Hung: where the main thread was stuck
    droid-watch: step 'start' running 124 s, heap 2046 of 2048 MB; main thread RUNNABLE
    	at app//androidx.appcompat.app.AppCompatDelegate.removeDelegateFromActives(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatDelegate.addActiveDelegate(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatDelegateImpl.onCreate(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatActivity$2.onContextAvailable(Unknown Source)
    	at app//androidx.activity.contextaware.ContextAwareHelper.dispatchOnContextAvailable(Unknown Source)
    	at app//androidx.activity.ComponentActivity.onCreate(Unknown Source)
    	at app//androidx.fragment.app.FragmentActivity.onCreate(Unknown Source)
    	at app//org.adaway.ui.welcome.WelcomeActivity.onCreate(Unknown Source)
    	at app//android.app.Activity.performCreate(Activity.java:80)
    	at app//lab.droid.Droid$9.run(Droid.java:147)
    	at app//lab.droid.Droid.guard(Droid.java:270)
    	at app//lab.droid.Droid.launch(Droid.java:134)
    	at app//android.app.Activity.recreate(Activity.java:232)
    	at app//androidx.core.app.ActivityCompat.recreate(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatDelegateImpl.updateAppConfiguration(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatDelegateImpl.applyApplicationSpecificConfig(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatDelegateImpl.onStart(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
    	at app//android.app.Activity.performResume(Activity.java:94)
    	at app//android.app.Activity.performCreate(Activity.java:86)
    	at app//lab.droid.Droid$9.run(Droid.java:147)
    	at app//lab.droid.Droid.guard(Droid.java:270)
    	at app//lab.droid.Droid.launch(Droid.java:134)
    	at app//android.app.Activity.recreate(Activity.java:232)
    	at app//androidx.core.app.ActivityCompat.recreate(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatDelegateImpl.updateAppConfiguration(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatDelegateImpl.applyApplicationSpecificConfig(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatDelegateImpl.onStart(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)

## Linux test run (headless Android-lite)
exit 137
	at java.base/sun.security.ssl.HandshakeContext.dispatch(HandshakeContext.java:459)
	at java.base/sun.security.ssl.TransportContext.dispatch(TransportContext.java:206)
	at java.base/sun.security.ssl.SSLTransport.decode(SSLTransport.java:172)
	at java.base/sun.security.ssl.SSLSocketImpl.decode(SSLSocketImpl.java:1509)
	at java.base/sun.security.ssl.SSLSocketImpl.readHandshakeRecord(SSLSocketImpl.java:1424)
	at java.base/sun.security.ssl.SSLSocketImpl.startHandshake(SSLSocketImpl.java:455)
	at java.base/sun.security.ssl.SSLSocketImpl.startHandshake(SSLSocketImpl.java:426)
	at okhttp3.internal.connection.RealConnection.connectTls(Unknown Source)
	at okhttp3.internal.connection.RealConnection.establishProtocol(Unknown Source)
	at okhttp3.internal.connection.RealConnection.connect(Unknown Source)
	at okhttp3.internal.connection.ExchangeFinder.findConnection(Unknown Source)
	at okhttp3.internal.connection.ExchangeFinder.findHealthyConnection(Unknown Source)
	at okhttp3.internal.connection.ExchangeFinder.find(Unknown Source)
	at okhttp3.internal.connection.RealCall.initExchange$okhttp(Unknown Source)
	at okhttp3.internal.connection.ConnectInterceptor.intercept(Unknown Source)
	at okhttp3.internal.http.RealInterceptorChain.proceed(Unknown Source)

droid-crash: uncaught on OkHttp TaskRunner: java.lang.OutOfMemoryError: Java heap space

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "Okio Watchdog"
droid-crash: start org.adaway.ui.welcome.WelcomeActivity: java.lang.OutOfMemoryError: Java heap space

droid-crash: uncaught on pool-4-thread-4: java.lang.OutOfMemoryError: Java heap space


Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "OkHttp TaskRunner"
droid-crash: uncaught on OkHttp TaskRunner (again, x2): java.lang.OutOfMemoryError: Java heap space
droid-crash: uncaught on pool-4-thread-6: java.lang.OutOfMemoryError: Java heap space

droid-crash: start org.adaway.ui.welcome.WelcomeActivity (again, x2): java.lang.OutOfMemoryError: Java heap space
droid-crash: uncaught on OkHttp TaskRunner (again, x3): java.lang.OutOfMemoryError: Java heap space
droid-crash: uncaught on droid-watch: java.lang.OutOfMemoryError: Java heap space

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...

## Not covered yet: Android parts the app called while running (calls)
- android.content.pm.PackageManager.getApplicationInfo() (1)
- android.content.pm.PackageManager$ApplicationInfoFlags.of() (1)
- ObjectAnimator : java.lang.StringIndexOutOfBoundsException: String index out of range: 0 (1)

## Errors the runtime caught (the app kept going)
- uncaught on pool-4-thread-6: java.lang.OutOfMemoryError: Java heap space (1)
- uncaught on pool-4-thread-4: java.lang.OutOfMemoryError: Java heap space (1)
- uncaught on pool-4-thread-3: java.lang.OutOfMemoryError: Java heap space (1)
- uncaught on pool-4-thread-1: java.lang.OutOfMemoryError: Java heap space (1)
- uncaught on droid-watch: java.lang.OutOfMemoryError: Java heap space (1)
- uncaught on OkHttp TaskRunner: java.lang.OutOfMemoryError: Java heap space (1)
- uncaught on OkHttp TaskRunner (again, x3): java.lang.OutOfMemoryError: Java heap space (1)
- uncaught on OkHttp TaskRunner (again, x2): java.lang.OutOfMemoryError: Java heap space (1)
- start org.adaway.ui.welcome.WelcomeActivity: java.lang.StackOverflowError (1)
- start org.adaway.ui.welcome.WelcomeActivity: java.lang.OutOfMemoryError: Java heap space (1)
- start org.adaway.ui.welcome.WelcomeActivity (again, x3): java.lang.StackOverflowError (1)
- start org.adaway.ui.welcome.WelcomeActivity (again, x2): java.lang.StackOverflowError (1)
- start org.adaway.ui.welcome.WelcomeActivity (again, x2): java.lang.OutOfMemoryError: Java heap space (1)
- start org.adaway.ui.home.HomeActivity: java.lang.StackOverflowError (1)
- start org.adaway.ui.home.HomeActivity (again, x3): java.lang.StackOverflowError (1)
