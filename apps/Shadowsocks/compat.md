## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 37 calls, 3 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x35
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
- NO HELPER  java/lang/Process.destroyForcibly()Ljava/lang/Process;  x1
- NO HELPER  java/net/URLConnection.getContentLengthLong()J  x1
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x2
- class not in rt  java/util/Base64  x1
- class not in rt  java/util/Base64$Encoder  x1
- class not in rt  javax/inject/Provider  x41
