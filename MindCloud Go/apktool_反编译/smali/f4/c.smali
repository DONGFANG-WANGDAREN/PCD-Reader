.class public final synthetic Lf4/c;
.super LK3/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;III)V
    .locals 0

    .line 1
    iput p8, p0, Lf4/c;->s:I

    invoke-direct/range {p0 .. p7}, LK3/h;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lf4/c;->s:I

    .line 4
    .line 5
    sget-object v2, Lw3/h;->a:Lw3/h;

    .line 6
    .line 7
    const-string v3, "emitLog"

    .line 8
    .line 9
    const-string v4, "code is required"

    .line 10
    .line 11
    const-string v5, "code"

    .line 12
    .line 13
    const-string v6, "emitError"

    .line 14
    .line 15
    const-string v7, "setAudioContext"

    .line 16
    .line 17
    const-string v8, "message"

    .line 18
    .line 19
    const-string v9, "message is required"

    .line 20
    .line 21
    const/4 v10, 0x0

    .line 22
    iget-object v11, v1, LK3/c;->l:Ljava/lang/Object;

    .line 23
    .line 24
    const-string v12, "p1"

    .line 25
    .line 26
    const-string v13, "p0"

    .line 27
    .line 28
    const/4 v14, 0x1

    .line 29
    packed-switch v0, :pswitch_data_0

    .line 30
    .line 31
    .line 32
    move-object/from16 v0, p1

    .line 33
    .line 34
    check-cast v0, Lh3/m;

    .line 35
    .line 36
    move-object/from16 v15, p2

    .line 37
    .line 38
    check-cast v15, Lh3/o;

    .line 39
    .line 40
    invoke-static {v0, v13}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v15, v12}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    check-cast v11, Lf4/d;

    .line 47
    .line 48
    iget-object v12, v11, Lf4/d;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 49
    .line 50
    iget-object v13, v0, Lh3/m;->a:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v13, :cond_b

    .line 53
    .line 54
    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    .line 55
    .line 56
    .line 57
    move-result v16

    .line 58
    sparse-switch v16, :sswitch_data_0

    .line 59
    .line 60
    .line 61
    goto/16 :goto_2

    .line 62
    .line 63
    :sswitch_0
    invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-nez v3, :cond_0

    .line 68
    .line 69
    goto/16 :goto_2

    .line 70
    .line 71
    :cond_0
    invoke-virtual {v11}, Lf4/d;->a()Landroid/media/AudioManager;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    iget-object v4, v11, Lf4/d;->p:Lf4/a;

    .line 76
    .line 77
    iget v4, v4, Lf4/a;->f:I

    .line 78
    .line 79
    invoke-virtual {v3, v4}, Landroid/media/AudioManager;->setMode(I)V

    .line 80
    .line 81
    .line 82
    iget-object v4, v11, Lf4/d;->p:Lf4/a;

    .line 83
    .line 84
    iget-boolean v4, v4, Lf4/a;->a:Z

    .line 85
    .line 86
    invoke-virtual {v3, v4}, Landroid/media/AudioManager;->setSpeakerphoneOn(Z)V

    .line 87
    .line 88
    .line 89
    invoke-static {v0}, La/a;->a(Lh3/m;)Lf4/a;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iput-object v0, v11, Lf4/d;->p:Lf4/a;

    .line 94
    .line 95
    goto/16 :goto_1

    .line 96
    .line 97
    :sswitch_1
    invoke-virtual {v13, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-nez v3, :cond_1

    .line 102
    .line 103
    goto/16 :goto_2

    .line 104
    .line 105
    :cond_1
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    check-cast v3, Ljava/lang/String;

    .line 110
    .line 111
    if-eqz v3, :cond_4

    .line 112
    .line 113
    invoke-virtual {v0, v8}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Ljava/lang/String;

    .line 118
    .line 119
    if-eqz v0, :cond_3

    .line 120
    .line 121
    iget-object v4, v11, Lf4/d;->k:Ld2/j;

    .line 122
    .line 123
    if-eqz v4, :cond_2

    .line 124
    .line 125
    iget-object v4, v4, Ld2/j;->m:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v4, Lh3/g;

    .line 128
    .line 129
    if-eqz v4, :cond_9

    .line 130
    .line 131
    invoke-virtual {v4, v3, v0, v10}, Lh3/g;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_2
    const-string v0, "globalEvents"

    .line 136
    .line 137
    invoke-static {v0}, LK3/i;->g(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw v10

    .line 141
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 142
    .line 143
    invoke-direct {v0, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw v0

    .line 147
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 148
    .line 149
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw v0

    .line 153
    :sswitch_2
    const-string v0, "init"

    .line 154
    .line 155
    invoke-virtual {v13, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-nez v0, :cond_5

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_5
    invoke-virtual {v12}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    const-string v3, "<get-values>(...)"

    .line 167
    .line 168
    invoke-static {v0, v3}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    if-eqz v3, :cond_7

    .line 180
    .line 181
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    check-cast v3, Lg4/m;

    .line 186
    .line 187
    invoke-virtual {v3}, Lg4/m;->e()V

    .line 188
    .line 189
    .line 190
    iget-object v3, v3, Lg4/m;->b:Ld2/j;

    .line 191
    .line 192
    iget-object v4, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v4, Lh3/g;

    .line 195
    .line 196
    if-eqz v4, :cond_6

    .line 197
    .line 198
    invoke-virtual {v4}, Lh3/g;->a()V

    .line 199
    .line 200
    .line 201
    iput-object v10, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 202
    .line 203
    :cond_6
    iget-object v3, v3, Ld2/j;->l:Ljava/lang/Object;

    .line 204
    .line 205
    check-cast v3, LC1/i;

    .line 206
    .line 207
    invoke-virtual {v3, v10}, LC1/i;->b0(Lh3/h;)V

    .line 208
    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_7
    invoke-virtual {v12}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 212
    .line 213
    .line 214
    goto :goto_1

    .line 215
    :sswitch_3
    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    if-nez v3, :cond_8

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_8
    invoke-virtual {v0, v8}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    check-cast v0, Ljava/lang/String;

    .line 227
    .line 228
    if-eqz v0, :cond_a

    .line 229
    .line 230
    invoke-virtual {v11, v0}, Lf4/d;->b(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    :cond_9
    :goto_1
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-interface {v15, v0}, Lh3/o;->c(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    goto :goto_3

    .line 241
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 242
    .line 243
    invoke-direct {v0, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    throw v0

    .line 247
    :cond_b
    :goto_2
    invoke-interface {v15}, Lh3/o;->a()V

    .line 248
    .line 249
    .line 250
    :goto_3
    return-object v2

    .line 251
    :pswitch_0
    move-object/from16 v0, p1

    .line 252
    .line 253
    check-cast v0, Lh3/m;

    .line 254
    .line 255
    move-object/from16 v15, p2

    .line 256
    .line 257
    check-cast v15, Lh3/o;

    .line 258
    .line 259
    invoke-static {v0, v13}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    invoke-static {v15, v12}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    check-cast v11, Lf4/d;

    .line 266
    .line 267
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 268
    .line 269
    .line 270
    move-result-object v12

    .line 271
    iget-object v13, v11, Lf4/d;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 272
    .line 273
    move-object/from16 v16, v10

    .line 274
    .line 275
    const-string v10, "playerId"

    .line 276
    .line 277
    invoke-virtual {v0, v10}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v10

    .line 281
    iget-object v14, v0, Lh3/m;->a:Ljava/lang/String;

    .line 282
    .line 283
    check-cast v10, Ljava/lang/String;

    .line 284
    .line 285
    if-nez v10, :cond_c

    .line 286
    .line 287
    goto :goto_4

    .line 288
    :cond_c
    const-string v1, "create"

    .line 289
    .line 290
    invoke-static {v14, v1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    if-eqz v1, :cond_f

    .line 295
    .line 296
    new-instance v0, Ld2/j;

    .line 297
    .line 298
    new-instance v1, LC1/i;

    .line 299
    .line 300
    iget-object v3, v11, Lf4/d;->m:Lh3/f;

    .line 301
    .line 302
    if-eqz v3, :cond_e

    .line 303
    .line 304
    const-string v4, "xyz.luan/audioplayers/events/"

    .line 305
    .line 306
    invoke-virtual {v4, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    invoke-direct {v1, v3, v4}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    invoke-direct {v0, v1}, Ld2/j;-><init>(LC1/i;)V

    .line 314
    .line 315
    .line 316
    new-instance v1, Lg4/m;

    .line 317
    .line 318
    iget-object v3, v11, Lf4/d;->p:Lf4/a;

    .line 319
    .line 320
    invoke-static {v3}, Lf4/a;->b(Lf4/a;)Lf4/a;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    iget-object v4, v11, Lf4/d;->n:Ld2/j;

    .line 325
    .line 326
    if-eqz v4, :cond_d

    .line 327
    .line 328
    invoke-direct {v1, v11, v0, v3, v4}, Lg4/m;-><init>(Lf4/d;Ld2/j;Lf4/a;Ld2/j;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v13, v10, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    invoke-interface {v15, v12}, Lh3/o;->c(Ljava/lang/Object;)V

    .line 335
    .line 336
    .line 337
    :goto_4
    move-object/from16 v17, v2

    .line 338
    .line 339
    goto/16 :goto_e

    .line 340
    .line 341
    :cond_d
    const-string v0, "soundPoolManager"

    .line 342
    .line 343
    invoke-static {v0}, LK3/i;->g(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    throw v16

    .line 347
    :cond_e
    const-string v0, "binaryMessenger"

    .line 348
    .line 349
    invoke-static {v0}, LK3/i;->g(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    throw v16

    .line 353
    :cond_f
    invoke-virtual {v13, v10}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    check-cast v1, Lg4/m;

    .line 358
    .line 359
    if-eqz v1, :cond_3d

    .line 360
    .line 361
    iget-object v11, v1, Lg4/m;->b:Ld2/j;

    .line 362
    .line 363
    move-object/from16 v17, v2

    .line 364
    .line 365
    const-string v2, "AndroidAudioError"

    .line 366
    .line 367
    if-eqz v14, :cond_3c

    .line 368
    .line 369
    :try_start_0
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 370
    .line 371
    .line 372
    move-result v18

    .line 373
    const/16 v19, 0x0

    .line 374
    .line 375
    const/16 v20, 0x2e

    .line 376
    .line 377
    sparse-switch v18, :sswitch_data_1

    .line 378
    .line 379
    .line 380
    goto/16 :goto_c

    .line 381
    .line 382
    :sswitch_4
    const-string v3, "setReleaseMode"

    .line 383
    .line 384
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-result v3

    .line 388
    if-nez v3, :cond_10

    .line 389
    .line 390
    goto/16 :goto_c

    .line 391
    .line 392
    :cond_10
    const-string v3, "releaseMode"

    .line 393
    .line 394
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    check-cast v0, Ljava/lang/String;

    .line 399
    .line 400
    if-nez v0, :cond_11

    .line 401
    .line 402
    move-object/from16 v10, v16

    .line 403
    .line 404
    goto :goto_5

    .line 405
    :cond_11
    const/4 v3, 0x1

    .line 406
    new-array v4, v3, [C

    .line 407
    .line 408
    aput-char v20, v4, v19

    .line 409
    .line 410
    invoke-static {v0, v4}, LT3/o;->g0(Ljava/lang/String;[C)Ljava/util/List;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    invoke-static {v0}, Lx3/g;->x(Ljava/util/List;)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    check-cast v0, Ljava/lang/String;

    .line 419
    .line 420
    invoke-static {v0}, La/a;->f0(Ljava/lang/String;)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    invoke-static {v0}, Lf4/f;->valueOf(Ljava/lang/String;)Lf4/f;

    .line 425
    .line 426
    .line 427
    move-result-object v10

    .line 428
    :goto_5
    if-eqz v10, :cond_13

    .line 429
    .line 430
    iget-object v0, v1, Lg4/m;->j:Lf4/f;

    .line 431
    .line 432
    if-eq v0, v10, :cond_38

    .line 433
    .line 434
    iput-object v10, v1, Lg4/m;->j:Lf4/f;

    .line 435
    .line 436
    iget-boolean v0, v1, Lg4/m;->l:Z

    .line 437
    .line 438
    if-nez v0, :cond_38

    .line 439
    .line 440
    iget-object v0, v1, Lg4/m;->e:Lg4/g;

    .line 441
    .line 442
    if-eqz v0, :cond_38

    .line 443
    .line 444
    sget-object v1, Lf4/f;->l:Lf4/f;

    .line 445
    .line 446
    if-ne v10, v1, :cond_12

    .line 447
    .line 448
    const/4 v14, 0x1

    .line 449
    goto :goto_6

    .line 450
    :cond_12
    move/from16 v14, v19

    .line 451
    .line 452
    :goto_6
    invoke-interface {v0, v14}, Lg4/g;->h(Z)V

    .line 453
    .line 454
    .line 455
    goto/16 :goto_a

    .line 456
    .line 457
    :cond_13
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 458
    .line 459
    const-string v1, "releaseMode is required"

    .line 460
    .line 461
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 462
    .line 463
    .line 464
    throw v0

    .line 465
    :catch_0
    move-exception v0

    .line 466
    goto/16 :goto_d

    .line 467
    .line 468
    :sswitch_5
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    move-result v3

    .line 472
    if-nez v3, :cond_14

    .line 473
    .line 474
    goto/16 :goto_c

    .line 475
    .line 476
    :cond_14
    invoke-static {v0}, La/a;->a(Lh3/m;)Lf4/a;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    invoke-virtual {v1, v0}, Lg4/m;->l(Lf4/a;)V

    .line 481
    .line 482
    .line 483
    goto/16 :goto_a

    .line 484
    .line 485
    :sswitch_6
    const-string v3, "setSourceBytes"

    .line 486
    .line 487
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 488
    .line 489
    .line 490
    move-result v3

    .line 491
    if-nez v3, :cond_15

    .line 492
    .line 493
    goto/16 :goto_c

    .line 494
    .line 495
    :cond_15
    const-string v3, "bytes"

    .line 496
    .line 497
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    check-cast v0, [B

    .line 502
    .line 503
    if-eqz v0, :cond_16

    .line 504
    .line 505
    new-instance v3, Lh4/b;

    .line 506
    .line 507
    invoke-direct {v3, v0}, Lh4/b;-><init>([B)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v1, v3}, Lg4/m;->i(Lh4/c;)V

    .line 511
    .line 512
    .line 513
    goto/16 :goto_a

    .line 514
    .line 515
    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 516
    .line 517
    const-string v1, "bytes are required"

    .line 518
    .line 519
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    throw v0

    .line 523
    :sswitch_7
    const-string v0, "dispose"

    .line 524
    .line 525
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    move-result v0

    .line 529
    if-nez v0, :cond_17

    .line 530
    .line 531
    goto/16 :goto_c

    .line 532
    .line 533
    :cond_17
    invoke-virtual {v1}, Lg4/m;->e()V

    .line 534
    .line 535
    .line 536
    iget-object v0, v11, Ld2/j;->m:Ljava/lang/Object;

    .line 537
    .line 538
    check-cast v0, Lh3/g;

    .line 539
    .line 540
    if-eqz v0, :cond_18

    .line 541
    .line 542
    invoke-virtual {v0}, Lh3/g;->a()V

    .line 543
    .line 544
    .line 545
    move-object/from16 v0, v16

    .line 546
    .line 547
    iput-object v0, v11, Ld2/j;->m:Ljava/lang/Object;

    .line 548
    .line 549
    :cond_18
    iget-object v0, v11, Ld2/j;->l:Ljava/lang/Object;

    .line 550
    .line 551
    check-cast v0, LC1/i;

    .line 552
    .line 553
    const/4 v1, 0x0

    .line 554
    invoke-virtual {v0, v1}, LC1/i;->b0(Lh3/h;)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {v13, v10}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    goto/16 :goto_a

    .line 561
    .line 562
    :sswitch_8
    const-string v0, "release"

    .line 563
    .line 564
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 565
    .line 566
    .line 567
    move-result v0

    .line 568
    if-nez v0, :cond_19

    .line 569
    .line 570
    goto/16 :goto_c

    .line 571
    .line 572
    :cond_19
    invoke-virtual {v1}, Lg4/m;->e()V

    .line 573
    .line 574
    .line 575
    goto/16 :goto_a

    .line 576
    .line 577
    :sswitch_9
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    move-result v3

    .line 581
    if-nez v3, :cond_1a

    .line 582
    .line 583
    goto/16 :goto_c

    .line 584
    .line 585
    :cond_1a
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v3

    .line 589
    check-cast v3, Ljava/lang/String;

    .line 590
    .line 591
    if-eqz v3, :cond_1c

    .line 592
    .line 593
    invoke-virtual {v0, v8}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v0

    .line 597
    check-cast v0, Ljava/lang/String;

    .line 598
    .line 599
    if-eqz v0, :cond_1b

    .line 600
    .line 601
    iget-object v1, v1, Lg4/m;->a:Lf4/d;

    .line 602
    .line 603
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 604
    .line 605
    .line 606
    iget-object v1, v11, Ld2/j;->m:Ljava/lang/Object;

    .line 607
    .line 608
    check-cast v1, Lh3/g;

    .line 609
    .line 610
    if-eqz v1, :cond_38

    .line 611
    .line 612
    const/4 v4, 0x0

    .line 613
    invoke-virtual {v1, v3, v0, v4}, Lh3/g;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 614
    .line 615
    .line 616
    goto/16 :goto_a

    .line 617
    .line 618
    :cond_1b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 619
    .line 620
    invoke-direct {v0, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 621
    .line 622
    .line 623
    throw v0

    .line 624
    :cond_1c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 625
    .line 626
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    throw v0

    .line 630
    :sswitch_a
    const-string v3, "setVolume"

    .line 631
    .line 632
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 633
    .line 634
    .line 635
    move-result v3

    .line 636
    if-nez v3, :cond_1d

    .line 637
    .line 638
    goto/16 :goto_c

    .line 639
    .line 640
    :cond_1d
    const-string v3, "volume"

    .line 641
    .line 642
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v0

    .line 646
    check-cast v0, Ljava/lang/Double;

    .line 647
    .line 648
    if-eqz v0, :cond_1f

    .line 649
    .line 650
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 651
    .line 652
    .line 653
    move-result-wide v3

    .line 654
    double-to-float v0, v3

    .line 655
    iget v3, v1, Lg4/m;->g:F

    .line 656
    .line 657
    cmpg-float v3, v3, v0

    .line 658
    .line 659
    if-nez v3, :cond_1e

    .line 660
    .line 661
    goto/16 :goto_a

    .line 662
    .line 663
    :cond_1e
    iput v0, v1, Lg4/m;->g:F

    .line 664
    .line 665
    iget-boolean v3, v1, Lg4/m;->l:Z

    .line 666
    .line 667
    if-nez v3, :cond_38

    .line 668
    .line 669
    iget-object v3, v1, Lg4/m;->e:Lg4/g;

    .line 670
    .line 671
    if-eqz v3, :cond_38

    .line 672
    .line 673
    iget v1, v1, Lg4/m;->h:F

    .line 674
    .line 675
    invoke-static {v3, v0, v1}, Lg4/m;->j(Lg4/g;FF)V

    .line 676
    .line 677
    .line 678
    goto/16 :goto_a

    .line 679
    .line 680
    :cond_1f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 681
    .line 682
    const-string v1, "volume is required"

    .line 683
    .line 684
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 685
    .line 686
    .line 687
    throw v0

    .line 688
    :sswitch_b
    const-string v0, "pause"

    .line 689
    .line 690
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 691
    .line 692
    .line 693
    move-result v0

    .line 694
    if-nez v0, :cond_20

    .line 695
    .line 696
    goto/16 :goto_c

    .line 697
    .line 698
    :cond_20
    invoke-virtual {v1}, Lg4/m;->d()V

    .line 699
    .line 700
    .line 701
    goto/16 :goto_a

    .line 702
    .line 703
    :sswitch_c
    move-object/from16 v4, v16

    .line 704
    .line 705
    const-string v0, "getDuration"

    .line 706
    .line 707
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 708
    .line 709
    .line 710
    move-result v0

    .line 711
    if-nez v0, :cond_21

    .line 712
    .line 713
    goto/16 :goto_c

    .line 714
    .line 715
    :cond_21
    iget-boolean v0, v1, Lg4/m;->m:Z

    .line 716
    .line 717
    if-eqz v0, :cond_22

    .line 718
    .line 719
    iget-object v0, v1, Lg4/m;->e:Lg4/g;

    .line 720
    .line 721
    if-eqz v0, :cond_22

    .line 722
    .line 723
    invoke-interface {v0}, Lg4/g;->getDuration()Ljava/lang/Integer;

    .line 724
    .line 725
    .line 726
    move-result-object v10

    .line 727
    goto :goto_7

    .line 728
    :cond_22
    move-object v10, v4

    .line 729
    :goto_7
    invoke-interface {v15, v10}, Lh3/o;->c(Ljava/lang/Object;)V

    .line 730
    .line 731
    .line 732
    goto/16 :goto_e

    .line 733
    .line 734
    :sswitch_d
    const-string v0, "stop"

    .line 735
    .line 736
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 737
    .line 738
    .line 739
    move-result v0

    .line 740
    if-nez v0, :cond_23

    .line 741
    .line 742
    goto/16 :goto_c

    .line 743
    .line 744
    :cond_23
    invoke-virtual {v1}, Lg4/m;->k()V

    .line 745
    .line 746
    .line 747
    goto/16 :goto_a

    .line 748
    .line 749
    :sswitch_e
    const-string v3, "seek"

    .line 750
    .line 751
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 752
    .line 753
    .line 754
    move-result v3

    .line 755
    if-nez v3, :cond_24

    .line 756
    .line 757
    goto/16 :goto_c

    .line 758
    .line 759
    :cond_24
    const-string v3, "position"

    .line 760
    .line 761
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 762
    .line 763
    .line 764
    move-result-object v0

    .line 765
    check-cast v0, Ljava/lang/Integer;

    .line 766
    .line 767
    if-eqz v0, :cond_28

    .line 768
    .line 769
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 770
    .line 771
    .line 772
    move-result v0

    .line 773
    iget-boolean v3, v1, Lg4/m;->m:Z

    .line 774
    .line 775
    if-eqz v3, :cond_27

    .line 776
    .line 777
    iget-object v3, v1, Lg4/m;->e:Lg4/g;

    .line 778
    .line 779
    if-eqz v3, :cond_25

    .line 780
    .line 781
    invoke-interface {v3}, Lg4/g;->N()Z

    .line 782
    .line 783
    .line 784
    move-result v3

    .line 785
    const/4 v4, 0x1

    .line 786
    if-ne v3, v4, :cond_25

    .line 787
    .line 788
    goto :goto_8

    .line 789
    :cond_25
    iget-object v3, v1, Lg4/m;->e:Lg4/g;

    .line 790
    .line 791
    if-eqz v3, :cond_26

    .line 792
    .line 793
    invoke-interface {v3, v0}, Lg4/g;->Q(I)V

    .line 794
    .line 795
    .line 796
    :cond_26
    const/4 v0, -0x1

    .line 797
    :cond_27
    :goto_8
    iput v0, v1, Lg4/m;->o:I

    .line 798
    .line 799
    goto/16 :goto_a

    .line 800
    .line 801
    :cond_28
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 802
    .line 803
    const-string v1, "position is required"

    .line 804
    .line 805
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 806
    .line 807
    .line 808
    throw v0

    .line 809
    :sswitch_f
    const-string v3, "setSourceUrl"

    .line 810
    .line 811
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 812
    .line 813
    .line 814
    move-result v3

    .line 815
    if-nez v3, :cond_29

    .line 816
    .line 817
    goto/16 :goto_c

    .line 818
    .line 819
    :cond_29
    const-string v3, "url"

    .line 820
    .line 821
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 822
    .line 823
    .line 824
    move-result-object v3

    .line 825
    check-cast v3, Ljava/lang/String;

    .line 826
    .line 827
    if-eqz v3, :cond_2b

    .line 828
    .line 829
    const-string v4, "isLocal"

    .line 830
    .line 831
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 832
    .line 833
    .line 834
    move-result-object v0

    .line 835
    check-cast v0, Ljava/lang/Boolean;

    .line 836
    .line 837
    if-eqz v0, :cond_2a

    .line 838
    .line 839
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 840
    .line 841
    .line 842
    move-result v19
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 843
    :cond_2a
    move/from16 v0, v19

    .line 844
    .line 845
    :try_start_1
    new-instance v4, Lh4/d;

    .line 846
    .line 847
    invoke-direct {v4, v3, v0}, Lh4/d;-><init>(Ljava/lang/String;Z)V

    .line 848
    .line 849
    .line 850
    invoke-virtual {v1, v4}, Lg4/m;->i(Lh4/c;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 851
    .line 852
    .line 853
    goto/16 :goto_a

    .line 854
    .line 855
    :catch_1
    move-exception v0

    .line 856
    :try_start_2
    const-string v1, "Failed to set source. For troubleshooting, see: https://github.com/bluefireteam/audioplayers/blob/main/troubleshooting.md"

    .line 857
    .line 858
    invoke-interface {v15, v2, v1, v0}, Lh3/o;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 859
    .line 860
    .line 861
    goto/16 :goto_e

    .line 862
    .line 863
    :cond_2b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 864
    .line 865
    const-string v1, "url is required"

    .line 866
    .line 867
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 868
    .line 869
    .line 870
    throw v0

    .line 871
    :sswitch_10
    const-string v3, "setPlaybackRate"

    .line 872
    .line 873
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 874
    .line 875
    .line 876
    move-result v3

    .line 877
    if-nez v3, :cond_2c

    .line 878
    .line 879
    goto/16 :goto_c

    .line 880
    .line 881
    :cond_2c
    const-string v3, "playbackRate"

    .line 882
    .line 883
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 884
    .line 885
    .line 886
    move-result-object v0

    .line 887
    check-cast v0, Ljava/lang/Double;

    .line 888
    .line 889
    if-eqz v0, :cond_2e

    .line 890
    .line 891
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 892
    .line 893
    .line 894
    move-result-wide v3

    .line 895
    double-to-float v0, v3

    .line 896
    iget v3, v1, Lg4/m;->i:F

    .line 897
    .line 898
    cmpg-float v3, v3, v0

    .line 899
    .line 900
    if-nez v3, :cond_2d

    .line 901
    .line 902
    goto/16 :goto_a

    .line 903
    .line 904
    :cond_2d
    iput v0, v1, Lg4/m;->i:F

    .line 905
    .line 906
    iget-boolean v3, v1, Lg4/m;->n:Z

    .line 907
    .line 908
    if-eqz v3, :cond_38

    .line 909
    .line 910
    iget-object v1, v1, Lg4/m;->e:Lg4/g;

    .line 911
    .line 912
    if-eqz v1, :cond_38

    .line 913
    .line 914
    invoke-interface {v1, v0}, Lg4/g;->O(F)V

    .line 915
    .line 916
    .line 917
    goto/16 :goto_a

    .line 918
    .line 919
    :cond_2e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 920
    .line 921
    const-string v1, "playbackRate is required"

    .line 922
    .line 923
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 924
    .line 925
    .line 926
    throw v0

    .line 927
    :sswitch_11
    const-string v0, "resume"

    .line 928
    .line 929
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 930
    .line 931
    .line 932
    move-result v0

    .line 933
    if-nez v0, :cond_2f

    .line 934
    .line 935
    goto/16 :goto_c

    .line 936
    .line 937
    :cond_2f
    iget-boolean v0, v1, Lg4/m;->n:Z

    .line 938
    .line 939
    if-nez v0, :cond_38

    .line 940
    .line 941
    iget-boolean v0, v1, Lg4/m;->l:Z

    .line 942
    .line 943
    if-nez v0, :cond_38

    .line 944
    .line 945
    const/4 v3, 0x1

    .line 946
    iput-boolean v3, v1, Lg4/m;->n:Z

    .line 947
    .line 948
    iget-object v0, v1, Lg4/m;->e:Lg4/g;

    .line 949
    .line 950
    if-nez v0, :cond_30

    .line 951
    .line 952
    invoke-virtual {v1}, Lg4/m;->b()Lg4/g;

    .line 953
    .line 954
    .line 955
    move-result-object v0

    .line 956
    iput-object v0, v1, Lg4/m;->e:Lg4/g;

    .line 957
    .line 958
    iget-object v3, v1, Lg4/m;->f:Lh4/c;

    .line 959
    .line 960
    if-eqz v3, :cond_38

    .line 961
    .line 962
    invoke-interface {v0, v3}, Lg4/g;->C(Lh4/c;)V

    .line 963
    .line 964
    .line 965
    invoke-virtual {v1, v0}, Lg4/m;->a(Lg4/g;)V

    .line 966
    .line 967
    .line 968
    goto/16 :goto_a

    .line 969
    .line 970
    :cond_30
    iget-boolean v0, v1, Lg4/m;->m:Z

    .line 971
    .line 972
    if-eqz v0, :cond_38

    .line 973
    .line 974
    invoke-virtual {v1}, Lg4/m;->f()V

    .line 975
    .line 976
    .line 977
    goto/16 :goto_a

    .line 978
    .line 979
    :sswitch_12
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 980
    .line 981
    .line 982
    move-result v3

    .line 983
    if-nez v3, :cond_31

    .line 984
    .line 985
    goto/16 :goto_c

    .line 986
    .line 987
    :cond_31
    invoke-virtual {v0, v8}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 988
    .line 989
    .line 990
    move-result-object v0

    .line 991
    check-cast v0, Ljava/lang/String;

    .line 992
    .line 993
    if-eqz v0, :cond_32

    .line 994
    .line 995
    invoke-virtual {v1, v0}, Lg4/m;->c(Ljava/lang/String;)V

    .line 996
    .line 997
    .line 998
    goto/16 :goto_a

    .line 999
    .line 1000
    :cond_32
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1001
    .line 1002
    invoke-direct {v0, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1003
    .line 1004
    .line 1005
    throw v0

    .line 1006
    :sswitch_13
    const-string v3, "setBalance"

    .line 1007
    .line 1008
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1009
    .line 1010
    .line 1011
    move-result v3

    .line 1012
    if-nez v3, :cond_33

    .line 1013
    .line 1014
    goto/16 :goto_c

    .line 1015
    .line 1016
    :cond_33
    const-string v3, "balance"

    .line 1017
    .line 1018
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v0

    .line 1022
    check-cast v0, Ljava/lang/Double;

    .line 1023
    .line 1024
    if-eqz v0, :cond_35

    .line 1025
    .line 1026
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 1027
    .line 1028
    .line 1029
    move-result-wide v3

    .line 1030
    double-to-float v0, v3

    .line 1031
    iget v3, v1, Lg4/m;->h:F

    .line 1032
    .line 1033
    cmpg-float v3, v3, v0

    .line 1034
    .line 1035
    if-nez v3, :cond_34

    .line 1036
    .line 1037
    goto :goto_a

    .line 1038
    :cond_34
    iput v0, v1, Lg4/m;->h:F

    .line 1039
    .line 1040
    iget-boolean v3, v1, Lg4/m;->l:Z

    .line 1041
    .line 1042
    if-nez v3, :cond_38

    .line 1043
    .line 1044
    iget-object v3, v1, Lg4/m;->e:Lg4/g;

    .line 1045
    .line 1046
    if-eqz v3, :cond_38

    .line 1047
    .line 1048
    iget v1, v1, Lg4/m;->g:F

    .line 1049
    .line 1050
    invoke-static {v3, v1, v0}, Lg4/m;->j(Lg4/g;FF)V

    .line 1051
    .line 1052
    .line 1053
    goto :goto_a

    .line 1054
    :cond_35
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1055
    .line 1056
    const-string v1, "balance is required"

    .line 1057
    .line 1058
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1059
    .line 1060
    .line 1061
    throw v0

    .line 1062
    :sswitch_14
    move-object/from16 v4, v16

    .line 1063
    .line 1064
    const-string v3, "setPlayerMode"

    .line 1065
    .line 1066
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1067
    .line 1068
    .line 1069
    move-result v3

    .line 1070
    if-nez v3, :cond_36

    .line 1071
    .line 1072
    goto :goto_c

    .line 1073
    :cond_36
    const-string v3, "playerMode"

    .line 1074
    .line 1075
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v0

    .line 1079
    check-cast v0, Ljava/lang/String;

    .line 1080
    .line 1081
    if-nez v0, :cond_37

    .line 1082
    .line 1083
    move-object v10, v4

    .line 1084
    goto :goto_9

    .line 1085
    :cond_37
    const/4 v3, 0x1

    .line 1086
    new-array v3, v3, [C

    .line 1087
    .line 1088
    aput-char v20, v3, v19

    .line 1089
    .line 1090
    invoke-static {v0, v3}, LT3/o;->g0(Ljava/lang/String;[C)Ljava/util/List;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v0

    .line 1094
    invoke-static {v0}, Lx3/g;->x(Ljava/util/List;)Ljava/lang/Object;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v0

    .line 1098
    check-cast v0, Ljava/lang/String;

    .line 1099
    .line 1100
    invoke-static {v0}, La/a;->f0(Ljava/lang/String;)Ljava/lang/String;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v0

    .line 1104
    invoke-static {v0}, Lf4/e;->valueOf(Ljava/lang/String;)Lf4/e;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v10

    .line 1108
    :goto_9
    if-eqz v10, :cond_39

    .line 1109
    .line 1110
    invoke-virtual {v1, v10}, Lg4/m;->g(Lf4/e;)V

    .line 1111
    .line 1112
    .line 1113
    :cond_38
    :goto_a
    invoke-interface {v15, v12}, Lh3/o;->c(Ljava/lang/Object;)V

    .line 1114
    .line 1115
    .line 1116
    goto :goto_e

    .line 1117
    :cond_39
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1118
    .line 1119
    const-string v1, "playerMode is required"

    .line 1120
    .line 1121
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1122
    .line 1123
    .line 1124
    throw v0

    .line 1125
    :sswitch_15
    move-object/from16 v4, v16

    .line 1126
    .line 1127
    const-string v0, "getCurrentPosition"

    .line 1128
    .line 1129
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1130
    .line 1131
    .line 1132
    move-result v0

    .line 1133
    if-nez v0, :cond_3a

    .line 1134
    .line 1135
    goto :goto_c

    .line 1136
    :cond_3a
    iget-boolean v0, v1, Lg4/m;->m:Z

    .line 1137
    .line 1138
    if-eqz v0, :cond_3b

    .line 1139
    .line 1140
    iget-object v0, v1, Lg4/m;->e:Lg4/g;

    .line 1141
    .line 1142
    if-eqz v0, :cond_3b

    .line 1143
    .line 1144
    invoke-interface {v0}, Lg4/g;->X()Ljava/lang/Integer;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v10

    .line 1148
    goto :goto_b

    .line 1149
    :cond_3b
    move-object v10, v4

    .line 1150
    :goto_b
    invoke-interface {v15, v10}, Lh3/o;->c(Ljava/lang/Object;)V

    .line 1151
    .line 1152
    .line 1153
    goto :goto_e

    .line 1154
    :cond_3c
    :goto_c
    invoke-interface {v15}, Lh3/o;->a()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 1155
    .line 1156
    .line 1157
    goto :goto_e

    .line 1158
    :goto_d
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v1

    .line 1162
    invoke-interface {v15, v2, v1, v0}, Lh3/o;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1163
    .line 1164
    .line 1165
    :goto_e
    return-object v17

    .line 1166
    :cond_3d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1167
    .line 1168
    const-string v1, "Player has not yet been created or has already been disposed."

    .line 1169
    .line 1170
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1171
    .line 1172
    .line 1173
    throw v0

    .line 1174
    nop

    .line 1175
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    :sswitch_data_0
    .sparse-switch
        -0x612cd98f -> :sswitch_3
        0x316510 -> :sswitch_2
        0x36423df5 -> :sswitch_1
        0x7164e27b -> :sswitch_0
    .end sparse-switch

    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    :sswitch_data_1
    .sparse-switch
        -0x68b9fc74 -> :sswitch_15
        -0x66b209da -> :sswitch_14
        -0x62f907e6 -> :sswitch_13
        -0x612cd98f -> :sswitch_12
        -0x37b237d3 -> :sswitch_11
        -0x17fa60e3 -> :sswitch_10
        -0x97aa2ee -> :sswitch_f
        0x35ce78 -> :sswitch_e
        0x360802 -> :sswitch_d
        0x51e8b0a -> :sswitch_c
        0x65825f6 -> :sswitch_b
        0x27f73e1c -> :sswitch_a
        0x36423df5 -> :sswitch_9
        0x41012807 -> :sswitch_8
        0x63a5261f -> :sswitch_7
        0x6999fb4e -> :sswitch_6
        0x7164e27b -> :sswitch_5
        0x7cf03488 -> :sswitch_4
    .end sparse-switch
.end method
