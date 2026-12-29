# Android-lite: NextcloudNews

android.jar: /tmp/android-34.jar
assets: 7 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 3674 classes
ctorfix: 733 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 571 shared return tails copied onto their paths in 344 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 0 with too small a max stack, 224 new arrays given a slot of their own
ctorfix: 737 constructors put back in 678 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 3811 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 14 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 91 files from the APK added to app.jar
coverage: 99.7% (39878 of 40012 framework uses), 21 missing classes, 60 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4248 classes, 23466 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (17)
- android.content.AbstractThreadedSyncAdapter (8)
- android.media.browse.MediaBrowser (6)
- android.service.media.MediaBrowserService (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.service.media.MediaBrowserService$Result (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.media.browse.MediaBrowser$MediaItem (2)
- android.view.RoundedCorner (2)
- android.app.ForegroundServiceStartNotAllowedException (1)
- android.app.Instrumentation (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.media.browse.MediaBrowser$ConnectionCallback (1)
- android.os.NetworkOnMainThreadException (1)
- android.service.media.MediaBrowserService$BrowserRoot (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)


### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:*</string></array>
</dict></plist>
```
verify: 0 of 23466 app methods have code the JVM cannot map
autostub: 29 classes generated (51 overrides inherited from the runtime), 60 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.util.function.Function)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.content.ContentResolver.setSyncAutomatically()
- android.content.ContentResolver.addPeriodicSync()
- android.media.browse.MediaBrowser$ConnectionCallback.<init>
- android.app.Activity.getMediaController()
- android.media.browse.MediaBrowser.<init>
- android.media.browse.MediaBrowser.connect()
- android.media.browse.MediaBrowser.disconnect()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.01 ms, 1 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.luhmer.owncloudnewsreader density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
V/u30: Auto (Light / Dark)
V/u30: MODE_NIGHT_AUTO (Light Theme)
V/PostDelayHandler: stopRunningPostDelayHandler() called
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.content.ContentResolver.setSyncAutomatically()
droid-missing: android.content.ContentResolver.addPeriodicSync()
I/greenDAO: Creating tables for schema version 10
V/de.luhmer.owncloudnewsreader.NewsReaderDetailFragment: Creating new instance
V/de.luhmer.owncloudnewsreader.NewsReaderDetailFragment: updateCurrentRssView
V/de.luhmer.owncloudnewsreader.database.a: Time needed for insert: 0:0:0.0
droid-missing: android.media.browse.MediaBrowser$ConnectionCallback.<init>
droid-missing: android.app.Activity.getMediaController()
V/de.luhmer.owncloudnewsreader.NewsReaderDetailFragment: Time needed (init loading): 0:0:0.0
V/de.luhmer.owncloudnewsreader.ListView.a: Time needed (fetch folder list): 0:0:0.0
V/de.luhmer.owncloudnewsreader.ListView.a: Reload Adapter - time taken: 0:0:0.0
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.media.browse.MediaBrowser.<init>
D/MediaBrowserCompat: Connecting to a MediaBrowserService.
droid-missing: android.media.browse.MediaBrowser.connect()
V/de.luhmer.owncloudnewsreader.NewsReaderDetailFragment: onResume called!
droid-missing: android.media.browse.MediaBrowser.disconnect()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus android.widget.EditText{192f2f27 id 7d012a6b}
D/de.luhmer.owncloudnewsreader.services.OwnCloudSyncService: isSyncRunning() called

## Not covered yet: Android parts the app called while running (calls)
- android.media.browse.MediaBrowser.disconnect() (2)
- android.media.browse.MediaBrowser.connect() (2)
- android.media.browse.MediaBrowser.<init> (2)
- android.media.browse.MediaBrowser$ConnectionCallback.<init> (2)
- android.content.ContentResolver.setSyncAutomatically() (2)
- android.content.ContentResolver.addPeriodicSync() (2)
- android.app.Activity.getMediaController() (2)
