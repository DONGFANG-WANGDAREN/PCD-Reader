.class public final Lo2/k;
.super Lf2/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lo2/k;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final k:Lcom/google/android/gms/location/LocationRequest;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/f;

    .line 2
    .line 3
    const/16 v1, 0x13

    .line 4
    .line 5
    invoke-direct {v0, v1}, LH/f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lo2/k;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/location/LocationRequest;Ljava/util/ArrayList;ZZZZJ)V
    .locals 31

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, v0, Lcom/google/android/gms/location/LocationRequest;->k:I

    .line 7
    .line 8
    iget-wide v2, v0, Lcom/google/android/gms/location/LocationRequest;->l:J

    .line 9
    .line 10
    const-wide/16 v4, 0x0

    .line 11
    .line 12
    cmp-long v6, v2, v4

    .line 13
    .line 14
    if-ltz v6, :cond_0

    .line 15
    .line 16
    const/4 v6, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v6, 0x0

    .line 19
    :goto_0
    const-string v9, "intervalMillis must be greater than or equal to 0"

    .line 20
    .line 21
    invoke-static {v9, v6}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 22
    .line 23
    .line 24
    invoke-static {v1}, Lq2/j;->a(I)V

    .line 25
    .line 26
    .line 27
    iget-wide v9, v0, Lcom/google/android/gms/location/LocationRequest;->m:J

    .line 28
    .line 29
    const-wide/16 v11, -0x1

    .line 30
    .line 31
    cmp-long v6, v9, v11

    .line 32
    .line 33
    if-eqz v6, :cond_1

    .line 34
    .line 35
    cmp-long v6, v9, v4

    .line 36
    .line 37
    if-ltz v6, :cond_2

    .line 38
    .line 39
    :cond_1
    const/4 v6, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 v6, 0x0

    .line 42
    :goto_1
    const-string v13, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL"

    .line 43
    .line 44
    invoke-static {v13, v6}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 45
    .line 46
    .line 47
    iget-wide v13, v0, Lcom/google/android/gms/location/LocationRequest;->n:J

    .line 48
    .line 49
    cmp-long v6, v13, v4

    .line 50
    .line 51
    if-ltz v6, :cond_3

    .line 52
    .line 53
    const/4 v6, 0x1

    .line 54
    goto :goto_2

    .line 55
    :cond_3
    const/4 v6, 0x0

    .line 56
    :goto_2
    const-string v15, "maxUpdateDelayMillis must be greater than or equal to 0"

    .line 57
    .line 58
    invoke-static {v15, v6}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 59
    .line 60
    .line 61
    move-wide v15, v4

    .line 62
    iget-wide v4, v0, Lcom/google/android/gms/location/LocationRequest;->o:J

    .line 63
    .line 64
    cmp-long v6, v4, v15

    .line 65
    .line 66
    if-lez v6, :cond_4

    .line 67
    .line 68
    const/4 v6, 0x1

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/4 v6, 0x0

    .line 71
    :goto_3
    const-string v7, "durationMillis must be greater than 0"

    .line 72
    .line 73
    invoke-static {v7, v6}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 74
    .line 75
    .line 76
    move-wide v6, v11

    .line 77
    iget v12, v0, Lcom/google/android/gms/location/LocationRequest;->p:I

    .line 78
    .line 79
    if-lez v12, :cond_5

    .line 80
    .line 81
    const/4 v11, 0x1

    .line 82
    :goto_4
    move-wide/from16 v18, v6

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_5
    const/4 v11, 0x0

    .line 86
    goto :goto_4

    .line 87
    :goto_5
    const-string v6, "maxUpdates must be greater than 0"

    .line 88
    .line 89
    invoke-static {v6, v11}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 90
    .line 91
    .line 92
    iget v6, v0, Lcom/google/android/gms/location/LocationRequest;->q:F

    .line 93
    .line 94
    const/4 v7, 0x0

    .line 95
    cmpl-float v7, v6, v7

    .line 96
    .line 97
    if-ltz v7, :cond_6

    .line 98
    .line 99
    const/4 v7, 0x1

    .line 100
    goto :goto_6

    .line 101
    :cond_6
    const/4 v7, 0x0

    .line 102
    :goto_6
    const-string v11, "minUpdateDistanceMeters must be greater than or equal to 0"

    .line 103
    .line 104
    invoke-static {v11, v7}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 105
    .line 106
    .line 107
    iget-boolean v7, v0, Lcom/google/android/gms/location/LocationRequest;->r:Z

    .line 108
    .line 109
    move-wide/from16 v20, v9

    .line 110
    .line 111
    iget-wide v8, v0, Lcom/google/android/gms/location/LocationRequest;->s:J

    .line 112
    .line 113
    cmp-long v10, v8, v18

    .line 114
    .line 115
    if-eqz v10, :cond_7

    .line 116
    .line 117
    cmp-long v10, v8, v15

    .line 118
    .line 119
    if-ltz v10, :cond_8

    .line 120
    .line 121
    :cond_7
    const/4 v10, 0x1

    .line 122
    goto :goto_7

    .line 123
    :cond_8
    const/4 v10, 0x0

    .line 124
    :goto_7
    const-string v11, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE"

    .line 125
    .line 126
    invoke-static {v11, v10}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 127
    .line 128
    .line 129
    iget v10, v0, Lcom/google/android/gms/location/LocationRequest;->t:I

    .line 130
    .line 131
    move-wide/from16 v23, v15

    .line 132
    .line 133
    const/4 v15, 0x2

    .line 134
    if-eqz v10, :cond_b

    .line 135
    .line 136
    move-wide/from16 v25, v4

    .line 137
    .line 138
    const/4 v4, 0x1

    .line 139
    if-eq v10, v4, :cond_a

    .line 140
    .line 141
    if-ne v10, v15, :cond_9

    .line 142
    .line 143
    move/from16 v22, v4

    .line 144
    .line 145
    move v5, v15

    .line 146
    goto :goto_9

    .line 147
    :cond_9
    move v5, v10

    .line 148
    const/16 v22, 0x0

    .line 149
    .line 150
    goto :goto_9

    .line 151
    :cond_a
    :goto_8
    move/from16 v22, v4

    .line 152
    .line 153
    move v5, v10

    .line 154
    goto :goto_9

    .line 155
    :cond_b
    move-wide/from16 v25, v4

    .line 156
    .line 157
    const/4 v4, 0x1

    .line 158
    goto :goto_8

    .line 159
    :goto_9
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    if-eqz v22, :cond_20

    .line 168
    .line 169
    iget v5, v0, Lcom/google/android/gms/location/LocationRequest;->u:I

    .line 170
    .line 171
    if-eqz v5, :cond_d

    .line 172
    .line 173
    if-eq v5, v4, :cond_d

    .line 174
    .line 175
    if-ne v5, v15, :cond_c

    .line 176
    .line 177
    move/from16 v22, v4

    .line 178
    .line 179
    move/from16 v16, v15

    .line 180
    .line 181
    goto :goto_a

    .line 182
    :cond_c
    move/from16 v16, v5

    .line 183
    .line 184
    const/16 v22, 0x0

    .line 185
    .line 186
    goto :goto_a

    .line 187
    :cond_d
    move/from16 v22, v4

    .line 188
    .line 189
    move/from16 v16, v5

    .line 190
    .line 191
    :goto_a
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 192
    .line 193
    .line 194
    move-result-object v16

    .line 195
    filled-new-array/range {v16 .. v16}, [Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    if-eqz v22, :cond_1f

    .line 200
    .line 201
    iget-boolean v4, v0, Lcom/google/android/gms/location/LocationRequest;->v:Z

    .line 202
    .line 203
    iget-object v15, v0, Lcom/google/android/gms/location/LocationRequest;->w:Landroid/os/WorkSource;

    .line 204
    .line 205
    iget-object v0, v0, Lcom/google/android/gms/location/LocationRequest;->x:Lo2/i;

    .line 206
    .line 207
    if-eqz v0, :cond_f

    .line 208
    .line 209
    iget-object v0, v0, Lo2/i;->p:Lo2/i;

    .line 210
    .line 211
    if-nez v0, :cond_e

    .line 212
    .line 213
    goto :goto_b

    .line 214
    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 215
    .line 216
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 217
    .line 218
    .line 219
    throw v0

    .line 220
    :cond_f
    :goto_b
    if-eqz p2, :cond_14

    .line 221
    .line 222
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->isEmpty()Z

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    if-eqz v0, :cond_10

    .line 227
    .line 228
    const/4 v0, 0x0

    .line 229
    move-object v15, v0

    .line 230
    goto/16 :goto_10

    .line 231
    .line 232
    :cond_10
    new-instance v15, Landroid/os/WorkSource;

    .line 233
    .line 234
    invoke-direct {v15}, Landroid/os/WorkSource;-><init>()V

    .line 235
    .line 236
    .line 237
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 238
    .line 239
    .line 240
    move-result-object v22

    .line 241
    :goto_c
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->hasNext()Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-eqz v0, :cond_14

    .line 246
    .line 247
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    check-cast v0, Le2/c;

    .line 252
    .line 253
    move/from16 v27, v4

    .line 254
    .line 255
    iget v4, v0, Le2/c;->k:I

    .line 256
    .line 257
    iget-object v0, v0, Le2/c;->l:Ljava/lang/String;

    .line 258
    .line 259
    move-object/from16 p1, v0

    .line 260
    .line 261
    sget-object v0, Li2/a;->b:Ljava/lang/reflect/Method;

    .line 262
    .line 263
    move/from16 p2, v4

    .line 264
    .line 265
    const-string v4, "Unable to assign blame through WorkSource"

    .line 266
    .line 267
    move/from16 v28, v5

    .line 268
    .line 269
    const-string v5, "WorkSourceUtil"

    .line 270
    .line 271
    if-eqz v0, :cond_12

    .line 272
    .line 273
    if-nez p1, :cond_11

    .line 274
    .line 275
    const-string v29, ""

    .line 276
    .line 277
    move-object/from16 v30, v29

    .line 278
    .line 279
    move/from16 v29, v6

    .line 280
    .line 281
    move-object/from16 v6, v30

    .line 282
    .line 283
    :goto_d
    move/from16 v30, v7

    .line 284
    .line 285
    goto :goto_e

    .line 286
    :cond_11
    move/from16 v29, v6

    .line 287
    .line 288
    move-object/from16 v6, p1

    .line 289
    .line 290
    goto :goto_d

    .line 291
    :goto_e
    :try_start_0
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 292
    .line 293
    .line 294
    move-result-object v7

    .line 295
    filled-new-array {v7, v6}, [Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v6

    .line 299
    invoke-virtual {v0, v15, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 300
    .line 301
    .line 302
    goto :goto_f

    .line 303
    :catch_0
    move-exception v0

    .line 304
    invoke-static {v5, v4, v0}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 305
    .line 306
    .line 307
    goto :goto_f

    .line 308
    :cond_12
    move/from16 v29, v6

    .line 309
    .line 310
    move/from16 v30, v7

    .line 311
    .line 312
    sget-object v0, Li2/a;->a:Ljava/lang/reflect/Method;

    .line 313
    .line 314
    if-eqz v0, :cond_13

    .line 315
    .line 316
    :try_start_1
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 317
    .line 318
    .line 319
    move-result-object v6

    .line 320
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v6

    .line 324
    invoke-virtual {v0, v15, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 325
    .line 326
    .line 327
    goto :goto_f

    .line 328
    :catch_1
    move-exception v0

    .line 329
    invoke-static {v5, v4, v0}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 330
    .line 331
    .line 332
    :cond_13
    :goto_f
    move/from16 v4, v27

    .line 333
    .line 334
    move/from16 v5, v28

    .line 335
    .line 336
    move/from16 v6, v29

    .line 337
    .line 338
    move/from16 v7, v30

    .line 339
    .line 340
    goto :goto_c

    .line 341
    :cond_14
    :goto_10
    move/from16 v27, v4

    .line 342
    .line 343
    move/from16 v28, v5

    .line 344
    .line 345
    move/from16 v29, v6

    .line 346
    .line 347
    move/from16 v30, v7

    .line 348
    .line 349
    if-eqz p3, :cond_15

    .line 350
    .line 351
    const/16 v22, 0x1

    .line 352
    .line 353
    goto :goto_11

    .line 354
    :cond_15
    move/from16 v22, v10

    .line 355
    .line 356
    :goto_11
    if-eqz p4, :cond_16

    .line 357
    .line 358
    const/16 v28, 0x2

    .line 359
    .line 360
    :cond_16
    if-eqz p5, :cond_17

    .line 361
    .line 362
    const/16 v27, 0x1

    .line 363
    .line 364
    :cond_17
    if-eqz p6, :cond_18

    .line 365
    .line 366
    const/4 v7, 0x1

    .line 367
    goto :goto_12

    .line 368
    :cond_18
    move/from16 v7, v30

    .line 369
    .line 370
    :goto_12
    const-wide v4, 0x7fffffffffffffffL

    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    cmp-long v0, p7, v4

    .line 376
    .line 377
    if-eqz v0, :cond_1b

    .line 378
    .line 379
    cmp-long v0, p7, v18

    .line 380
    .line 381
    if-eqz v0, :cond_19

    .line 382
    .line 383
    cmp-long v0, p7, v23

    .line 384
    .line 385
    if-ltz v0, :cond_1a

    .line 386
    .line 387
    :cond_19
    const/4 v0, 0x1

    .line 388
    goto :goto_13

    .line 389
    :cond_1a
    const/4 v0, 0x0

    .line 390
    :goto_13
    invoke-static {v11, v0}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 391
    .line 392
    .line 393
    move-wide/from16 v8, p7

    .line 394
    .line 395
    :cond_1b
    new-instance v0, Lcom/google/android/gms/location/LocationRequest;

    .line 396
    .line 397
    cmp-long v4, v20, v18

    .line 398
    .line 399
    if-nez v4, :cond_1c

    .line 400
    .line 401
    move-wide v4, v2

    .line 402
    goto :goto_14

    .line 403
    :cond_1c
    const/16 v4, 0x69

    .line 404
    .line 405
    if-ne v1, v4, :cond_1d

    .line 406
    .line 407
    move-wide/from16 v4, v20

    .line 408
    .line 409
    goto :goto_14

    .line 410
    :cond_1d
    move-wide/from16 v4, v20

    .line 411
    .line 412
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 413
    .line 414
    .line 415
    move-result-wide v4

    .line 416
    :goto_14
    invoke-static {v13, v14, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 417
    .line 418
    .line 419
    move-result-wide v10

    .line 420
    cmp-long v6, v8, v18

    .line 421
    .line 422
    if-nez v6, :cond_1e

    .line 423
    .line 424
    move-wide v8, v2

    .line 425
    :cond_1e
    new-instance v6, Landroid/os/WorkSource;

    .line 426
    .line 427
    invoke-direct {v6, v15}, Landroid/os/WorkSource;-><init>(Landroid/os/WorkSource;)V

    .line 428
    .line 429
    .line 430
    const/16 v21, 0x0

    .line 431
    .line 432
    move-wide v15, v8

    .line 433
    const-wide v8, 0x7fffffffffffffffL

    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    move-object/from16 v20, v6

    .line 439
    .line 440
    move v14, v7

    .line 441
    move-wide v6, v10

    .line 442
    move/from16 v17, v22

    .line 443
    .line 444
    move-wide/from16 v10, v25

    .line 445
    .line 446
    move/from16 v19, v27

    .line 447
    .line 448
    move/from16 v18, v28

    .line 449
    .line 450
    move/from16 v13, v29

    .line 451
    .line 452
    invoke-direct/range {v0 .. v21}, Lcom/google/android/gms/location/LocationRequest;-><init>(IJJJJJIFZJIIZLandroid/os/WorkSource;Lo2/i;)V

    .line 453
    .line 454
    .line 455
    move-object/from16 v1, p0

    .line 456
    .line 457
    iput-object v0, v1, Lo2/k;->k:Lcom/google/android/gms/location/LocationRequest;

    .line 458
    .line 459
    return-void

    .line 460
    :cond_1f
    move-object/from16 v1, p0

    .line 461
    .line 462
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 463
    .line 464
    const-string v2, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant"

    .line 465
    .line 466
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v2

    .line 470
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 471
    .line 472
    .line 473
    throw v0

    .line 474
    :cond_20
    move-object/from16 v1, p0

    .line 475
    .line 476
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 477
    .line 478
    const-string v2, "granularity %d must be a Granularity.GRANULARITY_* constant"

    .line 479
    .line 480
    invoke-static {v2, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v2

    .line 484
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    throw v0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lo2/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lo2/k;

    .line 6
    .line 7
    iget-object v0, p0, Lo2/k;->k:Lcom/google/android/gms/location/LocationRequest;

    .line 8
    .line 9
    iget-object p1, p1, Lo2/k;->k:Lcom/google/android/gms/location/LocationRequest;

    .line 10
    .line 11
    invoke-static {v0, p1}, Le2/s;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lo2/k;->k:Lcom/google/android/gms/location/LocationRequest;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/location/LocationRequest;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lo2/k;->k:Lcom/google/android/gms/location/LocationRequest;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/location/LocationRequest;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    .line 1
    const/16 v0, 0x4f45

    .line 2
    .line 3
    invoke-static {p1, v0}, Lk2/a;->d0(Landroid/os/Parcel;I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    iget-object v2, p0, Lo2/k;->k:Lcom/google/android/gms/location/LocationRequest;

    .line 9
    .line 10
    invoke-static {p1, v1, v2, p2}, Lk2/a;->Z(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v0}, Lk2/a;->f0(Landroid/os/Parcel;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
