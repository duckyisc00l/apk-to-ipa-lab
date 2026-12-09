## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 10 calls, 6 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x4
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/util/List.sort(Ljava/util/Comparator;)V  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x2
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
- NO HELPER  java/security/cert/PKIXCertPathChecker.check(Ljava/security/cert/Certificate;)V  x1
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x1
- NO HELPER  javax/net/ssl/SSLParameters.setApplicationProtocols([Ljava/lang/String;)V  x1
- NO HELPER  javax/net/ssl/SSLSocket.getApplicationProtocol()Ljava/lang/String;  x1
- class not in rt  java/security/cert/Extension  x3
- class not in rt  java/security/cert/PKIXRevocationChecker  x6
- class not in rt  javax/naming/directory/Attribute  x1
- class not in rt  javax/naming/directory/Attributes  x1
- class not in rt  javax/naming/directory/DirContext  x3
- class not in rt  javax/naming/directory/InitialDirContext  x1
- class not in rt  javax/naming/directory/SearchControls  x4
