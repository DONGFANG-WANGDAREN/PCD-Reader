.class public final synthetic Lb0/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;ZLb0/E;Lc0/m;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lb0/w;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/w;->m:Ljava/lang/Object;

    iput-boolean p2, p0, Lb0/w;->l:Z

    iput-object p3, p0, Lb0/w;->n:Ljava/lang/Object;

    iput-object p4, p0, Lb0/w;->o:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lu3/N;Landroid/webkit/WebView;Ljava/lang/String;Z)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lb0/w;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/w;->m:Ljava/lang/Object;

    iput-object p2, p0, Lb0/w;->n:Ljava/lang/Object;

    iput-object p3, p0, Lb0/w;->o:Ljava/lang/Object;

    iput-boolean p4, p0, Lb0/w;->l:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lb0/w;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lb0/w;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lu3/N;

    .line 9
    .line 10
    iget-object v1, p0, Lb0/w;->n:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroid/webkit/WebView;

    .line 13
    .line 14
    iget-object v2, p0, Lb0/w;->o:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Ljava/lang/String;

    .line 17
    .line 18
    iget-boolean v3, p0, Lb0/w;->l:Z

    .line 19
    .line 20
    iget-object v4, v0, Lu3/N;->a:Lu3/i;

    .line 21
    .line 22
    new-instance v5, LL2/j0;

    .line 23
    .line 24
    const/4 v6, 0x6

    .line 25
    invoke-direct {v5, v6}, LL2/j0;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    const-string v6, "webViewArg"

    .line 32
    .line 33
    invoke-static {v1, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v6, "urlArg"

    .line 37
    .line 38
    invoke-static {v2, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v4, v4, Lu3/i;->a:LQ2/b;

    .line 42
    .line 43
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    iget-object v6, v4, LQ2/b;->m:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v6, Lu3/c;

    .line 49
    .line 50
    invoke-virtual {v6, v0}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-nez v6, :cond_0

    .line 55
    .line 56
    const-string v0, "missing-instance-error"

    .line 57
    .line 58
    const-string v1, "Callback to `WebViewClient.doUpdateVisitedHistory` failed because native instance was not in the instance manager."

    .line 59
    .line 60
    const-string v2, ""

    .line 61
    .line 62
    invoke-static {v0, v1, v2}, Lq/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object v6, v4, LQ2/b;->l:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v6, Lh3/f;

    .line 69
    .line 70
    invoke-virtual {v4}, LQ2/b;->b()Lh3/l;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    const-string v7, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory"

    .line 75
    .line 76
    new-instance v8, LB2/b;

    .line 77
    .line 78
    const/4 v9, 0x0

    .line 79
    invoke-direct {v8, v6, v7, v4, v9}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 80
    .line 81
    .line 82
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    new-instance v1, Lu3/E;

    .line 95
    .line 96
    const/16 v2, 0x8

    .line 97
    .line 98
    invoke-direct {v1, v2, v5}, Lu3/E;-><init>(ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v8, v0, v1}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 102
    .line 103
    .line 104
    :goto_0
    return-void

    .line 105
    :pswitch_0
    iget-object v0, p0, Lb0/w;->m:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v0, Landroid/content/Context;

    .line 108
    .line 109
    iget-boolean v1, p0, Lb0/w;->l:Z

    .line 110
    .line 111
    iget-object v2, p0, Lb0/w;->n:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v2, Lb0/E;

    .line 114
    .line 115
    iget-object v3, p0, Lb0/w;->o:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v3, Lc0/m;

    .line 118
    .line 119
    const-string v4, "media_metrics"

    .line 120
    .line 121
    invoke-virtual {v0, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-static {v4}, Lc0/j;->e(Ljava/lang/Object;)Landroid/media/metrics/MediaMetricsManager;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    if-nez v4, :cond_1

    .line 130
    .line 131
    const/4 v0, 0x0

    .line 132
    goto :goto_1

    .line 133
    :cond_1
    new-instance v5, Lc0/l;

    .line 134
    .line 135
    invoke-static {v4}, Lc0/j;->g(Landroid/media/metrics/MediaMetricsManager;)Landroid/media/metrics/PlaybackSession;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    invoke-direct {v5, v0, v4}, Lc0/l;-><init>(Landroid/content/Context;Landroid/media/metrics/PlaybackSession;)V

    .line 140
    .line 141
    .line 142
    move-object v0, v5

    .line 143
    :goto_1
    if-nez v0, :cond_2

    .line 144
    .line 145
    const-string v0, "ExoPlayerImpl"

    .line 146
    .line 147
    const-string v1, "MediaMetricsService unavailable."

    .line 148
    .line 149
    invoke-static {v0, v1}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_2
    if-eqz v1, :cond_3

    .line 154
    .line 155
    iget-object v1, v2, Lb0/E;->t:Lc0/f;

    .line 156
    .line 157
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    iget-object v1, v1, Lc0/f;->f:LX/n;

    .line 161
    .line 162
    invoke-virtual {v1, v0}, LX/n;->a(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :cond_3
    iget-object v0, v0, Lc0/l;->d:Landroid/media/metrics/PlaybackSession;

    .line 166
    .line 167
    invoke-static {v0}, Lc0/i;->a(Landroid/media/metrics/PlaybackSession;)Landroid/media/metrics/LogSessionId;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    monitor-enter v3

    .line 172
    :try_start_0
    iget-object v1, v3, Lc0/m;->b:La3/b;

    .line 173
    .line 174
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    iget-object v2, v1, La3/b;->l:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast v2, Landroid/media/metrics/LogSessionId;

    .line 180
    .line 181
    invoke-static {}, Lc0/j;->d()Landroid/media/metrics/LogSessionId;

    .line 182
    .line 183
    .line 184
    invoke-static {v2}, Lc0/j;->x(Landroid/media/metrics/LogSessionId;)Z

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    invoke-static {v2}, La/a;->u(Z)V

    .line 189
    .line 190
    .line 191
    iput-object v0, v1, La3/b;->l:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 192
    .line 193
    monitor-exit v3

    .line 194
    :goto_2
    return-void

    .line 195
    :catchall_0
    move-exception v0

    .line 196
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 197
    throw v0

    .line 198
    nop

    .line 199
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
