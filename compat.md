## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 262 calls, 10 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x158
- fixed  java/lang/Runtime.exit(I)V (in the rt jar, but missing at run time)  x2
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x92
- fixed  java/util/Comparator.reversed()Ljava/util/Comparator;  x1
- fixed  java/util/EnumMap.forEach(Llab/j8/function/BiConsumer;)V  x1
- fixed  java/util/EnumMap.merge(Ljava/lang/Object;Ljava/lang/Object;Llab/j8/function/BiFunction;)Ljava/lang/Object;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x1
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.getScript()Ljava/lang/String; (in the rt jar, but missing at run time)  x2
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x3
