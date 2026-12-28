# MobiVM read check (Soot)

19283 classes, 110875 methods read in 107 s: 1 MobiVM can't read

- com.google.android.gms.internal.ads.zzcbb com.google.android.gms.internal.ads.zzcba zza(android.os.Parcel): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.ApplicationInfo doesn't have field CREATOR : android.os.Parcelable$Creator; failed to resolve in superclasses and interfacesLooking in android.content.pm.ApplicationInfo which has fields [<android.content.pm.ApplicationInfo: int FLAG_DEBUGGABLE>, <android.content.pm.ApplicationInfo: int FLAG_SYSTEM>, <android.content.pm.ApplicationInfo: int FLAG_UPDATED_SYSTEM_APP>, <android.content.pm.ApplicationInfo: int FLAG_LARGE_HEAP>, <android.content.pm.ApplicationInfo: int FLAG_EXTERNAL_STORAGE>, <android.content.pm.ApplicationInfo: int FLAG_INSTALLED>, <android.content.pm.ApplicationInfo: int FLAG_HAS_CODE>, <android.content.pm.ApplicationInfo: int FLAG_ALLOW_BACKUP>, <android.content.pm.ApplicationInfo: java.lang.String dataDir>, <android.content.pm.ApplicationInfo: java.lang.String sourceDir>, <android.content.pm.ApplicationInfo: java.lang.String publicSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String nativeLibraryDir>, <android.content.pm.ApplicationInfo: java.lang.String processName>, <android.content.pm.ApplicationInfo: java.lang.String className>, <android.content.pm.ApplicationInfo: java.lang.String taskAffinity>, <android.content.pm.ApplicationInfo: java.lang.String permission>, <android.content.pm.ApplicationInfo: java.util.UUID storageUuid>, <android.content.pm.ApplicationInfo: java.lang.String deviceProtectedDataDir>, <android.content.pm.ApplicationInfo: java.lang.String credentialProtectedDataDir>, <android.content.pm.ApplicationInfo: java.lang.String[] splitSourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] splitPublicSourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] splitNames>, <android.content.pm.ApplicationInfo: java.lang.String[] resourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] overlayPaths>, <android.content.pm.ApplicationInfo: java.lang.String[] sharedLibraryFiles>, <android.content.pm.ApplicationInfo: java.lang.String nativeLibraryRootDir>, <android.content.pm.ApplicationInfo: java.lang.String primaryCpuAbi>, <android.content.pm.ApplicationInfo: java.lang.String seInfo>, <android.content.pm.ApplicationInfo: java.lang.String scanSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String scanPublicSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String appComponentFactory>, <android.content.pm.ApplicationInfo: java.lang.String zygotePreloadName>, <android.content.pm.ApplicationInfo: java.lang.String backupAgentName>, <android.content.pm.ApplicationInfo: java.lang.String manageSpaceActivityName>, <android.content.pm.ApplicationInfo: java.lang.String classLoaderName>, <android.content.pm.ApplicationInfo: int largestWidthLimitDp>, <android.content.pm.ApplicationInfo: int requiresSmallestWidthDp>, <android.content.pm.ApplicationInfo: int descriptionRes>, <android.content.pm.ApplicationInfo: int uiOptions>, <android.content.pm.ApplicationInfo: int compileSdkVersion>, <android.content.pm.ApplicationInfo: int networkSecurityConfigRes>, <android.content.pm.ApplicationInfo: java.lang.String compileSdkVersionCodename>, <android.content.pm.ApplicationInfo: int flags>, <android.content.pm.ApplicationInfo: int targetSdkVersion>, <android.content.pm.ApplicationInfo: int minSdkVersion>, <android.content.pm.ApplicationInfo: int uid>, <android.content.pm.ApplicationInfo: int theme>, <android.content.pm.ApplicationInfo: int category>, <android.content.pm.ApplicationInfo: int compatibleWidthLimitDp>, <android.content.pm.ApplicationInfo: boolean enabled>]
Looking in android.content.pm.PackageItemInfo which has fields [<android.content.pm.PackageItemInfo: java.lang.String name>, <android.content.pm.PackageItemInfo: java.lang.String packageName>, <android.content.pm.PackageItemInfo: java.lang.String nonLocalizedLabel_>, <android.content.pm.PackageItemInfo: int labelRes>, <android.content.pm.PackageItemInfo: int icon>, <android.content.pm.PackageItemInfo: int logo>, <android.content.pm.PackageItemInfo: int banner>, <android.content.pm.PackageItemInfo: android.os.Bundle metaData>, <android.content.pm.PackageItemInfo: java.lang.CharSequence nonLocalizedLabel>]
Looking in java.lang.Object which has fields []


