.class public final LF2/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF2/c;


# static fields
.field public static final g:[B

.field public static final h:[B

.field public static final i:[B

.field public static final j:[B


# instance fields
.field public final a:I

.field public final b:Ljava/io/RandomAccessFile;

.field public c:Z

.field public d:I

.field public e:I

.field public f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v1, v0, [B

    .line 3
    .line 4
    fill-array-data v1, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v1, LF2/f;->g:[B

    .line 8
    .line 9
    new-array v1, v0, [B

    .line 10
    .line 11
    fill-array-data v1, :array_1

    .line 12
    .line 13
    .line 14
    sput-object v1, LF2/f;->h:[B

    .line 15
    .line 16
    new-array v1, v0, [B

    .line 17
    .line 18
    fill-array-data v1, :array_2

    .line 19
    .line 20
    .line 21
    sput-object v1, LF2/f;->i:[B

    .line 22
    .line 23
    new-array v0, v0, [B

    .line 24
    .line 25
    fill-array-data v0, :array_3

    .line 26
    .line 27
    .line 28
    sput-object v0, LF2/f;->j:[B

    .line 29
    .line 30
    return-void

    .line 31
    :array_0
    .array-data 1
        0x52t
        0x49t
        0x46t
        0x46t
    .end array-data

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    :array_1
    .array-data 1
        0x57t
        0x41t
        0x56t
        0x45t
    .end array-data

    .line 38
    :array_2
    .array-data 1
        0x66t
        0x6dt
        0x74t
        0x20t
    .end array-data

    :array_3
    .array-data 1
        0x64t
        0x61t
        0x74t
        0x61t
    .end array-data
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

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
    iput p2, p0, LF2/f;->a:I

    .line 10
    .line 11
    invoke-static {p1}, LF2/c;->b(Ljava/lang/String;)Ljava/io/RandomAccessFile;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, LF2/f;->b:Ljava/io/RandomAccessFile;

    .line 16
    .line 17
    const/4 p1, -0x1

    .line 18
    iput p1, p0, LF2/f;->d:I

    .line 19
    .line 20
    return-void
.end method

.method public static h(J)[B
    .locals 6

    .line 1
    const-wide/16 v0, 0xff

    .line 2
    .line 3
    and-long v2, p0, v0

    .line 4
    .line 5
    long-to-int v2, v2

    .line 6
    int-to-byte v2, v2

    .line 7
    const/16 v3, 0x8

    .line 8
    .line 9
    shr-long v3, p0, v3

    .line 10
    .line 11
    and-long/2addr v3, v0

    .line 12
    long-to-int v3, v3

    .line 13
    int-to-byte v3, v3

    .line 14
    const/16 v4, 0x10

    .line 15
    .line 16
    shr-long v4, p0, v4

    .line 17
    .line 18
    and-long/2addr v4, v0

    .line 19
    long-to-int v4, v4

    .line 20
    int-to-byte v4, v4

    .line 21
    const/16 v5, 0x18

    .line 22
    .line 23
    shr-long/2addr p0, v5

    .line 24
    and-long/2addr p0, v0

    .line 25
    long-to-int p0, p0

    .line 26
    int-to-byte p0, p0

    .line 27
    const/4 p1, 0x4

    .line 28
    new-array p1, p1, [B

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    aput-byte v2, p1, v0

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    aput-byte v3, p1, v0

    .line 35
    .line 36
    const/4 v0, 0x2

    .line 37
    aput-byte v4, p1, v0

    .line 38
    .line 39
    const/4 v0, 0x3

    .line 40
    aput-byte p0, p1, v0

    .line 41
    .line 42
    return-object p1
.end method


# virtual methods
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
    iget-boolean v0, p0, LF2/f;->c:Z

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    iget v0, p0, LF2/f;->d:I

    .line 11
    .line 12
    if-gez v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput v0, p0, LF2/f;->d:I

    .line 16
    .line 17
    const-string v0, "channel-count"

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, LF2/f;->e:I

    .line 24
    .line 25
    const-string v0, "sample-rate"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iput p1, p0, LF2/f;->f:I

    .line 32
    .line 33
    iget p1, p0, LF2/f;->d:I

    .line 34
    .line 35
    return p1

    .line 36
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string v0, "Track already added"

    .line 39
    .line 40
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string v0, "Container already started"

    .line 47
    .line 48
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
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
    iget-boolean p3, p0, LF2/f;->c:Z

    .line 7
    .line 8
    if-eqz p3, :cond_2

    .line 9
    .line 10
    iget p3, p0, LF2/f;->d:I

    .line 11
    .line 12
    if-ltz p3, :cond_1

    .line 13
    .line 14
    if-ne p3, p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, LF2/f;->b:Ljava/io/RandomAccessFile;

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
    return-void

    .line 26
    :cond_0
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p3, "Invalid track: "

    .line 29
    .line 30
    invoke-static {p1, p3}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p2

    .line 38
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string p2, "No track has been added"

    .line 41
    .line 42
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1

    .line 46
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p2, "Container not started"

    .line 49
    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1
.end method

.method public final release()V
    .locals 13

    .line 1
    iget-boolean v0, p0, LF2/f;->c:Z

    .line 2
    .line 3
    iget-object v1, p0, LF2/f;->b:Ljava/io/RandomAccessFile;

    .line 4
    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, LF2/f;->c:Z

    .line 11
    .line 12
    iget v0, p0, LF2/f;->d:I

    .line 13
    .line 14
    if-ltz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget v2, Landroid/system/OsConstants;->SEEK_CUR:I

    .line 21
    .line 22
    const-wide/16 v3, 0x0

    .line 23
    .line 24
    invoke-static {v0, v3, v4, v2}, Landroid/system/Os;->lseek(Ljava/io/FileDescriptor;JI)J

    .line 25
    .line 26
    .line 27
    move-result-wide v5

    .line 28
    const/16 v0, 0x2c

    .line 29
    .line 30
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    sget-object v7, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 35
    .line 36
    invoke-virtual {v2, v7}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 37
    .line 38
    .line 39
    const-wide v7, 0xffffffd3L

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    cmp-long v9, v5, v7

    .line 45
    .line 46
    const/16 v10, 0x8

    .line 47
    .line 48
    if-lez v9, :cond_0

    .line 49
    .line 50
    const-string v0, "f"

    .line 51
    .line 52
    const-string v5, "File is oversized! WAV files can only fit in 4GB max."

    .line 53
    .line 54
    invoke-static {v0, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    new-instance v0, Lw3/c;

    .line 58
    .line 59
    const-wide v5, 0xfffffff7L

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-direct {v0, v5, v6}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    new-instance v7, Lw3/c;

    .line 77
    .line 78
    int-to-long v8, v10

    .line 79
    sub-long v8, v5, v8

    .line 80
    .line 81
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    int-to-long v11, v0

    .line 86
    sub-long/2addr v5, v11

    .line 87
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-direct {v7, v8, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    move-object v0, v7

    .line 95
    :goto_0
    iget-object v5, v0, Lw3/c;->k:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v5, Ljava/lang/Number;

    .line 98
    .line 99
    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    .line 100
    .line 101
    .line 102
    move-result-wide v5

    .line 103
    iget-object v0, v0, Lw3/c;->l:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/Number;

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 108
    .line 109
    .line 110
    move-result-wide v7

    .line 111
    sget-object v0, LF2/f;->g:[B

    .line 112
    .line 113
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 114
    .line 115
    .line 116
    invoke-static {v5, v6}, LF2/f;->h(J)[B

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 121
    .line 122
    .line 123
    sget-object v0, LF2/f;->h:[B

    .line 124
    .line 125
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 126
    .line 127
    .line 128
    sget-object v0, LF2/f;->i:[B

    .line 129
    .line 130
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 131
    .line 132
    .line 133
    const/16 v0, 0x10

    .line 134
    .line 135
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 136
    .line 137
    .line 138
    const/4 v0, 0x1

    .line 139
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 140
    .line 141
    .line 142
    iget v0, p0, LF2/f;->e:I

    .line 143
    .line 144
    int-to-short v0, v0

    .line 145
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 146
    .line 147
    .line 148
    iget v0, p0, LF2/f;->f:I

    .line 149
    .line 150
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 151
    .line 152
    .line 153
    iget v0, p0, LF2/f;->f:I

    .line 154
    .line 155
    iget v5, p0, LF2/f;->a:I

    .line 156
    .line 157
    mul-int/2addr v0, v5

    .line 158
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 159
    .line 160
    .line 161
    int-to-short v0, v5

    .line 162
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 163
    .line 164
    .line 165
    iget v0, p0, LF2/f;->e:I

    .line 166
    .line 167
    div-int/2addr v5, v0

    .line 168
    mul-int/2addr v5, v10

    .line 169
    int-to-short v0, v5

    .line 170
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 171
    .line 172
    .line 173
    sget-object v0, LF2/f;->j:[B

    .line 174
    .line 175
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 176
    .line 177
    .line 178
    invoke-static {v7, v8}, LF2/f;->h(J)[B

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    sget v5, Landroid/system/OsConstants;->SEEK_SET:I

    .line 193
    .line 194
    invoke-static {v0, v3, v4, v5}, Landroid/system/Os;->lseek(Ljava/io/FileDescriptor;JI)J

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-static {v0, v2}, Landroid/system/Os;->write(Ljava/io/FileDescriptor;Ljava/nio/ByteBuffer;)I

    .line 202
    .line 203
    .line 204
    :cond_1
    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->close()V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 209
    .line 210
    const-string v1, "Container not started"

    .line 211
    .line 212
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw v0

    .line 216
    :cond_3
    :try_start_0
    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 217
    .line 218
    .line 219
    return-void

    .line 220
    :catchall_0
    move-exception v0

    .line 221
    invoke-static {v0}, Lw1/g;->e(Ljava/lang/Throwable;)Lw3/d;

    .line 222
    .line 223
    .line 224
    return-void
.end method

.method public final start()V
    .locals 4

    .line 1
    iget-boolean v0, p0, LF2/f;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LF2/f;->b:Ljava/io/RandomAccessFile;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    invoke-static {v1, v2, v3}, Landroid/system/Os;->ftruncate(Ljava/io/FileDescriptor;J)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-wide/16 v1, 0x2c

    .line 21
    .line 22
    sget v3, Landroid/system/OsConstants;->SEEK_SET:I

    .line 23
    .line 24
    invoke-static {v0, v1, v2, v3}, Landroid/system/Os;->lseek(Ljava/io/FileDescriptor;JI)J

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    iput-boolean v0, p0, LF2/f;->c:Z

    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string v1, "Container already started"

    .line 34
    .line 35
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v0
.end method
