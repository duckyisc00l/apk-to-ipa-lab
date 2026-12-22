# MobiVM read check (Soot)

55403 of 138082 classes, 207966 methods read in 600 s: 3 MobiVM can't read (stopped at the time limit)

- X.1Mm void A06(android.content.Intent): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.
- X.1NJ (class): java.lang.RuntimeException: unexpected ConstantValue: soot.coffi.CONSTANT_Class_info@500b27eb
- X.End void run(): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.

## Slow to read (over 10 s each; as slow in the iPhone build)

- X.3nz void BvN(android.os.Bundle,X.06O,X.06O): 11 s

3 big method(s) typed by Soot's older type step (the newer one ran over its time limit)

### X.1Mm void A06(android.content.Intent)

java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval_(AugEvalFunction.java:162)
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval(AugEvalFunction.java:41)
    at soot.jimple.toolkits.typing.fast.TypeResolver.applyAssignmentConstraints(TypeResolver.java:409)
    at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:113)
    at soot.jimple.toolkits.typing.TypeAssigner.internalTransform(TypeAssigner.java:102)

```
A06(Landroid/content/Intent;)V
    TRYCATCHBLOCK L0 L1 L2 android/os/BadParcelableException
    TRYCATCHBLOCK L0 L1 L2 android/os/ParcelFormatException
    TRYCATCHBLOCK L3 L4 L2 android/os/BadParcelableException
    TRYCATCHBLOCK L3 L4 L2 android/os/ParcelFormatException
   L0
    ALOAD 1
    LDC "show_mute"
    ICONST_0
    INVOKEVIRTUAL android/content/Intent.getBooleanExtra (Ljava/lang/String;Z)Z
    IFEQ L5
    ALOAD 1
    INVOKEVIRTUAL android/content/Intent.getExtras ()Landroid/os/Bundle;
    ASTORE 3
   L1
    ALOAD 3
    IFNULL L5
   L3
    ALOAD 3
    LDC "com.whatsapp.mute_notification.mute_dialog_authorization"
    INVOKEVIRTUAL android/os/Bundle.getBinder (Ljava/lang/String;)Landroid/os/IBinder;
    ASTORE 3
   L4
    ALOAD 3
    IFNULL L5
    ALOAD 3
    GETSTATIC X/Ksr.A00 : Landroid/os/Binder;
    IF_ACMPNE L5
    ALOAD 1
    LDC "mute_inorganic_notification"
    ICONST_0
    INVOKEVIRTUAL android/content/Intent.getBooleanExtra (Ljava/lang/String;Z)Z
    IFEQ L6
    ALOAD 0
    GETFIELD X/1Mm.A00 : LX/041;
    INVOKEINTERFACE X/00T.BJA ()Ljava/lang/Object; (itf)
    ASTORE 3
    ALOAD 3
    INVOKESTATIC X/00D.A0C (Ljava/lang/Object;)V
    ALOAD 3
    CHECKCAST X/07T
    SIPUSH 13031
    INVOKEVIRTUAL X/07T.A1I (I)Z
    IFEQ L7
    NEW com/whatsapp/mute/ui/MuteDialogFragment
    DUP
    INVOKESPECIAL com/whatsapp/mute/ui/MuteDialogFragment.<init> ()V
    ASTORE 3
    NEW android/os/Bundle
    DUP
    INVOKESPECIAL android/os/Bundle.<init> ()V
    ASTORE 4
    ICONST_1
    ISTORE 2
    ALOAD 4
    LDC "is_mute_inorganic_notification"
    ICONST_1
    INVOKEVIRTUAL android/os/BaseBundle.putBoolean (Ljava/lang/String;Z)V
    ALOAD 4
    LDC "mute_entry_point"
    ICONST_4
    INVOKEVIRTUAL android/os/BaseBundle.putInt (Ljava/lang/String;I)V
    ALOAD 3
    ALOAD 4
    INVOKEVIRTUAL androidx/fragment/app/Fragment.setArguments (Landroid/os/Bundle;)V
    ALOAD 3
    ALOAD 0
    GETFIELD X/1Mm.A0I : LX/1IQ;
    INVOKEINTERFACE X/1IQ.get ()Ljava/lang/Object; (itf)
    CHECKCAST X/0LA
    ACONST_NULL
    INVOKEVIRTUAL com/whatsapp/ui/coreui/fragments/WaDialogFragment.A1Q (LX/0LA;Ljava/lang/String;)Z
    IFEQ L7
   L8
    ALOAD 1
    LDC "extra_notification_logging_"
    INVOKESTATIC X/LXM.A05 (Landroid/content/Intent;Ljava/lang/String;)Z
    IFEQ L5
    ALOAD 1
    INVOKEVIRTUAL android/content/Intent.getExtras ()Landroid/os/Bundle;
    LDC "extra_notification_logging_"
    INVOKESTATIC X/LXM.A01 (Landroid/os/Bundle;Ljava/lang/String;)LX/LKI;
    ASTORE 1
    ALOAD 1
    IFNULL L5
    ALOAD 0
    GETFIELD X/1Mm.A07 : LX/041;
    INVOKEINTERFACE X/00T.BJA ()Ljava/lang/Object; (itf)
    ASTORE 3
    ALOAD 3
    INVOKESTATIC X/00D.A0C (Ljava/lang/Object;)V
    ALOAD 3
    CHECKCAST X/1C7
    ALOAD 1
    INVOKESTATIC X/LML.A00 (LX/1C7;LX/LKI;)V
    ILOAD 2
    IFEQ L5
    ALOAD 0
    GETFIELD X/1Mm.A0I : LX/1IQ;
    INVOKEINTERFACE X/1IQ.get ()Ljava/lang/Object; (itf)
    CHECKCAST X/0LA
    ASTORE 4
    ALOAD 0
    GETFIELD X/1Mm.A0K : LX/1IQ;
    INVOKEINTERFACE X/1IQ.get ()Ljava/lang/Object; (itf)
    CHECKCAST X/0JG
    ASTORE 3
    ALOAD 4
    NEW X/Bx6
    DUP
    ALOAD 0
    ALOAD 1
    INVOKESPECIAL X/Bx6.<init> (LX/1Mm;LX/LKI;)V
    ALOAD 3
    LDC "mute_dialog_request_key"
    INVOKEVIRTUAL X/0LA.A0v (LX/0ZT;LX/0JG;Ljava/lang/String;)V
    ALOAD 4
    NEW X/Pt6
    DUP
    ICONST_1
    INVOKESPECIAL X/Pt6.<init> (I)V
    ICONST_0
    INVOKEVIRTUAL X/0LA.A0r (LX/0JV;Z)V
   L5
    RETURN
   L6
    GETSTATIC X/0CU.A00 : LX/0Cd;
    ALOAD 1
    LDC "mute_jid"
    INVOKEVIRTUAL android/content/Intent.getStringExtra (Ljava/lang/String;)Ljava/lang/String;
    INVOKEVIRTUAL X/0Cd.A02 (Ljava/lang/String;)LX/0CU;
    ASTORE 3
    ALOAD 3
    IFNONNULL L9
    ALOAD 0
    GETFIELD X/1Mm.A0J : LX/1IQ;
    INVOKEINTERFACE X/1IQ.get ()Ljava/lang/Object; (itf)
    ASTORE 3
    ALOAD 0
    GETFIELD X/1Mm.A0E : LX/041;
    INVOKEINTERFACE X/00T.BJA ()Ljava/lang/Object; (itf)
    ASTORE 4
    ALOAD 4
    INVOKESTATIC X/00D.A0C (Ljava/lang/Object;)V
    ALOAD 4
    CHECKCAST X/07V
    NEW X/3cH
    DUP
    ALOAD 3
    BIPUSH 38
    INVOKESPECIAL X/3cH.<init> (Ljava/lang/Object;I)V
    INVOKEINTERFACE X/07V.CmN (Ljava/lang/Runnable;)V (itf)
   L7
    ICONST_0
    ISTORE 2
    GOTO L8
   L9
    ALOAD 0
    GETFIELD X/1Mm.A01 : LX/041;
    INVOKEINTERFACE X/00T.BJA ()Ljava/lang/Object; (itf)
    ASTORE 4
    ... 40 more lines
```

