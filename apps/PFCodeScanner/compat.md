## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 959 calls, 16 methods
- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x767
- fixed  j$/util/PrimitiveIterator$OfDouble.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/PrimitiveIterator$OfInt.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/PrimitiveIterator$OfLong.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/System.exit(I)V (in the rt jar, but missing at run time)  x2
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x172
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x2
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x2
- fixed  java/util/Locale.getScript()Ljava/lang/String; (in the rt jar, but missing at run time)  x2
- fixed  java/util/Locale.getUnicodeLocaleType(Ljava/lang/String;)Ljava/lang/String; (in the rt jar, but missing at run time)  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x3
- fixed  java/util/regex/Matcher.end(Ljava/lang/String;)I  x1
- fixed  java/util/regex/Matcher.group(Ljava/lang/String;)Ljava/lang/String;  x1
- fixed  java/util/regex/Matcher.start(Ljava/lang/String;)I  x1
- class not in rt  java/lang/instrument/Instrumentation  x1
