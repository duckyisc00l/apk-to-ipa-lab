## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 368 calls, 9 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x350
- fixed  j$/util/f0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/j0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/n0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x3
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x9
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x4
- class not in rt  java/io/UncheckedIOException  x2
- class not in rt  java/util/concurrent/Flow$Subscriber  x3
