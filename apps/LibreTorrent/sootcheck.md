# MobiVM read check (Soot)

5183 classes, 29638 methods read in 22 s: 1 MobiVM can't read

- org.acra.builder.ReportBuilder void build(org.acra.builder.ReportExecutor): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.app.ActivityManager$RunningServiceInfo doesn't have field pid : int; failed to resolve in superclasses and interfacesLooking in android.app.ActivityManager$RunningServiceInfo which has fields []
Looking in java.lang.Object which has fields []


### org.acra.builder.ReportBuilder void build(org.acra.builder.ReportExecutor)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.app.ActivityManager$RunningServiceInfo doesn't have field pid : int; failed to resolve in superclasses and interfacesLooking in android.app.ActivityManager$RunningServiceInfo which has fields []
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.internal.AbstractInstanceFieldRef.getField(AbstractInstanceFieldRef.java:89)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:725)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
build(Lorg/acra/builder/ReportExecutor;)V
    TRYCATCHBLOCK L0 L1 L2 java/lang/Exception
    TRYCATCHBLOCK L3 L4 L5 java/lang/Exception
    TRYCATCHBLOCK L6 L7 L8 java/lang/InterruptedException
    TRYCATCHBLOCK L6 L7 L9 java/util/concurrent/ExecutionException
    TRYCATCHBLOCK L10 L11 L12 java/lang/Exception
    TRYCATCHBLOCK L13 L14 L15 java/lang/Exception
    TRYCATCHBLOCK L16 L17 L18 null
    TRYCATCHBLOCK L19 L20 L18 null
    TRYCATCHBLOCK L21 L22 L18 null
    TRYCATCHBLOCK L22 L23 L24 null
    TRYCATCHBLOCK L25 L26 L27 java/lang/Exception
    TRYCATCHBLOCK L26 L28 L29 org/json/JSONException
    TRYCATCHBLOCK L26 L28 L30 java/lang/Exception
    TRYCATCHBLOCK L28 L31 L32 org/json/JSONException
    TRYCATCHBLOCK L28 L31 L33 java/lang/Exception
    TRYCATCHBLOCK L34 L35 L27 java/lang/Exception
    TRYCATCHBLOCK L36 L37 L27 java/lang/Exception
    TRYCATCHBLOCK L38 L39 L27 java/lang/Exception
    TRYCATCHBLOCK L40 L41 L27 java/lang/Exception
    TRYCATCHBLOCK L42 L27 L27 java/lang/Exception
    TRYCATCHBLOCK L43 L44 L45 java/lang/Exception
    TRYCATCHBLOCK L46 L47 L48 java/lang/Exception
    TRYCATCHBLOCK L49 L50 L51 org/acra/util/SystemServices$ServiceNotReachedException
    TRYCATCHBLOCK L52 L53 L51 org/acra/util/SystemServices$ServiceNotReachedException
    TRYCATCHBLOCK L53 L54 L51 org/acra/util/SystemServices$ServiceNotReachedException
    TRYCATCHBLOCK L55 L56 L57 java/lang/SecurityException
    TRYCATCHBLOCK L55 L56 L51 org/acra/util/SystemServices$ServiceNotReachedException
    TRYCATCHBLOCK L58 L59 L51 org/acra/util/SystemServices$ServiceNotReachedException
    TRYCATCHBLOCK L60 L61 L51 org/acra/util/SystemServices$ServiceNotReachedException
    ALOAD 1
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    POP
    ALOAD 1
    GETFIELD org/acra/builder/ReportExecutor.schedulerStarter : Lorg/libtorrent4j/BDecodeNode;
    ASTORE 14
    ALOAD 0
    GETFIELD org/acra/builder/ReportBuilder.message : Ljava/lang/String;
    IFNONNULL L62
    ALOAD 0
    GETFIELD org/acra/builder/ReportBuilder.exception : Ljava/lang/Throwable;
    IFNONNULL L62
    ALOAD 0
    LDC "Report requested by developer"
    PUTFIELD org/acra/builder/ReportBuilder.message : Ljava/lang/String;
   L62
    ALOAD 1
    GETFIELD org/acra/builder/ReportExecutor.processFinisher : Lorg/acra/util/ProcessFinisher;
    ASTORE 20
    ALOAD 1
    GETFIELD org/acra/builder/ReportExecutor.reportingAdministrators : Ljava/util/ArrayList;
    ASTORE 23
    ALOAD 1
    GETFIELD org/acra/builder/ReportExecutor.config : Lorg/acra/config/CoreConfiguration;
    ASTORE 21
    ALOAD 1
    GETFIELD org/acra/builder/ReportExecutor.context : Lorg/proninyaroslav/libretorrent/MainApplication;
    ASTORE 22
    ALOAD 1
    GETFIELD org/acra/builder/ReportExecutor.isEnabled : Z
    IFNE L63
    GETSTATIC org/acra/ACRA.errorReporter : Lorg/acra/ErrorReporter;
    ASTORE 1
    LDC "ACRA"
    LDC "ACRA is disabled. Report not sent."
    INVOKESTATIC android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
    POP
    RETURN
   L63
    ALOAD 23
    INVOKEVIRTUAL java/util/ArrayList.size ()I
    ISTORE 3
    ICONST_0
    ISTORE 2
    ACONST_NULL
    ASTORE 11
   L64
    ILOAD 2
    ILOAD 3
    IF_ICMPGE L65
    ALOAD 23
    ILOAD 2
    INVOKEVIRTUAL java/util/ArrayList.get (I)Ljava/lang/Object;
    CHECKCAST org/acra/config/ReportingAdministrator
    ASTORE 12
   L0
    ALOAD 12
    ALOAD 22
    ALOAD 21
    ALOAD 0
    INVOKEINTERFACE org/acra/config/ReportingAdministrator.shouldStartCollecting (Landroid/content/Context;Lorg/acra/config/CoreConfiguration;Lorg/acra/builder/ReportBuilder;)Z (itf)
    ISTORE 10
   L1
    ILOAD 10
    IFNE L66
    ALOAD 12
    ASTORE 11
   L66
    IINC 2 1
    GOTO L64
   L2
    ASTORE 13
    GETSTATIC org/acra/ACRA.errorReporter : Lorg/acra/ErrorReporter;
    ASTORE 15
    ALOAD 12
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    INVOKEVIRTUAL java/lang/Class.getName ()Ljava/lang/String;
    ASTORE 12
    NEW java/lang/StringBuilder
    DUP
    LDC "ReportingAdministrator "
    INVOKESPECIAL java/lang/StringBuilder.<init> (Ljava/lang/String;)V
    ASTORE 15
    ALOAD 15
    ALOAD 12
    INVOKEVIRTUAL java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
    POP
    ALOAD 15
    LDC " threw exception"
    INVOKEVIRTUAL java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
    POP
    LDC "ACRA"
    ALOAD 15
    INVOKEVIRTUAL java/lang/StringBuilder.toString ()Ljava/lang/String;
    ALOAD 13
    INVOKESTATIC android/util/Log.w (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    POP
    GOTO L66
   L65
    ALOAD 11
    IFNONNULL L67
    ALOAD 1
    GETFIELD org/acra/builder/ReportExecutor.crashReportDataFactory : Lorg/acra/data/CrashReportDataFactory;
    ASTORE 12
    ALOAD 12
    GETFIELD org/acra/data/CrashReportDataFactory.config : Lorg/acra/config/CoreConfiguration;
    GETFIELD org/acra/config/CoreConfiguration.parallel : Z
    IFEQ L68
    INVOKESTATIC java/util/concurrent/Executors.newCachedThreadPool ()Ljava/util/concurrent/ExecutorService;
    ASTORE 13
   L69
    LDC "ReportingAdministrator "
    ASTORE 19
    GOTO L70
   L68
    INVOKESTATIC java/util/concurrent/Executors.newSingleThreadExecutor ()Ljava/util/concurrent/ExecutorService;
    ASTORE 13
    GOTO L69
   L70
    NEW org/acra/data/CrashReportData
    DUP
    INVOKESPECIAL org/acra/data/CrashReportData.<init> ()V
    ASTORE 18
    ALOAD 12
    GETFIELD org/acra/data/CrashReportDataFactory.collectors : Ljava/util/List;
    ASTORE 15
    NEW java/util/LinkedHashMap
    DUP
    INVOKESPECIAL java/util/LinkedHashMap.<init> ()V
    ASTORE 24
    ALOAD 15
    ... 939 more lines
```
