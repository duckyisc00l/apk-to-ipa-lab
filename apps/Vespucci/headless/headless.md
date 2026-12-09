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
W/PresetParser: PresetItem Tidal channel chunk waterway_wikipedia field seasonal overwrites existing field
W/PresetParser: PresetItem Tidal channel chunk waterway_wikipedia field width overwrites existing field
W/PresetParser: PresetItem Bus Guideway chunk oneway field oneway overwrites existing field
W/PresetParser: PresetItem Bus Guideway chunk layer field layer overwrites existing field
W/PresetParser: PresetItem Bus Guideway chunk maxspeed field maxspeed overwrites existing field
W/PresetParser: PresetItem Bus Guideway chunk maxspeed field maxspeed:variable overwrites existing field
W/PresetParser: PresetItem Gasometer chunk additional_building_tags field name overwrites existing field
W/PresetParser: PresetItem Gasometer chunk additional_building_tags field operator overwrites existing field
W/PresetParser: PresetItem Gasometer chunk additional_building_tags field height overwrites existing field
W/PresetParser: PresetItem Silo chunk additional_building_tags field name overwrites existing field
W/PresetParser: PresetItem Silo chunk additional_building_tags field operator overwrites existing field
W/PresetParser: PresetItem Silo chunk additional_building_tags field height overwrites existing field
W/PresetParser: PresetItem Storage Tank chunk additional_building_tags field name overwrites existing field
W/PresetParser: PresetItem Storage Tank chunk additional_building_tags field operator overwrites existing field
W/PresetParser: PresetItem Storage Tank chunk additional_building_tags field height overwrites existing field
W/PresetParser: PresetItem Water Well chunk name_ref_operator field name overwrites existing field
W/PresetParser: PresetItem Power Tower chunk line_properties field line_management overwrites existing field
W/PresetParser: PresetItem Wayside Shrine chunk additional_building_tags field name overwrites existing field
D/Splash: Create/get tile cache finished
D/Splash: Init geocontext
D/GeoContext: Initalizing
D/MapTileFilesystemProvid: Currently used cache-size is: 0 of 104857600 Bytes
D/ProfileInstaller: Installing profile for de.blau.android
D/GeoContext: Found 73 entries.
D/Splash: Init geocontext finished
D/Splash: Init tag2link
D/Tag2Link: Initalizing
D/Tag2Link: Found 390 entries.
D/Splash: Init tag2link finished
D/Splash: Init OkHttpClient 
D/Splash: Init OkHttpClient  finished
W/PresetParser: PresetItem Inline Skating Route chunk route_hikebike_optionals field ref overwrites existing field
W/PresetParser: PresetItem Inline Skating Route chunk route_hikebike_optionals field operator overwrites existing field
I/PresetMRUInfo: No usable old MRU list, creating new one (java.io.FileNotFoundException: /tmp/wide/Vespucci/out/headless/data/external/files/default/mru.dat (No such file or directory))
D/Preset: search index length: 8098
I/Preset: Loading downloaded preset, directory=/tmp/wide/Vespucci/out/headless/data/external/Download/Vespucci/autopreset
E/AdvancedPrefDatabase: Failed to find auto-preset, creating
java.io.IOException: Missing preset file for "/tmp/wide/Vespucci/out/headless/data/external/Download/Vespucci/autopreset"
	at de.blau.android.presets.Preset.<init>(Unknown Source)
	at de.blau.android.presets.AutoPreset.d(Unknown Source)
	at de.blau.android.prefs.Preferences.q(Unknown Source)
	at de.blau.android.App.b(Unknown Source)
	at de.blau.android.Splash$1.a(Unknown Source)
	at de.blau.android.util.e.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

