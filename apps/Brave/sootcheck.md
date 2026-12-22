# MobiVM read check (Soot)

28706 classes, 102604 methods read in 157 s: 1 MobiVM can't read

- rvc qvc d(android.nfc.NdefMessage): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.

### rvc qvc d(android.nfc.NdefMessage)

java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval_(AugEvalFunction.java:162)
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval(AugEvalFunction.java:41)
    at soot.jimple.toolkits.typing.fast.TypeResolver.applyAssignmentConstraints(TypeResolver.java:409)
    at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:113)
    at soot.jimple.toolkits.typing.TypeAssigner.internalTransform(TypeAssigner.java:102)

```
d(Landroid/nfc/NdefMessage;)Lqvc;
    TRYCATCHBLOCK L0 L1 L2 android/nfc/FormatException
    TRYCATCHBLOCK L0 L1 L2 java/io/UnsupportedEncodingException
    TRYCATCHBLOCK L3 L4 L5 android/nfc/FormatException
    TRYCATCHBLOCK L3 L4 L5 java/io/UnsupportedEncodingException
    TRYCATCHBLOCK L6 L7 L8 android/nfc/FormatException
    TRYCATCHBLOCK L6 L7 L8 java/io/UnsupportedEncodingException
    ALOAD 0
    INVOKEVIRTUAL android/nfc/NdefMessage.getRecords ()[Landroid/nfc/NdefRecord;
    ASTORE 10
    NEW qvc
    DUP
    INVOKESPECIAL qvc.<init> ()V
    ASTORE 7
    NEW java/util/ArrayList
    DUP
    INVOKESPECIAL java/util/ArrayList.<init> ()V
    ASTORE 6
    ICONST_0
    ISTORE 1
   L9
    ILOAD 1
    ALOAD 10
    ARRAYLENGTH
    IF_ICMPGE L10
    ALOAD 10
    ILOAD 1
    AALOAD
    ASTORE 9
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getTnf ()S
    ISTORE 2
    GETSTATIC java/nio/charset/StandardCharsets.UTF_8 : Ljava/nio/charset/Charset;
    ASTORE 8
    ILOAD 2
    IFEQ L11
    ACONST_NULL
    ASTORE 5
    ACONST_NULL
    ASTORE 0
    ACONST_NULL
    ASTORE 4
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
    IF_ICMPNE L16
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getPayload ()[B
    ASTORE 4
    NEW svc
    DUP
    INVOKESPECIAL svc.<init> ()V
    ASTORE 0
    ALOAD 0
    ICONST_0
    PUTFIELD svc.b : I
    ALOAD 0
    LDC "unknown"
    PUTFIELD svc.c : Ljava/lang/String;
    ALOAD 0
    ALOAD 4
    PUTFIELD svc.h : [B
    GOTO L17
   L15
    NEW java/lang/String
    DUP
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getType ()[B
    ALOAD 8
    INVOKESPECIAL java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
    ASTORE 11
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getPayload ()[B
    ASTORE 0
    NEW svc
    DUP
    INVOKESPECIAL svc.<init> ()V
    ASTORE 5
    ALOAD 5
    ICONST_1
    PUTFIELD svc.b : I
    ALOAD 5
    ALOAD 11
    PUTFIELD svc.c : Ljava/lang/String;
    ALOAD 5
    ALOAD 0
    PUTFIELD svc.h : [B
   L0
    NEW android/nfc/NdefMessage
    ASTORE 11
    ALOAD 11
    ALOAD 0
    INVOKESPECIAL android/nfc/NdefMessage.<init> ([B)V
    ALOAD 11
    INVOKESTATIC rvc.d (Landroid/nfc/NdefMessage;)Lqvc;
    ASTORE 0
   L1
    ALOAD 5
    ALOAD 0
    PUTFIELD svc.i : Lqvc;
    ALOAD 5
    ASTORE 0
    GOTO L17
   L14
    ICONST_1
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.toUri ()Landroid/net/Uri;
    INVOKESTATIC rvc.b (ZLandroid/net/Uri;)Lsvc;
    ASTORE 0
    GOTO L17
   L13
    NEW java/lang/String
    DUP
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getType ()[B
    ALOAD 8
    INVOKESPECIAL java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
    ASTORE 4
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getPayload ()[B
    ASTORE 5
    NEW svc
    DUP
    INVOKESPECIAL svc.<init> ()V
    ASTORE 0
    ALOAD 0
    ICONST_0
    PUTFIELD svc.b : I
    ALOAD 0
    LDC "mime"
    PUTFIELD svc.c : Ljava/lang/String;
    ALOAD 0
    ALOAD 4
    PUTFIELD svc.d : Ljava/lang/String;
    ALOAD 0
    ALOAD 5
    PUTFIELD svc.h : [B
    GOTO L17
   L12
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.getType ()[B
    GETSTATIC android/nfc/NdefRecord.RTD_URI : [B
    INVOKESTATIC java/util/Arrays.equals ([B[B)Z
    IFEQ L18
    ICONST_0
    ALOAD 9
    INVOKEVIRTUAL android/nfc/NdefRecord.toUri ()Landroid/net/Uri;
    INVOKESTATIC rvc.b (ZLandroid/net/Uri;)Lsvc;
    ASTORE 0
    GOTO L17
    ... 228 more lines
```
