.class public final LX/x;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public b:Ljava/lang/Object;

.field public c:I

.field public d:I

.field public e:Z

.field public f:J

.field public final synthetic g:LX/z;


# direct methods
.method public constructor <init>(LX/z;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/x;->g:LX/z;

    .line 5
    .line 6
    iput p2, p0, LX/x;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LX/x;->g:LX/z;

    .line 4
    .line 5
    iget-object v2, v1, LX/z;->e:LU/Q;

    .line 6
    .line 7
    iget-object v3, v1, LX/z;->f:LX/D;

    .line 8
    .line 9
    iget-object v4, v1, LX/z;->a:Lb0/E;

    .line 10
    .line 11
    invoke-virtual {v4}, Lb0/E;->s()LU/T;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v5}, LU/T;->p()Z

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    if-eqz v6, :cond_0

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v4}, Lb0/E;->p()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    invoke-virtual {v5, v6}, LU/T;->l(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    :goto_0
    invoke-virtual {v4}, Lb0/E;->m()I

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    invoke-virtual {v4}, Lb0/E;->n()I

    .line 36
    .line 37
    .line 38
    move-result v8

    .line 39
    invoke-virtual {v4}, Lb0/E;->q()J

    .line 40
    .line 41
    .line 42
    move-result-wide v9

    .line 43
    const/4 v11, -0x1

    .line 44
    if-eqz v6, :cond_1

    .line 45
    .line 46
    if-ne v7, v11, :cond_1

    .line 47
    .line 48
    invoke-virtual {v5, v6, v2}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 49
    .line 50
    .line 51
    iget-wide v14, v2, LU/Q;->e:J

    .line 52
    .line 53
    invoke-static {v14, v15}, LX/G;->Z(J)J

    .line 54
    .line 55
    .line 56
    move-result-wide v14

    .line 57
    sub-long/2addr v9, v14

    .line 58
    iget-wide v14, v2, LU/Q;->d:J

    .line 59
    .line 60
    invoke-static {v14, v15}, LX/G;->Z(J)J

    .line 61
    .line 62
    .line 63
    move-result-wide v14

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    if-eq v7, v11, :cond_2

    .line 66
    .line 67
    invoke-virtual {v4}, Lb0/E;->u()J

    .line 68
    .line 69
    .line 70
    move-result-wide v14

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    :goto_1
    invoke-virtual {v4}, Lb0/E;->w()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    const/4 v5, 0x0

    .line 82
    const/4 v11, 0x1

    .line 83
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    const/4 v12, 0x3

    .line 89
    if-ne v2, v12, :cond_3

    .line 90
    .line 91
    invoke-virtual {v4}, Lb0/E;->v()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_3

    .line 96
    .line 97
    invoke-virtual {v4}, Lb0/E;->N()V

    .line 98
    .line 99
    .line 100
    iget-object v2, v4, Lb0/E;->i0:Lb0/e0;

    .line 101
    .line 102
    iget v2, v2, Lb0/e0;->n:I

    .line 103
    .line 104
    if-nez v2, :cond_3

    .line 105
    .line 106
    move v2, v11

    .line 107
    goto :goto_2

    .line 108
    :cond_3
    move v2, v5

    .line 109
    :goto_2
    if-eqz v2, :cond_7

    .line 110
    .line 111
    cmp-long v13, v14, v16

    .line 112
    .line 113
    if-eqz v13, :cond_7

    .line 114
    .line 115
    cmp-long v13, v9, v14

    .line 116
    .line 117
    if-gez v13, :cond_4

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_4
    iget-object v2, v1, LX/z;->d:LX/B;

    .line 121
    .line 122
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 126
    .line 127
    .line 128
    move-result-wide v4

    .line 129
    iget-boolean v2, v0, LX/x;->e:Z

    .line 130
    .line 131
    iget v9, v0, LX/x;->a:I

    .line 132
    .line 133
    if-eqz v2, :cond_6

    .line 134
    .line 135
    iget-object v2, v0, LX/x;->b:Ljava/lang/Object;

    .line 136
    .line 137
    invoke-static {v6, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-eqz v2, :cond_6

    .line 142
    .line 143
    iget v2, v0, LX/x;->c:I

    .line 144
    .line 145
    if-ne v7, v2, :cond_6

    .line 146
    .line 147
    iget v2, v0, LX/x;->d:I

    .line 148
    .line 149
    if-ne v8, v2, :cond_6

    .line 150
    .line 151
    iget-wide v2, v0, LX/x;->f:J

    .line 152
    .line 153
    sub-long/2addr v4, v2

    .line 154
    int-to-long v2, v9

    .line 155
    cmp-long v2, v4, v2

    .line 156
    .line 157
    if-ltz v2, :cond_5

    .line 158
    .line 159
    iget-object v1, v1, LX/z;->c:Lb0/z;

    .line 160
    .line 161
    new-instance v2, LX/A;

    .line 162
    .line 163
    invoke-direct {v2, v12, v9}, LX/A;-><init>(II)V

    .line 164
    .line 165
    .line 166
    iget-object v1, v1, Lb0/z;->k:Lb0/E;

    .line 167
    .line 168
    new-instance v3, Lb0/j;

    .line 169
    .line 170
    const/4 v4, 0x2

    .line 171
    const/16 v5, 0x3eb

    .line 172
    .line 173
    invoke-direct {v3, v4, v2, v5}, Lb0/j;-><init>(ILjava/lang/Exception;I)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v1, v3}, Lb0/E;->I(Lb0/j;)V

    .line 177
    .line 178
    .line 179
    :cond_5
    return-void

    .line 180
    :cond_6
    iput-boolean v11, v0, LX/x;->e:Z

    .line 181
    .line 182
    iput-wide v4, v0, LX/x;->f:J

    .line 183
    .line 184
    iput-object v6, v0, LX/x;->b:Ljava/lang/Object;

    .line 185
    .line 186
    iput v7, v0, LX/x;->c:I

    .line 187
    .line 188
    iput v8, v0, LX/x;->d:I

    .line 189
    .line 190
    invoke-virtual {v3, v12}, LX/D;->d(I)V

    .line 191
    .line 192
    .line 193
    iget-object v1, v3, LX/D;->a:Landroid/os/Handler;

    .line 194
    .line 195
    int-to-long v2, v9

    .line 196
    invoke-virtual {v1, v12, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_7
    :goto_3
    invoke-virtual {v3, v12}, LX/D;->d(I)V

    .line 201
    .line 202
    .line 203
    if-eqz v2, :cond_8

    .line 204
    .line 205
    cmp-long v1, v14, v16

    .line 206
    .line 207
    if-eqz v1, :cond_8

    .line 208
    .line 209
    sub-long/2addr v14, v9

    .line 210
    long-to-float v1, v14

    .line 211
    invoke-virtual {v4}, Lb0/E;->N()V

    .line 212
    .line 213
    .line 214
    iget-object v2, v4, Lb0/E;->i0:Lb0/e0;

    .line 215
    .line 216
    iget-object v2, v2, Lb0/e0;->o:LU/J;

    .line 217
    .line 218
    iget v2, v2, LU/J;->a:F

    .line 219
    .line 220
    div-float/2addr v1, v2

    .line 221
    float-to-double v1, v1

    .line 222
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 223
    .line 224
    .line 225
    move-result-wide v1

    .line 226
    double-to-int v1, v1

    .line 227
    iget-object v2, v3, LX/D;->a:Landroid/os/Handler;

    .line 228
    .line 229
    int-to-long v3, v1

    .line 230
    invoke-virtual {v2, v12, v3, v4}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 231
    .line 232
    .line 233
    :cond_8
    iput-boolean v5, v0, LX/x;->e:Z

    .line 234
    .line 235
    return-void
.end method
