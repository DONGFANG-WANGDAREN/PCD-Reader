.class public final synthetic Lu3/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/b;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lu3/i;


# direct methods
.method public synthetic constructor <init>(Lu3/i;I)V
    .locals 0

    .line 1
    iput p2, p0, Lu3/y;->k:I

    iput-object p1, p0, Lu3/y;->l:Lu3/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Ld2/j;)V
    .locals 12

    .line 1
    iget v0, p0, Lu3/y;->k:I

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type kotlin.Long"

    .line 4
    .line 5
    const-string v2, "null cannot be cast to non-null type kotlin.Boolean"

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x1

    .line 10
    const-string v6, ", Stacktrace: "

    .line 11
    .line 12
    const-string v7, "Cause: "

    .line 13
    .line 14
    const-string v8, "null cannot be cast to non-null type android.view.View"

    .line 15
    .line 16
    const/4 v9, 0x0

    .line 17
    const-string v10, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 18
    .line 19
    iget-object v11, p0, Lu3/y;->l:Lu3/i;

    .line 20
    .line 21
    packed-switch v0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    invoke-static {p1, v10}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast p1, Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    check-cast v0, Landroid/view/View;

    .line 37
    .line 38
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>"

    .line 43
    .line 44
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast p1, Ljava/util/List;

    .line 48
    .line 49
    :try_start_0
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    new-instance p1, Lu3/E;

    .line 59
    .line 60
    const/16 v1, 0xb

    .line 61
    .line 62
    invoke-direct {p1, v1}, Lu3/E;-><init>(I)V

    .line 63
    .line 64
    .line 65
    sget-object v1, LE/H;->a:Ljava/lang/reflect/Field;

    .line 66
    .line 67
    invoke-static {v0, p1}, LE/B;->c(Landroid/view/View;LE/o;)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_1

    .line 80
    .line 81
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Lu3/T;

    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    packed-switch v1, :pswitch_data_1

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :pswitch_0
    or-int/lit8 v1, v9, 0x40

    .line 96
    .line 97
    :goto_1
    move v9, v1

    .line 98
    goto :goto_0

    .line 99
    :pswitch_1
    or-int/lit8 v1, v9, 0x10

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :pswitch_2
    or-int/lit8 v1, v9, 0x1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :pswitch_3
    or-int/lit8 v1, v9, 0x2

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :pswitch_4
    or-int/lit8 v1, v9, 0x20

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :pswitch_5
    or-int/lit8 v1, v9, 0x8

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :pswitch_6
    or-int/lit8 v1, v9, 0x4

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :pswitch_7
    or-int/lit16 v1, v9, 0x80

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :pswitch_8
    or-int/lit16 v1, v9, 0x207

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_1
    new-instance p1, Lb0/u;

    .line 124
    .line 125
    const/4 v1, 0x4

    .line 126
    invoke-direct {p1, v9, v1}, Lb0/u;-><init>(II)V

    .line 127
    .line 128
    .line 129
    sget-object v1, LE/H;->a:Ljava/lang/reflect/Field;

    .line 130
    .line 131
    invoke-static {v0, p1}, LE/B;->c(Landroid/view/View;LE/o;)V

    .line 132
    .line 133
    .line 134
    :goto_2
    invoke-static {v4}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 138
    goto :goto_3

    .line 139
    :catchall_0
    move-exception p1

    .line 140
    instance-of v0, p1, Lu3/a;

    .line 141
    .line 142
    if-eqz v0, :cond_2

    .line 143
    .line 144
    check-cast p1, Lu3/a;

    .line 145
    .line 146
    iget-object v0, p1, Lu3/a;->l:Ljava/lang/String;

    .line 147
    .line 148
    iget-object v1, p1, Lu3/a;->m:Ljava/lang/Object;

    .line 149
    .line 150
    iget-object p1, p1, Lu3/a;->k:Ljava/lang/String;

    .line 151
    .line 152
    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    goto :goto_3

    .line 161
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-static {v7, v2, v6, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    :goto_3
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :pswitch_9
    invoke-static {p1, v10}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    check-cast p1, Ljava/util/List;

    .line 201
    .line 202
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-static {v0, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    check-cast v0, Landroid/view/View;

    .line 210
    .line 211
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    const-string v1, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode"

    .line 216
    .line 217
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    check-cast p1, Lu3/r;

    .line 221
    .line 222
    :try_start_1
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    if-eqz p1, :cond_6

    .line 230
    .line 231
    if-eq p1, v5, :cond_5

    .line 232
    .line 233
    if-eq p1, v3, :cond_4

    .line 234
    .line 235
    const/4 v0, 0x3

    .line 236
    if-eq p1, v0, :cond_3

    .line 237
    .line 238
    goto :goto_4

    .line 239
    :cond_3
    iget-object p1, v11, Lu3/i;->a:LQ2/b;

    .line 240
    .line 241
    sget-object v0, Lu3/r;->m:Lu3/r;

    .line 242
    .line 243
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 247
    .line 248
    new-instance v1, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    const-string v0, " doesn\'t represent a native value."

    .line 257
    .line 258
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    throw p1

    .line 269
    :cond_4
    invoke-virtual {v0, v3}, Landroid/view/View;->setOverScrollMode(I)V

    .line 270
    .line 271
    .line 272
    goto :goto_4

    .line 273
    :cond_5
    invoke-virtual {v0, v5}, Landroid/view/View;->setOverScrollMode(I)V

    .line 274
    .line 275
    .line 276
    goto :goto_4

    .line 277
    :cond_6
    invoke-virtual {v0, v9}, Landroid/view/View;->setOverScrollMode(I)V

    .line 278
    .line 279
    .line 280
    :goto_4
    invoke-static {v4}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 281
    .line 282
    .line 283
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 284
    goto :goto_5

    .line 285
    :catchall_1
    move-exception p1

    .line 286
    instance-of v0, p1, Lu3/a;

    .line 287
    .line 288
    if-eqz v0, :cond_7

    .line 289
    .line 290
    check-cast p1, Lu3/a;

    .line 291
    .line 292
    iget-object v0, p1, Lu3/a;->l:Ljava/lang/String;

    .line 293
    .line 294
    iget-object v1, p1, Lu3/a;->m:Ljava/lang/Object;

    .line 295
    .line 296
    iget-object p1, p1, Lu3/a;->k:Ljava/lang/String;

    .line 297
    .line 298
    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    goto :goto_5

    .line 307
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    invoke-static {v7, v2, v6, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 336
    .line 337
    .line 338
    move-result-object p1

    .line 339
    :goto_5
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    return-void

    .line 343
    :pswitch_a
    invoke-static {p1, v10}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    check-cast p1, Ljava/util/List;

    .line 347
    .line 348
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    invoke-static {v0, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    check-cast v0, Landroid/view/View;

    .line 356
    .line 357
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    invoke-static {p1, v2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    check-cast p1, Ljava/lang/Boolean;

    .line 365
    .line 366
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 367
    .line 368
    .line 369
    move-result p1

    .line 370
    :try_start_2
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0, p1}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    .line 374
    .line 375
    .line 376
    invoke-static {v4}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 377
    .line 378
    .line 379
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 380
    goto :goto_6

    .line 381
    :catchall_2
    move-exception p1

    .line 382
    instance-of v0, p1, Lu3/a;

    .line 383
    .line 384
    if-eqz v0, :cond_8

    .line 385
    .line 386
    check-cast p1, Lu3/a;

    .line 387
    .line 388
    iget-object v0, p1, Lu3/a;->l:Ljava/lang/String;

    .line 389
    .line 390
    iget-object v1, p1, Lu3/a;->m:Ljava/lang/Object;

    .line 391
    .line 392
    iget-object p1, p1, Lu3/a;->k:Ljava/lang/String;

    .line 393
    .line 394
    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 399
    .line 400
    .line 401
    move-result-object p1

    .line 402
    goto :goto_6

    .line 403
    :cond_8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 416
    .line 417
    .line 418
    move-result-object v2

    .line 419
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object p1

    .line 423
    invoke-static {v7, v2, v6, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object p1

    .line 427
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object p1

    .line 431
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 432
    .line 433
    .line 434
    move-result-object p1

    .line 435
    :goto_6
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 436
    .line 437
    .line 438
    return-void

    .line 439
    :pswitch_b
    invoke-static {p1, v10}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    check-cast p1, Ljava/util/List;

    .line 443
    .line 444
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    invoke-static {v0, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    check-cast v0, Landroid/view/View;

    .line 452
    .line 453
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object p1

    .line 457
    invoke-static {p1, v2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    check-cast p1, Ljava/lang/Boolean;

    .line 461
    .line 462
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 463
    .line 464
    .line 465
    move-result p1

    .line 466
    :try_start_3
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 467
    .line 468
    .line 469
    invoke-virtual {v0, p1}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 470
    .line 471
    .line 472
    invoke-static {v4}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 473
    .line 474
    .line 475
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 476
    goto :goto_7

    .line 477
    :catchall_3
    move-exception p1

    .line 478
    instance-of v0, p1, Lu3/a;

    .line 479
    .line 480
    if-eqz v0, :cond_9

    .line 481
    .line 482
    check-cast p1, Lu3/a;

    .line 483
    .line 484
    iget-object v0, p1, Lu3/a;->l:Ljava/lang/String;

    .line 485
    .line 486
    iget-object v1, p1, Lu3/a;->m:Ljava/lang/Object;

    .line 487
    .line 488
    iget-object p1, p1, Lu3/a;->k:Ljava/lang/String;

    .line 489
    .line 490
    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object p1

    .line 494
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 495
    .line 496
    .line 497
    move-result-object p1

    .line 498
    goto :goto_7

    .line 499
    :cond_9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v1

    .line 511
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 512
    .line 513
    .line 514
    move-result-object v2

    .line 515
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object p1

    .line 519
    invoke-static {v7, v2, v6, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object p1

    .line 523
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object p1

    .line 527
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 528
    .line 529
    .line 530
    move-result-object p1

    .line 531
    :goto_7
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    return-void

    .line 535
    :pswitch_c
    invoke-static {p1, v10}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 536
    .line 537
    .line 538
    check-cast p1, Ljava/util/List;

    .line 539
    .line 540
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object p1

    .line 544
    invoke-static {p1, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    check-cast p1, Landroid/view/View;

    .line 548
    .line 549
    :try_start_4
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 550
    .line 551
    .line 552
    new-instance v0, Lu3/P;

    .line 553
    .line 554
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    .line 555
    .line 556
    .line 557
    move-result v1

    .line 558
    int-to-long v1, v1

    .line 559
    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    .line 560
    .line 561
    .line 562
    move-result p1

    .line 563
    int-to-long v3, p1

    .line 564
    invoke-direct {v0, v1, v2, v3, v4}, Lu3/P;-><init>(JJ)V

    .line 565
    .line 566
    .line 567
    invoke-static {v0}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 568
    .line 569
    .line 570
    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 571
    goto :goto_8

    .line 572
    :catchall_4
    move-exception p1

    .line 573
    instance-of v0, p1, Lu3/a;

    .line 574
    .line 575
    if-eqz v0, :cond_a

    .line 576
    .line 577
    check-cast p1, Lu3/a;

    .line 578
    .line 579
    iget-object v0, p1, Lu3/a;->l:Ljava/lang/String;

    .line 580
    .line 581
    iget-object v1, p1, Lu3/a;->m:Ljava/lang/Object;

    .line 582
    .line 583
    iget-object p1, p1, Lu3/a;->k:Ljava/lang/String;

    .line 584
    .line 585
    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object p1

    .line 589
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 590
    .line 591
    .line 592
    move-result-object p1

    .line 593
    goto :goto_8

    .line 594
    :cond_a
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v0

    .line 602
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 603
    .line 604
    .line 605
    move-result-object v1

    .line 606
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 607
    .line 608
    .line 609
    move-result-object v2

    .line 610
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object p1

    .line 614
    invoke-static {v7, v2, v6, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object p1

    .line 618
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 619
    .line 620
    .line 621
    move-result-object p1

    .line 622
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 623
    .line 624
    .line 625
    move-result-object p1

    .line 626
    :goto_8
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 627
    .line 628
    .line 629
    return-void

    .line 630
    :pswitch_d
    invoke-static {p1, v10}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 631
    .line 632
    .line 633
    check-cast p1, Ljava/util/List;

    .line 634
    .line 635
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    invoke-static {v0, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    check-cast v0, Landroid/view/View;

    .line 643
    .line 644
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v2

    .line 648
    invoke-static {v2, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 649
    .line 650
    .line 651
    check-cast v2, Ljava/lang/Long;

    .line 652
    .line 653
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 654
    .line 655
    .line 656
    move-result-wide v8

    .line 657
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 658
    .line 659
    .line 660
    move-result-object p1

    .line 661
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 662
    .line 663
    .line 664
    check-cast p1, Ljava/lang/Long;

    .line 665
    .line 666
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 667
    .line 668
    .line 669
    move-result-wide v1

    .line 670
    :try_start_5
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 671
    .line 672
    .line 673
    long-to-int p1, v8

    .line 674
    long-to-int v1, v1

    .line 675
    invoke-virtual {v0, p1, v1}, Landroid/view/View;->scrollBy(II)V

    .line 676
    .line 677
    .line 678
    invoke-static {v4}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 679
    .line 680
    .line 681
    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 682
    goto :goto_9

    .line 683
    :catchall_5
    move-exception p1

    .line 684
    instance-of v0, p1, Lu3/a;

    .line 685
    .line 686
    if-eqz v0, :cond_b

    .line 687
    .line 688
    check-cast p1, Lu3/a;

    .line 689
    .line 690
    iget-object v0, p1, Lu3/a;->l:Ljava/lang/String;

    .line 691
    .line 692
    iget-object v1, p1, Lu3/a;->m:Ljava/lang/Object;

    .line 693
    .line 694
    iget-object p1, p1, Lu3/a;->k:Ljava/lang/String;

    .line 695
    .line 696
    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    .line 697
    .line 698
    .line 699
    move-result-object p1

    .line 700
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 701
    .line 702
    .line 703
    move-result-object p1

    .line 704
    goto :goto_9

    .line 705
    :cond_b
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 706
    .line 707
    .line 708
    move-result-object v0

    .line 709
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 710
    .line 711
    .line 712
    move-result-object v0

    .line 713
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    move-result-object v1

    .line 717
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 718
    .line 719
    .line 720
    move-result-object v2

    .line 721
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 722
    .line 723
    .line 724
    move-result-object p1

    .line 725
    invoke-static {v7, v2, v6, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    move-result-object p1

    .line 729
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object p1

    .line 733
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 734
    .line 735
    .line 736
    move-result-object p1

    .line 737
    :goto_9
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 738
    .line 739
    .line 740
    return-void

    .line 741
    :pswitch_e
    invoke-static {p1, v10}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 742
    .line 743
    .line 744
    check-cast p1, Ljava/util/List;

    .line 745
    .line 746
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 747
    .line 748
    .line 749
    move-result-object v0

    .line 750
    invoke-static {v0, v8}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 751
    .line 752
    .line 753
    check-cast v0, Landroid/view/View;

    .line 754
    .line 755
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 756
    .line 757
    .line 758
    move-result-object v2

    .line 759
    invoke-static {v2, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    check-cast v2, Ljava/lang/Long;

    .line 763
    .line 764
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 765
    .line 766
    .line 767
    move-result-wide v8

    .line 768
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 769
    .line 770
    .line 771
    move-result-object p1

    .line 772
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 773
    .line 774
    .line 775
    check-cast p1, Ljava/lang/Long;

    .line 776
    .line 777
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 778
    .line 779
    .line 780
    move-result-wide v1

    .line 781
    :try_start_6
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 782
    .line 783
    .line 784
    long-to-int p1, v8

    .line 785
    long-to-int v1, v1

    .line 786
    invoke-virtual {v0, p1, v1}, Landroid/view/View;->scrollTo(II)V

    .line 787
    .line 788
    .line 789
    invoke-static {v4}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 790
    .line 791
    .line 792
    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 793
    goto :goto_a

    .line 794
    :catchall_6
    move-exception p1

    .line 795
    instance-of v0, p1, Lu3/a;

    .line 796
    .line 797
    if-eqz v0, :cond_c

    .line 798
    .line 799
    check-cast p1, Lu3/a;

    .line 800
    .line 801
    iget-object v0, p1, Lu3/a;->l:Ljava/lang/String;

    .line 802
    .line 803
    iget-object v1, p1, Lu3/a;->m:Ljava/lang/Object;

    .line 804
    .line 805
    iget-object p1, p1, Lu3/a;->k:Ljava/lang/String;

    .line 806
    .line 807
    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    .line 808
    .line 809
    .line 810
    move-result-object p1

    .line 811
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 812
    .line 813
    .line 814
    move-result-object p1

    .line 815
    goto :goto_a

    .line 816
    :cond_c
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 817
    .line 818
    .line 819
    move-result-object v0

    .line 820
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 821
    .line 822
    .line 823
    move-result-object v0

    .line 824
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 825
    .line 826
    .line 827
    move-result-object v1

    .line 828
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 829
    .line 830
    .line 831
    move-result-object v2

    .line 832
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 833
    .line 834
    .line 835
    move-result-object p1

    .line 836
    invoke-static {v7, v2, v6, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 837
    .line 838
    .line 839
    move-result-object p1

    .line 840
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 841
    .line 842
    .line 843
    move-result-object p1

    .line 844
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 845
    .line 846
    .line 847
    move-result-object p1

    .line 848
    :goto_a
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 849
    .line 850
    .line 851
    return-void

    .line 852
    nop

    .line 853
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
    .end packed-switch

    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    :pswitch_data_1
    .packed-switch 0x0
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
