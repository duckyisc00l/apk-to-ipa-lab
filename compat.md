## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 619 calls, 14 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x452
- fixed  j$/util/h0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/l0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/p0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/io/File.toPath()Llab/nio/file/Path;  x4
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/ProcessBuilder.start()Ljava/lang/Process; (in the rt jar, but missing at run time)  x1
- fixed  java/lang/System.exit(I)V (in the rt jar, but missing at run time)  x2
- fixed  java/lang/Thread.threadId()J  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x126
- fixed  java/net/HttpURLConnection.getContentLengthLong()J  x2
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x14
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x12
- class not in rt  java/lang/Character$UnicodeScript  x2
- class not in rt  javax/microedition/khronos/egl/EGL10  x165
- class not in rt  javax/microedition/khronos/egl/EGLContext  x10
- class not in rt  javax/microedition/khronos/opengles/GL10  x1
