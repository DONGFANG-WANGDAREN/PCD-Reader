.class public final LU2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/flutter/plugin/platform/g;
.implements Lh3/n;


# instance fields
.field public final k:LR1/h;

.field public final l:Lh3/p;

.field public final m:LU2/c;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lh3/f;ILjava/util/Map;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LR1/h;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p1, v1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 8
    .line 9
    .line 10
    const/high16 v2, 0x3f800000    # 1.0f

    .line 11
    .line 12
    iput v2, v0, LR1/h;->k:F

    .line 13
    .line 14
    const/high16 v3, 0x3fe00000    # 1.75f

    .line 15
    .line 16
    iput v3, v0, LR1/h;->l:F

    .line 17
    .line 18
    const/high16 v3, 0x40400000    # 3.0f

    .line 19
    .line 20
    iput v3, v0, LR1/h;->m:F

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    iput v3, v0, LR1/h;->s:F

    .line 24
    .line 25
    iput v3, v0, LR1/h;->t:F

    .line 26
    .line 27
    iput v2, v0, LR1/h;->u:F

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    iput-boolean v2, v0, LR1/h;->v:Z

    .line 31
    .line 32
    iput v2, v0, LR1/h;->W:I

    .line 33
    .line 34
    new-instance v3, LQ2/b;

    .line 35
    .line 36
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v3, v0, LR1/h;->A:LQ2/b;

    .line 40
    .line 41
    sget-object v3, LY1/a;->k:LY1/a;

    .line 42
    .line 43
    iput-object v3, v0, LR1/h;->C:LY1/a;

    .line 44
    .line 45
    const/4 v4, 0x0

    .line 46
    iput-boolean v4, v0, LR1/h;->D:Z

    .line 47
    .line 48
    iput v4, v0, LR1/h;->E:I

    .line 49
    .line 50
    iput-boolean v2, v0, LR1/h;->F:Z

    .line 51
    .line 52
    iput-boolean v2, v0, LR1/h;->G:Z

    .line 53
    .line 54
    iput-boolean v2, v0, LR1/h;->H:Z

    .line 55
    .line 56
    iput-boolean v4, v0, LR1/h;->I:Z

    .line 57
    .line 58
    iput-boolean v2, v0, LR1/h;->J:Z

    .line 59
    .line 60
    iput-boolean v4, v0, LR1/h;->L:Z

    .line 61
    .line 62
    iput-boolean v4, v0, LR1/h;->M:Z

    .line 63
    .line 64
    iput-boolean v4, v0, LR1/h;->N:Z

    .line 65
    .line 66
    iput-boolean v2, v0, LR1/h;->O:Z

    .line 67
    .line 68
    new-instance v5, Landroid/graphics/PaintFlagsDrawFilter;

    .line 69
    .line 70
    const/4 v6, 0x3

    .line 71
    invoke-direct {v5, v4, v6}, Landroid/graphics/PaintFlagsDrawFilter;-><init>(II)V

    .line 72
    .line 73
    .line 74
    iput-object v5, v0, LR1/h;->P:Landroid/graphics/PaintFlagsDrawFilter;

    .line 75
    .line 76
    iput v4, v0, LR1/h;->Q:I

    .line 77
    .line 78
    iput-boolean v4, v0, LR1/h;->R:Z

    .line 79
    .line 80
    iput-boolean v2, v0, LR1/h;->S:Z

    .line 81
    .line 82
    new-instance v5, Ljava/util/ArrayList;

    .line 83
    .line 84
    const/16 v6, 0xa

    .line 85
    .line 86
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 87
    .line 88
    .line 89
    iput-object v5, v0, LR1/h;->T:Ljava/util/ArrayList;

    .line 90
    .line 91
    iput-boolean v4, v0, LR1/h;->U:Z

    .line 92
    .line 93
    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-eqz v5, :cond_0

    .line 98
    .line 99
    goto/16 :goto_0

    .line 100
    .line 101
    :cond_0
    new-instance v5, LB2/b;

    .line 102
    .line 103
    const/4 v6, 0x5

    .line 104
    invoke-direct {v5, v6}, LB2/b;-><init>(I)V

    .line 105
    .line 106
    .line 107
    iput-object v5, v0, LR1/h;->n:LB2/b;

    .line 108
    .line 109
    new-instance v5, LR1/c;

    .line 110
    .line 111
    invoke-direct {v5}, LR1/c;-><init>()V

    .line 112
    .line 113
    .line 114
    iput-boolean v4, v5, LR1/c;->b:Z

    .line 115
    .line 116
    iput-boolean v4, v5, LR1/c;->c:Z

    .line 117
    .line 118
    iput-object v0, v5, LR1/c;->d:Ljava/lang/Object;

    .line 119
    .line 120
    new-instance v6, Landroid/widget/OverScroller;

    .line 121
    .line 122
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    invoke-direct {v6, v7}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;)V

    .line 127
    .line 128
    .line 129
    iput-object v6, v5, LR1/c;->f:Ljava/lang/Object;

    .line 130
    .line 131
    iput-object v5, v0, LR1/h;->o:LR1/c;

    .line 132
    .line 133
    new-instance v6, LR1/f;

    .line 134
    .line 135
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 136
    .line 137
    .line 138
    iput-boolean v4, v6, LR1/f;->o:Z

    .line 139
    .line 140
    iput-boolean v4, v6, LR1/f;->p:Z

    .line 141
    .line 142
    iput-boolean v4, v6, LR1/f;->q:Z

    .line 143
    .line 144
    iput-object v0, v6, LR1/f;->k:LR1/h;

    .line 145
    .line 146
    iput-object v5, v6, LR1/f;->l:LR1/c;

    .line 147
    .line 148
    new-instance v5, Landroid/view/GestureDetector;

    .line 149
    .line 150
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    invoke-direct {v5, v7, v6}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 155
    .line 156
    .line 157
    iput-object v5, v6, LR1/f;->m:Landroid/view/GestureDetector;

    .line 158
    .line 159
    new-instance v5, Landroid/view/ScaleGestureDetector;

    .line 160
    .line 161
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    invoke-direct {v5, v7, v6}, Landroid/view/ScaleGestureDetector;-><init>(Landroid/content/Context;Landroid/view/ScaleGestureDetector$OnScaleGestureListener;)V

    .line 166
    .line 167
    .line 168
    iput-object v5, v6, LR1/f;->n:Landroid/view/ScaleGestureDetector;

    .line 169
    .line 170
    invoke-virtual {v0, v6}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 171
    .line 172
    .line 173
    iput-object v6, v0, LR1/h;->p:LR1/f;

    .line 174
    .line 175
    new-instance v5, LR1/j;

    .line 176
    .line 177
    invoke-direct {v5, v0}, LR1/j;-><init>(LR1/h;)V

    .line 178
    .line 179
    .line 180
    iput-object v5, v0, LR1/h;->z:LR1/j;

    .line 181
    .line 182
    new-instance v5, Landroid/graphics/Paint;

    .line 183
    .line 184
    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    .line 185
    .line 186
    .line 187
    iput-object v5, v0, LR1/h;->B:Landroid/graphics/Paint;

    .line 188
    .line 189
    new-instance v5, Landroid/graphics/Paint;

    .line 190
    .line 191
    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    .line 192
    .line 193
    .line 194
    sget-object v6, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 195
    .line 196
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 197
    .line 198
    .line 199
    new-instance v5, Lcom/shockwave/pdfium/PdfiumCore;

    .line 200
    .line 201
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    iget v6, v6, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 213
    .line 214
    iput v6, v5, Lcom/shockwave/pdfium/PdfiumCore;->a:I

    .line 215
    .line 216
    const-string v6, "com.shockwave.pdfium.PdfiumCore"

    .line 217
    .line 218
    const-string v7, "Starting PdfiumAndroid 1.9.5-beta01"

    .line 219
    .line 220
    invoke-static {v6, v7}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 221
    .line 222
    .line 223
    iput-object v5, v0, LR1/h;->K:Lcom/shockwave/pdfium/PdfiumCore;

    .line 224
    .line 225
    invoke-virtual {v0, v4}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 226
    .line 227
    .line 228
    :goto_0
    iput-object v0, p0, LU2/b;->k:LR1/h;

    .line 229
    .line 230
    const-string v5, "preventLinkNavigation"

    .line 231
    .line 232
    invoke-static {v5, p4}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    new-instance v6, Lh3/p;

    .line 237
    .line 238
    const-string v7, "plugins.endigo.io/pdfview_"

    .line 239
    .line 240
    invoke-static {p3, v7}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p3

    .line 244
    invoke-direct {v6, p2, p3}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    iput-object v6, p0, LU2/b;->l:Lh3/p;

    .line 248
    .line 249
    invoke-virtual {v6, p0}, Lh3/p;->b(Lh3/n;)V

    .line 250
    .line 251
    .line 252
    new-instance p2, LU2/c;

    .line 253
    .line 254
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 255
    .line 256
    .line 257
    iput-object p1, p2, LU2/c;->b:Landroid/content/Context;

    .line 258
    .line 259
    iput-object v0, p2, LU2/c;->a:LR1/h;

    .line 260
    .line 261
    iput-object v6, p2, LU2/c;->c:Lh3/p;

    .line 262
    .line 263
    iput-boolean v5, p2, LU2/c;->d:Z

    .line 264
    .line 265
    iput-object p2, p0, LU2/b;->m:LU2/c;

    .line 266
    .line 267
    const-string p1, "useBestQuality"

    .line 268
    .line 269
    invoke-static {p1, p4}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 270
    .line 271
    .line 272
    move-result p1

    .line 273
    iput-boolean p1, v0, LR1/h;->L:Z

    .line 274
    .line 275
    const-string p1, "enableRenderDuringScale"

    .line 276
    .line 277
    invoke-static {p1, p4}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 278
    .line 279
    .line 280
    move-result p1

    .line 281
    iput-boolean p1, v0, LR1/h;->N:Z

    .line 282
    .line 283
    const-string p1, "thumbnailRatio"

    .line 284
    .line 285
    invoke-interface {p4, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result p3

    .line 289
    if-nez p3, :cond_2

    .line 290
    .line 291
    :cond_1
    move-object p1, v1

    .line 292
    goto :goto_1

    .line 293
    :cond_2
    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    instance-of p3, p1, Ljava/lang/Number;

    .line 298
    .line 299
    if-eqz p3, :cond_1

    .line 300
    .line 301
    check-cast p1, Ljava/lang/Number;

    .line 302
    .line 303
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 304
    .line 305
    .line 306
    move-result p1

    .line 307
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    :goto_1
    if-eqz p1, :cond_3

    .line 312
    .line 313
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 314
    .line 315
    .line 316
    move-result p1

    .line 317
    sput p1, Lk2/a;->c:F

    .line 318
    .line 319
    :cond_3
    const-string p1, "filePath"

    .line 320
    .line 321
    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object p3

    .line 325
    if-eqz p3, :cond_6

    .line 326
    .line 327
    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    check-cast p1, Ljava/lang/String;

    .line 332
    .line 333
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 334
    .line 335
    .line 336
    move-result-object p3

    .line 337
    invoke-virtual {p3}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    if-eqz v1, :cond_4

    .line 342
    .line 343
    invoke-virtual {p3}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 348
    .line 349
    .line 350
    move-result v1

    .line 351
    if-eqz v1, :cond_5

    .line 352
    .line 353
    :cond_4
    new-instance p3, Ljava/io/File;

    .line 354
    .line 355
    invoke-direct {p3, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    invoke-static {p3}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 359
    .line 360
    .line 361
    move-result-object p3

    .line 362
    :cond_5
    new-instance v1, LR1/g;

    .line 363
    .line 364
    new-instance p1, LC1/l;

    .line 365
    .line 366
    const/16 v5, 0x19

    .line 367
    .line 368
    const/4 v6, 0x0

    .line 369
    invoke-direct {p1, v5, v6}, LC1/l;-><init>(IZ)V

    .line 370
    .line 371
    .line 372
    iput-object p3, p1, LC1/l;->l:Ljava/lang/Object;

    .line 373
    .line 374
    invoke-direct {v1, v0, p1}, LR1/g;-><init>(LR1/h;LC1/l;)V

    .line 375
    .line 376
    .line 377
    goto :goto_2

    .line 378
    :cond_6
    const-string p1, "pdfData"

    .line 379
    .line 380
    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object p3

    .line 384
    if-eqz p3, :cond_7

    .line 385
    .line 386
    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    check-cast p1, [B

    .line 391
    .line 392
    new-instance v1, LR1/g;

    .line 393
    .line 394
    new-instance p3, LC1/l;

    .line 395
    .line 396
    const/16 v5, 0x18

    .line 397
    .line 398
    const/4 v6, 0x0

    .line 399
    invoke-direct {p3, v5, v6}, LC1/l;-><init>(IZ)V

    .line 400
    .line 401
    .line 402
    iput-object p1, p3, LC1/l;->l:Ljava/lang/Object;

    .line 403
    .line 404
    invoke-direct {v1, v0, p3}, LR1/g;-><init>(LR1/h;LC1/l;)V

    .line 405
    .line 406
    .line 407
    :cond_7
    :goto_2
    const-string p1, "backgroundColor"

    .line 408
    .line 409
    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object p1

    .line 413
    if-eqz p1, :cond_8

    .line 414
    .line 415
    check-cast p1, Ljava/lang/Number;

    .line 416
    .line 417
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 418
    .line 419
    .line 420
    move-result p1

    .line 421
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 422
    .line 423
    .line 424
    :cond_8
    if-eqz v1, :cond_12

    .line 425
    .line 426
    const-string p1, "enableSwipe"

    .line 427
    .line 428
    invoke-static {p1, p4}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 429
    .line 430
    .line 431
    move-result p1

    .line 432
    iput-boolean p1, v1, LR1/g;->b:Z

    .line 433
    .line 434
    const-string p1, "swipeHorizontal"

    .line 435
    .line 436
    invoke-static {p1, p4}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 437
    .line 438
    .line 439
    move-result p1

    .line 440
    iput-boolean p1, v1, LR1/g;->i:Z

    .line 441
    .line 442
    const-string p1, "password"

    .line 443
    .line 444
    invoke-interface {p4, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    move-result p3

    .line 448
    const-string v0, ""

    .line 449
    .line 450
    if-eqz p3, :cond_9

    .line 451
    .line 452
    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object p1

    .line 456
    check-cast p1, Ljava/lang/String;

    .line 457
    .line 458
    goto :goto_3

    .line 459
    :cond_9
    move-object p1, v0

    .line 460
    :goto_3
    iput-object p1, v1, LR1/g;->k:Ljava/lang/String;

    .line 461
    .line 462
    const-string p1, "nightMode"

    .line 463
    .line 464
    invoke-static {p1, p4}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 465
    .line 466
    .line 467
    move-result p1

    .line 468
    iput-boolean p1, v1, LR1/g;->q:Z

    .line 469
    .line 470
    const-string p1, "autoSpacing"

    .line 471
    .line 472
    invoke-static {p1, p4}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 473
    .line 474
    .line 475
    move-result p1

    .line 476
    iput-boolean p1, v1, LR1/g;->m:Z

    .line 477
    .line 478
    const-string p1, "pageFling"

    .line 479
    .line 480
    invoke-static {p1, p4}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 481
    .line 482
    .line 483
    move-result p1

    .line 484
    iput-boolean p1, v1, LR1/g;->o:Z

    .line 485
    .line 486
    const-string p1, "pageSnap"

    .line 487
    .line 488
    invoke-static {p1, p4}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 489
    .line 490
    .line 491
    move-result p1

    .line 492
    iput-boolean p1, v1, LR1/g;->p:Z

    .line 493
    .line 494
    const-string p1, "fitPolicy"

    .line 495
    .line 496
    invoke-interface {p4, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    move-result p3

    .line 500
    if-eqz p3, :cond_a

    .line 501
    .line 502
    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object p1

    .line 506
    move-object v0, p1

    .line 507
    check-cast v0, Ljava/lang/String;

    .line 508
    .line 509
    :cond_a
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 510
    .line 511
    .line 512
    move-result p1

    .line 513
    const p3, -0x609e5f85

    .line 514
    .line 515
    .line 516
    if-eq p1, p3, :cond_d

    .line 517
    .line 518
    const p3, -0xb6965f4

    .line 519
    .line 520
    .line 521
    if-eq p1, p3, :cond_c

    .line 522
    .line 523
    const p3, 0x330374f2

    .line 524
    .line 525
    .line 526
    if-eq p1, p3, :cond_b

    .line 527
    .line 528
    goto :goto_4

    .line 529
    :cond_b
    const-string p1, "FitPolicy.HEIGHT"

    .line 530
    .line 531
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 532
    .line 533
    .line 534
    move-result p1

    .line 535
    if-eqz p1, :cond_e

    .line 536
    .line 537
    move p1, v2

    .line 538
    goto :goto_5

    .line 539
    :cond_c
    const-string p1, "FitPolicy.BOTH"

    .line 540
    .line 541
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 542
    .line 543
    .line 544
    move-result p1

    .line 545
    if-eqz p1, :cond_e

    .line 546
    .line 547
    const/4 p1, 0x2

    .line 548
    goto :goto_5

    .line 549
    :cond_d
    const-string p1, "FitPolicy.WIDTH"

    .line 550
    .line 551
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    move-result p1

    .line 555
    if-eqz p1, :cond_e

    .line 556
    .line 557
    move p1, v4

    .line 558
    goto :goto_5

    .line 559
    :cond_e
    :goto_4
    const/4 p1, -0x1

    .line 560
    :goto_5
    if-eqz p1, :cond_10

    .line 561
    .line 562
    if-eq p1, v2, :cond_f

    .line 563
    .line 564
    sget-object v3, LY1/a;->m:LY1/a;

    .line 565
    .line 566
    goto :goto_6

    .line 567
    :cond_f
    sget-object v3, LY1/a;->l:LY1/a;

    .line 568
    .line 569
    :cond_10
    :goto_6
    iput-object v3, v1, LR1/g;->n:LY1/a;

    .line 570
    .line 571
    iput-boolean v2, v1, LR1/g;->j:Z

    .line 572
    .line 573
    iput-object p2, v1, LR1/g;->g:LT1/b;

    .line 574
    .line 575
    const-string p1, "enableAntialiasing"

    .line 576
    .line 577
    invoke-static {p1, p4}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 578
    .line 579
    .line 580
    move-result p1

    .line 581
    iput-boolean p1, v1, LR1/g;->l:Z

    .line 582
    .line 583
    const-string p1, "defaultPage"

    .line 584
    .line 585
    invoke-interface {p4, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 586
    .line 587
    .line 588
    move-result p2

    .line 589
    if-eqz p2, :cond_11

    .line 590
    .line 591
    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 592
    .line 593
    .line 594
    move-result-object p1

    .line 595
    check-cast p1, Ljava/lang/Integer;

    .line 596
    .line 597
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 598
    .line 599
    .line 600
    move-result v4

    .line 601
    :cond_11
    iput v4, v1, LR1/g;->h:I

    .line 602
    .line 603
    new-instance p1, LU2/a;

    .line 604
    .line 605
    invoke-direct {p1, p0}, LU2/a;-><init>(LU2/b;)V

    .line 606
    .line 607
    .line 608
    iput-object p1, v1, LR1/g;->d:LU2/a;

    .line 609
    .line 610
    new-instance p1, LU2/a;

    .line 611
    .line 612
    invoke-direct {p1, p0}, LU2/a;-><init>(LU2/b;)V

    .line 613
    .line 614
    .line 615
    iput-object p1, v1, LR1/g;->c:LU2/a;

    .line 616
    .line 617
    new-instance p1, LU2/a;

    .line 618
    .line 619
    invoke-direct {p1, p0}, LU2/a;-><init>(LU2/b;)V

    .line 620
    .line 621
    .line 622
    iput-object p1, v1, LR1/g;->f:LU2/a;

    .line 623
    .line 624
    new-instance p1, LU2/a;

    .line 625
    .line 626
    invoke-direct {p1, p0}, LU2/a;-><init>(LU2/b;)V

    .line 627
    .line 628
    .line 629
    iput-object p1, v1, LR1/g;->e:LU2/a;

    .line 630
    .line 631
    invoke-virtual {v1}, LR1/g;->a()V

    .line 632
    .line 633
    .line 634
    :cond_12
    return-void
.end method

.method public static b(Ljava/lang/String;Ljava/util/Map;)Z
    .locals 1

    .line 1
    invoke-interface {p1, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LU2/b;->l:Lh3/p;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lh3/p;->b(Lh3/n;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final getView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LU2/b;->k:LR1/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final onMethodCall(Lh3/m;Lh3/o;)V
    .locals 9

    .line 1
    iget-object v0, p1, Lh3/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x3

    .line 11
    const/4 v3, 0x2

    .line 12
    const/4 v4, 0x1

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, -0x1

    .line 15
    sparse-switch v1, :sswitch_data_0

    .line 16
    .line 17
    .line 18
    :goto_0
    move v0, v6

    .line 19
    goto :goto_1

    .line 20
    :sswitch_0
    const-string v1, "setPage"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v0, v2

    .line 30
    goto :goto_1

    .line 31
    :sswitch_1
    const-string v1, "pageCount"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move v0, v3

    .line 41
    goto :goto_1

    .line 42
    :sswitch_2
    const-string v1, "currentPage"

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    move v0, v4

    .line 52
    goto :goto_1

    .line 53
    :sswitch_3
    const-string v1, "updateSettings"

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_3

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    move v0, v5

    .line 63
    :goto_1
    iget-object v1, p0, LU2/b;->k:LR1/h;

    .line 64
    .line 65
    packed-switch v0, :pswitch_data_0

    .line 66
    .line 67
    .line 68
    check-cast p2, LM2/f;

    .line 69
    .line 70
    invoke-virtual {p2}, LM2/f;->a()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :pswitch_0
    const-string v0, "page"

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    if-eqz v2, :cond_4

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Ljava/lang/Integer;

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    invoke-virtual {v1, p1}, LR1/h;->k(I)V

    .line 93
    .line 94
    .line 95
    :cond_4
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 96
    .line 97
    check-cast p2, LM2/f;

    .line 98
    .line 99
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :pswitch_1
    invoke-virtual {v1}, LR1/h;->getPageCount()I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p2, LM2/f;

    .line 112
    .line 113
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :pswitch_2
    invoke-virtual {v1}, LR1/h;->getCurrentPage()I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    check-cast p2, LM2/f;

    .line 126
    .line 127
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :pswitch_3
    iget-object p1, p1, Lh3/m;->b:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast p1, Ljava/util/Map;

    .line 134
    .line 135
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result v7

    .line 147
    if-eqz v7, :cond_a

    .line 148
    .line 149
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    check-cast v7, Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 159
    .line 160
    .line 161
    move-result v8

    .line 162
    sparse-switch v8, :sswitch_data_1

    .line 163
    .line 164
    .line 165
    :goto_3
    move v8, v6

    .line 166
    goto :goto_4

    .line 167
    :sswitch_4
    const-string v8, "nightMode"

    .line 168
    .line 169
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v8

    .line 173
    if-nez v8, :cond_5

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_5
    const/4 v8, 0x4

    .line 177
    goto :goto_4

    .line 178
    :sswitch_5
    const-string v8, "pageFling"

    .line 179
    .line 180
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v8

    .line 184
    if-nez v8, :cond_6

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_6
    move v8, v2

    .line 188
    goto :goto_4

    .line 189
    :sswitch_6
    const-string v8, "pageSnap"

    .line 190
    .line 191
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v8

    .line 195
    if-nez v8, :cond_7

    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_7
    move v8, v3

    .line 199
    goto :goto_4

    .line 200
    :sswitch_7
    const-string v8, "preventLinkNavigation"

    .line 201
    .line 202
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v8

    .line 206
    if-nez v8, :cond_8

    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_8
    move v8, v4

    .line 210
    goto :goto_4

    .line 211
    :sswitch_8
    const-string v8, "enableSwipe"

    .line 212
    .line 213
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v8

    .line 217
    if-nez v8, :cond_9

    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_9
    move v8, v5

    .line 221
    :goto_4
    packed-switch v8, :pswitch_data_1

    .line 222
    .line 223
    .line 224
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 225
    .line 226
    const-string p2, "Unknown PDFView setting: "

    .line 227
    .line 228
    invoke-virtual {p2, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw p1

    .line 236
    :pswitch_4
    invoke-static {v7, p1}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    invoke-virtual {v1, v7}, LR1/h;->setNightMode(Z)V

    .line 241
    .line 242
    .line 243
    goto :goto_2

    .line 244
    :pswitch_5
    invoke-static {v7, p1}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    invoke-virtual {v1, v7}, LR1/h;->setPageFling(Z)V

    .line 249
    .line 250
    .line 251
    goto :goto_2

    .line 252
    :pswitch_6
    invoke-static {v7, p1}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 253
    .line 254
    .line 255
    move-result v7

    .line 256
    invoke-virtual {v1, v7}, LR1/h;->setPageSnap(Z)V

    .line 257
    .line 258
    .line 259
    goto :goto_2

    .line 260
    :pswitch_7
    iget-object v8, p0, LU2/b;->m:LU2/c;

    .line 261
    .line 262
    invoke-static {v7, p1}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 263
    .line 264
    .line 265
    move-result v7

    .line 266
    iput-boolean v7, v8, LU2/c;->d:Z

    .line 267
    .line 268
    goto :goto_2

    .line 269
    :pswitch_8
    invoke-static {v7, p1}, LU2/b;->b(Ljava/lang/String;Ljava/util/Map;)Z

    .line 270
    .line 271
    .line 272
    move-result v7

    .line 273
    invoke-virtual {v1, v7}, LR1/h;->setSwipeEnabled(Z)V

    .line 274
    .line 275
    .line 276
    goto/16 :goto_2

    .line 277
    .line 278
    :cond_a
    const/4 p1, 0x0

    .line 279
    check-cast p2, LM2/f;

    .line 280
    .line 281
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    return-void

    .line 285
    :sswitch_data_0
    .sparse-switch
        -0x769f7ff4 -> :sswitch_3
        0x23d42fa8 -> :sswitch_2
        0x33223fc0 -> :sswitch_1
        0x764e9211 -> :sswitch_0
    .end sparse-switch

    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    :sswitch_data_1
    .sparse-switch
        -0x55d1dc89 -> :sswitch_8
        0x30eaeda6 -> :sswitch_7
        0x3339e6f9 -> :sswitch_6
        0x334afc0d -> :sswitch_5
        0x516445db -> :sswitch_4
    .end sparse-switch

    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch
.end method
