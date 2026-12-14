## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 43 calls, 11 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x31
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/util/AbstractCollection.forEach(Llab/j8/function/Consumer;)V  x1
- fixed  java/util/Collection.spliterator()Llab/j8/Spliterator;  x1
- fixed  java/util/Comparator.comparing(Llab/j8/function/Function;Ljava/util/Comparator;)Ljava/util/Comparator;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x2
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x2
- fixed  java/util/Map.forEach(Llab/j8/function/BiConsumer;)V  x1
- fixed  java/util/Set.spliterator()Llab/j8/Spliterator;  x1
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x1
- class not in rt  java/util/Locale$Builder  x3
- class not in rt  javax/annotation/processing/AbstractProcessor  x1
- class not in rt  javax/microedition/khronos/egl/EGL10  x16
- class not in rt  javax/microedition/khronos/egl/EGLContext  x3
- class not in rt  javax/microedition/khronos/opengles/GL10  x9