### X.End void run()

java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval_(AugEvalFunction.java:162)
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval(AugEvalFunction.java:41)
    at soot.jimple.toolkits.typing.fast.TypeResolver.applyAssignmentConstraints(TypeResolver.java:409)
    at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:113)
    at soot.jimple.toolkits.typing.TypeAssigner.internalTransform(TypeAssigner.java:102)

```
run()V
    TRYCATCHBLOCK L0 L1 L2 null
    TRYCATCHBLOCK L3 L4 L2 null
    TRYCATCHBLOCK L5 L6 L2 null
    TRYCATCHBLOCK L7 L8 L9 java/lang/IllegalArgumentException
    TRYCATCHBLOCK L7 L8 L9 android/opengl/GLException
    TRYCATCHBLOCK L7 L8 L2 null
    TRYCATCHBLOCK L8 L10 L9 java/lang/IllegalArgumentException
    TRYCATCHBLOCK L8 L10 L9 android/opengl/GLException
    TRYCATCHBLOCK L8 L10 L2 null
    TRYCATCHBLOCK L11 L12 L9 java/lang/IllegalArgumentException
    TRYCATCHBLOCK L11 L12 L9 android/opengl/GLException
    TRYCATCHBLOCK L11 L12 L2 null
    TRYCATCHBLOCK L13 L9 L9 java/lang/IllegalArgumentException
    TRYCATCHBLOCK L13 L9 L9 android/opengl/GLException
    TRYCATCHBLOCK L13 L9 L2 null
    TRYCATCHBLOCK L14 L15 L2 null
    TRYCATCHBLOCK L16 L17 L2 null
    ALOAD 0
    MONITORENTER
   L0
    ALOAD 0
    GETFIELD X/End.A00 : Ljava/lang/Object;
    ASTORE 3
   L1
    ALOAD 3
    IFNULL L15
   L3
    ALOAD 0
    GETFIELD X/End.A01 : LX/E50;
    ASTORE 1
    ALOAD 1
    GETFIELD X/E50.A0A : LX/F6z;
    ASTORE 2
   L4
    ALOAD 2
    IFNULL L15
   L5
    ALOAD 2
    INVOKEINTERFACE X/F6z.BO8 ()Z (itf)
    IFNE L15
    ALOAD 3
    INSTANCEOF android/view/Surface
    IFEQ L7
    ALOAD 3
    CHECKCAST android/view/Surface
    INVOKEVIRTUAL android/view/Surface.isValid ()Z
    IFNE L7
   L6
    GOTO L15
   L7
    ALOAD 0
    GETFIELD X/End.A00 : Ljava/lang/Object;
    ASTORE 2
    ALOAD 2
    INSTANCEOF android/view/Surface
    IFEQ L11
    ALOAD 1
    GETFIELD X/E50.A0A : LX/F6z;
    ALOAD 2
    CHECKCAST android/view/Surface
    INVOKEINTERFACE X/F6z.AOz (Landroid/view/Surface;)V (itf)
   L8
    ALOAD 1
    GETFIELD X/E50.A0A : LX/F6z;
    INVOKEINTERFACE X/F6z.BgE ()V (itf)
    SIPUSH 3317
    ICONST_1
    INVOKESTATIC android/opengl/GLES20.glPixelStorei (II)V
   L10
    GOTO L15
   L11
    ALOAD 2
    INSTANCEOF android/graphics/SurfaceTexture
    IFEQ L13
    ALOAD 1
    GETFIELD X/E50.A0A : LX/F6z;
    ALOAD 2
    CHECKCAST android/graphics/SurfaceTexture
    INVOKEINTERFACE X/F6z.AOy (Landroid/graphics/SurfaceTexture;)V (itf)
   L12
    GOTO L8
   L13
    LDC "Invalid surface: "
    ALOAD 2
    INVOKESTATIC X/1iY.A0b (Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;
    INVOKESTATIC X/2Hr.A0v (Ljava/lang/String;)Ljava/lang/IllegalStateException;
    ATHROW
   L9
    ASTORE 2
   L14
    ALOAD 1
    GETFIELD X/E50.A0A : LX/F6z;
    ASTORE 1
    ALOAD 1
    INVOKEINTERFACE X/F6z.BO8 ()Z (itf)
    IFEQ L15
    ALOAD 1
    INVOKEINTERFACE X/F6z.Che ()V (itf)
   L15
    ALOAD 0
    MONITOREXIT
    RETURN
   L2
    ASTORE 1
   L16
    ALOAD 0
    MONITOREXIT
   L17
    ALOAD 1
    ATHROW
    MAXSTACK = 2
    MAXLOCALS = 4
```
