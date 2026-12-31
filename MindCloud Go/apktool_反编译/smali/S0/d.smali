.class public final LS0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/o;


# instance fields
.field public final a:J

.field public final b:LX/s;

.field public final c:La3/e;

.field public final d:Lz0/u;

.field public final e:Lf1/a;

.field public final f:Lz0/n;

.field public g:Lz0/q;

.field public h:Lz0/F;

.field public i:Lz0/F;

.field public j:I

.field public k:LU/F;

.field public l:LU/F;

.field public m:J

.field public n:J

.field public o:J

.field public p:J

.field public q:I

.field public r:LS0/h;

.field public s:Z

.field public t:Z

.field public u:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 1
    invoke-direct {p0, v0, v1}, LS0/d;-><init>(J)V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, LS0/d;->a:J

    .line 4
    new-instance p1, LX/s;

    const/16 p2, 0xa

    invoke-direct {p1, p2}, LX/s;-><init>(I)V

    iput-object p1, p0, LS0/d;->b:LX/s;

    .line 5
    new-instance p1, La3/e;

    .line 6
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LS0/d;->c:La3/e;

    .line 8
    new-instance p1, Lz0/u;

    invoke-direct {p1}, Lz0/u;-><init>()V

    iput-object p1, p0, LS0/d;->d:Lz0/u;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide p1, p0, LS0/d;->m:J

    .line 10
    new-instance p1, Lf1/a;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Lf1/a;-><init>(I)V

    iput-object p1, p0, LS0/d;->e:Lf1/a;

    .line 11
    new-instance p1, Lz0/n;

    invoke-direct {p1}, Lz0/n;-><init>()V

    iput-object p1, p0, LS0/d;->f:Lz0/n;

    .line 12
    iput-object p1, p0, LS0/d;->i:Lz0/F;

    const-wide/16 p1, -0x1

    .line 13
    iput-wide p1, p0, LS0/d;->p:J

    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 2

    .line 1
    const/4 p1, 0x0

    .line 2
    iput p1, p0, LS0/d;->j:I

    .line 3
    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide v0, p0, LS0/d;->m:J

    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    iput-wide v0, p0, LS0/d;->n:J

    .line 14
    .line 15
    iput p1, p0, LS0/d;->q:I

    .line 16
    .line 17
    const-wide/16 p1, -0x1

    .line 18
    .line 19
    iput-wide p1, p0, LS0/d;->p:J

    .line 20
    .line 21
    iput-wide p3, p0, LS0/d;->u:J

    .line 22
    .line 23
    iget-object p1, p0, LS0/d;->r:LS0/h;

    .line 24
    .line 25
    instance-of p2, p1, LS0/b;

    .line 26
    .line 27
    if-nez p2, :cond_0

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    check-cast p1, LS0/b;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    throw p1
.end method

