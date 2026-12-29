## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 255 calls, 17 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x7
- fixed  java/lang/Boolean.hashCode(Z)I  x24
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/Integer.hashCode(I)I (in the rt jar, but missing at run time)  x51
- fixed  java/lang/Long.hashCode(J)I (in the rt jar, but missing at run time)  x22
- fixed  java/lang/Math.addExact(II)I  x1
- fixed  java/lang/Math.addExact(JJ)J  x13
- fixed  java/lang/Math.floorDiv(JJ)J  x12
- fixed  java/lang/Math.floorMod(JJ)J  x13
- fixed  java/lang/Math.multiplyExact(JJ)J  x22
- fixed  java/lang/Math.subtractExact(JJ)J  x2
- fixed  java/lang/Math.toIntExact(J)I  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x81
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x1
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x2
