.class public final Ln0/w;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ln0/k;

.field public final b:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Ln0/o;Ln0/c;Landroid/net/Uri;)V
    .locals 41

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v3, v2, Ln0/c;->i:Lv2/f0;

    .line 7
    .line 8
    const-string v4, "control"

    .line 9
    .line 10
    invoke-virtual {v3, v4}, Lv2/f0;->containsKey(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    const-string v6, "missing attribute control"

    .line 15
    .line 16
    invoke-static {v6, v5}, La/a;->h(Ljava/lang/String;Z)V

    .line 17
    .line 18
    .line 19
    new-instance v5, LU/o;

    .line 20
    .line 21
    invoke-direct {v5}, LU/o;-><init>()V

    .line 22
    .line 23
    .line 24
    iget v6, v2, Ln0/c;->e:I

    .line 25
    .line 26
    iget-object v7, v2, Ln0/c;->j:Ln0/b;

    .line 27
    .line 28
    if-lez v6, :cond_0

    .line 29
    .line 30
    iput v6, v5, LU/o;->h:I

    .line 31
    .line 32
    :cond_0
    iget v10, v7, Ln0/b;->a:I

    .line 33
    .line 34
    iget-object v13, v7, Ln0/b;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v13}, Lk2/a;->S(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    const/16 v16, 0x9

    .line 48
    .line 49
    const/16 v17, 0x7

    .line 50
    .line 51
    const/16 v18, 0x5

    .line 52
    .line 53
    const-string v12, "L16"

    .line 54
    .line 55
    const-string v14, "L8"

    .line 56
    .line 57
    const-string v15, "MP4A-LATM"

    .line 58
    .line 59
    const/16 v21, 0x8

    .line 60
    .line 61
    sparse-switch v8, :sswitch_data_0

    .line 62
    .line 63
    .line 64
    :goto_0
    const/4 v6, -0x1

    .line 65
    goto/16 :goto_1

    .line 66
    .line 67
    :sswitch_0
    const-string v8, "H263-2000"

    .line 68
    .line 69
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-nez v6, :cond_1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    const/16 v6, 0x10

    .line 77
    .line 78
    goto/16 :goto_1

    .line 79
    .line 80
    :sswitch_1
    const-string v8, "H263-1998"

    .line 81
    .line 82
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-nez v6, :cond_2

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    const/16 v6, 0xf

    .line 90
    .line 91
    goto/16 :goto_1

    .line 92
    .line 93
    :sswitch_2
    const-string v8, "MP4V-ES"

    .line 94
    .line 95
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    if-nez v6, :cond_3

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    const/16 v6, 0xe

    .line 103
    .line 104
    goto/16 :goto_1

    .line 105
    .line 106
    :sswitch_3
    const-string v8, "AMR-WB"

    .line 107
    .line 108
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    if-nez v6, :cond_4

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_4
    const/16 v6, 0xd

    .line 116
    .line 117
    goto/16 :goto_1

    .line 118
    .line 119
    :sswitch_4
    invoke-virtual {v6, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    if-nez v6, :cond_5

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_5
    const/16 v6, 0xc

    .line 127
    .line 128
    goto/16 :goto_1

    .line 129
    .line 130
    :sswitch_5
    const-string v8, "PCMU"

    .line 131
    .line 132
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    if-nez v6, :cond_6

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_6
    const/16 v6, 0xb

    .line 140
    .line 141
    goto/16 :goto_1

    .line 142
    .line 143
    :sswitch_6
    const-string v8, "PCMA"

    .line 144
    .line 145
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    if-nez v6, :cond_7

    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_7
    const/16 v6, 0xa

    .line 153
    .line 154
    goto/16 :goto_1

    .line 155
    .line 156
    :sswitch_7
    const-string v8, "OPUS"

    .line 157
    .line 158
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    if-nez v6, :cond_8

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_8
    move/from16 v6, v16

    .line 166
    .line 167
    goto/16 :goto_1

    .line 168
    .line 169
    :sswitch_8
    const-string v8, "H265"

    .line 170
    .line 171
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    if-nez v6, :cond_9

    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_9
    move/from16 v6, v21

    .line 179
    .line 180
    goto/16 :goto_1

    .line 181
    .line 182
    :sswitch_9
    const-string v8, "H264"

    .line 183
    .line 184
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v6

    .line 188
    if-nez v6, :cond_a

    .line 189
    .line 190
    goto :goto_0

    .line 191
    :cond_a
    move/from16 v6, v17

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :sswitch_a
    const-string v8, "VP9"

    .line 195
    .line 196
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    if-nez v6, :cond_b

    .line 201
    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :cond_b
    const/4 v6, 0x6

    .line 205
    goto :goto_1

    .line 206
    :sswitch_b
    const-string v8, "VP8"

    .line 207
    .line 208
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v6

    .line 212
    if-nez v6, :cond_c

    .line 213
    .line 214
    goto/16 :goto_0

    .line 215
    .line 216
    :cond_c
    move/from16 v6, v18

    .line 217
    .line 218
    goto :goto_1

    .line 219
    :sswitch_c
    invoke-virtual {v6, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    if-nez v6, :cond_d

    .line 224
    .line 225
    goto/16 :goto_0

    .line 226
    .line 227
    :cond_d
    const/4 v6, 0x4

    .line 228
    goto :goto_1

    .line 229
    :sswitch_d
    const-string v8, "AMR"

    .line 230
    .line 231
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v6

    .line 235
    if-nez v6, :cond_e

    .line 236
    .line 237
    goto/16 :goto_0

    .line 238
    .line 239
    :cond_e
    const/4 v6, 0x3

    .line 240
    goto :goto_1

    .line 241
    :sswitch_e
    const-string v8, "AC3"

    .line 242
    .line 243
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v6

    .line 247
    if-nez v6, :cond_f

    .line 248
    .line 249
    goto/16 :goto_0

    .line 250
    .line 251
    :cond_f
    const/4 v6, 0x2

    .line 252
    goto :goto_1

    .line 253
    :sswitch_f
    invoke-virtual {v6, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v6

    .line 257
    if-nez v6, :cond_10

    .line 258
    .line 259
    goto/16 :goto_0

    .line 260
    .line 261
    :cond_10
    const/4 v6, 0x1

    .line 262
    goto :goto_1

    .line 263
    :sswitch_10
    const-string v8, "MPEG4-GENERIC"

    .line 264
    .line 265
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v6

    .line 269
    if-nez v6, :cond_11

    .line 270
    .line 271
    goto/16 :goto_0

    .line 272
    .line 273
    :cond_11
    const/4 v6, 0x0

    .line 274
    :goto_1
    const-string v8, "audio/mp4a-latm"

    .line 275
    .line 276
    const/16 v24, 0x1

    .line 277
    .line 278
    const-string v11, "audio/raw"

    .line 279
    .line 280
    const-string v9, "audio/3gpp"

    .line 281
    .line 282
    move/from16 v26, v6

    .line 283
    .line 284
    const-string v6, "video/x-vnd.on2.vp8"

    .line 285
    .line 286
    move/from16 v27, v10

    .line 287
    .line 288
    const-string v10, "video/x-vnd.on2.vp9"

    .line 289
    .line 290
    const-string v0, "video/avc"

    .line 291
    .line 292
    move-object/from16 v28, v4

    .line 293
    .line 294
    const-string v4, "video/hevc"

    .line 295
    .line 296
    const-string v1, "audio/opus"

    .line 297
    .line 298
    move-object/from16 v29, v15

    .line 299
    .line 300
    const-string v15, "audio/g711-alaw"

    .line 301
    .line 302
    move-object/from16 v30, v12

    .line 303
    .line 304
    const-string v12, "audio/g711-mlaw"

    .line 305
    .line 306
    move-object/from16 v31, v14

    .line 307
    .line 308
    const-string v14, "audio/amr-wb"

    .line 309
    .line 310
    move-object/from16 v32, v4

    .line 311
    .line 312
    const-string v4, "video/mp4v-es"

    .line 313
    .line 314
    move-object/from16 v33, v14

    .line 315
    .line 316
    const-string v14, "video/3gpp"

    .line 317
    .line 318
    move-object/from16 v34, v14

    .line 319
    .line 320
    const-string v14, "audio/ac3"

    .line 321
    .line 322
    packed-switch v26, :pswitch_data_0

    .line 323
    .line 324
    .line 325
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 326
    .line 327
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    throw v0

    .line 331
    :pswitch_0
    move-object/from16 v35, v13

    .line 332
    .line 333
    move-object/from16 v26, v34

    .line 334
    .line 335
    goto :goto_3

    .line 336
    :pswitch_1
    move-object/from16 v26, v4

    .line 337
    .line 338
    :goto_2
    move-object/from16 v35, v13

    .line 339
    .line 340
    goto :goto_3

    .line 341
    :pswitch_2
    move-object/from16 v35, v13

    .line 342
    .line 343
    move-object/from16 v26, v33

    .line 344
    .line 345
    goto :goto_3

    .line 346
    :pswitch_3
    move-object/from16 v26, v12

    .line 347
    .line 348
    goto :goto_2

    .line 349
    :pswitch_4
    move-object/from16 v35, v13

    .line 350
    .line 351
    move-object/from16 v26, v15

    .line 352
    .line 353
    goto :goto_3

    .line 354
    :pswitch_5
    move-object/from16 v26, v1

    .line 355
    .line 356
    goto :goto_2

    .line 357
    :pswitch_6
    move-object/from16 v35, v13

    .line 358
    .line 359
    move-object/from16 v26, v32

    .line 360
    .line 361
    goto :goto_3

    .line 362
    :pswitch_7
    move-object/from16 v26, v0

    .line 363
    .line 364
    goto :goto_2

    .line 365
    :pswitch_8
    move-object/from16 v26, v10

    .line 366
    .line 367
    goto :goto_2

    .line 368
    :pswitch_9
    move-object/from16 v26, v6

    .line 369
    .line 370
    goto :goto_2

    .line 371
    :pswitch_a
    move-object/from16 v26, v9

    .line 372
    .line 373
    goto :goto_2

    .line 374
    :pswitch_b
    move-object/from16 v35, v13

    .line 375
    .line 376
    move-object/from16 v26, v14

    .line 377
    .line 378
    goto :goto_3

    .line 379
    :pswitch_c
    move-object/from16 v26, v11

    .line 380
    .line 381
    goto :goto_2

    .line 382
    :pswitch_d
    move-object/from16 v26, v8

    .line 383
    .line 384
    goto :goto_2

    .line 385
    :goto_3
    invoke-static/range {v26 .. v26}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v13

    .line 389
    iput-object v13, v5, LU/o;->m:Ljava/lang/String;

    .line 390
    .line 391
    iget v13, v7, Ln0/b;->c:I

    .line 392
    .line 393
    move-object/from16 v36, v8

    .line 394
    .line 395
    const-string v8, "audio"

    .line 396
    .line 397
    iget-object v2, v2, Ln0/c;->a:Ljava/lang/String;

    .line 398
    .line 399
    invoke-virtual {v8, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v2

    .line 403
    if-eqz v2, :cond_14

    .line 404
    .line 405
    iget v2, v7, Ln0/b;->d:I

    .line 406
    .line 407
    const/4 v7, -0x1

    .line 408
    if-eq v2, v7, :cond_12

    .line 409
    .line 410
    move-object/from16 v8, v26

    .line 411
    .line 412
    goto :goto_4

    .line 413
    :cond_12
    move-object/from16 v8, v26

    .line 414
    .line 415
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    if-eqz v2, :cond_13

    .line 420
    .line 421
    const/4 v2, 0x6

    .line 422
    goto :goto_4

    .line 423
    :cond_13
    move/from16 v2, v24

    .line 424
    .line 425
    :goto_4
    iput v13, v5, LU/o;->F:I

    .line 426
    .line 427
    iput v2, v5, LU/o;->E:I

    .line 428
    .line 429
    move v7, v2

    .line 430
    goto :goto_5

    .line 431
    :cond_14
    move-object/from16 v8, v26

    .line 432
    .line 433
    const/4 v7, -0x1

    .line 434
    :goto_5
    const-string v2, "fmtp"

    .line 435
    .line 436
    invoke-virtual {v3, v2}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    check-cast v2, Ljava/lang/String;

    .line 441
    .line 442
    if-nez v2, :cond_15

    .line 443
    .line 444
    sget-object v2, Lv2/f0;->q:Lv2/f0;

    .line 445
    .line 446
    move-object/from16 v26, v3

    .line 447
    .line 448
    move/from16 p2, v7

    .line 449
    .line 450
    move/from16 v37, v13

    .line 451
    .line 452
    goto :goto_8

    .line 453
    :cond_15
    sget-object v26, LX/G;->a:Ljava/lang/String;

    .line 454
    .line 455
    move-object/from16 v26, v3

    .line 456
    .line 457
    const-string v3, " "

    .line 458
    .line 459
    move/from16 v37, v13

    .line 460
    .line 461
    const/4 v13, 0x2

    .line 462
    invoke-virtual {v2, v3, v13}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v3

    .line 466
    move/from16 p2, v7

    .line 467
    .line 468
    array-length v7, v3

    .line 469
    if-ne v7, v13, :cond_16

    .line 470
    .line 471
    move/from16 v7, v24

    .line 472
    .line 473
    goto :goto_6

    .line 474
    :cond_16
    const/4 v7, 0x0

    .line 475
    :goto_6
    invoke-static {v2, v7}, La/a;->h(Ljava/lang/String;Z)V

    .line 476
    .line 477
    .line 478
    aget-object v2, v3, v24

    .line 479
    .line 480
    const-string v3, ";\\s?"

    .line 481
    .line 482
    const/4 v7, 0x0

    .line 483
    invoke-virtual {v2, v3, v7}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    new-instance v3, Lc0/k;

    .line 488
    .line 489
    const/4 v13, 0x4

    .line 490
    invoke-direct {v3, v13}, Lc0/k;-><init>(I)V

    .line 491
    .line 492
    .line 493
    array-length v13, v2

    .line 494
    move/from16 v23, v7

    .line 495
    .line 496
    :goto_7
    if-ge v7, v13, :cond_17

    .line 497
    .line 498
    move-object/from16 v38, v2

    .line 499
    .line 500
    aget-object v2, v38, v7

    .line 501
    .line 502
    move/from16 v39, v7

    .line 503
    .line 504
    const-string v7, "="

    .line 505
    .line 506
    move/from16 v40, v13

    .line 507
    .line 508
    const/4 v13, 0x2

    .line 509
    invoke-virtual {v2, v7, v13}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v2

    .line 513
    aget-object v7, v2, v23

    .line 514
    .line 515
    aget-object v2, v2, v24

    .line 516
    .line 517
    invoke-virtual {v3, v7, v2}, Lc0/k;->g(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 518
    .line 519
    .line 520
    add-int/lit8 v7, v39, 0x1

    .line 521
    .line 522
    move-object/from16 v2, v38

    .line 523
    .line 524
    move/from16 v13, v40

    .line 525
    .line 526
    const/16 v23, 0x0

    .line 527
    .line 528
    goto :goto_7

    .line 529
    :cond_17
    move/from16 v2, v24

    .line 530
    .line 531
    invoke-virtual {v3, v2}, Lc0/k;->b(Z)Lv2/f0;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    move-object v2, v3

    .line 536
    :goto_8
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 537
    .line 538
    .line 539
    move-result v3

    .line 540
    sparse-switch v3, :sswitch_data_1

    .line 541
    .line 542
    .line 543
    goto/16 :goto_9

    .line 544
    .line 545
    :sswitch_11
    invoke-virtual {v8, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    move-result v0

    .line 549
    if-eqz v0, :cond_18

    .line 550
    .line 551
    const/16 v12, 0xd

    .line 552
    .line 553
    goto/16 :goto_a

    .line 554
    .line 555
    :sswitch_12
    invoke-virtual {v8, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 556
    .line 557
    .line 558
    move-result v0

    .line 559
    if-eqz v0, :cond_18

    .line 560
    .line 561
    const/16 v12, 0xc

    .line 562
    .line 563
    goto/16 :goto_a

    .line 564
    .line 565
    :sswitch_13
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 566
    .line 567
    .line 568
    move-result v0

    .line 569
    if-eqz v0, :cond_18

    .line 570
    .line 571
    move/from16 v12, v16

    .line 572
    .line 573
    goto/16 :goto_a

    .line 574
    .line 575
    :sswitch_14
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 576
    .line 577
    .line 578
    move-result v0

    .line 579
    if-eqz v0, :cond_18

    .line 580
    .line 581
    move/from16 v12, v21

    .line 582
    .line 583
    goto/16 :goto_a

    .line 584
    .line 585
    :sswitch_15
    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 586
    .line 587
    .line 588
    move-result v0

    .line 589
    if-eqz v0, :cond_18

    .line 590
    .line 591
    const/4 v12, 0x3

    .line 592
    goto :goto_a

    .line 593
    :sswitch_16
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 594
    .line 595
    .line 596
    move-result v0

    .line 597
    if-eqz v0, :cond_18

    .line 598
    .line 599
    const/4 v12, 0x1

    .line 600
    goto :goto_a

    .line 601
    :sswitch_17
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 602
    .line 603
    .line 604
    move-result v0

    .line 605
    if-eqz v0, :cond_18

    .line 606
    .line 607
    const/4 v12, 0x6

    .line 608
    goto :goto_a

    .line 609
    :sswitch_18
    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 610
    .line 611
    .line 612
    move-result v0

    .line 613
    if-eqz v0, :cond_18

    .line 614
    .line 615
    const/4 v12, 0x4

    .line 616
    goto :goto_a

    .line 617
    :sswitch_19
    invoke-virtual {v8, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 618
    .line 619
    .line 620
    move-result v0

    .line 621
    if-eqz v0, :cond_18

    .line 622
    .line 623
    const/16 v12, 0xa

    .line 624
    .line 625
    goto :goto_a

    .line 626
    :sswitch_1a
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 627
    .line 628
    .line 629
    move-result v0

    .line 630
    if-eqz v0, :cond_18

    .line 631
    .line 632
    const/16 v12, 0xb

    .line 633
    .line 634
    goto :goto_a

    .line 635
    :sswitch_1b
    move-object/from16 v0, v36

    .line 636
    .line 637
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 638
    .line 639
    .line 640
    move-result v0

    .line 641
    if-eqz v0, :cond_18

    .line 642
    .line 643
    const/4 v12, 0x0

    .line 644
    goto :goto_a

    .line 645
    :sswitch_1c
    move-object/from16 v0, v33

    .line 646
    .line 647
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 648
    .line 649
    .line 650
    move-result v0

    .line 651
    if-eqz v0, :cond_18

    .line 652
    .line 653
    const/4 v12, 0x2

    .line 654
    goto :goto_a

    .line 655
    :sswitch_1d
    move-object/from16 v0, v32

    .line 656
    .line 657
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 658
    .line 659
    .line 660
    move-result v0

    .line 661
    if-eqz v0, :cond_18

    .line 662
    .line 663
    move/from16 v12, v17

    .line 664
    .line 665
    goto :goto_a

    .line 666
    :sswitch_1e
    move-object/from16 v0, v34

    .line 667
    .line 668
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 669
    .line 670
    .line 671
    move-result v0

    .line 672
    if-eqz v0, :cond_18

    .line 673
    .line 674
    move/from16 v12, v18

    .line 675
    .line 676
    goto :goto_a

    .line 677
    :cond_18
    :goto_9
    const/4 v12, -0x1

    .line 678
    :goto_a
    const-string v0, "config"

    .line 679
    .line 680
    const/16 v1, 0x120

    .line 681
    .line 682
    const/16 v3, 0x160

    .line 683
    .line 684
    const/16 v4, 0x140

    .line 685
    .line 686
    const-string v6, "profile-level-id"

    .line 687
    .line 688
    const-string v7, "missing attribute fmtp"

    .line 689
    .line 690
    const/16 v8, 0xf0

    .line 691
    .line 692
    packed-switch v12, :pswitch_data_1

    .line 693
    .line 694
    .line 695
    move-object/from16 v13, v35

    .line 696
    .line 697
    :cond_19
    :goto_b
    move/from16 v11, v37

    .line 698
    .line 699
    :goto_c
    const/4 v7, 0x0

    .line 700
    const/4 v9, 0x1

    .line 701
    goto/16 :goto_25

    .line 702
    .line 703
    :pswitch_e
    move-object/from16 v0, v31

    .line 704
    .line 705
    move-object/from16 v13, v35

    .line 706
    .line 707
    invoke-virtual {v13, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 708
    .line 709
    .line 710
    move-result v1

    .line 711
    if-nez v1, :cond_1b

    .line 712
    .line 713
    move-object/from16 v1, v30

    .line 714
    .line 715
    invoke-virtual {v13, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 716
    .line 717
    .line 718
    move-result v1

    .line 719
    if-eqz v1, :cond_1a

    .line 720
    .line 721
    goto :goto_d

    .line 722
    :cond_1a
    const/4 v1, 0x0

    .line 723
    goto :goto_e

    .line 724
    :cond_1b
    :goto_d
    const/4 v1, 0x1

    .line 725
    :goto_e
    invoke-static {v1}, La/a;->i(Z)V

    .line 726
    .line 727
    .line 728
    invoke-virtual {v13, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 729
    .line 730
    .line 731
    move-result v0

    .line 732
    if-eqz v0, :cond_1c

    .line 733
    .line 734
    const/4 v9, 0x3

    .line 735
    goto :goto_f

    .line 736
    :cond_1c
    const/high16 v9, 0x10000000

    .line 737
    .line 738
    :goto_f
    iput v9, v5, LU/o;->G:I

    .line 739
    .line 740
    goto :goto_b

    .line 741
    :pswitch_f
    move-object/from16 v13, v35

    .line 742
    .line 743
    iput v4, v5, LU/o;->t:I

    .line 744
    .line 745
    iput v8, v5, LU/o;->u:I

    .line 746
    .line 747
    goto :goto_b

    .line 748
    :pswitch_10
    move-object/from16 v13, v35

    .line 749
    .line 750
    iput v4, v5, LU/o;->t:I

    .line 751
    .line 752
    iput v8, v5, LU/o;->u:I

    .line 753
    .line 754
    goto :goto_b

    .line 755
    :pswitch_11
    move-object/from16 v13, v35

    .line 756
    .line 757
    invoke-virtual {v2}, Lv2/f0;->isEmpty()Z

    .line 758
    .line 759
    .line 760
    move-result v0

    .line 761
    const/16 v24, 0x1

    .line 762
    .line 763
    xor-int/lit8 v0, v0, 0x1

    .line 764
    .line 765
    invoke-static {v7, v0}, La/a;->h(Ljava/lang/String;Z)V

    .line 766
    .line 767
    .line 768
    const-string v0, "sprop-max-don-diff"

    .line 769
    .line 770
    invoke-virtual {v2, v0}, Lv2/f0;->containsKey(Ljava/lang/Object;)Z

    .line 771
    .line 772
    .line 773
    move-result v1

    .line 774
    if-eqz v1, :cond_1e

    .line 775
    .line 776
    invoke-virtual {v2, v0}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object v0

    .line 780
    check-cast v0, Ljava/lang/String;

    .line 781
    .line 782
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 783
    .line 784
    .line 785
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 786
    .line 787
    .line 788
    move-result v0

    .line 789
    if-nez v0, :cond_1d

    .line 790
    .line 791
    const/4 v1, 0x1

    .line 792
    goto :goto_10

    .line 793
    :cond_1d
    const/4 v1, 0x0

    .line 794
    :goto_10
    const-string v3, "non-zero sprop-max-don-diff %s is not supported"

    .line 795
    .line 796
    invoke-static {v0, v3, v1}, La/a;->g(ILjava/lang/String;Z)V

    .line 797
    .line 798
    .line 799
    :cond_1e
    const-string v0, "sprop-vps"

    .line 800
    .line 801
    invoke-virtual {v2, v0}, Lv2/f0;->containsKey(Ljava/lang/Object;)Z

    .line 802
    .line 803
    .line 804
    move-result v1

    .line 805
    const-string v3, "missing sprop-vps parameter"

    .line 806
    .line 807
    invoke-static {v3, v1}, La/a;->h(Ljava/lang/String;Z)V

    .line 808
    .line 809
    .line 810
    invoke-virtual {v2, v0}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 811
    .line 812
    .line 813
    move-result-object v0

    .line 814
    check-cast v0, Ljava/lang/String;

    .line 815
    .line 816
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 817
    .line 818
    .line 819
    const-string v1, "sprop-sps"

    .line 820
    .line 821
    invoke-virtual {v2, v1}, Lv2/f0;->containsKey(Ljava/lang/Object;)Z

    .line 822
    .line 823
    .line 824
    move-result v3

    .line 825
    const-string v4, "missing sprop-sps parameter"

    .line 826
    .line 827
    invoke-static {v4, v3}, La/a;->h(Ljava/lang/String;Z)V

    .line 828
    .line 829
    .line 830
    invoke-virtual {v2, v1}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 831
    .line 832
    .line 833
    move-result-object v1

    .line 834
    check-cast v1, Ljava/lang/String;

    .line 835
    .line 836
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 837
    .line 838
    .line 839
    const-string v3, "sprop-pps"

    .line 840
    .line 841
    invoke-virtual {v2, v3}, Lv2/f0;->containsKey(Ljava/lang/Object;)Z

    .line 842
    .line 843
    .line 844
    move-result v4

    .line 845
    const-string v6, "missing sprop-pps parameter"

    .line 846
    .line 847
    invoke-static {v6, v4}, La/a;->h(Ljava/lang/String;Z)V

    .line 848
    .line 849
    .line 850
    invoke-virtual {v2, v3}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 851
    .line 852
    .line 853
    move-result-object v3

    .line 854
    check-cast v3, Ljava/lang/String;

    .line 855
    .line 856
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 857
    .line 858
    .line 859
    invoke-static {v0}, Ln0/w;->a(Ljava/lang/String;)[B

    .line 860
    .line 861
    .line 862
    move-result-object v0

    .line 863
    invoke-static {v1}, Ln0/w;->a(Ljava/lang/String;)[B

    .line 864
    .line 865
    .line 866
    move-result-object v1

    .line 867
    invoke-static {v3}, Ln0/w;->a(Ljava/lang/String;)[B

    .line 868
    .line 869
    .line 870
    move-result-object v3

    .line 871
    filled-new-array {v0, v1, v3}, [Ljava/lang/Object;

    .line 872
    .line 873
    .line 874
    move-result-object v0

    .line 875
    const/4 v1, 0x3

    .line 876
    invoke-static {v1, v0}, Lv2/r;->b(I[Ljava/lang/Object;)V

    .line 877
    .line 878
    .line 879
    invoke-static {v1, v0}, Lv2/I;->h(I[Ljava/lang/Object;)Lv2/a0;

    .line 880
    .line 881
    .line 882
    move-result-object v0

    .line 883
    iput-object v0, v5, LU/o;->p:Ljava/util/List;

    .line 884
    .line 885
    const/4 v1, 0x1

    .line 886
    invoke-virtual {v0, v1}, Lv2/a0;->get(I)Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    move-result-object v0

    .line 890
    check-cast v0, [B

    .line 891
    .line 892
    array-length v1, v0

    .line 893
    const/4 v3, 0x0

    .line 894
    const/4 v4, 0x4

    .line 895
    invoke-static {v0, v4, v1, v3}, LY/q;->i([BIILB2/b;)LY/m;

    .line 896
    .line 897
    .line 898
    move-result-object v0

    .line 899
    iget v1, v0, LY/m;->i:F

    .line 900
    .line 901
    iput v1, v5, LU/o;->z:F

    .line 902
    .line 903
    iget v1, v0, LY/m;->f:I

    .line 904
    .line 905
    iput v1, v5, LU/o;->u:I

    .line 906
    .line 907
    iget v1, v0, LY/m;->e:I

    .line 908
    .line 909
    iput v1, v5, LU/o;->t:I

    .line 910
    .line 911
    iget v7, v0, LY/m;->k:I

    .line 912
    .line 913
    iget v8, v0, LY/m;->l:I

    .line 914
    .line 915
    iget v9, v0, LY/m;->m:I

    .line 916
    .line 917
    iget v1, v0, LY/m;->c:I

    .line 918
    .line 919
    add-int/lit8 v11, v1, 0x8

    .line 920
    .line 921
    iget v1, v0, LY/m;->d:I

    .line 922
    .line 923
    add-int/lit8 v12, v1, 0x8

    .line 924
    .line 925
    new-instance v6, LU/g;

    .line 926
    .line 927
    const/4 v10, 0x0

    .line 928
    invoke-direct/range {v6 .. v12}, LU/g;-><init>(III[BII)V

    .line 929
    .line 930
    .line 931
    iput-object v6, v5, LU/o;->C:LU/g;

    .line 932
    .line 933
    iget-object v0, v0, LY/m;->b:LY/j;

    .line 934
    .line 935
    if-eqz v0, :cond_19

    .line 936
    .line 937
    iget v6, v0, LY/j;->a:I

    .line 938
    .line 939
    iget-boolean v7, v0, LY/j;->b:Z

    .line 940
    .line 941
    iget v8, v0, LY/j;->c:I

    .line 942
    .line 943
    iget v9, v0, LY/j;->d:I

    .line 944
    .line 945
    iget-object v10, v0, LY/j;->e:[I

    .line 946
    .line 947
    iget v11, v0, LY/j;->f:I

    .line 948
    .line 949
    invoke-static/range {v6 .. v11}, LX/d;->b(IZII[II)Ljava/lang/String;

    .line 950
    .line 951
    .line 952
    move-result-object v0

    .line 953
    iput-object v0, v5, LU/o;->j:Ljava/lang/String;

    .line 954
    .line 955
    goto/16 :goto_b

    .line 956
    .line 957
    :pswitch_12
    move-object/from16 v13, v35

    .line 958
    .line 959
    invoke-virtual {v2}, Lv2/f0;->isEmpty()Z

    .line 960
    .line 961
    .line 962
    move-result v0

    .line 963
    const/16 v24, 0x1

    .line 964
    .line 965
    xor-int/lit8 v0, v0, 0x1

    .line 966
    .line 967
    invoke-static {v7, v0}, La/a;->h(Ljava/lang/String;Z)V

    .line 968
    .line 969
    .line 970
    const-string v0, "sprop-parameter-sets"

    .line 971
    .line 972
    invoke-virtual {v2, v0}, Lv2/f0;->containsKey(Ljava/lang/Object;)Z

    .line 973
    .line 974
    .line 975
    move-result v1

    .line 976
    const-string v3, "missing sprop parameter"

    .line 977
    .line 978
    invoke-static {v3, v1}, La/a;->h(Ljava/lang/String;Z)V

    .line 979
    .line 980
    .line 981
    invoke-virtual {v2, v0}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 982
    .line 983
    .line 984
    move-result-object v0

    .line 985
    check-cast v0, Ljava/lang/String;

    .line 986
    .line 987
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 988
    .line 989
    .line 990
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 991
    .line 992
    const-string v1, ","

    .line 993
    .line 994
    const/4 v7, -0x1

    .line 995
    invoke-virtual {v0, v1, v7}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 996
    .line 997
    .line 998
    move-result-object v0

    .line 999
    array-length v1, v0

    .line 1000
    const/4 v3, 0x2

    .line 1001
    if-ne v1, v3, :cond_1f

    .line 1002
    .line 1003
    const/4 v1, 0x1

    .line 1004
    goto :goto_11

    .line 1005
    :cond_1f
    const/4 v1, 0x0

    .line 1006
    :goto_11
    const-string v3, "empty sprop value"

    .line 1007
    .line 1008
    invoke-static {v3, v1}, La/a;->h(Ljava/lang/String;Z)V

    .line 1009
    .line 1010
    .line 1011
    const/4 v7, 0x0

    .line 1012
    aget-object v1, v0, v7

    .line 1013
    .line 1014
    invoke-static {v1}, Ln0/w;->a(Ljava/lang/String;)[B

    .line 1015
    .line 1016
    .line 1017
    move-result-object v1

    .line 1018
    const/16 v24, 0x1

    .line 1019
    .line 1020
    aget-object v0, v0, v24

    .line 1021
    .line 1022
    invoke-static {v0}, Ln0/w;->a(Ljava/lang/String;)[B

    .line 1023
    .line 1024
    .line 1025
    move-result-object v0

    .line 1026
    invoke-static {v1, v0}, Lv2/I;->o(Ljava/lang/Object;Ljava/lang/Object;)Lv2/a0;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v0

    .line 1030
    iput-object v0, v5, LU/o;->p:Ljava/util/List;

    .line 1031
    .line 1032
    invoke-virtual {v0, v7}, Lv2/a0;->get(I)Ljava/lang/Object;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v0

    .line 1036
    check-cast v0, [B

    .line 1037
    .line 1038
    array-length v1, v0

    .line 1039
    const/4 v4, 0x4

    .line 1040
    invoke-static {v0, v4, v1}, LY/q;->k([BII)LY/p;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v0

    .line 1044
    iget v1, v0, LY/p;->g:F

    .line 1045
    .line 1046
    iput v1, v5, LU/o;->z:F

    .line 1047
    .line 1048
    iget v1, v0, LY/p;->f:I

    .line 1049
    .line 1050
    iput v1, v5, LU/o;->u:I

    .line 1051
    .line 1052
    iget v1, v0, LY/p;->e:I

    .line 1053
    .line 1054
    iput v1, v5, LU/o;->t:I

    .line 1055
    .line 1056
    iget v15, v0, LY/p;->p:I

    .line 1057
    .line 1058
    iget v1, v0, LY/p;->q:I

    .line 1059
    .line 1060
    iget v3, v0, LY/p;->r:I

    .line 1061
    .line 1062
    iget v4, v0, LY/p;->h:I

    .line 1063
    .line 1064
    add-int/lit8 v19, v4, 0x8

    .line 1065
    .line 1066
    iget v4, v0, LY/p;->i:I

    .line 1067
    .line 1068
    add-int/lit8 v20, v4, 0x8

    .line 1069
    .line 1070
    new-instance v14, LU/g;

    .line 1071
    .line 1072
    const/16 v18, 0x0

    .line 1073
    .line 1074
    move/from16 v16, v1

    .line 1075
    .line 1076
    move/from16 v17, v3

    .line 1077
    .line 1078
    invoke-direct/range {v14 .. v20}, LU/g;-><init>(III[BII)V

    .line 1079
    .line 1080
    .line 1081
    iput-object v14, v5, LU/o;->C:LU/g;

    .line 1082
    .line 1083
    invoke-virtual {v2, v6}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v1

    .line 1087
    check-cast v1, Ljava/lang/String;

    .line 1088
    .line 1089
    if-eqz v1, :cond_20

    .line 1090
    .line 1091
    const-string v0, "avc1."

    .line 1092
    .line 1093
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v0

    .line 1097
    iput-object v0, v5, LU/o;->j:Ljava/lang/String;

    .line 1098
    .line 1099
    goto/16 :goto_b

    .line 1100
    .line 1101
    :cond_20
    iget v1, v0, LY/p;->a:I

    .line 1102
    .line 1103
    iget v3, v0, LY/p;->b:I

    .line 1104
    .line 1105
    iget v0, v0, LY/p;->c:I

    .line 1106
    .line 1107
    invoke-static {v1, v3, v0}, LX/d;->a(III)Ljava/lang/String;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v0

    .line 1111
    iput-object v0, v5, LU/o;->j:Ljava/lang/String;

    .line 1112
    .line 1113
    goto/16 :goto_b

    .line 1114
    .line 1115
    :pswitch_13
    move-object/from16 v13, v35

    .line 1116
    .line 1117
    iput v3, v5, LU/o;->t:I

    .line 1118
    .line 1119
    iput v1, v5, LU/o;->u:I

    .line 1120
    .line 1121
    goto/16 :goto_b

    .line 1122
    .line 1123
    :pswitch_14
    move-object/from16 v13, v35

    .line 1124
    .line 1125
    invoke-virtual {v2}, Lv2/f0;->isEmpty()Z

    .line 1126
    .line 1127
    .line 1128
    move-result v4

    .line 1129
    const/16 v24, 0x1

    .line 1130
    .line 1131
    xor-int/lit8 v4, v4, 0x1

    .line 1132
    .line 1133
    invoke-static {v4}, La/a;->i(Z)V

    .line 1134
    .line 1135
    .line 1136
    invoke-virtual {v2, v0}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v0

    .line 1140
    check-cast v0, Ljava/lang/String;

    .line 1141
    .line 1142
    if-eqz v0, :cond_2b

    .line 1143
    .line 1144
    invoke-static {v0}, LX/G;->t(Ljava/lang/String;)[B

    .line 1145
    .line 1146
    .line 1147
    move-result-object v0

    .line 1148
    invoke-static {v0}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v1

    .line 1152
    iput-object v1, v5, LU/o;->p:Ljava/util/List;

    .line 1153
    .line 1154
    sget-object v1, LX/d;->a:[B

    .line 1155
    .line 1156
    new-instance v1, LX/s;

    .line 1157
    .line 1158
    invoke-direct {v1, v0}, LX/s;-><init>([B)V

    .line 1159
    .line 1160
    .line 1161
    const/4 v7, 0x0

    .line 1162
    :goto_12
    add-int/lit8 v3, v7, 0x3

    .line 1163
    .line 1164
    array-length v4, v0

    .line 1165
    if-ge v3, v4, :cond_23

    .line 1166
    .line 1167
    invoke-virtual {v1}, LX/s;->C()I

    .line 1168
    .line 1169
    .line 1170
    move-result v4

    .line 1171
    const/4 v9, 0x1

    .line 1172
    if-ne v4, v9, :cond_22

    .line 1173
    .line 1174
    aget-byte v3, v0, v3

    .line 1175
    .line 1176
    and-int/2addr v3, v8

    .line 1177
    const/16 v4, 0x20

    .line 1178
    .line 1179
    if-eq v3, v4, :cond_21

    .line 1180
    .line 1181
    goto :goto_13

    .line 1182
    :cond_21
    const/4 v1, 0x1

    .line 1183
    goto :goto_14

    .line 1184
    :cond_22
    :goto_13
    iget v3, v1, LX/s;->b:I

    .line 1185
    .line 1186
    const/16 v22, 0x2

    .line 1187
    .line 1188
    add-int/lit8 v3, v3, -0x2

    .line 1189
    .line 1190
    invoke-virtual {v1, v3}, LX/s;->M(I)V

    .line 1191
    .line 1192
    .line 1193
    add-int/lit8 v7, v7, 0x1

    .line 1194
    .line 1195
    goto :goto_12

    .line 1196
    :cond_23
    const/4 v1, 0x0

    .line 1197
    :goto_14
    const-string v3, "Invalid input: VOL not found."

    .line 1198
    .line 1199
    invoke-static {v3, v1}, La/a;->h(Ljava/lang/String;Z)V

    .line 1200
    .line 1201
    .line 1202
    new-instance v1, LX/r;

    .line 1203
    .line 1204
    array-length v3, v0

    .line 1205
    invoke-direct {v1, v0, v3}, LX/r;-><init>([BI)V

    .line 1206
    .line 1207
    .line 1208
    const/4 v4, 0x4

    .line 1209
    add-int/2addr v7, v4

    .line 1210
    mul-int/lit8 v7, v7, 0x8

    .line 1211
    .line 1212
    invoke-virtual {v1, v7}, LX/r;->t(I)V

    .line 1213
    .line 1214
    .line 1215
    const/4 v9, 0x1

    .line 1216
    invoke-virtual {v1, v9}, LX/r;->t(I)V

    .line 1217
    .line 1218
    .line 1219
    move/from16 v0, v21

    .line 1220
    .line 1221
    invoke-virtual {v1, v0}, LX/r;->t(I)V

    .line 1222
    .line 1223
    .line 1224
    invoke-virtual {v1}, LX/r;->h()Z

    .line 1225
    .line 1226
    .line 1227
    move-result v3

    .line 1228
    if-eqz v3, :cond_24

    .line 1229
    .line 1230
    invoke-virtual {v1, v4}, LX/r;->t(I)V

    .line 1231
    .line 1232
    .line 1233
    const/4 v3, 0x3

    .line 1234
    invoke-virtual {v1, v3}, LX/r;->t(I)V

    .line 1235
    .line 1236
    .line 1237
    :cond_24
    invoke-virtual {v1, v4}, LX/r;->i(I)I

    .line 1238
    .line 1239
    .line 1240
    move-result v3

    .line 1241
    const/16 v4, 0xf

    .line 1242
    .line 1243
    if-ne v3, v4, :cond_25

    .line 1244
    .line 1245
    invoke-virtual {v1, v0}, LX/r;->t(I)V

    .line 1246
    .line 1247
    .line 1248
    invoke-virtual {v1, v0}, LX/r;->t(I)V

    .line 1249
    .line 1250
    .line 1251
    :cond_25
    invoke-virtual {v1}, LX/r;->h()Z

    .line 1252
    .line 1253
    .line 1254
    move-result v0

    .line 1255
    const/4 v3, 0x2

    .line 1256
    if-eqz v0, :cond_26

    .line 1257
    .line 1258
    invoke-virtual {v1, v3}, LX/r;->t(I)V

    .line 1259
    .line 1260
    .line 1261
    const/4 v9, 0x1

    .line 1262
    invoke-virtual {v1, v9}, LX/r;->t(I)V

    .line 1263
    .line 1264
    .line 1265
    invoke-virtual {v1}, LX/r;->h()Z

    .line 1266
    .line 1267
    .line 1268
    move-result v0

    .line 1269
    if-eqz v0, :cond_26

    .line 1270
    .line 1271
    const/16 v0, 0x4f

    .line 1272
    .line 1273
    invoke-virtual {v1, v0}, LX/r;->t(I)V

    .line 1274
    .line 1275
    .line 1276
    :cond_26
    invoke-virtual {v1, v3}, LX/r;->i(I)I

    .line 1277
    .line 1278
    .line 1279
    move-result v0

    .line 1280
    if-nez v0, :cond_27

    .line 1281
    .line 1282
    const/4 v0, 0x1

    .line 1283
    goto :goto_15

    .line 1284
    :cond_27
    const/4 v0, 0x0

    .line 1285
    :goto_15
    const-string v3, "Only supports rectangular video object layer shape."

    .line 1286
    .line 1287
    invoke-static {v3, v0}, La/a;->h(Ljava/lang/String;Z)V

    .line 1288
    .line 1289
    .line 1290
    invoke-virtual {v1}, LX/r;->h()Z

    .line 1291
    .line 1292
    .line 1293
    move-result v0

    .line 1294
    invoke-static {v0}, La/a;->i(Z)V

    .line 1295
    .line 1296
    .line 1297
    const/16 v0, 0x10

    .line 1298
    .line 1299
    invoke-virtual {v1, v0}, LX/r;->i(I)I

    .line 1300
    .line 1301
    .line 1302
    move-result v0

    .line 1303
    invoke-virtual {v1}, LX/r;->h()Z

    .line 1304
    .line 1305
    .line 1306
    move-result v3

    .line 1307
    invoke-static {v3}, La/a;->i(Z)V

    .line 1308
    .line 1309
    .line 1310
    invoke-virtual {v1}, LX/r;->h()Z

    .line 1311
    .line 1312
    .line 1313
    move-result v3

    .line 1314
    if-eqz v3, :cond_2a

    .line 1315
    .line 1316
    if-lez v0, :cond_28

    .line 1317
    .line 1318
    const/4 v3, 0x1

    .line 1319
    goto :goto_16

    .line 1320
    :cond_28
    const/4 v3, 0x0

    .line 1321
    :goto_16
    invoke-static {v3}, La/a;->i(Z)V

    .line 1322
    .line 1323
    .line 1324
    const/16 v25, -0x1

    .line 1325
    .line 1326
    add-int/lit8 v0, v0, -0x1

    .line 1327
    .line 1328
    const/4 v7, 0x0

    .line 1329
    :goto_17
    if-lez v0, :cond_29

    .line 1330
    .line 1331
    add-int/lit8 v7, v7, 0x1

    .line 1332
    .line 1333
    shr-int/lit8 v0, v0, 0x1

    .line 1334
    .line 1335
    goto :goto_17

    .line 1336
    :cond_29
    invoke-virtual {v1, v7}, LX/r;->t(I)V

    .line 1337
    .line 1338
    .line 1339
    :cond_2a
    invoke-virtual {v1}, LX/r;->h()Z

    .line 1340
    .line 1341
    .line 1342
    move-result v0

    .line 1343
    invoke-static {v0}, La/a;->i(Z)V

    .line 1344
    .line 1345
    .line 1346
    const/16 v0, 0xd

    .line 1347
    .line 1348
    invoke-virtual {v1, v0}, LX/r;->i(I)I

    .line 1349
    .line 1350
    .line 1351
    move-result v3

    .line 1352
    invoke-virtual {v1}, LX/r;->h()Z

    .line 1353
    .line 1354
    .line 1355
    move-result v4

    .line 1356
    invoke-static {v4}, La/a;->i(Z)V

    .line 1357
    .line 1358
    .line 1359
    invoke-virtual {v1, v0}, LX/r;->i(I)I

    .line 1360
    .line 1361
    .line 1362
    move-result v0

    .line 1363
    invoke-virtual {v1}, LX/r;->h()Z

    .line 1364
    .line 1365
    .line 1366
    move-result v4

    .line 1367
    invoke-static {v4}, La/a;->i(Z)V

    .line 1368
    .line 1369
    .line 1370
    const/4 v9, 0x1

    .line 1371
    invoke-virtual {v1, v9}, LX/r;->t(I)V

    .line 1372
    .line 1373
    .line 1374
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v1

    .line 1378
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v0

    .line 1382
    invoke-static {v1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 1383
    .line 1384
    .line 1385
    move-result-object v0

    .line 1386
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 1387
    .line 1388
    check-cast v1, Ljava/lang/Integer;

    .line 1389
    .line 1390
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 1391
    .line 1392
    .line 1393
    move-result v1

    .line 1394
    iput v1, v5, LU/o;->t:I

    .line 1395
    .line 1396
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1397
    .line 1398
    check-cast v0, Ljava/lang/Integer;

    .line 1399
    .line 1400
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1401
    .line 1402
    .line 1403
    move-result v0

    .line 1404
    iput v0, v5, LU/o;->u:I

    .line 1405
    .line 1406
    goto :goto_18

    .line 1407
    :cond_2b
    iput v3, v5, LU/o;->t:I

    .line 1408
    .line 1409
    iput v1, v5, LU/o;->u:I

    .line 1410
    .line 1411
    :goto_18
    invoke-virtual {v2, v6}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v0

    .line 1415
    check-cast v0, Ljava/lang/String;

    .line 1416
    .line 1417
    if-nez v0, :cond_2c

    .line 1418
    .line 1419
    const-string v0, "1"

    .line 1420
    .line 1421
    :cond_2c
    const-string v1, "mp4v."

    .line 1422
    .line 1423
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v0

    .line 1427
    iput-object v0, v5, LU/o;->j:Ljava/lang/String;

    .line 1428
    .line 1429
    goto/16 :goto_b

    .line 1430
    .line 1431
    :pswitch_15
    move/from16 v1, p2

    .line 1432
    .line 1433
    move-object/from16 v13, v35

    .line 1434
    .line 1435
    const/4 v7, -0x1

    .line 1436
    if-eq v1, v7, :cond_2d

    .line 1437
    .line 1438
    const/4 v0, 0x1

    .line 1439
    goto :goto_19

    .line 1440
    :cond_2d
    const/4 v0, 0x0

    .line 1441
    :goto_19
    invoke-static {v0}, La/a;->i(Z)V

    .line 1442
    .line 1443
    .line 1444
    const v0, 0xbb80

    .line 1445
    .line 1446
    .line 1447
    move/from16 v11, v37

    .line 1448
    .line 1449
    if-ne v11, v0, :cond_2e

    .line 1450
    .line 1451
    const/4 v0, 0x1

    .line 1452
    goto :goto_1a

    .line 1453
    :cond_2e
    const/4 v0, 0x0

    .line 1454
    :goto_1a
    const-string v1, "Invalid OPUS clock rate."

    .line 1455
    .line 1456
    invoke-static {v1, v0}, La/a;->h(Ljava/lang/String;Z)V

    .line 1457
    .line 1458
    .line 1459
    goto/16 :goto_c

    .line 1460
    .line 1461
    :pswitch_16
    move/from16 v1, p2

    .line 1462
    .line 1463
    move-object/from16 v13, v35

    .line 1464
    .line 1465
    move/from16 v11, v37

    .line 1466
    .line 1467
    const/4 v9, 0x1

    .line 1468
    if-ne v1, v9, :cond_2f

    .line 1469
    .line 1470
    move v0, v9

    .line 1471
    goto :goto_1b

    .line 1472
    :cond_2f
    const/4 v0, 0x0

    .line 1473
    :goto_1b
    const-string v1, "Multi channel AMR is not currently supported."

    .line 1474
    .line 1475
    invoke-static {v1, v0}, La/a;->h(Ljava/lang/String;Z)V

    .line 1476
    .line 1477
    .line 1478
    invoke-virtual {v2}, Lv2/f0;->isEmpty()Z

    .line 1479
    .line 1480
    .line 1481
    move-result v0

    .line 1482
    xor-int/2addr v0, v9

    .line 1483
    const-string v1, "fmtp parameters must include octet-align."

    .line 1484
    .line 1485
    invoke-static {v1, v0}, La/a;->h(Ljava/lang/String;Z)V

    .line 1486
    .line 1487
    .line 1488
    const-string v0, "octet-align"

    .line 1489
    .line 1490
    invoke-virtual {v2, v0}, Lv2/f0;->containsKey(Ljava/lang/Object;)Z

    .line 1491
    .line 1492
    .line 1493
    move-result v0

    .line 1494
    const-string v1, "Only octet aligned mode is currently supported."

    .line 1495
    .line 1496
    invoke-static {v1, v0}, La/a;->h(Ljava/lang/String;Z)V

    .line 1497
    .line 1498
    .line 1499
    const-string v0, "interleaving"

    .line 1500
    .line 1501
    invoke-virtual {v2, v0}, Lv2/f0;->containsKey(Ljava/lang/Object;)Z

    .line 1502
    .line 1503
    .line 1504
    move-result v0

    .line 1505
    xor-int/2addr v0, v9

    .line 1506
    const-string v1, "Interleaving mode is not currently supported."

    .line 1507
    .line 1508
    invoke-static {v1, v0}, La/a;->h(Ljava/lang/String;Z)V

    .line 1509
    .line 1510
    .line 1511
    const/4 v7, 0x0

    .line 1512
    goto/16 :goto_25

    .line 1513
    .line 1514
    :pswitch_17
    move/from16 v1, p2

    .line 1515
    .line 1516
    move-object/from16 v13, v35

    .line 1517
    .line 1518
    move/from16 v11, v37

    .line 1519
    .line 1520
    const/4 v3, -0x1

    .line 1521
    const/4 v9, 0x1

    .line 1522
    if-eq v1, v3, :cond_30

    .line 1523
    .line 1524
    move/from16 v24, v9

    .line 1525
    .line 1526
    goto :goto_1c

    .line 1527
    :cond_30
    const/16 v24, 0x0

    .line 1528
    .line 1529
    :goto_1c
    invoke-static/range {v24 .. v24}, La/a;->i(Z)V

    .line 1530
    .line 1531
    .line 1532
    invoke-virtual {v2}, Lv2/f0;->isEmpty()Z

    .line 1533
    .line 1534
    .line 1535
    move-result v3

    .line 1536
    xor-int/2addr v3, v9

    .line 1537
    invoke-static {v7, v3}, La/a;->h(Ljava/lang/String;Z)V

    .line 1538
    .line 1539
    .line 1540
    move-object/from16 v3, v29

    .line 1541
    .line 1542
    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1543
    .line 1544
    .line 1545
    move-result v4

    .line 1546
    if-eqz v4, :cond_37

    .line 1547
    .line 1548
    const-string v4, "cpresent"

    .line 1549
    .line 1550
    invoke-virtual {v2, v4}, Lv2/f0;->containsKey(Ljava/lang/Object;)Z

    .line 1551
    .line 1552
    .line 1553
    move-result v7

    .line 1554
    if-eqz v7, :cond_31

    .line 1555
    .line 1556
    invoke-virtual {v2, v4}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v4

    .line 1560
    check-cast v4, Ljava/lang/String;

    .line 1561
    .line 1562
    const-string v7, "0"

    .line 1563
    .line 1564
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1565
    .line 1566
    .line 1567
    move-result v4

    .line 1568
    if-eqz v4, :cond_31

    .line 1569
    .line 1570
    const/4 v7, 0x1

    .line 1571
    goto :goto_1d

    .line 1572
    :cond_31
    const/4 v7, 0x0

    .line 1573
    :goto_1d
    const-string v4, "Only supports cpresent=0 in AAC audio."

    .line 1574
    .line 1575
    invoke-static {v4, v7}, La/a;->h(Ljava/lang/String;Z)V

    .line 1576
    .line 1577
    .line 1578
    invoke-virtual {v2, v0}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1579
    .line 1580
    .line 1581
    move-result-object v0

    .line 1582
    check-cast v0, Ljava/lang/String;

    .line 1583
    .line 1584
    const-string v4, "AAC audio stream must include config fmtp parameter"

    .line 1585
    .line 1586
    invoke-static {v0, v4}, La/a;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1587
    .line 1588
    .line 1589
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1590
    .line 1591
    .line 1592
    move-result v4

    .line 1593
    const/16 v22, 0x2

    .line 1594
    .line 1595
    rem-int/lit8 v4, v4, 0x2

    .line 1596
    .line 1597
    if-nez v4, :cond_32

    .line 1598
    .line 1599
    const/4 v7, 0x1

    .line 1600
    goto :goto_1e

    .line 1601
    :cond_32
    const/4 v7, 0x0

    .line 1602
    :goto_1e
    const-string v4, "Malformat MPEG4 config: %s"

    .line 1603
    .line 1604
    invoke-static {v7, v4, v0}, La/a;->m(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 1605
    .line 1606
    .line 1607
    new-instance v4, LX/r;

    .line 1608
    .line 1609
    invoke-static {v0}, LX/G;->t(Ljava/lang/String;)[B

    .line 1610
    .line 1611
    .line 1612
    move-result-object v0

    .line 1613
    array-length v7, v0

    .line 1614
    invoke-direct {v4, v0, v7}, LX/r;-><init>([BI)V

    .line 1615
    .line 1616
    .line 1617
    const/4 v9, 0x1

    .line 1618
    invoke-virtual {v4, v9}, LX/r;->i(I)I

    .line 1619
    .line 1620
    .line 1621
    move-result v0

    .line 1622
    if-nez v0, :cond_33

    .line 1623
    .line 1624
    move v7, v9

    .line 1625
    goto :goto_1f

    .line 1626
    :cond_33
    const/4 v7, 0x0

    .line 1627
    :goto_1f
    const-string v0, "Only supports audio mux version 0."

    .line 1628
    .line 1629
    invoke-static {v0, v7}, La/a;->h(Ljava/lang/String;Z)V

    .line 1630
    .line 1631
    .line 1632
    invoke-virtual {v4, v9}, LX/r;->i(I)I

    .line 1633
    .line 1634
    .line 1635
    move-result v0

    .line 1636
    if-ne v0, v9, :cond_34

    .line 1637
    .line 1638
    move v7, v9

    .line 1639
    goto :goto_20

    .line 1640
    :cond_34
    const/4 v7, 0x0

    .line 1641
    :goto_20
    const-string v0, "Only supports allStreamsSameTimeFraming."

    .line 1642
    .line 1643
    invoke-static {v0, v7}, La/a;->h(Ljava/lang/String;Z)V

    .line 1644
    .line 1645
    .line 1646
    const/4 v0, 0x6

    .line 1647
    invoke-virtual {v4, v0}, LX/r;->t(I)V

    .line 1648
    .line 1649
    .line 1650
    const/4 v0, 0x4

    .line 1651
    invoke-virtual {v4, v0}, LX/r;->i(I)I

    .line 1652
    .line 1653
    .line 1654
    move-result v0

    .line 1655
    if-nez v0, :cond_35

    .line 1656
    .line 1657
    move v7, v9

    .line 1658
    goto :goto_21

    .line 1659
    :cond_35
    const/4 v7, 0x0

    .line 1660
    :goto_21
    const-string v0, "Only supports one program."

    .line 1661
    .line 1662
    invoke-static {v0, v7}, La/a;->h(Ljava/lang/String;Z)V

    .line 1663
    .line 1664
    .line 1665
    const/4 v0, 0x3

    .line 1666
    invoke-virtual {v4, v0}, LX/r;->i(I)I

    .line 1667
    .line 1668
    .line 1669
    move-result v0

    .line 1670
    if-nez v0, :cond_36

    .line 1671
    .line 1672
    move v7, v9

    .line 1673
    goto :goto_22

    .line 1674
    :cond_36
    const/4 v7, 0x0

    .line 1675
    :goto_22
    const-string v0, "Only supports one numLayer."

    .line 1676
    .line 1677
    invoke-static {v0, v7}, La/a;->h(Ljava/lang/String;Z)V

    .line 1678
    .line 1679
    .line 1680
    const/4 v7, 0x0

    .line 1681
    :try_start_0
    invoke-static {v4, v7}, Lz0/b;->s(LX/r;Z)Lz0/a;

    .line 1682
    .line 1683
    .line 1684
    move-result-object v0
    :try_end_0
    .catch LU/H; {:try_start_0 .. :try_end_0} :catch_0

    .line 1685
    iget v4, v0, Lz0/a;->b:I

    .line 1686
    .line 1687
    iput v4, v5, LU/o;->F:I

    .line 1688
    .line 1689
    iget v4, v0, Lz0/a;->c:I

    .line 1690
    .line 1691
    iput v4, v5, LU/o;->E:I

    .line 1692
    .line 1693
    iget-object v0, v0, Lz0/a;->a:Ljava/lang/String;

    .line 1694
    .line 1695
    iput-object v0, v5, LU/o;->j:Ljava/lang/String;

    .line 1696
    .line 1697
    goto :goto_23

    .line 1698
    :catch_0
    move-exception v0

    .line 1699
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1700
    .line 1701
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 1702
    .line 1703
    .line 1704
    throw v1

    .line 1705
    :cond_37
    const/4 v7, 0x0

    .line 1706
    const/4 v9, 0x1

    .line 1707
    :goto_23
    invoke-virtual {v2, v6}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1708
    .line 1709
    .line 1710
    move-result-object v0

    .line 1711
    check-cast v0, Ljava/lang/String;

    .line 1712
    .line 1713
    if-nez v0, :cond_38

    .line 1714
    .line 1715
    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1716
    .line 1717
    .line 1718
    move-result v3

    .line 1719
    if-eqz v3, :cond_38

    .line 1720
    .line 1721
    const-string v0, "30"

    .line 1722
    .line 1723
    :cond_38
    if-eqz v0, :cond_39

    .line 1724
    .line 1725
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 1726
    .line 1727
    .line 1728
    move-result v3

    .line 1729
    if-nez v3, :cond_39

    .line 1730
    .line 1731
    move v3, v9

    .line 1732
    goto :goto_24

    .line 1733
    :cond_39
    move v3, v7

    .line 1734
    :goto_24
    const-string v4, "missing profile-level-id param"

    .line 1735
    .line 1736
    invoke-static {v4, v3}, La/a;->h(Ljava/lang/String;Z)V

    .line 1737
    .line 1738
    .line 1739
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1740
    .line 1741
    const-string v4, "mp4a.40."

    .line 1742
    .line 1743
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1744
    .line 1745
    .line 1746
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1747
    .line 1748
    .line 1749
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1750
    .line 1751
    .line 1752
    move-result-object v0

    .line 1753
    iput-object v0, v5, LU/o;->j:Ljava/lang/String;

    .line 1754
    .line 1755
    invoke-static {v11, v1}, Lz0/b;->a(II)[B

    .line 1756
    .line 1757
    .line 1758
    move-result-object v0

    .line 1759
    invoke-static {v0}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    .line 1760
    .line 1761
    .line 1762
    move-result-object v0

    .line 1763
    iput-object v0, v5, LU/o;->p:Ljava/util/List;

    .line 1764
    .line 1765
    :goto_25
    if-lez v11, :cond_3a

    .line 1766
    .line 1767
    move v7, v9

    .line 1768
    :cond_3a
    invoke-static {v7}, La/a;->i(Z)V

    .line 1769
    .line 1770
    .line 1771
    new-instance v8, Ln0/k;

    .line 1772
    .line 1773
    new-instance v9, LU/p;

    .line 1774
    .line 1775
    invoke-direct {v9, v5}, LU/p;-><init>(LU/o;)V

    .line 1776
    .line 1777
    .line 1778
    move-object v12, v2

    .line 1779
    move/from16 v10, v27

    .line 1780
    .line 1781
    invoke-direct/range {v8 .. v13}, Ln0/k;-><init>(LU/p;IILv2/f0;Ljava/lang/String;)V

    .line 1782
    .line 1783
    .line 1784
    move-object/from16 v1, p0

    .line 1785
    .line 1786
    iput-object v8, v1, Ln0/w;->a:Ln0/k;

    .line 1787
    .line 1788
    move-object/from16 v0, v26

    .line 1789
    .line 1790
    move-object/from16 v2, v28

    .line 1791
    .line 1792
    invoke-virtual {v0, v2}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1793
    .line 1794
    .line 1795
    move-result-object v0

    .line 1796
    check-cast v0, Ljava/lang/String;

    .line 1797
    .line 1798
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1799
    .line 1800
    .line 1801
    move-result-object v2

    .line 1802
    invoke-virtual {v2}, Landroid/net/Uri;->isAbsolute()Z

    .line 1803
    .line 1804
    .line 1805
    move-result v3

    .line 1806
    if-eqz v3, :cond_3b

    .line 1807
    .line 1808
    goto :goto_27

    .line 1809
    :cond_3b
    const-string v2, "Content-Base"

    .line 1810
    .line 1811
    move-object/from16 v3, p1

    .line 1812
    .line 1813
    invoke-virtual {v3, v2}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1814
    .line 1815
    .line 1816
    move-result-object v4

    .line 1817
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1818
    .line 1819
    .line 1820
    move-result v4

    .line 1821
    if-nez v4, :cond_3c

    .line 1822
    .line 1823
    invoke-virtual {v3, v2}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1824
    .line 1825
    .line 1826
    move-result-object v2

    .line 1827
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1828
    .line 1829
    .line 1830
    move-result-object v2

    .line 1831
    goto :goto_26

    .line 1832
    :cond_3c
    const-string v2, "Content-Location"

    .line 1833
    .line 1834
    invoke-virtual {v3, v2}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1835
    .line 1836
    .line 1837
    move-result-object v4

    .line 1838
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1839
    .line 1840
    .line 1841
    move-result v4

    .line 1842
    if-nez v4, :cond_3d

    .line 1843
    .line 1844
    invoke-virtual {v3, v2}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1845
    .line 1846
    .line 1847
    move-result-object v2

    .line 1848
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1849
    .line 1850
    .line 1851
    move-result-object v2

    .line 1852
    goto :goto_26

    .line 1853
    :cond_3d
    move-object/from16 v2, p3

    .line 1854
    .line 1855
    :goto_26
    const-string v3, "*"

    .line 1856
    .line 1857
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1858
    .line 1859
    .line 1860
    move-result v3

    .line 1861
    if-eqz v3, :cond_3e

    .line 1862
    .line 1863
    goto :goto_27

    .line 1864
    :cond_3e
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 1865
    .line 1866
    .line 1867
    move-result-object v2

    .line 1868
    invoke-virtual {v2, v0}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 1869
    .line 1870
    .line 1871
    move-result-object v0

    .line 1872
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 1873
    .line 1874
    .line 1875
    move-result-object v2

    .line 1876
    :goto_27
    iput-object v2, v1, Ln0/w;->b:Landroid/net/Uri;

    .line 1877
    .line 1878
    return-void

    .line 1879
    :sswitch_data_0
    .sparse-switch
        -0x7290cac7 -> :sswitch_10
        0x96c -> :sswitch_f
        0xfc51 -> :sswitch_e
        0xfda6 -> :sswitch_d
        0x12371 -> :sswitch_c
        0x14cbe -> :sswitch_b
        0x14cbf -> :sswitch_a
        0x217d28 -> :sswitch_9
        0x217d29 -> :sswitch_8
        0x25203f -> :sswitch_7
        0x2562c7 -> :sswitch_6
        0x2562db -> :sswitch_5
        0x3f401eeb -> :sswitch_4
        0x734e0c52 -> :sswitch_3
        0x74c813f6 -> :sswitch_2
        0x7f62e82d -> :sswitch_1
        0x7f6339a4 -> :sswitch_0
    .end sparse-switch

    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_c
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_d
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    :sswitch_data_1
    .sparse-switch
        -0x63306f58 -> :sswitch_1e
        -0x63185e82 -> :sswitch_1d
        -0x5fc6f775 -> :sswitch_1c
        -0x3313c2e -> :sswitch_1b
        0xb269698 -> :sswitch_1a
        0xb26d66f -> :sswitch_19
        0x46cdc642 -> :sswitch_18
        0x4f62373a -> :sswitch_17
        0x59976a2d -> :sswitch_16
        0x59b2d2d8 -> :sswitch_15
        0x5f50bed8 -> :sswitch_14
        0x5f50bed9 -> :sswitch_13
        0x71710385 -> :sswitch_12
        0x717677f9 -> :sswitch_11
    .end sparse-switch

    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
    .end packed-switch
.end method

.method public static a(Ljava/lang/String;)[B
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x4

    .line 8
    add-int/2addr v1, v2

    .line 9
    new-array v1, v1, [B

    .line 10
    .line 11
    sget-object v3, LY/q;->a:[B

    .line 12
    .line 13
    invoke-static {v3, v0, v1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 14
    .line 15
    .line 16
    array-length v3, p0

    .line 17
    invoke-static {p0, v0, v1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    .line 19
    .line 20
    return-object v1
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    const-class v2, Ln0/w;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    if-eq v2, v3, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Ln0/w;

    .line 18
    .line 19
    iget-object v2, p0, Ln0/w;->a:Ln0/k;

    .line 20
    .line 21
    iget-object v3, p1, Ln0/w;->a:Ln0/k;

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Ln0/k;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    iget-object v2, p0, Ln0/w;->b:Landroid/net/Uri;

    .line 30
    .line 31
    iget-object p1, p1, Ln0/w;->b:Landroid/net/Uri;

    .line 32
    .line 33
    invoke-virtual {v2, p1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    return v0

    .line 40
    :cond_2
    :goto_0
    return v1
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Ln0/w;->a:Ln0/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Ln0/k;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit16 v0, v0, 0xd9

    .line 8
    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    .line 11
    iget-object v1, p0, Ln0/w;->b:Landroid/net/Uri;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/net/Uri;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    return v1
.end method
