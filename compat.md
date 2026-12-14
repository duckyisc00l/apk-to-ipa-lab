## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 346 calls, 13 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x18
- fixed  java/lang/Boolean.hashCode(Z)I  x35
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/Double.hashCode(D)I (in the rt jar, but missing at run time)  x7
- fixed  java/lang/Integer.hashCode(I)I (in the rt jar, but missing at run time)  x100
- fixed  java/lang/Long.compareUnsigned(JJ)I  x14
- fixed  java/lang/Long.hashCode(J)I (in the rt jar, but missing at run time)  x158
- fixed  java/util/AbstractMap.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x2
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x7
- fixed  java/util/Map.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- NO HELPER  java/io/File.toPath()Ljava/nio/file/Path;  x1
- NO HELPER  java/lang/Object.<init>(I)V  x1
- class not in rt  java/nio/file/Files  x2
- class not in rt  java/nio/file/Path  x1
