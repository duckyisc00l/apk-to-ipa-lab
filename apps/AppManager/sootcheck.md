# MobiVM read check (Soot)

31358 classes, 219971 methods read in 233 s: 1 MobiVM can't read

- io.github.muntashirakon.AppManager.details.info.AppInfoViewModel void loadTagCloudInternal(android.content.pm.PackageInfo,boolean): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.app.ActivityManager$RunningServiceInfo doesn't have field process : java.lang.String; failed to resolve in superclasses and interfacesLooking in android.app.ActivityManager$RunningServiceInfo which has fields []
Looking in java.lang.Object which has fields []


## Slow to read (over 10 s each; as slow in the iPhone build)

- com.reandroid.arsc.value.LocaleDataTables void <clinit>(): 25 s

### io.github.muntashirakon.AppManager.details.info.AppInfoViewModel void loadTagCloudInternal(android.content.pm.PackageInfo,boolean)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.app.ActivityManager$RunningServiceInfo doesn't have field process : java.lang.String; failed to resolve in superclasses and interfacesLooking in android.app.ActivityManager$RunningServiceInfo which has fields []
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.internal.AbstractInstanceFieldRef.getField(AbstractInstanceFieldRef.java:89)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:725)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
loadTagCloudInternal(Landroid/content/pm/PackageInfo;Z)V
    TRYCATCHBLOCK L0 L1 L2 null
    TRYCATCHBLOCK L1 L3 L2 null
    TRYCATCHBLOCK L4 L5 L2 null
    TRYCATCHBLOCK L5 L6 L2 null
    TRYCATCHBLOCK L7 L8 L2 null
    TRYCATCHBLOCK L9 L10 L2 null
    TRYCATCHBLOCK L11 L12 L2 null
    TRYCATCHBLOCK L13 L14 L2 null
    TRYCATCHBLOCK L15 L16 L2 null
    TRYCATCHBLOCK L17 L18 L2 null
    TRYCATCHBLOCK L19 L20 L2 null
    TRYCATCHBLOCK L20 L21 L2 null
    TRYCATCHBLOCK L22 L23 L2 null
    TRYCATCHBLOCK L24 L25 L2 null
    TRYCATCHBLOCK L26 L27 L2 null
    TRYCATCHBLOCK L28 L29 L2 null
    TRYCATCHBLOCK L30 L31 L2 null
    TRYCATCHBLOCK L31 L32 L2 null
    TRYCATCHBLOCK L32 L33 L2 null
    TRYCATCHBLOCK L34 L35 L2 null
    TRYCATCHBLOCK L36 L37 L2 null
    TRYCATCHBLOCK L38 L39 L2 null
    TRYCATCHBLOCK L40 L41 L2 null
    TRYCATCHBLOCK L42 L43 L2 null
    TRYCATCHBLOCK L44 L45 L2 null
    TRYCATCHBLOCK L46 L47 L2 null
    TRYCATCHBLOCK L48 L49 L2 null
    TRYCATCHBLOCK L49 L50 L2 null
    TRYCATCHBLOCK L50 L51 L2 null
    TRYCATCHBLOCK L52 L53 L2 null
    TRYCATCHBLOCK L54 L55 L2 null
    TRYCATCHBLOCK L55 L56 L57 null
    TRYCATCHBLOCK L56 L58 L59 null
    TRYCATCHBLOCK L60 L61 L59 null
    TRYCATCHBLOCK L61 L62 L57 null
    TRYCATCHBLOCK L63 L64 L65 null
    TRYCATCHBLOCK L66 L67 L57 null
    TRYCATCHBLOCK L67 L57 L57 null
    TRYCATCHBLOCK L68 L69 L2 null
    TRYCATCHBLOCK L69 L70 L2 null
    TRYCATCHBLOCK L71 L72 L2 null
    TRYCATCHBLOCK L73 L74 L2 null
    TRYCATCHBLOCK L75 L76 L2 null
    TRYCATCHBLOCK L77 L78 L2 null
    TRYCATCHBLOCK L79 L80 L2 null
    TRYCATCHBLOCK L81 L82 L2 null
    TRYCATCHBLOCK L83 L84 L2 null
    TRYCATCHBLOCK L85 L86 L87 java/io/IOException
    TRYCATCHBLOCK L85 L86 L2 null
    TRYCATCHBLOCK L88 L89 L2 null
    TRYCATCHBLOCK L90 L91 L2 null
    TRYCATCHBLOCK L92 L93 L2 null
    TRYCATCHBLOCK L93 L94 L2 null
    TRYCATCHBLOCK L95 L96 L2 null
    TRYCATCHBLOCK L96 L97 L2 null
    TRYCATCHBLOCK L98 L99 L2 null
    TRYCATCHBLOCK L99 L100 L101 null
    TRYCATCHBLOCK L100 L102 L101 null
    TRYCATCHBLOCK L103 L104 L2 null
    TRYCATCHBLOCK L104 L105 L2 null
    TRYCATCHBLOCK L105 L106 L2 null
    TRYCATCHBLOCK L107 L108 L2 null
    ALOAD 0
    GETFIELD io/github/muntashirakon/AppManager/details/info/AppInfoViewModel.mMainModel : Lio/github/muntashirakon/AppManager/details/AppDetailsViewModel;
    IFNONNULL L109
    GOTO L110
   L109
    ALOAD 1
    GETFIELD android/content/pm/PackageInfo.packageName : Ljava/lang/String;
    ASTORE 11
    ALOAD 0
    GETFIELD io/github/muntashirakon/AppManager/details/info/AppInfoViewModel.mMainModel : Lio/github/muntashirakon/AppManager/details/AppDetailsViewModel;
    INVOKEVIRTUAL io/github/muntashirakon/AppManager/details/AppDetailsViewModel.getUserId ()I
    ISTORE 5
    ALOAD 1
    GETFIELD android/content/pm/PackageInfo.applicationInfo : Landroid/content/pm/ApplicationInfo;
    ASTORE 10
    NEW io/github/muntashirakon/AppManager/details/info/AppInfoViewModel$TagCloud
    DUP
    INVOKESPECIAL io/github/muntashirakon/AppManager/details/info/AppInfoViewModel$TagCloud.<init> ()V
    ASTORE 9
   L0
    ALOAD 1
    INVOKESTATIC io/github/muntashirakon/AppManager/rules/compontents/ComponentUtils.getTrackerComponentsForPackage (Landroid/content/pm/PackageInfo;)Ljava/util/Map;
    ASTORE 12
    NEW java/util/ArrayList
    ASTORE 7
    ALOAD 7
    ALOAD 12
    INVOKEINTERFACE java/util/Map.size ()I (itf)
    INVOKESPECIAL java/util/ArrayList.<init> (I)V
    ALOAD 9
    ALOAD 7
    PUTFIELD io/github/muntashirakon/AppManager/details/info/AppInfoViewModel$TagCloud.trackerComponents : Ljava/util/List;
    ALOAD 12
    INVOKEINTERFACE java/util/Map.keySet ()Ljava/util/Set; (itf)
    INVOKEINTERFACE java/util/Set.iterator ()Ljava/util/Iterator; (itf)
    ASTORE 13
   L1
    ALOAD 13
    INVOKEINTERFACE java/util/Iterator.hasNext ()Z (itf)
    IFEQ L7
    ALOAD 13
    INVOKEINTERFACE java/util/Iterator.next ()Ljava/lang/Object; (itf)
    CHECKCAST java/lang/String
    ASTORE 14
    ALOAD 0
    GETFIELD io/github/muntashirakon/AppManager/details/info/AppInfoViewModel.mMainModel : Lio/github/muntashirakon/AppManager/details/AppDetailsViewModel;
    ALOAD 14
    INVOKEVIRTUAL io/github/muntashirakon/AppManager/details/AppDetailsViewModel.getComponentRule (Ljava/lang/String;)Lio/github/muntashirakon/AppManager/rules/struct/ComponentRule;
    ASTORE 8
   L3
    ALOAD 8
    ASTORE 7
    ALOAD 8
    IFNONNULL L5
   L4
    NEW io/github/muntashirakon/AppManager/rules/struct/ComponentRule
    ASTORE 7
    ALOAD 7
    ALOAD 11
    ALOAD 14
    ALOAD 12
    ALOAD 14
    INVOKEINTERFACE java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; (itf)
    CHECKCAST io/github/muntashirakon/AppManager/rules/RuleType
    INVOKESTATIC io/github/muntashirakon/AppManager/settings/Prefs$Blocking.getDefaultBlockingMethod ()Ljava/lang/String;
    INVOKESPECIAL io/github/muntashirakon/AppManager/rules/struct/ComponentRule.<init> (Ljava/lang/String;Ljava/lang/String;Lio/github/muntashirakon/AppManager/rules/RuleType;Ljava/lang/String;)V
   L5
    ALOAD 9
    GETFIELD io/github/muntashirakon/AppManager/details/info/AppInfoViewModel$TagCloud.trackerComponents : Ljava/util/List;
    ALOAD 7
    INVOKEINTERFACE java/util/List.add (Ljava/lang/Object;)Z (itf)
    POP
    ALOAD 9
    ALOAD 9
    GETFIELD io/github/muntashirakon/AppManager/details/info/AppInfoViewModel$TagCloud.areAllTrackersBlocked : Z
    ALOAD 7
    INVOKEVIRTUAL io/github/muntashirakon/AppManager/rules/struct/ComponentRule.isBlocked ()Z
    IAND
    PUTFIELD io/github/muntashirakon/AppManager/details/info/AppInfoViewModel$TagCloud.areAllTrackersBlocked : Z
   L6
    GOTO L1
   L7
    INVOKESTATIC io/github/muntashirakon/AppManager/utils/ThreadUtils.isInterrupted ()Z
    IFEQ L9
   L8
    GOTO L110
   L9
    ALOAD 9
    ALOAD 10
    INVOKESTATIC io/github/muntashirakon/AppManager/compat/ApplicationInfoCompat.isSystemApp (Landroid/content/pm/ApplicationInfo;)Z
    PUTFIELD io/github/muntashirakon/AppManager/details/info/AppInfoViewModel$TagCloud.isSystemApp : Z
    ALOAD 10
    GETFIELD android/content/pm/ApplicationInfo.flags : I
    SIPUSH 128
    IAND
    IFEQ L111
   L10
    ICONST_1
    ... 649 more lines
```
