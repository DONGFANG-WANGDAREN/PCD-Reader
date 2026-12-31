.class public final synthetic Lio/sentry/android/core/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lio/sentry/android/core/q;->k:I

    iput-object p1, p0, Lio/sentry/android/core/q;->l:Ljava/lang/Object;

    iput-object p2, p0, Lio/sentry/android/core/q;->m:Ljava/lang/Object;

    iput-object p3, p0, Lio/sentry/android/core/q;->n:Ljava/lang/Object;

    iput-object p4, p0, Lio/sentry/android/core/q;->o:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lio/sentry/android/core/q;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lio/sentry/android/core/q;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lu3/N;

    .line 9
    .line 10
    iget-object v1, p0, Lio/sentry/android/core/q;->m:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroid/webkit/WebView;

    .line 13
    .line 14
    iget-object v2, p0, Lio/sentry/android/core/q;->n:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Landroid/webkit/WebResourceRequest;

    .line 17
    .line 18
    iget-object v3, p0, Lio/sentry/android/core/q;->o:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v3, Landroid/webkit/WebResourceResponse;

    .line 21
    .line 22
    iget-object v4, v0, Lu3/N;->a:Lu3/i;

    .line 23
    .line 24
    new-instance v5, LL2/j0;

    .line 25
    .line 26
    const/4 v6, 0x6

    .line 27
    invoke-direct {v5, v6}, LL2/j0;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const-string v6, "webViewArg"

    .line 34
    .line 35
    invoke-static {v1, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v6, "requestArg"

    .line 39
    .line 40
    invoke-static {v2, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v6, "responseArg"

    .line 44
    .line 45
    invoke-static {v3, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iget-object v4, v4, Lu3/i;->a:LQ2/b;

    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    iget-object v6, v4, LQ2/b;->m:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v6, Lu3/c;

    .line 56
    .line 57
    invoke-virtual {v6, v0}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-nez v6, :cond_0

    .line 62
    .line 63
    const-string v0, "Callback to `WebViewClient.onReceivedHttpError` failed because native instance was not in the instance manager."

    .line 64
    .line 65
    const-string v1, ""

    .line 66
    .line 67
    const-string v2, "missing-instance-error"

    .line 68
    .line 69
    invoke-static {v2, v0, v1}, Lq/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    iget-object v6, v4, LQ2/b;->l:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v6, Lh3/f;

    .line 76
    .line 77
    invoke-virtual {v4}, LQ2/b;->b()Lh3/l;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    new-instance v7, LB2/b;

    .line 82
    .line 83
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError"

    .line 84
    .line 85
    const/4 v9, 0x0

    .line 86
    invoke-direct {v7, v6, v8, v4, v9}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 87
    .line 88
    .line 89
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    new-instance v1, Lr0/Y;

    .line 98
    .line 99
    const/16 v2, 0x19

    .line 100
    .line 101
    invoke-direct {v1, v2, v5}, Lr0/Y;-><init>(ILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v7, v0, v1}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 105
    .line 106
    .line 107
    :goto_0
    return-void

    .line 108
    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/q;->l:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v0, Lu3/N;

    .line 111
    .line 112
    iget-object v1, p0, Lio/sentry/android/core/q;->m:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v1, Landroid/webkit/WebView;

    .line 115
    .line 116
    iget-object v2, p0, Lio/sentry/android/core/q;->n:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v2, Landroid/webkit/WebResourceRequest;

    .line 119
    .line 120
    iget-object v3, p0, Lio/sentry/android/core/q;->o:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v3, Landroid/webkit/WebResourceError;

    .line 123
    .line 124
    iget-object v4, v0, Lu3/N;->a:Lu3/i;

    .line 125
    .line 126
    new-instance v5, LL2/j0;

    .line 127
    .line 128
    const/4 v6, 0x6

    .line 129
    invoke-direct {v5, v6}, LL2/j0;-><init>(I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    const-string v6, "webViewArg"

    .line 136
    .line 137
    invoke-static {v1, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const-string v6, "requestArg"

    .line 141
    .line 142
    invoke-static {v2, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    const-string v6, "errorArg"

    .line 146
    .line 147
    invoke-static {v3, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    iget-object v4, v4, Lu3/i;->a:LQ2/b;

    .line 151
    .line 152
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    iget-object v6, v4, LQ2/b;->m:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v6, Lu3/c;

    .line 158
    .line 159
    invoke-virtual {v6, v0}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    if-nez v6, :cond_1

    .line 164
    .line 165
    const-string v0, "Callback to `WebViewClient.onReceivedRequestError` failed because native instance was not in the instance manager."

    .line 166
    .line 167
    const-string v1, ""

    .line 168
    .line 169
    const-string v2, "missing-instance-error"

    .line 170
    .line 171
    invoke-static {v2, v0, v1}, Lq/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_1
    iget-object v6, v4, LQ2/b;->l:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v6, Lh3/f;

    .line 178
    .line 179
    invoke-virtual {v4}, LQ2/b;->b()Lh3/l;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    new-instance v7, LB2/b;

    .line 184
    .line 185
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError"

    .line 186
    .line 187
    const/4 v9, 0x0

    .line 188
    invoke-direct {v7, v6, v8, v4, v9}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 189
    .line 190
    .line 191
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    new-instance v1, Lu3/E;

    .line 200
    .line 201
    const/4 v2, 0x2

    .line 202
    invoke-direct {v1, v2, v5}, Lu3/E;-><init>(ILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v7, v0, v1}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 206
    .line 207
    .line 208
    :goto_1
    return-void

    .line 209
    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/core/q;->l:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v0, Lu3/N;

    .line 212
    .line 213
    iget-object v1, p0, Lio/sentry/android/core/q;->m:Ljava/lang/Object;

    .line 214
    .line 215
    check-cast v1, Landroid/webkit/WebView;

    .line 216
    .line 217
    iget-object v2, p0, Lio/sentry/android/core/q;->n:Ljava/lang/Object;

    .line 218
    .line 219
    check-cast v2, Landroid/webkit/SslErrorHandler;

    .line 220
    .line 221
    iget-object v3, p0, Lio/sentry/android/core/q;->o:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v3, Landroid/net/http/SslError;

    .line 224
    .line 225
    iget-object v4, v0, Lu3/N;->a:Lu3/i;

    .line 226
    .line 227
    new-instance v5, LL2/j0;

    .line 228
    .line 229
    const/4 v6, 0x6

    .line 230
    invoke-direct {v5, v6}, LL2/j0;-><init>(I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    const-string v6, "viewArg"

    .line 237
    .line 238
    invoke-static {v1, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    const-string v6, "handlerArg"

    .line 242
    .line 243
    invoke-static {v2, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    const-string v6, "errorArg"

    .line 247
    .line 248
    invoke-static {v3, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    iget-object v4, v4, Lu3/i;->a:LQ2/b;

    .line 252
    .line 253
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    .line 255
    .line 256
    iget-object v6, v4, LQ2/b;->m:Ljava/lang/Object;

    .line 257
    .line 258
    check-cast v6, Lu3/c;

    .line 259
    .line 260
    invoke-virtual {v6, v0}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v6

    .line 264
    if-nez v6, :cond_2

    .line 265
    .line 266
    const-string v0, "Callback to `WebViewClient.onReceivedSslError` failed because native instance was not in the instance manager."

    .line 267
    .line 268
    const-string v1, ""

    .line 269
    .line 270
    const-string v2, "missing-instance-error"

    .line 271
    .line 272
    invoke-static {v2, v0, v1}, Lq/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    goto :goto_2

    .line 276
    :cond_2
    iget-object v6, v4, LQ2/b;->l:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast v6, Lh3/f;

    .line 279
    .line 280
    invoke-virtual {v4}, LQ2/b;->b()Lh3/l;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    new-instance v7, LB2/b;

    .line 285
    .line 286
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError"

    .line 287
    .line 288
    const/4 v9, 0x0

    .line 289
    invoke-direct {v7, v6, v8, v4, v9}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 290
    .line 291
    .line 292
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    new-instance v1, Lu3/E;

    .line 301
    .line 302
    const/4 v2, 0x6

    .line 303
    invoke-direct {v1, v2, v5}, Lu3/E;-><init>(ILjava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v7, v0, v1}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 307
    .line 308
    .line 309
    :goto_2
    return-void

    .line 310
    :pswitch_2
    iget-object v0, p0, Lio/sentry/android/core/q;->l:Ljava/lang/Object;

    .line 311
    .line 312
    check-cast v0, Lu3/N;

    .line 313
    .line 314
    iget-object v1, p0, Lio/sentry/android/core/q;->m:Ljava/lang/Object;

    .line 315
    .line 316
    check-cast v1, Landroid/webkit/WebView;

    .line 317
    .line 318
    iget-object v2, p0, Lio/sentry/android/core/q;->n:Ljava/lang/Object;

    .line 319
    .line 320
    check-cast v2, Landroid/os/Message;

    .line 321
    .line 322
    iget-object v3, p0, Lio/sentry/android/core/q;->o:Ljava/lang/Object;

    .line 323
    .line 324
    check-cast v3, Landroid/os/Message;

    .line 325
    .line 326
    iget-object v4, v0, Lu3/N;->a:Lu3/i;

    .line 327
    .line 328
    new-instance v5, LL2/j0;

    .line 329
    .line 330
    const/4 v6, 0x6

    .line 331
    invoke-direct {v5, v6}, LL2/j0;-><init>(I)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 335
    .line 336
    .line 337
    const-string v6, "viewArg"

    .line 338
    .line 339
    invoke-static {v1, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    const-string v6, "dontResendArg"

    .line 343
    .line 344
    invoke-static {v2, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    const-string v6, "resendArg"

    .line 348
    .line 349
    invoke-static {v3, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    iget-object v4, v4, Lu3/i;->a:LQ2/b;

    .line 353
    .line 354
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 355
    .line 356
    .line 357
    iget-object v6, v4, LQ2/b;->m:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast v6, Lu3/c;

    .line 360
    .line 361
    invoke-virtual {v6, v0}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v6

    .line 365
    if-nez v6, :cond_3

    .line 366
    .line 367
    const-string v0, "Callback to `WebViewClient.onFormResubmission` failed because native instance was not in the instance manager."

    .line 368
    .line 369
    const-string v1, ""

    .line 370
    .line 371
    const-string v2, "missing-instance-error"

    .line 372
    .line 373
    invoke-static {v2, v0, v1}, Lq/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    goto :goto_3

    .line 377
    :cond_3
    iget-object v6, v4, LQ2/b;->l:Ljava/lang/Object;

    .line 378
    .line 379
    check-cast v6, Lh3/f;

    .line 380
    .line 381
    invoke-virtual {v4}, LQ2/b;->b()Lh3/l;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    new-instance v7, LB2/b;

    .line 386
    .line 387
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission"

    .line 388
    .line 389
    const/4 v9, 0x0

    .line 390
    invoke-direct {v7, v6, v8, v4, v9}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 391
    .line 392
    .line 393
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    new-instance v1, Lu3/E;

    .line 402
    .line 403
    const/4 v2, 0x5

    .line 404
    invoke-direct {v1, v2, v5}, Lu3/E;-><init>(ILjava/lang/Object;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v7, v0, v1}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 408
    .line 409
    .line 410
    :goto_3
    return-void

    .line 411
    :pswitch_3
    iget-object v0, p0, Lio/sentry/android/core/q;->l:Ljava/lang/Object;

    .line 412
    .line 413
    check-cast v0, Landroid/view/View;

    .line 414
    .line 415
    iget-object v1, p0, Lio/sentry/android/core/q;->m:Ljava/lang/Object;

    .line 416
    .line 417
    check-cast v1, Landroid/graphics/Canvas;

    .line 418
    .line 419
    iget-object v2, p0, Lio/sentry/android/core/q;->n:Ljava/lang/Object;

    .line 420
    .line 421
    check-cast v2, Lio/sentry/ILogger;

    .line 422
    .line 423
    iget-object v3, p0, Lio/sentry/android/core/q;->o:Ljava/lang/Object;

    .line 424
    .line 425
    check-cast v3, Ljava/util/concurrent/CountDownLatch;

    .line 426
    .line 427
    invoke-static {v0, v1, v2, v3}, Lio/sentry/android/core/internal/util/ScreenshotUtils;->a(Landroid/view/View;Landroid/graphics/Canvas;Lio/sentry/ILogger;Ljava/util/concurrent/CountDownLatch;)V

    .line 428
    .line 429
    .line 430
    return-void

    .line 431
    :pswitch_4
    iget-object v0, p0, Lio/sentry/android/core/q;->l:Ljava/lang/Object;

    .line 432
    .line 433
    check-cast v0, Landroid/view/Window;

    .line 434
    .line 435
    iget-object v1, p0, Lio/sentry/android/core/q;->m:Ljava/lang/Object;

    .line 436
    .line 437
    check-cast v1, Landroid/view/Window$Callback;

    .line 438
    .line 439
    iget-object v2, p0, Lio/sentry/android/core/q;->n:Ljava/lang/Object;

    .line 440
    .line 441
    check-cast v2, Ljava/lang/Runnable;

    .line 442
    .line 443
    iget-object v3, p0, Lio/sentry/android/core/q;->o:Ljava/lang/Object;

    .line 444
    .line 445
    check-cast v3, Lio/sentry/android/core/BuildInfoProvider;

    .line 446
    .line 447
    invoke-static {v0, v1, v2, v3}, Lio/sentry/android/core/internal/util/FirstDrawDoneListener;->b(Landroid/view/Window;Landroid/view/Window$Callback;Ljava/lang/Runnable;Lio/sentry/android/core/BuildInfoProvider;)V

    .line 448
    .line 449
    .line 450
    return-void

    .line 451
    :pswitch_5
    iget-object v0, p0, Lio/sentry/android/core/q;->l:Ljava/lang/Object;

    .line 452
    .line 453
    check-cast v0, Lio/sentry/android/core/ScreenshotEventProcessor;

    .line 454
    .line 455
    iget-object v1, p0, Lio/sentry/android/core/q;->m:Ljava/lang/Object;

    .line 456
    .line 457
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 458
    .line 459
    iget-object v2, p0, Lio/sentry/android/core/q;->n:Ljava/lang/Object;

    .line 460
    .line 461
    check-cast v2, Landroid/app/Activity;

    .line 462
    .line 463
    iget-object v3, p0, Lio/sentry/android/core/q;->o:Ljava/lang/Object;

    .line 464
    .line 465
    check-cast v3, Ljava/util/concurrent/CountDownLatch;

    .line 466
    .line 467
    invoke-static {v0, v1, v2, v3}, Lio/sentry/android/core/ScreenshotEventProcessor;->b(Lio/sentry/android/core/ScreenshotEventProcessor;Ljava/util/concurrent/atomic/AtomicReference;Landroid/app/Activity;Ljava/util/concurrent/CountDownLatch;)V

    .line 468
    .line 469
    .line 470
    return-void

    .line 471
    :pswitch_6
    iget-object v0, p0, Lio/sentry/android/core/q;->l:Ljava/lang/Object;

    .line 472
    .line 473
    check-cast v0, Lio/sentry/android/core/EnvelopeFileObserverIntegration;

    .line 474
    .line 475
    iget-object v1, p0, Lio/sentry/android/core/q;->m:Ljava/lang/Object;

    .line 476
    .line 477
    check-cast v1, Lio/sentry/IScopes;

    .line 478
    .line 479
    iget-object v2, p0, Lio/sentry/android/core/q;->n:Ljava/lang/Object;

    .line 480
    .line 481
    check-cast v2, Lio/sentry/SentryOptions;

    .line 482
    .line 483
    iget-object v3, p0, Lio/sentry/android/core/q;->o:Ljava/lang/Object;

    .line 484
    .line 485
    check-cast v3, Ljava/lang/String;

    .line 486
    .line 487
    invoke-static {v0, v1, v2, v3}, Lio/sentry/android/core/EnvelopeFileObserverIntegration;->a(Lio/sentry/android/core/EnvelopeFileObserverIntegration;Lio/sentry/IScopes;Lio/sentry/SentryOptions;Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    return-void

    .line 491
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
