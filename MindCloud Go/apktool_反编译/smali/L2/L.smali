.class public final synthetic LL2/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic n:LM2/f;

.field public final synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LM2/f;Lcom/mindcloudgo/go/MainActivity;LL2/X;ZLk/W0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LL2/L;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/L;->n:LM2/f;

    iput-object p2, p0, LL2/L;->m:Lcom/mindcloudgo/go/MainActivity;

    iput-object p3, p0, LL2/L;->o:Ljava/lang/Object;

    iput-boolean p4, p0, LL2/L;->l:Z

    iput-object p5, p0, LL2/L;->p:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/util/List;ZLcom/mindcloudgo/go/MainActivity;LM2/f;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LL2/L;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/L;->o:Ljava/lang/Object;

    iput-object p2, p0, LL2/L;->p:Ljava/lang/Object;

    iput-boolean p3, p0, LL2/L;->l:Z

    iput-object p4, p0, LL2/L;->m:Lcom/mindcloudgo/go/MainActivity;

    iput-object p5, p0, LL2/L;->n:LM2/f;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, LL2/L;->k:I

    .line 4
    .line 5
    iget-object v2, v1, LL2/L;->n:LM2/f;

    .line 6
    .line 7
    iget-object v3, v1, LL2/L;->m:Lcom/mindcloudgo/go/MainActivity;

    .line 8
    .line 9
    iget-boolean v4, v1, LL2/L;->l:Z

    .line 10
    .line 11
    iget-object v5, v1, LL2/L;->p:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v6, v1, LL2/L;->o:Ljava/lang/Object;

    .line 14
    .line 15
    packed-switch v0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    check-cast v6, Ljava/lang/String;

    .line 19
    .line 20
    check-cast v5, Ljava/util/List;

    .line 21
    .line 22
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 23
    .line 24
    new-instance v12, LL2/x;

    .line 25
    .line 26
    const/4 v0, 0x6

    .line 27
    invoke-direct {v12, v3, v0}, LL2/x;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 28
    .line 29
    .line 30
    const-string v14, "ZipBuilder"

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    :try_start_0
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_4

    .line 37
    const-wide/16 v8, 0x0

    .line 38
    .line 39
    move v11, v7

    .line 40
    move-wide/from16 v29, v8

    .line 41
    .line 42
    move-wide/from16 v7, v29

    .line 43
    .line 44
    move-wide v9, v7

    .line 45
    :goto_0
    :try_start_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v13
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 49
    if-eqz v13, :cond_3

    .line 50
    .line 51
    :try_start_2
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v13

    .line 55
    check-cast v13, Ljava/util/List;

    .line 56
    .line 57
    invoke-static {v13}, Lx3/g;->t(Ljava/util/List;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v13

    .line 61
    check-cast v13, Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 62
    .line 63
    const/16 v16, 0x0

    .line 64
    .line 65
    if-eqz v13, :cond_0

    .line 66
    .line 67
    :try_start_3
    new-instance v9, Ljava/io/File;

    .line 68
    .line 69
    invoke-direct {v9, v13}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :catch_0
    move-exception v0

    .line 74
    move-object/from16 v20, v3

    .line 75
    .line 76
    move v1, v11

    .line 77
    :goto_1
    move-object v4, v14

    .line 78
    goto/16 :goto_15

    .line 79
    .line 80
    :cond_0
    move-object/from16 v9, v16

    .line 81
    .line 82
    :goto_2
    if-eqz v9, :cond_2

    .line 83
    .line 84
    invoke-virtual {v9}, Ljava/io/File;->isFile()Z

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    if-eqz v10, :cond_1

    .line 89
    .line 90
    move-object/from16 v16, v9

    .line 91
    .line 92
    :cond_1
    if-eqz v16, :cond_2

    .line 93
    .line 94
    invoke-virtual/range {v16 .. v16}, Ljava/io/File;->length()J

    .line 95
    .line 96
    .line 97
    move-result-wide v9
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 98
    goto :goto_3

    .line 99
    :cond_2
    const-wide/16 v9, 0x0

    .line 100
    .line 101
    :goto_3
    const/4 v13, 0x2

    .line 102
    move-object/from16 v18, v12

    .line 103
    .line 104
    int-to-long v11, v13

    .line 105
    mul-long/2addr v9, v11

    .line 106
    add-long/2addr v7, v9

    .line 107
    move-object/from16 v12, v18

    .line 108
    .line 109
    const-wide/16 v9, 0x0

    .line 110
    .line 111
    const/4 v11, 0x0

    .line 112
    goto :goto_0

    .line 113
    :catch_1
    move-exception v0

    .line 114
    move-object/from16 v20, v3

    .line 115
    .line 116
    move-object v4, v14

    .line 117
    const/4 v1, 0x0

    .line 118
    goto/16 :goto_15

    .line 119
    .line 120
    :cond_3
    move-object/from16 v18, v12

    .line 121
    .line 122
    :try_start_4
    new-instance v9, LK3/q;

    .line 123
    .line 124
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 125
    .line 126
    .line 127
    new-instance v10, LK3/q;

    .line 128
    .line 129
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 130
    .line 131
    .line 132
    new-instance v11, LK3/q;

    .line 133
    .line 134
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 138
    .line 139
    .line 140
    move-result-wide v12

    .line 141
    iput-wide v12, v11, LK3/q;->k:J
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 142
    .line 143
    const/4 v13, 0x1

    .line 144
    move-object/from16 v12, v18

    .line 145
    .line 146
    const/4 v15, 0x0

    .line 147
    :try_start_5
    invoke-static/range {v7 .. v13}, LV/i;->a(JLK3/q;LK3/q;LK3/q;LL2/x;Z)V

    .line 148
    .line 149
    .line 150
    new-instance v13, Ljava/io/FileOutputStream;

    .line 151
    .line 152
    invoke-direct {v13, v6}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    .line 153
    .line 154
    .line 155
    :try_start_6
    new-instance v15, Ljava/util/zip/ZipOutputStream;

    .line 156
    .line 157
    invoke-direct {v15, v13}, Ljava/util/zip/ZipOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_15

    .line 158
    .line 159
    .line 160
    const/4 v1, 0x0

    .line 161
    :try_start_7
    invoke-virtual {v15, v1}, Ljava/util/zip/ZipOutputStream;->setLevel(I)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_13

    .line 162
    .line 163
    .line 164
    const/high16 v0, 0x10000

    .line 165
    .line 166
    :try_start_8
    new-array v0, v0, [B

    .line 167
    .line 168
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 173
    .line 174
    .line 175
    move-result v17

    .line 176
    if-eqz v17, :cond_9

    .line 177
    .line 178
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v17

    .line 182
    move-object/from16 v18, v1

    .line 183
    .line 184
    move-object/from16 v1, v17

    .line 185
    .line 186
    check-cast v1, Ljava/util/List;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_10

    .line 187
    .line 188
    move-object/from16 v17, v5

    .line 189
    .line 190
    const/4 v5, 0x0

    .line 191
    :try_start_9
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v19
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_11

    .line 195
    :try_start_a
    move-object/from16 v5, v19

    .line 196
    .line 197
    check-cast v5, Ljava/lang/String;

    .line 198
    .line 199
    move-wide/from16 v19, v7

    .line 200
    .line 201
    const/4 v7, 0x1

    .line 202
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    check-cast v1, Ljava/lang/String;

    .line 207
    .line 208
    new-instance v7, Ljava/io/File;

    .line 209
    .line 210
    invoke-direct {v7, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 214
    .line 215
    .line 216
    move-result v8
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_10

    .line 217
    if-eqz v8, :cond_4

    .line 218
    .line 219
    :try_start_b
    invoke-virtual {v7}, Ljava/io/File;->isFile()Z

    .line 220
    .line 221
    .line 222
    move-result v8
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_d

    .line 223
    if-nez v8, :cond_5

    .line 224
    .line 225
    :cond_4
    move/from16 v22, v4

    .line 226
    .line 227
    move-object/from16 v16, v6

    .line 228
    .line 229
    move-object/from16 v28, v13

    .line 230
    .line 231
    move-object/from16 v21, v14

    .line 232
    .line 233
    move-wide/from16 v7, v19

    .line 234
    .line 235
    const/4 v1, 0x0

    .line 236
    move-object/from16 v20, v3

    .line 237
    .line 238
    goto/16 :goto_f

    .line 239
    .line 240
    :cond_5
    move-object v8, v13

    .line 241
    move-object/from16 v21, v14

    .line 242
    .line 243
    :try_start_c
    invoke-virtual {v7}, Ljava/io/File;->length()J

    .line 244
    .line 245
    .line 246
    move-result-wide v13

    .line 247
    new-instance v5, Ljava/util/zip/CRC32;

    .line 248
    .line 249
    invoke-direct {v5}, Ljava/util/zip/CRC32;-><init>()V

    .line 250
    .line 251
    .line 252
    move-wide/from16 v22, v13

    .line 253
    .line 254
    new-instance v13, Ljava/io/FileInputStream;

    .line 255
    .line 256
    invoke-direct {v13, v7}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_c

    .line 257
    .line 258
    .line 259
    :try_start_d
    new-instance v14, Ljava/io/BufferedInputStream;

    .line 260
    .line 261
    invoke-direct {v14, v13}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_a

    .line 262
    .line 263
    .line 264
    move-object/from16 v24, v7

    .line 265
    .line 266
    :goto_5
    :try_start_e
    invoke-virtual {v14, v0}, Ljava/io/InputStream;->read([B)I

    .line 267
    .line 268
    .line 269
    move-result v7
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_8

    .line 270
    if-lez v7, :cond_6

    .line 271
    .line 272
    move-object/from16 v25, v8

    .line 273
    .line 274
    const/4 v8, 0x0

    .line 275
    :try_start_f
    invoke-virtual {v5, v0, v8, v7}, Ljava/util/zip/CRC32;->update([BII)V

    .line 276
    .line 277
    .line 278
    move-object v8, v10

    .line 279
    move-object/from16 v26, v11

    .line 280
    .line 281
    iget-wide v10, v9, LK3/q;->k:J

    .line 282
    .line 283
    move-object/from16 v27, v8

    .line 284
    .line 285
    int-to-long v7, v7

    .line 286
    add-long/2addr v10, v7

    .line 287
    iput-wide v10, v9, LK3/q;->k:J
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 288
    .line 289
    move-object v7, v13

    .line 290
    const/4 v13, 0x0

    .line 291
    move-object/from16 v28, v25

    .line 292
    .line 293
    move-object/from16 v11, v26

    .line 294
    .line 295
    move-object/from16 v10, v27

    .line 296
    .line 297
    move-wide/from16 v29, v19

    .line 298
    .line 299
    move-object/from16 v20, v3

    .line 300
    .line 301
    move-object/from16 v19, v5

    .line 302
    .line 303
    move-object/from16 v5, v24

    .line 304
    .line 305
    move-wide/from16 v31, v22

    .line 306
    .line 307
    move/from16 v22, v4

    .line 308
    .line 309
    move-object/from16 v23, v7

    .line 310
    .line 311
    move-wide/from16 v7, v29

    .line 312
    .line 313
    move-wide/from16 v3, v31

    .line 314
    .line 315
    :try_start_10
    invoke-static/range {v7 .. v13}, LV/i;->a(JLK3/q;LK3/q;LK3/q;LL2/x;Z)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 316
    .line 317
    .line 318
    move-object/from16 v24, v5

    .line 319
    .line 320
    move-object/from16 v5, v19

    .line 321
    .line 322
    move-object/from16 v13, v23

    .line 323
    .line 324
    move-wide/from16 v29, v3

    .line 325
    .line 326
    move-object/from16 v3, v20

    .line 327
    .line 328
    move-wide/from16 v19, v7

    .line 329
    .line 330
    move/from16 v4, v22

    .line 331
    .line 332
    move-object/from16 v8, v28

    .line 333
    .line 334
    move-wide/from16 v22, v29

    .line 335
    .line 336
    goto :goto_5

    .line 337
    :catchall_0
    move-exception v0

    .line 338
    :goto_6
    move-object v1, v0

    .line 339
    goto/16 :goto_d

    .line 340
    .line 341
    :catchall_1
    move-exception v0

    .line 342
    move-object/from16 v20, v3

    .line 343
    .line 344
    move-object/from16 v23, v13

    .line 345
    .line 346
    move-object/from16 v28, v25

    .line 347
    .line 348
    goto :goto_6

    .line 349
    :cond_6
    move-object/from16 v28, v8

    .line 350
    .line 351
    move-wide/from16 v7, v19

    .line 352
    .line 353
    move-object/from16 v20, v3

    .line 354
    .line 355
    move-object/from16 v19, v5

    .line 356
    .line 357
    move-object/from16 v5, v24

    .line 358
    .line 359
    move-wide/from16 v29, v22

    .line 360
    .line 361
    move/from16 v22, v4

    .line 362
    .line 363
    move-object/from16 v23, v13

    .line 364
    .line 365
    move-wide/from16 v3, v29

    .line 366
    .line 367
    :try_start_11
    invoke-virtual {v14}, Ljava/io/BufferedInputStream;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_7

    .line 368
    .line 369
    .line 370
    :try_start_12
    invoke-virtual/range {v23 .. v23}, Ljava/io/FileInputStream;->close()V

    .line 371
    .line 372
    .line 373
    new-instance v13, Ljava/util/zip/ZipEntry;

    .line 374
    .line 375
    invoke-direct {v13, v1}, Ljava/util/zip/ZipEntry;-><init>(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    const/4 v1, 0x0

    .line 379
    invoke-virtual {v13, v1}, Ljava/util/zip/ZipEntry;->setMethod(I)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v13, v3, v4}, Ljava/util/zip/ZipEntry;->setSize(J)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v13, v3, v4}, Ljava/util/zip/ZipEntry;->setCompressedSize(J)V

    .line 386
    .line 387
    .line 388
    invoke-virtual/range {v19 .. v19}, Ljava/util/zip/CRC32;->getValue()J

    .line 389
    .line 390
    .line 391
    move-result-wide v3

    .line 392
    invoke-virtual {v13, v3, v4}, Ljava/util/zip/ZipEntry;->setCrc(J)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v15, v13}, Ljava/util/zip/ZipOutputStream;->putNextEntry(Ljava/util/zip/ZipEntry;)V

    .line 396
    .line 397
    .line 398
    new-instance v1, Ljava/io/FileInputStream;

    .line 399
    .line 400
    invoke-direct {v1, v5}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_3

    .line 401
    .line 402
    .line 403
    :try_start_13
    new-instance v3, Ljava/io/BufferedInputStream;

    .line 404
    .line 405
    invoke-direct {v3, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_4

    .line 406
    .line 407
    .line 408
    :goto_7
    :try_start_14
    invoke-virtual {v3, v0}, Ljava/io/InputStream;->read([B)I

    .line 409
    .line 410
    .line 411
    move-result v4

    .line 412
    if-lez v4, :cond_7

    .line 413
    .line 414
    const/4 v5, 0x0

    .line 415
    invoke-virtual {v15, v0, v5, v4}, Ljava/util/zip/ZipOutputStream;->write([BII)V

    .line 416
    .line 417
    .line 418
    iget-wide v13, v9, LK3/q;->k:J

    .line 419
    .line 420
    move-object/from16 v16, v6

    .line 421
    .line 422
    int-to-long v5, v4

    .line 423
    add-long/2addr v13, v5

    .line 424
    iput-wide v13, v9, LK3/q;->k:J

    .line 425
    .line 426
    const/4 v13, 0x0

    .line 427
    invoke-static/range {v7 .. v13}, LV/i;->a(JLK3/q;LK3/q;LK3/q;LL2/x;Z)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_2

    .line 428
    .line 429
    .line 430
    move-object/from16 v6, v16

    .line 431
    .line 432
    goto :goto_7

    .line 433
    :catchall_2
    move-exception v0

    .line 434
    move-object v4, v0

    .line 435
    goto :goto_a

    .line 436
    :cond_7
    move-object/from16 v16, v6

    .line 437
    .line 438
    :try_start_15
    invoke-virtual {v3}, Ljava/io/BufferedInputStream;->close()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_4

    .line 439
    .line 440
    .line 441
    :try_start_16
    invoke-virtual {v1}, Ljava/io/FileInputStream;->close()V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v15}, Ljava/util/zip/ZipOutputStream;->closeEntry()V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_3

    .line 445
    .line 446
    .line 447
    move-object/from16 v6, v16

    .line 448
    .line 449
    move-object/from16 v5, v17

    .line 450
    .line 451
    move-object/from16 v1, v18

    .line 452
    .line 453
    move-object/from16 v3, v20

    .line 454
    .line 455
    move-object/from16 v14, v21

    .line 456
    .line 457
    :goto_8
    move/from16 v4, v22

    .line 458
    .line 459
    move-object/from16 v13, v28

    .line 460
    .line 461
    goto/16 :goto_4

    .line 462
    .line 463
    :catchall_3
    move-exception v0

    .line 464
    :goto_9
    move-object v3, v0

    .line 465
    move-object/from16 v4, v21

    .line 466
    .line 467
    const/4 v1, 0x0

    .line 468
    goto/16 :goto_13

    .line 469
    .line 470
    :catchall_4
    move-exception v0

    .line 471
    move-object v3, v0

    .line 472
    goto :goto_b

    .line 473
    :goto_a
    :try_start_17
    throw v4
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_5

    .line 474
    :catchall_5
    move-exception v0

    .line 475
    :try_start_18
    invoke-static {v3, v4}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 476
    .line 477
    .line 478
    throw v0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_4

    .line 479
    :goto_b
    :try_start_19
    throw v3
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_6

    .line 480
    :catchall_6
    move-exception v0

    .line 481
    :try_start_1a
    invoke-static {v1, v3}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 482
    .line 483
    .line 484
    throw v0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_3

    .line 485
    :catchall_7
    move-exception v0

    .line 486
    :goto_c
    move-object v1, v0

    .line 487
    goto :goto_e

    .line 488
    :catchall_8
    move-exception v0

    .line 489
    move-object/from16 v20, v3

    .line 490
    .line 491
    move-object/from16 v28, v8

    .line 492
    .line 493
    move-object/from16 v23, v13

    .line 494
    .line 495
    goto/16 :goto_6

    .line 496
    .line 497
    :goto_d
    :try_start_1b
    throw v1
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_9

    .line 498
    :catchall_9
    move-exception v0

    .line 499
    :try_start_1c
    invoke-static {v14, v1}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 500
    .line 501
    .line 502
    throw v0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_7

    .line 503
    :catchall_a
    move-exception v0

    .line 504
    move-object/from16 v20, v3

    .line 505
    .line 506
    move-object/from16 v28, v8

    .line 507
    .line 508
    move-object/from16 v23, v13

    .line 509
    .line 510
    goto :goto_c

    .line 511
    :goto_e
    :try_start_1d
    throw v1
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_b

    .line 512
    :catchall_b
    move-exception v0

    .line 513
    move-object/from16 v7, v23

    .line 514
    .line 515
    :try_start_1e
    invoke-static {v7, v1}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 516
    .line 517
    .line 518
    throw v0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_3

    .line 519
    :catchall_c
    move-exception v0

    .line 520
    move-object/from16 v20, v3

    .line 521
    .line 522
    move-object/from16 v28, v8

    .line 523
    .line 524
    goto :goto_9

    .line 525
    :catchall_d
    move-exception v0

    .line 526
    move-object/from16 v20, v3

    .line 527
    .line 528
    move-object/from16 v28, v13

    .line 529
    .line 530
    move-object/from16 v21, v14

    .line 531
    .line 532
    goto :goto_9

    .line 533
    :goto_f
    if-nez v22, :cond_8

    .line 534
    .line 535
    :try_start_1f
    new-instance v3, Ljava/lang/StringBuilder;

    .line 536
    .line 537
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 538
    .line 539
    .line 540
    const-string v4, "\u8df3\u8fc7\u4e0d\u5b58\u5728\u7684\u6587\u4ef6: "

    .line 541
    .line 542
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 543
    .line 544
    .line 545
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 546
    .line 547
    .line 548
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object v3
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_f

    .line 552
    move-object/from16 v4, v21

    .line 553
    .line 554
    :try_start_20
    invoke-static {v4, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 555
    .line 556
    .line 557
    move-object v14, v4

    .line 558
    move-object/from16 v6, v16

    .line 559
    .line 560
    move-object/from16 v5, v17

    .line 561
    .line 562
    move-object/from16 v1, v18

    .line 563
    .line 564
    move-object/from16 v3, v20

    .line 565
    .line 566
    goto :goto_8

    .line 567
    :catchall_e
    move-exception v0

    .line 568
    :goto_10
    move-object v3, v0

    .line 569
    goto/16 :goto_13

    .line 570
    .line 571
    :catchall_f
    move-exception v0

    .line 572
    move-object/from16 v4, v21

    .line 573
    .line 574
    goto :goto_10

    .line 575
    :cond_8
    move-object/from16 v4, v21

    .line 576
    .line 577
    new-instance v0, Ljava/lang/StringBuilder;

    .line 578
    .line 579
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 580
    .line 581
    .line 582
    const-string v3, "Missing export source: "

    .line 583
    .line 584
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 585
    .line 586
    .line 587
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 595
    .line 596
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v0

    .line 600
    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 601
    .line 602
    .line 603
    throw v3
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_e

    .line 604
    :catchall_10
    move-exception v0

    .line 605
    move-object/from16 v20, v3

    .line 606
    .line 607
    move-object/from16 v28, v13

    .line 608
    .line 609
    move-object v4, v14

    .line 610
    const/4 v1, 0x0

    .line 611
    goto :goto_10

    .line 612
    :catchall_11
    move-exception v0

    .line 613
    move-object/from16 v20, v3

    .line 614
    .line 615
    move v1, v5

    .line 616
    :goto_11
    move-object/from16 v28, v13

    .line 617
    .line 618
    move-object v4, v14

    .line 619
    goto :goto_10

    .line 620
    :cond_9
    move-object/from16 v20, v3

    .line 621
    .line 622
    move-object/from16 v17, v5

    .line 623
    .line 624
    move-object/from16 v16, v6

    .line 625
    .line 626
    move-object/from16 v28, v13

    .line 627
    .line 628
    move-object v4, v14

    .line 629
    const/4 v1, 0x0

    .line 630
    :try_start_21
    invoke-virtual {v15}, Ljava/util/zip/ZipOutputStream;->close()V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_12

    .line 631
    .line 632
    .line 633
    :try_start_22
    invoke-virtual/range {v28 .. v28}, Ljava/io/FileOutputStream;->close()V

    .line 634
    .line 635
    .line 636
    const/4 v13, 0x1

    .line 637
    invoke-static/range {v7 .. v13}, LV/i;->a(JLK3/q;LK3/q;LK3/q;LL2/x;Z)V

    .line 638
    .line 639
    .line 640
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    .line 641
    .line 642
    .line 643
    move-result v0

    .line 644
    new-instance v3, Ljava/lang/StringBuilder;

    .line 645
    .line 646
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 647
    .line 648
    .line 649
    const-string v5, "ZIP \u6784\u5efa\u5b8c\u6210: "

    .line 650
    .line 651
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 652
    .line 653
    .line 654
    move-object/from16 v6, v16

    .line 655
    .line 656
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 657
    .line 658
    .line 659
    const-string v5, ", "

    .line 660
    .line 661
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 662
    .line 663
    .line 664
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 665
    .line 666
    .line 667
    const-string v0, " \u4e2a\u6587\u4ef6"

    .line 668
    .line 669
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 670
    .line 671
    .line 672
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 673
    .line 674
    .line 675
    move-result-object v0

    .line 676
    invoke-static {v4, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_22
    .catch Ljava/lang/Exception; {:try_start_22 .. :try_end_22} :catch_2

    .line 677
    .line 678
    .line 679
    const/4 v7, 0x1

    .line 680
    goto :goto_16

    .line 681
    :catch_2
    move-exception v0

    .line 682
    goto :goto_15

    .line 683
    :catchall_12
    move-exception v0

    .line 684
    :goto_12
    move-object v3, v0

    .line 685
    goto :goto_14

    .line 686
    :catchall_13
    move-exception v0

    .line 687
    move-object/from16 v20, v3

    .line 688
    .line 689
    goto :goto_11

    .line 690
    :goto_13
    :try_start_23
    throw v3
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_14

    .line 691
    :catchall_14
    move-exception v0

    .line 692
    :try_start_24
    invoke-static {v15, v3}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 693
    .line 694
    .line 695
    throw v0
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_12

    .line 696
    :catchall_15
    move-exception v0

    .line 697
    move-object/from16 v20, v3

    .line 698
    .line 699
    move-object/from16 v28, v13

    .line 700
    .line 701
    move-object v4, v14

    .line 702
    const/4 v1, 0x0

    .line 703
    goto :goto_12

    .line 704
    :goto_14
    :try_start_25
    throw v3
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_16

    .line 705
    :catchall_16
    move-exception v0

    .line 706
    move-object/from16 v8, v28

    .line 707
    .line 708
    :try_start_26
    invoke-static {v8, v3}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 709
    .line 710
    .line 711
    throw v0
    :try_end_26
    .catch Ljava/lang/Exception; {:try_start_26 .. :try_end_26} :catch_2

    .line 712
    :catch_3
    move-exception v0

    .line 713
    move-object/from16 v20, v3

    .line 714
    .line 715
    move-object v4, v14

    .line 716
    move v1, v15

    .line 717
    goto :goto_15

    .line 718
    :catch_4
    move-exception v0

    .line 719
    move-object/from16 v20, v3

    .line 720
    .line 721
    move v1, v7

    .line 722
    goto/16 :goto_1

    .line 723
    .line 724
    :goto_15
    const-string v3, "ZIP \u6784\u5efa\u5931\u8d25"

    .line 725
    .line 726
    invoke-static {v4, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 727
    .line 728
    .line 729
    move v7, v1

    .line 730
    :goto_16
    new-instance v0, LL2/I;

    .line 731
    .line 732
    const/4 v1, 0x1

    .line 733
    invoke-direct {v0, v2, v7, v1}, LL2/I;-><init>(Ljava/lang/Object;ZI)V

    .line 734
    .line 735
    .line 736
    move-object/from16 v1, v20

    .line 737
    .line 738
    invoke-virtual {v1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 739
    .line 740
    .line 741
    return-void

    .line 742
    :pswitch_0
    move-object v1, v3

    .line 743
    move/from16 v22, v4

    .line 744
    .line 745
    check-cast v6, LL2/X;

    .line 746
    .line 747
    check-cast v5, Lk/W0;

    .line 748
    .line 749
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 750
    .line 751
    new-instance v0, LL2/V;

    .line 752
    .line 753
    move/from16 v3, v22

    .line 754
    .line 755
    invoke-direct {v0, v3, v5}, LL2/V;-><init>(ZLk/W0;)V

    .line 756
    .line 757
    .line 758
    invoke-virtual {v1, v6, v0}, Lcom/mindcloudgo/go/MainActivity;->l(LL2/X;LJ3/a;)Ljava/lang/Integer;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 763
    .line 764
    .line 765
    return-void

    .line 766
    nop

    .line 767
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
