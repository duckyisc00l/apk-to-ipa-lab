## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 6 calls, 5 methods
- fixed  java/lang/Runtime.exec(Ljava/lang/String;)Ljava/lang/Process; (in the rt jar, but missing at run time)  x2
- fixed  java/lang/System.exit(I)V (in the rt jar, but missing at run time)  x1
- fixed  java/lang/reflect/Method.invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; (in the rt jar, but missing at run time)  x1
- fixed  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x1
- fixed  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x1
