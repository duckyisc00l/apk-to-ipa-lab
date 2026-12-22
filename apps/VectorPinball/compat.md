## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 549 calls, 5 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x539
- fixed  j$/util/PrimitiveIterator$OfDouble.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/PrimitiveIterator$OfInt.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/PrimitiveIterator$OfLong.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x7
- class not in rt  javax/microedition/khronos/opengles/GL10  x21
