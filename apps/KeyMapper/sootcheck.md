# MobiVM read check (Soot)

11370 classes, 63160 methods read in 53 s: 2 MobiVM can't read

- android.hardware.input.IInputManager$Stub boolean onTransact(int,android.os.Parcel,android.os.Parcel,int): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.view.InputEvent doesn't have field CREATOR : android.os.Parcelable$Creator; failed to resolve in superclasses and interfacesLooking in android.view.InputEvent which has fields []
Looking in android.os.Parcelable which has fields [<android.os.Parcelable: int PARCELABLE_WRITE_RETURN_VALUE>, <android.os.Parcelable: int CONTENTS_FILE_DESCRIPTOR>]
Looking in java.lang.Object which has fields []

- io.github.sds100.keymapper.sysbridge.ISystemBridge$Stub boolean onTransact(int,android.os.Parcel,android.os.Parcel,int): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.view.InputEvent doesn't have field CREATOR : android.os.Parcelable$Creator; failed to resolve in superclasses and interfacesLooking in android.view.InputEvent which has fields []
Looking in android.os.Parcelable which has fields [<android.os.Parcelable: int PARCELABLE_WRITE_RETURN_VALUE>, <android.os.Parcelable: int CONTENTS_FILE_DESCRIPTOR>]
Looking in java.lang.Object which has fields []


