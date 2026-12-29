## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 77 calls, 4 methods
- fixed  java/lang/Runtime.exec(Ljava/lang/String;)Ljava/lang/Process; (in the rt jar, but missing at run time)  x6
- fixed  java/lang/System.exit(I)V (in the rt jar, but missing at run time)  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x69
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x1
