.class public Lf;
.super Lh3/u;
.source "SourceFile"


# instance fields
.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lf;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget v3, v0, Lf;->d:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    const-string v3, "buffer"

    .line 13
    .line 14
    invoke-static {v2, v3}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/16 v3, -0x7f

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    if-ne v1, v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/Long;

    .line 27
    .line 28
    if-eqz v1, :cond_b

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    sget-object v3, Lu3/n;->l:Ln1/k;

    .line 35
    .line 36
    long-to-int v1, v1

    .line 37
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lu3/n;->values()[Lu3/n;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    array-length v3, v2

    .line 45
    :goto_0
    if-ge v4, v3, :cond_b

    .line 46
    .line 47
    aget-object v5, v2, v4

    .line 48
    .line 49
    iget v6, v5, Lu3/n;->k:I

    .line 50
    .line 51
    if-ne v6, v1, :cond_0

    .line 52
    .line 53
    goto/16 :goto_6

    .line 54
    .line 55
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/16 v3, -0x7e

    .line 59
    .line 60
    if-ne v1, v3, :cond_3

    .line 61
    .line 62
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Ljava/lang/Long;

    .line 67
    .line 68
    if-eqz v1, :cond_b

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide v1

    .line 74
    sget-object v3, Lu3/j;->l:Ln1/k;

    .line 75
    .line 76
    long-to-int v1, v1

    .line 77
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lu3/j;->values()[Lu3/j;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    array-length v3, v2

    .line 85
    :goto_1
    if-ge v4, v3, :cond_b

    .line 86
    .line 87
    aget-object v5, v2, v4

    .line 88
    .line 89
    iget v6, v5, Lu3/j;->k:I

    .line 90
    .line 91
    if-ne v6, v1, :cond_2

    .line 92
    .line 93
    goto/16 :goto_6

    .line 94
    .line 95
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    const/16 v3, -0x7d

    .line 99
    .line 100
    if-ne v1, v3, :cond_5

    .line 101
    .line 102
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Ljava/lang/Long;

    .line 107
    .line 108
    if-eqz v1, :cond_b

    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 111
    .line 112
    .line 113
    move-result-wide v1

    .line 114
    sget-object v3, Lu3/r;->l:Ln1/k;

    .line 115
    .line 116
    long-to-int v1, v1

    .line 117
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    invoke-static {}, Lu3/r;->values()[Lu3/r;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    array-length v3, v2

    .line 125
    :goto_2
    if-ge v4, v3, :cond_b

    .line 126
    .line 127
    aget-object v5, v2, v4

    .line 128
    .line 129
    iget v6, v5, Lu3/r;->k:I

    .line 130
    .line 131
    if-ne v6, v1, :cond_4

    .line 132
    .line 133
    goto/16 :goto_6

    .line 134
    .line 135
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_5
    const/16 v3, -0x7c

    .line 139
    .line 140
    if-ne v1, v3, :cond_7

    .line 141
    .line 142
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    check-cast v1, Ljava/lang/Long;

    .line 147
    .line 148
    if-eqz v1, :cond_b

    .line 149
    .line 150
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 151
    .line 152
    .line 153
    move-result-wide v1

    .line 154
    sget-object v3, Lu3/G;->l:Ln0/K;

    .line 155
    .line 156
    long-to-int v1, v1

    .line 157
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    invoke-static {}, Lu3/G;->values()[Lu3/G;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    array-length v3, v2

    .line 165
    :goto_3
    if-ge v4, v3, :cond_b

    .line 166
    .line 167
    aget-object v5, v2, v4

    .line 168
    .line 169
    iget v6, v5, Lu3/G;->k:I

    .line 170
    .line 171
    if-ne v6, v1, :cond_6

    .line 172
    .line 173
    goto :goto_6

    .line 174
    :cond_6
    add-int/lit8 v4, v4, 0x1

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_7
    const/16 v3, -0x7b

    .line 178
    .line 179
    if-ne v1, v3, :cond_9

    .line 180
    .line 181
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    check-cast v1, Ljava/lang/Long;

    .line 186
    .line 187
    if-eqz v1, :cond_b

    .line 188
    .line 189
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 190
    .line 191
    .line 192
    move-result-wide v1

    .line 193
    sget-object v3, Lu3/q;->l:Ln0/K;

    .line 194
    .line 195
    long-to-int v1, v1

    .line 196
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    invoke-static {}, Lu3/q;->values()[Lu3/q;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    array-length v3, v2

    .line 204
    :goto_4
    if-ge v4, v3, :cond_b

    .line 205
    .line 206
    aget-object v5, v2, v4

    .line 207
    .line 208
    iget v6, v5, Lu3/q;->k:I

    .line 209
    .line 210
    if-ne v6, v1, :cond_8

    .line 211
    .line 212
    goto :goto_6

    .line 213
    :cond_8
    add-int/lit8 v4, v4, 0x1

    .line 214
    .line 215
    goto :goto_4

    .line 216
    :cond_9
    const/16 v3, -0x7a

    .line 217
    .line 218
    if-ne v1, v3, :cond_c

    .line 219
    .line 220
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    check-cast v1, Ljava/lang/Long;

    .line 225
    .line 226
    if-eqz v1, :cond_b

    .line 227
    .line 228
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 229
    .line 230
    .line 231
    move-result-wide v1

    .line 232
    sget-object v3, Lu3/T;->l:Ln1/k;

    .line 233
    .line 234
    long-to-int v1, v1

    .line 235
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    .line 237
    .line 238
    invoke-static {}, Lu3/T;->values()[Lu3/T;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    array-length v3, v2

    .line 243
    :goto_5
    if-ge v4, v3, :cond_b

    .line 244
    .line 245
    aget-object v5, v2, v4

    .line 246
    .line 247
    iget v6, v5, Lu3/T;->k:I

    .line 248
    .line 249
    if-ne v6, v1, :cond_a

    .line 250
    .line 251
    goto :goto_6

    .line 252
    :cond_a
    add-int/lit8 v4, v4, 0x1

    .line 253
    .line 254
    goto :goto_5

    .line 255
    :cond_b
    const/4 v5, 0x0

    .line 256
    goto :goto_6

    .line 257
    :cond_c
    invoke-super/range {p0 .. p2}, Lh3/u;->f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    :goto_6
    return-object v5

    .line 262
    :pswitch_0
    const-string v3, "buffer"

    .line 263
    .line 264
    invoke-static {v2, v3}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    const/16 v3, -0x7f

    .line 268
    .line 269
    const/4 v4, 0x0

    .line 270
    const/4 v5, 0x0

    .line 271
    if-ne v1, v3, :cond_e

    .line 272
    .line 273
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    check-cast v1, Ljava/lang/Long;

    .line 278
    .line 279
    if-eqz v1, :cond_27

    .line 280
    .line 281
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 282
    .line 283
    .line 284
    move-result-wide v1

    .line 285
    sget-object v3, Lr3/q;->l:Ln1/k;

    .line 286
    .line 287
    long-to-int v1, v1

    .line 288
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 289
    .line 290
    .line 291
    invoke-static {}, Lr3/q;->values()[Lr3/q;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    array-length v3, v2

    .line 296
    :goto_7
    if-ge v4, v3, :cond_27

    .line 297
    .line 298
    aget-object v6, v2, v4

    .line 299
    .line 300
    iget v7, v6, Lr3/q;->k:I

    .line 301
    .line 302
    if-ne v7, v1, :cond_d

    .line 303
    .line 304
    :goto_8
    move-object v5, v6

    .line 305
    goto/16 :goto_17

    .line 306
    .line 307
    :cond_d
    add-int/lit8 v4, v4, 0x1

    .line 308
    .line 309
    goto :goto_7

    .line 310
    :cond_e
    const/16 v3, -0x7e

    .line 311
    .line 312
    if-ne v1, v3, :cond_10

    .line 313
    .line 314
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    check-cast v1, Ljava/lang/Long;

    .line 319
    .line 320
    if-eqz v1, :cond_27

    .line 321
    .line 322
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 323
    .line 324
    .line 325
    move-result-wide v1

    .line 326
    sget-object v3, Lr3/o;->l:Ln0/K;

    .line 327
    .line 328
    long-to-int v1, v1

    .line 329
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 330
    .line 331
    .line 332
    invoke-static {}, Lr3/o;->values()[Lr3/o;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    array-length v3, v2

    .line 337
    :goto_9
    if-ge v4, v3, :cond_27

    .line 338
    .line 339
    aget-object v6, v2, v4

    .line 340
    .line 341
    iget v7, v6, Lr3/o;->k:I

    .line 342
    .line 343
    if-ne v7, v1, :cond_f

    .line 344
    .line 345
    goto :goto_8

    .line 346
    :cond_f
    add-int/lit8 v4, v4, 0x1

    .line 347
    .line 348
    goto :goto_9

    .line 349
    :cond_10
    const/16 v3, -0x7d

    .line 350
    .line 351
    const/4 v6, 0x3

    .line 352
    const/4 v7, 0x2

    .line 353
    const-string v8, "null cannot be cast to non-null type kotlin.Long"

    .line 354
    .line 355
    const/4 v9, 0x1

    .line 356
    if-ne v1, v3, :cond_12

    .line 357
    .line 358
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    instance-of v2, v1, Ljava/util/List;

    .line 363
    .line 364
    if-eqz v2, :cond_11

    .line 365
    .line 366
    check-cast v1, Ljava/util/List;

    .line 367
    .line 368
    goto :goto_a

    .line 369
    :cond_11
    move-object v1, v5

    .line 370
    :goto_a
    if-eqz v1, :cond_27

    .line 371
    .line 372
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    invoke-static {v2, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    check-cast v2, Ljava/lang/Long;

    .line 380
    .line 381
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 382
    .line 383
    .line 384
    move-result-wide v11

    .line 385
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    invoke-static {v2, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    check-cast v2, Ljava/lang/Long;

    .line 393
    .line 394
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 395
    .line 396
    .line 397
    move-result-wide v13

    .line 398
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v2

    .line 402
    invoke-static {v2, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    check-cast v2, Ljava/lang/Long;

    .line 406
    .line 407
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 408
    .line 409
    .line 410
    move-result-wide v15

    .line 411
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    invoke-static {v1, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    check-cast v1, Ljava/lang/Long;

    .line 419
    .line 420
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 421
    .line 422
    .line 423
    move-result-wide v17

    .line 424
    new-instance v10, Lr3/j;

    .line 425
    .line 426
    invoke-direct/range {v10 .. v18}, Lr3/j;-><init>(JJJJ)V

    .line 427
    .line 428
    .line 429
    move-object v5, v10

    .line 430
    goto/16 :goto_17

    .line 431
    .line 432
    :cond_12
    const/16 v3, -0x7c

    .line 433
    .line 434
    if-ne v1, v3, :cond_14

    .line 435
    .line 436
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    instance-of v2, v1, Ljava/util/List;

    .line 441
    .line 442
    if-eqz v2, :cond_13

    .line 443
    .line 444
    check-cast v1, Ljava/util/List;

    .line 445
    .line 446
    goto :goto_b

    .line 447
    :cond_13
    move-object v1, v5

    .line 448
    :goto_b
    if-eqz v1, :cond_27

    .line 449
    .line 450
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v1

    .line 454
    const-string v2, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.PlatformPlaybackState"

    .line 455
    .line 456
    invoke-static {v1, v2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    check-cast v1, Lr3/o;

    .line 460
    .line 461
    new-instance v5, Lr3/t;

    .line 462
    .line 463
    invoke-direct {v5, v1}, Lr3/t;-><init>(Lr3/o;)V

    .line 464
    .line 465
    .line 466
    goto/16 :goto_17

    .line 467
    .line 468
    :cond_14
    const/16 v3, -0x7b

    .line 469
    .line 470
    const-string v10, "null cannot be cast to non-null type kotlin.Boolean"

    .line 471
    .line 472
    if-ne v1, v3, :cond_16

    .line 473
    .line 474
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v1

    .line 478
    instance-of v2, v1, Ljava/util/List;

    .line 479
    .line 480
    if-eqz v2, :cond_15

    .line 481
    .line 482
    check-cast v1, Ljava/util/List;

    .line 483
    .line 484
    goto :goto_c

    .line 485
    :cond_15
    move-object v1, v5

    .line 486
    :goto_c
    if-eqz v1, :cond_27

    .line 487
    .line 488
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    invoke-static {v1, v10}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    check-cast v1, Ljava/lang/Boolean;

    .line 496
    .line 497
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 498
    .line 499
    .line 500
    move-result v1

    .line 501
    new-instance v5, Lr3/k;

    .line 502
    .line 503
    invoke-direct {v5, v1}, Lr3/k;-><init>(Z)V

    .line 504
    .line 505
    .line 506
    goto/16 :goto_17

    .line 507
    .line 508
    :cond_16
    const/16 v3, -0x7a

    .line 509
    .line 510
    if-ne v1, v3, :cond_18

    .line 511
    .line 512
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v1

    .line 516
    instance-of v2, v1, Ljava/util/List;

    .line 517
    .line 518
    if-eqz v2, :cond_17

    .line 519
    .line 520
    check-cast v1, Ljava/util/List;

    .line 521
    .line 522
    goto :goto_d

    .line 523
    :cond_17
    move-object v1, v5

    .line 524
    :goto_d
    if-eqz v1, :cond_27

    .line 525
    .line 526
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    check-cast v1, Ljava/lang/String;

    .line 531
    .line 532
    new-instance v5, Lr3/d;

    .line 533
    .line 534
    invoke-direct {v5, v1}, Lr3/d;-><init>(Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    goto/16 :goto_17

    .line 538
    .line 539
    :cond_18
    const/16 v3, -0x79

    .line 540
    .line 541
    if-ne v1, v3, :cond_1a

    .line 542
    .line 543
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    move-result-object v1

    .line 547
    instance-of v2, v1, Ljava/util/List;

    .line 548
    .line 549
    if-eqz v2, :cond_19

    .line 550
    .line 551
    check-cast v1, Ljava/util/List;

    .line 552
    .line 553
    goto :goto_e

    .line 554
    :cond_19
    move-object v1, v5

    .line 555
    :goto_e
    if-eqz v1, :cond_27

    .line 556
    .line 557
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v1

    .line 561
    invoke-static {v1, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    check-cast v1, Ljava/lang/Long;

    .line 565
    .line 566
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 567
    .line 568
    .line 569
    move-result-wide v1

    .line 570
    new-instance v5, Lr3/r;

    .line 571
    .line 572
    invoke-direct {v5, v1, v2}, Lr3/r;-><init>(J)V

    .line 573
    .line 574
    .line 575
    goto/16 :goto_17

    .line 576
    .line 577
    :cond_1a
    const/16 v3, -0x78

    .line 578
    .line 579
    const-string v11, "null cannot be cast to non-null type kotlin.String"

    .line 580
    .line 581
    if-ne v1, v3, :cond_1c

    .line 582
    .line 583
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 584
    .line 585
    .line 586
    move-result-object v1

    .line 587
    instance-of v2, v1, Ljava/util/List;

    .line 588
    .line 589
    if-eqz v2, :cond_1b

    .line 590
    .line 591
    check-cast v1, Ljava/util/List;

    .line 592
    .line 593
    goto :goto_f

    .line 594
    :cond_1b
    move-object v1, v5

    .line 595
    :goto_f
    if-eqz v1, :cond_27

    .line 596
    .line 597
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 598
    .line 599
    .line 600
    move-result-object v2

    .line 601
    invoke-static {v2, v11}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 602
    .line 603
    .line 604
    check-cast v2, Ljava/lang/String;

    .line 605
    .line 606
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v3

    .line 610
    check-cast v3, Lr3/q;

    .line 611
    .line 612
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    move-result-object v4

    .line 616
    const-string v5, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>"

    .line 617
    .line 618
    invoke-static {v4, v5}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 619
    .line 620
    .line 621
    check-cast v4, Ljava/util/Map;

    .line 622
    .line 623
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    move-result-object v1

    .line 627
    check-cast v1, Ljava/lang/String;

    .line 628
    .line 629
    new-instance v5, Lr3/f;

    .line 630
    .line 631
    invoke-direct {v5, v2, v3, v4, v1}, Lr3/f;-><init>(Ljava/lang/String;Lr3/q;Ljava/util/Map;Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    goto/16 :goto_17

    .line 635
    .line 636
    :cond_1c
    const/16 v3, -0x77

    .line 637
    .line 638
    if-ne v1, v3, :cond_1e

    .line 639
    .line 640
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 641
    .line 642
    .line 643
    move-result-object v1

    .line 644
    instance-of v2, v1, Ljava/util/List;

    .line 645
    .line 646
    if-eqz v2, :cond_1d

    .line 647
    .line 648
    check-cast v1, Ljava/util/List;

    .line 649
    .line 650
    goto :goto_10

    .line 651
    :cond_1d
    move-object v1, v5

    .line 652
    :goto_10
    if-eqz v1, :cond_27

    .line 653
    .line 654
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    move-result-object v2

    .line 658
    invoke-static {v2, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 659
    .line 660
    .line 661
    check-cast v2, Ljava/lang/Long;

    .line 662
    .line 663
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 664
    .line 665
    .line 666
    move-result-wide v2

    .line 667
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 668
    .line 669
    .line 670
    move-result-object v1

    .line 671
    invoke-static {v1, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    check-cast v1, Ljava/lang/Long;

    .line 675
    .line 676
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 677
    .line 678
    .line 679
    move-result-wide v4

    .line 680
    new-instance v1, Lr3/v;

    .line 681
    .line 682
    invoke-direct {v1, v2, v3, v4, v5}, Lr3/v;-><init>(JJ)V

    .line 683
    .line 684
    .line 685
    :goto_11
    move-object v5, v1

    .line 686
    goto/16 :goto_17

    .line 687
    .line 688
    :cond_1e
    const/16 v3, -0x76

    .line 689
    .line 690
    if-ne v1, v3, :cond_20

    .line 691
    .line 692
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 693
    .line 694
    .line 695
    move-result-object v1

    .line 696
    instance-of v2, v1, Ljava/util/List;

    .line 697
    .line 698
    if-eqz v2, :cond_1f

    .line 699
    .line 700
    check-cast v1, Ljava/util/List;

    .line 701
    .line 702
    goto :goto_12

    .line 703
    :cond_1f
    move-object v1, v5

    .line 704
    :goto_12
    if-eqz v1, :cond_27

    .line 705
    .line 706
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 707
    .line 708
    .line 709
    move-result-object v2

    .line 710
    invoke-static {v2, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 711
    .line 712
    .line 713
    check-cast v2, Ljava/lang/Long;

    .line 714
    .line 715
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 716
    .line 717
    .line 718
    move-result-wide v2

    .line 719
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 720
    .line 721
    .line 722
    move-result-object v1

    .line 723
    invoke-static {v1, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    check-cast v1, Ljava/lang/Long;

    .line 727
    .line 728
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 729
    .line 730
    .line 731
    move-result-wide v4

    .line 732
    new-instance v1, Lr3/s;

    .line 733
    .line 734
    invoke-direct {v1, v2, v3, v4, v5}, Lr3/s;-><init>(JJ)V

    .line 735
    .line 736
    .line 737
    goto :goto_11

    .line 738
    :cond_20
    const/16 v3, -0x75

    .line 739
    .line 740
    const/4 v12, 0x7

    .line 741
    const/4 v13, 0x6

    .line 742
    const/4 v14, 0x5

    .line 743
    const/4 v15, 0x4

    .line 744
    if-ne v1, v3, :cond_22

    .line 745
    .line 746
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 747
    .line 748
    .line 749
    move-result-object v1

    .line 750
    instance-of v2, v1, Ljava/util/List;

    .line 751
    .line 752
    if-eqz v2, :cond_21

    .line 753
    .line 754
    check-cast v1, Ljava/util/List;

    .line 755
    .line 756
    goto :goto_13

    .line 757
    :cond_21
    move-object v1, v5

    .line 758
    :goto_13
    if-eqz v1, :cond_27

    .line 759
    .line 760
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v2

    .line 764
    invoke-static {v2, v11}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 765
    .line 766
    .line 767
    move-object/from16 v17, v2

    .line 768
    .line 769
    check-cast v17, Ljava/lang/String;

    .line 770
    .line 771
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 772
    .line 773
    .line 774
    move-result-object v2

    .line 775
    invoke-static {v2, v11}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 776
    .line 777
    .line 778
    move-object/from16 v18, v2

    .line 779
    .line 780
    check-cast v18, Ljava/lang/String;

    .line 781
    .line 782
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 783
    .line 784
    .line 785
    move-result-object v2

    .line 786
    invoke-static {v2, v11}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 787
    .line 788
    .line 789
    move-object/from16 v19, v2

    .line 790
    .line 791
    check-cast v19, Ljava/lang/String;

    .line 792
    .line 793
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 794
    .line 795
    .line 796
    move-result-object v2

    .line 797
    invoke-static {v2, v10}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 798
    .line 799
    .line 800
    check-cast v2, Ljava/lang/Boolean;

    .line 801
    .line 802
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 803
    .line 804
    .line 805
    move-result v20

    .line 806
    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 807
    .line 808
    .line 809
    move-result-object v2

    .line 810
    move-object/from16 v21, v2

    .line 811
    .line 812
    check-cast v21, Ljava/lang/Long;

    .line 813
    .line 814
    invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 815
    .line 816
    .line 817
    move-result-object v2

    .line 818
    move-object/from16 v22, v2

    .line 819
    .line 820
    check-cast v22, Ljava/lang/Long;

    .line 821
    .line 822
    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 823
    .line 824
    .line 825
    move-result-object v2

    .line 826
    move-object/from16 v23, v2

    .line 827
    .line 828
    check-cast v23, Ljava/lang/Long;

    .line 829
    .line 830
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 831
    .line 832
    .line 833
    move-result-object v1

    .line 834
    move-object/from16 v24, v1

    .line 835
    .line 836
    check-cast v24, Ljava/lang/String;

    .line 837
    .line 838
    new-instance v16, Lr3/e;

    .line 839
    .line 840
    invoke-direct/range {v16 .. v24}, Lr3/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V

    .line 841
    .line 842
    .line 843
    :goto_14
    move-object/from16 v5, v16

    .line 844
    .line 845
    goto/16 :goto_17

    .line 846
    .line 847
    :cond_22
    const/16 v3, -0x74

    .line 848
    .line 849
    if-ne v1, v3, :cond_24

    .line 850
    .line 851
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 852
    .line 853
    .line 854
    move-result-object v1

    .line 855
    instance-of v2, v1, Ljava/util/List;

    .line 856
    .line 857
    if-eqz v2, :cond_23

    .line 858
    .line 859
    check-cast v1, Ljava/util/List;

    .line 860
    .line 861
    goto :goto_15

    .line 862
    :cond_23
    move-object v1, v5

    .line 863
    :goto_15
    if-eqz v1, :cond_27

    .line 864
    .line 865
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 866
    .line 867
    .line 868
    move-result-object v2

    .line 869
    invoke-static {v2, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 870
    .line 871
    .line 872
    check-cast v2, Ljava/lang/Long;

    .line 873
    .line 874
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 875
    .line 876
    .line 877
    move-result-wide v17

    .line 878
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 879
    .line 880
    .line 881
    move-result-object v2

    .line 882
    invoke-static {v2, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 883
    .line 884
    .line 885
    check-cast v2, Ljava/lang/Long;

    .line 886
    .line 887
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 888
    .line 889
    .line 890
    move-result-wide v19

    .line 891
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 892
    .line 893
    .line 894
    move-result-object v2

    .line 895
    move-object/from16 v21, v2

    .line 896
    .line 897
    check-cast v21, Ljava/lang/String;

    .line 898
    .line 899
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 900
    .line 901
    .line 902
    move-result-object v2

    .line 903
    move-object/from16 v22, v2

    .line 904
    .line 905
    check-cast v22, Ljava/lang/String;

    .line 906
    .line 907
    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 908
    .line 909
    .line 910
    move-result-object v2

    .line 911
    invoke-static {v2, v10}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 912
    .line 913
    .line 914
    check-cast v2, Ljava/lang/Boolean;

    .line 915
    .line 916
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 917
    .line 918
    .line 919
    move-result v23

    .line 920
    invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 921
    .line 922
    .line 923
    move-result-object v2

    .line 924
    move-object/from16 v24, v2

    .line 925
    .line 926
    check-cast v24, Ljava/lang/Long;

    .line 927
    .line 928
    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 929
    .line 930
    .line 931
    move-result-object v2

    .line 932
    move-object/from16 v25, v2

    .line 933
    .line 934
    check-cast v25, Ljava/lang/Long;

    .line 935
    .line 936
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 937
    .line 938
    .line 939
    move-result-object v2

    .line 940
    move-object/from16 v26, v2

    .line 941
    .line 942
    check-cast v26, Ljava/lang/Long;

    .line 943
    .line 944
    const/16 v2, 0x8

    .line 945
    .line 946
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 947
    .line 948
    .line 949
    move-result-object v1

    .line 950
    move-object/from16 v27, v1

    .line 951
    .line 952
    check-cast v27, Ljava/lang/String;

    .line 953
    .line 954
    new-instance v16, Lr3/g;

    .line 955
    .line 956
    invoke-direct/range {v16 .. v27}, Lr3/g;-><init>(JJLjava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V

    .line 957
    .line 958
    .line 959
    goto :goto_14

    .line 960
    :cond_24
    const/16 v3, -0x73

    .line 961
    .line 962
    if-ne v1, v3, :cond_26

    .line 963
    .line 964
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 965
    .line 966
    .line 967
    move-result-object v1

    .line 968
    instance-of v2, v1, Ljava/util/List;

    .line 969
    .line 970
    if-eqz v2, :cond_25

    .line 971
    .line 972
    check-cast v1, Ljava/util/List;

    .line 973
    .line 974
    goto :goto_16

    .line 975
    :cond_25
    move-object v1, v5

    .line 976
    :goto_16
    if-eqz v1, :cond_27

    .line 977
    .line 978
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 979
    .line 980
    .line 981
    move-result-object v1

    .line 982
    check-cast v1, Ljava/util/List;

    .line 983
    .line 984
    new-instance v5, Lr3/n;

    .line 985
    .line 986
    invoke-direct {v5, v1}, Lr3/n;-><init>(Ljava/util/List;)V

    .line 987
    .line 988
    .line 989
    goto :goto_17

    .line 990
    :cond_26
    invoke-super/range {p0 .. p2}, Lh3/u;->f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 991
    .line 992
    .line 993
    move-result-object v5

    .line 994
    :cond_27
    :goto_17
    return-object v5

    .line 995
    :pswitch_1
    const-string v3, "buffer"

    .line 996
    .line 997
    invoke-static {v2, v3}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 998
    .line 999
    .line 1000
    const/16 v3, -0x7f

    .line 1001
    .line 1002
    const/4 v4, 0x0

    .line 1003
    const/4 v5, 0x0

    .line 1004
    if-ne v1, v3, :cond_29

    .line 1005
    .line 1006
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v1

    .line 1010
    check-cast v1, Ljava/lang/Long;

    .line 1011
    .line 1012
    if-eqz v1, :cond_3c

    .line 1013
    .line 1014
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 1015
    .line 1016
    .line 1017
    move-result-wide v1

    .line 1018
    sget-object v3, Ln3/t;->l:Ln0/K;

    .line 1019
    .line 1020
    long-to-int v1, v1

    .line 1021
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1022
    .line 1023
    .line 1024
    invoke-static {}, Ln3/t;->values()[Ln3/t;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v2

    .line 1028
    array-length v3, v2

    .line 1029
    :goto_18
    if-ge v4, v3, :cond_3c

    .line 1030
    .line 1031
    aget-object v6, v2, v4

    .line 1032
    .line 1033
    iget v7, v6, Ln3/t;->k:I

    .line 1034
    .line 1035
    if-ne v7, v1, :cond_28

    .line 1036
    .line 1037
    :goto_19
    move-object v5, v6

    .line 1038
    goto/16 :goto_23

    .line 1039
    .line 1040
    :cond_28
    add-int/lit8 v4, v4, 0x1

    .line 1041
    .line 1042
    goto :goto_18

    .line 1043
    :cond_29
    const/16 v3, -0x7e

    .line 1044
    .line 1045
    if-ne v1, v3, :cond_2b

    .line 1046
    .line 1047
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v1

    .line 1051
    check-cast v1, Ljava/lang/Long;

    .line 1052
    .line 1053
    if-eqz v1, :cond_3c

    .line 1054
    .line 1055
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 1056
    .line 1057
    .line 1058
    move-result-wide v1

    .line 1059
    sget-object v3, Ln3/v;->l:Ln1/k;

    .line 1060
    .line 1061
    long-to-int v1, v1

    .line 1062
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1063
    .line 1064
    .line 1065
    invoke-static {}, Ln3/v;->values()[Ln3/v;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v2

    .line 1069
    array-length v3, v2

    .line 1070
    :goto_1a
    if-ge v4, v3, :cond_3c

    .line 1071
    .line 1072
    aget-object v6, v2, v4

    .line 1073
    .line 1074
    iget v7, v6, Ln3/v;->k:I

    .line 1075
    .line 1076
    if-ne v7, v1, :cond_2a

    .line 1077
    .line 1078
    goto :goto_19

    .line 1079
    :cond_2a
    add-int/lit8 v4, v4, 0x1

    .line 1080
    .line 1081
    goto :goto_1a

    .line 1082
    :cond_2b
    const/16 v3, -0x7d

    .line 1083
    .line 1084
    if-ne v1, v3, :cond_2d

    .line 1085
    .line 1086
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v1

    .line 1090
    check-cast v1, Ljava/lang/Long;

    .line 1091
    .line 1092
    if-eqz v1, :cond_3c

    .line 1093
    .line 1094
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 1095
    .line 1096
    .line 1097
    move-result-wide v1

    .line 1098
    sget-object v3, Ln3/c;->l:Ln1/k;

    .line 1099
    .line 1100
    long-to-int v1, v1

    .line 1101
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1102
    .line 1103
    .line 1104
    invoke-static {}, Ln3/c;->values()[Ln3/c;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v2

    .line 1108
    array-length v3, v2

    .line 1109
    :goto_1b
    if-ge v4, v3, :cond_3c

    .line 1110
    .line 1111
    aget-object v6, v2, v4

    .line 1112
    .line 1113
    iget v7, v6, Ln3/c;->k:I

    .line 1114
    .line 1115
    if-ne v7, v1, :cond_2c

    .line 1116
    .line 1117
    goto :goto_19

    .line 1118
    :cond_2c
    add-int/lit8 v4, v4, 0x1

    .line 1119
    .line 1120
    goto :goto_1b

    .line 1121
    :cond_2d
    const/16 v3, -0x7c

    .line 1122
    .line 1123
    const/4 v6, 0x2

    .line 1124
    const/4 v7, 0x1

    .line 1125
    if-ne v1, v3, :cond_2f

    .line 1126
    .line 1127
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1128
    .line 1129
    .line 1130
    move-result-object v1

    .line 1131
    instance-of v2, v1, Ljava/util/List;

    .line 1132
    .line 1133
    if-eqz v2, :cond_2e

    .line 1134
    .line 1135
    check-cast v1, Ljava/util/List;

    .line 1136
    .line 1137
    goto :goto_1c

    .line 1138
    :cond_2e
    move-object v1, v5

    .line 1139
    :goto_1c
    if-eqz v1, :cond_3c

    .line 1140
    .line 1141
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v2

    .line 1145
    const-string v3, "null cannot be cast to non-null type kotlin.Boolean"

    .line 1146
    .line 1147
    invoke-static {v2, v3}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1148
    .line 1149
    .line 1150
    check-cast v2, Ljava/lang/Boolean;

    .line 1151
    .line 1152
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1153
    .line 1154
    .line 1155
    move-result v2

    .line 1156
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v4

    .line 1160
    invoke-static {v4, v3}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1161
    .line 1162
    .line 1163
    check-cast v4, Ljava/lang/Boolean;

    .line 1164
    .line 1165
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1166
    .line 1167
    .line 1168
    move-result v3

    .line 1169
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v1

    .line 1173
    check-cast v1, Ljava/lang/Long;

    .line 1174
    .line 1175
    new-instance v5, Ln3/e;

    .line 1176
    .line 1177
    invoke-direct {v5, v2, v3, v1}, Ln3/e;-><init>(ZZLjava/lang/Long;)V

    .line 1178
    .line 1179
    .line 1180
    goto/16 :goto_23

    .line 1181
    .line 1182
    :cond_2f
    const/16 v3, -0x7b

    .line 1183
    .line 1184
    if-ne v1, v3, :cond_31

    .line 1185
    .line 1186
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1187
    .line 1188
    .line 1189
    move-result-object v1

    .line 1190
    instance-of v2, v1, Ljava/util/List;

    .line 1191
    .line 1192
    if-eqz v2, :cond_30

    .line 1193
    .line 1194
    check-cast v1, Ljava/util/List;

    .line 1195
    .line 1196
    goto :goto_1d

    .line 1197
    :cond_30
    move-object v1, v5

    .line 1198
    :goto_1d
    if-eqz v1, :cond_3c

    .line 1199
    .line 1200
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v2

    .line 1204
    check-cast v2, Ljava/lang/Double;

    .line 1205
    .line 1206
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v3

    .line 1210
    check-cast v3, Ljava/lang/Double;

    .line 1211
    .line 1212
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v1

    .line 1216
    const-string v4, "null cannot be cast to non-null type kotlin.Long"

    .line 1217
    .line 1218
    invoke-static {v1, v4}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1219
    .line 1220
    .line 1221
    check-cast v1, Ljava/lang/Long;

    .line 1222
    .line 1223
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 1224
    .line 1225
    .line 1226
    move-result-wide v4

    .line 1227
    new-instance v1, Ln3/r;

    .line 1228
    .line 1229
    invoke-direct {v1, v2, v3, v4, v5}, Ln3/r;-><init>(Ljava/lang/Double;Ljava/lang/Double;J)V

    .line 1230
    .line 1231
    .line 1232
    move-object v5, v1

    .line 1233
    goto/16 :goto_23

    .line 1234
    .line 1235
    :cond_31
    const/16 v3, -0x7a

    .line 1236
    .line 1237
    if-ne v1, v3, :cond_33

    .line 1238
    .line 1239
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1240
    .line 1241
    .line 1242
    move-result-object v1

    .line 1243
    instance-of v2, v1, Ljava/util/List;

    .line 1244
    .line 1245
    if-eqz v2, :cond_32

    .line 1246
    .line 1247
    check-cast v1, Ljava/util/List;

    .line 1248
    .line 1249
    goto :goto_1e

    .line 1250
    :cond_32
    move-object v1, v5

    .line 1251
    :goto_1e
    if-eqz v1, :cond_3c

    .line 1252
    .line 1253
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v1

    .line 1257
    const-string v2, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions"

    .line 1258
    .line 1259
    invoke-static {v1, v2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1260
    .line 1261
    .line 1262
    check-cast v1, Ln3/r;

    .line 1263
    .line 1264
    new-instance v5, Ln3/s;

    .line 1265
    .line 1266
    invoke-direct {v5, v1}, Ln3/s;-><init>(Ln3/r;)V

    .line 1267
    .line 1268
    .line 1269
    goto/16 :goto_23

    .line 1270
    .line 1271
    :cond_33
    const/16 v3, -0x79

    .line 1272
    .line 1273
    if-ne v1, v3, :cond_35

    .line 1274
    .line 1275
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1276
    .line 1277
    .line 1278
    move-result-object v1

    .line 1279
    instance-of v2, v1, Ljava/util/List;

    .line 1280
    .line 1281
    if-eqz v2, :cond_34

    .line 1282
    .line 1283
    check-cast v1, Ljava/util/List;

    .line 1284
    .line 1285
    goto :goto_1f

    .line 1286
    :cond_34
    move-object v1, v5

    .line 1287
    :goto_1f
    if-eqz v1, :cond_3c

    .line 1288
    .line 1289
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v1

    .line 1293
    check-cast v1, Ljava/lang/Long;

    .line 1294
    .line 1295
    new-instance v5, Ln3/w;

    .line 1296
    .line 1297
    invoke-direct {v5, v1}, Ln3/w;-><init>(Ljava/lang/Long;)V

    .line 1298
    .line 1299
    .line 1300
    goto/16 :goto_23

    .line 1301
    .line 1302
    :cond_35
    const/16 v3, -0x78

    .line 1303
    .line 1304
    if-ne v1, v3, :cond_37

    .line 1305
    .line 1306
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v1

    .line 1310
    instance-of v2, v1, Ljava/util/List;

    .line 1311
    .line 1312
    if-eqz v2, :cond_36

    .line 1313
    .line 1314
    check-cast v1, Ljava/util/List;

    .line 1315
    .line 1316
    goto :goto_20

    .line 1317
    :cond_36
    move-object v1, v5

    .line 1318
    :goto_20
    if-eqz v1, :cond_3c

    .line 1319
    .line 1320
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1321
    .line 1322
    .line 1323
    move-result-object v2

    .line 1324
    const-string v3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceType"

    .line 1325
    .line 1326
    invoke-static {v2, v3}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1327
    .line 1328
    .line 1329
    check-cast v2, Ln3/v;

    .line 1330
    .line 1331
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1332
    .line 1333
    .line 1334
    move-result-object v1

    .line 1335
    check-cast v1, Ln3/t;

    .line 1336
    .line 1337
    new-instance v5, Ln3/u;

    .line 1338
    .line 1339
    invoke-direct {v5, v2, v1}, Ln3/u;-><init>(Ln3/v;Ln3/t;)V

    .line 1340
    .line 1341
    .line 1342
    goto :goto_23

    .line 1343
    :cond_37
    const/16 v3, -0x77

    .line 1344
    .line 1345
    if-ne v1, v3, :cond_39

    .line 1346
    .line 1347
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v1

    .line 1351
    instance-of v2, v1, Ljava/util/List;

    .line 1352
    .line 1353
    if-eqz v2, :cond_38

    .line 1354
    .line 1355
    check-cast v1, Ljava/util/List;

    .line 1356
    .line 1357
    goto :goto_21

    .line 1358
    :cond_38
    move-object v1, v5

    .line 1359
    :goto_21
    if-eqz v1, :cond_3c

    .line 1360
    .line 1361
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v2

    .line 1365
    const-string v3, "null cannot be cast to non-null type kotlin.String"

    .line 1366
    .line 1367
    invoke-static {v2, v3}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1368
    .line 1369
    .line 1370
    check-cast v2, Ljava/lang/String;

    .line 1371
    .line 1372
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1373
    .line 1374
    .line 1375
    move-result-object v1

    .line 1376
    check-cast v1, Ljava/lang/String;

    .line 1377
    .line 1378
    new-instance v5, Ln3/a;

    .line 1379
    .line 1380
    invoke-direct {v5, v2, v1}, Ln3/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 1381
    .line 1382
    .line 1383
    goto :goto_23

    .line 1384
    :cond_39
    const/16 v3, -0x76

    .line 1385
    .line 1386
    if-ne v1, v3, :cond_3b

    .line 1387
    .line 1388
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1389
    .line 1390
    .line 1391
    move-result-object v1

    .line 1392
    instance-of v2, v1, Ljava/util/List;

    .line 1393
    .line 1394
    if-eqz v2, :cond_3a

    .line 1395
    .line 1396
    check-cast v1, Ljava/util/List;

    .line 1397
    .line 1398
    goto :goto_22

    .line 1399
    :cond_3a
    move-object v1, v5

    .line 1400
    :goto_22
    if-eqz v1, :cond_3c

    .line 1401
    .line 1402
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1403
    .line 1404
    .line 1405
    move-result-object v2

    .line 1406
    const-string v3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.CacheRetrievalType"

    .line 1407
    .line 1408
    invoke-static {v2, v3}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1409
    .line 1410
    .line 1411
    check-cast v2, Ln3/c;

    .line 1412
    .line 1413
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1414
    .line 1415
    .line 1416
    move-result-object v3

    .line 1417
    check-cast v3, Ln3/a;

    .line 1418
    .line 1419
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1420
    .line 1421
    .line 1422
    move-result-object v1

    .line 1423
    const-string v4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"

    .line 1424
    .line 1425
    invoke-static {v1, v4}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1426
    .line 1427
    .line 1428
    check-cast v1, Ljava/util/List;

    .line 1429
    .line 1430
    new-instance v5, Ln3/b;

    .line 1431
    .line 1432
    invoke-direct {v5, v2, v3, v1}, Ln3/b;-><init>(Ln3/c;Ln3/a;Ljava/util/List;)V

    .line 1433
    .line 1434
    .line 1435
    goto :goto_23

    .line 1436
    :cond_3b
    invoke-super/range {p0 .. p2}, Lh3/u;->f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v5

    .line 1440
    :cond_3c
    :goto_23
    return-object v5

    .line 1441
    :pswitch_2
    const-string v3, "buffer"

    .line 1442
    .line 1443
    invoke-static {v2, v3}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1444
    .line 1445
    .line 1446
    const/16 v3, -0x7f

    .line 1447
    .line 1448
    const/4 v4, 0x0

    .line 1449
    const/4 v5, 0x0

    .line 1450
    if-ne v1, v3, :cond_3e

    .line 1451
    .line 1452
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1453
    .line 1454
    .line 1455
    move-result-object v1

    .line 1456
    instance-of v2, v1, Ljava/util/List;

    .line 1457
    .line 1458
    if-eqz v2, :cond_3d

    .line 1459
    .line 1460
    check-cast v1, Ljava/util/List;

    .line 1461
    .line 1462
    goto :goto_24

    .line 1463
    :cond_3d
    move-object v1, v5

    .line 1464
    :goto_24
    if-eqz v1, :cond_41

    .line 1465
    .line 1466
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1467
    .line 1468
    .line 1469
    move-result-object v1

    .line 1470
    check-cast v1, Ljava/lang/Boolean;

    .line 1471
    .line 1472
    new-instance v5, Lb;

    .line 1473
    .line 1474
    invoke-direct {v5, v1}, Lb;-><init>(Ljava/lang/Boolean;)V

    .line 1475
    .line 1476
    .line 1477
    goto :goto_26

    .line 1478
    :cond_3e
    const/16 v3, -0x7e

    .line 1479
    .line 1480
    if-ne v1, v3, :cond_40

    .line 1481
    .line 1482
    invoke-virtual {v0, v2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1483
    .line 1484
    .line 1485
    move-result-object v1

    .line 1486
    instance-of v2, v1, Ljava/util/List;

    .line 1487
    .line 1488
    if-eqz v2, :cond_3f

    .line 1489
    .line 1490
    check-cast v1, Ljava/util/List;

    .line 1491
    .line 1492
    goto :goto_25

    .line 1493
    :cond_3f
    move-object v1, v5

    .line 1494
    :goto_25
    if-eqz v1, :cond_41

    .line 1495
    .line 1496
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1497
    .line 1498
    .line 1499
    move-result-object v1

    .line 1500
    check-cast v1, Ljava/lang/Boolean;

    .line 1501
    .line 1502
    new-instance v5, La;

    .line 1503
    .line 1504
    invoke-direct {v5, v1}, La;-><init>(Ljava/lang/Boolean;)V

    .line 1505
    .line 1506
    .line 1507
    goto :goto_26

    .line 1508
    :cond_40
    invoke-super/range {p0 .. p2}, Lh3/u;->f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1509
    .line 1510
    .line 1511
    move-result-object v5

    .line 1512
    :cond_41
    :goto_26
    return-object v5

    .line 1513
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public k(Lh3/t;Ljava/lang/Object;)V
    .locals 11

    .line 1
    iget v0, p0, Lf;->d:I

    .line 2
    .line 3
    const/16 v1, 0x8a

    .line 4
    .line 5
    const/16 v2, 0x89

    .line 6
    .line 7
    const/16 v3, 0x88

    .line 8
    .line 9
    const/16 v4, 0x87

    .line 10
    .line 11
    const/16 v5, 0x86

    .line 12
    .line 13
    const/16 v6, 0x85

    .line 14
    .line 15
    const/16 v7, 0x84

    .line 16
    .line 17
    const/16 v8, 0x83

    .line 18
    .line 19
    const/16 v9, 0x82

    .line 20
    .line 21
    const/16 v10, 0x81

    .line 22
    .line 23
    packed-switch v0, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    instance-of v0, p2, Lu3/n;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1, v10}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 31
    .line 32
    .line 33
    check-cast p2, Lu3/n;

    .line 34
    .line 35
    iget p2, p2, Lu3/n;->k:I

    .line 36
    .line 37
    int-to-long v0, p2

    .line 38
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    instance-of v0, p2, Lu3/j;

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1, v9}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 51
    .line 52
    .line 53
    check-cast p2, Lu3/j;

    .line 54
    .line 55
    iget p2, p2, Lu3/j;->k:I

    .line 56
    .line 57
    int-to-long v0, p2

    .line 58
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    instance-of v0, p2, Lu3/r;

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    invoke-virtual {p1, v8}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 71
    .line 72
    .line 73
    check-cast p2, Lu3/r;

    .line 74
    .line 75
    iget p2, p2, Lu3/r;->k:I

    .line 76
    .line 77
    int-to-long v0, p2

    .line 78
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    instance-of v0, p2, Lu3/G;

    .line 87
    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    invoke-virtual {p1, v7}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 91
    .line 92
    .line 93
    check-cast p2, Lu3/G;

    .line 94
    .line 95
    iget p2, p2, Lu3/G;->k:I

    .line 96
    .line 97
    int-to-long v0, p2

    .line 98
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_3
    instance-of v0, p2, Lu3/q;

    .line 107
    .line 108
    if-eqz v0, :cond_4

    .line 109
    .line 110
    invoke-virtual {p1, v6}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 111
    .line 112
    .line 113
    check-cast p2, Lu3/q;

    .line 114
    .line 115
    iget p2, p2, Lu3/q;->k:I

    .line 116
    .line 117
    int-to-long v0, p2

    .line 118
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_4
    instance-of v0, p2, Lu3/T;

    .line 127
    .line 128
    if-eqz v0, :cond_5

    .line 129
    .line 130
    invoke-virtual {p1, v5}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 131
    .line 132
    .line 133
    check-cast p2, Lu3/T;

    .line 134
    .line 135
    iget p2, p2, Lu3/T;->k:I

    .line 136
    .line 137
    int-to-long v0, p2

    .line 138
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_5
    invoke-super {p0, p1, p2}, Lh3/u;->k(Lh3/t;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :goto_0
    return-void

    .line 150
    :pswitch_0
    instance-of v0, p2, Lr3/q;

    .line 151
    .line 152
    if-eqz v0, :cond_6

    .line 153
    .line 154
    invoke-virtual {p1, v10}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 155
    .line 156
    .line 157
    check-cast p2, Lr3/q;

    .line 158
    .line 159
    iget p2, p2, Lr3/q;->k:I

    .line 160
    .line 161
    int-to-long v0, p2

    .line 162
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    goto/16 :goto_1

    .line 170
    .line 171
    :cond_6
    instance-of v0, p2, Lr3/o;

    .line 172
    .line 173
    if-eqz v0, :cond_7

    .line 174
    .line 175
    invoke-virtual {p1, v9}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 176
    .line 177
    .line 178
    check-cast p2, Lr3/o;

    .line 179
    .line 180
    iget p2, p2, Lr3/o;->k:I

    .line 181
    .line 182
    int-to-long v0, p2

    .line 183
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    goto/16 :goto_1

    .line 191
    .line 192
    :cond_7
    instance-of v0, p2, Lr3/j;

    .line 193
    .line 194
    if-eqz v0, :cond_8

    .line 195
    .line 196
    invoke-virtual {p1, v8}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 197
    .line 198
    .line 199
    check-cast p2, Lr3/j;

    .line 200
    .line 201
    invoke-virtual {p2}, Lr3/j;->a()Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    goto/16 :goto_1

    .line 209
    .line 210
    :cond_8
    instance-of v0, p2, Lr3/t;

    .line 211
    .line 212
    if-eqz v0, :cond_9

    .line 213
    .line 214
    invoke-virtual {p1, v7}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 215
    .line 216
    .line 217
    check-cast p2, Lr3/t;

    .line 218
    .line 219
    iget-object p2, p2, Lr3/t;->a:Lr3/o;

    .line 220
    .line 221
    invoke-static {p2}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    goto/16 :goto_1

    .line 229
    .line 230
    :cond_9
    instance-of v0, p2, Lr3/k;

    .line 231
    .line 232
    if-eqz v0, :cond_a

    .line 233
    .line 234
    invoke-virtual {p1, v6}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 235
    .line 236
    .line 237
    check-cast p2, Lr3/k;

    .line 238
    .line 239
    iget-boolean p2, p2, Lr3/k;->a:Z

    .line 240
    .line 241
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 242
    .line 243
    .line 244
    move-result-object p2

    .line 245
    invoke-static {p2}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 246
    .line 247
    .line 248
    move-result-object p2

    .line 249
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    goto/16 :goto_1

    .line 253
    .line 254
    :cond_a
    instance-of v0, p2, Lr3/d;

    .line 255
    .line 256
    if-eqz v0, :cond_b

    .line 257
    .line 258
    invoke-virtual {p1, v5}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 259
    .line 260
    .line 261
    check-cast p2, Lr3/d;

    .line 262
    .line 263
    iget-object p2, p2, Lr3/d;->a:Ljava/lang/String;

    .line 264
    .line 265
    invoke-static {p2}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 266
    .line 267
    .line 268
    move-result-object p2

    .line 269
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    goto/16 :goto_1

    .line 273
    .line 274
    :cond_b
    instance-of v0, p2, Lr3/r;

    .line 275
    .line 276
    if-eqz v0, :cond_c

    .line 277
    .line 278
    invoke-virtual {p1, v4}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 279
    .line 280
    .line 281
    check-cast p2, Lr3/r;

    .line 282
    .line 283
    iget-wide v0, p2, Lr3/r;->a:J

    .line 284
    .line 285
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    invoke-static {p2}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    goto/16 :goto_1

    .line 297
    .line 298
    :cond_c
    instance-of v0, p2, Lr3/f;

    .line 299
    .line 300
    if-eqz v0, :cond_d

    .line 301
    .line 302
    invoke-virtual {p1, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 303
    .line 304
    .line 305
    check-cast p2, Lr3/f;

    .line 306
    .line 307
    invoke-virtual {p2}, Lr3/f;->a()Ljava/util/List;

    .line 308
    .line 309
    .line 310
    move-result-object p2

    .line 311
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    goto :goto_1

    .line 315
    :cond_d
    instance-of v0, p2, Lr3/v;

    .line 316
    .line 317
    if-eqz v0, :cond_e

    .line 318
    .line 319
    invoke-virtual {p1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 320
    .line 321
    .line 322
    check-cast p2, Lr3/v;

    .line 323
    .line 324
    invoke-virtual {p2}, Lr3/v;->a()Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object p2

    .line 328
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 329
    .line 330
    .line 331
    goto :goto_1

    .line 332
    :cond_e
    instance-of v0, p2, Lr3/s;

    .line 333
    .line 334
    if-eqz v0, :cond_f

    .line 335
    .line 336
    invoke-virtual {p1, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 337
    .line 338
    .line 339
    check-cast p2, Lr3/s;

    .line 340
    .line 341
    invoke-virtual {p2}, Lr3/s;->a()Ljava/util/List;

    .line 342
    .line 343
    .line 344
    move-result-object p2

    .line 345
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    goto :goto_1

    .line 349
    :cond_f
    instance-of v0, p2, Lr3/e;

    .line 350
    .line 351
    if-eqz v0, :cond_10

    .line 352
    .line 353
    const/16 v0, 0x8b

    .line 354
    .line 355
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 356
    .line 357
    .line 358
    check-cast p2, Lr3/e;

    .line 359
    .line 360
    invoke-virtual {p2}, Lr3/e;->a()Ljava/util/List;

    .line 361
    .line 362
    .line 363
    move-result-object p2

    .line 364
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 365
    .line 366
    .line 367
    goto :goto_1

    .line 368
    :cond_10
    instance-of v0, p2, Lr3/g;

    .line 369
    .line 370
    if-eqz v0, :cond_11

    .line 371
    .line 372
    const/16 v0, 0x8c

    .line 373
    .line 374
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 375
    .line 376
    .line 377
    check-cast p2, Lr3/g;

    .line 378
    .line 379
    invoke-virtual {p2}, Lr3/g;->a()Ljava/util/List;

    .line 380
    .line 381
    .line 382
    move-result-object p2

    .line 383
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    goto :goto_1

    .line 387
    :cond_11
    instance-of v0, p2, Lr3/n;

    .line 388
    .line 389
    if-eqz v0, :cond_12

    .line 390
    .line 391
    const/16 v0, 0x8d

    .line 392
    .line 393
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 394
    .line 395
    .line 396
    check-cast p2, Lr3/n;

    .line 397
    .line 398
    iget-object p2, p2, Lr3/n;->a:Ljava/util/List;

    .line 399
    .line 400
    invoke-static {p2}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 401
    .line 402
    .line 403
    move-result-object p2

    .line 404
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 405
    .line 406
    .line 407
    goto :goto_1

    .line 408
    :cond_12
    invoke-super {p0, p1, p2}, Lh3/u;->k(Lh3/t;Ljava/lang/Object;)V

    .line 409
    .line 410
    .line 411
    :goto_1
    return-void

    .line 412
    :pswitch_1
    instance-of v0, p2, Ln3/t;

    .line 413
    .line 414
    if-eqz v0, :cond_13

    .line 415
    .line 416
    invoke-virtual {p1, v10}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 417
    .line 418
    .line 419
    check-cast p2, Ln3/t;

    .line 420
    .line 421
    iget p2, p2, Ln3/t;->k:I

    .line 422
    .line 423
    int-to-long v0, p2

    .line 424
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 425
    .line 426
    .line 427
    move-result-object p2

    .line 428
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    goto/16 :goto_2

    .line 432
    .line 433
    :cond_13
    instance-of v0, p2, Ln3/v;

    .line 434
    .line 435
    if-eqz v0, :cond_14

    .line 436
    .line 437
    invoke-virtual {p1, v9}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 438
    .line 439
    .line 440
    check-cast p2, Ln3/v;

    .line 441
    .line 442
    iget p2, p2, Ln3/v;->k:I

    .line 443
    .line 444
    int-to-long v0, p2

    .line 445
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 446
    .line 447
    .line 448
    move-result-object p2

    .line 449
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 450
    .line 451
    .line 452
    goto/16 :goto_2

    .line 453
    .line 454
    :cond_14
    instance-of v0, p2, Ln3/c;

    .line 455
    .line 456
    if-eqz v0, :cond_15

    .line 457
    .line 458
    invoke-virtual {p1, v8}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 459
    .line 460
    .line 461
    check-cast p2, Ln3/c;

    .line 462
    .line 463
    iget p2, p2, Ln3/c;->k:I

    .line 464
    .line 465
    int-to-long v0, p2

    .line 466
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 467
    .line 468
    .line 469
    move-result-object p2

    .line 470
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    goto/16 :goto_2

    .line 474
    .line 475
    :cond_15
    instance-of v0, p2, Ln3/e;

    .line 476
    .line 477
    if-eqz v0, :cond_16

    .line 478
    .line 479
    invoke-virtual {p1, v7}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 480
    .line 481
    .line 482
    check-cast p2, Ln3/e;

    .line 483
    .line 484
    iget-boolean v0, p2, Ln3/e;->a:Z

    .line 485
    .line 486
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    iget-boolean v1, p2, Ln3/e;->b:Z

    .line 491
    .line 492
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 493
    .line 494
    .line 495
    move-result-object v1

    .line 496
    iget-object p2, p2, Ln3/e;->c:Ljava/lang/Long;

    .line 497
    .line 498
    filled-new-array {v0, v1, p2}, [Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object p2

    .line 502
    invoke-static {p2}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 503
    .line 504
    .line 505
    move-result-object p2

    .line 506
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 507
    .line 508
    .line 509
    goto/16 :goto_2

    .line 510
    .line 511
    :cond_16
    instance-of v0, p2, Ln3/r;

    .line 512
    .line 513
    if-eqz v0, :cond_17

    .line 514
    .line 515
    invoke-virtual {p1, v6}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 516
    .line 517
    .line 518
    check-cast p2, Ln3/r;

    .line 519
    .line 520
    iget-object v0, p2, Ln3/r;->a:Ljava/lang/Double;

    .line 521
    .line 522
    iget-object v1, p2, Ln3/r;->b:Ljava/lang/Double;

    .line 523
    .line 524
    iget-wide v2, p2, Ln3/r;->c:J

    .line 525
    .line 526
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 527
    .line 528
    .line 529
    move-result-object p2

    .line 530
    filled-new-array {v0, v1, p2}, [Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object p2

    .line 534
    invoke-static {p2}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 535
    .line 536
    .line 537
    move-result-object p2

    .line 538
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 539
    .line 540
    .line 541
    goto/16 :goto_2

    .line 542
    .line 543
    :cond_17
    instance-of v0, p2, Ln3/s;

    .line 544
    .line 545
    if-eqz v0, :cond_18

    .line 546
    .line 547
    invoke-virtual {p1, v5}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 548
    .line 549
    .line 550
    check-cast p2, Ln3/s;

    .line 551
    .line 552
    iget-object p2, p2, Ln3/s;->a:Ln3/r;

    .line 553
    .line 554
    invoke-static {p2}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 555
    .line 556
    .line 557
    move-result-object p2

    .line 558
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 559
    .line 560
    .line 561
    goto :goto_2

    .line 562
    :cond_18
    instance-of v0, p2, Ln3/w;

    .line 563
    .line 564
    if-eqz v0, :cond_19

    .line 565
    .line 566
    invoke-virtual {p1, v4}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 567
    .line 568
    .line 569
    check-cast p2, Ln3/w;

    .line 570
    .line 571
    iget-object p2, p2, Ln3/w;->a:Ljava/lang/Long;

    .line 572
    .line 573
    invoke-static {p2}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 574
    .line 575
    .line 576
    move-result-object p2

    .line 577
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 578
    .line 579
    .line 580
    goto :goto_2

    .line 581
    :cond_19
    instance-of v0, p2, Ln3/u;

    .line 582
    .line 583
    if-eqz v0, :cond_1a

    .line 584
    .line 585
    invoke-virtual {p1, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 586
    .line 587
    .line 588
    check-cast p2, Ln3/u;

    .line 589
    .line 590
    iget-object v0, p2, Ln3/u;->a:Ln3/v;

    .line 591
    .line 592
    iget-object p2, p2, Ln3/u;->b:Ln3/t;

    .line 593
    .line 594
    const/4 v1, 0x2

    .line 595
    new-array v1, v1, [Ljava/lang/Enum;

    .line 596
    .line 597
    const/4 v2, 0x0

    .line 598
    aput-object v0, v1, v2

    .line 599
    .line 600
    const/4 v0, 0x1

    .line 601
    aput-object p2, v1, v0

    .line 602
    .line 603
    invoke-static {v1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 604
    .line 605
    .line 606
    move-result-object p2

    .line 607
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 608
    .line 609
    .line 610
    goto :goto_2

    .line 611
    :cond_1a
    instance-of v0, p2, Ln3/a;

    .line 612
    .line 613
    if-eqz v0, :cond_1b

    .line 614
    .line 615
    invoke-virtual {p1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 616
    .line 617
    .line 618
    check-cast p2, Ln3/a;

    .line 619
    .line 620
    iget-object v0, p2, Ln3/a;->a:Ljava/lang/String;

    .line 621
    .line 622
    iget-object p2, p2, Ln3/a;->b:Ljava/lang/String;

    .line 623
    .line 624
    filled-new-array {v0, p2}, [Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object p2

    .line 628
    invoke-static {p2}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 629
    .line 630
    .line 631
    move-result-object p2

    .line 632
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 633
    .line 634
    .line 635
    goto :goto_2

    .line 636
    :cond_1b
    instance-of v0, p2, Ln3/b;

    .line 637
    .line 638
    if-eqz v0, :cond_1c

    .line 639
    .line 640
    invoke-virtual {p1, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 641
    .line 642
    .line 643
    check-cast p2, Ln3/b;

    .line 644
    .line 645
    iget-object v0, p2, Ln3/b;->a:Ln3/c;

    .line 646
    .line 647
    iget-object v1, p2, Ln3/b;->b:Ln3/a;

    .line 648
    .line 649
    iget-object p2, p2, Ln3/b;->c:Ljava/util/List;

    .line 650
    .line 651
    filled-new-array {v0, v1, p2}, [Ljava/lang/Object;

    .line 652
    .line 653
    .line 654
    move-result-object p2

    .line 655
    invoke-static {p2}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 656
    .line 657
    .line 658
    move-result-object p2

    .line 659
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 660
    .line 661
    .line 662
    goto :goto_2

    .line 663
    :cond_1c
    invoke-super {p0, p1, p2}, Lh3/u;->k(Lh3/t;Ljava/lang/Object;)V

    .line 664
    .line 665
    .line 666
    :goto_2
    return-void

    .line 667
    :pswitch_2
    instance-of v0, p2, Lb;

    .line 668
    .line 669
    if-eqz v0, :cond_1d

    .line 670
    .line 671
    invoke-virtual {p1, v10}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 672
    .line 673
    .line 674
    check-cast p2, Lb;

    .line 675
    .line 676
    iget-object p2, p2, Lb;->a:Ljava/lang/Boolean;

    .line 677
    .line 678
    invoke-static {p2}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 679
    .line 680
    .line 681
    move-result-object p2

    .line 682
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 683
    .line 684
    .line 685
    goto :goto_3

    .line 686
    :cond_1d
    instance-of v0, p2, La;

    .line 687
    .line 688
    if-eqz v0, :cond_1e

    .line 689
    .line 690
    invoke-virtual {p1, v9}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 691
    .line 692
    .line 693
    check-cast p2, La;

    .line 694
    .line 695
    iget-object p2, p2, La;->a:Ljava/lang/Boolean;

    .line 696
    .line 697
    invoke-static {p2}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 698
    .line 699
    .line 700
    move-result-object p2

    .line 701
    invoke-virtual {p0, p1, p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 702
    .line 703
    .line 704
    goto :goto_3

    .line 705
    :cond_1e
    invoke-super {p0, p1, p2}, Lh3/u;->k(Lh3/t;Ljava/lang/Object;)V

    .line 706
    .line 707
    .line 708
    :goto_3
    return-void

    .line 709
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