I/Preset: Loading downloaded preset, directory=/tmp/wide/Vespucci/out/headless/data/external/Download/Vespucci/autopreset
I/Preset: Preset file name autopreset.xml
E/App: Logic null or doesn't have a Preference object
I/PresetMRUInfo: No usable old MRU list, creating new one (java.io.FileNotFoundException: /tmp/wide/Vespucci/out/headless/data/external/Download/Vespucci/autopreset/mru.dat (No such file or directory))
D/Preset: search index length: 0
D/AdvancedPrefDatabase: Elapsed time to read presets 1
D/Splash: Preset load finished
D/MRUTags: Loading from /tmp/wide/Vespucci/out/headless/data/external/Download/Vespucci/mrutags.xml
E/MRUTags: Reading failed with /tmp/wide/Vespucci/out/headless/data/external/Download/Vespucci/mrutags.xml (No such file or directory)
droid-crash: start de.blau.android.Main: java.lang.RuntimeException: can't create activity de.blau.android.Main
	at lab.droid.Droid$9.run(Droid.java:137)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at androidx.activity.r.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at de.blau.android.Splash$1.a(Unknown Source)
	at de.blau.android.util.e.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.IllegalStateException: Method addObserver must be called on the main thread
	at androidx.lifecycle.r.c(Unknown Source)
	at androidx.lifecycle.r.a(Unknown Source)
	at androidx.activity.r.<init>(Unknown Source)
	at androidx.fragment.app.b0.<init>(Unknown Source)
	at h.o.<init>(Unknown Source)
	at de.blau.android.util.AuthorisationEnabledActivity.<init>(Unknown Source)
	at de.blau.android.Main.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at lab.droid.Droid$9.run(Droid.java:136)
	... 12 more

D/Splash: onPostExecute
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Splash: onResume
D/Splash: checking last tile source update
D/Splash: checking last package update
E/Util: dismissDialog dialog_progress_building_imagery_database-dialog_progress_building_imagery_database
java.lang.IllegalStateException: Must be called from main thread of fragment host
	at androidx.fragment.app.q0.z(Unknown Source)
	at androidx.fragment.app.q0.B(Unknown Source)
	at de.blau.android.dialogs.Util.a(Unknown Source)
	at de.blau.android.dialogs.Util.c(Unknown Source)
	at de.blau.android.dialogs.Progress.e1(Unknown Source)
	at de.blau.android.dialogs.Progress.g1(Unknown Source)
	at de.blau.android.Splash$1.a(Unknown Source)
	at de.blau.android.util.e.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

