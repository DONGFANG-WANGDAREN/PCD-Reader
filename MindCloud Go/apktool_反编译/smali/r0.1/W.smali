.class public final Lr0/W;
.super Lr0/a;
.source "SourceFile"


# instance fields
.field public A:Z

.field public B:Z

.field public C:LZ/z;

.field public D:LU/A;

.field public final r:LZ/g;

.field public final s:Lio/sentry/util/b;

.field public final t:Lg0/i;

.field public final u:Ln0/K;

.field public final v:I

.field public final w:LU/p;

.field public x:Z

.field public y:J

.field public z:Z


# direct methods
.method public constructor <init>(LU/A;LZ/g;Lio/sentry/util/b;Lg0/i;Ln0/K;ILU/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lr0/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/W;->D:LU/A;

    .line 5
    .line 6
    iput-object p2, p0, Lr0/W;->r:LZ/g;

    .line 7
    .line 8
    iput-object p3, p0, Lr0/W;->s:Lio/sentry/util/b;

    .line 9
    .line 10
    iput-object p4, p0, Lr0/W;->t:Lg0/i;

    .line 11
    .line 12
    iput-object p5, p0, Lr0/W;->u:Ln0/K;

    .line 13
    .line 14
    iput p6, p0, Lr0/W;->v:I

    .line 15
    .line 16
    iput-object p7, p0, Lr0/W;->w:LU/p;

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    iput-boolean p1, p0, Lr0/W;->x:Z

    .line 20
    .line 21
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    iput-wide p1, p0, Lr0/W;->y:J

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final b(Lr0/B;LC1/i;J)Lr0/z;
    .locals 15

    .line 1
    iget-object v0, p0, Lr0/W;->r:LZ/g;

    .line 2
    .line 3
    invoke-interface {v0}, LZ/g;->b()LZ/h;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    iget-object v0, p0, Lr0/W;->C:LZ/z;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v2, v0}, LZ/h;->r(LZ/z;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0}, Lr0/W;->k()LU/A;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v0, v0, LU/A;->b:LU/x;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    new-instance v1, Lr0/U;

    .line 24
    .line 25
    move-object v3, v1

    .line 26
    iget-object v1, v0, LU/x;->a:Landroid/net/Uri;

    .line 27
    .line 28
    iget-object v4, p0, Lr0/a;->q:Lc0/m;

    .line 29
    .line 30
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget-object v4, p0, Lr0/W;->s:Lio/sentry/util/b;

    .line 34
    .line 35
    iget-object v4, v4, Lio/sentry/util/b;->l:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v4, Lz0/r;

    .line 38
    .line 39
    move-object v5, v3

    .line 40
    new-instance v3, LC1/i;

    .line 41
    .line 42
    invoke-direct {v3, v4}, LC1/i;-><init>(Lz0/r;)V

    .line 43
    .line 44
    .line 45
    move-object v4, v5

    .line 46
    new-instance v5, Lg0/e;

    .line 47
    .line 48
    iget-object v6, p0, Lr0/a;->n:Lg0/e;

    .line 49
    .line 50
    iget-object v6, v6, Lg0/e;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    move-object/from16 v9, p1

    .line 54
    .line 55
    invoke-direct {v5, v6, v7, v9}, Lg0/e;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILr0/B;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual/range {p0 .. p1}, Lr0/a;->a(Lr0/B;)Lg0/e;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    iget-wide v9, v0, LU/x;->e:J

    .line 63
    .line 64
    invoke-static {v9, v10}, LX/G;->M(J)J

    .line 65
    .line 66
    .line 67
    move-result-wide v12

    .line 68
    const/4 v14, 0x0

    .line 69
    move-object v0, v4

    .line 70
    iget-object v4, p0, Lr0/W;->t:Lg0/i;

    .line 71
    .line 72
    iget-object v6, p0, Lr0/W;->u:Ln0/K;

    .line 73
    .line 74
    iget v10, p0, Lr0/W;->v:I

    .line 75
    .line 76
    iget-object v11, p0, Lr0/W;->w:LU/p;

    .line 77
    .line 78
    move-object v8, p0

    .line 79
    move-object/from16 v9, p2

    .line 80
    .line 81
    invoke-direct/range {v0 .. v14}, Lr0/U;-><init>(Landroid/net/Uri;LZ/h;LC1/i;Lg0/i;Lg0/e;Ln0/K;Lg0/e;Lr0/W;LC1/i;ILU/p;JLw0/a;)V

    .line 82
    .line 83
    .line 84
    return-object v0
