# MobiVM read check (Soot)

35268 classes, 127855 methods read in 164 s: 1 MobiVM can't read

- org.mozilla.gecko.media.GeckoMediaDrmBridge void updateSession(int,java.lang.String,byte[]): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.

### org.mozilla.gecko.media.GeckoMediaDrmBridge void updateSession(int,java.lang.String,byte[])

java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval_(AugEvalFunction.java:162)
    at soot.jimple.toolkits.typing.fast.AugEvalFunction.eval(AugEvalFunction.java:41)
    at soot.jimple.toolkits.typing.fast.TypeResolver.applyAssignmentConstraints(TypeResolver.java:409)
    at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:113)
    at soot.jimple.toolkits.typing.TypeAssigner.internalTransform(TypeAssigner.java:102)

```
updateSession(ILjava/lang/String;[B)V
    TRYCATCHBLOCK L0 L1 L2 android/media/NotProvisionedException
    TRYCATCHBLOCK L0 L1 L2 android/media/DeniedByServerException
    TRYCATCHBLOCK L0 L1 L2 java/lang/IllegalStateException
    TRYCATCHBLOCK L3 L4 L2 android/media/NotProvisionedException
    TRYCATCHBLOCK L3 L4 L2 android/media/DeniedByServerException
    TRYCATCHBLOCK L3 L4 L2 java/lang/IllegalStateException
    ALOAD 0
    GETFIELD org/mozilla/gecko/media/GeckoMediaDrmBridge.mDrm : Landroid/media/MediaDrm;
    IFNONNULL L5
    ALOAD 0
    ILOAD 1
    LDC "MediaDrm instance doesn't exist !!"
    INVOKEVIRTUAL org/mozilla/gecko/media/GeckoMediaDrmBridge.onRejectPromise (ILjava/lang/String;)V
    RETURN
   L5
    ALOAD 2
    GETSTATIC org/mozilla/gecko/media/GeckoMediaDrmBridge.UTF_8 : Ljava/nio/charset/Charset;
    INVOKEVIRTUAL java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
    INVOKESTATIC java/nio/ByteBuffer.wrap ([B)Ljava/nio/ByteBuffer;
    ASTORE 2
    ALOAD 0
    GETFIELD org/mozilla/gecko/media/GeckoMediaDrmBridge.mCryptoSessionId : Ljava/nio/ByteBuffer;
    ASTORE 4
    ALOAD 4
    IFNONNULL L6
    GOTO L7
   L6
    ALOAD 2
    IFNONNULL L8
    GOTO L7
   L8
    ALOAD 2
    ALOAD 4
    INVOKEVIRTUAL java/nio/ByteBuffer.equals (Ljava/lang/Object;)Z
    IFNE L7
    ALOAD 0
    GETFIELD org/mozilla/gecko/media/GeckoMediaDrmBridge.mSessionIds : Ljava/util/HashSet;
    ALOAD 2
    INVOKEVIRTUAL java/util/HashSet.contains (Ljava/lang/Object;)Z
    IFEQ L7
   L0
    ALOAD 0
    GETFIELD org/mozilla/gecko/media/GeckoMediaDrmBridge.mDrm : Landroid/media/MediaDrm;
    ALOAD 2
    INVOKEVIRTUAL java/nio/ByteBuffer.array ()[B
    ALOAD 3
    INVOKEVIRTUAL android/media/MediaDrm.provideKeyResponse ([B[B)[B
    POP
    ALOAD 2
    INVOKEVIRTUAL java/nio/ByteBuffer.array ()[B
    ASTORE 3
    ALOAD 0
    GETFIELD org/mozilla/gecko/media/GeckoMediaDrmBridge.mCallbacks : Lorg/mozilla/gecko/media/RemoteMediaDrmBridgeStub$Callbacks;
    ASTORE 4
   L1
    ALOAD 4
    IFNULL L4
   L3
    ALOAD 4
    ILOAD 1
    ALOAD 3
    INVOKEVIRTUAL org/mozilla/gecko/media/RemoteMediaDrmBridgeStub$Callbacks.onSessionUpdated (I[B)V
   L4
    RETURN
   L2
    ASTORE 3
    ALOAD 2
    INVOKEVIRTUAL java/nio/ByteBuffer.array ()[B
    ASTORE 2
    ALOAD 0
    GETFIELD org/mozilla/gecko/media/GeckoMediaDrmBridge.mCallbacks : Lorg/mozilla/gecko/media/RemoteMediaDrmBridgeStub$Callbacks;
    ASTORE 3
    ALOAD 3
    IFNULL L9
    ALOAD 3
    ALOAD 2
    LDC "Got exception during updateSession."
    INVOKEVIRTUAL org/mozilla/gecko/media/RemoteMediaDrmBridgeStub$Callbacks.onSessionError ([BLjava/lang/String;)V
   L9
    ALOAD 0
    ILOAD 1
    LDC "Got exception during updateSession."
    INVOKEVIRTUAL org/mozilla/gecko/media/GeckoMediaDrmBridge.onRejectPromise (ILjava/lang/String;)V
    ALOAD 0
    INVOKEVIRTUAL org/mozilla/gecko/media/GeckoMediaDrmBridge.release ()V
    RETURN
   L7
    ALOAD 0
    ILOAD 1
    LDC "Invalid session during updateSession."
    INVOKEVIRTUAL org/mozilla/gecko/media/GeckoMediaDrmBridge.onRejectPromise (ILjava/lang/String;)V
    RETURN
    MAXSTACK = 3
    MAXLOCALS = 5
```
