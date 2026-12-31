.class public final synthetic LL2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LL2/c;->k:I

    iput-object p3, p0, LL2/c;->m:Ljava/lang/Object;

    iput p1, p0, LL2/c;->l:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lb0/L;IZ)V
    .locals 0

    .line 2
    const/4 p3, 0x2

    iput p3, p0, LL2/c;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/c;->m:Ljava/lang/Object;

    iput p2, p0, LL2/c;->l:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, LL2/c;->k:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    iget v2, p0, LL2/c;->l:I

    .line 5
    .line 6
    iget-object v3, p0, LL2/c;->m:Ljava/lang/Object;

    .line 7
    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v3, Lio/flutter/plugin/platform/e;

    .line 12
    .line 13
    iget-object v0, v3, Lio/flutter/plugin/platform/e;->b:Lio/flutter/plugin/platform/f;

    .line 14
    .line 15
    iget-object v0, v0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Ld2/j;

    .line 18
    .line 19
    and-int/2addr v1, v2

    .line 20
    const/4 v2, 0x0

    .line 21
    const-string v3, "SystemChrome.systemUIChange"

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    iget-object v0, v0, Ld2/j;->l:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lh3/p;

    .line 28
    .line 29
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 30
    .line 31
    filled-new-array {v1}, [Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v3, v1, v2}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object v0, v0, Ld2/j;->l:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Lh3/p;

    .line 46
    .line 47
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 48
    .line 49
    filled-new-array {v1}, [Ljava/lang/Boolean;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v3, v1, v2}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return-void

    .line 61
    :pswitch_0
    check-cast v3, Ld0/o;

    .line 62
    .line 63
    iget-object v0, v3, Ld0/o;->b:Lb0/z;

    .line 64
    .line 65
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 66
    .line 67
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 68
    .line 69
    iget-object v0, v0, Lb0/E;->D:LX/c;

    .line 70
    .line 71
    new-instance v1, Lb0/u;

    .line 72
    .line 73
    const/4 v3, 0x2

    .line 74
    invoke-direct {v1, v2, v3}, Lb0/u;-><init>(II)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    iget-object v4, v0, LX/c;->c:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v4, LX/D;

    .line 87
    .line 88
    iget-object v4, v4, LX/D;->a:Landroid/os/Handler;

    .line 89
    .line 90
    invoke-virtual {v4}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    const/4 v5, 0x1

    .line 95
    if-ne v3, v4, :cond_1

    .line 96
    .line 97
    move v3, v5

    .line 98
    goto :goto_1

    .line 99
    :cond_1
    const/4 v3, 0x0

    .line 100
    :goto_1
    invoke-static {v3}, La/a;->u(Z)V

    .line 101
    .line 102
    .line 103
    iget v3, v0, LX/c;->a:I

    .line 104
    .line 105
    add-int/2addr v3, v5

    .line 106
    iput v3, v0, LX/c;->a:I

    .line 107
    .line 108
    new-instance v3, LG2/b;

    .line 109
    .line 110
    const/16 v4, 0x9

    .line 111
    .line 112
    invoke-direct {v3, v4, v0, v1}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v3}, LX/c;->f(Ljava/lang/Runnable;)V

    .line 116
    .line 117
    .line 118
    iget-object v1, v0, LX/c;->e:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v1, Ljava/lang/Integer;

    .line 121
    .line 122
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v0, v1}, LX/c;->k(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :pswitch_1
    check-cast v3, Lb0/L;

    .line 131
    .line 132
    iget-object v0, v3, Lb0/L;->G:Lc0/f;

    .line 133
    .line 134
    iget-object v3, v3, Lb0/L;->k:[Lb0/m0;

    .line 135
    .line 136
    aget-object v2, v3, v2

    .line 137
    .line 138
    iget-object v2, v2, Lb0/m0;->a:Lb0/a;

    .line 139
    .line 140
    iget v2, v2, Lb0/a;->l:I

    .line 141
    .line 142
    invoke-virtual {v0}, Lc0/f;->K()Lc0/a;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    new-instance v3, Lc0/c;

    .line 147
    .line 148
    invoke-direct {v3, v1}, Lc0/c;-><init>(I)V

    .line 149
    .line 150
    .line 151
    const/16 v1, 0x409

    .line 152
    .line 153
    invoke-virtual {v0, v2, v1, v3}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :pswitch_2
    check-cast v3, LV/g;

    .line 158
    .line 159
    iget-object v0, v3, LV/g;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 160
    .line 161
    invoke-interface {v0, v2}, Landroid/media/AudioManager$OnAudioFocusChangeListener;->onAudioFocusChange(I)V

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :pswitch_3
    check-cast v3, Lk/W0;

    .line 166
    .line 167
    iget-object v0, v3, Lk/W0;->q:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v0, Lh3/g;

    .line 170
    .line 171
    if-eqz v0, :cond_2

    .line 172
    .line 173
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    new-instance v2, Lw3/c;

    .line 178
    .line 179
    const-string v3, "socketId"

    .line 180
    .line 181
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 185
    .line 186
    new-instance v3, Lw3/c;

    .line 187
    .line 188
    const-string v4, "closed"

    .line 189
    .line 190
    invoke-direct {v3, v4, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    filled-new-array {v2, v3}, [Lw3/c;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    :cond_2
    return-void

    .line 205
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
