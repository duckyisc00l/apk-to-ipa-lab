## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 7 calls, 3 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x5
- fixed  java/util/Arrays.stream([Ljava/lang/Object;)Llab/j8/stream/Stream;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x1
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x1
- NO HELPER  java/util/TimeZone.observesDaylightTime()Z  x1
