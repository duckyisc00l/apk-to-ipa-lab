# MobiVM read check (Soot)

14199 classes, 98581 methods read in 220 s: 2 MobiVM can't read

- com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial$Icon void <clinit>(): java.lang.OutOfMemoryError: Java heap space
- com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial$Icon2 void <clinit>(): java.lang.OutOfMemoryError: Java heap space

## Slow to read (over 10 s each; as slow in the iPhone build)

- com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial$Icon void <clinit>(): 73 s
- com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial$Icon2 void <clinit>(): 69 s

### com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial$Icon void <clinit>()

java.lang.OutOfMemoryError: Java heap space
    at java.base/java.util.HashMap.newNode(HashMap.java:1901)
    at java.base/java.util.HashMap.putVal(HashMap.java:629)
    at java.base/java.util.HashMap.put(HashMap.java:610)
    at java.base/java.util.HashSet.add(HashSet.java:221)
    at soot.toolkits.scalar.SmartLocalDefs$LocalDefsAnalysis.copy(SmartLocalDefs.java:200)

```
<clinit>()V
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_ab_testing"
    ICONST_0
    LDC 63597
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 1534
    ALOAD 1534
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_ab_testing : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_access_point"
    ICONST_1
    LDC 63600
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 120
    ALOAD 120
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_access_point : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_access_point_network"
    ICONST_2
    LDC 63599
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 148
    ALOAD 148
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_access_point_network : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_access_point_network_off"
    ICONST_3
    LDC 63598
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 1424
    ALOAD 1424
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_access_point_network_off : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account"
    ICONST_4
    LDC 63679
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 480
    ALOAD 480
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_alert"
    ICONST_5
    LDC 63602
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 154
    ALOAD 154
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_alert : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_alert_outline"
    BIPUSH 6
    LDC 63601
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 1664
    ALOAD 1664
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_alert_outline : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_arrow_left"
    BIPUSH 7
    LDC 63604
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 1871
    ALOAD 1871
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_arrow_left : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_arrow_left_outline"
    BIPUSH 8
    LDC 63603
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 1983
    ALOAD 1983
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_arrow_left_outline : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_arrow_right"
    BIPUSH 9
    LDC 63606
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 1996
    ALOAD 1996
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_arrow_right : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_arrow_right_outline"
    BIPUSH 10
    LDC 63605
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 766
    ALOAD 766
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_arrow_right_outline : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_badge"
    BIPUSH 11
    LDC 63612
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 823
    ALOAD 823
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_badge : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_badge_alert"
    BIPUSH 12
    LDC 63608
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 8
    ALOAD 8
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_badge_alert : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_badge_alert_outline"
    BIPUSH 13
    LDC 63607
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 831
    ALOAD 831
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_badge_alert_outline : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_badge_horizontal"
    BIPUSH 14
    LDC 63610
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 1697
    ALOAD 1697
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_badge_horizontal : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_badge_horizontal_outline"
    BIPUSH 15
    LDC 63609
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 2239
    ALOAD 2239
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_badge_horizontal_outline : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_badge_outline"
    BIPUSH 16
    LDC 63611
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 686
    ALOAD 686
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_account_badge_outline : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
    DUP
    LDC "cmd_account_box"
    BIPUSH 17
    LDC 63616
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
    ASTORE 1340
    ... 31646 more lines
```

### com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial$Icon2 void <clinit>()

java.lang.OutOfMemoryError: Java heap space
    at java.base/java.util.HashMap.resize(HashMap.java:702)
    at java.base/java.util.HashMap.putVal(HashMap.java:661)
    at java.base/java.util.HashMap.put(HashMap.java:610)
    at java.base/java.util.HashSet.add(HashSet.java:221)
    at soot.toolkits.scalar.SmartLocalDefs$LocalDefsAnalysis.flowThrough(SmartLocalDefs.java:175)

```
<clinit>()V
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hackernews"
    ICONST_0
    LDC 63595
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 1239
    ALOAD 1239
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hackernews : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hail"
    ICONST_1
    LDC 63596
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 2287
    ALOAD 2287
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hail : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hair_dryer"
    ICONST_2
    LDC 60813
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 969
    ALOAD 969
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hair_dryer : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hair_dryer_outline"
    ICONST_3
    LDC 60812
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 3
    ALOAD 3
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hair_dryer_outline : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_halloween"
    ICONST_4
    LDC 60814
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 1728
    ALOAD 1728
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_halloween : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hamburger"
    ICONST_5
    LDC 60815
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 1674
    ALOAD 1674
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hamburger : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hammer"
    BIPUSH 6
    LDC 60816
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 477
    ALOAD 477
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hammer : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hand"
    BIPUSH 7
    LDC 60828
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 1945
    ALOAD 1945
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hand : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hand_heart"
    BIPUSH 8
    LDC 60817
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 1247
    ALOAD 1247
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hand_heart : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hand_left"
    BIPUSH 9
    LDC 60818
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 372
    ALOAD 372
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hand_left : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hand_okay"
    BIPUSH 10
    LDC 60819
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 458
    ALOAD 458
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hand_okay : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hand_peace"
    BIPUSH 11
    LDC 60821
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 1264
    ALOAD 1264
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hand_peace : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hand_peace_variant"
    BIPUSH 12
    LDC 60820
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 724
    ALOAD 724
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hand_peace_variant : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hand_pointing_down"
    BIPUSH 13
    LDC 60822
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 742
    ALOAD 742
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hand_pointing_down : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hand_pointing_left"
    BIPUSH 14
    LDC 60823
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 204
    ALOAD 204
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hand_pointing_left : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hand_pointing_right"
    BIPUSH 15
    LDC 60824
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 666
    ALOAD 666
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hand_pointing_right : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hand_pointing_up"
    BIPUSH 16
    LDC 60825
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 2034
    ALOAD 2034
    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hand_pointing_up : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
    DUP
    LDC "cmd_hand_right"
    BIPUSH 17
    LDC 60826
    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
    ASTORE 1026
    ... 30957 more lines
```
