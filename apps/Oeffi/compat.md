## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 169 calls, 18 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x92
- fixed  java/lang/Boolean.hashCode(Z)I  x4
- fixed  java/lang/Integer.hashCode(I)I (in the rt jar, but missing at run time)  x1
- fixed  java/lang/Iterable.forEach(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/Long.hashCode(J)I (in the rt jar, but missing at run time)  x4
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x41
- fixed  java/util/Arrays.stream([Ljava/lang/Object;)Llab/j8/stream/Stream;  x1
- fixed  java/util/Comparator.comparing(Llab/j8/function/Function;)Ljava/util/Comparator;  x2
- fixed  java/util/Comparator.comparing(Llab/j8/function/Function;Ljava/util/Comparator;)Ljava/util/Comparator;  x1
- fixed  java/util/Comparator.nullsLast(Ljava/util/Comparator;)Ljava/util/Comparator;  x5
- fixed  java/util/Comparator.thenComparing(Llab/j8/function/Function;)Ljava/util/Comparator;  x2
- fixed  java/util/Comparator.thenComparing(Llab/j8/function/Function;Ljava/util/Comparator;)Ljava/util/Comparator;  x4
- fixed  java/util/Objects.nonNull(Ljava/lang/Object;)Z  x1
- fixed  java/util/Objects.requireNonNull(Ljava/lang/Object;Llab/j8/function/Supplier;)Ljava/lang/Object;  x1
- fixed  java/util/Set.stream()Llab/j8/stream/Stream;  x4
- fixed  java/util/concurrent/ConcurrentHashMap.computeIfAbsent(Ljava/lang/Object;Llab/j8/function/Function;)Ljava/lang/Object;  x1
- fixed  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x2
- fixed  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x2
