.class public final Lr0/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/z;
.implements Lz0/q;
.implements Lv0/i;
.implements Lv0/l;
.implements Lr0/a0;


# static fields
.field public static final a0:Ljava/util/Map;

.field public static final b0:LU/p;


# instance fields
.field public final A:Landroid/os/Handler;

.field public B:Lr0/y;

.field public C:LM0/b;

.field public D:[Lr0/P;

.field public E:[Lr0/b0;

.field public F:[Lr0/T;

.field public G:Z

.field public H:Z

.field public I:Z

.field public J:Z

.field public K:LB2/b;

.field public L:Lz0/y;

.field public M:J

.field public N:Z

.field public O:I

.field public P:Z

.field public Q:Z

.field public R:Z

.field public S:I

.field public T:Z

.field public U:J

.field public V:J

.field public W:Z

.field public X:I

.field public Y:Z

.field public Z:Z

.field public final k:Landroid/net/Uri;

.field public final l:LZ/h;

.field public final m:Lg0/i;

.field public final n:Ln0/K;

.field public final o:Lg0/e;

.field public final p:Lg0/e;

.field public final q:Lr0/W;

.field public final r:LC1/i;

.field public final s:J

.field public final t:LU/p;

.field public final u:J

.field public final v:Lv0/n;

.field public final w:LC1/i;

.field public final x:LX/f;

.field public final y:Lr0/M;

.field public final z:Lr0/M;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Icy-MetaData"

    .line 7
    .line 8
    const-string v2, "1"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lr0/U;->a0:Ljava/util/Map;

    .line 18
    .line 19
    new-instance v0, LU/o;

    .line 20
    .line 21
    invoke-direct {v0}, LU/o;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v1, "icy"

    .line 25
    .line 26
    iput-object v1, v0, LU/o;->a:Ljava/lang/String;

    .line 27
    .line 28
    const-string v1, "application/x-icy"

    .line 29
    .line 30
    invoke-static {v1}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iput-object v1, v0, LU/o;->m:Ljava/lang/String;

    .line 35
    .line 36
    new-instance v1, LU/p;

    .line 37
    .line 38
    invoke-direct {v1, v0}, LU/p;-><init>(LU/o;)V

    .line 39
    .line 40
    .line 41
    sput-object v1, Lr0/U;->b0:LU/p;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>(Landroid/net/Uri;LZ/h;LC1/i;Lg0/i;Lg0/e;Ln0/K;Lg0/e;Lr0/W;LC1/i;ILU/p;JLw0/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/U;->k:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object p2, p0, Lr0/U;->l:LZ/h;

    .line 7
    .line 8
    iput-object p4, p0, Lr0/U;->m:Lg0/i;

    .line 9
    .line 10
    iput-object p5, p0, Lr0/U;->p:Lg0/e;

    .line 11
    .line 12
    iput-object p6, p0, Lr0/U;->n:Ln0/K;

    .line 13
    .line 14
    iput-object p7, p0, Lr0/U;->o:Lg0/e;

    .line 15
    .line 16
    iput-object p8, p0, Lr0/U;->q:Lr0/W;

    .line 17
    .line 18
    iput-object p9, p0, Lr0/U;->r:LC1/i;

    .line 19
    .line 20
    int-to-long p1, p10

    .line 21
    iput-wide p1, p0, Lr0/U;->s:J

    .line 22
    .line 23
    iput-object p11, p0, Lr0/U;->t:LU/p;

    .line 24
    .line 25
    if-eqz p14, :cond_0

    .line 26
    .line 27
    new-instance p1, Lv0/n;

    .line 28
    .line 29
    invoke-direct {p1, p14}, Lv0/n;-><init>(Lw0/a;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p1, Lv0/n;

    .line 34
    .line 35
    const-string p2, "ProgressiveMediaPeriod"

    .line 36
    .line 37
    invoke-direct {p1, p2}, Lv0/n;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    iput-object p1, p0, Lr0/U;->v:Lv0/n;

    .line 41
    .line 42
    iput-object p3, p0, Lr0/U;->w:LC1/i;

    .line 43
    .line 44
    iput-wide p12, p0, Lr0/U;->u:J

    .line 45
    .line 46
    new-instance p1, LX/f;

    .line 47
    .line 48
    invoke-direct {p1}, LX/f;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Lr0/U;->x:LX/f;

    .line 52
    .line 53
    new-instance p1, Lr0/M;

    .line 54
    .line 55
    const/4 p2, 0x1

    .line 56
    invoke-direct {p1, p0, p2}, Lr0/M;-><init>(Lr0/U;I)V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lr0/U;->y:Lr0/M;

    .line 60
    .line 61
    new-instance p1, Lr0/M;

    .line 62
    .line 63
    const/4 p2, 0x2

    .line 64
    invoke-direct {p1, p0, p2}, Lr0/M;-><init>(Lr0/U;I)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Lr0/U;->z:Lr0/M;

    .line 68
    .line 69
    const/4 p1, 0x0

    .line 70
    invoke-static {p1}, LX/G;->o(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p1, p0, Lr0/U;->A:Landroid/os/Handler;

    .line 75
    .line 76
    const/4 p1, 0x0

    .line 77
    new-array p2, p1, [Lr0/T;

    .line 78
    .line 79
    iput-object p2, p0, Lr0/U;->F:[Lr0/T;

    .line 80
    .line 81
    new-array p2, p1, [Lr0/b0;

    .line 82
    .line 83
    iput-object p2, p0, Lr0/U;->E:[Lr0/b0;

    .line 84
    .line 85
    new-array p1, p1, [Lr0/P;

    .line 86
    .line 87
    iput-object p1, p0, Lr0/U;->D:[Lr0/P;

    .line 88
    .line 89
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    iput-wide p1, p0, Lr0/U;->V:J

    .line 95
    .line 96
    const/4 p1, 0x1

    .line 97
    iput p1, p0, Lr0/U;->O:I

    .line 98
    .line 99
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 15

    .line 1
    iget-wide v0, p0, Lr0/U;->u:J

    .line 2
    .line 3
    iget-boolean v2, p0, Lr0/U;->Z:Z

    .line 4
    .line 5
    if-nez v2, :cond_c

    .line 6
    .line 7
    iget-boolean v2, p0, Lr0/U;->H:Z

    .line 8
    .line 9
    if-nez v2, :cond_c

    .line 10
    .line 11
    iget-boolean v2, p0, Lr0/U;->G:Z

    .line 12
    .line 13
    if-eqz v2, :cond_c

    .line 14
    .line 15
    iget-object v2, p0, Lr0/U;->L:Lz0/y;

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    goto/16 :goto_6

    .line 20
    .line 21
    :cond_0
    iget-object v2, p0, Lr0/U;->E:[Lr0/b0;

    .line 22
    .line 23
    array-length v3, v2

    .line 24
    const/4 v4, 0x0

    .line 25
    move v5, v4

    .line 26
    :goto_0
    if-ge v5, v3, :cond_2

    .line 27
    .line 28
    aget-object v6, v2, v5

    .line 29
    .line 30
    invoke-virtual {v6}, Lr0/b0;->w()LU/p;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    if-nez v6, :cond_1

    .line 35
    .line 36
    goto/16 :goto_6

    .line 37
    .line 38
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    iget-object v2, p0, Lr0/U;->x:LX/f;

    .line 42
    .line 43
    monitor-enter v2

    .line 44
    :try_start_0
    iput-boolean v4, v2, LX/f;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    monitor-exit v2

    .line 47
    iget-object v2, p0, Lr0/U;->E:[Lr0/b0;

    .line 48
    .line 49
    array-length v2, v2

    .line 50
    new-array v3, v2, [LU/U;

    .line 51
    .line 52
    new-array v5, v2, [Z

    .line 53
    .line 54
    move v6, v4

    .line 55
    :goto_1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    const/4 v9, 0x1

    .line 61
    if-ge v6, v2, :cond_a

    .line 62
    .line 63
    iget-object v10, p0, Lr0/U;->E:[Lr0/b0;

    .line 64
    .line 65
    aget-object v10, v10, v6

    .line 66
    .line 67
    invoke-virtual {v10}, Lr0/b0;->w()LU/p;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    iget-object v11, v10, LU/p;->n:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {v11}, LU/G;->i(Ljava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    move-result v12

    .line 80
    if-nez v12, :cond_4

    .line 81
    .line 82
    invoke-static {v11}, LU/G;->m(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v13

    .line 86
    if-eqz v13, :cond_3

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_3
    move v13, v4

    .line 90
    goto :goto_3

    .line 91
    :cond_4
    :goto_2
    move v13, v9

    .line 92
    :goto_3
    aput-boolean v13, v5, v6

    .line 93
    .line 94
    iget-boolean v14, p0, Lr0/U;->I:Z

    .line 95
    .line 96
    or-int/2addr v13, v14

    .line 97
    iput-boolean v13, p0, Lr0/U;->I:Z

    .line 98
    .line 99
    invoke-static {v11}, LU/G;->k(Ljava/lang/String;)Z

    .line 100
    .line 101
    .line 102
    move-result v11

    .line 103
    cmp-long v7, v0, v7

    .line 104
    .line 105
    if-eqz v7, :cond_5

    .line 106
    .line 107
    if-ne v2, v9, :cond_5

    .line 108
    .line 109
    if-eqz v11, :cond_5

    .line 110
    .line 111
    move v7, v9

    .line 112
    goto :goto_4

    .line 113
    :cond_5
    move v7, v4

    .line 114
    :goto_4
    iput-boolean v7, p0, Lr0/U;->J:Z

    .line 115
    .line 116
    iget-object v7, p0, Lr0/U;->C:LM0/b;

    .line 117
    .line 118
    if-eqz v7, :cond_9

    .line 119
    .line 120
    iget v8, v7, LM0/b;->a:I

    .line 121
    .line 122
    if-nez v12, :cond_6

    .line 123
    .line 124
    iget-object v11, p0, Lr0/U;->F:[Lr0/T;

    .line 125
    .line 126
    aget-object v11, v11, v6

    .line 127
    .line 128
    iget-boolean v11, v11, Lr0/T;->b:Z

    .line 129
    .line 130
    if-eqz v11, :cond_8

    .line 131
    .line 132
    :cond_6
    iget-object v11, v10, LU/p;->l:LU/F;

    .line 133
    .line 134
    if-nez v11, :cond_7

    .line 135
    .line 136
    new-instance v11, LU/F;

    .line 137
    .line 138
    new-array v9, v9, [LU/E;

    .line 139
    .line 140
    aput-object v7, v9, v4

    .line 141
    .line 142
    invoke-direct {v11, v9}, LU/F;-><init>([LU/E;)V

    .line 143
    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_7
    new-array v9, v9, [LU/E;

    .line 147
    .line 148
    aput-object v7, v9, v4

    .line 149
    .line 150
    invoke-virtual {v11, v9}, LU/F;->a([LU/E;)LU/F;

    .line 151
    .line 152
    .line 153
    move-result-object v11

    .line 154
    :goto_5
    invoke-virtual {v10}, LU/p;->a()LU/o;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    iput-object v11, v7, LU/o;->k:LU/F;

    .line 159
    .line 160
    new-instance v10, LU/p;

    .line 161
    .line 162
    invoke-direct {v10, v7}, LU/p;-><init>(LU/o;)V

    .line 163
    .line 164
    .line 165
    :cond_8
    if-eqz v12, :cond_9

    .line 166
    .line 167
    iget v7, v10, LU/p;->h:I

    .line 168
    .line 169
    const/4 v9, -0x1

    .line 170
    if-ne v7, v9, :cond_9

    .line 171
    .line 172
    iget v7, v10, LU/p;->i:I

    .line 173
    .line 174
    if-ne v7, v9, :cond_9

    .line 175
    .line 176
    if-eq v8, v9, :cond_9

    .line 177
    .line 178
    invoke-virtual {v10}, LU/p;->a()LU/o;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    iput v8, v7, LU/o;->h:I

    .line 183
    .line 184
    new-instance v10, LU/p;

    .line 185
    .line 186
    invoke-direct {v10, v7}, LU/p;-><init>(LU/o;)V

    .line 187
    .line 188
    .line 189
    :cond_9
    iget-object v7, p0, Lr0/U;->m:Lg0/i;

    .line 190
    .line 191
    invoke-interface {v7, v10}, Lg0/i;->c(LU/p;)I

    .line 192
    .line 193
    .line 194
    move-result v7

    .line 195
    invoke-virtual {v10}, LU/p;->a()LU/o;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    iput v7, v8, LU/o;->N:I

    .line 200
    .line 201
    new-instance v7, LU/p;

    .line 202
    .line 203
    invoke-direct {v7, v8}, LU/p;-><init>(LU/o;)V

    .line 204
    .line 205
    .line 206
    new-instance v8, LU/U;

    .line 207
    .line 208
    invoke-static {v6}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v9

    .line 212
    filled-new-array {v7}, [LU/p;

    .line 213
    .line 214
    .line 215
    move-result-object v10

    .line 216
    invoke-direct {v8, v9, v10}, LU/U;-><init>(Ljava/lang/String;[LU/p;)V

    .line 217
    .line 218
    .line 219
    aput-object v8, v3, v6

    .line 220
    .line 221
    iget-boolean v8, p0, Lr0/U;->R:Z

    .line 222
    .line 223
    iget-boolean v7, v7, LU/p;->t:Z

    .line 224
    .line 225
    or-int/2addr v7, v8

    .line 226
    iput-boolean v7, p0, Lr0/U;->R:Z

    .line 227
    .line 228
    add-int/lit8 v6, v6, 0x1

    .line 229
    .line 230
    goto/16 :goto_1

    .line 231
    .line 232
    :cond_a
    new-instance v2, LB2/b;

    .line 233
    .line 234
    new-instance v4, Lr0/k0;

    .line 235
    .line 236
    invoke-direct {v4, v3}, Lr0/k0;-><init>([LU/U;)V

    .line 237
    .line 238
    .line 239
    invoke-direct {v2, v4, v5}, LB2/b;-><init>(Lr0/k0;[Z)V

    .line 240
    .line 241
    .line 242
    iput-object v2, p0, Lr0/U;->K:LB2/b;

    .line 243
    .line 244
    iget-boolean v2, p0, Lr0/U;->J:Z

    .line 245
    .line 246
    if-eqz v2, :cond_b

    .line 247
    .line 248
    iget-wide v2, p0, Lr0/U;->M:J

    .line 249
    .line 250
    cmp-long v2, v2, v7

    .line 251
    .line 252
    if-nez v2, :cond_b

    .line 253
    .line 254
    iput-wide v0, p0, Lr0/U;->M:J

    .line 255
    .line 256
    new-instance v0, Lr0/N;

    .line 257
    .line 258
    iget-object v1, p0, Lr0/U;->L:Lz0/y;

    .line 259
    .line 260
    invoke-direct {v0, p0, v1}, Lr0/N;-><init>(Lr0/U;Lz0/y;)V

    .line 261
    .line 262
    .line 263
    iput-object v0, p0, Lr0/U;->L:Lz0/y;

    .line 264
    .line 265
    :cond_b
    iget-object v0, p0, Lr0/U;->q:Lr0/W;

    .line 266
    .line 267
    iget-wide v1, p0, Lr0/U;->M:J

    .line 268
    .line 269
    iget-object v3, p0, Lr0/U;->L:Lz0/y;

    .line 270
    .line 271
    iget-boolean v4, p0, Lr0/U;->N:Z

    .line 272
    .line 273
    invoke-virtual {v0, v1, v2, v3, v4}, Lr0/W;->y(JLz0/y;Z)V

    .line 274
    .line 275
    .line 276
    iput-boolean v9, p0, Lr0/U;->H:Z

    .line 277
    .line 278
    iget-object v0, p0, Lr0/U;->B:Lr0/y;

    .line 279
    .line 280
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 281
    .line 282
    .line 283
    invoke-interface {v0, p0}, Lr0/y;->e(Lr0/z;)V

    .line 284
    .line 285
    .line 286
    return-void

    .line 287
    :catchall_0
    move-exception v0

    .line 288
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 289
    throw v0

    .line 290
    :cond_c
    :goto_6
    return-void
.end method

.method public final B(I)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lr0/U;->k()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lr0/U;->K:LB2/b;

    .line 5
    .line 6
    iget-object v1, v0, LB2/b;->o:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, [Z

    .line 9
    .line 10
    aget-boolean v2, v1, p1

    .line 11
    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    iget-object v0, v0, LB2/b;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lr0/k0;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lr0/k0;->a(I)LU/U;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 v2, 0x0

    .line 23
    iget-object v0, v0, LU/U;->d:[LU/p;

    .line 24
    .line 25
    aget-object v5, v0, v2

    .line 26
    .line 27
    iget-object v0, v5, LU/p;->n:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0}, LU/G;->h(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    const/4 v7, 0x0

    .line 34
    iget-wide v8, p0, Lr0/U;->U:J

    .line 35
    .line 36
    iget-object v3, p0, Lr0/U;->o:Lg0/e;

    .line 37
    .line 38
    const/4 v6, 0x0

    .line 39
    invoke-virtual/range {v3 .. v9}, Lg0/e;->b(ILU/p;ILjava/lang/Object;J)V

    .line 40
    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    aput-boolean v0, v1, p1

    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public final C(I)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lr0/U;->k()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lr0/U;->W:Z

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    iget-boolean v0, p0, Lr0/U;->I:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lr0/U;->K:LB2/b;

    .line 13
    .line 14
    iget-object v0, v0, LB2/b;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, [Z

    .line 17
    .line 18
    aget-boolean v0, v0, p1

    .line 19
    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lr0/U;->E:[Lr0/b0;

    .line 23
    .line 24
    aget-object p1, v0, p1

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-virtual {p1, v0}, Lr0/b0;->x(Z)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const-wide/16 v1, 0x0

    .line 35
    .line 36
    iput-wide v1, p0, Lr0/U;->V:J

    .line 37
    .line 38
    iput-boolean v0, p0, Lr0/U;->W:Z

    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    iput-boolean p1, p0, Lr0/U;->Q:Z

    .line 42
    .line 43
    iput-wide v1, p0, Lr0/U;->U:J

    .line 44
    .line 45
    iput v0, p0, Lr0/U;->X:I

    .line 46
    .line 47
    iget-object p1, p0, Lr0/U;->E:[Lr0/b0;

    .line 48
    .line 49
    array-length v1, p1

    .line 50
    move v2, v0

    .line 51
    :goto_0
    if-ge v2, v1, :cond_2

    .line 52
    .line 53
    aget-object v3, p1, v2

    .line 54
    .line 55
    invoke-virtual {v3, v0}, Lr0/b0;->E(Z)V

    .line 56
    .line 57
    .line 58
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    iget-object p1, p0, Lr0/U;->B:Lr0/y;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, p0}, Lr0/d0;->p(Lr0/e0;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_1
    return-void
.end method

.method public final D(Lr0/T;)Lz0/F;
    .locals 5

    .line 1
    iget-object v0, p0, Lr0/U;->E:[Lr0/b0;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_1

    .line 6
    .line 7
    iget-object v2, p0, Lr0/U;->F:[Lr0/T;

    .line 8
    .line 9
    aget-object v2, v2, v1

    .line 10
    .line 11
    invoke-virtual {p1, v2}, Lr0/T;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lr0/U;->E:[Lr0/b0;

    .line 18
    .line 19
    aget-object p1, p1, v1

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-boolean v1, p0, Lr0/U;->G:Z

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v1, "Extractor added new track (id="

    .line 32
    .line 33
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget p1, p1, Lr0/T;->a:I

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p1, ") after finishing tracks."

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const-string v0, "ProgressiveMediaPeriod"

    .line 51
    .line 52
    invoke-static {v0, p1}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, Lz0/n;

    .line 56
    .line 57
    invoke-direct {p1}, Lz0/n;-><init>()V

    .line 58
    .line 59
    .line 60
    return-object p1

    .line 61
    :cond_2
    new-instance v1, Lr0/b0;

    .line 62
    .line 63
    iget-object v2, p0, Lr0/U;->m:Lg0/i;

    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    iget-object v3, p0, Lr0/U;->r:LC1/i;

    .line 69
    .line 70
    iget-object v4, p0, Lr0/U;->p:Lg0/e;

    .line 71
    .line 72
    invoke-direct {v1, v3, v2, v4}, Lr0/b0;-><init>(LC1/i;Lg0/i;Lg0/e;)V

    .line 73
    .line 74
    .line 75
    new-instance v2, Lr0/P;

    .line 76
    .line 77
    invoke-direct {v2, v1}, Lr0/P;-><init>(Lr0/b0;)V

    .line 78
    .line 79
    .line 80
    iput-object p0, v1, Lr0/b0;->f:Lr0/a0;

    .line 81
    .line 82
    iget-object v3, p0, Lr0/U;->F:[Lr0/T;

    .line 83
    .line 84
    add-int/lit8 v4, v0, 0x1

    .line 85
    .line 86
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    check-cast v3, [Lr0/T;

    .line 91
    .line 92
    aput-object p1, v3, v0

    .line 93
    .line 94
    iput-object v3, p0, Lr0/U;->F:[Lr0/T;

    .line 95
    .line 96
    iget-object p1, p0, Lr0/U;->E:[Lr0/b0;

    .line 97
    .line 98
    invoke-static {p1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, [Lr0/b0;

    .line 103
    .line 104
    aput-object v1, p1, v0

    .line 105
    .line 106
    iput-object p1, p0, Lr0/U;->E:[Lr0/b0;

    .line 107
    .line 108
    iget-object p1, p0, Lr0/U;->D:[Lr0/P;

    .line 109
    .line 110
    invoke-static {p1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, [Lr0/P;

    .line 115
    .line 116
    aput-object v2, p1, v0

    .line 117
    .line 118
    iput-object p1, p0, Lr0/U;->D:[Lr0/P;

    .line 119
    .line 120
    return-object v2
.end method

.method public final E(Lz0/y;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lr0/U;->C:LM0/b;

    .line 2
    .line 3
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, LB0/b;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, LB0/b;-><init>(J)V

    .line 15
    .line 16
    .line 17
    :goto_0
    iput-object v0, p0, Lr0/U;->L:Lz0/y;

    .line 18
    .line 19
    invoke-interface {p1}, Lz0/y;->g()J

    .line 20
    .line 21
    .line 22
    move-result-wide v3

    .line 23
    iput-wide v3, p0, Lr0/U;->M:J

    .line 24
    .line 25
    iget-boolean v0, p0, Lr0/U;->T:Z

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-interface {p1}, Lz0/y;->g()J

    .line 31
    .line 32
    .line 33
    move-result-wide v4

    .line 34
    cmp-long v0, v4, v1

    .line 35
    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    move v0, v3

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    :goto_1
    iput-boolean v0, p0, Lr0/U;->N:Z

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    const/4 v3, 0x7

    .line 46
    :cond_2
    iput v3, p0, Lr0/U;->O:I

    .line 47
    .line 48
    iget-boolean v1, p0, Lr0/U;->H:Z

    .line 49
    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    iget-object v1, p0, Lr0/U;->q:Lr0/W;

    .line 53
    .line 54
    iget-wide v2, p0, Lr0/U;->M:J

    .line 55
    .line 56
    invoke-virtual {v1, v2, v3, p1, v0}, Lr0/W;->y(JLz0/y;Z)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    invoke-virtual {p0}, Lr0/U;->A()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final F()V
    .locals 10

    .line 1
    new-instance v0, Lr0/Q;

    .line 2
    .line 3
    iget-object v4, p0, Lr0/U;->w:LC1/i;

    .line 4
    .line 5
    iget-object v6, p0, Lr0/U;->x:LX/f;

    .line 6
    .line 7
    iget-object v2, p0, Lr0/U;->k:Landroid/net/Uri;

    .line 8
    .line 9
    iget-object v3, p0, Lr0/U;->l:LZ/h;

    .line 10
    .line 11
    move-object v5, p0

    .line 12
    move-object v1, p0

    .line 13
    invoke-direct/range {v0 .. v6}, Lr0/Q;-><init>(Lr0/U;Landroid/net/Uri;LZ/h;LC1/i;Lr0/U;LX/f;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v2, v1, Lr0/U;->H:Z

    .line 17
    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0}, Lr0/U;->z()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-static {v2}, La/a;->u(Z)V

    .line 25
    .line 26
    .line 27
    iget-wide v2, v1, Lr0/U;->M:J

    .line 28
    .line 29
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    cmp-long v6, v2, v4

    .line 35
    .line 36
    const/4 v7, 0x1

    .line 37
    if-eqz v6, :cond_0

    .line 38
    .line 39
    iget-wide v8, v1, Lr0/U;->V:J

    .line 40
    .line 41
    cmp-long v2, v8, v2

    .line 42
    .line 43
    if-lez v2, :cond_0

    .line 44
    .line 45
    iput-boolean v7, v1, Lr0/U;->Y:Z

    .line 46
    .line 47
    iput-wide v4, v1, Lr0/U;->V:J

    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    iget-object v2, v1, Lr0/U;->L:Lz0/y;

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    iget-wide v8, v1, Lr0/U;->V:J

    .line 56
    .line 57
    invoke-interface {v2, v8, v9}, Lz0/y;->e(J)Lz0/x;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    iget-object v2, v2, Lz0/x;->a:Lz0/z;

    .line 62
    .line 63
    iget-wide v2, v2, Lz0/z;->b:J

    .line 64
    .line 65
    iget-wide v8, v1, Lr0/U;->V:J

    .line 66
    .line 67
    iget-object v6, v0, Lr0/Q;->p:LU/s;

    .line 68
    .line 69
    iput-wide v2, v6, LU/s;->a:J

    .line 70
    .line 71
    iput-wide v8, v0, Lr0/Q;->s:J

    .line 72
    .line 73
    iput-boolean v7, v0, Lr0/Q;->r:Z

    .line 74
    .line 75
    const/4 v2, 0x0

    .line 76
    iput-boolean v2, v0, Lr0/Q;->v:Z

    .line 77
    .line 78
    iget-object v3, v1, Lr0/U;->E:[Lr0/b0;

    .line 79
    .line 80
    array-length v6, v3

    .line 81
    :goto_0
    if-ge v2, v6, :cond_1

    .line 82
    .line 83
    aget-object v7, v3, v2

    .line 84
    .line 85
    iget-wide v8, v1, Lr0/U;->V:J

    .line 86
    .line 87
    iput-wide v8, v7, Lr0/b0;->t:J

    .line 88
    .line 89
    add-int/lit8 v2, v2, 0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    iput-wide v4, v1, Lr0/U;->V:J

    .line 93
    .line 94
    :cond_2
    invoke-virtual {p0}, Lr0/U;->p()I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    iput v2, v1, Lr0/U;->X:I

    .line 99
    .line 100
    iget-object v2, v1, Lr0/U;->n:Ln0/K;

    .line 101
    .line 102
    iget v3, v1, Lr0/U;->O:I

    .line 103
    .line 104
    invoke-virtual {v2, v3}, Ln0/K;->j(I)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    iget-object v3, v1, Lr0/U;->v:Lv0/n;

    .line 109
    .line 110
    invoke-virtual {v3, v0, p0, v2}, Lv0/n;->f(Lv0/k;Lv0/i;I)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public final G()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lr0/U;->Q:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lr0/U;->z()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/U;->A:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lr0/U;->y:Lr0/M;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final b(JLb0/o0;)J
    .locals 9

    .line 1
    invoke-virtual {p0}, Lr0/U;->k()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lr0/U;->L:Lz0/y;

    .line 5
    .line 6
    invoke-interface {v0}, Lz0/y;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-wide/16 p1, 0x0

    .line 13
    .line 14
    return-wide p1

    .line 15
    :cond_0
    iget-object v0, p0, Lr0/U;->L:Lz0/y;

    .line 16
    .line 17
    invoke-interface {v0, p1, p2}, Lz0/y;->e(J)Lz0/x;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, v0, Lz0/x;->a:Lz0/z;

    .line 22
    .line 23
    iget-wide v5, v1, Lz0/z;->a:J

    .line 24
    .line 25
    iget-object v0, v0, Lz0/x;->b:Lz0/z;

    .line 26
    .line 27
    iget-wide v7, v0, Lz0/z;->a:J

    .line 28
    .line 29
    move-wide v3, p1

    .line 30
    move-object v2, p3

    .line 31
    invoke-virtual/range {v2 .. v8}, Lb0/o0;->a(JJJ)J

    .line 32
    .line 33
    .line 34
    move-result-wide p1

    .line 35
    return-wide p1
.end method

.method public final c()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/U;->v:Lv0/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv0/n;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lr0/U;->x:LX/f;

    .line 10
    .line 11
    monitor-enter v0

    .line 12
    :try_start_0
    iget-boolean v1, v0, LX/f;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw v1

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public final d(Lv0/k;JJLjava/io/IOException;I)Lh1/e;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lr0/Q;

    .line 6
    .line 7
    iget-object v2, v1, Lr0/Q;->l:LZ/y;

    .line 8
    .line 9
    new-instance v3, Lr0/t;

    .line 10
    .line 11
    iget-object v4, v1, Lr0/Q;->t:LZ/k;

    .line 12
    .line 13
    iget-object v5, v2, LZ/y;->m:Landroid/net/Uri;

    .line 14
    .line 15
    iget-object v6, v2, LZ/y;->n:Ljava/util/Map;

    .line 16
    .line 17
    iget-wide v11, v2, LZ/y;->l:J

    .line 18
    .line 19
    move-wide/from16 v7, p2

    .line 20
    .line 21
    move-wide/from16 v9, p4

    .line 22
    .line 23
    invoke-direct/range {v3 .. v12}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 24
    .line 25
    .line 26
    sget-object v2, LX/G;->a:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v2, v0, Lr0/U;->n:Ln0/K;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-object/from16 v2, p6

    .line 34
    .line 35
    :goto_0
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    const/4 v6, 0x1

    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    instance-of v7, v2, LU/H;

    .line 44
    .line 45
    if-nez v7, :cond_1

    .line 46
    .line 47
    instance-of v7, v2, Ljava/io/FileNotFoundException;

    .line 48
    .line 49
    if-nez v7, :cond_1

    .line 50
    .line 51
    instance-of v7, v2, LZ/r;

    .line 52
    .line 53
    if-nez v7, :cond_1

    .line 54
    .line 55
    instance-of v7, v2, Lv0/m;

    .line 56
    .line 57
    if-nez v7, :cond_1

    .line 58
    .line 59
    instance-of v7, v2, LZ/i;

    .line 60
    .line 61
    if-eqz v7, :cond_0

    .line 62
    .line 63
    move-object v7, v2

    .line 64
    check-cast v7, LZ/i;

    .line 65
    .line 66
    iget v7, v7, LZ/i;->k:I

    .line 67
    .line 68
    const/16 v8, 0x7d8

    .line 69
    .line 70
    if-ne v7, v8, :cond_0

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    goto :goto_0

    .line 78
    :cond_1
    :goto_1
    move-wide v7, v4

    .line 79
    goto :goto_2

    .line 80
    :cond_2
    add-int/lit8 v2, p7, -0x1

    .line 81
    .line 82
    mul-int/lit16 v2, v2, 0x3e8

    .line 83
    .line 84
    const/16 v7, 0x1388

    .line 85
    .line 86
    invoke-static {v2, v7}, Ljava/lang/Math;->min(II)I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    int-to-long v7, v2

    .line 91
    :goto_2
    cmp-long v2, v7, v4

    .line 92
    .line 93
    if-nez v2, :cond_3

    .line 94
    .line 95
    sget-object v2, Lv0/n;->p:Lh1/e;

    .line 96
    .line 97
    goto :goto_7

    .line 98
    :cond_3
    invoke-virtual {v0}, Lr0/U;->p()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    iget v9, v0, Lr0/U;->X:I

    .line 103
    .line 104
    const/4 v10, 0x0

    .line 105
    if-le v2, v9, :cond_4

    .line 106
    .line 107
    move v9, v6

    .line 108
    goto :goto_3

    .line 109
    :cond_4
    move v9, v10

    .line 110
    :goto_3
    iget-boolean v11, v0, Lr0/U;->T:Z

    .line 111
    .line 112
    if-nez v11, :cond_8

    .line 113
    .line 114
    iget-object v11, v0, Lr0/U;->L:Lz0/y;

    .line 115
    .line 116
    if-eqz v11, :cond_5

    .line 117
    .line 118
    invoke-interface {v11}, Lz0/y;->g()J

    .line 119
    .line 120
    .line 121
    move-result-wide v11

    .line 122
    cmp-long v4, v11, v4

    .line 123
    .line 124
    if-eqz v4, :cond_5

    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_5
    iget-boolean v2, v0, Lr0/U;->H:Z

    .line 128
    .line 129
    if-eqz v2, :cond_6

    .line 130
    .line 131
    invoke-virtual {v0}, Lr0/U;->G()Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-nez v2, :cond_6

    .line 136
    .line 137
    iput-boolean v6, v0, Lr0/U;->W:Z

    .line 138
    .line 139
    sget-object v2, Lv0/n;->o:Lh1/e;

    .line 140
    .line 141
    goto :goto_7

    .line 142
    :cond_6
    iget-boolean v2, v0, Lr0/U;->H:Z

    .line 143
    .line 144
    iput-boolean v2, v0, Lr0/U;->Q:Z

    .line 145
    .line 146
    const-wide/16 v4, 0x0

    .line 147
    .line 148
    iput-wide v4, v0, Lr0/U;->U:J

    .line 149
    .line 150
    iput v10, v0, Lr0/U;->X:I

    .line 151
    .line 152
    iget-object v2, v0, Lr0/U;->E:[Lr0/b0;

    .line 153
    .line 154
    array-length v11, v2

    .line 155
    move v12, v10

    .line 156
    :goto_4
    if-ge v12, v11, :cond_7

    .line 157
    .line 158
    aget-object v13, v2, v12

    .line 159
    .line 160
    invoke-virtual {v13, v10}, Lr0/b0;->E(Z)V

    .line 161
    .line 162
    .line 163
    add-int/lit8 v12, v12, 0x1

    .line 164
    .line 165
    goto :goto_4

    .line 166
    :cond_7
    iget-object v2, v1, Lr0/Q;->p:LU/s;

    .line 167
    .line 168
    iput-wide v4, v2, LU/s;->a:J

    .line 169
    .line 170
    iput-wide v4, v1, Lr0/Q;->s:J

    .line 171
    .line 172
    iput-boolean v6, v1, Lr0/Q;->r:Z

    .line 173
    .line 174
    iput-boolean v10, v1, Lr0/Q;->v:Z

    .line 175
    .line 176
    goto :goto_6

    .line 177
    :cond_8
    :goto_5
    iput v2, v0, Lr0/U;->X:I

    .line 178
    .line 179
    :goto_6
    new-instance v2, Lh1/e;

    .line 180
    .line 181
    invoke-direct {v2, v9, v7, v8, v10}, Lh1/e;-><init>(IJZ)V

    .line 182
    .line 183
    .line 184
    :goto_7
    invoke-virtual {v2}, Lh1/e;->a()Z

    .line 185
    .line 186
    .line 187
    move-result v4

    .line 188
    xor-int/lit8 v15, v4, 0x1

    .line 189
    .line 190
    iget-wide v10, v1, Lr0/Q;->s:J

    .line 191
    .line 192
    iget-wide v12, v0, Lr0/U;->M:J

    .line 193
    .line 194
    move-object v4, v3

    .line 195
    iget-object v3, v0, Lr0/U;->o:Lg0/e;

    .line 196
    .line 197
    const/4 v5, 0x1

    .line 198
    const/4 v6, -0x1

    .line 199
    const/4 v7, 0x0

    .line 200
    const/4 v8, 0x0

    .line 201
    const/4 v9, 0x0

    .line 202
    move-object/from16 v14, p6

    .line 203
    .line 204
    invoke-virtual/range {v3 .. v15}, Lg0/e;->f(Lr0/t;IILU/p;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 205
    .line 206
    .line 207
    return-object v2
.end method

.method public final e(Lv0/k;JJI)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lr0/Q;

    .line 6
    .line 7
    iget-object v2, v1, Lr0/Q;->l:LZ/y;

    .line 8
    .line 9
    if-nez p6, :cond_0

    .line 10
    .line 11
    new-instance v2, Lr0/t;

    .line 12
    .line 13
    iget-object v3, v1, Lr0/Q;->t:LZ/k;

    .line 14
    .line 15
    move-wide/from16 v8, p2

    .line 16
    .line 17
    invoke-direct {v2, v3, v8, v9}, Lr0/t;-><init>(LZ/k;J)V

    .line 18
    .line 19
    .line 20
    move-object v6, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-wide/from16 v8, p2

    .line 23
    .line 24
    new-instance v4, Lr0/t;

    .line 25
    .line 26
    iget-object v5, v1, Lr0/Q;->t:LZ/k;

    .line 27
    .line 28
    iget-object v6, v2, LZ/y;->m:Landroid/net/Uri;

    .line 29
    .line 30
    iget-object v7, v2, LZ/y;->n:Ljava/util/Map;

    .line 31
    .line 32
    iget-wide v12, v2, LZ/y;->l:J

    .line 33
    .line 34
    move-wide/from16 v10, p4

    .line 35
    .line 36
    invoke-direct/range {v4 .. v13}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 37
    .line 38
    .line 39
    move-object v6, v4

    .line 40
    :goto_0
    iget-wide v12, v1, Lr0/Q;->s:J

    .line 41
    .line 42
    iget-wide v14, v0, Lr0/U;->M:J

    .line 43
    .line 44
    iget-object v5, v0, Lr0/U;->o:Lg0/e;

    .line 45
    .line 46
    const/4 v7, 0x1

    .line 47
    const/4 v8, -0x1

    .line 48
    const/4 v9, 0x0

    .line 49
    const/4 v10, 0x0

    .line 50
    const/4 v11, 0x0

    .line 51
    move/from16 v16, p6

    .line 52
    .line 53
    invoke-virtual/range {v5 .. v16}, Lg0/e;->h(Lr0/t;IILU/p;ILjava/lang/Object;JJI)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final f()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lr0/U;->G:Z

    .line 3
    .line 4
    iget-object v0, p0, Lr0/U;->A:Landroid/os/Handler;

    .line 5
    .line 6
    iget-object v1, p0, Lr0/U;->y:Lr0/M;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final g(Lv0/k;JJZ)V
    .locals 12

    .line 1
    check-cast p1, Lr0/Q;

    .line 2
    .line 3
    iget-object v0, p1, Lr0/Q;->l:LZ/y;

    .line 4
    .line 5
    new-instance v1, Lr0/t;

    .line 6
    .line 7
    iget-object v2, p1, Lr0/Q;->t:LZ/k;

    .line 8
    .line 9
    iget-object v3, v0, LZ/y;->m:Landroid/net/Uri;

    .line 10
    .line 11
    iget-object v4, v0, LZ/y;->n:Ljava/util/Map;

    .line 12
    .line 13
    iget-wide v9, v0, LZ/y;->l:J

    .line 14
    .line 15
    move-wide v5, p2

    .line 16
    move-wide/from16 v7, p4

    .line 17
    .line 18
    invoke-direct/range {v1 .. v10}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lr0/U;->n:Ln0/K;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget-wide v8, p1, Lr0/Q;->s:J

    .line 27
    .line 28
    iget-wide v10, p0, Lr0/U;->M:J

    .line 29
    .line 30
    move-object v2, v1

    .line 31
    iget-object v1, p0, Lr0/U;->o:Lg0/e;

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, -0x1

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    invoke-virtual/range {v1 .. v11}, Lg0/e;->c(Lr0/t;IILU/p;ILjava/lang/Object;JJ)V

    .line 39
    .line 40
    .line 41
    if-nez p6, :cond_1

    .line 42
    .line 43
    iget-object p1, p0, Lr0/U;->E:[Lr0/b0;

    .line 44
    .line 45
    array-length v0, p1

    .line 46
    const/4 v1, 0x0

    .line 47
    move v2, v1

    .line 48
    :goto_0
    if-ge v2, v0, :cond_0

    .line 49
    .line 50
    aget-object v3, p1, v2

    .line 51
    .line 52
    invoke-virtual {v3, v1}, Lr0/b0;->E(Z)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget p1, p0, Lr0/U;->S:I

    .line 59
    .line 60
    if-lez p1, :cond_1

    .line 61
    .line 62
    iget-object p1, p0, Lr0/U;->B:Lr0/y;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, p0}, Lr0/d0;->p(Lr0/e0;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    return-void
.end method

.method public final h()V
    .locals 4

    .line 1
    iget-object v0, p0, Lr0/U;->E:[Lr0/b0;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    invoke-virtual {v3}, Lr0/b0;->D()V

    .line 10
    .line 11
    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lr0/U;->w:LC1/i;

    .line 16
    .line 17
    iget-object v1, v0, LC1/i;->m:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Lz0/o;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {v1}, Lz0/o;->release()V

    .line 25
    .line 26
    .line 27
    iput-object v2, v0, LC1/i;->m:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    iput-object v2, v0, LC1/i;->n:Ljava/lang/Object;

    .line 30
    .line 31
    return-void
.end method

.method public final i()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lr0/U;->q()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final j()J
    .locals 3

    .line 1
    iget-boolean v0, p0, Lr0/U;->R:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lr0/U;->R:Z

    .line 7
    .line 8
    iget-wide v0, p0, Lr0/U;->U:J

    .line 9
    .line 10
    return-wide v0

    .line 11
    :cond_0
    iget-boolean v0, p0, Lr0/U;->Q:Z

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-boolean v0, p0, Lr0/U;->Y:Z

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lr0/U;->p()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget v2, p0, Lr0/U;->X:I

    .line 24
    .line 25
    if-le v0, v2, :cond_2

    .line 26
    .line 27
    :cond_1
    iput-boolean v1, p0, Lr0/U;->Q:Z

    .line 28
    .line 29
    iget-wide v0, p0, Lr0/U;->U:J

    .line 30
    .line 31
    return-wide v0

    .line 32
    :cond_2
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    return-wide v0
.end method

.method public final k()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lr0/U;->H:Z

    .line 2
    .line 3
    invoke-static {v0}, La/a;->u(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lr0/U;->K:LB2/b;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lr0/U;->L:Lz0/y;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final l()Lr0/k0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr0/U;->k()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lr0/U;->K:LB2/b;

    .line 5
    .line 6
    iget-object v0, v0, LB2/b;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lr0/k0;

    .line 9
    .line 10
    return-object v0
.end method

.method public final m(Lr0/y;J)V
    .locals 5

    .line 1
    iput-object p1, p0, Lr0/U;->B:Lr0/y;

    .line 2
    .line 3
    iget-object p1, p0, Lr0/U;->t:LU/p;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v1, v0}, Lr0/U;->u(II)Lz0/F;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p1}, Lz0/F;->a(LU/p;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lz0/w;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    new-array v2, v0, [J

    .line 20
    .line 21
    const-wide/16 v3, 0x0

    .line 22
    .line 23
    aput-wide v3, v2, v1

    .line 24
    .line 25
    new-array v0, v0, [J

    .line 26
    .line 27
    aput-wide v3, v0, v1

    .line 28
    .line 29
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    invoke-direct {p1, v3, v4, v2, v0}, Lz0/w;-><init>(J[J[J)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lr0/U;->E(Lz0/y;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lr0/U;->f()V

    .line 41
    .line 42
    .line 43
    iput-wide p2, p0, Lr0/U;->V:J

    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    iget-object p1, p0, Lr0/U;->x:LX/f;

    .line 47
    .line 48
    invoke-virtual {p1}, LX/f;->c()Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lr0/U;->F()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final n([Lu0/r;[Z[Lr0/c0;[ZJ)J
    .locals 8

    .line 1
    invoke-virtual {p0}, Lr0/U;->k()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lr0/U;->K:LB2/b;

    .line 5
    .line 6
    iget-object v1, v0, LB2/b;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Lr0/k0;

    .line 9
    .line 10
    iget-object v0, v0, LB2/b;->n:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, [Z

    .line 13
    .line 14
    iget v2, p0, Lr0/U;->S:I

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    move v4, v3

    .line 18
    :goto_0
    array-length v5, p1

    .line 19
    const/4 v6, 0x1

    .line 20
    if-ge v4, v5, :cond_2

    .line 21
    .line 22
    aget-object v5, p3, v4

    .line 23
    .line 24
    if-eqz v5, :cond_1

    .line 25
    .line 26
    aget-object v7, p1, v4

    .line 27
    .line 28
    if-eqz v7, :cond_0

    .line 29
    .line 30
    aget-boolean v7, p2, v4

    .line 31
    .line 32
    if-nez v7, :cond_1

    .line 33
    .line 34
    :cond_0
    check-cast v5, Lr0/S;

    .line 35
    .line 36
    iget v5, v5, Lr0/S;->k:I

    .line 37
    .line 38
    aget-boolean v7, v0, v5

    .line 39
    .line 40
    invoke-static {v7}, La/a;->u(Z)V

    .line 41
    .line 42
    .line 43
    iget v7, p0, Lr0/U;->S:I

    .line 44
    .line 45
    sub-int/2addr v7, v6

    .line 46
    iput v7, p0, Lr0/U;->S:I

    .line 47
    .line 48
    aput-boolean v3, v0, v5

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    aput-object v5, p3, v4

    .line 52
    .line 53
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iget-boolean p2, p0, Lr0/U;->P:Z

    .line 57
    .line 58
    if-eqz p2, :cond_4

    .line 59
    .line 60
    if-nez v2, :cond_3

    .line 61
    .line 62
    :goto_1
    move p2, v6

    .line 63
    goto :goto_2

    .line 64
    :cond_3
    move p2, v3

    .line 65
    goto :goto_2

    .line 66
    :cond_4
    const-wide/16 v4, 0x0

    .line 67
    .line 68
    cmp-long p2, p5, v4

    .line 69
    .line 70
    if-eqz p2, :cond_3

    .line 71
    .line 72
    iget-boolean p2, p0, Lr0/U;->J:Z

    .line 73
    .line 74
    if-nez p2, :cond_3

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :goto_2
    move v2, v3

    .line 78
    :goto_3
    array-length v4, p1

    .line 79
    if-ge v2, v4, :cond_9

    .line 80
    .line 81
    aget-object v4, p3, v2

    .line 82
    .line 83
    if-nez v4, :cond_8

    .line 84
    .line 85
    aget-object v4, p1, v2

    .line 86
    .line 87
    if-eqz v4, :cond_8

    .line 88
    .line 89
    invoke-interface {v4}, Lu0/r;->length()I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-ne v5, v6, :cond_5

    .line 94
    .line 95
    move v5, v6

    .line 96
    goto :goto_4

    .line 97
    :cond_5
    move v5, v3

    .line 98
    :goto_4
    invoke-static {v5}, La/a;->u(Z)V

    .line 99
    .line 100
    .line 101
    invoke-interface {v4, v3}, Lu0/r;->e(I)I

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-nez v5, :cond_6

    .line 106
    .line 107
    move v5, v6

    .line 108
    goto :goto_5

    .line 109
    :cond_6
    move v5, v3

    .line 110
    :goto_5
    invoke-static {v5}, La/a;->u(Z)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v4}, Lu0/r;->j()LU/U;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    invoke-virtual {v1, v5}, Lr0/k0;->b(LU/U;)I

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    aget-boolean v7, v0, v5

    .line 122
    .line 123
    xor-int/2addr v7, v6

    .line 124
    invoke-static {v7}, La/a;->u(Z)V

    .line 125
    .line 126
    .line 127
    iget v7, p0, Lr0/U;->S:I

    .line 128
    .line 129
    add-int/2addr v7, v6

    .line 130
    iput v7, p0, Lr0/U;->S:I

    .line 131
    .line 132
    aput-boolean v6, v0, v5

    .line 133
    .line 134
    iget-boolean v7, p0, Lr0/U;->R:Z

    .line 135
    .line 136
    invoke-interface {v4}, Lu0/r;->k()LU/p;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    iget-boolean v4, v4, LU/p;->t:Z

    .line 141
    .line 142
    or-int/2addr v4, v7

    .line 143
    iput-boolean v4, p0, Lr0/U;->R:Z

    .line 144
    .line 145
    new-instance v4, Lr0/S;

    .line 146
    .line 147
    invoke-direct {v4, p0, v5}, Lr0/S;-><init>(Lr0/U;I)V

    .line 148
    .line 149
    .line 150
    aput-object v4, p3, v2

    .line 151
    .line 152
    aput-boolean v6, p4, v2

    .line 153
    .line 154
    if-nez p2, :cond_8

    .line 155
    .line 156
    iget-object p2, p0, Lr0/U;->E:[Lr0/b0;

    .line 157
    .line 158
    aget-object p2, p2, v5

    .line 159
    .line 160
    invoke-virtual {p2}, Lr0/b0;->t()I

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    if-eqz v4, :cond_7

    .line 165
    .line 166
    invoke-virtual {p2, p5, p6, v6}, Lr0/b0;->G(JZ)Z

    .line 167
    .line 168
    .line 169
    move-result p2

    .line 170
    if-nez p2, :cond_7

    .line 171
    .line 172
    move p2, v6

    .line 173
    goto :goto_6

    .line 174
    :cond_7
    move p2, v3

    .line 175
    :cond_8
    :goto_6
    add-int/lit8 v2, v2, 0x1

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_9
    iget p1, p0, Lr0/U;->S:I

    .line 179
    .line 180
    if-nez p1, :cond_c

    .line 181
    .line 182
    iput-boolean v3, p0, Lr0/U;->W:Z

    .line 183
    .line 184
    iput-boolean v3, p0, Lr0/U;->Q:Z

    .line 185
    .line 186
    iput-boolean v3, p0, Lr0/U;->R:Z

    .line 187
    .line 188
    iget-object p1, p0, Lr0/U;->v:Lv0/n;

    .line 189
    .line 190
    invoke-virtual {p1}, Lv0/n;->d()Z

    .line 191
    .line 192
    .line 193
    move-result p2

    .line 194
    if-eqz p2, :cond_b

    .line 195
    .line 196
    iget-object p2, p0, Lr0/U;->E:[Lr0/b0;

    .line 197
    .line 198
    array-length p3, p2

    .line 199
    :goto_7
    if-ge v3, p3, :cond_a

    .line 200
    .line 201
    aget-object p4, p2, v3

    .line 202
    .line 203
    invoke-virtual {p4}, Lr0/b0;->k()V

    .line 204
    .line 205
    .line 206
    add-int/lit8 v3, v3, 0x1

    .line 207
    .line 208
    goto :goto_7

    .line 209
    :cond_a
    invoke-virtual {p1}, Lv0/n;->b()V

    .line 210
    .line 211
    .line 212
    goto :goto_a

    .line 213
    :cond_b
    iput-boolean v3, p0, Lr0/U;->Y:Z

    .line 214
    .line 215
    iget-object p1, p0, Lr0/U;->E:[Lr0/b0;

    .line 216
    .line 217
    array-length p2, p1

    .line 218
    move p3, v3

    .line 219
    :goto_8
    if-ge p3, p2, :cond_e

    .line 220
    .line 221
    aget-object p4, p1, p3

    .line 222
    .line 223
    invoke-virtual {p4, v3}, Lr0/b0;->E(Z)V

    .line 224
    .line 225
    .line 226
    add-int/lit8 p3, p3, 0x1

    .line 227
    .line 228
    goto :goto_8

    .line 229
    :cond_c
    if-eqz p2, :cond_e

    .line 230
    .line 231
    invoke-virtual {p0, p5, p6}, Lr0/U;->t(J)J

    .line 232
    .line 233
    .line 234
    move-result-wide p5

    .line 235
    :goto_9
    array-length p1, p3

    .line 236
    if-ge v3, p1, :cond_e

    .line 237
    .line 238
    aget-object p1, p3, v3

    .line 239
    .line 240
    if-eqz p1, :cond_d

    .line 241
    .line 242
    aput-boolean v6, p4, v3

    .line 243
    .line 244
    :cond_d
    add-int/lit8 v3, v3, 0x1

    .line 245
    .line 246
    goto :goto_9

    .line 247
    :cond_e
    :goto_a
    iput-boolean v6, p0, Lr0/U;->P:Z

    .line 248
    .line 249
    return-wide p5
.end method

.method public final o(Lz0/y;)V
    .locals 2

    .line 1
    new-instance v0, Lio/sentry/android/ndk/a;

    .line 2
    .line 3
    const/16 v1, 0x14

    .line 4
    .line 5
    invoke-direct {v0, v1, p0, p1}, Lio/sentry/android/ndk/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lr0/U;->A:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final p()I
    .locals 6

    .line 1
    iget-object v0, p0, Lr0/U;->E:[Lr0/b0;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    .line 8
    aget-object v4, v0, v2

    .line 9
    .line 10
    iget v5, v4, Lr0/b0;->q:I

    .line 11
    .line 12
    iget v4, v4, Lr0/b0;->p:I

    .line 13
    .line 14
    add-int/2addr v5, v4

    .line 15
    add-int/2addr v3, v5

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return v3
.end method

.method public final q()J
    .locals 11

    .line 1
    invoke-virtual {p0}, Lr0/U;->k()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lr0/U;->Y:Z

    .line 5
    .line 6
    const-wide/high16 v1, -0x8000000000000000L

    .line 7
    .line 8
    if-nez v0, :cond_7

    .line 9
    .line 10
    iget v0, p0, Lr0/U;->S:I

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_2

    .line 15
    :cond_0
    invoke-virtual {p0}, Lr0/U;->z()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-wide v0, p0, Lr0/U;->V:J

    .line 22
    .line 23
    return-wide v0

    .line 24
    :cond_1
    iget-boolean v0, p0, Lr0/U;->I:Z

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    const-wide v4, 0x7fffffffffffffffL

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    iget-object v0, p0, Lr0/U;->E:[Lr0/b0;

    .line 35
    .line 36
    array-length v0, v0

    .line 37
    move v6, v3

    .line 38
    move-wide v7, v4

    .line 39
    :goto_0
    if-ge v6, v0, :cond_4

    .line 40
    .line 41
    iget-object v9, p0, Lr0/U;->K:LB2/b;

    .line 42
    .line 43
    iget-object v10, v9, LB2/b;->m:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v10, [Z

    .line 46
    .line 47
    aget-boolean v10, v10, v6

    .line 48
    .line 49
    if-eqz v10, :cond_2

    .line 50
    .line 51
    iget-object v9, v9, LB2/b;->n:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v9, [Z

    .line 54
    .line 55
    aget-boolean v9, v9, v6

    .line 56
    .line 57
    if-eqz v9, :cond_2

    .line 58
    .line 59
    iget-object v9, p0, Lr0/U;->E:[Lr0/b0;

    .line 60
    .line 61
    aget-object v9, v9, v6

    .line 62
    .line 63
    monitor-enter v9

    .line 64
    :try_start_0
    iget-boolean v10, v9, Lr0/b0;->w:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    .line 66
    monitor-exit v9

    .line 67
    if-nez v10, :cond_2

    .line 68
    .line 69
    iget-object v9, p0, Lr0/U;->E:[Lr0/b0;

    .line 70
    .line 71
    aget-object v9, v9, v6

    .line 72
    .line 73
    invoke-virtual {v9}, Lr0/b0;->q()J

    .line 74
    .line 75
    .line 76
    move-result-wide v9

    .line 77
    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->min(JJ)J

    .line 78
    .line 79
    .line 80
    move-result-wide v7

    .line 81
    goto :goto_1

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    :try_start_1
    monitor-exit v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    throw v0

    .line 85
    :cond_2
    :goto_1
    add-int/lit8 v6, v6, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    move-wide v7, v4

    .line 89
    :cond_4
    cmp-long v0, v7, v4

    .line 90
    .line 91
    if-nez v0, :cond_5

    .line 92
    .line 93
    invoke-virtual {p0, v3}, Lr0/U;->y(Z)J

    .line 94
    .line 95
    .line 96
    move-result-wide v7

    .line 97
    :cond_5
    cmp-long v0, v7, v1

    .line 98
    .line 99
    if-nez v0, :cond_6

    .line 100
    .line 101
    iget-wide v0, p0, Lr0/U;->U:J

    .line 102
    .line 103
    return-wide v0

    .line 104
    :cond_6
    return-wide v7

    .line 105
    :cond_7
    :goto_2
    return-wide v1
.end method

.method public final r()V
    .locals 3

    .line 1
    iget-object v0, p0, Lr0/U;->n:Ln0/K;

    .line 2
    .line 3
    iget v1, p0, Lr0/U;->O:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ln0/K;->j(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lr0/U;->v:Lv0/n;

    .line 10
    .line 11
    iget-object v2, v1, Lv0/n;->m:Ljava/io/IOException;

    .line 12
    .line 13
    if-nez v2, :cond_5

    .line 14
    .line 15
    iget-object v1, v1, Lv0/n;->l:Lv0/j;

    .line 16
    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    const/high16 v2, -0x80000000

    .line 20
    .line 21
    if-ne v0, v2, :cond_0

    .line 22
    .line 23
    iget v0, v1, Lv0/j;->k:I

    .line 24
    .line 25
    :cond_0
    iget-object v2, v1, Lv0/j;->o:Ljava/io/IOException;

    .line 26
    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    iget v1, v1, Lv0/j;->p:I

    .line 30
    .line 31
    if-gt v1, v0, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    throw v2

    .line 35
    :cond_2
    :goto_0
    iget-boolean v0, p0, Lr0/U;->Y:Z

    .line 36
    .line 37
    if-eqz v0, :cond_4

    .line 38
    .line 39
    iget-boolean v0, p0, Lr0/U;->H:Z

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_3
    const-string v0, "Loading finished before preparation is complete."

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    invoke-static {v1, v0}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    throw v0

    .line 52
    :cond_4
    :goto_1
    return-void

    .line 53
    :cond_5
    throw v2
.end method

.method public final s(Lb0/P;)Z
    .locals 1

    .line 1
    iget-boolean p1, p0, Lr0/U;->Y:Z

    .line 2
    .line 3
    if-nez p1, :cond_3

    .line 4
    .line 5
    iget-object p1, p0, Lr0/U;->v:Lv0/n;

    .line 6
    .line 7
    invoke-virtual {p1}, Lv0/n;->c()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_3

    .line 12
    .line 13
    iget-boolean v0, p0, Lr0/U;->W:Z

    .line 14
    .line 15
    if-nez v0, :cond_3

    .line 16
    .line 17
    iget-boolean v0, p0, Lr0/U;->H:Z

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lr0/U;->t:LU/p;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    :cond_0
    iget v0, p0, Lr0/U;->S:I

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v0, p0, Lr0/U;->x:LX/f;

    .line 31
    .line 32
    invoke-virtual {v0}, LX/f;->c()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p1}, Lv0/n;->d()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lr0/U;->F()V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    return p1

    .line 47
    :cond_2
    return v0

    .line 48
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 49
    return p1
.end method

.method public final t(J)J
    .locals 10

    .line 1
    invoke-virtual {p0}, Lr0/U;->k()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lr0/U;->K:LB2/b;

    .line 5
    .line 6
    iget-object v0, v0, LB2/b;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, [Z

    .line 9
    .line 10
    iget-object v1, p0, Lr0/U;->L:Lz0/y;

    .line 11
    .line 12
    invoke-interface {v1}, Lz0/y;->d()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const-wide/16 p1, 0x0

    .line 20
    .line 21
    :goto_0
    const/4 v1, 0x0

    .line 22
    iput-boolean v1, p0, Lr0/U;->Q:Z

    .line 23
    .line 24
    iget-wide v2, p0, Lr0/U;->U:J

    .line 25
    .line 26
    cmp-long v2, v2, p1

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    if-nez v2, :cond_1

    .line 30
    .line 31
    move v2, v3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v2, v1

    .line 34
    :goto_1
    iput-wide p1, p0, Lr0/U;->U:J

    .line 35
    .line 36
    invoke-virtual {p0}, Lr0/U;->z()Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_2

    .line 41
    .line 42
    iput-wide p1, p0, Lr0/U;->V:J

    .line 43
    .line 44
    return-wide p1

    .line 45
    :cond_2
    iget v4, p0, Lr0/U;->O:I

    .line 46
    .line 47
    const/4 v5, 0x7

    .line 48
    iget-object v6, p0, Lr0/U;->v:Lv0/n;

    .line 49
    .line 50
    if-eq v4, v5, :cond_9

    .line 51
    .line 52
    iget-boolean v4, p0, Lr0/U;->Y:Z

    .line 53
    .line 54
    if-nez v4, :cond_3

    .line 55
    .line 56
    invoke-virtual {v6}, Lv0/n;->d()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_9

    .line 61
    .line 62
    :cond_3
    iget-object v4, p0, Lr0/U;->E:[Lr0/b0;

    .line 63
    .line 64
    array-length v4, v4

    .line 65
    move v5, v1

    .line 66
    :goto_2
    if-ge v5, v4, :cond_8

    .line 67
    .line 68
    iget-object v7, p0, Lr0/U;->E:[Lr0/b0;

    .line 69
    .line 70
    aget-object v7, v7, v5

    .line 71
    .line 72
    iget-object v8, p0, Lr0/U;->D:[Lr0/P;

    .line 73
    .line 74
    aget-object v8, v8, v5

    .line 75
    .line 76
    iget-object v8, v8, Lr0/P;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 77
    .line 78
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    sget-object v9, Lr0/O;->k:Lr0/O;

    .line 83
    .line 84
    if-ne v8, v9, :cond_7

    .line 85
    .line 86
    invoke-virtual {v7}, Lr0/b0;->t()I

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    if-nez v8, :cond_4

    .line 91
    .line 92
    if-eqz v2, :cond_4

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_4
    iget-boolean v8, p0, Lr0/U;->J:Z

    .line 96
    .line 97
    if-eqz v8, :cond_5

    .line 98
    .line 99
    iget v8, v7, Lr0/b0;->q:I

    .line 100
    .line 101
    invoke-virtual {v7, v8}, Lr0/b0;->F(I)Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    goto :goto_3

    .line 106
    :cond_5
    iget-boolean v8, p0, Lr0/U;->Y:Z

    .line 107
    .line 108
    invoke-virtual {v7, p1, p2, v8}, Lr0/b0;->G(JZ)Z

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    :goto_3
    if-nez v7, :cond_7

    .line 113
    .line 114
    aget-boolean v7, v0, v5

    .line 115
    .line 116
    if-nez v7, :cond_6

    .line 117
    .line 118
    iget-boolean v7, p0, Lr0/U;->I:Z

    .line 119
    .line 120
    if-nez v7, :cond_7

    .line 121
    .line 122
    :cond_6
    move v3, v1

    .line 123
    goto :goto_5

    .line 124
    :cond_7
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_8
    :goto_5
    if-eqz v3, :cond_9

    .line 128
    .line 129
    goto :goto_8

    .line 130
    :cond_9
    iput-boolean v1, p0, Lr0/U;->W:Z

    .line 131
    .line 132
    iput-wide p1, p0, Lr0/U;->V:J

    .line 133
    .line 134
    iput-boolean v1, p0, Lr0/U;->Y:Z

    .line 135
    .line 136
    iput-boolean v1, p0, Lr0/U;->R:Z

    .line 137
    .line 138
    invoke-virtual {v6}, Lv0/n;->d()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_b

    .line 143
    .line 144
    iget-object v0, p0, Lr0/U;->E:[Lr0/b0;

    .line 145
    .line 146
    array-length v2, v0

    .line 147
    :goto_6
    if-ge v1, v2, :cond_a

    .line 148
    .line 149
    aget-object v3, v0, v1

    .line 150
    .line 151
    invoke-virtual {v3}, Lr0/b0;->k()V

    .line 152
    .line 153
    .line 154
    add-int/lit8 v1, v1, 0x1

    .line 155
    .line 156
    goto :goto_6

    .line 157
    :cond_a
    invoke-virtual {v6}, Lv0/n;->b()V

    .line 158
    .line 159
    .line 160
    return-wide p1

    .line 161
    :cond_b
    const/4 v0, 0x0

    .line 162
    iput-object v0, v6, Lv0/n;->m:Ljava/io/IOException;

    .line 163
    .line 164
    iget-object v0, p0, Lr0/U;->E:[Lr0/b0;

    .line 165
    .line 166
    array-length v2, v0

    .line 167
    move v3, v1

    .line 168
    :goto_7
    if-ge v3, v2, :cond_c

    .line 169
    .line 170
    aget-object v4, v0, v3

    .line 171
    .line 172
    invoke-virtual {v4, v1}, Lr0/b0;->E(Z)V

    .line 173
    .line 174
    .line 175
    add-int/lit8 v3, v3, 0x1

    .line 176
    .line 177
    goto :goto_7

    .line 178
    :cond_c
    :goto_8
    return-wide p1
.end method

.method public final u(II)Lz0/F;
    .locals 1

    .line 1
    new-instance p2, Lr0/T;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p2, p1, v0}, Lr0/T;-><init>(IZ)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lr0/U;->D(Lr0/T;)Lz0/F;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final v(J)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lr0/U;->J:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {p0}, Lr0/U;->k()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lr0/U;->z()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    iget-object v0, p0, Lr0/U;->K:LB2/b;

    .line 17
    .line 18
    iget-object v0, v0, LB2/b;->n:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, [Z

    .line 21
    .line 22
    iget-object v1, p0, Lr0/U;->E:[Lr0/b0;

    .line 23
    .line 24
    array-length v1, v1

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    if-ge v2, v1, :cond_2

    .line 27
    .line 28
    iget-object v3, p0, Lr0/U;->E:[Lr0/b0;

    .line 29
    .line 30
    aget-object v3, v3, v2

    .line 31
    .line 32
    aget-boolean v4, v0, v2

    .line 33
    .line 34
    invoke-virtual {v3, p1, p2, v4}, Lr0/b0;->j(JZ)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    :goto_1
    return-void
.end method

.method public final w(Lv0/k;JJ)V
    .locals 13

    .line 1
    check-cast p1, Lr0/Q;

    .line 2
    .line 3
    iget-wide v0, p0, Lr0/U;->M:J

    .line 4
    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v0, v0, v2

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lr0/U;->L:Lz0/y;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Lr0/U;->y(Z)J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    const-wide/high16 v4, -0x8000000000000000L

    .line 24
    .line 25
    cmp-long v0, v2, v4

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    const-wide/16 v2, 0x0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-wide/16 v4, 0x2710

    .line 33
    .line 34
    add-long/2addr v2, v4

    .line 35
    :goto_0
    iput-wide v2, p0, Lr0/U;->M:J

    .line 36
    .line 37
    iget-object v0, p0, Lr0/U;->L:Lz0/y;

    .line 38
    .line 39
    iget-boolean v4, p0, Lr0/U;->N:Z

    .line 40
    .line 41
    iget-object v5, p0, Lr0/U;->q:Lr0/W;

    .line 42
    .line 43
    invoke-virtual {v5, v2, v3, v0, v4}, Lr0/W;->y(JLz0/y;Z)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v0, p1, Lr0/Q;->l:LZ/y;

    .line 47
    .line 48
    new-instance v2, Lr0/t;

    .line 49
    .line 50
    iget-object v3, p1, Lr0/Q;->t:LZ/k;

    .line 51
    .line 52
    iget-object v4, v0, LZ/y;->m:Landroid/net/Uri;

    .line 53
    .line 54
    iget-object v5, v0, LZ/y;->n:Ljava/util/Map;

    .line 55
    .line 56
    iget-wide v10, v0, LZ/y;->l:J

    .line 57
    .line 58
    move-wide v6, p2

    .line 59
    move-wide/from16 v8, p4

    .line 60
    .line 61
    invoke-direct/range {v2 .. v11}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lr0/U;->n:Ln0/K;

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    iget-wide v9, p1, Lr0/Q;->s:J

    .line 70
    .line 71
    iget-wide v11, p0, Lr0/U;->M:J

    .line 72
    .line 73
    move-object v3, v2

    .line 74
    iget-object v2, p0, Lr0/U;->o:Lg0/e;

    .line 75
    .line 76
    const/4 v4, 0x1

    .line 77
    const/4 v5, -0x1

    .line 78
    const/4 v6, 0x0

    .line 79
    const/4 v7, 0x0

    .line 80
    const/4 v8, 0x0

    .line 81
    invoke-virtual/range {v2 .. v12}, Lg0/e;->e(Lr0/t;IILU/p;ILjava/lang/Object;JJ)V

    .line 82
    .line 83
    .line 84
    iput-boolean v1, p0, Lr0/U;->Y:Z

    .line 85
    .line 86
    iget-object p1, p0, Lr0/U;->B:Lr0/y;

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    invoke-interface {p1, p0}, Lr0/d0;->p(Lr0/e0;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final x(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public final y(Z)J
    .locals 5

    .line 1
    const-wide/high16 v0, -0x8000000000000000L

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    iget-object v3, p0, Lr0/U;->E:[Lr0/b0;

    .line 5
    .line 6
    array-length v3, v3

    .line 7
    if-ge v2, v3, :cond_2

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    iget-object v3, p0, Lr0/U;->K:LB2/b;

    .line 12
    .line 13
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v3, v3, LB2/b;->n:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v3, [Z

    .line 19
    .line 20
    aget-boolean v3, v3, v2

    .line 21
    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    :cond_0
    iget-object v3, p0, Lr0/U;->E:[Lr0/b0;

    .line 25
    .line 26
    aget-object v3, v3, v2

    .line 27
    .line 28
    invoke-virtual {v3}, Lr0/b0;->q()J

    .line 29
    .line 30
    .line 31
    move-result-wide v3

    .line 32
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    return-wide v0
.end method

.method public final z()Z
    .locals 4

    .line 1
    iget-wide v0, p0, Lr0/U;->V:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v0, v0, v2

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method
