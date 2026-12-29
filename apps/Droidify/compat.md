## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 511 calls, 15 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x373
- fixed  com/google/common/collect/ImmutableList.forEach(Llab/j8/function/Consumer;)V  x3
- fixed  com/google/common/collect/JdkBackedImmutableMap.forEach(Llab/j8/function/BiConsumer;)V  x2
- fixed  j$/util/h0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/l0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/p0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/io/File.toPath()Llab/nio/file/Path;  x2
- fixed  java/lang/Runtime.exec([Ljava/lang/String;)Ljava/lang/Process; (in the rt jar, but missing at run time)  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x106
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x4
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.getScript()Ljava/lang/String; (in the rt jar, but missing at run time)  x2
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x10
- fixed  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x2
- fixed  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x2
