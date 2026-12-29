# Bytecode check

verify: 2 of 98581 app methods have code the JVM cannot map (see verify.md)

- 2 × Insufficient maximum stack size.

### com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<clinit>()V

Error at instruction 0: Insufficient maximum stack size. (instruction 0; declared stack 0, locals 2392)

```
>>0    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
  1    DUP
  2    LDC "cmd_hackernews"
  3    ICONST_0
  4    LDC 63595
  5    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
  6    ASTORE 1239
  7    ALOAD 1239
  8    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hackernews : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
  9    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
  10    DUP
  11    LDC "cmd_hail"
  12    ICONST_1
  13    LDC 63596
  14    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
  15    ASTORE 2287
  16    ALOAD 2287
  17    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hail : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
  18    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
  19    DUP
  20    LDC "cmd_hair_dryer"
  21    ICONST_2
  22    LDC 60813
  23    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
  24    ASTORE 969
  25    ALOAD 969
  26    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hair_dryer : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
  27    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
  28    DUP
  29    LDC "cmd_hair_dryer_outline"
  30    ICONST_3
  31    LDC 60812
  32    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<init> (Ljava/lang/String;IC)V
  33    ASTORE 3
  34    ALOAD 3
  35    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.cmd_hair_dryer_outline : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2;
  36    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2
  37    DUP
  38    LDC "cmd_halloween"
  39    ICONST_4
  40    LDC 60814
```

### com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<clinit>()V

Error at instruction 0: Insufficient maximum stack size. (instruction 0; declared stack 0, locals 2445)

```
>>0    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
  1    DUP
  2    LDC "cmd_ab_testing"
  3    ICONST_0
  4    LDC 63597
  5    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
  6    ASTORE 1534
  7    ALOAD 1534
  8    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_ab_testing : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
  9    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
  10    DUP
  11    LDC "cmd_access_point"
  12    ICONST_1
  13    LDC 63600
  14    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
  15    ASTORE 120
  16    ALOAD 120
  17    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_access_point : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
  18    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
  19    DUP
  20    LDC "cmd_access_point_network"
  21    ICONST_2
  22    LDC 63599
  23    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
  24    ASTORE 148
  25    ALOAD 148
  26    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_access_point_network : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
  27    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
  28    DUP
  29    LDC "cmd_access_point_network_off"
  30    ICONST_3
  31    LDC 63598
  32    INVOKESPECIAL com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<init> (Ljava/lang/String;IC)V
  33    ASTORE 1424
  34    ALOAD 1424
  35    PUTSTATIC com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.cmd_access_point_network_off : Lcom/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon;
  36    NEW com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon
  37    DUP
  38    LDC "cmd_account"
  39    ICONST_4
  40    LDC 63679
```
