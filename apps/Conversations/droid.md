# Android-lite: Conversations

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 7733 classes
ctorfix: 1049 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 1 with too small a max stack
ctorfix:   gnu/inet/encoding/NFKC.class: org.objectweb.asm.MethodTooLargeException: Method too large: gnu/inet/encoding/NFKC.<clinit> ()V
ctorfix: 1052 constructors put back in 972 classes
app classes: 7949 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 564
	at org.objectweb.asm.ClassWriter.toByteArray(ClassWriter.java:512)
	at Rewrite.process(Rewrite.java:200)
	at Rewrite.main(Rewrite.java:77)
