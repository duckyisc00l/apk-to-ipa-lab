## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 327 calls, 8 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x316
- fixed  j$/util/i0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/m0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/q0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x5
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
