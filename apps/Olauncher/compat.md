## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 39 calls, 8 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x3
- fixed  java/lang/Boolean.hashCode(Z)I  x9
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/Integer.hashCode(I)I (in the rt jar, but missing at run time)  x11
- fixed  java/lang/Long.hashCode(J)I (in the rt jar, but missing at run time)  x12
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
