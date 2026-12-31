.class public LJ1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;
.implements Le3/a;


# instance fields
.field public final k:LM1/a;

.field public final l:LL1/f;

.field public final m:LL1/g;

.field public n:Lcom/baseflow/geolocator/GeolocatorLocationService;

.field public o:Lk/W0;

.field public p:Lk/W0;

.field public final q:LJ1/c;

.field public r:LC1/i;

.field public s:Le3/b;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LJ1/c;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LJ1/c;-><init>(LJ1/d;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LJ1/d;->q:LJ1/c;

    .line 10
    .line 11
    const-class v0, LM1/a;

    .line 12
    .line 13
    monitor-enter v0

    .line 14
    :try_start_0
    sget-object v1, LM1/a;->n:LM1/a;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    new-instance v1, LM1/a;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    sput-object v1, LM1/a;->n:LM1/a;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    goto :goto_5

    .line 28
    :cond_0
    :goto_0
    sget-object v1, LM1/a;->n:LM1/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    monitor-exit v0

    .line 31
    iput-object v1, p0, LJ1/d;->k:LM1/a;

    .line 32
    .line 33
    const-class v1, LL1/f;

    .line 34
    .line 35
    monitor-enter v1

    .line 36
    :try_start_1
    sget-object v0, LL1/f;->l:LL1/f;

    .line 37
    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    new-instance v0, LL1/f;

    .line 41
    .line 42
    invoke-direct {v0}, LL1/f;-><init>()V

    .line 43
    .line 44
    .line 45
    sput-object v0, LL1/f;->l:LL1/f;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catchall_1
    move-exception v0

    .line 49
    goto :goto_4

    .line 50
    :cond_1
    :goto_1
    sget-object v0, LL1/f;->l:LL1/f;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 51
    .line 52
    monitor-exit v1

    .line 53
    iput-object v0, p0, LJ1/d;->l:LL1/f;

    .line 54
    .line 55
    const-class v0, LL1/g;

    .line 56
    .line 57
    monitor-enter v0

    .line 58
    :try_start_2
    sget-object v1, LL1/g;->k:LL1/g;

    .line 59
    .line 60
    if-nez v1, :cond_2

    .line 61
    .line 62
    new-instance v1, LL1/g;

    .line 63
    .line 64
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 65
    .line 66
    .line 67
    sput-object v1, LL1/g;->k:LL1/g;

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :catchall_2
    move-exception v1

    .line 71
    goto :goto_3

    .line 72
    :cond_2
    :goto_2
    sget-object v1, LL1/g;->k:LL1/g;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 73
    .line 74
    monitor-exit v0

    .line 75
    iput-object v1, p0, LJ1/d;->m:LL1/g;

    .line 76
    .line 77
    return-void

    .line 78
    :goto_3
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 79
    throw v1

    .line 80
    :goto_4
    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 81
    throw v0

    .line 82
    :goto_5
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 83
    throw v1
.end method


# virtual methods
.method public final onAttachedToActivity(Le3/b;)V
    .locals 2

    .line 1
    iput-object p1, p0, LJ1/d;->s:Le3/b;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LJ1/d;->l:LL1/f;

    .line 6
    .line 7
    move-object v1, p1

    .line 8
    check-cast v1, Lk/W0;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lk/W0;->a(Lh3/r;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LJ1/d;->s:Le3/b;

    .line 14
    .line 15
    iget-object v1, p0, LJ1/d;->k:LM1/a;

    .line 16
    .line 17
    check-cast v0, Lk/W0;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lk/W0;->b(Lh3/s;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LJ1/d;->o:Lk/W0;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    move-object v1, p1

    .line 27
    check-cast v1, Lk/W0;

    .line 28
    .line 29
    iget-object v1, v1, Lk/W0;->k:Landroid/content/Context;

    .line 30
    .line 31
    check-cast v1, Landroid/app/Activity;

    .line 32
    .line 33
    iput-object v1, v0, Lk/W0;->p:Ljava/lang/Object;

    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, LJ1/d;->p:Lk/W0;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    check-cast p1, Lk/W0;

    .line 40
    .line 41
    iget-object p1, p1, Lk/W0;->k:Landroid/content/Context;

    .line 42
    .line 43
    check-cast p1, Landroid/app/Activity;

    .line 44
    .line 45
    if-nez p1, :cond_2

    .line 46
    .line 47
    iget-object v1, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v1, LL1/h;

    .line 50
    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    iget-object v1, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v1, LC1/i;

    .line 56
    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-virtual {v0}, Lk/W0;->o()V

    .line 60
    .line 61
    .line 62
    :cond_2
    iput-object p1, v0, Lk/W0;->n:Ljava/lang/Object;

    .line 63
    .line 64
    :cond_3
    iget-object p1, p0, LJ1/d;->n:Lcom/baseflow/geolocator/GeolocatorLocationService;

    .line 65
    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    iget-object v0, p0, LJ1/d;->s:Le3/b;

    .line 69
    .line 70
    check-cast v0, Lk/W0;

    .line 71
    .line 72
    iget-object v0, v0, Lk/W0;->k:Landroid/content/Context;

    .line 73
    .line 74
    check-cast v0, Landroid/app/Activity;

    .line 75
    .line 76
    iput-object v0, p1, Lcom/baseflow/geolocator/GeolocatorLocationService;->o:Landroid/app/Activity;

    .line 77
    .line 78
    :cond_4
    return-void
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 7

    .line 1
    new-instance v0, Lk/W0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ1/d;->k:LM1/a;

    .line 7
    .line 8
    iput-object v1, v0, Lk/W0;->l:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v2, p0, LJ1/d;->l:LL1/f;

    .line 11
    .line 12
    iput-object v2, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v3, p0, LJ1/d;->m:LL1/g;

    .line 15
    .line 16
    iput-object v3, v0, Lk/W0;->n:Ljava/lang/Object;

    .line 17
    .line 18
    new-instance v3, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v3, v0, Lk/W0;->o:Ljava/lang/Object;

    .line 24
    .line 25
    iput-object v0, p0, LJ1/d;->o:Lk/W0;

    .line 26
    .line 27
    iget-object v3, p1, Ld3/a;->a:Landroid/content/Context;

    .line 28
    .line 29
    iget-object p1, p1, Ld3/a;->b:Lh3/f;

    .line 30
    .line 31
    iget-object v4, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v4, Lh3/p;

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    const-string v4, "Setting a method call handler before the last was disposed."

    .line 39
    .line 40
    const-string v6, "MethodCallHandlerImpl"

    .line 41
    .line 42
    invoke-static {v6, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    iget-object v4, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v4, Lh3/p;

    .line 48
    .line 49
    if-nez v4, :cond_0

    .line 50
    .line 51
    const-string v4, "Tried to stop listening when no MethodChannel had been initialized."

    .line 52
    .line 53
    invoke-static {v6, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-virtual {v4, v5}, Lh3/p;->b(Lh3/n;)V

    .line 58
    .line 59
    .line 60
    iput-object v5, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 61
    .line 62
    :cond_1
    :goto_0
    new-instance v4, Lh3/p;

    .line 63
    .line 64
    const-string v6, "flutter.baseflow.com/geolocator_android"

    .line 65
    .line 66
    invoke-direct {v4, p1, v6}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iput-object v4, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 70
    .line 71
    invoke-virtual {v4, v0}, Lh3/p;->b(Lh3/n;)V

    .line 72
    .line 73
    .line 74
    iput-object v3, v0, Lk/W0;->k:Landroid/content/Context;

    .line 75
    .line 76
    new-instance v0, Lk/W0;

    .line 77
    .line 78
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object v1, v0, Lk/W0;->l:Ljava/lang/Object;

    .line 82
    .line 83
    iput-object v2, v0, Lk/W0;->p:Ljava/lang/Object;

    .line 84
    .line 85
    iput-object v0, p0, LJ1/d;->p:Lk/W0;

    .line 86
    .line 87
    iget-object v1, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v1, LC1/i;

    .line 90
    .line 91
    const-string v2, "Setting a event call handler before the last was disposed."

    .line 92
    .line 93
    if-eqz v1, :cond_2

    .line 94
    .line 95
    const-string v1, "FlutterGeolocator"

    .line 96
    .line 97
    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, Lk/W0;->o()V

    .line 101
    .line 102
    .line 103
    :cond_2
    new-instance v1, LC1/i;

    .line 104
    .line 105
    const-string v4, "flutter.baseflow.com/geolocator_updates_android"

    .line 106
    .line 107
    invoke-direct {v1, p1, v4}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iput-object v1, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 111
    .line 112
    invoke-virtual {v1, v0}, LC1/i;->b0(Lh3/h;)V

    .line 113
    .line 114
    .line 115
    iput-object v3, v0, Lk/W0;->k:Landroid/content/Context;

    .line 116
    .line 117
    new-instance v0, LC1/i;

    .line 118
    .line 119
    const/4 v1, 0x1

    .line 120
    const/4 v4, 0x0

    .line 121
    invoke-direct {v0, v1, v4}, LC1/i;-><init>(IZ)V

    .line 122
    .line 123
    .line 124
    iput-object v0, p0, LJ1/d;->r:LC1/i;

    .line 125
    .line 126
    iput-object v3, v0, LC1/i;->m:Ljava/lang/Object;

    .line 127
    .line 128
    iget-object v1, v0, LC1/i;->l:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v1, LC1/i;

    .line 131
    .line 132
    if-eqz v1, :cond_5

    .line 133
    .line 134
    const-string v1, "LocationServiceHandler"

    .line 135
    .line 136
    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 137
    .line 138
    .line 139
    iget-object v1, v0, LC1/i;->l:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v1, LC1/i;

    .line 142
    .line 143
    if-nez v1, :cond_3

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_3
    iget-object v1, v0, LC1/i;->m:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v1, Landroid/content/Context;

    .line 149
    .line 150
    if-eqz v1, :cond_4

    .line 151
    .line 152
    iget-object v2, v0, LC1/i;->n:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v2, LL1/k;

    .line 155
    .line 156
    if-eqz v2, :cond_4

    .line 157
    .line 158
    invoke-virtual {v1, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 159
    .line 160
    .line 161
    :cond_4
    iget-object v1, v0, LC1/i;->l:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v1, LC1/i;

    .line 164
    .line 165
    invoke-virtual {v1, v5}, LC1/i;->b0(Lh3/h;)V

    .line 166
    .line 167
    .line 168
    iput-object v5, v0, LC1/i;->l:Ljava/lang/Object;

    .line 169
    .line 170
    :cond_5
    :goto_1
    new-instance v1, LC1/i;

    .line 171
    .line 172
    const-string v2, "flutter.baseflow.com/geolocator_service_updates_android"

    .line 173
    .line 174
    invoke-direct {v1, p1, v2}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    iput-object v1, v0, LC1/i;->l:Ljava/lang/Object;

    .line 178
    .line 179
    invoke-virtual {v1, v0}, LC1/i;->b0(Lh3/h;)V

    .line 180
    .line 181
    .line 182
    iput-object v3, v0, LC1/i;->m:Ljava/lang/Object;

    .line 183
    .line 184
    new-instance p1, Landroid/content/Intent;

    .line 185
    .line 186
    const-class v0, Lcom/baseflow/geolocator/GeolocatorLocationService;

    .line 187
    .line 188
    invoke-direct {p1, v3, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 189
    .line 190
    .line 191
    iget-object v0, p0, LJ1/d;->q:LJ1/c;

    .line 192
    .line 193
    const/4 v1, 0x1

    .line 194
    invoke-virtual {v3, p1, v0, v1}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 195
    .line 196
    .line 197
    return-void
.end method

.method public final onDetachedFromActivity()V
    .locals 3

    .line 1
    iget-object v0, p0, LJ1/d;->s:Le3/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, LJ1/d;->l:LL1/f;

    .line 6
    .line 7
    check-cast v0, Lk/W0;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lk/W0;->m(Lh3/r;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LJ1/d;->s:Le3/b;

    .line 13
    .line 14
    check-cast v0, Lk/W0;

    .line 15
    .line 16
    iget-object v0, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Ljava/util/HashSet;

    .line 19
    .line 20
    iget-object v1, p0, LJ1/d;->k:LM1/a;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, LJ1/d;->o:Lk/W0;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iput-object v1, v0, Lk/W0;->p:Ljava/lang/Object;

    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, LJ1/d;->p:Lk/W0;

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    iget-object v2, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v2, LL1/h;

    .line 39
    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    iget-object v2, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v2, LC1/i;

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0}, Lk/W0;->o()V

    .line 49
    .line 50
    .line 51
    :cond_2
    iput-object v1, v0, Lk/W0;->n:Ljava/lang/Object;

    .line 52
    .line 53
    :cond_3
    iget-object v0, p0, LJ1/d;->n:Lcom/baseflow/geolocator/GeolocatorLocationService;

    .line 54
    .line 55
    if-eqz v0, :cond_4

    .line 56
    .line 57
    iput-object v1, v0, Lcom/baseflow/geolocator/GeolocatorLocationService;->o:Landroid/app/Activity;

    .line 58
    .line 59
    :cond_4
    iget-object v0, p0, LJ1/d;->s:Le3/b;

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    iput-object v1, p0, LJ1/d;->s:Le3/b;

    .line 64
    .line 65
    :cond_5
    return-void
.end method

.method public final onDetachedFromActivityForConfigChanges()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ1/d;->onDetachedFromActivity()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 3

    .line 1
    iget-object p1, p1, Ld3/a;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v0, p0, LJ1/d;->n:Lcom/baseflow/geolocator/GeolocatorLocationService;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v1, v0, Lcom/baseflow/geolocator/GeolocatorLocationService;->m:I

    .line 8
    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    iput v1, v0, Lcom/baseflow/geolocator/GeolocatorLocationService;->m:I

    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v2, "Flutter engine disconnected. Connected engine count "

    .line 16
    .line 17
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget v0, v0, Lcom/baseflow/geolocator/GeolocatorLocationService;->m:I

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "FlutterGeolocator"

    .line 30
    .line 31
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, LJ1/d;->q:LJ1/c;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LJ1/d;->o:Lk/W0;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    iget-object v1, p1, Lk/W0;->q:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Lh3/p;

    .line 47
    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    const-string p1, "MethodCallHandlerImpl"

    .line 51
    .line 52
    const-string v1, "Tried to stop listening when no MethodChannel had been initialized."

    .line 53
    .line 54
    invoke-static {p1, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-virtual {v1, v0}, Lh3/p;->b(Lh3/n;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p1, Lk/W0;->q:Ljava/lang/Object;

    .line 62
    .line 63
    :goto_0
    iget-object p1, p0, LJ1/d;->o:Lk/W0;

    .line 64
    .line 65
    iput-object v0, p1, Lk/W0;->p:Ljava/lang/Object;

    .line 66
    .line 67
    iput-object v0, p0, LJ1/d;->o:Lk/W0;

    .line 68
    .line 69
    :cond_2
    iget-object p1, p0, LJ1/d;->p:Lk/W0;

    .line 70
    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    invoke-virtual {p1}, Lk/W0;->o()V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, LJ1/d;->p:Lk/W0;

    .line 77
    .line 78
    iput-object v0, p1, Lk/W0;->o:Ljava/lang/Object;

    .line 79
    .line 80
    iput-object v0, p0, LJ1/d;->p:Lk/W0;

    .line 81
    .line 82
    :cond_3
    iget-object p1, p0, LJ1/d;->r:LC1/i;

    .line 83
    .line 84
    if-eqz p1, :cond_5

    .line 85
    .line 86
    iput-object v0, p1, LC1/i;->m:Ljava/lang/Object;

    .line 87
    .line 88
    iget-object v1, p1, LC1/i;->l:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v1, LC1/i;

    .line 91
    .line 92
    if-nez v1, :cond_4

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    iget-object v1, p1, LC1/i;->l:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v1, LC1/i;

    .line 98
    .line 99
    invoke-virtual {v1, v0}, LC1/i;->b0(Lh3/h;)V

    .line 100
    .line 101
    .line 102
    iput-object v0, p1, LC1/i;->l:Ljava/lang/Object;

    .line 103
    .line 104
    :goto_1
    iput-object v0, p0, LJ1/d;->r:LC1/i;

    .line 105
    .line 106
    :cond_5
    iget-object p1, p0, LJ1/d;->n:Lcom/baseflow/geolocator/GeolocatorLocationService;

    .line 107
    .line 108
    if-eqz p1, :cond_6

    .line 109
    .line 110
    iput-object v0, p1, Lcom/baseflow/geolocator/GeolocatorLocationService;->o:Landroid/app/Activity;

    .line 111
    .line 112
    :cond_6
    return-void
.end method

.method public final onReattachedToActivityForConfigChanges(Le3/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ1/d;->onAttachedToActivity(Le3/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
