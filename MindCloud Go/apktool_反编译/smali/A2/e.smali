.class public final synthetic LA2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA2/k;


# instance fields
.field public final synthetic a:LA2/l;

.field public final synthetic b:LM2/f;

.field public final synthetic c:I

.field public final synthetic d:Z

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:Ljava/util/List;

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:Ljava/util/List;

.field public final synthetic i:Ljava/util/List;

.field public final synthetic j:Ljava/util/List;

.field public final synthetic k:Ljava/util/HashMap;


# direct methods
.method public synthetic constructor <init>(LA2/l;LM2/f;IZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/HashMap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA2/e;->a:LA2/l;

    iput-object p2, p0, LA2/e;->b:LM2/f;

    iput p3, p0, LA2/e;->c:I

    iput-boolean p4, p0, LA2/e;->d:Z

    iput-object p5, p0, LA2/e;->e:Ljava/util/List;

    iput-object p6, p0, LA2/e;->f:Ljava/util/List;

    iput-object p7, p0, LA2/e;->g:Ljava/util/List;

    iput-object p8, p0, LA2/e;->h:Ljava/util/List;

    iput-object p9, p0, LA2/e;->i:Ljava/util/List;

    iput-object p10, p0, LA2/e;->j:Ljava/util/List;

    iput-object p11, p0, LA2/e;->k:Ljava/util/HashMap;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Z)V
    .locals 10

    .line 1
    iget-object v0, p0, LA2/e;->a:LA2/l;

    .line 2
    .line 3
    iget-object v1, p0, LA2/e;->b:LM2/f;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "startScan"

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    const-string p2, "Permission "

    .line 11
    .line 12
    const-string v0, " required to scan devices"

    .line 13
    .line 14
    invoke-static {p2, p1, v0}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v1, v3, p1, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    :try_start_0
    iget-object p1, v0, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->getState()I

    .line 25
    .line 26
    .line 27
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    const/16 p2, 0xc

    .line 29
    .line 30
    if-ne p1, p2, :cond_b

    .line 31
    .line 32
    iget-object p1, v0, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->getBluetoothLeScanner()Landroid/bluetooth/le/BluetoothLeScanner;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    const-string p1, "getBluetoothLeScanner() is null. Is the Adapter on?"

    .line 41
    .line 42
    invoke-virtual {v1, v3, p1, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    new-instance p2, Landroid/bluetooth/le/ScanSettings$Builder;

    .line 47
    .line 48
    invoke-direct {p2}, Landroid/bluetooth/le/ScanSettings$Builder;-><init>()V

    .line 49
    .line 50
    .line 51
    iget v2, p0, LA2/e;->c:I

    .line 52
    .line 53
    invoke-virtual {p2, v2}, Landroid/bluetooth/le/ScanSettings$Builder;->setScanMode(I)Landroid/bluetooth/le/ScanSettings$Builder;

    .line 54
    .line 55
    .line 56
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 57
    .line 58
    const/16 v3, 0x1a

    .line 59
    .line 60
    if-lt v2, v3, :cond_2

    .line 61
    .line 62
    invoke-static {p2}, LA2/a;->n(Landroid/bluetooth/le/ScanSettings$Builder;)V

    .line 63
    .line 64
    .line 65
    iget-boolean v2, p0, LA2/e;->d:Z

    .line 66
    .line 67
    invoke-static {p2, v2}, LA2/a;->o(Landroid/bluetooth/le/ScanSettings$Builder;Z)V

    .line 68
    .line 69
    .line 70
    :cond_2
    invoke-virtual {p2}, Landroid/bluetooth/le/ScanSettings$Builder;->build()Landroid/bluetooth/le/ScanSettings;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    new-instance v2, Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 77
    .line 78
    .line 79
    const/4 v3, 0x0

    .line 80
    move v4, v3

    .line 81
    :goto_0
    iget-object v5, p0, LA2/e;->e:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-ge v4, v6, :cond_3

    .line 88
    .line 89
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-static {v5}, LA2/l;->w(Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-static {v5}, Landroid/os/ParcelUuid;->fromString(Ljava/lang/String;)Landroid/os/ParcelUuid;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    new-instance v6, Landroid/bluetooth/le/ScanFilter$Builder;

    .line 102
    .line 103
    invoke-direct {v6}, Landroid/bluetooth/le/ScanFilter$Builder;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v6, v5}, Landroid/bluetooth/le/ScanFilter$Builder;->setServiceUuid(Landroid/os/ParcelUuid;)Landroid/bluetooth/le/ScanFilter$Builder;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    invoke-virtual {v5}, Landroid/bluetooth/le/ScanFilter$Builder;->build()Landroid/bluetooth/le/ScanFilter;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    add-int/lit8 v4, v4, 0x1

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_3
    move v4, v3

    .line 121
    :goto_1
    iget-object v5, p0, LA2/e;->f:Ljava/util/List;

    .line 122
    .line 123
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    if-ge v4, v6, :cond_4

    .line 128
    .line 129
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    check-cast v5, Ljava/lang/String;

    .line 134
    .line 135
    new-instance v6, Landroid/bluetooth/le/ScanFilter$Builder;

    .line 136
    .line 137
    invoke-direct {v6}, Landroid/bluetooth/le/ScanFilter$Builder;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v6, v5}, Landroid/bluetooth/le/ScanFilter$Builder;->setDeviceAddress(Ljava/lang/String;)Landroid/bluetooth/le/ScanFilter$Builder;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    invoke-virtual {v5}, Landroid/bluetooth/le/ScanFilter$Builder;->build()Landroid/bluetooth/le/ScanFilter;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    add-int/lit8 v4, v4, 0x1

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_4
    move v4, v3

    .line 155
    :goto_2
    iget-object v5, p0, LA2/e;->g:Ljava/util/List;

    .line 156
    .line 157
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    if-ge v4, v6, :cond_5

    .line 162
    .line 163
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    check-cast v5, Ljava/lang/String;

    .line 168
    .line 169
    new-instance v6, Landroid/bluetooth/le/ScanFilter$Builder;

    .line 170
    .line 171
    invoke-direct {v6}, Landroid/bluetooth/le/ScanFilter$Builder;-><init>()V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v6, v5}, Landroid/bluetooth/le/ScanFilter$Builder;->setDeviceName(Ljava/lang/String;)Landroid/bluetooth/le/ScanFilter$Builder;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    invoke-virtual {v5}, Landroid/bluetooth/le/ScanFilter$Builder;->build()Landroid/bluetooth/le/ScanFilter;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    add-int/lit8 v4, v4, 0x1

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_5
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 189
    .line 190
    const/16 v5, 0x21

    .line 191
    .line 192
    if-lt v4, v5, :cond_6

    .line 193
    .line 194
    iget-object v4, p0, LA2/e;->h:Ljava/util/List;

    .line 195
    .line 196
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 197
    .line 198
    .line 199
    move-result v4

    .line 200
    if-lez v4, :cond_6

    .line 201
    .line 202
    new-instance v4, Landroid/bluetooth/le/ScanFilter$Builder;

    .line 203
    .line 204
    invoke-direct {v4}, Landroid/bluetooth/le/ScanFilter$Builder;-><init>()V

    .line 205
    .line 206
    .line 207
    invoke-static {v4}, LA2/b;->x(Landroid/bluetooth/le/ScanFilter$Builder;)Landroid/bluetooth/le/ScanFilter$Builder;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    invoke-virtual {v4}, Landroid/bluetooth/le/ScanFilter$Builder;->build()Landroid/bluetooth/le/ScanFilter;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    new-instance v5, Landroid/bluetooth/le/ScanFilter$Builder;

    .line 216
    .line 217
    invoke-direct {v5}, Landroid/bluetooth/le/ScanFilter$Builder;-><init>()V

    .line 218
    .line 219
    .line 220
    invoke-static {v5}, LA2/b;->d(Landroid/bluetooth/le/ScanFilter$Builder;)Landroid/bluetooth/le/ScanFilter$Builder;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-virtual {v5}, Landroid/bluetooth/le/ScanFilter$Builder;->build()Landroid/bluetooth/le/ScanFilter;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    :cond_6
    move v4, v3

    .line 235
    :goto_3
    iget-object v5, p0, LA2/e;->i:Ljava/util/List;

    .line 236
    .line 237
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 238
    .line 239
    .line 240
    move-result v6

    .line 241
    const-string v7, "mask"

    .line 242
    .line 243
    const-string v8, "data"

    .line 244
    .line 245
    if-ge v4, v6, :cond_8

    .line 246
    .line 247
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v5

    .line 251
    check-cast v5, Ljava/util/HashMap;

    .line 252
    .line 253
    const-string v6, "manufacturer_id"

    .line 254
    .line 255
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v6

    .line 259
    check-cast v6, Ljava/lang/Integer;

    .line 260
    .line 261
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 262
    .line 263
    .line 264
    move-result v6

    .line 265
    invoke-virtual {v5, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v8

    .line 269
    check-cast v8, [B

    .line 270
    .line 271
    invoke-virtual {v5, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    check-cast v5, [B

    .line 276
    .line 277
    array-length v7, v5

    .line 278
    if-nez v7, :cond_7

    .line 279
    .line 280
    new-instance v5, Landroid/bluetooth/le/ScanFilter$Builder;

    .line 281
    .line 282
    invoke-direct {v5}, Landroid/bluetooth/le/ScanFilter$Builder;-><init>()V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v5, v6, v8}, Landroid/bluetooth/le/ScanFilter$Builder;->setManufacturerData(I[B)Landroid/bluetooth/le/ScanFilter$Builder;

    .line 286
    .line 287
    .line 288
    move-result-object v5

    .line 289
    invoke-virtual {v5}, Landroid/bluetooth/le/ScanFilter$Builder;->build()Landroid/bluetooth/le/ScanFilter;

    .line 290
    .line 291
    .line 292
    move-result-object v5

    .line 293
    goto :goto_4

    .line 294
    :cond_7
    new-instance v7, Landroid/bluetooth/le/ScanFilter$Builder;

    .line 295
    .line 296
    invoke-direct {v7}, Landroid/bluetooth/le/ScanFilter$Builder;-><init>()V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v7, v6, v8, v5}, Landroid/bluetooth/le/ScanFilter$Builder;->setManufacturerData(I[B[B)Landroid/bluetooth/le/ScanFilter$Builder;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    invoke-virtual {v5}, Landroid/bluetooth/le/ScanFilter$Builder;->build()Landroid/bluetooth/le/ScanFilter;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    :goto_4
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    add-int/lit8 v4, v4, 0x1

    .line 311
    .line 312
    goto :goto_3

    .line 313
    :cond_8
    :goto_5
    iget-object v4, p0, LA2/e;->j:Ljava/util/List;

    .line 314
    .line 315
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 316
    .line 317
    .line 318
    move-result v5

    .line 319
    if-ge v3, v5, :cond_a

    .line 320
    .line 321
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    check-cast v4, Ljava/util/HashMap;

    .line 326
    .line 327
    const-string v5, "service"

    .line 328
    .line 329
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v5

    .line 333
    check-cast v5, Ljava/lang/String;

    .line 334
    .line 335
    invoke-static {v5}, LA2/l;->w(Ljava/lang/Object;)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v5

    .line 339
    invoke-static {v5}, Landroid/os/ParcelUuid;->fromString(Ljava/lang/String;)Landroid/os/ParcelUuid;

    .line 340
    .line 341
    .line 342
    move-result-object v5

    .line 343
    invoke-virtual {v4, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    check-cast v6, [B

    .line 348
    .line 349
    invoke-virtual {v4, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v4

    .line 353
    check-cast v4, [B

    .line 354
    .line 355
    array-length v9, v4

    .line 356
    if-nez v9, :cond_9

    .line 357
    .line 358
    new-instance v4, Landroid/bluetooth/le/ScanFilter$Builder;

    .line 359
    .line 360
    invoke-direct {v4}, Landroid/bluetooth/le/ScanFilter$Builder;-><init>()V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v4, v5, v6}, Landroid/bluetooth/le/ScanFilter$Builder;->setServiceData(Landroid/os/ParcelUuid;[B)Landroid/bluetooth/le/ScanFilter$Builder;

    .line 364
    .line 365
    .line 366
    move-result-object v4

    .line 367
    invoke-virtual {v4}, Landroid/bluetooth/le/ScanFilter$Builder;->build()Landroid/bluetooth/le/ScanFilter;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    goto :goto_6

    .line 372
    :cond_9
    new-instance v9, Landroid/bluetooth/le/ScanFilter$Builder;

    .line 373
    .line 374
    invoke-direct {v9}, Landroid/bluetooth/le/ScanFilter$Builder;-><init>()V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v9, v5, v6, v4}, Landroid/bluetooth/le/ScanFilter$Builder;->setServiceData(Landroid/os/ParcelUuid;[B[B)Landroid/bluetooth/le/ScanFilter$Builder;

    .line 378
    .line 379
    .line 380
    move-result-object v4

    .line 381
    invoke-virtual {v4}, Landroid/bluetooth/le/ScanFilter$Builder;->build()Landroid/bluetooth/le/ScanFilter;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    :goto_6
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    add-int/lit8 v3, v3, 0x1

    .line 389
    .line 390
    goto :goto_5

    .line 391
    :cond_a
    iget-object v3, p0, LA2/e;->k:Ljava/util/HashMap;

    .line 392
    .line 393
    iput-object v3, v0, LA2/l;->C:Ljava/util/HashMap;

    .line 394
    .line 395
    iget-object v3, v0, LA2/l;->A:Ljava/util/concurrent/ConcurrentHashMap;

    .line 396
    .line 397
    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 398
    .line 399
    .line 400
    iget-object v3, v0, LA2/l;->B:Ljava/util/concurrent/ConcurrentHashMap;

    .line 401
    .line 402
    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 403
    .line 404
    .line 405
    invoke-virtual {v0}, LA2/l;->q()Landroid/bluetooth/le/ScanCallback;

    .line 406
    .line 407
    .line 408
    move-result-object v3

    .line 409
    invoke-virtual {p1, v2, p2, v3}, Landroid/bluetooth/le/BluetoothLeScanner;->startScan(Ljava/util/List;Landroid/bluetooth/le/ScanSettings;Landroid/bluetooth/le/ScanCallback;)V

    .line 410
    .line 411
    .line 412
    const/4 p1, 0x1

    .line 413
    iput-boolean p1, v0, LA2/l;->o:Z

    .line 414
    .line 415
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 416
    .line 417
    invoke-virtual {v1, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    return-void

    .line 421
    :catch_0
    :cond_b
    const-string p1, "Bluetooth must be turned on"

    .line 422
    .line 423
    invoke-virtual {v1, v3, p1, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 424
    .line 425
    .line 426
    return-void
.end method
