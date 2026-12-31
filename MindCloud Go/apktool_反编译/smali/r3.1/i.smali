.class public final Lr3/i;
.super LF0/e;
.source "SourceFile"


# instance fields
.field public final c:I

.field public final d:Ljava/util/HashMap;

.field public final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;ILjava/util/HashMap;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LF0/e;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lr3/i;->c:I

    .line 5
    .line 6
    iput-object p3, p0, Lr3/i;->d:Ljava/util/HashMap;

    .line 7
    .line 8
    iput-object p4, p0, Lr3/i;->e:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final e()LU/A;
    .locals 15

    .line 1
    new-instance v0, LU/s;

    .line 2
    .line 3
    invoke-direct {v0}, LU/s;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LU/b0;

    .line 7
    .line 8
    invoke-direct {v1}, LU/b0;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 12
    .line 13
    sget-object v7, Lv2/a0;->o:Lv2/a0;

    .line 14
    .line 15
    new-instance v1, LU/v;

    .line 16
    .line 17
    invoke-direct {v1}, LU/v;-><init>()V

    .line 18
    .line 19
    .line 20
    sget-object v14, LU/y;->a:LU/y;

    .line 21
    .line 22
    iget-object v2, p0, LF0/e;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v2, Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    iget v2, p0, Lr3/i;->c:I

    .line 31
    .line 32
    invoke-static {v2}, LM/i;->a(I)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const/4 v4, 0x1

    .line 37
    const/4 v5, 0x0

    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    const/4 v4, 0x2

    .line 41
    if-eq v2, v4, :cond_1

    .line 42
    .line 43
    const/4 v4, 0x3

    .line 44
    if-eq v2, v4, :cond_0

    .line 45
    .line 46
    move-object v2, v5

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const-string v2, "application/x-mpegURL"

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const-string v2, "application/dash+xml"

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    const-string v2, "application/vnd.ms-sstr+xml"

    .line 55
    .line 56
    :goto_0
    if-eqz v2, :cond_3

    .line 57
    .line 58
    move-object v4, v2

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    move-object v4, v5

    .line 61
    :goto_1
    const/4 v5, 0x0

    .line 62
    if-eqz v3, :cond_4

    .line 63
    .line 64
    new-instance v2, LU/x;

    .line 65
    .line 66
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    invoke-direct/range {v2 .. v9}, LU/x;-><init>(Landroid/net/Uri;Ljava/lang/String;Ld4/a;Ljava/util/List;Lv2/I;J)V

    .line 72
    .line 73
    .line 74
    move-object v11, v2

    .line 75
    goto :goto_2

    .line 76
    :cond_4
    move-object v11, v5

    .line 77
    :goto_2
    new-instance v8, LU/A;

    .line 78
    .line 79
    new-instance v10, LU/u;

    .line 80
    .line 81
    invoke-direct {v10, v0}, LU/t;-><init>(LU/s;)V

    .line 82
    .line 83
    .line 84
    new-instance v12, LU/w;

    .line 85
    .line 86
    invoke-direct {v12, v1}, LU/w;-><init>(LU/v;)V

    .line 87
    .line 88
    .line 89
    sget-object v13, LU/D;->B:LU/D;

    .line 90
    .line 91
    const-string v9, ""

    .line 92
    .line 93
    invoke-direct/range {v8 .. v14}, LU/A;-><init>(Ljava/lang/String;LU/u;LU/x;LU/w;LU/D;LU/y;)V

    .line 94
    .line 95
    .line 96
    return-object v8
.end method

.method public final f(Landroid/content/Context;)Lr0/A;
    .locals 4

    .line 1
    new-instance v0, LU0/e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LU0/e;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lr3/i;->d:Ljava/util/HashMap;

    .line 8
    .line 9
    iget-object v2, p0, Lr3/i;->e:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v2, v0, LU0/e;->o:Ljava/lang/Object;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    iput-boolean v2, v0, LU0/e;->m:Z

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    iget-object v2, v0, LU0/e;->n:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v2, LT2/d;

    .line 25
    .line 26
    monitor-enter v2

    .line 27
    const/4 v3, 0x0

    .line 28
    :try_start_0
    iput-object v3, v2, LT2/d;->m:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v3, v2, LT2/d;->l:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v3, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    .line 35
    .line 36
    .line 37
    iget-object v3, v2, LT2/d;->l:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v3, Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    monitor-exit v2

    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    throw p1

    .line 49
    :cond_0
    :goto_0
    new-instance v1, LT2/d;

    .line 50
    .line 51
    invoke-direct {v1, p1, v0}, LT2/d;-><init>(Landroid/content/Context;LU0/e;)V

    .line 52
    .line 53
    .line 54
    new-instance v0, Lr0/p;

    .line 55
    .line 56
    invoke-direct {v0, p1}, Lr0/p;-><init>(Landroid/content/Context;)V

    .line 57
    .line 58
    .line 59
    iput-object v1, v0, Lr0/p;->b:LT2/d;

    .line 60
    .line 61
    iget-object p1, v0, Lr0/p;->a:Ld2/o;

    .line 62
    .line 63
    iget-object v2, p1, Ld2/o;->e:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v2, LT2/d;

    .line 66
    .line 67
    if-eq v1, v2, :cond_1

    .line 68
    .line 69
    iput-object v1, p1, Ld2/o;->e:Ljava/lang/Object;

    .line 70
    .line 71
    iget-object v1, p1, Ld2/o;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 76
    .line 77
    .line 78
    iget-object p1, p1, Ld2/o;->d:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p1, Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 83
    .line 84
    .line 85
    :cond_1
    return-object v0
.end method
