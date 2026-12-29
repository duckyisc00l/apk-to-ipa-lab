## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 113 calls, 6 methods
- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x33
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x75
- fixed  java/util/Arrays.stream([Ljava/lang/Object;)Llab/j8/stream/Stream;  x1
- fixed  java/util/Comparator.comparing(Llab/j8/function/Function;)Ljava/util/Comparator;  x2
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x1
- fixed  java/util/Queue.removeIf(Llab/j8/function/Predicate;)Z  x1
- NO HELPER  java/lang/reflect/Constructor.canAccess(Ljava/lang/Object;)Z  x1
- class not in rt  java/beans/BeanInfo  x1
- class not in rt  java/beans/Introspector  x1
- class not in rt  java/beans/PropertyDescriptor  x5
