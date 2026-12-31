.class public final synthetic Lc0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX/k;
.implements Lu2/d;
.implements Lz0/r;
.implements Lio/flutter/view/j;
.implements Lio/sentry/ScopeCallback;
.implements Lio/sentry/util/HintUtils$SentryHintFallback;
.implements Lio/sentry/util/HintUtils$SentryConsumer;


# instance fields
.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lc0/d;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lio/sentry/util/HintUtils;->d(Ljava/lang/Object;)V

    return-void
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Class;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lio/sentry/util/HintUtils;->c(Ljava/lang/Object;Ljava/lang/Class;)V

    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lc0/d;->k:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lr0/z;

    .line 7
    .line 8
    invoke-interface {p1}, Lr0/z;->l()Lr0/k0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p1, p1, Lr0/k0;->b:Lv2/a0;

    .line 13
    .line 14
    new-instance v0, Lr0/Y;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-direct {v0, v1}, Lr0/Y;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v0}, Lv2/r;->u(Ljava/util/List;Lu2/d;)Ljava/util/AbstractList;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :sswitch_0
    check-cast p1, Lz0/o;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :sswitch_1
    check-cast p1, Ls0/i;

    .line 44
    .line 45
    iget p1, p1, Ls0/i;->k:I

    .line 46
    .line 47
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {p1}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    return-object p1

    .line 56
    :sswitch_2
    check-cast p1, Lh0/r;

    .line 57
    .line 58
    invoke-virtual {p1}, Lh0/r;->k()V

    .line 59
    .line 60
    .line 61
    iget-object p1, p1, Lh0/r;->S:Lr0/k0;

    .line 62
    .line 63
    iget-object p1, p1, Lr0/k0;->b:Lv2/a0;

    .line 64
    .line 65
    new-instance v0, Lr0/Y;

    .line 66
    .line 67
    const/4 v1, 0x1

    .line 68
    invoke-direct {v0, v1}, Lr0/Y;-><init>(I)V

    .line 69
    .line 70
    .line 71
    invoke-static {p1, v0}, Lv2/r;->u(Ljava/util/List;Lu2/d;)Ljava/util/AbstractList;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {p1}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :sswitch_3
    check-cast p1, Ls0/i;

    .line 81
    .line 82
    iget p1, p1, Ls0/i;->k:I

    .line 83
    .line 84
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-static {p1}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1

    .line 93
    :sswitch_data_0
    .sparse-switch
        0xd -> :sswitch_3
        0x13 -> :sswitch_2
        0x1b -> :sswitch_1
        0x1c -> :sswitch_0
    .end sparse-switch
.end method

