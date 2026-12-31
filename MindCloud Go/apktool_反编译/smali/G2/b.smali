.class public final synthetic LG2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LG2/b;->k:I

    iput-object p2, p0, LG2/b;->l:Ljava/lang/Object;

    iput-object p3, p0, LG2/b;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    .line 1
    iget v0, p0, LG2/b;->k:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lio/sentry/android/core/internal/util/SentryFrameMetricsCollector;

    .line 11
    .line 12
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lio/sentry/ILogger;

    .line 15
    .line 16
    invoke-static {v0, v1}, Lio/sentry/android/core/internal/util/SentryFrameMetricsCollector;->a(Lio/sentry/android/core/internal/util/SentryFrameMetricsCollector;Lio/sentry/ILogger;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lio/sentry/android/core/anr/AnrProfilingIntegration;

    .line 23
    .line 24
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, Lio/sentry/android/core/anr/AnrProfileManager;

    .line 27
    .line 28
    invoke-static {v0, v1}, Lio/sentry/android/core/anr/AnrProfilingIntegration;->b(Lio/sentry/android/core/anr/AnrProfilingIntegration;Lio/sentry/android/core/anr/AnrProfileManager;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_1
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Li0/b;

    .line 35
    .line 36
    iget-object v2, p0, LG2/b;->m:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v2, Landroid/net/Uri;

    .line 39
    .line 40
    iput-boolean v1, v0, Li0/b;->s:Z

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Li0/b;->f(Landroid/net/Uri;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_2
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Lh0/r;

    .line 49
    .line 50
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, Lh0/k;

    .line 53
    .line 54
    iget-object v0, v0, Lh0/r;->m:Lg3/n;

    .line 55
    .line 56
    iget-object v1, v1, Lh0/k;->w:Landroid/net/Uri;

    .line 57
    .line 58
    iget-object v0, v0, Lg3/n;->l:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lh0/l;

    .line 61
    .line 62
    iget-object v0, v0, Lh0/l;->l:Li0/c;

    .line 63
    .line 64
    iget-object v0, v0, Li0/c;->n:Ljava/util/HashMap;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Li0/b;

    .line 71
    .line 72
    invoke-virtual {v0, v2}, Li0/b;->c(Z)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :pswitch_3
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v0, LB2/b;

    .line 79
    .line 80
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v1, Landroid/media/AudioRouting;

    .line 83
    .line 84
    invoke-interface {v1}, Landroid/media/AudioRouting;->getRoutedDevice()Landroid/media/AudioDeviceInfo;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-eqz v1, :cond_0

    .line 89
    .line 90
    iget-object v2, v0, LB2/b;->n:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v2, Landroid/os/Handler;

    .line 93
    .line 94
    new-instance v3, LG2/b;

    .line 95
    .line 96
    const/16 v4, 0x18

    .line 97
    .line 98
    invoke-direct {v3, v4, v0, v1}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 102
    .line 103
    .line 104
    :cond_0
    return-void

    .line 105
    :pswitch_4
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v0, LB2/b;

    .line 108
    .line 109
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v1, Landroid/media/AudioDeviceInfo;

    .line 112
    .line 113
    iget-object v2, v0, LB2/b;->o:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v2, Ld0/u;

    .line 116
    .line 117
    if-nez v2, :cond_1

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_1
    iget-object v0, v0, LB2/b;->m:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v0, La3/b;

    .line 123
    .line 124
    iget-object v0, v0, La3/b;->l:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v0, Ld0/x;

    .line 127
    .line 128
    iget-object v0, v0, Ld0/x;->h:Ld0/d;

    .line 129
    .line 130
    if-eqz v0, :cond_3

    .line 131
    .line 132
    iget-object v2, v0, Ld0/d;->h:Landroid/media/AudioDeviceInfo;

    .line 133
    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-eqz v2, :cond_2

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_2
    iput-object v1, v0, Ld0/d;->h:Landroid/media/AudioDeviceInfo;

    .line 142
    .line 143
    iget-object v2, v0, Ld0/d;->a:Landroid/content/Context;

    .line 144
    .line 145
    iget-object v3, v0, Ld0/d;->i:LU/d;

    .line 146
    .line 147
    invoke-static {v2, v3, v1}, Ld0/b;->b(Landroid/content/Context;LU/d;Landroid/media/AudioDeviceInfo;)Ld0/b;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v0, v1}, Ld0/d;->a(Ld0/b;)V

    .line 152
    .line 153
    .line 154
    :cond_3
    :goto_0
    return-void

    .line 155
    :pswitch_5
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v0, Ld0/o;

    .line 158
    .line 159
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v1, Lb0/c;

    .line 162
    .line 163
    monitor-enter v1

    .line 164
    monitor-exit v1

    .line 165
    iget-object v0, v0, Ld0/o;->b:Lb0/z;

    .line 166
    .line 167
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 168
    .line 169
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 170
    .line 171
    iget-object v0, v0, Lb0/E;->t:Lc0/f;

    .line 172
    .line 173
    iget-object v1, v0, Lc0/f;->d:Lc0/e;

    .line 174
    .line 175
    iget-object v1, v1, Lc0/e;->e:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v1, Lr0/B;

    .line 178
    .line 179
    invoke-virtual {v0, v1}, Lc0/f;->I(Lr0/B;)Lc0/a;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    new-instance v2, Lc0/c;

    .line 184
    .line 185
    const/16 v3, 0x15

    .line 186
    .line 187
    invoke-direct {v2, v3}, Lc0/c;-><init>(I)V

    .line 188
    .line 189
    .line 190
    const/16 v3, 0x3f5

    .line 191
    .line 192
    invoke-virtual {v0, v1, v3, v2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :pswitch_6
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v0, Ld0/o;

    .line 199
    .line 200
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v1, Lb0/b;

    .line 203
    .line 204
    iget-object v0, v0, Ld0/o;->b:Lb0/z;

    .line 205
    .line 206
    sget-object v2, LX/G;->a:Ljava/lang/String;

    .line 207
    .line 208
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 209
    .line 210
    iget-object v0, v0, Lb0/E;->G:LT2/d;

    .line 211
    .line 212
    invoke-static {v0, v1}, LT2/d;->d(LT2/d;Lb0/b;)V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :pswitch_7
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast v0, Lc0/l;

    .line 219
    .line 220
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast v1, Landroid/media/metrics/PlaybackStateEvent;

    .line 223
    .line 224
    iget-object v0, v0, Lc0/l;->d:Landroid/media/metrics/PlaybackSession;

    .line 225
    .line 226
    invoke-static {v0, v1}, Lc0/j;->q(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackStateEvent;)V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :pswitch_8
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v0, Lc0/l;

    .line 233
    .line 234
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 235
    .line 236
    check-cast v1, Landroid/media/metrics/PlaybackMetrics;

    .line 237
    .line 238
    iget-object v0, v0, Lc0/l;->d:Landroid/media/metrics/PlaybackSession;

    .line 239
    .line 240
    invoke-static {v0, v1}, Lc0/j;->p(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackMetrics;)V

    .line 241
    .line 242
    .line 243
    return-void

    .line 244
    :pswitch_9
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast v0, Lc0/l;

    .line 247
    .line 248
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast v1, Landroid/media/metrics/PlaybackErrorEvent;

    .line 251
    .line 252
    iget-object v0, v0, Lc0/l;->d:Landroid/media/metrics/PlaybackSession;

    .line 253
    .line 254
    invoke-static {v0, v1}, Lc0/j;->o(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackErrorEvent;)V

    .line 255
    .line 256
    .line 257
    return-void

    .line 258
    :pswitch_a
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast v0, Lc0/l;

    .line 261
    .line 262
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 263
    .line 264
    check-cast v1, Landroid/media/metrics/NetworkEvent;

    .line 265
    .line 266
    iget-object v0, v0, Lc0/l;->d:Landroid/media/metrics/PlaybackSession;

    .line 267
    .line 268
    invoke-static {v0, v1}, Lc0/i;->t(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/NetworkEvent;)V

    .line 269
    .line 270
    .line 271
    return-void

    .line 272
    :pswitch_b
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v0, Lc0/l;

    .line 275
    .line 276
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast v1, Landroid/media/metrics/TrackChangeEvent;

    .line 279
    .line 280
    iget-object v0, v0, Lc0/l;->d:Landroid/media/metrics/PlaybackSession;

    .line 281
    .line 282
    invoke-static {v0, v1}, Lc0/j;->r(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/TrackChangeEvent;)V

    .line 283
    .line 284
    .line 285
    return-void

    .line 286
    :pswitch_c
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 287
    .line 288
    move-object v3, v0

    .line 289
    check-cast v3, Lb0/E;

    .line 290
    .line 291
    iget-object v0, p0, LG2/b;->m:Ljava/lang/Object;

    .line 292
    .line 293
    check-cast v0, Lb0/I;

    .line 294
    .line 295
    iget v4, v3, Lb0/E;->J:I

    .line 296
    .line 297
    iget v5, v0, Lb0/I;->a:I

    .line 298
    .line 299
    sub-int/2addr v4, v5

    .line 300
    iput v4, v3, Lb0/E;->J:I

    .line 301
    .line 302
    iget-boolean v5, v0, Lb0/I;->c:Z

    .line 303
    .line 304
    if-eqz v5, :cond_4

    .line 305
    .line 306
    iget v5, v0, Lb0/I;->d:I

    .line 307
    .line 308
    iput v5, v3, Lb0/E;->K:I

    .line 309
    .line 310
    iput-boolean v2, v3, Lb0/E;->L:Z

    .line 311
    .line 312
    :cond_4
    if-nez v4, :cond_10

    .line 313
    .line 314
    iget-object v4, v0, Lb0/I;->e:Ljava/lang/Object;

    .line 315
    .line 316
    check-cast v4, Lb0/e0;

    .line 317
    .line 318
    iget-object v4, v4, Lb0/e0;->a:LU/T;

    .line 319
    .line 320
    iget-object v5, v3, Lb0/E;->i0:Lb0/e0;

    .line 321
    .line 322
    iget-object v5, v5, Lb0/e0;->a:LU/T;

    .line 323
    .line 324
    invoke-virtual {v5}, LU/T;->p()Z

    .line 325
    .line 326
    .line 327
    move-result v5

    .line 328
    const/4 v6, -0x1

    .line 329
    if-nez v5, :cond_5

    .line 330
    .line 331
    invoke-virtual {v4}, LU/T;->p()Z

    .line 332
    .line 333
    .line 334
    move-result v5

    .line 335
    if-eqz v5, :cond_5

    .line 336
    .line 337
    iput v6, v3, Lb0/E;->j0:I

    .line 338
    .line 339
    const-wide/16 v7, 0x0

    .line 340
    .line 341
    iput-wide v7, v3, Lb0/E;->k0:J

    .line 342
    .line 343
    :cond_5
    invoke-virtual {v4}, LU/T;->p()Z

    .line 344
    .line 345
    .line 346
    move-result v5

    .line 347
    if-nez v5, :cond_7

    .line 348
    .line 349
    move-object v5, v4

    .line 350
    check-cast v5, Lb0/k0;

    .line 351
    .line 352
    iget-object v5, v5, Lb0/k0;->h:[LU/T;

    .line 353
    .line 354
    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v5

    .line 358
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 359
    .line 360
    .line 361
    move-result v7

    .line 362
    iget-object v8, v3, Lb0/E;->q:Ljava/util/ArrayList;

    .line 363
    .line 364
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 365
    .line 366
    .line 367
    move-result v8

    .line 368
    if-ne v7, v8, :cond_6

    .line 369
    .line 370
    move v7, v2

    .line 371
    goto :goto_1

    .line 372
    :cond_6
    move v7, v1

    .line 373
    :goto_1
    invoke-static {v7}, La/a;->u(Z)V

    .line 374
    .line 375
    .line 376
    move v7, v1

    .line 377
    :goto_2
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 378
    .line 379
    .line 380
    move-result v8

    .line 381
    if-ge v7, v8, :cond_7

    .line 382
    .line 383
    iget-object v8, v3, Lb0/E;->q:Ljava/util/ArrayList;

    .line 384
    .line 385
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v8

    .line 389
    check-cast v8, Lb0/B;

    .line 390
    .line 391
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v9

    .line 395
    check-cast v9, LU/T;

    .line 396
    .line 397
    iput-object v9, v8, Lb0/B;->b:LU/T;

    .line 398
    .line 399
    add-int/lit8 v7, v7, 0x1

    .line 400
    .line 401
    goto :goto_2

    .line 402
    :cond_7
    iget-boolean v5, v3, Lb0/E;->L:Z

    .line 403
    .line 404
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    if-eqz v5, :cond_f

    .line 410
    .line 411
    iget-object v5, v0, Lb0/I;->e:Ljava/lang/Object;

    .line 412
    .line 413
    check-cast v5, Lb0/e0;

    .line 414
    .line 415
    iget-object v5, v5, Lb0/e0;->a:LU/T;

    .line 416
    .line 417
    invoke-virtual {v5}, LU/T;->p()Z

    .line 418
    .line 419
    .line 420
    move-result v5

    .line 421
    if-eqz v5, :cond_8

    .line 422
    .line 423
    iget-object v5, v3, Lb0/E;->i0:Lb0/e0;

    .line 424
    .line 425
    iget-object v5, v5, Lb0/e0;->a:LU/T;

    .line 426
    .line 427
    invoke-virtual {v5}, LU/T;->p()Z

    .line 428
    .line 429
    .line 430
    move-result v5

    .line 431
    if-eqz v5, :cond_8

    .line 432
    .line 433
    move v5, v2

    .line 434
    goto :goto_3

    .line 435
    :cond_8
    move v5, v1

    .line 436
    :goto_3
    iget-object v9, v0, Lb0/I;->e:Ljava/lang/Object;

    .line 437
    .line 438
    check-cast v9, Lb0/e0;

    .line 439
    .line 440
    iget-object v9, v9, Lb0/e0;->b:Lr0/B;

    .line 441
    .line 442
    iget-object v10, v3, Lb0/E;->i0:Lb0/e0;

    .line 443
    .line 444
    iget-object v10, v10, Lb0/e0;->b:Lr0/B;

    .line 445
    .line 446
    invoke-virtual {v9, v10}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 447
    .line 448
    .line 449
    move-result v9

    .line 450
    iget-object v10, v0, Lb0/I;->e:Ljava/lang/Object;

    .line 451
    .line 452
    check-cast v10, Lb0/e0;

    .line 453
    .line 454
    iget-wide v10, v10, Lb0/e0;->d:J

    .line 455
    .line 456
    iget-object v12, v3, Lb0/E;->i0:Lb0/e0;

    .line 457
    .line 458
    iget-wide v12, v12, Lb0/e0;->s:J

    .line 459
    .line 460
    cmp-long v10, v10, v12

    .line 461
    .line 462
    if-nez v10, :cond_9

    .line 463
    .line 464
    move v10, v2

    .line 465
    goto :goto_4

    .line 466
    :cond_9
    move v10, v1

    .line 467
    :goto_4
    if-nez v5, :cond_a

    .line 468
    .line 469
    if-eqz v9, :cond_b

    .line 470
    .line 471
    if-nez v10, :cond_a

    .line 472
    .line 473
    goto :goto_5

    .line 474
    :cond_a
    move v2, v1

    .line 475
    :cond_b
    :goto_5
    if-eqz v2, :cond_e

    .line 476
    .line 477
    invoke-virtual {v3}, Lb0/E;->o()I

    .line 478
    .line 479
    .line 480
    move-result v6

    .line 481
    invoke-virtual {v4}, LU/T;->p()Z

    .line 482
    .line 483
    .line 484
    move-result v5

    .line 485
    if-nez v5, :cond_d

    .line 486
    .line 487
    iget-object v5, v0, Lb0/I;->e:Ljava/lang/Object;

    .line 488
    .line 489
    check-cast v5, Lb0/e0;

    .line 490
    .line 491
    iget-object v5, v5, Lb0/e0;->b:Lr0/B;

    .line 492
    .line 493
    invoke-virtual {v5}, Lr0/B;->b()Z

    .line 494
    .line 495
    .line 496
    move-result v5

    .line 497
    if-eqz v5, :cond_c

    .line 498
    .line 499
    goto :goto_6

    .line 500
    :cond_c
    iget-object v5, v0, Lb0/I;->e:Ljava/lang/Object;

    .line 501
    .line 502
    check-cast v5, Lb0/e0;

    .line 503
    .line 504
    iget-object v7, v5, Lb0/e0;->b:Lr0/B;

    .line 505
    .line 506
    iget-wide v8, v5, Lb0/e0;->d:J

    .line 507
    .line 508
    iget-object v5, v7, Lr0/B;->a:Ljava/lang/Object;

    .line 509
    .line 510
    iget-object v7, v3, Lb0/E;->p:LU/Q;

    .line 511
    .line 512
    invoke-virtual {v4, v5, v7}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 513
    .line 514
    .line 515
    iget-wide v4, v7, LU/Q;->e:J

    .line 516
    .line 517
    add-long/2addr v8, v4

    .line 518
    move-wide v7, v8

    .line 519
    goto :goto_7

    .line 520
    :cond_d
    :goto_6
    iget-object v4, v0, Lb0/I;->e:Ljava/lang/Object;

    .line 521
    .line 522
    check-cast v4, Lb0/e0;

    .line 523
    .line 524
    iget-wide v4, v4, Lb0/e0;->d:J

    .line 525
    .line 526
    move-wide v7, v4

    .line 527
    :cond_e
    :goto_7
    move v10, v6

    .line 528
    move-wide v8, v7

    .line 529
    move v6, v2

    .line 530
    goto :goto_8

    .line 531
    :cond_f
    move v10, v6

    .line 532
    move-wide v8, v7

    .line 533
    move v6, v1

    .line 534
    :goto_8
    iput-boolean v1, v3, Lb0/E;->L:Z

    .line 535
    .line 536
    iget-object v0, v0, Lb0/I;->e:Ljava/lang/Object;

    .line 537
    .line 538
    move-object v4, v0

    .line 539
    check-cast v4, Lb0/e0;

    .line 540
    .line 541
    const/4 v5, 0x1

    .line 542
    iget v7, v3, Lb0/E;->K:I

    .line 543
    .line 544
    invoke-virtual/range {v3 .. v10}, Lb0/E;->L(Lb0/e0;IZIJI)V

    .line 545
    .line 546
    .line 547
    :cond_10
    return-void

    .line 548
    :pswitch_d
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 549
    .line 550
    move-object v1, v0

    .line 551
    check-cast v1, LT2/d;

    .line 552
    .line 553
    iget-object v0, p0, LG2/b;->m:Ljava/lang/Object;

    .line 554
    .line 555
    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 556
    .line 557
    monitor-enter v1

    .line 558
    :try_start_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 559
    .line 560
    .line 561
    move-result v0

    .line 562
    if-eqz v0, :cond_11

    .line 563
    .line 564
    iget-object v0, v1, LT2/d;->l:Ljava/lang/Object;

    .line 565
    .line 566
    check-cast v0, Landroid/net/wifi/WifiManager$WifiLock;

    .line 567
    .line 568
    if-eqz v0, :cond_11

    .line 569
    .line 570
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 571
    .line 572
    .line 573
    goto :goto_9

    .line 574
    :catchall_0
    move-exception v0

    .line 575
    goto :goto_a

    .line 576
    :cond_11
    :goto_9
    monitor-exit v1

    .line 577
    return-void

    .line 578
    :goto_a
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 579
    throw v0

    .line 580
    :pswitch_e
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 581
    .line 582
    check-cast v0, LR1/c;

    .line 583
    .line 584
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 585
    .line 586
    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 587
    .line 588
    iget-object v0, v0, LR1/c;->d:Ljava/lang/Object;

    .line 589
    .line 590
    check-cast v0, LT2/d;

    .line 591
    .line 592
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 593
    .line 594
    .line 595
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 596
    .line 597
    .line 598
    move-result v2

    .line 599
    if-eqz v2, :cond_12

    .line 600
    .line 601
    new-instance v2, Ljava/lang/Thread;

    .line 602
    .line 603
    new-instance v3, LG2/b;

    .line 604
    .line 605
    const/16 v4, 0xf

    .line 606
    .line 607
    invoke-direct {v3, v4, v0, v1}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 608
    .line 609
    .line 610
    const-string v0, "ExoPlayer:WifiLockManager"

    .line 611
    .line 612
    invoke-direct {v2, v3, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 613
    .line 614
    .line 615
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 616
    .line 617
    .line 618
    :cond_12
    return-void

    .line 619
    :pswitch_f
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 620
    .line 621
    move-object v1, v0

    .line 622
    check-cast v1, LT2/d;

    .line 623
    .line 624
    iget-object v0, p0, LG2/b;->m:Ljava/lang/Object;

    .line 625
    .line 626
    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 627
    .line 628
    monitor-enter v1

    .line 629
    :try_start_2
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 630
    .line 631
    .line 632
    move-result v0

    .line 633
    if-eqz v0, :cond_13

    .line 634
    .line 635
    iget-object v0, v1, LT2/d;->l:Ljava/lang/Object;

    .line 636
    .line 637
    check-cast v0, Landroid/os/PowerManager$WakeLock;

    .line 638
    .line 639
    if-eqz v0, :cond_13

    .line 640
    .line 641
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 642
    .line 643
    .line 644
    goto :goto_b

    .line 645
    :catchall_1
    move-exception v0

    .line 646
    goto :goto_c

    .line 647
    :cond_13
    :goto_b
    monitor-exit v1

    .line 648
    return-void

    .line 649
    :goto_c
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 650
    throw v0

    .line 651
    :pswitch_10
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 652
    .line 653
    check-cast v0, LR1/c;

    .line 654
    .line 655
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 656
    .line 657
    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 658
    .line 659
    iget-object v0, v0, LR1/c;->d:Ljava/lang/Object;

    .line 660
    .line 661
    check-cast v0, LT2/d;

    .line 662
    .line 663
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 664
    .line 665
    .line 666
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 667
    .line 668
    .line 669
    move-result v2

    .line 670
    if-eqz v2, :cond_14

    .line 671
    .line 672
    new-instance v2, Ljava/lang/Thread;

    .line 673
    .line 674
    new-instance v3, LG2/b;

    .line 675
    .line 676
    const/16 v4, 0xd

    .line 677
    .line 678
    invoke-direct {v3, v4, v0, v1}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 679
    .line 680
    .line 681
    const-string v0, "ExoPlayer:WakeLockManager"

    .line 682
    .line 683
    invoke-direct {v2, v3, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 684
    .line 685
    .line 686
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 687
    .line 688
    .line 689
    :cond_14
    return-void

    .line 690
    :pswitch_11
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 691
    .line 692
    check-cast v0, LS2/d;

    .line 693
    .line 694
    iget-object v3, p0, LG2/b;->m:Ljava/lang/Object;

    .line 695
    .line 696
    check-cast v3, Landroid/content/Context;

    .line 697
    .line 698
    iget-object v0, v0, LS2/d;->b:Ljava/lang/Object;

    .line 699
    .line 700
    check-cast v0, LX/q;

    .line 701
    .line 702
    const-string v4, "connectivity"

    .line 703
    .line 704
    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 705
    .line 706
    .line 707
    move-result-object v4

    .line 708
    check-cast v4, Landroid/net/ConnectivityManager;

    .line 709
    .line 710
    const/4 v5, 0x5

    .line 711
    if-nez v4, :cond_15

    .line 712
    .line 713
    goto :goto_e

    .line 714
    :cond_15
    :try_start_4
    invoke-virtual {v4}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 715
    .line 716
    .line 717
    move-result-object v4
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_4 .. :try_end_4} :catch_0

    .line 718
    if-eqz v4, :cond_1b

    .line 719
    .line 720
    invoke-virtual {v4}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 721
    .line 722
    .line 723
    move-result v6

    .line 724
    if-nez v6, :cond_16

    .line 725
    .line 726
    goto :goto_d

    .line 727
    :cond_16
    invoke-virtual {v4}, Landroid/net/NetworkInfo;->getType()I

    .line 728
    .line 729
    .line 730
    move-result v6

    .line 731
    const/4 v7, 0x2

    .line 732
    const/16 v8, 0x9

    .line 733
    .line 734
    const/4 v9, 0x6

    .line 735
    const/4 v10, 0x4

    .line 736
    if-eqz v6, :cond_1a

    .line 737
    .line 738
    if-eq v6, v2, :cond_19

    .line 739
    .line 740
    if-eq v6, v10, :cond_1a

    .line 741
    .line 742
    if-eq v6, v5, :cond_1a

    .line 743
    .line 744
    if-eq v6, v9, :cond_18

    .line 745
    .line 746
    if-eq v6, v8, :cond_17

    .line 747
    .line 748
    const/16 v1, 0x8

    .line 749
    .line 750
    goto :goto_e

    .line 751
    :cond_17
    const/4 v1, 0x7

    .line 752
    goto :goto_e

    .line 753
    :cond_18
    :pswitch_12
    move v1, v5

    .line 754
    goto :goto_e

    .line 755
    :cond_19
    :pswitch_13
    move v1, v7

    .line 756
    goto :goto_e

    .line 757
    :cond_1a
    invoke-virtual {v4}, Landroid/net/NetworkInfo;->getSubtype()I

    .line 758
    .line 759
    .line 760
    move-result v2

    .line 761
    packed-switch v2, :pswitch_data_1

    .line 762
    .line 763
    .line 764
    :pswitch_14
    move v1, v9

    .line 765
    goto :goto_e

    .line 766
    :pswitch_15
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 767
    .line 768
    const/16 v4, 0x1d

    .line 769
    .line 770
    if-lt v2, v4, :cond_1c

    .line 771
    .line 772
    move v1, v8

    .line 773
    goto :goto_e

    .line 774
    :pswitch_16
    move v1, v10

    .line 775
    goto :goto_e

    .line 776
    :pswitch_17
    const/4 v1, 0x3

    .line 777
    goto :goto_e

    .line 778
    :cond_1b
    :goto_d
    move v1, v2

    .line 779
    :catch_0
    :cond_1c
    :goto_e
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 780
    .line 781
    const/16 v4, 0x1f

    .line 782
    .line 783
    if-lt v2, v4, :cond_1d

    .line 784
    .line 785
    if-ne v1, v5, :cond_1d

    .line 786
    .line 787
    :try_start_5
    const-string v1, "phone"

    .line 788
    .line 789
    invoke-virtual {v3, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v1

    .line 793
    check-cast v1, Landroid/telephony/TelephonyManager;

    .line 794
    .line 795
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 796
    .line 797
    .line 798
    new-instance v2, LX/o;

    .line 799
    .line 800
    invoke-direct {v2, v0}, LX/o;-><init>(LX/q;)V

    .line 801
    .line 802
    .line 803
    iget-object v3, v0, LX/q;->a:Ljava/util/concurrent/Executor;

    .line 804
    .line 805
    invoke-static {v1, v3, v2}, LE/d;->r(Landroid/telephony/TelephonyManager;Ljava/util/concurrent/Executor;LX/o;)V

    .line 806
    .line 807
    .line 808
    invoke-static {v1, v2}, LE/d;->q(Landroid/telephony/TelephonyManager;LX/o;)V
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_1

    .line 809
    .line 810
    .line 811
    goto :goto_f

    .line 812
    :catch_1
    invoke-virtual {v0, v5}, LX/q;->c(I)V

    .line 813
    .line 814
    .line 815
    goto :goto_f

    .line 816
    :cond_1d
    invoke-virtual {v0, v1}, LX/q;->c(I)V

    .line 817
    .line 818
    .line 819
    :goto_f
    return-void

    .line 820
    :pswitch_18
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 821
    .line 822
    check-cast v0, LX/q;

    .line 823
    .line 824
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 825
    .line 826
    check-cast v1, Landroid/content/Context;

    .line 827
    .line 828
    new-instance v3, Landroid/content/IntentFilter;

    .line 829
    .line 830
    invoke-direct {v3}, Landroid/content/IntentFilter;-><init>()V

    .line 831
    .line 832
    .line 833
    const-string v4, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 834
    .line 835
    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 836
    .line 837
    .line 838
    new-instance v4, LS2/d;

    .line 839
    .line 840
    invoke-direct {v4, v2, v0}, LS2/d;-><init>(ILjava/lang/Object;)V

    .line 841
    .line 842
    .line 843
    invoke-virtual {v1, v4, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 844
    .line 845
    .line 846
    return-void

    .line 847
    :pswitch_19
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 848
    .line 849
    check-cast v0, LX/c;

    .line 850
    .line 851
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 852
    .line 853
    check-cast v1, Lb0/u;

    .line 854
    .line 855
    iget-object v3, v0, LX/c;->f:Ljava/lang/Object;

    .line 856
    .line 857
    invoke-virtual {v1, v3}, Lb0/u;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 858
    .line 859
    .line 860
    move-result-object v1

    .line 861
    iput-object v1, v0, LX/c;->f:Ljava/lang/Object;

    .line 862
    .line 863
    new-instance v3, LX/b;

    .line 864
    .line 865
    invoke-direct {v3, v0, v1, v2}, LX/b;-><init>(LX/c;Ljava/lang/Object;I)V

    .line 866
    .line 867
    .line 868
    iget-object v0, v0, LX/c;->c:Ljava/lang/Object;

    .line 869
    .line 870
    check-cast v0, LX/D;

    .line 871
    .line 872
    iget-object v1, v0, LX/D;->a:Landroid/os/Handler;

    .line 873
    .line 874
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 875
    .line 876
    .line 877
    move-result-object v1

    .line 878
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 879
    .line 880
    .line 881
    move-result-object v1

    .line 882
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 883
    .line 884
    .line 885
    move-result v1

    .line 886
    if-nez v1, :cond_1e

    .line 887
    .line 888
    goto :goto_10

    .line 889
    :cond_1e
    invoke-virtual {v0, v3}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 890
    .line 891
    .line 892
    :goto_10
    return-void

    .line 893
    :pswitch_1a
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 894
    .line 895
    check-cast v0, Landroid/content/Context;

    .line 896
    .line 897
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 898
    .line 899
    check-cast v1, LX/f;

    .line 900
    .line 901
    const-string v2, "audio"

    .line 902
    .line 903
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 904
    .line 905
    .line 906
    move-result-object v0

    .line 907
    check-cast v0, Landroid/media/AudioManager;

    .line 908
    .line 909
    sput-object v0, LV/i;->a:Landroid/media/AudioManager;

    .line 910
    .line 911
    invoke-virtual {v1}, LX/f;->c()Z

    .line 912
    .line 913
    .line 914
    return-void

    .line 915
    :pswitch_1b
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 916
    .line 917
    check-cast v0, LN2/b;

    .line 918
    .line 919
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 920
    .line 921
    check-cast v1, Ljava/util/ArrayList;

    .line 922
    .line 923
    iget-object v0, v0, LN2/b;->l:Lh3/g;

    .line 924
    .line 925
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 926
    .line 927
    .line 928
    return-void

    .line 929
    :pswitch_1c
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 930
    .line 931
    check-cast v0, LM2/f;

    .line 932
    .line 933
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 934
    .line 935
    check-cast v1, Ljava/lang/String;

    .line 936
    .line 937
    sget-object v2, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 938
    .line 939
    invoke-virtual {v0, v1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 940
    .line 941
    .line 942
    return-void

    .line 943
    :pswitch_1d
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 944
    .line 945
    check-cast v0, LC1/i;

    .line 946
    .line 947
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 948
    .line 949
    check-cast v1, Ljava/lang/Exception;

    .line 950
    .line 951
    iget-object v0, v0, LC1/i;->l:Ljava/lang/Object;

    .line 952
    .line 953
    check-cast v0, Lh3/g;

    .line 954
    .line 955
    if-eqz v0, :cond_1f

    .line 956
    .line 957
    const-string v2, "-1"

    .line 958
    .line 959
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 960
    .line 961
    .line 962
    move-result-object v3

    .line 963
    invoke-virtual {v0, v2, v3, v1}, Lh3/g;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 964
    .line 965
    .line 966
    :cond_1f
    return-void

    .line 967
    :pswitch_1e
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 968
    .line 969
    check-cast v0, LC1/i;

    .line 970
    .line 971
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 972
    .line 973
    check-cast v1, LI2/d;

    .line 974
    .line 975
    iget-object v0, v0, LC1/i;->l:Ljava/lang/Object;

    .line 976
    .line 977
    check-cast v0, Lh3/g;

    .line 978
    .line 979
    if-eqz v0, :cond_20

    .line 980
    .line 981
    iget v1, v1, LI2/d;->k:I

    .line 982
    .line 983
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 984
    .line 985
    .line 986
    move-result-object v1

    .line 987
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 988
    .line 989
    .line 990
    :cond_20
    return-void

    .line 991
    :pswitch_1f
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 992
    .line 993
    check-cast v0, LT2/d;

    .line 994
    .line 995
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 996
    .line 997
    check-cast v1, [B

    .line 998
    .line 999
    iget-object v0, v0, LT2/d;->l:Ljava/lang/Object;

    .line 1000
    .line 1001
    check-cast v0, Lh3/g;

    .line 1002
    .line 1003
    if-eqz v0, :cond_21

    .line 1004
    .line 1005
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 1006
    .line 1007
    .line 1008
    :cond_21
    return-void

    .line 1009
    :pswitch_20
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 1010
    .line 1011
    check-cast v0, LT2/d;

    .line 1012
    .line 1013
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 1014
    .line 1015
    check-cast v1, Ljava/lang/Exception;

    .line 1016
    .line 1017
    iget-object v0, v0, LT2/d;->l:Ljava/lang/Object;

    .line 1018
    .line 1019
    check-cast v0, Lh3/g;

    .line 1020
    .line 1021
    if-eqz v0, :cond_22

    .line 1022
    .line 1023
    const-string v2, "-1"

    .line 1024
    .line 1025
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v3

    .line 1029
    invoke-virtual {v0, v2, v3, v1}, Lh3/g;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1030
    .line 1031
    .line 1032
    :cond_22
    return-void

    .line 1033
    :pswitch_21
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 1034
    .line 1035
    move-object v3, v0

    .line 1036
    check-cast v3, LJ2/f;

    .line 1037
    .line 1038
    iget-object v0, p0, LG2/b;->m:Ljava/lang/Object;

    .line 1039
    .line 1040
    move-object v4, v0

    .line 1041
    check-cast v4, Ljava/util/concurrent/CountDownLatch;

    .line 1042
    .line 1043
    const/4 v5, 0x0

    .line 1044
    :try_start_6
    iget-object v0, v3, LJ2/f;->a:LI2/c;

    .line 1045
    .line 1046
    invoke-static {v0, v3}, La/a;->D(LI2/c;LJ2/f;)Lw3/c;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v0

    .line 1050
    iget-object v6, v0, Lw3/c;->k:Ljava/lang/Object;

    .line 1051
    .line 1052
    check-cast v6, LG2/a;

    .line 1053
    .line 1054
    iget-object v0, v0, Lw3/c;->l:Ljava/lang/Object;

    .line 1055
    .line 1056
    check-cast v0, Landroid/media/MediaFormat;

    .line 1057
    .line 1058
    new-instance v7, LJ2/e;

    .line 1059
    .line 1060
    iget-object v8, v3, LJ2/f;->a:LI2/c;

    .line 1061
    .line 1062
    invoke-direct {v7, v8, v0}, LJ2/e;-><init>(LI2/c;Landroid/media/MediaFormat;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 1063
    .line 1064
    .line 1065
    :try_start_7
    iget-object v0, v7, LJ2/e;->l:Landroid/media/AudioRecord;

    .line 1066
    .line 1067
    invoke-virtual {v0}, Landroid/media/AudioRecord;->startRecording()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 1068
    .line 1069
    .line 1070
    :try_start_8
    invoke-interface {v6}, LG2/a;->c()V

    .line 1071
    .line 1072
    .line 1073
    iput-object v7, v3, LJ2/f;->h:LJ2/e;

    .line 1074
    .line 1075
    invoke-virtual {v3}, LJ2/f;->b()V

    .line 1076
    .line 1077
    .line 1078
    invoke-virtual {v4}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 1079
    .line 1080
    .line 1081
    :goto_11
    invoke-virtual {v3}, LJ2/f;->a()Z

    .line 1082
    .line 1083
    .line 1084
    move-result v0

    .line 1085
    if-eqz v0, :cond_26

    .line 1086
    .line 1087
    iget-object v0, v3, LJ2/f;->g:Ljava/lang/Thread;

    .line 1088
    .line 1089
    if-eqz v0, :cond_23

    .line 1090
    .line 1091
    iget-object v0, v3, LJ2/f;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 1092
    .line 1093
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 1094
    .line 1095
    .line 1096
    move-result v0

    .line 1097
    if-eqz v0, :cond_23

    .line 1098
    .line 1099
    move v0, v2

    .line 1100
    goto :goto_12

    .line 1101
    :cond_23
    move v0, v1

    .line 1102
    :goto_12
    if-eqz v0, :cond_24

    .line 1103
    .line 1104
    iget-object v0, v3, LJ2/f;->b:LJ2/b;

    .line 1105
    .line 1106
    iget-object v0, v0, LJ2/b;->a:LC1/i;

    .line 1107
    .line 1108
    sget-object v8, LI2/d;->l:LI2/d;

    .line 1109
    .line 1110
    invoke-virtual {v0, v8}, LC1/i;->Z(LI2/d;)V

    .line 1111
    .line 1112
    .line 1113
    iget-object v0, v3, LJ2/f;->e:Ljava/util/concurrent/Semaphore;

    .line 1114
    .line 1115
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->acquire()V

    .line 1116
    .line 1117
    .line 1118
    goto :goto_11

    .line 1119
    :catchall_2
    move-exception v0

    .line 1120
    goto :goto_18

    .line 1121
    :catch_2
    move-exception v0

    .line 1122
    goto :goto_16

    .line 1123
    :cond_24
    invoke-virtual {v7}, LJ2/e;->a()[B

    .line 1124
    .line 1125
    .line 1126
    move-result-object v0

    .line 1127
    array-length v8, v0

    .line 1128
    if-nez v8, :cond_25

    .line 1129
    .line 1130
    goto :goto_11

    .line 1131
    :cond_25
    invoke-interface {v6, v0}, LG2/a;->b([B)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 1132
    .line 1133
    .line 1134
    goto :goto_11

    .line 1135
    :cond_26
    :goto_13
    invoke-virtual {v4}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 1136
    .line 1137
    .line 1138
    iput-object v5, v3, LJ2/f;->h:LJ2/e;

    .line 1139
    .line 1140
    invoke-virtual {v3, v7, v6}, LJ2/f;->c(LJ2/e;LG2/a;)V

    .line 1141
    .line 1142
    .line 1143
    goto :goto_17

    .line 1144
    :catchall_3
    move-exception v0

    .line 1145
    goto :goto_14

    .line 1146
    :catch_3
    move-exception v0

    .line 1147
    goto :goto_15

    .line 1148
    :goto_14
    move-object v6, v5

    .line 1149
    goto :goto_18

    .line 1150
    :goto_15
    move-object v6, v5

    .line 1151
    goto :goto_16

    .line 1152
    :catchall_4
    move-exception v0

    .line 1153
    move-object v6, v5

    .line 1154
    move-object v7, v6

    .line 1155
    goto :goto_18

    .line 1156
    :catch_4
    move-exception v0

    .line 1157
    move-object v6, v5

    .line 1158
    move-object v7, v6

    .line 1159
    :goto_16
    :try_start_9
    iget-object v1, v3, LJ2/f;->b:LJ2/b;

    .line 1160
    .line 1161
    invoke-virtual {v1, v0}, LJ2/b;->a(Ljava/lang/Exception;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 1162
    .line 1163
    .line 1164
    goto :goto_13

    .line 1165
    :goto_17
    return-void

    .line 1166
    :goto_18
    invoke-virtual {v4}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 1167
    .line 1168
    .line 1169
    iput-object v5, v3, LJ2/f;->h:LJ2/e;

    .line 1170
    .line 1171
    invoke-virtual {v3, v7, v6}, LJ2/f;->c(LJ2/e;LG2/a;)V

    .line 1172
    .line 1173
    .line 1174
    throw v0

    .line 1175
    :pswitch_22
    iget-object v0, p0, LG2/b;->l:Ljava/lang/Object;

    .line 1176
    .line 1177
    check-cast v0, LG2/f;

    .line 1178
    .line 1179
    iget-object v1, p0, LG2/b;->m:Ljava/lang/Object;

    .line 1180
    .line 1181
    check-cast v1, LG2/e;

    .line 1182
    .line 1183
    iget-object v2, v0, LG2/f;->s:Ljava/util/LinkedList;

    .line 1184
    .line 1185
    invoke-virtual {v2, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 1186
    .line 1187
    .line 1188
    iget v1, v0, LG2/f;->v:I

    .line 1189
    .line 1190
    if-ltz v1, :cond_27

    .line 1191
    .line 1192
    invoke-virtual {v0}, LG2/f;->e()V

    .line 1193
    .line 1194
    .line 1195
    :cond_27
    return-void

    .line 1196
    nop

    .line 1197
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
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

    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_17
        :pswitch_17
        :pswitch_16
        :pswitch_16
        :pswitch_16
        :pswitch_16
        :pswitch_16
        :pswitch_16
        :pswitch_16
        :pswitch_16
        :pswitch_16
        :pswitch_16
        :pswitch_12
        :pswitch_16
        :pswitch_16
        :pswitch_14
        :pswitch_16
        :pswitch_13
        :pswitch_14
        :pswitch_15
    .end packed-switch
.end method
