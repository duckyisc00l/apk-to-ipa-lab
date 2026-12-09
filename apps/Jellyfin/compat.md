## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 369 calls, 9 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x348
- fixed  j$/util/f0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/j0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/n0.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x5
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x10
- NO HELPER  java/io/InputStream.transferTo(Ljava/io/OutputStream;)J  x1
- NO HELPER  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x2
- NO HELPER  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x2
- class not in rt  java/lang/ClassValue  x3
- class not in rt  java/nio/file/Files  x3
- class not in rt  java/nio/file/NoSuchFileException  x1
- class not in rt  java/nio/file/Paths  x3
- class not in rt  java/nio/file/attribute/BasicFileAttributes  x7
- class not in rt  java/nio/file/attribute/FileTime  x1
