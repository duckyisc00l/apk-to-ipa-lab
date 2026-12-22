# MobiVM read check (Soot)

28246 of 29087 classes, 126598 methods read in 1842 s: 1 MobiVM can't read (stopped at the time limit)

- yf java.lang.Object a(): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.graphics.BitmapFactory$Options doesn't have field inPreferredColorSpace : android.graphics.ColorSpace; failed to resolve in superclasses and interfacesLooking in android.graphics.BitmapFactory$Options which has fields [<android.graphics.BitmapFactory$Options: boolean inJustDecodeBounds>, <android.graphics.BitmapFactory$Options: boolean inScaled>, <android.graphics.BitmapFactory$Options: boolean inMutable>, <android.graphics.BitmapFactory$Options: boolean inDither>, <android.graphics.BitmapFactory$Options: boolean inPurgeable>, <android.graphics.BitmapFactory$Options: boolean inInputShareable>, <android.graphics.BitmapFactory$Options: boolean inPreferQualityOverSpeed>, <android.graphics.BitmapFactory$Options: boolean inPremultiplied>, <android.graphics.BitmapFactory$Options: int inSampleSize>, <android.graphics.BitmapFactory$Options: int inDensity>, <android.graphics.BitmapFactory$Options: int inTargetDensity>, <android.graphics.BitmapFactory$Options: int inScreenDensity>, <android.graphics.BitmapFactory$Options: int outWidth>, <android.graphics.BitmapFactory$Options: int outHeight>, <android.graphics.BitmapFactory$Options: android.graphics.Bitmap$Config inPreferredConfig>, <android.graphics.BitmapFactory$Options: android.graphics.Bitmap$Config outConfig>, <android.graphics.BitmapFactory$Options: android.graphics.Bitmap inBitmap>, <android.graphics.BitmapFactory$Options: java.lang.String outMimeType>, <android.graphics.BitmapFactory$Options: byte[] inTempStorage>, <android.graphics.BitmapFactory$Options: boolean mCancel>]
Looking in java.lang.Object which has fields []


