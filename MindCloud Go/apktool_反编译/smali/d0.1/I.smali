.class public final Ld0/I;
.super Lk0/r;
.source "SourceFile"

# interfaces
.implements Lb0/Q;


# instance fields
.field public final R0:Landroid/content/Context;

.field public final S0:Ld0/o;

.field public final T0:Ld0/G;

.field public final U0:LC1/i;

.field public V0:I

.field public W0:Z

.field public X0:LU/p;

.field public Y0:LU/p;

.field public Z0:J

.field public a1:Z

.field public b1:Z

.field public c1:Z

.field public d1:Z

.field public e1:I

.field public f1:Z

.field public g1:J


# direct methods
.method public constructor <init>(Landroid/content/Context;Lk0/j;Landroid/os/Handler;Lb0/z;Ld0/G;)V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, LC1/i;

    .line 8
    .line 9
    const/16 v1, 0x14

    .line 10
    .line 11
    invoke-direct {v0, v1}, LC1/i;-><init>(I)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x1

    .line 21
    const v3, 0x472c4400    # 44100.0f

    .line 22
    .line 23
    .line 24
    invoke-direct {p0, v1, v2, p2, v3}, Lk0/r;-><init>(Landroid/content/Context;ILk0/j;F)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Ld0/I;->R0:Landroid/content/Context;

    .line 32
    .line 33
    iput-object p5, p0, Ld0/I;->T0:Ld0/G;

    .line 34
    .line 35
    iput-object v0, p0, Ld0/I;->U0:LC1/i;

    .line 36
    .line 37
    const/16 p1, -0x3e8

    .line 38
    .line 39
    iput p1, p0, Ld0/I;->e1:I

    .line 40
    .line 41
    new-instance p1, Ld0/o;

    .line 42
    .line 43
    const/4 p2, 0x0

    .line 44
    invoke-direct {p1, p3, p4, p2}, Ld0/o;-><init>(Landroid/os/Handler;Lb0/z;I)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Ld0/I;->S0:Ld0/o;

    .line 48
    .line 49
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    iput-wide p1, p0, Ld0/I;->g1:J

    .line 55
    .line 56
    new-instance p1, La3/b;

    .line 57
    .line 58
    const/4 p2, 0x6

    .line 59
    invoke-direct {p1, p2, p0}, La3/b;-><init>(ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iput-object p1, p5, Ld0/G;->n:La3/b;

    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final D0(LU/p;)I
    .locals 2

    .line 1
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 2
    .line 3
    iget-boolean v1, v0, Ld0/G;->X:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sget-object p1, Ld0/e;->d:Ld0/e;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, v0, Ld0/G;->r:Ld0/x;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ld0/G;->g(LU/p;)Ld0/h;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v1, p1}, Ld0/x;->b(Ld0/h;)Ld0/j;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, LT0/f;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    iget-boolean v1, p1, Ld0/j;->a:Z

    .line 26
    .line 27
    iput-boolean v1, v0, LT0/f;->a:Z

    .line 28
    .line 29
    iget-boolean v1, p1, Ld0/j;->b:Z

    .line 30
    .line 31
    iput-boolean v1, v0, LT0/f;->b:Z

    .line 32
    .line 33
    iget-boolean p1, p1, Ld0/j;->c:Z

    .line 34
    .line 35
    iput-boolean p1, v0, LT0/f;->c:Z

    .line 36
    .line 37
    invoke-virtual {v0}, LT0/f;->a()Ld0/e;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :goto_0
    iget-boolean v0, p1, Ld0/e;->a:Z

    .line 42
    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    return p1

    .line 47
    :cond_1
    iget-boolean v0, p1, Ld0/e;->b:Z

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    const/16 v0, 0x600

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const/16 v0, 0x200

    .line 55
    .line 56
    :goto_1
    iget-boolean p1, p1, Ld0/e;->c:Z

    .line 57
    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    or-int/lit16 p1, v0, 0x800

    .line 61
    .line 62
    return p1

    .line 63
    :cond_3
    return v0
.end method

