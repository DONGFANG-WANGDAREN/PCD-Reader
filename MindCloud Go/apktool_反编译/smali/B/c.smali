.class public final synthetic LB/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LB/c;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 4

    .line 1
    iget v0, p0, LB/c;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lv0/r;

    .line 7
    .line 8
    check-cast p2, Lv0/r;

    .line 9
    .line 10
    iget p1, p1, Lv0/r;->c:F

    .line 11
    .line 12
    iget p2, p2, Lv0/r;->c:F

    .line 13
    .line 14
    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :pswitch_0
    check-cast p1, Lv0/r;

    .line 20
    .line 21
    check-cast p2, Lv0/r;

    .line 22
    .line 23
    iget p1, p1, Lv0/r;->a:I

    .line 24
    .line 25
    iget p2, p2, Lv0/r;->a:I

    .line 26
    .line 27
    sub-int/2addr p1, p2

    .line 28
    return p1

    .line 29
    :pswitch_1
    check-cast p1, Lu0/o;

    .line 30
    .line 31
    check-cast p2, Lu0/o;

    .line 32
    .line 33
    iget-boolean v0, p1, Lu0/o;->o:Z

    .line 34
    .line 35
    iget v1, p1, Lu0/o;->t:I

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    iget-boolean v0, p1, Lu0/o;->r:Z

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    sget-object v0, Lu0/p;->k:Lv2/Z;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    sget-object v0, Lu0/p;->k:Lv2/Z;

    .line 47
    .line 48
    invoke-virtual {v0}, Lv2/Z;->a()Lv2/Z;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :goto_0
    iget-object v2, p1, Lu0/o;->p:Lu0/j;

    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    iget p1, p1, Lu0/o;->u:I

    .line 58
    .line 59
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget v2, p2, Lu0/o;->u:I

    .line 64
    .line 65
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    sget-object v3, Lv2/z;->a:Lv2/x;

    .line 70
    .line 71
    invoke-virtual {v3, p1, v2, v0}, Lv2/z;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lv2/z;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iget p2, p2, Lu0/o;->t:I

    .line 80
    .line 81
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-virtual {p1, v1, p2, v0}, Lv2/z;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lv2/z;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Lv2/z;->e()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    return p1

    .line 94
    :pswitch_2
    check-cast p1, Lu0/o;

    .line 95
    .line 96
    check-cast p2, Lu0/o;

    .line 97
    .line 98
    invoke-static {p1, p2}, Lu0/o;->c(Lu0/o;Lu0/o;)I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    return p1

    .line 103
    :pswitch_3
    check-cast p1, Ljava/util/List;

    .line 104
    .line 105
    check-cast p2, Ljava/util/List;

    .line 106
    .line 107
    const/4 v0, 0x0

    .line 108
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Lu0/l;

    .line 113
    .line 114
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    check-cast p2, Lu0/l;

    .line 119
    .line 120
    invoke-virtual {p1, p2}, Lu0/l;->c(Lu0/l;)I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    return p1

    .line 125
    :pswitch_4
    check-cast p1, Ljava/util/List;

    .line 126
    .line 127
    check-cast p2, Ljava/util/List;

    .line 128
    .line 129
    invoke-static {p1}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Lu0/f;

    .line 134
    .line 135
    invoke-static {p2}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    check-cast p2, Lu0/f;

    .line 140
    .line 141
    invoke-virtual {p1, p2}, Lu0/f;->c(Lu0/f;)I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    return p1

    .line 146
    :pswitch_5
    check-cast p1, Ljava/util/List;

    .line 147
    .line 148
    check-cast p2, Ljava/util/List;

    .line 149
    .line 150
    new-instance v0, LB/c;

    .line 151
    .line 152
    const/16 v1, 0xe

    .line 153
    .line 154
    invoke-direct {v0, v1}, LB/c;-><init>(I)V

    .line 155
    .line 156
    .line 157
    invoke-static {p1, v0}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Lu0/o;

    .line 162
    .line 163
    new-instance v1, LB/c;

    .line 164
    .line 165
    const/16 v2, 0xe

    .line 166
    .line 167
    invoke-direct {v1, v2}, LB/c;-><init>(I)V

    .line 168
    .line 169
    .line 170
    invoke-static {p2, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    check-cast v1, Lu0/o;

    .line 175
    .line 176
    invoke-static {v0, v1}, Lu0/o;->c(Lu0/o;Lu0/o;)I

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    invoke-static {v0}, Lv2/x;->f(I)Lv2/z;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    invoke-virtual {v0, v1, v2}, Lv2/z;->a(II)Lv2/z;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    new-instance v1, LB/c;

    .line 197
    .line 198
    const/16 v2, 0xf

    .line 199
    .line 200
    invoke-direct {v1, v2}, LB/c;-><init>(I)V

    .line 201
    .line 202
    .line 203
    invoke-static {p1, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    check-cast p1, Lu0/o;

    .line 208
    .line 209
    new-instance v1, LB/c;

    .line 210
    .line 211
    invoke-direct {v1, v2}, LB/c;-><init>(I)V

    .line 212
    .line 213
    .line 214
    invoke-static {p2, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    check-cast p2, Lu0/o;

    .line 219
    .line 220
    new-instance v1, LB/c;

    .line 221
    .line 222
    invoke-direct {v1, v2}, LB/c;-><init>(I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0, p1, p2, v1}, Lv2/z;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lv2/z;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-virtual {p1}, Lv2/z;->e()I

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    return p1

    .line 234
    :pswitch_6
    check-cast p1, Ljava/util/List;

    .line 235
    .line 236
    check-cast p2, Ljava/util/List;

    .line 237
    .line 238
    const/4 v0, 0x0

    .line 239
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    check-cast p1, Lu0/g;

    .line 244
    .line 245
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object p2

    .line 249
    check-cast p2, Lu0/g;

    .line 250
    .line 251
    iget p1, p1, Lu0/g;->p:I

    .line 252
    .line 253
    iget p2, p2, Lu0/g;->p:I

    .line 254
    .line 255
    invoke-static {p1, p2}, Ljava/lang/Integer;->compare(II)I

    .line 256
    .line 257
    .line 258
    move-result p1

    .line 259
    return p1

    .line 260
    :pswitch_7
    check-cast p1, Ljava/lang/Integer;

    .line 261
    .line 262
    check-cast p2, Ljava/lang/Integer;

    .line 263
    .line 264
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    const/4 v1, -0x1

    .line 269
    if-ne v0, v1, :cond_1

    .line 270
    .line 271
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 272
    .line 273
    .line 274
    move-result p1

    .line 275
    if-ne p1, v1, :cond_3

    .line 276
    .line 277
    const/4 v1, 0x0

    .line 278
    goto :goto_1

    .line 279
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    if-ne v0, v1, :cond_2

    .line 284
    .line 285
    const/4 v1, 0x1

    .line 286
    goto :goto_1

    .line 287
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 288
    .line 289
    .line 290
    move-result p1

    .line 291
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 292
    .line 293
    .line 294
    move-result p2

    .line 295
    sub-int v1, p1, p2

    .line 296
    .line 297
    :cond_3
    :goto_1
    return v1

    .line 298
    :pswitch_8
    check-cast p1, LU/p;

    .line 299
    .line 300
    check-cast p2, LU/p;

    .line 301
    .line 302
    iget p2, p2, LU/p;->j:I

    .line 303
    .line 304
    iget p1, p1, LU/p;->j:I

    .line 305
    .line 306
    sub-int/2addr p2, p1

    .line 307
    return p2

    .line 308
    :pswitch_9
    check-cast p1, Ln0/j;

    .line 309
    .line 310
    check-cast p2, Ln0/j;

    .line 311
    .line 312
    iget-object p1, p1, Ln0/j;->a:Ln0/i;

    .line 313
    .line 314
    iget p1, p1, Ln0/i;->c:I

    .line 315
    .line 316
    iget-object p2, p2, Ln0/j;->a:Ln0/i;

    .line 317
    .line 318
    iget p2, p2, Ln0/i;->c:I

    .line 319
    .line 320
    invoke-static {p1, p2}, Lg3/c;->b(II)I

    .line 321
    .line 322
    .line 323
    move-result p1

    .line 324
    return p1

    .line 325
    :pswitch_a
    check-cast p1, Lio/sentry/android/core/anr/AggregatedStackTrace;

    .line 326
    .line 327
    check-cast p2, Lio/sentry/android/core/anr/AggregatedStackTrace;

    .line 328
    .line 329
    invoke-static {p1, p2}, Lio/sentry/android/core/anr/AnrCulpritIdentifier;->a(Lio/sentry/android/core/anr/AggregatedStackTrace;Lio/sentry/android/core/anr/AggregatedStackTrace;)I

    .line 330
    .line 331
    .line 332
    move-result p1

    .line 333
    return p1

    .line 334
    :pswitch_b
    check-cast p1, Li0/d;

    .line 335
    .line 336
    check-cast p2, Li0/d;

    .line 337
    .line 338
    iget-object p1, p1, Li0/d;->a:Ljava/lang/String;

    .line 339
    .line 340
    iget-object p2, p2, Li0/d;->a:Ljava/lang/String;

    .line 341
    .line 342
    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 343
    .line 344
    .line 345
    move-result p1

    .line 346
    return p1

    .line 347
    :pswitch_c
    check-cast p1, Lf1/d;

    .line 348
    .line 349
    check-cast p2, Lf1/d;

    .line 350
    .line 351
    iget-wide v0, p1, Lf1/d;->b:J

    .line 352
    .line 353
    iget-wide p1, p2, Lf1/d;->b:J

    .line 354
    .line 355
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Long;->compare(JJ)I

    .line 356
    .line 357
    .line 358
    move-result p1

    .line 359
    return p1

    .line 360
    :pswitch_d
    check-cast p1, Lf1/e;

    .line 361
    .line 362
    check-cast p2, Lf1/e;

    .line 363
    .line 364
    iget-object p1, p1, Lf1/e;->a:Lf1/f;

    .line 365
    .line 366
    iget p1, p1, Lf1/f;->b:I

    .line 367
    .line 368
    iget-object p2, p2, Lf1/e;->a:Lf1/f;

    .line 369
    .line 370
    iget p2, p2, Lf1/f;->b:I

    .line 371
    .line 372
    invoke-static {p1, p2}, Ljava/lang/Integer;->compare(II)I

    .line 373
    .line 374
    .line 375
    move-result p1

    .line 376
    return p1

    .line 377
    :pswitch_e
    check-cast p1, Lf0/b;

    .line 378
    .line 379
    check-cast p2, Lf0/b;

    .line 380
    .line 381
    iget v0, p1, Lf0/b;->c:I

    .line 382
    .line 383
    iget v1, p2, Lf0/b;->c:I

    .line 384
    .line 385
    invoke-static {v0, v1}, Ljava/lang/Integer;->compare(II)I

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    if-eqz v0, :cond_4

    .line 390
    .line 391
    goto :goto_2

    .line 392
    :cond_4
    iget-object p1, p1, Lf0/b;->b:Ljava/lang/String;

    .line 393
    .line 394
    iget-object p2, p2, Lf0/b;->b:Ljava/lang/String;

    .line 395
    .line 396
    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 397
    .line 398
    .line 399
    move-result v0

    .line 400
    :goto_2
    return v0

    .line 401
    :pswitch_f
    check-cast p1, LX0/d;

    .line 402
    .line 403
    check-cast p2, LX0/d;

    .line 404
    .line 405
    iget p2, p2, LX0/d;->b:I

    .line 406
    .line 407
    iget p1, p1, LX0/d;->b:I

    .line 408
    .line 409
    invoke-static {p2, p1}, Ljava/lang/Integer;->compare(II)I

    .line 410
    .line 411
    .line 412
    move-result p1

    .line 413
    return p1

    .line 414
    :pswitch_10
    check-cast p1, [B

    .line 415
    .line 416
    check-cast p2, [B

    .line 417
    .line 418
    array-length v0, p1

    .line 419
    array-length v1, p2

    .line 420
    if-eq v0, v1, :cond_5

    .line 421
    .line 422
    array-length p1, p1

    .line 423
    array-length p2, p2

    .line 424
    sub-int/2addr p1, p2

    .line 425
    goto :goto_4

    .line 426
    :cond_5
    const/4 v0, 0x0

    .line 427
    move v1, v0

    .line 428
    :goto_3
    array-length v2, p1

    .line 429
    if-ge v1, v2, :cond_7

    .line 430
    .line 431
    aget-byte v2, p1, v1

    .line 432
    .line 433
    aget-byte v3, p2, v1

    .line 434
    .line 435
    if-eq v2, v3, :cond_6

    .line 436
    .line 437
    sub-int p1, v2, v3

    .line 438
    .line 439
    goto :goto_4

    .line 440
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 441
    .line 442
    goto :goto_3

    .line 443
    :cond_7
    move p1, v0

    .line 444
    :goto_4
    return p1

    .line 445
    :pswitch_data_0
    .packed-switch 0x0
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
.end method
