.class public final LF2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF2/c;


# static fields
.field public static final f:[B


# instance fields
.field public final a:Ljava/io/RandomAccessFile;

.field public b:Z

.field public c:J

.field public d:I

.field public e:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, LF2/b;->f:[B

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 1
        0x66t
        0x4ct
        0x61t
        0x43t
    .end array-data
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "path"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, LF2/c;->b(Ljava/lang/String;)Ljava/io/RandomAccessFile;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LF2/b;->a:Ljava/io/RandomAccessFile;

    .line 14
    .line 15
    const-wide/16 v0, -0x1

    .line 16
    .line 17
    iput-wide v0, p0, LF2/b;->c:J

    .line 18
    .line 19
    const/4 p1, -0x1

    .line 20
    iput p1, p0, LF2/b;->d:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final c([B)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-boolean v0, p0, LF2/b;->b:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, LF2/b;->a:Ljava/io/RandomAccessFile;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {v0, p1}, Landroid/system/Os;->write(Ljava/io/FileDescriptor;Ljava/nio/ByteBuffer;)I

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iput-object p1, p0, LF2/b;->e:[B

    .line 23
    .line 24
    return-void
.end method

.method public final f(Landroid/media/MediaFormat;)I
    .locals 1

    .line 1
    const-string v0, "mediaFormat"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, LF2/b;->b:Z

    .line 7
    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    iget p1, p0, LF2/b;->d:I

    .line 11
    .line 12
    if-gez p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput p1, p0, LF2/b;->d:I

    .line 16
    .line 17
    return p1

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/Exception;

    .line 19
    .line 20
    const-string v0, "Track already added"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :cond_1
    new-instance p1, Ljava/lang/Exception;

    .line 27
    .line 28
    const-string v0, "Container already started"

    .line 29
    .line 30
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1
.end method

.method public final g(ILjava/nio/ByteBuffer;Landroid/media/MediaCodec$BufferInfo;)V
    .locals 1

    .line 1
    const-string v0, "bufferInfo"

    .line 2
    .line 3
    invoke-static {p3, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, LF2/b;->b:Z

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget v0, p0, LF2/b;->d:I

    .line 11
    .line 12
    if-ltz v0, :cond_1

    .line 13
    .line 14
    if-ne v0, p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, LF2/b;->a:Ljava/io/RandomAccessFile;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {p1, p2}, Landroid/system/Os;->write(Ljava/io/FileDescriptor;Ljava/nio/ByteBuffer;)I

    .line 23
    .line 24
    .line 25
    iget-wide p1, p3, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 26
    .line 27
    iput-wide p1, p0, LF2/b;->c:J

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    new-instance p2, Ljava/lang/Exception;

    .line 31
    .line 32
    const-string p3, "Invalid track: "

    .line 33
    .line 34
    invoke-static {p1, p3}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p2

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/Exception;

    .line 43
    .line 44
    const-string p2, "No track has been added"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    new-instance p1, Ljava/lang/Exception;

    .line 51
    .line 52
    const-string p2, "Container not started"

    .line 53
    .line 54
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public final release()V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-boolean v0, v1, LF2/b;->b:Z

    .line 4
    .line 5
    iget-object v2, v1, LF2/b;->a:Ljava/io/RandomAccessFile;

    .line 6
    .line 7
    if-eqz v0, :cond_c

    .line 8
    .line 9
    if-eqz v0, :cond_b

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, v1, LF2/b;->b:Z

    .line 13
    .line 14
    iget-wide v3, v1, LF2/b;->c:J

    .line 15
    .line 16
    const-wide/16 v5, 0x0

    .line 17
    .line 18
    cmp-long v3, v3, v5

    .line 19
    .line 20
    if-ltz v3, :cond_a

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    sget v4, Landroid/system/OsConstants;->SEEK_SET:I

    .line 27
    .line 28
    invoke-static {v3, v5, v6, v4}, Landroid/system/Os;->lseek(Ljava/io/FileDescriptor;JI)J

    .line 29
    .line 30
    .line 31
    const/16 v3, 0x2a

    .line 32
    .line 33
    new-array v7, v3, [B

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    invoke-static {v8, v7, v0, v3}, Landroid/system/Os;->read(Ljava/io/FileDescriptor;[BII)I

    .line 40
    .line 41
    .line 42
    move-result v8

    .line 43
    if-ne v8, v3, :cond_9

    .line 44
    .line 45
    const/4 v3, 0x4

    .line 46
    invoke-static {v7, v0, v3}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    sget-object v9, LF2/b;->f:[B

    .line 51
    .line 52
    invoke-static {v9}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    invoke-static {v8, v9}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    if-eqz v8, :cond_8

    .line 61
    .line 62
    aget-byte v8, v7, v3

    .line 63
    .line 64
    and-int/lit8 v8, v8, 0x7f

    .line 65
    .line 66
    int-to-byte v8, v8

    .line 67
    int-to-byte v9, v0

    .line 68
    if-ne v8, v9, :cond_7

    .line 69
    .line 70
    const/4 v8, 0x5

    .line 71
    aget-byte v9, v7, v8

    .line 72
    .line 73
    and-int/lit16 v9, v9, 0xff

    .line 74
    .line 75
    const/16 v10, 0x10

    .line 76
    .line 77
    shl-int/2addr v9, v10

    .line 78
    const/4 v11, 0x6

    .line 79
    aget-byte v11, v7, v11

    .line 80
    .line 81
    and-int/lit16 v11, v11, 0xff

    .line 82
    .line 83
    const/16 v12, 0x8

    .line 84
    .line 85
    shl-int/2addr v11, v12

    .line 86
    or-int/2addr v9, v11

    .line 87
    const/4 v11, 0x7

    .line 88
    aget-byte v11, v7, v11

    .line 89
    .line 90
    and-int/lit16 v11, v11, 0xff

    .line 91
    .line 92
    or-int/2addr v9, v11

    .line 93
    const/high16 v11, -0x80000000

    .line 94
    .line 95
    xor-int/2addr v9, v11

    .line 96
    const v11, -0x7fffffde

    .line 97
    .line 98
    .line 99
    invoke-static {v9, v11}, Ljava/lang/Integer;->compare(II)I

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    if-ltz v9, :cond_6

    .line 104
    .line 105
    const/16 v9, 0x12

    .line 106
    .line 107
    aget-byte v9, v7, v9

    .line 108
    .line 109
    and-int/lit16 v9, v9, 0xff

    .line 110
    .line 111
    shl-int/lit8 v9, v9, 0xc

    .line 112
    .line 113
    const/16 v11, 0x13

    .line 114
    .line 115
    aget-byte v11, v7, v11

    .line 116
    .line 117
    and-int/lit16 v11, v11, 0xff

    .line 118
    .line 119
    shl-int/2addr v11, v3

    .line 120
    or-int/2addr v9, v11

    .line 121
    const/16 v11, 0x14

    .line 122
    .line 123
    aget-byte v11, v7, v11

    .line 124
    .line 125
    and-int/lit16 v11, v11, 0xff

    .line 126
    .line 127
    ushr-int/lit8 v3, v11, 0x4

    .line 128
    .line 129
    or-int/2addr v3, v9

    .line 130
    iget-wide v13, v1, LF2/b;->c:J

    .line 131
    .line 132
    int-to-long v0, v3

    .line 133
    const-wide v15, 0xffffffffL

    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    and-long/2addr v0, v15

    .line 139
    mul-long/2addr v13, v0

    .line 140
    cmp-long v0, v13, v5

    .line 141
    .line 142
    const-wide/high16 v15, -0x8000000000000000L

    .line 143
    .line 144
    const/4 v1, 0x1

    .line 145
    const-wide/32 v17, 0xf4240

    .line 146
    .line 147
    .line 148
    if-ltz v0, :cond_0

    .line 149
    .line 150
    div-long v13, v13, v17

    .line 151
    .line 152
    :goto_0
    move v3, v1

    .line 153
    move-object v0, v2

    .line 154
    goto :goto_2

    .line 155
    :cond_0
    ushr-long v19, v13, v1

    .line 156
    .line 157
    div-long v19, v19, v17

    .line 158
    .line 159
    shl-long v19, v19, v1

    .line 160
    .line 161
    mul-long v17, v17, v19

    .line 162
    .line 163
    sub-long v13, v13, v17

    .line 164
    .line 165
    xor-long/2addr v13, v15

    .line 166
    const-wide v17, -0x7ffffffffff0bdc0L    # -4.940656E-318

    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    cmp-long v0, v13, v17

    .line 172
    .line 173
    if-ltz v0, :cond_1

    .line 174
    .line 175
    move v0, v1

    .line 176
    goto :goto_1

    .line 177
    :cond_1
    const/4 v0, 0x0

    .line 178
    :goto_1
    int-to-long v13, v0

    .line 179
    add-long v13, v19, v13

    .line 180
    .line 181
    goto :goto_0

    .line 182
    :goto_2
    xor-long v1, v13, v15

    .line 183
    .line 184
    move-wide v15, v5

    .line 185
    const-wide v5, -0x7fffffe000000000L    # -6.7903865311E-313

    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    invoke-static {v1, v2, v5, v6}, Ljava/lang/Long;->compare(JJ)I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-ltz v1, :cond_4

    .line 195
    .line 196
    new-instance v0, Ljava/io/IOException;

    .line 197
    .line 198
    cmp-long v1, v13, v15

    .line 199
    .line 200
    const/16 v2, 0xa

    .line 201
    .line 202
    const-string v4, "toString(...)"

    .line 203
    .line 204
    if-gez v1, :cond_3

    .line 205
    .line 206
    ushr-long v5, v13, v3

    .line 207
    .line 208
    int-to-long v7, v2

    .line 209
    div-long/2addr v5, v7

    .line 210
    shl-long/2addr v5, v3

    .line 211
    mul-long v9, v5, v7

    .line 212
    .line 213
    sub-long/2addr v13, v9

    .line 214
    cmp-long v1, v13, v7

    .line 215
    .line 216
    if-ltz v1, :cond_2

    .line 217
    .line 218
    sub-long/2addr v13, v7

    .line 219
    const-wide/16 v7, 0x1

    .line 220
    .line 221
    add-long/2addr v5, v7

    .line 222
    :cond_2
    invoke-static {v5, v6, v2}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-static {v1, v4}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-static {v13, v14, v2}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-static {v2, v4}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    goto :goto_3

    .line 241
    :cond_3
    invoke-static {v13, v14, v2}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    invoke-static {v1, v4}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    :goto_3
    const-string v2, "Frame count cannot be represented in FLAC: "

    .line 249
    .line 250
    invoke-static {v2, v1}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    throw v0

    .line 258
    :cond_4
    const/16 v1, 0x15

    .line 259
    .line 260
    aget-byte v2, v7, v1

    .line 261
    .line 262
    and-int/lit8 v2, v2, -0x10

    .line 263
    .line 264
    int-to-byte v2, v2

    .line 265
    const/16 v3, 0x20

    .line 266
    .line 267
    ushr-long v5, v13, v3

    .line 268
    .line 269
    const-wide/16 v15, 0xf

    .line 270
    .line 271
    and-long/2addr v5, v15

    .line 272
    long-to-int v3, v5

    .line 273
    int-to-byte v3, v3

    .line 274
    or-int/2addr v2, v3

    .line 275
    int-to-byte v2, v2

    .line 276
    aput-byte v2, v7, v1

    .line 277
    .line 278
    const/16 v2, 0x18

    .line 279
    .line 280
    ushr-long v5, v13, v2

    .line 281
    .line 282
    const-wide/16 v15, 0xff

    .line 283
    .line 284
    and-long/2addr v5, v15

    .line 285
    long-to-int v3, v5

    .line 286
    int-to-byte v3, v3

    .line 287
    const/16 v5, 0x16

    .line 288
    .line 289
    aput-byte v3, v7, v5

    .line 290
    .line 291
    ushr-long v5, v13, v10

    .line 292
    .line 293
    and-long/2addr v5, v15

    .line 294
    long-to-int v3, v5

    .line 295
    int-to-byte v3, v3

    .line 296
    const/16 v5, 0x17

    .line 297
    .line 298
    aput-byte v3, v7, v5

    .line 299
    .line 300
    ushr-long v5, v13, v12

    .line 301
    .line 302
    and-long/2addr v5, v15

    .line 303
    long-to-int v3, v5

    .line 304
    int-to-byte v3, v3

    .line 305
    aput-byte v3, v7, v2

    .line 306
    .line 307
    and-long v2, v13, v15

    .line 308
    .line 309
    long-to-int v2, v2

    .line 310
    int-to-byte v2, v2

    .line 311
    const/16 v3, 0x19

    .line 312
    .line 313
    aput-byte v2, v7, v3

    .line 314
    .line 315
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    const-wide/16 v5, 0x15

    .line 320
    .line 321
    invoke-static {v2, v5, v6, v4}, Landroid/system/Os;->lseek(Ljava/io/FileDescriptor;JI)J

    .line 322
    .line 323
    .line 324
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    invoke-static {v2, v7, v1, v8}, Landroid/system/Os;->write(Ljava/io/FileDescriptor;[BII)I

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    if-ne v1, v8, :cond_5

    .line 333
    .line 334
    goto :goto_4

    .line 335
    :cond_5
    new-instance v0, Ljava/io/IOException;

    .line 336
    .line 337
    const-string v1, "EOF reached when writing frame count"

    .line 338
    .line 339
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    throw v0

    .line 343
    :cond_6
    new-instance v0, Ljava/io/IOException;

    .line 344
    .line 345
    const-string v1, "STREAMINFO block is too small"

    .line 346
    .line 347
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    throw v0

    .line 351
    :cond_7
    new-instance v0, Ljava/io/IOException;

    .line 352
    .line 353
    const-string v1, "First metadata block is not STREAMINFO"

    .line 354
    .line 355
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    throw v0

    .line 359
    :cond_8
    new-instance v0, Ljava/io/IOException;

    .line 360
    .line 361
    const-string v1, "FLAC magic not found"

    .line 362
    .line 363
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    throw v0

    .line 367
    :cond_9
    new-instance v0, Ljava/io/IOException;

    .line 368
    .line 369
    const-string v1, "EOF reached when reading FLAC headers"

    .line 370
    .line 371
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    throw v0

    .line 375
    :cond_a
    move-object v0, v2

    .line 376
    :goto_4
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->close()V

    .line 377
    .line 378
    .line 379
    return-void

    .line 380
    :cond_b
    new-instance v0, Ljava/lang/Exception;

    .line 381
    .line 382
    const-string v1, "Container not started"

    .line 383
    .line 384
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    throw v0

    .line 388
    :cond_c
    move-object v0, v2

    .line 389
    :try_start_0
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 390
    .line 391
    .line 392
    return-void

    .line 393
    :catchall_0
    move-exception v0

    .line 394
    invoke-static {v0}, Lw1/g;->e(Ljava/lang/Throwable;)Lw3/d;

    .line 395
    .line 396
    .line 397
    return-void
.end method

.method public final start()V
    .locals 5

    .line 1
    iget-boolean v0, p0, LF2/b;->b:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LF2/b;->a:Ljava/io/RandomAccessFile;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget v2, Landroid/system/OsConstants;->SEEK_SET:I

    .line 12
    .line 13
    const-wide/16 v3, 0x0

    .line 14
    .line 15
    invoke-static {v1, v3, v4, v2}, Landroid/system/Os;->lseek(Ljava/io/FileDescriptor;JI)J

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1, v3, v4}, Landroid/system/Os;->ftruncate(Ljava/io/FileDescriptor;J)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LF2/b;->e:[B

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v0, v1}, Landroid/system/Os;->write(Ljava/io/FileDescriptor;Ljava/nio/ByteBuffer;)I

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    iput-object v0, p0, LF2/b;->e:[B

    .line 42
    .line 43
    :cond_0
    const/4 v0, 0x1

    .line 44
    iput-boolean v0, p0, LF2/b;->b:Z

    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    new-instance v0, Ljava/lang/Exception;

    .line 48
    .line 49
    const-string v1, "Container already started"

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0
.end method
