# MobiVM read check (Soot)

13955 classes, 49911 methods read in 47 s: 1 MobiVM can't read

- uL0 tL0 d(android.nfc.NdefMessage): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.

### uL0 tL0 d(android.nfc.NdefMessage)

java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval_(AugEvalFunction.java:162)
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval(AugEvalFunction.java:41)
    at soot.jimple.toolkits.typing.fast.TypeResolver.applyAssignmentConstraints(TypeResolver.java:409)
    at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:113)
    at soot.jimple.toolkits.typing.TypeAssigner.internalTransform(TypeAssigner.java:102)

```
d(Landroid/nfc/NdefMessage;)LtL0;
    TRYCATCHBLOCK L0 L1 L2 android/nfc/FormatException
    TRYCATCHBLOCK L0 L1 L2 java/io/UnsupportedEncodingException
    TRYCATCHBLOCK L3 L4 L5 android/nfc/FormatException
    TRYCATCHBLOCK L3 L4 L5 java/io/UnsupportedEncodingException
    TRYCATCHBLOCK L6 L7 L8 android/nfc/FormatException
    TRYCATCHBLOCK L6 L7 L8 java/io/UnsupportedEncodingException
    ALOAD 0
    INVOKEVIRTUAL android/nfc/NdefMessage.getRecords ()[Landroid/nfc/NdefRecord;
    ASTORE 8
    NEW tL0
    DUP
    ICONST_0
    INVOKESPECIAL tL0.<init> (I)V
    ASTORE 6
    NEW java/util/ArrayList
    DUP
    INVOKESPECIAL java/util/ArrayList.<init> ()V
    ASTORE 7
    ICONST_0
    ISTORE 1
   L9
    ILOAD 1
    ALOAD 8
    ARRAYLENGTH
    IF_ICMPGE L10
    ALOAD 8
    ILOAD 1
    AALOAD
    ASTORE 9
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getTnf ()S
    ISTORE 2
    ILOAD 2
    IFEQ L11
    ACONST_NULL
    ASTORE 5
    ACONST_NULL
    ASTORE 3
    ACONST_NULL
    ASTORE 4
    ACONST_NULL
    ASTORE 0
    ILOAD 2
    ICONST_1
    IF_ICMPEQ L12
    ILOAD 2
    ICONST_2
    IF_ICMPEQ L13
    ILOAD 2
    ICONST_3
    IF_ICMPEQ L14
    ILOAD 2
    ICONST_4
    IF_ICMPEQ L15
    ILOAD 2
    ICONST_5
    IF_ICMPEQ L16
    ALOAD 4
    ASTORE 0
    GOTO L17
   L16
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getPayload ()[B
    ASTORE 3
    NEW vL0
    DUP
    ICONST_0
    INVOKESPECIAL vL0.<init> (I)V
    ASTORE 0
    ALOAD 0
    ICONST_0
    PUTFIELD vL0.b : I
    ALOAD 0
    LDC "unknown"
    PUTFIELD vL0.c : Ljava/lang/String;
    ALOAD 0
    ALOAD 3
    PUTFIELD vL0.h : [B
    GOTO L17
   L15
    NEW java/lang/String
    DUP
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getType ()[B
    LDC "UTF-8"
    INVOKESPECIAL java/lang/String.<init> ([BLjava/lang/String;)V
    ASTORE 5
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getPayload ()[B
    ASTORE 4
    NEW vL0
    DUP
    ICONST_0
    INVOKESPECIAL vL0.<init> (I)V
    ASTORE 3
    ALOAD 3
    ICONST_1
    PUTFIELD vL0.b : I
    ALOAD 3
    ALOAD 5
    PUTFIELD vL0.c : Ljava/lang/String;
    ALOAD 3
    ALOAD 4
    PUTFIELD vL0.h : [B
   L0
    NEW android/nfc/NdefMessage
    ASTORE 5
    ALOAD 5
    ALOAD 4
    INVOKESPECIAL android/nfc/NdefMessage.<init> ([B)V
    ALOAD 5
    INVOKESTATIC uL0.d (Landroid/nfc/NdefMessage;)LtL0;
    ASTORE 4
   L1
    ALOAD 4
    ASTORE 0
   L18
    ALOAD 3
    ALOAD 0
    PUTFIELD vL0.i : LtL0;
    ALOAD 3
    ASTORE 0
   L19
    GOTO L17
   L14
    ICONST_1
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.toUri ()Landroid/net/Uri;
    INVOKESTATIC uL0.b (ZLandroid/net/Uri;)LvL0;
    ASTORE 0
    GOTO L17
   L13
    NEW java/lang/String
    DUP
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getType ()[B
    LDC "UTF-8"
    INVOKESPECIAL java/lang/String.<init> ([BLjava/lang/String;)V
    ASTORE 3
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getPayload ()[B
    ASTORE 4
    NEW vL0
    DUP
    ICONST_0
    INVOKESPECIAL vL0.<init> (I)V
    ASTORE 0
    ALOAD 0
    ICONST_0
    PUTFIELD vL0.b : I
    ALOAD 0
    LDC "mime"
    PUTFIELD vL0.c : Ljava/lang/String;
    ALOAD 0
    ALOAD 3
    PUTFIELD vL0.d : Ljava/lang/String;
    ALOAD 0
    ALOAD 4
    PUTFIELD vL0.h : [B
    GOTO L17
    ... 247 more lines
```
