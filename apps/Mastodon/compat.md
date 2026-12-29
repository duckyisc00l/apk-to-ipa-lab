## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 587 calls, 9 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x533
- fixed  j$/util/b0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/t.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/x.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x30
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x8
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x11
- fixed  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x1
- fixed  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x1
