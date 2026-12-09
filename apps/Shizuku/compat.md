## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 18 calls, 8 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x4
- fixed  java/lang/Boolean.hashCode(Z)I  x1
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/Integer.hashCode(I)I (in the rt jar, but missing at run time)  x3
- fixed  java/util/ArrayList.removeIf(Llab/j8/function/Predicate;)Z  x3
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x4
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflect(Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;  x1
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflectGetter(Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;  x1
- NO HELPER  java/lang/invoke/MethodHandles.lookup()Ljava/lang/invoke/MethodHandles$Lookup;  x1
- NO HELPER  java/util/Locale.getDisplayScript(Ljava/util/Locale;)Ljava/lang/String;  x2
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x2
- class not in rt  javax/net/ssl/X509ExtendedTrustManager  x1
