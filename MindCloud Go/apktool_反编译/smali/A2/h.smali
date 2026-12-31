.class public final LA2/h;
.super Landroid/bluetooth/le/ScanCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:LA2/l;


# direct methods
.method public constructor <init>(LA2/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA2/h;->a:LA2/l;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/bluetooth/le/ScanCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onScanFailed(I)V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "onScanFailed: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, LA2/l;->f(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, LA2/h;->a:LA2/l;

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    invoke-virtual {v1, v2, v0}, LA2/l;->v(ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-super {p0, p1}, Landroid/bluetooth/le/ScanCallback;->onScanFailed(I)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    new-instance v2, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v3, "advertisements"

    .line 39
    .line 40
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const-string v3, "success"

    .line 49
    .line 50
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    const-string v2, "error_code"

    .line 54
    .line 55
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    const-string v2, "error_string"

    .line 63
    .line 64
    invoke-static {p1}, LA2/l;->f(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {v0, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    const-string p1, "OnScanResponse"

    .line 72
    .line 73
    invoke-virtual {v1, p1, v0}, LA2/l;->s(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final onScanResult(ILandroid/bluetooth/le/ScanResult;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LA2/h;->a:LA2/l;

    .line 4
    .line 5
    iget-object v2, v1, LA2/l;->A:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    .line 7
    const/4 v3, 0x6

    .line 8
    const-string v4, "onScanResult"

    .line 9
    .line 10
    invoke-virtual {v1, v3, v4}, LA2/l;->v(ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-super/range {p0 .. p2}, Landroid/bluetooth/le/ScanCallback;->onScanResult(ILandroid/bluetooth/le/ScanResult;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual/range {p2 .. p2}, Landroid/bluetooth/le/ScanResult;->getDevice()Landroid/bluetooth/BluetoothDevice;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-virtual/range {p2 .. p2}, Landroid/bluetooth/le/ScanResult;->getScanRecord()Landroid/bluetooth/le/ScanRecord;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    const-string v6, ""

    .line 29
    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    invoke-virtual {v5}, Landroid/bluetooth/le/ScanRecord;->getBytes()[B

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    invoke-static {v7}, LA2/l;->c([B)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object v7, v6

    .line 42
    :goto_0
    iget-object v8, v1, LA2/l;->C:Ljava/util/HashMap;

    .line 43
    .line 44
    const-string v9, "continuous_updates"

    .line 45
    .line 46
    invoke-virtual {v8, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    check-cast v8, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    const/4 v10, 0x0

    .line 57
    if-nez v8, :cond_2

    .line 58
    .line 59
    invoke-virtual {v2, v4}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    if-eqz v8, :cond_1

    .line 64
    .line 65
    invoke-virtual {v2, v4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    check-cast v8, Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    if-eqz v8, :cond_1

    .line 76
    .line 77
    const/4 v8, 0x1

    .line 78
    goto :goto_1

    .line 79
    :cond_1
    move v8, v10

    .line 80
    :goto_1
    invoke-virtual {v2, v4, v7}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    if-eqz v8, :cond_2

    .line 84
    .line 85
    goto/16 :goto_11

    .line 86
    .line 87
    :cond_2
    if-eqz v5, :cond_3

    .line 88
    .line 89
    invoke-virtual {v5}, Landroid/bluetooth/le/ScanRecord;->getDeviceName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    :cond_3
    iget-object v2, v1, LA2/l;->C:Ljava/util/HashMap;

    .line 94
    .line 95
    const-string v5, "with_keywords"

    .line 96
    .line 97
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Ljava/util/List;

    .line 102
    .line 103
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    if-eqz v5, :cond_4

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_4
    if-nez v6, :cond_5

    .line 111
    .line 112
    goto/16 :goto_11

    .line 113
    .line 114
    :cond_5
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    if-eqz v5, :cond_28

    .line 123
    .line 124
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    check-cast v5, Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {v6, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    if-eqz v5, :cond_27

    .line 135
    .line 136
    :goto_3
    iget-object v2, v1, LA2/l;->C:Ljava/util/HashMap;

    .line 137
    .line 138
    invoke-virtual {v2, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    check-cast v2, Ljava/lang/Boolean;

    .line 143
    .line 144
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-eqz v2, :cond_7

    .line 149
    .line 150
    iget-object v2, v1, LA2/l;->B:Ljava/util/concurrent/ConcurrentHashMap;

    .line 151
    .line 152
    invoke-virtual {v2, v4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    if-nez v5, :cond_6

    .line 157
    .line 158
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    invoke-virtual {v2, v4, v5}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    :cond_6
    invoke-virtual {v2, v4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    check-cast v5, Ljava/lang/Integer;

    .line 170
    .line 171
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    add-int/lit8 v6, v5, 0x1

    .line 176
    .line 177
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    invoke-virtual {v2, v4, v6}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    iget-object v2, v1, LA2/l;->C:Ljava/util/HashMap;

    .line 185
    .line 186
    const-string v4, "continuous_divisor"

    .line 187
    .line 188
    invoke-virtual {v2, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    check-cast v2, Ljava/lang/Integer;

    .line 193
    .line 194
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    rem-int/2addr v5, v2

    .line 199
    if-eqz v5, :cond_7

    .line 200
    .line 201
    goto/16 :goto_11

    .line 202
    .line 203
    :cond_7
    new-instance v2, Ljava/util/HashMap;

    .line 204
    .line 205
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 206
    .line 207
    .line 208
    invoke-virtual/range {p2 .. p2}, Landroid/bluetooth/le/ScanResult;->getScanRecord()Landroid/bluetooth/le/ScanRecord;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 213
    .line 214
    const/16 v6, 0x1a

    .line 215
    .line 216
    if-lt v5, v6, :cond_8

    .line 217
    .line 218
    invoke-static/range {p2 .. p2}, LA2/a;->u(Landroid/bluetooth/le/ScanResult;)Z

    .line 219
    .line 220
    .line 221
    move-result v6

    .line 222
    goto :goto_4

    .line 223
    :cond_8
    const/4 v6, 0x1

    .line 224
    :goto_4
    if-eqz v4, :cond_9

    .line 225
    .line 226
    invoke-virtual {v4}, Landroid/bluetooth/le/ScanRecord;->getDeviceName()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    goto :goto_5

    .line 231
    :cond_9
    const/4 v8, 0x0

    .line 232
    :goto_5
    if-eqz v4, :cond_a

    .line 233
    .line 234
    invoke-virtual {v4}, Landroid/bluetooth/le/ScanRecord;->getTxPowerLevel()I

    .line 235
    .line 236
    .line 237
    move-result v12

    .line 238
    goto :goto_6

    .line 239
    :cond_a
    const/high16 v12, -0x80000000

    .line 240
    .line 241
    :goto_6
    const/16 v13, 0xff

    .line 242
    .line 243
    const/4 v14, 0x2

    .line 244
    if-eqz v4, :cond_12

    .line 245
    .line 246
    const/16 v15, 0x19

    .line 247
    .line 248
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 249
    .line 250
    .line 251
    move-result-object v7

    .line 252
    const/16 v16, 0x1

    .line 253
    .line 254
    const/16 v11, 0x21

    .line 255
    .line 256
    if-lt v5, v11, :cond_c

    .line 257
    .line 258
    invoke-static {v4}, LA2/b;->q(Landroid/bluetooth/le/ScanRecord;)Ljava/util/Map;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    invoke-interface {v5, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v11

    .line 266
    if-eqz v11, :cond_b

    .line 267
    .line 268
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v5

    .line 272
    check-cast v5, [B

    .line 273
    .line 274
    array-length v7, v5

    .line 275
    if-ne v7, v14, :cond_b

    .line 276
    .line 277
    aget-byte v7, v5, v10

    .line 278
    .line 279
    and-int/2addr v7, v13

    .line 280
    aget-byte v5, v5, v16

    .line 281
    .line 282
    and-int/2addr v5, v13

    .line 283
    mul-int/lit16 v5, v5, 0x100

    .line 284
    .line 285
    add-int/2addr v5, v7

    .line 286
    move/from16 v17, v10

    .line 287
    .line 288
    goto :goto_9

    .line 289
    :cond_b
    move v5, v10

    .line 290
    move/from16 v17, v5

    .line 291
    .line 292
    goto :goto_9

    .line 293
    :cond_c
    invoke-virtual {v4}, Landroid/bluetooth/le/ScanRecord;->getBytes()[B

    .line 294
    .line 295
    .line 296
    move-result-object v5

    .line 297
    move v7, v10

    .line 298
    :goto_7
    array-length v11, v5

    .line 299
    if-ge v7, v11, :cond_d

    .line 300
    .line 301
    aget-byte v11, v5, v7

    .line 302
    .line 303
    and-int/2addr v11, v13

    .line 304
    if-gtz v11, :cond_e

    .line 305
    .line 306
    :cond_d
    move/from16 v17, v10

    .line 307
    .line 308
    goto :goto_8

    .line 309
    :cond_e
    add-int v9, v7, v11

    .line 310
    .line 311
    move/from16 v17, v10

    .line 312
    .line 313
    array-length v10, v5

    .line 314
    if-lt v9, v10, :cond_f

    .line 315
    .line 316
    goto :goto_8

    .line 317
    :cond_f
    add-int/lit8 v9, v7, 0x1

    .line 318
    .line 319
    aget-byte v9, v5, v9

    .line 320
    .line 321
    and-int/2addr v9, v13

    .line 322
    if-nez v9, :cond_10

    .line 323
    .line 324
    goto :goto_8

    .line 325
    :cond_10
    if-ne v9, v15, :cond_11

    .line 326
    .line 327
    const/4 v9, 0x3

    .line 328
    if-ne v11, v9, :cond_11

    .line 329
    .line 330
    add-int/lit8 v9, v7, 0x3

    .line 331
    .line 332
    aget-byte v9, v5, v9

    .line 333
    .line 334
    and-int/2addr v9, v13

    .line 335
    shl-int/lit8 v9, v9, 0x8

    .line 336
    .line 337
    add-int/2addr v7, v14

    .line 338
    aget-byte v5, v5, v7

    .line 339
    .line 340
    and-int/2addr v5, v13

    .line 341
    or-int/2addr v5, v9

    .line 342
    goto :goto_9

    .line 343
    :cond_11
    add-int/lit8 v11, v11, 0x1

    .line 344
    .line 345
    add-int/2addr v7, v11

    .line 346
    move/from16 v10, v17

    .line 347
    .line 348
    goto :goto_7

    .line 349
    :cond_12
    move/from16 v17, v10

    .line 350
    .line 351
    const/16 v16, 0x1

    .line 352
    .line 353
    :goto_8
    move/from16 v5, v17

    .line 354
    .line 355
    :goto_9
    if-eqz v4, :cond_17

    .line 356
    .line 357
    invoke-virtual {v4}, Landroid/bluetooth/le/ScanRecord;->getBytes()[B

    .line 358
    .line 359
    .line 360
    move-result-object v7

    .line 361
    new-instance v9, Ljava/io/ByteArrayOutputStream;

    .line 362
    .line 363
    invoke-direct {v9}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 364
    .line 365
    .line 366
    move/from16 v10, v17

    .line 367
    .line 368
    :goto_a
    array-length v11, v7

    .line 369
    if-ge v10, v11, :cond_16

    .line 370
    .line 371
    aget-byte v11, v7, v10

    .line 372
    .line 373
    and-int/2addr v11, v13

    .line 374
    if-gtz v11, :cond_13

    .line 375
    .line 376
    goto :goto_b

    .line 377
    :cond_13
    add-int v15, v10, v11

    .line 378
    .line 379
    array-length v14, v7

    .line 380
    if-lt v15, v14, :cond_14

    .line 381
    .line 382
    goto :goto_b

    .line 383
    :cond_14
    add-int/lit8 v14, v10, 0x1

    .line 384
    .line 385
    aget-byte v14, v7, v14

    .line 386
    .line 387
    and-int/2addr v14, v13

    .line 388
    if-ne v14, v13, :cond_15

    .line 389
    .line 390
    const/4 v14, 0x2

    .line 391
    if-lt v11, v14, :cond_15

    .line 392
    .line 393
    add-int/lit8 v14, v10, 0x2

    .line 394
    .line 395
    add-int/lit8 v15, v11, -0x1

    .line 396
    .line 397
    invoke-virtual {v9, v7, v14, v15}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 398
    .line 399
    .line 400
    :cond_15
    add-int/lit8 v11, v11, 0x1

    .line 401
    .line 402
    add-int/2addr v10, v11

    .line 403
    const/4 v14, 0x2

    .line 404
    goto :goto_a

    .line 405
    :cond_16
    :goto_b
    invoke-virtual {v9}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 406
    .line 407
    .line 408
    move-result-object v7

    .line 409
    goto :goto_c

    .line 410
    :cond_17
    const/4 v7, 0x0

    .line 411
    :goto_c
    if-eqz v4, :cond_18

    .line 412
    .line 413
    invoke-virtual {v4}, Landroid/bluetooth/le/ScanRecord;->getServiceUuids()Ljava/util/List;

    .line 414
    .line 415
    .line 416
    move-result-object v9

    .line 417
    goto :goto_d

    .line 418
    :cond_18
    const/4 v9, 0x0

    .line 419
    :goto_d
    if-eqz v4, :cond_19

    .line 420
    .line 421
    invoke-virtual {v4}, Landroid/bluetooth/le/ScanRecord;->getServiceData()Ljava/util/Map;

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    goto :goto_e

    .line 426
    :cond_19
    const/4 v4, 0x0

    .line 427
    :goto_e
    new-instance v10, Ljava/util/HashMap;

    .line 428
    .line 429
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 430
    .line 431
    .line 432
    if-eqz v7, :cond_1a

    .line 433
    .line 434
    array-length v11, v7

    .line 435
    const/4 v14, 0x2

    .line 436
    if-lt v11, v14, :cond_1a

    .line 437
    .line 438
    aget-byte v11, v7, v17

    .line 439
    .line 440
    and-int/2addr v11, v13

    .line 441
    aget-byte v15, v7, v16

    .line 442
    .line 443
    and-int/2addr v13, v15

    .line 444
    shl-int/lit8 v13, v13, 0x8

    .line 445
    .line 446
    or-int/2addr v11, v13

    .line 447
    array-length v13, v7

    .line 448
    sub-int/2addr v13, v14

    .line 449
    new-array v15, v13, [B

    .line 450
    .line 451
    move/from16 v0, v17

    .line 452
    .line 453
    invoke-static {v7, v14, v15, v0, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 454
    .line 455
    .line 456
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    invoke-virtual {v10, v0, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    :cond_1a
    new-instance v0, Ljava/util/HashMap;

    .line 464
    .line 465
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 466
    .line 467
    .line 468
    if-eqz v4, :cond_1b

    .line 469
    .line 470
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 471
    .line 472
    .line 473
    move-result-object v7

    .line 474
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 475
    .line 476
    .line 477
    move-result-object v7

    .line 478
    :goto_f
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 479
    .line 480
    .line 481
    move-result v11

    .line 482
    if-eqz v11, :cond_1b

    .line 483
    .line 484
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v11

    .line 488
    check-cast v11, Ljava/util/Map$Entry;

    .line 489
    .line 490
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v13

    .line 494
    check-cast v13, Landroid/os/ParcelUuid;

    .line 495
    .line 496
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v11

    .line 500
    check-cast v11, [B

    .line 501
    .line 502
    invoke-virtual {v13}, Landroid/os/ParcelUuid;->getUuid()Ljava/util/UUID;

    .line 503
    .line 504
    .line 505
    move-result-object v13

    .line 506
    invoke-static {v13}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v13

    .line 510
    invoke-virtual {v0, v13, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    goto :goto_f

    .line 514
    :cond_1b
    new-instance v7, Ljava/util/ArrayList;

    .line 515
    .line 516
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 517
    .line 518
    .line 519
    if-eqz v9, :cond_1c

    .line 520
    .line 521
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 522
    .line 523
    .line 524
    move-result-object v11

    .line 525
    :goto_10
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 526
    .line 527
    .line 528
    move-result v13

    .line 529
    if-eqz v13, :cond_1c

    .line 530
    .line 531
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v13

    .line 535
    check-cast v13, Landroid/os/ParcelUuid;

    .line 536
    .line 537
    invoke-virtual {v13}, Landroid/os/ParcelUuid;->getUuid()Ljava/util/UUID;

    .line 538
    .line 539
    .line 540
    move-result-object v13

    .line 541
    invoke-static {v13}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v13

    .line 545
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    goto :goto_10

    .line 549
    :cond_1c
    new-instance v11, Ljava/util/HashMap;

    .line 550
    .line 551
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v13

    .line 558
    if-eqz v13, :cond_1d

    .line 559
    .line 560
    const-string v13, "remote_id"

    .line 561
    .line 562
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object v14

    .line 566
    invoke-virtual {v11, v13, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    :cond_1d
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v13

    .line 573
    if-eqz v13, :cond_1e

    .line 574
    .line 575
    const-string v13, "platform_name"

    .line 576
    .line 577
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v3

    .line 581
    invoke-virtual {v11, v13, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    :cond_1e
    if-eqz v6, :cond_1f

    .line 585
    .line 586
    const-string v3, "connectable"

    .line 587
    .line 588
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 589
    .line 590
    .line 591
    move-result-object v6

    .line 592
    invoke-virtual {v11, v3, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    :cond_1f
    if-eqz v8, :cond_20

    .line 596
    .line 597
    const-string v3, "adv_name"

    .line 598
    .line 599
    invoke-virtual {v11, v3, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    :cond_20
    const/high16 v3, -0x80000000

    .line 603
    .line 604
    if-eq v12, v3, :cond_21

    .line 605
    .line 606
    const-string v3, "tx_power_level"

    .line 607
    .line 608
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 609
    .line 610
    .line 611
    move-result-object v6

    .line 612
    invoke-virtual {v11, v3, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    :cond_21
    if-eqz v5, :cond_22

    .line 616
    .line 617
    const-string v3, "appearance"

    .line 618
    .line 619
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 620
    .line 621
    .line 622
    move-result-object v5

    .line 623
    invoke-virtual {v11, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    :cond_22
    invoke-virtual {v10}, Ljava/util/HashMap;->size()I

    .line 627
    .line 628
    .line 629
    move-result v3

    .line 630
    if-eqz v3, :cond_23

    .line 631
    .line 632
    const-string v3, "manufacturer_data"

    .line 633
    .line 634
    invoke-virtual {v11, v3, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    :cond_23
    if-eqz v4, :cond_24

    .line 638
    .line 639
    const-string v3, "service_data"

    .line 640
    .line 641
    invoke-virtual {v11, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 642
    .line 643
    .line 644
    :cond_24
    if-eqz v9, :cond_25

    .line 645
    .line 646
    const-string v0, "service_uuids"

    .line 647
    .line 648
    invoke-virtual {v11, v0, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    :cond_25
    invoke-virtual/range {p2 .. p2}, Landroid/bluetooth/le/ScanResult;->getRssi()I

    .line 652
    .line 653
    .line 654
    move-result v0

    .line 655
    if-eqz v0, :cond_26

    .line 656
    .line 657
    invoke-virtual/range {p2 .. p2}, Landroid/bluetooth/le/ScanResult;->getRssi()I

    .line 658
    .line 659
    .line 660
    move-result v0

    .line 661
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 662
    .line 663
    .line 664
    move-result-object v0

    .line 665
    const-string v3, "rssi"

    .line 666
    .line 667
    invoke-virtual {v11, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 668
    .line 669
    .line 670
    :cond_26
    filled-new-array {v11}, [Ljava/util/HashMap;

    .line 671
    .line 672
    .line 673
    move-result-object v0

    .line 674
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 675
    .line 676
    .line 677
    move-result-object v0

    .line 678
    const-string v3, "advertisements"

    .line 679
    .line 680
    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 681
    .line 682
    .line 683
    const-string v0, "OnScanResponse"

    .line 684
    .line 685
    invoke-virtual {v1, v0, v2}, LA2/l;->s(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 686
    .line 687
    .line 688
    return-void

    .line 689
    :cond_27
    move-object/from16 v0, p0

    .line 690
    .line 691
    goto/16 :goto_2

    .line 692
    .line 693
    :cond_28
    :goto_11
    return-void
.end method
