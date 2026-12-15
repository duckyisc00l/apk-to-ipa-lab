## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 65 calls, 4 methods
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x59
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x2
- fixed  java/util/Locale.getScript()Ljava/lang/String;  x3
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
