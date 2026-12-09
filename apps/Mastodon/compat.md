## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 549 calls, 6 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x527
- fixed  j$/util/b0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/t.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/x.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x8
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x11
- NO HELPER  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x1
- NO HELPER  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x1
