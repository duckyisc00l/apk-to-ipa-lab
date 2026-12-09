## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 589 calls, 13 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x17
- fixed  java/lang/Boolean.hashCode(Z)I  x26
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/Double.hashCode(D)I (in the rt jar, but missing at run time)  x7
- fixed  java/lang/Integer.compareUnsigned(II)I  x4
- fixed  java/lang/Integer.hashCode(I)I (in the rt jar, but missing at run time)  x90
- fixed  java/lang/Long.compareUnsigned(JJ)I  x15
- fixed  java/lang/Long.hashCode(J)I (in the rt jar, but missing at run time)  x419
- fixed  java/util/AbstractMap.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x6
- fixed  java/util/Map.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x1
