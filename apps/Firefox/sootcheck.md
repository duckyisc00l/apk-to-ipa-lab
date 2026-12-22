# MobiVM read check (Soot)

42758 classes, 172794 methods read in 269 s: 3 MobiVM can't read

- io.sentry.android.core.l1 void c(io.sentry.x,jx8): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []

- qa8 void l(int,java.lang.String,byte[]): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.
- qa8$e void run(): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.

### io.sentry.android.core.l1 void c(io.sentry.x,jx8)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.internal.AbstractInstanceFieldRef.getField(AbstractInstanceFieldRef.java:89)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:725)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
c(Lio/sentry/x;Ljx8;)V
    TRYCATCHBLOCK L0 L1 L2 null
    TRYCATCHBLOCK L3 L4 L2 null
    TRYCATCHBLOCK L5 L6 L7 null
    TRYCATCHBLOCK L8 L9 L10 null
    TRYCATCHBLOCK L11 L12 L10 null
    TRYCATCHBLOCK L13 L14 L10 null
    ALOAD 1
    GETFIELD io/sentry/x.b : Lio/sentry/protocol/d;
    INVOKEVIRTUAL io/sentry/protocol/d.e ()Lio/sentry/protocol/a;
    ASTORE 6
    ALOAD 6
    ASTORE 5
    ALOAD 6
    IFNONNULL L15
    NEW io/sentry/protocol/a
    DUP
    INVOKESPECIAL io/sentry/protocol/a.<init> ()V
    ASTORE 5
   L15
    ALOAD 0
    GETFIELD io/sentry/android/core/l1.a : Landroid/content/Context;
    ASTORE 6
    ALOAD 5
    GETSTATIC io/sentry/android/core/i1.c : Lio/sentry/android/core/util/a;
    ALOAD 6
    INVOKEVIRTUAL io/sentry/android/core/util/a.a (Landroid/content/Context;)Ljava/lang/Object;
    CHECKCAST java/lang/String
    PUTFIELD io/sentry/protocol/a.e : Ljava/lang/String;
    INVOKESTATIC io/sentry/android/core/performance/m.c ()Lio/sentry/android/core/performance/m;
    ALOAD 0
    GETFIELD io/sentry/android/core/l1.c : Lio/sentry/android/core/SentryAndroidOptions;
    INVOKEVIRTUAL io/sentry/android/core/performance/m.b (Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/performance/n;
    ASTORE 6
    ALOAD 6
    INVOKEVIRTUAL io/sentry/android/core/performance/n.g ()Z
    ISTORE 4
    ACONST_NULL
    ASTORE 7
    ILOAD 4
    IFEQ L16
    ALOAD 6
    INVOKEVIRTUAL io/sentry/android/core/performance/n.e ()Lb8g;
    ASTORE 6
    ALOAD 6
    IFNONNULL L17
    ACONST_NULL
    ASTORE 6
    GOTO L18
   L17
    NEW java/util/Date
    DUP
    ALOAD 6
    GETFIELD b8g.a : J
    L2D
    LDC 1000000.0
    DDIV
    D2L
    INVOKESPECIAL java/util/Date.<init> (J)V
    ASTORE 6
   L18
    ALOAD 5
    ALOAD 6
    PUTFIELD io/sentry/protocol/a.b : Ljava/util/Date;
   L16
    ALOAD 2
    INVOKESTATIC io/sentry/util/h.d (Ljx8;)Z
    IFNE L19
    ALOAD 5
    GETFIELD io/sentry/protocol/a.w : Ljava/lang/Boolean;
    IFNONNULL L19
    GETSTATIC io/sentry/android/core/w0.e : Lio/sentry/android/core/w0;
    GETFIELD io/sentry/android/core/w0.d : Ljava/lang/Boolean;
    ASTORE 2
    ALOAD 2
    IFNULL L19
    ALOAD 5
    ALOAD 2
    INVOKEVIRTUAL java/lang/Boolean.booleanValue ()Z
    ICONST_1
    IXOR
    INVOKESTATIC java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
    PUTFIELD io/sentry/protocol/a.w : Ljava/lang/Boolean;
   L19
    ALOAD 0
    GETFIELD io/sentry/android/core/l1.a : Landroid/content/Context;
    ASTORE 2
    ALOAD 0
    GETFIELD io/sentry/android/core/l1.c : Lio/sentry/android/core/SentryAndroidOptions;
    ASTORE 9
    ALOAD 9
    INVOKEVIRTUAL io/sentry/SentryOptions.getLogger ()Lio/sentry/ILogger;
    ASTORE 6
    ALOAD 0
    GETFIELD io/sentry/android/core/l1.b : Lio/sentry/android/core/b1;
    ASTORE 8
   L0
    ALOAD 8
    INVOKEVIRTUAL java/lang/Object.getClass ()Ljava/lang/Class;
    POP
    GETSTATIC android/os/Build$VERSION.SDK_INT : I
    BIPUSH 33
    IF_ICMPLT L3
    ALOAD 2
    INVOKEVIRTUAL android/content/Context.getPackageManager ()Landroid/content/pm/PackageManager;
    ALOAD 2
    INVOKEVIRTUAL android/content/Context.getPackageName ()Ljava/lang/String;
    LDC 4096
    INVOKESTATIC io/sentry/android/core/h1.a (J)Landroid/content/pm/PackageManager$PackageInfoFlags;
    INVOKESTATIC io/sentry/android/core/f1.a (Landroid/content/pm/PackageManager;Ljava/lang/String;Landroid/content/pm/PackageManager$PackageInfoFlags;)Landroid/content/pm/PackageInfo;
    ASTORE 2
   L1
    GOTO L20
   L3
    ALOAD 2
    INVOKEVIRTUAL android/content/Context.getPackageManager ()Landroid/content/pm/PackageManager;
    ALOAD 2
    INVOKEVIRTUAL android/content/Context.getPackageName ()Ljava/lang/String;
    SIPUSH 4096
    INVOKEVIRTUAL android/content/pm/PackageManager.getPackageInfo (Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
    ASTORE 2
   L4
    GOTO L20
   L2
    ASTORE 2
    ALOAD 6
    GETSTATIC io/sentry/e0.ERROR : Lio/sentry/e0;
    LDC "Error getting package info."
    ALOAD 2
    INVOKEINTERFACE io/sentry/ILogger.b (Lio/sentry/e0;Ljava/lang/String;Ljava/lang/Throwable;)V (itf)
    ACONST_NULL
    ASTORE 2
   L20
    ALOAD 2
    IFNULL L14
    ALOAD 2
    ALOAD 8
    INVOKESTATIC io/sentry/android/core/i1.d (Landroid/content/pm/PackageInfo;Lio/sentry/android/core/b1;)Ljava/lang/String;
    ASTORE 6
    ALOAD 1
    GETFIELD io/sentry/x.x : Ljava/lang/String;
    IFNONNULL L21
    ALOAD 1
    ALOAD 6
    PUTFIELD io/sentry/x.x : Ljava/lang/String;
   L21
    ALOAD 0
    GETFIELD io/sentry/android/core/l1.d : Ljava/util/concurrent/Future;
    ASTORE 6
    ALOAD 6
    IFNULL L22
   L5
    ALOAD 6
    INVOKEINTERFACE java/util/concurrent/Future.get ()Ljava/lang/Object; (itf)
    CHECKCAST io/sentry/android/core/o1
    ASTORE 6
   L6
    GOTO L23
   L7
    ASTORE 6
    ALOAD 9
    ... 131 more lines
```

### qa8 void l(int,java.lang.String,byte[])

java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval_(AugEvalFunction.java:162)
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval(AugEvalFunction.java:41)
    at soot.jimple.toolkits.typing.fast.TypeResolver.applyAssignmentConstraints(TypeResolver.java:409)
    at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:113)
    at soot.jimple.toolkits.typing.TypeAssigner.internalTransform(TypeAssigner.java:102)

```
l(ILjava/lang/String;[B)V
    TRYCATCHBLOCK L0 L1 L2 null
    TRYCATCHBLOCK L3 L4 L2 null
    TRYCATCHBLOCK L5 L6 L2 null
    TRYCATCHBLOCK L7 L8 L2 null
    TRYCATCHBLOCK L9 L10 L2 null
    TRYCATCHBLOCK L11 L12 L13 android/media/NotProvisionedException
    TRYCATCHBLOCK L11 L12 L13 android/media/DeniedByServerException
    TRYCATCHBLOCK L11 L12 L13 java/lang/IllegalStateException
    TRYCATCHBLOCK L11 L12 L2 null
    TRYCATCHBLOCK L14 L15 L13 android/media/NotProvisionedException
    TRYCATCHBLOCK L14 L15 L13 android/media/DeniedByServerException
    TRYCATCHBLOCK L14 L15 L13 java/lang/IllegalStateException
    TRYCATCHBLOCK L14 L15 L2 null
    TRYCATCHBLOCK L16 L17 L2 null
    TRYCATCHBLOCK L18 L19 L20 android/os/RemoteException
    TRYCATCHBLOCK L18 L19 L2 null
    TRYCATCHBLOCK L21 L22 L2 null
    TRYCATCHBLOCK L22 L23 L2 null
    TRYCATCHBLOCK L24 L25 L2 null
    ALOAD 0
    MONITORENTER
   L0
    ALOAD 0
    GETFIELD qa8.n : Landroid/media/MediaDrm;
    IFNONNULL L3
    ALOAD 0
    ILOAD 1
    LDC "MediaDrm instance doesn't exist !!"
    INVOKEVIRTUAL qa8.f (ILjava/lang/String;)V
   L1
    ALOAD 0
    MONITOREXIT
    RETURN
   L3
    ALOAD 2
    GETSTATIC qa8.p : Ljava/nio/charset/Charset;
    INVOKEVIRTUAL java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
    INVOKESTATIC java/nio/ByteBuffer.wrap ([B)Ljava/nio/ByteBuffer;
    ASTORE 2
    ALOAD 0
    GETFIELD qa8.f : Ljava/nio/ByteBuffer;
    ASTORE 6
   L4
    ICONST_0
    ISTORE 5
    ILOAD 5
    ISTORE 4
    ALOAD 6
    IFNULL L26
    ILOAD 5
    ISTORE 4
    ALOAD 2
    IFNULL L26
    ILOAD 5
    ISTORE 4
   L5
    ALOAD 2
    ALOAD 6
    INVOKEVIRTUAL java/nio/ByteBuffer.equals (Ljava/lang/Object;)Z
    IFNE L26
   L6
    ILOAD 5
    ISTORE 4
   L7
    ALOAD 0
    GETFIELD qa8.h : Ljava/util/HashSet;
    ALOAD 2
    INVOKEVIRTUAL java/util/HashSet.contains (Ljava/lang/Object;)Z
    IFEQ L26
   L8
    ICONST_1
    ISTORE 4
   L26
    ILOAD 4
    IFNE L11
   L9
    ALOAD 0
    ILOAD 1
    LDC "Invalid session during updateSession."
    INVOKEVIRTUAL qa8.f (ILjava/lang/String;)V
   L10
    ALOAD 0
    MONITOREXIT
    RETURN
   L11
    ALOAD 0
    GETFIELD qa8.n : Landroid/media/MediaDrm;
    ALOAD 2
    INVOKEVIRTUAL java/nio/ByteBuffer.array ()[B
    ALOAD 3
    INVOKEVIRTUAL android/media/MediaDrm.provideKeyResponse ([B[B)[B
    POP
    ALOAD 2
    INVOKEVIRTUAL java/nio/ByteBuffer.array ()[B
    ASTORE 6
    ALOAD 0
    GETFIELD qa8.l : Lorg/mozilla/gecko/media/m$a;
    ASTORE 3
   L12
    ALOAD 3
    IFNULL L15
   L14
    ALOAD 3
    ILOAD 1
    ALOAD 6
    INVOKEVIRTUAL org/mozilla/gecko/media/m$a.b (I[B)V
   L15
    ALOAD 0
    MONITOREXIT
    RETURN
   L13
    ASTORE 3
   L16
    ALOAD 2
    INVOKEVIRTUAL java/nio/ByteBuffer.array ()[B
    ASTORE 3
    ALOAD 0
    GETFIELD qa8.l : Lorg/mozilla/gecko/media/m$a;
    ASTORE 2
   L17
    ALOAD 2
    IFNULL L22
   L18
    ALOAD 2
    GETFIELD org/mozilla/gecko/media/m$a.a : Lorg/mozilla/gecko/media/i;
    ALOAD 3
    LDC "Got exception during updateSession."
    INVOKEINTERFACE org/mozilla/gecko/media/i.onSessionError ([BLjava/lang/String;)V (itf)
   L19
    GOTO L22
   L20
    ASTORE 2
   L21
    LDC "RemoteDrmBridgeStub"
    LDC "Exception ! Dead recipient !!"
    ALOAD 2
    INVOKESTATIC android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    POP
   L22
    ALOAD 0
    ILOAD 1
    LDC "Got exception during updateSession."
    INVOKEVIRTUAL qa8.f (ILjava/lang/String;)V
    ALOAD 0
    INVOKEVIRTUAL qa8.h ()V
   L23
    ALOAD 0
    MONITOREXIT
    RETURN
   L24
    ALOAD 0
    MONITOREXIT
   L25
    ALOAD 2
    ATHROW
   L2
    ASTORE 2
    GOTO L24
    MAXSTACK = 3
    MAXLOCALS = 7
```

### qa8$e void run()

java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval_(AugEvalFunction.java:162)
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval(AugEvalFunction.java:41)
    at soot.jimple.toolkits.typing.fast.TypeResolver.applyAssignmentConstraints(TypeResolver.java:409)
    at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:113)
    at soot.jimple.toolkits.typing.TypeAssigner.internalTransform(TypeAssigner.java:102)

```
run()V
    TRYCATCHBLOCK L0 L1 L2 java/io/IOException
    TRYCATCHBLOCK L0 L1 L3 java/net/URISyntaxException
    TRYCATCHBLOCK L0 L1 L4 null
    TRYCATCHBLOCK L1 L5 L6 java/io/IOException
    TRYCATCHBLOCK L1 L5 L7 java/net/URISyntaxException
    TRYCATCHBLOCK L1 L5 L8 null
    TRYCATCHBLOCK L9 L10 L11 java/io/IOException
    TRYCATCHBLOCK L9 L10 L12 java/net/URISyntaxException
    TRYCATCHBLOCK L9 L10 L13 null
    TRYCATCHBLOCK L14 L15 L11 java/io/IOException
    TRYCATCHBLOCK L14 L15 L12 java/net/URISyntaxException
    TRYCATCHBLOCK L14 L15 L13 null
    TRYCATCHBLOCK L16 L17 L11 java/io/IOException
    TRYCATCHBLOCK L16 L17 L12 java/net/URISyntaxException
    TRYCATCHBLOCK L16 L17 L13 null
    TRYCATCHBLOCK L18 L19 L11 java/io/IOException
    TRYCATCHBLOCK L18 L19 L12 java/net/URISyntaxException
    TRYCATCHBLOCK L18 L19 L13 null
    TRYCATCHBLOCK L20 L21 L11 java/io/IOException
    TRYCATCHBLOCK L20 L21 L12 java/net/URISyntaxException
    TRYCATCHBLOCK L20 L21 L13 null
    TRYCATCHBLOCK L22 L23 L11 java/io/IOException
    TRYCATCHBLOCK L22 L23 L12 java/net/URISyntaxException
    TRYCATCHBLOCK L22 L23 L13 null
    TRYCATCHBLOCK L24 L25 L11 java/io/IOException
    TRYCATCHBLOCK L24 L25 L12 java/net/URISyntaxException
    TRYCATCHBLOCK L24 L25 L13 null
    TRYCATCHBLOCK L26 L27 L11 java/io/IOException
    TRYCATCHBLOCK L26 L27 L12 java/net/URISyntaxException
    TRYCATCHBLOCK L26 L27 L13 null
    TRYCATCHBLOCK L28 L29 L13 null
    TRYCATCHBLOCK L30 L31 L13 null
    TRYCATCHBLOCK L32 L33 L34 java/io/IOException
    TRYCATCHBLOCK L35 L36 L37 null
    TRYCATCHBLOCK L38 L39 L37 null
    TRYCATCHBLOCK L40 L41 L42 android/media/DeniedByServerException
    TRYCATCHBLOCK L40 L41 L42 java/lang/IllegalStateException
    TRYCATCHBLOCK L40 L41 L37 null
    TRYCATCHBLOCK L41 L43 L37 null
    TRYCATCHBLOCK L44 L45 L37 null
    TRYCATCHBLOCK L45 L46 L37 null
    TRYCATCHBLOCK L46 L47 L37 null
    TRYCATCHBLOCK L48 L49 L37 null
    TRYCATCHBLOCK L50 L51 L37 null
    TRYCATCHBLOCK L52 L53 L37 null
    TRYCATCHBLOCK L54 L55 L37 null
    TRYCATCHBLOCK L56 L57 L58 java/io/IOException
    ALOAD 0
    GETFIELD qa8$e.e : Z
    IFNE L53
    ACONST_NULL
    ASTORE 5
   L0
    NEW java/net/URI
    ASTORE 3
    NEW java/lang/StringBuilder
    ASTORE 6
    ALOAD 6
    INVOKESPECIAL java/lang/StringBuilder.<init> ()V
    ALOAD 6
    ALOAD 0
    GETFIELD qa8$e.b : Ljava/lang/String;
    INVOKEVIRTUAL java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
    POP
    ALOAD 6
    LDC "&signedRequest="
    INVOKEVIRTUAL java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
    POP
    NEW java/lang/String
    ASTORE 4
    ALOAD 4
    ALOAD 0
    GETFIELD qa8$e.c : [B
    INVOKESPECIAL java/lang/String.<init> ([B)V
    ALOAD 6
    ALOAD 4
    LDC "UTF-8"
    INVOKESTATIC java/net/URLEncoder.encode (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    INVOKEVIRTUAL java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
    POP
    ALOAD 3
    ALOAD 6
    INVOKEVIRTUAL java/lang/StringBuilder.toString ()Ljava/lang/String;
    INVOKESPECIAL java/net/URI.<init> (Ljava/lang/String;)V
    ALOAD 3
    INVOKESTATIC wie.b (Ljava/net/URI;)Ljava/net/URLConnection;
    CHECKCAST java/net/HttpURLConnection
    ASTORE 3
   L1
    ALOAD 3
    LDC "POST"
    INVOKEVIRTUAL java/net/HttpURLConnection.setRequestMethod (Ljava/lang/String;)V
    ALOAD 3
    LDC "Accept"
    LDC "*/*"
    INVOKEVIRTUAL java/net/URLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
    ALOAD 3
    LDC "User-Agent"
    LDC "Widevine CDM v1.0"
    INVOKEVIRTUAL java/net/URLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
    ALOAD 3
    LDC "Content-Type"
    LDC "application/json"
    INVOKEVIRTUAL java/net/URLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
    ALOAD 3
    INVOKEVIRTUAL java/net/URLConnection.connect ()V
    ALOAD 3
    INVOKEVIRTUAL java/net/HttpURLConnection.getResponseCode ()I
    SIPUSH 200
    IF_ICMPNE L59
    NEW java/io/BufferedReader
    ASTORE 5
    NEW java/io/InputStreamReader
    ASTORE 4
    ALOAD 4
    ALOAD 3
    INVOKEVIRTUAL java/net/URLConnection.getInputStream ()Ljava/io/InputStream;
    GETSTATIC qa8.p : Ljava/nio/charset/Charset;
    INVOKESPECIAL java/io/InputStreamReader.<init> (Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
    ALOAD 5
    ALOAD 4
    INVOKESPECIAL java/io/BufferedReader.<init> (Ljava/io/Reader;)V
   L5
    ALOAD 3
    ASTORE 6
    ALOAD 5
    ASTORE 4
   L9
    NEW java/lang/StringBuffer
    ASTORE 7
   L10
    ALOAD 3
    ASTORE 6
    ALOAD 5
    ASTORE 4
   L14
    ALOAD 7
    INVOKESPECIAL java/lang/StringBuffer.<init> ()V
   L15
    ALOAD 3
    ASTORE 6
    ALOAD 5
    ASTORE 4
   L16
    ALOAD 5
    INVOKEVIRTUAL java/io/BufferedReader.readLine ()Ljava/lang/String;
    ASTORE 8
   L17
    ALOAD 8
    IFNULL L60
    ALOAD 3
    ASTORE 6
    ALOAD 5
    ASTORE 4
   L18
    ALOAD 7
    ALOAD 8
    INVOKEVIRTUAL java/lang/StringBuffer.append (Ljava/lang/String;)Ljava/lang/StringBuffer;
    POP
   L19
    ... 313 more lines
```
