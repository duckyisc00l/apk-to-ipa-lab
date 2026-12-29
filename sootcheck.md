# MobiVM read check (Soot)

4854 classes, 21181 methods read in 48 s: 1 MobiVM can't read

- com.google.android.gms.internal.ads.wj java.lang.Object createFromParcel(android.os.Parcel): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.ApplicationInfo doesn't have field CREATOR : android.os.Parcelable$Creator; failed to resolve in superclasses and interfacesLooking in android.content.pm.ApplicationInfo which has fields [<android.content.pm.ApplicationInfo: int FLAG_DEBUGGABLE>, <android.content.pm.ApplicationInfo: int FLAG_SYSTEM>, <android.content.pm.ApplicationInfo: int FLAG_UPDATED_SYSTEM_APP>, <android.content.pm.ApplicationInfo: int FLAG_LARGE_HEAP>, <android.content.pm.ApplicationInfo: int FLAG_EXTERNAL_STORAGE>, <android.content.pm.ApplicationInfo: int FLAG_INSTALLED>, <android.content.pm.ApplicationInfo: int FLAG_HAS_CODE>, <android.content.pm.ApplicationInfo: int FLAG_ALLOW_BACKUP>, <android.content.pm.ApplicationInfo: java.lang.String dataDir>, <android.content.pm.ApplicationInfo: java.lang.String sourceDir>, <android.content.pm.ApplicationInfo: java.lang.String publicSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String nativeLibraryDir>, <android.content.pm.ApplicationInfo: java.lang.String processName>, <android.content.pm.ApplicationInfo: java.lang.String className>, <android.content.pm.ApplicationInfo: java.lang.String taskAffinity>, <android.content.pm.ApplicationInfo: java.lang.String permission>, <android.content.pm.ApplicationInfo: java.util.UUID storageUuid>, <android.content.pm.ApplicationInfo: java.lang.String deviceProtectedDataDir>, <android.content.pm.ApplicationInfo: java.lang.String credentialProtectedDataDir>, <android.content.pm.ApplicationInfo: java.lang.String[] splitSourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] splitPublicSourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] splitNames>, <android.content.pm.ApplicationInfo: java.lang.String[] resourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] overlayPaths>, <android.content.pm.ApplicationInfo: java.lang.String[] sharedLibraryFiles>, <android.content.pm.ApplicationInfo: java.lang.String nativeLibraryRootDir>, <android.content.pm.ApplicationInfo: java.lang.String primaryCpuAbi>, <android.content.pm.ApplicationInfo: java.lang.String seInfo>, <android.content.pm.ApplicationInfo: java.lang.String scanSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String scanPublicSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String appComponentFactory>, <android.content.pm.ApplicationInfo: java.lang.String zygotePreloadName>, <android.content.pm.ApplicationInfo: java.lang.String backupAgentName>, <android.content.pm.ApplicationInfo: java.lang.String manageSpaceActivityName>, <android.content.pm.ApplicationInfo: java.lang.String classLoaderName>, <android.content.pm.ApplicationInfo: int largestWidthLimitDp>, <android.content.pm.ApplicationInfo: int requiresSmallestWidthDp>, <android.content.pm.ApplicationInfo: int descriptionRes>, <android.content.pm.ApplicationInfo: int uiOptions>, <android.content.pm.ApplicationInfo: int compileSdkVersion>, <android.content.pm.ApplicationInfo: int networkSecurityConfigRes>, <android.content.pm.ApplicationInfo: java.lang.String compileSdkVersionCodename>, <android.content.pm.ApplicationInfo: int flags>, <android.content.pm.ApplicationInfo: int targetSdkVersion>, <android.content.pm.ApplicationInfo: int minSdkVersion>, <android.content.pm.ApplicationInfo: int uid>, <android.content.pm.ApplicationInfo: int theme>, <android.content.pm.ApplicationInfo: int category>, <android.content.pm.ApplicationInfo: int compatibleWidthLimitDp>, <android.content.pm.ApplicationInfo: boolean enabled>]
Looking in android.content.pm.PackageItemInfo which has fields [<android.content.pm.PackageItemInfo: java.lang.String name>, <android.content.pm.PackageItemInfo: java.lang.String packageName>, <android.content.pm.PackageItemInfo: java.lang.String nonLocalizedLabel_>, <android.content.pm.PackageItemInfo: int labelRes>, <android.content.pm.PackageItemInfo: int icon>, <android.content.pm.PackageItemInfo: int logo>, <android.content.pm.PackageItemInfo: int banner>, <android.content.pm.PackageItemInfo: android.os.Bundle metaData>, <android.content.pm.PackageItemInfo: java.lang.CharSequence nonLocalizedLabel>]
Looking in java.lang.Object which has fields []


