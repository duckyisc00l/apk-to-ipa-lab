SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.extcheck (ExtCheck)
simulator: iPhone SE 8D5449CF-92D0-4211-A0C8-55CFF17BD35E
Mach-O 64-bit executable x86_64
com.duckyisc00l.extcheck: 14422
launched (try 1)
## input steps
input tool: axe v2.2.0-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
grant location
simlocation 51.5007,-0.1246
relaunch
trytap "Allow": tapped
trytap "Allow": not there
shot checks
shot later
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 40s
## first distinct errors (app output, then system log)
sim-console.log:2: W/FirebaseApp: Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.   [x3 similar]
sim-console.log:10: W/DynamiteModule: Local module descriptor class for com.google.android.gms.maps_core_dynamite not found.   [x3 similar]
sim-console.log:14: W/DynamiteModule: Local module descriptor class for com.google.android.gms.maps_dynamite not found.   [x3 similar]
sim-console.log:16: E/zzcc: Failed to load maps module, use pre-Chimera   [x3 similar]
sim-console.log:17: com.google.android.gms.dynamite.DynamiteModule$LoadingException: No acceptable module com.google.android.gms.maps_dynamite found. Local version is 0 and remote version is 0.   [x3 similar]
sim-console.log:51: Loading class 'java.util.logging.ConsoleHandler' failed   [x3 similar]
sim-console.log:52: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x3 similar]
sim-console.log:53: W/FirebaseMessaging: Failed to resolve IID implementation package, falling back   [x3 similar]
sim-console.log:54: E/FirebaseMessaging: error configuring notification delegate for package lab.extcheck   [x9 similar]
sim-console.log:56: E/FirebaseMessaging: error retrieving notification delegate for package lab.extcheck   [x6 similar]
sim-console.log:76: droid-gms: Sign in with Apple failed: The operation couldn’t be completed. (com.apple.AuthenticationServices.AuthorizationError error 1000.) (1000)   [x3 similar]
sim-console.log:79: W/Firebase-Installations: Error when communicating with the Firebase Installations server API. HTTP response: [400 Bad Request: {   [x3 similar]
sim-console.log:80: "error": {   [x3 similar]
sim-console.log:86: "@type": "type.googleapis.com/google.rpc.ErrorInfo",   [x3 similar]
sim-console.log:104: E/FirebaseMessaging: Failed to get FIS auth token   [x6 similar]
sim-console.log:105: java.util.concurrent.ExecutionException: com.google.firebase.installations.FirebaseInstallationsException   [x3 similar]
sim-console.log:125: Caused by: com.google.firebase.installations.FirebaseInstallationsException
sim-console.log:139: I/ExtCheck: FAIL sign in: ApiException 12500 12500:
sim-console.log:140: droid-extras: push token failed: no valid “aps-environment” entitlement string found for application   [x3 similar]
sim-console.log:142: java.util.concurrent.ExecutionException: com.google.firebase.installations.FirebaseInstallationsException: Firebase Installations Service is unavailable. Please try again later.   [x3 similar]
sim-console.log:162: Caused by: com.google.firebase.installations.FirebaseInstallationsException: Firebase Installations Service is unavailable. Please try again later.
sim-console.log:178: I/ExtCheck: FAIL silent sign in: ApiException 4 4: Sign in with Apple needed   [x3 similar]
sim-console.log:179: droid-gms: APNs registration failed: no valid “aps-environment” entitlement string found for application   [x3 similar]
sim-console.log:181: I/ExtCheck: FAIL push register: answer Bundle[{error=SERVICE_NOT_AVAILABLE}]   [x3 similar]
sim-console.log:186: I/ExtCheck: FAIL billing products subs: code 0
... and 27 more distinct errors
## last lines of the app's output
	at java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:422)
	at java.util.concurrent.FutureTask.run(FutureTask.java:237)
	at java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.access$201(ScheduledThreadPoolExecutor.java:152)
	at java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:265)
	at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1112)
	at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:587)
	at com.google.android.gms.common.util.concurrent.zza.run(Unknown Source)
	at java.lang.Thread.run(Thread.java:837)
