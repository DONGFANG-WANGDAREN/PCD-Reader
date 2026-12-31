.class public final Lb0/E;
.super LF0/e;
.source "SourceFile"

# interfaces
.implements Lb0/o;


# instance fields
.field public final A:LR1/c;

.field public final B:LR1/c;

.field public final C:J

.field public final D:LX/c;

.field public final E:LX/z;

.field public final F:LC1/i;

.field public final G:LT2/d;

.field public final H:LT2/d;

.field public I:I

.field public J:I

.field public K:I

.field public L:Z

.field public final M:Lb0/n0;

.field public final N:Lb0/o0;

.field public O:Lr0/f0;

.field public final P:Lb0/n;

.field public Q:LU/K;

.field public R:LU/D;

.field public S:LU/p;

.field public T:Ljava/lang/Object;

.field public U:Landroid/view/Surface;

.field public V:Landroid/view/SurfaceHolder;

.field public W:Z

.field public final X:I

.field public Y:LX/t;

.field public Z:LU/d;

.field public a0:F

.field public b0:Z

.field public final c:Lu0/v;

.field public final c0:Z

.field public final d:LU/K;

.field public d0:Z

.field public final e:LX/f;

.field public final e0:I

.field public final f:Landroid/content/Context;

.field public f0:Z

.field public final g:Lb0/E;

.field public g0:LU/e0;

