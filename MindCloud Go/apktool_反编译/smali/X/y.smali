.class public final LX/y;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public b:I

.field public c:Z

.field public d:J

.field public final synthetic e:LX/z;


# direct methods
.method public constructor <init>(LX/z;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/y;->e:LX/z;

    .line 5
    .line 6
    iput p2, p0, LX/y;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 9

    .line 1
    iget-object v0, p0, LX/y;->e:LX/z;

    .line 2
    .line 3
    iget-object v1, v0, LX/z;->f:LX/D;

    .line 4
    .line 5
    iget-object v2, v0, LX/z;->a:Lb0/E;

    .line 6
    .line 7
    invoke-virtual {v2}, Lb0/E;->N()V

    .line 8
    .line 9
    .line 10
    iget-object v3, v2, Lb0/E;->i0:Lb0/e0;

    .line 11
    .line 12
    iget v3, v3, Lb0/e0;->n:I

    .line 13
    .line 14
    invoke-virtual {v2}, Lb0/E;->v()Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    const/4 v5, 0x4

    .line 19
    if-eqz v4, :cond_3

    .line 20
    .line 21
    invoke-virtual {v2}, Lb0/E;->w()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    const/4 v6, 0x1

    .line 26
    if-eq v4, v6, :cond_3

    .line 27
    .line 28
    invoke-virtual {v2}, Lb0/E;->w()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eq v2, v5, :cond_3

    .line 33
    .line 34
    if-eqz v3, :cond_3

    .line 35
    .line 36
    if-ne v3, v6, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-object v2, v0, LX/z;->d:LX/B;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 45
    .line 46
    .line 47
    move-result-wide v7

    .line 48
    iget-boolean v2, p0, LX/y;->c:Z

    .line 49
    .line 50
    iget v4, p0, LX/y;->a:I

    .line 51
    .line 52
    if-eqz v2, :cond_2

    .line 53
    .line 54
    iget v2, p0, LX/y;->b:I

    .line 55
    .line 56
    if-ne v2, v3, :cond_2

    .line 57
    .line 58
    iget-wide v1, p0, LX/y;->d:J

    .line 59
    .line 60
    sub-long/2addr v7, v1

    .line 61
    int-to-long v1, v4

    .line 62
    cmp-long v1, v7, v1

    .line 63
    .line 64
    if-ltz v1, :cond_1

    .line 65
    .line 66
    iget-object v0, v0, LX/z;->c:Lb0/z;

    .line 67
    .line 68
    new-instance v1, LX/A;

    .line 69
    .line 70
    invoke-direct {v1, v5, v4}, LX/A;-><init>(II)V

    .line 71
    .line 72
    .line 73
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 74
    .line 75
    new-instance v2, Lb0/j;

    .line 76
    .line 77
    const/4 v3, 0x2

    .line 78
    const/16 v4, 0x3eb

    .line 79
    .line 80
    invoke-direct {v2, v3, v1, v4}, Lb0/j;-><init>(ILjava/lang/Exception;I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v2}, Lb0/E;->I(Lb0/j;)V

    .line 84
    .line 85
    .line 86
    :cond_1
    return-void

    .line 87
    :cond_2
    iput-boolean v6, p0, LX/y;->c:Z

    .line 88
    .line 89
    iput-wide v7, p0, LX/y;->d:J

    .line 90
    .line 91
    iput v3, p0, LX/y;->b:I

    .line 92
    .line 93
    invoke-virtual {v1, v5}, LX/D;->d(I)V

    .line 94
    .line 95
    .line 96
    iget-object v0, v1, LX/D;->a:Landroid/os/Handler;

    .line 97
    .line 98
    int-to-long v1, v4

    .line 99
    invoke-virtual {v0, v5, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_3
    :goto_0
    iget-boolean v0, p0, LX/y;->c:Z

    .line 104
    .line 105
    if-eqz v0, :cond_4

    .line 106
    .line 107
    invoke-virtual {v1, v5}, LX/D;->d(I)V

    .line 108
    .line 109
    .line 110
    :cond_4
    const/4 v0, 0x0

    .line 111
    iput-boolean v0, p0, LX/y;->c:Z

    .line 112
    .line 113
    return-void
.end method
