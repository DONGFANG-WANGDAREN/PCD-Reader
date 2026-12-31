.class public final Ld0/w;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final r:Ljava/lang/Object;

.field public static s:Ljava/util/concurrent/ScheduledExecutorService;

.field public static t:I


# instance fields
.field public final a:Landroid/media/AudioTrack;

.field public final b:Ld0/m;

.field public final c:La3/b;

.field public d:LB2/b;

.field public final e:Ld0/y;

.field public final f:Z

.field public final g:I

.field public final h:LC1/i;

.field public final i:LX/n;

.field public j:Z

.field public k:J

.field public l:J

.field public m:J

.field public n:Ljava/nio/ByteBuffer;

.field public o:I

.field public p:I

.field public q:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ld0/w;->r:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/media/AudioTrack;Ld0/m;La3/b;LX/B;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld0/w;->a:Landroid/media/AudioTrack;

    .line 5
    .line 6
    iput-object p2, p0, Ld0/w;->b:Ld0/m;

    .line 7
    .line 8
    iput-object p3, p0, Ld0/w;->c:La3/b;

    .line 9
    .line 10
    new-instance v0, LX/n;

    .line 11
    .line 12
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, LX/n;-><init>(Ljava/lang/Thread;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Ld0/w;->i:LX/n;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    iput-boolean v1, v0, LX/n;->i:Z

    .line 23
    .line 24
    iget v0, p2, Ld0/m;->a:I

    .line 25
    .line 26
    invoke-static {v0}, LX/G;->H(I)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput-boolean v0, p0, Ld0/w;->f:Z

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget v0, p2, Ld0/m;->c:I

    .line 35
    .line 36
    invoke-static {v0}, Ljava/lang/Integer;->bitCount(I)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget v1, p2, Ld0/m;->a:I

    .line 41
    .line 42
    invoke-static {v1}, LX/G;->s(I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    mul-int/2addr v1, v0

    .line 47
    iput v1, p0, Ld0/w;->g:I

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 v0, -0x1

    .line 51
    iput v0, p0, Ld0/w;->g:I

    .line 52
    .line 53
    :goto_0
    new-instance v1, Ld0/y;

    .line 54
    .line 55
    new-instance v2, La3/b;

    .line 56
    .line 57
    const/4 v0, 0x4

    .line 58
    invoke-direct {v2, v0, p0}, La3/b;-><init>(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget v5, p2, Ld0/m;->a:I

    .line 62
    .line 63
    iget v6, p0, Ld0/w;->g:I

    .line 64
    .line 65
    iget v7, p2, Ld0/m;->f:I

    .line 66
    .line 67
    move-object v4, p1

    .line 68
    move-object v3, p4

    .line 69
    invoke-direct/range {v1 .. v7}, Ld0/y;-><init>(La3/b;LX/B;Landroid/media/AudioTrack;III)V

    .line 70
    .line 71
    .line 72
    iput-object v1, p0, Ld0/w;->e:Ld0/y;

    .line 73
    .line 74
    if-eqz p3, :cond_1

    .line 75
    .line 76
    new-instance p1, LB2/b;

    .line 77
    .line 78
    invoke-direct {p1, v4, p3}, LB2/b;-><init>(Landroid/media/AudioTrack;La3/b;)V

    .line 79
    .line 80
    .line 81
    iput-object p1, p0, Ld0/w;->d:LB2/b;

    .line 82
    .line 83
    :cond_1
    invoke-virtual {p0}, Ld0/w;->c()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_2

    .line 88
    .line 89
    new-instance p1, LC1/i;

    .line 90
    .line 91
    invoke-direct {p1, p0}, LC1/i;-><init>(Ld0/w;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    const/4 p1, 0x0

    .line 96
    :goto_1
    iput-object p1, p0, Ld0/w;->h:LC1/i;

    .line 97
    .line 98
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Ld0/w;->e:Ld0/y;

    .line 4
    .line 5
    iget-object v2, v1, Ld0/y;->b:LX/B;

    .line 6
    .line 7
    iget-object v3, v1, Ld0/y;->h:Ld0/t;

    .line 8
    .line 9
    iget-object v4, v1, Ld0/y;->d:Landroid/media/AudioTrack;

    .line 10
    .line 11
    invoke-virtual {v4}, Landroid/media/AudioTrack;->getPlayState()I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    const-wide/16 v7, 0x3e8

    .line 16
    .line 17
    const-wide/16 v9, 0x0

    .line 18
    .line 19
    const/4 v12, 0x1

    .line 20
    const/4 v13, 0x3

    .line 21
    if-ne v5, v13, :cond_19

    .line 22
    .line 23
    iget-object v5, v1, Ld0/y;->c:[J

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 29
    .line 30
    .line 31
    move-result-wide v14

    .line 32
    div-long/2addr v14, v7

    .line 33
    move-wide/from16 v16, v7

    .line 34
    .line 35
    iget-wide v7, v1, Ld0/y;->l:J

    .line 36
    .line 37
    sub-long v7, v14, v7

    .line 38
    .line 39
    const-wide/16 v18, 0x7530

    .line 40
    .line 41
    cmp-long v7, v7, v18

    .line 42
    .line 43
    if-ltz v7, :cond_2

    .line 44
    .line 45
    invoke-virtual {v1}, Ld0/y;->a()J

    .line 46
    .line 47
    .line 48
    move-result-wide v7

    .line 49
    iget v13, v1, Ld0/y;->e:I

    .line 50
    .line 51
    invoke-static {v7, v8, v13}, LX/G;->S(JI)J

    .line 52
    .line 53
    .line 54
    move-result-wide v7

    .line 55
    cmp-long v13, v7, v9

    .line 56
    .line 57
    if-nez v13, :cond_0

    .line 58
    .line 59
    goto/16 :goto_5

    .line 60
    .line 61
    :cond_0
    iget v13, v1, Ld0/y;->s:I

    .line 62
    .line 63
    iget v6, v1, Ld0/y;->i:F

    .line 64
    .line 65
    invoke-static {v7, v8, v6}, LX/G;->C(JF)J

    .line 66
    .line 67
    .line 68
    move-result-wide v6

    .line 69
    sub-long/2addr v6, v14

    .line 70
    aput-wide v6, v5, v13

    .line 71
    .line 72
    iget v6, v1, Ld0/y;->s:I

    .line 73
    .line 74
    add-int/2addr v6, v12

    .line 75
    const/16 v7, 0xa

    .line 76
    .line 77
    rem-int/2addr v6, v7

    .line 78
    iput v6, v1, Ld0/y;->s:I

    .line 79
    .line 80
    iget v6, v1, Ld0/y;->t:I

    .line 81
    .line 82
    if-ge v6, v7, :cond_1

    .line 83
    .line 84
    add-int/2addr v6, v12

    .line 85
    iput v6, v1, Ld0/y;->t:I

    .line 86
    .line 87
    :cond_1
    iput-wide v14, v1, Ld0/y;->l:J

    .line 88
    .line 89
    iput-wide v9, v1, Ld0/y;->k:J

    .line 90
    .line 91
    const/4 v6, 0x0

    .line 92
    :goto_0
    iget v7, v1, Ld0/y;->t:I

    .line 93
    .line 94
    if-ge v6, v7, :cond_2

    .line 95
    .line 96
    iget-wide v12, v1, Ld0/y;->k:J

    .line 97
    .line 98
    aget-wide v20, v5, v6

    .line 99
    .line 100
    move-wide/from16 v22, v12

    .line 101
    .line 102
    int-to-long v11, v7

    .line 103
    div-long v20, v20, v11

    .line 104
    .line 105
    add-long v11, v20, v22

    .line 106
    .line 107
    iput-wide v11, v1, Ld0/y;->k:J

    .line 108
    .line 109
    add-int/lit8 v6, v6, 0x1

    .line 110
    .line 111
    const/4 v12, 0x1

    .line 112
    goto :goto_0

    .line 113
    :cond_2
    iget-wide v5, v1, Ld0/y;->n:J

    .line 114
    .line 115
    iget-boolean v7, v1, Ld0/y;->g:Z

    .line 116
    .line 117
    const-string v11, "AudioTrackAudioOutput"

    .line 118
    .line 119
    if-eqz v7, :cond_4

    .line 120
    .line 121
    iget-object v7, v1, Ld0/y;->m:Ljava/lang/reflect/Method;

    .line 122
    .line 123
    if-eqz v7, :cond_4

    .line 124
    .line 125
    const-wide/32 v20, 0x7a120

    .line 126
    .line 127
    .line 128
    iget-wide v12, v1, Ld0/y;->o:J

    .line 129
    .line 130
    sub-long v12, v14, v12

    .line 131
    .line 132
    cmp-long v12, v12, v20

    .line 133
    .line 134
    if-ltz v12, :cond_5

    .line 135
    .line 136
    const/4 v12, 0x0

    .line 137
    :try_start_0
    invoke-virtual {v7, v4, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    check-cast v7, Ljava/lang/Integer;

    .line 142
    .line 143
    sget-object v13, LX/G;->a:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 146
    .line 147
    .line 148
    move-result v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 149
    int-to-long v12, v7

    .line 150
    mul-long v12, v12, v16

    .line 151
    .line 152
    :try_start_1
    iget-wide v8, v1, Ld0/y;->f:J

    .line 153
    .line 154
    sub-long/2addr v12, v8

    .line 155
    iput-wide v12, v1, Ld0/y;->n:J

    .line 156
    .line 157
    const-wide/16 v8, 0x0

    .line 158
    .line 159
    invoke-static {v12, v13, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 160
    .line 161
    .line 162
    move-result-wide v12

    .line 163
    iput-wide v12, v1, Ld0/y;->n:J

    .line 164
    .line 165
    const-wide/32 v8, 0x989680

    .line 166
    .line 167
    .line 168
    cmp-long v8, v12, v8

    .line 169
    .line 170
    if-lez v8, :cond_3

    .line 171
    .line 172
    new-instance v8, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    const-string v9, "Ignoring impossibly large audio latency: "

    .line 175
    .line 176
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v8, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v8

    .line 186
    invoke-static {v11, v8}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    const-wide/16 v8, 0x0

    .line 190
    .line 191
    iput-wide v8, v1, Ld0/y;->n:J
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :catch_0
    const/4 v8, 0x0

    .line 195
    goto :goto_1

    .line 196
    :catch_1
    move-object v8, v12

    .line 197
    :goto_1
    iput-object v8, v1, Ld0/y;->m:Ljava/lang/reflect/Method;

    .line 198
    .line 199
    :cond_3
    :goto_2
    iput-wide v14, v1, Ld0/y;->o:J

    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_4
    const-wide/32 v20, 0x7a120

    .line 203
    .line 204
    .line 205
    :cond_5
    :goto_3
    iget-wide v8, v1, Ld0/y;->n:J

    .line 206
    .line 207
    cmp-long v5, v5, v8

    .line 208
    .line 209
    if-eqz v5, :cond_6

    .line 210
    .line 211
    const/4 v8, 0x1

    .line 212
    goto :goto_4

    .line 213
    :cond_6
    const/4 v8, 0x0

    .line 214
    :goto_4
    iget v5, v1, Ld0/y;->i:F

    .line 215
    .line 216
    invoke-virtual {v1, v14, v15}, Ld0/y;->b(J)J

    .line 217
    .line 218
    .line 219
    move-result-wide v9

    .line 220
    iget-object v6, v3, Ld0/t;->a:Ld0/s;

    .line 221
    .line 222
    iget-object v12, v3, Ld0/t;->a:Ld0/s;

    .line 223
    .line 224
    iget v13, v3, Ld0/t;->b:I

    .line 225
    .line 226
    if-nez v8, :cond_7

    .line 227
    .line 228
    iget-wide v7, v3, Ld0/t;->g:J

    .line 229
    .line 230
    sub-long v7, v14, v7

    .line 231
    .line 232
    move-wide/from16 v25, v7

    .line 233
    .line 234
    iget-wide v7, v3, Ld0/t;->f:J

    .line 235
    .line 236
    cmp-long v7, v25, v7

    .line 237
    .line 238
    if-gez v7, :cond_7

    .line 239
    .line 240
    :goto_5
    move-object/from16 v25, v1

    .line 241
    .line 242
    move-object/from16 v28, v2

    .line 243
    .line 244
    move-object v0, v3

    .line 245
    move-object/from16 v27, v4

    .line 246
    .line 247
    goto/16 :goto_b

    .line 248
    .line 249
    :cond_7
    iput-wide v14, v3, Ld0/t;->g:J

    .line 250
    .line 251
    iget-object v7, v6, Ld0/s;->a:Landroid/media/AudioTrack;

    .line 252
    .line 253
    iget-object v8, v6, Ld0/s;->b:Landroid/media/AudioTimestamp;

    .line 254
    .line 255
    invoke-virtual {v7, v8}, Landroid/media/AudioTrack;->getTimestamp(Landroid/media/AudioTimestamp;)Z

    .line 256
    .line 257
    .line 258
    move-result v7

    .line 259
    if-eqz v7, :cond_a

    .line 260
    .line 261
    move-object/from16 v25, v1

    .line 262
    .line 263
    iget-wide v0, v8, Landroid/media/AudioTimestamp;->framePosition:J

    .line 264
    .line 265
    move-wide/from16 v26, v9

    .line 266
    .line 267
    iget-wide v9, v6, Ld0/s;->d:J

    .line 268
    .line 269
    cmp-long v28, v9, v0

    .line 270
    .line 271
    if-lez v28, :cond_9

    .line 272
    .line 273
    move-object/from16 v28, v2

    .line 274
    .line 275
    iget-boolean v2, v6, Ld0/s;->f:Z

    .line 276
    .line 277
    if-eqz v2, :cond_8

    .line 278
    .line 279
    move-wide/from16 v29, v9

    .line 280
    .line 281
    iget-wide v9, v6, Ld0/s;->g:J

    .line 282
    .line 283
    add-long v9, v9, v29

    .line 284
    .line 285
    iput-wide v9, v6, Ld0/s;->g:J

    .line 286
    .line 287
    const/4 v2, 0x0

    .line 288
    iput-boolean v2, v6, Ld0/s;->f:Z

    .line 289
    .line 290
    goto :goto_6

    .line 291
    :cond_8
    iget-wide v9, v6, Ld0/s;->c:J

    .line 292
    .line 293
    const-wide/16 v29, 0x1

    .line 294
    .line 295
    add-long v9, v9, v29

    .line 296
    .line 297
    iput-wide v9, v6, Ld0/s;->c:J

    .line 298
    .line 299
    goto :goto_6

    .line 300
    :cond_9
    move-object/from16 v28, v2

    .line 301
    .line 302
    :goto_6
    iput-wide v0, v6, Ld0/s;->d:J

    .line 303
    .line 304
    iget-wide v9, v6, Ld0/s;->g:J

    .line 305
    .line 306
    add-long/2addr v0, v9

    .line 307
    iget-wide v9, v6, Ld0/s;->c:J

    .line 308
    .line 309
    const/16 v2, 0x20

    .line 310
    .line 311
    shl-long/2addr v9, v2

    .line 312
    add-long/2addr v0, v9

    .line 313
    iput-wide v0, v6, Ld0/s;->e:J

    .line 314
    .line 315
    goto :goto_7

    .line 316
    :cond_a
    move-object/from16 v25, v1

    .line 317
    .line 318
    move-object/from16 v28, v2

    .line 319
    .line 320
    move-wide/from16 v26, v9

    .line 321
    .line 322
    :goto_7
    if-eqz v7, :cond_d

    .line 323
    .line 324
    iget-object v1, v3, Ld0/t;->c:La3/b;

    .line 325
    .line 326
    iget-wide v9, v8, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 327
    .line 328
    div-long v9, v9, v16

    .line 329
    .line 330
    move-object/from16 v29, v1

    .line 331
    .line 332
    iget-wide v0, v12, Ld0/s;->e:J

    .line 333
    .line 334
    iget-object v2, v12, Ld0/s;->b:Landroid/media/AudioTimestamp;

    .line 335
    .line 336
    move/from16 v32, v7

    .line 337
    .line 338
    move-object/from16 v31, v8

    .line 339
    .line 340
    iget-wide v7, v2, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 341
    .line 342
    div-long v7, v7, v16

    .line 343
    .line 344
    invoke-static {v0, v1, v13}, LX/G;->S(JI)J

    .line 345
    .line 346
    .line 347
    move-result-wide v0

    .line 348
    sub-long v7, v14, v7

    .line 349
    .line 350
    invoke-static {v7, v8, v5}, LX/G;->z(JF)J

    .line 351
    .line 352
    .line 353
    move-result-wide v7

    .line 354
    add-long/2addr v7, v0

    .line 355
    sub-long v0, v9, v14

    .line 356
    .line 357
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(J)J

    .line 358
    .line 359
    .line 360
    move-result-wide v0

    .line 361
    const-wide/32 v33, 0x4c4b40

    .line 362
    .line 363
    .line 364
    cmp-long v0, v0, v33

    .line 365
    .line 366
    const-string v1, ", "

    .line 367
    .line 368
    if-lez v0, :cond_b

    .line 369
    .line 370
    iget-wide v7, v6, Ld0/s;->e:J

    .line 371
    .line 372
    invoke-virtual/range {v29 .. v29}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 373
    .line 374
    .line 375
    new-instance v0, Ljava/lang/StringBuilder;

    .line 376
    .line 377
    const-string v2, "Spurious audio timestamp (system clock mismatch): "

    .line 378
    .line 379
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 386
    .line 387
    .line 388
    invoke-virtual {v0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 389
    .line 390
    .line 391
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v0, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    move-wide/from16 v7, v26

    .line 401
    .line 402
    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 406
    .line 407
    .line 408
    move-object/from16 v1, v29

    .line 409
    .line 410
    iget-object v1, v1, La3/b;->l:Ljava/lang/Object;

    .line 411
    .line 412
    check-cast v1, Ld0/w;

    .line 413
    .line 414
    invoke-virtual {v1}, Ld0/w;->b()J

    .line 415
    .line 416
    .line 417
    move-result-wide v1

    .line 418
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-static {v11, v0}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    const/4 v2, 0x4

    .line 429
    invoke-virtual {v3, v2}, Ld0/t;->a(I)V

    .line 430
    .line 431
    .line 432
    move-object v0, v3

    .line 433
    move-object/from16 v27, v4

    .line 434
    .line 435
    goto :goto_8

    .line 436
    :cond_b
    move-object v0, v3

    .line 437
    move-wide/from16 v2, v26

    .line 438
    .line 439
    sub-long/2addr v7, v2

    .line 440
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(J)J

    .line 441
    .line 442
    .line 443
    move-result-wide v7

    .line 444
    cmp-long v7, v7, v33

    .line 445
    .line 446
    if-lez v7, :cond_c

    .line 447
    .line 448
    iget-wide v7, v6, Ld0/s;->e:J

    .line 449
    .line 450
    invoke-virtual/range {v29 .. v29}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 451
    .line 452
    .line 453
    move-object/from16 v26, v0

    .line 454
    .line 455
    new-instance v0, Ljava/lang/StringBuilder;

    .line 456
    .line 457
    move-object/from16 v27, v4

    .line 458
    .line 459
    const-string v4, "Spurious audio timestamp (frame position mismatch): "

    .line 460
    .line 461
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 465
    .line 466
    .line 467
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 468
    .line 469
    .line 470
    invoke-virtual {v0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 471
    .line 472
    .line 473
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 474
    .line 475
    .line 476
    invoke-virtual {v0, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 477
    .line 478
    .line 479
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 480
    .line 481
    .line 482
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 486
    .line 487
    .line 488
    move-object/from16 v1, v29

    .line 489
    .line 490
    iget-object v1, v1, La3/b;->l:Ljava/lang/Object;

    .line 491
    .line 492
    check-cast v1, Ld0/w;

    .line 493
    .line 494
    invoke-virtual {v1}, Ld0/w;->b()J

    .line 495
    .line 496
    .line 497
    move-result-wide v1

    .line 498
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 499
    .line 500
    .line 501
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    invoke-static {v11, v0}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    move-object/from16 v0, v26

    .line 509
    .line 510
    const/4 v2, 0x4

    .line 511
    invoke-virtual {v0, v2}, Ld0/t;->a(I)V

    .line 512
    .line 513
    .line 514
    goto :goto_9

    .line 515
    :cond_c
    move-object/from16 v27, v4

    .line 516
    .line 517
    const/4 v2, 0x4

    .line 518
    iget v1, v0, Ld0/t;->d:I

    .line 519
    .line 520
    if-ne v1, v2, :cond_e

    .line 521
    .line 522
    const/4 v1, 0x0

    .line 523
    invoke-virtual {v0, v1}, Ld0/t;->a(I)V

    .line 524
    .line 525
    .line 526
    goto :goto_9

    .line 527
    :cond_d
    move-object v0, v3

    .line 528
    move-object/from16 v27, v4

    .line 529
    .line 530
    move/from16 v32, v7

    .line 531
    .line 532
    move-object/from16 v31, v8

    .line 533
    .line 534
    :goto_8
    const/4 v2, 0x4

    .line 535
    :cond_e
    :goto_9
    iget v1, v0, Ld0/t;->d:I

    .line 536
    .line 537
    if-eqz v1, :cond_17

    .line 538
    .line 539
    const/4 v8, 0x1

    .line 540
    if-eq v1, v8, :cond_12

    .line 541
    .line 542
    const/4 v4, 0x2

    .line 543
    if-eq v1, v4, :cond_11

    .line 544
    .line 545
    const/4 v3, 0x3

    .line 546
    if-eq v1, v3, :cond_10

    .line 547
    .line 548
    if-ne v1, v2, :cond_f

    .line 549
    .line 550
    goto/16 :goto_b

    .line 551
    .line 552
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 553
    .line 554
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 555
    .line 556
    .line 557
    throw v0

    .line 558
    :cond_10
    if-eqz v32, :cond_1a

    .line 559
    .line 560
    const/4 v1, 0x0

    .line 561
    invoke-virtual {v0, v1}, Ld0/t;->a(I)V

    .line 562
    .line 563
    .line 564
    goto/16 :goto_c

    .line 565
    .line 566
    :cond_11
    const/4 v1, 0x0

    .line 567
    if-nez v32, :cond_1b

    .line 568
    .line 569
    invoke-virtual {v0, v1}, Ld0/t;->a(I)V

    .line 570
    .line 571
    .line 572
    goto/16 :goto_c

    .line 573
    .line 574
    :cond_12
    move-object/from16 v3, v31

    .line 575
    .line 576
    if-eqz v32, :cond_16

    .line 577
    .line 578
    iget-wide v1, v6, Ld0/s;->e:J

    .line 579
    .line 580
    iget-wide v9, v0, Ld0/t;->h:J

    .line 581
    .line 582
    cmp-long v1, v1, v9

    .line 583
    .line 584
    if-gtz v1, :cond_13

    .line 585
    .line 586
    goto :goto_a

    .line 587
    :cond_13
    iget-wide v1, v0, Ld0/t;->i:J

    .line 588
    .line 589
    invoke-static {v9, v10, v13}, LX/G;->S(JI)J

    .line 590
    .line 591
    .line 592
    move-result-wide v9

    .line 593
    sub-long v1, v14, v1

    .line 594
    .line 595
    invoke-static {v1, v2, v5}, LX/G;->z(JF)J

    .line 596
    .line 597
    .line 598
    move-result-wide v1

    .line 599
    add-long/2addr v1, v9

    .line 600
    iget-wide v9, v12, Ld0/s;->e:J

    .line 601
    .line 602
    iget-object v4, v12, Ld0/s;->b:Landroid/media/AudioTimestamp;

    .line 603
    .line 604
    iget-wide v11, v4, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 605
    .line 606
    div-long v11, v11, v16

    .line 607
    .line 608
    invoke-static {v9, v10, v13}, LX/G;->S(JI)J

    .line 609
    .line 610
    .line 611
    move-result-wide v9

    .line 612
    sub-long v11, v14, v11

    .line 613
    .line 614
    invoke-static {v11, v12, v5}, LX/G;->z(JF)J

    .line 615
    .line 616
    .line 617
    move-result-wide v4

    .line 618
    add-long/2addr v4, v9

    .line 619
    sub-long/2addr v4, v1

    .line 620
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    .line 621
    .line 622
    .line 623
    move-result-wide v1

    .line 624
    cmp-long v1, v1, v16

    .line 625
    .line 626
    if-gez v1, :cond_14

    .line 627
    .line 628
    const/4 v4, 0x2

    .line 629
    invoke-virtual {v0, v4}, Ld0/t;->a(I)V

    .line 630
    .line 631
    .line 632
    goto :goto_b

    .line 633
    :cond_14
    :goto_a
    iget-wide v1, v0, Ld0/t;->e:J

    .line 634
    .line 635
    sub-long/2addr v14, v1

    .line 636
    const-wide/32 v1, 0x1e8480

    .line 637
    .line 638
    .line 639
    cmp-long v1, v14, v1

    .line 640
    .line 641
    if-lez v1, :cond_15

    .line 642
    .line 643
    const/4 v1, 0x3

    .line 644
    invoke-virtual {v0, v1}, Ld0/t;->a(I)V

    .line 645
    .line 646
    .line 647
    goto :goto_b

    .line 648
    :cond_15
    iget-wide v1, v6, Ld0/s;->e:J

    .line 649
    .line 650
    iput-wide v1, v0, Ld0/t;->h:J

    .line 651
    .line 652
    iget-wide v1, v3, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 653
    .line 654
    div-long v1, v1, v16

    .line 655
    .line 656
    iput-wide v1, v0, Ld0/t;->i:J

    .line 657
    .line 658
    goto :goto_b

    .line 659
    :cond_16
    const/4 v1, 0x0

    .line 660
    invoke-virtual {v0, v1}, Ld0/t;->a(I)V

    .line 661
    .line 662
    .line 663
    goto :goto_c

    .line 664
    :cond_17
    move-object/from16 v3, v31

    .line 665
    .line 666
    const/4 v1, 0x0

    .line 667
    if-eqz v32, :cond_18

    .line 668
    .line 669
    iget-wide v2, v3, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 670
    .line 671
    div-long v4, v2, v16

    .line 672
    .line 673
    iget-wide v9, v0, Ld0/t;->e:J

    .line 674
    .line 675
    cmp-long v4, v4, v9

    .line 676
    .line 677
    if-ltz v4, :cond_1b

    .line 678
    .line 679
    iget-wide v4, v6, Ld0/s;->e:J

    .line 680
    .line 681
    iput-wide v4, v0, Ld0/t;->h:J

    .line 682
    .line 683
    div-long v2, v2, v16

    .line 684
    .line 685
    iput-wide v2, v0, Ld0/t;->i:J

    .line 686
    .line 687
    const/4 v8, 0x1

    .line 688
    invoke-virtual {v0, v8}, Ld0/t;->a(I)V

    .line 689
    .line 690
    .line 691
    goto :goto_c

    .line 692
    :cond_18
    iget-wide v2, v0, Ld0/t;->e:J

    .line 693
    .line 694
    sub-long/2addr v14, v2

    .line 695
    cmp-long v2, v14, v20

    .line 696
    .line 697
    if-lez v2, :cond_1b

    .line 698
    .line 699
    const/4 v3, 0x3

    .line 700
    invoke-virtual {v0, v3}, Ld0/t;->a(I)V

    .line 701
    .line 702
    .line 703
    goto :goto_c

    .line 704
    :cond_19
    move-object/from16 v25, v1

    .line 705
    .line 706
    move-object/from16 v28, v2

    .line 707
    .line 708
    move-object v0, v3

    .line 709
    move-object/from16 v27, v4

    .line 710
    .line 711
    move-wide/from16 v16, v7

    .line 712
    .line 713
    :cond_1a
    :goto_b
    const/4 v1, 0x0

    .line 714
    :cond_1b
    :goto_c
    invoke-virtual/range {v28 .. v28}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 715
    .line 716
    .line 717
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 718
    .line 719
    .line 720
    move-result-wide v2

    .line 721
    div-long v2, v2, v16

    .line 722
    .line 723
    iget v4, v0, Ld0/t;->d:I

    .line 724
    .line 725
    const/4 v5, 0x2

    .line 726
    if-ne v4, v5, :cond_1c

    .line 727
    .line 728
    const/4 v11, 0x1

    .line 729
    goto :goto_d

    .line 730
    :cond_1c
    move v11, v1

    .line 731
    :goto_d
    if-eqz v11, :cond_1d

    .line 732
    .line 733
    move-object/from16 v1, v25

    .line 734
    .line 735
    iget v4, v1, Ld0/y;->i:F

    .line 736
    .line 737
    iget-object v5, v0, Ld0/t;->a:Ld0/s;

    .line 738
    .line 739
    iget-wide v6, v5, Ld0/s;->e:J

    .line 740
    .line 741
    iget-object v5, v5, Ld0/s;->b:Landroid/media/AudioTimestamp;

    .line 742
    .line 743
    iget-wide v9, v5, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 744
    .line 745
    div-long v9, v9, v16

    .line 746
    .line 747
    iget v5, v0, Ld0/t;->b:I

    .line 748
    .line 749
    invoke-static {v6, v7, v5}, LX/G;->S(JI)J

    .line 750
    .line 751
    .line 752
    move-result-wide v5

    .line 753
    sub-long v9, v2, v9

    .line 754
    .line 755
    invoke-static {v9, v10, v4}, LX/G;->z(JF)J

    .line 756
    .line 757
    .line 758
    move-result-wide v9

    .line 759
    add-long/2addr v9, v5

    .line 760
    :goto_e
    move-wide v12, v9

    .line 761
    goto :goto_f

    .line 762
    :cond_1d
    move-object/from16 v1, v25

    .line 763
    .line 764
    invoke-virtual {v1, v2, v3}, Ld0/y;->b(J)J

    .line 765
    .line 766
    .line 767
    move-result-wide v9

    .line 768
    goto :goto_e

    .line 769
    :goto_f
    invoke-virtual/range {v27 .. v27}, Landroid/media/AudioTrack;->getPlayState()I

    .line 770
    .line 771
    .line 772
    move-result v4

    .line 773
    const/4 v5, 0x3

    .line 774
    if-ne v4, v5, :cond_21

    .line 775
    .line 776
    if-nez v11, :cond_1e

    .line 777
    .line 778
    iget v0, v0, Ld0/t;->d:I

    .line 779
    .line 780
    if-eqz v0, :cond_1f

    .line 781
    .line 782
    const/4 v8, 0x1

    .line 783
    if-ne v0, v8, :cond_1e

    .line 784
    .line 785
    goto :goto_10

    .line 786
    :cond_1e
    invoke-virtual {v1, v12, v13}, Ld0/y;->d(J)V

    .line 787
    .line 788
    .line 789
    :cond_1f
    :goto_10
    iget-wide v4, v1, Ld0/y;->z:J

    .line 790
    .line 791
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    cmp-long v0, v4, v6

    .line 797
    .line 798
    if-eqz v0, :cond_20

    .line 799
    .line 800
    sub-long v4, v2, v4

    .line 801
    .line 802
    iget-wide v6, v1, Ld0/y;->y:J

    .line 803
    .line 804
    sub-long v6, v12, v6

    .line 805
    .line 806
    iget v0, v1, Ld0/y;->i:F

    .line 807
    .line 808
    invoke-static {v4, v5, v0}, LX/G;->z(JF)J

    .line 809
    .line 810
    .line 811
    move-result-wide v4

    .line 812
    iget-wide v8, v1, Ld0/y;->y:J

    .line 813
    .line 814
    add-long/2addr v8, v4

    .line 815
    sub-long v10, v8, v12

    .line 816
    .line 817
    invoke-static {v10, v11}, Ljava/lang/Math;->abs(J)J

    .line 818
    .line 819
    .line 820
    move-result-wide v10

    .line 821
    const-wide/16 v23, 0x0

    .line 822
    .line 823
    cmp-long v0, v6, v23

    .line 824
    .line 825
    if-eqz v0, :cond_20

    .line 826
    .line 827
    const-wide/32 v6, 0xf4240

    .line 828
    .line 829
    .line 830
    cmp-long v0, v10, v6

    .line 831
    .line 832
    if-gez v0, :cond_20

    .line 833
    .line 834
    const-wide/16 v6, 0xa

    .line 835
    .line 836
    mul-long/2addr v4, v6

    .line 837
    const-wide/16 v6, 0x64

    .line 838
    .line 839
    div-long/2addr v4, v6

    .line 840
    sub-long v14, v8, v4

    .line 841
    .line 842
    add-long v16, v8, v4

    .line 843
    .line 844
    invoke-static/range {v12 .. v17}, LX/G;->k(JJJ)J

    .line 845
    .line 846
    .line 847
    move-result-wide v12

    .line 848
    :cond_20
    iput-wide v2, v1, Ld0/y;->z:J

    .line 849
    .line 850
    iput-wide v12, v1, Ld0/y;->y:J

    .line 851
    .line 852
    goto :goto_11

    .line 853
    :cond_21
    const/4 v8, 0x1

    .line 854
    if-ne v4, v8, :cond_22

    .line 855
    .line 856
    invoke-virtual {v1, v12, v13}, Ld0/y;->d(J)V

    .line 857
    .line 858
    .line 859
    :cond_22
    :goto_11
    return-wide v12
.end method

.method public final b()J
    .locals 6

    .line 1
    iget-boolean v0, p0, Ld0/w;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide v0, p0, Ld0/w;->k:J

    .line 6
    .line 7
    iget v2, p0, Ld0/w;->g:I

    .line 8
    .line 9
    int-to-long v2, v2

    .line 10
    sget-object v4, LX/G;->a:Ljava/lang/String;

    .line 11
    .line 12
    add-long/2addr v0, v2

    .line 13
    const-wide/16 v4, 0x1

    .line 14
    .line 15
    sub-long/2addr v0, v4

    .line 16
    div-long/2addr v0, v2

    .line 17
    return-wide v0

    .line 18
    :cond_0
    iget-wide v0, p0, Ld0/w;->l:J

    .line 19
    .line 20
    return-wide v0
.end method

.method public final c()Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Ld0/w;->a:Landroid/media/AudioTrack;

    .line 8
    .line 9
    invoke-static {v0}, LI1/a;->x(Landroid/media/AudioTrack;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public final d(JLjava/nio/ByteBuffer;I)Z
    .locals 11

    .line 1
    iget-object v0, p0, Ld0/w;->b:Ld0/m;

    .line 2
    .line 3
    iget-boolean v1, p0, Ld0/w;->f:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget v2, p0, Ld0/w;->p:I

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    iget v2, v0, Ld0/m;->a:I

    .line 12
    .line 13
    invoke-static {v2, p3}, Ld0/G;->i(ILjava/nio/ByteBuffer;)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iput v2, p0, Ld0/w;->p:I

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Ld0/w;->b()J

    .line 20
    .line 21
    .line 22
    iget-object v3, p0, Ld0/w;->a:Landroid/media/AudioTrack;

    .line 23
    .line 24
    invoke-virtual {v3}, Landroid/media/AudioTrack;->getUnderrunCount()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    iget v4, p0, Ld0/w;->q:I

    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x1

    .line 32
    if-le v2, v4, :cond_1

    .line 33
    .line 34
    move v4, v10

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move v4, v9

    .line 37
    :goto_0
    iput v2, p0, Ld0/w;->q:I

    .line 38
    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    new-instance v2, Lc0/d;

    .line 42
    .line 43
    const/16 v4, 0x9

    .line 44
    .line 45
    invoke-direct {v2, v4}, Lc0/d;-><init>(I)V

    .line 46
    .line 47
    .line 48
    const/4 v4, -0x1

    .line 49
    iget-object v5, p0, Ld0/w;->i:LX/n;

    .line 50
    .line 51
    invoke-virtual {v5, v4, v2}, LX/n;->e(ILX/k;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    invoke-virtual {p3}, Ljava/nio/Buffer;->remaining()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    iget-boolean v0, v0, Ld0/m;->d:Z

    .line 59
    .line 60
    if-eqz v0, :cond_a

    .line 61
    .line 62
    const-wide/high16 v4, -0x8000000000000000L

    .line 63
    .line 64
    cmp-long v0, p1, v4

    .line 65
    .line 66
    if-nez v0, :cond_3

    .line 67
    .line 68
    iget-wide p1, p0, Ld0/w;->m:J

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    iput-wide p1, p0, Ld0/w;->m:J

    .line 72
    .line 73
    :goto_1
    invoke-virtual {p3}, Ljava/nio/Buffer;->remaining()I

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 78
    .line 79
    const/16 v4, 0x1a

    .line 80
    .line 81
    const-wide/16 v6, 0x3e8

    .line 82
    .line 83
    if-lt v0, v4, :cond_4

    .line 84
    .line 85
    move-wide v7, v6

    .line 86
    const/4 v6, 0x1

    .line 87
    mul-long/2addr v7, p1

    .line 88
    move-object v4, p3

    .line 89
    invoke-virtual/range {v3 .. v8}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;IIJ)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    move-object v4, p3

    .line 95
    move-wide v7, v6

    .line 96
    iget-object p3, p0, Ld0/w;->n:Ljava/nio/ByteBuffer;

    .line 97
    .line 98
    if-nez p3, :cond_5

    .line 99
    .line 100
    const/16 p3, 0x10

    .line 101
    .line 102
    invoke-static {p3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    iput-object p3, p0, Ld0/w;->n:Ljava/nio/ByteBuffer;

    .line 107
    .line 108
    sget-object v0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 109
    .line 110
    invoke-virtual {p3, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 111
    .line 112
    .line 113
    iget-object p3, p0, Ld0/w;->n:Ljava/nio/ByteBuffer;

    .line 114
    .line 115
    const v0, 0x55550001

    .line 116
    .line 117
    .line 118
    invoke-virtual {p3, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 119
    .line 120
    .line 121
    :cond_5
    iget p3, p0, Ld0/w;->o:I

    .line 122
    .line 123
    if-nez p3, :cond_6

    .line 124
    .line 125
    iget-object p3, p0, Ld0/w;->n:Ljava/nio/ByteBuffer;

    .line 126
    .line 127
    const/4 v0, 0x4

    .line 128
    invoke-virtual {p3, v0, v5}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 129
    .line 130
    .line 131
    iget-object p3, p0, Ld0/w;->n:Ljava/nio/ByteBuffer;

    .line 132
    .line 133
    const/16 v0, 0x8

    .line 134
    .line 135
    mul-long/2addr p1, v7

    .line 136
    invoke-virtual {p3, v0, p1, p2}, Ljava/nio/ByteBuffer;->putLong(IJ)Ljava/nio/ByteBuffer;

    .line 137
    .line 138
    .line 139
    iget-object p1, p0, Ld0/w;->n:Ljava/nio/ByteBuffer;

    .line 140
    .line 141
    invoke-virtual {p1, v9}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 142
    .line 143
    .line 144
    iput v5, p0, Ld0/w;->o:I

    .line 145
    .line 146
    :cond_6
    iget-object p1, p0, Ld0/w;->n:Ljava/nio/ByteBuffer;

    .line 147
    .line 148
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-lez p1, :cond_8

    .line 153
    .line 154
    iget-object p2, p0, Ld0/w;->n:Ljava/nio/ByteBuffer;

    .line 155
    .line 156
    invoke-virtual {v3, p2, p1, v10}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    .line 157
    .line 158
    .line 159
    move-result p2

    .line 160
    if-gez p2, :cond_7

    .line 161
    .line 162
    iput v9, p0, Ld0/w;->o:I

    .line 163
    .line 164
    move p1, p2

    .line 165
    goto :goto_2

    .line 166
    :cond_7
    if-ge p2, p1, :cond_8

    .line 167
    .line 168
    move p1, v9

    .line 169
    goto :goto_2

    .line 170
    :cond_8
    invoke-virtual {v3, v4, v5, v10}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    if-gez p1, :cond_9

    .line 175
    .line 176
    iput v9, p0, Ld0/w;->o:I

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_9
    iget p2, p0, Ld0/w;->o:I

    .line 180
    .line 181
    sub-int/2addr p2, p1

    .line 182
    iput p2, p0, Ld0/w;->o:I

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_a
    move-object v4, p3

    .line 186
    invoke-virtual {v4}, Ljava/nio/Buffer;->remaining()I

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    invoke-virtual {v3, v4, p1, v10}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    .line 191
    .line 192
    .line 193
    move-result p1

    .line 194
    :goto_2
    if-gez p1, :cond_e

    .line 195
    .line 196
    const/4 p2, -0x6

    .line 197
    if-eq p1, p2, :cond_b

    .line 198
    .line 199
    const/16 p2, -0x20

    .line 200
    .line 201
    if-ne p1, p2, :cond_c

    .line 202
    .line 203
    :cond_b
    move v9, v10

    .line 204
    :cond_c
    if-eqz v9, :cond_d

    .line 205
    .line 206
    iget-object p2, p0, Ld0/w;->c:La3/b;

    .line 207
    .line 208
    if-eqz p2, :cond_d

    .line 209
    .line 210
    iget-object p2, p2, La3/b;->l:Ljava/lang/Object;

    .line 211
    .line 212
    check-cast p2, Ld0/x;

    .line 213
    .line 214
    iget-object p3, p2, Ld0/x;->h:Ld0/d;

    .line 215
    .line 216
    if-eqz p3, :cond_d

    .line 217
    .line 218
    sget-object p4, Ld0/b;->c:Ld0/b;

    .line 219
    .line 220
    iput-object p4, p2, Ld0/x;->g:Ld0/b;

    .line 221
    .line 222
    invoke-virtual {p3, p4}, Ld0/d;->a(Ld0/b;)V

    .line 223
    .line 224
    .line 225
    :cond_d
    new-instance p2, Ld0/f;

    .line 226
    .line 227
    invoke-direct {p2, p1, v9}, Ld0/f;-><init>(IZ)V

    .line 228
    .line 229
    .line 230
    throw p2

    .line 231
    :cond_e
    if-ne p1, v2, :cond_f

    .line 232
    .line 233
    move v9, v10

    .line 234
    :cond_f
    if-eqz v1, :cond_10

    .line 235
    .line 236
    iget-wide p2, p0, Ld0/w;->k:J

    .line 237
    .line 238
    int-to-long v0, p1

    .line 239
    add-long/2addr p2, v0

    .line 240
    iput-wide p2, p0, Ld0/w;->k:J

    .line 241
    .line 242
    return v9

    .line 243
    :cond_10
    if-eqz v9, :cond_11

    .line 244
    .line 245
    iget-wide p1, p0, Ld0/w;->l:J

    .line 246
    .line 247
    iget p3, p0, Ld0/w;->p:I

    .line 248
    .line 249
    int-to-long v0, p3

    .line 250
    int-to-long p3, p4

    .line 251
    mul-long/2addr v0, p3

    .line 252
    add-long/2addr v0, p1

    .line 253
    iput-wide v0, p0, Ld0/w;->l:J

    .line 254
    .line 255
    :cond_11
    return v9
.end method
