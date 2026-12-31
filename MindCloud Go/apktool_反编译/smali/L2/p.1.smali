.class public final synthetic LL2/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/a;


# instance fields
.field public final synthetic k:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:Ljava/util/Map;

.field public final synthetic o:I

.field public final synthetic p:LM2/f;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ILM2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/p;->k:Lcom/mindcloudgo/go/MainActivity;

    iput-object p2, p0, LL2/p;->l:Ljava/lang/String;

    iput-object p3, p0, LL2/p;->m:Ljava/lang/String;

    iput-object p4, p0, LL2/p;->n:Ljava/util/Map;

    iput p5, p0, LL2/p;->o:I

    iput-object p6, p0, LL2/p;->p:LM2/f;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    .line 1
    iget-object v0, p0, LL2/p;->m:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LL2/p;->n:Ljava/util/Map;

    .line 4
    .line 5
    iget v2, p0, LL2/p;->o:I

    .line 6
    .line 7
    iget-object v3, p0, LL2/p;->k:Lcom/mindcloudgo/go/MainActivity;

    .line 8
    .line 9
    iget-object v4, v3, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 10
    .line 11
    iget-object v5, v3, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 12
    .line 13
    if-nez v4, :cond_0

    .line 14
    .line 15
    new-instance v4, Lk/W0;

    .line 16
    .line 17
    const/4 v6, 0x3

    .line 18
    invoke-direct {v4, v3, v6}, Lk/W0;-><init>(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    iput-object v4, v3, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 22
    .line 23
    :cond_0
    const-wide/16 v6, 0x1388

    .line 24
    .line 25
    invoke-virtual {v4, v6, v7}, Lk/W0;->n(J)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    iget-object v6, p0, LL2/p;->p:LM2/f;

    .line 30
    .line 31
    if-eqz v3, :cond_a

    .line 32
    .line 33
    iget-object v3, v4, Lk/W0;->n:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v3, Landroid/net/Network;

    .line 36
    .line 37
    iget-object v4, p0, LL2/p;->l:Ljava/lang/String;

    .line 38
    .line 39
    const/4 v7, -0x1

    .line 40
    const/4 v8, 0x0

    .line 41
    const-string v9, "CellularSocketHelper"

    .line 42
    .line 43
    const/4 v10, 0x0

    .line 44
    if-nez v3, :cond_1

    .line 45
    .line 46
    const-string v0, "\u8702\u7a9d\u7f51\u7edc\u4e0d\u53ef\u7528\uff0c\u65e0\u6cd5\u4e0b\u8f7d: "

    .line 47
    .line 48
    invoke-virtual {v0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    new-instance v0, LL2/d;

    .line 56
    .line 57
    const-string v1, "\u8702\u7a9d\u7f51\u7edc\u4e0d\u53ef\u7528"

    .line 58
    .line 59
    invoke-direct {v0, v7, v10, v1, v8}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_7

    .line 63
    .line 64
    :cond_1
    :try_start_0
    new-instance v11, Ljava/net/URL;

    .line 65
    .line 66
    invoke-direct {v11, v4}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v11}, Landroid/net/Network;->openConnection(Ljava/net/URL;)Ljava/net/URLConnection;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    const-string v11, "null cannot be cast to non-null type java.net.HttpURLConnection"

    .line 74
    .line 75
    invoke-static {v3, v11}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    check-cast v3, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 79
    .line 80
    :try_start_1
    const-string v11, "GET"

    .line 81
    .line 82
    invoke-virtual {v3, v11}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, v2}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3, v2}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 89
    .line 90
    .line 91
    const/4 v2, 0x1

    .line 92
    invoke-virtual {v3, v2}, Ljava/net/URLConnection;->setDoInput(Z)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v11

    .line 107
    if-eqz v11, :cond_2

    .line 108
    .line 109
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v11

    .line 113
    check-cast v11, Ljava/util/Map$Entry;

    .line 114
    .line 115
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v12

    .line 119
    check-cast v12, Ljava/lang/String;

    .line 120
    .line 121
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    check-cast v11, Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v3, v12, v11}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :catchall_0
    move-exception v0

    .line 132
    move-object v10, v3

    .line 133
    goto/16 :goto_8

    .line 134
    .line 135
    :catch_0
    move-exception v0

    .line 136
    goto/16 :goto_6

    .line 137
    .line 138
    :cond_2
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    const/16 v11, 0xc8

    .line 143
    .line 144
    const/16 v12, 0x2000

    .line 145
    .line 146
    if-gt v11, v1, :cond_5

    .line 147
    .line 148
    const/16 v11, 0x12c

    .line 149
    .line 150
    if-ge v1, v11, :cond_5

    .line 151
    .line 152
    new-instance v11, Ljava/io/File;

    .line 153
    .line 154
    invoke-direct {v11, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v11}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 158
    .line 159
    .line 160
    move-result-object v13

    .line 161
    if-eqz v13, :cond_3

    .line 162
    .line 163
    invoke-virtual {v13}, Ljava/io/File;->exists()Z

    .line 164
    .line 165
    .line 166
    move-result v14

    .line 167
    if-nez v14, :cond_3

    .line 168
    .line 169
    invoke-virtual {v13}, Ljava/io/File;->mkdirs()Z

    .line 170
    .line 171
    .line 172
    :cond_3
    new-instance v13, Ljava/io/BufferedInputStream;

    .line 173
    .line 174
    invoke-virtual {v3}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 175
    .line 176
    .line 177
    move-result-object v14

    .line 178
    invoke-direct {v13, v14}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 179
    .line 180
    .line 181
    new-instance v14, Ljava/io/FileOutputStream;

    .line 182
    .line 183
    invoke-direct {v14, v11}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 184
    .line 185
    .line 186
    :try_start_2
    new-array v11, v12, [B

    .line 187
    .line 188
    :goto_1
    invoke-virtual {v13, v11}, Ljava/io/InputStream;->read([B)I

    .line 189
    .line 190
    .line 191
    move-result v12

    .line 192
    if-eq v12, v7, :cond_4

    .line 193
    .line 194
    invoke-virtual {v14, v11, v8, v12}, Ljava/io/FileOutputStream;->write([BII)V

    .line 195
    .line 196
    .line 197
    goto :goto_1

    .line 198
    :catchall_1
    move-exception v0

    .line 199
    goto :goto_3

    .line 200
    :cond_4
    invoke-virtual {v14}, Ljava/io/OutputStream;->flush()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 201
    .line 202
    .line 203
    :try_start_3
    invoke-virtual {v13}, Ljava/io/BufferedInputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 204
    .line 205
    .line 206
    :try_start_4
    invoke-virtual {v14}, Ljava/io/FileOutputStream;->close()V

    .line 207
    .line 208
    .line 209
    new-instance v11, Ljava/lang/StringBuilder;

    .line 210
    .line 211
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 212
    .line 213
    .line 214
    const-string v12, "\u8702\u7a9d\u4e0b\u8f7d\u5b8c\u6210: "

    .line 215
    .line 216
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string v12, " -> "

    .line 223
    .line 224
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 235
    .line 236
    .line 237
    new-instance v0, LL2/d;

    .line 238
    .line 239
    invoke-direct {v0, v1, v10, v10, v2}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 240
    .line 241
    .line 242
    :goto_2
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 243
    .line 244
    .line 245
    goto/16 :goto_7

    .line 246
    .line 247
    :catchall_2
    move-exception v0

    .line 248
    goto :goto_4

    .line 249
    :goto_3
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 250
    :catchall_3
    move-exception v1

    .line 251
    :try_start_6
    invoke-static {v13, v0}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 252
    .line 253
    .line 254
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 255
    :goto_4
    :try_start_7
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 256
    :catchall_4
    move-exception v1

    .line 257
    :try_start_8
    invoke-static {v14, v0}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 258
    .line 259
    .line 260
    throw v1

    .line 261
    :cond_5
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    if-eqz v0, :cond_6

    .line 266
    .line 267
    sget-object v2, LT3/a;->a:Ljava/nio/charset/Charset;

    .line 268
    .line 269
    new-instance v11, Ljava/io/InputStreamReader;

    .line 270
    .line 271
    invoke-direct {v11, v0, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 272
    .line 273
    .line 274
    new-instance v0, Ljava/io/BufferedReader;

    .line 275
    .line 276
    invoke-direct {v0, v11, v12}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 277
    .line 278
    .line 279
    :try_start_9
    invoke-static {v0}, La/a;->W(Ljava/io/BufferedReader;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 283
    :try_start_a
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 284
    .line 285
    .line 286
    goto :goto_5

    .line 287
    :catchall_5
    move-exception v1

    .line 288
    :try_start_b
    throw v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 289
    :catchall_6
    move-exception v2

    .line 290
    :try_start_c
    invoke-static {v0, v1}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 291
    .line 292
    .line 293
    throw v2

    .line 294
    :cond_6
    move-object v2, v10

    .line 295
    :goto_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 296
    .line 297
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 298
    .line 299
    .line 300
    const-string v11, "\u8702\u7a9d\u4e0b\u8f7d\u5931\u8d25: "

    .line 301
    .line 302
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    const-string v11, ", code="

    .line 309
    .line 310
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-static {v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 321
    .line 322
    .line 323
    new-instance v0, LL2/d;

    .line 324
    .line 325
    if-nez v2, :cond_7

    .line 326
    .line 327
    new-instance v2, Ljava/lang/StringBuilder;

    .line 328
    .line 329
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 330
    .line 331
    .line 332
    const-string v11, "HTTP "

    .line 333
    .line 334
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    :cond_7
    invoke-direct {v0, v1, v10, v2, v8}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 345
    .line 346
    .line 347
    goto :goto_2

    .line 348
    :catchall_7
    move-exception v0

    .line 349
    goto :goto_8

    .line 350
    :catch_1
    move-exception v0

    .line 351
    move-object v3, v10

    .line 352
    :goto_6
    :try_start_d
    new-instance v1, Ljava/lang/StringBuilder;

    .line 353
    .line 354
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 355
    .line 356
    .line 357
    const-string v2, "\u8702\u7a9d\u4e0b\u8f7d\u5f02\u5e38: "

    .line 358
    .line 359
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    invoke-static {v9, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 370
    .line 371
    .line 372
    new-instance v1, LL2/d;

    .line 373
    .line 374
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-direct {v1, v7, v10, v0, v8}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 379
    .line 380
    .line 381
    if-eqz v3, :cond_8

    .line 382
    .line 383
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 384
    .line 385
    .line 386
    :cond_8
    move-object v0, v1

    .line 387
    :goto_7
    new-instance v1, LL2/M;

    .line 388
    .line 389
    const/4 v2, 0x1

    .line 390
    invoke-direct {v1, v6, v0, v2}, LL2/M;-><init>(LM2/f;LL2/d;I)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v5, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 394
    .line 395
    .line 396
    goto :goto_9

    .line 397
    :goto_8
    if-eqz v10, :cond_9

    .line 398
    .line 399
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 400
    .line 401
    .line 402
    :cond_9
    throw v0

    .line 403
    :cond_a
    new-instance v0, LL2/K;

    .line 404
    .line 405
    const/4 v1, 0x3

    .line 406
    invoke-direct {v0, v6, v1}, LL2/K;-><init>(LM2/f;I)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v5, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 410
    .line 411
    .line 412
    :goto_9
    sget-object v0, Lw3/h;->a:Lw3/h;

    .line 413
    .line 414
    return-object v0
.end method
