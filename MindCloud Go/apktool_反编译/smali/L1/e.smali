.class public final LL1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL1/h;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LL1/d;

.field public final c:Lo2/a;

.field public final d:LL1/n;

.field public final e:I

.field public final f:LL1/j;

.field public g:LK1/a;

.field public h:LL1/o;


# direct methods
.method public constructor <init>(Landroid/content/Context;LL1/j;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL1/e;->a:Landroid/content/Context;

    .line 5
    .line 6
    sget v0, Lq2/b;->a:I

    .line 7
    .line 8
    new-instance v0, Lo2/a;

    .line 9
    .line 10
    sget-object v1, Lo2/a;->i:LT2/d;

    .line 11
    .line 12
    sget-object v2, Lc2/b;->a:Lc2/a;

    .line 13
    .line 14
    sget-object v3, Lc2/e;->b:Lc2/e;

    .line 15
    .line 16
    invoke-direct {v0, p1, v1, v2, v3}, Lc2/f;-><init>(Landroid/content/Context;LT2/d;Lc2/b;Lc2/e;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LL1/e;->c:Lo2/a;

    .line 20
    .line 21
    iput-object p2, p0, LL1/e;->f:LL1/j;

    .line 22
    .line 23
    new-instance v0, LL1/n;

    .line 24
    .line 25
    invoke-direct {v0, p1, p2}, LL1/n;-><init>(Landroid/content/Context;LL1/j;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LL1/e;->d:LL1/n;

    .line 29
    .line 30
    monitor-enter p0

    .line 31
    :try_start_0
    new-instance v0, Ljava/security/SecureRandom;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 34
    .line 35
    .line 36
    const/high16 v1, 0x10000

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    .line 39
    .line 40
    .line 41
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    monitor-exit p0

    .line 43
    iput v0, p0, LL1/e;->e:I

    .line 44
    .line 45
    new-instance v0, LL1/d;

    .line 46
    .line 47
    invoke-direct {v0, p0, p2, p1}, LL1/d;-><init>(LL1/e;LL1/j;Landroid/content/Context;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, LL1/e;->b:LL1/d;

    .line 51
    .line 52
    return-void

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    throw p1
.end method

.method public static g(LL1/j;)Lcom/google/android/gms/location/LocationRequest;
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v2, 0x21

    .line 6
    .line 7
    const/16 v3, 0x68

    .line 8
    .line 9
    const/16 v4, 0x64

    .line 10
    .line 11
    const/4 v5, 0x2

    .line 12
    const/4 v6, 0x0

    .line 13
    const-string v7, "intervalMillis must be greater than or equal to 0"

    .line 14
    .line 15
    const/16 v8, 0x69

    .line 16
    .line 17
    const/16 v9, 0x66

    .line 18
    .line 19
    const/4 v10, 0x0

    .line 20
    const/4 v11, 0x1

    .line 21
    const-wide/16 v12, 0x0

    .line 22
    .line 23
    if-ge v1, v2, :cond_a

    .line 24
    .line 25
    new-instance v14, Lcom/google/android/gms/location/LocationRequest;

    .line 26
    .line 27
    new-instance v34, Landroid/os/WorkSource;

    .line 28
    .line 29
    invoke-direct/range {v34 .. v34}, Landroid/os/WorkSource;-><init>()V

    .line 30
    .line 31
    .line 32
    const/16 v35, 0x0

    .line 33
    .line 34
    const/16 v15, 0x66

    .line 35
    .line 36
    const-wide/32 v16, 0x36ee80

    .line 37
    .line 38
    .line 39
    const-wide/32 v18, 0x927c0

    .line 40
    .line 41
    .line 42
    const-wide/16 v20, 0x0

    .line 43
    .line 44
    const-wide v22, 0x7fffffffffffffffL

    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    const v26, 0x7fffffff

    .line 50
    .line 51
    .line 52
    const/16 v27, 0x0

    .line 53
    .line 54
    const/16 v28, 0x1

    .line 55
    .line 56
    const-wide/32 v29, 0x36ee80

    .line 57
    .line 58
    .line 59
    const/16 v31, 0x0

    .line 60
    .line 61
    const/16 v32, 0x0

    .line 62
    .line 63
    const/16 v33, 0x0

    .line 64
    .line 65
    move-wide/from16 v24, v22

    .line 66
    .line 67
    invoke-direct/range {v14 .. v35}, Lcom/google/android/gms/location/LocationRequest;-><init>(IJJJJJIFZJIIZLandroid/os/WorkSource;Lo2/i;)V

    .line 68
    .line 69
    .line 70
    if-eqz v0, :cond_9

    .line 71
    .line 72
    iget-wide v1, v0, LL1/j;->c:J

    .line 73
    .line 74
    iget v15, v0, LL1/j;->a:I

    .line 75
    .line 76
    invoke-static {v15}, LM/i;->a(I)I

    .line 77
    .line 78
    .line 79
    move-result v15

    .line 80
    if-eqz v15, :cond_1

    .line 81
    .line 82
    if-eq v15, v11, :cond_2

    .line 83
    .line 84
    if-eq v15, v5, :cond_0

    .line 85
    .line 86
    move v3, v4

    .line 87
    goto :goto_0

    .line 88
    :cond_0
    move v3, v9

    .line 89
    goto :goto_0

    .line 90
    :cond_1
    move v3, v8

    .line 91
    :cond_2
    :goto_0
    invoke-static {v3}, Lq2/j;->a(I)V

    .line 92
    .line 93
    .line 94
    iput v3, v14, Lcom/google/android/gms/location/LocationRequest;->k:I

    .line 95
    .line 96
    cmp-long v3, v1, v12

    .line 97
    .line 98
    if-ltz v3, :cond_3

    .line 99
    .line 100
    move v3, v11

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    move v3, v10

    .line 103
    :goto_1
    invoke-static {v7, v3}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 104
    .line 105
    .line 106
    iget-wide v3, v14, Lcom/google/android/gms/location/LocationRequest;->m:J

    .line 107
    .line 108
    iget-wide v7, v14, Lcom/google/android/gms/location/LocationRequest;->l:J

    .line 109
    .line 110
    const-wide/16 v15, 0x6

    .line 111
    .line 112
    div-long v17, v7, v15

    .line 113
    .line 114
    cmp-long v3, v3, v17

    .line 115
    .line 116
    if-nez v3, :cond_4

    .line 117
    .line 118
    div-long v3, v1, v15

    .line 119
    .line 120
    iput-wide v3, v14, Lcom/google/android/gms/location/LocationRequest;->m:J

    .line 121
    .line 122
    :cond_4
    iget-wide v3, v14, Lcom/google/android/gms/location/LocationRequest;->s:J

    .line 123
    .line 124
    cmp-long v3, v3, v7

    .line 125
    .line 126
    if-nez v3, :cond_5

    .line 127
    .line 128
    iput-wide v1, v14, Lcom/google/android/gms/location/LocationRequest;->s:J

    .line 129
    .line 130
    :cond_5
    iput-wide v1, v14, Lcom/google/android/gms/location/LocationRequest;->l:J

    .line 131
    .line 132
    const-wide/16 v3, 0x2

    .line 133
    .line 134
    div-long/2addr v1, v3

    .line 135
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    cmp-long v4, v1, v12

    .line 144
    .line 145
    if-ltz v4, :cond_6

    .line 146
    .line 147
    move v10, v11

    .line 148
    :cond_6
    if-eqz v10, :cond_8

    .line 149
    .line 150
    iput-wide v1, v14, Lcom/google/android/gms/location/LocationRequest;->m:J

    .line 151
    .line 152
    iget-wide v0, v0, LL1/j;->b:J

    .line 153
    .line 154
    long-to-float v0, v0

    .line 155
    cmpg-float v1, v0, v6

    .line 156
    .line 157
    if-ltz v1, :cond_7

    .line 158
    .line 159
    iput v0, v14, Lcom/google/android/gms/location/LocationRequest;->q:F

    .line 160
    .line 161
    return-object v14

    .line 162
    :cond_7
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 163
    .line 164
    invoke-static {v0}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    new-instance v3, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    add-int/lit8 v2, v2, 0x16

    .line 175
    .line 176
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 177
    .line 178
    .line 179
    const-string v2, "invalid displacement: "

    .line 180
    .line 181
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    throw v1

    .line 195
    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 196
    .line 197
    const-string v1, "illegal fastest interval: %d"

    .line 198
    .line 199
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    throw v0

    .line 207
    :cond_9
    return-object v14

    .line 208
    :cond_a
    cmp-long v1, v12, v12

    .line 209
    .line 210
    const/16 v28, 0x1

    .line 211
    .line 212
    const/16 v31, 0x0

    .line 213
    .line 214
    if-ltz v1, :cond_b

    .line 215
    .line 216
    move/from16 v1, v28

    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_b
    move/from16 v1, v31

    .line 220
    .line 221
    :goto_2
    invoke-static {v7, v1}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 222
    .line 223
    .line 224
    if-eqz v0, :cond_13

    .line 225
    .line 226
    iget-wide v14, v0, LL1/j;->c:J

    .line 227
    .line 228
    const-wide/16 v16, -0x1

    .line 229
    .line 230
    iget v1, v0, LL1/j;->a:I

    .line 231
    .line 232
    invoke-static {v1}, LM/i;->a(I)I

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    if-eqz v1, :cond_d

    .line 237
    .line 238
    if-eq v1, v11, :cond_e

    .line 239
    .line 240
    if-eq v1, v5, :cond_c

    .line 241
    .line 242
    move v3, v4

    .line 243
    goto :goto_3

    .line 244
    :cond_c
    move v3, v9

    .line 245
    goto :goto_3

    .line 246
    :cond_d
    move v3, v8

    .line 247
    :cond_e
    :goto_3
    invoke-static {v3}, Lq2/j;->a(I)V

    .line 248
    .line 249
    .line 250
    cmp-long v1, v14, v12

    .line 251
    .line 252
    if-ltz v1, :cond_f

    .line 253
    .line 254
    move v2, v11

    .line 255
    goto :goto_4

    .line 256
    :cond_f
    move v2, v10

    .line 257
    :goto_4
    invoke-static {v7, v2}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 258
    .line 259
    .line 260
    cmp-long v2, v14, v16

    .line 261
    .line 262
    if-eqz v2, :cond_10

    .line 263
    .line 264
    if-ltz v1, :cond_11

    .line 265
    .line 266
    :cond_10
    move v1, v11

    .line 267
    goto :goto_5

    .line 268
    :cond_11
    move v1, v10

    .line 269
    :goto_5
    const-string v2, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL"

    .line 270
    .line 271
    invoke-static {v2, v1}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 272
    .line 273
    .line 274
    iget-wide v0, v0, LL1/j;->b:J

    .line 275
    .line 276
    long-to-float v0, v0

    .line 277
    cmpl-float v1, v0, v6

    .line 278
    .line 279
    if-ltz v1, :cond_12

    .line 280
    .line 281
    move v10, v11

    .line 282
    :cond_12
    const-string v1, "minUpdateDistanceMeters must be greater than or equal to 0"

    .line 283
    .line 284
    invoke-static {v1, v10}, Le2/s;->a(Ljava/lang/String;Z)V

    .line 285
    .line 286
    .line 287
    move/from16 v27, v0

    .line 288
    .line 289
    move-wide v0, v14

    .line 290
    move v15, v3

    .line 291
    move-wide v2, v0

    .line 292
    goto :goto_6

    .line 293
    :cond_13
    const-wide/16 v16, -0x1

    .line 294
    .line 295
    move/from16 v27, v6

    .line 296
    .line 297
    move v15, v9

    .line 298
    move-wide v0, v12

    .line 299
    move-wide/from16 v2, v16

    .line 300
    .line 301
    :goto_6
    new-instance v14, Lcom/google/android/gms/location/LocationRequest;

    .line 302
    .line 303
    cmp-long v4, v2, v16

    .line 304
    .line 305
    if-nez v4, :cond_14

    .line 306
    .line 307
    move-wide/from16 v18, v0

    .line 308
    .line 309
    goto :goto_8

    .line 310
    :cond_14
    if-ne v15, v8, :cond_15

    .line 311
    .line 312
    :goto_7
    move-wide/from16 v18, v2

    .line 313
    .line 314
    goto :goto_8

    .line 315
    :cond_15
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 316
    .line 317
    .line 318
    move-result-wide v2

    .line 319
    goto :goto_7

    .line 320
    :goto_8
    invoke-static {v12, v13, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 321
    .line 322
    .line 323
    move-result-wide v20

    .line 324
    cmp-long v2, v16, v16

    .line 325
    .line 326
    if-nez v2, :cond_16

    .line 327
    .line 328
    move-wide/from16 v29, v0

    .line 329
    .line 330
    goto :goto_9

    .line 331
    :cond_16
    move-wide/from16 v29, v16

    .line 332
    .line 333
    :goto_9
    new-instance v2, Landroid/os/WorkSource;

    .line 334
    .line 335
    const/4 v3, 0x0

    .line 336
    invoke-direct {v2, v3}, Landroid/os/WorkSource;-><init>(Landroid/os/WorkSource;)V

    .line 337
    .line 338
    .line 339
    const/16 v35, 0x0

    .line 340
    .line 341
    const-wide v22, 0x7fffffffffffffffL

    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    const-wide v24, 0x7fffffffffffffffL

    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    const v26, 0x7fffffff

    .line 352
    .line 353
    .line 354
    move/from16 v32, v31

    .line 355
    .line 356
    move/from16 v33, v31

    .line 357
    .line 358
    move-wide/from16 v16, v0

    .line 359
    .line 360
    move-object/from16 v34, v2

    .line 361
    .line 362
    invoke-direct/range {v14 .. v35}, Lcom/google/android/gms/location/LocationRequest;-><init>(IJJJJJIFZJIIZLandroid/os/WorkSource;Lo2/i;)V

    .line 363
    .line 364
    .line 365
    return-object v14
.end method


# virtual methods
.method public final a(II)Z
    .locals 2

    .line 1
    iget v0, p0, LL1/e;->e:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_2

    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    if-ne p2, p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, LL1/e;->f:LL1/j;

    .line 10
    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    iget-object p2, p0, LL1/e;->h:LL1/o;

    .line 14
    .line 15
    if-eqz p2, :cond_2

    .line 16
    .line 17
    iget-object p2, p0, LL1/e;->g:LK1/a;

    .line 18
    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0, p1}, LL1/e;->h(LL1/j;)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_1
    iget-object p1, p0, LL1/e;->g:LK1/a;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    const/4 p2, 0x3

    .line 32
    invoke-interface {p1, p2}, LK1/a;->onError(I)V

    .line 33
    .line 34
    .line 35
    :cond_2
    :goto_0
    return v1
.end method

.method public final c(LJ1/f;LJ1/f;)V
    .locals 4

    .line 1
    iget-object v0, p0, LL1/e;->c:Lo2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, LF2/e;

    .line 7
    .line 8
    invoke-direct {v1}, LF2/e;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    iput-boolean v2, v1, LF2/e;->b:Z

    .line 13
    .line 14
    sget-object v2, Ln0/K;->k:Ln0/K;

    .line 15
    .line 16
    iput-object v2, v1, LF2/e;->d:Ljava/lang/Object;

    .line 17
    .line 18
    const/16 v2, 0x96e

    .line 19
    .line 20
    iput v2, v1, LF2/e;->c:I

    .line 21
    .line 22
    invoke-virtual {v1}, LF2/e;->h()LF2/e;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v0, v2, v1}, Lc2/f;->c(ILF2/e;)Lt2/i;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, LE0/a;

    .line 32
    .line 33
    const/4 v2, 0x3

    .line 34
    invoke-direct {v1, v2, p1}, LE0/a;-><init>(ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    sget-object p1, Lt2/e;->a:Lj2/a;

    .line 41
    .line 42
    new-instance v2, Lt2/g;

    .line 43
    .line 44
    invoke-direct {v2, p1, v1}, Lt2/g;-><init>(Ljava/util/concurrent/Executor;LE0/a;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, v0, Lt2/i;->b:Lh0/f;

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Lh0/f;->f(Lt2/h;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Lt2/i;->f()V

    .line 53
    .line 54
    .line 55
    new-instance v2, LE0/a;

    .line 56
    .line 57
    const/4 v3, 0x4

    .line 58
    invoke-direct {v2, v3, p2}, LE0/a;-><init>(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance p2, Lt2/g;

    .line 62
    .line 63
    invoke-direct {p2, p1, v2}, Lt2/g;-><init>(Ljava/util/concurrent/Executor;Lt2/b;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, p2}, Lh0/f;->f(Lt2/h;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Lt2/i;->f()V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, LL1/e;->d:LL1/n;

    .line 2
    .line 3
    iget-object v1, v0, LL1/n;->b:Landroid/location/LocationManager;

    .line 4
    .line 5
    iget-object v2, v0, LL1/n;->c:LL1/j;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v2, v0, LL1/n;->d:LL1/l;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/location/LocationManager;->removeNmeaListener(Landroid/location/OnNmeaMessageListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v2, v0, LL1/n;->e:LL1/m;

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/location/LocationManager;->unregisterGnssStatusCallback(Landroid/location/GnssStatus$Callback;)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    iput-boolean v1, v0, LL1/n;->j:Z

    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, LL1/e;->c:Lo2/a;

    .line 25
    .line 26
    iget-object v1, p0, LL1/e;->b:LL1/d;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lo2/a;->d(LL1/d;)Lt2/i;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final e(LC1/l;)V
    .locals 7

    .line 1
    sget v0, Lq2/b;->a:I

    .line 2
    .line 3
    new-instance v0, Lo2/a;

    .line 4
    .line 5
    sget-object v1, Lc2/b;->a:Lc2/a;

    .line 6
    .line 7
    sget-object v2, Lc2/e;->b:Lc2/e;

    .line 8
    .line 9
    iget-object v3, p0, LL1/e;->a:Landroid/content/Context;

    .line 10
    .line 11
    sget-object v4, Lo2/a;->i:LT2/d;

    .line 12
    .line 13
    invoke-direct {v0, v3, v4, v1, v2}, Lc2/f;-><init>(Landroid/content/Context;LT2/d;Lc2/b;Lc2/e;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v2, Lq2/c;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-direct {v2, v1, v3, v3}, Lq2/c;-><init>(Ljava/util/ArrayList;ZZ)V

    .line 25
    .line 26
    .line 27
    new-instance v1, LF2/e;

    .line 28
    .line 29
    invoke-direct {v1}, LF2/e;-><init>()V

    .line 30
    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    iput-boolean v4, v1, LF2/e;->b:Z

    .line 34
    .line 35
    new-instance v5, Lg3/n;

    .line 36
    .line 37
    const/16 v6, 0x14

    .line 38
    .line 39
    invoke-direct {v5, v6, v2}, Lg3/n;-><init>(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object v5, v1, LF2/e;->d:Ljava/lang/Object;

    .line 43
    .line 44
    const/16 v2, 0x97a

    .line 45
    .line 46
    iput v2, v1, LF2/e;->c:I

    .line 47
    .line 48
    invoke-virtual {v1}, LF2/e;->h()LF2/e;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v3, v1}, Lc2/f;->c(ILF2/e;)Lt2/i;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, LE0/a;

    .line 57
    .line 58
    invoke-direct {v1, v4, p1}, LE0/a;-><init>(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    sget-object p1, Lt2/e;->a:Lj2/a;

    .line 65
    .line 66
    new-instance v2, Lt2/g;

    .line 67
    .line 68
    invoke-direct {v2, p1, v1}, Lt2/g;-><init>(Ljava/util/concurrent/Executor;Lt2/a;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, v0, Lt2/i;->b:Lh0/f;

    .line 72
    .line 73
    invoke-virtual {p1, v2}, Lh0/f;->f(Lt2/h;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lt2/i;->f()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final f(Landroid/app/Activity;LL1/o;LK1/a;)V
    .locals 6

    .line 1
    iput-object p2, p0, LL1/e;->h:LL1/o;

    .line 2
    .line 3
    iput-object p3, p0, LL1/e;->g:LK1/a;

    .line 4
    .line 5
    iget-object p2, p0, LL1/e;->f:LL1/j;

    .line 6
    .line 7
    invoke-static {p2}, LL1/e;->g(LL1/j;)Lcom/google/android/gms/location/LocationRequest;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    new-instance p2, Lq2/c;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {p2, v0, v1, v1}, Lq2/c;-><init>(Ljava/util/ArrayList;ZZ)V

    .line 23
    .line 24
    .line 25
    sget v0, Lq2/b;->a:I

    .line 26
    .line 27
    new-instance v0, Lo2/a;

    .line 28
    .line 29
    sget-object v2, Lc2/b;->a:Lc2/a;

    .line 30
    .line 31
    sget-object v3, Lc2/e;->b:Lc2/e;

    .line 32
    .line 33
    iget-object v4, p0, LL1/e;->a:Landroid/content/Context;

    .line 34
    .line 35
    sget-object v5, Lo2/a;->i:LT2/d;

    .line 36
    .line 37
    invoke-direct {v0, v4, v5, v2, v3}, Lc2/f;-><init>(Landroid/content/Context;LT2/d;Lc2/b;Lc2/e;)V

    .line 38
    .line 39
    .line 40
    new-instance v2, LF2/e;

    .line 41
    .line 42
    invoke-direct {v2}, LF2/e;-><init>()V

    .line 43
    .line 44
    .line 45
    const/4 v3, 0x1

    .line 46
    iput-boolean v3, v2, LF2/e;->b:Z

    .line 47
    .line 48
    new-instance v3, Lg3/n;

    .line 49
    .line 50
    const/16 v4, 0x14

    .line 51
    .line 52
    invoke-direct {v3, v4, p2}, Lg3/n;-><init>(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object v3, v2, LF2/e;->d:Ljava/lang/Object;

    .line 56
    .line 57
    const/16 p2, 0x97a

    .line 58
    .line 59
    iput p2, v2, LF2/e;->c:I

    .line 60
    .line 61
    invoke-virtual {v2}, LF2/e;->h()LF2/e;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {v0, v1, p2}, Lc2/f;->c(ILF2/e;)Lt2/i;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    new-instance v0, LE0/a;

    .line 70
    .line 71
    const/4 v1, 0x2

    .line 72
    invoke-direct {v0, v1, p0}, LE0/a;-><init>(ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    sget-object v1, Lt2/e;->a:Lj2/a;

    .line 79
    .line 80
    new-instance v2, Lt2/g;

    .line 81
    .line 82
    invoke-direct {v2, v1, v0}, Lt2/g;-><init>(Ljava/util/concurrent/Executor;LE0/a;)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p2, Lt2/i;->b:Lh0/f;

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Lh0/f;->f(Lt2/h;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2}, Lt2/i;->f()V

    .line 91
    .line 92
    .line 93
    new-instance v2, LL1/c;

    .line 94
    .line 95
    invoke-direct {v2, p0, p1, p3}, LL1/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    new-instance p1, Lt2/g;

    .line 99
    .line 100
    invoke-direct {p1, v1, v2}, Lt2/g;-><init>(Ljava/util/concurrent/Executor;Lt2/b;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, p1}, Lh0/f;->f(Lt2/h;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p2}, Lt2/i;->f()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public final h(LL1/j;)V
    .locals 6

    .line 1
    invoke-static {p1}, LL1/e;->g(LL1/j;)Lcom/google/android/gms/location/LocationRequest;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, LL1/e;->d:LL1/n;

    .line 6
    .line 7
    invoke-virtual {v0}, LL1/n;->b()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LL1/e;->c:Lo2/a;

    .line 11
    .line 12
    iget-object v1, p0, LL1/e;->b:LL1/d;

    .line 13
    .line 14
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const-string v3, "invalid null looper"

    .line 28
    .line 29
    invoke-static {v2, v3}, Le2/s;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    const-class v3, LL1/d;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const-string v4, "Listener must not be null"

    .line 39
    .line 40
    invoke-static {v1, v4}, Le2/s;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance v4, LO/f;

    .line 44
    .line 45
    invoke-direct {v4, v2, v1, v3}, LO/f;-><init>(Landroid/os/Looper;Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    new-instance v1, Lh0/f;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, v1, Lh0/f;->m:Ljava/lang/Object;

    .line 54
    .line 55
    const/4 v2, 0x1

    .line 56
    iput-boolean v2, v1, Lh0/f;->k:Z

    .line 57
    .line 58
    iput-object v4, v1, Lh0/f;->l:Ljava/lang/Object;

    .line 59
    .line 60
    new-instance v2, Ln0/n;

    .line 61
    .line 62
    invoke-direct {v2, v1, p1}, Ln0/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    new-instance p1, Lb0/f0;

    .line 66
    .line 67
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object v2, p1, Lb0/f0;->b:Ljava/lang/Object;

    .line 71
    .line 72
    iput-object v1, p1, Lb0/f0;->c:Ljava/lang/Object;

    .line 73
    .line 74
    iput-object v4, p1, Lb0/f0;->d:Ljava/lang/Object;

    .line 75
    .line 76
    const/16 v1, 0x984

    .line 77
    .line 78
    iput v1, p1, Lb0/f0;->a:I

    .line 79
    .line 80
    iget-object v1, v4, LO/f;->c:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v1, Ld2/g;

    .line 83
    .line 84
    const-string v2, "Key must not be null"

    .line 85
    .line 86
    invoke-static {v1, v2}, Le2/s;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    new-instance v2, Ld2/j;

    .line 90
    .line 91
    iget-object v3, p1, Lb0/f0;->d:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v3, LO/f;

    .line 94
    .line 95
    iget v4, p1, Lb0/f0;->a:I

    .line 96
    .line 97
    invoke-direct {v2, p1, v3, v4}, Ld2/j;-><init>(Lb0/f0;LO/f;I)V

    .line 98
    .line 99
    .line 100
    new-instance v5, La3/b;

    .line 101
    .line 102
    invoke-direct {v5, p1, v1}, La3/b;-><init>(Lb0/f0;Ld2/g;)V

    .line 103
    .line 104
    .line 105
    iget-object p1, v3, LO/f;->c:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast p1, Ld2/g;

    .line 108
    .line 109
    const-string v1, "Listener has already been released."

    .line 110
    .line 111
    invoke-static {p1, v1}, Le2/s;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    iget-object p1, v0, Lc2/f;->h:Ld2/d;

    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    new-instance v1, Lt2/d;

    .line 120
    .line 121
    invoke-direct {v1}, Lt2/d;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, v1, v4, v0}, Ld2/d;->e(Lt2/d;ILc2/f;)V

    .line 125
    .line 126
    .line 127
    new-instance v3, Ld2/x;

    .line 128
    .line 129
    new-instance v4, Ld2/u;

    .line 130
    .line 131
    invoke-direct {v4, v2, v5}, Ld2/u;-><init>(Ld2/j;La3/b;)V

    .line 132
    .line 133
    .line 134
    invoke-direct {v3, v4, v1}, Ld2/x;-><init>(Ld2/u;Lt2/d;)V

    .line 135
    .line 136
    .line 137
    iget-object v1, p1, Ld2/d;->s:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 138
    .line 139
    new-instance v2, Ld2/t;

    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    invoke-direct {v2, v3, v1, v0}, Ld2/t;-><init>(Ld2/q;ILc2/f;)V

    .line 146
    .line 147
    .line 148
    iget-object p1, p1, Ld2/d;->w:Lm2/f;

    .line 149
    .line 150
    const/16 v0, 0x8

    .line 151
    .line 152
    invoke-virtual {p1, v0, v2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 157
    .line 158
    .line 159
    return-void
.end method
