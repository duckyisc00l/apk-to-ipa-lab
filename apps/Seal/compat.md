## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 34 calls, 7 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x16
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/util/AbstractMap.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x6
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x8
- fixed  java/util/Map.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- NO HELPER  java/lang/Process.isAlive()Z  x1
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x1
- NO HELPER  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x1
- NO HELPER  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x1
- class not in rt  java/nio/file/Files  x3
- class not in rt  java/nio/file/NoSuchFileException  x1
- class not in rt  java/nio/file/Paths  x1
- class not in rt  java/nio/file/attribute/BasicFileAttributes  x7
- class not in rt  java/nio/file/attribute/FileTime  x1
- class not in rt  java/time/Duration  x2
- class not in rt  javax/inject/Provider  x3
