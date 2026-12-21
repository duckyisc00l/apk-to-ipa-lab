Compile-time stand-ins for the Google ads classes that runtime/ads uses but does not replace (AdRequest, AdSize,
listeners, callbacks...). build.sh compiles them together with runtime/ads and then deletes their classes, so the app's
own copies, from its own version of Google's ads kit, are the ones that run.
