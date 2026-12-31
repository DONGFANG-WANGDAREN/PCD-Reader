.class public final Lg1/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/o;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Ljava/util/List;

.field public final d:LX/s;

.field public final e:Landroid/util/SparseIntArray;

.field public final f:LB/k;

.field public final g:LW0/j;

.field public final h:Landroid/util/SparseArray;

.field public final i:Landroid/util/SparseBooleanArray;

.field public final j:Landroid/util/SparseBooleanArray;

.field public final k:Lg1/w;

.field public l:LE0/c;

.field public m:Lz0/q;

.field public n:I

.field public o:Z

.field public p:Z

.field public q:Z

.field public r:Lg1/F;

.field public s:I

.field public t:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(IILW0/j;LX/E;LB/k;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Lg1/C;->f:LB/k;

    .line 5
    .line 6
    iput p1, p0, Lg1/C;->a:I

    .line 7
    .line 8
    iput p2, p0, Lg1/C;->b:I

    .line 9
    .line 10
    iput-object p3, p0, Lg1/C;->g:LW0/j;

    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    if-eq p1, p2, :cond_1

    .line 14
    .line 15
    const/4 p2, 0x2

    .line 16
    if-ne p1, p2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lg1/C;->c:Ljava/util/List;

    .line 25
    .line 26
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    invoke-static {p4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lg1/C;->c:Ljava/util/List;

    .line 35
    .line 36
    :goto_1
    new-instance p1, LX/s;

    .line 37
    .line 38
    const/16 p2, 0x24b8

    .line 39
    .line 40
    new-array p2, p2, [B

    .line 41
    .line 42
    const/4 p3, 0x0

    .line 43
    invoke-direct {p1, p2, p3}, LX/s;-><init>([BI)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lg1/C;->d:LX/s;

    .line 47
    .line 48
    new-instance p1, Landroid/util/SparseBooleanArray;

    .line 49
    .line 50
    invoke-direct {p1}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lg1/C;->i:Landroid/util/SparseBooleanArray;

    .line 54
    .line 55
    new-instance p2, Landroid/util/SparseBooleanArray;

    .line 56
    .line 57
    invoke-direct {p2}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object p2, p0, Lg1/C;->j:Landroid/util/SparseBooleanArray;

    .line 61
    .line 62
    new-instance p2, Landroid/util/SparseArray;

    .line 63
    .line 64
    invoke-direct {p2}, Landroid/util/SparseArray;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object p2, p0, Lg1/C;->h:Landroid/util/SparseArray;

    .line 68
    .line 69
    new-instance p4, Landroid/util/SparseIntArray;

    .line 70
    .line 71
    invoke-direct {p4}, Landroid/util/SparseIntArray;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object p4, p0, Lg1/C;->e:Landroid/util/SparseIntArray;

    .line 75
    .line 76
    new-instance p4, Lg1/w;

    .line 77
    .line 78
    const/4 p5, 0x1

    .line 79
    invoke-direct {p4, p5}, Lg1/w;-><init>(I)V

    .line 80
    .line 81
    .line 82
    iput-object p4, p0, Lg1/C;->k:Lg1/w;

    .line 83
    .line 84
    sget-object p4, Lz0/q;->i:Ln0/K;

    .line 85
    .line 86
    iput-object p4, p0, Lg1/C;->m:Lz0/q;

    .line 87
    .line 88
    const/4 p4, -0x1

    .line 89
    iput p4, p0, Lg1/C;->t:I

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clear()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2}, Landroid/util/SparseArray;->clear()V

    .line 95
    .line 96
    .line 97
    new-instance p1, Landroid/util/SparseArray;

    .line 98
    .line 99
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 103
    .line 104
    .line 105
    move-result p4

    .line 106
    move p5, p3

    .line 107
    :goto_2
    if-ge p5, p4, :cond_2

    .line 108
    .line 109
    invoke-virtual {p1, p5}, Landroid/util/SparseArray;->keyAt(I)I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-virtual {p1, p5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    check-cast v1, Lg1/F;

    .line 118
    .line 119
    invoke-virtual {p2, v0, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    add-int/lit8 p5, p5, 0x1

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_2
    new-instance p1, Lg1/A;

    .line 126
    .line 127
    new-instance p4, Ld2/j;

    .line 128
    .line 129
    invoke-direct {p4, p0}, Ld2/j;-><init>(Lg1/C;)V

    .line 130
    .line 131
    .line 132
    invoke-direct {p1, p4}, Lg1/A;-><init>(Lg1/z;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p2, p3, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    const/4 p1, 0x0

    .line 139
    iput-object p1, p0, Lg1/C;->r:Lg1/F;

    .line 140
    .line 141
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 11

    .line 1
    iget-object p1, p0, Lg1/C;->h:Landroid/util/SparseArray;

    .line 2
    .line 3
    iget-object p2, p0, Lg1/C;->c:Ljava/util/List;

    .line 4
    .line 5
    iget v0, p0, Lg1/C;->a:I

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    move v0, v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, v3

    .line 15
    :goto_0
    invoke-static {v0}, La/a;->u(Z)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    move v1, v3

    .line 23
    :goto_1
    const-wide/16 v4, 0x0

    .line 24
    .line 25
    if-ge v1, v0, :cond_5

    .line 26
    .line 27
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    check-cast v6, LX/E;

    .line 32
    .line 33
    monitor-enter v6

    .line 34
    :try_start_0
    iget-wide v7, v6, LX/E;->b:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    monitor-exit v6

    .line 37
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    cmp-long v7, v7, v9

    .line 43
    .line 44
    if-nez v7, :cond_1

    .line 45
    .line 46
    move v7, v2

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    move v7, v3

    .line 49
    :goto_2
    if-nez v7, :cond_3

    .line 50
    .line 51
    invoke-virtual {v6}, LX/E;->d()J

    .line 52
    .line 53
    .line 54
    move-result-wide v7

    .line 55
    cmp-long v9, v7, v9

    .line 56
    .line 57
    if-eqz v9, :cond_2

    .line 58
    .line 59
    cmp-long v4, v7, v4

    .line 60
    .line 61
    if-eqz v4, :cond_2

    .line 62
    .line 63
    cmp-long v4, v7, p3

    .line 64
    .line 65
    if-eqz v4, :cond_2

    .line 66
    .line 67
    move v7, v2

    .line 68
    goto :goto_3

    .line 69
    :cond_2
    move v7, v3

    .line 70
    :cond_3
    :goto_3
    if-eqz v7, :cond_4

    .line 71
    .line 72
    invoke-virtual {v6, p3, p4}, LX/E;->f(J)V

    .line 73
    .line 74
    .line 75
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catchall_0
    move-exception p1

    .line 79
    :try_start_1
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    throw p1

    .line 81
    :cond_5
    cmp-long p2, p3, v4

    .line 82
    .line 83
    if-eqz p2, :cond_6

    .line 84
    .line 85
    iget-object p2, p0, Lg1/C;->l:LE0/c;

    .line 86
    .line 87
    if-eqz p2, :cond_6

    .line 88
    .line 89
    invoke-virtual {p2, p3, p4}, LE0/c;->d(J)V

    .line 90
    .line 91
    .line 92
    :cond_6
    iget-object p2, p0, Lg1/C;->d:LX/s;

    .line 93
    .line 94
    invoke-virtual {p2, v3}, LX/s;->J(I)V

    .line 95
    .line 96
    .line 97
    iget-object p2, p0, Lg1/C;->e:Landroid/util/SparseIntArray;

    .line 98
    .line 99
    invoke-virtual {p2}, Landroid/util/SparseIntArray;->clear()V

    .line 100
    .line 101
    .line 102
    move p2, v3

    .line 103
    :goto_4
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 104
    .line 105
    .line 106
    move-result p3

    .line 107
    if-ge p2, p3, :cond_7

    .line 108
    .line 109
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    check-cast p3, Lg1/F;

    .line 114
    .line 115
    invoke-interface {p3}, Lg1/F;->a()V

    .line 116
    .line 117
    .line 118
    add-int/lit8 p2, p2, 0x1

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_7
    iput v3, p0, Lg1/C;->s:I

    .line 122
    .line 123
    return-void
.end method

.method public final c(Lz0/p;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lg1/C;->d:LX/s;

    .line 2
    .line 3
    iget-object v0, v0, LX/s;->a:[B

    .line 4
    .line 5
    check-cast p1, Lz0/l;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x3ac

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1, v2, v1}, Lz0/l;->y([BIIZ)Z

    .line 11
    .line 12
    .line 13
    move v2, v1

    .line 14
    :goto_0
    const/16 v3, 0xbc

    .line 15
    .line 16
    if-ge v2, v3, :cond_2

    .line 17
    .line 18
    move v3, v1

    .line 19
    :goto_1
    const/4 v4, 0x5

    .line 20
    if-ge v3, v4, :cond_1

    .line 21
    .line 22
    mul-int/lit16 v4, v3, 0xbc

    .line 23
    .line 24
    add-int/2addr v4, v2

    .line 25
    aget-byte v4, v0, v4

    .line 26
    .line 27
    const/16 v5, 0x47

    .line 28
    .line 29
    if-eq v4, v5, :cond_0

    .line 30
    .line 31
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {p1, v2, v1}, Lz0/l;->w(IZ)Z

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    :cond_2
    return v1
.end method

.method public final d(Lz0/p;LU/s;)I
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    invoke-interface {v1}, Lz0/p;->getLength()J

    .line 8
    .line 9
    .line 10
    move-result-wide v12

    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    iget v5, v0, Lg1/C;->a:I

    .line 14
    .line 15
    const/4 v6, 0x2

    .line 16
    if-ne v5, v6, :cond_0

    .line 17
    .line 18
    move/from16 v17, v3

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move/from16 v17, v4

    .line 22
    .line 23
    :goto_0
    iget-boolean v7, v0, Lg1/C;->o:Z

    .line 24
    .line 25
    const/16 v8, 0x47

    .line 26
    .line 27
    const-wide/16 v18, -0x1

    .line 28
    .line 29
    if-eqz v7, :cond_15

    .line 30
    .line 31
    cmp-long v7, v12, v18

    .line 32
    .line 33
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    iget-object v11, v0, Lg1/C;->k:Lg1/w;

    .line 39
    .line 40
    if-eqz v7, :cond_10

    .line 41
    .line 42
    if-nez v17, :cond_10

    .line 43
    .line 44
    iget-boolean v7, v11, Lg1/w;->d:Z

    .line 45
    .line 46
    if-nez v7, :cond_10

    .line 47
    .line 48
    iget v5, v0, Lg1/C;->t:I

    .line 49
    .line 50
    iget-object v6, v11, Lg1/w;->b:LX/E;

    .line 51
    .line 52
    iget-object v7, v11, Lg1/w;->c:LX/s;

    .line 53
    .line 54
    if-gtz v5, :cond_1

    .line 55
    .line 56
    invoke-virtual {v11, v1}, Lg1/w;->a(Lz0/p;)V

    .line 57
    .line 58
    .line 59
    return v4

    .line 60
    :cond_1
    iget-boolean v12, v11, Lg1/w;->f:Z

    .line 61
    .line 62
    const v13, 0x1b8a0

    .line 63
    .line 64
    .line 65
    if-nez v12, :cond_8

    .line 66
    .line 67
    invoke-interface {v1}, Lz0/p;->getLength()J

    .line 68
    .line 69
    .line 70
    move-result-wide v14

    .line 71
    int-to-long v12, v13

    .line 72
    invoke-static {v12, v13, v14, v15}, Ljava/lang/Math;->min(JJ)J

    .line 73
    .line 74
    .line 75
    move-result-wide v12

    .line 76
    long-to-int v6, v12

    .line 77
    int-to-long v12, v6

    .line 78
    sub-long/2addr v14, v12

    .line 79
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 80
    .line 81
    .line 82
    move-result-wide v12

    .line 83
    cmp-long v12, v12, v14

    .line 84
    .line 85
    if-eqz v12, :cond_2

    .line 86
    .line 87
    iput-wide v14, v2, LU/s;->a:J

    .line 88
    .line 89
    return v3

    .line 90
    :cond_2
    invoke-virtual {v7, v6}, LX/s;->J(I)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v1}, Lz0/p;->p()V

    .line 94
    .line 95
    .line 96
    iget-object v2, v7, LX/s;->a:[B

    .line 97
    .line 98
    invoke-interface {v1, v2, v4, v6}, Lz0/p;->D([BII)V

    .line 99
    .line 100
    .line 101
    iget v1, v7, LX/s;->b:I

    .line 102
    .line 103
    iget v2, v7, LX/s;->c:I

    .line 104
    .line 105
    add-int/lit16 v6, v2, -0xbc

    .line 106
    .line 107
    :goto_1
    if-lt v6, v1, :cond_7

    .line 108
    .line 109
    iget-object v12, v7, LX/s;->a:[B

    .line 110
    .line 111
    const/4 v13, -0x4

    .line 112
    move v14, v4

    .line 113
    :goto_2
    const/4 v15, 0x4

    .line 114
    if-gt v13, v15, :cond_6

    .line 115
    .line 116
    mul-int/lit16 v15, v13, 0xbc

    .line 117
    .line 118
    add-int/2addr v15, v6

    .line 119
    if-lt v15, v1, :cond_4

    .line 120
    .line 121
    if-ge v15, v2, :cond_4

    .line 122
    .line 123
    aget-byte v15, v12, v15

    .line 124
    .line 125
    if-eq v15, v8, :cond_3

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_3
    add-int/2addr v14, v3

    .line 129
    const/4 v15, 0x5

    .line 130
    if-ne v14, v15, :cond_5

    .line 131
    .line 132
    invoke-static {v7, v6, v5}, LV/i;->z(LX/s;II)J

    .line 133
    .line 134
    .line 135
    move-result-wide v12

    .line 136
    cmp-long v14, v12, v9

    .line 137
    .line 138
    if-eqz v14, :cond_6

    .line 139
    .line 140
    move-wide v9, v12

    .line 141
    goto :goto_4

    .line 142
    :cond_4
    :goto_3
    move v14, v4

    .line 143
    :cond_5
    add-int/lit8 v13, v13, 0x1

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_6
    add-int/lit8 v6, v6, -0x1

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_7
    :goto_4
    iput-wide v9, v11, Lg1/w;->h:J

    .line 150
    .line 151
    iput-boolean v3, v11, Lg1/w;->f:Z

    .line 152
    .line 153
    return v4

    .line 154
    :cond_8
    iget-wide v14, v11, Lg1/w;->h:J

    .line 155
    .line 156
    cmp-long v12, v14, v9

    .line 157
    .line 158
    if-nez v12, :cond_9

    .line 159
    .line 160
    invoke-virtual {v11, v1}, Lg1/w;->a(Lz0/p;)V

    .line 161
    .line 162
    .line 163
    return v4

    .line 164
    :cond_9
    iget-boolean v12, v11, Lg1/w;->e:Z

    .line 165
    .line 166
    if-nez v12, :cond_e

    .line 167
    .line 168
    int-to-long v12, v13

    .line 169
    invoke-interface {v1}, Lz0/p;->getLength()J

    .line 170
    .line 171
    .line 172
    move-result-wide v14

    .line 173
    invoke-static {v12, v13, v14, v15}, Ljava/lang/Math;->min(JJ)J

    .line 174
    .line 175
    .line 176
    move-result-wide v12

    .line 177
    long-to-int v6, v12

    .line 178
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 179
    .line 180
    .line 181
    move-result-wide v12

    .line 182
    int-to-long v14, v4

    .line 183
    cmp-long v12, v12, v14

    .line 184
    .line 185
    if-eqz v12, :cond_a

    .line 186
    .line 187
    iput-wide v14, v2, LU/s;->a:J

    .line 188
    .line 189
    return v3

    .line 190
    :cond_a
    invoke-virtual {v7, v6}, LX/s;->J(I)V

    .line 191
    .line 192
    .line 193
    invoke-interface {v1}, Lz0/p;->p()V

    .line 194
    .line 195
    .line 196
    iget-object v2, v7, LX/s;->a:[B

    .line 197
    .line 198
    invoke-interface {v1, v2, v4, v6}, Lz0/p;->D([BII)V

    .line 199
    .line 200
    .line 201
    iget v1, v7, LX/s;->b:I

    .line 202
    .line 203
    iget v2, v7, LX/s;->c:I

    .line 204
    .line 205
    :goto_5
    if-ge v1, v2, :cond_d

    .line 206
    .line 207
    iget-object v6, v7, LX/s;->a:[B

    .line 208
    .line 209
    aget-byte v6, v6, v1

    .line 210
    .line 211
    if-eq v6, v8, :cond_b

    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_b
    invoke-static {v7, v1, v5}, LV/i;->z(LX/s;II)J

    .line 215
    .line 216
    .line 217
    move-result-wide v12

    .line 218
    cmp-long v6, v12, v9

    .line 219
    .line 220
    if-eqz v6, :cond_c

    .line 221
    .line 222
    move-wide v9, v12

    .line 223
    goto :goto_7

    .line 224
    :cond_c
    :goto_6
    add-int/lit8 v1, v1, 0x1

    .line 225
    .line 226
    goto :goto_5

    .line 227
    :cond_d
    :goto_7
    iput-wide v9, v11, Lg1/w;->g:J

    .line 228
    .line 229
    iput-boolean v3, v11, Lg1/w;->e:Z

    .line 230
    .line 231
    return v4

    .line 232
    :cond_e
    iget-wide v2, v11, Lg1/w;->g:J

    .line 233
    .line 234
    cmp-long v5, v2, v9

    .line 235
    .line 236
    if-nez v5, :cond_f

    .line 237
    .line 238
    invoke-virtual {v11, v1}, Lg1/w;->a(Lz0/p;)V

    .line 239
    .line 240
    .line 241
    return v4

    .line 242
    :cond_f
    invoke-virtual {v6, v2, v3}, LX/E;->b(J)J

    .line 243
    .line 244
    .line 245
    move-result-wide v2

    .line 246
    iget-wide v7, v11, Lg1/w;->h:J

    .line 247
    .line 248
    invoke-virtual {v6, v7, v8}, LX/E;->c(J)J

    .line 249
    .line 250
    .line 251
    move-result-wide v5

    .line 252
    sub-long/2addr v5, v2

    .line 253
    iput-wide v5, v11, Lg1/w;->i:J

    .line 254
    .line 255
    invoke-virtual {v11, v1}, Lg1/w;->a(Lz0/p;)V

    .line 256
    .line 257
    .line 258
    return v4

    .line 259
    :cond_10
    iget-boolean v7, v0, Lg1/C;->p:Z

    .line 260
    .line 261
    if-nez v7, :cond_12

    .line 262
    .line 263
    iput-boolean v3, v0, Lg1/C;->p:Z

    .line 264
    .line 265
    move v14, v6

    .line 266
    iget-wide v6, v11, Lg1/w;->i:J

    .line 267
    .line 268
    cmp-long v9, v6, v9

    .line 269
    .line 270
    if-eqz v9, :cond_11

    .line 271
    .line 272
    move v9, v3

    .line 273
    new-instance v3, LE0/c;

    .line 274
    .line 275
    iget-object v10, v11, Lg1/w;->b:LX/E;

    .line 276
    .line 277
    iget v11, v0, Lg1/C;->t:I

    .line 278
    .line 279
    move v15, v4

    .line 280
    new-instance v4, Ln1/k;

    .line 281
    .line 282
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 283
    .line 284
    .line 285
    move/from16 v16, v5

    .line 286
    .line 287
    new-instance v5, Lc0/k;

    .line 288
    .line 289
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 290
    .line 291
    .line 292
    iput v11, v5, Lc0/k;->k:I

    .line 293
    .line 294
    iput-object v10, v5, Lc0/k;->l:Ljava/lang/Object;

    .line 295
    .line 296
    new-instance v10, LX/s;

    .line 297
    .line 298
    invoke-direct {v10}, LX/s;-><init>()V

    .line 299
    .line 300
    .line 301
    iput-object v10, v5, Lc0/k;->m:Ljava/lang/Object;

    .line 302
    .line 303
    const-wide/16 v10, 0x1

    .line 304
    .line 305
    add-long/2addr v10, v6

    .line 306
    move/from16 v21, v14

    .line 307
    .line 308
    move/from16 v20, v15

    .line 309
    .line 310
    const-wide/16 v14, 0xbc

    .line 311
    .line 312
    move/from16 v22, v16

    .line 313
    .line 314
    const/16 v16, 0x3ac

    .line 315
    .line 316
    move/from16 v23, v8

    .line 317
    .line 318
    move/from16 v24, v9

    .line 319
    .line 320
    move-wide v8, v10

    .line 321
    const-wide/16 v10, 0x0

    .line 322
    .line 323
    move/from16 v1, v20

    .line 324
    .line 325
    move/from16 v25, v22

    .line 326
    .line 327
    invoke-direct/range {v3 .. v16}, LE0/c;-><init>(Lz0/h;Lz0/j;JJJJJI)V

    .line 328
    .line 329
    .line 330
    iput-object v3, v0, Lg1/C;->l:LE0/c;

    .line 331
    .line 332
    iget-object v4, v0, Lg1/C;->m:Lz0/q;

    .line 333
    .line 334
    iget-object v3, v3, LE0/c;->a:Lz0/f;

    .line 335
    .line 336
    invoke-interface {v4, v3}, Lz0/q;->o(Lz0/y;)V

    .line 337
    .line 338
    .line 339
    goto :goto_8

    .line 340
    :cond_11
    move/from16 v24, v3

    .line 341
    .line 342
    move v1, v4

    .line 343
    move/from16 v25, v5

    .line 344
    .line 345
    iget-object v3, v0, Lg1/C;->m:Lz0/q;

    .line 346
    .line 347
    new-instance v4, LB0/b;

    .line 348
    .line 349
    invoke-direct {v4, v6, v7}, LB0/b;-><init>(J)V

    .line 350
    .line 351
    .line 352
    invoke-interface {v3, v4}, Lz0/q;->o(Lz0/y;)V

    .line 353
    .line 354
    .line 355
    goto :goto_8

    .line 356
    :cond_12
    move/from16 v24, v3

    .line 357
    .line 358
    move v1, v4

    .line 359
    move/from16 v25, v5

    .line 360
    .line 361
    :goto_8
    iget-boolean v3, v0, Lg1/C;->q:Z

    .line 362
    .line 363
    if-eqz v3, :cond_13

    .line 364
    .line 365
    iput-boolean v1, v0, Lg1/C;->q:Z

    .line 366
    .line 367
    const-wide/16 v3, 0x0

    .line 368
    .line 369
    invoke-virtual {v0, v3, v4, v3, v4}, Lg1/C;->a(JJ)V

    .line 370
    .line 371
    .line 372
    invoke-interface/range {p1 .. p1}, Lz0/p;->getPosition()J

    .line 373
    .line 374
    .line 375
    move-result-wide v5

    .line 376
    cmp-long v5, v5, v3

    .line 377
    .line 378
    if-eqz v5, :cond_13

    .line 379
    .line 380
    iput-wide v3, v2, LU/s;->a:J

    .line 381
    .line 382
    return v24

    .line 383
    :cond_13
    iget-object v3, v0, Lg1/C;->l:LE0/c;

    .line 384
    .line 385
    if-eqz v3, :cond_14

    .line 386
    .line 387
    iget-object v4, v3, LE0/c;->c:Lz0/g;

    .line 388
    .line 389
    if-eqz v4, :cond_14

    .line 390
    .line 391
    move-object/from16 v4, p1

    .line 392
    .line 393
    invoke-virtual {v3, v4, v2}, LE0/c;->b(Lz0/p;LU/s;)I

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    return v1

    .line 398
    :cond_14
    move-object/from16 v4, p1

    .line 399
    .line 400
    goto :goto_9

    .line 401
    :cond_15
    move/from16 v24, v4

    .line 402
    .line 403
    move-object v4, v1

    .line 404
    move/from16 v1, v24

    .line 405
    .line 406
    move/from16 v24, v3

    .line 407
    .line 408
    move/from16 v25, v5

    .line 409
    .line 410
    :goto_9
    iget-object v2, v0, Lg1/C;->d:LX/s;

    .line 411
    .line 412
    iget-object v3, v2, LX/s;->a:[B

    .line 413
    .line 414
    iget v5, v2, LX/s;->b:I

    .line 415
    .line 416
    rsub-int v5, v5, 0x24b8

    .line 417
    .line 418
    const/16 v6, 0xbc

    .line 419
    .line 420
    if-ge v5, v6, :cond_17

    .line 421
    .line 422
    invoke-virtual {v2}, LX/s;->a()I

    .line 423
    .line 424
    .line 425
    move-result v5

    .line 426
    if-lez v5, :cond_16

    .line 427
    .line 428
    iget v7, v2, LX/s;->b:I

    .line 429
    .line 430
    invoke-static {v3, v7, v3, v1, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 431
    .line 432
    .line 433
    :cond_16
    invoke-virtual {v2, v3, v5}, LX/s;->K([BI)V

    .line 434
    .line 435
    .line 436
    :cond_17
    :goto_a
    invoke-virtual {v2}, LX/s;->a()I

    .line 437
    .line 438
    .line 439
    move-result v5

    .line 440
    iget-object v7, v0, Lg1/C;->h:Landroid/util/SparseArray;

    .line 441
    .line 442
    if-ge v5, v6, :cond_1e

    .line 443
    .line 444
    iget v5, v2, LX/s;->c:I

    .line 445
    .line 446
    rsub-int v8, v5, 0x24b8

    .line 447
    .line 448
    invoke-interface {v4, v3, v5, v8}, LU/h;->read([BII)I

    .line 449
    .line 450
    .line 451
    move-result v8

    .line 452
    const/4 v9, -0x1

    .line 453
    if-ne v8, v9, :cond_1d

    .line 454
    .line 455
    move v4, v1

    .line 456
    :goto_b
    invoke-virtual {v7}, Landroid/util/SparseArray;->size()I

    .line 457
    .line 458
    .line 459
    move-result v2

    .line 460
    if-ge v4, v2, :cond_1c

    .line 461
    .line 462
    invoke-virtual {v7, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v2

    .line 466
    check-cast v2, Lg1/F;

    .line 467
    .line 468
    instance-of v3, v2, Lg1/v;

    .line 469
    .line 470
    if-eqz v3, :cond_1b

    .line 471
    .line 472
    check-cast v2, Lg1/v;

    .line 473
    .line 474
    if-eqz v17, :cond_19

    .line 475
    .line 476
    invoke-virtual {v2}, Lg1/v;->e()Z

    .line 477
    .line 478
    .line 479
    move-result v3

    .line 480
    if-eqz v3, :cond_18

    .line 481
    .line 482
    goto :goto_c

    .line 483
    :cond_18
    move v3, v1

    .line 484
    goto :goto_d

    .line 485
    :cond_19
    :goto_c
    move/from16 v3, v24

    .line 486
    .line 487
    :goto_d
    iget v5, v2, Lg1/v;->c:I

    .line 488
    .line 489
    const/4 v6, 0x3

    .line 490
    if-ne v5, v6, :cond_1b

    .line 491
    .line 492
    iget v5, v2, Lg1/v;->j:I

    .line 493
    .line 494
    if-ne v5, v9, :cond_1b

    .line 495
    .line 496
    if-eqz v17, :cond_1a

    .line 497
    .line 498
    iget-object v5, v2, Lg1/v;->a:Lg1/h;

    .line 499
    .line 500
    instance-of v5, v5, Lg1/j;

    .line 501
    .line 502
    if-nez v5, :cond_1b

    .line 503
    .line 504
    :cond_1a
    if-eqz v3, :cond_1b

    .line 505
    .line 506
    new-instance v3, LX/s;

    .line 507
    .line 508
    invoke-direct {v3}, LX/s;-><init>()V

    .line 509
    .line 510
    .line 511
    move/from16 v5, v24

    .line 512
    .line 513
    invoke-virtual {v2, v5, v3}, Lg1/v;->c(ILX/s;)V

    .line 514
    .line 515
    .line 516
    :cond_1b
    add-int/lit8 v4, v4, 0x1

    .line 517
    .line 518
    const/16 v24, 0x1

    .line 519
    .line 520
    goto :goto_b

    .line 521
    :cond_1c
    return v9

    .line 522
    :cond_1d
    add-int/2addr v5, v8

    .line 523
    invoke-virtual {v2, v5}, LX/s;->L(I)V

    .line 524
    .line 525
    .line 526
    const/16 v24, 0x1

    .line 527
    .line 528
    goto :goto_a

    .line 529
    :cond_1e
    iget v3, v2, LX/s;->b:I

    .line 530
    .line 531
    iget v4, v2, LX/s;->c:I

    .line 532
    .line 533
    iget-object v5, v2, LX/s;->a:[B

    .line 534
    .line 535
    move v6, v3

    .line 536
    :goto_e
    if-ge v6, v4, :cond_1f

    .line 537
    .line 538
    aget-byte v8, v5, v6

    .line 539
    .line 540
    const/16 v9, 0x47

    .line 541
    .line 542
    if-eq v8, v9, :cond_1f

    .line 543
    .line 544
    add-int/lit8 v6, v6, 0x1

    .line 545
    .line 546
    goto :goto_e

    .line 547
    :cond_1f
    invoke-virtual {v2, v6}, LX/s;->M(I)V

    .line 548
    .line 549
    .line 550
    add-int/lit16 v5, v6, 0xbc

    .line 551
    .line 552
    const/4 v8, 0x0

    .line 553
    if-le v5, v4, :cond_21

    .line 554
    .line 555
    iget v4, v0, Lg1/C;->s:I

    .line 556
    .line 557
    sub-int/2addr v6, v3

    .line 558
    add-int/2addr v6, v4

    .line 559
    iput v6, v0, Lg1/C;->s:I

    .line 560
    .line 561
    move/from16 v3, v25

    .line 562
    .line 563
    const/4 v14, 0x2

    .line 564
    if-ne v3, v14, :cond_22

    .line 565
    .line 566
    const/16 v4, 0x178

    .line 567
    .line 568
    if-gt v6, v4, :cond_20

    .line 569
    .line 570
    goto :goto_f

    .line 571
    :cond_20
    const-string v1, "Cannot find sync byte. Most likely not a Transport Stream."

    .line 572
    .line 573
    invoke-static {v8, v1}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    .line 574
    .line 575
    .line 576
    move-result-object v1

    .line 577
    throw v1

    .line 578
    :cond_21
    move/from16 v3, v25

    .line 579
    .line 580
    const/4 v14, 0x2

    .line 581
    iput v1, v0, Lg1/C;->s:I

    .line 582
    .line 583
    :cond_22
    :goto_f
    iget v4, v2, LX/s;->c:I

    .line 584
    .line 585
    if-le v5, v4, :cond_23

    .line 586
    .line 587
    return v1

    .line 588
    :cond_23
    invoke-virtual {v2}, LX/s;->m()I

    .line 589
    .line 590
    .line 591
    move-result v6

    .line 592
    const/high16 v9, 0x800000

    .line 593
    .line 594
    and-int/2addr v9, v6

    .line 595
    if-eqz v9, :cond_24

    .line 596
    .line 597
    invoke-virtual {v2, v5}, LX/s;->M(I)V

    .line 598
    .line 599
    .line 600
    return v1

    .line 601
    :cond_24
    const/high16 v9, 0x400000

    .line 602
    .line 603
    and-int/2addr v9, v6

    .line 604
    if-eqz v9, :cond_25

    .line 605
    .line 606
    const/4 v9, 0x1

    .line 607
    goto :goto_10

    .line 608
    :cond_25
    move v9, v1

    .line 609
    :goto_10
    const v10, 0x1fff00

    .line 610
    .line 611
    .line 612
    and-int/2addr v10, v6

    .line 613
    shr-int/lit8 v10, v10, 0x8

    .line 614
    .line 615
    and-int/lit8 v11, v6, 0x20

    .line 616
    .line 617
    if-eqz v11, :cond_26

    .line 618
    .line 619
    const/4 v11, 0x1

    .line 620
    goto :goto_11

    .line 621
    :cond_26
    move v11, v1

    .line 622
    :goto_11
    and-int/lit8 v15, v6, 0x10

    .line 623
    .line 624
    if-eqz v15, :cond_27

    .line 625
    .line 626
    invoke-virtual {v7, v10}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v7

    .line 630
    move-object v8, v7

    .line 631
    check-cast v8, Lg1/F;

    .line 632
    .line 633
    :cond_27
    if-nez v8, :cond_28

    .line 634
    .line 635
    invoke-virtual {v2, v5}, LX/s;->M(I)V

    .line 636
    .line 637
    .line 638
    return v1

    .line 639
    :cond_28
    if-eq v3, v14, :cond_2a

    .line 640
    .line 641
    and-int/lit8 v6, v6, 0xf

    .line 642
    .line 643
    add-int/lit8 v7, v6, -0x1

    .line 644
    .line 645
    iget-object v15, v0, Lg1/C;->e:Landroid/util/SparseIntArray;

    .line 646
    .line 647
    invoke-virtual {v15, v10, v7}, Landroid/util/SparseIntArray;->get(II)I

    .line 648
    .line 649
    .line 650
    move-result v7

    .line 651
    invoke-virtual {v15, v10, v6}, Landroid/util/SparseIntArray;->put(II)V

    .line 652
    .line 653
    .line 654
    if-ne v7, v6, :cond_29

    .line 655
    .line 656
    invoke-virtual {v2, v5}, LX/s;->M(I)V

    .line 657
    .line 658
    .line 659
    return v1

    .line 660
    :cond_29
    const/16 v24, 0x1

    .line 661
    .line 662
    add-int/lit8 v7, v7, 0x1

    .line 663
    .line 664
    and-int/lit8 v7, v7, 0xf

    .line 665
    .line 666
    if-eq v6, v7, :cond_2a

    .line 667
    .line 668
    invoke-interface {v8}, Lg1/F;->a()V

    .line 669
    .line 670
    .line 671
    :cond_2a
    if-eqz v11, :cond_2c

    .line 672
    .line 673
    invoke-virtual {v2}, LX/s;->z()I

    .line 674
    .line 675
    .line 676
    move-result v6

    .line 677
    invoke-virtual {v2}, LX/s;->z()I

    .line 678
    .line 679
    .line 680
    move-result v7

    .line 681
    and-int/lit8 v7, v7, 0x40

    .line 682
    .line 683
    if-eqz v7, :cond_2b

    .line 684
    .line 685
    move v7, v14

    .line 686
    goto :goto_12

    .line 687
    :cond_2b
    move v7, v1

    .line 688
    :goto_12
    or-int/2addr v9, v7

    .line 689
    const/16 v24, 0x1

    .line 690
    .line 691
    add-int/lit8 v6, v6, -0x1

    .line 692
    .line 693
    invoke-virtual {v2, v6}, LX/s;->N(I)V

    .line 694
    .line 695
    .line 696
    :cond_2c
    iget-boolean v6, v0, Lg1/C;->o:Z

    .line 697
    .line 698
    if-eq v3, v14, :cond_2d

    .line 699
    .line 700
    if-nez v6, :cond_2d

    .line 701
    .line 702
    iget-object v7, v0, Lg1/C;->j:Landroid/util/SparseBooleanArray;

    .line 703
    .line 704
    invoke-virtual {v7, v10, v1}, Landroid/util/SparseBooleanArray;->get(IZ)Z

    .line 705
    .line 706
    .line 707
    move-result v7

    .line 708
    if-nez v7, :cond_2e

    .line 709
    .line 710
    :cond_2d
    invoke-virtual {v2, v5}, LX/s;->L(I)V

    .line 711
    .line 712
    .line 713
    invoke-interface {v8, v9, v2}, Lg1/F;->c(ILX/s;)V

    .line 714
    .line 715
    .line 716
    invoke-virtual {v2, v4}, LX/s;->L(I)V

    .line 717
    .line 718
    .line 719
    :cond_2e
    if-eq v3, v14, :cond_2f

    .line 720
    .line 721
    if-nez v6, :cond_2f

    .line 722
    .line 723
    iget-boolean v3, v0, Lg1/C;->o:Z

    .line 724
    .line 725
    if-eqz v3, :cond_2f

    .line 726
    .line 727
    cmp-long v3, v12, v18

    .line 728
    .line 729
    if-eqz v3, :cond_2f

    .line 730
    .line 731
    const/4 v9, 0x1

    .line 732
    iput-boolean v9, v0, Lg1/C;->q:Z

    .line 733
    .line 734
    :cond_2f
    invoke-virtual {v2, v5}, LX/s;->M(I)V

    .line 735
    .line 736
    .line 737
    return v1
.end method

.method public final e(Lz0/q;)V
    .locals 2

    .line 1
    iget v0, p0, Lg1/C;->b:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LV/b;

    .line 8
    .line 9
    iget-object v1, p0, Lg1/C;->g:LW0/j;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, LV/b;-><init>(Lz0/q;LW0/j;)V

    .line 12
    .line 13
    .line 14
    move-object p1, v0

    .line 15
    :cond_0
    iput-object p1, p0, Lg1/C;->m:Lz0/q;

    .line 16
    .line 17
    return-void
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method
