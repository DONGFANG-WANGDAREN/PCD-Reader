.class public abstract Lr3/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr3/A;


# instance fields
.field public final b:Lr3/x;

.field public final c:Lio/flutter/view/TextureRegistry$SurfaceProducer;

.field public d:Lc0/b;

.field public final e:Lb0/o;

.field public final f:Lu0/p;


# direct methods
.method public constructor <init>(Lr3/x;LU/A;LY/r;Lio/flutter/view/TextureRegistry$SurfaceProducer;Ls3/c;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr3/w;->b:Lr3/x;

    .line 5
    .line 6
    iput-object p4, p0, Lr3/w;->c:Lio/flutter/view/TextureRegistry$SurfaceProducer;

    .line 7
    .line 8
    iget p1, p5, Ls3/c;->a:I

    .line 9
    .line 10
    packed-switch p1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    iget-object p1, p5, Ls3/c;->b:Landroid/content/Context;

    .line 14
    .line 15
    iget-object p5, p5, Ls3/c;->c:LF0/e;

    .line 16
    .line 17
    new-instance v0, Lu0/p;

    .line 18
    .line 19
    invoke-direct {v0, p1}, Lu0/p;-><init>(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lb0/m;

    .line 23
    .line 24
    invoke-direct {v1, p1}, Lb0/m;-><init>(Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    iget-boolean v2, v1, Lb0/m;->v:Z

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    xor-int/2addr v2, v3

    .line 31
    invoke-static {v2}, La/a;->u(Z)V

    .line 32
    .line 33
    .line 34
    new-instance v2, Lb0/k;

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-direct {v2, v4, v0}, Lb0/k;-><init>(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iput-object v2, v1, Lb0/m;->e:Lu2/m;

    .line 41
    .line 42
    invoke-virtual {p5, p1}, LF0/e;->f(Landroid/content/Context;)Lr0/A;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget-boolean p5, v1, Lb0/m;->v:Z

    .line 47
    .line 48
    xor-int/2addr p5, v3

    .line 49
    invoke-static {p5}, La/a;->u(Z)V

    .line 50
    .line 51
    .line 52
    new-instance p5, Lb0/k;

    .line 53
    .line 54
    const/4 v0, 0x1

    .line 55
    invoke-direct {p5, v0, p1}, Lb0/k;-><init>(ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iput-object p5, v1, Lb0/m;->d:Lu2/m;

    .line 59
    .line 60
    iget-boolean p1, v1, Lb0/m;->v:Z

    .line 61
    .line 62
    xor-int/2addr p1, v3

    .line 63
    invoke-static {p1}, La/a;->u(Z)V

    .line 64
    .line 65
    .line 66
    iput-boolean v3, v1, Lb0/m;->v:Z

    .line 67
    .line 68
    new-instance p1, Lb0/E;

    .line 69
    .line 70
    invoke-direct {p1, v1}, Lb0/E;-><init>(Lb0/m;)V

    .line 71
    .line 72
    .line 73
    :goto_0
    move-object v2, p1

    .line 74
    goto :goto_1

    .line 75
    :pswitch_0
    iget-object p1, p5, Ls3/c;->b:Landroid/content/Context;

    .line 76
    .line 77
    iget-object p5, p5, Ls3/c;->c:LF0/e;

    .line 78
    .line 79
    new-instance v0, Lu0/p;

    .line 80
    .line 81
    invoke-direct {v0, p1}, Lu0/p;-><init>(Landroid/content/Context;)V

    .line 82
    .line 83
    .line 84
    new-instance v1, Lb0/m;

    .line 85
    .line 86
    invoke-direct {v1, p1}, Lb0/m;-><init>(Landroid/content/Context;)V

    .line 87
    .line 88
    .line 89
    iget-boolean v2, v1, Lb0/m;->v:Z

    .line 90
    .line 91
    const/4 v3, 0x1

    .line 92
    xor-int/2addr v2, v3

    .line 93
    invoke-static {v2}, La/a;->u(Z)V

    .line 94
    .line 95
    .line 96
    new-instance v2, Lb0/k;

    .line 97
    .line 98
    const/4 v4, 0x0

    .line 99
    invoke-direct {v2, v4, v0}, Lb0/k;-><init>(ILjava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iput-object v2, v1, Lb0/m;->e:Lu2/m;

    .line 103
    .line 104
    invoke-virtual {p5, p1}, LF0/e;->f(Landroid/content/Context;)Lr0/A;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    iget-boolean p5, v1, Lb0/m;->v:Z

    .line 109
    .line 110
    xor-int/2addr p5, v3

    .line 111
    invoke-static {p5}, La/a;->u(Z)V

    .line 112
    .line 113
    .line 114
    new-instance p5, Lb0/k;

    .line 115
    .line 116
    const/4 v0, 0x1

    .line 117
    invoke-direct {p5, v0, p1}, Lb0/k;-><init>(ILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    iput-object p5, v1, Lb0/m;->d:Lu2/m;

    .line 121
    .line 122
    iget-boolean p1, v1, Lb0/m;->v:Z

    .line 123
    .line 124
    xor-int/2addr p1, v3

    .line 125
    invoke-static {p1}, La/a;->u(Z)V

    .line 126
    .line 127
    .line 128
    iput-boolean v3, v1, Lb0/m;->v:Z

    .line 129
    .line 130
    new-instance p1, Lb0/E;

    .line 131
    .line 132
    invoke-direct {p1, v1}, Lb0/E;-><init>(Lb0/m;)V

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :goto_1
    iput-object v2, p0, Lr3/w;->e:Lb0/o;

    .line 137
    .line 138
    invoke-virtual {v2}, Lb0/E;->N()V

    .line 139
    .line 140
    .line 141
    iget-object p1, v2, Lb0/E;->j:Lu0/u;

    .line 142
    .line 143
    instance-of p5, p1, Lu0/p;

    .line 144
    .line 145
    if-eqz p5, :cond_0

    .line 146
    .line 147
    invoke-virtual {v2}, Lb0/E;->N()V

    .line 148
    .line 149
    .line 150
    check-cast p1, Lu0/p;

    .line 151
    .line 152
    iput-object p1, p0, Lr3/w;->f:Lu0/p;

    .line 153
    .line 154
    :cond_0
    invoke-static {p2}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {v2}, Lb0/E;->N()V

    .line 159
    .line 160
    .line 161
    new-instance p2, Ljava/util/ArrayList;

    .line 162
    .line 163
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 164
    .line 165
    .line 166
    const/4 p5, 0x0

    .line 167
    move v0, p5

    .line 168
    :goto_2
    iget v1, p1, Lv2/a0;->n:I

    .line 169
    .line 170
    if-ge v0, v1, :cond_1

    .line 171
    .line 172
    invoke-virtual {p1, v0}, Lv2/a0;->get(I)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    check-cast v1, LU/A;

    .line 177
    .line 178
    iget-object v3, v2, Lb0/E;->s:Lr0/A;

    .line 179
    .line 180
    invoke-interface {v3, v1}, Lr0/A;->d(LU/A;)Lr0/a;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    add-int/lit8 v0, v0, 0x1

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_1
    invoke-virtual {v2}, Lb0/E;->N()V

    .line 191
    .line 192
    .line 193
    iget-object p1, v2, Lb0/E;->i0:Lb0/e0;

    .line 194
    .line 195
    invoke-virtual {v2, p1}, Lb0/E;->t(Lb0/e0;)I

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2}, Lb0/E;->q()J

    .line 199
    .line 200
    .line 201
    iget p1, v2, Lb0/E;->J:I

    .line 202
    .line 203
    const/4 v0, 0x1

    .line 204
    add-int/2addr p1, v0

    .line 205
    iput p1, v2, Lb0/E;->J:I

    .line 206
    .line 207
    iget-object p1, v2, Lb0/E;->q:Ljava/util/ArrayList;

    .line 208
    .line 209
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 210
    .line 211
    .line 212
    new-instance v4, Ljava/util/ArrayList;

    .line 213
    .line 214
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 215
    .line 216
    .line 217
    move v1, p5

    .line 218
    :goto_3
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 219
    .line 220
    .line 221
    move-result v3

    .line 222
    if-ge v1, v3, :cond_2

    .line 223
    .line 224
    new-instance v3, Lb0/c0;

    .line 225
    .line 226
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    check-cast v5, Lr0/a;

    .line 231
    .line 232
    iget-boolean v6, v2, Lb0/E;->r:Z

    .line 233
    .line 234
    invoke-direct {v3, v5, v6}, Lb0/c0;-><init>(Lr0/a;Z)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    new-instance v5, Lb0/B;

    .line 241
    .line 242
    iget-object v6, v3, Lb0/c0;->b:Ljava/lang/Object;

    .line 243
    .line 244
    iget-object v3, v3, Lb0/c0;->a:Lr0/x;

    .line 245
    .line 246
    invoke-direct {v5, v6, v3}, Lb0/B;-><init>(Ljava/lang/Object;Lr0/x;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1, v1, v5}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    add-int/lit8 v1, v1, 0x1

    .line 253
    .line 254
    goto :goto_3

    .line 255
    :cond_2
    iget-object p2, v2, Lb0/E;->O:Lr0/f0;

    .line 256
    .line 257
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    .line 263
    .line 264
    new-instance v3, Lr0/f0;

    .line 265
    .line 266
    new-instance v5, Ljava/util/Random;

    .line 267
    .line 268
    iget-object p2, p2, Lr0/f0;->a:Ljava/util/Random;

    .line 269
    .line 270
    invoke-virtual {p2}, Ljava/util/Random;->nextLong()J

    .line 271
    .line 272
    .line 273
    move-result-wide v6

    .line 274
    invoke-direct {v5, v6, v7}, Ljava/util/Random;-><init>(J)V

    .line 275
    .line 276
    .line 277
    invoke-direct {v3, v5}, Lr0/f0;-><init>(Ljava/util/Random;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v3, v1}, Lr0/f0;->a(I)Lr0/f0;

    .line 281
    .line 282
    .line 283
    move-result-object p2

    .line 284
    iput-object p2, v2, Lb0/E;->O:Lr0/f0;

    .line 285
    .line 286
    new-instance p2, Lb0/k0;

    .line 287
    .line 288
    iget-object v1, v2, Lb0/E;->O:Lr0/f0;

    .line 289
    .line 290
    invoke-direct {p2, p1, v1}, Lb0/k0;-><init>(Ljava/util/ArrayList;Lr0/f0;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {p2}, LU/T;->p()Z

    .line 294
    .line 295
    .line 296
    move-result p1

    .line 297
    const/4 v1, -0x1

    .line 298
    iget v3, p2, Lb0/k0;->d:I

    .line 299
    .line 300
    if-nez p1, :cond_4

    .line 301
    .line 302
    if-ge v1, v3, :cond_3

    .line 303
    .line 304
    goto :goto_4

    .line 305
    :cond_3
    new-instance p1, LU/q;

    .line 306
    .line 307
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 308
    .line 309
    .line 310
    throw p1

    .line 311
    :cond_4
    :goto_4
    invoke-virtual {p2, p5}, Lb0/k0;->a(Z)I

    .line 312
    .line 313
    .line 314
    move-result v6

    .line 315
    iget-object p1, v2, Lb0/E;->i0:Lb0/e0;

    .line 316
    .line 317
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    invoke-virtual {v2, p2, v6, v7, v8}, Lb0/E;->B(LU/T;IJ)Landroid/util/Pair;

    .line 323
    .line 324
    .line 325
    move-result-object v5

    .line 326
    invoke-virtual {v2, p1, p2, v5}, Lb0/E;->A(Lb0/e0;LU/T;Landroid/util/Pair;)Lb0/e0;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    iget v5, p1, Lb0/e0;->e:I

    .line 331
    .line 332
    if-ne v5, v0, :cond_5

    .line 333
    .line 334
    move v5, v0

    .line 335
    goto :goto_6

    .line 336
    :cond_5
    invoke-virtual {p2}, LU/T;->p()Z

    .line 337
    .line 338
    .line 339
    move-result p2

    .line 340
    const/4 v9, 0x4

    .line 341
    if-eqz p2, :cond_6

    .line 342
    .line 343
    :goto_5
    move v5, v9

    .line 344
    goto :goto_6

    .line 345
    :cond_6
    if-ne v6, v1, :cond_7

    .line 346
    .line 347
    goto :goto_6

    .line 348
    :cond_7
    if-lt v6, v3, :cond_8

    .line 349
    .line 350
    goto :goto_5

    .line 351
    :cond_8
    const/4 v5, 0x2

    .line 352
    :goto_6
    invoke-static {p1, v5}, Lb0/E;->z(Lb0/e0;I)Lb0/e0;

    .line 353
    .line 354
    .line 355
    move-result-object p1

    .line 356
    invoke-static {v7, v8}, LX/G;->M(J)J

    .line 357
    .line 358
    .line 359
    move-result-wide v7

    .line 360
    iget-object v5, v2, Lb0/E;->O:Lr0/f0;

    .line 361
    .line 362
    iget-object p2, v2, Lb0/E;->m:Lb0/L;

    .line 363
    .line 364
    iget-object p2, p2, Lb0/L;->r:LX/D;

    .line 365
    .line 366
    new-instance v3, Lb0/H;

    .line 367
    .line 368
    invoke-direct/range {v3 .. v8}, Lb0/H;-><init>(Ljava/util/ArrayList;Lr0/f0;IJ)V

    .line 369
    .line 370
    .line 371
    const/16 v1, 0x11

    .line 372
    .line 373
    invoke-virtual {p2, v1, v3}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 374
    .line 375
    .line 376
    move-result-object p2

    .line 377
    invoke-virtual {p2}, LX/C;->b()V

    .line 378
    .line 379
    .line 380
    iget-object p2, v2, Lb0/E;->i0:Lb0/e0;

    .line 381
    .line 382
    iget-object p2, p2, Lb0/e0;->b:Lr0/B;

    .line 383
    .line 384
    iget-object p2, p2, Lr0/B;->a:Ljava/lang/Object;

    .line 385
    .line 386
    iget-object v1, p1, Lb0/e0;->b:Lr0/B;

    .line 387
    .line 388
    iget-object v1, v1, Lr0/B;->a:Ljava/lang/Object;

    .line 389
    .line 390
    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    move-result p2

    .line 394
    if-nez p2, :cond_9

    .line 395
    .line 396
    iget-object p2, v2, Lb0/E;->i0:Lb0/e0;

    .line 397
    .line 398
    iget-object p2, p2, Lb0/e0;->a:LU/T;

    .line 399
    .line 400
    invoke-virtual {p2}, LU/T;->p()Z

    .line 401
    .line 402
    .line 403
    move-result p2

    .line 404
    if-nez p2, :cond_9

    .line 405
    .line 406
    move v5, v0

    .line 407
    goto :goto_7

    .line 408
    :cond_9
    move v5, p5

    .line 409
    :goto_7
    invoke-virtual {v2, p1}, Lb0/E;->r(Lb0/e0;)J

    .line 410
    .line 411
    .line 412
    move-result-wide v7

    .line 413
    const/4 v9, -0x1

    .line 414
    const/4 v4, 0x0

    .line 415
    const/4 v6, 0x4

    .line 416
    move-object v3, p1

    .line 417
    invoke-virtual/range {v2 .. v9}, Lb0/E;->L(Lb0/e0;IZIJI)V

    .line 418
    .line 419
    .line 420
    iget-object p1, p0, Lr3/w;->e:Lb0/o;

    .line 421
    .line 422
    check-cast p1, Lb0/E;

    .line 423
    .line 424
    invoke-virtual {p1}, Lb0/E;->D()V

    .line 425
    .line 426
    .line 427
    iget-object p1, p0, Lr3/w;->e:Lb0/o;

    .line 428
    .line 429
    invoke-virtual {p0, p1, p4}, Lr3/w;->a(Lb0/o;Lio/flutter/view/TextureRegistry$SurfaceProducer;)Lr3/h;

    .line 430
    .line 431
    .line 432
    move-result-object p2

    .line 433
    check-cast p1, Lb0/E;

    .line 434
    .line 435
    iget-object p1, p1, Lb0/E;->n:LX/n;

    .line 436
    .line 437
    invoke-virtual {p1, p2}, LX/n;->a(Ljava/lang/Object;)V

    .line 438
    .line 439
    .line 440
    iget-object p1, p0, Lr3/w;->e:Lb0/o;

    .line 441
    .line 442
    iget-boolean p2, p3, LY/r;->a:Z

    .line 443
    .line 444
    new-instance p3, LU/d;

    .line 445
    .line 446
    const/4 p4, 0x3

    .line 447
    invoke-direct {p3, p4}, LU/d;-><init>(I)V

    .line 448
    .line 449
    .line 450
    xor-int/2addr p2, v0

    .line 451
    check-cast p1, Lb0/E;

    .line 452
    .line 453
    iget-object v1, p1, Lb0/E;->n:LX/n;

    .line 454
    .line 455
    invoke-virtual {p1}, Lb0/E;->N()V

    .line 456
    .line 457
    .line 458
    iget-boolean v2, p1, Lb0/E;->f0:Z

    .line 459
    .line 460
    if-eqz v2, :cond_a

    .line 461
    .line 462
    return-void

    .line 463
    :cond_a
    iget-object v2, p1, Lb0/E;->Z:LU/d;

    .line 464
    .line 465
    invoke-static {v2, p3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result v2

    .line 469
    if-nez v2, :cond_b

    .line 470
    .line 471
    iput-object p3, p1, Lb0/E;->Z:LU/d;

    .line 472
    .line 473
    invoke-virtual {p1, v0, p4, p3}, Lb0/E;->F(IILjava/lang/Object;)V

    .line 474
    .line 475
    .line 476
    new-instance p4, LE0/a;

    .line 477
    .line 478
    const/16 v0, 0xa

    .line 479
    .line 480
    invoke-direct {p4, v0, p3}, LE0/a;-><init>(ILjava/lang/Object;)V

    .line 481
    .line 482
    .line 483
    const/16 p3, 0x14

    .line 484
    .line 485
    invoke-virtual {v1, p3, p4}, LX/n;->c(ILX/k;)V

    .line 486
    .line 487
    .line 488
    :cond_b
    iget-object p3, p1, Lb0/E;->m:Lb0/L;

    .line 489
    .line 490
    iget-object p1, p1, Lb0/E;->Z:LU/d;

    .line 491
    .line 492
    iget-object p3, p3, Lb0/L;->r:LX/D;

    .line 493
    .line 494
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 495
    .line 496
    .line 497
    invoke-static {}, LX/D;->b()LX/C;

    .line 498
    .line 499
    .line 500
    move-result-object p4

    .line 501
    iget-object p3, p3, LX/D;->a:Landroid/os/Handler;

    .line 502
    .line 503
    const/16 v0, 0x1f

    .line 504
    .line 505
    invoke-virtual {p3, v0, p2, p5, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 506
    .line 507
    .line 508
    move-result-object p1

    .line 509
    iput-object p1, p4, LX/C;->a:Landroid/os/Message;

    .line 510
    .line 511
    invoke-virtual {p4}, LX/C;->b()V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v1}, LX/n;->b()V

    .line 515
    .line 516
    .line 517
    return-void

    .line 518
    nop

    .line 519
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public abstract a(Lb0/o;Lio/flutter/view/TextureRegistry$SurfaceProducer;)Lr3/h;
.end method

.method public b()V
    .locals 11

    .line 1
    iget-object v0, p0, Lr3/w;->d:Lc0/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, v0, Lc0/b;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v2, Lh3/f;

    .line 9
    .line 10
    iget-object v0, v0, Lc0/b;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    sget-object v3, Lr3/A;->a:Lr3/z;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {v2, v1, v0}, Lr3/z;->b(Lh3/f;Lr3/w;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lr3/w;->e:Lb0/o;

    .line 23
    .line 24
    check-cast v0, Lb0/E;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    const-string v2, "ExoPlayerImpl"

    .line 30
    .line 31
    new-instance v3, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    const-string v4, "Release "

    .line 34
    .line 35
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v4, " [AndroidXMedia3/1.9.2] ["

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    sget-object v4, LX/G;->a:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v4, "] ["

    .line 60
    .line 61
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    sget-object v4, LU/B;->a:Ljava/util/HashSet;

    .line 65
    .line 66
    const-class v4, LU/B;

    .line 67
    .line 68
    monitor-enter v4

    .line 69
    :try_start_0
    sget-object v5, LU/B;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    monitor-exit v4

    .line 72
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v4, "]"

    .line 76
    .line 77
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-static {v2, v3}, LX/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Lb0/E;->N()V

    .line 88
    .line 89
    .line 90
    iget-object v2, v0, Lb0/E;->z:LV/b;

    .line 91
    .line 92
    invoke-virtual {v2}, LV/b;->a()V

    .line 93
    .line 94
    .line 95
    iget-object v2, v0, Lb0/E;->A:LR1/c;

    .line 96
    .line 97
    const/4 v3, 0x0

    .line 98
    invoke-virtual {v2, v3}, LR1/c;->d(Z)V

    .line 99
    .line 100
    .line 101
    iget-object v2, v0, Lb0/E;->B:LR1/c;

    .line 102
    .line 103
    invoke-virtual {v2, v3}, LR1/c;->d(Z)V

    .line 104
    .line 105
    .line 106
    iget-object v2, v0, Lb0/E;->F:LC1/i;

    .line 107
    .line 108
    if-eqz v2, :cond_2

    .line 109
    .line 110
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 111
    .line 112
    const/16 v5, 0x22

    .line 113
    .line 114
    if-lt v4, v5, :cond_2

    .line 115
    .line 116
    iget-object v4, v2, LC1/i;->l:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v4, Ljava/lang/ref/WeakReference;

    .line 119
    .line 120
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    check-cast v4, Landroid/content/Context;

    .line 125
    .line 126
    if-nez v4, :cond_1

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_1
    iget-object v2, v2, LC1/i;->m:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v2, Lb0/C;

    .line 132
    .line 133
    invoke-static {v4, v2}, LE/f0;->m(Landroid/content/Context;Lb0/C;)V

    .line 134
    .line 135
    .line 136
    :cond_2
    :goto_0
    iget-object v2, v0, Lb0/E;->E:LX/z;

    .line 137
    .line 138
    iget-object v4, v2, LX/z;->f:LX/D;

    .line 139
    .line 140
    iget-object v4, v4, LX/D;->a:Landroid/os/Handler;

    .line 141
    .line 142
    invoke-virtual {v4, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    iget-object v4, v2, LX/z;->a:Lb0/E;

    .line 146
    .line 147
    iget-object v2, v2, LX/z;->b:LX/u;

    .line 148
    .line 149
    invoke-virtual {v4}, Lb0/E;->N()V

    .line 150
    .line 151
    .line 152
    iget-object v4, v4, Lb0/E;->n:LX/n;

    .line 153
    .line 154
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v4}, LX/n;->f()V

    .line 158
    .line 159
    .line 160
    iget-object v5, v4, LX/n;->d:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 161
    .line 162
    invoke-virtual {v5}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    :cond_3
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 167
    .line 168
    .line 169
    move-result v7

    .line 170
    const/4 v8, 0x1

    .line 171
    if-eqz v7, :cond_5

    .line 172
    .line 173
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    check-cast v7, LX/m;

    .line 178
    .line 179
    iget-object v9, v7, LX/m;->a:Ljava/lang/Object;

    .line 180
    .line 181
    invoke-virtual {v9, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v9

    .line 185
    if-eqz v9, :cond_3

    .line 186
    .line 187
    iget-object v9, v4, LX/n;->c:LX/l;

    .line 188
    .line 189
    iput-boolean v8, v7, LX/m;->d:Z

    .line 190
    .line 191
    if-eqz v9, :cond_4

    .line 192
    .line 193
    iget-boolean v8, v7, LX/m;->c:Z

    .line 194
    .line 195
    if-eqz v8, :cond_4

    .line 196
    .line 197
    iput-boolean v3, v7, LX/m;->c:Z

    .line 198
    .line 199
    iget-object v8, v7, LX/m;->a:Ljava/lang/Object;

    .line 200
    .line 201
    iget-object v10, v7, LX/m;->b:LU/m;

    .line 202
    .line 203
    invoke-virtual {v10}, LU/m;->b()LU/n;

    .line 204
    .line 205
    .line 206
    move-result-object v10

    .line 207
    invoke-interface {v9, v8, v10}, LX/l;->a(Ljava/lang/Object;LU/n;)V

    .line 208
    .line 209
    .line 210
    :cond_4
    invoke-virtual {v5, v7}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_5
    iget-object v2, v0, Lb0/E;->m:Lb0/L;

    .line 215
    .line 216
    iget-boolean v3, v2, Lb0/L;->T:Z

    .line 217
    .line 218
    if-nez v3, :cond_7

    .line 219
    .line 220
    iget-object v3, v2, Lb0/L;->t:Landroid/os/Looper;

    .line 221
    .line 222
    invoke-virtual {v3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    invoke-virtual {v3}, Ljava/lang/Thread;->isAlive()Z

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    if-nez v3, :cond_6

    .line 231
    .line 232
    goto :goto_2

    .line 233
    :cond_6
    iput-boolean v8, v2, Lb0/L;->T:Z

    .line 234
    .line 235
    new-instance v3, LX/f;

    .line 236
    .line 237
    iget-object v4, v2, Lb0/L;->z:LX/B;

    .line 238
    .line 239
    invoke-direct {v3, v4}, LX/f;-><init>(LX/B;)V

    .line 240
    .line 241
    .line 242
    iget-object v4, v2, Lb0/L;->r:LX/D;

    .line 243
    .line 244
    const/4 v5, 0x7

    .line 245
    invoke-virtual {v4, v5, v3}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    invoke-virtual {v4}, LX/C;->b()V

    .line 250
    .line 251
    .line 252
    iget-wide v4, v2, Lb0/L;->E:J

    .line 253
    .line 254
    invoke-virtual {v3, v4, v5}, LX/f;->b(J)Z

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    goto :goto_3

    .line 259
    :cond_7
    :goto_2
    move v2, v8

    .line 260
    :goto_3
    if-nez v2, :cond_8

    .line 261
    .line 262
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 263
    .line 264
    new-instance v3, LA0/a;

    .line 265
    .line 266
    const/16 v4, 0x11

    .line 267
    .line 268
    invoke-direct {v3, v4}, LA0/a;-><init>(I)V

    .line 269
    .line 270
    .line 271
    const/16 v4, 0xa

    .line 272
    .line 273
    invoke-virtual {v2, v4, v3}, LX/n;->e(ILX/k;)V

    .line 274
    .line 275
    .line 276
    :cond_8
    iget-object v2, v0, Lb0/E;->n:LX/n;

    .line 277
    .line 278
    invoke-virtual {v2}, LX/n;->d()V

    .line 279
    .line 280
    .line 281
    iget-object v2, v0, Lb0/E;->k:LX/D;

    .line 282
    .line 283
    iget-object v2, v2, LX/D;->a:Landroid/os/Handler;

    .line 284
    .line 285
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    iget-object v2, v0, Lb0/E;->v:Lv0/d;

    .line 289
    .line 290
    iget-object v3, v0, Lb0/E;->t:Lc0/f;

    .line 291
    .line 292
    check-cast v2, Lv0/g;

    .line 293
    .line 294
    iget-object v2, v2, Lv0/g;->c:LE/i;

    .line 295
    .line 296
    iget-object v2, v2, LE/i;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 297
    .line 298
    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    :cond_9
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 303
    .line 304
    .line 305
    move-result v5

    .line 306
    if-eqz v5, :cond_a

    .line 307
    .line 308
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v5

    .line 312
    check-cast v5, Lv0/c;

    .line 313
    .line 314
    iget-object v6, v5, Lv0/c;->b:Lc0/f;

    .line 315
    .line 316
    if-ne v6, v3, :cond_9

    .line 317
    .line 318
    iput-boolean v8, v5, Lv0/c;->c:Z

    .line 319
    .line 320
    invoke-virtual {v2, v5}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    goto :goto_4

    .line 324
    :cond_a
    iget-object v2, v0, Lb0/E;->i0:Lb0/e0;

    .line 325
    .line 326
    iget-boolean v3, v2, Lb0/e0;->p:Z

    .line 327
    .line 328
    if-eqz v3, :cond_b

    .line 329
    .line 330
    invoke-virtual {v2}, Lb0/e0;->a()Lb0/e0;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    iput-object v2, v0, Lb0/E;->i0:Lb0/e0;

    .line 335
    .line 336
    :cond_b
    iget-object v2, v0, Lb0/E;->i0:Lb0/e0;

    .line 337
    .line 338
    invoke-static {v2, v8}, Lb0/E;->z(Lb0/e0;I)Lb0/e0;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    iput-object v2, v0, Lb0/E;->i0:Lb0/e0;

    .line 343
    .line 344
    iget-object v3, v2, Lb0/e0;->b:Lr0/B;

    .line 345
    .line 346
    invoke-virtual {v2, v3}, Lb0/e0;->c(Lr0/B;)Lb0/e0;

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    iput-object v2, v0, Lb0/E;->i0:Lb0/e0;

    .line 351
    .line 352
    iget-wide v3, v2, Lb0/e0;->s:J

    .line 353
    .line 354
    iput-wide v3, v2, Lb0/e0;->q:J

    .line 355
    .line 356
    iget-object v2, v0, Lb0/E;->i0:Lb0/e0;

    .line 357
    .line 358
    const-wide/16 v3, 0x0

    .line 359
    .line 360
    iput-wide v3, v2, Lb0/e0;->r:J

    .line 361
    .line 362
    iget-object v2, v0, Lb0/E;->t:Lc0/f;

    .line 363
    .line 364
    iget-object v3, v2, Lc0/f;->h:LX/D;

    .line 365
    .line 366
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 367
    .line 368
    .line 369
    new-instance v4, LL2/b0;

    .line 370
    .line 371
    const/16 v5, 0xd

    .line 372
    .line 373
    invoke-direct {v4, v5, v2}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v3, v4}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 377
    .line 378
    .line 379
    invoke-virtual {v0}, Lb0/E;->E()V

    .line 380
    .line 381
    .line 382
    iget-object v2, v0, Lb0/E;->U:Landroid/view/Surface;

    .line 383
    .line 384
    if-eqz v2, :cond_c

    .line 385
    .line 386
    invoke-virtual {v2}, Landroid/view/Surface;->release()V

    .line 387
    .line 388
    .line 389
    iput-object v1, v0, Lb0/E;->U:Landroid/view/Surface;

    .line 390
    .line 391
    :cond_c
    sget-object v1, LW/c;->b:Lv2/q;

    .line 392
    .line 393
    iput-boolean v8, v0, Lb0/E;->f0:Z

    .line 394
    .line 395
    return-void

    .line 396
    :catchall_0
    move-exception v0

    .line 397
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 398
    throw v0
.end method

.method public final c()Lr3/n;
    .locals 22

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p0

    .line 7
    .line 8
    iget-object v2, v1, Lr3/w;->e:Lb0/o;

    .line 9
    .line 10
    check-cast v2, Lb0/E;

    .line 11
    .line 12
    invoke-virtual {v2}, Lb0/E;->N()V

    .line 13
    .line 14
    .line 15
    iget-object v2, v2, Lb0/E;->i0:Lb0/e0;

    .line 16
    .line 17
    iget-object v2, v2, Lb0/e0;->i:Lu0/v;

    .line 18
    .line 19
    iget-object v2, v2, Lu0/v;->d:LU/a0;

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    :goto_0
    iget-object v5, v2, LU/a0;->a:Lv2/I;

    .line 23
    .line 24
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->size()I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-ge v4, v5, :cond_5

    .line 29
    .line 30
    iget-object v5, v2, LU/a0;->a:Lv2/I;

    .line 31
    .line 32
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    check-cast v5, LU/Z;

    .line 37
    .line 38
    iget-object v6, v5, LU/Z;->b:LU/U;

    .line 39
    .line 40
    iget v6, v6, LU/U;->c:I

    .line 41
    .line 42
    const/4 v7, 0x1

    .line 43
    if-ne v6, v7, :cond_4

    .line 44
    .line 45
    const/4 v6, 0x0

    .line 46
    :goto_1
    iget v7, v5, LU/Z;->a:I

    .line 47
    .line 48
    if-ge v6, v7, :cond_4

    .line 49
    .line 50
    iget-object v7, v5, LU/Z;->b:LU/U;

    .line 51
    .line 52
    iget-object v7, v7, LU/U;->d:[LU/p;

    .line 53
    .line 54
    aget-object v7, v7, v6

    .line 55
    .line 56
    iget-object v8, v5, LU/Z;->e:[Z

    .line 57
    .line 58
    aget-boolean v16, v8, v6

    .line 59
    .line 60
    new-instance v9, Lr3/g;

    .line 61
    .line 62
    int-to-long v10, v4

    .line 63
    int-to-long v12, v6

    .line 64
    iget-object v14, v7, LU/p;->b:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v15, v7, LU/p;->d:Ljava/lang/String;

    .line 67
    .line 68
    iget v8, v7, LU/p;->j:I

    .line 69
    .line 70
    const/4 v3, -0x1

    .line 71
    const/16 v17, 0x0

    .line 72
    .line 73
    move/from16 v21, v4

    .line 74
    .line 75
    if-eq v8, v3, :cond_0

    .line 76
    .line 77
    int-to-long v3, v8

    .line 78
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    goto :goto_2

    .line 83
    :cond_0
    move-object/from16 v3, v17

    .line 84
    .line 85
    :goto_2
    iget v4, v7, LU/p;->G:I

    .line 86
    .line 87
    const/4 v8, -0x1

    .line 88
    move-object/from16 v18, v9

    .line 89
    .line 90
    if-eq v4, v8, :cond_1

    .line 91
    .line 92
    int-to-long v8, v4

    .line 93
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    goto :goto_3

    .line 98
    :cond_1
    move-object/from16 v4, v17

    .line 99
    .line 100
    :goto_3
    iget v8, v7, LU/p;->F:I

    .line 101
    .line 102
    const/4 v9, -0x1

    .line 103
    if-eq v8, v9, :cond_2

    .line 104
    .line 105
    int-to-long v8, v8

    .line 106
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    move-object/from16 v19, v8

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_2
    move-object/from16 v19, v17

    .line 114
    .line 115
    :goto_4
    iget-object v7, v7, LU/p;->k:Ljava/lang/String;

    .line 116
    .line 117
    if-eqz v7, :cond_3

    .line 118
    .line 119
    move-object/from16 v20, v7

    .line 120
    .line 121
    move-object/from16 v17, v3

    .line 122
    .line 123
    move-object/from16 v9, v18

    .line 124
    .line 125
    :goto_5
    move-object/from16 v18, v4

    .line 126
    .line 127
    goto :goto_6

    .line 128
    :cond_3
    move-object/from16 v20, v17

    .line 129
    .line 130
    move-object/from16 v9, v18

    .line 131
    .line 132
    move-object/from16 v17, v3

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :goto_6
    invoke-direct/range {v9 .. v20}, Lr3/g;-><init>(JJLjava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    add-int/lit8 v6, v6, 0x1

    .line 142
    .line 143
    move/from16 v4, v21

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_4
    move/from16 v21, v4

    .line 147
    .line 148
    add-int/lit8 v4, v21, 0x1

    .line 149
    .line 150
    goto/16 :goto_0

    .line 151
    .line 152
    :cond_5
    new-instance v2, Lr3/n;

    .line 153
    .line 154
    invoke-direct {v2, v0}, Lr3/n;-><init>(Ljava/util/List;)V

    .line 155
    .line 156
    .line 157
    return-object v2
.end method

.method public final d(JJ)V
    .locals 9

    .line 1
    const-string v0, ")"

    .line 2
    .line 3
    iget-object v1, p0, Lr3/w;->f:Lu0/p;

    .line 4
    .line 5
    if-eqz v1, :cond_5

    .line 6
    .line 7
    iget-object v2, p0, Lr3/w;->e:Lb0/o;

    .line 8
    .line 9
    check-cast v2, Lb0/E;

    .line 10
    .line 11
    invoke-virtual {v2}, Lb0/E;->N()V

    .line 12
    .line 13
    .line 14
    iget-object v2, v2, Lb0/E;->i0:Lb0/e0;

    .line 15
    .line 16
    iget-object v2, v2, Lb0/e0;->i:Lu0/v;

    .line 17
    .line 18
    iget-object v2, v2, Lu0/v;->d:LU/a0;

    .line 19
    .line 20
    const-wide/16 v3, 0x0

    .line 21
    .line 22
    cmp-long v5, p1, v3

    .line 23
    .line 24
    if-ltz v5, :cond_4

    .line 25
    .line 26
    iget-object v5, v2, LU/a0;->a:Lv2/I;

    .line 27
    .line 28
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->size()I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    int-to-long v5, v5

    .line 33
    cmp-long v5, p1, v5

    .line 34
    .line 35
    if-gez v5, :cond_4

    .line 36
    .line 37
    iget-object v2, v2, LU/a0;->a:Lv2/I;

    .line 38
    .line 39
    long-to-int v5, p1

    .line 40
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, LU/Z;

    .line 45
    .line 46
    iget-object v5, v2, LU/Z;->b:LU/U;

    .line 47
    .line 48
    iget v6, v2, LU/Z;->a:I

    .line 49
    .line 50
    iget v7, v5, LU/U;->c:I

    .line 51
    .line 52
    const/4 v8, 0x1

    .line 53
    if-ne v7, v8, :cond_3

    .line 54
    .line 55
    cmp-long p1, p3, v3

    .line 56
    .line 57
    if-ltz p1, :cond_2

    .line 58
    .line 59
    long-to-int p1, p3

    .line 60
    if-ge p1, v6, :cond_2

    .line 61
    .line 62
    new-instance p2, LU/V;

    .line 63
    .line 64
    invoke-direct {p2, v5, p1}, LU/V;-><init>(LU/U;I)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p2, LU/V;->a:LU/U;

    .line 68
    .line 69
    iget-object v2, v1, Lu0/p;->c:Ljava/lang/Object;

    .line 70
    .line 71
    monitor-enter v2

    .line 72
    :try_start_0
    iget-object p3, v1, Lu0/p;->f:Lu0/j;

    .line 73
    .line 74
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 75
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    new-instance p4, Lu0/i;

    .line 79
    .line 80
    invoke-direct {p4, p3}, Lu0/i;-><init>(Lu0/j;)V

    .line 81
    .line 82
    .line 83
    iget p3, p1, LU/U;->c:I

    .line 84
    .line 85
    iget-object v0, p4, LU/X;->u:Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_1

    .line 100
    .line 101
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    check-cast v2, LU/V;

    .line 106
    .line 107
    iget-object v2, v2, LU/V;->a:LU/U;

    .line 108
    .line 109
    iget v2, v2, LU/U;->c:I

    .line 110
    .line 111
    if-ne v2, p3, :cond_0

    .line 112
    .line 113
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_1
    iget-object p3, p4, LU/X;->u:Ljava/util/HashMap;

    .line 118
    .line 119
    invoke-virtual {p3, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    new-instance p1, Lu0/j;

    .line 123
    .line 124
    invoke-direct {p1, p4}, Lu0/j;-><init>(Lu0/i;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, p1}, Lu0/p;->h(Lu0/j;)V

    .line 128
    .line 129
    .line 130
    new-instance p2, Lu0/i;

    .line 131
    .line 132
    iget-object p3, v1, Lu0/p;->c:Ljava/lang/Object;

    .line 133
    .line 134
    monitor-enter p3

    .line 135
    :try_start_1
    iget-object p4, v1, Lu0/p;->f:Lu0/j;

    .line 136
    .line 137
    monitor-exit p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 138
    invoke-direct {p2, p4}, Lu0/i;-><init>(Lu0/j;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2, p1}, LU/X;->a(LU/Y;)V

    .line 142
    .line 143
    .line 144
    new-instance p1, Lu0/j;

    .line 145
    .line 146
    invoke-direct {p1, p2}, Lu0/j;-><init>(Lu0/i;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, p1}, Lu0/p;->h(Lu0/j;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :catchall_0
    move-exception p1

    .line 154
    :try_start_2
    monitor-exit p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 155
    throw p1

    .line 156
    :catchall_1
    move-exception p1

    .line 157
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 158
    throw p1

    .line 159
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 160
    .line 161
    new-instance p2, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    const-string v1, "Cannot select audio track: trackIndex "

    .line 164
    .line 165
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p2, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    const-string p3, " is out of bounds (available tracks in group: "

    .line 172
    .line 173
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw p1

    .line 190
    :cond_3
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 191
    .line 192
    new-instance p4, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    const-string v1, "Cannot select audio track: group at index "

    .line 195
    .line 196
    invoke-direct {p4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p4, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    const-string p1, " is not an audio track (type: "

    .line 203
    .line 204
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    iget-object p1, v2, LU/Z;->b:LU/U;

    .line 208
    .line 209
    iget p1, p1, LU/U;->c:I

    .line 210
    .line 211
    invoke-static {p4, p1, v0}, Lq/a;->e(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    invoke-direct {p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    throw p3

    .line 219
    :cond_4
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 220
    .line 221
    new-instance p4, Ljava/lang/StringBuilder;

    .line 222
    .line 223
    const-string v1, "Cannot select audio track: groupIndex "

    .line 224
    .line 225
    invoke-direct {p4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p4, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    const-string p1, " is out of bounds (available groups: "

    .line 232
    .line 233
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    iget-object p1, v2, LU/a0;->a:Lv2/I;

    .line 237
    .line 238
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    invoke-direct {p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw p3

    .line 256
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 257
    .line 258
    const-string p2, "Cannot select audio track: track selector is null"

    .line 259
    .line 260
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    throw p1
.end method

.method public final e(Z)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x2

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    move p1, v0

    .line 7
    :goto_0
    iget-object v1, p0, Lr3/w;->e:Lb0/o;

    .line 8
    .line 9
    check-cast v1, Lb0/E;

    .line 10
    .line 11
    iget-object v2, v1, Lb0/E;->n:LX/n;

    .line 12
    .line 13
    invoke-virtual {v1}, Lb0/E;->N()V

    .line 14
    .line 15
    .line 16
    iget v3, v1, Lb0/E;->I:I

    .line 17
    .line 18
    if-eq v3, p1, :cond_1

    .line 19
    .line 20
    iput p1, v1, Lb0/E;->I:I

    .line 21
    .line 22
    iget-object v3, v1, Lb0/E;->m:Lb0/L;

    .line 23
    .line 24
    iget-object v3, v3, Lb0/L;->r:LX/D;

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {}, LX/D;->b()LX/C;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    iget-object v3, v3, LX/D;->a:Landroid/os/Handler;

    .line 34
    .line 35
    const/16 v5, 0xb

    .line 36
    .line 37
    invoke-virtual {v3, v5, p1, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, v4, LX/C;->a:Landroid/os/Message;

    .line 42
    .line 43
    invoke-virtual {v4}, LX/C;->b()V

    .line 44
    .line 45
    .line 46
    new-instance v0, Lb0/u;

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    invoke-direct {v0, p1, v3}, Lb0/u;-><init>(II)V

    .line 50
    .line 51
    .line 52
    const/16 p1, 0x8

    .line 53
    .line 54
    invoke-virtual {v2, p1, v0}, LX/n;->c(ILX/k;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Lb0/E;->J()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, LX/n;->b()V

    .line 61
    .line 62
    .line 63
    :cond_1
    return-void
.end method

.method public final f(D)V
    .locals 9

    .line 1
    new-instance v0, LU/J;

    .line 2
    .line 3
    double-to-float p1, p1

    .line 4
    invoke-direct {v0, p1}, LU/J;-><init>(F)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lr3/w;->e:Lb0/o;

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    check-cast v1, Lb0/E;

    .line 11
    .line 12
    invoke-virtual {v1}, Lb0/E;->N()V

    .line 13
    .line 14
    .line 15
    iget-object p1, v1, Lb0/E;->i0:Lb0/e0;

    .line 16
    .line 17
    iget-object p1, p1, Lb0/e0;->o:LU/J;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, LU/J;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p1, v1, Lb0/E;->i0:Lb0/e0;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lb0/e0;->g(LU/J;)Lb0/e0;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget p1, v1, Lb0/E;->J:I

    .line 33
    .line 34
    add-int/lit8 p1, p1, 0x1

    .line 35
    .line 36
    iput p1, v1, Lb0/E;->J:I

    .line 37
    .line 38
    iget-object p1, v1, Lb0/E;->m:Lb0/L;

    .line 39
    .line 40
    iget-object p1, p1, Lb0/L;->r:LX/D;

    .line 41
    .line 42
    const/4 p2, 0x4

    .line 43
    invoke-virtual {p1, p2, v0}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, LX/C;->b()V

    .line 48
    .line 49
    .line 50
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    const/4 v8, -0x1

    .line 56
    const/4 v3, 0x0

    .line 57
    const/4 v4, 0x0

    .line 58
    const/4 v5, 0x5

    .line 59
    invoke-virtual/range {v1 .. v8}, Lb0/E;->L(Lb0/e0;IZIJI)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final g(D)V
    .locals 3

    .line 1
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->min(DD)D

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(DD)D

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    double-to-float p1, p1

    .line 14
    iget-object p2, p0, Lr3/w;->e:Lb0/o;

    .line 15
    .line 16
    check-cast p2, Lb0/E;

    .line 17
    .line 18
    invoke-virtual {p2}, Lb0/E;->N()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    const/high16 v1, 0x3f800000    # 1.0f

    .line 23
    .line 24
    invoke-static {p1, v0, v1}, LX/G;->i(FFF)F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    iget v0, p2, Lb0/E;->a0:F

    .line 29
    .line 30
    cmpl-float v0, v0, p1

    .line 31
    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iput p1, p2, Lb0/E;->a0:F

    .line 36
    .line 37
    iget-object v0, p2, Lb0/E;->m:Lb0/L;

    .line 38
    .line 39
    iget-object v0, v0, Lb0/L;->r:LX/D;

    .line 40
    .line 41
    const/16 v1, 0x20

    .line 42
    .line 43
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v0, v1, v2}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, LX/C;->b()V

    .line 52
    .line 53
    .line 54
    iget-object p2, p2, Lb0/E;->n:LX/n;

    .line 55
    .line 56
    new-instance v0, Lb0/t;

    .line 57
    .line 58
    invoke-direct {v0, p1}, Lb0/t;-><init>(F)V

    .line 59
    .line 60
    .line 61
    const/16 p1, 0x16

    .line 62
    .line 63
    invoke-virtual {p2, p1, v0}, LX/n;->e(ILX/k;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method
