.class public final LB/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LB/b;->k:I

    iput-object p2, p0, LB/b;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ld2/k;LD/b;)V
    .locals 0

    const/4 p1, 0x7

    iput p1, p0, LB/b;->k:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LB/b;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lu1/n;I)V
    .locals 0

    const/4 p2, 0x0

    iput p2, p0, LB/b;->k:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/b;->l:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LB/b;->k:I

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    iget-object v6, v0, LB/b;->l:Ljava/lang/Object;

    .line 10
    .line 11
    packed-switch v1, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast v6, Lv0/l;

    .line 15
    .line 16
    invoke-interface {v6}, Lv0/l;->h()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    check-cast v6, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    .line 21
    .line 22
    invoke-virtual {v6}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->J()Z

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    check-cast v6, Landroidx/recyclerview/widget/RecyclerView;

    .line 27
    .line 28
    iget-object v1, v6, Landroidx/recyclerview/widget/RecyclerView;->N:Ln1/r;

    .line 29
    .line 30
    if-eqz v1, :cond_d

    .line 31
    .line 32
    check-cast v1, Ln1/b;

    .line 33
    .line 34
    iget-object v6, v1, Ln1/b;->e:Ljava/util/ArrayList;

    .line 35
    .line 36
    iget-object v7, v1, Ln1/b;->i:Ljava/util/ArrayList;

    .line 37
    .line 38
    iget-object v8, v1, Ln1/b;->k:Ljava/util/ArrayList;

    .line 39
    .line 40
    iget-object v9, v1, Ln1/b;->j:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v10

    .line 46
    iget-object v11, v1, Ln1/b;->g:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v12

    .line 52
    iget-object v13, v1, Ln1/b;->h:Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result v14

    .line 58
    iget-object v15, v1, Ln1/b;->f:Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    .line 61
    .line 62
    .line 63
    move-result v16

    .line 64
    if-eqz v10, :cond_0

    .line 65
    .line 66
    if-eqz v12, :cond_0

    .line 67
    .line 68
    if-eqz v16, :cond_0

    .line 69
    .line 70
    if-eqz v14, :cond_0

    .line 71
    .line 72
    goto/16 :goto_4

    .line 73
    .line 74
    :cond_0
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object v17

    .line 78
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v18

    .line 82
    if-nez v18, :cond_c

    .line 83
    .line 84
    invoke-virtual {v6}, Ljava/util/ArrayList;->clear()V

    .line 85
    .line 86
    .line 87
    if-nez v12, :cond_3

    .line 88
    .line 89
    new-instance v6, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 95
    .line 96
    .line 97
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    invoke-virtual {v11}, Ljava/util/ArrayList;->clear()V

    .line 101
    .line 102
    .line 103
    if-eqz v10, :cond_2

    .line 104
    .line 105
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object v11

    .line 109
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v17

    .line 113
    if-nez v17, :cond_1

    .line 114
    .line 115
    invoke-virtual {v6}, Ljava/util/ArrayList;->clear()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_1
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-static {v1}, LA2/j;->r(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    throw v5

    .line 130
    :cond_2
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-static {v1}, LA2/j;->r(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    throw v5

    .line 138
    :cond_3
    :goto_0
    if-nez v14, :cond_6

    .line 139
    .line 140
    new-instance v6, Ljava/util/ArrayList;

    .line 141
    .line 142
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v6, v13}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 146
    .line 147
    .line 148
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    invoke-virtual {v13}, Ljava/util/ArrayList;->clear()V

    .line 152
    .line 153
    .line 154
    if-eqz v10, :cond_5

    .line 155
    .line 156
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 161
    .line 162
    .line 163
    move-result v11

    .line 164
    if-nez v11, :cond_4

    .line 165
    .line 166
    invoke-virtual {v6}, Ljava/util/ArrayList;->clear()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_4
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-static {v1}, LA2/j;->r(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    throw v5

    .line 181
    :cond_5
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-static {v1}, LA2/j;->r(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    throw v5

    .line 189
    :cond_6
    :goto_1
    if-nez v16, :cond_d

    .line 190
    .line 191
    new-instance v5, Ljava/util/ArrayList;

    .line 192
    .line 193
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v5, v15}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 197
    .line 198
    .line 199
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    invoke-virtual {v15}, Ljava/util/ArrayList;->clear()V

    .line 203
    .line 204
    .line 205
    if-eqz v10, :cond_9

    .line 206
    .line 207
    if-eqz v12, :cond_9

    .line 208
    .line 209
    if-nez v14, :cond_7

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_7
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-nez v2, :cond_8

    .line 221
    .line 222
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    goto :goto_4

    .line 229
    :cond_8
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    new-instance v1, Ljava/lang/ClassCastException;

    .line 237
    .line 238
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 239
    .line 240
    .line 241
    throw v1

    .line 242
    :cond_9
    :goto_2
    if-nez v12, :cond_a

    .line 243
    .line 244
    iget-wide v6, v1, Ln1/r;->c:J

    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_a
    move-wide v6, v2

    .line 248
    :goto_3
    if-nez v14, :cond_b

    .line 249
    .line 250
    iget-wide v2, v1, Ln1/r;->d:J

    .line 251
    .line 252
    :cond_b
    invoke-static {v6, v7, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 253
    .line 254
    .line 255
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    new-instance v1, Ljava/lang/ClassCastException;

    .line 263
    .line 264
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 265
    .line 266
    .line 267
    throw v1

    .line 268
    :cond_c
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    .line 274
    .line 275
    new-instance v1, Ljava/lang/ClassCastException;

    .line 276
    .line 277
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 278
    .line 279
    .line 280
    throw v1

    .line 281
    :cond_d
    :goto_4
    return-void

    .line 282
    :pswitch_2
    check-cast v6, Ln1/f;

    .line 283
    .line 284
    iget-object v1, v6, Ln1/f;->u:Landroid/animation/ValueAnimator;

    .line 285
    .line 286
    iget v2, v6, Ln1/f;->v:I

    .line 287
    .line 288
    const/4 v3, 0x2

    .line 289
    const/4 v5, 0x1

    .line 290
    if-eq v2, v5, :cond_e

    .line 291
    .line 292
    if-eq v2, v3, :cond_f

    .line 293
    .line 294
    goto :goto_5

    .line 295
    :cond_e
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 296
    .line 297
    .line 298
    :cond_f
    const/4 v2, 0x3

    .line 299
    iput v2, v6, Ln1/f;->v:I

    .line 300
    .line 301
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    check-cast v2, Ljava/lang/Float;

    .line 306
    .line 307
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    new-array v3, v3, [F

    .line 312
    .line 313
    aput v2, v3, v4

    .line 314
    .line 315
    const/4 v2, 0x0

    .line 316
    aput v2, v3, v5

    .line 317
    .line 318
    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 319
    .line 320
    .line 321
    const/16 v2, 0x1f4

    .line 322
    .line 323
    int-to-long v2, v2

    .line 324
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 328
    .line 329
    .line 330
    :goto_5
    return-void

    .line 331
    :pswitch_3
    check-cast v6, Landroidx/appcompat/widget/Toolbar;

    .line 332
    .line 333
    iget-object v1, v6, Landroidx/appcompat/widget/Toolbar;->k:Landroidx/appcompat/widget/ActionMenuView;

    .line 334
    .line 335
    if-eqz v1, :cond_10

    .line 336
    .line 337
    iget-object v1, v1, Landroidx/appcompat/widget/ActionMenuView;->C:Lk/i;

    .line 338
    .line 339
    if-eqz v1, :cond_10

    .line 340
    .line 341
    invoke-virtual {v1}, Lk/i;->h()Z

    .line 342
    .line 343
    .line 344
    :cond_10
    return-void

    .line 345
    :pswitch_4
    check-cast v6, Lk/U;

    .line 346
    .line 347
    iput-object v5, v6, Lk/U;->v:LB/b;

    .line 348
    .line 349
    invoke-virtual {v6}, Lk/U;->drawableStateChanged()V

    .line 350
    .line 351
    .line 352
    return-void

    .line 353
    :pswitch_5
    throw v5

    .line 354
    :pswitch_6
    check-cast v6, Ld2/w;

    .line 355
    .line 356
    iget-object v1, v6, Ld2/w;->i:Ld2/o;

    .line 357
    .line 358
    new-instance v2, Lb2/a;

    .line 359
    .line 360
    const/4 v3, 0x4

    .line 361
    invoke-direct {v2, v3}, Lb2/a;-><init>(I)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v1, v2}, Ld2/o;->c(Lb2/a;)V

    .line 365
    .line 366
    .line 367
    return-void

    .line 368
    :pswitch_7
    check-cast v6, La3/b;

    .line 369
    .line 370
    iget-object v1, v6, La3/b;->l:Ljava/lang/Object;

    .line 371
    .line 372
    check-cast v1, Ld2/m;

    .line 373
    .line 374
    iget-object v1, v1, Ld2/m;->c:Lc2/c;

    .line 375
    .line 376
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    const-string v3, " disconnecting because it was signed out."

    .line 385
    .line 386
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    invoke-interface {v1, v2}, Lc2/c;->b(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    return-void

    .line 394
    :pswitch_8
    check-cast v6, Ld2/m;

    .line 395
    .line 396
    invoke-virtual {v6}, Ld2/m;->h()V

    .line 397
    .line 398
    .line 399
    return-void

    .line 400
    :pswitch_9
    check-cast v6, LS/i;

    .line 401
    .line 402
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 403
    .line 404
    .line 405
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 406
    .line 407
    const-string v2, "FragmentManager has not been attached to a host."

    .line 408
    .line 409
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    throw v1

    .line 413
    :pswitch_a
    check-cast v6, LM2/f;

    .line 414
    .line 415
    iget-object v1, v6, LM2/f;->b:Ljava/lang/Object;

    .line 416
    .line 417
    check-cast v1, LM2/f;

    .line 418
    .line 419
    invoke-virtual {v1}, LM2/f;->a()V

    .line 420
    .line 421
    .line 422
    return-void

    .line 423
    :pswitch_b
    check-cast v6, LH/c;

    .line 424
    .line 425
    iget-object v1, v6, LH/c;->m:Lk/U;

    .line 426
    .line 427
    iget-object v5, v6, LH/c;->k:LH/a;

    .line 428
    .line 429
    iget-boolean v7, v6, LH/c;->y:Z

    .line 430
    .line 431
    if-nez v7, :cond_11

    .line 432
    .line 433
    goto/16 :goto_7

    .line 434
    .line 435
    :cond_11
    iget-boolean v7, v6, LH/c;->w:Z

    .line 436
    .line 437
    if-eqz v7, :cond_12

    .line 438
    .line 439
    iput-boolean v4, v6, LH/c;->w:Z

    .line 440
    .line 441
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 442
    .line 443
    .line 444
    move-result-wide v7

    .line 445
    iput-wide v7, v5, LH/a;->e:J

    .line 446
    .line 447
    const-wide/16 v9, -0x1

    .line 448
    .line 449
    iput-wide v9, v5, LH/a;->g:J

    .line 450
    .line 451
    iput-wide v7, v5, LH/a;->f:J

    .line 452
    .line 453
    const/high16 v7, 0x3f000000    # 0.5f

    .line 454
    .line 455
    iput v7, v5, LH/a;->h:F

    .line 456
    .line 457
    :cond_12
    iget-wide v7, v5, LH/a;->g:J

    .line 458
    .line 459
    cmp-long v7, v7, v2

    .line 460
    .line 461
    if-lez v7, :cond_13

    .line 462
    .line 463
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 464
    .line 465
    .line 466
    move-result-wide v7

    .line 467
    iget-wide v9, v5, LH/a;->g:J

    .line 468
    .line 469
    iget v11, v5, LH/a;->i:I

    .line 470
    .line 471
    int-to-long v11, v11

    .line 472
    add-long/2addr v9, v11

    .line 473
    cmp-long v7, v7, v9

    .line 474
    .line 475
    if-lez v7, :cond_13

    .line 476
    .line 477
    goto :goto_6

    .line 478
    :cond_13
    invoke-virtual {v6}, LH/c;->e()Z

    .line 479
    .line 480
    .line 481
    move-result v7

    .line 482
    if-nez v7, :cond_14

    .line 483
    .line 484
    :goto_6
    iput-boolean v4, v6, LH/c;->y:Z

    .line 485
    .line 486
    goto :goto_7

    .line 487
    :cond_14
    iget-boolean v7, v6, LH/c;->x:Z

    .line 488
    .line 489
    if-eqz v7, :cond_15

    .line 490
    .line 491
    iput-boolean v4, v6, LH/c;->x:Z

    .line 492
    .line 493
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 494
    .line 495
    .line 496
    move-result-wide v8

    .line 497
    const/4 v14, 0x0

    .line 498
    const/4 v15, 0x0

    .line 499
    const/4 v12, 0x3

    .line 500
    const/4 v13, 0x0

    .line 501
    move-wide v10, v8

    .line 502
    invoke-static/range {v8 .. v15}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 503
    .line 504
    .line 505
    move-result-object v4

    .line 506
    invoke-virtual {v1, v4}, Lk/U;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 507
    .line 508
    .line 509
    invoke-virtual {v4}, Landroid/view/MotionEvent;->recycle()V

    .line 510
    .line 511
    .line 512
    :cond_15
    iget-wide v7, v5, LH/a;->f:J

    .line 513
    .line 514
    cmp-long v2, v7, v2

    .line 515
    .line 516
    if-eqz v2, :cond_16

    .line 517
    .line 518
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 519
    .line 520
    .line 521
    move-result-wide v2

    .line 522
    invoke-virtual {v5, v2, v3}, LH/a;->a(J)F

    .line 523
    .line 524
    .line 525
    move-result v4

    .line 526
    const/high16 v7, -0x3f800000    # -4.0f

    .line 527
    .line 528
    mul-float/2addr v7, v4

    .line 529
    mul-float/2addr v7, v4

    .line 530
    const/high16 v8, 0x40800000    # 4.0f

    .line 531
    .line 532
    mul-float/2addr v4, v8

    .line 533
    add-float/2addr v4, v7

    .line 534
    iget-wide v7, v5, LH/a;->f:J

    .line 535
    .line 536
    sub-long v7, v2, v7

    .line 537
    .line 538
    iput-wide v2, v5, LH/a;->f:J

    .line 539
    .line 540
    long-to-float v2, v7

    .line 541
    mul-float/2addr v2, v4

    .line 542
    iget v3, v5, LH/a;->d:F

    .line 543
    .line 544
    mul-float/2addr v2, v3

    .line 545
    float-to-int v2, v2

    .line 546
    iget-object v3, v6, LH/c;->A:Lk/U;

    .line 547
    .line 548
    invoke-virtual {v3, v2}, Landroid/widget/AbsListView;->scrollListBy(I)V

    .line 549
    .line 550
    .line 551
    sget-object v2, LE/H;->a:Ljava/lang/reflect/Field;

    .line 552
    .line 553
    invoke-virtual {v1, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 554
    .line 555
    .line 556
    :goto_7
    return-void

    .line 557
    :cond_16
    new-instance v1, Ljava/lang/RuntimeException;

    .line 558
    .line 559
    const-string v2, "Cannot compute scroll delta before calling start()"

    .line 560
    .line 561
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    throw v1

    .line 565
    :pswitch_c
    check-cast v6, Lu1/n;

    .line 566
    .line 567
    iget-object v1, v6, Lu1/n;->a:Ljava/lang/Object;

    .line 568
    .line 569
    return-void

    .line 570
    nop

    .line 571
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
