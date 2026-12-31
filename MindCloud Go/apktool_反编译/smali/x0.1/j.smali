.class public final Lx0/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final k:Landroid/os/Handler;

.field public final synthetic l:Lx0/k;


# direct methods
.method public constructor <init>(Lx0/k;Lk0/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/j;->l:Lx0/k;

    .line 5
    .line 6
    invoke-static {p0}, LX/G;->o(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lx0/j;->k:Landroid/os/Handler;

    .line 11
    .line 12
    invoke-interface {p2, p0, p1}, Lk0/k;->j(Lx0/j;Landroid/os/Handler;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 9

    .line 1
    iget-object v1, p0, Lx0/j;->l:Lx0/k;

    .line 2
    .line 3
    iget-object v3, v1, Lx0/k;->T0:Ld0/o;

    .line 4
    .line 5
    iget-object v0, v1, Lx0/k;->D1:Lx0/j;

    .line 6
    .line 7
    if-ne p0, v0, :cond_6

    .line 8
    .line 9
    iget-object v0, v1, Lk0/r;->X:Lk0/k;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const-wide v4, 0x7fffffffffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    cmp-long v0, p1, v4

    .line 20
    .line 21
    const/4 v8, 0x1

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    iput-boolean v8, v1, Lk0/r;->E0:Z

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    :try_start_0
    invoke-virtual {v1, p1, p2}, Lk0/r;->C0(J)V

    .line 28
    .line 29
    .line 30
    iget-object v0, v1, Lx0/k;->y1:LU/e0;

    .line 31
    .line 32
    sget-object v2, LU/e0;->d:LU/e0;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, LU/e0;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    iget-object v2, v1, Lx0/k;->z1:LU/e0;

    .line 41
    .line 42
    invoke-virtual {v0, v2}, LU/e0;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_2

    .line 47
    .line 48
    iput-object v0, v1, Lx0/k;->z1:LU/e0;

    .line 49
    .line 50
    invoke-virtual {v3, v0}, Ld0/o;->b(LU/e0;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object v0, v1, Lk0/r;->G0:Lb0/c;

    .line 54
    .line 55
    iget v2, v0, Lb0/c;->e:I

    .line 56
    .line 57
    add-int/2addr v2, v8

    .line 58
    iput v2, v0, Lb0/c;->e:I

    .line 59
    .line 60
    iget-object v0, v1, Lx0/k;->W0:Lx0/t;

    .line 61
    .line 62
    iget v2, v0, Lx0/t;->e:I

    .line 63
    .line 64
    const/4 v4, 0x3

    .line 65
    if-eq v2, v4, :cond_3

    .line 66
    .line 67
    move v2, v8

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    const/4 v2, 0x0

    .line 70
    :goto_0
    iput v4, v0, Lx0/t;->e:I

    .line 71
    .line 72
    iget-object v4, v0, Lx0/t;->l:LX/B;

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    invoke-static {v4, v5}, LX/G;->M(J)J

    .line 82
    .line 83
    .line 84
    move-result-wide v4

    .line 85
    iput-wide v4, v0, Lx0/t;->g:J

    .line 86
    .line 87
    if-eqz v2, :cond_5

    .line 88
    .line 89
    iget-object v4, v1, Lx0/k;->i1:Landroid/view/Surface;

    .line 90
    .line 91
    if-eqz v4, :cond_5

    .line 92
    .line 93
    iget-object v0, v3, Ld0/o;->a:Landroid/os/Handler;

    .line 94
    .line 95
    if-eqz v0, :cond_4

    .line 96
    .line 97
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 98
    .line 99
    .line 100
    move-result-wide v5

    .line 101
    new-instance v2, Lio/sentry/android/core/m;

    .line 102
    .line 103
    const/4 v7, 0x2

    .line 104
    invoke-direct/range {v2 .. v7}, Lio/sentry/android/core/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;JI)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 108
    .line 109
    .line 110
    :cond_4
    iput-boolean v8, v1, Lx0/k;->l1:Z

    .line 111
    .line 112
    :cond_5
    invoke-virtual {v1, p1, p2}, Lx0/k;->h0(J)V
    :try_end_0
    .catch Lb0/j; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :catch_0
    move-exception v0

    .line 117
    move-object p1, v0

    .line 118
    iput-object p1, v1, Lk0/r;->F0:Lb0/j;

    .line 119
    .line 120
    :cond_6
    :goto_1
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 6

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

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
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 8
    .line 9
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 10
    .line 11
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 12
    .line 13
    int-to-long v0, v0

    .line 14
    const-wide v2, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr v0, v2

    .line 20
    const/16 v4, 0x20

    .line 21
    .line 22
    shl-long/2addr v0, v4

    .line 23
    int-to-long v4, p1

    .line 24
    and-long/2addr v2, v4

    .line 25
    or-long/2addr v0, v2

    .line 26
    invoke-virtual {p0, v0, v1}, Lx0/j;->a(J)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    return p1
.end method
