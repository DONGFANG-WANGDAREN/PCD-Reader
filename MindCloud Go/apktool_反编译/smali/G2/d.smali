.class public final LG2/d;
.super Landroid/media/MediaCodec$Callback;
.source "SourceFile"


# instance fields
.field public final synthetic a:LG2/f;


# direct methods
.method public constructor <init>(LG2/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG2/d;->a:LG2/f;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/media/MediaCodec$Callback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onError(Landroid/media/MediaCodec;Landroid/media/MediaCodec$CodecException;)V
    .locals 1

    .line 1
    const-string v0, "codec"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "e"

    .line 7
    .line 8
    invoke-static {p2, p1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LG2/d;->a:LG2/f;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LG2/f;->d(Ljava/lang/Exception;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onInputBufferAvailable(Landroid/media/MediaCodec;I)V
    .locals 1

    .line 1
    const-string v0, "codec"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LG2/d;->a:LG2/f;

    .line 7
    .line 8
    iput p2, p1, LG2/f;->v:I

    .line 9
    .line 10
    invoke-virtual {p1}, LG2/f;->e()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onOutputBufferAvailable(Landroid/media/MediaCodec;ILandroid/media/MediaCodec$BufferInfo;)V
    .locals 6

    .line 1
    const-string v0, "codec"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "info"

    .line 7
    .line 8
    invoke-static {p3, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LG2/d;->a:LG2/f;

    .line 12
    .line 13
    :try_start_0
    iget-object v1, v0, LG2/f;->r:LF2/c;

    .line 14
    .line 15
    if-eqz v1, :cond_3

    .line 16
    .line 17
    iget v2, p3, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 18
    .line 19
    if-eqz v2, :cond_3

    .line 20
    .line 21
    iget v2, p3, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 22
    .line 23
    and-int/lit8 v2, v2, 0x2

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/media/MediaCodec;->getOutputBuffer(I)Ljava/nio/ByteBuffer;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    iget v3, p3, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 36
    .line 37
    .line 38
    iget v3, p3, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 39
    .line 40
    iget v4, p3, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 41
    .line 42
    add-int/2addr v3, v4

    .line 43
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 44
    .line 45
    .line 46
    iget v3, p3, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 47
    .line 48
    new-array v3, v3, [B

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const/4 v3, 0x0

    .line 55
    :goto_0
    invoke-interface {v1, v3}, LF2/c;->c([B)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, LG2/f;->g()V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {p1, p2}, Landroid/media/MediaCodec;->getOutputBuffer(I)Ljava/nio/ByteBuffer;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    if-eqz v2, :cond_3

    .line 67
    .line 68
    iget-boolean v3, v0, LG2/f;->x:Z

    .line 69
    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    invoke-interface {v1}, LF2/c;->a()Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_2

    .line 77
    .line 78
    iget-object v3, v0, LG2/f;->n:LJ2/f;

    .line 79
    .line 80
    invoke-interface {v1, v2, p3}, LF2/c;->d(Ljava/nio/ByteBuffer;Landroid/media/MediaCodec$BufferInfo;)[B

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    const-string v2, "bytes"

    .line 88
    .line 89
    invoke-static {v1, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object v2, v3, LJ2/f;->b:LJ2/b;

    .line 93
    .line 94
    iget-object v2, v2, LJ2/b;->b:LT2/d;

    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    iget-object v3, v2, LT2/d;->m:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v3, Landroid/os/Handler;

    .line 102
    .line 103
    new-instance v4, LG2/b;

    .line 104
    .line 105
    const/4 v5, 0x3

    .line 106
    invoke-direct {v4, v5, v2, v1}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :catch_0
    move-exception p1

    .line 114
    goto :goto_2

    .line 115
    :cond_2
    iget v3, v0, LG2/f;->w:I

    .line 116
    .line 117
    invoke-interface {v1, v3, v2, p3}, LF2/c;->g(ILjava/nio/ByteBuffer;Landroid/media/MediaCodec$BufferInfo;)V

    .line 118
    .line 119
    .line 120
    :cond_3
    :goto_1
    const/4 v1, 0x0

    .line 121
    invoke-virtual {p1, p2, v1}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V

    .line 122
    .line 123
    .line 124
    iget p1, p3, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 125
    .line 126
    and-int/lit8 p1, p1, 0x4

    .line 127
    .line 128
    if-eqz p1, :cond_4

    .line 129
    .line 130
    invoke-virtual {v0}, LG2/f;->f()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 131
    .line 132
    .line 133
    :cond_4
    return-void

    .line 134
    :goto_2
    invoke-virtual {v0, p1}, LG2/f;->d(Ljava/lang/Exception;)V

    .line 135
    .line 136
    .line 137
    return-void
.end method

.method public final onOutputFormatChanged(Landroid/media/MediaCodec;Landroid/media/MediaFormat;)V
    .locals 1

    .line 1
    const-string v0, "codec"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "format"

    .line 7
    .line 8
    invoke-static {p2, p1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LG2/d;->a:LG2/f;

    .line 12
    .line 13
    iget-boolean v0, p1, LG2/f;->x:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iput-object p2, p1, LG2/f;->y:Landroid/media/MediaFormat;

    .line 19
    .line 20
    invoke-virtual {p1}, LG2/f;->g()V

    .line 21
    .line 22
    .line 23
    return-void
.end method
