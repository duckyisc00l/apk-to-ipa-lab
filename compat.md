## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 9 calls, 4 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x6
- fixed  java/util/HashMap.computeIfAbsent(Ljava/lang/Object;Llab/j8/function/Function;)Ljava/lang/Object;  x1
- fixed  java/util/List.forEach(Llab/j8/function/Consumer;)V  x1
- fixed  java/util/Map.putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