.method public final c(Lz0/p;)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, LS0/d;->h(Lz0/p;Z)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public final d(Lz0/p;LU/s;)I
    .locals 57

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LS0/d;->h:Lz0/F;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget-object v2, LX/G;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget v2, v0, LS0/d;->j:I

    .line 13
    .line 14
    const/4 v14, 0x0

    .line 15
    iget-object v7, v0, LS0/d;->c:La3/e;

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    :try_start_0
    invoke-virtual {v0, v1, v14}, LS0/d;->h(Lz0/p;Z)Z
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-object v3, v7

    .line 24
    const/16 p2, 0x0

    .line 25
    .line 26
    const/4 v6, -0x1

    .line 27
    const/4 v14, -0x1

    .line 28
    const-wide/32 v16, 0xf4240

    .line 29
    .line 30
    .line 31
    goto/16 :goto_2e

    .line 32
    .line 33
    :cond_0
    :goto_0
    iget-object v2, v0, LS0/d;->r:LS0/h;

    .line 34
    .line 35
    iget-object v8, v0, LS0/d;->b:LX/s;

    .line 36
    .line 37
    const/4 v9, 0x1

    .line 38
    if-nez v2, :cond_37

    .line 39
    .line 40
    new-instance v2, LX/s;

    .line 41
    .line 42
    iget v15, v7, La3/e;->c:I

    .line 43
    .line 44
    invoke-direct {v2, v15}, LX/s;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iget-object v15, v2, LX/s;->a:[B

    .line 48
    .line 49
    const/16 p2, 0x0

    .line 50
    .line 51
    iget v3, v7, La3/e;->c:I

    .line 52
    .line 53
    invoke-interface {v1, v15, v14, v3}, Lz0/p;->D([BII)V

    .line 54
    .line 55
    .line 56
    iget v3, v7, La3/e;->a:I

    .line 57
    .line 58
    and-int/2addr v3, v9

    .line 59
    const/16 v15, 0x15

    .line 60
    .line 61
    const-wide/32 v16, 0xf4240

    .line 62
    .line 63
    .line 64
    const/16 v4, 0x24

    .line 65
    .line 66
    if-eqz v3, :cond_1

    .line 67
    .line 68
    iget v3, v7, La3/e;->e:I

    .line 69
    .line 70
    if-eq v3, v9, :cond_3

    .line 71
    .line 72
    move v15, v4

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    iget v3, v7, La3/e;->e:I

    .line 75
    .line 76
    if-eq v3, v9, :cond_2

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    const/16 v15, 0xd

    .line 80
    .line 81
    :cond_3
    :goto_1
    iget v3, v2, LX/s;->c:I

    .line 82
    .line 83
    add-int/lit8 v5, v15, 0x4

    .line 84
    .line 85
    const-wide/16 v18, 0x0

    .line 86
    .line 87
    const v12, 0x496e666f

    .line 88
    .line 89
    .line 90
    const v13, 0x56425249

    .line 91
    .line 92
    .line 93
    const-wide v20, -0x7fffffffffffffffL    # -4.9E-324

    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    const v10, 0x58696e67

    .line 99
    .line 100
    .line 101
    if-lt v3, v5, :cond_4

    .line 102
    .line 103
    invoke-virtual {v2, v15}, LX/s;->M(I)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, LX/s;->m()I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-eq v3, v10, :cond_6

    .line 111
    .line 112
    if-ne v3, v12, :cond_4

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_4
    iget v3, v2, LX/s;->c:I

    .line 116
    .line 117
    const/16 v5, 0x28

    .line 118
    .line 119
    if-lt v3, v5, :cond_5

    .line 120
    .line 121
    invoke-virtual {v2, v4}, LX/s;->M(I)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, LX/s;->m()I

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-ne v3, v13, :cond_5

    .line 129
    .line 130
    move v3, v13

    .line 131
    goto :goto_2

    .line 132
    :cond_5
    move v3, v14

    .line 133
    :cond_6
    :goto_2
    iget-object v11, v0, LS0/d;->d:Lz0/u;

    .line 134
    .line 135
    const-wide/16 v22, 0x1

    .line 136
    .line 137
    const-wide/16 v24, -0x1

    .line 138
    .line 139
    if-eq v3, v12, :cond_7

    .line 140
    .line 141
    if-eq v3, v13, :cond_8

    .line 142
    .line 143
    if-eq v3, v10, :cond_7

    .line 144
    .line 145
    invoke-interface {v1}, Lz0/p;->p()V

    .line 146
    .line 147
    .line 148
    move-object/from16 v29, p2

    .line 149
    .line 150
    move-object v15, v7

    .line 151
    const/16 v28, 0x0

    .line 152
    .line 153
    goto/16 :goto_1a

    .line 154
    .line 155
    :cond_7
    move-object v15, v7

    .line 156
    const/16 v28, 0x0

    .line 157
    .line 158
    goto/16 :goto_8

    .line 159
    .line 160
    :cond_8
    invoke-interface {v1}, Lz0/p;->getLength()J

    .line 161
    .line 162
    .line 163
    move-result-wide v12

    .line 164
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 165
    .line 166
    .line 167
    move-result-wide v26

    .line 168
    const/4 v3, 0x6

    .line 169
    invoke-virtual {v2, v3}, LX/s;->N(I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v2}, LX/s;->m()I

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    iget v10, v7, La3/e;->c:I

    .line 177
    .line 178
    const/16 v28, 0x0

    .line 179
    .line 180
    int-to-long v5, v10

    .line 181
    add-long v34, v26, v5

    .line 182
    .line 183
    int-to-long v5, v3

    .line 184
    add-long v5, v34, v5

    .line 185
    .line 186
    invoke-virtual {v2}, LX/s;->m()I

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    if-gtz v3, :cond_9

    .line 191
    .line 192
    move-object/from16 v29, p2

    .line 193
    .line 194
    move-object v15, v7

    .line 195
    goto/16 :goto_7

    .line 196
    .line 197
    :cond_9
    iget v10, v7, La3/e;->d:I

    .line 198
    .line 199
    move-wide/from16 v29, v5

    .line 200
    .line 201
    int-to-long v4, v3

    .line 202
    iget v3, v7, La3/e;->g:I

    .line 203
    .line 204
    int-to-long v14, v3

    .line 205
    mul-long/2addr v4, v14

    .line 206
    sub-long v4, v4, v22

    .line 207
    .line 208
    invoke-static {v4, v5, v10}, LX/G;->S(JI)J

    .line 209
    .line 210
    .line 211
    move-result-wide v32

    .line 212
    invoke-virtual {v2}, LX/s;->G()I

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    invoke-virtual {v2}, LX/s;->G()I

    .line 217
    .line 218
    .line 219
    move-result v4

    .line 220
    invoke-virtual {v2}, LX/s;->G()I

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    const/4 v10, 0x2

    .line 225
    invoke-virtual {v2, v10}, LX/s;->N(I)V

    .line 226
    .line 227
    .line 228
    iget v10, v7, La3/e;->c:I

    .line 229
    .line 230
    int-to-long v14, v10

    .line 231
    add-long v26, v26, v14

    .line 232
    .line 233
    new-array v10, v3, [J

    .line 234
    .line 235
    new-array v14, v3, [J

    .line 236
    .line 237
    move-object v15, v7

    .line 238
    move-wide/from16 v6, v26

    .line 239
    .line 240
    const/4 v9, 0x0

    .line 241
    :goto_3
    if-ge v9, v3, :cond_e

    .line 242
    .line 243
    move-object/from16 v22, v14

    .line 244
    .line 245
    move-object/from16 v23, v15

    .line 246
    .line 247
    int-to-long v14, v9

    .line 248
    mul-long v14, v14, v32

    .line 249
    .line 250
    move/from16 v36, v9

    .line 251
    .line 252
    move-object/from16 v27, v10

    .line 253
    .line 254
    int-to-long v9, v3

    .line 255
    div-long/2addr v14, v9

    .line 256
    aput-wide v14, v27, v36

    .line 257
    .line 258
    aput-wide v6, v22, v36

    .line 259
    .line 260
    const/4 v9, 0x1

    .line 261
    if-eq v5, v9, :cond_d

    .line 262
    .line 263
    const/4 v10, 0x2

    .line 264
    if-eq v5, v10, :cond_c

    .line 265
    .line 266
    const/4 v9, 0x3

    .line 267
    if-eq v5, v9, :cond_b

    .line 268
    .line 269
    const/4 v9, 0x4

    .line 270
    if-eq v5, v9, :cond_a

    .line 271
    .line 272
    move-object/from16 v29, p2

    .line 273
    .line 274
    move-object/from16 v15, v23

    .line 275
    .line 276
    goto/16 :goto_7

    .line 277
    .line 278
    :cond_a
    invoke-virtual {v2}, LX/s;->D()I

    .line 279
    .line 280
    .line 281
    move-result v9

    .line 282
    goto :goto_4

    .line 283
    :cond_b
    invoke-virtual {v2}, LX/s;->C()I

    .line 284
    .line 285
    .line 286
    move-result v9

    .line 287
    goto :goto_4

    .line 288
    :cond_c
    invoke-virtual {v2}, LX/s;->G()I

    .line 289
    .line 290
    .line 291
    move-result v9

    .line 292
    goto :goto_4

    .line 293
    :cond_d
    invoke-virtual {v2}, LX/s;->z()I

    .line 294
    .line 295
    .line 296
    move-result v9

    .line 297
    :goto_4
    int-to-long v9, v9

    .line 298
    int-to-long v14, v4

    .line 299
    mul-long/2addr v9, v14

    .line 300
    add-long/2addr v6, v9

    .line 301
    add-int/lit8 v9, v36, 0x1

    .line 302
    .line 303
    move-object/from16 v14, v22

    .line 304
    .line 305
    move-object/from16 v15, v23

    .line 306
    .line 307
    move-object/from16 v10, v27

    .line 308
    .line 309
    goto :goto_3

    .line 310
    :cond_e
    move-object/from16 v27, v10

    .line 311
    .line 312
    move-object/from16 v22, v14

    .line 313
    .line 314
    move-object/from16 v23, v15

    .line 315
    .line 316
    cmp-long v2, v12, v24

    .line 317
    .line 318
    const-string v3, ", "

    .line 319
    .line 320
    const-string v4, "VbriSeeker"

    .line 321
    .line 322
    if-eqz v2, :cond_f

    .line 323
    .line 324
    cmp-long v2, v12, v29

    .line 325
    .line 326
    if-eqz v2, :cond_f

    .line 327
    .line 328
    new-instance v2, Ljava/lang/StringBuilder;

    .line 329
    .line 330
    const-string v5, "VBRI data size mismatch: "

    .line 331
    .line 332
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v2, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    move-wide/from16 v9, v29

    .line 342
    .line 343
    invoke-virtual {v2, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    invoke-static {v4, v2}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    goto :goto_5

    .line 354
    :cond_f
    move-wide/from16 v9, v29

    .line 355
    .line 356
    :goto_5
    cmp-long v2, v9, v6

    .line 357
    .line 358
    if-eqz v2, :cond_10

    .line 359
    .line 360
    new-instance v2, Ljava/lang/StringBuilder;

    .line 361
    .line 362
    const-string v5, "VBRI bytes and ToC mismatch (using max): "

    .line 363
    .line 364
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v2, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v2, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    const-string v3, "\nSeeking will be inaccurate."

    .line 377
    .line 378
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v2

    .line 385
    invoke-static {v4, v2}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    invoke-static {v9, v10, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 389
    .line 390
    .line 391
    move-result-wide v5

    .line 392
    move-wide/from16 v36, v5

    .line 393
    .line 394
    goto :goto_6

    .line 395
    :cond_10
    move-wide/from16 v36, v9

    .line 396
    .line 397
    :goto_6
    new-instance v29, LS0/i;

    .line 398
    .line 399
    move-object/from16 v15, v23

    .line 400
    .line 401
    iget v2, v15, La3/e;->f:I

    .line 402
    .line 403
    move/from16 v38, v2

    .line 404
    .line 405
    move-object/from16 v31, v22

    .line 406
    .line 407
    move-object/from16 v30, v27

    .line 408
    .line 409
    invoke-direct/range {v29 .. v38}, LS0/i;-><init>([J[JJJJI)V

    .line 410
    .line 411
    .line 412
    :goto_7
    iget v2, v15, La3/e;->c:I

    .line 413
    .line 414
    invoke-interface {v1, v2}, Lz0/p;->q(I)V

    .line 415
    .line 416
    .line 417
    goto/16 :goto_1a

    .line 418
    .line 419
    :goto_8
    invoke-virtual {v2}, LX/s;->m()I

    .line 420
    .line 421
    .line 422
    move-result v4

    .line 423
    and-int/lit8 v5, v4, 0x1

    .line 424
    .line 425
    if-eqz v5, :cond_11

    .line 426
    .line 427
    invoke-virtual {v2}, LX/s;->D()I

    .line 428
    .line 429
    .line 430
    move-result v5

    .line 431
    goto :goto_9

    .line 432
    :cond_11
    const/4 v5, -0x1

    .line 433
    :goto_9
    and-int/lit8 v6, v4, 0x2

    .line 434
    .line 435
    if-eqz v6, :cond_12

    .line 436
    .line 437
    invoke-virtual {v2}, LX/s;->B()J

    .line 438
    .line 439
    .line 440
    move-result-wide v6

    .line 441
    move-wide/from16 v46, v6

    .line 442
    .line 443
    goto :goto_a

    .line 444
    :cond_12
    move-wide/from16 v46, v24

    .line 445
    .line 446
    :goto_a
    and-int/lit8 v6, v4, 0x4

    .line 447
    .line 448
    const/4 v9, 0x4

    .line 449
    if-ne v6, v9, :cond_14

    .line 450
    .line 451
    const/16 v6, 0x64

    .line 452
    .line 453
    new-array v7, v6, [J

    .line 454
    .line 455
    const/4 v9, 0x0

    .line 456
    :goto_b
    if-ge v9, v6, :cond_13

    .line 457
    .line 458
    invoke-virtual {v2}, LX/s;->z()I

    .line 459
    .line 460
    .line 461
    move-result v12

    .line 462
    int-to-long v12, v12

    .line 463
    aput-wide v12, v7, v9

    .line 464
    .line 465
    add-int/lit8 v9, v9, 0x1

    .line 466
    .line 467
    goto :goto_b

    .line 468
    :cond_13
    move-object/from16 v48, v7

    .line 469
    .line 470
    goto :goto_c

    .line 471
    :cond_14
    move-object/from16 v48, p2

    .line 472
    .line 473
    :goto_c
    and-int/lit8 v4, v4, 0x8

    .line 474
    .line 475
    if-eqz v4, :cond_15

    .line 476
    .line 477
    const/4 v9, 0x4

    .line 478
    invoke-virtual {v2, v9}, LX/s;->N(I)V

    .line 479
    .line 480
    .line 481
    :cond_15
    invoke-virtual {v2}, LX/s;->a()I

    .line 482
    .line 483
    .line 484
    move-result v4

    .line 485
    const/16 v6, 0x18

    .line 486
    .line 487
    if-lt v4, v6, :cond_17

    .line 488
    .line 489
    const/16 v4, 0xb

    .line 490
    .line 491
    invoke-virtual {v2, v4}, LX/s;->N(I)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v2}, LX/s;->m()I

    .line 495
    .line 496
    .line 497
    move-result v4

    .line 498
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 499
    .line 500
    .line 501
    move-result v4

    .line 502
    invoke-virtual {v2}, LX/s;->G()I

    .line 503
    .line 504
    .line 505
    move-result v6

    .line 506
    invoke-virtual {v2}, LX/s;->G()I

    .line 507
    .line 508
    .line 509
    move-result v7

    .line 510
    invoke-static {v6}, LS0/e;->a(I)LS0/e;

    .line 511
    .line 512
    .line 513
    move-result-object v6

    .line 514
    invoke-static {v7}, LS0/e;->a(I)LS0/e;

    .line 515
    .line 516
    .line 517
    move-result-object v7

    .line 518
    const/4 v9, 0x0

    .line 519
    cmpg-float v9, v4, v9

    .line 520
    .line 521
    if-gtz v9, :cond_16

    .line 522
    .line 523
    if-nez v6, :cond_16

    .line 524
    .line 525
    if-nez v7, :cond_16

    .line 526
    .line 527
    move-object/from16 v9, p2

    .line 528
    .line 529
    :goto_d
    const/4 v4, 0x2

    .line 530
    goto :goto_e

    .line 531
    :cond_16
    new-instance v9, LS0/f;

    .line 532
    .line 533
    invoke-direct {v9, v4, v6, v7}, LS0/f;-><init>(FLS0/e;LS0/e;)V

    .line 534
    .line 535
    .line 536
    goto :goto_d

    .line 537
    :goto_e
    invoke-virtual {v2, v4}, LX/s;->N(I)V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v2}, LX/s;->C()I

    .line 541
    .line 542
    .line 543
    move-result v2

    .line 544
    const v4, 0xfff000

    .line 545
    .line 546
    .line 547
    and-int/2addr v4, v2

    .line 548
    shr-int/lit8 v4, v4, 0xc

    .line 549
    .line 550
    and-int/lit16 v2, v2, 0xfff

    .line 551
    .line 552
    goto :goto_f

    .line 553
    :cond_17
    move-object/from16 v9, p2

    .line 554
    .line 555
    const/4 v2, -0x1

    .line 556
    const/4 v4, -0x1

    .line 557
    :goto_f
    int-to-long v5, v5

    .line 558
    iget v7, v15, La3/e;->c:I

    .line 559
    .line 560
    iget v12, v15, La3/e;->d:I

    .line 561
    .line 562
    iget v13, v15, La3/e;->f:I

    .line 563
    .line 564
    iget v14, v15, La3/e;->g:I

    .line 565
    .line 566
    iget v10, v11, Lz0/u;->a:I

    .line 567
    .line 568
    move/from16 v42, v7

    .line 569
    .line 570
    const/4 v7, -0x1

    .line 571
    if-eq v10, v7, :cond_18

    .line 572
    .line 573
    iget v10, v11, Lz0/u;->b:I

    .line 574
    .line 575
    if-eq v10, v7, :cond_18

    .line 576
    .line 577
    goto :goto_10

    .line 578
    :cond_18
    if-eq v4, v7, :cond_19

    .line 579
    .line 580
    if-eq v2, v7, :cond_19

    .line 581
    .line 582
    iput v4, v11, Lz0/u;->a:I

    .line 583
    .line 584
    iput v2, v11, Lz0/u;->b:I

    .line 585
    .line 586
    :cond_19
    :goto_10
    if-eqz v9, :cond_1a

    .line 587
    .line 588
    new-instance v2, LU/F;

    .line 589
    .line 590
    const/4 v4, 0x1

    .line 591
    new-array v7, v4, [LU/E;

    .line 592
    .line 593
    aput-object v9, v7, v28

    .line 594
    .line 595
    invoke-direct {v2, v7}, LU/F;-><init>([LU/E;)V

    .line 596
    .line 597
    .line 598
    goto :goto_11

    .line 599
    :cond_1a
    const/4 v4, 0x1

    .line 600
    move-object/from16 v2, p2

    .line 601
    .line 602
    :goto_11
    iput-object v2, v0, LS0/d;->l:LU/F;

    .line 603
    .line 604
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 605
    .line 606
    .line 607
    move-result-wide v40

    .line 608
    invoke-interface {v1}, Lz0/p;->getLength()J

    .line 609
    .line 610
    .line 611
    move-result-wide v9

    .line 612
    cmp-long v2, v9, v24

    .line 613
    .line 614
    if-eqz v2, :cond_1b

    .line 615
    .line 616
    cmp-long v2, v46, v24

    .line 617
    .line 618
    if-eqz v2, :cond_1b

    .line 619
    .line 620
    invoke-interface {v1}, Lz0/p;->getLength()J

    .line 621
    .line 622
    .line 623
    move-result-wide v9

    .line 624
    move-wide/from16 v29, v5

    .line 625
    .line 626
    add-long v4, v40, v46

    .line 627
    .line 628
    cmp-long v2, v9, v4

    .line 629
    .line 630
    if-eqz v2, :cond_1c

    .line 631
    .line 632
    new-instance v2, Ljava/lang/StringBuilder;

    .line 633
    .line 634
    const-string v6, "Data size mismatch between stream ("

    .line 635
    .line 636
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 637
    .line 638
    .line 639
    invoke-interface {v1}, Lz0/p;->getLength()J

    .line 640
    .line 641
    .line 642
    move-result-wide v6

    .line 643
    invoke-virtual {v2, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 644
    .line 645
    .line 646
    const-string v6, ") and Xing frame ("

    .line 647
    .line 648
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 649
    .line 650
    .line 651
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 652
    .line 653
    .line 654
    const-string v4, "), using Xing value."

    .line 655
    .line 656
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 657
    .line 658
    .line 659
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 660
    .line 661
    .line 662
    move-result-object v2

    .line 663
    const-string v4, "Mp3Extractor"

    .line 664
    .line 665
    invoke-static {v4, v2}, LX/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 666
    .line 667
    .line 668
    goto :goto_12

    .line 669
    :cond_1b
    move-wide/from16 v29, v5

    .line 670
    .line 671
    :cond_1c
    :goto_12
    iget v2, v15, La3/e;->c:I

    .line 672
    .line 673
    invoke-interface {v1, v2}, Lz0/p;->q(I)V

    .line 674
    .line 675
    .line 676
    const v2, 0x58696e67

    .line 677
    .line 678
    .line 679
    if-ne v3, v2, :cond_21

    .line 680
    .line 681
    cmp-long v2, v29, v24

    .line 682
    .line 683
    if-eqz v2, :cond_1e

    .line 684
    .line 685
    cmp-long v2, v29, v18

    .line 686
    .line 687
    if-nez v2, :cond_1d

    .line 688
    .line 689
    goto :goto_13

    .line 690
    :cond_1d
    int-to-long v2, v14

    .line 691
    mul-long v5, v29, v2

    .line 692
    .line 693
    sub-long v5, v5, v22

    .line 694
    .line 695
    invoke-static {v5, v6, v12}, LX/G;->S(JI)J

    .line 696
    .line 697
    .line 698
    move-result-wide v2

    .line 699
    move-wide/from16 v43, v2

    .line 700
    .line 701
    goto :goto_14

    .line 702
    :cond_1e
    :goto_13
    move-wide/from16 v43, v20

    .line 703
    .line 704
    :goto_14
    cmp-long v2, v43, v20

    .line 705
    .line 706
    if-nez v2, :cond_20

    .line 707
    .line 708
    :cond_1f
    :goto_15
    move-object/from16 v29, p2

    .line 709
    .line 710
    goto/16 :goto_1a

    .line 711
    .line 712
    :cond_20
    new-instance v39, LS0/j;

    .line 713
    .line 714
    move/from16 v45, v13

    .line 715
    .line 716
    invoke-direct/range {v39 .. v48}, LS0/j;-><init>(JIJIJ[J)V

    .line 717
    .line 718
    .line 719
    move-object/from16 v29, v39

    .line 720
    .line 721
    goto :goto_1a

    .line 722
    :cond_21
    move/from16 v2, v42

    .line 723
    .line 724
    invoke-interface {v1}, Lz0/p;->getLength()J

    .line 725
    .line 726
    .line 727
    move-result-wide v3

    .line 728
    cmp-long v5, v29, v24

    .line 729
    .line 730
    if-eqz v5, :cond_23

    .line 731
    .line 732
    cmp-long v5, v29, v18

    .line 733
    .line 734
    if-nez v5, :cond_22

    .line 735
    .line 736
    goto :goto_16

    .line 737
    :cond_22
    int-to-long v5, v14

    .line 738
    mul-long v5, v5, v29

    .line 739
    .line 740
    sub-long v5, v5, v22

    .line 741
    .line 742
    invoke-static {v5, v6, v12}, LX/G;->S(JI)J

    .line 743
    .line 744
    .line 745
    move-result-wide v5

    .line 746
    move-wide/from16 v35, v5

    .line 747
    .line 748
    goto :goto_17

    .line 749
    :cond_23
    :goto_16
    move-wide/from16 v35, v20

    .line 750
    .line 751
    :goto_17
    cmp-long v5, v35, v20

    .line 752
    .line 753
    if-nez v5, :cond_24

    .line 754
    .line 755
    goto :goto_15

    .line 756
    :cond_24
    cmp-long v5, v46, v24

    .line 757
    .line 758
    if-eqz v5, :cond_25

    .line 759
    .line 760
    add-long v3, v40, v46

    .line 761
    .line 762
    int-to-long v5, v2

    .line 763
    sub-long v46, v46, v5

    .line 764
    .line 765
    :goto_18
    move-wide/from16 v49, v3

    .line 766
    .line 767
    move-wide/from16 v31, v46

    .line 768
    .line 769
    goto :goto_19

    .line 770
    :cond_25
    cmp-long v5, v3, v24

    .line 771
    .line 772
    if-eqz v5, :cond_1f

    .line 773
    .line 774
    sub-long v5, v3, v40

    .line 775
    .line 776
    int-to-long v9, v2

    .line 777
    sub-long v46, v5, v9

    .line 778
    .line 779
    goto :goto_18

    .line 780
    :goto_19
    sget-object v37, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    .line 781
    .line 782
    const-wide/32 v33, 0x7a1200

    .line 783
    .line 784
    .line 785
    invoke-static/range {v31 .. v37}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 786
    .line 787
    .line 788
    move-result-wide v3

    .line 789
    move-wide/from16 v5, v31

    .line 790
    .line 791
    move-object/from16 v7, v37

    .line 792
    .line 793
    invoke-static {v3, v4}, Lw1/g;->c(J)I

    .line 794
    .line 795
    .line 796
    move-result v53

    .line 797
    move-wide/from16 v3, v29

    .line 798
    .line 799
    invoke-static {v5, v6, v3, v4, v7}, Lv3/d;->d(JJLjava/math/RoundingMode;)J

    .line 800
    .line 801
    .line 802
    move-result-wide v3

    .line 803
    invoke-static {v3, v4}, Lw1/g;->c(J)I

    .line 804
    .line 805
    .line 806
    move-result v54

    .line 807
    new-instance v48, LS0/a;

    .line 808
    .line 809
    int-to-long v2, v2

    .line 810
    add-long v51, v40, v2

    .line 811
    .line 812
    const/16 v55, 0x0

    .line 813
    .line 814
    const/16 v56, 0x1

    .line 815
    .line 816
    invoke-direct/range {v48 .. v56}, LS0/a;-><init>(JJIIZZ)V

    .line 817
    .line 818
    .line 819
    move-object/from16 v29, v48

    .line 820
    .line 821
    :goto_1a
    iget-object v2, v0, LS0/d;->k:LU/F;

    .line 822
    .line 823
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 824
    .line 825
    .line 826
    move-result-wide v3

    .line 827
    if-nez v2, :cond_26

    .line 828
    .line 829
    :goto_1b
    move-object/from16 v2, p2

    .line 830
    .line 831
    goto/16 :goto_24

    .line 832
    .line 833
    :cond_26
    iget-object v5, v2, LU/F;->a:[LU/E;

    .line 834
    .line 835
    array-length v6, v5

    .line 836
    move/from16 v7, v28

    .line 837
    .line 838
    :goto_1c
    if-ge v7, v6, :cond_29

    .line 839
    .line 840
    aget-object v9, v5, v7

    .line 841
    .line 842
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 843
    .line 844
    .line 845
    move-result-object v10

    .line 846
    const-class v12, LN0/l;

    .line 847
    .line 848
    invoke-virtual {v12, v10}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 849
    .line 850
    .line 851
    move-result v10

    .line 852
    if-eqz v10, :cond_27

    .line 853
    .line 854
    invoke-virtual {v12, v9}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 855
    .line 856
    .line 857
    move-result-object v9

    .line 858
    check-cast v9, LU/E;

    .line 859
    .line 860
    sget-object v10, Lu2/k;->k:Lu2/g;

    .line 861
    .line 862
    invoke-interface {v10, v9}, Lu2/e;->apply(Ljava/lang/Object;)Z

    .line 863
    .line 864
    .line 865
    move-result v10

    .line 866
    if-eqz v10, :cond_27

    .line 867
    .line 868
    goto :goto_1d

    .line 869
    :cond_27
    move-object/from16 v9, p2

    .line 870
    .line 871
    :goto_1d
    if-eqz v9, :cond_28

    .line 872
    .line 873
    goto :goto_1e

    .line 874
    :cond_28
    add-int/lit8 v7, v7, 0x1

    .line 875
    .line 876
    goto :goto_1c

    .line 877
    :cond_29
    move-object/from16 v9, p2

    .line 878
    .line 879
    :goto_1e
    check-cast v9, LN0/l;

    .line 880
    .line 881
    if-nez v9, :cond_2a

    .line 882
    .line 883
    goto :goto_1b

    .line 884
    :cond_2a
    iget-object v5, v9, LN0/l;->e:[I

    .line 885
    .line 886
    iget-object v2, v2, LU/F;->a:[LU/E;

    .line 887
    .line 888
    array-length v6, v2

    .line 889
    const/4 v7, 0x0

    .line 890
    :goto_1f
    if-ge v7, v6, :cond_2d

    .line 891
    .line 892
    aget-object v10, v2, v7

    .line 893
    .line 894
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 895
    .line 896
    .line 897
    move-result-object v12

    .line 898
    const-class v13, LN0/n;

    .line 899
    .line 900
    invoke-virtual {v13, v12}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 901
    .line 902
    .line 903
    move-result v12

    .line 904
    if-eqz v12, :cond_2b

    .line 905
    .line 906
    invoke-virtual {v13, v10}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 907
    .line 908
    .line 909
    move-result-object v10

    .line 910
    check-cast v10, LU/E;

    .line 911
    .line 912
    move-object v12, v10

    .line 913
    check-cast v12, LN0/n;

    .line 914
    .line 915
    iget-object v12, v12, LN0/i;->a:Ljava/lang/String;

    .line 916
    .line 917
    const-string v13, "TLEN"

    .line 918
    .line 919
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 920
    .line 921
    .line 922
    move-result v12

    .line 923
    if-eqz v12, :cond_2b

    .line 924
    .line 925
    goto :goto_20

    .line 926
    :cond_2b
    move-object/from16 v10, p2

    .line 927
    .line 928
    :goto_20
    if-eqz v10, :cond_2c

    .line 929
    .line 930
    goto :goto_21

    .line 931
    :cond_2c
    add-int/lit8 v7, v7, 0x1

    .line 932
    .line 933
    goto :goto_1f

    .line 934
    :cond_2d
    move-object/from16 v10, p2

    .line 935
    .line 936
    :goto_21
    check-cast v10, LN0/n;

    .line 937
    .line 938
    if-nez v10, :cond_2e

    .line 939
    .line 940
    move-wide/from16 v6, v20

    .line 941
    .line 942
    const/4 v14, 0x0

    .line 943
    goto :goto_22

    .line 944
    :cond_2e
    iget-object v2, v10, LN0/n;->c:Lv2/I;

    .line 945
    .line 946
    const/4 v14, 0x0

    .line 947
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 948
    .line 949
    .line 950
    move-result-object v2

    .line 951
    check-cast v2, Ljava/lang/String;

    .line 952
    .line 953
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 954
    .line 955
    .line 956
    move-result-wide v6

    .line 957
    invoke-static {v6, v7}, LX/G;->M(J)J

    .line 958
    .line 959
    .line 960
    move-result-wide v6

    .line 961
    :goto_22
    array-length v2, v5

    .line 962
    add-int/lit8 v10, v2, 0x1

    .line 963
    .line 964
    new-array v12, v10, [J

    .line 965
    .line 966
    new-array v10, v10, [J

    .line 967
    .line 968
    aput-wide v3, v12, v14

    .line 969
    .line 970
    aput-wide v18, v10, v14

    .line 971
    .line 972
    move-wide/from16 v22, v18

    .line 973
    .line 974
    const/4 v13, 0x1

    .line 975
    :goto_23
    if-gt v13, v2, :cond_2f

    .line 976
    .line 977
    iget v14, v9, LN0/l;->c:I

    .line 978
    .line 979
    add-int/lit8 v24, v13, -0x1

    .line 980
    .line 981
    aget v25, v5, v24

    .line 982
    .line 983
    add-int v14, v14, v25

    .line 984
    .line 985
    move/from16 v25, v2

    .line 986
    .line 987
    move-wide/from16 v30, v3

    .line 988
    .line 989
    int-to-long v2, v14

    .line 990
    add-long v3, v30, v2

    .line 991
    .line 992
    iget v2, v9, LN0/l;->d:I

    .line 993
    .line 994
    iget-object v14, v9, LN0/l;->f:[I

    .line 995
    .line 996
    aget v14, v14, v24

    .line 997
    .line 998
    add-int/2addr v2, v14

    .line 999
    move-wide/from16 v30, v3

    .line 1000
    .line 1001
    int-to-long v2, v2

    .line 1002
    add-long v22, v22, v2

    .line 1003
    .line 1004
    aput-wide v30, v12, v13

    .line 1005
    .line 1006
    aput-wide v22, v10, v13

    .line 1007
    .line 1008
    add-int/lit8 v13, v13, 0x1

    .line 1009
    .line 1010
    move/from16 v2, v25

    .line 1011
    .line 1012
    move-wide/from16 v3, v30

    .line 1013
    .line 1014
    const/4 v14, 0x0

    .line 1015
    goto :goto_23

    .line 1016
    :cond_2f
    new-instance v2, LS0/c;

    .line 1017
    .line 1018
    invoke-direct {v2, v6, v7, v12, v10}, LS0/c;-><init>(J[J[J)V

    .line 1019
    .line 1020
    .line 1021
    :goto_24
    iget-boolean v3, v0, LS0/d;->s:Z

    .line 1022
    .line 1023
    if-eqz v3, :cond_30

    .line 1024
    .line 1025
    new-instance v2, LS0/g;

    .line 1026
    .line 1027
    move-wide/from16 v3, v20

    .line 1028
    .line 1029
    invoke-direct {v2, v3, v4}, LB0/b;-><init>(J)V

    .line 1030
    .line 1031
    .line 1032
    move-object v6, v2

    .line 1033
    move-object v2, v8

    .line 1034
    move-object v5, v11

    .line 1035
    move-object v3, v15

    .line 1036
    const/4 v4, 0x1

    .line 1037
    const/4 v14, 0x0

    .line 1038
    goto :goto_27

    .line 1039
    :cond_30
    move-wide/from16 v3, v20

    .line 1040
    .line 1041
    if-eqz v2, :cond_31

    .line 1042
    .line 1043
    move-object/from16 v29, v2

    .line 1044
    .line 1045
    goto :goto_25

    .line 1046
    :cond_31
    if-eqz v29, :cond_32

    .line 1047
    .line 1048
    goto :goto_25

    .line 1049
    :cond_32
    move-object/from16 v29, p2

    .line 1050
    .line 1051
    :goto_25
    if-nez v29, :cond_33

    .line 1052
    .line 1053
    iget-object v2, v8, LX/s;->a:[B

    .line 1054
    .line 1055
    move/from16 v5, v28

    .line 1056
    .line 1057
    const/4 v9, 0x4

    .line 1058
    invoke-interface {v1, v2, v5, v9}, Lz0/p;->D([BII)V

    .line 1059
    .line 1060
    .line 1061
    invoke-virtual {v8, v5}, LX/s;->M(I)V

    .line 1062
    .line 1063
    .line 1064
    invoke-virtual {v8}, LX/s;->m()I

    .line 1065
    .line 1066
    .line 1067
    move-result v2

    .line 1068
    invoke-virtual {v15, v2}, La3/e;->a(I)Z

    .line 1069
    .line 1070
    .line 1071
    new-instance v7, LS0/a;

    .line 1072
    .line 1073
    move-object v2, v8

    .line 1074
    invoke-interface {v1}, Lz0/p;->getLength()J

    .line 1075
    .line 1076
    .line 1077
    move-result-wide v8

    .line 1078
    move-object v5, v11

    .line 1079
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 1080
    .line 1081
    .line 1082
    move-result-wide v10

    .line 1083
    iget v12, v15, La3/e;->f:I

    .line 1084
    .line 1085
    iget v13, v15, La3/e;->c:I

    .line 1086
    .line 1087
    move-object/from16 v23, v15

    .line 1088
    .line 1089
    const/4 v15, 0x1

    .line 1090
    move-wide/from16 v20, v3

    .line 1091
    .line 1092
    move-object/from16 v3, v23

    .line 1093
    .line 1094
    const/4 v4, 0x1

    .line 1095
    const/4 v14, 0x0

    .line 1096
    invoke-direct/range {v7 .. v15}, LS0/a;-><init>(JJIIZZ)V

    .line 1097
    .line 1098
    .line 1099
    move-object/from16 v29, v7

    .line 1100
    .line 1101
    goto :goto_26

    .line 1102
    :cond_33
    move-wide/from16 v20, v3

    .line 1103
    .line 1104
    move-object v2, v8

    .line 1105
    move-object v5, v11

    .line 1106
    move-object v3, v15

    .line 1107
    const/4 v4, 0x1

    .line 1108
    const/4 v14, 0x0

    .line 1109
    :goto_26
    invoke-interface/range {v29 .. v29}, Lz0/y;->d()Z

    .line 1110
    .line 1111
    .line 1112
    invoke-interface/range {v29 .. v29}, Lz0/y;->d()Z

    .line 1113
    .line 1114
    .line 1115
    iget-object v6, v0, LS0/d;->h:Lz0/F;

    .line 1116
    .line 1117
    invoke-interface/range {v29 .. v29}, Lz0/y;->g()J

    .line 1118
    .line 1119
    .line 1120
    move-result-wide v7

    .line 1121
    invoke-interface {v6, v7, v8}, Lz0/F;->f(J)V

    .line 1122
    .line 1123
    .line 1124
    move-object/from16 v6, v29

    .line 1125
    .line 1126
    :goto_27
    iput-object v6, v0, LS0/d;->r:LS0/h;

    .line 1127
    .line 1128
    iget-object v7, v0, LS0/d;->g:Lz0/q;

    .line 1129
    .line 1130
    invoke-interface {v7, v6}, Lz0/q;->o(Lz0/y;)V

    .line 1131
    .line 1132
    .line 1133
    iget-object v6, v0, LS0/d;->k:LU/F;

    .line 1134
    .line 1135
    if-eqz v6, :cond_34

    .line 1136
    .line 1137
    iget-object v7, v0, LS0/d;->l:LU/F;

    .line 1138
    .line 1139
    if-eqz v7, :cond_35

    .line 1140
    .line 1141
    invoke-virtual {v6, v7}, LU/F;->b(LU/F;)LU/F;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v6

    .line 1145
    goto :goto_28

    .line 1146
    :cond_34
    iget-object v6, v0, LS0/d;->l:LU/F;

    .line 1147
    .line 1148
    :cond_35
    :goto_28
    new-instance v7, LU/o;

    .line 1149
    .line 1150
    invoke-direct {v7}, LU/o;-><init>()V

    .line 1151
    .line 1152
    .line 1153
    const-string v8, "audio/mpeg"

    .line 1154
    .line 1155
    invoke-static {v8}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v8

    .line 1159
    iput-object v8, v7, LU/o;->l:Ljava/lang/String;

    .line 1160
    .line 1161
    iget-object v8, v3, La3/e;->b:Ljava/io/Serializable;

    .line 1162
    .line 1163
    check-cast v8, Ljava/lang/String;

    .line 1164
    .line 1165
    invoke-static {v8}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1166
    .line 1167
    .line 1168
    move-result-object v8

    .line 1169
    iput-object v8, v7, LU/o;->m:Ljava/lang/String;

    .line 1170
    .line 1171
    const/16 v8, 0x1000

    .line 1172
    .line 1173
    iput v8, v7, LU/o;->n:I

    .line 1174
    .line 1175
    iget v8, v3, La3/e;->e:I

    .line 1176
    .line 1177
    iput v8, v7, LU/o;->E:I

    .line 1178
    .line 1179
    iget v8, v3, La3/e;->d:I

    .line 1180
    .line 1181
    iput v8, v7, LU/o;->F:I

    .line 1182
    .line 1183
    iget v8, v5, Lz0/u;->a:I

    .line 1184
    .line 1185
    iput v8, v7, LU/o;->H:I

    .line 1186
    .line 1187
    iget v5, v5, Lz0/u;->b:I

    .line 1188
    .line 1189
    iput v5, v7, LU/o;->I:I

    .line 1190
    .line 1191
    iput-object v6, v7, LU/o;->k:LU/F;

    .line 1192
    .line 1193
    iget-object v5, v0, LS0/d;->r:LS0/h;

    .line 1194
    .line 1195
    invoke-interface {v5}, LS0/h;->f()I

    .line 1196
    .line 1197
    .line 1198
    move-result v5

    .line 1199
    const v6, -0x7fffffff

    .line 1200
    .line 1201
    .line 1202
    if-eq v5, v6, :cond_36

    .line 1203
    .line 1204
    iget-object v5, v0, LS0/d;->r:LS0/h;

    .line 1205
    .line 1206
    invoke-interface {v5}, LS0/h;->f()I

    .line 1207
    .line 1208
    .line 1209
    move-result v5

    .line 1210
    iput v5, v7, LU/o;->h:I

    .line 1211
    .line 1212
    :cond_36
    iget-object v5, v0, LS0/d;->i:Lz0/F;

    .line 1213
    .line 1214
    new-instance v6, LU/p;

    .line 1215
    .line 1216
    invoke-direct {v6, v7}, LU/p;-><init>(LU/o;)V

    .line 1217
    .line 1218
    .line 1219
    invoke-interface {v5, v6}, Lz0/F;->a(LU/p;)V

    .line 1220
    .line 1221
    .line 1222
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 1223
    .line 1224
    .line 1225
    move-result-wide v5

    .line 1226
    iput-wide v5, v0, LS0/d;->o:J

    .line 1227
    .line 1228
    const-wide/16 v7, 0x0

    .line 1229
    .line 1230
    goto :goto_29

    .line 1231
    :cond_37
    move-object v3, v7

    .line 1232
    move-object v2, v8

    .line 1233
    move v4, v9

    .line 1234
    const/16 p2, 0x0

    .line 1235
    .line 1236
    const-wide/32 v16, 0xf4240

    .line 1237
    .line 1238
    .line 1239
    const-wide v20, -0x7fffffffffffffffL    # -4.9E-324

    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    iget-wide v5, v0, LS0/d;->o:J

    .line 1245
    .line 1246
    const-wide/16 v7, 0x0

    .line 1247
    .line 1248
    cmp-long v5, v5, v7

    .line 1249
    .line 1250
    if-eqz v5, :cond_38

    .line 1251
    .line 1252
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 1253
    .line 1254
    .line 1255
    move-result-wide v5

    .line 1256
    iget-wide v9, v0, LS0/d;->o:J

    .line 1257
    .line 1258
    cmp-long v11, v5, v9

    .line 1259
    .line 1260
    if-gez v11, :cond_38

    .line 1261
    .line 1262
    sub-long/2addr v9, v5

    .line 1263
    long-to-int v5, v9

    .line 1264
    invoke-interface {v1, v5}, Lz0/p;->q(I)V

    .line 1265
    .line 1266
    .line 1267
    :cond_38
    :goto_29
    iget v5, v0, LS0/d;->q:I

    .line 1268
    .line 1269
    if-nez v5, :cond_3e

    .line 1270
    .line 1271
    invoke-interface {v1}, Lz0/p;->p()V

    .line 1272
    .line 1273
    .line 1274
    invoke-virtual/range {p0 .. p1}, LS0/d;->g(Lz0/p;)Z

    .line 1275
    .line 1276
    .line 1277
    move-result v5

    .line 1278
    if-eqz v5, :cond_39

    .line 1279
    .line 1280
    goto/16 :goto_2d

    .line 1281
    .line 1282
    :cond_39
    invoke-virtual {v2, v14}, LX/s;->M(I)V

    .line 1283
    .line 1284
    .line 1285
    invoke-virtual {v2}, LX/s;->m()I

    .line 1286
    .line 1287
    .line 1288
    move-result v2

    .line 1289
    iget v5, v0, LS0/d;->j:I

    .line 1290
    .line 1291
    int-to-long v5, v5

    .line 1292
    const v9, -0x1f400

    .line 1293
    .line 1294
    .line 1295
    and-int/2addr v9, v2

    .line 1296
    int-to-long v9, v9

    .line 1297
    const-wide/32 v11, -0x1f400

    .line 1298
    .line 1299
    .line 1300
    and-long/2addr v5, v11

    .line 1301
    cmp-long v5, v9, v5

    .line 1302
    .line 1303
    if-nez v5, :cond_3d

    .line 1304
    .line 1305
    invoke-static {v2}, Lz0/b;->k(I)I

    .line 1306
    .line 1307
    .line 1308
    move-result v5

    .line 1309
    const/4 v6, -0x1

    .line 1310
    if-ne v5, v6, :cond_3a

    .line 1311
    .line 1312
    goto :goto_2a

    .line 1313
    :cond_3a
    invoke-virtual {v3, v2}, La3/e;->a(I)Z

    .line 1314
    .line 1315
    .line 1316
    iget-wide v5, v0, LS0/d;->m:J

    .line 1317
    .line 1318
    cmp-long v2, v5, v20

    .line 1319
    .line 1320
    if-nez v2, :cond_3b

    .line 1321
    .line 1322
    iget-object v2, v0, LS0/d;->r:LS0/h;

    .line 1323
    .line 1324
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 1325
    .line 1326
    .line 1327
    move-result-wide v5

    .line 1328
    invoke-interface {v2, v5, v6}, LS0/h;->a(J)J

    .line 1329
    .line 1330
    .line 1331
    move-result-wide v5

    .line 1332
    iput-wide v5, v0, LS0/d;->m:J

    .line 1333
    .line 1334
    iget-wide v5, v0, LS0/d;->a:J

    .line 1335
    .line 1336
    cmp-long v2, v5, v20

    .line 1337
    .line 1338
    if-eqz v2, :cond_3b

    .line 1339
    .line 1340
    iget-object v2, v0, LS0/d;->r:LS0/h;

    .line 1341
    .line 1342
    invoke-interface {v2, v7, v8}, LS0/h;->a(J)J

    .line 1343
    .line 1344
    .line 1345
    move-result-wide v7

    .line 1346
    iget-wide v9, v0, LS0/d;->m:J

    .line 1347
    .line 1348
    sub-long/2addr v5, v7

    .line 1349
    add-long/2addr v5, v9

    .line 1350
    iput-wide v5, v0, LS0/d;->m:J

    .line 1351
    .line 1352
    :cond_3b
    iget v2, v3, La3/e;->c:I

    .line 1353
    .line 1354
    iput v2, v0, LS0/d;->q:I

    .line 1355
    .line 1356
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 1357
    .line 1358
    .line 1359
    move-result-wide v5

    .line 1360
    iget v2, v3, La3/e;->c:I

    .line 1361
    .line 1362
    int-to-long v7, v2

    .line 1363
    add-long/2addr v5, v7

    .line 1364
    iput-wide v5, v0, LS0/d;->p:J

    .line 1365
    .line 1366
    iget-object v2, v0, LS0/d;->r:LS0/h;

    .line 1367
    .line 1368
    instance-of v5, v2, LS0/b;

    .line 1369
    .line 1370
    if-nez v5, :cond_3c

    .line 1371
    .line 1372
    goto :goto_2c

    .line 1373
    :cond_3c
    check-cast v2, LS0/b;

    .line 1374
    .line 1375
    iget-wide v4, v0, LS0/d;->n:J

    .line 1376
    .line 1377
    iget v1, v3, La3/e;->g:I

    .line 1378
    .line 1379
    int-to-long v6, v1

    .line 1380
    add-long/2addr v4, v6

    .line 1381
    mul-long v4, v4, v16

    .line 1382
    .line 1383
    iget v1, v3, La3/e;->d:I

    .line 1384
    .line 1385
    int-to-long v6, v1

    .line 1386
    div-long/2addr v4, v6

    .line 1387
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1388
    .line 1389
    .line 1390
    throw p2

    .line 1391
    :cond_3d
    :goto_2a
    invoke-interface {v1, v4}, Lz0/p;->q(I)V

    .line 1392
    .line 1393
    .line 1394
    iput v14, v0, LS0/d;->j:I

    .line 1395
    .line 1396
    :goto_2b
    const/4 v6, -0x1

    .line 1397
    goto :goto_2e

    .line 1398
    :cond_3e
    :goto_2c
    iget-object v2, v0, LS0/d;->i:Lz0/F;

    .line 1399
    .line 1400
    iget v5, v0, LS0/d;->q:I

    .line 1401
    .line 1402
    invoke-interface {v2, v1, v5, v4}, Lz0/F;->b(LU/h;IZ)I

    .line 1403
    .line 1404
    .line 1405
    move-result v1

    .line 1406
    const/4 v6, -0x1

    .line 1407
    if-ne v1, v6, :cond_3f

    .line 1408
    .line 1409
    :goto_2d
    const/4 v6, -0x1

    .line 1410
    const/4 v14, -0x1

    .line 1411
    goto :goto_2e

    .line 1412
    :cond_3f
    iget v2, v0, LS0/d;->q:I

    .line 1413
    .line 1414
    sub-int/2addr v2, v1

    .line 1415
    iput v2, v0, LS0/d;->q:I

    .line 1416
    .line 1417
    if-lez v2, :cond_40

    .line 1418
    .line 1419
    goto :goto_2b

    .line 1420
    :cond_40
    iget-object v4, v0, LS0/d;->i:Lz0/F;

    .line 1421
    .line 1422
    iget-wide v1, v0, LS0/d;->n:J

    .line 1423
    .line 1424
    iget-wide v5, v0, LS0/d;->m:J

    .line 1425
    .line 1426
    mul-long v1, v1, v16

    .line 1427
    .line 1428
    iget v7, v3, La3/e;->d:I

    .line 1429
    .line 1430
    int-to-long v7, v7

    .line 1431
    div-long/2addr v1, v7

    .line 1432
    add-long/2addr v5, v1

    .line 1433
    iget v8, v3, La3/e;->c:I

    .line 1434
    .line 1435
    const/4 v9, 0x0

    .line 1436
    const/4 v10, 0x0

    .line 1437
    const/4 v7, 0x1

    .line 1438
    invoke-interface/range {v4 .. v10}, Lz0/F;->g(JIIILz0/E;)V

    .line 1439
    .line 1440
    .line 1441
    iget-wide v1, v0, LS0/d;->n:J

    .line 1442
    .line 1443
    iget v4, v3, La3/e;->g:I

    .line 1444
    .line 1445
    int-to-long v4, v4

    .line 1446
    add-long/2addr v1, v4

    .line 1447
    iput-wide v1, v0, LS0/d;->n:J

    .line 1448
    .line 1449
    iput v14, v0, LS0/d;->q:I

    .line 1450
    .line 1451
    goto :goto_2b

    .line 1452
    :goto_2e
    if-ne v14, v6, :cond_42

    .line 1453
    .line 1454
    iget-object v1, v0, LS0/d;->r:LS0/h;

    .line 1455
    .line 1456
    instance-of v2, v1, LS0/b;

    .line 1457
    .line 1458
    if-eqz v2, :cond_42

    .line 1459
    .line 1460
    iget-wide v4, v0, LS0/d;->n:J

    .line 1461
    .line 1462
    iget-wide v6, v0, LS0/d;->m:J

    .line 1463
    .line 1464
    mul-long v4, v4, v16

    .line 1465
    .line 1466
    iget v2, v3, La3/e;->d:I

    .line 1467
    .line 1468
    int-to-long v2, v2

    .line 1469
    div-long/2addr v4, v2

    .line 1470
    add-long/2addr v4, v6

    .line 1471
    invoke-interface {v1}, Lz0/y;->g()J

    .line 1472
    .line 1473
    .line 1474
    move-result-wide v1

    .line 1475
    cmp-long v1, v1, v4

    .line 1476
    .line 1477
    if-nez v1, :cond_41

    .line 1478
    .line 1479
    goto :goto_2f

    .line 1480
    :cond_41
    iget-object v1, v0, LS0/d;->r:LS0/h;

    .line 1481
    .line 1482
    check-cast v1, LS0/b;

    .line 1483
    .line 1484
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1485
    .line 1486
    .line 1487
    throw p2

    .line 1488
    :cond_42
    :goto_2f
    return v14
.end method

.method public final e(Lz0/q;)V
    .locals 2

    .line 1
    iput-object p1, p0, LS0/d;->g:Lz0/q;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-interface {p1, v0, v1}, Lz0/q;->u(II)Lz0/F;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LS0/d;->h:Lz0/F;

    .line 10
    .line 11
    iput-object p1, p0, LS0/d;->i:Lz0/F;

    .line 12
    .line 13
    iget-object p1, p0, LS0/d;->g:Lz0/q;

    .line 14
    .line 15
    invoke-interface {p1}, Lz0/q;->f()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final f()V
    .locals 10

    .line 1
    iget-object v0, p0, LS0/d;->r:LS0/h;

    .line 2
    .line 3
    instance-of v1, v0, LS0/a;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LS0/a;

    .line 8
    .line 9
    invoke-virtual {v0}, LS0/a;->d()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-wide v0, p0, LS0/d;->p:J

    .line 16
    .line 17
    const-wide/16 v2, -0x1

    .line 18
    .line 19
    cmp-long v2, v0, v2

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v2, p0, LS0/d;->r:LS0/h;

    .line 24
    .line 25
    invoke-interface {v2}, LS0/h;->b()J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    cmp-long v0, v0, v2

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, LS0/d;->r:LS0/h;

    .line 34
    .line 35
    check-cast v0, LS0/a;

    .line 36
    .line 37
    iget-wide v2, p0, LS0/d;->p:J

    .line 38
    .line 39
    new-instance v1, LS0/a;

    .line 40
    .line 41
    iget-wide v4, v0, LS0/a;->i:J

    .line 42
    .line 43
    iget v6, v0, LS0/a;->j:I

    .line 44
    .line 45
    iget v7, v0, LS0/a;->k:I

    .line 46
    .line 47
    iget-boolean v8, v0, LS0/a;->l:Z

    .line 48
    .line 49
    const/4 v9, 0x0

    .line 50
    invoke-direct/range {v1 .. v9}, LS0/a;-><init>(JJIIZZ)V

    .line 51
    .line 52
    .line 53
    iput-object v1, p0, LS0/d;->r:LS0/h;

    .line 54
    .line 55
    iget-object v0, p0, LS0/d;->g:Lz0/q;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, LS0/d;->r:LS0/h;

    .line 61
    .line 62
    invoke-interface {v0, v1}, Lz0/q;->o(Lz0/y;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, LS0/d;->h:Lz0/F;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    iget-object v1, p0, LS0/d;->r:LS0/h;

    .line 71
    .line 72
    invoke-interface {v1}, Lz0/y;->g()J

    .line 73
    .line 74
    .line 75
    move-result-wide v1

    .line 76
    invoke-interface {v0, v1, v2}, Lz0/F;->f(J)V

    .line 77
    .line 78
    .line 79
    :cond_0
    return-void
.end method

.method public final g(Lz0/p;)Z
    .locals 8

    .line 1
    iget-object v0, p0, LS0/d;->r:LS0/h;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, LS0/h;->b()J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    const-wide/16 v4, -0x1

    .line 11
    .line 12
    cmp-long v0, v2, v4

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Lz0/p;->B()J

    .line 17
    .line 18
    .line 19
    move-result-wide v4

    .line 20
    const-wide/16 v6, 0x4

    .line 21
    .line 22
    sub-long/2addr v2, v6

    .line 23
    cmp-long v0, v4, v2

    .line 24
    .line 25
    if-lez v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_0
    iget-object v0, p0, LS0/d;->b:LX/s;

    .line 29
    .line 30
    iget-object v0, v0, LX/s;->a:[B

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x4

    .line 34
    invoke-interface {p1, v0, v2, v3, v1}, Lz0/p;->y([BIIZ)Z

    .line 35
    .line 36
    .line 37
    move-result p1
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    xor-int/2addr p1, v1

    .line 39
    return p1

    .line 40
    :catch_0
    :goto_0
    return v1
.end method

.method public final h(Lz0/p;Z)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-interface {v1}, Lz0/p;->p()V

    .line 6
    .line 7
    .line 8
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    const-wide/16 v4, 0x0

    .line 13
    .line 14
    cmp-long v2, v2, v4

    .line 15
    .line 16
    const/high16 v3, 0x20000

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    if-nez v2, :cond_2

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    iget-object v5, v0, LS0/d;->e:Lf1/a;

    .line 23
    .line 24
    invoke-virtual {v5, v1, v2, v3}, Lf1/a;->d(Lz0/p;LA0/a;I)LU/F;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iput-object v2, v0, LS0/d;->k:LU/F;

    .line 29
    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    iget-object v5, v0, LS0/d;->d:Lz0/u;

    .line 33
    .line 34
    invoke-virtual {v5, v2}, Lz0/u;->b(LU/F;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-interface {v1}, Lz0/p;->B()J

    .line 38
    .line 39
    .line 40
    move-result-wide v5

    .line 41
    long-to-int v2, v5

    .line 42
    if-nez p2, :cond_1

    .line 43
    .line 44
    invoke-interface {v1, v2}, Lz0/p;->q(I)V

    .line 45
    .line 46
    .line 47
    :cond_1
    move v5, v4

    .line 48
    :goto_0
    move v6, v5

    .line 49
    move v7, v6

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move v2, v4

    .line 52
    move v5, v2

    .line 53
    goto :goto_0

    .line 54
    :goto_1
    invoke-virtual/range {p0 .. p1}, LS0/d;->g(Lz0/p;)Z

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    const/4 v9, 0x1

    .line 59
    if-eqz v8, :cond_4

    .line 60
    .line 61
    if-lez v6, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v0}, LS0/d;->f()V

    .line 65
    .line 66
    .line 67
    new-instance v1, Ljava/io/EOFException;

    .line 68
    .line 69
    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    .line 70
    .line 71
    .line 72
    throw v1

    .line 73
    :cond_4
    iget-object v8, v0, LS0/d;->b:LX/s;

    .line 74
    .line 75
    invoke-virtual {v8, v4}, LX/s;->M(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v8}, LX/s;->m()I

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    if-eqz v5, :cond_5

    .line 83
    .line 84
    int-to-long v10, v5

    .line 85
    const v12, -0x1f400

    .line 86
    .line 87
    .line 88
    and-int/2addr v12, v8

    .line 89
    int-to-long v12, v12

    .line 90
    const-wide/32 v14, -0x1f400

    .line 91
    .line 92
    .line 93
    and-long/2addr v10, v14

    .line 94
    cmp-long v10, v12, v10

    .line 95
    .line 96
    if-nez v10, :cond_6

    .line 97
    .line 98
    :cond_5
    invoke-static {v8}, Lz0/b;->k(I)I

    .line 99
    .line 100
    .line 101
    move-result v10

    .line 102
    const/4 v11, -0x1

    .line 103
    if-ne v10, v11, :cond_a

    .line 104
    .line 105
    :cond_6
    add-int/lit8 v5, v7, 0x1

    .line 106
    .line 107
    if-ne v7, v3, :cond_8

    .line 108
    .line 109
    if-eqz p2, :cond_7

    .line 110
    .line 111
    return v4

    .line 112
    :cond_7
    invoke-virtual {v0}, LS0/d;->f()V

    .line 113
    .line 114
    .line 115
    new-instance v1, Ljava/io/EOFException;

    .line 116
    .line 117
    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    .line 118
    .line 119
    .line 120
    throw v1

    .line 121
    :cond_8
    if-eqz p2, :cond_9

    .line 122
    .line 123
    invoke-interface {v1}, Lz0/p;->p()V

    .line 124
    .line 125
    .line 126
    add-int v6, v2, v5

    .line 127
    .line 128
    invoke-interface {v1, v6}, Lz0/p;->E(I)V

    .line 129
    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_9
    invoke-interface {v1, v9}, Lz0/p;->q(I)V

    .line 133
    .line 134
    .line 135
    :goto_2
    move v6, v4

    .line 136
    move v7, v5

    .line 137
    move v5, v6

    .line 138
    goto :goto_1

    .line 139
    :cond_a
    add-int/lit8 v6, v6, 0x1

    .line 140
    .line 141
    if-ne v6, v9, :cond_b

    .line 142
    .line 143
    iget-object v5, v0, LS0/d;->c:La3/e;

    .line 144
    .line 145
    invoke-virtual {v5, v8}, La3/e;->a(I)Z

    .line 146
    .line 147
    .line 148
    move v5, v8

    .line 149
    goto :goto_5

    .line 150
    :cond_b
    const/4 v8, 0x4

    .line 151
    if-ne v6, v8, :cond_d

    .line 152
    .line 153
    :goto_3
    if-eqz p2, :cond_c

    .line 154
    .line 155
    add-int/2addr v2, v7

    .line 156
    invoke-interface {v1, v2}, Lz0/p;->q(I)V

    .line 157
    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_c
    invoke-interface {v1}, Lz0/p;->p()V

    .line 161
    .line 162
    .line 163
    :goto_4
    iput v5, v0, LS0/d;->j:I

    .line 164
    .line 165
    return v9

    .line 166
    :cond_d
    :goto_5
    add-int/lit8 v10, v10, -0x4

    .line 167
    .line 168
    invoke-interface {v1, v10}, Lz0/p;->E(I)V

    .line 169
    .line 170
    .line 171
    goto :goto_1
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method
