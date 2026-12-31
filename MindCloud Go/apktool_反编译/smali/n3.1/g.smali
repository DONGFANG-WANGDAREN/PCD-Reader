.class public final synthetic Ln3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ld2/j;


# direct methods
.method public synthetic constructor <init>(Ld2/j;I)V
    .locals 0

    .line 1
    iput p2, p0, Ln3/g;->k:I

    iput-object p1, p0, Ln3/g;->l:Ld2/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Ln3/g;->k:I

    .line 2
    .line 3
    check-cast p1, Lw3/e;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lw3/e;->k:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-static {v0}, Lw3/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Ln3/g;->l:Ld2/j;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    instance-of p1, v0, Lu3/a;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    check-cast v0, Lu3/a;

    .line 23
    .line 24
    iget-object p1, v0, Lu3/a;->k:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v2, v0, Lu3/a;->l:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v0, v0, Lu3/a;->m:Ljava/lang/Object;

    .line 29
    .line 30
    filled-new-array {p1, v2, v0}, [Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v4, "Cause: "

    .line 60
    .line 61
    const-string v5, ", Stacktrace: "

    .line 62
    .line 63
    invoke-static {v4, v3, v5, v0}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    filled-new-array {p1, v2, v0}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :goto_0
    invoke-virtual {v1, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    iget-object p1, p1, Lw3/e;->k:Ljava/lang/Object;

    .line 80
    .line 81
    instance-of v0, p1, Lw3/d;

    .line 82
    .line 83
    if-eqz v0, :cond_2

    .line 84
    .line 85
    const/4 p1, 0x0

    .line 86
    :cond_2
    check-cast p1, Ljava/lang/String;

    .line 87
    .line 88
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {v1, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :goto_1
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 96
    .line 97
    return-object p1

    .line 98
    :pswitch_0
    iget-object v0, p1, Lw3/e;->k:Ljava/lang/Object;

    .line 99
    .line 100
    invoke-static {v0}, Lw3/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iget-object v1, p0, Ln3/g;->l:Ld2/j;

    .line 105
    .line 106
    if-eqz v0, :cond_4

    .line 107
    .line 108
    instance-of p1, v0, Lu3/a;

    .line 109
    .line 110
    if-eqz p1, :cond_3

    .line 111
    .line 112
    check-cast v0, Lu3/a;

    .line 113
    .line 114
    iget-object p1, v0, Lu3/a;->k:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v2, v0, Lu3/a;->l:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v0, v0, Lu3/a;->m:Ljava/lang/Object;

    .line 119
    .line 120
    filled-new-array {p1, v2, v0}, [Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    goto :goto_2

    .line 129
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    const-string v4, "Cause: "

    .line 150
    .line 151
    const-string v5, ", Stacktrace: "

    .line 152
    .line 153
    invoke-static {v4, v3, v5, v0}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    filled-new-array {p1, v2, v0}, [Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    :goto_2
    invoke-virtual {v1, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_4
    iget-object p1, p1, Lw3/e;->k:Ljava/lang/Object;

    .line 170
    .line 171
    instance-of v0, p1, Lw3/d;

    .line 172
    .line 173
    if-eqz v0, :cond_5

    .line 174
    .line 175
    const/4 p1, 0x0

    .line 176
    :cond_5
    check-cast p1, Ljava/lang/Boolean;

    .line 177
    .line 178
    invoke-static {p1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {v1, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    :goto_3
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 186
    .line 187
    return-object p1

    .line 188
    :pswitch_1
    iget-object v0, p1, Lw3/e;->k:Ljava/lang/Object;

    .line 189
    .line 190
    invoke-static {v0}, Lw3/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    const/4 v1, 0x0

    .line 195
    iget-object v2, p0, Ln3/g;->l:Ld2/j;

    .line 196
    .line 197
    if-eqz v0, :cond_7

    .line 198
    .line 199
    instance-of p1, v0, Ln3/d;

    .line 200
    .line 201
    if-eqz p1, :cond_6

    .line 202
    .line 203
    check-cast v0, Ln3/d;

    .line 204
    .line 205
    iget-object p1, v0, Ln3/d;->k:Ljava/lang/String;

    .line 206
    .line 207
    iget-object v0, v0, Ln3/d;->l:Ljava/lang/String;

    .line 208
    .line 209
    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    goto :goto_4

    .line 218
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    const-string v4, "Cause: "

    .line 239
    .line 240
    const-string v5, ", Stacktrace: "

    .line 241
    .line 242
    invoke-static {v4, v3, v5, v0}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    filled-new-array {p1, v1, v0}, [Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    :goto_4
    invoke-virtual {v2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    goto :goto_6

    .line 258
    :cond_7
    iget-object p1, p1, Lw3/e;->k:Ljava/lang/Object;

    .line 259
    .line 260
    instance-of v0, p1, Lw3/d;

    .line 261
    .line 262
    if-eqz v0, :cond_8

    .line 263
    .line 264
    goto :goto_5

    .line 265
    :cond_8
    move-object v1, p1

    .line 266
    :goto_5
    check-cast v1, Ljava/util/List;

    .line 267
    .line 268
    invoke-static {v1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    invoke-virtual {v2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    :goto_6
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 276
    .line 277
    return-object p1

    .line 278
    :pswitch_2
    iget-object v0, p1, Lw3/e;->k:Ljava/lang/Object;

    .line 279
    .line 280
    invoke-static {v0}, Lw3/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    const/4 v1, 0x0

    .line 285
    iget-object v2, p0, Ln3/g;->l:Ld2/j;

    .line 286
    .line 287
    if-eqz v0, :cond_a

    .line 288
    .line 289
    instance-of p1, v0, Ln3/d;

    .line 290
    .line 291
    if-eqz p1, :cond_9

    .line 292
    .line 293
    check-cast v0, Ln3/d;

    .line 294
    .line 295
    iget-object p1, v0, Ln3/d;->k:Ljava/lang/String;

    .line 296
    .line 297
    iget-object v0, v0, Ln3/d;->l:Ljava/lang/String;

    .line 298
    .line 299
    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    goto :goto_7

    .line 308
    :cond_9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    const-string v4, "Cause: "

    .line 329
    .line 330
    const-string v5, ", Stacktrace: "

    .line 331
    .line 332
    invoke-static {v4, v3, v5, v0}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    filled-new-array {p1, v1, v0}, [Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 341
    .line 342
    .line 343
    move-result-object p1

    .line 344
    :goto_7
    invoke-virtual {v2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    goto :goto_9

    .line 348
    :cond_a
    iget-object p1, p1, Lw3/e;->k:Ljava/lang/Object;

    .line 349
    .line 350
    instance-of v0, p1, Lw3/d;

    .line 351
    .line 352
    if-eqz v0, :cond_b

    .line 353
    .line 354
    goto :goto_8

    .line 355
    :cond_b
    move-object v1, p1

    .line 356
    :goto_8
    check-cast v1, Ljava/util/List;

    .line 357
    .line 358
    invoke-static {v1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 359
    .line 360
    .line 361
    move-result-object p1

    .line 362
    invoke-virtual {v2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 363
    .line 364
    .line 365
    :goto_9
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 366
    .line 367
    return-object p1

    .line 368
    :pswitch_3
    iget-object v0, p1, Lw3/e;->k:Ljava/lang/Object;

    .line 369
    .line 370
    invoke-static {v0}, Lw3/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    const/4 v1, 0x0

    .line 375
    iget-object v2, p0, Ln3/g;->l:Ld2/j;

    .line 376
    .line 377
    if-eqz v0, :cond_d

    .line 378
    .line 379
    instance-of p1, v0, Ln3/d;

    .line 380
    .line 381
    if-eqz p1, :cond_c

    .line 382
    .line 383
    check-cast v0, Ln3/d;

    .line 384
    .line 385
    iget-object p1, v0, Ln3/d;->k:Ljava/lang/String;

    .line 386
    .line 387
    iget-object v0, v0, Ln3/d;->l:Ljava/lang/String;

    .line 388
    .line 389
    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object p1

    .line 393
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 394
    .line 395
    .line 396
    move-result-object p1

    .line 397
    goto :goto_a

    .line 398
    :cond_c
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 399
    .line 400
    .line 401
    move-result-object p1

    .line 402
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    const-string v4, "Cause: "

    .line 419
    .line 420
    const-string v5, ", Stacktrace: "

    .line 421
    .line 422
    invoke-static {v4, v3, v5, v0}, LA2/j;->l(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    filled-new-array {p1, v1, v0}, [Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object p1

    .line 430
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 431
    .line 432
    .line 433
    move-result-object p1

    .line 434
    :goto_a
    invoke-virtual {v2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 435
    .line 436
    .line 437
    goto :goto_c

    .line 438
    :cond_d
    iget-object p1, p1, Lw3/e;->k:Ljava/lang/Object;

    .line 439
    .line 440
    instance-of v0, p1, Lw3/d;

    .line 441
    .line 442
    if-eqz v0, :cond_e

    .line 443
    .line 444
    goto :goto_b

    .line 445
    :cond_e
    move-object v1, p1

    .line 446
    :goto_b
    check-cast v1, Ljava/util/List;

    .line 447
    .line 448
    invoke-static {v1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 449
    .line 450
    .line 451
    move-result-object p1

    .line 452
    invoke-virtual {v2, p1}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    :goto_c
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 456
    .line 457
    return-object p1

    .line 458
    nop

    .line 459
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
