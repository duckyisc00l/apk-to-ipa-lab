## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 3 calls, 2 methods
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x2
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x1
- class not in rt  java/time/Duration  x2
