## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 2 calls, 1 methods
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x2
- NO HELPER  java/lang/invoke/MethodHandle.bindTo(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;  x1
- NO HELPER  java/lang/invoke/MethodHandle.invokeWithArguments([Ljava/lang/Object;)Ljava/lang/Object;  x1
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflectSpecial(Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x1
- NO HELPER  java/lang/reflect/Method.isDefault()Z  x1
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x2