### com.google.android.gms.internal.ads.wj java.lang.Object createFromParcel(android.os.Parcel)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.ApplicationInfo doesn't have field CREATOR : android.os.Parcelable$Creator; failed to resolve in superclasses and interfacesLooking in android.content.pm.ApplicationInfo which has fields [<android.content.pm.ApplicationInfo: int FLAG_DEBUGGABLE>, <android.content.pm.ApplicationInfo: int FLAG_SYSTEM>, <android.content.pm.ApplicationInfo: int FLAG_UPDATED_SYSTEM_APP>, <android.content.pm.ApplicationInfo: int FLAG_LARGE_HEAP>, <android.content.pm.ApplicationInfo: int FLAG_EXTERNAL_STORAGE>, <android.content.pm.ApplicationInfo: int FLAG_INSTALLED>, <android.content.pm.ApplicationInfo: int FLAG_HAS_CODE>, <android.content.pm.ApplicationInfo: int FLAG_ALLOW_BACKUP>, <android.content.pm.ApplicationInfo: java.lang.String dataDir>, <android.content.pm.ApplicationInfo: java.lang.String sourceDir>, <android.content.pm.ApplicationInfo: java.lang.String publicSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String nativeLibraryDir>, <android.content.pm.ApplicationInfo: java.lang.String processName>, <android.content.pm.ApplicationInfo: java.lang.String className>, <android.content.pm.ApplicationInfo: java.lang.String taskAffinity>, <android.content.pm.ApplicationInfo: java.lang.String permission>, <android.content.pm.ApplicationInfo: java.util.UUID storageUuid>, <android.content.pm.ApplicationInfo: java.lang.String deviceProtectedDataDir>, <android.content.pm.ApplicationInfo: java.lang.String credentialProtectedDataDir>, <android.content.pm.ApplicationInfo: java.lang.String[] splitSourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] splitPublicSourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] splitNames>, <android.content.pm.ApplicationInfo: java.lang.String[] resourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] overlayPaths>, <android.content.pm.ApplicationInfo: java.lang.String[] sharedLibraryFiles>, <android.content.pm.ApplicationInfo: java.lang.String nativeLibraryRootDir>, <android.content.pm.ApplicationInfo: java.lang.String primaryCpuAbi>, <android.content.pm.ApplicationInfo: java.lang.String seInfo>, <android.content.pm.ApplicationInfo: java.lang.String scanSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String scanPublicSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String appComponentFactory>, <android.content.pm.ApplicationInfo: java.lang.String zygotePreloadName>, <android.content.pm.ApplicationInfo: java.lang.String backupAgentName>, <android.content.pm.ApplicationInfo: java.lang.String manageSpaceActivityName>, <android.content.pm.ApplicationInfo: java.lang.String classLoaderName>, <android.content.pm.ApplicationInfo: int largestWidthLimitDp>, <android.content.pm.ApplicationInfo: int requiresSmallestWidthDp>, <android.content.pm.ApplicationInfo: int descriptionRes>, <android.content.pm.ApplicationInfo: int uiOptions>, <android.content.pm.ApplicationInfo: int compileSdkVersion>, <android.content.pm.ApplicationInfo: int networkSecurityConfigRes>, <android.content.pm.ApplicationInfo: java.lang.String compileSdkVersionCodename>, <android.content.pm.ApplicationInfo: int flags>, <android.content.pm.ApplicationInfo: int targetSdkVersion>, <android.content.pm.ApplicationInfo: int minSdkVersion>, <android.content.pm.ApplicationInfo: int uid>, <android.content.pm.ApplicationInfo: int theme>, <android.content.pm.ApplicationInfo: int category>, <android.content.pm.ApplicationInfo: int compatibleWidthLimitDp>, <android.content.pm.ApplicationInfo: boolean enabled>]
Looking in android.content.pm.PackageItemInfo which has fields [<android.content.pm.PackageItemInfo: java.lang.String name>, <android.content.pm.PackageItemInfo: java.lang.String packageName>, <android.content.pm.PackageItemInfo: java.lang.String nonLocalizedLabel_>, <android.content.pm.PackageItemInfo: int labelRes>, <android.content.pm.PackageItemInfo: int icon>, <android.content.pm.PackageItemInfo: int logo>, <android.content.pm.PackageItemInfo: int banner>, <android.content.pm.PackageItemInfo: android.os.Bundle metaData>, <android.content.pm.PackageItemInfo: java.lang.CharSequence nonLocalizedLabel>]
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.StaticFieldRef.getField(StaticFieldRef.java:74)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:734)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    ALOAD 0
    GETFIELD com/google/android/gms/internal/ads/wj.a : I
    TABLESWITCH
      0: L0
      1: L1
      2: L2
      3: L3
      4: L4
      5: L5
      6: L6
      7: L7
      8: L8
      9: L9
      10: L10
      11: L11
      12: L12
      13: L13
      14: L14
      15: L15
      16: L16
      17: L17
      18: L18
      19: L19
      20: L20
      21: L21
      22: L22
      23: L23
      24: L24
      default: L25
   L25
    NEW com/google/android/gms/internal/ads/ls1
    DUP
    ALOAD 1
    INVOKESPECIAL com/google/android/gms/internal/ads/ls1.<init> (Landroid/os/Parcel;)V
    ARETURN
   L24
    NEW com/google/android/gms/internal/ads/ns1
    DUP
    ALOAD 1
    INVOKESPECIAL com/google/android/gms/internal/ads/ns1.<init> (Landroid/os/Parcel;)V
    ARETURN
   L23
    ALOAD 1
    INVOKESTATIC d3/c.s (Landroid/os/Parcel;)I
    ISTORE 6
    ICONST_0
    ISTORE 5
    ACONST_NULL
    ASTORE 30
    ICONST_0
    ISTORE 4
   L26
    ALOAD 1
    INVOKEVIRTUAL android/os/Parcel.dataPosition ()I
    ILOAD 6
    IF_ICMPGE L27
    ALOAD 1
    INVOKEVIRTUAL android/os/Parcel.readInt ()I
    ISTORE 8
    ILOAD 8
    I2C
    ISTORE 7
    ILOAD 7
    ICONST_1
    IF_ICMPEQ L28
    ILOAD 7
    ICONST_2
    IF_ICMPEQ L29
    ILOAD 7
    ICONST_3
    IF_ICMPEQ L30
    ALOAD 1
    ILOAD 8
    INVOKESTATIC d3/c.q (Landroid/os/Parcel;I)V
    GOTO L26
   L30
    ALOAD 1
    ILOAD 8
    INVOKESTATIC d3/c.n (Landroid/os/Parcel;I)I
    ISTORE 4
    GOTO L26
   L29
    ALOAD 1
    ILOAD 8
    INVOKESTATIC d3/c.d (Landroid/os/Parcel;I)[B
    ASTORE 30
    GOTO L26
   L28
    ALOAD 1
    ILOAD 8
    INVOKESTATIC d3/c.n (Landroid/os/Parcel;I)I
    ISTORE 5
    GOTO L26
   L27
    ALOAD 1
    ILOAD 6
    INVOKESTATIC d3/c.j (Landroid/os/Parcel;I)V
    NEW com/google/android/gms/internal/ads/gu0
    DUP
    ALOAD 30
    ILOAD 5
    ILOAD 4
    INVOKESPECIAL com/google/android/gms/internal/ads/gu0.<init> ([BII)V
    ARETURN
   L22
    ALOAD 1
    INVOKESTATIC d3/c.s (Landroid/os/Parcel;)I
    ISTORE 7
    ACONST_NULL
    ASTORE 31
    ACONST_NULL
    ASTORE 30
    ICONST_0
    ISTORE 6
    ICONST_0
    ISTORE 5
    ILOAD 5
    ISTORE 4
   L31
    ALOAD 1
    INVOKEVIRTUAL android/os/Parcel.dataPosition ()I
    ILOAD 7
    IF_ICMPGE L32
    ALOAD 1
    INVOKEVIRTUAL android/os/Parcel.readInt ()I
    ISTORE 9
    ILOAD 9
    I2C
    ISTORE 8
    ILOAD 8
    ICONST_1
    IF_ICMPEQ L33
    ILOAD 8
    ICONST_2
    IF_ICMPEQ L34
    ILOAD 8
    ICONST_3
    IF_ICMPEQ L35
    ILOAD 8
    ICONST_4
    IF_ICMPEQ L36
    ILOAD 8
    ICONST_5
    IF_ICMPEQ L37
    ALOAD 1
    ILOAD 9
    INVOKESTATIC d3/c.q (Landroid/os/Parcel;I)V
    GOTO L31
   L37
    ALOAD 1
    ILOAD 9
    INVOKESTATIC d3/c.n (Landroid/os/Parcel;I)I
    ISTORE 4
    GOTO L31
   L36
    ALOAD 1
    ILOAD 9
    INVOKESTATIC d3/c.f (Landroid/os/Parcel;I)Ljava/lang/String;
    ASTORE 30
    GOTO L31
    ... 2317 more lines
```