.method public final E0()V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Ld0/I;->m()Z

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Ld0/I;->T0:Ld0/G;

    .line 7
    .line 8
    iget-object v2, v1, Ld0/G;->b:LC1/i;

    .line 9
    .line 10
    invoke-virtual {v1}, Ld0/G;->n()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    iget-boolean v3, v1, Ld0/G;->F:Z

    .line 17
    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    :cond_0
    const-wide/high16 v18, -0x8000000000000000L

    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_1
    iget-object v3, v1, Ld0/G;->t:Ld0/w;

    .line 25
    .line 26
    invoke-virtual {v3}, Ld0/w;->a()J

    .line 27
    .line 28
    .line 29
    move-result-wide v6

    .line 30
    iget-object v3, v1, Ld0/G;->p:Ld0/D;

    .line 31
    .line 32
    invoke-virtual {v1}, Ld0/G;->j()J

    .line 33
    .line 34
    .line 35
    move-result-wide v8

    .line 36
    iget-object v3, v3, Ld0/D;->o:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v3, Ld0/m;

    .line 39
    .line 40
    iget v3, v3, Ld0/m;->b:I

    .line 41
    .line 42
    invoke-static {v8, v9, v3}, LX/G;->S(JI)J

    .line 43
    .line 44
    .line 45
    move-result-wide v8

    .line 46
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 47
    .line 48
    .line 49
    move-result-wide v6

    .line 50
    iget-object v3, v1, Ld0/G;->h:Ljava/util/ArrayDeque;

    .line 51
    .line 52
    :goto_0
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    if-nez v8, :cond_2

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->getFirst()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    check-cast v8, Ld0/E;

    .line 63
    .line 64
    iget-wide v8, v8, Ld0/E;->c:J

    .line 65
    .line 66
    cmp-long v8, v6, v8

    .line 67
    .line 68
    if-ltz v8, :cond_2

    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    check-cast v8, Ld0/E;

    .line 75
    .line 76
    iput-object v8, v1, Ld0/G;->w:Ld0/E;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    iget-object v8, v1, Ld0/G;->w:Ld0/E;

    .line 80
    .line 81
    iget-wide v9, v8, Ld0/E;->c:J

    .line 82
    .line 83
    sub-long v11, v6, v9

    .line 84
    .line 85
    iget-object v6, v8, Ld0/E;->a:LU/J;

    .line 86
    .line 87
    iget v6, v6, LU/J;->a:F

    .line 88
    .line 89
    invoke-static {v11, v12, v6}, LX/G;->z(JF)J

    .line 90
    .line 91
    .line 92
    move-result-wide v6

    .line 93
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-eqz v3, :cond_6

    .line 98
    .line 99
    iget-object v3, v2, LC1/i;->n:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v3, LV/t;

    .line 102
    .line 103
    invoke-virtual {v3}, LV/t;->a()Z

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    if-eqz v8, :cond_3

    .line 108
    .line 109
    iget-wide v8, v3, LV/t;->n:J

    .line 110
    .line 111
    const-wide/16 v13, 0x400

    .line 112
    .line 113
    cmp-long v8, v8, v13

    .line 114
    .line 115
    if-ltz v8, :cond_5

    .line 116
    .line 117
    iget-wide v8, v3, LV/t;->m:J

    .line 118
    .line 119
    iget-object v10, v3, LV/t;->j:LV/s;

    .line 120
    .line 121
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    iget v13, v10, LV/s;->j:I

    .line 125
    .line 126
    iget v14, v10, LV/s;->b:I

    .line 127
    .line 128
    mul-int/2addr v13, v14

    .line 129
    iget-object v10, v10, LV/s;->i:LV/q;

    .line 130
    .line 131
    invoke-interface {v10}, LV/q;->l()I

    .line 132
    .line 133
    .line 134
    move-result v10

    .line 135
    mul-int/2addr v10, v13

    .line 136
    int-to-long v13, v10

    .line 137
    sub-long v13, v8, v13

    .line 138
    .line 139
    iget-object v8, v3, LV/t;->h:LV/k;

    .line 140
    .line 141
    iget v8, v8, LV/k;->a:I

    .line 142
    .line 143
    iget-object v9, v3, LV/t;->g:LV/k;

    .line 144
    .line 145
    iget v9, v9, LV/k;->a:I

    .line 146
    .line 147
    if-ne v8, v9, :cond_4

    .line 148
    .line 149
    iget-wide v8, v3, LV/t;->n:J

    .line 150
    .line 151
    sget-object v17, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 152
    .line 153
    move-wide v15, v8

    .line 154
    invoke-static/range {v11 .. v17}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 155
    .line 156
    .line 157
    move-result-wide v11

    .line 158
    :cond_3
    const-wide/high16 v18, -0x8000000000000000L

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_4
    const-wide/high16 v18, -0x8000000000000000L

    .line 162
    .line 163
    int-to-long v4, v8

    .line 164
    mul-long/2addr v13, v4

    .line 165
    iget-wide v3, v3, LV/t;->n:J

    .line 166
    .line 167
    int-to-long v8, v9

    .line 168
    mul-long v15, v3, v8

    .line 169
    .line 170
    sget-object v17, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 171
    .line 172
    invoke-static/range {v11 .. v17}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 173
    .line 174
    .line 175
    move-result-wide v11

    .line 176
    goto :goto_1

    .line 177
    :cond_5
    const-wide/high16 v18, -0x8000000000000000L

    .line 178
    .line 179
    iget v3, v3, LV/t;->c:F

    .line 180
    .line 181
    float-to-double v3, v3

    .line 182
    long-to-double v8, v11

    .line 183
    mul-double/2addr v3, v8

    .line 184
    double-to-long v11, v3

    .line 185
    :goto_1
    iget-object v3, v1, Ld0/G;->w:Ld0/E;

    .line 186
    .line 187
    iget-wide v4, v3, Ld0/E;->b:J

    .line 188
    .line 189
    add-long/2addr v4, v11

    .line 190
    sub-long/2addr v11, v6

    .line 191
    iput-wide v11, v3, Ld0/E;->d:J

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_6
    const-wide/high16 v18, -0x8000000000000000L

    .line 195
    .line 196
    iget-object v3, v1, Ld0/G;->w:Ld0/E;

    .line 197
    .line 198
    iget-wide v4, v3, Ld0/E;->b:J

    .line 199
    .line 200
    add-long/2addr v4, v6

    .line 201
    iget-wide v6, v3, Ld0/E;->d:J

    .line 202
    .line 203
    add-long/2addr v4, v6

    .line 204
    :goto_2
    iget-object v2, v2, LC1/i;->m:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v2, Ld0/K;

    .line 207
    .line 208
    iget-wide v2, v2, Ld0/K;->q:J

    .line 209
    .line 210
    iget-object v6, v1, Ld0/G;->p:Ld0/D;

    .line 211
    .line 212
    iget-object v6, v6, Ld0/D;->o:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v6, Ld0/m;

    .line 215
    .line 216
    iget v6, v6, Ld0/m;->b:I

    .line 217
    .line 218
    invoke-static {v2, v3, v6}, LX/G;->S(JI)J

    .line 219
    .line 220
    .line 221
    move-result-wide v6

    .line 222
    add-long/2addr v6, v4

    .line 223
    iget-wide v4, v1, Ld0/G;->Z:J

    .line 224
    .line 225
    cmp-long v8, v2, v4

    .line 226
    .line 227
    if-lez v8, :cond_8

    .line 228
    .line 229
    iget-object v8, v1, Ld0/G;->p:Ld0/D;

    .line 230
    .line 231
    sub-long v4, v2, v4

    .line 232
    .line 233
    iget-object v8, v8, Ld0/D;->o:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v8, Ld0/m;

    .line 236
    .line 237
    iget v8, v8, Ld0/m;->b:I

    .line 238
    .line 239
    invoke-static {v4, v5, v8}, LX/G;->S(JI)J

    .line 240
    .line 241
    .line 242
    move-result-wide v4

    .line 243
    iput-wide v2, v1, Ld0/G;->Z:J

    .line 244
    .line 245
    iget-wide v2, v1, Ld0/G;->a0:J

    .line 246
    .line 247
    add-long/2addr v2, v4

    .line 248
    iput-wide v2, v1, Ld0/G;->a0:J

    .line 249
    .line 250
    iget-object v2, v1, Ld0/G;->b0:Landroid/os/Handler;

    .line 251
    .line 252
    if-nez v2, :cond_7

    .line 253
    .line 254
    new-instance v2, Landroid/os/Handler;

    .line 255
    .line 256
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 261
    .line 262
    .line 263
    iput-object v2, v1, Ld0/G;->b0:Landroid/os/Handler;

    .line 264
    .line 265
    :cond_7
    iget-object v2, v1, Ld0/G;->b0:Landroid/os/Handler;

    .line 266
    .line 267
    const/4 v3, 0x0

    .line 268
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    iget-object v2, v1, Ld0/G;->b0:Landroid/os/Handler;

    .line 272
    .line 273
    new-instance v3, LL2/b0;

    .line 274
    .line 275
    const/16 v4, 0xf

    .line 276
    .line 277
    invoke-direct {v3, v4, v1}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    const-wide/16 v4, 0x64

    .line 281
    .line 282
    invoke-virtual {v2, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 283
    .line 284
    .line 285
    goto :goto_4

    .line 286
    :goto_3
    move-wide/from16 v6, v18

    .line 287
    .line 288
    :cond_8
    :goto_4
    cmp-long v1, v6, v18

    .line 289
    .line 290
    if-eqz v1, :cond_a

    .line 291
    .line 292
    iget-boolean v1, v0, Ld0/I;->a1:Z

    .line 293
    .line 294
    if-eqz v1, :cond_9

    .line 295
    .line 296
    goto :goto_5

    .line 297
    :cond_9
    iget-wide v1, v0, Ld0/I;->Z0:J

    .line 298
    .line 299
    invoke-static {v1, v2, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 300
    .line 301
    .line 302
    move-result-wide v6

    .line 303
    :goto_5
    iput-wide v6, v0, Ld0/I;->Z0:J

    .line 304
    .line 305
    const/4 v1, 0x0

    .line 306
    iput-boolean v1, v0, Ld0/I;->a1:Z

    .line 307
    .line 308
    :cond_a
    return-void
.end method

.method public final I(Lk0/n;LU/p;LU/p;)Lb0/d;
    .locals 8

    .line 1
    invoke-virtual {p1, p2, p3}, Lk0/n;->b(LU/p;LU/p;)Lb0/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, v0, Lb0/d;->e:I

    .line 6
    .line 7
    iget-object v2, p0, Lk0/r;->R:La3/b;

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p3}, Ld0/I;->y0(LU/p;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    const v2, 0x8000

    .line 18
    .line 19
    .line 20
    or-int/2addr v1, v2

    .line 21
    :cond_0
    const-string v2, "OMX.google.raw.decoder"

    .line 22
    .line 23
    iget-object v3, p1, Lk0/n;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    iget v2, p3, LU/p;->o:I

    .line 29
    .line 30
    iget v3, p0, Ld0/I;->V0:I

    .line 31
    .line 32
    if-le v2, v3, :cond_1

    .line 33
    .line 34
    or-int/lit8 v1, v1, 0x40

    .line 35
    .line 36
    :cond_1
    move v7, v1

    .line 37
    new-instance v2, Lb0/d;

    .line 38
    .line 39
    iget-object v3, p1, Lk0/n;->a:Ljava/lang/String;

    .line 40
    .line 41
    if-eqz v7, :cond_2

    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    :goto_0
    move v6, p1

    .line 45
    move-object v4, p2

    .line 46
    move-object v5, p3

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget p1, v0, Lb0/d;->d:I

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :goto_1
    invoke-direct/range {v2 .. v7}, Lb0/d;-><init>(Ljava/lang/String;LU/p;LU/p;II)V

    .line 52
    .line 53
    .line 54
    return-object v2
.end method

.method public final P(FLU/p;[LU/p;)F
    .locals 4

    .line 1
    array-length p2, p3

    .line 2
    const/4 v0, -0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    move v2, v0

    .line 5
    :goto_0
    if-ge v1, p2, :cond_1

    .line 6
    .line 7
    aget-object v3, p3, v1

    .line 8
    .line 9
    iget v3, v3, LU/p;->G:I

    .line 10
    .line 11
    if-eq v3, v0, :cond_0

    .line 12
    .line 13
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    if-ne v2, v0, :cond_2

    .line 21
    .line 22
    const/high16 p1, -0x40800000    # -1.0f

    .line 23
    .line 24
    return p1

    .line 25
    :cond_2
    int-to-float p2, v2

    .line 26
    mul-float/2addr p2, p1

    .line 27
    return p2
.end method

.method public final Q(Lk0/i;LU/p;Z)Ljava/util/ArrayList;
    .locals 3

    .line 1
    iget-object v0, p2, LU/p;->n:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lv2/a0;->o:Lv2/a0;

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 9
    .line 10
    invoke-virtual {v0, p2}, Ld0/G;->h(LU/p;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const-string v0, "audio/raw"

    .line 18
    .line 19
    invoke-static {v0, v1, v1}, Lk0/w;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lk0/n;

    .line 36
    .line 37
    :goto_0
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-static {v0}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-static {p1, p2, p3, v1}, Lk0/w;->g(Lk0/i;LU/p;ZZ)Lv2/a0;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :goto_1
    sget-object p3, Lk0/w;->a:Ljava/util/HashMap;

    .line 49
    .line 50
    new-instance p3, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {p3, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, Lc0/b;

    .line 56
    .line 57
    iget-object v0, p0, Ld0/I;->R0:Landroid/content/Context;

    .line 58
    .line 59
    invoke-direct {p1, v0, p2}, Lc0/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    new-instance p2, Lk0/s;

    .line 63
    .line 64
    invoke-direct {p2, p1}, Lk0/s;-><init>(Lk0/v;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p3, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 68
    .line 69
    .line 70
    return-object p3
.end method

.method public final R(JJ)J
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Ld0/I;->T0:Ld0/G;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld0/G;->l()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    iget-wide v7, v0, Ld0/I;->g1:J

    .line 19
    .line 20
    cmp-long v2, v7, v5

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    move v2, v4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v2, v3

    .line 27
    :goto_0
    iget-boolean v7, v0, Ld0/I;->f1:Z

    .line 28
    .line 29
    const-wide/16 v8, 0x2710

    .line 30
    .line 31
    if-nez v7, :cond_2

    .line 32
    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    iget-boolean v1, v0, Lk0/r;->C0:Z

    .line 36
    .line 37
    if-eqz v1, :cond_8

    .line 38
    .line 39
    :cond_1
    const-wide/32 v1, 0xf4240

    .line 40
    .line 41
    .line 42
    return-wide v1

    .line 43
    :cond_2
    invoke-virtual {v1}, Ld0/G;->n()Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-nez v7, :cond_3

    .line 48
    .line 49
    move-wide v3, v5

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iget-object v7, v1, Ld0/G;->p:Ld0/D;

    .line 52
    .line 53
    invoke-static {v7}, Ld0/D;->b(Ld0/D;)Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-eqz v7, :cond_4

    .line 58
    .line 59
    iget-object v3, v1, Ld0/G;->p:Ld0/D;

    .line 60
    .line 61
    iget-object v4, v1, Ld0/G;->t:Ld0/w;

    .line 62
    .line 63
    iget-object v4, v4, Ld0/w;->a:Landroid/media/AudioTrack;

    .line 64
    .line 65
    invoke-virtual {v4}, Landroid/media/AudioTrack;->getBufferSizeInFrames()I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    int-to-long v10, v4

    .line 70
    iget-object v3, v3, Ld0/D;->o:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v3, Ld0/m;

    .line 73
    .line 74
    iget v3, v3, Ld0/m;->b:I

    .line 75
    .line 76
    invoke-static {v10, v11, v3}, LX/G;->S(JI)J

    .line 77
    .line 78
    .line 79
    move-result-wide v3

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    iget-object v7, v1, Ld0/G;->t:Ld0/w;

    .line 82
    .line 83
    iget-object v7, v7, Ld0/w;->a:Landroid/media/AudioTrack;

    .line 84
    .line 85
    invoke-virtual {v7}, Landroid/media/AudioTrack;->getBufferSizeInFrames()I

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    int-to-long v10, v7

    .line 90
    iget-object v7, v1, Ld0/G;->p:Ld0/D;

    .line 91
    .line 92
    iget-object v7, v7, Ld0/D;->o:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v7, Ld0/m;

    .line 95
    .line 96
    iget v7, v7, Ld0/m;->a:I

    .line 97
    .line 98
    invoke-static {v7}, Lz0/b;->m(I)I

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    const v12, -0x7fffffff

    .line 103
    .line 104
    .line 105
    if-eq v7, v12, :cond_5

    .line 106
    .line 107
    move v3, v4

    .line 108
    :cond_5
    invoke-static {v3}, La/a;->u(Z)V

    .line 109
    .line 110
    .line 111
    int-to-long v14, v7

    .line 112
    sget-object v16, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 113
    .line 114
    const-wide/32 v12, 0xf4240

    .line 115
    .line 116
    .line 117
    invoke-static/range {v10 .. v16}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v3

    .line 121
    :goto_1
    iget-boolean v7, v0, Ld0/I;->d1:Z

    .line 122
    .line 123
    if-eqz v7, :cond_8

    .line 124
    .line 125
    if-eqz v2, :cond_8

    .line 126
    .line 127
    cmp-long v2, v3, v5

    .line 128
    .line 129
    if-nez v2, :cond_6

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_6
    iget-wide v5, v0, Ld0/I;->g1:J

    .line 133
    .line 134
    sub-long v5, v5, p1

    .line 135
    .line 136
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 137
    .line 138
    .line 139
    move-result-wide v2

    .line 140
    long-to-float v2, v2

    .line 141
    iget-object v1, v1, Ld0/G;->x:LU/J;

    .line 142
    .line 143
    if-eqz v1, :cond_7

    .line 144
    .line 145
    iget v1, v1, LU/J;->a:F

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_7
    const/high16 v1, 0x3f800000    # 1.0f

    .line 149
    .line 150
    :goto_2
    div-float/2addr v2, v1

    .line 151
    const/high16 v1, 0x40000000    # 2.0f

    .line 152
    .line 153
    div-float/2addr v2, v1

    .line 154
    float-to-long v1, v2

    .line 155
    invoke-static {v8, v9, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 156
    .line 157
    .line 158
    move-result-wide v1

    .line 159
    return-wide v1

    .line 160
    :cond_8
    :goto_3
    return-wide v8
.end method

.method public final T(Lk0/n;LU/p;Landroid/media/MediaCrypto;F)Lc0/e;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v4, p2

    .line 6
    .line 7
    move/from16 v1, p4

    .line 8
    .line 9
    iget-object v3, v0, Lb0/a;->t:[LU/p;

    .line 10
    .line 11
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v5, v2, Lk0/n;->a:Ljava/lang/String;

    .line 15
    .line 16
    const-string v6, "OMX.google.raw.decoder"

    .line 17
    .line 18
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    iget v7, v4, LU/p;->o:I

    .line 22
    .line 23
    iget-object v8, v4, LU/p;->n:Ljava/lang/String;

    .line 24
    .line 25
    iget v9, v4, LU/p;->F:I

    .line 26
    .line 27
    array-length v10, v3

    .line 28
    const/4 v11, 0x0

    .line 29
    const/4 v12, 0x1

    .line 30
    if-ne v10, v12, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    array-length v10, v3

    .line 34
    move v13, v11

    .line 35
    :goto_0
    if-ge v13, v10, :cond_2

    .line 36
    .line 37
    aget-object v14, v3, v13

    .line 38
    .line 39
    invoke-virtual {v2, v4, v14}, Lk0/n;->b(LU/p;LU/p;)Lb0/d;

    .line 40
    .line 41
    .line 42
    move-result-object v15

    .line 43
    iget v15, v15, Lb0/d;->d:I

    .line 44
    .line 45
    if-eqz v15, :cond_1

    .line 46
    .line 47
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    iget v14, v14, LU/p;->o:I

    .line 51
    .line 52
    invoke-static {v7, v14}, Ljava/lang/Math;->max(II)I

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    :cond_1
    add-int/lit8 v13, v13, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    :goto_1
    iput v7, v0, Ld0/I;->V0:I

    .line 60
    .line 61
    const-string v3, "OMX.google.opus.decoder"

    .line 62
    .line 63
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-nez v3, :cond_4

    .line 68
    .line 69
    const-string v3, "c2.android.opus.decoder"

    .line 70
    .line 71
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_4

    .line 76
    .line 77
    const-string v3, "OMX.google.vorbis.decoder"

    .line 78
    .line 79
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_4

    .line 84
    .line 85
    const-string v3, "c2.android.vorbis.decoder"

    .line 86
    .line 87
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-eqz v3, :cond_3

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    move v3, v11

    .line 95
    goto :goto_3

    .line 96
    :cond_4
    :goto_2
    move v3, v12

    .line 97
    :goto_3
    iput-boolean v3, v0, Ld0/I;->W0:Z

    .line 98
    .line 99
    iget-object v3, v2, Lk0/n;->c:Ljava/lang/String;

    .line 100
    .line 101
    iget v5, v0, Ld0/I;->V0:I

    .line 102
    .line 103
    new-instance v6, Landroid/media/MediaFormat;

    .line 104
    .line 105
    invoke-direct {v6}, Landroid/media/MediaFormat;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v7, "mime"

    .line 109
    .line 110
    invoke-virtual {v6, v7, v3}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const-string v3, "channel-count"

    .line 114
    .line 115
    invoke-virtual {v6, v3, v9}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 116
    .line 117
    .line 118
    iget v3, v4, LU/p;->G:I

    .line 119
    .line 120
    const-string v7, "sample-rate"

    .line 121
    .line 122
    invoke-virtual {v6, v7, v3}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 123
    .line 124
    .line 125
    iget-object v7, v4, LU/p;->q:Ljava/util/List;

    .line 126
    .line 127
    invoke-static {v6, v7}, LX/a;->r(Landroid/media/MediaFormat;Ljava/util/List;)V

    .line 128
    .line 129
    .line 130
    const-string v7, "max-input-size"

    .line 131
    .line 132
    invoke-static {v6, v7, v5}, LX/a;->n(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 133
    .line 134
    .line 135
    const-string v5, "priority"

    .line 136
    .line 137
    invoke-virtual {v6, v5, v11}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 138
    .line 139
    .line 140
    const/high16 v5, -0x40800000    # -1.0f

    .line 141
    .line 142
    cmpl-float v5, v1, v5

    .line 143
    .line 144
    if-eqz v5, :cond_5

    .line 145
    .line 146
    const-string v5, "operating-rate"

    .line 147
    .line 148
    invoke-virtual {v6, v5, v1}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    .line 149
    .line 150
    .line 151
    :cond_5
    const-string v1, "audio/ac4"

    .line 152
    .line 153
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eqz v1, :cond_7

    .line 158
    .line 159
    invoke-static {v4}, LX/d;->c(LU/p;)Landroid/util/Pair;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    if-eqz v1, :cond_6

    .line 164
    .line 165
    iget-object v5, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v5, Ljava/lang/Integer;

    .line 168
    .line 169
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    const-string v7, "profile"

    .line 174
    .line 175
    invoke-static {v6, v7, v5}, LX/a;->n(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 176
    .line 177
    .line 178
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast v1, Ljava/lang/Integer;

    .line 181
    .line 182
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    const-string v5, "level"

    .line 187
    .line 188
    invoke-static {v6, v5, v1}, LX/a;->n(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 189
    .line 190
    .line 191
    :cond_6
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 192
    .line 193
    const/16 v5, 0x1c

    .line 194
    .line 195
    if-gt v1, v5, :cond_7

    .line 196
    .line 197
    const-string v1, "ac4-is-sync"

    .line 198
    .line 199
    invoke-virtual {v6, v1, v12}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 200
    .line 201
    .line 202
    :cond_7
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 203
    .line 204
    new-instance v5, LU/o;

    .line 205
    .line 206
    invoke-direct {v5}, LU/o;-><init>()V

    .line 207
    .line 208
    .line 209
    const-string v7, "audio/raw"

    .line 210
    .line 211
    invoke-static {v7}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v10

    .line 215
    iput-object v10, v5, LU/o;->m:Ljava/lang/String;

    .line 216
    .line 217
    iput v9, v5, LU/o;->E:I

    .line 218
    .line 219
    iput v3, v5, LU/o;->F:I

    .line 220
    .line 221
    const/4 v3, 0x4

    .line 222
    iput v3, v5, LU/o;->G:I

    .line 223
    .line 224
    new-instance v9, LU/p;

    .line 225
    .line 226
    invoke-direct {v9, v5}, LU/p;-><init>(LU/o;)V

    .line 227
    .line 228
    .line 229
    iget-object v5, v0, Ld0/I;->T0:Ld0/G;

    .line 230
    .line 231
    invoke-virtual {v5, v9}, Ld0/G;->h(LU/p;)I

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    const/4 v9, 0x2

    .line 236
    if-ne v5, v9, :cond_8

    .line 237
    .line 238
    const-string v5, "pcm-encoding"

    .line 239
    .line 240
    invoke-virtual {v6, v5, v3}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 241
    .line 242
    .line 243
    :cond_8
    const/16 v3, 0x20

    .line 244
    .line 245
    if-lt v1, v3, :cond_9

    .line 246
    .line 247
    const-string v3, "max-output-channel-count"

    .line 248
    .line 249
    const/16 v5, 0x63

    .line 250
    .line 251
    invoke-virtual {v6, v3, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 252
    .line 253
    .line 254
    :cond_9
    const/16 v3, 0x23

    .line 255
    .line 256
    if-lt v1, v3, :cond_a

    .line 257
    .line 258
    iget v1, v0, Ld0/I;->e1:I

    .line 259
    .line 260
    neg-int v1, v1

    .line 261
    invoke-static {v11, v1}, Ljava/lang/Math;->max(II)I

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    const-string v3, "importance"

    .line 266
    .line 267
    invoke-virtual {v6, v3, v1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 268
    .line 269
    .line 270
    :cond_a
    invoke-virtual {v0, v6}, Lk0/r;->G(Landroid/media/MediaFormat;)V

    .line 271
    .line 272
    .line 273
    iget-object v1, v2, Lk0/n;->b:Ljava/lang/String;

    .line 274
    .line 275
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-eqz v1, :cond_b

    .line 280
    .line 281
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-nez v1, :cond_b

    .line 286
    .line 287
    move-object v1, v4

    .line 288
    goto :goto_4

    .line 289
    :cond_b
    const/4 v1, 0x0

    .line 290
    :goto_4
    iput-object v1, v0, Ld0/I;->Y0:LU/p;

    .line 291
    .line 292
    new-instance v1, Lc0/e;

    .line 293
    .line 294
    const/4 v5, 0x0

    .line 295
    iget-object v7, v0, Ld0/I;->U0:LC1/i;

    .line 296
    .line 297
    move-object v3, v6

    .line 298
    move-object/from16 v6, p3

    .line 299
    .line 300
    invoke-direct/range {v1 .. v7}, Lc0/e;-><init>(Lk0/n;Landroid/media/MediaFormat;LU/p;Landroid/view/Surface;Landroid/media/MediaCrypto;LC1/i;)V

    .line 301
    .line 302
    .line 303
    return-object v1
.end method

.method public final U(La0/f;)V
    .locals 6

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v2, p1, La0/f;->m:LU/p;

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    iget-object v2, v2, LU/p;->n:Ljava/lang/String;

    .line 12
    .line 13
    const-string v3, "audio/opus"

    .line 14
    .line 15
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    iget-boolean v2, p0, Lk0/r;->q0:Z

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    iget-object v2, p1, La0/f;->r:Ljava/nio/ByteBuffer;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-object p1, p1, La0/f;->m:LU/p;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iget p1, p1, LU/p;->I:I

    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/nio/Buffer;->remaining()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/16 v4, 0x8

    .line 42
    .line 43
    if-ne v3, v4, :cond_1

    .line 44
    .line 45
    sget-object v3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    .line 52
    .line 53
    .line 54
    move-result-wide v2

    .line 55
    const-wide/32 v4, 0xbb80

    .line 56
    .line 57
    .line 58
    mul-long/2addr v2, v4

    .line 59
    const-wide/32 v4, 0x3b9aca00

    .line 60
    .line 61
    .line 62
    div-long/2addr v2, v4

    .line 63
    long-to-int v2, v2

    .line 64
    iget-object v3, p0, Ld0/I;->T0:Ld0/G;

    .line 65
    .line 66
    iget-object v4, v3, Ld0/G;->t:Ld0/w;

    .line 67
    .line 68
    if-eqz v4, :cond_1

    .line 69
    .line 70
    invoke-virtual {v4}, Ld0/w;->c()Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-eqz v4, :cond_1

    .line 75
    .line 76
    iget-object v4, v3, Ld0/G;->p:Ld0/D;

    .line 77
    .line 78
    if-eqz v4, :cond_1

    .line 79
    .line 80
    iget-object v4, v4, Ld0/D;->o:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v4, Ld0/m;

    .line 83
    .line 84
    iget-boolean v4, v4, Ld0/m;->k:Z

    .line 85
    .line 86
    if-eqz v4, :cond_1

    .line 87
    .line 88
    iget-object v3, v3, Ld0/G;->t:Ld0/w;

    .line 89
    .line 90
    if-ge v0, v1, :cond_0

    .line 91
    .line 92
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_0
    iget-object v0, v3, Ld0/w;->a:Landroid/media/AudioTrack;

    .line 97
    .line 98
    invoke-static {v0, p1, v2}, LI1/a;->n(Landroid/media/AudioTrack;II)V

    .line 99
    .line 100
    .line 101
    :cond_1
    return-void
.end method

.method public final a()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Ld0/I;->c1:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Ld0/I;->c1:Z

    .line 5
    .line 6
    return v0
.end method

.method public final a0(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    const-string v0, "MediaCodecAudioRenderer"

    .line 2
    .line 3
    const-string v1, "Audio codec error"

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LX/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Ld0/I;->S0:Ld0/o;

    .line 9
    .line 10
    iget-object v1, v0, Ld0/o;->a:Landroid/os/Handler;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    new-instance v2, Ld0/n;

    .line 15
    .line 16
    const/4 v3, 0x3

    .line 17
    invoke-direct {v2, v0, p1, v3}, Ld0/n;-><init>(Ld0/o;Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 8

    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p0, Ld0/I;->T0:Ld0/G;

    .line 3
    .line 4
    if-eq p1, v0, :cond_17

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    if-eq p1, v0, :cond_14

    .line 8
    .line 9
    const/4 v0, 0x6

    .line 10
    if-eq p1, v0, :cond_11

    .line 11
    .line 12
    const/16 v0, 0xc

    .line 13
    .line 14
    if-eq p1, v0, :cond_10

    .line 15
    .line 16
    const/16 v0, 0x10

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    const/16 v3, 0x23

    .line 20
    .line 21
    if-eq p1, v0, :cond_e

    .line 22
    .line 23
    const/16 v0, 0x9

    .line 24
    .line 25
    if-eq p1, v0, :cond_b

    .line 26
    .line 27
    const/16 v0, 0xa

    .line 28
    .line 29
    if-eq p1, v0, :cond_7

    .line 30
    .line 31
    const/16 v0, 0x13

    .line 32
    .line 33
    if-eq p1, v0, :cond_4

    .line 34
    .line 35
    const/16 v0, 0x14

    .line 36
    .line 37
    if-eq p1, v0, :cond_0

    .line 38
    .line 39
    invoke-super {p0, p1, p2}, Lk0/r;->b(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    check-cast p2, Ld0/x;

    .line 47
    .line 48
    iget-object p1, v1, Ld0/G;->r:Ld0/x;

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    goto/16 :goto_3

    .line 57
    .line 58
    :cond_1
    iget-object p1, v1, Ld0/G;->r:Ld0/x;

    .line 59
    .line 60
    invoke-virtual {p1}, Ld0/x;->d()V

    .line 61
    .line 62
    .line 63
    iput-object p2, v1, Ld0/G;->r:Ld0/x;

    .line 64
    .line 65
    iget-object p1, v1, Ld0/G;->s:Ld0/A;

    .line 66
    .line 67
    if-eqz p1, :cond_3

    .line 68
    .line 69
    invoke-virtual {p2}, Ld0/x;->f()V

    .line 70
    .line 71
    .line 72
    iget-object v0, p2, Ld0/x;->e:LX/n;

    .line 73
    .line 74
    if-nez v0, :cond_2

    .line 75
    .line 76
    new-instance v0, LX/n;

    .line 77
    .line 78
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-direct {v0, v3}, LX/n;-><init>(Ljava/lang/Thread;)V

    .line 83
    .line 84
    .line 85
    iput-object v0, p2, Ld0/x;->e:LX/n;

    .line 86
    .line 87
    iput-boolean v2, v0, LX/n;->i:Z

    .line 88
    .line 89
    :cond_2
    iget-object p2, p2, Ld0/x;->e:LX/n;

    .line 90
    .line 91
    invoke-virtual {p2, p1}, LX/n;->a(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    invoke-virtual {v1}, Ld0/G;->r()V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    check-cast p2, Ljava/lang/Integer;

    .line 102
    .line 103
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    sget-object p2, Ld0/G;->c0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 108
    .line 109
    const/4 p2, -0x1

    .line 110
    if-eqz p1, :cond_5

    .line 111
    .line 112
    if-eq p1, p2, :cond_5

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_5
    move p1, p2

    .line 116
    :goto_0
    iget p2, v1, Ld0/G;->U:I

    .line 117
    .line 118
    if-ne p2, p1, :cond_6

    .line 119
    .line 120
    goto/16 :goto_3

    .line 121
    .line 122
    :cond_6
    iput p1, v1, Ld0/G;->U:I

    .line 123
    .line 124
    invoke-virtual {v1}, Ld0/G;->r()V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :cond_7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    check-cast p2, Ljava/lang/Integer;

    .line 132
    .line 133
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    iget-boolean p2, v1, Ld0/G;->R:Z

    .line 138
    .line 139
    if-eqz p2, :cond_8

    .line 140
    .line 141
    iget p2, v1, Ld0/G;->Q:I

    .line 142
    .line 143
    if-ne p2, p1, :cond_a

    .line 144
    .line 145
    iput-boolean v2, v1, Ld0/G;->R:Z

    .line 146
    .line 147
    :cond_8
    iget p2, v1, Ld0/G;->Q:I

    .line 148
    .line 149
    if-eq p2, p1, :cond_a

    .line 150
    .line 151
    iput p1, v1, Ld0/G;->Q:I

    .line 152
    .line 153
    if-eqz p1, :cond_9

    .line 154
    .line 155
    const/4 v2, 0x1

    .line 156
    :cond_9
    iput-boolean v2, v1, Ld0/G;->P:Z

    .line 157
    .line 158
    invoke-virtual {v1}, Ld0/G;->r()V

    .line 159
    .line 160
    .line 161
    :cond_a
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 162
    .line 163
    if-lt p2, v3, :cond_18

    .line 164
    .line 165
    iget-object p2, p0, Ld0/I;->U0:LC1/i;

    .line 166
    .line 167
    if-eqz p2, :cond_18

    .line 168
    .line 169
    invoke-virtual {p2, p1}, LC1/i;->a0(I)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_b
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    .line 175
    .line 176
    check-cast p2, Ljava/lang/Boolean;

    .line 177
    .line 178
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    iput-boolean p1, v1, Ld0/G;->y:Z

    .line 183
    .line 184
    invoke-virtual {v1}, Ld0/G;->v()Z

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    if-eqz p1, :cond_c

    .line 189
    .line 190
    sget-object p1, LU/J;->d:LU/J;

    .line 191
    .line 192
    :goto_1
    move-object v3, p1

    .line 193
    goto :goto_2

    .line 194
    :cond_c
    iget-object p1, v1, Ld0/G;->x:LU/J;

    .line 195
    .line 196
    goto :goto_1

    .line 197
    :goto_2
    new-instance v2, Ld0/E;

    .line 198
    .line 199
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    invoke-direct/range {v2 .. v7}, Ld0/E;-><init>(LU/J;JJ)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1}, Ld0/G;->n()Z

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    if-eqz p1, :cond_d

    .line 217
    .line 218
    iput-object v2, v1, Ld0/G;->v:Ld0/E;

    .line 219
    .line 220
    return-void

    .line 221
    :cond_d
    iput-object v2, v1, Ld0/G;->w:Ld0/E;

    .line 222
    .line 223
    return-void

    .line 224
    :cond_e
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 225
    .line 226
    .line 227
    check-cast p2, Ljava/lang/Integer;

    .line 228
    .line 229
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    iput p1, p0, Ld0/I;->e1:I

    .line 234
    .line 235
    iget-object p1, p0, Lk0/r;->X:Lk0/k;

    .line 236
    .line 237
    if-nez p1, :cond_f

    .line 238
    .line 239
    goto/16 :goto_3

    .line 240
    .line 241
    :cond_f
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 242
    .line 243
    if-lt p2, v3, :cond_18

    .line 244
    .line 245
    new-instance p2, Landroid/os/Bundle;

    .line 246
    .line 247
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 248
    .line 249
    .line 250
    iget v0, p0, Ld0/I;->e1:I

    .line 251
    .line 252
    neg-int v0, v0

    .line 253
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    const-string v1, "importance"

    .line 258
    .line 259
    invoke-virtual {p2, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 260
    .line 261
    .line 262
    invoke-interface {p1, p2}, Lk0/k;->d(Landroid/os/Bundle;)V

    .line 263
    .line 264
    .line 265
    return-void

    .line 266
    :cond_10
    check-cast p2, Landroid/media/AudioDeviceInfo;

    .line 267
    .line 268
    iput-object p2, v1, Ld0/G;->T:Landroid/media/AudioDeviceInfo;

    .line 269
    .line 270
    iget-object p1, v1, Ld0/G;->t:Ld0/w;

    .line 271
    .line 272
    if-eqz p1, :cond_18

    .line 273
    .line 274
    iget-object p1, p1, Ld0/w;->a:Landroid/media/AudioTrack;

    .line 275
    .line 276
    invoke-virtual {p1, p2}, Landroid/media/AudioTrack;->setPreferredDevice(Landroid/media/AudioDeviceInfo;)Z

    .line 277
    .line 278
    .line 279
    return-void

    .line 280
    :cond_11
    check-cast p2, LU/e;

    .line 281
    .line 282
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 283
    .line 284
    .line 285
    iget-object p1, v1, Ld0/G;->S:LU/e;

    .line 286
    .line 287
    invoke-virtual {p1, p2}, LU/e;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result p1

    .line 291
    if-eqz p1, :cond_12

    .line 292
    .line 293
    goto :goto_3

    .line 294
    :cond_12
    iget-object p1, v1, Ld0/G;->t:Ld0/w;

    .line 295
    .line 296
    if-eqz p1, :cond_13

    .line 297
    .line 298
    iget-object p1, v1, Ld0/G;->S:LU/e;

    .line 299
    .line 300
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 301
    .line 302
    .line 303
    :cond_13
    iput-object p2, v1, Ld0/G;->S:LU/e;

    .line 304
    .line 305
    return-void

    .line 306
    :cond_14
    check-cast p2, LU/d;

    .line 307
    .line 308
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    iget-object p1, v1, Ld0/G;->u:LU/d;

    .line 312
    .line 313
    invoke-virtual {p1, p2}, LU/d;->equals(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result p1

    .line 317
    if-eqz p1, :cond_15

    .line 318
    .line 319
    goto :goto_3

    .line 320
    :cond_15
    iput-object p2, v1, Ld0/G;->u:LU/d;

    .line 321
    .line 322
    iget-boolean p1, v1, Ld0/G;->V:Z

    .line 323
    .line 324
    if-eqz p1, :cond_16

    .line 325
    .line 326
    goto :goto_3

    .line 327
    :cond_16
    invoke-virtual {v1}, Ld0/G;->r()V

    .line 328
    .line 329
    .line 330
    return-void

    .line 331
    :cond_17
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 332
    .line 333
    .line 334
    check-cast p2, Ljava/lang/Float;

    .line 335
    .line 336
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 337
    .line 338
    .line 339
    move-result p1

    .line 340
    iget p2, v1, Ld0/G;->H:F

    .line 341
    .line 342
    cmpl-float p2, p2, p1

    .line 343
    .line 344
    if-eqz p2, :cond_18

    .line 345
    .line 346
    iput p1, v1, Ld0/G;->H:F

    .line 347
    .line 348
    invoke-virtual {v1}, Ld0/G;->n()Z

    .line 349
    .line 350
    .line 351
    move-result p1

    .line 352
    if-eqz p1, :cond_18

    .line 353
    .line 354
    iget-object p1, v1, Ld0/G;->t:Ld0/w;

    .line 355
    .line 356
    iget p2, v1, Ld0/G;->H:F

    .line 357
    .line 358
    iget-object p1, p1, Ld0/w;->a:Landroid/media/AudioTrack;

    .line 359
    .line 360
    invoke-virtual {p1, p2}, Landroid/media/AudioTrack;->setVolume(F)I

    .line 361
    .line 362
    .line 363
    :cond_18
    :goto_3
    return-void
.end method

.method public final b0(JJLjava/lang/String;)V
    .locals 8

    .line 1
    iget-object v1, p0, Ld0/I;->S0:Ld0/o;

    .line 2
    .line 3
    iget-object v7, v1, Ld0/o;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v7, :cond_0

    .line 6
    .line 7
    new-instance v0, Ld0/n;

    .line 8
    .line 9
    move-wide v3, p1

    .line 10
    move-wide v5, p3

    .line 11
    move-object v2, p5

    .line 12
    invoke-direct/range {v0 .. v6}, Ld0/n;-><init>(Ld0/o;Ljava/lang/String;JJ)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v7, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final c(LU/J;)V
    .locals 8

    .line 1
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, LU/J;

    .line 7
    .line 8
    iget v2, p1, LU/J;->a:F

    .line 9
    .line 10
    const v3, 0x3dcccccd    # 0.1f

    .line 11
    .line 12
    .line 13
    const/high16 v4, 0x41000000    # 8.0f

    .line 14
    .line 15
    invoke-static {v2, v3, v4}, LX/G;->i(FFF)F

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget v5, p1, LU/J;->b:F

    .line 20
    .line 21
    invoke-static {v5, v3, v4}, LX/G;->i(FFF)F

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-direct {v1, v2, v3}, LU/J;-><init>(FF)V

    .line 26
    .line 27
    .line 28
    iput-object v1, v0, Ld0/G;->x:LU/J;

    .line 29
    .line 30
    invoke-virtual {v0}, Ld0/G;->v()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Ld0/G;->t()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    new-instance v2, Ld0/E;

    .line 41
    .line 42
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    move-object v3, p1

    .line 53
    invoke-direct/range {v2 .. v7}, Ld0/E;-><init>(LU/J;JJ)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ld0/G;->n()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_1

    .line 61
    .line 62
    iput-object v2, v0, Ld0/G;->v:Ld0/E;

    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    iput-object v2, v0, Ld0/G;->w:Ld0/E;

    .line 66
    .line 67
    return-void
.end method

.method public final c0(Lb0/b;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ld0/I;->S0:Ld0/o;

    .line 2
    .line 3
    iget-object v1, v0, Ld0/o;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    new-instance v2, LG2/b;

    .line 8
    .line 9
    const/16 v3, 0x16

    .line 10
    .line 11
    invoke-direct {v2, v3, v0, p1}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final d()LU/J;
    .locals 1

    .line 1
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 2
    .line 3
    iget-object v0, v0, Ld0/G;->x:LU/J;

    .line 4
    .line 5
    return-object v0
.end method

.method public final d0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ld0/I;->S0:Ld0/o;

    .line 2
    .line 3
    iget-object v1, v0, Ld0/o;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    new-instance v2, Ld0/n;

    .line 8
    .line 9
    const/4 v3, 0x5

    .line 10
    invoke-direct {v2, v0, p1, v3}, Ld0/n;-><init>(Ld0/o;Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final e()J
    .locals 2

    .line 1
    iget v0, p0, Lb0/a;->r:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Ld0/I;->E0()V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-wide v0, p0, Ld0/I;->Z0:J

    .line 10
    .line 11
    return-wide v0
.end method

.method public final e0(LT2/d;)Lb0/d;
    .locals 4

    .line 1
    iget-object v0, p1, LT2/d;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LU/p;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Ld0/I;->X0:LU/p;

    .line 9
    .line 10
    invoke-super {p0, p1}, Lk0/r;->e0(LT2/d;)Lb0/d;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v1, p0, Ld0/I;->S0:Ld0/o;

    .line 15
    .line 16
    iget-object v2, v1, Ld0/o;->a:Landroid/os/Handler;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    new-instance v3, Ld0/n;

    .line 21
    .line 22
    invoke-direct {v3, v1, v0, p1}, Ld0/n;-><init>(Ld0/o;LU/p;Lb0/d;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    :cond_0
    return-object p1
.end method

.method public final f0(LU/p;Landroid/media/MediaFormat;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ld0/I;->Y0:LU/p;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object p1, v0

    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lk0/r;->X:Lk0/k;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto/16 :goto_1

    .line 16
    .line 17
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v0, p1, LU/p;->n:Ljava/lang/String;

    .line 21
    .line 22
    const-string v4, "audio/raw"

    .line 23
    .line 24
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v5, 0x2

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget v0, p1, LU/p;->H:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const-string v0, "pcm-encoding"

    .line 35
    .line 36
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    if-eqz v6, :cond_3

    .line 41
    .line 42
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    const-string v0, "v-bits-per-sample"

    .line 48
    .line 49
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_4

    .line 54
    .line 55
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    sget-object v6, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 60
    .line 61
    invoke-static {v0, v6}, LX/G;->B(ILjava/nio/ByteOrder;)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    goto :goto_0

    .line 66
    :cond_4
    move v0, v5

    .line 67
    :goto_0
    new-instance v6, LU/o;

    .line 68
    .line 69
    invoke-direct {v6}, LU/o;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-static {v4}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    iput-object v4, v6, LU/o;->m:Ljava/lang/String;

    .line 77
    .line 78
    iput v0, v6, LU/o;->G:I

    .line 79
    .line 80
    iget v0, p1, LU/p;->I:I

    .line 81
    .line 82
    iput v0, v6, LU/o;->H:I

    .line 83
    .line 84
    iget v0, p1, LU/p;->J:I

    .line 85
    .line 86
    iput v0, v6, LU/o;->I:I

    .line 87
    .line 88
    iget-object v0, p1, LU/p;->l:LU/F;

    .line 89
    .line 90
    iput-object v0, v6, LU/o;->k:LU/F;

    .line 91
    .line 92
    iget-object v0, p1, LU/p;->a:Ljava/lang/String;

    .line 93
    .line 94
    iput-object v0, v6, LU/o;->a:Ljava/lang/String;

    .line 95
    .line 96
    iget-object v0, p1, LU/p;->b:Ljava/lang/String;

    .line 97
    .line 98
    iput-object v0, v6, LU/o;->b:Ljava/lang/String;

    .line 99
    .line 100
    iget-object v0, p1, LU/p;->c:Lv2/I;

    .line 101
    .line 102
    invoke-static {v0}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iput-object v0, v6, LU/o;->c:Lv2/I;

    .line 107
    .line 108
    iget-object v0, p1, LU/p;->d:Ljava/lang/String;

    .line 109
    .line 110
    iput-object v0, v6, LU/o;->d:Ljava/lang/String;

    .line 111
    .line 112
    iget v0, p1, LU/p;->e:I

    .line 113
    .line 114
    iput v0, v6, LU/o;->e:I

    .line 115
    .line 116
    iget p1, p1, LU/p;->f:I

    .line 117
    .line 118
    iput p1, v6, LU/o;->f:I

    .line 119
    .line 120
    const-string p1, "channel-count"

    .line 121
    .line 122
    invoke-virtual {p2, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    iput p1, v6, LU/o;->E:I

    .line 127
    .line 128
    const-string p1, "sample-rate"

    .line 129
    .line 130
    invoke-virtual {p2, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    iput p1, v6, LU/o;->F:I

    .line 135
    .line 136
    new-instance p1, LU/p;

    .line 137
    .line 138
    invoke-direct {p1, v6}, LU/p;-><init>(LU/o;)V

    .line 139
    .line 140
    .line 141
    iget-boolean p2, p0, Ld0/I;->W0:Z

    .line 142
    .line 143
    if-eqz p2, :cond_a

    .line 144
    .line 145
    const/4 p2, 0x3

    .line 146
    iget v0, p1, LU/p;->F:I

    .line 147
    .line 148
    if-eq v0, p2, :cond_9

    .line 149
    .line 150
    const/4 v4, 0x5

    .line 151
    if-eq v0, v4, :cond_8

    .line 152
    .line 153
    const/4 p2, 0x6

    .line 154
    if-eq v0, p2, :cond_7

    .line 155
    .line 156
    const/4 p2, 0x7

    .line 157
    if-eq v0, p2, :cond_6

    .line 158
    .line 159
    const/16 p2, 0x8

    .line 160
    .line 161
    if-eq v0, p2, :cond_5

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_5
    new-array v3, p2, [I

    .line 165
    .line 166
    fill-array-data v3, :array_0

    .line 167
    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_6
    new-array v3, p2, [I

    .line 171
    .line 172
    fill-array-data v3, :array_1

    .line 173
    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_7
    new-array v3, p2, [I

    .line 177
    .line 178
    fill-array-data v3, :array_2

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_8
    const/4 v0, 0x4

    .line 183
    filled-new-array {v2, v5, v1, p2, v0}, [I

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    goto :goto_1

    .line 188
    :cond_9
    filled-new-array {v2, v5, v1}, [I

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    :cond_a
    :goto_1
    :try_start_0
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_0
    .catch Ld0/p; {:try_start_0 .. :try_end_0} :catch_0

    .line 193
    .line 194
    const/16 v0, 0x1d

    .line 195
    .line 196
    iget-object v4, p0, Ld0/I;->T0:Ld0/G;

    .line 197
    .line 198
    if-lt p2, v0, :cond_e

    .line 199
    .line 200
    :try_start_1
    iget-boolean v5, p0, Lk0/r;->q0:Z

    .line 201
    .line 202
    if-eqz v5, :cond_c

    .line 203
    .line 204
    iget-object v5, p0, Lb0/a;->n:Lb0/l0;

    .line 205
    .line 206
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    iget v5, v5, Lb0/l0;->a:I

    .line 210
    .line 211
    if-eqz v5, :cond_c

    .line 212
    .line 213
    iget-object v5, p0, Lb0/a;->n:Lb0/l0;

    .line 214
    .line 215
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    iget v5, v5, Lb0/l0;->a:I

    .line 219
    .line 220
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    if-lt p2, v0, :cond_b

    .line 224
    .line 225
    goto :goto_2

    .line 226
    :cond_b
    move v1, v2

    .line 227
    :goto_2
    invoke-static {v1}, La/a;->u(Z)V

    .line 228
    .line 229
    .line 230
    iput v5, v4, Ld0/G;->i:I

    .line 231
    .line 232
    goto :goto_4

    .line 233
    :catch_0
    move-exception p1

    .line 234
    goto :goto_5

    .line 235
    :cond_c
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    .line 237
    .line 238
    if-lt p2, v0, :cond_d

    .line 239
    .line 240
    goto :goto_3

    .line 241
    :cond_d
    move v1, v2

    .line 242
    :goto_3
    invoke-static {v1}, La/a;->u(Z)V

    .line 243
    .line 244
    .line 245
    iput v2, v4, Ld0/G;->i:I

    .line 246
    .line 247
    :cond_e
    :goto_4
    invoke-virtual {v4, p1, v3}, Ld0/G;->c(LU/p;[I)V
    :try_end_1
    .catch Ld0/p; {:try_start_1 .. :try_end_1} :catch_0

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :goto_5
    iget-object p2, p1, Ld0/p;->k:LU/p;

    .line 252
    .line 253
    const/16 v0, 0x1389

    .line 254
    .line 255
    invoke-virtual {p0, p1, p2, v2, v0}, Lb0/a;->g(Ljava/lang/Exception;LU/p;ZI)Lb0/j;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    throw p1

    .line 260
    nop

    .line 261
    :array_0
    .array-data 4
        0x0
        0x2
        0x1
        0x7
        0x5
        0x6
        0x3
        0x4
    .end array-data

    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    :array_1
    .array-data 4
        0x0
        0x2
        0x1
        0x6
        0x5
        0x3
        0x4
    .end array-data

    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    :array_2
    .array-data 4
        0x0
        0x2
        0x1
        0x5
        0x3
        0x4
    .end array-data
.end method

.method public final g0()V
    .locals 1

    .line 1
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final i0()V
    .locals 2

    .line 1
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Ld0/G;->E:Z

    .line 5
    .line 6
    return-void
.end method

.method public final j()Lb0/Q;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "MediaCodecAudioRenderer"

    .line 2
    .line 3
    return-object v0
.end method

.method public final l0(JJLk0/k;Ljava/nio/ByteBuffer;IIIJZZLU/p;)Z
    .locals 0

    .line 1
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide p1, p0, Ld0/I;->g1:J

    .line 10
    .line 11
    iget-object p1, p0, Ld0/I;->Y0:LU/p;

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    and-int/lit8 p1, p8, 0x2

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-interface {p5, p7}, Lk0/k;->l(I)V

    .line 24
    .line 25
    .line 26
    return p2

    .line 27
    :cond_0
    iget-object p1, p0, Ld0/I;->T0:Ld0/G;

    .line 28
    .line 29
    if-eqz p12, :cond_2

    .line 30
    .line 31
    if-eqz p5, :cond_1

    .line 32
    .line 33
    invoke-interface {p5, p7}, Lk0/k;->l(I)V

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object p3, p0, Lk0/r;->G0:Lb0/c;

    .line 37
    .line 38
    iget p4, p3, Lb0/c;->f:I

    .line 39
    .line 40
    add-int/2addr p4, p9

    .line 41
    iput p4, p3, Lb0/c;->f:I

    .line 42
    .line 43
    iput-boolean p2, p1, Ld0/G;->E:Z

    .line 44
    .line 45
    return p2

    .line 46
    :cond_2
    :try_start_0
    invoke-virtual {p1, p10, p11, p6, p9}, Ld0/G;->k(JLjava/nio/ByteBuffer;I)Z

    .line 47
    .line 48
    .line 49
    move-result p1
    :try_end_0
    .catch Ld0/q; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ld0/r; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    if-eqz p1, :cond_4

    .line 51
    .line 52
    if-eqz p5, :cond_3

    .line 53
    .line 54
    invoke-interface {p5, p7}, Lk0/k;->l(I)V

    .line 55
    .line 56
    .line 57
    :cond_3
    iget-object p1, p0, Lk0/r;->G0:Lb0/c;

    .line 58
    .line 59
    iget p3, p1, Lb0/c;->e:I

    .line 60
    .line 61
    add-int/2addr p3, p9

    .line 62
    iput p3, p1, Lb0/c;->e:I

    .line 63
    .line 64
    return p2

    .line 65
    :cond_4
    iput-wide p10, p0, Ld0/I;->g1:J

    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    return p1

    .line 69
    :catch_0
    move-exception p1

    .line 70
    iget-boolean p2, p0, Lk0/r;->q0:Z

    .line 71
    .line 72
    if-eqz p2, :cond_5

    .line 73
    .line 74
    iget-object p2, p0, Lb0/a;->n:Lb0/l0;

    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    iget p2, p2, Lb0/l0;->a:I

    .line 80
    .line 81
    if-eqz p2, :cond_5

    .line 82
    .line 83
    const/16 p2, 0x138b

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_5
    const/16 p2, 0x138a

    .line 87
    .line 88
    :goto_0
    iget-boolean p3, p1, Ld0/r;->l:Z

    .line 89
    .line 90
    invoke-virtual {p0, p1, p14, p3, p2}, Lb0/a;->g(Ljava/lang/Exception;LU/p;ZI)Lb0/j;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    throw p1

    .line 95
    :catch_1
    move-exception p1

    .line 96
    iget-object p2, p0, Ld0/I;->X0:LU/p;

    .line 97
    .line 98
    iget-boolean p3, p0, Lk0/r;->q0:Z

    .line 99
    .line 100
    if-eqz p3, :cond_6

    .line 101
    .line 102
    iget-object p3, p0, Lb0/a;->n:Lb0/l0;

    .line 103
    .line 104
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    iget p3, p3, Lb0/l0;->a:I

    .line 108
    .line 109
    if-eqz p3, :cond_6

    .line 110
    .line 111
    const/16 p3, 0x138c

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_6
    const/16 p3, 0x1389

    .line 115
    .line 116
    :goto_1
    iget-boolean p4, p1, Ld0/q;->k:Z

    .line 117
    .line 118
    invoke-virtual {p0, p1, p2, p4, p3}, Lb0/a;->g(Ljava/lang/Exception;LU/p;ZI)Lb0/j;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    throw p1
.end method

.method public final m()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lk0/r;->C0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 6
    .line 7
    invoke-virtual {v0}, Ld0/G;->n()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-boolean v1, v0, Ld0/G;->L:Z

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Ld0/G;->l()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    :cond_0
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method public final o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld0/G;->l()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final o0()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 2
    .line 3
    iget-boolean v1, v0, Ld0/G;->L:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Ld0/G;->n()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Ld0/G;->e()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Ld0/G;->p()V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    iput-boolean v1, v0, Ld0/G;->L:Z

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lk0/r;->H0:Lk0/q;

    .line 26
    .line 27
    iget-wide v0, v0, Lk0/q;->e:J

    .line 28
    .line 29
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    cmp-long v2, v0, v2

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    iput-wide v0, p0, Ld0/I;->g1:J
    :try_end_0
    .catch Ld0/r; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    return-void

    .line 41
    :catch_0
    move-exception v0

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-void

    .line 44
    :goto_0
    iget-boolean v1, p0, Lk0/r;->q0:Z

    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    const/16 v1, 0x138b

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    const/16 v1, 0x138a

    .line 52
    .line 53
    :goto_1
    iget-object v2, v0, Ld0/r;->m:LU/p;

    .line 54
    .line 55
    iget-boolean v3, v0, Ld0/r;->l:Z

    .line 56
    .line 57
    invoke-virtual {p0, v0, v2, v3, v1}, Lb0/a;->g(Ljava/lang/Exception;LU/p;ZI)Lb0/j;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    throw v0
.end method

.method public final p()V
    .locals 3

    .line 1
    iget-object v0, p0, Ld0/I;->S0:Ld0/o;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, Ld0/I;->b1:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Ld0/I;->X0:LU/p;

    .line 8
    .line 9
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    iput-wide v1, p0, Ld0/I;->g1:J

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, p0, Ld0/I;->d1:Z

    .line 18
    .line 19
    :try_start_0
    iget-object v1, p0, Ld0/I;->T0:Ld0/G;

    .line 20
    .line 21
    invoke-virtual {v1}, Ld0/G;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 22
    .line 23
    .line 24
    :try_start_1
    invoke-super {p0}, Lk0/r;->p()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lk0/r;->G0:Lb0/c;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ld0/o;->a(Lb0/c;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    iget-object v2, p0, Lk0/r;->G0:Lb0/c;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ld0/o;->a(Lb0/c;)V

    .line 37
    .line 38
    .line 39
    throw v1

    .line 40
    :catchall_1
    move-exception v1

    .line 41
    :try_start_2
    invoke-super {p0}, Lk0/r;->p()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, Lk0/r;->G0:Lb0/c;

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ld0/o;->a(Lb0/c;)V

    .line 47
    .line 48
    .line 49
    throw v1

    .line 50
    :catchall_2
    move-exception v1

    .line 51
    iget-object v2, p0, Lk0/r;->G0:Lb0/c;

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ld0/o;->a(Lb0/c;)V

    .line 54
    .line 55
    .line 56
    throw v1
.end method

.method public final q(ZZ)V
    .locals 3

    .line 1
    new-instance p1, Lb0/c;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lk0/r;->G0:Lb0/c;

    .line 7
    .line 8
    iget-object p2, p0, Ld0/I;->S0:Ld0/o;

    .line 9
    .line 10
    iget-object v0, p2, Ld0/o;->a:Landroid/os/Handler;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance v1, Ld0/n;

    .line 15
    .line 16
    const/4 v2, 0x6

    .line 17
    invoke-direct {v1, p2, p1, v2}, Ld0/n;-><init>(Ld0/o;Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, Lb0/a;->n:Lb0/l0;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget-boolean p1, p1, Lb0/l0;->b:Z

    .line 29
    .line 30
    iget-object p2, p0, Ld0/I;->T0:Ld0/G;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-boolean p1, p2, Ld0/G;->P:Z

    .line 35
    .line 36
    invoke-static {p1}, La/a;->u(Z)V

    .line 37
    .line 38
    .line 39
    iget-boolean p1, p2, Ld0/G;->V:Z

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    const/4 p1, 0x1

    .line 44
    iput-boolean p1, p2, Ld0/G;->V:Z

    .line 45
    .line 46
    invoke-virtual {p2}, Ld0/G;->r()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-boolean p1, p2, Ld0/G;->V:Z

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    iput-boolean p1, p2, Ld0/G;->V:Z

    .line 56
    .line 57
    invoke-virtual {p2}, Ld0/G;->r()V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_0
    iget-object p1, p0, Lb0/a;->p:Lc0/m;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    iput-object p1, p2, Ld0/G;->m:Lc0/m;

    .line 66
    .line 67
    iget-object p1, p0, Lb0/a;->q:LX/B;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    iget-object p2, p2, Ld0/G;->r:Ld0/x;

    .line 73
    .line 74
    iput-object p1, p2, Ld0/x;->f:LX/B;

    .line 75
    .line 76
    return-void
.end method

.method public final r(JZZ)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lk0/r;->r(JZZ)V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Ld0/I;->T0:Ld0/G;

    .line 5
    .line 6
    invoke-virtual {p3}, Ld0/G;->f()V

    .line 7
    .line 8
    .line 9
    iput-wide p1, p0, Ld0/I;->Z0:J

    .line 10
    .line 11
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    iput-wide p1, p0, Ld0/I;->g1:J

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    iput-boolean p1, p0, Ld0/I;->c1:Z

    .line 20
    .line 21
    iput-boolean p1, p0, Ld0/I;->d1:Z

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Ld0/I;->a1:Z

    .line 25
    .line 26
    return-void
.end method

.method public final s()V
    .locals 2

    .line 1
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 2
    .line 3
    iget-object v0, v0, Ld0/G;->r:Ld0/x;

    .line 4
    .line 5
    invoke-virtual {v0}, Ld0/x;->d()V

    .line 6
    .line 7
    .line 8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x23

    .line 11
    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Ld0/I;->U0:LC1/i;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v1, v0, LC1/i;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Ljava/util/HashSet;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V

    .line 23
    .line 24
    .line 25
    iget-object v0, v0, LC1/i;->n:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Landroid/media/LoudnessCodecController;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-static {v0}, LE/b0;->g(Landroid/media/LoudnessCodecController;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final t()V
    .locals 5

    .line 1
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Ld0/I;->c1:Z

    .line 5
    .line 6
    iput-boolean v1, p0, Ld0/I;->d1:Z

    .line 7
    .line 8
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    iput-wide v2, p0, Ld0/I;->g1:J

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    :try_start_0
    iput-boolean v1, p0, Lk0/r;->q0:Z

    .line 17
    .line 18
    invoke-virtual {p0}, Lk0/r;->p0()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lk0/r;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 22
    .line 23
    .line 24
    :try_start_1
    iget-object v3, p0, Lk0/r;->R:La3/b;

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v3, v2}, La3/b;->w(Lg0/e;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iput-object v2, p0, Lk0/r;->R:La3/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    .line 34
    iget-boolean v2, p0, Ld0/I;->b1:Z

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    iput-boolean v1, p0, Ld0/I;->b1:Z

    .line 39
    .line 40
    invoke-virtual {v0}, Ld0/G;->s()V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void

    .line 44
    :catchall_0
    move-exception v2

    .line 45
    goto :goto_1

    .line 46
    :catchall_1
    move-exception v3

    .line 47
    :try_start_2
    iget-object v4, p0, Lk0/r;->R:La3/b;

    .line 48
    .line 49
    if-eqz v4, :cond_2

    .line 50
    .line 51
    invoke-virtual {v4, v2}, La3/b;->w(Lg0/e;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    iput-object v2, p0, Lk0/r;->R:La3/b;

    .line 55
    .line 56
    throw v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 57
    :goto_1
    iget-boolean v3, p0, Ld0/I;->b1:Z

    .line 58
    .line 59
    if-eqz v3, :cond_3

    .line 60
    .line 61
    iput-boolean v1, p0, Ld0/I;->b1:Z

    .line 62
    .line 63
    invoke-virtual {v0}, Ld0/G;->s()V

    .line 64
    .line 65
    .line 66
    :cond_3
    throw v2
.end method

.method public final u()V
    .locals 1

    .line 1
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld0/G;->o()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Ld0/I;->f1:Z

    .line 8
    .line 9
    return-void
.end method

.method public final v()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Ld0/I;->E0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Ld0/I;->f1:Z

    .line 6
    .line 7
    iget-object v1, p0, Ld0/I;->T0:Ld0/G;

    .line 8
    .line 9
    iput-boolean v0, v1, Ld0/G;->O:Z

    .line 10
    .line 11
    invoke-virtual {v1}, Ld0/G;->n()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    iget-object v1, v1, Ld0/G;->t:Ld0/w;

    .line 18
    .line 19
    iget-object v2, v1, Ld0/w;->e:Ld0/y;

    .line 20
    .line 21
    const-wide/16 v3, 0x0

    .line 22
    .line 23
    iput-wide v3, v2, Ld0/y;->k:J

    .line 24
    .line 25
    iput v0, v2, Ld0/y;->t:I

    .line 26
    .line 27
    iput v0, v2, Ld0/y;->s:I

    .line 28
    .line 29
    iput-wide v3, v2, Ld0/y;->l:J

    .line 30
    .line 31
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    iput-wide v3, v2, Ld0/y;->y:J

    .line 37
    .line 38
    iput-wide v3, v2, Ld0/y;->z:J

    .line 39
    .line 40
    iget-wide v5, v2, Ld0/y;->u:J

    .line 41
    .line 42
    cmp-long v3, v5, v3

    .line 43
    .line 44
    if-nez v3, :cond_0

    .line 45
    .line 46
    iget-object v3, v2, Ld0/y;->h:Ld0/t;

    .line 47
    .line 48
    invoke-virtual {v3, v0}, Ld0/t;->a(I)V

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-virtual {v2}, Ld0/y;->a()J

    .line 52
    .line 53
    .line 54
    move-result-wide v3

    .line 55
    iput-wide v3, v2, Ld0/y;->w:J

    .line 56
    .line 57
    iget-boolean v2, v1, Ld0/w;->j:Z

    .line 58
    .line 59
    if-eqz v2, :cond_1

    .line 60
    .line 61
    invoke-virtual {v1}, Ld0/w;->c()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_2

    .line 66
    .line 67
    :cond_1
    iget-object v1, v1, Ld0/w;->a:Landroid/media/AudioTrack;

    .line 68
    .line 69
    invoke-virtual {v1}, Landroid/media/AudioTrack;->pause()V

    .line 70
    .line 71
    .line 72
    :cond_2
    iput-boolean v0, p0, Ld0/I;->d1:Z

    .line 73
    .line 74
    return-void
.end method

.method public final y0(LU/p;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lb0/a;->n:Lb0/l0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget v0, v0, Lb0/l0;->a:I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ld0/I;->D0(LU/p;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    and-int/lit16 v2, v0, 0x200

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Lb0/a;->n:Lb0/l0;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget v2, v2, Lb0/l0;->a:I

    .line 25
    .line 26
    const/4 v3, 0x2

    .line 27
    if-eq v2, v3, :cond_0

    .line 28
    .line 29
    and-int/lit16 v0, v0, 0x400

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    iget v0, p1, LU/p;->I:I

    .line 34
    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    iget v0, p1, LU/p;->J:I

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    :cond_0
    return v1

    .line 42
    :cond_1
    iget-object v0, p0, Ld0/I;->T0:Ld0/G;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Ld0/G;->h(LU/p;)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    return v1

    .line 51
    :cond_2
    const/4 p1, 0x0

    .line 52
    return p1
.end method

.method public final z0(Lk0/i;LU/p;)I
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-static {v2, v3, v3, v3}, Lb0/a;->f(IIII)I

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    iget-object v5, v1, LU/p;->n:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, LU/p;->n:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v5}, LU/G;->i(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    invoke-static {v3, v3, v3, v3}, Lb0/a;->f(IIII)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    return v1

    .line 26
    :cond_0
    iget v5, v1, LU/p;->O:I

    .line 27
    .line 28
    if-eqz v5, :cond_1

    .line 29
    .line 30
    move v7, v2

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move v7, v3

    .line 33
    :goto_0
    const/4 v8, 0x2

    .line 34
    if-eqz v5, :cond_3

    .line 35
    .line 36
    if-ne v5, v8, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move v5, v3

    .line 40
    goto :goto_2

    .line 41
    :cond_3
    :goto_1
    move v5, v2

    .line 42
    :goto_2
    const/16 v9, 0x20

    .line 43
    .line 44
    const-string v11, "audio/raw"

    .line 45
    .line 46
    const/16 v12, 0x8

    .line 47
    .line 48
    const/4 v13, 0x4

    .line 49
    iget-object v14, v0, Ld0/I;->T0:Ld0/G;

    .line 50
    .line 51
    if-eqz v5, :cond_6

    .line 52
    .line 53
    if-eqz v7, :cond_5

    .line 54
    .line 55
    invoke-static {v11, v3, v3}, Lk0/w;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 60
    .line 61
    .line 62
    move-result v15

    .line 63
    if-eqz v15, :cond_4

    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    goto :goto_3

    .line 67
    :cond_4
    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    check-cast v7, Lk0/n;

    .line 72
    .line 73
    :goto_3
    if-eqz v7, :cond_6

    .line 74
    .line 75
    :cond_5
    invoke-virtual {v0, v1}, Ld0/I;->D0(LU/p;)I

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    invoke-virtual {v14, v1}, Ld0/G;->h(LU/p;)I

    .line 80
    .line 81
    .line 82
    move-result v15

    .line 83
    if-eqz v15, :cond_7

    .line 84
    .line 85
    invoke-static {v13, v12, v9, v7}, Lb0/a;->f(IIII)I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    return v1

    .line 90
    :cond_6
    move v7, v3

    .line 91
    :cond_7
    invoke-virtual {v11, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v15

    .line 95
    if-eqz v15, :cond_8

    .line 96
    .line 97
    invoke-virtual {v14, v1}, Ld0/G;->h(LU/p;)I

    .line 98
    .line 99
    .line 100
    move-result v15

    .line 101
    if-eqz v15, :cond_14

    .line 102
    .line 103
    :cond_8
    iget v15, v1, LU/p;->F:I

    .line 104
    .line 105
    iget v2, v1, LU/p;->G:I

    .line 106
    .line 107
    move/from16 v17, v9

    .line 108
    .line 109
    new-instance v9, LU/o;

    .line 110
    .line 111
    invoke-direct {v9}, LU/o;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-static {v11}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v10

    .line 118
    iput-object v10, v9, LU/o;->m:Ljava/lang/String;

    .line 119
    .line 120
    iput v15, v9, LU/o;->E:I

    .line 121
    .line 122
    iput v2, v9, LU/o;->F:I

    .line 123
    .line 124
    iput v8, v9, LU/o;->G:I

    .line 125
    .line 126
    new-instance v2, LU/p;

    .line 127
    .line 128
    invoke-direct {v2, v9}, LU/p;-><init>(LU/o;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v14, v2}, Ld0/G;->h(LU/p;)I

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_14

    .line 136
    .line 137
    if-nez v6, :cond_9

    .line 138
    .line 139
    sget-object v2, Lv2/a0;->o:Lv2/a0;

    .line 140
    .line 141
    goto :goto_5

    .line 142
    :cond_9
    invoke-virtual {v14, v1}, Ld0/G;->h(LU/p;)I

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    if-eqz v2, :cond_b

    .line 147
    .line 148
    invoke-static {v11, v3, v3}, Lk0/w;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    if-eqz v6, :cond_a

    .line 157
    .line 158
    const/4 v10, 0x0

    .line 159
    goto :goto_4

    .line 160
    :cond_a
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    move-object v10, v2

    .line 165
    check-cast v10, Lk0/n;

    .line 166
    .line 167
    :goto_4
    if-eqz v10, :cond_b

    .line 168
    .line 169
    invoke-static {v10}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    goto :goto_5

    .line 174
    :cond_b
    move-object/from16 v2, p1

    .line 175
    .line 176
    invoke-static {v2, v1, v3, v3}, Lk0/w;->g(Lk0/i;LU/p;ZZ)Lv2/a0;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    :goto_5
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 181
    .line 182
    .line 183
    move-result v6

    .line 184
    if-eqz v6, :cond_c

    .line 185
    .line 186
    goto :goto_a

    .line 187
    :cond_c
    if-nez v5, :cond_d

    .line 188
    .line 189
    invoke-static {v8, v3, v3, v3}, Lb0/a;->f(IIII)I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    return v1

    .line 194
    :cond_d
    invoke-virtual {v2, v3}, Lv2/a0;->get(I)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    check-cast v4, Lk0/n;

    .line 199
    .line 200
    iget-object v5, v0, Ld0/I;->R0:Landroid/content/Context;

    .line 201
    .line 202
    invoke-virtual {v4, v5, v1}, Lk0/n;->e(Landroid/content/Context;LU/p;)Z

    .line 203
    .line 204
    .line 205
    move-result v6

    .line 206
    if-nez v6, :cond_f

    .line 207
    .line 208
    const/4 v8, 0x1

    .line 209
    :goto_6
    iget v9, v2, Lv2/a0;->n:I

    .line 210
    .line 211
    if-ge v8, v9, :cond_f

    .line 212
    .line 213
    invoke-virtual {v2, v8}, Lv2/a0;->get(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v9

    .line 217
    check-cast v9, Lk0/n;

    .line 218
    .line 219
    invoke-virtual {v9, v5, v1}, Lk0/n;->e(Landroid/content/Context;LU/p;)Z

    .line 220
    .line 221
    .line 222
    move-result v10

    .line 223
    if-eqz v10, :cond_e

    .line 224
    .line 225
    move/from16 v16, v3

    .line 226
    .line 227
    move-object v4, v9

    .line 228
    const/4 v2, 0x1

    .line 229
    goto :goto_7

    .line 230
    :cond_e
    add-int/lit8 v8, v8, 0x1

    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_f
    move v2, v6

    .line 234
    const/16 v16, 0x1

    .line 235
    .line 236
    :goto_7
    if-eqz v2, :cond_10

    .line 237
    .line 238
    goto :goto_8

    .line 239
    :cond_10
    const/4 v13, 0x3

    .line 240
    :goto_8
    if-eqz v2, :cond_11

    .line 241
    .line 242
    invoke-virtual {v4, v1}, Lk0/n;->f(LU/p;)Z

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    if-eqz v1, :cond_11

    .line 247
    .line 248
    const/16 v12, 0x10

    .line 249
    .line 250
    :cond_11
    iget-boolean v1, v4, Lk0/n;->g:Z

    .line 251
    .line 252
    if-eqz v1, :cond_12

    .line 253
    .line 254
    const/16 v1, 0x40

    .line 255
    .line 256
    goto :goto_9

    .line 257
    :cond_12
    move v1, v3

    .line 258
    :goto_9
    if-eqz v16, :cond_13

    .line 259
    .line 260
    const/16 v3, 0x80

    .line 261
    .line 262
    :cond_13
    or-int v2, v13, v12

    .line 263
    .line 264
    or-int/lit8 v2, v2, 0x20

    .line 265
    .line 266
    or-int/2addr v1, v2

    .line 267
    or-int/2addr v1, v3

    .line 268
    or-int/2addr v1, v7

    .line 269
    return v1

    .line 270
    :cond_14
    :goto_a
    return v4
.end method
