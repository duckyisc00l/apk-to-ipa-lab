## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 108 calls, 14 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x6
- fixed  java/lang/Boolean.hashCode(Z)I  x3
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/Integer.hashCode(I)I (in the rt jar, but missing at run time)  x2
- fixed  java/lang/Long.hashCode(J)I (in the rt jar, but missing at run time)  x1
- fixed  java/lang/Runtime.exec(Ljava/lang/String;)Ljava/lang/Process; (in the rt jar, but missing at run time)  x17
- fixed  java/lang/Runtime.exec([Ljava/lang/String;)Ljava/lang/Process; (in the rt jar, but missing at run time)  x10
- fixed  java/lang/System.exit(I)V (in the rt jar, but missing at run time)  x3
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x60
- fixed  java/util/ArrayList.forEach(Llab/j8/function/Consumer;)V  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