### com.google.android.gms.internal.ads.zzcbb com.google.android.gms.internal.ads.zzcba zza(android.os.Parcel)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.ApplicationInfo doesn't have field CREATOR : android.os.Parcelable$Creator; failed to resolve in superclasses and interfacesLooking in android.content.pm.ApplicationInfo which has fields [<android.content.pm.ApplicationInfo: int FLAG_DEBUGGABLE>, <android.content.pm.ApplicationInfo: int FLAG_SYSTEM>, <android.content.pm.ApplicationInfo: int FLAG_UPDATED_SYSTEM_APP>, <android.content.pm.ApplicationInfo: int FLAG_LARGE_HEAP>, <android.content.pm.ApplicationInfo: int FLAG_EXTERNAL_STORAGE>, <android.content.pm.ApplicationInfo: int FLAG_INSTALLED>, <android.content.pm.ApplicationInfo: int FLAG_HAS_CODE>, <android.content.pm.ApplicationInfo: int FLAG_ALLOW_BACKUP>, <android.content.pm.ApplicationInfo: java.lang.String dataDir>, <android.content.pm.ApplicationInfo: java.lang.String sourceDir>, <android.content.pm.ApplicationInfo: java.lang.String publicSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String nativeLibraryDir>, <android.content.pm.ApplicationInfo: java.lang.String processName>, <android.content.pm.ApplicationInfo: java.lang.String className>, <android.content.pm.ApplicationInfo: java.lang.String taskAffinity>, <android.content.pm.ApplicationInfo: java.lang.String permission>, <android.content.pm.ApplicationInfo: java.util.UUID storageUuid>, <android.content.pm.ApplicationInfo: java.lang.String deviceProtectedDataDir>, <android.content.pm.ApplicationInfo: java.lang.String credentialProtectedDataDir>, <android.content.pm.ApplicationInfo: java.lang.String[] splitSourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] splitPublicSourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] splitNames>, <android.content.pm.ApplicationInfo: java.lang.String[] resourceDirs>, <android.content.pm.ApplicationInfo: java.lang.String[] overlayPaths>, <android.content.pm.ApplicationInfo: java.lang.String[] sharedLibraryFiles>, <android.content.pm.ApplicationInfo: java.lang.String nativeLibraryRootDir>, <android.content.pm.ApplicationInfo: java.lang.String primaryCpuAbi>, <android.content.pm.ApplicationInfo: java.lang.String seInfo>, <android.content.pm.ApplicationInfo: java.lang.String scanSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String scanPublicSourceDir>, <android.content.pm.ApplicationInfo: java.lang.String appComponentFactory>, <android.content.pm.ApplicationInfo: java.lang.String zygotePreloadName>, <android.content.pm.ApplicationInfo: java.lang.String backupAgentName>, <android.content.pm.ApplicationInfo: java.lang.String manageSpaceActivityName>, <android.content.pm.ApplicationInfo: java.lang.String classLoaderName>, <android.content.pm.ApplicationInfo: int largestWidthLimitDp>, <android.content.pm.ApplicationInfo: int requiresSmallestWidthDp>, <android.content.pm.ApplicationInfo: int descriptionRes>, <android.content.pm.ApplicationInfo: int uiOptions>, <android.content.pm.ApplicationInfo: int compileSdkVersion>, <android.content.pm.ApplicationInfo: int networkSecurityConfigRes>, <android.content.pm.ApplicationInfo: java.lang.String compileSdkVersionCodename>, <android.content.pm.ApplicationInfo: int flags>, <android.content.pm.ApplicationInfo: int targetSdkVersion>, <android.content.pm.ApplicationInfo: int minSdkVersion>, <android.content.pm.ApplicationInfo: int uid>, <android.content.pm.ApplicationInfo: int theme>, <android.content.pm.ApplicationInfo: int category>, <android.content.pm.ApplicationInfo: int compatibleWidthLimitDp>, <android.content.pm.ApplicationInfo: boolean enabled>]
Looking in android.content.pm.PackageItemInfo which has fields [<android.content.pm.PackageItemInfo: java.lang.String name>, <android.content.pm.PackageItemInfo: java.lang.String packageName>, <android.content.pm.PackageItemInfo: java.lang.String nonLocalizedLabel_>, <android.content.pm.PackageItemInfo: int labelRes>, <android.content.pm.PackageItemInfo: int icon>, <android.content.pm.PackageItemInfo: int logo>, <android.content.pm.PackageItemInfo: int banner>, <android.content.pm.PackageItemInfo: android.os.Bundle metaData>, <android.content.pm.PackageItemInfo: java.lang.CharSequence nonLocalizedLabel>]
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.StaticFieldRef.getField(StaticFieldRef.java:74)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:734)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
zza(Landroid/os/Parcel;)Lcom/google/android/gms/internal/ads/zzcba;
    ALOAD 0
    INVOKESTATIC com/google/android/gms/common/internal/safeparcel/SafeParcelReader.validateObjectHeader (Landroid/os/Parcel;)I
    ISTORE 20
    ACONST_NULL
    ASTORE 62
    ACONST_NULL
    ASTORE 61
    ALOAD 61
    ASTORE 26
    ALOAD 26
    ASTORE 27
    ALOAD 27
    ASTORE 28
    ALOAD 28
    ASTORE 29
    ALOAD 29
    ASTORE 30
    ALOAD 30
    ASTORE 31
    ALOAD 31
    ASTORE 32
    ALOAD 32
    ASTORE 33
    ALOAD 33
    ASTORE 34
    ALOAD 34
    ASTORE 35
    ALOAD 35
    ASTORE 36
    ALOAD 36
    ASTORE 37
    ALOAD 37
    ASTORE 38
    ALOAD 38
    ASTORE 39
    ALOAD 39
    ASTORE 40
    ALOAD 40
    ASTORE 41
    ALOAD 41
    ASTORE 42
    ALOAD 42
    ASTORE 43
    ALOAD 43
    ASTORE 44
    ALOAD 44
    ASTORE 45
    ALOAD 45
    ASTORE 46
    ALOAD 46
    ASTORE 47
    ALOAD 47
    ASTORE 48
    ALOAD 48
    ASTORE 49
    ALOAD 49
    ASTORE 50
    ALOAD 50
    ASTORE 51
    ALOAD 51
    ASTORE 52
    ALOAD 52
    ASTORE 53
    ALOAD 53
    ASTORE 54
    ALOAD 54
    ASTORE 55
    ALOAD 55
    ASTORE 56
    ALOAD 56
    ASTORE 57
    ALOAD 57
    ASTORE 58
    ALOAD 58
    ASTORE 59
    ALOAD 59
    ASTORE 60
    ICONST_0
    ISTORE 19
    ICONST_0
    ISTORE 18
    ILOAD 18
    ISTORE 3
    ILOAD 3
    ISTORE 4
    ILOAD 4
    ISTORE 5
    ILOAD 5
    ISTORE 6
    ILOAD 6
    ISTORE 7
    ILOAD 7
    ISTORE 8
    ILOAD 8
    ISTORE 9
    ILOAD 9
    ISTORE 10
    ILOAD 10
    ISTORE 11
    ILOAD 11
    ISTORE 12
    ILOAD 12
    ISTORE 13
    ILOAD 13
    ISTORE 14
    ILOAD 14
    ISTORE 15
    ILOAD 15
    ISTORE 16
    ILOAD 16
    ISTORE 17
    FCONST_0
    FSTORE 2
    FCONST_0
    FSTORE 1
    LCONST_0
    LSTORE 24
    LCONST_0
    LSTORE 22
   L0
    ALOAD 0
    INVOKEVIRTUAL android/os/Parcel.dataPosition ()I
    ILOAD 20
    IF_ICMPGE L1
    ALOAD 0
    INVOKESTATIC com/google/android/gms/common/internal/safeparcel/SafeParcelReader.readHeader (Landroid/os/Parcel;)I
    ISTORE 21
    ILOAD 21
    INVOKESTATIC com/google/android/gms/common/internal/safeparcel/SafeParcelReader.getFieldId (I)I
    TABLESWITCH
      1: L2
      2: L3
      3: L4
      4: L5
      5: L6
      6: L7
      7: L8
      8: L9
      9: L10
      10: L11
      11: L12
      12: L13
      13: L14
      14: L15
      15: L16
      16: L17
      17: L18
      18: L19
      19: L20
      20: L21
      21: L22
      22: L18
      23: L18
      24: L18
      25: L23
      26: L24
      27: L25
      28: L26
      29: L27
      30: L28
    ... 473 more lines
```
