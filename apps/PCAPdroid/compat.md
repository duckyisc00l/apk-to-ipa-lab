## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 410 calls, 12 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x315
- fixed  j$/util/h0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/l0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/p0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/Runtime.exit(I)V (in the rt jar, but missing at run time)  x2
- fixed  java/lang/System.exit(I)V (in the rt jar, but missing at run time)  x4
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x77
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x4
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x2
