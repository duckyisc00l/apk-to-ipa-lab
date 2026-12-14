## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 144 calls, 7 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x136
- fixed  java/util/Comparator.reversed()Ljava/util/Comparator;  x1
- fixed  java/util/EnumMap.forEach(Llab/j8/function/BiConsumer;)V  x1
- fixed  java/util/EnumMap.merge(Ljava/lang/Object;Ljava/lang/Object;Llab/j8/function/BiFunction;)Ljava/lang/Object;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.getDefault(Llab/Compat$LocaleCategory;)Ljava/util/Locale;  x1
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x3
- NO HELPER  java/util/Locale.getScript()Ljava/lang/String;  x2
- class not in rt  java/nio/file/FileSystem  x2
- class not in rt  java/nio/file/FileSystems  x3
- class not in rt  java/nio/file/Files  x2
- class not in rt  java/nio/file/Path  x2
- class not in rt  java/nio/file/Paths  x2
- class not in rt  java/nio/file/attribute/AclEntry  x1
- class not in rt  java/nio/file/attribute/AclEntry$Builder  x5
- class not in rt  java/nio/file/attribute/PosixFilePermissions  x4
- class not in rt  java/nio/file/attribute/UserPrincipalLookupService  x1
