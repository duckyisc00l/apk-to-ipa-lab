## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 164 calls, 18 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x13
- fixed  java/lang/Boolean.hashCode(Z)I  x17
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/Integer.hashCode(I)I (in the rt jar, but missing at run time)  x62
- fixed  java/lang/Long.hashCode(J)I (in the rt jar, but missing at run time)  x22
- fixed  java/lang/String.join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;  x2
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x33
- fixed  java/util/ArrayList.sort(Ljava/util/Comparator;)V  x1
- fixed  java/util/Collection.stream()Llab/j8/stream/Stream;  x1
- fixed  java/util/Comparator.comparingInt(Llab/j8/function/ToIntFunction;)Ljava/util/Comparator;  x1
- fixed  java/util/HashMap.forEach(Llab/j8/function/BiConsumer;)V  x2
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x1
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Map.forEach(Llab/j8/function/BiConsumer;)V  x1
- fixed  java/util/Map.remove(Ljava/lang/Object;Ljava/lang/Object;)Z  x2
- fixed  java/util/Objects.nonNull(Ljava/lang/Object;)Z  x1
- fixed  java/util/concurrent/atomic/AtomicReference.updateAndGet(Llab/j8/function/UnaryOperator;)Ljava/lang/Object;  x2
