## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 501 calls, 13 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x352
- fixed  j$/util/f0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/j0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/n0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/io/InputStream.transferTo(Ljava/io/OutputStream;)J  x1
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x123
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x5
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x10
- fixed  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x2
- fixed  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x2
