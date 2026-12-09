## Java calls MobiVM's runtime lacks (rewritten where lab.Compat has a helper)
rewritten to helpers: 9 calls, 5 methods
- fixed  classes using Java 8 types MobiVM lacks (java.util.function, java.util.stream, Optional ...: now lab.j8; Locale$Category: lab.Compat)  x4
- fixed  java/lang/CharSequence.chars()Llab/j8/stream/IntStream;  x1
- fixed  java/lang/CharSequence.codePoints()Llab/j8/stream/IntStream;  x1
- fixed  java/util/Locale.forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;  x2
- fixed  java/util/Locale.toLanguageTag()Ljava/lang/String;  x1
- class not in rt  java/time/DateTimeException  x1
- class not in rt  java/time/DayOfWeek  x1
- class not in rt  java/time/Instant  x4
- class not in rt  java/time/LocalDate  x13
- class not in rt  java/time/LocalDateTime  x14
- class not in rt  java/time/LocalTime  x5
- class not in rt  java/time/Month  x1
- class not in rt  java/time/YearMonth  x4
- class not in rt  java/time/ZoneId  x6
- class not in rt  java/time/ZoneOffset  x6
- class not in rt  java/time/format/DateTimeFormatter  x2
- class not in rt  java/time/format/DateTimeFormatterBuilder  x15
- class not in rt  java/time/zone/ZoneRules  x1
