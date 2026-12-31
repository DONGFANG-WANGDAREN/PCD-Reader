.class public final Lio/flutter/view/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX2/l;
.implements LX2/m;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/flutter/view/c;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/nio/ByteBuffer;[Ljava/lang/String;[Ljava/nio/ByteBuffer;)V
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 6
    .line 7
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    array-length v2, v1

    .line 11
    const/4 v4, 0x0

    .line 12
    :goto_0
    if-ge v4, v2, :cond_0

    .line 13
    .line 14
    aget-object v5, v1, v4

    .line 15
    .line 16
    sget-object v6, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 17
    .line 18
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v4, v4, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object/from16 v4, p0

    .line 25
    .line 26
    iget-object v2, v4, Lio/flutter/view/c;->a:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, Lio/flutter/view/o;

    .line 29
    .line 30
    iget-object v5, v2, Lio/flutter/view/o;->g:Ljava/util/HashMap;

    .line 31
    .line 32
    iget-object v6, v2, Lio/flutter/view/o;->e:Lio/flutter/plugin/platform/k;

    .line 33
    .line 34
    iget-object v7, v2, Lio/flutter/view/o;->q:Ljava/util/ArrayList;

    .line 35
    .line 36
    new-instance v8, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 42
    .line 43
    .line 44
    move-result v9

    .line 45
    const/16 v11, 0x10

    .line 46
    .line 47
    const/4 v12, 0x1

    .line 48
    const/4 v15, 0x0

    .line 49
    if-eqz v9, :cond_10

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 52
    .line 53
    .line 54
    move-result v9

    .line 55
    invoke-virtual {v2, v9}, Lio/flutter/view/o;->c(I)Lio/flutter/view/n;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    iget-object v3, v9, Lio/flutter/view/n;->X:Ljava/util/ArrayList;

    .line 60
    .line 61
    iget-object v14, v9, Lio/flutter/view/n;->a:Lio/flutter/view/o;

    .line 62
    .line 63
    iput-boolean v12, v9, Lio/flutter/view/n;->H:Z

    .line 64
    .line 65
    iget-object v13, v9, Lio/flutter/view/n;->r:Ljava/lang/String;

    .line 66
    .line 67
    iput-object v13, v9, Lio/flutter/view/n;->N:Ljava/lang/String;

    .line 68
    .line 69
    iget-object v13, v9, Lio/flutter/view/n;->p:Ljava/lang/String;

    .line 70
    .line 71
    iput-object v13, v9, Lio/flutter/view/n;->O:Ljava/lang/String;

    .line 72
    .line 73
    iget-wide v12, v9, Lio/flutter/view/n;->c:J

    .line 74
    .line 75
    iput-wide v12, v9, Lio/flutter/view/n;->I:J

    .line 76
    .line 77
    iget v12, v9, Lio/flutter/view/n;->d:I

    .line 78
    .line 79
    iput v12, v9, Lio/flutter/view/n;->J:I

    .line 80
    .line 81
    iget v12, v9, Lio/flutter/view/n;->g:I

    .line 82
    .line 83
    iput v12, v9, Lio/flutter/view/n;->K:I

    .line 84
    .line 85
    iget v12, v9, Lio/flutter/view/n;->h:I

    .line 86
    .line 87
    iput v12, v9, Lio/flutter/view/n;->L:I

    .line 88
    .line 89
    iget v12, v9, Lio/flutter/view/n;->l:F

    .line 90
    .line 91
    iput v12, v9, Lio/flutter/view/n;->M:F

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getLong()J

    .line 94
    .line 95
    .line 96
    move-result-wide v12

    .line 97
    iput-wide v12, v9, Lio/flutter/view/n;->c:J

    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 100
    .line 101
    .line 102
    move-result v12

    .line 103
    iput v12, v9, Lio/flutter/view/n;->d:I

    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    iput v12, v9, Lio/flutter/view/n;->e:I

    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 112
    .line 113
    .line 114
    move-result v12

    .line 115
    iput v12, v9, Lio/flutter/view/n;->f:I

    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 118
    .line 119
    .line 120
    move-result v12

    .line 121
    iput v12, v9, Lio/flutter/view/n;->g:I

    .line 122
    .line 123
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 124
    .line 125
    .line 126
    move-result v12

    .line 127
    iput v12, v9, Lio/flutter/view/n;->h:I

    .line 128
    .line 129
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 130
    .line 131
    .line 132
    move-result v12

    .line 133
    iput v12, v9, Lio/flutter/view/n;->i:I

    .line 134
    .line 135
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 136
    .line 137
    .line 138
    move-result v12

    .line 139
    iput v12, v9, Lio/flutter/view/n;->j:I

    .line 140
    .line 141
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 142
    .line 143
    .line 144
    move-result v12

    .line 145
    iput v12, v9, Lio/flutter/view/n;->k:I

    .line 146
    .line 147
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 151
    .line 152
    .line 153
    move-result v12

    .line 154
    iput v12, v9, Lio/flutter/view/n;->l:F

    .line 155
    .line 156
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 157
    .line 158
    .line 159
    move-result v12

    .line 160
    iput v12, v9, Lio/flutter/view/n;->m:F

    .line 161
    .line 162
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 163
    .line 164
    .line 165
    move-result v12

    .line 166
    iput v12, v9, Lio/flutter/view/n;->n:F

    .line 167
    .line 168
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 169
    .line 170
    .line 171
    move-result v12

    .line 172
    iput v12, v9, Lio/flutter/view/n;->E:I

    .line 173
    .line 174
    invoke-static/range {p1 .. p2}, Lio/flutter/view/o;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v12

    .line 178
    iput-object v12, v9, Lio/flutter/view/n;->o:Ljava/lang/String;

    .line 179
    .line 180
    invoke-static/range {p1 .. p2}, Lio/flutter/view/o;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v12

    .line 184
    iput-object v12, v9, Lio/flutter/view/n;->p:Ljava/lang/String;

    .line 185
    .line 186
    invoke-static {v0, v1}, Lio/flutter/view/n;->d(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 187
    .line 188
    .line 189
    move-result-object v12

    .line 190
    iput-object v12, v9, Lio/flutter/view/n;->q:Ljava/util/ArrayList;

    .line 191
    .line 192
    invoke-static/range {p1 .. p2}, Lio/flutter/view/o;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v12

    .line 196
    iput-object v12, v9, Lio/flutter/view/n;->r:Ljava/lang/String;

    .line 197
    .line 198
    invoke-static {v0, v1}, Lio/flutter/view/n;->d(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 199
    .line 200
    .line 201
    move-result-object v12

    .line 202
    iput-object v12, v9, Lio/flutter/view/n;->s:Ljava/util/List;

    .line 203
    .line 204
    invoke-static/range {p1 .. p2}, Lio/flutter/view/o;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v12

    .line 208
    iput-object v12, v9, Lio/flutter/view/n;->t:Ljava/lang/String;

    .line 209
    .line 210
    invoke-static {v0, v1}, Lio/flutter/view/n;->d(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 211
    .line 212
    .line 213
    move-result-object v12

    .line 214
    iput-object v12, v9, Lio/flutter/view/n;->u:Ljava/util/ArrayList;

    .line 215
    .line 216
    invoke-static/range {p1 .. p2}, Lio/flutter/view/o;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v12

    .line 220
    iput-object v12, v9, Lio/flutter/view/n;->v:Ljava/lang/String;

    .line 221
    .line 222
    invoke-static {v0, v1}, Lio/flutter/view/n;->d(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 223
    .line 224
    .line 225
    move-result-object v12

    .line 226
    iput-object v12, v9, Lio/flutter/view/n;->w:Ljava/util/ArrayList;

    .line 227
    .line 228
    invoke-static/range {p1 .. p2}, Lio/flutter/view/o;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v12

    .line 232
    iput-object v12, v9, Lio/flutter/view/n;->x:Ljava/lang/String;

    .line 233
    .line 234
    invoke-static {v0, v1}, Lio/flutter/view/n;->d(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 235
    .line 236
    .line 237
    move-result-object v12

    .line 238
    iput-object v12, v9, Lio/flutter/view/n;->y:Ljava/util/ArrayList;

    .line 239
    .line 240
    invoke-static/range {p1 .. p2}, Lio/flutter/view/o;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v12

    .line 244
    iput-object v12, v9, Lio/flutter/view/n;->z:Ljava/lang/String;

    .line 245
    .line 246
    invoke-static/range {p1 .. p2}, Lio/flutter/view/o;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v12

    .line 250
    iput-object v12, v9, Lio/flutter/view/n;->A:Ljava/lang/String;

    .line 251
    .line 252
    invoke-static/range {p1 .. p2}, Lio/flutter/view/o;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v12

    .line 256
    iput-object v12, v9, Lio/flutter/view/n;->B:Ljava/lang/String;

    .line 257
    .line 258
    invoke-static/range {p1 .. p2}, Lio/flutter/view/o;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v12

    .line 262
    iput-object v12, v9, Lio/flutter/view/n;->C:Ljava/lang/String;

    .line 263
    .line 264
    invoke-static/range {p1 .. p2}, Lio/flutter/view/o;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v12

    .line 268
    iput-object v12, v9, Lio/flutter/view/n;->D:Ljava/lang/String;

    .line 269
    .line 270
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 271
    .line 272
    .line 273
    move-result v12

    .line 274
    iput v12, v9, Lio/flutter/view/n;->F:I

    .line 275
    .line 276
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 280
    .line 281
    .line 282
    move-result v12

    .line 283
    iput v12, v9, Lio/flutter/view/n;->P:F

    .line 284
    .line 285
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 286
    .line 287
    .line 288
    move-result v12

    .line 289
    iput v12, v9, Lio/flutter/view/n;->Q:F

    .line 290
    .line 291
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 292
    .line 293
    .line 294
    move-result v12

    .line 295
    iput v12, v9, Lio/flutter/view/n;->R:F

    .line 296
    .line 297
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 298
    .line 299
    .line 300
    move-result v12

    .line 301
    iput v12, v9, Lio/flutter/view/n;->S:F

    .line 302
    .line 303
    iget-object v12, v9, Lio/flutter/view/n;->T:[F

    .line 304
    .line 305
    if-nez v12, :cond_1

    .line 306
    .line 307
    new-array v12, v11, [F

    .line 308
    .line 309
    :cond_1
    const/4 v13, 0x0

    .line 310
    :goto_2
    if-ge v13, v11, :cond_2

    .line 311
    .line 312
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 313
    .line 314
    .line 315
    move-result v17

    .line 316
    aput v17, v12, v13

    .line 317
    .line 318
    add-int/lit8 v13, v13, 0x1

    .line 319
    .line 320
    goto :goto_2

    .line 321
    :cond_2
    iput-object v12, v9, Lio/flutter/view/n;->T:[F

    .line 322
    .line 323
    iget-object v12, v9, Lio/flutter/view/n;->U:[F

    .line 324
    .line 325
    if-nez v12, :cond_3

    .line 326
    .line 327
    new-array v12, v11, [F

    .line 328
    .line 329
    :cond_3
    const/4 v13, 0x0

    .line 330
    :goto_3
    if-ge v13, v11, :cond_4

    .line 331
    .line 332
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 333
    .line 334
    .line 335
    move-result v17

    .line 336
    aput v17, v12, v13

    .line 337
    .line 338
    add-int/lit8 v13, v13, 0x1

    .line 339
    .line 340
    goto :goto_3

    .line 341
    :cond_4
    iput-object v12, v9, Lio/flutter/view/n;->U:[F

    .line 342
    .line 343
    const/4 v11, 0x1

    .line 344
    iput-boolean v11, v9, Lio/flutter/view/n;->b0:Z

    .line 345
    .line 346
    iput-boolean v11, v9, Lio/flutter/view/n;->d0:Z

    .line 347
    .line 348
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 349
    .line 350
    .line 351
    move-result v11

    .line 352
    iget-object v12, v9, Lio/flutter/view/n;->W:Ljava/util/ArrayList;

    .line 353
    .line 354
    invoke-virtual {v12}, Ljava/util/ArrayList;->clear()V

    .line 355
    .line 356
    .line 357
    const/4 v13, 0x0

    .line 358
    :goto_4
    if-ge v13, v11, :cond_5

    .line 359
    .line 360
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 361
    .line 362
    .line 363
    move-result v10

    .line 364
    invoke-virtual {v14, v10}, Lio/flutter/view/o;->c(I)Lio/flutter/view/n;

    .line 365
    .line 366
    .line 367
    move-result-object v10

    .line 368
    iput-object v9, v10, Lio/flutter/view/n;->V:Lio/flutter/view/n;

    .line 369
    .line 370
    invoke-virtual {v12, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    add-int/lit8 v13, v13, 0x1

    .line 374
    .line 375
    goto :goto_4

    .line 376
    :cond_5
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 377
    .line 378
    .line 379
    move-result v10

    .line 380
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 381
    .line 382
    .line 383
    const/4 v11, 0x0

    .line 384
    :goto_5
    if-ge v11, v10, :cond_6

    .line 385
    .line 386
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 387
    .line 388
    .line 389
    move-result v12

    .line 390
    invoke-virtual {v14, v12}, Lio/flutter/view/o;->c(I)Lio/flutter/view/n;

    .line 391
    .line 392
    .line 393
    move-result-object v12

    .line 394
    iput-object v9, v12, Lio/flutter/view/n;->V:Lio/flutter/view/n;

    .line 395
    .line 396
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    add-int/lit8 v11, v11, 0x1

    .line 400
    .line 401
    goto :goto_5

    .line 402
    :cond_6
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 403
    .line 404
    .line 405
    move-result v3

    .line 406
    if-nez v3, :cond_8

    .line 407
    .line 408
    iput-object v15, v9, Lio/flutter/view/n;->Y:Ljava/util/ArrayList;

    .line 409
    .line 410
    :cond_7
    const/16 v3, 0xe

    .line 411
    .line 412
    goto :goto_9

    .line 413
    :cond_8
    iget-object v10, v9, Lio/flutter/view/n;->Y:Ljava/util/ArrayList;

    .line 414
    .line 415
    if-nez v10, :cond_9

    .line 416
    .line 417
    new-instance v10, Ljava/util/ArrayList;

    .line 418
    .line 419
    invoke-direct {v10, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 420
    .line 421
    .line 422
    iput-object v10, v9, Lio/flutter/view/n;->Y:Ljava/util/ArrayList;

    .line 423
    .line 424
    goto :goto_6

    .line 425
    :cond_9
    invoke-virtual {v10}, Ljava/util/ArrayList;->clear()V

    .line 426
    .line 427
    .line 428
    :goto_6
    const/4 v10, 0x0

    .line 429
    :goto_7
    if-ge v10, v3, :cond_7

    .line 430
    .line 431
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 432
    .line 433
    .line 434
    move-result v11

    .line 435
    invoke-virtual {v14, v11}, Lio/flutter/view/o;->b(I)Lio/flutter/view/k;

    .line 436
    .line 437
    .line 438
    move-result-object v11

    .line 439
    iget v12, v11, Lio/flutter/view/k;->c:I

    .line 440
    .line 441
    const/4 v13, 0x1

    .line 442
    if-ne v12, v13, :cond_a

    .line 443
    .line 444
    iput-object v11, v9, Lio/flutter/view/n;->Z:Lio/flutter/view/k;

    .line 445
    .line 446
    goto :goto_8

    .line 447
    :cond_a
    const/4 v13, 0x2

    .line 448
    if-ne v12, v13, :cond_b

    .line 449
    .line 450
    iput-object v11, v9, Lio/flutter/view/n;->a0:Lio/flutter/view/k;

    .line 451
    .line 452
    goto :goto_8

    .line 453
    :cond_b
    iget-object v12, v9, Lio/flutter/view/n;->Y:Ljava/util/ArrayList;

    .line 454
    .line 455
    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    :goto_8
    iget-object v12, v9, Lio/flutter/view/n;->Y:Ljava/util/ArrayList;

    .line 459
    .line 460
    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 461
    .line 462
    .line 463
    add-int/lit8 v10, v10, 0x1

    .line 464
    .line 465
    goto :goto_7

    .line 466
    :goto_9
    invoke-virtual {v9, v3}, Lio/flutter/view/n;->h(I)Z

    .line 467
    .line 468
    .line 469
    move-result v3

    .line 470
    if-eqz v3, :cond_c

    .line 471
    .line 472
    goto/16 :goto_1

    .line 473
    .line 474
    :cond_c
    const/4 v3, 0x6

    .line 475
    invoke-virtual {v9, v3}, Lio/flutter/view/n;->h(I)Z

    .line 476
    .line 477
    .line 478
    move-result v3

    .line 479
    if-eqz v3, :cond_d

    .line 480
    .line 481
    iput-object v9, v2, Lio/flutter/view/o;->n:Lio/flutter/view/n;

    .line 482
    .line 483
    :cond_d
    iget-boolean v3, v9, Lio/flutter/view/n;->H:Z

    .line 484
    .line 485
    if-eqz v3, :cond_e

    .line 486
    .line 487
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 488
    .line 489
    .line 490
    :cond_e
    iget v3, v9, Lio/flutter/view/n;->i:I

    .line 491
    .line 492
    const/4 v10, -0x1

    .line 493
    if-eq v3, v10, :cond_f

    .line 494
    .line 495
    invoke-interface {v6, v3}, Lio/flutter/plugin/platform/k;->r(I)Z

    .line 496
    .line 497
    .line 498
    move-result v3

    .line 499
    if-nez v3, :cond_f

    .line 500
    .line 501
    iget v3, v9, Lio/flutter/view/n;->i:I

    .line 502
    .line 503
    invoke-interface {v6, v3}, Lio/flutter/plugin/platform/k;->A(I)Landroid/view/View;

    .line 504
    .line 505
    .line 506
    move-result-object v3

    .line 507
    if-eqz v3, :cond_f

    .line 508
    .line 509
    const/4 v9, 0x0

    .line 510
    invoke-virtual {v3, v9}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 511
    .line 512
    .line 513
    goto/16 :goto_1

    .line 514
    .line 515
    :cond_f
    const/4 v9, 0x0

    .line 516
    goto/16 :goto_1

    .line 517
    .line 518
    :cond_10
    const/4 v9, 0x0

    .line 519
    new-instance v0, Ljava/util/HashSet;

    .line 520
    .line 521
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 522
    .line 523
    .line 524
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 525
    .line 526
    .line 527
    move-result-object v1

    .line 528
    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v1

    .line 532
    check-cast v1, Lio/flutter/view/n;

    .line 533
    .line 534
    new-instance v3, Ljava/util/ArrayList;

    .line 535
    .line 536
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 537
    .line 538
    .line 539
    if-eqz v1, :cond_11

    .line 540
    .line 541
    new-array v10, v11, [F

    .line 542
    .line 543
    invoke-static {v10, v9}, Landroid/opengl/Matrix;->setIdentityM([FI)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v1, v10, v0, v9, v9}, Lio/flutter/view/n;->l([FLjava/util/HashSet;ZZ)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v1, v3}, Lio/flutter/view/n;->a(Ljava/util/ArrayList;)V

    .line 550
    .line 551
    .line 552
    :cond_11
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 553
    .line 554
    .line 555
    move-result-object v1

    .line 556
    move-object v9, v15

    .line 557
    :cond_12
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 558
    .line 559
    .line 560
    move-result v10

    .line 561
    if-eqz v10, :cond_13

    .line 562
    .line 563
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v10

    .line 567
    check-cast v10, Lio/flutter/view/n;

    .line 568
    .line 569
    iget v12, v10, Lio/flutter/view/n;->b:I

    .line 570
    .line 571
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 572
    .line 573
    .line 574
    move-result-object v12

    .line 575
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 576
    .line 577
    .line 578
    move-result v12

    .line 579
    if-nez v12, :cond_12

    .line 580
    .line 581
    move-object v9, v10

    .line 582
    goto :goto_a

    .line 583
    :cond_13
    if-nez v9, :cond_14

    .line 584
    .line 585
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 586
    .line 587
    .line 588
    move-result v1

    .line 589
    if-nez v1, :cond_14

    .line 590
    .line 591
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 592
    .line 593
    .line 594
    move-result v1

    .line 595
    const/16 v16, 0x1

    .line 596
    .line 597
    add-int/lit8 v1, v1, -0x1

    .line 598
    .line 599
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    move-object v9, v1

    .line 604
    check-cast v9, Lio/flutter/view/n;

    .line 605
    .line 606
    :cond_14
    const/16 v1, 0x1c

    .line 607
    .line 608
    if-eqz v9, :cond_18

    .line 609
    .line 610
    iget v10, v9, Lio/flutter/view/n;->b:I

    .line 611
    .line 612
    iget v12, v2, Lio/flutter/view/o;->r:I

    .line 613
    .line 614
    if-ne v10, v12, :cond_15

    .line 615
    .line 616
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 617
    .line 618
    .line 619
    move-result v10

    .line 620
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 621
    .line 622
    .line 623
    move-result v12

    .line 624
    if-eq v10, v12, :cond_18

    .line 625
    .line 626
    :cond_15
    iget v10, v9, Lio/flutter/view/n;->b:I

    .line 627
    .line 628
    iput v10, v2, Lio/flutter/view/o;->r:I

    .line 629
    .line 630
    invoke-virtual {v9}, Lio/flutter/view/n;->c()Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    move-result-object v10

    .line 634
    if-nez v10, :cond_16

    .line 635
    .line 636
    const-string v10, " "

    .line 637
    .line 638
    :cond_16
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 639
    .line 640
    if-lt v12, v1, :cond_17

    .line 641
    .line 642
    iget-object v9, v2, Lio/flutter/view/o;->a:Landroid/view/View;

    .line 643
    .line 644
    invoke-static {v9, v10}, LP2/a;->l(Landroid/view/View;Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    goto :goto_b

    .line 648
    :cond_17
    iget v9, v9, Lio/flutter/view/n;->b:I

    .line 649
    .line 650
    const/16 v12, 0x20

    .line 651
    .line 652
    invoke-virtual {v2, v9, v12}, Lio/flutter/view/o;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 653
    .line 654
    .line 655
    move-result-object v9

    .line 656
    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 657
    .line 658
    .line 659
    move-result-object v12

    .line 660
    invoke-interface {v12, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 661
    .line 662
    .line 663
    invoke-virtual {v2, v9}, Lio/flutter/view/o;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 664
    .line 665
    .line 666
    :cond_18
    :goto_b
    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    .line 667
    .line 668
    .line 669
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 670
    .line 671
    .line 672
    move-result-object v3

    .line 673
    :goto_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 674
    .line 675
    .line 676
    move-result v9

    .line 677
    if-eqz v9, :cond_19

    .line 678
    .line 679
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 680
    .line 681
    .line 682
    move-result-object v9

    .line 683
    check-cast v9, Lio/flutter/view/n;

    .line 684
    .line 685
    iget v9, v9, Lio/flutter/view/n;->b:I

    .line 686
    .line 687
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 688
    .line 689
    .line 690
    move-result-object v9

    .line 691
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 692
    .line 693
    .line 694
    goto :goto_c

    .line 695
    :cond_19
    invoke-virtual {v5}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 696
    .line 697
    .line 698
    move-result-object v3

    .line 699
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 700
    .line 701
    .line 702
    move-result-object v3

    .line 703
    :goto_d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 704
    .line 705
    .line 706
    move-result v5

    .line 707
    const/4 v7, 0x4

    .line 708
    if-eqz v5, :cond_20

    .line 709
    .line 710
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v5

    .line 714
    check-cast v5, Ljava/util/Map$Entry;

    .line 715
    .line 716
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 717
    .line 718
    .line 719
    move-result-object v5

    .line 720
    check-cast v5, Lio/flutter/view/n;

    .line 721
    .line 722
    invoke-virtual {v0, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 723
    .line 724
    .line 725
    move-result v9

    .line 726
    if-nez v9, :cond_1f

    .line 727
    .line 728
    iput-object v15, v5, Lio/flutter/view/n;->V:Lio/flutter/view/n;

    .line 729
    .line 730
    iget v9, v5, Lio/flutter/view/n;->i:I

    .line 731
    .line 732
    const/high16 v10, 0x10000

    .line 733
    .line 734
    const/4 v12, -0x1

    .line 735
    if-eq v9, v12, :cond_1a

    .line 736
    .line 737
    iget-object v9, v2, Lio/flutter/view/o;->j:Ljava/lang/Integer;

    .line 738
    .line 739
    if-eqz v9, :cond_1a

    .line 740
    .line 741
    iget-object v12, v2, Lio/flutter/view/o;->d:Lio/flutter/view/AccessibilityViewEmbedder;

    .line 742
    .line 743
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 744
    .line 745
    .line 746
    move-result v9

    .line 747
    invoke-virtual {v12, v9}, Lio/flutter/view/AccessibilityViewEmbedder;->platformViewOfNode(I)Landroid/view/View;

    .line 748
    .line 749
    .line 750
    move-result-object v9

    .line 751
    iget v12, v5, Lio/flutter/view/n;->i:I

    .line 752
    .line 753
    invoke-interface {v6, v12}, Lio/flutter/plugin/platform/k;->A(I)Landroid/view/View;

    .line 754
    .line 755
    .line 756
    move-result-object v12

    .line 757
    if-ne v9, v12, :cond_1a

    .line 758
    .line 759
    iget-object v9, v2, Lio/flutter/view/o;->j:Ljava/lang/Integer;

    .line 760
    .line 761
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 762
    .line 763
    .line 764
    move-result v9

    .line 765
    invoke-virtual {v2, v9, v10}, Lio/flutter/view/o;->h(II)V

    .line 766
    .line 767
    .line 768
    iput-object v15, v2, Lio/flutter/view/o;->j:Ljava/lang/Integer;

    .line 769
    .line 770
    :cond_1a
    iget v9, v5, Lio/flutter/view/n;->i:I

    .line 771
    .line 772
    const/4 v12, -0x1

    .line 773
    if-eq v9, v12, :cond_1b

    .line 774
    .line 775
    invoke-interface {v6, v9}, Lio/flutter/plugin/platform/k;->A(I)Landroid/view/View;

    .line 776
    .line 777
    .line 778
    move-result-object v9

    .line 779
    if-eqz v9, :cond_1b

    .line 780
    .line 781
    invoke-virtual {v9, v7}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 782
    .line 783
    .line 784
    :cond_1b
    iget-object v7, v2, Lio/flutter/view/o;->i:Lio/flutter/view/n;

    .line 785
    .line 786
    if-ne v7, v5, :cond_1c

    .line 787
    .line 788
    iget v7, v7, Lio/flutter/view/n;->b:I

    .line 789
    .line 790
    invoke-virtual {v2, v7, v10}, Lio/flutter/view/o;->h(II)V

    .line 791
    .line 792
    .line 793
    iput-object v15, v2, Lio/flutter/view/o;->i:Lio/flutter/view/n;

    .line 794
    .line 795
    :cond_1c
    iget-object v7, v2, Lio/flutter/view/o;->n:Lio/flutter/view/n;

    .line 796
    .line 797
    if-ne v7, v5, :cond_1d

    .line 798
    .line 799
    iput-object v15, v2, Lio/flutter/view/o;->n:Lio/flutter/view/n;

    .line 800
    .line 801
    :cond_1d
    iget-object v7, v2, Lio/flutter/view/o;->p:Lio/flutter/view/n;

    .line 802
    .line 803
    if-ne v7, v5, :cond_1e

    .line 804
    .line 805
    iput-object v15, v2, Lio/flutter/view/o;->p:Lio/flutter/view/n;

    .line 806
    .line 807
    :cond_1e
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    .line 808
    .line 809
    .line 810
    goto :goto_d

    .line 811
    :cond_1f
    const/4 v12, -0x1

    .line 812
    goto :goto_d

    .line 813
    :cond_20
    const/4 v9, 0x0

    .line 814
    const/4 v13, 0x1

    .line 815
    invoke-virtual {v2, v9, v13}, Lio/flutter/view/o;->j(II)V

    .line 816
    .line 817
    .line 818
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 819
    .line 820
    .line 821
    move-result-object v0

    .line 822
    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 823
    .line 824
    .line 825
    move-result v3

    .line 826
    if-eqz v3, :cond_47

    .line 827
    .line 828
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 829
    .line 830
    .line 831
    move-result-object v3

    .line 832
    check-cast v3, Lio/flutter/view/n;

    .line 833
    .line 834
    iget v5, v3, Lio/flutter/view/n;->l:F

    .line 835
    .line 836
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 837
    .line 838
    .line 839
    move-result v5

    .line 840
    if-nez v5, :cond_2c

    .line 841
    .line 842
    iget v5, v3, Lio/flutter/view/n;->M:F

    .line 843
    .line 844
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 845
    .line 846
    .line 847
    move-result v5

    .line 848
    if-nez v5, :cond_2c

    .line 849
    .line 850
    iget v5, v3, Lio/flutter/view/n;->M:F

    .line 851
    .line 852
    iget v6, v3, Lio/flutter/view/n;->l:F

    .line 853
    .line 854
    cmpl-float v5, v5, v6

    .line 855
    .line 856
    if-eqz v5, :cond_2c

    .line 857
    .line 858
    iget v5, v3, Lio/flutter/view/n;->b:I

    .line 859
    .line 860
    const/16 v6, 0x1000

    .line 861
    .line 862
    invoke-virtual {v2, v5, v6}, Lio/flutter/view/o;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 863
    .line 864
    .line 865
    move-result-object v5

    .line 866
    iget v6, v3, Lio/flutter/view/n;->l:F

    .line 867
    .line 868
    iget v8, v3, Lio/flutter/view/n;->m:F

    .line 869
    .line 870
    invoke-static {v8}, Ljava/lang/Float;->isInfinite(F)Z

    .line 871
    .line 872
    .line 873
    move-result v10

    .line 874
    const v12, 0x47c35000    # 100000.0f

    .line 875
    .line 876
    .line 877
    if-eqz v10, :cond_22

    .line 878
    .line 879
    const v8, 0x4788b800    # 70000.0f

    .line 880
    .line 881
    .line 882
    cmpl-float v10, v6, v8

    .line 883
    .line 884
    if-lez v10, :cond_21

    .line 885
    .line 886
    move v6, v8

    .line 887
    :cond_21
    move v8, v12

    .line 888
    :cond_22
    iget v10, v3, Lio/flutter/view/n;->n:F

    .line 889
    .line 890
    invoke-static {v10}, Ljava/lang/Float;->isInfinite(F)Z

    .line 891
    .line 892
    .line 893
    move-result v10

    .line 894
    if-eqz v10, :cond_24

    .line 895
    .line 896
    add-float/2addr v8, v12

    .line 897
    const v10, -0x38774800    # -70000.0f

    .line 898
    .line 899
    .line 900
    cmpg-float v13, v6, v10

    .line 901
    .line 902
    if-gez v13, :cond_23

    .line 903
    .line 904
    move v6, v10

    .line 905
    :cond_23
    add-float/2addr v6, v12

    .line 906
    goto :goto_f

    .line 907
    :cond_24
    iget v10, v3, Lio/flutter/view/n;->n:F

    .line 908
    .line 909
    sub-float/2addr v8, v10

    .line 910
    sub-float/2addr v6, v10

    .line 911
    :goto_f
    iget v10, v3, Lio/flutter/view/n;->J:I

    .line 912
    .line 913
    and-int/lit8 v12, v10, 0x10

    .line 914
    .line 915
    if-eqz v12, :cond_25

    .line 916
    .line 917
    goto :goto_10

    .line 918
    :cond_25
    and-int/lit8 v12, v10, 0x20

    .line 919
    .line 920
    if-eqz v12, :cond_26

    .line 921
    .line 922
    :goto_10
    float-to-int v6, v6

    .line 923
    invoke-virtual {v5, v6}, Landroid/view/accessibility/AccessibilityRecord;->setScrollY(I)V

    .line 924
    .line 925
    .line 926
    float-to-int v6, v8

    .line 927
    invoke-virtual {v5, v6}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollY(I)V

    .line 928
    .line 929
    .line 930
    goto :goto_12

    .line 931
    :cond_26
    and-int/lit8 v12, v10, 0x4

    .line 932
    .line 933
    if-eqz v12, :cond_27

    .line 934
    .line 935
    goto :goto_11

    .line 936
    :cond_27
    and-int/lit8 v10, v10, 0x8

    .line 937
    .line 938
    if-eqz v10, :cond_28

    .line 939
    .line 940
    :goto_11
    float-to-int v6, v6

    .line 941
    invoke-virtual {v5, v6}, Landroid/view/accessibility/AccessibilityRecord;->setScrollX(I)V

    .line 942
    .line 943
    .line 944
    float-to-int v6, v8

    .line 945
    invoke-virtual {v5, v6}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollX(I)V

    .line 946
    .line 947
    .line 948
    :cond_28
    :goto_12
    iget v6, v3, Lio/flutter/view/n;->j:I

    .line 949
    .line 950
    if-lez v6, :cond_2b

    .line 951
    .line 952
    invoke-virtual {v5, v6}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 953
    .line 954
    .line 955
    iget v6, v3, Lio/flutter/view/n;->k:I

    .line 956
    .line 957
    invoke-virtual {v5, v6}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 958
    .line 959
    .line 960
    iget-object v6, v3, Lio/flutter/view/n;->X:Ljava/util/ArrayList;

    .line 961
    .line 962
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 963
    .line 964
    .line 965
    move-result-object v6

    .line 966
    move v8, v9

    .line 967
    :cond_29
    :goto_13
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 968
    .line 969
    .line 970
    move-result v10

    .line 971
    if-eqz v10, :cond_2a

    .line 972
    .line 973
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 974
    .line 975
    .line 976
    move-result-object v10

    .line 977
    check-cast v10, Lio/flutter/view/n;

    .line 978
    .line 979
    const/16 v12, 0xe

    .line 980
    .line 981
    invoke-virtual {v10, v12}, Lio/flutter/view/n;->h(I)Z

    .line 982
    .line 983
    .line 984
    move-result v10

    .line 985
    if-nez v10, :cond_29

    .line 986
    .line 987
    add-int/lit8 v8, v8, 0x1

    .line 988
    .line 989
    goto :goto_13

    .line 990
    :cond_2a
    const/16 v12, 0xe

    .line 991
    .line 992
    iget v6, v3, Lio/flutter/view/n;->k:I

    .line 993
    .line 994
    add-int/2addr v6, v8

    .line 995
    const/16 v16, 0x1

    .line 996
    .line 997
    add-int/lit8 v6, v6, -0x1

    .line 998
    .line 999
    invoke-virtual {v5, v6}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 1000
    .line 1001
    .line 1002
    goto :goto_14

    .line 1003
    :cond_2b
    const/16 v12, 0xe

    .line 1004
    .line 1005
    :goto_14
    invoke-virtual {v2, v5}, Lio/flutter/view/o;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1006
    .line 1007
    .line 1008
    goto :goto_15

    .line 1009
    :cond_2c
    const/16 v12, 0xe

    .line 1010
    .line 1011
    :goto_15
    invoke-virtual {v3, v11}, Lio/flutter/view/n;->h(I)Z

    .line 1012
    .line 1013
    .line 1014
    move-result v5

    .line 1015
    if-eqz v5, :cond_2f

    .line 1016
    .line 1017
    iget-object v5, v3, Lio/flutter/view/n;->p:Ljava/lang/String;

    .line 1018
    .line 1019
    if-nez v5, :cond_2d

    .line 1020
    .line 1021
    iget-object v6, v3, Lio/flutter/view/n;->O:Ljava/lang/String;

    .line 1022
    .line 1023
    if-nez v6, :cond_2d

    .line 1024
    .line 1025
    goto :goto_16

    .line 1026
    :cond_2d
    if-eqz v5, :cond_2e

    .line 1027
    .line 1028
    iget-object v6, v3, Lio/flutter/view/n;->O:Ljava/lang/String;

    .line 1029
    .line 1030
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1031
    .line 1032
    .line 1033
    move-result v5

    .line 1034
    if-nez v5, :cond_2f

    .line 1035
    .line 1036
    :cond_2e
    iget v5, v3, Lio/flutter/view/n;->b:I

    .line 1037
    .line 1038
    const/4 v13, 0x1

    .line 1039
    invoke-virtual {v2, v5, v13}, Lio/flutter/view/o;->j(II)V

    .line 1040
    .line 1041
    .line 1042
    :cond_2f
    :goto_16
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1043
    .line 1044
    const/16 v6, 0x24

    .line 1045
    .line 1046
    const/16 v8, 0x2000

    .line 1047
    .line 1048
    if-lt v5, v6, :cond_35

    .line 1049
    .line 1050
    iget-boolean v5, v3, Lio/flutter/view/n;->H:Z

    .line 1051
    .line 1052
    if-nez v5, :cond_30

    .line 1053
    .line 1054
    const/4 v13, 0x2

    .line 1055
    goto :goto_17

    .line 1056
    :cond_30
    const/4 v13, 0x2

    .line 1057
    invoke-virtual {v3, v13}, Lio/flutter/view/n;->h(I)Z

    .line 1058
    .line 1059
    .line 1060
    move-result v5

    .line 1061
    invoke-virtual {v3, v13}, Lio/flutter/view/n;->f(I)Z

    .line 1062
    .line 1063
    .line 1064
    move-result v6

    .line 1065
    if-ne v5, v6, :cond_31

    .line 1066
    .line 1067
    const/16 v5, 0x1a

    .line 1068
    .line 1069
    invoke-virtual {v3, v5}, Lio/flutter/view/n;->h(I)Z

    .line 1070
    .line 1071
    .line 1072
    move-result v6

    .line 1073
    invoke-virtual {v3, v5}, Lio/flutter/view/n;->f(I)Z

    .line 1074
    .line 1075
    .line 1076
    move-result v5

    .line 1077
    if-ne v6, v5, :cond_31

    .line 1078
    .line 1079
    const/16 v5, 0x12

    .line 1080
    .line 1081
    invoke-virtual {v3, v5}, Lio/flutter/view/n;->h(I)Z

    .line 1082
    .line 1083
    .line 1084
    move-result v6

    .line 1085
    invoke-virtual {v3, v5}, Lio/flutter/view/n;->f(I)Z

    .line 1086
    .line 1087
    .line 1088
    move-result v5

    .line 1089
    if-eq v6, v5, :cond_32

    .line 1090
    .line 1091
    :cond_31
    iget v5, v3, Lio/flutter/view/n;->b:I

    .line 1092
    .line 1093
    invoke-virtual {v2, v5, v8}, Lio/flutter/view/o;->j(II)V

    .line 1094
    .line 1095
    .line 1096
    :cond_32
    :goto_17
    iget-boolean v5, v3, Lio/flutter/view/n;->H:Z

    .line 1097
    .line 1098
    if-nez v5, :cond_33

    .line 1099
    .line 1100
    goto :goto_18

    .line 1101
    :cond_33
    invoke-virtual {v3, v1}, Lio/flutter/view/n;->h(I)Z

    .line 1102
    .line 1103
    .line 1104
    move-result v5

    .line 1105
    invoke-virtual {v3, v1}, Lio/flutter/view/n;->f(I)Z

    .line 1106
    .line 1107
    .line 1108
    move-result v6

    .line 1109
    if-ne v5, v6, :cond_34

    .line 1110
    .line 1111
    const/16 v5, 0x1b

    .line 1112
    .line 1113
    invoke-virtual {v3, v5}, Lio/flutter/view/n;->h(I)Z

    .line 1114
    .line 1115
    .line 1116
    move-result v6

    .line 1117
    invoke-virtual {v3, v5}, Lio/flutter/view/n;->f(I)Z

    .line 1118
    .line 1119
    .line 1120
    move-result v5

    .line 1121
    if-eq v6, v5, :cond_36

    .line 1122
    .line 1123
    :cond_34
    iget v5, v3, Lio/flutter/view/n;->b:I

    .line 1124
    .line 1125
    const/16 v6, 0x4000

    .line 1126
    .line 1127
    invoke-virtual {v2, v5, v6}, Lio/flutter/view/o;->j(II)V

    .line 1128
    .line 1129
    .line 1130
    goto :goto_18

    .line 1131
    :cond_35
    const/4 v13, 0x2

    .line 1132
    :cond_36
    :goto_18
    iget-object v5, v2, Lio/flutter/view/o;->i:Lio/flutter/view/n;

    .line 1133
    .line 1134
    if-eqz v5, :cond_37

    .line 1135
    .line 1136
    iget v5, v5, Lio/flutter/view/n;->b:I

    .line 1137
    .line 1138
    iget v6, v3, Lio/flutter/view/n;->b:I

    .line 1139
    .line 1140
    if-ne v5, v6, :cond_37

    .line 1141
    .line 1142
    const/4 v5, 0x3

    .line 1143
    invoke-virtual {v3, v5}, Lio/flutter/view/n;->f(I)Z

    .line 1144
    .line 1145
    .line 1146
    move-result v6

    .line 1147
    if-nez v6, :cond_37

    .line 1148
    .line 1149
    invoke-virtual {v3, v5}, Lio/flutter/view/n;->h(I)Z

    .line 1150
    .line 1151
    .line 1152
    move-result v5

    .line 1153
    if-eqz v5, :cond_37

    .line 1154
    .line 1155
    iget v5, v3, Lio/flutter/view/n;->b:I

    .line 1156
    .line 1157
    invoke-virtual {v2, v5, v7}, Lio/flutter/view/o;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v5

    .line 1161
    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v6

    .line 1165
    iget-object v10, v3, Lio/flutter/view/n;->p:Ljava/lang/String;

    .line 1166
    .line 1167
    invoke-interface {v6, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1168
    .line 1169
    .line 1170
    invoke-virtual {v2, v5}, Lio/flutter/view/o;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1171
    .line 1172
    .line 1173
    :cond_37
    iget-object v5, v2, Lio/flutter/view/o;->n:Lio/flutter/view/n;

    .line 1174
    .line 1175
    if-eqz v5, :cond_39

    .line 1176
    .line 1177
    iget v6, v5, Lio/flutter/view/n;->b:I

    .line 1178
    .line 1179
    iget v10, v3, Lio/flutter/view/n;->b:I

    .line 1180
    .line 1181
    if-ne v6, v10, :cond_39

    .line 1182
    .line 1183
    iget-object v14, v2, Lio/flutter/view/o;->o:Lio/flutter/view/n;

    .line 1184
    .line 1185
    if-eqz v14, :cond_38

    .line 1186
    .line 1187
    iget v14, v14, Lio/flutter/view/n;->b:I

    .line 1188
    .line 1189
    if-eq v14, v6, :cond_39

    .line 1190
    .line 1191
    :cond_38
    iput-object v5, v2, Lio/flutter/view/o;->o:Lio/flutter/view/n;

    .line 1192
    .line 1193
    const/16 v5, 0x8

    .line 1194
    .line 1195
    invoke-virtual {v2, v10, v5}, Lio/flutter/view/o;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v5

    .line 1199
    invoke-virtual {v2, v5}, Lio/flutter/view/o;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1200
    .line 1201
    .line 1202
    goto :goto_19

    .line 1203
    :cond_39
    if-nez v5, :cond_3a

    .line 1204
    .line 1205
    iput-object v15, v2, Lio/flutter/view/o;->o:Lio/flutter/view/n;

    .line 1206
    .line 1207
    :cond_3a
    :goto_19
    iget-object v5, v2, Lio/flutter/view/o;->n:Lio/flutter/view/n;

    .line 1208
    .line 1209
    if-eqz v5, :cond_3b

    .line 1210
    .line 1211
    iget v5, v5, Lio/flutter/view/n;->b:I

    .line 1212
    .line 1213
    iget v6, v3, Lio/flutter/view/n;->b:I

    .line 1214
    .line 1215
    if-ne v5, v6, :cond_3b

    .line 1216
    .line 1217
    const/4 v5, 0x5

    .line 1218
    invoke-virtual {v3, v5}, Lio/flutter/view/n;->f(I)Z

    .line 1219
    .line 1220
    .line 1221
    move-result v6

    .line 1222
    if-eqz v6, :cond_3b

    .line 1223
    .line 1224
    invoke-virtual {v3, v5}, Lio/flutter/view/n;->h(I)Z

    .line 1225
    .line 1226
    .line 1227
    move-result v5

    .line 1228
    if-eqz v5, :cond_3b

    .line 1229
    .line 1230
    iget-object v5, v2, Lio/flutter/view/o;->i:Lio/flutter/view/n;

    .line 1231
    .line 1232
    if-eqz v5, :cond_3c

    .line 1233
    .line 1234
    iget v5, v5, Lio/flutter/view/n;->b:I

    .line 1235
    .line 1236
    iget-object v6, v2, Lio/flutter/view/o;->n:Lio/flutter/view/n;

    .line 1237
    .line 1238
    iget v6, v6, Lio/flutter/view/n;->b:I

    .line 1239
    .line 1240
    if-ne v5, v6, :cond_3b

    .line 1241
    .line 1242
    goto :goto_1a

    .line 1243
    :cond_3b
    const/16 v16, 0x1

    .line 1244
    .line 1245
    goto/16 :goto_21

    .line 1246
    .line 1247
    :cond_3c
    :goto_1a
    iget-object v5, v3, Lio/flutter/view/n;->N:Ljava/lang/String;

    .line 1248
    .line 1249
    const-string v6, ""

    .line 1250
    .line 1251
    if-eqz v5, :cond_3d

    .line 1252
    .line 1253
    goto :goto_1b

    .line 1254
    :cond_3d
    move-object v5, v6

    .line 1255
    :goto_1b
    iget-object v10, v3, Lio/flutter/view/n;->r:Ljava/lang/String;

    .line 1256
    .line 1257
    if-eqz v10, :cond_3e

    .line 1258
    .line 1259
    move-object v6, v10

    .line 1260
    :cond_3e
    iget v10, v3, Lio/flutter/view/n;->b:I

    .line 1261
    .line 1262
    invoke-virtual {v2, v10, v11}, Lio/flutter/view/o;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v10

    .line 1266
    invoke-virtual {v10, v5}, Landroid/view/accessibility/AccessibilityRecord;->setBeforeText(Ljava/lang/CharSequence;)V

    .line 1267
    .line 1268
    .line 1269
    invoke-virtual {v10}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v14

    .line 1273
    invoke-interface {v14, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1274
    .line 1275
    .line 1276
    move v14, v9

    .line 1277
    :goto_1c
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 1278
    .line 1279
    .line 1280
    move-result v1

    .line 1281
    if-ge v14, v1, :cond_40

    .line 1282
    .line 1283
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1284
    .line 1285
    .line 1286
    move-result v1

    .line 1287
    if-ge v14, v1, :cond_40

    .line 1288
    .line 1289
    invoke-virtual {v5, v14}, Ljava/lang/String;->charAt(I)C

    .line 1290
    .line 1291
    .line 1292
    move-result v1

    .line 1293
    invoke-virtual {v6, v14}, Ljava/lang/String;->charAt(I)C

    .line 1294
    .line 1295
    .line 1296
    move-result v7

    .line 1297
    if-eq v1, v7, :cond_3f

    .line 1298
    .line 1299
    goto :goto_1d

    .line 1300
    :cond_3f
    add-int/lit8 v14, v14, 0x1

    .line 1301
    .line 1302
    const/4 v7, 0x4

    .line 1303
    goto :goto_1c

    .line 1304
    :cond_40
    :goto_1d
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 1305
    .line 1306
    .line 1307
    move-result v1

    .line 1308
    if-lt v14, v1, :cond_41

    .line 1309
    .line 1310
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1311
    .line 1312
    .line 1313
    move-result v1

    .line 1314
    if-lt v14, v1, :cond_41

    .line 1315
    .line 1316
    move-object v10, v15

    .line 1317
    const/16 v16, 0x1

    .line 1318
    .line 1319
    goto :goto_20

    .line 1320
    :cond_41
    invoke-virtual {v10, v14}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 1321
    .line 1322
    .line 1323
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 1324
    .line 1325
    .line 1326
    move-result v1

    .line 1327
    const/16 v16, 0x1

    .line 1328
    .line 1329
    add-int/lit8 v1, v1, -0x1

    .line 1330
    .line 1331
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1332
    .line 1333
    .line 1334
    move-result v7

    .line 1335
    add-int/lit8 v7, v7, -0x1

    .line 1336
    .line 1337
    :goto_1e
    if-lt v1, v14, :cond_43

    .line 1338
    .line 1339
    if-lt v7, v14, :cond_43

    .line 1340
    .line 1341
    invoke-virtual {v5, v1}, Ljava/lang/String;->charAt(I)C

    .line 1342
    .line 1343
    .line 1344
    move-result v9

    .line 1345
    invoke-virtual {v6, v7}, Ljava/lang/String;->charAt(I)C

    .line 1346
    .line 1347
    .line 1348
    move-result v11

    .line 1349
    if-eq v9, v11, :cond_42

    .line 1350
    .line 1351
    goto :goto_1f

    .line 1352
    :cond_42
    add-int/lit8 v1, v1, -0x1

    .line 1353
    .line 1354
    add-int/lit8 v7, v7, -0x1

    .line 1355
    .line 1356
    const/4 v9, 0x0

    .line 1357
    const/16 v11, 0x10

    .line 1358
    .line 1359
    goto :goto_1e

    .line 1360
    :cond_43
    :goto_1f
    sub-int/2addr v1, v14

    .line 1361
    const/16 v16, 0x1

    .line 1362
    .line 1363
    add-int/lit8 v1, v1, 0x1

    .line 1364
    .line 1365
    invoke-virtual {v10, v1}, Landroid/view/accessibility/AccessibilityRecord;->setRemovedCount(I)V

    .line 1366
    .line 1367
    .line 1368
    sub-int/2addr v7, v14

    .line 1369
    add-int/lit8 v7, v7, 0x1

    .line 1370
    .line 1371
    invoke-virtual {v10, v7}, Landroid/view/accessibility/AccessibilityRecord;->setAddedCount(I)V

    .line 1372
    .line 1373
    .line 1374
    :goto_20
    if-eqz v10, :cond_44

    .line 1375
    .line 1376
    invoke-virtual {v2, v10}, Lio/flutter/view/o;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1377
    .line 1378
    .line 1379
    :cond_44
    iget v1, v3, Lio/flutter/view/n;->K:I

    .line 1380
    .line 1381
    iget v5, v3, Lio/flutter/view/n;->g:I

    .line 1382
    .line 1383
    if-ne v1, v5, :cond_45

    .line 1384
    .line 1385
    iget v1, v3, Lio/flutter/view/n;->L:I

    .line 1386
    .line 1387
    iget v5, v3, Lio/flutter/view/n;->h:I

    .line 1388
    .line 1389
    if-eq v1, v5, :cond_46

    .line 1390
    .line 1391
    :cond_45
    iget v1, v3, Lio/flutter/view/n;->b:I

    .line 1392
    .line 1393
    invoke-virtual {v2, v1, v8}, Lio/flutter/view/o;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1394
    .line 1395
    .line 1396
    move-result-object v1

    .line 1397
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 1398
    .line 1399
    .line 1400
    move-result-object v5

    .line 1401
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1402
    .line 1403
    .line 1404
    iget v5, v3, Lio/flutter/view/n;->g:I

    .line 1405
    .line 1406
    invoke-virtual {v1, v5}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 1407
    .line 1408
    .line 1409
    iget v3, v3, Lio/flutter/view/n;->h:I

    .line 1410
    .line 1411
    invoke-virtual {v1, v3}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 1412
    .line 1413
    .line 1414
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1415
    .line 1416
    .line 1417
    move-result v3

    .line 1418
    invoke-virtual {v1, v3}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 1419
    .line 1420
    .line 1421
    invoke-virtual {v2, v1}, Lio/flutter/view/o;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1422
    .line 1423
    .line 1424
    :cond_46
    :goto_21
    const/16 v1, 0x1c

    .line 1425
    .line 1426
    const/4 v7, 0x4

    .line 1427
    const/4 v9, 0x0

    .line 1428
    const/16 v11, 0x10

    .line 1429
    .line 1430
    goto/16 :goto_e

    .line 1431
    .line 1432
    :cond_47
    return-void
.end method