I/KeyDatabaseHelper: Updating key OpenStreetMap
I/KeyDatabaseHelper: Updating key OpenStreetMap
I/KeyDatabaseHelper: Updating key OpenStreetMap sandbox
I/KeyDatabaseHelper: Updating key OpenStreetMap sandbox
I/KeyDatabaseHelper: Updating key OpenHistoricalMap
E/KeyDatabaseHelper: Error reading keys file keys2.txt
I/TileLayerSource: Trying to read custom imagery from /tmp/wide/Vespucci/out/headless/data/external/Download/Vespucci/imagery.geojson
I/TileLayerSource: no custom conf files found
D/TileLayerSource: DB not initalized, parsing configuration files
E/App: Logic null or doesn't have a Preference object
I/TileLayerSource: Reading imagery configuration version unknown
E/TileLayerSource: Url parsing failed  no protocol: 
E/TileLayerSource: Url parsing failed  no protocol: 
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/TileLayerSource: Tile type MVT
D/TileLayerSource: Tile type MVT
D/TileLayerDatabase: Updating josm 1796842900156
W/Version: Trying to fix short version string 1.0
I/TileLayerSource: Reading imagery configuration version 1.0.0
W/Version: Trying to fix short version string 1.1
W/Eli: skipping name Bassin d Arcachon 2018 id SIBA_2018 type wms url https://siba.geosphere.fr/cgi-bin/mapserv.exe?MAP=C:/ms4w/geosphere/client1/Carte12_IA.map&LAYERS=Couche51&STYLES=&FORMAT=image/jpeg&TRANSPARENT=TRUE&CRS={proj}&WIDTH={width}&HEIGHT={height}&BBOX={bbox}&VERSION=1.3.0&SERVICE=WMS&REQUEST=GetMap
W/Eli: projections: ["EPSG:2154"]
W/TileLayerSource: Imagery layer config couldn't be parsed/unsupported
W/Eli: skipping name Będzin: Buildings id Bedzin-PL-buildings type wms url http://www.geo.powiat.bedzin.pl/isdp/scripts/isdp.dll/wms?FORMAT=image/jpeg&VERSION=1.1.1&SERVICE=WMS&REQUEST=GetMap&LAYERS=eg_budynki_geo,pkt_adr&STYLES=&SRS={proj}&WIDTH={width}&HEIGHT={height}&BBOX={bbox}
W/Eli: projections: ["EPSG:2177"]
W/TileLayerSource: Imagery layer config couldn't be parsed/unsupported
W/Eli: skipping name Będzin: Orthophotomap 2013 (aerial image) id Bedzin-PL-aerial_image type wms url http://www.geo.powiat.bedzin.pl/isdp/scripts/isdp.dll/wms?LAYERS=orto_2013&STYLES=&FORMAT=image/jpeg&CRS={proj}&WIDTH={width}&HEIGHT={height}&BBOX={bbox}&VERSION=1.3.0&SERVICE=WMS&REQUEST=GetMap
W/Eli: projections: ["EPSG:2177"]
W/TileLayerSource: Imagery layer config couldn't be parsed/unsupported
W/Eli: skipping name Częstochowa: Orthophotomap 2011 (aerial image) id Czestochowa-2011 type wms url http://geoportal.czestochowa.um.gov.pl/isdp/scripts/isdp.dll/wms?LAYERS=orto_2011&STYLES=&FORMAT=image/jpeg&CRS={proj}&WIDTH={width}&HEIGHT={height}&BBOX={bbox}&VERSION=1.3.0&SERVICE=WMS&REQUEST=GetMap
W/Eli: projections: ["EPSG:2177"]
W/TileLayerSource: Imagery layer config couldn't be parsed/unsupported
W/Eli: skipping name Częstochowa: Orthophotomap 2013 (aerial image) id Czestochowa-2013 type wms url http://geoportal.czestochowa.um.gov.pl/isdp/scripts/isdp.dll/wms?LAYERS=Orto_2013&STYLES=&FORMAT=image/jpeg&CRS={proj}&WIDTH={width}&HEIGHT={height}&BBOX={bbox}&VERSION=1.3.0&SERVICE=WMS&REQUEST=GetMap
W/Eli: projections: ["EPSG:2177"]
W/TileLayerSource: Imagery layer config couldn't be parsed/unsupported
W/Eli: skipping name Częstochowa: Orthophotomap 2014 (aerial image) id Czestochowa-2014 type wms url http://geoportal.czestochowa.um.gov.pl/isdp/scripts/isdp.dll/wms?LAYERS=Orto_2014&STYLES=&FORMAT=image/jpeg&CRS={proj}&WIDTH={width}&HEIGHT={height}&BBOX={bbox}&VERSION=1.3.0&SERVICE=WMS&REQUEST=GetMap
W/Eli: projections: ["EPSG:2177"]
W/TileLayerSource: Imagery layer config couldn't be parsed/unsupported
W/Eli: skipping name Częstochowa: Orthophotomap 2015 (aerial image) id Czestochowa-2015 type wms url http://geoportal.czestochowa.um.gov.pl/isdp/scripts/isdp.dll/wms?LAYERS=Orto_2015&STYLES=&FORMAT=image/jpeg&CRS={proj}&WIDTH={width}&HEIGHT={height}&BBOX={bbox}&VERSION=1.3.0&SERVICE=WMS&REQUEST=GetMap
W/Eli: projections: ["EPSG:2177"]
W/TileLayerSource: Imagery layer config couldn't be parsed/unsupported
W/Eli: skipping name Częstochowa: Orthophotomap 2016 (aerial image) id Czestochowa-2016 type wms url http://geoportal.czestochowa.um.gov.pl/isdp/scripts/isdp.dll/wms?LAYERS=Orto_2016&STYLES=&FORMAT=image/jpeg&CRS={proj}&WIDTH={width}&HEIGHT={height}&BBOX={bbox}&VERSION=1.3.0&SERVICE=WMS&REQUEST=GetMap
W/Eli: projections: ["EPSG:2177"]
W/TileLayerSource: Imagery layer config couldn't be parsed/unsupported
W/Eli: skipping name Częstochowa: Orthophotomap 2017 (aerial image) id Czestochowa-2017 type wms url http://geoportal.czestochowa.um.gov.pl/isdp/scripts/isdp.dll/wms?LAYERS=Orto_2017&STYLES=&FORMAT=image/jpeg&CRS={proj}&WIDTH={width}&HEIGHT={height}&BBOX={bbox}&VERSION=1.3.0&SERVICE=WMS&REQUEST=GetMap
W/Eli: projections: ["EPSG:2177"]
W/TileLayerSource: Imagery layer config couldn't be parsed/unsupported
W/Eli: skipping name Mesa County GIS NAIP 2015 id MCGIS-County-NAIP-Imagery-2015 type wms url https://mcgis.mesacounty.us/imagery/rest/services/Mosaic_Datasets/MesaCounty_2015/ImageServer/exportImage?f=image&format=jpg&bbox={bbox}&imageSR={wkid}&bboxSR={wkid}&size={width},{height}
W/Eli: projections: ["EPSG:3742"]
W/TileLayerSource: Imagery layer config couldn't be parsed/unsupported
E/TileLayerDatabase: Constraint exception josm ID: Bing Name Bing Maps Aerial maxZoom 22 Tile URL https://www.bing.com/maps [SQLITE_CONSTRAINT_PRIMARYKEY] A PRIMARY KEY constraint failed (UNIQUE constraint failed: layers.id) (code 19): , while compiling: INSERT INTO layers(id,name,server_type,tile_type,category,source,url,tou_url,attribution_url,attribution,overlay,default_layer,over_zoom_max,proj,preference,start_date,end_date,no_tile_header,no_tile_value,logo_url,description,privacy_policy_url) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)
E/TileLayerDatabase: Constraint exception josm ID: MAPNIK Name OpenStreetMap (Standard) maxZoom 19 Tile URL https://tile.openstreetmap.org/{zoom}/{x}/{y}.png [SQLITE_CONSTRAINT_PRIMARYKEY] A PRIMARY KEY constraint failed (UNIQUE constraint failed: layers.id) (code 19): , while compiling: INSERT INTO layers(id,name,server_type,tile_type,category,source,url,tou_url,attribution_url,attribution,overlay,default_layer,zoom_min,zoom_max,tile_width,tile_height,over_zoom_max,proj,preference,start_date,end_date,no_tile_header,logo_url,description,privacy_policy_url) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)
E/TileLayerDatabase: Constraint exception josm ID: tf-landscape Name Thunderforest Landscape maxZoom 22 Tile URL https://{subdomain}.tile.thunderforest.com/landscape/{zoom}/{x}/{y}.png?apikey={apikey} [SQLITE_CONSTRAINT_PRIMARYKEY] A PRIMARY KEY constraint failed (UNIQUE constraint failed: layers.id) (code 19): , while compiling: INSERT INTO layers(id,name,server_type,tile_type,category,source,url,tou_url,attribution_url,attribution,overlay,default_layer,zoom_min,zoom_max,tile_width,tile_height,over_zoom_max,proj,preference,start_date,end_date,no_tile_header,logo_url,description,privacy_policy_url) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)
E/TileLayerDatabase: Constraint exception josm ID: tf-cycle Name Thunderforest OpenCycleMap maxZoom 22 Tile URL https://{subdomain}.tile.thunderforest.com/cycle/{zoom}/{x}/{y}.png?apikey={apikey} [SQLITE_CONSTRAINT_PRIMARYKEY] A PRIMARY KEY constraint failed (UNIQUE constraint failed: layers.id) (code 19): , while compiling: INSERT INTO layers(id,name,server_type,tile_type,category,source,url,tou_url,attribution_url,attribution,overlay,default_layer,zoom_min,zoom_max,tile_width,tile_height,over_zoom_max,proj,preference,start_date,end_date,no_tile_header,logo_url,description,privacy_policy_url) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)
D/TileLayerDatabase: Updating josm 1796842900669
D/TileLayerSource:  elapsed time 0
E/TileLayerSource: Url parsing failed  no protocol: 
E/TileLayerDatabase: layer MAPILLARYV4 is missing an apikey, not added
D/TileLayerSource: Tile type MVT
E/TileLayerDatabase: layer mapbox_locator_overlay is missing an apikey, not added
E/TileLayerSource: Url parsing failed  no protocol: 
E/TileLayerDatabase: layer Bing is missing an apikey, not added
E/TileLayerDatabase: layer tf-landscape is missing an apikey, not added
E/TileLayerDatabase: layer tf-cycle is missing an apikey, not added
D/TileLayerSource: Tile type MVT
E/TileLayerDatabase: layer Mapbox is missing an apikey, not added
E/TileLayerDatabase: layer tf-outdoors is missing an apikey, not added
D/TileLayerSource: Generating TileLayer lists took 0
D/TileLayerSource: loadTranslations
E/TileLayerSource: Opening translation for en imagery/en.json
E/Util: dismissDialog dialog_progress_building_imagery_database
java.lang.IllegalStateException: Must be called from main thread of fragment host
	at androidx.fragment.app.q0.z(Unknown Source)
	at androidx.fragment.app.q0.B(Unknown Source)
	at de.blau.android.dialogs.Util.a(Unknown Source)
	at de.blau.android.dialogs.Util.c(Unknown Source)
	at de.blau.android.dialogs.Progress.e1(Unknown Source)
	at de.blau.android.Splash$1.a(Unknown Source)
	at de.blau.android.util.e.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

