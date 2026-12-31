.class public final synthetic LL2/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/a;


# instance fields
.field public final synthetic k:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Ljava/util/Map;

.field public final synthetic n:I

.field public final synthetic o:Z

.field public final synthetic p:LM2/f;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;Ljava/lang/String;Ljava/util/Map;IZLM2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/q;->k:Lcom/mindcloudgo/go/MainActivity;

    iput-object p2, p0, LL2/q;->l:Ljava/lang/String;

    iput-object p3, p0, LL2/q;->m:Ljava/util/Map;

    iput p4, p0, LL2/q;->n:I

    iput-boolean p5, p0, LL2/q;->o:Z

    iput-object p6, p0, LL2/q;->p:LM2/f;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, LL2/q;->l:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, v1, LL2/q;->m:Ljava/util/Map;

    .line 6
    .line 7
    iget v3, v1, LL2/q;->n:I

    .line 8
    .line 9
    iget-boolean v4, v1, LL2/q;->o:Z

    .line 10
    .line 11
    iget-object v5, v1, LL2/q;->k:Lcom/mindcloudgo/go/MainActivity;

    .line 12
    .line 13
    iget-object v6, v5, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 14
    .line 15
    iget-object v7, v5, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 16
    .line 17
    if-nez v6, :cond_0

    .line 18
    .line 19
    new-instance v6, Lk/W0;

    .line 20
    .line 21
    const/4 v8, 0x3

    .line 22
    invoke-direct {v6, v5, v8}, Lk/W0;-><init>(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    iput-object v6, v5, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 26
    .line 27
    :cond_0
    const-wide/16 v8, 0x1388

    .line 28
    .line 29
    invoke-virtual {v6, v8, v9}, Lk/W0;->n(J)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    iget-object v8, v1, LL2/q;->p:LM2/f;

    .line 34
    .line 35
    if-eqz v5, :cond_8

    .line 36
    .line 37
    iget-object v5, v6, Lk/W0;->n:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v5, Landroid/net/Network;

    .line 40
    .line 41
    const/4 v6, -0x1

    .line 42
    const-string v9, "CellularSocketHelper"

    .line 43
    .line 44
    const/4 v10, 0x0

    .line 45
    const/4 v11, 0x0

    .line 46
    if-nez v5, :cond_1

    .line 47
    .line 48
    const-string v0, "\u8702\u7a9d\u7f51\u7edc\u4e0d\u53ef\u7528\uff0c\u65e0\u6cd5\u53d1\u9001 HTTP \u8bf7\u6c42"

    .line 49
    .line 50
    invoke-static {v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    new-instance v0, LL2/d;

    .line 54
    .line 55
    const-string v2, "\u8702\u7a9d\u7f51\u7edc\u4e0d\u53ef\u7528"

    .line 56
    .line 57
    invoke-direct {v0, v6, v11, v2, v10}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_4

    .line 61
    .line 62
    :cond_1
    :try_start_0
    new-instance v12, Ljava/net/URL;

    .line 63
    .line 64
    invoke-direct {v12, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v5, v12}, Landroid/net/Network;->openConnection(Ljava/net/URL;)Ljava/net/URLConnection;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    const-string v12, "null cannot be cast to non-null type java.net.HttpURLConnection"

    .line 72
    .line 73
    invoke-static {v5, v12}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    check-cast v5, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 77
    .line 78
    :try_start_1
    const-string v12, "GET"

    .line 79
    .line 80
    invoke-virtual {v5, v12}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v5, v4}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v5, v3}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v5, v3}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 90
    .line 91
    .line 92
    const/4 v3, 0x1

    .line 93
    invoke-virtual {v5, v3}, Ljava/net/URLConnection;->setDoInput(Z)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-eqz v4, :cond_2

    .line 109
    .line 110
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    check-cast v4, Ljava/util/Map$Entry;

    .line 115
    .line 116
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v12

    .line 120
    check-cast v12, Ljava/lang/String;

    .line 121
    .line 122
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    check-cast v4, Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v5, v12, v4}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :catchall_0
    move-exception v0

    .line 133
    move-object v11, v5

    .line 134
    goto/16 :goto_5

    .line 135
    .line 136
    :catch_0
    move-exception v0

    .line 137
    goto/16 :goto_3

    .line 138
    .line 139
    :cond_2
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    const/16 v4, 0x2000

    .line 144
    .line 145
    const/16 v12, 0x12c

    .line 146
    .line 147
    const/16 v13, 0xc8

    .line 148
    .line 149
    if-gt v13, v0, :cond_3

    .line 150
    .line 151
    if-ge v0, v12, :cond_3

    .line 152
    .line 153
    invoke-virtual {v5}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 154
    .line 155
    .line 156
    move-result-object v14

    .line 157
    const-string v15, "getInputStream(...)"

    .line 158
    .line 159
    invoke-static {v14, v15}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    sget-object v15, LT3/a;->a:Ljava/nio/charset/Charset;

    .line 163
    .line 164
    new-instance v3, Ljava/io/InputStreamReader;

    .line 165
    .line 166
    invoke-direct {v3, v14, v15}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 167
    .line 168
    .line 169
    new-instance v14, Ljava/io/BufferedReader;

    .line 170
    .line 171
    invoke-direct {v14, v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 172
    .line 173
    .line 174
    :try_start_2
    invoke-static {v14}, La/a;->W(Ljava/io/BufferedReader;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 178
    :try_start_3
    invoke-interface {v14}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :catchall_1
    move-exception v0

    .line 183
    move-object v3, v0

    .line 184
    :try_start_4
    throw v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 185
    :catchall_2
    move-exception v0

    .line 186
    :try_start_5
    invoke-static {v14, v3}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    throw v0

    .line 190
    :cond_3
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    if-eqz v3, :cond_4

    .line 195
    .line 196
    sget-object v14, LT3/a;->a:Ljava/nio/charset/Charset;

    .line 197
    .line 198
    new-instance v15, Ljava/io/InputStreamReader;

    .line 199
    .line 200
    invoke-direct {v15, v3, v14}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 201
    .line 202
    .line 203
    new-instance v3, Ljava/io/BufferedReader;

    .line 204
    .line 205
    invoke-direct {v3, v15, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 206
    .line 207
    .line 208
    :try_start_6
    invoke-static {v3}, La/a;->W(Ljava/io/BufferedReader;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 212
    :try_start_7
    invoke-interface {v3}, Ljava/io/Closeable;->close()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 213
    .line 214
    .line 215
    move-object v3, v4

    .line 216
    goto :goto_1

    .line 217
    :catchall_3
    move-exception v0

    .line 218
    move-object v4, v0

    .line 219
    :try_start_8
    throw v4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 220
    :catchall_4
    move-exception v0

    .line 221
    :try_start_9
    invoke-static {v3, v4}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 222
    .line 223
    .line 224
    throw v0

    .line 225
    :cond_4
    move-object v3, v11

    .line 226
    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 227
    .line 228
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 229
    .line 230
    .line 231
    const-string v14, "\u8702\u7a9d HTTP GET \u5b8c\u6210: "

    .line 232
    .line 233
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    const-string v14, ", code="

    .line 240
    .line 241
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    invoke-static {v9, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 252
    .line 253
    .line 254
    new-instance v4, LL2/d;

    .line 255
    .line 256
    if-gt v13, v0, :cond_5

    .line 257
    .line 258
    if-ge v0, v12, :cond_5

    .line 259
    .line 260
    const/4 v12, 0x1

    .line 261
    goto :goto_2

    .line 262
    :cond_5
    move v12, v10

    .line 263
    :goto_2
    invoke-direct {v4, v0, v3, v11, v12}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 264
    .line 265
    .line 266
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 267
    .line 268
    .line 269
    move-object v0, v4

    .line 270
    goto :goto_4

    .line 271
    :catchall_5
    move-exception v0

    .line 272
    goto :goto_5

    .line 273
    :catch_1
    move-exception v0

    .line 274
    move-object v5, v11

    .line 275
    :goto_3
    :try_start_a
    new-instance v3, Ljava/lang/StringBuilder;

    .line 276
    .line 277
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 278
    .line 279
    .line 280
    const-string v4, "\u8702\u7a9d HTTP GET \u5931\u8d25: "

    .line 281
    .line 282
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    invoke-static {v9, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 293
    .line 294
    .line 295
    new-instance v2, LL2/d;

    .line 296
    .line 297
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-direct {v2, v6, v11, v0, v10}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 302
    .line 303
    .line 304
    if-eqz v5, :cond_6

    .line 305
    .line 306
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 307
    .line 308
    .line 309
    :cond_6
    move-object v0, v2

    .line 310
    :goto_4
    new-instance v2, LL2/M;

    .line 311
    .line 312
    const/4 v3, 0x3

    .line 313
    invoke-direct {v2, v8, v0, v3}, LL2/M;-><init>(LM2/f;LL2/d;I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v7, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 317
    .line 318
    .line 319
    goto :goto_6

    .line 320
    :goto_5
    if-eqz v11, :cond_7

    .line 321
    .line 322
    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 323
    .line 324
    .line 325
    :cond_7
    throw v0

    .line 326
    :cond_8
    new-instance v0, LL2/K;

    .line 327
    .line 328
    const/4 v2, 0x5

    .line 329
    invoke-direct {v0, v8, v2}, LL2/K;-><init>(LM2/f;I)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v7, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 333
    .line 334
    .line 335
    :goto_6
    sget-object v0, Lw3/h;->a:Lw3/h;

    .line 336
    .line 337
    return-object v0
.end method
