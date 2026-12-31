.class public final synthetic Lio/sentry/android/ndk/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lio/sentry/android/ndk/a;->k:I

    iput-object p2, p0, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    iput-object p3, p0, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lio/sentry/android/ndk/a;->k:I

    iput-object p1, p0, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    iput-object p2, p0, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lio/sentry/android/ndk/a;->k:I

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Ld0/o;

    .line 14
    .line 15
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Lb0/c;

    .line 18
    .line 19
    monitor-enter v2

    .line 20
    monitor-exit v2

    .line 21
    iget-object v0, v0, Ld0/o;->b:Lb0/z;

    .line 22
    .line 23
    sget-object v3, LX/G;->a:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 26
    .line 27
    iget-object v3, v0, Lb0/E;->t:Lc0/f;

    .line 28
    .line 29
    iget-object v5, v3, Lc0/f;->d:Lc0/e;

    .line 30
    .line 31
    iget-object v5, v5, Lc0/e;->e:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v5, Lr0/B;

    .line 34
    .line 35
    invoke-virtual {v3, v5}, Lc0/f;->I(Lr0/B;)Lc0/a;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    new-instance v6, LE0/a;

    .line 40
    .line 41
    const/16 v7, 0x11

    .line 42
    .line 43
    invoke-direct {v6, v5, v2, v7}, LE0/a;-><init>(Lc0/a;Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    const/16 v2, 0x3fc

    .line 47
    .line 48
    invoke-virtual {v3, v5, v2, v6}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 49
    .line 50
    .line 51
    iput-object v4, v0, Lb0/E;->S:LU/p;

    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_0
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Ld0/o;

    .line 57
    .line 58
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v2, LU/p;

    .line 61
    .line 62
    iget-object v0, v0, Ld0/o;->b:Lb0/z;

    .line 63
    .line 64
    sget-object v3, LX/G;->a:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 67
    .line 68
    iput-object v2, v0, Lb0/E;->S:LU/p;

    .line 69
    .line 70
    iget-object v0, v0, Lb0/E;->t:Lc0/f;

    .line 71
    .line 72
    invoke-virtual {v0}, Lc0/f;->K()Lc0/a;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    new-instance v3, Lc0/c;

    .line 77
    .line 78
    const/16 v4, 0x17

    .line 79
    .line 80
    invoke-direct {v3, v4}, Lc0/c;-><init>(I)V

    .line 81
    .line 82
    .line 83
    const/16 v4, 0x3f9

    .line 84
    .line 85
    invoke-virtual {v0, v2, v4, v3}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :pswitch_1
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, Ld0/o;

    .line 92
    .line 93
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v2, LU/e0;

    .line 96
    .line 97
    iget-object v0, v0, Ld0/o;->b:Lb0/z;

    .line 98
    .line 99
    sget-object v3, LX/G;->a:Ljava/lang/String;

    .line 100
    .line 101
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 102
    .line 103
    iput-object v2, v0, Lb0/E;->g0:LU/e0;

    .line 104
    .line 105
    iget-object v0, v0, Lb0/E;->n:LX/n;

    .line 106
    .line 107
    new-instance v3, Lb0/x;

    .line 108
    .line 109
    invoke-direct {v3, v2}, Lb0/x;-><init>(LU/e0;)V

    .line 110
    .line 111
    .line 112
    const/16 v2, 0x19

    .line 113
    .line 114
    invoke-virtual {v0, v2, v3}, LX/n;->e(ILX/k;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :pswitch_2
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, Ld0/o;

    .line 121
    .line 122
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v2, Lb0/b;

    .line 125
    .line 126
    iget-object v0, v0, Ld0/o;->b:Lb0/z;

    .line 127
    .line 128
    sget-object v3, LX/G;->a:Ljava/lang/String;

    .line 129
    .line 130
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 131
    .line 132
    iget-object v0, v0, Lb0/E;->H:LT2/d;

    .line 133
    .line 134
    invoke-static {v0, v2}, LT2/d;->d(LT2/d;Lb0/b;)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :pswitch_3
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v0, Ln0/n;

    .line 141
    .line 142
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v2, LU/e0;

    .line 145
    .line 146
    iget-object v0, v0, Ln0/n;->l:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v0, Lx0/c;

    .line 149
    .line 150
    iget-object v0, v0, Lx0/c;->h:Lx0/C;

    .line 151
    .line 152
    invoke-interface {v0, v2}, Lx0/C;->a(LU/e0;)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :pswitch_4
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast v0, LT0/g;

    .line 159
    .line 160
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast v2, Landroid/graphics/Typeface;

    .line 163
    .line 164
    invoke-virtual {v0, v2}, LT0/g;->d(Landroid/graphics/Typeface;)V

    .line 165
    .line 166
    .line 167
    return-void

    .line 168
    :pswitch_5
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v0, Lu3/p;

    .line 171
    .line 172
    iget-object v3, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v3, Ljava/lang/String;

    .line 175
    .line 176
    iget-object v5, v0, Lu3/p;->b:Lu3/i;

    .line 177
    .line 178
    new-instance v6, LL2/j0;

    .line 179
    .line 180
    invoke-direct {v6, v2}, LL2/j0;-><init>(I)V

    .line 181
    .line 182
    .line 183
    const-string v2, "messageArg"

    .line 184
    .line 185
    invoke-static {v3, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    iget-object v2, v5, Lu3/i;->a:LQ2/b;

    .line 189
    .line 190
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 191
    .line 192
    .line 193
    iget-object v5, v2, LQ2/b;->m:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast v5, Lu3/c;

    .line 196
    .line 197
    invoke-virtual {v5, v0}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    if-nez v5, :cond_0

    .line 202
    .line 203
    const-string v0, "missing-instance-error"

    .line 204
    .line 205
    const-string v2, "Callback to `JavaScriptChannel.postMessage` failed because native instance was not in the instance manager."

    .line 206
    .line 207
    const-string v3, ""

    .line 208
    .line 209
    invoke-static {v0, v2, v3}, Lq/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    goto :goto_0

    .line 213
    :cond_0
    iget-object v5, v2, LQ2/b;->l:Ljava/lang/Object;

    .line 214
    .line 215
    check-cast v5, Lh3/f;

    .line 216
    .line 217
    invoke-virtual {v2}, LQ2/b;->b()Lh3/l;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    const-string v7, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage"

    .line 222
    .line 223
    new-instance v8, LB2/b;

    .line 224
    .line 225
    invoke-direct {v8, v5, v7, v2, v4}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 226
    .line 227
    .line 228
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    new-instance v2, Lr0/Y;

    .line 237
    .line 238
    const/16 v3, 0x9

    .line 239
    .line 240
    invoke-direct {v2, v3, v6}, Lr0/Y;-><init>(ILjava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v8, v0, v2}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 244
    .line 245
    .line 246
    :goto_0
    return-void

    .line 247
    :pswitch_6
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 248
    .line 249
    check-cast v0, Lr0/U;

    .line 250
    .line 251
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v2, Lz0/y;

    .line 254
    .line 255
    invoke-virtual {v0, v2}, Lr0/U;->E(Lz0/y;)V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :pswitch_7
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 260
    .line 261
    check-cast v0, LX/g;

    .line 262
    .line 263
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 264
    .line 265
    invoke-interface {v0, v2}, LX/g;->accept(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    return-void

    .line 269
    :pswitch_8
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 270
    .line 271
    check-cast v0, Ln0/y;

    .line 272
    .line 273
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast v2, [B

    .line 276
    .line 277
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    :try_start_0
    iget-object v0, v0, Ln0/y;->k:Ljava/io/OutputStream;

    .line 281
    .line 282
    invoke-virtual {v0, v2}, Ljava/io/OutputStream;->write([B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 283
    .line 284
    .line 285
    :catch_0
    return-void

    .line 286
    :pswitch_9
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 287
    .line 288
    check-cast v0, Ld2/j;

    .line 289
    .line 290
    iget-object v5, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast v5, Lv2/I;

    .line 293
    .line 294
    const-string v6, "application/sdp"

    .line 295
    .line 296
    const-string v7, "Accept"

    .line 297
    .line 298
    const-string v8, "CSeq"

    .line 299
    .line 300
    const-string v9, ""

    .line 301
    .line 302
    iget-object v10, v0, Ld2/j;->m:Ljava/lang/Object;

    .line 303
    .line 304
    check-cast v10, Ln0/m;

    .line 305
    .line 306
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 307
    .line 308
    .line 309
    iget-object v11, v10, Ln0/m;->q:Lc0/k;

    .line 310
    .line 311
    iget-object v12, v10, Ln0/m;->p:Landroid/util/SparseArray;

    .line 312
    .line 313
    sget-object v13, Ln0/A;->b:Ljava/util/regex/Pattern;

    .line 314
    .line 315
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v14

    .line 319
    check-cast v14, Ljava/lang/CharSequence;

    .line 320
    .line 321
    invoke-virtual {v13, v14}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 322
    .line 323
    .line 324
    move-result-object v14

    .line 325
    invoke-virtual {v14}, Ljava/util/regex/Matcher;->matches()Z

    .line 326
    .line 327
    .line 328
    move-result v14

    .line 329
    const/16 v4, 0x10

    .line 330
    .line 331
    const/4 v15, 0x1

    .line 332
    if-eqz v14, :cond_1a

    .line 333
    .line 334
    const-string v14, "Transport"

    .line 335
    .line 336
    const-string v2, " "

    .line 337
    .line 338
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v16

    .line 342
    move-object/from16 v3, v16

    .line 343
    .line 344
    check-cast v3, Ljava/lang/CharSequence;

    .line 345
    .line 346
    invoke-virtual {v13, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->matches()Z

    .line 351
    .line 352
    .line 353
    move-result v13

    .line 354
    invoke-static {v13}, La/a;->i(Z)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v3, v15}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 362
    .line 363
    .line 364
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 365
    .line 366
    .line 367
    move-result v3

    .line 368
    invoke-virtual {v5, v9}, Lv2/I;->indexOf(Ljava/lang/Object;)I

    .line 369
    .line 370
    .line 371
    move-result v9

    .line 372
    if-lez v9, :cond_1

    .line 373
    .line 374
    move v13, v15

    .line 375
    goto :goto_1

    .line 376
    :cond_1
    const/4 v13, 0x0

    .line 377
    :goto_1
    invoke-static {v13}, La/a;->i(Z)V

    .line 378
    .line 379
    .line 380
    invoke-interface {v5, v15, v9}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 381
    .line 382
    .line 383
    move-result-object v13

    .line 384
    move/from16 v18, v15

    .line 385
    .line 386
    new-instance v15, Lg3/n;

    .line 387
    .line 388
    invoke-direct {v15, v4}, Lg3/n;-><init>(I)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v15, v13}, Lg3/n;->t(Ljava/util/List;)V

    .line 392
    .line 393
    .line 394
    new-instance v4, Ln0/o;

    .line 395
    .line 396
    invoke-direct {v4, v15}, Ln0/o;-><init>(Lg3/n;)V

    .line 397
    .line 398
    .line 399
    sget-object v13, Ln0/A;->h:Ljava/lang/String;

    .line 400
    .line 401
    new-instance v15, LY/a;

    .line 402
    .line 403
    invoke-direct {v15, v13}, LY/a;-><init>(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    add-int/lit8 v9, v9, 0x1

    .line 407
    .line 408
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 409
    .line 410
    .line 411
    move-result v13

    .line 412
    invoke-interface {v5, v9, v13}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 413
    .line 414
    .line 415
    move-result-object v5

    .line 416
    invoke-virtual {v15, v5}, LY/a;->b(Ljava/util/List;)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v5

    .line 420
    invoke-virtual {v4, v8}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v8

    .line 424
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 425
    .line 426
    .line 427
    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 428
    .line 429
    .line 430
    move-result v8

    .line 431
    iget-object v9, v10, Ln0/m;->k:Le0/g;

    .line 432
    .line 433
    invoke-virtual {v12, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v13

    .line 437
    check-cast v13, Ln0/B;

    .line 438
    .line 439
    if-nez v13, :cond_2

    .line 440
    .line 441
    goto/16 :goto_11

    .line 442
    .line 443
    :cond_2
    invoke-virtual {v12, v8}, Landroid/util/SparseArray;->remove(I)V

    .line 444
    .line 445
    .line 446
    iget v8, v13, Ln0/B;->b:I

    .line 447
    .line 448
    const/4 v12, -0x1

    .line 449
    const/16 v15, 0xc8

    .line 450
    .line 451
    if-eq v3, v15, :cond_e

    .line 452
    .line 453
    const/16 v15, 0x191

    .line 454
    .line 455
    if-eq v3, v15, :cond_9

    .line 456
    .line 457
    const/16 v0, 0x1cd

    .line 458
    .line 459
    if-eq v3, v0, :cond_7

    .line 460
    .line 461
    const/16 v0, 0x12d

    .line 462
    .line 463
    if-eq v3, v0, :cond_3

    .line 464
    .line 465
    const/16 v0, 0x12e

    .line 466
    .line 467
    if-eq v3, v0, :cond_3

    .line 468
    .line 469
    :try_start_1
    new-instance v0, LG3/c;

    .line 470
    .line 471
    new-instance v4, Ljava/lang/StringBuilder;

    .line 472
    .line 473
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 474
    .line 475
    .line 476
    invoke-static {v8}, Ln0/A;->g(I)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v5

    .line 480
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 481
    .line 482
    .line 483
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 484
    .line 485
    .line 486
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 487
    .line 488
    .line 489
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    invoke-static {v10, v0}, Ln0/m;->a(Ln0/m;LG3/c;)V

    .line 497
    .line 498
    .line 499
    goto/16 :goto_11

    .line 500
    .line 501
    :catch_1
    move-exception v0

    .line 502
    goto/16 :goto_c

    .line 503
    .line 504
    :catch_2
    move-exception v0

    .line 505
    goto/16 :goto_c

    .line 506
    .line 507
    :cond_3
    iget v0, v10, Ln0/m;->y:I

    .line 508
    .line 509
    if-eq v0, v12, :cond_4

    .line 510
    .line 511
    const/4 v0, 0x0

    .line 512
    iput v0, v10, Ln0/m;->y:I

    .line 513
    .line 514
    :cond_4
    const-string v0, "Location"

    .line 515
    .line 516
    invoke-virtual {v4, v0}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    if-nez v0, :cond_5

    .line 521
    .line 522
    const-string v0, "Redirection without new location."

    .line 523
    .line 524
    const/4 v2, 0x0

    .line 525
    invoke-virtual {v9, v0, v2}, Le0/g;->h(Ljava/lang/String;Ljava/io/IOException;)V

    .line 526
    .line 527
    .line 528
    goto/16 :goto_11

    .line 529
    .line 530
    :cond_5
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    iput-object v0, v10, Ln0/m;->r:Landroid/net/Uri;

    .line 535
    .line 536
    invoke-static {v0}, Ln0/A;->d(Landroid/net/Uri;)LL1/a;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    if-eqz v0, :cond_6

    .line 541
    .line 542
    iput-object v0, v10, Ln0/m;->t:LL1/a;

    .line 543
    .line 544
    :cond_6
    iget-object v0, v10, Ln0/m;->r:Landroid/net/Uri;

    .line 545
    .line 546
    iget-object v2, v10, Ln0/m;->u:Ljava/lang/String;

    .line 547
    .line 548
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 549
    .line 550
    .line 551
    filled-new-array {v7, v6}, [Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v3

    .line 555
    move/from16 v4, v18

    .line 556
    .line 557
    const/4 v5, 0x0

    .line 558
    invoke-static {v4, v3, v5}, Lv2/f0;->b(I[Ljava/lang/Object;Lc0/k;)Lv2/f0;

    .line 559
    .line 560
    .line 561
    move-result-object v3

    .line 562
    const/4 v4, 0x2

    .line 563
    invoke-virtual {v11, v4, v2, v3, v0}, Lc0/k;->e(ILjava/lang/String;Ljava/util/Map;Landroid/net/Uri;)Ln0/B;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    invoke-virtual {v11, v0}, Lc0/k;->j(Ln0/B;)V

    .line 568
    .line 569
    .line 570
    goto/16 :goto_11

    .line 571
    .line 572
    :cond_7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 573
    .line 574
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 575
    .line 576
    .line 577
    invoke-static {v8}, Ln0/A;->g(I)Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v4

    .line 581
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 582
    .line 583
    .line 584
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 585
    .line 586
    .line 587
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    iget-object v2, v13, Ln0/B;->c:Ln0/o;

    .line 595
    .line 596
    invoke-virtual {v2, v14}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v2

    .line 600
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 601
    .line 602
    .line 603
    const/16 v3, 0xa

    .line 604
    .line 605
    if-ne v8, v3, :cond_8

    .line 606
    .line 607
    const-string v3, "TCP"

    .line 608
    .line 609
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 610
    .line 611
    .line 612
    move-result v2

    .line 613
    if-nez v2, :cond_8

    .line 614
    .line 615
    new-instance v2, Ln0/u;

    .line 616
    .line 617
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    goto :goto_2

    .line 621
    :cond_8
    new-instance v2, LG3/c;

    .line 622
    .line 623
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    :goto_2
    invoke-static {v10, v2}, Ln0/m;->a(Ln0/m;LG3/c;)V

    .line 627
    .line 628
    .line 629
    goto/16 :goto_11

    .line 630
    .line 631
    :cond_9
    iget-object v0, v10, Ln0/m;->t:LL1/a;

    .line 632
    .line 633
    if-eqz v0, :cond_d

    .line 634
    .line 635
    iget-boolean v0, v10, Ln0/m;->A:Z

    .line 636
    .line 637
    if-nez v0, :cond_d

    .line 638
    .line 639
    const-string v0, "WWW-Authenticate"

    .line 640
    .line 641
    iget-object v2, v4, Ln0/o;->a:Lv2/J;

    .line 642
    .line 643
    invoke-static {v0}, Ln0/o;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v0

    .line 647
    invoke-virtual {v2, v0}, Lv2/J;->g(Ljava/lang/Object;)Lv2/I;

    .line 648
    .line 649
    .line 650
    move-result-object v0

    .line 651
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 652
    .line 653
    .line 654
    move-result v2

    .line 655
    if-nez v2, :cond_c

    .line 656
    .line 657
    const/4 v3, 0x0

    .line 658
    :goto_3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 659
    .line 660
    .line 661
    move-result v2

    .line 662
    if-ge v3, v2, :cond_b

    .line 663
    .line 664
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 665
    .line 666
    .line 667
    move-result-object v2

    .line 668
    check-cast v2, Ljava/lang/String;

    .line 669
    .line 670
    invoke-static {v2}, Ln0/A;->e(Ljava/lang/String;)Lb0/f0;

    .line 671
    .line 672
    .line 673
    move-result-object v2

    .line 674
    iput-object v2, v10, Ln0/m;->x:Lb0/f0;

    .line 675
    .line 676
    iget v2, v2, Lb0/f0;->a:I

    .line 677
    .line 678
    const/4 v4, 0x2

    .line 679
    if-ne v2, v4, :cond_a

    .line 680
    .line 681
    goto :goto_4

    .line 682
    :cond_a
    add-int/lit8 v3, v3, 0x1

    .line 683
    .line 684
    goto :goto_3

    .line 685
    :cond_b
    :goto_4
    invoke-virtual {v11}, Lc0/k;->i()V

    .line 686
    .line 687
    .line 688
    const/4 v4, 0x1

    .line 689
    iput-boolean v4, v10, Ln0/m;->A:Z

    .line 690
    .line 691
    goto/16 :goto_11

    .line 692
    .line 693
    :cond_c
    const-string v0, "Missing WWW-Authenticate header in a 401 response."

    .line 694
    .line 695
    const/4 v2, 0x0

    .line 696
    invoke-static {v0, v2}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 697
    .line 698
    .line 699
    move-result-object v0

    .line 700
    throw v0

    .line 701
    :cond_d
    new-instance v0, LG3/c;

    .line 702
    .line 703
    new-instance v4, Ljava/lang/StringBuilder;

    .line 704
    .line 705
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 706
    .line 707
    .line 708
    invoke-static {v8}, Ln0/A;->g(I)Ljava/lang/String;

    .line 709
    .line 710
    .line 711
    move-result-object v5

    .line 712
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 713
    .line 714
    .line 715
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 716
    .line 717
    .line 718
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 719
    .line 720
    .line 721
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 722
    .line 723
    .line 724
    move-result-object v2

    .line 725
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 726
    .line 727
    .line 728
    invoke-static {v10, v0}, Ln0/m;->a(Ln0/m;LG3/c;)V

    .line 729
    .line 730
    .line 731
    goto/16 :goto_11

    .line 732
    .line 733
    :cond_e
    packed-switch v8, :pswitch_data_1

    .line 734
    .line 735
    .line 736
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 737
    .line 738
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 739
    .line 740
    .line 741
    throw v0

    .line 742
    :pswitch_a
    const-string v0, "Session"

    .line 743
    .line 744
    invoke-virtual {v4, v0}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 745
    .line 746
    .line 747
    move-result-object v0

    .line 748
    invoke-virtual {v4, v14}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 749
    .line 750
    .line 751
    move-result-object v2

    .line 752
    if-eqz v0, :cond_10

    .line 753
    .line 754
    if-eqz v2, :cond_10

    .line 755
    .line 756
    invoke-static {v0}, Ln0/A;->c(Ljava/lang/String;)LH0/c;

    .line 757
    .line 758
    .line 759
    move-result-object v0

    .line 760
    iget v2, v10, Ln0/m;->y:I

    .line 761
    .line 762
    if-eq v2, v12, :cond_f

    .line 763
    .line 764
    const/4 v3, 0x1

    .line 765
    goto :goto_5

    .line 766
    :cond_f
    const/4 v3, 0x0

    .line 767
    :goto_5
    invoke-static {v3}, La/a;->u(Z)V

    .line 768
    .line 769
    .line 770
    const/4 v4, 0x1

    .line 771
    iput v4, v10, Ln0/m;->y:I

    .line 772
    .line 773
    iget-object v2, v0, LH0/c;->m:Ljava/lang/Object;

    .line 774
    .line 775
    check-cast v2, Ljava/lang/String;

    .line 776
    .line 777
    iput-object v2, v10, Ln0/m;->u:Ljava/lang/String;

    .line 778
    .line 779
    iget-wide v2, v0, LH0/c;->l:J

    .line 780
    .line 781
    iput-wide v2, v10, Ln0/m;->v:J

    .line 782
    .line 783
    invoke-virtual {v10}, Ln0/m;->b()V

    .line 784
    .line 785
    .line 786
    goto/16 :goto_11

    .line 787
    .line 788
    :cond_10
    const-string v0, "Missing mandatory session or transport header"

    .line 789
    .line 790
    const/4 v2, 0x0

    .line 791
    invoke-static {v0, v2}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 792
    .line 793
    .line 794
    move-result-object v0

    .line 795
    throw v0

    .line 796
    :pswitch_b
    const-string v0, "Range"

    .line 797
    .line 798
    invoke-virtual {v4, v0}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 799
    .line 800
    .line 801
    move-result-object v0

    .line 802
    if-nez v0, :cond_11

    .line 803
    .line 804
    sget-object v0, Ln0/C;->c:Ln0/C;

    .line 805
    .line 806
    goto :goto_6

    .line 807
    :cond_11
    invoke-static {v0}, Ln0/C;->a(Ljava/lang/String;)Ln0/C;

    .line 808
    .line 809
    .line 810
    move-result-object v0
    :try_end_1
    .catch LU/H; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 811
    :goto_6
    :try_start_2
    const-string v2, "RTP-Info"

    .line 812
    .line 813
    invoke-virtual {v4, v2}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 814
    .line 815
    .line 816
    move-result-object v2

    .line 817
    if-nez v2, :cond_12

    .line 818
    .line 819
    sget-object v2, Lv2/I;->l:Lv2/G;

    .line 820
    .line 821
    sget-object v2, Lv2/a0;->o:Lv2/a0;

    .line 822
    .line 823
    goto :goto_7

    .line 824
    :cond_12
    iget-object v3, v10, Ln0/m;->r:Landroid/net/Uri;

    .line 825
    .line 826
    invoke-static {v3, v2}, Ln0/D;->a(Landroid/net/Uri;Ljava/lang/String;)Lv2/a0;

    .line 827
    .line 828
    .line 829
    move-result-object v2
    :try_end_2
    .catch LU/H; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_1

    .line 830
    goto :goto_7

    .line 831
    :catch_3
    :try_start_3
    sget-object v2, Lv2/I;->l:Lv2/G;

    .line 832
    .line 833
    sget-object v2, Lv2/a0;->o:Lv2/a0;

    .line 834
    .line 835
    :goto_7
    invoke-static {v2}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    .line 836
    .line 837
    .line 838
    move-result-object v2

    .line 839
    iget v3, v10, Ln0/m;->y:I

    .line 840
    .line 841
    const/4 v4, 0x1

    .line 842
    if-eq v3, v4, :cond_14

    .line 843
    .line 844
    const/4 v4, 0x2

    .line 845
    if-ne v3, v4, :cond_13

    .line 846
    .line 847
    goto :goto_8

    .line 848
    :cond_13
    const/4 v3, 0x0

    .line 849
    goto :goto_9

    .line 850
    :cond_14
    const/4 v4, 0x2

    .line 851
    :goto_8
    const/4 v3, 0x1

    .line 852
    :goto_9
    invoke-static {v3}, La/a;->u(Z)V

    .line 853
    .line 854
    .line 855
    iput v4, v10, Ln0/m;->y:I

    .line 856
    .line 857
    iget-object v3, v10, Ln0/m;->w:Ln0/l;

    .line 858
    .line 859
    if-nez v3, :cond_16

    .line 860
    .line 861
    new-instance v3, Ln0/l;

    .line 862
    .line 863
    iget-wide v4, v10, Ln0/m;->v:J

    .line 864
    .line 865
    const-wide/16 v6, 0x2

    .line 866
    .line 867
    div-long/2addr v4, v6

    .line 868
    invoke-direct {v3, v10, v4, v5}, Ln0/l;-><init>(Ln0/m;J)V

    .line 869
    .line 870
    .line 871
    iput-object v3, v10, Ln0/m;->w:Ln0/l;

    .line 872
    .line 873
    iget-boolean v6, v3, Ln0/l;->m:Z

    .line 874
    .line 875
    if-eqz v6, :cond_15

    .line 876
    .line 877
    goto :goto_a

    .line 878
    :cond_15
    const/4 v6, 0x1

    .line 879
    iput-boolean v6, v3, Ln0/l;->m:Z

    .line 880
    .line 881
    iget-object v6, v3, Ln0/l;->k:Landroid/os/Handler;

    .line 882
    .line 883
    invoke-virtual {v6, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 884
    .line 885
    .line 886
    :cond_16
    :goto_a
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    iput-wide v3, v10, Ln0/m;->C:J

    .line 892
    .line 893
    iget-object v3, v10, Ln0/m;->l:Le0/g;

    .line 894
    .line 895
    iget-wide v4, v0, Ln0/C;->a:J

    .line 896
    .line 897
    invoke-static {v4, v5}, LX/G;->M(J)J

    .line 898
    .line 899
    .line 900
    move-result-wide v4

    .line 901
    invoke-virtual {v3, v4, v5, v2}, Le0/g;->f(JLv2/I;)V

    .line 902
    .line 903
    .line 904
    goto/16 :goto_11

    .line 905
    .line 906
    :pswitch_c
    invoke-virtual {v0}, Ld2/j;->j0()V

    .line 907
    .line 908
    .line 909
    goto/16 :goto_11

    .line 910
    .line 911
    :pswitch_d
    const-string v0, "Public"

    .line 912
    .line 913
    invoke-virtual {v4, v0}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 914
    .line 915
    .line 916
    move-result-object v0

    .line 917
    invoke-static {v0}, Ln0/A;->b(Ljava/lang/String;)Lv2/a0;

    .line 918
    .line 919
    .line 920
    move-result-object v0

    .line 921
    invoke-static {v0}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    .line 922
    .line 923
    .line 924
    move-result-object v0

    .line 925
    iget-object v2, v10, Ln0/m;->w:Ln0/l;

    .line 926
    .line 927
    if-eqz v2, :cond_17

    .line 928
    .line 929
    goto/16 :goto_11

    .line 930
    .line 931
    :cond_17
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 932
    .line 933
    .line 934
    move-result v2

    .line 935
    if-nez v2, :cond_19

    .line 936
    .line 937
    const/16 v17, 0x2

    .line 938
    .line 939
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 940
    .line 941
    .line 942
    move-result-object v2

    .line 943
    invoke-virtual {v0, v2}, Lv2/I;->contains(Ljava/lang/Object;)Z

    .line 944
    .line 945
    .line 946
    move-result v0

    .line 947
    if-eqz v0, :cond_18

    .line 948
    .line 949
    goto :goto_b

    .line 950
    :cond_18
    const-string v0, "DESCRIBE not supported."

    .line 951
    .line 952
    const/4 v2, 0x0

    .line 953
    invoke-virtual {v9, v0, v2}, Le0/g;->h(Ljava/lang/String;Ljava/io/IOException;)V

    .line 954
    .line 955
    .line 956
    goto/16 :goto_11

    .line 957
    .line 958
    :cond_19
    :goto_b
    iget-object v0, v10, Ln0/m;->r:Landroid/net/Uri;

    .line 959
    .line 960
    iget-object v2, v10, Ln0/m;->u:Ljava/lang/String;

    .line 961
    .line 962
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 963
    .line 964
    .line 965
    filled-new-array {v7, v6}, [Ljava/lang/Object;

    .line 966
    .line 967
    .line 968
    move-result-object v3

    .line 969
    const/4 v4, 0x1

    .line 970
    const/4 v5, 0x0

    .line 971
    invoke-static {v4, v3, v5}, Lv2/f0;->b(I[Ljava/lang/Object;Lc0/k;)Lv2/f0;

    .line 972
    .line 973
    .line 974
    move-result-object v3

    .line 975
    const/4 v4, 0x2

    .line 976
    invoke-virtual {v11, v4, v2, v3, v0}, Lc0/k;->e(ILjava/lang/String;Ljava/util/Map;Landroid/net/Uri;)Ln0/B;

    .line 977
    .line 978
    .line 979
    move-result-object v0

    .line 980
    invoke-virtual {v11, v0}, Lc0/k;->j(Ln0/B;)V

    .line 981
    .line 982
    .line 983
    goto/16 :goto_11

    .line 984
    .line 985
    :pswitch_e
    new-instance v2, Ln0/n;

    .line 986
    .line 987
    invoke-static {v5}, Ln0/G;->a(Ljava/lang/String;)Ln0/F;

    .line 988
    .line 989
    .line 990
    move-result-object v3

    .line 991
    invoke-direct {v2, v4, v3}, Ln0/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 992
    .line 993
    .line 994
    invoke-virtual {v0, v2}, Ld2/j;->i0(Ln0/n;)V
    :try_end_3
    .catch LU/H; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1

    .line 995
    .line 996
    .line 997
    goto/16 :goto_11

    .line 998
    .line 999
    :goto_c
    new-instance v2, LG3/c;

    .line 1000
    .line 1001
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 1002
    .line 1003
    .line 1004
    invoke-static {v10, v2}, Ln0/m;->a(Ln0/m;LG3/c;)V

    .line 1005
    .line 1006
    .line 1007
    goto/16 :goto_11

    .line 1008
    .line 1009
    :cond_1a
    sget-object v0, Ln0/A;->a:Ljava/util/regex/Pattern;

    .line 1010
    .line 1011
    const/4 v2, 0x0

    .line 1012
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v3

    .line 1016
    check-cast v3, Ljava/lang/CharSequence;

    .line 1017
    .line 1018
    invoke-virtual {v0, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v0

    .line 1022
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 1023
    .line 1024
    .line 1025
    move-result v2

    .line 1026
    invoke-static {v2}, La/a;->i(Z)V

    .line 1027
    .line 1028
    .line 1029
    const/4 v6, 0x1

    .line 1030
    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v2

    .line 1034
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1035
    .line 1036
    .line 1037
    invoke-static {v2}, Ln0/A;->a(Ljava/lang/String;)I

    .line 1038
    .line 1039
    .line 1040
    const/4 v2, 0x2

    .line 1041
    invoke-virtual {v0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v0

    .line 1045
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1046
    .line 1047
    .line 1048
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1049
    .line 1050
    .line 1051
    invoke-virtual {v5, v9}, Lv2/I;->indexOf(Ljava/lang/Object;)I

    .line 1052
    .line 1053
    .line 1054
    move-result v0

    .line 1055
    if-lez v0, :cond_1b

    .line 1056
    .line 1057
    move/from16 v18, v6

    .line 1058
    .line 1059
    goto :goto_d

    .line 1060
    :cond_1b
    const/16 v18, 0x0

    .line 1061
    .line 1062
    :goto_d
    invoke-static/range {v18 .. v18}, La/a;->i(Z)V

    .line 1063
    .line 1064
    .line 1065
    invoke-interface {v5, v6, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v2

    .line 1069
    new-instance v3, Lg3/n;

    .line 1070
    .line 1071
    invoke-direct {v3, v4}, Lg3/n;-><init>(I)V

    .line 1072
    .line 1073
    .line 1074
    invoke-virtual {v3, v2}, Lg3/n;->t(Ljava/util/List;)V

    .line 1075
    .line 1076
    .line 1077
    new-instance v2, Ln0/o;

    .line 1078
    .line 1079
    invoke-direct {v2, v3}, Ln0/o;-><init>(Lg3/n;)V

    .line 1080
    .line 1081
    .line 1082
    sget-object v3, Ln0/A;->h:Ljava/lang/String;

    .line 1083
    .line 1084
    new-instance v4, LY/a;

    .line 1085
    .line 1086
    invoke-direct {v4, v3}, LY/a;-><init>(Ljava/lang/String;)V

    .line 1087
    .line 1088
    .line 1089
    add-int/2addr v0, v6

    .line 1090
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1091
    .line 1092
    .line 1093
    move-result v3

    .line 1094
    invoke-interface {v5, v0, v3}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v0

    .line 1098
    invoke-virtual {v4, v0}, LY/a;->b(Ljava/util/List;)Ljava/lang/String;

    .line 1099
    .line 1100
    .line 1101
    invoke-virtual {v2, v8}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v0

    .line 1105
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1106
    .line 1107
    .line 1108
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1109
    .line 1110
    .line 1111
    move-result v0

    .line 1112
    new-instance v2, Lc0/k;

    .line 1113
    .line 1114
    new-instance v3, Lg3/n;

    .line 1115
    .line 1116
    iget-object v4, v11, Lc0/k;->m:Ljava/lang/Object;

    .line 1117
    .line 1118
    check-cast v4, Ln0/m;

    .line 1119
    .line 1120
    iget-object v5, v4, Ln0/m;->m:Ljava/lang/String;

    .line 1121
    .line 1122
    iget-object v6, v4, Ln0/m;->u:Ljava/lang/String;

    .line 1123
    .line 1124
    invoke-direct {v3, v5, v0, v6}, Lg3/n;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 1125
    .line 1126
    .line 1127
    new-instance v5, Ln0/o;

    .line 1128
    .line 1129
    invoke-direct {v5, v3}, Ln0/o;-><init>(Lg3/n;)V

    .line 1130
    .line 1131
    .line 1132
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1133
    .line 1134
    .line 1135
    const/16 v3, 0x195

    .line 1136
    .line 1137
    iput v3, v2, Lc0/k;->k:I

    .line 1138
    .line 1139
    iput-object v5, v2, Lc0/k;->l:Ljava/lang/Object;

    .line 1140
    .line 1141
    iput-object v9, v2, Lc0/k;->m:Ljava/lang/Object;

    .line 1142
    .line 1143
    iget-object v5, v2, Lc0/k;->l:Ljava/lang/Object;

    .line 1144
    .line 1145
    check-cast v5, Ln0/o;

    .line 1146
    .line 1147
    iget v6, v2, Lc0/k;->k:I

    .line 1148
    .line 1149
    const-string v7, "CSeq"

    .line 1150
    .line 1151
    invoke-virtual {v5, v7}, Ln0/o;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v7

    .line 1155
    if-eqz v7, :cond_1c

    .line 1156
    .line 1157
    const/4 v7, 0x1

    .line 1158
    goto :goto_e

    .line 1159
    :cond_1c
    const/4 v7, 0x0

    .line 1160
    :goto_e
    invoke-static {v7}, La/a;->i(Z)V

    .line 1161
    .line 1162
    .line 1163
    new-instance v7, Lv2/F;

    .line 1164
    .line 1165
    const/4 v8, 0x4

    .line 1166
    invoke-direct {v7, v8}, Lv2/C;-><init>(I)V

    .line 1167
    .line 1168
    .line 1169
    const/16 v15, 0xc8

    .line 1170
    .line 1171
    if-eq v6, v15, :cond_26

    .line 1172
    .line 1173
    const/16 v8, 0x1cd

    .line 1174
    .line 1175
    if-eq v6, v8, :cond_25

    .line 1176
    .line 1177
    const/16 v8, 0x1f4

    .line 1178
    .line 1179
    if-eq v6, v8, :cond_24

    .line 1180
    .line 1181
    const/16 v8, 0x1f9

    .line 1182
    .line 1183
    if-eq v6, v8, :cond_23

    .line 1184
    .line 1185
    const/16 v8, 0x12d

    .line 1186
    .line 1187
    if-eq v6, v8, :cond_22

    .line 1188
    .line 1189
    const/16 v8, 0x12e

    .line 1190
    .line 1191
    if-eq v6, v8, :cond_21

    .line 1192
    .line 1193
    const/16 v8, 0x190

    .line 1194
    .line 1195
    if-eq v6, v8, :cond_20

    .line 1196
    .line 1197
    const/16 v15, 0x191

    .line 1198
    .line 1199
    if-eq v6, v15, :cond_1f

    .line 1200
    .line 1201
    const/16 v8, 0x194

    .line 1202
    .line 1203
    if-eq v6, v8, :cond_1e

    .line 1204
    .line 1205
    if-eq v6, v3, :cond_1d

    .line 1206
    .line 1207
    packed-switch v6, :pswitch_data_2

    .line 1208
    .line 1209
    .line 1210
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1211
    .line 1212
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 1213
    .line 1214
    .line 1215
    throw v0

    .line 1216
    :pswitch_f
    const-string v3, "Invalid Range"

    .line 1217
    .line 1218
    goto :goto_f

    .line 1219
    :pswitch_10
    const-string v3, "Header Field Not Valid"

    .line 1220
    .line 1221
    goto :goto_f

    .line 1222
    :pswitch_11
    const-string v3, "Method Not Valid In This State"

    .line 1223
    .line 1224
    goto :goto_f

    .line 1225
    :pswitch_12
    const-string v3, "Session Not Found"

    .line 1226
    .line 1227
    goto :goto_f

    .line 1228
    :cond_1d
    const-string v3, "Method Not Allowed"

    .line 1229
    .line 1230
    goto :goto_f

    .line 1231
    :cond_1e
    const-string v3, "Not Found"

    .line 1232
    .line 1233
    goto :goto_f

    .line 1234
    :cond_1f
    const-string v3, "Unauthorized"

    .line 1235
    .line 1236
    goto :goto_f

    .line 1237
    :cond_20
    const-string v3, "Bad Request"

    .line 1238
    .line 1239
    goto :goto_f

    .line 1240
    :cond_21
    const-string v3, "Move Temporarily"

    .line 1241
    .line 1242
    goto :goto_f

    .line 1243
    :cond_22
    const-string v3, "Move Permanently"

    .line 1244
    .line 1245
    goto :goto_f

    .line 1246
    :cond_23
    const-string v3, "RTSP Version Not Supported"

    .line 1247
    .line 1248
    goto :goto_f

    .line 1249
    :cond_24
    const-string v3, "Internal Server Error"

    .line 1250
    .line 1251
    goto :goto_f

    .line 1252
    :cond_25
    const-string v3, "Unsupported Transport"

    .line 1253
    .line 1254
    goto :goto_f

    .line 1255
    :cond_26
    const-string v3, "OK"

    .line 1256
    .line 1257
    :goto_f
    sget-object v8, LX/G;->a:Ljava/lang/String;

    .line 1258
    .line 1259
    sget-object v8, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1260
    .line 1261
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1262
    .line 1263
    const-string v9, "RTSP/1.0 "

    .line 1264
    .line 1265
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1266
    .line 1267
    .line 1268
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1269
    .line 1270
    .line 1271
    const-string v6, " "

    .line 1272
    .line 1273
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1274
    .line 1275
    .line 1276
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1277
    .line 1278
    .line 1279
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1280
    .line 1281
    .line 1282
    move-result-object v3

    .line 1283
    invoke-virtual {v7, v3}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 1284
    .line 1285
    .line 1286
    iget-object v3, v5, Ln0/o;->a:Lv2/J;

    .line 1287
    .line 1288
    iget-object v5, v3, Lv2/J;->n:Lv2/f0;

    .line 1289
    .line 1290
    invoke-virtual {v5}, Lv2/f0;->d()Lv2/M;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v5

    .line 1294
    invoke-virtual {v5}, Lv2/D;->g()Lv2/p0;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v5

    .line 1298
    :cond_27
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1299
    .line 1300
    .line 1301
    move-result v6

    .line 1302
    if-eqz v6, :cond_28

    .line 1303
    .line 1304
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1305
    .line 1306
    .line 1307
    move-result-object v6

    .line 1308
    check-cast v6, Ljava/lang/String;

    .line 1309
    .line 1310
    invoke-virtual {v3, v6}, Lv2/J;->g(Ljava/lang/Object;)Lv2/I;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v8

    .line 1314
    const/4 v9, 0x0

    .line 1315
    :goto_10
    invoke-virtual {v8}, Ljava/util/AbstractCollection;->size()I

    .line 1316
    .line 1317
    .line 1318
    move-result v10

    .line 1319
    if-ge v9, v10, :cond_27

    .line 1320
    .line 1321
    const-string v10, "%s: %s"

    .line 1322
    .line 1323
    invoke-interface {v8, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v12

    .line 1327
    filled-new-array {v6, v12}, [Ljava/lang/Object;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v12

    .line 1331
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1332
    .line 1333
    invoke-static {v13, v10, v12}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1334
    .line 1335
    .line 1336
    move-result-object v10

    .line 1337
    invoke-virtual {v7, v10}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 1338
    .line 1339
    .line 1340
    add-int/lit8 v9, v9, 0x1

    .line 1341
    .line 1342
    goto :goto_10

    .line 1343
    :cond_28
    const-string v3, ""

    .line 1344
    .line 1345
    invoke-virtual {v7, v3}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 1346
    .line 1347
    .line 1348
    iget-object v2, v2, Lc0/k;->m:Ljava/lang/Object;

    .line 1349
    .line 1350
    check-cast v2, Ljava/lang/String;

    .line 1351
    .line 1352
    invoke-virtual {v7, v2}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 1353
    .line 1354
    .line 1355
    invoke-virtual {v7}, Lv2/F;->f()Lv2/a0;

    .line 1356
    .line 1357
    .line 1358
    move-result-object v2

    .line 1359
    iget-object v3, v4, Ln0/m;->s:Ln0/z;

    .line 1360
    .line 1361
    invoke-virtual {v3, v2}, Ln0/z;->b(Lv2/a0;)V

    .line 1362
    .line 1363
    .line 1364
    iget v2, v11, Lc0/k;->k:I

    .line 1365
    .line 1366
    const/16 v18, 0x1

    .line 1367
    .line 1368
    add-int/lit8 v0, v0, 0x1

    .line 1369
    .line 1370
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 1371
    .line 1372
    .line 1373
    move-result v0

    .line 1374
    iput v0, v11, Lc0/k;->k:I

    .line 1375
    .line 1376
    :goto_11
    :pswitch_13
    return-void

    .line 1377
    :pswitch_14
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1378
    .line 1379
    check-cast v0, Lk0/r;

    .line 1380
    .line 1381
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1382
    .line 1383
    check-cast v2, LT2/d;

    .line 1384
    .line 1385
    iget-object v3, v0, Lk0/r;->N:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1386
    .line 1387
    iget-object v4, v0, Lk0/r;->H:La0/f;

    .line 1388
    .line 1389
    const/4 v5, 0x0

    .line 1390
    invoke-virtual {v0, v2, v4, v5}, Lb0/a;->y(LT2/d;La0/f;I)I

    .line 1391
    .line 1392
    .line 1393
    move-result v0

    .line 1394
    invoke-virtual {v3, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 1395
    .line 1396
    .line 1397
    return-void

    .line 1398
    :pswitch_15
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1399
    .line 1400
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 1401
    .line 1402
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1403
    .line 1404
    check-cast v2, Lio/sentry/android/ndk/a;

    .line 1405
    .line 1406
    iget-object v3, v0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    .line 1407
    .line 1408
    check-cast v3, Lk0/l;

    .line 1409
    .line 1410
    invoke-interface {v3}, Lk0/l;->h()V

    .line 1411
    .line 1412
    .line 1413
    iget-object v0, v0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 1414
    .line 1415
    check-cast v0, Lk0/f;

    .line 1416
    .line 1417
    iget-object v3, v0, Lk0/f;->a:Ljava/lang/Object;

    .line 1418
    .line 1419
    monitor-enter v3

    .line 1420
    :try_start_4
    invoke-virtual {v0}, Lk0/f;->b()V

    .line 1421
    .line 1422
    .line 1423
    invoke-virtual {v2}, Lio/sentry/android/ndk/a;->run()V

    .line 1424
    .line 1425
    .line 1426
    monitor-exit v3

    .line 1427
    return-void

    .line 1428
    :catchall_0
    move-exception v0

    .line 1429
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 1430
    throw v0

    .line 1431
    :pswitch_16
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1432
    .line 1433
    check-cast v0, Lio/sentry/flutter/SentryFlutterReplayRecorder;

    .line 1434
    .line 1435
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1436
    .line 1437
    check-cast v2, Lio/sentry/android/replay/ScreenshotRecorderConfig;

    .line 1438
    .line 1439
    invoke-static {v0, v2}, Lio/sentry/flutter/SentryFlutterReplayRecorder;->e(Lio/sentry/flutter/SentryFlutterReplayRecorder;Lio/sentry/android/replay/ScreenshotRecorderConfig;)V

    .line 1440
    .line 1441
    .line 1442
    return-void

    .line 1443
    :pswitch_17
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1444
    .line 1445
    check-cast v0, Lio/sentry/cache/PersistingScopeObserver;

    .line 1446
    .line 1447
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1448
    .line 1449
    check-cast v2, Lio/sentry/Breadcrumb;

    .line 1450
    .line 1451
    invoke-static {v0, v2}, Lio/sentry/cache/PersistingScopeObserver;->n(Lio/sentry/cache/PersistingScopeObserver;Lio/sentry/Breadcrumb;)V

    .line 1452
    .line 1453
    .line 1454
    return-void

    .line 1455
    :pswitch_18
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1456
    .line 1457
    check-cast v0, Lio/sentry/cache/PersistingScopeObserver;

    .line 1458
    .line 1459
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1460
    .line 1461
    check-cast v2, Ljava/util/Collection;

    .line 1462
    .line 1463
    invoke-static {v0, v2}, Lio/sentry/cache/PersistingScopeObserver;->d(Lio/sentry/cache/PersistingScopeObserver;Ljava/util/Collection;)V

    .line 1464
    .line 1465
    .line 1466
    return-void

    .line 1467
    :pswitch_19
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1468
    .line 1469
    check-cast v0, Lio/sentry/cache/PersistingScopeObserver;

    .line 1470
    .line 1471
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1472
    .line 1473
    check-cast v2, Lio/sentry/protocol/Request;

    .line 1474
    .line 1475
    invoke-static {v0, v2}, Lio/sentry/cache/PersistingScopeObserver;->i(Lio/sentry/cache/PersistingScopeObserver;Lio/sentry/protocol/Request;)V

    .line 1476
    .line 1477
    .line 1478
    return-void

    .line 1479
    :pswitch_1a
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1480
    .line 1481
    check-cast v0, Lio/sentry/cache/PersistingScopeObserver;

    .line 1482
    .line 1483
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1484
    .line 1485
    check-cast v2, Ljava/lang/Runnable;

    .line 1486
    .line 1487
    invoke-static {v0, v2}, Lio/sentry/cache/PersistingScopeObserver;->l(Lio/sentry/cache/PersistingScopeObserver;Ljava/lang/Runnable;)V

    .line 1488
    .line 1489
    .line 1490
    return-void

    .line 1491
    :pswitch_1b
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1492
    .line 1493
    check-cast v0, Lio/sentry/cache/PersistingScopeObserver;

    .line 1494
    .line 1495
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1496
    .line 1497
    check-cast v2, Lio/sentry/SentryLevel;

    .line 1498
    .line 1499
    invoke-static {v0, v2}, Lio/sentry/cache/PersistingScopeObserver;->k(Lio/sentry/cache/PersistingScopeObserver;Lio/sentry/SentryLevel;)V

    .line 1500
    .line 1501
    .line 1502
    return-void

    .line 1503
    :pswitch_1c
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1504
    .line 1505
    check-cast v0, Lio/sentry/cache/PersistingScopeObserver;

    .line 1506
    .line 1507
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1508
    .line 1509
    check-cast v2, Lio/sentry/protocol/User;

    .line 1510
    .line 1511
    invoke-static {v0, v2}, Lio/sentry/cache/PersistingScopeObserver;->c(Lio/sentry/cache/PersistingScopeObserver;Lio/sentry/protocol/User;)V

    .line 1512
    .line 1513
    .line 1514
    return-void

    .line 1515
    :pswitch_1d
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1516
    .line 1517
    check-cast v0, Lio/sentry/cache/PersistingScopeObserver;

    .line 1518
    .line 1519
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1520
    .line 1521
    check-cast v2, Ljava/lang/String;

    .line 1522
    .line 1523
    invoke-static {v0, v2}, Lio/sentry/cache/PersistingScopeObserver;->h(Lio/sentry/cache/PersistingScopeObserver;Ljava/lang/String;)V

    .line 1524
    .line 1525
    .line 1526
    return-void

    .line 1527
    :pswitch_1e
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1528
    .line 1529
    check-cast v0, Lio/sentry/cache/PersistingScopeObserver;

    .line 1530
    .line 1531
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1532
    .line 1533
    check-cast v2, Lio/sentry/protocol/Contexts;

    .line 1534
    .line 1535
    invoke-static {v0, v2}, Lio/sentry/cache/PersistingScopeObserver;->m(Lio/sentry/cache/PersistingScopeObserver;Lio/sentry/protocol/Contexts;)V

    .line 1536
    .line 1537
    .line 1538
    return-void

    .line 1539
    :pswitch_1f
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1540
    .line 1541
    check-cast v0, Lio/sentry/cache/PersistingScopeObserver;

    .line 1542
    .line 1543
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1544
    .line 1545
    check-cast v2, Lio/sentry/protocol/SentryId;

    .line 1546
    .line 1547
    invoke-static {v0, v2}, Lio/sentry/cache/PersistingScopeObserver;->f(Lio/sentry/cache/PersistingScopeObserver;Lio/sentry/protocol/SentryId;)V

    .line 1548
    .line 1549
    .line 1550
    return-void

    .line 1551
    :pswitch_20
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1552
    .line 1553
    check-cast v0, Ljava/lang/Runnable;

    .line 1554
    .line 1555
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1556
    .line 1557
    check-cast v2, Lio/sentry/android/replay/util/ReplayExecutorService;

    .line 1558
    .line 1559
    invoke-static {v0, v2}, Lio/sentry/android/replay/util/ReplayExecutorService;->a(Ljava/lang/Runnable;Lio/sentry/android/replay/util/ReplayExecutorService;)V

    .line 1560
    .line 1561
    .line 1562
    return-void

    .line 1563
    :pswitch_21
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1564
    .line 1565
    check-cast v0, Ljava/io/File;

    .line 1566
    .line 1567
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1568
    .line 1569
    check-cast v2, Lio/sentry/android/replay/capture/BufferCaptureStrategy;

    .line 1570
    .line 1571
    invoke-static {v0, v2}, Lio/sentry/android/replay/capture/BufferCaptureStrategy;->b(Ljava/io/File;Lio/sentry/android/replay/capture/BufferCaptureStrategy;)V

    .line 1572
    .line 1573
    .line 1574
    return-void

    .line 1575
    :pswitch_22
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1576
    .line 1577
    check-cast v0, Lio/sentry/android/ndk/NdkScopeObserver;

    .line 1578
    .line 1579
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1580
    .line 1581
    check-cast v2, Lio/sentry/protocol/User;

    .line 1582
    .line 1583
    invoke-static {v0, v2}, Lio/sentry/android/ndk/NdkScopeObserver;->b(Lio/sentry/android/ndk/NdkScopeObserver;Lio/sentry/protocol/User;)V

    .line 1584
    .line 1585
    .line 1586
    return-void

    .line 1587
    :pswitch_23
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1588
    .line 1589
    check-cast v0, Lio/sentry/android/ndk/NdkScopeObserver;

    .line 1590
    .line 1591
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1592
    .line 1593
    check-cast v2, Lio/sentry/Breadcrumb;

    .line 1594
    .line 1595
    invoke-static {v0, v2}, Lio/sentry/android/ndk/NdkScopeObserver;->e(Lio/sentry/android/ndk/NdkScopeObserver;Lio/sentry/Breadcrumb;)V

    .line 1596
    .line 1597
    .line 1598
    return-void

    .line 1599
    :pswitch_24
    iget-object v0, v1, Lio/sentry/android/ndk/a;->l:Ljava/lang/Object;

    .line 1600
    .line 1601
    check-cast v0, Lio/sentry/android/ndk/NdkScopeObserver;

    .line 1602
    .line 1603
    iget-object v2, v1, Lio/sentry/android/ndk/a;->m:Ljava/lang/Object;

    .line 1604
    .line 1605
    check-cast v2, Lio/sentry/SpanContext;

    .line 1606
    .line 1607
    invoke-static {v0, v2}, Lio/sentry/android/ndk/NdkScopeObserver;->f(Lio/sentry/android/ndk/NdkScopeObserver;Lio/sentry/SpanContext;)V

    .line 1608
    .line 1609
    .line 1610
    return-void

    .line 1611
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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

    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_13
        :pswitch_e
        :pswitch_13
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_a
        :pswitch_13
        :pswitch_13
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x1c6
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
    .end packed-switch
.end method
