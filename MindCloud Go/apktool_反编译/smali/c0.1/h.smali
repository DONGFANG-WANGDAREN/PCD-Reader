.class public final Lc0/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final h:Lb0/l;

.field public static final i:Ljava/util/Random;


# instance fields
.field public final a:LU/S;

.field public final b:LU/Q;

.field public final c:Ljava/util/HashMap;

.field public d:Lc0/l;

.field public e:LU/T;

.field public f:Ljava/lang/String;

.field public g:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb0/l;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lb0/l;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lc0/h;->h:Lb0/l;

    .line 8
    .line 9
    new-instance v0, Ljava/util/Random;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lc0/h;->i:Ljava/util/Random;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LU/S;

    .line 5
    .line 6
    invoke-direct {v0}, LU/S;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lc0/h;->a:LU/S;

    .line 10
    .line 11
    new-instance v0, LU/Q;

    .line 12
    .line 13
    invoke-direct {v0}, LU/Q;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lc0/h;->b:LU/Q;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lc0/h;->c:Ljava/util/HashMap;

    .line 24
    .line 25
    sget-object v0, LU/T;->a:LU/P;

    .line 26
    .line 27
    iput-object v0, p0, Lc0/h;->e:LU/T;

    .line 28
    .line 29
    const-wide/16 v0, -0x1

    .line 30
    .line 31
    iput-wide v0, p0, Lc0/h;->g:J

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final a(Lc0/g;)V
    .locals 4

    .line 1
    iget-wide v0, p1, Lc0/g;->c:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v2, v0, v2

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    iget-boolean p1, p1, Lc0/g;->e:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iput-wide v0, p0, Lc0/h;->g:J

    .line 14
    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Lc0/h;->f:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method

