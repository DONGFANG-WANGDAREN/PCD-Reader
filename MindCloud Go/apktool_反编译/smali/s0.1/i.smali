.class public final Ls0/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/c0;
.implements Lr0/e0;
.implements Lv0/i;
.implements Lv0/l;


# instance fields
.field public A:LU/p;

.field public B:Ls0/h;

.field public C:J

.field public D:J

.field public E:I

.field public F:Ls0/a;

.field public G:Z

.field public H:Z

.field public I:Z

.field public final k:I

.field public final l:[I

.field public final m:[LU/p;

.field public final n:[Z

.field public final o:Ls0/j;

.field public final p:Ljava/lang/Object;

.field public final q:Lg0/e;

.field public final r:Ln0/K;

.field public final s:Lv0/n;

.field public final t:LU/m;

.field public final u:Ljava/util/ArrayList;

.field public final v:Ljava/util/List;

.field public final w:Lr0/b0;

.field public final x:[Lr0/b0;

.field public final y:Ln0/n;

.field public z:Ls0/f;


# direct methods
.method public constructor <init>(I[I[LU/p;Ls0/j;Lr0/d0;LC1/i;JLg0/i;Lg0/e;Ln0/K;Lg0/e;ZLw0/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Ls0/i;->k:I

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    new-array p2, v0, [I

    .line 10
    .line 11
    :cond_0
    iput-object p2, p0, Ls0/i;->l:[I

    .line 12
    .line 13
    if-nez p3, :cond_1

    .line 14
    .line 15
    new-array p3, v0, [LU/p;

    .line 16
    .line 17
    :cond_1
    iput-object p3, p0, Ls0/i;->m:[LU/p;

    .line 18
    .line 19
    iput-object p4, p0, Ls0/i;->o:Ls0/j;

    .line 20
    .line 21
    iput-object p5, p0, Ls0/i;->p:Ljava/lang/Object;

    .line 22
    .line 23
    iput-object p12, p0, Ls0/i;->q:Lg0/e;

    .line 24
    .line 25
    iput-object p11, p0, Ls0/i;->r:Ln0/K;

    .line 26
    .line 27
    iput-boolean p13, p0, Ls0/i;->G:Z

    .line 28
    .line 29
    new-instance p3, Lv0/n;

    .line 30
    .line 31
    if-eqz p14, :cond_2

    .line 32
    .line 33
    invoke-direct {p3, p14}, Lv0/n;-><init>(Lw0/a;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    const-string p4, "ChunkSampleStream"

    .line 38
    .line 39
    invoke-direct {p3, p4}, Lv0/n;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    iput-object p3, p0, Ls0/i;->s:Lv0/n;

    .line 43
    .line 44
    new-instance p3, LU/m;

    .line 45
    .line 46
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p3, p0, Ls0/i;->t:LU/m;

    .line 50
    .line 51
    new-instance p3, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object p3, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-static {p3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    iput-object p3, p0, Ls0/i;->v:Ljava/util/List;

    .line 63
    .line 64
    array-length p2, p2

    .line 65
    new-array p3, p2, [Lr0/b0;

    .line 66
    .line 67
    iput-object p3, p0, Ls0/i;->x:[Lr0/b0;

    .line 68
    .line 69
    new-array p3, p2, [Z

    .line 70
    .line 71
    iput-object p3, p0, Ls0/i;->n:[Z

    .line 72
    .line 73
    add-int/lit8 p3, p2, 0x1

    .line 74
    .line 75
    new-array p4, p3, [I

    .line 76
    .line 77
    new-array p3, p3, [Lr0/b0;

    .line 78
    .line 79
    new-instance p5, Lr0/b0;

    .line 80
    .line 81
    invoke-virtual {p9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-direct {p5, p6, p9, p10}, Lr0/b0;-><init>(LC1/i;Lg0/i;Lg0/e;)V

    .line 85
    .line 86
    .line 87
    iput-object p5, p0, Ls0/i;->w:Lr0/b0;

    .line 88
    .line 89
    aput p1, p4, v0

    .line 90
    .line 91
    aput-object p5, p3, v0

    .line 92
    .line 93
    :goto_1
    if-ge v0, p2, :cond_3

    .line 94
    .line 95
    new-instance p1, Lr0/b0;

    .line 96
    .line 97
    const/4 p5, 0x0

    .line 98
    invoke-direct {p1, p6, p5, p5}, Lr0/b0;-><init>(LC1/i;Lg0/i;Lg0/e;)V

    .line 99
    .line 100
    .line 101
    iget-object p5, p0, Ls0/i;->x:[Lr0/b0;

    .line 102
    .line 103
    aput-object p1, p5, v0

    .line 104
    .line 105
    add-int/lit8 p5, v0, 0x1

    .line 106
    .line 107
    aput-object p1, p3, p5

    .line 108
    .line 109
    iget-object p1, p0, Ls0/i;->l:[I

    .line 110
    .line 111
    aget p1, p1, v0

    .line 112
    .line 113
    aput p1, p4, p5

    .line 114
    .line 115
    move v0, p5

    .line 116
    goto :goto_1

    .line 117
    :cond_3
    new-instance p1, Ln0/n;

    .line 118
    .line 119
    invoke-direct {p1, p4, p3}, Ln0/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    iput-object p1, p0, Ls0/i;->y:Ln0/n;

    .line 123
    .line 124
    iput-wide p7, p0, Ls0/i;->C:J

    .line 125
    .line 126
    iput-wide p7, p0, Ls0/i;->D:J

    .line 127
    .line 128
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 9

    .line 1
    iget-object v0, p0, Ls0/i;->w:Lr0/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/b0;->t()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Ls0/i;->E:I

    .line 8
    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Ls0/i;->B(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    :goto_0
    iget v1, p0, Ls0/i;->E:I

    .line 16
    .line 17
    if-gt v1, v0, :cond_1

    .line 18
    .line 19
    add-int/lit8 v2, v1, 0x1

    .line 20
    .line 21
    iput v2, p0, Ls0/i;->E:I

    .line 22
    .line 23
    iget-object v2, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ls0/a;

    .line 30
    .line 31
    iget-object v4, v1, Ls0/f;->n:LU/p;

    .line 32
    .line 33
    iget-object v2, p0, Ls0/i;->A:LU/p;

    .line 34
    .line 35
    invoke-virtual {v4, v2}, LU/p;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_0

    .line 40
    .line 41
    iget v5, v1, Ls0/f;->o:I

    .line 42
    .line 43
    iget-object v6, v1, Ls0/f;->p:Ljava/lang/Object;

    .line 44
    .line 45
    iget-wide v7, v1, Ls0/f;->q:J

    .line 46
    .line 47
    iget-object v2, p0, Ls0/i;->q:Lg0/e;

    .line 48
    .line 49
    iget v3, p0, Ls0/i;->k:I

    .line 50
    .line 51
    invoke-virtual/range {v2 .. v8}, Lg0/e;->b(ILU/p;ILjava/lang/Object;J)V

    .line 52
    .line 53
    .line 54
    :cond_0
    iput-object v4, p0, Ls0/i;->A:LU/p;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    return-void
.end method

.method public final B(II)I
    .locals 2

    .line 1
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    iget-object v0, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge p2, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ls0/a;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, Ls0/a;->c(I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-le v0, p1, :cond_0

    .line 23
    .line 24
    add-int/lit8 p2, p2, -0x1

    .line 25
    .line 26
    return p2

    .line 27
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    add-int/lit8 p1, p1, -0x1

    .line 32
    .line 33
    return p1
.end method

.method public final C(Le0/b;)V
    .locals 6

    .line 1
    iput-object p1, p0, Ls0/i;->B:Ls0/h;

    .line 2
    .line 3
    iget-object p1, p0, Ls0/i;->w:Lr0/b0;

    .line 4
    .line 5
    invoke-virtual {p1}, Lr0/b0;->k()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lr0/b0;->h:La3/b;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v2, p1, Lr0/b0;->e:Lg0/e;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, La3/b;->w(Lg0/e;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p1, Lr0/b0;->h:La3/b;

    .line 19
    .line 20
    iput-object v1, p1, Lr0/b0;->g:LU/p;

    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, Ls0/i;->x:[Lr0/b0;

    .line 23
    .line 24
    array-length v0, p1

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    if-ge v2, v0, :cond_2

    .line 27
    .line 28
    aget-object v3, p1, v2

    .line 29
    .line 30
    invoke-virtual {v3}, Lr0/b0;->k()V

    .line 31
    .line 32
    .line 33
    iget-object v4, v3, Lr0/b0;->h:La3/b;

    .line 34
    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    iget-object v5, v3, Lr0/b0;->e:Lg0/e;

    .line 38
    .line 39
    invoke-virtual {v4, v5}, La3/b;->w(Lg0/e;)V

    .line 40
    .line 41
    .line 42
    iput-object v1, v3, Lr0/b0;->h:La3/b;

    .line 43
    .line 44
    iput-object v1, v3, Lr0/b0;->g:LU/p;

    .line 45
    .line 46
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object p1, p0, Ls0/i;->s:Lv0/n;

    .line 50
    .line 51
    invoke-virtual {p1, p0}, Lv0/n;->e(Lv0/l;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final D(J)V
    .locals 10

    .line 1
    iput-wide p1, p0, Ls0/i;->D:J

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Ls0/i;->G:Z

    .line 5
    .line 6
    invoke-virtual {p0}, Ls0/i;->z()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iput-wide p1, p0, Ls0/i;->C:J

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    move v1, v0

    .line 16
    :goto_0
    iget-object v2, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const/4 v4, 0x0

    .line 23
    if-ge v1, v3, :cond_3

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Ls0/a;

    .line 30
    .line 31
    iget-wide v5, v3, Ls0/f;->q:J

    .line 32
    .line 33
    cmp-long v5, v5, p1

    .line 34
    .line 35
    if-nez v5, :cond_1

    .line 36
    .line 37
    iget-wide v6, v3, Ls0/a;->u:J

    .line 38
    .line 39
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    cmp-long v6, v6, v8

    .line 45
    .line 46
    if-nez v6, :cond_1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    if-lez v5, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    :goto_1
    move-object v3, v4

    .line 56
    :goto_2
    iget-object v1, p0, Ls0/i;->w:Lr0/b0;

    .line 57
    .line 58
    const/4 v5, 0x1

    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    invoke-virtual {v3, v0}, Ls0/a;->c(I)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-virtual {v1, v3}, Lr0/b0;->F(I)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    goto :goto_5

    .line 70
    :cond_4
    invoke-virtual {p0}, Ls0/i;->i()J

    .line 71
    .line 72
    .line 73
    move-result-wide v6

    .line 74
    const-wide/high16 v8, -0x8000000000000000L

    .line 75
    .line 76
    cmp-long v3, v6, v8

    .line 77
    .line 78
    if-eqz v3, :cond_6

    .line 79
    .line 80
    cmp-long v3, p1, v6

    .line 81
    .line 82
    if-gez v3, :cond_5

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    move v3, v0

    .line 86
    goto :goto_4

    .line 87
    :cond_6
    :goto_3
    move v3, v5

    .line 88
    :goto_4
    invoke-virtual {v1, p1, p2, v3}, Lr0/b0;->G(JZ)Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    :goto_5
    iget-object v6, p0, Ls0/i;->x:[Lr0/b0;

    .line 93
    .line 94
    if-eqz v3, :cond_7

    .line 95
    .line 96
    invoke-virtual {v1}, Lr0/b0;->t()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    invoke-virtual {p0, v1, v0}, Ls0/i;->B(II)I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    iput v1, p0, Ls0/i;->E:I

    .line 105
    .line 106
    array-length v1, v6

    .line 107
    :goto_6
    if-ge v0, v1, :cond_a

    .line 108
    .line 109
    aget-object v2, v6, v0

    .line 110
    .line 111
    invoke-virtual {v2, p1, p2, v5}, Lr0/b0;->G(JZ)Z

    .line 112
    .line 113
    .line 114
    add-int/lit8 v0, v0, 0x1

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_7
    iput-wide p1, p0, Ls0/i;->C:J

    .line 118
    .line 119
    iput-boolean v0, p0, Ls0/i;->I:Z

    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 122
    .line 123
    .line 124
    iput v0, p0, Ls0/i;->E:I

    .line 125
    .line 126
    iget-object p1, p0, Ls0/i;->s:Lv0/n;

    .line 127
    .line 128
    invoke-virtual {p1}, Lv0/n;->d()Z

    .line 129
    .line 130
    .line 131
    move-result p2

    .line 132
    if-eqz p2, :cond_9

    .line 133
    .line 134
    invoke-virtual {v1}, Lr0/b0;->k()V

    .line 135
    .line 136
    .line 137
    array-length p2, v6

    .line 138
    :goto_7
    if-ge v0, p2, :cond_8

    .line 139
    .line 140
    aget-object v1, v6, v0

    .line 141
    .line 142
    invoke-virtual {v1}, Lr0/b0;->k()V

    .line 143
    .line 144
    .line 145
    add-int/lit8 v0, v0, 0x1

    .line 146
    .line 147
    goto :goto_7

    .line 148
    :cond_8
    invoke-virtual {p1}, Lv0/n;->b()V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_9
    iput-object v4, p1, Lv0/n;->m:Ljava/io/IOException;

    .line 153
    .line 154
    invoke-virtual {v1, v0}, Lr0/b0;->E(Z)V

    .line 155
    .line 156
    .line 157
    array-length p1, v6

    .line 158
    move p2, v0

    .line 159
    :goto_8
    if-ge p2, p1, :cond_a

    .line 160
    .line 161
    aget-object v1, v6, p2

    .line 162
    .line 163
    invoke-virtual {v1, v0}, Lr0/b0;->E(Z)V

    .line 164
    .line 165
    .line 166
    add-int/lit8 p2, p2, 0x1

    .line 167
    .line 168
    goto :goto_8

    .line 169
    :cond_a
    return-void
.end method

.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Ls0/i;->s:Lv0/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv0/n;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Ls0/i;->w:Lr0/b0;

    .line 7
    .line 8
    invoke-virtual {v1}, Lr0/b0;->z()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lv0/n;->d()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Ls0/i;->o:Ls0/j;

    .line 18
    .line 19
    invoke-interface {v0}, Ls0/j;->a()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ls0/i;->s:Lv0/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv0/n;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final d(Lv0/k;JJLjava/io/IOException;I)Lh1/e;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Ls0/f;

    .line 6
    .line 7
    iget-object v2, v1, Ls0/f;->s:LZ/y;

    .line 8
    .line 9
    iget-wide v11, v2, LZ/y;->l:J

    .line 10
    .line 11
    instance-of v2, v1, Ls0/a;

    .line 12
    .line 13
    iget-object v13, v0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/4 v14, 0x1

    .line 20
    add-int/lit8 v15, v3, -0x1

    .line 21
    .line 22
    const-wide/16 v3, 0x0

    .line 23
    .line 24
    cmp-long v3, v11, v3

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, v15}, Ls0/i;->y(I)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v3, v4

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :goto_0
    move v3, v14

    .line 41
    :goto_1
    new-instance v17, Lr0/t;

    .line 42
    .line 43
    move v5, v4

    .line 44
    iget-object v4, v1, Ls0/f;->l:LZ/k;

    .line 45
    .line 46
    iget-object v6, v1, Ls0/f;->s:LZ/y;

    .line 47
    .line 48
    move v7, v5

    .line 49
    iget-object v5, v6, LZ/y;->m:Landroid/net/Uri;

    .line 50
    .line 51
    iget-object v6, v6, LZ/y;->n:Ljava/util/Map;

    .line 52
    .line 53
    move-wide/from16 v9, p4

    .line 54
    .line 55
    move/from16 v16, v2

    .line 56
    .line 57
    move v14, v3

    .line 58
    move v2, v7

    .line 59
    move-object/from16 v3, v17

    .line 60
    .line 61
    move-wide/from16 v7, p2

    .line 62
    .line 63
    invoke-direct/range {v3 .. v12}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 64
    .line 65
    .line 66
    iget-wide v3, v1, Ls0/f;->q:J

    .line 67
    .line 68
    invoke-static {v3, v4}, LX/G;->Z(J)J

    .line 69
    .line 70
    .line 71
    iget-wide v3, v1, Ls0/f;->r:J

    .line 72
    .line 73
    invoke-static {v3, v4}, LX/G;->Z(J)J

    .line 74
    .line 75
    .line 76
    new-instance v3, LD/b;

    .line 77
    .line 78
    const/16 v4, 0x8

    .line 79
    .line 80
    move-object/from16 v5, p6

    .line 81
    .line 82
    move/from16 v6, p7

    .line 83
    .line 84
    invoke-direct {v3, v6, v4, v5}, LD/b;-><init>(IILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iget-object v4, v0, Ls0/i;->o:Ls0/j;

    .line 88
    .line 89
    iget-object v6, v0, Ls0/i;->r:Ln0/K;

    .line 90
    .line 91
    invoke-interface {v4, v1, v14, v3, v6}, Ls0/j;->e(Ls0/f;ZLD/b;Ln0/K;)Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    const/4 v7, 0x0

    .line 96
    if-eqz v4, :cond_5

    .line 97
    .line 98
    if-eqz v14, :cond_4

    .line 99
    .line 100
    if-eqz v16, :cond_3

    .line 101
    .line 102
    invoke-virtual {v0, v15}, Ls0/i;->p(I)Ls0/a;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    if-ne v4, v1, :cond_2

    .line 107
    .line 108
    const/4 v14, 0x1

    .line 109
    goto :goto_2

    .line 110
    :cond_2
    move v14, v2

    .line 111
    :goto_2
    invoke-static {v14}, La/a;->u(Z)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    if-eqz v4, :cond_3

    .line 119
    .line 120
    iget-wide v8, v0, Ls0/i;->D:J

    .line 121
    .line 122
    iput-wide v8, v0, Ls0/i;->C:J

    .line 123
    .line 124
    :cond_3
    sget-object v4, Lv0/n;->o:Lh1/e;

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_4
    const-string v4, "ChunkSampleStream"

    .line 128
    .line 129
    const-string v8, "Ignoring attempt to cancel non-cancelable load."

    .line 130
    .line 131
    invoke-static {v4, v8}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    :cond_5
    move-object v4, v7

    .line 135
    :goto_3
    if-nez v4, :cond_7

    .line 136
    .line 137
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    invoke-static {v3}, Ln0/K;->k(LD/b;)J

    .line 141
    .line 142
    .line 143
    move-result-wide v3

    .line 144
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    cmp-long v8, v3, v8

    .line 150
    .line 151
    if-eqz v8, :cond_6

    .line 152
    .line 153
    new-instance v8, Lh1/e;

    .line 154
    .line 155
    const/4 v9, 0x0

    .line 156
    invoke-direct {v8, v2, v3, v4, v9}, Lh1/e;-><init>(IJZ)V

    .line 157
    .line 158
    .line 159
    move-object v4, v8

    .line 160
    goto :goto_4

    .line 161
    :cond_6
    sget-object v2, Lv0/n;->p:Lh1/e;

    .line 162
    .line 163
    move-object v4, v2

    .line 164
    :cond_7
    :goto_4
    invoke-virtual {v4}, Lh1/e;->a()Z

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    xor-int/lit8 v28, v2, 0x1

    .line 169
    .line 170
    iget v3, v1, Ls0/f;->m:I

    .line 171
    .line 172
    iget-object v8, v1, Ls0/f;->n:LU/p;

    .line 173
    .line 174
    iget v9, v1, Ls0/f;->o:I

    .line 175
    .line 176
    iget-object v10, v1, Ls0/f;->p:Ljava/lang/Object;

    .line 177
    .line 178
    iget-wide v11, v1, Ls0/f;->q:J

    .line 179
    .line 180
    iget-wide v13, v1, Ls0/f;->r:J

    .line 181
    .line 182
    iget-object v1, v0, Ls0/i;->q:Lg0/e;

    .line 183
    .line 184
    iget v15, v0, Ls0/i;->k:I

    .line 185
    .line 186
    move-object/from16 v16, v1

    .line 187
    .line 188
    move/from16 v18, v3

    .line 189
    .line 190
    move-object/from16 v27, v5

    .line 191
    .line 192
    move-object/from16 v20, v8

    .line 193
    .line 194
    move/from16 v21, v9

    .line 195
    .line 196
    move-object/from16 v22, v10

    .line 197
    .line 198
    move-wide/from16 v23, v11

    .line 199
    .line 200
    move-wide/from16 v25, v13

    .line 201
    .line 202
    move/from16 v19, v15

    .line 203
    .line 204
    invoke-virtual/range {v16 .. v28}, Lg0/e;->f(Lr0/t;IILU/p;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 205
    .line 206
    .line 207
    if-nez v2, :cond_8

    .line 208
    .line 209
    iput-object v7, v0, Ls0/i;->z:Ls0/f;

    .line 210
    .line 211
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    .line 213
    .line 214
    iget-object v1, v0, Ls0/i;->p:Ljava/lang/Object;

    .line 215
    .line 216
    invoke-interface {v1, v0}, Lr0/d0;->p(Lr0/e0;)V

    .line 217
    .line 218
    .line 219
    :cond_8
    return-object v4
.end method

.method public final e(Lv0/k;JJI)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Ls0/f;

    .line 6
    .line 7
    if-nez p6, :cond_0

    .line 8
    .line 9
    new-instance v2, Lr0/t;

    .line 10
    .line 11
    iget-wide v3, v1, Ls0/f;->k:J

    .line 12
    .line 13
    iget-object v3, v1, Ls0/f;->l:LZ/k;

    .line 14
    .line 15
    move-wide/from16 v8, p2

    .line 16
    .line 17
    invoke-direct {v2, v3, v8, v9}, Lr0/t;-><init>(LZ/k;J)V

    .line 18
    .line 19
    .line 20
    move-object v6, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-wide/from16 v8, p2

    .line 23
    .line 24
    new-instance v4, Lr0/t;

    .line 25
    .line 26
    iget-wide v2, v1, Ls0/f;->k:J

    .line 27
    .line 28
    iget-object v5, v1, Ls0/f;->l:LZ/k;

    .line 29
    .line 30
    iget-object v2, v1, Ls0/f;->s:LZ/y;

    .line 31
    .line 32
    iget-object v6, v2, LZ/y;->m:Landroid/net/Uri;

    .line 33
    .line 34
    iget-object v7, v2, LZ/y;->n:Ljava/util/Map;

    .line 35
    .line 36
    iget-wide v12, v2, LZ/y;->l:J

    .line 37
    .line 38
    move-wide/from16 v10, p4

    .line 39
    .line 40
    invoke-direct/range {v4 .. v13}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 41
    .line 42
    .line 43
    move-object v6, v4

    .line 44
    :goto_0
    iget v7, v1, Ls0/f;->m:I

    .line 45
    .line 46
    iget-object v9, v1, Ls0/f;->n:LU/p;

    .line 47
    .line 48
    iget v10, v1, Ls0/f;->o:I

    .line 49
    .line 50
    iget-object v11, v1, Ls0/f;->p:Ljava/lang/Object;

    .line 51
    .line 52
    iget-wide v12, v1, Ls0/f;->q:J

    .line 53
    .line 54
    iget-wide v14, v1, Ls0/f;->r:J

    .line 55
    .line 56
    iget-object v5, v0, Ls0/i;->q:Lg0/e;

    .line 57
    .line 58
    iget v8, v0, Ls0/i;->k:I

    .line 59
    .line 60
    move/from16 v16, p6

    .line 61
    .line 62
    invoke-virtual/range {v5 .. v16}, Lg0/e;->h(Lr0/t;IILU/p;ILjava/lang/Object;JJI)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final f(LT2/d;La0/f;I)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Ls0/i;->z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Ls0/i;->F:Ls0/a;

    .line 9
    .line 10
    iget-object v1, p0, Ls0/i;->w:Lr0/b0;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v2}, Ls0/a;->c(I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {v1}, Lr0/b0;->t()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-gt v0, v2, :cond_1

    .line 24
    .line 25
    :goto_0
    const/4 p1, -0x3

    .line 26
    return p1

    .line 27
    :cond_1
    invoke-virtual {p0}, Ls0/i;->A()V

    .line 28
    .line 29
    .line 30
    iget-boolean v0, p0, Ls0/i;->I:Z

    .line 31
    .line 32
    invoke-virtual {v1, p1, p2, p3, v0}, Lr0/b0;->C(LT2/d;La0/f;IZ)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    return p1
.end method

.method public final g(Lv0/k;JJZ)V
    .locals 12

    .line 1
    check-cast p1, Ls0/f;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Ls0/i;->z:Ls0/f;

    .line 5
    .line 6
    iput-object v0, p0, Ls0/i;->F:Ls0/a;

    .line 7
    .line 8
    new-instance v1, Lr0/t;

    .line 9
    .line 10
    iget-wide v2, p1, Ls0/f;->k:J

    .line 11
    .line 12
    iget-object v2, p1, Ls0/f;->l:LZ/k;

    .line 13
    .line 14
    iget-object v0, p1, Ls0/f;->s:LZ/y;

    .line 15
    .line 16
    iget-object v3, v0, LZ/y;->m:Landroid/net/Uri;

    .line 17
    .line 18
    iget-object v4, v0, LZ/y;->n:Ljava/util/Map;

    .line 19
    .line 20
    iget-wide v9, v0, LZ/y;->l:J

    .line 21
    .line 22
    move-wide v5, p2

    .line 23
    move-wide/from16 v7, p4

    .line 24
    .line 25
    invoke-direct/range {v1 .. v10}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Ls0/i;->r:Ln0/K;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget v3, p1, Ls0/f;->m:I

    .line 34
    .line 35
    iget-object v5, p1, Ls0/f;->n:LU/p;

    .line 36
    .line 37
    iget v6, p1, Ls0/f;->o:I

    .line 38
    .line 39
    iget-object v7, p1, Ls0/f;->p:Ljava/lang/Object;

    .line 40
    .line 41
    iget-wide v8, p1, Ls0/f;->q:J

    .line 42
    .line 43
    iget-wide v10, p1, Ls0/f;->r:J

    .line 44
    .line 45
    move-object v2, v1

    .line 46
    iget-object v1, p0, Ls0/i;->q:Lg0/e;

    .line 47
    .line 48
    iget v4, p0, Ls0/i;->k:I

    .line 49
    .line 50
    invoke-virtual/range {v1 .. v11}, Lg0/e;->c(Lr0/t;IILU/p;ILjava/lang/Object;JJ)V

    .line 51
    .line 52
    .line 53
    if-nez p6, :cond_2

    .line 54
    .line 55
    invoke-virtual {p0}, Ls0/i;->z()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 60
    .line 61
    iget-object p1, p0, Ls0/i;->w:Lr0/b0;

    .line 62
    .line 63
    const/4 v0, 0x0

    .line 64
    invoke-virtual {p1, v0}, Lr0/b0;->E(Z)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Ls0/i;->x:[Lr0/b0;

    .line 68
    .line 69
    array-length v1, p1

    .line 70
    move v2, v0

    .line 71
    :goto_0
    if-ge v2, v1, :cond_1

    .line 72
    .line 73
    aget-object v3, p1, v2

    .line 74
    .line 75
    invoke-virtual {v3, v0}, Lr0/b0;->E(Z)V

    .line 76
    .line 77
    .line 78
    add-int/lit8 v2, v2, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    instance-of p1, p1, Ls0/a;

    .line 82
    .line 83
    if-eqz p1, :cond_1

    .line 84
    .line 85
    iget-object p1, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    add-int/lit8 v0, v0, -0x1

    .line 92
    .line 93
    invoke-virtual {p0, v0}, Ls0/i;->p(I)Ls0/a;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_1

    .line 101
    .line 102
    iget-wide v0, p0, Ls0/i;->D:J

    .line 103
    .line 104
    iput-wide v0, p0, Ls0/i;->C:J

    .line 105
    .line 106
    :cond_1
    iget-object p1, p0, Ls0/i;->p:Ljava/lang/Object;

    .line 107
    .line 108
    invoke-interface {p1, p0}, Lr0/d0;->p(Lr0/e0;)V

    .line 109
    .line 110
    .line 111
    :cond_2
    return-void
.end method

.method public final h()V
    .locals 4

    .line 1
    iget-object v0, p0, Ls0/i;->w:Lr0/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/b0;->D()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls0/i;->x:[Lr0/b0;

    .line 7
    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    .line 12
    aget-object v3, v0, v2

    .line 13
    .line 14
    invoke-virtual {v3}, Lr0/b0;->D()V

    .line 15
    .line 16
    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Ls0/i;->o:Ls0/j;

    .line 21
    .line 22
    invoke-interface {v0}, Ls0/j;->release()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Ls0/i;->B:Ls0/h;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    check-cast v0, Le0/b;

    .line 30
    .line 31
    monitor-enter v0

    .line 32
    :try_start_0
    iget-object v1, v0, Le0/b;->x:Ljava/util/IdentityHashMap;

    .line 33
    .line 34
    invoke-virtual {v1, p0}, Ljava/util/IdentityHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Le0/o;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-object v1, v1, Le0/o;->a:Lr0/b0;

    .line 43
    .line 44
    invoke-virtual {v1}, Lr0/b0;->D()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    :cond_1
    monitor-exit v0

    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception v1

    .line 50
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw v1

    .line 52
    :cond_2
    return-void
.end method

.method public final i()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Ls0/i;->z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-wide v0, p0, Ls0/i;->C:J

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-boolean v0, p0, Ls0/i;->I:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const-wide/high16 v0, -0x8000000000000000L

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_1
    invoke-virtual {p0}, Ls0/i;->u()Ls0/a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-wide v0, v0, Ls0/f;->r:J

    .line 22
    .line 23
    return-wide v0
.end method

.method public final k()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Ls0/i;->z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Ls0/i;->w:Lr0/b0;

    .line 8
    .line 9
    iget-boolean v1, p0, Ls0/i;->I:Z

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lr0/b0;->x(Z)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final o(J)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Ls0/i;->z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-boolean v0, p0, Ls0/i;->I:Z

    .line 10
    .line 11
    iget-object v2, p0, Ls0/i;->w:Lr0/b0;

    .line 12
    .line 13
    invoke-virtual {v2, p1, p2, v0}, Lr0/b0;->v(JZ)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget-object p2, p0, Ls0/i;->F:Ls0/a;

    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p2, v1}, Ls0/a;->c(I)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    invoke-virtual {v2}, Lr0/b0;->t()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    sub-int/2addr p2, v0

    .line 30
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    :cond_1
    invoke-virtual {v2, p1}, Lr0/b0;->H(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Ls0/i;->A()V

    .line 38
    .line 39
    .line 40
    return p1
.end method

.method public final p(I)Ls0/a;
    .locals 3

    .line 1
    iget-object v0, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ls0/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v0, p1, v2}, LX/G;->R(Ljava/util/ArrayList;II)V

    .line 14
    .line 15
    .line 16
    iget p1, p0, Ls0/i;->E:I

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput p1, p0, Ls0/i;->E:I

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-virtual {v1, p1}, Ls0/a;->c(I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v2, p0, Ls0/i;->w:Lr0/b0;

    .line 34
    .line 35
    invoke-virtual {v2, v0}, Lr0/b0;->n(I)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-object v0, p0, Ls0/i;->x:[Lr0/b0;

    .line 39
    .line 40
    array-length v2, v0

    .line 41
    if-ge p1, v2, :cond_0

    .line 42
    .line 43
    aget-object v0, v0, p1

    .line 44
    .line 45
    add-int/lit8 p1, p1, 0x1

    .line 46
    .line 47
    invoke-virtual {v1, p1}, Ls0/a;->c(I)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {v0, v2}, Lr0/b0;->n(I)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    return-object v1
.end method

.method public final q()J
    .locals 5

    .line 1
    iget-boolean v0, p0, Ls0/i;->I:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-wide/high16 v0, -0x8000000000000000L

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    invoke-virtual {p0}, Ls0/i;->z()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-wide v0, p0, Ls0/i;->C:J

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_1
    iget-wide v0, p0, Ls0/i;->D:J

    .line 18
    .line 19
    invoke-virtual {p0}, Ls0/i;->u()Ls0/a;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Ls0/m;->b()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object v2, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v4, 0x1

    .line 37
    if-le v3, v4, :cond_3

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    add-int/lit8 v3, v3, -0x2

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Ls0/a;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    const/4 v2, 0x0

    .line 53
    :goto_0
    if-eqz v2, :cond_4

    .line 54
    .line 55
    iget-wide v2, v2, Ls0/f;->r:J

    .line 56
    .line 57
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    :cond_4
    iget-object v2, p0, Ls0/i;->w:Lr0/b0;

    .line 62
    .line 63
    invoke-virtual {v2}, Lr0/b0;->q()J

    .line 64
    .line 65
    .line 66
    move-result-wide v2

    .line 67
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 68
    .line 69
    .line 70
    move-result-wide v0

    .line 71
    return-wide v0
.end method

.method public final s(Lb0/P;)Z
    .locals 13

    .line 1
    iget-boolean v0, p0, Ls0/i;->I:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_a

    .line 5
    .line 6
    iget-object v0, p0, Ls0/i;->s:Lv0/n;

    .line 7
    .line 8
    invoke-virtual {v0}, Lv0/n;->d()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_a

    .line 13
    .line 14
    invoke-virtual {v0}, Lv0/n;->c()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    goto/16 :goto_5

    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Ls0/i;->z()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 29
    .line 30
    iget-wide v4, p0, Ls0/i;->C:J

    .line 31
    .line 32
    :goto_0
    move-object v10, v3

    .line 33
    move-wide v8, v4

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {p0}, Ls0/i;->u()Ls0/a;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    iget-wide v4, v3, Ls0/f;->r:J

    .line 40
    .line 41
    iget-object v3, p0, Ls0/i;->v:Ljava/util/List;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :goto_1
    iget-object v6, p0, Ls0/i;->o:Ls0/j;

    .line 45
    .line 46
    iget-object v11, p0, Ls0/i;->t:LU/m;

    .line 47
    .line 48
    move-object v7, p1

    .line 49
    invoke-interface/range {v6 .. v11}, Ls0/j;->f(Lb0/P;JLjava/util/List;LU/m;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Ls0/i;->t:LU/m;

    .line 53
    .line 54
    iget-boolean v3, p1, LU/m;->a:Z

    .line 55
    .line 56
    iget-object v4, p1, LU/m;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v4, Ls0/f;

    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    iput-object v5, p1, LU/m;->b:Ljava/lang/Object;

    .line 62
    .line 63
    iput-boolean v1, p1, LU/m;->a:Z

    .line 64
    .line 65
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    if-eqz v3, :cond_2

    .line 72
    .line 73
    iput-wide v5, p0, Ls0/i;->C:J

    .line 74
    .line 75
    iput-boolean p1, p0, Ls0/i;->I:Z

    .line 76
    .line 77
    return p1

    .line 78
    :cond_2
    if-nez v4, :cond_3

    .line 79
    .line 80
    goto/16 :goto_5

    .line 81
    .line 82
    :cond_3
    iput-object v4, p0, Ls0/i;->z:Ls0/f;

    .line 83
    .line 84
    instance-of v3, v4, Ls0/a;

    .line 85
    .line 86
    iget-object v7, p0, Ls0/i;->y:Ln0/n;

    .line 87
    .line 88
    if-eqz v3, :cond_8

    .line 89
    .line 90
    move-object v3, v4

    .line 91
    check-cast v3, Ls0/a;

    .line 92
    .line 93
    if-eqz v2, :cond_6

    .line 94
    .line 95
    iget-wide v8, v3, Ls0/f;->q:J

    .line 96
    .line 97
    iget-wide v10, p0, Ls0/i;->C:J

    .line 98
    .line 99
    cmp-long v2, v8, v10

    .line 100
    .line 101
    if-gez v2, :cond_5

    .line 102
    .line 103
    iget-object v2, p0, Ls0/i;->w:Lr0/b0;

    .line 104
    .line 105
    iput-wide v10, v2, Lr0/b0;->t:J

    .line 106
    .line 107
    iget-object v2, p0, Ls0/i;->x:[Lr0/b0;

    .line 108
    .line 109
    array-length v8, v2

    .line 110
    move v9, v1

    .line 111
    :goto_2
    if-ge v9, v8, :cond_4

    .line 112
    .line 113
    aget-object v10, v2, v9

    .line 114
    .line 115
    iget-wide v11, p0, Ls0/i;->C:J

    .line 116
    .line 117
    iput-wide v11, v10, Lr0/b0;->t:J

    .line 118
    .line 119
    add-int/lit8 v9, v9, 0x1

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_4
    iget-boolean v2, p0, Ls0/i;->G:Z

    .line 123
    .line 124
    if-eqz v2, :cond_5

    .line 125
    .line 126
    iget-object v2, v3, Ls0/f;->n:LU/p;

    .line 127
    .line 128
    iget-object v8, v2, LU/p;->n:Ljava/lang/String;

    .line 129
    .line 130
    iget-object v2, v2, LU/p;->k:Ljava/lang/String;

    .line 131
    .line 132
    invoke-static {v8, v2}, LU/G;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    xor-int/2addr v2, p1

    .line 137
    iput-boolean v2, p0, Ls0/i;->H:Z

    .line 138
    .line 139
    :cond_5
    iput-boolean v1, p0, Ls0/i;->G:Z

    .line 140
    .line 141
    iput-wide v5, p0, Ls0/i;->C:J

    .line 142
    .line 143
    :cond_6
    iput-object v7, v3, Ls0/a;->w:Ln0/n;

    .line 144
    .line 145
    iget-object v2, v7, Ln0/n;->l:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v2, [Lr0/b0;

    .line 148
    .line 149
    array-length v5, v2

    .line 150
    new-array v5, v5, [I

    .line 151
    .line 152
    :goto_3
    array-length v6, v2

    .line 153
    if-ge v1, v6, :cond_7

    .line 154
    .line 155
    aget-object v6, v2, v1

    .line 156
    .line 157
    iget v7, v6, Lr0/b0;->q:I

    .line 158
    .line 159
    iget v6, v6, Lr0/b0;->p:I

    .line 160
    .line 161
    add-int/2addr v7, v6

    .line 162
    aput v7, v5, v1

    .line 163
    .line 164
    add-int/lit8 v1, v1, 0x1

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_7
    iput-object v5, v3, Ls0/a;->x:[I

    .line 168
    .line 169
    iget-object v1, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 170
    .line 171
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_8
    instance-of v1, v4, Ls0/l;

    .line 176
    .line 177
    if-eqz v1, :cond_9

    .line 178
    .line 179
    move-object v1, v4

    .line 180
    check-cast v1, Ls0/l;

    .line 181
    .line 182
    iput-object v7, v1, Ls0/l;->u:Ln0/n;

    .line 183
    .line 184
    :cond_9
    :goto_4
    iget-object v1, p0, Ls0/i;->r:Ln0/K;

    .line 185
    .line 186
    iget v2, v4, Ls0/f;->m:I

    .line 187
    .line 188
    invoke-virtual {v1, v2}, Ln0/K;->j(I)I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    invoke-virtual {v0, v4, p0, v1}, Lv0/n;->f(Lv0/k;Lv0/i;I)V

    .line 193
    .line 194
    .line 195
    return p1

    .line 196
    :cond_a
    :goto_5
    return v1
.end method

.method public final u()Ls0/a;
    .locals 2

    .line 1
    iget-object v0, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ls0/a;

    .line 14
    .line 15
    return-object v0
.end method

.method public final v(J)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Ls0/i;->z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    iget-object v0, p0, Ls0/i;->w:Lr0/b0;

    .line 9
    .line 10
    iget v1, v0, Lr0/b0;->q:I

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {v0, p1, p2, v2}, Lr0/b0;->j(JZ)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Ls0/i;->w:Lr0/b0;

    .line 17
    .line 18
    iget p2, p1, Lr0/b0;->q:I

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    if-le p2, v1, :cond_2

    .line 22
    .line 23
    monitor-enter p1

    .line 24
    :try_start_0
    iget v1, p1, Lr0/b0;->p:I

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    const-wide/high16 v1, -0x8000000000000000L

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v1, p1, Lr0/b0;->n:[J

    .line 32
    .line 33
    iget v2, p1, Lr0/b0;->r:I

    .line 34
    .line 35
    aget-wide v2, v1, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    move-wide v1, v2

    .line 38
    :goto_0
    monitor-exit p1

    .line 39
    move p1, v0

    .line 40
    :goto_1
    iget-object v3, p0, Ls0/i;->x:[Lr0/b0;

    .line 41
    .line 42
    array-length v4, v3

    .line 43
    if-ge p1, v4, :cond_2

    .line 44
    .line 45
    aget-object v3, v3, p1

    .line 46
    .line 47
    iget-object v4, p0, Ls0/i;->n:[Z

    .line 48
    .line 49
    aget-boolean v4, v4, p1

    .line 50
    .line 51
    invoke-virtual {v3, v1, v2, v4}, Lr0/b0;->j(JZ)V

    .line 52
    .line 53
    .line 54
    add-int/lit8 p1, p1, 0x1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :catchall_0
    move-exception p2

    .line 58
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 59
    throw p2

    .line 60
    :cond_2
    invoke-virtual {p0, p2, v0}, Ls0/i;->B(II)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iget p2, p0, Ls0/i;->E:I

    .line 65
    .line 66
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-lez p1, :cond_3

    .line 71
    .line 72
    iget-object p2, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-static {p2, v0, p1}, LX/G;->R(Ljava/util/ArrayList;II)V

    .line 75
    .line 76
    .line 77
    iget p2, p0, Ls0/i;->E:I

    .line 78
    .line 79
    sub-int/2addr p2, p1

    .line 80
    iput p2, p0, Ls0/i;->E:I

    .line 81
    .line 82
    :cond_3
    :goto_2
    return-void
.end method

.method public final w(Lv0/k;JJ)V
    .locals 12

    .line 1
    check-cast p1, Ls0/f;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Ls0/i;->z:Ls0/f;

    .line 5
    .line 6
    iget-object v0, p0, Ls0/i;->o:Ls0/j;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ls0/j;->d(Ls0/f;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lr0/t;

    .line 12
    .line 13
    iget-wide v2, p1, Ls0/f;->k:J

    .line 14
    .line 15
    iget-object v2, p1, Ls0/f;->l:LZ/k;

    .line 16
    .line 17
    iget-object v0, p1, Ls0/f;->s:LZ/y;

    .line 18
    .line 19
    iget-object v3, v0, LZ/y;->m:Landroid/net/Uri;

    .line 20
    .line 21
    iget-object v4, v0, LZ/y;->n:Ljava/util/Map;

    .line 22
    .line 23
    iget-wide v9, v0, LZ/y;->l:J

    .line 24
    .line 25
    move-wide v5, p2

    .line 26
    move-wide/from16 v7, p4

    .line 27
    .line 28
    invoke-direct/range {v1 .. v10}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Ls0/i;->r:Ln0/K;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    iget v3, p1, Ls0/f;->m:I

    .line 37
    .line 38
    iget-object v5, p1, Ls0/f;->n:LU/p;

    .line 39
    .line 40
    iget v6, p1, Ls0/f;->o:I

    .line 41
    .line 42
    iget-object v7, p1, Ls0/f;->p:Ljava/lang/Object;

    .line 43
    .line 44
    iget-wide v8, p1, Ls0/f;->q:J

    .line 45
    .line 46
    iget-wide v10, p1, Ls0/f;->r:J

    .line 47
    .line 48
    move-object v2, v1

    .line 49
    iget-object v1, p0, Ls0/i;->q:Lg0/e;

    .line 50
    .line 51
    iget v4, p0, Ls0/i;->k:I

    .line 52
    .line 53
    invoke-virtual/range {v1 .. v11}, Lg0/e;->e(Lr0/t;IILU/p;ILjava/lang/Object;JJ)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Ls0/i;->p:Ljava/lang/Object;

    .line 57
    .line 58
    invoke-interface {p1, p0}, Lr0/d0;->p(Lr0/e0;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final x(J)V
    .locals 11

    .line 1
    iget-object v0, p0, Ls0/i;->s:Lv0/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv0/n;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_7

    .line 8
    .line 9
    invoke-virtual {p0}, Ls0/i;->z()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_2

    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0}, Lv0/n;->d()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Ls0/i;->v:Ljava/util/List;

    .line 22
    .line 23
    iget-object v3, p0, Ls0/i;->o:Ls0/j;

    .line 24
    .line 25
    iget-object v4, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    iget-object v1, p0, Ls0/i;->z:Ls0/f;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    instance-of v5, v1, Ls0/a;

    .line 35
    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    add-int/lit8 v4, v4, -0x1

    .line 43
    .line 44
    invoke-virtual {p0, v4}, Ls0/i;->y(I)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_1
    invoke-interface {v3, p1, p2, v1, v2}, Ls0/j;->c(JLs0/f;Ljava/util/List;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_7

    .line 56
    .line 57
    invoke-virtual {v0}, Lv0/n;->b()V

    .line 58
    .line 59
    .line 60
    if-eqz v5, :cond_7

    .line 61
    .line 62
    check-cast v1, Ls0/a;

    .line 63
    .line 64
    iput-object v1, p0, Ls0/i;->F:Ls0/a;

    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    invoke-interface {v3, v2, p1, p2}, Ls0/j;->g(Ljava/util/List;J)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    if-ge p1, p2, :cond_7

    .line 76
    .line 77
    invoke-virtual {v0}, Lv0/n;->d()Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    xor-int/lit8 p2, p2, 0x1

    .line 82
    .line 83
    invoke-static {p2}, La/a;->u(Z)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    :goto_0
    const/4 v0, -0x1

    .line 91
    if-ge p1, p2, :cond_4

    .line 92
    .line 93
    invoke-virtual {p0, p1}, Ls0/i;->y(I)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_3

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    add-int/lit8 p1, p1, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_4
    move p1, v0

    .line 104
    :goto_1
    if-ne p1, v0, :cond_5

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_5
    invoke-virtual {p0}, Ls0/i;->u()Ls0/a;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    iget-wide v9, p2, Ls0/f;->r:J

    .line 112
    .line 113
    invoke-virtual {p0, p1}, Ls0/i;->p(I)Ls0/a;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    if-eqz p2, :cond_6

    .line 122
    .line 123
    iget-wide v0, p0, Ls0/i;->D:J

    .line 124
    .line 125
    iput-wide v0, p0, Ls0/i;->C:J

    .line 126
    .line 127
    :cond_6
    const/4 p2, 0x0

    .line 128
    iput-boolean p2, p0, Ls0/i;->I:Z

    .line 129
    .line 130
    iget v6, p0, Ls0/i;->k:I

    .line 131
    .line 132
    iget-wide v7, p1, Ls0/f;->q:J

    .line 133
    .line 134
    iget-object v5, p0, Ls0/i;->q:Lg0/e;

    .line 135
    .line 136
    invoke-virtual/range {v5 .. v10}, Lg0/e;->i(IJJ)V

    .line 137
    .line 138
    .line 139
    :cond_7
    :goto_2
    return-void
.end method

.method public final y(I)Z
    .locals 5

    .line 1
    iget-object v0, p0, Ls0/i;->u:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ls0/a;

    .line 8
    .line 9
    iget-object v0, p0, Ls0/i;->w:Lr0/b0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lr0/b0;->t()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p1, v1}, Ls0/a;->c(I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x1

    .line 21
    if-le v0, v2, :cond_0

    .line 22
    .line 23
    return v3

    .line 24
    :cond_0
    move v0, v1

    .line 25
    :cond_1
    iget-object v2, p0, Ls0/i;->x:[Lr0/b0;

    .line 26
    .line 27
    array-length v4, v2

    .line 28
    if-ge v0, v4, :cond_2

    .line 29
    .line 30
    aget-object v2, v2, v0

    .line 31
    .line 32
    invoke-virtual {v2}, Lr0/b0;->t()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    add-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Ls0/a;->c(I)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-le v2, v4, :cond_1

    .line 43
    .line 44
    return v3

    .line 45
    :cond_2
    return v1
.end method

.method public final z()Z
    .locals 4

    .line 1
    iget-wide v0, p0, Ls0/i;->C:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v0, v0, v2

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method
