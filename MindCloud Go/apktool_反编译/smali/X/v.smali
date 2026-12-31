.class public final LX/v;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public b:Ljava/lang/Object;

.field public c:I

.field public d:I

.field public e:J

.field public f:J

.field public g:Z

.field public h:J

.field public final synthetic i:LX/z;


# direct methods
.method public constructor <init>(LX/z;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/v;->i:LX/z;

    .line 5
    .line 6
    iput p2, p0, LX/v;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LX/v;->a:I

    .line 4
    .line 5
    iget-object v2, v0, LX/v;->i:LX/z;

    .line 6
    .line 7
    iget-object v3, v2, LX/z;->a:Lb0/E;

    .line 8
    .line 9
    invoke-virtual {v3}, Lb0/E;->w()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/4 v5, 0x2

    .line 14
    if-ne v3, v5, :cond_0

    .line 15
    .line 16
    iget-object v3, v2, LX/z;->a:Lb0/E;

    .line 17
    .line 18
    invoke-virtual {v3}, Lb0/E;->v()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    iget-object v3, v2, LX/z;->a:Lb0/E;

    .line 25
    .line 26
    invoke-virtual {v3}, Lb0/E;->N()V

    .line 27
    .line 28
    .line 29
    iget-object v3, v3, Lb0/E;->i0:Lb0/e0;

    .line 30
    .line 31
    iget v3, v3, Lb0/e0;->n:I

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    :cond_0
    const/4 v3, 0x1

    .line 36
    goto/16 :goto_1

    .line 37
    .line 38
    :cond_1
    iget-object v3, v2, LX/z;->a:Lb0/E;

    .line 39
    .line 40
    invoke-virtual {v3}, Lb0/E;->s()LU/T;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v3}, LU/T;->p()Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-eqz v6, :cond_2

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    iget-object v6, v2, LX/z;->a:Lb0/E;

    .line 53
    .line 54
    invoke-virtual {v6}, Lb0/E;->p()I

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    invoke-virtual {v3, v6}, LU/T;->l(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    :goto_0
    iget-object v7, v2, LX/z;->a:Lb0/E;

    .line 63
    .line 64
    invoke-virtual {v7}, Lb0/E;->m()I

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    iget-object v8, v2, LX/z;->a:Lb0/E;

    .line 69
    .line 70
    invoke-virtual {v8}, Lb0/E;->n()I

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    iget-object v9, v2, LX/z;->a:Lb0/E;

    .line 75
    .line 76
    invoke-virtual {v9}, Lb0/E;->k()J

    .line 77
    .line 78
    .line 79
    move-result-wide v9

    .line 80
    iget-object v11, v2, LX/z;->a:Lb0/E;

    .line 81
    .line 82
    invoke-virtual {v11}, Lb0/E;->q()J

    .line 83
    .line 84
    .line 85
    move-result-wide v11

    .line 86
    sub-long v11, v9, v11

    .line 87
    .line 88
    const-wide/16 v13, 0x0

    .line 89
    .line 90
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 91
    .line 92
    .line 93
    move-result-wide v11

    .line 94
    iget-object v15, v2, LX/z;->a:Lb0/E;

    .line 95
    .line 96
    invoke-virtual {v15}, Lb0/E;->N()V

    .line 97
    .line 98
    .line 99
    iget-object v15, v15, Lb0/E;->i0:Lb0/e0;

    .line 100
    .line 101
    iget-wide v4, v15, Lb0/e0;->r:J

    .line 102
    .line 103
    invoke-static {v4, v5}, LX/G;->Z(J)J

    .line 104
    .line 105
    .line 106
    move-result-wide v4

    .line 107
    sub-long/2addr v4, v11

    .line 108
    invoke-static {v13, v14, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 109
    .line 110
    .line 111
    move-result-wide v4

    .line 112
    if-eqz v6, :cond_3

    .line 113
    .line 114
    const/4 v11, -0x1

    .line 115
    if-ne v7, v11, :cond_3

    .line 116
    .line 117
    iget-object v11, v2, LX/z;->e:LU/Q;

    .line 118
    .line 119
    invoke-virtual {v3, v6, v11}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    iget-wide v11, v3, LU/Q;->e:J

    .line 124
    .line 125
    invoke-static {v11, v12}, LX/G;->Z(J)J

    .line 126
    .line 127
    .line 128
    move-result-wide v11

    .line 129
    sub-long/2addr v9, v11

    .line 130
    :cond_3
    iget-object v3, v2, LX/z;->d:LX/B;

    .line 131
    .line 132
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 136
    .line 137
    .line 138
    move-result-wide v11

    .line 139
    iget-boolean v3, v0, LX/v;->g:Z

    .line 140
    .line 141
    if-eqz v3, :cond_5

    .line 142
    .line 143
    iget-object v3, v0, LX/v;->b:Ljava/lang/Object;

    .line 144
    .line 145
    invoke-static {v6, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-eqz v3, :cond_5

    .line 150
    .line 151
    iget v3, v0, LX/v;->c:I

    .line 152
    .line 153
    if-ne v7, v3, :cond_5

    .line 154
    .line 155
    iget v3, v0, LX/v;->d:I

    .line 156
    .line 157
    if-ne v8, v3, :cond_5

    .line 158
    .line 159
    iget-wide v13, v0, LX/v;->e:J

    .line 160
    .line 161
    cmp-long v3, v9, v13

    .line 162
    .line 163
    if-nez v3, :cond_5

    .line 164
    .line 165
    iget-wide v13, v0, LX/v;->f:J

    .line 166
    .line 167
    cmp-long v3, v4, v13

    .line 168
    .line 169
    if-nez v3, :cond_5

    .line 170
    .line 171
    iget-wide v3, v0, LX/v;->h:J

    .line 172
    .line 173
    sub-long/2addr v11, v3

    .line 174
    int-to-long v3, v1

    .line 175
    cmp-long v3, v11, v3

    .line 176
    .line 177
    if-ltz v3, :cond_4

    .line 178
    .line 179
    iget-object v2, v2, LX/z;->c:Lb0/z;

    .line 180
    .line 181
    new-instance v3, LX/A;

    .line 182
    .line 183
    const/4 v4, 0x1

    .line 184
    invoke-direct {v3, v4, v1}, LX/A;-><init>(II)V

    .line 185
    .line 186
    .line 187
    iget-object v1, v2, Lb0/z;->k:Lb0/E;

    .line 188
    .line 189
    new-instance v2, Lb0/j;

    .line 190
    .line 191
    const/16 v4, 0x3eb

    .line 192
    .line 193
    const/4 v5, 0x2

    .line 194
    invoke-direct {v2, v5, v3, v4}, Lb0/j;-><init>(ILjava/lang/Exception;I)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, v2}, Lb0/E;->I(Lb0/j;)V

    .line 198
    .line 199
    .line 200
    :cond_4
    return-void

    .line 201
    :cond_5
    const/4 v3, 0x1

    .line 202
    iput-boolean v3, v0, LX/v;->g:Z

    .line 203
    .line 204
    iput-wide v11, v0, LX/v;->h:J

    .line 205
    .line 206
    iput-object v6, v0, LX/v;->b:Ljava/lang/Object;

    .line 207
    .line 208
    iput v7, v0, LX/v;->c:I

    .line 209
    .line 210
    iput v8, v0, LX/v;->d:I

    .line 211
    .line 212
    iput-wide v9, v0, LX/v;->e:J

    .line 213
    .line 214
    iput-wide v4, v0, LX/v;->f:J

    .line 215
    .line 216
    iget-object v4, v2, LX/z;->f:LX/D;

    .line 217
    .line 218
    invoke-virtual {v4, v3}, LX/D;->d(I)V

    .line 219
    .line 220
    .line 221
    iget-object v2, v2, LX/z;->f:LX/D;

    .line 222
    .line 223
    iget-object v2, v2, LX/D;->a:Landroid/os/Handler;

    .line 224
    .line 225
    int-to-long v4, v1

    .line 226
    invoke-virtual {v2, v3, v4, v5}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :goto_1
    iget-boolean v1, v0, LX/v;->g:Z

    .line 231
    .line 232
    if-eqz v1, :cond_6

    .line 233
    .line 234
    iget-object v1, v2, LX/z;->f:LX/D;

    .line 235
    .line 236
    invoke-virtual {v1, v3}, LX/D;->d(I)V

    .line 237
    .line 238
    .line 239
    :cond_6
    const/4 v1, 0x0

    .line 240
    iput-boolean v1, v0, LX/v;->g:Z

    .line 241
    .line 242
    return-void
.end method
