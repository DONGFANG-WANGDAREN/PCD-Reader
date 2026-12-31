.class public final LX/w;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public b:Ljava/lang/Object;

.field public c:I

.field public d:I

.field public e:J

.field public f:Z

.field public g:J

.field public final synthetic h:LX/z;


# direct methods
.method public constructor <init>(LX/z;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/w;->h:LX/z;

    .line 5
    .line 6
    iput p2, p0, LX/w;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 14

    .line 1
    iget-object v0, p0, LX/w;->h:LX/z;

    .line 2
    .line 3
    iget-object v1, v0, LX/z;->f:LX/D;

    .line 4
    .line 5
    iget-object v2, v0, LX/z;->a:Lb0/E;

    .line 6
    .line 7
    invoke-virtual {v2}, Lb0/E;->w()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, 0x2

    .line 13
    if-ne v3, v4, :cond_4

    .line 14
    .line 15
    invoke-virtual {v2}, Lb0/E;->v()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_4

    .line 20
    .line 21
    invoke-virtual {v2}, Lb0/E;->N()V

    .line 22
    .line 23
    .line 24
    iget-object v3, v2, Lb0/E;->i0:Lb0/e0;

    .line 25
    .line 26
    iget v3, v3, Lb0/e0;->n:I

    .line 27
    .line 28
    if-nez v3, :cond_4

    .line 29
    .line 30
    invoke-virtual {v2}, Lb0/E;->s()LU/T;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, LU/T;->p()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {v2}, Lb0/E;->p()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-virtual {v3, v4}, LU/T;->l(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    :goto_0
    invoke-virtual {v2}, Lb0/E;->m()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    invoke-virtual {v2}, Lb0/E;->n()I

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    invoke-virtual {v2}, Lb0/E;->q()J

    .line 59
    .line 60
    .line 61
    move-result-wide v8

    .line 62
    if-eqz v4, :cond_1

    .line 63
    .line 64
    const/4 v2, -0x1

    .line 65
    if-ne v6, v2, :cond_1

    .line 66
    .line 67
    iget-object v2, v0, LX/z;->e:LU/Q;

    .line 68
    .line 69
    invoke-virtual {v3, v4, v2}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iget-wide v2, v2, LU/Q;->e:J

    .line 74
    .line 75
    invoke-static {v2, v3}, LX/G;->Z(J)J

    .line 76
    .line 77
    .line 78
    move-result-wide v2

    .line 79
    sub-long/2addr v8, v2

    .line 80
    :cond_1
    iget-object v2, v0, LX/z;->d:LX/B;

    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 86
    .line 87
    .line 88
    move-result-wide v2

    .line 89
    iget-boolean v10, p0, LX/w;->f:Z

    .line 90
    .line 91
    iget v11, p0, LX/w;->a:I

    .line 92
    .line 93
    if-eqz v10, :cond_3

    .line 94
    .line 95
    iget-object v10, p0, LX/w;->b:Ljava/lang/Object;

    .line 96
    .line 97
    invoke-static {v4, v10}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    if-eqz v10, :cond_3

    .line 102
    .line 103
    iget v10, p0, LX/w;->c:I

    .line 104
    .line 105
    if-ne v6, v10, :cond_3

    .line 106
    .line 107
    iget v10, p0, LX/w;->d:I

    .line 108
    .line 109
    if-ne v7, v10, :cond_3

    .line 110
    .line 111
    iget-wide v12, p0, LX/w;->e:J

    .line 112
    .line 113
    cmp-long v10, v8, v12

    .line 114
    .line 115
    if-nez v10, :cond_3

    .line 116
    .line 117
    iget-wide v6, p0, LX/w;->g:J

    .line 118
    .line 119
    sub-long/2addr v2, v6

    .line 120
    int-to-long v6, v11

    .line 121
    cmp-long v1, v2, v6

    .line 122
    .line 123
    if-ltz v1, :cond_2

    .line 124
    .line 125
    iget-object v0, v0, LX/z;->c:Lb0/z;

    .line 126
    .line 127
    new-instance v1, LX/A;

    .line 128
    .line 129
    invoke-direct {v1, v5, v11}, LX/A;-><init>(II)V

    .line 130
    .line 131
    .line 132
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 133
    .line 134
    new-instance v2, Lb0/j;

    .line 135
    .line 136
    const/16 v3, 0x3eb

    .line 137
    .line 138
    invoke-direct {v2, v5, v1, v3}, Lb0/j;-><init>(ILjava/lang/Exception;I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v2}, Lb0/E;->I(Lb0/j;)V

    .line 142
    .line 143
    .line 144
    :cond_2
    return-void

    .line 145
    :cond_3
    const/4 v0, 0x1

    .line 146
    iput-boolean v0, p0, LX/w;->f:Z

    .line 147
    .line 148
    iput-wide v2, p0, LX/w;->g:J

    .line 149
    .line 150
    iput-object v4, p0, LX/w;->b:Ljava/lang/Object;

    .line 151
    .line 152
    iput v6, p0, LX/w;->c:I

    .line 153
    .line 154
    iput v7, p0, LX/w;->d:I

    .line 155
    .line 156
    iput-wide v8, p0, LX/w;->e:J

    .line 157
    .line 158
    invoke-virtual {v1, v5}, LX/D;->d(I)V

    .line 159
    .line 160
    .line 161
    iget-object v0, v1, LX/D;->a:Landroid/os/Handler;

    .line 162
    .line 163
    int-to-long v1, v11

    .line 164
    invoke-virtual {v0, v5, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 165
    .line 166
    .line 167
    return-void

    .line 168
    :cond_4
    iget-boolean v0, p0, LX/w;->f:Z

    .line 169
    .line 170
    if-eqz v0, :cond_5

    .line 171
    .line 172
    invoke-virtual {v1, v5}, LX/D;->d(I)V

    .line 173
    .line 174
    .line 175
    :cond_5
    const/4 v0, 0x0

    .line 176
    iput-boolean v0, p0, LX/w;->f:Z

    .line 177
    .line 178
    return-void
.end method