### android.hardware.input.IInputManager$Stub boolean onTransact(int,android.os.Parcel,android.os.Parcel,int)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.view.InputEvent doesn't have field CREATOR : android.os.Parcelable$Creator; failed to resolve in superclasses and interfacesLooking in android.view.InputEvent which has fields []
Looking in android.os.Parcelable which has fields [<android.os.Parcelable: int PARCELABLE_WRITE_RETURN_VALUE>, <android.os.Parcelable: int CONTENTS_FILE_DESCRIPTOR>]
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.StaticFieldRef.getField(StaticFieldRef.java:74)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:734)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    ILOAD 1
    ICONST_1
    IF_ICMPLT L0
    ILOAD 1
    LDC 16777215
    IF_ICMPGT L0
    ALOAD 2
    LDC "android.hardware.input.IInputManager"
    INVOKEVIRTUAL android/os/Parcel.enforceInterface (Ljava/lang/String;)V
   L0
    ILOAD 1
    LDC 1598968902
    IF_ICMPNE L1
    ALOAD 3
    LDC "android.hardware.input.IInputManager"
    INVOKEVIRTUAL android/os/Parcel.writeString (Ljava/lang/String;)V
    ICONST_1
    IRETURN
   L1
    ILOAD 1
    ICONST_1
    IF_ICMPEQ L2
    ILOAD 1
    ICONST_2
    IF_ICMPEQ L3
    ALOAD 0
    ILOAD 1
    ALOAD 2
    ALOAD 3
    ILOAD 4
    INVOKESPECIAL android/os/Binder.onTransact (ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    IRETURN
   L3
    ALOAD 0
    ALOAD 2
    INVOKEVIRTUAL android/os/Parcel.readInt ()I
    INVOKEINTERFACE android/hardware/input/IInputManager.getInputDevice (I)Landroid/view/InputDevice; (itf)
    ASTORE 2
    ALOAD 3
    INVOKEVIRTUAL android/os/Parcel.writeNoException ()V
    ALOAD 3
    ALOAD 2
    ICONST_1
    INVOKESTATIC android/hardware/input/IInputManager$_Parcel.b (Landroid/os/Parcel;Landroid/os/Parcelable;I)V
    ICONST_1
    IRETURN
   L2
    ALOAD 0
    ALOAD 2
    GETSTATIC android/view/InputEvent.CREATOR : Landroid/os/Parcelable$Creator;
    INVOKESTATIC android/hardware/input/IInputManager$_Parcel.a (Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;
    CHECKCAST android/view/InputEvent
    ALOAD 2
    INVOKEVIRTUAL android/os/Parcel.readInt ()I
    INVOKEINTERFACE android/hardware/input/IInputManager.injectInputEvent (Landroid/view/InputEvent;I)Z (itf)
    ISTORE 1
    ALOAD 3
    INVOKEVIRTUAL android/os/Parcel.writeNoException ()V
    ALOAD 3
    ILOAD 1
    INVOKEVIRTUAL android/os/Parcel.writeInt (I)V
    ICONST_1
    IRETURN
    MAXSTACK = 5
    MAXLOCALS = 5
```

### io.github.sds100.keymapper.sysbridge.ISystemBridge$Stub boolean onTransact(int,android.os.Parcel,android.os.Parcel,int)

soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.view.InputEvent doesn't have field CREATOR : android.os.Parcelable$Creator; failed to resolve in superclasses and interfacesLooking in android.view.InputEvent which has fields []
Looking in android.os.Parcelable which has fields [<android.os.Parcelable: int PARCELABLE_WRITE_RETURN_VALUE>, <android.os.Parcelable: int CONTENTS_FILE_DESCRIPTOR>]
Looking in java.lang.Object which has fields []

    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:116)
    at soot.AbstractSootFieldRef.resolve(AbstractSootFieldRef.java:75)
    at soot.jimple.StaticFieldRef.getField(StaticFieldRef.java:74)
    at soot.jimple.toolkits.typing.integer.ConstraintCollector.caseAssignStmt(ConstraintCollector.java:734)
    at soot.jimple.internal.JAssignStmt.apply(JAssignStmt.java:220)

```
onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    ILOAD 1
    ICONST_1
    IF_ICMPLT L0
    ILOAD 1
    LDC 16777215
    IF_ICMPGT L0
    ALOAD 2
    LDC "io.github.sds100.keymapper.sysbridge.ISystemBridge"
    INVOKEVIRTUAL android/os/Parcel.enforceInterface (Ljava/lang/String;)V
   L0
    ILOAD 1
    LDC 1598968902
    IF_ICMPNE L1
    ALOAD 3
    LDC "io.github.sds100.keymapper.sysbridge.ISystemBridge"
    INVOKEVIRTUAL android/os/Parcel.writeString (Ljava/lang/String;)V
    ICONST_1
    IRETURN
   L1
    ILOAD 1
    ICONST_2
    IF_ICMPEQ L2
    ICONST_0
    ISTORE 8
    ICONST_0
    ISTORE 7
    ICONST_0
    ISTORE 13
    ICONST_0
    ISTORE 12
    ICONST_0
    ISTORE 10
    ICONST_0
    ISTORE 9
    ICONST_0
    ISTORE 11
    ILOAD 1
    TABLESWITCH
      6: L3
      7: L4
      8: L5
      9: L6
      10: L7
      11: L8
      12: L9
      13: L10
      14: L11
      15: L12
      16: L13
      17: L14
      18: L15
      19: L16
      20: L17
      21: L18
      22: L19
      23: L20
      24: L21
      25: L22
      26: L23
      27: L24
      28: L25
      29: L26
      30: L27
      31: L28
      default: L29
   L29
    ILOAD 1
    TABLESWITCH
      16777112: L30
      16777113: L31
      16777114: L32
      16777115: L33
      default: L34
   L34
    ALOAD 0
    ILOAD 1
    ALOAD 2
    ALOAD 3
    ILOAD 4
    INVOKESPECIAL android/os/Binder.onTransact (ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    IRETURN
   L33
    ALOAD 0
    INVOKEINTERFACE io/github/sds100/keymapper/sysbridge/ISystemBridge.destroy ()V (itf)
    ALOAD 3
    INVOKEVIRTUAL android/os/Parcel.writeNoException ()V
    ICONST_1
    IRETURN
   L32
    ALOAD 0
    INVOKEINTERFACE io/github/sds100/keymapper/sysbridge/ISystemBridge.getProcessUid ()I (itf)
    ISTORE 1
    ALOAD 3
    INVOKEVIRTUAL android/os/Parcel.writeNoException ()V
    ALOAD 3
    ILOAD 1
    INVOKEVIRTUAL android/os/Parcel.writeInt (I)V
    ICONST_1
    IRETURN
   L31
    ALOAD 0
    INVOKEINTERFACE io/github/sds100/keymapper/sysbridge/ISystemBridge.getVersionCode ()I (itf)
    ISTORE 1
    ALOAD 3
    INVOKEVIRTUAL android/os/Parcel.writeNoException ()V
    ALOAD 3
    ILOAD 1
    INVOKEVIRTUAL android/os/Parcel.writeInt (I)V
    ICONST_1
    IRETURN
   L30
    ALOAD 0
    ALOAD 2
    INVOKEVIRTUAL android/os/Parcel.readString ()Ljava/lang/String;
    ALOAD 2
    INVOKEVIRTUAL android/os/Parcel.readLong ()J
    INVOKEINTERFACE io/github/sds100/keymapper/sysbridge/ISystemBridge.executeCommand (Ljava/lang/String;J)Lio/github/sds100/keymapper/common/models/ShellResult; (itf)
    ASTORE 2
    ALOAD 3
    INVOKEVIRTUAL android/os/Parcel.writeNoException ()V
    ALOAD 3
    ALOAD 2
    ICONST_1
    INVOKESTATIC io/github/sds100/keymapper/sysbridge/ISystemBridge$_Parcel.b (Landroid/os/Parcel;Landroid/os/Parcelable;I)V
    ICONST_1
    IRETURN
   L28
    ALOAD 0
    ALOAD 2
    INVOKEVIRTUAL android/os/Parcel.readString ()Ljava/lang/String;
    ALOAD 2
    INVOKEVIRTUAL android/os/Parcel.readString ()Ljava/lang/String;
    ALOAD 2
    INVOKEVIRTUAL android/os/Parcel.readString ()Ljava/lang/String;
    INVOKEINTERFACE io/github/sds100/keymapper/sysbridge/ISystemBridge.putSetting (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z (itf)
    ISTORE 1
    ALOAD 3
    INVOKEVIRTUAL android/os/Parcel.writeNoException ()V
    ALOAD 3
    ILOAD 1
    INVOKEVIRTUAL android/os/Parcel.writeInt (I)V
    ICONST_1
    IRETURN
   L27
    ALOAD 0
    INVOKEINTERFACE io/github/sds100/keymapper/sysbridge/ISystemBridge.shutdownDevice ()V (itf)
    ALOAD 3
    INVOKEVIRTUAL android/os/Parcel.writeNoException ()V
    ICONST_1
    IRETURN
   L26
    ALOAD 0
    INVOKEINTERFACE io/github/sds100/keymapper/sysbridge/ISystemBridge.rebootDevice ()V (itf)
    ALOAD 3
    INVOKEVIRTUAL android/os/Parcel.writeNoException ()V
    ICONST_1
    IRETURN
   L25
    ILOAD 11
    ISTORE 7
    ... 344 more lines
```
