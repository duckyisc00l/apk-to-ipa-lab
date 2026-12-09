## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 17 calls, 5 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x12
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x2
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x1
- class not in rt  java/time/Duration  x2
