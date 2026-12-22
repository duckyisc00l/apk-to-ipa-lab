# MobiVM read check (Soot)

27237 classes, 125961 methods read in 140 s: 2 MobiVM can't read

- io.element.android.libraries.matrix.impl.spaces.RustLeaveSpaceHandle$1 java.lang.Object invokeSuspend(java.lang.Object): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.app.ActivityManager$RunningServiceInfo doesn't have field foreground : boolean; failed to resolve in superclasses and interfacesLooking in android.app.ActivityManager$RunningServiceInfo which has fields []
Looking in java.lang.Object which has fields []

- io.sentry.android.core.DefaultAndroidEventProcessor void processNonCachedEvent(io.sentry.SentryBaseEvent,io.sentry.Hint): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []


### io.element.android.libraries.matrix.impl.spaces.RustLeaveSpaceHandle$1 java.lang.Object invokeSuspend(java.lang.Object)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.app.ActivityManager$RunningServiceInfo doesn't have field foreground : boolean; failed to resolve in superclasses and interfacesLooking in android.app.ActivityManager$RunningServiceInfo which has fields []
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.internal.AbstractInstanceFieldRef.getField(AbstractInstanceFieldRef.java:89)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:725)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    TRYCATCHBLOCK L0 L1 L2 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L0 L1 L3 java/lang/Exception
    TRYCATCHBLOCK L0 L1 L4 null
    TRYCATCHBLOCK L5 L6 L4 null
    TRYCATCHBLOCK L6 L7 L2 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L6 L7 L3 java/lang/Exception
    TRYCATCHBLOCK L6 L7 L4 null
    TRYCATCHBLOCK L8 L9 L4 null
    TRYCATCHBLOCK L9 L10 L4 null
    TRYCATCHBLOCK L11 L12 L4 null
    TRYCATCHBLOCK L13 L14 L4 null
    TRYCATCHBLOCK L15 L16 L17 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L15 L16 L18 java/lang/Exception
    TRYCATCHBLOCK L19 L20 L17 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L19 L20 L18 java/lang/Exception
    TRYCATCHBLOCK L21 L22 L23 null
    TRYCATCHBLOCK L24 L25 L23 null
    TRYCATCHBLOCK L26 L27 L23 null
    TRYCATCHBLOCK L28 L29 L23 null
    TRYCATCHBLOCK L30 L31 L23 null
    TRYCATCHBLOCK L32 L33 L34 null
    TRYCATCHBLOCK L35 L36 L37 null
    TRYCATCHBLOCK L38 L39 L40 null
    TRYCATCHBLOCK L41 L42 L43 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L41 L42 L44 java/lang/Exception
    TRYCATCHBLOCK L45 L46 L43 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L45 L46 L44 java/lang/Exception
    TRYCATCHBLOCK L47 L48 L43 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L47 L48 L44 java/lang/Exception
    TRYCATCHBLOCK L49 L50 L43 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L49 L50 L44 java/lang/Exception
    TRYCATCHBLOCK L51 L52 L53 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L51 L52 L54 java/lang/Exception
    TRYCATCHBLOCK L55 L56 L53 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L55 L56 L54 java/lang/Exception
    TRYCATCHBLOCK L57 L58 L53 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L57 L58 L54 java/lang/Exception
    TRYCATCHBLOCK L58 L59 L60 null
    TRYCATCHBLOCK L61 L62 L60 null
    TRYCATCHBLOCK L62 L63 L60 null
    TRYCATCHBLOCK L64 L65 L60 null
    TRYCATCHBLOCK L65 L66 L60 null
    TRYCATCHBLOCK L67 L68 L53 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L67 L68 L54 java/lang/Exception
    TRYCATCHBLOCK L69 L70 L70 null
    TRYCATCHBLOCK L71 L72 L53 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L71 L72 L54 java/lang/Exception
    ALOAD 0
    GETFIELD io/element/android/libraries/matrix/impl/spaces/RustLeaveSpaceHandle$1.$r8$classId : I
    ISTORE 5
    ICONST_0
    ISTORE 3
    ICONST_0
    ISTORE 4
    GETSTATIC kotlin/Unit.INSTANCE : Lkotlin/Unit;
    ASTORE 9
    GETSTATIC kotlin/coroutines/intrinsics/CoroutineSingletons.COROUTINE_SUSPENDED : Lkotlin/coroutines/intrinsics/CoroutineSingletons;
    ASTORE 10
    ALOAD 0
    GETFIELD io/element/android/libraries/matrix/impl/spaces/RustLeaveSpaceHandle$1.this$0 : Ljava/lang/Object;
    ASTORE 11
    ICONST_1
    ISTORE 2
    ILOAD 5
    TABLESWITCH
      0: L73
      1: L74
      2: L75
      3: L76
      4: L77
      5: L78
      6: L79
      7: L80
      8: L81
      9: L82
      10: L83
      11: L84
      12: L85
      13: L86
      14: L87
      15: L88
      16: L89
      17: L90
      18: L91
      19: L92
      20: L93
      21: L94
      22: L95
      23: L96
      24: L97
      25: L98
      26: L99
      27: L100
      28: L101
      default: L102
   L102
    ALOAD 0
    GETFIELD io/element/android/libraries/matrix/impl/spaces/RustLeaveSpaceHandle$1.L$0 : Ljava/lang/Object;
    CHECKCAST androidx/datastore/preferences/core/MutablePreferences
    ASTORE 10
    ALOAD 1
    INVOKESTATIC kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
    ALOAD 11
    CHECKCAST io/element/android/libraries/push/impl/store/DefaultPushDataStore
    GETFIELD io/element/android/libraries/push/impl/store/DefaultPushDataStore.batteryOptimizationBannerState : Landroidx/datastore/preferences/core/Preferences$Key;
    ASTORE 11
    ALOAD 10
    ALOAD 11
    INVOKEVIRTUAL androidx/datastore/preferences/core/MutablePreferences.get (Landroidx/datastore/preferences/core/Preferences$Key;)Ljava/lang/Object;
    CHECKCAST java/lang/Integer
    ASTORE 1
    ILOAD 4
    ISTORE 2
    ALOAD 1
    IFNULL L103
    ALOAD 1
    INVOKEVIRTUAL java/lang/Integer.intValue ()I
    ISTORE 2
   L103
    ILOAD 2
    IFEQ L104
    ILOAD 2
    ICONST_1
    IF_ICMPEQ L104
    ILOAD 2
    ICONST_2
    IF_ICMPNE L105
    GOTO L106
   L105
    ILOAD 2
    LDC "Invalid value for showBatteryOptimizationBanner: "
    INVOKESTATIC okhttp3/internal/_UtilJvmKt$$ExternalSyntheticLambda0.m$1 (ILjava/lang/String;)V
    ACONST_NULL
    ASTORE 9
    ALOAD 9
    ARETURN
   L104
    ALOAD 0
    GETFIELD io/element/android/libraries/matrix/impl/spaces/RustLeaveSpaceHandle$1.label : I
    ISTORE 2
   L106
    ALOAD 10
    ALOAD 11
    NEW java/lang/Integer
    DUP
    ILOAD 2
    INVOKESPECIAL java/lang/Integer.<init> (I)V
    INVOKEVIRTUAL androidx/datastore/preferences/core/MutablePreferences.set (Landroidx/datastore/preferences/core/Preferences$Key;Ljava/lang/Object;)V
    ALOAD 9
    ARETURN
    ALOAD 9
    ARETURN
   L101
    ALOAD 0
    GETFIELD io/element/android/libraries/matrix/impl/spaces/RustLeaveSpaceHandle$1.label : I
    ISTORE 2
    ILOAD 2
    IFEQ L107
    ILOAD 2
    ICONST_1
    ... 2630 more lines
