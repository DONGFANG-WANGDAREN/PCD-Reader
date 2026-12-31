.class public final Lp0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/z;
.implements Lr0/d0;


# instance fields
.field public final k:Lh0/f;

.field public final l:LZ/z;

.field public final m:Lv0/o;

.field public final n:Lg0/i;

.field public final o:Lg0/e;

.field public final p:Ln0/K;

.field public final q:Lg0/e;

.field public final r:LC1/i;

.field public final s:Lr0/k0;

.field public final t:Ln1/k;

.field public u:Lr0/y;

.field public v:Lq0/c;

.field public w:[Ls0/i;

.field public x:Lr0/n;


# direct methods
.method public constructor <init>(Lq0/c;Lh0/f;LZ/z;Ln1/k;Lg0/i;Lg0/e;Ln0/K;Lg0/e;Lv0/o;LC1/i;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/b;->v:Lq0/c;

    .line 5
    .line 6
    iput-object p2, p0, Lp0/b;->k:Lh0/f;

    .line 7
    .line 8
    iput-object p3, p0, Lp0/b;->l:LZ/z;

    .line 9
    .line 10
    iput-object p9, p0, Lp0/b;->m:Lv0/o;

    .line 11
    .line 12
    iput-object p5, p0, Lp0/b;->n:Lg0/i;

    .line 13
    .line 14
    iput-object p6, p0, Lp0/b;->o:Lg0/e;

    .line 15
    .line 16
    iput-object p7, p0, Lp0/b;->p:Ln0/K;

    .line 17
    .line 18
    iput-object p8, p0, Lp0/b;->q:Lg0/e;

    .line 19
    .line 20
    iput-object p10, p0, Lp0/b;->r:LC1/i;

    .line 21
    .line 22
    iput-object p4, p0, Lp0/b;->t:Ln1/k;

    .line 23
    .line 24
    iget-object p3, p1, Lq0/c;->f:[Lq0/b;

    .line 25
    .line 26
    array-length p3, p3

    .line 27
    new-array p3, p3, [LU/U;

    .line 28
    .line 29
    const/4 p6, 0x0

    .line 30
    move p7, p6

    .line 31
    :goto_0
    iget-object p8, p1, Lq0/c;->f:[Lq0/b;

    .line 32
    .line 33
    array-length p9, p8

    .line 34
    if-ge p7, p9, :cond_3

    .line 35
    .line 36
    aget-object p8, p8, p7

    .line 37
    .line 38
    iget-object p8, p8, Lq0/b;->j:[LU/p;

    .line 39
    .line 40
    array-length p9, p8

    .line 41
    new-array p9, p9, [LU/p;

    .line 42
    .line 43
    move p10, p6

    .line 44
    :goto_1
    array-length v0, p8

    .line 45
    if-ge p10, v0, :cond_2

    .line 46
    .line 47
    aget-object v0, p8, p10

    .line 48
    .line 49
    invoke-virtual {v0}, LU/p;->a()LU/o;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-interface {p5, v0}, Lg0/i;->c(LU/p;)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    iput v0, v1, LU/o;->N:I

    .line 58
    .line 59
    new-instance v0, LU/p;

    .line 60
    .line 61
    invoke-direct {v0, v1}, LU/p;-><init>(LU/o;)V

    .line 62
    .line 63
    .line 64
    iget-boolean v1, p2, Lh0/f;->k:Z

    .line 65
    .line 66
    if-eqz v1, :cond_1

    .line 67
    .line 68
    iget-object v1, p2, Lh0/f;->m:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v1, LL1/g;

    .line 71
    .line 72
    invoke-virtual {v1, v0}, LL1/g;->b(LU/p;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_1

    .line 77
    .line 78
    invoke-virtual {v0}, LU/p;->a()LU/o;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const-string v2, "application/x-media3-cues"

    .line 83
    .line 84
    invoke-static {v2}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    iput-object v2, v1, LU/o;->m:Ljava/lang/String;

    .line 89
    .line 90
    iget-object v2, p2, Lh0/f;->m:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v2, LL1/g;

    .line 93
    .line 94
    invoke-virtual {v2, v0}, LL1/g;->c(LU/p;)I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    iput v2, v1, LU/o;->K:I

    .line 99
    .line 100
    new-instance v2, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    iget-object v3, v0, LU/p;->n:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    iget-object v0, v0, LU/p;->k:Ljava/lang/String;

    .line 111
    .line 112
    if-eqz v0, :cond_0

    .line 113
    .line 114
    const-string v3, " "

    .line 115
    .line 116
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    goto :goto_2

    .line 121
    :cond_0
    const-string v0, ""

    .line 122
    .line 123
    :goto_2
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    iput-object v0, v1, LU/o;->j:Ljava/lang/String;

    .line 131
    .line 132
    const-wide v2, 0x7fffffffffffffffL

    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    iput-wide v2, v1, LU/o;->r:J

    .line 138
    .line 139
    new-instance v0, LU/p;

    .line 140
    .line 141
    invoke-direct {v0, v1}, LU/p;-><init>(LU/o;)V

    .line 142
    .line 143
    .line 144
    :cond_1
    aput-object v0, p9, p10

    .line 145
    .line 146
    add-int/lit8 p10, p10, 0x1

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_2
    new-instance p8, LU/U;

    .line 150
    .line 151
    invoke-static {p7}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p10

    .line 155
    invoke-direct {p8, p10, p9}, LU/U;-><init>(Ljava/lang/String;[LU/p;)V

    .line 156
    .line 157
    .line 158
    aput-object p8, p3, p7

    .line 159
    .line 160
    add-int/lit8 p7, p7, 0x1

    .line 161
    .line 162
    goto/16 :goto_0

    .line 163
    .line 164
    :cond_3
    new-instance p1, Lr0/k0;

    .line 165
    .line 166
    invoke-direct {p1, p3}, Lr0/k0;-><init>([LU/U;)V

    .line 167
    .line 168
    .line 169
    iput-object p1, p0, Lp0/b;->s:Lr0/k0;

    .line 170
    .line 171
    new-array p1, p6, [Ls0/i;

    .line 172
    .line 173
    iput-object p1, p0, Lp0/b;->w:[Ls0/i;

    .line 174
    .line 175
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    new-instance p1, Lr0/n;

    .line 179
    .line 180
    sget-object p2, Lv2/I;->l:Lv2/G;

    .line 181
    .line 182
    sget-object p2, Lv2/a0;->o:Lv2/a0;

    .line 183
    .line 184
    invoke-direct {p1, p2, p2}, Lr0/n;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 185
    .line 186
    .line 187
    iput-object p1, p0, Lp0/b;->x:Lr0/n;

    .line 188
    .line 189
    return-void
.end method


# virtual methods
.method public final b(JLb0/o0;)J
    .locals 6

    .line 1
    iget-object v0, p0, Lp0/b;->w:[Ls0/i;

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
    iget v4, v3, Ls0/i;->k:I

    .line 10
    .line 11
    const/4 v5, 0x2

    .line 12
    if-ne v4, v5, :cond_0

    .line 13
    .line 14
    iget-object v0, v3, Ls0/i;->o:Ls0/j;

    .line 15
    .line 16
    invoke-interface {v0, p1, p2, p3}, Ls0/j;->b(JLb0/o0;)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    return-wide p1

    .line 21
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-wide p1
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lp0/b;->x:Lr0/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/n;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final i()J
    .locals 2

    .line 1
    iget-object v0, p0, Lp0/b;->x:Lr0/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/n;->i()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final j()J
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide v0
.end method

.method public final l()Lr0/k0;
    .locals 1

    .line 1
    iget-object v0, p0, Lp0/b;->s:Lr0/k0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m(Lr0/y;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp0/b;->u:Lr0/y;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lr0/y;->e(Lr0/z;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final n([Lu0/r;[Z[Lr0/c0;[ZJ)J
    .locals 17

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    array-length v2, v15

    .line 12
    if-ge v1, v2, :cond_5

    .line 13
    .line 14
    aget-object v2, p3, v1

    .line 15
    .line 16
    const/4 v14, 0x0

    .line 17
    if-eqz v2, :cond_2

    .line 18
    .line 19
    check-cast v2, Ls0/i;

    .line 20
    .line 21
    aget-object v3, v15, v1

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    aget-boolean v4, p2, v1

    .line 26
    .line 27
    if-nez v4, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    iget-object v4, v2, Ls0/i;->o:Ls0/j;

    .line 31
    .line 32
    check-cast v4, Lp0/a;

    .line 33
    .line 34
    iput-object v3, v4, Lp0/a;->e:Lu0/r;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    :goto_1
    invoke-virtual {v2, v14}, Ls0/i;->C(Le0/b;)V

    .line 41
    .line 42
    .line 43
    aput-object v14, p3, v1

    .line 44
    .line 45
    :cond_2
    :goto_2
    aget-object v2, p3, v1

    .line 46
    .line 47
    if-nez v2, :cond_4

    .line 48
    .line 49
    aget-object v10, v15, v1

    .line 50
    .line 51
    if-eqz v10, :cond_4

    .line 52
    .line 53
    iget-object v2, v5, Lp0/b;->s:Lr0/k0;

    .line 54
    .line 55
    invoke-interface {v10}, Lu0/r;->j()LU/U;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v2, v3}, Lr0/k0;->b(LU/U;)I

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    iget-object v8, v5, Lp0/b;->v:Lq0/c;

    .line 64
    .line 65
    iget-object v2, v5, Lp0/b;->k:Lh0/f;

    .line 66
    .line 67
    iget-object v3, v2, Lh0/f;->l:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v3, LZ/g;

    .line 70
    .line 71
    invoke-interface {v3}, LZ/g;->b()LZ/h;

    .line 72
    .line 73
    .line 74
    move-result-object v11

    .line 75
    iget-object v3, v5, Lp0/b;->l:LZ/z;

    .line 76
    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    invoke-interface {v11, v3}, LZ/h;->r(LZ/z;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    new-instance v4, Lp0/a;

    .line 83
    .line 84
    iget-object v3, v2, Lh0/f;->m:Ljava/lang/Object;

    .line 85
    .line 86
    move-object v12, v3

    .line 87
    check-cast v12, LL1/g;

    .line 88
    .line 89
    iget-boolean v13, v2, Lh0/f;->k:Z

    .line 90
    .line 91
    iget-object v7, v5, Lp0/b;->m:Lv0/o;

    .line 92
    .line 93
    move-object v6, v4

    .line 94
    invoke-direct/range {v6 .. v13}, Lp0/a;-><init>(Lv0/o;Lq0/c;ILu0/r;LZ/h;LL1/g;Z)V

    .line 95
    .line 96
    .line 97
    move-object v2, v0

    .line 98
    new-instance v0, Ls0/i;

    .line 99
    .line 100
    iget-object v3, v5, Lp0/b;->v:Lq0/c;

    .line 101
    .line 102
    iget-object v3, v3, Lq0/c;->f:[Lq0/b;

    .line 103
    .line 104
    aget-object v3, v3, v9

    .line 105
    .line 106
    iget v3, v3, Lq0/b;->a:I

    .line 107
    .line 108
    iget-object v12, v5, Lp0/b;->q:Lg0/e;

    .line 109
    .line 110
    const/4 v13, 0x0

    .line 111
    move-object v6, v2

    .line 112
    const/4 v2, 0x0

    .line 113
    move v7, v1

    .line 114
    move v1, v3

    .line 115
    const/4 v3, 0x0

    .line 116
    move-object v8, v6

    .line 117
    iget-object v6, v5, Lp0/b;->r:LC1/i;

    .line 118
    .line 119
    iget-object v9, v5, Lp0/b;->n:Lg0/i;

    .line 120
    .line 121
    iget-object v10, v5, Lp0/b;->o:Lg0/e;

    .line 122
    .line 123
    iget-object v11, v5, Lp0/b;->p:Ln0/K;

    .line 124
    .line 125
    move/from16 v16, v7

    .line 126
    .line 127
    move-object v15, v8

    .line 128
    move-wide/from16 v7, p5

    .line 129
    .line 130
    invoke-direct/range {v0 .. v14}, Ls0/i;-><init>(I[I[LU/p;Ls0/j;Lr0/d0;LC1/i;JLg0/i;Lg0/e;Ln0/K;Lg0/e;ZLw0/a;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v15, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    aput-object v0, p3, v16

    .line 137
    .line 138
    const/4 v0, 0x1

    .line 139
    aput-boolean v0, p4, v16

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_4
    move-object v15, v0

    .line 143
    move/from16 v16, v1

    .line 144
    .line 145
    :goto_3
    add-int/lit8 v1, v16, 0x1

    .line 146
    .line 147
    move-object v0, v15

    .line 148
    move-object/from16 v15, p1

    .line 149
    .line 150
    goto/16 :goto_0

    .line 151
    .line 152
    :cond_5
    move-object v15, v0

    .line 153
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    new-array v0, v0, [Ls0/i;

    .line 158
    .line 159
    iput-object v0, v5, Lp0/b;->w:[Ls0/i;

    .line 160
    .line 161
    invoke-virtual {v15, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    new-instance v0, Lc0/d;

    .line 165
    .line 166
    const/16 v1, 0x1b

    .line 167
    .line 168
    invoke-direct {v0, v1}, Lc0/d;-><init>(I)V

    .line 169
    .line 170
    .line 171
    invoke-static {v15, v0}, Lv2/r;->u(Ljava/util/List;Lu2/d;)Ljava/util/AbstractList;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iget-object v1, v5, Lp0/b;->t:Ln1/k;

    .line 176
    .line 177
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    new-instance v1, Lr0/n;

    .line 181
    .line 182
    invoke-direct {v1, v15, v0}, Lr0/n;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 183
    .line 184
    .line 185
    iput-object v1, v5, Lp0/b;->x:Lr0/n;

    .line 186
    .line 187
    return-wide p5
.end method

.method public final p(Lr0/e0;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lp0/b;->u:Lr0/y;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lr0/d0;->p(Lr0/e0;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final q()J
    .locals 2

    .line 1
    iget-object v0, p0, Lp0/b;->x:Lr0/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/n;->q()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final r()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp0/b;->m:Lv0/o;

    .line 2
    .line 3
    invoke-interface {v0}, Lv0/o;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(Lb0/P;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lp0/b;->x:Lr0/n;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lr0/n;->s(Lb0/P;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final t(J)J
    .locals 4

    .line 1
    iget-object v0, p0, Lp0/b;->w:[Ls0/i;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    invoke-virtual {v3, p1, p2}, Ls0/i;->D(J)V

    .line 10
    .line 11
    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-wide p1
.end method

.method public final v(J)V
    .locals 4

    .line 1
    iget-object v0, p0, Lp0/b;->w:[Ls0/i;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    invoke-virtual {v3, p1, p2}, Ls0/i;->v(J)V

    .line 10
    .line 11
    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public final x(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lp0/b;->x:Lr0/n;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lr0/n;->x(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
