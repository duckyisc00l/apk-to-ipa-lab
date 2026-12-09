## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 321 calls, 9 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x309
- fixed  j$/util/h0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/l0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/p0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x4
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x2
