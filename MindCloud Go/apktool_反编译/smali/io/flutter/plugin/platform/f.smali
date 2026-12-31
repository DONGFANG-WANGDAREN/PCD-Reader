.class public final Lio/flutter/plugin/platform/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk0/k;


# instance fields
.field public k:Z

.field public l:I

.field public final m:Ljava/lang/Object;

.field public final n:Ljava/lang/Object;

.field public final o:Ljava/lang/Object;

.field public p:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LW2/d;Ld2/j;LW2/d;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lio/flutter/plugin/platform/f;->k:Z

    .line 3
    new-instance v0, Lio/flutter/plugin/platform/o;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p0}, Lio/flutter/plugin/platform/o;-><init>(ILjava/lang/Object;)V

    .line 4
    iput-object p1, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 6
    iput-object v0, p2, Ld2/j;->m:Ljava/lang/Object;

    .line 7
    iput-object p3, p0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    const/16 p1, 0x500

    .line 8
    iput p1, p0, Lio/flutter/plugin/platform/f;->l:I

    return-void
.end method

.method public constructor <init>(Landroid/media/MediaCodec;Landroid/os/HandlerThread;Lk0/l;LC1/i;)V
    .locals 0

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 11
    new-instance p1, Lk0/f;

    invoke-direct {p1, p2}, Lk0/f;-><init>(Landroid/os/HandlerThread;)V

    iput-object p1, p0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 12
    iput-object p3, p0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    .line 13
    iput-object p4, p0, Lio/flutter/plugin/platform/f;->p:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 14
    iput p1, p0, Lio/flutter/plugin/platform/f;->l:I

    return-void
.end method

