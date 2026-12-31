.class public final synthetic LL2/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:J

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/replay/capture/SessionCaptureStrategy;Lkotlin/jvm/functions/Function2;JLio/sentry/android/replay/ScreenshotRecorderConfig;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LL2/z;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/z;->m:Ljava/lang/Object;

    iput-object p2, p0, LL2/z;->n:Ljava/lang/Object;

    iput-wide p3, p0, LL2/z;->l:J

    iput-object p5, p0, LL2/z;->o:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LL2/z;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/z;->m:Ljava/lang/Object;

    iput-object p2, p0, LL2/z;->n:Ljava/lang/Object;

    iput-object p3, p0, LL2/z;->o:Ljava/lang/Object;

    iput-wide p4, p0, LL2/z;->l:J

    return-void
.end method

.method public synthetic constructor <init>(Lk/W0;JLcom/mindcloudgo/go/MainActivity;LM2/f;)V
    .locals 1

    .line 3
    const/4 v0, 0x0

    iput v0, p0, LL2/z;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/z;->m:Ljava/lang/Object;

    iput-wide p2, p0, LL2/z;->l:J

    iput-object p4, p0, LL2/z;->n:Ljava/lang/Object;

    iput-object p5, p0, LL2/z;->o:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, LL2/z;->k:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, LL2/z;->m:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lio/sentry/android/replay/capture/SessionCaptureStrategy;

    .line 11
    .line 12
    iget-object v2, v1, LL2/z;->n:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 15
    .line 16
    iget-wide v3, v1, LL2/z;->l:J

    .line 17
    .line 18
    iget-object v5, v1, LL2/z;->o:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v5, Lio/sentry/android/replay/ScreenshotRecorderConfig;

    .line 21
    .line 22
    invoke-static {v0, v2, v3, v4, v5}, Lio/sentry/android/replay/capture/SessionCaptureStrategy;->a(Lio/sentry/android/replay/capture/SessionCaptureStrategy;Lkotlin/jvm/functions/Function2;JLio/sentry/android/replay/ScreenshotRecorderConfig;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object v0, v1, LL2/z;->m:Ljava/lang/Object;

    .line 27
    .line 28
    move-object v2, v0

    .line 29
    check-cast v2, Ljava/lang/String;

    .line 30
    .line 31
    iget-object v0, v1, LL2/z;->n:Ljava/lang/Object;

    .line 32
    .line 33
    move-object v3, v0

    .line 34
    check-cast v3, Ljava/lang/String;

    .line 35
    .line 36
    iget-object v0, v1, LL2/z;->o:Ljava/lang/Object;

    .line 37
    .line 38
    move-object v4, v0

    .line 39
    check-cast v4, Ljava/lang/String;

    .line 40
    .line 41
    iget-wide v5, v1, LL2/z;->l:J

    .line 42
    .line 43
    sget-object v7, LL2/i0;->a:LL2/i0;

    .line 44
    .line 45
    const-string v8, "OdinCapture"

    .line 46
    .line 47
    const-string v9, "key"

    .line 48
    .line 49
    sget-object v0, LL2/i0;->d:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 52
    .line 53
    .line 54
    move-result-object v10

    .line 55
    invoke-virtual {v10}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 56
    .line 57
    .line 58
    const/4 v11, 0x1

    .line 59
    :try_start_0
    sget-boolean v0, LL2/i0;->g:Z

    .line 60
    .line 61
    if-eqz v0, :cond_1f

    .line 62
    .line 63
    sget-boolean v0, LL2/i0;->i:Z

    .line 64
    .line 65
    if-nez v0, :cond_1e

    .line 66
    .line 67
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnected()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    const-wide/16 v12, 0x64

    .line 72
    .line 73
    if-eq v0, v11, :cond_0

    .line 74
    .line 75
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnecting()I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-ne v0, v11, :cond_2

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    goto/16 :goto_c

    .line 84
    .line 85
    :catch_0
    move-exception v0

    .line 86
    goto/16 :goto_9

    .line 87
    .line 88
    :cond_0
    :goto_0
    const-string v0, "Residual device session before start, resetting"

    .line 89
    .line 90
    invoke-static {v8, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    .line 92
    .line 93
    :try_start_1
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeDisconnectDevice()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :catch_1
    move-exception v0

    .line 98
    :try_start_2
    const-string v14, "Residual session cleanup failed"

    .line 99
    .line 100
    invoke-static {v8, v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 101
    .line 102
    .line 103
    :goto_1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 104
    .line 105
    .line 106
    move-result-wide v14

    .line 107
    const-wide/16 v16, 0xbb8

    .line 108
    .line 109
    add-long v14, v14, v16

    .line 110
    .line 111
    :goto_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 112
    .line 113
    .line 114
    move-result-wide v16

    .line 115
    cmp-long v0, v16, v14

    .line 116
    .line 117
    if-gez v0, :cond_2

    .line 118
    .line 119
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnected()I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eq v0, v11, :cond_1

    .line 124
    .line 125
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnecting()I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-ne v0, v11, :cond_2

    .line 130
    .line 131
    :cond_1
    invoke-static {v12, v13}, Ljava/lang/Thread;->sleep(J)V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_2
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnected()I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-nez v0, :cond_1d

    .line 140
    .line 141
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnecting()I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-nez v0, :cond_1d

    .line 146
    .line 147
    new-instance v0, Ljava/io/File;

    .line 148
    .line 149
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0}, Ljava/io/File;->canWrite()Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_1c

    .line 160
    .line 161
    invoke-static {v2}, Lk2/a;->P(Ljava/lang/String;)Ljava/util/Map;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    const-string v14, "availableBytes"

    .line 166
    .line 167
    invoke-static {v14, v0}, Lx3/r;->m(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    check-cast v0, Ljava/lang/Number;

    .line 172
    .line 173
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 174
    .line 175
    .line 176
    move-result-wide v14

    .line 177
    const-wide v16, 0x80000000L

    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    cmp-long v0, v14, v16

    .line 183
    .line 184
    if-ltz v0, :cond_1b

    .line 185
    .line 186
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeCloseProject()I

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-nez v0, :cond_1a

    .line 191
    .line 192
    sget-boolean v0, LL2/i0;->i:Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 193
    .line 194
    const-string v14, "\u8bbe\u5907\u5df2\u65ad\u5f00\u6216\u5df2\u53d6\u6d88"

    .line 195
    .line 196
    if-nez v0, :cond_19

    .line 197
    .line 198
    :try_start_3
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 199
    .line 200
    invoke-virtual {v0}, Lcom/example/mindcloudgo/UsbBridge;->snapshot()Ljava/util/Map;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-eqz v0, :cond_19

    .line 213
    .line 214
    invoke-static {v2, v4}, Lcom/mindcloudgo/go/McgNative;->nativeCreateProject(Ljava/lang/String;Ljava/lang/String;)I

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-nez v0, :cond_18

    .line 219
    .line 220
    sput-boolean v11, LL2/i0;->w:Z

    .line 221
    .line 222
    new-instance v0, Ljava/io/File;

    .line 223
    .line 224
    invoke-direct {v0, v2, v4}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    const-string v2, "getAbsolutePath(...)"

    .line 232
    .line 233
    invoke-static {v0, v2}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    sput-object v0, LL2/i0;->l:Ljava/lang/String;

    .line 237
    .line 238
    new-instance v0, Lorg/json/JSONObject;

    .line 239
    .line 240
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 241
    .line 242
    .line 243
    const-string v2, "projectName"

    .line 244
    .line 245
    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    const-string v2, "projectPath"

    .line 250
    .line 251
    new-instance v15, Ljava/lang/StringBuilder;

    .line 252
    .line 253
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 254
    .line 255
    .line 256
    move-wide/from16 v16, v12

    .line 257
    .line 258
    const-string v12, "projects/"

    .line 259
    .line 260
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    const-string v2, "startTime"

    .line 275
    .line 276
    invoke-static {}, Lk2/a;->Q()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    const-string v2, "endTime"

    .line 285
    .line 286
    invoke-static {}, Lk2/a;->Q()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    const-string v2, "captureModel"

    .line 295
    .line 296
    const-string v4, "Odin1"

    .line 297
    .line 298
    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    const-string v2, "captureModelSource"

    .line 303
    .line 304
    const-string v4, "temporary_override"

    .line 305
    .line 306
    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    const-string v2, "saveState"

    .line 311
    .line 312
    const-string v4, "recording"

    .line 313
    .line 314
    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    const-string v2, "saveError"

    .line 319
    .line 320
    const-string v4, "\u91c7\u96c6\u672a\u6b63\u5e38\u7ed3\u675f"

    .line 321
    .line 322
    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    sput-object v0, LL2/i0;->p:Lorg/json/JSONObject;

    .line 327
    .line 328
    new-instance v0, Ljava/io/File;

    .line 329
    .line 330
    sget-object v2, LL2/i0;->l:Ljava/lang/String;

    .line 331
    .line 332
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    sget-object v2, LL2/i0;->p:Lorg/json/JSONObject;

    .line 336
    .line 337
    invoke-static {v2}, LK3/i;->b(Ljava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    invoke-static {v0, v2}, Lk2/a;->W(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 341
    .line 342
    .line 343
    const/4 v0, 0x0

    .line 344
    sput v0, LL2/i0;->D:I

    .line 345
    .line 346
    sget-object v2, LL2/i0;->l:Ljava/lang/String;

    .line 347
    .line 348
    invoke-static {v2}, Lcom/mindcloudgo/go/McgNative;->nativeOpenProject(Ljava/lang/String;)I

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    if-nez v2, :cond_17

    .line 353
    .line 354
    :goto_3
    sget v2, LL2/i0;->D:I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 355
    .line 356
    const-string v4, "\u5de5\u7a0b\u521d\u59cb\u5316\u5931\u8d25"

    .line 357
    .line 358
    const/16 v12, 0x64

    .line 359
    .line 360
    if-ge v2, v12, :cond_5

    .line 361
    .line 362
    :try_start_4
    sget v2, LL2/i0;->D:I

    .line 363
    .line 364
    if-ltz v2, :cond_4

    .line 365
    .line 366
    sget-boolean v2, LL2/i0;->i:Z

    .line 367
    .line 368
    if-nez v2, :cond_3

    .line 369
    .line 370
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 371
    .line 372
    .line 373
    move-result-wide v12

    .line 374
    cmp-long v2, v12, v5

    .line 375
    .line 376
    if-gez v2, :cond_3

    .line 377
    .line 378
    const-wide/16 v12, 0x32

    .line 379
    .line 380
    invoke-static {v12, v13}, Ljava/lang/Thread;->sleep(J)V

    .line 381
    .line 382
    .line 383
    goto :goto_3

    .line 384
    :cond_3
    const-string v0, "\u5df2\u53d6\u6d88\u6216\u521d\u59cb\u5316\u8d85\u65f6"

    .line 385
    .line 386
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 387
    .line 388
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    throw v2

    .line 392
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 393
    .line 394
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 395
    .line 396
    .line 397
    throw v0

    .line 398
    :cond_5
    sget v2, LL2/i0;->D:I

    .line 399
    .line 400
    if-ne v2, v12, :cond_16

    .line 401
    .line 402
    sget-boolean v2, LL2/i0;->i:Z

    .line 403
    .line 404
    if-nez v2, :cond_15

    .line 405
    .line 406
    sget-object v2, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 407
    .line 408
    invoke-virtual {v2}, Lcom/example/mindcloudgo/UsbBridge;->snapshot()Ljava/util/Map;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    invoke-interface {v2, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v2

    .line 416
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    move-result v2

    .line 420
    if-eqz v2, :cond_15

    .line 421
    .line 422
    sput-boolean v11, LL2/i0;->v:Z

    .line 423
    .line 424
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeConnectOdin()I

    .line 425
    .line 426
    .line 427
    move-result v2

    .line 428
    if-nez v2, :cond_14

    .line 429
    .line 430
    :goto_4
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnected()I

    .line 431
    .line 432
    .line 433
    move-result v2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 434
    const-string v4, "\u521d\u59cb\u5316\u8d85\u65f6\uff0c\u8bf7\u68c0\u67e5 USB-C \u8fde\u63a5\u540e\u91cd\u8bd5"

    .line 435
    .line 436
    const-string v12, "\u8fde\u63a5\u5df2\u53d6\u6d88\u6216 USB \u5df2\u65ad\u5f00"

    .line 437
    .line 438
    if-nez v2, :cond_8

    .line 439
    .line 440
    :try_start_5
    sget-boolean v2, LL2/i0;->i:Z

    .line 441
    .line 442
    if-nez v2, :cond_7

    .line 443
    .line 444
    sget-object v2, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 445
    .line 446
    invoke-virtual {v2}, Lcom/example/mindcloudgo/UsbBridge;->snapshot()Ljava/util/Map;

    .line 447
    .line 448
    .line 449
    move-result-object v2

    .line 450
    invoke-interface {v2, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v2

    .line 454
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v2

    .line 458
    if-eqz v2, :cond_7

    .line 459
    .line 460
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 461
    .line 462
    .line 463
    move-result-wide v12

    .line 464
    cmp-long v2, v12, v5

    .line 465
    .line 466
    if-gez v2, :cond_6

    .line 467
    .line 468
    invoke-static/range {v16 .. v17}, Ljava/lang/Thread;->sleep(J)V

    .line 469
    .line 470
    .line 471
    goto :goto_4

    .line 472
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 473
    .line 474
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 475
    .line 476
    .line 477
    throw v0

    .line 478
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 479
    .line 480
    invoke-direct {v0, v12}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    throw v0

    .line 484
    :cond_8
    sget-boolean v2, LL2/i0;->i:Z

    .line 485
    .line 486
    if-nez v2, :cond_13

    .line 487
    .line 488
    sget-object v2, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 489
    .line 490
    invoke-virtual {v2}, Lcom/example/mindcloudgo/UsbBridge;->snapshot()Ljava/util/Map;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    invoke-interface {v2, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v2

    .line 502
    if-eqz v2, :cond_13

    .line 503
    .line 504
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 505
    .line 506
    .line 507
    move-result-wide v13

    .line 508
    cmp-long v2, v13, v5

    .line 509
    .line 510
    if-gez v2, :cond_12

    .line 511
    .line 512
    sget-boolean v2, LL2/i0;->i:Z

    .line 513
    .line 514
    if-nez v2, :cond_11

    .line 515
    .line 516
    new-instance v2, Lorg/json/JSONObject;

    .line 517
    .line 518
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetOdinRecordingStatus()Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v5

    .line 522
    if-nez v5, :cond_9

    .line 523
    .line 524
    const-string v5, "{}"

    .line 525
    .line 526
    :cond_9
    invoke-direct {v2, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    const-string v5, "state"

    .line 530
    .line 531
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 532
    .line 533
    .line 534
    move-result v2

    .line 535
    if-ne v2, v11, :cond_a

    .line 536
    .line 537
    move v2, v11

    .line 538
    goto :goto_5

    .line 539
    :cond_a
    move v2, v0

    .line 540
    :goto_5
    sput-boolean v2, LL2/i0;->q:Z

    .line 541
    .line 542
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 543
    .line 544
    .line 545
    move-result-wide v5

    .line 546
    sput-wide v5, LL2/i0;->x:J

    .line 547
    .line 548
    sput-boolean v11, LL2/i0;->s:Z

    .line 549
    .line 550
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 551
    .line 552
    .line 553
    move-result-wide v5

    .line 554
    const-wide/16 v13, 0x3a98

    .line 555
    .line 556
    add-long/2addr v5, v13

    .line 557
    :goto_6
    sget-boolean v2, LL2/i0;->i:Z

    .line 558
    .line 559
    if-nez v2, :cond_10

    .line 560
    .line 561
    sget-object v2, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 562
    .line 563
    invoke-virtual {v2}, Lcom/example/mindcloudgo/UsbBridge;->snapshot()Ljava/util/Map;

    .line 564
    .line 565
    .line 566
    move-result-object v2

    .line 567
    invoke-interface {v2, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object v2

    .line 571
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 572
    .line 573
    .line 574
    move-result v2

    .line 575
    if-eqz v2, :cond_10

    .line 576
    .line 577
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnected()I

    .line 578
    .line 579
    .line 580
    move-result v2

    .line 581
    if-ne v2, v11, :cond_f

    .line 582
    .line 583
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 584
    .line 585
    .line 586
    move-result-wide v13

    .line 587
    cmp-long v2, v13, v5

    .line 588
    .line 589
    if-gez v2, :cond_e

    .line 590
    .line 591
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPointCloudCounts()[J

    .line 592
    .line 593
    .line 594
    move-result-object v2

    .line 595
    array-length v13, v2

    .line 596
    const-wide/16 v14, 0x0

    .line 597
    .line 598
    if-lez v13, :cond_b

    .line 599
    .line 600
    aget-wide v18, v2, v0

    .line 601
    .line 602
    goto :goto_7

    .line 603
    :cond_b
    move-wide/from16 v18, v14

    .line 604
    .line 605
    :goto_7
    array-length v13, v2

    .line 606
    if-ge v11, v13, :cond_c

    .line 607
    .line 608
    aget-wide v20, v2, v11

    .line 609
    .line 610
    goto :goto_8

    .line 611
    :cond_c
    move-wide/from16 v20, v14

    .line 612
    .line 613
    :goto_8
    add-long v18, v18, v20

    .line 614
    .line 615
    cmp-long v2, v18, v14

    .line 616
    .line 617
    if-gtz v2, :cond_d

    .line 618
    .line 619
    invoke-static/range {v16 .. v17}, Ljava/lang/Thread;->sleep(J)V

    .line 620
    .line 621
    .line 622
    goto :goto_6

    .line 623
    :cond_d
    invoke-virtual {v7, v5, v6}, LL2/i0;->d(J)V

    .line 624
    .line 625
    .line 626
    sget-object v0, LL2/i0;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 627
    .line 628
    new-instance v2, LL2/b0;

    .line 629
    .line 630
    invoke-direct {v2, v11, v3}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 631
    .line 632
    .line 633
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 634
    .line 635
    const-wide/16 v4, 0x1

    .line 636
    .line 637
    invoke-interface {v0, v2, v4, v5, v3}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 638
    .line 639
    .line 640
    goto/16 :goto_b

    .line 641
    .line 642
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 643
    .line 644
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    throw v0

    .line 648
    :cond_f
    const-string v0, "\u8bbe\u5907\u8fde\u63a5\u5df2\u65ad\u5f00\uff0c\u8bf7\u91cd\u65b0\u8fde\u63a5 USB-C \u7ebf"

    .line 649
    .line 650
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 651
    .line 652
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    throw v2

    .line 656
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 657
    .line 658
    invoke-direct {v0, v12}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 659
    .line 660
    .line 661
    throw v0

    .line 662
    :cond_11
    const-string v0, "\u91c7\u96c6\u5df2\u53d6\u6d88"

    .line 663
    .line 664
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 665
    .line 666
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 667
    .line 668
    .line 669
    throw v2

    .line 670
    :cond_12
    const-string v0, "\u8bbe\u5907\u521d\u59cb\u5316\u8d85\u65f6"

    .line 671
    .line 672
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 673
    .line 674
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 675
    .line 676
    .line 677
    throw v2

    .line 678
    :cond_13
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 679
    .line 680
    invoke-direct {v0, v12}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 681
    .line 682
    .line 683
    throw v0

    .line 684
    :cond_14
    const-string v0, "\u8bbe\u5907\u521d\u59cb\u5316\u5931\u8d25"

    .line 685
    .line 686
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 687
    .line 688
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 689
    .line 690
    .line 691
    throw v2

    .line 692
    :cond_15
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 693
    .line 694
    invoke-direct {v0, v14}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 695
    .line 696
    .line 697
    throw v0

    .line 698
    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 699
    .line 700
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 701
    .line 702
    .line 703
    throw v0

    .line 704
    :cond_17
    const-string v0, "\u6253\u5f00\u65b0\u5de5\u7a0b\u5931\u8d25"

    .line 705
    .line 706
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 707
    .line 708
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 709
    .line 710
    .line 711
    throw v2

    .line 712
    :cond_18
    const-string v0, "\u521b\u5efa\u5de5\u7a0b\u5931\u8d25"

    .line 713
    .line 714
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 715
    .line 716
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    throw v2

    .line 720
    :cond_19
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 721
    .line 722
    invoke-direct {v0, v14}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 723
    .line 724
    .line 725
    throw v0

    .line 726
    :cond_1a
    const-string v0, "\u65e7\u5de5\u7a0b\u6536\u5c3e\u5931\u8d25"

    .line 727
    .line 728
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 729
    .line 730
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 731
    .line 732
    .line 733
    throw v2

    .line 734
    :cond_1b
    const-string v0, "\u624b\u673a\u5269\u4f59\u7a7a\u95f4\u4e0d\u8db3 2 GiB\uff0c\u8bf7\u6e05\u7406\u540e\u91cd\u8bd5"

    .line 735
    .line 736
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 737
    .line 738
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 739
    .line 740
    .line 741
    throw v2

    .line 742
    :cond_1c
    const-string v0, "\u9879\u76ee\u76ee\u5f55\u4e0d\u53ef\u5199"

    .line 743
    .line 744
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 745
    .line 746
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 747
    .line 748
    .line 749
    throw v2

    .line 750
    :cond_1d
    const-string v0, "\u5f15\u64ce\u5df2\u8fde\u63a5\u5176\u4ed6\u8bbe\u5907"

    .line 751
    .line 752
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 753
    .line 754
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 755
    .line 756
    .line 757
    throw v2

    .line 758
    :cond_1e
    const-string v0, "\u5df2\u53d6\u6d88"

    .line 759
    .line 760
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 761
    .line 762
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 763
    .line 764
    .line 765
    throw v2

    .line 766
    :cond_1f
    const-string v0, "\u5f15\u64ce\u672a\u5c31\u7eea"

    .line 767
    .line 768
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 769
    .line 770
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 771
    .line 772
    .line 773
    throw v2
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 774
    :goto_9
    :try_start_6
    sput-boolean v11, LL2/i0;->r:Z

    .line 775
    .line 776
    const-string v2, "Capture failed"

    .line 777
    .line 778
    invoke-static {v8, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 779
    .line 780
    .line 781
    sget-boolean v2, LL2/i0;->z:Z

    .line 782
    .line 783
    if-eqz v2, :cond_20

    .line 784
    .line 785
    const-string v0, "\u8bbe\u5907\u521d\u59cb\u5316\u8d85\u65f6\uff0c\u8bf7\u68c0\u67e5 USB-C \u8fde\u63a5\u540e\u91cd\u8bd5"

    .line 786
    .line 787
    goto :goto_a

    .line 788
    :cond_20
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 789
    .line 790
    .line 791
    move-result-object v0

    .line 792
    if-nez v0, :cond_21

    .line 793
    .line 794
    const-string v0, "\u91c7\u96c6\u5931\u8d25"

    .line 795
    .line 796
    :cond_21
    :goto_a
    const-string v2, ""

    .line 797
    .line 798
    invoke-static {v0, v2}, LL2/i0;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 799
    .line 800
    .line 801
    :goto_b
    invoke-virtual {v10}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 802
    .line 803
    .line 804
    return-void

    .line 805
    :goto_c
    invoke-virtual {v10}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 806
    .line 807
    .line 808
    throw v0

    .line 809
    :pswitch_1
    iget-object v0, v1, LL2/z;->m:Ljava/lang/Object;

    .line 810
    .line 811
    check-cast v0, Lk/W0;

    .line 812
    .line 813
    iget-wide v2, v1, LL2/z;->l:J

    .line 814
    .line 815
    iget-object v4, v1, LL2/z;->n:Ljava/lang/Object;

    .line 816
    .line 817
    check-cast v4, Lcom/mindcloudgo/go/MainActivity;

    .line 818
    .line 819
    iget-object v5, v1, LL2/z;->o:Ljava/lang/Object;

    .line 820
    .line 821
    check-cast v5, LM2/f;

    .line 822
    .line 823
    sget-object v6, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 824
    .line 825
    invoke-virtual {v0, v2, v3}, Lk/W0;->n(J)Z

    .line 826
    .line 827
    .line 828
    move-result v0

    .line 829
    new-instance v2, LL2/I;

    .line 830
    .line 831
    const/4 v3, 0x2

    .line 832
    invoke-direct {v2, v5, v0, v3}, LL2/I;-><init>(Ljava/lang/Object;ZI)V

    .line 833
    .line 834
    .line 835
    invoke-virtual {v4, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 836
    .line 837
    .line 838
    return-void

    .line 839
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
