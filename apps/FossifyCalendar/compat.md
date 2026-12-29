## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 427 calls, 17 methods
- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x34
- fixed  java/lang/Boolean.hashCode(Z)I  x40
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/Double.hashCode(D)I (in the rt jar, but missing at run time)  x7
- fixed  java/lang/Integer.hashCode(I)I (in the rt jar, but missing at run time)  x115
- fixed  java/lang/Long.compareUnsigned(JJ)I  x14
- fixed  java/lang/Long.hashCode(J)I (in the rt jar, but missing at run time)  x91
- fixed  java/lang/Math.floorMod(II)I  x1
- fixed  java/lang/Math.toIntExact(J)I  x15
- fixed  java/lang/System.exit(I)V (in the rt jar, but missing at run time)  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x95
- fixed  java/util/AbstractMap.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x2
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x7
- fixed  java/util/Map.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
