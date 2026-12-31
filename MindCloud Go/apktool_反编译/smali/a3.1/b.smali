.class public La3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le0/i;
.implements Ld2/i;
.implements Lh3/b;
.implements Lh3/n;


# instance fields
.field public final synthetic k:I

.field public l:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, La3/b;->k:I

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, La3/b;->l:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, La3/b;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p1, p0, La3/b;->k:I

    iput-object p2, p0, La3/b;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LY2/b;I)V
    .locals 3

    iput p2, p0, La3/b;->k:I

    packed-switch p2, :pswitch_data_0

    .line 5
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p2, La3/b;

    const/16 v0, 0x11

    invoke-direct {p2, v0, p0}, La3/b;-><init>(ILjava/lang/Object;)V

    .line 7
    new-instance v0, Lh3/p;

    const-string v1, "flutter/mousecursor"

    sget-object v2, Lh3/v;->b:Lh3/v;

    invoke-direct {v0, p1, v1, v2}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;Lh3/q;)V

    .line 8
    invoke-virtual {v0, p2}, Lh3/p;->b(Lh3/n;)V

    return-void

    .line 9
    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance p2, La3/b;

    const/16 v0, 0x1c

    invoke-direct {p2, v0, p0}, La3/b;-><init>(ILjava/lang/Object;)V

    .line 11
    new-instance v0, Lh3/p;

    const-string v1, "flutter/spellcheck"

    sget-object v2, Lh3/v;->b:Lh3/v;

    invoke-direct {v0, p1, v1, v2}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;Lh3/q;)V

    .line 12
    invoke-virtual {v0, p2}, Lh3/p;->b(Lh3/n;)V

    return-void

    .line 13
    :pswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance p2, La3/b;

    const/16 v0, 0x1a

    invoke-direct {p2, v0, p0}, La3/b;-><init>(ILjava/lang/Object;)V

    .line 15
    new-instance v0, Lh3/p;

    const-string v1, "flutter/sensitivecontent"

    sget-object v2, Lh3/v;->b:Lh3/v;

    invoke-direct {v0, p1, v1, v2}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;Lh3/q;)V

    .line 16
    invoke-virtual {v0, p2}, Lh3/p;->b(Lh3/n;)V

    return-void

    .line 17
    :pswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    new-instance p2, La3/b;

    const/16 v0, 0x18

    invoke-direct {p2, v0, p0}, La3/b;-><init>(ILjava/lang/Object;)V

    .line 19
    new-instance v0, Lh3/p;

    const-string v1, "flutter/scribe"

    sget-object v2, Lh3/k;->a:Lh3/k;

    invoke-direct {v0, p1, v1, v2}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;Lh3/q;)V

    .line 20
    invoke-virtual {v0, p2}, Lh3/p;->b(Lh3/n;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x19
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public constructor <init>(Lb0/f0;Ld2/g;)V
    .locals 0

    const/16 p2, 0x8

    iput p2, p0, La3/b;->k:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, La3/b;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lh3/f;)V
    .locals 4

    const/16 v0, 0xf

    iput v0, p0, La3/b;->k:I

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    new-instance v0, Ld2/j;

    invoke-direct {v0, p0}, Ld2/j;-><init>(La3/b;)V

    .line 25
    new-instance v1, Lh3/p;

    const-string v2, "flutter/keyboard"

    sget-object v3, Lh3/v;->b:Lh3/v;

    invoke-direct {v1, p1, v2, v3}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;Lh3/q;)V

    .line 26
    invoke-virtual {v1, v0}, Lh3/p;->b(Lh3/n;)V

    return-void
.end method

.method public static f(Ld4/a;)Lg0/b;
    .locals 2

    .line 1
    new-instance v0, LT2/d;

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    invoke-direct {v0, v1}, LT2/d;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance p0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    throw p0
.end method

