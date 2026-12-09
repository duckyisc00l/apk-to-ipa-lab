## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 364 calls, 9 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x353
- fixed  j$/util/g0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/k0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/o0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x2
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x3
- NO HELPER  java/util/Locale.stripExtensions()Ljava/util/Locale;  x1
- NO HELPER  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x2
- NO HELPER  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x2
