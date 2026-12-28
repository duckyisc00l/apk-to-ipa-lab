## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 10 calls, 3 methods
- fixed  java/lang/System.exit(I)V (in the rt jar, but missing at run time)  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x8
- fixed  java/util/Locale.getScript()Ljava/lang/String; (in the rt jar, but missing at run time)  x1