.method public final b(ILr0/B;)Lc0/g;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lc0/h;->c:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    const/4 v5, 0x0

    .line 18
    const-wide v6, 0x7fffffffffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v8

    .line 27
    if-eqz v8, :cond_9

    .line 28
    .line 29
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    check-cast v8, Lc0/g;

    .line 34
    .line 35
    iget-wide v9, v8, Lc0/g;->c:J

    .line 36
    .line 37
    iget-object v11, v8, Lc0/g;->d:Lr0/B;

    .line 38
    .line 39
    const-wide/16 v12, -0x1

    .line 40
    .line 41
    cmp-long v9, v9, v12

    .line 42
    .line 43
    if-nez v9, :cond_2

    .line 44
    .line 45
    iget v9, v8, Lc0/g;->b:I

    .line 46
    .line 47
    if-ne v1, v9, :cond_2

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    iget-wide v9, v2, Lr0/B;->d:J

    .line 52
    .line 53
    iget-object v14, v8, Lc0/g;->g:Lc0/h;

    .line 54
    .line 55
    iget-object v15, v14, Lc0/h;->c:Ljava/util/HashMap;

    .line 56
    .line 57
    move-wide/from16 v16, v12

    .line 58
    .line 59
    iget-object v12, v14, Lc0/h;->f:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v15, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v12

    .line 65
    check-cast v12, Lc0/g;

    .line 66
    .line 67
    if-eqz v12, :cond_1

    .line 68
    .line 69
    iget-wide v12, v12, Lc0/g;->c:J

    .line 70
    .line 71
    cmp-long v15, v12, v16

    .line 72
    .line 73
    if-eqz v15, :cond_1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    iget-wide v12, v14, Lc0/h;->g:J

    .line 77
    .line 78
    const-wide/16 v14, 0x1

    .line 79
    .line 80
    add-long/2addr v12, v14

    .line 81
    :goto_1
    cmp-long v12, v9, v12

    .line 82
    .line 83
    if-ltz v12, :cond_3

    .line 84
    .line 85
    iput-wide v9, v8, Lc0/g;->c:J

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_2
    move-wide/from16 v16, v12

    .line 89
    .line 90
    :cond_3
    :goto_2
    if-eqz v2, :cond_6

    .line 91
    .line 92
    iget-wide v9, v2, Lr0/B;->d:J

    .line 93
    .line 94
    cmp-long v12, v9, v16

    .line 95
    .line 96
    if-nez v12, :cond_4

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    if-nez v11, :cond_5

    .line 100
    .line 101
    invoke-virtual {v2}, Lr0/B;->b()Z

    .line 102
    .line 103
    .line 104
    move-result v12

    .line 105
    if-nez v12, :cond_0

    .line 106
    .line 107
    iget-wide v12, v8, Lc0/g;->c:J

    .line 108
    .line 109
    cmp-long v9, v9, v12

    .line 110
    .line 111
    if-nez v9, :cond_0

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_5
    iget-wide v12, v11, Lr0/B;->d:J

    .line 115
    .line 116
    cmp-long v9, v9, v12

    .line 117
    .line 118
    if-nez v9, :cond_0

    .line 119
    .line 120
    iget v9, v2, Lr0/B;->b:I

    .line 121
    .line 122
    iget v10, v11, Lr0/B;->b:I

    .line 123
    .line 124
    if-ne v9, v10, :cond_0

    .line 125
    .line 126
    iget v9, v2, Lr0/B;->c:I

    .line 127
    .line 128
    iget v10, v11, Lr0/B;->c:I

    .line 129
    .line 130
    if-ne v9, v10, :cond_0

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_6
    :goto_3
    iget v9, v8, Lc0/g;->b:I

    .line 134
    .line 135
    if-ne v1, v9, :cond_0

    .line 136
    .line 137
    :goto_4
    iget-wide v9, v8, Lc0/g;->c:J

    .line 138
    .line 139
    cmp-long v12, v9, v16

    .line 140
    .line 141
    if-eqz v12, :cond_8

    .line 142
    .line 143
    cmp-long v12, v9, v6

    .line 144
    .line 145
    if-gez v12, :cond_7

    .line 146
    .line 147
    goto :goto_5

    .line 148
    :cond_7
    if-nez v12, :cond_0

    .line 149
    .line 150
    sget-object v9, LX/G;->a:Ljava/lang/String;

    .line 151
    .line 152
    iget-object v9, v5, Lc0/g;->d:Lr0/B;

    .line 153
    .line 154
    if-eqz v9, :cond_0

    .line 155
    .line 156
    if-eqz v11, :cond_0

    .line 157
    .line 158
    move-object v5, v8

    .line 159
    goto/16 :goto_0

    .line 160
    .line 161
    :cond_8
    :goto_5
    move-object v5, v8

    .line 162
    move-wide v6, v9

    .line 163
    goto/16 :goto_0

    .line 164
    .line 165
    :cond_9
    if-nez v5, :cond_a

    .line 166
    .line 167
    sget-object v4, Lc0/h;->h:Lb0/l;

    .line 168
    .line 169
    invoke-virtual {v4}, Lb0/l;->get()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    check-cast v4, Ljava/lang/String;

    .line 174
    .line 175
    new-instance v5, Lc0/g;

    .line 176
    .line 177
    invoke-direct {v5, v0, v4, v1, v2}, Lc0/g;-><init>(Lc0/h;Ljava/lang/String;ILr0/B;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v3, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    :cond_a
    return-object v5
.end method

.method public final declared-synchronized c(LU/T;Lr0/B;)Ljava/lang/String;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p2, Lr0/B;->a:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v1, p0, Lc0/h;->b:LU/Q;

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget p1, p1, LU/Q;->c:I

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lc0/h;->b(ILr0/B;)Lc0/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object p1, p1, Lc0/g;->a:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-object p1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public final d(Lc0/a;)V
    .locals 7

    .line 1
    iget-object v0, p1, Lc0/a;->b:LU/T;

    .line 2
    .line 3
    iget v1, p1, Lc0/a;->c:I

    .line 4
    .line 5
    iget-object v2, p1, Lc0/a;->d:Lr0/B;

    .line 6
    .line 7
    invoke-virtual {v0}, LU/T;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v3, p0, Lc0/h;->c:Ljava/util/HashMap;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lc0/h;->f:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    invoke-virtual {v3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lc0/g;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lc0/h;->a(Lc0/g;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget-object v0, p0, Lc0/h;->f:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lc0/g;

    .line 39
    .line 40
    invoke-virtual {p0, v1, v2}, Lc0/h;->b(ILr0/B;)Lc0/g;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v3, v3, Lc0/g;->a:Ljava/lang/String;

    .line 45
    .line 46
    iput-object v3, p0, Lc0/h;->f:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lc0/h;->e(Lc0/a;)V

    .line 49
    .line 50
    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    iget-wide v3, v2, Lr0/B;->d:J

    .line 54
    .line 55
    invoke-virtual {v2}, Lr0/B;->b()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    iget-wide v5, v0, Lc0/g;->c:J

    .line 64
    .line 65
    cmp-long p1, v5, v3

    .line 66
    .line 67
    if-nez p1, :cond_1

    .line 68
    .line 69
    iget-object p1, v0, Lc0/g;->d:Lr0/B;

    .line 70
    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    iget v0, p1, Lr0/B;->b:I

    .line 74
    .line 75
    iget v5, v2, Lr0/B;->b:I

    .line 76
    .line 77
    if-ne v0, v5, :cond_1

    .line 78
    .line 79
    iget p1, p1, Lr0/B;->c:I

    .line 80
    .line 81
    iget v0, v2, Lr0/B;->c:I

    .line 82
    .line 83
    if-eq p1, v0, :cond_2

    .line 84
    .line 85
    :cond_1
    new-instance p1, Lr0/B;

    .line 86
    .line 87
    iget-object v0, v2, Lr0/B;->a:Ljava/lang/Object;

    .line 88
    .line 89
    invoke-direct {p1, v3, v4, v0}, Lr0/B;-><init>(JLjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v1, p1}, Lc0/h;->b(ILr0/B;)Lc0/g;

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Lc0/h;->d:Lc0/l;

    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    :cond_2
    return-void
.end method

.method public final declared-synchronized e(Lc0/a;)V
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lc0/h;->d:Lc0/l;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object v0, p1, Lc0/a;->b:LU/T;

    .line 8
    .line 9
    invoke-virtual {v0}, LU/T;->p()Z

    .line 10
    .line 11
    .line 12
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :cond_0
    :try_start_1
    iget-object v0, p1, Lc0/a;->d:Lr0/B;

    .line 18
    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    iget-wide v0, v0, Lr0/B;->d:J

    .line 22
    .line 23
    const-wide/16 v2, -0x1

    .line 24
    .line 25
    cmp-long v4, v0, v2

    .line 26
    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    iget-object v4, p0, Lc0/h;->c:Ljava/util/HashMap;

    .line 30
    .line 31
    iget-object v5, p0, Lc0/h;->f:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, Lc0/g;

    .line 38
    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    iget-wide v4, v4, Lc0/g;->c:J

    .line 42
    .line 43
    cmp-long v6, v4, v2

    .line 44
    .line 45
    if-eqz v6, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-wide v4, p0, Lc0/h;->g:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    .line 50
    const-wide/16 v6, 0x1

    .line 51
    .line 52
    add-long/2addr v4, v6

    .line 53
    :goto_0
    cmp-long v0, v0, v4

    .line 54
    .line 55
    if-gez v0, :cond_2

    .line 56
    .line 57
    monitor-exit p0

    .line 58
    return-void

    .line 59
    :cond_2
    :try_start_2
    iget-object v0, p0, Lc0/h;->c:Ljava/util/HashMap;

    .line 60
    .line 61
    iget-object v1, p0, Lc0/h;->f:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Lc0/g;

    .line 68
    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    iget-wide v4, v0, Lc0/g;->c:J

    .line 72
    .line 73
    cmp-long v1, v4, v2

    .line 74
    .line 75
    if-nez v1, :cond_3

    .line 76
    .line 77
    iget v0, v0, Lc0/g;->b:I

    .line 78
    .line 79
    iget v1, p1, Lc0/a;->c:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    .line 81
    if-eq v0, v1, :cond_3

    .line 82
    .line 83
    monitor-exit p0

    .line 84
    return-void

    .line 85
    :catchall_0
    move-exception p1

    .line 86
    goto/16 :goto_2

    .line 87
    .line 88
    :cond_3
    :try_start_3
    iget v0, p1, Lc0/a;->c:I

    .line 89
    .line 90
    iget-object v1, p1, Lc0/a;->d:Lr0/B;

    .line 91
    .line 92
    invoke-virtual {p0, v0, v1}, Lc0/h;->b(ILr0/B;)Lc0/g;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget-object v1, p0, Lc0/h;->f:Ljava/lang/String;

    .line 97
    .line 98
    if-nez v1, :cond_4

    .line 99
    .line 100
    iget-object v1, v0, Lc0/g;->a:Ljava/lang/String;

    .line 101
    .line 102
    iput-object v1, p0, Lc0/h;->f:Ljava/lang/String;

    .line 103
    .line 104
    :cond_4
    iget-object v1, p1, Lc0/a;->d:Lr0/B;

    .line 105
    .line 106
    const/4 v2, 0x1

    .line 107
    if-eqz v1, :cond_5

    .line 108
    .line 109
    invoke-virtual {v1}, Lr0/B;->b()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_5

    .line 114
    .line 115
    new-instance v1, Lr0/B;

    .line 116
    .line 117
    iget-object v3, p1, Lc0/a;->d:Lr0/B;

    .line 118
    .line 119
    iget-object v4, v3, Lr0/B;->a:Ljava/lang/Object;

    .line 120
    .line 121
    iget-wide v5, v3, Lr0/B;->d:J

    .line 122
    .line 123
    iget v3, v3, Lr0/B;->b:I

    .line 124
    .line 125
    invoke-direct {v1, v4, v5, v6, v3}, Lr0/B;-><init>(Ljava/lang/Object;JI)V

    .line 126
    .line 127
    .line 128
    iget v3, p1, Lc0/a;->c:I

    .line 129
    .line 130
    invoke-virtual {p0, v3, v1}, Lc0/h;->b(ILr0/B;)Lc0/g;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    iget-boolean v3, v1, Lc0/g;->e:Z

    .line 135
    .line 136
    if-nez v3, :cond_5

    .line 137
    .line 138
    iput-boolean v2, v1, Lc0/g;->e:Z

    .line 139
    .line 140
    iget-object v1, p1, Lc0/a;->b:LU/T;

    .line 141
    .line 142
    iget-object v3, p1, Lc0/a;->d:Lr0/B;

    .line 143
    .line 144
    iget-object v3, v3, Lr0/B;->a:Ljava/lang/Object;

    .line 145
    .line 146
    iget-object v4, p0, Lc0/h;->b:LU/Q;

    .line 147
    .line 148
    invoke-virtual {v1, v3, v4}, LU/T;->g(Ljava/lang/Object;LU/Q;)LU/Q;

    .line 149
    .line 150
    .line 151
    iget-object v1, p0, Lc0/h;->b:LU/Q;

    .line 152
    .line 153
    iget-object v3, p1, Lc0/a;->d:Lr0/B;

    .line 154
    .line 155
    iget v3, v3, Lr0/B;->b:I

    .line 156
    .line 157
    invoke-virtual {v1, v3}, LU/Q;->d(I)J

    .line 158
    .line 159
    .line 160
    const-wide/16 v3, 0x0

    .line 161
    .line 162
    invoke-static {v3, v4}, LX/G;->Z(J)J

    .line 163
    .line 164
    .line 165
    move-result-wide v5

    .line 166
    iget-object v1, p0, Lc0/h;->b:LU/Q;

    .line 167
    .line 168
    iget-wide v7, v1, LU/Q;->e:J

    .line 169
    .line 170
    invoke-static {v7, v8}, LX/G;->Z(J)J

    .line 171
    .line 172
    .line 173
    move-result-wide v7

    .line 174
    add-long/2addr v5, v7

    .line 175
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 176
    .line 177
    .line 178
    iget-object v1, p0, Lc0/h;->d:Lc0/l;

    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    :cond_5
    iget-boolean v1, v0, Lc0/g;->e:Z

    .line 184
    .line 185
    if-nez v1, :cond_6

    .line 186
    .line 187
    iput-boolean v2, v0, Lc0/g;->e:Z

    .line 188
    .line 189
    iget-object v1, p0, Lc0/h;->d:Lc0/l;

    .line 190
    .line 191
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    :cond_6
    iget-object v1, v0, Lc0/g;->a:Ljava/lang/String;

    .line 195
    .line 196
    iget-object v3, p0, Lc0/h;->f:Ljava/lang/String;

    .line 197
    .line 198
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    if-eqz v1, :cond_8

    .line 203
    .line 204
    iget-boolean v1, v0, Lc0/g;->f:Z

    .line 205
    .line 206
    if-nez v1, :cond_8

    .line 207
    .line 208
    iput-boolean v2, v0, Lc0/g;->f:Z

    .line 209
    .line 210
    iget-object v1, p0, Lc0/h;->d:Lc0/l;

    .line 211
    .line 212
    iget-object v0, v0, Lc0/g;->a:Ljava/lang/String;

    .line 213
    .line 214
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 215
    .line 216
    .line 217
    iget-object v2, p1, Lc0/a;->d:Lr0/B;

    .line 218
    .line 219
    if-eqz v2, :cond_7

    .line 220
    .line 221
    invoke-virtual {v2}, Lr0/B;->b()Z

    .line 222
    .line 223
    .line 224
    move-result v2

    .line 225
    if-eqz v2, :cond_7

    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_7
    invoke-virtual {v1}, Lc0/l;->b()V

    .line 229
    .line 230
    .line 231
    iput-object v0, v1, Lc0/l;->j:Ljava/lang/String;

    .line 232
    .line 233
    invoke-static {}, Lc0/j;->f()Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-static {v0}, Lc0/i;->k(Landroid/media/metrics/PlaybackMetrics$Builder;)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-static {v0}, Lc0/i;->w(Landroid/media/metrics/PlaybackMetrics$Builder;)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    iput-object v0, v1, Lc0/l;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 246
    .line 247
    iget-object v0, p1, Lc0/a;->b:LU/T;

    .line 248
    .line 249
    iget-object p1, p1, Lc0/a;->d:Lr0/B;

    .line 250
    .line 251
    invoke-virtual {v1, v0, p1}, Lc0/l;->c(LU/T;Lr0/B;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 252
    .line 253
    .line 254
    :cond_8
    :goto_1
    monitor-exit p0

    .line 255
    return-void

    .line 256
    :goto_2
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 257
    throw p1
.end method
