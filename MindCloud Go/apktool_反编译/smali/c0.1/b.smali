.class public final synthetic Lc0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX/l;
.implements LX/k;
.implements Lio/sentry/Scope$IWithTransaction;
.implements Lio/sentry/ScopeCallback;
.implements Lk0/v;
.implements LX/g;


# instance fields
.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc0/b;->k:Ljava/lang/Object;

    iput-object p2, p0, Lc0/b;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;LU/n;)V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    iget-object v2, v1, Lc0/b;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lc0/f;

    .line 8
    .line 9
    iget-object v3, v1, Lc0/b;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v3, LU/N;

    .line 12
    .line 13
    move-object/from16 v4, p1

    .line 14
    .line 15
    check-cast v4, Lc0/l;

    .line 16
    .line 17
    iget-object v2, v2, Lc0/f;->e:Landroid/util/SparseArray;

    .line 18
    .line 19
    new-instance v10, Landroid/util/SparseArray;

    .line 20
    .line 21
    iget-object v5, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 22
    .line 23
    invoke-virtual {v5}, Landroid/util/SparseBooleanArray;->size()I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    invoke-direct {v10, v5}, Landroid/util/SparseArray;-><init>(I)V

    .line 28
    .line 29
    .line 30
    const/4 v11, 0x0

    .line 31
    move v5, v11

    .line 32
    :goto_0
    iget-object v6, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 33
    .line 34
    invoke-virtual {v6}, Landroid/util/SparseBooleanArray;->size()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-ge v5, v6, :cond_0

    .line 39
    .line 40
    iget-object v6, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 41
    .line 42
    invoke-virtual {v6}, Landroid/util/SparseBooleanArray;->size()I

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    invoke-static {v5, v7}, La/a;->o(II)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v6, v5}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    invoke-virtual {v2, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    check-cast v7, Lc0/a;

    .line 58
    .line 59
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v10, v6, v7}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    add-int/lit8 v5, v5, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    iget-object v2, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 72
    .line 73
    invoke-virtual {v2}, Landroid/util/SparseBooleanArray;->size()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-nez v2, :cond_1

    .line 78
    .line 79
    goto/16 :goto_39

    .line 80
    .line 81
    :cond_1
    move v2, v11

    .line 82
    :goto_1
    iget-object v5, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 83
    .line 84
    invoke-virtual {v5}, Landroid/util/SparseBooleanArray;->size()I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    const/4 v12, 0x1

    .line 89
    const/16 v13, 0xb

    .line 90
    .line 91
    if-ge v2, v5, :cond_d

    .line 92
    .line 93
    iget-object v5, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 94
    .line 95
    invoke-virtual {v5}, Landroid/util/SparseBooleanArray;->size()I

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    invoke-static {v2, v6}, La/a;->o(II)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5, v2}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    invoke-virtual {v10, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    check-cast v6, Lc0/a;

    .line 111
    .line 112
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    if-nez v5, :cond_6

    .line 116
    .line 117
    iget-object v7, v4, Lc0/l;->c:Lc0/h;

    .line 118
    .line 119
    monitor-enter v7

    .line 120
    :try_start_0
    iget-object v5, v7, Lc0/h;->d:Lc0/l;

    .line 121
    .line 122
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    iget-object v5, v7, Lc0/h;->e:LU/T;

    .line 126
    .line 127
    iget-object v8, v6, Lc0/a;->b:LU/T;

    .line 128
    .line 129
    iput-object v8, v7, Lc0/h;->e:LU/T;

    .line 130
    .line 131
    iget-object v8, v7, Lc0/h;->c:Ljava/util/HashMap;

    .line 132
    .line 133
    invoke-virtual {v8}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    invoke-interface {v8}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    :cond_2
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v9

    .line 145
    if-eqz v9, :cond_5

    .line 146
    .line 147
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    check-cast v9, Lc0/g;

    .line 152
    .line 153
    iget-object v12, v7, Lc0/h;->e:LU/T;

    .line 154
    .line 155
    invoke-virtual {v9, v5, v12}, Lc0/g;->b(LU/T;LU/T;)Z

    .line 156
    .line 157
    .line 158
    move-result v12

    .line 159
    if-eqz v12, :cond_3

    .line 160
    .line 161
    invoke-virtual {v9, v6}, Lc0/g;->a(Lc0/a;)Z

    .line 162
    .line 163
    .line 164
    move-result v12

    .line 165
    if-eqz v12, :cond_2

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :catchall_0
    move-exception v0

    .line 169
    goto :goto_4

    .line 170
    :cond_3
    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->remove()V

    .line 171
    .line 172
    .line 173
    iget-object v12, v9, Lc0/g;->a:Ljava/lang/String;

    .line 174
    .line 175
    iget-object v13, v7, Lc0/h;->f:Ljava/lang/String;

    .line 176
    .line 177
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    if-eqz v12, :cond_4

    .line 182
    .line 183
    invoke-virtual {v7, v9}, Lc0/h;->a(Lc0/g;)V

    .line 184
    .line 185
    .line 186
    :cond_4
    iget-boolean v12, v9, Lc0/g;->e:Z

    .line 187
    .line 188
    if-eqz v12, :cond_2

    .line 189
    .line 190
    iget-object v12, v7, Lc0/h;->d:Lc0/l;

    .line 191
    .line 192
    iget-object v9, v9, Lc0/g;->a:Ljava/lang/String;

    .line 193
    .line 194
    invoke-virtual {v12, v6, v9}, Lc0/l;->d(Lc0/a;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_5
    invoke-virtual {v7, v6}, Lc0/h;->d(Lc0/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 199
    .line 200
    .line 201
    monitor-exit v7

    .line 202
    goto :goto_9

    .line 203
    :goto_4
    :try_start_1
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 204
    throw v0

    .line 205
    :cond_6
    if-ne v5, v13, :cond_c

    .line 206
    .line 207
    iget-object v5, v4, Lc0/l;->c:Lc0/h;

    .line 208
    .line 209
    iget v7, v4, Lc0/l;->l:I

    .line 210
    .line 211
    monitor-enter v5

    .line 212
    :try_start_2
    iget-object v8, v5, Lc0/h;->d:Lc0/l;

    .line 213
    .line 214
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 215
    .line 216
    .line 217
    if-nez v7, :cond_7

    .line 218
    .line 219
    goto :goto_5

    .line 220
    :cond_7
    move v12, v11

    .line 221
    :goto_5
    iget-object v7, v5, Lc0/h;->c:Ljava/util/HashMap;

    .line 222
    .line 223
    invoke-virtual {v7}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 224
    .line 225
    .line 226
    move-result-object v7

    .line 227
    invoke-interface {v7}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    :cond_8
    :goto_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 232
    .line 233
    .line 234
    move-result v8

    .line 235
    if-eqz v8, :cond_b

    .line 236
    .line 237
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v8

    .line 241
    check-cast v8, Lc0/g;

    .line 242
    .line 243
    invoke-virtual {v8, v6}, Lc0/g;->a(Lc0/a;)Z

    .line 244
    .line 245
    .line 246
    move-result v9

    .line 247
    if-eqz v9, :cond_8

    .line 248
    .line 249
    invoke-interface {v7}, Ljava/util/Iterator;->remove()V

    .line 250
    .line 251
    .line 252
    iget-object v9, v8, Lc0/g;->a:Ljava/lang/String;

    .line 253
    .line 254
    iget-object v13, v5, Lc0/h;->f:Ljava/lang/String;

    .line 255
    .line 256
    invoke-virtual {v9, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v9

    .line 260
    if-eqz v9, :cond_9

    .line 261
    .line 262
    invoke-virtual {v5, v8}, Lc0/h;->a(Lc0/g;)V

    .line 263
    .line 264
    .line 265
    goto :goto_7

    .line 266
    :catchall_1
    move-exception v0

    .line 267
    goto :goto_8

    .line 268
    :cond_9
    :goto_7
    iget-boolean v13, v8, Lc0/g;->e:Z

    .line 269
    .line 270
    if-eqz v13, :cond_8

    .line 271
    .line 272
    if-eqz v12, :cond_a

    .line 273
    .line 274
    if-eqz v9, :cond_a

    .line 275
    .line 276
    iget-boolean v9, v8, Lc0/g;->f:Z

    .line 277
    .line 278
    :cond_a
    iget-object v9, v5, Lc0/h;->d:Lc0/l;

    .line 279
    .line 280
    iget-object v8, v8, Lc0/g;->a:Ljava/lang/String;

    .line 281
    .line 282
    invoke-virtual {v9, v6, v8}, Lc0/l;->d(Lc0/a;Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    goto :goto_6

    .line 286
    :cond_b
    invoke-virtual {v5, v6}, Lc0/h;->d(Lc0/a;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 287
    .line 288
    .line 289
    monitor-exit v5

    .line 290
    goto :goto_9

    .line 291
    :goto_8
    :try_start_3
    monitor-exit v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 292
    throw v0

    .line 293
    :cond_c
    iget-object v5, v4, Lc0/l;->c:Lc0/h;

    .line 294
    .line 295
    invoke-virtual {v5, v6}, Lc0/h;->e(Lc0/a;)V

    .line 296
    .line 297
    .line 298
    :goto_9
    add-int/lit8 v2, v2, 0x1

    .line 299
    .line 300
    goto/16 :goto_1

    .line 301
    .line 302
    :cond_d
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 303
    .line 304
    .line 305
    move-result-wide v6

    .line 306
    iget-object v2, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 307
    .line 308
    invoke-virtual {v2, v11}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    if-eqz v2, :cond_e

    .line 313
    .line 314
    invoke-virtual {v10, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    check-cast v2, Lc0/a;

    .line 319
    .line 320
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    .line 322
    .line 323
    iget-object v5, v4, Lc0/l;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 324
    .line 325
    if-eqz v5, :cond_e

    .line 326
    .line 327
    iget-object v5, v2, Lc0/a;->b:LU/T;

    .line 328
    .line 329
    iget-object v2, v2, Lc0/a;->d:Lr0/B;

    .line 330
    .line 331
    invoke-virtual {v4, v5, v2}, Lc0/l;->c(LU/T;Lr0/B;)V

    .line 332
    .line 333
    .line 334
    :cond_e
    iget-object v2, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 335
    .line 336
    const/4 v14, 0x2

    .line 337
    invoke-virtual {v2, v14}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 338
    .line 339
    .line 340
    move-result v2

    .line 341
    if-eqz v2, :cond_16

    .line 342
    .line 343
    iget-object v2, v4, Lc0/l;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 344
    .line 345
    if-eqz v2, :cond_16

    .line 346
    .line 347
    move-object v2, v3

    .line 348
    check-cast v2, Lb0/E;

    .line 349
    .line 350
    invoke-virtual {v2}, Lb0/E;->N()V

    .line 351
    .line 352
    .line 353
    iget-object v2, v2, Lb0/E;->i0:Lb0/e0;

    .line 354
    .line 355
    iget-object v2, v2, Lb0/e0;->i:Lu0/v;

    .line 356
    .line 357
    iget-object v2, v2, Lu0/v;->d:LU/a0;

    .line 358
    .line 359
    iget-object v2, v2, LU/a0;->a:Lv2/I;

    .line 360
    .line 361
    invoke-virtual {v2, v11}, Lv2/I;->l(I)Lv2/G;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    :goto_a
    invoke-virtual {v2}, Lv2/G;->hasNext()Z

    .line 366
    .line 367
    .line 368
    move-result v9

    .line 369
    if-eqz v9, :cond_11

    .line 370
    .line 371
    invoke-virtual {v2}, Lv2/G;->next()Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v9

    .line 375
    check-cast v9, LU/Z;

    .line 376
    .line 377
    move v13, v11

    .line 378
    :goto_b
    iget v8, v9, LU/Z;->a:I

    .line 379
    .line 380
    if-ge v13, v8, :cond_10

    .line 381
    .line 382
    iget-object v8, v9, LU/Z;->e:[Z

    .line 383
    .line 384
    aget-boolean v8, v8, v13

    .line 385
    .line 386
    if-eqz v8, :cond_f

    .line 387
    .line 388
    iget-object v8, v9, LU/Z;->b:LU/U;

    .line 389
    .line 390
    iget-object v8, v8, LU/U;->d:[LU/p;

    .line 391
    .line 392
    aget-object v8, v8, v13

    .line 393
    .line 394
    iget-object v8, v8, LU/p;->r:LU/l;

    .line 395
    .line 396
    if-eqz v8, :cond_f

    .line 397
    .line 398
    goto :goto_c

    .line 399
    :cond_f
    add-int/lit8 v13, v13, 0x1

    .line 400
    .line 401
    goto :goto_b

    .line 402
    :cond_10
    const/16 v13, 0xb

    .line 403
    .line 404
    goto :goto_a

    .line 405
    :cond_11
    const/4 v8, 0x0

    .line 406
    :goto_c
    if-eqz v8, :cond_16

    .line 407
    .line 408
    iget-object v2, v4, Lc0/l;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 409
    .line 410
    invoke-static {v2}, Lc0/i;->l(Ljava/lang/Object;)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    move v9, v11

    .line 415
    :goto_d
    iget v13, v8, LU/l;->n:I

    .line 416
    .line 417
    if-ge v9, v13, :cond_15

    .line 418
    .line 419
    iget-object v13, v8, LU/l;->k:[LU/k;

    .line 420
    .line 421
    aget-object v13, v13, v9

    .line 422
    .line 423
    iget-object v13, v13, LU/k;->l:Ljava/util/UUID;

    .line 424
    .line 425
    sget-object v14, LU/f;->d:Ljava/util/UUID;

    .line 426
    .line 427
    invoke-virtual {v13, v14}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v14

    .line 431
    if-eqz v14, :cond_12

    .line 432
    .line 433
    const/4 v8, 0x3

    .line 434
    goto :goto_e

    .line 435
    :cond_12
    sget-object v14, LU/f;->e:Ljava/util/UUID;

    .line 436
    .line 437
    invoke-virtual {v13, v14}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result v14

    .line 441
    if-eqz v14, :cond_13

    .line 442
    .line 443
    const/4 v8, 0x2

    .line 444
    goto :goto_e

    .line 445
    :cond_13
    sget-object v14, LU/f;->c:Ljava/util/UUID;

    .line 446
    .line 447
    invoke-virtual {v13, v14}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 448
    .line 449
    .line 450
    move-result v13

    .line 451
    if-eqz v13, :cond_14

    .line 452
    .line 453
    const/4 v8, 0x6

    .line 454
    goto :goto_e

    .line 455
    :cond_14
    add-int/lit8 v9, v9, 0x1

    .line 456
    .line 457
    const/4 v14, 0x2

    .line 458
    goto :goto_d

    .line 459
    :cond_15
    move v8, v12

    .line 460
    :goto_e
    invoke-static {v2, v8}, Lc0/i;->r(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    .line 461
    .line 462
    .line 463
    :cond_16
    const/16 v2, 0x3f3

    .line 464
    .line 465
    iget-object v8, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 466
    .line 467
    invoke-virtual {v8, v2}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 468
    .line 469
    .line 470
    move-result v2

    .line 471
    if-eqz v2, :cond_17

    .line 472
    .line 473
    iget v2, v4, Lc0/l;->A:I

    .line 474
    .line 475
    add-int/2addr v2, v12

    .line 476
    iput v2, v4, Lc0/l;->A:I

    .line 477
    .line 478
    :cond_17
    iget-object v2, v4, Lc0/l;->o:LU/I;

    .line 479
    .line 480
    const/4 v8, 0x4

    .line 481
    if-nez v2, :cond_18

    .line 482
    .line 483
    move/from16 v20, v8

    .line 484
    .line 485
    const/4 v11, 0x5

    .line 486
    const/16 v13, 0xd

    .line 487
    .line 488
    const/16 v17, 0x7

    .line 489
    .line 490
    const/16 v18, 0x6

    .line 491
    .line 492
    const/16 v21, 0x9

    .line 493
    .line 494
    goto/16 :goto_20

    .line 495
    .line 496
    :cond_18
    iget v9, v2, LU/I;->k:I

    .line 497
    .line 498
    iget-object v15, v4, Lc0/l;->a:Landroid/content/Context;

    .line 499
    .line 500
    iget v5, v4, Lc0/l;->w:I

    .line 501
    .line 502
    if-ne v5, v8, :cond_19

    .line 503
    .line 504
    move v5, v12

    .line 505
    goto :goto_f

    .line 506
    :cond_19
    move v5, v11

    .line 507
    :goto_f
    const/16 v8, 0x3e9

    .line 508
    .line 509
    if-ne v9, v8, :cond_1a

    .line 510
    .line 511
    new-instance v5, LE/n;

    .line 512
    .line 513
    const/16 v8, 0x14

    .line 514
    .line 515
    const/4 v9, 0x4

    .line 516
    invoke-direct {v5, v8, v11, v9}, LE/n;-><init>(III)V

    .line 517
    .line 518
    .line 519
    const/4 v11, 0x5

    .line 520
    :goto_10
    const/16 v13, 0xd

    .line 521
    .line 522
    const/16 v17, 0x7

    .line 523
    .line 524
    const/16 v18, 0x6

    .line 525
    .line 526
    const/16 v20, 0x4

    .line 527
    .line 528
    :goto_11
    const/16 v21, 0x9

    .line 529
    .line 530
    goto/16 :goto_1f

    .line 531
    .line 532
    :cond_1a
    instance-of v8, v2, Lb0/j;

    .line 533
    .line 534
    if-eqz v8, :cond_1c

    .line 535
    .line 536
    move-object v8, v2

    .line 537
    check-cast v8, Lb0/j;

    .line 538
    .line 539
    iget v14, v8, Lb0/j;->m:I

    .line 540
    .line 541
    if-ne v14, v12, :cond_1b

    .line 542
    .line 543
    move v14, v12

    .line 544
    goto :goto_12

    .line 545
    :cond_1b
    move v14, v11

    .line 546
    :goto_12
    iget v8, v8, Lb0/j;->q:I

    .line 547
    .line 548
    goto :goto_13

    .line 549
    :cond_1c
    move v8, v11

    .line 550
    move v14, v8

    .line 551
    :goto_13
    invoke-virtual {v2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 552
    .line 553
    .line 554
    move-result-object v12

    .line 555
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 556
    .line 557
    .line 558
    instance-of v11, v12, Ljava/io/IOException;

    .line 559
    .line 560
    const/16 v22, 0x19

    .line 561
    .line 562
    const/16 v23, 0x1a

    .line 563
    .line 564
    const/16 v13, 0x17

    .line 565
    .line 566
    if-eqz v11, :cond_31

    .line 567
    .line 568
    instance-of v8, v12, LZ/u;

    .line 569
    .line 570
    if-eqz v8, :cond_1d

    .line 571
    .line 572
    check-cast v12, LZ/u;

    .line 573
    .line 574
    iget v5, v12, LZ/u;->m:I

    .line 575
    .line 576
    new-instance v8, LE/n;

    .line 577
    .line 578
    const/4 v9, 0x4

    .line 579
    const/4 v11, 0x5

    .line 580
    invoke-direct {v8, v11, v5, v9}, LE/n;-><init>(III)V

    .line 581
    .line 582
    .line 583
    move-object v5, v8

    .line 584
    goto :goto_10

    .line 585
    :cond_1d
    const/4 v11, 0x5

    .line 586
    instance-of v8, v12, LZ/t;

    .line 587
    .line 588
    if-nez v8, :cond_1e

    .line 589
    .line 590
    instance-of v8, v12, LU/H;

    .line 591
    .line 592
    if-eqz v8, :cond_1f

    .line 593
    .line 594
    :cond_1e
    const/16 v9, 0x8

    .line 595
    .line 596
    const/4 v12, 0x4

    .line 597
    const/4 v13, 0x0

    .line 598
    const/4 v14, 0x6

    .line 599
    const/4 v15, 0x7

    .line 600
    goto/16 :goto_1a

    .line 601
    .line 602
    :cond_1f
    instance-of v5, v12, LZ/s;

    .line 603
    .line 604
    if-nez v5, :cond_20

    .line 605
    .line 606
    instance-of v8, v12, LZ/A;

    .line 607
    .line 608
    if-eqz v8, :cond_21

    .line 609
    .line 610
    :cond_20
    const/16 v9, 0x9

    .line 611
    .line 612
    const/4 v13, 0x0

    .line 613
    goto/16 :goto_17

    .line 614
    .line 615
    :cond_21
    const/16 v5, 0x3ea

    .line 616
    .line 617
    if-ne v9, v5, :cond_22

    .line 618
    .line 619
    new-instance v5, LE/n;

    .line 620
    .line 621
    const/16 v8, 0x15

    .line 622
    .line 623
    const/4 v9, 0x4

    .line 624
    const/4 v12, 0x0

    .line 625
    invoke-direct {v5, v8, v12, v9}, LE/n;-><init>(III)V

    .line 626
    .line 627
    .line 628
    goto :goto_10

    .line 629
    :cond_22
    instance-of v5, v12, Lg0/c;

    .line 630
    .line 631
    if-eqz v5, :cond_29

    .line 632
    .line 633
    invoke-virtual {v12}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 634
    .line 635
    .line 636
    move-result-object v5

    .line 637
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 638
    .line 639
    .line 640
    instance-of v8, v5, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 641
    .line 642
    if-eqz v8, :cond_23

    .line 643
    .line 644
    check-cast v5, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 645
    .line 646
    invoke-virtual {v5}, Landroid/media/MediaDrm$MediaDrmStateException;->getDiagnosticInfo()Ljava/lang/String;

    .line 647
    .line 648
    .line 649
    move-result-object v5

    .line 650
    invoke-static {v5}, LX/G;->y(Ljava/lang/String;)I

    .line 651
    .line 652
    .line 653
    move-result v5

    .line 654
    invoke-static {v5}, LX/G;->x(I)I

    .line 655
    .line 656
    .line 657
    move-result v8

    .line 658
    packed-switch v8, :pswitch_data_0

    .line 659
    .line 660
    .line 661
    const/16 v8, 0x1b

    .line 662
    .line 663
    goto :goto_14

    .line 664
    :pswitch_0
    move/from16 v8, v23

    .line 665
    .line 666
    goto :goto_14

    .line 667
    :pswitch_1
    move/from16 v8, v22

    .line 668
    .line 669
    goto :goto_14

    .line 670
    :pswitch_2
    const/16 v8, 0x1c

    .line 671
    .line 672
    goto :goto_14

    .line 673
    :pswitch_3
    const/16 v8, 0x18

    .line 674
    .line 675
    :goto_14
    new-instance v9, LE/n;

    .line 676
    .line 677
    const/4 v12, 0x4

    .line 678
    invoke-direct {v9, v8, v5, v12}, LE/n;-><init>(III)V

    .line 679
    .line 680
    .line 681
    move-object v5, v9

    .line 682
    goto/16 :goto_10

    .line 683
    .line 684
    :cond_23
    instance-of v8, v5, Landroid/media/MediaDrmResetException;

    .line 685
    .line 686
    if-eqz v8, :cond_24

    .line 687
    .line 688
    new-instance v5, LE/n;

    .line 689
    .line 690
    const/4 v8, 0x4

    .line 691
    const/16 v9, 0x1b

    .line 692
    .line 693
    const/4 v12, 0x0

    .line 694
    invoke-direct {v5, v9, v12, v8}, LE/n;-><init>(III)V

    .line 695
    .line 696
    .line 697
    goto/16 :goto_10

    .line 698
    .line 699
    :cond_24
    const/4 v12, 0x0

    .line 700
    instance-of v8, v5, Landroid/media/NotProvisionedException;

    .line 701
    .line 702
    if-eqz v8, :cond_25

    .line 703
    .line 704
    new-instance v5, LE/n;

    .line 705
    .line 706
    const/4 v8, 0x4

    .line 707
    const/16 v15, 0x18

    .line 708
    .line 709
    invoke-direct {v5, v15, v12, v8}, LE/n;-><init>(III)V

    .line 710
    .line 711
    .line 712
    goto/16 :goto_10

    .line 713
    .line 714
    :cond_25
    instance-of v8, v5, Landroid/media/DeniedByServerException;

    .line 715
    .line 716
    if-eqz v8, :cond_26

    .line 717
    .line 718
    new-instance v5, LE/n;

    .line 719
    .line 720
    const/16 v8, 0x1d

    .line 721
    .line 722
    const/4 v9, 0x4

    .line 723
    invoke-direct {v5, v8, v12, v9}, LE/n;-><init>(III)V

    .line 724
    .line 725
    .line 726
    goto/16 :goto_10

    .line 727
    .line 728
    :cond_26
    instance-of v8, v5, Lg0/k;

    .line 729
    .line 730
    if-eqz v8, :cond_27

    .line 731
    .line 732
    new-instance v5, LE/n;

    .line 733
    .line 734
    const/4 v8, 0x4

    .line 735
    invoke-direct {v5, v13, v12, v8}, LE/n;-><init>(III)V

    .line 736
    .line 737
    .line 738
    goto/16 :goto_10

    .line 739
    .line 740
    :cond_27
    instance-of v5, v5, Lg0/a;

    .line 741
    .line 742
    if-eqz v5, :cond_28

    .line 743
    .line 744
    new-instance v5, LE/n;

    .line 745
    .line 746
    const/4 v8, 0x4

    .line 747
    const/16 v9, 0x1c

    .line 748
    .line 749
    invoke-direct {v5, v9, v12, v8}, LE/n;-><init>(III)V

    .line 750
    .line 751
    .line 752
    goto/16 :goto_10

    .line 753
    .line 754
    :cond_28
    new-instance v5, LE/n;

    .line 755
    .line 756
    const/16 v8, 0x1e

    .line 757
    .line 758
    const/4 v9, 0x4

    .line 759
    invoke-direct {v5, v8, v12, v9}, LE/n;-><init>(III)V

    .line 760
    .line 761
    .line 762
    goto/16 :goto_10

    .line 763
    .line 764
    :cond_29
    instance-of v5, v12, LZ/p;

    .line 765
    .line 766
    if-eqz v5, :cond_2b

    .line 767
    .line 768
    invoke-virtual {v12}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 769
    .line 770
    .line 771
    move-result-object v5

    .line 772
    instance-of v5, v5, Ljava/io/FileNotFoundException;

    .line 773
    .line 774
    if-eqz v5, :cond_2b

    .line 775
    .line 776
    invoke-virtual {v12}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 777
    .line 778
    .line 779
    move-result-object v5

    .line 780
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 781
    .line 782
    .line 783
    invoke-virtual {v5}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 784
    .line 785
    .line 786
    move-result-object v5

    .line 787
    instance-of v8, v5, Landroid/system/ErrnoException;

    .line 788
    .line 789
    if-eqz v8, :cond_2a

    .line 790
    .line 791
    check-cast v5, Landroid/system/ErrnoException;

    .line 792
    .line 793
    iget v5, v5, Landroid/system/ErrnoException;->errno:I

    .line 794
    .line 795
    sget v8, Landroid/system/OsConstants;->EACCES:I

    .line 796
    .line 797
    if-ne v5, v8, :cond_2a

    .line 798
    .line 799
    new-instance v5, LE/n;

    .line 800
    .line 801
    const/16 v8, 0x20

    .line 802
    .line 803
    const/4 v9, 0x4

    .line 804
    const/4 v13, 0x0

    .line 805
    invoke-direct {v5, v8, v13, v9}, LE/n;-><init>(III)V

    .line 806
    .line 807
    .line 808
    goto/16 :goto_10

    .line 809
    .line 810
    :cond_2a
    const/4 v13, 0x0

    .line 811
    new-instance v5, LE/n;

    .line 812
    .line 813
    const/16 v8, 0x1f

    .line 814
    .line 815
    const/4 v9, 0x4

    .line 816
    invoke-direct {v5, v8, v13, v9}, LE/n;-><init>(III)V

    .line 817
    .line 818
    .line 819
    goto/16 :goto_10

    .line 820
    .line 821
    :cond_2b
    const/4 v13, 0x0

    .line 822
    new-instance v5, LE/n;

    .line 823
    .line 824
    const/4 v8, 0x4

    .line 825
    const/16 v9, 0x9

    .line 826
    .line 827
    invoke-direct {v5, v9, v13, v8}, LE/n;-><init>(III)V

    .line 828
    .line 829
    .line 830
    :goto_15
    move/from16 v21, v9

    .line 831
    .line 832
    const/16 v13, 0xd

    .line 833
    .line 834
    const/16 v17, 0x7

    .line 835
    .line 836
    const/16 v18, 0x6

    .line 837
    .line 838
    :goto_16
    const/16 v20, 0x4

    .line 839
    .line 840
    goto/16 :goto_1f

    .line 841
    .line 842
    :goto_17
    invoke-static {v15}, LX/q;->a(Landroid/content/Context;)LX/q;

    .line 843
    .line 844
    .line 845
    move-result-object v8

    .line 846
    invoke-virtual {v8}, LX/q;->b()I

    .line 847
    .line 848
    .line 849
    move-result v8

    .line 850
    const/4 v14, 0x1

    .line 851
    if-ne v8, v14, :cond_2c

    .line 852
    .line 853
    new-instance v5, LE/n;

    .line 854
    .line 855
    const/4 v8, 0x4

    .line 856
    const/4 v12, 0x3

    .line 857
    invoke-direct {v5, v12, v13, v8}, LE/n;-><init>(III)V

    .line 858
    .line 859
    .line 860
    goto :goto_15

    .line 861
    :cond_2c
    invoke-virtual {v12}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 862
    .line 863
    .line 864
    move-result-object v8

    .line 865
    instance-of v14, v8, Ljava/net/UnknownHostException;

    .line 866
    .line 867
    if-eqz v14, :cond_2d

    .line 868
    .line 869
    new-instance v5, LE/n;

    .line 870
    .line 871
    const/4 v8, 0x4

    .line 872
    const/4 v14, 0x6

    .line 873
    invoke-direct {v5, v14, v13, v8}, LE/n;-><init>(III)V

    .line 874
    .line 875
    .line 876
    move/from16 v21, v9

    .line 877
    .line 878
    move/from16 v18, v14

    .line 879
    .line 880
    const/16 v13, 0xd

    .line 881
    .line 882
    const/16 v17, 0x7

    .line 883
    .line 884
    goto :goto_16

    .line 885
    :cond_2d
    const/4 v14, 0x6

    .line 886
    instance-of v8, v8, Ljava/net/SocketTimeoutException;

    .line 887
    .line 888
    if-eqz v8, :cond_2e

    .line 889
    .line 890
    new-instance v5, LE/n;

    .line 891
    .line 892
    const/4 v8, 0x4

    .line 893
    const/4 v15, 0x7

    .line 894
    invoke-direct {v5, v15, v13, v8}, LE/n;-><init>(III)V

    .line 895
    .line 896
    .line 897
    move/from16 v21, v9

    .line 898
    .line 899
    move/from16 v18, v14

    .line 900
    .line 901
    move/from16 v17, v15

    .line 902
    .line 903
    const/16 v13, 0xd

    .line 904
    .line 905
    goto :goto_16

    .line 906
    :cond_2e
    const/4 v15, 0x7

    .line 907
    if-eqz v5, :cond_2f

    .line 908
    .line 909
    check-cast v12, LZ/s;

    .line 910
    .line 911
    iget v5, v12, LZ/s;->l:I

    .line 912
    .line 913
    const/4 v8, 0x1

    .line 914
    if-ne v5, v8, :cond_2f

    .line 915
    .line 916
    new-instance v5, LE/n;

    .line 917
    .line 918
    const/4 v8, 0x4

    .line 919
    const/4 v12, 0x4

    .line 920
    invoke-direct {v5, v12, v13, v8}, LE/n;-><init>(III)V

    .line 921
    .line 922
    .line 923
    move/from16 v21, v9

    .line 924
    .line 925
    move/from16 v20, v12

    .line 926
    .line 927
    move/from16 v18, v14

    .line 928
    .line 929
    move/from16 v17, v15

    .line 930
    .line 931
    :goto_18
    const/16 v13, 0xd

    .line 932
    .line 933
    goto/16 :goto_1f

    .line 934
    .line 935
    :cond_2f
    const/4 v12, 0x4

    .line 936
    new-instance v5, LE/n;

    .line 937
    .line 938
    const/4 v8, 0x4

    .line 939
    const/16 v9, 0x8

    .line 940
    .line 941
    invoke-direct {v5, v9, v13, v8}, LE/n;-><init>(III)V

    .line 942
    .line 943
    .line 944
    :goto_19
    move/from16 v20, v12

    .line 945
    .line 946
    move/from16 v18, v14

    .line 947
    .line 948
    move/from16 v17, v15

    .line 949
    .line 950
    const/16 v13, 0xd

    .line 951
    .line 952
    goto/16 :goto_11

    .line 953
    .line 954
    :goto_1a
    new-instance v8, LE/n;

    .line 955
    .line 956
    if-eqz v5, :cond_30

    .line 957
    .line 958
    const/16 v5, 0xa

    .line 959
    .line 960
    goto :goto_1b

    .line 961
    :cond_30
    const/16 v5, 0xb

    .line 962
    .line 963
    :goto_1b
    const/4 v9, 0x4

    .line 964
    invoke-direct {v8, v5, v13, v9}, LE/n;-><init>(III)V

    .line 965
    .line 966
    .line 967
    move-object v5, v8

    .line 968
    goto :goto_19

    .line 969
    :cond_31
    const/4 v5, 0x0

    .line 970
    const/4 v11, 0x5

    .line 971
    const/16 v15, 0x18

    .line 972
    .line 973
    const/16 v17, 0x7

    .line 974
    .line 975
    const/16 v18, 0x6

    .line 976
    .line 977
    const/16 v20, 0x4

    .line 978
    .line 979
    const/16 v21, 0x9

    .line 980
    .line 981
    const/16 v24, 0x1c

    .line 982
    .line 983
    const/16 v25, 0x1b

    .line 984
    .line 985
    if-eqz v14, :cond_33

    .line 986
    .line 987
    if-eqz v8, :cond_32

    .line 988
    .line 989
    const/4 v9, 0x1

    .line 990
    if-ne v8, v9, :cond_33

    .line 991
    .line 992
    :cond_32
    new-instance v8, LE/n;

    .line 993
    .line 994
    const/16 v9, 0x23

    .line 995
    .line 996
    const/4 v12, 0x4

    .line 997
    invoke-direct {v8, v9, v5, v12}, LE/n;-><init>(III)V

    .line 998
    .line 999
    .line 1000
    :goto_1c
    move-object v5, v8

    .line 1001
    goto :goto_18

    .line 1002
    :cond_33
    if-eqz v14, :cond_34

    .line 1003
    .line 1004
    const/4 v9, 0x3

    .line 1005
    if-ne v8, v9, :cond_34

    .line 1006
    .line 1007
    new-instance v8, LE/n;

    .line 1008
    .line 1009
    const/16 v9, 0xf

    .line 1010
    .line 1011
    const/4 v12, 0x4

    .line 1012
    invoke-direct {v8, v9, v5, v12}, LE/n;-><init>(III)V

    .line 1013
    .line 1014
    .line 1015
    goto :goto_1c

    .line 1016
    :cond_34
    if-eqz v14, :cond_35

    .line 1017
    .line 1018
    const/4 v9, 0x2

    .line 1019
    if-ne v8, v9, :cond_35

    .line 1020
    .line 1021
    new-instance v8, LE/n;

    .line 1022
    .line 1023
    const/4 v9, 0x4

    .line 1024
    invoke-direct {v8, v13, v5, v9}, LE/n;-><init>(III)V

    .line 1025
    .line 1026
    .line 1027
    goto :goto_1c

    .line 1028
    :cond_35
    instance-of v5, v12, Lk0/p;

    .line 1029
    .line 1030
    if-eqz v5, :cond_36

    .line 1031
    .line 1032
    check-cast v12, Lk0/p;

    .line 1033
    .line 1034
    iget-object v5, v12, Lk0/p;->n:Ljava/lang/String;

    .line 1035
    .line 1036
    invoke-static {v5}, LX/G;->y(Ljava/lang/String;)I

    .line 1037
    .line 1038
    .line 1039
    move-result v5

    .line 1040
    new-instance v8, LE/n;

    .line 1041
    .line 1042
    const/4 v9, 0x4

    .line 1043
    const/16 v13, 0xd

    .line 1044
    .line 1045
    invoke-direct {v8, v13, v5, v9}, LE/n;-><init>(III)V

    .line 1046
    .line 1047
    .line 1048
    :goto_1d
    move-object v5, v8

    .line 1049
    goto/16 :goto_1f

    .line 1050
    .line 1051
    :cond_36
    const/16 v13, 0xd

    .line 1052
    .line 1053
    instance-of v5, v12, Lk0/m;

    .line 1054
    .line 1055
    const/16 v8, 0xe

    .line 1056
    .line 1057
    if-eqz v5, :cond_37

    .line 1058
    .line 1059
    check-cast v12, Lk0/m;

    .line 1060
    .line 1061
    iget v5, v12, Lk0/m;->k:I

    .line 1062
    .line 1063
    new-instance v9, LE/n;

    .line 1064
    .line 1065
    const/4 v12, 0x4

    .line 1066
    invoke-direct {v9, v8, v5, v12}, LE/n;-><init>(III)V

    .line 1067
    .line 1068
    .line 1069
    move-object v5, v9

    .line 1070
    goto :goto_1f

    .line 1071
    :cond_37
    instance-of v5, v12, Ljava/lang/OutOfMemoryError;

    .line 1072
    .line 1073
    if-eqz v5, :cond_38

    .line 1074
    .line 1075
    new-instance v5, LE/n;

    .line 1076
    .line 1077
    const/4 v9, 0x4

    .line 1078
    const/4 v14, 0x0

    .line 1079
    invoke-direct {v5, v8, v14, v9}, LE/n;-><init>(III)V

    .line 1080
    .line 1081
    .line 1082
    goto :goto_1f

    .line 1083
    :cond_38
    const/4 v14, 0x0

    .line 1084
    instance-of v5, v12, Ld0/q;

    .line 1085
    .line 1086
    if-eqz v5, :cond_39

    .line 1087
    .line 1088
    check-cast v12, Ld0/q;

    .line 1089
    .line 1090
    new-instance v5, LE/n;

    .line 1091
    .line 1092
    const/16 v8, 0x11

    .line 1093
    .line 1094
    const/4 v9, 0x4

    .line 1095
    invoke-direct {v5, v8, v14, v9}, LE/n;-><init>(III)V

    .line 1096
    .line 1097
    .line 1098
    goto :goto_1f

    .line 1099
    :cond_39
    instance-of v5, v12, Ld0/r;

    .line 1100
    .line 1101
    if-eqz v5, :cond_3a

    .line 1102
    .line 1103
    check-cast v12, Ld0/r;

    .line 1104
    .line 1105
    iget v5, v12, Ld0/r;->k:I

    .line 1106
    .line 1107
    new-instance v8, LE/n;

    .line 1108
    .line 1109
    const/16 v9, 0x12

    .line 1110
    .line 1111
    const/4 v12, 0x4

    .line 1112
    invoke-direct {v8, v9, v5, v12}, LE/n;-><init>(III)V

    .line 1113
    .line 1114
    .line 1115
    goto :goto_1d

    .line 1116
    :cond_3a
    instance-of v5, v12, Landroid/media/MediaCodec$CryptoException;

    .line 1117
    .line 1118
    if-eqz v5, :cond_3b

    .line 1119
    .line 1120
    check-cast v12, Landroid/media/MediaCodec$CryptoException;

    .line 1121
    .line 1122
    invoke-virtual {v12}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    .line 1123
    .line 1124
    .line 1125
    move-result v5

    .line 1126
    invoke-static {v5}, LX/G;->x(I)I

    .line 1127
    .line 1128
    .line 1129
    move-result v8

    .line 1130
    packed-switch v8, :pswitch_data_1

    .line 1131
    .line 1132
    .line 1133
    move/from16 v15, v25

    .line 1134
    .line 1135
    goto :goto_1e

    .line 1136
    :pswitch_4
    move/from16 v15, v23

    .line 1137
    .line 1138
    goto :goto_1e

    .line 1139
    :pswitch_5
    move/from16 v15, v22

    .line 1140
    .line 1141
    goto :goto_1e

    .line 1142
    :pswitch_6
    move/from16 v15, v24

    .line 1143
    .line 1144
    :goto_1e
    :pswitch_7
    new-instance v8, LE/n;

    .line 1145
    .line 1146
    const/4 v9, 0x4

    .line 1147
    invoke-direct {v8, v15, v5, v9}, LE/n;-><init>(III)V

    .line 1148
    .line 1149
    .line 1150
    goto :goto_1d

    .line 1151
    :cond_3b
    new-instance v5, LE/n;

    .line 1152
    .line 1153
    const/16 v8, 0x16

    .line 1154
    .line 1155
    const/4 v9, 0x4

    .line 1156
    const/4 v12, 0x0

    .line 1157
    invoke-direct {v5, v8, v12, v9}, LE/n;-><init>(III)V

    .line 1158
    .line 1159
    .line 1160
    :goto_1f
    invoke-static {}, Lc0/i;->f()Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v8

    .line 1164
    iget-wide v14, v4, Lc0/l;->e:J

    .line 1165
    .line 1166
    sub-long v14, v6, v14

    .line 1167
    .line 1168
    invoke-static {v8, v14, v15}, Lc0/i;->h(Landroid/media/metrics/PlaybackErrorEvent$Builder;J)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v8

    .line 1172
    iget v9, v5, LE/n;->b:I

    .line 1173
    .line 1174
    invoke-static {v8, v9}, Lc0/i;->g(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v8

    .line 1178
    iget v5, v5, LE/n;->c:I

    .line 1179
    .line 1180
    invoke-static {v8, v5}, Lc0/i;->v(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v5

    .line 1184
    invoke-static {v5, v2}, Lc0/i;->i(Landroid/media/metrics/PlaybackErrorEvent$Builder;LU/I;)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v2

    .line 1188
    invoke-static {v2}, Lc0/i;->j(Landroid/media/metrics/PlaybackErrorEvent$Builder;)Landroid/media/metrics/PlaybackErrorEvent;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v2

    .line 1192
    iget-object v5, v4, Lc0/l;->b:Ljava/util/concurrent/Executor;

    .line 1193
    .line 1194
    new-instance v8, LG2/b;

    .line 1195
    .line 1196
    const/16 v9, 0x13

    .line 1197
    .line 1198
    invoke-direct {v8, v9, v4, v2}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 1199
    .line 1200
    .line 1201
    invoke-interface {v5, v8}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 1202
    .line 1203
    .line 1204
    const/4 v14, 0x1

    .line 1205
    iput-boolean v14, v4, Lc0/l;->B:Z

    .line 1206
    .line 1207
    const/4 v8, 0x0

    .line 1208
    iput-object v8, v4, Lc0/l;->o:LU/I;

    .line 1209
    .line 1210
    :goto_20
    iget-object v2, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 1211
    .line 1212
    const/4 v9, 0x2

    .line 1213
    invoke-virtual {v2, v9}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 1214
    .line 1215
    .line 1216
    move-result v2

    .line 1217
    if-eqz v2, :cond_47

    .line 1218
    .line 1219
    move-object v2, v3

    .line 1220
    check-cast v2, Lb0/E;

    .line 1221
    .line 1222
    invoke-virtual {v2}, Lb0/E;->N()V

    .line 1223
    .line 1224
    .line 1225
    iget-object v2, v2, Lb0/E;->i0:Lb0/e0;

    .line 1226
    .line 1227
    iget-object v2, v2, Lb0/e0;->i:Lu0/v;

    .line 1228
    .line 1229
    iget-object v2, v2, Lu0/v;->d:LU/a0;

    .line 1230
    .line 1231
    invoke-virtual {v2, v9}, LU/a0;->a(I)Z

    .line 1232
    .line 1233
    .line 1234
    move-result v5

    .line 1235
    const/4 v14, 0x1

    .line 1236
    invoke-virtual {v2, v14}, LU/a0;->a(I)Z

    .line 1237
    .line 1238
    .line 1239
    move-result v12

    .line 1240
    const/4 v9, 0x3

    .line 1241
    invoke-virtual {v2, v9}, LU/a0;->a(I)Z

    .line 1242
    .line 1243
    .line 1244
    move-result v2

    .line 1245
    if-nez v5, :cond_3d

    .line 1246
    .line 1247
    if-nez v12, :cond_3d

    .line 1248
    .line 1249
    if-eqz v2, :cond_3c

    .line 1250
    .line 1251
    goto :goto_22

    .line 1252
    :cond_3c
    move v14, v9

    .line 1253
    move/from16 v15, v20

    .line 1254
    .line 1255
    const/4 v2, 0x0

    .line 1256
    :goto_21
    const/16 v16, 0x8

    .line 1257
    .line 1258
    goto/16 :goto_2a

    .line 1259
    .line 1260
    :cond_3d
    :goto_22
    if-nez v5, :cond_40

    .line 1261
    .line 1262
    iget-object v5, v4, Lc0/l;->s:LU/p;

    .line 1263
    .line 1264
    const/4 v8, 0x0

    .line 1265
    invoke-static {v5, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1266
    .line 1267
    .line 1268
    move-result v5

    .line 1269
    if-eqz v5, :cond_3e

    .line 1270
    .line 1271
    move v14, v9

    .line 1272
    move/from16 v15, v20

    .line 1273
    .line 1274
    goto :goto_24

    .line 1275
    :cond_3e
    iget-object v5, v4, Lc0/l;->s:LU/p;

    .line 1276
    .line 1277
    if-nez v5, :cond_3f

    .line 1278
    .line 1279
    move/from16 v19, v9

    .line 1280
    .line 1281
    const/4 v9, 0x1

    .line 1282
    goto :goto_23

    .line 1283
    :cond_3f
    move/from16 v19, v9

    .line 1284
    .line 1285
    const/4 v9, 0x0

    .line 1286
    :goto_23
    iput-object v8, v4, Lc0/l;->s:LU/p;

    .line 1287
    .line 1288
    const/4 v5, 0x1

    .line 1289
    move/from16 v14, v19

    .line 1290
    .line 1291
    move/from16 v15, v20

    .line 1292
    .line 1293
    const/16 v16, 0x8

    .line 1294
    .line 1295
    invoke-virtual/range {v4 .. v9}, Lc0/l;->e(IJLU/p;I)V

    .line 1296
    .line 1297
    .line 1298
    goto :goto_25

    .line 1299
    :cond_40
    move v14, v9

    .line 1300
    move/from16 v15, v20

    .line 1301
    .line 1302
    const/4 v8, 0x0

    .line 1303
    :goto_24
    const/16 v16, 0x8

    .line 1304
    .line 1305
    :goto_25
    if-nez v12, :cond_43

    .line 1306
    .line 1307
    iget-object v5, v4, Lc0/l;->t:LU/p;

    .line 1308
    .line 1309
    invoke-static {v5, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1310
    .line 1311
    .line 1312
    move-result v5

    .line 1313
    if-eqz v5, :cond_41

    .line 1314
    .line 1315
    goto :goto_27

    .line 1316
    :cond_41
    iget-object v5, v4, Lc0/l;->t:LU/p;

    .line 1317
    .line 1318
    if-nez v5, :cond_42

    .line 1319
    .line 1320
    const/4 v9, 0x1

    .line 1321
    goto :goto_26

    .line 1322
    :cond_42
    const/4 v9, 0x0

    .line 1323
    :goto_26
    iput-object v8, v4, Lc0/l;->t:LU/p;

    .line 1324
    .line 1325
    const/4 v5, 0x0

    .line 1326
    invoke-virtual/range {v4 .. v9}, Lc0/l;->e(IJLU/p;I)V

    .line 1327
    .line 1328
    .line 1329
    :cond_43
    :goto_27
    if-nez v2, :cond_46

    .line 1330
    .line 1331
    iget-object v2, v4, Lc0/l;->u:LU/p;

    .line 1332
    .line 1333
    invoke-static {v2, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1334
    .line 1335
    .line 1336
    move-result v2

    .line 1337
    if-eqz v2, :cond_44

    .line 1338
    .line 1339
    goto :goto_29

    .line 1340
    :cond_44
    iget-object v2, v4, Lc0/l;->u:LU/p;

    .line 1341
    .line 1342
    if-nez v2, :cond_45

    .line 1343
    .line 1344
    const/4 v9, 0x1

    .line 1345
    goto :goto_28

    .line 1346
    :cond_45
    const/4 v9, 0x0

    .line 1347
    :goto_28
    iput-object v8, v4, Lc0/l;->u:LU/p;

    .line 1348
    .line 1349
    const/4 v5, 0x2

    .line 1350
    invoke-virtual/range {v4 .. v9}, Lc0/l;->e(IJLU/p;I)V

    .line 1351
    .line 1352
    .line 1353
    :cond_46
    :goto_29
    move-object v2, v8

    .line 1354
    goto :goto_2a

    .line 1355
    :cond_47
    move/from16 v15, v20

    .line 1356
    .line 1357
    const/4 v2, 0x0

    .line 1358
    const/4 v14, 0x3

    .line 1359
    goto :goto_21

    .line 1360
    :goto_2a
    iget-object v5, v4, Lc0/l;->p:Lc0/k;

    .line 1361
    .line 1362
    invoke-virtual {v4, v5}, Lc0/l;->a(Lc0/k;)Z

    .line 1363
    .line 1364
    .line 1365
    move-result v5

    .line 1366
    if-eqz v5, :cond_4a

    .line 1367
    .line 1368
    iget-object v5, v4, Lc0/l;->p:Lc0/k;

    .line 1369
    .line 1370
    iget-object v8, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 1371
    .line 1372
    check-cast v8, LU/p;

    .line 1373
    .line 1374
    iget v9, v8, LU/p;->v:I

    .line 1375
    .line 1376
    const/4 v12, -0x1

    .line 1377
    if-eq v9, v12, :cond_4a

    .line 1378
    .line 1379
    iget v5, v5, Lc0/k;->k:I

    .line 1380
    .line 1381
    iget-object v9, v4, Lc0/l;->s:LU/p;

    .line 1382
    .line 1383
    invoke-static {v9, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1384
    .line 1385
    .line 1386
    move-result v9

    .line 1387
    if-eqz v9, :cond_48

    .line 1388
    .line 1389
    goto :goto_2c

    .line 1390
    :cond_48
    iget-object v9, v4, Lc0/l;->s:LU/p;

    .line 1391
    .line 1392
    if-nez v9, :cond_49

    .line 1393
    .line 1394
    if-nez v5, :cond_49

    .line 1395
    .line 1396
    const/4 v9, 0x1

    .line 1397
    goto :goto_2b

    .line 1398
    :cond_49
    move v9, v5

    .line 1399
    :goto_2b
    iput-object v8, v4, Lc0/l;->s:LU/p;

    .line 1400
    .line 1401
    const/4 v5, 0x1

    .line 1402
    invoke-virtual/range {v4 .. v9}, Lc0/l;->e(IJLU/p;I)V

    .line 1403
    .line 1404
    .line 1405
    :goto_2c
    iput-object v2, v4, Lc0/l;->p:Lc0/k;

    .line 1406
    .line 1407
    :cond_4a
    iget-object v5, v4, Lc0/l;->q:Lc0/k;

    .line 1408
    .line 1409
    invoke-virtual {v4, v5}, Lc0/l;->a(Lc0/k;)Z

    .line 1410
    .line 1411
    .line 1412
    move-result v5

    .line 1413
    if-eqz v5, :cond_4d

    .line 1414
    .line 1415
    iget-object v5, v4, Lc0/l;->q:Lc0/k;

    .line 1416
    .line 1417
    iget-object v8, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 1418
    .line 1419
    check-cast v8, LU/p;

    .line 1420
    .line 1421
    iget v5, v5, Lc0/k;->k:I

    .line 1422
    .line 1423
    iget-object v9, v4, Lc0/l;->t:LU/p;

    .line 1424
    .line 1425
    invoke-static {v9, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1426
    .line 1427
    .line 1428
    move-result v9

    .line 1429
    if-eqz v9, :cond_4b

    .line 1430
    .line 1431
    goto :goto_2e

    .line 1432
    :cond_4b
    iget-object v9, v4, Lc0/l;->t:LU/p;

    .line 1433
    .line 1434
    if-nez v9, :cond_4c

    .line 1435
    .line 1436
    if-nez v5, :cond_4c

    .line 1437
    .line 1438
    const/4 v9, 0x1

    .line 1439
    goto :goto_2d

    .line 1440
    :cond_4c
    move v9, v5

    .line 1441
    :goto_2d
    iput-object v8, v4, Lc0/l;->t:LU/p;

    .line 1442
    .line 1443
    const/4 v5, 0x0

    .line 1444
    invoke-virtual/range {v4 .. v9}, Lc0/l;->e(IJLU/p;I)V

    .line 1445
    .line 1446
    .line 1447
    :goto_2e
    iput-object v2, v4, Lc0/l;->q:Lc0/k;

    .line 1448
    .line 1449
    :cond_4d
    iget-object v5, v4, Lc0/l;->r:Lc0/k;

    .line 1450
    .line 1451
    invoke-virtual {v4, v5}, Lc0/l;->a(Lc0/k;)Z

    .line 1452
    .line 1453
    .line 1454
    move-result v5

    .line 1455
    if-eqz v5, :cond_50

    .line 1456
    .line 1457
    iget-object v5, v4, Lc0/l;->r:Lc0/k;

    .line 1458
    .line 1459
    iget-object v8, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 1460
    .line 1461
    check-cast v8, LU/p;

    .line 1462
    .line 1463
    iget v5, v5, Lc0/k;->k:I

    .line 1464
    .line 1465
    iget-object v9, v4, Lc0/l;->u:LU/p;

    .line 1466
    .line 1467
    invoke-static {v9, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1468
    .line 1469
    .line 1470
    move-result v9

    .line 1471
    if-eqz v9, :cond_4e

    .line 1472
    .line 1473
    goto :goto_30

    .line 1474
    :cond_4e
    iget-object v9, v4, Lc0/l;->u:LU/p;

    .line 1475
    .line 1476
    if-nez v9, :cond_4f

    .line 1477
    .line 1478
    if-nez v5, :cond_4f

    .line 1479
    .line 1480
    const/4 v9, 0x1

    .line 1481
    goto :goto_2f

    .line 1482
    :cond_4f
    move v9, v5

    .line 1483
    :goto_2f
    iput-object v8, v4, Lc0/l;->u:LU/p;

    .line 1484
    .line 1485
    const/4 v5, 0x2

    .line 1486
    invoke-virtual/range {v4 .. v9}, Lc0/l;->e(IJLU/p;I)V

    .line 1487
    .line 1488
    .line 1489
    :goto_30
    iput-object v2, v4, Lc0/l;->r:Lc0/k;

    .line 1490
    .line 1491
    :cond_50
    iget-object v2, v4, Lc0/l;->a:Landroid/content/Context;

    .line 1492
    .line 1493
    invoke-static {v2}, LX/q;->a(Landroid/content/Context;)LX/q;

    .line 1494
    .line 1495
    .line 1496
    move-result-object v2

    .line 1497
    invoke-virtual {v2}, LX/q;->b()I

    .line 1498
    .line 1499
    .line 1500
    move-result v2

    .line 1501
    packed-switch v2, :pswitch_data_2

    .line 1502
    .line 1503
    .line 1504
    :pswitch_8
    const/4 v5, 0x1

    .line 1505
    goto :goto_31

    .line 1506
    :pswitch_9
    move/from16 v5, v17

    .line 1507
    .line 1508
    goto :goto_31

    .line 1509
    :pswitch_a
    move/from16 v5, v16

    .line 1510
    .line 1511
    goto :goto_31

    .line 1512
    :pswitch_b
    move v5, v14

    .line 1513
    goto :goto_31

    .line 1514
    :pswitch_c
    move/from16 v5, v18

    .line 1515
    .line 1516
    goto :goto_31

    .line 1517
    :pswitch_d
    move v5, v11

    .line 1518
    goto :goto_31

    .line 1519
    :pswitch_e
    move v5, v15

    .line 1520
    goto :goto_31

    .line 1521
    :pswitch_f
    const/4 v5, 0x2

    .line 1522
    goto :goto_31

    .line 1523
    :pswitch_10
    move/from16 v5, v21

    .line 1524
    .line 1525
    goto :goto_31

    .line 1526
    :pswitch_11
    const/4 v5, 0x0

    .line 1527
    :goto_31
    iget v2, v4, Lc0/l;->n:I

    .line 1528
    .line 1529
    if-eq v5, v2, :cond_51

    .line 1530
    .line 1531
    iput v5, v4, Lc0/l;->n:I

    .line 1532
    .line 1533
    invoke-static {}, Lc0/i;->b()Landroid/media/metrics/NetworkEvent$Builder;

    .line 1534
    .line 1535
    .line 1536
    move-result-object v2

    .line 1537
    invoke-static {v2, v5}, Lc0/i;->c(Landroid/media/metrics/NetworkEvent$Builder;I)Landroid/media/metrics/NetworkEvent$Builder;

    .line 1538
    .line 1539
    .line 1540
    move-result-object v2

    .line 1541
    iget-wide v8, v4, Lc0/l;->e:J

    .line 1542
    .line 1543
    sub-long v8, v6, v8

    .line 1544
    .line 1545
    invoke-static {v2, v8, v9}, Lc0/i;->d(Landroid/media/metrics/NetworkEvent$Builder;J)Landroid/media/metrics/NetworkEvent$Builder;

    .line 1546
    .line 1547
    .line 1548
    move-result-object v2

    .line 1549
    invoke-static {v2}, Lc0/i;->e(Landroid/media/metrics/NetworkEvent$Builder;)Landroid/media/metrics/NetworkEvent;

    .line 1550
    .line 1551
    .line 1552
    move-result-object v2

    .line 1553
    iget-object v5, v4, Lc0/l;->b:Ljava/util/concurrent/Executor;

    .line 1554
    .line 1555
    new-instance v8, LG2/b;

    .line 1556
    .line 1557
    const/16 v9, 0x12

    .line 1558
    .line 1559
    invoke-direct {v8, v9, v4, v2}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 1560
    .line 1561
    .line 1562
    invoke-interface {v5, v8}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 1563
    .line 1564
    .line 1565
    :cond_51
    check-cast v3, Lb0/E;

    .line 1566
    .line 1567
    invoke-virtual {v3}, Lb0/E;->w()I

    .line 1568
    .line 1569
    .line 1570
    move-result v2

    .line 1571
    const/4 v9, 0x2

    .line 1572
    const/4 v12, 0x0

    .line 1573
    if-eq v2, v9, :cond_52

    .line 1574
    .line 1575
    iput-boolean v12, v4, Lc0/l;->v:Z

    .line 1576
    .line 1577
    :cond_52
    invoke-virtual {v3}, Lb0/E;->N()V

    .line 1578
    .line 1579
    .line 1580
    iget-object v2, v3, Lb0/E;->i0:Lb0/e0;

    .line 1581
    .line 1582
    iget-object v2, v2, Lb0/e0;->f:Lb0/j;

    .line 1583
    .line 1584
    if-nez v2, :cond_53

    .line 1585
    .line 1586
    iput-boolean v12, v4, Lc0/l;->x:Z

    .line 1587
    .line 1588
    const/16 v5, 0xa

    .line 1589
    .line 1590
    goto :goto_32

    .line 1591
    :cond_53
    iget-object v2, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 1592
    .line 1593
    const/16 v5, 0xa

    .line 1594
    .line 1595
    invoke-virtual {v2, v5}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 1596
    .line 1597
    .line 1598
    move-result v2

    .line 1599
    if-eqz v2, :cond_54

    .line 1600
    .line 1601
    const/4 v8, 0x1

    .line 1602
    iput-boolean v8, v4, Lc0/l;->x:Z

    .line 1603
    .line 1604
    :cond_54
    :goto_32
    invoke-virtual {v3}, Lb0/E;->w()I

    .line 1605
    .line 1606
    .line 1607
    move-result v2

    .line 1608
    iget-boolean v8, v4, Lc0/l;->v:Z

    .line 1609
    .line 1610
    if-eqz v8, :cond_55

    .line 1611
    .line 1612
    move v13, v11

    .line 1613
    :goto_33
    const/4 v14, 0x1

    .line 1614
    goto/16 :goto_35

    .line 1615
    .line 1616
    :cond_55
    iget-boolean v8, v4, Lc0/l;->x:Z

    .line 1617
    .line 1618
    if-eqz v8, :cond_56

    .line 1619
    .line 1620
    goto :goto_33

    .line 1621
    :cond_56
    if-ne v2, v15, :cond_57

    .line 1622
    .line 1623
    const/16 v13, 0xb

    .line 1624
    .line 1625
    goto :goto_33

    .line 1626
    :cond_57
    const/16 v13, 0xc

    .line 1627
    .line 1628
    const/4 v9, 0x2

    .line 1629
    if-ne v2, v9, :cond_5c

    .line 1630
    .line 1631
    iget v2, v4, Lc0/l;->m:I

    .line 1632
    .line 1633
    if-eqz v2, :cond_5b

    .line 1634
    .line 1635
    if-eq v2, v9, :cond_5b

    .line 1636
    .line 1637
    if-ne v2, v13, :cond_58

    .line 1638
    .line 1639
    goto :goto_34

    .line 1640
    :cond_58
    invoke-virtual {v3}, Lb0/E;->v()Z

    .line 1641
    .line 1642
    .line 1643
    move-result v2

    .line 1644
    if-nez v2, :cond_59

    .line 1645
    .line 1646
    move/from16 v13, v17

    .line 1647
    .line 1648
    goto :goto_33

    .line 1649
    :cond_59
    invoke-virtual {v3}, Lb0/E;->N()V

    .line 1650
    .line 1651
    .line 1652
    iget-object v2, v3, Lb0/E;->i0:Lb0/e0;

    .line 1653
    .line 1654
    iget v2, v2, Lb0/e0;->n:I

    .line 1655
    .line 1656
    if-eqz v2, :cond_5a

    .line 1657
    .line 1658
    move v13, v5

    .line 1659
    goto :goto_33

    .line 1660
    :cond_5a
    move/from16 v13, v18

    .line 1661
    .line 1662
    goto :goto_33

    .line 1663
    :cond_5b
    :goto_34
    move v13, v9

    .line 1664
    goto :goto_33

    .line 1665
    :cond_5c
    if-ne v2, v14, :cond_5f

    .line 1666
    .line 1667
    invoke-virtual {v3}, Lb0/E;->v()Z

    .line 1668
    .line 1669
    .line 1670
    move-result v2

    .line 1671
    if-nez v2, :cond_5d

    .line 1672
    .line 1673
    move v13, v15

    .line 1674
    goto :goto_33

    .line 1675
    :cond_5d
    invoke-virtual {v3}, Lb0/E;->N()V

    .line 1676
    .line 1677
    .line 1678
    iget-object v2, v3, Lb0/E;->i0:Lb0/e0;

    .line 1679
    .line 1680
    iget v2, v2, Lb0/e0;->n:I

    .line 1681
    .line 1682
    if-eqz v2, :cond_5e

    .line 1683
    .line 1684
    move/from16 v13, v21

    .line 1685
    .line 1686
    goto :goto_33

    .line 1687
    :cond_5e
    move v13, v14

    .line 1688
    goto :goto_33

    .line 1689
    :cond_5f
    const/4 v14, 0x1

    .line 1690
    if-ne v2, v14, :cond_60

    .line 1691
    .line 1692
    iget v2, v4, Lc0/l;->m:I

    .line 1693
    .line 1694
    if-eqz v2, :cond_60

    .line 1695
    .line 1696
    goto :goto_35

    .line 1697
    :cond_60
    iget v13, v4, Lc0/l;->m:I

    .line 1698
    .line 1699
    :goto_35
    iget v2, v4, Lc0/l;->m:I

    .line 1700
    .line 1701
    if-eq v2, v13, :cond_61

    .line 1702
    .line 1703
    iput v13, v4, Lc0/l;->m:I

    .line 1704
    .line 1705
    iput-boolean v14, v4, Lc0/l;->B:Z

    .line 1706
    .line 1707
    invoke-static {}, Lc0/i;->n()Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 1708
    .line 1709
    .line 1710
    move-result-object v2

    .line 1711
    iget v3, v4, Lc0/l;->m:I

    .line 1712
    .line 1713
    invoke-static {v2, v3}, Lc0/i;->o(Landroid/media/metrics/PlaybackStateEvent$Builder;I)Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 1714
    .line 1715
    .line 1716
    move-result-object v2

    .line 1717
    iget-wide v8, v4, Lc0/l;->e:J

    .line 1718
    .line 1719
    sub-long/2addr v6, v8

    .line 1720
    invoke-static {v2, v6, v7}, Lc0/i;->p(Landroid/media/metrics/PlaybackStateEvent$Builder;J)Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 1721
    .line 1722
    .line 1723
    move-result-object v2

    .line 1724
    invoke-static {v2}, Lc0/i;->q(Landroid/media/metrics/PlaybackStateEvent$Builder;)Landroid/media/metrics/PlaybackStateEvent;

    .line 1725
    .line 1726
    .line 1727
    move-result-object v2

    .line 1728
    iget-object v3, v4, Lc0/l;->b:Ljava/util/concurrent/Executor;

    .line 1729
    .line 1730
    new-instance v5, LG2/b;

    .line 1731
    .line 1732
    const/16 v6, 0x15

    .line 1733
    .line 1734
    invoke-direct {v5, v6, v4, v2}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 1735
    .line 1736
    .line 1737
    invoke-interface {v3, v5}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 1738
    .line 1739
    .line 1740
    :cond_61
    iget-object v0, v0, LU/n;->a:Landroid/util/SparseBooleanArray;

    .line 1741
    .line 1742
    const/16 v2, 0x404

    .line 1743
    .line 1744
    invoke-virtual {v0, v2}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 1745
    .line 1746
    .line 1747
    move-result v0

    .line 1748
    if-eqz v0, :cond_65

    .line 1749
    .line 1750
    iget-object v3, v4, Lc0/l;->c:Lc0/h;

    .line 1751
    .line 1752
    invoke-virtual {v10, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 1753
    .line 1754
    .line 1755
    move-result-object v0

    .line 1756
    check-cast v0, Lc0/a;

    .line 1757
    .line 1758
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1759
    .line 1760
    .line 1761
    monitor-enter v3

    .line 1762
    :try_start_4
    iget-object v2, v3, Lc0/h;->f:Ljava/lang/String;

    .line 1763
    .line 1764
    if-eqz v2, :cond_62

    .line 1765
    .line 1766
    iget-object v4, v3, Lc0/h;->c:Ljava/util/HashMap;

    .line 1767
    .line 1768
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1769
    .line 1770
    .line 1771
    move-result-object v2

    .line 1772
    check-cast v2, Lc0/g;

    .line 1773
    .line 1774
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1775
    .line 1776
    .line 1777
    invoke-virtual {v3, v2}, Lc0/h;->a(Lc0/g;)V

    .line 1778
    .line 1779
    .line 1780
    goto :goto_36

    .line 1781
    :catchall_2
    move-exception v0

    .line 1782
    goto :goto_38

    .line 1783
    :cond_62
    :goto_36
    iget-object v2, v3, Lc0/h;->c:Ljava/util/HashMap;

    .line 1784
    .line 1785
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 1786
    .line 1787
    .line 1788
    move-result-object v2

    .line 1789
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1790
    .line 1791
    .line 1792
    move-result-object v2

    .line 1793
    :cond_63
    :goto_37
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1794
    .line 1795
    .line 1796
    move-result v4

    .line 1797
    if-eqz v4, :cond_64

    .line 1798
    .line 1799
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1800
    .line 1801
    .line 1802
    move-result-object v4

    .line 1803
    check-cast v4, Lc0/g;

    .line 1804
    .line 1805
    invoke-interface {v2}, Ljava/util/Iterator;->remove()V

    .line 1806
    .line 1807
    .line 1808
    iget-boolean v5, v4, Lc0/g;->e:Z

    .line 1809
    .line 1810
    if-eqz v5, :cond_63

    .line 1811
    .line 1812
    iget-object v5, v3, Lc0/h;->d:Lc0/l;

    .line 1813
    .line 1814
    if-eqz v5, :cond_63

    .line 1815
    .line 1816
    iget-object v4, v4, Lc0/g;->a:Ljava/lang/String;

    .line 1817
    .line 1818
    invoke-virtual {v5, v0, v4}, Lc0/l;->d(Lc0/a;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 1819
    .line 1820
    .line 1821
    goto :goto_37

    .line 1822
    :cond_64
    monitor-exit v3

    .line 1823
    return-void

    .line 1824
    :goto_38
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 1825
    throw v0

    .line 1826
    :cond_65
    :goto_39
    return-void

    .line 1827
    :pswitch_data_0
    .packed-switch 0x1772
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    :pswitch_data_1
    .packed-switch 0x1772
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_8
        :pswitch_b
        :pswitch_8
        :pswitch_a
        :pswitch_9
    .end packed-switch
.end method

.method public accept(Lio/sentry/ITransaction;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc0/b;->k:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/gestures/SentryGestureListener;

    iget-object v1, p0, Lc0/b;->l:Ljava/lang/Object;

    check-cast v1, Lio/sentry/IScope;

    invoke-static {v1, p1, v0}, Lio/sentry/android/core/internal/gestures/SentryGestureListener;->d(Lio/sentry/IScope;Lio/sentry/ITransaction;Lio/sentry/android/core/internal/gestures/SentryGestureListener;)V

    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, Lc0/b;->k:Ljava/lang/Object;

    check-cast v0, Lg0/e;

    iget-object v1, p0, Lc0/b;->l:Ljava/lang/Object;

    check-cast v1, Lo0/g;

    check-cast p1, Lr0/H;

    .line 2
    iget v2, v0, Lg0/e;->a:I

    iget-object v0, v0, Lg0/e;->b:Lr0/B;

    invoke-interface {p1, v2, v0, v1}, Lr0/H;->C(ILr0/B;Lo0/g;)V

    return-void
.end method

.method public b(Ljava/lang/Object;)I
    .locals 5

    .line 1
    iget-object v0, p0, Lc0/b;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/Context;

    .line 4
    .line 5
    iget-object v1, p0, Lc0/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LU/p;

    .line 8
    .line 9
    check-cast p1, Lk0/n;

    .line 10
    .line 11
    iget-object v2, p1, Lk0/n;->b:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v3, v1, LU/p;->n:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x0

    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    invoke-static {v1}, Lk0/w;->c(LU/p;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return v4

    .line 34
    :cond_1
    :goto_0
    invoke-virtual {p1, v0, v1, v4}, Lk0/n;->c(Landroid/content/Context;LU/p;Z)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Lk0/n;->d(LU/p;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    const/4 p1, 0x1

    .line 47
    return p1

    .line 48
    :cond_2
    return v4
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lc0/b;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lc0/a;

    .line 4
    .line 5
    iget-object v1, p0, Lc0/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lo0/g;

    .line 8
    .line 9
    check-cast p1, Lc0/l;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v2, v0, Lc0/a;->d:Lr0/B;

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v3, Lc0/k;

    .line 20
    .line 21
    iget-object v4, v1, Lo0/g;->p:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v4, LU/p;

    .line 24
    .line 25
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget v5, v1, Lo0/g;->m:I

    .line 29
    .line 30
    iget-object v6, p1, Lc0/l;->c:Lc0/h;

    .line 31
    .line 32
    iget-object v0, v0, Lc0/a;->b:LU/T;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v6, v0, v2}, Lc0/h;->c(LU/T;Lr0/B;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-direct {v3, v4, v5, v0}, Lc0/k;-><init>(LU/p;ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget v0, v1, Lo0/g;->l:I

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    if-eq v0, v1, :cond_2

    .line 50
    .line 51
    const/4 v1, 0x2

    .line 52
    if-eq v0, v1, :cond_3

    .line 53
    .line 54
    const/4 v1, 0x3

    .line 55
    if-eq v0, v1, :cond_1

    .line 56
    .line 57
    :goto_0
    return-void

    .line 58
    :cond_1
    iput-object v3, p1, Lc0/l;->r:Lc0/k;

    .line 59
    .line 60
    return-void

    .line 61
    :cond_2
    iput-object v3, p1, Lc0/l;->q:Lc0/k;

    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    iput-object v3, p1, Lc0/l;->p:Lc0/k;

    .line 65
    .line 66
    return-void
.end method

.method public run(Lio/sentry/IScope;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc0/b;->k:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/gestures/SentryGestureListener;

    iget-object v1, p0, Lc0/b;->l:Ljava/lang/Object;

    check-cast v1, Lio/sentry/ITransaction;

    invoke-static {p1, v1, v0}, Lio/sentry/android/core/internal/gestures/SentryGestureListener;->a(Lio/sentry/IScope;Lio/sentry/ITransaction;Lio/sentry/android/core/internal/gestures/SentryGestureListener;)V

    return-void
.end method
