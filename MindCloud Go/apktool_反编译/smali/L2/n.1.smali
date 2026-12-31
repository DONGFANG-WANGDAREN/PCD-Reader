.class public final synthetic LL2/n;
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

.field public final synthetic p:Z

.field public final synthetic q:LM2/f;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;IZLM2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/n;->k:Lcom/mindcloudgo/go/MainActivity;

    iput-object p2, p0, LL2/n;->l:Ljava/lang/String;

    iput-object p3, p0, LL2/n;->m:Ljava/lang/String;

    iput-object p4, p0, LL2/n;->n:Ljava/util/Map;

    iput p5, p0, LL2/n;->o:I

    iput-boolean p6, p0, LL2/n;->p:Z

    iput-object p7, p0, LL2/n;->q:LM2/f;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, LL2/n;->l:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, v1, LL2/n;->m:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, v1, LL2/n;->n:Ljava/util/Map;

    .line 8
    .line 9
    iget v4, v1, LL2/n;->o:I

    .line 10
    .line 11
    iget-boolean v5, v1, LL2/n;->p:Z

    .line 12
    .line 13
    iget-object v6, v1, LL2/n;->k:Lcom/mindcloudgo/go/MainActivity;

    .line 14
    .line 15
    iget-object v7, v6, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 16
    .line 17
    iget-object v8, v6, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 18
    .line 19
    if-nez v7, :cond_0

    .line 20
    .line 21
    new-instance v7, Lk/W0;

    .line 22
    .line 23
    const/4 v9, 0x3

    .line 24
    invoke-direct {v7, v6, v9}, Lk/W0;-><init>(Landroid/content/Context;I)V

    .line 25
    .line 26
    .line 27
    iput-object v7, v6, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 28
    .line 29
    :cond_0
    const-wide/16 v9, 0x1388

    .line 30
    .line 31
    invoke-virtual {v7, v9, v10}, Lk/W0;->n(J)Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    iget-object v9, v1, LL2/n;->q:LM2/f;

    .line 36
    .line 37
    if-eqz v6, :cond_8

    .line 38
    .line 39
    iget-object v6, v7, Lk/W0;->n:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v6, Landroid/net/Network;

    .line 42
    .line 43
    const/4 v7, -0x1

    .line 44
    const-string v10, "CellularSocketHelper"

    .line 45
    .line 46
    const/4 v11, 0x0

    .line 47
    const/4 v12, 0x0

    .line 48
    if-nez v6, :cond_1

    .line 49
    .line 50
    const-string v0, "\u8702\u7a9d\u7f51\u7edc\u4e0d\u53ef\u7528\uff0c\u65e0\u6cd5\u53d1\u9001 HTTP \u8bf7\u6c42"

    .line 51
    .line 52
    invoke-static {v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    new-instance v0, LL2/d;

    .line 56
    .line 57
    const-string v2, "\u8702\u7a9d\u7f51\u7edc\u4e0d\u53ef\u7528"

    .line 58
    .line 59
    invoke-direct {v0, v7, v12, v2, v11}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_4

    .line 63
    .line 64
    :cond_1
    :try_start_0
    new-instance v13, Ljava/net/URL;

    .line 65
    .line 66
    invoke-direct {v13, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v6, v13}, Landroid/net/Network;->openConnection(Ljava/net/URL;)Ljava/net/URLConnection;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    const-string v13, "null cannot be cast to non-null type java.net.HttpURLConnection"

    .line 74
    .line 75
    invoke-static {v6, v13}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    check-cast v6, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 79
    .line 80
    :try_start_1
    const-string v13, "POST"

    .line 81
    .line 82
    invoke-virtual {v6, v13}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v6, v5}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v6, v4}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v6, v4}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 92
    .line 93
    .line 94
    const/4 v4, 0x1

    .line 95
    invoke-virtual {v6, v4}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v6, v4}, Ljava/net/URLConnection;->setDoInput(Z)V

    .line 99
    .line 100
    .line 101
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-eqz v5, :cond_2

    .line 114
    .line 115
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    check-cast v5, Ljava/util/Map$Entry;

    .line 120
    .line 121
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v13

    .line 125
    check-cast v13, Ljava/lang/String;

    .line 126
    .line 127
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    check-cast v5, Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {v6, v13, v5}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :catchall_0
    move-exception v0

    .line 138
    move-object v12, v6

    .line 139
    goto/16 :goto_5

    .line 140
    .line 141
    :catch_0
    move-exception v0

    .line 142
    goto/16 :goto_3

    .line 143
    .line 144
    :cond_2
    invoke-virtual {v6}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 145
    .line 146
    .line 147
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 148
    :try_start_2
    sget-object v5, LT3/a;->a:Ljava/nio/charset/Charset;

    .line 149
    .line 150
    invoke-virtual {v0, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    const-string v13, "getBytes(...)"

    .line 155
    .line 156
    invoke-static {v0, v13}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3, v0}, Ljava/io/OutputStream;->write([B)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v3}, Ljava/io/OutputStream;->flush()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 163
    .line 164
    .line 165
    :try_start_3
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v6}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    const/16 v3, 0x2000

    .line 173
    .line 174
    const/16 v13, 0x12c

    .line 175
    .line 176
    const/16 v14, 0xc8

    .line 177
    .line 178
    if-gt v14, v0, :cond_3

    .line 179
    .line 180
    if-ge v0, v13, :cond_3

    .line 181
    .line 182
    invoke-virtual {v6}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 183
    .line 184
    .line 185
    move-result-object v15

    .line 186
    const-string v4, "getInputStream(...)"

    .line 187
    .line 188
    invoke-static {v15, v4}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    new-instance v4, Ljava/io/InputStreamReader;

    .line 192
    .line 193
    invoke-direct {v4, v15, v5}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 194
    .line 195
    .line 196
    new-instance v5, Ljava/io/BufferedReader;

    .line 197
    .line 198
    invoke-direct {v5, v4, v3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 199
    .line 200
    .line 201
    :try_start_4
    invoke-static {v5}, La/a;->W(Ljava/io/BufferedReader;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 205
    :try_start_5
    invoke-interface {v5}, Ljava/io/Closeable;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 206
    .line 207
    .line 208
    goto :goto_1

    .line 209
    :catchall_1
    move-exception v0

    .line 210
    move-object v3, v0

    .line 211
    :try_start_6
    throw v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 212
    :catchall_2
    move-exception v0

    .line 213
    :try_start_7
    invoke-static {v5, v3}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 214
    .line 215
    .line 216
    throw v0

    .line 217
    :cond_3
    invoke-virtual {v6}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    if-eqz v4, :cond_4

    .line 222
    .line 223
    new-instance v15, Ljava/io/InputStreamReader;

    .line 224
    .line 225
    invoke-direct {v15, v4, v5}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 226
    .line 227
    .line 228
    new-instance v4, Ljava/io/BufferedReader;

    .line 229
    .line 230
    invoke-direct {v4, v15, v3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 231
    .line 232
    .line 233
    :try_start_8
    invoke-static {v4}, La/a;->W(Ljava/io/BufferedReader;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 237
    :try_start_9
    invoke-interface {v4}, Ljava/io/Closeable;->close()V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 238
    .line 239
    .line 240
    goto :goto_1

    .line 241
    :catchall_3
    move-exception v0

    .line 242
    move-object v3, v0

    .line 243
    :try_start_a
    throw v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 244
    :catchall_4
    move-exception v0

    .line 245
    :try_start_b
    invoke-static {v4, v3}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 246
    .line 247
    .line 248
    throw v0

    .line 249
    :cond_4
    move-object v3, v12

    .line 250
    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 251
    .line 252
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 253
    .line 254
    .line 255
    const-string v5, "\u8702\u7a9d HTTP POST \u5b8c\u6210: "

    .line 256
    .line 257
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    const-string v5, ", code="

    .line 264
    .line 265
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    invoke-static {v10, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 276
    .line 277
    .line 278
    new-instance v4, LL2/d;

    .line 279
    .line 280
    if-gt v14, v0, :cond_5

    .line 281
    .line 282
    if-ge v0, v13, :cond_5

    .line 283
    .line 284
    const/4 v5, 0x1

    .line 285
    goto :goto_2

    .line 286
    :cond_5
    move v5, v11

    .line 287
    :goto_2
    invoke-direct {v4, v0, v3, v12, v5}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_0
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 288
    .line 289
    .line 290
    invoke-virtual {v6}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 291
    .line 292
    .line 293
    move-object v0, v4

    .line 294
    goto :goto_4

    .line 295
    :catchall_5
    move-exception v0

    .line 296
    move-object v4, v0

    .line 297
    :try_start_c
    throw v4
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 298
    :catchall_6
    move-exception v0

    .line 299
    :try_start_d
    invoke-static {v3, v4}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 300
    .line 301
    .line 302
    throw v0
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_0
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 303
    :catchall_7
    move-exception v0

    .line 304
    goto :goto_5

    .line 305
    :catch_1
    move-exception v0

    .line 306
    move-object v6, v12

    .line 307
    :goto_3
    :try_start_e
    new-instance v3, Ljava/lang/StringBuilder;

    .line 308
    .line 309
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 310
    .line 311
    .line 312
    const-string v4, "\u8702\u7a9d HTTP POST \u5931\u8d25: "

    .line 313
    .line 314
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    invoke-static {v10, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 325
    .line 326
    .line 327
    new-instance v2, LL2/d;

    .line 328
    .line 329
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    invoke-direct {v2, v7, v12, v0, v11}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 334
    .line 335
    .line 336
    if-eqz v6, :cond_6

    .line 337
    .line 338
    invoke-virtual {v6}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 339
    .line 340
    .line 341
    :cond_6
    move-object v0, v2

    .line 342
    :goto_4
    new-instance v2, LL2/M;

    .line 343
    .line 344
    const/4 v3, 0x2

    .line 345
    invoke-direct {v2, v9, v0, v3}, LL2/M;-><init>(LM2/f;LL2/d;I)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v8, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 349
    .line 350
    .line 351
    goto :goto_6

    .line 352
    :goto_5
    if-eqz v12, :cond_7

    .line 353
    .line 354
    invoke-virtual {v12}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 355
    .line 356
    .line 357
    :cond_7
    throw v0

    .line 358
    :cond_8
    new-instance v0, LL2/K;

    .line 359
    .line 360
    const/4 v2, 0x4

    .line 361
    invoke-direct {v0, v9, v2}, LL2/K;-><init>(LM2/f;I)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v8, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 365
    .line 366
    .line 367
    :goto_6
    sget-object v0, Lw3/h;->a:Lw3/h;

    .line 368
    .line 369
    return-object v0
.end method
