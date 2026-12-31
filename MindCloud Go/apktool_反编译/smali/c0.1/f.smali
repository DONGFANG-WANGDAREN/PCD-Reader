.class public final Lc0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LU/L;
.implements Lr0/H;
.implements Lg0/f;


# instance fields
.field public final a:LX/B;

.field public final b:LU/Q;

.field public final c:LU/S;

.field public final d:Lc0/e;

.field public final e:Landroid/util/SparseArray;

.field public f:LX/n;

.field public g:LU/N;

.field public h:LX/D;

.field public i:Z


# direct methods
.method public constructor <init>(LX/B;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lc0/f;->a:LX/B;

    .line 8
    .line 9
    new-instance p1, LX/n;

    .line 10
    .line 11
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-direct {p1, v0}, LX/n;-><init>(Ljava/lang/Thread;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lc0/f;->f:LX/n;

    .line 32
    .line 33
    new-instance p1, LU/Q;

    .line 34
    .line 35
    invoke-direct {p1}, LU/Q;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lc0/f;->b:LU/Q;

    .line 39
    .line 40
    new-instance v0, LU/S;

    .line 41
    .line 42
    invoke-direct {v0}, LU/S;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lc0/f;->c:LU/S;

    .line 46
    .line 47
    new-instance v0, Lc0/e;

    .line 48
    .line 49
    invoke-direct {v0, p1}, Lc0/e;-><init>(LU/Q;)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lc0/f;->d:Lc0/e;

    .line 53
    .line 54
    new-instance p1, Landroid/util/SparseArray;

    .line 55
    .line 56
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lc0/f;->e:Landroid/util/SparseArray;

    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final A(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lc0/f;->K()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lc0/c;

    .line 6
    .line 7
    const/16 v0, 0xc

    .line 8
    .line 9
    invoke-direct {p2, v0}, Lc0/c;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/16 v0, 0x18

    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, p2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final B(LU/I;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lb0/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lb0/j;

    .line 6
    .line 7
    iget-object p1, p1, Lb0/j;->r:Lr0/B;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lc0/f;->I(Lr0/B;)Lc0/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    new-instance v0, Lc0/c;

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    invoke-direct {v0, v1}, Lc0/c;-><init>(I)V

    .line 24
    .line 25
    .line 26
    const/16 v1, 0xa

    .line 27
    .line 28
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final C(ILr0/B;Lo0/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lc0/f;->J(ILr0/B;)Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lc0/b;

    .line 6
    .line 7
    invoke-direct {p2, p1, p3}, Lc0/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/16 p3, 0x3ec

    .line 11
    .line 12
    invoke-virtual {p0, p1, p3, p2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final D(LU/D;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/d;

    .line 6
    .line 7
    const/4 v1, 0x4

    .line 8
    invoke-direct {v0, v1}, Lc0/d;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/16 v1, 0xe

    .line 12
    .line 13
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final E(LU/K;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/d;

    .line 6
    .line 7
    const/4 v1, 0x7

    .line 8
    invoke-direct {v0, v1}, Lc0/d;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/16 v1, 0xd

    .line 12
    .line 13
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final F(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LA0/a;

    .line 6
    .line 7
    const/16 v1, 0x1b

    .line 8
    .line 9
    invoke-direct {v0, v1}, LA0/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x7

    .line 13
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final G()Lc0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/f;->d:Lc0/e;

    .line 2
    .line 3
    iget-object v0, v0, Lc0/e;->d:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lr0/B;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lc0/f;->I(Lr0/B;)Lc0/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final H(LU/T;ILr0/B;)Lc0/a;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move/from16 v5, p2

    .line 6
    .line 7
    invoke-virtual {v4}, LU/T;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    move-object v6, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object/from16 v6, p3

    .line 17
    .line 18
    :goto_0
    iget-object v1, v0, Lc0/f;->a:LX/B;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    iget-object v1, v0, Lc0/f;->g:LU/N;

    .line 28
    .line 29
    check-cast v1, Lb0/E;

    .line 30
    .line 31
    invoke-virtual {v1}, Lb0/E;->s()LU/T;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v4, v1}, LU/T;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    iget-object v1, v0, Lc0/f;->g:LU/N;

    .line 42
    .line 43
    check-cast v1, Lb0/E;

    .line 44
    .line 45
    invoke-virtual {v1}, Lb0/E;->o()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-ne v5, v1, :cond_1

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/4 v1, 0x0

    .line 54
    :goto_1
    const-wide/16 v7, 0x0

    .line 55
    .line 56
    if-eqz v6, :cond_2

    .line 57
    .line 58
    invoke-virtual {v6}, Lr0/B;->b()Z

    .line 59
    .line 60
    .line 61
    move-result v9

    .line 62
    if-eqz v9, :cond_2

    .line 63
    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    iget-object v1, v0, Lc0/f;->g:LU/N;

    .line 67
    .line 68
    check-cast v1, Lb0/E;

    .line 69
    .line 70
    invoke-virtual {v1}, Lb0/E;->m()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    iget v9, v6, Lr0/B;->b:I

    .line 75
    .line 76
    if-ne v1, v9, :cond_5

    .line 77
    .line 78
    iget-object v1, v0, Lc0/f;->g:LU/N;

    .line 79
    .line 80
    check-cast v1, Lb0/E;

    .line 81
    .line 82
    invoke-virtual {v1}, Lb0/E;->n()I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    iget v9, v6, Lr0/B;->c:I

    .line 87
    .line 88
    if-ne v1, v9, :cond_5

    .line 89
    .line 90
    iget-object v1, v0, Lc0/f;->g:LU/N;

    .line 91
    .line 92
    check-cast v1, Lb0/E;

    .line 93
    .line 94
    invoke-virtual {v1}, Lb0/E;->q()J

    .line 95
    .line 96
    .line 97
    move-result-wide v7

    .line 98
    goto :goto_2

    .line 99
    :cond_2
    if-eqz v1, :cond_3

    .line 100
    .line 101
    iget-object v1, v0, Lc0/f;->g:LU/N;

    .line 102
    .line 103
    check-cast v1, Lb0/E;

    .line 104
    .line 105
    invoke-virtual {v1}, Lb0/E;->N()V

    .line 106
    .line 107
    .line 108
    iget-object v7, v1, Lb0/E;->i0:Lb0/e0;

    .line 109
    .line 110
    invoke-virtual {v1, v7}, Lb0/E;->l(Lb0/e0;)J

    .line 111
    .line 112
    .line 113
    move-result-wide v7

    .line 114
    goto :goto_2

    .line 115
    :cond_3
    invoke-virtual {v4}, LU/T;->p()Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_4

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_4
    iget-object v1, v0, Lc0/f;->c:LU/S;

    .line 123
    .line 124
    invoke-virtual {v4, v5, v1, v7, v8}, LU/T;->m(ILU/S;J)LU/S;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    iget-wide v7, v1, LU/S;->l:J

    .line 129
    .line 130
    invoke-static {v7, v8}, LX/G;->Z(J)J

    .line 131
    .line 132
    .line 133
    move-result-wide v7

    .line 134
    :cond_5
    :goto_2
    iget-object v1, v0, Lc0/f;->d:Lc0/e;

    .line 135
    .line 136
    iget-object v1, v1, Lc0/e;->d:Ljava/lang/Object;

    .line 137
    .line 138
    move-object v11, v1

    .line 139
    check-cast v11, Lr0/B;

    .line 140
    .line 141
    new-instance v1, Lc0/a;

    .line 142
    .line 143
    iget-object v9, v0, Lc0/f;->g:LU/N;

    .line 144
    .line 145
    check-cast v9, Lb0/E;

    .line 146
    .line 147
    invoke-virtual {v9}, Lb0/E;->s()LU/T;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    iget-object v10, v0, Lc0/f;->g:LU/N;

    .line 152
    .line 153
    check-cast v10, Lb0/E;

    .line 154
    .line 155
    invoke-virtual {v10}, Lb0/E;->o()I

    .line 156
    .line 157
    .line 158
    move-result v10

    .line 159
    iget-object v12, v0, Lc0/f;->g:LU/N;

    .line 160
    .line 161
    check-cast v12, Lb0/E;

    .line 162
    .line 163
    invoke-virtual {v12}, Lb0/E;->q()J

    .line 164
    .line 165
    .line 166
    move-result-wide v12

    .line 167
    iget-object v14, v0, Lc0/f;->g:LU/N;

    .line 168
    .line 169
    check-cast v14, Lb0/E;

    .line 170
    .line 171
    invoke-virtual {v14}, Lb0/E;->N()V

    .line 172
    .line 173
    .line 174
    iget-object v14, v14, Lb0/E;->i0:Lb0/e0;

    .line 175
    .line 176
    iget-wide v14, v14, Lb0/e0;->r:J

    .line 177
    .line 178
    invoke-static {v14, v15}, LX/G;->Z(J)J

    .line 179
    .line 180
    .line 181
    move-result-wide v14

    .line 182
    invoke-direct/range {v1 .. v15}, Lc0/a;-><init>(JLU/T;ILr0/B;JLU/T;ILr0/B;JJ)V

    .line 183
    .line 184
    .line 185
    return-object v1
.end method

.method public final I(Lr0/B;)Lc0/a;
    .locals 3

    .line 1
    iget-object v0, p0, Lc0/f;->g:LU/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v1, p0, Lc0/f;->d:Lc0/e;

    .line 12
    .line 13
    iget-object v1, v1, Lc0/e;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Lv2/f0;

    .line 16
    .line 17
    invoke-virtual {v1, p1}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, LU/T;

    .line 22
    .line 23
    :goto_0
    if-eqz p1, :cond_2

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    iget-object v0, p1, Lr0/B;->a:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v2, p0, Lc0/f;->b:LU/Q;

    .line 31
    .line 32
    invoke-virtual {v1, v0, v2}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget v0, v0, LU/Q;->c:I

    .line 37
    .line 38
    invoke-virtual {p0, v1, v0, p1}, Lc0/f;->H(LU/T;ILr0/B;)Lc0/a;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :cond_2
    :goto_1
    iget-object p1, p0, Lc0/f;->g:LU/N;

    .line 44
    .line 45
    check-cast p1, Lb0/E;

    .line 46
    .line 47
    invoke-virtual {p1}, Lb0/E;->o()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    iget-object v1, p0, Lc0/f;->g:LU/N;

    .line 52
    .line 53
    check-cast v1, Lb0/E;

    .line 54
    .line 55
    invoke-virtual {v1}, Lb0/E;->s()LU/T;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, LU/T;->o()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-ge p1, v2, :cond_3

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    sget-object v1, LU/T;->a:LU/P;

    .line 67
    .line 68
    :goto_2
    invoke-virtual {p0, v1, p1, v0}, Lc0/f;->H(LU/T;ILr0/B;)Lc0/a;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1
.end method

.method public final J(ILr0/B;)Lc0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/f;->g:LU/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lc0/f;->d:Lc0/e;

    .line 9
    .line 10
    iget-object v0, v0, Lc0/e;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lv2/f0;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, LU/T;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lc0/f;->I(Lr0/B;)Lc0/a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    sget-object v0, LU/T;->a:LU/P;

    .line 28
    .line 29
    invoke-virtual {p0, v0, p1, p2}, Lc0/f;->H(LU/T;ILr0/B;)Lc0/a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_1
    iget-object p2, p0, Lc0/f;->g:LU/N;

    .line 35
    .line 36
    check-cast p2, Lb0/E;

    .line 37
    .line 38
    invoke-virtual {p2}, Lb0/E;->s()LU/T;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p2}, LU/T;->o()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-ge p1, v0, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    sget-object p2, LU/T;->a:LU/P;

    .line 50
    .line 51
    :goto_0
    const/4 v0, 0x0

    .line 52
    invoke-virtual {p0, p2, p1, v0}, Lc0/f;->H(LU/T;ILr0/B;)Lc0/a;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1
.end method

.method public final K()Lc0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/f;->d:Lc0/e;

    .line 2
    .line 3
    iget-object v0, v0, Lc0/e;->f:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lr0/B;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lc0/f;->I(Lr0/B;)Lc0/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final L(Lc0/a;ILX/k;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/f;->e:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p2, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lc0/f;->f:LX/n;

    .line 7
    .line 8
    invoke-virtual {p1, p2, p3}, LX/n;->e(ILX/k;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final M(Lb0/E;Landroid/os/Looper;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lc0/f;->g:LU/N;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lc0/f;->d:Lc0/e;

    .line 8
    .line 9
    iget-object v0, v0, Lc0/e;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lv2/I;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v0, v2

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    move v0, v1

    .line 23
    :goto_1
    invoke-static {v0}, La/a;->u(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lc0/f;->g:LU/N;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iget-object v3, p0, Lc0/f;->a:LX/B;

    .line 33
    .line 34
    invoke-virtual {v3, p2, v0}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lc0/f;->h:LX/D;

    .line 39
    .line 40
    iget-object v0, p0, Lc0/f;->f:LX/n;

    .line 41
    .line 42
    new-instance v8, Lc0/b;

    .line 43
    .line 44
    invoke-direct {v8, p0, p1}, Lc0/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    iget-object v7, p0, Lc0/f;->a:LX/B;

    .line 51
    .line 52
    if-nez v7, :cond_2

    .line 53
    .line 54
    move v1, v2

    .line 55
    :cond_2
    invoke-static {v1}, La/a;->u(Z)V

    .line 56
    .line 57
    .line 58
    new-instance v3, LX/n;

    .line 59
    .line 60
    iget-object v4, v0, LX/n;->d:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 61
    .line 62
    invoke-virtual {p2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    iget-boolean v9, v0, LX/n;->i:Z

    .line 67
    .line 68
    move-object v5, p2

    .line 69
    invoke-direct/range {v3 .. v9}, LX/n;-><init>(Ljava/util/concurrent/CopyOnWriteArraySet;Landroid/os/Looper;Ljava/lang/Thread;LX/B;LX/l;Z)V

    .line 70
    .line 71
    .line 72
    iput-object v3, p0, Lc0/f;->f:LX/n;

    .line 73
    .line 74
    return-void
.end method

.method public final a(LU/e0;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->K()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lb0/x;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, Lb0/x;-><init>(Lc0/a;LU/e0;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x19

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final b(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LA0/a;

    .line 6
    .line 7
    const/16 v1, 0x1d

    .line 8
    .line 9
    invoke-direct {v0, v1}, LA0/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x6

    .line 13
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final c(I)V
    .locals 4

    .line 1
    iget-object p1, p0, Lc0/f;->g:LU/N;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lc0/f;->d:Lc0/e;

    .line 7
    .line 8
    iget-object v1, v0, Lc0/e;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lv2/I;

    .line 11
    .line 12
    iget-object v2, v0, Lc0/e;->e:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lr0/B;

    .line 15
    .line 16
    iget-object v3, v0, Lc0/e;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v3, LU/Q;

    .line 19
    .line 20
    invoke-static {p1, v1, v2, v3}, Lc0/e;->d(LU/N;Lv2/I;Lr0/B;LU/Q;)Lr0/B;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, v0, Lc0/e;->d:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Lb0/E;

    .line 27
    .line 28
    invoke-virtual {p1}, Lb0/E;->s()LU/T;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Lc0/e;->i(LU/T;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v0, LA0/a;

    .line 40
    .line 41
    const/16 v1, 0x15

    .line 42
    .line 43
    invoke-direct {v0, v1}, LA0/a;-><init>(I)V

    .line 44
    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final d()V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(ILr0/B;Lr0/t;Lo0/g;Ljava/io/IOException;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lc0/f;->J(ILr0/B;)Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance p1, LE0/a;

    .line 6
    .line 7
    invoke-direct/range {p1 .. p6}, LE0/a;-><init>(Lc0/a;Lr0/t;Lo0/g;Ljava/io/IOException;Z)V

    .line 8
    .line 9
    .line 10
    const/16 p3, 0x3eb

    .line 11
    .line 12
    invoke-virtual {p0, p2, p3, p1}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final f(ILr0/B;Lr0/t;Lo0/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lc0/f;->J(ILr0/B;)Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lc0/c;

    .line 6
    .line 7
    const/16 p3, 0x16

    .line 8
    .line 9
    invoke-direct {p2, p3}, Lc0/c;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/16 p3, 0x3e9

    .line 13
    .line 14
    invoke-virtual {p0, p1, p3, p2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final g(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/c;

    .line 6
    .line 7
    const/16 v1, 0x1d

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lc0/c;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/16 v1, 0x8

    .line 13
    .line 14
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final h(ILr0/B;Lo0/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lc0/f;->J(ILr0/B;)Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lc0/d;

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    invoke-direct {p2, p3}, Lc0/d;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/16 p3, 0x3ed

    .line 12
    .line 13
    invoke-virtual {p0, p1, p3, p2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final i(LU/J;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/c;

    .line 6
    .line 7
    const/16 v1, 0x11

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lc0/c;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/16 v1, 0xc

    .line 13
    .line 14
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final j(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/d;

    .line 6
    .line 7
    const/4 v1, 0x5

    .line 8
    invoke-direct {v0, v1}, Lc0/d;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final k(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->K()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/d;

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-direct {v0, v1}, Lc0/d;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/16 v1, 0x17

    .line 12
    .line 13
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final l(Ljava/util/List;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/c;

    .line 6
    .line 7
    const/4 v1, 0x5

    .line 8
    invoke-direct {v0, v1}, Lc0/c;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/16 v1, 0x1b

    .line 12
    .line 13
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final m(LU/a0;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/c;

    .line 6
    .line 7
    const/16 v1, 0x1a

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lc0/c;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final n(IZ)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LA0/a;

    .line 6
    .line 7
    const/16 v0, 0x18

    .line 8
    .line 9
    invoke-direct {p2, v0}, LA0/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    invoke-virtual {p0, p1, v0, p2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final o(ILr0/B;Lr0/t;Lo0/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lc0/f;->J(ILr0/B;)Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lc0/c;

    .line 6
    .line 7
    const/16 p3, 0x14

    .line 8
    .line 9
    invoke-direct {p2, p3}, Lc0/c;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/16 p3, 0x3ea

    .line 13
    .line 14
    invoke-virtual {p0, p1, p3, p2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final p(IZ)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lc0/c;

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    invoke-direct {p2, v0}, Lc0/c;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x5

    .line 12
    invoke-virtual {p0, p1, v0, p2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final q(F)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->K()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/c;

    .line 6
    .line 7
    const/16 v1, 0x10

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lc0/c;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/16 v1, 0x16

    .line 13
    .line 14
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final r(LU/I;)V
    .locals 3

    .line 1
    instance-of v0, p1, Lb0/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lb0/j;

    .line 7
    .line 8
    iget-object v0, v0, Lb0/j;->r:Lr0/B;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lc0/f;->I(Lr0/B;)Lc0/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    new-instance v1, LE0/a;

    .line 22
    .line 23
    const/16 v2, 0x10

    .line 24
    .line 25
    invoke-direct {v1, v0, p1, v2}, LE0/a;-><init>(Lc0/a;Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    const/16 p1, 0xa

    .line 29
    .line 30
    invoke-virtual {p0, v0, p1, v1}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final s(LU/A;I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LA0/a;

    .line 6
    .line 7
    const/16 v0, 0x16

    .line 8
    .line 9
    invoke-direct {p2, v0}, LA0/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p0, p1, v0, p2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final t(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->K()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/c;

    .line 6
    .line 7
    const/16 v1, 0x19

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lc0/c;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/16 v1, 0x15

    .line 13
    .line 14
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final u(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/c;

    .line 6
    .line 7
    const/4 v1, 0x7

    .line 8
    invoke-direct {v0, v1}, Lc0/c;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x4

    .line 12
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final v(LW/c;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lc0/d;

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-direct {v0, v1}, Lc0/d;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/16 v1, 0x1b

    .line 12
    .line 13
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final w(ILU/M;LU/M;)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lc0/f;->i:Z

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lc0/f;->g:LU/N;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lc0/f;->d:Lc0/e;

    .line 13
    .line 14
    iget-object v2, v1, Lc0/e;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Lv2/I;

    .line 17
    .line 18
    iget-object v3, v1, Lc0/e;->e:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v3, Lr0/B;

    .line 21
    .line 22
    iget-object v4, v1, Lc0/e;->a:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v4, LU/Q;

    .line 25
    .line 26
    invoke-static {v0, v2, v3, v4}, Lc0/e;->d(LU/N;Lv2/I;Lr0/B;LU/Q;)Lr0/B;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, v1, Lc0/e;->d:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, Lb0/u;

    .line 37
    .line 38
    invoke-direct {v1, v0, p1, p2, p3}, Lb0/u;-><init>(Lc0/a;ILU/M;LU/M;)V

    .line 39
    .line 40
    .line 41
    const/16 p1, 0xb

    .line 42
    .line 43
    invoke-virtual {p0, v0, p1, v1}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final x(LU/F;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->G()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LA0/a;

    .line 6
    .line 7
    const/16 v1, 0x1a

    .line 8
    .line 9
    invoke-direct {v0, v1}, LA0/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/16 v1, 0x1c

    .line 13
    .line 14
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final y(ILr0/B;Lr0/t;Lo0/g;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lc0/f;->J(ILr0/B;)Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lc0/c;

    .line 6
    .line 7
    const/16 p3, 0xd

    .line 8
    .line 9
    invoke-direct {p2, p3}, Lc0/c;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/16 p3, 0x3e8

    .line 13
    .line 14
    invoke-virtual {p0, p1, p3, p2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final z(LU/d;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc0/f;->K()Lc0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LA0/a;

    .line 6
    .line 7
    const/16 v1, 0x19

    .line 8
    .line 9
    invoke-direct {v0, v1}, LA0/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/16 v1, 0x14

    .line 13
    .line 14
    invoke-virtual {p0, p1, v1, v0}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