Caused by: com.google.firebase.installations.FirebaseInstallationsException: Firebase Installations Service is unavailable. Please try again later.
	at com.google.firebase.installations.remote.FirebaseInstallationServiceClient.createFirebaseInstallation(Unknown Source)
	at com.google.firebase.installations.FirebaseInstallations.registerFidWithServer(Unknown Source)
	at com.google.firebase.installations.FirebaseInstallations.doNetworkCallIfNecessary(Unknown Source)
	at com.google.firebase.installations.FirebaseInstallations.lambda$doRegistrationOrRefresh$3$com_google_firebase_installations_FirebaseInstallations(Unknown Source)
	at com.google.firebase.installations.FirebaseInstallations$$ExternalSyntheticLambda1.run(Unknown Source)
	at com.google.firebase.concurrent.SequentialExecutor$1.run(Unknown Source)
	at com.google.firebase.concurrent.SequentialExecutor$QueueWorker.workOnQueue(Unknown Source)
	at com.google.firebase.concurrent.SequentialExecutor$QueueWorker.run(Unknown Source)
	at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1112)
	at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:587)
	at com.google.firebase.concurrent.CustomThreadFactory.lambda$newThread$0$com_google_firebase_concurrent_CustomThreadFactory(Unknown Source)
	at com.google.firebase.concurrent.CustomThreadFactory$$ExternalSyntheticLambda0.run(Unknown Source)
	... 1 more
