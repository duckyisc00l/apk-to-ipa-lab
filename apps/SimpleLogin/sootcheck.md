# MobiVM read check (Soot)

10170 classes, 69067 methods read in 41 s: 1 MobiVM can't read

- io.simplelogin.android.utils.extension.ActivityKt android.content.Intent getIntentChooser(android.app.Activity,android.content.Intent,java.lang.CharSequence,java.util.List): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.ResolveInfo doesn't have field labelRes : int; failed to resolve in superclasses and interfacesLooking in android.content.pm.ResolveInfo which has fields [<android.content.pm.ResolveInfo: android.content.pm.ActivityInfo activityInfo>, <android.content.pm.ResolveInfo: android.content.pm.ServiceInfo serviceInfo>, <android.content.pm.ResolveInfo: android.content.pm.ProviderInfo providerInfo>, <android.content.pm.ResolveInfo: java.lang.String resolvePackageName>, <android.content.pm.ResolveInfo: android.content.IntentFilter filter>, <android.content.pm.ResolveInfo: int priority>, <android.content.pm.ResolveInfo: int match>, <android.content.pm.ResolveInfo: boolean isDefault>]
Looking in java.lang.Object which has fields []


### io.simplelogin.android.utils.extension.ActivityKt android.content.Intent getIntentChooser(android.app.Activity,android.content.Intent,java.lang.CharSequence,java.util.List)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.ResolveInfo doesn't have field labelRes : int; failed to resolve in superclasses and interfacesLooking in android.content.pm.ResolveInfo which has fields [<android.content.pm.ResolveInfo: android.content.pm.ActivityInfo activityInfo>, <android.content.pm.ResolveInfo: android.content.pm.ServiceInfo serviceInfo>, <android.content.pm.ResolveInfo: android.content.pm.ProviderInfo providerInfo>, <android.content.pm.ResolveInfo: java.lang.String resolvePackageName>, <android.content.pm.ResolveInfo: android.content.IntentFilter filter>, <android.content.pm.ResolveInfo: int priority>, <android.content.pm.ResolveInfo: int match>, <android.content.pm.ResolveInfo: boolean isDefault>]
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.internal.AbstractInstanceFieldRef.getField(AbstractInstanceFieldRef.java:89)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:725)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
getIntentChooser(Landroid/app/Activity;Landroid/content/Intent;Ljava/lang/CharSequence;Ljava/util/List;)Landroid/content/Intent;
    ALOAD 0
    LDC "<this>"
    INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
    ALOAD 1
    LDC "intent"
    INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
    ALOAD 3
    LDC "filteredPackageNames"
    INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
    ALOAD 0
    INVOKEVIRTUAL android/app/Activity.getPackageManager ()Landroid/content/pm/PackageManager;
    ALOAD 1
    ICONST_0
    INVOKEVIRTUAL android/content/pm/PackageManager.queryIntentActivities (Landroid/content/Intent;I)Ljava/util/List;
    ASTORE 4
    ALOAD 4
    LDC "queryIntentActivities(...)"
    INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
    NEW java/util/HashSet
    DUP
    INVOKESPECIAL java/util/HashSet.<init> ()V
    ASTORE 0
    ALOAD 4
    CHECKCAST java/lang/Iterable
    INVOKEINTERFACE java/lang/Iterable.iterator ()Ljava/util/Iterator; (itf)
    ASTORE 5
   L0
    ALOAD 5
    INVOKEINTERFACE java/util/Iterator.hasNext ()Z (itf)
    IFEQ L1
    ALOAD 5
    INVOKEINTERFACE java/util/Iterator.next ()Ljava/lang/Object; (itf)
    CHECKCAST android/content/pm/ResolveInfo
    GETFIELD android/content/pm/ResolveInfo.activityInfo : Landroid/content/pm/ActivityInfo;
    ASTORE 6
    NEW android/content/ComponentName
    DUP
    ALOAD 6
    GETFIELD android/content/pm/ActivityInfo.packageName : Ljava/lang/String;
    ALOAD 6
    GETFIELD android/content/pm/ActivityInfo.name : Ljava/lang/String;
    INVOKESPECIAL android/content/ComponentName.<init> (Ljava/lang/String;Ljava/lang/String;)V
    ASTORE 6
    ALOAD 3
    ALOAD 6
    INVOKEVIRTUAL android/content/ComponentName.getPackageName ()Ljava/lang/String;
    INVOKEINTERFACE java/util/List.contains (Ljava/lang/Object;)Z (itf)
    IFEQ L0
    ALOAD 0
    ALOAD 6
    INVOKEVIRTUAL java/util/HashSet.add (Ljava/lang/Object;)Z
    POP
    GOTO L0
   L1
    GETSTATIC android/os/Build$VERSION.SDK_INT : I
    BIPUSH 24
    IF_ICMPLT L2
    ALOAD 1
    ALOAD 2
    INVOKESTATIC android/content/Intent.createChooser (Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;
    LDC "android.intent.extra.EXCLUDE_COMPONENTS"
    ALOAD 0
    CHECKCAST java/util/Collection
    ICONST_0
    ANEWARRAY android/content/ComponentName
    INVOKEINTERFACE java/util/Collection.toArray ([Ljava/lang/Object;)[Ljava/lang/Object; (itf)
    CHECKCAST [Landroid/os/Parcelable;
    INVOKEVIRTUAL android/content/Intent.putExtra (Ljava/lang/String;[Landroid/os/Parcelable;)Landroid/content/Intent;
    ARETURN
   L2
    ALOAD 4
    CHECKCAST java/util/Collection
    INVOKEINTERFACE java/util/Collection.isEmpty ()Z (itf)
    ICONST_1
    IXOR
    IFEQ L3
    NEW java/util/ArrayList
    DUP
    INVOKESPECIAL java/util/ArrayList.<init> ()V
    CHECKCAST java/util/List
    ASTORE 3
    ALOAD 4
    INVOKEINTERFACE java/util/List.iterator ()Ljava/util/Iterator; (itf)
    ASTORE 6
   L4
    ALOAD 6
    INVOKEINTERFACE java/util/Iterator.hasNext ()Z (itf)
    IFEQ L5
    ALOAD 6
    INVOKEINTERFACE java/util/Iterator.next ()Ljava/lang/Object; (itf)
    CHECKCAST android/content/pm/ResolveInfo
    ASTORE 7
    ALOAD 7
    GETFIELD android/content/pm/ResolveInfo.activityInfo : Landroid/content/pm/ActivityInfo;
    ASTORE 5
    ALOAD 0
    NEW android/content/ComponentName
    DUP
    ALOAD 5
    GETFIELD android/content/pm/ActivityInfo.packageName : Ljava/lang/String;
    ALOAD 5
    GETFIELD android/content/pm/ActivityInfo.name : Ljava/lang/String;
    INVOKESPECIAL android/content/ComponentName.<init> (Ljava/lang/String;Ljava/lang/String;)V
    INVOKEVIRTUAL java/util/HashSet.contains (Ljava/lang/Object;)Z
    IFEQ L6
    GOTO L4
   L6
    NEW android/content/Intent
    DUP
    ALOAD 1
    INVOKESPECIAL android/content/Intent.<init> (Landroid/content/Intent;)V
    ASTORE 4
    ALOAD 4
    ALOAD 5
    GETFIELD android/content/pm/ActivityInfo.packageName : Ljava/lang/String;
    INVOKEVIRTUAL android/content/Intent.setPackage (Ljava/lang/String;)Landroid/content/Intent;
    POP
    ALOAD 4
    NEW android/content/ComponentName
    DUP
    ALOAD 5
    GETFIELD android/content/pm/ActivityInfo.packageName : Ljava/lang/String;
    ALOAD 5
    GETFIELD android/content/pm/ActivityInfo.name : Ljava/lang/String;
    INVOKESPECIAL android/content/ComponentName.<init> (Ljava/lang/String;Ljava/lang/String;)V
    INVOKEVIRTUAL android/content/Intent.setComponent (Landroid/content/ComponentName;)Landroid/content/Intent;
    POP
    ALOAD 3
    NEW android/content/pm/LabeledIntent
    DUP
    ALOAD 4
    ALOAD 5
    GETFIELD android/content/pm/ActivityInfo.packageName : Ljava/lang/String;
    ALOAD 7
    GETFIELD android/content/pm/ResolveInfo.labelRes : I
    ALOAD 7
    GETFIELD android/content/pm/ResolveInfo.icon : I
    INVOKESPECIAL android/content/pm/LabeledIntent.<init> (Landroid/content/Intent;Ljava/lang/String;II)V
    INVOKEINTERFACE java/util/List.add (Ljava/lang/Object;)Z (itf)
    POP
    GOTO L4
   L5
    GETSTATIC android/os/Build$VERSION.SDK_INT : I
    BIPUSH 23
    IF_ICMPLT L7
    NEW android/content/Intent
    DUP
    INVOKESPECIAL android/content/Intent.<init> ()V
    ALOAD 2
    INVOKESTATIC android/content/Intent.createChooser (Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;
    ASTORE 0
    GOTO L8
   L7
    ALOAD 3
    ICONST_0
    INVOKEINTERFACE java/util/List.remove (I)Ljava/lang/Object; (itf)
    CHECKCAST android/content/Intent
    ALOAD 2
    INVOKESTATIC android/content/Intent.createChooser (Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;
    ASTORE 0
    ... 23 more lines
```
