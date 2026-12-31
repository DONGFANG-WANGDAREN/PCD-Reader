.class public final LG2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/a;


# instance fields
.field public final k:Landroid/media/MediaFormat;

.field public final l:LJ2/f;

.field public m:Z

.field public final n:Landroid/media/MediaCodec$BufferInfo;

.field public o:I

.field public final p:LF2/c;

.field public final q:I

.field public final r:I

.field public s:J


# direct methods
.method public constructor <init>(LI2/c;Ld4/a;Landroid/media/MediaFormat;LJ2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LG2/g;->k:Landroid/media/MediaFormat;

    .line 5
    .line 6
    iput-object p4, p0, LG2/g;->l:LJ2/f;

    .line 7
    .line 8
    new-instance p4, Landroid/media/MediaCodec$BufferInfo;

    .line 9
    .line 10
    invoke-direct {p4}, Landroid/media/MediaCodec$BufferInfo;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p4, p0, LG2/g;->n:Landroid/media/MediaCodec$BufferInfo;

    .line 14
    .line 15
    const/4 p4, -0x1

    .line 16
    iput p4, p0, LG2/g;->o:I

    .line 17
    .line 18
    iget-object p1, p1, LI2/c;->a:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p2, p3, p1}, Ld4/a;->i(Landroid/media/MediaFormat;Ljava/lang/String;)LF2/c;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, LG2/g;->p:LF2/c;

    .line 25
    .line 26
    const-string p1, "x-frame-size-in-bytes"

    .line 27
    .line 28
    invoke-virtual {p3, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, LG2/g;->q:I

    .line 33
    .line 34
    const-string p1, "sample-rate"

    .line 35
    .line 36
    invoke-virtual {p3, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iput p1, p0, LG2/g;->r:I

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LG2/g;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LG2/g;->m:Z

    .line 7
    .line 8
    iget-object v0, p0, LG2/g;->p:LF2/c;

    .line 9
    .line 10
    invoke-interface {v0}, LF2/c;->release()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final b([B)V
    .locals 7

    .line 1
    iget-boolean v0, p0, LG2/g;->m:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget v1, p0, LG2/g;->q:I

    .line 15
    .line 16
    div-int/2addr v0, v1

    .line 17
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, LG2/g;->n:Landroid/media/MediaCodec$BufferInfo;

    .line 22
    .line 23
    iput v1, v2, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iput v1, v2, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 30
    .line 31
    iget-wide v3, p0, LG2/g;->s:J

    .line 32
    .line 33
    const-wide/32 v5, 0xf4240

    .line 34
    .line 35
    .line 36
    mul-long/2addr v3, v5

    .line 37
    iget v1, p0, LG2/g;->r:I

    .line 38
    .line 39
    int-to-long v5, v1

    .line 40
    div-long/2addr v3, v5

    .line 41
    iput-wide v3, v2, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 42
    .line 43
    iget-object v1, p0, LG2/g;->p:LF2/c;

    .line 44
    .line 45
    invoke-interface {v1}, LF2/c;->a()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_1

    .line 50
    .line 51
    invoke-interface {v1, p1, v2}, LF2/c;->d(Ljava/nio/ByteBuffer;Landroid/media/MediaCodec$BufferInfo;)[B

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string v1, "bytes"

    .line 56
    .line 57
    invoke-static {p1, v1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, LG2/g;->l:LJ2/f;

    .line 61
    .line 62
    iget-object v1, v1, LJ2/f;->b:LJ2/b;

    .line 63
    .line 64
    iget-object v1, v1, LJ2/b;->b:LT2/d;

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    iget-object v2, v1, LT2/d;->m:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v2, Landroid/os/Handler;

    .line 72
    .line 73
    new-instance v3, LG2/b;

    .line 74
    .line 75
    const/4 v4, 0x3

    .line 76
    invoke-direct {v3, v4, v1, p1}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    iget v3, p0, LG2/g;->o:I

    .line 84
    .line 85
    invoke-interface {v1, v3, p1, v2}, LF2/c;->g(ILjava/nio/ByteBuffer;Landroid/media/MediaCodec$BufferInfo;)V

    .line 86
    .line 87
    .line 88
    :goto_0
    iget-wide v1, p0, LG2/g;->s:J

    .line 89
    .line 90
    int-to-long v3, v0

    .line 91
    add-long/2addr v1, v3

    .line 92
    iput-wide v1, p0, LG2/g;->s:J

    .line 93
    .line 94
    return-void
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LG2/g;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LG2/g;->k:Landroid/media/MediaFormat;

    .line 7
    .line 8
    iget-object v1, p0, LG2/g;->p:LF2/c;

    .line 9
    .line 10
    invoke-interface {v1, v0}, LF2/c;->f(Landroid/media/MediaFormat;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, LG2/g;->o:I

    .line 15
    .line 16
    invoke-interface {v1}, LF2/c;->start()V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, LG2/g;->m:Z

    .line 21
    .line 22
    return-void
.end method