.method public b()[Lz0/o;
    .locals 9

    .line 1
    iget v0, p0, Lc0/d;->k:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    new-instance v0, Lh1/d;

    .line 9
    .line 10
    invoke-direct {v0}, Lh1/d;-><init>()V

    .line 11
    .line 12
    .line 13
    new-array v1, v1, [Lz0/o;

    .line 14
    .line 15
    aput-object v0, v1, v2

    .line 16
    .line 17
    return-object v1

    .line 18
    :pswitch_0
    new-instance v3, Lg1/C;

    .line 19
    .line 20
    new-instance v7, LX/E;

    .line 21
    .line 22
    const-wide/16 v4, 0x0

    .line 23
    .line 24
    invoke-direct {v7, v4, v5}, LX/E;-><init>(J)V

    .line 25
    .line 26
    .line 27
    new-instance v8, LB/k;

    .line 28
    .line 29
    sget-object v0, Lv2/I;->l:Lv2/G;

    .line 30
    .line 31
    sget-object v0, Lv2/a0;->o:Lv2/a0;

    .line 32
    .line 33
    invoke-direct {v8, v2, v0}, LB/k;-><init>(ILjava/util/List;)V

    .line 34
    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    const/4 v5, 0x1

    .line 38
    sget-object v6, LW0/j;->a:Lb2/g;

    .line 39
    .line 40
    invoke-direct/range {v3 .. v8}, Lg1/C;-><init>(IILW0/j;LX/E;LB/k;)V

    .line 41
    .line 42
    .line 43
    new-array v0, v1, [Lz0/o;

    .line 44
    .line 45
    aput-object v3, v0, v2

    .line 46
    .line 47
    return-object v0

    .line 48
    :pswitch_1
    new-instance v0, Lg1/y;

    .line 49
    .line 50
    invoke-direct {v0}, Lg1/y;-><init>()V

    .line 51
    .line 52
    .line 53
    new-array v1, v1, [Lz0/o;

    .line 54
    .line 55
    aput-object v0, v1, v2

    .line 56
    .line 57
    return-object v1

    .line 58
    :pswitch_2
    new-instance v0, Lg1/d;

    .line 59
    .line 60
    invoke-direct {v0, v2}, Lg1/d;-><init>(I)V

    .line 61
    .line 62
    .line 63
    new-array v1, v1, [Lz0/o;

    .line 64
    .line 65
    aput-object v0, v1, v2

    .line 66
    .line 67
    return-object v1

    .line 68
    :pswitch_3
    new-instance v0, Lg1/c;

    .line 69
    .line 70
    invoke-direct {v0}, Lg1/c;-><init>()V

    .line 71
    .line 72
    .line 73
    new-array v1, v1, [Lz0/o;

    .line 74
    .line 75
    aput-object v0, v1, v2

    .line 76
    .line 77
    return-object v1

    .line 78
    :pswitch_4
    new-instance v0, Lg1/a;

    .line 79
    .line 80
    invoke-direct {v0}, Lg1/a;-><init>()V

    .line 81
    .line 82
    .line 83
    new-array v1, v1, [Lz0/o;

    .line 84
    .line 85
    aput-object v0, v1, v2

    .line 86
    .line 87
    return-object v1

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 14

    .line 1
    iget v0, p0, Lc0/d;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ld0/A;

    .line 7
    .line 8
    iget-object p1, p1, Ld0/A;->a:Ld0/G;

    .line 9
    .line 10
    iget-object p1, p1, Ld0/G;->n:La3/b;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p1, La3/b;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Ld0/I;

    .line 17
    .line 18
    iget-object v1, p1, Lb0/a;->k:Ljava/lang/Object;

    .line 19
    .line 20
    monitor-enter v1

    .line 21
    :try_start_0
    iget-object p1, p1, Lb0/a;->B:Lu0/p;

    .line 22
    .line 23
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object v1, p1, Lu0/p;->c:Ljava/lang/Object;

    .line 27
    .line 28
    monitor-enter v1

    .line 29
    :try_start_1
    iget-object p1, p1, Lu0/p;->f:Lu0/j;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    monitor-exit v1

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    move-object p1, v0

    .line 38
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw p1

    .line 40
    :catchall_1
    move-exception v0

    .line 41
    move-object p1, v0

    .line 42
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 43
    throw p1

    .line 44
    :cond_0
    :goto_0
    return-void

    .line 45
    :pswitch_0
    check-cast p1, Ld0/B;

    .line 46
    .line 47
    iget-object v0, p1, Ld0/B;->b:Ld0/G;

    .line 48
    .line 49
    iget-object v1, v0, Ld0/G;->j:Ld0/B;

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 p1, 0x1

    .line 59
    iput-boolean p1, v0, Ld0/G;->N:Z

    .line 60
    .line 61
    :goto_1
    return-void

    .line 62
    :pswitch_1
    check-cast p1, Ld0/B;

    .line 63
    .line 64
    iget-object v0, p1, Ld0/B;->b:Ld0/G;

    .line 65
    .line 66
    iget-object v1, v0, Ld0/G;->j:Ld0/B;

    .line 67
    .line 68
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_2

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    iget-object p1, v0, Ld0/G;->n:La3/b;

    .line 76
    .line 77
    if-eqz p1, :cond_3

    .line 78
    .line 79
    iget-boolean v0, v0, Ld0/G;->O:Z

    .line 80
    .line 81
    if-eqz v0, :cond_3

    .line 82
    .line 83
    iget-object p1, p1, La3/b;->l:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast p1, Ld0/I;

    .line 86
    .line 87
    iget-object p1, p1, Lk0/r;->S:Lb0/G;

    .line 88
    .line 89
    if-eqz p1, :cond_3

    .line 90
    .line 91
    invoke-virtual {p1}, Lb0/G;->a()V

    .line 92
    .line 93
    .line 94
    :cond_3
    :goto_2
    return-void

    .line 95
    :pswitch_2
    check-cast p1, Ld0/B;

    .line 96
    .line 97
    iget-object v0, p1, Ld0/B;->b:Ld0/G;

    .line 98
    .line 99
    iget-object v1, v0, Ld0/G;->j:Ld0/B;

    .line 100
    .line 101
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-nez p1, :cond_4

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_4
    iget-object p1, v0, Ld0/G;->n:La3/b;

    .line 109
    .line 110
    if-eqz p1, :cond_6

    .line 111
    .line 112
    iget-object p1, v0, Ld0/G;->p:Ld0/D;

    .line 113
    .line 114
    iget v1, p1, Ld0/D;->l:I

    .line 115
    .line 116
    const/4 v2, -0x1

    .line 117
    if-eq v1, v2, :cond_5

    .line 118
    .line 119
    iget-object p1, p1, Ld0/D;->o:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast p1, Ld0/m;

    .line 122
    .line 123
    iget p1, p1, Ld0/m;->f:I

    .line 124
    .line 125
    div-int/2addr p1, v1

    .line 126
    int-to-long v1, p1

    .line 127
    iget-object p1, v0, Ld0/G;->t:Ld0/w;

    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    iget-object p1, p1, Ld0/w;->a:Landroid/media/AudioTrack;

    .line 133
    .line 134
    invoke-virtual {p1}, Landroid/media/AudioTrack;->getSampleRate()I

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    invoke-static {v1, v2, p1}, LX/G;->S(JI)J

    .line 139
    .line 140
    .line 141
    move-result-wide v1

    .line 142
    goto :goto_3

    .line 143
    :cond_5
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    :goto_3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 149
    .line 150
    .line 151
    move-result-wide v3

    .line 152
    iget-wide v5, v0, Ld0/G;->W:J

    .line 153
    .line 154
    sub-long v12, v3, v5

    .line 155
    .line 156
    iget-object p1, v0, Ld0/G;->n:La3/b;

    .line 157
    .line 158
    iget-object v0, v0, Ld0/G;->p:Ld0/D;

    .line 159
    .line 160
    iget-object v0, v0, Ld0/D;->o:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast v0, Ld0/m;

    .line 163
    .line 164
    iget v9, v0, Ld0/m;->f:I

    .line 165
    .line 166
    invoke-static {v1, v2}, LX/G;->Z(J)J

    .line 167
    .line 168
    .line 169
    move-result-wide v10

    .line 170
    iget-object p1, p1, La3/b;->l:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast p1, Ld0/I;

    .line 173
    .line 174
    iget-object v8, p1, Ld0/I;->S0:Ld0/o;

    .line 175
    .line 176
    iget-object p1, v8, Ld0/o;->a:Landroid/os/Handler;

    .line 177
    .line 178
    if-eqz p1, :cond_6

    .line 179
    .line 180
    new-instance v7, Ld0/n;

    .line 181
    .line 182
    invoke-direct/range {v7 .. v13}, Ld0/n;-><init>(Ld0/o;IJJ)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 186
    .line 187
    .line 188
    :cond_6
    :goto_4
    return-void

    .line 189
    :pswitch_3
    check-cast p1, Ld0/B;

    .line 190
    .line 191
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    sget-object v0, Ld0/G;->c0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 195
    .line 196
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndDecrement()I

    .line 197
    .line 198
    .line 199
    iget-object v0, p1, Ld0/B;->b:Ld0/G;

    .line 200
    .line 201
    iget-object v0, v0, Ld0/G;->n:La3/b;

    .line 202
    .line 203
    if-eqz v0, :cond_7

    .line 204
    .line 205
    new-instance v1, Ld0/H;

    .line 206
    .line 207
    iget-object p1, p1, Ld0/B;->a:Ld0/m;

    .line 208
    .line 209
    iget p1, p1, Ld0/m;->a:I

    .line 210
    .line 211
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 212
    .line 213
    .line 214
    iget-object p1, v0, La3/b;->l:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast p1, Ld0/I;

    .line 217
    .line 218
    iget-object p1, p1, Ld0/I;->S0:Ld0/o;

    .line 219
    .line 220
    iget-object v0, p1, Ld0/o;->a:Landroid/os/Handler;

    .line 221
    .line 222
    if-eqz v0, :cond_7

    .line 223
    .line 224
    new-instance v2, Ld0/n;

    .line 225
    .line 226
    const/4 v3, 0x0

    .line 227
    invoke-direct {v2, p1, v1, v3}, Ld0/n;-><init>(Ld0/o;Ljava/lang/Object;I)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 231
    .line 232
    .line 233
    :cond_7
    return-void

    .line 234
    :pswitch_4
    check-cast p1, Lc0/l;

    .line 235
    .line 236
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :pswitch_5
    check-cast p1, Lc0/l;

    .line 241
    .line 242
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :pswitch_6
    check-cast p1, Lc0/l;

    .line 247
    .line 248
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    return-void

    .line 252
    :pswitch_7
    check-cast p1, Lc0/l;

    .line 253
    .line 254
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 255
    .line 256
    .line 257
    return-void

    .line 258
    :pswitch_8
    check-cast p1, Lc0/l;

    .line 259
    .line 260
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 261
    .line 262
    .line 263
    return-void

    .line 264
    :pswitch_9
    check-cast p1, Lc0/l;

    .line 265
    .line 266
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 267
    .line 268
    .line 269
    return-void

    .line 270
    :pswitch_a
    check-cast p1, Lc0/l;

    .line 271
    .line 272
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    .line 274
    .line 275
    return-void

    .line 276
    :pswitch_b
    check-cast p1, Lc0/l;

    .line 277
    .line 278
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 279
    .line 280
    .line 281
    return-void

    .line 282
    nop

    .line 283
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public run(Lio/sentry/IScope;)V
    .locals 1

    .line 1
    iget v0, p0, Lc0/d;->k:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1}, Lio/sentry/util/TracingUtils;->f(Lio/sentry/IScope;)V

    return-void

    :pswitch_0
    invoke-static {p1}, Lio/sentry/android/replay/capture/SessionCaptureStrategy;->c(Lio/sentry/IScope;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x17
        :pswitch_0
    .end packed-switch
.end method