.method public static a(Lio/flutter/plugin/platform/f;Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lk0/f;

    .line 4
    .line 5
    iget-object v1, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/media/MediaCodec;

    .line 8
    .line 9
    iget-object v2, v0, Lk0/f;->b:Landroid/os/HandlerThread;

    .line 10
    .line 11
    iget-object v3, v0, Lk0/f;->c:Landroid/os/Handler;

    .line 12
    .line 13
    const/4 v4, 0x1

    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    move v3, v4

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v3, 0x0

    .line 19
    :goto_0
    invoke-static {v3}, La/a;->u(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 23
    .line 24
    .line 25
    new-instance v3, Landroid/os/Handler;

    .line 26
    .line 27
    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-direct {v3, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, v0, v3}, Landroid/media/MediaCodec;->setCallback(Landroid/media/MediaCodec$Callback;Landroid/os/Handler;)V

    .line 35
    .line 36
    .line 37
    iput-object v3, v0, Lk0/f;->c:Landroid/os/Handler;

    .line 38
    .line 39
    const-string v0, "configureCodec"

    .line 40
    .line 41
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, p1, p2, p3, p4}, Landroid/media/MediaCodec;->configure(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, Lk0/l;

    .line 53
    .line 54
    invoke-interface {p1}, Lk0/l;->start()V

    .line 55
    .line 56
    .line 57
    const-string p1, "startCodec"

    .line 58
    .line 59
    invoke-static {p1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Landroid/media/MediaCodec;->start()V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 66
    .line 67
    .line 68
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 69
    .line 70
    const/16 p2, 0x23

    .line 71
    .line 72
    if-lt p1, p2, :cond_2

    .line 73
    .line 74
    iget-object p1, p0, Lio/flutter/plugin/platform/f;->p:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p1, LC1/i;

    .line 77
    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    iget-object p2, p1, LC1/i;->n:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast p2, Landroid/media/LoudnessCodecController;

    .line 83
    .line 84
    if-eqz p2, :cond_1

    .line 85
    .line 86
    invoke-static {p2, v1}, LE/b0;->k(Landroid/media/LoudnessCodecController;Landroid/media/MediaCodec;)Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-nez p2, :cond_1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_1
    iget-object p1, p1, LC1/i;->l:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast p1, Ljava/util/HashSet;

    .line 96
    .line 97
    invoke-virtual {p1, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    invoke-static {p1}, La/a;->u(Z)V

    .line 102
    .line 103
    .line 104
    :cond_2
    :goto_1
    iput v4, p0, Lio/flutter/plugin/platform/f;->l:I

    .line 105
    .line 106
    return-void
.end method

.method public static b(ILjava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-ne p0, p1, :cond_0

    .line 8
    .line 9
    const-string p0, "Audio"

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x2

    .line 16
    if-ne p0, p1, :cond_1

    .line 17
    .line 18
    const-string p0, "Video"

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const-string p1, "Unknown("

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p0, ")"

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method


# virtual methods
.method public B()Landroid/media/MediaFormat;
    .locals 2

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lk0/f;

    .line 4
    .line 5
    iget-object v1, v0, Lk0/f;->a:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v0, v0, Lk0/f;->h:Landroid/media/MediaFormat;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    monitor-exit v1

    .line 13
    return-object v0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v0
.end method

.method public E()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/MediaCodec;

    .line 4
    .line 5
    invoke-static {v0}, LE/b0;->i(Landroid/media/MediaCodec;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public F(I)Ljava/nio/ByteBuffer;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/MediaCodec;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/media/MediaCodec;->getInputBuffer(I)Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public G(Landroid/view/Surface;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/MediaCodec;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/media/MediaCodec;->setOutputSurface(Landroid/view/Surface;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public J(I)Ljava/nio/ByteBuffer;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/MediaCodec;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/media/MediaCodec;->getOutputBuffer(I)Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public P()I
    .locals 7

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lk0/l;

    .line 4
    .line 5
    invoke-interface {v0}, Lk0/l;->h()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lk0/f;

    .line 11
    .line 12
    iget-object v1, v0, Lk0/f;->a:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v1

    .line 15
    :try_start_0
    invoke-virtual {v0}, Lk0/f;->b()V

    .line 16
    .line 17
    .line 18
    iget-wide v2, v0, Lk0/f;->l:J

    .line 19
    .line 20
    const-wide/16 v4, 0x0

    .line 21
    .line 22
    cmp-long v2, v2, v4

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x1

    .line 26
    if-gtz v2, :cond_1

    .line 27
    .line 28
    iget-boolean v2, v0, Lk0/f;->m:Z

    .line 29
    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v2, v3

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    move v2, v4

    .line 36
    :goto_1
    const/4 v5, -0x1

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    monitor-exit v1

    .line 40
    return v5

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto :goto_3

    .line 43
    :cond_2
    iget-object v0, v0, Lk0/f;->d:Landroidx/datastore/preferences/protobuf/k;

    .line 44
    .line 45
    iget v2, v0, Landroidx/datastore/preferences/protobuf/k;->a:I

    .line 46
    .line 47
    iget v6, v0, Landroidx/datastore/preferences/protobuf/k;->b:I

    .line 48
    .line 49
    if-ne v2, v6, :cond_3

    .line 50
    .line 51
    move v3, v4

    .line 52
    :cond_3
    if-eqz v3, :cond_4

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_4
    if-eq v2, v6, :cond_5

    .line 56
    .line 57
    iget-object v3, v0, Landroidx/datastore/preferences/protobuf/k;->d:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v3, [I

    .line 60
    .line 61
    aget v5, v3, v2

    .line 62
    .line 63
    add-int/2addr v2, v4

    .line 64
    iget v3, v0, Landroidx/datastore/preferences/protobuf/k;->c:I

    .line 65
    .line 66
    and-int/2addr v2, v3

    .line 67
    iput v2, v0, Landroidx/datastore/preferences/protobuf/k;->a:I

    .line 68
    .line 69
    :goto_2
    monitor-exit v1

    .line 70
    return v5

    .line 71
    :cond_5
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 72
    .line 73
    invoke-direct {v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 74
    .line 75
    .line 76
    throw v0

    .line 77
    :goto_3
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    throw v0
.end method

.method public R(Lg3/n;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lk0/f;

    .line 4
    .line 5
    iget-object v1, v0, Lk0/f;->a:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iput-object p1, v0, Lk0/f;->o:Lg3/n;

    .line 9
    .line 10
    monitor-exit v1

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw p1
.end method

.method public S(Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/MediaCodec;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lio/flutter/view/h;->n(Landroid/media/MediaCodec;Ljava/util/ArrayList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public a0(Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/MediaCodec;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lio/flutter/view/h;->l(Landroid/media/MediaCodec;Ljava/util/ArrayList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public c(ILa0/b;JI)V
    .locals 7

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lk0/l;

    .line 5
    .line 6
    move v2, p1

    .line 7
    move-object v3, p2

    .line 8
    move-wide v4, p3

    .line 9
    move v6, p5

    .line 10
    invoke-interface/range {v1 .. v6}, Lk0/l;->c(ILa0/b;JI)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public d(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lk0/l;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lk0/l;->d(Landroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e(Lg3/e;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v2, 0x1a

    .line 15
    .line 16
    const/16 v3, 0x1e

    .line 17
    .line 18
    const/16 v4, 0x23

    .line 19
    .line 20
    if-lt v1, v4, :cond_0

    .line 21
    .line 22
    new-instance v1, LE/l0;

    .line 23
    .line 24
    invoke-direct {v1, v0}, LE/k0;-><init>(Landroid/view/Window;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    if-lt v1, v3, :cond_1

    .line 29
    .line 30
    new-instance v1, LE/k0;

    .line 31
    .line 32
    invoke-direct {v1, v0}, LE/k0;-><init>(Landroid/view/Window;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    if-lt v1, v2, :cond_2

    .line 37
    .line 38
    new-instance v1, LE/j0;

    .line 39
    .line 40
    invoke-direct {v1, v0}, LE/i0;-><init>(Landroid/view/Window;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    new-instance v1, LE/i0;

    .line 45
    .line 46
    invoke-direct {v1, v0}, LE/i0;-><init>(Landroid/view/Window;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 50
    .line 51
    if-ge v5, v3, :cond_3

    .line 52
    .line 53
    const/high16 v3, -0x80000000

    .line 54
    .line 55
    invoke-virtual {v0, v3}, Landroid/view/Window;->addFlags(I)V

    .line 56
    .line 57
    .line 58
    const/high16 v3, 0xc000000

    .line 59
    .line 60
    invoke-virtual {v0, v3}, Landroid/view/Window;->clearFlags(I)V

    .line 61
    .line 62
    .line 63
    :cond_3
    iget v3, p1, Lg3/e;->b:I

    .line 64
    .line 65
    const/4 v6, 0x0

    .line 66
    const/4 v7, 0x1

    .line 67
    if-eqz v3, :cond_6

    .line 68
    .line 69
    invoke-static {v3}, LM/i;->a(I)I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_5

    .line 74
    .line 75
    if-eq v3, v7, :cond_4

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    invoke-virtual {v1, v7}, Ld4/a;->M(Z)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    invoke-virtual {v1, v6}, Ld4/a;->M(Z)V

    .line 83
    .line 84
    .line 85
    :cond_6
    :goto_1
    iget-object v3, p1, Lg3/e;->a:Ljava/lang/Integer;

    .line 86
    .line 87
    if-eqz v3, :cond_7

    .line 88
    .line 89
    if-ge v5, v4, :cond_7

    .line 90
    .line 91
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    invoke-virtual {v0, v3}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 96
    .line 97
    .line 98
    :cond_7
    iget-object v3, p1, Lg3/e;->c:Ljava/lang/Boolean;

    .line 99
    .line 100
    const/16 v8, 0x1d

    .line 101
    .line 102
    if-eqz v3, :cond_8

    .line 103
    .line 104
    if-lt v5, v8, :cond_8

    .line 105
    .line 106
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    invoke-static {v0, v3}, LI1/a;->t(Landroid/view/Window;Z)V

    .line 111
    .line 112
    .line 113
    :cond_8
    if-lt v5, v2, :cond_c

    .line 114
    .line 115
    iget v2, p1, Lg3/e;->e:I

    .line 116
    .line 117
    if-eqz v2, :cond_b

    .line 118
    .line 119
    invoke-static {v2}, LM/i;->a(I)I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    if-eqz v2, :cond_a

    .line 124
    .line 125
    if-eq v2, v7, :cond_9

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_9
    invoke-virtual {v1, v7}, Ld4/a;->L(Z)V

    .line 129
    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_a
    invoke-virtual {v1, v6}, Ld4/a;->L(Z)V

    .line 133
    .line 134
    .line 135
    :cond_b
    :goto_2
    iget-object v1, p1, Lg3/e;->d:Ljava/lang/Integer;

    .line 136
    .line 137
    if-eqz v1, :cond_c

    .line 138
    .line 139
    if-ge v5, v4, :cond_c

    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    invoke-virtual {v0, v1}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 146
    .line 147
    .line 148
    :cond_c
    iget-object v1, p1, Lg3/e;->f:Ljava/lang/Integer;

    .line 149
    .line 150
    if-eqz v1, :cond_d

    .line 151
    .line 152
    const/16 v2, 0x1c

    .line 153
    .line 154
    if-lt v5, v2, :cond_d

    .line 155
    .line 156
    if-ge v5, v4, :cond_d

    .line 157
    .line 158
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    invoke-static {v0, v1}, LP2/a;->m(Landroid/view/Window;I)V

    .line 163
    .line 164
    .line 165
    :cond_d
    iget-object v1, p1, Lg3/e;->g:Ljava/lang/Boolean;

    .line 166
    .line 167
    if-eqz v1, :cond_e

    .line 168
    .line 169
    if-lt v5, v8, :cond_e

    .line 170
    .line 171
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    invoke-static {v0, v1}, LI1/a;->B(Landroid/view/Window;Z)V

    .line 176
    .line 177
    .line 178
    :cond_e
    iput-object p1, p0, Lio/flutter/plugin/platform/f;->p:Ljava/lang/Object;

    .line 179
    .line 180
    return-void
.end method

.method public f(IIJI)V
    .locals 7

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lk0/l;

    .line 5
    .line 6
    move v2, p1

    .line 7
    move v3, p2

    .line 8
    move-wide v4, p3

    .line 9
    move v6, p5

    .line 10
    invoke-interface/range {v1 .. v6}, Lk0/l;->f(IIJI)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public flush()V
    .locals 6

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lk0/l;

    .line 4
    .line 5
    invoke-interface {v0}, Lk0/l;->flush()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Landroid/media/MediaCodec;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/media/MediaCodec;->flush()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lk0/f;

    .line 18
    .line 19
    iget-object v1, v0, Lk0/f;->a:Ljava/lang/Object;

    .line 20
    .line 21
    monitor-enter v1

    .line 22
    :try_start_0
    iget-wide v2, v0, Lk0/f;->l:J

    .line 23
    .line 24
    const-wide/16 v4, 0x1

    .line 25
    .line 26
    add-long/2addr v2, v4

    .line 27
    iput-wide v2, v0, Lk0/f;->l:J

    .line 28
    .line 29
    iget-object v2, v0, Lk0/f;->c:Landroid/os/Handler;

    .line 30
    .line 31
    sget-object v3, LX/G;->a:Ljava/lang/String;

    .line 32
    .line 33
    new-instance v3, LL2/b0;

    .line 34
    .line 35
    const/16 v4, 0x1a

    .line 36
    .line 37
    invoke-direct {v3, v4, v0}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 41
    .line 42
    .line 43
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Landroid/media/MediaCodec;

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/media/MediaCodec;->start()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    throw v0
.end method

.method public g(Landroid/media/MediaCodec$BufferInfo;)I
    .locals 10

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lk0/l;

    .line 4
    .line 5
    invoke-interface {v0}, Lk0/l;->h()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lk0/f;

    .line 11
    .line 12
    iget-object v1, v0, Lk0/f;->a:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v1

    .line 15
    :try_start_0
    invoke-virtual {v0}, Lk0/f;->b()V

    .line 16
    .line 17
    .line 18
    iget-wide v2, v0, Lk0/f;->l:J

    .line 19
    .line 20
    const-wide/16 v4, 0x0

    .line 21
    .line 22
    cmp-long v2, v2, v4

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x1

    .line 26
    if-gtz v2, :cond_1

    .line 27
    .line 28
    iget-boolean v2, v0, Lk0/f;->m:Z

    .line 29
    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v2, v3

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    move v2, v4

    .line 36
    :goto_1
    const/4 v5, -0x1

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    monitor-exit v1

    .line 40
    return v5

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    move-object p1, v0

    .line 43
    goto :goto_3

    .line 44
    :cond_2
    iget-object v2, v0, Lk0/f;->e:Landroidx/datastore/preferences/protobuf/k;

    .line 45
    .line 46
    iget v6, v2, Landroidx/datastore/preferences/protobuf/k;->a:I

    .line 47
    .line 48
    iget v7, v2, Landroidx/datastore/preferences/protobuf/k;->b:I

    .line 49
    .line 50
    if-ne v6, v7, :cond_3

    .line 51
    .line 52
    move v3, v4

    .line 53
    :cond_3
    if-eqz v3, :cond_4

    .line 54
    .line 55
    monitor-exit v1

    .line 56
    return v5

    .line 57
    :cond_4
    if-eq v6, v7, :cond_7

    .line 58
    .line 59
    iget-object v3, v2, Landroidx/datastore/preferences/protobuf/k;->d:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v3, [I

    .line 62
    .line 63
    aget v3, v3, v6

    .line 64
    .line 65
    add-int/2addr v6, v4

    .line 66
    iget v4, v2, Landroidx/datastore/preferences/protobuf/k;->c:I

    .line 67
    .line 68
    and-int/2addr v4, v6

    .line 69
    iput v4, v2, Landroidx/datastore/preferences/protobuf/k;->a:I

    .line 70
    .line 71
    if-ltz v3, :cond_5

    .line 72
    .line 73
    iget-object v2, v0, Lk0/f;->h:Landroid/media/MediaFormat;

    .line 74
    .line 75
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    iget-object v0, v0, Lk0/f;->f:Ljava/util/ArrayDeque;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Landroid/media/MediaCodec$BufferInfo;

    .line 85
    .line 86
    iget v5, v0, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 87
    .line 88
    iget v6, v0, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 89
    .line 90
    iget-wide v7, v0, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 91
    .line 92
    iget v9, v0, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 93
    .line 94
    move-object v4, p1

    .line 95
    invoke-virtual/range {v4 .. v9}, Landroid/media/MediaCodec$BufferInfo;->set(IIJI)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_5
    const/4 p1, -0x2

    .line 100
    if-ne v3, p1, :cond_6

    .line 101
    .line 102
    iget-object p1, v0, Lk0/f;->g:Ljava/util/ArrayDeque;

    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    check-cast p1, Landroid/media/MediaFormat;

    .line 109
    .line 110
    iput-object p1, v0, Lk0/f;->h:Landroid/media/MediaFormat;

    .line 111
    .line 112
    :cond_6
    :goto_2
    monitor-exit v1

    .line 113
    return v3

    .line 114
    :cond_7
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 115
    .line 116
    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 117
    .line 118
    .line 119
    throw p1

    .line 120
    :goto_3
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 121
    throw p1
.end method

.method public h()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    iget-boolean v1, p0, Lio/flutter/plugin/platform/f;->k:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v1, v2}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0, v2}, LV/i;->D(Landroid/view/Window;Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget v1, p0, Lio/flutter/plugin/platform/f;->l:I

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 40
    .line 41
    .line 42
    :goto_0
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->p:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lg3/e;

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lio/flutter/plugin/platform/f;->e(Lg3/e;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method

.method public i(JI)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/MediaCodec;

    .line 4
    .line 5
    invoke-virtual {v0, p3, p1, p2}, Landroid/media/MediaCodec;->releaseOutputBuffer(IJ)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public j(Lx0/j;Landroid/os/Handler;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/MediaCodec;

    .line 4
    .line 5
    new-instance v1, Lk0/a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lk0/a;-><init>(Lk0/k;Lx0/j;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1, p2}, Landroid/media/MediaCodec;->setOnFrameRenderedListener(Landroid/media/MediaCodec$OnFrameRenderedListener;Landroid/os/Handler;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public l(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/MediaCodec;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public release()V
    .locals 7

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    const/16 v2, 0x23

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    :try_start_0
    iget v4, p0, Lio/flutter/plugin/platform/f;->l:I

    .line 9
    .line 10
    if-ne v4, v3, :cond_0

    .line 11
    .line 12
    iget-object v4, p0, Lio/flutter/plugin/platform/f;->o:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v4, Lk0/l;

    .line 15
    .line 16
    invoke-interface {v4}, Lk0/l;->shutdown()V

    .line 17
    .line 18
    .line 19
    iget-object v4, p0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v4, Lk0/f;

    .line 22
    .line 23
    iget-object v5, v4, Lk0/f;->a:Ljava/lang/Object;

    .line 24
    .line 25
    monitor-enter v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 26
    :try_start_1
    iput-boolean v3, v4, Lk0/f;->m:Z

    .line 27
    .line 28
    iget-object v6, v4, Lk0/f;->b:Landroid/os/HandlerThread;

    .line 29
    .line 30
    invoke-virtual {v6}, Landroid/os/HandlerThread;->quit()Z

    .line 31
    .line 32
    .line 33
    invoke-virtual {v4}, Lk0/f;->a()V

    .line 34
    .line 35
    .line 36
    monitor-exit v5

    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v4

    .line 39
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    :try_start_2
    throw v4

    .line 41
    :catchall_1
    move-exception v4

    .line 42
    goto :goto_3

    .line 43
    :cond_0
    :goto_0
    const/4 v4, 0x2

    .line 44
    iput v4, p0, Lio/flutter/plugin/platform/f;->l:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 45
    .line 46
    iget-boolean v4, p0, Lio/flutter/plugin/platform/f;->k:Z

    .line 47
    .line 48
    if-nez v4, :cond_4

    .line 49
    .line 50
    :try_start_3
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 51
    .line 52
    if-lt v4, v1, :cond_1

    .line 53
    .line 54
    if-ge v4, v0, :cond_1

    .line 55
    .line 56
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Landroid/media/MediaCodec;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/media/MediaCodec;->stop()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catchall_2
    move-exception v0

    .line 65
    goto :goto_2

    .line 66
    :cond_1
    :goto_1
    if-lt v4, v2, :cond_2

    .line 67
    .line 68
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->p:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v0, LC1/i;

    .line 71
    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    iget-object v1, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v1, Landroid/media/MediaCodec;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, LC1/i;->Y(Landroid/media/MediaCodec;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v0, Landroid/media/MediaCodec;

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/media/MediaCodec;->release()V

    .line 86
    .line 87
    .line 88
    iput-boolean v3, p0, Lio/flutter/plugin/platform/f;->k:Z

    .line 89
    .line 90
    return-void

    .line 91
    :goto_2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 92
    .line 93
    if-lt v1, v2, :cond_3

    .line 94
    .line 95
    iget-object v1, p0, Lio/flutter/plugin/platform/f;->p:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v1, LC1/i;

    .line 98
    .line 99
    if-eqz v1, :cond_3

    .line 100
    .line 101
    iget-object v2, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v2, Landroid/media/MediaCodec;

    .line 104
    .line 105
    invoke-virtual {v1, v2}, LC1/i;->Y(Landroid/media/MediaCodec;)V

    .line 106
    .line 107
    .line 108
    :cond_3
    iget-object v1, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v1, Landroid/media/MediaCodec;

    .line 111
    .line 112
    invoke-virtual {v1}, Landroid/media/MediaCodec;->release()V

    .line 113
    .line 114
    .line 115
    iput-boolean v3, p0, Lio/flutter/plugin/platform/f;->k:Z

    .line 116
    .line 117
    throw v0

    .line 118
    :cond_4
    return-void

    .line 119
    :goto_3
    iget-boolean v5, p0, Lio/flutter/plugin/platform/f;->k:Z

    .line 120
    .line 121
    if-nez v5, :cond_8

    .line 122
    .line 123
    :try_start_4
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 124
    .line 125
    if-lt v5, v1, :cond_5

    .line 126
    .line 127
    if-ge v5, v0, :cond_5

    .line 128
    .line 129
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v0, Landroid/media/MediaCodec;

    .line 132
    .line 133
    invoke-virtual {v0}, Landroid/media/MediaCodec;->stop()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 134
    .line 135
    .line 136
    goto :goto_4

    .line 137
    :catchall_3
    move-exception v0

    .line 138
    goto :goto_5

    .line 139
    :cond_5
    :goto_4
    if-lt v5, v2, :cond_6

    .line 140
    .line 141
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->p:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v0, LC1/i;

    .line 144
    .line 145
    if-eqz v0, :cond_6

    .line 146
    .line 147
    iget-object v1, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast v1, Landroid/media/MediaCodec;

    .line 150
    .line 151
    invoke-virtual {v0, v1}, LC1/i;->Y(Landroid/media/MediaCodec;)V

    .line 152
    .line 153
    .line 154
    :cond_6
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v0, Landroid/media/MediaCodec;

    .line 157
    .line 158
    invoke-virtual {v0}, Landroid/media/MediaCodec;->release()V

    .line 159
    .line 160
    .line 161
    iput-boolean v3, p0, Lio/flutter/plugin/platform/f;->k:Z

    .line 162
    .line 163
    goto :goto_6

    .line 164
    :goto_5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 165
    .line 166
    if-lt v1, v2, :cond_7

    .line 167
    .line 168
    iget-object v1, p0, Lio/flutter/plugin/platform/f;->p:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v1, LC1/i;

    .line 171
    .line 172
    if-eqz v1, :cond_7

    .line 173
    .line 174
    iget-object v2, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v2, Landroid/media/MediaCodec;

    .line 177
    .line 178
    invoke-virtual {v1, v2}, LC1/i;->Y(Landroid/media/MediaCodec;)V

    .line 179
    .line 180
    .line 181
    :cond_7
    iget-object v1, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 182
    .line 183
    check-cast v1, Landroid/media/MediaCodec;

    .line 184
    .line 185
    invoke-virtual {v1}, Landroid/media/MediaCodec;->release()V

    .line 186
    .line 187
    .line 188
    iput-boolean v3, p0, Lio/flutter/plugin/platform/f;->k:Z

    .line 189
    .line 190
    throw v0

    .line 191
    :cond_8
    :goto_6
    throw v4
.end method

.method public u(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/MediaCodec;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/media/MediaCodec;->setVideoScalingMode(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public y(Lio/sentry/android/ndk/a;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lk0/f;

    .line 4
    .line 5
    new-instance v1, Lio/sentry/android/ndk/a;

    .line 6
    .line 7
    const/16 v2, 0xf

    .line 8
    .line 9
    invoke-direct {v1, v2, p0, p1}, Lio/sentry/android/ndk/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, v0, Lk0/f;->a:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter p1

    .line 15
    :try_start_0
    invoke-virtual {v0}, Lk0/f;->b()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Lio/sentry/android/ndk/a;->run()V

    .line 19
    .line 20
    .line 21
    monitor-exit p1

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v0
.end method
