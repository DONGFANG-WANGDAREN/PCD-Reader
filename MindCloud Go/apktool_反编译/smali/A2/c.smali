.class public final synthetic LA2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LA2/c;->k:I

    iput-object p1, p0, LA2/c;->l:Ljava/lang/Object;

    iput-object p2, p0, LA2/c;->m:Ljava/lang/Object;

    iput-object p3, p0, LA2/c;->n:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;I)V
    .locals 0

    .line 2
    iput p4, p0, LA2/c;->k:I

    iput-object p1, p0, LA2/c;->l:Ljava/lang/Object;

    iput-object p2, p0, LA2/c;->n:Ljava/lang/Object;

    iput-object p3, p0, LA2/c;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, LA2/c;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lu3/N;

    .line 9
    .line 10
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroid/webkit/WebView;

    .line 13
    .line 14
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Landroid/webkit/WebResourceRequest;

    .line 17
    .line 18
    iget-object v3, v0, Lu3/N;->a:Lu3/i;

    .line 19
    .line 20
    new-instance v4, LL2/j0;

    .line 21
    .line 22
    const/4 v5, 0x6

    .line 23
    invoke-direct {v4, v5}, LL2/j0;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    const-string v5, "webViewArg"

    .line 30
    .line 31
    invoke-static {v1, v5}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v5, "requestArg"

    .line 35
    .line 36
    invoke-static {v2, v5}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v3, v3, Lu3/i;->a:LQ2/b;

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    iget-object v5, v3, LQ2/b;->m:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v5, Lu3/c;

    .line 47
    .line 48
    invoke-virtual {v5, v0}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-nez v5, :cond_0

    .line 53
    .line 54
    const-string v0, "missing-instance-error"

    .line 55
    .line 56
    const-string v1, "Callback to `WebViewClient.requestLoading` failed because native instance was not in the instance manager."

    .line 57
    .line 58
    const-string v2, ""

    .line 59
    .line 60
    invoke-static {v0, v1, v2}, Lq/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    iget-object v5, v3, LQ2/b;->l:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v5, Lh3/f;

    .line 67
    .line 68
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    const-string v6, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading"

    .line 73
    .line 74
    new-instance v7, LB2/b;

    .line 75
    .line 76
    const/4 v8, 0x0

    .line 77
    invoke-direct {v7, v5, v6, v3, v8}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 78
    .line 79
    .line 80
    filled-new-array {v0, v1, v2}, [Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    new-instance v1, Lu3/E;

    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    invoke-direct {v1, v2, v4}, Lu3/E;-><init>(ILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v7, v0, v1}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 95
    .line 96
    .line 97
    :goto_0
    return-void

    .line 98
    :pswitch_0
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v0, Lu3/N;

    .line 101
    .line 102
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v1, Landroid/webkit/WebView;

    .line 105
    .line 106
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v2, Landroid/webkit/ClientCertRequest;

    .line 109
    .line 110
    iget-object v3, v0, Lu3/N;->a:Lu3/i;

    .line 111
    .line 112
    new-instance v4, LL2/j0;

    .line 113
    .line 114
    const/4 v5, 0x6

    .line 115
    invoke-direct {v4, v5}, LL2/j0;-><init>(I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    const-string v5, "viewArg"

    .line 122
    .line 123
    invoke-static {v1, v5}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    const-string v5, "requestArg"

    .line 127
    .line 128
    invoke-static {v2, v5}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    iget-object v3, v3, Lu3/i;->a:LQ2/b;

    .line 132
    .line 133
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    iget-object v5, v3, LQ2/b;->m:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v5, Lu3/c;

    .line 139
    .line 140
    invoke-virtual {v5, v0}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    if-nez v5, :cond_1

    .line 145
    .line 146
    const-string v0, "missing-instance-error"

    .line 147
    .line 148
    const-string v1, "Callback to `WebViewClient.onReceivedClientCertRequest` failed because native instance was not in the instance manager."

    .line 149
    .line 150
    const-string v2, ""

    .line 151
    .line 152
    invoke-static {v0, v1, v2}, Lq/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_1
    iget-object v5, v3, LQ2/b;->l:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast v5, Lh3/f;

    .line 159
    .line 160
    invoke-virtual {v3}, LQ2/b;->b()Lh3/l;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    const-string v6, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest"

    .line 165
    .line 166
    new-instance v7, LB2/b;

    .line 167
    .line 168
    const/4 v8, 0x0

    .line 169
    invoke-direct {v7, v5, v6, v3, v8}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 170
    .line 171
    .line 172
    filled-new-array {v0, v1, v2}, [Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    new-instance v1, Lr0/Y;

    .line 181
    .line 182
    const/16 v2, 0x1d

    .line 183
    .line 184
    invoke-direct {v1, v2, v4}, Lr0/Y;-><init>(ILjava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v7, v0, v1}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 188
    .line 189
    .line 190
    :goto_1
    return-void

    .line 191
    :pswitch_1
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast v0, Ln0/f;

    .line 194
    .line 195
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v1, Ljava/lang/String;

    .line 198
    .line 199
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast v2, Ln0/e;

    .line 202
    .line 203
    iget-object v0, v0, Ln0/f;->m:Lio/sentry/util/b;

    .line 204
    .line 205
    iget-object v0, v0, Lio/sentry/util/b;->l:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, Ln0/q;

    .line 208
    .line 209
    iget-object v3, v0, Ln0/q;->d:Ln0/s;

    .line 210
    .line 211
    iput-object v1, v0, Ln0/q;->c:Ljava/lang/String;

    .line 212
    .line 213
    invoke-interface {v2}, Ln0/e;->C()Ln0/H;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    if-eqz v0, :cond_2

    .line 218
    .line 219
    iget-object v1, v3, Ln0/s;->n:Ln0/m;

    .line 220
    .line 221
    invoke-interface {v2}, Ln0/e;->i()I

    .line 222
    .line 223
    .line 224
    move-result v2

    .line 225
    iget-object v1, v1, Ln0/m;->s:Ln0/z;

    .line 226
    .line 227
    iget-object v1, v1, Ln0/z;->m:Ljava/util/Map;

    .line 228
    .line 229
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    const/4 v0, 0x1

    .line 237
    iput-boolean v0, v3, Ln0/s;->F:Z

    .line 238
    .line 239
    :cond_2
    invoke-virtual {v3}, Ln0/s;->g()V

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :pswitch_2
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 244
    .line 245
    check-cast v0, Lio/sentry/cache/PersistingScopeObserver;

    .line 246
    .line 247
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 248
    .line 249
    check-cast v1, Lio/sentry/SpanContext;

    .line 250
    .line 251
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v2, Lio/sentry/IScope;

    .line 254
    .line 255
    invoke-static {v0, v1, v2}, Lio/sentry/cache/PersistingScopeObserver;->b(Lio/sentry/cache/PersistingScopeObserver;Lio/sentry/SpanContext;Lio/sentry/IScope;)V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :pswitch_3
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 260
    .line 261
    check-cast v0, Lio/sentry/android/replay/util/PersistableLinkedList;

    .line 262
    .line 263
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 264
    .line 265
    check-cast v1, Lio/sentry/ReplayRecording;

    .line 266
    .line 267
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 268
    .line 269
    check-cast v2, Lio/sentry/android/replay/ReplayCache;

    .line 270
    .line 271
    invoke-static {v0, v1, v2}, Lio/sentry/android/replay/util/PersistableLinkedList;->a(Lio/sentry/android/replay/util/PersistableLinkedList;Lio/sentry/ReplayRecording;Lio/sentry/android/replay/ReplayCache;)V

    .line 272
    .line 273
    .line 274
    return-void

    .line 275
    :pswitch_4
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 276
    .line 277
    check-cast v0, Ljava/lang/Runnable;

    .line 278
    .line 279
    iget-object v1, p0, LA2/c;->n:Ljava/lang/Object;

    .line 280
    .line 281
    check-cast v1, Lio/sentry/SentryOptions;

    .line 282
    .line 283
    iget-object v2, p0, LA2/c;->m:Ljava/lang/Object;

    .line 284
    .line 285
    check-cast v2, Ljava/lang/String;

    .line 286
    .line 287
    invoke-static {v0, v1, v2}, Lio/sentry/android/replay/util/ExecutorsKt;->a(Ljava/lang/Runnable;Lio/sentry/SentryOptions;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    return-void

    .line 291
    :pswitch_5
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 292
    .line 293
    check-cast v0, Lio/sentry/android/replay/screenshot/PixelCopyStrategy;

    .line 294
    .line 295
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 296
    .line 297
    check-cast v1, Landroid/view/View;

    .line 298
    .line 299
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 300
    .line 301
    check-cast v2, Ljava/util/List;

    .line 302
    .line 303
    invoke-static {v0, v1, v2}, Lio/sentry/android/replay/screenshot/PixelCopyStrategy;->c(Lio/sentry/android/replay/screenshot/PixelCopyStrategy;Landroid/view/View;Ljava/util/List;)V

    .line 304
    .line 305
    .line 306
    return-void

    .line 307
    :pswitch_6
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v0, Lio/sentry/android/replay/screenshot/PixelCopyStrategy;

    .line 310
    .line 311
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v1, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;

    .line 314
    .line 315
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 316
    .line 317
    check-cast v2, Landroid/view/View;

    .line 318
    .line 319
    invoke-static {v0, v1, v2}, Lio/sentry/android/replay/screenshot/PixelCopyStrategy;->a(Lio/sentry/android/replay/screenshot/PixelCopyStrategy;Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;Landroid/view/View;)V

    .line 320
    .line 321
    .line 322
    return-void

    .line 323
    :pswitch_7
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 324
    .line 325
    check-cast v0, Lio/sentry/android/ndk/NdkScopeObserver;

    .line 326
    .line 327
    iget-object v1, p0, LA2/c;->n:Ljava/lang/Object;

    .line 328
    .line 329
    check-cast v1, [B

    .line 330
    .line 331
    iget-object v2, p0, LA2/c;->m:Ljava/lang/Object;

    .line 332
    .line 333
    check-cast v2, Ljava/lang/String;

    .line 334
    .line 335
    invoke-static {v0, v1, v2}, Lio/sentry/android/ndk/NdkScopeObserver;->h(Lio/sentry/android/ndk/NdkScopeObserver;[BLjava/lang/String;)V

    .line 336
    .line 337
    .line 338
    return-void

    .line 339
    :pswitch_8
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 340
    .line 341
    check-cast v0, Landroid/media/AudioTrack;

    .line 342
    .line 343
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 344
    .line 345
    check-cast v1, Landroid/os/Handler;

    .line 346
    .line 347
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 348
    .line 349
    check-cast v2, LX/n;

    .line 350
    .line 351
    const/4 v3, 0x0

    .line 352
    :try_start_0
    invoke-virtual {v0}, Landroid/media/AudioTrack;->flush()V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 356
    .line 357
    .line 358
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 367
    .line 368
    .line 369
    move-result v0

    .line 370
    if-eqz v0, :cond_3

    .line 371
    .line 372
    new-instance v0, LL2/b0;

    .line 373
    .line 374
    const/16 v4, 0xe

    .line 375
    .line 376
    invoke-direct {v0, v4, v2}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 380
    .line 381
    .line 382
    :cond_3
    sget-object v0, Ld0/w;->r:Ljava/lang/Object;

    .line 383
    .line 384
    monitor-enter v0

    .line 385
    :try_start_1
    sget v1, Ld0/w;->t:I

    .line 386
    .line 387
    add-int/lit8 v1, v1, -0x1

    .line 388
    .line 389
    sput v1, Ld0/w;->t:I

    .line 390
    .line 391
    if-nez v1, :cond_4

    .line 392
    .line 393
    sget-object v1, Ld0/w;->s:Ljava/util/concurrent/ScheduledExecutorService;

    .line 394
    .line 395
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 396
    .line 397
    .line 398
    invoke-interface {v1}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 399
    .line 400
    .line 401
    sput-object v3, Ld0/w;->s:Ljava/util/concurrent/ScheduledExecutorService;

    .line 402
    .line 403
    goto :goto_2

    .line 404
    :catchall_0
    move-exception v1

    .line 405
    goto :goto_3

    .line 406
    :cond_4
    :goto_2
    monitor-exit v0

    .line 407
    return-void

    .line 408
    :goto_3
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 409
    throw v1

    .line 410
    :catchall_1
    move-exception v0

    .line 411
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 412
    .line 413
    .line 414
    move-result-object v4

    .line 415
    invoke-virtual {v4}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 416
    .line 417
    .line 418
    move-result-object v4

    .line 419
    invoke-virtual {v4}, Ljava/lang/Thread;->isAlive()Z

    .line 420
    .line 421
    .line 422
    move-result v4

    .line 423
    if-eqz v4, :cond_5

    .line 424
    .line 425
    new-instance v4, LL2/b0;

    .line 426
    .line 427
    const/16 v5, 0xe

    .line 428
    .line 429
    invoke-direct {v4, v5, v2}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v1, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 433
    .line 434
    .line 435
    :cond_5
    sget-object v1, Ld0/w;->r:Ljava/lang/Object;

    .line 436
    .line 437
    monitor-enter v1

    .line 438
    :try_start_2
    sget v2, Ld0/w;->t:I

    .line 439
    .line 440
    add-int/lit8 v2, v2, -0x1

    .line 441
    .line 442
    sput v2, Ld0/w;->t:I

    .line 443
    .line 444
    if-nez v2, :cond_6

    .line 445
    .line 446
    sget-object v2, Ld0/w;->s:Ljava/util/concurrent/ScheduledExecutorService;

    .line 447
    .line 448
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 449
    .line 450
    .line 451
    invoke-interface {v2}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 452
    .line 453
    .line 454
    sput-object v3, Ld0/w;->s:Ljava/util/concurrent/ScheduledExecutorService;

    .line 455
    .line 456
    goto :goto_4

    .line 457
    :catchall_2
    move-exception v0

    .line 458
    goto :goto_5

    .line 459
    :cond_6
    :goto_4
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 460
    throw v0

    .line 461
    :goto_5
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 462
    throw v0

    .line 463
    :pswitch_9
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 464
    .line 465
    check-cast v0, Lb0/U;

    .line 466
    .line 467
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 468
    .line 469
    check-cast v1, Lv2/F;

    .line 470
    .line 471
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 472
    .line 473
    check-cast v2, Lr0/B;

    .line 474
    .line 475
    iget-object v0, v0, Lb0/U;->c:Lc0/f;

    .line 476
    .line 477
    invoke-virtual {v1}, Lv2/F;->f()Lv2/a0;

    .line 478
    .line 479
    .line 480
    move-result-object v1

    .line 481
    iget-object v3, v0, Lc0/f;->d:Lc0/e;

    .line 482
    .line 483
    iget-object v0, v0, Lc0/f;->g:LU/N;

    .line 484
    .line 485
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 486
    .line 487
    .line 488
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 489
    .line 490
    .line 491
    invoke-static {v1}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    .line 492
    .line 493
    .line 494
    move-result-object v4

    .line 495
    iput-object v4, v3, Lc0/e;->b:Ljava/lang/Object;

    .line 496
    .line 497
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 498
    .line 499
    .line 500
    move-result v4

    .line 501
    if-nez v4, :cond_7

    .line 502
    .line 503
    const/4 v4, 0x0

    .line 504
    invoke-virtual {v1, v4}, Lv2/a0;->get(I)Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    move-result-object v1

    .line 508
    check-cast v1, Lr0/B;

    .line 509
    .line 510
    iput-object v1, v3, Lc0/e;->e:Ljava/lang/Object;

    .line 511
    .line 512
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 513
    .line 514
    .line 515
    iput-object v2, v3, Lc0/e;->f:Ljava/lang/Object;

    .line 516
    .line 517
    :cond_7
    iget-object v1, v3, Lc0/e;->d:Ljava/lang/Object;

    .line 518
    .line 519
    check-cast v1, Lr0/B;

    .line 520
    .line 521
    if-nez v1, :cond_8

    .line 522
    .line 523
    iget-object v1, v3, Lc0/e;->b:Ljava/lang/Object;

    .line 524
    .line 525
    check-cast v1, Lv2/I;

    .line 526
    .line 527
    iget-object v2, v3, Lc0/e;->e:Ljava/lang/Object;

    .line 528
    .line 529
    check-cast v2, Lr0/B;

    .line 530
    .line 531
    iget-object v4, v3, Lc0/e;->a:Ljava/lang/Object;

    .line 532
    .line 533
    check-cast v4, LU/Q;

    .line 534
    .line 535
    invoke-static {v0, v1, v2, v4}, Lc0/e;->d(LU/N;Lv2/I;Lr0/B;LU/Q;)Lr0/B;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    iput-object v1, v3, Lc0/e;->d:Ljava/lang/Object;

    .line 540
    .line 541
    :cond_8
    check-cast v0, Lb0/E;

    .line 542
    .line 543
    invoke-virtual {v0}, Lb0/E;->s()LU/T;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    invoke-virtual {v3, v0}, Lc0/e;->i(LU/T;)V

    .line 548
    .line 549
    .line 550
    return-void

    .line 551
    :pswitch_a
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 552
    .line 553
    check-cast v0, LK3/r;

    .line 554
    .line 555
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 556
    .line 557
    check-cast v1, Landroid/hardware/usb/UsbDevice;

    .line 558
    .line 559
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 560
    .line 561
    check-cast v2, Landroid/app/PendingIntent;

    .line 562
    .line 563
    invoke-static {v0, v1, v2}, Lcom/example/mindcloudgo/UsbBridge;->a(LK3/r;Landroid/hardware/usb/UsbDevice;Landroid/app/PendingIntent;)V

    .line 564
    .line 565
    .line 566
    return-void

    .line 567
    :pswitch_b
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 568
    .line 569
    check-cast v0, LO/m;

    .line 570
    .line 571
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 572
    .line 573
    check-cast v1, Ld4/a;

    .line 574
    .line 575
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 576
    .line 577
    check-cast v2, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 578
    .line 579
    :try_start_4
    iget-object v0, v0, LO/m;->k:Landroid/content/Context;

    .line 580
    .line 581
    invoke-static {v0}, La/a;->C(Landroid/content/Context;)LO/r;

    .line 582
    .line 583
    .line 584
    move-result-object v0

    .line 585
    if-eqz v0, :cond_9

    .line 586
    .line 587
    iget-object v3, v0, LO/r;->a:LO/i;

    .line 588
    .line 589
    check-cast v3, LO/q;

    .line 590
    .line 591
    iget-object v4, v3, LO/q;->n:Ljava/lang/Object;

    .line 592
    .line 593
    monitor-enter v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 594
    :try_start_5
    iput-object v2, v3, LO/q;->p:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 595
    .line 596
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 597
    :try_start_6
    iget-object v0, v0, LO/r;->a:LO/i;

    .line 598
    .line 599
    new-instance v3, LO/l;

    .line 600
    .line 601
    invoke-direct {v3, v1, v2}, LO/l;-><init>(Ld4/a;Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 602
    .line 603
    .line 604
    invoke-interface {v0, v3}, LO/i;->b(Ld4/a;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 605
    .line 606
    .line 607
    goto :goto_7

    .line 608
    :catchall_3
    move-exception v0

    .line 609
    goto :goto_6

    .line 610
    :catchall_4
    move-exception v0

    .line 611
    :try_start_7
    monitor-exit v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 612
    :try_start_8
    throw v0

    .line 613
    :cond_9
    new-instance v0, Ljava/lang/RuntimeException;

    .line 614
    .line 615
    const-string v3, "EmojiCompat font provider not available on this device."

    .line 616
    .line 617
    invoke-direct {v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 621
    :goto_6
    invoke-virtual {v1, v0}, Ld4/a;->B(Ljava/lang/Throwable;)V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v2}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    .line 625
    .line 626
    .line 627
    :goto_7
    return-void

    .line 628
    :pswitch_c
    iget-object v0, p0, LA2/c;->l:Ljava/lang/Object;

    .line 629
    .line 630
    check-cast v0, LA2/l;

    .line 631
    .line 632
    iget-object v1, p0, LA2/c;->m:Ljava/lang/Object;

    .line 633
    .line 634
    check-cast v1, Ljava/lang/String;

    .line 635
    .line 636
    iget-object v2, p0, LA2/c;->n:Ljava/lang/Object;

    .line 637
    .line 638
    check-cast v2, Ljava/util/HashMap;

    .line 639
    .line 640
    iget-object v3, v0, LA2/l;->l:Lh3/p;

    .line 641
    .line 642
    if-eqz v3, :cond_a

    .line 643
    .line 644
    const/4 v0, 0x0

    .line 645
    invoke-virtual {v3, v1, v2, v0}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 646
    .line 647
    .line 648
    goto :goto_8

    .line 649
    :cond_a
    const-string v2, "invokeMethodUIThread: tried to call method on closed channel: "

    .line 650
    .line 651
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 652
    .line 653
    .line 654
    move-result-object v1

    .line 655
    const/4 v2, 0x3

    .line 656
    invoke-virtual {v0, v2, v1}, LA2/l;->v(ILjava/lang/String;)V

    .line 657
    .line 658
    .line 659
    :goto_8
    return-void

    .line 660
    nop

    .line 661
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
