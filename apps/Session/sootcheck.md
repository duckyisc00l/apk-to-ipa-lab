# MobiVM read check (Soot)

19070 classes, 91704 methods read in 95 s: 1 MobiVM can't read

- c4 java.lang.Object invoke(java.lang.Object): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.ResolveInfo doesn't have field labelRes : int; failed to resolve in superclasses and interfacesLooking in android.content.pm.ResolveInfo which has fields [<android.content.pm.ResolveInfo: android.content.pm.ActivityInfo activityInfo>, <android.content.pm.ResolveInfo: android.content.pm.ServiceInfo serviceInfo>, <android.content.pm.ResolveInfo: android.content.pm.ProviderInfo providerInfo>, <android.content.pm.ResolveInfo: java.lang.String resolvePackageName>, <android.content.pm.ResolveInfo: android.content.IntentFilter filter>, <android.content.pm.ResolveInfo: int priority>, <android.content.pm.ResolveInfo: int match>, <android.content.pm.ResolveInfo: boolean isDefault>]
Looking in java.lang.Object which has fields []


### c4 java.lang.Object invoke(java.lang.Object)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.ResolveInfo doesn't have field labelRes : int; failed to resolve in superclasses and interfacesLooking in android.content.pm.ResolveInfo which has fields [<android.content.pm.ResolveInfo: android.content.pm.ActivityInfo activityInfo>, <android.content.pm.ResolveInfo: android.content.pm.ServiceInfo serviceInfo>, <android.content.pm.ResolveInfo: android.content.pm.ProviderInfo providerInfo>, <android.content.pm.ResolveInfo: java.lang.String resolvePackageName>, <android.content.pm.ResolveInfo: android.content.IntentFilter filter>, <android.content.pm.ResolveInfo: int priority>, <android.content.pm.ResolveInfo: int match>, <android.content.pm.ResolveInfo: boolean isDefault>]
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.internal.AbstractInstanceFieldRef.getField(AbstractInstanceFieldRef.java:89)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:725)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
invoke(Ljava/lang/Object;)Ljava/lang/Object;
    ALOAD 0
    GETFIELD c4.a : I
    ISTORE 2
    ICONST_1
    ISTORE 4
    ICONST_1
    ISTORE 5
    ACONST_NULL
    ASTORE 8
    ACONST_NULL
    ASTORE 7
    ACONST_NULL
    ASTORE 6
    ACONST_NULL
    ASTORE 9
    ACONST_NULL
    ASTORE 11
    ACONST_NULL
    ASTORE 10
    GETSTATIC kotlin/Unit.INSTANCE : Lkotlin/Unit;
    ASTORE 12
    ILOAD 2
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
      25: L25
      26: L26
      27: L27
      28: L28
      default: L29
   L29
    ALOAD 1
    CHECKCAST java/lang/Integer
    ASTORE 1
    ALOAD 1
    INVOKEVIRTUAL java/lang/Integer.intValue ()I
    POP
    ALOAD 1
    ARETURN
   L28
    ALOAD 1
    CHECKCAST b26
    ASTORE 1
    GETSTATIC y16.a : [Lkotlin/reflect/KProperty;
    ASTORE 6
    GETSTATIC w16.m : La26;
    ASTORE 6
    GETSTATIC y16.a : [Lkotlin/reflect/KProperty;
    ICONST_5
    AALOAD
    ASTORE 7
    ALOAD 1
    ALOAD 6
    GETSTATIC java/lang/Boolean.TRUE : Ljava/lang/Boolean;
    INVOKEINTERFACE b26.a (La26;Ljava/lang/Object;)V (itf)
    ALOAD 12
    ARETURN
   L27
    ALOAD 1
    CHECKCAST b26
    ASTORE 1
    GETSTATIC y16.a : [Lkotlin/reflect/KProperty;
    ASTORE 6
    GETSTATIC w16.m : La26;
    ASTORE 7
    GETSTATIC y16.a : [Lkotlin/reflect/KProperty;
    ICONST_5
    AALOAD
    ASTORE 6
    ALOAD 1
    ALOAD 7
    GETSTATIC java/lang/Boolean.TRUE : Ljava/lang/Boolean;
    INVOKEINTERFACE b26.a (La26;Ljava/lang/Object;)V (itf)
    ALOAD 12
    ARETURN
   L26
    ALOAD 1
    CHECKCAST b26
    ASTORE 1
    ALOAD 12
    ARETURN
   L25
    ALOAD 1
    CHECKCAST java/lang/Throwable
    ASTORE 1
    ALOAD 1
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    POP
    ALOAD 1
    INVOKEVIRTUAL java/lang/Throwable.getCause ()Ljava/lang/Throwable;
    ARETURN
   L24
    ALOAD 1
    CHECKCAST java/util/Map$Entry
    ASTORE 6
    ALOAD 6
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    POP
    ALOAD 6
    INVOKEINTERFACE java/util/Map$Entry.getKey ()Ljava/lang/Object; (itf)
    CHECKCAST java/lang/String
    ASTORE 1
    ALOAD 6
    INVOKEINTERFACE java/util/Map$Entry.getValue ()Ljava/lang/Object; (itf)
    ASTORE 6
    ALOAD 1
    LDC " : "
    INVOKESTATIC ha.q (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;
    ASTORE 7
    ALOAD 6
    ASTORE 1
    ALOAD 6
    INSTANCEOF [Ljava/lang/Object;
    IFEQ L30
    ALOAD 6
    CHECKCAST [Ljava/lang/Object;
    INVOKESTATIC java/util/Arrays.toString ([Ljava/lang/Object;)Ljava/lang/String;
    ASTORE 1
    ALOAD 1
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    POP
   L30
    ALOAD 7
    ALOAD 1
    INVOKEVIRTUAL java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    POP
    ALOAD 7
    INVOKEVIRTUAL java/lang/StringBuilder.toString ()Ljava/lang/String;
    ARETURN
   L23
    ALOAD 1
    CHECKCAST org/session/libsession/utilities/recipients/Recipient
    ASTORE 1
    ALOAD 1
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    POP
    GETSTATIC org/session/libsession/messaging/open_groups/GroupMemberRole.ADMIN : Lorg/session/libsession/messaging/open_groups/GroupMemberRole;
    ... 583 more lines
```