.end method

.method public final declared-synchronized k()LU/A;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lr0/W;->D:LU/A;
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
    .locals 2

    .line 1
    iput-object p1, p0, Lr0/W;->C:LZ/z;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lr0/a;->q:Lc0/m;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lr0/W;->t:Lg0/i;

    .line 16
    .line 17
    invoke-interface {v1, p1, v0}, Lg0/i;->d(Landroid/os/Looper;Lc0/m;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v1}, Lg0/i;->a()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lr0/W;->x()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final q(Lr0/z;)V
    .locals 7

    .line 1
    check-cast p1, Lr0/U;

    .line 2
    .line 3
    iget-boolean v0, p1, Lr0/U;->H:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p1, Lr0/U;->E:[Lr0/b0;

    .line 9
    .line 10
    array-length v2, v0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v2, :cond_1

    .line 13
    .line 14
    aget-object v4, v0, v3

    .line 15
    .line 16
    invoke-virtual {v4}, Lr0/b0;->k()V

    .line 17
    .line 18
    .line 19
    iget-object v5, v4, Lr0/b0;->h:La3/b;

    .line 20
    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    iget-object v6, v4, Lr0/b0;->e:Lg0/e;

    .line 24
    .line 25
    invoke-virtual {v5, v6}, La3/b;->w(Lg0/e;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, v4, Lr0/b0;->h:La3/b;

    .line 29
    .line 30
    iput-object v1, v4, Lr0/b0;->g:LU/p;

    .line 31
    .line 32
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v0, p1, Lr0/U;->v:Lv0/n;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Lv0/n;->e(Lv0/l;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p1, Lr0/U;->A:Landroid/os/Handler;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iput-object v1, p1, Lr0/U;->B:Lr0/y;

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    iput-boolean v0, p1, Lr0/U;->Z:Z

    .line 49
    .line 50
    return-void
.end method

.method public final s()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/W;->t:Lg0/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lg0/i;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final declared-synchronized v(LU/A;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lr0/W;->D:LU/A;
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
    iget-wide v1, p0, Lr0/W;->y:J

    .line 4
    .line 5
    iget-boolean v3, p0, Lr0/W;->z:Z

    .line 6
    .line 7
    iget-boolean v4, p0, Lr0/W;->A:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Lr0/W;->k()LU/A;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    invoke-direct/range {v0 .. v5}, Lr0/g0;-><init>(JZZLU/A;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v1, p0, Lr0/W;->x:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    new-instance v1, Ln0/t;

    .line 21
    .line 22
    const/4 v2, 0x1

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

.method public final y(JLz0/y;Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lr0/W;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p3}, Lz0/y;->c()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p3}, Lz0/y;->c()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    xor-int/lit8 v0, v0, 0x1

    .line 17
    .line 18
    iput-boolean v0, p0, Lr0/W;->B:Z

    .line 19
    .line 20
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    cmp-long v0, p1, v0

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-wide p1, p0, Lr0/W;->y:J

    .line 30
    .line 31
    :cond_1
    invoke-interface {p3}, Lz0/y;->d()Z

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    iget-boolean v0, p0, Lr0/W;->x:Z

    .line 36
    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    iget-wide v0, p0, Lr0/W;->y:J

    .line 40
    .line 41
    cmp-long v0, v0, p1

    .line 42
    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    iget-boolean v0, p0, Lr0/W;->z:Z

    .line 46
    .line 47
    if-ne v0, p3, :cond_2

    .line 48
    .line 49
    iget-boolean v0, p0, Lr0/W;->A:Z

    .line 50
    .line 51
    if-ne v0, p4, :cond_2

    .line 52
    .line 53
    :goto_0
    return-void

    .line 54
    :cond_2
    iput-wide p1, p0, Lr0/W;->y:J

    .line 55
    .line 56
    iput-boolean p3, p0, Lr0/W;->z:Z

    .line 57
    .line 58
    iput-boolean p4, p0, Lr0/W;->A:Z

    .line 59
    .line 60
    const/4 p1, 0x0

    .line 61
    iput-boolean p1, p0, Lr0/W;->x:Z

    .line 62
    .line 63
    invoke-virtual {p0}, Lr0/W;->x()V

    .line 64
    .line 65
    .line 66
    return-void
.end method
