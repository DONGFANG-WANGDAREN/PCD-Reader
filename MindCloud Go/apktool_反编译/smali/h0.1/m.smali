.class public final Lh0/m;
.super Lr0/a;
.source "SourceFile"


# instance fields
.field public A:LU/w;

.field public B:LZ/z;

.field public C:LU/A;

.field public final r:Lh0/c;

.field public final s:Lg3/n;

.field public final t:Ln1/k;

.field public final u:Lg0/i;

.field public final v:Ln0/K;

.field public final w:Z

.field public final x:I

.field public final y:Li0/c;

.field public final z:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "media3.exoplayer.hls"

    .line 2
    .line 3
    invoke-static {v0}, LU/B;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(LU/A;Lg3/n;Lh0/c;Ln1/k;Lg0/i;Ln0/K;Li0/c;JZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lr0/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh0/m;->C:LU/A;

    .line 5
    .line 6
    iget-object p1, p1, LU/A;->c:LU/w;

    .line 7
    .line 8
    iput-object p1, p0, Lh0/m;->A:LU/w;

    .line 9
    .line 10
    iput-object p2, p0, Lh0/m;->s:Lg3/n;

    .line 11
    .line 12
    iput-object p3, p0, Lh0/m;->r:Lh0/c;

    .line 13
    .line 14
    iput-object p4, p0, Lh0/m;->t:Ln1/k;

    .line 15
    .line 16
    iput-object p5, p0, Lh0/m;->u:Lg0/i;

    .line 17
    .line 18
    iput-object p6, p0, Lh0/m;->v:Ln0/K;

    .line 19
    .line 20
    iput-object p7, p0, Lh0/m;->y:Li0/c;

    .line 21
    .line 22
    iput-wide p8, p0, Lh0/m;->z:J

    .line 23
    .line 24
    iput-boolean p10, p0, Lh0/m;->w:Z

    .line 25
    .line 26
    iput p11, p0, Lh0/m;->x:I

    .line 27
    .line 28
    return-void
.end method

.method public static x(Ljava/util/List;J)Li0/g;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_2

    .line 8
    .line 9
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Li0/g;

    .line 14
    .line 15
    iget-wide v3, v2, Li0/j;->o:J

    .line 16
    .line 17
    cmp-long v5, v3, p1

    .line 18
    .line 19
    if-gtz v5, :cond_0

    .line 20
    .line 21
    iget-boolean v5, v2, Li0/g;->v:Z

    .line 22
    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    move-object v0, v2

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    cmp-long v2, v3, p1

    .line 28
    .line 29
    if-lez v2, :cond_1

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    :goto_2
    return-object v0
.end method


# virtual methods
.method public final b(Lr0/B;LC1/i;J)Lr0/z;
    .locals 14

    .line 1
    invoke-virtual/range {p0 .. p1}, Lr0/a;->a(Lr0/B;)Lg0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v8

    .line 5
    new-instance v6, Lg0/e;

    .line 6
    .line 7
    iget-object v0, p0, Lr0/a;->n:Lg0/e;

    .line 8
    .line 9
    iget-object v0, v0, Lg0/e;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v6, v0, v1, p1}, Lg0/e;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILr0/B;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lh0/l;

    .line 16
    .line 17
    iget-object v4, p0, Lh0/m;->B:LZ/z;

    .line 18
    .line 19
    iget-object v13, p0, Lr0/a;->q:Lc0/m;

    .line 20
    .line 21
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lh0/m;->r:Lh0/c;

    .line 25
    .line 26
    iget-object v2, p0, Lh0/m;->y:Li0/c;

    .line 27
    .line 28
    iget-object v3, p0, Lh0/m;->s:Lg3/n;

    .line 29
    .line 30
    iget-object v5, p0, Lh0/m;->u:Lg0/i;

    .line 31
    .line 32
    iget-object v7, p0, Lh0/m;->v:Ln0/K;

    .line 33
    .line 34
    iget-object v10, p0, Lh0/m;->t:Ln1/k;

    .line 35
    .line 36
    iget-boolean v11, p0, Lh0/m;->w:Z

    .line 37
    .line 38
    iget v12, p0, Lh0/m;->x:I

    .line 39
    .line 40
    move-object/from16 v9, p2

    .line 41
    .line 42
    invoke-direct/range {v0 .. v13}, Lh0/l;-><init>(Lh0/c;Li0/c;Lg3/n;LZ/z;Lg0/i;Lg0/e;Ln0/K;Lg0/e;LC1/i;Ln1/k;ZILc0/m;)V

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method public final declared-synchronized k()LU/A;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lh0/m;->C:LU/A;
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
    .locals 2

    .line 1
    iget-object v0, p0, Lh0/m;->y:Li0/c;

    .line 2
    .line 3
    iget-object v1, v0, Li0/c;->q:Lv0/n;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Lv0/n;->a()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v1, v0, Li0/c;->u:Landroid/net/Uri;

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    iget-object v0, v0, Li0/c;->n:Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Li0/b;

    .line 21
    .line 22
    iget-object v1, v0, Li0/b;->l:Lv0/n;

    .line 23
    .line 24
    invoke-virtual {v1}, Lv0/n;->a()V

    .line 25
    .line 26
    .line 27
    iget-object v0, v0, Li0/b;->t:Ljava/io/IOException;

    .line 28
    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    throw v0

    .line 33
    :cond_2
    :goto_0
    return-void
