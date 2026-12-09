# Android-lite: PrivacyBrowser

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 1670 classes
ctorfix: 274 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 64 with too small a max stack
ctorfix: 276 constructors put back in 242 classes
app classes: 1729 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 10 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 68 files from the APK added to app.jar
coverage: 98.6% (40909 of 41486 framework uses), 33 missing classes, 202 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.http.SslCertificate (78)
- android.net.http.SslCertificate$DName (60)
- android.webkit.WebBackForwardList (8)
- android.database.MergeCursor (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.DownloadManager$Request (6)
- android.view.KeyCharacterMap (6)
- android.app.AppOpsManager (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.net.http.SslError (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.InputContentInfo (4)
- android.webkit.SslErrorHandler (4)
- android.webkit.WebHistoryItem (4)
- android.app.PictureInPictureUiState (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.webkit.HttpAuthHandler (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
autostub: 42 classes generated (62 overrides inherited from the runtime), 201 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.webkit.WebView.enableSlowWholeDocumentDraw()
- android.view.View.getWindowInsetsController()
- android.view.View.invalidateOutline()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 78 views measured
- one-view relayout: 0.15 ms, 18 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.stoutner.privacybrowser.standard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.webkit.WebView.enableSlowWholeDocumentDraw()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
droid-missing: android.view.View.getWindowInsetsController()
droid-crash: start com.stoutner.privacybrowser.activities.MainWebViewActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at com.stoutner.privacybrowser.activities.MainWebViewActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

W/RecyclerView: No adapter attached; skipping layout
droid-missing: android.view.View.invalidateOutline()
D/ProfileInstaller: Installing profile for com.stoutner.privacybrowser.standard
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

## Not covered yet: Android parts the app called while running (calls)
- android.webkit.WebView.enableSlowWholeDocumentDraw() (2)
- android.view.View.invalidateOutline() (2)
- android.view.View.getWindowInsetsController() (2)

## Errors the runtime caught (the app kept going)
- start com.stoutner.privacybrowser.activities.MainWebViewActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (2)
