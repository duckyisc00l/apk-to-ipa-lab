## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 386 calls, 8 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x378
- fixed  j$/util/F.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/J.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  j$/util/N.forEachRemaining(Llab/j8/function/Consumer;)V  x1
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x2
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
- class not in rt  java/nio/file/FileSystem  x2
- class not in rt  java/nio/file/FileSystems  x1
- class not in rt  java/nio/file/Files  x1
- class not in rt  java/nio/file/Path  x1
- class not in rt  java/nio/file/Paths  x1
- class not in rt  java/nio/file/attribute/AclEntry  x1
- class not in rt  java/nio/file/attribute/AclEntry$Builder  x5
- class not in rt  java/nio/file/attribute/PosixFilePermissions  x2
- class not in rt  java/nio/file/attribute/UserPrincipalLookupService  x1
