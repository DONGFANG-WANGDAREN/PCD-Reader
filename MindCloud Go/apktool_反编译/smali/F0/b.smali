.class public final LF0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/o;


# instance fields
.field public final a:LX/s;

.field public final b:LX/s;

.field public final c:LX/s;

.field public final d:LX/s;

.field public final e:LF0/c;

.field public f:Lz0/q;

.field public g:I

.field public h:Z

.field public i:J

.field public j:I

.field public k:I

.field public l:I

.field public m:J

.field public n:Z

.field public o:LF0/a;

.field public p:LF0/f;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LX/s;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, LX/s;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LF0/b;->a:LX/s;

    .line 11
    .line 12
    new-instance v0, LX/s;

    .line 13
    .line 14
    const/16 v1, 0x9

    .line 15
    .line 16
    invoke-direct {v0, v1}, LX/s;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LF0/b;->b:LX/s;

    .line 20
    .line 21
    new-instance v0, LX/s;

    .line 22
    .line 23
    const/16 v1, 0xb

    .line 24
    .line 25
    invoke-direct {v0, v1}, LX/s;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LF0/b;->c:LX/s;

    .line 29
    .line 30
    new-instance v0, LX/s;

    .line 31
    .line 32
    invoke-direct {v0}, LX/s;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, LF0/b;->d:LX/s;

    .line 36
    .line 37
    new-instance v0, LF0/c;

    .line 38
    .line 39
    new-instance v1, Lz0/n;

    .line 40
    .line 41
    invoke-direct {v1}, Lz0/n;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-direct {v0, v1}, LF0/e;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    iput-wide v1, v0, LF0/c;->c:J

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    new-array v2, v1, [J

    .line 56
    .line 57
    iput-object v2, v0, LF0/c;->d:[J

    .line 58
    .line 59
    new-array v1, v1, [J

    .line 60
    .line 61
    iput-object v1, v0, LF0/c;->e:[J

    .line 62
    .line 63
    iput-object v0, p0, LF0/b;->e:LF0/c;

    .line 64
    .line 65
    const/4 v0, 0x1

    .line 66
    iput v0, p0, LF0/b;->g:I

    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 0

    .line 1
    const-wide/16 p3, 0x0

    .line 2
    .line 3
    cmp-long p1, p1, p3

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput p1, p0, LF0/b;->g:I

    .line 10
    .line 11
    iput-boolean p2, p0, LF0/b;->h:Z

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x3

    .line 15
    iput p1, p0, LF0/b;->g:I

    .line 16
    .line 17
    :goto_0
    iput p2, p0, LF0/b;->j:I

    .line 18
    .line 19
    return-void
.end method

.method public final c(Lz0/p;)Z
    .locals 4

    .line 1
    iget-object v0, p0, LF0/b;->a:LX/s;

    .line 2
    .line 3
    iget-object v1, v0, LX/s;->a:[B

    .line 4
    .line 5
    check-cast p1, Lz0/l;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x3

    .line 9
    invoke-virtual {p1, v1, v2, v3, v2}, Lz0/l;->y([BIIZ)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v2}, LX/s;->M(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, LX/s;->C()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const v3, 0x464c56

    .line 20
    .line 21
    .line 22
    if-eq v1, v3, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v1, v0, LX/s;->a:[B

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    invoke-virtual {p1, v1, v2, v3, v2}, Lz0/l;->y([BIIZ)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2}, LX/s;->M(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, LX/s;->G()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    and-int/lit16 v1, v1, 0xfa

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object v1, v0, LX/s;->a:[B

    .line 44
    .line 45
    const/4 v3, 0x4

    .line 46
    invoke-virtual {p1, v1, v2, v3, v2}, Lz0/l;->y([BIIZ)Z

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v2}, LX/s;->M(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, LX/s;->m()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    iput v2, p1, Lz0/l;->p:I

    .line 57
    .line 58
    invoke-virtual {p1, v1, v2}, Lz0/l;->a(IZ)Z

    .line 59
    .line 60
    .line 61
    iget-object v1, v0, LX/s;->a:[B

    .line 62
    .line 63
    invoke-virtual {p1, v1, v2, v3, v2}, Lz0/l;->y([BIIZ)Z

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v2}, LX/s;->M(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, LX/s;->m()I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_2

    .line 74
    .line 75
    const/4 p1, 0x1

    .line 76
    return p1

    .line 77
    :cond_2
    :goto_0
    return v2
.end method

.method public final d(Lz0/p;LU/s;)I
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LF0/b;->f:Lz0/q;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    :cond_0
    :goto_0
    iget v2, v0, LF0/b;->g:I

    .line 11
    .line 12
    const/16 v3, 0x9

    .line 13
    .line 14
    const/16 v4, 0x8

    .line 15
    .line 16
    const/4 v5, 0x2

    .line 17
    const/4 v6, 0x4

    .line 18
    const/4 v7, 0x1

    .line 19
    if-eq v2, v7, :cond_28

    .line 20
    .line 21
    const/4 v9, 0x3

    .line 22
    if-eq v2, v5, :cond_27

    .line 23
    .line 24
    if-eq v2, v9, :cond_25

    .line 25
    .line 26
    if-ne v2, v6, :cond_24

    .line 27
    .line 28
    iget-boolean v2, v0, LF0/b;->h:Z

    .line 29
    .line 30
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    iget-object v13, v0, LF0/b;->e:LF0/c;

    .line 36
    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    iget-wide v14, v0, LF0/b;->i:J

    .line 40
    .line 41
    iget-wide v11, v0, LF0/b;->m:J

    .line 42
    .line 43
    add-long/2addr v14, v11

    .line 44
    :goto_1
    move-wide/from16 v17, v14

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_1
    iget-wide v11, v13, LF0/c;->c:J

    .line 48
    .line 49
    cmp-long v2, v11, v9

    .line 50
    .line 51
    if-nez v2, :cond_2

    .line 52
    .line 53
    const-wide/16 v17, 0x0

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    iget-wide v14, v0, LF0/b;->m:J

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :goto_2
    iget v2, v0, LF0/b;->k:I

    .line 60
    .line 61
    if-ne v2, v4, :cond_e

    .line 62
    .line 63
    iget-object v4, v0, LF0/b;->o:LF0/a;

    .line 64
    .line 65
    if-eqz v4, :cond_e

    .line 66
    .line 67
    iget-boolean v2, v0, LF0/b;->n:Z

    .line 68
    .line 69
    if-nez v2, :cond_3

    .line 70
    .line 71
    iget-object v2, v0, LF0/b;->f:Lz0/q;

    .line 72
    .line 73
    new-instance v3, LB0/b;

    .line 74
    .line 75
    invoke-direct {v3, v9, v10}, LB0/b;-><init>(J)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v2, v3}, Lz0/q;->o(Lz0/y;)V

    .line 79
    .line 80
    .line 81
    iput-boolean v7, v0, LF0/b;->n:Z

    .line 82
    .line 83
    :cond_3
    iget-object v2, v0, LF0/b;->o:LF0/a;

    .line 84
    .line 85
    invoke-virtual/range {p0 .. p1}, LF0/b;->f(Lz0/p;)LX/s;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    iget-object v4, v2, LF0/e;->b:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v4, Lz0/F;

    .line 92
    .line 93
    iget-boolean v11, v2, LF0/a;->c:Z

    .line 94
    .line 95
    const/4 v12, 0x1

    .line 96
    if-nez v11, :cond_9

    .line 97
    .line 98
    invoke-virtual {v3}, LX/s;->z()I

    .line 99
    .line 100
    .line 101
    move-result v11

    .line 102
    shr-int/lit8 v14, v11, 0x4

    .line 103
    .line 104
    and-int/lit8 v14, v14, 0xf

    .line 105
    .line 106
    iput v14, v2, LF0/a;->e:I

    .line 107
    .line 108
    const-string v15, "video/x-flv"

    .line 109
    .line 110
    const/16 p2, 0x0

    .line 111
    .line 112
    const/4 v8, 0x2

    .line 113
    if-ne v14, v8, :cond_4

    .line 114
    .line 115
    shr-int/lit8 v8, v11, 0x2

    .line 116
    .line 117
    and-int/lit8 v8, v8, 0x3

    .line 118
    .line 119
    sget-object v11, LF0/a;->f:[I

    .line 120
    .line 121
    aget v8, v11, v8

    .line 122
    .line 123
    new-instance v11, LU/o;

    .line 124
    .line 125
    invoke-direct {v11}, LU/o;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-static {v15}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v14

    .line 132
    iput-object v14, v11, LU/o;->l:Ljava/lang/String;

    .line 133
    .line 134
    const-string v14, "audio/mpeg"

    .line 135
    .line 136
    invoke-static {v14}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v14

    .line 140
    iput-object v14, v11, LU/o;->m:Ljava/lang/String;

    .line 141
    .line 142
    iput v12, v11, LU/o;->E:I

    .line 143
    .line 144
    iput v8, v11, LU/o;->F:I

    .line 145
    .line 146
    invoke-static {v11, v4}, LA2/j;->p(LU/o;Lz0/F;)V

    .line 147
    .line 148
    .line 149
    iput-boolean v12, v2, LF0/a;->d:Z

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_4
    const/4 v8, 0x7

    .line 153
    if-eq v14, v8, :cond_7

    .line 154
    .line 155
    const/16 v11, 0x8

    .line 156
    .line 157
    if-ne v14, v11, :cond_5

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_5
    const/16 v4, 0xa

    .line 161
    .line 162
    if-ne v14, v4, :cond_6

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :cond_6
    new-instance v1, LF0/d;

    .line 166
    .line 167
    new-instance v3, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    const-string v4, "Audio format not supported: "

    .line 170
    .line 171
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    iget v2, v2, LF0/a;->e:I

    .line 175
    .line 176
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    const/4 v3, 0x0

    .line 184
    invoke-direct {v1, v2, v3}, LF0/d;-><init>(Ljava/lang/String;I)V

    .line 185
    .line 186
    .line 187
    throw v1

    .line 188
    :cond_7
    :goto_3
    if-ne v14, v8, :cond_8

    .line 189
    .line 190
    const-string v8, "audio/g711-alaw"

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_8
    const-string v8, "audio/g711-mlaw"

    .line 194
    .line 195
    :goto_4
    new-instance v11, LU/o;

    .line 196
    .line 197
    invoke-direct {v11}, LU/o;-><init>()V

    .line 198
    .line 199
    .line 200
    invoke-static {v15}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v14

    .line 204
    iput-object v14, v11, LU/o;->l:Ljava/lang/String;

    .line 205
    .line 206
    invoke-static {v8}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v8

    .line 210
    iput-object v8, v11, LU/o;->m:Ljava/lang/String;

    .line 211
    .line 212
    iput v12, v11, LU/o;->E:I

    .line 213
    .line 214
    const/16 v8, 0x1f40

    .line 215
    .line 216
    iput v8, v11, LU/o;->F:I

    .line 217
    .line 218
    invoke-static {v11, v4}, LA2/j;->p(LU/o;Lz0/F;)V

    .line 219
    .line 220
    .line 221
    iput-boolean v12, v2, LF0/a;->d:Z

    .line 222
    .line 223
    :goto_5
    iput-boolean v12, v2, LF0/a;->c:Z

    .line 224
    .line 225
    goto :goto_6

    .line 226
    :cond_9
    const/16 p2, 0x0

    .line 227
    .line 228
    invoke-virtual {v3, v12}, LX/s;->N(I)V

    .line 229
    .line 230
    .line 231
    :goto_6
    iget-object v4, v2, LF0/e;->b:Ljava/lang/Object;

    .line 232
    .line 233
    check-cast v4, Lz0/F;

    .line 234
    .line 235
    iget v8, v2, LF0/a;->e:I

    .line 236
    .line 237
    const/4 v11, 0x2

    .line 238
    const/4 v12, 0x1

    .line 239
    if-ne v8, v11, :cond_a

    .line 240
    .line 241
    invoke-virtual {v3}, LX/s;->a()I

    .line 242
    .line 243
    .line 244
    move-result v8

    .line 245
    invoke-interface {v4, v8, v3}, Lz0/F;->e(ILX/s;)V

    .line 246
    .line 247
    .line 248
    iget-object v2, v2, LF0/e;->b:Ljava/lang/Object;

    .line 249
    .line 250
    move-object/from16 v16, v2

    .line 251
    .line 252
    check-cast v16, Lz0/F;

    .line 253
    .line 254
    const/16 v21, 0x0

    .line 255
    .line 256
    const/16 v22, 0x0

    .line 257
    .line 258
    const/16 v19, 0x1

    .line 259
    .line 260
    move/from16 v20, v8

    .line 261
    .line 262
    invoke-interface/range {v16 .. v22}, Lz0/F;->g(JIIILz0/E;)V

    .line 263
    .line 264
    .line 265
    :goto_7
    move v11, v12

    .line 266
    goto :goto_8

    .line 267
    :cond_a
    invoke-virtual {v3}, LX/s;->z()I

    .line 268
    .line 269
    .line 270
    move-result v8

    .line 271
    const/4 v11, 0x0

    .line 272
    if-nez v8, :cond_b

    .line 273
    .line 274
    iget-boolean v14, v2, LF0/a;->d:Z

    .line 275
    .line 276
    if-nez v14, :cond_b

    .line 277
    .line 278
    invoke-virtual {v3}, LX/s;->a()I

    .line 279
    .line 280
    .line 281
    move-result v8

    .line 282
    new-array v14, v8, [B

    .line 283
    .line 284
    invoke-virtual {v3, v14, v11, v8}, LX/s;->k([BII)V

    .line 285
    .line 286
    .line 287
    new-instance v3, LX/r;

    .line 288
    .line 289
    invoke-direct {v3, v14, v8}, LX/r;-><init>([BI)V

    .line 290
    .line 291
    .line 292
    invoke-static {v3, v11}, Lz0/b;->s(LX/r;Z)Lz0/a;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    new-instance v8, LU/o;

    .line 297
    .line 298
    invoke-direct {v8}, LU/o;-><init>()V

    .line 299
    .line 300
    .line 301
    const-string v15, "video/x-flv"

    .line 302
    .line 303
    invoke-static {v15}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v15

    .line 307
    iput-object v15, v8, LU/o;->l:Ljava/lang/String;

    .line 308
    .line 309
    const-string v15, "audio/mp4a-latm"

    .line 310
    .line 311
    invoke-static {v15}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v15

    .line 315
    iput-object v15, v8, LU/o;->m:Ljava/lang/String;

    .line 316
    .line 317
    iget-object v15, v3, Lz0/a;->a:Ljava/lang/String;

    .line 318
    .line 319
    iput-object v15, v8, LU/o;->j:Ljava/lang/String;

    .line 320
    .line 321
    iget v15, v3, Lz0/a;->c:I

    .line 322
    .line 323
    iput v15, v8, LU/o;->E:I

    .line 324
    .line 325
    iget v3, v3, Lz0/a;->b:I

    .line 326
    .line 327
    iput v3, v8, LU/o;->F:I

    .line 328
    .line 329
    invoke-static {v14}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 330
    .line 331
    .line 332
    move-result-object v3

    .line 333
    iput-object v3, v8, LU/o;->p:Ljava/util/List;

    .line 334
    .line 335
    invoke-static {v8, v4}, LA2/j;->p(LU/o;Lz0/F;)V

    .line 336
    .line 337
    .line 338
    iput-boolean v12, v2, LF0/a;->d:Z

    .line 339
    .line 340
    goto :goto_8

    .line 341
    :cond_b
    iget v14, v2, LF0/a;->e:I

    .line 342
    .line 343
    const/16 v15, 0xa

    .line 344
    .line 345
    if-ne v14, v15, :cond_c

    .line 346
    .line 347
    if-ne v8, v12, :cond_d

    .line 348
    .line 349
    :cond_c
    invoke-virtual {v3}, LX/s;->a()I

    .line 350
    .line 351
    .line 352
    move-result v8

    .line 353
    invoke-interface {v4, v8, v3}, Lz0/F;->e(ILX/s;)V

    .line 354
    .line 355
    .line 356
    iget-object v2, v2, LF0/e;->b:Ljava/lang/Object;

    .line 357
    .line 358
    move-object/from16 v16, v2

    .line 359
    .line 360
    check-cast v16, Lz0/F;

    .line 361
    .line 362
    const/16 v21, 0x0

    .line 363
    .line 364
    const/16 v22, 0x0

    .line 365
    .line 366
    const/16 v19, 0x1

    .line 367
    .line 368
    move/from16 v20, v8

    .line 369
    .line 370
    invoke-interface/range {v16 .. v22}, Lz0/F;->g(JIIILz0/E;)V

    .line 371
    .line 372
    .line 373
    goto :goto_7

    .line 374
    :cond_d
    :goto_8
    move v3, v7

    .line 375
    move-wide/from16 v19, v9

    .line 376
    .line 377
    move v2, v11

    .line 378
    goto/16 :goto_11

    .line 379
    .line 380
    :cond_e
    const/16 p2, 0x0

    .line 381
    .line 382
    if-ne v2, v3, :cond_18

    .line 383
    .line 384
    iget-object v3, v0, LF0/b;->p:LF0/f;

    .line 385
    .line 386
    if-eqz v3, :cond_18

    .line 387
    .line 388
    iget-boolean v2, v0, LF0/b;->n:Z

    .line 389
    .line 390
    if-nez v2, :cond_f

    .line 391
    .line 392
    iget-object v2, v0, LF0/b;->f:Lz0/q;

    .line 393
    .line 394
    new-instance v3, LB0/b;

    .line 395
    .line 396
    invoke-direct {v3, v9, v10}, LB0/b;-><init>(J)V

    .line 397
    .line 398
    .line 399
    invoke-interface {v2, v3}, Lz0/q;->o(Lz0/y;)V

    .line 400
    .line 401
    .line 402
    iput-boolean v7, v0, LF0/b;->n:Z

    .line 403
    .line 404
    :cond_f
    iget-object v2, v0, LF0/b;->p:LF0/f;

    .line 405
    .line 406
    invoke-virtual/range {p0 .. p1}, LF0/b;->f(Lz0/p;)LX/s;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 411
    .line 412
    .line 413
    invoke-virtual {v3}, LX/s;->z()I

    .line 414
    .line 415
    .line 416
    move-result v4

    .line 417
    shr-int/lit8 v8, v4, 0x4

    .line 418
    .line 419
    and-int/lit8 v8, v8, 0xf

    .line 420
    .line 421
    and-int/lit8 v4, v4, 0xf

    .line 422
    .line 423
    const/4 v11, 0x7

    .line 424
    if-ne v4, v11, :cond_17

    .line 425
    .line 426
    iput v8, v2, LF0/f;->h:I

    .line 427
    .line 428
    const/4 v4, 0x5

    .line 429
    if-eq v8, v4, :cond_10

    .line 430
    .line 431
    const/4 v4, 0x1

    .line 432
    goto :goto_9

    .line 433
    :cond_10
    const/4 v4, 0x0

    .line 434
    :goto_9
    if-eqz v4, :cond_16

    .line 435
    .line 436
    iget-object v4, v2, LF0/f;->c:LX/s;

    .line 437
    .line 438
    iget-object v8, v2, LF0/e;->b:Ljava/lang/Object;

    .line 439
    .line 440
    check-cast v8, Lz0/F;

    .line 441
    .line 442
    iget-object v11, v2, LF0/f;->d:LX/s;

    .line 443
    .line 444
    invoke-virtual {v3}, LX/s;->z()I

    .line 445
    .line 446
    .line 447
    move-result v12

    .line 448
    const/4 v14, 0x3

    .line 449
    invoke-virtual {v3, v14}, LX/s;->f(I)V

    .line 450
    .line 451
    .line 452
    iget-object v15, v3, LX/s;->a:[B

    .line 453
    .line 454
    move-wide/from16 v19, v9

    .line 455
    .line 456
    iget v9, v3, LX/s;->b:I

    .line 457
    .line 458
    add-int/lit8 v10, v9, 0x1

    .line 459
    .line 460
    iput v10, v3, LX/s;->b:I

    .line 461
    .line 462
    move/from16 v16, v14

    .line 463
    .line 464
    aget-byte v14, v15, v9

    .line 465
    .line 466
    and-int/lit16 v14, v14, 0xff

    .line 467
    .line 468
    shl-int/lit8 v14, v14, 0x18

    .line 469
    .line 470
    shr-int/lit8 v14, v14, 0x8

    .line 471
    .line 472
    add-int/lit8 v5, v9, 0x2

    .line 473
    .line 474
    iput v5, v3, LX/s;->b:I

    .line 475
    .line 476
    aget-byte v10, v15, v10

    .line 477
    .line 478
    and-int/lit16 v10, v10, 0xff

    .line 479
    .line 480
    shl-int/lit8 v10, v10, 0x8

    .line 481
    .line 482
    or-int/2addr v10, v14

    .line 483
    add-int/lit8 v9, v9, 0x3

    .line 484
    .line 485
    iput v9, v3, LX/s;->b:I

    .line 486
    .line 487
    aget-byte v5, v15, v5

    .line 488
    .line 489
    and-int/lit16 v5, v5, 0xff

    .line 490
    .line 491
    or-int/2addr v5, v10

    .line 492
    int-to-long v9, v5

    .line 493
    const-wide/16 v14, 0x3e8

    .line 494
    .line 495
    mul-long/2addr v9, v14

    .line 496
    add-long v23, v9, v17

    .line 497
    .line 498
    const/4 v5, 0x0

    .line 499
    const/4 v9, 0x1

    .line 500
    if-nez v12, :cond_11

    .line 501
    .line 502
    iget-boolean v10, v2, LF0/f;->f:Z

    .line 503
    .line 504
    if-nez v10, :cond_11

    .line 505
    .line 506
    new-instance v4, LX/s;

    .line 507
    .line 508
    invoke-virtual {v3}, LX/s;->a()I

    .line 509
    .line 510
    .line 511
    move-result v10

    .line 512
    new-array v10, v10, [B

    .line 513
    .line 514
    invoke-direct {v4, v10}, LX/s;-><init>([B)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v3}, LX/s;->a()I

    .line 518
    .line 519
    .line 520
    move-result v11

    .line 521
    invoke-virtual {v3, v10, v5, v11}, LX/s;->k([BII)V

    .line 522
    .line 523
    .line 524
    invoke-static {v4}, Lz0/e;->a(LX/s;)Lz0/e;

    .line 525
    .line 526
    .line 527
    move-result-object v3

    .line 528
    iget v4, v3, Lz0/e;->b:I

    .line 529
    .line 530
    iput v4, v2, LF0/f;->e:I

    .line 531
    .line 532
    new-instance v4, LU/o;

    .line 533
    .line 534
    invoke-direct {v4}, LU/o;-><init>()V

    .line 535
    .line 536
    .line 537
    const-string v10, "video/x-flv"

    .line 538
    .line 539
    invoke-static {v10}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v10

    .line 543
    iput-object v10, v4, LU/o;->l:Ljava/lang/String;

    .line 544
    .line 545
    const-string v10, "video/avc"

    .line 546
    .line 547
    invoke-static {v10}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v10

    .line 551
    iput-object v10, v4, LU/o;->m:Ljava/lang/String;

    .line 552
    .line 553
    iget-object v10, v3, Lz0/e;->l:Ljava/lang/String;

    .line 554
    .line 555
    iput-object v10, v4, LU/o;->j:Ljava/lang/String;

    .line 556
    .line 557
    iget v10, v3, Lz0/e;->c:I

    .line 558
    .line 559
    iput v10, v4, LU/o;->t:I

    .line 560
    .line 561
    iget v10, v3, Lz0/e;->d:I

    .line 562
    .line 563
    iput v10, v4, LU/o;->u:I

    .line 564
    .line 565
    iget v10, v3, Lz0/e;->k:F

    .line 566
    .line 567
    iput v10, v4, LU/o;->z:F

    .line 568
    .line 569
    iget-object v3, v3, Lz0/e;->a:Ljava/util/ArrayList;

    .line 570
    .line 571
    iput-object v3, v4, LU/o;->p:Ljava/util/List;

    .line 572
    .line 573
    invoke-static {v4, v8}, LA2/j;->p(LU/o;Lz0/F;)V

    .line 574
    .line 575
    .line 576
    iput-boolean v9, v2, LF0/f;->f:Z

    .line 577
    .line 578
    goto :goto_c

    .line 579
    :cond_11
    if-ne v12, v9, :cond_15

    .line 580
    .line 581
    iget-boolean v10, v2, LF0/f;->f:Z

    .line 582
    .line 583
    if-eqz v10, :cond_15

    .line 584
    .line 585
    iget v10, v2, LF0/f;->h:I

    .line 586
    .line 587
    if-ne v10, v9, :cond_12

    .line 588
    .line 589
    move/from16 v25, v9

    .line 590
    .line 591
    goto :goto_a

    .line 592
    :cond_12
    move/from16 v25, v5

    .line 593
    .line 594
    :goto_a
    iget-boolean v10, v2, LF0/f;->g:Z

    .line 595
    .line 596
    if-nez v10, :cond_13

    .line 597
    .line 598
    if-nez v25, :cond_13

    .line 599
    .line 600
    goto :goto_c

    .line 601
    :cond_13
    iget-object v10, v11, LX/s;->a:[B

    .line 602
    .line 603
    aput-byte v5, v10, v5

    .line 604
    .line 605
    aput-byte v5, v10, v9

    .line 606
    .line 607
    const/4 v12, 0x2

    .line 608
    aput-byte v5, v10, v12

    .line 609
    .line 610
    iget v10, v2, LF0/f;->e:I

    .line 611
    .line 612
    const/4 v12, 0x4

    .line 613
    rsub-int/lit8 v10, v10, 0x4

    .line 614
    .line 615
    move/from16 v26, v5

    .line 616
    .line 617
    :goto_b
    invoke-virtual {v3}, LX/s;->a()I

    .line 618
    .line 619
    .line 620
    move-result v14

    .line 621
    if-lez v14, :cond_14

    .line 622
    .line 623
    iget-object v14, v11, LX/s;->a:[B

    .line 624
    .line 625
    iget v15, v2, LF0/f;->e:I

    .line 626
    .line 627
    invoke-virtual {v3, v14, v10, v15}, LX/s;->k([BII)V

    .line 628
    .line 629
    .line 630
    invoke-virtual {v11, v5}, LX/s;->M(I)V

    .line 631
    .line 632
    .line 633
    invoke-virtual {v11}, LX/s;->D()I

    .line 634
    .line 635
    .line 636
    move-result v14

    .line 637
    invoke-virtual {v4, v5}, LX/s;->M(I)V

    .line 638
    .line 639
    .line 640
    invoke-interface {v8, v12, v4}, Lz0/F;->e(ILX/s;)V

    .line 641
    .line 642
    .line 643
    add-int/lit8 v26, v26, 0x4

    .line 644
    .line 645
    invoke-interface {v8, v14, v3}, Lz0/F;->e(ILX/s;)V

    .line 646
    .line 647
    .line 648
    add-int v26, v26, v14

    .line 649
    .line 650
    goto :goto_b

    .line 651
    :cond_14
    iget-object v3, v2, LF0/e;->b:Ljava/lang/Object;

    .line 652
    .line 653
    move-object/from16 v22, v3

    .line 654
    .line 655
    check-cast v22, Lz0/F;

    .line 656
    .line 657
    const/16 v27, 0x0

    .line 658
    .line 659
    const/16 v28, 0x0

    .line 660
    .line 661
    invoke-interface/range {v22 .. v28}, Lz0/F;->g(JIIILz0/E;)V

    .line 662
    .line 663
    .line 664
    iput-boolean v9, v2, LF0/f;->g:Z

    .line 665
    .line 666
    move v5, v9

    .line 667
    :cond_15
    :goto_c
    if-eqz v5, :cond_20

    .line 668
    .line 669
    move v2, v7

    .line 670
    goto :goto_d

    .line 671
    :cond_16
    move-wide/from16 v19, v9

    .line 672
    .line 673
    goto/16 :goto_10

    .line 674
    .line 675
    :goto_d
    move v3, v7

    .line 676
    goto/16 :goto_11

    .line 677
    .line 678
    :cond_17
    new-instance v1, LF0/d;

    .line 679
    .line 680
    const-string v2, "Video format not supported: "

    .line 681
    .line 682
    invoke-static {v4, v2}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object v2

    .line 686
    const/4 v3, 0x0

    .line 687
    invoke-direct {v1, v2, v3}, LF0/d;-><init>(Ljava/lang/String;I)V

    .line 688
    .line 689
    .line 690
    throw v1

    .line 691
    :cond_18
    move-wide/from16 v19, v9

    .line 692
    .line 693
    const/16 v3, 0x12

    .line 694
    .line 695
    if-ne v2, v3, :cond_21

    .line 696
    .line 697
    iget-boolean v2, v0, LF0/b;->n:Z

    .line 698
    .line 699
    if-nez v2, :cond_21

    .line 700
    .line 701
    invoke-virtual/range {p0 .. p1}, LF0/b;->f(Lz0/p;)LX/s;

    .line 702
    .line 703
    .line 704
    move-result-object v2

    .line 705
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 706
    .line 707
    .line 708
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 709
    .line 710
    .line 711
    invoke-virtual {v2}, LX/s;->z()I

    .line 712
    .line 713
    .line 714
    move-result v3

    .line 715
    const/4 v4, 0x2

    .line 716
    if-eq v3, v4, :cond_19

    .line 717
    .line 718
    goto/16 :goto_f

    .line 719
    .line 720
    :cond_19
    invoke-static {v2}, LF0/c;->l(LX/s;)Ljava/lang/String;

    .line 721
    .line 722
    .line 723
    move-result-object v3

    .line 724
    const-string v4, "onMetaData"

    .line 725
    .line 726
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 727
    .line 728
    .line 729
    move-result v3

    .line 730
    if-nez v3, :cond_1a

    .line 731
    .line 732
    goto/16 :goto_f

    .line 733
    .line 734
    :cond_1a
    invoke-virtual {v2}, LX/s;->a()I

    .line 735
    .line 736
    .line 737
    move-result v3

    .line 738
    if-nez v3, :cond_1b

    .line 739
    .line 740
    goto/16 :goto_f

    .line 741
    .line 742
    :cond_1b
    invoke-virtual {v2}, LX/s;->z()I

    .line 743
    .line 744
    .line 745
    move-result v3

    .line 746
    const/16 v4, 0x8

    .line 747
    .line 748
    if-eq v3, v4, :cond_1c

    .line 749
    .line 750
    goto/16 :goto_f

    .line 751
    .line 752
    :cond_1c
    invoke-static {v2}, LF0/c;->k(LX/s;)Ljava/util/HashMap;

    .line 753
    .line 754
    .line 755
    move-result-object v2

    .line 756
    const-string v3, "duration"

    .line 757
    .line 758
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 759
    .line 760
    .line 761
    move-result-object v3

    .line 762
    instance-of v4, v3, Ljava/lang/Double;

    .line 763
    .line 764
    const-wide v8, 0x412e848000000000L    # 1000000.0

    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    if-eqz v4, :cond_1d

    .line 770
    .line 771
    check-cast v3, Ljava/lang/Double;

    .line 772
    .line 773
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 774
    .line 775
    .line 776
    move-result-wide v3

    .line 777
    const-wide/16 v10, 0x0

    .line 778
    .line 779
    cmpl-double v5, v3, v10

    .line 780
    .line 781
    if-lez v5, :cond_1d

    .line 782
    .line 783
    mul-double/2addr v3, v8

    .line 784
    double-to-long v3, v3

    .line 785
    iput-wide v3, v13, LF0/c;->c:J

    .line 786
    .line 787
    :cond_1d
    const-string v3, "keyframes"

    .line 788
    .line 789
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v2

    .line 793
    instance-of v3, v2, Ljava/util/Map;

    .line 794
    .line 795
    if-eqz v3, :cond_1f

    .line 796
    .line 797
    check-cast v2, Ljava/util/Map;

    .line 798
    .line 799
    const-string v3, "filepositions"

    .line 800
    .line 801
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 802
    .line 803
    .line 804
    move-result-object v3

    .line 805
    const-string v4, "times"

    .line 806
    .line 807
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 808
    .line 809
    .line 810
    move-result-object v2

    .line 811
    instance-of v4, v3, Ljava/util/List;

    .line 812
    .line 813
    if-eqz v4, :cond_1f

    .line 814
    .line 815
    instance-of v4, v2, Ljava/util/List;

    .line 816
    .line 817
    if-eqz v4, :cond_1f

    .line 818
    .line 819
    check-cast v3, Ljava/util/List;

    .line 820
    .line 821
    check-cast v2, Ljava/util/List;

    .line 822
    .line 823
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 824
    .line 825
    .line 826
    move-result v4

    .line 827
    new-array v5, v4, [J

    .line 828
    .line 829
    iput-object v5, v13, LF0/c;->d:[J

    .line 830
    .line 831
    new-array v5, v4, [J

    .line 832
    .line 833
    iput-object v5, v13, LF0/c;->e:[J

    .line 834
    .line 835
    const/4 v5, 0x0

    .line 836
    move v10, v5

    .line 837
    :goto_e
    if-ge v10, v4, :cond_1f

    .line 838
    .line 839
    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 840
    .line 841
    .line 842
    move-result-object v11

    .line 843
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 844
    .line 845
    .line 846
    move-result-object v12

    .line 847
    instance-of v14, v12, Ljava/lang/Double;

    .line 848
    .line 849
    if-eqz v14, :cond_1e

    .line 850
    .line 851
    instance-of v14, v11, Ljava/lang/Double;

    .line 852
    .line 853
    if-eqz v14, :cond_1e

    .line 854
    .line 855
    iget-object v14, v13, LF0/c;->d:[J

    .line 856
    .line 857
    check-cast v12, Ljava/lang/Double;

    .line 858
    .line 859
    invoke-virtual {v12}, Ljava/lang/Double;->doubleValue()D

    .line 860
    .line 861
    .line 862
    move-result-wide v16

    .line 863
    move-wide/from16 v22, v8

    .line 864
    .line 865
    mul-double v8, v16, v22

    .line 866
    .line 867
    double-to-long v8, v8

    .line 868
    aput-wide v8, v14, v10

    .line 869
    .line 870
    iget-object v8, v13, LF0/c;->e:[J

    .line 871
    .line 872
    check-cast v11, Ljava/lang/Double;

    .line 873
    .line 874
    invoke-virtual {v11}, Ljava/lang/Double;->longValue()J

    .line 875
    .line 876
    .line 877
    move-result-wide v11

    .line 878
    aput-wide v11, v8, v10

    .line 879
    .line 880
    add-int/lit8 v10, v10, 0x1

    .line 881
    .line 882
    move-wide/from16 v8, v22

    .line 883
    .line 884
    goto :goto_e

    .line 885
    :cond_1e
    new-array v2, v5, [J

    .line 886
    .line 887
    iput-object v2, v13, LF0/c;->d:[J

    .line 888
    .line 889
    new-array v2, v5, [J

    .line 890
    .line 891
    iput-object v2, v13, LF0/c;->e:[J

    .line 892
    .line 893
    :cond_1f
    :goto_f
    iget-wide v2, v13, LF0/c;->c:J

    .line 894
    .line 895
    cmp-long v4, v2, v19

    .line 896
    .line 897
    if-eqz v4, :cond_20

    .line 898
    .line 899
    iget-object v4, v0, LF0/b;->f:Lz0/q;

    .line 900
    .line 901
    new-instance v5, Lz0/w;

    .line 902
    .line 903
    iget-object v8, v13, LF0/c;->e:[J

    .line 904
    .line 905
    iget-object v9, v13, LF0/c;->d:[J

    .line 906
    .line 907
    invoke-direct {v5, v2, v3, v8, v9}, Lz0/w;-><init>(J[J[J)V

    .line 908
    .line 909
    .line 910
    invoke-interface {v4, v5}, Lz0/q;->o(Lz0/y;)V

    .line 911
    .line 912
    .line 913
    iput-boolean v7, v0, LF0/b;->n:Z

    .line 914
    .line 915
    :cond_20
    :goto_10
    move/from16 v2, p2

    .line 916
    .line 917
    goto/16 :goto_d

    .line 918
    .line 919
    :cond_21
    iget v2, v0, LF0/b;->l:I

    .line 920
    .line 921
    invoke-interface {v1, v2}, Lz0/p;->q(I)V

    .line 922
    .line 923
    .line 924
    move/from16 v2, p2

    .line 925
    .line 926
    move v3, v2

    .line 927
    :goto_11
    iget-boolean v4, v0, LF0/b;->h:Z

    .line 928
    .line 929
    if-nez v4, :cond_23

    .line 930
    .line 931
    if-eqz v2, :cond_23

    .line 932
    .line 933
    iput-boolean v7, v0, LF0/b;->h:Z

    .line 934
    .line 935
    iget-wide v4, v13, LF0/c;->c:J

    .line 936
    .line 937
    cmp-long v2, v4, v19

    .line 938
    .line 939
    if-nez v2, :cond_22

    .line 940
    .line 941
    iget-wide v4, v0, LF0/b;->m:J

    .line 942
    .line 943
    neg-long v11, v4

    .line 944
    goto :goto_12

    .line 945
    :cond_22
    const-wide/16 v11, 0x0

    .line 946
    .line 947
    :goto_12
    iput-wide v11, v0, LF0/b;->i:J

    .line 948
    .line 949
    :cond_23
    iput v6, v0, LF0/b;->j:I

    .line 950
    .line 951
    const/4 v2, 0x2

    .line 952
    iput v2, v0, LF0/b;->g:I

    .line 953
    .line 954
    if-eqz v3, :cond_0

    .line 955
    .line 956
    return p2

    .line 957
    :cond_24
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 958
    .line 959
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 960
    .line 961
    .line 962
    throw v1

    .line 963
    :cond_25
    const/16 p2, 0x0

    .line 964
    .line 965
    iget-object v2, v0, LF0/b;->c:LX/s;

    .line 966
    .line 967
    iget-object v3, v2, LX/s;->a:[B

    .line 968
    .line 969
    const/16 v4, 0xb

    .line 970
    .line 971
    move/from16 v5, p2

    .line 972
    .line 973
    invoke-interface {v1, v3, v5, v4, v7}, Lz0/p;->h([BIIZ)Z

    .line 974
    .line 975
    .line 976
    move-result v3

    .line 977
    if-nez v3, :cond_26

    .line 978
    .line 979
    goto :goto_13

    .line 980
    :cond_26
    invoke-virtual {v2, v5}, LX/s;->M(I)V

    .line 981
    .line 982
    .line 983
    invoke-virtual {v2}, LX/s;->z()I

    .line 984
    .line 985
    .line 986
    move-result v3

    .line 987
    iput v3, v0, LF0/b;->k:I

    .line 988
    .line 989
    invoke-virtual {v2}, LX/s;->C()I

    .line 990
    .line 991
    .line 992
    move-result v3

    .line 993
    iput v3, v0, LF0/b;->l:I

    .line 994
    .line 995
    invoke-virtual {v2}, LX/s;->C()I

    .line 996
    .line 997
    .line 998
    move-result v3

    .line 999
    int-to-long v3, v3

    .line 1000
    iput-wide v3, v0, LF0/b;->m:J

    .line 1001
    .line 1002
    invoke-virtual {v2}, LX/s;->z()I

    .line 1003
    .line 1004
    .line 1005
    move-result v3

    .line 1006
    shl-int/lit8 v3, v3, 0x18

    .line 1007
    .line 1008
    int-to-long v3, v3

    .line 1009
    iget-wide v7, v0, LF0/b;->m:J

    .line 1010
    .line 1011
    or-long/2addr v3, v7

    .line 1012
    const-wide/16 v7, 0x3e8

    .line 1013
    .line 1014
    mul-long/2addr v3, v7

    .line 1015
    iput-wide v3, v0, LF0/b;->m:J

    .line 1016
    .line 1017
    invoke-virtual {v2, v9}, LX/s;->N(I)V

    .line 1018
    .line 1019
    .line 1020
    iput v6, v0, LF0/b;->g:I

    .line 1021
    .line 1022
    goto/16 :goto_0

    .line 1023
    .line 1024
    :cond_27
    iget v2, v0, LF0/b;->j:I

    .line 1025
    .line 1026
    invoke-interface {v1, v2}, Lz0/p;->q(I)V

    .line 1027
    .line 1028
    .line 1029
    const/4 v5, 0x0

    .line 1030
    iput v5, v0, LF0/b;->j:I

    .line 1031
    .line 1032
    iput v9, v0, LF0/b;->g:I

    .line 1033
    .line 1034
    goto/16 :goto_0

    .line 1035
    .line 1036
    :cond_28
    const/4 v5, 0x0

    .line 1037
    iget-object v2, v0, LF0/b;->b:LX/s;

    .line 1038
    .line 1039
    iget-object v8, v2, LX/s;->a:[B

    .line 1040
    .line 1041
    invoke-interface {v1, v8, v5, v3, v7}, Lz0/p;->h([BIIZ)Z

    .line 1042
    .line 1043
    .line 1044
    move-result v8

    .line 1045
    if-nez v8, :cond_29

    .line 1046
    .line 1047
    :goto_13
    const/4 v1, -0x1

    .line 1048
    return v1

    .line 1049
    :cond_29
    invoke-virtual {v2, v5}, LX/s;->M(I)V

    .line 1050
    .line 1051
    .line 1052
    invoke-virtual {v2, v6}, LX/s;->N(I)V

    .line 1053
    .line 1054
    .line 1055
    invoke-virtual {v2}, LX/s;->z()I

    .line 1056
    .line 1057
    .line 1058
    move-result v6

    .line 1059
    and-int/lit8 v8, v6, 0x4

    .line 1060
    .line 1061
    if-eqz v8, :cond_2a

    .line 1062
    .line 1063
    move v8, v7

    .line 1064
    goto :goto_14

    .line 1065
    :cond_2a
    move v8, v5

    .line 1066
    :goto_14
    and-int/lit8 v6, v6, 0x1

    .line 1067
    .line 1068
    if-eqz v6, :cond_2b

    .line 1069
    .line 1070
    move v5, v7

    .line 1071
    :cond_2b
    if-eqz v8, :cond_2c

    .line 1072
    .line 1073
    iget-object v6, v0, LF0/b;->o:LF0/a;

    .line 1074
    .line 1075
    if-nez v6, :cond_2c

    .line 1076
    .line 1077
    new-instance v6, LF0/a;

    .line 1078
    .line 1079
    iget-object v8, v0, LF0/b;->f:Lz0/q;

    .line 1080
    .line 1081
    invoke-interface {v8, v4, v7}, Lz0/q;->u(II)Lz0/F;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v4

    .line 1085
    invoke-direct {v6, v4}, LF0/e;-><init>(Ljava/lang/Object;)V

    .line 1086
    .line 1087
    .line 1088
    iput-object v6, v0, LF0/b;->o:LF0/a;

    .line 1089
    .line 1090
    :cond_2c
    if-eqz v5, :cond_2d

    .line 1091
    .line 1092
    iget-object v4, v0, LF0/b;->p:LF0/f;

    .line 1093
    .line 1094
    if-nez v4, :cond_2d

    .line 1095
    .line 1096
    new-instance v4, LF0/f;

    .line 1097
    .line 1098
    iget-object v5, v0, LF0/b;->f:Lz0/q;

    .line 1099
    .line 1100
    const/4 v6, 0x2

    .line 1101
    invoke-interface {v5, v3, v6}, Lz0/q;->u(II)Lz0/F;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v3

    .line 1105
    invoke-direct {v4, v3}, LF0/f;-><init>(Lz0/F;)V

    .line 1106
    .line 1107
    .line 1108
    iput-object v4, v0, LF0/b;->p:LF0/f;

    .line 1109
    .line 1110
    :cond_2d
    iget-object v3, v0, LF0/b;->f:Lz0/q;

    .line 1111
    .line 1112
    invoke-interface {v3}, Lz0/q;->f()V

    .line 1113
    .line 1114
    .line 1115
    invoke-virtual {v2}, LX/s;->m()I

    .line 1116
    .line 1117
    .line 1118
    move-result v2

    .line 1119
    add-int/lit8 v2, v2, -0x5

    .line 1120
    .line 1121
    iput v2, v0, LF0/b;->j:I

    .line 1122
    .line 1123
    const/4 v2, 0x2

    .line 1124
    iput v2, v0, LF0/b;->g:I

    .line 1125
    .line 1126
    goto/16 :goto_0
.end method

.method public final e(Lz0/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF0/b;->f:Lz0/q;

    .line 2
    .line 3
    return-void
.end method

.method public final f(Lz0/p;)LX/s;
    .locals 5

    .line 1
    iget v0, p0, LF0/b;->l:I

    .line 2
    .line 3
    iget-object v1, p0, LF0/b;->d:LX/s;

    .line 4
    .line 5
    iget-object v2, v1, LX/s;->a:[B

    .line 6
    .line 7
    array-length v3, v2

    .line 8
    const/4 v4, 0x0

    .line 9
    if-le v0, v3, :cond_0

    .line 10
    .line 11
    array-length v2, v2

    .line 12
    mul-int/lit8 v2, v2, 0x2

    .line 13
    .line 14
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    new-array v0, v0, [B

    .line 19
    .line 20
    invoke-virtual {v1, v0, v4}, LX/s;->K([BI)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v1, v4}, LX/s;->M(I)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget v0, p0, LF0/b;->l:I

    .line 28
    .line 29
    invoke-virtual {v1, v0}, LX/s;->L(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, v1, LX/s;->a:[B

    .line 33
    .line 34
    iget v2, p0, LF0/b;->l:I

    .line 35
    .line 36
    invoke-interface {p1, v0, v4, v2}, Lz0/p;->readFully([BII)V

    .line 37
    .line 38
    .line 39
    return-object v1
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method