.end method

.method public final o(LZ/z;)V
    .locals 13

    .line 1
    iput-object p1, p0, Lh0/m;->B:LZ/z;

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
    iget-object v1, p0, Lh0/m;->u:Lg0/i;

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
    const/4 p1, 0x0

    .line 24
    invoke-virtual {p0, p1}, Lr0/a;->a(Lr0/B;)Lg0/e;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0}, Lh0/m;->k()LU/A;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v1, v1, LU/A;->b:LU/x;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget-object v3, v1, LU/x;->a:Landroid/net/Uri;

    .line 38
    .line 39
    iget-object v1, p0, Lh0/m;->y:Li0/c;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {p1}, LX/G;->o(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput-object p1, v1, Li0/c;->r:Landroid/os/Handler;

    .line 49
    .line 50
    iput-object v0, v1, Li0/c;->p:Lg0/e;

    .line 51
    .line 52
    iput-object p0, v1, Li0/c;->s:Lh0/m;

    .line 53
    .line 54
    sget-object v6, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 55
    .line 56
    const-string p1, "The uri must be set."

    .line 57
    .line 58
    invoke-static {v3, p1}, La/a;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance v2, LZ/k;

    .line 62
    .line 63
    const/4 v4, 0x1

    .line 64
    const/4 v5, 0x0

    .line 65
    const-wide/16 v7, 0x0

    .line 66
    .line 67
    const-wide/16 v9, -0x1

    .line 68
    .line 69
    const/4 v11, 0x0

    .line 70
    const/4 v12, 0x1

    .line 71
    invoke-direct/range {v2 .. v12}, LZ/k;-><init>(Landroid/net/Uri;I[BLjava/util/Map;JJLjava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    new-instance p1, Lv0/q;

    .line 75
    .line 76
    iget-object v0, v1, Li0/c;->k:Lg3/n;

    .line 77
    .line 78
    iget-object v0, v0, Lg3/n;->l:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, LZ/g;

    .line 81
    .line 82
    invoke-interface {v0}, LZ/g;->b()LZ/h;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iget-object v3, v1, Li0/c;->l:Li0/s;

    .line 87
    .line 88
    invoke-interface {v3}, Li0/s;->M()Lv0/p;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    const/4 v4, 0x4

    .line 93
    invoke-direct {p1, v0, v2, v4, v3}, Lv0/q;-><init>(LZ/h;LZ/k;ILv0/p;)V

    .line 94
    .line 95
    .line 96
    iget-object v0, v1, Li0/c;->q:Lv0/n;

    .line 97
    .line 98
    if-nez v0, :cond_0

    .line 99
    .line 100
    const/4 v0, 0x1

    .line 101
    goto :goto_0

    .line 102
    :cond_0
    const/4 v0, 0x0

    .line 103
    :goto_0
    invoke-static {v0}, La/a;->u(Z)V

    .line 104
    .line 105
    .line 106
    new-instance v0, Lv0/n;

    .line 107
    .line 108
    const-string v2, "DefaultHlsPlaylistTracker:MultivariantPlaylist"

    .line 109
    .line 110
    invoke-direct {v0, v2}, Lv0/n;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    iput-object v0, v1, Li0/c;->q:Lv0/n;

    .line 114
    .line 115
    iget-object v2, v1, Li0/c;->m:Ln0/K;

    .line 116
    .line 117
    iget v3, p1, Lv0/q;->m:I

    .line 118
    .line 119
    invoke-virtual {v2, v3}, Ln0/K;->j(I)I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    invoke-virtual {v0, p1, v1, v2}, Lv0/n;->f(Lv0/k;Lv0/i;I)V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public final q(Lr0/z;)V
    .locals 12

    .line 1
    check-cast p1, Lh0/l;

    .line 2
    .line 3
    iget-object v0, p1, Lh0/l;->l:Li0/c;

    .line 4
    .line 5
    iget-object v0, v0, Li0/c;->o:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    iget-object v0, p1, Lh0/l;->D:[Lh0/r;

    .line 11
    .line 12
    array-length v1, v0

    .line 13
    const/4 v2, 0x0

    .line 14
    move v3, v2

    .line 15
    :goto_0
    const/4 v4, 0x0

    .line 16
    if-ge v3, v1, :cond_3

    .line 17
    .line 18
    aget-object v5, v0, v3

    .line 19
    .line 20
    iget-boolean v6, v5, Lh0/r;->N:Z

    .line 21
    .line 22
    if-eqz v6, :cond_1

    .line 23
    .line 24
    iget-object v6, v5, Lh0/r;->F:[Lh0/q;

    .line 25
    .line 26
    array-length v7, v6

    .line 27
    move v8, v2

    .line 28
    :goto_1
    if-ge v8, v7, :cond_1

    .line 29
    .line 30
    aget-object v9, v6, v8

    .line 31
    .line 32
    invoke-virtual {v9}, Lr0/b0;->k()V

    .line 33
    .line 34
    .line 35
    iget-object v10, v9, Lr0/b0;->h:La3/b;

    .line 36
    .line 37
    if-eqz v10, :cond_0

    .line 38
    .line 39
    iget-object v11, v9, Lr0/b0;->e:Lg0/e;

    .line 40
    .line 41
    invoke-virtual {v10, v11}, La3/b;->w(Lg0/e;)V

    .line 42
    .line 43
    .line 44
    iput-object v4, v9, Lr0/b0;->h:La3/b;

    .line 45
    .line 46
    iput-object v4, v9, Lr0/b0;->g:LU/p;

    .line 47
    .line 48
    :cond_0
    add-int/lit8 v8, v8, 0x1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    iget-object v6, v5, Lh0/r;->n:Lh0/j;

    .line 52
    .line 53
    iget-object v7, v6, Lh0/j;->r:Lu0/r;

    .line 54
    .line 55
    invoke-interface {v7}, Lu0/r;->i()I

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    iget-object v8, v6, Lh0/j;->g:Li0/c;

    .line 60
    .line 61
    iget-object v9, v6, Lh0/j;->e:[Landroid/net/Uri;

    .line 62
    .line 63
    aget-object v7, v9, v7

    .line 64
    .line 65
    iget-object v8, v8, Li0/c;->n:Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-virtual {v8, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    check-cast v7, Li0/b;

    .line 72
    .line 73
    if-eqz v7, :cond_2

    .line 74
    .line 75
    iput-boolean v2, v7, Li0/b;->u:Z

    .line 76
    .line 77
    :cond_2
    iput-object v4, v6, Lh0/j;->n:Lr0/b;

    .line 78
    .line 79
    iget-object v6, v5, Lh0/r;->t:Lv0/n;

    .line 80
    .line 81
    invoke-virtual {v6, v5}, Lv0/n;->e(Lv0/l;)V

    .line 82
    .line 83
    .line 84
    iget-object v6, v5, Lh0/r;->B:Landroid/os/Handler;

    .line 85
    .line 86
    invoke-virtual {v6, v4}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    const/4 v4, 0x1

    .line 90
    iput-boolean v4, v5, Lh0/r;->R:Z

    .line 91
    .line 92
    iget-object v4, v5, Lh0/r;->C:Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 95
    .line 96
    .line 97
    add-int/lit8 v3, v3, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_3
    iput-object v4, p1, Lh0/l;->A:Lr0/y;

    .line 101
    .line 102
    return-void
.end method

.method public final s()V
    .locals 5

    .line 1
    iget-object v0, p0, Lh0/m;->y:Li0/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, v0, Li0/c;->u:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object v1, v0, Li0/c;->v:Li0/l;

    .line 7
    .line 8
    iput-object v1, v0, Li0/c;->t:Li0/o;

    .line 9
    .line 10
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    iput-wide v2, v0, Li0/c;->x:J

    .line 16
    .line 17
    iget-object v2, v0, Li0/c;->q:Lv0/n;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Lv0/n;->e(Lv0/l;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, v0, Li0/c;->q:Lv0/n;

    .line 23
    .line 24
    iget-object v2, v0, Li0/c;->n:Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Li0/b;

    .line 45
    .line 46
    iget-object v4, v4, Li0/b;->l:Lv0/n;

    .line 47
    .line 48
    invoke-virtual {v4, v1}, Lv0/n;->e(Lv0/l;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-object v3, v0, Li0/c;->r:Landroid/os/Handler;

    .line 53
    .line 54
    invoke-virtual {v3, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-object v1, v0, Li0/c;->r:Landroid/os/Handler;

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lh0/m;->u:Lg0/i;

    .line 63
    .line 64
    invoke-interface {v0}, Lg0/i;->release()V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final declared-synchronized v(LU/A;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lh0/m;->C:LU/A;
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

.method public final y(Li0/l;)V
    .locals 39

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-boolean v2, v1, Li0/l;->p:Z

    .line 6
    .line 7
    iget-boolean v3, v1, Li0/l;->g:Z

    .line 8
    .line 9
    iget-object v4, v1, Li0/l;->r:Lv2/I;

    .line 10
    .line 11
    iget-wide v5, v1, Li0/l;->u:J

    .line 12
    .line 13
    iget-wide v7, v1, Li0/l;->e:J

    .line 14
    .line 15
    iget v9, v1, Li0/l;->d:I

    .line 16
    .line 17
    iget-wide v10, v1, Li0/l;->h:J

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-static {v10, v11}, LX/G;->Z(J)J

    .line 22
    .line 23
    .line 24
    move-result-wide v14

    .line 25
    move-wide/from16 v19, v14

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-wide v19, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    :goto_0
    const/4 v2, 0x1

    .line 34
    const/4 v14, 0x2

    .line 35
    if-eq v9, v14, :cond_2

    .line 36
    .line 37
    if-ne v9, v2, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    :goto_1
    move-wide/from16 v17, v19

    .line 47
    .line 48
    :goto_2
    new-instance v32, LL1/g;

    .line 49
    .line 50
    iget-object v15, v0, Lh0/m;->y:Li0/c;

    .line 51
    .line 52
    const-wide v21, -0x7fffffffffffffffL    # -4.9E-324

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    iget-object v12, v15, Li0/c;->t:Li0/o;

    .line 58
    .line 59
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-direct/range {v32 .. v32}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    iget-boolean v12, v15, Li0/c;->w:Z

    .line 66
    .line 67
    const-wide/16 v23, 0x0

    .line 68
    .line 69
    if-eqz v12, :cond_12

    .line 70
    .line 71
    iget-object v12, v1, Li0/l;->v:Li0/k;

    .line 72
    .line 73
    iget-wide v14, v15, Li0/c;->x:J

    .line 74
    .line 75
    sub-long v25, v10, v14

    .line 76
    .line 77
    iget-boolean v14, v1, Li0/l;->o:Z

    .line 78
    .line 79
    if-eqz v14, :cond_3

    .line 80
    .line 81
    add-long v15, v25, v5

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_3
    move-wide/from16 v15, v21

    .line 85
    .line 86
    :goto_3
    iget-boolean v13, v1, Li0/l;->p:Z

    .line 87
    .line 88
    if-eqz v13, :cond_4

    .line 89
    .line 90
    move v13, v3

    .line 91
    iget-wide v2, v0, Lh0/m;->z:J

    .line 92
    .line 93
    invoke-static {v2, v3}, LX/G;->A(J)J

    .line 94
    .line 95
    .line 96
    move-result-wide v2

    .line 97
    invoke-static {v2, v3}, LX/G;->M(J)J

    .line 98
    .line 99
    .line 100
    move-result-wide v2

    .line 101
    add-long/2addr v10, v5

    .line 102
    sub-long/2addr v2, v10

    .line 103
    move-wide/from16 v35, v2

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_4
    move v13, v3

    .line 107
    move-wide/from16 v35, v23

    .line 108
    .line 109
    :goto_4
    iget-object v2, v0, Lh0/m;->A:LU/w;

    .line 110
    .line 111
    iget-wide v2, v2, LU/w;->a:J

    .line 112
    .line 113
    cmp-long v10, v2, v21

    .line 114
    .line 115
    if-eqz v10, :cond_5

    .line 116
    .line 117
    invoke-static {v2, v3}, LX/G;->M(J)J

    .line 118
    .line 119
    .line 120
    move-result-wide v2

    .line 121
    :goto_5
    move-wide/from16 v33, v2

    .line 122
    .line 123
    goto :goto_7

    .line 124
    :cond_5
    cmp-long v2, v7, v21

    .line 125
    .line 126
    if-eqz v2, :cond_6

    .line 127
    .line 128
    sub-long v2, v5, v7

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :cond_6
    iget-wide v2, v12, Li0/k;->d:J

    .line 132
    .line 133
    cmp-long v10, v2, v21

    .line 134
    .line 135
    if-eqz v10, :cond_7

    .line 136
    .line 137
    iget-wide v10, v1, Li0/l;->n:J

    .line 138
    .line 139
    cmp-long v10, v10, v21

    .line 140
    .line 141
    if-eqz v10, :cond_7

    .line 142
    .line 143
    goto :goto_6

    .line 144
    :cond_7
    iget-wide v2, v12, Li0/k;->c:J

    .line 145
    .line 146
    cmp-long v10, v2, v21

    .line 147
    .line 148
    if-eqz v10, :cond_8

    .line 149
    .line 150
    goto :goto_6

    .line 151
    :cond_8
    const-wide/16 v2, 0x3

    .line 152
    .line 153
    iget-wide v10, v1, Li0/l;->m:J

    .line 154
    .line 155
    mul-long/2addr v2, v10

    .line 156
    :goto_6
    add-long v2, v2, v35

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :goto_7
    add-long v37, v5, v35

    .line 160
    .line 161
    invoke-static/range {v33 .. v38}, LX/G;->k(JJJ)J

    .line 162
    .line 163
    .line 164
    move-result-wide v2

    .line 165
    invoke-virtual {v0}, Lh0/m;->k()LU/A;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    iget-object v5, v5, LU/A;->c:LU/w;

    .line 170
    .line 171
    iget v6, v5, LU/w;->d:F

    .line 172
    .line 173
    const v10, -0x800001

    .line 174
    .line 175
    .line 176
    cmpl-float v6, v6, v10

    .line 177
    .line 178
    const/4 v11, 0x0

    .line 179
    if-nez v6, :cond_9

    .line 180
    .line 181
    iget v5, v5, LU/w;->e:F

    .line 182
    .line 183
    cmpl-float v5, v5, v10

    .line 184
    .line 185
    if-nez v5, :cond_9

    .line 186
    .line 187
    iget-wide v5, v12, Li0/k;->c:J

    .line 188
    .line 189
    cmp-long v5, v5, v21

    .line 190
    .line 191
    if-nez v5, :cond_9

    .line 192
    .line 193
    iget-wide v5, v12, Li0/k;->d:J

    .line 194
    .line 195
    cmp-long v5, v5, v21

    .line 196
    .line 197
    if-nez v5, :cond_9

    .line 198
    .line 199
    const/4 v5, 0x1

    .line 200
    goto :goto_8

    .line 201
    :cond_9
    move v5, v11

    .line 202
    :goto_8
    iget-object v6, v0, Lh0/m;->A:LU/w;

    .line 203
    .line 204
    invoke-virtual {v6}, LU/w;->a()LU/v;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    invoke-static {v2, v3}, LX/G;->Z(J)J

    .line 209
    .line 210
    .line 211
    move-result-wide v2

    .line 212
    iput-wide v2, v6, LU/v;->a:J

    .line 213
    .line 214
    const/high16 v2, 0x3f800000    # 1.0f

    .line 215
    .line 216
    if-eqz v5, :cond_a

    .line 217
    .line 218
    move v3, v2

    .line 219
    goto :goto_9

    .line 220
    :cond_a
    iget-object v3, v0, Lh0/m;->A:LU/w;

    .line 221
    .line 222
    iget v3, v3, LU/w;->d:F

    .line 223
    .line 224
    :goto_9
    iput v3, v6, LU/v;->d:F

    .line 225
    .line 226
    if-eqz v5, :cond_b

    .line 227
    .line 228
    goto :goto_a

    .line 229
    :cond_b
    iget-object v2, v0, Lh0/m;->A:LU/w;

    .line 230
    .line 231
    iget v2, v2, LU/w;->e:F

    .line 232
    .line 233
    :goto_a
    iput v2, v6, LU/v;->e:F

    .line 234
    .line 235
    new-instance v2, LU/w;

    .line 236
    .line 237
    invoke-direct {v2, v6}, LU/w;-><init>(LU/v;)V

    .line 238
    .line 239
    .line 240
    iput-object v2, v0, Lh0/m;->A:LU/w;

    .line 241
    .line 242
    cmp-long v3, v7, v21

    .line 243
    .line 244
    if-eqz v3, :cond_c

    .line 245
    .line 246
    goto :goto_b

    .line 247
    :cond_c
    iget-wide v2, v2, LU/w;->a:J

    .line 248
    .line 249
    invoke-static {v2, v3}, LX/G;->M(J)J

    .line 250
    .line 251
    .line 252
    move-result-wide v2

    .line 253
    sub-long v7, v37, v2

    .line 254
    .line 255
    :goto_b
    if-eqz v13, :cond_d

    .line 256
    .line 257
    move-wide/from16 v23, v7

    .line 258
    .line 259
    :goto_c
    const/4 v13, 0x2

    .line 260
    goto :goto_e

    .line 261
    :cond_d
    iget-object v2, v1, Li0/l;->s:Lv2/I;

    .line 262
    .line 263
    invoke-static {v2, v7, v8}, Lh0/m;->x(Ljava/util/List;J)Li0/g;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    if-eqz v2, :cond_e

    .line 268
    .line 269
    iget-wide v2, v2, Li0/j;->o:J

    .line 270
    .line 271
    :goto_d
    move-wide/from16 v23, v2

    .line 272
    .line 273
    goto :goto_c

    .line 274
    :cond_e
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    if-eqz v2, :cond_f

    .line 279
    .line 280
    goto :goto_c

    .line 281
    :cond_f
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    const/4 v3, 0x1

    .line 286
    invoke-static {v4, v2, v3}, LX/G;->d(Ljava/util/List;Ljava/lang/Long;Z)I

    .line 287
    .line 288
    .line 289
    move-result v2

    .line 290
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    check-cast v2, Li0/i;

    .line 295
    .line 296
    iget-object v3, v2, Li0/i;->w:Lv2/I;

    .line 297
    .line 298
    invoke-static {v3, v7, v8}, Lh0/m;->x(Ljava/util/List;J)Li0/g;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    if-eqz v3, :cond_10

    .line 303
    .line 304
    iget-wide v2, v3, Li0/j;->o:J

    .line 305
    .line 306
    goto :goto_d

    .line 307
    :cond_10
    iget-wide v2, v2, Li0/j;->o:J

    .line 308
    .line 309
    goto :goto_d

    .line 310
    :goto_e
    if-ne v9, v13, :cond_11

    .line 311
    .line 312
    iget-boolean v2, v1, Li0/l;->f:Z

    .line 313
    .line 314
    if-eqz v2, :cond_11

    .line 315
    .line 316
    const/16 v31, 0x1

    .line 317
    .line 318
    :goto_f
    move-wide/from16 v21, v15

    .line 319
    .line 320
    goto :goto_10

    .line 321
    :cond_11
    move/from16 v31, v11

    .line 322
    .line 323
    goto :goto_f

    .line 324
    :goto_10
    new-instance v16, Lr0/g0;

    .line 325
    .line 326
    iget-wide v1, v1, Li0/l;->u:J

    .line 327
    .line 328
    const/16 v28, 0x1

    .line 329
    .line 330
    xor-int/lit8 v30, v14, 0x1

    .line 331
    .line 332
    invoke-virtual {v0}, Lh0/m;->k()LU/A;

    .line 333
    .line 334
    .line 335
    move-result-object v33

    .line 336
    iget-object v3, v0, Lh0/m;->A:LU/w;

    .line 337
    .line 338
    const/16 v29, 0x1

    .line 339
    .line 340
    move-object/from16 v34, v3

    .line 341
    .line 342
    move-wide/from16 v27, v23

    .line 343
    .line 344
    move-wide/from16 v23, v1

    .line 345
    .line 346
    invoke-direct/range {v16 .. v34}, Lr0/g0;-><init>(JJJJJJZZZLjava/lang/Object;LU/A;LU/w;)V

    .line 347
    .line 348
    .line 349
    :goto_11
    move-object/from16 v1, v16

    .line 350
    .line 351
    goto :goto_15

    .line 352
    :cond_12
    move v13, v3

    .line 353
    cmp-long v2, v7, v21

    .line 354
    .line 355
    if-eqz v2, :cond_16

    .line 356
    .line 357
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    if-eqz v2, :cond_13

    .line 362
    .line 363
    goto :goto_13

    .line 364
    :cond_13
    if-nez v13, :cond_15

    .line 365
    .line 366
    cmp-long v2, v7, v5

    .line 367
    .line 368
    if-nez v2, :cond_14

    .line 369
    .line 370
    goto :goto_12

    .line 371
    :cond_14
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    const/4 v3, 0x1

    .line 376
    invoke-static {v4, v2, v3}, LX/G;->d(Ljava/util/List;Ljava/lang/Long;Z)I

    .line 377
    .line 378
    .line 379
    move-result v2

    .line 380
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    check-cast v2, Li0/i;

    .line 385
    .line 386
    iget-wide v7, v2, Li0/j;->o:J

    .line 387
    .line 388
    :cond_15
    :goto_12
    move-wide/from16 v27, v7

    .line 389
    .line 390
    goto :goto_14

    .line 391
    :cond_16
    :goto_13
    move-wide/from16 v27, v23

    .line 392
    .line 393
    :goto_14
    new-instance v16, Lr0/g0;

    .line 394
    .line 395
    iget-wide v1, v1, Li0/l;->u:J

    .line 396
    .line 397
    invoke-virtual {v0}, Lh0/m;->k()LU/A;

    .line 398
    .line 399
    .line 400
    move-result-object v33

    .line 401
    const/16 v34, 0x0

    .line 402
    .line 403
    const-wide/16 v25, 0x0

    .line 404
    .line 405
    const/16 v29, 0x1

    .line 406
    .line 407
    const/16 v30, 0x0

    .line 408
    .line 409
    const/16 v31, 0x1

    .line 410
    .line 411
    move-wide/from16 v23, v1

    .line 412
    .line 413
    move-wide/from16 v21, v1

    .line 414
    .line 415
    invoke-direct/range {v16 .. v34}, Lr0/g0;-><init>(JJJJJJZZZLjava/lang/Object;LU/A;LU/w;)V

    .line 416
    .line 417
    .line 418
    goto :goto_11

    .line 419
    :goto_15
    invoke-virtual {v0, v1}, Lr0/a;->p(LU/T;)V

    .line 420
    .line 421
    .line 422
    return-void
.end method