2026-12-08 23:55:18.237 ExtCheck[14422:45611] I/ExtCheck: PASS GL shaders: linked
2026-12-08 23:55:18.239 ExtCheck[14422:45611] I/ExtCheck: INFO GL bridge cost: 91 ns a call (10,000 glIsEnabled calls)
2026-12-08 23:55:18.692 ExtCheck[14422:45437] I/ExtCheck: FAIL silent sign in: ApiException 4 4: Sign in with Apple needed
2026-12-08 23:55:18.692 ExtCheck[14422:45437] droid-gms: APNs registration failed: no valid “aps-environment” entitlement string found for application
2026-12-08 23:55:18.828 ExtCheck[14422:45611] I/ExtCheck: PASS GL frame: OpenGL ES 2.0 APPLE-21.1.1
2026-12-08 23:55:18.935 ExtCheck[14422:45437] I/ExtCheck: FAIL push register: answer Bundle[{error=SERVICE_NOT_AVAILABLE}]
2026-12-08 23:55:20.420 ExtCheck[14422:45437] droid-gms: Google Play Billing -> StoreKit: products come from App Store Connect (same product ids); purchases carry no Google signature, so check them on your server with Apple
2026-12-08 23:55:20.467 ExtCheck[14422:45973] I/ExtCheck: PASS billing connect: code 0 
2026-12-08 23:55:22.471 ExtCheck[14422:45811] I/ExtCheck: INFO geocoder: no match
2026-12-08 23:55:24.893 ExtCheck[14422:45582] droid-extras: not in App Store Connect: [lab.premium.month]
2026-12-08 23:55:24.923 ExtCheck[14422:46001] I/ExtCheck: FAIL billing products subs: code 0 
2026-12-08 23:55:25.307 ExtCheck[14422:45580] droid-extras: not in App Store Connect: [lab.coins]
2026-12-08 23:55:25.307 ExtCheck[14422:46002] I/ExtCheck: FAIL billing products inapp: code 0 
2026-12-08 23:55:26.242 ExtCheck[14422:45878] I/ExtCheck: INFO GL frame rate: 0 fps over 8 s (0 frames), slowest frame 0.0 ms
2026-12-08 23:55:35.149 ExtCheck[14422:45437] I/ExtCheck: PASS open link: handed to another app
2026-12-08 23:55:35.403 ExtCheck[14422:45437] I/ExtCheck: PASS share sheet: shown
2026-12-08 23:55:35.404 ExtCheck[14422:45437] I/ExtCheck: INFO opened by link: no (launcher)
2026-12-08 23:55:40.970 ExtCheck[14422:45437] I/ExtCheck: DONE all checks: finished (anything missing above never answered)
## app's system log (last lines, full in sim-applog.log)
2026-12-08 23:57:30.408 Df ExtCheck[18076:d83e] [com.apple.LocationSupport:Connection] #Warning Connection interrupted!
2026-12-08 23:57:30.408 Df ExtCheck[18076:d8ad] [com.apple.runningboard:monitor] Received state update for 15180 (osservice<com.apple.sharinguiservice>, running-suspended-NotVisible
2026-12-08 23:57:30.409 A  ExtCheck[18076:d83e] (LocationSupport) CL: CLConnection::handleInterruption
2026-12-08 23:57:30.409 Df ExtCheck[18076:d8ad] [com.apple.FrontBoard:Process] [osservice<com.apple.sharinguiservice>:15180] Setting process task state to: Suspended
2026-12-08 23:57:30.409 Df ExtCheck[18076:d83e] [com.apple.LocationSupport:Connection] {"msg":"CLConnection::handleInterruption", "event":activity}
2026-12-08 23:57:30.409 A  ExtCheck[18076:d83e] (LocationSupport) CL: Sending cached messages to daemon
2026-12-08 23:57:30.409 Df ExtCheck[18076:d83e] [com.apple.LocationSupport:Connection] {"msg":"Sending cached messages to daemon", "event":activity}
2026-12-08 23:57:30.409 A  ExtCheck[18076:d83e] (LocationSupport) CL: CLConnection::sendMessage
2026-12-08 23:57:30.410 A  ExtCheck[18076:d83e] (LocationSupport) CL: CLConnection::sendMessage
2026-12-08 23:57:30.411 A  ExtCheck[18076:d83e] (LocationSupport) CL: CLConnection::sendMessage
2026-12-08 23:57:30.411 A  ExtCheck[18076:d83e] (CoreLocation) CL: CLClientInterruptionHandler
2026-12-08 23:57:30.411 Df ExtCheck[18076:d83e] [com.apple.locationd.Core:Client] {"msg":"CLClientInterruptionHandler", "event":activity, "client":"0x12f714330"}
2026-12-08 23:57:30.411 Df ExtCheck[18076:d83e] [com.apple.xpc:connection] [0x1157450c0] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
2026-12-08 23:57:30.411 Df ExtCheck[18076:d83e] [com.apple.LocationSupport:Connection] #Warning Connection interrupted!
2026-12-08 23:57:30.412 A  ExtCheck[18076:d83e] (LocationSupport) CL: CLConnection::handleInterruption
2026-12-08 23:57:30.412 Df ExtCheck[18076:d83e] [com.apple.LocationSupport:Connection] {"msg":"CLConnection::handleInterruption", "event":activity}
2026-12-08 23:57:30.412 A  ExtCheck[18076:d83e] (LocationSupport) CL: Sending cached messages to daemon
2026-12-08 23:57:30.412 Df ExtCheck[18076:d83e] [com.apple.LocationSupport:Connection] {"msg":"Sending cached messages to daemon", "event":activity}
2026-12-08 23:57:30.413 A  ExtCheck[18076:d83e] (LocationSupport) CL: CLConnection::sendMessage
2026-12-08 23:57:30.483 A  ExtCheck[18076:d83e] (LocationSupport) CL: CLConnection::sendMessage
2026-12-08 23:57:30.483 A  ExtCheck[18076:d83e] (LocationSupport) CL: CLConnection::sendMessage
2026-12-08 23:57:30.483 A  ExtCheck[18076:d83e] (CoreLocation) CL: CLClientInterruptionHandler
2026-12-08 23:57:30.484 Df ExtCheck[18076:d83e] [com.apple.locationd.Core:Client] {"msg":"CLClientInterruptionHandler", "event":activity, "client":"0x11542d180"}
2026-12-08 23:57:30.576 A  ExtCheck[18076:de8d] (CoreLocation) CL: CLLocationManager
2026-12-08 23:57:30.576 Df ExtCheck[18076:de8d] [com.apple.locationd.Core:Client] {"msg":"CLLocationManager", "event":activity, "_cmd":onClientEventRegistration:, "self":"0x6000000ae340", "clientKey":icom.duckyisc00l.extcheck:}
## where the time went
+0s start
+8s signed
+192s booted, home screen up
+262s installed
+268s launched
+348s watched 40s
+348s input tool ready
+429s steps done
+442s recording turned into GIF and contact sheet
+448s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+2s] AXe ready: v2.2.0-dirty
[+11s] Pillow ready
[+32s] frames.swift compiled
[+32s] all ready
