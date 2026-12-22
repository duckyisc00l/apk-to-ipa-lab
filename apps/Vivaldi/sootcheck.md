# MobiVM read check (Soot)

22435 classes, 78473 methods read in 86 s: 1 MobiVM can't read

- dk8 ck8 d(android.nfc.NdefMessage): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.

### dk8 ck8 d(android.nfc.NdefMessage)

java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval_(AugEvalFunction.java:162)
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval(AugEvalFunction.java:41)
    at soot.jimple.toolkits.typing.fast.TypeResolver.applyAssignmentConstraints(TypeResolver.java:409)
    at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:113)
    at soot.jimple.toolkits.typing.TypeAssigner.internalTransform(TypeAssigner.java:102)

```
d(Landroid/nfc/NdefMessage;)Lck8;
    TRYCATCHBLOCK L0 L1 L2 android/nfc/FormatException
    TRYCATCHBLOCK L0 L1 L2 java/io/UnsupportedEncodingException
    TRYCATCHBLOCK L3 L4 L5 android/nfc/FormatException
    TRYCATCHBLOCK L3 L4 L5 java/io/UnsupportedEncodingException
    TRYCATCHBLOCK L6 L7 L8 android/nfc/FormatException
    TRYCATCHBLOCK L6 L7 L8 java/io/UnsupportedEncodingException
    ALOAD 0
    INVOKEVIRTUAL android/nfc/NdefMessage.getRecords ()[Landroid/nfc/NdefRecord;
    ASTORE 8
    NEW ck8
    DUP
    ICONST_0
    INVOKESPECIAL ck8.<init> (I)V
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
    ASTORE 10
    ALOAD 10
    INVOKEVIRTUAL android/nfc/NdefRecord.getTnf ()S
    ISTORE 2
    GETSTATIC java/nio/charset/StandardCharsets.UTF_8 : Ljava/nio/charset/Charset;
    ASTORE 9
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
    ALOAD 4
    ASTORE 0
    ILOAD 2
    ICONST_5
    IF_ICMPNE L16
    ALOAD 10
    INVOKEVIRTUAL android/nfc/NdefRecord.getPayload ()[B
    ASTORE 3
    NEW ek8
    DUP
    ICONST_0
    INVOKESPECIAL ek8.<init> (I)V
    ASTORE 0
    ALOAD 0
    ICONST_0
    PUTFIELD ek8.b : I
    ALOAD 0
    LDC "unknown"
    PUTFIELD ek8.c : Ljava/lang/String;
    ALOAD 0
    ALOAD 3
    PUTFIELD ek8.h : [B
    GOTO L16
   L15
    NEW java/lang/String
    DUP
    ALOAD 10
    INVOKEVIRTUAL android/nfc/NdefRecord.getType ()[B
    ALOAD 9
    INVOKESPECIAL java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
    ASTORE 5
    ALOAD 10
    INVOKEVIRTUAL android/nfc/NdefRecord.getPayload ()[B
    ASTORE 4
    NEW ek8
    DUP
    ICONST_0
    INVOKESPECIAL ek8.<init> (I)V
    ASTORE 3
    ALOAD 3
    ICONST_1
    PUTFIELD ek8.b : I
    ALOAD 3
    ALOAD 5
    PUTFIELD ek8.c : Ljava/lang/String;
    ALOAD 3
    ALOAD 4
    PUTFIELD ek8.h : [B
   L0
    NEW android/nfc/NdefMessage
    ASTORE 5
    ALOAD 5
    ALOAD 4
    INVOKESPECIAL android/nfc/NdefMessage.<init> ([B)V
    ALOAD 5
    INVOKESTATIC dk8.d (Landroid/nfc/NdefMessage;)Lck8;
    ASTORE 4
   L1
    ALOAD 4
    ASTORE 0
   L17
    ALOAD 3
    ALOAD 0
    PUTFIELD ek8.i : Lck8;
    ALOAD 3
    ASTORE 0
   L18
    GOTO L16
   L14
    ICONST_1
    ALOAD 10
    INVOKEVIRTUAL android/nfc/NdefRecord.toUri ()Landroid/net/Uri;
    INVOKESTATIC dk8.b (ZLandroid/net/Uri;)Lek8;
    ASTORE 0
    GOTO L16
   L13
    NEW java/lang/String
    DUP
    ALOAD 10
    INVOKEVIRTUAL android/nfc/NdefRecord.getType ()[B
    ALOAD 9
    INVOKESPECIAL java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
    ASTORE 4
    ALOAD 10
    INVOKEVIRTUAL android/nfc/NdefRecord.getPayload ()[B
    ASTORE 3
    NEW ek8
    DUP
    ICONST_0
    INVOKESPECIAL ek8.<init> (I)V
    ASTORE 0
    ALOAD 0
    ICONST_0
    PUTFIELD ek8.b : I
    ALOAD 0
    LDC "mime"
    PUTFIELD ek8.c : Ljava/lang/String;
    ALOAD 0
    ALOAD 4
    PUTFIELD ek8.d : Ljava/lang/String;
    ALOAD 0
    ALOAD 3
    PUTFIELD ek8.h : [B
   L19
    ... 244 more lines
```
