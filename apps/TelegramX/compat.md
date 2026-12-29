## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 469 calls, 12 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x332
- fixed  j$/util/g0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/k0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/o0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/ProcessBuilder.start()Ljava/lang/Process; (in the rt jar, but missing at run time)  x1
- fixed  java/lang/System.exit(I)V (in the rt jar, but missing at run time)  x3
- fixed  java/lang/Thread.threadId()J  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x115
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x3
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x9
- fixed  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x1
- fixed  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x1
- NO HELPER  java/util/Locale.of(Ljava/lang/String;)Ljava/util/Locale;  x1
- NO HELPER  java/util/Locale.of(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Locale;  x1
- NO HELPER  java/util/Locale.of(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Locale;  x1
- class not in rt  javax/microedition/khronos/egl/EGL10  x94
- class not in rt  javax/microedition/khronos/egl/EGLContext  x6
- class not in rt  javax/microedition/khronos/opengles/GL10  x6
