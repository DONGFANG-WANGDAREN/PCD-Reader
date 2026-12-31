.class public final LB/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LB/a;->k:I

    iput-object p2, p0, LB/a;->l:Ljava/lang/Object;

    iput-object p3, p0, LB/a;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V
    .locals 0

    .line 2
    iput p3, p0, LB/a;->k:I

    iput-object p1, p0, LB/a;->m:Ljava/lang/Object;

    iput-object p2, p0, LB/a;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a()V
    .locals 5

    .line 1
    iget-object v0, p0, LB/a;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LO/f;

    .line 4
    .line 5
    iget-object v1, p0, LB/a;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lg3/n;

    .line 8
    .line 9
    iget-object v0, v0, LO/f;->b:Ljava/lang/Object;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget v2, v1, Lg3/n;->k:I

    .line 15
    .line 16
    packed-switch v2, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    check-cast v0, LL1/d;

    .line 20
    .line 21
    iget-object v0, v1, Lg3/n;->l:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lo2/g;

    .line 24
    .line 25
    iget-object v2, v0, Lo2/g;->c:Lh0/f;

    .line 26
    .line 27
    monitor-enter v2

    .line 28
    const/4 v0, 0x0

    .line 29
    :try_start_0
    iput-boolean v0, v2, Lh0/f;->k:Z

    .line 30
    .line 31
    iget-object v0, v2, Lh0/f;->l:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, LO/f;

    .line 34
    .line 35
    iget-object v0, v0, LO/f;->c:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Ld2/g;

    .line 38
    .line 39
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    if-eqz v0, :cond_9

    .line 41
    .line 42
    iget-object v1, v2, Lh0/f;->m:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Lo2/a;

    .line 45
    .line 46
    const/16 v2, 0x989

    .line 47
    .line 48
    invoke-virtual {v1, v0, v2}, Lc2/f;->b(Ld2/g;I)Lt2/i;

    .line 49
    .line 50
    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :catchall_0
    move-exception v0

    .line 54
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    throw v0

    .line 56
    :pswitch_0
    move-object v2, v0

    .line 57
    check-cast v2, LL1/d;

    .line 58
    .line 59
    iget-object v0, v1, Lg3/n;->l:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Lcom/google/android/gms/location/LocationAvailability;

    .line 62
    .line 63
    monitor-enter v2

    .line 64
    :try_start_2
    iget v0, v0, Lcom/google/android/gms/location/LocationAvailability;->n:I

    .line 65
    .line 66
    const/16 v1, 0x3e8

    .line 67
    .line 68
    if-ge v0, v1, :cond_1

    .line 69
    .line 70
    const/4 v0, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    const/4 v0, 0x0

    .line 73
    :goto_0
    if-nez v0, :cond_2

    .line 74
    .line 75
    iget-object v0, v2, LL1/d;->b:Landroid/content/Context;

    .line 76
    .line 77
    invoke-static {v0}, LL1/h;->b(Landroid/content/Context;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_2

    .line 82
    .line 83
    iget-object v0, v2, LL1/d;->c:LL1/e;

    .line 84
    .line 85
    iget-object v0, v0, LL1/e;->g:LK1/a;

    .line 86
    .line 87
    if-eqz v0, :cond_2

    .line 88
    .line 89
    const/4 v1, 0x3

    .line 90
    invoke-interface {v0, v1}, LK1/a;->onError(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :catchall_1
    move-exception v0

    .line 95
    goto :goto_2

    .line 96
    :cond_2
    :goto_1
    monitor-exit v2

    .line 97
    goto/16 :goto_5

    .line 98
    .line 99
    :goto_2
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 100
    throw v0

    .line 101
    :pswitch_1
    check-cast v0, LL1/d;

    .line 102
    .line 103
    iget-object v1, v1, Lg3/n;->l:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v1, Lcom/google/android/gms/location/LocationResult;

    .line 106
    .line 107
    monitor-enter v0

    .line 108
    :try_start_4
    iget-object v2, v0, LL1/d;->c:LL1/e;

    .line 109
    .line 110
    iget-object v2, v2, LL1/e;->h:LL1/o;

    .line 111
    .line 112
    if-nez v2, :cond_4

    .line 113
    .line 114
    const-string v1, "FlutterGeolocator"

    .line 115
    .line 116
    const-string v2, "LocationCallback was called with empty locationResult or no positionChangedCallback was registered."

    .line 117
    .line 118
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    iget-object v1, v0, LL1/d;->c:LL1/e;

    .line 122
    .line 123
    iget-object v2, v1, LL1/e;->c:Lo2/a;

    .line 124
    .line 125
    iget-object v1, v1, LL1/e;->b:LL1/d;

    .line 126
    .line 127
    invoke-virtual {v2, v1}, Lo2/a;->d(LL1/d;)Lt2/i;

    .line 128
    .line 129
    .line 130
    iget-object v1, v0, LL1/d;->c:LL1/e;

    .line 131
    .line 132
    iget-object v1, v1, LL1/e;->g:LK1/a;

    .line 133
    .line 134
    if-eqz v1, :cond_3

    .line 135
    .line 136
    const/4 v2, 0x2

    .line 137
    invoke-interface {v1, v2}, LK1/a;->onError(I)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 138
    .line 139
    .line 140
    goto :goto_3

    .line 141
    :catchall_2
    move-exception v1

    .line 142
    goto :goto_6

    .line 143
    :cond_3
    :goto_3
    monitor-exit v0

    .line 144
    goto :goto_5

    .line 145
    :cond_4
    :try_start_5
    iget-object v1, v1, Lcom/google/android/gms/location/LocationResult;->k:Ljava/util/List;

    .line 146
    .line 147
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    if-nez v2, :cond_5

    .line 152
    .line 153
    const/4 v1, 0x0

    .line 154
    goto :goto_4

    .line 155
    :cond_5
    add-int/lit8 v2, v2, -0x1

    .line 156
    .line 157
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    check-cast v1, Landroid/location/Location;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 162
    .line 163
    :goto_4
    if-nez v1, :cond_6

    .line 164
    .line 165
    monitor-exit v0

    .line 166
    goto :goto_5

    .line 167
    :cond_6
    :try_start_6
    invoke-virtual {v1}, Landroid/location/Location;->getExtras()Landroid/os/Bundle;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    if-nez v2, :cond_7

    .line 172
    .line 173
    sget-object v2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 174
    .line 175
    invoke-virtual {v1, v2}, Landroid/location/Location;->setExtras(Landroid/os/Bundle;)V

    .line 176
    .line 177
    .line 178
    :cond_7
    iget-object v2, v0, LL1/d;->a:LL1/j;

    .line 179
    .line 180
    if-eqz v2, :cond_8

    .line 181
    .line 182
    invoke-virtual {v1}, Landroid/location/Location;->getExtras()Landroid/os/Bundle;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    const-string v3, "geolocator_use_mslAltitude"

    .line 187
    .line 188
    iget-object v4, v0, LL1/d;->a:LL1/j;

    .line 189
    .line 190
    iget-boolean v4, v4, LL1/j;->d:Z

    .line 191
    .line 192
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 193
    .line 194
    .line 195
    :cond_8
    iget-object v2, v0, LL1/d;->c:LL1/e;

    .line 196
    .line 197
    iget-object v2, v2, LL1/e;->d:LL1/n;

    .line 198
    .line 199
    invoke-virtual {v2, v1}, LL1/n;->a(Landroid/location/Location;)V

    .line 200
    .line 201
    .line 202
    iget-object v2, v0, LL1/d;->c:LL1/e;

    .line 203
    .line 204
    iget-object v2, v2, LL1/e;->h:LL1/o;

    .line 205
    .line 206
    invoke-interface {v2, v1}, LL1/o;->a(Landroid/location/Location;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 207
    .line 208
    .line 209
    monitor-exit v0

    .line 210
    :cond_9
    :goto_5
    return-void

    .line 211
    :goto_6
    :try_start_7
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 212
    throw v1

    .line 213
    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final b()V
    .locals 3

    .line 1
    iget-object v0, p0, LB/a;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lt2/g;

    .line 4
    .line 5
    iget-object v0, v0, Lt2/g;->c:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, LB/a;->m:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lt2/g;

    .line 11
    .line 12
    iget-object v1, v1, Lt2/g;->d:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lt2/a;

    .line 15
    .line 16
    iget-object v2, p0, LB/a;->l:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v2, Lt2/i;

    .line 19
    .line 20
    invoke-interface {v1, v2}, Lt2/a;->K(Lt2/i;)V

    .line 21
    .line 22
    .line 23
    monitor-exit v0

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw v1
.end method

.method private final c()V
    .locals 4

    .line 1
    iget-object v0, p0, LB/a;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lt2/g;

    .line 4
    .line 5
    iget-object v0, v0, Lt2/g;->c:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, LB/a;->m:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lt2/g;

    .line 11
    .line 12
    iget-object v1, v1, Lt2/g;->d:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lt2/b;

    .line 15
    .line 16
    iget-object v2, p0, LB/a;->l:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v2, Lt2/i;

    .line 19
    .line 20
    iget-object v3, v2, Lt2/i;->a:Ljava/lang/Object;

    .line 21
    .line 22
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    :try_start_1
    iget-object v2, v2, Lt2/i;->f:Ljava/lang/Exception;

    .line 24
    .line 25
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    :try_start_2
    invoke-static {v2}, Le2/s;->d(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v1, v2}, Lt2/b;->c(Ljava/lang/Exception;)V

    .line 30
    .line 31
    .line 32
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_0

    .line 36
    :catchall_1
    move-exception v1

    .line 37
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 38
    :try_start_4
    throw v1

    .line 39
    :goto_0
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 40
    throw v1
.end method


# virtual methods
.method public final run()V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, LB/a;->k:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v0, v1, LB/a;->m:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lt2/g;

    .line 15
    .line 16
    iget-object v2, v0, Lt2/g;->c:Ljava/lang/Object;

    .line 17
    .line 18
    monitor-enter v2

    .line 19
    :try_start_0
    iget-object v0, v1, LB/a;->m:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Lt2/g;

    .line 22
    .line 23
    iget-object v0, v0, Lt2/g;->d:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, LE0/a;

    .line 26
    .line 27
    iget-object v3, v1, LB/a;->l:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v3, Lt2/i;

    .line 30
    .line 31
    invoke-virtual {v3}, Lt2/i;->a()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    iget v4, v0, LE0/a;->k:I

    .line 36
    .line 37
    packed-switch v4, :pswitch_data_1

    .line 38
    .line 39
    .line 40
    iget-object v0, v0, LE0/a;->l:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, LJ1/f;

    .line 43
    .line 44
    check-cast v3, Landroid/location/Location;

    .line 45
    .line 46
    invoke-virtual {v0, v3}, LJ1/f;->a(Landroid/location/Location;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :pswitch_0
    iget-object v0, v0, LE0/a;->l:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, LL1/e;

    .line 53
    .line 54
    check-cast v3, Lq2/d;

    .line 55
    .line 56
    iget-object v3, v0, LL1/e;->f:LL1/j;

    .line 57
    .line 58
    invoke-virtual {v0, v3}, LL1/e;->h(LL1/j;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    monitor-exit v2

    .line 62
    return-void

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    throw v0

    .line 66
    :pswitch_1
    invoke-direct {v1}, LB/a;->c()V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :pswitch_2
    invoke-direct {v1}, LB/a;->b()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :pswitch_3
    iget-object v0, v1, LB/a;->l:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, Lt2/i;

    .line 77
    .line 78
    iget-boolean v0, v0, Lt2/i;->d:Z

    .line 79
    .line 80
    if-eqz v0, :cond_1

    .line 81
    .line 82
    iget-object v0, v1, LB/a;->m:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Lt2/f;

    .line 85
    .line 86
    iget-object v0, v0, Lt2/f;->a:Lt2/i;

    .line 87
    .line 88
    iget-object v2, v0, Lt2/i;->a:Ljava/lang/Object;

    .line 89
    .line 90
    monitor-enter v2

    .line 91
    :try_start_1
    iget-boolean v3, v0, Lt2/i;->c:Z

    .line 92
    .line 93
    if-eqz v3, :cond_0

    .line 94
    .line 95
    monitor-exit v2

    .line 96
    goto :goto_4

    .line 97
    :catchall_1
    move-exception v0

    .line 98
    goto :goto_1

    .line 99
    :cond_0
    iput-boolean v4, v0, Lt2/i;->c:Z

    .line 100
    .line 101
    iput-boolean v4, v0, Lt2/i;->d:Z

    .line 102
    .line 103
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 104
    iget-object v2, v0, Lt2/i;->b:Lh0/f;

    .line 105
    .line 106
    invoke-virtual {v2, v0}, Lh0/f;->g(Lt2/i;)V

    .line 107
    .line 108
    .line 109
    goto :goto_4

    .line 110
    :goto_1
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 111
    throw v0

    .line 112
    :cond_1
    :try_start_3
    iget-object v0, v1, LB/a;->m:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Lt2/f;
    :try_end_3
    .catch Lt2/c; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 115
    .line 116
    iget-object v0, v0, Lt2/f;->a:Lt2/i;

    .line 117
    .line 118
    invoke-virtual {v0, v5}, Lt2/i;->d(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    goto :goto_4

    .line 122
    :catch_0
    move-exception v0

    .line 123
    goto :goto_2

    .line 124
    :catch_1
    move-exception v0

    .line 125
    goto :goto_3

    .line 126
    :goto_2
    iget-object v2, v1, LB/a;->m:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v2, Lt2/f;

    .line 129
    .line 130
    iget-object v2, v2, Lt2/f;->a:Lt2/i;

    .line 131
    .line 132
    invoke-virtual {v2, v0}, Lt2/i;->c(Ljava/lang/Exception;)V

    .line 133
    .line 134
    .line 135
    goto :goto_4

    .line 136
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    instance-of v2, v2, Ljava/lang/Exception;

    .line 141
    .line 142
    if-eqz v2, :cond_2

    .line 143
    .line 144
    iget-object v2, v1, LB/a;->m:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v2, Lt2/f;

    .line 147
    .line 148
    iget-object v2, v2, Lt2/f;->a:Lt2/i;

    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Ljava/lang/Exception;

    .line 155
    .line 156
    invoke-virtual {v2, v0}, Lt2/i;->c(Ljava/lang/Exception;)V

    .line 157
    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_2
    iget-object v2, v1, LB/a;->m:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast v2, Lt2/f;

    .line 163
    .line 164
    iget-object v2, v2, Lt2/f;->a:Lt2/i;

    .line 165
    .line 166
    invoke-virtual {v2, v0}, Lt2/i;->c(Ljava/lang/Exception;)V

    .line 167
    .line 168
    .line 169
    :goto_4
    return-void

    .line 170
    :pswitch_4
    iget-object v0, v1, LB/a;->l:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v0, Lk/f;

    .line 173
    .line 174
    iget-object v2, v1, LB/a;->m:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v2, Lk/i;

    .line 177
    .line 178
    iget-object v4, v2, Lk/i;->m:Lj/i;

    .line 179
    .line 180
    if-eqz v4, :cond_5

    .line 181
    .line 182
    iget-object v4, v4, Lj/i;->e:Lg3/n;

    .line 183
    .line 184
    if-eqz v4, :cond_5

    .line 185
    .line 186
    iget-object v4, v4, Lg3/n;->l:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast v4, Landroidx/appcompat/widget/ActionMenuView;

    .line 189
    .line 190
    iget-object v4, v4, Landroidx/appcompat/widget/ActionMenuView;->D:Lk/L0;

    .line 191
    .line 192
    if-eqz v4, :cond_5

    .line 193
    .line 194
    iget-object v4, v4, Lk/L0;->a:Landroidx/appcompat/widget/Toolbar;

    .line 195
    .line 196
    iget-object v6, v4, Landroidx/appcompat/widget/Toolbar;->k:Landroidx/appcompat/widget/ActionMenuView;

    .line 197
    .line 198
    iget-object v6, v6, Landroidx/appcompat/widget/ActionMenuView;->C:Lk/i;

    .line 199
    .line 200
    if-eqz v6, :cond_3

    .line 201
    .line 202
    iget-object v6, v6, Lk/i;->B:Lk/f;

    .line 203
    .line 204
    if-eqz v6, :cond_3

    .line 205
    .line 206
    invoke-virtual {v6}, Lj/n;->b()Z

    .line 207
    .line 208
    .line 209
    move-result v6

    .line 210
    if-eqz v6, :cond_3

    .line 211
    .line 212
    goto :goto_5

    .line 213
    :cond_3
    iget-object v4, v4, Landroidx/appcompat/widget/Toolbar;->Q:LE/i;

    .line 214
    .line 215
    iget-object v4, v4, LE/i;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 216
    .line 217
    invoke-virtual {v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 222
    .line 223
    .line 224
    move-result v6

    .line 225
    if-nez v6, :cond_4

    .line 226
    .line 227
    goto :goto_5

    .line 228
    :cond_4
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    check-cast v0, LS/g;

    .line 233
    .line 234
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    throw v5

    .line 238
    :cond_5
    :goto_5
    iget-object v4, v2, Lk/i;->q:Landroidx/appcompat/widget/ActionMenuView;

    .line 239
    .line 240
    if-eqz v4, :cond_8

    .line 241
    .line 242
    invoke-virtual {v4}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    if-eqz v4, :cond_8

    .line 247
    .line 248
    invoke-virtual {v0}, Lj/n;->b()Z

    .line 249
    .line 250
    .line 251
    move-result v4

    .line 252
    if-eqz v4, :cond_6

    .line 253
    .line 254
    goto :goto_6

    .line 255
    :cond_6
    iget-object v4, v0, Lj/n;->e:Landroid/view/View;

    .line 256
    .line 257
    if-nez v4, :cond_7

    .line 258
    .line 259
    goto :goto_7

    .line 260
    :cond_7
    invoke-virtual {v0, v3, v3, v3, v3}, Lj/n;->d(IIZZ)V

    .line 261
    .line 262
    .line 263
    :goto_6
    iput-object v0, v2, Lk/i;->B:Lk/f;

    .line 264
    .line 265
    :cond_8
    :goto_7
    iput-object v5, v2, Lk/i;->D:LB/a;

    .line 266
    .line 267
    return-void

    .line 268
    :pswitch_5
    iget-object v0, v1, LB/a;->m:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast v0, Ld2/w;

    .line 271
    .line 272
    iget-object v2, v1, LB/a;->l:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v2, Ls2/f;

    .line 275
    .line 276
    iget-object v3, v2, Ls2/f;->l:Lb2/a;

    .line 277
    .line 278
    iget v4, v3, Lb2/a;->l:I

    .line 279
    .line 280
    if-nez v4, :cond_e

    .line 281
    .line 282
    iget-object v2, v2, Ls2/f;->m:Le2/o;

    .line 283
    .line 284
    invoke-static {v2}, Le2/s;->d(Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    iget-object v3, v2, Le2/o;->m:Lb2/a;

    .line 288
    .line 289
    iget v4, v3, Lb2/a;->l:I

    .line 290
    .line 291
    if-nez v4, :cond_d

    .line 292
    .line 293
    iget-object v3, v0, Ld2/w;->i:Ld2/o;

    .line 294
    .line 295
    iget-object v2, v2, Le2/o;->l:Landroid/os/IBinder;

    .line 296
    .line 297
    if-nez v2, :cond_9

    .line 298
    .line 299
    goto :goto_8

    .line 300
    :cond_9
    sget v4, Le2/a;->c:I

    .line 301
    .line 302
    const-string v4, "com.google.android.gms.common.internal.IAccountAccessor"

    .line 303
    .line 304
    invoke-interface {v2, v4}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 305
    .line 306
    .line 307
    move-result-object v4

    .line 308
    instance-of v5, v4, Le2/f;

    .line 309
    .line 310
    if-eqz v5, :cond_a

    .line 311
    .line 312
    move-object v5, v4

    .line 313
    check-cast v5, Le2/f;

    .line 314
    .line 315
    goto :goto_8

    .line 316
    :cond_a
    new-instance v5, Le2/D;

    .line 317
    .line 318
    invoke-direct {v5, v2}, Le2/D;-><init>(Landroid/os/IBinder;)V

    .line 319
    .line 320
    .line 321
    :goto_8
    iget-object v2, v0, Ld2/w;->f:Ljava/util/Set;

    .line 322
    .line 323
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 324
    .line 325
    .line 326
    if-eqz v5, :cond_c

    .line 327
    .line 328
    if-nez v2, :cond_b

    .line 329
    .line 330
    goto :goto_9

    .line 331
    :cond_b
    iput-object v5, v3, Ld2/o;->d:Ljava/lang/Object;

    .line 332
    .line 333
    iput-object v2, v3, Ld2/o;->e:Ljava/lang/Object;

    .line 334
    .line 335
    iget-boolean v4, v3, Ld2/o;->a:Z

    .line 336
    .line 337
    if-eqz v4, :cond_f

    .line 338
    .line 339
    iget-object v3, v3, Ld2/o;->b:Ljava/lang/Object;

    .line 340
    .line 341
    check-cast v3, Lc2/c;

    .line 342
    .line 343
    invoke-interface {v3, v5, v2}, Lc2/c;->c(Le2/f;Ljava/util/Set;)V

    .line 344
    .line 345
    .line 346
    goto :goto_a

    .line 347
    :cond_c
    :goto_9
    new-instance v2, Ljava/lang/Exception;

    .line 348
    .line 349
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 350
    .line 351
    .line 352
    const-string v4, "GoogleApiManager"

    .line 353
    .line 354
    const-string v5, "Received null response from onSignInSuccess"

    .line 355
    .line 356
    invoke-static {v4, v5, v2}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 357
    .line 358
    .line 359
    new-instance v2, Lb2/a;

    .line 360
    .line 361
    const/4 v4, 0x4

    .line 362
    invoke-direct {v2, v4}, Lb2/a;-><init>(I)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v3, v2}, Ld2/o;->c(Lb2/a;)V

    .line 366
    .line 367
    .line 368
    goto :goto_a

    .line 369
    :cond_d
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    new-instance v4, Ljava/lang/Exception;

    .line 374
    .line 375
    invoke-direct {v4}, Ljava/lang/Exception;-><init>()V

    .line 376
    .line 377
    .line 378
    const-string v5, "Sign-in succeeded with resolve account failure: "

    .line 379
    .line 380
    const-string v6, "SignInCoordinator"

    .line 381
    .line 382
    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    invoke-static {v6, v2, v4}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 387
    .line 388
    .line 389
    iget-object v2, v0, Ld2/w;->i:Ld2/o;

    .line 390
    .line 391
    invoke-virtual {v2, v3}, Ld2/o;->c(Lb2/a;)V

    .line 392
    .line 393
    .line 394
    iget-object v0, v0, Ld2/w;->h:Ls2/a;

    .line 395
    .line 396
    invoke-interface {v0}, Lc2/c;->k()V

    .line 397
    .line 398
    .line 399
    goto :goto_b

    .line 400
    :cond_e
    iget-object v2, v0, Ld2/w;->i:Ld2/o;

    .line 401
    .line 402
    invoke-virtual {v2, v3}, Ld2/o;->c(Lb2/a;)V

    .line 403
    .line 404
    .line 405
    :cond_f
    :goto_a
    iget-object v0, v0, Ld2/w;->h:Ls2/a;

    .line 406
    .line 407
    invoke-interface {v0}, Lc2/c;->k()V

    .line 408
    .line 409
    .line 410
    :goto_b
    return-void

    .line 411
    :pswitch_6
    invoke-direct {v1}, LB/a;->a()V

    .line 412
    .line 413
    .line 414
    return-void

    .line 415
    :pswitch_7
    iget-object v0, v1, LB/a;->l:Ljava/lang/Object;

    .line 416
    .line 417
    check-cast v0, Lb2/a;

    .line 418
    .line 419
    iget-object v2, v1, LB/a;->m:Ljava/lang/Object;

    .line 420
    .line 421
    check-cast v2, Ld2/o;

    .line 422
    .line 423
    iget-object v3, v2, Ld2/o;->b:Ljava/lang/Object;

    .line 424
    .line 425
    check-cast v3, Lc2/c;

    .line 426
    .line 427
    iget-object v6, v2, Ld2/o;->f:Ljava/lang/Object;

    .line 428
    .line 429
    check-cast v6, Ld2/d;

    .line 430
    .line 431
    iget-object v6, v6, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 432
    .line 433
    iget-object v7, v2, Ld2/o;->c:Ljava/lang/Object;

    .line 434
    .line 435
    check-cast v7, Ld2/b;

    .line 436
    .line 437
    invoke-virtual {v6, v7}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v6

    .line 441
    check-cast v6, Ld2/m;

    .line 442
    .line 443
    if-nez v6, :cond_10

    .line 444
    .line 445
    goto :goto_c

    .line 446
    :cond_10
    iget v7, v0, Lb2/a;->l:I

    .line 447
    .line 448
    if-nez v7, :cond_12

    .line 449
    .line 450
    iput-boolean v4, v2, Ld2/o;->a:Z

    .line 451
    .line 452
    invoke-interface {v3}, Lc2/c;->l()Z

    .line 453
    .line 454
    .line 455
    move-result v0

    .line 456
    if-eqz v0, :cond_11

    .line 457
    .line 458
    iget-boolean v0, v2, Ld2/o;->a:Z

    .line 459
    .line 460
    if-eqz v0, :cond_13

    .line 461
    .line 462
    iget-object v0, v2, Ld2/o;->d:Ljava/lang/Object;

    .line 463
    .line 464
    check-cast v0, Le2/f;

    .line 465
    .line 466
    if-eqz v0, :cond_13

    .line 467
    .line 468
    iget-object v2, v2, Ld2/o;->e:Ljava/lang/Object;

    .line 469
    .line 470
    check-cast v2, Ljava/util/Set;

    .line 471
    .line 472
    invoke-interface {v3, v0, v2}, Lc2/c;->c(Le2/f;Ljava/util/Set;)V

    .line 473
    .line 474
    .line 475
    goto :goto_c

    .line 476
    :cond_11
    :try_start_4
    invoke-interface {v3}, Lc2/c;->a()Ljava/util/Set;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    invoke-interface {v3, v5, v0}, Lc2/c;->c(Le2/f;Ljava/util/Set;)V
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_4 .. :try_end_4} :catch_2

    .line 481
    .line 482
    .line 483
    goto :goto_c

    .line 484
    :catch_2
    move-exception v0

    .line 485
    const-string v2, "GoogleApiManager"

    .line 486
    .line 487
    const-string v4, "Failed to get service from broker. "

    .line 488
    .line 489
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 490
    .line 491
    .line 492
    const-string v0, "Failed to get service from broker."

    .line 493
    .line 494
    invoke-interface {v3, v0}, Lc2/c;->b(Ljava/lang/String;)V

    .line 495
    .line 496
    .line 497
    new-instance v0, Lb2/a;

    .line 498
    .line 499
    const/16 v2, 0xa

    .line 500
    .line 501
    invoke-direct {v0, v2}, Lb2/a;-><init>(I)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v6, v0, v5}, Ld2/m;->o(Lb2/a;Ljava/lang/RuntimeException;)V

    .line 505
    .line 506
    .line 507
    goto :goto_c

    .line 508
    :cond_12
    invoke-virtual {v6, v0, v5}, Ld2/m;->o(Lb2/a;Ljava/lang/RuntimeException;)V

    .line 509
    .line 510
    .line 511
    :cond_13
    :goto_c
    return-void

    .line 512
    :pswitch_8
    iget-object v0, v1, LB/a;->m:Ljava/lang/Object;

    .line 513
    .line 514
    move-object v2, v0

    .line 515
    check-cast v2, LZ3/g;

    .line 516
    .line 517
    iget-object v6, v2, LZ3/g;->m:LU3/r;

    .line 518
    .line 519
    :cond_14
    :try_start_5
    iget-object v0, v1, LB/a;->l:Ljava/lang/Object;

    .line 520
    .line 521
    check-cast v0, Ljava/lang/Runnable;

    .line 522
    .line 523
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 524
    .line 525
    .line 526
    goto :goto_d

    .line 527
    :catchall_2
    move-exception v0

    .line 528
    sget-object v5, Lz3/i;->k:Lz3/i;

    .line 529
    .line 530
    invoke-static {v0, v5}, LU3/v;->e(Ljava/lang/Throwable;Lz3/h;)V

    .line 531
    .line 532
    .line 533
    :goto_d
    invoke-virtual {v2}, LZ3/g;->h()Ljava/lang/Runnable;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    if-nez v0, :cond_15

    .line 538
    .line 539
    goto :goto_e

    .line 540
    :cond_15
    iput-object v0, v1, LB/a;->l:Ljava/lang/Object;

    .line 541
    .line 542
    add-int/2addr v3, v4

    .line 543
    const/16 v0, 0x10

    .line 544
    .line 545
    if-lt v3, v0, :cond_14

    .line 546
    .line 547
    invoke-virtual {v6, v2}, LU3/r;->e(Lz3/h;)Z

    .line 548
    .line 549
    .line 550
    move-result v0

    .line 551
    if-eqz v0, :cond_14

    .line 552
    .line 553
    invoke-virtual {v6, v2, v1}, LU3/r;->d(Lz3/h;Ljava/lang/Runnable;)V

    .line 554
    .line 555
    .line 556
    :goto_e
    return-void

    .line 557
    :pswitch_9
    iget-object v0, v1, LB/a;->m:Ljava/lang/Object;

    .line 558
    .line 559
    check-cast v0, LT2/c;

    .line 560
    .line 561
    iget-object v2, v0, LT2/c;->m:LT2/d;

    .line 562
    .line 563
    iget-object v0, v1, LB/a;->l:Ljava/lang/Object;

    .line 564
    .line 565
    check-cast v0, Ljava/util/ArrayList;

    .line 566
    .line 567
    const-string v3, "Exception"

    .line 568
    .line 569
    iget-object v4, v2, LT2/d;->m:Ljava/lang/Object;

    .line 570
    .line 571
    check-cast v4, LM2/f;

    .line 572
    .line 573
    :try_start_6
    new-instance v6, Lorg/json/JSONArray;

    .line 574
    .line 575
    invoke-direct {v6}, Lorg/json/JSONArray;-><init>()V

    .line 576
    .line 577
    .line 578
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 579
    .line 580
    .line 581
    move-result-object v7

    .line 582
    :cond_16
    :goto_f
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 583
    .line 584
    .line 585
    move-result v0

    .line 586
    if-eqz v0, :cond_18

    .line 587
    .line 588
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 589
    .line 590
    .line 591
    move-result-object v0

    .line 592
    check-cast v0, LT2/a;

    .line 593
    .line 594
    new-instance v8, Lorg/json/JSONObject;

    .line 595
    .line 596
    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    .line 597
    .line 598
    .line 599
    iget-boolean v9, v0, LT2/a;->d:Z

    .line 600
    .line 601
    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 602
    .line 603
    iget-object v11, v2, LT2/d;->l:Ljava/lang/Object;

    .line 604
    .line 605
    check-cast v11, Ljava/lang/Boolean;

    .line 606
    .line 607
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 608
    .line 609
    .line 610
    move-result v11

    .line 611
    if-eqz v11, :cond_17

    .line 612
    .line 613
    if-nez v9, :cond_17

    .line 614
    .line 615
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 616
    .line 617
    goto :goto_10

    .line 618
    :catch_3
    move-exception v0

    .line 619
    goto :goto_12

    .line 620
    :cond_17
    :goto_10
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 621
    .line 622
    .line 623
    move-result v9
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    .line 624
    if-eqz v9, :cond_16

    .line 625
    .line 626
    :try_start_7
    const-string v9, "IPAddr"

    .line 627
    .line 628
    iget-object v10, v0, LT2/a;->a:Ljava/lang/String;

    .line 629
    .line 630
    invoke-virtual {v8, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 631
    .line 632
    .line 633
    const-string v9, "HWAddr"

    .line 634
    .line 635
    iget-object v10, v0, LT2/a;->b:Ljava/lang/String;

    .line 636
    .line 637
    invoke-virtual {v8, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 638
    .line 639
    .line 640
    const-string v9, "Device"

    .line 641
    .line 642
    iget-object v10, v0, LT2/a;->c:Ljava/lang/String;

    .line 643
    .line 644
    invoke-virtual {v8, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 645
    .line 646
    .line 647
    const-string v9, "isReachable"

    .line 648
    .line 649
    iget-boolean v0, v0, LT2/a;->d:Z

    .line 650
    .line 651
    invoke-virtual {v8, v9, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;
    :try_end_7
    .catch Lorg/json/JSONException; {:try_start_7 .. :try_end_7} :catch_4
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3

    .line 652
    .line 653
    .line 654
    goto :goto_11

    .line 655
    :catch_4
    move-exception v0

    .line 656
    :try_start_8
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v0

    .line 660
    invoke-virtual {v4, v3, v0, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 661
    .line 662
    .line 663
    :goto_11
    invoke-virtual {v6, v8}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 664
    .line 665
    .line 666
    goto :goto_f

    .line 667
    :cond_18
    invoke-virtual {v6}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v0

    .line 671
    invoke-virtual {v4, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3

    .line 672
    .line 673
    .line 674
    goto :goto_13

    .line 675
    :goto_12
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    invoke-virtual {v4, v3, v0, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 680
    .line 681
    .line 682
    :goto_13
    return-void

    .line 683
    :pswitch_a
    iget-object v0, v1, LB/a;->m:Ljava/lang/Object;

    .line 684
    .line 685
    check-cast v0, LR1/m;

    .line 686
    .line 687
    iget-object v0, v0, LR1/m;->a:LR1/h;

    .line 688
    .line 689
    iget-object v2, v1, LB/a;->l:Ljava/lang/Object;

    .line 690
    .line 691
    check-cast v2, LS1/a;

    .line 692
    .line 693
    iget-object v0, v0, LR1/h;->A:LQ2/b;

    .line 694
    .line 695
    iget v3, v2, LS1/a;->k:I

    .line 696
    .line 697
    invoke-virtual {v2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 698
    .line 699
    .line 700
    move-result-object v4

    .line 701
    iget-object v0, v0, LQ2/b;->l:Ljava/lang/Object;

    .line 702
    .line 703
    check-cast v0, LU2/a;

    .line 704
    .line 705
    if-eqz v0, :cond_19

    .line 706
    .line 707
    new-instance v2, Ljava/util/HashMap;

    .line 708
    .line 709
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 710
    .line 711
    .line 712
    const-string v6, "page"

    .line 713
    .line 714
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 715
    .line 716
    .line 717
    move-result-object v3

    .line 718
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 719
    .line 720
    .line 721
    const-string v3, "error"

    .line 722
    .line 723
    invoke-virtual {v4}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object v4

    .line 727
    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    iget-object v0, v0, LU2/a;->a:LU2/b;

    .line 731
    .line 732
    iget-object v0, v0, LU2/b;->l:Lh3/p;

    .line 733
    .line 734
    const-string v3, "onPageError"

    .line 735
    .line 736
    invoke-virtual {v0, v3, v2, v5}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 737
    .line 738
    .line 739
    goto :goto_14

    .line 740
    :cond_19
    const-string v0, "h"

    .line 741
    .line 742
    new-instance v4, Ljava/lang/StringBuilder;

    .line 743
    .line 744
    const-string v5, "Cannot open page "

    .line 745
    .line 746
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 747
    .line 748
    .line 749
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 750
    .line 751
    .line 752
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 753
    .line 754
    .line 755
    move-result-object v3

    .line 756
    invoke-virtual {v2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 757
    .line 758
    .line 759
    move-result-object v2

    .line 760
    invoke-static {v0, v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 761
    .line 762
    .line 763
    :goto_14
    return-void

    .line 764
    :pswitch_b
    iget-object v0, v1, LB/a;->m:Ljava/lang/Object;

    .line 765
    .line 766
    check-cast v0, LR1/m;

    .line 767
    .line 768
    iget-object v0, v0, LR1/m;->a:LR1/h;

    .line 769
    .line 770
    iget-object v4, v1, LB/a;->l:Ljava/lang/Object;

    .line 771
    .line 772
    check-cast v4, LV1/b;

    .line 773
    .line 774
    iget v6, v0, LR1/h;->W:I

    .line 775
    .line 776
    if-ne v6, v2, :cond_1a

    .line 777
    .line 778
    const/4 v2, 0x3

    .line 779
    iput v2, v0, LR1/h;->W:I

    .line 780
    .line 781
    iget-object v2, v0, LR1/h;->A:LQ2/b;

    .line 782
    .line 783
    iget-object v6, v0, LR1/h;->q:LR1/k;

    .line 784
    .line 785
    iget v6, v6, LR1/k;->c:I

    .line 786
    .line 787
    iget-object v2, v2, LQ2/b;->m:Ljava/lang/Object;

    .line 788
    .line 789
    check-cast v2, LU2/a;

    .line 790
    .line 791
    if-eqz v2, :cond_1a

    .line 792
    .line 793
    new-instance v7, Ljava/util/HashMap;

    .line 794
    .line 795
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 796
    .line 797
    .line 798
    const-string v8, "pages"

    .line 799
    .line 800
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 801
    .line 802
    .line 803
    move-result-object v6

    .line 804
    invoke-virtual {v7, v8, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    iget-object v2, v2, LU2/a;->a:LU2/b;

    .line 808
    .line 809
    iget-object v2, v2, LU2/b;->l:Lh3/p;

    .line 810
    .line 811
    const-string v6, "onRender"

    .line 812
    .line 813
    invoke-virtual {v2, v6, v7, v5}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 814
    .line 815
    .line 816
    :cond_1a
    iget-boolean v2, v4, LV1/b;->d:Z

    .line 817
    .line 818
    if-eqz v2, :cond_1e

    .line 819
    .line 820
    iget-object v2, v0, LR1/h;->n:LB2/b;

    .line 821
    .line 822
    iget-object v5, v2, LB2/b;->n:Ljava/lang/Object;

    .line 823
    .line 824
    check-cast v5, Ljava/util/ArrayList;

    .line 825
    .line 826
    monitor-enter v5

    .line 827
    :goto_15
    :try_start_9
    iget-object v6, v2, LB2/b;->n:Ljava/lang/Object;

    .line 828
    .line 829
    check-cast v6, Ljava/util/ArrayList;

    .line 830
    .line 831
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 832
    .line 833
    .line 834
    move-result v6

    .line 835
    const/16 v7, 0x8

    .line 836
    .line 837
    if-lt v6, v7, :cond_1b

    .line 838
    .line 839
    iget-object v6, v2, LB2/b;->n:Ljava/lang/Object;

    .line 840
    .line 841
    check-cast v6, Ljava/util/ArrayList;

    .line 842
    .line 843
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 844
    .line 845
    .line 846
    move-result-object v6

    .line 847
    check-cast v6, LV1/b;

    .line 848
    .line 849
    iget-object v6, v6, LV1/b;->b:Landroid/graphics/Bitmap;

    .line 850
    .line 851
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->recycle()V

    .line 852
    .line 853
    .line 854
    goto :goto_15

    .line 855
    :catchall_3
    move-exception v0

    .line 856
    goto :goto_17

    .line 857
    :cond_1b
    iget-object v2, v2, LB2/b;->n:Ljava/lang/Object;

    .line 858
    .line 859
    check-cast v2, Ljava/util/ArrayList;

    .line 860
    .line 861
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 862
    .line 863
    .line 864
    move-result-object v3

    .line 865
    :cond_1c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 866
    .line 867
    .line 868
    move-result v6

    .line 869
    if-eqz v6, :cond_1d

    .line 870
    .line 871
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 872
    .line 873
    .line 874
    move-result-object v6

    .line 875
    check-cast v6, LV1/b;

    .line 876
    .line 877
    invoke-virtual {v6, v4}, LV1/b;->equals(Ljava/lang/Object;)Z

    .line 878
    .line 879
    .line 880
    move-result v6

    .line 881
    if-eqz v6, :cond_1c

    .line 882
    .line 883
    iget-object v2, v4, LV1/b;->b:Landroid/graphics/Bitmap;

    .line 884
    .line 885
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    .line 886
    .line 887
    .line 888
    goto :goto_16

    .line 889
    :cond_1d
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 890
    .line 891
    .line 892
    :goto_16
    monitor-exit v5

    .line 893
    goto :goto_18

    .line 894
    :goto_17
    monitor-exit v5
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 895
    throw v0

    .line 896
    :cond_1e
    iget-object v2, v0, LR1/h;->n:LB2/b;

    .line 897
    .line 898
    iget-object v3, v2, LB2/b;->o:Ljava/lang/Object;

    .line 899
    .line 900
    monitor-enter v3

    .line 901
    :try_start_a
    invoke-virtual {v2}, LB2/b;->j()V

    .line 902
    .line 903
    .line 904
    iget-object v2, v2, LB2/b;->m:Ljava/lang/Object;

    .line 905
    .line 906
    check-cast v2, Ljava/util/PriorityQueue;

    .line 907
    .line 908
    invoke-virtual {v2, v4}, Ljava/util/PriorityQueue;->offer(Ljava/lang/Object;)Z

    .line 909
    .line 910
    .line 911
    monitor-exit v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 912
    :goto_18
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 913
    .line 914
    .line 915
    return-void

    .line 916
    :catchall_4
    move-exception v0

    .line 917
    :try_start_b
    monitor-exit v3
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 918
    throw v0

    .line 919
    :pswitch_c
    iget-object v0, v1, LB/a;->m:Ljava/lang/Object;

    .line 920
    .line 921
    check-cast v0, LM2/f;

    .line 922
    .line 923
    iget-object v0, v0, LM2/f;->b:Ljava/lang/Object;

    .line 924
    .line 925
    check-cast v0, LM2/f;

    .line 926
    .line 927
    iget-object v2, v1, LB/a;->l:Ljava/lang/Object;

    .line 928
    .line 929
    invoke-virtual {v0, v2}, LM2/f;->c(Ljava/lang/Object;)V

    .line 930
    .line 931
    .line 932
    return-void

    .line 933
    :pswitch_d
    const-string v0, "Unknown activity error, please fill an issue."

    .line 934
    .line 935
    const-string v6, "unknown_activity"

    .line 936
    .line 937
    const-string v7, "selectedItems"

    .line 938
    .line 939
    const-string v8, " - URI: "

    .line 940
    .line 941
    const-string v9, "[MultiFilePick] File #"

    .line 942
    .line 943
    const-string v10, "image/*"

    .line 944
    .line 945
    const-string v11, "unknown_path"

    .line 946
    .line 947
    const-string v12, "FilePickerDelegate"

    .line 948
    .line 949
    iget-object v13, v1, LB/a;->m:Ljava/lang/Object;

    .line 950
    .line 951
    check-cast v13, LM2/c;

    .line 952
    .line 953
    iget-object v14, v13, LM2/c;->k:Landroid/app/Activity;

    .line 954
    .line 955
    iget-object v15, v1, LB/a;->l:Ljava/lang/Object;

    .line 956
    .line 957
    check-cast v15, Landroid/content/Intent;

    .line 958
    .line 959
    if-eqz v15, :cond_3c

    .line 960
    .line 961
    move/from16 v16, v4

    .line 962
    .line 963
    new-instance v4, Ljava/util/ArrayList;

    .line 964
    .line 965
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 966
    .line 967
    .line 968
    invoke-virtual {v15}, Landroid/content/Intent;->getClipData()Landroid/content/ClipData;

    .line 969
    .line 970
    .line 971
    move-result-object v17

    .line 972
    if-eqz v17, :cond_22

    .line 973
    .line 974
    invoke-virtual {v15}, Landroid/content/Intent;->getClipData()Landroid/content/ClipData;

    .line 975
    .line 976
    .line 977
    move-result-object v0

    .line 978
    invoke-virtual {v0}, Landroid/content/ClipData;->getItemCount()I

    .line 979
    .line 980
    .line 981
    move-result v0

    .line 982
    :goto_19
    if-ge v3, v0, :cond_21

    .line 983
    .line 984
    invoke-virtual {v15}, Landroid/content/Intent;->getClipData()Landroid/content/ClipData;

    .line 985
    .line 986
    .line 987
    move-result-object v2

    .line 988
    invoke-virtual {v2, v3}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 989
    .line 990
    .line 991
    move-result-object v2

    .line 992
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 993
    .line 994
    .line 995
    move-result-object v2

    .line 996
    iget-object v5, v13, LM2/c;->o:Ljava/lang/String;

    .line 997
    .line 998
    invoke-static {v5, v10}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 999
    .line 1000
    .line 1001
    move-result v5

    .line 1002
    if-eqz v5, :cond_1f

    .line 1003
    .line 1004
    iget-boolean v5, v13, LM2/c;->p:Z

    .line 1005
    .line 1006
    if-eqz v5, :cond_1f

    .line 1007
    .line 1008
    iget v5, v13, LM2/c;->q:I

    .line 1009
    .line 1010
    if-lez v5, :cond_1f

    .line 1011
    .line 1012
    invoke-virtual {v14}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v6

    .line 1016
    invoke-static {v2, v5, v6}, Ld4/a;->d(Landroid/net/Uri;ILandroid/content/Context;)Landroid/net/Uri;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v2

    .line 1020
    :cond_1f
    iget-boolean v5, v13, LM2/c;->n:Z

    .line 1021
    .line 1022
    invoke-static {v14, v2, v5}, Ld4/a;->E(Landroid/content/Context;Landroid/net/Uri;Z)LM2/a;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v5

    .line 1026
    if-eqz v5, :cond_20

    .line 1027
    .line 1028
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1029
    .line 1030
    .line 1031
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1032
    .line 1033
    invoke-direct {v5, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1034
    .line 1035
    .line 1036
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1037
    .line 1038
    .line 1039
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v2

    .line 1046
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1047
    .line 1048
    .line 1049
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v2

    .line 1053
    invoke-static {v12, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 1054
    .line 1055
    .line 1056
    :cond_20
    add-int/lit8 v3, v3, 0x1

    .line 1057
    .line 1058
    goto :goto_19

    .line 1059
    :cond_21
    invoke-virtual {v13, v4}, LM2/c;->d(Ljava/io/Serializable;)V

    .line 1060
    .line 1061
    .line 1062
    goto/16 :goto_21

    .line 1063
    .line 1064
    :cond_22
    invoke-virtual {v15}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v17

    .line 1068
    if-eqz v17, :cond_36

    .line 1069
    .line 1070
    invoke-virtual {v15}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v0

    .line 1074
    iget-object v6, v13, LM2/c;->o:Ljava/lang/String;

    .line 1075
    .line 1076
    invoke-static {v6, v10}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1077
    .line 1078
    .line 1079
    move-result v6

    .line 1080
    if-eqz v6, :cond_23

    .line 1081
    .line 1082
    iget-boolean v6, v13, LM2/c;->p:Z

    .line 1083
    .line 1084
    if-eqz v6, :cond_23

    .line 1085
    .line 1086
    iget v6, v13, LM2/c;->q:I

    .line 1087
    .line 1088
    if-lez v6, :cond_23

    .line 1089
    .line 1090
    invoke-virtual {v14}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v7

    .line 1094
    invoke-static {v0, v6, v7}, Ld4/a;->d(Landroid/net/Uri;ILandroid/content/Context;)Landroid/net/Uri;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v0

    .line 1098
    :cond_23
    iget-object v6, v13, LM2/c;->o:Ljava/lang/String;

    .line 1099
    .line 1100
    const-string v7, "dir"

    .line 1101
    .line 1102
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1103
    .line 1104
    .line 1105
    move-result v6

    .line 1106
    if-eqz v6, :cond_33

    .line 1107
    .line 1108
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1109
    .line 1110
    invoke-static {v0}, Landroid/provider/DocumentsContract;->getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v6

    .line 1114
    invoke-static {v0, v6}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v0

    .line 1118
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1119
    .line 1120
    const-string v7, "[SingleFilePick] File URI:"

    .line 1121
    .line 1122
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1123
    .line 1124
    .line 1125
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 1126
    .line 1127
    .line 1128
    move-result-object v7

    .line 1129
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1130
    .line 1131
    .line 1132
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v6

    .line 1136
    invoke-static {v12, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 1137
    .line 1138
    .line 1139
    const-string v6, ":"

    .line 1140
    .line 1141
    const/16 v7, 0x1e

    .line 1142
    .line 1143
    if-ge v4, v7, :cond_26

    .line 1144
    .line 1145
    const-string v4, "com.android.providers.downloads.documents"

    .line 1146
    .line 1147
    invoke-virtual {v0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 1148
    .line 1149
    .line 1150
    move-result-object v7

    .line 1151
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1152
    .line 1153
    .line 1154
    move-result v4

    .line 1155
    if-eqz v4, :cond_26

    .line 1156
    .line 1157
    invoke-static {v0}, Landroid/provider/DocumentsContract;->getDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v2

    .line 1161
    sget-object v3, Landroid/os/Environment;->DIRECTORY_DOWNLOADS:Ljava/lang/String;

    .line 1162
    .line 1163
    invoke-static {v3}, Landroid/os/Environment;->getExternalStoragePublicDirectory(Ljava/lang/String;)Ljava/io/File;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v3

    .line 1167
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 1168
    .line 1169
    .line 1170
    move-result-object v3

    .line 1171
    const-string v4, "downloads"

    .line 1172
    .line 1173
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1174
    .line 1175
    .line 1176
    move-result v4

    .line 1177
    if-eqz v4, :cond_24

    .line 1178
    .line 1179
    move-object v5, v3

    .line 1180
    goto/16 :goto_1e

    .line 1181
    .line 1182
    :cond_24
    const-string v4, "^ms[df]\\:.*"

    .line 1183
    .line 1184
    invoke-virtual {v2, v4}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 1185
    .line 1186
    .line 1187
    move-result v4

    .line 1188
    if-eqz v4, :cond_25

    .line 1189
    .line 1190
    invoke-static {v14, v0}, Ld4/a;->v(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 1191
    .line 1192
    .line 1193
    move-result-object v0

    .line 1194
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1195
    .line 1196
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1197
    .line 1198
    .line 1199
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1200
    .line 1201
    .line 1202
    const-string v3, "/"

    .line 1203
    .line 1204
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1205
    .line 1206
    .line 1207
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1208
    .line 1209
    .line 1210
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v5

    .line 1214
    goto/16 :goto_1e

    .line 1215
    .line 1216
    :cond_25
    const-string v0, "raw:"

    .line 1217
    .line 1218
    invoke-virtual {v2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1219
    .line 1220
    .line 1221
    move-result v0

    .line 1222
    if-eqz v0, :cond_31

    .line 1223
    .line 1224
    invoke-virtual {v2, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v0

    .line 1228
    aget-object v5, v0, v16

    .line 1229
    .line 1230
    goto/16 :goto_1e

    .line 1231
    .line 1232
    :cond_26
    invoke-static {v0}, Landroid/provider/DocumentsContract;->getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v4

    .line 1236
    invoke-virtual {v4, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v4

    .line 1240
    array-length v7, v4

    .line 1241
    if-lez v7, :cond_27

    .line 1242
    .line 1243
    aget-object v4, v4, v3

    .line 1244
    .line 1245
    goto :goto_1a

    .line 1246
    :cond_27
    move-object v4, v5

    .line 1247
    :goto_1a
    :try_start_c
    const-string v7, "storage"

    .line 1248
    .line 1249
    invoke-virtual {v14, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1250
    .line 1251
    .line 1252
    move-result-object v7

    .line 1253
    check-cast v7, Landroid/os/storage/StorageManager;

    .line 1254
    .line 1255
    const-string v8, "android.os.storage.StorageVolume"

    .line 1256
    .line 1257
    invoke-static {v8}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v8

    .line 1261
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1262
    .line 1263
    .line 1264
    move-result-object v9

    .line 1265
    const-string v10, "getVolumeList"

    .line 1266
    .line 1267
    invoke-virtual {v9, v10, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 1268
    .line 1269
    .line 1270
    move-result-object v9

    .line 1271
    const-string v10, "getUuid"

    .line 1272
    .line 1273
    invoke-virtual {v8, v10, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 1274
    .line 1275
    .line 1276
    move-result-object v10

    .line 1277
    const-string v12, "isPrimary"

    .line 1278
    .line 1279
    invoke-virtual {v8, v12, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 1280
    .line 1281
    .line 1282
    move-result-object v12

    .line 1283
    invoke-virtual {v9, v7, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v7

    .line 1287
    if-nez v7, :cond_28

    .line 1288
    .line 1289
    goto :goto_1c

    .line 1290
    :cond_28
    invoke-static {v7}, Ljava/lang/reflect/Array;->getLength(Ljava/lang/Object;)I

    .line 1291
    .line 1292
    .line 1293
    move-result v9

    .line 1294
    move v14, v3

    .line 1295
    :goto_1b
    if-ge v14, v9, :cond_2b

    .line 1296
    .line 1297
    invoke-static {v7, v14}, Ljava/lang/reflect/Array;->get(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 1298
    .line 1299
    .line 1300
    move-result-object v15

    .line 1301
    invoke-virtual {v10, v15, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v17

    .line 1305
    move-object/from16 v2, v17

    .line 1306
    .line 1307
    check-cast v2, Ljava/lang/String;

    .line 1308
    .line 1309
    invoke-virtual {v12, v15, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1310
    .line 1311
    .line 1312
    move-result-object v17

    .line 1313
    check-cast v17, Ljava/lang/Boolean;

    .line 1314
    .line 1315
    if-eqz v17, :cond_29

    .line 1316
    .line 1317
    const-string v5, "primary"

    .line 1318
    .line 1319
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1320
    .line 1321
    .line 1322
    move-result v5

    .line 1323
    if-eqz v5, :cond_29

    .line 1324
    .line 1325
    invoke-static {v15, v8}, Ld4/a;->s(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/String;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v5

    .line 1329
    goto :goto_1c

    .line 1330
    :cond_29
    if-eqz v2, :cond_2a

    .line 1331
    .line 1332
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1333
    .line 1334
    .line 1335
    move-result v2

    .line 1336
    if-eqz v2, :cond_2a

    .line 1337
    .line 1338
    invoke-static {v15, v8}, Ld4/a;->s(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/String;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v5
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_5

    .line 1342
    goto :goto_1c

    .line 1343
    :cond_2a
    add-int/lit8 v14, v14, 0x1

    .line 1344
    .line 1345
    const/4 v2, 0x2

    .line 1346
    const/4 v5, 0x0

    .line 1347
    goto :goto_1b

    .line 1348
    :catch_5
    :cond_2b
    const/4 v5, 0x0

    .line 1349
    :goto_1c
    if-nez v5, :cond_2c

    .line 1350
    .line 1351
    sget-object v5, Ljava/io/File;->separator:Ljava/lang/String;

    .line 1352
    .line 1353
    goto :goto_1e

    .line 1354
    :cond_2c
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 1355
    .line 1356
    invoke-virtual {v5, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1357
    .line 1358
    .line 1359
    move-result v4

    .line 1360
    if-eqz v4, :cond_2d

    .line 1361
    .line 1362
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 1363
    .line 1364
    .line 1365
    move-result v4

    .line 1366
    add-int/lit8 v4, v4, -0x1

    .line 1367
    .line 1368
    invoke-virtual {v5, v3, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1369
    .line 1370
    .line 1371
    move-result-object v4

    .line 1372
    move-object v5, v4

    .line 1373
    :cond_2d
    invoke-static {v0}, Landroid/provider/DocumentsContract;->getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 1374
    .line 1375
    .line 1376
    move-result-object v0

    .line 1377
    invoke-virtual {v0, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 1378
    .line 1379
    .line 1380
    move-result-object v0

    .line 1381
    array-length v4, v0

    .line 1382
    const/4 v6, 0x2

    .line 1383
    if-lt v4, v6, :cond_2e

    .line 1384
    .line 1385
    aget-object v0, v0, v16

    .line 1386
    .line 1387
    if-eqz v0, :cond_2e

    .line 1388
    .line 1389
    goto :goto_1d

    .line 1390
    :cond_2e
    move-object v0, v2

    .line 1391
    :goto_1d
    invoke-virtual {v0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1392
    .line 1393
    .line 1394
    move-result v4

    .line 1395
    if-eqz v4, :cond_2f

    .line 1396
    .line 1397
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1398
    .line 1399
    .line 1400
    move-result v4

    .line 1401
    add-int/lit8 v4, v4, -0x1

    .line 1402
    .line 1403
    invoke-virtual {v0, v3, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1404
    .line 1405
    .line 1406
    move-result-object v0

    .line 1407
    :cond_2f
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1408
    .line 1409
    .line 1410
    move-result v3

    .line 1411
    if-lez v3, :cond_31

    .line 1412
    .line 1413
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1414
    .line 1415
    .line 1416
    move-result v3

    .line 1417
    if-eqz v3, :cond_30

    .line 1418
    .line 1419
    invoke-static {v5, v0}, Lq/a;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1420
    .line 1421
    .line 1422
    move-result-object v5

    .line 1423
    goto :goto_1e

    .line 1424
    :cond_30
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1425
    .line 1426
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1427
    .line 1428
    .line 1429
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1430
    .line 1431
    .line 1432
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1433
    .line 1434
    .line 1435
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1436
    .line 1437
    .line 1438
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1439
    .line 1440
    .line 1441
    move-result-object v5

    .line 1442
    :cond_31
    :goto_1e
    if-eqz v5, :cond_32

    .line 1443
    .line 1444
    invoke-virtual {v13, v5}, LM2/c;->d(Ljava/io/Serializable;)V

    .line 1445
    .line 1446
    .line 1447
    goto/16 :goto_21

    .line 1448
    .line 1449
    :cond_32
    const-string v0, "Failed to retrieve directory path."

    .line 1450
    .line 1451
    invoke-virtual {v13, v11, v0}, LM2/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 1452
    .line 1453
    .line 1454
    goto/16 :goto_21

    .line 1455
    .line 1456
    :cond_33
    iget-boolean v2, v13, LM2/c;->n:Z

    .line 1457
    .line 1458
    invoke-static {v14, v0, v2}, Ld4/a;->E(Landroid/content/Context;Landroid/net/Uri;Z)LM2/a;

    .line 1459
    .line 1460
    .line 1461
    move-result-object v0

    .line 1462
    if-eqz v0, :cond_34

    .line 1463
    .line 1464
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1465
    .line 1466
    .line 1467
    :cond_34
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1468
    .line 1469
    .line 1470
    move-result v0

    .line 1471
    if-nez v0, :cond_35

    .line 1472
    .line 1473
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1474
    .line 1475
    const-string v2, "File path:"

    .line 1476
    .line 1477
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1478
    .line 1479
    .line 1480
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1481
    .line 1482
    .line 1483
    move-result-object v2

    .line 1484
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1485
    .line 1486
    .line 1487
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v0

    .line 1491
    invoke-static {v12, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 1492
    .line 1493
    .line 1494
    invoke-virtual {v13, v4}, LM2/c;->d(Ljava/io/Serializable;)V

    .line 1495
    .line 1496
    .line 1497
    goto/16 :goto_21

    .line 1498
    .line 1499
    :cond_35
    const-string v0, "Failed to retrieve path."

    .line 1500
    .line 1501
    invoke-virtual {v13, v11, v0}, LM2/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 1502
    .line 1503
    .line 1504
    goto/16 :goto_21

    .line 1505
    .line 1506
    :cond_36
    invoke-virtual {v15}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 1507
    .line 1508
    .line 1509
    move-result-object v2

    .line 1510
    if-eqz v2, :cond_3b

    .line 1511
    .line 1512
    invoke-virtual {v15}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 1513
    .line 1514
    .line 1515
    move-result-object v0

    .line 1516
    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 1517
    .line 1518
    .line 1519
    move-result-object v2

    .line 1520
    invoke-interface {v2, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1521
    .line 1522
    .line 1523
    move-result v2

    .line 1524
    if-eqz v2, :cond_3a

    .line 1525
    .line 1526
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1527
    .line 1528
    const/16 v5, 0x21

    .line 1529
    .line 1530
    if-lt v2, v5, :cond_37

    .line 1531
    .line 1532
    invoke-static {v0}, LA2/b;->n(Landroid/os/Bundle;)Ljava/util/ArrayList;

    .line 1533
    .line 1534
    .line 1535
    move-result-object v0

    .line 1536
    goto :goto_1f

    .line 1537
    :cond_37
    invoke-virtual {v0, v7}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 1538
    .line 1539
    .line 1540
    move-result-object v0

    .line 1541
    :goto_1f
    if-eqz v0, :cond_39

    .line 1542
    .line 1543
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1544
    .line 1545
    .line 1546
    move-result-object v0

    .line 1547
    :goto_20
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1548
    .line 1549
    .line 1550
    move-result v2

    .line 1551
    if-eqz v2, :cond_39

    .line 1552
    .line 1553
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1554
    .line 1555
    .line 1556
    move-result-object v2

    .line 1557
    check-cast v2, Landroid/os/Parcelable;

    .line 1558
    .line 1559
    instance-of v5, v2, Landroid/net/Uri;

    .line 1560
    .line 1561
    if-eqz v5, :cond_38

    .line 1562
    .line 1563
    check-cast v2, Landroid/net/Uri;

    .line 1564
    .line 1565
    iget-boolean v5, v13, LM2/c;->n:Z

    .line 1566
    .line 1567
    invoke-static {v14, v2, v5}, Ld4/a;->E(Landroid/content/Context;Landroid/net/Uri;Z)LM2/a;

    .line 1568
    .line 1569
    .line 1570
    move-result-object v5

    .line 1571
    if-eqz v5, :cond_38

    .line 1572
    .line 1573
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1574
    .line 1575
    .line 1576
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1577
    .line 1578
    invoke-direct {v5, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1579
    .line 1580
    .line 1581
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1582
    .line 1583
    .line 1584
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1585
    .line 1586
    .line 1587
    invoke-virtual {v2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 1588
    .line 1589
    .line 1590
    move-result-object v2

    .line 1591
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1592
    .line 1593
    .line 1594
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1595
    .line 1596
    .line 1597
    move-result-object v2

    .line 1598
    invoke-static {v12, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 1599
    .line 1600
    .line 1601
    :cond_38
    add-int/lit8 v3, v3, 0x1

    .line 1602
    .line 1603
    goto :goto_20

    .line 1604
    :cond_39
    invoke-virtual {v13, v4}, LM2/c;->d(Ljava/io/Serializable;)V

    .line 1605
    .line 1606
    .line 1607
    goto :goto_21

    .line 1608
    :cond_3a
    const-string v0, "Failed to retrieve path from bundle."

    .line 1609
    .line 1610
    invoke-virtual {v13, v11, v0}, LM2/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 1611
    .line 1612
    .line 1613
    goto :goto_21

    .line 1614
    :cond_3b
    invoke-virtual {v13, v6, v0}, LM2/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 1615
    .line 1616
    .line 1617
    goto :goto_21

    .line 1618
    :cond_3c
    invoke-virtual {v13, v6, v0}, LM2/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 1619
    .line 1620
    .line 1621
    :goto_21
    return-void

    .line 1622
    :pswitch_e
    iget-object v0, v1, LB/a;->l:Ljava/lang/Object;

    .line 1623
    .line 1624
    check-cast v0, LB/h;

    .line 1625
    .line 1626
    iget-object v2, v1, LB/a;->m:Ljava/lang/Object;

    .line 1627
    .line 1628
    invoke-virtual {v0, v2}, LB/h;->accept(Ljava/lang/Object;)V

    .line 1629
    .line 1630
    .line 1631
    return-void

    .line 1632
    :pswitch_f
    iget-object v0, v1, LB/a;->l:Ljava/lang/Object;

    .line 1633
    .line 1634
    check-cast v0, Lu1/n;

    .line 1635
    .line 1636
    iget-object v2, v1, LB/a;->m:Ljava/lang/Object;

    .line 1637
    .line 1638
    check-cast v2, Landroid/graphics/Typeface;

    .line 1639
    .line 1640
    iget-object v0, v0, Lu1/n;->a:Ljava/lang/Object;

    .line 1641
    .line 1642
    check-cast v0, LT0/g;

    .line 1643
    .line 1644
    if-eqz v0, :cond_3d

    .line 1645
    .line 1646
    invoke-virtual {v0, v2}, LT0/g;->d(Landroid/graphics/Typeface;)V

    .line 1647
    .line 1648
    .line 1649
    :cond_3d
    return-void

    .line 1650
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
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

    :pswitch_data_1
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
