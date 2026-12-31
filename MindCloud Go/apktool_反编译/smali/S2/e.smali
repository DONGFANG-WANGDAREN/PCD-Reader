.class public final LS2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;
.implements Lh3/n;
.implements Le3/a;
.implements Lh3/s;
.implements Lh3/h;


# instance fields
.field public final k:Ljava/lang/String;

.field public l:Landroid/content/Context;

.field public m:Landroid/app/Activity;

.field public n:Landroid/net/wifi/WifiManager;

.field public o:LS2/d;

.field public final p:Ljava/util/LinkedHashMap;

.field public final q:[Ljava/lang/String;

.field public final r:[Ljava/lang/String;

.field public final s:[Ljava/lang/String;

.field public t:Lh3/p;

.field public u:LC1/i;

.field public v:Lh3/g;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, LS2/e;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LS2/e;->k:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LS2/e;->p:Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    const-string v0, "android.permission.ACCESS_COARSE_LOCATION"

    .line 20
    .line 21
    filled-new-array {v0}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, LS2/e;->q:[Ljava/lang/String;

    .line 26
    .line 27
    const-string v1, "android.permission.ACCESS_FINE_LOCATION"

    .line 28
    .line 29
    filled-new-array {v1}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, LS2/e;->r:[Ljava/lang/String;

    .line 34
    .line 35
    const/4 v2, 0x2

    .line 36
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v2, 0x0

    .line 41
    const/4 v3, 0x1

    .line 42
    invoke-static {v1, v2, v0, v3, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, LK3/i;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    check-cast v0, [Ljava/lang/String;

    .line 49
    .line 50
    iput-object v0, p0, LS2/e;->s:[Ljava/lang/String;

    .line 51
    .line 52
    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function1;)V
    .locals 5

    .line 1
    iget-object v0, p0, LS2/e;->m:Landroid/app/Activity;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LS2/c;->n:LS2/c;

    .line 6
    .line 7
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x1

    .line 15
    const/16 v3, 0x1d

    .line 16
    .line 17
    if-lt v0, v3, :cond_2

    .line 18
    .line 19
    iget-object v4, p0, LS2/e;->l:Landroid/content/Context;

    .line 20
    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget v4, v4, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 28
    .line 29
    if-lt v4, v3, :cond_2

    .line 30
    .line 31
    move v3, v2

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const-string p1, "context"

    .line 34
    .line 35
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    throw p1

    .line 40
    :cond_2
    move v3, v1

    .line 41
    :goto_0
    if-eqz v3, :cond_3

    .line 42
    .line 43
    const/16 v4, 0x1e

    .line 44
    .line 45
    if-le v0, v4, :cond_3

    .line 46
    .line 47
    move v1, v2

    .line 48
    :cond_3
    if-eqz v1, :cond_4

    .line 49
    .line 50
    iget-object v0, p0, LS2/e;->s:[Ljava/lang/String;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_4
    if-eqz v3, :cond_5

    .line 54
    .line 55
    iget-object v0, p0, LS2/e;->r:[Ljava/lang/String;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_5
    iget-object v0, p0, LS2/e;->q:[Ljava/lang/String;

    .line 59
    .line 60
    :goto_1
    sget-object v2, LO3/e;->k:LO3/a;

    .line 61
    .line 62
    sget-object v2, LO3/e;->k:LO3/a;

    .line 63
    .line 64
    invoke-virtual {v2}, LO3/a;->a()Ljava/util/Random;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const/16 v3, 0x64

    .line 69
    .line 70
    invoke-virtual {v2, v3}, Ljava/util/Random;->nextInt(I)I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    const v3, 0x643778

    .line 75
    .line 76
    .line 77
    add-int/2addr v2, v3

    .line 78
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    new-instance v4, LS2/b;

    .line 83
    .line 84
    invoke-direct {v4, p0, p1, v1}, LS2/b;-><init>(LS2/e;Lkotlin/jvm/functions/Function1;Z)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, LS2/e;->p:Ljava/util/LinkedHashMap;

    .line 88
    .line 89
    invoke-interface {p1, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, LS2/e;->m:Landroid/app/Activity;

    .line 93
    .line 94
    invoke-static {p1}, LK3/i;->b(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-static {p1, v0, v2}, Lk2/a;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public final b(I[Ljava/lang/String;[I)Z
    .locals 2

    .line 1
    const-string v0, "permissions"

    .line 2
    .line 3
    invoke-static {p2, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "grantResults"

    .line 7
    .line 8
    invoke-static {p3, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v1, "onRequestPermissionsResult: arguments ("

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, ", "

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const/16 p2, 0x29

    .line 36
    .line 37
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    iget-object v0, p0, LS2/e;->k:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {v0, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    new-instance p2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v1, "requestPermissionCookie: "

    .line 52
    .line 53
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, LS2/e;->p:Ljava/util/LinkedHashMap;

    .line 57
    .line 58
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-static {v0, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v1, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 77
    .line 78
    if-eqz p1, :cond_0

    .line 79
    .line 80
    invoke-interface {p1, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Ljava/lang/Boolean;

    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    return p1

    .line 91
    :cond_0
    const/4 p1, 0x0

    .line 92
    return p1
.end method

.method public final c(Z)I
    .locals 5

    .line 1
    invoke-virtual {p0}, LS2/e;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, LS2/e;->f()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v3, 0x1c

    .line 12
    .line 13
    const/4 v4, 0x1

    .line 14
    if-ge v2, v3, :cond_0

    .line 15
    .line 16
    return v4

    .line 17
    :cond_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    return v4

    .line 22
    :cond_1
    if-eqz v0, :cond_2

    .line 23
    .line 24
    const/4 p1, 0x5

    .line 25
    return p1

    .line 26
    :cond_2
    if-eqz p1, :cond_3

    .line 27
    .line 28
    const/4 p1, -0x1

    .line 29
    return p1

    .line 30
    :cond_3
    const/4 p1, 0x2

    .line 31
    return p1
.end method

.method public final d()Ljava/util/ArrayList;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LS2/e;->n:Landroid/net/wifi/WifiManager;

    .line 4
    .line 5
    invoke-static {v1}, LK3/i;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/net/wifi/WifiManager;->getScanResults()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "getScanResults(...)"

    .line 13
    .line 14
    invoke-static {v1, v2}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-static {v1}, Lx3/i;->p(Ljava/lang/Iterable;)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Landroid/net/wifi/ScanResult;

    .line 41
    .line 42
    iget-object v4, v3, Landroid/net/wifi/ScanResult;->SSID:Ljava/lang/String;

    .line 43
    .line 44
    new-instance v5, Lw3/c;

    .line 45
    .line 46
    const-string v6, "ssid"

    .line 47
    .line 48
    invoke-direct {v5, v6, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object v4, v3, Landroid/net/wifi/ScanResult;->BSSID:Ljava/lang/String;

    .line 52
    .line 53
    new-instance v6, Lw3/c;

    .line 54
    .line 55
    const-string v7, "bssid"

    .line 56
    .line 57
    invoke-direct {v6, v7, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object v4, v3, Landroid/net/wifi/ScanResult;->capabilities:Ljava/lang/String;

    .line 61
    .line 62
    new-instance v7, Lw3/c;

    .line 63
    .line 64
    const-string v8, "capabilities"

    .line 65
    .line 66
    invoke-direct {v7, v8, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget v4, v3, Landroid/net/wifi/ScanResult;->frequency:I

    .line 70
    .line 71
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    new-instance v8, Lw3/c;

    .line 76
    .line 77
    const-string v9, "frequency"

    .line 78
    .line 79
    invoke-direct {v8, v9, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    iget v4, v3, Landroid/net/wifi/ScanResult;->level:I

    .line 83
    .line 84
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    new-instance v9, Lw3/c;

    .line 89
    .line 90
    const-string v10, "level"

    .line 91
    .line 92
    invoke-direct {v9, v10, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 96
    .line 97
    iget-wide v10, v3, Landroid/net/wifi/ScanResult;->timestamp:J

    .line 98
    .line 99
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 100
    .line 101
    .line 102
    move-result-object v10

    .line 103
    new-instance v11, Lw3/c;

    .line 104
    .line 105
    const-string v12, "timestamp"

    .line 106
    .line 107
    invoke-direct {v11, v12, v10}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    const/16 v10, 0x1e

    .line 111
    .line 112
    if-lt v4, v10, :cond_0

    .line 113
    .line 114
    invoke-static {v3}, LN1/b;->c(Landroid/net/wifi/ScanResult;)I

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    :goto_1
    move-object v10, v11

    .line 123
    goto :goto_2

    .line 124
    :cond_0
    const/4 v4, 0x0

    .line 125
    goto :goto_1

    .line 126
    :goto_2
    new-instance v11, Lw3/c;

    .line 127
    .line 128
    const-string v12, "standard"

    .line 129
    .line 130
    invoke-direct {v11, v12, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iget v4, v3, Landroid/net/wifi/ScanResult;->centerFreq0:I

    .line 134
    .line 135
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    new-instance v12, Lw3/c;

    .line 140
    .line 141
    const-string v13, "centerFrequency0"

    .line 142
    .line 143
    invoke-direct {v12, v13, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    iget v4, v3, Landroid/net/wifi/ScanResult;->centerFreq1:I

    .line 147
    .line 148
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    new-instance v13, Lw3/c;

    .line 153
    .line 154
    const-string v14, "centerFrequency1"

    .line 155
    .line 156
    invoke-direct {v13, v14, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iget v4, v3, Landroid/net/wifi/ScanResult;->channelWidth:I

    .line 160
    .line 161
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    new-instance v14, Lw3/c;

    .line 166
    .line 167
    const-string v15, "channelWidth"

    .line 168
    .line 169
    invoke-direct {v14, v15, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v3}, Landroid/net/wifi/ScanResult;->isPasspointNetwork()Z

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    new-instance v15, Lw3/c;

    .line 181
    .line 182
    const-string v0, "isPasspoint"

    .line 183
    .line 184
    invoke-direct {v15, v0, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    iget-object v0, v3, Landroid/net/wifi/ScanResult;->operatorFriendlyName:Ljava/lang/CharSequence;

    .line 188
    .line 189
    new-instance v4, Lw3/c;

    .line 190
    .line 191
    move-object/from16 v19, v1

    .line 192
    .line 193
    const-string v1, "operatorFriendlyName"

    .line 194
    .line 195
    invoke-direct {v4, v1, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    iget-object v0, v3, Landroid/net/wifi/ScanResult;->venueName:Ljava/lang/CharSequence;

    .line 199
    .line 200
    new-instance v1, Lw3/c;

    .line 201
    .line 202
    move-object/from16 v16, v3

    .line 203
    .line 204
    const-string v3, "venueName"

    .line 205
    .line 206
    invoke-direct {v1, v3, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual/range {v16 .. v16}, Landroid/net/wifi/ScanResult;->is80211mcResponder()Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    new-instance v3, Lw3/c;

    .line 218
    .line 219
    move-object/from16 v17, v1

    .line 220
    .line 221
    const-string v1, "is80211mcResponder"

    .line 222
    .line 223
    invoke-direct {v3, v1, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    move-object/from16 v18, v3

    .line 227
    .line 228
    move-object/from16 v16, v4

    .line 229
    .line 230
    filled-new-array/range {v5 .. v18}, [Lw3/c;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v0}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-object/from16 v0, p0

    .line 242
    .line 243
    move-object/from16 v1, v19

    .line 244
    .line 245
    goto/16 :goto_0

    .line 246
    .line 247
    :cond_1
    return-object v2
.end method

.method public final e()Z
    .locals 8

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "context"

    .line 5
    .line 6
    const/16 v3, 0x1d

    .line 7
    .line 8
    if-lt v0, v3, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, LS2/e;->l:Landroid/content/Context;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 19
    .line 20
    if-lt v0, v3, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, LS2/e;->r:[Ljava/lang/String;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {v2}, LK3/i;->g(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw v1

    .line 29
    :cond_1
    iget-object v0, p0, LS2/e;->s:[Ljava/lang/String;

    .line 30
    .line 31
    :goto_0
    array-length v3, v0

    .line 32
    const/4 v4, 0x0

    .line 33
    move v5, v4

    .line 34
    :goto_1
    if-ge v5, v3, :cond_4

    .line 35
    .line 36
    aget-object v6, v0, v5

    .line 37
    .line 38
    iget-object v7, p0, LS2/e;->l:Landroid/content/Context;

    .line 39
    .line 40
    if-eqz v7, :cond_3

    .line 41
    .line 42
    invoke-static {v7, v6}, Lk2/a;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-nez v6, :cond_2

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    return v0

    .line 50
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    invoke-static {v2}, LK3/i;->g(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v1

    .line 57
    :cond_4
    return v4
.end method

.method public final f()Z
    .locals 3

    .line 1
    iget-object v0, p0, LS2/e;->l:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "location"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "null cannot be cast to non-null type android.location.LocationManager"

    .line 16
    .line 17
    invoke-static {v0, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v0, Landroid/location/LocationManager;

    .line 21
    .line 22
    sget v1, Lz/a;->a:I

    .line 23
    .line 24
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 25
    .line 26
    const/16 v2, 0x1c

    .line 27
    .line 28
    if-lt v1, v2, :cond_0

    .line 29
    .line 30
    invoke-static {v0}, LE/e;->n(Landroid/location/LocationManager;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    return v0

    .line 35
    :cond_0
    const-string v1, "network"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    const-string v1, "gps"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 v0, 0x0

    .line 53
    return v0

    .line 54
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 55
    return v0

    .line 56
    :cond_3
    const-string v0, "context"

    .line 57
    .line 58
    invoke-static {v0}, LK3/i;->g(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    throw v0
.end method

.method public final onAttachedToActivity(Le3/b;)V
    .locals 1

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lk/W0;

    .line 7
    .line 8
    iget-object v0, p1, Lk/W0;->k:Landroid/content/Context;

    .line 9
    .line 10
    check-cast v0, Landroid/app/Activity;

    .line 11
    .line 12
    iput-object v0, p0, LS2/e;->m:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lk/W0;->b(Lh3/s;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 3

    .line 1
    const-string v0, "flutterPluginBinding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Ld3/a;->b:Lh3/f;

    .line 7
    .line 8
    iget-object p1, p1, Ld3/a;->a:Landroid/content/Context;

    .line 9
    .line 10
    const-string v1, "getApplicationContext(...)"

    .line 11
    .line 12
    invoke-static {p1, v1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LS2/e;->l:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string v1, "wifi"

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v1, "null cannot be cast to non-null type android.net.wifi.WifiManager"

    .line 28
    .line 29
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast p1, Landroid/net/wifi/WifiManager;

    .line 33
    .line 34
    iput-object p1, p0, LS2/e;->n:Landroid/net/wifi/WifiManager;

    .line 35
    .line 36
    new-instance p1, LS2/d;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-direct {p1, v1, p0}, LS2/d;-><init>(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, LS2/e;->o:LS2/d;

    .line 43
    .line 44
    new-instance p1, Landroid/content/IntentFilter;

    .line 45
    .line 46
    invoke-direct {p1}, Landroid/content/IntentFilter;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v1, "android.net.wifi.SCAN_RESULTS"

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, LS2/e;->l:Landroid/content/Context;

    .line 55
    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    iget-object v2, p0, LS2/e;->o:LS2/d;

    .line 59
    .line 60
    invoke-virtual {v1, v2, p1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 61
    .line 62
    .line 63
    new-instance p1, Lh3/p;

    .line 64
    .line 65
    const-string v1, "wifi_scan"

    .line 66
    .line 67
    invoke-direct {p1, v0, v1}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iput-object p1, p0, LS2/e;->t:Lh3/p;

    .line 71
    .line 72
    invoke-virtual {p1, p0}, Lh3/p;->b(Lh3/n;)V

    .line 73
    .line 74
    .line 75
    new-instance p1, LC1/i;

    .line 76
    .line 77
    const-string v1, "wifi_scan/onScannedResultsAvailable"

    .line 78
    .line 79
    invoke-direct {p1, v0, v1}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, LS2/e;->u:LC1/i;

    .line 83
    .line 84
    invoke-virtual {p1, p0}, LC1/i;->b0(Lh3/h;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_0
    const-string p1, "context"

    .line 89
    .line 90
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    const/4 p1, 0x0

    .line 94
    throw p1
.end method

.method public final onCancel()V
    .locals 1

    .line 1
    iget-object v0, p0, LS2/e;->v:Lh3/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lh3/g;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LS2/e;->v:Lh3/g;

    .line 10
    .line 11
    return-void
.end method

.method public final onDetachedFromActivity()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LS2/e;->m:Landroid/app/Activity;

    .line 3
    .line 4
    return-void
.end method

.method public final onDetachedFromActivityForConfigChanges()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LS2/e;->m:Landroid/app/Activity;

    .line 3
    .line 4
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 2

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LS2/e;->t:Lh3/p;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_3

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lh3/p;->b(Lh3/n;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, LS2/e;->u:LC1/i;

    .line 15
    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LC1/i;->b0(Lh3/h;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, LS2/e;->v:Lh3/g;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lh3/g;->a()V

    .line 26
    .line 27
    .line 28
    :cond_0
    iput-object v0, p0, LS2/e;->v:Lh3/g;

    .line 29
    .line 30
    iput-object v0, p0, LS2/e;->n:Landroid/net/wifi/WifiManager;

    .line 31
    .line 32
    iget-object p1, p0, LS2/e;->l:Landroid/content/Context;

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object v1, p0, LS2/e;->o:LS2/d;

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, LS2/e;->o:LS2/d;

    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    const-string p1, "context"

    .line 45
    .line 46
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw v0

    .line 50
    :cond_2
    const-string p1, "eventChannel"

    .line 51
    .line 52
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :cond_3
    const-string p1, "channel"

    .line 57
    .line 58
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0
.end method

.method public final onMethodCall(Lh3/m;Lh3/o;)V
    .locals 7

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lh3/m;->a:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v0, :cond_a

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const-string v3, "askPermissions argument is null"

    .line 16
    .line 17
    const-string v4, "InvalidArgs"

    .line 18
    .line 19
    const/4 v5, -0x1

    .line 20
    const-string v6, "askPermissions"

    .line 21
    .line 22
    sparse-switch v1, :sswitch_data_0

    .line 23
    .line 24
    .line 25
    goto/16 :goto_1

    .line 26
    .line 27
    :sswitch_0
    const-string v1, "canStartScan"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_a

    .line 34
    .line 35
    invoke-virtual {p1, v6}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Ljava/lang/Boolean;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-virtual {p0, p1}, LS2/e;->c(Z)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-ne p1, v5, :cond_0

    .line 52
    .line 53
    new-instance p1, LS2/a;

    .line 54
    .line 55
    check-cast p2, LM2/f;

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    invoke-direct {p1, v0, p2, p0}, LS2/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1}, LS2/e;->a(Lkotlin/jvm/functions/Function1;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p2, LM2/f;

    .line 70
    .line 71
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_1
    check-cast p2, LM2/f;

    .line 76
    .line 77
    invoke-virtual {p2, v4, v3, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :sswitch_1
    const-string p1, "getScannedResults"

    .line 82
    .line 83
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_2

    .line 88
    .line 89
    goto/16 :goto_1

    .line 90
    .line 91
    :cond_2
    invoke-virtual {p0}, LS2/e;->d()Ljava/util/ArrayList;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p2, LM2/f;

    .line 96
    .line 97
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :sswitch_2
    const-string v1, "canGetScannedResults"

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_3

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_3
    invoke-virtual {p1, v6}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Ljava/lang/Boolean;

    .line 115
    .line 116
    if-eqz p1, :cond_8

    .line 117
    .line 118
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    invoke-virtual {p0}, LS2/e;->e()Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    invoke-virtual {p0}, LS2/e;->f()Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-eqz v0, :cond_4

    .line 131
    .line 132
    if-eqz v1, :cond_4

    .line 133
    .line 134
    const/4 p1, 0x1

    .line 135
    goto :goto_0

    .line 136
    :cond_4
    if-eqz v0, :cond_5

    .line 137
    .line 138
    const/4 p1, 0x5

    .line 139
    goto :goto_0

    .line 140
    :cond_5
    if-eqz p1, :cond_6

    .line 141
    .line 142
    move p1, v5

    .line 143
    goto :goto_0

    .line 144
    :cond_6
    const/4 p1, 0x2

    .line 145
    :goto_0
    if-ne p1, v5, :cond_7

    .line 146
    .line 147
    new-instance p1, LS2/a;

    .line 148
    .line 149
    check-cast p2, LM2/f;

    .line 150
    .line 151
    const/4 v0, 0x1

    .line 152
    invoke-direct {p1, v0, p2, p0}, LS2/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, p1}, LS2/e;->a(Lkotlin/jvm/functions/Function1;)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    check-cast p2, LM2/f;

    .line 164
    .line 165
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :cond_8
    check-cast p2, LM2/f;

    .line 170
    .line 171
    invoke-virtual {p2, v4, v3, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :sswitch_3
    const-string p1, "startScan"

    .line 176
    .line 177
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    if-nez p1, :cond_9

    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_9
    iget-object p1, p0, LS2/e;->n:Landroid/net/wifi/WifiManager;

    .line 185
    .line 186
    invoke-static {p1}, LK3/i;->b(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p1}, Landroid/net/wifi/WifiManager;->startScan()Z

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    check-cast p2, LM2/f;

    .line 198
    .line 199
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    return-void

    .line 203
    :cond_a
    :goto_1
    check-cast p2, LM2/f;

    .line 204
    .line 205
    invoke-virtual {p2}, LM2/f;->a()V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :sswitch_data_0
    .sparse-switch
        -0x7eeb0201 -> :sswitch_3
        0x183976ec -> :sswitch_2
        0x35a11cdc -> :sswitch_1
        0x5470680f -> :sswitch_0
    .end sparse-switch
.end method

.method public final onReattachedToActivityForConfigChanges(Le3/b;)V
    .locals 1

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lk/W0;

    .line 7
    .line 8
    iget-object v0, p1, Lk/W0;->k:Landroid/content/Context;

    .line 9
    .line 10
    check-cast v0, Landroid/app/Activity;

    .line 11
    .line 12
    iput-object v0, p0, LS2/e;->m:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lk/W0;->b(Lh3/s;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final s(Ljava/lang/Object;Lh3/g;)V
    .locals 0

    .line 1
    iput-object p2, p0, LS2/e;->v:Lh3/g;

    .line 2
    .line 3
    invoke-virtual {p0}, LS2/e;->d()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p2, p1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
