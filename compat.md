## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 111 calls, 7 methods
- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x2
- fixed  java/lang/Runtime.exec([Ljava/lang/String;)Ljava/lang/Process; (in the rt jar, but missing at run time)  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x102
- fixed  java/net/HttpURLConnection.getContentLengthLong()J  x1
- fixed  java/net/HttpURLConnection.getHeaderFieldLong(Ljava/lang/String;J)J  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x1
- fixed  java/util/Locale.getScript()Ljava/lang/String; (in the rt jar, but missing at run time)  x3
- class not in rt  javax/annotation/MatchesPattern  x2
- class not in rt  javax/annotation/MatchesPattern$Checker  x1
- class not in rt  javax/annotation/Nonnegative$Checker  x1
- class not in rt  javax/annotation/Nonnull$Checker  x1
- class not in rt  javax/annotation/RegEx$Checker  x1
- class not in rt  javax/annotation/meta/When  x4
- class not in rt  javax/inject/Provider  x6
