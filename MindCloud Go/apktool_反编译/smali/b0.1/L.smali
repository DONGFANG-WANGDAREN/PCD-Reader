.class public final Lb0/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;
.implements Lr0/y;
.implements Lb0/g0;
.implements Lx0/s;


# static fields
.field public static final q0:J


# instance fields
.field public final A:Lb0/s;

.field public final B:Lb0/U;

.field public final C:Lb0/d0;

.field public final D:Lb0/e;

.field public final E:J

.field public final F:Lc0/m;

.field public final G:Lc0/f;

.field public final H:LX/D;

.field public final I:Z

.field public final J:LV/e;

.field public final K:Z

.field public L:Lb0/o0;

.field public M:Lb0/n0;

.field public N:Z

.field public O:Z

.field public P:Lb0/K;

.field public Q:I

.field public R:Lb0/e0;

.field public S:Lb0/I;

.field public T:Z

.field public U:Z

.field public V:Z

.field public W:Z

.field public X:J

.field public Y:Z

.field public Z:I

.field public a0:Z

.field public b0:Z

.field public c0:Z

.field public d0:Z

.field public e0:I

.field public f0:Lb0/K;

.field public g0:J

.field public h0:J

.field public i0:I

.field public j0:Z

.field public final k:[Lb0/m0;

.field public k0:Lb0/j;

.field public final l:[Lb0/a;

.field public l0:J

.field public final m:[Z

.field public m0:Lb0/n;

.field public final n:Lu0/u;

.field public n0:J

.field public final o:Lu0/v;

.field public o0:Z

.field public final p:Lb0/N;

.field public p0:F

.field public final q:Lv0/d;

.field public final r:LX/D;

.field public final s:Lb0/f0;

.field public final t:Landroid/os/Looper;

.field public final u:LU/S;

.field public final v:LU/Q;

.field public final w:J

.field public final x:LX2/h;

.field public final y:Ljava/util/ArrayList;

.field public final z:LX/B;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x2710

    .line 2
    .line 3
    invoke-static {v0, v1}, LX/G;->Z(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sput-wide v0, Lb0/L;->q0:J

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;[Lb0/a;[Lb0/a;Lu0/u;Lu0/v;Lb0/N;Lv0/d;ILc0/f;Lb0/o0;Lb0/e;JLandroid/os/Looper;LX/B;Lb0/s;Lc0/m;Lb0/n;Lx0/s;Z)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    move-object/from16 v2, p4

    move-object/from16 v3, p6

    move-object/from16 v4, p7

    move-object/from16 v5, p9

    move-object/from16 v6, p15

    move-object/from16 v7, p17

    move-object/from16 v8, p18

    .line 1
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    iput-wide v9, v1, Lb0/L;->n0:J

    move-object/from16 v11, p16

    .line 3
    iput-object v11, v1, Lb0/L;->A:Lb0/s;

    .line 4
    iput-object v2, v1, Lb0/L;->n:Lu0/u;

    move-object/from16 v11, p5

    .line 5
    iput-object v11, v1, Lb0/L;->o:Lu0/v;

    .line 6
    iput-object v3, v1, Lb0/L;->p:Lb0/N;

    .line 7
    iput-object v4, v1, Lb0/L;->q:Lv0/d;

    move/from16 v12, p8

    .line 8
    iput v12, v1, Lb0/L;->Z:I

    const/4 v12, 0x0

    .line 9
    iput-boolean v12, v1, Lb0/L;->a0:Z

    move-object/from16 v13, p10

    .line 10
    iput-object v13, v1, Lb0/L;->L:Lb0/o0;

    move-object/from16 v13, p11

    .line 11
    iput-object v13, v1, Lb0/L;->D:Lb0/e;

    move-wide/from16 v13, p12

    .line 12
    iput-wide v13, v1, Lb0/L;->E:J

    .line 13
    iput-boolean v12, v1, Lb0/L;->U:Z

    .line 14
    iput-object v6, v1, Lb0/L;->z:LX/B;

    .line 15
    iput-object v7, v1, Lb0/L;->F:Lc0/m;

    .line 16
    iput-object v8, v1, Lb0/L;->m0:Lb0/n;

    .line 17
    iput-object v5, v1, Lb0/L;->G:Lc0/f;

    const/high16 v13, 0x3f800000    # 1.0f

    .line 18
    iput v13, v1, Lb0/L;->p0:F

    .line 19
    sget-object v13, Lb0/n0;->b:Lb0/n0;

    iput-object v13, v1, Lb0/L;->M:Lb0/n0;

    move/from16 v13, p20

    .line 20
    iput-boolean v13, v1, Lb0/L;->K:Z

    .line 21
    iput-wide v9, v1, Lb0/L;->l0:J

    .line 22
    iput-wide v9, v1, Lb0/L;->X:J

    .line 23
    check-cast v3, Lb0/g;

    .line 24
    iget-wide v9, v3, Lb0/g;->n:J

    .line 25
    iput-wide v9, v1, Lb0/L;->w:J

    .line 26
    sget-object v3, LU/T;->a:LU/P;

    .line 27
    invoke-static {v11}, Lb0/e0;->k(Lu0/v;)Lb0/e0;

    move-result-object v3

    iput-object v3, v1, Lb0/L;->R:Lb0/e0;

    .line 28
    new-instance v9, Lb0/I;

    invoke-direct {v9, v3}, Lb0/I;-><init>(Lb0/e0;)V

    iput-object v9, v1, Lb0/L;->S:Lb0/I;

    .line 29
    array-length v3, v0

    new-array v3, v3, [Lb0/a;

    iput-object v3, v1, Lb0/L;->l:[Lb0/a;

    .line 30
    array-length v3, v0

    new-array v3, v3, [Z

    iput-object v3, v1, Lb0/L;->m:[Z

    .line 31
    move-object v3, v2

    check-cast v3, Lu0/p;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    array-length v9, v0

    new-array v9, v9, [Lb0/m0;

    iput-object v9, v1, Lb0/L;->k:[Lb0/m0;

    move v9, v12

    move v10, v9

    .line 33
    :goto_0
    array-length v11, v0

    const/4 v13, 0x1

    if-ge v9, v11, :cond_1

    .line 34
    aget-object v11, v0, v9

    .line 35
    iput v9, v11, Lb0/a;->o:I

    .line 36
    iput-object v7, v11, Lb0/a;->p:Lc0/m;

    .line 37
    iput-object v6, v11, Lb0/a;->q:LX/B;

    .line 38
    iget-object v14, v1, Lb0/L;->l:[Lb0/a;

    aput-object v11, v14, v9

    .line 39
    iget-object v11, v1, Lb0/L;->l:[Lb0/a;

    aget-object v11, v11, v9

    .line 40
    iget-object v14, v11, Lb0/a;->k:Ljava/lang/Object;

    monitor-enter v14

    .line 41
    :try_start_0
    iput-object v3, v11, Lb0/a;->B:Lu0/p;

    .line 42
    monitor-exit v14
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    aget-object v11, p3, v9

    if-eqz v11, :cond_0

    .line 44
    iput v9, v11, Lb0/a;->o:I

    .line 45
    iput-object v7, v11, Lb0/a;->p:Lc0/m;

    .line 46
    iput-object v6, v11, Lb0/a;->q:LX/B;

    move v10, v13

    .line 47
    :cond_0
    iget-object v13, v1, Lb0/L;->k:[Lb0/m0;

    new-instance v14, Lb0/m0;

    aget-object v15, v0, v9

    invoke-direct {v14, v15, v11, v9}, Lb0/m0;-><init>(Lb0/a;Lb0/a;I)V

    aput-object v14, v13, v9

    add-int/lit8 v9, v9, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 48
    :try_start_1
    monitor-exit v14
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    .line 49
    :cond_1
    iput-boolean v10, v1, Lb0/L;->I:Z

    .line 50
    new-instance v0, LX2/h;

    invoke-direct {v0, v1, v6}, LX2/h;-><init>(Lb0/L;LX/B;)V

    iput-object v0, v1, Lb0/L;->x:LX2/h;

    .line 51
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, v1, Lb0/L;->y:Ljava/util/ArrayList;

    .line 52
    new-instance v0, LU/S;

    invoke-direct {v0}, LU/S;-><init>()V

    iput-object v0, v1, Lb0/L;->u:LU/S;

    .line 53
    new-instance v0, LU/Q;

    invoke-direct {v0}, LU/Q;-><init>()V

    iput-object v0, v1, Lb0/L;->v:LU/Q;

    .line 54
    iget-object v0, v2, Lu0/u;->a:Lb0/L;

    if-nez v0, :cond_2

    move v0, v13

    goto :goto_1

    :cond_2
    move v0, v12

    :goto_1
    invoke-static {v0}, La/a;->u(Z)V

    .line 55
    iput-object v1, v2, Lu0/u;->a:Lb0/L;

    .line 56
    iput-object v4, v2, Lu0/u;->b:Lv0/d;

    .line 57
    iput-boolean v13, v1, Lb0/L;->j0:Z

    const/4 v0, 0x0

    move-object/from16 v2, p14

    .line 58
    invoke-virtual {v6, v2, v0}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    move-result-object v0

    iput-object v0, v1, Lb0/L;->H:LX/D;

    .line 59
    new-instance v2, Lb0/U;

    new-instance v3, LE0/a;

    const/16 v4, 0xf

    invoke-direct {v3, v4, v1}, LE0/a;-><init>(ILjava/lang/Object;)V

    invoke-direct {v2, v5, v0, v3, v8}, Lb0/U;-><init>(Lc0/f;LX/D;LE0/a;Lb0/n;)V

    iput-object v2, v1, Lb0/L;->B:Lb0/U;

    .line 60
    new-instance v2, Lb0/d0;

    invoke-direct {v2, v1, v5, v0, v7}, Lb0/d0;-><init>(Lb0/L;Lc0/f;LX/D;Lc0/m;)V

    iput-object v2, v1, Lb0/L;->C:Lb0/d0;

    .line 61
    new-instance v0, Lb0/f0;

    .line 62
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 63
    new-instance v2, Ljava/lang/Object;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, v0, Lb0/f0;->b:Ljava/lang/Object;

    const/4 v2, 0x0

    .line 64
    iput-object v2, v0, Lb0/f0;->c:Ljava/lang/Object;

    .line 65
    iput-object v2, v0, Lb0/f0;->d:Ljava/lang/Object;

    const/4 v2, 0x0

    .line 66
    iput v2, v0, Lb0/f0;->a:I

    .line 67
    iput-object v0, v1, Lb0/L;->s:Lb0/f0;

    .line 68
    iget-object v2, v0, Lb0/f0;->b:Ljava/lang/Object;

    monitor-enter v2

    .line 69
    :try_start_2
    iget-object v3, v0, Lb0/f0;->c:Ljava/lang/Object;

    check-cast v3, Landroid/os/Looper;

    if-nez v3, :cond_4

    .line 70
    iget v3, v0, Lb0/f0;->a:I

    if-nez v3, :cond_3

    iget-object v3, v0, Lb0/f0;->d:Ljava/lang/Object;

    check-cast v3, Landroid/os/HandlerThread;

    if-nez v3, :cond_3

    move v12, v13

    :cond_3
    invoke-static {v12}, La/a;->u(Z)V

    .line 71
    new-instance v3, Landroid/os/HandlerThread;

    const-string v4, "ExoPlayer:Playback"

    const/16 v5, -0x10

    invoke-direct {v3, v4, v5}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    iput-object v3, v0, Lb0/f0;->d:Ljava/lang/Object;

    .line 72
    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    .line 73
    iget-object v3, v0, Lb0/f0;->d:Ljava/lang/Object;

    check-cast v3, Landroid/os/HandlerThread;

    invoke-virtual {v3}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v3

    iput-object v3, v0, Lb0/f0;->c:Ljava/lang/Object;

    goto :goto_2

    :catchall_1
    move-exception v0

    goto :goto_3

    .line 74
    :cond_4
    :goto_2
    iget v3, v0, Lb0/f0;->a:I

    add-int/2addr v3, v13

    iput v3, v0, Lb0/f0;->a:I

    .line 75
    iget-object v0, v0, Lb0/f0;->c:Ljava/lang/Object;

    check-cast v0, Landroid/os/Looper;

    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 76
    iput-object v0, v1, Lb0/L;->t:Landroid/os/Looper;

    .line 77
    invoke-virtual {v6, v0, v1}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    move-result-object v2

    iput-object v2, v1, Lb0/L;->r:LX/D;

    .line 78
    new-instance v3, LV/e;

    move-object/from16 v4, p1

    invoke-direct {v3, v4, v0, v1}, LV/e;-><init>(Landroid/content/Context;Landroid/os/Looper;Lb0/L;)V

    iput-object v3, v1, Lb0/L;->J:LV/e;

    .line 79
    new-instance v0, Lb0/F;

    move-object/from16 v3, p19

    invoke-direct {v0, v1, v3}, Lb0/F;-><init>(Lb0/L;Lx0/s;)V

    const/16 v3, 0x23

    .line 80
    invoke-virtual {v2, v3, v0}, LX/D;->a(ILjava/lang/Object;)LX/C;

    move-result-object v0

    .line 81
    invoke-virtual {v0}, LX/C;->b()V

    return-void

    .line 82
    :goto_3
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0
.end method

.method public static S(LU/T;Lb0/K;ZIZLU/S;LU/Q;)Landroid/util/Pair;
    .locals 9

    .line 1
    iget-object v0, p1, Lb0/K;->a:LU/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LU/T;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_2

    .line 10
    .line 11
    :cond_0
    invoke-virtual {v0}, LU/T;->p()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    move-object v2, p0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move-object v2, v0

    .line 20
    :goto_0
    :try_start_0
    iget v5, p1, Lb0/K;->b:I

    .line 21
    .line 22
    iget-wide v6, p1, Lb0/K;->c:J

    .line 23
    .line 24
    move-object v3, p5

    .line 25
    move-object v4, p6

    .line 26
    invoke-virtual/range {v2 .. v7}, LU/T;->i(LU/S;LU/Q;IJ)Landroid/util/Pair;

    .line 27
    .line 28
    .line 29
    move-result-object p5
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    move-object v5, v4

    .line 31
    move-object v4, v3

    .line 32
    invoke-virtual {p0, v2}, LU/T;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p6

    .line 36
    if-eqz p6, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    iget-object p6, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {p0, p6}, LU/T;->b(Ljava/lang/Object;)I

    .line 42
    .line 43
    .line 44
    move-result p6

    .line 45
    const/4 v0, -0x1

    .line 46
    if-eq p6, v0, :cond_4

    .line 47
    .line 48
    iget-object p2, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-virtual {v2, p2, v5}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iget-boolean p2, p2, LU/Q;->f:Z

    .line 55
    .line 56
    if-eqz p2, :cond_3

    .line 57
    .line 58
    iget p2, v5, LU/Q;->c:I

    .line 59
    .line 60
    const-wide/16 p3, 0x0

    .line 61
    .line 62
    invoke-virtual {v2, p2, v4, p3, p4}, LU/T;->m(ILU/S;J)LU/S;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    iget p2, p2, LU/S;->n:I

    .line 67
    .line 68
    iget-object p3, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-virtual {v2, p3}, LU/T;->b(Ljava/lang/Object;)I

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    if-ne p2, p3, :cond_3

    .line 75
    .line 76
    iget-object p2, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-virtual {p0, p2, v5}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    iget v6, p2, LU/Q;->c:I

    .line 83
    .line 84
    iget-wide v7, p1, Lb0/K;->c:J

    .line 85
    .line 86
    move-object v3, p0

    .line 87
    invoke-virtual/range {v3 .. v8}, LU/T;->i(LU/S;LU/Q;IJ)Landroid/util/Pair;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_3
    :goto_1
    return-object p5

    .line 93
    :cond_4
    move-object v3, p0

    .line 94
    if-eqz p2, :cond_5

    .line 95
    .line 96
    iget-object p0, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 97
    .line 98
    move p2, p3

    .line 99
    move p3, p4

    .line 100
    move-object p5, v2

    .line 101
    move-object p6, v3

    .line 102
    move-object p1, v5

    .line 103
    move-object p4, p0

    .line 104
    move-object p0, v4

    .line 105
    invoke-static/range {p0 .. p6}, Lb0/L;->T(LU/S;LU/Q;IZLjava/lang/Object;LU/T;LU/T;)I

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    if-eq v6, v0, :cond_5

    .line 110
    .line 111
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    invoke-virtual/range {v3 .. v8}, LU/T;->i(LU/S;LU/Q;IJ)Landroid/util/Pair;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0

    .line 121
    :catch_0
    :cond_5
    :goto_2
    const/4 p0, 0x0

    .line 122
    return-object p0
.end method

.method public static T(LU/S;LU/Q;IZLjava/lang/Object;LU/T;LU/T;)I
    .locals 12

    .line 1
    move-object v3, p0

    .line 2
    move-object v2, p1

    .line 3
    move-object/from16 v0, p4

    .line 4
    .line 5
    move-object/from16 v1, p5

    .line 6
    .line 7
    move-object/from16 v6, p6

    .line 8
    .line 9
    invoke-virtual {v1, v0, p1}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    iget v4, v4, LU/Q;->c:I

    .line 14
    .line 15
    const-wide/16 v7, 0x0

    .line 16
    .line 17
    invoke-virtual {v1, v4, p0, v7, v8}, LU/T;->m(ILU/S;J)LU/S;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    iget-object v4, v4, LU/S;->a:Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    move v5, v9

    .line 25
    :goto_0
    invoke-virtual {v6}, LU/T;->o()I

    .line 26
    .line 27
    .line 28
    move-result v10

    .line 29
    if-ge v5, v10, :cond_1

    .line 30
    .line 31
    invoke-virtual {v6, v5, p0, v7, v8}, LU/T;->m(ILU/S;J)LU/S;

    .line 32
    .line 33
    .line 34
    move-result-object v10

    .line 35
    iget-object v10, v10, LU/S;->a:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-virtual {v10, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v10

    .line 41
    if-eqz v10, :cond_0

    .line 42
    .line 43
    return v5

    .line 44
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {v1, v0}, LU/T;->b(Ljava/lang/Object;)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-virtual {v1}, LU/T;->h()I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    const/4 v8, -0x1

    .line 56
    move v11, v8

    .line 57
    move v10, v9

    .line 58
    :goto_1
    if-ge v10, v7, :cond_3

    .line 59
    .line 60
    if-ne v11, v8, :cond_3

    .line 61
    .line 62
    move-object v4, v1

    .line 63
    move v1, v0

    .line 64
    move-object v0, v4

    .line 65
    move v4, p2

    .line 66
    move v5, p3

    .line 67
    invoke-virtual/range {v0 .. v5}, LU/T;->d(ILU/Q;LU/S;IZ)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-ne v1, v8, :cond_2

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_2
    invoke-virtual {v0, v1}, LU/T;->l(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v6, v3}, LU/T;->b(Ljava/lang/Object;)I

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    add-int/lit8 v10, v10, 0x1

    .line 83
    .line 84
    move v3, v1

    .line 85
    move-object v1, v0

    .line 86
    move v0, v3

    .line 87
    move-object v3, p0

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    :goto_2
    if-ne v11, v8, :cond_4

    .line 90
    .line 91
    return v8

    .line 92
    :cond_4
    invoke-virtual {v6, v11, p1, v9}, LU/T;->f(ILU/Q;Z)LU/Q;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget v0, v0, LU/Q;->c:I

    .line 97
    .line 98
    return v0
.end method

.method public static z(Lb0/S;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_4

    .line 3
    .line 4
    :try_start_0
    iget-object v1, p0, Lb0/S;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iget-boolean v2, p0, Lb0/S;->e:Z

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    invoke-interface {v1}, Lr0/z;->r()V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v2, p0, Lb0/S;->c:[Lr0/c0;

    .line 15
    .line 16
    array-length v3, v2

    .line 17
    move v4, v0

    .line 18
    :goto_0
    if-ge v4, v3, :cond_2

    .line 19
    .line 20
    aget-object v5, v2, v4

    .line 21
    .line 22
    if-eqz v5, :cond_1

    .line 23
    .line 24
    invoke-interface {v5}, Lr0/c0;->a()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    :goto_1
    iget-boolean p0, p0, Lb0/S;->e:Z

    .line 31
    .line 32
    if-nez p0, :cond_3

    .line 33
    .line 34
    const-wide/16 v1, 0x0

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_3
    invoke-interface {v1}, Lr0/e0;->i()J

    .line 38
    .line 39
    .line 40
    move-result-wide v1

    .line 41
    :goto_2
    const-wide/high16 v3, -0x8000000000000000L

    .line 42
    .line 43
    cmp-long p0, v1, v3

    .line 44
    .line 45
    if-eqz p0, :cond_4

    .line 46
    .line 47
    const/4 p0, 0x1

    .line 48
    return p0

    .line 49
    :catch_0
    :cond_4
    return v0
.end method


# virtual methods
.method public final A(ILr0/B;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v1, v0, Lb0/U;->k:Lb0/S;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_5

    .line 7
    .line 8
    iget-object v1, v1, Lb0/S;->g:Lb0/T;

    .line 9
    .line 10
    iget-object v1, v1, Lb0/T;->a:Lr0/B;

    .line 11
    .line 12
    invoke-virtual {v1, p2}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-nez p2, :cond_0

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    iget-object p2, p0, Lb0/L;->k:[Lb0/m0;

    .line 20
    .line 21
    aget-object p1, p2, p1

    .line 22
    .line 23
    iget-object p2, v0, Lb0/U;->k:Lb0/S;

    .line 24
    .line 25
    iget v0, p1, Lb0/m0;->d:I

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const/4 v3, 0x1

    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    const/4 v1, 0x4

    .line 32
    if-ne v0, v1, :cond_2

    .line 33
    .line 34
    :cond_1
    invoke-virtual {p1, p2}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p1, Lb0/m0;->a:Lb0/a;

    .line 39
    .line 40
    if-ne v0, v1, :cond_2

    .line 41
    .line 42
    move v0, v3

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    move v0, v2

    .line 45
    :goto_0
    iget v1, p1, Lb0/m0;->d:I

    .line 46
    .line 47
    const/4 v4, 0x3

    .line 48
    if-ne v1, v4, :cond_3

    .line 49
    .line 50
    invoke-virtual {p1, p2}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iget-object p1, p1, Lb0/m0;->c:Lb0/a;

    .line 55
    .line 56
    if-ne p2, p1, :cond_3

    .line 57
    .line 58
    move p1, v3

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    move p1, v2

    .line 61
    :goto_1
    if-nez v0, :cond_4

    .line 62
    .line 63
    if-eqz p1, :cond_5

    .line 64
    .line 65
    :cond_4
    return v3

    .line 66
    :cond_5
    :goto_2
    return v2
.end method

.method public final A0()V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lb0/L;->B:Lb0/U;

    .line 4
    .line 5
    iget-object v1, v1, Lb0/U;->i:Lb0/S;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_d

    .line 10
    .line 11
    :cond_0
    iget-boolean v2, v1, Lb0/S;->e:Z

    .line 12
    .line 13
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    iget-object v2, v1, Lb0/S;->a:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-interface {v2}, Lr0/z;->j()J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move-wide v2, v10

    .line 28
    :goto_0
    cmp-long v4, v2, v10

    .line 29
    .line 30
    const/4 v12, 0x2

    .line 31
    const/16 v13, 0x10

    .line 32
    .line 33
    const/4 v14, 0x1

    .line 34
    const/4 v15, 0x0

    .line 35
    if-eqz v4, :cond_3

    .line 36
    .line 37
    invoke-virtual {v1}, Lb0/S;->g()Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_2

    .line 42
    .line 43
    iget-object v4, v0, Lb0/L;->B:Lb0/U;

    .line 44
    .line 45
    invoke-virtual {v4, v1}, Lb0/U;->n(Lb0/S;)I

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v15}, Lb0/L;->u(Z)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Lb0/L;->C()V

    .line 52
    .line 53
    .line 54
    :cond_2
    invoke-virtual {v0, v2, v3, v14}, Lb0/L;->Q(JZ)V

    .line 55
    .line 56
    .line 57
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 58
    .line 59
    iget-wide v4, v1, Lb0/e0;->s:J

    .line 60
    .line 61
    cmp-long v1, v2, v4

    .line 62
    .line 63
    if-eqz v1, :cond_13

    .line 64
    .line 65
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 66
    .line 67
    iget-object v4, v1, Lb0/e0;->b:Lr0/B;

    .line 68
    .line 69
    iget-wide v5, v1, Lb0/e0;->c:J

    .line 70
    .line 71
    const/4 v8, 0x1

    .line 72
    const/4 v9, 0x5

    .line 73
    move-object v1, v4

    .line 74
    move-wide v4, v5

    .line 75
    move-wide v6, v2

    .line 76
    invoke-virtual/range {v0 .. v9}, Lb0/L;->y(Lr0/B;JJJZI)Lb0/e0;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iput-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 81
    .line 82
    goto/16 :goto_7

    .line 83
    .line 84
    :cond_3
    iget-object v2, v0, Lb0/L;->x:LX2/h;

    .line 85
    .line 86
    iget-object v3, v0, Lb0/L;->B:Lb0/U;

    .line 87
    .line 88
    iget-object v3, v3, Lb0/U;->j:Lb0/S;

    .line 89
    .line 90
    if-eq v1, v3, :cond_4

    .line 91
    .line 92
    move v3, v14

    .line 93
    goto :goto_1

    .line 94
    :cond_4
    move v3, v15

    .line 95
    :goto_1
    iget-object v4, v2, LX2/h;->m:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v4, Lb0/p0;

    .line 98
    .line 99
    iget-object v5, v2, LX2/h;->o:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v5, Lb0/a;

    .line 102
    .line 103
    if-eqz v5, :cond_9

    .line 104
    .line 105
    invoke-virtual {v5}, Lb0/a;->m()Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-nez v5, :cond_9

    .line 110
    .line 111
    if-eqz v3, :cond_5

    .line 112
    .line 113
    iget-object v5, v2, LX2/h;->o:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v5, Lb0/a;

    .line 116
    .line 117
    iget v5, v5, Lb0/a;->r:I

    .line 118
    .line 119
    if-ne v5, v12, :cond_9

    .line 120
    .line 121
    :cond_5
    iget-object v5, v2, LX2/h;->o:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v5, Lb0/a;

    .line 124
    .line 125
    invoke-virtual {v5}, Lb0/a;->o()Z

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    if-nez v5, :cond_6

    .line 130
    .line 131
    if-nez v3, :cond_9

    .line 132
    .line 133
    iget-object v3, v2, LX2/h;->o:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v3, Lb0/a;

    .line 136
    .line 137
    invoke-virtual {v3}, Lb0/a;->l()Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_6

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_6
    iget-object v3, v2, LX2/h;->p:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v3, Lb0/Q;

    .line 147
    .line 148
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    invoke-interface {v3}, Lb0/Q;->e()J

    .line 152
    .line 153
    .line 154
    move-result-wide v5

    .line 155
    iget-boolean v7, v2, LX2/h;->k:Z

    .line 156
    .line 157
    if-eqz v7, :cond_8

    .line 158
    .line 159
    invoke-virtual {v4}, Lb0/p0;->e()J

    .line 160
    .line 161
    .line 162
    move-result-wide v7

    .line 163
    cmp-long v7, v5, v7

    .line 164
    .line 165
    if-gez v7, :cond_7

    .line 166
    .line 167
    iget-boolean v3, v4, Lb0/p0;->l:Z

    .line 168
    .line 169
    if-eqz v3, :cond_a

    .line 170
    .line 171
    invoke-virtual {v4}, Lb0/p0;->e()J

    .line 172
    .line 173
    .line 174
    move-result-wide v5

    .line 175
    invoke-virtual {v4, v5, v6}, Lb0/p0;->b(J)V

    .line 176
    .line 177
    .line 178
    iput-boolean v15, v4, Lb0/p0;->l:Z

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_7
    iput-boolean v15, v2, LX2/h;->k:Z

    .line 182
    .line 183
    iget-boolean v7, v2, LX2/h;->l:Z

    .line 184
    .line 185
    if-eqz v7, :cond_8

    .line 186
    .line 187
    invoke-virtual {v4}, Lb0/p0;->f()V

    .line 188
    .line 189
    .line 190
    :cond_8
    invoke-virtual {v4, v5, v6}, Lb0/p0;->b(J)V

    .line 191
    .line 192
    .line 193
    invoke-interface {v3}, Lb0/Q;->d()LU/J;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    iget-object v5, v4, Lb0/p0;->o:LU/J;

    .line 198
    .line 199
    invoke-virtual {v3, v5}, LU/J;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    if-nez v5, :cond_a

    .line 204
    .line 205
    invoke-virtual {v4, v3}, Lb0/p0;->c(LU/J;)V

    .line 206
    .line 207
    .line 208
    iget-object v4, v2, LX2/h;->n:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v4, Lb0/L;

    .line 211
    .line 212
    iget-object v4, v4, Lb0/L;->r:LX/D;

    .line 213
    .line 214
    invoke-virtual {v4, v13, v3}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    invoke-virtual {v3}, LX/C;->b()V

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_9
    :goto_2
    iput-boolean v14, v2, LX2/h;->k:Z

    .line 223
    .line 224
    iget-boolean v3, v2, LX2/h;->l:Z

    .line 225
    .line 226
    if-eqz v3, :cond_a

    .line 227
    .line 228
    invoke-virtual {v4}, Lb0/p0;->f()V

    .line 229
    .line 230
    .line 231
    :cond_a
    :goto_3
    invoke-virtual {v2}, LX2/h;->e()J

    .line 232
    .line 233
    .line 234
    move-result-wide v2

    .line 235
    iput-wide v2, v0, Lb0/L;->g0:J

    .line 236
    .line 237
    iget-wide v4, v1, Lb0/S;->p:J

    .line 238
    .line 239
    sub-long/2addr v2, v4

    .line 240
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 241
    .line 242
    iget-wide v4, v1, Lb0/e0;->s:J

    .line 243
    .line 244
    iget-object v1, v0, Lb0/L;->y:Ljava/util/ArrayList;

    .line 245
    .line 246
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    if-nez v1, :cond_11

    .line 251
    .line 252
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 253
    .line 254
    iget-object v1, v1, Lb0/e0;->b:Lr0/B;

    .line 255
    .line 256
    invoke-virtual {v1}, Lr0/B;->b()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-eqz v1, :cond_b

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_b
    iget-boolean v1, v0, Lb0/L;->j0:Z

    .line 264
    .line 265
    if-eqz v1, :cond_c

    .line 266
    .line 267
    iput-boolean v15, v0, Lb0/L;->j0:Z

    .line 268
    .line 269
    :cond_c
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 270
    .line 271
    iget-object v4, v1, Lb0/e0;->a:LU/T;

    .line 272
    .line 273
    iget-object v1, v1, Lb0/e0;->b:Lr0/B;

    .line 274
    .line 275
    iget-object v1, v1, Lr0/B;->a:Ljava/lang/Object;

    .line 276
    .line 277
    invoke-virtual {v4, v1}, LU/T;->b(Ljava/lang/Object;)I

    .line 278
    .line 279
    .line 280
    iget v1, v0, Lb0/L;->i0:I

    .line 281
    .line 282
    iget-object v4, v0, Lb0/L;->y:Ljava/util/ArrayList;

    .line 283
    .line 284
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 285
    .line 286
    .line 287
    move-result v4

    .line 288
    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    if-lez v1, :cond_e

    .line 293
    .line 294
    iget-object v4, v0, Lb0/L;->y:Ljava/util/ArrayList;

    .line 295
    .line 296
    add-int/lit8 v5, v1, -0x1

    .line 297
    .line 298
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    if-nez v4, :cond_d

    .line 303
    .line 304
    goto :goto_4

    .line 305
    :cond_d
    new-instance v1, Ljava/lang/ClassCastException;

    .line 306
    .line 307
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 308
    .line 309
    .line 310
    throw v1

    .line 311
    :cond_e
    :goto_4
    iget-object v4, v0, Lb0/L;->y:Ljava/util/ArrayList;

    .line 312
    .line 313
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 314
    .line 315
    .line 316
    move-result v4

    .line 317
    if-ge v1, v4, :cond_10

    .line 318
    .line 319
    iget-object v4, v0, Lb0/L;->y:Ljava/util/ArrayList;

    .line 320
    .line 321
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    if-nez v4, :cond_f

    .line 326
    .line 327
    goto :goto_5

    .line 328
    :cond_f
    new-instance v1, Ljava/lang/ClassCastException;

    .line 329
    .line 330
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 331
    .line 332
    .line 333
    throw v1

    .line 334
    :cond_10
    :goto_5
    iput v1, v0, Lb0/L;->i0:I

    .line 335
    .line 336
    :cond_11
    :goto_6
    iget-object v1, v0, Lb0/L;->x:LX2/h;

    .line 337
    .line 338
    invoke-virtual {v1}, LX2/h;->a()Z

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    if-eqz v1, :cond_12

    .line 343
    .line 344
    iget-object v1, v0, Lb0/L;->S:Lb0/I;

    .line 345
    .line 346
    iget-boolean v1, v1, Lb0/I;->c:Z

    .line 347
    .line 348
    xor-int/lit8 v8, v1, 0x1

    .line 349
    .line 350
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 351
    .line 352
    iget-object v4, v1, Lb0/e0;->b:Lr0/B;

    .line 353
    .line 354
    iget-wide v5, v1, Lb0/e0;->c:J

    .line 355
    .line 356
    const/4 v9, 0x6

    .line 357
    move-object v1, v4

    .line 358
    move-wide v4, v5

    .line 359
    move-wide v6, v2

    .line 360
    invoke-virtual/range {v0 .. v9}, Lb0/L;->y(Lr0/B;JJJZI)Lb0/e0;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    iput-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 365
    .line 366
    goto :goto_7

    .line 367
    :cond_12
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 368
    .line 369
    iput-wide v2, v1, Lb0/e0;->s:J

    .line 370
    .line 371
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 372
    .line 373
    .line 374
    move-result-wide v2

    .line 375
    iput-wide v2, v1, Lb0/e0;->t:J

    .line 376
    .line 377
    :cond_13
    :goto_7
    iget-object v1, v0, Lb0/L;->B:Lb0/U;

    .line 378
    .line 379
    iget-object v1, v1, Lb0/U;->l:Lb0/S;

    .line 380
    .line 381
    iget-object v2, v0, Lb0/L;->R:Lb0/e0;

    .line 382
    .line 383
    invoke-virtual {v1}, Lb0/S;->d()J

    .line 384
    .line 385
    .line 386
    move-result-wide v3

    .line 387
    iput-wide v3, v2, Lb0/e0;->q:J

    .line 388
    .line 389
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 390
    .line 391
    iget-wide v2, v1, Lb0/e0;->q:J

    .line 392
    .line 393
    invoke-virtual {v0, v2, v3}, Lb0/L;->o(J)J

    .line 394
    .line 395
    .line 396
    move-result-wide v2

    .line 397
    iput-wide v2, v1, Lb0/e0;->r:J

    .line 398
    .line 399
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 400
    .line 401
    iget-boolean v2, v1, Lb0/e0;->l:Z

    .line 402
    .line 403
    if-eqz v2, :cond_1d

    .line 404
    .line 405
    iget v2, v1, Lb0/e0;->e:I

    .line 406
    .line 407
    const/4 v3, 0x3

    .line 408
    if-ne v2, v3, :cond_1d

    .line 409
    .line 410
    iget-object v2, v1, Lb0/e0;->a:LU/T;

    .line 411
    .line 412
    iget-object v1, v1, Lb0/e0;->b:Lr0/B;

    .line 413
    .line 414
    invoke-virtual {v0, v2, v1}, Lb0/L;->r0(LU/T;Lr0/B;)Z

    .line 415
    .line 416
    .line 417
    move-result v1

    .line 418
    if-eqz v1, :cond_1d

    .line 419
    .line 420
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 421
    .line 422
    iget-object v2, v1, Lb0/e0;->o:LU/J;

    .line 423
    .line 424
    iget v2, v2, LU/J;->a:F

    .line 425
    .line 426
    const/high16 v4, 0x3f800000    # 1.0f

    .line 427
    .line 428
    cmpl-float v2, v2, v4

    .line 429
    .line 430
    if-nez v2, :cond_1d

    .line 431
    .line 432
    iget-object v2, v0, Lb0/L;->D:Lb0/e;

    .line 433
    .line 434
    iget-object v5, v1, Lb0/e0;->a:LU/T;

    .line 435
    .line 436
    iget-object v6, v1, Lb0/e0;->b:Lr0/B;

    .line 437
    .line 438
    iget-object v6, v6, Lr0/B;->a:Ljava/lang/Object;

    .line 439
    .line 440
    iget-wide v7, v1, Lb0/e0;->s:J

    .line 441
    .line 442
    invoke-virtual {v0, v5, v6, v7, v8}, Lb0/L;->l(LU/T;Ljava/lang/Object;J)J

    .line 443
    .line 444
    .line 445
    move-result-wide v5

    .line 446
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 447
    .line 448
    iget-wide v7, v1, Lb0/e0;->r:J

    .line 449
    .line 450
    move-wide/from16 v16, v10

    .line 451
    .line 452
    iget-wide v10, v2, Lb0/e;->c:J

    .line 453
    .line 454
    cmp-long v1, v10, v16

    .line 455
    .line 456
    if-nez v1, :cond_14

    .line 457
    .line 458
    goto/16 :goto_c

    .line 459
    .line 460
    :cond_14
    sub-long v7, v5, v7

    .line 461
    .line 462
    iget-wide v9, v2, Lb0/e;->m:J

    .line 463
    .line 464
    cmp-long v1, v9, v16

    .line 465
    .line 466
    if-nez v1, :cond_15

    .line 467
    .line 468
    iput-wide v7, v2, Lb0/e;->m:J

    .line 469
    .line 470
    const-wide/16 v7, 0x0

    .line 471
    .line 472
    iput-wide v7, v2, Lb0/e;->n:J

    .line 473
    .line 474
    goto :goto_8

    .line 475
    :cond_15
    long-to-float v1, v9

    .line 476
    const v9, 0x3f7fbe77    # 0.999f

    .line 477
    .line 478
    .line 479
    mul-float/2addr v1, v9

    .line 480
    long-to-float v10, v7

    .line 481
    const v11, 0x3a831200    # 9.999871E-4f

    .line 482
    .line 483
    .line 484
    mul-float/2addr v10, v11

    .line 485
    add-float/2addr v10, v1

    .line 486
    move v1, v9

    .line 487
    float-to-long v9, v10

    .line 488
    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 489
    .line 490
    .line 491
    move-result-wide v9

    .line 492
    iput-wide v9, v2, Lb0/e;->m:J

    .line 493
    .line 494
    sub-long/2addr v7, v9

    .line 495
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(J)J

    .line 496
    .line 497
    .line 498
    move-result-wide v7

    .line 499
    iget-wide v9, v2, Lb0/e;->n:J

    .line 500
    .line 501
    long-to-float v9, v9

    .line 502
    mul-float/2addr v9, v1

    .line 503
    long-to-float v1, v7

    .line 504
    mul-float/2addr v11, v1

    .line 505
    add-float/2addr v11, v9

    .line 506
    float-to-long v7, v11

    .line 507
    iput-wide v7, v2, Lb0/e;->n:J

    .line 508
    .line 509
    :goto_8
    iget-wide v7, v2, Lb0/e;->l:J

    .line 510
    .line 511
    cmp-long v1, v7, v16

    .line 512
    .line 513
    if-eqz v1, :cond_16

    .line 514
    .line 515
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 516
    .line 517
    .line 518
    move-result-wide v9

    .line 519
    const-wide/16 v18, 0x3e8

    .line 520
    .line 521
    iget-wide v7, v2, Lb0/e;->l:J

    .line 522
    .line 523
    sub-long/2addr v9, v7

    .line 524
    cmp-long v1, v9, v18

    .line 525
    .line 526
    if-gez v1, :cond_17

    .line 527
    .line 528
    iget v4, v2, Lb0/e;->k:F

    .line 529
    .line 530
    goto/16 :goto_c

    .line 531
    .line 532
    :cond_16
    const-wide/16 v18, 0x3e8

    .line 533
    .line 534
    :cond_17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 535
    .line 536
    .line 537
    move-result-wide v7

    .line 538
    iput-wide v7, v2, Lb0/e;->l:J

    .line 539
    .line 540
    iget-wide v7, v2, Lb0/e;->m:J

    .line 541
    .line 542
    const-wide/16 v20, 0x3

    .line 543
    .line 544
    iget-wide v9, v2, Lb0/e;->n:J

    .line 545
    .line 546
    mul-long v9, v9, v20

    .line 547
    .line 548
    add-long v24, v9, v7

    .line 549
    .line 550
    iget-wide v7, v2, Lb0/e;->h:J

    .line 551
    .line 552
    cmp-long v1, v7, v24

    .line 553
    .line 554
    if-lez v1, :cond_1a

    .line 555
    .line 556
    invoke-static/range {v18 .. v19}, LX/G;->M(J)J

    .line 557
    .line 558
    .line 559
    move-result-wide v8

    .line 560
    iget v1, v2, Lb0/e;->k:F

    .line 561
    .line 562
    sub-float/2addr v1, v4

    .line 563
    long-to-float v8, v8

    .line 564
    mul-float/2addr v1, v8

    .line 565
    float-to-long v9, v1

    .line 566
    iget v1, v2, Lb0/e;->i:F

    .line 567
    .line 568
    sub-float/2addr v1, v4

    .line 569
    mul-float/2addr v1, v8

    .line 570
    const v11, 0x33d6bf95    # 1.0E-7f

    .line 571
    .line 572
    .line 573
    float-to-long v7, v1

    .line 574
    add-long/2addr v9, v7

    .line 575
    iget-wide v7, v2, Lb0/e;->e:J

    .line 576
    .line 577
    move/from16 v18, v11

    .line 578
    .line 579
    move v1, v12

    .line 580
    iget-wide v11, v2, Lb0/e;->h:J

    .line 581
    .line 582
    sub-long/2addr v11, v9

    .line 583
    new-array v9, v3, [J

    .line 584
    .line 585
    aput-wide v24, v9, v15

    .line 586
    .line 587
    aput-wide v7, v9, v14

    .line 588
    .line 589
    aput-wide v11, v9, v1

    .line 590
    .line 591
    aget-wide v7, v9, v15

    .line 592
    .line 593
    :goto_9
    if-ge v14, v3, :cond_19

    .line 594
    .line 595
    aget-wide v10, v9, v14

    .line 596
    .line 597
    cmp-long v1, v10, v7

    .line 598
    .line 599
    if-lez v1, :cond_18

    .line 600
    .line 601
    move-wide v7, v10

    .line 602
    :cond_18
    add-int/lit8 v14, v14, 0x1

    .line 603
    .line 604
    goto :goto_9

    .line 605
    :cond_19
    iput-wide v7, v2, Lb0/e;->h:J

    .line 606
    .line 607
    goto :goto_a

    .line 608
    :cond_1a
    const v18, 0x33d6bf95    # 1.0E-7f

    .line 609
    .line 610
    .line 611
    iget v1, v2, Lb0/e;->k:F

    .line 612
    .line 613
    sub-float/2addr v1, v4

    .line 614
    const/4 v3, 0x0

    .line 615
    invoke-static {v3, v1}, Ljava/lang/Math;->max(FF)F

    .line 616
    .line 617
    .line 618
    move-result v1

    .line 619
    div-float v1, v1, v18

    .line 620
    .line 621
    float-to-long v7, v1

    .line 622
    sub-long v20, v5, v7

    .line 623
    .line 624
    iget-wide v7, v2, Lb0/e;->h:J

    .line 625
    .line 626
    move-wide/from16 v22, v7

    .line 627
    .line 628
    invoke-static/range {v20 .. v25}, LX/G;->k(JJJ)J

    .line 629
    .line 630
    .line 631
    move-result-wide v7

    .line 632
    iput-wide v7, v2, Lb0/e;->h:J

    .line 633
    .line 634
    iget-wide v9, v2, Lb0/e;->g:J

    .line 635
    .line 636
    cmp-long v1, v9, v16

    .line 637
    .line 638
    if-eqz v1, :cond_1b

    .line 639
    .line 640
    cmp-long v1, v7, v9

    .line 641
    .line 642
    if-lez v1, :cond_1b

    .line 643
    .line 644
    iput-wide v9, v2, Lb0/e;->h:J

    .line 645
    .line 646
    :cond_1b
    :goto_a
    iget-wide v7, v2, Lb0/e;->h:J

    .line 647
    .line 648
    sub-long/2addr v5, v7

    .line 649
    invoke-static {v5, v6}, Ljava/lang/Math;->abs(J)J

    .line 650
    .line 651
    .line 652
    move-result-wide v7

    .line 653
    iget-wide v9, v2, Lb0/e;->a:J

    .line 654
    .line 655
    cmp-long v1, v7, v9

    .line 656
    .line 657
    if-gez v1, :cond_1c

    .line 658
    .line 659
    iput v4, v2, Lb0/e;->k:F

    .line 660
    .line 661
    goto :goto_b

    .line 662
    :cond_1c
    long-to-float v1, v5

    .line 663
    mul-float v7, v18, v1

    .line 664
    .line 665
    add-float/2addr v7, v4

    .line 666
    iget v1, v2, Lb0/e;->j:F

    .line 667
    .line 668
    iget v3, v2, Lb0/e;->i:F

    .line 669
    .line 670
    invoke-static {v7, v1, v3}, LX/G;->i(FFF)F

    .line 671
    .line 672
    .line 673
    move-result v1

    .line 674
    iput v1, v2, Lb0/e;->k:F

    .line 675
    .line 676
    :goto_b
    iget v4, v2, Lb0/e;->k:F

    .line 677
    .line 678
    :goto_c
    iget-object v1, v0, Lb0/L;->x:LX2/h;

    .line 679
    .line 680
    invoke-virtual {v1}, LX2/h;->d()LU/J;

    .line 681
    .line 682
    .line 683
    move-result-object v1

    .line 684
    iget v1, v1, LU/J;->a:F

    .line 685
    .line 686
    cmpl-float v1, v1, v4

    .line 687
    .line 688
    if-eqz v1, :cond_1d

    .line 689
    .line 690
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 691
    .line 692
    iget-object v1, v1, Lb0/e0;->o:LU/J;

    .line 693
    .line 694
    new-instance v2, LU/J;

    .line 695
    .line 696
    iget v1, v1, LU/J;->b:F

    .line 697
    .line 698
    invoke-direct {v2, v4, v1}, LU/J;-><init>(FF)V

    .line 699
    .line 700
    .line 701
    iget-object v1, v0, Lb0/L;->r:LX/D;

    .line 702
    .line 703
    invoke-virtual {v1, v13}, LX/D;->d(I)V

    .line 704
    .line 705
    .line 706
    iget-object v1, v0, Lb0/L;->x:LX2/h;

    .line 707
    .line 708
    invoke-virtual {v1, v2}, LX2/h;->c(LU/J;)V

    .line 709
    .line 710
    .line 711
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 712
    .line 713
    iget-object v1, v1, Lb0/e0;->o:LU/J;

    .line 714
    .line 715
    iget-object v2, v0, Lb0/L;->x:LX2/h;

    .line 716
    .line 717
    invoke-virtual {v2}, LX2/h;->d()LU/J;

    .line 718
    .line 719
    .line 720
    move-result-object v2

    .line 721
    iget v2, v2, LU/J;->a:F

    .line 722
    .line 723
    invoke-virtual {v0, v1, v2, v15, v15}, Lb0/L;->x(LU/J;FZZ)V

    .line 724
    .line 725
    .line 726
    :cond_1d
    :goto_d
    return-void
.end method

.method public final B()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/U;->i:Lb0/S;

    .line 4
    .line 5
    iget-object v1, v0, Lb0/S;->g:Lb0/T;

    .line 6
    .line 7
    iget-wide v1, v1, Lb0/T;->e:J

    .line 8
    .line 9
    iget-boolean v0, v0, Lb0/S;->e:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    cmp-long v0, v1, v3

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 23
    .line 24
    iget-wide v3, v0, Lb0/e0;->s:J

    .line 25
    .line 26
    cmp-long v0, v3, v1

    .line 27
    .line 28
    if-ltz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Lb0/L;->q0()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    :cond_0
    const/4 v0, 0x1

    .line 37
    return v0

    .line 38
    :cond_1
    const/4 v0, 0x0

    .line 39
    return v0
.end method

.method public final B0(LU/T;Lr0/B;LU/T;Lr0/B;JZ)V
    .locals 8

    .line 1
    invoke-virtual {p0, p1, p2}, Lb0/L;->r0(LU/T;Lr0/B;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p2, Lr0/B;->a:Ljava/lang/Object;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p2}, Lr0/B;->b()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    sget-object p1, LU/J;->d:LU/J;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 19
    .line 20
    iget-object p1, p1, Lb0/e0;->o:LU/J;

    .line 21
    .line 22
    :goto_0
    iget-object p2, p0, Lb0/L;->x:LX2/h;

    .line 23
    .line 24
    invoke-virtual {p2}, LX2/h;->d()LU/J;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-virtual {p3, p1}, LU/J;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    if-nez p3, :cond_7

    .line 33
    .line 34
    iget-object p3, p0, Lb0/L;->r:LX/D;

    .line 35
    .line 36
    const/16 p4, 0x10

    .line 37
    .line 38
    invoke-virtual {p3, p4}, LX/D;->d(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, p1}, LX2/h;->c(LU/J;)V

    .line 42
    .line 43
    .line 44
    iget-object p2, p0, Lb0/L;->R:Lb0/e0;

    .line 45
    .line 46
    iget-object p2, p2, Lb0/e0;->o:LU/J;

    .line 47
    .line 48
    iget p1, p1, LU/J;->a:F

    .line 49
    .line 50
    const/4 p3, 0x0

    .line 51
    invoke-virtual {p0, p2, p1, p3, p3}, Lb0/L;->x(LU/J;FZZ)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_1
    iget-object p2, p0, Lb0/L;->v:LU/Q;

    .line 56
    .line 57
    invoke-virtual {p1, v1, p2}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget v0, v0, LU/Q;->c:I

    .line 62
    .line 63
    iget-object v2, p0, Lb0/L;->u:LU/S;

    .line 64
    .line 65
    invoke-virtual {p1, v0, v2}, LU/T;->n(ILU/S;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, v2, LU/S;->j:LU/w;

    .line 69
    .line 70
    iget-object v3, p0, Lb0/L;->D:Lb0/e;

    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    iget-wide v4, v0, LU/w;->a:J

    .line 76
    .line 77
    invoke-static {v4, v5}, LX/G;->M(J)J

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    iput-wide v4, v3, Lb0/e;->c:J

    .line 82
    .line 83
    iget-wide v4, v0, LU/w;->b:J

    .line 84
    .line 85
    invoke-static {v4, v5}, LX/G;->M(J)J

    .line 86
    .line 87
    .line 88
    move-result-wide v4

    .line 89
    iput-wide v4, v3, Lb0/e;->f:J

    .line 90
    .line 91
    iget-wide v4, v0, LU/w;->c:J

    .line 92
    .line 93
    invoke-static {v4, v5}, LX/G;->M(J)J

    .line 94
    .line 95
    .line 96
    move-result-wide v4

    .line 97
    iput-wide v4, v3, Lb0/e;->g:J

    .line 98
    .line 99
    iget v4, v0, LU/w;->d:F

    .line 100
    .line 101
    const v5, -0x800001

    .line 102
    .line 103
    .line 104
    cmpl-float v6, v4, v5

    .line 105
    .line 106
    if-eqz v6, :cond_2

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    const v4, 0x3f7851ec    # 0.97f

    .line 110
    .line 111
    .line 112
    :goto_1
    iput v4, v3, Lb0/e;->j:F

    .line 113
    .line 114
    iget v0, v0, LU/w;->e:F

    .line 115
    .line 116
    cmpl-float v5, v0, v5

    .line 117
    .line 118
    if-eqz v5, :cond_3

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_3
    const v0, 0x3f83d70a    # 1.03f

    .line 122
    .line 123
    .line 124
    :goto_2
    iput v0, v3, Lb0/e;->i:F

    .line 125
    .line 126
    const/high16 v5, 0x3f800000    # 1.0f

    .line 127
    .line 128
    cmpl-float v4, v4, v5

    .line 129
    .line 130
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    if-nez v4, :cond_4

    .line 136
    .line 137
    cmpl-float v0, v0, v5

    .line 138
    .line 139
    if-nez v0, :cond_4

    .line 140
    .line 141
    iput-wide v6, v3, Lb0/e;->c:J

    .line 142
    .line 143
    :cond_4
    invoke-virtual {v3}, Lb0/e;->a()V

    .line 144
    .line 145
    .line 146
    cmp-long v0, p5, v6

    .line 147
    .line 148
    if-eqz v0, :cond_5

    .line 149
    .line 150
    invoke-virtual {p0, p1, v1, p5, p6}, Lb0/L;->l(LU/T;Ljava/lang/Object;J)J

    .line 151
    .line 152
    .line 153
    move-result-wide p1

    .line 154
    iput-wide p1, v3, Lb0/e;->d:J

    .line 155
    .line 156
    invoke-virtual {v3}, Lb0/e;->a()V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :cond_5
    iget-object p1, v2, LU/S;->a:Ljava/lang/Object;

    .line 161
    .line 162
    invoke-virtual {p3}, LU/T;->p()Z

    .line 163
    .line 164
    .line 165
    move-result p5

    .line 166
    if-nez p5, :cond_6

    .line 167
    .line 168
    iget-object p4, p4, Lr0/B;->a:Ljava/lang/Object;

    .line 169
    .line 170
    invoke-virtual {p3, p4, p2}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    iget p2, p2, LU/Q;->c:I

    .line 175
    .line 176
    const-wide/16 p4, 0x0

    .line 177
    .line 178
    invoke-virtual {p3, p2, v2, p4, p5}, LU/T;->m(ILU/S;J)LU/S;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    iget-object p2, p2, LU/S;->a:Ljava/lang/Object;

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_6
    const/4 p2, 0x0

    .line 186
    :goto_3
    invoke-static {p2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    if-eqz p1, :cond_8

    .line 191
    .line 192
    if-eqz p7, :cond_7

    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_7
    return-void

    .line 196
    :cond_8
    :goto_4
    iput-wide v6, v3, Lb0/e;->d:J

    .line 197
    .line 198
    invoke-virtual {v3}, Lb0/e;->a()V

    .line 199
    .line 200
    .line 201
    return-void
.end method

.method public final C()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lb0/L;->B:Lb0/U;

    .line 4
    .line 5
    iget-object v1, v1, Lb0/U;->l:Lb0/S;

    .line 6
    .line 7
    invoke-static {v1}, Lb0/L;->z(Lb0/S;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    const-wide/16 v4, 0x0

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    move v1, v6

    .line 22
    goto/16 :goto_2

    .line 23
    .line 24
    :cond_0
    iget-object v1, v0, Lb0/L;->B:Lb0/U;

    .line 25
    .line 26
    iget-object v1, v1, Lb0/U;->l:Lb0/S;

    .line 27
    .line 28
    iget-boolean v7, v1, Lb0/S;->e:Z

    .line 29
    .line 30
    if-nez v7, :cond_1

    .line 31
    .line 32
    move-wide v7, v4

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v7, v1, Lb0/S;->a:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-interface {v7}, Lr0/e0;->i()J

    .line 37
    .line 38
    .line 39
    move-result-wide v7

    .line 40
    :goto_0
    invoke-virtual {v0, v7, v8}, Lb0/L;->o(J)J

    .line 41
    .line 42
    .line 43
    move-result-wide v13

    .line 44
    iget-object v7, v0, Lb0/L;->B:Lb0/U;

    .line 45
    .line 46
    iget-object v7, v7, Lb0/U;->i:Lb0/S;

    .line 47
    .line 48
    iget-object v7, v0, Lb0/L;->R:Lb0/e0;

    .line 49
    .line 50
    iget-object v7, v7, Lb0/e0;->a:LU/T;

    .line 51
    .line 52
    iget-object v8, v1, Lb0/S;->g:Lb0/T;

    .line 53
    .line 54
    iget-object v8, v8, Lb0/T;->a:Lr0/B;

    .line 55
    .line 56
    invoke-virtual {v0, v7, v8}, Lb0/L;->r0(LU/T;Lr0/B;)Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_2

    .line 61
    .line 62
    iget-object v7, v0, Lb0/L;->D:Lb0/e;

    .line 63
    .line 64
    iget-wide v7, v7, Lb0/e;->h:J

    .line 65
    .line 66
    move-wide/from16 v17, v7

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    move-wide/from16 v17, v2

    .line 70
    .line 71
    :goto_1
    new-instance v9, Lb0/M;

    .line 72
    .line 73
    iget-object v10, v0, Lb0/L;->F:Lc0/m;

    .line 74
    .line 75
    iget-object v7, v0, Lb0/L;->R:Lb0/e0;

    .line 76
    .line 77
    iget-object v11, v7, Lb0/e0;->a:LU/T;

    .line 78
    .line 79
    iget-object v1, v1, Lb0/S;->g:Lb0/T;

    .line 80
    .line 81
    iget-object v12, v1, Lb0/T;->a:Lr0/B;

    .line 82
    .line 83
    iget-object v1, v0, Lb0/L;->x:LX2/h;

    .line 84
    .line 85
    invoke-virtual {v1}, LX2/h;->d()LU/J;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget v15, v1, LU/J;->a:F

    .line 90
    .line 91
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 92
    .line 93
    iget-boolean v1, v1, Lb0/e0;->l:Z

    .line 94
    .line 95
    iget-boolean v1, v0, Lb0/L;->W:Z

    .line 96
    .line 97
    move/from16 v16, v1

    .line 98
    .line 99
    invoke-direct/range {v9 .. v18}, Lb0/M;-><init>(Lc0/m;LU/T;Lr0/B;JFZJ)V

    .line 100
    .line 101
    .line 102
    iget-object v1, v0, Lb0/L;->p:Lb0/N;

    .line 103
    .line 104
    check-cast v1, Lb0/g;

    .line 105
    .line 106
    invoke-virtual {v1, v9}, Lb0/g;->b(Lb0/M;)Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    iget-object v7, v0, Lb0/L;->B:Lb0/U;

    .line 111
    .line 112
    iget-object v7, v7, Lb0/U;->i:Lb0/S;

    .line 113
    .line 114
    if-nez v1, :cond_4

    .line 115
    .line 116
    iget-boolean v8, v7, Lb0/S;->e:Z

    .line 117
    .line 118
    if-eqz v8, :cond_4

    .line 119
    .line 120
    const-wide/32 v10, 0x7a120

    .line 121
    .line 122
    .line 123
    cmp-long v8, v13, v10

    .line 124
    .line 125
    if-gez v8, :cond_4

    .line 126
    .line 127
    iget-wide v10, v0, Lb0/L;->w:J

    .line 128
    .line 129
    cmp-long v8, v10, v4

    .line 130
    .line 131
    if-gtz v8, :cond_3

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_3
    iget-object v1, v7, Lb0/S;->a:Ljava/lang/Object;

    .line 135
    .line 136
    iget-object v7, v0, Lb0/L;->R:Lb0/e0;

    .line 137
    .line 138
    iget-wide v7, v7, Lb0/e0;->s:J

    .line 139
    .line 140
    invoke-interface {v1, v7, v8}, Lr0/z;->v(J)V

    .line 141
    .line 142
    .line 143
    iget-object v1, v0, Lb0/L;->p:Lb0/N;

    .line 144
    .line 145
    check-cast v1, Lb0/g;

    .line 146
    .line 147
    invoke-virtual {v1, v9}, Lb0/g;->b(Lb0/M;)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    :cond_4
    :goto_2
    iput-boolean v1, v0, Lb0/L;->Y:Z

    .line 152
    .line 153
    if-eqz v1, :cond_a

    .line 154
    .line 155
    iget-object v1, v0, Lb0/L;->B:Lb0/U;

    .line 156
    .line 157
    iget-object v1, v1, Lb0/U;->l:Lb0/S;

    .line 158
    .line 159
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    new-instance v7, Lb0/O;

    .line 163
    .line 164
    invoke-direct {v7}, Lb0/O;-><init>()V

    .line 165
    .line 166
    .line 167
    iget-wide v8, v0, Lb0/L;->g0:J

    .line 168
    .line 169
    iget-wide v10, v1, Lb0/S;->p:J

    .line 170
    .line 171
    sub-long/2addr v8, v10

    .line 172
    iput-wide v8, v7, Lb0/O;->a:J

    .line 173
    .line 174
    iget-object v8, v0, Lb0/L;->x:LX2/h;

    .line 175
    .line 176
    invoke-virtual {v8}, LX2/h;->d()LU/J;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    iget v8, v8, LU/J;->a:F

    .line 181
    .line 182
    const/4 v9, 0x0

    .line 183
    cmpl-float v9, v8, v9

    .line 184
    .line 185
    const/4 v10, 0x1

    .line 186
    if-gtz v9, :cond_6

    .line 187
    .line 188
    const v9, -0x800001

    .line 189
    .line 190
    .line 191
    cmpl-float v9, v8, v9

    .line 192
    .line 193
    if-nez v9, :cond_5

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_5
    move v9, v6

    .line 197
    goto :goto_4

    .line 198
    :cond_6
    :goto_3
    move v9, v10

    .line 199
    :goto_4
    invoke-static {v9}, La/a;->i(Z)V

    .line 200
    .line 201
    .line 202
    iput v8, v7, Lb0/O;->b:F

    .line 203
    .line 204
    iget-wide v8, v0, Lb0/L;->X:J

    .line 205
    .line 206
    cmp-long v4, v8, v4

    .line 207
    .line 208
    if-gez v4, :cond_8

    .line 209
    .line 210
    cmp-long v2, v8, v2

    .line 211
    .line 212
    if-nez v2, :cond_7

    .line 213
    .line 214
    goto :goto_5

    .line 215
    :cond_7
    move v2, v6

    .line 216
    goto :goto_6

    .line 217
    :cond_8
    :goto_5
    move v2, v10

    .line 218
    :goto_6
    invoke-static {v2}, La/a;->i(Z)V

    .line 219
    .line 220
    .line 221
    iput-wide v8, v7, Lb0/O;->c:J

    .line 222
    .line 223
    new-instance v2, Lb0/P;

    .line 224
    .line 225
    invoke-direct {v2, v7}, Lb0/P;-><init>(Lb0/O;)V

    .line 226
    .line 227
    .line 228
    iget-object v3, v1, Lb0/S;->m:Lb0/S;

    .line 229
    .line 230
    if-nez v3, :cond_9

    .line 231
    .line 232
    move v6, v10

    .line 233
    :cond_9
    invoke-static {v6}, La/a;->u(Z)V

    .line 234
    .line 235
    .line 236
    iget-object v1, v1, Lb0/S;->a:Ljava/lang/Object;

    .line 237
    .line 238
    invoke-interface {v1, v2}, Lr0/e0;->s(Lb0/P;)Z

    .line 239
    .line 240
    .line 241
    :cond_a
    invoke-virtual {v0}, Lb0/L;->v0()V

    .line 242
    .line 243
    .line 244
    return-void
.end method

.method public final C0(ZZ)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lb0/L;->W:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lb0/L;->z:LX/B;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    :goto_0
    iput-wide p1, p0, Lb0/L;->X:J

    .line 23
    .line 24
    return-void
.end method

.method public final D()V
    .locals 9

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb0/U;->k()V

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, Lb0/U;->m:Lb0/S;

    .line 7
    .line 8
    if-eqz v0, :cond_a

    .line 9
    .line 10
    iget-object v1, v0, Lb0/S;->a:Ljava/lang/Object;

    .line 11
    .line 12
    iget-boolean v2, v0, Lb0/S;->d:Z

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-boolean v2, v0, Lb0/S;->e:Z

    .line 17
    .line 18
    if-eqz v2, :cond_a

    .line 19
    .line 20
    :cond_0
    invoke-interface {v1}, Lr0/e0;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_a

    .line 25
    .line 26
    iget-object v2, p0, Lb0/L;->R:Lb0/e0;

    .line 27
    .line 28
    iget-object v2, v2, Lb0/e0;->a:LU/T;

    .line 29
    .line 30
    iget-boolean v2, v0, Lb0/S;->e:Z

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    invoke-interface {v1}, Lr0/e0;->q()J

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object v2, p0, Lb0/L;->p:Lb0/N;

    .line 38
    .line 39
    check-cast v2, Lb0/g;

    .line 40
    .line 41
    iget-object v2, v2, Lb0/g;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_3

    .line 56
    .line 57
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Lb0/f;

    .line 62
    .line 63
    iget-boolean v3, v3, Lb0/f;->b:Z

    .line 64
    .line 65
    if-eqz v3, :cond_2

    .line 66
    .line 67
    goto/16 :goto_5

    .line 68
    .line 69
    :cond_3
    iget-boolean v2, v0, Lb0/S;->d:Z

    .line 70
    .line 71
    const/4 v3, 0x1

    .line 72
    if-nez v2, :cond_4

    .line 73
    .line 74
    iget-object v2, v0, Lb0/S;->g:Lb0/T;

    .line 75
    .line 76
    iget-wide v4, v2, Lb0/T;->b:J

    .line 77
    .line 78
    iput-boolean v3, v0, Lb0/S;->d:Z

    .line 79
    .line 80
    invoke-interface {v1, p0, v4, v5}, Lr0/z;->m(Lr0/y;J)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    new-instance v2, Lb0/O;

    .line 85
    .line 86
    invoke-direct {v2}, Lb0/O;-><init>()V

    .line 87
    .line 88
    .line 89
    iget-wide v4, p0, Lb0/L;->g0:J

    .line 90
    .line 91
    iget-wide v6, v0, Lb0/S;->p:J

    .line 92
    .line 93
    sub-long/2addr v4, v6

    .line 94
    iput-wide v4, v2, Lb0/O;->a:J

    .line 95
    .line 96
    iget-object v4, p0, Lb0/L;->x:LX2/h;

    .line 97
    .line 98
    invoke-virtual {v4}, LX2/h;->d()LU/J;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    iget v4, v4, LU/J;->a:F

    .line 103
    .line 104
    const/4 v5, 0x0

    .line 105
    cmpl-float v5, v4, v5

    .line 106
    .line 107
    const/4 v6, 0x0

    .line 108
    if-gtz v5, :cond_6

    .line 109
    .line 110
    const v5, -0x800001

    .line 111
    .line 112
    .line 113
    cmpl-float v5, v4, v5

    .line 114
    .line 115
    if-nez v5, :cond_5

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_5
    move v5, v6

    .line 119
    goto :goto_1

    .line 120
    :cond_6
    :goto_0
    move v5, v3

    .line 121
    :goto_1
    invoke-static {v5}, La/a;->i(Z)V

    .line 122
    .line 123
    .line 124
    iput v4, v2, Lb0/O;->b:F

    .line 125
    .line 126
    iget-wide v4, p0, Lb0/L;->X:J

    .line 127
    .line 128
    const-wide/16 v7, 0x0

    .line 129
    .line 130
    cmp-long v7, v4, v7

    .line 131
    .line 132
    if-gez v7, :cond_8

    .line 133
    .line 134
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    cmp-long v7, v4, v7

    .line 140
    .line 141
    if-nez v7, :cond_7

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_7
    move v7, v6

    .line 145
    goto :goto_3

    .line 146
    :cond_8
    :goto_2
    move v7, v3

    .line 147
    :goto_3
    invoke-static {v7}, La/a;->i(Z)V

    .line 148
    .line 149
    .line 150
    iput-wide v4, v2, Lb0/O;->c:J

    .line 151
    .line 152
    new-instance v4, Lb0/P;

    .line 153
    .line 154
    invoke-direct {v4, v2}, Lb0/P;-><init>(Lb0/O;)V

    .line 155
    .line 156
    .line 157
    iget-object v0, v0, Lb0/S;->m:Lb0/S;

    .line 158
    .line 159
    if-nez v0, :cond_9

    .line 160
    .line 161
    goto :goto_4

    .line 162
    :cond_9
    move v3, v6

    .line 163
    :goto_4
    invoke-static {v3}, La/a;->u(Z)V

    .line 164
    .line 165
    .line 166
    invoke-interface {v1, v4}, Lr0/e0;->s(Lb0/P;)Z

    .line 167
    .line 168
    .line 169
    :cond_a
    :goto_5
    return-void
.end method

.method public final E()V
    .locals 5

    .line 1
    iget-object v0, p0, Lb0/L;->S:Lb0/I;

    .line 2
    .line 3
    iget-object v1, p0, Lb0/L;->R:Lb0/e0;

    .line 4
    .line 5
    iget-boolean v2, v0, Lb0/I;->b:Z

    .line 6
    .line 7
    iget-object v3, v0, Lb0/I;->e:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v3, Lb0/e0;

    .line 10
    .line 11
    if-eq v3, v1, :cond_0

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    :goto_0
    or-int/2addr v2, v3

    .line 17
    iput-boolean v2, v0, Lb0/I;->b:Z

    .line 18
    .line 19
    iput-object v1, v0, Lb0/I;->e:Ljava/lang/Object;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    iget-object v1, p0, Lb0/L;->A:Lb0/s;

    .line 24
    .line 25
    iget-object v1, v1, Lb0/s;->k:Lb0/E;

    .line 26
    .line 27
    iget-object v2, v1, Lb0/E;->k:LX/D;

    .line 28
    .line 29
    new-instance v3, LG2/b;

    .line 30
    .line 31
    const/16 v4, 0x10

    .line 32
    .line 33
    invoke-direct {v3, v4, v1, v0}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v3}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 37
    .line 38
    .line 39
    new-instance v0, Lb0/I;

    .line 40
    .line 41
    iget-object v1, p0, Lb0/L;->R:Lb0/e0;

    .line 42
    .line 43
    invoke-direct {v0, v1}, Lb0/I;-><init>(Lb0/e0;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lb0/L;->S:Lb0/I;

    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public final F(I)V
    .locals 10

    .line 1
    iget-object v0, p0, Lb0/L;->k:[Lb0/m0;

    .line 2
    .line 3
    aget-object v1, v0, p1

    .line 4
    .line 5
    :try_start_0
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 6
    .line 7
    iget-object v0, v0, Lb0/U;->i:Lb0/S;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget-object v0, v0, Lb0/a;->s:Lr0/c0;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Lr0/c0;->a()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catch_0
    move-exception v0

    .line 29
    goto :goto_0

    .line 30
    :catch_1
    move-exception v0

    .line 31
    :goto_0
    iget-object v1, v1, Lb0/m0;->a:Lb0/a;

    .line 32
    .line 33
    iget v1, v1, Lb0/a;->l:I

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    if-eq v1, v2, :cond_1

    .line 37
    .line 38
    const/4 v2, 0x5

    .line 39
    if-ne v1, v2, :cond_0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    throw v0

    .line 43
    :cond_1
    :goto_1
    iget-object v1, p0, Lb0/L;->B:Lb0/U;

    .line 44
    .line 45
    iget-object v1, v1, Lb0/U;->i:Lb0/S;

    .line 46
    .line 47
    iget-object v1, v1, Lb0/S;->o:Lu0/v;

    .line 48
    .line 49
    new-instance v2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v3, "Disabling track due to error: "

    .line 52
    .line 53
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v3, v1, Lu0/v;->c:[Lu0/r;

    .line 57
    .line 58
    aget-object v3, v3, p1

    .line 59
    .line 60
    invoke-interface {v3}, Lu0/r;->k()LU/p;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-static {v3}, LU/p;->c(LU/p;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const-string v3, "ExoPlayerImplInternal"

    .line 76
    .line 77
    invoke-static {v3, v2, v0}, LX/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    new-instance v5, Lu0/v;

    .line 81
    .line 82
    iget-object v0, v1, Lu0/v;->b:[Lb0/l0;

    .line 83
    .line 84
    invoke-virtual {v0}, [Lb0/l0;->clone()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, [Lb0/l0;

    .line 89
    .line 90
    iget-object v2, v1, Lu0/v;->c:[Lu0/r;

    .line 91
    .line 92
    invoke-virtual {v2}, [Lu0/r;->clone()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    check-cast v2, [Lu0/r;

    .line 97
    .line 98
    iget-object v3, v1, Lu0/v;->d:LU/a0;

    .line 99
    .line 100
    iget-object v1, v1, Lu0/v;->e:Ljava/lang/Object;

    .line 101
    .line 102
    invoke-direct {v5, v0, v2, v3, v1}, Lu0/v;-><init>([Lb0/l0;[Lu0/r;LU/a0;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, v5, Lu0/v;->b:[Lb0/l0;

    .line 106
    .line 107
    const/4 v1, 0x0

    .line 108
    aput-object v1, v0, p1

    .line 109
    .line 110
    iget-object v0, v5, Lu0/v;->c:[Lu0/r;

    .line 111
    .line 112
    aput-object v1, v0, p1

    .line 113
    .line 114
    invoke-virtual {p0, p1}, Lb0/L;->h(I)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lb0/L;->B:Lb0/U;

    .line 118
    .line 119
    iget-object v4, p1, Lb0/U;->i:Lb0/S;

    .line 120
    .line 121
    iget-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 122
    .line 123
    iget-wide v6, p1, Lb0/e0;->s:J

    .line 124
    .line 125
    iget-object p1, v4, Lb0/S;->j:[Lb0/a;

    .line 126
    .line 127
    array-length p1, p1

    .line 128
    new-array v9, p1, [Z

    .line 129
    .line 130
    const/4 v8, 0x0

    .line 131
    invoke-virtual/range {v4 .. v9}, Lb0/S;->a(Lu0/v;JZ[Z)J

    .line 132
    .line 133
    .line 134
    return-void
.end method

.method public final G(IZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb0/L;->m:[Z

    .line 2
    .line 3
    aget-boolean v1, v0, p1

    .line 4
    .line 5
    if-eq v1, p2, :cond_0

    .line 6
    .line 7
    aput-boolean p2, v0, p1

    .line 8
    .line 9
    new-instance v0, LL2/c;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1, p2}, LL2/c;-><init>(Lb0/L;IZ)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lb0/L;->H:LX/D;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final H()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb0/L;->C:Lb0/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb0/d0;->b()LU/T;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1}, Lb0/L;->v(LU/T;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final I()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb0/L;->S:Lb0/I;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lb0/I;->c(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    throw v0
.end method

.method public final J()V
    .locals 10

    .line 1
    iget-object v0, p0, Lb0/L;->S:Lb0/I;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lb0/I;->c(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0, v0, v0, v1}, Lb0/L;->O(ZZZZ)V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lb0/L;->p:Lb0/N;

    .line 12
    .line 13
    check-cast v2, Lb0/g;

    .line 14
    .line 15
    iget-object v3, v2, Lb0/g;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 16
    .line 17
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {v4}, Ljava/lang/Thread;->getId()J

    .line 22
    .line 23
    .line 24
    move-result-wide v4

    .line 25
    iget-wide v6, v2, Lb0/g;->q:J

    .line 26
    .line 27
    const-wide/16 v8, -0x1

    .line 28
    .line 29
    cmp-long v8, v6, v8

    .line 30
    .line 31
    if-eqz v8, :cond_1

    .line 32
    .line 33
    cmp-long v6, v6, v4

    .line 34
    .line 35
    if-nez v6, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v6, v0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :goto_0
    move v6, v1

    .line 41
    :goto_1
    const-string v7, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper)."

    .line 42
    .line 43
    invoke-static {v7, v6}, La/a;->t(Ljava/lang/String;Z)V

    .line 44
    .line 45
    .line 46
    iput-wide v4, v2, Lb0/g;->q:J

    .line 47
    .line 48
    iget-object v4, p0, Lb0/L;->F:Lc0/m;

    .line 49
    .line 50
    invoke-virtual {v3, v4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Lb0/f;

    .line 55
    .line 56
    if-nez v5, :cond_2

    .line 57
    .line 58
    new-instance v5, Lb0/f;

    .line 59
    .line 60
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 61
    .line 62
    .line 63
    iput v1, v5, Lb0/f;->a:I

    .line 64
    .line 65
    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    iget v6, v5, Lb0/f;->a:I

    .line 70
    .line 71
    add-int/2addr v6, v1

    .line 72
    iput v6, v5, Lb0/f;->a:I

    .line 73
    .line 74
    :goto_2
    invoke-virtual {v3, v4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Lb0/f;

    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    iget-object v5, v2, Lb0/g;->o:Lv2/f0;

    .line 84
    .line 85
    iget-object v4, v4, Lc0/m;->a:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v5, v4}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Ljava/lang/Integer;

    .line 92
    .line 93
    const/4 v5, -0x1

    .line 94
    if-eqz v4, :cond_3

    .line 95
    .line 96
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    if-eq v6, v5, :cond_3

    .line 101
    .line 102
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    goto :goto_3

    .line 107
    :cond_3
    iget v2, v2, Lb0/g;->l:I

    .line 108
    .line 109
    :goto_3
    if-eq v2, v5, :cond_4

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_4
    const/high16 v2, 0xc80000

    .line 113
    .line 114
    :goto_4
    iput v2, v3, Lb0/f;->c:I

    .line 115
    .line 116
    iput-boolean v0, v3, Lb0/f;->b:Z

    .line 117
    .line 118
    iget-object v2, p0, Lb0/L;->R:Lb0/e0;

    .line 119
    .line 120
    iget-object v2, v2, Lb0/e0;->a:LU/T;

    .line 121
    .line 122
    invoke-virtual {v2}, LU/T;->p()Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    const/4 v3, 0x2

    .line 127
    if-eqz v2, :cond_5

    .line 128
    .line 129
    const/4 v2, 0x4

    .line 130
    goto :goto_5

    .line 131
    :cond_5
    move v2, v3

    .line 132
    :goto_5
    invoke-virtual {p0, v2}, Lb0/L;->m0(I)V

    .line 133
    .line 134
    .line 135
    iget-object v2, p0, Lb0/L;->R:Lb0/e0;

    .line 136
    .line 137
    iget-boolean v4, v2, Lb0/e0;->l:Z

    .line 138
    .line 139
    iget v5, v2, Lb0/e0;->n:I

    .line 140
    .line 141
    iget v6, v2, Lb0/e0;->m:I

    .line 142
    .line 143
    iget-object v7, p0, Lb0/L;->J:LV/e;

    .line 144
    .line 145
    iget v2, v2, Lb0/e0;->e:I

    .line 146
    .line 147
    invoke-virtual {v7, v2, v4}, LV/e;->d(IZ)I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    invoke-virtual {p0, v2, v5, v6, v4}, Lb0/L;->z0(IIIZ)V

    .line 152
    .line 153
    .line 154
    iget-object v2, p0, Lb0/L;->q:Lv0/d;

    .line 155
    .line 156
    check-cast v2, Lv0/g;

    .line 157
    .line 158
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    iget-object v4, p0, Lb0/L;->C:Lb0/d0;

    .line 162
    .line 163
    iget-object v5, v4, Lb0/d0;->b:Ljava/util/ArrayList;

    .line 164
    .line 165
    iget-boolean v6, v4, Lb0/d0;->k:Z

    .line 166
    .line 167
    xor-int/2addr v6, v1

    .line 168
    invoke-static {v6}, La/a;->u(Z)V

    .line 169
    .line 170
    .line 171
    iput-object v2, v4, Lb0/d0;->l:LZ/z;

    .line 172
    .line 173
    :goto_6
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    if-ge v0, v2, :cond_6

    .line 178
    .line 179
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    check-cast v2, Lb0/c0;

    .line 184
    .line 185
    invoke-virtual {v4, v2}, Lb0/d0;->e(Lb0/c0;)V

    .line 186
    .line 187
    .line 188
    iget-object v6, v4, Lb0/d0;->g:Ljava/util/HashSet;

    .line 189
    .line 190
    invoke-virtual {v6, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    add-int/lit8 v0, v0, 0x1

    .line 194
    .line 195
    goto :goto_6

    .line 196
    :cond_6
    iput-boolean v1, v4, Lb0/d0;->k:Z

    .line 197
    .line 198
    iget-object v0, p0, Lb0/L;->r:LX/D;

    .line 199
    .line 200
    invoke-virtual {v0, v3}, LX/D;->e(I)Z

    .line 201
    .line 202
    .line 203
    return-void
.end method

.method public final K(LX/f;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lb0/L;->s:Lb0/f0;

    .line 2
    .line 3
    iget-object v1, p0, Lb0/L;->r:LX/D;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    :try_start_0
    invoke-virtual {p0, v4, v3, v4, v3}, Lb0/L;->O(ZZZZ)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lb0/L;->L()V

    .line 12
    .line 13
    .line 14
    iget-object v5, p0, Lb0/L;->p:Lb0/N;

    .line 15
    .line 16
    iget-object v6, p0, Lb0/L;->F:Lc0/m;

    .line 17
    .line 18
    check-cast v5, Lb0/g;

    .line 19
    .line 20
    iget-object v7, v5, Lb0/g;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 21
    .line 22
    invoke-virtual {v7, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    check-cast v8, Lb0/f;

    .line 27
    .line 28
    if-eqz v8, :cond_0

    .line 29
    .line 30
    iget v9, v8, Lb0/f;->a:I

    .line 31
    .line 32
    sub-int/2addr v9, v4

    .line 33
    iput v9, v8, Lb0/f;->a:I

    .line 34
    .line 35
    if-nez v9, :cond_0

    .line 36
    .line 37
    invoke-virtual {v7, v6}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v5}, Lb0/g;->c()V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v6, v5, Lb0/g;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 44
    .line 45
    invoke-virtual {v6}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_1

    .line 50
    .line 51
    const-wide/16 v6, -0x1

    .line 52
    .line 53
    iput-wide v6, v5, Lb0/g;->q:J

    .line 54
    .line 55
    :cond_1
    iget-object v5, p0, Lb0/L;->J:LV/e;

    .line 56
    .line 57
    iput-object v2, v5, LV/e;->c:Lb0/L;

    .line 58
    .line 59
    invoke-virtual {v5}, LV/e;->a()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v5, v3}, LV/e;->c(I)V

    .line 63
    .line 64
    .line 65
    iget-object v3, p0, Lb0/L;->n:Lu0/u;

    .line 66
    .line 67
    invoke-virtual {v3}, Lu0/u;->a()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v4}, Lb0/L;->m0(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    .line 72
    .line 73
    iget-object v1, v1, LX/D;->a:Landroid/os/Handler;

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Lb0/f0;->d()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, LX/f;->c()Z

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :catchall_0
    move-exception v3

    .line 86
    iget-object v1, v1, LX/D;->a:Landroid/os/Handler;

    .line 87
    .line 88
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Lb0/f0;->d()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, LX/f;->c()Z

    .line 95
    .line 96
    .line 97
    throw v3
.end method

.method public final L()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lb0/L;->k:[Lb0/m0;

    .line 4
    .line 5
    array-length v2, v2

    .line 6
    if-ge v1, v2, :cond_3

    .line 7
    .line 8
    iget-object v2, p0, Lb0/L;->l:[Lb0/a;

    .line 9
    .line 10
    aget-object v2, v2, v1

    .line 11
    .line 12
    iget-object v3, v2, Lb0/a;->k:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v3

    .line 15
    const/4 v4, 0x0

    .line 16
    :try_start_0
    iput-object v4, v2, Lb0/a;->B:Lu0/p;

    .line 17
    .line 18
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    iget-object v2, p0, Lb0/L;->k:[Lb0/m0;

    .line 20
    .line 21
    aget-object v2, v2, v1

    .line 22
    .line 23
    iget-object v3, v2, Lb0/m0;->a:Lb0/a;

    .line 24
    .line 25
    iget v4, v3, Lb0/a;->r:I

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    if-nez v4, :cond_0

    .line 29
    .line 30
    move v4, v5

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    move v4, v0

    .line 33
    :goto_1
    invoke-static {v4}, La/a;->u(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Lb0/a;->s()V

    .line 37
    .line 38
    .line 39
    iput-boolean v0, v2, Lb0/m0;->e:Z

    .line 40
    .line 41
    iget-object v3, v2, Lb0/m0;->c:Lb0/a;

    .line 42
    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    iget v4, v3, Lb0/a;->r:I

    .line 46
    .line 47
    if-nez v4, :cond_1

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_1
    move v5, v0

    .line 51
    :goto_2
    invoke-static {v5}, La/a;->u(Z)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Lb0/a;->s()V

    .line 55
    .line 56
    .line 57
    iput-boolean v0, v2, Lb0/m0;->f:Z

    .line 58
    .line 59
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    throw v0

    .line 65
    :cond_3
    return-void
.end method

.method public final M(IILr0/f0;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lb0/L;->S:Lb0/I;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lb0/I;->c(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lb0/L;->C:Lb0/d0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-ltz p1, :cond_0

    .line 14
    .line 15
    if-gt p1, p2, :cond_0

    .line 16
    .line 17
    iget-object v3, v0, Lb0/d0;->b:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-gt p2, v3, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v1, v2

    .line 27
    :goto_0
    invoke-static {v1}, La/a;->i(Z)V

    .line 28
    .line 29
    .line 30
    iput-object p3, v0, Lb0/d0;->j:Lr0/f0;

    .line 31
    .line 32
    invoke-virtual {v0, p1, p2}, Lb0/d0;->g(II)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lb0/d0;->b()LU/T;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p0, p1, v2}, Lb0/L;->v(LU/T;Z)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final N()V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lb0/L;->x:LX2/h;

    .line 4
    .line 5
    invoke-virtual {v1}, LX2/h;->d()LU/J;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v1, v1, LU/J;->a:F

    .line 10
    .line 11
    iget-object v2, v0, Lb0/L;->B:Lb0/U;

    .line 12
    .line 13
    iget-object v3, v2, Lb0/U;->i:Lb0/S;

    .line 14
    .line 15
    iget-object v2, v2, Lb0/U;->j:Lb0/S;

    .line 16
    .line 17
    const/4 v10, 0x1

    .line 18
    const/4 v4, 0x0

    .line 19
    move-object v11, v3

    .line 20
    move v3, v10

    .line 21
    :goto_0
    if-eqz v11, :cond_13

    .line 22
    .line 23
    iget-boolean v5, v11, Lb0/S;->e:Z

    .line 24
    .line 25
    if-nez v5, :cond_0

    .line 26
    .line 27
    goto/16 :goto_a

    .line 28
    .line 29
    :cond_0
    iget-object v5, v0, Lb0/L;->R:Lb0/e0;

    .line 30
    .line 31
    iget-object v6, v5, Lb0/e0;->a:LU/T;

    .line 32
    .line 33
    iget-boolean v5, v5, Lb0/e0;->l:Z

    .line 34
    .line 35
    invoke-virtual {v11, v1, v6, v5}, Lb0/S;->j(FLU/T;Z)Lu0/v;

    .line 36
    .line 37
    .line 38
    move-result-object v12

    .line 39
    iget-object v5, v0, Lb0/L;->B:Lb0/U;

    .line 40
    .line 41
    iget-object v5, v5, Lb0/U;->i:Lb0/S;

    .line 42
    .line 43
    if-ne v11, v5, :cond_1

    .line 44
    .line 45
    move-object v14, v12

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move-object v14, v4

    .line 48
    :goto_1
    iget-object v4, v11, Lb0/S;->o:Lu0/v;

    .line 49
    .line 50
    iget-object v5, v12, Lu0/v;->c:[Lu0/r;

    .line 51
    .line 52
    const/4 v6, 0x0

    .line 53
    if-eqz v4, :cond_6

    .line 54
    .line 55
    iget-object v7, v4, Lu0/v;->c:[Lu0/r;

    .line 56
    .line 57
    array-length v7, v7

    .line 58
    array-length v8, v5

    .line 59
    if-eq v7, v8, :cond_2

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_2
    move v7, v6

    .line 63
    :goto_2
    array-length v8, v5

    .line 64
    if-ge v7, v8, :cond_4

    .line 65
    .line 66
    invoke-virtual {v12, v4, v7}, Lu0/v;->a(Lu0/v;I)Z

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    if-nez v8, :cond_3

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_4
    if-ne v11, v2, :cond_5

    .line 77
    .line 78
    move v3, v6

    .line 79
    :cond_5
    iget-object v11, v11, Lb0/S;->m:Lb0/S;

    .line 80
    .line 81
    move-object v4, v14

    .line 82
    goto :goto_0

    .line 83
    :cond_6
    :goto_3
    const/4 v1, 0x4

    .line 84
    if-eqz v3, :cond_11

    .line 85
    .line 86
    iget-object v2, v0, Lb0/L;->B:Lb0/U;

    .line 87
    .line 88
    iget-object v13, v2, Lb0/U;->i:Lb0/S;

    .line 89
    .line 90
    invoke-virtual {v2, v13}, Lb0/U;->n(Lb0/S;)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    and-int/2addr v2, v10

    .line 95
    if-eqz v2, :cond_7

    .line 96
    .line 97
    move/from16 v17, v10

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_7
    move/from16 v17, v6

    .line 101
    .line 102
    :goto_4
    iget-object v2, v0, Lb0/L;->k:[Lb0/m0;

    .line 103
    .line 104
    array-length v2, v2

    .line 105
    new-array v2, v2, [Z

    .line 106
    .line 107
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    iget-object v3, v0, Lb0/L;->R:Lb0/e0;

    .line 111
    .line 112
    iget-wide v3, v3, Lb0/e0;->s:J

    .line 113
    .line 114
    move-object/from16 v18, v2

    .line 115
    .line 116
    move-wide v15, v3

    .line 117
    invoke-virtual/range {v13 .. v18}, Lb0/S;->a(Lu0/v;JZ[Z)J

    .line 118
    .line 119
    .line 120
    move-result-wide v2

    .line 121
    iget-object v4, v0, Lb0/L;->R:Lb0/e0;

    .line 122
    .line 123
    iget v5, v4, Lb0/e0;->e:I

    .line 124
    .line 125
    if-eq v5, v1, :cond_8

    .line 126
    .line 127
    iget-wide v4, v4, Lb0/e0;->s:J

    .line 128
    .line 129
    cmp-long v4, v2, v4

    .line 130
    .line 131
    if-eqz v4, :cond_8

    .line 132
    .line 133
    move v8, v10

    .line 134
    goto :goto_5

    .line 135
    :cond_8
    move v8, v6

    .line 136
    :goto_5
    iget-object v4, v0, Lb0/L;->R:Lb0/e0;

    .line 137
    .line 138
    move v5, v1

    .line 139
    iget-object v1, v4, Lb0/e0;->b:Lr0/B;

    .line 140
    .line 141
    iget-wide v11, v4, Lb0/e0;->c:J

    .line 142
    .line 143
    iget-wide v14, v4, Lb0/e0;->d:J

    .line 144
    .line 145
    const/4 v9, 0x5

    .line 146
    move-wide/from16 v19, v14

    .line 147
    .line 148
    move v14, v5

    .line 149
    move-wide v4, v11

    .line 150
    move v11, v6

    .line 151
    move-wide/from16 v6, v19

    .line 152
    .line 153
    invoke-virtual/range {v0 .. v9}, Lb0/L;->y(Lr0/B;JJJZI)Lb0/e0;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    iput-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 158
    .line 159
    if-eqz v8, :cond_9

    .line 160
    .line 161
    invoke-virtual {v0, v2, v3, v10}, Lb0/L;->Q(JZ)V

    .line 162
    .line 163
    .line 164
    :cond_9
    invoke-virtual {v0}, Lb0/L;->g()V

    .line 165
    .line 166
    .line 167
    iget-object v1, v0, Lb0/L;->k:[Lb0/m0;

    .line 168
    .line 169
    array-length v1, v1

    .line 170
    new-array v1, v1, [Z

    .line 171
    .line 172
    move v6, v11

    .line 173
    :goto_6
    iget-object v2, v0, Lb0/L;->k:[Lb0/m0;

    .line 174
    .line 175
    array-length v3, v2

    .line 176
    if-ge v6, v3, :cond_f

    .line 177
    .line 178
    aget-object v2, v2, v6

    .line 179
    .line 180
    invoke-virtual {v2}, Lb0/m0;->c()I

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    iget-object v3, v0, Lb0/L;->k:[Lb0/m0;

    .line 185
    .line 186
    aget-object v3, v3, v6

    .line 187
    .line 188
    invoke-virtual {v3}, Lb0/m0;->g()Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    aput-boolean v3, v1, v6

    .line 193
    .line 194
    iget-object v3, v0, Lb0/L;->k:[Lb0/m0;

    .line 195
    .line 196
    aget-object v3, v3, v6

    .line 197
    .line 198
    iget-object v4, v13, Lb0/S;->c:[Lr0/c0;

    .line 199
    .line 200
    aget-object v4, v4, v6

    .line 201
    .line 202
    iget-object v5, v0, Lb0/L;->x:LX2/h;

    .line 203
    .line 204
    iget-wide v7, v0, Lb0/L;->g0:J

    .line 205
    .line 206
    aget-boolean v9, v18, v6

    .line 207
    .line 208
    iget-object v12, v3, Lb0/m0;->a:Lb0/a;

    .line 209
    .line 210
    invoke-static {v12}, Lb0/m0;->h(Lb0/a;)Z

    .line 211
    .line 212
    .line 213
    move-result v15

    .line 214
    if-eqz v15, :cond_b

    .line 215
    .line 216
    iget-object v15, v12, Lb0/a;->s:Lr0/c0;

    .line 217
    .line 218
    if-eq v4, v15, :cond_a

    .line 219
    .line 220
    invoke-virtual {v3, v12, v5}, Lb0/m0;->a(Lb0/a;LX2/h;)V

    .line 221
    .line 222
    .line 223
    goto :goto_7

    .line 224
    :cond_a
    if-eqz v9, :cond_b

    .line 225
    .line 226
    invoke-virtual {v12, v7, v8, v11, v10}, Lb0/a;->B(JZZ)V

    .line 227
    .line 228
    .line 229
    :cond_b
    :goto_7
    iget-object v12, v3, Lb0/m0;->c:Lb0/a;

    .line 230
    .line 231
    if-eqz v12, :cond_d

    .line 232
    .line 233
    invoke-static {v12}, Lb0/m0;->h(Lb0/a;)Z

    .line 234
    .line 235
    .line 236
    move-result v15

    .line 237
    if-eqz v15, :cond_d

    .line 238
    .line 239
    iget-object v15, v12, Lb0/a;->s:Lr0/c0;

    .line 240
    .line 241
    if-eq v4, v15, :cond_c

    .line 242
    .line 243
    invoke-virtual {v3, v12, v5}, Lb0/m0;->a(Lb0/a;LX2/h;)V

    .line 244
    .line 245
    .line 246
    goto :goto_8

    .line 247
    :cond_c
    if-eqz v9, :cond_d

    .line 248
    .line 249
    invoke-virtual {v12, v7, v8, v11, v10}, Lb0/a;->B(JZZ)V

    .line 250
    .line 251
    .line 252
    :cond_d
    :goto_8
    iget-object v3, v0, Lb0/L;->k:[Lb0/m0;

    .line 253
    .line 254
    aget-object v3, v3, v6

    .line 255
    .line 256
    invoke-virtual {v3}, Lb0/m0;->c()I

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    sub-int v3, v2, v3

    .line 261
    .line 262
    if-lez v3, :cond_e

    .line 263
    .line 264
    invoke-virtual {v0, v6, v11}, Lb0/L;->G(IZ)V

    .line 265
    .line 266
    .line 267
    :cond_e
    iget v3, v0, Lb0/L;->e0:I

    .line 268
    .line 269
    iget-object v4, v0, Lb0/L;->k:[Lb0/m0;

    .line 270
    .line 271
    aget-object v4, v4, v6

    .line 272
    .line 273
    invoke-virtual {v4}, Lb0/m0;->c()I

    .line 274
    .line 275
    .line 276
    move-result v4

    .line 277
    sub-int/2addr v2, v4

    .line 278
    sub-int/2addr v3, v2

    .line 279
    iput v3, v0, Lb0/L;->e0:I

    .line 280
    .line 281
    add-int/lit8 v6, v6, 0x1

    .line 282
    .line 283
    goto :goto_6

    .line 284
    :cond_f
    iget-wide v2, v0, Lb0/L;->g0:J

    .line 285
    .line 286
    invoke-virtual {v0, v1, v2, v3}, Lb0/L;->k([ZJ)V

    .line 287
    .line 288
    .line 289
    iput-boolean v10, v13, Lb0/S;->h:Z

    .line 290
    .line 291
    :cond_10
    move v5, v14

    .line 292
    goto :goto_9

    .line 293
    :cond_11
    move v14, v1

    .line 294
    iget-object v1, v0, Lb0/L;->B:Lb0/U;

    .line 295
    .line 296
    invoke-virtual {v1, v11}, Lb0/U;->n(Lb0/S;)I

    .line 297
    .line 298
    .line 299
    iget-boolean v1, v11, Lb0/S;->e:Z

    .line 300
    .line 301
    if-eqz v1, :cond_10

    .line 302
    .line 303
    iget-object v1, v11, Lb0/S;->g:Lb0/T;

    .line 304
    .line 305
    iget-wide v1, v1, Lb0/T;->b:J

    .line 306
    .line 307
    iget-wide v3, v0, Lb0/L;->g0:J

    .line 308
    .line 309
    iget-wide v5, v11, Lb0/S;->p:J

    .line 310
    .line 311
    sub-long/2addr v3, v5

    .line 312
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 313
    .line 314
    .line 315
    move-result-wide v1

    .line 316
    iget-boolean v3, v0, Lb0/L;->I:Z

    .line 317
    .line 318
    if-eqz v3, :cond_12

    .line 319
    .line 320
    invoke-virtual {v0}, Lb0/L;->d()Z

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    if-eqz v3, :cond_12

    .line 325
    .line 326
    iget-object v3, v0, Lb0/L;->B:Lb0/U;

    .line 327
    .line 328
    iget-object v3, v3, Lb0/U;->k:Lb0/S;

    .line 329
    .line 330
    if-ne v3, v11, :cond_12

    .line 331
    .line 332
    invoke-virtual {v0}, Lb0/L;->g()V

    .line 333
    .line 334
    .line 335
    :cond_12
    iget-object v3, v11, Lb0/S;->j:[Lb0/a;

    .line 336
    .line 337
    array-length v3, v3

    .line 338
    new-array v3, v3, [Z

    .line 339
    .line 340
    const/4 v15, 0x0

    .line 341
    move-object/from16 v16, v3

    .line 342
    .line 343
    move v5, v14

    .line 344
    move-wide v13, v1

    .line 345
    invoke-virtual/range {v11 .. v16}, Lb0/S;->a(Lu0/v;JZ[Z)J

    .line 346
    .line 347
    .line 348
    :goto_9
    invoke-virtual {v0, v10}, Lb0/L;->u(Z)V

    .line 349
    .line 350
    .line 351
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 352
    .line 353
    iget v1, v1, Lb0/e0;->e:I

    .line 354
    .line 355
    if-eq v1, v5, :cond_13

    .line 356
    .line 357
    invoke-virtual {v0}, Lb0/L;->C()V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v0}, Lb0/L;->A0()V

    .line 361
    .line 362
    .line 363
    iget-object v1, v0, Lb0/L;->r:LX/D;

    .line 364
    .line 365
    const/4 v2, 0x2

    .line 366
    invoke-virtual {v1, v2}, LX/D;->e(I)Z

    .line 367
    .line 368
    .line 369
    :cond_13
    :goto_a
    return-void
.end method

.method public final O(ZZZZ)V
    .locals 35

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "ExoPlayerImplInternal"

    .line 4
    .line 5
    iget-object v0, v1, Lb0/L;->r:LX/D;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    invoke-virtual {v0, v3}, LX/D;->d(I)V

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    iput-boolean v3, v1, Lb0/L;->O:Z

    .line 13
    .line 14
    iget-object v0, v1, Lb0/L;->P:Lb0/K;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x1

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, v1, Lb0/L;->S:Lb0/I;

    .line 21
    .line 22
    invoke-virtual {v0, v5}, Lb0/I;->c(I)V

    .line 23
    .line 24
    .line 25
    iput-object v4, v1, Lb0/L;->P:Lb0/K;

    .line 26
    .line 27
    :cond_0
    iput-object v4, v1, Lb0/L;->k0:Lb0/j;

    .line 28
    .line 29
    invoke-virtual {v1, v3, v5}, Lb0/L;->C0(ZZ)V

    .line 30
    .line 31
    .line 32
    iget-object v0, v1, Lb0/L;->x:LX2/h;

    .line 33
    .line 34
    iput-boolean v3, v0, LX2/h;->l:Z

    .line 35
    .line 36
    iget-object v0, v0, LX2/h;->m:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lb0/p0;

    .line 39
    .line 40
    iget-boolean v6, v0, Lb0/p0;->l:Z

    .line 41
    .line 42
    if-eqz v6, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Lb0/p0;->e()J

    .line 45
    .line 46
    .line 47
    move-result-wide v6

    .line 48
    invoke-virtual {v0, v6, v7}, Lb0/p0;->b(J)V

    .line 49
    .line 50
    .line 51
    iput-boolean v3, v0, Lb0/p0;->l:Z

    .line 52
    .line 53
    :cond_1
    const-wide v6, 0xe8d4a51000L

    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    iput-wide v6, v1, Lb0/L;->g0:J

    .line 59
    .line 60
    move v0, v3

    .line 61
    :goto_0
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    :try_start_0
    iget-object v8, v1, Lb0/L;->k:[Lb0/m0;

    .line 67
    .line 68
    array-length v8, v8

    .line 69
    if-ge v0, v8, :cond_2

    .line 70
    .line 71
    invoke-virtual {v1, v0}, Lb0/L;->h(I)V

    .line 72
    .line 73
    .line 74
    add-int/lit8 v0, v0, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :catch_0
    move-exception v0

    .line 78
    goto :goto_1

    .line 79
    :catch_1
    move-exception v0

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    iput-wide v6, v1, Lb0/L;->n0:J
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lb0/j; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :goto_1
    const-string v8, "Disable failed."

    .line 85
    .line 86
    invoke-static {v2, v8, v0}, LX/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    :goto_2
    if-eqz p1, :cond_3

    .line 90
    .line 91
    iget-object v8, v1, Lb0/L;->k:[Lb0/m0;

    .line 92
    .line 93
    array-length v9, v8

    .line 94
    move v10, v3

    .line 95
    :goto_3
    if-ge v10, v9, :cond_3

    .line 96
    .line 97
    aget-object v0, v8, v10

    .line 98
    .line 99
    :try_start_1
    invoke-virtual {v0}, Lb0/m0;->k()V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_2

    .line 100
    .line 101
    .line 102
    goto :goto_4

    .line 103
    :catch_2
    move-exception v0

    .line 104
    const-string v11, "Reset failed."

    .line 105
    .line 106
    invoke-static {v2, v11, v0}, LX/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    :goto_4
    add-int/lit8 v10, v10, 0x1

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_3
    iput v3, v1, Lb0/L;->e0:I

    .line 113
    .line 114
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 115
    .line 116
    iget-object v2, v0, Lb0/e0;->b:Lr0/B;

    .line 117
    .line 118
    iget-wide v8, v0, Lb0/e0;->s:J

    .line 119
    .line 120
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 121
    .line 122
    iget-object v0, v0, Lb0/e0;->b:Lr0/B;

    .line 123
    .line 124
    invoke-virtual {v0}, Lr0/B;->b()Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-nez v0, :cond_5

    .line 129
    .line 130
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 131
    .line 132
    iget-object v10, v1, Lb0/L;->v:LU/Q;

    .line 133
    .line 134
    iget-object v11, v0, Lb0/e0;->b:Lr0/B;

    .line 135
    .line 136
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 137
    .line 138
    invoke-virtual {v0}, LU/T;->p()Z

    .line 139
    .line 140
    .line 141
    move-result v12

    .line 142
    if-nez v12, :cond_5

    .line 143
    .line 144
    iget-object v11, v11, Lr0/B;->a:Ljava/lang/Object;

    .line 145
    .line 146
    invoke-virtual {v0, v11, v10}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    iget-boolean v0, v0, LU/Q;->f:Z

    .line 151
    .line 152
    if-eqz v0, :cond_4

    .line 153
    .line 154
    goto :goto_5

    .line 155
    :cond_4
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 156
    .line 157
    iget-wide v10, v0, Lb0/e0;->s:J

    .line 158
    .line 159
    goto :goto_6

    .line 160
    :cond_5
    :goto_5
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 161
    .line 162
    iget-wide v10, v0, Lb0/e0;->c:J

    .line 163
    .line 164
    :goto_6
    if-eqz p2, :cond_7

    .line 165
    .line 166
    iput-object v4, v1, Lb0/L;->f0:Lb0/K;

    .line 167
    .line 168
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 169
    .line 170
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 171
    .line 172
    invoke-virtual {v1, v0}, Lb0/L;->n(LU/T;)Landroid/util/Pair;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast v2, Lr0/B;

    .line 179
    .line 180
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 181
    .line 182
    check-cast v0, Ljava/lang/Long;

    .line 183
    .line 184
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 185
    .line 186
    .line 187
    move-result-wide v8

    .line 188
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 189
    .line 190
    iget-object v0, v0, Lb0/e0;->b:Lr0/B;

    .line 191
    .line 192
    invoke-virtual {v2, v0}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-nez v0, :cond_6

    .line 197
    .line 198
    :goto_7
    move-wide v11, v8

    .line 199
    move-wide v9, v6

    .line 200
    goto :goto_8

    .line 201
    :cond_6
    move v5, v3

    .line 202
    goto :goto_7

    .line 203
    :cond_7
    move-wide/from16 v33, v10

    .line 204
    .line 205
    move-wide v11, v8

    .line 206
    move-wide/from16 v9, v33

    .line 207
    .line 208
    move v5, v3

    .line 209
    :goto_8
    iget-object v0, v1, Lb0/L;->B:Lb0/U;

    .line 210
    .line 211
    invoke-virtual {v0}, Lb0/U;->b()V

    .line 212
    .line 213
    .line 214
    iput-boolean v3, v1, Lb0/L;->Y:Z

    .line 215
    .line 216
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 217
    .line 218
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 219
    .line 220
    if-eqz p3, :cond_a

    .line 221
    .line 222
    instance-of v6, v0, Lb0/k0;

    .line 223
    .line 224
    if-eqz v6, :cond_a

    .line 225
    .line 226
    check-cast v0, Lb0/k0;

    .line 227
    .line 228
    iget-object v6, v1, Lb0/L;->C:Lb0/d0;

    .line 229
    .line 230
    iget-object v6, v6, Lb0/d0;->j:Lr0/f0;

    .line 231
    .line 232
    iget-object v7, v0, Lb0/k0;->h:[LU/T;

    .line 233
    .line 234
    array-length v8, v7

    .line 235
    new-array v8, v8, [LU/T;

    .line 236
    .line 237
    move v13, v3

    .line 238
    :goto_9
    array-length v14, v7

    .line 239
    if-ge v13, v14, :cond_8

    .line 240
    .line 241
    new-instance v14, Lb0/j0;

    .line 242
    .line 243
    aget-object v15, v7, v13

    .line 244
    .line 245
    invoke-direct {v14, v15}, Lb0/j0;-><init>(LU/T;)V

    .line 246
    .line 247
    .line 248
    aput-object v14, v8, v13

    .line 249
    .line 250
    add-int/lit8 v13, v13, 0x1

    .line 251
    .line 252
    goto :goto_9

    .line 253
    :cond_8
    new-instance v7, Lb0/k0;

    .line 254
    .line 255
    iget-object v0, v0, Lb0/k0;->i:[Ljava/lang/Object;

    .line 256
    .line 257
    invoke-direct {v7, v8, v0, v6}, Lb0/k0;-><init>([LU/T;[Ljava/lang/Object;Lr0/f0;)V

    .line 258
    .line 259
    .line 260
    iget v0, v2, Lr0/B;->b:I

    .line 261
    .line 262
    const/4 v6, -0x1

    .line 263
    if-eq v0, v6, :cond_9

    .line 264
    .line 265
    iget-object v0, v2, Lr0/B;->a:Ljava/lang/Object;

    .line 266
    .line 267
    iget-object v6, v1, Lb0/L;->v:LU/Q;

    .line 268
    .line 269
    invoke-virtual {v7, v0, v6}, Lb0/k0;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 270
    .line 271
    .line 272
    iget-object v0, v1, Lb0/L;->v:LU/Q;

    .line 273
    .line 274
    iget v0, v0, LU/Q;->c:I

    .line 275
    .line 276
    iget-object v6, v1, Lb0/L;->u:LU/S;

    .line 277
    .line 278
    const-wide/16 v13, 0x0

    .line 279
    .line 280
    invoke-virtual {v7, v0, v6, v13, v14}, Lb0/k0;->m(ILU/S;J)LU/S;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v6}, LU/S;->a()Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_9

    .line 288
    .line 289
    new-instance v0, Lr0/B;

    .line 290
    .line 291
    iget-object v6, v2, Lr0/B;->a:Ljava/lang/Object;

    .line 292
    .line 293
    iget-wide v13, v2, Lr0/B;->d:J

    .line 294
    .line 295
    invoke-direct {v0, v13, v14, v6}, Lr0/B;-><init>(JLjava/lang/Object;)V

    .line 296
    .line 297
    .line 298
    move-object v8, v0

    .line 299
    goto :goto_b

    .line 300
    :cond_9
    :goto_a
    move-object v8, v2

    .line 301
    goto :goto_b

    .line 302
    :cond_a
    move-object v7, v0

    .line 303
    goto :goto_a

    .line 304
    :goto_b
    new-instance v6, Lb0/e0;

    .line 305
    .line 306
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 307
    .line 308
    iget v13, v0, Lb0/e0;->e:I

    .line 309
    .line 310
    if-eqz p4, :cond_b

    .line 311
    .line 312
    move-object v14, v4

    .line 313
    goto :goto_c

    .line 314
    :cond_b
    iget-object v2, v0, Lb0/e0;->f:Lb0/j;

    .line 315
    .line 316
    move-object v14, v2

    .line 317
    :goto_c
    if-eqz v5, :cond_c

    .line 318
    .line 319
    sget-object v2, Lr0/k0;->d:Lr0/k0;

    .line 320
    .line 321
    :goto_d
    move-object/from16 v16, v2

    .line 322
    .line 323
    goto :goto_e

    .line 324
    :cond_c
    iget-object v2, v0, Lb0/e0;->h:Lr0/k0;

    .line 325
    .line 326
    goto :goto_d

    .line 327
    :goto_e
    if-eqz v5, :cond_d

    .line 328
    .line 329
    iget-object v2, v1, Lb0/L;->o:Lu0/v;

    .line 330
    .line 331
    :goto_f
    move-object/from16 v17, v2

    .line 332
    .line 333
    goto :goto_10

    .line 334
    :cond_d
    iget-object v2, v0, Lb0/e0;->i:Lu0/v;

    .line 335
    .line 336
    goto :goto_f

    .line 337
    :goto_10
    if-eqz v5, :cond_e

    .line 338
    .line 339
    sget-object v2, Lv2/I;->l:Lv2/G;

    .line 340
    .line 341
    sget-object v2, Lv2/a0;->o:Lv2/a0;

    .line 342
    .line 343
    :goto_11
    move-object/from16 v18, v2

    .line 344
    .line 345
    goto :goto_12

    .line 346
    :cond_e
    iget-object v2, v0, Lb0/e0;->j:Ljava/util/List;

    .line 347
    .line 348
    goto :goto_11

    .line 349
    :goto_12
    iget-boolean v2, v0, Lb0/e0;->l:Z

    .line 350
    .line 351
    iget v5, v0, Lb0/e0;->m:I

    .line 352
    .line 353
    iget v15, v0, Lb0/e0;->n:I

    .line 354
    .line 355
    iget-object v0, v0, Lb0/e0;->o:LU/J;

    .line 356
    .line 357
    const-wide/16 v30, 0x0

    .line 358
    .line 359
    const/16 v32, 0x0

    .line 360
    .line 361
    move/from16 v22, v15

    .line 362
    .line 363
    const/4 v15, 0x0

    .line 364
    const-wide/16 v26, 0x0

    .line 365
    .line 366
    move-object/from16 v19, v8

    .line 367
    .line 368
    move-wide/from16 v24, v11

    .line 369
    .line 370
    move-wide/from16 v28, v11

    .line 371
    .line 372
    move-object/from16 v23, v0

    .line 373
    .line 374
    move/from16 v20, v2

    .line 375
    .line 376
    move/from16 v21, v5

    .line 377
    .line 378
    invoke-direct/range {v6 .. v32}, Lb0/e0;-><init>(LU/T;Lr0/B;JJILb0/j;ZLr0/k0;Lu0/v;Ljava/util/List;Lr0/B;ZIILU/J;JJJJZ)V

    .line 379
    .line 380
    .line 381
    iput-object v6, v1, Lb0/L;->R:Lb0/e0;

    .line 382
    .line 383
    if-eqz p3, :cond_12

    .line 384
    .line 385
    iget-object v0, v1, Lb0/L;->B:Lb0/U;

    .line 386
    .line 387
    iget-object v2, v0, Lb0/U;->q:Ljava/util/ArrayList;

    .line 388
    .line 389
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 390
    .line 391
    .line 392
    move-result v2

    .line 393
    if-nez v2, :cond_10

    .line 394
    .line 395
    new-instance v2, Ljava/util/ArrayList;

    .line 396
    .line 397
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 398
    .line 399
    .line 400
    move v5, v3

    .line 401
    :goto_13
    iget-object v6, v0, Lb0/U;->q:Ljava/util/ArrayList;

    .line 402
    .line 403
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 404
    .line 405
    .line 406
    move-result v6

    .line 407
    if-ge v5, v6, :cond_f

    .line 408
    .line 409
    iget-object v6, v0, Lb0/U;->q:Ljava/util/ArrayList;

    .line 410
    .line 411
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v6

    .line 415
    check-cast v6, Lb0/S;

    .line 416
    .line 417
    invoke-virtual {v6}, Lb0/S;->i()V

    .line 418
    .line 419
    .line 420
    add-int/lit8 v5, v5, 0x1

    .line 421
    .line 422
    goto :goto_13

    .line 423
    :cond_f
    iput-object v2, v0, Lb0/U;->q:Ljava/util/ArrayList;

    .line 424
    .line 425
    iput-object v4, v0, Lb0/U;->m:Lb0/S;

    .line 426
    .line 427
    invoke-virtual {v0}, Lb0/U;->k()V

    .line 428
    .line 429
    .line 430
    :cond_10
    iget-object v2, v1, Lb0/L;->C:Lb0/d0;

    .line 431
    .line 432
    iget-object v4, v2, Lb0/d0;->f:Ljava/util/HashMap;

    .line 433
    .line 434
    invoke-virtual {v4}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 439
    .line 440
    .line 441
    move-result-object v5

    .line 442
    :goto_14
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 443
    .line 444
    .line 445
    move-result v0

    .line 446
    if-eqz v0, :cond_11

    .line 447
    .line 448
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    move-object v6, v0

    .line 453
    check-cast v6, Lb0/b0;

    .line 454
    .line 455
    :try_start_2
    iget-object v0, v6, Lb0/b0;->a:Lr0/a;

    .line 456
    .line 457
    iget-object v7, v6, Lb0/b0;->b:Lb0/W;

    .line 458
    .line 459
    invoke-virtual {v0, v7}, Lr0/a;->r(Lr0/C;)V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_3

    .line 460
    .line 461
    .line 462
    goto :goto_15

    .line 463
    :catch_3
    move-exception v0

    .line 464
    const-string v7, "MediaSourceList"

    .line 465
    .line 466
    const-string v8, "Failed to release child source."

    .line 467
    .line 468
    invoke-static {v7, v8, v0}, LX/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 469
    .line 470
    .line 471
    :goto_15
    iget-object v0, v6, Lb0/b0;->a:Lr0/a;

    .line 472
    .line 473
    iget-object v7, v6, Lb0/b0;->c:Lb0/a0;

    .line 474
    .line 475
    invoke-virtual {v0, v7}, Lr0/a;->u(Lr0/H;)V

    .line 476
    .line 477
    .line 478
    iget-object v0, v6, Lb0/b0;->a:Lr0/a;

    .line 479
    .line 480
    invoke-virtual {v0, v7}, Lr0/a;->t(Lg0/f;)V

    .line 481
    .line 482
    .line 483
    goto :goto_14

    .line 484
    :cond_11
    invoke-virtual {v4}, Ljava/util/HashMap;->clear()V

    .line 485
    .line 486
    .line 487
    iget-object v0, v2, Lb0/d0;->g:Ljava/util/HashSet;

    .line 488
    .line 489
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 490
    .line 491
    .line 492
    iput-boolean v3, v2, Lb0/d0;->k:Z

    .line 493
    .line 494
    :cond_12
    return-void
.end method

.method public final P()V
    .locals 1

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/U;->i:Lb0/S;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lb0/S;->g:Lb0/T;

    .line 8
    .line 9
    iget-boolean v0, v0, Lb0/T;->i:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Lb0/L;->U:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    iput-boolean v0, p0, Lb0/L;->V:Z

    .line 21
    .line 22
    return-void
.end method

.method public final Q(JZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v1, v0, Lb0/U;->i:Lb0/S;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const-wide v2, 0xe8d4a51000L

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    :goto_0
    add-long/2addr p1, v2

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-wide v2, v1, Lb0/S;->p:J

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :goto_1
    iput-wide p1, p0, Lb0/L;->g0:J

    .line 18
    .line 19
    iget-object v2, p0, Lb0/L;->x:LX2/h;

    .line 20
    .line 21
    iget-object v2, v2, LX2/h;->m:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v2, Lb0/p0;

    .line 24
    .line 25
    invoke-virtual {v2, p1, p2}, Lb0/p0;->b(J)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lb0/L;->k:[Lb0/m0;

    .line 29
    .line 30
    array-length p2, p1

    .line 31
    const/4 v2, 0x0

    .line 32
    move v3, v2

    .line 33
    :goto_2
    if-ge v3, p2, :cond_2

    .line 34
    .line 35
    aget-object v4, p1, v3

    .line 36
    .line 37
    iget-wide v5, p0, Lb0/L;->g0:J

    .line 38
    .line 39
    invoke-virtual {v4, v1}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    invoke-virtual {v4, v5, v6, v2, p3}, Lb0/a;->B(JZZ)V

    .line 46
    .line 47
    .line 48
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    iget-object p1, v0, Lb0/U;->i:Lb0/S;

    .line 52
    .line 53
    :goto_3
    if-eqz p1, :cond_5

    .line 54
    .line 55
    iget-object p2, p1, Lb0/S;->o:Lu0/v;

    .line 56
    .line 57
    iget-object p2, p2, Lu0/v;->c:[Lu0/r;

    .line 58
    .line 59
    array-length p3, p2

    .line 60
    move v0, v2

    .line 61
    :goto_4
    if-ge v0, p3, :cond_4

    .line 62
    .line 63
    aget-object v1, p2, v0

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    invoke-interface {v1}, Lu0/r;->p()V

    .line 68
    .line 69
    .line 70
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_4
    iget-object p1, p1, Lb0/S;->m:Lb0/S;

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_5
    return-void
.end method

.method public final R(LU/T;LU/T;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, LU/T;->p()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, LU/T;->p()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p1, p0, Lb0/L;->y:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    add-int/lit8 p2, p2, -0x1

    .line 21
    .line 22
    if-gez p2, :cond_1

    .line 23
    .line 24
    invoke-static {p1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, LA2/j;->r(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    throw p1
.end method

.method public final U(J)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lb0/L;->N:Z

    .line 4
    .line 5
    const-wide/16 v2, 0x3e8

    .line 6
    .line 7
    const/4 v4, 0x3

    .line 8
    sget-wide v5, Lb0/L;->q0:J

    .line 9
    .line 10
    if-eqz v1, :cond_5

    .line 11
    .line 12
    iget-object v1, v0, Lb0/L;->M:Lb0/n0;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 18
    .line 19
    iget v1, v1, Lb0/e0;->e:I

    .line 20
    .line 21
    if-ne v1, v4, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-wide v2, v5

    .line 25
    :goto_0
    iget-object v1, v0, Lb0/L;->k:[Lb0/m0;

    .line 26
    .line 27
    array-length v4, v1

    .line 28
    const/4 v7, 0x0

    .line 29
    :goto_1
    if-ge v7, v4, :cond_3

    .line 30
    .line 31
    aget-object v8, v1, v7

    .line 32
    .line 33
    iget-wide v9, v0, Lb0/L;->g0:J

    .line 34
    .line 35
    iget-wide v11, v0, Lb0/L;->h0:J

    .line 36
    .line 37
    iget-object v13, v8, Lb0/m0;->c:Lb0/a;

    .line 38
    .line 39
    iget-object v8, v8, Lb0/m0;->a:Lb0/a;

    .line 40
    .line 41
    invoke-static {v8}, Lb0/m0;->h(Lb0/a;)Z

    .line 42
    .line 43
    .line 44
    move-result v14

    .line 45
    if-eqz v14, :cond_1

    .line 46
    .line 47
    invoke-virtual {v8, v9, v10, v11, v12}, Lb0/a;->i(JJ)J

    .line 48
    .line 49
    .line 50
    move-result-wide v14

    .line 51
    goto :goto_2

    .line 52
    :cond_1
    const-wide v14, 0x7fffffffffffffffL

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    :goto_2
    if-eqz v13, :cond_2

    .line 58
    .line 59
    iget v8, v13, Lb0/a;->r:I

    .line 60
    .line 61
    if-eqz v8, :cond_2

    .line 62
    .line 63
    invoke-virtual {v13, v9, v10, v11, v12}, Lb0/a;->i(JJ)J

    .line 64
    .line 65
    .line 66
    move-result-wide v8

    .line 67
    invoke-static {v14, v15, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 68
    .line 69
    .line 70
    move-result-wide v14

    .line 71
    :cond_2
    invoke-static {v14, v15}, LX/G;->Z(J)J

    .line 72
    .line 73
    .line 74
    move-result-wide v8

    .line 75
    invoke-static {v2, v3, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 76
    .line 77
    .line 78
    move-result-wide v2

    .line 79
    add-int/lit8 v7, v7, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 83
    .line 84
    invoke-virtual {v1}, Lb0/e0;->m()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_7

    .line 89
    .line 90
    iget-object v1, v0, Lb0/L;->B:Lb0/U;

    .line 91
    .line 92
    iget-object v1, v1, Lb0/U;->i:Lb0/S;

    .line 93
    .line 94
    if-eqz v1, :cond_4

    .line 95
    .line 96
    iget-object v1, v1, Lb0/S;->m:Lb0/S;

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    const/4 v1, 0x0

    .line 100
    :goto_3
    if-eqz v1, :cond_7

    .line 101
    .line 102
    iget-wide v7, v0, Lb0/L;->g0:J

    .line 103
    .line 104
    long-to-float v4, v7

    .line 105
    invoke-static {v2, v3}, LX/G;->M(J)J

    .line 106
    .line 107
    .line 108
    move-result-wide v7

    .line 109
    long-to-float v7, v7

    .line 110
    iget-object v8, v0, Lb0/L;->R:Lb0/e0;

    .line 111
    .line 112
    iget-object v8, v8, Lb0/e0;->o:LU/J;

    .line 113
    .line 114
    iget v8, v8, LU/J;->a:F

    .line 115
    .line 116
    mul-float/2addr v7, v8

    .line 117
    add-float/2addr v7, v4

    .line 118
    invoke-virtual {v1}, Lb0/S;->e()J

    .line 119
    .line 120
    .line 121
    move-result-wide v8

    .line 122
    long-to-float v1, v8

    .line 123
    cmpl-float v1, v7, v1

    .line 124
    .line 125
    if-ltz v1, :cond_7

    .line 126
    .line 127
    invoke-static {v2, v3, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 128
    .line 129
    .line 130
    move-result-wide v2

    .line 131
    goto :goto_4

    .line 132
    :cond_5
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 133
    .line 134
    iget v1, v1, Lb0/e0;->e:I

    .line 135
    .line 136
    if-ne v1, v4, :cond_6

    .line 137
    .line 138
    invoke-virtual {v0}, Lb0/L;->q0()Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-nez v1, :cond_6

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_6
    move-wide v2, v5

    .line 146
    :cond_7
    :goto_4
    add-long v1, p1, v2

    .line 147
    .line 148
    iget-object v3, v0, Lb0/L;->r:LX/D;

    .line 149
    .line 150
    iget-object v3, v3, LX/D;->a:Landroid/os/Handler;

    .line 151
    .line 152
    const/4 v4, 0x2

    .line 153
    invoke-virtual {v3, v4, v1, v2}, Landroid/os/Handler;->sendEmptyMessageAtTime(IJ)Z

    .line 154
    .line 155
    .line 156
    return-void
.end method

.method public final V(Z)V
    .locals 11

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/U;->i:Lb0/S;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/S;->g:Lb0/T;

    .line 6
    .line 7
    iget-object v2, v0, Lb0/T;->a:Lr0/B;

    .line 8
    .line 9
    iget-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 10
    .line 11
    iget-wide v3, v0, Lb0/e0;->s:J

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v1, p0

    .line 16
    invoke-virtual/range {v1 .. v6}, Lb0/L;->X(Lr0/B;JZZ)J

    .line 17
    .line 18
    .line 19
    move-result-wide v3

    .line 20
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 21
    .line 22
    iget-wide v5, v0, Lb0/e0;->s:J

    .line 23
    .line 24
    cmp-long v0, v3, v5

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 29
    .line 30
    iget-wide v5, v0, Lb0/e0;->c:J

    .line 31
    .line 32
    iget-wide v7, v0, Lb0/e0;->d:J

    .line 33
    .line 34
    const/4 v10, 0x5

    .line 35
    move v9, p1

    .line 36
    invoke-virtual/range {v1 .. v10}, Lb0/L;->y(Lr0/B;JJJZI)Lb0/e0;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, v1, Lb0/L;->R:Lb0/e0;

    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final W(Lb0/K;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    iget-boolean v0, v1, Lb0/L;->O:Z

    .line 6
    .line 7
    const/4 v9, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, v1, Lb0/L;->P:Lb0/K;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget v0, v1, Lb0/L;->Q:I

    .line 15
    .line 16
    add-int/2addr v0, v9

    .line 17
    iput v0, v1, Lb0/L;->Q:I

    .line 18
    .line 19
    iget-object v0, v1, Lb0/L;->S:Lb0/I;

    .line 20
    .line 21
    invoke-virtual {v0, v9}, Lb0/I;->c(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iput-object v3, v1, Lb0/L;->P:Lb0/K;

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget-object v0, v1, Lb0/L;->S:Lb0/I;

    .line 28
    .line 29
    invoke-virtual {v0, v9}, Lb0/I;->c(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 33
    .line 34
    iget-object v2, v0, Lb0/e0;->a:LU/T;

    .line 35
    .line 36
    iget v5, v1, Lb0/L;->Z:I

    .line 37
    .line 38
    iget-boolean v6, v1, Lb0/L;->a0:Z

    .line 39
    .line 40
    iget-object v7, v1, Lb0/L;->u:LU/S;

    .line 41
    .line 42
    iget-object v8, v1, Lb0/L;->v:LU/Q;

    .line 43
    .line 44
    const/4 v4, 0x1

    .line 45
    invoke-static/range {v2 .. v8}, Lb0/L;->S(LU/T;Lb0/K;ZIZLU/S;LU/Q;)Landroid/util/Pair;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-wide/16 v4, 0x0

    .line 50
    .line 51
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    const/4 v8, 0x0

    .line 57
    if-nez v0, :cond_2

    .line 58
    .line 59
    iget-object v2, v1, Lb0/L;->R:Lb0/e0;

    .line 60
    .line 61
    iget-object v2, v2, Lb0/e0;->a:LU/T;

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Lb0/L;->n(LU/T;)Landroid/util/Pair;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget-object v10, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v10, Lr0/B;

    .line 70
    .line 71
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v2, Ljava/lang/Long;

    .line 74
    .line 75
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 76
    .line 77
    .line 78
    move-result-wide v11

    .line 79
    iget-object v2, v1, Lb0/L;->R:Lb0/e0;

    .line 80
    .line 81
    iget-object v2, v2, Lb0/e0;->a:LU/T;

    .line 82
    .line 83
    invoke-virtual {v2}, LU/T;->p()Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    xor-int/2addr v2, v9

    .line 88
    move-wide v15, v4

    .line 89
    move-wide v13, v6

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 92
    .line 93
    iget-object v10, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v10, Ljava/lang/Long;

    .line 96
    .line 97
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 98
    .line 99
    .line 100
    move-result-wide v11

    .line 101
    iget-wide v13, v3, Lb0/K;->c:J

    .line 102
    .line 103
    cmp-long v10, v13, v6

    .line 104
    .line 105
    if-nez v10, :cond_3

    .line 106
    .line 107
    move-wide v13, v6

    .line 108
    goto :goto_0

    .line 109
    :cond_3
    move-wide v13, v11

    .line 110
    :goto_0
    iget-object v10, v1, Lb0/L;->B:Lb0/U;

    .line 111
    .line 112
    iget-object v15, v1, Lb0/L;->R:Lb0/e0;

    .line 113
    .line 114
    iget-object v15, v15, Lb0/e0;->a:LU/T;

    .line 115
    .line 116
    invoke-virtual {v10, v15, v2, v11, v12}, Lb0/U;->p(LU/T;Ljava/lang/Object;J)Lr0/B;

    .line 117
    .line 118
    .line 119
    move-result-object v10

    .line 120
    invoke-virtual {v10}, Lr0/B;->b()Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-eqz v2, :cond_5

    .line 125
    .line 126
    iget-object v2, v1, Lb0/L;->R:Lb0/e0;

    .line 127
    .line 128
    iget-object v2, v2, Lb0/e0;->a:LU/T;

    .line 129
    .line 130
    iget-object v11, v10, Lr0/B;->a:Ljava/lang/Object;

    .line 131
    .line 132
    iget-object v12, v1, Lb0/L;->v:LU/Q;

    .line 133
    .line 134
    invoke-virtual {v2, v11, v12}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 135
    .line 136
    .line 137
    iget-object v2, v1, Lb0/L;->v:LU/Q;

    .line 138
    .line 139
    iget v11, v10, Lr0/B;->b:I

    .line 140
    .line 141
    invoke-virtual {v2, v11}, LU/Q;->e(I)I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    iget v11, v10, Lr0/B;->c:I

    .line 146
    .line 147
    if-ne v2, v11, :cond_4

    .line 148
    .line 149
    iget-object v2, v1, Lb0/L;->v:LU/Q;

    .line 150
    .line 151
    iget-object v2, v2, LU/Q;->g:LU/c;

    .line 152
    .line 153
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    :cond_4
    iget-object v2, v1, Lb0/L;->v:LU/Q;

    .line 157
    .line 158
    iget-object v2, v2, LU/Q;->g:LU/c;

    .line 159
    .line 160
    iget v11, v10, Lr0/B;->b:I

    .line 161
    .line 162
    invoke-virtual {v2, v11}, LU/c;->a(I)LU/a;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    invoke-static {v13, v14, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 170
    .line 171
    .line 172
    move-result-wide v13

    .line 173
    move-wide v11, v4

    .line 174
    move-wide v15, v11

    .line 175
    :goto_1
    move v2, v9

    .line 176
    goto :goto_2

    .line 177
    :cond_5
    move-wide v15, v4

    .line 178
    iget-wide v4, v3, Lb0/K;->c:J

    .line 179
    .line 180
    cmp-long v2, v4, v6

    .line 181
    .line 182
    if-nez v2, :cond_6

    .line 183
    .line 184
    goto :goto_1

    .line 185
    :cond_6
    move v2, v8

    .line 186
    :goto_2
    :try_start_0
    iget-object v4, v1, Lb0/L;->R:Lb0/e0;

    .line 187
    .line 188
    iget-object v4, v4, Lb0/e0;->a:LU/T;

    .line 189
    .line 190
    invoke-virtual {v4}, LU/T;->p()Z

    .line 191
    .line 192
    .line 193
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 194
    if-eqz v4, :cond_7

    .line 195
    .line 196
    :try_start_1
    iput-object v3, v1, Lb0/L;->f0:Lb0/K;

    .line 197
    .line 198
    goto :goto_4

    .line 199
    :catchall_0
    move-exception v0

    .line 200
    move v9, v2

    .line 201
    move-object v2, v10

    .line 202
    :goto_3
    move-wide v3, v11

    .line 203
    move-wide v5, v13

    .line 204
    goto/16 :goto_13

    .line 205
    .line 206
    :cond_7
    const/4 v3, 0x4

    .line 207
    if-nez v0, :cond_9

    .line 208
    .line 209
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 210
    .line 211
    iget v0, v0, Lb0/e0;->e:I

    .line 212
    .line 213
    if-eq v0, v9, :cond_8

    .line 214
    .line 215
    invoke-virtual {v1, v3}, Lb0/L;->m0(I)V

    .line 216
    .line 217
    .line 218
    :cond_8
    invoke-virtual {v1, v8, v9, v8, v9}, Lb0/L;->O(ZZZZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 219
    .line 220
    .line 221
    :goto_4
    move v9, v2

    .line 222
    move-object v2, v10

    .line 223
    move-wide v3, v11

    .line 224
    move-wide v5, v13

    .line 225
    goto/16 :goto_e

    .line 226
    .line 227
    :cond_9
    :try_start_2
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 228
    .line 229
    iget-object v0, v0, Lb0/e0;->b:Lr0/B;

    .line 230
    .line 231
    invoke-virtual {v10, v0}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_7

    .line 235
    const/4 v4, 0x2

    .line 236
    if-eqz v0, :cond_e

    .line 237
    .line 238
    :try_start_3
    iget-object v0, v1, Lb0/L;->B:Lb0/U;

    .line 239
    .line 240
    iget-object v0, v0, Lb0/U;->i:Lb0/S;

    .line 241
    .line 242
    if-eqz v0, :cond_b

    .line 243
    .line 244
    iget-boolean v5, v0, Lb0/S;->e:Z

    .line 245
    .line 246
    if-eqz v5, :cond_b

    .line 247
    .line 248
    cmp-long v5, v11, v15

    .line 249
    .line 250
    if-eqz v5, :cond_b

    .line 251
    .line 252
    iget-object v0, v0, Lb0/S;->a:Ljava/lang/Object;

    .line 253
    .line 254
    iget-object v5, v1, Lb0/L;->u:LU/S;

    .line 255
    .line 256
    move-wide v15, v6

    .line 257
    iget-wide v6, v5, LU/S;->m:J

    .line 258
    .line 259
    iget-boolean v5, v1, Lb0/L;->N:Z

    .line 260
    .line 261
    if-eqz v5, :cond_a

    .line 262
    .line 263
    cmp-long v5, v6, v15

    .line 264
    .line 265
    if-eqz v5, :cond_a

    .line 266
    .line 267
    iget-object v5, v1, Lb0/L;->M:Lb0/n0;

    .line 268
    .line 269
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    :cond_a
    iget-object v5, v1, Lb0/L;->L:Lb0/o0;

    .line 273
    .line 274
    invoke-interface {v0, v11, v12, v5}, Lr0/z;->b(JLb0/o0;)J

    .line 275
    .line 276
    .line 277
    move-result-wide v5

    .line 278
    goto :goto_5

    .line 279
    :cond_b
    move-wide v5, v11

    .line 280
    :goto_5
    invoke-static {v5, v6}, LX/G;->Z(J)J

    .line 281
    .line 282
    .line 283
    move-result-wide v15

    .line 284
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 285
    .line 286
    iget-wide v8, v0, Lb0/e0;->s:J

    .line 287
    .line 288
    invoke-static {v8, v9}, LX/G;->Z(J)J

    .line 289
    .line 290
    .line 291
    move-result-wide v8

    .line 292
    cmp-long v0, v15, v8

    .line 293
    .line 294
    if-nez v0, :cond_c

    .line 295
    .line 296
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 297
    .line 298
    iget v8, v0, Lb0/e0;->e:I

    .line 299
    .line 300
    if-eq v8, v4, :cond_d

    .line 301
    .line 302
    const/4 v9, 0x3

    .line 303
    if-ne v8, v9, :cond_c

    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_c
    move v9, v2

    .line 307
    move-object v2, v10

    .line 308
    goto :goto_8

    .line 309
    :cond_d
    :goto_6
    iget-wide v3, v0, Lb0/e0;->s:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 310
    .line 311
    move v9, v2

    .line 312
    move-object v2, v10

    .line 313
    const/4 v10, 0x2

    .line 314
    move-wide v7, v3

    .line 315
    move-wide v5, v13

    .line 316
    :goto_7
    invoke-virtual/range {v1 .. v10}, Lb0/L;->y(Lr0/B;JJJZI)Lb0/e0;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    iput-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 321
    .line 322
    return-void

    .line 323
    :cond_e
    move v9, v2

    .line 324
    move-object v2, v10

    .line 325
    move-wide v5, v11

    .line 326
    :goto_8
    :try_start_4
    iget-boolean v0, v1, Lb0/L;->N:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    .line 327
    .line 328
    if-eqz v0, :cond_10

    .line 329
    .line 330
    :try_start_5
    iget-object v0, v1, Lb0/L;->k:[Lb0/m0;

    .line 331
    .line 332
    array-length v8, v0

    .line 333
    const/4 v10, 0x0

    .line 334
    :goto_9
    if-ge v10, v8, :cond_10

    .line 335
    .line 336
    aget-object v15, v0, v10

    .line 337
    .line 338
    invoke-virtual {v15}, Lb0/m0;->g()Z

    .line 339
    .line 340
    .line 341
    move-result v16

    .line 342
    if-eqz v16, :cond_f

    .line 343
    .line 344
    iget-object v15, v15, Lb0/m0;->a:Lb0/a;

    .line 345
    .line 346
    iget v15, v15, Lb0/a;->l:I

    .line 347
    .line 348
    if-ne v15, v4, :cond_f

    .line 349
    .line 350
    const/4 v7, 0x1

    .line 351
    iput-boolean v7, v1, Lb0/L;->O:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 352
    .line 353
    goto :goto_a

    .line 354
    :catchall_1
    move-exception v0

    .line 355
    goto/16 :goto_3

    .line 356
    .line 357
    :cond_f
    const/4 v7, 0x1

    .line 358
    add-int/lit8 v10, v10, 0x1

    .line 359
    .line 360
    goto :goto_9

    .line 361
    :cond_10
    const/4 v7, 0x1

    .line 362
    :goto_a
    :try_start_6
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 363
    .line 364
    iget v0, v0, Lb0/e0;->e:I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 365
    .line 366
    if-ne v0, v3, :cond_11

    .line 367
    .line 368
    move-wide v3, v5

    .line 369
    move v6, v7

    .line 370
    goto :goto_b

    .line 371
    :cond_11
    move-wide v3, v5

    .line 372
    const/4 v6, 0x0

    .line 373
    :goto_b
    :try_start_7
    iget-object v0, v1, Lb0/L;->B:Lb0/U;

    .line 374
    .line 375
    iget-object v5, v0, Lb0/U;->i:Lb0/S;

    .line 376
    .line 377
    iget-object v0, v0, Lb0/U;->j:Lb0/S;

    .line 378
    .line 379
    if-eq v5, v0, :cond_12

    .line 380
    .line 381
    move v5, v7

    .line 382
    goto :goto_c

    .line 383
    :cond_12
    const/4 v5, 0x0

    .line 384
    :goto_c
    invoke-virtual/range {v1 .. v6}, Lb0/L;->X(Lr0/B;JZZ)J

    .line 385
    .line 386
    .line 387
    move-result-wide v15
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 388
    cmp-long v0, v11, v15

    .line 389
    .line 390
    if-eqz v0, :cond_13

    .line 391
    .line 392
    move/from16 v17, v7

    .line 393
    .line 394
    goto :goto_d

    .line 395
    :cond_13
    const/16 v17, 0x0

    .line 396
    .line 397
    :goto_d
    or-int v9, v9, v17

    .line 398
    .line 399
    :try_start_8
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 400
    .line 401
    move-object v3, v2

    .line 402
    :try_start_9
    iget-object v2, v0, Lb0/e0;->a:LU/T;

    .line 403
    .line 404
    iget-object v5, v0, Lb0/e0;->b:Lr0/B;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 405
    .line 406
    const/4 v8, 0x1

    .line 407
    move-object v4, v2

    .line 408
    move-wide v6, v13

    .line 409
    :try_start_a
    invoke-virtual/range {v1 .. v8}, Lb0/L;->B0(LU/T;Lr0/B;LU/T;Lr0/B;JZ)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 410
    .line 411
    .line 412
    move-object v2, v3

    .line 413
    move-wide v5, v6

    .line 414
    move-wide v3, v15

    .line 415
    :goto_e
    const/4 v10, 0x2

    .line 416
    move-wide v7, v3

    .line 417
    move-object/from16 v1, p0

    .line 418
    .line 419
    goto :goto_7

    .line 420
    :catchall_2
    move-exception v0

    .line 421
    move-object v2, v3

    .line 422
    move-wide v5, v6

    .line 423
    :goto_f
    move-wide v3, v15

    .line 424
    goto :goto_13

    .line 425
    :catchall_3
    move-exception v0

    .line 426
    move-object v2, v3

    .line 427
    :goto_10
    move-wide v5, v13

    .line 428
    goto :goto_f

    .line 429
    :catchall_4
    move-exception v0

    .line 430
    goto :goto_10

    .line 431
    :catchall_5
    move-exception v0

    .line 432
    goto :goto_12

    .line 433
    :goto_11
    move-wide v3, v11

    .line 434
    goto :goto_13

    .line 435
    :catchall_6
    move-exception v0

    .line 436
    :goto_12
    move-wide v5, v13

    .line 437
    goto :goto_11

    .line 438
    :catchall_7
    move-exception v0

    .line 439
    move v9, v2

    .line 440
    move-object v2, v10

    .line 441
    goto :goto_12

    .line 442
    :goto_13
    const/4 v10, 0x2

    .line 443
    move-wide v7, v3

    .line 444
    invoke-virtual/range {v1 .. v10}, Lb0/L;->y(Lr0/B;JJJZI)Lb0/e0;

    .line 445
    .line 446
    .line 447
    move-result-object v2

    .line 448
    iput-object v2, v1, Lb0/L;->R:Lb0/e0;

    .line 449
    .line 450
    throw v0
.end method

.method public final X(Lr0/B;JZZ)J
    .locals 9

    .line 1
    invoke-virtual {p0}, Lb0/L;->u0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p0, v0, v1}, Lb0/L;->C0(ZZ)V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    if-nez p5, :cond_0

    .line 11
    .line 12
    iget-object p5, p0, Lb0/L;->R:Lb0/e0;

    .line 13
    .line 14
    iget p5, p5, Lb0/e0;->e:I

    .line 15
    .line 16
    const/4 v3, 0x3

    .line 17
    if-ne p5, v3, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0, v2}, Lb0/L;->m0(I)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object p5, p0, Lb0/L;->B:Lb0/U;

    .line 23
    .line 24
    iget-object p5, p5, Lb0/U;->i:Lb0/S;

    .line 25
    .line 26
    move-object v3, p5

    .line 27
    :goto_0
    if-eqz v3, :cond_3

    .line 28
    .line 29
    iget-object v4, v3, Lb0/S;->g:Lb0/T;

    .line 30
    .line 31
    iget-object v4, v4, Lb0/T;->a:Lr0/B;

    .line 32
    .line 33
    invoke-virtual {p1, v4}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    iget-object v3, v3, Lb0/S;->m:Lb0/S;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    :goto_1
    if-nez p4, :cond_4

    .line 44
    .line 45
    if-ne p5, v3, :cond_4

    .line 46
    .line 47
    if-eqz v3, :cond_7

    .line 48
    .line 49
    iget-wide p4, v3, Lb0/S;->p:J

    .line 50
    .line 51
    add-long/2addr p4, p2

    .line 52
    const-wide/16 v4, 0x0

    .line 53
    .line 54
    cmp-long p1, p4, v4

    .line 55
    .line 56
    if-gez p1, :cond_7

    .line 57
    .line 58
    :cond_4
    move p1, v0

    .line 59
    :goto_2
    iget-object p4, p0, Lb0/L;->k:[Lb0/m0;

    .line 60
    .line 61
    array-length p4, p4

    .line 62
    if-ge p1, p4, :cond_5

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Lb0/L;->h(I)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 p1, p1, 0x1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_5
    const-wide p4, -0x7fffffffffffffffL    # -4.9E-324

    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    iput-wide p4, p0, Lb0/L;->n0:J

    .line 76
    .line 77
    if-eqz v3, :cond_7

    .line 78
    .line 79
    :goto_3
    iget-object p1, p0, Lb0/L;->B:Lb0/U;

    .line 80
    .line 81
    iget-object p4, p1, Lb0/U;->i:Lb0/S;

    .line 82
    .line 83
    if-eq p4, v3, :cond_6

    .line 84
    .line 85
    invoke-virtual {p1}, Lb0/U;->a()Lb0/S;

    .line 86
    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_6
    invoke-virtual {p1, v3}, Lb0/U;->n(Lb0/S;)I

    .line 90
    .line 91
    .line 92
    const-wide p4, 0xe8d4a51000L

    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    iput-wide p4, v3, Lb0/S;->p:J

    .line 98
    .line 99
    iget-object p1, p0, Lb0/L;->k:[Lb0/m0;

    .line 100
    .line 101
    array-length p1, p1

    .line 102
    new-array p1, p1, [Z

    .line 103
    .line 104
    iget-object p4, p0, Lb0/L;->B:Lb0/U;

    .line 105
    .line 106
    iget-object p4, p4, Lb0/U;->j:Lb0/S;

    .line 107
    .line 108
    invoke-virtual {p4}, Lb0/S;->e()J

    .line 109
    .line 110
    .line 111
    move-result-wide p4

    .line 112
    invoke-virtual {p0, p1, p4, p5}, Lb0/L;->k([ZJ)V

    .line 113
    .line 114
    .line 115
    iput-boolean v1, v3, Lb0/S;->h:Z

    .line 116
    .line 117
    :cond_7
    invoke-virtual {p0}, Lb0/L;->g()V

    .line 118
    .line 119
    .line 120
    if-eqz v3, :cond_10

    .line 121
    .line 122
    iget-object p1, p0, Lb0/L;->B:Lb0/U;

    .line 123
    .line 124
    invoke-virtual {p1, v3}, Lb0/U;->n(Lb0/S;)I

    .line 125
    .line 126
    .line 127
    iget-boolean p1, v3, Lb0/S;->e:Z

    .line 128
    .line 129
    if-nez p1, :cond_8

    .line 130
    .line 131
    iget-object p1, v3, Lb0/S;->g:Lb0/T;

    .line 132
    .line 133
    invoke-virtual {p1, p2, p3}, Lb0/T;->b(J)Lb0/T;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    iput-object p1, v3, Lb0/S;->g:Lb0/T;

    .line 138
    .line 139
    goto/16 :goto_7

    .line 140
    .line 141
    :cond_8
    iget-boolean p1, v3, Lb0/S;->f:Z

    .line 142
    .line 143
    if-eqz p1, :cond_f

    .line 144
    .line 145
    iget-boolean p1, p0, Lb0/L;->N:Z

    .line 146
    .line 147
    if-eqz p1, :cond_e

    .line 148
    .line 149
    iget-object p1, p0, Lb0/L;->M:Lb0/n0;

    .line 150
    .line 151
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    iget-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 155
    .line 156
    iget-object p1, p1, Lb0/e0;->a:LU/T;

    .line 157
    .line 158
    invoke-virtual {p1}, LU/T;->p()Z

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    if-nez p1, :cond_e

    .line 163
    .line 164
    iget-object p1, v3, Lb0/S;->g:Lb0/T;

    .line 165
    .line 166
    iget-object p1, p1, Lb0/T;->a:Lr0/B;

    .line 167
    .line 168
    iget-object p4, p0, Lb0/L;->R:Lb0/e0;

    .line 169
    .line 170
    iget-object p4, p4, Lb0/e0;->b:Lr0/B;

    .line 171
    .line 172
    invoke-virtual {p1, p4}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    if-nez p1, :cond_9

    .line 177
    .line 178
    goto :goto_6

    .line 179
    :cond_9
    iget-wide p4, v3, Lb0/S;->p:J

    .line 180
    .line 181
    add-long/2addr p4, p2

    .line 182
    iget-object p1, p0, Lb0/L;->k:[Lb0/m0;

    .line 183
    .line 184
    array-length v4, p1

    .line 185
    move v5, v0

    .line 186
    move v6, v1

    .line 187
    :goto_4
    if-ge v5, v4, :cond_c

    .line 188
    .line 189
    aget-object v7, p1, v5

    .line 190
    .line 191
    invoke-virtual {v7}, Lb0/m0;->g()Z

    .line 192
    .line 193
    .line 194
    move-result v8

    .line 195
    if-eqz v8, :cond_b

    .line 196
    .line 197
    invoke-virtual {v7, v3}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 198
    .line 199
    .line 200
    move-result-object v7

    .line 201
    if-eqz v7, :cond_a

    .line 202
    .line 203
    invoke-virtual {v7, p4, p5}, Lb0/a;->F(J)Z

    .line 204
    .line 205
    .line 206
    move-result v7

    .line 207
    if-eqz v7, :cond_a

    .line 208
    .line 209
    move v7, v1

    .line 210
    goto :goto_5

    .line 211
    :cond_a
    move v7, v0

    .line 212
    :goto_5
    and-int/2addr v6, v7

    .line 213
    :cond_b
    add-int/lit8 v5, v5, 0x1

    .line 214
    .line 215
    goto :goto_4

    .line 216
    :cond_c
    if-nez v6, :cond_d

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_d
    iget-object p1, v3, Lb0/S;->a:Ljava/lang/Object;

    .line 220
    .line 221
    iget-object p4, p0, Lb0/L;->R:Lb0/e0;

    .line 222
    .line 223
    iget-wide p4, p4, Lb0/e0;->s:J

    .line 224
    .line 225
    sget-object v4, Lb0/o0;->c:Lb0/o0;

    .line 226
    .line 227
    invoke-interface {p1, p4, p5, v4}, Lr0/z;->b(JLb0/o0;)J

    .line 228
    .line 229
    .line 230
    move-result-wide p4

    .line 231
    iget-object p1, v3, Lb0/S;->a:Ljava/lang/Object;

    .line 232
    .line 233
    invoke-interface {p1, p2, p3, v4}, Lr0/z;->b(JLb0/o0;)J

    .line 234
    .line 235
    .line 236
    move-result-wide v4

    .line 237
    cmp-long p1, p4, v4

    .line 238
    .line 239
    if-nez p1, :cond_e

    .line 240
    .line 241
    move v1, v0

    .line 242
    goto :goto_7

    .line 243
    :cond_e
    :goto_6
    iget-object p1, v3, Lb0/S;->a:Ljava/lang/Object;

    .line 244
    .line 245
    invoke-interface {p1, p2, p3}, Lr0/z;->t(J)J

    .line 246
    .line 247
    .line 248
    move-result-wide p2

    .line 249
    iget-object p1, v3, Lb0/S;->a:Ljava/lang/Object;

    .line 250
    .line 251
    iget-wide p4, p0, Lb0/L;->w:J

    .line 252
    .line 253
    sub-long p4, p2, p4

    .line 254
    .line 255
    invoke-interface {p1, p4, p5}, Lr0/z;->v(J)V

    .line 256
    .line 257
    .line 258
    :cond_f
    :goto_7
    invoke-virtual {p0, p2, p3, v1}, Lb0/L;->Q(JZ)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {p0}, Lb0/L;->C()V

    .line 262
    .line 263
    .line 264
    goto :goto_8

    .line 265
    :cond_10
    iget-object p1, p0, Lb0/L;->B:Lb0/U;

    .line 266
    .line 267
    invoke-virtual {p1}, Lb0/U;->b()V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0, p2, p3, v1}, Lb0/L;->Q(JZ)V

    .line 271
    .line 272
    .line 273
    :goto_8
    invoke-virtual {p0, v0}, Lb0/L;->u(Z)V

    .line 274
    .line 275
    .line 276
    iget-object p1, p0, Lb0/L;->r:LX/D;

    .line 277
    .line 278
    invoke-virtual {p1, v2}, LX/D;->e(I)Z

    .line 279
    .line 280
    .line 281
    return-wide p2
.end method

.method public final Y(Lb0/i0;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lb0/L;->r:LX/D;

    .line 5
    .line 6
    iget-object v1, p1, Lb0/i0;->e:Landroid/os/Looper;

    .line 7
    .line 8
    iget-object v2, p0, Lb0/L;->t:Landroid/os/Looper;

    .line 9
    .line 10
    if-ne v1, v2, :cond_2

    .line 11
    .line 12
    monitor-enter p1

    .line 13
    monitor-exit p1

    .line 14
    const/4 v1, 0x1

    .line 15
    :try_start_0
    iget-object v2, p1, Lb0/i0;->a:Lb0/h0;

    .line 16
    .line 17
    iget v3, p1, Lb0/i0;->c:I

    .line 18
    .line 19
    iget-object v4, p1, Lb0/i0;->d:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-interface {v2, v3, v4}, Lb0/h0;->b(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v1}, Lb0/i0;->a(Z)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 28
    .line 29
    iget p1, p1, Lb0/e0;->e:I

    .line 30
    .line 31
    const/4 v1, 0x3

    .line 32
    const/4 v2, 0x2

    .line 33
    if-eq p1, v1, :cond_1

    .line 34
    .line 35
    if-ne p1, v2, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-void

    .line 39
    :cond_1
    :goto_0
    invoke-virtual {v0, v2}, LX/D;->e(I)Z

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    invoke-virtual {p1, v1}, Lb0/i0;->a(Z)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_2
    const/16 v1, 0xf

    .line 49
    .line 50
    invoke-virtual {v0, v1, p1}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, LX/C;->b()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final Z(Lb0/i0;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lb0/i0;->e:Landroid/os/Looper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const-string v0, "TAG"

    .line 14
    .line 15
    const-string v1, "Trying to send message on a dead thread."

    .line 16
    .line 17
    invoke-static {v0, v1}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Lb0/i0;->a(Z)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    iget-object v2, p0, Lb0/L;->z:LX/B;

    .line 27
    .line 28
    invoke-virtual {v2, v0, v1}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, LL2/b0;

    .line 33
    .line 34
    invoke-direct {v1, p0, p1}, LL2/b0;-><init>(Lb0/L;Lb0/i0;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final a(JJLU/p;Landroid/media/MediaFormat;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lb0/L;->O:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lb0/L;->r:LX/D;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, LX/D;->b()LX/C;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iget-object p1, p1, LX/D;->a:Landroid/os/Handler;

    .line 15
    .line 16
    const/16 p3, 0x25

    .line 17
    .line 18
    invoke-virtual {p1, p3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p2, LX/C;->a:Landroid/os/Message;

    .line 23
    .line 24
    invoke-virtual {p2}, LX/C;->b()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final a0(LU/d;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/L;->n:Lu0/u;

    .line 2
    .line 3
    check-cast v0, Lu0/p;

    .line 4
    .line 5
    iget-object v1, v0, Lu0/p;->i:LU/d;

    .line 6
    .line 7
    invoke-virtual {v1, p1}, LU/d;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iput-object p1, v0, Lu0/p;->i:LU/d;

    .line 15
    .line 16
    invoke-virtual {v0}, Lu0/p;->e()V

    .line 17
    .line 18
    .line 19
    :goto_0
    if-eqz p2, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    :goto_1
    iget-object p2, p0, Lb0/L;->J:LV/e;

    .line 24
    .line 25
    iget-object v0, p2, LV/e;->d:LU/d;

    .line 26
    .line 27
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_5

    .line 32
    .line 33
    iput-object p1, p2, LV/e;->d:LU/d;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    const/4 v1, 0x1

    .line 37
    if-nez p1, :cond_2

    .line 38
    .line 39
    move p1, v0

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move p1, v1

    .line 42
    :goto_2
    iput p1, p2, LV/e;->f:I

    .line 43
    .line 44
    if-eq p1, v1, :cond_3

    .line 45
    .line 46
    if-nez p1, :cond_4

    .line 47
    .line 48
    :cond_3
    move v0, v1

    .line 49
    :cond_4
    const-string p1, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME."

    .line 50
    .line 51
    invoke-static {p1, v0}, La/a;->h(Ljava/lang/String;Z)V

    .line 52
    .line 53
    .line 54
    :cond_5
    iget-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 55
    .line 56
    iget-boolean v0, p1, Lb0/e0;->l:Z

    .line 57
    .line 58
    iget v1, p1, Lb0/e0;->n:I

    .line 59
    .line 60
    iget v2, p1, Lb0/e0;->m:I

    .line 61
    .line 62
    iget p1, p1, Lb0/e0;->e:I

    .line 63
    .line 64
    invoke-virtual {p2, p1, v0}, LV/e;->d(IZ)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-virtual {p0, p1, v1, v2, v0}, Lb0/L;->z0(IIIZ)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final b(Lb0/H;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb0/L;->S:Lb0/I;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lb0/I;->c(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iget-object v1, p0, Lb0/L;->C:Lb0/d0;

    .line 9
    .line 10
    if-ne p2, v0, :cond_0

    .line 11
    .line 12
    iget-object p2, v1, Lb0/d0;->b:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    :cond_0
    iget-object v0, p1, Lb0/H;->a:Ljava/util/ArrayList;

    .line 19
    .line 20
    iget-object p1, p1, Lb0/H;->b:Lr0/f0;

    .line 21
    .line 22
    invoke-virtual {v1, p2, v0, p1}, Lb0/d0;->a(ILjava/util/ArrayList;Lr0/f0;)LU/T;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 p2, 0x0

    .line 27
    invoke-virtual {p0, p1, p2}, Lb0/L;->v(LU/T;Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final b0(ZLX/f;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lb0/L;->b0:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lb0/L;->b0:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lb0/L;->k:[Lb0/m0;

    .line 10
    .line 11
    array-length v0, p1

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_0

    .line 14
    .line 15
    aget-object v2, p1, v1

    .line 16
    .line 17
    invoke-virtual {v2}, Lb0/m0;->k()V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-eqz p2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p2}, LX/f;->c()Z

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final c()V
    .locals 7

    .line 1
    iget-object v0, p0, Lb0/L;->k:[Lb0/m0;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_2

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    iget-boolean v4, p0, Lb0/L;->N:Z

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    iget-object v4, p0, Lb0/L;->M:Lb0/n0;

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/4 v4, 0x0

    .line 17
    :goto_1
    iget-object v5, v3, Lb0/m0;->a:Lb0/a;

    .line 18
    .line 19
    const/16 v6, 0x12

    .line 20
    .line 21
    invoke-interface {v5, v6, v4}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object v3, v3, Lb0/m0;->c:Lb0/a;

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    invoke-interface {v3, v6, v4}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return-void
.end method

.method public final c0(Lb0/H;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lb0/L;->S:Lb0/I;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lb0/I;->c(I)V

    .line 5
    .line 6
    .line 7
    iget v0, p1, Lb0/H;->c:I

    .line 8
    .line 9
    iget-object v1, p1, Lb0/H;->b:Lr0/f0;

    .line 10
    .line 11
    iget-object v2, p1, Lb0/H;->a:Ljava/util/ArrayList;

    .line 12
    .line 13
    const/4 v3, -0x1

    .line 14
    if-eq v0, v3, :cond_0

    .line 15
    .line 16
    new-instance v0, Lb0/K;

    .line 17
    .line 18
    new-instance v3, Lb0/k0;

    .line 19
    .line 20
    invoke-direct {v3, v2, v1}, Lb0/k0;-><init>(Ljava/util/ArrayList;Lr0/f0;)V

    .line 21
    .line 22
    .line 23
    iget v4, p1, Lb0/H;->c:I

    .line 24
    .line 25
    iget-wide v5, p1, Lb0/H;->d:J

    .line 26
    .line 27
    invoke-direct {v0, v3, v4, v5, v6}, Lb0/K;-><init>(LU/T;IJ)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lb0/L;->f0:Lb0/K;

    .line 31
    .line 32
    :cond_0
    iget-object p1, p0, Lb0/L;->C:Lb0/d0;

    .line 33
    .line 34
    iget-object v0, p1, Lb0/d0;->b:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-virtual {p1, v4, v3}, Lb0/d0;->g(II)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-virtual {p1, v0, v2, v1}, Lb0/d0;->a(ILjava/util/ArrayList;Lr0/f0;)LU/T;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p0, p1, v4}, Lb0/L;->v(LU/T;Z)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final d()Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lb0/L;->I:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lb0/L;->k:[Lb0/m0;

    .line 8
    .line 9
    array-length v2, v0

    .line 10
    move v3, v1

    .line 11
    :goto_0
    if-ge v3, v2, :cond_2

    .line 12
    .line 13
    aget-object v4, v0, v3

    .line 14
    .line 15
    invoke-virtual {v4}, Lb0/m0;->f()Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    return v1
.end method

.method public final d0(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lb0/L;->U:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lb0/L;->P()V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lb0/L;->V:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lb0/L;->B:Lb0/U;

    .line 11
    .line 12
    iget-object v0, p1, Lb0/U;->j:Lb0/S;

    .line 13
    .line 14
    iget-object p1, p1, Lb0/U;->i:Lb0/S;

    .line 15
    .line 16
    if-eq v0, p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    invoke-virtual {p0, p1}, Lb0/L;->V(Z)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {p0, p1}, Lb0/L;->u(Z)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final e(Lr0/z;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb0/L;->r:LX/D;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, LX/C;->b()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final e0(LU/J;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb0/L;->r:LX/D;

    .line 2
    .line 3
    const/16 v1, 0x10

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LX/D;->d(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lb0/L;->x:LX2/h;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LX2/h;->c(LU/J;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, LX2/h;->d()LU/J;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x1

    .line 18
    iget v1, p1, LU/J;->a:F

    .line 19
    .line 20
    invoke-virtual {p0, p1, v1, v0, v0}, Lb0/L;->x(LU/J;FZZ)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb0/L;->N()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, v0}, Lb0/L;->V(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final f0(Lb0/n;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lb0/L;->m0:Lb0/n;

    .line 2
    .line 3
    iget-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 6
    .line 7
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object p1, v0, Lb0/U;->q:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    new-instance p1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    :goto_0
    iget-object v2, v0, Lb0/U;->q:Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-ge v1, v2, :cond_0

    .line 36
    .line 37
    iget-object v2, v0, Lb0/U;->q:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lb0/S;

    .line 44
    .line 45
    invoke-virtual {v2}, Lb0/S;->i()V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iput-object p1, v0, Lb0/U;->q:Ljava/util/ArrayList;

    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    iput-object p1, v0, Lb0/U;->m:Lb0/S;

    .line 55
    .line 56
    invoke-virtual {v0}, Lb0/U;->k()V

    .line 57
    .line 58
    .line 59
    :cond_1
    return-void
.end method

.method public final g()V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lb0/L;->I:Z

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    invoke-virtual {p0}, Lb0/L;->d()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_6

    .line 12
    :cond_0
    iget-object v0, p0, Lb0/L;->k:[Lb0/m0;

    .line 13
    .line 14
    array-length v1, v0

    .line 15
    const/4 v2, 0x0

    .line 16
    move v3, v2

    .line 17
    :goto_0
    if-ge v3, v1, :cond_6

    .line 18
    .line 19
    aget-object v4, v0, v3

    .line 20
    .line 21
    invoke-virtual {v4}, Lb0/m0;->c()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    invoke-virtual {v4}, Lb0/m0;->f()Z

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-nez v6, :cond_1

    .line 30
    .line 31
    goto :goto_5

    .line 32
    :cond_1
    iget v6, v4, Lb0/m0;->d:I

    .line 33
    .line 34
    const/4 v7, 0x1

    .line 35
    const/4 v8, 0x4

    .line 36
    if-eq v6, v8, :cond_3

    .line 37
    .line 38
    const/4 v9, 0x2

    .line 39
    if-ne v6, v9, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move v9, v2

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    :goto_1
    move v9, v7

    .line 45
    :goto_2
    if-ne v6, v8, :cond_4

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_4
    move v7, v2

    .line 49
    :goto_3
    if-eqz v9, :cond_5

    .line 50
    .line 51
    iget-object v6, v4, Lb0/m0;->a:Lb0/a;

    .line 52
    .line 53
    goto :goto_4

    .line 54
    :cond_5
    iget-object v6, v4, Lb0/m0;->c:Lb0/a;

    .line 55
    .line 56
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    :goto_4
    iget-object v8, p0, Lb0/L;->x:LX2/h;

    .line 60
    .line 61
    invoke-virtual {v4, v6, v8}, Lb0/m0;->a(Lb0/a;LX2/h;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, v9}, Lb0/m0;->i(Z)V

    .line 65
    .line 66
    .line 67
    iput v7, v4, Lb0/m0;->d:I

    .line 68
    .line 69
    :goto_5
    iget v6, p0, Lb0/L;->e0:I

    .line 70
    .line 71
    invoke-virtual {v4}, Lb0/m0;->c()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    sub-int/2addr v5, v4

    .line 76
    sub-int/2addr v6, v5

    .line 77
    iput v6, p0, Lb0/L;->e0:I

    .line 78
    .line 79
    add-int/lit8 v3, v3, 0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    iput-wide v0, p0, Lb0/L;->n0:J

    .line 88
    .line 89
    :cond_7
    :goto_6
    return-void
.end method

.method public final g0(I)V
    .locals 2

    .line 1
    iput p1, p0, Lb0/L;->Z:I

    .line 2
    .line 3
    iget-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 6
    .line 7
    iget-object v1, p0, Lb0/L;->B:Lb0/U;

    .line 8
    .line 9
    iput p1, v1, Lb0/U;->g:I

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lb0/U;->r(LU/T;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    and-int/lit8 v0, p1, 0x1

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    invoke-virtual {p0, p1}, Lb0/L;->V(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    and-int/lit8 p1, p1, 0x2

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lb0/L;->g()V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 32
    invoke-virtual {p0, p1}, Lb0/L;->u(Z)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final h(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lb0/L;->k:[Lb0/m0;

    .line 2
    .line 3
    aget-object v1, v0, p1

    .line 4
    .line 5
    invoke-virtual {v1}, Lb0/m0;->c()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget-object v0, v0, p1

    .line 10
    .line 11
    iget-object v2, v0, Lb0/m0;->a:Lb0/a;

    .line 12
    .line 13
    iget-object v3, p0, Lb0/L;->x:LX2/h;

    .line 14
    .line 15
    invoke-virtual {v0, v2, v3}, Lb0/m0;->a(Lb0/a;LX2/h;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, v0, Lb0/m0;->c:Lb0/a;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    iget v5, v2, Lb0/a;->r:I

    .line 24
    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    iget v5, v0, Lb0/m0;->d:I

    .line 28
    .line 29
    const/4 v6, 0x3

    .line 30
    if-eq v5, v6, :cond_0

    .line 31
    .line 32
    const/4 v5, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v5, v4

    .line 35
    :goto_0
    invoke-virtual {v0, v2, v3}, Lb0/m0;->a(Lb0/a;LX2/h;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v4}, Lb0/m0;->i(Z)V

    .line 39
    .line 40
    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    iget-object v3, v0, Lb0/m0;->a:Lb0/a;

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    const/16 v5, 0x11

    .line 49
    .line 50
    invoke-interface {v2, v5, v3}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iput v4, v0, Lb0/m0;->d:I

    .line 54
    .line 55
    invoke-virtual {p0, p1, v4}, Lb0/L;->G(IZ)V

    .line 56
    .line 57
    .line 58
    iget p1, p0, Lb0/L;->e0:I

    .line 59
    .line 60
    sub-int/2addr p1, v1

    .line 61
    iput p1, p0, Lb0/L;->e0:I

    .line 62
    .line 63
    return-void
.end method

.method public final h0(Z)V
    .locals 4

    .line 1
    if-nez p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lb0/L;->P:Lb0/K;

    .line 4
    .line 5
    const/16 v1, 0x25

    .line 6
    .line 7
    iget-object v2, p0, Lb0/L;->r:LX/D;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, Lb0/L;->O:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, v2, LX/D;->a:Landroid/os/Handler;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget v0, p0, Lb0/L;->Q:I

    .line 24
    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    iput v0, p0, Lb0/L;->Q:I

    .line 28
    .line 29
    :cond_0
    iget v0, p0, Lb0/L;->Q:I

    .line 30
    .line 31
    if-lez v0, :cond_1

    .line 32
    .line 33
    new-instance v3, LL2/b0;

    .line 34
    .line 35
    invoke-direct {v3, p0, v0}, LL2/b0;-><init>(Lb0/L;I)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lb0/L;->H:LX/D;

    .line 39
    .line 40
    invoke-virtual {v0, v3}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 41
    .line 42
    .line 43
    :cond_1
    const/4 v0, 0x0

    .line 44
    iput v0, p0, Lb0/L;->Q:I

    .line 45
    .line 46
    iput-boolean v0, p0, Lb0/L;->O:Z

    .line 47
    .line 48
    invoke-virtual {v2, v1}, LX/D;->d(I)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lb0/L;->P:Lb0/K;

    .line 52
    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    invoke-virtual {p0, v1}, Lb0/L;->W(Lb0/K;)V

    .line 56
    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    iput-object v1, p0, Lb0/L;->P:Lb0/K;

    .line 60
    .line 61
    iput-boolean v0, p0, Lb0/L;->O:Z

    .line 62
    .line 63
    :cond_2
    iput-boolean p1, p0, Lb0/L;->N:Z

    .line 64
    .line 65
    invoke-virtual {p0}, Lb0/L;->c()V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v11, "Playback error"

    .line 6
    .line 7
    const-string v12, "ExoPlayerImplInternal"

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    const/16 v3, 0x3e8

    .line 11
    .line 12
    const/4 v4, 0x4

    .line 13
    const/4 v13, 0x0

    .line 14
    const/4 v14, 0x1

    .line 15
    :try_start_0
    iget v5, v0, Landroid/os/Message;->what:I

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    packed-switch v5, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    :pswitch_0
    return v13

    .line 22
    :pswitch_1
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lb0/n0;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Lb0/L;->i0(Lb0/n0;)V

    .line 27
    .line 28
    .line 29
    goto/16 :goto_10

    .line 30
    .line 31
    :catch_0
    move-exception v0

    .line 32
    goto/16 :goto_5

    .line 33
    .line 34
    :catch_1
    move-exception v0

    .line 35
    goto/16 :goto_6

    .line 36
    .line 37
    :catch_2
    move-exception v0

    .line 38
    goto/16 :goto_7

    .line 39
    .line 40
    :catch_3
    move-exception v0

    .line 41
    goto/16 :goto_8

    .line 42
    .line 43
    :catch_4
    move-exception v0

    .line 44
    goto/16 :goto_9

    .line 45
    .line 46
    :catch_5
    move-exception v0

    .line 47
    goto/16 :goto_c

    .line 48
    .line 49
    :catch_6
    move-exception v0

    .line 50
    goto/16 :goto_d

    .line 51
    .line 52
    :pswitch_2
    iput-boolean v13, v1, Lb0/L;->O:Z

    .line 53
    .line 54
    iget-object v0, v1, Lb0/L;->P:Lb0/K;

    .line 55
    .line 56
    if-eqz v0, :cond_14

    .line 57
    .line 58
    invoke-virtual {v1, v0}, Lb0/L;->W(Lb0/K;)V

    .line 59
    .line 60
    .line 61
    iput-object v6, v1, Lb0/L;->P:Lb0/K;

    .line 62
    .line 63
    goto/16 :goto_10

    .line 64
    .line 65
    :pswitch_3
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-virtual {v1, v0}, Lb0/L;->h0(Z)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_10

    .line 77
    .line 78
    :pswitch_4
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Lx0/s;

    .line 81
    .line 82
    invoke-virtual {v1, v0}, Lb0/L;->n0(Lx0/s;)V

    .line 83
    .line 84
    .line 85
    goto/16 :goto_10

    .line 86
    .line 87
    :pswitch_5
    invoke-virtual {v1}, Lb0/L;->r()V

    .line 88
    .line 89
    .line 90
    goto/16 :goto_10

    .line 91
    .line 92
    :pswitch_6
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 93
    .line 94
    invoke-virtual {v1, v0}, Lb0/L;->q(I)V

    .line 95
    .line 96
    .line 97
    goto/16 :goto_10

    .line 98
    .line 99
    :pswitch_7
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v0, Ljava/lang/Float;

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    invoke-virtual {v1, v0}, Lb0/L;->p0(F)V

    .line 108
    .line 109
    .line 110
    goto/16 :goto_10

    .line 111
    .line 112
    :pswitch_8
    iget-object v5, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v5, LU/d;

    .line 115
    .line 116
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 117
    .line 118
    if-eqz v0, :cond_0

    .line 119
    .line 120
    move v0, v14

    .line 121
    goto :goto_0

    .line 122
    :cond_0
    move v0, v13

    .line 123
    :goto_0
    invoke-virtual {v1, v5, v0}, Lb0/L;->a0(LU/d;Z)V

    .line 124
    .line 125
    .line 126
    goto/16 :goto_10

    .line 127
    .line 128
    :pswitch_9
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v0, Landroid/util/Pair;

    .line 131
    .line 132
    iget-object v5, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 133
    .line 134
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v0, LX/f;

    .line 137
    .line 138
    invoke-virtual {v1, v5, v0}, Lb0/L;->o0(Ljava/lang/Object;LX/f;)V

    .line 139
    .line 140
    .line 141
    goto/16 :goto_10

    .line 142
    .line 143
    :pswitch_a
    invoke-virtual {v1}, Lb0/L;->J()V

    .line 144
    .line 145
    .line 146
    goto/16 :goto_10

    .line 147
    .line 148
    :pswitch_b
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v0, Lb0/n;

    .line 151
    .line 152
    invoke-virtual {v1, v0}, Lb0/L;->f0(Lb0/n;)V

    .line 153
    .line 154
    .line 155
    goto/16 :goto_10

    .line 156
    .line 157
    :pswitch_c
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 158
    .line 159
    iget v6, v0, Landroid/os/Message;->arg2:I

    .line 160
    .line 161
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v0, Ljava/util/List;

    .line 164
    .line 165
    invoke-virtual {v1, v5, v6, v0}, Lb0/L;->x0(IILjava/util/List;)V

    .line 166
    .line 167
    .line 168
    goto/16 :goto_10

    .line 169
    .line 170
    :pswitch_d
    invoke-virtual {v1}, Lb0/L;->N()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1, v14}, Lb0/L;->V(Z)V

    .line 174
    .line 175
    .line 176
    goto/16 :goto_10

    .line 177
    .line 178
    :pswitch_e
    invoke-virtual {v1}, Lb0/L;->f()V

    .line 179
    .line 180
    .line 181
    goto/16 :goto_10

    .line 182
    .line 183
    :pswitch_f
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 184
    .line 185
    if-eqz v0, :cond_1

    .line 186
    .line 187
    move v0, v14

    .line 188
    goto :goto_1

    .line 189
    :cond_1
    move v0, v13

    .line 190
    :goto_1
    invoke-virtual {v1, v0}, Lb0/L;->d0(Z)V

    .line 191
    .line 192
    .line 193
    goto/16 :goto_10

    .line 194
    .line 195
    :pswitch_10
    invoke-virtual {v1}, Lb0/L;->H()V

    .line 196
    .line 197
    .line 198
    goto/16 :goto_10

    .line 199
    .line 200
    :pswitch_11
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v0, Lr0/f0;

    .line 203
    .line 204
    invoke-virtual {v1, v0}, Lb0/L;->l0(Lr0/f0;)V

    .line 205
    .line 206
    .line 207
    goto/16 :goto_10

    .line 208
    .line 209
    :pswitch_12
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 210
    .line 211
    iget v6, v0, Landroid/os/Message;->arg2:I

    .line 212
    .line 213
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 214
    .line 215
    check-cast v0, Lr0/f0;

    .line 216
    .line 217
    invoke-virtual {v1, v5, v6, v0}, Lb0/L;->M(IILr0/f0;)V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_10

    .line 221
    .line 222
    :pswitch_13
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 223
    .line 224
    invoke-static {v0}, LA2/j;->r(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1}, Lb0/L;->I()V

    .line 228
    .line 229
    .line 230
    throw v6

    .line 231
    :pswitch_14
    iget-object v5, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 232
    .line 233
    check-cast v5, Lb0/H;

    .line 234
    .line 235
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 236
    .line 237
    invoke-virtual {v1, v5, v0}, Lb0/L;->b(Lb0/H;I)V

    .line 238
    .line 239
    .line 240
    goto/16 :goto_10

    .line 241
    .line 242
    :pswitch_15
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast v0, Lb0/H;

    .line 245
    .line 246
    invoke-virtual {v1, v0}, Lb0/L;->c0(Lb0/H;)V

    .line 247
    .line 248
    .line 249
    goto/16 :goto_10

    .line 250
    .line 251
    :pswitch_16
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v0, LU/J;

    .line 254
    .line 255
    iget v5, v0, LU/J;->a:F

    .line 256
    .line 257
    invoke-virtual {v1, v0, v5, v14, v13}, Lb0/L;->x(LU/J;FZZ)V

    .line 258
    .line 259
    .line 260
    goto/16 :goto_10

    .line 261
    .line 262
    :pswitch_17
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 263
    .line 264
    check-cast v0, Lb0/i0;

    .line 265
    .line 266
    invoke-virtual {v1, v0}, Lb0/L;->Z(Lb0/i0;)V

    .line 267
    .line 268
    .line 269
    goto/16 :goto_10

    .line 270
    .line 271
    :pswitch_18
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 272
    .line 273
    check-cast v0, Lb0/i0;

    .line 274
    .line 275
    invoke-virtual {v1, v0}, Lb0/L;->Y(Lb0/i0;)V

    .line 276
    .line 277
    .line 278
    goto/16 :goto_10

    .line 279
    .line 280
    :pswitch_19
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 281
    .line 282
    if-eqz v5, :cond_2

    .line 283
    .line 284
    move v5, v14

    .line 285
    goto :goto_2

    .line 286
    :cond_2
    move v5, v13

    .line 287
    :goto_2
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 288
    .line 289
    check-cast v0, LX/f;

    .line 290
    .line 291
    invoke-virtual {v1, v5, v0}, Lb0/L;->b0(ZLX/f;)V

    .line 292
    .line 293
    .line 294
    goto/16 :goto_10

    .line 295
    .line 296
    :pswitch_1a
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 297
    .line 298
    if-eqz v0, :cond_3

    .line 299
    .line 300
    move v0, v14

    .line 301
    goto :goto_3

    .line 302
    :cond_3
    move v0, v13

    .line 303
    :goto_3
    invoke-virtual {v1, v0}, Lb0/L;->k0(Z)V

    .line 304
    .line 305
    .line 306
    goto/16 :goto_10

    .line 307
    .line 308
    :pswitch_1b
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 309
    .line 310
    invoke-virtual {v1, v0}, Lb0/L;->g0(I)V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_10

    .line 314
    .line 315
    :pswitch_1c
    invoke-virtual {v1}, Lb0/L;->N()V

    .line 316
    .line 317
    .line 318
    goto/16 :goto_10

    .line 319
    .line 320
    :pswitch_1d
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 321
    .line 322
    check-cast v0, Lr0/z;

    .line 323
    .line 324
    invoke-virtual {v1, v0}, Lb0/L;->s(Lr0/z;)V

    .line 325
    .line 326
    .line 327
    goto/16 :goto_10

    .line 328
    .line 329
    :pswitch_1e
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v0, Lr0/z;

    .line 332
    .line 333
    invoke-virtual {v1, v0}, Lb0/L;->w(Lr0/z;)V

    .line 334
    .line 335
    .line 336
    goto/16 :goto_10

    .line 337
    .line 338
    :pswitch_1f
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 339
    .line 340
    check-cast v0, LX/f;

    .line 341
    .line 342
    invoke-virtual {v1, v0}, Lb0/L;->K(LX/f;)V

    .line 343
    .line 344
    .line 345
    return v14

    .line 346
    :pswitch_20
    invoke-virtual {v1, v13, v14}, Lb0/L;->t0(ZZ)V

    .line 347
    .line 348
    .line 349
    goto/16 :goto_10

    .line 350
    .line 351
    :pswitch_21
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 352
    .line 353
    check-cast v0, Lb0/o0;

    .line 354
    .line 355
    invoke-virtual {v1, v0}, Lb0/L;->j0(Lb0/o0;)V

    .line 356
    .line 357
    .line 358
    goto/16 :goto_10

    .line 359
    .line 360
    :pswitch_22
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 361
    .line 362
    check-cast v0, LU/J;

    .line 363
    .line 364
    invoke-virtual {v1, v0}, Lb0/L;->e0(LU/J;)V

    .line 365
    .line 366
    .line 367
    goto/16 :goto_10

    .line 368
    .line 369
    :pswitch_23
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 370
    .line 371
    check-cast v0, Lb0/K;

    .line 372
    .line 373
    invoke-virtual {v1, v0}, Lb0/L;->W(Lb0/K;)V

    .line 374
    .line 375
    .line 376
    goto/16 :goto_10

    .line 377
    .line 378
    :pswitch_24
    invoke-virtual {v1}, Lb0/L;->i()V

    .line 379
    .line 380
    .line 381
    goto/16 :goto_10

    .line 382
    .line 383
    :pswitch_25
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 384
    .line 385
    if-eqz v5, :cond_4

    .line 386
    .line 387
    move v5, v14

    .line 388
    goto :goto_4

    .line 389
    :cond_4
    move v5, v13

    .line 390
    :goto_4
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 391
    .line 392
    shr-int/lit8 v6, v0, 0x4

    .line 393
    .line 394
    and-int/lit8 v0, v0, 0xf

    .line 395
    .line 396
    iget-object v7, v1, Lb0/L;->S:Lb0/I;

    .line 397
    .line 398
    invoke-virtual {v7, v14}, Lb0/I;->c(I)V

    .line 399
    .line 400
    .line 401
    iget-object v7, v1, Lb0/L;->J:LV/e;

    .line 402
    .line 403
    iget-object v8, v1, Lb0/L;->R:Lb0/e0;

    .line 404
    .line 405
    iget v8, v8, Lb0/e0;->e:I

    .line 406
    .line 407
    invoke-virtual {v7, v8, v5}, LV/e;->d(IZ)I

    .line 408
    .line 409
    .line 410
    move-result v7

    .line 411
    invoke-virtual {v1, v7, v6, v0, v5}, Lb0/L;->z0(IIIZ)V
    :try_end_0
    .catch Lb0/j; {:try_start_0 .. :try_end_0} :catch_6
    .catch Lg0/c; {:try_start_0 .. :try_end_0} :catch_5
    .catch LU/H; {:try_start_0 .. :try_end_0} :catch_4
    .catch LZ/i; {:try_start_0 .. :try_end_0} :catch_3
    .catch Lr0/b; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 412
    .line 413
    .line 414
    goto/16 :goto_10

    .line 415
    .line 416
    :goto_5
    instance-of v4, v0, Ljava/lang/IllegalStateException;

    .line 417
    .line 418
    if-nez v4, :cond_5

    .line 419
    .line 420
    instance-of v4, v0, Ljava/lang/IllegalArgumentException;

    .line 421
    .line 422
    if-eqz v4, :cond_6

    .line 423
    .line 424
    :cond_5
    const/16 v3, 0x3ec

    .line 425
    .line 426
    :cond_6
    new-instance v4, Lb0/j;

    .line 427
    .line 428
    invoke-direct {v4, v2, v0, v3}, Lb0/j;-><init>(ILjava/lang/Exception;I)V

    .line 429
    .line 430
    .line 431
    invoke-static {v12, v11, v4}, LX/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v1, v14, v13}, Lb0/L;->t0(ZZ)V

    .line 435
    .line 436
    .line 437
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 438
    .line 439
    invoke-virtual {v0, v4}, Lb0/e0;->f(Lb0/j;)Lb0/e0;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    iput-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 444
    .line 445
    goto/16 :goto_10

    .line 446
    .line 447
    :goto_6
    const/16 v2, 0x7d0

    .line 448
    .line 449
    invoke-virtual {v1, v0, v2}, Lb0/L;->t(Ljava/io/IOException;I)V

    .line 450
    .line 451
    .line 452
    goto/16 :goto_10

    .line 453
    .line 454
    :goto_7
    const/16 v2, 0x3ea

    .line 455
    .line 456
    invoke-virtual {v1, v0, v2}, Lb0/L;->t(Ljava/io/IOException;I)V

    .line 457
    .line 458
    .line 459
    goto/16 :goto_10

    .line 460
    .line 461
    :goto_8
    iget v2, v0, LZ/i;->k:I

    .line 462
    .line 463
    invoke-virtual {v1, v0, v2}, Lb0/L;->t(Ljava/io/IOException;I)V

    .line 464
    .line 465
    .line 466
    goto/16 :goto_10

    .line 467
    .line 468
    :goto_9
    iget-boolean v2, v0, LU/H;->k:Z

    .line 469
    .line 470
    iget v5, v0, LU/H;->l:I

    .line 471
    .line 472
    if-ne v5, v14, :cond_8

    .line 473
    .line 474
    if-eqz v2, :cond_7

    .line 475
    .line 476
    const/16 v2, 0xbb9

    .line 477
    .line 478
    :goto_a
    move v3, v2

    .line 479
    goto :goto_b

    .line 480
    :cond_7
    const/16 v2, 0xbbb

    .line 481
    .line 482
    goto :goto_a

    .line 483
    :cond_8
    if-ne v5, v4, :cond_a

    .line 484
    .line 485
    if-eqz v2, :cond_9

    .line 486
    .line 487
    const/16 v2, 0xbba

    .line 488
    .line 489
    goto :goto_a

    .line 490
    :cond_9
    const/16 v2, 0xbbc

    .line 491
    .line 492
    goto :goto_a

    .line 493
    :cond_a
    :goto_b
    invoke-virtual {v1, v0, v3}, Lb0/L;->t(Ljava/io/IOException;I)V

    .line 494
    .line 495
    .line 496
    goto/16 :goto_10

    .line 497
    .line 498
    :goto_c
    iget v2, v0, Lg0/c;->k:I

    .line 499
    .line 500
    invoke-virtual {v1, v0, v2}, Lb0/L;->t(Ljava/io/IOException;I)V

    .line 501
    .line 502
    .line 503
    goto/16 :goto_10

    .line 504
    .line 505
    :goto_d
    iget v3, v0, Lb0/j;->m:I

    .line 506
    .line 507
    iget-object v5, v1, Lb0/L;->B:Lb0/U;

    .line 508
    .line 509
    if-ne v3, v14, :cond_b

    .line 510
    .line 511
    iget-object v3, v5, Lb0/U;->j:Lb0/S;

    .line 512
    .line 513
    if-eqz v3, :cond_b

    .line 514
    .line 515
    iget-object v6, v0, Lb0/j;->r:Lr0/B;

    .line 516
    .line 517
    if-nez v6, :cond_b

    .line 518
    .line 519
    iget-object v3, v3, Lb0/S;->g:Lb0/T;

    .line 520
    .line 521
    iget-object v3, v3, Lb0/T;->a:Lr0/B;

    .line 522
    .line 523
    invoke-virtual {v0, v3}, Lb0/j;->a(Lr0/B;)Lb0/j;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    :cond_b
    iget v3, v0, Lb0/j;->m:I

    .line 528
    .line 529
    iget-object v15, v1, Lb0/L;->r:LX/D;

    .line 530
    .line 531
    if-ne v3, v14, :cond_d

    .line 532
    .line 533
    iget-object v3, v0, Lb0/j;->r:Lr0/B;

    .line 534
    .line 535
    if-eqz v3, :cond_d

    .line 536
    .line 537
    iget v6, v0, Lb0/j;->o:I

    .line 538
    .line 539
    invoke-virtual {v1, v6, v3}, Lb0/L;->A(ILr0/B;)Z

    .line 540
    .line 541
    .line 542
    move-result v3

    .line 543
    if-eqz v3, :cond_d

    .line 544
    .line 545
    iput-boolean v14, v1, Lb0/L;->o0:Z

    .line 546
    .line 547
    invoke-virtual {v1}, Lb0/L;->g()V

    .line 548
    .line 549
    .line 550
    invoke-virtual {v5}, Lb0/U;->g()Lb0/S;

    .line 551
    .line 552
    .line 553
    move-result-object v0

    .line 554
    iget-object v3, v5, Lb0/U;->i:Lb0/S;

    .line 555
    .line 556
    if-eq v3, v0, :cond_c

    .line 557
    .line 558
    :goto_e
    if-eqz v3, :cond_c

    .line 559
    .line 560
    iget-object v6, v3, Lb0/S;->m:Lb0/S;

    .line 561
    .line 562
    if-eq v6, v0, :cond_c

    .line 563
    .line 564
    move-object v3, v6

    .line 565
    goto :goto_e

    .line 566
    :cond_c
    invoke-virtual {v5, v3}, Lb0/U;->n(Lb0/S;)I

    .line 567
    .line 568
    .line 569
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 570
    .line 571
    iget v0, v0, Lb0/e0;->e:I

    .line 572
    .line 573
    if-eq v0, v4, :cond_14

    .line 574
    .line 575
    invoke-virtual {v1}, Lb0/L;->C()V

    .line 576
    .line 577
    .line 578
    invoke-virtual {v15, v2}, LX/D;->e(I)Z

    .line 579
    .line 580
    .line 581
    goto/16 :goto_10

    .line 582
    .line 583
    :cond_d
    iget-object v2, v1, Lb0/L;->k0:Lb0/j;

    .line 584
    .line 585
    if-eqz v2, :cond_e

    .line 586
    .line 587
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 588
    .line 589
    .line 590
    iget-object v0, v1, Lb0/L;->k0:Lb0/j;

    .line 591
    .line 592
    :cond_e
    iget v2, v0, Lb0/j;->m:I

    .line 593
    .line 594
    if-ne v2, v14, :cond_10

    .line 595
    .line 596
    iget-object v2, v5, Lb0/U;->i:Lb0/S;

    .line 597
    .line 598
    iget-object v3, v5, Lb0/U;->j:Lb0/S;

    .line 599
    .line 600
    if-eq v2, v3, :cond_10

    .line 601
    .line 602
    :goto_f
    iget-object v2, v5, Lb0/U;->i:Lb0/S;

    .line 603
    .line 604
    iget-object v3, v5, Lb0/U;->j:Lb0/S;

    .line 605
    .line 606
    if-eq v2, v3, :cond_f

    .line 607
    .line 608
    invoke-virtual {v5}, Lb0/U;->a()Lb0/S;

    .line 609
    .line 610
    .line 611
    goto :goto_f

    .line 612
    :cond_f
    invoke-static {v2}, La/a;->p(Lb0/S;)V

    .line 613
    .line 614
    .line 615
    invoke-virtual {v1}, Lb0/L;->E()V

    .line 616
    .line 617
    .line 618
    iget-object v2, v2, Lb0/S;->g:Lb0/T;

    .line 619
    .line 620
    iget-object v3, v2, Lb0/T;->a:Lr0/B;

    .line 621
    .line 622
    move-object v5, v3

    .line 623
    iget-wide v3, v2, Lb0/T;->b:J

    .line 624
    .line 625
    iget-wide v6, v2, Lb0/T;->c:J

    .line 626
    .line 627
    const/4 v9, 0x1

    .line 628
    const/4 v10, 0x0

    .line 629
    move-object v2, v5

    .line 630
    move-wide v5, v6

    .line 631
    move-wide v7, v3

    .line 632
    invoke-virtual/range {v1 .. v10}, Lb0/L;->y(Lr0/B;JJJZI)Lb0/e0;

    .line 633
    .line 634
    .line 635
    move-result-object v2

    .line 636
    iput-object v2, v1, Lb0/L;->R:Lb0/e0;

    .line 637
    .line 638
    :cond_10
    iget-boolean v2, v0, Lb0/j;->s:Z

    .line 639
    .line 640
    if-eqz v2, :cond_13

    .line 641
    .line 642
    iget-object v2, v1, Lb0/L;->k0:Lb0/j;

    .line 643
    .line 644
    if-eqz v2, :cond_11

    .line 645
    .line 646
    iget v2, v0, LU/I;->k:I

    .line 647
    .line 648
    const/16 v3, 0x138c

    .line 649
    .line 650
    if-eq v2, v3, :cond_11

    .line 651
    .line 652
    const/16 v3, 0x138b

    .line 653
    .line 654
    if-ne v2, v3, :cond_13

    .line 655
    .line 656
    :cond_11
    const-string v2, "Recoverable renderer error"

    .line 657
    .line 658
    invoke-static {v12, v2, v0}, LX/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 659
    .line 660
    .line 661
    iget-object v2, v1, Lb0/L;->k0:Lb0/j;

    .line 662
    .line 663
    if-nez v2, :cond_12

    .line 664
    .line 665
    iput-object v0, v1, Lb0/L;->k0:Lb0/j;

    .line 666
    .line 667
    :cond_12
    const/16 v2, 0x19

    .line 668
    .line 669
    invoke-virtual {v15, v2, v0}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    iget-object v2, v15, LX/D;->a:Landroid/os/Handler;

    .line 674
    .line 675
    iget-object v3, v0, LX/C;->a:Landroid/os/Message;

    .line 676
    .line 677
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 678
    .line 679
    .line 680
    invoke-virtual {v2, v3}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 681
    .line 682
    .line 683
    invoke-virtual {v0}, LX/C;->a()V

    .line 684
    .line 685
    .line 686
    goto :goto_10

    .line 687
    :cond_13
    invoke-static {v12, v11, v0}, LX/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 688
    .line 689
    .line 690
    invoke-virtual {v1, v14, v13}, Lb0/L;->t0(ZZ)V

    .line 691
    .line 692
    .line 693
    iget-object v2, v1, Lb0/L;->R:Lb0/e0;

    .line 694
    .line 695
    invoke-virtual {v2, v0}, Lb0/e0;->f(Lb0/j;)Lb0/e0;

    .line 696
    .line 697
    .line 698
    move-result-object v0

    .line 699
    iput-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 700
    .line 701
    :cond_14
    :goto_10
    invoke-virtual {v1}, Lb0/L;->E()V

    .line 702
    .line 703
    .line 704
    return v14

    .line 705
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final i()V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lb0/L;->z:LX/B;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    iget-object v0, v1, Lb0/L;->r:LX/D;

    .line 13
    .line 14
    const/4 v4, 0x2

    .line 15
    invoke-virtual {v0, v4}, LX/D;->d(I)V

    .line 16
    .line 17
    .line 18
    iget-boolean v0, v1, Lb0/L;->K:Z

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1}, Lb0/L;->y0()V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 26
    .line 27
    iget v0, v0, Lb0/e0;->e:I

    .line 28
    .line 29
    const/4 v5, 0x1

    .line 30
    if-eq v0, v5, :cond_3f

    .line 31
    .line 32
    const/4 v6, 0x4

    .line 33
    if-ne v0, v6, :cond_1

    .line 34
    .line 35
    goto/16 :goto_1f

    .line 36
    .line 37
    :cond_1
    iget-boolean v0, v1, Lb0/L;->K:Z

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {v1}, Lb0/L;->y0()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object v0, v1, Lb0/L;->B:Lb0/U;

    .line 45
    .line 46
    iget-object v0, v0, Lb0/U;->i:Lb0/S;

    .line 47
    .line 48
    if-nez v0, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1, v2, v3}, Lb0/L;->U(J)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_3
    const-string v7, "doSomeWork"

    .line 55
    .line 56
    invoke-static {v7}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Lb0/L;->A0()V

    .line 60
    .line 61
    .line 62
    iget-boolean v7, v0, Lb0/S;->e:Z

    .line 63
    .line 64
    const/4 v8, 0x0

    .line 65
    if-eqz v7, :cond_e

    .line 66
    .line 67
    iget-object v7, v1, Lb0/L;->z:LX/B;

    .line 68
    .line 69
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 73
    .line 74
    .line 75
    move-result-wide v9

    .line 76
    invoke-static {v9, v10}, LX/G;->M(J)J

    .line 77
    .line 78
    .line 79
    move-result-wide v9

    .line 80
    iput-wide v9, v1, Lb0/L;->h0:J

    .line 81
    .line 82
    iget-object v7, v0, Lb0/S;->a:Ljava/lang/Object;

    .line 83
    .line 84
    iget-object v9, v1, Lb0/L;->R:Lb0/e0;

    .line 85
    .line 86
    iget-wide v9, v9, Lb0/e0;->s:J

    .line 87
    .line 88
    iget-wide v11, v1, Lb0/L;->w:J

    .line 89
    .line 90
    sub-long/2addr v9, v11

    .line 91
    invoke-interface {v7, v9, v10}, Lr0/z;->v(J)V

    .line 92
    .line 93
    .line 94
    move v9, v5

    .line 95
    move v10, v9

    .line 96
    move v7, v8

    .line 97
    :goto_0
    iget-object v11, v1, Lb0/L;->k:[Lb0/m0;

    .line 98
    .line 99
    array-length v12, v11

    .line 100
    if-ge v7, v12, :cond_f

    .line 101
    .line 102
    aget-object v11, v11, v7

    .line 103
    .line 104
    invoke-virtual {v11}, Lb0/m0;->c()I

    .line 105
    .line 106
    .line 107
    move-result v12

    .line 108
    if-nez v12, :cond_4

    .line 109
    .line 110
    invoke-virtual {v1, v7, v8}, Lb0/L;->G(IZ)V

    .line 111
    .line 112
    .line 113
    goto/16 :goto_6

    .line 114
    .line 115
    :cond_4
    iget-wide v12, v1, Lb0/L;->g0:J

    .line 116
    .line 117
    iget-wide v14, v1, Lb0/L;->h0:J

    .line 118
    .line 119
    iget-object v5, v11, Lb0/m0;->c:Lb0/a;

    .line 120
    .line 121
    iget-object v4, v11, Lb0/m0;->a:Lb0/a;

    .line 122
    .line 123
    invoke-static {v4}, Lb0/m0;->h(Lb0/a;)Z

    .line 124
    .line 125
    .line 126
    move-result v16

    .line 127
    if-eqz v16, :cond_5

    .line 128
    .line 129
    invoke-virtual {v4, v12, v13, v14, v15}, Lb0/a;->z(JJ)V

    .line 130
    .line 131
    .line 132
    :cond_5
    if-eqz v5, :cond_6

    .line 133
    .line 134
    iget v4, v5, Lb0/a;->r:I

    .line 135
    .line 136
    if-eqz v4, :cond_6

    .line 137
    .line 138
    invoke-virtual {v5, v12, v13, v14, v15}, Lb0/a;->z(JJ)V

    .line 139
    .line 140
    .line 141
    :cond_6
    if-eqz v9, :cond_9

    .line 142
    .line 143
    iget-object v4, v11, Lb0/m0;->c:Lb0/a;

    .line 144
    .line 145
    iget-object v5, v11, Lb0/m0;->a:Lb0/a;

    .line 146
    .line 147
    invoke-static {v5}, Lb0/m0;->h(Lb0/a;)Z

    .line 148
    .line 149
    .line 150
    move-result v9

    .line 151
    if-eqz v9, :cond_7

    .line 152
    .line 153
    invoke-virtual {v5}, Lb0/a;->m()Z

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    goto :goto_1

    .line 158
    :cond_7
    const/4 v5, 0x1

    .line 159
    :goto_1
    if-eqz v4, :cond_8

    .line 160
    .line 161
    iget v9, v4, Lb0/a;->r:I

    .line 162
    .line 163
    if-eqz v9, :cond_8

    .line 164
    .line 165
    invoke-virtual {v4}, Lb0/a;->m()Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    and-int/2addr v5, v4

    .line 170
    :cond_8
    if-eqz v5, :cond_9

    .line 171
    .line 172
    const/4 v9, 0x1

    .line 173
    goto :goto_2

    .line 174
    :cond_9
    move v9, v8

    .line 175
    :goto_2
    invoke-virtual {v11, v0}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    if-eqz v4, :cond_b

    .line 180
    .line 181
    invoke-virtual {v4}, Lb0/a;->l()Z

    .line 182
    .line 183
    .line 184
    move-result v5

    .line 185
    if-nez v5, :cond_b

    .line 186
    .line 187
    invoke-virtual {v4}, Lb0/a;->o()Z

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    if-nez v5, :cond_b

    .line 192
    .line 193
    invoke-virtual {v4}, Lb0/a;->m()Z

    .line 194
    .line 195
    .line 196
    move-result v4

    .line 197
    if-eqz v4, :cond_a

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_a
    move v4, v8

    .line 201
    goto :goto_4

    .line 202
    :cond_b
    :goto_3
    const/4 v4, 0x1

    .line 203
    :goto_4
    invoke-virtual {v1, v7, v4}, Lb0/L;->G(IZ)V

    .line 204
    .line 205
    .line 206
    if-eqz v10, :cond_c

    .line 207
    .line 208
    if-eqz v4, :cond_c

    .line 209
    .line 210
    const/4 v10, 0x1

    .line 211
    goto :goto_5

    .line 212
    :cond_c
    move v10, v8

    .line 213
    :goto_5
    if-nez v4, :cond_d

    .line 214
    .line 215
    invoke-virtual {v1, v7}, Lb0/L;->F(I)V

    .line 216
    .line 217
    .line 218
    :cond_d
    :goto_6
    add-int/lit8 v7, v7, 0x1

    .line 219
    .line 220
    const/4 v4, 0x2

    .line 221
    const/4 v5, 0x1

    .line 222
    goto :goto_0

    .line 223
    :cond_e
    iget-object v4, v0, Lb0/S;->a:Ljava/lang/Object;

    .line 224
    .line 225
    invoke-interface {v4}, Lr0/z;->r()V

    .line 226
    .line 227
    .line 228
    const/4 v9, 0x1

    .line 229
    const/4 v10, 0x1

    .line 230
    :cond_f
    iget-object v4, v0, Lb0/S;->g:Lb0/T;

    .line 231
    .line 232
    iget-wide v4, v4, Lb0/T;->e:J

    .line 233
    .line 234
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    if-eqz v9, :cond_11

    .line 240
    .line 241
    iget-boolean v7, v0, Lb0/S;->e:Z

    .line 242
    .line 243
    if-eqz v7, :cond_11

    .line 244
    .line 245
    cmp-long v7, v4, v11

    .line 246
    .line 247
    if-eqz v7, :cond_10

    .line 248
    .line 249
    iget-object v7, v1, Lb0/L;->R:Lb0/e0;

    .line 250
    .line 251
    iget-wide v13, v7, Lb0/e0;->s:J

    .line 252
    .line 253
    cmp-long v4, v4, v13

    .line 254
    .line 255
    if-gtz v4, :cond_11

    .line 256
    .line 257
    :cond_10
    const/4 v4, 0x1

    .line 258
    goto :goto_7

    .line 259
    :cond_11
    move v4, v8

    .line 260
    :goto_7
    if-eqz v4, :cond_12

    .line 261
    .line 262
    iget-boolean v5, v1, Lb0/L;->V:Z

    .line 263
    .line 264
    if-eqz v5, :cond_12

    .line 265
    .line 266
    iput-boolean v8, v1, Lb0/L;->V:Z

    .line 267
    .line 268
    iget-object v5, v1, Lb0/L;->R:Lb0/e0;

    .line 269
    .line 270
    iget v5, v5, Lb0/e0;->n:I

    .line 271
    .line 272
    iget-object v7, v1, Lb0/L;->S:Lb0/I;

    .line 273
    .line 274
    invoke-virtual {v7, v8}, Lb0/I;->c(I)V

    .line 275
    .line 276
    .line 277
    iget-object v7, v1, Lb0/L;->J:LV/e;

    .line 278
    .line 279
    iget-object v9, v1, Lb0/L;->R:Lb0/e0;

    .line 280
    .line 281
    iget v9, v9, Lb0/e0;->e:I

    .line 282
    .line 283
    invoke-virtual {v7, v9, v8}, LV/e;->d(IZ)I

    .line 284
    .line 285
    .line 286
    move-result v7

    .line 287
    const/4 v9, 0x5

    .line 288
    invoke-virtual {v1, v7, v5, v9, v8}, Lb0/L;->z0(IIIZ)V

    .line 289
    .line 290
    .line 291
    :cond_12
    if-eqz v4, :cond_14

    .line 292
    .line 293
    iget-object v4, v0, Lb0/S;->g:Lb0/T;

    .line 294
    .line 295
    iget-boolean v4, v4, Lb0/T;->j:Z

    .line 296
    .line 297
    if-eqz v4, :cond_14

    .line 298
    .line 299
    invoke-virtual {v1, v6}, Lb0/L;->m0(I)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v1}, Lb0/L;->u0()V

    .line 303
    .line 304
    .line 305
    :cond_13
    const/4 v5, 0x1

    .line 306
    goto/16 :goto_17

    .line 307
    .line 308
    :cond_14
    iget-object v4, v1, Lb0/L;->R:Lb0/e0;

    .line 309
    .line 310
    iget v7, v4, Lb0/e0;->e:I

    .line 311
    .line 312
    const/4 v9, 0x2

    .line 313
    if-ne v7, v9, :cond_28

    .line 314
    .line 315
    iget-object v7, v1, Lb0/L;->B:Lb0/U;

    .line 316
    .line 317
    iget v9, v1, Lb0/L;->e0:I

    .line 318
    .line 319
    if-nez v9, :cond_15

    .line 320
    .line 321
    invoke-virtual {v1}, Lb0/L;->B()Z

    .line 322
    .line 323
    .line 324
    move-result v4

    .line 325
    :goto_8
    move-wide/from16 v17, v11

    .line 326
    .line 327
    goto/16 :goto_11

    .line 328
    .line 329
    :cond_15
    if-nez v10, :cond_16

    .line 330
    .line 331
    move v4, v8

    .line 332
    goto :goto_8

    .line 333
    :cond_16
    iget-boolean v9, v4, Lb0/e0;->g:Z

    .line 334
    .line 335
    if-nez v9, :cond_19

    .line 336
    .line 337
    :cond_17
    :goto_9
    move-wide/from16 v17, v11

    .line 338
    .line 339
    :cond_18
    :goto_a
    const/4 v4, 0x1

    .line 340
    goto/16 :goto_11

    .line 341
    .line 342
    :cond_19
    iget-object v9, v7, Lb0/U;->i:Lb0/S;

    .line 343
    .line 344
    iget-object v4, v4, Lb0/e0;->a:LU/T;

    .line 345
    .line 346
    iget-object v13, v9, Lb0/S;->g:Lb0/T;

    .line 347
    .line 348
    iget-object v13, v13, Lb0/T;->a:Lr0/B;

    .line 349
    .line 350
    invoke-virtual {v1, v4, v13}, Lb0/L;->r0(LU/T;Lr0/B;)Z

    .line 351
    .line 352
    .line 353
    move-result v4

    .line 354
    if-eqz v4, :cond_1a

    .line 355
    .line 356
    iget-object v4, v1, Lb0/L;->D:Lb0/e;

    .line 357
    .line 358
    iget-wide v13, v4, Lb0/e;->h:J

    .line 359
    .line 360
    goto :goto_b

    .line 361
    :cond_1a
    move-wide v13, v11

    .line 362
    :goto_b
    iget-object v4, v7, Lb0/U;->l:Lb0/S;

    .line 363
    .line 364
    invoke-virtual {v4}, Lb0/S;->g()Z

    .line 365
    .line 366
    .line 367
    move-result v7

    .line 368
    if-eqz v7, :cond_1b

    .line 369
    .line 370
    iget-object v7, v4, Lb0/S;->g:Lb0/T;

    .line 371
    .line 372
    iget-boolean v7, v7, Lb0/T;->j:Z

    .line 373
    .line 374
    if-eqz v7, :cond_1b

    .line 375
    .line 376
    const/4 v7, 0x1

    .line 377
    goto :goto_c

    .line 378
    :cond_1b
    move v7, v8

    .line 379
    :goto_c
    iget-object v15, v4, Lb0/S;->g:Lb0/T;

    .line 380
    .line 381
    iget-object v15, v15, Lb0/T;->a:Lr0/B;

    .line 382
    .line 383
    invoke-virtual {v15}, Lr0/B;->b()Z

    .line 384
    .line 385
    .line 386
    move-result v15

    .line 387
    if-eqz v15, :cond_1c

    .line 388
    .line 389
    iget-boolean v15, v4, Lb0/S;->e:Z

    .line 390
    .line 391
    if-nez v15, :cond_1c

    .line 392
    .line 393
    const/4 v15, 0x1

    .line 394
    goto :goto_d

    .line 395
    :cond_1c
    move v15, v8

    .line 396
    :goto_d
    if-nez v7, :cond_17

    .line 397
    .line 398
    if-eqz v15, :cond_1d

    .line 399
    .line 400
    goto :goto_9

    .line 401
    :cond_1d
    invoke-virtual {v4}, Lb0/S;->d()J

    .line 402
    .line 403
    .line 404
    move-result-wide v6

    .line 405
    invoke-virtual {v1, v6, v7}, Lb0/L;->o(J)J

    .line 406
    .line 407
    .line 408
    move-result-wide v6

    .line 409
    iget-object v4, v1, Lb0/L;->p:Lb0/N;

    .line 410
    .line 411
    iget-object v15, v1, Lb0/L;->F:Lc0/m;

    .line 412
    .line 413
    move-wide/from16 v17, v11

    .line 414
    .line 415
    iget-object v11, v1, Lb0/L;->R:Lb0/e0;

    .line 416
    .line 417
    iget-object v11, v11, Lb0/e0;->a:LU/T;

    .line 418
    .line 419
    iget-object v9, v9, Lb0/S;->g:Lb0/T;

    .line 420
    .line 421
    iget-object v9, v9, Lb0/T;->a:Lr0/B;

    .line 422
    .line 423
    iget-object v12, v1, Lb0/L;->x:LX2/h;

    .line 424
    .line 425
    invoke-virtual {v12}, LX2/h;->d()LU/J;

    .line 426
    .line 427
    .line 428
    move-result-object v12

    .line 429
    iget v12, v12, LU/J;->a:F

    .line 430
    .line 431
    iget-object v8, v1, Lb0/L;->R:Lb0/e0;

    .line 432
    .line 433
    iget-boolean v8, v8, Lb0/e0;->l:Z

    .line 434
    .line 435
    iget-boolean v8, v1, Lb0/L;->W:Z

    .line 436
    .line 437
    check-cast v4, Lb0/g;

    .line 438
    .line 439
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 440
    .line 441
    .line 442
    iget-object v9, v9, Lr0/B;->a:Ljava/lang/Object;

    .line 443
    .line 444
    iget-object v5, v4, Lb0/g;->b:LU/Q;

    .line 445
    .line 446
    invoke-virtual {v11, v9, v5}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 447
    .line 448
    .line 449
    move-result-object v5

    .line 450
    iget v5, v5, LU/Q;->c:I

    .line 451
    .line 452
    iget-object v9, v4, Lb0/g;->a:LU/S;

    .line 453
    .line 454
    move-wide/from16 v19, v13

    .line 455
    .line 456
    const-wide/16 v13, 0x0

    .line 457
    .line 458
    invoke-virtual {v11, v5, v9, v13, v14}, LU/T;->m(ILU/S;J)LU/S;

    .line 459
    .line 460
    .line 461
    move-result-object v5

    .line 462
    iget-object v5, v5, LU/S;->c:LU/A;

    .line 463
    .line 464
    iget-object v5, v5, LU/A;->b:LU/x;

    .line 465
    .line 466
    if-nez v5, :cond_1f

    .line 467
    .line 468
    :cond_1e
    const/4 v5, 0x0

    .line 469
    goto :goto_e

    .line 470
    :cond_1f
    iget-object v5, v5, LU/x;->a:Landroid/net/Uri;

    .line 471
    .line 472
    invoke-virtual {v5}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v5

    .line 476
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 477
    .line 478
    .line 479
    move-result v9

    .line 480
    if-nez v9, :cond_20

    .line 481
    .line 482
    sget-object v9, Lb0/g;->r:Lv2/a0;

    .line 483
    .line 484
    invoke-virtual {v9, v5}, Lv2/I;->contains(Ljava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    move-result v5

    .line 488
    if-eqz v5, :cond_1e

    .line 489
    .line 490
    :cond_20
    const/4 v5, 0x1

    .line 491
    :goto_e
    invoke-static {v6, v7, v12}, LX/G;->C(JF)J

    .line 492
    .line 493
    .line 494
    move-result-wide v6

    .line 495
    if-eqz v8, :cond_22

    .line 496
    .line 497
    if-eqz v5, :cond_21

    .line 498
    .line 499
    iget-wide v8, v4, Lb0/g;->k:J

    .line 500
    .line 501
    goto :goto_f

    .line 502
    :cond_21
    iget-wide v8, v4, Lb0/g;->j:J

    .line 503
    .line 504
    goto :goto_f

    .line 505
    :cond_22
    if-eqz v5, :cond_23

    .line 506
    .line 507
    iget-wide v8, v4, Lb0/g;->i:J

    .line 508
    .line 509
    goto :goto_f

    .line 510
    :cond_23
    iget-wide v8, v4, Lb0/g;->h:J

    .line 511
    .line 512
    :goto_f
    cmp-long v11, v19, v17

    .line 513
    .line 514
    if-eqz v11, :cond_24

    .line 515
    .line 516
    const-wide/16 v11, 0x2

    .line 517
    .line 518
    div-long v11, v19, v11

    .line 519
    .line 520
    invoke-static {v11, v12, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 521
    .line 522
    .line 523
    move-result-wide v8

    .line 524
    :cond_24
    cmp-long v11, v8, v13

    .line 525
    .line 526
    if-lez v11, :cond_18

    .line 527
    .line 528
    cmp-long v6, v6, v8

    .line 529
    .line 530
    if-gez v6, :cond_18

    .line 531
    .line 532
    if-eqz v5, :cond_25

    .line 533
    .line 534
    iget-boolean v5, v4, Lb0/g;->m:Z

    .line 535
    .line 536
    goto :goto_10

    .line 537
    :cond_25
    const/4 v5, 0x0

    .line 538
    :goto_10
    if-nez v5, :cond_26

    .line 539
    .line 540
    iget-object v5, v4, Lb0/g;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 541
    .line 542
    invoke-virtual {v5, v15}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 543
    .line 544
    .line 545
    move-result-object v5

    .line 546
    check-cast v5, Lb0/f;

    .line 547
    .line 548
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 549
    .line 550
    .line 551
    monitor-enter v5

    .line 552
    :try_start_0
    iget v6, v5, Lb0/f;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 553
    .line 554
    monitor-exit v5

    .line 555
    iget-object v5, v4, Lb0/g;->c:Lv0/e;

    .line 556
    .line 557
    iget v5, v5, Lv0/e;->b:I

    .line 558
    .line 559
    mul-int/2addr v6, v5

    .line 560
    iget-object v4, v4, Lb0/g;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 561
    .line 562
    invoke-virtual {v4, v15}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v4

    .line 566
    check-cast v4, Lb0/f;

    .line 567
    .line 568
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 569
    .line 570
    .line 571
    iget v4, v4, Lb0/f;->c:I

    .line 572
    .line 573
    if-lt v6, v4, :cond_26

    .line 574
    .line 575
    goto/16 :goto_a

    .line 576
    .line 577
    :catchall_0
    move-exception v0

    .line 578
    :try_start_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 579
    throw v0

    .line 580
    :cond_26
    const/4 v4, 0x0

    .line 581
    :goto_11
    if-eqz v4, :cond_27

    .line 582
    .line 583
    const/4 v4, 0x3

    .line 584
    invoke-virtual {v1, v4}, Lb0/L;->m0(I)V

    .line 585
    .line 586
    .line 587
    const/4 v4, 0x0

    .line 588
    iput-object v4, v1, Lb0/L;->k0:Lb0/j;

    .line 589
    .line 590
    invoke-virtual {v1}, Lb0/L;->q0()Z

    .line 591
    .line 592
    .line 593
    move-result v4

    .line 594
    if-eqz v4, :cond_13

    .line 595
    .line 596
    const/4 v4, 0x0

    .line 597
    invoke-virtual {v1, v4, v4}, Lb0/L;->C0(ZZ)V

    .line 598
    .line 599
    .line 600
    iget-object v4, v1, Lb0/L;->x:LX2/h;

    .line 601
    .line 602
    const/4 v5, 0x1

    .line 603
    iput-boolean v5, v4, LX2/h;->l:Z

    .line 604
    .line 605
    iget-object v4, v4, LX2/h;->m:Ljava/lang/Object;

    .line 606
    .line 607
    check-cast v4, Lb0/p0;

    .line 608
    .line 609
    invoke-virtual {v4}, Lb0/p0;->f()V

    .line 610
    .line 611
    .line 612
    invoke-virtual {v1}, Lb0/L;->s0()V

    .line 613
    .line 614
    .line 615
    goto/16 :goto_17

    .line 616
    .line 617
    :cond_27
    :goto_12
    const/4 v5, 0x1

    .line 618
    goto :goto_13

    .line 619
    :cond_28
    move-wide/from16 v17, v11

    .line 620
    .line 621
    goto :goto_12

    .line 622
    :goto_13
    iget-object v4, v1, Lb0/L;->R:Lb0/e0;

    .line 623
    .line 624
    iget v4, v4, Lb0/e0;->e:I

    .line 625
    .line 626
    const/4 v6, 0x3

    .line 627
    if-ne v4, v6, :cond_31

    .line 628
    .line 629
    iget v4, v1, Lb0/L;->e0:I

    .line 630
    .line 631
    if-nez v4, :cond_29

    .line 632
    .line 633
    invoke-virtual {v1}, Lb0/L;->B()Z

    .line 634
    .line 635
    .line 636
    move-result v4

    .line 637
    if-eqz v4, :cond_2a

    .line 638
    .line 639
    goto :goto_17

    .line 640
    :cond_29
    if-nez v10, :cond_31

    .line 641
    .line 642
    :cond_2a
    invoke-virtual {v1}, Lb0/L;->q0()Z

    .line 643
    .line 644
    .line 645
    move-result v4

    .line 646
    const/4 v6, 0x0

    .line 647
    invoke-virtual {v1, v4, v6}, Lb0/L;->C0(ZZ)V

    .line 648
    .line 649
    .line 650
    const/4 v9, 0x2

    .line 651
    invoke-virtual {v1, v9}, Lb0/L;->m0(I)V

    .line 652
    .line 653
    .line 654
    iget-boolean v4, v1, Lb0/L;->W:Z

    .line 655
    .line 656
    if-eqz v4, :cond_30

    .line 657
    .line 658
    iget-object v4, v1, Lb0/L;->B:Lb0/U;

    .line 659
    .line 660
    iget-object v4, v4, Lb0/U;->i:Lb0/S;

    .line 661
    .line 662
    :goto_14
    if-eqz v4, :cond_2d

    .line 663
    .line 664
    iget-object v6, v4, Lb0/S;->o:Lu0/v;

    .line 665
    .line 666
    iget-object v6, v6, Lu0/v;->c:[Lu0/r;

    .line 667
    .line 668
    array-length v7, v6

    .line 669
    const/4 v8, 0x0

    .line 670
    :goto_15
    if-ge v8, v7, :cond_2c

    .line 671
    .line 672
    aget-object v9, v6, v8

    .line 673
    .line 674
    if-eqz v9, :cond_2b

    .line 675
    .line 676
    invoke-interface {v9}, Lu0/r;->s()V

    .line 677
    .line 678
    .line 679
    :cond_2b
    add-int/lit8 v8, v8, 0x1

    .line 680
    .line 681
    goto :goto_15

    .line 682
    :cond_2c
    iget-object v4, v4, Lb0/S;->m:Lb0/S;

    .line 683
    .line 684
    goto :goto_14

    .line 685
    :cond_2d
    iget-object v4, v1, Lb0/L;->D:Lb0/e;

    .line 686
    .line 687
    iget-wide v6, v4, Lb0/e;->h:J

    .line 688
    .line 689
    cmp-long v8, v6, v17

    .line 690
    .line 691
    if-nez v8, :cond_2e

    .line 692
    .line 693
    goto :goto_16

    .line 694
    :cond_2e
    iget-wide v8, v4, Lb0/e;->b:J

    .line 695
    .line 696
    add-long/2addr v6, v8

    .line 697
    iput-wide v6, v4, Lb0/e;->h:J

    .line 698
    .line 699
    iget-wide v8, v4, Lb0/e;->g:J

    .line 700
    .line 701
    cmp-long v10, v8, v17

    .line 702
    .line 703
    if-eqz v10, :cond_2f

    .line 704
    .line 705
    cmp-long v6, v6, v8

    .line 706
    .line 707
    if-lez v6, :cond_2f

    .line 708
    .line 709
    iput-wide v8, v4, Lb0/e;->h:J

    .line 710
    .line 711
    :cond_2f
    move-wide/from16 v6, v17

    .line 712
    .line 713
    iput-wide v6, v4, Lb0/e;->l:J

    .line 714
    .line 715
    :cond_30
    :goto_16
    invoke-virtual {v1}, Lb0/L;->u0()V

    .line 716
    .line 717
    .line 718
    :cond_31
    :goto_17
    iget-object v4, v1, Lb0/L;->R:Lb0/e0;

    .line 719
    .line 720
    iget v4, v4, Lb0/e0;->e:I

    .line 721
    .line 722
    const/4 v9, 0x2

    .line 723
    if-ne v4, v9, :cond_35

    .line 724
    .line 725
    const/4 v4, 0x0

    .line 726
    :goto_18
    iget-object v6, v1, Lb0/L;->k:[Lb0/m0;

    .line 727
    .line 728
    array-length v7, v6

    .line 729
    if-ge v4, v7, :cond_34

    .line 730
    .line 731
    aget-object v6, v6, v4

    .line 732
    .line 733
    invoke-virtual {v6, v0}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 734
    .line 735
    .line 736
    move-result-object v6

    .line 737
    if-eqz v6, :cond_32

    .line 738
    .line 739
    move v6, v5

    .line 740
    goto :goto_19

    .line 741
    :cond_32
    const/4 v6, 0x0

    .line 742
    :goto_19
    if-eqz v6, :cond_33

    .line 743
    .line 744
    invoke-virtual {v1, v4}, Lb0/L;->F(I)V

    .line 745
    .line 746
    .line 747
    :cond_33
    add-int/lit8 v4, v4, 0x1

    .line 748
    .line 749
    goto :goto_18

    .line 750
    :cond_34
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 751
    .line 752
    iget-boolean v4, v0, Lb0/e0;->g:Z

    .line 753
    .line 754
    if-nez v4, :cond_35

    .line 755
    .line 756
    iget-wide v6, v0, Lb0/e0;->r:J

    .line 757
    .line 758
    const-wide/32 v8, 0x7a120

    .line 759
    .line 760
    .line 761
    cmp-long v0, v6, v8

    .line 762
    .line 763
    if-gez v0, :cond_35

    .line 764
    .line 765
    iget-object v0, v1, Lb0/L;->B:Lb0/U;

    .line 766
    .line 767
    iget-object v0, v0, Lb0/U;->l:Lb0/S;

    .line 768
    .line 769
    invoke-static {v0}, Lb0/L;->z(Lb0/S;)Z

    .line 770
    .line 771
    .line 772
    move-result v0

    .line 773
    if-eqz v0, :cond_35

    .line 774
    .line 775
    invoke-virtual {v1}, Lb0/L;->q0()Z

    .line 776
    .line 777
    .line 778
    move-result v0

    .line 779
    if-eqz v0, :cond_35

    .line 780
    .line 781
    move v0, v5

    .line 782
    goto :goto_1a

    .line 783
    :cond_35
    const/4 v0, 0x0

    .line 784
    :goto_1a
    if-nez v0, :cond_36

    .line 785
    .line 786
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    iput-wide v6, v1, Lb0/L;->l0:J

    .line 792
    .line 793
    goto :goto_1b

    .line 794
    :cond_36
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    iget-wide v8, v1, Lb0/L;->l0:J

    .line 800
    .line 801
    cmp-long v0, v8, v6

    .line 802
    .line 803
    if-nez v0, :cond_37

    .line 804
    .line 805
    iget-object v0, v1, Lb0/L;->z:LX/B;

    .line 806
    .line 807
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 808
    .line 809
    .line 810
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 811
    .line 812
    .line 813
    move-result-wide v6

    .line 814
    iput-wide v6, v1, Lb0/L;->l0:J

    .line 815
    .line 816
    goto :goto_1b

    .line 817
    :cond_37
    iget-object v0, v1, Lb0/L;->z:LX/B;

    .line 818
    .line 819
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 820
    .line 821
    .line 822
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 823
    .line 824
    .line 825
    move-result-wide v6

    .line 826
    iget-wide v8, v1, Lb0/L;->l0:J

    .line 827
    .line 828
    sub-long/2addr v6, v8

    .line 829
    const-wide/16 v8, 0xfa0

    .line 830
    .line 831
    cmp-long v0, v6, v8

    .line 832
    .line 833
    if-gez v0, :cond_3e

    .line 834
    .line 835
    :goto_1b
    invoke-virtual {v1}, Lb0/L;->q0()Z

    .line 836
    .line 837
    .line 838
    move-result v0

    .line 839
    if-eqz v0, :cond_38

    .line 840
    .line 841
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 842
    .line 843
    iget v0, v0, Lb0/e0;->e:I

    .line 844
    .line 845
    const/4 v4, 0x3

    .line 846
    if-ne v0, v4, :cond_38

    .line 847
    .line 848
    move v0, v5

    .line 849
    goto :goto_1c

    .line 850
    :cond_38
    const/4 v0, 0x0

    .line 851
    :goto_1c
    iget-boolean v4, v1, Lb0/L;->d0:Z

    .line 852
    .line 853
    if-eqz v4, :cond_39

    .line 854
    .line 855
    iget-boolean v4, v1, Lb0/L;->c0:Z

    .line 856
    .line 857
    if-eqz v4, :cond_39

    .line 858
    .line 859
    if-eqz v0, :cond_39

    .line 860
    .line 861
    goto :goto_1d

    .line 862
    :cond_39
    const/4 v5, 0x0

    .line 863
    :goto_1d
    iget-object v4, v1, Lb0/L;->R:Lb0/e0;

    .line 864
    .line 865
    iget-boolean v6, v4, Lb0/e0;->p:Z

    .line 866
    .line 867
    if-eq v6, v5, :cond_3a

    .line 868
    .line 869
    invoke-virtual {v4, v5}, Lb0/e0;->i(Z)Lb0/e0;

    .line 870
    .line 871
    .line 872
    move-result-object v4

    .line 873
    iput-object v4, v1, Lb0/L;->R:Lb0/e0;

    .line 874
    .line 875
    :cond_3a
    const/4 v4, 0x0

    .line 876
    iput-boolean v4, v1, Lb0/L;->c0:Z

    .line 877
    .line 878
    if-nez v5, :cond_3d

    .line 879
    .line 880
    iget-object v4, v1, Lb0/L;->R:Lb0/e0;

    .line 881
    .line 882
    iget v4, v4, Lb0/e0;->e:I

    .line 883
    .line 884
    const/4 v15, 0x4

    .line 885
    if-ne v4, v15, :cond_3b

    .line 886
    .line 887
    goto :goto_1e

    .line 888
    :cond_3b
    if-nez v0, :cond_3c

    .line 889
    .line 890
    const/4 v9, 0x2

    .line 891
    if-eq v4, v9, :cond_3c

    .line 892
    .line 893
    const/4 v6, 0x3

    .line 894
    if-ne v4, v6, :cond_3d

    .line 895
    .line 896
    iget v0, v1, Lb0/L;->e0:I

    .line 897
    .line 898
    if-eqz v0, :cond_3d

    .line 899
    .line 900
    :cond_3c
    invoke-virtual {v1, v2, v3}, Lb0/L;->U(J)V

    .line 901
    .line 902
    .line 903
    :cond_3d
    :goto_1e
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 904
    .line 905
    .line 906
    return-void

    .line 907
    :cond_3e
    new-instance v0, LX/A;

    .line 908
    .line 909
    const/16 v2, 0xfa0

    .line 910
    .line 911
    const/4 v4, 0x0

    .line 912
    invoke-direct {v0, v4, v2}, LX/A;-><init>(II)V

    .line 913
    .line 914
    .line 915
    throw v0

    .line 916
    :cond_3f
    :goto_1f
    return-void
.end method

.method public final i0(Lb0/n0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb0/L;->M:Lb0/n0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lb0/L;->c()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final j(Lb0/S;IZJ)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lb0/L;->k:[Lb0/m0;

    .line 6
    .line 7
    aget-object v10, v2, p2

    .line 8
    .line 9
    invoke-virtual {v10}, Lb0/m0;->g()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    move v3, v2

    .line 14
    iget-object v2, v10, Lb0/m0;->a:Lb0/a;

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    goto/16 :goto_9

    .line 19
    .line 20
    :cond_0
    iget-object v3, v0, Lb0/L;->B:Lb0/U;

    .line 21
    .line 22
    iget-object v3, v3, Lb0/U;->i:Lb0/S;

    .line 23
    .line 24
    const/4 v11, 0x1

    .line 25
    if-ne v1, v3, :cond_1

    .line 26
    .line 27
    move v12, v11

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v12, 0x0

    .line 30
    :goto_0
    iget-object v3, v1, Lb0/S;->o:Lu0/v;

    .line 31
    .line 32
    iget-object v5, v3, Lu0/v;->b:[Lb0/l0;

    .line 33
    .line 34
    aget-object v5, v5, p2

    .line 35
    .line 36
    iget-object v3, v3, Lu0/v;->c:[Lu0/r;

    .line 37
    .line 38
    aget-object v3, v3, p2

    .line 39
    .line 40
    invoke-virtual {v0}, Lb0/L;->q0()Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    iget-object v6, v0, Lb0/L;->R:Lb0/e0;

    .line 47
    .line 48
    iget v6, v6, Lb0/e0;->e:I

    .line 49
    .line 50
    const/4 v7, 0x3

    .line 51
    if-ne v6, v7, :cond_2

    .line 52
    .line 53
    move v13, v11

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    const/4 v13, 0x0

    .line 56
    :goto_1
    if-nez p3, :cond_3

    .line 57
    .line 58
    if-eqz v13, :cond_3

    .line 59
    .line 60
    move v14, v11

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    const/4 v14, 0x0

    .line 63
    :goto_2
    iget v6, v0, Lb0/L;->e0:I

    .line 64
    .line 65
    add-int/2addr v6, v11

    .line 66
    iput v6, v0, Lb0/L;->e0:I

    .line 67
    .line 68
    iget-object v6, v1, Lb0/S;->c:[Lr0/c0;

    .line 69
    .line 70
    aget-object v6, v6, p2

    .line 71
    .line 72
    iget-wide v7, v1, Lb0/S;->p:J

    .line 73
    .line 74
    iget-object v9, v1, Lb0/S;->g:Lb0/T;

    .line 75
    .line 76
    iget-object v9, v9, Lb0/T;->a:Lr0/B;

    .line 77
    .line 78
    move-object v15, v2

    .line 79
    iget-object v2, v10, Lb0/m0;->c:Lb0/a;

    .line 80
    .line 81
    if-eqz v3, :cond_4

    .line 82
    .line 83
    invoke-interface {v3}, Lu0/r;->length()I

    .line 84
    .line 85
    .line 86
    move-result v16

    .line 87
    move/from16 v4, v16

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_4
    const/4 v4, 0x0

    .line 91
    :goto_3
    new-array v11, v4, [LU/p;

    .line 92
    .line 93
    move-object/from16 p2, v6

    .line 94
    .line 95
    const/4 v6, 0x0

    .line 96
    :goto_4
    if-ge v6, v4, :cond_5

    .line 97
    .line 98
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    invoke-interface {v3, v6}, Lu0/r;->c(I)LU/p;

    .line 102
    .line 103
    .line 104
    move-result-object v17

    .line 105
    aput-object v17, v11, v6

    .line 106
    .line 107
    add-int/lit8 v6, v6, 0x1

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_5
    iget v3, v10, Lb0/m0;->d:I

    .line 111
    .line 112
    iget-object v4, v0, Lb0/L;->x:LX2/h;

    .line 113
    .line 114
    if-eqz v3, :cond_6

    .line 115
    .line 116
    const/4 v6, 0x2

    .line 117
    if-eq v3, v6, :cond_6

    .line 118
    .line 119
    const/4 v6, 0x4

    .line 120
    if-ne v3, v6, :cond_7

    .line 121
    .line 122
    :cond_6
    move-object v2, v4

    .line 123
    move-object v3, v11

    .line 124
    const/4 v11, 0x1

    .line 125
    move-object/from16 v4, p2

    .line 126
    .line 127
    goto :goto_6

    .line 128
    :cond_7
    const/4 v3, 0x1

    .line 129
    iput-boolean v3, v10, Lb0/m0;->f:Z

    .line 130
    .line 131
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    iget v6, v2, Lb0/a;->r:I

    .line 135
    .line 136
    if-nez v6, :cond_8

    .line 137
    .line 138
    move/from16 v16, v3

    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_8
    const/16 v16, 0x0

    .line 142
    .line 143
    :goto_5
    invoke-static/range {v16 .. v16}, La/a;->u(Z)V

    .line 144
    .line 145
    .line 146
    iput-object v5, v2, Lb0/a;->n:Lb0/l0;

    .line 147
    .line 148
    iput-object v9, v2, Lb0/a;->A:Lr0/B;

    .line 149
    .line 150
    iput v3, v2, Lb0/a;->r:I

    .line 151
    .line 152
    invoke-virtual {v2, v14, v12}, Lb0/a;->q(ZZ)V

    .line 153
    .line 154
    .line 155
    move-object v5, v11

    .line 156
    move v11, v3

    .line 157
    move-object v3, v5

    .line 158
    move-wide/from16 v5, p4

    .line 159
    .line 160
    move-object v15, v4

    .line 161
    move-object/from16 v4, p2

    .line 162
    .line 163
    invoke-virtual/range {v2 .. v9}, Lb0/a;->A([LU/p;Lr0/c0;JJLr0/B;)V

    .line 164
    .line 165
    .line 166
    move-object v4, v2

    .line 167
    move-wide v2, v5

    .line 168
    invoke-virtual {v4, v2, v3, v14, v11}, Lb0/a;->B(JZZ)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v15, v4}, LX2/h;->b(Lb0/a;)V

    .line 172
    .line 173
    .line 174
    goto :goto_8

    .line 175
    :goto_6
    iput-boolean v11, v10, Lb0/m0;->e:Z

    .line 176
    .line 177
    iget v6, v15, Lb0/a;->r:I

    .line 178
    .line 179
    if-nez v6, :cond_9

    .line 180
    .line 181
    move/from16 v16, v11

    .line 182
    .line 183
    goto :goto_7

    .line 184
    :cond_9
    const/16 v16, 0x0

    .line 185
    .line 186
    :goto_7
    invoke-static/range {v16 .. v16}, La/a;->u(Z)V

    .line 187
    .line 188
    .line 189
    iput-object v5, v15, Lb0/a;->n:Lb0/l0;

    .line 190
    .line 191
    iput-object v9, v15, Lb0/a;->A:Lr0/B;

    .line 192
    .line 193
    iput v11, v15, Lb0/a;->r:I

    .line 194
    .line 195
    invoke-virtual {v15, v14, v12}, Lb0/a;->q(ZZ)V

    .line 196
    .line 197
    .line 198
    move-object v5, v15

    .line 199
    move-object v15, v2

    .line 200
    move-object v2, v5

    .line 201
    move-wide/from16 v5, p4

    .line 202
    .line 203
    invoke-virtual/range {v2 .. v9}, Lb0/a;->A([LU/p;Lr0/c0;JJLr0/B;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v2, v5, v6, v14, v11}, Lb0/a;->B(JZZ)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v15, v2}, LX2/h;->b(Lb0/a;)V

    .line 210
    .line 211
    .line 212
    :goto_8
    new-instance v2, Lb0/G;

    .line 213
    .line 214
    invoke-direct {v2, v0}, Lb0/G;-><init>(Lb0/L;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v10, v1}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 222
    .line 223
    .line 224
    const/16 v3, 0xb

    .line 225
    .line 226
    invoke-interface {v1, v3, v2}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    if-eqz v13, :cond_a

    .line 230
    .line 231
    if-eqz v12, :cond_a

    .line 232
    .line 233
    invoke-virtual {v10}, Lb0/m0;->m()V

    .line 234
    .line 235
    .line 236
    :cond_a
    :goto_9
    return-void
.end method

.method public final j0(Lb0/o0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb0/L;->L:Lb0/o0;

    .line 2
    .line 3
    return-void
.end method

.method public final k([ZJ)V
    .locals 8

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v2, v0, Lb0/U;->j:Lb0/S;

    .line 4
    .line 5
    iget-object v0, v2, Lb0/S;->o:Lu0/v;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    move v3, v1

    .line 9
    :goto_0
    iget-object v7, p0, Lb0/L;->k:[Lb0/m0;

    .line 10
    .line 11
    array-length v4, v7

    .line 12
    if-ge v3, v4, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, v3}, Lu0/v;->b(I)Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    aget-object v4, v7, v3

    .line 21
    .line 22
    invoke-virtual {v4}, Lb0/m0;->k()V

    .line 23
    .line 24
    .line 25
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move v3, v1

    .line 29
    :goto_1
    array-length v1, v7

    .line 30
    if-ge v3, v1, :cond_4

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Lu0/v;->b(I)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    aget-object v1, v7, v3

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    :cond_2
    move-wide v5, p2

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    aget-boolean v4, p1, v3

    .line 49
    .line 50
    move-object v1, p0

    .line 51
    move-wide v5, p2

    .line 52
    invoke-virtual/range {v1 .. v6}, Lb0/L;->j(Lb0/S;IZJ)V

    .line 53
    .line 54
    .line 55
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 56
    .line 57
    move-wide p2, v5

    .line 58
    goto :goto_1

    .line 59
    :cond_4
    return-void
.end method

.method public final k0(Z)V
    .locals 2

    .line 1
    iput-boolean p1, p0, Lb0/L;->a0:Z

    .line 2
    .line 3
    iget-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 6
    .line 7
    iget-object v1, p0, Lb0/L;->B:Lb0/U;

    .line 8
    .line 9
    iput-boolean p1, v1, Lb0/U;->h:Z

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lb0/U;->r(LU/T;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    and-int/lit8 v0, p1, 0x1

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    invoke-virtual {p0, p1}, Lb0/L;->V(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    and-int/lit8 p1, p1, 0x2

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lb0/L;->g()V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 32
    invoke-virtual {p0, p1}, Lb0/L;->u(Z)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final l(LU/T;Ljava/lang/Object;J)J
    .locals 4

    .line 1
    iget-object v0, p0, Lb0/L;->v:LU/Q;

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget p2, p2, LU/Q;->c:I

    .line 8
    .line 9
    iget-object v1, p0, Lb0/L;->u:LU/S;

    .line 10
    .line 11
    invoke-virtual {p1, p2, v1}, LU/T;->n(ILU/S;)V

    .line 12
    .line 13
    .line 14
    iget-wide p1, v1, LU/S;->f:J

    .line 15
    .line 16
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    cmp-long p1, p1, v2

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, LU/S;->a()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    iget-boolean p1, v1, LU/S;->i:Z

    .line 32
    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-wide p1, v1, LU/S;->g:J

    .line 37
    .line 38
    invoke-static {p1, p2}, LX/G;->A(J)J

    .line 39
    .line 40
    .line 41
    move-result-wide p1

    .line 42
    iget-wide v1, v1, LU/S;->f:J

    .line 43
    .line 44
    sub-long/2addr p1, v1

    .line 45
    invoke-static {p1, p2}, LX/G;->M(J)J

    .line 46
    .line 47
    .line 48
    move-result-wide p1

    .line 49
    iget-wide v0, v0, LU/Q;->e:J

    .line 50
    .line 51
    add-long/2addr p3, v0

    .line 52
    sub-long/2addr p1, p3

    .line 53
    return-wide p1

    .line 54
    :cond_1
    :goto_0
    return-wide v2
.end method

.method public final l0(Lr0/f0;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lb0/L;->S:Lb0/I;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lb0/I;->c(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lb0/L;->C:Lb0/d0;

    .line 8
    .line 9
    iget-object v1, v0, Lb0/d0;->b:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v2, p1, Lr0/f0;->b:[I

    .line 16
    .line 17
    array-length v2, v2

    .line 18
    if-eq v2, v1, :cond_0

    .line 19
    .line 20
    new-instance v2, Lr0/f0;

    .line 21
    .line 22
    new-instance v3, Ljava/util/Random;

    .line 23
    .line 24
    iget-object p1, p1, Lr0/f0;->a:Ljava/util/Random;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/util/Random;->nextLong()J

    .line 27
    .line 28
    .line 29
    move-result-wide v4

    .line 30
    invoke-direct {v3, v4, v5}, Ljava/util/Random;-><init>(J)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v2, v3}, Lr0/f0;-><init>(Ljava/util/Random;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v1}, Lr0/f0;->a(I)Lr0/f0;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_0
    iput-object p1, v0, Lb0/d0;->j:Lr0/f0;

    .line 41
    .line 42
    invoke-virtual {v0}, Lb0/d0;->b()LU/T;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p0, p1, v0}, Lb0/L;->v(LU/T;Z)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final m(Lb0/S;)J
    .locals 8

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    return-wide v0

    .line 6
    :cond_0
    iget-wide v0, p1, Lb0/S;->p:J

    .line 7
    .line 8
    iget-boolean v2, p1, Lb0/S;->e:Z

    .line 9
    .line 10
    if-nez v2, :cond_1

    .line 11
    .line 12
    return-wide v0

    .line 13
    :cond_1
    const/4 v2, 0x0

    .line 14
    :goto_0
    iget-object v3, p0, Lb0/L;->k:[Lb0/m0;

    .line 15
    .line 16
    array-length v4, v3

    .line 17
    if-ge v2, v4, :cond_4

    .line 18
    .line 19
    aget-object v4, v3, v2

    .line 20
    .line 21
    invoke-virtual {v4, p1}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    if-eqz v4, :cond_3

    .line 26
    .line 27
    aget-object v3, v3, v2

    .line 28
    .line 29
    invoke-virtual {v3, p1}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    iget-wide v3, v3, Lb0/a;->w:J

    .line 37
    .line 38
    const-wide/high16 v5, -0x8000000000000000L

    .line 39
    .line 40
    cmp-long v7, v3, v5

    .line 41
    .line 42
    if-nez v7, :cond_2

    .line 43
    .line 44
    return-wide v5

    .line 45
    :cond_2
    invoke-static {v3, v4, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_4
    return-wide v0
.end method

.method public final m0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 2
    .line 3
    iget v1, v0, Lb0/e0;->e:I

    .line 4
    .line 5
    if-eq v1, p1, :cond_2

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq p1, v1, :cond_0

    .line 9
    .line 10
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    iput-wide v1, p0, Lb0/L;->l0:J

    .line 16
    .line 17
    :cond_0
    const/4 v1, 0x3

    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    iget-boolean v1, v0, Lb0/e0;->p:Z

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, Lb0/e0;->i(Z)Lb0/e0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lb0/e0;->h(I)Lb0/e0;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public final n(LU/T;)Landroid/util/Pair;
    .locals 9

    .line 1
    invoke-virtual {p1}, LU/T;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Lb0/e0;->u:Lr0/B;

    .line 10
    .line 11
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    iget-boolean v0, p0, Lb0/L;->a0:Z

    .line 21
    .line 22
    invoke-virtual {p1, v0}, LU/T;->a(Z)I

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    iget-object v5, p0, Lb0/L;->v:LU/Q;

    .line 27
    .line 28
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    iget-object v4, p0, Lb0/L;->u:LU/S;

    .line 34
    .line 35
    move-object v3, p1

    .line 36
    invoke-virtual/range {v3 .. v8}, LU/T;->i(LU/S;LU/Q;IJ)Landroid/util/Pair;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 41
    .line 42
    iget-object v4, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {v0, v3, v4, v1, v2}, Lb0/U;->p(LU/T;Ljava/lang/Object;J)Lr0/B;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, Ljava/lang/Long;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 53
    .line 54
    .line 55
    move-result-wide v4

    .line 56
    invoke-virtual {v0}, Lr0/B;->b()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_1

    .line 61
    .line 62
    iget-object p1, v0, Lr0/B;->a:Ljava/lang/Object;

    .line 63
    .line 64
    iget-object v4, p0, Lb0/L;->v:LU/Q;

    .line 65
    .line 66
    invoke-virtual {v3, p1, v4}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 67
    .line 68
    .line 69
    iget p1, v0, Lr0/B;->c:I

    .line 70
    .line 71
    iget v3, v0, Lr0/B;->b:I

    .line 72
    .line 73
    invoke-virtual {v4, v3}, LU/Q;->e(I)I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-ne p1, v3, :cond_2

    .line 78
    .line 79
    iget-object p1, v4, LU/Q;->g:LU/c;

    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    move-wide v1, v4

    .line 86
    :cond_2
    :goto_0
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {v0, p1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1
.end method

.method public final n0(Lx0/s;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lb0/L;->k:[Lb0/m0;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_2

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    iget-object v4, v3, Lb0/m0;->a:Lb0/a;

    .line 10
    .line 11
    iget v5, v4, Lb0/a;->l:I

    .line 12
    .line 13
    const/4 v6, 0x2

    .line 14
    if-eq v5, v6, :cond_0

    .line 15
    .line 16
    const/4 v6, 0x4

    .line 17
    if-eq v5, v6, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v5, 0x7

    .line 21
    invoke-interface {v4, v5, p1}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object v3, v3, Lb0/m0;->c:Lb0/a;

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    invoke-interface {v3, v5, p1}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return-void
.end method

.method public final o(J)J
    .locals 7

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/U;->l:Lb0/S;

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-wide v1

    .line 10
    :cond_0
    iget-wide v3, p0, Lb0/L;->g0:J

    .line 11
    .line 12
    iget-wide v5, v0, Lb0/S;->p:J

    .line 13
    .line 14
    sub-long/2addr v3, v5

    .line 15
    sub-long/2addr p1, v3

    .line 16
    invoke-static {v1, v2, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    return-wide p1
.end method

.method public final o0(Ljava/lang/Object;LX/f;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lb0/L;->k:[Lb0/m0;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    const/4 v3, 0x2

    .line 6
    if-ge v2, v1, :cond_3

    .line 7
    .line 8
    aget-object v4, v0, v2

    .line 9
    .line 10
    iget-object v5, v4, Lb0/m0;->a:Lb0/a;

    .line 11
    .line 12
    iget v6, v5, Lb0/a;->l:I

    .line 13
    .line 14
    if-eq v6, v3, :cond_0

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    iget v3, v4, Lb0/m0;->d:I

    .line 18
    .line 19
    const/4 v6, 0x4

    .line 20
    const/4 v7, 0x1

    .line 21
    if-eq v3, v6, :cond_2

    .line 22
    .line 23
    if-ne v3, v7, :cond_1

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    invoke-interface {v5, v7, p1}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    :goto_1
    iget-object v3, v4, Lb0/m0;->c:Lb0/a;

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-interface {v3, v7, p1}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    iget-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 42
    .line 43
    iget p1, p1, Lb0/e0;->e:I

    .line 44
    .line 45
    const/4 v0, 0x3

    .line 46
    if-eq p1, v0, :cond_4

    .line 47
    .line 48
    if-ne p1, v3, :cond_5

    .line 49
    .line 50
    :cond_4
    iget-object p1, p0, Lb0/L;->r:LX/D;

    .line 51
    .line 52
    invoke-virtual {p1, v3}, LX/D;->e(I)Z

    .line 53
    .line 54
    .line 55
    :cond_5
    if-eqz p2, :cond_6

    .line 56
    .line 57
    invoke-virtual {p2}, LX/f;->c()Z

    .line 58
    .line 59
    .line 60
    :cond_6
    return-void
.end method

.method public final p(Lr0/e0;)V
    .locals 2

    .line 1
    check-cast p1, Lr0/z;

    .line 2
    .line 3
    iget-object v0, p0, Lb0/L;->r:LX/D;

    .line 4
    .line 5
    const/16 v1, 0x9

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, LX/C;->b()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final p0(F)V
    .locals 7

    .line 1
    iput p1, p0, Lb0/L;->p0:F

    .line 2
    .line 3
    iget-object v0, p0, Lb0/L;->J:LV/e;

    .line 4
    .line 5
    iget v0, v0, LV/e;->g:F

    .line 6
    .line 7
    mul-float/2addr p1, v0

    .line 8
    iget-object v0, p0, Lb0/L;->k:[Lb0/m0;

    .line 9
    .line 10
    array-length v1, v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_2

    .line 13
    .line 14
    aget-object v3, v0, v2

    .line 15
    .line 16
    iget-object v4, v3, Lb0/m0;->a:Lb0/a;

    .line 17
    .line 18
    iget v5, v4, Lb0/a;->l:I

    .line 19
    .line 20
    const/4 v6, 0x1

    .line 21
    if-eq v5, v6, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    const/4 v6, 0x2

    .line 29
    invoke-interface {v4, v6, v5}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object v3, v3, Lb0/m0;->c:Lb0/a;

    .line 33
    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-interface {v3, v6, v4}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    return-void
.end method

.method public final q(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lb0/e0;->l:Z

    .line 4
    .line 5
    iget v2, v0, Lb0/e0;->n:I

    .line 6
    .line 7
    iget v0, v0, Lb0/e0;->m:I

    .line 8
    .line 9
    invoke-virtual {p0, p1, v2, v0, v1}, Lb0/L;->z0(IIIZ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final q0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lb0/e0;->l:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v0, v0, Lb0/e0;->n:I

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final r()V
    .locals 1

    .line 1
    iget v0, p0, Lb0/L;->p0:F

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lb0/L;->p0(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final r0(LU/T;Lr0/B;)Z
    .locals 2

    .line 1
    invoke-virtual {p2}, Lr0/B;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, LU/T;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p2, p2, Lr0/B;->a:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v0, p0, Lb0/L;->v:LU/Q;

    .line 17
    .line 18
    invoke-virtual {p1, p2, v0}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget p2, p2, LU/Q;->c:I

    .line 23
    .line 24
    iget-object v0, p0, Lb0/L;->u:LU/S;

    .line 25
    .line 26
    invoke-virtual {p1, p2, v0}, LU/T;->n(ILU/S;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, LU/S;->a()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget-boolean p1, v0, LU/S;->i:Z

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    iget-wide p1, v0, LU/S;->f:J

    .line 40
    .line 41
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    cmp-long p1, p1, v0

    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    const/4 p1, 0x1

    .line 51
    return p1

    .line 52
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 53
    return p1
.end method

.method public final s(Lr0/z;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v1, v0, Lb0/U;->l:Lb0/S;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, v1, Lb0/S;->a:Ljava/lang/Object;

    .line 8
    .line 9
    if-ne v1, p1, :cond_0

    .line 10
    .line 11
    iget-wide v1, p0, Lb0/L;->g0:J

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Lb0/U;->m(J)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lb0/L;->C()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, v0, Lb0/U;->m:Lb0/S;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, v0, Lb0/S;->a:Ljava/lang/Object;

    .line 25
    .line 26
    if-ne v0, p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lb0/L;->D()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final s0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/U;->i:Lb0/S;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    iget-object v0, v0, Lb0/S;->o:Lu0/v;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    iget-object v2, p0, Lb0/L;->k:[Lb0/m0;

    .line 12
    .line 13
    array-length v3, v2

    .line 14
    if-ge v1, v3, :cond_2

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lu0/v;->b(I)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    aget-object v2, v2, v1

    .line 24
    .line 25
    invoke-virtual {v2}, Lb0/m0;->m()V

    .line 26
    .line 27
    .line 28
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    :goto_2
    return-void
.end method

.method public final t(Ljava/io/IOException;I)V
    .locals 2

    .line 1
    new-instance v0, Lb0/j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p1, p2}, Lb0/j;-><init>(ILjava/lang/Exception;I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lb0/L;->B:Lb0/U;

    .line 8
    .line 9
    iget-object p1, p1, Lb0/U;->i:Lb0/S;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p1, Lb0/S;->g:Lb0/T;

    .line 14
    .line 15
    iget-object p1, p1, Lb0/T;->a:Lr0/B;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lb0/j;->a(Lr0/B;)Lb0/j;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    const-string p1, "ExoPlayerImplInternal"

    .line 22
    .line 23
    const-string p2, "Playback error"

    .line 24
    .line 25
    invoke-static {p1, p2, v0}, LX/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v1, v1}, Lb0/L;->t0(ZZ)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lb0/e0;->f(Lb0/j;)Lb0/e0;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 38
    .line 39
    return-void
.end method

.method public final t0(ZZ)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    iget-boolean p1, p0, Lb0/L;->b0:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p1, v0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    move p1, v1

    .line 13
    :goto_1
    invoke-virtual {p0, p1, v0, v1, v0}, Lb0/L;->O(ZZZZ)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lb0/L;->S:Lb0/I;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lb0/I;->c(I)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lb0/L;->p:Lb0/N;

    .line 22
    .line 23
    check-cast p1, Lb0/g;

    .line 24
    .line 25
    iget-object p2, p1, Lb0/g;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 26
    .line 27
    iget-object v0, p0, Lb0/L;->F:Lc0/m;

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lb0/f;

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    iget v3, v2, Lb0/f;->a:I

    .line 38
    .line 39
    sub-int/2addr v3, v1

    .line 40
    iput v3, v2, Lb0/f;->a:I

    .line 41
    .line 42
    if-nez v3, :cond_2

    .line 43
    .line 44
    invoke-virtual {p2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Lb0/g;->c()V

    .line 48
    .line 49
    .line 50
    :cond_2
    iget-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 51
    .line 52
    iget-boolean p1, p1, Lb0/e0;->l:Z

    .line 53
    .line 54
    iget-object p2, p0, Lb0/L;->J:LV/e;

    .line 55
    .line 56
    invoke-virtual {p2, v1, p1}, LV/e;->d(IZ)I

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1}, Lb0/L;->m0(I)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final u(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/U;->l:Lb0/S;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lb0/L;->R:Lb0/e0;

    .line 8
    .line 9
    iget-object v1, v1, Lb0/e0;->b:Lr0/B;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, v0, Lb0/S;->g:Lb0/T;

    .line 13
    .line 14
    iget-object v1, v1, Lb0/T;->a:Lr0/B;

    .line 15
    .line 16
    :goto_0
    iget-object v2, p0, Lb0/L;->R:Lb0/e0;

    .line 17
    .line 18
    iget-object v2, v2, Lb0/e0;->k:Lr0/B;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget-object v3, p0, Lb0/L;->R:Lb0/e0;

    .line 27
    .line 28
    invoke-virtual {v3, v1}, Lb0/e0;->c(Lr0/B;)Lb0/e0;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v1, p0, Lb0/L;->R:Lb0/e0;

    .line 33
    .line 34
    :cond_1
    iget-object v1, p0, Lb0/L;->R:Lb0/e0;

    .line 35
    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    iget-wide v3, v1, Lb0/e0;->s:J

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-virtual {v0}, Lb0/S;->d()J

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    :goto_1
    iput-wide v3, v1, Lb0/e0;->q:J

    .line 46
    .line 47
    iget-object v1, p0, Lb0/L;->R:Lb0/e0;

    .line 48
    .line 49
    iget-wide v3, v1, Lb0/e0;->q:J

    .line 50
    .line 51
    invoke-virtual {p0, v3, v4}, Lb0/L;->o(J)J

    .line 52
    .line 53
    .line 54
    move-result-wide v3

    .line 55
    iput-wide v3, v1, Lb0/e0;->r:J

    .line 56
    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    :cond_3
    if-eqz v0, :cond_4

    .line 62
    .line 63
    iget-boolean p1, v0, Lb0/S;->e:Z

    .line 64
    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    iget-object p1, v0, Lb0/S;->g:Lb0/T;

    .line 68
    .line 69
    iget-object p1, p1, Lb0/T;->a:Lr0/B;

    .line 70
    .line 71
    iget-object v0, v0, Lb0/S;->o:Lu0/v;

    .line 72
    .line 73
    invoke-virtual {p0, p1, v0}, Lb0/L;->w0(Lr0/B;Lu0/v;)V

    .line 74
    .line 75
    .line 76
    :cond_4
    return-void
.end method

.method public final u0()V
    .locals 6

    .line 1
    iget-object v0, p0, Lb0/L;->x:LX2/h;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, v0, LX2/h;->l:Z

    .line 5
    .line 6
    iget-object v0, v0, LX2/h;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lb0/p0;

    .line 9
    .line 10
    iget-boolean v2, v0, Lb0/p0;->l:Z

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lb0/p0;->e()J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    invoke-virtual {v0, v2, v3}, Lb0/p0;->b(J)V

    .line 19
    .line 20
    .line 21
    iput-boolean v1, v0, Lb0/p0;->l:Z

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lb0/L;->k:[Lb0/m0;

    .line 24
    .line 25
    array-length v2, v0

    .line 26
    :goto_0
    if-ge v1, v2, :cond_3

    .line 27
    .line 28
    aget-object v3, v0, v1

    .line 29
    .line 30
    iget-object v4, v3, Lb0/m0;->c:Lb0/a;

    .line 31
    .line 32
    iget-object v3, v3, Lb0/m0;->a:Lb0/a;

    .line 33
    .line 34
    invoke-static {v3}, Lb0/m0;->h(Lb0/a;)Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-eqz v5, :cond_1

    .line 39
    .line 40
    invoke-static {v3}, Lb0/m0;->b(Lb0/a;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    if-eqz v4, :cond_2

    .line 44
    .line 45
    iget v3, v4, Lb0/a;->r:I

    .line 46
    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    invoke-static {v4}, Lb0/m0;->b(Lb0/a;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    return-void
.end method

.method public final v(LU/T;Z)V
    .locals 43

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 4
    .line 5
    iget-object v3, v1, Lb0/L;->f0:Lb0/K;

    .line 6
    .line 7
    iget-object v9, v1, Lb0/L;->B:Lb0/U;

    .line 8
    .line 9
    iget v4, v1, Lb0/L;->Z:I

    .line 10
    .line 11
    iget-boolean v5, v1, Lb0/L;->a0:Z

    .line 12
    .line 13
    iget-object v2, v1, Lb0/L;->u:LU/S;

    .line 14
    .line 15
    iget-object v8, v1, Lb0/L;->v:LU/Q;

    .line 16
    .line 17
    invoke-virtual/range {p1 .. p1}, LU/T;->p()Z

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    const/4 v10, 0x4

    .line 22
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    if-eqz v6, :cond_0

    .line 28
    .line 29
    new-instance v18, Lb0/J;

    .line 30
    .line 31
    sget-object v19, Lb0/e0;->u:Lr0/B;

    .line 32
    .line 33
    const/16 v25, 0x1

    .line 34
    .line 35
    const/16 v26, 0x0

    .line 36
    .line 37
    const-wide/16 v20, 0x0

    .line 38
    .line 39
    const-wide v22, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    const/16 v24, 0x0

    .line 45
    .line 46
    invoke-direct/range {v18 .. v26}, Lb0/J;-><init>(Lr0/B;JJZZZ)V

    .line 47
    .line 48
    .line 49
    move-object/from16 v2, p1

    .line 50
    .line 51
    move-object/from16 v10, v18

    .line 52
    .line 53
    const-wide/16 v22, 0x0

    .line 54
    .line 55
    goto/16 :goto_16

    .line 56
    .line 57
    :cond_0
    iget-object v6, v0, Lb0/e0;->b:Lr0/B;

    .line 58
    .line 59
    iget-object v14, v6, Lr0/B;->a:Ljava/lang/Object;

    .line 60
    .line 61
    iget-object v7, v0, Lb0/e0;->a:LU/T;

    .line 62
    .line 63
    invoke-virtual {v7}, LU/T;->p()Z

    .line 64
    .line 65
    .line 66
    move-result v20

    .line 67
    if-nez v20, :cond_2

    .line 68
    .line 69
    iget-object v15, v6, Lr0/B;->a:Ljava/lang/Object;

    .line 70
    .line 71
    invoke-virtual {v7, v15, v8}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    iget-boolean v7, v7, LU/Q;->f:Z

    .line 76
    .line 77
    if-eqz v7, :cond_1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    const/4 v15, 0x0

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    :goto_0
    const/4 v15, 0x1

    .line 83
    :goto_1
    iget-object v7, v0, Lb0/e0;->b:Lr0/B;

    .line 84
    .line 85
    invoke-virtual {v7}, Lr0/B;->b()Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    if-nez v7, :cond_4

    .line 90
    .line 91
    if-eqz v15, :cond_3

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_3
    iget-wide v11, v0, Lb0/e0;->s:J

    .line 95
    .line 96
    :goto_2
    move-wide/from16 v24, v11

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_4
    :goto_3
    iget-wide v11, v0, Lb0/e0;->c:J

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :goto_4
    if-eqz v3, :cond_8

    .line 103
    .line 104
    move-object v7, v6

    .line 105
    move v6, v5

    .line 106
    move v5, v4

    .line 107
    const/4 v4, 0x1

    .line 108
    move-object v13, v7

    .line 109
    const/4 v11, -0x1

    .line 110
    const-wide/16 v30, 0x1

    .line 111
    .line 112
    move-object v7, v2

    .line 113
    move-object/from16 v2, p1

    .line 114
    .line 115
    invoke-static/range {v2 .. v8}, Lb0/L;->S(LU/T;Lb0/K;ZIZLU/S;LU/Q;)Landroid/util/Pair;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    if-nez v4, :cond_5

    .line 120
    .line 121
    invoke-virtual {v2, v6}, LU/T;->a(Z)I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    move v5, v3

    .line 126
    move-wide/from16 v3, v24

    .line 127
    .line 128
    const/4 v6, 0x1

    .line 129
    const/4 v12, 0x0

    .line 130
    const/16 v19, 0x0

    .line 131
    .line 132
    goto :goto_7

    .line 133
    :cond_5
    iget-wide v5, v3, Lb0/K;->c:J

    .line 134
    .line 135
    cmp-long v3, v5, v16

    .line 136
    .line 137
    if-nez v3, :cond_6

    .line 138
    .line 139
    iget-object v3, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 140
    .line 141
    invoke-virtual {v2, v3, v8}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    iget v3, v3, LU/Q;->c:I

    .line 146
    .line 147
    move v5, v3

    .line 148
    move-wide/from16 v3, v24

    .line 149
    .line 150
    const/4 v6, 0x0

    .line 151
    goto :goto_5

    .line 152
    :cond_6
    iget-object v14, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 153
    .line 154
    iget-object v3, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v3, Ljava/lang/Long;

    .line 157
    .line 158
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 159
    .line 160
    .line 161
    move-result-wide v3

    .line 162
    move v5, v11

    .line 163
    const/4 v6, 0x1

    .line 164
    :goto_5
    iget v12, v0, Lb0/e0;->e:I

    .line 165
    .line 166
    if-ne v12, v10, :cond_7

    .line 167
    .line 168
    const/4 v12, 0x1

    .line 169
    goto :goto_6

    .line 170
    :cond_7
    const/4 v12, 0x0

    .line 171
    :goto_6
    move/from16 v19, v6

    .line 172
    .line 173
    const/4 v6, 0x0

    .line 174
    :goto_7
    move/from16 v39, v6

    .line 175
    .line 176
    move/from16 v38, v12

    .line 177
    .line 178
    move/from16 v40, v19

    .line 179
    .line 180
    move-wide/from16 v41, v3

    .line 181
    .line 182
    move-object v3, v7

    .line 183
    move-wide/from16 v6, v41

    .line 184
    .line 185
    goto/16 :goto_d

    .line 186
    .line 187
    :cond_8
    move-object v7, v2

    .line 188
    move-object v13, v6

    .line 189
    const/4 v11, -0x1

    .line 190
    const-wide/16 v30, 0x1

    .line 191
    .line 192
    move-object/from16 v2, p1

    .line 193
    .line 194
    move v6, v5

    .line 195
    move v5, v4

    .line 196
    iget-object v3, v0, Lb0/e0;->a:LU/T;

    .line 197
    .line 198
    invoke-virtual {v3}, LU/T;->p()Z

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    if-eqz v3, :cond_9

    .line 203
    .line 204
    invoke-virtual {v2, v6}, LU/T;->a(Z)I

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    move v5, v3

    .line 209
    move-object v3, v7

    .line 210
    :goto_8
    move-wide/from16 v6, v24

    .line 211
    .line 212
    :goto_9
    const/16 v38, 0x0

    .line 213
    .line 214
    const/16 v39, 0x0

    .line 215
    .line 216
    :goto_a
    const/16 v40, 0x0

    .line 217
    .line 218
    goto/16 :goto_d

    .line 219
    .line 220
    :cond_9
    invoke-virtual {v2, v14}, LU/T;->b(Ljava/lang/Object;)I

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    if-ne v3, v11, :cond_b

    .line 225
    .line 226
    move-object v3, v7

    .line 227
    iget-object v7, v0, Lb0/e0;->a:LU/T;

    .line 228
    .line 229
    move-object v4, v8

    .line 230
    move-object v8, v2

    .line 231
    move-object v2, v3

    .line 232
    move-object v3, v4

    .line 233
    move v4, v5

    .line 234
    move v5, v6

    .line 235
    move-object v6, v14

    .line 236
    invoke-static/range {v2 .. v8}, Lb0/L;->T(LU/S;LU/Q;IZLjava/lang/Object;LU/T;LU/T;)I

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    move-object/from16 v41, v3

    .line 241
    .line 242
    move-object v3, v2

    .line 243
    move-object v2, v8

    .line 244
    move-object/from16 v8, v41

    .line 245
    .line 246
    if-ne v4, v11, :cond_a

    .line 247
    .line 248
    invoke-virtual {v2, v5}, LU/T;->a(Z)I

    .line 249
    .line 250
    .line 251
    move-result v4

    .line 252
    move v7, v4

    .line 253
    const/4 v4, 0x1

    .line 254
    goto :goto_b

    .line 255
    :cond_a
    move v7, v4

    .line 256
    const/4 v4, 0x0

    .line 257
    :goto_b
    move/from16 v39, v4

    .line 258
    .line 259
    move-object v14, v6

    .line 260
    move v5, v7

    .line 261
    move-wide/from16 v6, v24

    .line 262
    .line 263
    const/16 v38, 0x0

    .line 264
    .line 265
    goto :goto_a

    .line 266
    :cond_b
    move-object v3, v7

    .line 267
    move-object v6, v14

    .line 268
    cmp-long v4, v24, v16

    .line 269
    .line 270
    if-nez v4, :cond_c

    .line 271
    .line 272
    invoke-virtual {v2, v6, v8}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    iget v7, v4, LU/Q;->c:I

    .line 277
    .line 278
    move-object v14, v6

    .line 279
    move v5, v7

    .line 280
    goto :goto_8

    .line 281
    :cond_c
    if-eqz v15, :cond_f

    .line 282
    .line 283
    iget-object v4, v0, Lb0/e0;->a:LU/T;

    .line 284
    .line 285
    iget-object v5, v13, Lr0/B;->a:Ljava/lang/Object;

    .line 286
    .line 287
    invoke-virtual {v4, v5, v8}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 288
    .line 289
    .line 290
    iget-object v4, v0, Lb0/e0;->a:LU/T;

    .line 291
    .line 292
    iget v5, v8, LU/Q;->c:I

    .line 293
    .line 294
    const-wide/16 v10, 0x0

    .line 295
    .line 296
    invoke-virtual {v4, v5, v3, v10, v11}, LU/T;->m(ILU/S;J)LU/S;

    .line 297
    .line 298
    .line 299
    move-result-object v4

    .line 300
    iget v4, v4, LU/S;->n:I

    .line 301
    .line 302
    iget-object v5, v0, Lb0/e0;->a:LU/T;

    .line 303
    .line 304
    iget-object v7, v13, Lr0/B;->a:Ljava/lang/Object;

    .line 305
    .line 306
    invoke-virtual {v5, v7}, LU/T;->b(Ljava/lang/Object;)I

    .line 307
    .line 308
    .line 309
    move-result v5

    .line 310
    if-ne v4, v5, :cond_d

    .line 311
    .line 312
    iget-wide v4, v8, LU/Q;->e:J

    .line 313
    .line 314
    add-long v4, v24, v4

    .line 315
    .line 316
    invoke-virtual {v2, v6, v8}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 317
    .line 318
    .line 319
    move-result-object v6

    .line 320
    iget v6, v6, LU/Q;->c:I

    .line 321
    .line 322
    move-wide/from16 v41, v4

    .line 323
    .line 324
    move v5, v6

    .line 325
    move-wide/from16 v6, v41

    .line 326
    .line 327
    move-object v4, v8

    .line 328
    invoke-virtual/range {v2 .. v7}, LU/T;->i(LU/S;LU/Q;IJ)Landroid/util/Pair;

    .line 329
    .line 330
    .line 331
    move-result-object v5

    .line 332
    iget-object v14, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 333
    .line 334
    iget-object v4, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 335
    .line 336
    check-cast v4, Ljava/lang/Long;

    .line 337
    .line 338
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 339
    .line 340
    .line 341
    move-result-wide v4

    .line 342
    goto :goto_c

    .line 343
    :cond_d
    invoke-virtual {v2, v6, v8}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 344
    .line 345
    .line 346
    move-result-object v4

    .line 347
    iget-wide v4, v4, LU/Q;->d:J

    .line 348
    .line 349
    cmp-long v4, v4, v16

    .line 350
    .line 351
    if-eqz v4, :cond_e

    .line 352
    .line 353
    iget-wide v4, v8, LU/Q;->d:J

    .line 354
    .line 355
    sub-long v28, v4, v30

    .line 356
    .line 357
    const-wide/16 v26, 0x0

    .line 358
    .line 359
    invoke-static/range {v24 .. v29}, LX/G;->k(JJJ)J

    .line 360
    .line 361
    .line 362
    move-result-wide v4

    .line 363
    move-object v14, v6

    .line 364
    goto :goto_c

    .line 365
    :cond_e
    move-object v14, v6

    .line 366
    move-wide/from16 v4, v24

    .line 367
    .line 368
    :goto_c
    move-wide v6, v4

    .line 369
    const/4 v5, -0x1

    .line 370
    const/4 v11, -0x1

    .line 371
    const/16 v38, 0x0

    .line 372
    .line 373
    const/16 v39, 0x0

    .line 374
    .line 375
    const/16 v40, 0x1

    .line 376
    .line 377
    goto :goto_d

    .line 378
    :cond_f
    move-object v14, v6

    .line 379
    move-wide/from16 v6, v24

    .line 380
    .line 381
    const/4 v5, -0x1

    .line 382
    const/4 v11, -0x1

    .line 383
    goto/16 :goto_9

    .line 384
    .line 385
    :goto_d
    if-eq v5, v11, :cond_10

    .line 386
    .line 387
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    move-object v4, v8

    .line 393
    invoke-virtual/range {v2 .. v7}, LU/T;->i(LU/S;LU/Q;IJ)Landroid/util/Pair;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    iget-object v14, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 398
    .line 399
    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 400
    .line 401
    check-cast v3, Ljava/lang/Long;

    .line 402
    .line 403
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 404
    .line 405
    .line 406
    move-result-wide v3

    .line 407
    move-wide/from16 v6, v16

    .line 408
    .line 409
    goto :goto_e

    .line 410
    :cond_10
    move-wide v3, v6

    .line 411
    :goto_e
    invoke-virtual {v9, v2, v14, v3, v4}, Lb0/U;->p(LU/T;Ljava/lang/Object;J)Lr0/B;

    .line 412
    .line 413
    .line 414
    move-result-object v5

    .line 415
    iget v9, v5, Lr0/B;->e:I

    .line 416
    .line 417
    if-eq v9, v11, :cond_12

    .line 418
    .line 419
    iget v10, v13, Lr0/B;->e:I

    .line 420
    .line 421
    if-eq v10, v11, :cond_11

    .line 422
    .line 423
    if-lt v9, v10, :cond_11

    .line 424
    .line 425
    goto :goto_f

    .line 426
    :cond_11
    const/4 v9, 0x0

    .line 427
    goto :goto_10

    .line 428
    :cond_12
    :goto_f
    const/4 v9, 0x1

    .line 429
    :goto_10
    iget-object v10, v13, Lr0/B;->a:Ljava/lang/Object;

    .line 430
    .line 431
    invoke-virtual {v10, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    move-result v10

    .line 435
    if-eqz v10, :cond_13

    .line 436
    .line 437
    invoke-virtual {v13}, Lr0/B;->b()Z

    .line 438
    .line 439
    .line 440
    move-result v11

    .line 441
    if-nez v11, :cond_13

    .line 442
    .line 443
    invoke-virtual {v5}, Lr0/B;->b()Z

    .line 444
    .line 445
    .line 446
    move-result v11

    .line 447
    if-nez v11, :cond_13

    .line 448
    .line 449
    if-eqz v9, :cond_13

    .line 450
    .line 451
    const/4 v9, 0x1

    .line 452
    goto :goto_11

    .line 453
    :cond_13
    const/4 v9, 0x0

    .line 454
    :goto_11
    invoke-virtual {v2, v14, v8}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 455
    .line 456
    .line 457
    move-result-object v11

    .line 458
    if-nez v15, :cond_16

    .line 459
    .line 460
    cmp-long v15, v24, v6

    .line 461
    .line 462
    if-nez v15, :cond_16

    .line 463
    .line 464
    iget-object v15, v13, Lr0/B;->a:Ljava/lang/Object;

    .line 465
    .line 466
    iget v12, v13, Lr0/B;->b:I

    .line 467
    .line 468
    move-wide/from16 v25, v6

    .line 469
    .line 470
    iget-object v6, v5, Lr0/B;->a:Ljava/lang/Object;

    .line 471
    .line 472
    invoke-virtual {v15, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v6

    .line 476
    if-nez v6, :cond_14

    .line 477
    .line 478
    goto :goto_12

    .line 479
    :cond_14
    invoke-virtual {v13}, Lr0/B;->b()Z

    .line 480
    .line 481
    .line 482
    move-result v6

    .line 483
    if-eqz v6, :cond_15

    .line 484
    .line 485
    invoke-virtual {v11, v12}, LU/Q;->g(I)Z

    .line 486
    .line 487
    .line 488
    :cond_15
    invoke-virtual {v5}, Lr0/B;->b()Z

    .line 489
    .line 490
    .line 491
    move-result v6

    .line 492
    if-eqz v6, :cond_17

    .line 493
    .line 494
    iget v6, v5, Lr0/B;->b:I

    .line 495
    .line 496
    invoke-virtual {v11, v6}, LU/Q;->g(I)Z

    .line 497
    .line 498
    .line 499
    goto :goto_12

    .line 500
    :cond_16
    move-wide/from16 v25, v6

    .line 501
    .line 502
    :cond_17
    :goto_12
    if-nez v9, :cond_18

    .line 503
    .line 504
    move-object v6, v5

    .line 505
    goto :goto_13

    .line 506
    :cond_18
    move-object v6, v13

    .line 507
    :goto_13
    invoke-virtual {v6}, Lr0/B;->b()Z

    .line 508
    .line 509
    .line 510
    move-result v5

    .line 511
    if-eqz v5, :cond_1b

    .line 512
    .line 513
    invoke-virtual {v6, v13}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 514
    .line 515
    .line 516
    move-result v3

    .line 517
    if-eqz v3, :cond_19

    .line 518
    .line 519
    iget-wide v10, v0, Lb0/e0;->s:J

    .line 520
    .line 521
    move-wide/from16 v34, v10

    .line 522
    .line 523
    move-wide/from16 v36, v25

    .line 524
    .line 525
    const-wide/16 v22, 0x0

    .line 526
    .line 527
    goto/16 :goto_15

    .line 528
    .line 529
    :cond_19
    iget-object v0, v6, Lr0/B;->a:Ljava/lang/Object;

    .line 530
    .line 531
    invoke-virtual {v2, v0, v8}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 532
    .line 533
    .line 534
    iget v0, v6, Lr0/B;->c:I

    .line 535
    .line 536
    iget v3, v6, Lr0/B;->b:I

    .line 537
    .line 538
    invoke-virtual {v8, v3}, LU/Q;->e(I)I

    .line 539
    .line 540
    .line 541
    move-result v3

    .line 542
    if-ne v0, v3, :cond_1a

    .line 543
    .line 544
    iget-object v0, v8, LU/Q;->g:LU/c;

    .line 545
    .line 546
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 547
    .line 548
    .line 549
    :cond_1a
    move-wide/from16 v36, v25

    .line 550
    .line 551
    const-wide/16 v22, 0x0

    .line 552
    .line 553
    const-wide/16 v34, 0x0

    .line 554
    .line 555
    goto :goto_15

    .line 556
    :cond_1b
    if-eqz v10, :cond_1e

    .line 557
    .line 558
    invoke-virtual {v13}, Lr0/B;->b()Z

    .line 559
    .line 560
    .line 561
    move-result v5

    .line 562
    if-eqz v5, :cond_1e

    .line 563
    .line 564
    invoke-virtual {v2, v14, v8}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 565
    .line 566
    .line 567
    move-result-object v5

    .line 568
    iget-object v5, v5, LU/Q;->g:LU/c;

    .line 569
    .line 570
    iget v7, v13, Lr0/B;->b:I

    .line 571
    .line 572
    invoke-virtual {v5, v7}, LU/c;->a(I)LU/a;

    .line 573
    .line 574
    .line 575
    move-result-object v5

    .line 576
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 577
    .line 578
    .line 579
    iget-wide v9, v0, Lb0/e0;->c:J

    .line 580
    .line 581
    cmp-long v0, v9, v16

    .line 582
    .line 583
    const-wide/16 v22, 0x0

    .line 584
    .line 585
    if-eqz v0, :cond_1c

    .line 586
    .line 587
    cmp-long v0, v22, v9

    .line 588
    .line 589
    if-gtz v0, :cond_1c

    .line 590
    .line 591
    goto :goto_14

    .line 592
    :cond_1c
    iget v0, v5, LU/a;->a:I

    .line 593
    .line 594
    iget v7, v13, Lr0/B;->c:I

    .line 595
    .line 596
    if-le v0, v7, :cond_1f

    .line 597
    .line 598
    iget-object v0, v5, LU/a;->e:[I

    .line 599
    .line 600
    aget v0, v0, v7

    .line 601
    .line 602
    const/4 v5, 0x2

    .line 603
    if-ne v0, v5, :cond_1f

    .line 604
    .line 605
    invoke-virtual {v2, v14, v8}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 606
    .line 607
    .line 608
    move-result-object v0

    .line 609
    iget-wide v7, v0, LU/Q;->d:J

    .line 610
    .line 611
    cmp-long v0, v7, v16

    .line 612
    .line 613
    if-eqz v0, :cond_1d

    .line 614
    .line 615
    sub-long v7, v7, v30

    .line 616
    .line 617
    invoke-static {v7, v8, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 618
    .line 619
    .line 620
    move-result-wide v3

    .line 621
    :cond_1d
    move-wide v10, v3

    .line 622
    move-wide/from16 v34, v10

    .line 623
    .line 624
    move-wide/from16 v36, v34

    .line 625
    .line 626
    goto :goto_15

    .line 627
    :cond_1e
    const-wide/16 v22, 0x0

    .line 628
    .line 629
    :cond_1f
    :goto_14
    move-wide/from16 v34, v3

    .line 630
    .line 631
    move-wide/from16 v36, v25

    .line 632
    .line 633
    :goto_15
    new-instance v32, Lb0/J;

    .line 634
    .line 635
    move-object/from16 v33, v6

    .line 636
    .line 637
    invoke-direct/range {v32 .. v40}, Lb0/J;-><init>(Lr0/B;JJZZZ)V

    .line 638
    .line 639
    .line 640
    move-object/from16 v10, v32

    .line 641
    .line 642
    :goto_16
    iget-object v11, v10, Lb0/J;->a:Lr0/B;

    .line 643
    .line 644
    iget-wide v12, v10, Lb0/J;->c:J

    .line 645
    .line 646
    iget-boolean v6, v10, Lb0/J;->d:Z

    .line 647
    .line 648
    iget-wide v14, v10, Lb0/J;->b:J

    .line 649
    .line 650
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 651
    .line 652
    iget-object v0, v0, Lb0/e0;->b:Lr0/B;

    .line 653
    .line 654
    invoke-virtual {v0, v11}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 655
    .line 656
    .line 657
    move-result v0

    .line 658
    if-eqz v0, :cond_21

    .line 659
    .line 660
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 661
    .line 662
    iget-wide v3, v0, Lb0/e0;->s:J

    .line 663
    .line 664
    cmp-long v0, v14, v3

    .line 665
    .line 666
    if-eqz v0, :cond_20

    .line 667
    .line 668
    goto :goto_17

    .line 669
    :cond_20
    const/16 v25, 0x0

    .line 670
    .line 671
    goto :goto_18

    .line 672
    :cond_21
    :goto_17
    const/16 v25, 0x1

    .line 673
    .line 674
    :goto_18
    const/16 v26, 0x3

    .line 675
    .line 676
    :try_start_0
    iget-boolean v0, v10, Lb0/J;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_a

    .line 677
    .line 678
    if-eqz v0, :cond_23

    .line 679
    .line 680
    :try_start_1
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 681
    .line 682
    iget v0, v0, Lb0/e0;->e:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 683
    .line 684
    const/4 v4, 0x1

    .line 685
    if-eq v0, v4, :cond_22

    .line 686
    .line 687
    const/4 v5, 0x4

    .line 688
    :try_start_2
    invoke-virtual {v1, v5}, Lb0/L;->m0(I)V

    .line 689
    .line 690
    .line 691
    :goto_19
    const/4 v7, 0x0

    .line 692
    goto :goto_1b

    .line 693
    :catchall_0
    move-exception v0

    .line 694
    :goto_1a
    move-object/from16 v20, v11

    .line 695
    .line 696
    move-object v11, v2

    .line 697
    move-object/from16 v2, v20

    .line 698
    .line 699
    move/from16 v20, v4

    .line 700
    .line 701
    move/from16 v24, v5

    .line 702
    .line 703
    move-wide/from16 v22, v12

    .line 704
    .line 705
    const/4 v12, 0x0

    .line 706
    goto/16 :goto_30

    .line 707
    .line 708
    :cond_22
    const/4 v5, 0x4

    .line 709
    goto :goto_19

    .line 710
    :goto_1b
    invoke-virtual {v1, v7, v7, v7, v4}, Lb0/L;->O(ZZZZ)V

    .line 711
    .line 712
    .line 713
    goto :goto_1c

    .line 714
    :catchall_1
    move-exception v0

    .line 715
    const/4 v4, 0x1

    .line 716
    const/4 v5, 0x4

    .line 717
    goto :goto_1a

    .line 718
    :cond_23
    const/4 v4, 0x1

    .line 719
    const/4 v5, 0x4

    .line 720
    :goto_1c
    iget-object v0, v1, Lb0/L;->k:[Lb0/m0;

    .line 721
    .line 722
    array-length v7, v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 723
    const/4 v8, 0x0

    .line 724
    :goto_1d
    if-ge v8, v7, :cond_26

    .line 725
    .line 726
    :try_start_3
    aget-object v9, v0, v8

    .line 727
    .line 728
    iget-object v3, v9, Lb0/m0;->a:Lb0/a;

    .line 729
    .line 730
    iget-object v4, v3, Lb0/a;->z:LU/T;

    .line 731
    .line 732
    invoke-static {v4, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 733
    .line 734
    .line 735
    move-result v4

    .line 736
    if-nez v4, :cond_24

    .line 737
    .line 738
    iput-object v2, v3, Lb0/a;->z:LU/T;

    .line 739
    .line 740
    invoke-virtual {v3}, Lb0/a;->x()V

    .line 741
    .line 742
    .line 743
    :cond_24
    iget-object v3, v9, Lb0/m0;->c:Lb0/a;

    .line 744
    .line 745
    if-eqz v3, :cond_25

    .line 746
    .line 747
    iget-object v4, v3, Lb0/a;->z:LU/T;

    .line 748
    .line 749
    invoke-static {v4, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 750
    .line 751
    .line 752
    move-result v4

    .line 753
    if-nez v4, :cond_25

    .line 754
    .line 755
    iput-object v2, v3, Lb0/a;->z:LU/T;

    .line 756
    .line 757
    invoke-virtual {v3}, Lb0/a;->x()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 758
    .line 759
    .line 760
    :cond_25
    add-int/lit8 v8, v8, 0x1

    .line 761
    .line 762
    const/4 v4, 0x1

    .line 763
    goto :goto_1d

    .line 764
    :goto_1e
    move-object/from16 v20, v11

    .line 765
    .line 766
    move-object v11, v2

    .line 767
    move-object/from16 v2, v20

    .line 768
    .line 769
    move/from16 v24, v5

    .line 770
    .line 771
    move-wide/from16 v22, v12

    .line 772
    .line 773
    const/4 v12, 0x0

    .line 774
    const/16 v20, 0x1

    .line 775
    .line 776
    goto/16 :goto_30

    .line 777
    .line 778
    :catchall_2
    move-exception v0

    .line 779
    goto :goto_1e

    .line 780
    :cond_26
    if-nez v25, :cond_2c

    .line 781
    .line 782
    :try_start_4
    iget-object v0, v1, Lb0/L;->B:Lb0/U;

    .line 783
    .line 784
    iget-object v0, v0, Lb0/U;->j:Lb0/S;

    .line 785
    .line 786
    if-nez v0, :cond_27

    .line 787
    .line 788
    move-wide/from16 v6, v22

    .line 789
    .line 790
    goto :goto_1f

    .line 791
    :cond_27
    invoke-virtual {v1, v0}, Lb0/L;->m(Lb0/S;)J

    .line 792
    .line 793
    .line 794
    move-result-wide v3

    .line 795
    move-wide v6, v3

    .line 796
    :goto_1f
    invoke-virtual {v1}, Lb0/L;->d()Z

    .line 797
    .line 798
    .line 799
    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_7

    .line 800
    if-eqz v0, :cond_29

    .line 801
    .line 802
    :try_start_5
    iget-object v0, v1, Lb0/L;->B:Lb0/U;

    .line 803
    .line 804
    iget-object v0, v0, Lb0/U;->k:Lb0/S;

    .line 805
    .line 806
    if-nez v0, :cond_28

    .line 807
    .line 808
    goto :goto_20

    .line 809
    :cond_28
    invoke-virtual {v1, v0}, Lb0/L;->m(Lb0/S;)J

    .line 810
    .line 811
    .line 812
    move-result-wide v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 813
    move-wide v8, v3

    .line 814
    goto :goto_21

    .line 815
    :cond_29
    :goto_20
    move-wide/from16 v8, v22

    .line 816
    .line 817
    :goto_21
    :try_start_6
    iget-object v2, v1, Lb0/L;->B:Lb0/U;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 818
    .line 819
    move v3, v5

    .line 820
    :try_start_7
    iget-wide v4, v1, Lb0/L;->g0:J
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 821
    .line 822
    move/from16 v24, v3

    .line 823
    .line 824
    move-wide/from16 v22, v12

    .line 825
    .line 826
    const/4 v12, 0x0

    .line 827
    const/16 v20, 0x1

    .line 828
    .line 829
    move-object/from16 v3, p1

    .line 830
    .line 831
    :try_start_8
    invoke-virtual/range {v2 .. v9}, Lb0/U;->s(LU/T;JJJ)I

    .line 832
    .line 833
    .line 834
    move-result v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 835
    move-object v8, v3

    .line 836
    and-int/lit8 v2, v0, 0x1

    .line 837
    .line 838
    if-eqz v2, :cond_2a

    .line 839
    .line 840
    const/4 v7, 0x0

    .line 841
    :try_start_9
    invoke-virtual {v1, v7}, Lb0/L;->V(Z)V

    .line 842
    .line 843
    .line 844
    goto :goto_24

    .line 845
    :catchall_3
    move-exception v0

    .line 846
    :goto_22
    move-object v2, v11

    .line 847
    :goto_23
    move-object v11, v8

    .line 848
    goto/16 :goto_30

    .line 849
    .line 850
    :cond_2a
    const/16 v21, 0x2

    .line 851
    .line 852
    and-int/lit8 v0, v0, 0x2

    .line 853
    .line 854
    if-eqz v0, :cond_2b

    .line 855
    .line 856
    invoke-virtual {v1}, Lb0/L;->g()V

    .line 857
    .line 858
    .line 859
    :cond_2b
    :goto_24
    move-object v2, v11

    .line 860
    goto/16 :goto_2a

    .line 861
    .line 862
    :catchall_4
    move-exception v0

    .line 863
    move-object v8, v3

    .line 864
    goto :goto_22

    .line 865
    :catchall_5
    move-exception v0

    .line 866
    move-object/from16 v8, p1

    .line 867
    .line 868
    move/from16 v24, v3

    .line 869
    .line 870
    :goto_25
    move-wide/from16 v22, v12

    .line 871
    .line 872
    const/4 v12, 0x0

    .line 873
    const/16 v20, 0x1

    .line 874
    .line 875
    goto :goto_22

    .line 876
    :catchall_6
    move-exception v0

    .line 877
    move-object/from16 v8, p1

    .line 878
    .line 879
    :goto_26
    move/from16 v24, v5

    .line 880
    .line 881
    goto :goto_25

    .line 882
    :catchall_7
    move-exception v0

    .line 883
    move-object v8, v2

    .line 884
    goto :goto_26

    .line 885
    :cond_2c
    move-object v8, v2

    .line 886
    move/from16 v24, v5

    .line 887
    .line 888
    move-wide/from16 v22, v12

    .line 889
    .line 890
    const/4 v12, 0x0

    .line 891
    const/16 v20, 0x1

    .line 892
    .line 893
    invoke-virtual {v8}, LU/T;->p()Z

    .line 894
    .line 895
    .line 896
    move-result v0

    .line 897
    if-nez v0, :cond_2b

    .line 898
    .line 899
    iget-object v0, v1, Lb0/L;->B:Lb0/U;

    .line 900
    .line 901
    iget-object v0, v0, Lb0/U;->i:Lb0/S;

    .line 902
    .line 903
    :goto_27
    if-eqz v0, :cond_2e

    .line 904
    .line 905
    iget-object v2, v0, Lb0/S;->g:Lb0/T;

    .line 906
    .line 907
    iget-object v2, v2, Lb0/T;->a:Lr0/B;

    .line 908
    .line 909
    invoke-virtual {v2, v11}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 910
    .line 911
    .line 912
    move-result v2

    .line 913
    if-eqz v2, :cond_2d

    .line 914
    .line 915
    iget-object v2, v1, Lb0/L;->B:Lb0/U;

    .line 916
    .line 917
    iget-object v3, v0, Lb0/S;->g:Lb0/T;

    .line 918
    .line 919
    invoke-virtual {v2, v8, v3}, Lb0/U;->h(LU/T;Lb0/T;)Lb0/T;

    .line 920
    .line 921
    .line 922
    move-result-object v2

    .line 923
    iput-object v2, v0, Lb0/S;->g:Lb0/T;

    .line 924
    .line 925
    invoke-virtual {v0}, Lb0/S;->k()V

    .line 926
    .line 927
    .line 928
    :cond_2d
    iget-object v0, v0, Lb0/S;->m:Lb0/S;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 929
    .line 930
    goto :goto_27

    .line 931
    :cond_2e
    :try_start_a
    iget-object v0, v1, Lb0/L;->B:Lb0/U;

    .line 932
    .line 933
    iget-object v2, v0, Lb0/U;->i:Lb0/S;

    .line 934
    .line 935
    iget-object v0, v0, Lb0/U;->j:Lb0/S;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_9

    .line 936
    .line 937
    if-eq v2, v0, :cond_2f

    .line 938
    .line 939
    move/from16 v5, v20

    .line 940
    .line 941
    :goto_28
    move-object v2, v11

    .line 942
    move-wide v3, v14

    .line 943
    goto :goto_29

    .line 944
    :cond_2f
    const/4 v5, 0x0

    .line 945
    goto :goto_28

    .line 946
    :goto_29
    :try_start_b
    invoke-virtual/range {v1 .. v6}, Lb0/L;->X(Lr0/B;JZZ)J

    .line 947
    .line 948
    .line 949
    move-result-wide v14
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    .line 950
    goto :goto_2a

    .line 951
    :catchall_8
    move-exception v0

    .line 952
    move-wide v14, v3

    .line 953
    goto :goto_23

    .line 954
    :catchall_9
    move-exception v0

    .line 955
    goto :goto_22

    .line 956
    :goto_2a
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 957
    .line 958
    iget-object v4, v0, Lb0/e0;->a:LU/T;

    .line 959
    .line 960
    iget-object v5, v0, Lb0/e0;->b:Lr0/B;

    .line 961
    .line 962
    iget-boolean v0, v10, Lb0/J;->f:Z

    .line 963
    .line 964
    if-eqz v0, :cond_30

    .line 965
    .line 966
    move-wide v6, v14

    .line 967
    goto :goto_2b

    .line 968
    :cond_30
    move-wide/from16 v6, v16

    .line 969
    .line 970
    :goto_2b
    const/4 v8, 0x0

    .line 971
    move-object v3, v2

    .line 972
    move-object/from16 v2, p1

    .line 973
    .line 974
    invoke-virtual/range {v1 .. v8}, Lb0/L;->B0(LU/T;Lr0/B;LU/T;Lr0/B;JZ)V

    .line 975
    .line 976
    .line 977
    move-object v11, v2

    .line 978
    move-object v2, v3

    .line 979
    if-nez v25, :cond_31

    .line 980
    .line 981
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 982
    .line 983
    iget-wide v3, v0, Lb0/e0;->c:J

    .line 984
    .line 985
    cmp-long v0, v22, v3

    .line 986
    .line 987
    if-eqz v0, :cond_35

    .line 988
    .line 989
    :cond_31
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 990
    .line 991
    iget-object v3, v0, Lb0/e0;->b:Lr0/B;

    .line 992
    .line 993
    iget-object v3, v3, Lr0/B;->a:Ljava/lang/Object;

    .line 994
    .line 995
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 996
    .line 997
    if-eqz v25, :cond_32

    .line 998
    .line 999
    if-eqz p2, :cond_32

    .line 1000
    .line 1001
    invoke-virtual {v0}, LU/T;->p()Z

    .line 1002
    .line 1003
    .line 1004
    move-result v4

    .line 1005
    if-nez v4, :cond_32

    .line 1006
    .line 1007
    iget-object v4, v1, Lb0/L;->v:LU/Q;

    .line 1008
    .line 1009
    invoke-virtual {v0, v3, v4}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v0

    .line 1013
    iget-boolean v0, v0, LU/Q;->f:Z

    .line 1014
    .line 1015
    if-nez v0, :cond_32

    .line 1016
    .line 1017
    move/from16 v9, v20

    .line 1018
    .line 1019
    goto :goto_2c

    .line 1020
    :cond_32
    const/4 v9, 0x0

    .line 1021
    :goto_2c
    if-eqz v9, :cond_33

    .line 1022
    .line 1023
    move-wide v7, v14

    .line 1024
    goto :goto_2d

    .line 1025
    :cond_33
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 1026
    .line 1027
    iget-wide v4, v0, Lb0/e0;->d:J

    .line 1028
    .line 1029
    move-wide v7, v4

    .line 1030
    :goto_2d
    invoke-virtual {v11, v3}, LU/T;->b(Ljava/lang/Object;)I

    .line 1031
    .line 1032
    .line 1033
    move-result v0

    .line 1034
    const/4 v3, -0x1

    .line 1035
    if-ne v0, v3, :cond_34

    .line 1036
    .line 1037
    move/from16 v10, v24

    .line 1038
    .line 1039
    :goto_2e
    move-wide v3, v14

    .line 1040
    move-wide/from16 v5, v22

    .line 1041
    .line 1042
    goto :goto_2f

    .line 1043
    :cond_34
    move/from16 v10, v26

    .line 1044
    .line 1045
    goto :goto_2e

    .line 1046
    :goto_2f
    invoke-virtual/range {v1 .. v10}, Lb0/L;->y(Lr0/B;JJJZI)Lb0/e0;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v0

    .line 1050
    iput-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 1051
    .line 1052
    :cond_35
    invoke-virtual {v1}, Lb0/L;->P()V

    .line 1053
    .line 1054
    .line 1055
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 1056
    .line 1057
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 1058
    .line 1059
    invoke-virtual {v1, v11, v0}, Lb0/L;->R(LU/T;LU/T;)V

    .line 1060
    .line 1061
    .line 1062
    iget-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 1063
    .line 1064
    invoke-virtual {v0, v11}, Lb0/e0;->j(LU/T;)Lb0/e0;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v0

    .line 1068
    iput-object v0, v1, Lb0/L;->R:Lb0/e0;

    .line 1069
    .line 1070
    invoke-virtual {v11}, LU/T;->p()Z

    .line 1071
    .line 1072
    .line 1073
    move-result v0

    .line 1074
    if-nez v0, :cond_36

    .line 1075
    .line 1076
    iput-object v12, v1, Lb0/L;->f0:Lb0/K;

    .line 1077
    .line 1078
    :cond_36
    const/4 v7, 0x0

    .line 1079
    invoke-virtual {v1, v7}, Lb0/L;->u(Z)V

    .line 1080
    .line 1081
    .line 1082
    iget-object v0, v1, Lb0/L;->r:LX/D;

    .line 1083
    .line 1084
    const/4 v5, 0x2

    .line 1085
    invoke-virtual {v0, v5}, LX/D;->e(I)Z

    .line 1086
    .line 1087
    .line 1088
    return-void

    .line 1089
    :catchall_a
    move-exception v0

    .line 1090
    move-object/from16 v20, v11

    .line 1091
    .line 1092
    move-object v11, v2

    .line 1093
    move-object/from16 v2, v20

    .line 1094
    .line 1095
    move-wide/from16 v22, v12

    .line 1096
    .line 1097
    const/4 v12, 0x0

    .line 1098
    const/16 v20, 0x1

    .line 1099
    .line 1100
    const/16 v24, 0x4

    .line 1101
    .line 1102
    :goto_30
    iget-object v3, v1, Lb0/L;->R:Lb0/e0;

    .line 1103
    .line 1104
    iget-object v4, v3, Lb0/e0;->a:LU/T;

    .line 1105
    .line 1106
    iget-object v5, v3, Lb0/e0;->b:Lr0/B;

    .line 1107
    .line 1108
    iget-boolean v3, v10, Lb0/J;->f:Z

    .line 1109
    .line 1110
    if-eqz v3, :cond_37

    .line 1111
    .line 1112
    move-wide v6, v14

    .line 1113
    goto :goto_31

    .line 1114
    :cond_37
    move-wide/from16 v6, v16

    .line 1115
    .line 1116
    :goto_31
    const/4 v8, 0x0

    .line 1117
    move-object v3, v2

    .line 1118
    move-object v2, v11

    .line 1119
    invoke-virtual/range {v1 .. v8}, Lb0/L;->B0(LU/T;Lr0/B;LU/T;Lr0/B;JZ)V

    .line 1120
    .line 1121
    .line 1122
    move-object v2, v3

    .line 1123
    if-nez v25, :cond_38

    .line 1124
    .line 1125
    iget-object v3, v1, Lb0/L;->R:Lb0/e0;

    .line 1126
    .line 1127
    iget-wide v3, v3, Lb0/e0;->c:J

    .line 1128
    .line 1129
    cmp-long v3, v22, v3

    .line 1130
    .line 1131
    if-eqz v3, :cond_3c

    .line 1132
    .line 1133
    :cond_38
    iget-object v3, v1, Lb0/L;->R:Lb0/e0;

    .line 1134
    .line 1135
    iget-object v4, v3, Lb0/e0;->b:Lr0/B;

    .line 1136
    .line 1137
    iget-object v4, v4, Lr0/B;->a:Ljava/lang/Object;

    .line 1138
    .line 1139
    iget-object v3, v3, Lb0/e0;->a:LU/T;

    .line 1140
    .line 1141
    if-eqz v25, :cond_39

    .line 1142
    .line 1143
    if-eqz p2, :cond_39

    .line 1144
    .line 1145
    invoke-virtual {v3}, LU/T;->p()Z

    .line 1146
    .line 1147
    .line 1148
    move-result v5

    .line 1149
    if-nez v5, :cond_39

    .line 1150
    .line 1151
    iget-object v5, v1, Lb0/L;->v:LU/Q;

    .line 1152
    .line 1153
    invoke-virtual {v3, v4, v5}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v3

    .line 1157
    iget-boolean v3, v3, LU/Q;->f:Z

    .line 1158
    .line 1159
    if-nez v3, :cond_39

    .line 1160
    .line 1161
    move/from16 v9, v20

    .line 1162
    .line 1163
    goto :goto_32

    .line 1164
    :cond_39
    const/4 v9, 0x0

    .line 1165
    :goto_32
    if-eqz v9, :cond_3a

    .line 1166
    .line 1167
    move-wide v7, v14

    .line 1168
    goto :goto_33

    .line 1169
    :cond_3a
    iget-object v3, v1, Lb0/L;->R:Lb0/e0;

    .line 1170
    .line 1171
    iget-wide v5, v3, Lb0/e0;->d:J

    .line 1172
    .line 1173
    move-wide v7, v5

    .line 1174
    :goto_33
    invoke-virtual {v11, v4}, LU/T;->b(Ljava/lang/Object;)I

    .line 1175
    .line 1176
    .line 1177
    move-result v3

    .line 1178
    const/4 v4, -0x1

    .line 1179
    if-ne v3, v4, :cond_3b

    .line 1180
    .line 1181
    move/from16 v10, v24

    .line 1182
    .line 1183
    :goto_34
    move-wide v3, v14

    .line 1184
    move-wide/from16 v5, v22

    .line 1185
    .line 1186
    goto :goto_35

    .line 1187
    :cond_3b
    move/from16 v10, v26

    .line 1188
    .line 1189
    goto :goto_34

    .line 1190
    :goto_35
    invoke-virtual/range {v1 .. v10}, Lb0/L;->y(Lr0/B;JJJZI)Lb0/e0;

    .line 1191
    .line 1192
    .line 1193
    move-result-object v2

    .line 1194
    iput-object v2, v1, Lb0/L;->R:Lb0/e0;

    .line 1195
    .line 1196
    :cond_3c
    invoke-virtual {v1}, Lb0/L;->P()V

    .line 1197
    .line 1198
    .line 1199
    iget-object v2, v1, Lb0/L;->R:Lb0/e0;

    .line 1200
    .line 1201
    iget-object v2, v2, Lb0/e0;->a:LU/T;

    .line 1202
    .line 1203
    invoke-virtual {v1, v11, v2}, Lb0/L;->R(LU/T;LU/T;)V

    .line 1204
    .line 1205
    .line 1206
    iget-object v2, v1, Lb0/L;->R:Lb0/e0;

    .line 1207
    .line 1208
    invoke-virtual {v2, v11}, Lb0/e0;->j(LU/T;)Lb0/e0;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v2

    .line 1212
    iput-object v2, v1, Lb0/L;->R:Lb0/e0;

    .line 1213
    .line 1214
    invoke-virtual {v11}, LU/T;->p()Z

    .line 1215
    .line 1216
    .line 1217
    move-result v2

    .line 1218
    if-nez v2, :cond_3d

    .line 1219
    .line 1220
    iput-object v12, v1, Lb0/L;->f0:Lb0/K;

    .line 1221
    .line 1222
    :cond_3d
    const/4 v7, 0x0

    .line 1223
    invoke-virtual {v1, v7}, Lb0/L;->u(Z)V

    .line 1224
    .line 1225
    .line 1226
    iget-object v2, v1, Lb0/L;->r:LX/D;

    .line 1227
    .line 1228
    const/4 v5, 0x2

    .line 1229
    invoke-virtual {v2, v5}, LX/D;->e(I)Z

    .line 1230
    .line 1231
    .line 1232
    throw v0
.end method

.method public final v0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/U;->l:Lb0/S;

    .line 4
    .line 5
    iget-boolean v1, p0, Lb0/L;->Y:Z

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lb0/S;->a:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {v0}, Lr0/e0;->c()Z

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
    const/4 v0, 0x0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 23
    :goto_1
    iget-object v1, p0, Lb0/L;->R:Lb0/e0;

    .line 24
    .line 25
    iget-boolean v2, v1, Lb0/e0;->g:Z

    .line 26
    .line 27
    if-eq v0, v2, :cond_2

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Lb0/e0;->b(Z)Lb0/e0;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method public final w(Lr0/z;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v1, v0, Lb0/U;->l:Lb0/S;

    .line 4
    .line 5
    iget-object v2, p0, Lb0/L;->x:LX2/h;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    iget-object v4, v1, Lb0/S;->a:Ljava/lang/Object;

    .line 11
    .line 12
    if-ne v4, p1, :cond_2

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-boolean p1, v1, Lb0/S;->e:Z

    .line 18
    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2}, LX2/h;->d()LU/J;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget p1, p1, LU/J;->a:F

    .line 26
    .line 27
    iget-object v2, p0, Lb0/L;->R:Lb0/e0;

    .line 28
    .line 29
    iget-object v4, v2, Lb0/e0;->a:LU/T;

    .line 30
    .line 31
    iget-boolean v2, v2, Lb0/e0;->l:Z

    .line 32
    .line 33
    invoke-virtual {v1, p1, v4, v2}, Lb0/S;->f(FLU/T;Z)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object p1, v1, Lb0/S;->g:Lb0/T;

    .line 37
    .line 38
    iget-object p1, p1, Lb0/T;->a:Lr0/B;

    .line 39
    .line 40
    iget-object v2, v1, Lb0/S;->o:Lu0/v;

    .line 41
    .line 42
    invoke-virtual {p0, p1, v2}, Lb0/L;->w0(Lr0/B;Lu0/v;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, v0, Lb0/U;->i:Lb0/S;

    .line 46
    .line 47
    if-ne v1, p1, :cond_1

    .line 48
    .line 49
    iget-object p1, v1, Lb0/S;->g:Lb0/T;

    .line 50
    .line 51
    iget-wide v4, p1, Lb0/T;->b:J

    .line 52
    .line 53
    invoke-virtual {p0, v4, v5, v3}, Lb0/L;->Q(JZ)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lb0/L;->k:[Lb0/m0;

    .line 57
    .line 58
    array-length p1, p1

    .line 59
    new-array p1, p1, [Z

    .line 60
    .line 61
    iget-object v0, v0, Lb0/U;->j:Lb0/S;

    .line 62
    .line 63
    invoke-virtual {v0}, Lb0/S;->e()J

    .line 64
    .line 65
    .line 66
    move-result-wide v4

    .line 67
    invoke-virtual {p0, p1, v4, v5}, Lb0/L;->k([ZJ)V

    .line 68
    .line 69
    .line 70
    iput-boolean v3, v1, Lb0/S;->h:Z

    .line 71
    .line 72
    iget-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 73
    .line 74
    iget-object v3, p1, Lb0/e0;->b:Lr0/B;

    .line 75
    .line 76
    iget-object v0, v1, Lb0/S;->g:Lb0/T;

    .line 77
    .line 78
    iget-wide v4, v0, Lb0/T;->b:J

    .line 79
    .line 80
    iget-wide v6, p1, Lb0/e0;->c:J

    .line 81
    .line 82
    const/4 v10, 0x0

    .line 83
    const/4 v11, 0x5

    .line 84
    move-wide v8, v4

    .line 85
    move-object v2, p0

    .line 86
    invoke-virtual/range {v2 .. v11}, Lb0/L;->y(Lr0/B;JJJZI)Lb0/e0;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    move-object v1, v2

    .line 91
    iput-object p1, v1, Lb0/L;->R:Lb0/e0;

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    move-object v1, p0

    .line 95
    :goto_0
    invoke-virtual {p0}, Lb0/L;->C()V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_2
    move-object v1, p0

    .line 100
    const/4 v4, 0x0

    .line 101
    :goto_1
    iget-object v5, v0, Lb0/U;->q:Ljava/util/ArrayList;

    .line 102
    .line 103
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    if-ge v4, v5, :cond_4

    .line 108
    .line 109
    iget-object v5, v0, Lb0/U;->q:Ljava/util/ArrayList;

    .line 110
    .line 111
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    check-cast v5, Lb0/S;

    .line 116
    .line 117
    iget-object v6, v5, Lb0/S;->a:Ljava/lang/Object;

    .line 118
    .line 119
    if-ne v6, p1, :cond_3

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_4
    const/4 v5, 0x0

    .line 126
    :goto_2
    if-eqz v5, :cond_5

    .line 127
    .line 128
    iget-boolean v4, v5, Lb0/S;->e:Z

    .line 129
    .line 130
    xor-int/2addr v3, v4

    .line 131
    invoke-static {v3}, La/a;->u(Z)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2}, LX2/h;->d()LU/J;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    iget v2, v2, LU/J;->a:F

    .line 139
    .line 140
    iget-object v3, v1, Lb0/L;->R:Lb0/e0;

    .line 141
    .line 142
    iget-object v4, v3, Lb0/e0;->a:LU/T;

    .line 143
    .line 144
    iget-boolean v3, v3, Lb0/e0;->l:Z

    .line 145
    .line 146
    invoke-virtual {v5, v2, v4, v3}, Lb0/S;->f(FLU/T;Z)V

    .line 147
    .line 148
    .line 149
    iget-object v0, v0, Lb0/U;->m:Lb0/S;

    .line 150
    .line 151
    if-eqz v0, :cond_5

    .line 152
    .line 153
    iget-object v0, v0, Lb0/S;->a:Ljava/lang/Object;

    .line 154
    .line 155
    if-ne v0, p1, :cond_5

    .line 156
    .line 157
    invoke-virtual {p0}, Lb0/L;->D()V

    .line 158
    .line 159
    .line 160
    :cond_5
    return-void
.end method

.method public final w0(Lr0/B;Lu0/v;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lb0/L;->B:Lb0/U;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/U;->l:Lb0/S;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lb0/S;->d()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual {p0, v1, v2}, Lb0/L;->o(J)J

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lb0/L;->R:Lb0/e0;

    .line 16
    .line 17
    iget-object v1, v1, Lb0/e0;->a:LU/T;

    .line 18
    .line 19
    iget-object v0, v0, Lb0/S;->g:Lb0/T;

    .line 20
    .line 21
    iget-object v0, v0, Lb0/T;->a:Lr0/B;

    .line 22
    .line 23
    invoke-virtual {p0, v1, v0}, Lb0/L;->r0(LU/T;Lr0/B;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lb0/L;->D:Lb0/e;

    .line 30
    .line 31
    iget-wide v0, v0, Lb0/e;->h:J

    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, Lb0/L;->R:Lb0/e0;

    .line 34
    .line 35
    iget-object v0, v0, Lb0/e0;->a:LU/T;

    .line 36
    .line 37
    iget-object v1, p0, Lb0/L;->x:LX2/h;

    .line 38
    .line 39
    invoke-virtual {v1}, LX2/h;->d()LU/J;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget v1, v1, LU/J;->a:F

    .line 44
    .line 45
    iget-object v1, p0, Lb0/L;->R:Lb0/e0;

    .line 46
    .line 47
    iget-boolean v1, v1, Lb0/e0;->l:Z

    .line 48
    .line 49
    iget-object p2, p2, Lu0/v;->c:[Lu0/r;

    .line 50
    .line 51
    iget-object v1, p0, Lb0/L;->p:Lb0/N;

    .line 52
    .line 53
    check-cast v1, Lb0/g;

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    iget-object v2, v1, Lb0/g;->o:Lv2/f0;

    .line 59
    .line 60
    iget-object v3, p0, Lb0/L;->F:Lc0/m;

    .line 61
    .line 62
    iget-object v4, v3, Lc0/m;->a:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v2, v4}, Lv2/f0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    check-cast v2, Ljava/lang/Integer;

    .line 69
    .line 70
    const/4 v4, -0x1

    .line 71
    if-eqz v2, :cond_1

    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eq v5, v4, :cond_1

    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    goto :goto_0

    .line 84
    :cond_1
    iget v2, v1, Lb0/g;->l:I

    .line 85
    .line 86
    :goto_0
    iget-object v5, v1, Lb0/g;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 87
    .line 88
    invoke-virtual {v5, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    check-cast v3, Lb0/f;

    .line 93
    .line 94
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    if-ne v2, v4, :cond_8

    .line 98
    .line 99
    iget-object p1, p1, Lr0/B;->a:Ljava/lang/Object;

    .line 100
    .line 101
    iget-object v2, v1, Lb0/g;->b:LU/Q;

    .line 102
    .line 103
    invoke-virtual {v0, p1, v2}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget p1, p1, LU/Q;->c:I

    .line 108
    .line 109
    iget-object v2, v1, Lb0/g;->a:LU/S;

    .line 110
    .line 111
    const-wide/16 v4, 0x0

    .line 112
    .line 113
    invoke-virtual {v0, p1, v2, v4, v5}, LU/T;->m(ILU/S;J)LU/S;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    iget-object p1, p1, LU/S;->c:LU/A;

    .line 118
    .line 119
    iget-object p1, p1, LU/A;->b:LU/x;

    .line 120
    .line 121
    const/4 v0, 0x0

    .line 122
    if-nez p1, :cond_3

    .line 123
    .line 124
    :cond_2
    move p1, v0

    .line 125
    goto :goto_1

    .line 126
    :cond_3
    iget-object p1, p1, LU/x;->a:Landroid/net/Uri;

    .line 127
    .line 128
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-nez v2, :cond_4

    .line 137
    .line 138
    sget-object v2, Lb0/g;->r:Lv2/a0;

    .line 139
    .line 140
    invoke-virtual {v2, p1}, Lv2/I;->contains(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-eqz p1, :cond_2

    .line 145
    .line 146
    :cond_4
    const/4 p1, 0x1

    .line 147
    :goto_1
    array-length v2, p2

    .line 148
    move v4, v0

    .line 149
    move v5, v4

    .line 150
    :goto_2
    const/high16 v6, 0xc80000

    .line 151
    .line 152
    if-ge v4, v2, :cond_7

    .line 153
    .line 154
    aget-object v7, p2, v4

    .line 155
    .line 156
    if-eqz v7, :cond_6

    .line 157
    .line 158
    invoke-interface {v7}, Lu0/r;->j()LU/U;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    iget v7, v7, LU/U;->c:I

    .line 163
    .line 164
    const/high16 v8, 0x20000

    .line 165
    .line 166
    packed-switch v7, :pswitch_data_0

    .line 167
    .line 168
    .line 169
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 170
    .line 171
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 172
    .line 173
    .line 174
    throw p1

    .line 175
    :pswitch_0
    move v6, v8

    .line 176
    goto :goto_3

    .line 177
    :pswitch_1
    const/high16 v6, 0x1900000

    .line 178
    .line 179
    goto :goto_3

    .line 180
    :pswitch_2
    if-eqz p1, :cond_5

    .line 181
    .line 182
    const/high16 v6, 0x12c0000

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_5
    const/high16 v6, 0x7d00000

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :pswitch_3
    const/high16 v6, 0x89a0000

    .line 189
    .line 190
    goto :goto_3

    .line 191
    :pswitch_4
    move v6, v0

    .line 192
    :goto_3
    :pswitch_5
    add-int/2addr v5, v6

    .line 193
    :cond_6
    add-int/lit8 v4, v4, 0x1

    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_7
    const/high16 p1, 0xc880000

    .line 197
    .line 198
    invoke-static {v5, v6, p1}, LX/G;->j(III)I

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    :cond_8
    iput v2, v3, Lb0/f;->c:I

    .line 203
    .line 204
    invoke-virtual {v1}, Lb0/g;->c()V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    nop

    .line 209
    :pswitch_data_0
    .packed-switch -0x2
        :pswitch_4
        :pswitch_5
        :pswitch_3
        :pswitch_5
        :pswitch_2
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final x(LU/J;FZZ)V
    .locals 4

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    iget-object p3, p0, Lb0/L;->S:Lb0/I;

    .line 6
    .line 7
    const/4 p4, 0x1

    .line 8
    invoke-virtual {p3, p4}, Lb0/I;->c(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p3, p0, Lb0/L;->R:Lb0/e0;

    .line 12
    .line 13
    invoke-virtual {p3, p1}, Lb0/e0;->g(LU/J;)Lb0/e0;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    iput-object p3, p0, Lb0/L;->R:Lb0/e0;

    .line 18
    .line 19
    :cond_1
    iget p3, p1, LU/J;->a:F

    .line 20
    .line 21
    iget-object p4, p0, Lb0/L;->B:Lb0/U;

    .line 22
    .line 23
    iget-object p4, p4, Lb0/U;->i:Lb0/S;

    .line 24
    .line 25
    :goto_0
    const/4 v0, 0x0

    .line 26
    if-eqz p4, :cond_4

    .line 27
    .line 28
    iget-object v1, p4, Lb0/S;->o:Lu0/v;

    .line 29
    .line 30
    iget-object v1, v1, Lu0/v;->c:[Lu0/r;

    .line 31
    .line 32
    array-length v2, v1

    .line 33
    :goto_1
    if-ge v0, v2, :cond_3

    .line 34
    .line 35
    aget-object v3, v1, v0

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-interface {v3, p3}, Lu0/r;->n(F)V

    .line 40
    .line 41
    .line 42
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    iget-object p4, p4, Lb0/S;->m:Lb0/S;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    iget-object p3, p0, Lb0/L;->k:[Lb0/m0;

    .line 49
    .line 50
    array-length p4, p3

    .line 51
    :goto_2
    if-ge v0, p4, :cond_6

    .line 52
    .line 53
    aget-object v1, p3, v0

    .line 54
    .line 55
    iget v2, p1, LU/J;->a:F

    .line 56
    .line 57
    iget-object v3, v1, Lb0/m0;->a:Lb0/a;

    .line 58
    .line 59
    invoke-virtual {v3, p2, v2}, Lb0/a;->C(FF)V

    .line 60
    .line 61
    .line 62
    iget-object v1, v1, Lb0/m0;->c:Lb0/a;

    .line 63
    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {v1, p2, v2}, Lb0/a;->C(FF)V

    .line 67
    .line 68
    .line 69
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_6
    return-void
.end method

.method public final x0(IILjava/util/List;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lb0/L;->S:Lb0/I;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lb0/I;->c(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lb0/L;->C:Lb0/d0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v2, v0, Lb0/d0;->b:Ljava/util/ArrayList;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    if-ltz p1, :cond_0

    .line 16
    .line 17
    if-gt p1, p2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-gt p2, v4, :cond_0

    .line 24
    .line 25
    move v4, v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v4, v3

    .line 28
    :goto_0
    invoke-static {v4}, La/a;->i(Z)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    sub-int v5, p2, p1

    .line 36
    .line 37
    if-ne v4, v5, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v1, v3

    .line 41
    :goto_1
    invoke-static {v1}, La/a;->i(Z)V

    .line 42
    .line 43
    .line 44
    move v1, p1

    .line 45
    :goto_2
    if-ge v1, p2, :cond_2

    .line 46
    .line 47
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Lb0/c0;

    .line 52
    .line 53
    iget-object v4, v4, Lb0/c0;->a:Lr0/x;

    .line 54
    .line 55
    sub-int v5, v1, p1

    .line 56
    .line 57
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, LU/A;

    .line 62
    .line 63
    invoke-virtual {v4, v5}, Lr0/x;->v(LU/A;)V

    .line 64
    .line 65
    .line 66
    add-int/lit8 v1, v1, 0x1

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    invoke-virtual {v0}, Lb0/d0;->b()LU/T;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p0, p1, v3}, Lb0/L;->v(LU/T;Z)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final y(Lr0/B;JJJZI)Lb0/e0;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-wide/from16 v5, p4

    .line 6
    .line 7
    move/from16 v1, p9

    .line 8
    .line 9
    iget-boolean v3, v0, Lb0/L;->j0:Z

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    if-nez v3, :cond_1

    .line 13
    .line 14
    iget-object v3, v0, Lb0/L;->R:Lb0/e0;

    .line 15
    .line 16
    iget-wide v8, v3, Lb0/e0;->s:J

    .line 17
    .line 18
    cmp-long v3, p2, v8

    .line 19
    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    iget-object v3, v0, Lb0/L;->R:Lb0/e0;

    .line 23
    .line 24
    iget-object v3, v3, Lb0/e0;->b:Lr0/B;

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v3, v7

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    const/4 v3, 0x1

    .line 36
    :goto_1
    iput-boolean v3, v0, Lb0/L;->j0:Z

    .line 37
    .line 38
    invoke-virtual {v0}, Lb0/L;->P()V

    .line 39
    .line 40
    .line 41
    iget-object v3, v0, Lb0/L;->R:Lb0/e0;

    .line 42
    .line 43
    iget-object v8, v3, Lb0/e0;->h:Lr0/k0;

    .line 44
    .line 45
    iget-object v9, v3, Lb0/e0;->i:Lu0/v;

    .line 46
    .line 47
    iget-object v10, v3, Lb0/e0;->j:Ljava/util/List;

    .line 48
    .line 49
    iget-object v11, v0, Lb0/L;->C:Lb0/d0;

    .line 50
    .line 51
    iget-boolean v11, v11, Lb0/d0;->k:Z

    .line 52
    .line 53
    if-eqz v11, :cond_10

    .line 54
    .line 55
    iget-object v3, v0, Lb0/L;->B:Lb0/U;

    .line 56
    .line 57
    iget-object v3, v3, Lb0/U;->i:Lb0/S;

    .line 58
    .line 59
    if-nez v3, :cond_2

    .line 60
    .line 61
    sget-object v8, Lr0/k0;->d:Lr0/k0;

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    iget-object v8, v3, Lb0/S;->n:Lr0/k0;

    .line 65
    .line 66
    :goto_2
    if-nez v3, :cond_3

    .line 67
    .line 68
    iget-object v9, v0, Lb0/L;->o:Lu0/v;

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    iget-object v9, v3, Lb0/S;->o:Lu0/v;

    .line 72
    .line 73
    :goto_3
    iget-object v10, v9, Lu0/v;->c:[Lu0/r;

    .line 74
    .line 75
    new-instance v11, Lv2/F;

    .line 76
    .line 77
    const/4 v12, 0x4

    .line 78
    invoke-direct {v11, v12}, Lv2/C;-><init>(I)V

    .line 79
    .line 80
    .line 81
    array-length v12, v10

    .line 82
    move v13, v7

    .line 83
    move v14, v13

    .line 84
    :goto_4
    if-ge v13, v12, :cond_6

    .line 85
    .line 86
    aget-object v15, v10, v13

    .line 87
    .line 88
    if-eqz v15, :cond_5

    .line 89
    .line 90
    invoke-interface {v15, v7}, Lu0/r;->c(I)LU/p;

    .line 91
    .line 92
    .line 93
    move-result-object v15

    .line 94
    iget-object v15, v15, LU/p;->l:LU/F;

    .line 95
    .line 96
    if-nez v15, :cond_4

    .line 97
    .line 98
    new-instance v15, LU/F;

    .line 99
    .line 100
    new-array v4, v7, [LU/E;

    .line 101
    .line 102
    invoke-direct {v15, v4}, LU/F;-><init>([LU/E;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v11, v15}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_4
    invoke-virtual {v11, v15}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    const/4 v14, 0x1

    .line 113
    :cond_5
    :goto_5
    add-int/lit8 v13, v13, 0x1

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_6
    if-eqz v14, :cond_7

    .line 117
    .line 118
    invoke-virtual {v11}, Lv2/F;->f()Lv2/a0;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    :goto_6
    move-object v10, v4

    .line 123
    goto :goto_7

    .line 124
    :cond_7
    sget-object v4, Lv2/I;->l:Lv2/G;

    .line 125
    .line 126
    sget-object v4, Lv2/a0;->o:Lv2/a0;

    .line 127
    .line 128
    goto :goto_6

    .line 129
    :goto_7
    if-eqz v3, :cond_8

    .line 130
    .line 131
    iget-object v4, v3, Lb0/S;->g:Lb0/T;

    .line 132
    .line 133
    iget-wide v11, v4, Lb0/T;->c:J

    .line 134
    .line 135
    cmp-long v11, v11, v5

    .line 136
    .line 137
    if-eqz v11, :cond_8

    .line 138
    .line 139
    invoke-virtual {v4, v5, v6}, Lb0/T;->a(J)Lb0/T;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    iput-object v4, v3, Lb0/S;->g:Lb0/T;

    .line 144
    .line 145
    :cond_8
    iget-object v3, v0, Lb0/L;->k:[Lb0/m0;

    .line 146
    .line 147
    iget-object v4, v0, Lb0/L;->B:Lb0/U;

    .line 148
    .line 149
    iget-object v11, v4, Lb0/U;->i:Lb0/S;

    .line 150
    .line 151
    iget-object v4, v4, Lb0/U;->j:Lb0/S;

    .line 152
    .line 153
    if-eq v11, v4, :cond_9

    .line 154
    .line 155
    goto :goto_b

    .line 156
    :cond_9
    if-eqz v11, :cond_f

    .line 157
    .line 158
    iget-object v4, v11, Lb0/S;->o:Lu0/v;

    .line 159
    .line 160
    move v11, v7

    .line 161
    move v12, v11

    .line 162
    :goto_8
    array-length v13, v3

    .line 163
    if-ge v11, v13, :cond_c

    .line 164
    .line 165
    invoke-virtual {v4, v11}, Lu0/v;->b(I)Z

    .line 166
    .line 167
    .line 168
    move-result v13

    .line 169
    if-eqz v13, :cond_b

    .line 170
    .line 171
    aget-object v13, v3, v11

    .line 172
    .line 173
    iget-object v13, v13, Lb0/m0;->a:Lb0/a;

    .line 174
    .line 175
    iget v13, v13, Lb0/a;->l:I

    .line 176
    .line 177
    const/4 v14, 0x1

    .line 178
    if-eq v13, v14, :cond_a

    .line 179
    .line 180
    move v14, v7

    .line 181
    goto :goto_9

    .line 182
    :cond_a
    iget-object v13, v4, Lu0/v;->b:[Lb0/l0;

    .line 183
    .line 184
    aget-object v13, v13, v11

    .line 185
    .line 186
    iget v13, v13, Lb0/l0;->a:I

    .line 187
    .line 188
    if-eqz v13, :cond_b

    .line 189
    .line 190
    const/4 v12, 0x1

    .line 191
    :cond_b
    add-int/lit8 v11, v11, 0x1

    .line 192
    .line 193
    goto :goto_8

    .line 194
    :cond_c
    const/4 v14, 0x1

    .line 195
    :goto_9
    if-eqz v12, :cond_d

    .line 196
    .line 197
    if-eqz v14, :cond_d

    .line 198
    .line 199
    const/4 v14, 0x1

    .line 200
    goto :goto_a

    .line 201
    :cond_d
    move v14, v7

    .line 202
    :goto_a
    iget-boolean v3, v0, Lb0/L;->d0:Z

    .line 203
    .line 204
    if-ne v14, v3, :cond_e

    .line 205
    .line 206
    goto :goto_b

    .line 207
    :cond_e
    iput-boolean v14, v0, Lb0/L;->d0:Z

    .line 208
    .line 209
    if-nez v14, :cond_f

    .line 210
    .line 211
    iget-object v3, v0, Lb0/L;->R:Lb0/e0;

    .line 212
    .line 213
    iget-boolean v3, v3, Lb0/e0;->p:Z

    .line 214
    .line 215
    if-eqz v3, :cond_f

    .line 216
    .line 217
    iget-object v3, v0, Lb0/L;->r:LX/D;

    .line 218
    .line 219
    const/4 v4, 0x2

    .line 220
    invoke-virtual {v3, v4}, LX/D;->e(I)Z

    .line 221
    .line 222
    .line 223
    :cond_f
    :goto_b
    move-object v11, v8

    .line 224
    move-object v12, v9

    .line 225
    move-object v13, v10

    .line 226
    goto :goto_c

    .line 227
    :cond_10
    iget-object v3, v3, Lb0/e0;->b:Lr0/B;

    .line 228
    .line 229
    invoke-virtual {v2, v3}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    if-nez v3, :cond_f

    .line 234
    .line 235
    sget-object v8, Lr0/k0;->d:Lr0/k0;

    .line 236
    .line 237
    iget-object v9, v0, Lb0/L;->o:Lu0/v;

    .line 238
    .line 239
    sget-object v10, Lv2/a0;->o:Lv2/a0;

    .line 240
    .line 241
    goto :goto_b

    .line 242
    :goto_c
    if-eqz p8, :cond_13

    .line 243
    .line 244
    iget-object v3, v0, Lb0/L;->S:Lb0/I;

    .line 245
    .line 246
    iget-boolean v4, v3, Lb0/I;->c:Z

    .line 247
    .line 248
    if-eqz v4, :cond_12

    .line 249
    .line 250
    iget v4, v3, Lb0/I;->d:I

    .line 251
    .line 252
    const/4 v8, 0x5

    .line 253
    if-eq v4, v8, :cond_12

    .line 254
    .line 255
    if-ne v1, v8, :cond_11

    .line 256
    .line 257
    const/4 v4, 0x1

    .line 258
    goto :goto_d

    .line 259
    :cond_11
    move v4, v7

    .line 260
    :goto_d
    invoke-static {v4}, La/a;->i(Z)V

    .line 261
    .line 262
    .line 263
    goto :goto_e

    .line 264
    :cond_12
    const/4 v14, 0x1

    .line 265
    iput-boolean v14, v3, Lb0/I;->b:Z

    .line 266
    .line 267
    iput-boolean v14, v3, Lb0/I;->c:Z

    .line 268
    .line 269
    iput v1, v3, Lb0/I;->d:I

    .line 270
    .line 271
    :cond_13
    :goto_e
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 272
    .line 273
    iget-wide v3, v1, Lb0/e0;->q:J

    .line 274
    .line 275
    invoke-virtual {v0, v3, v4}, Lb0/L;->o(J)J

    .line 276
    .line 277
    .line 278
    move-result-wide v9

    .line 279
    move-wide/from16 v3, p2

    .line 280
    .line 281
    move-wide/from16 v7, p6

    .line 282
    .line 283
    invoke-virtual/range {v1 .. v13}, Lb0/e0;->d(Lr0/B;JJJJLr0/k0;Lu0/v;Ljava/util/List;)Lb0/e0;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    return-object v1
.end method

.method public final y0()V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 4
    .line 5
    iget-object v1, v1, Lb0/e0;->a:LU/T;

    .line 6
    .line 7
    invoke-virtual {v1}, LU/T;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_55

    .line 12
    .line 13
    iget-object v1, v0, Lb0/L;->C:Lb0/d0;

    .line 14
    .line 15
    iget-boolean v1, v1, Lb0/d0;->k:Z

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto/16 :goto_33

    .line 20
    .line 21
    :cond_0
    iget-object v1, v0, Lb0/L;->B:Lb0/U;

    .line 22
    .line 23
    iget-wide v2, v0, Lb0/L;->g0:J

    .line 24
    .line 25
    invoke-virtual {v1, v2, v3}, Lb0/U;->m(J)V

    .line 26
    .line 27
    .line 28
    iget-object v1, v0, Lb0/L;->B:Lb0/U;

    .line 29
    .line 30
    iget-object v2, v1, Lb0/U;->l:Lb0/S;

    .line 31
    .line 32
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    const/4 v10, 0x0

    .line 38
    const/4 v11, 0x1

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    iget-object v3, v2, Lb0/S;->g:Lb0/T;

    .line 42
    .line 43
    iget-boolean v3, v3, Lb0/T;->j:Z

    .line 44
    .line 45
    if-nez v3, :cond_1

    .line 46
    .line 47
    invoke-virtual {v2}, Lb0/S;->g()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_1

    .line 52
    .line 53
    iget-object v2, v1, Lb0/U;->l:Lb0/S;

    .line 54
    .line 55
    iget-object v2, v2, Lb0/S;->g:Lb0/T;

    .line 56
    .line 57
    iget-wide v2, v2, Lb0/T;->e:J

    .line 58
    .line 59
    cmp-long v2, v2, v8

    .line 60
    .line 61
    if-eqz v2, :cond_1

    .line 62
    .line 63
    iget v1, v1, Lb0/U;->n:I

    .line 64
    .line 65
    const/16 v2, 0x64

    .line 66
    .line 67
    if-ge v1, v2, :cond_1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    move-wide/from16 v21, v8

    .line 71
    .line 72
    goto/16 :goto_9

    .line 73
    .line 74
    :cond_2
    :goto_0
    iget-object v12, v0, Lb0/L;->B:Lb0/U;

    .line 75
    .line 76
    iget-wide v1, v0, Lb0/L;->g0:J

    .line 77
    .line 78
    iget-object v3, v0, Lb0/L;->R:Lb0/e0;

    .line 79
    .line 80
    iget-object v4, v12, Lb0/U;->l:Lb0/S;

    .line 81
    .line 82
    if-nez v4, :cond_3

    .line 83
    .line 84
    iget-object v13, v3, Lb0/e0;->a:LU/T;

    .line 85
    .line 86
    iget-object v14, v3, Lb0/e0;->b:Lr0/B;

    .line 87
    .line 88
    iget-wide v1, v3, Lb0/e0;->c:J

    .line 89
    .line 90
    iget-wide v3, v3, Lb0/e0;->s:J

    .line 91
    .line 92
    move-wide v15, v1

    .line 93
    move-wide/from16 v17, v3

    .line 94
    .line 95
    invoke-virtual/range {v12 .. v18}, Lb0/U;->d(LU/T;Lr0/B;JJ)Lb0/T;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    iget-object v3, v3, Lb0/e0;->a:LU/T;

    .line 101
    .line 102
    invoke-virtual {v12, v3, v4, v1, v2}, Lb0/U;->c(LU/T;Lb0/S;J)Lb0/T;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    :goto_1
    if-eqz v1, :cond_1

    .line 107
    .line 108
    iget-object v2, v0, Lb0/L;->B:Lb0/U;

    .line 109
    .line 110
    iget-object v3, v2, Lb0/U;->l:Lb0/S;

    .line 111
    .line 112
    if-nez v3, :cond_4

    .line 113
    .line 114
    const-wide v3, 0xe8d4a51000L

    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    :goto_2
    move-wide v14, v3

    .line 120
    goto :goto_3

    .line 121
    :cond_4
    iget-wide v4, v3, Lb0/S;->p:J

    .line 122
    .line 123
    iget-object v3, v3, Lb0/S;->g:Lb0/T;

    .line 124
    .line 125
    iget-wide v6, v3, Lb0/T;->e:J

    .line 126
    .line 127
    add-long/2addr v4, v6

    .line 128
    iget-wide v6, v1, Lb0/T;->b:J

    .line 129
    .line 130
    sub-long v3, v4, v6

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :goto_3
    move v3, v10

    .line 134
    :goto_4
    iget-object v4, v2, Lb0/U;->q:Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    const/4 v5, 0x0

    .line 141
    if-ge v3, v4, :cond_7

    .line 142
    .line 143
    iget-object v4, v2, Lb0/U;->q:Ljava/util/ArrayList;

    .line 144
    .line 145
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    check-cast v4, Lb0/S;

    .line 150
    .line 151
    iget-object v4, v4, Lb0/S;->g:Lb0/T;

    .line 152
    .line 153
    iget-wide v6, v4, Lb0/T;->e:J

    .line 154
    .line 155
    iget-wide v12, v1, Lb0/T;->e:J

    .line 156
    .line 157
    cmp-long v16, v6, v8

    .line 158
    .line 159
    if-eqz v16, :cond_5

    .line 160
    .line 161
    cmp-long v6, v6, v12

    .line 162
    .line 163
    if-nez v6, :cond_6

    .line 164
    .line 165
    :cond_5
    iget-wide v6, v4, Lb0/T;->b:J

    .line 166
    .line 167
    iget-wide v12, v1, Lb0/T;->b:J

    .line 168
    .line 169
    cmp-long v6, v6, v12

    .line 170
    .line 171
    if-nez v6, :cond_6

    .line 172
    .line 173
    iget-object v4, v4, Lb0/T;->a:Lr0/B;

    .line 174
    .line 175
    iget-object v6, v1, Lb0/T;->a:Lr0/B;

    .line 176
    .line 177
    invoke-virtual {v4, v6}, Lr0/B;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    if-eqz v4, :cond_6

    .line 182
    .line 183
    iget-object v4, v2, Lb0/U;->q:Ljava/util/ArrayList;

    .line 184
    .line 185
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    check-cast v3, Lb0/S;

    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_7
    move-object v3, v5

    .line 196
    :goto_5
    if-nez v3, :cond_8

    .line 197
    .line 198
    iget-object v3, v2, Lb0/U;->e:LE0/a;

    .line 199
    .line 200
    iget-object v3, v3, LE0/a;->l:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v3, Lb0/L;

    .line 203
    .line 204
    new-instance v12, Lb0/S;

    .line 205
    .line 206
    iget-object v13, v3, Lb0/L;->l:[Lb0/a;

    .line 207
    .line 208
    iget-object v4, v3, Lb0/L;->n:Lu0/u;

    .line 209
    .line 210
    iget-object v6, v3, Lb0/L;->p:Lb0/N;

    .line 211
    .line 212
    iget-object v7, v3, Lb0/L;->F:Lc0/m;

    .line 213
    .line 214
    check-cast v6, Lb0/g;

    .line 215
    .line 216
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    move-wide/from16 v21, v8

    .line 220
    .line 221
    new-instance v8, LC1/i;

    .line 222
    .line 223
    invoke-direct {v8, v6, v7}, LC1/i;-><init>(Lb0/g;Lc0/m;)V

    .line 224
    .line 225
    .line 226
    iget-object v6, v3, Lb0/L;->C:Lb0/d0;

    .line 227
    .line 228
    iget-object v7, v3, Lb0/L;->o:Lu0/v;

    .line 229
    .line 230
    iget-object v3, v3, Lb0/L;->m0:Lb0/n;

    .line 231
    .line 232
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    move-object/from16 v19, v1

    .line 236
    .line 237
    move-object/from16 v16, v4

    .line 238
    .line 239
    move-object/from16 v18, v6

    .line 240
    .line 241
    move-object/from16 v20, v7

    .line 242
    .line 243
    move-object/from16 v17, v8

    .line 244
    .line 245
    invoke-direct/range {v12 .. v20}, Lb0/S;-><init>([Lb0/a;JLu0/u;LC1/i;Lb0/d0;Lb0/T;Lu0/v;)V

    .line 246
    .line 247
    .line 248
    move-object v3, v12

    .line 249
    goto :goto_6

    .line 250
    :cond_8
    move-wide/from16 v21, v8

    .line 251
    .line 252
    iput-object v1, v3, Lb0/S;->g:Lb0/T;

    .line 253
    .line 254
    iput-wide v14, v3, Lb0/S;->p:J

    .line 255
    .line 256
    :goto_6
    iget-object v4, v2, Lb0/U;->l:Lb0/S;

    .line 257
    .line 258
    if-eqz v4, :cond_a

    .line 259
    .line 260
    iget-object v6, v4, Lb0/S;->m:Lb0/S;

    .line 261
    .line 262
    if-ne v3, v6, :cond_9

    .line 263
    .line 264
    goto :goto_7

    .line 265
    :cond_9
    invoke-virtual {v4}, Lb0/S;->b()V

    .line 266
    .line 267
    .line 268
    iput-object v3, v4, Lb0/S;->m:Lb0/S;

    .line 269
    .line 270
    invoke-virtual {v4}, Lb0/S;->c()V

    .line 271
    .line 272
    .line 273
    goto :goto_7

    .line 274
    :cond_a
    iput-object v3, v2, Lb0/U;->i:Lb0/S;

    .line 275
    .line 276
    iput-object v3, v2, Lb0/U;->j:Lb0/S;

    .line 277
    .line 278
    iput-object v3, v2, Lb0/U;->k:Lb0/S;

    .line 279
    .line 280
    :goto_7
    iput-object v5, v2, Lb0/U;->o:Ljava/lang/Object;

    .line 281
    .line 282
    iput-object v3, v2, Lb0/U;->l:Lb0/S;

    .line 283
    .line 284
    iget v4, v2, Lb0/U;->n:I

    .line 285
    .line 286
    add-int/2addr v4, v11

    .line 287
    iput v4, v2, Lb0/U;->n:I

    .line 288
    .line 289
    invoke-virtual {v2}, Lb0/U;->l()V

    .line 290
    .line 291
    .line 292
    iget-boolean v2, v3, Lb0/S;->d:Z

    .line 293
    .line 294
    if-nez v2, :cond_b

    .line 295
    .line 296
    iget-wide v4, v1, Lb0/T;->b:J

    .line 297
    .line 298
    iput-boolean v11, v3, Lb0/S;->d:Z

    .line 299
    .line 300
    iget-object v2, v3, Lb0/S;->a:Ljava/lang/Object;

    .line 301
    .line 302
    invoke-interface {v2, v0, v4, v5}, Lr0/z;->m(Lr0/y;J)V

    .line 303
    .line 304
    .line 305
    goto :goto_8

    .line 306
    :cond_b
    iget-boolean v2, v3, Lb0/S;->e:Z

    .line 307
    .line 308
    if-eqz v2, :cond_c

    .line 309
    .line 310
    iget-object v2, v0, Lb0/L;->r:LX/D;

    .line 311
    .line 312
    const/16 v4, 0x8

    .line 313
    .line 314
    iget-object v5, v3, Lb0/S;->a:Ljava/lang/Object;

    .line 315
    .line 316
    invoke-virtual {v2, v4, v5}, LX/D;->a(ILjava/lang/Object;)LX/C;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    invoke-virtual {v2}, LX/C;->b()V

    .line 321
    .line 322
    .line 323
    :cond_c
    :goto_8
    iget-object v2, v0, Lb0/L;->B:Lb0/U;

    .line 324
    .line 325
    iget-object v2, v2, Lb0/U;->i:Lb0/S;

    .line 326
    .line 327
    if-ne v2, v3, :cond_d

    .line 328
    .line 329
    iget-wide v1, v1, Lb0/T;->b:J

    .line 330
    .line 331
    invoke-virtual {v0, v1, v2, v11}, Lb0/L;->Q(JZ)V

    .line 332
    .line 333
    .line 334
    :cond_d
    invoke-virtual {v0, v10}, Lb0/L;->u(Z)V

    .line 335
    .line 336
    .line 337
    :goto_9
    iget-boolean v1, v0, Lb0/L;->Y:Z

    .line 338
    .line 339
    if-eqz v1, :cond_e

    .line 340
    .line 341
    iget-object v1, v0, Lb0/L;->B:Lb0/U;

    .line 342
    .line 343
    iget-object v1, v1, Lb0/U;->l:Lb0/S;

    .line 344
    .line 345
    invoke-static {v1}, Lb0/L;->z(Lb0/S;)Z

    .line 346
    .line 347
    .line 348
    move-result v1

    .line 349
    iput-boolean v1, v0, Lb0/L;->Y:Z

    .line 350
    .line 351
    invoke-virtual {v0}, Lb0/L;->v0()V

    .line 352
    .line 353
    .line 354
    goto :goto_a

    .line 355
    :cond_e
    invoke-virtual {v0}, Lb0/L;->C()V

    .line 356
    .line 357
    .line 358
    :goto_a
    iget-object v6, v0, Lb0/L;->B:Lb0/U;

    .line 359
    .line 360
    iget-boolean v1, v0, Lb0/L;->V:Z

    .line 361
    .line 362
    const-wide/32 v7, 0x989680

    .line 363
    .line 364
    .line 365
    const/4 v12, 0x4

    .line 366
    const/4 v14, 0x2

    .line 367
    if-nez v1, :cond_17

    .line 368
    .line 369
    iget-boolean v1, v0, Lb0/L;->I:Z

    .line 370
    .line 371
    if-eqz v1, :cond_17

    .line 372
    .line 373
    iget-boolean v1, v0, Lb0/L;->o0:Z

    .line 374
    .line 375
    if-nez v1, :cond_17

    .line 376
    .line 377
    invoke-virtual {v0}, Lb0/L;->d()Z

    .line 378
    .line 379
    .line 380
    move-result v1

    .line 381
    if-eqz v1, :cond_f

    .line 382
    .line 383
    goto/16 :goto_d

    .line 384
    .line 385
    :cond_f
    iget-object v1, v6, Lb0/U;->k:Lb0/S;

    .line 386
    .line 387
    if-eqz v1, :cond_17

    .line 388
    .line 389
    iget-object v2, v6, Lb0/U;->j:Lb0/S;

    .line 390
    .line 391
    if-ne v1, v2, :cond_17

    .line 392
    .line 393
    iget-object v1, v1, Lb0/S;->m:Lb0/S;

    .line 394
    .line 395
    if-eqz v1, :cond_17

    .line 396
    .line 397
    iget-boolean v2, v1, Lb0/S;->e:Z

    .line 398
    .line 399
    if-nez v2, :cond_10

    .line 400
    .line 401
    goto/16 :goto_d

    .line 402
    .line 403
    :cond_10
    invoke-static {v2}, La/a;->u(Z)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v1}, Lb0/S;->e()J

    .line 407
    .line 408
    .line 409
    move-result-wide v1

    .line 410
    iget-wide v3, v0, Lb0/L;->g0:J

    .line 411
    .line 412
    sub-long/2addr v1, v3

    .line 413
    long-to-float v1, v1

    .line 414
    iget-object v2, v0, Lb0/L;->x:LX2/h;

    .line 415
    .line 416
    invoke-virtual {v2}, LX2/h;->d()LU/J;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    iget v2, v2, LU/J;->a:F

    .line 421
    .line 422
    div-float/2addr v1, v2

    .line 423
    float-to-long v1, v1

    .line 424
    cmp-long v1, v1, v7

    .line 425
    .line 426
    if-lez v1, :cond_11

    .line 427
    .line 428
    goto/16 :goto_d

    .line 429
    .line 430
    :cond_11
    iget-object v1, v6, Lb0/U;->k:Lb0/S;

    .line 431
    .line 432
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 433
    .line 434
    .line 435
    iget-object v1, v1, Lb0/S;->m:Lb0/S;

    .line 436
    .line 437
    iput-object v1, v6, Lb0/U;->k:Lb0/S;

    .line 438
    .line 439
    invoke-virtual {v6}, Lb0/U;->l()V

    .line 440
    .line 441
    .line 442
    iget-object v1, v6, Lb0/U;->k:Lb0/S;

    .line 443
    .line 444
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 445
    .line 446
    .line 447
    iget-object v9, v0, Lb0/L;->k:[Lb0/m0;

    .line 448
    .line 449
    iget-object v1, v6, Lb0/U;->k:Lb0/S;

    .line 450
    .line 451
    if-nez v1, :cond_12

    .line 452
    .line 453
    goto :goto_d

    .line 454
    :cond_12
    iget-object v15, v1, Lb0/S;->o:Lu0/v;

    .line 455
    .line 456
    move v2, v10

    .line 457
    :goto_b
    array-length v3, v9

    .line 458
    if-ge v2, v3, :cond_16

    .line 459
    .line 460
    invoke-virtual {v15, v2}, Lu0/v;->b(I)Z

    .line 461
    .line 462
    .line 463
    move-result v3

    .line 464
    if-eqz v3, :cond_15

    .line 465
    .line 466
    aget-object v3, v9, v2

    .line 467
    .line 468
    iget-object v4, v3, Lb0/m0;->c:Lb0/a;

    .line 469
    .line 470
    if-eqz v4, :cond_15

    .line 471
    .line 472
    invoke-virtual {v3}, Lb0/m0;->f()Z

    .line 473
    .line 474
    .line 475
    move-result v3

    .line 476
    if-nez v3, :cond_15

    .line 477
    .line 478
    aget-object v3, v9, v2

    .line 479
    .line 480
    invoke-virtual {v3}, Lb0/m0;->f()Z

    .line 481
    .line 482
    .line 483
    move-result v4

    .line 484
    xor-int/2addr v4, v11

    .line 485
    invoke-static {v4}, La/a;->u(Z)V

    .line 486
    .line 487
    .line 488
    iget-object v4, v3, Lb0/m0;->a:Lb0/a;

    .line 489
    .line 490
    invoke-static {v4}, Lb0/m0;->h(Lb0/a;)Z

    .line 491
    .line 492
    .line 493
    move-result v4

    .line 494
    if-eqz v4, :cond_13

    .line 495
    .line 496
    const/4 v4, 0x3

    .line 497
    goto :goto_c

    .line 498
    :cond_13
    iget-object v4, v3, Lb0/m0;->c:Lb0/a;

    .line 499
    .line 500
    if-eqz v4, :cond_14

    .line 501
    .line 502
    iget v4, v4, Lb0/a;->r:I

    .line 503
    .line 504
    if-eqz v4, :cond_14

    .line 505
    .line 506
    move v4, v12

    .line 507
    goto :goto_c

    .line 508
    :cond_14
    move v4, v14

    .line 509
    :goto_c
    iput v4, v3, Lb0/m0;->d:I

    .line 510
    .line 511
    const/4 v3, 0x0

    .line 512
    invoke-virtual {v1}, Lb0/S;->e()J

    .line 513
    .line 514
    .line 515
    move-result-wide v4

    .line 516
    invoke-virtual/range {v0 .. v5}, Lb0/L;->j(Lb0/S;IZJ)V

    .line 517
    .line 518
    .line 519
    :cond_15
    add-int/lit8 v2, v2, 0x1

    .line 520
    .line 521
    goto :goto_b

    .line 522
    :cond_16
    invoke-virtual {v0}, Lb0/L;->d()Z

    .line 523
    .line 524
    .line 525
    move-result v2

    .line 526
    if-eqz v2, :cond_17

    .line 527
    .line 528
    iget-object v2, v1, Lb0/S;->a:Ljava/lang/Object;

    .line 529
    .line 530
    invoke-interface {v2}, Lr0/z;->j()J

    .line 531
    .line 532
    .line 533
    move-result-wide v2

    .line 534
    iput-wide v2, v0, Lb0/L;->n0:J

    .line 535
    .line 536
    invoke-virtual {v1}, Lb0/S;->g()Z

    .line 537
    .line 538
    .line 539
    move-result v2

    .line 540
    if-nez v2, :cond_17

    .line 541
    .line 542
    invoke-virtual {v6, v1}, Lb0/U;->n(Lb0/S;)I

    .line 543
    .line 544
    .line 545
    invoke-virtual {v0, v10}, Lb0/L;->u(Z)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v0}, Lb0/L;->C()V

    .line 549
    .line 550
    .line 551
    :cond_17
    :goto_d
    iget-boolean v9, v0, Lb0/L;->I:Z

    .line 552
    .line 553
    iget-object v15, v0, Lb0/L;->k:[Lb0/m0;

    .line 554
    .line 555
    iget-object v1, v0, Lb0/L;->B:Lb0/U;

    .line 556
    .line 557
    iget-object v2, v1, Lb0/U;->j:Lb0/S;

    .line 558
    .line 559
    if-nez v2, :cond_18

    .line 560
    .line 561
    goto/16 :goto_20

    .line 562
    .line 563
    :cond_18
    iget-object v3, v2, Lb0/S;->m:Lb0/S;

    .line 564
    .line 565
    if-eqz v3, :cond_31

    .line 566
    .line 567
    iget-boolean v3, v0, Lb0/L;->V:Z

    .line 568
    .line 569
    if-eqz v3, :cond_19

    .line 570
    .line 571
    goto/16 :goto_1b

    .line 572
    .line 573
    :cond_19
    iget-boolean v3, v2, Lb0/S;->e:Z

    .line 574
    .line 575
    if-nez v3, :cond_1a

    .line 576
    .line 577
    goto/16 :goto_20

    .line 578
    .line 579
    :cond_1a
    move v3, v10

    .line 580
    :goto_e
    array-length v4, v15

    .line 581
    if-ge v3, v4, :cond_1b

    .line 582
    .line 583
    aget-object v4, v15, v3

    .line 584
    .line 585
    iget-object v5, v4, Lb0/m0;->a:Lb0/a;

    .line 586
    .line 587
    invoke-virtual {v4, v2, v5}, Lb0/m0;->e(Lb0/S;Lb0/a;)Z

    .line 588
    .line 589
    .line 590
    move-result v5

    .line 591
    if-eqz v5, :cond_37

    .line 592
    .line 593
    iget-object v5, v4, Lb0/m0;->c:Lb0/a;

    .line 594
    .line 595
    invoke-virtual {v4, v2, v5}, Lb0/m0;->e(Lb0/S;Lb0/a;)Z

    .line 596
    .line 597
    .line 598
    move-result v4

    .line 599
    if-eqz v4, :cond_37

    .line 600
    .line 601
    add-int/lit8 v3, v3, 0x1

    .line 602
    .line 603
    goto :goto_e

    .line 604
    :cond_1b
    invoke-virtual {v0}, Lb0/L;->d()Z

    .line 605
    .line 606
    .line 607
    move-result v3

    .line 608
    if-eqz v3, :cond_1c

    .line 609
    .line 610
    iget-object v3, v1, Lb0/U;->k:Lb0/S;

    .line 611
    .line 612
    iget-object v4, v1, Lb0/U;->j:Lb0/S;

    .line 613
    .line 614
    if-ne v3, v4, :cond_1c

    .line 615
    .line 616
    goto/16 :goto_20

    .line 617
    .line 618
    :cond_1c
    iget-object v3, v2, Lb0/S;->m:Lb0/S;

    .line 619
    .line 620
    iget-boolean v4, v3, Lb0/S;->e:Z

    .line 621
    .line 622
    if-nez v4, :cond_1d

    .line 623
    .line 624
    iget-wide v4, v0, Lb0/L;->g0:J

    .line 625
    .line 626
    invoke-virtual {v3}, Lb0/S;->e()J

    .line 627
    .line 628
    .line 629
    move-result-wide v16

    .line 630
    cmp-long v3, v4, v16

    .line 631
    .line 632
    if-gez v3, :cond_1d

    .line 633
    .line 634
    goto/16 :goto_20

    .line 635
    .line 636
    :cond_1d
    iget-object v3, v2, Lb0/S;->m:Lb0/S;

    .line 637
    .line 638
    iget-boolean v4, v3, Lb0/S;->e:Z

    .line 639
    .line 640
    if-eqz v4, :cond_1e

    .line 641
    .line 642
    invoke-static {v4}, La/a;->u(Z)V

    .line 643
    .line 644
    .line 645
    invoke-virtual {v3}, Lb0/S;->e()J

    .line 646
    .line 647
    .line 648
    move-result-wide v3

    .line 649
    iget-wide v5, v0, Lb0/L;->g0:J

    .line 650
    .line 651
    sub-long/2addr v3, v5

    .line 652
    long-to-float v3, v3

    .line 653
    iget-object v4, v0, Lb0/L;->x:LX2/h;

    .line 654
    .line 655
    invoke-virtual {v4}, LX2/h;->d()LU/J;

    .line 656
    .line 657
    .line 658
    move-result-object v4

    .line 659
    iget v4, v4, LU/J;->a:F

    .line 660
    .line 661
    div-float/2addr v3, v4

    .line 662
    float-to-long v3, v3

    .line 663
    cmp-long v3, v3, v7

    .line 664
    .line 665
    if-lez v3, :cond_1e

    .line 666
    .line 667
    goto/16 :goto_20

    .line 668
    .line 669
    :cond_1e
    iget-object v8, v2, Lb0/S;->o:Lu0/v;

    .line 670
    .line 671
    iget-object v3, v1, Lb0/U;->k:Lb0/S;

    .line 672
    .line 673
    iget-object v4, v1, Lb0/U;->j:Lb0/S;

    .line 674
    .line 675
    if-ne v3, v4, :cond_1f

    .line 676
    .line 677
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 678
    .line 679
    .line 680
    iget-object v3, v4, Lb0/S;->m:Lb0/S;

    .line 681
    .line 682
    iput-object v3, v1, Lb0/U;->k:Lb0/S;

    .line 683
    .line 684
    :cond_1f
    iget-object v3, v1, Lb0/U;->j:Lb0/S;

    .line 685
    .line 686
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 687
    .line 688
    .line 689
    iget-object v3, v3, Lb0/S;->m:Lb0/S;

    .line 690
    .line 691
    iput-object v3, v1, Lb0/U;->j:Lb0/S;

    .line 692
    .line 693
    invoke-virtual {v1}, Lb0/U;->l()V

    .line 694
    .line 695
    .line 696
    iget-object v3, v1, Lb0/U;->j:Lb0/S;

    .line 697
    .line 698
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 699
    .line 700
    .line 701
    iget-object v4, v3, Lb0/S;->o:Lu0/v;

    .line 702
    .line 703
    iget-object v5, v0, Lb0/L;->R:Lb0/e0;

    .line 704
    .line 705
    iget-object v5, v5, Lb0/e0;->a:LU/T;

    .line 706
    .line 707
    iget-object v6, v3, Lb0/S;->g:Lb0/T;

    .line 708
    .line 709
    iget-object v6, v6, Lb0/T;->a:Lr0/B;

    .line 710
    .line 711
    iget-object v2, v2, Lb0/S;->g:Lb0/T;

    .line 712
    .line 713
    iget-object v2, v2, Lb0/T;->a:Lr0/B;

    .line 714
    .line 715
    move-object v7, v1

    .line 716
    move-object/from16 v16, v4

    .line 717
    .line 718
    move-object v1, v5

    .line 719
    move-object v4, v2

    .line 720
    move-object v2, v6

    .line 721
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    move-object/from16 v17, v7

    .line 727
    .line 728
    const/4 v7, 0x0

    .line 729
    move-object/from16 v18, v3

    .line 730
    .line 731
    move-object v3, v1

    .line 732
    move-object/from16 v13, v16

    .line 733
    .line 734
    move-object/from16 v11, v17

    .line 735
    .line 736
    move-object/from16 v10, v18

    .line 737
    .line 738
    invoke-virtual/range {v0 .. v7}, Lb0/L;->B0(LU/T;Lr0/B;LU/T;Lr0/B;JZ)V

    .line 739
    .line 740
    .line 741
    iget-boolean v1, v10, Lb0/S;->e:Z

    .line 742
    .line 743
    const/4 v2, -0x2

    .line 744
    if-eqz v1, :cond_2a

    .line 745
    .line 746
    if-eqz v9, :cond_21

    .line 747
    .line 748
    iget-wide v3, v0, Lb0/L;->n0:J

    .line 749
    .line 750
    cmp-long v1, v3, v21

    .line 751
    .line 752
    if-nez v1, :cond_20

    .line 753
    .line 754
    goto :goto_10

    .line 755
    :cond_20
    :goto_f
    move-wide/from16 v3, v21

    .line 756
    .line 757
    goto :goto_11

    .line 758
    :cond_21
    :goto_10
    iget-object v1, v10, Lb0/S;->a:Ljava/lang/Object;

    .line 759
    .line 760
    invoke-interface {v1}, Lr0/z;->j()J

    .line 761
    .line 762
    .line 763
    move-result-wide v3

    .line 764
    cmp-long v1, v3, v21

    .line 765
    .line 766
    if-eqz v1, :cond_2a

    .line 767
    .line 768
    goto :goto_f

    .line 769
    :goto_11
    iput-wide v3, v0, Lb0/L;->n0:J

    .line 770
    .line 771
    if-eqz v9, :cond_22

    .line 772
    .line 773
    iget-boolean v1, v0, Lb0/L;->o0:Z

    .line 774
    .line 775
    if-nez v1, :cond_22

    .line 776
    .line 777
    const/4 v1, 0x1

    .line 778
    goto :goto_12

    .line 779
    :cond_22
    const/4 v1, 0x0

    .line 780
    :goto_12
    if-eqz v1, :cond_25

    .line 781
    .line 782
    const/4 v3, 0x0

    .line 783
    :goto_13
    array-length v4, v15

    .line 784
    if-ge v3, v4, :cond_25

    .line 785
    .line 786
    invoke-virtual {v13, v3}, Lu0/v;->b(I)Z

    .line 787
    .line 788
    .line 789
    move-result v4

    .line 790
    iget-object v5, v13, Lu0/v;->c:[Lu0/r;

    .line 791
    .line 792
    if-eqz v4, :cond_24

    .line 793
    .line 794
    aget-object v4, v15, v3

    .line 795
    .line 796
    iget-object v4, v4, Lb0/m0;->a:Lb0/a;

    .line 797
    .line 798
    iget v4, v4, Lb0/a;->l:I

    .line 799
    .line 800
    if-ne v4, v2, :cond_23

    .line 801
    .line 802
    goto :goto_14

    .line 803
    :cond_23
    aget-object v4, v5, v3

    .line 804
    .line 805
    invoke-interface {v4}, Lu0/r;->k()LU/p;

    .line 806
    .line 807
    .line 808
    move-result-object v4

    .line 809
    iget-object v4, v4, LU/p;->n:Ljava/lang/String;

    .line 810
    .line 811
    aget-object v5, v5, v3

    .line 812
    .line 813
    invoke-interface {v5}, Lu0/r;->k()LU/p;

    .line 814
    .line 815
    .line 816
    move-result-object v5

    .line 817
    iget-object v5, v5, LU/p;->k:Ljava/lang/String;

    .line 818
    .line 819
    invoke-static {v4, v5}, LU/G;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 820
    .line 821
    .line 822
    move-result v4

    .line 823
    if-nez v4, :cond_24

    .line 824
    .line 825
    aget-object v4, v15, v3

    .line 826
    .line 827
    invoke-virtual {v4}, Lb0/m0;->f()Z

    .line 828
    .line 829
    .line 830
    move-result v4

    .line 831
    if-nez v4, :cond_24

    .line 832
    .line 833
    const/4 v1, 0x0

    .line 834
    goto :goto_15

    .line 835
    :cond_24
    :goto_14
    add-int/lit8 v3, v3, 0x1

    .line 836
    .line 837
    goto :goto_13

    .line 838
    :cond_25
    :goto_15
    if-nez v1, :cond_2a

    .line 839
    .line 840
    invoke-virtual {v10}, Lb0/S;->e()J

    .line 841
    .line 842
    .line 843
    move-result-wide v1

    .line 844
    array-length v3, v15

    .line 845
    const/4 v4, 0x0

    .line 846
    :goto_16
    if-ge v4, v3, :cond_29

    .line 847
    .line 848
    aget-object v5, v15, v4

    .line 849
    .line 850
    iget-object v6, v5, Lb0/m0;->c:Lb0/a;

    .line 851
    .line 852
    iget-object v7, v5, Lb0/m0;->a:Lb0/a;

    .line 853
    .line 854
    invoke-static {v7}, Lb0/m0;->h(Lb0/a;)Z

    .line 855
    .line 856
    .line 857
    move-result v8

    .line 858
    if-eqz v8, :cond_26

    .line 859
    .line 860
    iget v8, v5, Lb0/m0;->d:I

    .line 861
    .line 862
    if-eq v8, v12, :cond_26

    .line 863
    .line 864
    if-eq v8, v14, :cond_26

    .line 865
    .line 866
    invoke-static {v7, v1, v2}, Lb0/m0;->l(Lb0/a;J)V

    .line 867
    .line 868
    .line 869
    :cond_26
    if-eqz v6, :cond_28

    .line 870
    .line 871
    iget v7, v6, Lb0/a;->r:I

    .line 872
    .line 873
    if-eqz v7, :cond_27

    .line 874
    .line 875
    const/4 v7, 0x1

    .line 876
    goto :goto_17

    .line 877
    :cond_27
    const/4 v7, 0x0

    .line 878
    :goto_17
    if-eqz v7, :cond_28

    .line 879
    .line 880
    iget v5, v5, Lb0/m0;->d:I

    .line 881
    .line 882
    const/4 v7, 0x3

    .line 883
    if-eq v5, v7, :cond_28

    .line 884
    .line 885
    invoke-static {v6, v1, v2}, Lb0/m0;->l(Lb0/a;J)V

    .line 886
    .line 887
    .line 888
    :cond_28
    add-int/lit8 v4, v4, 0x1

    .line 889
    .line 890
    goto :goto_16

    .line 891
    :cond_29
    invoke-virtual {v10}, Lb0/S;->g()Z

    .line 892
    .line 893
    .line 894
    move-result v1

    .line 895
    if-nez v1, :cond_37

    .line 896
    .line 897
    invoke-virtual {v11, v10}, Lb0/U;->n(Lb0/S;)I

    .line 898
    .line 899
    .line 900
    const/4 v1, 0x0

    .line 901
    invoke-virtual {v0, v1}, Lb0/L;->u(Z)V

    .line 902
    .line 903
    .line 904
    invoke-virtual {v0}, Lb0/L;->C()V

    .line 905
    .line 906
    .line 907
    goto/16 :goto_20

    .line 908
    .line 909
    :cond_2a
    array-length v1, v15

    .line 910
    const/4 v3, 0x0

    .line 911
    :goto_18
    if-ge v3, v1, :cond_37

    .line 912
    .line 913
    aget-object v4, v15, v3

    .line 914
    .line 915
    invoke-virtual {v10}, Lb0/S;->e()J

    .line 916
    .line 917
    .line 918
    move-result-wide v5

    .line 919
    iget-object v7, v4, Lb0/m0;->a:Lb0/a;

    .line 920
    .line 921
    iget v9, v4, Lb0/m0;->b:I

    .line 922
    .line 923
    invoke-virtual {v8, v9}, Lu0/v;->b(I)Z

    .line 924
    .line 925
    .line 926
    move-result v11

    .line 927
    invoke-virtual {v13, v9}, Lu0/v;->b(I)Z

    .line 928
    .line 929
    .line 930
    move-result v18

    .line 931
    iget-object v12, v4, Lb0/m0;->c:Lb0/a;

    .line 932
    .line 933
    if-eqz v12, :cond_2b

    .line 934
    .line 935
    iget v14, v4, Lb0/m0;->d:I

    .line 936
    .line 937
    const/4 v2, 0x3

    .line 938
    if-eq v14, v2, :cond_2b

    .line 939
    .line 940
    if-nez v14, :cond_2c

    .line 941
    .line 942
    invoke-static {v7}, Lb0/m0;->h(Lb0/a;)Z

    .line 943
    .line 944
    .line 945
    move-result v2

    .line 946
    if-eqz v2, :cond_2c

    .line 947
    .line 948
    :cond_2b
    move-object v12, v7

    .line 949
    :cond_2c
    if-eqz v11, :cond_2f

    .line 950
    .line 951
    iget-boolean v2, v12, Lb0/a;->x:Z

    .line 952
    .line 953
    if-nez v2, :cond_2f

    .line 954
    .line 955
    iget v2, v7, Lb0/a;->l:I

    .line 956
    .line 957
    const/4 v7, -0x2

    .line 958
    if-ne v2, v7, :cond_2d

    .line 959
    .line 960
    const/4 v2, 0x1

    .line 961
    goto :goto_19

    .line 962
    :cond_2d
    const/4 v2, 0x0

    .line 963
    :goto_19
    iget-object v11, v8, Lu0/v;->b:[Lb0/l0;

    .line 964
    .line 965
    aget-object v11, v11, v9

    .line 966
    .line 967
    iget-object v14, v13, Lu0/v;->b:[Lb0/l0;

    .line 968
    .line 969
    aget-object v9, v14, v9

    .line 970
    .line 971
    if-eqz v18, :cond_2e

    .line 972
    .line 973
    invoke-static {v9, v11}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 974
    .line 975
    .line 976
    move-result v9

    .line 977
    if-eqz v9, :cond_2e

    .line 978
    .line 979
    if-nez v2, :cond_2e

    .line 980
    .line 981
    invoke-virtual {v4}, Lb0/m0;->f()Z

    .line 982
    .line 983
    .line 984
    move-result v2

    .line 985
    if-eqz v2, :cond_30

    .line 986
    .line 987
    :cond_2e
    invoke-static {v12, v5, v6}, Lb0/m0;->l(Lb0/a;J)V

    .line 988
    .line 989
    .line 990
    goto :goto_1a

    .line 991
    :cond_2f
    const/4 v7, -0x2

    .line 992
    :cond_30
    :goto_1a
    add-int/lit8 v3, v3, 0x1

    .line 993
    .line 994
    move v2, v7

    .line 995
    const/4 v12, 0x4

    .line 996
    const/4 v14, 0x2

    .line 997
    goto :goto_18

    .line 998
    :cond_31
    :goto_1b
    iget-object v1, v2, Lb0/S;->g:Lb0/T;

    .line 999
    .line 1000
    iget-boolean v1, v1, Lb0/T;->j:Z

    .line 1001
    .line 1002
    if-nez v1, :cond_32

    .line 1003
    .line 1004
    iget-boolean v1, v0, Lb0/L;->V:Z

    .line 1005
    .line 1006
    if-eqz v1, :cond_37

    .line 1007
    .line 1008
    :cond_32
    array-length v1, v15

    .line 1009
    const/4 v3, 0x0

    .line 1010
    :goto_1c
    if-ge v3, v1, :cond_37

    .line 1011
    .line 1012
    aget-object v4, v15, v3

    .line 1013
    .line 1014
    invoke-virtual {v4, v2}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v5

    .line 1018
    if-eqz v5, :cond_33

    .line 1019
    .line 1020
    const/4 v5, 0x1

    .line 1021
    goto :goto_1d

    .line 1022
    :cond_33
    const/4 v5, 0x0

    .line 1023
    :goto_1d
    if-nez v5, :cond_35

    .line 1024
    .line 1025
    :cond_34
    const-wide v21, -0x7fffffffffffffffL    # -4.9E-324

    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    goto :goto_1f

    .line 1031
    :cond_35
    invoke-virtual {v4, v2}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 1032
    .line 1033
    .line 1034
    move-result-object v5

    .line 1035
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1036
    .line 1037
    .line 1038
    invoke-virtual {v5}, Lb0/a;->l()Z

    .line 1039
    .line 1040
    .line 1041
    move-result v5

    .line 1042
    if-eqz v5, :cond_34

    .line 1043
    .line 1044
    iget-object v5, v2, Lb0/S;->g:Lb0/T;

    .line 1045
    .line 1046
    iget-wide v5, v5, Lb0/T;->e:J

    .line 1047
    .line 1048
    const-wide v21, -0x7fffffffffffffffL    # -4.9E-324

    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    cmp-long v7, v5, v21

    .line 1054
    .line 1055
    if-eqz v7, :cond_36

    .line 1056
    .line 1057
    const-wide/high16 v7, -0x8000000000000000L

    .line 1058
    .line 1059
    cmp-long v7, v5, v7

    .line 1060
    .line 1061
    if-eqz v7, :cond_36

    .line 1062
    .line 1063
    iget-wide v7, v2, Lb0/S;->p:J

    .line 1064
    .line 1065
    add-long/2addr v5, v7

    .line 1066
    goto :goto_1e

    .line 1067
    :cond_36
    move-wide/from16 v5, v21

    .line 1068
    .line 1069
    :goto_1e
    invoke-virtual {v4, v2}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v4

    .line 1073
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1074
    .line 1075
    .line 1076
    invoke-static {v4, v5, v6}, Lb0/m0;->l(Lb0/a;J)V

    .line 1077
    .line 1078
    .line 1079
    :goto_1f
    add-int/lit8 v3, v3, 0x1

    .line 1080
    .line 1081
    goto :goto_1c

    .line 1082
    :cond_37
    :goto_20
    iget-object v6, v0, Lb0/L;->B:Lb0/U;

    .line 1083
    .line 1084
    iget-object v1, v6, Lb0/U;->j:Lb0/S;

    .line 1085
    .line 1086
    if-eqz v1, :cond_41

    .line 1087
    .line 1088
    iget-object v2, v6, Lb0/U;->i:Lb0/S;

    .line 1089
    .line 1090
    if-eq v2, v1, :cond_41

    .line 1091
    .line 1092
    iget-boolean v2, v1, Lb0/S;->h:Z

    .line 1093
    .line 1094
    if-eqz v2, :cond_38

    .line 1095
    .line 1096
    goto/16 :goto_26

    .line 1097
    .line 1098
    :cond_38
    iget-object v7, v0, Lb0/L;->k:[Lb0/m0;

    .line 1099
    .line 1100
    iget-object v8, v1, Lb0/S;->o:Lu0/v;

    .line 1101
    .line 1102
    const/4 v2, 0x0

    .line 1103
    const/4 v9, 0x1

    .line 1104
    :goto_21
    array-length v3, v7

    .line 1105
    if-ge v2, v3, :cond_3d

    .line 1106
    .line 1107
    aget-object v3, v7, v2

    .line 1108
    .line 1109
    invoke-virtual {v3}, Lb0/m0;->c()I

    .line 1110
    .line 1111
    .line 1112
    move-result v3

    .line 1113
    aget-object v4, v7, v2

    .line 1114
    .line 1115
    iget-object v5, v0, Lb0/L;->x:LX2/h;

    .line 1116
    .line 1117
    iget-object v10, v4, Lb0/m0;->a:Lb0/a;

    .line 1118
    .line 1119
    invoke-virtual {v4, v10, v1, v8, v5}, Lb0/m0;->j(Lb0/a;Lb0/S;Lu0/v;LX2/h;)I

    .line 1120
    .line 1121
    .line 1122
    move-result v10

    .line 1123
    iget-object v11, v4, Lb0/m0;->c:Lb0/a;

    .line 1124
    .line 1125
    invoke-virtual {v4, v11, v1, v8, v5}, Lb0/m0;->j(Lb0/a;Lb0/S;Lu0/v;LX2/h;)I

    .line 1126
    .line 1127
    .line 1128
    move-result v4

    .line 1129
    const/4 v5, 0x1

    .line 1130
    if-ne v10, v5, :cond_39

    .line 1131
    .line 1132
    move v10, v4

    .line 1133
    :cond_39
    and-int/lit8 v4, v10, 0x2

    .line 1134
    .line 1135
    if-eqz v4, :cond_3b

    .line 1136
    .line 1137
    iget-boolean v4, v0, Lb0/L;->d0:Z

    .line 1138
    .line 1139
    if-eqz v4, :cond_3b

    .line 1140
    .line 1141
    if-nez v4, :cond_3a

    .line 1142
    .line 1143
    goto :goto_22

    .line 1144
    :cond_3a
    const/4 v4, 0x0

    .line 1145
    iput-boolean v4, v0, Lb0/L;->d0:Z

    .line 1146
    .line 1147
    iget-object v4, v0, Lb0/L;->R:Lb0/e0;

    .line 1148
    .line 1149
    iget-boolean v4, v4, Lb0/e0;->p:Z

    .line 1150
    .line 1151
    if-eqz v4, :cond_3b

    .line 1152
    .line 1153
    iget-object v4, v0, Lb0/L;->r:LX/D;

    .line 1154
    .line 1155
    const/4 v5, 0x2

    .line 1156
    invoke-virtual {v4, v5}, LX/D;->e(I)Z

    .line 1157
    .line 1158
    .line 1159
    :cond_3b
    :goto_22
    iget v4, v0, Lb0/L;->e0:I

    .line 1160
    .line 1161
    aget-object v5, v7, v2

    .line 1162
    .line 1163
    invoke-virtual {v5}, Lb0/m0;->c()I

    .line 1164
    .line 1165
    .line 1166
    move-result v5

    .line 1167
    sub-int/2addr v3, v5

    .line 1168
    sub-int/2addr v4, v3

    .line 1169
    iput v4, v0, Lb0/L;->e0:I

    .line 1170
    .line 1171
    and-int/lit8 v3, v10, 0x1

    .line 1172
    .line 1173
    if-eqz v3, :cond_3c

    .line 1174
    .line 1175
    const/4 v3, 0x1

    .line 1176
    goto :goto_23

    .line 1177
    :cond_3c
    const/4 v3, 0x0

    .line 1178
    :goto_23
    and-int/2addr v9, v3

    .line 1179
    add-int/lit8 v2, v2, 0x1

    .line 1180
    .line 1181
    goto :goto_21

    .line 1182
    :cond_3d
    if-eqz v9, :cond_40

    .line 1183
    .line 1184
    const/4 v2, 0x0

    .line 1185
    :goto_24
    array-length v3, v7

    .line 1186
    if-ge v2, v3, :cond_40

    .line 1187
    .line 1188
    invoke-virtual {v8, v2}, Lu0/v;->b(I)Z

    .line 1189
    .line 1190
    .line 1191
    move-result v3

    .line 1192
    if-eqz v3, :cond_3f

    .line 1193
    .line 1194
    aget-object v3, v7, v2

    .line 1195
    .line 1196
    invoke-virtual {v3, v1}, Lb0/m0;->d(Lb0/S;)Lb0/a;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v3

    .line 1200
    if-eqz v3, :cond_3e

    .line 1201
    .line 1202
    const/4 v3, 0x1

    .line 1203
    goto :goto_25

    .line 1204
    :cond_3e
    const/4 v3, 0x0

    .line 1205
    :goto_25
    if-nez v3, :cond_3f

    .line 1206
    .line 1207
    const/4 v3, 0x0

    .line 1208
    invoke-virtual {v1}, Lb0/S;->e()J

    .line 1209
    .line 1210
    .line 1211
    move-result-wide v4

    .line 1212
    invoke-virtual/range {v0 .. v5}, Lb0/L;->j(Lb0/S;IZJ)V

    .line 1213
    .line 1214
    .line 1215
    :cond_3f
    add-int/lit8 v2, v2, 0x1

    .line 1216
    .line 1217
    goto :goto_24

    .line 1218
    :cond_40
    if-eqz v9, :cond_41

    .line 1219
    .line 1220
    iget-object v1, v6, Lb0/U;->j:Lb0/S;

    .line 1221
    .line 1222
    const/4 v5, 0x1

    .line 1223
    iput-boolean v5, v1, Lb0/S;->h:Z

    .line 1224
    .line 1225
    :cond_41
    :goto_26
    iget-object v10, v0, Lb0/L;->k:[Lb0/m0;

    .line 1226
    .line 1227
    iget-object v11, v0, Lb0/L;->B:Lb0/U;

    .line 1228
    .line 1229
    const/4 v1, 0x0

    .line 1230
    :goto_27
    invoke-virtual {v0}, Lb0/L;->q0()Z

    .line 1231
    .line 1232
    .line 1233
    move-result v2

    .line 1234
    if-nez v2, :cond_42

    .line 1235
    .line 1236
    goto/16 :goto_32

    .line 1237
    .line 1238
    :cond_42
    iget-boolean v2, v0, Lb0/L;->V:Z

    .line 1239
    .line 1240
    if-eqz v2, :cond_43

    .line 1241
    .line 1242
    goto/16 :goto_32

    .line 1243
    .line 1244
    :cond_43
    iget-object v2, v11, Lb0/U;->i:Lb0/S;

    .line 1245
    .line 1246
    if-nez v2, :cond_44

    .line 1247
    .line 1248
    goto/16 :goto_32

    .line 1249
    .line 1250
    :cond_44
    iget-object v2, v2, Lb0/S;->m:Lb0/S;

    .line 1251
    .line 1252
    if-eqz v2, :cond_54

    .line 1253
    .line 1254
    iget-wide v3, v0, Lb0/L;->g0:J

    .line 1255
    .line 1256
    invoke-virtual {v2}, Lb0/S;->e()J

    .line 1257
    .line 1258
    .line 1259
    move-result-wide v5

    .line 1260
    cmp-long v3, v3, v5

    .line 1261
    .line 1262
    if-ltz v3, :cond_54

    .line 1263
    .line 1264
    iget-boolean v2, v2, Lb0/S;->h:Z

    .line 1265
    .line 1266
    if-eqz v2, :cond_54

    .line 1267
    .line 1268
    if-eqz v1, :cond_45

    .line 1269
    .line 1270
    invoke-virtual {v0}, Lb0/L;->E()V

    .line 1271
    .line 1272
    .line 1273
    :cond_45
    const/4 v1, 0x0

    .line 1274
    iput-boolean v1, v0, Lb0/L;->o0:Z

    .line 1275
    .line 1276
    invoke-virtual {v11}, Lb0/U;->a()Lb0/S;

    .line 1277
    .line 1278
    .line 1279
    move-result-object v12

    .line 1280
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1281
    .line 1282
    .line 1283
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 1284
    .line 1285
    iget-object v1, v1, Lb0/e0;->b:Lr0/B;

    .line 1286
    .line 1287
    iget-object v1, v1, Lr0/B;->a:Ljava/lang/Object;

    .line 1288
    .line 1289
    iget-object v2, v12, Lb0/S;->g:Lb0/T;

    .line 1290
    .line 1291
    iget-object v2, v2, Lb0/T;->a:Lr0/B;

    .line 1292
    .line 1293
    iget-object v2, v2, Lr0/B;->a:Ljava/lang/Object;

    .line 1294
    .line 1295
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1296
    .line 1297
    .line 1298
    move-result v1

    .line 1299
    if-eqz v1, :cond_46

    .line 1300
    .line 1301
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 1302
    .line 1303
    iget-object v1, v1, Lb0/e0;->b:Lr0/B;

    .line 1304
    .line 1305
    iget v2, v1, Lr0/B;->b:I

    .line 1306
    .line 1307
    const/4 v3, -0x1

    .line 1308
    if-ne v2, v3, :cond_46

    .line 1309
    .line 1310
    iget-object v2, v12, Lb0/S;->g:Lb0/T;

    .line 1311
    .line 1312
    iget-object v2, v2, Lb0/T;->a:Lr0/B;

    .line 1313
    .line 1314
    iget v4, v2, Lr0/B;->b:I

    .line 1315
    .line 1316
    if-ne v4, v3, :cond_46

    .line 1317
    .line 1318
    iget v1, v1, Lr0/B;->e:I

    .line 1319
    .line 1320
    iget v2, v2, Lr0/B;->e:I

    .line 1321
    .line 1322
    if-eq v1, v2, :cond_46

    .line 1323
    .line 1324
    const/4 v1, 0x1

    .line 1325
    goto :goto_28

    .line 1326
    :cond_46
    const/4 v1, 0x0

    .line 1327
    :goto_28
    iget-object v2, v12, Lb0/S;->g:Lb0/T;

    .line 1328
    .line 1329
    move v3, v1

    .line 1330
    iget-object v1, v2, Lb0/T;->a:Lr0/B;

    .line 1331
    .line 1332
    iget-wide v4, v2, Lb0/T;->b:J

    .line 1333
    .line 1334
    iget-wide v6, v2, Lb0/T;->c:J

    .line 1335
    .line 1336
    const/16 v19, 0x1

    .line 1337
    .line 1338
    xor-int/lit8 v8, v3, 0x1

    .line 1339
    .line 1340
    const/4 v9, 0x0

    .line 1341
    move-wide v2, v4

    .line 1342
    move-wide v4, v6

    .line 1343
    move-wide v6, v2

    .line 1344
    invoke-virtual/range {v0 .. v9}, Lb0/L;->y(Lr0/B;JJJZI)Lb0/e0;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v1

    .line 1348
    iput-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 1349
    .line 1350
    invoke-virtual {v0}, Lb0/L;->P()V

    .line 1351
    .line 1352
    .line 1353
    invoke-virtual {v0}, Lb0/L;->A0()V

    .line 1354
    .line 1355
    .line 1356
    invoke-virtual {v0}, Lb0/L;->d()Z

    .line 1357
    .line 1358
    .line 1359
    move-result v1

    .line 1360
    if-eqz v1, :cond_4d

    .line 1361
    .line 1362
    iget-object v1, v11, Lb0/U;->k:Lb0/S;

    .line 1363
    .line 1364
    if-ne v12, v1, :cond_4d

    .line 1365
    .line 1366
    array-length v1, v10

    .line 1367
    const/4 v2, 0x0

    .line 1368
    :goto_29
    if-ge v2, v1, :cond_4d

    .line 1369
    .line 1370
    aget-object v3, v10, v2

    .line 1371
    .line 1372
    iget v4, v3, Lb0/m0;->d:I

    .line 1373
    .line 1374
    const/4 v7, 0x3

    .line 1375
    const/4 v5, 0x4

    .line 1376
    if-eq v4, v7, :cond_47

    .line 1377
    .line 1378
    if-ne v4, v5, :cond_48

    .line 1379
    .line 1380
    :cond_47
    const/4 v6, 0x2

    .line 1381
    const/4 v7, 0x0

    .line 1382
    goto :goto_2a

    .line 1383
    :cond_48
    const/4 v6, 0x2

    .line 1384
    if-ne v4, v6, :cond_49

    .line 1385
    .line 1386
    const/4 v7, 0x0

    .line 1387
    iput v7, v3, Lb0/m0;->d:I

    .line 1388
    .line 1389
    goto :goto_2e

    .line 1390
    :cond_49
    const/4 v7, 0x0

    .line 1391
    goto :goto_2e

    .line 1392
    :goto_2a
    if-ne v4, v5, :cond_4a

    .line 1393
    .line 1394
    move/from16 v4, v19

    .line 1395
    .line 1396
    goto :goto_2b

    .line 1397
    :cond_4a
    move v4, v7

    .line 1398
    :goto_2b
    iget-object v5, v3, Lb0/m0;->a:Lb0/a;

    .line 1399
    .line 1400
    iget-object v8, v3, Lb0/m0;->c:Lb0/a;

    .line 1401
    .line 1402
    const/16 v9, 0x11

    .line 1403
    .line 1404
    if-eqz v4, :cond_4b

    .line 1405
    .line 1406
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1407
    .line 1408
    .line 1409
    invoke-interface {v8, v9, v5}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 1410
    .line 1411
    .line 1412
    goto :goto_2c

    .line 1413
    :cond_4b
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1414
    .line 1415
    .line 1416
    invoke-interface {v5, v9, v8}, Lb0/h0;->b(ILjava/lang/Object;)V

    .line 1417
    .line 1418
    .line 1419
    :goto_2c
    iget v4, v3, Lb0/m0;->d:I

    .line 1420
    .line 1421
    const/4 v5, 0x4

    .line 1422
    if-ne v4, v5, :cond_4c

    .line 1423
    .line 1424
    move v4, v7

    .line 1425
    goto :goto_2d

    .line 1426
    :cond_4c
    move/from16 v4, v19

    .line 1427
    .line 1428
    :goto_2d
    iput v4, v3, Lb0/m0;->d:I

    .line 1429
    .line 1430
    :goto_2e
    add-int/lit8 v2, v2, 0x1

    .line 1431
    .line 1432
    goto :goto_29

    .line 1433
    :cond_4d
    const/4 v5, 0x4

    .line 1434
    const/4 v6, 0x2

    .line 1435
    const/4 v7, 0x0

    .line 1436
    iget-object v1, v0, Lb0/L;->R:Lb0/e0;

    .line 1437
    .line 1438
    iget v1, v1, Lb0/e0;->e:I

    .line 1439
    .line 1440
    const/4 v2, 0x3

    .line 1441
    if-ne v1, v2, :cond_4e

    .line 1442
    .line 1443
    invoke-virtual {v0}, Lb0/L;->s0()V

    .line 1444
    .line 1445
    .line 1446
    :cond_4e
    iget-object v1, v11, Lb0/U;->i:Lb0/S;

    .line 1447
    .line 1448
    iget-object v1, v1, Lb0/S;->o:Lu0/v;

    .line 1449
    .line 1450
    move v3, v7

    .line 1451
    :goto_2f
    array-length v4, v10

    .line 1452
    if-ge v3, v4, :cond_53

    .line 1453
    .line 1454
    invoke-virtual {v1, v3}, Lu0/v;->b(I)Z

    .line 1455
    .line 1456
    .line 1457
    move-result v4

    .line 1458
    if-nez v4, :cond_4f

    .line 1459
    .line 1460
    goto :goto_31

    .line 1461
    :cond_4f
    aget-object v4, v10, v3

    .line 1462
    .line 1463
    iget-object v8, v4, Lb0/m0;->c:Lb0/a;

    .line 1464
    .line 1465
    iget-object v4, v4, Lb0/m0;->a:Lb0/a;

    .line 1466
    .line 1467
    invoke-static {v4}, Lb0/m0;->h(Lb0/a;)Z

    .line 1468
    .line 1469
    .line 1470
    move-result v9

    .line 1471
    if-eqz v9, :cond_50

    .line 1472
    .line 1473
    invoke-virtual {v4}, Lb0/a;->h()V

    .line 1474
    .line 1475
    .line 1476
    goto :goto_31

    .line 1477
    :cond_50
    if-eqz v8, :cond_52

    .line 1478
    .line 1479
    iget v4, v8, Lb0/a;->r:I

    .line 1480
    .line 1481
    if-eqz v4, :cond_51

    .line 1482
    .line 1483
    move/from16 v4, v19

    .line 1484
    .line 1485
    goto :goto_30

    .line 1486
    :cond_51
    move v4, v7

    .line 1487
    :goto_30
    if-eqz v4, :cond_52

    .line 1488
    .line 1489
    invoke-virtual {v8}, Lb0/a;->h()V

    .line 1490
    .line 1491
    .line 1492
    :cond_52
    :goto_31
    add-int/lit8 v3, v3, 0x1

    .line 1493
    .line 1494
    goto :goto_2f

    .line 1495
    :cond_53
    move/from16 v1, v19

    .line 1496
    .line 1497
    goto/16 :goto_27

    .line 1498
    .line 1499
    :cond_54
    :goto_32
    iget-object v1, v0, Lb0/L;->m0:Lb0/n;

    .line 1500
    .line 1501
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1502
    .line 1503
    .line 1504
    :cond_55
    :goto_33
    return-void
.end method

.method public final z0(IIIZ)V
    .locals 6

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    move p4, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p4, v2

    .line 11
    :goto_0
    const/4 v3, 0x2

    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    move p3, v3

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    if-ne p3, v3, :cond_2

    .line 17
    .line 18
    move p3, v1

    .line 19
    :cond_2
    :goto_1
    iget-boolean v0, p0, Lb0/L;->N:Z

    .line 20
    .line 21
    if-nez p1, :cond_3

    .line 22
    .line 23
    move p2, v1

    .line 24
    goto :goto_2

    .line 25
    :cond_3
    if-ne p2, v1, :cond_5

    .line 26
    .line 27
    if-eqz v0, :cond_4

    .line 28
    .line 29
    const/4 p2, 0x4

    .line 30
    goto :goto_2

    .line 31
    :cond_4
    move p2, v2

    .line 32
    :cond_5
    :goto_2
    iget-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 33
    .line 34
    iget-boolean v0, p1, Lb0/e0;->l:Z

    .line 35
    .line 36
    if-ne v0, p4, :cond_6

    .line 37
    .line 38
    iget v0, p1, Lb0/e0;->n:I

    .line 39
    .line 40
    if-ne v0, p2, :cond_6

    .line 41
    .line 42
    iget v0, p1, Lb0/e0;->m:I

    .line 43
    .line 44
    if-ne v0, p3, :cond_6

    .line 45
    .line 46
    goto :goto_5

    .line 47
    :cond_6
    invoke-virtual {p1, p3, p2, p4}, Lb0/e0;->e(IIZ)Lb0/e0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 52
    .line 53
    invoke-virtual {p0, v2, v2}, Lb0/L;->C0(ZZ)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lb0/L;->B:Lb0/U;

    .line 57
    .line 58
    iget-object p2, p1, Lb0/U;->i:Lb0/S;

    .line 59
    .line 60
    :goto_3
    if-eqz p2, :cond_9

    .line 61
    .line 62
    iget-object p3, p2, Lb0/S;->o:Lu0/v;

    .line 63
    .line 64
    iget-object p3, p3, Lu0/v;->c:[Lu0/r;

    .line 65
    .line 66
    array-length v0, p3

    .line 67
    move v4, v2

    .line 68
    :goto_4
    if-ge v4, v0, :cond_8

    .line 69
    .line 70
    aget-object v5, p3, v4

    .line 71
    .line 72
    if-eqz v5, :cond_7

    .line 73
    .line 74
    invoke-interface {v5, p4}, Lu0/r;->a(Z)V

    .line 75
    .line 76
    .line 77
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_8
    iget-object p2, p2, Lb0/S;->m:Lb0/S;

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_9
    invoke-virtual {p0}, Lb0/L;->q0()Z

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    if-nez p2, :cond_b

    .line 88
    .line 89
    invoke-virtual {p0}, Lb0/L;->u0()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Lb0/L;->A0()V

    .line 93
    .line 94
    .line 95
    iget-object p2, p0, Lb0/L;->R:Lb0/e0;

    .line 96
    .line 97
    iget-boolean p3, p2, Lb0/e0;->p:Z

    .line 98
    .line 99
    if-eqz p3, :cond_a

    .line 100
    .line 101
    invoke-virtual {p2, v2}, Lb0/e0;->i(Z)Lb0/e0;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    iput-object p2, p0, Lb0/L;->R:Lb0/e0;

    .line 106
    .line 107
    :cond_a
    iget-wide p2, p0, Lb0/L;->g0:J

    .line 108
    .line 109
    invoke-virtual {p1, p2, p3}, Lb0/U;->m(J)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_b
    iget-object p1, p0, Lb0/L;->R:Lb0/e0;

    .line 114
    .line 115
    iget p1, p1, Lb0/e0;->e:I

    .line 116
    .line 117
    const/4 p2, 0x3

    .line 118
    iget-object p3, p0, Lb0/L;->r:LX/D;

    .line 119
    .line 120
    if-ne p1, p2, :cond_c

    .line 121
    .line 122
    iget-object p1, p0, Lb0/L;->x:LX2/h;

    .line 123
    .line 124
    iput-boolean v1, p1, LX2/h;->l:Z

    .line 125
    .line 126
    iget-object p1, p1, LX2/h;->m:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast p1, Lb0/p0;

    .line 129
    .line 130
    invoke-virtual {p1}, Lb0/p0;->f()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, Lb0/L;->s0()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p3, v3}, LX/D;->e(I)Z

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :cond_c
    if-ne p1, v3, :cond_d

    .line 141
    .line 142
    invoke-virtual {p3, v3}, LX/D;->e(I)Z

    .line 143
    .line 144
    .line 145
    :cond_d
    :goto_5
    return-void
.end method
