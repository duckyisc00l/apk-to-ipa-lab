## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 14 calls, 5 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; java.time: the ThreeTen backport; java.nio.file: lab.nio; Locale$Category: lab.Compat)  x1
- fixed  java/lang/Long.hashCode(J)I (in the rt jar, but missing at run time)  x1
- fixed  java/lang/reflect/Method.getParameterCount()I  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x10
- fixed  java/lang/reflect/Method.isDefault()Z  x1
- NO HELPER  java/lang/invoke/MethodHandle.bindTo(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;  x2
- NO HELPER  java/lang/invoke/MethodHandle.invokeWithArguments([Ljava/lang/Object;)Ljava/lang/Object;  x2
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.findSpecial(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x1
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.in(Ljava/lang/Class;)Ljava/lang/invoke/MethodHandles$Lookup;  x1
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflectSpecial(Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x1
- NO HELPER  java/lang/invoke/MethodHandles.lookup()Ljava/lang/invoke/MethodHandles$Lookup;  x1
- NO HELPER  java/lang/invoke/MethodType.methodType(Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/invoke/MethodType;  x1
