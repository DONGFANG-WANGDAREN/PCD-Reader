.class public final LK/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK/h;


# instance fields
.field public final a:LK/U;

.field public final b:Lb2/g;

.field public final c:LU3/t;

.field public final d:LC1/l;

.field public final e:Lc4/c;

.field public f:I

.field public g:LU3/c0;

.field public final h:LC1/l;

.field public final i:LB2/b;

.field public final j:Lw3/f;

.field public final k:Lw3/f;

.field public final l:LB2/b;


# direct methods
.method public constructor <init>(LK/U;Ljava/util/List;Lb2/g;LU3/t;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK/O;->a:LK/U;

    .line 5
    .line 6
    iput-object p3, p0, LK/O;->b:Lb2/g;

    .line 7
    .line 8
    iput-object p4, p0, LK/O;->c:LU3/t;

    .line 9
    .line 10
    new-instance p1, LK/t;

    .line 11
    .line 12
    const/4 p3, 0x0

    .line 13
    invoke-direct {p1, p0, p3}, LK/t;-><init>(LK/O;Lz3/c;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LC1/l;

    .line 17
    .line 18
    invoke-direct {v0, p1}, LC1/l;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LK/O;->d:LC1/l;

    .line 22
    .line 23
    new-instance p1, Lc4/c;

    .line 24
    .line 25
    invoke-direct {p1}, Lc4/c;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, LK/O;->e:Lc4/c;

    .line 29
    .line 30
    new-instance p1, LC1/l;

    .line 31
    .line 32
    const/4 v0, 0x6

    .line 33
    invoke-direct {p1, v0}, LC1/l;-><init>(I)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LK/O;->h:LC1/l;

    .line 37
    .line 38
    new-instance p1, LB2/b;

    .line 39
    .line 40
    invoke-direct {p1, p0, p2}, LB2/b;-><init>(LK/O;Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, LK/O;->i:LB2/b;

    .line 44
    .line 45
    new-instance p1, LK/m;

    .line 46
    .line 47
    const/4 p2, 0x1

    .line 48
    invoke-direct {p1, p0, p2}, LK/m;-><init>(LK/O;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, Lw/k;->h(LJ3/a;)Lw3/f;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, LK/O;->j:Lw3/f;

    .line 56
    .line 57
    new-instance p1, LK/m;

    .line 58
    .line 59
    const/4 p2, 0x0

    .line 60
    invoke-direct {p1, p0, p2}, LK/m;-><init>(LK/O;I)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1}, Lw/k;->h(LJ3/a;)Lw3/f;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, LK/O;->k:Lw3/f;

    .line 68
    .line 69
    new-instance p1, LB2/b;

    .line 70
    .line 71
    new-instance p2, LK/K;

    .line 72
    .line 73
    invoke-direct {p2, p0}, LK/K;-><init>(LK/O;)V

    .line 74
    .line 75
    .line 76
    new-instance v0, LK/L;

    .line 77
    .line 78
    invoke-direct {v0, p0, p3}, LK/L;-><init>(LK/O;Lz3/c;)V

    .line 79
    .line 80
    .line 81
    invoke-direct {p1, p4, p2, v0}, LB2/b;-><init>(LU3/t;LK/K;LK/L;)V

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, LK/O;->l:LB2/b;

    .line 85
    .line 86
    return-void
.end method

.method public static final b(LK/O;LB3/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LK/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LK/u;

    .line 7
    .line 8
    iget v1, v0, LK/u;->r:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LK/u;->r:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LK/u;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LK/u;-><init>(LK/O;LB3/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LK/u;->p:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, LA3/a;->k:LA3/a;

    .line 28
    .line 29
    iget v2, v0, LK/u;->r:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LK/u;->o:Lc4/c;

    .line 37
    .line 38
    iget-object v0, v0, LK/u;->n:LK/O;

    .line 39
    .line 40
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    move-object p1, p0

    .line 44
    move-object p0, v0

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, LK/O;->e:Lc4/c;

    .line 58
    .line 59
    iput-object p0, v0, LK/u;->n:LK/O;

    .line 60
    .line 61
    iput-object p1, v0, LK/u;->o:Lc4/c;

    .line 62
    .line 63
    iput v3, v0, LK/u;->r:I

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Lc4/c;->c(LB3/c;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-ne v0, v1, :cond_3

    .line 70
    .line 71
    return-object v1

    .line 72
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 73
    :try_start_0
    iget v1, p0, LK/O;->f:I

    .line 74
    .line 75
    add-int/lit8 v1, v1, -0x1

    .line 76
    .line 77
    iput v1, p0, LK/O;->f:I

    .line 78
    .line 79
    if-nez v1, :cond_5

    .line 80
    .line 81
    iget-object v1, p0, LK/O;->g:LU3/c0;

    .line 82
    .line 83
    if-eqz v1, :cond_4

    .line 84
    .line 85
    invoke-virtual {v1, v0}, LU3/X;->b(Ljava/util/concurrent/CancellationException;)V

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :catchall_0
    move-exception p0

    .line 90
    goto :goto_3

    .line 91
    :cond_4
    :goto_2
    iput-object v0, p0, LK/O;->g:LU3/c0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    .line 93
    :cond_5
    invoke-virtual {p1, v0}, Lc4/c;->e(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    sget-object p0, Lw3/h;->a:Lw3/h;

    .line 97
    .line 98
    return-object p0

    .line 99
    :goto_3
    invoke-virtual {p1, v0}, Lc4/c;->e(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    throw p0
.end method

.method public static final c(LK/O;LK/b0;LB3/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    instance-of v0, p2, LK/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LK/w;

    .line 7
    .line 8
    iget v1, v0, LK/w;->s:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LK/w;->s:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LK/w;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LK/w;-><init>(LK/O;LB3/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LK/w;->q:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, LA3/a;->k:LA3/a;

    .line 28
    .line 29
    iget v2, v0, LK/w;->s:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x3

    .line 33
    const/4 v5, 0x2

    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v6, :cond_3

    .line 38
    .line 39
    if-eq v2, v5, :cond_2

    .line 40
    .line 41
    if-ne v2, v4, :cond_1

    .line 42
    .line 43
    iget-object p0, v0, LK/w;->n:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, LU3/l;

    .line 46
    .line 47
    :goto_1
    :try_start_0
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    goto/16 :goto_8

    .line 51
    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto/16 :goto_7

    .line 54
    .line 55
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_2
    iget-object p0, v0, LK/w;->p:LU3/m;

    .line 64
    .line 65
    iget-object p1, v0, LK/w;->o:LK/O;

    .line 66
    .line 67
    iget-object v2, v0, LK/w;->n:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v2, LK/b0;

    .line 70
    .line 71
    :try_start_1
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    .line 73
    .line 74
    move-object p2, p0

    .line 75
    move-object p0, p1

    .line 76
    move-object p1, v2

    .line 77
    goto :goto_5

    .line 78
    :cond_3
    iget-object p0, v0, LK/w;->n:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p0, LU3/l;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p2, p1, LK/b0;->b:LU3/m;

    .line 87
    .line 88
    :try_start_2
    iget-object v2, p0, LK/O;->h:LC1/l;

    .line 89
    .line 90
    invoke-virtual {v2}, LC1/l;->k()LK/k0;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    instance-of v7, v2, LK/c;

    .line 95
    .line 96
    if-eqz v7, :cond_6

    .line 97
    .line 98
    iget-object v2, p1, LK/b0;->a:LB3/h;

    .line 99
    .line 100
    iget-object p1, p1, LK/b0;->d:Lz3/h;

    .line 101
    .line 102
    iput-object p2, v0, LK/w;->n:Ljava/lang/Object;

    .line 103
    .line 104
    iput v6, v0, LK/w;->s:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 105
    .line 106
    :try_start_3
    invoke-virtual {p0}, LK/O;->g()LK/j0;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    new-instance v5, LK/G;

    .line 111
    .line 112
    invoke-direct {v5, p0, p1, v2, v3}, LK/G;-><init>(LK/O;Lz3/h;Lkotlin/jvm/functions/Function2;Lz3/c;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v4, v5, v0}, LK/j0;->b(Lkotlin/jvm/functions/Function1;LB3/c;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 119
    if-ne p0, v1, :cond_5

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_5
    move-object v8, p2

    .line 123
    move-object p2, p0

    .line 124
    move-object p0, v8

    .line 125
    goto :goto_8

    .line 126
    :goto_2
    move-object p1, p0

    .line 127
    goto :goto_3

    .line 128
    :catchall_1
    move-exception p0

    .line 129
    goto :goto_2

    .line 130
    :goto_3
    move-object p0, p2

    .line 131
    goto :goto_7

    .line 132
    :catchall_2
    move-exception p1

    .line 133
    goto :goto_3

    .line 134
    :cond_6
    :try_start_4
    instance-of v7, v2, LK/c0;

    .line 135
    .line 136
    if-eqz v7, :cond_7

    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_7
    instance-of v6, v2, LK/l0;

    .line 140
    .line 141
    :goto_4
    if-eqz v6, :cond_a

    .line 142
    .line 143
    iget-object v6, p1, LK/b0;->c:LK/k0;

    .line 144
    .line 145
    if-ne v2, v6, :cond_9

    .line 146
    .line 147
    iput-object p1, v0, LK/w;->n:Ljava/lang/Object;

    .line 148
    .line 149
    iput-object p0, v0, LK/w;->o:LK/O;

    .line 150
    .line 151
    iput-object p2, v0, LK/w;->p:LU3/m;

    .line 152
    .line 153
    iput v5, v0, LK/w;->s:I

    .line 154
    .line 155
    invoke-virtual {p0, v0}, LK/O;->h(LB3/c;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    if-ne v2, v1, :cond_8

    .line 160
    .line 161
    goto :goto_6

    .line 162
    :cond_8
    :goto_5
    iget-object v2, p1, LK/b0;->a:LB3/h;

    .line 163
    .line 164
    iget-object p1, p1, LK/b0;->d:Lz3/h;

    .line 165
    .line 166
    iput-object p2, v0, LK/w;->n:Ljava/lang/Object;

    .line 167
    .line 168
    iput-object v3, v0, LK/w;->o:LK/O;

    .line 169
    .line 170
    iput-object v3, v0, LK/w;->p:LU3/m;

    .line 171
    .line 172
    iput v4, v0, LK/w;->s:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 173
    .line 174
    :try_start_5
    invoke-virtual {p0}, LK/O;->g()LK/j0;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    new-instance v5, LK/G;

    .line 179
    .line 180
    invoke-direct {v5, p0, p1, v2, v3}, LK/G;-><init>(LK/O;Lz3/h;Lkotlin/jvm/functions/Function2;Lz3/c;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v4, v5, v0}, LK/j0;->b(Lkotlin/jvm/functions/Function1;LB3/c;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 187
    if-ne p0, v1, :cond_5

    .line 188
    .line 189
    :goto_6
    return-object v1

    .line 190
    :catchall_3
    move-exception p0

    .line 191
    goto :goto_2

    .line 192
    :cond_9
    :try_start_6
    const-string p0, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>"

    .line 193
    .line 194
    invoke-static {v2, p0}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    check-cast v2, LK/c0;

    .line 198
    .line 199
    iget-object p0, v2, LK/c0;->b:Ljava/lang/Throwable;

    .line 200
    .line 201
    throw p0

    .line 202
    :cond_a
    instance-of p0, v2, LK/a0;

    .line 203
    .line 204
    if-eqz p0, :cond_b

    .line 205
    .line 206
    check-cast v2, LK/a0;

    .line 207
    .line 208
    iget-object p0, v2, LK/a0;->b:Ljava/lang/Throwable;

    .line 209
    .line 210
    throw p0

    .line 211
    :cond_b
    new-instance p0, LQ1/a;

    .line 212
    .line 213
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 214
    .line 215
    .line 216
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 217
    :goto_7
    invoke-static {p1}, Lw1/g;->e(Ljava/lang/Throwable;)Lw3/d;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    :goto_8
    invoke-static {p2}, Lw3/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    check-cast p0, LU3/m;

    .line 226
    .line 227
    if-nez p1, :cond_c

    .line 228
    .line 229
    invoke-virtual {p0, p2}, LU3/X;->F(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    goto :goto_9

    .line 233
    :cond_c
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    new-instance p2, LU3/o;

    .line 237
    .line 238
    const/4 v0, 0x0

    .line 239
    invoke-direct {p2, p1, v0}, LU3/o;-><init>(Ljava/lang/Throwable;Z)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0, p2}, LU3/X;->F(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    :goto_9
    sget-object p0, Lw3/h;->a:Lw3/h;

    .line 246
    .line 247
    return-object p0
.end method

.method public static final d(LK/O;LB3/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LK/x;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LK/x;

    .line 7
    .line 8
    iget v1, v0, LK/x;->r:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LK/x;->r:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LK/x;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LK/x;-><init>(LK/O;LB3/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LK/x;->p:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, LA3/a;->k:LA3/a;

    .line 28
    .line 29
    iget v2, v0, LK/x;->r:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LK/x;->o:Lc4/c;

    .line 37
    .line 38
    iget-object v0, v0, LK/x;->n:LK/O;

    .line 39
    .line 40
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    move-object p1, p0

    .line 44
    move-object p0, v0

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, LK/O;->e:Lc4/c;

    .line 58
    .line 59
    iput-object p0, v0, LK/x;->n:LK/O;

    .line 60
    .line 61
    iput-object p1, v0, LK/x;->o:Lc4/c;

    .line 62
    .line 63
    iput v3, v0, LK/x;->r:I

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Lc4/c;->c(LB3/c;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-ne v0, v1, :cond_3

    .line 70
    .line 71
    return-object v1

    .line 72
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 73
    :try_start_0
    iget v1, p0, LK/O;->f:I

    .line 74
    .line 75
    add-int/2addr v1, v3

    .line 76
    iput v1, p0, LK/O;->f:I

    .line 77
    .line 78
    if-ne v1, v3, :cond_4

    .line 79
    .line 80
    iget-object v1, p0, LK/O;->c:LU3/t;

    .line 81
    .line 82
    new-instance v2, LK/z;

    .line 83
    .line 84
    invoke-direct {v2, p0, v0}, LK/z;-><init>(LK/O;Lz3/c;)V

    .line 85
    .line 86
    .line 87
    const/4 v3, 0x3

    .line 88
    invoke-static {v1, v0, v2, v3}, LU3/v;->g(LU3/t;Lz3/h;Lkotlin/jvm/functions/Function2;I)LU3/c0;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iput-object v1, p0, LK/O;->g:LU3/c0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :catchall_0
    move-exception p0

    .line 96
    goto :goto_3

    .line 97
    :cond_4
    :goto_2
    invoke-virtual {p1, v0}, Lc4/c;->e(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lw3/h;->a:Lw3/h;

    .line 101
    .line 102
    return-object p0

    .line 103
    :goto_3
    invoke-virtual {p1, v0}, Lc4/c;->e(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    throw p0
.end method

.method public static final e(LK/O;ZLz3/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LK/B;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LK/B;

    .line 7
    .line 8
    iget v1, v0, LK/B;->s:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LK/B;->s:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LK/B;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LK/B;-><init>(LK/O;Lz3/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LK/B;->q:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, LA3/a;->k:LA3/a;

    .line 28
    .line 29
    iget v2, v0, LK/B;->s:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    if-eq v2, v5, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object p0, v0, LK/B;->n:LK/O;

    .line 43
    .line 44
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_5

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LK/B;->n:LK/O;

    .line 58
    .line 59
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    iget-boolean p1, v0, LK/B;->p:Z

    .line 64
    .line 65
    iget-object p0, v0, LK/B;->o:LK/k0;

    .line 66
    .line 67
    iget-object v2, v0, LK/B;->n:LK/O;

    .line 68
    .line 69
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p2, p0, LK/O;->h:LC1/l;

    .line 77
    .line 78
    invoke-virtual {p2}, LC1/l;->k()LK/k0;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    instance-of v2, p2, LK/l0;

    .line 83
    .line 84
    if-nez v2, :cond_c

    .line 85
    .line 86
    invoke-virtual {p0}, LK/O;->g()LK/j0;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    iput-object p0, v0, LK/B;->n:LK/O;

    .line 91
    .line 92
    iput-object p2, v0, LK/B;->o:LK/k0;

    .line 93
    .line 94
    iput-boolean p1, v0, LK/B;->p:Z

    .line 95
    .line 96
    iput v5, v0, LK/B;->s:I

    .line 97
    .line 98
    invoke-virtual {v2}, LK/j0;->a()Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    if-ne v2, v1, :cond_5

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_5
    move-object v7, v2

    .line 106
    move-object v2, p0

    .line 107
    move-object p0, p2

    .line 108
    move-object p2, v7

    .line 109
    :goto_1
    check-cast p2, Ljava/lang/Number;

    .line 110
    .line 111
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result p2

    .line 115
    instance-of v5, p0, LK/c;

    .line 116
    .line 117
    if-eqz v5, :cond_6

    .line 118
    .line 119
    iget v6, p0, LK/k0;->a:I

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_6
    const/4 v6, -0x1

    .line 123
    :goto_2
    if-eqz v5, :cond_7

    .line 124
    .line 125
    if-ne p2, v6, :cond_7

    .line 126
    .line 127
    return-object p0

    .line 128
    :cond_7
    const/4 p0, 0x0

    .line 129
    if-eqz p1, :cond_9

    .line 130
    .line 131
    invoke-virtual {v2}, LK/O;->g()LK/j0;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    new-instance p2, LK/C;

    .line 136
    .line 137
    invoke-direct {p2, v2, p0}, LK/C;-><init>(LK/O;Lz3/c;)V

    .line 138
    .line 139
    .line 140
    iput-object v2, v0, LK/B;->n:LK/O;

    .line 141
    .line 142
    iput-object p0, v0, LK/B;->o:LK/k0;

    .line 143
    .line 144
    iput v4, v0, LK/B;->s:I

    .line 145
    .line 146
    invoke-virtual {p1, p2, v0}, LK/j0;->b(Lkotlin/jvm/functions/Function1;LB3/c;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    if-ne p2, v1, :cond_8

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_8
    move-object p0, v2

    .line 154
    :goto_3
    check-cast p2, Lw3/c;

    .line 155
    .line 156
    goto :goto_6

    .line 157
    :cond_9
    invoke-virtual {v2}, LK/O;->g()LK/j0;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    new-instance p2, LK/D;

    .line 162
    .line 163
    invoke-direct {p2, v2, v6, p0}, LK/D;-><init>(LK/O;ILz3/c;)V

    .line 164
    .line 165
    .line 166
    iput-object v2, v0, LK/B;->n:LK/O;

    .line 167
    .line 168
    iput-object p0, v0, LK/B;->o:LK/k0;

    .line 169
    .line 170
    iput v3, v0, LK/B;->s:I

    .line 171
    .line 172
    invoke-virtual {p1, p2, v0}, LK/j0;->c(Lkotlin/jvm/functions/Function2;LB3/c;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    if-ne p2, v1, :cond_a

    .line 177
    .line 178
    :goto_4
    return-object v1

    .line 179
    :cond_a
    move-object p0, v2

    .line 180
    :goto_5
    check-cast p2, Lw3/c;

    .line 181
    .line 182
    :goto_6
    iget-object p1, p2, Lw3/c;->k:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast p1, LK/k0;

    .line 185
    .line 186
    iget-object p2, p2, Lw3/c;->l:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast p2, Ljava/lang/Boolean;

    .line 189
    .line 190
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 191
    .line 192
    .line 193
    move-result p2

    .line 194
    if-eqz p2, :cond_b

    .line 195
    .line 196
    iget-object p0, p0, LK/O;->h:LC1/l;

    .line 197
    .line 198
    invoke-virtual {p0, p1}, LC1/l;->p(LK/k0;)V

    .line 199
    .line 200
    .line 201
    :cond_b
    return-object p1

    .line 202
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 203
    .line 204
    const-string p1, "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"

    .line 205
    .line 206
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    throw p0
.end method

.method public static final f(LK/O;ZLB3/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LK/E;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LK/E;

    .line 7
    .line 8
    iget v1, v0, LK/E;->v:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LK/E;->v:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LK/E;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LK/E;-><init>(LK/O;LB3/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LK/E;->t:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, LA3/a;->k:LA3/a;

    .line 28
    .line 29
    iget v2, v0, LK/E;->v:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    packed-switch v2, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :pswitch_0
    iget-object p0, v0, LK/E;->p:Ljava/io/Serializable;

    .line 45
    .line 46
    check-cast p0, LK3/p;

    .line 47
    .line 48
    iget-object p1, v0, LK/E;->o:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, LK3/r;

    .line 51
    .line 52
    iget-object v0, v0, LK/E;->n:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, LK/b;

    .line 55
    .line 56
    :try_start_0
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :catchall_0
    move-exception p0

    .line 61
    goto :goto_4

    .line 62
    :pswitch_1
    iget-boolean p0, v0, LK/E;->r:Z

    .line 63
    .line 64
    iget-object p1, v0, LK/E;->q:LK3/r;

    .line 65
    .line 66
    iget-object v2, v0, LK/E;->p:Ljava/io/Serializable;

    .line 67
    .line 68
    check-cast v2, LK3/r;

    .line 69
    .line 70
    iget-object v5, v0, LK/E;->o:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v5, LK/b;

    .line 73
    .line 74
    iget-object v6, v0, LK/E;->n:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v6, LK/O;

    .line 77
    .line 78
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iput-object p2, p1, LK3/r;->k:Ljava/lang/Object;

    .line 82
    .line 83
    new-instance p1, LK3/p;

    .line 84
    .line 85
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 86
    .line 87
    .line 88
    :try_start_1
    new-instance p2, LK/G;

    .line 89
    .line 90
    invoke-direct {p2, v2, v6, p1, v4}, LK/G;-><init>(LK3/r;LK/O;LK3/p;Lz3/c;)V

    .line 91
    .line 92
    .line 93
    iput-object v5, v0, LK/E;->n:Ljava/lang/Object;

    .line 94
    .line 95
    iput-object v2, v0, LK/E;->o:Ljava/lang/Object;

    .line 96
    .line 97
    iput-object p1, v0, LK/E;->p:Ljava/io/Serializable;

    .line 98
    .line 99
    iput-object v4, v0, LK/E;->q:LK3/r;

    .line 100
    .line 101
    const/4 v7, 0x6

    .line 102
    iput v7, v0, LK/E;->v:I

    .line 103
    .line 104
    if-eqz p0, :cond_1

    .line 105
    .line 106
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p2, v0}, LK/G;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    goto :goto_1

    .line 114
    :cond_1
    invoke-virtual {v6}, LK/O;->g()LK/j0;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    new-instance v6, LK/v;

    .line 119
    .line 120
    invoke-direct {v6, p2, v4}, LK/v;-><init>(LK/G;Lz3/c;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v6, v0}, LK/j0;->b(Lkotlin/jvm/functions/Function1;LB3/c;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 127
    :goto_1
    if-ne p0, v1, :cond_2

    .line 128
    .line 129
    goto/16 :goto_8

    .line 130
    .line 131
    :cond_2
    move-object p0, p1

    .line 132
    move-object p1, v2

    .line 133
    :goto_2
    new-instance p2, LK/c;

    .line 134
    .line 135
    iget-object p1, p1, LK3/r;->k:Ljava/lang/Object;

    .line 136
    .line 137
    if-eqz p1, :cond_3

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    :cond_3
    iget p0, p0, LK3/p;->k:I

    .line 144
    .line 145
    invoke-direct {p2, v3, p0, p1}, LK/c;-><init>(IILjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    return-object p2

    .line 149
    :goto_3
    move-object v0, v5

    .line 150
    goto :goto_4

    .line 151
    :catchall_1
    move-exception p0

    .line 152
    goto :goto_3

    .line 153
    :goto_4
    invoke-static {v0, p0}, Lw/j;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    throw v0

    .line 157
    :pswitch_2
    iget-boolean p1, v0, LK/E;->r:Z

    .line 158
    .line 159
    iget-object p0, v0, LK/E;->n:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast p0, LK/O;

    .line 162
    .line 163
    :try_start_2
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V
    :try_end_2
    .catch LK/b; {:try_start_2 .. :try_end_2} :catch_0

    .line 164
    .line 165
    .line 166
    goto/16 :goto_9

    .line 167
    .line 168
    :catch_0
    move-exception p2

    .line 169
    goto/16 :goto_a

    .line 170
    .line 171
    :pswitch_3
    iget-boolean p1, v0, LK/E;->r:Z

    .line 172
    .line 173
    iget-object p0, v0, LK/E;->n:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast p0, LK/O;

    .line 176
    .line 177
    :try_start_3
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V
    :try_end_3
    .catch LK/b; {:try_start_3 .. :try_end_3} :catch_0

    .line 178
    .line 179
    .line 180
    goto/16 :goto_7

    .line 181
    .line 182
    :pswitch_4
    iget p0, v0, LK/E;->s:I

    .line 183
    .line 184
    iget-boolean p1, v0, LK/E;->r:Z

    .line 185
    .line 186
    iget-object v1, v0, LK/E;->o:Ljava/lang/Object;

    .line 187
    .line 188
    iget-object v2, v0, LK/E;->n:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v2, LK/O;

    .line 191
    .line 192
    :try_start_4
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V
    :try_end_4
    .catch LK/b; {:try_start_4 .. :try_end_4} :catch_1

    .line 193
    .line 194
    .line 195
    goto :goto_6

    .line 196
    :catch_1
    move-exception p2

    .line 197
    move-object p0, v2

    .line 198
    goto/16 :goto_a

    .line 199
    .line 200
    :pswitch_5
    iget-boolean p1, v0, LK/E;->r:Z

    .line 201
    .line 202
    iget-object p0, v0, LK/E;->n:Ljava/lang/Object;

    .line 203
    .line 204
    check-cast p0, LK/O;

    .line 205
    .line 206
    :try_start_5
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V
    :try_end_5
    .catch LK/b; {:try_start_5 .. :try_end_5} :catch_0

    .line 207
    .line 208
    .line 209
    goto :goto_5

    .line 210
    :pswitch_6
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    if-eqz p1, :cond_7

    .line 214
    .line 215
    :try_start_6
    iput-object p0, v0, LK/E;->n:Ljava/lang/Object;

    .line 216
    .line 217
    iput-boolean p1, v0, LK/E;->r:Z

    .line 218
    .line 219
    const/4 p2, 0x1

    .line 220
    iput p2, v0, LK/E;->v:I

    .line 221
    .line 222
    invoke-virtual {p0, v0}, LK/O;->i(LB3/c;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p2

    .line 226
    if-ne p2, v1, :cond_4

    .line 227
    .line 228
    goto :goto_8

    .line 229
    :cond_4
    :goto_5
    if-eqz p2, :cond_5

    .line 230
    .line 231
    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    .line 232
    .line 233
    .line 234
    move-result v3

    .line 235
    :cond_5
    invoke-virtual {p0}, LK/O;->g()LK/j0;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    iput-object p0, v0, LK/E;->n:Ljava/lang/Object;

    .line 240
    .line 241
    iput-object p2, v0, LK/E;->o:Ljava/lang/Object;

    .line 242
    .line 243
    iput-boolean p1, v0, LK/E;->r:Z

    .line 244
    .line 245
    iput v3, v0, LK/E;->s:I

    .line 246
    .line 247
    const/4 v4, 0x2

    .line 248
    iput v4, v0, LK/E;->v:I

    .line 249
    .line 250
    invoke-virtual {v2}, LK/j0;->a()Ljava/lang/Integer;

    .line 251
    .line 252
    .line 253
    move-result-object v2
    :try_end_6
    .catch LK/b; {:try_start_6 .. :try_end_6} :catch_0

    .line 254
    if-ne v2, v1, :cond_6

    .line 255
    .line 256
    goto :goto_8

    .line 257
    :cond_6
    move-object v1, p2

    .line 258
    move-object p2, v2

    .line 259
    move-object v2, p0

    .line 260
    move p0, v3

    .line 261
    :goto_6
    :try_start_7
    check-cast p2, Ljava/lang/Number;

    .line 262
    .line 263
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 264
    .line 265
    .line 266
    move-result p2

    .line 267
    new-instance v3, LK/c;

    .line 268
    .line 269
    invoke-direct {v3, p0, p2, v1}, LK/c;-><init>(IILjava/lang/Object;)V
    :try_end_7
    .catch LK/b; {:try_start_7 .. :try_end_7} :catch_1

    .line 270
    .line 271
    .line 272
    return-object v3

    .line 273
    :cond_7
    :try_start_8
    invoke-virtual {p0}, LK/O;->g()LK/j0;

    .line 274
    .line 275
    .line 276
    move-result-object p2

    .line 277
    iput-object p0, v0, LK/E;->n:Ljava/lang/Object;

    .line 278
    .line 279
    iput-boolean p1, v0, LK/E;->r:Z

    .line 280
    .line 281
    const/4 v2, 0x3

    .line 282
    iput v2, v0, LK/E;->v:I

    .line 283
    .line 284
    invoke-virtual {p2}, LK/j0;->a()Ljava/lang/Integer;

    .line 285
    .line 286
    .line 287
    move-result-object p2

    .line 288
    if-ne p2, v1, :cond_8

    .line 289
    .line 290
    goto :goto_8

    .line 291
    :cond_8
    :goto_7
    check-cast p2, Ljava/lang/Number;

    .line 292
    .line 293
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 294
    .line 295
    .line 296
    move-result p2

    .line 297
    invoke-virtual {p0}, LK/O;->g()LK/j0;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    new-instance v3, LK/F;

    .line 302
    .line 303
    invoke-direct {v3, p0, p2, v4}, LK/F;-><init>(LK/O;ILz3/c;)V

    .line 304
    .line 305
    .line 306
    iput-object p0, v0, LK/E;->n:Ljava/lang/Object;

    .line 307
    .line 308
    iput-boolean p1, v0, LK/E;->r:Z

    .line 309
    .line 310
    const/4 p2, 0x4

    .line 311
    iput p2, v0, LK/E;->v:I

    .line 312
    .line 313
    invoke-virtual {v2, v3, v0}, LK/j0;->c(Lkotlin/jvm/functions/Function2;LB3/c;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object p2

    .line 317
    if-ne p2, v1, :cond_9

    .line 318
    .line 319
    :goto_8
    return-object v1

    .line 320
    :cond_9
    :goto_9
    check-cast p2, LK/c;
    :try_end_8
    .catch LK/b; {:try_start_8 .. :try_end_8} :catch_0

    .line 321
    .line 322
    return-object p2

    .line 323
    :goto_a
    new-instance v1, LK3/r;

    .line 324
    .line 325
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 326
    .line 327
    .line 328
    iget-object v2, p0, LK/O;->b:Lb2/g;

    .line 329
    .line 330
    iput-object p0, v0, LK/E;->n:Ljava/lang/Object;

    .line 331
    .line 332
    iput-object p2, v0, LK/E;->o:Ljava/lang/Object;

    .line 333
    .line 334
    iput-object v1, v0, LK/E;->p:Ljava/io/Serializable;

    .line 335
    .line 336
    iput-object v1, v0, LK/E;->q:LK3/r;

    .line 337
    .line 338
    iput-boolean p1, v0, LK/E;->r:Z

    .line 339
    .line 340
    const/4 p0, 0x5

    .line 341
    iput p0, v0, LK/E;->v:I

    .line 342
    .line 343
    throw p2

    .line 344
    nop

    .line 345
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function2;LB3/h;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p2, LB3/c;->l:Lz3/h;

    .line 2
    .line 3
    invoke-static {v0}, LK3/i;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, LK/n0;->k:LK/n0;

    .line 7
    .line 8
    invoke-interface {v0, v1}, Lz3/h;->c(Lz3/g;)Lz3/f;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LK/o0;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p0}, LK/o0;->d(LK/O;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    new-instance v1, LK/o0;

    .line 20
    .line 21
    invoke-direct {v1, v0, p0}, LK/o0;-><init>(LK/o0;LK/O;)V

    .line 22
    .line 23
    .line 24
    new-instance v0, LK/J;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-direct {v0, p0, p1, v2}, LK/J;-><init>(LK/O;Lkotlin/jvm/functions/Function2;Lz3/c;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v1, v0, p2}, LU3/v;->n(Lz3/h;Lkotlin/jvm/functions/Function2;LB3/h;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public final g()LK/j0;
    .locals 1

    .line 1
    iget-object v0, p0, LK/O;->k:Lw3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw3/f;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LK/j0;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getData()LX3/d;
    .locals 1

    .line 1
    iget-object v0, p0, LK/O;->d:LC1/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h(LB3/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, LK/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LK/A;

    .line 7
    .line 8
    iget v1, v0, LK/A;->r:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LK/A;->r:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LK/A;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LK/A;-><init>(LK/O;LB3/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LK/A;->p:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, LA3/a;->k:LA3/a;

    .line 28
    .line 29
    iget v2, v0, LK/A;->r:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget v1, v0, LK/A;->o:I

    .line 40
    .line 41
    iget-object v0, v0, LK/A;->n:LK/O;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_2
    iget-object v2, v0, LK/A;->n:LK/O;

    .line 58
    .line 59
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, LK/O;->g()LK/j0;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p0, v0, LK/A;->n:LK/O;

    .line 71
    .line 72
    iput v4, v0, LK/A;->r:I

    .line 73
    .line 74
    invoke-virtual {p1}, LK/j0;->a()Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-ne p1, v1, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    move-object v2, p0

    .line 82
    :goto_1
    check-cast p1, Ljava/lang/Number;

    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    :try_start_1
    iget-object v4, v2, LK/O;->i:LB2/b;

    .line 89
    .line 90
    iput-object v2, v0, LK/A;->n:LK/O;

    .line 91
    .line 92
    iput p1, v0, LK/A;->o:I

    .line 93
    .line 94
    iput v3, v0, LK/A;->r:I

    .line 95
    .line 96
    invoke-virtual {v4, v0}, LB2/b;->l(LB3/c;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 100
    if-ne p1, v1, :cond_5

    .line 101
    .line 102
    :goto_2
    return-object v1

    .line 103
    :cond_5
    :goto_3
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 104
    .line 105
    return-object p1

    .line 106
    :catchall_1
    move-exception v0

    .line 107
    move v1, p1

    .line 108
    move-object p1, v0

    .line 109
    move-object v0, v2

    .line 110
    :goto_4
    iget-object v0, v0, LK/O;->h:LC1/l;

    .line 111
    .line 112
    new-instance v2, LK/c0;

    .line 113
    .line 114
    invoke-direct {v2, p1, v1}, LK/c0;-><init>(Ljava/lang/Throwable;I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v2}, LC1/l;->p(LK/k0;)V

    .line 118
    .line 119
    .line 120
    throw p1
.end method

.method public final i(LB3/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LK/O;->j:Lw3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw3/f;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LK/X;

    .line 8
    .line 9
    new-instance v1, LK/q;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x3

    .line 13
    invoke-direct {v1, v3, v2}, LK/q;-><init>(ILz3/c;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1, p1}, LK/X;->a(LK/q;LB3/c;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final j(Ljava/lang/Object;ZLB3/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p3, LK/M;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LK/M;

    .line 7
    .line 8
    iget v1, v0, LK/M;->q:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LK/M;->q:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LK/M;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LK/M;-><init>(LK/O;LB3/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LK/M;->o:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, LA3/a;->k:LA3/a;

    .line 28
    .line 29
    iget v2, v0, LK/M;->q:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, LK/M;->n:LK3/p;

    .line 37
    .line 38
    invoke-static {p3}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p3}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance v5, LK3/p;

    .line 54
    .line 55
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    iget-object p3, p0, LK/O;->j:Lw3/f;

    .line 59
    .line 60
    invoke-virtual {p3}, Lw3/f;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    check-cast p3, LK/X;

    .line 65
    .line 66
    new-instance v4, LK/N;

    .line 67
    .line 68
    const/4 v9, 0x0

    .line 69
    move-object v6, p0

    .line 70
    move-object v7, p1

    .line 71
    move v8, p2

    .line 72
    invoke-direct/range {v4 .. v9}, LK/N;-><init>(LK3/p;LK/O;Ljava/lang/Object;ZLz3/c;)V

    .line 73
    .line 74
    .line 75
    iput-object v5, v0, LK/M;->n:LK3/p;

    .line 76
    .line 77
    iput v3, v0, LK/M;->q:I

    .line 78
    .line 79
    invoke-virtual {p3, v4, v0}, LK/X;->b(LK/N;LB3/c;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-ne p1, v1, :cond_3

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_3
    move-object p1, v5

    .line 87
    :goto_1
    iget p1, p1, LK3/p;->k:I

    .line 88
    .line 89
    new-instance p2, Ljava/lang/Integer;

    .line 90
    .line 91
    invoke-direct {p2, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 92
    .line 93
    .line 94
    return-object p2
.end method
