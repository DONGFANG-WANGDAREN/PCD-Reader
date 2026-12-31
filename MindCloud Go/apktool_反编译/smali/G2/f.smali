.class public final LG2/f;
.super Landroid/os/HandlerThread;
.source "SourceFile"

# interfaces
.implements LG2/a;


# instance fields
.field public volatile A:Z

.field public final k:LI2/c;

.field public final l:Ld4/a;

.field public final m:Landroid/media/MediaFormat;

.field public final n:LJ2/f;

.field public final o:Ljava/lang/String;

.field public p:Landroid/os/Handler;

.field public q:Landroid/media/MediaCodec;

.field public r:LF2/c;

.field public final s:Ljava/util/LinkedList;

.field public t:F

.field public u:J

.field public v:I

.field public w:I

.field public x:Z

.field public y:Landroid/media/MediaFormat;

.field public volatile z:Ljava/util/concurrent/Semaphore;


# direct methods
.method public constructor <init>(LI2/c;Ld4/a;Landroid/media/MediaFormat;LJ2/f;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "mediaFormat"

    .line 2
    .line 3
    invoke-static {p3, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "MediaCodecEncoder Thread"

    .line 7
    .line 8
    invoke-direct {p0, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LG2/f;->k:LI2/c;

    .line 12
    .line 13
    iput-object p2, p0, LG2/f;->l:Ld4/a;

    .line 14
    .line 15
    iput-object p3, p0, LG2/f;->m:Landroid/media/MediaFormat;

    .line 16
    .line 17
    iput-object p4, p0, LG2/f;->n:LJ2/f;

    .line 18
    .line 19
    iput-object p5, p0, LG2/f;->o:Ljava/lang/String;

    .line 20
    .line 21
    new-instance p1, Ljava/util/LinkedList;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LG2/f;->s:Ljava/util/LinkedList;

    .line 27
    .line 28
    const/4 p1, -0x1

    .line 29
    iput p1, p0, LG2/f;->v:I

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-boolean v0, p0, LG2/f;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LG2/f;->A:Z

    .line 8
    .line 9
    new-instance v0, Ljava/util/concurrent/Semaphore;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LG2/f;->z:Ljava/util/concurrent/Semaphore;

    .line 16
    .line 17
    iget-object v1, p0, LG2/f;->p:Landroid/os/Handler;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    new-instance v2, LG2/c;

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-direct {v2, p0, v3}, LG2/c;-><init>(LG2/f;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    :cond_1
    :try_start_0
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->acquire()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/os/HandlerThread;->quitSafely()Z

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    invoke-virtual {p0}, Landroid/os/HandlerThread;->quitSafely()Z

    .line 39
    .line 40
    .line 41
    throw v0
.end method

.method public final b([B)V
    .locals 3

    .line 1
    iget-boolean v0, p0, LG2/f;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, LG2/e;

    .line 7
    .line 8
    invoke-direct {v0, p1}, LG2/e;-><init>([B)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LG2/f;->p:Landroid/os/Handler;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    new-instance v1, LG2/b;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, v2, p0, v0}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LG2/f;->p:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v1, LG2/c;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, p0, v2}, LG2/c;-><init>(LG2/f;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final d(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LG2/f;->A:Z

    .line 3
    .line 4
    invoke-virtual {p0}, LG2/f;->f()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LG2/f;->n:LJ2/f;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const-string v1, "ex"

    .line 13
    .line 14
    invoke-static {p1, v1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, LJ2/f;->d()V

    .line 18
    .line 19
    .line 20
    iget-object v0, v0, LJ2/f;->b:LJ2/b;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, LJ2/b;->a(Ljava/lang/Exception;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final e()V
    .locals 9

    .line 1
    iget-object v0, p0, LG2/f;->q:Landroid/media/MediaCodec;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    iget-object v1, p0, LG2/f;->s:Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/LinkedList;->peekFirst()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    move-object v7, v1

    .line 13
    check-cast v7, LG2/e;

    .line 14
    .line 15
    const/4 v8, -0x1

    .line 16
    if-nez v7, :cond_2

    .line 17
    .line 18
    iget-object v1, p0, LG2/f;->z:Ljava/util/concurrent/Semaphore;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget v1, p0, LG2/f;->v:I

    .line 23
    .line 24
    iget-wide v2, p0, LG2/f;->u:J

    .line 25
    .line 26
    long-to-float v2, v2

    .line 27
    iget v3, p0, LG2/f;->t:F

    .line 28
    .line 29
    div-float/2addr v2, v3

    .line 30
    float-to-long v4, v2

    .line 31
    const/4 v6, 0x4

    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-virtual/range {v0 .. v6}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    .line 35
    .line 36
    .line 37
    iput v8, p0, LG2/f;->v:I

    .line 38
    .line 39
    return-void

    .line 40
    :catch_0
    move-exception v0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :goto_0
    return-void

    .line 43
    :cond_2
    iget v1, p0, LG2/f;->v:I

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/media/MediaCodec;->getInputBuffer(I)Ljava/nio/ByteBuffer;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1}, LK3/i;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/nio/Buffer;->capacity()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    iget-object v3, v7, LG2/e;->a:[B

    .line 57
    .line 58
    array-length v3, v3

    .line 59
    iget v4, v7, LG2/e;->b:I

    .line 60
    .line 61
    sub-int/2addr v3, v4

    .line 62
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    iget-wide v4, p0, LG2/f;->u:J

    .line 67
    .line 68
    long-to-float v2, v4

    .line 69
    iget v4, p0, LG2/f;->t:F

    .line 70
    .line 71
    div-float/2addr v2, v4

    .line 72
    float-to-long v4, v2

    .line 73
    iget-object v2, v7, LG2/e;->a:[B

    .line 74
    .line 75
    iget v6, v7, LG2/e;->b:I

    .line 76
    .line 77
    invoke-virtual {v1, v2, v6, v3}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 78
    .line 79
    .line 80
    iget v1, p0, LG2/f;->v:I

    .line 81
    .line 82
    const/4 v2, 0x0

    .line 83
    const/4 v6, 0x0

    .line 84
    invoke-virtual/range {v0 .. v6}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    .line 85
    .line 86
    .line 87
    iget-wide v0, p0, LG2/f;->u:J

    .line 88
    .line 89
    int-to-long v4, v3

    .line 90
    add-long/2addr v0, v4

    .line 91
    iput-wide v0, p0, LG2/f;->u:J

    .line 92
    .line 93
    iget v0, v7, LG2/e;->b:I

    .line 94
    .line 95
    add-int/2addr v0, v3

    .line 96
    iput v0, v7, LG2/e;->b:I

    .line 97
    .line 98
    iget-object v1, v7, LG2/e;->a:[B

    .line 99
    .line 100
    array-length v1, v1

    .line 101
    if-lt v0, v1, :cond_3

    .line 102
    .line 103
    iget-object v0, p0, LG2/f;->s:Ljava/util/LinkedList;

    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/util/LinkedList;->pop()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    :cond_3
    iput v8, p0, LG2/f;->v:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    .line 110
    return-void

    .line 111
    :goto_1
    invoke-virtual {p0, v0}, LG2/f;->d(Ljava/lang/Exception;)V

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public final f()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, LG2/f;->q:Landroid/media/MediaCodec;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1}, Landroid/media/MediaCodec;->stop()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    iget-object v1, p0, LG2/f;->q:Landroid/media/MediaCodec;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/media/MediaCodec;->release()V

    .line 17
    .line 18
    .line 19
    :cond_1
    iput-object v0, p0, LG2/f;->q:Landroid/media/MediaCodec;

    .line 20
    .line 21
    iget-object v1, p0, LG2/f;->r:LF2/c;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    invoke-interface {v1}, LF2/c;->release()V

    .line 26
    .line 27
    .line 28
    :cond_2
    iput-object v0, p0, LG2/f;->r:LF2/c;

    .line 29
    .line 30
    iget-object v1, p0, LG2/f;->z:Ljava/util/concurrent/Semaphore;

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 35
    .line 36
    .line 37
    :cond_3
    iput-object v0, p0, LG2/f;->z:Ljava/util/concurrent/Semaphore;

    .line 38
    .line 39
    return-void

    .line 40
    :goto_1
    iget-object v2, p0, LG2/f;->q:Landroid/media/MediaCodec;

    .line 41
    .line 42
    if-eqz v2, :cond_4

    .line 43
    .line 44
    invoke-virtual {v2}, Landroid/media/MediaCodec;->release()V

    .line 45
    .line 46
    .line 47
    :cond_4
    iput-object v0, p0, LG2/f;->q:Landroid/media/MediaCodec;

    .line 48
    .line 49
    throw v1
.end method

.method public final g()V
    .locals 3

    .line 1
    iget-boolean v0, p0, LG2/f;->x:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, LG2/f;->r:LF2/c;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    iget-object v1, p0, LG2/f;->y:Landroid/media/MediaFormat;

    .line 12
    .line 13
    if-nez v1, :cond_2

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_2
    invoke-interface {v0, v1}, LF2/c;->e(Landroid/media/MediaFormat;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_3

    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :cond_3
    const/4 v2, 0x1

    .line 24
    iput-boolean v2, p0, LG2/f;->x:Z

    .line 25
    .line 26
    invoke-interface {v0, v1}, LF2/c;->f(Landroid/media/MediaFormat;)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    iput v2, p0, LG2/f;->w:I

    .line 31
    .line 32
    invoke-interface {v0}, LF2/c;->start()V

    .line 33
    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v2, "Container setup done: "

    .line 38
    .line 39
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v1, "MediaCodecEncoder"

    .line 50
    .line 51
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    return-void
.end method