### yf java.lang.Object a()

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.graphics.BitmapFactory$Options doesn't have field inPreferredColorSpace : android.graphics.ColorSpace; failed to resolve in superclasses and interfacesLooking in android.graphics.BitmapFactory$Options which has fields [<android.graphics.BitmapFactory$Options: boolean inJustDecodeBounds>, <android.graphics.BitmapFactory$Options: boolean inScaled>, <android.graphics.BitmapFactory$Options: boolean inMutable>, <android.graphics.BitmapFactory$Options: boolean inDither>, <android.graphics.BitmapFactory$Options: boolean inPurgeable>, <android.graphics.BitmapFactory$Options: boolean inInputShareable>, <android.graphics.BitmapFactory$Options: boolean inPreferQualityOverSpeed>, <android.graphics.BitmapFactory$Options: boolean inPremultiplied>, <android.graphics.BitmapFactory$Options: int inSampleSize>, <android.graphics.BitmapFactory$Options: int inDensity>, <android.graphics.BitmapFactory$Options: int inTargetDensity>, <android.graphics.BitmapFactory$Options: int inScreenDensity>, <android.graphics.BitmapFactory$Options: int outWidth>, <android.graphics.BitmapFactory$Options: int outHeight>, <android.graphics.BitmapFactory$Options: android.graphics.Bitmap$Config inPreferredConfig>, <android.graphics.BitmapFactory$Options: android.graphics.Bitmap$Config outConfig>, <android.graphics.BitmapFactory$Options: android.graphics.Bitmap inBitmap>, <android.graphics.BitmapFactory$Options: java.lang.String outMimeType>, <android.graphics.BitmapFactory$Options: byte[] inTempStorage>, <android.graphics.BitmapFactory$Options: boolean mCancel>]
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.internal.AbstractInstanceFieldRef.getField(AbstractInstanceFieldRef.java:89)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:223)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
a()Ljava/lang/Object;
    TRYCATCHBLOCK L0 L1 L2 java/lang/Exception
    TRYCATCHBLOCK L3 L4 L2 java/lang/Exception
    TRYCATCHBLOCK L5 L6 L2 java/lang/Exception
    TRYCATCHBLOCK L7 L8 L2 java/lang/Exception
    TRYCATCHBLOCK L9 L10 L11 null
    TRYCATCHBLOCK L12 L13 L13 null
    ALOAD 0
    GETFIELD yf.a : B
    ISTORE 11
    ACONST_NULL
    ASTORE 25
    ILOAD 11
    TABLESWITCH
      0: L14
      1: L15
      2: L16
      3: L17
      4: L18
      5: L19
      6: L20
      7: L21
      8: L22
      9: L23
      10: L24
      11: L25
      12: L26
      13: L27
      14: L28
      15: L29
      16: L30
      17: L31
      18: L32
      19: L33
      20: L34
      21: L35
      22: L36
      23: L37
      24: L38
      25: L39
      26: L40
      27: L41
      28: L42
      default: L43
   L43
    ALOAD 0
    GETFIELD yf.d : Ljava/lang/Object;
    CHECKCAST ny2
    ASTORE 23
    GETSTATIC ef7.a : Ljava/util/ArrayList;
    ASTORE 24
    ALOAD 23
    GETFIELD ny2.b : Lsxi;
    ALOAD 24
    INVOKEVIRTUAL sxi.setValue (Ljava/lang/Object;)V
    ALOAD 23
    GETFIELD ny2.a : Lgz;
    ALOAD 24
    INVOKEVIRTUAL gz.c (Ljava/lang/Object;)Ljava/lang/Object;
    POP
    GETSTATIC prq.a : Lprq;
    ARETURN
   L42
    ALOAD 0
    GETFIELD yf.d : Ljava/lang/Object;
    CHECKCAST pw2
    ASTORE 25
    ALOAD 25
    GETFIELD pw2.V : Lkcb;
    ASTORE 24
    ALOAD 24
    ASTORE 23
    ALOAD 24
    IFNONNULL L44
    ALOAD 25
    INVOKESTATIC vq9.q0 (Lal7;)Ltt0;
    INVOKEVIRTUAL tt0.getGraphicsContext ()Lgcb;
    INVOKEINTERFACE gcb.b ()Lkcb; (itf)
    ASTORE 23
    ALOAD 25
    ALOAD 23
    PUTFIELD pw2.V : Lkcb;
    ALOAD 23
    ARETURN
   L44
    ALOAD 23
    ARETURN
   L41
    ALOAD 0
    GETFIELD yf.d : Ljava/lang/Object;
    CHECKCAST up2
    ASTORE 26
   L0
    ALOAD 26
    INVOKEVIRTUAL up2.J0 ()Ljava/lang/String;
    ASTORE 24
   L1
    ALOAD 24
    IFNULL L45
    ALOAD 24
    ASTORE 23
   L3
    ALOAD 24
    INVOKESTATIC j5p.n1 (Ljava/lang/CharSequence;)Z
    IFEQ L46
   L4
    ACONST_NULL
    ASTORE 23
   L46
    ALOAD 23
    IFNULL L45
   L5
    GETSTATIC r19.Companion : Lq19;
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    POP
    GETSTATIC l7d.v : [[Ljava/lang/String;
    ASTORE 24
    ALOAD 23
    INVOKESTATIC gtb.V (Ljava/lang/String;)Lr19;
    ASTORE 24
   L6
    GOTO L47
   L45
    ACONST_NULL
    ASTORE 24
   L47
    ALOAD 25
    ASTORE 23
   L7
    ALOAD 24
    INSTANCEOF yp2
    IFEQ L48
    ALOAD 24
    CHECKCAST yp2
    ASTORE 23
   L8
    ALOAD 23
    ARETURN
   L2
    ASTORE 23
    GETSTATIC a0e.a : Li0e;
    ASTORE 24
    LDC "Failed to parse embedded zap intent in event "
    ALOAD 26
    GETFIELD r19.g : Ljava/lang/String;
    LDC "Bolt12ZapEvent"
    ALOAD 23
    INVOKESTATIC mt6.y (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V
    ALOAD 25
    ASTORE 23
    ALOAD 23
    ARETURN
   L48
    ALOAD 23
    ARETURN
   L40
    ALOAD 0
    GETFIELD yf.d : Ljava/lang/Object;
    CHECKCAST gl2
    ASTORE 23
    ALOAD 23
    ... 1327 more lines
```