.method private final q(Lh3/m;Lh3/o;)V
    .locals 37

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v2, v1, La3/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Ld2/j;

    .line 8
    .line 9
    iget-object v3, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v3, Lg3/j;

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    goto/16 :goto_6

    .line 16
    .line 17
    :cond_0
    iget-object v3, v0, Lh3/m;->a:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v0, v0, Lh3/m;->b:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    const/4 v8, 0x3

    .line 29
    const/4 v10, 0x2

    .line 30
    const/4 v11, 0x1

    .line 31
    const/4 v12, 0x0

    .line 32
    const/4 v13, -0x1

    .line 33
    sparse-switch v4, :sswitch_data_0

    .line 34
    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :sswitch_0
    const-string v4, "dispose"

    .line 39
    .line 40
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-nez v3, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 v13, 0x7

    .line 48
    goto :goto_0

    .line 49
    :sswitch_1
    const-string v4, "setDirection"

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_2

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    const/4 v13, 0x6

    .line 59
    goto :goto_0

    .line 60
    :sswitch_2
    const-string v4, "touch"

    .line 61
    .line 62
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-nez v3, :cond_3

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    const/4 v13, 0x5

    .line 70
    goto :goto_0

    .line 71
    :sswitch_3
    const-string v4, "synchronizeToNativeViewHierarchy"

    .line 72
    .line 73
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-nez v3, :cond_4

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    const/4 v13, 0x4

    .line 81
    goto :goto_0

    .line 82
    :sswitch_4
    const-string v4, "clearFocus"

    .line 83
    .line 84
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-nez v3, :cond_5

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_5
    move v13, v8

    .line 92
    goto :goto_0

    .line 93
    :sswitch_5
    const-string v4, "resize"

    .line 94
    .line 95
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-nez v3, :cond_6

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_6
    move v13, v10

    .line 103
    goto :goto_0

    .line 104
    :sswitch_6
    const-string v4, "offset"

    .line 105
    .line 106
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-nez v3, :cond_7

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_7
    move v13, v11

    .line 114
    goto :goto_0

    .line 115
    :sswitch_7
    const-string v4, "create"

    .line 116
    .line 117
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-nez v3, :cond_8

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_8
    move v13, v12

    .line 125
    :goto_0
    const-string v3, "left"

    .line 126
    .line 127
    const-string v4, "top"

    .line 128
    .line 129
    const-string v14, "height"

    .line 130
    .line 131
    const-string v15, "width"

    .line 132
    .line 133
    const-string v5, "direction"

    .line 134
    .line 135
    const-string v6, "id"

    .line 136
    .line 137
    const-string v9, "error"

    .line 138
    .line 139
    const/4 v7, 0x0

    .line 140
    packed-switch v13, :pswitch_data_0

    .line 141
    .line 142
    .line 143
    move-object/from16 v0, p2

    .line 144
    .line 145
    check-cast v0, LM2/f;

    .line 146
    .line 147
    invoke-virtual {v0}, LM2/f;->a()V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :pswitch_0
    check-cast v0, Ljava/util/Map;

    .line 152
    .line 153
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    check-cast v0, Ljava/lang/Integer;

    .line 158
    .line 159
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    :try_start_0
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v2, Lg3/j;

    .line 166
    .line 167
    invoke-interface {v2, v0}, Lg3/j;->T(I)V

    .line 168
    .line 169
    .line 170
    move-object/from16 v0, p2

    .line 171
    .line 172
    check-cast v0, LM2/f;

    .line 173
    .line 174
    invoke-virtual {v0, v7}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 175
    .line 176
    .line 177
    goto/16 :goto_6

    .line 178
    .line 179
    :catch_0
    move-exception v0

    .line 180
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    move-object/from16 v2, p2

    .line 185
    .line 186
    check-cast v2, LM2/f;

    .line 187
    .line 188
    invoke-virtual {v2, v9, v0, v7}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    goto/16 :goto_6

    .line 192
    .line 193
    :pswitch_1
    check-cast v0, Ljava/util/Map;

    .line 194
    .line 195
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    check-cast v3, Ljava/lang/Integer;

    .line 200
    .line 201
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    check-cast v0, Ljava/lang/Integer;

    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    :try_start_1
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast v2, Lg3/j;

    .line 218
    .line 219
    invoke-interface {v2, v3, v0}, Lg3/j;->o(II)V

    .line 220
    .line 221
    .line 222
    move-object/from16 v0, p2

    .line 223
    .line 224
    check-cast v0, LM2/f;

    .line 225
    .line 226
    invoke-virtual {v0, v7}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 227
    .line 228
    .line 229
    goto/16 :goto_6

    .line 230
    .line 231
    :catch_1
    move-exception v0

    .line 232
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    move-object/from16 v2, p2

    .line 237
    .line 238
    check-cast v2, LM2/f;

    .line 239
    .line 240
    invoke-virtual {v2, v9, v0, v7}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    goto/16 :goto_6

    .line 244
    .line 245
    :pswitch_2
    check-cast v0, Ljava/util/List;

    .line 246
    .line 247
    new-instance v19, Lg3/h;

    .line 248
    .line 249
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    check-cast v3, Ljava/lang/Integer;

    .line 254
    .line 255
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 256
    .line 257
    .line 258
    move-result v20

    .line 259
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    move-object/from16 v21, v3

    .line 264
    .line 265
    check-cast v21, Ljava/lang/Number;

    .line 266
    .line 267
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v3

    .line 271
    move-object/from16 v22, v3

    .line 272
    .line 273
    check-cast v22, Ljava/lang/Number;

    .line 274
    .line 275
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v3

    .line 279
    check-cast v3, Ljava/lang/Integer;

    .line 280
    .line 281
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 282
    .line 283
    .line 284
    move-result v23

    .line 285
    const/4 v3, 0x4

    .line 286
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    check-cast v3, Ljava/lang/Integer;

    .line 291
    .line 292
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 293
    .line 294
    .line 295
    move-result v24

    .line 296
    const/4 v3, 0x5

    .line 297
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v25

    .line 301
    const/4 v3, 0x6

    .line 302
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v26

    .line 306
    const/4 v3, 0x7

    .line 307
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    check-cast v3, Ljava/lang/Integer;

    .line 312
    .line 313
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 314
    .line 315
    .line 316
    move-result v27

    .line 317
    const/16 v3, 0x8

    .line 318
    .line 319
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    check-cast v3, Ljava/lang/Integer;

    .line 324
    .line 325
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 326
    .line 327
    .line 328
    move-result v28

    .line 329
    const/16 v3, 0x9

    .line 330
    .line 331
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    check-cast v3, Ljava/lang/Double;

    .line 336
    .line 337
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 338
    .line 339
    .line 340
    move-result-wide v3

    .line 341
    double-to-float v3, v3

    .line 342
    const/16 v4, 0xa

    .line 343
    .line 344
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    check-cast v4, Ljava/lang/Double;

    .line 349
    .line 350
    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    .line 351
    .line 352
    .line 353
    move-result-wide v4

    .line 354
    double-to-float v4, v4

    .line 355
    const/16 v5, 0xb

    .line 356
    .line 357
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v5

    .line 361
    check-cast v5, Ljava/lang/Integer;

    .line 362
    .line 363
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 364
    .line 365
    .line 366
    move-result v31

    .line 367
    const/16 v5, 0xc

    .line 368
    .line 369
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v5

    .line 373
    check-cast v5, Ljava/lang/Integer;

    .line 374
    .line 375
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 376
    .line 377
    .line 378
    move-result v32

    .line 379
    const/16 v5, 0xd

    .line 380
    .line 381
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v5

    .line 385
    check-cast v5, Ljava/lang/Integer;

    .line 386
    .line 387
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 388
    .line 389
    .line 390
    move-result v33

    .line 391
    const/16 v5, 0xe

    .line 392
    .line 393
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v5

    .line 397
    check-cast v5, Ljava/lang/Integer;

    .line 398
    .line 399
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 400
    .line 401
    .line 402
    move-result v34

    .line 403
    const/16 v5, 0xf

    .line 404
    .line 405
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    check-cast v0, Ljava/lang/Number;

    .line 410
    .line 411
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 412
    .line 413
    .line 414
    move-result-wide v35

    .line 415
    move/from16 v29, v3

    .line 416
    .line 417
    move/from16 v30, v4

    .line 418
    .line 419
    invoke-direct/range {v19 .. v36}, Lg3/h;-><init>(ILjava/lang/Number;Ljava/lang/Number;IILjava/lang/Object;Ljava/lang/Object;IIFFIIIIJ)V

    .line 420
    .line 421
    .line 422
    move-object/from16 v0, v19

    .line 423
    .line 424
    :try_start_2
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 425
    .line 426
    check-cast v2, Lg3/j;

    .line 427
    .line 428
    invoke-interface {v2, v0}, Lg3/j;->t(Lg3/h;)V

    .line 429
    .line 430
    .line 431
    move-object/from16 v0, p2

    .line 432
    .line 433
    check-cast v0, LM2/f;

    .line 434
    .line 435
    invoke-virtual {v0, v7}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_2

    .line 436
    .line 437
    .line 438
    goto/16 :goto_6

    .line 439
    .line 440
    :catch_2
    move-exception v0

    .line 441
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    move-object/from16 v2, p2

    .line 446
    .line 447
    check-cast v2, LM2/f;

    .line 448
    .line 449
    invoke-virtual {v2, v9, v0, v7}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 450
    .line 451
    .line 452
    goto/16 :goto_6

    .line 453
    .line 454
    :pswitch_3
    check-cast v0, Ljava/lang/Boolean;

    .line 455
    .line 456
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    :try_start_3
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 461
    .line 462
    check-cast v2, Lg3/j;

    .line 463
    .line 464
    invoke-interface {v2, v0}, Lg3/j;->m(Z)V

    .line 465
    .line 466
    .line 467
    move-object/from16 v0, p2

    .line 468
    .line 469
    check-cast v0, LM2/f;

    .line 470
    .line 471
    invoke-virtual {v0, v7}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_3

    .line 472
    .line 473
    .line 474
    goto/16 :goto_6

    .line 475
    .line 476
    :catch_3
    move-exception v0

    .line 477
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    move-object/from16 v2, p2

    .line 482
    .line 483
    check-cast v2, LM2/f;

    .line 484
    .line 485
    invoke-virtual {v2, v9, v0, v7}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 486
    .line 487
    .line 488
    goto/16 :goto_6

    .line 489
    .line 490
    :pswitch_4
    check-cast v0, Ljava/lang/Integer;

    .line 491
    .line 492
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    :try_start_4
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 497
    .line 498
    check-cast v2, Lg3/j;

    .line 499
    .line 500
    invoke-interface {v2, v0}, Lg3/j;->D(I)V

    .line 501
    .line 502
    .line 503
    move-object/from16 v0, p2

    .line 504
    .line 505
    check-cast v0, LM2/f;

    .line 506
    .line 507
    invoke-virtual {v0, v7}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_4

    .line 508
    .line 509
    .line 510
    goto/16 :goto_6

    .line 511
    .line 512
    :catch_4
    move-exception v0

    .line 513
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    move-object/from16 v2, p2

    .line 518
    .line 519
    check-cast v2, LM2/f;

    .line 520
    .line 521
    invoke-virtual {v2, v9, v0, v7}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 522
    .line 523
    .line 524
    goto/16 :goto_6

    .line 525
    .line 526
    :pswitch_5
    check-cast v0, Ljava/util/Map;

    .line 527
    .line 528
    new-instance v18, Lg3/i;

    .line 529
    .line 530
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object v3

    .line 534
    check-cast v3, Ljava/lang/Integer;

    .line 535
    .line 536
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 537
    .line 538
    .line 539
    move-result v23

    .line 540
    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v3

    .line 544
    check-cast v3, Ljava/lang/Double;

    .line 545
    .line 546
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 547
    .line 548
    .line 549
    move-result-wide v19

    .line 550
    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object v0

    .line 554
    check-cast v0, Ljava/lang/Double;

    .line 555
    .line 556
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 557
    .line 558
    .line 559
    move-result-wide v21

    .line 560
    invoke-direct/range {v18 .. v23}, Lg3/i;-><init>(DDI)V

    .line 561
    .line 562
    .line 563
    move-object/from16 v0, v18

    .line 564
    .line 565
    :try_start_5
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 566
    .line 567
    check-cast v2, Lg3/j;

    .line 568
    .line 569
    new-instance v3, LJ1/f;

    .line 570
    .line 571
    move-object/from16 v4, p2

    .line 572
    .line 573
    check-cast v4, LM2/f;

    .line 574
    .line 575
    const/4 v5, 0x5

    .line 576
    invoke-direct {v3, v4, v5}, LJ1/f;-><init>(LM2/f;I)V

    .line 577
    .line 578
    .line 579
    invoke-interface {v2, v0, v3}, Lg3/j;->L(Lg3/i;LJ1/f;)V
    :try_end_5
    .catch Ljava/lang/IllegalStateException; {:try_start_5 .. :try_end_5} :catch_5

    .line 580
    .line 581
    .line 582
    goto/16 :goto_6

    .line 583
    .line 584
    :catch_5
    move-exception v0

    .line 585
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    move-object/from16 v2, p2

    .line 590
    .line 591
    check-cast v2, LM2/f;

    .line 592
    .line 593
    invoke-virtual {v2, v9, v0, v7}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 594
    .line 595
    .line 596
    goto/16 :goto_6

    .line 597
    .line 598
    :pswitch_6
    check-cast v0, Ljava/util/Map;

    .line 599
    .line 600
    :try_start_6
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 601
    .line 602
    move-object v10, v2

    .line 603
    check-cast v10, Lg3/j;

    .line 604
    .line 605
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v2

    .line 609
    check-cast v2, Ljava/lang/Integer;

    .line 610
    .line 611
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 612
    .line 613
    .line 614
    move-result v15

    .line 615
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 616
    .line 617
    .line 618
    move-result-object v2

    .line 619
    check-cast v2, Ljava/lang/Double;

    .line 620
    .line 621
    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    .line 622
    .line 623
    .line 624
    move-result-wide v11

    .line 625
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v0

    .line 629
    check-cast v0, Ljava/lang/Double;

    .line 630
    .line 631
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 632
    .line 633
    .line 634
    move-result-wide v13

    .line 635
    invoke-interface/range {v10 .. v15}, Lg3/j;->z(DDI)V

    .line 636
    .line 637
    .line 638
    move-object/from16 v0, p2

    .line 639
    .line 640
    check-cast v0, LM2/f;

    .line 641
    .line 642
    invoke-virtual {v0, v7}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_6
    .catch Ljava/lang/IllegalStateException; {:try_start_6 .. :try_end_6} :catch_6

    .line 643
    .line 644
    .line 645
    goto/16 :goto_6

    .line 646
    .line 647
    :catch_6
    move-exception v0

    .line 648
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v0

    .line 652
    move-object/from16 v2, p2

    .line 653
    .line 654
    check-cast v2, LM2/f;

    .line 655
    .line 656
    invoke-virtual {v2, v9, v0, v7}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 657
    .line 658
    .line 659
    goto/16 :goto_6

    .line 660
    .line 661
    :pswitch_7
    const-string v8, "hybridFallback"

    .line 662
    .line 663
    check-cast v0, Ljava/util/Map;

    .line 664
    .line 665
    const-string v13, "hybrid"

    .line 666
    .line 667
    invoke-interface {v0, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 668
    .line 669
    .line 670
    move-result v16

    .line 671
    if-eqz v16, :cond_9

    .line 672
    .line 673
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v13

    .line 677
    check-cast v13, Ljava/lang/Boolean;

    .line 678
    .line 679
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 680
    .line 681
    .line 682
    move-result v13

    .line 683
    if-eqz v13, :cond_9

    .line 684
    .line 685
    move v13, v11

    .line 686
    goto :goto_1

    .line 687
    :cond_9
    move v13, v12

    .line 688
    :goto_1
    const-string v10, "params"

    .line 689
    .line 690
    invoke-interface {v0, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 691
    .line 692
    .line 693
    move-result v16

    .line 694
    if-eqz v16, :cond_a

    .line 695
    .line 696
    invoke-interface {v0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 697
    .line 698
    .line 699
    move-result-object v10

    .line 700
    check-cast v10, [B

    .line 701
    .line 702
    invoke-static {v10}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 703
    .line 704
    .line 705
    move-result-object v10

    .line 706
    move-object/from16 v29, v10

    .line 707
    .line 708
    goto :goto_2

    .line 709
    :cond_a
    move-object/from16 v29, v7

    .line 710
    .line 711
    :goto_2
    :try_start_7
    iget-object v10, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 712
    .line 713
    check-cast v10, Lg3/j;

    .line 714
    .line 715
    invoke-interface {v10}, Lg3/j;->Z()Z

    .line 716
    .line 717
    .line 718
    move-result v10
    :try_end_7
    .catch Ljava/lang/IllegalStateException; {:try_start_7 .. :try_end_7} :catch_7

    .line 719
    const-string v11, "viewType"

    .line 720
    .line 721
    if-eqz v10, :cond_b

    .line 722
    .line 723
    :try_start_8
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v3

    .line 727
    check-cast v3, Ljava/lang/Integer;

    .line 728
    .line 729
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 730
    .line 731
    .line 732
    move-result v17

    .line 733
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    move-object/from16 v18, v3

    .line 738
    .line 739
    check-cast v18, Ljava/lang/String;

    .line 740
    .line 741
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 742
    .line 743
    .line 744
    move-result-object v0

    .line 745
    check-cast v0, Ljava/lang/Integer;

    .line 746
    .line 747
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 748
    .line 749
    .line 750
    move-result v27

    .line 751
    new-instance v16, Lg3/g;

    .line 752
    .line 753
    const-wide/16 v25, 0x0

    .line 754
    .line 755
    const/16 v28, 0x0

    .line 756
    .line 757
    const-wide/16 v19, 0x0

    .line 758
    .line 759
    const-wide/16 v21, 0x0

    .line 760
    .line 761
    const-wide/16 v23, 0x0

    .line 762
    .line 763
    invoke-direct/range {v16 .. v29}, Lg3/g;-><init>(ILjava/lang/String;DDDDIILjava/nio/ByteBuffer;)V

    .line 764
    .line 765
    .line 766
    move-object/from16 v0, v16

    .line 767
    .line 768
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 769
    .line 770
    check-cast v2, Lg3/j;

    .line 771
    .line 772
    invoke-interface {v2, v0}, Lg3/j;->w(Lg3/g;)V

    .line 773
    .line 774
    .line 775
    move-object/from16 v0, p2

    .line 776
    .line 777
    check-cast v0, LM2/f;

    .line 778
    .line 779
    invoke-virtual {v0, v7}, LM2/f;->c(Ljava/lang/Object;)V

    .line 780
    .line 781
    .line 782
    goto/16 :goto_6

    .line 783
    .line 784
    :catch_7
    move-exception v0

    .line 785
    goto/16 :goto_5

    .line 786
    .line 787
    :cond_b
    if-eqz v13, :cond_c

    .line 788
    .line 789
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v3

    .line 793
    check-cast v3, Ljava/lang/Integer;

    .line 794
    .line 795
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 796
    .line 797
    .line 798
    move-result v17

    .line 799
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 800
    .line 801
    .line 802
    move-result-object v3

    .line 803
    move-object/from16 v18, v3

    .line 804
    .line 805
    check-cast v18, Ljava/lang/String;

    .line 806
    .line 807
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 808
    .line 809
    .line 810
    move-result-object v0

    .line 811
    check-cast v0, Ljava/lang/Integer;

    .line 812
    .line 813
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 814
    .line 815
    .line 816
    move-result v27

    .line 817
    new-instance v16, Lg3/g;

    .line 818
    .line 819
    const-wide/16 v25, 0x0

    .line 820
    .line 821
    const/16 v28, 0x3

    .line 822
    .line 823
    const-wide/16 v19, 0x0

    .line 824
    .line 825
    const-wide/16 v21, 0x0

    .line 826
    .line 827
    const-wide/16 v23, 0x0

    .line 828
    .line 829
    invoke-direct/range {v16 .. v29}, Lg3/g;-><init>(ILjava/lang/String;DDDDIILjava/nio/ByteBuffer;)V

    .line 830
    .line 831
    .line 832
    move-object/from16 v0, v16

    .line 833
    .line 834
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 835
    .line 836
    check-cast v2, Lg3/j;

    .line 837
    .line 838
    invoke-interface {v2, v0}, Lg3/j;->Y(Lg3/g;)V

    .line 839
    .line 840
    .line 841
    move-object/from16 v0, p2

    .line 842
    .line 843
    check-cast v0, LM2/f;

    .line 844
    .line 845
    invoke-virtual {v0, v7}, LM2/f;->c(Ljava/lang/Object;)V

    .line 846
    .line 847
    .line 848
    goto/16 :goto_6

    .line 849
    .line 850
    :cond_c
    invoke-interface {v0, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 851
    .line 852
    .line 853
    move-result v10

    .line 854
    if-eqz v10, :cond_d

    .line 855
    .line 856
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 857
    .line 858
    .line 859
    move-result-object v8

    .line 860
    check-cast v8, Ljava/lang/Boolean;

    .line 861
    .line 862
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 863
    .line 864
    .line 865
    move-result v8

    .line 866
    if-eqz v8, :cond_d

    .line 867
    .line 868
    const/4 v12, 0x1

    .line 869
    :cond_d
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 870
    .line 871
    .line 872
    move-result-object v6

    .line 873
    check-cast v6, Ljava/lang/Integer;

    .line 874
    .line 875
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 876
    .line 877
    .line 878
    move-result v17

    .line 879
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 880
    .line 881
    .line 882
    move-result-object v6

    .line 883
    move-object/from16 v18, v6

    .line 884
    .line 885
    check-cast v18, Ljava/lang/String;

    .line 886
    .line 887
    invoke-interface {v0, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 888
    .line 889
    .line 890
    move-result v6

    .line 891
    const-wide/16 v10, 0x0

    .line 892
    .line 893
    if-eqz v6, :cond_e

    .line 894
    .line 895
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 896
    .line 897
    .line 898
    move-result-object v4

    .line 899
    check-cast v4, Ljava/lang/Double;

    .line 900
    .line 901
    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    .line 902
    .line 903
    .line 904
    move-result-wide v19

    .line 905
    goto :goto_3

    .line 906
    :cond_e
    move-wide/from16 v19, v10

    .line 907
    .line 908
    :goto_3
    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 909
    .line 910
    .line 911
    move-result v4

    .line 912
    if-eqz v4, :cond_f

    .line 913
    .line 914
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 915
    .line 916
    .line 917
    move-result-object v3

    .line 918
    check-cast v3, Ljava/lang/Double;

    .line 919
    .line 920
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 921
    .line 922
    .line 923
    move-result-wide v10

    .line 924
    :cond_f
    move-wide/from16 v21, v10

    .line 925
    .line 926
    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 927
    .line 928
    .line 929
    move-result-object v3

    .line 930
    check-cast v3, Ljava/lang/Double;

    .line 931
    .line 932
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 933
    .line 934
    .line 935
    move-result-wide v23

    .line 936
    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 937
    .line 938
    .line 939
    move-result-object v3

    .line 940
    check-cast v3, Ljava/lang/Double;

    .line 941
    .line 942
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 943
    .line 944
    .line 945
    move-result-wide v25

    .line 946
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 947
    .line 948
    .line 949
    move-result-object v0

    .line 950
    check-cast v0, Ljava/lang/Integer;

    .line 951
    .line 952
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 953
    .line 954
    .line 955
    move-result v27

    .line 956
    const/4 v0, 0x1

    .line 957
    new-instance v16, Lg3/g;

    .line 958
    .line 959
    if-eqz v12, :cond_10

    .line 960
    .line 961
    const/16 v28, 0x2

    .line 962
    .line 963
    goto :goto_4

    .line 964
    :cond_10
    move/from16 v28, v0

    .line 965
    .line 966
    :goto_4
    invoke-direct/range {v16 .. v29}, Lg3/g;-><init>(ILjava/lang/String;DDDDIILjava/nio/ByteBuffer;)V

    .line 967
    .line 968
    .line 969
    move-object/from16 v0, v16

    .line 970
    .line 971
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 972
    .line 973
    check-cast v2, Lg3/j;

    .line 974
    .line 975
    invoke-interface {v2, v0}, Lg3/j;->k(Lg3/g;)J

    .line 976
    .line 977
    .line 978
    move-result-wide v2

    .line 979
    const-wide/16 v4, -0x2

    .line 980
    .line 981
    cmp-long v0, v2, v4

    .line 982
    .line 983
    if-nez v0, :cond_12

    .line 984
    .line 985
    if-eqz v12, :cond_11

    .line 986
    .line 987
    move-object/from16 v0, p2

    .line 988
    .line 989
    check-cast v0, LM2/f;

    .line 990
    .line 991
    invoke-virtual {v0, v7}, LM2/f;->c(Ljava/lang/Object;)V

    .line 992
    .line 993
    .line 994
    goto :goto_6

    .line 995
    :cond_11
    new-instance v0, Ljava/lang/AssertionError;

    .line 996
    .line 997
    const-string v2, "Platform view attempted to fall back to hybrid mode when not requested."

    .line 998
    .line 999
    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 1000
    .line 1001
    .line 1002
    throw v0

    .line 1003
    :cond_12
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v0

    .line 1007
    move-object/from16 v2, p2

    .line 1008
    .line 1009
    check-cast v2, LM2/f;

    .line 1010
    .line 1011
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_8
    .catch Ljava/lang/IllegalStateException; {:try_start_8 .. :try_end_8} :catch_7

    .line 1012
    .line 1013
    .line 1014
    goto :goto_6

    .line 1015
    :goto_5
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v0

    .line 1019
    move-object/from16 v2, p2

    .line 1020
    .line 1021
    check-cast v2, LM2/f;

    .line 1022
    .line 1023
    invoke-virtual {v2, v9, v0, v7}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1024
    .line 1025
    .line 1026
    :goto_6
    return-void

    .line 1027
    :sswitch_data_0
    .sparse-switch
        -0x509a5f04 -> :sswitch_7
        -0x3cc89b6d -> :sswitch_6
        -0x37b2634c -> :sswitch_5
        -0x2d106975 -> :sswitch_4
        -0x126acbb2 -> :sswitch_3
        0x696df3f -> :sswitch_2
        0x2261393d -> :sswitch_1
        0x63a5261f -> :sswitch_0
    .end sparse-switch

    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    :pswitch_data_0
    .packed-switch 0x0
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

.method private final r(Lh3/m;Lh3/o;)V
    .locals 32

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v2, v1, La3/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Ld2/j;

    .line 8
    .line 9
    iget-object v3, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v3, Lio/flutter/plugin/platform/o;

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    goto/16 :goto_4

    .line 16
    .line 17
    :cond_0
    iget-object v3, v0, Lh3/m;->a:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v0, v0, Lh3/m;->b:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    const/4 v5, 0x5

    .line 29
    const/4 v6, 0x4

    .line 30
    const/4 v7, 0x3

    .line 31
    const/4 v8, 0x2

    .line 32
    const/4 v9, 0x1

    .line 33
    const/4 v10, 0x0

    .line 34
    const/4 v11, -0x1

    .line 35
    sparse-switch v4, :sswitch_data_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :sswitch_0
    const-string v4, "dispose"

    .line 40
    .line 41
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    move v11, v5

    .line 49
    goto :goto_0

    .line 50
    :sswitch_1
    const-string v4, "isSurfaceControlEnabled"

    .line 51
    .line 52
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-nez v3, :cond_2

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    move v11, v6

    .line 60
    goto :goto_0

    .line 61
    :sswitch_2
    const-string v4, "setDirection"

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-nez v3, :cond_3

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    move v11, v7

    .line 71
    goto :goto_0

    .line 72
    :sswitch_3
    const-string v4, "touch"

    .line 73
    .line 74
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-nez v3, :cond_4

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_4
    move v11, v8

    .line 82
    goto :goto_0

    .line 83
    :sswitch_4
    const-string v4, "clearFocus"

    .line 84
    .line 85
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-nez v3, :cond_5

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_5
    move v11, v9

    .line 93
    goto :goto_0

    .line 94
    :sswitch_5
    const-string v4, "create"

    .line 95
    .line 96
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-nez v3, :cond_6

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_6
    move v11, v10

    .line 104
    :goto_0
    const-string v3, "direction"

    .line 105
    .line 106
    const-string v4, "id"

    .line 107
    .line 108
    const-string v12, "error"

    .line 109
    .line 110
    const/4 v13, 0x0

    .line 111
    packed-switch v11, :pswitch_data_0

    .line 112
    .line 113
    .line 114
    move-object/from16 v0, p2

    .line 115
    .line 116
    check-cast v0, LM2/f;

    .line 117
    .line 118
    invoke-virtual {v0}, LM2/f;->a()V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :pswitch_0
    check-cast v0, Ljava/util/Map;

    .line 123
    .line 124
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Ljava/lang/Integer;

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    :try_start_0
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v2, Lio/flutter/plugin/platform/o;

    .line 137
    .line 138
    invoke-virtual {v2, v0}, Lio/flutter/plugin/platform/o;->T(I)V

    .line 139
    .line 140
    .line 141
    move-object/from16 v0, p2

    .line 142
    .line 143
    check-cast v0, LM2/f;

    .line 144
    .line 145
    invoke-virtual {v0, v13}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 146
    .line 147
    .line 148
    goto/16 :goto_4

    .line 149
    .line 150
    :catch_0
    move-exception v0

    .line 151
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    move-object/from16 v2, p2

    .line 156
    .line 157
    check-cast v2, LM2/f;

    .line 158
    .line 159
    invoke-virtual {v2, v12, v0, v13}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    goto/16 :goto_4

    .line 163
    .line 164
    :pswitch_1
    iget-object v0, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 167
    .line 168
    iget-object v0, v0, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v0, Lio/flutter/plugin/platform/r;

    .line 171
    .line 172
    iget-object v0, v0, Lio/flutter/plugin/platform/r;->o:Lio/flutter/embedding/engine/FlutterJNI;

    .line 173
    .line 174
    if-nez v0, :cond_7

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_7
    invoke-virtual {v0}, Lio/flutter/embedding/engine/FlutterJNI;->IsSurfaceControlEnabled()Z

    .line 178
    .line 179
    .line 180
    move-result v10

    .line 181
    :goto_1
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    move-object/from16 v2, p2

    .line 186
    .line 187
    check-cast v2, LM2/f;

    .line 188
    .line 189
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :pswitch_2
    check-cast v0, Ljava/util/Map;

    .line 194
    .line 195
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    check-cast v4, Ljava/lang/Integer;

    .line 200
    .line 201
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    check-cast v0, Ljava/lang/Integer;

    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    :try_start_1
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast v2, Lio/flutter/plugin/platform/o;

    .line 218
    .line 219
    invoke-virtual {v2, v4, v0}, Lio/flutter/plugin/platform/o;->o(II)V

    .line 220
    .line 221
    .line 222
    move-object/from16 v0, p2

    .line 223
    .line 224
    check-cast v0, LM2/f;

    .line 225
    .line 226
    invoke-virtual {v0, v13}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 227
    .line 228
    .line 229
    goto/16 :goto_4

    .line 230
    .line 231
    :catch_1
    move-exception v0

    .line 232
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    move-object/from16 v2, p2

    .line 237
    .line 238
    check-cast v2, LM2/f;

    .line 239
    .line 240
    invoke-virtual {v2, v12, v0, v13}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    goto/16 :goto_4

    .line 244
    .line 245
    :pswitch_3
    check-cast v0, Ljava/util/List;

    .line 246
    .line 247
    new-instance v14, Lg3/h;

    .line 248
    .line 249
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    check-cast v3, Ljava/lang/Integer;

    .line 254
    .line 255
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 256
    .line 257
    .line 258
    move-result v15

    .line 259
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    move-object/from16 v16, v3

    .line 264
    .line 265
    check-cast v16, Ljava/lang/Number;

    .line 266
    .line 267
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v3

    .line 271
    move-object/from16 v17, v3

    .line 272
    .line 273
    check-cast v17, Ljava/lang/Number;

    .line 274
    .line 275
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v3

    .line 279
    check-cast v3, Ljava/lang/Integer;

    .line 280
    .line 281
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 282
    .line 283
    .line 284
    move-result v18

    .line 285
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    check-cast v3, Ljava/lang/Integer;

    .line 290
    .line 291
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 292
    .line 293
    .line 294
    move-result v19

    .line 295
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v20

    .line 299
    const/4 v3, 0x6

    .line 300
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v21

    .line 304
    const/4 v3, 0x7

    .line 305
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    check-cast v3, Ljava/lang/Integer;

    .line 310
    .line 311
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 312
    .line 313
    .line 314
    move-result v22

    .line 315
    const/16 v3, 0x8

    .line 316
    .line 317
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v3

    .line 321
    check-cast v3, Ljava/lang/Integer;

    .line 322
    .line 323
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 324
    .line 325
    .line 326
    move-result v23

    .line 327
    const/16 v3, 0x9

    .line 328
    .line 329
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v3

    .line 333
    check-cast v3, Ljava/lang/Double;

    .line 334
    .line 335
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 336
    .line 337
    .line 338
    move-result-wide v3

    .line 339
    double-to-float v3, v3

    .line 340
    const/16 v4, 0xa

    .line 341
    .line 342
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    check-cast v4, Ljava/lang/Double;

    .line 347
    .line 348
    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    .line 349
    .line 350
    .line 351
    move-result-wide v4

    .line 352
    double-to-float v4, v4

    .line 353
    const/16 v5, 0xb

    .line 354
    .line 355
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v5

    .line 359
    check-cast v5, Ljava/lang/Integer;

    .line 360
    .line 361
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 362
    .line 363
    .line 364
    move-result v26

    .line 365
    const/16 v5, 0xc

    .line 366
    .line 367
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v5

    .line 371
    check-cast v5, Ljava/lang/Integer;

    .line 372
    .line 373
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 374
    .line 375
    .line 376
    move-result v27

    .line 377
    const/16 v5, 0xd

    .line 378
    .line 379
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v5

    .line 383
    check-cast v5, Ljava/lang/Integer;

    .line 384
    .line 385
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 386
    .line 387
    .line 388
    move-result v28

    .line 389
    const/16 v5, 0xe

    .line 390
    .line 391
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v5

    .line 395
    check-cast v5, Ljava/lang/Integer;

    .line 396
    .line 397
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 398
    .line 399
    .line 400
    move-result v29

    .line 401
    const/16 v5, 0xf

    .line 402
    .line 403
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    check-cast v0, Ljava/lang/Number;

    .line 408
    .line 409
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 410
    .line 411
    .line 412
    move-result-wide v30

    .line 413
    move/from16 v24, v3

    .line 414
    .line 415
    move/from16 v25, v4

    .line 416
    .line 417
    invoke-direct/range {v14 .. v31}, Lg3/h;-><init>(ILjava/lang/Number;Ljava/lang/Number;IILjava/lang/Object;Ljava/lang/Object;IIFFIIIIJ)V

    .line 418
    .line 419
    .line 420
    :try_start_2
    iget-object v0, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 421
    .line 422
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 423
    .line 424
    invoke-virtual {v0, v14}, Lio/flutter/plugin/platform/o;->t(Lg3/h;)V

    .line 425
    .line 426
    .line 427
    move-object/from16 v0, p2

    .line 428
    .line 429
    check-cast v0, LM2/f;

    .line 430
    .line 431
    invoke-virtual {v0, v13}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_2

    .line 432
    .line 433
    .line 434
    goto/16 :goto_4

    .line 435
    .line 436
    :catch_2
    move-exception v0

    .line 437
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    move-object/from16 v2, p2

    .line 442
    .line 443
    check-cast v2, LM2/f;

    .line 444
    .line 445
    invoke-virtual {v2, v12, v0, v13}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 446
    .line 447
    .line 448
    goto/16 :goto_4

    .line 449
    .line 450
    :pswitch_4
    check-cast v0, Ljava/lang/Integer;

    .line 451
    .line 452
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 453
    .line 454
    .line 455
    move-result v0

    .line 456
    :try_start_3
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 457
    .line 458
    check-cast v2, Lio/flutter/plugin/platform/o;

    .line 459
    .line 460
    invoke-virtual {v2, v0}, Lio/flutter/plugin/platform/o;->D(I)V

    .line 461
    .line 462
    .line 463
    move-object/from16 v0, p2

    .line 464
    .line 465
    check-cast v0, LM2/f;

    .line 466
    .line 467
    invoke-virtual {v0, v13}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_3

    .line 468
    .line 469
    .line 470
    goto/16 :goto_4

    .line 471
    .line 472
    :catch_3
    move-exception v0

    .line 473
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v0

    .line 477
    move-object/from16 v2, p2

    .line 478
    .line 479
    check-cast v2, LM2/f;

    .line 480
    .line 481
    invoke-virtual {v2, v12, v0, v13}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 482
    .line 483
    .line 484
    goto/16 :goto_4

    .line 485
    .line 486
    :pswitch_5
    check-cast v0, Ljava/util/Map;

    .line 487
    .line 488
    const-string v5, "params"

    .line 489
    .line 490
    invoke-interface {v0, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    move-result v6

    .line 494
    if-eqz v6, :cond_8

    .line 495
    .line 496
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v5

    .line 500
    check-cast v5, [B

    .line 501
    .line 502
    invoke-static {v5}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 503
    .line 504
    .line 505
    move-result-object v5

    .line 506
    goto :goto_2

    .line 507
    :cond_8
    move-object v5, v13

    .line 508
    :goto_2
    :try_start_4
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v4

    .line 512
    check-cast v4, Ljava/lang/Integer;

    .line 513
    .line 514
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 515
    .line 516
    .line 517
    move-result v4

    .line 518
    const-string v6, "viewType"

    .line 519
    .line 520
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v6

    .line 524
    check-cast v6, Ljava/lang/String;

    .line 525
    .line 526
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    check-cast v0, Ljava/lang/Integer;

    .line 531
    .line 532
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 533
    .line 534
    .line 535
    move-result v0

    .line 536
    iget-object v2, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 537
    .line 538
    check-cast v2, Lio/flutter/plugin/platform/o;

    .line 539
    .line 540
    iget-object v2, v2, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 541
    .line 542
    check-cast v2, Lio/flutter/plugin/platform/r;

    .line 543
    .line 544
    iget-object v3, v2, Lio/flutter/plugin/platform/r;->k:Lio/flutter/plugin/platform/o;

    .line 545
    .line 546
    iget-object v3, v3, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 547
    .line 548
    check-cast v3, Ljava/util/HashMap;

    .line 549
    .line 550
    invoke-virtual {v3, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object v3

    .line 554
    check-cast v3, Lio/flutter/plugin/platform/h;

    .line 555
    .line 556
    if-eqz v3, :cond_b

    .line 557
    .line 558
    if-eqz v5, :cond_9

    .line 559
    .line 560
    iget-object v6, v3, Lio/flutter/plugin/platform/h;->a:Lh3/l;

    .line 561
    .line 562
    invoke-interface {v6, v5}, Lh3/l;->b(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v5

    .line 566
    goto :goto_3

    .line 567
    :cond_9
    move-object v5, v13

    .line 568
    :goto_3
    iget-object v6, v2, Lio/flutter/plugin/platform/r;->m:LW2/d;

    .line 569
    .line 570
    invoke-virtual {v3, v6, v4, v5}, Lio/flutter/plugin/platform/h;->a(Landroid/content/Context;ILjava/lang/Object;)Lio/flutter/plugin/platform/g;

    .line 571
    .line 572
    .line 573
    move-result-object v3

    .line 574
    invoke-interface {v3}, Lio/flutter/plugin/platform/g;->getView()Landroid/view/View;

    .line 575
    .line 576
    .line 577
    move-result-object v5

    .line 578
    if-eqz v5, :cond_a

    .line 579
    .line 580
    invoke-virtual {v5, v0}, Landroid/view/View;->setLayoutDirection(I)V

    .line 581
    .line 582
    .line 583
    iget-object v0, v2, Lio/flutter/plugin/platform/r;->s:Landroid/util/SparseArray;

    .line 584
    .line 585
    invoke-virtual {v0, v4, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 586
    .line 587
    .line 588
    move-object/from16 v0, p2

    .line 589
    .line 590
    check-cast v0, LM2/f;

    .line 591
    .line 592
    invoke-virtual {v0, v13}, LM2/f;->c(Ljava/lang/Object;)V

    .line 593
    .line 594
    .line 595
    goto :goto_4

    .line 596
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 597
    .line 598
    const-string v2, "PlatformView#getView() returned null, but an Android view reference was expected."

    .line 599
    .line 600
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 601
    .line 602
    .line 603
    throw v0

    .line 604
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 605
    .line 606
    new-instance v2, Ljava/lang/StringBuilder;

    .line 607
    .line 608
    const-string v3, "Trying to create a platform view of unregistered type: "

    .line 609
    .line 610
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 614
    .line 615
    .line 616
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v2

    .line 620
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 621
    .line 622
    .line 623
    throw v0
    :try_end_4
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_4

    .line 624
    :catch_4
    move-exception v0

    .line 625
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 626
    .line 627
    .line 628
    move-result-object v0

    .line 629
    move-object/from16 v2, p2

    .line 630
    .line 631
    check-cast v2, LM2/f;

    .line 632
    .line 633
    invoke-virtual {v2, v12, v0, v13}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 634
    .line 635
    .line 636
    :goto_4
    return-void

    .line 637
    :sswitch_data_0
    .sparse-switch
        -0x509a5f04 -> :sswitch_5
        -0x2d106975 -> :sswitch_4
        0x696df3f -> :sswitch_3
        0x2261393d -> :sswitch_2
        0x2cc8f227 -> :sswitch_1
        0x63a5261f -> :sswitch_0
    .end sparse-switch

    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final t(Lh3/m;Lh3/o;)V
    .locals 6

    .line 1
    iget-object v0, p0, La3/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, La3/b;

    .line 4
    .line 5
    iget-object v1, v0, La3/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ld2/j;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    iget-object p1, p1, Lh3/m;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, -0x1

    .line 25
    sparse-switch v1, :sswitch_data_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :sswitch_0
    const-string v1, "Scribe.isStylusHandwritingAvailable"

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v4, 0x2

    .line 39
    goto :goto_0

    .line 40
    :sswitch_1
    const-string v1, "Scribe.startStylusHandwriting"

    .line 41
    .line 42
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    move v4, v2

    .line 50
    goto :goto_0

    .line 51
    :sswitch_2
    const-string v1, "Scribe.isFeatureAvailable"

    .line 52
    .line 53
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_3

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    move v4, v3

    .line 61
    :goto_0
    const/16 p1, 0x22

    .line 62
    .line 63
    const-string v1, "error"

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    packed-switch v4, :pswitch_data_0

    .line 67
    .line 68
    .line 69
    check-cast p2, LM2/f;

    .line 70
    .line 71
    invoke-virtual {p2}, LM2/f;->a()V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :pswitch_0
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 76
    .line 77
    if-ge v2, p1, :cond_4

    .line 78
    .line 79
    const-string p1, "Requires API level 34 or higher."

    .line 80
    .line 81
    check-cast p2, LM2/f;

    .line 82
    .line 83
    invoke-virtual {p2, v1, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_2

    .line 87
    .line 88
    :cond_4
    :try_start_0
    iget-object p1, v0, La3/b;->l:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p1, Ld2/j;

    .line 91
    .line 92
    iget-object p1, p1, Ld2/j;->l:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    .line 95
    .line 96
    invoke-static {p1}, LE/f0;->q(Landroid/view/inputmethod/InputMethodManager;)Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    move-object v0, p2

    .line 105
    check-cast v0, LM2/f;

    .line 106
    .line 107
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    .line 109
    .line 110
    goto :goto_2

    .line 111
    :catch_0
    move-exception p1

    .line 112
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p2, LM2/f;

    .line 117
    .line 118
    invoke-virtual {p2, v1, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :pswitch_1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 123
    .line 124
    const/16 v2, 0x21

    .line 125
    .line 126
    if-ge p1, v2, :cond_5

    .line 127
    .line 128
    const-string p1, "Requires API level 33 or higher."

    .line 129
    .line 130
    check-cast p2, LM2/f;

    .line 131
    .line 132
    invoke-virtual {p2, v1, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_5
    :try_start_1
    iget-object p1, v0, La3/b;->l:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast p1, Ld2/j;

    .line 139
    .line 140
    iget-object v0, p1, Ld2/j;->l:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 143
    .line 144
    iget-object p1, p1, Ld2/j;->m:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast p1, Landroid/view/View;

    .line 147
    .line 148
    invoke-static {v0, p1}, LA2/b;->v(Landroid/view/inputmethod/InputMethodManager;Landroid/view/View;)V

    .line 149
    .line 150
    .line 151
    move-object p1, p2

    .line 152
    check-cast p1, LM2/f;

    .line 153
    .line 154
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :catch_1
    move-exception p1

    .line 159
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    check-cast p2, LM2/f;

    .line 164
    .line 165
    invoke-virtual {p2, v1, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :pswitch_2
    :try_start_2
    iget-object v0, v0, La3/b;->l:Ljava/lang/Object;

    .line 170
    .line 171
    check-cast v0, Ld2/j;

    .line 172
    .line 173
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 174
    .line 175
    if-lt v4, p1, :cond_6

    .line 176
    .line 177
    iget-object p1, v0, Ld2/j;->l:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    .line 180
    .line 181
    invoke-static {p1}, LE/f0;->q(Landroid/view/inputmethod/InputMethodManager;)Z

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    if-eqz p1, :cond_7

    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    :cond_7
    move v2, v3

    .line 192
    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    move-object v0, p2

    .line 197
    check-cast v0, LM2/f;

    .line 198
    .line 199
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_2

    .line 200
    .line 201
    .line 202
    goto :goto_2

    .line 203
    :catch_2
    move-exception p1

    .line 204
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    check-cast p2, LM2/f;

    .line 209
    .line 210
    invoke-virtual {p2, v1, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :goto_2
    return-void

    .line 214
    nop

    .line 215
    :sswitch_data_0
    .sparse-switch
        -0x2a11fcff -> :sswitch_2
        0x68dc8e5d -> :sswitch_1
        0x7e58a2bc -> :sswitch_0
    .end sparse-switch

    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final u(Lh3/m;Lh3/o;)V
    .locals 7

    .line 1
    iget-object v0, p0, La3/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, La3/b;

    .line 4
    .line 5
    iget-object v1, v0, La3/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lc0/k;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_5

    .line 12
    .line 13
    :cond_0
    iget-object v1, p1, Lh3/m;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x2

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x1

    .line 25
    const/4 v6, -0x1

    .line 26
    sparse-switch v2, :sswitch_data_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :sswitch_0
    const-string v2, "SensitiveContent.isSupported"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move v6, v3

    .line 40
    goto :goto_0

    .line 41
    :sswitch_1
    const-string v2, "SensitiveContent.setContentSensitivity"

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    move v6, v5

    .line 51
    goto :goto_0

    .line 52
    :sswitch_2
    const-string v2, "SensitiveContent.getContentSensitivity"

    .line 53
    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_3

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    move v6, v4

    .line 62
    :goto_0
    const/4 v1, 0x0

    .line 63
    const-string v2, "error"

    .line 64
    .line 65
    packed-switch v6, :pswitch_data_0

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
    iget-object p1, v0, La3/b;->l:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p1, Lc0/k;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 82
    .line 83
    const/16 v0, 0x23

    .line 84
    .line 85
    if-lt p1, v0, :cond_4

    .line 86
    .line 87
    move v4, v5

    .line 88
    :cond_4
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p2, LM2/f;

    .line 93
    .line 94
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :pswitch_1
    iget-object p1, p1, Lh3/m;->b:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast p1, Ljava/lang/Integer;

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    :try_start_0
    iget-object v0, v0, La3/b;->l:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v0, Lc0/k;

    .line 109
    .line 110
    if-eqz p1, :cond_7

    .line 111
    .line 112
    if-eq p1, v5, :cond_6

    .line 113
    .line 114
    if-ne p1, v3, :cond_5

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 118
    .line 119
    const-string v3, "contentSensitivityIndex "

    .line 120
    .line 121
    const-string v4, " not known to the SensitiveContentChannel."

    .line 122
    .line 123
    invoke-static {v3, p1, v4}, LA2/j;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw v0

    .line 131
    :cond_6
    move v3, v5

    .line 132
    goto :goto_1

    .line 133
    :cond_7
    move v3, v4

    .line 134
    :goto_1
    invoke-virtual {v0, v3}, Lc0/k;->k(I)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :catch_0
    move-exception p1

    .line 139
    goto :goto_2

    .line 140
    :catch_1
    move-exception p1

    .line 141
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    check-cast p2, LM2/f;

    .line 146
    .line 147
    invoke-virtual {p2, v2, p1, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    goto :goto_5

    .line 151
    :pswitch_2
    :try_start_1
    iget-object p1, v0, La3/b;->l:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast p1, Lc0/k;

    .line 154
    .line 155
    invoke-virtual {p1}, Lc0/k;->d()I

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    if-eqz p1, :cond_9

    .line 160
    .line 161
    if-eq p1, v5, :cond_8

    .line 162
    .line 163
    if-eq p1, v3, :cond_a

    .line 164
    .line 165
    const/4 v3, 0x3

    .line 166
    goto :goto_3

    .line 167
    :cond_8
    move v3, v5

    .line 168
    goto :goto_3

    .line 169
    :cond_9
    move v3, v4

    .line 170
    :cond_a
    :goto_3
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    move-object v0, p2

    .line 175
    check-cast v0, LM2/f;

    .line 176
    .line 177
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_2

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :catch_2
    move-exception p1

    .line 182
    goto :goto_4

    .line 183
    :catch_3
    move-exception p1

    .line 184
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    check-cast p2, LM2/f;

    .line 189
    .line 190
    invoke-virtual {p2, v2, p1, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :goto_5
    return-void

    .line 194
    nop

    .line 195
    :sswitch_data_0
    .sparse-switch
        -0x7383582f -> :sswitch_2
        0x23a829dd -> :sswitch_1
        0x604c7e59 -> :sswitch_0
    .end sparse-switch

    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public A(JJ)J
    .locals 0

    .line 1
    const-wide/16 p1, 0x1

    .line 2
    .line 3
    return-wide p1
.end method

.method public a(J)J
    .locals 0

    .line 1
    const-wide/16 p1, 0x0

    .line 2
    .line 3
    return-wide p1
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lg2/d;

    .line 2
    .line 3
    check-cast p2, Lt2/d;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/google/android/gms/common/internal/a;->p()Landroid/os/IInterface;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lg2/a;

    .line 10
    .line 11
    iget-object v0, p0, La3/b;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Le2/j;

    .line 14
    .line 15
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p1, Lm2/a;->d:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sget v2, Lm2/c;->a:I

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    const/4 v3, 0x0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->writeInt(I)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {v1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1, v3}, Le2/j;->writeToParcel(Landroid/os/Parcel;I)V

    .line 38
    .line 39
    .line 40
    :goto_0
    :try_start_0
    iget-object p1, p1, Lm2/a;->c:Landroid/os/IBinder;

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-interface {p1, v2, v1, v0, v2}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, v0}, Lt2/d;->a(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public b(JJ)J
    .locals 0

    .line 1
    const-wide/16 p1, 0x0

    .line 2
    .line 3
    return-wide p1
.end method

.method public c(Ljava/lang/Object;Ld2/j;)V
    .locals 9

    .line 1
    iget-object v0, p0, La3/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LC1/i;

    .line 4
    .line 5
    iget-object v1, v0, LC1/i;->n:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lio/flutter/view/c;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2, v2}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    check-cast p1, Ljava/util/HashMap;

    .line 17
    .line 18
    const-string v1, "type"

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/String;

    .line 25
    .line 26
    const-string v3, "data"

    .line 27
    .line 28
    invoke-virtual {p1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    const/4 v5, 0x2

    .line 42
    const/4 v6, 0x1

    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, -0x1

    .line 45
    sparse-switch v4, :sswitch_data_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :sswitch_0
    const-string v4, "longPress"

    .line 50
    .line 51
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/4 v8, 0x4

    .line 59
    goto :goto_0

    .line 60
    :sswitch_1
    const-string v4, "focus"

    .line 61
    .line 62
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_2

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    const/4 v8, 0x3

    .line 70
    goto :goto_0

    .line 71
    :sswitch_2
    const-string v4, "tap"

    .line 72
    .line 73
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-nez v1, :cond_3

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    move v8, v5

    .line 81
    goto :goto_0

    .line 82
    :sswitch_3
    const-string v4, "announce"

    .line 83
    .line 84
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-nez v1, :cond_4

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_4
    move v8, v6

    .line 92
    goto :goto_0

    .line 93
    :sswitch_4
    const-string v4, "tooltip"

    .line 94
    .line 95
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-nez v1, :cond_5

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_5
    move v8, v7

    .line 103
    :goto_0
    const-string v1, "message"

    .line 104
    .line 105
    const-string v4, "nodeId"

    .line 106
    .line 107
    packed-switch v8, :pswitch_data_0

    .line 108
    .line 109
    .line 110
    goto/16 :goto_1

    .line 111
    .line 112
    :pswitch_0
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Ljava/lang/Integer;

    .line 117
    .line 118
    if-eqz p1, :cond_8

    .line 119
    .line 120
    iget-object v0, v0, LC1/i;->n:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v0, Lio/flutter/view/c;

    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    iget-object v0, v0, Lio/flutter/view/c;->a:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v0, Lio/flutter/view/o;

    .line 131
    .line 132
    invoke-virtual {v0, p1, v5}, Lio/flutter/view/o;->h(II)V

    .line 133
    .line 134
    .line 135
    goto/16 :goto_1

    .line 136
    .line 137
    :pswitch_1
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    check-cast p1, Ljava/lang/Integer;

    .line 142
    .line 143
    if-eqz p1, :cond_8

    .line 144
    .line 145
    iget-object v0, v0, LC1/i;->n:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v0, Lio/flutter/view/c;

    .line 148
    .line 149
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    iget-object v0, v0, Lio/flutter/view/c;->a:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v0, Lio/flutter/view/o;

    .line 156
    .line 157
    const/16 v1, 0x8

    .line 158
    .line 159
    invoke-virtual {v0, p1, v1}, Lio/flutter/view/o;->h(II)V

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :pswitch_2
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    check-cast p1, Ljava/lang/Integer;

    .line 168
    .line 169
    if-eqz p1, :cond_8

    .line 170
    .line 171
    iget-object v0, v0, LC1/i;->n:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v0, Lio/flutter/view/c;

    .line 174
    .line 175
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    iget-object v0, v0, Lio/flutter/view/c;->a:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v0, Lio/flutter/view/o;

    .line 182
    .line 183
    invoke-virtual {v0, p1, v6}, Lio/flutter/view/o;->h(II)V

    .line 184
    .line 185
    .line 186
    goto :goto_1

    .line 187
    :pswitch_3
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    check-cast p1, Ljava/lang/String;

    .line 192
    .line 193
    if-eqz p1, :cond_8

    .line 194
    .line 195
    iget-object v0, v0, LC1/i;->n:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v0, Lio/flutter/view/c;

    .line 198
    .line 199
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 200
    .line 201
    const/16 v3, 0x24

    .line 202
    .line 203
    if-lt v1, v3, :cond_6

    .line 204
    .line 205
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    const-string v1, "AccessibilityBridge"

    .line 209
    .line 210
    const-string v3, "Using AnnounceSemanticsEvent for accessibility is deprecated on Android. Migrate to using semantic properties for a more robust and accessible user experience.\nFlutter: If you are unsure why you are seeing this bug, it might be because you are using a widget that calls this method. See https://github.com/flutter/flutter/issues/165510 for more details.\nAndroid documentation: https://developer.android.com/reference/android/view/View#announceForAccessibility(java.lang.CharSequence)"

    .line 211
    .line 212
    invoke-static {v1, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    :cond_6
    iget-object v0, v0, Lio/flutter/view/c;->a:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast v0, Lio/flutter/view/o;

    .line 218
    .line 219
    iget-object v0, v0, Lio/flutter/view/o;->a:Landroid/view/View;

    .line 220
    .line 221
    invoke-virtual {v0, p1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 222
    .line 223
    .line 224
    goto :goto_1

    .line 225
    :pswitch_4
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    check-cast p1, Ljava/lang/String;

    .line 230
    .line 231
    if-eqz p1, :cond_8

    .line 232
    .line 233
    iget-object v0, v0, LC1/i;->n:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v0, Lio/flutter/view/c;

    .line 236
    .line 237
    iget-object v0, v0, Lio/flutter/view/c;->a:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast v0, Lio/flutter/view/o;

    .line 240
    .line 241
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 242
    .line 243
    const/16 v3, 0x1c

    .line 244
    .line 245
    if-lt v1, v3, :cond_7

    .line 246
    .line 247
    goto :goto_1

    .line 248
    :cond_7
    const/16 v1, 0x20

    .line 249
    .line 250
    invoke-virtual {v0, v7, v1}, Lio/flutter/view/o;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    invoke-interface {v3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    invoke-virtual {v0, v1}, Lio/flutter/view/o;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 262
    .line 263
    .line 264
    :cond_8
    :goto_1
    invoke-virtual {p2, v2}, Ld2/j;->V(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    nop

    .line 269
    :sswitch_data_0
    .sparse-switch
        -0x43f42ffd -> :sswitch_4
        -0x26b86b97 -> :sswitch_3
        0x1bfa3 -> :sswitch_2
        0x5d154d8 -> :sswitch_1
        0x6ce9b27 -> :sswitch_0
    .end sparse-switch

    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public d(Lg0/e;)V
    .locals 0

    .line 1
    return-void
.end method

.method public e(JJ)J
    .locals 0

    .line 1
    return-wide p3
.end method

.method public g(Ljava/nio/ByteBuffer;La3/e;)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    invoke-static {p1}, LP2/a;->c(Ljava/nio/ByteBuffer;)Landroid/graphics/ImageDecoder$Source;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    new-instance p2, La3/a;

    .line 6
    .line 7
    invoke-direct {p2, p0}, La3/a;-><init>(La3/b;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1, p2}, LP2/a;->b(Landroid/graphics/ImageDecoder$Source;La3/a;)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-object p1

    .line 15
    :catch_0
    move-exception p1

    .line 16
    const-string p2, "FlutterImageDecoderImplDefault"

    .line 17
    .line 18
    const-string v0, "Failed to decode image"

    .line 19
    .line 20
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method public h(LU/A;)Lg0/i;
    .locals 1

    .line 1
    iget-object v0, p1, LU/A;->b:LU/x;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, LU/A;->b:LU/x;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lg0/i;->a:Lg0/g;

    .line 12
    .line 13
    return-object p1
.end method

.method public i()La0/a;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public j(JJ)J
    .locals 0

    .line 1
    const-wide/16 p1, 0x0

    .line 2
    .line 3
    return-wide p1
.end method

.method public k()Lg0/c;
    .locals 1

    .line 1
    iget-object v0, p0, La3/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg0/c;

    .line 4
    .line 5
    return-object v0
.end method

.method public l()Ljava/util/UUID;
    .locals 1

    .line 1
    sget-object v0, LU/f;->a:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method public m(JJ)J
    .locals 0

    .line 1
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide p1
.end method

.method public n(J)Lf0/j;
    .locals 0

    .line 1
    iget-object p1, p0, La3/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lf0/j;

    .line 4
    .line 5
    return-object p1
.end method

.method public o()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public onMethodCall(Lh3/m;Lh3/o;)V
    .locals 9

    .line 1
    iget v0, p0, La3/b;->k:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    const-string v4, "error"

    .line 7
    .line 8
    const/4 v5, 0x0

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    :pswitch_0
    iget-object v0, p0, La3/b;->l:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, La3/b;

    .line 15
    .line 16
    iget-object v1, v0, La3/b;->l:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Lio/flutter/plugin/editing/g;

    .line 19
    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v1, p1, Lh3/m;->a:Ljava/lang/String;

    .line 24
    .line 25
    iget-object p1, p1, Lh3/m;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    const-string v6, "SpellCheck.initiateSpellCheck"

    .line 31
    .line 32
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    check-cast p2, LM2/f;

    .line 39
    .line 40
    invoke-virtual {p2}, LM2/f;->a()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    :try_start_0
    check-cast p1, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Ljava/lang/String;

    .line 57
    .line 58
    iget-object v0, v0, La3/b;->l:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lio/flutter/plugin/editing/g;

    .line 61
    .line 62
    move-object v2, p2

    .line 63
    check-cast v2, LM2/f;

    .line 64
    .line 65
    invoke-virtual {v0, v1, p1, v2}, Lio/flutter/plugin/editing/g;->a(Ljava/lang/String;Ljava/lang/String;LM2/f;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catch_0
    move-exception p1

    .line 70
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p2, LM2/f;

    .line 75
    .line 76
    invoke-virtual {p2, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :goto_0
    return-void

    .line 80
    :pswitch_1
    invoke-direct {p0, p1, p2}, La3/b;->u(Lh3/m;Lh3/o;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :pswitch_2
    invoke-direct {p0, p1, p2}, La3/b;->t(Lh3/m;Lh3/o;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :pswitch_3
    iget-object v0, p0, La3/b;->l:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v0, Lg3/k;

    .line 91
    .line 92
    iget-object v1, p1, Lh3/m;->a:Ljava/lang/String;

    .line 93
    .line 94
    iget-object p1, p1, Lh3/m;->b:Ljava/lang/Object;

    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    const-string v2, "get"

    .line 100
    .line 101
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-nez v2, :cond_3

    .line 106
    .line 107
    const-string v2, "put"

    .line 108
    .line 109
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-nez v1, :cond_2

    .line 114
    .line 115
    check-cast p2, LM2/f;

    .line 116
    .line 117
    invoke-virtual {p2}, LM2/f;->a()V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_2
    check-cast p1, [B

    .line 122
    .line 123
    iput-object p1, v0, Lg3/k;->b:[B

    .line 124
    .line 125
    check-cast p2, LM2/f;

    .line 126
    .line 127
    invoke-virtual {p2, v5}, LM2/f;->c(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_3
    iput-boolean v3, v0, Lg3/k;->f:Z

    .line 132
    .line 133
    iget-boolean p1, v0, Lg3/k;->e:Z

    .line 134
    .line 135
    if-nez p1, :cond_5

    .line 136
    .line 137
    iget-boolean p1, v0, Lg3/k;->a:Z

    .line 138
    .line 139
    if-nez p1, :cond_4

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_4
    check-cast p2, LM2/f;

    .line 143
    .line 144
    iput-object p2, v0, Lg3/k;->d:LM2/f;

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_5
    :goto_1
    iget-object p1, v0, Lg3/k;->b:[B

    .line 148
    .line 149
    invoke-static {p1}, Lg3/k;->a([B)Ljava/util/HashMap;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    check-cast p2, LM2/f;

    .line 154
    .line 155
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    :goto_2
    return-void

    .line 159
    :pswitch_4
    iget-object v0, p0, La3/b;->l:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v0, Ld2/j;

    .line 162
    .line 163
    iget-object v6, v0, Ld2/j;->m:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v6, Lk3/a;

    .line 166
    .line 167
    if-nez v6, :cond_6

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_6
    iget-object v6, p1, Lh3/m;->a:Ljava/lang/String;

    .line 171
    .line 172
    iget-object p1, p1, Lh3/m;->b:Ljava/lang/Object;

    .line 173
    .line 174
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    const-string v7, "ProcessText.processTextAction"

    .line 178
    .line 179
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v7

    .line 183
    if-nez v7, :cond_8

    .line 184
    .line 185
    const-string p1, "ProcessText.queryTextActions"

    .line 186
    .line 187
    invoke-virtual {v6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    if-nez p1, :cond_7

    .line 192
    .line 193
    check-cast p2, LM2/f;

    .line 194
    .line 195
    invoke-virtual {p2}, LM2/f;->a()V

    .line 196
    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_7
    :try_start_1
    iget-object p1, v0, Ld2/j;->m:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast p1, Lk3/a;

    .line 202
    .line 203
    invoke-virtual {p1}, Lk3/a;->c()Ljava/util/HashMap;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    move-object v0, p2

    .line 208
    check-cast v0, LM2/f;

    .line 209
    .line 210
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 211
    .line 212
    .line 213
    goto :goto_3

    .line 214
    :catch_1
    move-exception p1

    .line 215
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    check-cast p2, LM2/f;

    .line 220
    .line 221
    invoke-virtual {p2, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    goto :goto_3

    .line 225
    :cond_8
    :try_start_2
    check-cast p1, Ljava/util/ArrayList;

    .line 226
    .line 227
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    check-cast v2, Ljava/lang/String;

    .line 232
    .line 233
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    check-cast v3, Ljava/lang/String;

    .line 238
    .line 239
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    check-cast p1, Ljava/lang/Boolean;

    .line 244
    .line 245
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 246
    .line 247
    .line 248
    move-result p1

    .line 249
    iget-object v0, v0, Ld2/j;->m:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v0, Lk3/a;

    .line 252
    .line 253
    move-object v1, p2

    .line 254
    check-cast v1, LM2/f;

    .line 255
    .line 256
    invoke-virtual {v0, v2, v3, p1, v1}, Lk3/a;->b(Ljava/lang/String;Ljava/lang/String;ZLM2/f;)V
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_2

    .line 257
    .line 258
    .line 259
    goto :goto_3

    .line 260
    :catch_2
    move-exception p1

    .line 261
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    check-cast p2, LM2/f;

    .line 266
    .line 267
    invoke-virtual {p2, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    :goto_3
    return-void

    .line 271
    :pswitch_5
    invoke-direct {p0, p1, p2}, La3/b;->r(Lh3/m;Lh3/o;)V

    .line 272
    .line 273
    .line 274
    return-void

    .line 275
    :pswitch_6
    invoke-direct {p0, p1, p2}, La3/b;->q(Lh3/m;Lh3/o;)V

    .line 276
    .line 277
    .line 278
    return-void

    .line 279
    :pswitch_7
    const-string v0, "No such clipboard content format: "

    .line 280
    .line 281
    iget-object v6, p0, La3/b;->l:Ljava/lang/Object;

    .line 282
    .line 283
    check-cast v6, Ld2/j;

    .line 284
    .line 285
    iget-object v7, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 286
    .line 287
    check-cast v7, Lio/flutter/plugin/platform/o;

    .line 288
    .line 289
    if-nez v7, :cond_9

    .line 290
    .line 291
    goto/16 :goto_e

    .line 292
    .line 293
    :cond_9
    iget-object v7, p1, Lh3/m;->a:Ljava/lang/String;

    .line 294
    .line 295
    iget-object p1, p1, Lh3/m;->b:Ljava/lang/Object;

    .line 296
    .line 297
    :try_start_3
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 298
    .line 299
    .line 300
    move-result v8

    .line 301
    sparse-switch v8, :sswitch_data_0

    .line 302
    .line 303
    .line 304
    goto/16 :goto_4

    .line 305
    .line 306
    :sswitch_0
    const-string v8, "SystemChrome.setPreferredOrientations"

    .line 307
    .line 308
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v7

    .line 312
    if-eqz v7, :cond_a

    .line 313
    .line 314
    goto/16 :goto_5

    .line 315
    .line 316
    :catch_3
    move-exception p1

    .line 317
    goto/16 :goto_d

    .line 318
    .line 319
    :sswitch_1
    const-string v1, "SystemChrome.setEnabledSystemUIOverlays"

    .line 320
    .line 321
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v1

    .line 325
    if-eqz v1, :cond_a

    .line 326
    .line 327
    const/4 v1, 0x4

    .line 328
    goto/16 :goto_5

    .line 329
    .line 330
    :sswitch_2
    const-string v1, "Clipboard.getData"

    .line 331
    .line 332
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    if-eqz v1, :cond_a

    .line 337
    .line 338
    const/16 v1, 0xb

    .line 339
    .line 340
    goto/16 :goto_5

    .line 341
    .line 342
    :sswitch_3
    const-string v1, "SystemChrome.setSystemUIOverlayStyle"

    .line 343
    .line 344
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-eqz v1, :cond_a

    .line 349
    .line 350
    const/16 v1, 0x8

    .line 351
    .line 352
    goto/16 :goto_5

    .line 353
    .line 354
    :sswitch_4
    const-string v1, "SystemChrome.setEnabledSystemUIMode"

    .line 355
    .line 356
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    move-result v1

    .line 360
    if-eqz v1, :cond_a

    .line 361
    .line 362
    const/4 v1, 0x5

    .line 363
    goto/16 :goto_5

    .line 364
    .line 365
    :sswitch_5
    const-string v1, "Clipboard.hasStrings"

    .line 366
    .line 367
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v1

    .line 371
    if-eqz v1, :cond_a

    .line 372
    .line 373
    const/16 v1, 0xd

    .line 374
    .line 375
    goto/16 :goto_5

    .line 376
    .line 377
    :sswitch_6
    const-string v1, "SystemChrome.restoreSystemUIOverlays"

    .line 378
    .line 379
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    if-eqz v1, :cond_a

    .line 384
    .line 385
    const/4 v1, 0x7

    .line 386
    goto :goto_5

    .line 387
    :sswitch_7
    const-string v1, "SystemSound.play"

    .line 388
    .line 389
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v1

    .line 393
    if-eqz v1, :cond_a

    .line 394
    .line 395
    move v1, v2

    .line 396
    goto :goto_5

    .line 397
    :sswitch_8
    const-string v1, "HapticFeedback.vibrate"

    .line 398
    .line 399
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v1

    .line 403
    if-eqz v1, :cond_a

    .line 404
    .line 405
    move v1, v3

    .line 406
    goto :goto_5

    .line 407
    :sswitch_9
    const-string v1, "SystemChrome.setApplicationSwitcherDescription"

    .line 408
    .line 409
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v1

    .line 413
    if-eqz v1, :cond_a

    .line 414
    .line 415
    const/4 v1, 0x3

    .line 416
    goto :goto_5

    .line 417
    :sswitch_a
    const-string v1, "SystemChrome.setSystemUIChangeListener"

    .line 418
    .line 419
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    if-eqz v1, :cond_a

    .line 424
    .line 425
    const/4 v1, 0x6

    .line 426
    goto :goto_5

    .line 427
    :sswitch_b
    const-string v1, "Clipboard.setData"

    .line 428
    .line 429
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    move-result v1

    .line 433
    if-eqz v1, :cond_a

    .line 434
    .line 435
    const/16 v1, 0xc

    .line 436
    .line 437
    goto :goto_5

    .line 438
    :sswitch_c
    const-string v1, "SystemNavigator.pop"

    .line 439
    .line 440
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    move-result v1

    .line 444
    if-eqz v1, :cond_a

    .line 445
    .line 446
    const/16 v1, 0xa

    .line 447
    .line 448
    goto :goto_5

    .line 449
    :sswitch_d
    const-string v1, "Share.invoke"

    .line 450
    .line 451
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    move-result v1

    .line 455
    if-eqz v1, :cond_a

    .line 456
    .line 457
    const/16 v1, 0xe

    .line 458
    .line 459
    goto :goto_5

    .line 460
    :sswitch_e
    const-string v1, "SystemNavigator.setFrameworkHandlesBack"

    .line 461
    .line 462
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    move-result v1
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_3

    .line 466
    if-eqz v1, :cond_a

    .line 467
    .line 468
    const/16 v1, 0x9

    .line 469
    .line 470
    goto :goto_5

    .line 471
    :cond_a
    :goto_4
    const/4 v1, -0x1

    .line 472
    :goto_5
    const-string v7, "text"

    .line 473
    .line 474
    const-string v8, "clipboard"

    .line 475
    .line 476
    packed-switch v1, :pswitch_data_1

    .line 477
    .line 478
    .line 479
    :try_start_4
    move-object p1, p2

    .line 480
    check-cast p1, LM2/f;

    .line 481
    .line 482
    invoke-virtual {p1}, LM2/f;->a()V

    .line 483
    .line 484
    .line 485
    goto/16 :goto_e

    .line 486
    .line 487
    :pswitch_8
    check-cast p1, Ljava/lang/String;

    .line 488
    .line 489
    iget-object v0, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 490
    .line 491
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 492
    .line 493
    iget-object v0, v0, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 494
    .line 495
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 496
    .line 497
    new-instance v1, Landroid/content/Intent;

    .line 498
    .line 499
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 500
    .line 501
    .line 502
    const-string v2, "android.intent.action.SEND"

    .line 503
    .line 504
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 505
    .line 506
    .line 507
    const-string v2, "text/plain"

    .line 508
    .line 509
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 510
    .line 511
    .line 512
    const-string v2, "android.intent.extra.TEXT"

    .line 513
    .line 514
    invoke-virtual {v1, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 515
    .line 516
    .line 517
    iget-object p1, v0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 518
    .line 519
    check-cast p1, Landroid/app/Activity;

    .line 520
    .line 521
    invoke-static {v1, v5}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 526
    .line 527
    .line 528
    move-object p1, p2

    .line 529
    check-cast p1, LM2/f;

    .line 530
    .line 531
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    goto/16 :goto_e

    .line 535
    .line 536
    :pswitch_9
    iget-object p1, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 537
    .line 538
    check-cast p1, Lio/flutter/plugin/platform/o;

    .line 539
    .line 540
    iget-object p1, p1, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 541
    .line 542
    check-cast p1, Lio/flutter/plugin/platform/f;

    .line 543
    .line 544
    iget-object p1, p1, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 545
    .line 546
    check-cast p1, Landroid/app/Activity;

    .line 547
    .line 548
    invoke-virtual {p1, v8}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object p1

    .line 552
    check-cast p1, Landroid/content/ClipboardManager;

    .line 553
    .line 554
    invoke-virtual {p1}, Landroid/content/ClipboardManager;->hasPrimaryClip()Z

    .line 555
    .line 556
    .line 557
    move-result v0

    .line 558
    if-nez v0, :cond_b

    .line 559
    .line 560
    goto :goto_6

    .line 561
    :cond_b
    invoke-virtual {p1}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    .line 562
    .line 563
    .line 564
    move-result-object p1

    .line 565
    if-nez p1, :cond_c

    .line 566
    .line 567
    goto :goto_6

    .line 568
    :cond_c
    const-string v0, "text/*"

    .line 569
    .line 570
    invoke-virtual {p1, v0}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    .line 571
    .line 572
    .line 573
    move-result v2

    .line 574
    :goto_6
    new-instance p1, Lorg/json/JSONObject;

    .line 575
    .line 576
    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    .line 577
    .line 578
    .line 579
    const-string v0, "value"

    .line 580
    .line 581
    invoke-virtual {p1, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 582
    .line 583
    .line 584
    move-object v0, p2

    .line 585
    check-cast v0, LM2/f;

    .line 586
    .line 587
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 588
    .line 589
    .line 590
    goto/16 :goto_e

    .line 591
    .line 592
    :pswitch_a
    check-cast p1, Lorg/json/JSONObject;

    .line 593
    .line 594
    invoke-virtual {p1, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object p1

    .line 598
    iget-object v0, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 599
    .line 600
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 601
    .line 602
    iget-object v0, v0, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 603
    .line 604
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 605
    .line 606
    iget-object v0, v0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 607
    .line 608
    check-cast v0, Landroid/app/Activity;

    .line 609
    .line 610
    invoke-virtual {v0, v8}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    check-cast v0, Landroid/content/ClipboardManager;

    .line 615
    .line 616
    const-string v1, "text label?"

    .line 617
    .line 618
    invoke-static {v1, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 619
    .line 620
    .line 621
    move-result-object p1

    .line 622
    invoke-virtual {v0, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 623
    .line 624
    .line 625
    move-object p1, p2

    .line 626
    check-cast p1, LM2/f;

    .line 627
    .line 628
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V

    .line 629
    .line 630
    .line 631
    goto/16 :goto_e

    .line 632
    .line 633
    :pswitch_b
    check-cast p1, Ljava/lang/String;
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_3

    .line 634
    .line 635
    if-eqz p1, :cond_d

    .line 636
    .line 637
    :try_start_5
    invoke-static {p1}, Lg3/d;->a(Ljava/lang/String;)Lg3/d;

    .line 638
    .line 639
    .line 640
    move-result-object p1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_3

    .line 641
    goto :goto_7

    .line 642
    :catch_4
    :try_start_6
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 643
    .line 644
    .line 645
    move-result-object p1

    .line 646
    move-object v0, p2

    .line 647
    check-cast v0, LM2/f;

    .line 648
    .line 649
    invoke-virtual {v0, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 650
    .line 651
    .line 652
    :cond_d
    move-object p1, v5

    .line 653
    :goto_7
    iget-object v0, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 654
    .line 655
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 656
    .line 657
    invoke-virtual {v0, p1}, Lio/flutter/plugin/platform/o;->b(Lg3/d;)Ljava/lang/CharSequence;

    .line 658
    .line 659
    .line 660
    move-result-object p1

    .line 661
    if-eqz p1, :cond_e

    .line 662
    .line 663
    new-instance v0, Lorg/json/JSONObject;

    .line 664
    .line 665
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 666
    .line 667
    .line 668
    invoke-virtual {v0, v7, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 669
    .line 670
    .line 671
    move-object p1, p2

    .line 672
    check-cast p1, LM2/f;

    .line 673
    .line 674
    invoke-virtual {p1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 675
    .line 676
    .line 677
    goto/16 :goto_e

    .line 678
    .line 679
    :cond_e
    move-object p1, p2

    .line 680
    check-cast p1, LM2/f;

    .line 681
    .line 682
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V

    .line 683
    .line 684
    .line 685
    goto/16 :goto_e

    .line 686
    .line 687
    :pswitch_c
    iget-object p1, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 688
    .line 689
    check-cast p1, Lio/flutter/plugin/platform/o;

    .line 690
    .line 691
    iget-object p1, p1, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 692
    .line 693
    check-cast p1, Lio/flutter/plugin/platform/f;

    .line 694
    .line 695
    iget-object p1, p1, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 696
    .line 697
    check-cast p1, Landroid/app/Activity;

    .line 698
    .line 699
    instance-of v0, p1, Lc/d;

    .line 700
    .line 701
    if-nez v0, :cond_f

    .line 702
    .line 703
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 704
    .line 705
    .line 706
    move-object p1, p2

    .line 707
    check-cast p1, LM2/f;

    .line 708
    .line 709
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V

    .line 710
    .line 711
    .line 712
    goto/16 :goto_e

    .line 713
    .line 714
    :cond_f
    check-cast p1, Lc/d;

    .line 715
    .line 716
    check-cast p1, Lc/a;

    .line 717
    .line 718
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_6
    .catch Lorg/json/JSONException; {:try_start_6 .. :try_end_6} :catch_3

    .line 719
    .line 720
    .line 721
    throw v5

    .line 722
    :pswitch_d
    :try_start_7
    check-cast p1, Ljava/lang/Boolean;

    .line 723
    .line 724
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 725
    .line 726
    .line 727
    move-result p1

    .line 728
    iget-object v0, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 729
    .line 730
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 731
    .line 732
    iget-object v0, v0, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 733
    .line 734
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 735
    .line 736
    iget-object v0, v0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    .line 737
    .line 738
    check-cast v0, LW2/f;

    .line 739
    .line 740
    if-eqz v0, :cond_10

    .line 741
    .line 742
    check-cast v0, LW2/d;

    .line 743
    .line 744
    invoke-virtual {v0, p1}, LW2/d;->h(Z)V

    .line 745
    .line 746
    .line 747
    :cond_10
    move-object p1, p2

    .line 748
    check-cast p1, LM2/f;

    .line 749
    .line 750
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_7
    .catch Lorg/json/JSONException; {:try_start_7 .. :try_end_7} :catch_3

    .line 751
    .line 752
    .line 753
    goto/16 :goto_e

    .line 754
    .line 755
    :pswitch_e
    :try_start_8
    check-cast p1, Lorg/json/JSONObject;

    .line 756
    .line 757
    invoke-static {v6, p1}, Ld2/j;->e0(Ld2/j;Lorg/json/JSONObject;)Lg3/e;

    .line 758
    .line 759
    .line 760
    move-result-object p1

    .line 761
    iget-object v0, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 762
    .line 763
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 764
    .line 765
    iget-object v0, v0, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 766
    .line 767
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 768
    .line 769
    invoke-virtual {v0, p1}, Lio/flutter/plugin/platform/f;->e(Lg3/e;)V

    .line 770
    .line 771
    .line 772
    move-object p1, p2

    .line 773
    check-cast p1, LM2/f;

    .line 774
    .line 775
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_8
    .catch Lorg/json/JSONException; {:try_start_8 .. :try_end_8} :catch_6
    .catch Ljava/lang/NoSuchFieldException; {:try_start_8 .. :try_end_8} :catch_5

    .line 776
    .line 777
    .line 778
    goto/16 :goto_e

    .line 779
    .line 780
    :catch_5
    move-exception p1

    .line 781
    goto :goto_8

    .line 782
    :catch_6
    move-exception p1

    .line 783
    :goto_8
    :try_start_9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object p1

    .line 787
    move-object v0, p2

    .line 788
    check-cast v0, LM2/f;

    .line 789
    .line 790
    invoke-virtual {v0, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 791
    .line 792
    .line 793
    goto/16 :goto_e

    .line 794
    .line 795
    :pswitch_f
    iget-object p1, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 796
    .line 797
    check-cast p1, Lio/flutter/plugin/platform/o;

    .line 798
    .line 799
    iget-object p1, p1, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 800
    .line 801
    check-cast p1, Lio/flutter/plugin/platform/f;

    .line 802
    .line 803
    invoke-virtual {p1}, Lio/flutter/plugin/platform/f;->h()V

    .line 804
    .line 805
    .line 806
    move-object p1, p2

    .line 807
    check-cast p1, LM2/f;

    .line 808
    .line 809
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V

    .line 810
    .line 811
    .line 812
    goto/16 :goto_e

    .line 813
    .line 814
    :pswitch_10
    iget-object p1, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 815
    .line 816
    check-cast p1, Lio/flutter/plugin/platform/o;

    .line 817
    .line 818
    iget-object p1, p1, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 819
    .line 820
    check-cast p1, Lio/flutter/plugin/platform/f;

    .line 821
    .line 822
    iget-object v0, p1, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 823
    .line 824
    check-cast v0, Landroid/app/Activity;

    .line 825
    .line 826
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 827
    .line 828
    .line 829
    move-result-object v0

    .line 830
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 831
    .line 832
    .line 833
    move-result-object v0

    .line 834
    new-instance v1, Lio/flutter/plugin/platform/e;

    .line 835
    .line 836
    invoke-direct {v1, p1, v0}, Lio/flutter/plugin/platform/e;-><init>(Lio/flutter/plugin/platform/f;Landroid/view/View;)V

    .line 837
    .line 838
    .line 839
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnSystemUiVisibilityChangeListener(Landroid/view/View$OnSystemUiVisibilityChangeListener;)V

    .line 840
    .line 841
    .line 842
    move-object p1, p2

    .line 843
    check-cast p1, LM2/f;

    .line 844
    .line 845
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_9
    .catch Lorg/json/JSONException; {:try_start_9 .. :try_end_9} :catch_3

    .line 846
    .line 847
    .line 848
    goto/16 :goto_e

    .line 849
    .line 850
    :pswitch_11
    :try_start_a
    check-cast p1, Ljava/lang/String;

    .line 851
    .line 852
    invoke-static {v6, p1}, Ld2/j;->d0(Ld2/j;Ljava/lang/String;)I

    .line 853
    .line 854
    .line 855
    move-result p1

    .line 856
    iget-object v0, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 857
    .line 858
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 859
    .line 860
    invoke-virtual {v0, p1}, Lio/flutter/plugin/platform/o;->e(I)V

    .line 861
    .line 862
    .line 863
    move-object p1, p2

    .line 864
    check-cast p1, LM2/f;

    .line 865
    .line 866
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_a
    .catch Lorg/json/JSONException; {:try_start_a .. :try_end_a} :catch_8
    .catch Ljava/lang/NoSuchFieldException; {:try_start_a .. :try_end_a} :catch_7

    .line 867
    .line 868
    .line 869
    goto/16 :goto_e

    .line 870
    .line 871
    :catch_7
    move-exception p1

    .line 872
    goto :goto_9

    .line 873
    :catch_8
    move-exception p1

    .line 874
    :goto_9
    :try_start_b
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 875
    .line 876
    .line 877
    move-result-object p1

    .line 878
    move-object v0, p2

    .line 879
    check-cast v0, LM2/f;

    .line 880
    .line 881
    invoke-virtual {v0, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_b
    .catch Lorg/json/JSONException; {:try_start_b .. :try_end_b} :catch_3

    .line 882
    .line 883
    .line 884
    goto/16 :goto_e

    .line 885
    .line 886
    :pswitch_12
    :try_start_c
    check-cast p1, Lorg/json/JSONArray;

    .line 887
    .line 888
    invoke-static {v6, p1}, Ld2/j;->c0(Ld2/j;Lorg/json/JSONArray;)Ljava/util/ArrayList;

    .line 889
    .line 890
    .line 891
    move-result-object p1

    .line 892
    iget-object v0, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 893
    .line 894
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 895
    .line 896
    invoke-virtual {v0, p1}, Lio/flutter/plugin/platform/o;->d(Ljava/util/ArrayList;)V

    .line 897
    .line 898
    .line 899
    move-object p1, p2

    .line 900
    check-cast p1, LM2/f;

    .line 901
    .line 902
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_c
    .catch Lorg/json/JSONException; {:try_start_c .. :try_end_c} :catch_a
    .catch Ljava/lang/NoSuchFieldException; {:try_start_c .. :try_end_c} :catch_9

    .line 903
    .line 904
    .line 905
    goto/16 :goto_e

    .line 906
    .line 907
    :catch_9
    move-exception p1

    .line 908
    goto :goto_a

    .line 909
    :catch_a
    move-exception p1

    .line 910
    :goto_a
    :try_start_d
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 911
    .line 912
    .line 913
    move-result-object p1

    .line 914
    move-object v0, p2

    .line 915
    check-cast v0, LM2/f;

    .line 916
    .line 917
    invoke-virtual {v0, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_d
    .catch Lorg/json/JSONException; {:try_start_d .. :try_end_d} :catch_3

    .line 918
    .line 919
    .line 920
    goto/16 :goto_e

    .line 921
    .line 922
    :pswitch_13
    :try_start_e
    check-cast p1, Lorg/json/JSONObject;

    .line 923
    .line 924
    const-string v0, "primaryColor"

    .line 925
    .line 926
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 927
    .line 928
    .line 929
    move-result v0

    .line 930
    if-eqz v0, :cond_11

    .line 931
    .line 932
    const/high16 v1, -0x1000000

    .line 933
    .line 934
    or-int/2addr v0, v1

    .line 935
    :cond_11
    const-string v1, "label"

    .line 936
    .line 937
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 938
    .line 939
    .line 940
    move-result-object p1

    .line 941
    iget-object v1, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 942
    .line 943
    check-cast v1, Lio/flutter/plugin/platform/o;

    .line 944
    .line 945
    iget-object v1, v1, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 946
    .line 947
    check-cast v1, Lio/flutter/plugin/platform/f;

    .line 948
    .line 949
    iget-object v1, v1, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 950
    .line 951
    check-cast v1, Landroid/app/Activity;

    .line 952
    .line 953
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 954
    .line 955
    const/16 v3, 0x1c

    .line 956
    .line 957
    if-ge v2, v3, :cond_12

    .line 958
    .line 959
    new-instance v2, Landroid/app/ActivityManager$TaskDescription;

    .line 960
    .line 961
    invoke-direct {v2, p1, v5, v0}, Landroid/app/ActivityManager$TaskDescription;-><init>(Ljava/lang/String;Landroid/graphics/Bitmap;I)V

    .line 962
    .line 963
    .line 964
    invoke-virtual {v1, v2}, Landroid/app/Activity;->setTaskDescription(Landroid/app/ActivityManager$TaskDescription;)V

    .line 965
    .line 966
    .line 967
    goto :goto_b

    .line 968
    :cond_12
    new-instance v2, Landroid/app/ActivityManager$TaskDescription;

    .line 969
    .line 970
    invoke-static {v0, p1}, LP2/a;->a(ILjava/lang/String;)Landroid/app/ActivityManager$TaskDescription;

    .line 971
    .line 972
    .line 973
    move-result-object p1

    .line 974
    invoke-virtual {v1, p1}, Landroid/app/Activity;->setTaskDescription(Landroid/app/ActivityManager$TaskDescription;)V

    .line 975
    .line 976
    .line 977
    :goto_b
    move-object p1, p2

    .line 978
    check-cast p1, LM2/f;

    .line 979
    .line 980
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_e
    .catch Lorg/json/JSONException; {:try_start_e .. :try_end_e} :catch_b

    .line 981
    .line 982
    .line 983
    goto/16 :goto_e

    .line 984
    .line 985
    :catch_b
    move-exception p1

    .line 986
    :try_start_f
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 987
    .line 988
    .line 989
    move-result-object p1

    .line 990
    move-object v0, p2

    .line 991
    check-cast v0, LM2/f;

    .line 992
    .line 993
    invoke-virtual {v0, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_f
    .catch Lorg/json/JSONException; {:try_start_f .. :try_end_f} :catch_3

    .line 994
    .line 995
    .line 996
    goto/16 :goto_e

    .line 997
    .line 998
    :pswitch_14
    :try_start_10
    check-cast p1, Lorg/json/JSONArray;

    .line 999
    .line 1000
    invoke-static {v6, p1}, Ld2/j;->b0(Ld2/j;Lorg/json/JSONArray;)I

    .line 1001
    .line 1002
    .line 1003
    move-result p1

    .line 1004
    iget-object v0, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 1005
    .line 1006
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 1007
    .line 1008
    iget-object v0, v0, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 1009
    .line 1010
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 1011
    .line 1012
    iget-object v0, v0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 1013
    .line 1014
    check-cast v0, Landroid/app/Activity;

    .line 1015
    .line 1016
    invoke-virtual {v0, p1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 1017
    .line 1018
    .line 1019
    move-object p1, p2

    .line 1020
    check-cast p1, LM2/f;

    .line 1021
    .line 1022
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_10
    .catch Lorg/json/JSONException; {:try_start_10 .. :try_end_10} :catch_d
    .catch Ljava/lang/NoSuchFieldException; {:try_start_10 .. :try_end_10} :catch_c

    .line 1023
    .line 1024
    .line 1025
    goto/16 :goto_e

    .line 1026
    .line 1027
    :catch_c
    move-exception p1

    .line 1028
    goto :goto_c

    .line 1029
    :catch_d
    move-exception p1

    .line 1030
    :goto_c
    :try_start_11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1031
    .line 1032
    .line 1033
    move-result-object p1

    .line 1034
    move-object v0, p2

    .line 1035
    check-cast v0, LM2/f;

    .line 1036
    .line 1037
    invoke-virtual {v0, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_11
    .catch Lorg/json/JSONException; {:try_start_11 .. :try_end_11} :catch_3

    .line 1038
    .line 1039
    .line 1040
    goto :goto_e

    .line 1041
    :pswitch_15
    :try_start_12
    check-cast p1, Ljava/lang/String;

    .line 1042
    .line 1043
    invoke-static {p1}, LA2/j;->b(Ljava/lang/String;)I

    .line 1044
    .line 1045
    .line 1046
    move-result p1

    .line 1047
    iget-object v0, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 1048
    .line 1049
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 1050
    .line 1051
    invoke-virtual {v0, p1}, Lio/flutter/plugin/platform/o;->f(I)V

    .line 1052
    .line 1053
    .line 1054
    move-object p1, p2

    .line 1055
    check-cast p1, LM2/f;

    .line 1056
    .line 1057
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_12
    .catch Ljava/lang/NoSuchFieldException; {:try_start_12 .. :try_end_12} :catch_e
    .catch Lorg/json/JSONException; {:try_start_12 .. :try_end_12} :catch_3

    .line 1058
    .line 1059
    .line 1060
    goto :goto_e

    .line 1061
    :catch_e
    move-exception p1

    .line 1062
    :try_start_13
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1063
    .line 1064
    .line 1065
    move-result-object p1

    .line 1066
    move-object v0, p2

    .line 1067
    check-cast v0, LM2/f;

    .line 1068
    .line 1069
    invoke-virtual {v0, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_13
    .catch Lorg/json/JSONException; {:try_start_13 .. :try_end_13} :catch_3

    .line 1070
    .line 1071
    .line 1072
    goto :goto_e

    .line 1073
    :pswitch_16
    :try_start_14
    check-cast p1, Ljava/lang/String;

    .line 1074
    .line 1075
    invoke-static {p1}, LA2/j;->c(Ljava/lang/String;)I

    .line 1076
    .line 1077
    .line 1078
    move-result p1

    .line 1079
    iget-object v0, v6, Ld2/j;->m:Ljava/lang/Object;

    .line 1080
    .line 1081
    check-cast v0, Lio/flutter/plugin/platform/o;

    .line 1082
    .line 1083
    iget-object v0, v0, Lio/flutter/plugin/platform/o;->l:Ljava/lang/Object;

    .line 1084
    .line 1085
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 1086
    .line 1087
    if-ne p1, v3, :cond_13

    .line 1088
    .line 1089
    iget-object p1, v0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 1090
    .line 1091
    check-cast p1, Landroid/app/Activity;

    .line 1092
    .line 1093
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 1094
    .line 1095
    .line 1096
    move-result-object p1

    .line 1097
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 1098
    .line 1099
    .line 1100
    move-result-object p1

    .line 1101
    invoke-virtual {p1, v2}, Landroid/view/View;->playSoundEffect(I)V

    .line 1102
    .line 1103
    .line 1104
    :cond_13
    move-object p1, p2

    .line 1105
    check-cast p1, LM2/f;

    .line 1106
    .line 1107
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_14
    .catch Ljava/lang/NoSuchFieldException; {:try_start_14 .. :try_end_14} :catch_f
    .catch Lorg/json/JSONException; {:try_start_14 .. :try_end_14} :catch_3

    .line 1108
    .line 1109
    .line 1110
    goto :goto_e

    .line 1111
    :catch_f
    move-exception p1

    .line 1112
    :try_start_15
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1113
    .line 1114
    .line 1115
    move-result-object p1

    .line 1116
    move-object v0, p2

    .line 1117
    check-cast v0, LM2/f;

    .line 1118
    .line 1119
    invoke-virtual {v0, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_15
    .catch Lorg/json/JSONException; {:try_start_15 .. :try_end_15} :catch_3

    .line 1120
    .line 1121
    .line 1122
    goto :goto_e

    .line 1123
    :goto_d
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1124
    .line 1125
    const-string v1, "JSON error: "

    .line 1126
    .line 1127
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1128
    .line 1129
    .line 1130
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1131
    .line 1132
    .line 1133
    move-result-object p1

    .line 1134
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1135
    .line 1136
    .line 1137
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1138
    .line 1139
    .line 1140
    move-result-object p1

    .line 1141
    check-cast p2, LM2/f;

    .line 1142
    .line 1143
    invoke-virtual {p2, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1144
    .line 1145
    .line 1146
    :goto_e
    return-void

    .line 1147
    :pswitch_17
    const-string v0, "Error when setting cursors: "

    .line 1148
    .line 1149
    iget-object v1, p0, La3/b;->l:Ljava/lang/Object;

    .line 1150
    .line 1151
    check-cast v1, La3/b;

    .line 1152
    .line 1153
    iget-object v2, v1, La3/b;->l:Ljava/lang/Object;

    .line 1154
    .line 1155
    check-cast v2, Lg3/n;

    .line 1156
    .line 1157
    if-nez v2, :cond_14

    .line 1158
    .line 1159
    goto :goto_10

    .line 1160
    :cond_14
    iget-object v2, p1, Lh3/m;->a:Ljava/lang/String;

    .line 1161
    .line 1162
    :try_start_16
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 1163
    .line 1164
    .line 1165
    move-result v3

    .line 1166
    const v6, -0x4de8d908

    .line 1167
    .line 1168
    .line 1169
    if-eq v3, v6, :cond_15

    .line 1170
    .line 1171
    goto :goto_10

    .line 1172
    :cond_15
    const-string v3, "activateSystemCursor"

    .line 1173
    .line 1174
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1175
    .line 1176
    .line 1177
    move-result v2

    .line 1178
    if-eqz v2, :cond_16

    .line 1179
    .line 1180
    iget-object p1, p1, Lh3/m;->b:Ljava/lang/Object;

    .line 1181
    .line 1182
    check-cast p1, Ljava/util/HashMap;

    .line 1183
    .line 1184
    const-string v2, "kind"

    .line 1185
    .line 1186
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1187
    .line 1188
    .line 1189
    move-result-object p1

    .line 1190
    check-cast p1, Ljava/lang/String;
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_10

    .line 1191
    .line 1192
    :try_start_17
    iget-object v1, v1, La3/b;->l:Ljava/lang/Object;

    .line 1193
    .line 1194
    check-cast v1, Lg3/n;

    .line 1195
    .line 1196
    invoke-virtual {v1, p1}, Lg3/n;->n(Ljava/lang/String;)V
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_11

    .line 1197
    .line 1198
    .line 1199
    :try_start_18
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1200
    .line 1201
    move-object v0, p2

    .line 1202
    check-cast v0, LM2/f;

    .line 1203
    .line 1204
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1205
    .line 1206
    .line 1207
    goto :goto_10

    .line 1208
    :catch_10
    move-exception p1

    .line 1209
    goto :goto_f

    .line 1210
    :catch_11
    move-exception p1

    .line 1211
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1212
    .line 1213
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1214
    .line 1215
    .line 1216
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1217
    .line 1218
    .line 1219
    move-result-object p1

    .line 1220
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1221
    .line 1222
    .line 1223
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1224
    .line 1225
    .line 1226
    move-result-object p1

    .line 1227
    move-object v0, p2

    .line 1228
    check-cast v0, LM2/f;

    .line 1229
    .line 1230
    invoke-virtual {v0, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_10

    .line 1231
    .line 1232
    .line 1233
    goto :goto_10

    .line 1234
    :goto_f
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1235
    .line 1236
    const-string v1, "Unhandled error: "

    .line 1237
    .line 1238
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1239
    .line 1240
    .line 1241
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1242
    .line 1243
    .line 1244
    move-result-object p1

    .line 1245
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1246
    .line 1247
    .line 1248
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1249
    .line 1250
    .line 1251
    move-result-object p1

    .line 1252
    check-cast p2, LM2/f;

    .line 1253
    .line 1254
    invoke-virtual {p2, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1255
    .line 1256
    .line 1257
    :cond_16
    :goto_10
    return-void

    .line 1258
    :pswitch_18
    const-string v0, "locale"

    .line 1259
    .line 1260
    iget-object v1, p0, La3/b;->l:Ljava/lang/Object;

    .line 1261
    .line 1262
    check-cast v1, Ld2/j;

    .line 1263
    .line 1264
    iget-object v2, v1, Ld2/j;->m:Ljava/lang/Object;

    .line 1265
    .line 1266
    check-cast v2, Lg3/n;

    .line 1267
    .line 1268
    if-nez v2, :cond_17

    .line 1269
    .line 1270
    goto :goto_13

    .line 1271
    :cond_17
    iget-object v2, p1, Lh3/m;->a:Ljava/lang/String;

    .line 1272
    .line 1273
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1274
    .line 1275
    .line 1276
    const-string v3, "Localization.getStringResource"

    .line 1277
    .line 1278
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1279
    .line 1280
    .line 1281
    move-result v2

    .line 1282
    if-nez v2, :cond_18

    .line 1283
    .line 1284
    check-cast p2, LM2/f;

    .line 1285
    .line 1286
    invoke-virtual {p2}, LM2/f;->a()V

    .line 1287
    .line 1288
    .line 1289
    goto :goto_13

    .line 1290
    :cond_18
    iget-object p1, p1, Lh3/m;->b:Ljava/lang/Object;

    .line 1291
    .line 1292
    check-cast p1, Lorg/json/JSONObject;

    .line 1293
    .line 1294
    :try_start_19
    const-string v2, "key"

    .line 1295
    .line 1296
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v2

    .line 1300
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1301
    .line 1302
    .line 1303
    move-result v3

    .line 1304
    if-eqz v3, :cond_19

    .line 1305
    .line 1306
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1307
    .line 1308
    .line 1309
    move-result-object p1

    .line 1310
    goto :goto_11

    .line 1311
    :catch_12
    move-exception p1

    .line 1312
    goto :goto_12

    .line 1313
    :cond_19
    move-object p1, v5

    .line 1314
    :goto_11
    iget-object v0, v1, Ld2/j;->m:Ljava/lang/Object;

    .line 1315
    .line 1316
    check-cast v0, Lg3/n;

    .line 1317
    .line 1318
    invoke-virtual {v0, v2, p1}, Lg3/n;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1319
    .line 1320
    .line 1321
    move-result-object p1

    .line 1322
    move-object v0, p2

    .line 1323
    check-cast v0, LM2/f;

    .line 1324
    .line 1325
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_19
    .catch Lorg/json/JSONException; {:try_start_19 .. :try_end_19} :catch_12

    .line 1326
    .line 1327
    .line 1328
    goto :goto_13

    .line 1329
    :goto_12
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1330
    .line 1331
    .line 1332
    move-result-object p1

    .line 1333
    check-cast p2, LM2/f;

    .line 1334
    .line 1335
    invoke-virtual {p2, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1336
    .line 1337
    .line 1338
    :goto_13
    return-void

    .line 1339
    :pswitch_19
    iget-object p1, p0, La3/b;->l:Ljava/lang/Object;

    .line 1340
    .line 1341
    check-cast p1, LL1/g;

    .line 1342
    .line 1343
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1344
    .line 1345
    .line 1346
    return-void

    .line 1347
    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_19
        :pswitch_0
        :pswitch_18
        :pswitch_17
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch

    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    :sswitch_data_0
    .sparse-switch
        -0x59804db0 -> :sswitch_e
        -0x3789da79 -> :sswitch_d
        -0x2dad73d5 -> :sswitch_c
        -0x2af4a94c -> :sswitch_b
        -0x2267c49c -> :sswitch_a
        -0x20b0f718 -> :sswitch_9
        -0xebc6f23 -> :sswitch_8
        -0xcd4cf9e -> :sswitch_7
        0xe6a45af -> :sswitch_6
        0x3436a200 -> :sswitch_5
        0x4341194a -> :sswitch_4
        0x52e10221 -> :sswitch_3
        0x5a408fa8 -> :sswitch_2
        0x63cbfa4a -> :sswitch_1
        0x7e576127 -> :sswitch_0
    .end sparse-switch

    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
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
    .end packed-switch
.end method

.method public p(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    const-string v0, "MediaCodecAudioRenderer"

    .line 2
    .line 3
    const-string v1, "Audio sink error"

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LX/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, La3/b;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ld0/I;

    .line 11
    .line 12
    iget-object v0, v0, Ld0/I;->S0:Ld0/o;

    .line 13
    .line 14
    iget-object v1, v0, Ld0/o;->a:Landroid/os/Handler;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    new-instance v2, Ld0/n;

    .line 19
    .line 20
    const/16 v3, 0x8

    .line 21
    .line 22
    invoke-direct {v2, v0, p1, v3}, Ld0/n;-><init>(Ld0/o;Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public s()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public v()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public w(Lg0/e;)V
    .locals 0

    .line 1
    return-void
.end method

.method public x(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public z(J)J
    .locals 0

    .line 1
    const-wide/16 p1, 0x1

    .line 2
    .line 3
    return-wide p1
.end method