E/Util: dismissDialog dialog_progress_loading_preset-dialog_progress_loading_preset
java.lang.IllegalStateException: Must be called from main thread of fragment host
	at androidx.fragment.app.q0.z(Unknown Source)
	at androidx.fragment.app.q0.B(Unknown Source)
	at de.blau.android.dialogs.Util.a(Unknown Source)
	at de.blau.android.dialogs.Util.c(Unknown Source)
	at de.blau.android.dialogs.Progress.e1(Unknown Source)
	at de.blau.android.dialogs.Progress.g1(Unknown Source)
	at de.blau.android.Splash$1.a(Unknown Source)
	at de.blau.android.util.e.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

E/App: Logic null or doesn't have a Preference object
D/Splash: Initial preset load
D/Splash: Preset load finished
droid-crash: start de.blau.android.Main (again, x2): java.lang.RuntimeException: can't create activity de.blau.android.Main
D/Splash: Create/get tile cache
D/Splash: Create/get tile cache finished
D/Splash: Init geocontext
D/Splash: Init geocontext finished
D/Splash: Init tag2link
D/Splash: Init tag2link finished
D/Splash: Init OkHttpClient 
D/Splash: Init OkHttpClient  finished
E/App: Logic null or doesn't have a Preference object
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Splash: onPostExecute
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Splash: onResume
D/Splash: checking last tile source update
D/Splash: checking last package update
E/Util: dismissDialog dialog_progress_building_imagery_database-dialog_progress_building_imagery_database
java.lang.IllegalStateException: Must be called from main thread of fragment host
	at androidx.fragment.app.q0.z(Unknown Source)
	at androidx.fragment.app.q0.B(Unknown Source)
	at de.blau.android.dialogs.Util.a(Unknown Source)
	at de.blau.android.dialogs.Util.c(Unknown Source)
	at de.blau.android.dialogs.Progress.e1(Unknown Source)
	at de.blau.android.dialogs.Progress.g1(Unknown Source)
	at de.blau.android.Splash$1.a(Unknown Source)
	at de.blau.android.util.e.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

I/KeyDatabaseHelper: Updating key OpenStreetMap
I/KeyDatabaseHelper: Updating key OpenStreetMap
I/KeyDatabaseHelper: Updating key OpenStreetMap sandbox
E/App: Logic null or doesn't have a Preference object
I/KeyDatabaseHelper: Updating key OpenStreetMap sandbox
I/KeyDatabaseHelper: Updating key OpenHistoricalMap
E/KeyDatabaseHelper: Error reading keys file keys2.txt
I/TileLayerSource: Trying to read custom imagery from /tmp/wide/Vespucci/out/headless/data/external/Download/Vespucci/imagery.geojson
I/TileLayerSource: no custom conf files found
D/TileLayerSource: DB not initalized, parsing configuration files
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/TileLayerSource: Reading imagery configuration version unknown
E/TileLayerSource: Url parsing failed  no protocol: 
E/TileLayerSource: Url parsing failed  no protocol: 
D/TileLayerSource: Tile type MVT
D/TileLayerSource: Tile type MVT
D/TileLayerDatabase: Updating josm 1796842900835
```
