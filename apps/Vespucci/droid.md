# Android-lite: Vespucci

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7192 classes
ctorfix: 4 interface-method calls fixed in 1 classes
ctorfix: 1165 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 2 package-private classes used from other packages made public
ctorfix: 1165 constructors put back in 1087 classes
app classes: 7386 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 339
compat: 9 missing methods rewritten, 20 without helper, 13 classes absent from the rt
java resources: 171 files from the APK added to app.jar
coverage: 98.7% (62280 of 63074 framework uses), 57 missing classes, 248 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.TableLayout (178)
- android.widget.TableRow$LayoutParams (26)
- android.graphics.BitmapRegionDecoder (22)
- android.widget.TableRow (16)
- android.system.Os (13)
- android.widget.NumberPicker (13)
- android.app.DownloadManager$Request (12)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.widget.TableLayout$LayoutParams (8)
- android.graphics.PathDashPathEffect$Style (7)
- android.system.OsConstants (7)
- android.view.ContentInfo$Builder (7)
- android.provider.DocumentsContract (6)
- android.view.KeyCharacterMap (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.ActivityOptions (4)
- android.app.AppOpsManager (4)
- android.app.DownloadManager (4)
- android.app.DownloadManager$Query (4)
- android.text.PrecomputedText$Params (4)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:127.0.0.1</string></array>
</dict></plist>
```
autostub: 73 classes generated (102 overrides inherited from the runtime), 222 members added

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
- android.graphics.PathDashPathEffect.<init>

## Smoothness
- idle layouts: 3 in 1 s (49 views measured)
- idle main thread: longest task 58 ms, 1 over 16 ms
- full relayout: 0.1 ms, 24 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
W/PresetParser: PresetItem Primary chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed overwrites existing field
W/PresetParser: PresetItem Primary chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Primary Link chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed overwrites existing field
W/PresetParser: PresetItem Primary Link chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Secondary chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed overwrites existing field
W/PresetParser: PresetItem Secondary chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Secondary Link chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed overwrites existing field
W/PresetParser: PresetItem Secondary Link chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Tertiary chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed overwrites existing field
W/PresetParser: PresetItem Tertiary chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Tertiary Link chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed overwrites existing field
W/PresetParser: PresetItem Tertiary Link chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Minor road chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed overwrites existing field
W/PresetParser: PresetItem Minor road chunk highway_additional_oneway_lit_width_sidewalk_winter field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Residential chunk highway_additional_oneway_lit_width_sidewalk field maxspeed overwrites existing field
W/PresetParser: PresetItem Residential chunk highway_additional_oneway_lit_width_sidewalk field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Bicycle Road chunk highway_additional field layer overwrites existing field
W/PresetParser: PresetItem Bicycle Road chunk highway_additional field maxspeed overwrites existing field
W/PresetParser: PresetItem Pedestrian chunk highway_additional field layer overwrites existing field
W/PresetParser: PresetItem Service chunk highway_additional_oneway_lit_width_sidewalk field maxspeed overwrites existing field
W/PresetParser: PresetItem Service chunk highway_additional_oneway_lit_width_sidewalk field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Road (Unknown Type) chunk highway_additional_oneway_lit_width_sidewalk field maxspeed overwrites existing field
W/PresetParser: PresetItem Road (Unknown Type) chunk highway_additional_oneway_lit_width_sidewalk field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Road construction chunk highway_additional_oneway_lit_width_sidewalk field maxspeed overwrites existing field
W/PresetParser: PresetItem Road construction chunk highway_additional_oneway_lit_width_sidewalk field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Roundabout chunk highway_additional_oneway_lit_width_sidewalk field layer overwrites existing field
W/PresetParser: PresetItem Roundabout chunk highway_additional_oneway_lit_width_sidewalk field maxspeed overwrites existing field
W/PresetParser: PresetItem Roundabout chunk highway_additional_oneway_lit_width_sidewalk field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Circular junction chunk highway_additional_oneway_lit_width_sidewalk field layer overwrites existing field
W/PresetParser: PresetItem Circular junction chunk highway_additional_oneway_lit_width_sidewalk field maxspeed overwrites existing field
W/PresetParser: PresetItem Circular junction chunk highway_additional_oneway_lit_width_sidewalk field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Dedicated Bridleway chunk highway_additional_oneway_lit_width field maxspeed overwrites existing field
W/PresetParser: PresetItem Dedicated Bridleway chunk highway_additional_oneway_lit_width field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Steps chunk highway_additional_oneway_lit_width field layer overwrites existing field
W/PresetParser: PresetItem Tunnel outline chunk name_layer field layer overwrites existing field
W/PresetParser: PresetItem Stream chunk waterway_wikipedia field intermittent overwrites existing field
W/PresetParser: PresetItem Stream chunk waterway_wikipedia field seasonal overwrites existing field
W/PresetParser: PresetItem Tidal channel chunk waterway_wikipedia field intermittent overwrites existing field

## Not covered yet: Android parts the app called while running (calls)
- android.graphics.PathDashPathEffect.<init> (1)

## Errors the runtime caught (the app kept going)
- start de.blau.android.Main: java.lang.RuntimeException: can't create activity de.blau.android.Main (1)
- start de.blau.android.Main (again, x2): java.lang.RuntimeException: can't create activity de.blau.android.Main (1)
- Application.attachBaseContext: java.lang.reflect.InaccessibleObjectException: Unable to make field private final byte[] java.lang.String.value accessible: module java.base does not "opens java.lang" t (1)
