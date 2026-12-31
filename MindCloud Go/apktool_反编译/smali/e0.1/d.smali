.class public final Le0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv0/i;
.implements Lv0/o;


# instance fields
.field public final synthetic k:Le0/h;


# direct methods
.method public synthetic constructor <init>(Le0/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le0/d;->k:Le0/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Le0/d;->k:Le0/h;

    .line 2
    .line 3
    iget-object v1, v0, Le0/h;->K:Lv0/n;

    .line 4
    .line 5
    invoke-virtual {v1}, Lv0/n;->a()V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, Le0/h;->M:Ljava/io/IOException;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    throw v0
.end method

.method public b()V
    .locals 4

    .line 1
    iget-object v0, p0, Le0/d;->k:Le0/h;

    .line 2
    .line 3
    sget-object v1, Lw0/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    sget-boolean v2, Lw0/b;->c:Z

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    sget-wide v2, Lw0/b;->d:J

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    iput-wide v2, v0, Le0/h;->U:J

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {v0, v1}, Le0/h;->B(Z)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw v0
.end method

.method public d(Lv0/k;JJLjava/io/IOException;I)Lh1/e;
    .locals 10

    .line 1
    check-cast p1, Lv0/q;

    .line 2
    .line 3
    new-instance v0, Lr0/t;

    .line 4
    .line 5
    iget-wide v1, p1, Lv0/q;->k:J

    .line 6
    .line 7
    iget-object v1, p1, Lv0/q;->l:LZ/k;

    .line 8
    .line 9
    iget-object v2, p1, Lv0/q;->n:LZ/y;

    .line 10
    .line 11
    iget-object v3, v2, LZ/y;->m:Landroid/net/Uri;

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    iget-object v3, v2, LZ/y;->n:Ljava/util/Map;

    .line 15
    .line 16
    iget-wide v8, v2, LZ/y;->l:J

    .line 17
    .line 18
    move-wide v6, p4

    .line 19
    move-object v2, v4

    .line 20
    move-wide v4, p2

    .line 21
    invoke-direct/range {v0 .. v9}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 22
    .line 23
    .line 24
    iget p1, p1, Lv0/q;->m:I

    .line 25
    .line 26
    iget-object p2, p0, Le0/d;->k:Le0/h;

    .line 27
    .line 28
    iget-object p3, p2, Le0/h;->w:Ln0/K;

    .line 29
    .line 30
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-object/from16 p3, p6

    .line 34
    .line 35
    :goto_0
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    if-eqz p3, :cond_2

    .line 41
    .line 42
    instance-of v3, p3, LU/H;

    .line 43
    .line 44
    if-nez v3, :cond_1

    .line 45
    .line 46
    instance-of v3, p3, Ljava/io/FileNotFoundException;

    .line 47
    .line 48
    if-nez v3, :cond_1

    .line 49
    .line 50
    instance-of v3, p3, LZ/r;

    .line 51
    .line 52
    if-nez v3, :cond_1

    .line 53
    .line 54
    instance-of v3, p3, Lv0/m;

    .line 55
    .line 56
    if-nez v3, :cond_1

    .line 57
    .line 58
    instance-of v3, p3, LZ/i;

    .line 59
    .line 60
    if-eqz v3, :cond_0

    .line 61
    .line 62
    move-object v3, p3

    .line 63
    check-cast v3, LZ/i;

    .line 64
    .line 65
    iget v3, v3, LZ/i;->k:I

    .line 66
    .line 67
    const/16 v4, 0x7d8

    .line 68
    .line 69
    if-ne v3, v4, :cond_0

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_0
    invoke-virtual {p3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    :goto_1
    move-wide v3, v1

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    add-int/lit8 p3, p7, -0x1

    .line 80
    .line 81
    mul-int/lit16 p3, p3, 0x3e8

    .line 82
    .line 83
    const/16 v3, 0x1388

    .line 84
    .line 85
    invoke-static {p3, v3}, Ljava/lang/Math;->min(II)I

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    int-to-long v3, p3

    .line 90
    :goto_2
    cmp-long p3, v3, v1

    .line 91
    .line 92
    if-nez p3, :cond_3

    .line 93
    .line 94
    sget-object p3, Lv0/n;->p:Lh1/e;

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_3
    new-instance p3, Lh1/e;

    .line 98
    .line 99
    const/4 v1, 0x0

    .line 100
    const/4 v2, 0x0

    .line 101
    invoke-direct {p3, v2, v3, v4, v1}, Lh1/e;-><init>(IJZ)V

    .line 102
    .line 103
    .line 104
    :goto_3
    invoke-virtual {p3}, Lh1/e;->a()Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    xor-int/lit8 v1, v1, 0x1

    .line 109
    .line 110
    iget-object p2, p2, Le0/h;->A:Lg0/e;

    .line 111
    .line 112
    move-object/from16 v2, p6

    .line 113
    .line 114
    invoke-virtual {p2, v0, p1, v2, v1}, Lg0/e;->g(Lr0/t;ILjava/io/IOException;Z)V

    .line 115
    .line 116
    .line 117
    return-object p3
.end method

.method public e(Lv0/k;JJI)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lv0/q;

    .line 4
    .line 5
    if-nez p6, :cond_0

    .line 6
    .line 7
    new-instance v1, Lr0/t;

    .line 8
    .line 9
    iget-wide v2, v0, Lv0/q;->k:J

    .line 10
    .line 11
    iget-object v2, v0, Lv0/q;->l:LZ/k;

    .line 12
    .line 13
    move-wide/from16 v7, p2

    .line 14
    .line 15
    invoke-direct {v1, v2, v7, v8}, Lr0/t;-><init>(LZ/k;J)V

    .line 16
    .line 17
    .line 18
    move-object v5, v1

    .line 19
    :goto_0
    move-object/from16 v1, p0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    move-wide/from16 v7, p2

    .line 23
    .line 24
    new-instance v3, Lr0/t;

    .line 25
    .line 26
    iget-wide v1, v0, Lv0/q;->k:J

    .line 27
    .line 28
    iget-object v4, v0, Lv0/q;->l:LZ/k;

    .line 29
    .line 30
    iget-object v1, v0, Lv0/q;->n:LZ/y;

    .line 31
    .line 32
    iget-object v5, v1, LZ/y;->m:Landroid/net/Uri;

    .line 33
    .line 34
    iget-object v6, v1, LZ/y;->n:Ljava/util/Map;

    .line 35
    .line 36
    iget-wide v11, v1, LZ/y;->l:J

    .line 37
    .line 38
    move-wide/from16 v9, p4

    .line 39
    .line 40
    invoke-direct/range {v3 .. v12}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 41
    .line 42
    .line 43
    move-object v5, v3

    .line 44
    goto :goto_0

    .line 45
    :goto_1
    iget-object v2, v1, Le0/d;->k:Le0/h;

    .line 46
    .line 47
    iget-object v4, v2, Le0/h;->A:Lg0/e;

    .line 48
    .line 49
    iget v6, v0, Lv0/q;->m:I

    .line 50
    .line 51
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    const/4 v7, -0x1

    .line 62
    const/4 v8, 0x0

    .line 63
    const/4 v9, 0x0

    .line 64
    const/4 v10, 0x0

    .line 65
    move/from16 v15, p6

    .line 66
    .line 67
    invoke-virtual/range {v4 .. v15}, Lg0/e;->h(Lr0/t;IILU/p;ILjava/lang/Object;JJI)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public g(Lv0/k;JJZ)V
    .locals 0

    .line 1
    check-cast p1, Lv0/q;

    .line 2
    .line 3
    move-wide p5, p4

    .line 4
    move-wide p3, p2

    .line 5
    move-object p2, p1

    .line 6
    iget-object p1, p0, Le0/d;->k:Le0/h;

    .line 7
    .line 8
    invoke-virtual/range {p1 .. p6}, Le0/h;->z(Lv0/q;JJ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public w(Lv0/k;JJ)V
    .locals 19

    .line 1
    move-object/from16 v10, p1

    .line 2
    .line 3
    check-cast v10, Lv0/q;

    .line 4
    .line 5
    move-object/from16 v11, p0

    .line 6
    .line 7
    iget-object v12, v11, Le0/d;->k:Le0/h;

    .line 8
    .line 9
    new-instance v0, Lr0/t;

    .line 10
    .line 11
    iget-wide v1, v10, Lv0/q;->k:J

    .line 12
    .line 13
    iget-object v1, v10, Lv0/q;->l:LZ/k;

    .line 14
    .line 15
    iget-object v2, v10, Lv0/q;->n:LZ/y;

    .line 16
    .line 17
    iget-object v3, v2, LZ/y;->m:Landroid/net/Uri;

    .line 18
    .line 19
    move-object v4, v3

    .line 20
    iget-object v3, v2, LZ/y;->n:Ljava/util/Map;

    .line 21
    .line 22
    iget-wide v8, v2, LZ/y;->l:J

    .line 23
    .line 24
    move-wide/from16 v6, p4

    .line 25
    .line 26
    move-object v2, v4

    .line 27
    move-wide/from16 v4, p2

    .line 28
    .line 29
    invoke-direct/range {v0 .. v9}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 30
    .line 31
    .line 32
    iget-object v1, v12, Le0/h;->w:Ln0/K;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget-object v1, v12, Le0/h;->A:Lg0/e;

    .line 38
    .line 39
    iget v2, v10, Lv0/q;->m:I

    .line 40
    .line 41
    invoke-virtual {v1, v0, v2}, Lg0/e;->d(Lr0/t;I)V

    .line 42
    .line 43
    .line 44
    iget-object v0, v10, Lv0/q;->p:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lf0/c;

    .line 47
    .line 48
    iget-object v1, v12, Le0/h;->Q:Lf0/c;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    if-nez v1, :cond_0

    .line 52
    .line 53
    move v1, v2

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iget-object v1, v1, Lf0/c;->m:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    :goto_0
    invoke-virtual {v0, v2}, Lf0/c;->b(I)Lf0/h;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    iget-wide v6, v3, Lf0/h;->b:J

    .line 66
    .line 67
    move v3, v2

    .line 68
    :goto_1
    if-ge v3, v1, :cond_1

    .line 69
    .line 70
    iget-object v8, v12, Le0/h;->Q:Lf0/c;

    .line 71
    .line 72
    invoke-virtual {v8, v3}, Lf0/c;->b(I)Lf0/h;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    iget-wide v8, v8, Lf0/h;->b:J

    .line 77
    .line 78
    cmp-long v8, v8, v6

    .line 79
    .line 80
    if-gez v8, :cond_1

    .line 81
    .line 82
    add-int/lit8 v3, v3, 0x1

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_1
    iget-boolean v6, v0, Lf0/c;->d:Z

    .line 86
    .line 87
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    const/4 v9, 0x1

    .line 93
    if-eqz v6, :cond_5

    .line 94
    .line 95
    sub-int/2addr v1, v3

    .line 96
    iget-object v6, v0, Lf0/c;->m:Ljava/util/List;

    .line 97
    .line 98
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    if-le v1, v6, :cond_2

    .line 103
    .line 104
    const-string v0, "DashMediaSource"

    .line 105
    .line 106
    const-string v1, "Loaded out of sync manifest"

    .line 107
    .line 108
    invoke-static {v0, v1}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_2
    iget-wide v13, v12, Le0/h;->W:J

    .line 113
    .line 114
    cmp-long v1, v13, v7

    .line 115
    .line 116
    move-wide v15, v7

    .line 117
    if-eqz v1, :cond_4

    .line 118
    .line 119
    iget-wide v7, v0, Lf0/c;->h:J

    .line 120
    .line 121
    const-wide/16 v17, 0x3e8

    .line 122
    .line 123
    mul-long v7, v7, v17

    .line 124
    .line 125
    cmp-long v1, v7, v13

    .line 126
    .line 127
    if-gtz v1, :cond_4

    .line 128
    .line 129
    const-string v1, "DashMediaSource"

    .line 130
    .line 131
    new-instance v2, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    const-string v3, "Loaded stale dynamic manifest: "

    .line 134
    .line 135
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    iget-wide v3, v0, Lf0/c;->h:J

    .line 139
    .line 140
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v0, ", "

    .line 144
    .line 145
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget-wide v3, v12, Le0/h;->W:J

    .line 149
    .line 150
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {v1, v0}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    :goto_2
    iget v0, v12, Le0/h;->V:I

    .line 161
    .line 162
    add-int/lit8 v1, v0, 0x1

    .line 163
    .line 164
    iput v1, v12, Le0/h;->V:I

    .line 165
    .line 166
    iget-object v1, v12, Le0/h;->w:Ln0/K;

    .line 167
    .line 168
    iget v2, v10, Lv0/q;->m:I

    .line 169
    .line 170
    invoke-virtual {v1, v2}, Ln0/K;->j(I)I

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-ge v0, v1, :cond_3

    .line 175
    .line 176
    iget v0, v12, Le0/h;->V:I

    .line 177
    .line 178
    sub-int/2addr v0, v9

    .line 179
    mul-int/lit16 v0, v0, 0x3e8

    .line 180
    .line 181
    const/16 v1, 0x1388

    .line 182
    .line 183
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    int-to-long v0, v0

    .line 188
    iget-object v2, v12, Le0/h;->N:Landroid/os/Handler;

    .line 189
    .line 190
    iget-object v3, v12, Le0/h;->F:Le0/c;

    .line 191
    .line 192
    invoke-virtual {v2, v3, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :cond_3
    new-instance v0, LG3/c;

    .line 197
    .line 198
    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    .line 199
    .line 200
    .line 201
    iput-object v0, v12, Le0/h;->M:Ljava/io/IOException;

    .line 202
    .line 203
    return-void

    .line 204
    :cond_4
    iput v2, v12, Le0/h;->V:I

    .line 205
    .line 206
    goto :goto_3

    .line 207
    :cond_5
    move-wide v15, v7

    .line 208
    :goto_3
    iput-object v0, v12, Le0/h;->Q:Lf0/c;

    .line 209
    .line 210
    iget-boolean v1, v12, Le0/h;->R:Z

    .line 211
    .line 212
    iget-boolean v0, v0, Lf0/c;->d:Z

    .line 213
    .line 214
    and-int/2addr v0, v1

    .line 215
    iput-boolean v0, v12, Le0/h;->R:Z

    .line 216
    .line 217
    sub-long v0, v4, p4

    .line 218
    .line 219
    iput-wide v0, v12, Le0/h;->S:J

    .line 220
    .line 221
    iput-wide v4, v12, Le0/h;->T:J

    .line 222
    .line 223
    iget v0, v12, Le0/h;->X:I

    .line 224
    .line 225
    add-int/2addr v0, v3

    .line 226
    iput v0, v12, Le0/h;->X:I

    .line 227
    .line 228
    iget-object v1, v12, Le0/h;->D:Ljava/lang/Object;

    .line 229
    .line 230
    monitor-enter v1

    .line 231
    :try_start_0
    iget-object v0, v10, Lv0/q;->l:LZ/k;

    .line 232
    .line 233
    iget-object v0, v0, LZ/k;->a:Landroid/net/Uri;

    .line 234
    .line 235
    iget-object v2, v12, Le0/h;->O:Landroid/net/Uri;

    .line 236
    .line 237
    invoke-virtual {v0, v2}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    if-nez v0, :cond_6

    .line 242
    .line 243
    goto :goto_5

    .line 244
    :cond_6
    iget-object v0, v12, Le0/h;->Q:Lf0/c;

    .line 245
    .line 246
    iget-object v0, v0, Lf0/c;->k:Landroid/net/Uri;

    .line 247
    .line 248
    if-eqz v0, :cond_7

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_7
    iget-object v0, v10, Lv0/q;->n:LZ/y;

    .line 252
    .line 253
    iget-object v0, v0, LZ/y;->m:Landroid/net/Uri;

    .line 254
    .line 255
    invoke-static {v0}, Lk2/a;->D(Landroid/net/Uri;)Landroid/net/Uri;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    :goto_4
    iput-object v0, v12, Le0/h;->O:Landroid/net/Uri;

    .line 260
    .line 261
    :goto_5
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 262
    iget-object v0, v12, Le0/h;->Q:Lf0/c;

    .line 263
    .line 264
    iget-boolean v1, v0, Lf0/c;->d:Z

    .line 265
    .line 266
    if-eqz v1, :cond_11

    .line 267
    .line 268
    iget-wide v1, v12, Le0/h;->U:J

    .line 269
    .line 270
    cmp-long v1, v1, v15

    .line 271
    .line 272
    if-nez v1, :cond_11

    .line 273
    .line 274
    iget-object v0, v0, Lf0/c;->i:LL1/a;

    .line 275
    .line 276
    if-eqz v0, :cond_10

    .line 277
    .line 278
    iget-object v1, v0, LL1/a;->b:Ljava/lang/String;

    .line 279
    .line 280
    const-string v2, "urn:mpeg:dash:utc:direct:2014"

    .line 281
    .line 282
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v2

    .line 286
    if-nez v2, :cond_f

    .line 287
    .line 288
    const-string v2, "urn:mpeg:dash:utc:direct:2012"

    .line 289
    .line 290
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    if-eqz v2, :cond_8

    .line 295
    .line 296
    goto :goto_9

    .line 297
    :cond_8
    const-string v2, "urn:mpeg:dash:utc:http-iso:2014"

    .line 298
    .line 299
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v2

    .line 303
    if-nez v2, :cond_e

    .line 304
    .line 305
    const-string v2, "urn:mpeg:dash:utc:http-iso:2012"

    .line 306
    .line 307
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    if-eqz v2, :cond_9

    .line 312
    .line 313
    goto :goto_8

    .line 314
    :cond_9
    const-string v2, "urn:mpeg:dash:utc:http-xsdate:2014"

    .line 315
    .line 316
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    if-nez v2, :cond_d

    .line 321
    .line 322
    const-string v2, "urn:mpeg:dash:utc:http-xsdate:2012"

    .line 323
    .line 324
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    if-eqz v2, :cond_a

    .line 329
    .line 330
    goto :goto_7

    .line 331
    :cond_a
    const-string v0, "urn:mpeg:dash:utc:ntp:2014"

    .line 332
    .line 333
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v0

    .line 337
    if-nez v0, :cond_c

    .line 338
    .line 339
    const-string v0, "urn:mpeg:dash:utc:ntp:2012"

    .line 340
    .line 341
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    if-eqz v0, :cond_b

    .line 346
    .line 347
    goto :goto_6

    .line 348
    :cond_b
    new-instance v0, Ljava/io/IOException;

    .line 349
    .line 350
    const-string v1, "Unsupported UTC timing scheme"

    .line 351
    .line 352
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v12, v0}, Le0/h;->A(Ljava/io/IOException;)V

    .line 356
    .line 357
    .line 358
    return-void

    .line 359
    :cond_c
    :goto_6
    invoke-virtual {v12}, Le0/h;->y()V

    .line 360
    .line 361
    .line 362
    return-void

    .line 363
    :cond_d
    :goto_7
    new-instance v1, LL1/g;

    .line 364
    .line 365
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v12, v0, v1}, Le0/h;->C(LL1/a;Lv0/p;)V

    .line 369
    .line 370
    .line 371
    return-void

    .line 372
    :cond_e
    :goto_8
    new-instance v1, Le0/f;

    .line 373
    .line 374
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v12, v0, v1}, Le0/h;->C(LL1/a;Lv0/p;)V

    .line 378
    .line 379
    .line 380
    return-void

    .line 381
    :cond_f
    :goto_9
    :try_start_1
    iget-object v0, v0, LL1/a;->c:Ljava/lang/String;

    .line 382
    .line 383
    invoke-static {v0}, LX/G;->P(Ljava/lang/String;)J

    .line 384
    .line 385
    .line 386
    move-result-wide v0

    .line 387
    iget-wide v2, v12, Le0/h;->T:J

    .line 388
    .line 389
    sub-long/2addr v0, v2

    .line 390
    iput-wide v0, v12, Le0/h;->U:J

    .line 391
    .line 392
    invoke-virtual {v12, v9}, Le0/h;->B(Z)V
    :try_end_1
    .catch LU/H; {:try_start_1 .. :try_end_1} :catch_0

    .line 393
    .line 394
    .line 395
    goto :goto_a

    .line 396
    :catch_0
    move-exception v0

    .line 397
    invoke-virtual {v12, v0}, Le0/h;->A(Ljava/io/IOException;)V

    .line 398
    .line 399
    .line 400
    :goto_a
    return-void

    .line 401
    :cond_10
    invoke-virtual {v12}, Le0/h;->y()V

    .line 402
    .line 403
    .line 404
    return-void

    .line 405
    :cond_11
    invoke-virtual {v12, v9}, Le0/h;->B(Z)V

    .line 406
    .line 407
    .line 408
    return-void

    .line 409
    :catchall_0
    move-exception v0

    .line 410
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 411
    throw v0
.end method
