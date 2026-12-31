.class public final synthetic Lr3/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/b;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lr3/A;


# direct methods
.method public synthetic constructor <init>(Lr3/A;I)V
    .locals 0

    .line 1
    iput p2, p0, Lr3/y;->k:I

    iput-object p1, p0, Lr3/y;->l:Lr3/A;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Ld2/j;)V
    .locals 5

    .line 1
    iget v0, p0, Lr3/y;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lr3/y;->l:Lr3/A;

    .line 7
    .line 8
    :try_start_0
    check-cast p1, Lr3/w;

    .line 9
    .line 10
    invoke-virtual {p1}, Lr3/w;->c()Lr3/n;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-string v3, "Cause: "

    .line 41
    .line 42
    const-string v4, ", Stacktrace: "

    .line 43
    .line 44
    invoke-static {v3, v2, v4, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    :goto_0
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_0
    iget-object p1, p0, Lr3/y;->l:Lr3/A;

    .line 61
    .line 62
    :try_start_1
    check-cast p1, Lr3/w;

    .line 63
    .line 64
    iget-object p1, p1, Lr3/w;->e:Lb0/o;

    .line 65
    .line 66
    check-cast p1, Lb0/E;

    .line 67
    .line 68
    invoke-virtual {p1}, Lb0/E;->k()J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 80
    goto :goto_1

    .line 81
    :catchall_1
    move-exception p1

    .line 82
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const-string v3, "Cause: "

    .line 103
    .line 104
    const-string v4, ", Stacktrace: "

    .line 105
    .line 106
    invoke-static {v3, v2, v4, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    :goto_1
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :pswitch_1
    iget-object p1, p0, Lr3/y;->l:Lr3/A;

    .line 123
    .line 124
    :try_start_2
    check-cast p1, Lr3/w;

    .line 125
    .line 126
    iget-object p1, p1, Lr3/w;->e:Lb0/o;

    .line 127
    .line 128
    check-cast p1, Lb0/E;

    .line 129
    .line 130
    invoke-virtual {p1}, Lb0/E;->q()J

    .line 131
    .line 132
    .line 133
    move-result-wide v0

    .line 134
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 139
    .line 140
    .line 141
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 142
    goto :goto_2

    .line 143
    :catchall_2
    move-exception p1

    .line 144
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    const-string v3, "Cause: "

    .line 165
    .line 166
    const-string v4, ", Stacktrace: "

    .line 167
    .line 168
    invoke-static {v3, v2, v4, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    :goto_2
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :pswitch_2
    iget-object v0, p0, Lr3/y;->l:Lr3/A;

    .line 185
    .line 186
    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 187
    .line 188
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    check-cast p1, Ljava/util/List;

    .line 192
    .line 193
    const/4 v1, 0x0

    .line 194
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    const-string v1, "null cannot be cast to non-null type kotlin.Long"

    .line 199
    .line 200
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    check-cast p1, Ljava/lang/Long;

    .line 204
    .line 205
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 206
    .line 207
    .line 208
    move-result-wide v1

    .line 209
    :try_start_3
    check-cast v0, Lr3/w;

    .line 210
    .line 211
    iget-object p1, v0, Lr3/w;->e:Lb0/o;

    .line 212
    .line 213
    check-cast p1, LF0/e;

    .line 214
    .line 215
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    move-object v0, p1

    .line 219
    check-cast v0, Lb0/E;

    .line 220
    .line 221
    invoke-virtual {v0}, Lb0/E;->o()I

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    invoke-virtual {p1, v1, v2, v0}, LF0/e;->i(JI)V

    .line 226
    .line 227
    .line 228
    const/4 p1, 0x0

    .line 229
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 233
    goto :goto_3

    .line 234
    :catchall_3
    move-exception p1

    .line 235
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    const-string v3, "Cause: "

    .line 256
    .line 257
    const-string v4, ", Stacktrace: "

    .line 258
    .line 259
    invoke-static {v3, v2, v4, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    :goto_3
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    return-void

    .line 275
    :pswitch_3
    iget-object p1, p0, Lr3/y;->l:Lr3/A;

    .line 276
    .line 277
    :try_start_4
    check-cast p1, Lr3/w;

    .line 278
    .line 279
    iget-object p1, p1, Lr3/w;->e:Lb0/o;

    .line 280
    .line 281
    check-cast p1, LF0/e;

    .line 282
    .line 283
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 284
    .line 285
    .line 286
    check-cast p1, Lb0/E;

    .line 287
    .line 288
    invoke-virtual {p1}, Lb0/E;->N()V

    .line 289
    .line 290
    .line 291
    const/4 v0, 0x1

    .line 292
    const/4 v1, 0x0

    .line 293
    invoke-virtual {p1, v0, v1}, Lb0/E;->K(IZ)V

    .line 294
    .line 295
    .line 296
    const/4 p1, 0x0

    .line 297
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 298
    .line 299
    .line 300
    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 301
    goto :goto_4

    .line 302
    :catchall_4
    move-exception p1

    .line 303
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    const-string v3, "Cause: "

    .line 324
    .line 325
    const-string v4, ", Stacktrace: "

    .line 326
    .line 327
    invoke-static {v3, v2, v4, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 336
    .line 337
    .line 338
    move-result-object p1

    .line 339
    :goto_4
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    return-void

    .line 343
    :pswitch_4
    iget-object p1, p0, Lr3/y;->l:Lr3/A;

    .line 344
    .line 345
    :try_start_5
    check-cast p1, Lr3/w;

    .line 346
    .line 347
    iget-object p1, p1, Lr3/w;->e:Lb0/o;

    .line 348
    .line 349
    check-cast p1, LF0/e;

    .line 350
    .line 351
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 352
    .line 353
    .line 354
    check-cast p1, Lb0/E;

    .line 355
    .line 356
    invoke-virtual {p1}, Lb0/E;->N()V

    .line 357
    .line 358
    .line 359
    const/4 v0, 0x1

    .line 360
    invoke-virtual {p1, v0, v0}, Lb0/E;->K(IZ)V

    .line 361
    .line 362
    .line 363
    const/4 p1, 0x0

    .line 364
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 365
    .line 366
    .line 367
    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 368
    goto :goto_5

    .line 369
    :catchall_5
    move-exception p1

    .line 370
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    const-string v3, "Cause: "

    .line 391
    .line 392
    const-string v4, ", Stacktrace: "

    .line 393
    .line 394
    invoke-static {v3, v2, v4, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object p1

    .line 402
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    :goto_5
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 407
    .line 408
    .line 409
    return-void

    .line 410
    :pswitch_5
    iget-object v0, p0, Lr3/y;->l:Lr3/A;

    .line 411
    .line 412
    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 413
    .line 414
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    check-cast p1, Ljava/util/List;

    .line 418
    .line 419
    const/4 v1, 0x0

    .line 420
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object p1

    .line 424
    const-string v1, "null cannot be cast to non-null type kotlin.Double"

    .line 425
    .line 426
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    check-cast p1, Ljava/lang/Double;

    .line 430
    .line 431
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 432
    .line 433
    .line 434
    move-result-wide v1

    .line 435
    :try_start_6
    check-cast v0, Lr3/w;

    .line 436
    .line 437
    invoke-virtual {v0, v1, v2}, Lr3/w;->f(D)V

    .line 438
    .line 439
    .line 440
    const/4 p1, 0x0

    .line 441
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 442
    .line 443
    .line 444
    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 445
    goto :goto_6

    .line 446
    :catchall_6
    move-exception p1

    .line 447
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 448
    .line 449
    .line 450
    move-result-object v0

    .line 451
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 460
    .line 461
    .line 462
    move-result-object v2

    .line 463
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object p1

    .line 467
    const-string v3, "Cause: "

    .line 468
    .line 469
    const-string v4, ", Stacktrace: "

    .line 470
    .line 471
    invoke-static {v3, v2, v4, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object p1

    .line 475
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object p1

    .line 479
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 480
    .line 481
    .line 482
    move-result-object p1

    .line 483
    :goto_6
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 484
    .line 485
    .line 486
    return-void

    .line 487
    :pswitch_6
    iget-object v0, p0, Lr3/y;->l:Lr3/A;

    .line 488
    .line 489
    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 490
    .line 491
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    check-cast p1, Ljava/util/List;

    .line 495
    .line 496
    const/4 v1, 0x0

    .line 497
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object p1

    .line 501
    const-string v1, "null cannot be cast to non-null type kotlin.Double"

    .line 502
    .line 503
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    check-cast p1, Ljava/lang/Double;

    .line 507
    .line 508
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 509
    .line 510
    .line 511
    move-result-wide v1

    .line 512
    :try_start_7
    check-cast v0, Lr3/w;

    .line 513
    .line 514
    invoke-virtual {v0, v1, v2}, Lr3/w;->g(D)V

    .line 515
    .line 516
    .line 517
    const/4 p1, 0x0

    .line 518
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 519
    .line 520
    .line 521
    move-result-object p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 522
    goto :goto_7

    .line 523
    :catchall_7
    move-exception p1

    .line 524
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 525
    .line 526
    .line 527
    move-result-object v0

    .line 528
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v1

    .line 536
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 537
    .line 538
    .line 539
    move-result-object v2

    .line 540
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object p1

    .line 544
    const-string v3, "Cause: "

    .line 545
    .line 546
    const-string v4, ", Stacktrace: "

    .line 547
    .line 548
    invoke-static {v3, v2, v4, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object p1

    .line 552
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object p1

    .line 556
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 557
    .line 558
    .line 559
    move-result-object p1

    .line 560
    :goto_7
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 561
    .line 562
    .line 563
    return-void

    .line 564
    :pswitch_7
    iget-object v0, p0, Lr3/y;->l:Lr3/A;

    .line 565
    .line 566
    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 567
    .line 568
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 569
    .line 570
    .line 571
    check-cast p1, Ljava/util/List;

    .line 572
    .line 573
    const/4 v1, 0x0

    .line 574
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object p1

    .line 578
    const-string v1, "null cannot be cast to non-null type kotlin.Boolean"

    .line 579
    .line 580
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 581
    .line 582
    .line 583
    check-cast p1, Ljava/lang/Boolean;

    .line 584
    .line 585
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 586
    .line 587
    .line 588
    move-result p1

    .line 589
    :try_start_8
    check-cast v0, Lr3/w;

    .line 590
    .line 591
    invoke-virtual {v0, p1}, Lr3/w;->e(Z)V

    .line 592
    .line 593
    .line 594
    const/4 p1, 0x0

    .line 595
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 596
    .line 597
    .line 598
    move-result-object p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 599
    goto :goto_8

    .line 600
    :catchall_8
    move-exception p1

    .line 601
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 606
    .line 607
    .line 608
    move-result-object v0

    .line 609
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v1

    .line 613
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 614
    .line 615
    .line 616
    move-result-object v2

    .line 617
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object p1

    .line 621
    const-string v3, "Cause: "

    .line 622
    .line 623
    const-string v4, ", Stacktrace: "

    .line 624
    .line 625
    invoke-static {v3, v2, v4, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 626
    .line 627
    .line 628
    move-result-object p1

    .line 629
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object p1

    .line 633
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 634
    .line 635
    .line 636
    move-result-object p1

    .line 637
    :goto_8
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 638
    .line 639
    .line 640
    return-void

    .line 641
    :pswitch_8
    iget-object v0, p0, Lr3/y;->l:Lr3/A;

    .line 642
    .line 643
    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 644
    .line 645
    invoke-static {p1, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 646
    .line 647
    .line 648
    check-cast p1, Ljava/util/List;

    .line 649
    .line 650
    const/4 v1, 0x0

    .line 651
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 652
    .line 653
    .line 654
    move-result-object v1

    .line 655
    const-string v2, "null cannot be cast to non-null type kotlin.Long"

    .line 656
    .line 657
    invoke-static {v1, v2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 658
    .line 659
    .line 660
    check-cast v1, Ljava/lang/Long;

    .line 661
    .line 662
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 663
    .line 664
    .line 665
    move-result-wide v3

    .line 666
    const/4 v1, 0x1

    .line 667
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 668
    .line 669
    .line 670
    move-result-object p1

    .line 671
    invoke-static {p1, v2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    check-cast p1, Ljava/lang/Long;

    .line 675
    .line 676
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 677
    .line 678
    .line 679
    move-result-wide v1

    .line 680
    :try_start_9
    check-cast v0, Lr3/w;

    .line 681
    .line 682
    invoke-virtual {v0, v3, v4, v1, v2}, Lr3/w;->d(JJ)V

    .line 683
    .line 684
    .line 685
    const/4 p1, 0x0

    .line 686
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 687
    .line 688
    .line 689
    move-result-object p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_9

    .line 690
    goto :goto_9

    .line 691
    :catchall_9
    move-exception p1

    .line 692
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 693
    .line 694
    .line 695
    move-result-object v0

    .line 696
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v0

    .line 700
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 701
    .line 702
    .line 703
    move-result-object v1

    .line 704
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 705
    .line 706
    .line 707
    move-result-object v2

    .line 708
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 709
    .line 710
    .line 711
    move-result-object p1

    .line 712
    const-string v3, "Cause: "

    .line 713
    .line 714
    const-string v4, ", Stacktrace: "

    .line 715
    .line 716
    invoke-static {v3, v2, v4, p1}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 717
    .line 718
    .line 719
    move-result-object p1

    .line 720
    filled-new-array {v0, v1, p1}, [Ljava/lang/String;

    .line 721
    .line 722
    .line 723
    move-result-object p1

    .line 724
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 725
    .line 726
    .line 727
    move-result-object p1

    .line 728
    :goto_9
    invoke-virtual {p2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 729
    .line 730
    .line 731
    return-void

    .line 732
    nop

    .line 733
    :pswitch_data_0
    .packed-switch 0x0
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
