.class public final synthetic LT3/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LT3/n;->k:I

    iput-object p2, p0, LT3/n;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, LT3/n;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LT3/n;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LY3/l;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    check-cast p2, Lz3/f;

    .line 17
    .line 18
    invoke-interface {p2}, Lz3/f;->getKey()Lz3/g;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v0, v0, LY3/l;->o:Lz3/h;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lz3/h;->c(Lz3/g;)Lz3/f;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v2, LU3/s;->l:LU3/s;

    .line 29
    .line 30
    if-eq p1, v2, :cond_1

    .line 31
    .line 32
    if-eq p2, v0, :cond_0

    .line 33
    .line 34
    const/high16 v1, -0x80000000

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    check-cast v0, LU3/O;

    .line 41
    .line 42
    check-cast p2, LU3/O;

    .line 43
    .line 44
    :goto_0
    const/4 p1, 0x0

    .line 45
    if-nez p2, :cond_2

    .line 46
    .line 47
    move-object p2, p1

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    if-ne p2, v0, :cond_3

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    instance-of v2, p2, LZ3/q;

    .line 53
    .line 54
    if-nez v2, :cond_5

    .line 55
    .line 56
    :goto_1
    if-ne p2, v0, :cond_4

    .line 57
    .line 58
    if-nez v0, :cond_0

    .line 59
    .line 60
    :goto_2
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    return-object p1

    .line 65
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 66
    .line 67
    new-instance v1, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v2, "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of "

    .line 70
    .line 71
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string p2, ", expected child of "

    .line 78
    .line 79
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string p2, ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use \'channelFlow\' builder instead of \'flow\'"

    .line 86
    .line 87
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p1

    .line 102
    :cond_5
    check-cast p2, LZ3/q;

    .line 103
    .line 104
    sget-object v2, LU3/X;->l:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 105
    .line 106
    invoke-virtual {v2, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    check-cast p2, LU3/j;

    .line 111
    .line 112
    if-eqz p2, :cond_6

    .line 113
    .line 114
    invoke-interface {p2}, LU3/j;->getParent()LU3/O;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    :cond_6
    move-object p2, p1

    .line 119
    goto :goto_0

    .line 120
    :pswitch_0
    iget-object v0, p0, LT3/n;->l:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v0, [C

    .line 123
    .line 124
    check-cast p1, Ljava/lang/CharSequence;

    .line 125
    .line 126
    check-cast p2, Ljava/lang/Integer;

    .line 127
    .line 128
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result p2

    .line 132
    const-string v1, "$this$DelimitedRangesSequence"

    .line 133
    .line 134
    invoke-static {p1, v1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    const-string v1, "<this>"

    .line 138
    .line 139
    invoke-static {p1, v1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const/4 v1, 0x0

    .line 143
    const/4 v2, 0x0

    .line 144
    array-length v3, v0

    .line 145
    const/4 v4, 0x1

    .line 146
    if-ne v3, v4, :cond_9

    .line 147
    .line 148
    instance-of v3, p1, Ljava/lang/String;

    .line 149
    .line 150
    if-eqz v3, :cond_9

    .line 151
    .line 152
    array-length v1, v0

    .line 153
    if-eqz v1, :cond_8

    .line 154
    .line 155
    if-ne v1, v4, :cond_7

    .line 156
    .line 157
    aget-char v0, v0, v2

    .line 158
    .line 159
    check-cast p1, Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->indexOf(II)I

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    goto :goto_5

    .line 166
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 167
    .line 168
    const-string p2, "Array has more than one element."

    .line 169
    .line 170
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw p1

    .line 174
    :cond_8
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 175
    .line 176
    const-string p2, "Array is empty."

    .line 177
    .line 178
    invoke-direct {p1, p2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p1

    .line 182
    :cond_9
    if-gez p2, :cond_a

    .line 183
    .line 184
    move p2, v2

    .line 185
    :cond_a
    invoke-static {p1}, LT3/o;->V(Ljava/lang/CharSequence;)I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-gt p2, v3, :cond_d

    .line 190
    .line 191
    :goto_3
    invoke-interface {p1, p2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 192
    .line 193
    .line 194
    move-result v4

    .line 195
    array-length v5, v0

    .line 196
    move v6, v2

    .line 197
    :goto_4
    if-ge v6, v5, :cond_c

    .line 198
    .line 199
    aget-char v7, v0, v6

    .line 200
    .line 201
    invoke-static {v7, v4, v1}, Lk2/a;->o(CCZ)Z

    .line 202
    .line 203
    .line 204
    move-result v7

    .line 205
    if-eqz v7, :cond_b

    .line 206
    .line 207
    move p1, p2

    .line 208
    goto :goto_5

    .line 209
    :cond_b
    add-int/lit8 v6, v6, 0x1

    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_c
    if-eq p2, v3, :cond_d

    .line 213
    .line 214
    add-int/lit8 p2, p2, 0x1

    .line 215
    .line 216
    goto :goto_3

    .line 217
    :cond_d
    const/4 p1, -0x1

    .line 218
    :goto_5
    if-gez p1, :cond_e

    .line 219
    .line 220
    const/4 p1, 0x0

    .line 221
    goto :goto_6

    .line 222
    :cond_e
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    const/4 p2, 0x1

    .line 227
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 228
    .line 229
    .line 230
    move-result-object p2

    .line 231
    new-instance v0, Lw3/c;

    .line 232
    .line 233
    invoke-direct {v0, p1, p2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    move-object p1, v0

    .line 237
    :goto_6
    return-object p1

    .line 238
    :pswitch_1
    iget-object v0, p0, LT3/n;->l:Ljava/lang/Object;

    .line 239
    .line 240
    check-cast v0, Ljava/util/List;

    .line 241
    .line 242
    check-cast p1, Ljava/lang/CharSequence;

    .line 243
    .line 244
    check-cast p2, Ljava/lang/Integer;

    .line 245
    .line 246
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 247
    .line 248
    .line 249
    move-result p2

    .line 250
    const-string v1, "$this$DelimitedRangesSequence"

    .line 251
    .line 252
    invoke-static {p1, v1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    const/4 v2, 0x0

    .line 260
    const/4 v3, 0x1

    .line 261
    const/4 v4, 0x0

    .line 262
    if-ne v1, v3, :cond_13

    .line 263
    .line 264
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 265
    .line 266
    .line 267
    move-result v1

    .line 268
    if-eqz v1, :cond_12

    .line 269
    .line 270
    if-ne v1, v3, :cond_11

    .line 271
    .line 272
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    check-cast v0, Ljava/lang/String;

    .line 277
    .line 278
    const/4 v1, 0x4

    .line 279
    invoke-static {p1, v0, p2, v2, v1}, LT3/o;->Y(Ljava/lang/CharSequence;Ljava/lang/String;IZI)I

    .line 280
    .line 281
    .line 282
    move-result p1

    .line 283
    if-gez p1, :cond_10

    .line 284
    .line 285
    :cond_f
    :goto_7
    move-object p2, v4

    .line 286
    goto/16 :goto_c

    .line 287
    .line 288
    :cond_10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    new-instance p2, Lw3/c;

    .line 293
    .line 294
    invoke-direct {p2, p1, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    goto/16 :goto_c

    .line 298
    .line 299
    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 300
    .line 301
    const-string p2, "List has more than one element."

    .line 302
    .line 303
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    throw p1

    .line 307
    :cond_12
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 308
    .line 309
    const-string p2, "List is empty."

    .line 310
    .line 311
    invoke-direct {p1, p2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    throw p1

    .line 315
    :cond_13
    new-instance v1, LQ3/c;

    .line 316
    .line 317
    if-gez p2, :cond_14

    .line 318
    .line 319
    move p2, v2

    .line 320
    :cond_14
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 321
    .line 322
    .line 323
    move-result v2

    .line 324
    invoke-direct {v1, p2, v2, v3}, LQ3/a;-><init>(III)V

    .line 325
    .line 326
    .line 327
    instance-of v2, p1, Ljava/lang/String;

    .line 328
    .line 329
    const/4 v10, 0x0

    .line 330
    iget v1, v1, LQ3/a;->l:I

    .line 331
    .line 332
    if-eqz v2, :cond_19

    .line 333
    .line 334
    if-le p2, v1, :cond_15

    .line 335
    .line 336
    goto :goto_7

    .line 337
    :cond_15
    move v6, p2

    .line 338
    :goto_8
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 339
    .line 340
    .line 341
    move-result-object p2

    .line 342
    :cond_16
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 343
    .line 344
    .line 345
    move-result v2

    .line 346
    if-eqz v2, :cond_17

    .line 347
    .line 348
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    move-object v8, v2

    .line 353
    check-cast v8, Ljava/lang/String;

    .line 354
    .line 355
    move-object v9, p1

    .line 356
    check-cast v9, Ljava/lang/String;

    .line 357
    .line 358
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 359
    .line 360
    .line 361
    move-result v7

    .line 362
    const/4 v5, 0x0

    .line 363
    invoke-static/range {v5 .. v10}, LT3/o;->b0(IIILjava/lang/String;Ljava/lang/String;Z)Z

    .line 364
    .line 365
    .line 366
    move-result v3

    .line 367
    if-eqz v3, :cond_16

    .line 368
    .line 369
    goto :goto_9

    .line 370
    :cond_17
    move-object v2, v4

    .line 371
    :goto_9
    check-cast v2, Ljava/lang/String;

    .line 372
    .line 373
    if-eqz v2, :cond_18

    .line 374
    .line 375
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 376
    .line 377
    .line 378
    move-result-object p1

    .line 379
    new-instance p2, Lw3/c;

    .line 380
    .line 381
    invoke-direct {p2, p1, v2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    goto :goto_c

    .line 385
    :cond_18
    if-eq v6, v1, :cond_f

    .line 386
    .line 387
    add-int/lit8 v6, v6, 0x1

    .line 388
    .line 389
    goto :goto_8

    .line 390
    :cond_19
    if-le p2, v1, :cond_1a

    .line 391
    .line 392
    goto :goto_7

    .line 393
    :cond_1a
    :goto_a
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    :cond_1b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 398
    .line 399
    .line 400
    move-result v3

    .line 401
    if-eqz v3, :cond_1c

    .line 402
    .line 403
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v3

    .line 407
    move-object v5, v3

    .line 408
    check-cast v5, Ljava/lang/String;

    .line 409
    .line 410
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 411
    .line 412
    .line 413
    move-result v6

    .line 414
    invoke-static {v5, p1, p2, v6, v10}, LT3/o;->c0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZ)Z

    .line 415
    .line 416
    .line 417
    move-result v5

    .line 418
    if-eqz v5, :cond_1b

    .line 419
    .line 420
    goto :goto_b

    .line 421
    :cond_1c
    move-object v3, v4

    .line 422
    :goto_b
    check-cast v3, Ljava/lang/String;

    .line 423
    .line 424
    if-eqz v3, :cond_1d

    .line 425
    .line 426
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 427
    .line 428
    .line 429
    move-result-object p1

    .line 430
    new-instance p2, Lw3/c;

    .line 431
    .line 432
    invoke-direct {p2, p1, v3}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 433
    .line 434
    .line 435
    goto :goto_c

    .line 436
    :cond_1d
    if-eq p2, v1, :cond_f

    .line 437
    .line 438
    add-int/lit8 p2, p2, 0x1

    .line 439
    .line 440
    goto :goto_a

    .line 441
    :goto_c
    if-eqz p2, :cond_1e

    .line 442
    .line 443
    iget-object p1, p2, Lw3/c;->k:Ljava/lang/Object;

    .line 444
    .line 445
    iget-object p2, p2, Lw3/c;->l:Ljava/lang/Object;

    .line 446
    .line 447
    check-cast p2, Ljava/lang/String;

    .line 448
    .line 449
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 450
    .line 451
    .line 452
    move-result p2

    .line 453
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 454
    .line 455
    .line 456
    move-result-object p2

    .line 457
    new-instance v4, Lw3/c;

    .line 458
    .line 459
    invoke-direct {v4, p1, p2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    :cond_1e
    return-object v4

    .line 463
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
