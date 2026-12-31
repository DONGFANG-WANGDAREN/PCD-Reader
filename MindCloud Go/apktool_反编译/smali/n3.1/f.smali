.class public final synthetic Ln3/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/b;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ln3/i;


# direct methods
.method public synthetic constructor <init>(Ln3/i;I)V
    .locals 0

    .line 1
    iput p2, p0, Ln3/f;->k:I

    iput-object p1, p0, Ln3/f;->l:Ln3/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Ld2/j;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget v3, v1, Ln3/f;->k:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v0, v1, Ln3/f;->l:Ln3/i;

    .line 13
    .line 14
    :try_start_0
    check-cast v0, Ln3/q;

    .line 15
    .line 16
    invoke-virtual {v0}, Ln3/q;->a()Ln3/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    instance-of v3, v0, Ln3/d;

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    check-cast v0, Ln3/d;

    .line 31
    .line 32
    iget-object v3, v0, Ln3/d;->l:Ljava/lang/String;

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    iget-object v0, v0, Ln3/d;->k:Ljava/lang/String;

    .line 36
    .line 37
    filled-new-array {v0, v3, v4}, [Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const-string v6, "Cause: "

    .line 67
    .line 68
    const-string v7, ", Stacktrace: "

    .line 69
    .line 70
    invoke-static {v6, v5, v7, v0}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    filled-new-array {v3, v4, v0}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    :goto_0
    invoke-virtual {v2, v0}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :pswitch_0
    const-string v3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 87
    .line 88
    invoke-static {v0, v3}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    check-cast v0, Ljava/util/List;

    .line 92
    .line 93
    const/4 v3, 0x0

    .line 94
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    const-string v4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.MediaSelectionOptions"

    .line 99
    .line 100
    invoke-static {v3, v4}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    check-cast v3, Ln3/s;

    .line 104
    .line 105
    const/4 v4, 0x1

    .line 106
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const-string v4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions"

    .line 111
    .line 112
    invoke-static {v0, v4}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    check-cast v0, Ln3/e;

    .line 116
    .line 117
    new-instance v4, Ln3/g;

    .line 118
    .line 119
    const/4 v5, 0x1

    .line 120
    invoke-direct {v4, v2, v5}, Ln3/g;-><init>(Ld2/j;I)V

    .line 121
    .line 122
    .line 123
    iget-object v2, v1, Ln3/f;->l:Ln3/i;

    .line 124
    .line 125
    check-cast v2, Ln3/q;

    .line 126
    .line 127
    iget-object v2, v2, Ln3/q;->l:Lk/W0;

    .line 128
    .line 129
    const/4 v5, 0x0

    .line 130
    if-eqz v2, :cond_2

    .line 131
    .line 132
    iget-object v6, v2, Lk/W0;->l:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v6, Landroid/app/Activity;

    .line 135
    .line 136
    if-nez v6, :cond_1

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_1
    iget-object v2, v2, Lk/W0;->m:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v2, Ln3/o;

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_2
    :goto_1
    move-object v2, v5

    .line 145
    :goto_2
    if-nez v2, :cond_3

    .line 146
    .line 147
    new-instance v0, Ln3/d;

    .line 148
    .line 149
    const-string v2, "no_activity"

    .line 150
    .line 151
    const-string v3, "image_picker plugin requires a foreground activity."

    .line 152
    .line 153
    invoke-direct {v0, v2, v3}, Ln3/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-static {v4, v0}, LV/i;->b(Lkotlin/jvm/functions/Function1;Ln3/d;)V

    .line 157
    .line 158
    .line 159
    goto/16 :goto_8

    .line 160
    .line 161
    :cond_3
    iget-object v3, v3, Ln3/s;->a:Ln3/r;

    .line 162
    .line 163
    invoke-virtual {v2, v3, v5, v4}, Ln3/o;->m(Ln3/r;Ln3/w;Lkotlin/jvm/functions/Function1;)Z

    .line 164
    .line 165
    .line 166
    move-result v3

    .line 167
    if-nez v3, :cond_4

    .line 168
    .line 169
    invoke-static {v4}, Ln3/o;->c(Lkotlin/jvm/functions/Function1;)V

    .line 170
    .line 171
    .line 172
    goto/16 :goto_8

    .line 173
    .line 174
    :cond_4
    iget-object v2, v2, Ln3/o;->l:Landroid/app/Activity;

    .line 175
    .line 176
    iget-boolean v3, v0, Ln3/e;->b:Z

    .line 177
    .line 178
    iget-boolean v4, v0, Ln3/e;->a:Z

    .line 179
    .line 180
    if-eqz v3, :cond_e

    .line 181
    .line 182
    sget-object v3, Le/b;->a:Le/b;

    .line 183
    .line 184
    const v5, 0x7fffffff

    .line 185
    .line 186
    .line 187
    const/4 v6, 0x2

    .line 188
    const/16 v7, 0x21

    .line 189
    .line 190
    const/16 v8, 0x1e

    .line 191
    .line 192
    sget-object v9, Le/c;->a:Le/c;

    .line 193
    .line 194
    if-eqz v4, :cond_9

    .line 195
    .line 196
    invoke-static {v0}, Ld4/a;->w(Ln3/e;)I

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    new-instance v4, Le/a;

    .line 201
    .line 202
    invoke-direct {v4, v0}, Le/a;-><init>(I)V

    .line 203
    .line 204
    .line 205
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 206
    .line 207
    if-lt v0, v7, :cond_5

    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_5
    if-lt v0, v8, :cond_6

    .line 211
    .line 212
    invoke-static {}, LN1/b;->A()I

    .line 213
    .line 214
    .line 215
    move-result v10

    .line 216
    if-lt v10, v6, :cond_6

    .line 217
    .line 218
    :goto_3
    invoke-static {}, LA2/b;->a()I

    .line 219
    .line 220
    .line 221
    move-result v5

    .line 222
    :cond_6
    new-instance v10, Lc0/k;

    .line 223
    .line 224
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 225
    .line 226
    .line 227
    iput-object v9, v10, Lc0/k;->l:Ljava/lang/Object;

    .line 228
    .line 229
    if-lt v0, v7, :cond_7

    .line 230
    .line 231
    goto :goto_4

    .line 232
    :cond_7
    if-lt v0, v8, :cond_8

    .line 233
    .line 234
    invoke-static {}, LN1/b;->A()I

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-lt v0, v6, :cond_8

    .line 239
    .line 240
    :goto_4
    invoke-static {}, LA2/b;->a()I

    .line 241
    .line 242
    .line 243
    :cond_8
    iput-object v9, v10, Lc0/k;->l:Ljava/lang/Object;

    .line 244
    .line 245
    iput v5, v10, Lc0/k;->k:I

    .line 246
    .line 247
    iput-object v3, v10, Lc0/k;->m:Ljava/lang/Object;

    .line 248
    .line 249
    invoke-virtual {v4, v2, v10}, Le/a;->h0(Landroid/app/Activity;Lc0/k;)Landroid/content/Intent;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    goto :goto_7

    .line 254
    :cond_9
    new-instance v0, Le/g;

    .line 255
    .line 256
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 257
    .line 258
    .line 259
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 260
    .line 261
    if-lt v4, v7, :cond_a

    .line 262
    .line 263
    goto :goto_5

    .line 264
    :cond_a
    if-lt v4, v8, :cond_b

    .line 265
    .line 266
    invoke-static {}, LN1/b;->A()I

    .line 267
    .line 268
    .line 269
    move-result v10

    .line 270
    if-lt v10, v6, :cond_b

    .line 271
    .line 272
    :goto_5
    invoke-static {}, LA2/b;->a()I

    .line 273
    .line 274
    .line 275
    move-result v5

    .line 276
    :cond_b
    new-instance v10, Lc0/k;

    .line 277
    .line 278
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 279
    .line 280
    .line 281
    iput-object v9, v10, Lc0/k;->l:Ljava/lang/Object;

    .line 282
    .line 283
    if-lt v4, v7, :cond_c

    .line 284
    .line 285
    goto :goto_6

    .line 286
    :cond_c
    if-lt v4, v8, :cond_d

    .line 287
    .line 288
    invoke-static {}, LN1/b;->A()I

    .line 289
    .line 290
    .line 291
    move-result v4

    .line 292
    if-lt v4, v6, :cond_d

    .line 293
    .line 294
    :goto_6
    invoke-static {}, LA2/b;->a()I

    .line 295
    .line 296
    .line 297
    :cond_d
    iput-object v9, v10, Lc0/k;->l:Ljava/lang/Object;

    .line 298
    .line 299
    iput v5, v10, Lc0/k;->k:I

    .line 300
    .line 301
    iput-object v3, v10, Lc0/k;->m:Ljava/lang/Object;

    .line 302
    .line 303
    invoke-virtual {v0, v2, v10}, Le/g;->h0(Landroid/app/Activity;Lc0/k;)Landroid/content/Intent;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    goto :goto_7

    .line 308
    :cond_e
    new-instance v0, Landroid/content/Intent;

    .line 309
    .line 310
    const-string v3, "android.intent.action.GET_CONTENT"

    .line 311
    .line 312
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    const-string v3, "*/*"

    .line 316
    .line 317
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 318
    .line 319
    .line 320
    const-string v3, "video/*"

    .line 321
    .line 322
    const-string v5, "image/*"

    .line 323
    .line 324
    filled-new-array {v3, v5}, [Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v3

    .line 328
    const-string v5, "CONTENT_TYPE"

    .line 329
    .line 330
    invoke-virtual {v0, v5, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 331
    .line 332
    .line 333
    const-string v3, "android.intent.extra.ALLOW_MULTIPLE"

    .line 334
    .line 335
    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 336
    .line 337
    .line 338
    :goto_7
    const/16 v3, 0x92b

    .line 339
    .line 340
    invoke-virtual {v2, v0, v3}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 341
    .line 342
    .line 343
    :goto_8
    return-void

    .line 344
    :pswitch_1
    const-string v3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 345
    .line 346
    invoke-static {v0, v3}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    check-cast v0, Ljava/util/List;

    .line 350
    .line 351
    const/4 v3, 0x0

    .line 352
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v3

    .line 356
    const-string v4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification"

    .line 357
    .line 358
    invoke-static {v3, v4}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    check-cast v3, Ln3/u;

    .line 362
    .line 363
    const/4 v4, 0x1

    .line 364
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v5

    .line 368
    const-string v6, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.VideoSelectionOptions"

    .line 369
    .line 370
    invoke-static {v5, v6}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    check-cast v5, Ln3/w;

    .line 374
    .line 375
    const/4 v6, 0x2

    .line 376
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    const-string v7, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions"

    .line 381
    .line 382
    invoke-static {v0, v7}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    check-cast v0, Ln3/e;

    .line 386
    .line 387
    new-instance v7, Ln3/g;

    .line 388
    .line 389
    const/4 v8, 0x0

    .line 390
    invoke-direct {v7, v2, v8}, Ln3/g;-><init>(Ld2/j;I)V

    .line 391
    .line 392
    .line 393
    iget-object v2, v1, Ln3/f;->l:Ln3/i;

    .line 394
    .line 395
    check-cast v2, Ln3/q;

    .line 396
    .line 397
    iget-object v2, v2, Ln3/q;->l:Lk/W0;

    .line 398
    .line 399
    const/4 v8, 0x0

    .line 400
    if-eqz v2, :cond_10

    .line 401
    .line 402
    iget-object v9, v2, Lk/W0;->l:Ljava/lang/Object;

    .line 403
    .line 404
    check-cast v9, Landroid/app/Activity;

    .line 405
    .line 406
    if-nez v9, :cond_f

    .line 407
    .line 408
    goto :goto_9

    .line 409
    :cond_f
    iget-object v2, v2, Lk/W0;->m:Ljava/lang/Object;

    .line 410
    .line 411
    check-cast v2, Ln3/o;

    .line 412
    .line 413
    goto :goto_a

    .line 414
    :cond_10
    :goto_9
    move-object v2, v8

    .line 415
    :goto_a
    if-nez v2, :cond_11

    .line 416
    .line 417
    new-instance v0, Ln3/d;

    .line 418
    .line 419
    const-string v2, "no_activity"

    .line 420
    .line 421
    const-string v3, "image_picker plugin requires a foreground activity."

    .line 422
    .line 423
    invoke-direct {v0, v2, v3}, Ln3/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    invoke-static {v7, v0}, LV/i;->b(Lkotlin/jvm/functions/Function1;Ln3/d;)V

    .line 427
    .line 428
    .line 429
    goto/16 :goto_13

    .line 430
    .line 431
    :cond_11
    iget-object v9, v2, Ln3/o;->l:Landroid/app/Activity;

    .line 432
    .line 433
    iget-object v10, v3, Ln3/u;->b:Ln3/t;

    .line 434
    .line 435
    if-eqz v10, :cond_13

    .line 436
    .line 437
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 438
    .line 439
    .line 440
    move-result v10

    .line 441
    if-eq v10, v4, :cond_12

    .line 442
    .line 443
    move v10, v4

    .line 444
    goto :goto_b

    .line 445
    :cond_12
    move v10, v6

    .line 446
    :goto_b
    iput v10, v2, Ln3/o;->s:I

    .line 447
    .line 448
    :cond_13
    iget-boolean v10, v0, Ln3/e;->a:Z

    .line 449
    .line 450
    iget-boolean v11, v0, Ln3/e;->b:Z

    .line 451
    .line 452
    const-string v12, "video/*"

    .line 453
    .line 454
    const-string v13, "android.intent.action.GET_CONTENT"

    .line 455
    .line 456
    sget-object v14, Le/e;->a:Le/e;

    .line 457
    .line 458
    sget-object v15, Le/c;->a:Le/c;

    .line 459
    .line 460
    const/16 v6, 0x21

    .line 461
    .line 462
    const v16, 0x7fffffff

    .line 463
    .line 464
    .line 465
    sget-object v4, Le/b;->a:Le/b;

    .line 466
    .line 467
    if-eqz v10, :cond_1a

    .line 468
    .line 469
    invoke-static {v0}, Ld4/a;->w(Ln3/e;)I

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    invoke-virtual {v2, v8, v5, v7}, Ln3/o;->m(Ln3/r;Ln3/w;Lkotlin/jvm/functions/Function1;)Z

    .line 474
    .line 475
    .line 476
    move-result v2

    .line 477
    if-nez v2, :cond_14

    .line 478
    .line 479
    invoke-static {v7}, Ln3/o;->c(Lkotlin/jvm/functions/Function1;)V

    .line 480
    .line 481
    .line 482
    goto/16 :goto_13

    .line 483
    .line 484
    :cond_14
    if-eqz v11, :cond_19

    .line 485
    .line 486
    new-instance v2, Le/a;

    .line 487
    .line 488
    invoke-direct {v2, v0}, Le/a;-><init>(I)V

    .line 489
    .line 490
    .line 491
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 492
    .line 493
    if-lt v0, v6, :cond_15

    .line 494
    .line 495
    goto :goto_c

    .line 496
    :cond_15
    const/16 v3, 0x1e

    .line 497
    .line 498
    if-lt v0, v3, :cond_16

    .line 499
    .line 500
    invoke-static {}, LN1/b;->A()I

    .line 501
    .line 502
    .line 503
    move-result v3

    .line 504
    const/4 v5, 0x2

    .line 505
    if-lt v3, v5, :cond_16

    .line 506
    .line 507
    :goto_c
    invoke-static {}, LA2/b;->a()I

    .line 508
    .line 509
    .line 510
    move-result v16

    .line 511
    :cond_16
    move/from16 v3, v16

    .line 512
    .line 513
    new-instance v5, Lc0/k;

    .line 514
    .line 515
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 516
    .line 517
    .line 518
    iput-object v15, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 519
    .line 520
    if-lt v0, v6, :cond_17

    .line 521
    .line 522
    goto :goto_d

    .line 523
    :cond_17
    const/16 v6, 0x1e

    .line 524
    .line 525
    if-lt v0, v6, :cond_18

    .line 526
    .line 527
    invoke-static {}, LN1/b;->A()I

    .line 528
    .line 529
    .line 530
    move-result v0

    .line 531
    const/4 v6, 0x2

    .line 532
    if-lt v0, v6, :cond_18

    .line 533
    .line 534
    :goto_d
    invoke-static {}, LA2/b;->a()I

    .line 535
    .line 536
    .line 537
    :cond_18
    iput-object v14, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 538
    .line 539
    iput v3, v5, Lc0/k;->k:I

    .line 540
    .line 541
    iput-object v4, v5, Lc0/k;->m:Ljava/lang/Object;

    .line 542
    .line 543
    invoke-virtual {v2, v9, v5}, Le/a;->h0(Landroid/app/Activity;Lc0/k;)Landroid/content/Intent;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    goto :goto_e

    .line 548
    :cond_19
    new-instance v0, Landroid/content/Intent;

    .line 549
    .line 550
    invoke-direct {v0, v13}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v0, v12}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 554
    .line 555
    .line 556
    const-string v2, "android.intent.extra.ALLOW_MULTIPLE"

    .line 557
    .line 558
    const/4 v10, 0x1

    .line 559
    invoke-virtual {v0, v2, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 560
    .line 561
    .line 562
    :goto_e
    const/16 v2, 0x92c

    .line 563
    .line 564
    invoke-virtual {v9, v0, v2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 565
    .line 566
    .line 567
    goto/16 :goto_13

    .line 568
    .line 569
    :cond_1a
    const/4 v10, 0x1

    .line 570
    iget-object v0, v3, Ln3/u;->a:Ln3/v;

    .line 571
    .line 572
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 573
    .line 574
    .line 575
    move-result v0

    .line 576
    if-eqz v0, :cond_22

    .line 577
    .line 578
    if-eq v0, v10, :cond_1b

    .line 579
    .line 580
    goto/16 :goto_13

    .line 581
    .line 582
    :cond_1b
    invoke-virtual {v2, v8, v5, v7}, Ln3/o;->m(Ln3/r;Ln3/w;Lkotlin/jvm/functions/Function1;)Z

    .line 583
    .line 584
    .line 585
    move-result v0

    .line 586
    if-nez v0, :cond_1c

    .line 587
    .line 588
    invoke-static {v7}, Ln3/o;->c(Lkotlin/jvm/functions/Function1;)V

    .line 589
    .line 590
    .line 591
    goto/16 :goto_13

    .line 592
    .line 593
    :cond_1c
    if-eqz v11, :cond_21

    .line 594
    .line 595
    new-instance v0, Le/g;

    .line 596
    .line 597
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 598
    .line 599
    .line 600
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 601
    .line 602
    if-lt v2, v6, :cond_1d

    .line 603
    .line 604
    goto :goto_f

    .line 605
    :cond_1d
    const/16 v3, 0x1e

    .line 606
    .line 607
    if-lt v2, v3, :cond_1e

    .line 608
    .line 609
    invoke-static {}, LN1/b;->A()I

    .line 610
    .line 611
    .line 612
    move-result v3

    .line 613
    const/4 v5, 0x2

    .line 614
    if-lt v3, v5, :cond_1e

    .line 615
    .line 616
    :goto_f
    invoke-static {}, LA2/b;->a()I

    .line 617
    .line 618
    .line 619
    move-result v16

    .line 620
    :cond_1e
    move/from16 v3, v16

    .line 621
    .line 622
    new-instance v5, Lc0/k;

    .line 623
    .line 624
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 625
    .line 626
    .line 627
    iput-object v15, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 628
    .line 629
    if-lt v2, v6, :cond_1f

    .line 630
    .line 631
    goto :goto_10

    .line 632
    :cond_1f
    const/16 v6, 0x1e

    .line 633
    .line 634
    if-lt v2, v6, :cond_20

    .line 635
    .line 636
    invoke-static {}, LN1/b;->A()I

    .line 637
    .line 638
    .line 639
    move-result v2

    .line 640
    const/4 v6, 0x2

    .line 641
    if-lt v2, v6, :cond_20

    .line 642
    .line 643
    :goto_10
    invoke-static {}, LA2/b;->a()I

    .line 644
    .line 645
    .line 646
    :cond_20
    iput-object v14, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 647
    .line 648
    iput v3, v5, Lc0/k;->k:I

    .line 649
    .line 650
    iput-object v4, v5, Lc0/k;->m:Ljava/lang/Object;

    .line 651
    .line 652
    invoke-virtual {v0, v9, v5}, Le/g;->h0(Landroid/app/Activity;Lc0/k;)Landroid/content/Intent;

    .line 653
    .line 654
    .line 655
    move-result-object v0

    .line 656
    goto :goto_11

    .line 657
    :cond_21
    new-instance v0, Landroid/content/Intent;

    .line 658
    .line 659
    invoke-direct {v0, v13}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    invoke-virtual {v0, v12}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 663
    .line 664
    .line 665
    :goto_11
    const/16 v2, 0x930

    .line 666
    .line 667
    invoke-virtual {v9, v0, v2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 668
    .line 669
    .line 670
    goto :goto_13

    .line 671
    :cond_22
    iget-object v0, v2, Ln3/o;->o:LR2/b;

    .line 672
    .line 673
    invoke-virtual {v2, v8, v5, v7}, Ln3/o;->m(Ln3/r;Ln3/w;Lkotlin/jvm/functions/Function1;)Z

    .line 674
    .line 675
    .line 676
    move-result v3

    .line 677
    if-nez v3, :cond_23

    .line 678
    .line 679
    invoke-static {v7}, Ln3/o;->c(Lkotlin/jvm/functions/Function1;)V

    .line 680
    .line 681
    .line 682
    goto :goto_13

    .line 683
    :cond_23
    invoke-virtual {v2}, Ln3/o;->l()Z

    .line 684
    .line 685
    .line 686
    move-result v3

    .line 687
    if-eqz v3, :cond_25

    .line 688
    .line 689
    iget-object v3, v0, LR2/b;->a:Landroid/app/Activity;

    .line 690
    .line 691
    const-string v4, "android.permission.CAMERA"

    .line 692
    .line 693
    invoke-static {v3, v4}, Lk2/a;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 694
    .line 695
    .line 696
    move-result v3

    .line 697
    if-nez v3, :cond_24

    .line 698
    .line 699
    goto :goto_12

    .line 700
    :cond_24
    iget-object v0, v0, LR2/b;->a:Landroid/app/Activity;

    .line 701
    .line 702
    filled-new-array {v4}, [Ljava/lang/String;

    .line 703
    .line 704
    .line 705
    move-result-object v2

    .line 706
    const/16 v3, 0x933

    .line 707
    .line 708
    invoke-static {v0, v2, v3}, Lk2/a;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 709
    .line 710
    .line 711
    goto :goto_13

    .line 712
    :cond_25
    :goto_12
    invoke-virtual {v2}, Ln3/o;->k()V

    .line 713
    .line 714
    .line 715
    :goto_13
    return-void

    .line 716
    :pswitch_2
    const-string v3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 717
    .line 718
    invoke-static {v0, v3}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 719
    .line 720
    .line 721
    check-cast v0, Ljava/util/List;

    .line 722
    .line 723
    const/4 v3, 0x0

    .line 724
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 725
    .line 726
    .line 727
    move-result-object v3

    .line 728
    const-string v4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification"

    .line 729
    .line 730
    invoke-static {v3, v4}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 731
    .line 732
    .line 733
    check-cast v3, Ln3/u;

    .line 734
    .line 735
    const/4 v4, 0x1

    .line 736
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 737
    .line 738
    .line 739
    move-result-object v5

    .line 740
    const-string v6, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions"

    .line 741
    .line 742
    invoke-static {v5, v6}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 743
    .line 744
    .line 745
    check-cast v5, Ln3/r;

    .line 746
    .line 747
    const/4 v6, 0x2

    .line 748
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 749
    .line 750
    .line 751
    move-result-object v0

    .line 752
    const-string v7, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions"

    .line 753
    .line 754
    invoke-static {v0, v7}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 755
    .line 756
    .line 757
    check-cast v0, Ln3/e;

    .line 758
    .line 759
    new-instance v7, Ln3/g;

    .line 760
    .line 761
    const/4 v8, 0x2

    .line 762
    invoke-direct {v7, v2, v8}, Ln3/g;-><init>(Ld2/j;I)V

    .line 763
    .line 764
    .line 765
    iget-object v2, v1, Ln3/f;->l:Ln3/i;

    .line 766
    .line 767
    check-cast v2, Ln3/q;

    .line 768
    .line 769
    iget-object v2, v2, Ln3/q;->l:Lk/W0;

    .line 770
    .line 771
    const/4 v8, 0x0

    .line 772
    if-eqz v2, :cond_27

    .line 773
    .line 774
    iget-object v9, v2, Lk/W0;->l:Ljava/lang/Object;

    .line 775
    .line 776
    check-cast v9, Landroid/app/Activity;

    .line 777
    .line 778
    if-nez v9, :cond_26

    .line 779
    .line 780
    goto :goto_14

    .line 781
    :cond_26
    iget-object v2, v2, Lk/W0;->m:Ljava/lang/Object;

    .line 782
    .line 783
    check-cast v2, Ln3/o;

    .line 784
    .line 785
    goto :goto_15

    .line 786
    :cond_27
    :goto_14
    move-object v2, v8

    .line 787
    :goto_15
    if-nez v2, :cond_28

    .line 788
    .line 789
    new-instance v0, Ln3/d;

    .line 790
    .line 791
    const-string v2, "no_activity"

    .line 792
    .line 793
    const-string v3, "image_picker plugin requires a foreground activity."

    .line 794
    .line 795
    invoke-direct {v0, v2, v3}, Ln3/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 796
    .line 797
    .line 798
    invoke-static {v7, v0}, LV/i;->b(Lkotlin/jvm/functions/Function1;Ln3/d;)V

    .line 799
    .line 800
    .line 801
    goto/16 :goto_1e

    .line 802
    .line 803
    :cond_28
    iget-object v9, v2, Ln3/o;->l:Landroid/app/Activity;

    .line 804
    .line 805
    iget-object v10, v3, Ln3/u;->b:Ln3/t;

    .line 806
    .line 807
    if-eqz v10, :cond_2a

    .line 808
    .line 809
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 810
    .line 811
    .line 812
    move-result v10

    .line 813
    if-eq v10, v4, :cond_29

    .line 814
    .line 815
    move v10, v4

    .line 816
    goto :goto_16

    .line 817
    :cond_29
    move v10, v6

    .line 818
    :goto_16
    iput v10, v2, Ln3/o;->s:I

    .line 819
    .line 820
    :cond_2a
    iget-boolean v10, v0, Ln3/e;->a:Z

    .line 821
    .line 822
    iget-boolean v11, v0, Ln3/e;->b:Z

    .line 823
    .line 824
    const-string v12, "image/*"

    .line 825
    .line 826
    const-string v13, "android.intent.action.GET_CONTENT"

    .line 827
    .line 828
    sget-object v14, Le/d;->a:Le/d;

    .line 829
    .line 830
    sget-object v15, Le/c;->a:Le/c;

    .line 831
    .line 832
    const/16 v6, 0x21

    .line 833
    .line 834
    const v16, 0x7fffffff

    .line 835
    .line 836
    .line 837
    sget-object v4, Le/b;->a:Le/b;

    .line 838
    .line 839
    if-eqz v10, :cond_31

    .line 840
    .line 841
    invoke-static {v0}, Ld4/a;->w(Ln3/e;)I

    .line 842
    .line 843
    .line 844
    move-result v0

    .line 845
    invoke-virtual {v2, v5, v8, v7}, Ln3/o;->m(Ln3/r;Ln3/w;Lkotlin/jvm/functions/Function1;)Z

    .line 846
    .line 847
    .line 848
    move-result v2

    .line 849
    if-nez v2, :cond_2b

    .line 850
    .line 851
    invoke-static {v7}, Ln3/o;->c(Lkotlin/jvm/functions/Function1;)V

    .line 852
    .line 853
    .line 854
    goto/16 :goto_1e

    .line 855
    .line 856
    :cond_2b
    if-eqz v11, :cond_30

    .line 857
    .line 858
    new-instance v2, Le/a;

    .line 859
    .line 860
    invoke-direct {v2, v0}, Le/a;-><init>(I)V

    .line 861
    .line 862
    .line 863
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 864
    .line 865
    if-lt v0, v6, :cond_2c

    .line 866
    .line 867
    goto :goto_17

    .line 868
    :cond_2c
    const/16 v3, 0x1e

    .line 869
    .line 870
    if-lt v0, v3, :cond_2d

    .line 871
    .line 872
    invoke-static {}, LN1/b;->A()I

    .line 873
    .line 874
    .line 875
    move-result v3

    .line 876
    const/4 v5, 0x2

    .line 877
    if-lt v3, v5, :cond_2d

    .line 878
    .line 879
    :goto_17
    invoke-static {}, LA2/b;->a()I

    .line 880
    .line 881
    .line 882
    move-result v16

    .line 883
    :cond_2d
    move/from16 v3, v16

    .line 884
    .line 885
    new-instance v5, Lc0/k;

    .line 886
    .line 887
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 888
    .line 889
    .line 890
    iput-object v15, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 891
    .line 892
    if-lt v0, v6, :cond_2e

    .line 893
    .line 894
    goto :goto_18

    .line 895
    :cond_2e
    const/16 v6, 0x1e

    .line 896
    .line 897
    if-lt v0, v6, :cond_2f

    .line 898
    .line 899
    invoke-static {}, LN1/b;->A()I

    .line 900
    .line 901
    .line 902
    move-result v0

    .line 903
    const/4 v6, 0x2

    .line 904
    if-lt v0, v6, :cond_2f

    .line 905
    .line 906
    :goto_18
    invoke-static {}, LA2/b;->a()I

    .line 907
    .line 908
    .line 909
    :cond_2f
    iput-object v14, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 910
    .line 911
    iput v3, v5, Lc0/k;->k:I

    .line 912
    .line 913
    iput-object v4, v5, Lc0/k;->m:Ljava/lang/Object;

    .line 914
    .line 915
    invoke-virtual {v2, v9, v5}, Le/a;->h0(Landroid/app/Activity;Lc0/k;)Landroid/content/Intent;

    .line 916
    .line 917
    .line 918
    move-result-object v0

    .line 919
    goto :goto_19

    .line 920
    :cond_30
    new-instance v0, Landroid/content/Intent;

    .line 921
    .line 922
    invoke-direct {v0, v13}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 923
    .line 924
    .line 925
    invoke-virtual {v0, v12}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 926
    .line 927
    .line 928
    const-string v2, "android.intent.extra.ALLOW_MULTIPLE"

    .line 929
    .line 930
    const/4 v10, 0x1

    .line 931
    invoke-virtual {v0, v2, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 932
    .line 933
    .line 934
    :goto_19
    const/16 v2, 0x92a

    .line 935
    .line 936
    invoke-virtual {v9, v0, v2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 937
    .line 938
    .line 939
    goto/16 :goto_1e

    .line 940
    .line 941
    :cond_31
    const/4 v10, 0x1

    .line 942
    iget-object v0, v3, Ln3/u;->a:Ln3/v;

    .line 943
    .line 944
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 945
    .line 946
    .line 947
    move-result v0

    .line 948
    if-eqz v0, :cond_39

    .line 949
    .line 950
    if-eq v0, v10, :cond_32

    .line 951
    .line 952
    goto/16 :goto_1e

    .line 953
    .line 954
    :cond_32
    invoke-virtual {v2, v5, v8, v7}, Ln3/o;->m(Ln3/r;Ln3/w;Lkotlin/jvm/functions/Function1;)Z

    .line 955
    .line 956
    .line 957
    move-result v0

    .line 958
    if-nez v0, :cond_33

    .line 959
    .line 960
    invoke-static {v7}, Ln3/o;->c(Lkotlin/jvm/functions/Function1;)V

    .line 961
    .line 962
    .line 963
    goto/16 :goto_1e

    .line 964
    .line 965
    :cond_33
    if-eqz v11, :cond_38

    .line 966
    .line 967
    new-instance v0, Le/g;

    .line 968
    .line 969
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 970
    .line 971
    .line 972
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 973
    .line 974
    if-lt v2, v6, :cond_34

    .line 975
    .line 976
    goto :goto_1a

    .line 977
    :cond_34
    const/16 v3, 0x1e

    .line 978
    .line 979
    if-lt v2, v3, :cond_35

    .line 980
    .line 981
    invoke-static {}, LN1/b;->A()I

    .line 982
    .line 983
    .line 984
    move-result v3

    .line 985
    const/4 v5, 0x2

    .line 986
    if-lt v3, v5, :cond_35

    .line 987
    .line 988
    :goto_1a
    invoke-static {}, LA2/b;->a()I

    .line 989
    .line 990
    .line 991
    move-result v16

    .line 992
    :cond_35
    move/from16 v3, v16

    .line 993
    .line 994
    new-instance v5, Lc0/k;

    .line 995
    .line 996
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 997
    .line 998
    .line 999
    iput-object v15, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 1000
    .line 1001
    if-lt v2, v6, :cond_36

    .line 1002
    .line 1003
    goto :goto_1b

    .line 1004
    :cond_36
    const/16 v6, 0x1e

    .line 1005
    .line 1006
    if-lt v2, v6, :cond_37

    .line 1007
    .line 1008
    invoke-static {}, LN1/b;->A()I

    .line 1009
    .line 1010
    .line 1011
    move-result v2

    .line 1012
    const/4 v6, 0x2

    .line 1013
    if-lt v2, v6, :cond_37

    .line 1014
    .line 1015
    :goto_1b
    invoke-static {}, LA2/b;->a()I

    .line 1016
    .line 1017
    .line 1018
    :cond_37
    iput-object v14, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 1019
    .line 1020
    iput v3, v5, Lc0/k;->k:I

    .line 1021
    .line 1022
    iput-object v4, v5, Lc0/k;->m:Ljava/lang/Object;

    .line 1023
    .line 1024
    invoke-virtual {v0, v9, v5}, Le/g;->h0(Landroid/app/Activity;Lc0/k;)Landroid/content/Intent;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v0

    .line 1028
    goto :goto_1c

    .line 1029
    :cond_38
    new-instance v0, Landroid/content/Intent;

    .line 1030
    .line 1031
    invoke-direct {v0, v13}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1032
    .line 1033
    .line 1034
    invoke-virtual {v0, v12}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 1035
    .line 1036
    .line 1037
    :goto_1c
    const/16 v2, 0x926

    .line 1038
    .line 1039
    invoke-virtual {v9, v0, v2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 1040
    .line 1041
    .line 1042
    goto :goto_1e

    .line 1043
    :cond_39
    iget-object v0, v2, Ln3/o;->o:LR2/b;

    .line 1044
    .line 1045
    invoke-virtual {v2, v5, v8, v7}, Ln3/o;->m(Ln3/r;Ln3/w;Lkotlin/jvm/functions/Function1;)Z

    .line 1046
    .line 1047
    .line 1048
    move-result v3

    .line 1049
    if-nez v3, :cond_3a

    .line 1050
    .line 1051
    invoke-static {v7}, Ln3/o;->c(Lkotlin/jvm/functions/Function1;)V

    .line 1052
    .line 1053
    .line 1054
    goto :goto_1e

    .line 1055
    :cond_3a
    invoke-virtual {v2}, Ln3/o;->l()Z

    .line 1056
    .line 1057
    .line 1058
    move-result v3

    .line 1059
    if-eqz v3, :cond_3c

    .line 1060
    .line 1061
    iget-object v3, v0, LR2/b;->a:Landroid/app/Activity;

    .line 1062
    .line 1063
    const-string v4, "android.permission.CAMERA"

    .line 1064
    .line 1065
    invoke-static {v3, v4}, Lk2/a;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 1066
    .line 1067
    .line 1068
    move-result v3

    .line 1069
    if-nez v3, :cond_3b

    .line 1070
    .line 1071
    goto :goto_1d

    .line 1072
    :cond_3b
    iget-object v0, v0, LR2/b;->a:Landroid/app/Activity;

    .line 1073
    .line 1074
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v2

    .line 1078
    const/16 v3, 0x929

    .line 1079
    .line 1080
    invoke-static {v0, v2, v3}, Lk2/a;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 1081
    .line 1082
    .line 1083
    goto :goto_1e

    .line 1084
    :cond_3c
    :goto_1d
    invoke-virtual {v2}, Ln3/o;->j()V

    .line 1085
    .line 1086
    .line 1087
    :goto_1e
    return-void

    .line 1088
    nop

    .line 1089
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
