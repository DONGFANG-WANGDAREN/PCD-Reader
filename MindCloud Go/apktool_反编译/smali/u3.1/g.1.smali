.class public final Lu3/g;
.super Lf;
.source "SourceFile"


# instance fields
.field public final e:LQ2/b;


# direct methods
.method public constructor <init>(LQ2/b;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lf;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lu3/g;->e:LQ2/b;

    .line 6
    .line 7
    return-void
.end method

.method public static final l(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Failed to create new Dart proxy instance of "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p0, ": "

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p0, ". "

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string p1, "PigeonProxyApiBaseCodec"

    .line 32
    .line 33
    invoke-static {p1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;
    .locals 3

    .line 1
    const-string v0, "buffer"

    .line 2
    .line 3
    invoke-static {p2, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, -0x80

    .line 7
    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lh3/u;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string p2, "null cannot be cast to non-null type kotlin.Long"

    .line 15
    .line 16
    invoke-static {p1, p2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast p1, Ljava/lang/Long;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    iget-object v0, p0, Lu3/g;->e:LQ2/b;

    .line 26
    .line 27
    iget-object v0, v0, LQ2/b;->m:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lu3/c;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2}, Lu3/c;->e(J)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v2, "Failed to find instance with identifier: "

    .line 40
    .line 41
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const-string p2, "PigeonProxyApiBaseCodec"

    .line 52
    .line 53
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    :cond_0
    return-object v0

    .line 57
    :cond_1
    invoke-super {p0, p1, p2}, Lf;->f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    return-object p1
.end method

.method public final k(Lh3/t;Ljava/lang/Object;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lu3/g;->e:LQ2/b;

    .line 8
    .line 9
    iget-object v4, v3, LQ2/b;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v4, Lh3/f;

    .line 12
    .line 13
    iget-object v5, v3, LQ2/b;->m:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v5, Lu3/c;

    .line 16
    .line 17
    instance-of v6, v2, Ljava/lang/Boolean;

    .line 18
    .line 19
    if-nez v6, :cond_46

    .line 20
    .line 21
    instance-of v6, v2, [B

    .line 22
    .line 23
    if-nez v6, :cond_46

    .line 24
    .line 25
    instance-of v6, v2, Ljava/lang/Double;

    .line 26
    .line 27
    if-nez v6, :cond_46

    .line 28
    .line 29
    instance-of v6, v2, [D

    .line 30
    .line 31
    if-nez v6, :cond_46

    .line 32
    .line 33
    instance-of v6, v2, [F

    .line 34
    .line 35
    if-nez v6, :cond_46

    .line 36
    .line 37
    instance-of v6, v2, Ljava/lang/Integer;

    .line 38
    .line 39
    if-nez v6, :cond_46

    .line 40
    .line 41
    instance-of v6, v2, [I

    .line 42
    .line 43
    if-nez v6, :cond_46

    .line 44
    .line 45
    instance-of v6, v2, Ljava/util/List;

    .line 46
    .line 47
    if-nez v6, :cond_46

    .line 48
    .line 49
    instance-of v6, v2, Ljava/lang/Long;

    .line 50
    .line 51
    if-nez v6, :cond_46

    .line 52
    .line 53
    instance-of v6, v2, [J

    .line 54
    .line 55
    if-nez v6, :cond_46

    .line 56
    .line 57
    instance-of v6, v2, Ljava/util/Map;

    .line 58
    .line 59
    if-nez v6, :cond_46

    .line 60
    .line 61
    instance-of v6, v2, Ljava/lang/String;

    .line 62
    .line 63
    if-nez v6, :cond_46

    .line 64
    .line 65
    instance-of v6, v2, Lu3/n;

    .line 66
    .line 67
    if-nez v6, :cond_46

    .line 68
    .line 69
    instance-of v6, v2, Lu3/j;

    .line 70
    .line 71
    if-nez v6, :cond_46

    .line 72
    .line 73
    instance-of v6, v2, Lu3/r;

    .line 74
    .line 75
    if-nez v6, :cond_46

    .line 76
    .line 77
    instance-of v6, v2, Lu3/G;

    .line 78
    .line 79
    if-nez v6, :cond_46

    .line 80
    .line 81
    instance-of v6, v2, Lu3/q;

    .line 82
    .line 83
    if-nez v6, :cond_46

    .line 84
    .line 85
    instance-of v6, v2, Lu3/T;

    .line 86
    .line 87
    if-nez v6, :cond_46

    .line 88
    .line 89
    if-nez v2, :cond_0

    .line 90
    .line 91
    goto/16 :goto_5

    .line 92
    .line 93
    :cond_0
    instance-of v6, v2, Landroid/webkit/WebResourceRequest;

    .line 94
    .line 95
    const/4 v7, 0x0

    .line 96
    if-eqz v6, :cond_3

    .line 97
    .line 98
    move-object v6, v2

    .line 99
    check-cast v6, Landroid/webkit/WebResourceRequest;

    .line 100
    .line 101
    new-instance v8, Lu3/f;

    .line 102
    .line 103
    const/4 v9, 0x0

    .line 104
    invoke-direct {v8, v9, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v9

    .line 111
    if-eqz v9, :cond_1

    .line 112
    .line 113
    goto/16 :goto_4

    .line 114
    .line 115
    :cond_1
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 116
    .line 117
    .line 118
    move-result-wide v9

    .line 119
    invoke-interface {v6}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 120
    .line 121
    .line 122
    move-result-object v11

    .line 123
    invoke-virtual {v11}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v13

    .line 127
    invoke-interface {v6}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    .line 128
    .line 129
    .line 130
    move-result v11

    .line 131
    invoke-interface {v6}, Landroid/webkit/WebResourceRequest;->isRedirect()Z

    .line 132
    .line 133
    .line 134
    move-result v12

    .line 135
    invoke-interface {v6}, Landroid/webkit/WebResourceRequest;->hasGesture()Z

    .line 136
    .line 137
    .line 138
    move-result v14

    .line 139
    invoke-interface {v6}, Landroid/webkit/WebResourceRequest;->getMethod()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v17

    .line 143
    invoke-interface {v6}, Landroid/webkit/WebResourceRequest;->getRequestHeaders()Ljava/util/Map;

    .line 144
    .line 145
    .line 146
    move-result-object v15

    .line 147
    if-nez v15, :cond_2

    .line 148
    .line 149
    sget-object v6, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 150
    .line 151
    :goto_0
    move-object/from16 v18, v6

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_2
    invoke-interface {v6}, Landroid/webkit/WebResourceRequest;->getRequestHeaders()Ljava/util/Map;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    goto :goto_0

    .line 159
    :goto_1
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    new-instance v6, LB2/b;

    .line 164
    .line 165
    const-string v15, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance"

    .line 166
    .line 167
    invoke-direct {v6, v4, v15, v3, v7}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 168
    .line 169
    .line 170
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 179
    .line 180
    .line 181
    move-result-object v15

    .line 182
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 183
    .line 184
    .line 185
    move-result-object v16

    .line 186
    move-object v12, v3

    .line 187
    move-object v14, v4

    .line 188
    filled-new-array/range {v12 .. v18}, [Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    invoke-static {v3}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    new-instance v4, Lio/sentry/util/b;

    .line 197
    .line 198
    const/16 v7, 0x1d

    .line 199
    .line 200
    invoke-direct {v4, v7, v8}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 204
    .line 205
    .line 206
    goto/16 :goto_4

    .line 207
    .line 208
    :cond_3
    instance-of v6, v2, Landroid/webkit/WebResourceResponse;

    .line 209
    .line 210
    if-eqz v6, :cond_5

    .line 211
    .line 212
    move-object v6, v2

    .line 213
    check-cast v6, Landroid/webkit/WebResourceResponse;

    .line 214
    .line 215
    new-instance v8, Lu3/f;

    .line 216
    .line 217
    const/16 v9, 0x19

    .line 218
    .line 219
    invoke-direct {v8, v9, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v9

    .line 226
    if-eqz v9, :cond_4

    .line 227
    .line 228
    goto/16 :goto_4

    .line 229
    .line 230
    :cond_4
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 231
    .line 232
    .line 233
    move-result-wide v9

    .line 234
    invoke-virtual {v6}, Landroid/webkit/WebResourceResponse;->getStatusCode()I

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    int-to-long v11, v6

    .line 239
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    new-instance v6, LB2/b;

    .line 244
    .line 245
    const-string v13, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance"

    .line 246
    .line 247
    invoke-direct {v6, v4, v13, v3, v7}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 248
    .line 249
    .line 250
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    filled-new-array {v3, v4}, [Ljava/lang/Long;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    invoke-static {v3}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    new-instance v4, Lu3/B;

    .line 267
    .line 268
    const/4 v7, 0x0

    .line 269
    invoke-direct {v4, v7, v8}, Lu3/B;-><init>(ILjava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 273
    .line 274
    .line 275
    goto/16 :goto_4

    .line 276
    .line 277
    :cond_5
    instance-of v6, v2, Landroid/webkit/WebResourceError;

    .line 278
    .line 279
    if-eqz v6, :cond_7

    .line 280
    .line 281
    move-object v6, v2

    .line 282
    check-cast v6, Landroid/webkit/WebResourceError;

    .line 283
    .line 284
    new-instance v8, Lu3/f;

    .line 285
    .line 286
    const/16 v9, 0xc

    .line 287
    .line 288
    invoke-direct {v8, v9, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v9

    .line 295
    if-eqz v9, :cond_6

    .line 296
    .line 297
    goto/16 :goto_4

    .line 298
    .line 299
    :cond_6
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 300
    .line 301
    .line 302
    move-result-wide v9

    .line 303
    invoke-virtual {v6}, Landroid/webkit/WebResourceError;->getErrorCode()I

    .line 304
    .line 305
    .line 306
    move-result v11

    .line 307
    int-to-long v11, v11

    .line 308
    invoke-virtual {v6}, Landroid/webkit/WebResourceError;->getDescription()Ljava/lang/CharSequence;

    .line 309
    .line 310
    .line 311
    move-result-object v6

    .line 312
    invoke-interface {v6}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v6

    .line 316
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    new-instance v13, LB2/b;

    .line 321
    .line 322
    const-string v14, "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance"

    .line 323
    .line 324
    invoke-direct {v13, v4, v14, v3, v7}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 325
    .line 326
    .line 327
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    filled-new-array {v3, v4, v6}, [Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    invoke-static {v3}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    new-instance v4, Lio/sentry/util/b;

    .line 344
    .line 345
    const/16 v6, 0x1c

    .line 346
    .line 347
    invoke-direct {v4, v6, v8}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v13, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 351
    .line 352
    .line 353
    goto/16 :goto_4

    .line 354
    .line 355
    :cond_7
    instance-of v6, v2, Lu3/P;

    .line 356
    .line 357
    if-eqz v6, :cond_9

    .line 358
    .line 359
    move-object v6, v2

    .line 360
    check-cast v6, Lu3/P;

    .line 361
    .line 362
    new-instance v8, Lu3/f;

    .line 363
    .line 364
    const/16 v9, 0xd

    .line 365
    .line 366
    invoke-direct {v8, v9, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v9

    .line 373
    if-eqz v9, :cond_8

    .line 374
    .line 375
    goto/16 :goto_4

    .line 376
    .line 377
    :cond_8
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 378
    .line 379
    .line 380
    move-result-wide v9

    .line 381
    iget-wide v11, v6, Lu3/P;->a:J

    .line 382
    .line 383
    iget-wide v13, v6, Lu3/P;->b:J

    .line 384
    .line 385
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    new-instance v6, LB2/b;

    .line 390
    .line 391
    const-string v15, "dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance"

    .line 392
    .line 393
    invoke-direct {v6, v4, v15, v3, v7}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 394
    .line 395
    .line 396
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 401
    .line 402
    .line 403
    move-result-object v4

    .line 404
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 405
    .line 406
    .line 407
    move-result-object v7

    .line 408
    filled-new-array {v3, v4, v7}, [Ljava/lang/Long;

    .line 409
    .line 410
    .line 411
    move-result-object v3

    .line 412
    invoke-static {v3}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 413
    .line 414
    .line 415
    move-result-object v3

    .line 416
    new-instance v4, Lu3/B;

    .line 417
    .line 418
    const/4 v7, 0x7

    .line 419
    invoke-direct {v4, v7, v8}, Lu3/B;-><init>(ILjava/lang/Object;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 423
    .line 424
    .line 425
    goto/16 :goto_4

    .line 426
    .line 427
    :cond_9
    instance-of v6, v2, Landroid/webkit/ConsoleMessage;

    .line 428
    .line 429
    const/4 v8, 0x3

    .line 430
    const/4 v9, 0x1

    .line 431
    if-eqz v6, :cond_10

    .line 432
    .line 433
    move-object v6, v2

    .line 434
    check-cast v6, Landroid/webkit/ConsoleMessage;

    .line 435
    .line 436
    new-instance v10, Lu3/f;

    .line 437
    .line 438
    const/16 v11, 0xe

    .line 439
    .line 440
    invoke-direct {v10, v11, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v11

    .line 447
    if-eqz v11, :cond_a

    .line 448
    .line 449
    goto/16 :goto_4

    .line 450
    .line 451
    :cond_a
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 452
    .line 453
    .line 454
    move-result-wide v11

    .line 455
    invoke-virtual {v6}, Landroid/webkit/ConsoleMessage;->lineNumber()I

    .line 456
    .line 457
    .line 458
    move-result v13

    .line 459
    int-to-long v13, v13

    .line 460
    invoke-virtual {v6}, Landroid/webkit/ConsoleMessage;->message()Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v15

    .line 464
    sget-object v16, Lu3/k;->a:[I

    .line 465
    .line 466
    invoke-virtual {v6}, Landroid/webkit/ConsoleMessage;->messageLevel()Landroid/webkit/ConsoleMessage$MessageLevel;

    .line 467
    .line 468
    .line 469
    move-result-object v17

    .line 470
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Enum;->ordinal()I

    .line 471
    .line 472
    .line 473
    move-result v17

    .line 474
    aget v7, v16, v17

    .line 475
    .line 476
    if-eq v7, v9, :cond_f

    .line 477
    .line 478
    const/4 v9, 0x2

    .line 479
    if-eq v7, v9, :cond_e

    .line 480
    .line 481
    if-eq v7, v8, :cond_d

    .line 482
    .line 483
    const/4 v8, 0x4

    .line 484
    if-eq v7, v8, :cond_c

    .line 485
    .line 486
    const/4 v8, 0x5

    .line 487
    if-eq v7, v8, :cond_b

    .line 488
    .line 489
    sget-object v7, Lu3/j;->r:Lu3/j;

    .line 490
    .line 491
    goto :goto_2

    .line 492
    :cond_b
    sget-object v7, Lu3/j;->m:Lu3/j;

    .line 493
    .line 494
    goto :goto_2

    .line 495
    :cond_c
    sget-object v7, Lu3/j;->n:Lu3/j;

    .line 496
    .line 497
    goto :goto_2

    .line 498
    :cond_d
    sget-object v7, Lu3/j;->q:Lu3/j;

    .line 499
    .line 500
    goto :goto_2

    .line 501
    :cond_e
    sget-object v7, Lu3/j;->o:Lu3/j;

    .line 502
    .line 503
    goto :goto_2

    .line 504
    :cond_f
    sget-object v7, Lu3/j;->p:Lu3/j;

    .line 505
    .line 506
    :goto_2
    invoke-virtual {v6}, Landroid/webkit/ConsoleMessage;->sourceId()Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v6

    .line 510
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 511
    .line 512
    .line 513
    move-result-object v3

    .line 514
    new-instance v8, LB2/b;

    .line 515
    .line 516
    const-string v9, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance"

    .line 517
    .line 518
    move-wide/from16 v16, v11

    .line 519
    .line 520
    const/4 v11, 0x0

    .line 521
    invoke-direct {v8, v4, v9, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 522
    .line 523
    .line 524
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 525
    .line 526
    .line 527
    move-result-object v3

    .line 528
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 529
    .line 530
    .line 531
    move-result-object v4

    .line 532
    filled-new-array {v3, v4, v15, v7, v6}, [Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v3

    .line 536
    invoke-static {v3}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 537
    .line 538
    .line 539
    move-result-object v3

    .line 540
    new-instance v4, Lio/sentry/util/b;

    .line 541
    .line 542
    const/16 v6, 0xb

    .line 543
    .line 544
    invoke-direct {v4, v6, v10}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v8, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 548
    .line 549
    .line 550
    goto/16 :goto_4

    .line 551
    .line 552
    :cond_10
    instance-of v6, v2, Landroid/webkit/CookieManager;

    .line 553
    .line 554
    if-eqz v6, :cond_12

    .line 555
    .line 556
    move-object v6, v2

    .line 557
    check-cast v6, Landroid/webkit/CookieManager;

    .line 558
    .line 559
    new-instance v7, Lu3/f;

    .line 560
    .line 561
    const/16 v8, 0xf

    .line 562
    .line 563
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 567
    .line 568
    .line 569
    move-result v8

    .line 570
    if-eqz v8, :cond_11

    .line 571
    .line 572
    goto/16 :goto_4

    .line 573
    .line 574
    :cond_11
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 575
    .line 576
    .line 577
    move-result-wide v8

    .line 578
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 579
    .line 580
    .line 581
    move-result-object v3

    .line 582
    new-instance v6, LB2/b;

    .line 583
    .line 584
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance"

    .line 585
    .line 586
    const/4 v11, 0x0

    .line 587
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 588
    .line 589
    .line 590
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 591
    .line 592
    .line 593
    move-result-object v3

    .line 594
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 595
    .line 596
    .line 597
    move-result-object v3

    .line 598
    new-instance v4, Lio/sentry/util/b;

    .line 599
    .line 600
    const/16 v8, 0xc

    .line 601
    .line 602
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 603
    .line 604
    .line 605
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 606
    .line 607
    .line 608
    goto/16 :goto_4

    .line 609
    .line 610
    :cond_12
    instance-of v6, v2, Landroid/webkit/WebView;

    .line 611
    .line 612
    if-eqz v6, :cond_14

    .line 613
    .line 614
    move-object v6, v2

    .line 615
    check-cast v6, Landroid/webkit/WebView;

    .line 616
    .line 617
    new-instance v7, Lu3/f;

    .line 618
    .line 619
    const/16 v8, 0x10

    .line 620
    .line 621
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    move-result v8

    .line 628
    if-eqz v8, :cond_13

    .line 629
    .line 630
    goto/16 :goto_4

    .line 631
    .line 632
    :cond_13
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 633
    .line 634
    .line 635
    move-result-wide v8

    .line 636
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 637
    .line 638
    .line 639
    move-result-object v3

    .line 640
    new-instance v6, LB2/b;

    .line 641
    .line 642
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance"

    .line 643
    .line 644
    const/4 v11, 0x0

    .line 645
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 646
    .line 647
    .line 648
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 649
    .line 650
    .line 651
    move-result-object v3

    .line 652
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 653
    .line 654
    .line 655
    move-result-object v3

    .line 656
    new-instance v4, Lu3/B;

    .line 657
    .line 658
    const/4 v8, 0x4

    .line 659
    invoke-direct {v4, v8, v7}, Lu3/B;-><init>(ILjava/lang/Object;)V

    .line 660
    .line 661
    .line 662
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 663
    .line 664
    .line 665
    goto/16 :goto_4

    .line 666
    .line 667
    :cond_14
    instance-of v6, v2, Landroid/webkit/WebSettings;

    .line 668
    .line 669
    if-eqz v6, :cond_16

    .line 670
    .line 671
    move-object v6, v2

    .line 672
    check-cast v6, Landroid/webkit/WebSettings;

    .line 673
    .line 674
    new-instance v7, Lu3/f;

    .line 675
    .line 676
    const/16 v8, 0x11

    .line 677
    .line 678
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 679
    .line 680
    .line 681
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 682
    .line 683
    .line 684
    move-result v8

    .line 685
    if-eqz v8, :cond_15

    .line 686
    .line 687
    goto/16 :goto_4

    .line 688
    .line 689
    :cond_15
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 690
    .line 691
    .line 692
    move-result-wide v8

    .line 693
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 694
    .line 695
    .line 696
    move-result-object v3

    .line 697
    new-instance v6, LB2/b;

    .line 698
    .line 699
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance"

    .line 700
    .line 701
    const/4 v11, 0x0

    .line 702
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 703
    .line 704
    .line 705
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 706
    .line 707
    .line 708
    move-result-object v3

    .line 709
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 710
    .line 711
    .line 712
    move-result-object v3

    .line 713
    new-instance v4, Lu3/B;

    .line 714
    .line 715
    const/4 v8, 0x1

    .line 716
    invoke-direct {v4, v8, v7}, Lu3/B;-><init>(ILjava/lang/Object;)V

    .line 717
    .line 718
    .line 719
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 720
    .line 721
    .line 722
    goto/16 :goto_4

    .line 723
    .line 724
    :cond_16
    instance-of v6, v2, Lu3/p;

    .line 725
    .line 726
    const-string v7, ""

    .line 727
    .line 728
    const-string v10, "new-instance-error"

    .line 729
    .line 730
    if-eqz v6, :cond_18

    .line 731
    .line 732
    move-object v3, v2

    .line 733
    check-cast v3, Lu3/p;

    .line 734
    .line 735
    invoke-virtual {v5, v3}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 736
    .line 737
    .line 738
    move-result v3

    .line 739
    const-string v4, "JavaScriptChannel"

    .line 740
    .line 741
    if-eqz v3, :cond_17

    .line 742
    .line 743
    goto/16 :goto_4

    .line 744
    .line 745
    :cond_17
    new-instance v3, Lu3/a;

    .line 746
    .line 747
    const-string v6, "Attempting to create a new Dart instance of JavaScriptChannel, but the class has a nonnull callback method."

    .line 748
    .line 749
    invoke-direct {v3, v10, v6, v7}, Lu3/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 750
    .line 751
    .line 752
    invoke-static {v3}, Lw1/g;->e(Ljava/lang/Throwable;)Lw3/d;

    .line 753
    .line 754
    .line 755
    move-result-object v3

    .line 756
    invoke-static {v3}, Lw3/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 757
    .line 758
    .line 759
    move-result-object v3

    .line 760
    invoke-static {v4, v2, v3}, Lu3/g;->l(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 761
    .line 762
    .line 763
    goto/16 :goto_4

    .line 764
    .line 765
    :cond_18
    instance-of v6, v2, Landroid/webkit/WebViewClient;

    .line 766
    .line 767
    if-eqz v6, :cond_1a

    .line 768
    .line 769
    move-object v6, v2

    .line 770
    check-cast v6, Landroid/webkit/WebViewClient;

    .line 771
    .line 772
    new-instance v7, Lu3/f;

    .line 773
    .line 774
    const/16 v8, 0xb

    .line 775
    .line 776
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 777
    .line 778
    .line 779
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 780
    .line 781
    .line 782
    move-result v8

    .line 783
    if-eqz v8, :cond_19

    .line 784
    .line 785
    goto/16 :goto_4

    .line 786
    .line 787
    :cond_19
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 788
    .line 789
    .line 790
    move-result-wide v8

    .line 791
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 792
    .line 793
    .line 794
    move-result-object v3

    .line 795
    new-instance v6, LB2/b;

    .line 796
    .line 797
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance"

    .line 798
    .line 799
    const/4 v11, 0x0

    .line 800
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 801
    .line 802
    .line 803
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 804
    .line 805
    .line 806
    move-result-object v3

    .line 807
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 808
    .line 809
    .line 810
    move-result-object v3

    .line 811
    new-instance v4, Lu3/B;

    .line 812
    .line 813
    const/4 v8, 0x5

    .line 814
    invoke-direct {v4, v8, v7}, Lu3/B;-><init>(ILjava/lang/Object;)V

    .line 815
    .line 816
    .line 817
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 818
    .line 819
    .line 820
    goto/16 :goto_4

    .line 821
    .line 822
    :cond_1a
    instance-of v6, v2, Landroid/webkit/DownloadListener;

    .line 823
    .line 824
    if-eqz v6, :cond_1c

    .line 825
    .line 826
    move-object v3, v2

    .line 827
    check-cast v3, Landroid/webkit/DownloadListener;

    .line 828
    .line 829
    invoke-virtual {v5, v3}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 830
    .line 831
    .line 832
    move-result v3

    .line 833
    const-string v4, "DownloadListener"

    .line 834
    .line 835
    if-eqz v3, :cond_1b

    .line 836
    .line 837
    goto/16 :goto_4

    .line 838
    .line 839
    :cond_1b
    new-instance v3, Lu3/a;

    .line 840
    .line 841
    const-string v6, "Attempting to create a new Dart instance of DownloadListener, but the class has a nonnull callback method."

    .line 842
    .line 843
    invoke-direct {v3, v10, v6, v7}, Lu3/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 844
    .line 845
    .line 846
    invoke-static {v3}, Lw1/g;->e(Ljava/lang/Throwable;)Lw3/d;

    .line 847
    .line 848
    .line 849
    move-result-object v3

    .line 850
    invoke-static {v3}, Lw3/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 851
    .line 852
    .line 853
    move-result-object v3

    .line 854
    invoke-static {v4, v2, v3}, Lu3/g;->l(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 855
    .line 856
    .line 857
    goto/16 :goto_4

    .line 858
    .line 859
    :cond_1c
    instance-of v6, v2, Lu3/K;

    .line 860
    .line 861
    if-eqz v6, :cond_1e

    .line 862
    .line 863
    move-object v3, v2

    .line 864
    check-cast v3, Lu3/K;

    .line 865
    .line 866
    invoke-virtual {v5, v3}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 867
    .line 868
    .line 869
    move-result v3

    .line 870
    const-string v4, "WebChromeClient"

    .line 871
    .line 872
    if-eqz v3, :cond_1d

    .line 873
    .line 874
    goto/16 :goto_4

    .line 875
    .line 876
    :cond_1d
    new-instance v3, Lu3/a;

    .line 877
    .line 878
    const-string v6, "Attempting to create a new Dart instance of WebChromeClient, but the class has a nonnull callback method."

    .line 879
    .line 880
    invoke-direct {v3, v10, v6, v7}, Lu3/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 881
    .line 882
    .line 883
    invoke-static {v3}, Lw1/g;->e(Ljava/lang/Throwable;)Lw3/d;

    .line 884
    .line 885
    .line 886
    move-result-object v3

    .line 887
    invoke-static {v3}, Lw3/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 888
    .line 889
    .line 890
    move-result-object v3

    .line 891
    invoke-static {v4, v2, v3}, Lu3/g;->l(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 892
    .line 893
    .line 894
    goto/16 :goto_4

    .line 895
    .line 896
    :cond_1e
    instance-of v6, v2, Lu3/o;

    .line 897
    .line 898
    if-eqz v6, :cond_20

    .line 899
    .line 900
    move-object v6, v2

    .line 901
    check-cast v6, Lu3/o;

    .line 902
    .line 903
    new-instance v7, Lu3/f;

    .line 904
    .line 905
    const/16 v8, 0x12

    .line 906
    .line 907
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 908
    .line 909
    .line 910
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 911
    .line 912
    .line 913
    move-result v8

    .line 914
    if-eqz v8, :cond_1f

    .line 915
    .line 916
    goto/16 :goto_4

    .line 917
    .line 918
    :cond_1f
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 919
    .line 920
    .line 921
    move-result-wide v8

    .line 922
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 923
    .line 924
    .line 925
    move-result-object v3

    .line 926
    new-instance v6, LB2/b;

    .line 927
    .line 928
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance"

    .line 929
    .line 930
    const/4 v11, 0x0

    .line 931
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 932
    .line 933
    .line 934
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 935
    .line 936
    .line 937
    move-result-object v3

    .line 938
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 939
    .line 940
    .line 941
    move-result-object v3

    .line 942
    new-instance v4, Lio/sentry/util/b;

    .line 943
    .line 944
    const/16 v8, 0x10

    .line 945
    .line 946
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 947
    .line 948
    .line 949
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 950
    .line 951
    .line 952
    goto/16 :goto_4

    .line 953
    .line 954
    :cond_20
    instance-of v6, v2, Landroid/webkit/WebStorage;

    .line 955
    .line 956
    if-eqz v6, :cond_22

    .line 957
    .line 958
    move-object v6, v2

    .line 959
    check-cast v6, Landroid/webkit/WebStorage;

    .line 960
    .line 961
    new-instance v7, Lu3/f;

    .line 962
    .line 963
    const/16 v8, 0x13

    .line 964
    .line 965
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 966
    .line 967
    .line 968
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 969
    .line 970
    .line 971
    move-result v8

    .line 972
    if-eqz v8, :cond_21

    .line 973
    .line 974
    goto/16 :goto_4

    .line 975
    .line 976
    :cond_21
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 977
    .line 978
    .line 979
    move-result-wide v8

    .line 980
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 981
    .line 982
    .line 983
    move-result-object v3

    .line 984
    new-instance v6, LB2/b;

    .line 985
    .line 986
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance"

    .line 987
    .line 988
    const/4 v11, 0x0

    .line 989
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 990
    .line 991
    .line 992
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 993
    .line 994
    .line 995
    move-result-object v3

    .line 996
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 997
    .line 998
    .line 999
    move-result-object v3

    .line 1000
    new-instance v4, Lu3/B;

    .line 1001
    .line 1002
    const/4 v8, 0x2

    .line 1003
    invoke-direct {v4, v8, v7}, Lu3/B;-><init>(ILjava/lang/Object;)V

    .line 1004
    .line 1005
    .line 1006
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1007
    .line 1008
    .line 1009
    goto/16 :goto_4

    .line 1010
    .line 1011
    :cond_22
    instance-of v6, v2, Landroid/webkit/WebChromeClient$FileChooserParams;

    .line 1012
    .line 1013
    if-eqz v6, :cond_27

    .line 1014
    .line 1015
    move-object v6, v2

    .line 1016
    check-cast v6, Landroid/webkit/WebChromeClient$FileChooserParams;

    .line 1017
    .line 1018
    new-instance v7, Lu3/f;

    .line 1019
    .line 1020
    const/16 v10, 0x14

    .line 1021
    .line 1022
    invoke-direct {v7, v10, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1023
    .line 1024
    .line 1025
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1026
    .line 1027
    .line 1028
    move-result v10

    .line 1029
    if-eqz v10, :cond_23

    .line 1030
    .line 1031
    goto/16 :goto_4

    .line 1032
    .line 1033
    :cond_23
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1034
    .line 1035
    .line 1036
    move-result-wide v10

    .line 1037
    invoke-virtual {v6}, Landroid/webkit/WebChromeClient$FileChooserParams;->isCaptureEnabled()Z

    .line 1038
    .line 1039
    .line 1040
    move-result v12

    .line 1041
    invoke-virtual {v6}, Landroid/webkit/WebChromeClient$FileChooserParams;->getAcceptTypes()[Ljava/lang/String;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v13

    .line 1045
    invoke-static {v13}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v13

    .line 1049
    invoke-virtual {v6}, Landroid/webkit/WebChromeClient$FileChooserParams;->getMode()I

    .line 1050
    .line 1051
    .line 1052
    move-result v14

    .line 1053
    if-eqz v14, :cond_26

    .line 1054
    .line 1055
    if-eq v14, v9, :cond_25

    .line 1056
    .line 1057
    if-eq v14, v8, :cond_24

    .line 1058
    .line 1059
    sget-object v8, Lu3/n;->p:Lu3/n;

    .line 1060
    .line 1061
    goto :goto_3

    .line 1062
    :cond_24
    sget-object v8, Lu3/n;->o:Lu3/n;

    .line 1063
    .line 1064
    goto :goto_3

    .line 1065
    :cond_25
    sget-object v8, Lu3/n;->n:Lu3/n;

    .line 1066
    .line 1067
    goto :goto_3

    .line 1068
    :cond_26
    sget-object v8, Lu3/n;->m:Lu3/n;

    .line 1069
    .line 1070
    :goto_3
    invoke-virtual {v6}, Landroid/webkit/WebChromeClient$FileChooserParams;->getFilenameHint()Ljava/lang/String;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v6

    .line 1074
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v3

    .line 1078
    new-instance v9, LB2/b;

    .line 1079
    .line 1080
    const-string v14, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance"

    .line 1081
    .line 1082
    const/4 v15, 0x0

    .line 1083
    invoke-direct {v9, v4, v14, v3, v15}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1084
    .line 1085
    .line 1086
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v3

    .line 1090
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v4

    .line 1094
    filled-new-array {v3, v4, v13, v8, v6}, [Ljava/lang/Object;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v3

    .line 1098
    invoke-static {v3}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v3

    .line 1102
    new-instance v4, Lio/sentry/util/b;

    .line 1103
    .line 1104
    const/16 v6, 0xf

    .line 1105
    .line 1106
    invoke-direct {v4, v6, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1107
    .line 1108
    .line 1109
    invoke-virtual {v9, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1110
    .line 1111
    .line 1112
    goto/16 :goto_4

    .line 1113
    .line 1114
    :cond_27
    instance-of v6, v2, Landroid/webkit/PermissionRequest;

    .line 1115
    .line 1116
    if-eqz v6, :cond_29

    .line 1117
    .line 1118
    move-object v6, v2

    .line 1119
    check-cast v6, Landroid/webkit/PermissionRequest;

    .line 1120
    .line 1121
    new-instance v7, Lu3/f;

    .line 1122
    .line 1123
    const/16 v8, 0x15

    .line 1124
    .line 1125
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1126
    .line 1127
    .line 1128
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1129
    .line 1130
    .line 1131
    move-result v8

    .line 1132
    if-eqz v8, :cond_28

    .line 1133
    .line 1134
    goto/16 :goto_4

    .line 1135
    .line 1136
    :cond_28
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1137
    .line 1138
    .line 1139
    move-result-wide v8

    .line 1140
    invoke-virtual {v6}, Landroid/webkit/PermissionRequest;->getResources()[Ljava/lang/String;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v6

    .line 1144
    invoke-static {v6}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v6

    .line 1148
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v3

    .line 1152
    new-instance v10, LB2/b;

    .line 1153
    .line 1154
    const-string v11, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance"

    .line 1155
    .line 1156
    const/4 v15, 0x0

    .line 1157
    invoke-direct {v10, v4, v11, v3, v15}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1158
    .line 1159
    .line 1160
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v3

    .line 1164
    filled-new-array {v3, v6}, [Ljava/lang/Object;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v3

    .line 1168
    invoke-static {v3}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v3

    .line 1172
    new-instance v4, Lio/sentry/util/b;

    .line 1173
    .line 1174
    const/16 v6, 0x14

    .line 1175
    .line 1176
    invoke-direct {v4, v6, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1177
    .line 1178
    .line 1179
    invoke-virtual {v10, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1180
    .line 1181
    .line 1182
    goto/16 :goto_4

    .line 1183
    .line 1184
    :cond_29
    instance-of v6, v2, Landroid/webkit/WebChromeClient$CustomViewCallback;

    .line 1185
    .line 1186
    if-eqz v6, :cond_2b

    .line 1187
    .line 1188
    move-object v6, v2

    .line 1189
    check-cast v6, Landroid/webkit/WebChromeClient$CustomViewCallback;

    .line 1190
    .line 1191
    new-instance v7, Lu3/f;

    .line 1192
    .line 1193
    const/16 v8, 0x16

    .line 1194
    .line 1195
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1196
    .line 1197
    .line 1198
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1199
    .line 1200
    .line 1201
    move-result v8

    .line 1202
    if-eqz v8, :cond_2a

    .line 1203
    .line 1204
    goto/16 :goto_4

    .line 1205
    .line 1206
    :cond_2a
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1207
    .line 1208
    .line 1209
    move-result-wide v8

    .line 1210
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v3

    .line 1214
    new-instance v6, LB2/b;

    .line 1215
    .line 1216
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance"

    .line 1217
    .line 1218
    const/4 v11, 0x0

    .line 1219
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1220
    .line 1221
    .line 1222
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v3

    .line 1226
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v3

    .line 1230
    new-instance v4, Lio/sentry/util/b;

    .line 1231
    .line 1232
    const/16 v8, 0xd

    .line 1233
    .line 1234
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1235
    .line 1236
    .line 1237
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1238
    .line 1239
    .line 1240
    goto/16 :goto_4

    .line 1241
    .line 1242
    :cond_2b
    instance-of v6, v2, Landroid/view/View;

    .line 1243
    .line 1244
    if-eqz v6, :cond_2d

    .line 1245
    .line 1246
    move-object v6, v2

    .line 1247
    check-cast v6, Landroid/view/View;

    .line 1248
    .line 1249
    new-instance v7, Lu3/f;

    .line 1250
    .line 1251
    const/16 v8, 0x17

    .line 1252
    .line 1253
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1254
    .line 1255
    .line 1256
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1257
    .line 1258
    .line 1259
    move-result v8

    .line 1260
    if-eqz v8, :cond_2c

    .line 1261
    .line 1262
    goto/16 :goto_4

    .line 1263
    .line 1264
    :cond_2c
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1265
    .line 1266
    .line 1267
    move-result-wide v8

    .line 1268
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1269
    .line 1270
    .line 1271
    move-result-object v3

    .line 1272
    new-instance v6, LB2/b;

    .line 1273
    .line 1274
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance"

    .line 1275
    .line 1276
    const/4 v11, 0x0

    .line 1277
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1278
    .line 1279
    .line 1280
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v3

    .line 1284
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v3

    .line 1288
    new-instance v4, Lio/sentry/util/b;

    .line 1289
    .line 1290
    const/16 v8, 0x1b

    .line 1291
    .line 1292
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1293
    .line 1294
    .line 1295
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1296
    .line 1297
    .line 1298
    goto/16 :goto_4

    .line 1299
    .line 1300
    :cond_2d
    instance-of v6, v2, Landroid/webkit/GeolocationPermissions$Callback;

    .line 1301
    .line 1302
    if-eqz v6, :cond_2f

    .line 1303
    .line 1304
    move-object v6, v2

    .line 1305
    check-cast v6, Landroid/webkit/GeolocationPermissions$Callback;

    .line 1306
    .line 1307
    new-instance v7, Lu3/f;

    .line 1308
    .line 1309
    const/16 v8, 0x18

    .line 1310
    .line 1311
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1312
    .line 1313
    .line 1314
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1315
    .line 1316
    .line 1317
    move-result v8

    .line 1318
    if-eqz v8, :cond_2e

    .line 1319
    .line 1320
    goto/16 :goto_4

    .line 1321
    .line 1322
    :cond_2e
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1323
    .line 1324
    .line 1325
    move-result-wide v8

    .line 1326
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1327
    .line 1328
    .line 1329
    move-result-object v3

    .line 1330
    new-instance v6, LB2/b;

    .line 1331
    .line 1332
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance"

    .line 1333
    .line 1334
    const/4 v11, 0x0

    .line 1335
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1336
    .line 1337
    .line 1338
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v3

    .line 1342
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1343
    .line 1344
    .line 1345
    move-result-object v3

    .line 1346
    new-instance v4, Lio/sentry/util/b;

    .line 1347
    .line 1348
    const/16 v8, 0x11

    .line 1349
    .line 1350
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1351
    .line 1352
    .line 1353
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1354
    .line 1355
    .line 1356
    goto/16 :goto_4

    .line 1357
    .line 1358
    :cond_2f
    instance-of v6, v2, Landroid/webkit/HttpAuthHandler;

    .line 1359
    .line 1360
    if-eqz v6, :cond_31

    .line 1361
    .line 1362
    move-object v6, v2

    .line 1363
    check-cast v6, Landroid/webkit/HttpAuthHandler;

    .line 1364
    .line 1365
    new-instance v7, Lu3/f;

    .line 1366
    .line 1367
    const/4 v8, 0x1

    .line 1368
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1369
    .line 1370
    .line 1371
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1372
    .line 1373
    .line 1374
    move-result v8

    .line 1375
    if-eqz v8, :cond_30

    .line 1376
    .line 1377
    goto/16 :goto_4

    .line 1378
    .line 1379
    :cond_30
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1380
    .line 1381
    .line 1382
    move-result-wide v8

    .line 1383
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1384
    .line 1385
    .line 1386
    move-result-object v3

    .line 1387
    new-instance v6, LB2/b;

    .line 1388
    .line 1389
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance"

    .line 1390
    .line 1391
    const/4 v11, 0x0

    .line 1392
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1393
    .line 1394
    .line 1395
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v3

    .line 1399
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v3

    .line 1403
    new-instance v4, Lio/sentry/util/b;

    .line 1404
    .line 1405
    const/16 v8, 0x12

    .line 1406
    .line 1407
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1408
    .line 1409
    .line 1410
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1411
    .line 1412
    .line 1413
    goto/16 :goto_4

    .line 1414
    .line 1415
    :cond_31
    instance-of v6, v2, Landroid/os/Message;

    .line 1416
    .line 1417
    if-eqz v6, :cond_33

    .line 1418
    .line 1419
    move-object v6, v2

    .line 1420
    check-cast v6, Landroid/os/Message;

    .line 1421
    .line 1422
    new-instance v7, Lu3/f;

    .line 1423
    .line 1424
    const/4 v8, 0x2

    .line 1425
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1426
    .line 1427
    .line 1428
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1429
    .line 1430
    .line 1431
    move-result v8

    .line 1432
    if-eqz v8, :cond_32

    .line 1433
    .line 1434
    goto/16 :goto_4

    .line 1435
    .line 1436
    :cond_32
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1437
    .line 1438
    .line 1439
    move-result-wide v8

    .line 1440
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1441
    .line 1442
    .line 1443
    move-result-object v3

    .line 1444
    new-instance v6, LB2/b;

    .line 1445
    .line 1446
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance"

    .line 1447
    .line 1448
    const/4 v11, 0x0

    .line 1449
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1450
    .line 1451
    .line 1452
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1453
    .line 1454
    .line 1455
    move-result-object v3

    .line 1456
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v3

    .line 1460
    new-instance v4, Lio/sentry/util/b;

    .line 1461
    .line 1462
    const/16 v8, 0x8

    .line 1463
    .line 1464
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1465
    .line 1466
    .line 1467
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1468
    .line 1469
    .line 1470
    goto/16 :goto_4

    .line 1471
    .line 1472
    :cond_33
    instance-of v6, v2, Landroid/webkit/ClientCertRequest;

    .line 1473
    .line 1474
    if-eqz v6, :cond_35

    .line 1475
    .line 1476
    move-object v6, v2

    .line 1477
    check-cast v6, Landroid/webkit/ClientCertRequest;

    .line 1478
    .line 1479
    new-instance v7, Lu3/f;

    .line 1480
    .line 1481
    const/4 v8, 0x3

    .line 1482
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1483
    .line 1484
    .line 1485
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1486
    .line 1487
    .line 1488
    move-result v8

    .line 1489
    if-eqz v8, :cond_34

    .line 1490
    .line 1491
    goto/16 :goto_4

    .line 1492
    .line 1493
    :cond_34
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1494
    .line 1495
    .line 1496
    move-result-wide v8

    .line 1497
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1498
    .line 1499
    .line 1500
    move-result-object v3

    .line 1501
    new-instance v6, LB2/b;

    .line 1502
    .line 1503
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance"

    .line 1504
    .line 1505
    const/4 v11, 0x0

    .line 1506
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1507
    .line 1508
    .line 1509
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1510
    .line 1511
    .line 1512
    move-result-object v3

    .line 1513
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v3

    .line 1517
    new-instance v4, Lio/sentry/util/b;

    .line 1518
    .line 1519
    const/16 v8, 0xa

    .line 1520
    .line 1521
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1522
    .line 1523
    .line 1524
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1525
    .line 1526
    .line 1527
    goto/16 :goto_4

    .line 1528
    .line 1529
    :cond_35
    instance-of v6, v2, Ljava/security/PrivateKey;

    .line 1530
    .line 1531
    if-eqz v6, :cond_37

    .line 1532
    .line 1533
    move-object v6, v2

    .line 1534
    check-cast v6, Ljava/security/PrivateKey;

    .line 1535
    .line 1536
    new-instance v7, Lu3/f;

    .line 1537
    .line 1538
    const/4 v8, 0x4

    .line 1539
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1540
    .line 1541
    .line 1542
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1543
    .line 1544
    .line 1545
    move-result v8

    .line 1546
    if-eqz v8, :cond_36

    .line 1547
    .line 1548
    goto/16 :goto_4

    .line 1549
    .line 1550
    :cond_36
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1551
    .line 1552
    .line 1553
    move-result-wide v8

    .line 1554
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1555
    .line 1556
    .line 1557
    move-result-object v3

    .line 1558
    new-instance v6, LB2/b;

    .line 1559
    .line 1560
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance"

    .line 1561
    .line 1562
    const/4 v11, 0x0

    .line 1563
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1564
    .line 1565
    .line 1566
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1567
    .line 1568
    .line 1569
    move-result-object v3

    .line 1570
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1571
    .line 1572
    .line 1573
    move-result-object v3

    .line 1574
    new-instance v4, Lio/sentry/util/b;

    .line 1575
    .line 1576
    const/16 v8, 0x15

    .line 1577
    .line 1578
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1579
    .line 1580
    .line 1581
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1582
    .line 1583
    .line 1584
    goto/16 :goto_4

    .line 1585
    .line 1586
    :cond_37
    instance-of v6, v2, Ljava/security/cert/X509Certificate;

    .line 1587
    .line 1588
    if-eqz v6, :cond_39

    .line 1589
    .line 1590
    move-object v6, v2

    .line 1591
    check-cast v6, Ljava/security/cert/X509Certificate;

    .line 1592
    .line 1593
    new-instance v7, Lu3/f;

    .line 1594
    .line 1595
    const/4 v8, 0x5

    .line 1596
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1597
    .line 1598
    .line 1599
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1600
    .line 1601
    .line 1602
    move-result v8

    .line 1603
    if-eqz v8, :cond_38

    .line 1604
    .line 1605
    goto/16 :goto_4

    .line 1606
    .line 1607
    :cond_38
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1608
    .line 1609
    .line 1610
    move-result-wide v8

    .line 1611
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1612
    .line 1613
    .line 1614
    move-result-object v3

    .line 1615
    new-instance v6, LB2/b;

    .line 1616
    .line 1617
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance"

    .line 1618
    .line 1619
    const/4 v11, 0x0

    .line 1620
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1621
    .line 1622
    .line 1623
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1624
    .line 1625
    .line 1626
    move-result-object v3

    .line 1627
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1628
    .line 1629
    .line 1630
    move-result-object v3

    .line 1631
    new-instance v4, Lu3/B;

    .line 1632
    .line 1633
    const/16 v8, 0x8

    .line 1634
    .line 1635
    invoke-direct {v4, v8, v7}, Lu3/B;-><init>(ILjava/lang/Object;)V

    .line 1636
    .line 1637
    .line 1638
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1639
    .line 1640
    .line 1641
    goto/16 :goto_4

    .line 1642
    .line 1643
    :cond_39
    instance-of v6, v2, Landroid/webkit/SslErrorHandler;

    .line 1644
    .line 1645
    if-eqz v6, :cond_3b

    .line 1646
    .line 1647
    move-object v6, v2

    .line 1648
    check-cast v6, Landroid/webkit/SslErrorHandler;

    .line 1649
    .line 1650
    new-instance v7, Lu3/f;

    .line 1651
    .line 1652
    const/4 v8, 0x6

    .line 1653
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1654
    .line 1655
    .line 1656
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1657
    .line 1658
    .line 1659
    move-result v8

    .line 1660
    if-eqz v8, :cond_3a

    .line 1661
    .line 1662
    goto/16 :goto_4

    .line 1663
    .line 1664
    :cond_3a
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1665
    .line 1666
    .line 1667
    move-result-wide v8

    .line 1668
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1669
    .line 1670
    .line 1671
    move-result-object v3

    .line 1672
    new-instance v6, LB2/b;

    .line 1673
    .line 1674
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance"

    .line 1675
    .line 1676
    const/4 v11, 0x0

    .line 1677
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1678
    .line 1679
    .line 1680
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v3

    .line 1684
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1685
    .line 1686
    .line 1687
    move-result-object v3

    .line 1688
    new-instance v4, Lio/sentry/util/b;

    .line 1689
    .line 1690
    const/16 v8, 0x1a

    .line 1691
    .line 1692
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1693
    .line 1694
    .line 1695
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1696
    .line 1697
    .line 1698
    goto/16 :goto_4

    .line 1699
    .line 1700
    :cond_3b
    instance-of v6, v2, Landroid/net/http/SslError;

    .line 1701
    .line 1702
    if-eqz v6, :cond_3d

    .line 1703
    .line 1704
    move-object v6, v2

    .line 1705
    check-cast v6, Landroid/net/http/SslError;

    .line 1706
    .line 1707
    new-instance v7, Lu3/f;

    .line 1708
    .line 1709
    const/4 v8, 0x7

    .line 1710
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1711
    .line 1712
    .line 1713
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1714
    .line 1715
    .line 1716
    move-result v8

    .line 1717
    if-eqz v8, :cond_3c

    .line 1718
    .line 1719
    goto/16 :goto_4

    .line 1720
    .line 1721
    :cond_3c
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1722
    .line 1723
    .line 1724
    move-result-wide v8

    .line 1725
    invoke-virtual {v6}, Landroid/net/http/SslError;->getCertificate()Landroid/net/http/SslCertificate;

    .line 1726
    .line 1727
    .line 1728
    move-result-object v10

    .line 1729
    invoke-virtual {v6}, Landroid/net/http/SslError;->getUrl()Ljava/lang/String;

    .line 1730
    .line 1731
    .line 1732
    move-result-object v6

    .line 1733
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1734
    .line 1735
    .line 1736
    move-result-object v3

    .line 1737
    new-instance v11, LB2/b;

    .line 1738
    .line 1739
    const-string v12, "dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance"

    .line 1740
    .line 1741
    const/4 v15, 0x0

    .line 1742
    invoke-direct {v11, v4, v12, v3, v15}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1743
    .line 1744
    .line 1745
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1746
    .line 1747
    .line 1748
    move-result-object v3

    .line 1749
    filled-new-array {v3, v10, v6}, [Ljava/lang/Object;

    .line 1750
    .line 1751
    .line 1752
    move-result-object v3

    .line 1753
    invoke-static {v3}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 1754
    .line 1755
    .line 1756
    move-result-object v3

    .line 1757
    new-instance v4, Lio/sentry/util/b;

    .line 1758
    .line 1759
    const/16 v6, 0x18

    .line 1760
    .line 1761
    invoke-direct {v4, v6, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1762
    .line 1763
    .line 1764
    invoke-virtual {v11, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1765
    .line 1766
    .line 1767
    goto/16 :goto_4

    .line 1768
    .line 1769
    :cond_3d
    instance-of v6, v2, Landroid/net/http/SslCertificate$DName;

    .line 1770
    .line 1771
    if-eqz v6, :cond_3f

    .line 1772
    .line 1773
    move-object v6, v2

    .line 1774
    check-cast v6, Landroid/net/http/SslCertificate$DName;

    .line 1775
    .line 1776
    new-instance v7, Lu3/f;

    .line 1777
    .line 1778
    const/16 v8, 0x8

    .line 1779
    .line 1780
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1781
    .line 1782
    .line 1783
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1784
    .line 1785
    .line 1786
    move-result v8

    .line 1787
    if-eqz v8, :cond_3e

    .line 1788
    .line 1789
    goto/16 :goto_4

    .line 1790
    .line 1791
    :cond_3e
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1792
    .line 1793
    .line 1794
    move-result-wide v8

    .line 1795
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1796
    .line 1797
    .line 1798
    move-result-object v3

    .line 1799
    new-instance v6, LB2/b;

    .line 1800
    .line 1801
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance"

    .line 1802
    .line 1803
    const/4 v11, 0x0

    .line 1804
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1805
    .line 1806
    .line 1807
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1808
    .line 1809
    .line 1810
    move-result-object v3

    .line 1811
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1812
    .line 1813
    .line 1814
    move-result-object v3

    .line 1815
    new-instance v4, Lio/sentry/util/b;

    .line 1816
    .line 1817
    const/16 v8, 0x17

    .line 1818
    .line 1819
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1820
    .line 1821
    .line 1822
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1823
    .line 1824
    .line 1825
    goto :goto_4

    .line 1826
    :cond_3f
    instance-of v6, v2, Landroid/net/http/SslCertificate;

    .line 1827
    .line 1828
    if-eqz v6, :cond_41

    .line 1829
    .line 1830
    move-object v6, v2

    .line 1831
    check-cast v6, Landroid/net/http/SslCertificate;

    .line 1832
    .line 1833
    new-instance v7, Lu3/f;

    .line 1834
    .line 1835
    const/16 v8, 0x9

    .line 1836
    .line 1837
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1838
    .line 1839
    .line 1840
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1841
    .line 1842
    .line 1843
    move-result v8

    .line 1844
    if-eqz v8, :cond_40

    .line 1845
    .line 1846
    goto :goto_4

    .line 1847
    :cond_40
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1848
    .line 1849
    .line 1850
    move-result-wide v8

    .line 1851
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1852
    .line 1853
    .line 1854
    move-result-object v3

    .line 1855
    new-instance v6, LB2/b;

    .line 1856
    .line 1857
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance"

    .line 1858
    .line 1859
    const/4 v11, 0x0

    .line 1860
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1861
    .line 1862
    .line 1863
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1864
    .line 1865
    .line 1866
    move-result-object v3

    .line 1867
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1868
    .line 1869
    .line 1870
    move-result-object v3

    .line 1871
    new-instance v4, Lio/sentry/util/b;

    .line 1872
    .line 1873
    const/16 v8, 0x16

    .line 1874
    .line 1875
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1876
    .line 1877
    .line 1878
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1879
    .line 1880
    .line 1881
    goto :goto_4

    .line 1882
    :cond_41
    instance-of v6, v2, Ljava/security/cert/Certificate;

    .line 1883
    .line 1884
    if-eqz v6, :cond_43

    .line 1885
    .line 1886
    move-object v6, v2

    .line 1887
    check-cast v6, Ljava/security/cert/Certificate;

    .line 1888
    .line 1889
    new-instance v7, Lu3/f;

    .line 1890
    .line 1891
    const/16 v8, 0xa

    .line 1892
    .line 1893
    invoke-direct {v7, v8, v2}, Lu3/f;-><init>(ILjava/lang/Object;)V

    .line 1894
    .line 1895
    .line 1896
    invoke-virtual {v5, v6}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1897
    .line 1898
    .line 1899
    move-result v8

    .line 1900
    if-eqz v8, :cond_42

    .line 1901
    .line 1902
    goto :goto_4

    .line 1903
    :cond_42
    invoke-virtual {v5, v6}, Lu3/c;->b(Ljava/lang/Object;)J

    .line 1904
    .line 1905
    .line 1906
    move-result-wide v8

    .line 1907
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 1908
    .line 1909
    .line 1910
    move-result-object v3

    .line 1911
    new-instance v6, LB2/b;

    .line 1912
    .line 1913
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance"

    .line 1914
    .line 1915
    const/4 v11, 0x0

    .line 1916
    invoke-direct {v6, v4, v10, v3, v11}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 1917
    .line 1918
    .line 1919
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1920
    .line 1921
    .line 1922
    move-result-object v3

    .line 1923
    invoke-static {v3}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 1924
    .line 1925
    .line 1926
    move-result-object v3

    .line 1927
    new-instance v4, Lio/sentry/util/b;

    .line 1928
    .line 1929
    const/16 v8, 0x9

    .line 1930
    .line 1931
    invoke-direct {v4, v8, v7}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 1932
    .line 1933
    .line 1934
    invoke-virtual {v6, v3, v4}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 1935
    .line 1936
    .line 1937
    :cond_43
    :goto_4
    invoke-virtual {v5, v2}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 1938
    .line 1939
    .line 1940
    move-result v3

    .line 1941
    if-eqz v3, :cond_45

    .line 1942
    .line 1943
    const/16 v3, 0x80

    .line 1944
    .line 1945
    invoke-virtual {v1, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 1946
    .line 1947
    .line 1948
    invoke-virtual {v5}, Lu3/c;->f()V

    .line 1949
    .line 1950
    .line 1951
    iget-object v3, v5, Lu3/c;->b:Ljava/util/WeakHashMap;

    .line 1952
    .line 1953
    new-instance v4, Lu3/b;

    .line 1954
    .line 1955
    invoke-direct {v4, v2}, Lu3/b;-><init>(Ljava/lang/Object;)V

    .line 1956
    .line 1957
    .line 1958
    invoke-virtual {v3, v4}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1959
    .line 1960
    .line 1961
    move-result-object v3

    .line 1962
    check-cast v3, Ljava/lang/Long;

    .line 1963
    .line 1964
    if-eqz v3, :cond_44

    .line 1965
    .line 1966
    iget-object v4, v5, Lu3/c;->d:Ljava/util/HashMap;

    .line 1967
    .line 1968
    invoke-virtual {v4, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1969
    .line 1970
    .line 1971
    :cond_44
    invoke-virtual {v0, v1, v3}, Lu3/g;->k(Lh3/t;Ljava/lang/Object;)V

    .line 1972
    .line 1973
    .line 1974
    return-void

    .line 1975
    :cond_45
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1976
    .line 1977
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1978
    .line 1979
    .line 1980
    move-result-object v3

    .line 1981
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1982
    .line 1983
    .line 1984
    move-result-object v3

    .line 1985
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1986
    .line 1987
    const-string v5, "Unsupported value: \'"

    .line 1988
    .line 1989
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1990
    .line 1991
    .line 1992
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1993
    .line 1994
    .line 1995
    const-string v2, "\' of type \'"

    .line 1996
    .line 1997
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1998
    .line 1999
    .line 2000
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2001
    .line 2002
    .line 2003
    const-string v2, "\'"

    .line 2004
    .line 2005
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2006
    .line 2007
    .line 2008
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2009
    .line 2010
    .line 2011
    move-result-object v2

    .line 2012
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2013
    .line 2014
    .line 2015
    throw v1

    .line 2016
    :cond_46
    :goto_5
    invoke-super/range {p0 .. p2}, Lf;->k(Lh3/t;Ljava/lang/Object;)V

    .line 2017
    .line 2018
    .line 2019
    return-void
.end method
