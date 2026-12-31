.class public final LG1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT0/e;


# instance fields
.field public a:I

.field public final b:I

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(IILandroid/util/SparseArray;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput p1, p0, LG1/a;->a:I

    .line 8
    iput p2, p0, LG1/a;->b:I

    .line 9
    iput-object p3, p0, LG1/a;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LY/e;LU/p;)V
    .locals 3

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iget-object p1, p1, LY/e;->m:LX/s;

    iput-object p1, p0, LG1/a;->c:Ljava/lang/Object;

    const/16 v0, 0xc

    .line 12
    invoke-virtual {p1, v0}, LX/s;->M(I)V

    .line 13
    invoke-virtual {p1}, LX/s;->D()I

    move-result v0

    .line 14
    const-string v1, "audio/raw"

    iget-object v2, p2, LU/p;->n:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 15
    iget v1, p2, LU/p;->H:I

    iget p2, p2, LU/p;->F:I

    .line 16
    invoke-static {v1}, LX/G;->s(I)I

    move-result v1

    mul-int/2addr v1, p2

    .line 17
    rem-int p2, v0, v1

    if-eqz p2, :cond_0

    .line 18
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v2, "Audio sample size mismatch. stsd sample size: "

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", stsz sample size: "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "BoxParsers"

    invoke-static {v0, p2}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    move v0, v1

    :cond_0
    if-nez v0, :cond_1

    const/4 v0, -0x1

    .line 19
    :cond_1
    iput v0, p0, LG1/a;->a:I

    .line 20
    invoke-virtual {p1}, LX/s;->D()I

    move-result p1

    iput p1, p0, LG1/a;->b:I

    return-void
.end method

