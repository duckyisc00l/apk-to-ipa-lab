## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 149 calls, 9 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x21
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/ProcessBuilder.start()Ljava/lang/Process; (in the rt jar, but missing at run time)  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x111
- fixed  java/util/AbstractMap.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x4
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x8
- fixed  java/util/Map.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- NO HELPER  java/lang/Process.destroyForcibly()Ljava/lang/Process;  x1
