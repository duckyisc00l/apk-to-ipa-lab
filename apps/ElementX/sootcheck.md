# MobiVM read check (Soot)

27157 classes, 126194 methods read in 110 s: 2 MobiVM can't read

- io.sentry.android.core.DefaultAndroidEventProcessor void processNonCachedEvent(io.sentry.SentryBaseEvent,io.sentry.Hint): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []

- kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2 java.lang.Object invokeSuspend(java.lang.Object): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.app.ActivityManager$RunningServiceInfo doesn't have field foreground : boolean; failed to resolve in superclasses and interfacesLooking in android.app.ActivityManager$RunningServiceInfo which has fields []
Looking in java.lang.Object which has fields []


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

### kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2 java.lang.Object invokeSuspend(java.lang.Object)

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
    TRYCATCHBLOCK L13 L4 L4 null
    TRYCATCHBLOCK L14 L15 L16 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L14 L15 L17 java/lang/Exception
    TRYCATCHBLOCK L18 L19 L16 java/util/concurrent/CancellationException
    TRYCATCHBLOCK L18 L19 L17 java/lang/Exception
    ALOAD 0
    GETFIELD kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2.$r8$classId : B
    ISTORE 2
    ICONST_0
    ISTORE 4
    GETSTATIC kotlin/Unit.INSTANCE : Lkotlin/Unit;
    ASTORE 6
    ALOAD 0
    GETFIELD kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2.$downstream : Ljava/lang/Object;
    ASTORE 10
    GETSTATIC kotlin/coroutines/intrinsics/CoroutineSingletons.COROUTINE_SUSPENDED : Lkotlin/coroutines/intrinsics/CoroutineSingletons;
    ASTORE 7
    ICONST_1
    ISTORE 3
    ACONST_NULL
    ASTORE 9
    ILOAD 2
    TABLESWITCH
      0: L20
      1: L21
      2: L22
      3: L23
      4: L24
      5: L25
      6: L26
      7: L27
      8: L28
      9: L29
      10: L30
      11: L31
      12: L32
      13: L33
      14: L34
      15: L35
      16: L36
      17: L37
      18: L38
      19: L39
      20: L40
      21: L41
      22: L42
      23: L43
      24: L44
      25: L45
      26: L46
      27: L47
      28: L48
      default: L49
   L49
    ALOAD 0
    GETFIELD kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2.$lastValue : Ljava/lang/Object;
    ASTORE 8
    ALOAD 0
    GETFIELD kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2.label : Z
    ISTORE 5
    ILOAD 5
    IFEQ L50
    ILOAD 5
    ICONST_1
    IF_ICMPNE L51
    ALOAD 1
    INVOKESTATIC kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
    ALOAD 6
    ARETURN
   L51
    LDC "call to 'resume' before 'invoke' with coroutine"
    INVOKESTATIC okhttp3/internal/_UtilJvmKt$$ExternalSyntheticLambda0.m$3 (Ljava/lang/String;)V
    ACONST_NULL
    ASTORE 6
    ALOAD 6
    ARETURN
   L50
    ALOAD 1
    INVOKESTATIC kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
    ALOAD 10
    CHECKCAST kotlinx/coroutines/flow/FlowCollector
    ASTORE 1
    ALOAD 0
    ACONST_NULL
    PUTFIELD kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2.$lastValue : Ljava/lang/Object;
    ALOAD 0
    ICONST_1
    PUTFIELD kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2.label : Z
    ALOAD 1
    ALOAD 8
    ALOAD 0
    INVOKEINTERFACE kotlinx/coroutines/flow/FlowCollector.emit (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; (itf)
    ALOAD 7
    IF_ACMPNE L52
    ALOAD 7
    ASTORE 6
    ALOAD 6
    ARETURN
   L52
    ALOAD 6
    ARETURN
   L48
    ALOAD 0
    GETFIELD kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2.label : Z
    ISTORE 5
    ILOAD 5
    IFEQ L53
    ILOAD 5
    ICONST_1
    IF_ICMPNE L54
    ALOAD 1
    INVOKESTATIC kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
    ALOAD 6
    ARETURN
   L54
    LDC "call to 'resume' before 'invoke' with coroutine"
    INVOKESTATIC okhttp3/internal/_UtilJvmKt$$ExternalSyntheticLambda0.m$3 (Ljava/lang/String;)V
    ACONST_NULL
    ASTORE 6
    ALOAD 6
    ARETURN
   L53
    ALOAD 1
    INVOKESTATIC kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
    ALOAD 0
    GETFIELD kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2.$lastValue : Ljava/lang/Object;
    CHECKCAST kotlinx/coroutines/flow/Flow
    ASTORE 1
    ALOAD 10
    CHECKCAST kotlinx/coroutines/flow/internal/SendingCollector
    ASTORE 8
    ALOAD 0
    ICONST_1
    PUTFIELD kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2.label : Z
    ALOAD 1
    ALOAD 8
    ALOAD 0
    INVOKEINTERFACE kotlinx/coroutines/flow/Flow.collect (Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; (itf)
    ALOAD 7
    IF_ACMPNE L55
    ALOAD 7
    ASTORE 6
    ALOAD 6
    ARETURN
   L55
    ALOAD 6
    ARETURN
   L47
    ALOAD 0
    GETFIELD kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2.$lastValue : Ljava/lang/Object;
    ... 2040 more lines
```