.method public constructor <init>([B)V
    .locals 1

    .line 1
    array-length v0, p1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LG1/a;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 4
    iput p1, p0, LG1/a;->a:I

    .line 5
    iput v0, p0, LG1/a;->b:I

    return-void
.end method

.method public static d(III)V
    .locals 10

    .line 1
    if-ne p1, p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v2, "Field "

    .line 9
    .line 10
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p0, ": expected "

    .line 17
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p0, "varint"

    .line 22
    .line 23
    const-string v2, "fixed64"

    .line 24
    .line 25
    const-string v3, "length-delimited"

    .line 26
    .line 27
    const-string v4, "fixed32"

    .line 28
    .line 29
    const-string v5, "unknown"

    .line 30
    .line 31
    const/4 v6, 0x5

    .line 32
    const/4 v7, 0x2

    .line 33
    const/4 v8, 0x1

    .line 34
    if-eqz p1, :cond_4

    .line 35
    .line 36
    if-eq p1, v8, :cond_3

    .line 37
    .line 38
    if-eq p1, v7, :cond_2

    .line 39
    .line 40
    if-eq p1, v6, :cond_1

    .line 41
    .line 42
    move-object v9, v5

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move-object v9, v4

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move-object v9, v3

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    move-object v9, v2

    .line 49
    goto :goto_0

    .line 50
    :cond_4
    move-object v9, p0

    .line 51
    :goto_0
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v9, " (wire type "

    .line 55
    .line 56
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string p1, ") but got "

    .line 63
    .line 64
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    if-eqz p2, :cond_8

    .line 68
    .line 69
    if-eq p2, v8, :cond_7

    .line 70
    .line 71
    if-eq p2, v7, :cond_6

    .line 72
    .line 73
    if-eq p2, v6, :cond_5

    .line 74
    .line 75
    move-object p0, v5

    .line 76
    goto :goto_1

    .line 77
    :cond_5
    move-object p0, v4

    .line 78
    goto :goto_1

    .line 79
    :cond_6
    move-object p0, v3

    .line 80
    goto :goto_1

    .line 81
    :cond_7
    move-object p0, v2

    .line 82
    :cond_8
    :goto_1
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string p0, ")"

    .line 92
    .line 93
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw v0
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, LG1/a;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, LG1/a;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public c()I
    .locals 2

    .line 1
    iget v0, p0, LG1/a;->a:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, LG1/a;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LX/s;

    .line 9
    .line 10
    invoke-virtual {v0}, LX/s;->D()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    :cond_0
    return v0
.end method

.method public e()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, LG1/a;->j()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v0, v0, v2

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public f()[B
    .locals 5

    .line 1
    invoke-virtual {p0}, LG1/a;->j()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    long-to-int v0, v0

    .line 6
    if-ltz v0, :cond_1

    .line 7
    .line 8
    iget v1, p0, LG1/a;->a:I

    .line 9
    .line 10
    iget v2, p0, LG1/a;->b:I

    .line 11
    .line 12
    sub-int/2addr v2, v1

    .line 13
    if-lt v2, v0, :cond_0

    .line 14
    .line 15
    new-array v2, v0, [B

    .line 16
    .line 17
    iget-object v3, p0, LG1/a;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v3, [B

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-static {v3, v1, v2, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 23
    .line 24
    .line 25
    iget v1, p0, LG1/a;->a:I

    .line 26
    .line 27
    add-int/2addr v1, v0

    .line 28
    iput v1, p0, LG1/a;->a:I

    .line 29
    .line 30
    return-object v2

    .line 31
    :cond_0
    new-instance v0, Ljava/io/EOFException;

    .line 32
    .line 33
    const-string v1, "Not enough bytes for length-delimited field"

    .line 34
    .line 35
    invoke-direct {v0, v1}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v0

    .line 39
    :cond_1
    new-instance v1, Ljava/io/IOException;

    .line 40
    .line 41
    const-string v2, "Negative length: "

    .line 42
    .line 43
    invoke-static {v0, v2}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v1
.end method

.method public g()LG1/a;
    .locals 2

    .line 1
    invoke-virtual {p0}, LG1/a;->f()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LG1/a;

    .line 6
    .line 7
    invoke-direct {v1, v0}, LG1/a;-><init>([B)V

    .line 8
    .line 9
    .line 10
    return-object v1
.end method

.method public h()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, LG1/a;->f()[B

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public i()I
    .locals 2

    .line 1
    iget v0, p0, LG1/a;->a:I

    .line 2
    .line 3
    iget v1, p0, LG1/a;->b:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LG1/a;->j()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    long-to-int v0, v0

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public j()J
    .locals 6

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    const/16 v3, 0x40

    .line 5
    .line 6
    if-ge v2, v3, :cond_2

    .line 7
    .line 8
    iget v3, p0, LG1/a;->a:I

    .line 9
    .line 10
    iget v4, p0, LG1/a;->b:I

    .line 11
    .line 12
    if-ge v3, v4, :cond_1

    .line 13
    .line 14
    iget-object v4, p0, LG1/a;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v4, [B

    .line 17
    .line 18
    add-int/lit8 v5, v3, 0x1

    .line 19
    .line 20
    iput v5, p0, LG1/a;->a:I

    .line 21
    .line 22
    aget-byte v3, v4, v3

    .line 23
    .line 24
    and-int/lit8 v4, v3, 0x7f

    .line 25
    .line 26
    int-to-long v4, v4

    .line 27
    shl-long/2addr v4, v2

    .line 28
    or-long/2addr v0, v4

    .line 29
    and-int/lit16 v3, v3, 0x80

    .line 30
    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    return-wide v0

    .line 34
    :cond_0
    add-int/lit8 v2, v2, 0x7

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    new-instance v0, Ljava/io/EOFException;

    .line 38
    .line 39
    const-string v1, "Truncated varint"

    .line 40
    .line 41
    invoke-direct {v0, v1}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :cond_2
    new-instance v0, Ljava/io/IOException;

    .line 46
    .line 47
    const-string v1, "Malformed varint"

    .line 48
    .line 49
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v0
.end method

.method public k(I)V
    .locals 4

    .line 1
    if-eqz p1, :cond_6

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iget v1, p0, LG1/a;->b:I

    .line 5
    .line 6
    if-eq p1, v0, :cond_4

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p1, v0, :cond_2

    .line 10
    .line 11
    const/4 v0, 0x5

    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    iget p1, p0, LG1/a;->a:I

    .line 15
    .line 16
    sub-int/2addr v1, p1

    .line 17
    const/4 v0, 0x4

    .line 18
    if-lt v1, v0, :cond_0

    .line 19
    .line 20
    add-int/2addr p1, v0

    .line 21
    iput p1, p0, LG1/a;->a:I

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 25
    .line 26
    const-string v0, "Not enough bytes to skip fixed32"

    .line 27
    .line 28
    invoke-direct {p1, v0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1

    .line 32
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 33
    .line 34
    const-string v1, "Unknown wire type: "

    .line 35
    .line 36
    invoke-static {p1, v1}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v0

    .line 44
    :cond_2
    invoke-virtual {p0}, LG1/a;->j()J

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    long-to-int p1, v2

    .line 49
    iget v0, p0, LG1/a;->a:I

    .line 50
    .line 51
    sub-int/2addr v1, v0

    .line 52
    if-lt v1, p1, :cond_3

    .line 53
    .line 54
    add-int/2addr v0, p1

    .line 55
    iput v0, p0, LG1/a;->a:I

    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    new-instance p1, Ljava/io/EOFException;

    .line 59
    .line 60
    const-string v0, "Not enough bytes to skip length-delimited"

    .line 61
    .line 62
    invoke-direct {p1, v0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p1

    .line 66
    :cond_4
    iget p1, p0, LG1/a;->a:I

    .line 67
    .line 68
    sub-int/2addr v1, p1

    .line 69
    const/16 v0, 0x8

    .line 70
    .line 71
    if-lt v1, v0, :cond_5

    .line 72
    .line 73
    add-int/2addr p1, v0

    .line 74
    iput p1, p0, LG1/a;->a:I

    .line 75
    .line 76
    return-void

    .line 77
    :cond_5
    new-instance p1, Ljava/io/EOFException;

    .line 78
    .line 79
    const-string v0, "Not enough bytes to skip fixed64"

    .line 80
    .line 81
    invoke-direct {p1, v0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1

    .line 85
    :cond_6
    invoke-virtual {p0}, LG1/a;->j()J

    .line 86
    .line 87
    .line 88
    return-void
.end method
