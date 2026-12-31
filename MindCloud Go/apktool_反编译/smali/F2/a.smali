.class public final LF2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF2/c;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:[I

.field public e:Z

.field public f:I


# direct methods
.method public constructor <init>(III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LF2/a;->a:I

    .line 5
    .line 6
    iput p2, p0, LF2/a;->b:I

    .line 7
    .line 8
    iput p3, p0, LF2/a;->c:I

    .line 9
    .line 10
    const/16 p1, 0xc

    .line 11
    .line 12
    new-array p1, p1, [I

    .line 13
    .line 14
    fill-array-data p1, :array_0

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, LF2/a;->d:[I

    .line 18
    .line 19
    const/4 p1, -0x1

    .line 20
    iput p1, p0, LF2/a;->f:I

    .line 21
    .line 22
    return-void

    .line 23
    :array_0
    .array-data 4
        0x17700
        0x15888
        0xfa00
        0xbb80
        0xac44
        0x7d00
        0x5dc0
        0x5622
        0x3e80
        0x2ee0
        0x2b11
        0x1f40
    .end array-data
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final d(Ljava/nio/ByteBuffer;Landroid/media/MediaCodec$BufferInfo;)[B
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "bufferInfo"

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    invoke-static {v2, v1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->remaining()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    add-int/lit8 v2, v1, 0x7

    .line 15
    .line 16
    iget-object v3, v0, LF2/a;->d:[I

    .line 17
    .line 18
    array-length v4, v3

    .line 19
    const/4 v5, 0x0

    .line 20
    move v6, v5

    .line 21
    :goto_0
    const/4 v7, -0x1

    .line 22
    if-ge v6, v4, :cond_1

    .line 23
    .line 24
    aget v8, v3, v6

    .line 25
    .line 26
    iget v9, v0, LF2/a;->a:I

    .line 27
    .line 28
    if-ne v9, v8, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move v6, v7

    .line 35
    :goto_1
    iget v3, v0, LF2/a;->c:I

    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    sub-int/2addr v3, v4

    .line 39
    const/4 v8, 0x6

    .line 40
    shl-int/2addr v3, v8

    .line 41
    const/4 v9, 0x2

    .line 42
    shl-int/2addr v6, v9

    .line 43
    add-int/2addr v3, v6

    .line 44
    iget v6, v0, LF2/a;->b:I

    .line 45
    .line 46
    shr-int/lit8 v10, v6, 0x2

    .line 47
    .line 48
    add-int/2addr v3, v10

    .line 49
    int-to-byte v3, v3

    .line 50
    const/4 v10, 0x3

    .line 51
    and-int/2addr v6, v10

    .line 52
    shl-int/2addr v6, v8

    .line 53
    shr-int/lit8 v11, v2, 0xb

    .line 54
    .line 55
    add-int/2addr v6, v11

    .line 56
    int-to-byte v6, v6

    .line 57
    and-int/lit16 v11, v2, 0x7ff

    .line 58
    .line 59
    shr-int/2addr v11, v10

    .line 60
    int-to-byte v11, v11

    .line 61
    and-int/lit8 v12, v2, 0x7

    .line 62
    .line 63
    const/4 v13, 0x5

    .line 64
    shl-int/2addr v12, v13

    .line 65
    add-int/lit8 v12, v12, 0x1f

    .line 66
    .line 67
    int-to-byte v12, v12

    .line 68
    const/4 v14, 0x7

    .line 69
    new-array v15, v14, [B

    .line 70
    .line 71
    aput-byte v7, v15, v5

    .line 72
    .line 73
    const/4 v7, -0x7

    .line 74
    aput-byte v7, v15, v4

    .line 75
    .line 76
    aput-byte v3, v15, v9

    .line 77
    .line 78
    aput-byte v6, v15, v10

    .line 79
    .line 80
    const/4 v3, 0x4

    .line 81
    aput-byte v11, v15, v3

    .line 82
    .line 83
    aput-byte v12, v15, v13

    .line 84
    .line 85
    const/4 v3, -0x4

    .line 86
    aput-byte v3, v15, v8

    .line 87
    .line 88
    new-array v3, v1, [B

    .line 89
    .line 90
    move-object/from16 v4, p1

    .line 91
    .line 92
    invoke-virtual {v4, v3, v5, v1}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 93
    .line 94
    .line 95
    invoke-static {v15, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-static {v3, v5, v2, v14, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 100
    .line 101
    .line 102
    invoke-static {v2}, LK3/i;->b(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    return-object v2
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
    iget-boolean p1, p0, LF2/a;->e:Z

    .line 7
    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    iget p1, p0, LF2/a;->f:I

    .line 11
    .line 12
    if-gez p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput p1, p0, LF2/a;->f:I

    .line 16
    .line 17
    return p1

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v0, "Track already added"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v0, "Container already started"

    .line 29
    .line 30
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1
.end method

.method public final g(ILjava/nio/ByteBuffer;Landroid/media/MediaCodec$BufferInfo;)V
    .locals 0

    .line 1
    const-string p2, "bufferInfo"

    .line 2
    .line 3
    invoke-static {p3, p2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p2, p0, LF2/a;->e:Z

    .line 7
    .line 8
    if-eqz p2, :cond_2

    .line 9
    .line 10
    iget p2, p0, LF2/a;->f:I

    .line 11
    .line 12
    if-ltz p2, :cond_1

    .line 13
    .line 14
    if-ne p2, p1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p3, "Invalid track: "

    .line 20
    .line 21
    invoke-static {p1, p3}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p2

    .line 29
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string p2, "No track has been added"

    .line 32
    .line 33
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1

    .line 37
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string p2, "Container not started"

    .line 40
    .line 41
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1
.end method

.method public final release()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LF2/a;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, LF2/a;->e:Z

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string v1, "Container not started"

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw v0

    .line 19
    :cond_1
    return-void
.end method

.method public final start()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LF2/a;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LF2/a;->e:Z

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    const-string v1, "Container already started"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method
