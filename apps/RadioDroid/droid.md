# Android-lite: RadioDroid

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 13556 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 2 with too small a max stack
ctorfix:   com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.class: org.objectweb.asm.MethodTooLargeException: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<clinit> ()V
ctorfix:   com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.class: org.objectweb.asm.MethodTooLargeException: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<clinit> ()V
ctorfix: 0 constructors put back in 0 classes
app classes: 13556 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
	at org.objectweb.asm.ClassWriter.toByteArray(ClassWriter.java:512)
	at Rewrite.process(Rewrite.java:200)
	at Rewrite.main(Rewrite.java:77)