```

### io.sentry.android.core.DefaultAndroidEventProcessor void processNonCachedEvent(io.sentry.SentryBaseEvent,io.sentry.Hint)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.internal.AbstractInstanceFieldRef.getField(AbstractInstanceFieldRef.java:89)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:725)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
processNonCachedEvent(Lio/sentry/SentryBaseEvent;Lio/sentry/Hint;)V
    TRYCATCHBLOCK L0 L1 L2 null
    TRYCATCHBLOCK L3 L4 L5 null
    TRYCATCHBLOCK L6 L7 L5 null
    TRYCATCHBLOCK L8 L9 L5 null
    ALOAD 1
    GETFIELD io/sentry/SentryBaseEvent.contexts : Lio/sentry/protocol/Contexts;
    INVOKEVIRTUAL io/sentry/protocol/Contexts.getApp ()Lio/sentry/protocol/App;
    ASTORE 6
    ALOAD 6
    ASTORE 5
    ALOAD 6
    IFNONNULL L10
    NEW io/sentry/protocol/App
    DUP
    ACONST_NULL
    INVOKESPECIAL io/sentry/protocol/App.<init> (Llab/r8/java_slang_sObject;)V
    ASTORE 5
   L10
    ALOAD 0
    GETFIELD io/sentry/android/core/DefaultAndroidEventProcessor.context : Landroid/content/Context;
    ASTORE 6
    ALOAD 5
    GETSTATIC io/sentry/android/core/ContextUtils.applicationName : Lcoil3/request/ViewTargetDisposable;
    ALOAD 6
    INVOKEVIRTUAL coil3/request/ViewTargetDisposable.getValue (Landroid/content/Context;)Ljava/lang/Object;
    CHECKCAST java/lang/String
    PUTFIELD io/sentry/protocol/App.appName : Ljava/lang/String;
    INVOKESTATIC io/sentry/android/core/performance/AppStartMetrics.getInstance ()Lio/sentry/android/core/performance/AppStartMetrics;
    ALOAD 0
    GETFIELD io/sentry/android/core/DefaultAndroidEventProcessor.options : Lio/sentry/android/core/SentryAndroidOptions;
    INVOKEVIRTUAL io/sentry/android/core/performance/AppStartMetrics.getAppStartTimeSpanWithFallback (Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/performance/TimeSpan;
    ASTORE 6
    ALOAD 6
    INVOKEVIRTUAL io/sentry/android/core/performance/TimeSpan.hasStarted ()Z
    ISTORE 4
    ACONST_NULL
    ASTORE 7
    ILOAD 4
    IFEQ L11
    ALOAD 6
    INVOKEVIRTUAL io/sentry/android/core/performance/TimeSpan.getStartTimestamp ()Lio/sentry/SentryLongDate;
    ASTORE 6
    ALOAD 6
    IFNONNULL L12
    ACONST_NULL
    ASTORE 6
    GOTO L13
   L12
    NEW java/util/Date
    DUP
    ALOAD 6
    GETFIELD io/sentry/SentryLongDate.nanos : J
    L2D
    LDC 1000000.0
    DDIV
    D2L
    INVOKESPECIAL java/util/Date.<init> (J)V
    ASTORE 6
   L13
    ALOAD 5
    ALOAD 6
    PUTFIELD io/sentry/protocol/App.appStartTime : Ljava/util/Date;
   L11
    ALOAD 2
    INVOKESTATIC io/sentry/util/Objects.isFromHybridSdk (Lio/sentry/Hint;)Z
    IFNE L14
    ALOAD 5
    GETFIELD io/sentry/protocol/App.inForeground : Ljava/lang/Boolean;
    IFNONNULL L14
    GETSTATIC io/sentry/android/core/AppState.instance : Lio/sentry/android/core/AppState;
    GETFIELD io/sentry/android/core/AppState.inBackground : Ljava/lang/Boolean;
    ASTORE 2
    ALOAD 2
    IFNULL L14
    ALOAD 5
    ALOAD 2
    INVOKEVIRTUAL java/lang/Boolean.booleanValue ()Z
    ICONST_1
    IXOR
    INVOKESTATIC java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
    PUTFIELD io/sentry/protocol/App.inForeground : Ljava/lang/Boolean;
   L14
    ALOAD 0
    GETFIELD io/sentry/android/core/DefaultAndroidEventProcessor.context : Landroid/content/Context;
    ASTORE 2
    ALOAD 0
    GETFIELD io/sentry/android/core/DefaultAndroidEventProcessor.options : Lio/sentry/android/core/SentryAndroidOptions;
    ASTORE 9
    ALOAD 9
    INVOKEVIRTUAL io/sentry/SentryOptions.getLogger ()Lio/sentry/ILogger;
    ASTORE 8
    ALOAD 0
    GETFIELD io/sentry/android/core/DefaultAndroidEventProcessor.buildInfoProvider : Lio/sentry/android/core/BuildInfoProvider;
    ASTORE 6
    ALOAD 2
    ALOAD 8
    ALOAD 6
    INVOKESTATIC io/sentry/android/core/ContextUtils.getPackageInfo (Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/BuildInfoProvider;)Landroid/content/pm/PackageInfo;
    ASTORE 8
    ALOAD 8
    IFNULL L9
    ALOAD 8
    ALOAD 6
    INVOKESTATIC io/sentry/android/core/ContextUtils.getVersionCode (Landroid/content/pm/PackageInfo;Lio/sentry/android/core/BuildInfoProvider;)Ljava/lang/String;
    ASTORE 2
    ALOAD 1
    GETFIELD io/sentry/SentryBaseEvent.dist : Ljava/lang/String;
    IFNONNULL L15
    ALOAD 1
    ALOAD 2
    PUTFIELD io/sentry/SentryBaseEvent.dist : Ljava/lang/String;
   L15
    ALOAD 0
    GETFIELD io/sentry/android/core/DefaultAndroidEventProcessor.deviceInfoUtil : Ljava/util/concurrent/Future;
    ASTORE 2
    ALOAD 2
    IFNULL L16
   L0
    ALOAD 2
    INVOKEINTERFACE java/util/concurrent/Future.get ()Ljava/lang/Object; (itf)
    CHECKCAST io/sentry/android/core/DeviceInfoUtil
    ASTORE 2
   L1
    GOTO L17
   L2
    ASTORE 2
    ALOAD 9
    INVOKEVIRTUAL io/sentry/SentryOptions.getLogger ()Lio/sentry/ILogger;
    GETSTATIC io/sentry/SentryLevel.ERROR : Lio/sentry/SentryLevel;
    LDC "Failed to retrieve device info"
    ALOAD 2
    INVOKEINTERFACE io/sentry/ILogger.log (Lio/sentry/SentryLevel;Ljava/lang/String;Ljava/lang/Throwable;)V (itf)
    ALOAD 7
    ASTORE 2
    GOTO L17
   L16
    ALOAD 9
    INVOKEVIRTUAL io/sentry/SentryOptions.getLogger ()Lio/sentry/ILogger;
    GETSTATIC io/sentry/SentryLevel.ERROR : Lio/sentry/SentryLevel;
    LDC "Failed to retrieve device info"
    INVOKEINTERFACE io/sentry/ILogger.log (Lio/sentry/SentryLevel;Ljava/lang/String;)V (itf)
    ALOAD 7
    ASTORE 2
   L17
    ALOAD 5
    ALOAD 8
    GETFIELD android/content/pm/PackageInfo.packageName : Ljava/lang/String;
    PUTFIELD io/sentry/protocol/App.appIdentifier : Ljava/lang/String;
    ALOAD 5
    ALOAD 8
    GETFIELD android/content/pm/PackageInfo.versionName : Ljava/lang/String;
    PUTFIELD io/sentry/protocol/App.appVersion : Ljava/lang/String;
    ALOAD 5
    ALOAD 8
    ALOAD 6
    INVOKESTATIC io/sentry/android/core/ContextUtils.getVersionCode (Landroid/content/pm/PackageInfo;Lio/sentry/android/core/BuildInfoProvider;)Ljava/lang/String;
    PUTFIELD io/sentry/protocol/App.appBuild : Ljava/lang/String;
    NEW java/util/HashMap
    DUP
    INVOKESPECIAL java/util/HashMap.<init> ()V
    ... 99 more lines
```
