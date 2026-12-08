## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 9 calls, 2 methods
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x2
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x7
- NO HELPER  java/io/File.toPath()Ljava/nio/file/Path;  x1
- NO HELPER  java/lang/Boolean.hashCode(Z)I  x35
- NO HELPER  java/lang/CharSequence.chars()Ljava/util/stream/IntStream;  x1
- NO HELPER  java/lang/CharSequence.codePoints()Ljava/util/stream/IntStream;  x1
- NO HELPER  java/lang/Long.compareUnsigned(JJ)I  x14
- NO HELPER  java/util/AbstractMap.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- NO HELPER  java/util/Locale.getDefault(Ljava/util/Locale$Category;)Ljava/util/Locale;  x1
- NO HELPER  java/util/Map.getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;  x1
- class not in rt  java/nio/file/Files  x2
- class not in rt  java/nio/file/Path  x1
- class not in rt  java/util/function/Consumer  x4
- class not in rt  java/util/function/IntConsumer  x2
- class not in rt  java/util/function/Supplier  x3
