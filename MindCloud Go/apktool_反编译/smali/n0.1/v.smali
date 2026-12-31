.class public final Ln0/v;
.super Lr0/a;
.source "SourceFile"


# instance fields
.field public final r:Ln0/d;

.field public final s:Ljava/lang/String;

.field public final t:Landroid/net/Uri;

.field public final u:Ljavax/net/SocketFactory;

.field public v:J

.field public w:Z

.field public x:Z

.field public y:Z

.field public z:LU/A;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "media3.exoplayer.rtsp"

    .line 2
    .line 3
    invoke-static {v0}, LU/B;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(LU/A;Ln0/d;Ljavax/net/SocketFactory;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lr0/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln0/v;->z:LU/A;

    .line 5
    .line 6
    iput-object p2, p0, Ln0/v;->r:Ln0/d;

    .line 7
    .line 8
    const-string p2, "AndroidXMedia3/1.9.2"

    .line 9
    .line 10
    iput-object p2, p0, Ln0/v;->s:Ljava/lang/String;

    .line 11
    .line 12
    iget-object p1, p1, LU/A;->b:LU/x;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object p1, p1, LU/x;->a:Landroid/net/Uri;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    const-string v0, "rtspt"

    .line 26
    .line 27
    invoke-static {v0, p2}, Lk2/a;->p(Ljava/lang/String;Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-nez p2, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string v0, "rtsp"

    .line 37
    .line 38
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/4 v0, 0x5

    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :cond_1
    :goto_0
    iput-object p1, p0, Ln0/v;->t:Landroid/net/Uri;

    .line 62
    .line 63
    iput-object p3, p0, Ln0/v;->u:Ljavax/net/SocketFactory;

    .line 64
    .line 65
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    iput-wide p1, p0, Ln0/v;->v:J

    .line 71
    .line 72
    const/4 p1, 0x1

    .line 73
    iput-boolean p1, p0, Ln0/v;->y:Z

    .line 74
    .line 75
    return-void
.end method


# virtual methods
.method public final b(Lr0/B;LC1/i;J)Lr0/z;
    .locals 7

    .line 1
    new-instance v0, Ln0/s;

    .line 2
    .line 3
    new-instance v4, Lg3/n;

    .line 4
    .line 5
    const/16 p1, 0x11

    .line 6
    .line 7
    invoke-direct {v4, p1, p0}, Lg3/n;-><init>(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object v5, p0, Ln0/v;->s:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v6, p0, Ln0/v;->u:Ljavax/net/SocketFactory;

    .line 13
    .line 14
    iget-object v2, p0, Ln0/v;->r:Ln0/d;

    .line 15
    .line 16
    iget-object v3, p0, Ln0/v;->t:Landroid/net/Uri;

    .line 17
    .line 18
    move-object v1, p2

    .line 19
    invoke-direct/range {v0 .. v6}, Ln0/s;-><init>(LC1/i;Ln0/d;Landroid/net/Uri;Lg3/n;Ljava/lang/String;Ljavax/net/SocketFactory;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public final declared-synchronized k()LU/A;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ln0/v;->z:LU/A;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method public final m()V
    .locals 0

    .line 1
    return-void
.end method

.method public final o(LZ/z;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ln0/v;->x()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final q(Lr0/z;)V
    .locals 6

    .line 1
    check-cast p1, Ln0/s;

    .line 2
    .line 3
    iget-object v0, p1, Ln0/s;->o:Ljava/util/ArrayList;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x1

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ln0/r;

    .line 18
    .line 19
    iget-boolean v4, v2, Ln0/r;->e:Z

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v4, v2, Ln0/r;->b:Lv0/n;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-virtual {v4, v5}, Lv0/n;->e(Lv0/l;)V

    .line 28
    .line 29
    .line 30
    iget-object v4, v2, Ln0/r;->c:Lr0/b0;

    .line 31
    .line 32
    invoke-virtual {v4}, Lr0/b0;->D()V

    .line 33
    .line 34
    .line 35
    iput-boolean v3, v2, Ln0/r;->e:Z

    .line 36
    .line 37
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object v0, p1, Ln0/s;->n:Ln0/m;

    .line 41
    .line 42
    invoke-static {v0}, LX/G;->h(Ljava/io/Closeable;)V

    .line 43
    .line 44
    .line 45
    iput-boolean v3, p1, Ln0/s;->B:Z

    .line 46
    .line 47
    return-void
.end method

.method public final s()V
    .locals 0

    .line 1
    return-void
.end method

.method public final declared-synchronized v(LU/A;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Ln0/v;->z:LU/A;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public final x()V
    .locals 6

    .line 1
    new-instance v0, Lr0/g0;

    .line 2
    .line 3
    iget-wide v1, p0, Ln0/v;->v:J

    .line 4
    .line 5
    iget-boolean v3, p0, Ln0/v;->w:Z

    .line 6
    .line 7
    iget-boolean v4, p0, Ln0/v;->x:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Ln0/v;->k()LU/A;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    invoke-direct/range {v0 .. v5}, Lr0/g0;-><init>(JZZLU/A;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v1, p0, Ln0/v;->y:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    new-instance v1, Ln0/t;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, v0, v2}, Ln0/t;-><init>(LU/T;I)V

    .line 24
    .line 25
    .line 26
    move-object v0, v1

    .line 27
    :cond_0
    invoke-virtual {p0, v0}, Lr0/a;->p(LU/T;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
