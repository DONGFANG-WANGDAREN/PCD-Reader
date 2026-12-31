.class public final Ld2/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt2/a;
.implements Lo0/i;


# instance fields
.field public k:J

.field public l:J

.field public m:I

.field public final n:Ljava/lang/Object;

.field public o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ld2/d;ILd2/b;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld2/r;->n:Ljava/lang/Object;

    iput p2, p0, Ld2/r;->m:I

    iput-object p3, p0, Ld2/r;->o:Ljava/lang/Object;

    iput-wide p4, p0, Ld2/r;->k:J

    iput-wide p6, p0, Ld2/r;->l:J

    return-void
.end method

.method public constructor <init>(Ln0/k;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Ld2/r;->n:Ljava/lang/Object;

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    iput-wide v0, p0, Ld2/r;->k:J

    const-wide/16 v0, 0x0

    .line 5
    iput-wide v0, p0, Ld2/r;->l:J

    const/4 p1, -0x1

    .line 6
    iput p1, p0, Ld2/r;->m:I

    return-void
.end method

.method public static e(Ld2/m;Lcom/google/android/gms/common/internal/a;I)Le2/d;
    .locals 4

    .line 1
    iget-object p1, p1, Lcom/google/android/gms/common/internal/a;->E:Le2/y;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p1, p1, Le2/y;->n:Le2/d;

    .line 9
    .line 10
    :goto_0
    if-eqz p1, :cond_6

    .line 11
    .line 12
    iget-boolean v1, p1, Le2/d;->l:Z

    .line 13
    .line 14
    if-eqz v1, :cond_6

    .line 15
    .line 16
    iget-object v1, p1, Le2/d;->n:[I

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-nez v1, :cond_3

    .line 20
    .line 21
    iget-object v1, p1, Le2/d;->p:[I

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    goto :goto_3

    .line 26
    :cond_1
    :goto_1
    array-length v3, v1

    .line 27
    if-ge v2, v3, :cond_4

    .line 28
    .line 29
    aget v3, v1, v2

    .line 30
    .line 31
    if-ne v3, p2, :cond_2

    .line 32
    .line 33
    goto :goto_4

    .line 34
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    :goto_2
    array-length v3, v1

    .line 38
    if-ge v2, v3, :cond_6

    .line 39
    .line 40
    aget v3, v1, v2

    .line 41
    .line 42
    if-ne v3, p2, :cond_5

    .line 43
    .line 44
    :cond_4
    :goto_3
    iget p0, p0, Ld2/m;->m:I

    .line 45
    .line 46
    iget p2, p1, Le2/d;->o:I

    .line 47
    .line 48
    if-ge p0, p2, :cond_6

    .line 49
    .line 50
    return-object p1

    .line 51
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_6
    :goto_4
    return-object v0
.end method


# virtual methods
.method public K(Lt2/i;)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Ld2/r;->n:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Ld2/d;

    .line 8
    .line 9
    invoke-virtual {v2}, Ld2/d;->a()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    goto/16 :goto_8

    .line 16
    .line 17
    :cond_0
    invoke-static {}, Le2/h;->b()Le2/h;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v2, v2, Le2/h;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v2, Le2/i;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    iget-boolean v3, v2, Le2/i;->l:Z

    .line 28
    .line 29
    if-eqz v3, :cond_b

    .line 30
    .line 31
    :cond_1
    iget-object v3, v1, Ld2/r;->n:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, Ld2/d;

    .line 34
    .line 35
    iget-object v4, v1, Ld2/r;->o:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v4, Ld2/b;

    .line 38
    .line 39
    iget-object v3, v3, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 40
    .line 41
    invoke-virtual {v3, v4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ld2/m;

    .line 46
    .line 47
    if-eqz v3, :cond_b

    .line 48
    .line 49
    iget-object v4, v3, Ld2/m;->c:Lc2/c;

    .line 50
    .line 51
    instance-of v5, v4, Lcom/google/android/gms/common/internal/a;

    .line 52
    .line 53
    if-eqz v5, :cond_b

    .line 54
    .line 55
    check-cast v4, Lcom/google/android/gms/common/internal/a;

    .line 56
    .line 57
    iget-wide v5, v1, Ld2/r;->k:J

    .line 58
    .line 59
    const-wide/16 v7, 0x0

    .line 60
    .line 61
    cmp-long v5, v5, v7

    .line 62
    .line 63
    const/4 v6, 0x1

    .line 64
    const/4 v9, 0x0

    .line 65
    if-lez v5, :cond_2

    .line 66
    .line 67
    move v5, v6

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    move v5, v9

    .line 70
    :goto_0
    iget v10, v4, Lcom/google/android/gms/common/internal/a;->z:I

    .line 71
    .line 72
    const/16 v11, 0x64

    .line 73
    .line 74
    if-eqz v2, :cond_5

    .line 75
    .line 76
    iget-boolean v12, v2, Le2/i;->m:Z

    .line 77
    .line 78
    and-int/2addr v5, v12

    .line 79
    iget v12, v2, Le2/i;->n:I

    .line 80
    .line 81
    iget v13, v2, Le2/i;->o:I

    .line 82
    .line 83
    iget v2, v2, Le2/i;->k:I

    .line 84
    .line 85
    iget-object v14, v4, Lcom/google/android/gms/common/internal/a;->E:Le2/y;

    .line 86
    .line 87
    if-eqz v14, :cond_4

    .line 88
    .line 89
    invoke-virtual {v4}, Lcom/google/android/gms/common/internal/a;->f()Z

    .line 90
    .line 91
    .line 92
    move-result v14

    .line 93
    if-nez v14, :cond_4

    .line 94
    .line 95
    iget v5, v1, Ld2/r;->m:I

    .line 96
    .line 97
    invoke-static {v3, v4, v5}, Ld2/r;->e(Ld2/m;Lcom/google/android/gms/common/internal/a;I)Le2/d;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    if-eqz v3, :cond_b

    .line 102
    .line 103
    iget-boolean v4, v3, Le2/d;->m:Z

    .line 104
    .line 105
    if-eqz v4, :cond_3

    .line 106
    .line 107
    iget-wide v4, v1, Ld2/r;->k:J

    .line 108
    .line 109
    cmp-long v4, v4, v7

    .line 110
    .line 111
    if-lez v4, :cond_3

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_3
    move v6, v9

    .line 115
    :goto_1
    iget v13, v3, Le2/d;->o:I

    .line 116
    .line 117
    move v5, v6

    .line 118
    :cond_4
    move v3, v12

    .line 119
    move v4, v13

    .line 120
    goto :goto_2

    .line 121
    :cond_5
    const/16 v12, 0x1388

    .line 122
    .line 123
    move v2, v9

    .line 124
    move v4, v11

    .line 125
    move v3, v12

    .line 126
    :goto_2
    iget-object v6, v1, Ld2/r;->n:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v6, Ld2/d;

    .line 129
    .line 130
    invoke-virtual {v0}, Lt2/i;->b()Z

    .line 131
    .line 132
    .line 133
    move-result v12

    .line 134
    const/4 v13, -0x1

    .line 135
    if-eqz v12, :cond_6

    .line 136
    .line 137
    move v12, v9

    .line 138
    goto :goto_5

    .line 139
    :cond_6
    iget-boolean v9, v0, Lt2/i;->d:Z

    .line 140
    .line 141
    if-eqz v9, :cond_7

    .line 142
    .line 143
    move v12, v11

    .line 144
    :goto_3
    move v9, v13

    .line 145
    goto :goto_5

    .line 146
    :cond_7
    iget-object v9, v0, Lt2/i;->a:Ljava/lang/Object;

    .line 147
    .line 148
    monitor-enter v9

    .line 149
    :try_start_0
    iget-object v0, v0, Lt2/i;->f:Ljava/lang/Exception;

    .line 150
    .line 151
    monitor-exit v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 152
    instance-of v9, v0, Lc2/d;

    .line 153
    .line 154
    if-eqz v9, :cond_9

    .line 155
    .line 156
    check-cast v0, Lc2/d;

    .line 157
    .line 158
    iget-object v0, v0, Lc2/d;->k:Lcom/google/android/gms/common/api/Status;

    .line 159
    .line 160
    iget v9, v0, Lcom/google/android/gms/common/api/Status;->k:I

    .line 161
    .line 162
    iget-object v0, v0, Lcom/google/android/gms/common/api/Status;->n:Lb2/a;

    .line 163
    .line 164
    if-nez v0, :cond_8

    .line 165
    .line 166
    :goto_4
    move v12, v9

    .line 167
    goto :goto_3

    .line 168
    :cond_8
    iget v0, v0, Lb2/a;->l:I

    .line 169
    .line 170
    move v12, v9

    .line 171
    move v9, v0

    .line 172
    goto :goto_5

    .line 173
    :cond_9
    const/16 v9, 0x65

    .line 174
    .line 175
    goto :goto_4

    .line 176
    :goto_5
    if-eqz v5, :cond_a

    .line 177
    .line 178
    iget-wide v7, v1, Ld2/r;->k:J

    .line 179
    .line 180
    iget-wide v13, v1, Ld2/r;->l:J

    .line 181
    .line 182
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 183
    .line 184
    .line 185
    move-result-wide v15

    .line 186
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 187
    .line 188
    .line 189
    move-result-wide v17

    .line 190
    sub-long v13, v17, v13

    .line 191
    .line 192
    long-to-int v13, v13

    .line 193
    move-wide/from16 v16, v15

    .line 194
    .line 195
    move-wide v14, v7

    .line 196
    :goto_6
    move/from16 v21, v13

    .line 197
    .line 198
    goto :goto_7

    .line 199
    :cond_a
    move-wide v14, v7

    .line 200
    move-wide/from16 v16, v14

    .line 201
    .line 202
    goto :goto_6

    .line 203
    :goto_7
    iget v11, v1, Ld2/r;->m:I

    .line 204
    .line 205
    move/from16 v20, v10

    .line 206
    .line 207
    new-instance v10, Le2/g;

    .line 208
    .line 209
    const/16 v18, 0x0

    .line 210
    .line 211
    const/16 v19, 0x0

    .line 212
    .line 213
    move v13, v9

    .line 214
    invoke-direct/range {v10 .. v21}, Le2/g;-><init>(IIIJJLjava/lang/String;Ljava/lang/String;II)V

    .line 215
    .line 216
    .line 217
    move-object v14, v10

    .line 218
    int-to-long v7, v3

    .line 219
    new-instance v13, Ld2/s;

    .line 220
    .line 221
    move v15, v2

    .line 222
    move/from16 v18, v4

    .line 223
    .line 224
    move-wide/from16 v16, v7

    .line 225
    .line 226
    invoke-direct/range {v13 .. v18}, Ld2/s;-><init>(Le2/g;IJI)V

    .line 227
    .line 228
    .line 229
    iget-object v0, v6, Ld2/d;->w:Lm2/f;

    .line 230
    .line 231
    const/16 v2, 0x12

    .line 232
    .line 233
    invoke-virtual {v0, v2, v13}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 238
    .line 239
    .line 240
    return-void

    .line 241
    :catchall_0
    move-exception v0

    .line 242
    :try_start_1
    monitor-exit v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 243
    throw v0

    .line 244
    :cond_b
    :goto_8
    return-void
.end method

.method public a(JJ)V
    .locals 0

    .line 1
    iput-wide p1, p0, Ld2/r;->k:J

    .line 2
    .line 3
    iput-wide p3, p0, Ld2/r;->l:J

    .line 4
    .line 5
    return-void
.end method

.method public b(Lz0/q;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-interface {p1, p2, v0}, Lz0/q;->u(II)Lz0/F;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iput-object p1, p0, Ld2/r;->o:Ljava/lang/Object;

    .line 7
    .line 8
    iget-object p2, p0, Ld2/r;->n:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p2, Ln0/k;

    .line 11
    .line 12
    iget-object p2, p2, Ln0/k;->c:LU/p;

    .line 13
    .line 14
    invoke-interface {p1, p2}, Lz0/F;->a(LU/p;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public c(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Ld2/r;->k:J

    .line 2
    .line 3
    return-void
.end method

.method public d(LX/s;JIZ)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p4

    .line 4
    .line 5
    iget-object v2, v0, Ld2/r;->o:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lz0/F;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget v2, v0, Ld2/r;->m:I

    .line 13
    .line 14
    const/4 v3, -0x1

    .line 15
    if-eq v2, v3, :cond_0

    .line 16
    .line 17
    invoke-static {v2}, Ln0/i;->a(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eq v1, v2, :cond_0

    .line 22
    .line 23
    sget-object v3, LX/G;->a:Ljava/lang/String;

    .line 24
    .line 25
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 26
    .line 27
    new-instance v3, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v4, "Received RTP packet with unexpected sequence number. Expected: "

    .line 30
    .line 31
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v2, "; received: "

    .line 38
    .line 39
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, "."

    .line 46
    .line 47
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    const-string v3, "RtpPcmReader"

    .line 55
    .line 56
    invoke-static {v3, v2}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    iget-wide v4, v0, Ld2/r;->l:J

    .line 60
    .line 61
    iget-wide v9, v0, Ld2/r;->k:J

    .line 62
    .line 63
    iget-object v2, v0, Ld2/r;->n:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v2, Ln0/k;

    .line 66
    .line 67
    iget v6, v2, Ln0/k;->b:I

    .line 68
    .line 69
    move-wide/from16 v7, p2

    .line 70
    .line 71
    invoke-static/range {v4 .. v10}, La/a;->g0(JIJJ)J

    .line 72
    .line 73
    .line 74
    move-result-wide v12

    .line 75
    invoke-virtual/range {p1 .. p1}, LX/s;->a()I

    .line 76
    .line 77
    .line 78
    move-result v15

    .line 79
    iget-object v2, v0, Ld2/r;->o:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v2, Lz0/F;

    .line 82
    .line 83
    move-object/from16 v3, p1

    .line 84
    .line 85
    invoke-interface {v2, v15, v3}, Lz0/F;->e(ILX/s;)V

    .line 86
    .line 87
    .line 88
    iget-object v2, v0, Ld2/r;->o:Ljava/lang/Object;

    .line 89
    .line 90
    move-object v11, v2

    .line 91
    check-cast v11, Lz0/F;

    .line 92
    .line 93
    const/16 v16, 0x0

    .line 94
    .line 95
    const/16 v17, 0x0

    .line 96
    .line 97
    const/4 v14, 0x1

    .line 98
    invoke-interface/range {v11 .. v17}, Lz0/F;->g(JIIILz0/E;)V

    .line 99
    .line 100
    .line 101
    iput v1, v0, Ld2/r;->m:I

    .line 102
    .line 103
    return-void
.end method
