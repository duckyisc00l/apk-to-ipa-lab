## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 190 calls, 16 methods
- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x21
- fixed  java/lang/Boolean.hashCode(Z)I  x20
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/Integer.hashCode(I)I (in the rt jar, but missing at run time)  x18
- fixed  java/lang/Integer.max(II)I  x2
- fixed  java/lang/Long.hashCode(J)I (in the rt jar, but missing at run time)  x15
- fixed  java/lang/Math.toIntExact(J)I  x15
- fixed  java/lang/Thread.threadId()J  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x85
- fixed  java/util/ArrayList.sort(Ljava/util/Comparator;)V  x1
- fixed  java/util/Comparator.comparing(Llab/j8/function/Function;)Ljava/util/Comparator;  x2
- fixed  java/util/Comparator.reversed()Ljava/util/Comparator;  x2
- fixed  java/util/Date.from(Lorg/threeten/bp/Instant;)Ljava/util/Date;  x4
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x1
