.class public final LT0/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/o;


# static fields
.field public static final P:[B

.field public static final Q:LU/p;


# instance fields
.field public A:J

.field public B:J

.field public C:J

.field public D:LT0/n;

.field public E:I

.field public F:I

.field public G:I

.field public H:Z

.field public I:Z

.field public J:Lz0/q;

.field public K:[Lz0/F;

.field public L:[Lz0/F;

.field public M:Z

.field public N:Z

.field public O:J

.field public final a:LW0/j;

.field public final b:I

.field public final c:LT0/x;

.field public final d:Ljava/util/List;

.field public final e:Landroid/util/SparseArray;

.field public final f:LX/s;

.field public final g:LX/s;

.field public final h:LX/s;

.field public final i:[B

.field public final j:LX/s;

.field public final k:LX/E;

.field public final l:LT2/d;

.field public final m:LX/s;

.field public final n:Ljava/util/ArrayDeque;

.field public final o:Ljava/util/ArrayDeque;

.field public final p:LX/c;

.field public final q:Lz0/F;

.field public final r:Lp/b;

.field public s:Lv2/a0;

.field public t:I

.field public u:I

.field public v:J

.field public w:I

.field public x:LX/s;

.field public y:J

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, LT0/o;->P:[B

    .line 9
    .line 10
    new-instance v0, LU/o;

    .line 11
    .line 12
    invoke-direct {v0}, LU/o;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v1, "application/x-emsg"

    .line 16
    .line 17
    invoke-static {v1}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iput-object v1, v0, LU/o;->m:Ljava/lang/String;

    .line 22
    .line 23
    new-instance v1, LU/p;

    .line 24
    .line 25
    invoke-direct {v1, v0}, LU/p;-><init>(LU/o;)V

    .line 26
    .line 27
    .line 28
    sput-object v1, LT0/o;->Q:LU/p;

    .line 29
    .line 30
    return-void

    .line 31
    :array_0
    .array-data 1
        -0x5et
        0x39t
        0x4ft
        0x52t
        0x5at
        -0x65t
        0x4ft
        0x14t
        -0x5et
        0x44t
        0x6ct
        0x42t
        0x7ct
        0x64t
        -0x73t
        -0xct
    .end array-data
.end method

.method public constructor <init>(LW0/j;ILX/E;LT0/x;Ljava/util/List;Le0/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT0/o;->a:LW0/j;

    .line 5
    .line 6
    iput p2, p0, LT0/o;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LT0/o;->k:LX/E;

    .line 9
    .line 10
    iput-object p4, p0, LT0/o;->c:LT0/x;

    .line 11
    .line 12
    invoke-static {p5}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, LT0/o;->d:Ljava/util/List;

    .line 17
    .line 18
    iput-object p6, p0, LT0/o;->q:Lz0/F;

    .line 19
    .line 20
    new-instance p1, LT2/d;

    .line 21
    .line 22
    const/4 p2, 0x5

    .line 23
    invoke-direct {p1, p2}, LT2/d;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LT0/o;->l:LT2/d;

    .line 27
    .line 28
    new-instance p1, LX/s;

    .line 29
    .line 30
    const/16 p2, 0x10

    .line 31
    .line 32
    invoke-direct {p1, p2}, LX/s;-><init>(I)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, LT0/o;->m:LX/s;

    .line 36
    .line 37
    new-instance p1, LX/s;

    .line 38
    .line 39
    sget-object p3, LY/q;->a:[B

    .line 40
    .line 41
    invoke-direct {p1, p3}, LX/s;-><init>([B)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LT0/o;->f:LX/s;

    .line 45
    .line 46
    new-instance p1, LX/s;

    .line 47
    .line 48
    const/4 p3, 0x6

    .line 49
    invoke-direct {p1, p3}, LX/s;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, LT0/o;->g:LX/s;

    .line 53
    .line 54
    new-instance p1, LX/s;

    .line 55
    .line 56
    invoke-direct {p1}, LX/s;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, LT0/o;->h:LX/s;

    .line 60
    .line 61
    new-array p1, p2, [B

    .line 62
    .line 63
    iput-object p1, p0, LT0/o;->i:[B

    .line 64
    .line 65
    new-instance p2, LX/s;

    .line 66
    .line 67
    invoke-direct {p2, p1}, LX/s;-><init>([B)V

    .line 68
    .line 69
    .line 70
    iput-object p2, p0, LT0/o;->j:LX/s;

    .line 71
    .line 72
    new-instance p1, Ljava/util/ArrayDeque;

    .line 73
    .line 74
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object p1, p0, LT0/o;->n:Ljava/util/ArrayDeque;

    .line 78
    .line 79
    new-instance p1, Ljava/util/ArrayDeque;

    .line 80
    .line 81
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, LT0/o;->o:Ljava/util/ArrayDeque;

    .line 85
    .line 86
    new-instance p1, Landroid/util/SparseArray;

    .line 87
    .line 88
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 89
    .line 90
    .line 91
    iput-object p1, p0, LT0/o;->e:Landroid/util/SparseArray;

    .line 92
    .line 93
    sget-object p1, Lv2/I;->l:Lv2/G;

    .line 94
    .line 95
    sget-object p1, Lv2/a0;->o:Lv2/a0;

    .line 96
    .line 97
    iput-object p1, p0, LT0/o;->s:Lv2/a0;

    .line 98
    .line 99
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    iput-wide p1, p0, LT0/o;->B:J

    .line 105
    .line 106
    iput-wide p1, p0, LT0/o;->A:J

    .line 107
    .line 108
    iput-wide p1, p0, LT0/o;->C:J

    .line 109
    .line 110
    sget-object p1, Lz0/q;->i:Ln0/K;

    .line 111
    .line 112
    iput-object p1, p0, LT0/o;->J:Lz0/q;

    .line 113
    .line 114
    const/4 p1, 0x0

    .line 115
    new-array p2, p1, [Lz0/F;

    .line 116
    .line 117
    iput-object p2, p0, LT0/o;->K:[Lz0/F;

    .line 118
    .line 119
    new-array p1, p1, [Lz0/F;

    .line 120
    .line 121
    iput-object p1, p0, LT0/o;->L:[Lz0/F;

    .line 122
    .line 123
    new-instance p1, LX/c;

    .line 124
    .line 125
    new-instance p2, LT0/l;

    .line 126
    .line 127
    invoke-direct {p2, p0}, LT0/l;-><init>(LT0/o;)V

    .line 128
    .line 129
    .line 130
    invoke-direct {p1, p2}, LX/c;-><init>(LY/v;)V

    .line 131
    .line 132
    .line 133
    iput-object p1, p0, LT0/o;->p:LX/c;

    .line 134
    .line 135
    new-instance p1, Lp/b;

    .line 136
    .line 137
    const/4 p2, 0x1

    .line 138
    invoke-direct {p1, p2}, Lp/b;-><init>(I)V

    .line 139
    .line 140
    .line 141
    iput-object p1, p0, LT0/o;->r:Lp/b;

    .line 142
    .line 143
    const-wide/16 p1, -0x1

    .line 144
    .line 145
    iput-wide p1, p0, LT0/o;->O:J

    .line 146
    .line 147
    return-void
.end method

.method public static g(Ljava/util/List;)LU/l;
    .locals 9

    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    move-object v4, v1

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-ge v3, v0, :cond_4

    .line 10
    .line 11
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    check-cast v5, LY/e;

    .line 16
    .line 17
    iget v6, v5, LY/f;->l:I

    .line 18
    .line 19
    const v7, 0x70737368    # 3.013775E29f

    .line 20
    .line 21
    .line 22
    if-ne v6, v7, :cond_3

    .line 23
    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    new-instance v4, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v5, v5, LY/e;->m:LX/s;

    .line 32
    .line 33
    iget-object v5, v5, LX/s;->a:[B

    .line 34
    .line 35
    invoke-static {v5}, LT0/w;->i([B)LC1/l;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    if-nez v6, :cond_1

    .line 40
    .line 41
    move-object v6, v1

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    iget-object v6, v6, LC1/l;->l:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v6, Ljava/util/UUID;

    .line 46
    .line 47
    :goto_1
    if-nez v6, :cond_2

    .line 48
    .line 49
    const-string v5, "FragmentedMp4Extractor"

    .line 50
    .line 51
    const-string v6, "Skipped pssh atom (failed to extract uuid)"

    .line 52
    .line 53
    invoke-static {v5, v6}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    new-instance v7, LU/k;

    .line 58
    .line 59
    const-string v8, "video/mp4"

    .line 60
    .line 61
    invoke-direct {v7, v6, v1, v8, v5}, LU/k;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    :cond_3
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    if-nez v4, :cond_5

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_5
    new-instance p0, LU/l;

    .line 74
    .line 75
    new-array v0, v2, [LU/k;

    .line 76
    .line 77
    invoke-interface {v4, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, [LU/k;

    .line 82
    .line 83
    invoke-direct {p0, v1, v2, v0}, LU/l;-><init>(Ljava/lang/String;Z[LU/k;)V

    .line 84
    .line 85
    .line 86
    return-object p0
.end method

.method public static h(LX/s;ILT0/z;)V
    .locals 5

    .line 1
    add-int/lit8 p1, p1, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LX/s;->M(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LX/s;->m()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    sget-object v0, LT0/j;->a:[B

    .line 11
    .line 12
    and-int/lit8 v0, p1, 0x1

    .line 13
    .line 14
    if-nez v0, :cond_3

    .line 15
    .line 16
    and-int/lit8 p1, p1, 0x2

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    move p1, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move p1, v0

    .line 25
    :goto_0
    invoke-virtual {p0}, LX/s;->D()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_1

    .line 30
    .line 31
    iget-object p0, p2, LT0/z;->l:[Z

    .line 32
    .line 33
    iget p1, p2, LT0/z;->e:I

    .line 34
    .line 35
    invoke-static {p0, v0, p1, v0}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget v3, p2, LT0/z;->e:I

    .line 40
    .line 41
    iget-object v4, p2, LT0/z;->n:LX/s;

    .line 42
    .line 43
    if-ne v2, v3, :cond_2

    .line 44
    .line 45
    iget-object v3, p2, LT0/z;->l:[Z

    .line 46
    .line 47
    invoke-static {v3, v0, v2, p1}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, LX/s;->a()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-virtual {v4, p1}, LX/s;->J(I)V

    .line 55
    .line 56
    .line 57
    iput-boolean v1, p2, LT0/z;->k:Z

    .line 58
    .line 59
    iput-boolean v1, p2, LT0/z;->o:Z

    .line 60
    .line 61
    iget-object p1, v4, LX/s;->a:[B

    .line 62
    .line 63
    iget v1, v4, LX/s;->c:I

    .line 64
    .line 65
    invoke-virtual {p0, p1, v0, v1}, LX/s;->k([BII)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4, v0}, LX/s;->M(I)V

    .line 69
    .line 70
    .line 71
    iput-boolean v0, p2, LT0/z;->o:Z

    .line 72
    .line 73
    return-void

    .line 74
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string p1, "Senc sample count "

    .line 77
    .line 78
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string p1, " is different from fragment sample count"

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    iget p1, p2, LT0/z;->e:I

    .line 90
    .line 91
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    const/4 p1, 0x0

    .line 99
    invoke-static {p1, p0}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    throw p0

    .line 104
    :cond_3
    const-string p0, "Overriding TrackEncryptionBox parameters is unsupported."

    .line 105
    .line 106
    invoke-static {p0}, LU/H;->c(Ljava/lang/String;)LU/H;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    throw p0
.end method

.method public static i(JLX/s;)Landroid/util/Pair;
    .locals 22

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LX/s;->M(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, LX/s;->m()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, LT0/j;->e(I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x4

    .line 17
    invoke-virtual {v0, v2}, LX/s;->N(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, LX/s;->B()J

    .line 21
    .line 22
    .line 23
    move-result-wide v7

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, LX/s;->B()J

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    invoke-virtual {v0}, LX/s;->B()J

    .line 31
    .line 32
    .line 33
    move-result-wide v5

    .line 34
    :goto_0
    add-long v5, v5, p0

    .line 35
    .line 36
    move-wide v10, v5

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    invoke-virtual {v0}, LX/s;->F()J

    .line 39
    .line 40
    .line 41
    move-result-wide v3

    .line 42
    invoke-virtual {v0}, LX/s;->F()J

    .line 43
    .line 44
    .line 45
    move-result-wide v5

    .line 46
    goto :goto_0

    .line 47
    :goto_1
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 48
    .line 49
    sget-object v9, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 50
    .line 51
    const-wide/32 v5, 0xf4240

    .line 52
    .line 53
    .line 54
    invoke-static/range {v3 .. v9}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 55
    .line 56
    .line 57
    move-result-wide v12

    .line 58
    const/4 v1, 0x2

    .line 59
    invoke-virtual {v0, v1}, LX/s;->N(I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, LX/s;->G()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    new-array v14, v1, [I

    .line 67
    .line 68
    new-array v15, v1, [J

    .line 69
    .line 70
    new-array v5, v1, [J

    .line 71
    .line 72
    new-array v6, v1, [J

    .line 73
    .line 74
    const/4 v9, 0x0

    .line 75
    move-wide/from16 v16, v10

    .line 76
    .line 77
    move-wide/from16 v18, v12

    .line 78
    .line 79
    move v10, v9

    .line 80
    :goto_2
    if-ge v10, v1, :cond_2

    .line 81
    .line 82
    invoke-virtual {v0}, LX/s;->m()I

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    const/high16 v11, -0x80000000

    .line 87
    .line 88
    and-int/2addr v11, v9

    .line 89
    if-nez v11, :cond_1

    .line 90
    .line 91
    invoke-virtual {v0}, LX/s;->B()J

    .line 92
    .line 93
    .line 94
    move-result-wide v20

    .line 95
    const v11, 0x7fffffff

    .line 96
    .line 97
    .line 98
    and-int/2addr v9, v11

    .line 99
    aput v9, v14, v10

    .line 100
    .line 101
    aput-wide v16, v15, v10

    .line 102
    .line 103
    aput-wide v18, v6, v10

    .line 104
    .line 105
    add-long v3, v3, v20

    .line 106
    .line 107
    move-object v9, v5

    .line 108
    move-object v11, v6

    .line 109
    const-wide/32 v5, 0xf4240

    .line 110
    .line 111
    .line 112
    move-object/from16 v18, v9

    .line 113
    .line 114
    sget-object v9, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 115
    .line 116
    move-object v2, v11

    .line 117
    move-object/from16 v11, v18

    .line 118
    .line 119
    invoke-static/range {v3 .. v9}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 120
    .line 121
    .line 122
    move-result-wide v5

    .line 123
    aget-wide v19, v2, v10

    .line 124
    .line 125
    sub-long v19, v5, v19

    .line 126
    .line 127
    aput-wide v19, v11, v10

    .line 128
    .line 129
    const/4 v9, 0x4

    .line 130
    invoke-virtual {v0, v9}, LX/s;->N(I)V

    .line 131
    .line 132
    .line 133
    aget v9, v14, v10

    .line 134
    .line 135
    move/from16 p0, v1

    .line 136
    .line 137
    int-to-long v0, v9

    .line 138
    add-long v16, v16, v0

    .line 139
    .line 140
    add-int/lit8 v10, v10, 0x1

    .line 141
    .line 142
    move/from16 v1, p0

    .line 143
    .line 144
    move-object/from16 v0, p2

    .line 145
    .line 146
    move-wide/from16 v18, v5

    .line 147
    .line 148
    move-object v5, v11

    .line 149
    move-object v6, v2

    .line 150
    const/4 v2, 0x4

    .line 151
    goto :goto_2

    .line 152
    :cond_1
    const-string v0, "Unhandled indirect reference"

    .line 153
    .line 154
    const/4 v1, 0x0

    .line 155
    invoke-static {v1, v0}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    throw v0

    .line 160
    :cond_2
    move-object v11, v5

    .line 161
    move-object v2, v6

    .line 162
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    new-instance v1, Lz0/k;

    .line 167
    .line 168
    invoke-direct {v1, v14, v15, v11, v2}, Lz0/k;-><init>([I[J[J[J)V

    .line 169
    .line 170
    .line 171
    invoke-static {v0, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    return-object v0
.end method


# virtual methods
.method public final a(JJ)V
    .locals 3

    .line 1
    iget-object p1, p0, LT0/o;->e:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    :goto_0
    if-ge v1, p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, LT0/n;

    .line 16
    .line 17
    invoke-virtual {v2}, LT0/n;->e()V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, LT0/o;->o:Ljava/util/ArrayDeque;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    .line 26
    .line 27
    .line 28
    iput v0, p0, LT0/o;->z:I

    .line 29
    .line 30
    iget-object p1, p0, LT0/o;->p:LX/c;

    .line 31
    .line 32
    iget-object p1, p1, LX/c;->e:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, Ljava/util/PriorityQueue;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/util/PriorityQueue;->clear()V

    .line 37
    .line 38
    .line 39
    iput-wide p3, p0, LT0/o;->A:J

    .line 40
    .line 41
    iget-object p1, p0, LT0/o;->n:Ljava/util/ArrayDeque;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, LT0/o;->f()V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final b()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/o;->s:Lv2/a0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c(Lz0/p;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, v0, v1}, LT0/w;->l(Lz0/p;ZZ)Lz0/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v2, Lv2/I;->l:Lv2/G;

    .line 15
    .line 16
    sget-object v2, Lv2/a0;->o:Lv2/a0;

    .line 17
    .line 18
    :goto_0
    iput-object v2, p0, LT0/o;->s:Lv2/a0;

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    return v0

    .line 23
    :cond_1
    return v1
.end method

.method public final d(Lz0/p;LU/s;)I
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    :goto_0
    iget v2, v0, LT0/o;->t:I

    .line 6
    .line 7
    iget-object v5, v0, LT0/o;->n:Ljava/util/ArrayDeque;

    .line 8
    .line 9
    iget-object v7, v0, LT0/o;->p:LX/c;

    .line 10
    .line 11
    iget-object v8, v0, LT0/o;->j:LX/s;

    .line 12
    .line 13
    iget-object v9, v0, LT0/o;->r:Lp/b;

    .line 14
    .line 15
    iget-object v10, v0, LT0/o;->e:Landroid/util/SparseArray;

    .line 16
    .line 17
    const/4 v13, 0x2

    .line 18
    const/4 v15, 0x1

    .line 19
    if-eqz v2, :cond_41

    .line 20
    .line 21
    iget-object v3, v0, LT0/o;->o:Ljava/util/ArrayDeque;

    .line 22
    .line 23
    iget v4, v0, LT0/o;->b:I

    .line 24
    .line 25
    const-string v6, "FragmentedMp4Extractor"

    .line 26
    .line 27
    const/16 v19, 0x0

    .line 28
    .line 29
    iget-object v14, v0, LT0/o;->k:LX/E;

    .line 30
    .line 31
    if-eq v2, v15, :cond_32

    .line 32
    .line 33
    const-wide v16, 0x7fffffffffffffffL

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    if-eq v2, v13, :cond_2d

    .line 39
    .line 40
    iget-object v2, v0, LT0/o;->D:LT0/n;

    .line 41
    .line 42
    if-nez v2, :cond_9

    .line 43
    .line 44
    invoke-virtual {v10}, Landroid/util/SparseArray;->size()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    move/from16 v20, v13

    .line 49
    .line 50
    move/from16 v13, v19

    .line 51
    .line 52
    const/4 v9, 0x0

    .line 53
    :goto_1
    if-ge v13, v2, :cond_4

    .line 54
    .line 55
    invoke-virtual {v10, v13}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v21

    .line 59
    const/16 v22, 0x8

    .line 60
    .line 61
    move-object/from16 v12, v21

    .line 62
    .line 63
    check-cast v12, LT0/n;

    .line 64
    .line 65
    move/from16 v21, v15

    .line 66
    .line 67
    iget-boolean v15, v12, LT0/n;->m:Z

    .line 68
    .line 69
    iget-object v5, v12, LT0/n;->b:LT0/z;

    .line 70
    .line 71
    if-nez v15, :cond_0

    .line 72
    .line 73
    iget v11, v12, LT0/n;->f:I

    .line 74
    .line 75
    move/from16 v25, v2

    .line 76
    .line 77
    iget-object v2, v12, LT0/n;->d:LT0/A;

    .line 78
    .line 79
    iget v2, v2, LT0/A;->b:I

    .line 80
    .line 81
    if-eq v11, v2, :cond_3

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_0
    move/from16 v25, v2

    .line 85
    .line 86
    :goto_2
    if-eqz v15, :cond_1

    .line 87
    .line 88
    iget v2, v12, LT0/n;->h:I

    .line 89
    .line 90
    iget v11, v5, LT0/z;->d:I

    .line 91
    .line 92
    if-ne v2, v11, :cond_1

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_1
    if-nez v15, :cond_2

    .line 96
    .line 97
    iget-object v2, v12, LT0/n;->d:LT0/A;

    .line 98
    .line 99
    iget-object v2, v2, LT0/A;->c:[J

    .line 100
    .line 101
    iget v5, v12, LT0/n;->f:I

    .line 102
    .line 103
    aget-wide v26, v2, v5

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_2
    iget-object v2, v5, LT0/z;->f:[J

    .line 107
    .line 108
    iget v5, v12, LT0/n;->h:I

    .line 109
    .line 110
    aget-wide v26, v2, v5

    .line 111
    .line 112
    :goto_3
    cmp-long v2, v26, v16

    .line 113
    .line 114
    if-gez v2, :cond_3

    .line 115
    .line 116
    move-object v9, v12

    .line 117
    move-wide/from16 v16, v26

    .line 118
    .line 119
    :cond_3
    :goto_4
    add-int/lit8 v13, v13, 0x1

    .line 120
    .line 121
    move/from16 v15, v21

    .line 122
    .line 123
    move/from16 v2, v25

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_4
    move/from16 v21, v15

    .line 127
    .line 128
    const/16 v22, 0x8

    .line 129
    .line 130
    if-nez v9, :cond_6

    .line 131
    .line 132
    iget-wide v2, v0, LT0/o;->y:J

    .line 133
    .line 134
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 135
    .line 136
    .line 137
    move-result-wide v4

    .line 138
    sub-long/2addr v2, v4

    .line 139
    long-to-int v2, v2

    .line 140
    if-ltz v2, :cond_5

    .line 141
    .line 142
    invoke-interface {v1, v2}, Lz0/p;->q(I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0}, LT0/o;->f()V

    .line 146
    .line 147
    .line 148
    goto/16 :goto_0

    .line 149
    .line 150
    :cond_5
    const-string v1, "Offset to end of mdat was negative."

    .line 151
    .line 152
    const/4 v2, 0x0

    .line 153
    invoke-static {v2, v1}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    throw v1

    .line 158
    :cond_6
    iget-boolean v2, v9, LT0/n;->m:Z

    .line 159
    .line 160
    if-nez v2, :cond_7

    .line 161
    .line 162
    iget-object v2, v9, LT0/n;->d:LT0/A;

    .line 163
    .line 164
    iget-object v2, v2, LT0/A;->c:[J

    .line 165
    .line 166
    iget v5, v9, LT0/n;->f:I

    .line 167
    .line 168
    aget-wide v10, v2, v5

    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_7
    iget-object v2, v9, LT0/n;->b:LT0/z;

    .line 172
    .line 173
    iget-object v2, v2, LT0/z;->f:[J

    .line 174
    .line 175
    iget v5, v9, LT0/n;->h:I

    .line 176
    .line 177
    aget-wide v10, v2, v5

    .line 178
    .line 179
    :goto_5
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 180
    .line 181
    .line 182
    move-result-wide v12

    .line 183
    sub-long/2addr v10, v12

    .line 184
    long-to-int v2, v10

    .line 185
    if-gez v2, :cond_8

    .line 186
    .line 187
    const-string v2, "Ignoring negative offset to sample data."

    .line 188
    .line 189
    invoke-static {v6, v2}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    move/from16 v2, v19

    .line 193
    .line 194
    :cond_8
    invoke-interface {v1, v2}, Lz0/p;->q(I)V

    .line 195
    .line 196
    .line 197
    iput-object v9, v0, LT0/o;->D:LT0/n;

    .line 198
    .line 199
    move-object v2, v9

    .line 200
    goto :goto_6

    .line 201
    :cond_9
    move/from16 v20, v13

    .line 202
    .line 203
    move/from16 v21, v15

    .line 204
    .line 205
    const/16 v22, 0x8

    .line 206
    .line 207
    :goto_6
    iget-object v5, v2, LT0/n;->b:LT0/z;

    .line 208
    .line 209
    iget v6, v0, LT0/o;->t:I

    .line 210
    .line 211
    const/4 v9, 0x6

    .line 212
    const-string v10, "video/hevc"

    .line 213
    .line 214
    const-string v11, "video/avc"

    .line 215
    .line 216
    const/4 v12, 0x4

    .line 217
    const/4 v13, 0x3

    .line 218
    if-ne v6, v13, :cond_14

    .line 219
    .line 220
    iget-boolean v6, v2, LT0/n;->m:Z

    .line 221
    .line 222
    if-nez v6, :cond_a

    .line 223
    .line 224
    iget-object v6, v2, LT0/n;->d:LT0/A;

    .line 225
    .line 226
    iget-object v6, v6, LT0/A;->d:[I

    .line 227
    .line 228
    iget v13, v2, LT0/n;->f:I

    .line 229
    .line 230
    aget v6, v6, v13

    .line 231
    .line 232
    goto :goto_7

    .line 233
    :cond_a
    iget-object v6, v5, LT0/z;->h:[I

    .line 234
    .line 235
    iget v13, v2, LT0/n;->f:I

    .line 236
    .line 237
    aget v6, v6, v13

    .line 238
    .line 239
    :goto_7
    iput v6, v0, LT0/o;->E:I

    .line 240
    .line 241
    iget-object v6, v2, LT0/n;->d:LT0/A;

    .line 242
    .line 243
    iget-object v6, v6, LT0/A;->a:LT0/x;

    .line 244
    .line 245
    iget-object v6, v6, LT0/x;->g:LU/p;

    .line 246
    .line 247
    iget-object v13, v6, LU/p;->n:Ljava/lang/String;

    .line 248
    .line 249
    invoke-static {v13, v11}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v13

    .line 253
    if-eqz v13, :cond_c

    .line 254
    .line 255
    and-int/lit8 v4, v4, 0x40

    .line 256
    .line 257
    if-eqz v4, :cond_b

    .line 258
    .line 259
    :goto_8
    move/from16 v4, v21

    .line 260
    .line 261
    goto :goto_9

    .line 262
    :cond_b
    move/from16 v4, v19

    .line 263
    .line 264
    goto :goto_9

    .line 265
    :cond_c
    iget-object v6, v6, LU/p;->n:Ljava/lang/String;

    .line 266
    .line 267
    invoke-static {v6, v10}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v6

    .line 271
    if-eqz v6, :cond_b

    .line 272
    .line 273
    and-int/lit16 v4, v4, 0x80

    .line 274
    .line 275
    if-eqz v4, :cond_b

    .line 276
    .line 277
    goto :goto_8

    .line 278
    :goto_9
    xor-int/lit8 v4, v4, 0x1

    .line 279
    .line 280
    iput-boolean v4, v0, LT0/o;->H:Z

    .line 281
    .line 282
    iget v4, v2, LT0/n;->f:I

    .line 283
    .line 284
    iget v6, v2, LT0/n;->i:I

    .line 285
    .line 286
    if-ge v4, v6, :cond_11

    .line 287
    .line 288
    iget v3, v0, LT0/o;->E:I

    .line 289
    .line 290
    invoke-interface {v1, v3}, Lz0/p;->q(I)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v2}, LT0/n;->b()LT0/y;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    if-nez v1, :cond_d

    .line 298
    .line 299
    goto :goto_a

    .line 300
    :cond_d
    iget-object v3, v5, LT0/z;->n:LX/s;

    .line 301
    .line 302
    iget v1, v1, LT0/y;->d:I

    .line 303
    .line 304
    if-eqz v1, :cond_e

    .line 305
    .line 306
    invoke-virtual {v3, v1}, LX/s;->N(I)V

    .line 307
    .line 308
    .line 309
    :cond_e
    iget v1, v2, LT0/n;->f:I

    .line 310
    .line 311
    iget-boolean v4, v5, LT0/z;->k:Z

    .line 312
    .line 313
    if-eqz v4, :cond_f

    .line 314
    .line 315
    iget-object v4, v5, LT0/z;->l:[Z

    .line 316
    .line 317
    aget-boolean v1, v4, v1

    .line 318
    .line 319
    if-eqz v1, :cond_f

    .line 320
    .line 321
    invoke-virtual {v3}, LX/s;->G()I

    .line 322
    .line 323
    .line 324
    move-result v1

    .line 325
    mul-int/2addr v1, v9

    .line 326
    invoke-virtual {v3, v1}, LX/s;->N(I)V

    .line 327
    .line 328
    .line 329
    :cond_f
    :goto_a
    invoke-virtual {v2}, LT0/n;->c()Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-nez v1, :cond_10

    .line 334
    .line 335
    const/4 v2, 0x0

    .line 336
    iput-object v2, v0, LT0/o;->D:LT0/n;

    .line 337
    .line 338
    :cond_10
    const/4 v13, 0x3

    .line 339
    iput v13, v0, LT0/o;->t:I

    .line 340
    .line 341
    return v19

    .line 342
    :cond_11
    iget-object v4, v2, LT0/n;->d:LT0/A;

    .line 343
    .line 344
    iget-object v4, v4, LT0/A;->a:LT0/x;

    .line 345
    .line 346
    iget v4, v4, LT0/x;->h:I

    .line 347
    .line 348
    move/from16 v6, v21

    .line 349
    .line 350
    if-ne v4, v6, :cond_12

    .line 351
    .line 352
    iget v4, v0, LT0/o;->E:I

    .line 353
    .line 354
    add-int/lit8 v4, v4, -0x8

    .line 355
    .line 356
    iput v4, v0, LT0/o;->E:I

    .line 357
    .line 358
    move/from16 v4, v22

    .line 359
    .line 360
    invoke-interface {v1, v4}, Lz0/p;->q(I)V

    .line 361
    .line 362
    .line 363
    :cond_12
    iget-object v4, v2, LT0/n;->d:LT0/A;

    .line 364
    .line 365
    iget-object v4, v4, LT0/A;->a:LT0/x;

    .line 366
    .line 367
    iget-object v4, v4, LT0/x;->g:LU/p;

    .line 368
    .line 369
    iget-object v4, v4, LU/p;->n:Ljava/lang/String;

    .line 370
    .line 371
    const-string v6, "audio/ac4"

    .line 372
    .line 373
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result v4

    .line 377
    if-eqz v4, :cond_13

    .line 378
    .line 379
    iget v4, v0, LT0/o;->E:I

    .line 380
    .line 381
    const/4 v6, 0x7

    .line 382
    invoke-virtual {v2, v4, v6}, LT0/n;->d(II)I

    .line 383
    .line 384
    .line 385
    move-result v4

    .line 386
    iput v4, v0, LT0/o;->F:I

    .line 387
    .line 388
    iget v4, v0, LT0/o;->E:I

    .line 389
    .line 390
    invoke-static {v4, v8}, Lz0/b;->i(ILX/s;)V

    .line 391
    .line 392
    .line 393
    iget-object v4, v2, LT0/n;->a:Lz0/F;

    .line 394
    .line 395
    invoke-interface {v4, v6, v8}, Lz0/F;->e(ILX/s;)V

    .line 396
    .line 397
    .line 398
    iget v4, v0, LT0/o;->F:I

    .line 399
    .line 400
    add-int/2addr v4, v6

    .line 401
    iput v4, v0, LT0/o;->F:I

    .line 402
    .line 403
    move/from16 v6, v19

    .line 404
    .line 405
    goto :goto_b

    .line 406
    :cond_13
    iget v4, v0, LT0/o;->E:I

    .line 407
    .line 408
    move/from16 v6, v19

    .line 409
    .line 410
    invoke-virtual {v2, v4, v6}, LT0/n;->d(II)I

    .line 411
    .line 412
    .line 413
    move-result v4

    .line 414
    iput v4, v0, LT0/o;->F:I

    .line 415
    .line 416
    :goto_b
    iget v4, v0, LT0/o;->E:I

    .line 417
    .line 418
    iget v8, v0, LT0/o;->F:I

    .line 419
    .line 420
    add-int/2addr v4, v8

    .line 421
    iput v4, v0, LT0/o;->E:I

    .line 422
    .line 423
    iput v12, v0, LT0/o;->t:I

    .line 424
    .line 425
    iput v6, v0, LT0/o;->G:I

    .line 426
    .line 427
    :cond_14
    iget-object v4, v2, LT0/n;->d:LT0/A;

    .line 428
    .line 429
    iget-object v6, v4, LT0/A;->a:LT0/x;

    .line 430
    .line 431
    iget-object v8, v2, LT0/n;->a:Lz0/F;

    .line 432
    .line 433
    iget-boolean v13, v2, LT0/n;->m:Z

    .line 434
    .line 435
    if-nez v13, :cond_15

    .line 436
    .line 437
    iget-object v4, v4, LT0/A;->f:[J

    .line 438
    .line 439
    iget v5, v2, LT0/n;->f:I

    .line 440
    .line 441
    aget-wide v15, v4, v5

    .line 442
    .line 443
    :goto_c
    move-wide v4, v15

    .line 444
    goto :goto_d

    .line 445
    :cond_15
    iget v4, v2, LT0/n;->f:I

    .line 446
    .line 447
    iget-object v5, v5, LT0/z;->i:[J

    .line 448
    .line 449
    aget-wide v15, v5, v4

    .line 450
    .line 451
    goto :goto_c

    .line 452
    :goto_d
    if-eqz v14, :cond_16

    .line 453
    .line 454
    invoke-virtual {v14, v4, v5}, LX/E;->a(J)J

    .line 455
    .line 456
    .line 457
    move-result-wide v4

    .line 458
    :cond_16
    iget v13, v6, LT0/x;->k:I

    .line 459
    .line 460
    iget-object v6, v6, LT0/x;->g:LU/p;

    .line 461
    .line 462
    if-eqz v13, :cond_24

    .line 463
    .line 464
    iget-object v15, v0, LT0/o;->g:LX/s;

    .line 465
    .line 466
    iget-object v9, v15, LX/s;->a:[B

    .line 467
    .line 468
    const/16 v19, 0x0

    .line 469
    .line 470
    aput-byte v19, v9, v19

    .line 471
    .line 472
    const/16 v21, 0x1

    .line 473
    .line 474
    aput-byte v19, v9, v21

    .line 475
    .line 476
    aput-byte v19, v9, v20

    .line 477
    .line 478
    rsub-int/lit8 v12, v13, 0x4

    .line 479
    .line 480
    move-object/from16 v17, v2

    .line 481
    .line 482
    :goto_e
    iget v2, v0, LT0/o;->F:I

    .line 483
    .line 484
    move/from16 v22, v13

    .line 485
    .line 486
    iget v13, v0, LT0/o;->E:I

    .line 487
    .line 488
    if-ge v2, v13, :cond_25

    .line 489
    .line 490
    iget v2, v0, LT0/o;->G:I

    .line 491
    .line 492
    if-nez v2, :cond_1f

    .line 493
    .line 494
    iget-object v2, v0, LT0/o;->L:[Lz0/F;

    .line 495
    .line 496
    array-length v2, v2

    .line 497
    if-gtz v2, :cond_17

    .line 498
    .line 499
    iget-boolean v2, v0, LT0/o;->H:Z

    .line 500
    .line 501
    if-nez v2, :cond_18

    .line 502
    .line 503
    :cond_17
    invoke-static {v6}, LY/q;->e(LU/p;)I

    .line 504
    .line 505
    .line 506
    move-result v2

    .line 507
    add-int v13, v22, v2

    .line 508
    .line 509
    move/from16 v20, v2

    .line 510
    .line 511
    iget v2, v0, LT0/o;->E:I

    .line 512
    .line 513
    move/from16 v25, v2

    .line 514
    .line 515
    iget v2, v0, LT0/o;->F:I

    .line 516
    .line 517
    sub-int v2, v25, v2

    .line 518
    .line 519
    if-gt v13, v2, :cond_18

    .line 520
    .line 521
    move/from16 v2, v20

    .line 522
    .line 523
    goto :goto_f

    .line 524
    :cond_18
    const/4 v2, 0x0

    .line 525
    :goto_f
    add-int v13, v22, v2

    .line 526
    .line 527
    invoke-interface {v1, v9, v12, v13}, Lz0/p;->readFully([BII)V

    .line 528
    .line 529
    .line 530
    const/4 v13, 0x0

    .line 531
    invoke-virtual {v15, v13}, LX/s;->M(I)V

    .line 532
    .line 533
    .line 534
    invoke-virtual {v15}, LX/s;->m()I

    .line 535
    .line 536
    .line 537
    move-result v19

    .line 538
    if-ltz v19, :cond_1e

    .line 539
    .line 540
    sub-int v13, v19, v2

    .line 541
    .line 542
    iput v13, v0, LT0/o;->G:I

    .line 543
    .line 544
    iget-object v13, v0, LT0/o;->f:LX/s;

    .line 545
    .line 546
    move/from16 v25, v12

    .line 547
    .line 548
    const/4 v12, 0x0

    .line 549
    invoke-virtual {v13, v12}, LX/s;->M(I)V

    .line 550
    .line 551
    .line 552
    const/4 v12, 0x4

    .line 553
    invoke-interface {v8, v12, v13}, Lz0/F;->e(ILX/s;)V

    .line 554
    .line 555
    .line 556
    iget v13, v0, LT0/o;->F:I

    .line 557
    .line 558
    add-int/2addr v13, v12

    .line 559
    iput v13, v0, LT0/o;->F:I

    .line 560
    .line 561
    iget v13, v0, LT0/o;->E:I

    .line 562
    .line 563
    add-int v13, v13, v25

    .line 564
    .line 565
    iput v13, v0, LT0/o;->E:I

    .line 566
    .line 567
    iget-object v13, v0, LT0/o;->L:[Lz0/F;

    .line 568
    .line 569
    array-length v13, v13

    .line 570
    if-lez v13, :cond_1b

    .line 571
    .line 572
    if-lez v2, :cond_1b

    .line 573
    .line 574
    aget-byte v13, v9, v12

    .line 575
    .line 576
    invoke-static {v6}, LY/q;->c(LU/p;)Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v12

    .line 580
    invoke-static {v12, v11}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 581
    .line 582
    .line 583
    move-result v20

    .line 584
    if-eqz v20, :cond_19

    .line 585
    .line 586
    move-object/from16 v26, v11

    .line 587
    .line 588
    and-int/lit8 v11, v13, 0x1f

    .line 589
    .line 590
    move/from16 v20, v13

    .line 591
    .line 592
    const/4 v13, 0x6

    .line 593
    if-eq v11, v13, :cond_1a

    .line 594
    .line 595
    goto :goto_10

    .line 596
    :cond_19
    move-object/from16 v26, v11

    .line 597
    .line 598
    move/from16 v20, v13

    .line 599
    .line 600
    const/4 v13, 0x6

    .line 601
    :goto_10
    invoke-static {v12, v10}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 602
    .line 603
    .line 604
    move-result v11

    .line 605
    if-eqz v11, :cond_1c

    .line 606
    .line 607
    and-int/lit8 v11, v20, 0x7e

    .line 608
    .line 609
    const/16 v21, 0x1

    .line 610
    .line 611
    shr-int/lit8 v11, v11, 0x1

    .line 612
    .line 613
    const/16 v12, 0x27

    .line 614
    .line 615
    if-ne v11, v12, :cond_1c

    .line 616
    .line 617
    :cond_1a
    const/4 v11, 0x1

    .line 618
    goto :goto_11

    .line 619
    :cond_1b
    move-object/from16 v26, v11

    .line 620
    .line 621
    const/4 v13, 0x6

    .line 622
    :cond_1c
    const/4 v11, 0x0

    .line 623
    :goto_11
    iput-boolean v11, v0, LT0/o;->I:Z

    .line 624
    .line 625
    invoke-interface {v8, v2, v15}, Lz0/F;->e(ILX/s;)V

    .line 626
    .line 627
    .line 628
    iget v11, v0, LT0/o;->F:I

    .line 629
    .line 630
    add-int/2addr v11, v2

    .line 631
    iput v11, v0, LT0/o;->F:I

    .line 632
    .line 633
    if-lez v2, :cond_1d

    .line 634
    .line 635
    iget-boolean v11, v0, LT0/o;->H:Z

    .line 636
    .line 637
    if-nez v11, :cond_1d

    .line 638
    .line 639
    invoke-static {v9, v2, v6}, LY/q;->d([BILU/p;)Z

    .line 640
    .line 641
    .line 642
    move-result v2

    .line 643
    if-eqz v2, :cond_1d

    .line 644
    .line 645
    const/4 v2, 0x1

    .line 646
    iput-boolean v2, v0, LT0/o;->H:Z

    .line 647
    .line 648
    :cond_1d
    :goto_12
    move/from16 v13, v22

    .line 649
    .line 650
    move/from16 v12, v25

    .line 651
    .line 652
    move-object/from16 v11, v26

    .line 653
    .line 654
    goto/16 :goto_e

    .line 655
    .line 656
    :cond_1e
    const-string v1, "Invalid NAL length"

    .line 657
    .line 658
    const/4 v2, 0x0

    .line 659
    invoke-static {v2, v1}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    .line 660
    .line 661
    .line 662
    move-result-object v1

    .line 663
    throw v1

    .line 664
    :cond_1f
    move-object/from16 v26, v11

    .line 665
    .line 666
    move/from16 v25, v12

    .line 667
    .line 668
    const/4 v13, 0x6

    .line 669
    iget-boolean v11, v0, LT0/o;->I:Z

    .line 670
    .line 671
    if-eqz v11, :cond_23

    .line 672
    .line 673
    iget-object v11, v0, LT0/o;->h:LX/s;

    .line 674
    .line 675
    invoke-virtual {v11, v2}, LX/s;->J(I)V

    .line 676
    .line 677
    .line 678
    iget-object v2, v11, LX/s;->a:[B

    .line 679
    .line 680
    iget v12, v0, LT0/o;->G:I

    .line 681
    .line 682
    const/4 v13, 0x0

    .line 683
    invoke-interface {v1, v2, v13, v12}, Lz0/p;->readFully([BII)V

    .line 684
    .line 685
    .line 686
    iget v2, v0, LT0/o;->G:I

    .line 687
    .line 688
    invoke-interface {v8, v2, v11}, Lz0/F;->e(ILX/s;)V

    .line 689
    .line 690
    .line 691
    iget v2, v0, LT0/o;->G:I

    .line 692
    .line 693
    iget-object v12, v11, LX/s;->a:[B

    .line 694
    .line 695
    move/from16 v20, v2

    .line 696
    .line 697
    iget v2, v11, LX/s;->c:I

    .line 698
    .line 699
    invoke-static {v12, v2}, LY/q;->n([BI)I

    .line 700
    .line 701
    .line 702
    move-result v2

    .line 703
    invoke-virtual {v11, v13}, LX/s;->M(I)V

    .line 704
    .line 705
    .line 706
    invoke-virtual {v11, v2}, LX/s;->L(I)V

    .line 707
    .line 708
    .line 709
    iget v2, v6, LU/p;->p:I

    .line 710
    .line 711
    const/4 v12, -0x1

    .line 712
    if-ne v2, v12, :cond_20

    .line 713
    .line 714
    iget v2, v7, LX/c;->a:I

    .line 715
    .line 716
    if-eqz v2, :cond_21

    .line 717
    .line 718
    invoke-virtual {v7, v13}, LX/c;->h(I)V

    .line 719
    .line 720
    .line 721
    goto :goto_13

    .line 722
    :cond_20
    iget v12, v7, LX/c;->a:I

    .line 723
    .line 724
    if-eq v12, v2, :cond_21

    .line 725
    .line 726
    invoke-virtual {v7, v2}, LX/c;->h(I)V

    .line 727
    .line 728
    .line 729
    :cond_21
    :goto_13
    invoke-virtual {v7, v4, v5, v11}, LX/c;->a(JLX/s;)V

    .line 730
    .line 731
    .line 732
    invoke-virtual/range {v17 .. v17}, LT0/n;->a()I

    .line 733
    .line 734
    .line 735
    move-result v2

    .line 736
    const/16 v16, 0x4

    .line 737
    .line 738
    and-int/lit8 v2, v2, 0x4

    .line 739
    .line 740
    const/4 v13, 0x0

    .line 741
    if-eqz v2, :cond_22

    .line 742
    .line 743
    invoke-virtual {v7, v13}, LX/c;->c(I)V

    .line 744
    .line 745
    .line 746
    :cond_22
    move/from16 v2, v20

    .line 747
    .line 748
    goto :goto_14

    .line 749
    :cond_23
    const/4 v13, 0x0

    .line 750
    const/16 v16, 0x4

    .line 751
    .line 752
    invoke-interface {v8, v1, v2, v13}, Lz0/F;->b(LU/h;IZ)I

    .line 753
    .line 754
    .line 755
    move-result v2

    .line 756
    :goto_14
    iget v11, v0, LT0/o;->F:I

    .line 757
    .line 758
    add-int/2addr v11, v2

    .line 759
    iput v11, v0, LT0/o;->F:I

    .line 760
    .line 761
    iget v11, v0, LT0/o;->G:I

    .line 762
    .line 763
    sub-int/2addr v11, v2

    .line 764
    iput v11, v0, LT0/o;->G:I

    .line 765
    .line 766
    goto :goto_12

    .line 767
    :cond_24
    move-object/from16 v17, v2

    .line 768
    .line 769
    :goto_15
    iget v2, v0, LT0/o;->F:I

    .line 770
    .line 771
    iget v6, v0, LT0/o;->E:I

    .line 772
    .line 773
    if-ge v2, v6, :cond_25

    .line 774
    .line 775
    sub-int/2addr v6, v2

    .line 776
    const/4 v13, 0x0

    .line 777
    invoke-interface {v8, v1, v6, v13}, Lz0/F;->b(LU/h;IZ)I

    .line 778
    .line 779
    .line 780
    move-result v2

    .line 781
    iget v6, v0, LT0/o;->F:I

    .line 782
    .line 783
    add-int/2addr v6, v2

    .line 784
    iput v6, v0, LT0/o;->F:I

    .line 785
    .line 786
    goto :goto_15

    .line 787
    :cond_25
    invoke-virtual/range {v17 .. v17}, LT0/n;->a()I

    .line 788
    .line 789
    .line 790
    move-result v1

    .line 791
    iget-boolean v2, v0, LT0/o;->H:Z

    .line 792
    .line 793
    if-nez v2, :cond_26

    .line 794
    .line 795
    const/high16 v2, 0x4000000

    .line 796
    .line 797
    or-int/2addr v1, v2

    .line 798
    :cond_26
    move/from16 v28, v1

    .line 799
    .line 800
    invoke-virtual/range {v17 .. v17}, LT0/n;->b()LT0/y;

    .line 801
    .line 802
    .line 803
    move-result-object v1

    .line 804
    if-eqz v1, :cond_27

    .line 805
    .line 806
    iget-object v1, v1, LT0/y;->c:Lz0/E;

    .line 807
    .line 808
    move-object/from16 v31, v1

    .line 809
    .line 810
    goto :goto_16

    .line 811
    :cond_27
    const/16 v31, 0x0

    .line 812
    .line 813
    :goto_16
    iget v1, v0, LT0/o;->E:I

    .line 814
    .line 815
    const/16 v30, 0x0

    .line 816
    .line 817
    move/from16 v29, v1

    .line 818
    .line 819
    move-wide/from16 v26, v4

    .line 820
    .line 821
    move-object/from16 v25, v8

    .line 822
    .line 823
    invoke-interface/range {v25 .. v31}, Lz0/F;->g(JIIILz0/E;)V

    .line 824
    .line 825
    .line 826
    :cond_28
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 827
    .line 828
    .line 829
    move-result v1

    .line 830
    if-nez v1, :cond_2b

    .line 831
    .line 832
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 833
    .line 834
    .line 835
    move-result-object v1

    .line 836
    check-cast v1, LT0/m;

    .line 837
    .line 838
    iget v2, v0, LT0/o;->z:I

    .line 839
    .line 840
    iget v4, v1, LT0/m;->c:I

    .line 841
    .line 842
    sub-int/2addr v2, v4

    .line 843
    iput v2, v0, LT0/o;->z:I

    .line 844
    .line 845
    iget-wide v4, v1, LT0/m;->a:J

    .line 846
    .line 847
    iget-boolean v2, v1, LT0/m;->b:Z

    .line 848
    .line 849
    if-eqz v2, :cond_29

    .line 850
    .line 851
    add-long v4, v4, v26

    .line 852
    .line 853
    :cond_29
    if-eqz v14, :cond_2a

    .line 854
    .line 855
    invoke-virtual {v14, v4, v5}, LX/E;->a(J)J

    .line 856
    .line 857
    .line 858
    move-result-wide v4

    .line 859
    :cond_2a
    move-wide v7, v4

    .line 860
    iget-object v2, v0, LT0/o;->K:[Lz0/F;

    .line 861
    .line 862
    array-length v4, v2

    .line 863
    const/4 v5, 0x0

    .line 864
    :goto_17
    if-ge v5, v4, :cond_28

    .line 865
    .line 866
    aget-object v6, v2, v5

    .line 867
    .line 868
    iget v10, v1, LT0/m;->c:I

    .line 869
    .line 870
    iget v11, v0, LT0/o;->z:I

    .line 871
    .line 872
    const/4 v12, 0x0

    .line 873
    const/4 v9, 0x1

    .line 874
    invoke-interface/range {v6 .. v12}, Lz0/F;->g(JIIILz0/E;)V

    .line 875
    .line 876
    .line 877
    add-int/lit8 v5, v5, 0x1

    .line 878
    .line 879
    goto :goto_17

    .line 880
    :cond_2b
    invoke-virtual/range {v17 .. v17}, LT0/n;->c()Z

    .line 881
    .line 882
    .line 883
    move-result v1

    .line 884
    if-nez v1, :cond_2c

    .line 885
    .line 886
    const/4 v2, 0x0

    .line 887
    iput-object v2, v0, LT0/o;->D:LT0/n;

    .line 888
    .line 889
    :cond_2c
    const/4 v13, 0x3

    .line 890
    iput v13, v0, LT0/o;->t:I

    .line 891
    .line 892
    const/16 v19, 0x0

    .line 893
    .line 894
    return v19

    .line 895
    :cond_2d
    invoke-virtual {v10}, Landroid/util/SparseArray;->size()I

    .line 896
    .line 897
    .line 898
    move-result v2

    .line 899
    const/4 v3, 0x0

    .line 900
    const/4 v4, 0x0

    .line 901
    :goto_18
    if-ge v3, v2, :cond_2f

    .line 902
    .line 903
    invoke-virtual {v10, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 904
    .line 905
    .line 906
    move-result-object v5

    .line 907
    check-cast v5, LT0/n;

    .line 908
    .line 909
    iget-object v5, v5, LT0/n;->b:LT0/z;

    .line 910
    .line 911
    iget-boolean v6, v5, LT0/z;->o:Z

    .line 912
    .line 913
    if-eqz v6, :cond_2e

    .line 914
    .line 915
    iget-wide v5, v5, LT0/z;->c:J

    .line 916
    .line 917
    cmp-long v7, v5, v16

    .line 918
    .line 919
    if-gez v7, :cond_2e

    .line 920
    .line 921
    invoke-virtual {v10, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 922
    .line 923
    .line 924
    move-result-object v4

    .line 925
    check-cast v4, LT0/n;

    .line 926
    .line 927
    move-wide/from16 v16, v5

    .line 928
    .line 929
    :cond_2e
    add-int/lit8 v3, v3, 0x1

    .line 930
    .line 931
    goto :goto_18

    .line 932
    :cond_2f
    if-nez v4, :cond_30

    .line 933
    .line 934
    const/4 v13, 0x3

    .line 935
    iput v13, v0, LT0/o;->t:I

    .line 936
    .line 937
    goto/16 :goto_0

    .line 938
    .line 939
    :cond_30
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 940
    .line 941
    .line 942
    move-result-wide v2

    .line 943
    sub-long v2, v16, v2

    .line 944
    .line 945
    long-to-int v2, v2

    .line 946
    if-ltz v2, :cond_31

    .line 947
    .line 948
    invoke-interface {v1, v2}, Lz0/p;->q(I)V

    .line 949
    .line 950
    .line 951
    iget-object v2, v4, LT0/n;->b:LT0/z;

    .line 952
    .line 953
    iget-object v3, v2, LT0/z;->n:LX/s;

    .line 954
    .line 955
    iget-object v4, v3, LX/s;->a:[B

    .line 956
    .line 957
    iget v5, v3, LX/s;->c:I

    .line 958
    .line 959
    const/4 v13, 0x0

    .line 960
    invoke-interface {v1, v4, v13, v5}, Lz0/p;->readFully([BII)V

    .line 961
    .line 962
    .line 963
    invoke-virtual {v3, v13}, LX/s;->M(I)V

    .line 964
    .line 965
    .line 966
    iput-boolean v13, v2, LT0/z;->o:Z

    .line 967
    .line 968
    goto/16 :goto_0

    .line 969
    .line 970
    :cond_31
    const-string v1, "Offset to encryption data was negative."

    .line 971
    .line 972
    const/4 v2, 0x0

    .line 973
    invoke-static {v2, v1}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    .line 974
    .line 975
    .line 976
    move-result-object v1

    .line 977
    throw v1

    .line 978
    :cond_32
    iget-wide v7, v0, LT0/o;->v:J

    .line 979
    .line 980
    iget v2, v0, LT0/o;->w:I

    .line 981
    .line 982
    int-to-long v10, v2

    .line 983
    sub-long/2addr v7, v10

    .line 984
    long-to-int v2, v7

    .line 985
    iget-object v7, v0, LT0/o;->x:LX/s;

    .line 986
    .line 987
    if-eqz v7, :cond_3f

    .line 988
    .line 989
    iget-object v8, v7, LX/s;->a:[B

    .line 990
    .line 991
    const/16 v10, 0x8

    .line 992
    .line 993
    invoke-interface {v1, v8, v10, v2}, Lz0/p;->readFully([BII)V

    .line 994
    .line 995
    .line 996
    new-instance v2, LY/e;

    .line 997
    .line 998
    iget v8, v0, LT0/o;->u:I

    .line 999
    .line 1000
    invoke-direct {v2, v8, v7}, LY/e;-><init>(ILX/s;)V

    .line 1001
    .line 1002
    .line 1003
    invoke-virtual {v5}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 1004
    .line 1005
    .line 1006
    move-result v10

    .line 1007
    if-nez v10, :cond_33

    .line 1008
    .line 1009
    invoke-virtual {v5}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v3

    .line 1013
    check-cast v3, LY/d;

    .line 1014
    .line 1015
    iget-object v3, v3, LY/d;->n:Ljava/util/ArrayList;

    .line 1016
    .line 1017
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1018
    .line 1019
    .line 1020
    goto/16 :goto_1e

    .line 1021
    .line 1022
    :cond_33
    const v2, 0x73696478

    .line 1023
    .line 1024
    .line 1025
    if-ne v8, v2, :cond_35

    .line 1026
    .line 1027
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 1028
    .line 1029
    .line 1030
    move-result-wide v2

    .line 1031
    invoke-static {v2, v3, v7}, LT0/o;->i(JLX/s;)Landroid/util/Pair;

    .line 1032
    .line 1033
    .line 1034
    move-result-object v2

    .line 1035
    iget-object v3, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1036
    .line 1037
    check-cast v3, Lz0/k;

    .line 1038
    .line 1039
    invoke-virtual {v9, v3}, Lp/b;->a(Lz0/k;)V

    .line 1040
    .line 1041
    .line 1042
    iget-boolean v3, v0, LT0/o;->M:Z

    .line 1043
    .line 1044
    if-nez v3, :cond_34

    .line 1045
    .line 1046
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 1047
    .line 1048
    check-cast v3, Ljava/lang/Long;

    .line 1049
    .line 1050
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 1051
    .line 1052
    .line 1053
    move-result-wide v3

    .line 1054
    iput-wide v3, v0, LT0/o;->C:J

    .line 1055
    .line 1056
    iget-object v3, v0, LT0/o;->J:Lz0/q;

    .line 1057
    .line 1058
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1059
    .line 1060
    check-cast v2, Lz0/y;

    .line 1061
    .line 1062
    invoke-interface {v3, v2}, Lz0/q;->o(Lz0/y;)V

    .line 1063
    .line 1064
    .line 1065
    const/4 v2, 0x1

    .line 1066
    iput-boolean v2, v0, LT0/o;->M:Z

    .line 1067
    .line 1068
    goto/16 :goto_1e

    .line 1069
    .line 1070
    :cond_34
    const/4 v2, 0x1

    .line 1071
    and-int/lit16 v3, v4, 0x100

    .line 1072
    .line 1073
    if-eqz v3, :cond_40

    .line 1074
    .line 1075
    iget-boolean v3, v0, LT0/o;->N:Z

    .line 1076
    .line 1077
    if-nez v3, :cond_40

    .line 1078
    .line 1079
    iget-object v3, v9, Lp/b;->a:Ljava/util/LinkedHashMap;

    .line 1080
    .line 1081
    invoke-interface {v3}, Ljava/util/Map;->size()I

    .line 1082
    .line 1083
    .line 1084
    move-result v3

    .line 1085
    if-le v3, v2, :cond_40

    .line 1086
    .line 1087
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 1088
    .line 1089
    .line 1090
    move-result-wide v2

    .line 1091
    iput-wide v2, v0, LT0/o;->O:J

    .line 1092
    .line 1093
    goto/16 :goto_1e

    .line 1094
    .line 1095
    :cond_35
    const v2, 0x656d7367

    .line 1096
    .line 1097
    .line 1098
    if-ne v8, v2, :cond_40

    .line 1099
    .line 1100
    iget-object v2, v0, LT0/o;->K:[Lz0/F;

    .line 1101
    .line 1102
    array-length v2, v2

    .line 1103
    if-nez v2, :cond_36

    .line 1104
    .line 1105
    goto/16 :goto_1e

    .line 1106
    .line 1107
    :cond_36
    const/16 v4, 0x8

    .line 1108
    .line 1109
    invoke-virtual {v7, v4}, LX/s;->M(I)V

    .line 1110
    .line 1111
    .line 1112
    invoke-virtual {v7}, LX/s;->m()I

    .line 1113
    .line 1114
    .line 1115
    move-result v2

    .line 1116
    invoke-static {v2}, LT0/j;->e(I)I

    .line 1117
    .line 1118
    .line 1119
    move-result v2

    .line 1120
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    if-eqz v2, :cond_38

    .line 1126
    .line 1127
    const/4 v8, 0x1

    .line 1128
    if-eq v2, v8, :cond_37

    .line 1129
    .line 1130
    const-string v3, "Skipping unsupported emsg version: "

    .line 1131
    .line 1132
    invoke-static {v3, v2, v6}, LA2/j;->s(Ljava/lang/String;ILjava/lang/String;)V

    .line 1133
    .line 1134
    .line 1135
    goto/16 :goto_1e

    .line 1136
    .line 1137
    :cond_37
    invoke-virtual {v7}, LX/s;->B()J

    .line 1138
    .line 1139
    .line 1140
    move-result-wide v26

    .line 1141
    invoke-virtual {v7}, LX/s;->F()J

    .line 1142
    .line 1143
    .line 1144
    move-result-wide v22

    .line 1145
    sget-object v28, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1146
    .line 1147
    const-wide/32 v24, 0xf4240

    .line 1148
    .line 1149
    .line 1150
    invoke-static/range {v22 .. v28}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 1151
    .line 1152
    .line 1153
    move-result-wide v8

    .line 1154
    invoke-virtual {v7}, LX/s;->B()J

    .line 1155
    .line 1156
    .line 1157
    move-result-wide v22

    .line 1158
    const-wide/16 v24, 0x3e8

    .line 1159
    .line 1160
    invoke-static/range {v22 .. v28}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 1161
    .line 1162
    .line 1163
    move-result-wide v10

    .line 1164
    invoke-virtual {v7}, LX/s;->B()J

    .line 1165
    .line 1166
    .line 1167
    move-result-wide v12

    .line 1168
    invoke-virtual {v7}, LX/s;->u()Ljava/lang/String;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v2

    .line 1172
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1173
    .line 1174
    .line 1175
    invoke-virtual {v7}, LX/s;->u()Ljava/lang/String;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v6

    .line 1179
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1180
    .line 1181
    .line 1182
    move-wide/from16 v25, v10

    .line 1183
    .line 1184
    move-wide/from16 v27, v12

    .line 1185
    .line 1186
    move-wide v10, v4

    .line 1187
    :goto_19
    move-object/from16 v23, v2

    .line 1188
    .line 1189
    move-object/from16 v24, v6

    .line 1190
    .line 1191
    goto :goto_1b

    .line 1192
    :cond_38
    invoke-virtual {v7}, LX/s;->u()Ljava/lang/String;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v2

    .line 1196
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1197
    .line 1198
    .line 1199
    invoke-virtual {v7}, LX/s;->u()Ljava/lang/String;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v6

    .line 1203
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1204
    .line 1205
    .line 1206
    invoke-virtual {v7}, LX/s;->B()J

    .line 1207
    .line 1208
    .line 1209
    move-result-wide v26

    .line 1210
    invoke-virtual {v7}, LX/s;->B()J

    .line 1211
    .line 1212
    .line 1213
    move-result-wide v22

    .line 1214
    sget-object v28, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1215
    .line 1216
    const-wide/32 v24, 0xf4240

    .line 1217
    .line 1218
    .line 1219
    invoke-static/range {v22 .. v28}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 1220
    .line 1221
    .line 1222
    move-result-wide v8

    .line 1223
    iget-wide v10, v0, LT0/o;->C:J

    .line 1224
    .line 1225
    cmp-long v12, v10, v4

    .line 1226
    .line 1227
    if-eqz v12, :cond_39

    .line 1228
    .line 1229
    add-long/2addr v10, v8

    .line 1230
    goto :goto_1a

    .line 1231
    :cond_39
    move-wide v10, v4

    .line 1232
    :goto_1a
    invoke-virtual {v7}, LX/s;->B()J

    .line 1233
    .line 1234
    .line 1235
    move-result-wide v22

    .line 1236
    const-wide/16 v24, 0x3e8

    .line 1237
    .line 1238
    invoke-static/range {v22 .. v28}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 1239
    .line 1240
    .line 1241
    move-result-wide v12

    .line 1242
    invoke-virtual {v7}, LX/s;->B()J

    .line 1243
    .line 1244
    .line 1245
    move-result-wide v15

    .line 1246
    move-wide/from16 v23, v10

    .line 1247
    .line 1248
    move-wide v10, v8

    .line 1249
    move-wide/from16 v8, v23

    .line 1250
    .line 1251
    move-wide/from16 v25, v12

    .line 1252
    .line 1253
    move-wide/from16 v27, v15

    .line 1254
    .line 1255
    goto :goto_19

    .line 1256
    :goto_1b
    invoke-virtual {v7}, LX/s;->a()I

    .line 1257
    .line 1258
    .line 1259
    move-result v2

    .line 1260
    new-array v2, v2, [B

    .line 1261
    .line 1262
    invoke-virtual {v7}, LX/s;->a()I

    .line 1263
    .line 1264
    .line 1265
    move-result v6

    .line 1266
    const/4 v13, 0x0

    .line 1267
    invoke-virtual {v7, v2, v13, v6}, LX/s;->k([BII)V

    .line 1268
    .line 1269
    .line 1270
    new-instance v22, LK0/a;

    .line 1271
    .line 1272
    move-object/from16 v29, v2

    .line 1273
    .line 1274
    invoke-direct/range {v22 .. v29}, LK0/a;-><init>(Ljava/lang/String;Ljava/lang/String;JJ[B)V

    .line 1275
    .line 1276
    .line 1277
    move-object/from16 v2, v22

    .line 1278
    .line 1279
    new-instance v6, LX/s;

    .line 1280
    .line 1281
    iget-object v7, v0, LT0/o;->l:LT2/d;

    .line 1282
    .line 1283
    invoke-virtual {v7, v2}, LT2/d;->h(LK0/a;)[B

    .line 1284
    .line 1285
    .line 1286
    move-result-object v2

    .line 1287
    invoke-direct {v6, v2}, LX/s;-><init>([B)V

    .line 1288
    .line 1289
    .line 1290
    invoke-virtual {v6}, LX/s;->a()I

    .line 1291
    .line 1292
    .line 1293
    move-result v2

    .line 1294
    iget-object v7, v0, LT0/o;->K:[Lz0/F;

    .line 1295
    .line 1296
    array-length v12, v7

    .line 1297
    const/4 v13, 0x0

    .line 1298
    :goto_1c
    if-ge v13, v12, :cond_3a

    .line 1299
    .line 1300
    aget-object v15, v7, v13

    .line 1301
    .line 1302
    move-wide/from16 v16, v4

    .line 1303
    .line 1304
    const/4 v4, 0x0

    .line 1305
    invoke-virtual {v6, v4}, LX/s;->M(I)V

    .line 1306
    .line 1307
    .line 1308
    invoke-interface {v15, v2, v6}, Lz0/F;->e(ILX/s;)V

    .line 1309
    .line 1310
    .line 1311
    add-int/lit8 v13, v13, 0x1

    .line 1312
    .line 1313
    move-wide/from16 v4, v16

    .line 1314
    .line 1315
    goto :goto_1c

    .line 1316
    :cond_3a
    move-wide/from16 v16, v4

    .line 1317
    .line 1318
    cmp-long v4, v8, v16

    .line 1319
    .line 1320
    if-nez v4, :cond_3b

    .line 1321
    .line 1322
    new-instance v4, LT0/m;

    .line 1323
    .line 1324
    const/4 v6, 0x1

    .line 1325
    invoke-direct {v4, v2, v10, v11, v6}, LT0/m;-><init>(IJZ)V

    .line 1326
    .line 1327
    .line 1328
    invoke-virtual {v3, v4}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 1329
    .line 1330
    .line 1331
    iget v3, v0, LT0/o;->z:I

    .line 1332
    .line 1333
    add-int/2addr v3, v2

    .line 1334
    iput v3, v0, LT0/o;->z:I

    .line 1335
    .line 1336
    goto :goto_1e

    .line 1337
    :cond_3b
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 1338
    .line 1339
    .line 1340
    move-result v4

    .line 1341
    if-nez v4, :cond_3c

    .line 1342
    .line 1343
    new-instance v4, LT0/m;

    .line 1344
    .line 1345
    const/4 v13, 0x0

    .line 1346
    invoke-direct {v4, v2, v8, v9, v13}, LT0/m;-><init>(IJZ)V

    .line 1347
    .line 1348
    .line 1349
    invoke-virtual {v3, v4}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 1350
    .line 1351
    .line 1352
    iget v3, v0, LT0/o;->z:I

    .line 1353
    .line 1354
    add-int/2addr v3, v2

    .line 1355
    iput v3, v0, LT0/o;->z:I

    .line 1356
    .line 1357
    goto :goto_1e

    .line 1358
    :cond_3c
    const/4 v13, 0x0

    .line 1359
    if-eqz v14, :cond_3d

    .line 1360
    .line 1361
    invoke-virtual {v14}, LX/E;->e()Z

    .line 1362
    .line 1363
    .line 1364
    move-result v4

    .line 1365
    if-nez v4, :cond_3d

    .line 1366
    .line 1367
    new-instance v4, LT0/m;

    .line 1368
    .line 1369
    invoke-direct {v4, v2, v8, v9, v13}, LT0/m;-><init>(IJZ)V

    .line 1370
    .line 1371
    .line 1372
    invoke-virtual {v3, v4}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 1373
    .line 1374
    .line 1375
    iget v3, v0, LT0/o;->z:I

    .line 1376
    .line 1377
    add-int/2addr v3, v2

    .line 1378
    iput v3, v0, LT0/o;->z:I

    .line 1379
    .line 1380
    goto :goto_1e

    .line 1381
    :cond_3d
    if-eqz v14, :cond_3e

    .line 1382
    .line 1383
    invoke-virtual {v14, v8, v9}, LX/E;->a(J)J

    .line 1384
    .line 1385
    .line 1386
    move-result-wide v8

    .line 1387
    :cond_3e
    move-wide/from16 v23, v8

    .line 1388
    .line 1389
    iget-object v3, v0, LT0/o;->K:[Lz0/F;

    .line 1390
    .line 1391
    array-length v4, v3

    .line 1392
    const/4 v14, 0x0

    .line 1393
    :goto_1d
    if-ge v14, v4, :cond_40

    .line 1394
    .line 1395
    aget-object v22, v3, v14

    .line 1396
    .line 1397
    const/16 v27, 0x0

    .line 1398
    .line 1399
    const/16 v28, 0x0

    .line 1400
    .line 1401
    const/16 v25, 0x1

    .line 1402
    .line 1403
    move/from16 v26, v2

    .line 1404
    .line 1405
    invoke-interface/range {v22 .. v28}, Lz0/F;->g(JIIILz0/E;)V

    .line 1406
    .line 1407
    .line 1408
    add-int/lit8 v14, v14, 0x1

    .line 1409
    .line 1410
    goto :goto_1d

    .line 1411
    :cond_3f
    invoke-interface {v1, v2}, Lz0/p;->q(I)V

    .line 1412
    .line 1413
    .line 1414
    :cond_40
    :goto_1e
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 1415
    .line 1416
    .line 1417
    move-result-wide v2

    .line 1418
    invoke-virtual {v0, v2, v3}, LT0/o;->j(J)V

    .line 1419
    .line 1420
    .line 1421
    goto/16 :goto_0

    .line 1422
    .line 1423
    :cond_41
    move/from16 v20, v13

    .line 1424
    .line 1425
    iget v2, v0, LT0/o;->w:I

    .line 1426
    .line 1427
    const-wide/16 v3, 0x0

    .line 1428
    .line 1429
    const-wide/16 v11, -0x1

    .line 1430
    .line 1431
    iget-object v6, v0, LT0/o;->m:LX/s;

    .line 1432
    .line 1433
    if-nez v2, :cond_48

    .line 1434
    .line 1435
    iget-object v2, v6, LX/s;->a:[B

    .line 1436
    .line 1437
    const/16 v13, 0x8

    .line 1438
    .line 1439
    const/4 v14, 0x0

    .line 1440
    const/4 v15, 0x1

    .line 1441
    invoke-interface {v1, v2, v14, v13, v15}, Lz0/p;->h([BIIZ)Z

    .line 1442
    .line 1443
    .line 1444
    move-result v2

    .line 1445
    if-nez v2, :cond_47

    .line 1446
    .line 1447
    iget-wide v1, v0, LT0/o;->O:J

    .line 1448
    .line 1449
    cmp-long v5, v1, v11

    .line 1450
    .line 1451
    if-eqz v5, :cond_46

    .line 1452
    .line 1453
    move-object/from16 v13, p2

    .line 1454
    .line 1455
    iput-wide v1, v13, LU/s;->a:J

    .line 1456
    .line 1457
    iput-wide v11, v0, LT0/o;->O:J

    .line 1458
    .line 1459
    iget-object v1, v0, LT0/o;->J:Lz0/q;

    .line 1460
    .line 1461
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1462
    .line 1463
    .line 1464
    new-instance v2, Ljava/util/ArrayList;

    .line 1465
    .line 1466
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 1467
    .line 1468
    .line 1469
    new-instance v5, Ljava/util/ArrayList;

    .line 1470
    .line 1471
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 1472
    .line 1473
    .line 1474
    new-instance v6, Ljava/util/ArrayList;

    .line 1475
    .line 1476
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 1477
    .line 1478
    .line 1479
    new-instance v7, Ljava/util/ArrayList;

    .line 1480
    .line 1481
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 1482
    .line 1483
    .line 1484
    iget-object v8, v9, Lp/b;->a:Ljava/util/LinkedHashMap;

    .line 1485
    .line 1486
    invoke-virtual {v8}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 1487
    .line 1488
    .line 1489
    move-result-object v8

    .line 1490
    invoke-interface {v8}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1491
    .line 1492
    .line 1493
    move-result-object v8

    .line 1494
    :goto_1f
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 1495
    .line 1496
    .line 1497
    move-result v9

    .line 1498
    if-eqz v9, :cond_42

    .line 1499
    .line 1500
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v9

    .line 1504
    check-cast v9, Lz0/k;

    .line 1505
    .line 1506
    iget-object v10, v9, Lz0/k;->b:[I

    .line 1507
    .line 1508
    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1509
    .line 1510
    .line 1511
    iget-object v10, v9, Lz0/k;->c:[J

    .line 1512
    .line 1513
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1514
    .line 1515
    .line 1516
    iget-object v10, v9, Lz0/k;->d:[J

    .line 1517
    .line 1518
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1519
    .line 1520
    .line 1521
    iget-object v9, v9, Lz0/k;->e:[J

    .line 1522
    .line 1523
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1524
    .line 1525
    .line 1526
    goto :goto_1f

    .line 1527
    :cond_42
    new-instance v8, Lz0/k;

    .line 1528
    .line 1529
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1530
    .line 1531
    .line 1532
    move-result v9

    .line 1533
    new-array v9, v9, [[I

    .line 1534
    .line 1535
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1536
    .line 1537
    .line 1538
    move-result-object v2

    .line 1539
    check-cast v2, [[I

    .line 1540
    .line 1541
    array-length v9, v2

    .line 1542
    const/4 v10, 0x0

    .line 1543
    :goto_20
    if-ge v10, v9, :cond_43

    .line 1544
    .line 1545
    aget-object v11, v2, v10

    .line 1546
    .line 1547
    array-length v11, v11

    .line 1548
    int-to-long v11, v11

    .line 1549
    add-long/2addr v3, v11

    .line 1550
    add-int/lit8 v10, v10, 0x1

    .line 1551
    .line 1552
    goto :goto_20

    .line 1553
    :cond_43
    long-to-int v9, v3

    .line 1554
    int-to-long v10, v9

    .line 1555
    cmp-long v10, v3, v10

    .line 1556
    .line 1557
    if-nez v10, :cond_44

    .line 1558
    .line 1559
    const/4 v10, 0x1

    .line 1560
    goto :goto_21

    .line 1561
    :cond_44
    const/4 v10, 0x0

    .line 1562
    :goto_21
    const-string v11, "the total number of elements (%s) in the arrays must fit in an int"

    .line 1563
    .line 1564
    invoke-static {v10, v11, v3, v4}, La/a;->k(ZLjava/lang/String;J)V

    .line 1565
    .line 1566
    .line 1567
    new-array v3, v9, [I

    .line 1568
    .line 1569
    array-length v4, v2

    .line 1570
    const/4 v9, 0x0

    .line 1571
    const/4 v10, 0x0

    .line 1572
    :goto_22
    if-ge v9, v4, :cond_45

    .line 1573
    .line 1574
    aget-object v11, v2, v9

    .line 1575
    .line 1576
    array-length v12, v11

    .line 1577
    const/4 v13, 0x0

    .line 1578
    invoke-static {v11, v13, v3, v10, v12}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1579
    .line 1580
    .line 1581
    array-length v11, v11

    .line 1582
    add-int/2addr v10, v11

    .line 1583
    add-int/lit8 v9, v9, 0x1

    .line 1584
    .line 1585
    goto :goto_22

    .line 1586
    :cond_45
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 1587
    .line 1588
    .line 1589
    move-result v2

    .line 1590
    new-array v2, v2, [[J

    .line 1591
    .line 1592
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1593
    .line 1594
    .line 1595
    move-result-object v2

    .line 1596
    check-cast v2, [[J

    .line 1597
    .line 1598
    invoke-static {v2}, Lv3/d;->c([[J)[J

    .line 1599
    .line 1600
    .line 1601
    move-result-object v2

    .line 1602
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 1603
    .line 1604
    .line 1605
    move-result v4

    .line 1606
    new-array v4, v4, [[J

    .line 1607
    .line 1608
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v4

    .line 1612
    check-cast v4, [[J

    .line 1613
    .line 1614
    invoke-static {v4}, Lv3/d;->c([[J)[J

    .line 1615
    .line 1616
    .line 1617
    move-result-object v4

    .line 1618
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 1619
    .line 1620
    .line 1621
    move-result v5

    .line 1622
    new-array v5, v5, [[J

    .line 1623
    .line 1624
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1625
    .line 1626
    .line 1627
    move-result-object v5

    .line 1628
    check-cast v5, [[J

    .line 1629
    .line 1630
    invoke-static {v5}, Lv3/d;->c([[J)[J

    .line 1631
    .line 1632
    .line 1633
    move-result-object v5

    .line 1634
    invoke-direct {v8, v3, v2, v4, v5}, Lz0/k;-><init>([I[J[J[J)V

    .line 1635
    .line 1636
    .line 1637
    invoke-interface {v1, v8}, Lz0/q;->o(Lz0/y;)V

    .line 1638
    .line 1639
    .line 1640
    const/4 v2, 0x1

    .line 1641
    iput-boolean v2, v0, LT0/o;->N:Z

    .line 1642
    .line 1643
    return v2

    .line 1644
    :cond_46
    const/4 v14, 0x0

    .line 1645
    invoke-virtual {v7, v14}, LX/c;->c(I)V

    .line 1646
    .line 1647
    .line 1648
    const/16 v18, -0x1

    .line 1649
    .line 1650
    return v18

    .line 1651
    :cond_47
    move-object/from16 v13, p2

    .line 1652
    .line 1653
    const/16 v2, 0x8

    .line 1654
    .line 1655
    const/4 v14, 0x0

    .line 1656
    iput v2, v0, LT0/o;->w:I

    .line 1657
    .line 1658
    invoke-virtual {v6, v14}, LX/s;->M(I)V

    .line 1659
    .line 1660
    .line 1661
    invoke-virtual {v6}, LX/s;->B()J

    .line 1662
    .line 1663
    .line 1664
    move-result-wide v14

    .line 1665
    iput-wide v14, v0, LT0/o;->v:J

    .line 1666
    .line 1667
    invoke-virtual {v6}, LX/s;->m()I

    .line 1668
    .line 1669
    .line 1670
    move-result v2

    .line 1671
    iput v2, v0, LT0/o;->u:I

    .line 1672
    .line 1673
    goto :goto_23

    .line 1674
    :cond_48
    move-object/from16 v13, p2

    .line 1675
    .line 1676
    :goto_23
    iget-wide v14, v0, LT0/o;->v:J

    .line 1677
    .line 1678
    const-wide/16 v25, 0x1

    .line 1679
    .line 1680
    cmp-long v2, v14, v25

    .line 1681
    .line 1682
    if-nez v2, :cond_49

    .line 1683
    .line 1684
    iget-object v2, v6, LX/s;->a:[B

    .line 1685
    .line 1686
    const/16 v4, 0x8

    .line 1687
    .line 1688
    invoke-interface {v1, v2, v4, v4}, Lz0/p;->readFully([BII)V

    .line 1689
    .line 1690
    .line 1691
    iget v2, v0, LT0/o;->w:I

    .line 1692
    .line 1693
    add-int/2addr v2, v4

    .line 1694
    iput v2, v0, LT0/o;->w:I

    .line 1695
    .line 1696
    invoke-virtual {v6}, LX/s;->F()J

    .line 1697
    .line 1698
    .line 1699
    move-result-wide v2

    .line 1700
    iput-wide v2, v0, LT0/o;->v:J

    .line 1701
    .line 1702
    goto :goto_24

    .line 1703
    :cond_49
    cmp-long v2, v14, v3

    .line 1704
    .line 1705
    if-nez v2, :cond_4b

    .line 1706
    .line 1707
    invoke-interface {v1}, Lz0/p;->getLength()J

    .line 1708
    .line 1709
    .line 1710
    move-result-wide v2

    .line 1711
    cmp-long v4, v2, v11

    .line 1712
    .line 1713
    if-nez v4, :cond_4a

    .line 1714
    .line 1715
    invoke-virtual {v5}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 1716
    .line 1717
    .line 1718
    move-result v4

    .line 1719
    if-nez v4, :cond_4a

    .line 1720
    .line 1721
    invoke-virtual {v5}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 1722
    .line 1723
    .line 1724
    move-result-object v2

    .line 1725
    check-cast v2, LY/d;

    .line 1726
    .line 1727
    iget-wide v2, v2, LY/d;->m:J

    .line 1728
    .line 1729
    :cond_4a
    cmp-long v4, v2, v11

    .line 1730
    .line 1731
    if-eqz v4, :cond_4b

    .line 1732
    .line 1733
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 1734
    .line 1735
    .line 1736
    move-result-wide v14

    .line 1737
    sub-long/2addr v2, v14

    .line 1738
    iget v4, v0, LT0/o;->w:I

    .line 1739
    .line 1740
    int-to-long v14, v4

    .line 1741
    add-long/2addr v2, v14

    .line 1742
    iput-wide v2, v0, LT0/o;->v:J

    .line 1743
    .line 1744
    :cond_4b
    :goto_24
    iget-wide v2, v0, LT0/o;->v:J

    .line 1745
    .line 1746
    iget v4, v0, LT0/o;->w:I

    .line 1747
    .line 1748
    int-to-long v14, v4

    .line 1749
    cmp-long v2, v2, v14

    .line 1750
    .line 1751
    if-gez v2, :cond_4d

    .line 1752
    .line 1753
    iget v2, v0, LT0/o;->u:I

    .line 1754
    .line 1755
    const v3, 0x66726565

    .line 1756
    .line 1757
    .line 1758
    if-ne v2, v3, :cond_4c

    .line 1759
    .line 1760
    const/16 v2, 0x8

    .line 1761
    .line 1762
    if-ne v4, v2, :cond_4c

    .line 1763
    .line 1764
    iput-wide v14, v0, LT0/o;->v:J

    .line 1765
    .line 1766
    goto :goto_25

    .line 1767
    :cond_4c
    const-string v1, "Atom size less than header length (unsupported)."

    .line 1768
    .line 1769
    invoke-static {v1}, LU/H;->c(Ljava/lang/String;)LU/H;

    .line 1770
    .line 1771
    .line 1772
    move-result-object v1

    .line 1773
    throw v1

    .line 1774
    :cond_4d
    :goto_25
    iget-wide v2, v0, LT0/o;->O:J

    .line 1775
    .line 1776
    cmp-long v2, v2, v11

    .line 1777
    .line 1778
    if-eqz v2, :cond_4f

    .line 1779
    .line 1780
    iget v2, v0, LT0/o;->u:I

    .line 1781
    .line 1782
    const v3, 0x73696478

    .line 1783
    .line 1784
    .line 1785
    if-ne v2, v3, :cond_4e

    .line 1786
    .line 1787
    iget-wide v2, v0, LT0/o;->v:J

    .line 1788
    .line 1789
    long-to-int v2, v2

    .line 1790
    invoke-virtual {v8, v2}, LX/s;->J(I)V

    .line 1791
    .line 1792
    .line 1793
    iget-object v2, v6, LX/s;->a:[B

    .line 1794
    .line 1795
    iget-object v3, v8, LX/s;->a:[B

    .line 1796
    .line 1797
    const/16 v4, 0x8

    .line 1798
    .line 1799
    const/4 v14, 0x0

    .line 1800
    invoke-static {v2, v14, v3, v14, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1801
    .line 1802
    .line 1803
    iget-object v2, v8, LX/s;->a:[B

    .line 1804
    .line 1805
    iget-wide v5, v0, LT0/o;->v:J

    .line 1806
    .line 1807
    iget v3, v0, LT0/o;->w:I

    .line 1808
    .line 1809
    int-to-long v10, v3

    .line 1810
    sub-long/2addr v5, v10

    .line 1811
    long-to-int v3, v5

    .line 1812
    invoke-interface {v1, v2, v4, v3}, Lz0/p;->readFully([BII)V

    .line 1813
    .line 1814
    .line 1815
    invoke-interface {v1}, Lz0/p;->B()J

    .line 1816
    .line 1817
    .line 1818
    move-result-wide v2

    .line 1819
    invoke-static {v2, v3, v8}, LT0/o;->i(JLX/s;)Landroid/util/Pair;

    .line 1820
    .line 1821
    .line 1822
    move-result-object v2

    .line 1823
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1824
    .line 1825
    check-cast v2, Lz0/k;

    .line 1826
    .line 1827
    invoke-virtual {v9, v2}, Lp/b;->a(Lz0/k;)V

    .line 1828
    .line 1829
    .line 1830
    goto :goto_26

    .line 1831
    :cond_4e
    iget-wide v2, v0, LT0/o;->v:J

    .line 1832
    .line 1833
    sub-long/2addr v2, v14

    .line 1834
    long-to-int v2, v2

    .line 1835
    const/4 v6, 0x1

    .line 1836
    invoke-interface {v1, v2, v6}, Lz0/p;->w(IZ)Z

    .line 1837
    .line 1838
    .line 1839
    :goto_26
    invoke-virtual {v0}, LT0/o;->f()V

    .line 1840
    .line 1841
    .line 1842
    goto/16 :goto_0

    .line 1843
    .line 1844
    :cond_4f
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 1845
    .line 1846
    .line 1847
    move-result-wide v2

    .line 1848
    iget v4, v0, LT0/o;->w:I

    .line 1849
    .line 1850
    int-to-long v11, v4

    .line 1851
    sub-long/2addr v2, v11

    .line 1852
    iget v4, v0, LT0/o;->u:I

    .line 1853
    .line 1854
    const v7, 0x6d646174

    .line 1855
    .line 1856
    .line 1857
    const v9, 0x6d6f6f66

    .line 1858
    .line 1859
    .line 1860
    if-eq v4, v9, :cond_50

    .line 1861
    .line 1862
    if-ne v4, v7, :cond_51

    .line 1863
    .line 1864
    :cond_50
    iget-boolean v4, v0, LT0/o;->M:Z

    .line 1865
    .line 1866
    if-nez v4, :cond_51

    .line 1867
    .line 1868
    iget-object v4, v0, LT0/o;->J:Lz0/q;

    .line 1869
    .line 1870
    new-instance v11, LB0/b;

    .line 1871
    .line 1872
    iget-wide v14, v0, LT0/o;->B:J

    .line 1873
    .line 1874
    invoke-direct {v11, v14, v15, v2, v3}, LB0/b;-><init>(JJ)V

    .line 1875
    .line 1876
    .line 1877
    invoke-interface {v4, v11}, Lz0/q;->o(Lz0/y;)V

    .line 1878
    .line 1879
    .line 1880
    const/4 v15, 0x1

    .line 1881
    iput-boolean v15, v0, LT0/o;->M:Z

    .line 1882
    .line 1883
    :cond_51
    iget v4, v0, LT0/o;->u:I

    .line 1884
    .line 1885
    if-ne v4, v9, :cond_52

    .line 1886
    .line 1887
    invoke-virtual {v10}, Landroid/util/SparseArray;->size()I

    .line 1888
    .line 1889
    .line 1890
    move-result v4

    .line 1891
    const/4 v11, 0x0

    .line 1892
    :goto_27
    if-ge v11, v4, :cond_52

    .line 1893
    .line 1894
    invoke-virtual {v10, v11}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1895
    .line 1896
    .line 1897
    move-result-object v12

    .line 1898
    check-cast v12, LT0/n;

    .line 1899
    .line 1900
    iget-object v12, v12, LT0/n;->b:LT0/z;

    .line 1901
    .line 1902
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1903
    .line 1904
    .line 1905
    iput-wide v2, v12, LT0/z;->c:J

    .line 1906
    .line 1907
    iput-wide v2, v12, LT0/z;->b:J

    .line 1908
    .line 1909
    add-int/lit8 v11, v11, 0x1

    .line 1910
    .line 1911
    goto :goto_27

    .line 1912
    :cond_52
    iget v4, v0, LT0/o;->u:I

    .line 1913
    .line 1914
    if-ne v4, v7, :cond_53

    .line 1915
    .line 1916
    const/4 v7, 0x0

    .line 1917
    iput-object v7, v0, LT0/o;->D:LT0/n;

    .line 1918
    .line 1919
    iget-wide v4, v0, LT0/o;->v:J

    .line 1920
    .line 1921
    add-long/2addr v2, v4

    .line 1922
    iput-wide v2, v0, LT0/o;->y:J

    .line 1923
    .line 1924
    move/from16 v2, v20

    .line 1925
    .line 1926
    iput v2, v0, LT0/o;->t:I

    .line 1927
    .line 1928
    goto/16 :goto_0

    .line 1929
    .line 1930
    :cond_53
    const v2, 0x6d6f6f76

    .line 1931
    .line 1932
    .line 1933
    const v3, 0x6d657461

    .line 1934
    .line 1935
    .line 1936
    if-eq v4, v2, :cond_5a

    .line 1937
    .line 1938
    const v2, 0x7472616b

    .line 1939
    .line 1940
    .line 1941
    if-eq v4, v2, :cond_5a

    .line 1942
    .line 1943
    const v2, 0x6d646961

    .line 1944
    .line 1945
    .line 1946
    if-eq v4, v2, :cond_5a

    .line 1947
    .line 1948
    const v2, 0x6d696e66

    .line 1949
    .line 1950
    .line 1951
    if-eq v4, v2, :cond_5a

    .line 1952
    .line 1953
    const v2, 0x7374626c

    .line 1954
    .line 1955
    .line 1956
    if-eq v4, v2, :cond_5a

    .line 1957
    .line 1958
    if-eq v4, v9, :cond_5a

    .line 1959
    .line 1960
    const v2, 0x74726166

    .line 1961
    .line 1962
    .line 1963
    if-eq v4, v2, :cond_5a

    .line 1964
    .line 1965
    const v2, 0x6d766578

    .line 1966
    .line 1967
    .line 1968
    if-eq v4, v2, :cond_5a

    .line 1969
    .line 1970
    const v2, 0x65647473

    .line 1971
    .line 1972
    .line 1973
    if-eq v4, v2, :cond_5a

    .line 1974
    .line 1975
    if-ne v4, v3, :cond_54

    .line 1976
    .line 1977
    goto/16 :goto_29

    .line 1978
    .line 1979
    :cond_54
    const v2, 0x68646c72    # 4.3148E24f

    .line 1980
    .line 1981
    .line 1982
    const-wide/32 v7, 0x7fffffff

    .line 1983
    .line 1984
    .line 1985
    if-eq v4, v2, :cond_57

    .line 1986
    .line 1987
    const v2, 0x6d646864

    .line 1988
    .line 1989
    .line 1990
    if-eq v4, v2, :cond_57

    .line 1991
    .line 1992
    const v2, 0x6d766864

    .line 1993
    .line 1994
    .line 1995
    if-eq v4, v2, :cond_57

    .line 1996
    .line 1997
    const v2, 0x73696478

    .line 1998
    .line 1999
    .line 2000
    if-eq v4, v2, :cond_57

    .line 2001
    .line 2002
    const v2, 0x73747364

    .line 2003
    .line 2004
    .line 2005
    if-eq v4, v2, :cond_57

    .line 2006
    .line 2007
    const v2, 0x73747473

    .line 2008
    .line 2009
    .line 2010
    if-eq v4, v2, :cond_57

    .line 2011
    .line 2012
    const v2, 0x63747473

    .line 2013
    .line 2014
    .line 2015
    if-eq v4, v2, :cond_57

    .line 2016
    .line 2017
    const v2, 0x73747363

    .line 2018
    .line 2019
    .line 2020
    if-eq v4, v2, :cond_57

    .line 2021
    .line 2022
    const v2, 0x7374737a

    .line 2023
    .line 2024
    .line 2025
    if-eq v4, v2, :cond_57

    .line 2026
    .line 2027
    const v2, 0x73747a32

    .line 2028
    .line 2029
    .line 2030
    if-eq v4, v2, :cond_57

    .line 2031
    .line 2032
    const v2, 0x7374636f

    .line 2033
    .line 2034
    .line 2035
    if-eq v4, v2, :cond_57

    .line 2036
    .line 2037
    const v2, 0x636f3634

    .line 2038
    .line 2039
    .line 2040
    if-eq v4, v2, :cond_57

    .line 2041
    .line 2042
    const v2, 0x73747373

    .line 2043
    .line 2044
    .line 2045
    if-eq v4, v2, :cond_57

    .line 2046
    .line 2047
    const v2, 0x74666474

    .line 2048
    .line 2049
    .line 2050
    if-eq v4, v2, :cond_57

    .line 2051
    .line 2052
    const v2, 0x74666864

    .line 2053
    .line 2054
    .line 2055
    if-eq v4, v2, :cond_57

    .line 2056
    .line 2057
    const v2, 0x746b6864

    .line 2058
    .line 2059
    .line 2060
    if-eq v4, v2, :cond_57

    .line 2061
    .line 2062
    const v2, 0x74726578

    .line 2063
    .line 2064
    .line 2065
    if-eq v4, v2, :cond_57

    .line 2066
    .line 2067
    const v2, 0x7472756e

    .line 2068
    .line 2069
    .line 2070
    if-eq v4, v2, :cond_57

    .line 2071
    .line 2072
    const v2, 0x70737368    # 3.013775E29f

    .line 2073
    .line 2074
    .line 2075
    if-eq v4, v2, :cond_57

    .line 2076
    .line 2077
    const v2, 0x7361697a

    .line 2078
    .line 2079
    .line 2080
    if-eq v4, v2, :cond_57

    .line 2081
    .line 2082
    const v2, 0x7361696f

    .line 2083
    .line 2084
    .line 2085
    if-eq v4, v2, :cond_57

    .line 2086
    .line 2087
    const v2, 0x73656e63

    .line 2088
    .line 2089
    .line 2090
    if-eq v4, v2, :cond_57

    .line 2091
    .line 2092
    const v2, 0x75756964

    .line 2093
    .line 2094
    .line 2095
    if-eq v4, v2, :cond_57

    .line 2096
    .line 2097
    const v2, 0x73626770

    .line 2098
    .line 2099
    .line 2100
    if-eq v4, v2, :cond_57

    .line 2101
    .line 2102
    const v2, 0x73677064

    .line 2103
    .line 2104
    .line 2105
    if-eq v4, v2, :cond_57

    .line 2106
    .line 2107
    const v2, 0x656c7374

    .line 2108
    .line 2109
    .line 2110
    if-eq v4, v2, :cond_57

    .line 2111
    .line 2112
    const v2, 0x6d656864

    .line 2113
    .line 2114
    .line 2115
    if-eq v4, v2, :cond_57

    .line 2116
    .line 2117
    const v2, 0x656d7367

    .line 2118
    .line 2119
    .line 2120
    if-eq v4, v2, :cond_57

    .line 2121
    .line 2122
    const v2, 0x75647461

    .line 2123
    .line 2124
    .line 2125
    if-eq v4, v2, :cond_57

    .line 2126
    .line 2127
    const v2, 0x6b657973

    .line 2128
    .line 2129
    .line 2130
    if-eq v4, v2, :cond_57

    .line 2131
    .line 2132
    const v2, 0x696c7374

    .line 2133
    .line 2134
    .line 2135
    if-ne v4, v2, :cond_55

    .line 2136
    .line 2137
    goto :goto_28

    .line 2138
    :cond_55
    iget-wide v2, v0, LT0/o;->v:J

    .line 2139
    .line 2140
    cmp-long v2, v2, v7

    .line 2141
    .line 2142
    if-gtz v2, :cond_56

    .line 2143
    .line 2144
    const/4 v2, 0x0

    .line 2145
    iput-object v2, v0, LT0/o;->x:LX/s;

    .line 2146
    .line 2147
    const/4 v2, 0x1

    .line 2148
    iput v2, v0, LT0/o;->t:I

    .line 2149
    .line 2150
    goto/16 :goto_0

    .line 2151
    .line 2152
    :cond_56
    const-string v1, "Skipping atom with length > 2147483647 (unsupported)."

    .line 2153
    .line 2154
    invoke-static {v1}, LU/H;->c(Ljava/lang/String;)LU/H;

    .line 2155
    .line 2156
    .line 2157
    move-result-object v1

    .line 2158
    throw v1

    .line 2159
    :cond_57
    :goto_28
    iget v2, v0, LT0/o;->w:I

    .line 2160
    .line 2161
    const/16 v4, 0x8

    .line 2162
    .line 2163
    if-ne v2, v4, :cond_59

    .line 2164
    .line 2165
    iget-wide v2, v0, LT0/o;->v:J

    .line 2166
    .line 2167
    cmp-long v2, v2, v7

    .line 2168
    .line 2169
    if-gtz v2, :cond_58

    .line 2170
    .line 2171
    new-instance v2, LX/s;

    .line 2172
    .line 2173
    iget-wide v7, v0, LT0/o;->v:J

    .line 2174
    .line 2175
    long-to-int v3, v7

    .line 2176
    invoke-direct {v2, v3}, LX/s;-><init>(I)V

    .line 2177
    .line 2178
    .line 2179
    iget-object v3, v6, LX/s;->a:[B

    .line 2180
    .line 2181
    iget-object v5, v2, LX/s;->a:[B

    .line 2182
    .line 2183
    const/4 v14, 0x0

    .line 2184
    invoke-static {v3, v14, v5, v14, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 2185
    .line 2186
    .line 2187
    iput-object v2, v0, LT0/o;->x:LX/s;

    .line 2188
    .line 2189
    const/4 v2, 0x1

    .line 2190
    iput v2, v0, LT0/o;->t:I

    .line 2191
    .line 2192
    goto/16 :goto_0

    .line 2193
    .line 2194
    :cond_58
    const-string v1, "Leaf atom with length > 2147483647 (unsupported)."

    .line 2195
    .line 2196
    invoke-static {v1}, LU/H;->c(Ljava/lang/String;)LU/H;

    .line 2197
    .line 2198
    .line 2199
    move-result-object v1

    .line 2200
    throw v1

    .line 2201
    :cond_59
    const-string v1, "Leaf atom defines extended atom size (unsupported)."

    .line 2202
    .line 2203
    invoke-static {v1}, LU/H;->c(Ljava/lang/String;)LU/H;

    .line 2204
    .line 2205
    .line 2206
    move-result-object v1

    .line 2207
    throw v1

    .line 2208
    :cond_5a
    :goto_29
    invoke-interface {v1}, Lz0/p;->getPosition()J

    .line 2209
    .line 2210
    .line 2211
    move-result-wide v6

    .line 2212
    iget-wide v9, v0, LT0/o;->v:J

    .line 2213
    .line 2214
    add-long/2addr v6, v9

    .line 2215
    const-wide/16 v11, 0x8

    .line 2216
    .line 2217
    sub-long/2addr v6, v11

    .line 2218
    iget v2, v0, LT0/o;->w:I

    .line 2219
    .line 2220
    int-to-long v11, v2

    .line 2221
    cmp-long v2, v9, v11

    .line 2222
    .line 2223
    if-eqz v2, :cond_5b

    .line 2224
    .line 2225
    iget v2, v0, LT0/o;->u:I

    .line 2226
    .line 2227
    if-ne v2, v3, :cond_5b

    .line 2228
    .line 2229
    const/16 v4, 0x8

    .line 2230
    .line 2231
    invoke-virtual {v8, v4}, LX/s;->J(I)V

    .line 2232
    .line 2233
    .line 2234
    iget-object v2, v8, LX/s;->a:[B

    .line 2235
    .line 2236
    const/4 v14, 0x0

    .line 2237
    invoke-interface {v1, v2, v14, v4}, Lz0/p;->D([BII)V

    .line 2238
    .line 2239
    .line 2240
    invoke-static {v8}, LT0/j;->a(LX/s;)V

    .line 2241
    .line 2242
    .line 2243
    iget v2, v8, LX/s;->b:I

    .line 2244
    .line 2245
    invoke-interface {v1, v2}, Lz0/p;->q(I)V

    .line 2246
    .line 2247
    .line 2248
    invoke-interface {v1}, Lz0/p;->p()V

    .line 2249
    .line 2250
    .line 2251
    :cond_5b
    new-instance v2, LY/d;

    .line 2252
    .line 2253
    iget v3, v0, LT0/o;->u:I

    .line 2254
    .line 2255
    invoke-direct {v2, v6, v7, v3}, LY/d;-><init>(JI)V

    .line 2256
    .line 2257
    .line 2258
    invoke-virtual {v5, v2}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 2259
    .line 2260
    .line 2261
    iget-wide v2, v0, LT0/o;->v:J

    .line 2262
    .line 2263
    iget v4, v0, LT0/o;->w:I

    .line 2264
    .line 2265
    int-to-long v4, v4

    .line 2266
    cmp-long v2, v2, v4

    .line 2267
    .line 2268
    if-nez v2, :cond_5c

    .line 2269
    .line 2270
    invoke-virtual {v0, v6, v7}, LT0/o;->j(J)V

    .line 2271
    .line 2272
    .line 2273
    goto/16 :goto_0

    .line 2274
    .line 2275
    :cond_5c
    invoke-virtual {v0}, LT0/o;->f()V

    .line 2276
    .line 2277
    .line 2278
    goto/16 :goto_0
.end method

.method public final e(Lz0/q;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LT0/o;->b:I

    .line 4
    .line 5
    and-int/lit8 v2, v1, 0x20

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    new-instance v2, LV/b;

    .line 10
    .line 11
    iget-object v3, v0, LT0/o;->a:LW0/j;

    .line 12
    .line 13
    move-object/from16 v4, p1

    .line 14
    .line 15
    invoke-direct {v2, v4, v3}, LV/b;-><init>(Lz0/q;LW0/j;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object/from16 v4, p1

    .line 20
    .line 21
    move-object v2, v4

    .line 22
    :goto_0
    iput-object v2, v0, LT0/o;->J:Lz0/q;

    .line 23
    .line 24
    invoke-virtual {v0}, LT0/o;->f()V

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x2

    .line 28
    new-array v2, v2, [Lz0/F;

    .line 29
    .line 30
    iput-object v2, v0, LT0/o;->K:[Lz0/F;

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    iget-object v4, v0, LT0/o;->q:Lz0/F;

    .line 34
    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    aput-object v4, v2, v3

    .line 38
    .line 39
    const/4 v4, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v4, v3

    .line 42
    :goto_1
    and-int/lit8 v1, v1, 0x4

    .line 43
    .line 44
    const/16 v5, 0x64

    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    add-int/lit8 v1, v4, 0x1

    .line 49
    .line 50
    iget-object v6, v0, LT0/o;->J:Lz0/q;

    .line 51
    .line 52
    const/4 v7, 0x5

    .line 53
    invoke-interface {v6, v5, v7}, Lz0/q;->u(II)Lz0/F;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    aput-object v5, v2, v4

    .line 58
    .line 59
    const/16 v5, 0x65

    .line 60
    .line 61
    move v4, v1

    .line 62
    :cond_2
    iget-object v1, v0, LT0/o;->K:[Lz0/F;

    .line 63
    .line 64
    invoke-static {v4, v1}, LX/G;->O(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, [Lz0/F;

    .line 69
    .line 70
    iput-object v1, v0, LT0/o;->K:[Lz0/F;

    .line 71
    .line 72
    array-length v2, v1

    .line 73
    move v4, v3

    .line 74
    :goto_2
    if-ge v4, v2, :cond_3

    .line 75
    .line 76
    aget-object v6, v1, v4

    .line 77
    .line 78
    sget-object v7, LT0/o;->Q:LU/p;

    .line 79
    .line 80
    invoke-interface {v6, v7}, Lz0/F;->a(LU/p;)V

    .line 81
    .line 82
    .line 83
    add-int/lit8 v4, v4, 0x1

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_3
    iget-object v1, v0, LT0/o;->d:Ljava/util/List;

    .line 87
    .line 88
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    new-array v2, v2, [Lz0/F;

    .line 93
    .line 94
    iput-object v2, v0, LT0/o;->L:[Lz0/F;

    .line 95
    .line 96
    move v2, v3

    .line 97
    :goto_3
    iget-object v4, v0, LT0/o;->L:[Lz0/F;

    .line 98
    .line 99
    array-length v4, v4

    .line 100
    if-ge v2, v4, :cond_4

    .line 101
    .line 102
    iget-object v4, v0, LT0/o;->J:Lz0/q;

    .line 103
    .line 104
    add-int/lit8 v6, v5, 0x1

    .line 105
    .line 106
    const/4 v7, 0x3

    .line 107
    invoke-interface {v4, v5, v7}, Lz0/q;->u(II)Lz0/F;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    check-cast v5, LU/p;

    .line 116
    .line 117
    invoke-interface {v4, v5}, Lz0/F;->a(LU/p;)V

    .line 118
    .line 119
    .line 120
    iget-object v5, v0, LT0/o;->L:[Lz0/F;

    .line 121
    .line 122
    aput-object v4, v5, v2

    .line 123
    .line 124
    add-int/lit8 v2, v2, 0x1

    .line 125
    .line 126
    move v5, v6

    .line 127
    goto :goto_3

    .line 128
    :cond_4
    iget-object v1, v0, LT0/o;->c:LT0/x;

    .line 129
    .line 130
    if-eqz v1, :cond_9

    .line 131
    .line 132
    iget-object v2, v1, LT0/x;->g:LU/p;

    .line 133
    .line 134
    invoke-virtual {v2}, LU/p;->a()LU/o;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    iget-object v2, v2, LU/p;->n:Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {v2}, LU/G;->m(Ljava/lang/String;)Z

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    if-eqz v5, :cond_5

    .line 145
    .line 146
    const-string v2, "video/mp4"

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_5
    invoke-static {v2}, LU/G;->i(Ljava/lang/String;)Z

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    if-eqz v5, :cond_6

    .line 154
    .line 155
    const-string v2, "audio/mp4"

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_6
    invoke-static {v2}, LU/G;->k(Ljava/lang/String;)Z

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-eqz v5, :cond_8

    .line 163
    .line 164
    const-string v5, "image/heic"

    .line 165
    .line 166
    invoke-static {v2, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    if-eqz v5, :cond_7

    .line 171
    .line 172
    const-string v2, "image/heif"

    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_7
    const-string v5, "image/avif"

    .line 176
    .line 177
    invoke-static {v2, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-eqz v2, :cond_8

    .line 182
    .line 183
    move-object v2, v5

    .line 184
    goto :goto_4

    .line 185
    :cond_8
    const-string v2, "application/mp4"

    .line 186
    .line 187
    :goto_4
    invoke-static {v2}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    iput-object v2, v4, LU/o;->l:Ljava/lang/String;

    .line 192
    .line 193
    new-instance v2, LT0/n;

    .line 194
    .line 195
    iget-object v5, v0, LT0/o;->J:Lz0/q;

    .line 196
    .line 197
    iget v1, v1, LT0/x;->b:I

    .line 198
    .line 199
    invoke-interface {v5, v3, v1}, Lz0/q;->u(II)Lz0/F;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    new-instance v5, LT0/A;

    .line 204
    .line 205
    new-array v7, v3, [J

    .line 206
    .line 207
    new-array v8, v3, [I

    .line 208
    .line 209
    new-array v10, v3, [J

    .line 210
    .line 211
    new-array v11, v3, [I

    .line 212
    .line 213
    new-array v12, v3, [I

    .line 214
    .line 215
    const-wide/16 v14, 0x0

    .line 216
    .line 217
    const/16 v16, 0x0

    .line 218
    .line 219
    iget-object v6, v0, LT0/o;->c:LT0/x;

    .line 220
    .line 221
    const/4 v9, 0x0

    .line 222
    const/4 v13, 0x0

    .line 223
    invoke-direct/range {v5 .. v16}, LT0/A;-><init>(LT0/x;[J[II[J[I[IZJI)V

    .line 224
    .line 225
    .line 226
    new-instance v6, LT0/k;

    .line 227
    .line 228
    invoke-direct {v6, v3, v3, v3, v3}, LT0/k;-><init>(IIII)V

    .line 229
    .line 230
    .line 231
    new-instance v7, LU/p;

    .line 232
    .line 233
    invoke-direct {v7, v4}, LU/p;-><init>(LU/o;)V

    .line 234
    .line 235
    .line 236
    invoke-direct {v2, v1, v5, v6, v7}, LT0/n;-><init>(Lz0/F;LT0/A;LT0/k;LU/p;)V

    .line 237
    .line 238
    .line 239
    iget-object v1, v0, LT0/o;->e:Landroid/util/SparseArray;

    .line 240
    .line 241
    invoke-virtual {v1, v3, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    iget-object v1, v0, LT0/o;->J:Lz0/q;

    .line 245
    .line 246
    invoke-interface {v1}, Lz0/q;->f()V

    .line 247
    .line 248
    .line 249
    :cond_9
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LT0/o;->t:I

    .line 3
    .line 4
    iput v0, p0, LT0/o;->w:I

    .line 5
    .line 6
    return-void
.end method

.method public final j(J)V
    .locals 55

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    :cond_0
    :goto_0
    iget-object v1, v0, LT0/o;->n:Ljava/util/ArrayDeque;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_60

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, LY/d;

    .line 16
    .line 17
    iget-wide v2, v2, LY/d;->m:J

    .line 18
    .line 19
    cmp-long v2, v2, p1

    .line 20
    .line 21
    if-nez v2, :cond_60

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    move-object v3, v2

    .line 28
    check-cast v3, LY/d;

    .line 29
    .line 30
    iget v2, v3, LY/f;->l:I

    .line 31
    .line 32
    iget-object v4, v3, LY/d;->o:Ljava/util/ArrayList;

    .line 33
    .line 34
    iget-object v5, v3, LY/d;->n:Ljava/util/ArrayList;

    .line 35
    .line 36
    const v6, 0x6d6f6f76

    .line 37
    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    iget v8, v0, LT0/o;->b:I

    .line 41
    .line 42
    const/16 v10, 0xc

    .line 43
    .line 44
    iget-object v11, v0, LT0/o;->c:LT0/x;

    .line 45
    .line 46
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    iget-object v14, v0, LT0/o;->e:Landroid/util/SparseArray;

    .line 52
    .line 53
    if-ne v2, v6, :cond_10

    .line 54
    .line 55
    if-nez v11, :cond_1

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const/4 v1, 0x0

    .line 60
    :goto_1
    const-string v2, "Unexpected moov box."

    .line 61
    .line 62
    invoke-static {v2, v1}, La/a;->t(Ljava/lang/String;Z)V

    .line 63
    .line 64
    .line 65
    move-object v6, v7

    .line 66
    invoke-static {v5}, LT0/o;->g(Ljava/util/List;)LU/l;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    const v1, 0x6d766578

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3, v1}, LY/d;->e(I)LY/d;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    iget-object v1, v1, LY/d;->n:Ljava/util/ArrayList;

    .line 81
    .line 82
    new-instance v2, Landroid/util/SparseArray;

    .line 83
    .line 84
    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    move-object v15, v6

    .line 92
    move-wide/from16 v5, v16

    .line 93
    .line 94
    const/4 v11, 0x0

    .line 95
    :goto_2
    if-ge v11, v4, :cond_5

    .line 96
    .line 97
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v16

    .line 101
    move-object/from16 v15, v16

    .line 102
    .line 103
    check-cast v15, LY/e;

    .line 104
    .line 105
    const/16 v19, 0x0

    .line 106
    .line 107
    iget v12, v15, LY/f;->l:I

    .line 108
    .line 109
    iget-object v15, v15, LY/e;->m:LX/s;

    .line 110
    .line 111
    const/16 v20, 0x1

    .line 112
    .line 113
    const v13, 0x74726578

    .line 114
    .line 115
    .line 116
    if-ne v12, v13, :cond_2

    .line 117
    .line 118
    invoke-virtual {v15, v10}, LX/s;->M(I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v15}, LX/s;->m()I

    .line 122
    .line 123
    .line 124
    move-result v12

    .line 125
    invoke-virtual {v15}, LX/s;->m()I

    .line 126
    .line 127
    .line 128
    move-result v13

    .line 129
    add-int/lit8 v13, v13, -0x1

    .line 130
    .line 131
    invoke-virtual {v15}, LX/s;->m()I

    .line 132
    .line 133
    .line 134
    move-result v10

    .line 135
    invoke-virtual {v15}, LX/s;->m()I

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    invoke-virtual {v15}, LX/s;->m()I

    .line 140
    .line 141
    .line 142
    move-result v15

    .line 143
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v12

    .line 147
    move-object/from16 v23, v1

    .line 148
    .line 149
    new-instance v1, LT0/k;

    .line 150
    .line 151
    invoke-direct {v1, v13, v10, v9, v15}, LT0/k;-><init>(IIII)V

    .line 152
    .line 153
    .line 154
    invoke-static {v12, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    iget-object v9, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v9, Ljava/lang/Integer;

    .line 161
    .line 162
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 163
    .line 164
    .line 165
    move-result v9

    .line 166
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v1, LT0/k;

    .line 169
    .line 170
    invoke-virtual {v2, v9, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_2
    move-object/from16 v23, v1

    .line 175
    .line 176
    const v1, 0x6d656864

    .line 177
    .line 178
    .line 179
    if-ne v12, v1, :cond_4

    .line 180
    .line 181
    const/16 v1, 0x8

    .line 182
    .line 183
    invoke-virtual {v15, v1}, LX/s;->M(I)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v15}, LX/s;->m()I

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    invoke-static {v1}, LT0/j;->e(I)I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-nez v1, :cond_3

    .line 195
    .line 196
    invoke-virtual {v15}, LX/s;->B()J

    .line 197
    .line 198
    .line 199
    move-result-wide v5

    .line 200
    goto :goto_3

    .line 201
    :cond_3
    invoke-virtual {v15}, LX/s;->F()J

    .line 202
    .line 203
    .line 204
    move-result-wide v5

    .line 205
    :cond_4
    :goto_3
    add-int/lit8 v11, v11, 0x1

    .line 206
    .line 207
    move-object/from16 v1, v23

    .line 208
    .line 209
    const/16 v10, 0xc

    .line 210
    .line 211
    const/4 v15, 0x0

    .line 212
    goto :goto_2

    .line 213
    :cond_5
    const/16 v19, 0x0

    .line 214
    .line 215
    const/16 v20, 0x1

    .line 216
    .line 217
    const v1, 0x6d657461

    .line 218
    .line 219
    .line 220
    invoke-virtual {v3, v1}, LY/d;->e(I)LY/d;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    if-eqz v1, :cond_6

    .line 225
    .line 226
    invoke-static {v1}, LT0/j;->f(LY/d;)LU/F;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    goto :goto_4

    .line 231
    :cond_6
    const/4 v1, 0x0

    .line 232
    :goto_4
    new-instance v4, Lz0/u;

    .line 233
    .line 234
    invoke-direct {v4}, Lz0/u;-><init>()V

    .line 235
    .line 236
    .line 237
    const v9, 0x75647461

    .line 238
    .line 239
    .line 240
    invoke-virtual {v3, v9}, LY/d;->f(I)LY/e;

    .line 241
    .line 242
    .line 243
    move-result-object v9

    .line 244
    if-eqz v9, :cond_7

    .line 245
    .line 246
    invoke-static {v9}, LT0/j;->k(LY/e;)LU/F;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    invoke-virtual {v4, v9}, Lz0/u;->b(LU/F;)V

    .line 251
    .line 252
    .line 253
    move-object v12, v9

    .line 254
    goto :goto_5

    .line 255
    :cond_7
    const/4 v12, 0x0

    .line 256
    :goto_5
    new-instance v13, LU/F;

    .line 257
    .line 258
    const v9, 0x6d766864

    .line 259
    .line 260
    .line 261
    invoke-virtual {v3, v9}, LY/d;->f(I)LY/e;

    .line 262
    .line 263
    .line 264
    move-result-object v9

    .line 265
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 266
    .line 267
    .line 268
    iget-object v9, v9, LY/e;->m:LX/s;

    .line 269
    .line 270
    invoke-static {v9}, LT0/j;->g(LX/s;)LY/h;

    .line 271
    .line 272
    .line 273
    move-result-object v9

    .line 274
    move/from16 v10, v20

    .line 275
    .line 276
    new-array v11, v10, [LU/E;

    .line 277
    .line 278
    aput-object v9, v11, v19

    .line 279
    .line 280
    invoke-direct {v13, v11}, LU/F;-><init>([LU/E;)V

    .line 281
    .line 282
    .line 283
    and-int/lit8 v8, v8, 0x10

    .line 284
    .line 285
    if-eqz v8, :cond_8

    .line 286
    .line 287
    const/4 v8, 0x1

    .line 288
    goto :goto_6

    .line 289
    :cond_8
    move/from16 v8, v19

    .line 290
    .line 291
    :goto_6
    new-instance v10, LT0/l;

    .line 292
    .line 293
    invoke-direct {v10, v0}, LT0/l;-><init>(LT0/o;)V

    .line 294
    .line 295
    .line 296
    const/4 v11, 0x0

    .line 297
    const/4 v9, 0x0

    .line 298
    invoke-static/range {v3 .. v11}, LT0/j;->j(LY/d;Lz0/u;JLU/l;ZZLu2/d;Z)Ljava/util/ArrayList;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 303
    .line 304
    .line 305
    move-result v5

    .line 306
    invoke-virtual {v14}, Landroid/util/SparseArray;->size()I

    .line 307
    .line 308
    .line 309
    move-result v6

    .line 310
    if-nez v6, :cond_d

    .line 311
    .line 312
    invoke-static {v3}, LT0/w;->b(Ljava/util/ArrayList;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v6

    .line 316
    move/from16 v7, v19

    .line 317
    .line 318
    :goto_7
    if-ge v7, v5, :cond_c

    .line 319
    .line 320
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v8

    .line 324
    check-cast v8, LT0/A;

    .line 325
    .line 326
    iget-object v9, v8, LT0/A;->a:LT0/x;

    .line 327
    .line 328
    iget-object v10, v0, LT0/o;->J:Lz0/q;

    .line 329
    .line 330
    iget v11, v9, LT0/x;->b:I

    .line 331
    .line 332
    iget v15, v9, LT0/x;->a:I

    .line 333
    .line 334
    move-object/from16 v16, v6

    .line 335
    .line 336
    iget-object v6, v9, LT0/x;->g:LU/p;

    .line 337
    .line 338
    move-object/from16 v17, v8

    .line 339
    .line 340
    iget-wide v8, v9, LT0/x;->e:J

    .line 341
    .line 342
    invoke-interface {v10, v7, v11}, Lz0/q;->u(II)Lz0/F;

    .line 343
    .line 344
    .line 345
    move-result-object v10

    .line 346
    invoke-interface {v10, v8, v9}, Lz0/F;->f(J)V

    .line 347
    .line 348
    .line 349
    move/from16 v18, v7

    .line 350
    .line 351
    invoke-virtual {v6}, LU/p;->a()LU/o;

    .line 352
    .line 353
    .line 354
    move-result-object v7

    .line 355
    move-object/from16 v21, v3

    .line 356
    .line 357
    invoke-static/range {v16 .. v16}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    iput-object v3, v7, LU/o;->l:Ljava/lang/String;

    .line 362
    .line 363
    const/4 v3, 0x1

    .line 364
    if-ne v11, v3, :cond_9

    .line 365
    .line 366
    iget v3, v4, Lz0/u;->a:I

    .line 367
    .line 368
    move/from16 v22, v5

    .line 369
    .line 370
    const/4 v5, -0x1

    .line 371
    move-wide/from16 v23, v8

    .line 372
    .line 373
    if-eq v3, v5, :cond_a

    .line 374
    .line 375
    iget v8, v4, Lz0/u;->b:I

    .line 376
    .line 377
    if-eq v8, v5, :cond_a

    .line 378
    .line 379
    iput v3, v7, LU/o;->H:I

    .line 380
    .line 381
    iput v8, v7, LU/o;->I:I

    .line 382
    .line 383
    goto :goto_8

    .line 384
    :cond_9
    move/from16 v22, v5

    .line 385
    .line 386
    move-wide/from16 v23, v8

    .line 387
    .line 388
    :cond_a
    :goto_8
    iget-object v3, v6, LU/p;->l:LU/F;

    .line 389
    .line 390
    filled-new-array {v12, v13}, [LU/F;

    .line 391
    .line 392
    .line 393
    move-result-object v5

    .line 394
    invoke-static {v11, v1, v7, v3, v5}, LT0/w;->k(ILU/F;LU/o;LU/F;[LU/F;)V

    .line 395
    .line 396
    .line 397
    new-instance v3, LT0/n;

    .line 398
    .line 399
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 400
    .line 401
    .line 402
    move-result v5

    .line 403
    const/4 v6, 0x1

    .line 404
    if-ne v5, v6, :cond_b

    .line 405
    .line 406
    move/from16 v5, v19

    .line 407
    .line 408
    invoke-virtual {v2, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v6

    .line 412
    check-cast v6, LT0/k;

    .line 413
    .line 414
    goto :goto_9

    .line 415
    :cond_b
    invoke-virtual {v2, v15}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v5

    .line 419
    move-object v6, v5

    .line 420
    check-cast v6, LT0/k;

    .line 421
    .line 422
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 423
    .line 424
    .line 425
    :goto_9
    new-instance v5, LU/p;

    .line 426
    .line 427
    invoke-direct {v5, v7}, LU/p;-><init>(LU/o;)V

    .line 428
    .line 429
    .line 430
    move-object/from16 v8, v17

    .line 431
    .line 432
    invoke-direct {v3, v10, v8, v6, v5}, LT0/n;-><init>(Lz0/F;LT0/A;LT0/k;LU/p;)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v14, v15, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 436
    .line 437
    .line 438
    iget-wide v5, v0, LT0/o;->B:J

    .line 439
    .line 440
    move-wide/from16 v7, v23

    .line 441
    .line 442
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 443
    .line 444
    .line 445
    move-result-wide v5

    .line 446
    iput-wide v5, v0, LT0/o;->B:J

    .line 447
    .line 448
    add-int/lit8 v7, v18, 0x1

    .line 449
    .line 450
    move-object/from16 v6, v16

    .line 451
    .line 452
    move-object/from16 v3, v21

    .line 453
    .line 454
    move/from16 v5, v22

    .line 455
    .line 456
    const/16 v19, 0x0

    .line 457
    .line 458
    goto/16 :goto_7

    .line 459
    .line 460
    :cond_c
    iget-object v1, v0, LT0/o;->J:Lz0/q;

    .line 461
    .line 462
    invoke-interface {v1}, Lz0/q;->f()V

    .line 463
    .line 464
    .line 465
    goto/16 :goto_0

    .line 466
    .line 467
    :cond_d
    move-object/from16 v21, v3

    .line 468
    .line 469
    move/from16 v22, v5

    .line 470
    .line 471
    invoke-virtual {v14}, Landroid/util/SparseArray;->size()I

    .line 472
    .line 473
    .line 474
    move-result v1

    .line 475
    move/from16 v3, v22

    .line 476
    .line 477
    if-ne v1, v3, :cond_e

    .line 478
    .line 479
    const/4 v1, 0x1

    .line 480
    goto :goto_a

    .line 481
    :cond_e
    const/4 v1, 0x0

    .line 482
    :goto_a
    invoke-static {v1}, La/a;->u(Z)V

    .line 483
    .line 484
    .line 485
    const/4 v1, 0x0

    .line 486
    :goto_b
    if-ge v1, v3, :cond_0

    .line 487
    .line 488
    move-object/from16 v4, v21

    .line 489
    .line 490
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v5

    .line 494
    check-cast v5, LT0/A;

    .line 495
    .line 496
    iget-object v6, v5, LT0/A;->a:LT0/x;

    .line 497
    .line 498
    iget v7, v6, LT0/x;->a:I

    .line 499
    .line 500
    invoke-virtual {v14, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v7

    .line 504
    check-cast v7, LT0/n;

    .line 505
    .line 506
    iget v6, v6, LT0/x;->a:I

    .line 507
    .line 508
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 509
    .line 510
    .line 511
    move-result v8

    .line 512
    const/4 v10, 0x1

    .line 513
    if-ne v8, v10, :cond_f

    .line 514
    .line 515
    const/4 v8, 0x0

    .line 516
    invoke-virtual {v2, v8}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v6

    .line 520
    check-cast v6, LT0/k;

    .line 521
    .line 522
    goto :goto_c

    .line 523
    :cond_f
    invoke-virtual {v2, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v6

    .line 527
    check-cast v6, LT0/k;

    .line 528
    .line 529
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 530
    .line 531
    .line 532
    :goto_c
    iput-object v5, v7, LT0/n;->d:LT0/A;

    .line 533
    .line 534
    iput-object v6, v7, LT0/n;->e:LT0/k;

    .line 535
    .line 536
    iget-object v5, v7, LT0/n;->a:Lz0/F;

    .line 537
    .line 538
    iget-object v6, v7, LT0/n;->j:LU/p;

    .line 539
    .line 540
    invoke-interface {v5, v6}, Lz0/F;->a(LU/p;)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v7}, LT0/n;->e()V

    .line 544
    .line 545
    .line 546
    add-int/lit8 v1, v1, 0x1

    .line 547
    .line 548
    move-object/from16 v21, v4

    .line 549
    .line 550
    goto :goto_b

    .line 551
    :cond_10
    const v6, 0x6d6f6f66

    .line 552
    .line 553
    .line 554
    if-ne v2, v6, :cond_5f

    .line 555
    .line 556
    if-eqz v11, :cond_11

    .line 557
    .line 558
    const/4 v10, 0x1

    .line 559
    goto :goto_d

    .line 560
    :cond_11
    const/4 v10, 0x0

    .line 561
    :goto_d
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 562
    .line 563
    .line 564
    move-result v1

    .line 565
    const/4 v2, 0x0

    .line 566
    :goto_e
    if-ge v2, v1, :cond_58

    .line 567
    .line 568
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    move-result-object v3

    .line 572
    check-cast v3, LY/d;

    .line 573
    .line 574
    iget v6, v3, LY/f;->l:I

    .line 575
    .line 576
    const v7, 0x74726166

    .line 577
    .line 578
    .line 579
    if-ne v6, v7, :cond_57

    .line 580
    .line 581
    const v6, 0x74666864

    .line 582
    .line 583
    .line 584
    invoke-virtual {v3, v6}, LY/d;->f(I)LY/e;

    .line 585
    .line 586
    .line 587
    move-result-object v6

    .line 588
    iget-object v7, v3, LY/d;->n:Ljava/util/ArrayList;

    .line 589
    .line 590
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 591
    .line 592
    .line 593
    iget-object v6, v6, LY/e;->m:LX/s;

    .line 594
    .line 595
    const/16 v9, 0x8

    .line 596
    .line 597
    invoke-virtual {v6, v9}, LX/s;->M(I)V

    .line 598
    .line 599
    .line 600
    invoke-virtual {v6}, LX/s;->m()I

    .line 601
    .line 602
    .line 603
    move-result v9

    .line 604
    sget-object v11, LT0/j;->a:[B

    .line 605
    .line 606
    invoke-virtual {v6}, LX/s;->m()I

    .line 607
    .line 608
    .line 609
    move-result v11

    .line 610
    if-eqz v10, :cond_12

    .line 611
    .line 612
    const/4 v12, 0x0

    .line 613
    invoke-virtual {v14, v12}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 614
    .line 615
    .line 616
    move-result-object v11

    .line 617
    :goto_f
    check-cast v11, LT0/n;

    .line 618
    .line 619
    goto :goto_10

    .line 620
    :cond_12
    invoke-virtual {v14, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v11

    .line 624
    goto :goto_f

    .line 625
    :goto_10
    if-nez v11, :cond_13

    .line 626
    .line 627
    move v13, v1

    .line 628
    move v15, v2

    .line 629
    move-object/from16 v23, v4

    .line 630
    .line 631
    move-object/from16 v24, v5

    .line 632
    .line 633
    const/4 v11, 0x0

    .line 634
    goto :goto_16

    .line 635
    :cond_13
    iget-object v12, v11, LT0/n;->b:LT0/z;

    .line 636
    .line 637
    and-int/lit8 v13, v9, 0x1

    .line 638
    .line 639
    if-eqz v13, :cond_14

    .line 640
    .line 641
    move v13, v1

    .line 642
    move v15, v2

    .line 643
    invoke-virtual {v6}, LX/s;->F()J

    .line 644
    .line 645
    .line 646
    move-result-wide v1

    .line 647
    iput-wide v1, v12, LT0/z;->b:J

    .line 648
    .line 649
    iput-wide v1, v12, LT0/z;->c:J

    .line 650
    .line 651
    goto :goto_11

    .line 652
    :cond_14
    move v13, v1

    .line 653
    move v15, v2

    .line 654
    :goto_11
    iget-object v1, v11, LT0/n;->e:LT0/k;

    .line 655
    .line 656
    and-int/lit8 v2, v9, 0x2

    .line 657
    .line 658
    if-eqz v2, :cond_15

    .line 659
    .line 660
    invoke-virtual {v6}, LX/s;->m()I

    .line 661
    .line 662
    .line 663
    move-result v2

    .line 664
    const/16 v20, 0x1

    .line 665
    .line 666
    add-int/lit8 v2, v2, -0x1

    .line 667
    .line 668
    goto :goto_12

    .line 669
    :cond_15
    iget v2, v1, LT0/k;->a:I

    .line 670
    .line 671
    :goto_12
    and-int/lit8 v23, v9, 0x8

    .line 672
    .line 673
    if-eqz v23, :cond_16

    .line 674
    .line 675
    invoke-virtual {v6}, LX/s;->m()I

    .line 676
    .line 677
    .line 678
    move-result v23

    .line 679
    move/from16 v54, v23

    .line 680
    .line 681
    move-object/from16 v23, v4

    .line 682
    .line 683
    move/from16 v4, v54

    .line 684
    .line 685
    goto :goto_13

    .line 686
    :cond_16
    move-object/from16 v23, v4

    .line 687
    .line 688
    iget v4, v1, LT0/k;->b:I

    .line 689
    .line 690
    :goto_13
    and-int/lit8 v24, v9, 0x10

    .line 691
    .line 692
    if-eqz v24, :cond_17

    .line 693
    .line 694
    invoke-virtual {v6}, LX/s;->m()I

    .line 695
    .line 696
    .line 697
    move-result v24

    .line 698
    move/from16 v54, v24

    .line 699
    .line 700
    move-object/from16 v24, v5

    .line 701
    .line 702
    move/from16 v5, v54

    .line 703
    .line 704
    goto :goto_14

    .line 705
    :cond_17
    move-object/from16 v24, v5

    .line 706
    .line 707
    iget v5, v1, LT0/k;->c:I

    .line 708
    .line 709
    :goto_14
    and-int/lit8 v9, v9, 0x20

    .line 710
    .line 711
    if-eqz v9, :cond_18

    .line 712
    .line 713
    invoke-virtual {v6}, LX/s;->m()I

    .line 714
    .line 715
    .line 716
    move-result v1

    .line 717
    goto :goto_15

    .line 718
    :cond_18
    iget v1, v1, LT0/k;->d:I

    .line 719
    .line 720
    :goto_15
    new-instance v6, LT0/k;

    .line 721
    .line 722
    invoke-direct {v6, v2, v4, v5, v1}, LT0/k;-><init>(IIII)V

    .line 723
    .line 724
    .line 725
    iput-object v6, v12, LT0/z;->a:LT0/k;

    .line 726
    .line 727
    :goto_16
    if-nez v11, :cond_1a

    .line 728
    .line 729
    move/from16 v50, v8

    .line 730
    .line 731
    const/16 v9, 0xc

    .line 732
    .line 733
    :cond_19
    const/16 v8, 0x8

    .line 734
    .line 735
    goto/16 :goto_40

    .line 736
    .line 737
    :cond_1a
    iget-object v1, v11, LT0/n;->b:LT0/z;

    .line 738
    .line 739
    iget-wide v4, v1, LT0/z;->p:J

    .line 740
    .line 741
    iget-boolean v2, v1, LT0/z;->q:Z

    .line 742
    .line 743
    invoke-virtual {v11}, LT0/n;->e()V

    .line 744
    .line 745
    .line 746
    const/4 v6, 0x1

    .line 747
    iput-boolean v6, v11, LT0/n;->m:Z

    .line 748
    .line 749
    const v9, 0x74666474

    .line 750
    .line 751
    .line 752
    invoke-virtual {v3, v9}, LY/d;->f(I)LY/e;

    .line 753
    .line 754
    .line 755
    move-result-object v9

    .line 756
    if-eqz v9, :cond_1c

    .line 757
    .line 758
    and-int/lit8 v12, v8, 0x2

    .line 759
    .line 760
    if-nez v12, :cond_1c

    .line 761
    .line 762
    iget-object v2, v9, LY/e;->m:LX/s;

    .line 763
    .line 764
    const/16 v9, 0x8

    .line 765
    .line 766
    invoke-virtual {v2, v9}, LX/s;->M(I)V

    .line 767
    .line 768
    .line 769
    invoke-virtual {v2}, LX/s;->m()I

    .line 770
    .line 771
    .line 772
    move-result v4

    .line 773
    invoke-static {v4}, LT0/j;->e(I)I

    .line 774
    .line 775
    .line 776
    move-result v4

    .line 777
    if-ne v4, v6, :cond_1b

    .line 778
    .line 779
    invoke-virtual {v2}, LX/s;->F()J

    .line 780
    .line 781
    .line 782
    move-result-wide v4

    .line 783
    goto :goto_17

    .line 784
    :cond_1b
    invoke-virtual {v2}, LX/s;->B()J

    .line 785
    .line 786
    .line 787
    move-result-wide v4

    .line 788
    :goto_17
    iput-wide v4, v1, LT0/z;->p:J

    .line 789
    .line 790
    iput-boolean v6, v1, LT0/z;->q:Z

    .line 791
    .line 792
    goto :goto_18

    .line 793
    :cond_1c
    iput-wide v4, v1, LT0/z;->p:J

    .line 794
    .line 795
    iput-boolean v2, v1, LT0/z;->q:Z

    .line 796
    .line 797
    :goto_18
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 798
    .line 799
    .line 800
    move-result v2

    .line 801
    const/4 v4, 0x0

    .line 802
    const/4 v5, 0x0

    .line 803
    const/4 v6, 0x0

    .line 804
    :goto_19
    const v9, 0x7472756e

    .line 805
    .line 806
    .line 807
    if-ge v4, v2, :cond_1e

    .line 808
    .line 809
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 810
    .line 811
    .line 812
    move-result-object v12

    .line 813
    check-cast v12, LY/e;

    .line 814
    .line 815
    move/from16 v25, v4

    .line 816
    .line 817
    iget v4, v12, LY/f;->l:I

    .line 818
    .line 819
    if-ne v4, v9, :cond_1d

    .line 820
    .line 821
    iget-object v4, v12, LY/e;->m:LX/s;

    .line 822
    .line 823
    const/16 v9, 0xc

    .line 824
    .line 825
    invoke-virtual {v4, v9}, LX/s;->M(I)V

    .line 826
    .line 827
    .line 828
    invoke-virtual {v4}, LX/s;->D()I

    .line 829
    .line 830
    .line 831
    move-result v4

    .line 832
    if-lez v4, :cond_1d

    .line 833
    .line 834
    add-int/2addr v6, v4

    .line 835
    add-int/lit8 v5, v5, 0x1

    .line 836
    .line 837
    :cond_1d
    add-int/lit8 v4, v25, 0x1

    .line 838
    .line 839
    goto :goto_19

    .line 840
    :cond_1e
    const/4 v12, 0x0

    .line 841
    iput v12, v11, LT0/n;->h:I

    .line 842
    .line 843
    iput v12, v11, LT0/n;->g:I

    .line 844
    .line 845
    iput v12, v11, LT0/n;->f:I

    .line 846
    .line 847
    iput v5, v1, LT0/z;->d:I

    .line 848
    .line 849
    iput v6, v1, LT0/z;->e:I

    .line 850
    .line 851
    iget-object v4, v1, LT0/z;->g:[I

    .line 852
    .line 853
    array-length v4, v4

    .line 854
    if-ge v4, v5, :cond_1f

    .line 855
    .line 856
    new-array v4, v5, [J

    .line 857
    .line 858
    iput-object v4, v1, LT0/z;->f:[J

    .line 859
    .line 860
    new-array v4, v5, [I

    .line 861
    .line 862
    iput-object v4, v1, LT0/z;->g:[I

    .line 863
    .line 864
    :cond_1f
    iget-object v4, v1, LT0/z;->h:[I

    .line 865
    .line 866
    array-length v4, v4

    .line 867
    if-ge v4, v6, :cond_20

    .line 868
    .line 869
    mul-int/lit8 v6, v6, 0x7d

    .line 870
    .line 871
    div-int/lit8 v6, v6, 0x64

    .line 872
    .line 873
    new-array v4, v6, [I

    .line 874
    .line 875
    iput-object v4, v1, LT0/z;->h:[I

    .line 876
    .line 877
    new-array v4, v6, [J

    .line 878
    .line 879
    iput-object v4, v1, LT0/z;->i:[J

    .line 880
    .line 881
    new-array v4, v6, [Z

    .line 882
    .line 883
    iput-object v4, v1, LT0/z;->j:[Z

    .line 884
    .line 885
    new-array v4, v6, [Z

    .line 886
    .line 887
    iput-object v4, v1, LT0/z;->l:[Z

    .line 888
    .line 889
    :cond_20
    const/4 v4, 0x0

    .line 890
    const/4 v5, 0x0

    .line 891
    const/4 v6, 0x0

    .line 892
    :goto_1a
    const-wide/16 v25, 0x0

    .line 893
    .line 894
    const/16 v27, 0x10

    .line 895
    .line 896
    if-ge v4, v2, :cond_38

    .line 897
    .line 898
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 899
    .line 900
    .line 901
    move-result-object v28

    .line 902
    move-object/from16 v12, v28

    .line 903
    .line 904
    check-cast v12, LY/e;

    .line 905
    .line 906
    move/from16 v28, v2

    .line 907
    .line 908
    iget v2, v12, LY/f;->l:I

    .line 909
    .line 910
    if-ne v2, v9, :cond_37

    .line 911
    .line 912
    add-int/lit8 v2, v5, 0x1

    .line 913
    .line 914
    iget-object v12, v12, LY/e;->m:LX/s;

    .line 915
    .line 916
    const/16 v9, 0x8

    .line 917
    .line 918
    invoke-virtual {v12, v9}, LX/s;->M(I)V

    .line 919
    .line 920
    .line 921
    invoke-virtual {v12}, LX/s;->m()I

    .line 922
    .line 923
    .line 924
    move-result v9

    .line 925
    sget-object v31, LT0/j;->a:[B

    .line 926
    .line 927
    move/from16 v31, v2

    .line 928
    .line 929
    iget-object v2, v11, LT0/n;->d:LT0/A;

    .line 930
    .line 931
    iget-object v2, v2, LT0/A;->a:LT0/x;

    .line 932
    .line 933
    move/from16 v32, v4

    .line 934
    .line 935
    iget-object v4, v1, LT0/z;->a:LT0/k;

    .line 936
    .line 937
    sget-object v33, LX/G;->a:Ljava/lang/String;

    .line 938
    .line 939
    move/from16 v33, v5

    .line 940
    .line 941
    iget-object v5, v1, LT0/z;->g:[I

    .line 942
    .line 943
    invoke-virtual {v12}, LX/s;->D()I

    .line 944
    .line 945
    .line 946
    move-result v34

    .line 947
    aput v34, v5, v33

    .line 948
    .line 949
    iget-object v5, v1, LT0/z;->f:[J

    .line 950
    .line 951
    move-object/from16 v35, v5

    .line 952
    .line 953
    move/from16 v34, v6

    .line 954
    .line 955
    iget-wide v5, v1, LT0/z;->b:J

    .line 956
    .line 957
    aput-wide v5, v35, v33

    .line 958
    .line 959
    and-int/lit8 v36, v9, 0x1

    .line 960
    .line 961
    if-eqz v36, :cond_21

    .line 962
    .line 963
    move-wide/from16 v36, v5

    .line 964
    .line 965
    invoke-virtual {v12}, LX/s;->m()I

    .line 966
    .line 967
    .line 968
    move-result v5

    .line 969
    int-to-long v5, v5

    .line 970
    add-long v5, v36, v5

    .line 971
    .line 972
    aput-wide v5, v35, v33

    .line 973
    .line 974
    :cond_21
    and-int/lit8 v5, v9, 0x4

    .line 975
    .line 976
    if-eqz v5, :cond_22

    .line 977
    .line 978
    const/4 v5, 0x1

    .line 979
    goto :goto_1b

    .line 980
    :cond_22
    const/4 v5, 0x0

    .line 981
    :goto_1b
    iget v6, v4, LT0/k;->d:I

    .line 982
    .line 983
    if-eqz v5, :cond_23

    .line 984
    .line 985
    invoke-virtual {v12}, LX/s;->m()I

    .line 986
    .line 987
    .line 988
    move-result v6

    .line 989
    :cond_23
    move/from16 v35, v5

    .line 990
    .line 991
    and-int/lit16 v5, v9, 0x100

    .line 992
    .line 993
    if-eqz v5, :cond_24

    .line 994
    .line 995
    const/4 v5, 0x1

    .line 996
    goto :goto_1c

    .line 997
    :cond_24
    const/4 v5, 0x0

    .line 998
    :goto_1c
    move/from16 v36, v5

    .line 999
    .line 1000
    and-int/lit16 v5, v9, 0x200

    .line 1001
    .line 1002
    if-eqz v5, :cond_25

    .line 1003
    .line 1004
    const/4 v5, 0x1

    .line 1005
    goto :goto_1d

    .line 1006
    :cond_25
    const/4 v5, 0x0

    .line 1007
    :goto_1d
    move/from16 v37, v5

    .line 1008
    .line 1009
    and-int/lit16 v5, v9, 0x400

    .line 1010
    .line 1011
    if-eqz v5, :cond_26

    .line 1012
    .line 1013
    const/4 v5, 0x1

    .line 1014
    goto :goto_1e

    .line 1015
    :cond_26
    const/4 v5, 0x0

    .line 1016
    :goto_1e
    and-int/lit16 v9, v9, 0x800

    .line 1017
    .line 1018
    if-eqz v9, :cond_27

    .line 1019
    .line 1020
    const/4 v9, 0x1

    .line 1021
    :goto_1f
    move/from16 v38, v5

    .line 1022
    .line 1023
    goto :goto_20

    .line 1024
    :cond_27
    const/4 v9, 0x0

    .line 1025
    goto :goto_1f

    .line 1026
    :goto_20
    iget-object v5, v2, LT0/x;->i:[J

    .line 1027
    .line 1028
    move/from16 v39, v6

    .line 1029
    .line 1030
    iget-object v6, v2, LT0/x;->j:[J

    .line 1031
    .line 1032
    if-eqz v5, :cond_2a

    .line 1033
    .line 1034
    move-object/from16 v40, v6

    .line 1035
    .line 1036
    array-length v6, v5

    .line 1037
    move-object/from16 v41, v5

    .line 1038
    .line 1039
    const/4 v5, 0x1

    .line 1040
    if-ne v6, v5, :cond_2a

    .line 1041
    .line 1042
    if-nez v40, :cond_28

    .line 1043
    .line 1044
    goto :goto_22

    .line 1045
    :cond_28
    const/16 v19, 0x0

    .line 1046
    .line 1047
    aget-wide v42, v41, v19

    .line 1048
    .line 1049
    cmp-long v5, v42, v25

    .line 1050
    .line 1051
    if-nez v5, :cond_29

    .line 1052
    .line 1053
    goto :goto_21

    .line 1054
    :cond_29
    iget-wide v5, v2, LT0/x;->d:J

    .line 1055
    .line 1056
    sget-object v48, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1057
    .line 1058
    const-wide/32 v44, 0xf4240

    .line 1059
    .line 1060
    .line 1061
    move-wide/from16 v46, v5

    .line 1062
    .line 1063
    invoke-static/range {v42 .. v48}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 1064
    .line 1065
    .line 1066
    move-result-wide v5

    .line 1067
    aget-wide v44, v40, v19

    .line 1068
    .line 1069
    const-wide/32 v46, 0xf4240

    .line 1070
    .line 1071
    .line 1072
    move-wide/from16 v41, v5

    .line 1073
    .line 1074
    iget-wide v5, v2, LT0/x;->c:J

    .line 1075
    .line 1076
    move-object/from16 v50, v48

    .line 1077
    .line 1078
    move-wide/from16 v48, v5

    .line 1079
    .line 1080
    invoke-static/range {v44 .. v50}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 1081
    .line 1082
    .line 1083
    move-result-wide v5

    .line 1084
    add-long v5, v41, v5

    .line 1085
    .line 1086
    move-wide/from16 v41, v5

    .line 1087
    .line 1088
    iget-wide v5, v2, LT0/x;->e:J

    .line 1089
    .line 1090
    cmp-long v5, v41, v5

    .line 1091
    .line 1092
    if-ltz v5, :cond_2a

    .line 1093
    .line 1094
    :goto_21
    aget-wide v25, v40, v19

    .line 1095
    .line 1096
    :cond_2a
    :goto_22
    iget-object v5, v1, LT0/z;->h:[I

    .line 1097
    .line 1098
    iget-object v6, v1, LT0/z;->i:[J

    .line 1099
    .line 1100
    move-object/from16 v40, v5

    .line 1101
    .line 1102
    iget-object v5, v1, LT0/z;->j:[Z

    .line 1103
    .line 1104
    move-object/from16 v41, v5

    .line 1105
    .line 1106
    iget v5, v2, LT0/x;->b:I

    .line 1107
    .line 1108
    move-object/from16 v42, v6

    .line 1109
    .line 1110
    const/4 v6, 0x2

    .line 1111
    if-ne v5, v6, :cond_2b

    .line 1112
    .line 1113
    and-int/lit8 v5, v8, 0x1

    .line 1114
    .line 1115
    if-eqz v5, :cond_2b

    .line 1116
    .line 1117
    const/4 v5, 0x1

    .line 1118
    goto :goto_23

    .line 1119
    :cond_2b
    const/4 v5, 0x0

    .line 1120
    :goto_23
    iget-object v6, v1, LT0/z;->g:[I

    .line 1121
    .line 1122
    aget v6, v6, v33

    .line 1123
    .line 1124
    add-int v6, v34, v6

    .line 1125
    .line 1126
    move/from16 v50, v8

    .line 1127
    .line 1128
    move/from16 v29, v9

    .line 1129
    .line 1130
    iget-wide v8, v2, LT0/x;->c:J

    .line 1131
    .line 1132
    move-wide/from16 v47, v8

    .line 1133
    .line 1134
    iget-wide v8, v1, LT0/z;->p:J

    .line 1135
    .line 1136
    move/from16 v2, v34

    .line 1137
    .line 1138
    :goto_24
    if-ge v2, v6, :cond_36

    .line 1139
    .line 1140
    if-eqz v36, :cond_2c

    .line 1141
    .line 1142
    invoke-virtual {v12}, LX/s;->m()I

    .line 1143
    .line 1144
    .line 1145
    move-result v33

    .line 1146
    move/from16 v51, v33

    .line 1147
    .line 1148
    move/from16 v33, v2

    .line 1149
    .line 1150
    move/from16 v2, v51

    .line 1151
    .line 1152
    :goto_25
    move/from16 v51, v5

    .line 1153
    .line 1154
    goto :goto_26

    .line 1155
    :cond_2c
    move/from16 v33, v2

    .line 1156
    .line 1157
    iget v2, v4, LT0/k;->b:I

    .line 1158
    .line 1159
    goto :goto_25

    .line 1160
    :goto_26
    const-string v5, "Unexpected negative value: "

    .line 1161
    .line 1162
    if-ltz v2, :cond_35

    .line 1163
    .line 1164
    if-eqz v37, :cond_2d

    .line 1165
    .line 1166
    invoke-virtual {v12}, LX/s;->m()I

    .line 1167
    .line 1168
    .line 1169
    move-result v34

    .line 1170
    move/from16 v52, v6

    .line 1171
    .line 1172
    move/from16 v6, v34

    .line 1173
    .line 1174
    goto :goto_27

    .line 1175
    :cond_2d
    move/from16 v52, v6

    .line 1176
    .line 1177
    iget v6, v4, LT0/k;->c:I

    .line 1178
    .line 1179
    :goto_27
    if-ltz v6, :cond_34

    .line 1180
    .line 1181
    if-eqz v38, :cond_2e

    .line 1182
    .line 1183
    invoke-virtual {v12}, LX/s;->m()I

    .line 1184
    .line 1185
    .line 1186
    move-result v5

    .line 1187
    goto :goto_28

    .line 1188
    :cond_2e
    if-nez v33, :cond_2f

    .line 1189
    .line 1190
    if-eqz v35, :cond_2f

    .line 1191
    .line 1192
    move/from16 v5, v39

    .line 1193
    .line 1194
    goto :goto_28

    .line 1195
    :cond_2f
    iget v5, v4, LT0/k;->d:I

    .line 1196
    .line 1197
    :goto_28
    if-eqz v29, :cond_30

    .line 1198
    .line 1199
    invoke-virtual {v12}, LX/s;->m()I

    .line 1200
    .line 1201
    .line 1202
    move-result v34

    .line 1203
    move-object/from16 v53, v4

    .line 1204
    .line 1205
    move/from16 v4, v34

    .line 1206
    .line 1207
    :goto_29
    move/from16 v34, v5

    .line 1208
    .line 1209
    goto :goto_2a

    .line 1210
    :cond_30
    move-object/from16 v53, v4

    .line 1211
    .line 1212
    const/4 v4, 0x0

    .line 1213
    goto :goto_29

    .line 1214
    :goto_2a
    int-to-long v4, v4

    .line 1215
    add-long/2addr v4, v8

    .line 1216
    sub-long v43, v4, v25

    .line 1217
    .line 1218
    const-wide/32 v45, 0xf4240

    .line 1219
    .line 1220
    .line 1221
    sget-object v49, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1222
    .line 1223
    invoke-static/range {v43 .. v49}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    .line 1224
    .line 1225
    .line 1226
    move-result-wide v4

    .line 1227
    aput-wide v4, v42, v33

    .line 1228
    .line 1229
    move-wide/from16 v43, v4

    .line 1230
    .line 1231
    iget-boolean v4, v1, LT0/z;->q:Z

    .line 1232
    .line 1233
    if-nez v4, :cond_31

    .line 1234
    .line 1235
    iget-object v4, v11, LT0/n;->d:LT0/A;

    .line 1236
    .line 1237
    iget-wide v4, v4, LT0/A;->i:J

    .line 1238
    .line 1239
    add-long v4, v43, v4

    .line 1240
    .line 1241
    aput-wide v4, v42, v33

    .line 1242
    .line 1243
    :cond_31
    aput v6, v40, v33

    .line 1244
    .line 1245
    shr-int/lit8 v4, v34, 0x10

    .line 1246
    .line 1247
    const/16 v20, 0x1

    .line 1248
    .line 1249
    and-int/lit8 v4, v4, 0x1

    .line 1250
    .line 1251
    if-nez v4, :cond_33

    .line 1252
    .line 1253
    if-eqz v51, :cond_32

    .line 1254
    .line 1255
    if-nez v33, :cond_33

    .line 1256
    .line 1257
    :cond_32
    const/4 v4, 0x1

    .line 1258
    goto :goto_2b

    .line 1259
    :cond_33
    const/4 v4, 0x0

    .line 1260
    :goto_2b
    aput-boolean v4, v41, v33

    .line 1261
    .line 1262
    int-to-long v4, v2

    .line 1263
    add-long/2addr v8, v4

    .line 1264
    add-int/lit8 v2, v33, 0x1

    .line 1265
    .line 1266
    move/from16 v5, v51

    .line 1267
    .line 1268
    move/from16 v6, v52

    .line 1269
    .line 1270
    move-object/from16 v4, v53

    .line 1271
    .line 1272
    goto/16 :goto_24

    .line 1273
    .line 1274
    :cond_34
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1275
    .line 1276
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1277
    .line 1278
    .line 1279
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1280
    .line 1281
    .line 1282
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v1

    .line 1286
    const/4 v15, 0x0

    .line 1287
    invoke-static {v15, v1}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v1

    .line 1291
    throw v1

    .line 1292
    :cond_35
    const/4 v15, 0x0

    .line 1293
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1294
    .line 1295
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1296
    .line 1297
    .line 1298
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1299
    .line 1300
    .line 1301
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v1

    .line 1305
    invoke-static {v15, v1}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    .line 1306
    .line 1307
    .line 1308
    move-result-object v1

    .line 1309
    throw v1

    .line 1310
    :cond_36
    move/from16 v52, v6

    .line 1311
    .line 1312
    iput-wide v8, v1, LT0/z;->p:J

    .line 1313
    .line 1314
    move/from16 v5, v31

    .line 1315
    .line 1316
    goto :goto_2c

    .line 1317
    :cond_37
    move/from16 v32, v4

    .line 1318
    .line 1319
    move/from16 v33, v5

    .line 1320
    .line 1321
    move/from16 v34, v6

    .line 1322
    .line 1323
    move/from16 v50, v8

    .line 1324
    .line 1325
    :goto_2c
    add-int/lit8 v4, v32, 0x1

    .line 1326
    .line 1327
    move/from16 v2, v28

    .line 1328
    .line 1329
    move/from16 v8, v50

    .line 1330
    .line 1331
    const v9, 0x7472756e

    .line 1332
    .line 1333
    .line 1334
    goto/16 :goto_1a

    .line 1335
    .line 1336
    :cond_38
    move/from16 v50, v8

    .line 1337
    .line 1338
    iget-object v2, v11, LT0/n;->d:LT0/A;

    .line 1339
    .line 1340
    iget-object v2, v2, LT0/A;->a:LT0/x;

    .line 1341
    .line 1342
    iget-object v4, v1, LT0/z;->a:LT0/k;

    .line 1343
    .line 1344
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1345
    .line 1346
    .line 1347
    iget v4, v4, LT0/k;->a:I

    .line 1348
    .line 1349
    iget-object v2, v2, LT0/x;->l:[LT0/y;

    .line 1350
    .line 1351
    if-nez v2, :cond_39

    .line 1352
    .line 1353
    const/4 v2, 0x0

    .line 1354
    goto :goto_2d

    .line 1355
    :cond_39
    aget-object v2, v2, v4

    .line 1356
    .line 1357
    :goto_2d
    const v4, 0x7361697a

    .line 1358
    .line 1359
    .line 1360
    invoke-virtual {v3, v4}, LY/d;->f(I)LY/e;

    .line 1361
    .line 1362
    .line 1363
    move-result-object v4

    .line 1364
    if-eqz v4, :cond_40

    .line 1365
    .line 1366
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1367
    .line 1368
    .line 1369
    iget-object v4, v4, LY/e;->m:LX/s;

    .line 1370
    .line 1371
    iget v5, v2, LT0/y;->d:I

    .line 1372
    .line 1373
    const/16 v9, 0x8

    .line 1374
    .line 1375
    invoke-virtual {v4, v9}, LX/s;->M(I)V

    .line 1376
    .line 1377
    .line 1378
    invoke-virtual {v4}, LX/s;->m()I

    .line 1379
    .line 1380
    .line 1381
    move-result v6

    .line 1382
    sget-object v8, LT0/j;->a:[B

    .line 1383
    .line 1384
    const/4 v8, 0x1

    .line 1385
    and-int/2addr v6, v8

    .line 1386
    if-ne v6, v8, :cond_3a

    .line 1387
    .line 1388
    invoke-virtual {v4, v9}, LX/s;->N(I)V

    .line 1389
    .line 1390
    .line 1391
    :cond_3a
    invoke-virtual {v4}, LX/s;->z()I

    .line 1392
    .line 1393
    .line 1394
    move-result v6

    .line 1395
    invoke-virtual {v4}, LX/s;->D()I

    .line 1396
    .line 1397
    .line 1398
    move-result v8

    .line 1399
    iget v9, v1, LT0/z;->e:I

    .line 1400
    .line 1401
    if-gt v8, v9, :cond_3f

    .line 1402
    .line 1403
    if-nez v6, :cond_3d

    .line 1404
    .line 1405
    iget-object v6, v1, LT0/z;->l:[Z

    .line 1406
    .line 1407
    const/4 v9, 0x0

    .line 1408
    const/4 v11, 0x0

    .line 1409
    :goto_2e
    if-ge v9, v8, :cond_3c

    .line 1410
    .line 1411
    invoke-virtual {v4}, LX/s;->z()I

    .line 1412
    .line 1413
    .line 1414
    move-result v12

    .line 1415
    add-int/2addr v11, v12

    .line 1416
    if-le v12, v5, :cond_3b

    .line 1417
    .line 1418
    const/4 v12, 0x1

    .line 1419
    goto :goto_2f

    .line 1420
    :cond_3b
    const/4 v12, 0x0

    .line 1421
    :goto_2f
    aput-boolean v12, v6, v9

    .line 1422
    .line 1423
    add-int/lit8 v9, v9, 0x1

    .line 1424
    .line 1425
    goto :goto_2e

    .line 1426
    :cond_3c
    const/4 v12, 0x0

    .line 1427
    goto :goto_31

    .line 1428
    :cond_3d
    if-le v6, v5, :cond_3e

    .line 1429
    .line 1430
    const/4 v4, 0x1

    .line 1431
    goto :goto_30

    .line 1432
    :cond_3e
    const/4 v4, 0x0

    .line 1433
    :goto_30
    mul-int v11, v6, v8

    .line 1434
    .line 1435
    iget-object v5, v1, LT0/z;->l:[Z

    .line 1436
    .line 1437
    const/4 v12, 0x0

    .line 1438
    invoke-static {v5, v12, v8, v4}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 1439
    .line 1440
    .line 1441
    :goto_31
    iget-object v4, v1, LT0/z;->l:[Z

    .line 1442
    .line 1443
    iget v5, v1, LT0/z;->e:I

    .line 1444
    .line 1445
    invoke-static {v4, v8, v5, v12}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 1446
    .line 1447
    .line 1448
    if-lez v11, :cond_40

    .line 1449
    .line 1450
    iget-object v4, v1, LT0/z;->n:LX/s;

    .line 1451
    .line 1452
    invoke-virtual {v4, v11}, LX/s;->J(I)V

    .line 1453
    .line 1454
    .line 1455
    const/4 v6, 0x1

    .line 1456
    iput-boolean v6, v1, LT0/z;->k:Z

    .line 1457
    .line 1458
    iput-boolean v6, v1, LT0/z;->o:Z

    .line 1459
    .line 1460
    goto :goto_32

    .line 1461
    :cond_3f
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1462
    .line 1463
    const-string v3, "Saiz sample count "

    .line 1464
    .line 1465
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1466
    .line 1467
    .line 1468
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1469
    .line 1470
    .line 1471
    const-string v3, " is greater than fragment sample count"

    .line 1472
    .line 1473
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1474
    .line 1475
    .line 1476
    iget v1, v1, LT0/z;->e:I

    .line 1477
    .line 1478
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1479
    .line 1480
    .line 1481
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1482
    .line 1483
    .line 1484
    move-result-object v1

    .line 1485
    const/4 v15, 0x0

    .line 1486
    invoke-static {v15, v1}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    .line 1487
    .line 1488
    .line 1489
    move-result-object v1

    .line 1490
    throw v1

    .line 1491
    :cond_40
    :goto_32
    const v4, 0x7361696f

    .line 1492
    .line 1493
    .line 1494
    invoke-virtual {v3, v4}, LY/d;->f(I)LY/e;

    .line 1495
    .line 1496
    .line 1497
    move-result-object v4

    .line 1498
    if-eqz v4, :cond_43

    .line 1499
    .line 1500
    iget-object v4, v4, LY/e;->m:LX/s;

    .line 1501
    .line 1502
    const/16 v9, 0x8

    .line 1503
    .line 1504
    invoke-virtual {v4, v9}, LX/s;->M(I)V

    .line 1505
    .line 1506
    .line 1507
    invoke-virtual {v4}, LX/s;->m()I

    .line 1508
    .line 1509
    .line 1510
    move-result v5

    .line 1511
    sget-object v6, LT0/j;->a:[B

    .line 1512
    .line 1513
    and-int/lit8 v6, v5, 0x1

    .line 1514
    .line 1515
    const/4 v8, 0x1

    .line 1516
    if-ne v6, v8, :cond_41

    .line 1517
    .line 1518
    invoke-virtual {v4, v9}, LX/s;->N(I)V

    .line 1519
    .line 1520
    .line 1521
    :cond_41
    invoke-virtual {v4}, LX/s;->D()I

    .line 1522
    .line 1523
    .line 1524
    move-result v6

    .line 1525
    if-ne v6, v8, :cond_44

    .line 1526
    .line 1527
    invoke-static {v5}, LT0/j;->e(I)I

    .line 1528
    .line 1529
    .line 1530
    move-result v5

    .line 1531
    iget-wide v8, v1, LT0/z;->c:J

    .line 1532
    .line 1533
    if-nez v5, :cond_42

    .line 1534
    .line 1535
    invoke-virtual {v4}, LX/s;->B()J

    .line 1536
    .line 1537
    .line 1538
    move-result-wide v4

    .line 1539
    goto :goto_33

    .line 1540
    :cond_42
    invoke-virtual {v4}, LX/s;->F()J

    .line 1541
    .line 1542
    .line 1543
    move-result-wide v4

    .line 1544
    :goto_33
    add-long/2addr v8, v4

    .line 1545
    iput-wide v8, v1, LT0/z;->c:J

    .line 1546
    .line 1547
    :cond_43
    const/4 v6, 0x0

    .line 1548
    goto :goto_34

    .line 1549
    :cond_44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1550
    .line 1551
    const-string v2, "Unexpected saio entry count: "

    .line 1552
    .line 1553
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1554
    .line 1555
    .line 1556
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1557
    .line 1558
    .line 1559
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1560
    .line 1561
    .line 1562
    move-result-object v1

    .line 1563
    const/4 v6, 0x0

    .line 1564
    invoke-static {v6, v1}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    .line 1565
    .line 1566
    .line 1567
    move-result-object v1

    .line 1568
    throw v1

    .line 1569
    :goto_34
    const v4, 0x73656e63

    .line 1570
    .line 1571
    .line 1572
    invoke-virtual {v3, v4}, LY/d;->f(I)LY/e;

    .line 1573
    .line 1574
    .line 1575
    move-result-object v3

    .line 1576
    if-eqz v3, :cond_45

    .line 1577
    .line 1578
    iget-object v3, v3, LY/e;->m:LX/s;

    .line 1579
    .line 1580
    const/4 v12, 0x0

    .line 1581
    invoke-static {v3, v12, v1}, LT0/o;->h(LX/s;ILT0/z;)V

    .line 1582
    .line 1583
    .line 1584
    :cond_45
    if-eqz v2, :cond_46

    .line 1585
    .line 1586
    iget-object v2, v2, LT0/y;->b:Ljava/lang/String;

    .line 1587
    .line 1588
    move-object/from16 v32, v2

    .line 1589
    .line 1590
    goto :goto_35

    .line 1591
    :cond_46
    move-object/from16 v32, v6

    .line 1592
    .line 1593
    :goto_35
    move-object v2, v6

    .line 1594
    move-object v3, v2

    .line 1595
    const/4 v4, 0x0

    .line 1596
    :goto_36
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 1597
    .line 1598
    .line 1599
    move-result v5

    .line 1600
    if-ge v4, v5, :cond_49

    .line 1601
    .line 1602
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1603
    .line 1604
    .line 1605
    move-result-object v5

    .line 1606
    check-cast v5, LY/e;

    .line 1607
    .line 1608
    iget-object v8, v5, LY/e;->m:LX/s;

    .line 1609
    .line 1610
    iget v5, v5, LY/f;->l:I

    .line 1611
    .line 1612
    const v9, 0x73626770

    .line 1613
    .line 1614
    .line 1615
    const v11, 0x73656967

    .line 1616
    .line 1617
    .line 1618
    if-ne v5, v9, :cond_47

    .line 1619
    .line 1620
    const/16 v9, 0xc

    .line 1621
    .line 1622
    invoke-virtual {v8, v9}, LX/s;->M(I)V

    .line 1623
    .line 1624
    .line 1625
    invoke-virtual {v8}, LX/s;->m()I

    .line 1626
    .line 1627
    .line 1628
    move-result v5

    .line 1629
    if-ne v5, v11, :cond_48

    .line 1630
    .line 1631
    move-object v2, v8

    .line 1632
    goto :goto_37

    .line 1633
    :cond_47
    const/16 v9, 0xc

    .line 1634
    .line 1635
    const v12, 0x73677064

    .line 1636
    .line 1637
    .line 1638
    if-ne v5, v12, :cond_48

    .line 1639
    .line 1640
    invoke-virtual {v8, v9}, LX/s;->M(I)V

    .line 1641
    .line 1642
    .line 1643
    invoke-virtual {v8}, LX/s;->m()I

    .line 1644
    .line 1645
    .line 1646
    move-result v5

    .line 1647
    if-ne v5, v11, :cond_48

    .line 1648
    .line 1649
    move-object v3, v8

    .line 1650
    :cond_48
    :goto_37
    add-int/lit8 v4, v4, 0x1

    .line 1651
    .line 1652
    goto :goto_36

    .line 1653
    :cond_49
    const/16 v9, 0xc

    .line 1654
    .line 1655
    if-eqz v2, :cond_4a

    .line 1656
    .line 1657
    if-nez v3, :cond_4b

    .line 1658
    .line 1659
    :cond_4a
    :goto_38
    const/4 v5, 0x1

    .line 1660
    goto/16 :goto_3d

    .line 1661
    .line 1662
    :cond_4b
    const/16 v4, 0x8

    .line 1663
    .line 1664
    invoke-virtual {v2, v4}, LX/s;->M(I)V

    .line 1665
    .line 1666
    .line 1667
    invoke-virtual {v2}, LX/s;->m()I

    .line 1668
    .line 1669
    .line 1670
    move-result v5

    .line 1671
    invoke-static {v5}, LT0/j;->e(I)I

    .line 1672
    .line 1673
    .line 1674
    move-result v5

    .line 1675
    const/4 v8, 0x4

    .line 1676
    invoke-virtual {v2, v8}, LX/s;->N(I)V

    .line 1677
    .line 1678
    .line 1679
    const/4 v11, 0x1

    .line 1680
    if-ne v5, v11, :cond_4c

    .line 1681
    .line 1682
    invoke-virtual {v2, v8}, LX/s;->N(I)V

    .line 1683
    .line 1684
    .line 1685
    :cond_4c
    invoke-virtual {v2}, LX/s;->m()I

    .line 1686
    .line 1687
    .line 1688
    move-result v2

    .line 1689
    if-ne v2, v11, :cond_54

    .line 1690
    .line 1691
    invoke-virtual {v3, v4}, LX/s;->M(I)V

    .line 1692
    .line 1693
    .line 1694
    invoke-virtual {v3}, LX/s;->m()I

    .line 1695
    .line 1696
    .line 1697
    move-result v2

    .line 1698
    invoke-static {v2}, LT0/j;->e(I)I

    .line 1699
    .line 1700
    .line 1701
    move-result v2

    .line 1702
    invoke-virtual {v3, v8}, LX/s;->N(I)V

    .line 1703
    .line 1704
    .line 1705
    if-ne v2, v11, :cond_4e

    .line 1706
    .line 1707
    invoke-virtual {v3}, LX/s;->B()J

    .line 1708
    .line 1709
    .line 1710
    move-result-wide v4

    .line 1711
    cmp-long v2, v4, v25

    .line 1712
    .line 1713
    if-eqz v2, :cond_4d

    .line 1714
    .line 1715
    goto :goto_39

    .line 1716
    :cond_4d
    const-string v1, "Variable length description in sgpd found (unsupported)"

    .line 1717
    .line 1718
    invoke-static {v1}, LU/H;->c(Ljava/lang/String;)LU/H;

    .line 1719
    .line 1720
    .line 1721
    move-result-object v1

    .line 1722
    throw v1

    .line 1723
    :cond_4e
    const/4 v4, 0x2

    .line 1724
    if-lt v2, v4, :cond_4f

    .line 1725
    .line 1726
    invoke-virtual {v3, v8}, LX/s;->N(I)V

    .line 1727
    .line 1728
    .line 1729
    :cond_4f
    :goto_39
    invoke-virtual {v3}, LX/s;->B()J

    .line 1730
    .line 1731
    .line 1732
    move-result-wide v4

    .line 1733
    const-wide/16 v11, 0x1

    .line 1734
    .line 1735
    cmp-long v2, v4, v11

    .line 1736
    .line 1737
    if-nez v2, :cond_53

    .line 1738
    .line 1739
    const/4 v5, 0x1

    .line 1740
    invoke-virtual {v3, v5}, LX/s;->N(I)V

    .line 1741
    .line 1742
    .line 1743
    invoke-virtual {v3}, LX/s;->z()I

    .line 1744
    .line 1745
    .line 1746
    move-result v2

    .line 1747
    and-int/lit16 v4, v2, 0xf0

    .line 1748
    .line 1749
    shr-int/lit8 v35, v4, 0x4

    .line 1750
    .line 1751
    and-int/lit8 v36, v2, 0xf

    .line 1752
    .line 1753
    invoke-virtual {v3}, LX/s;->z()I

    .line 1754
    .line 1755
    .line 1756
    move-result v2

    .line 1757
    if-ne v2, v5, :cond_50

    .line 1758
    .line 1759
    const/16 v31, 0x1

    .line 1760
    .line 1761
    goto :goto_3a

    .line 1762
    :cond_50
    const/16 v31, 0x0

    .line 1763
    .line 1764
    :goto_3a
    if-nez v31, :cond_51

    .line 1765
    .line 1766
    goto :goto_38

    .line 1767
    :cond_51
    invoke-virtual {v3}, LX/s;->z()I

    .line 1768
    .line 1769
    .line 1770
    move-result v33

    .line 1771
    move/from16 v2, v27

    .line 1772
    .line 1773
    new-array v4, v2, [B

    .line 1774
    .line 1775
    const/4 v12, 0x0

    .line 1776
    invoke-virtual {v3, v4, v12, v2}, LX/s;->k([BII)V

    .line 1777
    .line 1778
    .line 1779
    if-nez v33, :cond_52

    .line 1780
    .line 1781
    invoke-virtual {v3}, LX/s;->z()I

    .line 1782
    .line 1783
    .line 1784
    move-result v2

    .line 1785
    new-array v5, v2, [B

    .line 1786
    .line 1787
    invoke-virtual {v3, v5, v12, v2}, LX/s;->k([BII)V

    .line 1788
    .line 1789
    .line 1790
    move-object/from16 v37, v5

    .line 1791
    .line 1792
    :goto_3b
    const/4 v5, 0x1

    .line 1793
    goto :goto_3c

    .line 1794
    :cond_52
    move-object/from16 v37, v6

    .line 1795
    .line 1796
    goto :goto_3b

    .line 1797
    :goto_3c
    iput-boolean v5, v1, LT0/z;->k:Z

    .line 1798
    .line 1799
    new-instance v30, LT0/y;

    .line 1800
    .line 1801
    move-object/from16 v34, v4

    .line 1802
    .line 1803
    invoke-direct/range {v30 .. v37}, LT0/y;-><init>(ZLjava/lang/String;I[BII[B)V

    .line 1804
    .line 1805
    .line 1806
    move-object/from16 v2, v30

    .line 1807
    .line 1808
    iput-object v2, v1, LT0/z;->m:LT0/y;

    .line 1809
    .line 1810
    goto :goto_3d

    .line 1811
    :cond_53
    const-string v1, "Entry count in sgpd != 1 (unsupported)."

    .line 1812
    .line 1813
    invoke-static {v1}, LU/H;->c(Ljava/lang/String;)LU/H;

    .line 1814
    .line 1815
    .line 1816
    move-result-object v1

    .line 1817
    throw v1

    .line 1818
    :cond_54
    const-string v1, "Entry count in sbgp != 1 (unsupported)."

    .line 1819
    .line 1820
    invoke-static {v1}, LU/H;->c(Ljava/lang/String;)LU/H;

    .line 1821
    .line 1822
    .line 1823
    move-result-object v1

    .line 1824
    throw v1

    .line 1825
    :goto_3d
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 1826
    .line 1827
    .line 1828
    move-result v2

    .line 1829
    const/4 v3, 0x0

    .line 1830
    :goto_3e
    if-ge v3, v2, :cond_19

    .line 1831
    .line 1832
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1833
    .line 1834
    .line 1835
    move-result-object v4

    .line 1836
    check-cast v4, LY/e;

    .line 1837
    .line 1838
    iget v8, v4, LY/f;->l:I

    .line 1839
    .line 1840
    const v11, 0x75756964

    .line 1841
    .line 1842
    .line 1843
    if-ne v8, v11, :cond_56

    .line 1844
    .line 1845
    iget-object v4, v4, LY/e;->m:LX/s;

    .line 1846
    .line 1847
    const/16 v8, 0x8

    .line 1848
    .line 1849
    invoke-virtual {v4, v8}, LX/s;->M(I)V

    .line 1850
    .line 1851
    .line 1852
    iget-object v11, v0, LT0/o;->i:[B

    .line 1853
    .line 1854
    const/16 v5, 0x10

    .line 1855
    .line 1856
    const/4 v12, 0x0

    .line 1857
    invoke-virtual {v4, v11, v12, v5}, LX/s;->k([BII)V

    .line 1858
    .line 1859
    .line 1860
    sget-object v6, LT0/o;->P:[B

    .line 1861
    .line 1862
    invoke-static {v11, v6}, Ljava/util/Arrays;->equals([B[B)Z

    .line 1863
    .line 1864
    .line 1865
    move-result v6

    .line 1866
    if-nez v6, :cond_55

    .line 1867
    .line 1868
    goto :goto_3f

    .line 1869
    :cond_55
    invoke-static {v4, v5, v1}, LT0/o;->h(LX/s;ILT0/z;)V

    .line 1870
    .line 1871
    .line 1872
    goto :goto_3f

    .line 1873
    :cond_56
    const/16 v5, 0x10

    .line 1874
    .line 1875
    const/16 v8, 0x8

    .line 1876
    .line 1877
    const/4 v12, 0x0

    .line 1878
    :goto_3f
    add-int/lit8 v3, v3, 0x1

    .line 1879
    .line 1880
    const/4 v5, 0x1

    .line 1881
    const/4 v6, 0x0

    .line 1882
    goto :goto_3e

    .line 1883
    :cond_57
    move v13, v1

    .line 1884
    move v15, v2

    .line 1885
    move-object/from16 v23, v4

    .line 1886
    .line 1887
    move-object/from16 v24, v5

    .line 1888
    .line 1889
    move/from16 v50, v8

    .line 1890
    .line 1891
    const/16 v8, 0x8

    .line 1892
    .line 1893
    const/16 v9, 0xc

    .line 1894
    .line 1895
    :goto_40
    const/4 v12, 0x0

    .line 1896
    add-int/lit8 v2, v15, 0x1

    .line 1897
    .line 1898
    move v1, v13

    .line 1899
    move-object/from16 v4, v23

    .line 1900
    .line 1901
    move-object/from16 v5, v24

    .line 1902
    .line 1903
    move/from16 v8, v50

    .line 1904
    .line 1905
    goto/16 :goto_e

    .line 1906
    .line 1907
    :cond_58
    move-object/from16 v24, v5

    .line 1908
    .line 1909
    const/4 v12, 0x0

    .line 1910
    invoke-static/range {v24 .. v24}, LT0/o;->g(Ljava/util/List;)LU/l;

    .line 1911
    .line 1912
    .line 1913
    move-result-object v1

    .line 1914
    if-eqz v1, :cond_5b

    .line 1915
    .line 1916
    invoke-virtual {v14}, Landroid/util/SparseArray;->size()I

    .line 1917
    .line 1918
    .line 1919
    move-result v2

    .line 1920
    move v5, v12

    .line 1921
    :goto_41
    if-ge v5, v2, :cond_5b

    .line 1922
    .line 1923
    invoke-virtual {v14, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1924
    .line 1925
    .line 1926
    move-result-object v3

    .line 1927
    check-cast v3, LT0/n;

    .line 1928
    .line 1929
    iget-object v4, v3, LT0/n;->d:LT0/A;

    .line 1930
    .line 1931
    iget-object v4, v4, LT0/A;->a:LT0/x;

    .line 1932
    .line 1933
    iget-object v6, v3, LT0/n;->b:LT0/z;

    .line 1934
    .line 1935
    iget-object v6, v6, LT0/z;->a:LT0/k;

    .line 1936
    .line 1937
    sget-object v7, LX/G;->a:Ljava/lang/String;

    .line 1938
    .line 1939
    iget v6, v6, LT0/k;->a:I

    .line 1940
    .line 1941
    iget-object v4, v4, LT0/x;->l:[LT0/y;

    .line 1942
    .line 1943
    if-nez v4, :cond_59

    .line 1944
    .line 1945
    const/4 v15, 0x0

    .line 1946
    goto :goto_42

    .line 1947
    :cond_59
    aget-object v15, v4, v6

    .line 1948
    .line 1949
    :goto_42
    if-eqz v15, :cond_5a

    .line 1950
    .line 1951
    iget-object v15, v15, LT0/y;->b:Ljava/lang/String;

    .line 1952
    .line 1953
    goto :goto_43

    .line 1954
    :cond_5a
    const/4 v15, 0x0

    .line 1955
    :goto_43
    invoke-virtual {v1, v15}, LU/l;->a(Ljava/lang/String;)LU/l;

    .line 1956
    .line 1957
    .line 1958
    move-result-object v4

    .line 1959
    iget-object v6, v3, LT0/n;->j:LU/p;

    .line 1960
    .line 1961
    invoke-virtual {v6}, LU/p;->a()LU/o;

    .line 1962
    .line 1963
    .line 1964
    move-result-object v6

    .line 1965
    iput-object v4, v6, LU/o;->q:LU/l;

    .line 1966
    .line 1967
    new-instance v4, LU/p;

    .line 1968
    .line 1969
    invoke-direct {v4, v6}, LU/p;-><init>(LU/o;)V

    .line 1970
    .line 1971
    .line 1972
    iget-object v3, v3, LT0/n;->a:Lz0/F;

    .line 1973
    .line 1974
    invoke-interface {v3, v4}, Lz0/F;->a(LU/p;)V

    .line 1975
    .line 1976
    .line 1977
    add-int/lit8 v5, v5, 0x1

    .line 1978
    .line 1979
    goto :goto_41

    .line 1980
    :cond_5b
    iget-wide v1, v0, LT0/o;->A:J

    .line 1981
    .line 1982
    cmp-long v1, v1, v16

    .line 1983
    .line 1984
    if-eqz v1, :cond_0

    .line 1985
    .line 1986
    invoke-virtual {v14}, Landroid/util/SparseArray;->size()I

    .line 1987
    .line 1988
    .line 1989
    move-result v1

    .line 1990
    :goto_44
    if-ge v12, v1, :cond_5e

    .line 1991
    .line 1992
    invoke-virtual {v14, v12}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1993
    .line 1994
    .line 1995
    move-result-object v2

    .line 1996
    check-cast v2, LT0/n;

    .line 1997
    .line 1998
    iget-wide v3, v0, LT0/o;->A:J

    .line 1999
    .line 2000
    iget v5, v2, LT0/n;->f:I

    .line 2001
    .line 2002
    :goto_45
    iget-object v6, v2, LT0/n;->b:LT0/z;

    .line 2003
    .line 2004
    iget v7, v6, LT0/z;->e:I

    .line 2005
    .line 2006
    if-ge v5, v7, :cond_5d

    .line 2007
    .line 2008
    iget-object v7, v6, LT0/z;->i:[J

    .line 2009
    .line 2010
    aget-wide v8, v7, v5

    .line 2011
    .line 2012
    cmp-long v7, v8, v3

    .line 2013
    .line 2014
    if-gtz v7, :cond_5d

    .line 2015
    .line 2016
    iget-object v6, v6, LT0/z;->j:[Z

    .line 2017
    .line 2018
    aget-boolean v6, v6, v5

    .line 2019
    .line 2020
    if-eqz v6, :cond_5c

    .line 2021
    .line 2022
    iput v5, v2, LT0/n;->i:I

    .line 2023
    .line 2024
    :cond_5c
    add-int/lit8 v5, v5, 0x1

    .line 2025
    .line 2026
    goto :goto_45

    .line 2027
    :cond_5d
    add-int/lit8 v12, v12, 0x1

    .line 2028
    .line 2029
    goto :goto_44

    .line 2030
    :cond_5e
    move-wide/from16 v2, v16

    .line 2031
    .line 2032
    iput-wide v2, v0, LT0/o;->A:J

    .line 2033
    .line 2034
    goto/16 :goto_0

    .line 2035
    .line 2036
    :cond_5f
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 2037
    .line 2038
    .line 2039
    move-result v2

    .line 2040
    if-nez v2, :cond_0

    .line 2041
    .line 2042
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 2043
    .line 2044
    .line 2045
    move-result-object v1

    .line 2046
    check-cast v1, LY/d;

    .line 2047
    .line 2048
    iget-object v1, v1, LY/d;->o:Ljava/util/ArrayList;

    .line 2049
    .line 2050
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2051
    .line 2052
    .line 2053
    goto/16 :goto_0

    .line 2054
    .line 2055
    :cond_60
    invoke-virtual {v0}, LT0/o;->f()V

    .line 2056
    .line 2057
    .line 2058
    return-void
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method