.field public final h:[Lb0/a;

.field public h0:LU/D;

.field public final i:[Lb0/a;

.field public i0:Lb0/e0;

.field public final j:Lu0/u;

.field public j0:I

.field public final k:LX/D;

.field public k0:J

.field public final l:Lb0/s;

.field public final m:Lb0/L;

.field public final n:LX/n;

.field public final o:Ljava/util/concurrent/CopyOnWriteArraySet;

.field public final p:LU/Q;

.field public final q:Ljava/util/ArrayList;

.field public final r:Z

.field public final s:Lr0/A;

.field public final t:Lc0/f;

.field public final u:Landroid/os/Looper;

.field public final v:Lv0/d;

.field public final w:LX/B;

.field public final x:Lb0/z;

.field public final y:Lb0/A;

.field public final z:LV/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "media3.exoplayer"

    .line 2
    .line 3
    invoke-static {v0}, LU/B;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(Lb0/m;)V
    .locals 36

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    const-string v2, " [AndroidXMedia3/1.9.2] ["

    .line 11
    .line 12
    const-string v4, "Init "

    .line 13
    .line 14
    const/4 v9, 0x2

    .line 15
    invoke-direct {v1, v9}, LF0/e;-><init>(I)V

    .line 16
    .line 17
    .line 18
    new-instance v5, LX/f;

    .line 19
    .line 20
    invoke-direct {v5}, LX/f;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v5, v1, Lb0/E;->e:LX/f;

    .line 24
    .line 25
    :try_start_0
    const-string v5, "ExoPlayerImpl"

    .line 26
    .line 27
    new-instance v6, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v6, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    sget-object v2, LX/G;->a:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, "]"

    .line 52
    .line 53
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v5, v2}, LX/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iget-object v10, v0, Lb0/m;->a:Landroid/content/Context;

    .line 64
    .line 65
    iget-object v13, v0, Lb0/m;->g:Landroid/os/Looper;

    .line 66
    .line 67
    iget-object v15, v0, Lb0/m;->b:LX/B;

    .line 68
    .line 69
    invoke-virtual {v10}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iput-object v2, v1, Lb0/E;->f:Landroid/content/Context;

    .line 74
    .line 75
    new-instance v2, Lc0/f;

    .line 76
    .line 77
    invoke-direct {v2, v15}, Lc0/f;-><init>(LX/B;)V

    .line 78
    .line 79
    .line 80
    iput-object v2, v1, Lb0/E;->t:Lc0/f;

    .line 81
    .line 82
    iget v2, v0, Lb0/m;->h:I

    .line 83
    .line 84
    iput v2, v1, Lb0/E;->e0:I

    .line 85
    .line 86
    iget-object v2, v0, Lb0/m;->i:LU/d;

    .line 87
    .line 88
    iput-object v2, v1, Lb0/E;->Z:LU/d;

    .line 89
    .line 90
    iget v2, v0, Lb0/m;->j:I

    .line 91
    .line 92
    iput v2, v1, Lb0/E;->X:I

    .line 93
    .line 94
    iput-boolean v8, v1, Lb0/E;->b0:Z

    .line 95
    .line 96
    iget-wide v4, v0, Lb0/m;->p:J

    .line 97
    .line 98
    iput-wide v4, v1, Lb0/E;->C:J

    .line 99
    .line 100
    new-instance v2, Lb0/z;

    .line 101
    .line 102
    invoke-direct {v2, v1}, Lb0/z;-><init>(Lb0/E;)V

    .line 103
    .line 104
    .line 105
    iput-object v2, v1, Lb0/E;->x:Lb0/z;

    .line 106
    .line 107
    new-instance v4, Lb0/A;

    .line 108
    .line 109
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object v4, v1, Lb0/E;->y:Lb0/A;

    .line 113
    .line 114
    new-instance v4, Landroid/os/Handler;

    .line 115
    .line 116
    invoke-direct {v4, v13}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 117
    .line 118
    .line 119
    iget-object v5, v0, Lb0/m;->c:LV/d;

    .line 120
    .line 121
    invoke-virtual {v5}, LV/d;->get()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    move-object/from16 v16, v5

    .line 126
    .line 127
    check-cast v16, Lb0/h;

    .line 128
    .line 129
    move-object/from16 v19, v2

    .line 130
    .line 131
    move-object/from16 v20, v2

    .line 132
    .line 133
    move-object/from16 v21, v2

    .line 134
    .line 135
    move-object/from16 v18, v2

    .line 136
    .line 137
    move-object/from16 v17, v4

    .line 138
    .line 139
    invoke-virtual/range {v16 .. v21}, Lb0/h;->a(Landroid/os/Handler;Lb0/z;Lb0/z;Lb0/z;Lb0/z;)[Lb0/a;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    iput-object v2, v1, Lb0/E;->h:[Lb0/a;

    .line 144
    .line 145
    array-length v4, v2

    .line 146
    const/4 v5, 0x1

    .line 147
    if-lez v4, :cond_0

    .line 148
    .line 149
    move v4, v5

    .line 150
    goto :goto_0

    .line 151
    :cond_0
    move v4, v8

    .line 152
    :goto_0
    invoke-static {v4}, La/a;->u(Z)V

    .line 153
    .line 154
    .line 155
    array-length v2, v2

    .line 156
    new-array v2, v2, [Lb0/a;

    .line 157
    .line 158
    iput-object v2, v1, Lb0/E;->i:[Lb0/a;

    .line 159
    .line 160
    move v2, v8

    .line 161
    :goto_1
    iget-object v4, v1, Lb0/E;->i:[Lb0/a;

    .line 162
    .line 163
    array-length v6, v4

    .line 164
    const/4 v7, 0x0

    .line 165
    if-ge v2, v6, :cond_1

    .line 166
    .line 167
    iget-object v6, v1, Lb0/E;->h:[Lb0/a;

    .line 168
    .line 169
    aget-object v6, v6, v2

    .line 170
    .line 171
    iget v6, v6, Lb0/a;->l:I

    .line 172
    .line 173
    aput-object v7, v4, v2

    .line 174
    .line 175
    add-int/lit8 v2, v2, 0x1

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :catchall_0
    move-exception v0

    .line 179
    goto/16 :goto_c

    .line 180
    .line 181
    :cond_1
    iget-object v2, v0, Lb0/m;->e:Lu2/m;

    .line 182
    .line 183
    invoke-interface {v2}, Lu2/m;->get()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    check-cast v2, Lu0/u;

    .line 188
    .line 189
    iput-object v2, v1, Lb0/E;->j:Lu0/u;

    .line 190
    .line 191
    iget-object v2, v0, Lb0/m;->d:Lu2/m;

    .line 192
    .line 193
    invoke-interface {v2}, Lu2/m;->get()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    check-cast v2, Lr0/A;

    .line 198
    .line 199
    iput-object v2, v1, Lb0/E;->s:Lr0/A;

    .line 200
    .line 201
    iget-object v2, v0, Lb0/m;->f:LV/d;

    .line 202
    .line 203
    invoke-virtual {v2}, LV/d;->get()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    check-cast v2, Lv0/d;

    .line 208
    .line 209
    iput-object v2, v1, Lb0/E;->v:Lv0/d;

    .line 210
    .line 211
    iget-boolean v2, v0, Lb0/m;->k:Z

    .line 212
    .line 213
    iput-boolean v2, v1, Lb0/E;->r:Z

    .line 214
    .line 215
    iget-object v2, v0, Lb0/m;->l:Lb0/o0;

    .line 216
    .line 217
    iput-object v2, v1, Lb0/E;->N:Lb0/o0;

    .line 218
    .line 219
    iget-object v2, v0, Lb0/m;->m:Lb0/n0;

    .line 220
    .line 221
    iput-object v2, v1, Lb0/E;->M:Lb0/n0;

    .line 222
    .line 223
    iput-object v13, v1, Lb0/E;->u:Landroid/os/Looper;

    .line 224
    .line 225
    iput-object v15, v1, Lb0/E;->w:LX/B;

    .line 226
    .line 227
    iput-object v1, v1, Lb0/E;->g:Lb0/E;

    .line 228
    .line 229
    new-instance v11, LX/n;

    .line 230
    .line 231
    new-instance v2, LA0/a;

    .line 232
    .line 233
    invoke-direct {v2, v1}, LA0/a;-><init>(Lb0/E;)V

    .line 234
    .line 235
    .line 236
    new-instance v12, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 237
    .line 238
    invoke-direct {v12}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v13}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 242
    .line 243
    .line 244
    move-result-object v14

    .line 245
    const/16 v17, 0x1

    .line 246
    .line 247
    move-object/from16 v16, v2

    .line 248
    .line 249
    invoke-direct/range {v11 .. v17}, LX/n;-><init>(Ljava/util/concurrent/CopyOnWriteArraySet;Landroid/os/Looper;Ljava/lang/Thread;LX/B;LX/l;Z)V

    .line 250
    .line 251
    .line 252
    iput-object v11, v1, Lb0/E;->n:LX/n;

    .line 253
    .line 254
    new-instance v2, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 255
    .line 256
    invoke-direct {v2}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 257
    .line 258
    .line 259
    iput-object v2, v1, Lb0/E;->o:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 260
    .line 261
    new-instance v2, Ljava/util/ArrayList;

    .line 262
    .line 263
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 264
    .line 265
    .line 266
    iput-object v2, v1, Lb0/E;->q:Ljava/util/ArrayList;

    .line 267
    .line 268
    new-instance v2, Lr0/f0;

    .line 269
    .line 270
    invoke-direct {v2}, Lr0/f0;-><init>()V

    .line 271
    .line 272
    .line 273
    iput-object v2, v1, Lb0/E;->O:Lr0/f0;

    .line 274
    .line 275
    sget-object v2, Lb0/n;->a:Lb0/n;

    .line 276
    .line 277
    iput-object v2, v1, Lb0/E;->P:Lb0/n;

    .line 278
    .line 279
    new-instance v2, Lu0/v;

    .line 280
    .line 281
    iget-object v4, v1, Lb0/E;->h:[Lb0/a;

    .line 282
    .line 283
    array-length v6, v4

    .line 284
    new-array v6, v6, [Lb0/l0;

    .line 285
    .line 286
    array-length v4, v4

    .line 287
    new-array v4, v4, [Lu0/r;

    .line 288
    .line 289
    sget-object v11, LU/a0;->b:LU/a0;

    .line 290
    .line 291
    invoke-direct {v2, v6, v4, v11, v7}, Lu0/v;-><init>([Lb0/l0;[Lu0/r;LU/a0;Ljava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    iput-object v2, v1, Lb0/E;->c:Lu0/v;

    .line 295
    .line 296
    new-instance v2, LU/Q;

    .line 297
    .line 298
    invoke-direct {v2}, LU/Q;-><init>()V

    .line 299
    .line 300
    .line 301
    iput-object v2, v1, Lb0/E;->p:LU/Q;

    .line 302
    .line 303
    new-instance v2, Landroid/util/SparseBooleanArray;

    .line 304
    .line 305
    invoke-direct {v2}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 306
    .line 307
    .line 308
    const/16 v4, 0x14

    .line 309
    .line 310
    new-array v6, v4, [I

    .line 311
    .line 312
    fill-array-data v6, :array_0

    .line 313
    .line 314
    .line 315
    move v11, v8

    .line 316
    :goto_2
    if-ge v11, v4, :cond_2

    .line 317
    .line 318
    aget v12, v6, v11

    .line 319
    .line 320
    const/4 v13, 0x0

    .line 321
    xor-int/2addr v13, v5

    .line 322
    invoke-static {v13}, La/a;->u(Z)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v2, v12, v5}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 326
    .line 327
    .line 328
    add-int/lit8 v11, v11, 0x1

    .line 329
    .line 330
    goto :goto_2

    .line 331
    :cond_2
    iget-object v4, v1, Lb0/E;->j:Lu0/u;

    .line 332
    .line 333
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 334
    .line 335
    .line 336
    const/4 v4, 0x0

    .line 337
    xor-int/2addr v4, v5

    .line 338
    invoke-static {v4}, La/a;->u(Z)V

    .line 339
    .line 340
    .line 341
    const/16 v4, 0x1d

    .line 342
    .line 343
    invoke-virtual {v2, v4, v5}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 344
    .line 345
    .line 346
    new-instance v4, LU/K;

    .line 347
    .line 348
    const/4 v6, 0x0

    .line 349
    xor-int/2addr v6, v5

    .line 350
    invoke-static {v6}, La/a;->u(Z)V

    .line 351
    .line 352
    .line 353
    new-instance v6, LU/n;

    .line 354
    .line 355
    invoke-direct {v6, v2}, LU/n;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 356
    .line 357
    .line 358
    iget-object v2, v6, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 359
    .line 360
    invoke-direct {v4, v6}, LU/K;-><init>(LU/n;)V

    .line 361
    .line 362
    .line 363
    iput-object v4, v1, Lb0/E;->d:LU/K;

    .line 364
    .line 365
    new-instance v4, Landroid/util/SparseBooleanArray;

    .line 366
    .line 367
    invoke-direct {v4}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 368
    .line 369
    .line 370
    move v6, v8

    .line 371
    :goto_3
    invoke-virtual {v2}, Landroid/util/SparseBooleanArray;->size()I

    .line 372
    .line 373
    .line 374
    move-result v11

    .line 375
    if-ge v6, v11, :cond_3

    .line 376
    .line 377
    invoke-virtual {v2}, Landroid/util/SparseBooleanArray;->size()I

    .line 378
    .line 379
    .line 380
    move-result v11

    .line 381
    invoke-static {v6, v11}, La/a;->o(II)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v2, v6}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 385
    .line 386
    .line 387
    move-result v11

    .line 388
    const/4 v12, 0x0

    .line 389
    xor-int/2addr v12, v5

    .line 390
    invoke-static {v12}, La/a;->u(Z)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v4, v11, v5}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 394
    .line 395
    .line 396
    add-int/lit8 v6, v6, 0x1

    .line 397
    .line 398
    goto :goto_3

    .line 399
    :cond_3
    const/4 v2, 0x0

    .line 400
    xor-int/2addr v2, v5

    .line 401
    invoke-static {v2}, La/a;->u(Z)V

    .line 402
    .line 403
    .line 404
    const/4 v11, 0x4

    .line 405
    invoke-virtual {v4, v11, v5}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 406
    .line 407
    .line 408
    const/4 v2, 0x0

    .line 409
    xor-int/2addr v2, v5

    .line 410
    invoke-static {v2}, La/a;->u(Z)V

    .line 411
    .line 412
    .line 413
    const/16 v2, 0xa

    .line 414
    .line 415
    invoke-virtual {v4, v2, v5}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 416
    .line 417
    .line 418
    new-instance v2, LU/K;

    .line 419
    .line 420
    const/4 v6, 0x0

    .line 421
    xor-int/2addr v6, v5

    .line 422
    invoke-static {v6}, La/a;->u(Z)V

    .line 423
    .line 424
    .line 425
    new-instance v6, LU/n;

    .line 426
    .line 427
    invoke-direct {v6, v4}, LU/n;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 428
    .line 429
    .line 430
    invoke-direct {v2, v6}, LU/K;-><init>(LU/n;)V

    .line 431
    .line 432
    .line 433
    iput-object v2, v1, Lb0/E;->Q:LU/K;

    .line 434
    .line 435
    iget-object v2, v1, Lb0/E;->w:LX/B;

    .line 436
    .line 437
    iget-object v4, v1, Lb0/E;->u:Landroid/os/Looper;

    .line 438
    .line 439
    invoke-virtual {v2, v4, v7}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    iput-object v2, v1, Lb0/E;->k:LX/D;

    .line 444
    .line 445
    new-instance v2, Lb0/s;

    .line 446
    .line 447
    invoke-direct {v2, v1}, Lb0/s;-><init>(Lb0/E;)V

    .line 448
    .line 449
    .line 450
    iput-object v2, v1, Lb0/E;->l:Lb0/s;

    .line 451
    .line 452
    iget-object v4, v1, Lb0/E;->c:Lu0/v;

    .line 453
    .line 454
    invoke-static {v4}, Lb0/e0;->k(Lu0/v;)Lb0/e0;

    .line 455
    .line 456
    .line 457
    move-result-object v4

    .line 458
    iput-object v4, v1, Lb0/E;->i0:Lb0/e0;

    .line 459
    .line 460
    iget-object v4, v1, Lb0/E;->t:Lc0/f;

    .line 461
    .line 462
    iget-object v6, v1, Lb0/E;->g:Lb0/E;

    .line 463
    .line 464
    iget-object v12, v1, Lb0/E;->u:Landroid/os/Looper;

    .line 465
    .line 466
    invoke-virtual {v4, v6, v12}, Lc0/f;->M(Lb0/E;Landroid/os/Looper;)V

    .line 467
    .line 468
    .line 469
    new-instance v4, Lc0/m;

    .line 470
    .line 471
    iget-object v6, v0, Lb0/m;->w:Ljava/lang/String;

    .line 472
    .line 473
    invoke-direct {v4, v6}, Lc0/m;-><init>(Ljava/lang/String;)V

    .line 474
    .line 475
    .line 476
    new-instance v12, Lb0/L;

    .line 477
    .line 478
    iget-object v13, v1, Lb0/E;->f:Landroid/content/Context;

    .line 479
    .line 480
    iget-object v14, v1, Lb0/E;->h:[Lb0/a;

    .line 481
    .line 482
    iget-object v15, v1, Lb0/E;->i:[Lb0/a;

    .line 483
    .line 484
    iget-object v6, v1, Lb0/E;->j:Lu0/u;

    .line 485
    .line 486
    iget-object v11, v1, Lb0/E;->c:Lu0/v;

    .line 487
    .line 488
    new-instance v18, Lb0/g;

    .line 489
    .line 490
    invoke-direct/range {v18 .. v18}, Lb0/g;-><init>()V

    .line 491
    .line 492
    .line 493
    iget-object v9, v1, Lb0/E;->v:Lv0/d;

    .line 494
    .line 495
    iget v7, v1, Lb0/E;->I:I

    .line 496
    .line 497
    iget-object v5, v1, Lb0/E;->t:Lc0/f;

    .line 498
    .line 499
    iget-object v8, v1, Lb0/E;->N:Lb0/o0;

    .line 500
    .line 501
    move-object/from16 v28, v2

    .line 502
    .line 503
    iget-object v2, v0, Lb0/m;->n:Lb0/e;

    .line 504
    .line 505
    move-object/from16 v23, v2

    .line 506
    .line 507
    move-object/from16 v34, v3

    .line 508
    .line 509
    iget-wide v2, v0, Lb0/m;->o:J

    .line 510
    .line 511
    move-wide/from16 v24, v2

    .line 512
    .line 513
    iget-object v2, v1, Lb0/E;->u:Landroid/os/Looper;

    .line 514
    .line 515
    iget-object v3, v1, Lb0/E;->w:LX/B;

    .line 516
    .line 517
    move-object/from16 v26, v2

    .line 518
    .line 519
    iget-object v2, v1, Lb0/E;->P:Lb0/n;

    .line 520
    .line 521
    move-object/from16 v30, v2

    .line 522
    .line 523
    iget-object v2, v1, Lb0/E;->y:Lb0/A;

    .line 524
    .line 525
    move-object/from16 v31, v2

    .line 526
    .line 527
    iget-boolean v2, v0, Lb0/m;->x:Z

    .line 528
    .line 529
    move/from16 v32, v2

    .line 530
    .line 531
    move-object/from16 v27, v3

    .line 532
    .line 533
    move-object/from16 v29, v4

    .line 534
    .line 535
    move-object/from16 v21, v5

    .line 536
    .line 537
    move-object/from16 v16, v6

    .line 538
    .line 539
    move/from16 v20, v7

    .line 540
    .line 541
    move-object/from16 v22, v8

    .line 542
    .line 543
    move-object/from16 v19, v9

    .line 544
    .line 545
    move-object/from16 v17, v11

    .line 546
    .line 547
    invoke-direct/range {v12 .. v32}, Lb0/L;-><init>(Landroid/content/Context;[Lb0/a;[Lb0/a;Lu0/u;Lu0/v;Lb0/N;Lv0/d;ILc0/f;Lb0/o0;Lb0/e;JLandroid/os/Looper;LX/B;Lb0/s;Lc0/m;Lb0/n;Lx0/s;Z)V

    .line 548
    .line 549
    .line 550
    move-object/from16 v2, v29

    .line 551
    .line 552
    iget-object v8, v12, Lb0/L;->r:LX/D;

    .line 553
    .line 554
    iput-object v12, v1, Lb0/E;->m:Lb0/L;

    .line 555
    .line 556
    iget-object v15, v12, Lb0/L;->t:Landroid/os/Looper;

    .line 557
    .line 558
    const/high16 v3, 0x3f800000    # 1.0f

    .line 559
    .line 560
    iput v3, v1, Lb0/E;->a0:F

    .line 561
    .line 562
    const/4 v3, 0x0

    .line 563
    iput v3, v1, Lb0/E;->I:I

    .line 564
    .line 565
    sget-object v3, LU/D;->B:LU/D;

    .line 566
    .line 567
    iput-object v3, v1, Lb0/E;->R:LU/D;

    .line 568
    .line 569
    iput-object v3, v1, Lb0/E;->h0:LU/D;

    .line 570
    .line 571
    const/4 v9, -0x1

    .line 572
    iput v9, v1, Lb0/E;->j0:I

    .line 573
    .line 574
    sget-object v3, LW/c;->b:Lv2/q;

    .line 575
    .line 576
    const/4 v3, 0x1

    .line 577
    iput-boolean v3, v1, Lb0/E;->c0:Z

    .line 578
    .line 579
    iget-object v3, v1, Lb0/E;->t:Lc0/f;

    .line 580
    .line 581
    iget-object v4, v1, Lb0/E;->n:LX/n;

    .line 582
    .line 583
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 584
    .line 585
    .line 586
    invoke-virtual {v4, v3}, LX/n;->a(Ljava/lang/Object;)V

    .line 587
    .line 588
    .line 589
    iget-object v3, v1, Lb0/E;->v:Lv0/d;

    .line 590
    .line 591
    new-instance v4, Landroid/os/Handler;

    .line 592
    .line 593
    iget-object v5, v1, Lb0/E;->u:Landroid/os/Looper;

    .line 594
    .line 595
    invoke-direct {v4, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 596
    .line 597
    .line 598
    iget-object v5, v1, Lb0/E;->t:Lc0/f;

    .line 599
    .line 600
    check-cast v3, Lv0/g;

    .line 601
    .line 602
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 603
    .line 604
    .line 605
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 606
    .line 607
    .line 608
    iget-object v3, v3, Lv0/g;->c:LE/i;

    .line 609
    .line 610
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 611
    .line 612
    .line 613
    iget-object v3, v3, LE/i;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 614
    .line 615
    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 616
    .line 617
    .line 618
    move-result-object v6

    .line 619
    :goto_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 620
    .line 621
    .line 622
    move-result v7

    .line 623
    if-eqz v7, :cond_5

    .line 624
    .line 625
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v7

    .line 629
    check-cast v7, Lv0/c;

    .line 630
    .line 631
    iget-object v11, v7, Lv0/c;->b:Lc0/f;

    .line 632
    .line 633
    if-ne v11, v5, :cond_4

    .line 634
    .line 635
    const/4 v11, 0x1

    .line 636
    iput-boolean v11, v7, Lv0/c;->c:Z

    .line 637
    .line 638
    invoke-virtual {v3, v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 639
    .line 640
    .line 641
    goto :goto_4

    .line 642
    :cond_4
    const/4 v11, 0x1

    .line 643
    goto :goto_4

    .line 644
    :cond_5
    const/4 v11, 0x1

    .line 645
    new-instance v6, Lv0/c;

    .line 646
    .line 647
    invoke-direct {v6, v4, v5}, Lv0/c;-><init>(Landroid/os/Handler;Lc0/f;)V

    .line 648
    .line 649
    .line 650
    invoke-virtual {v3, v6}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 651
    .line 652
    .line 653
    iget-object v3, v1, Lb0/E;->x:Lb0/z;

    .line 654
    .line 655
    iget-object v4, v1, Lb0/E;->o:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 656
    .line 657
    invoke-virtual {v4, v3}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 658
    .line 659
    .line 660
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 661
    .line 662
    const/16 v14, 0x1f

    .line 663
    .line 664
    if-lt v13, v14, :cond_6

    .line 665
    .line 666
    iget-object v3, v1, Lb0/E;->f:Landroid/content/Context;

    .line 667
    .line 668
    iget-boolean v4, v0, Lb0/m;->u:Z

    .line 669
    .line 670
    iget-object v5, v1, Lb0/E;->w:LX/B;

    .line 671
    .line 672
    iget-object v6, v12, Lb0/L;->t:Landroid/os/Looper;

    .line 673
    .line 674
    const/4 v7, 0x0

    .line 675
    invoke-virtual {v5, v6, v7}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    .line 676
    .line 677
    .line 678
    move-result-object v5

    .line 679
    new-instance v6, Lb0/w;

    .line 680
    .line 681
    invoke-direct {v6, v3, v4, v1, v2}, Lb0/w;-><init>(Landroid/content/Context;ZLb0/E;Lc0/m;)V

    .line 682
    .line 683
    .line 684
    invoke-virtual {v5, v6}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 685
    .line 686
    .line 687
    goto :goto_5

    .line 688
    :cond_6
    const/4 v7, 0x0

    .line 689
    :goto_5
    new-instance v2, LX/c;

    .line 690
    .line 691
    iget-object v5, v1, Lb0/E;->u:Landroid/os/Looper;

    .line 692
    .line 693
    iget-object v6, v1, Lb0/E;->w:LX/B;

    .line 694
    .line 695
    move-object/from16 v33, v7

    .line 696
    .line 697
    new-instance v7, Lb0/s;

    .line 698
    .line 699
    invoke-direct {v7, v1}, Lb0/s;-><init>(Lb0/E;)V

    .line 700
    .line 701
    .line 702
    move-object v4, v15

    .line 703
    move-object/from16 v3, v34

    .line 704
    .line 705
    invoke-direct/range {v2 .. v7}, LX/c;-><init>(Ljava/lang/Object;Landroid/os/Looper;Landroid/os/Looper;LX/B;Lb0/s;)V

    .line 706
    .line 707
    .line 708
    move-object v12, v3

    .line 709
    move-object v15, v4

    .line 710
    iput-object v2, v1, Lb0/E;->D:LX/c;

    .line 711
    .line 712
    new-instance v3, LL2/b0;

    .line 713
    .line 714
    const/16 v4, 0x9

    .line 715
    .line 716
    invoke-direct {v3, v4, v1}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 717
    .line 718
    .line 719
    invoke-virtual {v2, v3}, LX/c;->f(Ljava/lang/Runnable;)V

    .line 720
    .line 721
    .line 722
    move v2, v13

    .line 723
    new-instance v13, LV/b;

    .line 724
    .line 725
    move v3, v14

    .line 726
    iget-object v14, v0, Lb0/m;->a:Landroid/content/Context;

    .line 727
    .line 728
    iget-object v5, v0, Lb0/m;->g:Landroid/os/Looper;

    .line 729
    .line 730
    iget-object v6, v1, Lb0/E;->x:Lb0/z;

    .line 731
    .line 732
    iget-object v7, v1, Lb0/E;->w:LX/B;

    .line 733
    .line 734
    move-object/from16 v16, v5

    .line 735
    .line 736
    move-object/from16 v17, v6

    .line 737
    .line 738
    move-object/from16 v18, v7

    .line 739
    .line 740
    invoke-direct/range {v13 .. v18}, LV/b;-><init>(Landroid/content/Context;Landroid/os/Looper;Landroid/os/Looper;Lb0/z;LX/B;)V

    .line 741
    .line 742
    .line 743
    iput-object v13, v1, Lb0/E;->z:LV/b;

    .line 744
    .line 745
    invoke-virtual {v13}, LV/b;->a()V

    .line 746
    .line 747
    .line 748
    iget v5, v0, Lb0/m;->q:I

    .line 749
    .line 750
    const v6, 0x7fffffff

    .line 751
    .line 752
    .line 753
    if-eq v5, v6, :cond_8

    .line 754
    .line 755
    iget v5, v0, Lb0/m;->r:I

    .line 756
    .line 757
    if-eq v5, v6, :cond_8

    .line 758
    .line 759
    iget v5, v0, Lb0/m;->s:I

    .line 760
    .line 761
    if-eq v5, v6, :cond_8

    .line 762
    .line 763
    iget v5, v0, Lb0/m;->t:I

    .line 764
    .line 765
    if-ne v5, v6, :cond_7

    .line 766
    .line 767
    goto :goto_6

    .line 768
    :cond_7
    move v5, v11

    .line 769
    goto :goto_7

    .line 770
    :cond_8
    :goto_6
    const/4 v5, 0x0

    .line 771
    :goto_7
    new-instance v6, LR1/c;

    .line 772
    .line 773
    iget-object v7, v1, Lb0/E;->w:LX/B;

    .line 774
    .line 775
    invoke-direct {v6, v10, v15, v7, v11}, LR1/c;-><init>(Landroid/content/Context;Landroid/os/Looper;LX/B;I)V

    .line 776
    .line 777
    .line 778
    iput-object v6, v1, Lb0/E;->A:LR1/c;

    .line 779
    .line 780
    iget-boolean v7, v6, LR1/c;->b:Z

    .line 781
    .line 782
    if-ne v7, v5, :cond_9

    .line 783
    .line 784
    goto :goto_8

    .line 785
    :cond_9
    iput-boolean v5, v6, LR1/c;->b:Z

    .line 786
    .line 787
    iget-boolean v7, v6, LR1/c;->c:Z

    .line 788
    .line 789
    invoke-virtual {v6, v5, v7}, LR1/c;->b(ZZ)V

    .line 790
    .line 791
    .line 792
    :goto_8
    new-instance v6, LR1/c;

    .line 793
    .line 794
    iget-object v7, v1, Lb0/E;->w:LX/B;

    .line 795
    .line 796
    const/4 v13, 0x2

    .line 797
    invoke-direct {v6, v10, v15, v7, v13}, LR1/c;-><init>(Landroid/content/Context;Landroid/os/Looper;LX/B;I)V

    .line 798
    .line 799
    .line 800
    iput-object v6, v1, Lb0/E;->B:LR1/c;

    .line 801
    .line 802
    if-ne v5, v13, :cond_a

    .line 803
    .line 804
    move v5, v11

    .line 805
    goto :goto_9

    .line 806
    :cond_a
    const/4 v5, 0x0

    .line 807
    :goto_9
    iget-boolean v7, v6, LR1/c;->b:Z

    .line 808
    .line 809
    if-ne v7, v5, :cond_b

    .line 810
    .line 811
    goto :goto_a

    .line 812
    :cond_b
    iput-boolean v5, v6, LR1/c;->b:Z

    .line 813
    .line 814
    iget-boolean v7, v6, LR1/c;->c:Z

    .line 815
    .line 816
    invoke-virtual {v6, v5, v7}, LR1/c;->c(ZZ)V

    .line 817
    .line 818
    .line 819
    :goto_a
    sget v5, LU/i;->c:I

    .line 820
    .line 821
    sget-object v5, LU/e0;->d:LU/e0;

    .line 822
    .line 823
    iput-object v5, v1, Lb0/E;->g0:LU/e0;

    .line 824
    .line 825
    sget-object v5, LX/t;->c:LX/t;

    .line 826
    .line 827
    iput-object v5, v1, Lb0/E;->Y:LX/t;

    .line 828
    .line 829
    const/16 v5, 0x22

    .line 830
    .line 831
    if-lt v2, v5, :cond_c

    .line 832
    .line 833
    new-instance v7, LC1/i;

    .line 834
    .line 835
    invoke-direct {v7, v1, v10}, LC1/i;-><init>(Lb0/E;Landroid/content/Context;)V

    .line 836
    .line 837
    .line 838
    goto :goto_b

    .line 839
    :cond_c
    move-object/from16 v7, v33

    .line 840
    .line 841
    :goto_b
    iput-object v7, v1, Lb0/E;->F:LC1/i;

    .line 842
    .line 843
    new-instance v2, LT2/d;

    .line 844
    .line 845
    const/16 v5, 0x1a

    .line 846
    .line 847
    invoke-direct {v2, v5}, LT2/d;-><init>(I)V

    .line 848
    .line 849
    .line 850
    iput-object v2, v1, Lb0/E;->G:LT2/d;

    .line 851
    .line 852
    new-instance v2, LT2/d;

    .line 853
    .line 854
    invoke-direct {v2, v5}, LT2/d;-><init>(I)V

    .line 855
    .line 856
    .line 857
    iput-object v2, v1, Lb0/E;->H:LT2/d;

    .line 858
    .line 859
    new-instance v2, LX/z;

    .line 860
    .line 861
    move-object v5, v2

    .line 862
    iget-object v2, v1, Lb0/E;->x:Lb0/z;

    .line 863
    .line 864
    move v6, v3

    .line 865
    iget-object v3, v1, Lb0/E;->w:LX/B;

    .line 866
    .line 867
    move v7, v4

    .line 868
    iget v4, v0, Lb0/m;->q:I

    .line 869
    .line 870
    move-object v10, v5

    .line 871
    iget v5, v0, Lb0/m;->r:I

    .line 872
    .line 873
    move v13, v6

    .line 874
    iget v6, v0, Lb0/m;->s:I

    .line 875
    .line 876
    iget v0, v0, Lb0/m;->t:I

    .line 877
    .line 878
    move/from16 v35, v7

    .line 879
    .line 880
    move v7, v0

    .line 881
    move-object v0, v10

    .line 882
    move/from16 v10, v35

    .line 883
    .line 884
    invoke-direct/range {v0 .. v7}, LX/z;-><init>(Lb0/E;Lb0/z;LX/B;IIII)V

    .line 885
    .line 886
    .line 887
    iput-object v0, v1, Lb0/E;->E:LX/z;

    .line 888
    .line 889
    iget-object v0, v1, Lb0/E;->M:Lb0/n0;

    .line 890
    .line 891
    const/16 v2, 0x26

    .line 892
    .line 893
    invoke-virtual {v8, v2, v0}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 894
    .line 895
    .line 896
    move-result-object v0

    .line 897
    invoke-virtual {v0}, LX/C;->b()V

    .line 898
    .line 899
    .line 900
    iget-object v0, v1, Lb0/E;->Z:LU/d;

    .line 901
    .line 902
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 903
    .line 904
    .line 905
    invoke-static {}, LX/D;->b()LX/C;

    .line 906
    .line 907
    .line 908
    move-result-object v2

    .line 909
    iget-object v3, v8, LX/D;->a:Landroid/os/Handler;

    .line 910
    .line 911
    const/4 v4, 0x0

    .line 912
    invoke-virtual {v3, v13, v4, v4, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 913
    .line 914
    .line 915
    move-result-object v0

    .line 916
    iput-object v0, v2, LX/C;->a:Landroid/os/Message;

    .line 917
    .line 918
    invoke-virtual {v2}, LX/C;->b()V

    .line 919
    .line 920
    .line 921
    iget-object v0, v1, Lb0/E;->Z:LU/d;

    .line 922
    .line 923
    const/4 v2, 0x3

    .line 924
    invoke-virtual {v1, v11, v2, v0}, Lb0/E;->F(IILjava/lang/Object;)V

    .line 925
    .line 926
    .line 927
    iget v0, v1, Lb0/E;->X:I

    .line 928
    .line 929
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 930
    .line 931
    .line 932
    move-result-object v0

    .line 933
    const/4 v2, 0x4

    .line 934
    const/4 v13, 0x2

    .line 935
    invoke-virtual {v1, v13, v2, v0}, Lb0/E;->F(IILjava/lang/Object;)V

    .line 936
    .line 937
    .line 938
    const/4 v0, 0x5

    .line 939
    invoke-virtual {v1, v13, v0, v12}, Lb0/E;->F(IILjava/lang/Object;)V

    .line 940
    .line 941
    .line 942
    iget-boolean v0, v1, Lb0/E;->b0:Z

    .line 943
    .line 944
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 945
    .line 946
    .line 947
    move-result-object v0

    .line 948
    invoke-virtual {v1, v11, v10, v0}, Lb0/E;->F(IILjava/lang/Object;)V

    .line 949
    .line 950
    .line 951
    iget-object v0, v1, Lb0/E;->y:Lb0/A;

    .line 952
    .line 953
    const/4 v2, 0x6

    .line 954
    const/16 v3, 0x8

    .line 955
    .line 956
    invoke-virtual {v1, v2, v3, v0}, Lb0/E;->F(IILjava/lang/Object;)V

    .line 957
    .line 958
    .line 959
    iget v0, v1, Lb0/E;->e0:I

    .line 960
    .line 961
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 962
    .line 963
    .line 964
    move-result-object v0

    .line 965
    const/16 v2, 0x10

    .line 966
    .line 967
    invoke-virtual {v1, v9, v2, v0}, Lb0/E;->F(IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 968
    .line 969
    .line 970
    iget-object v0, v1, Lb0/E;->e:LX/f;

    .line 971
    .line 972
    invoke-virtual {v0}, LX/f;->c()Z

    .line 973
    .line 974
    .line 975
    return-void

    .line 976
    :goto_c
    iget-object v2, v1, Lb0/E;->e:LX/f;

    .line 977
    .line 978
    invoke-virtual {v2}, LX/f;->c()Z

    .line 979
    .line 980
    .line 981
    throw v0

    .line 982
    nop

    .line 983
    :array_0
    .array-data 4
        0x1
        0x2
        0x3
        0xd
        0xe
        0xf
        0x10
        0x11
        0x12
        0x13
        0x1f
        0x14
        0x1e
        0x15
        0x23
        0x16
        0x18
        0x1b
        0x1c
        0x20
    .end array-data
.end method

.method public static x(Lb0/e0;)J
    .locals 6

    .line 1
    new-instance v0, LU/S;

    .line 2
    .line 3
    invoke-direct {v0}, LU/S;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LU/Q;

    .line 7
    .line 8
    invoke-direct {v1}, LU/Q;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lb0/e0;->a:LU/T;

    .line 12
    .line 13
    iget-object v3, p0, Lb0/e0;->b:Lr0/B;

    .line 14
    .line 15
    iget-object v3, v3, Lr0/B;->a:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {v2, v3, v1}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 18
    .line 19
    .line 20
    iget-wide v2, p0, Lb0/e0;->c:J

    .line 21
    .line 22
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmp-long v4, v2, v4

    .line 28
    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    iget-object p0, p0, Lb0/e0;->a:LU/T;

    .line 32
    .line 33
    iget v1, v1, LU/Q;->c:I

    .line 34
    .line 35
    const-wide/16 v2, 0x0

    .line 36
    .line 37
    invoke-virtual {p0, v1, v0, v2, v3}, LU/T;->m(ILU/S;J)LU/S;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    iget-wide v0, p0, LU/S;->l:J

    .line 42
    .line 43
    return-wide v0

    .line 44
    :cond_0
    iget-wide v0, v1, LU/Q;->e:J

    .line 45
    .line 46
    add-long/2addr v0, v2

    .line 47
    return-wide v0
.end method

.method public static z(Lb0/e0;I)Lb0/e0;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lb0/e0;->h(I)Lb0/e0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, v0, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x4

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p0

    .line 13
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1}, Lb0/e0;->b(Z)Lb0/e0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method


# virtual methods
.method public final A(Lb0/e0;LU/T;Landroid/util/Pair;)Lb0/e0;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    invoke-virtual {v1}, LU/T;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x1

    .line 13
    if-nez v3, :cond_1

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v3, v4

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    move v3, v5

    .line 21
    :goto_1
    invoke-static {v3}, La/a;->i(Z)V

    .line 22
    .line 23
    .line 24
    move-object/from16 v3, p1

    .line 25
    .line 26
    iget-object v6, v3, Lb0/e0;->a:LU/T;

    .line 27
    .line 28
    invoke-virtual/range {p0 .. p1}, Lb0/E;->l(Lb0/e0;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v7

    .line 32
    invoke-virtual/range {p1 .. p2}, Lb0/e0;->j(LU/T;)Lb0/e0;

    .line 33
    .line 34
    .line 35
    move-result-object v9

    .line 36
    invoke-virtual {v1}, LU/T;->p()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    sget-object v10, Lb0/e0;->u:Lr0/B;

    .line 43
    .line 44
    iget-wide v1, v0, Lb0/E;->k0:J

    .line 45
    .line 46
    invoke-static {v1, v2}, LX/G;->M(J)J

    .line 47
    .line 48
    .line 49
    move-result-wide v11

    .line 50
    sget-object v19, Lr0/k0;->d:Lr0/k0;

    .line 51
    .line 52
    iget-object v1, v0, Lb0/E;->c:Lu0/v;

    .line 53
    .line 54
    sget-object v21, Lv2/a0;->o:Lv2/a0;

    .line 55
    .line 56
    const-wide/16 v17, 0x0

    .line 57
    .line 58
    move-wide v13, v11

    .line 59
    move-wide v15, v11

    .line 60
    move-object/from16 v20, v1

    .line 61
    .line 62
    invoke-virtual/range {v9 .. v21}, Lb0/e0;->d(Lr0/B;JJJJLr0/k0;Lu0/v;Ljava/util/List;)Lb0/e0;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1, v10}, Lb0/e0;->c(Lr0/B;)Lb0/e0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget-wide v2, v1, Lb0/e0;->s:J

    .line 71
    .line 72
    iput-wide v2, v1, Lb0/e0;->q:J

    .line 73
    .line 74
    return-object v1

    .line 75
    :cond_2
    iget-object v3, v9, Lb0/e0;->b:Lr0/B;

    .line 76
    .line 77
    iget-object v3, v3, Lr0/B;->a:Ljava/lang/Object;

    .line 78
    .line 79
    iget-object v10, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 80
    .line 81
    invoke-virtual {v3, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    if-nez v10, :cond_3

    .line 86
    .line 87
    new-instance v11, Lr0/B;

    .line 88
    .line 89
    iget-object v12, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 90
    .line 91
    invoke-direct {v11, v12}, Lr0/B;-><init>(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_3
    iget-object v11, v9, Lb0/e0;->b:Lr0/B;

    .line 96
    .line 97
    :goto_2
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v2, Ljava/lang/Long;

    .line 100
    .line 101
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 102
    .line 103
    .line 104
    move-result-wide v12

    .line 105
    invoke-static {v7, v8}, LX/G;->M(J)J

    .line 106
    .line 107
    .line 108
    move-result-wide v7

    .line 109
    invoke-virtual {v6}, LU/T;->p()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-nez v2, :cond_4

    .line 114
    .line 115
    iget-object v2, v0, Lb0/E;->p:LU/Q;

    .line 116
    .line 117
    invoke-virtual {v6, v3, v2}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    iget-wide v14, v2, LU/Q;->e:J

    .line 122
    .line 123
    sub-long/2addr v7, v14

    .line 124
    if-eqz v10, :cond_4

    .line 125
    .line 126
    sub-long v14, v7, v12

    .line 127
    .line 128
    const-wide/16 v16, 0x1

    .line 129
    .line 130
    cmp-long v2, v14, v16

    .line 131
    .line 132
    if-nez v2, :cond_4

    .line 133
    .line 134
    iget-object v2, v0, Lb0/E;->p:LU/Q;

    .line 135
    .line 136
    invoke-virtual {v6, v3, v2}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    iget-wide v2, v2, LU/Q;->d:J

    .line 141
    .line 142
    cmp-long v2, v7, v2

    .line 143
    .line 144
    if-nez v2, :cond_4

    .line 145
    .line 146
    sub-long v7, v7, v16

    .line 147
    .line 148
    :cond_4
    if-eqz v10, :cond_5

    .line 149
    .line 150
    cmp-long v2, v12, v7

    .line 151
    .line 152
    if-gez v2, :cond_6

    .line 153
    .line 154
    :cond_5
    move v1, v10

    .line 155
    move-object v10, v11

    .line 156
    move-wide v11, v12

    .line 157
    goto/16 :goto_6

    .line 158
    .line 159
    :cond_6
    if-nez v2, :cond_a

    .line 160
    .line 161
    iget-object v2, v9, Lb0/e0;->k:Lr0/B;

    .line 162
    .line 163
    iget-object v2, v2, Lr0/B;->a:Ljava/lang/Object;

    .line 164
    .line 165
    invoke-virtual {v1, v2}, LU/T;->b(Ljava/lang/Object;)I

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    const/4 v3, -0x1

    .line 170
    if-eq v2, v3, :cond_8

    .line 171
    .line 172
    iget-object v3, v0, Lb0/E;->p:LU/Q;

    .line 173
    .line 174
    invoke-virtual {v1, v2, v3, v4}, LU/T;->f(ILU/Q;Z)LU/Q;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    iget v2, v2, LU/Q;->c:I

    .line 179
    .line 180
    iget-object v3, v11, Lr0/B;->a:Ljava/lang/Object;

    .line 181
    .line 182
    iget-object v4, v0, Lb0/E;->p:LU/Q;

    .line 183
    .line 184
    invoke-virtual {v1, v3, v4}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    iget v3, v3, LU/Q;->c:I

    .line 189
    .line 190
    if-eq v2, v3, :cond_7

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_7
    return-object v9

    .line 194
    :cond_8
    :goto_3
    iget-object v2, v11, Lr0/B;->a:Ljava/lang/Object;

    .line 195
    .line 196
    iget-object v3, v0, Lb0/E;->p:LU/Q;

    .line 197
    .line 198
    invoke-virtual {v1, v2, v3}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v11}, Lr0/B;->b()Z

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    if-eqz v1, :cond_9

    .line 206
    .line 207
    iget-object v1, v0, Lb0/E;->p:LU/Q;

    .line 208
    .line 209
    iget v2, v11, Lr0/B;->b:I

    .line 210
    .line 211
    iget v3, v11, Lr0/B;->c:I

    .line 212
    .line 213
    invoke-virtual {v1, v2, v3}, LU/Q;->a(II)J

    .line 214
    .line 215
    .line 216
    move-result-wide v1

    .line 217
    :goto_4
    move-object v10, v11

    .line 218
    goto :goto_5

    .line 219
    :cond_9
    iget-object v1, v0, Lb0/E;->p:LU/Q;

    .line 220
    .line 221
    iget-wide v1, v1, LU/Q;->d:J

    .line 222
    .line 223
    goto :goto_4

    .line 224
    :goto_5
    iget-wide v11, v9, Lb0/e0;->s:J

    .line 225
    .line 226
    iget-wide v13, v9, Lb0/e0;->s:J

    .line 227
    .line 228
    iget-wide v3, v9, Lb0/e0;->d:J

    .line 229
    .line 230
    iget-wide v5, v9, Lb0/e0;->s:J

    .line 231
    .line 232
    sub-long v17, v1, v5

    .line 233
    .line 234
    iget-object v5, v9, Lb0/e0;->h:Lr0/k0;

    .line 235
    .line 236
    iget-object v6, v9, Lb0/e0;->i:Lu0/v;

    .line 237
    .line 238
    iget-object v7, v9, Lb0/e0;->j:Ljava/util/List;

    .line 239
    .line 240
    move-wide v15, v3

    .line 241
    move-object/from16 v19, v5

    .line 242
    .line 243
    move-object/from16 v20, v6

    .line 244
    .line 245
    move-object/from16 v21, v7

    .line 246
    .line 247
    invoke-virtual/range {v9 .. v21}, Lb0/e0;->d(Lr0/B;JJJJLr0/k0;Lu0/v;Ljava/util/List;)Lb0/e0;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    invoke-virtual {v3, v10}, Lb0/e0;->c(Lr0/B;)Lb0/e0;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    iput-wide v1, v3, Lb0/e0;->q:J

    .line 256
    .line 257
    return-object v3

    .line 258
    :cond_a
    move-object v10, v11

    .line 259
    invoke-virtual {v10}, Lr0/B;->b()Z

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    xor-int/2addr v1, v5

    .line 264
    invoke-static {v1}, La/a;->u(Z)V

    .line 265
    .line 266
    .line 267
    iget-wide v1, v9, Lb0/e0;->r:J

    .line 268
    .line 269
    sub-long v3, v12, v7

    .line 270
    .line 271
    sub-long/2addr v1, v3

    .line 272
    const-wide/16 v3, 0x0

    .line 273
    .line 274
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 275
    .line 276
    .line 277
    move-result-wide v17

    .line 278
    iget-wide v1, v9, Lb0/e0;->q:J

    .line 279
    .line 280
    iget-object v3, v9, Lb0/e0;->k:Lr0/B;

    .line 281
    .line 282
    iget-object v4, v9, Lb0/e0;->b:Lr0/B;

    .line 283
    .line 284
    invoke-virtual {v3, v4}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v3

    .line 288
    if-eqz v3, :cond_b

    .line 289
    .line 290
    add-long v1, v12, v17

    .line 291
    .line 292
    :cond_b
    iget-object v3, v9, Lb0/e0;->h:Lr0/k0;

    .line 293
    .line 294
    iget-object v4, v9, Lb0/e0;->i:Lu0/v;

    .line 295
    .line 296
    iget-object v5, v9, Lb0/e0;->j:Ljava/util/List;

    .line 297
    .line 298
    move-wide v11, v12

    .line 299
    move-wide v13, v11

    .line 300
    move-wide v15, v11

    .line 301
    move-object/from16 v19, v3

    .line 302
    .line 303
    move-object/from16 v20, v4

    .line 304
    .line 305
    move-object/from16 v21, v5

    .line 306
    .line 307
    invoke-virtual/range {v9 .. v21}, Lb0/e0;->d(Lr0/B;JJJJLr0/k0;Lu0/v;Ljava/util/List;)Lb0/e0;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    iput-wide v1, v3, Lb0/e0;->q:J

    .line 312
    .line 313
    return-object v3

    .line 314
    :goto_6
    invoke-virtual {v10}, Lr0/B;->b()Z

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    xor-int/2addr v2, v5

    .line 319
    invoke-static {v2}, La/a;->u(Z)V

    .line 320
    .line 321
    .line 322
    if-nez v1, :cond_c

    .line 323
    .line 324
    sget-object v2, Lr0/k0;->d:Lr0/k0;

    .line 325
    .line 326
    :goto_7
    move-object/from16 v19, v2

    .line 327
    .line 328
    goto :goto_8

    .line 329
    :cond_c
    iget-object v2, v9, Lb0/e0;->h:Lr0/k0;

    .line 330
    .line 331
    goto :goto_7

    .line 332
    :goto_8
    if-nez v1, :cond_d

    .line 333
    .line 334
    iget-object v2, v0, Lb0/E;->c:Lu0/v;

    .line 335
    .line 336
    :goto_9
    move-object/from16 v20, v2

    .line 337
    .line 338
    goto :goto_a

    .line 339
    :cond_d
    iget-object v2, v9, Lb0/e0;->i:Lu0/v;

    .line 340
    .line 341
    goto :goto_9

    .line 342
    :goto_a
    if-nez v1, :cond_e

    .line 343
    .line 344
    sget-object v1, Lv2/I;->l:Lv2/G;

    .line 345
    .line 346
    sget-object v1, Lv2/a0;->o:Lv2/a0;

    .line 347
    .line 348
    :goto_b
    move-object/from16 v21, v1

    .line 349
    .line 350
    goto :goto_c

    .line 351
    :cond_e
    iget-object v1, v9, Lb0/e0;->j:Ljava/util/List;

    .line 352
    .line 353
    goto :goto_b

    .line 354
    :goto_c
    const-wide/16 v17, 0x0

    .line 355
    .line 356
    move-wide v13, v11

    .line 357
    move-wide v15, v11

    .line 358
    invoke-virtual/range {v9 .. v21}, Lb0/e0;->d(Lr0/B;JJJJLr0/k0;Lu0/v;Ljava/util/List;)Lb0/e0;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    invoke-virtual {v1, v10}, Lb0/e0;->c(Lr0/B;)Lb0/e0;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    iput-wide v11, v1, Lb0/e0;->q:J

    .line 367
    .line 368
    return-object v1
.end method

.method public final B(LU/T;IJ)Landroid/util/Pair;
    .locals 6

    .line 1
    invoke-virtual {p1}, LU/T;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iput p2, p0, Lb0/E;->j0:I

    .line 10
    .line 11
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    cmp-long p1, p3, p1

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    move-wide p3, v1

    .line 21
    :cond_0
    iput-wide p3, p0, Lb0/E;->k0:J

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    return-object p1

    .line 25
    :cond_1
    const/4 v0, -0x1

    .line 26
    if-eq p2, v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {p1}, LU/T;->o()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-lt p2, v0, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    :goto_0
    move v3, p2

    .line 36
    goto :goto_2

    .line 37
    :cond_3
    :goto_1
    const/4 p2, 0x0

    .line 38
    invoke-virtual {p1, p2}, LU/T;->a(Z)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    iget-object p3, p0, LF0/e;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p3, LU/S;

    .line 45
    .line 46
    invoke-virtual {p1, p2, p3, v1, v2}, LU/T;->m(ILU/S;J)LU/S;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    iget-wide p3, p3, LU/S;->l:J

    .line 51
    .line 52
    invoke-static {p3, p4}, LX/G;->Z(J)J

    .line 53
    .line 54
    .line 55
    move-result-wide p3

    .line 56
    goto :goto_0

    .line 57
    :goto_2
    iget-object p2, p0, LF0/e;->b:Ljava/lang/Object;

    .line 58
    .line 59
    move-object v1, p2

    .line 60
    check-cast v1, LU/S;

    .line 61
    .line 62
    iget-object v2, p0, Lb0/E;->p:LU/Q;

    .line 63
    .line 64
    invoke-static {p3, p4}, LX/G;->M(J)J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    move-object v0, p1

    .line 69
    invoke-virtual/range {v0 .. v5}, LU/T;->i(LU/S;LU/Q;IJ)Landroid/util/Pair;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1
.end method

.method public final C(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/E;->Y:LX/t;

    .line 2
    .line 3
    iget v1, v0, LX/t;->a:I

    .line 4
    .line 5
    if-ne p1, v1, :cond_1

    .line 6
    .line 7
    iget v0, v0, LX/t;->b:I

    .line 8
    .line 9
    if-eq p2, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    new-instance v0, LX/t;

    .line 14
    .line 15
    invoke-direct {v0, p1, p2}, LX/t;-><init>(II)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lb0/E;->Y:LX/t;

    .line 19
    .line 20
    new-instance v0, Lb0/r;

    .line 21
    .line 22
    invoke-direct {v0, p1, p2}, Lb0/r;-><init>(II)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lb0/E;->n:LX/n;

    .line 26
    .line 27
    const/16 v2, 0x18

    .line 28
    .line 29
    invoke-virtual {v1, v2, v0}, LX/n;->e(ILX/k;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, LX/t;

    .line 33
    .line 34
    invoke-direct {v0, p1, p2}, LX/t;-><init>(II)V

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x2

    .line 38
    const/16 p2, 0xe

    .line 39
    .line 40
    invoke-virtual {p0, p1, p2, v0}, Lb0/E;->F(IILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final D()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 5
    .line 6
    iget v1, v0, Lb0/e0;->e:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lb0/e0;->f(Lb0/j;)Lb0/e0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, v0, Lb0/e0;->a:LU/T;

    .line 18
    .line 19
    invoke-virtual {v1}, LU/T;->p()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v1, 0x2

    .line 28
    :goto_0
    invoke-static {v0, v1}, Lb0/E;->z(Lb0/e0;I)Lb0/e0;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    iget v0, p0, Lb0/E;->J:I

    .line 33
    .line 34
    add-int/2addr v0, v2

    .line 35
    iput v0, p0, Lb0/E;->J:I

    .line 36
    .line 37
    iget-object v0, p0, Lb0/E;->m:Lb0/L;

    .line 38
    .line 39
    iget-object v0, v0, Lb0/L;->r:LX/D;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {}, LX/D;->b()LX/C;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget-object v0, v0, LX/D;->a:Landroid/os/Handler;

    .line 49
    .line 50
    const/16 v2, 0x1d

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, v1, LX/C;->a:Landroid/os/Message;

    .line 57
    .line 58
    invoke-virtual {v1}, LX/C;->b()V

    .line 59
    .line 60
    .line 61
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    const/4 v10, -0x1

    .line 67
    const/4 v5, 0x1

    .line 68
    const/4 v6, 0x0

    .line 69
    const/4 v7, 0x5

    .line 70
    move-object v3, p0

    .line 71
    invoke-virtual/range {v3 .. v10}, Lb0/E;->L(Lb0/e0;IZIJI)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final E()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb0/E;->V:Landroid/view/SurfaceHolder;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lb0/E;->x:Lb0/z;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Landroid/view/SurfaceHolder;->removeCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lb0/E;->V:Landroid/view/SurfaceHolder;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final F(IILjava/lang/Object;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lb0/E;->h:[Lb0/a;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    iget-object v5, p0, Lb0/E;->m:Lb0/L;

    .line 7
    .line 8
    const/4 v10, -0x1

    .line 9
    if-ge v3, v1, :cond_3

    .line 10
    .line 11
    aget-object v6, v0, v3

    .line 12
    .line 13
    if-eq p1, v10, :cond_0

    .line 14
    .line 15
    iget v4, v6, Lb0/a;->l:I

    .line 16
    .line 17
    if-ne v4, p1, :cond_2

    .line 18
    .line 19
    :cond_0
    iget-object v4, p0, Lb0/E;->i0:Lb0/e0;

    .line 20
    .line 21
    invoke-virtual {p0, v4}, Lb0/E;->t(Lb0/e0;)I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    move v7, v4

    .line 26
    new-instance v4, Lb0/i0;

    .line 27
    .line 28
    iget-object v8, p0, Lb0/E;->i0:Lb0/e0;

    .line 29
    .line 30
    iget-object v8, v8, Lb0/e0;->a:LU/T;

    .line 31
    .line 32
    if-ne v7, v10, :cond_1

    .line 33
    .line 34
    move v7, v2

    .line 35
    :cond_1
    iget-object v9, v5, Lb0/L;->t:Landroid/os/Looper;

    .line 36
    .line 37
    move-object v11, v8

    .line 38
    move v8, v7

    .line 39
    move-object v7, v11

    .line 40
    invoke-direct/range {v4 .. v9}, Lb0/i0;-><init>(Lb0/g0;Lb0/h0;LU/T;ILandroid/os/Looper;)V

    .line 41
    .line 42
    .line 43
    iget-boolean v5, v4, Lb0/i0;->f:Z

    .line 44
    .line 45
    xor-int/lit8 v5, v5, 0x1

    .line 46
    .line 47
    invoke-static {v5}, La/a;->u(Z)V

    .line 48
    .line 49
    .line 50
    iput p2, v4, Lb0/i0;->c:I

    .line 51
    .line 52
    iget-boolean v5, v4, Lb0/i0;->f:Z

    .line 53
    .line 54
    xor-int/lit8 v5, v5, 0x1

    .line 55
    .line 56
    invoke-static {v5}, La/a;->u(Z)V

    .line 57
    .line 58
    .line 59
    iput-object p3, v4, Lb0/i0;->d:Ljava/lang/Object;

    .line 60
    .line 61
    invoke-virtual {v4}, Lb0/i0;->b()V

    .line 62
    .line 63
    .line 64
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    iget-object v0, p0, Lb0/E;->i:[Lb0/a;

    .line 68
    .line 69
    array-length v1, v0

    .line 70
    move v3, v2

    .line 71
    :goto_1
    if-ge v3, v1, :cond_7

    .line 72
    .line 73
    aget-object v6, v0, v3

    .line 74
    .line 75
    if-eqz v6, :cond_6

    .line 76
    .line 77
    if-eq p1, v10, :cond_4

    .line 78
    .line 79
    iget v4, v6, Lb0/a;->l:I

    .line 80
    .line 81
    if-ne v4, p1, :cond_6

    .line 82
    .line 83
    :cond_4
    iget-object v4, p0, Lb0/E;->i0:Lb0/e0;

    .line 84
    .line 85
    invoke-virtual {p0, v4}, Lb0/E;->t(Lb0/e0;)I

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    move v7, v4

    .line 90
    new-instance v4, Lb0/i0;

    .line 91
    .line 92
    iget-object v8, p0, Lb0/E;->i0:Lb0/e0;

    .line 93
    .line 94
    iget-object v8, v8, Lb0/e0;->a:LU/T;

    .line 95
    .line 96
    if-ne v7, v10, :cond_5

    .line 97
    .line 98
    move v7, v2

    .line 99
    :cond_5
    iget-object v9, v5, Lb0/L;->t:Landroid/os/Looper;

    .line 100
    .line 101
    move-object v11, v8

    .line 102
    move v8, v7

    .line 103
    move-object v7, v11

    .line 104
    invoke-direct/range {v4 .. v9}, Lb0/i0;-><init>(Lb0/g0;Lb0/h0;LU/T;ILandroid/os/Looper;)V

    .line 105
    .line 106
    .line 107
    iget-boolean v6, v4, Lb0/i0;->f:Z

    .line 108
    .line 109
    xor-int/lit8 v6, v6, 0x1

    .line 110
    .line 111
    invoke-static {v6}, La/a;->u(Z)V

    .line 112
    .line 113
    .line 114
    iput p2, v4, Lb0/i0;->c:I

    .line 115
    .line 116
    iget-boolean v6, v4, Lb0/i0;->f:Z

    .line 117
    .line 118
    xor-int/lit8 v6, v6, 0x1

    .line 119
    .line 120
    invoke-static {v6}, La/a;->u(Z)V

    .line 121
    .line 122
    .line 123
    iput-object p3, v4, Lb0/i0;->d:Ljava/lang/Object;

    .line 124
    .line 125
    invoke-virtual {v4}, Lb0/i0;->b()V

    .line 126
    .line 127
    .line 128
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_7
    return-void
.end method

.method public final G(Landroid/view/Surface;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lb0/E;->T:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    if-eq v0, p1, :cond_0

    .line 7
    .line 8
    move v0, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-wide v4, p0, Lb0/E;->C:J

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide v4, v2

    .line 22
    :goto_1
    iget-object v6, p0, Lb0/E;->m:Lb0/L;

    .line 23
    .line 24
    iget-boolean v7, v6, Lb0/L;->T:Z

    .line 25
    .line 26
    if-nez v7, :cond_3

    .line 27
    .line 28
    iget-object v7, v6, Lb0/L;->t:Landroid/os/Looper;

    .line 29
    .line 30
    invoke-virtual {v7}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    invoke-virtual {v7}, Ljava/lang/Thread;->isAlive()Z

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    if-nez v7, :cond_2

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    new-instance v7, LX/f;

    .line 42
    .line 43
    iget-object v8, v6, Lb0/L;->z:LX/B;

    .line 44
    .line 45
    invoke-direct {v7, v8}, LX/f;-><init>(LX/B;)V

    .line 46
    .line 47
    .line 48
    iget-object v6, v6, Lb0/L;->r:LX/D;

    .line 49
    .line 50
    new-instance v8, Landroid/util/Pair;

    .line 51
    .line 52
    invoke-direct {v8, p1, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    const/16 v9, 0x1e

    .line 56
    .line 57
    invoke-virtual {v6, v9, v8}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v6}, LX/C;->b()V

    .line 62
    .line 63
    .line 64
    cmp-long v2, v4, v2

    .line 65
    .line 66
    if-eqz v2, :cond_3

    .line 67
    .line 68
    invoke-virtual {v7, v4, v5}, LX/f;->b(J)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    :cond_3
    :goto_2
    if-eqz v0, :cond_4

    .line 73
    .line 74
    iget-object v0, p0, Lb0/E;->T:Ljava/lang/Object;

    .line 75
    .line 76
    iget-object v2, p0, Lb0/E;->U:Landroid/view/Surface;

    .line 77
    .line 78
    if-ne v0, v2, :cond_4

    .line 79
    .line 80
    invoke-virtual {v2}, Landroid/view/Surface;->release()V

    .line 81
    .line 82
    .line 83
    const/4 v0, 0x0

    .line 84
    iput-object v0, p0, Lb0/E;->U:Landroid/view/Surface;

    .line 85
    .line 86
    :cond_4
    iput-object p1, p0, Lb0/E;->T:Ljava/lang/Object;

    .line 87
    .line 88
    if-nez v1, :cond_5

    .line 89
    .line 90
    new-instance p1, LQ1/a;

    .line 91
    .line 92
    const-string v0, "Detaching surface timed out."

    .line 93
    .line 94
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v0, Lb0/j;

    .line 98
    .line 99
    const/4 v1, 0x2

    .line 100
    const/16 v2, 0x3eb

    .line 101
    .line 102
    invoke-direct {v0, v1, p1, v2}, Lb0/j;-><init>(ILjava/lang/Exception;I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v0}, Lb0/E;->I(Lb0/j;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    return-void
.end method

.method public final H(Landroid/view/Surface;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lb0/E;->E()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lb0/E;->G(Landroid/view/Surface;)V

    .line 8
    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, -0x1

    .line 15
    :goto_0
    invoke-virtual {p0, p1, p1}, Lb0/E;->C(II)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final I(Lb0/j;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 2
    .line 3
    iget-object v1, v0, Lb0/e0;->b:Lr0/B;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lb0/e0;->c(Lr0/B;)Lb0/e0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-wide v1, v0, Lb0/e0;->s:J

    .line 10
    .line 11
    iput-wide v1, v0, Lb0/e0;->q:J

    .line 12
    .line 13
    const-wide/16 v1, 0x0

    .line 14
    .line 15
    iput-wide v1, v0, Lb0/e0;->r:J

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-static {v0, v1}, Lb0/E;->z(Lb0/e0;I)Lb0/e0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lb0/e0;->f(Lb0/j;)Lb0/e0;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    iget p1, p0, Lb0/E;->J:I

    .line 27
    .line 28
    add-int/2addr p1, v1

    .line 29
    iput p1, p0, Lb0/E;->J:I

    .line 30
    .line 31
    iget-object p1, p0, Lb0/E;->m:Lb0/L;

    .line 32
    .line 33
    iget-object p1, p1, Lb0/L;->r:LX/D;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-static {}, LX/D;->b()LX/C;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object p1, p1, LX/D;->a:Landroid/os/Handler;

    .line 43
    .line 44
    const/4 v1, 0x6

    .line 45
    invoke-virtual {p1, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, v0, LX/C;->a:Landroid/os/Message;

    .line 50
    .line 51
    invoke-virtual {v0}, LX/C;->b()V

    .line 52
    .line 53
    .line 54
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    const/4 v9, -0x1

    .line 60
    const/4 v4, 0x0

    .line 61
    const/4 v5, 0x0

    .line 62
    const/4 v6, 0x5

    .line 63
    move-object v2, p0

    .line 64
    invoke-virtual/range {v2 .. v9}, Lb0/E;->L(Lb0/e0;IZIJI)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final J()V
    .locals 15

    .line 1
    iget-object v0, p0, Lb0/E;->Q:LU/K;

    .line 2
    .line 3
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lb0/E;->g:Lb0/E;

    .line 6
    .line 7
    invoke-virtual {v1}, Lb0/E;->y()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-object v3, v1, LF0/e;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, LU/S;

    .line 14
    .line 15
    invoke-virtual {v1}, Lb0/E;->s()LU/T;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v4}, LU/T;->p()Z

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    const-wide/16 v6, 0x0

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v9, 0x1

    .line 27
    if-nez v5, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Lb0/E;->o()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    invoke-virtual {v4, v5, v3, v6, v7}, LU/T;->m(ILU/S;J)LU/S;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    iget-boolean v4, v4, LU/S;->h:Z

    .line 38
    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    move v4, v9

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move v4, v8

    .line 44
    :goto_0
    invoke-virtual {v1}, Lb0/E;->s()LU/T;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5}, LU/T;->p()Z

    .line 49
    .line 50
    .line 51
    move-result v10

    .line 52
    const/4 v11, -0x1

    .line 53
    if-eqz v10, :cond_1

    .line 54
    .line 55
    move v5, v11

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    invoke-virtual {v1}, Lb0/E;->o()I

    .line 58
    .line 59
    .line 60
    move-result v10

    .line 61
    invoke-virtual {v1}, Lb0/E;->N()V

    .line 62
    .line 63
    .line 64
    iget v12, v1, Lb0/E;->I:I

    .line 65
    .line 66
    if-ne v12, v9, :cond_2

    .line 67
    .line 68
    move v12, v8

    .line 69
    :cond_2
    invoke-virtual {v1}, Lb0/E;->N()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v5, v10, v12}, LU/T;->k(II)I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    :goto_1
    if-eq v5, v11, :cond_3

    .line 77
    .line 78
    move v5, v9

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    move v5, v8

    .line 81
    :goto_2
    invoke-virtual {v1}, Lb0/E;->s()LU/T;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    invoke-virtual {v10}, LU/T;->p()Z

    .line 86
    .line 87
    .line 88
    move-result v12

    .line 89
    if-eqz v12, :cond_4

    .line 90
    .line 91
    move v10, v11

    .line 92
    goto :goto_3

    .line 93
    :cond_4
    invoke-virtual {v1}, Lb0/E;->o()I

    .line 94
    .line 95
    .line 96
    move-result v12

    .line 97
    invoke-virtual {v1}, Lb0/E;->N()V

    .line 98
    .line 99
    .line 100
    iget v13, v1, Lb0/E;->I:I

    .line 101
    .line 102
    if-ne v13, v9, :cond_5

    .line 103
    .line 104
    move v13, v8

    .line 105
    :cond_5
    invoke-virtual {v1}, Lb0/E;->N()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v10, v12, v13, v8}, LU/T;->e(IIZ)I

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    :goto_3
    if-eq v10, v11, :cond_6

    .line 113
    .line 114
    move v10, v9

    .line 115
    goto :goto_4

    .line 116
    :cond_6
    move v10, v8

    .line 117
    :goto_4
    invoke-virtual {v1}, Lb0/E;->s()LU/T;

    .line 118
    .line 119
    .line 120
    move-result-object v11

    .line 121
    invoke-virtual {v11}, LU/T;->p()Z

    .line 122
    .line 123
    .line 124
    move-result v12

    .line 125
    if-nez v12, :cond_7

    .line 126
    .line 127
    invoke-virtual {v1}, Lb0/E;->o()I

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    invoke-virtual {v11, v12, v3, v6, v7}, LU/T;->m(ILU/S;J)LU/S;

    .line 132
    .line 133
    .line 134
    move-result-object v11

    .line 135
    invoke-virtual {v11}, LU/S;->a()Z

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-eqz v11, :cond_7

    .line 140
    .line 141
    move v11, v9

    .line 142
    goto :goto_5

    .line 143
    :cond_7
    move v11, v8

    .line 144
    :goto_5
    invoke-virtual {v1}, Lb0/E;->s()LU/T;

    .line 145
    .line 146
    .line 147
    move-result-object v12

    .line 148
    invoke-virtual {v12}, LU/T;->p()Z

    .line 149
    .line 150
    .line 151
    move-result v13

    .line 152
    if-nez v13, :cond_8

    .line 153
    .line 154
    invoke-virtual {v1}, Lb0/E;->o()I

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    invoke-virtual {v12, v13, v3, v6, v7}, LU/T;->m(ILU/S;J)LU/S;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    iget-boolean v3, v3, LU/S;->i:Z

    .line 163
    .line 164
    if-eqz v3, :cond_8

    .line 165
    .line 166
    move v3, v9

    .line 167
    goto :goto_6

    .line 168
    :cond_8
    move v3, v8

    .line 169
    :goto_6
    invoke-virtual {v1}, Lb0/E;->s()LU/T;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {v1}, LU/T;->p()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    new-instance v6, LC1/l;

    .line 178
    .line 179
    const/16 v7, 0x14

    .line 180
    .line 181
    invoke-direct {v6, v7}, LC1/l;-><init>(I)V

    .line 182
    .line 183
    .line 184
    iget-object v7, v6, LC1/l;->l:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v7, LU/m;

    .line 187
    .line 188
    iget-object v12, p0, Lb0/E;->d:LU/K;

    .line 189
    .line 190
    iget-object v12, v12, LU/K;->a:LU/n;

    .line 191
    .line 192
    iget-object v12, v12, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 193
    .line 194
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    move v13, v8

    .line 198
    :goto_7
    invoke-virtual {v12}, Landroid/util/SparseBooleanArray;->size()I

    .line 199
    .line 200
    .line 201
    move-result v14

    .line 202
    if-ge v13, v14, :cond_9

    .line 203
    .line 204
    invoke-virtual {v12}, Landroid/util/SparseBooleanArray;->size()I

    .line 205
    .line 206
    .line 207
    move-result v14

    .line 208
    invoke-static {v13, v14}, La/a;->o(II)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v12, v13}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 212
    .line 213
    .line 214
    move-result v14

    .line 215
    invoke-virtual {v7, v14}, LU/m;->a(I)V

    .line 216
    .line 217
    .line 218
    add-int/lit8 v13, v13, 0x1

    .line 219
    .line 220
    goto :goto_7

    .line 221
    :cond_9
    xor-int/lit8 v12, v2, 0x1

    .line 222
    .line 223
    const/4 v13, 0x4

    .line 224
    invoke-virtual {v6, v13, v12}, LC1/l;->h(IZ)V

    .line 225
    .line 226
    .line 227
    if-eqz v4, :cond_a

    .line 228
    .line 229
    if-nez v2, :cond_a

    .line 230
    .line 231
    move v13, v9

    .line 232
    goto :goto_8

    .line 233
    :cond_a
    move v13, v8

    .line 234
    :goto_8
    const/4 v14, 0x5

    .line 235
    invoke-virtual {v6, v14, v13}, LC1/l;->h(IZ)V

    .line 236
    .line 237
    .line 238
    if-eqz v5, :cond_b

    .line 239
    .line 240
    if-nez v2, :cond_b

    .line 241
    .line 242
    move v13, v9

    .line 243
    goto :goto_9

    .line 244
    :cond_b
    move v13, v8

    .line 245
    :goto_9
    const/4 v14, 0x6

    .line 246
    invoke-virtual {v6, v14, v13}, LC1/l;->h(IZ)V

    .line 247
    .line 248
    .line 249
    if-nez v1, :cond_d

    .line 250
    .line 251
    if-nez v5, :cond_c

    .line 252
    .line 253
    if-eqz v11, :cond_c

    .line 254
    .line 255
    if-eqz v4, :cond_d

    .line 256
    .line 257
    :cond_c
    if-nez v2, :cond_d

    .line 258
    .line 259
    move v5, v9

    .line 260
    goto :goto_a

    .line 261
    :cond_d
    move v5, v8

    .line 262
    :goto_a
    const/4 v13, 0x7

    .line 263
    invoke-virtual {v6, v13, v5}, LC1/l;->h(IZ)V

    .line 264
    .line 265
    .line 266
    if-eqz v10, :cond_e

    .line 267
    .line 268
    if-nez v2, :cond_e

    .line 269
    .line 270
    move v5, v9

    .line 271
    goto :goto_b

    .line 272
    :cond_e
    move v5, v8

    .line 273
    :goto_b
    const/16 v13, 0x8

    .line 274
    .line 275
    invoke-virtual {v6, v13, v5}, LC1/l;->h(IZ)V

    .line 276
    .line 277
    .line 278
    if-nez v1, :cond_10

    .line 279
    .line 280
    if-nez v10, :cond_f

    .line 281
    .line 282
    if-eqz v11, :cond_10

    .line 283
    .line 284
    if-eqz v3, :cond_10

    .line 285
    .line 286
    :cond_f
    if-nez v2, :cond_10

    .line 287
    .line 288
    move v1, v9

    .line 289
    goto :goto_c

    .line 290
    :cond_10
    move v1, v8

    .line 291
    :goto_c
    const/16 v3, 0x9

    .line 292
    .line 293
    invoke-virtual {v6, v3, v1}, LC1/l;->h(IZ)V

    .line 294
    .line 295
    .line 296
    const/16 v1, 0xa

    .line 297
    .line 298
    invoke-virtual {v6, v1, v12}, LC1/l;->h(IZ)V

    .line 299
    .line 300
    .line 301
    if-eqz v4, :cond_11

    .line 302
    .line 303
    if-nez v2, :cond_11

    .line 304
    .line 305
    move v1, v9

    .line 306
    goto :goto_d

    .line 307
    :cond_11
    move v1, v8

    .line 308
    :goto_d
    const/16 v3, 0xb

    .line 309
    .line 310
    invoke-virtual {v6, v3, v1}, LC1/l;->h(IZ)V

    .line 311
    .line 312
    .line 313
    if-eqz v4, :cond_12

    .line 314
    .line 315
    if-nez v2, :cond_12

    .line 316
    .line 317
    move v8, v9

    .line 318
    :cond_12
    const/16 v1, 0xc

    .line 319
    .line 320
    invoke-virtual {v6, v1, v8}, LC1/l;->h(IZ)V

    .line 321
    .line 322
    .line 323
    new-instance v1, LU/K;

    .line 324
    .line 325
    invoke-virtual {v7}, LU/m;->b()LU/n;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    invoke-direct {v1, v2}, LU/K;-><init>(LU/n;)V

    .line 330
    .line 331
    .line 332
    iput-object v1, p0, Lb0/E;->Q:LU/K;

    .line 333
    .line 334
    invoke-virtual {v1, v0}, LU/K;->equals(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v0

    .line 338
    if-nez v0, :cond_13

    .line 339
    .line 340
    new-instance v0, Lb0/s;

    .line 341
    .line 342
    invoke-direct {v0, p0}, Lb0/s;-><init>(Lb0/E;)V

    .line 343
    .line 344
    .line 345
    iget-object v1, p0, Lb0/E;->n:LX/n;

    .line 346
    .line 347
    const/16 v2, 0xd

    .line 348
    .line 349
    invoke-virtual {v1, v2, v0}, LX/n;->c(ILX/k;)V

    .line 350
    .line 351
    .line 352
    :cond_13
    return-void
.end method

.method public final K(IZ)V
    .locals 12

    .line 1
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 2
    .line 3
    iget v1, v0, Lb0/e0;->n:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    move v3, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v3, 0x0

    .line 13
    :goto_0
    iget-boolean v4, v0, Lb0/e0;->l:Z

    .line 14
    .line 15
    if-ne v4, p2, :cond_1

    .line 16
    .line 17
    if-ne v1, v3, :cond_1

    .line 18
    .line 19
    iget v1, v0, Lb0/e0;->m:I

    .line 20
    .line 21
    if-ne v1, p1, :cond_1

    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    iget v1, p0, Lb0/E;->J:I

    .line 25
    .line 26
    add-int/2addr v1, v2

    .line 27
    iput v1, p0, Lb0/E;->J:I

    .line 28
    .line 29
    iget-boolean v1, v0, Lb0/e0;->p:Z

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0}, Lb0/e0;->a()Lb0/e0;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :cond_2
    invoke-virtual {v0, p1, v3, p2}, Lb0/e0;->e(IIZ)Lb0/e0;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    shl-int/lit8 v0, v3, 0x4

    .line 42
    .line 43
    or-int/2addr p1, v0

    .line 44
    iget-object v0, p0, Lb0/E;->m:Lb0/L;

    .line 45
    .line 46
    iget-object v0, v0, Lb0/L;->r:LX/D;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    invoke-static {}, LX/D;->b()LX/C;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iget-object v0, v0, LX/D;->a:Landroid/os/Handler;

    .line 56
    .line 57
    invoke-virtual {v0, v2, p2, p1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, v1, LX/C;->a:Landroid/os/Message;

    .line 62
    .line 63
    invoke-virtual {v1}, LX/C;->b()V

    .line 64
    .line 65
    .line 66
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    const/4 v11, -0x1

    .line 72
    const/4 v6, 0x0

    .line 73
    const/4 v7, 0x0

    .line 74
    const/4 v8, 0x5

    .line 75
    move-object v4, p0

    .line 76
    invoke-virtual/range {v4 .. v11}, Lb0/E;->L(Lb0/e0;IZIJI)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final L(Lb0/e0;IZIJI)V
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    iget-object v3, v0, Lb0/E;->i0:Lb0/e0;

    .line 8
    .line 9
    iput-object v1, v0, Lb0/E;->i0:Lb0/e0;

    .line 10
    .line 11
    iget-object v4, v3, Lb0/e0;->a:LU/T;

    .line 12
    .line 13
    iget-object v5, v1, Lb0/e0;->a:LU/T;

    .line 14
    .line 15
    invoke-virtual {v4, v5}, LU/T;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    iget-object v5, v0, LF0/e;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v5, LU/S;

    .line 22
    .line 23
    iget-object v6, v0, Lb0/E;->p:LU/Q;

    .line 24
    .line 25
    const/4 v7, -0x1

    .line 26
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v8

    .line 30
    iget-object v9, v3, Lb0/e0;->a:LU/T;

    .line 31
    .line 32
    iget-object v10, v3, Lb0/e0;->b:Lr0/B;

    .line 33
    .line 34
    iget-object v11, v1, Lb0/e0;->a:LU/T;

    .line 35
    .line 36
    iget-object v12, v1, Lb0/e0;->b:Lr0/B;

    .line 37
    .line 38
    invoke-virtual {v11}, LU/T;->p()Z

    .line 39
    .line 40
    .line 41
    move-result v13

    .line 42
    const/16 v16, 0x0

    .line 43
    .line 44
    const-wide/16 v14, 0x0

    .line 45
    .line 46
    const/16 v17, 0x3

    .line 47
    .line 48
    if-eqz v13, :cond_0

    .line 49
    .line 50
    invoke-virtual {v9}, LU/T;->p()Z

    .line 51
    .line 52
    .line 53
    move-result v13

    .line 54
    if-eqz v13, :cond_0

    .line 55
    .line 56
    new-instance v5, Landroid/util/Pair;

    .line 57
    .line 58
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-direct {v5, v6, v8}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :cond_0
    invoke-virtual {v11}, LU/T;->p()Z

    .line 66
    .line 67
    .line 68
    move-result v13

    .line 69
    invoke-virtual {v9}, LU/T;->p()Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-eq v13, v7, :cond_1

    .line 74
    .line 75
    new-instance v5, Landroid/util/Pair;

    .line 76
    .line 77
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-direct {v5, v6, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_1
    iget-object v7, v10, Lr0/B;->a:Ljava/lang/Object;

    .line 88
    .line 89
    invoke-virtual {v9, v7, v6}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    iget v7, v7, LU/Q;->c:I

    .line 94
    .line 95
    invoke-virtual {v9, v7, v5, v14, v15}, LU/T;->m(ILU/S;J)LU/S;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    iget-object v7, v7, LU/S;->a:Ljava/lang/Object;

    .line 100
    .line 101
    iget-object v9, v12, Lr0/B;->a:Ljava/lang/Object;

    .line 102
    .line 103
    invoke-virtual {v11, v9, v6}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    iget v6, v6, LU/Q;->c:I

    .line 108
    .line 109
    invoke-virtual {v11, v6, v5, v14, v15}, LU/T;->m(ILU/S;J)LU/S;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    iget-object v5, v5, LU/S;->a:Ljava/lang/Object;

    .line 114
    .line 115
    invoke-virtual {v7, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-nez v5, :cond_5

    .line 120
    .line 121
    if-eqz p3, :cond_2

    .line 122
    .line 123
    if-nez v2, :cond_2

    .line 124
    .line 125
    const/4 v5, 0x1

    .line 126
    goto :goto_0

    .line 127
    :cond_2
    if-eqz p3, :cond_3

    .line 128
    .line 129
    const/4 v5, 0x1

    .line 130
    if-ne v2, v5, :cond_3

    .line 131
    .line 132
    const/4 v5, 0x2

    .line 133
    goto :goto_0

    .line 134
    :cond_3
    if-nez v4, :cond_4

    .line 135
    .line 136
    move/from16 v5, v17

    .line 137
    .line 138
    :goto_0
    new-instance v6, Landroid/util/Pair;

    .line 139
    .line 140
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 141
    .line 142
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    invoke-direct {v6, v7, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    move-object v5, v6

    .line 150
    goto :goto_1

    .line 151
    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 152
    .line 153
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 154
    .line 155
    .line 156
    throw v1

    .line 157
    :cond_5
    if-eqz p3, :cond_6

    .line 158
    .line 159
    if-nez v2, :cond_6

    .line 160
    .line 161
    iget-wide v5, v10, Lr0/B;->d:J

    .line 162
    .line 163
    iget-wide v9, v12, Lr0/B;->d:J

    .line 164
    .line 165
    cmp-long v5, v5, v9

    .line 166
    .line 167
    if-gez v5, :cond_6

    .line 168
    .line 169
    new-instance v5, Landroid/util/Pair;

    .line 170
    .line 171
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 172
    .line 173
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    invoke-direct {v5, v6, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_6
    new-instance v5, Landroid/util/Pair;

    .line 182
    .line 183
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 184
    .line 185
    invoke-direct {v5, v6, v8}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :goto_1
    iget-object v6, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v6, Ljava/lang/Boolean;

    .line 191
    .line 192
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 193
    .line 194
    .line 195
    move-result v6

    .line 196
    iget-object v5, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v5, Ljava/lang/Integer;

    .line 199
    .line 200
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 201
    .line 202
    .line 203
    move-result v5

    .line 204
    if-eqz v6, :cond_8

    .line 205
    .line 206
    iget-object v8, v1, Lb0/e0;->a:LU/T;

    .line 207
    .line 208
    invoke-virtual {v8}, LU/T;->p()Z

    .line 209
    .line 210
    .line 211
    move-result v8

    .line 212
    if-nez v8, :cond_7

    .line 213
    .line 214
    iget-object v8, v1, Lb0/e0;->a:LU/T;

    .line 215
    .line 216
    iget-object v9, v1, Lb0/e0;->b:Lr0/B;

    .line 217
    .line 218
    iget-object v9, v9, Lr0/B;->a:Ljava/lang/Object;

    .line 219
    .line 220
    iget-object v10, v0, Lb0/E;->p:LU/Q;

    .line 221
    .line 222
    invoke-virtual {v8, v9, v10}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    iget v8, v8, LU/Q;->c:I

    .line 227
    .line 228
    iget-object v9, v1, Lb0/e0;->a:LU/T;

    .line 229
    .line 230
    iget-object v10, v0, LF0/e;->b:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v10, LU/S;

    .line 233
    .line 234
    invoke-virtual {v9, v8, v10, v14, v15}, LU/T;->m(ILU/S;J)LU/S;

    .line 235
    .line 236
    .line 237
    move-result-object v8

    .line 238
    iget-object v8, v8, LU/S;->c:LU/A;

    .line 239
    .line 240
    goto :goto_2

    .line 241
    :cond_7
    const/4 v8, 0x0

    .line 242
    :goto_2
    sget-object v9, LU/D;->B:LU/D;

    .line 243
    .line 244
    iput-object v9, v0, Lb0/E;->h0:LU/D;

    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_8
    const/4 v8, 0x0

    .line 248
    :goto_3
    if-nez v6, :cond_9

    .line 249
    .line 250
    iget-object v9, v3, Lb0/e0;->j:Ljava/util/List;

    .line 251
    .line 252
    iget-object v10, v1, Lb0/e0;->j:Ljava/util/List;

    .line 253
    .line 254
    invoke-interface {v9, v10}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v9

    .line 258
    if-nez v9, :cond_c

    .line 259
    .line 260
    :cond_9
    iget-object v9, v0, Lb0/E;->h0:LU/D;

    .line 261
    .line 262
    invoke-virtual {v9}, LU/D;->a()LU/C;

    .line 263
    .line 264
    .line 265
    move-result-object v9

    .line 266
    iget-object v10, v1, Lb0/e0;->j:Ljava/util/List;

    .line 267
    .line 268
    move/from16 v11, v16

    .line 269
    .line 270
    :goto_4
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 271
    .line 272
    .line 273
    move-result v12

    .line 274
    if-ge v11, v12, :cond_b

    .line 275
    .line 276
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v12

    .line 280
    check-cast v12, LU/F;

    .line 281
    .line 282
    move/from16 v13, v16

    .line 283
    .line 284
    :goto_5
    iget-object v7, v12, LU/F;->a:[LU/E;

    .line 285
    .line 286
    array-length v14, v7

    .line 287
    if-ge v13, v14, :cond_a

    .line 288
    .line 289
    aget-object v7, v7, v13

    .line 290
    .line 291
    invoke-interface {v7, v9}, LU/E;->c(LU/C;)V

    .line 292
    .line 293
    .line 294
    add-int/lit8 v13, v13, 0x1

    .line 295
    .line 296
    const-wide/16 v14, 0x0

    .line 297
    .line 298
    goto :goto_5

    .line 299
    :cond_a
    add-int/lit8 v11, v11, 0x1

    .line 300
    .line 301
    const-wide/16 v14, 0x0

    .line 302
    .line 303
    goto :goto_4

    .line 304
    :cond_b
    new-instance v7, LU/D;

    .line 305
    .line 306
    invoke-direct {v7, v9}, LU/D;-><init>(LU/C;)V

    .line 307
    .line 308
    .line 309
    iput-object v7, v0, Lb0/E;->h0:LU/D;

    .line 310
    .line 311
    :cond_c
    invoke-virtual {v0}, Lb0/E;->j()LU/D;

    .line 312
    .line 313
    .line 314
    move-result-object v7

    .line 315
    iget-object v9, v0, Lb0/E;->R:LU/D;

    .line 316
    .line 317
    invoke-virtual {v7, v9}, LU/D;->equals(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v9

    .line 321
    iput-object v7, v0, Lb0/E;->R:LU/D;

    .line 322
    .line 323
    iget-boolean v7, v3, Lb0/e0;->l:Z

    .line 324
    .line 325
    iget-boolean v10, v1, Lb0/e0;->l:Z

    .line 326
    .line 327
    if-eq v7, v10, :cond_d

    .line 328
    .line 329
    const/4 v7, 0x1

    .line 330
    goto :goto_6

    .line 331
    :cond_d
    move/from16 v7, v16

    .line 332
    .line 333
    :goto_6
    iget v10, v3, Lb0/e0;->e:I

    .line 334
    .line 335
    iget v11, v1, Lb0/e0;->e:I

    .line 336
    .line 337
    if-eq v10, v11, :cond_e

    .line 338
    .line 339
    const/4 v10, 0x1

    .line 340
    goto :goto_7

    .line 341
    :cond_e
    move/from16 v10, v16

    .line 342
    .line 343
    :goto_7
    if-nez v10, :cond_f

    .line 344
    .line 345
    if-eqz v7, :cond_10

    .line 346
    .line 347
    :cond_f
    invoke-virtual {v0}, Lb0/E;->M()V

    .line 348
    .line 349
    .line 350
    :cond_10
    iget-boolean v11, v3, Lb0/e0;->g:Z

    .line 351
    .line 352
    iget-boolean v12, v1, Lb0/e0;->g:Z

    .line 353
    .line 354
    if-eq v11, v12, :cond_11

    .line 355
    .line 356
    const/4 v11, 0x1

    .line 357
    goto :goto_8

    .line 358
    :cond_11
    move/from16 v11, v16

    .line 359
    .line 360
    :goto_8
    if-nez v4, :cond_12

    .line 361
    .line 362
    iget-object v4, v0, Lb0/E;->n:LX/n;

    .line 363
    .line 364
    new-instance v12, Lb0/p;

    .line 365
    .line 366
    const/4 v13, 0x0

    .line 367
    move/from16 v14, p2

    .line 368
    .line 369
    invoke-direct {v12, v14, v13, v1}, Lb0/p;-><init>(IILjava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    move/from16 v13, v16

    .line 373
    .line 374
    invoke-virtual {v4, v13, v12}, LX/n;->c(ILX/k;)V

    .line 375
    .line 376
    .line 377
    :cond_12
    if-eqz p3, :cond_1a

    .line 378
    .line 379
    new-instance v4, LU/Q;

    .line 380
    .line 381
    invoke-direct {v4}, LU/Q;-><init>()V

    .line 382
    .line 383
    .line 384
    iget-object v12, v3, Lb0/e0;->a:LU/T;

    .line 385
    .line 386
    invoke-virtual {v12}, LU/T;->p()Z

    .line 387
    .line 388
    .line 389
    move-result v12

    .line 390
    if-nez v12, :cond_13

    .line 391
    .line 392
    iget-object v12, v3, Lb0/e0;->b:Lr0/B;

    .line 393
    .line 394
    iget-object v12, v12, Lr0/B;->a:Ljava/lang/Object;

    .line 395
    .line 396
    iget-object v13, v3, Lb0/e0;->a:LU/T;

    .line 397
    .line 398
    invoke-virtual {v13, v12, v4}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 399
    .line 400
    .line 401
    iget v13, v4, LU/Q;->c:I

    .line 402
    .line 403
    iget-object v14, v3, Lb0/e0;->a:LU/T;

    .line 404
    .line 405
    invoke-virtual {v14, v12}, LU/T;->b(Ljava/lang/Object;)I

    .line 406
    .line 407
    .line 408
    move-result v14

    .line 409
    iget-object v15, v3, Lb0/e0;->a:LU/T;

    .line 410
    .line 411
    move/from16 v16, v6

    .line 412
    .line 413
    iget-object v6, v0, LF0/e;->b:Ljava/lang/Object;

    .line 414
    .line 415
    check-cast v6, LU/S;

    .line 416
    .line 417
    move/from16 v18, v9

    .line 418
    .line 419
    move/from16 v19, v10

    .line 420
    .line 421
    const-wide/16 v9, 0x0

    .line 422
    .line 423
    invoke-virtual {v15, v13, v6, v9, v10}, LU/T;->m(ILU/S;J)LU/S;

    .line 424
    .line 425
    .line 426
    move-result-object v6

    .line 427
    iget-object v6, v6, LU/S;->a:Ljava/lang/Object;

    .line 428
    .line 429
    iget-object v9, v0, LF0/e;->b:Ljava/lang/Object;

    .line 430
    .line 431
    check-cast v9, LU/S;

    .line 432
    .line 433
    iget-object v9, v9, LU/S;->c:LU/A;

    .line 434
    .line 435
    move-object/from16 v21, v6

    .line 436
    .line 437
    move-object/from16 v23, v9

    .line 438
    .line 439
    move-object/from16 v24, v12

    .line 440
    .line 441
    move/from16 v22, v13

    .line 442
    .line 443
    move/from16 v25, v14

    .line 444
    .line 445
    goto :goto_9

    .line 446
    :cond_13
    move/from16 v16, v6

    .line 447
    .line 448
    move/from16 v18, v9

    .line 449
    .line 450
    move/from16 v19, v10

    .line 451
    .line 452
    move/from16 v22, p7

    .line 453
    .line 454
    move/from16 v25, v22

    .line 455
    .line 456
    const/16 v21, 0x0

    .line 457
    .line 458
    const/16 v23, 0x0

    .line 459
    .line 460
    const/16 v24, 0x0

    .line 461
    .line 462
    :goto_9
    if-nez v2, :cond_16

    .line 463
    .line 464
    iget-object v6, v3, Lb0/e0;->b:Lr0/B;

    .line 465
    .line 466
    invoke-virtual {v6}, Lr0/B;->b()Z

    .line 467
    .line 468
    .line 469
    move-result v6

    .line 470
    if-eqz v6, :cond_14

    .line 471
    .line 472
    iget-object v6, v3, Lb0/e0;->b:Lr0/B;

    .line 473
    .line 474
    iget v9, v6, Lr0/B;->b:I

    .line 475
    .line 476
    iget v6, v6, Lr0/B;->c:I

    .line 477
    .line 478
    invoke-virtual {v4, v9, v6}, LU/Q;->a(II)J

    .line 479
    .line 480
    .line 481
    move-result-wide v9

    .line 482
    invoke-static {v3}, Lb0/E;->x(Lb0/e0;)J

    .line 483
    .line 484
    .line 485
    move-result-wide v12

    .line 486
    goto :goto_c

    .line 487
    :cond_14
    iget-object v6, v3, Lb0/e0;->b:Lr0/B;

    .line 488
    .line 489
    iget v6, v6, Lr0/B;->e:I

    .line 490
    .line 491
    const/4 v9, -0x1

    .line 492
    if-eq v6, v9, :cond_15

    .line 493
    .line 494
    iget-object v4, v0, Lb0/E;->i0:Lb0/e0;

    .line 495
    .line 496
    invoke-static {v4}, Lb0/E;->x(Lb0/e0;)J

    .line 497
    .line 498
    .line 499
    move-result-wide v9

    .line 500
    :goto_a
    move-wide v12, v9

    .line 501
    goto :goto_c

    .line 502
    :cond_15
    iget-wide v9, v4, LU/Q;->e:J

    .line 503
    .line 504
    iget-wide v12, v4, LU/Q;->d:J

    .line 505
    .line 506
    :goto_b
    add-long/2addr v9, v12

    .line 507
    goto :goto_a

    .line 508
    :cond_16
    iget-object v6, v3, Lb0/e0;->b:Lr0/B;

    .line 509
    .line 510
    invoke-virtual {v6}, Lr0/B;->b()Z

    .line 511
    .line 512
    .line 513
    move-result v6

    .line 514
    if-eqz v6, :cond_17

    .line 515
    .line 516
    iget-wide v9, v3, Lb0/e0;->s:J

    .line 517
    .line 518
    invoke-static {v3}, Lb0/E;->x(Lb0/e0;)J

    .line 519
    .line 520
    .line 521
    move-result-wide v12

    .line 522
    goto :goto_c

    .line 523
    :cond_17
    iget-wide v9, v4, LU/Q;->e:J

    .line 524
    .line 525
    iget-wide v12, v3, Lb0/e0;->s:J

    .line 526
    .line 527
    goto :goto_b

    .line 528
    :goto_c
    new-instance v20, LU/M;

    .line 529
    .line 530
    invoke-static {v9, v10}, LX/G;->Z(J)J

    .line 531
    .line 532
    .line 533
    move-result-wide v26

    .line 534
    invoke-static {v12, v13}, LX/G;->Z(J)J

    .line 535
    .line 536
    .line 537
    move-result-wide v28

    .line 538
    iget-object v4, v3, Lb0/e0;->b:Lr0/B;

    .line 539
    .line 540
    iget v6, v4, Lr0/B;->b:I

    .line 541
    .line 542
    iget v4, v4, Lr0/B;->c:I

    .line 543
    .line 544
    move/from16 v31, v4

    .line 545
    .line 546
    move/from16 v30, v6

    .line 547
    .line 548
    invoke-direct/range {v20 .. v31}, LU/M;-><init>(Ljava/lang/Object;ILU/A;Ljava/lang/Object;IJJII)V

    .line 549
    .line 550
    .line 551
    move-object/from16 v4, v20

    .line 552
    .line 553
    iget-object v6, v0, LF0/e;->b:Ljava/lang/Object;

    .line 554
    .line 555
    check-cast v6, LU/S;

    .line 556
    .line 557
    invoke-virtual {v0}, Lb0/E;->o()I

    .line 558
    .line 559
    .line 560
    move-result v9

    .line 561
    invoke-virtual {v0}, Lb0/E;->p()I

    .line 562
    .line 563
    .line 564
    move-result v10

    .line 565
    iget-object v12, v0, Lb0/E;->i0:Lb0/e0;

    .line 566
    .line 567
    iget-object v12, v12, Lb0/e0;->a:LU/T;

    .line 568
    .line 569
    invoke-virtual {v12}, LU/T;->p()Z

    .line 570
    .line 571
    .line 572
    move-result v12

    .line 573
    if-nez v12, :cond_18

    .line 574
    .line 575
    iget-object v10, v0, Lb0/E;->i0:Lb0/e0;

    .line 576
    .line 577
    iget-object v12, v10, Lb0/e0;->b:Lr0/B;

    .line 578
    .line 579
    iget-object v12, v12, Lr0/B;->a:Ljava/lang/Object;

    .line 580
    .line 581
    iget-object v10, v10, Lb0/e0;->a:LU/T;

    .line 582
    .line 583
    iget-object v13, v0, Lb0/E;->p:LU/Q;

    .line 584
    .line 585
    invoke-virtual {v10, v12, v13}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 586
    .line 587
    .line 588
    iget-object v10, v0, Lb0/E;->i0:Lb0/e0;

    .line 589
    .line 590
    iget-object v10, v10, Lb0/e0;->a:LU/T;

    .line 591
    .line 592
    invoke-virtual {v10, v12}, LU/T;->b(Ljava/lang/Object;)I

    .line 593
    .line 594
    .line 595
    move-result v10

    .line 596
    iget-object v13, v0, Lb0/E;->i0:Lb0/e0;

    .line 597
    .line 598
    iget-object v13, v13, Lb0/e0;->a:LU/T;

    .line 599
    .line 600
    const-wide/16 v14, 0x0

    .line 601
    .line 602
    invoke-virtual {v13, v9, v6, v14, v15}, LU/T;->m(ILU/S;J)LU/S;

    .line 603
    .line 604
    .line 605
    move-result-object v13

    .line 606
    iget-object v13, v13, LU/S;->a:Ljava/lang/Object;

    .line 607
    .line 608
    iget-object v6, v6, LU/S;->c:LU/A;

    .line 609
    .line 610
    move-object/from16 v23, v6

    .line 611
    .line 612
    move-object/from16 v24, v12

    .line 613
    .line 614
    move-object/from16 v21, v13

    .line 615
    .line 616
    :goto_d
    move/from16 v25, v10

    .line 617
    .line 618
    goto :goto_e

    .line 619
    :cond_18
    const/16 v21, 0x0

    .line 620
    .line 621
    const/16 v23, 0x0

    .line 622
    .line 623
    const/16 v24, 0x0

    .line 624
    .line 625
    goto :goto_d

    .line 626
    :goto_e
    invoke-static/range {p5 .. p6}, LX/G;->Z(J)J

    .line 627
    .line 628
    .line 629
    move-result-wide v26

    .line 630
    new-instance v20, LU/M;

    .line 631
    .line 632
    iget-object v6, v0, Lb0/E;->i0:Lb0/e0;

    .line 633
    .line 634
    iget-object v6, v6, Lb0/e0;->b:Lr0/B;

    .line 635
    .line 636
    invoke-virtual {v6}, Lr0/B;->b()Z

    .line 637
    .line 638
    .line 639
    move-result v6

    .line 640
    if-eqz v6, :cond_19

    .line 641
    .line 642
    iget-object v6, v0, Lb0/E;->i0:Lb0/e0;

    .line 643
    .line 644
    invoke-static {v6}, Lb0/E;->x(Lb0/e0;)J

    .line 645
    .line 646
    .line 647
    move-result-wide v12

    .line 648
    invoke-static {v12, v13}, LX/G;->Z(J)J

    .line 649
    .line 650
    .line 651
    move-result-wide v12

    .line 652
    move-wide/from16 v28, v12

    .line 653
    .line 654
    goto :goto_f

    .line 655
    :cond_19
    move-wide/from16 v28, v26

    .line 656
    .line 657
    :goto_f
    iget-object v6, v0, Lb0/E;->i0:Lb0/e0;

    .line 658
    .line 659
    iget-object v6, v6, Lb0/e0;->b:Lr0/B;

    .line 660
    .line 661
    iget v10, v6, Lr0/B;->b:I

    .line 662
    .line 663
    iget v6, v6, Lr0/B;->c:I

    .line 664
    .line 665
    move/from16 v31, v6

    .line 666
    .line 667
    move/from16 v22, v9

    .line 668
    .line 669
    move/from16 v30, v10

    .line 670
    .line 671
    invoke-direct/range {v20 .. v31}, LU/M;-><init>(Ljava/lang/Object;ILU/A;Ljava/lang/Object;IJJII)V

    .line 672
    .line 673
    .line 674
    move-object/from16 v6, v20

    .line 675
    .line 676
    iget-object v9, v0, Lb0/E;->n:LX/n;

    .line 677
    .line 678
    new-instance v10, Lb0/v;

    .line 679
    .line 680
    invoke-direct {v10, v2, v4, v6}, Lb0/v;-><init>(ILU/M;LU/M;)V

    .line 681
    .line 682
    .line 683
    const/16 v2, 0xb

    .line 684
    .line 685
    invoke-virtual {v9, v2, v10}, LX/n;->c(ILX/k;)V

    .line 686
    .line 687
    .line 688
    goto :goto_10

    .line 689
    :cond_1a
    move/from16 v16, v6

    .line 690
    .line 691
    move/from16 v18, v9

    .line 692
    .line 693
    move/from16 v19, v10

    .line 694
    .line 695
    :goto_10
    if-eqz v16, :cond_1b

    .line 696
    .line 697
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 698
    .line 699
    new-instance v4, Lb0/p;

    .line 700
    .line 701
    const/4 v6, 0x1

    .line 702
    invoke-direct {v4, v5, v6, v8}, Lb0/p;-><init>(IILjava/lang/Object;)V

    .line 703
    .line 704
    .line 705
    const/4 v5, 0x1

    .line 706
    invoke-virtual {v2, v5, v4}, LX/n;->c(ILX/k;)V

    .line 707
    .line 708
    .line 709
    :cond_1b
    iget-object v2, v3, Lb0/e0;->f:Lb0/j;

    .line 710
    .line 711
    iget-object v4, v1, Lb0/e0;->f:Lb0/j;

    .line 712
    .line 713
    if-eq v2, v4, :cond_1c

    .line 714
    .line 715
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 716
    .line 717
    new-instance v4, Lb0/q;

    .line 718
    .line 719
    const/4 v5, 0x7

    .line 720
    invoke-direct {v4, v1, v5}, Lb0/q;-><init>(Lb0/e0;I)V

    .line 721
    .line 722
    .line 723
    const/16 v5, 0xa

    .line 724
    .line 725
    invoke-virtual {v2, v5, v4}, LX/n;->c(ILX/k;)V

    .line 726
    .line 727
    .line 728
    iget-object v2, v1, Lb0/e0;->f:Lb0/j;

    .line 729
    .line 730
    if-eqz v2, :cond_1c

    .line 731
    .line 732
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 733
    .line 734
    new-instance v4, Lb0/q;

    .line 735
    .line 736
    const/16 v6, 0x8

    .line 737
    .line 738
    invoke-direct {v4, v1, v6}, Lb0/q;-><init>(Lb0/e0;I)V

    .line 739
    .line 740
    .line 741
    invoke-virtual {v2, v5, v4}, LX/n;->c(ILX/k;)V

    .line 742
    .line 743
    .line 744
    :cond_1c
    iget-object v2, v3, Lb0/e0;->i:Lu0/v;

    .line 745
    .line 746
    iget-object v4, v1, Lb0/e0;->i:Lu0/v;

    .line 747
    .line 748
    if-eq v2, v4, :cond_1d

    .line 749
    .line 750
    iget-object v2, v0, Lb0/E;->j:Lu0/u;

    .line 751
    .line 752
    iget-object v4, v4, Lu0/v;->e:Ljava/lang/Object;

    .line 753
    .line 754
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 755
    .line 756
    .line 757
    check-cast v4, Lu0/t;

    .line 758
    .line 759
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 760
    .line 761
    new-instance v4, Lb0/q;

    .line 762
    .line 763
    const/16 v5, 0x9

    .line 764
    .line 765
    invoke-direct {v4, v1, v5}, Lb0/q;-><init>(Lb0/e0;I)V

    .line 766
    .line 767
    .line 768
    const/4 v5, 0x2

    .line 769
    invoke-virtual {v2, v5, v4}, LX/n;->c(ILX/k;)V

    .line 770
    .line 771
    .line 772
    :cond_1d
    if-nez v18, :cond_1e

    .line 773
    .line 774
    iget-object v2, v0, Lb0/E;->R:LU/D;

    .line 775
    .line 776
    iget-object v4, v0, Lb0/E;->n:LX/n;

    .line 777
    .line 778
    new-instance v5, LE0/a;

    .line 779
    .line 780
    const/16 v6, 0x9

    .line 781
    .line 782
    invoke-direct {v5, v6, v2}, LE0/a;-><init>(ILjava/lang/Object;)V

    .line 783
    .line 784
    .line 785
    const/16 v2, 0xe

    .line 786
    .line 787
    invoke-virtual {v4, v2, v5}, LX/n;->c(ILX/k;)V

    .line 788
    .line 789
    .line 790
    :cond_1e
    if-eqz v11, :cond_1f

    .line 791
    .line 792
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 793
    .line 794
    new-instance v4, Lb0/q;

    .line 795
    .line 796
    const/4 v5, 0x0

    .line 797
    invoke-direct {v4, v1, v5}, Lb0/q;-><init>(Lb0/e0;I)V

    .line 798
    .line 799
    .line 800
    move/from16 v5, v17

    .line 801
    .line 802
    invoke-virtual {v2, v5, v4}, LX/n;->c(ILX/k;)V

    .line 803
    .line 804
    .line 805
    :cond_1f
    if-nez v19, :cond_20

    .line 806
    .line 807
    if-eqz v7, :cond_21

    .line 808
    .line 809
    :cond_20
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 810
    .line 811
    new-instance v4, Lb0/q;

    .line 812
    .line 813
    const/4 v5, 0x1

    .line 814
    invoke-direct {v4, v1, v5}, Lb0/q;-><init>(Lb0/e0;I)V

    .line 815
    .line 816
    .line 817
    const/4 v9, -0x1

    .line 818
    invoke-virtual {v2, v9, v4}, LX/n;->c(ILX/k;)V

    .line 819
    .line 820
    .line 821
    :cond_21
    if-eqz v19, :cond_22

    .line 822
    .line 823
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 824
    .line 825
    new-instance v4, Lb0/q;

    .line 826
    .line 827
    const/4 v5, 0x2

    .line 828
    invoke-direct {v4, v1, v5}, Lb0/q;-><init>(Lb0/e0;I)V

    .line 829
    .line 830
    .line 831
    const/4 v5, 0x4

    .line 832
    invoke-virtual {v2, v5, v4}, LX/n;->c(ILX/k;)V

    .line 833
    .line 834
    .line 835
    :cond_22
    if-nez v7, :cond_23

    .line 836
    .line 837
    iget v2, v3, Lb0/e0;->m:I

    .line 838
    .line 839
    iget v4, v1, Lb0/e0;->m:I

    .line 840
    .line 841
    if-eq v2, v4, :cond_24

    .line 842
    .line 843
    :cond_23
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 844
    .line 845
    new-instance v4, Lb0/q;

    .line 846
    .line 847
    const/4 v5, 0x3

    .line 848
    invoke-direct {v4, v1, v5}, Lb0/q;-><init>(Lb0/e0;I)V

    .line 849
    .line 850
    .line 851
    const/4 v5, 0x5

    .line 852
    invoke-virtual {v2, v5, v4}, LX/n;->c(ILX/k;)V

    .line 853
    .line 854
    .line 855
    :cond_24
    iget v2, v3, Lb0/e0;->n:I

    .line 856
    .line 857
    iget v4, v1, Lb0/e0;->n:I

    .line 858
    .line 859
    if-eq v2, v4, :cond_25

    .line 860
    .line 861
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 862
    .line 863
    new-instance v4, Lb0/q;

    .line 864
    .line 865
    const/4 v5, 0x4

    .line 866
    invoke-direct {v4, v1, v5}, Lb0/q;-><init>(Lb0/e0;I)V

    .line 867
    .line 868
    .line 869
    const/4 v5, 0x6

    .line 870
    invoke-virtual {v2, v5, v4}, LX/n;->c(ILX/k;)V

    .line 871
    .line 872
    .line 873
    :cond_25
    invoke-virtual {v3}, Lb0/e0;->m()Z

    .line 874
    .line 875
    .line 876
    move-result v2

    .line 877
    invoke-virtual {v1}, Lb0/e0;->m()Z

    .line 878
    .line 879
    .line 880
    move-result v4

    .line 881
    if-eq v2, v4, :cond_26

    .line 882
    .line 883
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 884
    .line 885
    new-instance v4, Lb0/q;

    .line 886
    .line 887
    const/4 v5, 0x5

    .line 888
    invoke-direct {v4, v1, v5}, Lb0/q;-><init>(Lb0/e0;I)V

    .line 889
    .line 890
    .line 891
    const/4 v5, 0x7

    .line 892
    invoke-virtual {v2, v5, v4}, LX/n;->c(ILX/k;)V

    .line 893
    .line 894
    .line 895
    :cond_26
    iget-object v2, v3, Lb0/e0;->o:LU/J;

    .line 896
    .line 897
    iget-object v4, v1, Lb0/e0;->o:LU/J;

    .line 898
    .line 899
    invoke-virtual {v2, v4}, LU/J;->equals(Ljava/lang/Object;)Z

    .line 900
    .line 901
    .line 902
    move-result v2

    .line 903
    if-nez v2, :cond_27

    .line 904
    .line 905
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 906
    .line 907
    new-instance v4, Lb0/q;

    .line 908
    .line 909
    const/4 v5, 0x6

    .line 910
    invoke-direct {v4, v1, v5}, Lb0/q;-><init>(Lb0/e0;I)V

    .line 911
    .line 912
    .line 913
    const/16 v5, 0xc

    .line 914
    .line 915
    invoke-virtual {v2, v5, v4}, LX/n;->c(ILX/k;)V

    .line 916
    .line 917
    .line 918
    :cond_27
    invoke-virtual {v0}, Lb0/E;->J()V

    .line 919
    .line 920
    .line 921
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 922
    .line 923
    invoke-virtual {v2}, LX/n;->b()V

    .line 924
    .line 925
    .line 926
    iget-boolean v2, v3, Lb0/e0;->p:Z

    .line 927
    .line 928
    iget-boolean v1, v1, Lb0/e0;->p:Z

    .line 929
    .line 930
    if-eq v2, v1, :cond_28

    .line 931
    .line 932
    iget-object v1, v0, Lb0/E;->o:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 933
    .line 934
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 935
    .line 936
    .line 937
    move-result-object v1

    .line 938
    :goto_11
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 939
    .line 940
    .line 941
    move-result v2

    .line 942
    if-eqz v2, :cond_28

    .line 943
    .line 944
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 945
    .line 946
    .line 947
    move-result-object v2

    .line 948
    check-cast v2, Lb0/z;

    .line 949
    .line 950
    iget-object v2, v2, Lb0/z;->k:Lb0/E;

    .line 951
    .line 952
    invoke-virtual {v2}, Lb0/E;->M()V

    .line 953
    .line 954
    .line 955
    goto :goto_11

    .line 956
    :cond_28
    return-void
.end method

.method public final M()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lb0/E;->w()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lb0/E;->B:LR1/c;

    .line 6
    .line 7
    iget-object v2, p0, Lb0/E;->A:LR1/c;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    if-eq v0, v4, :cond_3

    .line 12
    .line 13
    const/4 v5, 0x2

    .line 14
    if-eq v0, v5, :cond_1

    .line 15
    .line 16
    const/4 v5, 0x3

    .line 17
    if-eq v0, v5, :cond_1

    .line 18
    .line 19
    const/4 v4, 0x4

    .line 20
    if-ne v0, v4, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 26
    .line 27
    .line 28
    throw v0

    .line 29
    :cond_1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 33
    .line 34
    iget-boolean v0, v0, Lb0/e0;->p:Z

    .line 35
    .line 36
    invoke-virtual {p0}, Lb0/E;->v()Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    move v3, v4

    .line 45
    :cond_2
    invoke-virtual {v2, v3}, LR1/c;->d(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lb0/E;->v()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-virtual {v1, v0}, LR1/c;->d(Z)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_3
    :goto_0
    invoke-virtual {v2, v3}, LR1/c;->d(Z)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v3}, LR1/c;->d(Z)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final N()V
    .locals 4

    .line 1
    iget-object v0, p0, Lb0/E;->e:LX/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LX/f;->a()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lb0/E;->u:Landroid/os/Looper;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eq v0, v2, :cond_2

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget-object v2, LX/G;->a:Ljava/lang/String;

    .line 35
    .line 36
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 37
    .line 38
    new-instance v2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v3, "Player is accessed on the wrong thread.\nCurrent thread: \'"

    .line 41
    .line 42
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v0, "\'\nExpected thread: \'"

    .line 49
    .line 50
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v0, "\'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread"

    .line 57
    .line 58
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-boolean v1, p0, Lb0/E;->c0:Z

    .line 66
    .line 67
    if-nez v1, :cond_1

    .line 68
    .line 69
    iget-boolean v1, p0, Lb0/E;->d0:Z

    .line 70
    .line 71
    if-eqz v1, :cond_0

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 76
    .line 77
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 78
    .line 79
    .line 80
    :goto_0
    const-string v2, "ExoPlayerImpl"

    .line 81
    .line 82
    invoke-static {v2, v0, v1}, LX/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    iput-boolean v0, p0, Lb0/E;->d0:Z

    .line 87
    .line 88
    return-void

    .line 89
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v1

    .line 95
    :cond_2
    return-void
.end method

.method public final i(JI)V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    if-ne p3, v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/4 v1, 0x1

    .line 9
    if-ltz p3, :cond_1

    .line 10
    .line 11
    move v2, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    const/4 v2, 0x0

    .line 14
    :goto_0
    invoke-static {v2}, La/a;->i(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lb0/E;->i0:Lb0/e0;

    .line 18
    .line 19
    iget-object v2, v2, Lb0/e0;->a:LU/T;

    .line 20
    .line 21
    invoke-virtual {v2}, LU/T;->p()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_2

    .line 26
    .line 27
    invoke-virtual {v2}, LU/T;->o()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-lt p3, v3, :cond_2

    .line 32
    .line 33
    :goto_1
    return-void

    .line 34
    :cond_2
    iget-object v3, p0, Lb0/E;->t:Lc0/f;

    .line 35
    .line 36
    iget-boolean v4, v3, Lc0/f;->i:Z

    .line 37
    .line 38
    if-nez v4, :cond_3

    .line 39
    .line 40
    invoke-virtual {v3}, Lc0/f;->G()Lc0/a;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    iput-boolean v1, v3, Lc0/f;->i:Z

    .line 45
    .line 46
    new-instance v5, Lc0/c;

    .line 47
    .line 48
    const/16 v6, 0x8

    .line 49
    .line 50
    invoke-direct {v5, v6}, Lc0/c;-><init>(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v4, v0, v5}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 54
    .line 55
    .line 56
    :cond_3
    iget v0, p0, Lb0/E;->J:I

    .line 57
    .line 58
    add-int/2addr v0, v1

    .line 59
    iput v0, p0, Lb0/E;->J:I

    .line 60
    .line 61
    invoke-virtual {p0}, Lb0/E;->y()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    const-string p1, "ExoPlayerImpl"

    .line 68
    .line 69
    const-string p2, "seekTo ignored because an ad is playing"

    .line 70
    .line 71
    invoke-static {p1, p2}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance p1, Lb0/I;

    .line 75
    .line 76
    iget-object p2, p0, Lb0/E;->i0:Lb0/e0;

    .line 77
    .line 78
    invoke-direct {p1, p2}, Lb0/I;-><init>(Lb0/e0;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v1}, Lb0/I;->c(I)V

    .line 82
    .line 83
    .line 84
    iget-object p2, p0, Lb0/E;->l:Lb0/s;

    .line 85
    .line 86
    iget-object p2, p2, Lb0/s;->k:Lb0/E;

    .line 87
    .line 88
    iget-object p3, p2, Lb0/E;->k:LX/D;

    .line 89
    .line 90
    new-instance v0, LG2/b;

    .line 91
    .line 92
    const/16 v1, 0x10

    .line 93
    .line 94
    invoke-direct {v0, v1, p2, p1}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p3, v0}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_4
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 102
    .line 103
    iget v1, v0, Lb0/e0;->e:I

    .line 104
    .line 105
    const/4 v3, 0x3

    .line 106
    if-eq v1, v3, :cond_5

    .line 107
    .line 108
    const/4 v4, 0x4

    .line 109
    if-ne v1, v4, :cond_6

    .line 110
    .line 111
    invoke-virtual {v2}, LU/T;->p()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_6

    .line 116
    .line 117
    :cond_5
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 118
    .line 119
    const/4 v1, 0x2

    .line 120
    invoke-virtual {v0, v1}, Lb0/e0;->h(I)Lb0/e0;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    :cond_6
    invoke-virtual {p0}, Lb0/E;->o()I

    .line 125
    .line 126
    .line 127
    move-result v11

    .line 128
    invoke-virtual {p0, v2, p3, p1, p2}, Lb0/E;->B(LU/T;IJ)Landroid/util/Pair;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {p0, v0, v2, v1}, Lb0/E;->A(Lb0/e0;LU/T;Landroid/util/Pair;)Lb0/e0;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-static {p1, p2}, LX/G;->M(J)J

    .line 137
    .line 138
    .line 139
    move-result-wide p1

    .line 140
    iget-object v0, p0, Lb0/E;->m:Lb0/L;

    .line 141
    .line 142
    iget-object v0, v0, Lb0/L;->r:LX/D;

    .line 143
    .line 144
    new-instance v1, Lb0/K;

    .line 145
    .line 146
    invoke-direct {v1, v2, p3, p1, p2}, Lb0/K;-><init>(LU/T;IJ)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v3, v1}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p1}, LX/C;->b()V

    .line 154
    .line 155
    .line 156
    const/4 v8, 0x1

    .line 157
    invoke-virtual {p0, v5}, Lb0/E;->r(Lb0/e0;)J

    .line 158
    .line 159
    .line 160
    move-result-wide v9

    .line 161
    const/4 v6, 0x0

    .line 162
    const/4 v7, 0x1

    .line 163
    move-object v4, p0

    .line 164
    invoke-virtual/range {v4 .. v11}, Lb0/E;->L(Lb0/e0;IZIJI)V

    .line 165
    .line 166
    .line 167
    return-void
.end method

.method public final j()LU/D;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lb0/E;->s()LU/T;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LU/T;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lb0/E;->h0:LU/D;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lb0/E;->o()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget-object v2, p0, LF0/e;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, LU/S;

    .line 21
    .line 22
    const-wide/16 v3, 0x0

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2, v3, v4}, LU/T;->m(ILU/S;J)LU/S;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v0, v0, LU/S;->c:LU/A;

    .line 29
    .line 30
    iget-object v1, p0, Lb0/E;->h0:LU/D;

    .line 31
    .line 32
    invoke-virtual {v1}, LU/D;->a()LU/C;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v0, v0, LU/A;->d:LU/D;

    .line 37
    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :cond_1
    iget-object v2, v0, LU/D;->A:Lv2/I;

    .line 43
    .line 44
    iget-object v3, v0, LU/D;->f:[B

    .line 45
    .line 46
    iget-object v4, v0, LU/D;->a:Ljava/lang/CharSequence;

    .line 47
    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    iput-object v4, v1, LU/C;->a:Ljava/lang/CharSequence;

    .line 51
    .line 52
    :cond_2
    iget-object v4, v0, LU/D;->b:Ljava/lang/CharSequence;

    .line 53
    .line 54
    if-eqz v4, :cond_3

    .line 55
    .line 56
    iput-object v4, v1, LU/C;->b:Ljava/lang/CharSequence;

    .line 57
    .line 58
    :cond_3
    iget-object v4, v0, LU/D;->c:Ljava/lang/CharSequence;

    .line 59
    .line 60
    if-eqz v4, :cond_4

    .line 61
    .line 62
    iput-object v4, v1, LU/C;->c:Ljava/lang/CharSequence;

    .line 63
    .line 64
    :cond_4
    iget-object v4, v0, LU/D;->d:Ljava/lang/CharSequence;

    .line 65
    .line 66
    if-eqz v4, :cond_5

    .line 67
    .line 68
    iput-object v4, v1, LU/C;->d:Ljava/lang/CharSequence;

    .line 69
    .line 70
    :cond_5
    iget-object v4, v0, LU/D;->e:Ljava/lang/CharSequence;

    .line 71
    .line 72
    if-eqz v4, :cond_6

    .line 73
    .line 74
    iput-object v4, v1, LU/C;->e:Ljava/lang/CharSequence;

    .line 75
    .line 76
    :cond_6
    if-eqz v3, :cond_8

    .line 77
    .line 78
    iget-object v4, v0, LU/D;->g:Ljava/lang/Integer;

    .line 79
    .line 80
    if-nez v3, :cond_7

    .line 81
    .line 82
    const/4 v3, 0x0

    .line 83
    goto :goto_0

    .line 84
    :cond_7
    invoke-virtual {v3}, [B->clone()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    check-cast v3, [B

    .line 89
    .line 90
    :goto_0
    iput-object v3, v1, LU/C;->f:[B

    .line 91
    .line 92
    iput-object v4, v1, LU/C;->g:Ljava/lang/Integer;

    .line 93
    .line 94
    :cond_8
    iget-object v3, v0, LU/D;->h:Ljava/lang/Integer;

    .line 95
    .line 96
    if-eqz v3, :cond_9

    .line 97
    .line 98
    iput-object v3, v1, LU/C;->h:Ljava/lang/Integer;

    .line 99
    .line 100
    :cond_9
    iget-object v3, v0, LU/D;->i:Ljava/lang/Integer;

    .line 101
    .line 102
    if-eqz v3, :cond_a

    .line 103
    .line 104
    iput-object v3, v1, LU/C;->i:Ljava/lang/Integer;

    .line 105
    .line 106
    :cond_a
    iget-object v3, v0, LU/D;->j:Ljava/lang/Integer;

    .line 107
    .line 108
    if-eqz v3, :cond_b

    .line 109
    .line 110
    iput-object v3, v1, LU/C;->j:Ljava/lang/Integer;

    .line 111
    .line 112
    :cond_b
    iget-object v3, v0, LU/D;->k:Ljava/lang/Boolean;

    .line 113
    .line 114
    if-eqz v3, :cond_c

    .line 115
    .line 116
    iput-object v3, v1, LU/C;->k:Ljava/lang/Boolean;

    .line 117
    .line 118
    :cond_c
    iget-object v3, v0, LU/D;->l:Ljava/lang/Integer;

    .line 119
    .line 120
    if-eqz v3, :cond_d

    .line 121
    .line 122
    iput-object v3, v1, LU/C;->l:Ljava/lang/Integer;

    .line 123
    .line 124
    :cond_d
    iget-object v3, v0, LU/D;->m:Ljava/lang/Integer;

    .line 125
    .line 126
    if-eqz v3, :cond_e

    .line 127
    .line 128
    iput-object v3, v1, LU/C;->l:Ljava/lang/Integer;

    .line 129
    .line 130
    :cond_e
    iget-object v3, v0, LU/D;->n:Ljava/lang/Integer;

    .line 131
    .line 132
    if-eqz v3, :cond_f

    .line 133
    .line 134
    iput-object v3, v1, LU/C;->m:Ljava/lang/Integer;

    .line 135
    .line 136
    :cond_f
    iget-object v3, v0, LU/D;->o:Ljava/lang/Integer;

    .line 137
    .line 138
    if-eqz v3, :cond_10

    .line 139
    .line 140
    iput-object v3, v1, LU/C;->n:Ljava/lang/Integer;

    .line 141
    .line 142
    :cond_10
    iget-object v3, v0, LU/D;->p:Ljava/lang/Integer;

    .line 143
    .line 144
    if-eqz v3, :cond_11

    .line 145
    .line 146
    iput-object v3, v1, LU/C;->o:Ljava/lang/Integer;

    .line 147
    .line 148
    :cond_11
    iget-object v3, v0, LU/D;->q:Ljava/lang/Integer;

    .line 149
    .line 150
    if-eqz v3, :cond_12

    .line 151
    .line 152
    iput-object v3, v1, LU/C;->p:Ljava/lang/Integer;

    .line 153
    .line 154
    :cond_12
    iget-object v3, v0, LU/D;->r:Ljava/lang/Integer;

    .line 155
    .line 156
    if-eqz v3, :cond_13

    .line 157
    .line 158
    iput-object v3, v1, LU/C;->q:Ljava/lang/Integer;

    .line 159
    .line 160
    :cond_13
    iget-object v3, v0, LU/D;->s:Ljava/lang/CharSequence;

    .line 161
    .line 162
    if-eqz v3, :cond_14

    .line 163
    .line 164
    iput-object v3, v1, LU/C;->r:Ljava/lang/CharSequence;

    .line 165
    .line 166
    :cond_14
    iget-object v3, v0, LU/D;->t:Ljava/lang/CharSequence;

    .line 167
    .line 168
    if-eqz v3, :cond_15

    .line 169
    .line 170
    iput-object v3, v1, LU/C;->s:Ljava/lang/CharSequence;

    .line 171
    .line 172
    :cond_15
    iget-object v3, v0, LU/D;->u:Ljava/lang/CharSequence;

    .line 173
    .line 174
    if-eqz v3, :cond_16

    .line 175
    .line 176
    iput-object v3, v1, LU/C;->t:Ljava/lang/CharSequence;

    .line 177
    .line 178
    :cond_16
    iget-object v3, v0, LU/D;->v:Ljava/lang/Integer;

    .line 179
    .line 180
    if-eqz v3, :cond_17

    .line 181
    .line 182
    iput-object v3, v1, LU/C;->u:Ljava/lang/Integer;

    .line 183
    .line 184
    :cond_17
    iget-object v3, v0, LU/D;->w:Ljava/lang/Integer;

    .line 185
    .line 186
    if-eqz v3, :cond_18

    .line 187
    .line 188
    iput-object v3, v1, LU/C;->v:Ljava/lang/Integer;

    .line 189
    .line 190
    :cond_18
    iget-object v3, v0, LU/D;->x:Ljava/lang/CharSequence;

    .line 191
    .line 192
    if-eqz v3, :cond_19

    .line 193
    .line 194
    iput-object v3, v1, LU/C;->w:Ljava/lang/CharSequence;

    .line 195
    .line 196
    :cond_19
    iget-object v3, v0, LU/D;->y:Ljava/lang/CharSequence;

    .line 197
    .line 198
    if-eqz v3, :cond_1a

    .line 199
    .line 200
    iput-object v3, v1, LU/C;->x:Ljava/lang/CharSequence;

    .line 201
    .line 202
    :cond_1a
    iget-object v0, v0, LU/D;->z:Ljava/lang/Integer;

    .line 203
    .line 204
    if-eqz v0, :cond_1b

    .line 205
    .line 206
    iput-object v0, v1, LU/C;->y:Ljava/lang/Integer;

    .line 207
    .line 208
    :cond_1b
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-nez v0, :cond_1c

    .line 213
    .line 214
    invoke-static {v2}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    iput-object v0, v1, LU/C;->z:Lv2/I;

    .line 219
    .line 220
    :cond_1c
    :goto_1
    new-instance v0, LU/D;

    .line 221
    .line 222
    invoke-direct {v0, v1}, LU/D;-><init>(LU/C;)V

    .line 223
    .line 224
    .line 225
    return-object v0
.end method

.method public final k()J
    .locals 5

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lb0/E;->y()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 11
    .line 12
    iget-object v1, v0, Lb0/e0;->k:Lr0/B;

    .line 13
    .line 14
    iget-object v0, v0, Lb0/e0;->b:Lr0/B;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 23
    .line 24
    iget-wide v0, v0, Lb0/e0;->q:J

    .line 25
    .line 26
    invoke-static {v0, v1}, LX/G;->Z(J)J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    return-wide v0

    .line 31
    :cond_0
    invoke-virtual {p0}, Lb0/E;->u()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    return-wide v0

    .line 36
    :cond_1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 40
    .line 41
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 42
    .line 43
    invoke-virtual {v0}, LU/T;->p()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-wide v0, p0, Lb0/E;->k0:J

    .line 50
    .line 51
    return-wide v0

    .line 52
    :cond_2
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 53
    .line 54
    iget-object v1, v0, Lb0/e0;->k:Lr0/B;

    .line 55
    .line 56
    iget-wide v1, v1, Lr0/B;->d:J

    .line 57
    .line 58
    iget-object v3, v0, Lb0/e0;->b:Lr0/B;

    .line 59
    .line 60
    iget-wide v3, v3, Lr0/B;->d:J

    .line 61
    .line 62
    cmp-long v1, v1, v3

    .line 63
    .line 64
    const-wide/16 v2, 0x0

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 69
    .line 70
    invoke-virtual {p0}, Lb0/E;->o()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    iget-object v4, p0, LF0/e;->b:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v4, LU/S;

    .line 77
    .line 78
    invoke-virtual {v0, v1, v4, v2, v3}, LU/T;->m(ILU/S;J)LU/S;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-wide v0, v0, LU/S;->m:J

    .line 83
    .line 84
    invoke-static {v0, v1}, LX/G;->Z(J)J

    .line 85
    .line 86
    .line 87
    move-result-wide v0

    .line 88
    return-wide v0

    .line 89
    :cond_3
    iget-wide v0, v0, Lb0/e0;->q:J

    .line 90
    .line 91
    iget-object v4, p0, Lb0/E;->i0:Lb0/e0;

    .line 92
    .line 93
    iget-object v4, v4, Lb0/e0;->k:Lr0/B;

    .line 94
    .line 95
    invoke-virtual {v4}, Lr0/B;->b()Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-eqz v4, :cond_4

    .line 100
    .line 101
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 102
    .line 103
    iget-object v1, v0, Lb0/e0;->a:LU/T;

    .line 104
    .line 105
    iget-object v0, v0, Lb0/e0;->k:Lr0/B;

    .line 106
    .line 107
    iget-object v0, v0, Lr0/B;->a:Ljava/lang/Object;

    .line 108
    .line 109
    iget-object v4, p0, Lb0/E;->p:LU/Q;

    .line 110
    .line 111
    invoke-virtual {v1, v0, v4}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iget-object v1, p0, Lb0/E;->i0:Lb0/e0;

    .line 116
    .line 117
    iget-object v1, v1, Lb0/e0;->k:Lr0/B;

    .line 118
    .line 119
    iget v1, v1, Lr0/B;->b:I

    .line 120
    .line 121
    invoke-virtual {v0, v1}, LU/Q;->d(I)J

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_4
    move-wide v2, v0

    .line 126
    :goto_0
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 127
    .line 128
    iget-object v1, v0, Lb0/e0;->a:LU/T;

    .line 129
    .line 130
    iget-object v0, v0, Lb0/e0;->k:Lr0/B;

    .line 131
    .line 132
    iget-object v0, v0, Lr0/B;->a:Ljava/lang/Object;

    .line 133
    .line 134
    iget-object v4, p0, Lb0/E;->p:LU/Q;

    .line 135
    .line 136
    invoke-virtual {v1, v0, v4}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 137
    .line 138
    .line 139
    iget-wide v0, v4, LU/Q;->e:J

    .line 140
    .line 141
    add-long/2addr v2, v0

    .line 142
    invoke-static {v2, v3}, LX/G;->Z(J)J

    .line 143
    .line 144
    .line 145
    move-result-wide v0

    .line 146
    return-wide v0
.end method

.method public final l(Lb0/e0;)J
    .locals 7

    .line 1
    iget-object v0, p1, Lb0/e0;->b:Lr0/B;

    .line 2
    .line 3
    iget-wide v1, p1, Lb0/e0;->c:J

    .line 4
    .line 5
    iget-object v3, p1, Lb0/e0;->a:LU/T;

    .line 6
    .line 7
    invoke-virtual {v0}, Lr0/B;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p1, Lb0/e0;->b:Lr0/B;

    .line 14
    .line 15
    iget-object v0, v0, Lr0/B;->a:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v4, p0, Lb0/E;->p:LU/Q;

    .line 18
    .line 19
    invoke-virtual {v3, v0, v4}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 20
    .line 21
    .line 22
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmp-long v0, v1, v5

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lb0/E;->t(Lb0/e0;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iget-object v0, p0, LF0/e;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, LU/S;

    .line 38
    .line 39
    const-wide/16 v1, 0x0

    .line 40
    .line 41
    invoke-virtual {v3, p1, v0, v1, v2}, LU/T;->m(ILU/S;J)LU/S;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-wide v0, p1, LU/S;->l:J

    .line 46
    .line 47
    invoke-static {v0, v1}, LX/G;->Z(J)J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    return-wide v0

    .line 52
    :cond_0
    iget-wide v3, v4, LU/Q;->e:J

    .line 53
    .line 54
    invoke-static {v3, v4}, LX/G;->Z(J)J

    .line 55
    .line 56
    .line 57
    move-result-wide v3

    .line 58
    invoke-static {v1, v2}, LX/G;->Z(J)J

    .line 59
    .line 60
    .line 61
    move-result-wide v0

    .line 62
    add-long/2addr v0, v3

    .line 63
    return-wide v0

    .line 64
    :cond_1
    invoke-virtual {p0, p1}, Lb0/E;->r(Lb0/e0;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v0

    .line 68
    invoke-static {v0, v1}, LX/G;->Z(J)J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    return-wide v0
.end method

.method public final m()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lb0/E;->y()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 11
    .line 12
    iget-object v0, v0, Lb0/e0;->b:Lr0/B;

    .line 13
    .line 14
    iget v0, v0, Lr0/B;->b:I

    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, -0x1

    .line 18
    return v0
.end method

.method public final n()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lb0/E;->y()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 11
    .line 12
    iget-object v0, v0, Lb0/e0;->b:Lr0/B;

    .line 13
    .line 14
    iget v0, v0, Lr0/B;->c:I

    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, -0x1

    .line 18
    return v0
.end method

.method public final o()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lb0/E;->t(Lb0/e0;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, -0x1

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    :cond_0
    return v0
.end method

.method public final p()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 5
    .line 6
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 7
    .line 8
    invoke-virtual {v0}, LU/T;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget v0, p0, Lb0/E;->j0:I

    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    :cond_0
    return v0

    .line 21
    :cond_1
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 22
    .line 23
    iget-object v1, v0, Lb0/e0;->a:LU/T;

    .line 24
    .line 25
    iget-object v0, v0, Lb0/e0;->b:Lr0/B;

    .line 26
    .line 27
    iget-object v0, v0, Lr0/B;->a:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-virtual {v1, v0}, LU/T;->b(Ljava/lang/Object;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0
.end method

.method public final q()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lb0/E;->r(Lb0/e0;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, LX/G;->Z(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public final r(Lb0/e0;)J
    .locals 4

    .line 1
    iget-object v0, p1, Lb0/e0;->a:LU/T;

    .line 2
    .line 3
    invoke-virtual {v0}, LU/T;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-wide v0, p0, Lb0/E;->k0:J

    .line 10
    .line 11
    invoke-static {v0, v1}, LX/G;->M(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0

    .line 16
    :cond_0
    iget-boolean v0, p1, Lb0/e0;->p:Z

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Lb0/e0;->l()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-wide v0, p1, Lb0/e0;->s:J

    .line 26
    .line 27
    :goto_0
    iget-object v2, p1, Lb0/e0;->b:Lr0/B;

    .line 28
    .line 29
    invoke-virtual {v2}, Lr0/B;->b()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    return-wide v0

    .line 36
    :cond_2
    iget-object v2, p1, Lb0/e0;->a:LU/T;

    .line 37
    .line 38
    iget-object p1, p1, Lb0/e0;->b:Lr0/B;

    .line 39
    .line 40
    iget-object p1, p1, Lr0/B;->a:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object v3, p0, Lb0/E;->p:LU/Q;

    .line 43
    .line 44
    invoke-virtual {v2, p1, v3}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 45
    .line 46
    .line 47
    iget-wide v2, v3, LU/Q;->e:J

    .line 48
    .line 49
    add-long/2addr v0, v2

    .line 50
    return-wide v0
.end method

.method public final s()LU/T;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 5
    .line 6
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 7
    .line 8
    return-object v0
.end method

.method public final t(Lb0/e0;)I
    .locals 2

    .line 1
    iget-object v0, p1, Lb0/e0;->a:LU/T;

    .line 2
    .line 3
    invoke-virtual {v0}, LU/T;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget p1, p0, Lb0/E;->j0:I

    .line 10
    .line 11
    return p1

    .line 12
    :cond_0
    iget-object v0, p1, Lb0/e0;->a:LU/T;

    .line 13
    .line 14
    iget-object p1, p1, Lb0/e0;->b:Lr0/B;

    .line 15
    .line 16
    iget-object p1, p1, Lr0/B;->a:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v1, p0, Lb0/E;->p:LU/Q;

    .line 19
    .line 20
    invoke-virtual {v0, p1, v1}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget p1, p1, LU/Q;->c:I

    .line 25
    .line 26
    return p1
.end method

.method public final u()J
    .locals 5

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lb0/E;->y()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 11
    .line 12
    iget-object v1, v0, Lb0/e0;->b:Lr0/B;

    .line 13
    .line 14
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 15
    .line 16
    iget-object v2, v1, Lr0/B;->a:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v3, p0, Lb0/E;->p:LU/Q;

    .line 19
    .line 20
    invoke-virtual {v0, v2, v3}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 21
    .line 22
    .line 23
    iget v0, v1, Lr0/B;->b:I

    .line 24
    .line 25
    iget v1, v1, Lr0/B;->c:I

    .line 26
    .line 27
    invoke-virtual {v3, v0, v1}, LU/Q;->a(II)J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-static {v0, v1}, LX/G;->Z(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    return-wide v0

    .line 36
    :cond_0
    invoke-virtual {p0}, Lb0/E;->s()LU/T;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, LU/T;->p()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    return-wide v0

    .line 52
    :cond_1
    invoke-virtual {p0}, Lb0/E;->o()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    iget-object v2, p0, LF0/e;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v2, LU/S;

    .line 59
    .line 60
    const-wide/16 v3, 0x0

    .line 61
    .line 62
    invoke-virtual {v0, v1, v2, v3, v4}, LU/T;->m(ILU/S;J)LU/S;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-wide v0, v0, LU/S;->m:J

    .line 67
    .line 68
    invoke-static {v0, v1}, LX/G;->Z(J)J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    return-wide v0
.end method

.method public final v()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 5
    .line 6
    iget-boolean v0, v0, Lb0/e0;->l:Z

    .line 7
    .line 8
    return v0
.end method

.method public final w()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 5
    .line 6
    iget v0, v0, Lb0/e0;->e:I

    .line 7
    .line 8
    return v0
.end method

.method public final y()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb0/E;->N()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lb0/E;->i0:Lb0/e0;

    .line 5
    .line 6
    iget-object v0, v0, Lb0/e0;->b:Lr0/B;

    .line 7
    .line 8
    invoke-virtual {v0}, Lr0/B;->b()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method
