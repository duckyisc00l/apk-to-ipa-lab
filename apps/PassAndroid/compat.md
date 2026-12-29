## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 170 calls, 11 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x54
- fixed  java/io/File.toPath()Llab/nio/file/Path;  x1
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x107
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x1
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.getScript()Ljava/lang/String; (in the rt jar, but missing at run time)  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x1
- fixed  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x1
- fixed  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x1
- class not in rt  javax/annotation/MatchesPattern  x2
- class not in rt  javax/annotation/MatchesPattern$Checker  x1
- class not in rt  javax/annotation/Nonnegative$Checker  x1
- class not in rt  javax/annotation/Nonnull$Checker  x1
- class not in rt  javax/annotation/RegEx$Checker  x1
- class not in rt  javax/annotation/meta/When  x4
