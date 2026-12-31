.class public abstract Ln0/G;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/regex/Pattern;

.field public static final b:Ljava/util/regex/Pattern;

.field public static final c:Ljava/util/regex/Pattern;

.field public static final d:Ljava/util/regex/Pattern;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "([a-z])=\\s?((?:.|\u000c)++)"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ln0/G;->a:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    const-string v0, "^([a-z])=$"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Ln0/G;->b:Ljava/util/regex/Pattern;

    .line 16
    .line 17
    const-string v0, "([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::((?:.|\u000c)*+))?"

    .line 18
    .line 19
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Ln0/G;->c:Ljava/util/regex/Pattern;

    .line 24
    .line 25
    const-string v0, "(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)"

    .line 26
    .line 27
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Ln0/G;->d:Ljava/util/regex/Pattern;

    .line 32
    .line 33
    return-void
.end method

.method public static a(Ljava/lang/String;)Ln0/F;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Ln0/E;

    .line 4
    .line 5
    invoke-direct {v1}, Ln0/E;-><init>()V

    .line 6
    .line 7
    .line 8
    sget-object v2, Ln0/A;->h:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v2, Ln0/A;->g:Ljava/lang/String;

    .line 18
    .line 19
    :goto_0
    sget-object v3, LX/G;->a:Ljava/lang/String;

    .line 20
    .line 21
    const/4 v3, -0x1

    .line 22
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    array-length v4, v2

    .line 27
    const/4 v5, 0x0

    .line 28
    move-object v0, v5

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v8, 0x0

    .line 31
    :goto_1
    iget-object v9, v1, Ln0/E;->b:Lv2/F;

    .line 32
    .line 33
    if-ge v7, v4, :cond_16

    .line 34
    .line 35
    aget-object v10, v2, v7

    .line 36
    .line 37
    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    invoke-virtual {v10}, Ljava/lang/String;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v11

    .line 45
    if-eqz v11, :cond_1

    .line 46
    .line 47
    :goto_2
    move v6, v3

    .line 48
    goto/16 :goto_a

    .line 49
    .line 50
    :cond_1
    sget-object v11, Ln0/G;->a:Ljava/util/regex/Pattern;

    .line 51
    .line 52
    invoke-virtual {v11, v10}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 53
    .line 54
    .line 55
    move-result-object v11

    .line 56
    invoke-virtual {v11}, Ljava/util/regex/Matcher;->matches()Z

    .line 57
    .line 58
    .line 59
    move-result v12

    .line 60
    const-string v13, "i"

    .line 61
    .line 62
    const/4 v14, 0x1

    .line 63
    if-nez v12, :cond_3

    .line 64
    .line 65
    sget-object v9, Ln0/G;->b:Ljava/util/regex/Pattern;

    .line 66
    .line 67
    invoke-virtual {v9, v10}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 68
    .line 69
    .line 70
    move-result-object v9

    .line 71
    invoke-virtual {v9}, Ljava/util/regex/Matcher;->matches()Z

    .line 72
    .line 73
    .line 74
    move-result v11

    .line 75
    if-eqz v11, :cond_2

    .line 76
    .line 77
    invoke-virtual {v9, v14}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    invoke-static {v9, v13}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    if-eqz v9, :cond_2

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_2
    const-string v0, "Malformed SDP line: "

    .line 89
    .line 90
    invoke-virtual {v0, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0, v5}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    throw v0

    .line 99
    :cond_3
    invoke-virtual {v11, v14}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v12

    .line 103
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    const/4 v15, 0x2

    .line 107
    invoke-virtual {v11, v15}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v12}, Ljava/lang/String;->hashCode()I

    .line 115
    .line 116
    .line 117
    move-result v16

    .line 118
    const/4 v6, 0x3

    .line 119
    const/4 v3, 0x4

    .line 120
    packed-switch v16, :pswitch_data_0

    .line 121
    .line 122
    .line 123
    :pswitch_0
    goto/16 :goto_3

    .line 124
    .line 125
    :pswitch_1
    const-string v13, "z"

    .line 126
    .line 127
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    if-eqz v12, :cond_4

    .line 132
    .line 133
    const/16 v12, 0xe

    .line 134
    .line 135
    goto/16 :goto_4

    .line 136
    .line 137
    :pswitch_2
    const-string v13, "v"

    .line 138
    .line 139
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v12

    .line 143
    if-eqz v12, :cond_4

    .line 144
    .line 145
    const/4 v12, 0x0

    .line 146
    goto/16 :goto_4

    .line 147
    .line 148
    :pswitch_3
    const-string v13, "u"

    .line 149
    .line 150
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v12

    .line 154
    if-eqz v12, :cond_4

    .line 155
    .line 156
    move v12, v3

    .line 157
    goto/16 :goto_4

    .line 158
    .line 159
    :pswitch_4
    const-string v13, "t"

    .line 160
    .line 161
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v12

    .line 165
    if-eqz v12, :cond_4

    .line 166
    .line 167
    const/16 v12, 0x9

    .line 168
    .line 169
    goto/16 :goto_4

    .line 170
    .line 171
    :pswitch_5
    const-string v13, "s"

    .line 172
    .line 173
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v12

    .line 177
    if-eqz v12, :cond_4

    .line 178
    .line 179
    move v12, v15

    .line 180
    goto/16 :goto_4

    .line 181
    .line 182
    :pswitch_6
    const-string v13, "r"

    .line 183
    .line 184
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v12

    .line 188
    if-eqz v12, :cond_4

    .line 189
    .line 190
    const/16 v12, 0xd

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :pswitch_7
    const-string v13, "p"

    .line 194
    .line 195
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v12

    .line 199
    if-eqz v12, :cond_4

    .line 200
    .line 201
    const/4 v12, 0x6

    .line 202
    goto :goto_4

    .line 203
    :pswitch_8
    const-string v13, "o"

    .line 204
    .line 205
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v12

    .line 209
    if-eqz v12, :cond_4

    .line 210
    .line 211
    move v12, v14

    .line 212
    goto :goto_4

    .line 213
    :pswitch_9
    const-string v13, "m"

    .line 214
    .line 215
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v12

    .line 219
    if-eqz v12, :cond_4

    .line 220
    .line 221
    const/16 v12, 0xc

    .line 222
    .line 223
    goto :goto_4

    .line 224
    :pswitch_a
    const-string v13, "k"

    .line 225
    .line 226
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v12

    .line 230
    if-eqz v12, :cond_4

    .line 231
    .line 232
    const/16 v12, 0xa

    .line 233
    .line 234
    goto :goto_4

    .line 235
    :pswitch_b
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v12

    .line 239
    if-eqz v12, :cond_4

    .line 240
    .line 241
    move v12, v6

    .line 242
    goto :goto_4

    .line 243
    :pswitch_c
    const-string v13, "e"

    .line 244
    .line 245
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v12

    .line 249
    if-eqz v12, :cond_4

    .line 250
    .line 251
    const/4 v12, 0x5

    .line 252
    goto :goto_4

    .line 253
    :pswitch_d
    const-string v13, "c"

    .line 254
    .line 255
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v12

    .line 259
    if-eqz v12, :cond_4

    .line 260
    .line 261
    const/4 v12, 0x7

    .line 262
    goto :goto_4

    .line 263
    :pswitch_e
    const-string v13, "b"

    .line 264
    .line 265
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v12

    .line 269
    if-eqz v12, :cond_4

    .line 270
    .line 271
    const/16 v12, 0x8

    .line 272
    .line 273
    goto :goto_4

    .line 274
    :pswitch_f
    const-string v13, "a"

    .line 275
    .line 276
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v12

    .line 280
    if-eqz v12, :cond_4

    .line 281
    .line 282
    const/16 v12, 0xb

    .line 283
    .line 284
    goto :goto_4

    .line 285
    :cond_4
    :goto_3
    const/4 v12, -0x1

    .line 286
    :goto_4
    packed-switch v12, :pswitch_data_1

    .line 287
    .line 288
    .line 289
    goto :goto_8

    .line 290
    :pswitch_10
    if-eqz v0, :cond_5

    .line 291
    .line 292
    :try_start_0
    invoke-virtual {v0}, Ln0/a;->a()Ln0/c;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {v9, v0}, Lv2/C;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 297
    .line 298
    .line 299
    goto :goto_6

    .line 300
    :catch_0
    move-exception v0

    .line 301
    goto :goto_5

    .line 302
    :catch_1
    move-exception v0

    .line 303
    :goto_5
    invoke-static {v5, v0}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    throw v0

    .line 308
    :cond_5
    :goto_6
    sget-object v0, Ln0/G;->d:Ljava/util/regex/Pattern;

    .line 309
    .line 310
    invoke-virtual {v0, v11}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 315
    .line 316
    .line 317
    move-result v8

    .line 318
    const-string v9, "Malformed SDP media description line: "

    .line 319
    .line 320
    if-eqz v8, :cond_7

    .line 321
    .line 322
    invoke-virtual {v0, v14}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v8

    .line 326
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0, v15}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v10

    .line 333
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v6

    .line 340
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v0, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 348
    .line 349
    .line 350
    :try_start_1
    new-instance v3, Ln0/a;

    .line 351
    .line 352
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 353
    .line 354
    .line 355
    move-result v10

    .line 356
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 357
    .line 358
    .line 359
    move-result v0

    .line 360
    invoke-direct {v3, v10, v0, v8, v6}, Ln0/a;-><init>(IILjava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_2

    .line 361
    .line 362
    .line 363
    move-object v0, v3

    .line 364
    goto :goto_7

    .line 365
    :catch_2
    move-exception v0

    .line 366
    const-string v3, "SDPParser"

    .line 367
    .line 368
    invoke-virtual {v9, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v6

    .line 372
    invoke-static {v3, v6, v0}, LX/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 373
    .line 374
    .line 375
    move-object v0, v5

    .line 376
    :goto_7
    if-nez v0, :cond_6

    .line 377
    .line 378
    move v8, v14

    .line 379
    goto :goto_8

    .line 380
    :cond_6
    const/4 v8, 0x0

    .line 381
    :goto_8
    const/4 v6, -0x1

    .line 382
    goto/16 :goto_a

    .line 383
    .line 384
    :cond_7
    invoke-virtual {v9, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    invoke-static {v0, v5}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    throw v0

    .line 393
    :pswitch_11
    if-eqz v8, :cond_8

    .line 394
    .line 395
    goto :goto_8

    .line 396
    :cond_8
    sget-object v3, Ln0/G;->c:Ljava/util/regex/Pattern;

    .line 397
    .line 398
    invoke-virtual {v3, v11}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 399
    .line 400
    .line 401
    move-result-object v3

    .line 402
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->matches()Z

    .line 403
    .line 404
    .line 405
    move-result v6

    .line 406
    if-eqz v6, :cond_b

    .line 407
    .line 408
    invoke-virtual {v3, v14}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v6

    .line 412
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 413
    .line 414
    .line 415
    invoke-virtual {v3, v15}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v3

    .line 419
    if-nez v3, :cond_9

    .line 420
    .line 421
    const-string v3, ""

    .line 422
    .line 423
    :cond_9
    if-nez v0, :cond_a

    .line 424
    .line 425
    iget-object v9, v1, Ln0/E;->a:Ljava/util/HashMap;

    .line 426
    .line 427
    invoke-virtual {v9, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    goto :goto_8

    .line 431
    :cond_a
    iget-object v9, v0, Ln0/a;->e:Ljava/util/HashMap;

    .line 432
    .line 433
    invoke-virtual {v9, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    goto :goto_8

    .line 437
    :cond_b
    const-string v0, "Malformed Attribute line: "

    .line 438
    .line 439
    invoke-virtual {v0, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    invoke-static {v0, v5}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    throw v0

    .line 448
    :pswitch_12
    if-eqz v8, :cond_c

    .line 449
    .line 450
    goto :goto_8

    .line 451
    :cond_c
    if-nez v0, :cond_d

    .line 452
    .line 453
    iput-object v11, v1, Ln0/E;->i:Ljava/lang/String;

    .line 454
    .line 455
    goto :goto_8

    .line 456
    :cond_d
    iput-object v11, v0, Ln0/a;->i:Ljava/lang/String;

    .line 457
    .line 458
    goto :goto_8

    .line 459
    :pswitch_13
    iput-object v11, v1, Ln0/E;->f:Ljava/lang/String;

    .line 460
    .line 461
    goto :goto_8

    .line 462
    :pswitch_14
    if-eqz v8, :cond_e

    .line 463
    .line 464
    goto :goto_8

    .line 465
    :cond_e
    const-string v3, ":\\s?"

    .line 466
    .line 467
    const/4 v6, -0x1

    .line 468
    invoke-virtual {v11, v3, v6}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v3

    .line 472
    array-length v9, v3

    .line 473
    if-ne v9, v15, :cond_f

    .line 474
    .line 475
    move v9, v14

    .line 476
    goto :goto_9

    .line 477
    :cond_f
    const/4 v9, 0x0

    .line 478
    :goto_9
    invoke-static {v9}, La/a;->i(Z)V

    .line 479
    .line 480
    .line 481
    aget-object v3, v3, v14

    .line 482
    .line 483
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 484
    .line 485
    .line 486
    move-result v3

    .line 487
    if-nez v0, :cond_10

    .line 488
    .line 489
    mul-int/lit16 v3, v3, 0x3e8

    .line 490
    .line 491
    iput v3, v1, Ln0/E;->c:I

    .line 492
    .line 493
    goto :goto_a

    .line 494
    :cond_10
    mul-int/lit16 v3, v3, 0x3e8

    .line 495
    .line 496
    iput v3, v0, Ln0/a;->f:I

    .line 497
    .line 498
    goto :goto_a

    .line 499
    :pswitch_15
    const/4 v6, -0x1

    .line 500
    if-eqz v8, :cond_11

    .line 501
    .line 502
    goto :goto_a

    .line 503
    :cond_11
    if-nez v0, :cond_12

    .line 504
    .line 505
    iput-object v11, v1, Ln0/E;->h:Ljava/lang/String;

    .line 506
    .line 507
    goto :goto_a

    .line 508
    :cond_12
    iput-object v11, v0, Ln0/a;->h:Ljava/lang/String;

    .line 509
    .line 510
    goto :goto_a

    .line 511
    :pswitch_16
    const/4 v6, -0x1

    .line 512
    iput-object v11, v1, Ln0/E;->l:Ljava/lang/String;

    .line 513
    .line 514
    goto :goto_a

    .line 515
    :pswitch_17
    const/4 v6, -0x1

    .line 516
    iput-object v11, v1, Ln0/E;->k:Ljava/lang/String;

    .line 517
    .line 518
    goto :goto_a

    .line 519
    :pswitch_18
    const/4 v6, -0x1

    .line 520
    invoke-static {v11}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 521
    .line 522
    .line 523
    move-result-object v3

    .line 524
    iput-object v3, v1, Ln0/E;->g:Landroid/net/Uri;

    .line 525
    .line 526
    goto :goto_a

    .line 527
    :pswitch_19
    const/4 v6, -0x1

    .line 528
    if-eqz v8, :cond_13

    .line 529
    .line 530
    goto :goto_a

    .line 531
    :cond_13
    if-nez v0, :cond_14

    .line 532
    .line 533
    iput-object v11, v1, Ln0/E;->j:Ljava/lang/String;

    .line 534
    .line 535
    goto :goto_a

    .line 536
    :cond_14
    iput-object v11, v0, Ln0/a;->g:Ljava/lang/String;

    .line 537
    .line 538
    goto :goto_a

    .line 539
    :pswitch_1a
    const/4 v6, -0x1

    .line 540
    iput-object v11, v1, Ln0/E;->d:Ljava/lang/String;

    .line 541
    .line 542
    goto :goto_a

    .line 543
    :pswitch_1b
    const/4 v6, -0x1

    .line 544
    iput-object v11, v1, Ln0/E;->e:Ljava/lang/String;

    .line 545
    .line 546
    goto :goto_a

    .line 547
    :pswitch_1c
    const/4 v6, -0x1

    .line 548
    const-string v3, "0"

    .line 549
    .line 550
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 551
    .line 552
    .line 553
    move-result v3

    .line 554
    if-eqz v3, :cond_15

    .line 555
    .line 556
    :goto_a
    add-int/lit8 v7, v7, 0x1

    .line 557
    .line 558
    move v3, v6

    .line 559
    goto/16 :goto_1

    .line 560
    .line 561
    :cond_15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 562
    .line 563
    const-string v1, "SDP version "

    .line 564
    .line 565
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 569
    .line 570
    .line 571
    const-string v1, " is not supported."

    .line 572
    .line 573
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 574
    .line 575
    .line 576
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v0

    .line 580
    invoke-static {v0, v5}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 581
    .line 582
    .line 583
    move-result-object v0

    .line 584
    throw v0

    .line 585
    :cond_16
    if-eqz v0, :cond_17

    .line 586
    .line 587
    :try_start_2
    invoke-virtual {v0}, Ln0/a;->a()Ln0/c;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    invoke-virtual {v9, v0}, Lv2/C;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_3

    .line 592
    .line 593
    .line 594
    goto :goto_c

    .line 595
    :catch_3
    move-exception v0

    .line 596
    goto :goto_b

    .line 597
    :catch_4
    move-exception v0

    .line 598
    :goto_b
    invoke-static {v5, v0}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 599
    .line 600
    .line 601
    move-result-object v0

    .line 602
    throw v0

    .line 603
    :cond_17
    :goto_c
    :try_start_3
    new-instance v0, Ln0/F;

    .line 604
    .line 605
    invoke-direct {v0, v1}, Ln0/F;-><init>(Ln0/E;)V
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_6
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_5

    .line 606
    .line 607
    .line 608
    return-object v0

    .line 609
    :catch_5
    move-exception v0

    .line 610
    goto :goto_d

    .line 611
    :catch_6
    move-exception v0

    .line 612
    :goto_d
    invoke-static {v5, v0}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    throw v0

    .line 617
    :pswitch_data_0
    .packed-switch 0x61
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_0
        :pswitch_c
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_b
        :pswitch_0
        :pswitch_a
        :pswitch_0
        :pswitch_9
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch

    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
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
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
    .end packed-switch
.end method
