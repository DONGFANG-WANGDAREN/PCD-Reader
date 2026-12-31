.class public final Lo0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/i;


# instance fields
.field public final synthetic k:I

.field public final l:LX/s;

.field public final m:LX/s;

.field public final n:Ln0/k;

.field public o:Lz0/F;

.field public p:I

.field public q:J

.field public r:I

.field public s:I

.field public t:J

.field public u:Z


# direct methods
.method public constructor <init>(Ln0/k;I)V
    .locals 1

    .line 1
    iput p2, p0, Lo0/e;->k:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance p2, LX/s;

    .line 10
    .line 11
    sget-object v0, LY/q;->a:[B

    .line 12
    .line 13
    invoke-direct {p2, v0}, LX/s;-><init>([B)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lo0/e;->m:LX/s;

    .line 17
    .line 18
    iput-object p1, p0, Lo0/e;->n:Ln0/k;

    .line 19
    .line 20
    new-instance p1, LX/s;

    .line 21
    .line 22
    invoke-direct {p1}, LX/s;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lo0/e;->l:LX/s;

    .line 26
    .line 27
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    iput-wide p1, p0, Lo0/e;->q:J

    .line 33
    .line 34
    const/4 p1, -0x1

    .line 35
    iput p1, p0, Lo0/e;->r:I

    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance p2, LX/s;

    .line 42
    .line 43
    invoke-direct {p2}, LX/s;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p2, p0, Lo0/e;->l:LX/s;

    .line 47
    .line 48
    new-instance p2, LX/s;

    .line 49
    .line 50
    sget-object v0, LY/q;->a:[B

    .line 51
    .line 52
    invoke-direct {p2, v0}, LX/s;-><init>([B)V

    .line 53
    .line 54
    .line 55
    iput-object p2, p0, Lo0/e;->m:LX/s;

    .line 56
    .line 57
    iput-object p1, p0, Lo0/e;->n:Ln0/k;

    .line 58
    .line 59
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    iput-wide p1, p0, Lo0/e;->q:J

    .line 65
    .line 66
    const/4 p1, -0x1

    .line 67
    iput p1, p0, Lo0/e;->r:I

    .line 68
    .line 69
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method private final e(J)V
    .locals 0

    .line 1
    return-void
.end method

.method private final f(J)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 1

    .line 1
    iget v0, p0, Lo0/e;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iput-wide p1, p0, Lo0/e;->q:J

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lo0/e;->s:I

    .line 10
    .line 11
    iput-wide p3, p0, Lo0/e;->t:J

    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iput-wide p1, p0, Lo0/e;->q:J

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput p1, p0, Lo0/e;->s:I

    .line 18
    .line 19
    iput-wide p3, p0, Lo0/e;->t:J

    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Lz0/q;I)V
    .locals 3

    .line 1
    iget v0, p0, Lo0/e;->k:I

    .line 2
    .line 3
    iget-object v1, p0, Lo0/e;->n:Ln0/k;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, p2, v2}, Lz0/q;->u(II)Lz0/F;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lo0/e;->o:Lz0/F;

    .line 14
    .line 15
    iget-object p2, v1, Ln0/k;->c:LU/p;

    .line 16
    .line 17
    invoke-interface {p1, p2}, Lz0/F;->a(LU/p;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    invoke-interface {p1, p2, v2}, Lz0/q;->u(II)Lz0/F;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lo0/e;->o:Lz0/F;

    .line 26
    .line 27
    sget-object p2, LX/G;->a:Ljava/lang/String;

    .line 28
    .line 29
    iget-object p2, v1, Ln0/k;->c:LU/p;

    .line 30
    .line 31
    invoke-interface {p1, p2}, Lz0/F;->a(LU/p;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(J)V
    .locals 0

    .line 1
    iget p1, p0, Lo0/e;->k:I

    return-void
.end method

.method public final d(LX/s;JIZ)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-wide/from16 v5, p2

    .line 6
    .line 7
    move/from16 v9, p4

    .line 8
    .line 9
    iget v2, v1, Lo0/e;->k:I

    .line 10
    .line 11
    const-string v7, ". Dropping packet."

    .line 12
    .line 13
    const-string v8, "; received: "

    .line 14
    .line 15
    const-string v10, "Received RTP packet with unexpected sequence number. Expected: "

    .line 16
    .line 17
    iget-object v11, v1, Lo0/e;->l:LX/s;

    .line 18
    .line 19
    const/4 v12, 0x0

    .line 20
    const/4 v13, 0x0

    .line 21
    const/4 v14, 0x1

    .line 22
    const/4 v15, 0x2

    .line 23
    packed-switch v2, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    iget-object v2, v0, LX/s;->a:[B

    .line 27
    .line 28
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    array-length v3, v2

    .line 34
    if-eqz v3, :cond_17

    .line 35
    .line 36
    aget-byte v2, v2, v13

    .line 37
    .line 38
    shr-int/2addr v2, v14

    .line 39
    and-int/lit8 v2, v2, 0x3f

    .line 40
    .line 41
    iget-object v3, v1, Lo0/e;->o:Lz0/F;

    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    const/16 v3, 0x31

    .line 47
    .line 48
    if-eq v2, v3, :cond_0

    .line 49
    .line 50
    iput-boolean v13, v1, Lo0/e;->u:Z

    .line 51
    .line 52
    iput v13, v1, Lo0/e;->s:I

    .line 53
    .line 54
    :cond_0
    const/16 v4, 0x14

    .line 55
    .line 56
    move/from16 v18, v14

    .line 57
    .line 58
    const/16 v14, 0x13

    .line 59
    .line 60
    move/from16 v19, v13

    .line 61
    .line 62
    const/16 v13, 0x30

    .line 63
    .line 64
    if-ltz v2, :cond_3

    .line 65
    .line 66
    if-ge v2, v13, :cond_3

    .line 67
    .line 68
    invoke-virtual {v0}, LX/s;->a()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    iget v3, v1, Lo0/e;->s:I

    .line 73
    .line 74
    invoke-virtual {v1}, Lo0/e;->h()I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    add-int/2addr v7, v3

    .line 79
    iput v7, v1, Lo0/e;->s:I

    .line 80
    .line 81
    iget-object v3, v1, Lo0/e;->o:Lz0/F;

    .line 82
    .line 83
    invoke-interface {v3, v2, v0}, Lz0/F;->e(ILX/s;)V

    .line 84
    .line 85
    .line 86
    iget v3, v1, Lo0/e;->s:I

    .line 87
    .line 88
    add-int/2addr v3, v2

    .line 89
    iput v3, v1, Lo0/e;->s:I

    .line 90
    .line 91
    iget-object v0, v0, LX/s;->a:[B

    .line 92
    .line 93
    aget-byte v0, v0, v19

    .line 94
    .line 95
    shr-int/lit8 v0, v0, 0x1

    .line 96
    .line 97
    and-int/lit8 v0, v0, 0x3f

    .line 98
    .line 99
    if-eq v0, v14, :cond_2

    .line 100
    .line 101
    if-ne v0, v4, :cond_1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_1
    move/from16 v13, v19

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_2
    :goto_0
    move/from16 v13, v18

    .line 108
    .line 109
    :goto_1
    iput v13, v1, Lo0/e;->p:I

    .line 110
    .line 111
    goto/16 :goto_a

    .line 112
    .line 113
    :cond_3
    if-ne v2, v13, :cond_a

    .line 114
    .line 115
    invoke-virtual {v0, v15}, LX/s;->M(I)V

    .line 116
    .line 117
    .line 118
    move/from16 v2, v19

    .line 119
    .line 120
    :goto_2
    invoke-virtual {v0}, LX/s;->a()I

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-le v3, v15, :cond_7

    .line 125
    .line 126
    invoke-virtual {v0}, LX/s;->G()I

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    iget-object v7, v0, LX/s;->a:[B

    .line 131
    .line 132
    iget v8, v0, LX/s;->b:I

    .line 133
    .line 134
    aget-byte v7, v7, v8

    .line 135
    .line 136
    and-int/lit8 v7, v7, 0x7e

    .line 137
    .line 138
    shr-int/lit8 v7, v7, 0x1

    .line 139
    .line 140
    invoke-virtual {v0}, LX/s;->a()I

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    if-lt v8, v3, :cond_6

    .line 145
    .line 146
    iget v8, v1, Lo0/e;->s:I

    .line 147
    .line 148
    invoke-virtual {v1}, Lo0/e;->h()I

    .line 149
    .line 150
    .line 151
    move-result v10

    .line 152
    add-int/2addr v10, v8

    .line 153
    iput v10, v1, Lo0/e;->s:I

    .line 154
    .line 155
    iget-object v8, v1, Lo0/e;->o:Lz0/F;

    .line 156
    .line 157
    invoke-interface {v8, v3, v0}, Lz0/F;->e(ILX/s;)V

    .line 158
    .line 159
    .line 160
    iget v8, v1, Lo0/e;->s:I

    .line 161
    .line 162
    add-int/2addr v8, v3

    .line 163
    iput v8, v1, Lo0/e;->s:I

    .line 164
    .line 165
    iget v3, v1, Lo0/e;->p:I

    .line 166
    .line 167
    if-eq v7, v14, :cond_5

    .line 168
    .line 169
    if-ne v7, v4, :cond_4

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_4
    move/from16 v7, v19

    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_5
    :goto_3
    move/from16 v7, v18

    .line 176
    .line 177
    :goto_4
    or-int/2addr v3, v7

    .line 178
    iput v3, v1, Lo0/e;->p:I

    .line 179
    .line 180
    add-int/lit8 v2, v2, 0x1

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_6
    const-string v0, "Malformed Aggregation Packet. NAL unit size exceeds packet size."

    .line 184
    .line 185
    invoke-static {v0, v12}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    throw v0

    .line 190
    :cond_7
    invoke-virtual {v0}, LX/s;->a()I

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-gtz v0, :cond_9

    .line 195
    .line 196
    if-lt v2, v15, :cond_8

    .line 197
    .line 198
    goto/16 :goto_a

    .line 199
    .line 200
    :cond_8
    const-string v0, "Aggregation Packet must contain at least 2 NAL units."

    .line 201
    .line 202
    invoke-static {v0, v12}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    throw v0

    .line 207
    :cond_9
    const-string v0, "Malformed Aggregation Packet. Packet size exceeds NAL unit size."

    .line 208
    .line 209
    invoke-static {v0, v12}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    throw v0

    .line 214
    :cond_a
    if-ne v2, v3, :cond_16

    .line 215
    .line 216
    iget-object v2, v0, LX/s;->a:[B

    .line 217
    .line 218
    array-length v3, v2

    .line 219
    const/4 v13, 0x3

    .line 220
    if-lt v3, v13, :cond_15

    .line 221
    .line 222
    aget-byte v3, v2, v18

    .line 223
    .line 224
    and-int/lit8 v3, v3, 0x7

    .line 225
    .line 226
    aget-byte v12, v2, v15

    .line 227
    .line 228
    move/from16 v20, v15

    .line 229
    .line 230
    and-int/lit8 v15, v12, 0x3f

    .line 231
    .line 232
    and-int/lit16 v4, v12, 0x80

    .line 233
    .line 234
    if-lez v4, :cond_b

    .line 235
    .line 236
    move/from16 v4, v18

    .line 237
    .line 238
    goto :goto_5

    .line 239
    :cond_b
    move/from16 v4, v19

    .line 240
    .line 241
    :goto_5
    and-int/lit8 v12, v12, 0x40

    .line 242
    .line 243
    if-lez v12, :cond_c

    .line 244
    .line 245
    move/from16 v12, v18

    .line 246
    .line 247
    goto :goto_6

    .line 248
    :cond_c
    move/from16 v12, v19

    .line 249
    .line 250
    :goto_6
    if-eqz v4, :cond_d

    .line 251
    .line 252
    move/from16 v4, v19

    .line 253
    .line 254
    iput-boolean v4, v1, Lo0/e;->u:Z

    .line 255
    .line 256
    iput v4, v1, Lo0/e;->s:I

    .line 257
    .line 258
    invoke-virtual {v1}, Lo0/e;->h()I

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    iput v2, v1, Lo0/e;->s:I

    .line 263
    .line 264
    iget-object v0, v0, LX/s;->a:[B

    .line 265
    .line 266
    invoke-virtual {v0}, [B->clone()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    check-cast v0, [B

    .line 271
    .line 272
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    .line 274
    .line 275
    array-length v2, v0

    .line 276
    invoke-virtual {v11, v0, v2}, LX/s;->K([BI)V

    .line 277
    .line 278
    .line 279
    iget-object v0, v11, LX/s;->a:[B

    .line 280
    .line 281
    shl-int/lit8 v2, v15, 0x1

    .line 282
    .line 283
    and-int/lit8 v2, v2, 0x7f

    .line 284
    .line 285
    int-to-byte v2, v2

    .line 286
    aput-byte v2, v0, v18

    .line 287
    .line 288
    int-to-byte v2, v3

    .line 289
    aput-byte v2, v0, v20

    .line 290
    .line 291
    move/from16 v0, v18

    .line 292
    .line 293
    invoke-virtual {v11, v0}, LX/s;->M(I)V

    .line 294
    .line 295
    .line 296
    goto :goto_7

    .line 297
    :cond_d
    move/from16 v0, v18

    .line 298
    .line 299
    iget-boolean v3, v1, Lo0/e;->u:Z

    .line 300
    .line 301
    if-eqz v3, :cond_e

    .line 302
    .line 303
    goto :goto_a

    .line 304
    :cond_e
    iget v3, v1, Lo0/e;->r:I

    .line 305
    .line 306
    add-int/2addr v3, v0

    .line 307
    const v4, 0xffff

    .line 308
    .line 309
    .line 310
    rem-int/2addr v3, v4

    .line 311
    if-eq v9, v3, :cond_f

    .line 312
    .line 313
    iput-boolean v0, v1, Lo0/e;->u:Z

    .line 314
    .line 315
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 316
    .line 317
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 318
    .line 319
    new-instance v0, Ljava/lang/StringBuilder;

    .line 320
    .line 321
    invoke-direct {v0, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    const-string v2, "RtpH265Reader"

    .line 341
    .line 342
    invoke-static {v2, v0}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    goto :goto_a

    .line 346
    :cond_f
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 347
    .line 348
    .line 349
    array-length v0, v2

    .line 350
    invoke-virtual {v11, v2, v0}, LX/s;->K([BI)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v11, v13}, LX/s;->M(I)V

    .line 354
    .line 355
    .line 356
    :goto_7
    invoke-virtual {v11}, LX/s;->a()I

    .line 357
    .line 358
    .line 359
    move-result v0

    .line 360
    iget-object v2, v1, Lo0/e;->o:Lz0/F;

    .line 361
    .line 362
    invoke-interface {v2, v0, v11}, Lz0/F;->e(ILX/s;)V

    .line 363
    .line 364
    .line 365
    iget v2, v1, Lo0/e;->s:I

    .line 366
    .line 367
    add-int/2addr v2, v0

    .line 368
    iput v2, v1, Lo0/e;->s:I

    .line 369
    .line 370
    if-eqz v12, :cond_12

    .line 371
    .line 372
    if-eq v15, v14, :cond_11

    .line 373
    .line 374
    const/16 v0, 0x14

    .line 375
    .line 376
    if-ne v15, v0, :cond_10

    .line 377
    .line 378
    goto :goto_8

    .line 379
    :cond_10
    const/4 v13, 0x0

    .line 380
    goto :goto_9

    .line 381
    :cond_11
    :goto_8
    const/4 v13, 0x1

    .line 382
    :goto_9
    iput v13, v1, Lo0/e;->p:I

    .line 383
    .line 384
    :cond_12
    :goto_a
    iget-wide v2, v1, Lo0/e;->q:J

    .line 385
    .line 386
    cmp-long v0, v2, v16

    .line 387
    .line 388
    if-nez v0, :cond_13

    .line 389
    .line 390
    iput-wide v5, v1, Lo0/e;->q:J

    .line 391
    .line 392
    :cond_13
    if-eqz p5, :cond_14

    .line 393
    .line 394
    iget-boolean v0, v1, Lo0/e;->u:Z

    .line 395
    .line 396
    if-nez v0, :cond_14

    .line 397
    .line 398
    iget-wide v2, v1, Lo0/e;->t:J

    .line 399
    .line 400
    iget-wide v7, v1, Lo0/e;->q:J

    .line 401
    .line 402
    const v4, 0x15f90

    .line 403
    .line 404
    .line 405
    invoke-static/range {v2 .. v8}, La/a;->g0(JIJJ)J

    .line 406
    .line 407
    .line 408
    move-result-wide v11

    .line 409
    iget-object v10, v1, Lo0/e;->o:Lz0/F;

    .line 410
    .line 411
    iget v13, v1, Lo0/e;->p:I

    .line 412
    .line 413
    iget v14, v1, Lo0/e;->s:I

    .line 414
    .line 415
    const/4 v15, 0x0

    .line 416
    const/16 v16, 0x0

    .line 417
    .line 418
    invoke-interface/range {v10 .. v16}, Lz0/F;->g(JIIILz0/E;)V

    .line 419
    .line 420
    .line 421
    :cond_14
    iput v9, v1, Lo0/e;->r:I

    .line 422
    .line 423
    return-void

    .line 424
    :cond_15
    const-string v0, "Malformed FU header."

    .line 425
    .line 426
    invoke-static {v0, v12}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    throw v0

    .line 431
    :cond_16
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    const-string v2, "RTP H265 payload type [%d] not supported."

    .line 440
    .line 441
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    invoke-static {v0, v12}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    throw v0

    .line 450
    :cond_17
    const-string v0, "Empty RTP data packet."

    .line 451
    .line 452
    invoke-static {v0, v12}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    throw v0

    .line 457
    :pswitch_0
    move/from16 v20, v15

    .line 458
    .line 459
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    :try_start_0
    iget-object v2, v0, LX/s;->a:[B

    .line 465
    .line 466
    const/4 v4, 0x0

    .line 467
    aget-byte v2, v2, v4
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 468
    .line 469
    and-int/lit8 v2, v2, 0x1f

    .line 470
    .line 471
    iget-object v3, v1, Lo0/e;->o:Lz0/F;

    .line 472
    .line 473
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 474
    .line 475
    .line 476
    const/16 v3, 0x1c

    .line 477
    .line 478
    if-eq v2, v3, :cond_18

    .line 479
    .line 480
    iput-boolean v4, v1, Lo0/e;->u:Z

    .line 481
    .line 482
    iput v4, v1, Lo0/e;->s:I

    .line 483
    .line 484
    :cond_18
    const/4 v4, 0x5

    .line 485
    const/16 v13, 0x18

    .line 486
    .line 487
    if-lez v2, :cond_1a

    .line 488
    .line 489
    if-ge v2, v13, :cond_1a

    .line 490
    .line 491
    invoke-virtual {v0}, LX/s;->a()I

    .line 492
    .line 493
    .line 494
    move-result v2

    .line 495
    iget v3, v1, Lo0/e;->s:I

    .line 496
    .line 497
    invoke-virtual {v1}, Lo0/e;->g()I

    .line 498
    .line 499
    .line 500
    move-result v7

    .line 501
    add-int/2addr v7, v3

    .line 502
    iput v7, v1, Lo0/e;->s:I

    .line 503
    .line 504
    iget-object v3, v1, Lo0/e;->o:Lz0/F;

    .line 505
    .line 506
    invoke-interface {v3, v2, v0}, Lz0/F;->e(ILX/s;)V

    .line 507
    .line 508
    .line 509
    iget v3, v1, Lo0/e;->s:I

    .line 510
    .line 511
    add-int/2addr v3, v2

    .line 512
    iput v3, v1, Lo0/e;->s:I

    .line 513
    .line 514
    iget-object v0, v0, LX/s;->a:[B

    .line 515
    .line 516
    const/16 v19, 0x0

    .line 517
    .line 518
    aget-byte v0, v0, v19

    .line 519
    .line 520
    and-int/lit8 v0, v0, 0x1f

    .line 521
    .line 522
    if-ne v0, v4, :cond_19

    .line 523
    .line 524
    const/4 v13, 0x1

    .line 525
    goto :goto_b

    .line 526
    :cond_19
    const/4 v13, 0x0

    .line 527
    :goto_b
    iput v13, v1, Lo0/e;->p:I

    .line 528
    .line 529
    goto/16 :goto_10

    .line 530
    .line 531
    :cond_1a
    if-ne v2, v13, :cond_1c

    .line 532
    .line 533
    invoke-virtual {v0}, LX/s;->z()I

    .line 534
    .line 535
    .line 536
    :goto_c
    invoke-virtual {v0}, LX/s;->a()I

    .line 537
    .line 538
    .line 539
    move-result v2

    .line 540
    const/4 v3, 0x4

    .line 541
    if-le v2, v3, :cond_1b

    .line 542
    .line 543
    invoke-virtual {v0}, LX/s;->G()I

    .line 544
    .line 545
    .line 546
    move-result v2

    .line 547
    iget v3, v1, Lo0/e;->s:I

    .line 548
    .line 549
    invoke-virtual {v1}, Lo0/e;->g()I

    .line 550
    .line 551
    .line 552
    move-result v4

    .line 553
    add-int/2addr v4, v3

    .line 554
    iput v4, v1, Lo0/e;->s:I

    .line 555
    .line 556
    iget-object v3, v1, Lo0/e;->o:Lz0/F;

    .line 557
    .line 558
    invoke-interface {v3, v2, v0}, Lz0/F;->e(ILX/s;)V

    .line 559
    .line 560
    .line 561
    iget v3, v1, Lo0/e;->s:I

    .line 562
    .line 563
    add-int/2addr v3, v2

    .line 564
    iput v3, v1, Lo0/e;->s:I

    .line 565
    .line 566
    goto :goto_c

    .line 567
    :cond_1b
    const/4 v13, 0x0

    .line 568
    iput v13, v1, Lo0/e;->p:I

    .line 569
    .line 570
    goto/16 :goto_10

    .line 571
    .line 572
    :cond_1c
    const/4 v13, 0x0

    .line 573
    if-ne v2, v3, :cond_26

    .line 574
    .line 575
    iget-object v2, v0, LX/s;->a:[B

    .line 576
    .line 577
    aget-byte v3, v2, v13

    .line 578
    .line 579
    const/16 v18, 0x1

    .line 580
    .line 581
    aget-byte v2, v2, v18

    .line 582
    .line 583
    and-int/lit16 v3, v3, 0xe0

    .line 584
    .line 585
    and-int/lit8 v12, v2, 0x1f

    .line 586
    .line 587
    or-int/2addr v3, v12

    .line 588
    and-int/lit16 v12, v2, 0x80

    .line 589
    .line 590
    if-lez v12, :cond_1d

    .line 591
    .line 592
    const/4 v12, 0x1

    .line 593
    goto :goto_d

    .line 594
    :cond_1d
    const/4 v12, 0x0

    .line 595
    :goto_d
    and-int/lit8 v2, v2, 0x40

    .line 596
    .line 597
    if-lez v2, :cond_1e

    .line 598
    .line 599
    const/4 v2, 0x1

    .line 600
    goto :goto_e

    .line 601
    :cond_1e
    const/4 v2, 0x0

    .line 602
    :goto_e
    if-eqz v12, :cond_1f

    .line 603
    .line 604
    const/4 v13, 0x0

    .line 605
    iput-boolean v13, v1, Lo0/e;->u:Z

    .line 606
    .line 607
    iput v13, v1, Lo0/e;->s:I

    .line 608
    .line 609
    invoke-virtual {v1}, Lo0/e;->g()I

    .line 610
    .line 611
    .line 612
    move-result v7

    .line 613
    iput v7, v1, Lo0/e;->s:I

    .line 614
    .line 615
    iget-object v0, v0, LX/s;->a:[B

    .line 616
    .line 617
    int-to-byte v7, v3

    .line 618
    const/4 v12, 0x1

    .line 619
    aput-byte v7, v0, v12

    .line 620
    .line 621
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 622
    .line 623
    .line 624
    array-length v7, v0

    .line 625
    invoke-virtual {v11, v0, v7}, LX/s;->K([BI)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {v11, v12}, LX/s;->M(I)V

    .line 629
    .line 630
    .line 631
    goto :goto_f

    .line 632
    :cond_1f
    const/4 v12, 0x1

    .line 633
    const/4 v13, 0x0

    .line 634
    iget-boolean v14, v1, Lo0/e;->u:Z

    .line 635
    .line 636
    if-eqz v14, :cond_20

    .line 637
    .line 638
    goto :goto_10

    .line 639
    :cond_20
    iget v14, v1, Lo0/e;->r:I

    .line 640
    .line 641
    invoke-static {v14}, Ln0/i;->a(I)I

    .line 642
    .line 643
    .line 644
    move-result v14

    .line 645
    if-eq v9, v14, :cond_21

    .line 646
    .line 647
    iput-boolean v12, v1, Lo0/e;->u:Z

    .line 648
    .line 649
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 650
    .line 651
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 652
    .line 653
    new-instance v0, Ljava/lang/StringBuilder;

    .line 654
    .line 655
    invoke-direct {v0, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 656
    .line 657
    .line 658
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 659
    .line 660
    .line 661
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 662
    .line 663
    .line 664
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 665
    .line 666
    .line 667
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 668
    .line 669
    .line 670
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 671
    .line 672
    .line 673
    move-result-object v0

    .line 674
    const-string v2, "RtpH264Reader"

    .line 675
    .line 676
    invoke-static {v2, v0}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 677
    .line 678
    .line 679
    goto :goto_10

    .line 680
    :cond_21
    iget-object v0, v0, LX/s;->a:[B

    .line 681
    .line 682
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 683
    .line 684
    .line 685
    array-length v7, v0

    .line 686
    invoke-virtual {v11, v0, v7}, LX/s;->K([BI)V

    .line 687
    .line 688
    .line 689
    move/from16 v0, v20

    .line 690
    .line 691
    invoke-virtual {v11, v0}, LX/s;->M(I)V

    .line 692
    .line 693
    .line 694
    :goto_f
    invoke-virtual {v11}, LX/s;->a()I

    .line 695
    .line 696
    .line 697
    move-result v0

    .line 698
    iget-object v7, v1, Lo0/e;->o:Lz0/F;

    .line 699
    .line 700
    invoke-interface {v7, v0, v11}, Lz0/F;->e(ILX/s;)V

    .line 701
    .line 702
    .line 703
    iget v7, v1, Lo0/e;->s:I

    .line 704
    .line 705
    add-int/2addr v7, v0

    .line 706
    iput v7, v1, Lo0/e;->s:I

    .line 707
    .line 708
    if-eqz v2, :cond_23

    .line 709
    .line 710
    and-int/lit8 v0, v3, 0x1f

    .line 711
    .line 712
    if-ne v0, v4, :cond_22

    .line 713
    .line 714
    move v13, v12

    .line 715
    :cond_22
    iput v13, v1, Lo0/e;->p:I

    .line 716
    .line 717
    :cond_23
    :goto_10
    iget-wide v2, v1, Lo0/e;->q:J

    .line 718
    .line 719
    cmp-long v0, v2, v16

    .line 720
    .line 721
    if-nez v0, :cond_24

    .line 722
    .line 723
    iput-wide v5, v1, Lo0/e;->q:J

    .line 724
    .line 725
    :cond_24
    if-eqz p5, :cond_25

    .line 726
    .line 727
    iget-boolean v0, v1, Lo0/e;->u:Z

    .line 728
    .line 729
    if-nez v0, :cond_25

    .line 730
    .line 731
    iget-wide v2, v1, Lo0/e;->t:J

    .line 732
    .line 733
    iget-wide v7, v1, Lo0/e;->q:J

    .line 734
    .line 735
    const v4, 0x15f90

    .line 736
    .line 737
    .line 738
    invoke-static/range {v2 .. v8}, La/a;->g0(JIJJ)J

    .line 739
    .line 740
    .line 741
    move-result-wide v11

    .line 742
    iget-object v10, v1, Lo0/e;->o:Lz0/F;

    .line 743
    .line 744
    iget v13, v1, Lo0/e;->p:I

    .line 745
    .line 746
    iget v14, v1, Lo0/e;->s:I

    .line 747
    .line 748
    const/4 v15, 0x0

    .line 749
    const/16 v16, 0x0

    .line 750
    .line 751
    invoke-interface/range {v10 .. v16}, Lz0/F;->g(JIIILz0/E;)V

    .line 752
    .line 753
    .line 754
    :cond_25
    iput v9, v1, Lo0/e;->r:I

    .line 755
    .line 756
    return-void

    .line 757
    :cond_26
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 758
    .line 759
    .line 760
    move-result-object v0

    .line 761
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 762
    .line 763
    .line 764
    move-result-object v0

    .line 765
    const-string v2, "RTP H264 packetization mode [%d] not supported."

    .line 766
    .line 767
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 768
    .line 769
    .line 770
    move-result-object v0

    .line 771
    invoke-static {v0, v12}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 772
    .line 773
    .line 774
    move-result-object v0

    .line 775
    throw v0

    .line 776
    :catch_0
    move-exception v0

    .line 777
    invoke-static {v12, v0}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 778
    .line 779
    .line 780
    move-result-object v0

    .line 781
    throw v0

    .line 782
    nop

    .line 783
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public g()I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lo0/e;->m:LX/s;

    .line 3
    .line 4
    invoke-virtual {v1, v0}, LX/s;->M(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v1}, LX/s;->a()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v2, p0, Lo0/e;->o:Lz0/F;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-interface {v2, v0, v1}, Lz0/F;->e(ILX/s;)V

    .line 17
    .line 18
    .line 19
    return v0
.end method

.method public h()I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lo0/e;->m:LX/s;

    .line 3
    .line 4
    invoke-virtual {v1, v0}, LX/s;->M(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v1}, LX/s;->a()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v2, p0, Lo0/e;->o:Lz0/F;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-interface {v2, v0, v1}, Lz0/F;->e(ILX/s;)V

    .line 17
    .line 18
    .line 19
    return v0
.end method
