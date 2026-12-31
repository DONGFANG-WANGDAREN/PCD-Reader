.class public final synthetic LL2/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LM2/f;


# direct methods
.method public synthetic constructor <init>(LM2/f;I)V
    .locals 0

    .line 1
    iput p2, p0, LL2/K;->k:I

    iput-object p1, p0, LL2/K;->l:LM2/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, LL2/K;->k:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "body"

    .line 5
    .line 6
    const-string v3, "\u65e0\u6cd5\u83b7\u53d6\u8702\u7a9d\u7f51\u7edc"

    .line 7
    .line 8
    const-string v4, "error"

    .line 9
    .line 10
    const/4 v5, -0x1

    .line 11
    const-string v6, "statusCode"

    .line 12
    .line 13
    const-string v7, "success"

    .line 14
    .line 15
    const/4 v8, 0x0

    .line 16
    packed-switch v0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LL2/K;->l:LM2/f;

    .line 20
    .line 21
    const-string v2, "key"

    .line 22
    .line 23
    :try_start_0
    sget-object v3, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/example/mindcloudgo/UsbBridge;->snapshot()Ljava/util/Map;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    sget-object v5, LL2/i0;->d:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 34
    .line 35
    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    :try_start_1
    sget-boolean v6, LL2/i0;->g:Z

    .line 43
    .line 44
    if-eqz v6, :cond_5

    .line 45
    .line 46
    sget-object v6, LL2/i0;->a:LL2/i0;

    .line 47
    .line 48
    invoke-static {}, LL2/i0;->c()Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-nez v6, :cond_4

    .line 53
    .line 54
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetOdinDeviceInfo()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 58
    if-eqz v6, :cond_3

    .line 59
    .line 60
    :try_start_2
    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3}, Lcom/example/mindcloudgo/UsbBridge;->snapshot()Ljava/util/Map;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-static {v4, v2}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_2

    .line 76
    .line 77
    new-instance v3, Lorg/json/JSONObject;

    .line 78
    .line 79
    invoke-direct {v3, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string v5, "state"

    .line 83
    .line 84
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    const-string v5, "ready"

    .line 89
    .line 90
    invoke-static {v3, v5}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-eqz v3, :cond_2

    .line 95
    .line 96
    sput-object v6, LL2/i0;->n:Ljava/lang/String;

    .line 97
    .line 98
    instance-of v3, v4, Ljava/lang/String;

    .line 99
    .line 100
    if-eqz v3, :cond_0

    .line 101
    .line 102
    move-object v8, v4

    .line 103
    check-cast v8, Ljava/lang/String;

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catchall_0
    move-exception v0

    .line 107
    goto :goto_5

    .line 108
    :catch_0
    move-exception v2

    .line 109
    goto :goto_3

    .line 110
    :cond_0
    :goto_0
    if-nez v8, :cond_1

    .line 111
    .line 112
    const-string v8, ""

    .line 113
    .line 114
    :cond_1
    sput-object v8, LL2/i0;->o:Ljava/lang/String;

    .line 115
    .line 116
    :cond_2
    sget-object v3, LL2/i0;->f:Landroid/os/Handler;

    .line 117
    .line 118
    new-instance v4, LL2/h0;

    .line 119
    .line 120
    invoke-direct {v4, v0, v2, v6}, LL2/h0;-><init>(LM2/f;ZLjava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 124
    .line 125
    .line 126
    :goto_1
    sget-object v0, LL2/i0;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 129
    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_3
    :try_start_3
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 133
    .line 134
    const-string v3, "\u8eab\u4efd\u67e5\u8be2\u5931\u8d25"

    .line 135
    .line 136
    invoke-direct {v2, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw v2

    .line 140
    :catchall_1
    move-exception v2

    .line 141
    goto :goto_2

    .line 142
    :cond_4
    const-string v2, "\u91c7\u96c6\u4e2d\u4e0d\u67e5\u8be2\u56fa\u4ef6"

    .line 143
    .line 144
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 145
    .line 146
    invoke-direct {v3, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    throw v3

    .line 150
    :cond_5
    const-string v2, "\u5f15\u64ce\u672a\u5c31\u7eea"

    .line 151
    .line 152
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 153
    .line 154
    invoke-direct {v3, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 158
    :goto_2
    :try_start_4
    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 159
    .line 160
    .line 161
    throw v2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 162
    :goto_3
    :try_start_5
    const-string v3, "OdinCapture"

    .line 163
    .line 164
    const-string v4, "Identity query failed"

    .line 165
    .line 166
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 167
    .line 168
    .line 169
    sget-object v3, LL2/i0;->f:Landroid/os/Handler;

    .line 170
    .line 171
    new-instance v4, LL2/N;

    .line 172
    .line 173
    const/4 v5, 0x1

    .line 174
    invoke-direct {v4, v0, v2, v5}, LL2/N;-><init>(LM2/f;Ljava/lang/Exception;I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :goto_4
    return-void

    .line 182
    :goto_5
    sget-object v2, LL2/i0;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 183
    .line 184
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 185
    .line 186
    .line 187
    throw v0

    .line 188
    :pswitch_0
    iget-object v0, p0, LL2/K;->l:LM2/f;

    .line 189
    .line 190
    sget-object v1, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 191
    .line 192
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 193
    .line 194
    new-instance v9, Lw3/c;

    .line 195
    .line 196
    invoke-direct {v9, v7, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    new-instance v5, Lw3/c;

    .line 204
    .line 205
    invoke-direct {v5, v6, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    new-instance v1, Lw3/c;

    .line 209
    .line 210
    invoke-direct {v1, v2, v8}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    new-instance v2, Lw3/c;

    .line 214
    .line 215
    invoke-direct {v2, v4, v3}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    filled-new-array {v9, v5, v1, v2}, [Lw3/c;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-virtual {v0, v1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :pswitch_1
    iget-object v0, p0, LL2/K;->l:LM2/f;

    .line 231
    .line 232
    sget-object v1, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 233
    .line 234
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 235
    .line 236
    new-instance v9, Lw3/c;

    .line 237
    .line 238
    invoke-direct {v9, v7, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    new-instance v5, Lw3/c;

    .line 246
    .line 247
    invoke-direct {v5, v6, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    new-instance v1, Lw3/c;

    .line 251
    .line 252
    invoke-direct {v1, v2, v8}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    new-instance v2, Lw3/c;

    .line 256
    .line 257
    invoke-direct {v2, v4, v3}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    filled-new-array {v9, v5, v1, v2}, [Lw3/c;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-virtual {v0, v1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    return-void

    .line 272
    :pswitch_2
    iget-object v0, p0, LL2/K;->l:LM2/f;

    .line 273
    .line 274
    sget-object v1, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 275
    .line 276
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 277
    .line 278
    new-instance v2, Lw3/c;

    .line 279
    .line 280
    invoke-direct {v2, v7, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    new-instance v5, Lw3/c;

    .line 288
    .line 289
    invoke-direct {v5, v6, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    new-instance v1, Lw3/c;

    .line 293
    .line 294
    invoke-direct {v1, v4, v3}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    filled-new-array {v2, v5, v1}, [Lw3/c;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    invoke-virtual {v0, v1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    return-void

    .line 309
    :pswitch_3
    iget-object v0, p0, LL2/K;->l:LM2/f;

    .line 310
    .line 311
    sget-object v1, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 312
    .line 313
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 314
    .line 315
    new-instance v9, Lw3/c;

    .line 316
    .line 317
    invoke-direct {v9, v7, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    new-instance v5, Lw3/c;

    .line 325
    .line 326
    invoke-direct {v5, v6, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    new-instance v1, Lw3/c;

    .line 330
    .line 331
    invoke-direct {v1, v2, v8}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    new-instance v2, Lw3/c;

    .line 335
    .line 336
    invoke-direct {v2, v4, v3}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    filled-new-array {v9, v5, v1, v2}, [Lw3/c;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    invoke-virtual {v0, v1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    return-void

    .line 351
    :pswitch_4
    iget-object v0, p0, LL2/K;->l:LM2/f;

    .line 352
    .line 353
    sget-object v2, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 354
    .line 355
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    invoke-virtual {v0, v1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 360
    .line 361
    .line 362
    return-void

    .line 363
    :pswitch_5
    iget-object v0, p0, LL2/K;->l:LM2/f;

    .line 364
    .line 365
    sget-object v1, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 366
    .line 367
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 368
    .line 369
    invoke-virtual {v0, v1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    return-void

    .line 373
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
