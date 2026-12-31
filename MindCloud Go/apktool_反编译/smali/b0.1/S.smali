.class public final Lb0/S;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:[Lr0/c0;

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Lb0/T;

.field public h:Z

.field public final i:[Z

.field public final j:[Lb0/a;

.field public final k:Lu0/u;

.field public final l:Lb0/d0;

.field public m:Lb0/S;

.field public n:Lr0/k0;

.field public o:Lu0/v;

.field public p:J


# direct methods
.method public constructor <init>([Lb0/a;JLu0/u;LC1/i;Lb0/d0;Lb0/T;Lu0/v;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/S;->j:[Lb0/a;

    .line 5
    .line 6
    iput-wide p2, p0, Lb0/S;->p:J

    .line 7
    .line 8
    iput-object p4, p0, Lb0/S;->k:Lu0/u;

    .line 9
    .line 10
    iput-object p6, p0, Lb0/S;->l:Lb0/d0;

    .line 11
    .line 12
    iget-object p2, p7, Lb0/T;->a:Lr0/B;

    .line 13
    .line 14
    iget-object p3, p2, Lr0/B;->a:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object p3, p0, Lb0/S;->b:Ljava/lang/Object;

    .line 17
    .line 18
    iput-object p7, p0, Lb0/S;->g:Lb0/T;

    .line 19
    .line 20
    sget-object p3, Lr0/k0;->d:Lr0/k0;

    .line 21
    .line 22
    iput-object p3, p0, Lb0/S;->n:Lr0/k0;

    .line 23
    .line 24
    iput-object p8, p0, Lb0/S;->o:Lu0/v;

    .line 25
    .line 26
    array-length p3, p1

    .line 27
    new-array p3, p3, [Lr0/c0;

    .line 28
    .line 29
    iput-object p3, p0, Lb0/S;->c:[Lr0/c0;

    .line 30
    .line 31
    array-length p1, p1

    .line 32
    new-array p1, p1, [Z

    .line 33
    .line 34
    iput-object p1, p0, Lb0/S;->i:[Z

    .line 35
    .line 36
    iget-wide p3, p7, Lb0/T;->b:J

    .line 37
    .line 38
    iget-wide v5, p7, Lb0/T;->d:J

    .line 39
    .line 40
    iget-boolean p1, p7, Lb0/T;->f:Z

    .line 41
    .line 42
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    iget-object p7, p2, Lr0/B;->a:Ljava/lang/Object;

    .line 46
    .line 47
    sget p8, Lb0/k0;->k:I

    .line 48
    .line 49
    check-cast p7, Landroid/util/Pair;

    .line 50
    .line 51
    iget-object p8, p7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 52
    .line 53
    iget-object p7, p7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 54
    .line 55
    invoke-virtual {p2, p7}, Lr0/B;->a(Ljava/lang/Object;)Lr0/B;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    iget-object p7, p6, Lb0/d0;->d:Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-virtual {p7, p8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p7

    .line 65
    check-cast p7, Lb0/c0;

    .line 66
    .line 67
    invoke-virtual {p7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    iget-object p8, p6, Lb0/d0;->g:Ljava/util/HashSet;

    .line 71
    .line 72
    invoke-virtual {p8, p7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    iget-object p8, p6, Lb0/d0;->f:Ljava/util/HashMap;

    .line 76
    .line 77
    invoke-virtual {p8, p7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p8

    .line 81
    check-cast p8, Lb0/b0;

    .line 82
    .line 83
    if-eqz p8, :cond_0

    .line 84
    .line 85
    iget-object v0, p8, Lb0/b0;->a:Lr0/a;

    .line 86
    .line 87
    iget-object p8, p8, Lb0/b0;->b:Lb0/W;

    .line 88
    .line 89
    invoke-virtual {v0, p8}, Lr0/a;->h(Lr0/C;)V

    .line 90
    .line 91
    .line 92
    :cond_0
    iget-object p8, p7, Lb0/c0;->c:Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-virtual {p8, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    iget-object p8, p7, Lb0/c0;->a:Lr0/x;

    .line 98
    .line 99
    invoke-virtual {p8, p2, p5, p3, p4}, Lr0/x;->G(Lr0/B;LC1/i;J)Lr0/u;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    iget-object p2, p6, Lb0/d0;->c:Ljava/util/IdentityHashMap;

    .line 104
    .line 105
    invoke-virtual {p2, v1, p7}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p6}, Lb0/d0;->c()V

    .line 109
    .line 110
    .line 111
    const-wide p2, -0x7fffffffffffffffL    # -4.9E-324

    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    cmp-long p2, v5, p2

    .line 117
    .line 118
    if-eqz p2, :cond_1

    .line 119
    .line 120
    new-instance v0, Lr0/d;

    .line 121
    .line 122
    xor-int/lit8 v2, p1, 0x1

    .line 123
    .line 124
    const-wide/16 v3, 0x0

    .line 125
    .line 126
    invoke-direct/range {v0 .. v6}, Lr0/d;-><init>(Lr0/z;ZJJ)V

    .line 127
    .line 128
    .line 129
    move-object v1, v0

    .line 130
    :cond_1
    iput-object v1, p0, Lb0/S;->a:Ljava/lang/Object;

    .line 131
    .line 132
    return-void
.end method


# virtual methods
.method public final a(Lu0/v;JZ[Z)J
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    move v3, v2

    .line 7
    :goto_0
    iget v4, v1, Lu0/v;->a:I

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    if-ge v3, v4, :cond_1

    .line 11
    .line 12
    if-nez p4, :cond_0

    .line 13
    .line 14
    iget-object v4, v0, Lb0/S;->o:Lu0/v;

    .line 15
    .line 16
    invoke-virtual {v1, v4, v3}, Lu0/v;->a(Lu0/v;I)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    move v5, v2

    .line 24
    :goto_1
    iget-object v4, v0, Lb0/S;->i:[Z

    .line 25
    .line 26
    aput-boolean v5, v4, v3

    .line 27
    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move v3, v2

    .line 32
    :goto_2
    iget-object v4, v0, Lb0/S;->j:[Lb0/a;

    .line 33
    .line 34
    array-length v6, v4

    .line 35
    const/4 v7, -0x2

    .line 36
    iget-object v8, v0, Lb0/S;->c:[Lr0/c0;

    .line 37
    .line 38
    if-ge v3, v6, :cond_3

    .line 39
    .line 40
    aget-object v4, v4, v3

    .line 41
    .line 42
    iget v4, v4, Lb0/a;->l:I

    .line 43
    .line 44
    if-ne v4, v7, :cond_2

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    aput-object v4, v8, v3

    .line 48
    .line 49
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    invoke-virtual {v0}, Lb0/S;->b()V

    .line 53
    .line 54
    .line 55
    iput-object v1, v0, Lb0/S;->o:Lu0/v;

    .line 56
    .line 57
    invoke-virtual {v0}, Lb0/S;->c()V

    .line 58
    .line 59
    .line 60
    iget-object v10, v1, Lu0/v;->c:[Lu0/r;

    .line 61
    .line 62
    iget-object v11, v0, Lb0/S;->i:[Z

    .line 63
    .line 64
    iget-object v12, v0, Lb0/S;->c:[Lr0/c0;

    .line 65
    .line 66
    iget-object v9, v0, Lb0/S;->a:Ljava/lang/Object;

    .line 67
    .line 68
    move-wide/from16 v14, p2

    .line 69
    .line 70
    move-object/from16 v13, p5

    .line 71
    .line 72
    invoke-interface/range {v9 .. v15}, Lr0/z;->n([Lu0/r;[Z[Lr0/c0;[ZJ)J

    .line 73
    .line 74
    .line 75
    move-result-wide v9

    .line 76
    move v3, v2

    .line 77
    :goto_3
    array-length v6, v4

    .line 78
    if-ge v3, v6, :cond_5

    .line 79
    .line 80
    aget-object v6, v4, v3

    .line 81
    .line 82
    iget v6, v6, Lb0/a;->l:I

    .line 83
    .line 84
    if-ne v6, v7, :cond_4

    .line 85
    .line 86
    iget-object v6, v0, Lb0/S;->o:Lu0/v;

    .line 87
    .line 88
    invoke-virtual {v6, v3}, Lu0/v;->b(I)Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_4

    .line 93
    .line 94
    new-instance v6, Lr0/q;

    .line 95
    .line 96
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 97
    .line 98
    .line 99
    aput-object v6, v8, v3

    .line 100
    .line 101
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_5
    iput-boolean v2, v0, Lb0/S;->f:Z

    .line 105
    .line 106
    move v3, v2

    .line 107
    :goto_4
    array-length v6, v8

    .line 108
    if-ge v3, v6, :cond_9

    .line 109
    .line 110
    aget-object v6, v8, v3

    .line 111
    .line 112
    if-eqz v6, :cond_6

    .line 113
    .line 114
    invoke-virtual {v1, v3}, Lu0/v;->b(I)Z

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    invoke-static {v6}, La/a;->u(Z)V

    .line 119
    .line 120
    .line 121
    aget-object v6, v4, v3

    .line 122
    .line 123
    iget v6, v6, Lb0/a;->l:I

    .line 124
    .line 125
    if-eq v6, v7, :cond_8

    .line 126
    .line 127
    iput-boolean v5, v0, Lb0/S;->f:Z

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_6
    iget-object v6, v1, Lu0/v;->c:[Lu0/r;

    .line 131
    .line 132
    aget-object v6, v6, v3

    .line 133
    .line 134
    if-nez v6, :cond_7

    .line 135
    .line 136
    move v6, v5

    .line 137
    goto :goto_5

    .line 138
    :cond_7
    move v6, v2

    .line 139
    :goto_5
    invoke-static {v6}, La/a;->u(Z)V

    .line 140
    .line 141
    .line 142
    :cond_8
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_9
    return-wide v9
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/S;->m:Lb0/S;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    iget-object v1, p0, Lb0/S;->o:Lu0/v;

    .line 7
    .line 8
    iget v2, v1, Lu0/v;->a:I

    .line 9
    .line 10
    if-ge v0, v2, :cond_1

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lu0/v;->b(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lb0/S;->o:Lu0/v;

    .line 17
    .line 18
    iget-object v2, v2, Lu0/v;->c:[Lu0/r;

    .line 19
    .line 20
    aget-object v2, v2, v0

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {v2}, Lu0/r;->g()V

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/S;->m:Lb0/S;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    iget-object v1, p0, Lb0/S;->o:Lu0/v;

    .line 7
    .line 8
    iget v2, v1, Lu0/v;->a:I

    .line 9
    .line 10
    if-ge v0, v2, :cond_1

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lu0/v;->b(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lb0/S;->o:Lu0/v;

    .line 17
    .line 18
    iget-object v2, v2, Lu0/v;->c:[Lu0/r;

    .line 19
    .line 20
    aget-object v2, v2, v0

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {v2}, Lu0/r;->d()V

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method

.method public final d()J
    .locals 5

    .line 1
    iget-boolean v0, p0, Lb0/S;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lb0/S;->g:Lb0/T;

    .line 6
    .line 7
    iget-wide v0, v0, Lb0/T;->b:J

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-boolean v0, p0, Lb0/S;->f:Z

    .line 11
    .line 12
    const-wide/high16 v1, -0x8000000000000000L

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lb0/S;->a:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-interface {v0}, Lr0/e0;->q()J

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move-wide v3, v1

    .line 24
    :goto_0
    cmp-long v0, v3, v1

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lb0/S;->g:Lb0/T;

    .line 29
    .line 30
    iget-wide v0, v0, Lb0/T;->e:J

    .line 31
    .line 32
    return-wide v0

    .line 33
    :cond_2
    return-wide v3
.end method

.method public final e()J
    .locals 4

    .line 1
    iget-object v0, p0, Lb0/S;->g:Lb0/T;

    .line 2
    .line 3
    iget-wide v0, v0, Lb0/T;->b:J

    .line 4
    .line 5
    iget-wide v2, p0, Lb0/S;->p:J

    .line 6
    .line 7
    add-long/2addr v0, v2

    .line 8
    return-wide v0
.end method

.method public final f(FLU/T;Z)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lb0/S;->e:Z

    .line 3
    .line 4
    iget-object v0, p0, Lb0/S;->a:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-interface {v0}, Lr0/z;->l()Lr0/k0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lb0/S;->n:Lr0/k0;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2, p3}, Lb0/S;->j(FLU/T;Z)Lu0/v;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object p1, p0, Lb0/S;->g:Lb0/T;

    .line 17
    .line 18
    iget-wide p2, p1, Lb0/T;->b:J

    .line 19
    .line 20
    iget-wide v0, p1, Lb0/T;->e:J

    .line 21
    .line 22
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmp-long p1, v0, v3

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    cmp-long p1, p2, v0

    .line 32
    .line 33
    if-ltz p1, :cond_0

    .line 34
    .line 35
    const-wide/16 p1, 0x1

    .line 36
    .line 37
    sub-long/2addr v0, p1

    .line 38
    const-wide/16 p1, 0x0

    .line 39
    .line 40
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 41
    .line 42
    .line 43
    move-result-wide p2

    .line 44
    :cond_0
    move-wide v3, p2

    .line 45
    iget-object p1, p0, Lb0/S;->j:[Lb0/a;

    .line 46
    .line 47
    array-length p1, p1

    .line 48
    new-array v6, p1, [Z

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    move-object v1, p0

    .line 52
    invoke-virtual/range {v1 .. v6}, Lb0/S;->a(Lu0/v;JZ[Z)J

    .line 53
    .line 54
    .line 55
    move-result-wide p1

    .line 56
    iget-wide v2, v1, Lb0/S;->p:J

    .line 57
    .line 58
    iget-object p3, v1, Lb0/S;->g:Lb0/T;

    .line 59
    .line 60
    iget-wide v4, p3, Lb0/T;->b:J

    .line 61
    .line 62
    sub-long/2addr v4, p1

    .line 63
    add-long/2addr v4, v2

    .line 64
    iput-wide v4, v1, Lb0/S;->p:J

    .line 65
    .line 66
    invoke-virtual {p3, p1, p2}, Lb0/T;->b(J)Lb0/T;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, v1, Lb0/S;->g:Lb0/T;

    .line 71
    .line 72
    return-void
.end method

.method public final g()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lb0/S;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lb0/S;->f:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lb0/S;->a:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-interface {v0}, Lr0/e0;->q()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    const-wide/high16 v2, -0x8000000000000000L

    .line 16
    .line 17
    cmp-long v0, v0, v2

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    :cond_0
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public final h()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lb0/S;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lb0/S;->g()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lb0/S;->d()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iget-object v2, p0, Lb0/S;->g:Lb0/T;

    .line 16
    .line 17
    iget-wide v2, v2, Lb0/T;->b:J

    .line 18
    .line 19
    sub-long/2addr v0, v2

    .line 20
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    cmp-long v0, v0, v2

    .line 26
    .line 27
    if-ltz v0, :cond_1

    .line 28
    .line 29
    :cond_0
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public final i()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lb0/S;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lb0/S;->a:Ljava/lang/Object;

    .line 5
    .line 6
    :try_start_0
    instance-of v1, v0, Lr0/d;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    iget-object v2, p0, Lb0/S;->l:Lb0/d0;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    :try_start_1
    check-cast v0, Lr0/d;

    .line 13
    .line 14
    iget-object v0, v0, Lr0/d;->k:Lr0/z;

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Lb0/d0;->f(Lr0/z;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    move-exception v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v2, v0}, Lb0/d0;->f(Lr0/z;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :goto_0
    const-string v1, "MediaPeriodHolder"

    .line 27
    .line 28
    const-string v2, "Period release failed."

    .line 29
    .line 30
    invoke-static {v1, v2, v0}, LX/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final j(FLU/T;Z)Lu0/v;
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lb0/S;->k:Lu0/u;

    .line 4
    .line 5
    iget-object v2, v1, Lb0/S;->j:[Lb0/a;

    .line 6
    .line 7
    iget-object v3, v1, Lb0/S;->n:Lr0/k0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    array-length v4, v2

    .line 13
    const/4 v5, 0x1

    .line 14
    add-int/2addr v4, v5

    .line 15
    new-array v4, v4, [I

    .line 16
    .line 17
    array-length v6, v2

    .line 18
    add-int/2addr v6, v5

    .line 19
    new-array v7, v6, [[LU/U;

    .line 20
    .line 21
    array-length v8, v2

    .line 22
    add-int/2addr v8, v5

    .line 23
    new-array v13, v8, [[[I

    .line 24
    .line 25
    const/4 v9, 0x0

    .line 26
    :goto_0
    if-ge v9, v6, :cond_0

    .line 27
    .line 28
    iget v10, v3, Lr0/k0;->a:I

    .line 29
    .line 30
    new-array v11, v10, [LU/U;

    .line 31
    .line 32
    aput-object v11, v7, v9

    .line 33
    .line 34
    new-array v10, v10, [[I

    .line 35
    .line 36
    aput-object v10, v13, v9

    .line 37
    .line 38
    add-int/lit8 v9, v9, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    array-length v6, v2

    .line 42
    new-array v12, v6, [I

    .line 43
    .line 44
    const/4 v9, 0x0

    .line 45
    :goto_1
    if-ge v9, v6, :cond_1

    .line 46
    .line 47
    aget-object v10, v2, v9

    .line 48
    .line 49
    invoke-virtual {v10}, Lb0/a;->E()I

    .line 50
    .line 51
    .line 52
    move-result v10

    .line 53
    aput v10, v12, v9

    .line 54
    .line 55
    add-int/lit8 v9, v9, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 v6, 0x0

    .line 59
    :goto_2
    iget v9, v3, Lr0/k0;->a:I

    .line 60
    .line 61
    if-ge v6, v9, :cond_a

    .line 62
    .line 63
    invoke-virtual {v3, v6}, Lr0/k0;->a(I)LU/U;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    iget v10, v9, LU/U;->c:I

    .line 68
    .line 69
    const/4 v11, 0x5

    .line 70
    if-ne v10, v11, :cond_2

    .line 71
    .line 72
    move v10, v5

    .line 73
    goto :goto_3

    .line 74
    :cond_2
    const/4 v10, 0x0

    .line 75
    :goto_3
    array-length v11, v2

    .line 76
    move/from16 v16, v5

    .line 77
    .line 78
    const/16 p2, 0x0

    .line 79
    .line 80
    const/4 v14, 0x0

    .line 81
    const/4 v15, 0x0

    .line 82
    :goto_4
    array-length v8, v2

    .line 83
    if-ge v14, v8, :cond_7

    .line 84
    .line 85
    aget-object v8, v2, v14

    .line 86
    .line 87
    move-object/from16 v18, v0

    .line 88
    .line 89
    move-object/from16 v19, v3

    .line 90
    .line 91
    move/from16 v17, v5

    .line 92
    .line 93
    move/from16 v0, p2

    .line 94
    .line 95
    move v5, v0

    .line 96
    :goto_5
    iget v3, v9, LU/U;->a:I

    .line 97
    .line 98
    if-ge v5, v3, :cond_3

    .line 99
    .line 100
    iget-object v3, v9, LU/U;->d:[LU/p;

    .line 101
    .line 102
    aget-object v3, v3, v5

    .line 103
    .line 104
    invoke-virtual {v8, v3}, Lb0/a;->D(LU/p;)I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    and-int/lit8 v3, v3, 0x7

    .line 109
    .line 110
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    add-int/lit8 v5, v5, 0x1

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_3
    aget v3, v4, v14

    .line 118
    .line 119
    if-nez v3, :cond_4

    .line 120
    .line 121
    move/from16 v3, v17

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_4
    move/from16 v3, p2

    .line 125
    .line 126
    :goto_6
    if-gt v0, v15, :cond_5

    .line 127
    .line 128
    if-ne v0, v15, :cond_6

    .line 129
    .line 130
    if-eqz v10, :cond_6

    .line 131
    .line 132
    if-nez v16, :cond_6

    .line 133
    .line 134
    if-eqz v3, :cond_6

    .line 135
    .line 136
    :cond_5
    move v15, v0

    .line 137
    move/from16 v16, v3

    .line 138
    .line 139
    move v11, v14

    .line 140
    :cond_6
    add-int/lit8 v14, v14, 0x1

    .line 141
    .line 142
    move/from16 v5, v17

    .line 143
    .line 144
    move-object/from16 v0, v18

    .line 145
    .line 146
    move-object/from16 v3, v19

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_7
    move-object/from16 v18, v0

    .line 150
    .line 151
    move-object/from16 v19, v3

    .line 152
    .line 153
    move/from16 v17, v5

    .line 154
    .line 155
    array-length v0, v2

    .line 156
    if-ne v11, v0, :cond_8

    .line 157
    .line 158
    iget v0, v9, LU/U;->a:I

    .line 159
    .line 160
    new-array v0, v0, [I

    .line 161
    .line 162
    goto :goto_8

    .line 163
    :cond_8
    aget-object v0, v2, v11

    .line 164
    .line 165
    iget v3, v9, LU/U;->a:I

    .line 166
    .line 167
    new-array v3, v3, [I

    .line 168
    .line 169
    move/from16 v5, p2

    .line 170
    .line 171
    :goto_7
    iget v8, v9, LU/U;->a:I

    .line 172
    .line 173
    if-ge v5, v8, :cond_9

    .line 174
    .line 175
    iget-object v8, v9, LU/U;->d:[LU/p;

    .line 176
    .line 177
    aget-object v8, v8, v5

    .line 178
    .line 179
    invoke-virtual {v0, v8}, Lb0/a;->D(LU/p;)I

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    aput v8, v3, v5

    .line 184
    .line 185
    add-int/lit8 v5, v5, 0x1

    .line 186
    .line 187
    goto :goto_7

    .line 188
    :cond_9
    move-object v0, v3

    .line 189
    :goto_8
    aget v3, v4, v11

    .line 190
    .line 191
    aget-object v5, v7, v11

    .line 192
    .line 193
    aput-object v9, v5, v3

    .line 194
    .line 195
    aget-object v5, v13, v11

    .line 196
    .line 197
    aput-object v0, v5, v3

    .line 198
    .line 199
    add-int/lit8 v3, v3, 0x1

    .line 200
    .line 201
    aput v3, v4, v11

    .line 202
    .line 203
    add-int/lit8 v6, v6, 0x1

    .line 204
    .line 205
    move/from16 v5, v17

    .line 206
    .line 207
    move-object/from16 v0, v18

    .line 208
    .line 209
    move-object/from16 v3, v19

    .line 210
    .line 211
    goto/16 :goto_2

    .line 212
    .line 213
    :cond_a
    move-object/from16 v18, v0

    .line 214
    .line 215
    move/from16 v17, v5

    .line 216
    .line 217
    const/16 p2, 0x0

    .line 218
    .line 219
    array-length v0, v2

    .line 220
    new-array v11, v0, [Lr0/k0;

    .line 221
    .line 222
    array-length v0, v2

    .line 223
    new-array v0, v0, [Ljava/lang/String;

    .line 224
    .line 225
    array-length v3, v2

    .line 226
    new-array v10, v3, [I

    .line 227
    .line 228
    move/from16 v3, p2

    .line 229
    .line 230
    :goto_9
    array-length v5, v2

    .line 231
    if-ge v3, v5, :cond_b

    .line 232
    .line 233
    aget v5, v4, v3

    .line 234
    .line 235
    new-instance v6, Lr0/k0;

    .line 236
    .line 237
    aget-object v8, v7, v3

    .line 238
    .line 239
    invoke-static {v5, v8}, LX/G;->O(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    check-cast v8, [LU/U;

    .line 244
    .line 245
    invoke-direct {v6, v8}, Lr0/k0;-><init>([LU/U;)V

    .line 246
    .line 247
    .line 248
    aput-object v6, v11, v3

    .line 249
    .line 250
    aget-object v6, v13, v3

    .line 251
    .line 252
    invoke-static {v5, v6}, LX/G;->O(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    check-cast v5, [[I

    .line 257
    .line 258
    aput-object v5, v13, v3

    .line 259
    .line 260
    aget-object v5, v2, v3

    .line 261
    .line 262
    invoke-virtual {v5}, Lb0/a;->k()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    aput-object v5, v0, v3

    .line 267
    .line 268
    aget-object v5, v2, v3

    .line 269
    .line 270
    iget v5, v5, Lb0/a;->l:I

    .line 271
    .line 272
    aput v5, v10, v3

    .line 273
    .line 274
    add-int/lit8 v3, v3, 0x1

    .line 275
    .line 276
    goto :goto_9

    .line 277
    :cond_b
    array-length v0, v2

    .line 278
    aget v0, v4, v0

    .line 279
    .line 280
    new-instance v14, Lr0/k0;

    .line 281
    .line 282
    array-length v2, v2

    .line 283
    aget-object v2, v7, v2

    .line 284
    .line 285
    invoke-static {v0, v2}, LX/G;->O(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    check-cast v0, [LU/U;

    .line 290
    .line 291
    invoke-direct {v14, v0}, Lr0/k0;-><init>([LU/U;)V

    .line 292
    .line 293
    .line 294
    new-instance v9, Lu0/t;

    .line 295
    .line 296
    invoke-direct/range {v9 .. v14}, Lu0/t;-><init>([I[Lr0/k0;[I[[[ILr0/k0;)V

    .line 297
    .line 298
    .line 299
    move-object/from16 v0, v18

    .line 300
    .line 301
    check-cast v0, Lu0/p;

    .line 302
    .line 303
    iget-object v2, v0, Lu0/p;->c:Ljava/lang/Object;

    .line 304
    .line 305
    monitor-enter v2

    .line 306
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    iput-object v3, v0, Lu0/p;->g:Ljava/lang/Thread;

    .line 311
    .line 312
    iget-object v3, v0, Lu0/p;->f:Lu0/j;

    .line 313
    .line 314
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 315
    iget-object v2, v0, Lu0/p;->j:Ljava/lang/Boolean;

    .line 316
    .line 317
    if-nez v2, :cond_c

    .line 318
    .line 319
    iget-object v2, v0, Lu0/p;->d:Landroid/content/Context;

    .line 320
    .line 321
    if-eqz v2, :cond_c

    .line 322
    .line 323
    invoke-static {v2}, LX/G;->K(Landroid/content/Context;)Z

    .line 324
    .line 325
    .line 326
    move-result v2

    .line 327
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    iput-object v2, v0, Lu0/p;->j:Ljava/lang/Boolean;

    .line 332
    .line 333
    :cond_c
    iget-boolean v2, v3, Lu0/j;->A:Z

    .line 334
    .line 335
    if-eqz v2, :cond_d

    .line 336
    .line 337
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 338
    .line 339
    const/16 v4, 0x20

    .line 340
    .line 341
    if-lt v2, v4, :cond_d

    .line 342
    .line 343
    iget-object v2, v0, Lu0/p;->h:LV/b;

    .line 344
    .line 345
    if-nez v2, :cond_d

    .line 346
    .line 347
    new-instance v2, LV/b;

    .line 348
    .line 349
    iget-object v4, v0, Lu0/p;->d:Landroid/content/Context;

    .line 350
    .line 351
    iget-object v5, v0, Lu0/p;->j:Ljava/lang/Boolean;

    .line 352
    .line 353
    invoke-direct {v2, v4, v0, v5}, LV/b;-><init>(Landroid/content/Context;Lu0/p;Ljava/lang/Boolean;)V

    .line 354
    .line 355
    .line 356
    iput-object v2, v0, Lu0/p;->h:LV/b;

    .line 357
    .line 358
    :cond_d
    iget v2, v9, Lu0/t;->a:I

    .line 359
    .line 360
    iget-object v4, v0, Lu0/p;->d:Landroid/content/Context;

    .line 361
    .line 362
    new-array v5, v2, [Lu0/q;

    .line 363
    .line 364
    move/from16 v6, p2

    .line 365
    .line 366
    :goto_a
    iget v7, v9, Lu0/t;->a:I

    .line 367
    .line 368
    const/4 v8, 0x2

    .line 369
    if-ge v6, v7, :cond_f

    .line 370
    .line 371
    aget v7, v10, v6

    .line 372
    .line 373
    if-ne v8, v7, :cond_e

    .line 374
    .line 375
    aget-object v7, v11, v6

    .line 376
    .line 377
    iget v7, v7, Lr0/k0;->a:I

    .line 378
    .line 379
    if-lez v7, :cond_e

    .line 380
    .line 381
    move/from16 v6, v17

    .line 382
    .line 383
    goto :goto_b

    .line 384
    :cond_e
    add-int/lit8 v6, v6, 0x1

    .line 385
    .line 386
    goto :goto_a

    .line 387
    :cond_f
    move/from16 v6, p2

    .line 388
    .line 389
    :goto_b
    new-instance v7, Lio/sentry/android/core/r;

    .line 390
    .line 391
    invoke-direct {v7, v0, v3, v6, v12}, Lio/sentry/android/core/r;-><init>(Lu0/p;Lu0/j;Z[I)V

    .line 392
    .line 393
    .line 394
    new-instance v6, LB/c;

    .line 395
    .line 396
    const/16 v14, 0xc

    .line 397
    .line 398
    invoke-direct {v6, v14}, LB/c;-><init>(I)V

    .line 399
    .line 400
    .line 401
    move/from16 v14, v17

    .line 402
    .line 403
    invoke-static {v14, v9, v13, v7, v6}, Lu0/p;->g(ILu0/t;[[[ILu0/m;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 404
    .line 405
    .line 406
    move-result-object v6

    .line 407
    if-eqz v6, :cond_10

    .line 408
    .line 409
    iget-object v7, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 410
    .line 411
    check-cast v7, Ljava/lang/Integer;

    .line 412
    .line 413
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 414
    .line 415
    .line 416
    move-result v7

    .line 417
    iget-object v14, v6, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 418
    .line 419
    check-cast v14, Lu0/q;

    .line 420
    .line 421
    aput-object v14, v5, v7

    .line 422
    .line 423
    :cond_10
    if-nez v6, :cond_11

    .line 424
    .line 425
    const/4 v6, 0x0

    .line 426
    goto :goto_c

    .line 427
    :cond_11
    iget-object v6, v6, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 428
    .line 429
    check-cast v6, Lu0/q;

    .line 430
    .line 431
    iget-object v14, v6, Lu0/q;->a:LU/U;

    .line 432
    .line 433
    iget-object v6, v6, Lu0/q;->b:[I

    .line 434
    .line 435
    aget v6, v6, p2

    .line 436
    .line 437
    iget-object v14, v14, LU/U;->d:[LU/p;

    .line 438
    .line 439
    aget-object v6, v14, v6

    .line 440
    .line 441
    iget-object v6, v6, LU/p;->d:Ljava/lang/String;

    .line 442
    .line 443
    :goto_c
    iget-object v14, v3, LU/Y;->q:LU/W;

    .line 444
    .line 445
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 446
    .line 447
    .line 448
    iget-boolean v14, v3, LU/Y;->g:Z

    .line 449
    .line 450
    if-eqz v14, :cond_12

    .line 451
    .line 452
    if-eqz v4, :cond_12

    .line 453
    .line 454
    invoke-static {v4}, LX/G;->w(Landroid/content/Context;)Landroid/graphics/Point;

    .line 455
    .line 456
    .line 457
    move-result-object v14

    .line 458
    goto :goto_d

    .line 459
    :cond_12
    const/4 v14, 0x0

    .line 460
    :goto_d
    new-instance v15, Lu0/d;

    .line 461
    .line 462
    invoke-direct {v15, v3, v6, v12, v14}, Lu0/d;-><init>(Lu0/j;Ljava/lang/String;[ILandroid/graphics/Point;)V

    .line 463
    .line 464
    .line 465
    new-instance v12, LB/c;

    .line 466
    .line 467
    const/16 v14, 0xb

    .line 468
    .line 469
    invoke-direct {v12, v14}, LB/c;-><init>(I)V

    .line 470
    .line 471
    .line 472
    invoke-static {v8, v9, v13, v15, v12}, Lu0/p;->g(ILu0/t;[[[ILu0/m;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 473
    .line 474
    .line 475
    move-result-object v12

    .line 476
    const/4 v14, 0x4

    .line 477
    if-nez v12, :cond_13

    .line 478
    .line 479
    new-instance v15, Lio/sentry/util/b;

    .line 480
    .line 481
    const/16 v16, 0x0

    .line 482
    .line 483
    const/4 v7, 0x6

    .line 484
    invoke-direct {v15, v7, v3}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 485
    .line 486
    .line 487
    new-instance v7, LB/c;

    .line 488
    .line 489
    const/16 v8, 0xa

    .line 490
    .line 491
    invoke-direct {v7, v8}, LB/c;-><init>(I)V

    .line 492
    .line 493
    .line 494
    invoke-static {v14, v9, v13, v15, v7}, Lu0/p;->g(ILu0/t;[[[ILu0/m;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 495
    .line 496
    .line 497
    move-result-object v7

    .line 498
    goto :goto_e

    .line 499
    :cond_13
    const/16 v16, 0x0

    .line 500
    .line 501
    move-object/from16 v7, v16

    .line 502
    .line 503
    :goto_e
    if-eqz v7, :cond_14

    .line 504
    .line 505
    iget-object v8, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 506
    .line 507
    check-cast v8, Ljava/lang/Integer;

    .line 508
    .line 509
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 510
    .line 511
    .line 512
    move-result v8

    .line 513
    iget-object v7, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 514
    .line 515
    check-cast v7, Lu0/q;

    .line 516
    .line 517
    aput-object v7, v5, v8

    .line 518
    .line 519
    goto :goto_f

    .line 520
    :cond_14
    if-eqz v12, :cond_15

    .line 521
    .line 522
    iget-object v7, v12, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 523
    .line 524
    check-cast v7, Ljava/lang/Integer;

    .line 525
    .line 526
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 527
    .line 528
    .line 529
    move-result v7

    .line 530
    iget-object v8, v12, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 531
    .line 532
    check-cast v8, Lu0/q;

    .line 533
    .line 534
    aput-object v8, v5, v7

    .line 535
    .line 536
    :cond_15
    :goto_f
    iget-boolean v7, v3, LU/Y;->t:Z

    .line 537
    .line 538
    if-eqz v7, :cond_19

    .line 539
    .line 540
    if-nez v4, :cond_16

    .line 541
    .line 542
    goto :goto_10

    .line 543
    :cond_16
    const-string v7, "captioning"

    .line 544
    .line 545
    invoke-virtual {v4, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v4

    .line 549
    check-cast v4, Landroid/view/accessibility/CaptioningManager;

    .line 550
    .line 551
    if-eqz v4, :cond_19

    .line 552
    .line 553
    invoke-virtual {v4}, Landroid/view/accessibility/CaptioningManager;->isEnabled()Z

    .line 554
    .line 555
    .line 556
    move-result v7

    .line 557
    if-nez v7, :cond_17

    .line 558
    .line 559
    goto :goto_10

    .line 560
    :cond_17
    invoke-virtual {v4}, Landroid/view/accessibility/CaptioningManager;->getLocale()Ljava/util/Locale;

    .line 561
    .line 562
    .line 563
    move-result-object v4

    .line 564
    if-nez v4, :cond_18

    .line 565
    .line 566
    goto :goto_10

    .line 567
    :cond_18
    sget-object v7, LX/G;->a:Ljava/lang/String;

    .line 568
    .line 569
    invoke-virtual {v4}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v4

    .line 573
    goto :goto_11

    .line 574
    :cond_19
    :goto_10
    move-object/from16 v4, v16

    .line 575
    .line 576
    :goto_11
    new-instance v7, LL1/c;

    .line 577
    .line 578
    invoke-direct {v7, v3, v6, v4}, LL1/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 579
    .line 580
    .line 581
    new-instance v4, LB/c;

    .line 582
    .line 583
    const/16 v6, 0xd

    .line 584
    .line 585
    invoke-direct {v4, v6}, LB/c;-><init>(I)V

    .line 586
    .line 587
    .line 588
    const/4 v6, 0x3

    .line 589
    invoke-static {v6, v9, v13, v7, v4}, Lu0/p;->g(ILu0/t;[[[ILu0/m;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 590
    .line 591
    .line 592
    move-result-object v4

    .line 593
    if-eqz v4, :cond_1a

    .line 594
    .line 595
    iget-object v7, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 596
    .line 597
    check-cast v7, Ljava/lang/Integer;

    .line 598
    .line 599
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 600
    .line 601
    .line 602
    move-result v7

    .line 603
    iget-object v4, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 604
    .line 605
    check-cast v4, Lu0/q;

    .line 606
    .line 607
    aput-object v4, v5, v7

    .line 608
    .line 609
    :cond_1a
    move/from16 v4, p2

    .line 610
    .line 611
    :goto_12
    if-ge v4, v2, :cond_22

    .line 612
    .line 613
    aget v7, v10, v4

    .line 614
    .line 615
    const/4 v8, 0x2

    .line 616
    if-eq v7, v8, :cond_21

    .line 617
    .line 618
    const/4 v8, 0x1

    .line 619
    if-eq v7, v8, :cond_21

    .line 620
    .line 621
    if-eq v7, v6, :cond_21

    .line 622
    .line 623
    if-eq v7, v14, :cond_21

    .line 624
    .line 625
    aget-object v7, v11, v4

    .line 626
    .line 627
    aget-object v8, v13, v4

    .line 628
    .line 629
    move/from16 v12, p2

    .line 630
    .line 631
    move v15, v12

    .line 632
    move-object/from16 v6, v16

    .line 633
    .line 634
    move-object/from16 v20, v6

    .line 635
    .line 636
    :goto_13
    iget v14, v7, Lr0/k0;->a:I

    .line 637
    .line 638
    if-ge v12, v14, :cond_1f

    .line 639
    .line 640
    invoke-virtual {v7, v12}, Lr0/k0;->a(I)LU/U;

    .line 641
    .line 642
    .line 643
    move-result-object v14

    .line 644
    aget-object v21, v8, v12

    .line 645
    .line 646
    move/from16 v22, v4

    .line 647
    .line 648
    move-object/from16 v23, v7

    .line 649
    .line 650
    move-object/from16 v4, v20

    .line 651
    .line 652
    move/from16 v20, v15

    .line 653
    .line 654
    move-object v15, v6

    .line 655
    move/from16 v6, p2

    .line 656
    .line 657
    :goto_14
    iget v7, v14, LU/U;->a:I

    .line 658
    .line 659
    if-ge v6, v7, :cond_1e

    .line 660
    .line 661
    aget v7, v21, v6

    .line 662
    .line 663
    move/from16 v24, v6

    .line 664
    .line 665
    iget-boolean v6, v3, Lu0/j;->B:Z

    .line 666
    .line 667
    invoke-static {v7, v6}, Lb0/a;->n(IZ)Z

    .line 668
    .line 669
    .line 670
    move-result v6

    .line 671
    if-eqz v6, :cond_1c

    .line 672
    .line 673
    iget-object v6, v14, LU/U;->d:[LU/p;

    .line 674
    .line 675
    aget-object v6, v6, v24

    .line 676
    .line 677
    new-instance v7, Lu0/h;

    .line 678
    .line 679
    move-object/from16 v25, v8

    .line 680
    .line 681
    aget v8, v21, v24

    .line 682
    .line 683
    invoke-direct {v7, v6, v8}, Lu0/h;-><init>(LU/p;I)V

    .line 684
    .line 685
    .line 686
    if-eqz v4, :cond_1b

    .line 687
    .line 688
    sget-object v6, Lv2/z;->a:Lv2/x;

    .line 689
    .line 690
    iget-boolean v8, v7, Lu0/h;->l:Z

    .line 691
    .line 692
    move-object/from16 v26, v10

    .line 693
    .line 694
    iget-boolean v10, v4, Lu0/h;->l:Z

    .line 695
    .line 696
    invoke-virtual {v6, v8, v10}, Lv2/x;->c(ZZ)Lv2/z;

    .line 697
    .line 698
    .line 699
    move-result-object v6

    .line 700
    iget-boolean v8, v7, Lu0/h;->k:Z

    .line 701
    .line 702
    iget-boolean v10, v4, Lu0/h;->k:Z

    .line 703
    .line 704
    invoke-virtual {v6, v8, v10}, Lv2/z;->c(ZZ)Lv2/z;

    .line 705
    .line 706
    .line 707
    move-result-object v6

    .line 708
    invoke-virtual {v6}, Lv2/z;->e()I

    .line 709
    .line 710
    .line 711
    move-result v6

    .line 712
    if-lez v6, :cond_1d

    .line 713
    .line 714
    goto :goto_15

    .line 715
    :cond_1b
    move-object/from16 v26, v10

    .line 716
    .line 717
    :goto_15
    move-object v4, v7

    .line 718
    move-object v15, v14

    .line 719
    move/from16 v20, v24

    .line 720
    .line 721
    goto :goto_16

    .line 722
    :cond_1c
    move-object/from16 v25, v8

    .line 723
    .line 724
    move-object/from16 v26, v10

    .line 725
    .line 726
    :cond_1d
    :goto_16
    add-int/lit8 v6, v24, 0x1

    .line 727
    .line 728
    move-object/from16 v8, v25

    .line 729
    .line 730
    move-object/from16 v10, v26

    .line 731
    .line 732
    goto :goto_14

    .line 733
    :cond_1e
    move-object/from16 v25, v8

    .line 734
    .line 735
    move-object/from16 v26, v10

    .line 736
    .line 737
    add-int/lit8 v12, v12, 0x1

    .line 738
    .line 739
    move-object v6, v15

    .line 740
    move/from16 v15, v20

    .line 741
    .line 742
    move-object/from16 v7, v23

    .line 743
    .line 744
    move-object/from16 v20, v4

    .line 745
    .line 746
    move/from16 v4, v22

    .line 747
    .line 748
    goto :goto_13

    .line 749
    :cond_1f
    move/from16 v22, v4

    .line 750
    .line 751
    move-object/from16 v26, v10

    .line 752
    .line 753
    if-nez v6, :cond_20

    .line 754
    .line 755
    move-object/from16 v4, v16

    .line 756
    .line 757
    goto :goto_17

    .line 758
    :cond_20
    new-instance v4, Lu0/q;

    .line 759
    .line 760
    filled-new-array {v15}, [I

    .line 761
    .line 762
    .line 763
    move-result-object v7

    .line 764
    move/from16 v8, p2

    .line 765
    .line 766
    invoke-direct {v4, v8, v6, v7}, Lu0/q;-><init>(ILU/U;[I)V

    .line 767
    .line 768
    .line 769
    :goto_17
    aput-object v4, v5, v22

    .line 770
    .line 771
    goto :goto_18

    .line 772
    :cond_21
    move/from16 v22, v4

    .line 773
    .line 774
    move-object/from16 v26, v10

    .line 775
    .line 776
    :goto_18
    add-int/lit8 v4, v22, 0x1

    .line 777
    .line 778
    move-object/from16 v10, v26

    .line 779
    .line 780
    const/16 p2, 0x0

    .line 781
    .line 782
    const/4 v6, 0x3

    .line 783
    const/4 v14, 0x4

    .line 784
    goto/16 :goto_12

    .line 785
    .line 786
    :cond_22
    iget v4, v9, Lu0/t;->a:I

    .line 787
    .line 788
    iget-object v6, v9, Lu0/t;->c:[Lr0/k0;

    .line 789
    .line 790
    new-instance v7, Ljava/util/HashMap;

    .line 791
    .line 792
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 793
    .line 794
    .line 795
    const/4 v8, 0x0

    .line 796
    :goto_19
    if-ge v8, v4, :cond_23

    .line 797
    .line 798
    aget-object v10, v6, v8

    .line 799
    .line 800
    invoke-static {v10, v3, v7}, Lu0/p;->c(Lr0/k0;Lu0/j;Ljava/util/HashMap;)V

    .line 801
    .line 802
    .line 803
    add-int/lit8 v8, v8, 0x1

    .line 804
    .line 805
    goto :goto_19

    .line 806
    :cond_23
    iget-object v8, v9, Lu0/t;->f:Lr0/k0;

    .line 807
    .line 808
    invoke-static {v8, v3, v7}, Lu0/p;->c(Lr0/k0;Lu0/j;Ljava/util/HashMap;)V

    .line 809
    .line 810
    .line 811
    const/4 v8, 0x0

    .line 812
    :goto_1a
    const/4 v10, -0x1

    .line 813
    if-ge v8, v4, :cond_26

    .line 814
    .line 815
    iget-object v11, v9, Lu0/t;->b:[I

    .line 816
    .line 817
    aget v11, v11, v8

    .line 818
    .line 819
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 820
    .line 821
    .line 822
    move-result-object v11

    .line 823
    invoke-virtual {v7, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 824
    .line 825
    .line 826
    move-result-object v11

    .line 827
    check-cast v11, LU/V;

    .line 828
    .line 829
    if-nez v11, :cond_24

    .line 830
    .line 831
    goto :goto_1c

    .line 832
    :cond_24
    iget-object v12, v11, LU/V;->a:LU/U;

    .line 833
    .line 834
    iget-object v11, v11, LU/V;->b:Lv2/I;

    .line 835
    .line 836
    invoke-virtual {v11}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 837
    .line 838
    .line 839
    move-result v13

    .line 840
    if-nez v13, :cond_25

    .line 841
    .line 842
    aget-object v13, v6, v8

    .line 843
    .line 844
    invoke-virtual {v13, v12}, Lr0/k0;->b(LU/U;)I

    .line 845
    .line 846
    .line 847
    move-result v13

    .line 848
    if-eq v13, v10, :cond_25

    .line 849
    .line 850
    new-instance v10, Lu0/q;

    .line 851
    .line 852
    invoke-static {v11}, Lw1/g;->o(Ljava/util/Collection;)[I

    .line 853
    .line 854
    .line 855
    move-result-object v11

    .line 856
    const/4 v13, 0x0

    .line 857
    invoke-direct {v10, v13, v12, v11}, Lu0/q;-><init>(ILU/U;[I)V

    .line 858
    .line 859
    .line 860
    goto :goto_1b

    .line 861
    :cond_25
    move-object/from16 v10, v16

    .line 862
    .line 863
    :goto_1b
    aput-object v10, v5, v8

    .line 864
    .line 865
    :goto_1c
    add-int/lit8 v8, v8, 0x1

    .line 866
    .line 867
    goto :goto_1a

    .line 868
    :cond_26
    iget v4, v9, Lu0/t;->a:I

    .line 869
    .line 870
    const/4 v6, 0x0

    .line 871
    :goto_1d
    if-ge v6, v4, :cond_2a

    .line 872
    .line 873
    iget-object v7, v9, Lu0/t;->c:[Lr0/k0;

    .line 874
    .line 875
    aget-object v7, v7, v6

    .line 876
    .line 877
    iget-object v8, v3, Lu0/j;->D:Landroid/util/SparseArray;

    .line 878
    .line 879
    invoke-virtual {v8, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 880
    .line 881
    .line 882
    move-result-object v8

    .line 883
    check-cast v8, Ljava/util/Map;

    .line 884
    .line 885
    if-eqz v8, :cond_29

    .line 886
    .line 887
    invoke-interface {v8, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 888
    .line 889
    .line 890
    move-result v8

    .line 891
    if-eqz v8, :cond_29

    .line 892
    .line 893
    iget-object v8, v3, Lu0/j;->D:Landroid/util/SparseArray;

    .line 894
    .line 895
    invoke-virtual {v8, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 896
    .line 897
    .line 898
    move-result-object v8

    .line 899
    check-cast v8, Ljava/util/Map;

    .line 900
    .line 901
    if-eqz v8, :cond_28

    .line 902
    .line 903
    invoke-interface {v8, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 904
    .line 905
    .line 906
    move-result-object v7

    .line 907
    if-nez v7, :cond_27

    .line 908
    .line 909
    goto :goto_1e

    .line 910
    :cond_27
    new-instance v0, Ljava/lang/ClassCastException;

    .line 911
    .line 912
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 913
    .line 914
    .line 915
    throw v0

    .line 916
    :cond_28
    :goto_1e
    aput-object v16, v5, v6

    .line 917
    .line 918
    :cond_29
    add-int/lit8 v6, v6, 0x1

    .line 919
    .line 920
    goto :goto_1d

    .line 921
    :cond_2a
    const/4 v4, 0x0

    .line 922
    :goto_1f
    if-ge v4, v2, :cond_2d

    .line 923
    .line 924
    iget-object v6, v9, Lu0/t;->b:[I

    .line 925
    .line 926
    aget v6, v6, v4

    .line 927
    .line 928
    iget-object v7, v3, Lu0/j;->E:Landroid/util/SparseBooleanArray;

    .line 929
    .line 930
    invoke-virtual {v7, v4}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 931
    .line 932
    .line 933
    move-result v7

    .line 934
    if-nez v7, :cond_2b

    .line 935
    .line 936
    iget-object v7, v3, LU/Y;->v:Lv2/M;

    .line 937
    .line 938
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 939
    .line 940
    .line 941
    move-result-object v6

    .line 942
    invoke-virtual {v7, v6}, Lv2/D;->contains(Ljava/lang/Object;)Z

    .line 943
    .line 944
    .line 945
    move-result v6

    .line 946
    if-eqz v6, :cond_2c

    .line 947
    .line 948
    :cond_2b
    aput-object v16, v5, v4

    .line 949
    .line 950
    :cond_2c
    add-int/lit8 v4, v4, 0x1

    .line 951
    .line 952
    goto :goto_1f

    .line 953
    :cond_2d
    iget-object v4, v0, Lu0/p;->e:Ln1/k;

    .line 954
    .line 955
    iget-object v0, v0, Lu0/u;->b:Lv0/d;

    .line 956
    .line 957
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 958
    .line 959
    .line 960
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 961
    .line 962
    .line 963
    new-instance v4, Ljava/util/ArrayList;

    .line 964
    .line 965
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 966
    .line 967
    .line 968
    const/4 v6, 0x0

    .line 969
    :goto_20
    array-length v7, v5

    .line 970
    const-wide/16 v11, 0x0

    .line 971
    .line 972
    if-ge v6, v7, :cond_2f

    .line 973
    .line 974
    aget-object v7, v5, v6

    .line 975
    .line 976
    if-eqz v7, :cond_2e

    .line 977
    .line 978
    iget-object v7, v7, Lu0/q;->b:[I

    .line 979
    .line 980
    array-length v7, v7

    .line 981
    const/4 v14, 0x1

    .line 982
    if-le v7, v14, :cond_2e

    .line 983
    .line 984
    invoke-static {}, Lv2/I;->i()Lv2/F;

    .line 985
    .line 986
    .line 987
    move-result-object v7

    .line 988
    new-instance v8, Lu0/a;

    .line 989
    .line 990
    invoke-direct {v8, v11, v12, v11, v12}, Lu0/a;-><init>(JJ)V

    .line 991
    .line 992
    .line 993
    invoke-virtual {v7, v8}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 994
    .line 995
    .line 996
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 997
    .line 998
    .line 999
    move-object/from16 v7, v16

    .line 1000
    .line 1001
    goto :goto_21

    .line 1002
    :cond_2e
    move-object/from16 v7, v16

    .line 1003
    .line 1004
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1005
    .line 1006
    .line 1007
    :goto_21
    add-int/lit8 v6, v6, 0x1

    .line 1008
    .line 1009
    move-object/from16 v16, v7

    .line 1010
    .line 1011
    goto :goto_20

    .line 1012
    :cond_2f
    move-object/from16 v7, v16

    .line 1013
    .line 1014
    array-length v6, v5

    .line 1015
    new-array v8, v6, [[J

    .line 1016
    .line 1017
    const/4 v13, 0x0

    .line 1018
    :goto_22
    array-length v14, v5

    .line 1019
    const-wide/16 v15, -0x1

    .line 1020
    .line 1021
    if-ge v13, v14, :cond_33

    .line 1022
    .line 1023
    aget-object v14, v5, v13

    .line 1024
    .line 1025
    if-nez v14, :cond_30

    .line 1026
    .line 1027
    const/4 v7, 0x0

    .line 1028
    new-array v14, v7, [J

    .line 1029
    .line 1030
    aput-object v14, v8, v13

    .line 1031
    .line 1032
    goto :goto_24

    .line 1033
    :cond_30
    iget-object v7, v14, Lu0/q;->b:[I

    .line 1034
    .line 1035
    array-length v11, v7

    .line 1036
    new-array v11, v11, [J

    .line 1037
    .line 1038
    aput-object v11, v8, v13

    .line 1039
    .line 1040
    const/4 v11, 0x0

    .line 1041
    :goto_23
    array-length v12, v7

    .line 1042
    if-ge v11, v12, :cond_32

    .line 1043
    .line 1044
    iget-object v12, v14, Lu0/q;->a:LU/U;

    .line 1045
    .line 1046
    aget v20, v7, v11

    .line 1047
    .line 1048
    iget-object v12, v12, LU/U;->d:[LU/p;

    .line 1049
    .line 1050
    aget-object v12, v12, v20

    .line 1051
    .line 1052
    iget v12, v12, LU/p;->j:I

    .line 1053
    .line 1054
    move/from16 v23, v11

    .line 1055
    .line 1056
    int-to-long v10, v12

    .line 1057
    aget-object v12, v8, v13

    .line 1058
    .line 1059
    cmp-long v24, v10, v15

    .line 1060
    .line 1061
    if-nez v24, :cond_31

    .line 1062
    .line 1063
    const-wide/16 v10, 0x0

    .line 1064
    .line 1065
    :cond_31
    aput-wide v10, v12, v23

    .line 1066
    .line 1067
    add-int/lit8 v11, v23, 0x1

    .line 1068
    .line 1069
    const/4 v10, -0x1

    .line 1070
    goto :goto_23

    .line 1071
    :cond_32
    aget-object v7, v8, v13

    .line 1072
    .line 1073
    invoke-static {v7}, Ljava/util/Arrays;->sort([J)V

    .line 1074
    .line 1075
    .line 1076
    :goto_24
    add-int/lit8 v13, v13, 0x1

    .line 1077
    .line 1078
    const/4 v7, 0x0

    .line 1079
    const/4 v10, -0x1

    .line 1080
    const-wide/16 v11, 0x0

    .line 1081
    .line 1082
    goto :goto_22

    .line 1083
    :cond_33
    new-array v7, v6, [I

    .line 1084
    .line 1085
    new-array v10, v6, [J

    .line 1086
    .line 1087
    const/4 v11, 0x0

    .line 1088
    :goto_25
    if-ge v11, v6, :cond_35

    .line 1089
    .line 1090
    aget-object v12, v8, v11

    .line 1091
    .line 1092
    array-length v13, v12

    .line 1093
    if-nez v13, :cond_34

    .line 1094
    .line 1095
    const-wide/16 v23, 0x0

    .line 1096
    .line 1097
    goto :goto_26

    .line 1098
    :cond_34
    const/4 v13, 0x0

    .line 1099
    aget-wide v23, v12, v13

    .line 1100
    .line 1101
    :goto_26
    aput-wide v23, v10, v11

    .line 1102
    .line 1103
    add-int/lit8 v11, v11, 0x1

    .line 1104
    .line 1105
    goto :goto_25

    .line 1106
    :cond_35
    invoke-static {v4, v10}, Lu0/b;->v(Ljava/util/ArrayList;[J)V

    .line 1107
    .line 1108
    .line 1109
    const-string v11, "expectedValuesPerKey"

    .line 1110
    .line 1111
    const/4 v12, 0x2

    .line 1112
    invoke-static {v12, v11}, Lv2/r;->d(ILjava/lang/String;)V

    .line 1113
    .line 1114
    .line 1115
    new-instance v11, Ljava/util/TreeMap;

    .line 1116
    .line 1117
    sget-object v12, Lv2/Y;->l:Lv2/Y;

    .line 1118
    .line 1119
    invoke-direct {v11, v12}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    .line 1120
    .line 1121
    .line 1122
    new-instance v12, Lv2/V;

    .line 1123
    .line 1124
    invoke-direct {v12}, Lv2/V;-><init>()V

    .line 1125
    .line 1126
    .line 1127
    new-instance v13, Lv2/W;

    .line 1128
    .line 1129
    invoke-direct {v13, v11}, Lv2/W;-><init>(Ljava/util/Map;)V

    .line 1130
    .line 1131
    .line 1132
    iput-object v12, v13, Lv2/W;->p:Lv2/V;

    .line 1133
    .line 1134
    const/4 v11, 0x0

    .line 1135
    :goto_27
    if-ge v11, v6, :cond_3e

    .line 1136
    .line 1137
    aget-object v12, v8, v11

    .line 1138
    .line 1139
    array-length v14, v12

    .line 1140
    move-wide/from16 v21, v15

    .line 1141
    .line 1142
    const/4 v15, 0x1

    .line 1143
    if-gt v14, v15, :cond_36

    .line 1144
    .line 1145
    move-object/from16 v24, v0

    .line 1146
    .line 1147
    move/from16 v16, v6

    .line 1148
    .line 1149
    move-object/from16 v18, v7

    .line 1150
    .line 1151
    goto/16 :goto_2d

    .line 1152
    .line 1153
    :cond_36
    array-length v12, v12

    .line 1154
    new-array v14, v12, [D

    .line 1155
    .line 1156
    move-object/from16 v24, v0

    .line 1157
    .line 1158
    const/4 v15, 0x0

    .line 1159
    :goto_28
    aget-object v0, v8, v11

    .line 1160
    .line 1161
    move/from16 v16, v6

    .line 1162
    .line 1163
    array-length v6, v0

    .line 1164
    const-wide/16 v25, 0x0

    .line 1165
    .line 1166
    if-ge v15, v6, :cond_38

    .line 1167
    .line 1168
    move-object/from16 v18, v7

    .line 1169
    .line 1170
    aget-wide v6, v0, v15

    .line 1171
    .line 1172
    cmp-long v0, v6, v21

    .line 1173
    .line 1174
    if-nez v0, :cond_37

    .line 1175
    .line 1176
    goto :goto_29

    .line 1177
    :cond_37
    long-to-double v6, v6

    .line 1178
    invoke-static {v6, v7}, Ljava/lang/Math;->log(D)D

    .line 1179
    .line 1180
    .line 1181
    move-result-wide v25

    .line 1182
    :goto_29
    aput-wide v25, v14, v15

    .line 1183
    .line 1184
    add-int/lit8 v15, v15, 0x1

    .line 1185
    .line 1186
    move/from16 v6, v16

    .line 1187
    .line 1188
    move-object/from16 v7, v18

    .line 1189
    .line 1190
    goto :goto_28

    .line 1191
    :cond_38
    move-object/from16 v18, v7

    .line 1192
    .line 1193
    add-int/lit8 v12, v12, -0x1

    .line 1194
    .line 1195
    aget-wide v6, v14, v12

    .line 1196
    .line 1197
    const/4 v0, 0x0

    .line 1198
    aget-wide v27, v14, v0

    .line 1199
    .line 1200
    sub-double v6, v6, v27

    .line 1201
    .line 1202
    const/4 v0, 0x0

    .line 1203
    :goto_2a
    if-ge v0, v12, :cond_3d

    .line 1204
    .line 1205
    aget-wide v27, v14, v0

    .line 1206
    .line 1207
    add-int/lit8 v0, v0, 0x1

    .line 1208
    .line 1209
    aget-wide v29, v14, v0

    .line 1210
    .line 1211
    add-double v27, v27, v29

    .line 1212
    .line 1213
    const-wide/high16 v29, 0x3fe0000000000000L    # 0.5

    .line 1214
    .line 1215
    mul-double v27, v27, v29

    .line 1216
    .line 1217
    cmpl-double v15, v6, v25

    .line 1218
    .line 1219
    if-nez v15, :cond_39

    .line 1220
    .line 1221
    const-wide/high16 v27, 0x3ff0000000000000L    # 1.0

    .line 1222
    .line 1223
    goto :goto_2b

    .line 1224
    :cond_39
    const/4 v15, 0x0

    .line 1225
    aget-wide v29, v14, v15

    .line 1226
    .line 1227
    sub-double v27, v27, v29

    .line 1228
    .line 1229
    div-double v27, v27, v6

    .line 1230
    .line 1231
    :goto_2b
    invoke-static/range {v27 .. v28}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v15

    .line 1235
    move/from16 v23, v0

    .line 1236
    .line 1237
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1238
    .line 1239
    .line 1240
    move-result-object v0

    .line 1241
    move-wide/from16 v27, v6

    .line 1242
    .line 1243
    iget-object v6, v13, Lv2/W;->n:Ljava/util/Map;

    .line 1244
    .line 1245
    invoke-interface {v6, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v7

    .line 1249
    check-cast v7, Ljava/util/Collection;

    .line 1250
    .line 1251
    if-nez v7, :cond_3b

    .line 1252
    .line 1253
    invoke-virtual {v13}, Lv2/W;->g()Ljava/util/Collection;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v7

    .line 1257
    invoke-interface {v7, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1258
    .line 1259
    .line 1260
    move-result v0

    .line 1261
    if-eqz v0, :cond_3a

    .line 1262
    .line 1263
    iget v0, v13, Lv2/W;->o:I

    .line 1264
    .line 1265
    const/16 v17, 0x1

    .line 1266
    .line 1267
    add-int/lit8 v0, v0, 0x1

    .line 1268
    .line 1269
    iput v0, v13, Lv2/W;->o:I

    .line 1270
    .line 1271
    invoke-interface {v6, v15, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1272
    .line 1273
    .line 1274
    goto :goto_2c

    .line 1275
    :cond_3a
    new-instance v0, Ljava/lang/AssertionError;

    .line 1276
    .line 1277
    const-string v2, "New Collection violated the Collection spec"

    .line 1278
    .line 1279
    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 1280
    .line 1281
    .line 1282
    throw v0

    .line 1283
    :cond_3b
    const/16 v17, 0x1

    .line 1284
    .line 1285
    invoke-interface {v7, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1286
    .line 1287
    .line 1288
    move-result v0

    .line 1289
    if-eqz v0, :cond_3c

    .line 1290
    .line 1291
    iget v0, v13, Lv2/W;->o:I

    .line 1292
    .line 1293
    add-int/lit8 v0, v0, 0x1

    .line 1294
    .line 1295
    iput v0, v13, Lv2/W;->o:I

    .line 1296
    .line 1297
    :cond_3c
    :goto_2c
    move/from16 v0, v23

    .line 1298
    .line 1299
    move-wide/from16 v6, v27

    .line 1300
    .line 1301
    goto :goto_2a

    .line 1302
    :cond_3d
    :goto_2d
    add-int/lit8 v11, v11, 0x1

    .line 1303
    .line 1304
    move/from16 v6, v16

    .line 1305
    .line 1306
    move-object/from16 v7, v18

    .line 1307
    .line 1308
    move-wide/from16 v15, v21

    .line 1309
    .line 1310
    move-object/from16 v0, v24

    .line 1311
    .line 1312
    goto/16 :goto_27

    .line 1313
    .line 1314
    :cond_3e
    move-object/from16 v24, v0

    .line 1315
    .line 1316
    move-object/from16 v18, v7

    .line 1317
    .line 1318
    iget-object v0, v13, Lv2/o;->l:Ljava/util/Collection;

    .line 1319
    .line 1320
    if-nez v0, :cond_3f

    .line 1321
    .line 1322
    new-instance v0, Lv2/n;

    .line 1323
    .line 1324
    const/4 v15, 0x0

    .line 1325
    invoke-direct {v0, v15, v13}, Lv2/n;-><init>(ILjava/io/Serializable;)V

    .line 1326
    .line 1327
    .line 1328
    iput-object v0, v13, Lv2/o;->l:Ljava/util/Collection;

    .line 1329
    .line 1330
    :cond_3f
    invoke-static {v0}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    .line 1331
    .line 1332
    .line 1333
    move-result-object v0

    .line 1334
    const/4 v6, 0x0

    .line 1335
    :goto_2e
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 1336
    .line 1337
    .line 1338
    move-result v7

    .line 1339
    if-ge v6, v7, :cond_40

    .line 1340
    .line 1341
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v7

    .line 1345
    check-cast v7, Ljava/lang/Integer;

    .line 1346
    .line 1347
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 1348
    .line 1349
    .line 1350
    move-result v7

    .line 1351
    aget v11, v18, v7

    .line 1352
    .line 1353
    const/16 v17, 0x1

    .line 1354
    .line 1355
    add-int/lit8 v11, v11, 0x1

    .line 1356
    .line 1357
    aput v11, v18, v7

    .line 1358
    .line 1359
    aget-object v12, v8, v7

    .line 1360
    .line 1361
    aget-wide v11, v12, v11

    .line 1362
    .line 1363
    aput-wide v11, v10, v7

    .line 1364
    .line 1365
    invoke-static {v4, v10}, Lu0/b;->v(Ljava/util/ArrayList;[J)V

    .line 1366
    .line 1367
    .line 1368
    add-int/lit8 v6, v6, 0x1

    .line 1369
    .line 1370
    goto :goto_2e

    .line 1371
    :cond_40
    const/4 v0, 0x0

    .line 1372
    :goto_2f
    array-length v6, v5

    .line 1373
    if-ge v0, v6, :cond_42

    .line 1374
    .line 1375
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1376
    .line 1377
    .line 1378
    move-result-object v6

    .line 1379
    if-eqz v6, :cond_41

    .line 1380
    .line 1381
    aget-wide v6, v10, v0

    .line 1382
    .line 1383
    const-wide/16 v11, 0x2

    .line 1384
    .line 1385
    mul-long/2addr v6, v11

    .line 1386
    aput-wide v6, v10, v0

    .line 1387
    .line 1388
    :cond_41
    add-int/lit8 v0, v0, 0x1

    .line 1389
    .line 1390
    goto :goto_2f

    .line 1391
    :cond_42
    invoke-static {v4, v10}, Lu0/b;->v(Ljava/util/ArrayList;[J)V

    .line 1392
    .line 1393
    .line 1394
    invoke-static {}, Lv2/I;->i()Lv2/F;

    .line 1395
    .line 1396
    .line 1397
    move-result-object v0

    .line 1398
    const/4 v6, 0x0

    .line 1399
    :goto_30
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 1400
    .line 1401
    .line 1402
    move-result v7

    .line 1403
    if-ge v6, v7, :cond_44

    .line 1404
    .line 1405
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1406
    .line 1407
    .line 1408
    move-result-object v7

    .line 1409
    check-cast v7, Lv2/F;

    .line 1410
    .line 1411
    if-nez v7, :cond_43

    .line 1412
    .line 1413
    sget-object v7, Lv2/a0;->o:Lv2/a0;

    .line 1414
    .line 1415
    goto :goto_31

    .line 1416
    :cond_43
    invoke-virtual {v7}, Lv2/F;->f()Lv2/a0;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v7

    .line 1420
    :goto_31
    invoke-virtual {v0, v7}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 1421
    .line 1422
    .line 1423
    add-int/lit8 v6, v6, 0x1

    .line 1424
    .line 1425
    goto :goto_30

    .line 1426
    :cond_44
    invoke-virtual {v0}, Lv2/F;->f()Lv2/a0;

    .line 1427
    .line 1428
    .line 1429
    move-result-object v0

    .line 1430
    array-length v4, v5

    .line 1431
    new-array v4, v4, [Lu0/r;

    .line 1432
    .line 1433
    const/4 v8, 0x0

    .line 1434
    :goto_32
    array-length v6, v5

    .line 1435
    if-ge v8, v6, :cond_48

    .line 1436
    .line 1437
    aget-object v6, v5, v8

    .line 1438
    .line 1439
    if-eqz v6, :cond_47

    .line 1440
    .line 1441
    iget-object v7, v6, Lu0/q;->b:[I

    .line 1442
    .line 1443
    array-length v10, v7

    .line 1444
    if-nez v10, :cond_45

    .line 1445
    .line 1446
    goto :goto_34

    .line 1447
    :cond_45
    array-length v10, v7

    .line 1448
    const/4 v14, 0x1

    .line 1449
    if-ne v10, v14, :cond_46

    .line 1450
    .line 1451
    new-instance v10, Lu0/s;

    .line 1452
    .line 1453
    iget-object v6, v6, Lu0/q;->a:LU/U;

    .line 1454
    .line 1455
    const/4 v13, 0x0

    .line 1456
    aget v7, v7, v13

    .line 1457
    .line 1458
    filled-new-array {v7}, [I

    .line 1459
    .line 1460
    .line 1461
    move-result-object v7

    .line 1462
    invoke-direct {v10, v6, v7}, Lu0/c;-><init>(LU/U;[I)V

    .line 1463
    .line 1464
    .line 1465
    goto :goto_33

    .line 1466
    :cond_46
    iget-object v6, v6, Lu0/q;->a:LU/U;

    .line 1467
    .line 1468
    invoke-virtual {v0, v8}, Lv2/a0;->get(I)Ljava/lang/Object;

    .line 1469
    .line 1470
    .line 1471
    move-result-object v10

    .line 1472
    move-object/from16 v31, v10

    .line 1473
    .line 1474
    check-cast v31, Lv2/I;

    .line 1475
    .line 1476
    new-instance v21, Lu0/b;

    .line 1477
    .line 1478
    const/16 v10, 0x2710

    .line 1479
    .line 1480
    int-to-long v10, v10

    .line 1481
    const/16 v12, 0x61a8

    .line 1482
    .line 1483
    int-to-long v12, v12

    .line 1484
    move-wide/from16 v29, v12

    .line 1485
    .line 1486
    move-object/from16 v22, v6

    .line 1487
    .line 1488
    move-object/from16 v23, v7

    .line 1489
    .line 1490
    move-wide/from16 v25, v10

    .line 1491
    .line 1492
    move-wide/from16 v27, v12

    .line 1493
    .line 1494
    invoke-direct/range {v21 .. v31}, Lu0/b;-><init>(LU/U;[ILv0/d;JJJLv2/I;)V

    .line 1495
    .line 1496
    .line 1497
    move-object/from16 v10, v21

    .line 1498
    .line 1499
    :goto_33
    aput-object v10, v4, v8

    .line 1500
    .line 1501
    :cond_47
    :goto_34
    add-int/lit8 v8, v8, 0x1

    .line 1502
    .line 1503
    goto :goto_32

    .line 1504
    :cond_48
    new-array v0, v2, [Lb0/l0;

    .line 1505
    .line 1506
    const/4 v8, 0x0

    .line 1507
    :goto_35
    const/4 v5, -0x2

    .line 1508
    if-ge v8, v2, :cond_4c

    .line 1509
    .line 1510
    iget-object v6, v9, Lu0/t;->b:[I

    .line 1511
    .line 1512
    aget v6, v6, v8

    .line 1513
    .line 1514
    iget-object v7, v3, Lu0/j;->E:Landroid/util/SparseBooleanArray;

    .line 1515
    .line 1516
    invoke-virtual {v7, v8}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 1517
    .line 1518
    .line 1519
    move-result v7

    .line 1520
    if-nez v7, :cond_4b

    .line 1521
    .line 1522
    iget-object v7, v3, LU/Y;->v:Lv2/M;

    .line 1523
    .line 1524
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1525
    .line 1526
    .line 1527
    move-result-object v6

    .line 1528
    invoke-virtual {v7, v6}, Lv2/D;->contains(Ljava/lang/Object;)Z

    .line 1529
    .line 1530
    .line 1531
    move-result v6

    .line 1532
    if-eqz v6, :cond_49

    .line 1533
    .line 1534
    goto :goto_36

    .line 1535
    :cond_49
    iget-object v6, v9, Lu0/t;->b:[I

    .line 1536
    .line 1537
    aget v6, v6, v8

    .line 1538
    .line 1539
    if-eq v6, v5, :cond_4a

    .line 1540
    .line 1541
    aget-object v5, v4, v8

    .line 1542
    .line 1543
    if-eqz v5, :cond_4b

    .line 1544
    .line 1545
    :cond_4a
    sget-object v5, Lb0/l0;->c:Lb0/l0;

    .line 1546
    .line 1547
    goto :goto_37

    .line 1548
    :cond_4b
    :goto_36
    const/4 v5, 0x0

    .line 1549
    :goto_37
    aput-object v5, v0, v8

    .line 1550
    .line 1551
    add-int/lit8 v8, v8, 0x1

    .line 1552
    .line 1553
    goto :goto_35

    .line 1554
    :cond_4c
    iget-object v2, v3, LU/Y;->q:LU/W;

    .line 1555
    .line 1556
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1557
    .line 1558
    .line 1559
    invoke-static {v0, v4}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 1560
    .line 1561
    .line 1562
    move-result-object v0

    .line 1563
    iget-object v2, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1564
    .line 1565
    check-cast v2, [Lu0/r;

    .line 1566
    .line 1567
    array-length v3, v2

    .line 1568
    new-array v3, v3, [Ljava/util/List;

    .line 1569
    .line 1570
    const/4 v8, 0x0

    .line 1571
    :goto_38
    array-length v4, v2

    .line 1572
    if-ge v8, v4, :cond_4e

    .line 1573
    .line 1574
    aget-object v4, v2, v8

    .line 1575
    .line 1576
    if-eqz v4, :cond_4d

    .line 1577
    .line 1578
    invoke-static {v4}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    .line 1579
    .line 1580
    .line 1581
    move-result-object v4

    .line 1582
    goto :goto_39

    .line 1583
    :cond_4d
    sget-object v4, Lv2/I;->l:Lv2/G;

    .line 1584
    .line 1585
    sget-object v4, Lv2/a0;->o:Lv2/a0;

    .line 1586
    .line 1587
    :goto_39
    aput-object v4, v3, v8

    .line 1588
    .line 1589
    add-int/lit8 v8, v8, 0x1

    .line 1590
    .line 1591
    goto :goto_38

    .line 1592
    :cond_4e
    new-instance v2, Lv2/F;

    .line 1593
    .line 1594
    const/4 v4, 0x4

    .line 1595
    invoke-direct {v2, v4}, Lv2/C;-><init>(I)V

    .line 1596
    .line 1597
    .line 1598
    const/4 v8, 0x0

    .line 1599
    :goto_3a
    iget v4, v9, Lu0/t;->a:I

    .line 1600
    .line 1601
    iget-object v6, v9, Lu0/t;->c:[Lr0/k0;

    .line 1602
    .line 1603
    if-ge v8, v4, :cond_5a

    .line 1604
    .line 1605
    aget-object v4, v6, v8

    .line 1606
    .line 1607
    aget-object v7, v3, v8

    .line 1608
    .line 1609
    const/4 v10, 0x0

    .line 1610
    :goto_3b
    iget v11, v4, Lr0/k0;->a:I

    .line 1611
    .line 1612
    if-ge v10, v11, :cond_59

    .line 1613
    .line 1614
    invoke-virtual {v4, v10}, Lr0/k0;->a(I)LU/U;

    .line 1615
    .line 1616
    .line 1617
    move-result-object v11

    .line 1618
    aget-object v12, v6, v8

    .line 1619
    .line 1620
    invoke-virtual {v12, v10}, Lr0/k0;->a(I)LU/U;

    .line 1621
    .line 1622
    .line 1623
    move-result-object v12

    .line 1624
    iget v12, v12, LU/U;->a:I

    .line 1625
    .line 1626
    new-array v13, v12, [I

    .line 1627
    .line 1628
    const/4 v14, 0x0

    .line 1629
    const/4 v15, 0x0

    .line 1630
    :goto_3c
    if-ge v14, v12, :cond_50

    .line 1631
    .line 1632
    iget-object v5, v9, Lu0/t;->e:[[[I

    .line 1633
    .line 1634
    aget-object v5, v5, v8

    .line 1635
    .line 1636
    aget-object v5, v5, v10

    .line 1637
    .line 1638
    aget v5, v5, v14

    .line 1639
    .line 1640
    and-int/lit8 v5, v5, 0x7

    .line 1641
    .line 1642
    move-object/from16 v18, v3

    .line 1643
    .line 1644
    const/4 v3, 0x4

    .line 1645
    if-eq v5, v3, :cond_4f

    .line 1646
    .line 1647
    goto :goto_3d

    .line 1648
    :cond_4f
    add-int/lit8 v5, v15, 0x1

    .line 1649
    .line 1650
    aput v14, v13, v15

    .line 1651
    .line 1652
    move v15, v5

    .line 1653
    :goto_3d
    add-int/lit8 v14, v14, 0x1

    .line 1654
    .line 1655
    move-object/from16 v3, v18

    .line 1656
    .line 1657
    const/4 v5, -0x2

    .line 1658
    goto :goto_3c

    .line 1659
    :cond_50
    move-object/from16 v18, v3

    .line 1660
    .line 1661
    const/4 v3, 0x4

    .line 1662
    invoke-static {v13, v15}, Ljava/util/Arrays;->copyOf([II)[I

    .line 1663
    .line 1664
    .line 1665
    move-result-object v5

    .line 1666
    const/16 v12, 0x10

    .line 1667
    .line 1668
    move-object/from16 v21, v4

    .line 1669
    .line 1670
    move v15, v12

    .line 1671
    const/4 v3, 0x0

    .line 1672
    const/4 v12, 0x0

    .line 1673
    const/4 v13, 0x0

    .line 1674
    const/4 v14, 0x0

    .line 1675
    :goto_3e
    array-length v4, v5

    .line 1676
    if-ge v12, v4, :cond_52

    .line 1677
    .line 1678
    aget v4, v5, v12

    .line 1679
    .line 1680
    move/from16 v22, v4

    .line 1681
    .line 1682
    aget-object v4, v6, v8

    .line 1683
    .line 1684
    invoke-virtual {v4, v10}, Lr0/k0;->a(I)LU/U;

    .line 1685
    .line 1686
    .line 1687
    move-result-object v4

    .line 1688
    iget-object v4, v4, LU/U;->d:[LU/p;

    .line 1689
    .line 1690
    aget-object v4, v4, v22

    .line 1691
    .line 1692
    iget-object v4, v4, LU/p;->n:Ljava/lang/String;

    .line 1693
    .line 1694
    add-int/lit8 v22, v14, 0x1

    .line 1695
    .line 1696
    if-nez v14, :cond_51

    .line 1697
    .line 1698
    move-object v3, v4

    .line 1699
    const/16 v17, 0x1

    .line 1700
    .line 1701
    goto :goto_3f

    .line 1702
    :cond_51
    invoke-static {v3, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1703
    .line 1704
    .line 1705
    move-result v4

    .line 1706
    const/16 v17, 0x1

    .line 1707
    .line 1708
    xor-int/lit8 v4, v4, 0x1

    .line 1709
    .line 1710
    or-int/2addr v4, v13

    .line 1711
    move v13, v4

    .line 1712
    :goto_3f
    iget-object v4, v9, Lu0/t;->e:[[[I

    .line 1713
    .line 1714
    aget-object v4, v4, v8

    .line 1715
    .line 1716
    aget-object v4, v4, v10

    .line 1717
    .line 1718
    aget v4, v4, v12

    .line 1719
    .line 1720
    and-int/lit8 v4, v4, 0x18

    .line 1721
    .line 1722
    invoke-static {v15, v4}, Ljava/lang/Math;->min(II)I

    .line 1723
    .line 1724
    .line 1725
    move-result v15

    .line 1726
    add-int/lit8 v12, v12, 0x1

    .line 1727
    .line 1728
    move/from16 v14, v22

    .line 1729
    .line 1730
    goto :goto_3e

    .line 1731
    :cond_52
    const/16 v17, 0x1

    .line 1732
    .line 1733
    if-eqz v13, :cond_53

    .line 1734
    .line 1735
    iget-object v3, v9, Lu0/t;->d:[I

    .line 1736
    .line 1737
    aget v3, v3, v8

    .line 1738
    .line 1739
    invoke-static {v15, v3}, Ljava/lang/Math;->min(II)I

    .line 1740
    .line 1741
    .line 1742
    move-result v15

    .line 1743
    :cond_53
    if-eqz v15, :cond_54

    .line 1744
    .line 1745
    move/from16 v14, v17

    .line 1746
    .line 1747
    goto :goto_40

    .line 1748
    :cond_54
    const/4 v14, 0x0

    .line 1749
    :goto_40
    iget v3, v11, LU/U;->a:I

    .line 1750
    .line 1751
    new-array v4, v3, [I

    .line 1752
    .line 1753
    new-array v3, v3, [Z

    .line 1754
    .line 1755
    const/4 v5, 0x0

    .line 1756
    :goto_41
    iget v12, v11, LU/U;->a:I

    .line 1757
    .line 1758
    if-ge v5, v12, :cond_58

    .line 1759
    .line 1760
    iget-object v12, v9, Lu0/t;->e:[[[I

    .line 1761
    .line 1762
    aget-object v12, v12, v8

    .line 1763
    .line 1764
    aget-object v12, v12, v10

    .line 1765
    .line 1766
    aget v12, v12, v5

    .line 1767
    .line 1768
    and-int/lit8 v12, v12, 0x7

    .line 1769
    .line 1770
    aput v12, v4, v5

    .line 1771
    .line 1772
    const/4 v12, 0x0

    .line 1773
    :goto_42
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 1774
    .line 1775
    .line 1776
    move-result v13

    .line 1777
    if-ge v12, v13, :cond_57

    .line 1778
    .line 1779
    invoke-interface {v7, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1780
    .line 1781
    .line 1782
    move-result-object v13

    .line 1783
    check-cast v13, Lu0/r;

    .line 1784
    .line 1785
    invoke-interface {v13}, Lu0/r;->j()LU/U;

    .line 1786
    .line 1787
    .line 1788
    move-result-object v15

    .line 1789
    invoke-virtual {v15, v11}, LU/U;->equals(Ljava/lang/Object;)Z

    .line 1790
    .line 1791
    .line 1792
    move-result v15

    .line 1793
    if-eqz v15, :cond_55

    .line 1794
    .line 1795
    invoke-interface {v13, v5}, Lu0/r;->u(I)I

    .line 1796
    .line 1797
    .line 1798
    move-result v13

    .line 1799
    const/4 v15, -0x1

    .line 1800
    if-eq v13, v15, :cond_56

    .line 1801
    .line 1802
    move/from16 v12, v17

    .line 1803
    .line 1804
    goto :goto_43

    .line 1805
    :cond_55
    const/4 v15, -0x1

    .line 1806
    :cond_56
    add-int/lit8 v12, v12, 0x1

    .line 1807
    .line 1808
    goto :goto_42

    .line 1809
    :cond_57
    const/4 v15, -0x1

    .line 1810
    const/4 v12, 0x0

    .line 1811
    :goto_43
    aput-boolean v12, v3, v5

    .line 1812
    .line 1813
    add-int/lit8 v5, v5, 0x1

    .line 1814
    .line 1815
    goto :goto_41

    .line 1816
    :cond_58
    const/4 v15, -0x1

    .line 1817
    new-instance v5, LU/Z;

    .line 1818
    .line 1819
    invoke-direct {v5, v11, v14, v4, v3}, LU/Z;-><init>(LU/U;Z[I[Z)V

    .line 1820
    .line 1821
    .line 1822
    invoke-virtual {v2, v5}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 1823
    .line 1824
    .line 1825
    add-int/lit8 v10, v10, 0x1

    .line 1826
    .line 1827
    move-object/from16 v3, v18

    .line 1828
    .line 1829
    move-object/from16 v4, v21

    .line 1830
    .line 1831
    const/4 v5, -0x2

    .line 1832
    goto/16 :goto_3b

    .line 1833
    .line 1834
    :cond_59
    move-object/from16 v18, v3

    .line 1835
    .line 1836
    const/4 v15, -0x1

    .line 1837
    const/16 v17, 0x1

    .line 1838
    .line 1839
    add-int/lit8 v8, v8, 0x1

    .line 1840
    .line 1841
    const/4 v5, -0x2

    .line 1842
    goto/16 :goto_3a

    .line 1843
    .line 1844
    :cond_5a
    const/16 v17, 0x1

    .line 1845
    .line 1846
    iget-object v3, v9, Lu0/t;->f:Lr0/k0;

    .line 1847
    .line 1848
    const/4 v8, 0x0

    .line 1849
    :goto_44
    iget v4, v3, Lr0/k0;->a:I

    .line 1850
    .line 1851
    if-ge v8, v4, :cond_5b

    .line 1852
    .line 1853
    invoke-virtual {v3, v8}, Lr0/k0;->a(I)LU/U;

    .line 1854
    .line 1855
    .line 1856
    move-result-object v4

    .line 1857
    iget v5, v4, LU/U;->a:I

    .line 1858
    .line 1859
    new-array v5, v5, [I

    .line 1860
    .line 1861
    const/4 v13, 0x0

    .line 1862
    invoke-static {v5, v13}, Ljava/util/Arrays;->fill([II)V

    .line 1863
    .line 1864
    .line 1865
    iget v6, v4, LU/U;->a:I

    .line 1866
    .line 1867
    new-array v6, v6, [Z

    .line 1868
    .line 1869
    new-instance v7, LU/Z;

    .line 1870
    .line 1871
    invoke-direct {v7, v4, v13, v5, v6}, LU/Z;-><init>(LU/U;Z[I[Z)V

    .line 1872
    .line 1873
    .line 1874
    invoke-virtual {v2, v7}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 1875
    .line 1876
    .line 1877
    add-int/lit8 v8, v8, 0x1

    .line 1878
    .line 1879
    goto :goto_44

    .line 1880
    :cond_5b
    const/4 v13, 0x0

    .line 1881
    new-instance v3, LU/a0;

    .line 1882
    .line 1883
    invoke-virtual {v2}, Lv2/F;->f()Lv2/a0;

    .line 1884
    .line 1885
    .line 1886
    move-result-object v2

    .line 1887
    invoke-direct {v3, v2}, LU/a0;-><init>(Lv2/a0;)V

    .line 1888
    .line 1889
    .line 1890
    new-instance v2, Lu0/v;

    .line 1891
    .line 1892
    iget-object v4, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 1893
    .line 1894
    check-cast v4, [Lb0/l0;

    .line 1895
    .line 1896
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1897
    .line 1898
    check-cast v0, [Lu0/r;

    .line 1899
    .line 1900
    invoke-direct {v2, v4, v0, v3, v9}, Lu0/v;-><init>([Lb0/l0;[Lu0/r;LU/a0;Ljava/lang/Object;)V

    .line 1901
    .line 1902
    .line 1903
    move v8, v13

    .line 1904
    :goto_45
    iget v0, v2, Lu0/v;->a:I

    .line 1905
    .line 1906
    if-ge v8, v0, :cond_60

    .line 1907
    .line 1908
    invoke-virtual {v2, v8}, Lu0/v;->b(I)Z

    .line 1909
    .line 1910
    .line 1911
    move-result v0

    .line 1912
    if-eqz v0, :cond_5e

    .line 1913
    .line 1914
    iget-object v0, v2, Lu0/v;->c:[Lu0/r;

    .line 1915
    .line 1916
    aget-object v0, v0, v8

    .line 1917
    .line 1918
    if-nez v0, :cond_5d

    .line 1919
    .line 1920
    iget-object v0, v1, Lb0/S;->j:[Lb0/a;

    .line 1921
    .line 1922
    aget-object v0, v0, v8

    .line 1923
    .line 1924
    iget v0, v0, Lb0/a;->l:I

    .line 1925
    .line 1926
    const/4 v3, -0x2

    .line 1927
    if-ne v0, v3, :cond_5c

    .line 1928
    .line 1929
    goto :goto_46

    .line 1930
    :cond_5c
    move v14, v13

    .line 1931
    goto :goto_47

    .line 1932
    :cond_5d
    const/4 v3, -0x2

    .line 1933
    :goto_46
    move/from16 v14, v17

    .line 1934
    .line 1935
    :goto_47
    invoke-static {v14}, La/a;->u(Z)V

    .line 1936
    .line 1937
    .line 1938
    goto :goto_49

    .line 1939
    :cond_5e
    const/4 v3, -0x2

    .line 1940
    iget-object v0, v2, Lu0/v;->c:[Lu0/r;

    .line 1941
    .line 1942
    aget-object v0, v0, v8

    .line 1943
    .line 1944
    if-nez v0, :cond_5f

    .line 1945
    .line 1946
    move/from16 v14, v17

    .line 1947
    .line 1948
    goto :goto_48

    .line 1949
    :cond_5f
    move v14, v13

    .line 1950
    :goto_48
    invoke-static {v14}, La/a;->u(Z)V

    .line 1951
    .line 1952
    .line 1953
    :goto_49
    add-int/lit8 v8, v8, 0x1

    .line 1954
    .line 1955
    goto :goto_45

    .line 1956
    :cond_60
    iget-object v0, v2, Lu0/v;->c:[Lu0/r;

    .line 1957
    .line 1958
    array-length v3, v0

    .line 1959
    move v8, v13

    .line 1960
    :goto_4a
    if-ge v8, v3, :cond_62

    .line 1961
    .line 1962
    aget-object v4, v0, v8

    .line 1963
    .line 1964
    move/from16 v5, p1

    .line 1965
    .line 1966
    if-eqz v4, :cond_61

    .line 1967
    .line 1968
    invoke-interface {v4, v5}, Lu0/r;->n(F)V

    .line 1969
    .line 1970
    .line 1971
    move/from16 v6, p3

    .line 1972
    .line 1973
    invoke-interface {v4, v6}, Lu0/r;->a(Z)V

    .line 1974
    .line 1975
    .line 1976
    goto :goto_4b

    .line 1977
    :cond_61
    move/from16 v6, p3

    .line 1978
    .line 1979
    :goto_4b
    add-int/lit8 v8, v8, 0x1

    .line 1980
    .line 1981
    goto :goto_4a

    .line 1982
    :cond_62
    return-object v2

    .line 1983
    :catchall_0
    move-exception v0

    .line 1984
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1985
    throw v0
.end method

.method public final k()V
    .locals 5

    .line 1
    iget-object v0, p0, Lb0/S;->a:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lr0/d;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lb0/S;->g:Lb0/T;

    .line 8
    .line 9
    iget-wide v1, v1, Lb0/T;->d:J

    .line 10
    .line 11
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    cmp-long v3, v1, v3

    .line 17
    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    const-wide/high16 v1, -0x8000000000000000L

    .line 21
    .line 22
    :cond_0
    check-cast v0, Lr0/d;

    .line 23
    .line 24
    const-wide/16 v3, 0x0

    .line 25
    .line 26
    iput-wide v3, v0, Lr0/d;->p:J

    .line 27
    .line 28
    iput-wide v1, v0, Lr0/d;->q:J

    .line 29
    .line 30
    :cond_1
    return-void
.end method
