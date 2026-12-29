# MobiVM read check (Soot)

20723 classes, 106208 methods read in 181 s: 1 MobiVM can't read

- io.sentry.android.core.i0 void c(io.sentry.e4,io.sentry.i0): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []


### io.sentry.android.core.i0 void c(io.sentry.e4,io.sentry.i0)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.internal.AbstractInstanceFieldRef.getField(AbstractInstanceFieldRef.java:89)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:725)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
c(Lio/sentry/e4;Lio/sentry/i0;)V
    TRYCATCHBLOCK L0 L1 L2 null
    TRYCATCHBLOCK L3 L4 L5 null
    TRYCATCHBLOCK L6 L7 L5 null
    TRYCATCHBLOCK L8 L9 L5 null
    ALOAD 1
    GETFIELD io/sentry/e4.B : Lio/sentry/protocol/c;
    ASTORE 8
    ALOAD 8
    INVOKEVIRTUAL io/sentry/protocol/c.d ()Lio/sentry/protocol/a;
    ASTORE 6
    ALOAD 6
    ASTORE 5
    ALOAD 6
    IFNONNULL L10
    NEW io/sentry/protocol/a
    DUP
    ACONST_NULL
    INVOKESPECIAL io/sentry/protocol/a.<init> (Llab/r8/java_slang_sObject;)V
    ASTORE 5
   L10
    GETSTATIC io/sentry/android/core/g0.d : Ldo2;
    ASTORE 6
    ALOAD 0
    GETFIELD io/sentry/android/core/i0.A : Landroid/content/Context;
    ASTORE 10
    ALOAD 5
    ALOAD 6
    ALOAD 10
    INVOKEVIRTUAL do2.b (Landroid/content/Context;)Ljava/lang/Object;
    CHECKCAST java/lang/String
    PUTFIELD io/sentry/protocol/a.E : Ljava/lang/String;
    INVOKESTATIC io/sentry/android/core/performance/e.b ()Lio/sentry/android/core/performance/e;
    ASTORE 6
    ALOAD 0
    GETFIELD io/sentry/android/core/i0.C : Lio/sentry/android/core/SentryAndroidOptions;
    ASTORE 9
    ALOAD 6
    ALOAD 9
    INVOKEVIRTUAL io/sentry/android/core/performance/e.a (Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/performance/f;
    ASTORE 6
    ALOAD 6
    INVOKEVIRTUAL io/sentry/android/core/performance/f.b ()Z
    ISTORE 4
    ACONST_NULL
    ASTORE 7
    ILOAD 4
    IFEQ L11
    ALOAD 6
    INVOKEVIRTUAL io/sentry/android/core/performance/f.b ()Z
    IFEQ L12
    NEW io/sentry/d5
    DUP
    ALOAD 6
    GETFIELD io/sentry/android/core/performance/f.B : J
    LDC 1000000
    LMUL
    INVOKESPECIAL io/sentry/d5.<init> (J)V
    ASTORE 6
    GOTO L13
   L12
    ACONST_NULL
    ASTORE 6
   L13
    ALOAD 6
    IFNONNULL L14
    ACONST_NULL
    ASTORE 6
    GOTO L15
   L14
    ALOAD 6
    GETFIELD io/sentry/d5.A : J
    L2D
    LDC 1000000.0
    DDIV
    INVOKESTATIC java/lang/Double.valueOf (D)Ljava/lang/Double;
    INVOKEVIRTUAL java/lang/Double.longValue ()J
    INVOKESTATIC io/sentry/config/a.q (J)Ljava/util/Date;
    ASTORE 6
   L15
    ALOAD 5
    ALOAD 6
    PUTFIELD io/sentry/protocol/a.B : Ljava/util/Date;
   L11
    ALOAD 2
    INVOKESTATIC io/sentry/config/a.y (Lio/sentry/i0;)Z
    IFNE L16
    ALOAD 5
    GETFIELD io/sentry/protocol/a.K : Ljava/lang/Boolean;
    IFNONNULL L16
    GETSTATIC io/sentry/android/core/e0.c : Lio/sentry/android/core/e0;
    GETFIELD io/sentry/android/core/e0.b : Ljava/lang/Boolean;
    ASTORE 2
    ALOAD 2
    IFNULL L16
    ALOAD 5
    ALOAD 2
    INVOKEVIRTUAL java/lang/Boolean.booleanValue ()Z
    ICONST_1
    IXOR
    INVOKESTATIC java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
    PUTFIELD io/sentry/protocol/a.K : Ljava/lang/Boolean;
   L16
    ALOAD 9
    INVOKEVIRTUAL io/sentry/s5.getLogger ()Lio/sentry/u0;
    ASTORE 6
    ALOAD 0
    GETFIELD io/sentry/android/core/i0.B : Lio/sentry/android/core/f0;
    ASTORE 2
    ALOAD 10
    ALOAD 6
    ALOAD 2
    INVOKESTATIC io/sentry/android/core/g0.c (Landroid/content/Context;Lio/sentry/u0;Lio/sentry/android/core/f0;)Landroid/content/pm/PackageInfo;
    ASTORE 6
    ALOAD 6
    IFNULL L9
    ALOAD 6
    ALOAD 2
    INVOKESTATIC io/sentry/android/core/g0.e (Landroid/content/pm/PackageInfo;Lio/sentry/android/core/f0;)Ljava/lang/String;
    ASTORE 10
    ALOAD 1
    GETFIELD io/sentry/e4.L : Ljava/lang/String;
    IFNONNULL L0
    ALOAD 1
    ALOAD 10
    PUTFIELD io/sentry/e4.L : Ljava/lang/String;
   L0
    ALOAD 0
    GETFIELD io/sentry/android/core/i0.D : Ljava/util/concurrent/Future;
    INVOKEINTERFACE java/util/concurrent/Future.get ()Ljava/lang/Object; (itf)
    CHECKCAST io/sentry/android/core/k0
    ASTORE 1
   L1
    GOTO L17
   L2
    ASTORE 1
    ALOAD 9
    INVOKEVIRTUAL io/sentry/s5.getLogger ()Lio/sentry/u0;
    GETSTATIC io/sentry/y4.ERROR : Lio/sentry/y4;
    LDC "Failed to retrieve device info"
    ALOAD 1
    INVOKEINTERFACE io/sentry/u0.f (Lio/sentry/y4;Ljava/lang/String;Ljava/lang/Throwable;)V (itf)
    ALOAD 7
    ASTORE 1
   L17
    ALOAD 5
    ALOAD 6
    GETFIELD android/content/pm/PackageInfo.packageName : Ljava/lang/String;
    PUTFIELD io/sentry/protocol/a.A : Ljava/lang/String;
    ALOAD 5
    ALOAD 6
    GETFIELD android/content/pm/PackageInfo.versionName : Ljava/lang/String;
    PUTFIELD io/sentry/protocol/a.F : Ljava/lang/String;
    ALOAD 5
    ALOAD 6
    ALOAD 2
    INVOKESTATIC io/sentry/android/core/g0.e (Landroid/content/pm/PackageInfo;Lio/sentry/android/core/f0;)Ljava/lang/String;
    PUTFIELD io/sentry/protocol/a.G : Ljava/lang/String;
    NEW java/util/HashMap
    DUP
    INVOKESPECIAL java/util/HashMap.<init> ()V
    ... 98 more lines
```
