## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 107 calls, 4 methods
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x100
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x2
- fixed  java/util/Locale.getScript()Ljava/lang/String; (in the rt jar, but missing at run time)  x3
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x2
