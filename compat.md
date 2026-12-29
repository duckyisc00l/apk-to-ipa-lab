## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 79 calls, 7 methods
- fixed  java/lang/ProcessBuilder.start()Ljava/lang/Process; (in the rt jar, but missing at run time)  x1
- fixed  java/lang/Runtime.exec([Ljava/lang/String;)Ljava/lang/Process; (in the rt jar, but missing at run time)  x1
- fixed  java/lang/System.exit(I)V (in the rt jar, but missing at run time)  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x70
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale; (in the rt jar, but missing at run time)  x2
- fixed  java/util/Locale.getScript()Ljava/lang/String; (in the rt jar, but missing at run time)  x3
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String; (in the rt jar, but missing at run time)  x1
