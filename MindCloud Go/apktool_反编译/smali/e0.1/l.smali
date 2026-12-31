.class public final Le0/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/j;


# instance fields
.field public final a:Lv0/o;

.field public final b:LB2/b;

.field public final c:[I

.field public final d:I

.field public final e:LZ/h;

.field public final f:J

.field public final g:I

.field public final h:Le0/o;

.field public final i:[Le0/j;

.field public j:Lu0/r;

.field public k:Lf0/c;

.field public l:I

.field public m:Lr0/b;

.field public n:Z


# direct methods
.method public constructor <init>(LU/m;Lv0/o;Lf0/c;LB2/b;I[ILu0/r;ILZ/h;JIZLjava/util/ArrayList;Le0/o;)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move/from16 v4, p5

    move-object/from16 v5, p7

    move/from16 v6, p8

    .line 1
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v7, p2

    .line 2
    iput-object v7, v0, Le0/l;->a:Lv0/o;

    .line 3
    iput-object v2, v0, Le0/l;->k:Lf0/c;

    .line 4
    iput-object v3, v0, Le0/l;->b:LB2/b;

    move-object/from16 v7, p6

    .line 5
    iput-object v7, v0, Le0/l;->c:[I

    .line 6
    iput-object v5, v0, Le0/l;->j:Lu0/r;

    .line 7
    iput v6, v0, Le0/l;->d:I

    move-object/from16 v7, p9

    .line 8
    iput-object v7, v0, Le0/l;->e:LZ/h;

    .line 9
    iput v4, v0, Le0/l;->l:I

    move-wide/from16 v7, p10

    .line 10
    iput-wide v7, v0, Le0/l;->f:J

    move/from16 v7, p12

    .line 11
    iput v7, v0, Le0/l;->g:I

    move-object/from16 v13, p15

    .line 12
    iput-object v13, v0, Le0/l;->h:Le0/o;

    .line 13
    invoke-virtual {v2, v4}, Lf0/c;->d(I)J

    move-result-wide v14

    .line 14
    invoke-virtual {v0}, Le0/l;->h()Ljava/util/ArrayList;

    move-result-object v2

    .line 15
    invoke-interface {v5}, Lu0/r;->length()I

    move-result v4

    new-array v4, v4, [Le0/j;

    iput-object v4, v0, Le0/l;->i:[Le0/j;

    const/4 v4, 0x0

    move v7, v4

    .line 16
    :goto_0
    iget-object v8, v0, Le0/l;->i:[Le0/j;

    array-length v8, v8

    if-ge v7, v8, :cond_b

    .line 17
    invoke-interface {v5, v7}, Lu0/r;->e(I)I

    move-result v8

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lf0/m;

    .line 18
    iget-object v9, v8, Lf0/m;->l:Lv2/I;

    invoke-virtual {v3, v9}, LB2/b;->m(Ljava/util/List;)Lf0/b;

    move-result-object v9

    .line 19
    iget-object v10, v0, Le0/l;->i:[Le0/j;

    new-instance v16, Le0/j;

    if-eqz v9, :cond_0

    :goto_1
    move-object/from16 v17, v9

    goto :goto_2

    .line 20
    :cond_0
    iget-object v9, v8, Lf0/m;->l:Lv2/I;

    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lf0/b;

    goto :goto_1

    :goto_2
    iget-object v9, v8, Lf0/m;->k:LU/p;

    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    iget-object v11, v9, LU/p;->m:Ljava/lang/String;

    .line 23
    invoke-static {v11}, LU/G;->l(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_2

    .line 24
    iget-boolean v11, v1, LU/m;->a:Z

    if-nez v11, :cond_1

    const/4 v9, 0x0

    move/from16 v19, v7

    move-object v4, v8

    move-object/from16 v18, v10

    :goto_3
    move-object v12, v9

    move-wide v8, v14

    goto/16 :goto_9

    .line 25
    :cond_1
    new-instance v11, LW0/h;

    iget-object v12, v1, LU/m;->b:Ljava/lang/Object;

    check-cast v12, LL1/g;

    .line 26
    invoke-virtual {v12, v9}, LL1/g;->m(LU/p;)LW0/l;

    move-result-object v12

    invoke-direct {v11, v12, v9}, LW0/h;-><init>(LW0/l;LU/p;)V

    :goto_4
    move/from16 v19, v7

    move-object v4, v8

    move-object v0, v9

    move-object/from16 v18, v10

    goto/16 :goto_8

    :cond_2
    const/4 v12, 0x1

    if-nez v11, :cond_3

    goto :goto_5

    .line 27
    :cond_3
    const-string v4, "video/webm"

    invoke-virtual {v11, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4

    const-string v4, "audio/webm"

    .line 28
    invoke-virtual {v11, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4

    const-string v4, "application/webm"

    .line 29
    invoke-virtual {v11, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4

    const-string v4, "video/x-matroska"

    .line 30
    invoke-virtual {v11, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4

    const-string v4, "audio/x-matroska"

    .line 31
    invoke-virtual {v11, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4

    const-string v4, "application/x-matroska"

    .line 32
    invoke-virtual {v11, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_5

    :cond_4
    move/from16 v19, v7

    move-object v4, v8

    move-object v0, v9

    move-object/from16 v18, v10

    goto :goto_7

    .line 33
    :cond_5
    :goto_5
    const-string v4, "image/jpeg"

    invoke-static {v11, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    .line 34
    new-instance v11, LD0/a;

    invoke-direct {v11, v12}, LD0/a;-><init>(I)V

    goto :goto_4

    .line 35
    :cond_6
    const-string v4, "image/png"

    invoke-static {v11, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7

    .line 36
    new-instance v11, LD0/a;

    const/4 v4, 0x1

    const/4 v12, 0x0

    invoke-direct {v11, v4, v12}, LD0/a;-><init>(IB)V

    goto :goto_4

    :cond_7
    if-eqz p13, :cond_8

    const/4 v4, 0x4

    goto :goto_6

    :cond_8
    const/4 v4, 0x0

    .line 37
    :goto_6
    iget-boolean v11, v1, LU/m;->a:Z

    if-nez v11, :cond_9

    or-int/lit8 v4, v4, 0x20

    :cond_9
    move v11, v7

    .line 38
    new-instance v7, LT0/o;

    iget-object v12, v1, LU/m;->b:Ljava/lang/Object;

    check-cast v12, LL1/g;

    move-object/from16 v18, v10

    const/4 v10, 0x0

    move/from16 v19, v11

    const/4 v11, 0x0

    move-object v0, v9

    move v9, v4

    move-object v4, v8

    move-object v8, v12

    move-object/from16 v12, p14

    invoke-direct/range {v7 .. v13}, LT0/o;-><init>(LW0/j;ILX/E;LT0/x;Ljava/util/List;Le0/o;)V

    move-object v11, v7

    goto :goto_8

    .line 39
    :goto_7
    iget-boolean v7, v1, LU/m;->a:Z

    if-nez v7, :cond_a

    const/4 v12, 0x3

    .line 40
    :cond_a
    new-instance v11, LR0/f;

    iget-object v7, v1, LU/m;->b:Ljava/lang/Object;

    check-cast v7, LL1/g;

    invoke-direct {v11, v7, v12}, LR0/f;-><init>(LW0/j;I)V

    .line 41
    :goto_8
    new-instance v9, Ls0/e;

    invoke-direct {v9, v11, v6, v0}, Ls0/e;-><init>(Lz0/o;ILU/p;)V

    goto/16 :goto_3

    :goto_9
    const-wide/16 v13, 0x0

    .line 42
    invoke-virtual {v4}, Lf0/m;->d()Le0/i;

    move-result-object v15

    move-object v10, v4

    move-object/from16 v7, v16

    move-object/from16 v11, v17

    invoke-direct/range {v7 .. v15}, Le0/j;-><init>(JLf0/m;Lf0/b;Ls0/e;JLe0/i;)V

    aput-object v7, v18, v19

    add-int/lit8 v7, v19, 0x1

    move-object/from16 v0, p0

    move-object/from16 v13, p15

    move-wide v14, v8

    const/4 v4, 0x0

    goto/16 :goto_0

    :cond_b
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Le0/l;->m:Lr0/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Le0/l;->a:Lv0/o;

    .line 6
    .line 7
    invoke-interface {v0}, Lv0/o;->a()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    throw v0
.end method

.method public final b(JLb0/o0;)J
    .locals 19

    .line 1
    move-wide/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v7, p0

    .line 4
    .line 5
    iget-object v0, v7, Le0/l;->i:[Le0/j;

    .line 6
    .line 7
    array-length v3, v0

    .line 8
    const/4 v4, 0x0

    .line 9
    :goto_0
    if-ge v4, v3, :cond_4

    .line 10
    .line 11
    aget-object v5, v0, v4

    .line 12
    .line 13
    iget-object v6, v5, Le0/j;->d:Le0/i;

    .line 14
    .line 15
    iget-wide v8, v5, Le0/j;->f:J

    .line 16
    .line 17
    iget-object v10, v5, Le0/j;->d:Le0/i;

    .line 18
    .line 19
    if-eqz v6, :cond_3

    .line 20
    .line 21
    invoke-virtual {v5}, Le0/j;->c()J

    .line 22
    .line 23
    .line 24
    move-result-wide v11

    .line 25
    const-wide/16 v13, 0x0

    .line 26
    .line 27
    cmp-long v6, v11, v13

    .line 28
    .line 29
    if-nez v6, :cond_0

    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_0
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iget-wide v3, v5, Le0/j;->e:J

    .line 36
    .line 37
    invoke-interface {v10, v1, v2, v3, v4}, Le0/i;->b(JJ)J

    .line 38
    .line 39
    .line 40
    move-result-wide v3

    .line 41
    add-long/2addr v3, v8

    .line 42
    move-wide v13, v3

    .line 43
    invoke-virtual {v5, v13, v14}, Le0/j;->e(J)J

    .line 44
    .line 45
    .line 46
    move-result-wide v3

    .line 47
    cmp-long v0, v3, v1

    .line 48
    .line 49
    if-gez v0, :cond_2

    .line 50
    .line 51
    const-wide/16 v15, -0x1

    .line 52
    .line 53
    cmp-long v0, v11, v15

    .line 54
    .line 55
    const-wide/16 v15, 0x1

    .line 56
    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-interface {v10}, Le0/i;->v()J

    .line 63
    .line 64
    .line 65
    move-result-wide v17

    .line 66
    add-long v17, v17, v8

    .line 67
    .line 68
    add-long v17, v17, v11

    .line 69
    .line 70
    sub-long v17, v17, v15

    .line 71
    .line 72
    cmp-long v0, v13, v17

    .line 73
    .line 74
    if-gez v0, :cond_2

    .line 75
    .line 76
    :cond_1
    add-long v8, v13, v15

    .line 77
    .line 78
    invoke-virtual {v5, v8, v9}, Le0/j;->e(J)J

    .line 79
    .line 80
    .line 81
    move-result-wide v5

    .line 82
    :goto_1
    move-object/from16 v0, p3

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    move-wide v5, v3

    .line 86
    goto :goto_1

    .line 87
    :goto_2
    invoke-virtual/range {v0 .. v6}, Lb0/o0;->a(JJJ)J

    .line 88
    .line 89
    .line 90
    move-result-wide v0

    .line 91
    return-wide v0

    .line 92
    :cond_3
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 93
    .line 94
    move-wide/from16 v1, p1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_4
    return-wide p1
.end method

.method public final c(JLs0/f;Ljava/util/List;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Le0/l;->m:Lr0/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    iget-object v0, p0, Le0/l;->j:Lu0/r;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2, p3, p4}, Lu0/r;->h(JLs0/f;Ljava/util/List;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final d(Ls0/f;)V
    .locals 13

    .line 1
    instance-of v0, p1, Ls0/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Ls0/l;

    .line 7
    .line 8
    iget-object v1, p0, Le0/l;->j:Lu0/r;

    .line 9
    .line 10
    iget-object v0, v0, Ls0/f;->n:LU/p;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lu0/r;->r(LU/p;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Le0/l;->i:[Le0/j;

    .line 17
    .line 18
    aget-object v2, v1, v0

    .line 19
    .line 20
    iget-object v3, v2, Le0/j;->d:Le0/i;

    .line 21
    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    iget-object v3, v2, Le0/j;->a:Ls0/e;

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3}, Ls0/e;->a()Lz0/k;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    new-instance v12, LH0/c;

    .line 36
    .line 37
    iget-object v7, v2, Le0/j;->b:Lf0/m;

    .line 38
    .line 39
    iget-wide v4, v7, Lf0/m;->m:J

    .line 40
    .line 41
    const/4 v6, 0x1

    .line 42
    invoke-direct {v12, v3, v4, v5, v6}, LH0/c;-><init>(Ljava/lang/Object;JI)V

    .line 43
    .line 44
    .line 45
    new-instance v4, Le0/j;

    .line 46
    .line 47
    iget-wide v5, v2, Le0/j;->e:J

    .line 48
    .line 49
    iget-object v8, v2, Le0/j;->c:Lf0/b;

    .line 50
    .line 51
    iget-object v9, v2, Le0/j;->a:Ls0/e;

    .line 52
    .line 53
    iget-wide v10, v2, Le0/j;->f:J

    .line 54
    .line 55
    invoke-direct/range {v4 .. v12}, Le0/j;-><init>(JLf0/m;Lf0/b;Ls0/e;JLe0/i;)V

    .line 56
    .line 57
    .line 58
    aput-object v4, v1, v0

    .line 59
    .line 60
    :cond_0
    iget-object v0, p0, Le0/l;->h:Le0/o;

    .line 61
    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    iget-wide v1, v0, Le0/o;->d:J

    .line 65
    .line 66
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    cmp-long v3, v1, v3

    .line 72
    .line 73
    if-eqz v3, :cond_1

    .line 74
    .line 75
    iget-wide v3, p1, Ls0/f;->r:J

    .line 76
    .line 77
    cmp-long v1, v3, v1

    .line 78
    .line 79
    if-lez v1, :cond_2

    .line 80
    .line 81
    :cond_1
    iget-wide v1, p1, Ls0/f;->r:J

    .line 82
    .line 83
    iput-wide v1, v0, Le0/o;->d:J

    .line 84
    .line 85
    :cond_2
    iget-object p1, v0, Le0/o;->e:Le0/p;

    .line 86
    .line 87
    const/4 v0, 0x1

    .line 88
    iput-boolean v0, p1, Le0/p;->q:Z

    .line 89
    .line 90
    :cond_3
    return-void
.end method

.method public final e(Ls0/f;ZLD/b;Ln0/K;)Z
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    goto/16 :goto_7

    .line 5
    .line 6
    :cond_0
    const/4 p2, 0x1

    .line 7
    iget-object v1, p0, Le0/l;->h:Le0/o;

    .line 8
    .line 9
    if-eqz v1, :cond_5

    .line 10
    .line 11
    iget-wide v2, v1, Le0/o;->d:J

    .line 12
    .line 13
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    cmp-long v4, v2, v4

    .line 19
    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    iget-wide v4, p1, Ls0/f;->q:J

    .line 23
    .line 24
    cmp-long v2, v2, v4

    .line 25
    .line 26
    if-gez v2, :cond_1

    .line 27
    .line 28
    move v2, p2

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move v2, v0

    .line 31
    :goto_0
    iget-object v1, v1, Le0/o;->e:Le0/p;

    .line 32
    .line 33
    iget-object v3, v1, Le0/p;->p:Lf0/c;

    .line 34
    .line 35
    iget-boolean v3, v3, Lf0/c;->d:Z

    .line 36
    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    iget-boolean v3, v1, Le0/p;->r:Z

    .line 41
    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    goto/16 :goto_6

    .line 45
    .line 46
    :cond_3
    if-eqz v2, :cond_5

    .line 47
    .line 48
    iget-boolean p1, v1, Le0/p;->q:Z

    .line 49
    .line 50
    if-nez p1, :cond_4

    .line 51
    .line 52
    goto/16 :goto_6

    .line 53
    .line 54
    :cond_4
    iput-boolean p2, v1, Le0/p;->r:Z

    .line 55
    .line 56
    iput-boolean v0, v1, Le0/p;->q:Z

    .line 57
    .line 58
    iget-object p1, v1, Le0/p;->l:Le0/d;

    .line 59
    .line 60
    iget-object p1, p1, Le0/d;->k:Le0/h;

    .line 61
    .line 62
    iget-object p3, p1, Le0/h;->N:Landroid/os/Handler;

    .line 63
    .line 64
    iget-object p4, p1, Le0/h;->G:Le0/c;

    .line 65
    .line 66
    invoke-virtual {p3, p4}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Le0/h;->D()V

    .line 70
    .line 71
    .line 72
    return p2

    .line 73
    :cond_5
    :goto_1
    iget-object v1, p0, Le0/l;->k:Lf0/c;

    .line 74
    .line 75
    iget-boolean v1, v1, Lf0/c;->d:Z

    .line 76
    .line 77
    iget-object v2, p0, Le0/l;->i:[Le0/j;

    .line 78
    .line 79
    if-nez v1, :cond_6

    .line 80
    .line 81
    instance-of v1, p1, Ls0/m;

    .line 82
    .line 83
    if-eqz v1, :cond_6

    .line 84
    .line 85
    iget-object v1, p3, LD/b;->m:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v1, Ljava/io/IOException;

    .line 88
    .line 89
    instance-of v3, v1, LZ/u;

    .line 90
    .line 91
    if-eqz v3, :cond_6

    .line 92
    .line 93
    check-cast v1, LZ/u;

    .line 94
    .line 95
    iget v1, v1, LZ/u;->m:I

    .line 96
    .line 97
    const/16 v3, 0x194

    .line 98
    .line 99
    if-ne v1, v3, :cond_6

    .line 100
    .line 101
    iget-object v1, p0, Le0/l;->j:Lu0/r;

    .line 102
    .line 103
    iget-object v3, p1, Ls0/f;->n:LU/p;

    .line 104
    .line 105
    invoke-interface {v1, v3}, Lu0/r;->r(LU/p;)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    aget-object v1, v2, v1

    .line 110
    .line 111
    invoke-virtual {v1}, Le0/j;->c()J

    .line 112
    .line 113
    .line 114
    move-result-wide v3

    .line 115
    const-wide/16 v5, -0x1

    .line 116
    .line 117
    cmp-long v5, v3, v5

    .line 118
    .line 119
    if-eqz v5, :cond_6

    .line 120
    .line 121
    const-wide/16 v5, 0x0

    .line 122
    .line 123
    cmp-long v5, v3, v5

    .line 124
    .line 125
    if-eqz v5, :cond_6

    .line 126
    .line 127
    iget-object v5, v1, Le0/j;->d:Le0/i;

    .line 128
    .line 129
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    invoke-interface {v5}, Le0/i;->v()J

    .line 133
    .line 134
    .line 135
    move-result-wide v5

    .line 136
    iget-wide v7, v1, Le0/j;->f:J

    .line 137
    .line 138
    add-long/2addr v5, v7

    .line 139
    add-long/2addr v5, v3

    .line 140
    const-wide/16 v3, 0x1

    .line 141
    .line 142
    sub-long/2addr v5, v3

    .line 143
    move-object v1, p1

    .line 144
    check-cast v1, Ls0/m;

    .line 145
    .line 146
    invoke-virtual {v1}, Ls0/m;->a()J

    .line 147
    .line 148
    .line 149
    move-result-wide v3

    .line 150
    cmp-long v1, v3, v5

    .line 151
    .line 152
    if-lez v1, :cond_6

    .line 153
    .line 154
    iput-boolean p2, p0, Le0/l;->n:Z

    .line 155
    .line 156
    return p2

    .line 157
    :cond_6
    iget-object v1, p0, Le0/l;->j:Lu0/r;

    .line 158
    .line 159
    iget-object v3, p1, Ls0/f;->n:LU/p;

    .line 160
    .line 161
    invoke-interface {v1, v3}, Lu0/r;->r(LU/p;)I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    aget-object v1, v2, v1

    .line 166
    .line 167
    iget-object v2, v1, Le0/j;->b:Lf0/m;

    .line 168
    .line 169
    iget-object v3, v1, Le0/j;->c:Lf0/b;

    .line 170
    .line 171
    iget-object v2, v2, Lf0/m;->l:Lv2/I;

    .line 172
    .line 173
    iget-object v4, p0, Le0/l;->b:LB2/b;

    .line 174
    .line 175
    invoke-virtual {v4, v2}, LB2/b;->m(Ljava/util/List;)Lf0/b;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    if-eqz v2, :cond_7

    .line 180
    .line 181
    invoke-virtual {v3, v2}, Lf0/b;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-nez v2, :cond_7

    .line 186
    .line 187
    goto/16 :goto_6

    .line 188
    .line 189
    :cond_7
    iget-object v2, p0, Le0/l;->j:Lu0/r;

    .line 190
    .line 191
    iget-object v1, v1, Le0/j;->b:Lf0/m;

    .line 192
    .line 193
    iget-object v1, v1, Lf0/m;->l:Lv2/I;

    .line 194
    .line 195
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 196
    .line 197
    .line 198
    move-result-wide v5

    .line 199
    invoke-interface {v2}, Lu0/r;->length()I

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    move v8, v0

    .line 204
    move v9, v8

    .line 205
    :goto_2
    if-ge v8, v7, :cond_9

    .line 206
    .line 207
    invoke-interface {v2, v5, v6, v8}, Lu0/r;->q(JI)Z

    .line 208
    .line 209
    .line 210
    move-result v10

    .line 211
    if-eqz v10, :cond_8

    .line 212
    .line 213
    add-int/lit8 v9, v9, 0x1

    .line 214
    .line 215
    :cond_8
    add-int/lit8 v8, v8, 0x1

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_9
    new-instance v2, Ljava/util/HashSet;

    .line 219
    .line 220
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 221
    .line 222
    .line 223
    move v5, v0

    .line 224
    :goto_3
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 225
    .line 226
    .line 227
    move-result v6

    .line 228
    if-ge v5, v6, :cond_a

    .line 229
    .line 230
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    check-cast v6, Lf0/b;

    .line 235
    .line 236
    iget v6, v6, Lf0/b;->c:I

    .line 237
    .line 238
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object v6

    .line 242
    invoke-virtual {v2, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    add-int/lit8 v5, v5, 0x1

    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_a
    invoke-virtual {v2}, Ljava/util/HashSet;->size()I

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    new-instance v5, Lv0/h;

    .line 253
    .line 254
    new-instance v6, Ljava/util/HashSet;

    .line 255
    .line 256
    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v4, v1}, LB2/b;->d(Ljava/util/List;)Ljava/util/ArrayList;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    move v8, v0

    .line 264
    :goto_4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 265
    .line 266
    .line 267
    move-result v10

    .line 268
    if-ge v8, v10, :cond_b

    .line 269
    .line 270
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v10

    .line 274
    check-cast v10, Lf0/b;

    .line 275
    .line 276
    iget v10, v10, Lf0/b;->c:I

    .line 277
    .line 278
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 279
    .line 280
    .line 281
    move-result-object v10

    .line 282
    invoke-virtual {v6, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    add-int/lit8 v8, v8, 0x1

    .line 286
    .line 287
    goto :goto_4

    .line 288
    :cond_b
    invoke-virtual {v6}, Ljava/util/HashSet;->size()I

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    sub-int v1, v2, v1

    .line 293
    .line 294
    invoke-direct {v5, v2, v1, v7, v9}, Lv0/h;-><init>(IIII)V

    .line 295
    .line 296
    .line 297
    const/4 v1, 0x2

    .line 298
    invoke-virtual {v5, v1}, Lv0/h;->a(I)Z

    .line 299
    .line 300
    .line 301
    move-result v2

    .line 302
    if-nez v2, :cond_c

    .line 303
    .line 304
    invoke-virtual {v5, p2}, Lv0/h;->a(I)Z

    .line 305
    .line 306
    .line 307
    move-result v2

    .line 308
    if-nez v2, :cond_c

    .line 309
    .line 310
    goto/16 :goto_7

    .line 311
    .line 312
    :cond_c
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 313
    .line 314
    .line 315
    invoke-static {v5, p3}, Ln0/K;->i(Lv0/h;LD/b;)Lh1/e;

    .line 316
    .line 317
    .line 318
    move-result-object p3

    .line 319
    if-eqz p3, :cond_12

    .line 320
    .line 321
    iget-wide v6, p3, Lh1/e;->b:J

    .line 322
    .line 323
    iget p3, p3, Lh1/e;->a:I

    .line 324
    .line 325
    invoke-virtual {v5, p3}, Lv0/h;->a(I)Z

    .line 326
    .line 327
    .line 328
    move-result p4

    .line 329
    if-nez p4, :cond_d

    .line 330
    .line 331
    goto :goto_7

    .line 332
    :cond_d
    if-ne p3, v1, :cond_e

    .line 333
    .line 334
    iget-object p2, p0, Le0/l;->j:Lu0/r;

    .line 335
    .line 336
    iget-object p1, p1, Ls0/f;->n:LU/p;

    .line 337
    .line 338
    invoke-interface {p2, p1}, Lu0/r;->r(LU/p;)I

    .line 339
    .line 340
    .line 341
    move-result p1

    .line 342
    invoke-interface {p2, v6, v7, p1}, Lu0/r;->f(JI)Z

    .line 343
    .line 344
    .line 345
    move-result p1

    .line 346
    return p1

    .line 347
    :cond_e
    if-ne p3, p2, :cond_12

    .line 348
    .line 349
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 350
    .line 351
    .line 352
    move-result-wide p3

    .line 353
    add-long/2addr p3, v6

    .line 354
    iget-object p1, v3, Lf0/b;->b:Ljava/lang/String;

    .line 355
    .line 356
    iget-object v0, v4, LB2/b;->l:Ljava/lang/Object;

    .line 357
    .line 358
    check-cast v0, Ljava/util/HashMap;

    .line 359
    .line 360
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v1

    .line 364
    if-eqz v1, :cond_f

    .line 365
    .line 366
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    check-cast v1, Ljava/lang/Long;

    .line 371
    .line 372
    sget-object v2, LX/G;->a:Ljava/lang/String;

    .line 373
    .line 374
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 375
    .line 376
    .line 377
    move-result-wide v1

    .line 378
    invoke-static {p3, p4, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 379
    .line 380
    .line 381
    move-result-wide v1

    .line 382
    goto :goto_5

    .line 383
    :cond_f
    move-wide v1, p3

    .line 384
    :goto_5
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    iget p1, v3, Lf0/b;->c:I

    .line 392
    .line 393
    const/high16 v0, -0x80000000

    .line 394
    .line 395
    if-eq p1, v0, :cond_11

    .line 396
    .line 397
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 398
    .line 399
    .line 400
    move-result-object p1

    .line 401
    iget-object v0, v4, LB2/b;->m:Ljava/lang/Object;

    .line 402
    .line 403
    check-cast v0, Ljava/util/HashMap;

    .line 404
    .line 405
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v1

    .line 409
    if-eqz v1, :cond_10

    .line 410
    .line 411
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    check-cast v1, Ljava/lang/Long;

    .line 416
    .line 417
    sget-object v2, LX/G;->a:Ljava/lang/String;

    .line 418
    .line 419
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 420
    .line 421
    .line 422
    move-result-wide v1

    .line 423
    invoke-static {p3, p4, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 424
    .line 425
    .line 426
    move-result-wide p3

    .line 427
    :cond_10
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 428
    .line 429
    .line 430
    move-result-object p3

    .line 431
    invoke-virtual {v0, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    :cond_11
    :goto_6
    return p2

    .line 435
    :cond_12
    :goto_7
    return v0
.end method

.method public final f(Lb0/P;JLjava/util/List;LU/m;)V
    .locals 62

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v3, p5

    .line 6
    .line 7
    iget-object v4, v0, Le0/l;->m:Lr0/b;

    .line 8
    .line 9
    if-eqz v4, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    move-object/from16 v4, p1

    .line 14
    .line 15
    iget-wide v5, v4, Lb0/P;->a:J

    .line 16
    .line 17
    sub-long v7, v1, v5

    .line 18
    .line 19
    iget-object v4, v0, Le0/l;->k:Lf0/c;

    .line 20
    .line 21
    iget-wide v9, v4, Lf0/c;->a:J

    .line 22
    .line 23
    invoke-static {v9, v10}, LX/G;->M(J)J

    .line 24
    .line 25
    .line 26
    move-result-wide v9

    .line 27
    iget-object v4, v0, Le0/l;->k:Lf0/c;

    .line 28
    .line 29
    iget v11, v0, Le0/l;->l:I

    .line 30
    .line 31
    invoke-virtual {v4, v11}, Lf0/c;->b(I)Lf0/h;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    iget-wide v11, v4, Lf0/h;->b:J

    .line 36
    .line 37
    invoke-static {v11, v12}, LX/G;->M(J)J

    .line 38
    .line 39
    .line 40
    move-result-wide v11

    .line 41
    add-long/2addr v11, v9

    .line 42
    add-long/2addr v11, v1

    .line 43
    const/4 v15, 0x0

    .line 44
    iget-object v9, v0, Le0/l;->h:Le0/o;

    .line 45
    .line 46
    if-eqz v9, :cond_8

    .line 47
    .line 48
    iget-object v9, v9, Le0/o;->e:Le0/p;

    .line 49
    .line 50
    iget-object v10, v9, Le0/p;->p:Lf0/c;

    .line 51
    .line 52
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    iget-object v13, v9, Le0/p;->l:Le0/d;

    .line 58
    .line 59
    iget-boolean v14, v10, Lf0/c;->d:Z

    .line 60
    .line 61
    if-nez v14, :cond_1

    .line 62
    .line 63
    move-wide/from16 v18, v5

    .line 64
    .line 65
    move v4, v15

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    iget-boolean v14, v9, Le0/p;->r:Z

    .line 68
    .line 69
    if-eqz v14, :cond_2

    .line 70
    .line 71
    move-wide/from16 v18, v5

    .line 72
    .line 73
    const/4 v4, 0x1

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    move-wide/from16 v18, v5

    .line 76
    .line 77
    iget-wide v4, v10, Lf0/c;->h:J

    .line 78
    .line 79
    iget-object v6, v9, Le0/p;->o:Ljava/util/TreeMap;

    .line 80
    .line 81
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v6, v4}, Ljava/util/TreeMap;->ceilingEntry(Ljava/lang/Object;)Ljava/util/Map$Entry;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    if-eqz v4, :cond_5

    .line 90
    .line 91
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    check-cast v5, Ljava/lang/Long;

    .line 96
    .line 97
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 98
    .line 99
    .line 100
    move-result-wide v5

    .line 101
    cmp-long v5, v5, v11

    .line 102
    .line 103
    if-gez v5, :cond_5

    .line 104
    .line 105
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    check-cast v4, Ljava/lang/Long;

    .line 110
    .line 111
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 112
    .line 113
    .line 114
    move-result-wide v4

    .line 115
    iget-object v6, v13, Le0/d;->k:Le0/h;

    .line 116
    .line 117
    iget-wide v10, v6, Le0/h;->W:J

    .line 118
    .line 119
    cmp-long v12, v10, v16

    .line 120
    .line 121
    if-eqz v12, :cond_3

    .line 122
    .line 123
    cmp-long v10, v10, v4

    .line 124
    .line 125
    if-gez v10, :cond_4

    .line 126
    .line 127
    :cond_3
    iput-wide v4, v6, Le0/h;->W:J

    .line 128
    .line 129
    :cond_4
    const/4 v4, 0x1

    .line 130
    goto :goto_0

    .line 131
    :cond_5
    move v4, v15

    .line 132
    :goto_0
    if-eqz v4, :cond_7

    .line 133
    .line 134
    iget-boolean v5, v9, Le0/p;->q:Z

    .line 135
    .line 136
    if-nez v5, :cond_6

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_6
    const/4 v5, 0x1

    .line 140
    iput-boolean v5, v9, Le0/p;->r:Z

    .line 141
    .line 142
    iput-boolean v15, v9, Le0/p;->q:Z

    .line 143
    .line 144
    iget-object v5, v13, Le0/d;->k:Le0/h;

    .line 145
    .line 146
    iget-object v6, v5, Le0/h;->N:Landroid/os/Handler;

    .line 147
    .line 148
    iget-object v9, v5, Le0/h;->G:Le0/c;

    .line 149
    .line 150
    invoke-virtual {v6, v9}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v5}, Le0/h;->D()V

    .line 154
    .line 155
    .line 156
    :cond_7
    :goto_1
    if-eqz v4, :cond_9

    .line 157
    .line 158
    :goto_2
    return-void

    .line 159
    :cond_8
    move-wide/from16 v18, v5

    .line 160
    .line 161
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    :cond_9
    iget-wide v4, v0, Le0/l;->f:J

    .line 167
    .line 168
    invoke-static {v4, v5}, LX/G;->A(J)J

    .line 169
    .line 170
    .line 171
    move-result-wide v4

    .line 172
    invoke-static {v4, v5}, LX/G;->M(J)J

    .line 173
    .line 174
    .line 175
    move-result-wide v13

    .line 176
    iget-object v4, v0, Le0/l;->k:Lf0/c;

    .line 177
    .line 178
    iget-wide v5, v4, Lf0/c;->a:J

    .line 179
    .line 180
    cmp-long v9, v5, v16

    .line 181
    .line 182
    if-nez v9, :cond_a

    .line 183
    .line 184
    move-wide/from16 v4, v16

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_a
    iget v9, v0, Le0/l;->l:I

    .line 188
    .line 189
    invoke-virtual {v4, v9}, Lf0/c;->b(I)Lf0/h;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    iget-wide v9, v4, Lf0/h;->b:J

    .line 194
    .line 195
    add-long/2addr v5, v9

    .line 196
    invoke-static {v5, v6}, LX/G;->M(J)J

    .line 197
    .line 198
    .line 199
    move-result-wide v4

    .line 200
    sub-long v4, v13, v4

    .line 201
    .line 202
    :goto_3
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->isEmpty()Z

    .line 203
    .line 204
    .line 205
    move-result v6

    .line 206
    const/16 v20, 0x0

    .line 207
    .line 208
    if-eqz v6, :cond_b

    .line 209
    .line 210
    move-object/from16 v11, p4

    .line 211
    .line 212
    move-object/from16 v21, v20

    .line 213
    .line 214
    const/4 v9, 0x1

    .line 215
    goto :goto_4

    .line 216
    :cond_b
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    const/4 v9, 0x1

    .line 221
    sub-int/2addr v6, v9

    .line 222
    move-object/from16 v11, p4

    .line 223
    .line 224
    invoke-interface {v11, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    check-cast v6, Ls0/m;

    .line 229
    .line 230
    move-object/from16 v21, v6

    .line 231
    .line 232
    :goto_4
    iget-object v6, v0, Le0/l;->j:Lu0/r;

    .line 233
    .line 234
    invoke-interface {v6}, Lu0/r;->length()I

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    new-array v12, v6, [Ls0/n;

    .line 239
    .line 240
    move v10, v15

    .line 241
    :goto_5
    iget-object v9, v0, Le0/l;->i:[Le0/j;

    .line 242
    .line 243
    if-ge v10, v6, :cond_f

    .line 244
    .line 245
    aget-object v9, v9, v10

    .line 246
    .line 247
    move/from16 v22, v15

    .line 248
    .line 249
    iget-object v15, v9, Le0/j;->d:Le0/i;

    .line 250
    .line 251
    move-wide/from16 v23, v4

    .line 252
    .line 253
    iget-wide v4, v9, Le0/j;->f:J

    .line 254
    .line 255
    move-wide/from16 v25, v4

    .line 256
    .line 257
    iget-wide v4, v9, Le0/j;->e:J

    .line 258
    .line 259
    sget-object v27, Ls0/n;->g:Ln0/K;

    .line 260
    .line 261
    if-nez v15, :cond_c

    .line 262
    .line 263
    aput-object v27, v12, v10

    .line 264
    .line 265
    goto :goto_8

    .line 266
    :cond_c
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 267
    .line 268
    .line 269
    invoke-interface {v15, v4, v5, v13, v14}, Le0/i;->j(JJ)J

    .line 270
    .line 271
    .line 272
    move-result-wide v28

    .line 273
    add-long v32, v28, v25

    .line 274
    .line 275
    invoke-virtual {v9, v13, v14}, Le0/j;->b(J)J

    .line 276
    .line 277
    .line 278
    move-result-wide v34

    .line 279
    if-eqz v21, :cond_d

    .line 280
    .line 281
    invoke-virtual/range {v21 .. v21}, Ls0/m;->a()J

    .line 282
    .line 283
    .line 284
    move-result-wide v4

    .line 285
    :goto_6
    move-wide/from16 v36, v4

    .line 286
    .line 287
    goto :goto_7

    .line 288
    :cond_d
    iget-object v9, v9, Le0/j;->d:Le0/i;

    .line 289
    .line 290
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 291
    .line 292
    .line 293
    invoke-interface {v9, v1, v2, v4, v5}, Le0/i;->b(JJ)J

    .line 294
    .line 295
    .line 296
    move-result-wide v4

    .line 297
    add-long v30, v4, v25

    .line 298
    .line 299
    invoke-static/range {v30 .. v35}, LX/G;->k(JJJ)J

    .line 300
    .line 301
    .line 302
    move-result-wide v4

    .line 303
    goto :goto_6

    .line 304
    :goto_7
    cmp-long v4, v36, v32

    .line 305
    .line 306
    if-gez v4, :cond_e

    .line 307
    .line 308
    aput-object v27, v12, v10

    .line 309
    .line 310
    goto :goto_8

    .line 311
    :cond_e
    move-wide/from16 v38, v34

    .line 312
    .line 313
    invoke-virtual {v0, v10}, Le0/l;->i(I)Le0/j;

    .line 314
    .line 315
    .line 316
    move-result-object v35

    .line 317
    new-instance v34, Le0/k;

    .line 318
    .line 319
    invoke-direct/range {v34 .. v39}, Le0/k;-><init>(Le0/j;JJ)V

    .line 320
    .line 321
    .line 322
    aput-object v34, v12, v10

    .line 323
    .line 324
    :goto_8
    add-int/lit8 v10, v10, 0x1

    .line 325
    .line 326
    move/from16 v15, v22

    .line 327
    .line 328
    move-wide/from16 v4, v23

    .line 329
    .line 330
    goto :goto_5

    .line 331
    :cond_f
    move-wide/from16 v23, v4

    .line 332
    .line 333
    move/from16 v22, v15

    .line 334
    .line 335
    iget-object v4, v0, Le0/l;->k:Lf0/c;

    .line 336
    .line 337
    iget-boolean v4, v4, Lf0/c;->d:Z

    .line 338
    .line 339
    const-wide/16 v5, 0x0

    .line 340
    .line 341
    if-eqz v4, :cond_10

    .line 342
    .line 343
    aget-object v4, v9, v22

    .line 344
    .line 345
    invoke-virtual {v4}, Le0/j;->c()J

    .line 346
    .line 347
    .line 348
    move-result-wide v25

    .line 349
    cmp-long v4, v25, v5

    .line 350
    .line 351
    if-nez v4, :cond_11

    .line 352
    .line 353
    :cond_10
    move-wide/from16 v27, v7

    .line 354
    .line 355
    move-wide v6, v5

    .line 356
    goto :goto_a

    .line 357
    :cond_11
    aget-object v4, v9, v22

    .line 358
    .line 359
    invoke-virtual {v4, v13, v14}, Le0/j;->b(J)J

    .line 360
    .line 361
    .line 362
    move-result-wide v5

    .line 363
    aget-object v4, v9, v22

    .line 364
    .line 365
    invoke-virtual {v4, v5, v6}, Le0/j;->d(J)J

    .line 366
    .line 367
    .line 368
    move-result-wide v4

    .line 369
    iget-object v6, v0, Le0/l;->k:Lf0/c;

    .line 370
    .line 371
    iget-wide v9, v6, Lf0/c;->a:J

    .line 372
    .line 373
    cmp-long v15, v9, v16

    .line 374
    .line 375
    if-nez v15, :cond_12

    .line 376
    .line 377
    move-wide/from16 v27, v7

    .line 378
    .line 379
    move-wide/from16 v6, v16

    .line 380
    .line 381
    goto :goto_9

    .line 382
    :cond_12
    iget v15, v0, Le0/l;->l:I

    .line 383
    .line 384
    invoke-virtual {v6, v15}, Lf0/c;->b(I)Lf0/h;

    .line 385
    .line 386
    .line 387
    move-result-object v6

    .line 388
    move-wide/from16 v27, v7

    .line 389
    .line 390
    iget-wide v6, v6, Lf0/h;->b:J

    .line 391
    .line 392
    add-long/2addr v9, v6

    .line 393
    invoke-static {v9, v10}, LX/G;->M(J)J

    .line 394
    .line 395
    .line 396
    move-result-wide v6

    .line 397
    sub-long v6, v13, v6

    .line 398
    .line 399
    :goto_9
    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 400
    .line 401
    .line 402
    move-result-wide v4

    .line 403
    sub-long v4, v4, v18

    .line 404
    .line 405
    const-wide/16 v6, 0x0

    .line 406
    .line 407
    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 408
    .line 409
    .line 410
    move-result-wide v4

    .line 411
    move-wide v9, v4

    .line 412
    goto :goto_b

    .line 413
    :goto_a
    move-wide/from16 v9, v16

    .line 414
    .line 415
    :goto_b
    iget-object v4, v0, Le0/l;->j:Lu0/r;

    .line 416
    .line 417
    move-wide/from16 v25, v6

    .line 418
    .line 419
    move-wide/from16 v5, v18

    .line 420
    .line 421
    move-wide/from16 v40, v23

    .line 422
    .line 423
    move-wide/from16 v7, v27

    .line 424
    .line 425
    const/4 v15, 0x1

    .line 426
    invoke-interface/range {v4 .. v12}, Lu0/r;->b(JJJLjava/util/List;[Ls0/n;)V

    .line 427
    .line 428
    .line 429
    iget-object v4, v0, Le0/l;->j:Lu0/r;

    .line 430
    .line 431
    invoke-interface {v4}, Lu0/r;->m()I

    .line 432
    .line 433
    .line 434
    move-result v4

    .line 435
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 436
    .line 437
    .line 438
    invoke-virtual {v0, v4}, Le0/l;->i(I)Le0/j;

    .line 439
    .line 440
    .line 441
    move-result-object v4

    .line 442
    iget-wide v5, v4, Le0/j;->e:J

    .line 443
    .line 444
    iget-wide v7, v4, Le0/j;->f:J

    .line 445
    .line 446
    iget-object v9, v4, Le0/j;->d:Le0/i;

    .line 447
    .line 448
    iget-object v10, v4, Le0/j;->c:Lf0/b;

    .line 449
    .line 450
    iget-object v11, v4, Le0/j;->a:Ls0/e;

    .line 451
    .line 452
    iget-object v12, v4, Le0/j;->b:Lf0/m;

    .line 453
    .line 454
    if-eqz v11, :cond_19

    .line 455
    .line 456
    move/from16 p1, v15

    .line 457
    .line 458
    iget-object v15, v11, Ls0/e;->t:[LU/p;

    .line 459
    .line 460
    if-nez v15, :cond_13

    .line 461
    .line 462
    iget-object v15, v12, Lf0/m;->o:Lf0/j;

    .line 463
    .line 464
    goto :goto_c

    .line 465
    :cond_13
    move-object/from16 v15, v20

    .line 466
    .line 467
    :goto_c
    if-nez v9, :cond_14

    .line 468
    .line 469
    invoke-virtual {v12}, Lf0/m;->f()Lf0/j;

    .line 470
    .line 471
    .line 472
    move-result-object v20

    .line 473
    :cond_14
    move-wide/from16 v18, v7

    .line 474
    .line 475
    move-object/from16 v7, v20

    .line 476
    .line 477
    if-nez v15, :cond_16

    .line 478
    .line 479
    if-eqz v7, :cond_15

    .line 480
    .line 481
    goto :goto_e

    .line 482
    :cond_15
    :goto_d
    move/from16 v7, v22

    .line 483
    .line 484
    goto :goto_10

    .line 485
    :cond_16
    :goto_e
    iget-object v1, v0, Le0/l;->j:Lu0/r;

    .line 486
    .line 487
    invoke-interface {v1}, Lu0/r;->k()LU/p;

    .line 488
    .line 489
    .line 490
    move-result-object v26

    .line 491
    iget-object v1, v0, Le0/l;->j:Lu0/r;

    .line 492
    .line 493
    invoke-interface {v1}, Lu0/r;->l()I

    .line 494
    .line 495
    .line 496
    move-result v27

    .line 497
    iget-object v1, v0, Le0/l;->j:Lu0/r;

    .line 498
    .line 499
    invoke-interface {v1}, Lu0/r;->o()Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v28

    .line 503
    if-eqz v15, :cond_18

    .line 504
    .line 505
    iget-object v1, v10, Lf0/b;->a:Ljava/lang/String;

    .line 506
    .line 507
    invoke-virtual {v15, v7, v1}, Lf0/j;->a(Lf0/j;Ljava/lang/String;)Lf0/j;

    .line 508
    .line 509
    .line 510
    move-result-object v1

    .line 511
    if-nez v1, :cond_17

    .line 512
    .line 513
    goto :goto_f

    .line 514
    :cond_17
    move-object v15, v1

    .line 515
    goto :goto_f

    .line 516
    :cond_18
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 517
    .line 518
    .line 519
    move-object v15, v7

    .line 520
    :goto_f
    iget-object v1, v10, Lf0/b;->a:Ljava/lang/String;

    .line 521
    .line 522
    move/from16 v7, v22

    .line 523
    .line 524
    invoke-static {v12, v1, v15, v7}, La/a;->f(Lf0/m;Ljava/lang/String;Lf0/j;I)LZ/k;

    .line 525
    .line 526
    .line 527
    move-result-object v25

    .line 528
    new-instance v23, Ls0/l;

    .line 529
    .line 530
    iget-object v1, v4, Le0/j;->a:Ls0/e;

    .line 531
    .line 532
    iget-object v2, v0, Le0/l;->e:LZ/h;

    .line 533
    .line 534
    move-object/from16 v29, v1

    .line 535
    .line 536
    move-object/from16 v24, v2

    .line 537
    .line 538
    invoke-direct/range {v23 .. v29}, Ls0/l;-><init>(LZ/h;LZ/k;LU/p;ILjava/lang/Object;Ls0/e;)V

    .line 539
    .line 540
    .line 541
    move-object/from16 v1, v23

    .line 542
    .line 543
    iput-object v1, v3, LU/m;->b:Ljava/lang/Object;

    .line 544
    .line 545
    return-void

    .line 546
    :cond_19
    move-wide/from16 v18, v7

    .line 547
    .line 548
    move/from16 p1, v15

    .line 549
    .line 550
    goto :goto_d

    .line 551
    :goto_10
    iget-object v8, v0, Le0/l;->k:Lf0/c;

    .line 552
    .line 553
    iget-boolean v15, v8, Lf0/c;->d:Z

    .line 554
    .line 555
    if-eqz v15, :cond_1a

    .line 556
    .line 557
    iget v15, v0, Le0/l;->l:I

    .line 558
    .line 559
    iget-object v8, v8, Lf0/c;->m:Ljava/util/List;

    .line 560
    .line 561
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 562
    .line 563
    .line 564
    move-result v8

    .line 565
    add-int/lit8 v8, v8, -0x1

    .line 566
    .line 567
    if-ne v15, v8, :cond_1a

    .line 568
    .line 569
    move/from16 v8, p1

    .line 570
    .line 571
    goto :goto_11

    .line 572
    :cond_1a
    move v8, v7

    .line 573
    :goto_11
    if-eqz v8, :cond_1c

    .line 574
    .line 575
    cmp-long v15, v5, v16

    .line 576
    .line 577
    if-eqz v15, :cond_1b

    .line 578
    .line 579
    goto :goto_12

    .line 580
    :cond_1b
    move v15, v7

    .line 581
    goto :goto_13

    .line 582
    :cond_1c
    :goto_12
    move/from16 v15, p1

    .line 583
    .line 584
    :goto_13
    invoke-virtual {v4}, Le0/j;->c()J

    .line 585
    .line 586
    .line 587
    move-result-wide v22

    .line 588
    cmp-long v20, v22, v25

    .line 589
    .line 590
    if-nez v20, :cond_1d

    .line 591
    .line 592
    iput-boolean v15, v3, LU/m;->a:Z

    .line 593
    .line 594
    return-void

    .line 595
    :cond_1d
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 596
    .line 597
    .line 598
    invoke-interface {v9, v5, v6, v13, v14}, Le0/i;->j(JJ)J

    .line 599
    .line 600
    .line 601
    move-result-wide v22

    .line 602
    add-long v26, v22, v18

    .line 603
    .line 604
    invoke-virtual {v4, v13, v14}, Le0/j;->b(J)J

    .line 605
    .line 606
    .line 607
    move-result-wide v13

    .line 608
    if-eqz v8, :cond_1f

    .line 609
    .line 610
    invoke-virtual {v4, v13, v14}, Le0/j;->d(J)J

    .line 611
    .line 612
    .line 613
    move-result-wide v22

    .line 614
    invoke-virtual {v4, v13, v14}, Le0/j;->e(J)J

    .line 615
    .line 616
    .line 617
    move-result-wide v24

    .line 618
    sub-long v24, v22, v24

    .line 619
    .line 620
    add-long v24, v24, v22

    .line 621
    .line 622
    cmp-long v8, v24, v5

    .line 623
    .line 624
    if-ltz v8, :cond_1e

    .line 625
    .line 626
    move/from16 v8, p1

    .line 627
    .line 628
    goto :goto_14

    .line 629
    :cond_1e
    move v8, v7

    .line 630
    :goto_14
    and-int/2addr v15, v8

    .line 631
    :cond_1f
    if-eqz v21, :cond_20

    .line 632
    .line 633
    invoke-virtual/range {v21 .. v21}, Ls0/m;->a()J

    .line 634
    .line 635
    .line 636
    move-result-wide v20

    .line 637
    move-wide/from16 v28, v13

    .line 638
    .line 639
    :goto_15
    move-wide/from16 v13, v20

    .line 640
    .line 641
    goto :goto_16

    .line 642
    :cond_20
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 643
    .line 644
    .line 645
    invoke-interface {v9, v1, v2, v5, v6}, Le0/i;->b(JJ)J

    .line 646
    .line 647
    .line 648
    move-result-wide v20

    .line 649
    add-long v24, v20, v18

    .line 650
    .line 651
    move-wide/from16 v28, v13

    .line 652
    .line 653
    invoke-static/range {v24 .. v29}, LX/G;->k(JJJ)J

    .line 654
    .line 655
    .line 656
    move-result-wide v20

    .line 657
    goto :goto_15

    .line 658
    :goto_16
    cmp-long v8, v13, v26

    .line 659
    .line 660
    if-gez v8, :cond_21

    .line 661
    .line 662
    new-instance v1, Lr0/b;

    .line 663
    .line 664
    invoke-direct {v1}, Ljava/io/IOException;-><init>()V

    .line 665
    .line 666
    .line 667
    iput-object v1, v0, Le0/l;->m:Lr0/b;

    .line 668
    .line 669
    return-void

    .line 670
    :cond_21
    cmp-long v8, v13, v28

    .line 671
    .line 672
    if-gtz v8, :cond_2d

    .line 673
    .line 674
    iget-boolean v7, v0, Le0/l;->n:Z

    .line 675
    .line 676
    if-eqz v7, :cond_22

    .line 677
    .line 678
    if-ltz v8, :cond_22

    .line 679
    .line 680
    goto/16 :goto_20

    .line 681
    .line 682
    :cond_22
    if-eqz v15, :cond_23

    .line 683
    .line 684
    invoke-virtual {v4, v13, v14}, Le0/j;->e(J)J

    .line 685
    .line 686
    .line 687
    move-result-wide v7

    .line 688
    cmp-long v7, v7, v5

    .line 689
    .line 690
    if-ltz v7, :cond_23

    .line 691
    .line 692
    move/from16 v15, p1

    .line 693
    .line 694
    iput-boolean v15, v3, LU/m;->a:Z

    .line 695
    .line 696
    return-void

    .line 697
    :cond_23
    iget v7, v0, Le0/l;->g:I

    .line 698
    .line 699
    int-to-long v7, v7

    .line 700
    sub-long v20, v28, v13

    .line 701
    .line 702
    const-wide/16 v23, 0x1

    .line 703
    .line 704
    add-long v1, v20, v23

    .line 705
    .line 706
    invoke-static {v7, v8, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 707
    .line 708
    .line 709
    move-result-wide v1

    .line 710
    long-to-int v1, v1

    .line 711
    cmp-long v2, v5, v16

    .line 712
    .line 713
    const/4 v15, 0x1

    .line 714
    if-eqz v2, :cond_24

    .line 715
    .line 716
    :goto_17
    if-le v1, v15, :cond_24

    .line 717
    .line 718
    int-to-long v7, v1

    .line 719
    add-long/2addr v7, v13

    .line 720
    sub-long v7, v7, v23

    .line 721
    .line 722
    invoke-virtual {v4, v7, v8}, Le0/j;->e(J)J

    .line 723
    .line 724
    .line 725
    move-result-wide v7

    .line 726
    cmp-long v7, v7, v5

    .line 727
    .line 728
    if-ltz v7, :cond_24

    .line 729
    .line 730
    add-int/lit8 v1, v1, -0x1

    .line 731
    .line 732
    goto :goto_17

    .line 733
    :cond_24
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->isEmpty()Z

    .line 734
    .line 735
    .line 736
    move-result v7

    .line 737
    if-eqz v7, :cond_25

    .line 738
    .line 739
    move-wide/from16 v52, p2

    .line 740
    .line 741
    goto :goto_18

    .line 742
    :cond_25
    move-wide/from16 v52, v16

    .line 743
    .line 744
    :goto_18
    iget-object v7, v0, Le0/l;->j:Lu0/r;

    .line 745
    .line 746
    invoke-interface {v7}, Lu0/r;->k()LU/p;

    .line 747
    .line 748
    .line 749
    move-result-object v45

    .line 750
    iget-object v7, v0, Le0/l;->j:Lu0/r;

    .line 751
    .line 752
    invoke-interface {v7}, Lu0/r;->l()I

    .line 753
    .line 754
    .line 755
    move-result v46

    .line 756
    iget-object v7, v0, Le0/l;->j:Lu0/r;

    .line 757
    .line 758
    invoke-interface {v7}, Lu0/r;->o()Ljava/lang/Object;

    .line 759
    .line 760
    .line 761
    move-result-object v47

    .line 762
    invoke-virtual {v4, v13, v14}, Le0/j;->e(J)J

    .line 763
    .line 764
    .line 765
    move-result-wide v48

    .line 766
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 767
    .line 768
    .line 769
    sub-long v7, v13, v18

    .line 770
    .line 771
    invoke-interface {v9, v7, v8}, Le0/i;->n(J)Lf0/j;

    .line 772
    .line 773
    .line 774
    move-result-object v7

    .line 775
    iget-object v8, v0, Le0/l;->e:LZ/h;

    .line 776
    .line 777
    const/16 v20, 0x8

    .line 778
    .line 779
    if-nez v11, :cond_27

    .line 780
    .line 781
    invoke-virtual {v4, v13, v14}, Le0/j;->d(J)J

    .line 782
    .line 783
    .line 784
    move-result-wide v50

    .line 785
    move-wide/from16 v1, v40

    .line 786
    .line 787
    invoke-virtual {v4, v13, v14, v1, v2}, Le0/j;->f(JJ)Z

    .line 788
    .line 789
    .line 790
    move-result v1

    .line 791
    if-eqz v1, :cond_26

    .line 792
    .line 793
    const/4 v15, 0x0

    .line 794
    goto :goto_19

    .line 795
    :cond_26
    move/from16 v15, v20

    .line 796
    .line 797
    :goto_19
    iget-object v1, v10, Lf0/b;->a:Ljava/lang/String;

    .line 798
    .line 799
    invoke-static {v12, v1, v7, v15}, La/a;->f(Lf0/m;Ljava/lang/String;Lf0/j;I)LZ/k;

    .line 800
    .line 801
    .line 802
    move-result-object v44

    .line 803
    new-instance v42, Ls0/o;

    .line 804
    .line 805
    iget v1, v0, Le0/l;->d:I

    .line 806
    .line 807
    move-object/from16 v55, v45

    .line 808
    .line 809
    move/from16 v54, v1

    .line 810
    .line 811
    move-object/from16 v43, v8

    .line 812
    .line 813
    move-wide/from16 v52, v13

    .line 814
    .line 815
    invoke-direct/range {v42 .. v55}, Ls0/o;-><init>(LZ/h;LZ/k;LU/p;ILjava/lang/Object;JJJILU/p;)V

    .line 816
    .line 817
    .line 818
    :goto_1a
    move-object/from16 v0, v42

    .line 819
    .line 820
    goto/16 :goto_1f

    .line 821
    .line 822
    :cond_27
    move-object/from16 v43, v8

    .line 823
    .line 824
    move-wide/from16 v56, v13

    .line 825
    .line 826
    move-wide/from16 v13, v40

    .line 827
    .line 828
    move-object/from16 v8, v45

    .line 829
    .line 830
    move-object v11, v7

    .line 831
    move v7, v15

    .line 832
    :goto_1b
    if-ge v15, v1, :cond_29

    .line 833
    .line 834
    move/from16 v21, v1

    .line 835
    .line 836
    int-to-long v0, v15

    .line 837
    add-long v0, v56, v0

    .line 838
    .line 839
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 840
    .line 841
    .line 842
    sub-long v0, v0, v18

    .line 843
    .line 844
    invoke-interface {v9, v0, v1}, Le0/i;->n(J)Lf0/j;

    .line 845
    .line 846
    .line 847
    move-result-object v0

    .line 848
    iget-object v1, v10, Lf0/b;->a:Ljava/lang/String;

    .line 849
    .line 850
    invoke-virtual {v11, v0, v1}, Lf0/j;->a(Lf0/j;Ljava/lang/String;)Lf0/j;

    .line 851
    .line 852
    .line 853
    move-result-object v0

    .line 854
    if-nez v0, :cond_28

    .line 855
    .line 856
    goto :goto_1c

    .line 857
    :cond_28
    add-int/lit8 v7, v7, 0x1

    .line 858
    .line 859
    add-int/lit8 v15, v15, 0x1

    .line 860
    .line 861
    move-object v11, v0

    .line 862
    move/from16 v1, v21

    .line 863
    .line 864
    move-object/from16 v0, p0

    .line 865
    .line 866
    goto :goto_1b

    .line 867
    :cond_29
    :goto_1c
    int-to-long v0, v7

    .line 868
    add-long v0, v56, v0

    .line 869
    .line 870
    sub-long v0, v0, v23

    .line 871
    .line 872
    invoke-virtual {v4, v0, v1}, Le0/j;->d(J)J

    .line 873
    .line 874
    .line 875
    move-result-wide v50

    .line 876
    if-eqz v2, :cond_2a

    .line 877
    .line 878
    cmp-long v2, v5, v50

    .line 879
    .line 880
    if-gtz v2, :cond_2a

    .line 881
    .line 882
    move-wide/from16 v54, v5

    .line 883
    .line 884
    goto :goto_1d

    .line 885
    :cond_2a
    move-wide/from16 v54, v16

    .line 886
    .line 887
    :goto_1d
    invoke-virtual {v4, v0, v1, v13, v14}, Le0/j;->f(JJ)Z

    .line 888
    .line 889
    .line 890
    move-result v0

    .line 891
    if-eqz v0, :cond_2b

    .line 892
    .line 893
    const/4 v15, 0x0

    .line 894
    goto :goto_1e

    .line 895
    :cond_2b
    move/from16 v15, v20

    .line 896
    .line 897
    :goto_1e
    iget-object v0, v10, Lf0/b;->a:Ljava/lang/String;

    .line 898
    .line 899
    invoke-static {v12, v0, v11, v15}, La/a;->f(Lf0/m;Ljava/lang/String;Lf0/j;I)LZ/k;

    .line 900
    .line 901
    .line 902
    move-result-object v44

    .line 903
    iget-wide v0, v12, Lf0/m;->m:J

    .line 904
    .line 905
    neg-long v0, v0

    .line 906
    iget-object v2, v8, LU/p;->n:Ljava/lang/String;

    .line 907
    .line 908
    invoke-static {v2}, LU/G;->k(Ljava/lang/String;)Z

    .line 909
    .line 910
    .line 911
    move-result v2

    .line 912
    if-eqz v2, :cond_2c

    .line 913
    .line 914
    add-long v0, v0, v48

    .line 915
    .line 916
    :cond_2c
    move-wide/from16 v59, v0

    .line 917
    .line 918
    new-instance v42, Ls0/k;

    .line 919
    .line 920
    iget-object v0, v4, Le0/j;->a:Ls0/e;

    .line 921
    .line 922
    move-object/from16 v61, v0

    .line 923
    .line 924
    move/from16 v58, v7

    .line 925
    .line 926
    move-object/from16 v45, v8

    .line 927
    .line 928
    invoke-direct/range {v42 .. v61}, Ls0/k;-><init>(LZ/h;LZ/k;LU/p;ILjava/lang/Object;JJJJJIJLs0/e;)V

    .line 929
    .line 930
    .line 931
    goto :goto_1a

    .line 932
    :goto_1f
    iput-object v0, v3, LU/m;->b:Ljava/lang/Object;

    .line 933
    .line 934
    return-void

    .line 935
    :cond_2d
    :goto_20
    iput-boolean v15, v3, LU/m;->a:Z

    .line 936
    .line 937
    return-void
.end method

.method public final g(Ljava/util/List;J)I
    .locals 2

    .line 1
    iget-object v0, p0, Le0/l;->m:Lr0/b;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Le0/l;->j:Lu0/r;

    .line 6
    .line 7
    invoke-interface {v0}, Lu0/r;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x2

    .line 12
    if-ge v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Le0/l;->j:Lu0/r;

    .line 16
    .line 17
    invoke-interface {v0, p1, p2, p3}, Lu0/r;->t(Ljava/util/List;J)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public final h()Ljava/util/ArrayList;
    .locals 6

    .line 1
    iget-object v0, p0, Le0/l;->k:Lf0/c;

    .line 2
    .line 3
    iget v1, p0, Le0/l;->l:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lf0/c;->b(I)Lf0/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v0, v0, Lf0/h;->c:Ljava/util/List;

    .line 10
    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Le0/l;->c:[I

    .line 17
    .line 18
    array-length v3, v2

    .line 19
    const/4 v4, 0x0

    .line 20
    :goto_0
    if-ge v4, v3, :cond_0

    .line 21
    .line 22
    aget v5, v2, v4

    .line 23
    .line 24
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    check-cast v5, Lf0/a;

    .line 29
    .line 30
    iget-object v5, v5, Lf0/a;->c:Ljava/util/List;

    .line 31
    .line 32
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 33
    .line 34
    .line 35
    add-int/lit8 v4, v4, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-object v1
.end method

.method public final i(I)Le0/j;
    .locals 13

    .line 1
    iget-object v0, p0, Le0/l;->i:[Le0/j;

    .line 2
    .line 3
    aget-object v1, v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Le0/j;->b:Lf0/m;

    .line 6
    .line 7
    iget-object v2, v2, Lf0/m;->l:Lv2/I;

    .line 8
    .line 9
    iget-object v3, p0, Le0/l;->b:LB2/b;

    .line 10
    .line 11
    invoke-virtual {v3, v2}, LB2/b;->m(Ljava/util/List;)Lf0/b;

    .line 12
    .line 13
    .line 14
    move-result-object v8

    .line 15
    if-eqz v8, :cond_0

    .line 16
    .line 17
    iget-object v2, v1, Le0/j;->c:Lf0/b;

    .line 18
    .line 19
    invoke-virtual {v8, v2}, Lf0/b;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    new-instance v4, Le0/j;

    .line 26
    .line 27
    iget-wide v5, v1, Le0/j;->e:J

    .line 28
    .line 29
    iget-object v7, v1, Le0/j;->b:Lf0/m;

    .line 30
    .line 31
    iget-object v9, v1, Le0/j;->a:Ls0/e;

    .line 32
    .line 33
    iget-wide v10, v1, Le0/j;->f:J

    .line 34
    .line 35
    iget-object v12, v1, Le0/j;->d:Le0/i;

    .line 36
    .line 37
    invoke-direct/range {v4 .. v12}, Le0/j;-><init>(JLf0/m;Lf0/b;Ls0/e;JLe0/i;)V

    .line 38
    .line 39
    .line 40
    aput-object v4, v0, p1

    .line 41
    .line 42
    return-object v4

    .line 43
    :cond_0
    return-object v1
.end method

.method public final release()V
    .locals 4

    .line 1
    iget-object v0, p0, Le0/l;->i:[Le0/j;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_1

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    iget-object v3, v3, Le0/j;->a:Ls0/e;

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    iget-object v3, v3, Ls0/e;->k:Lz0/o;

    .line 14
    .line 15
    invoke-interface {v3}, Lz0/o;->release()V

    .line 16
    .line 17
    .line 18
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-void
.end method
