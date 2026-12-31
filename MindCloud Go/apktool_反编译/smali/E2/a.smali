.class public final LE2/a;
.super Landroid/media/AudioDeviceCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LE2/a;->a:I

    iput-object p2, p0, LE2/a;->b:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/media/AudioDeviceCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAudioDevicesAdded([Landroid/media/AudioDeviceInfo;)V
    .locals 6

    .line 1
    iget v0, p0, LE2/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LE2/a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Ld0/d;

    .line 9
    .line 10
    iget-object v0, p1, Ld0/d;->a:Landroid/content/Context;

    .line 11
    .line 12
    iget-object v1, p1, Ld0/d;->i:LU/d;

    .line 13
    .line 14
    iget-object v2, p1, Ld0/d;->h:Landroid/media/AudioDeviceInfo;

    .line 15
    .line 16
    invoke-static {v0, v1, v2}, Ld0/b;->b(Landroid/content/Context;LU/d;Landroid/media/AudioDeviceInfo;)Ld0/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Ld0/d;->a(Ld0/b;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    const-string v0, "addedDevices"

    .line 25
    .line 26
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LE2/a;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, LE2/b;

    .line 32
    .line 33
    iget-object v0, v0, LE2/b;->e:Ljava/util/HashSet;

    .line 34
    .line 35
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v1, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    move-object v3, v2

    .line 59
    check-cast v3, Landroid/media/AudioDeviceInfo;

    .line 60
    .line 61
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->isSource()Z

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-eqz v4, :cond_0

    .line 66
    .line 67
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    const/16 v5, 0x12

    .line 72
    .line 73
    if-eq v4, v5, :cond_0

    .line 74
    .line 75
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    const/16 v5, 0x19

    .line 80
    .line 81
    if-eq v4, v5, :cond_0

    .line 82
    .line 83
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    const/16 v4, 0x1c

    .line 88
    .line 89
    if-eq v3, v4, :cond_0

    .line 90
    .line 91
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_1
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onAudioDevicesRemoved([Landroid/media/AudioDeviceInfo;)V
    .locals 7

    .line 1
    iget v0, p0, LE2/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE2/a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ld0/d;

    .line 9
    .line 10
    iget-object v1, v0, Ld0/d;->h:Landroid/media/AudioDeviceInfo;

    .line 11
    .line 12
    invoke-static {p1, v1}, LX/G;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    iput-object p1, v0, Ld0/d;->h:Landroid/media/AudioDeviceInfo;

    .line 20
    .line 21
    :cond_0
    iget-object p1, v0, Ld0/d;->a:Landroid/content/Context;

    .line 22
    .line 23
    iget-object v1, v0, Ld0/d;->i:LU/d;

    .line 24
    .line 25
    iget-object v2, v0, Ld0/d;->h:Landroid/media/AudioDeviceInfo;

    .line 26
    .line 27
    invoke-static {p1, v1, v2}, Ld0/b;->b(Landroid/content/Context;LU/d;Landroid/media/AudioDeviceInfo;)Ld0/b;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Ld0/d;->a(Ld0/b;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_0
    const-string v0, "removedDevices"

    .line 36
    .line 37
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, LE2/a;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, LE2/b;

    .line 43
    .line 44
    iget-object v1, v0, LE2/b;->c:Landroid/media/AudioManager;

    .line 45
    .line 46
    iget-object v0, v0, LE2/b;->e:Ljava/util/HashSet;

    .line 47
    .line 48
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-instance v2, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_2

    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    move-object v4, v3

    .line 72
    check-cast v4, Landroid/media/AudioDeviceInfo;

    .line 73
    .line 74
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->isSource()Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-eqz v5, :cond_1

    .line 79
    .line 80
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    const/16 v6, 0x12

    .line 85
    .line 86
    if-eq v5, v6, :cond_1

    .line 87
    .line 88
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    const/16 v6, 0x19

    .line 93
    .line 94
    if-eq v5, v6, :cond_1

    .line 95
    .line 96
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    const/16 v5, 0x1c

    .line 101
    .line 102
    if-eq v4, v5, :cond_1

    .line 103
    .line 104
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    invoke-static {v2}, Lx3/g;->D(Ljava/util/Collection;)Ljava/util/Set;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    .line 113
    .line 114
    .line 115
    if-eqz v0, :cond_3

    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-eqz p1, :cond_3

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_3
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    :cond_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-eqz v0, :cond_5

    .line 133
    .line 134
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    check-cast v0, Landroid/media/AudioDeviceInfo;

    .line 139
    .line 140
    invoke-virtual {v0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    const/4 v2, 0x7

    .line 145
    if-ne v0, v2, :cond_4

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_5
    :goto_1
    invoke-virtual {v1}, Landroid/media/AudioManager;->isBluetoothScoAvailableOffCall()Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-eqz p1, :cond_7

    .line 153
    .line 154
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 155
    .line 156
    const/16 v0, 0x1f

    .line 157
    .line 158
    if-lt p1, v0, :cond_6

    .line 159
    .line 160
    invoke-static {v1}, LE/d;->k(Landroid/media/AudioManager;)V

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_6
    invoke-virtual {v1}, Landroid/media/AudioManager;->isBluetoothScoOn()Z

    .line 165
    .line 166
    .line 167
    move-result p1

    .line 168
    if-eqz p1, :cond_7

    .line 169
    .line 170
    invoke-virtual {v1}, Landroid/media/AudioManager;->stopBluetoothSco()V

    .line 171
    .line 172
    .line 173
    :cond_7
    :goto_2
    return-void

    .line 174
    nop

    .line 175
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
