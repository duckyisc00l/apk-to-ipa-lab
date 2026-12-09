## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 41 calls, 14 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x4
- fixed  java/lang/Boolean.hashCode(Z)I  x3
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/Double.hashCode(D)I (in the rt jar, but missing at run time)  x10
- fixed  java/lang/Integer.hashCode(I)I (in the rt jar, but missing at run time)  x7
- fixed  java/lang/Long.hashCode(J)I (in the rt jar, but missing at run time)  x6
- fixed  java/util/Collection.removeIf(Llab/j8/function/Predicate;)Z  x1
- fixed  java/util/HashMap.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- fixed  java/util/HashMap.remove(Ljava/lang/Object;Ljava/lang/Object;)Z  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
- fixed  java/util/Map.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x3
- NO HELPER  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x1
- NO HELPER  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x1
- class not in rt  javax/microedition/khronos/egl/EGL10  x32
- class not in rt  javax/microedition/khronos/egl/EGLContext  x4
