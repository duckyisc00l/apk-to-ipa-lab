# MobiVM read check (Soot)

7637 classes, 38325 methods read in 52 s: 1 MobiVM can't read

- com.looker.droidify.installer.installers.LegacyInstaller java.lang.Object install(com.looker.droidify.installer.model.InstallItem,kotlin.coroutines.Continuation): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field providers : android.content.pm.ProviderInfo[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: int[] requestedPermissionsFlags>, <android.content.pm.PackageInfo: int REQUESTED_PERMISSION_REQUIRED>, <android.content.pm.PackageInfo: int REQUESTED_PERMISSION_GRANTED>, <android.content.pm.PackageInfo: int REQUESTED_PERMISSION_NEVER_FOR_LOCATION>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []


### com.looker.droidify.installer.installers.LegacyInstaller java.lang.Object install(com.looker.droidify.installer.model.InstallItem,kotlin.coroutines.Continuation)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field providers : android.content.pm.ProviderInfo[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: int[] requestedPermissionsFlags>, <android.content.pm.PackageInfo: int REQUESTED_PERMISSION_REQUIRED>, <android.content.pm.PackageInfo: int REQUESTED_PERMISSION_GRANTED>, <android.content.pm.PackageInfo: int REQUESTED_PERMISSION_NEVER_FOR_LOCATION>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.internal.AbstractInstanceFieldRef.getField(AbstractInstanceFieldRef.java:89)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:725)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
install(Lcom/looker/droidify/installer/model/InstallItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    TRYCATCHBLOCK L0 L1 L2 android/util/AndroidRuntimeException
    TRYCATCHBLOCK L0 L1 L3 java/lang/Exception
    TRYCATCHBLOCK L4 L5 L6 java/lang/Exception
    GETSTATIC com/looker/droidify/installer/model/InstallState.Failed : Lcom/looker/droidify/installer/model/InstallState;
    ASTORE 7
    GETSTATIC com/looker/droidify/installer/model/InstallState.Installed : Lcom/looker/droidify/installer/model/InstallState;
    ASTORE 9
    ALOAD 2
    INSTANCEOF com/looker/droidify/installer/installers/LegacyInstaller$install$1
    IFEQ L7
    ALOAD 2
    CHECKCAST com/looker/droidify/installer/installers/LegacyInstaller$install$1
    ASTORE 6
    ALOAD 6
    GETFIELD com/looker/droidify/installer/installers/LegacyInstaller$install$1.label : I
    ISTORE 3
    ILOAD 3
    LDC -2147483648
    IAND
    IFEQ L7
    ALOAD 6
    ILOAD 3
    LDC -2147483648
    IADD
    PUTFIELD com/looker/droidify/installer/installers/LegacyInstaller$install$1.label : I
    ALOAD 6
    ASTORE 2
    GOTO L8
   L7
    NEW com/looker/droidify/installer/installers/LegacyInstaller$install$1
    DUP
    ALOAD 0
    ALOAD 2
    CHECKCAST kotlin/coroutines/jvm/internal/ContinuationImpl
    INVOKESPECIAL com/looker/droidify/installer/installers/LegacyInstaller$install$1.<init> (Lcom/looker/droidify/installer/installers/LegacyInstaller;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    ASTORE 2
   L8
    ALOAD 2
    GETFIELD com/looker/droidify/installer/installers/LegacyInstaller$install$1.result : Ljava/lang/Object;
    ASTORE 6
    ALOAD 2
    GETFIELD com/looker/droidify/installer/installers/LegacyInstaller$install$1.label : I
    ISTORE 3
    ALOAD 0
    GETFIELD com/looker/droidify/installer/installers/LegacyInstaller.context : Landroid/content/Context;
    ASTORE 10
    GETSTATIC kotlin/coroutines/intrinsics/CoroutineSingletons.COROUTINE_SUSPENDED : Lkotlin/coroutines/intrinsics/CoroutineSingletons;
    ASTORE 8
    ILOAD 3
    IFEQ L9
    ILOAD 3
    ICONST_1
    IF_ICMPEQ L10
    ILOAD 3
    ICONST_2
    IF_ICMPNE L11
    ALOAD 6
    INVOKESTATIC kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
    ALOAD 6
    ARETURN
   L11
    LDC "call to 'resume' before 'invoke' with coroutine"
    INVOKESTATIC okhttp3/internal/_UtilJvmKt$$ExternalSyntheticLambda0.m$1 (Ljava/lang/String;)V
    ACONST_NULL
    ARETURN
   L10
    ALOAD 2
    GETFIELD com/looker/droidify/installer/installers/LegacyInstaller$install$1.I$0 : I
    ISTORE 3
    ALOAD 2
    GETFIELD com/looker/droidify/installer/installers/LegacyInstaller$install$1.L$1 : Landroid/net/Uri;
    ASTORE 1
    ALOAD 6
    INVOKESTATIC kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
    GOTO L12
   L9
    ALOAD 6
    INVOKESTATIC kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
    INVOKESTATIC com/looker/droidify/utility/common/SdkCheck.isNougat ()Z
    ISTORE 4
    INVOKESTATIC com/looker/droidify/utility/common/SdkCheck.isNougat ()Z
    IFEQ L13
    ALOAD 1
    GETFIELD com/looker/droidify/installer/model/InstallItem.installFileName : Ljava/lang/String;
    ASTORE 1
    ALOAD 1
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    POP
    ALOAD 10
    ALOAD 1
    INVOKESTATIC kotlin/uuid/UuidKt.getReleaseFile (Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;
    ASTORE 6
    ALOAD 10
    INVOKEVIRTUAL android/content/Context.getPackageManager ()Landroid/content/pm/PackageManager;
    ASTORE 1
    ALOAD 1
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    POP
    ALOAD 10
    INVOKEVIRTUAL android/content/Context.getPackageName ()Ljava/lang/String;
    ASTORE 11
    ALOAD 11
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    POP
    ALOAD 1
    ALOAD 11
    BIPUSH 8
    INVOKESTATIC androidx/core/os/BundleCompat$Api33Impl.getPackageInfoCompat (Landroid/content/pm/PackageManager;Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
    ASTORE 1
    ALOAD 1
    IFNULL L14
    ALOAD 1
    GETFIELD android/content/pm/PackageInfo.providers : [Landroid/content/pm/ProviderInfo;
    ASTORE 11
    ALOAD 11
    IFNULL L14
    ALOAD 11
    ARRAYLENGTH
    ISTORE 5
    ICONST_0
    ISTORE 3
   L15
    ILOAD 3
    ILOAD 5
    IF_ICMPGE L14
    ALOAD 11
    ILOAD 3
    AALOAD
    ASTORE 1
    ALOAD 1
    GETFIELD android/content/pm/ProviderInfo.name : Ljava/lang/String;
    LDC Lcom/looker/droidify/utility/common/cache/Cache$Provider;.class
    INVOKEVIRTUAL java/lang/Class.getName ()Ljava/lang/String;
    INVOKESTATIC kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
    IFEQ L16
    GOTO L17
   L16
    IINC 3 1
    GOTO L15
   L14
    ACONST_NULL
    ASTORE 1
   L17
    ALOAD 1
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    POP
    ALOAD 1
    GETFIELD android/content/pm/ProviderInfo.authority : Ljava/lang/String;
    ASTORE 1
    NEW android/net/Uri$Builder
    DUP
    INVOKESPECIAL android/net/Uri$Builder.<init> ()V
    LDC "content"
    INVOKEVIRTUAL android/net/Uri$Builder.scheme (Ljava/lang/String;)Landroid/net/Uri$Builder;
    ALOAD 1
    INVOKEVIRTUAL android/net/Uri$Builder.authority (Ljava/lang/String;)Landroid/net/Uri$Builder;
    ASTORE 1
    ALOAD 6
    INVOKEVIRTUAL java/io/File.getPath ()Ljava/lang/String;
    ASTORE 6
    ... 177 more lines
```
