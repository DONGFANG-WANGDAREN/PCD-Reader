.class public final synthetic LL2/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LL2/b0;->k:I

    iput-object p2, p0, LL2/b0;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lb0/L;I)V
    .locals 0

    .line 2
    const/16 p2, 0xa

    iput p2, p0, LL2/b0;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/b0;->l:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lb0/L;Lb0/i0;)V
    .locals 0

    .line 3
    const/16 p1, 0xb

    iput p1, p0, LL2/b0;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LL2/b0;->l:Ljava/lang/Object;

    return-void
.end method

.method private final a()V
    .locals 9

    .line 1
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LX/p;

    .line 4
    .line 5
    iget-object v1, v0, LX/p;->a:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lv0/f;

    .line 12
    .line 13
    if-eqz v1, :cond_7

    .line 14
    .line 15
    iget-object v0, v0, LX/p;->c:LX/q;

    .line 16
    .line 17
    invoke-virtual {v0}, LX/q;->b()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v2, v1, Lv0/f;->a:Lv0/g;

    .line 22
    .line 23
    monitor-enter v2

    .line 24
    :try_start_0
    iget v1, v2, Lv0/g;->n:I

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    iget-boolean v3, v2, Lv0/g;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    monitor-exit v2

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto/16 :goto_3

    .line 36
    .line 37
    :cond_0
    if-ne v1, v0, :cond_1

    .line 38
    .line 39
    :try_start_1
    iget-object v1, v2, Lv0/g;->o:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    monitor-exit v2

    .line 44
    return-void

    .line 45
    :cond_1
    :try_start_2
    iput v0, v2, Lv0/g;->n:I

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    if-eq v0, v1, :cond_6

    .line 49
    .line 50
    if-eqz v0, :cond_6

    .line 51
    .line 52
    const/16 v1, 0x8

    .line 53
    .line 54
    if-ne v0, v1, :cond_2

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    iget-object v1, v2, Lv0/g;->o:Ljava/lang/String;

    .line 58
    .line 59
    if-nez v1, :cond_4

    .line 60
    .line 61
    iget-object v1, v2, Lv0/g;->a:Landroid/content/Context;

    .line 62
    .line 63
    sget-object v3, LX/G;->a:Ljava/lang/String;

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    const-string v3, "phone"

    .line 68
    .line 69
    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Landroid/telephony/TelephonyManager;

    .line 74
    .line 75
    if-eqz v1, :cond_3

    .line 76
    .line 77
    invoke-virtual {v1}, Landroid/telephony/TelephonyManager;->getNetworkCountryIso()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-nez v3, :cond_3

    .line 86
    .line 87
    invoke-static {v1}, Lk2/a;->S(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    goto :goto_0

    .line 92
    :cond_3
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-static {v1}, Lk2/a;->S(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    :goto_0
    iput-object v1, v2, Lv0/g;->o:Ljava/lang/String;

    .line 105
    .line 106
    :cond_4
    invoke-virtual {v2, v0}, Lv0/g;->a(I)J

    .line 107
    .line 108
    .line 109
    move-result-wide v0

    .line 110
    iput-wide v0, v2, Lv0/g;->l:J

    .line 111
    .line 112
    iget-object v0, v2, Lv0/g;->d:LX/B;

    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 118
    .line 119
    .line 120
    move-result-wide v0

    .line 121
    iget v3, v2, Lv0/g;->g:I

    .line 122
    .line 123
    const/4 v8, 0x0

    .line 124
    if-lez v3, :cond_5

    .line 125
    .line 126
    iget-wide v3, v2, Lv0/g;->h:J

    .line 127
    .line 128
    sub-long v3, v0, v3

    .line 129
    .line 130
    long-to-int v3, v3

    .line 131
    goto :goto_1

    .line 132
    :cond_5
    move v3, v8

    .line 133
    :goto_1
    iget-wide v4, v2, Lv0/g;->i:J

    .line 134
    .line 135
    iget-wide v6, v2, Lv0/g;->l:J

    .line 136
    .line 137
    invoke-virtual/range {v2 .. v7}, Lv0/g;->b(IJJ)V

    .line 138
    .line 139
    .line 140
    iput-wide v0, v2, Lv0/g;->h:J

    .line 141
    .line 142
    const-wide/16 v0, 0x0

    .line 143
    .line 144
    iput-wide v0, v2, Lv0/g;->i:J

    .line 145
    .line 146
    iput-wide v0, v2, Lv0/g;->k:J

    .line 147
    .line 148
    iput-wide v0, v2, Lv0/g;->j:J

    .line 149
    .line 150
    iget-object v0, v2, Lv0/g;->f:Lv0/s;

    .line 151
    .line 152
    iget-object v1, v0, Lv0/s;->a:Ljava/util/ArrayList;

    .line 153
    .line 154
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 155
    .line 156
    .line 157
    const/4 v1, -0x1

    .line 158
    iput v1, v0, Lv0/s;->c:I

    .line 159
    .line 160
    iput v8, v0, Lv0/s;->d:I

    .line 161
    .line 162
    iput v8, v0, Lv0/s;->e:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 163
    .line 164
    monitor-exit v2

    .line 165
    return-void

    .line 166
    :cond_6
    :goto_2
    monitor-exit v2

    .line 167
    return-void

    .line 168
    :goto_3
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 169
    throw v0

    .line 170
    :cond_7
    return-void
.end method

.method private final b()V
    .locals 5

    .line 1
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb0/i0;

    .line 4
    .line 5
    :try_start_0
    monitor-enter v0

    .line 6
    monitor-exit v0
    :try_end_0
    .catch Lb0/j; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    const/4 v1, 0x1

    .line 8
    :try_start_1
    iget-object v2, v0, Lb0/i0;->a:Lb0/h0;

    .line 9
    .line 10
    iget v3, v0, Lb0/i0;->c:I

    .line 11
    .line 12
    iget-object v4, v0, Lb0/i0;->d:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-interface {v2, v3, v4}, Lb0/h0;->b(ILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    .line 16
    .line 17
    :try_start_2
    invoke-virtual {v0, v1}, Lb0/i0;->a(Z)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v2

    .line 22
    invoke-virtual {v0, v1}, Lb0/i0;->a(Z)V

    .line 23
    .line 24
    .line 25
    throw v2
    :try_end_2
    .catch Lb0/j; {:try_start_2 .. :try_end_2} :catch_0

    .line 26
    :catch_0
    move-exception v0

    .line 27
    const-string v1, "ExoPlayerImplInternal"

    .line 28
    .line 29
    const-string v2, "Unexpected error delivering message on external thread."

    .line 30
    .line 31
    invoke-static {v1, v2, v0}, LX/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Ljava/lang/RuntimeException;

    .line 35
    .line 36
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    throw v1
.end method

.method private final c()V
    .locals 6

    .line 1
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lk0/f;

    .line 4
    .line 5
    iget-object v1, v0, Lk0/f;->a:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-boolean v2, v0, Lk0/f;->m:Z

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    monitor-exit v1

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-wide v2, v0, Lk0/f;->l:J

    .line 17
    .line 18
    const-wide/16 v4, 0x1

    .line 19
    .line 20
    sub-long/2addr v2, v4

    .line 21
    iput-wide v2, v0, Lk0/f;->l:J

    .line 22
    .line 23
    const-wide/16 v4, 0x0

    .line 24
    .line 25
    cmp-long v2, v2, v4

    .line 26
    .line 27
    if-lez v2, :cond_1

    .line 28
    .line 29
    monitor-exit v1

    .line 30
    return-void

    .line 31
    :cond_1
    if-gez v2, :cond_2

    .line 32
    .line 33
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/lang/IllegalStateException;-><init>()V

    .line 36
    .line 37
    .line 38
    iget-object v3, v0, Lk0/f;->a:Ljava/lang/Object;

    .line 39
    .line 40
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    :try_start_1
    iput-object v2, v0, Lk0/f;->n:Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 44
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    return-void

    .line 46
    :catchall_1
    move-exception v0

    .line 47
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 48
    :try_start_4
    throw v0

    .line 49
    :cond_2
    invoke-virtual {v0}, Lk0/f;->a()V

    .line 50
    .line 51
    .line 52
    monitor-exit v1

    .line 53
    return-void

    .line 54
    :goto_0
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 55
    throw v0
.end method


# virtual methods
.method public final run()V
    .locals 14

    .line 1
    iget v0, p0, LL2/b0;->k:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x3

    .line 5
    const/4 v3, -0x1

    .line 6
    const/4 v4, 0x7

    .line 7
    const/4 v5, 0x1

    .line 8
    const/4 v6, 0x0

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lu3/c;

    .line 15
    .line 16
    iget-boolean v1, v0, Lu3/c;->j:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    iget-object v1, v0, Lu3/c;->e:Ljava/lang/ref/ReferenceQueue;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lu3/b;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    iget-object v2, v0, Lu3/c;->f:Ljava/util/HashMap;

    .line 32
    .line 33
    instance-of v3, v2, LL3/a;

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    invoke-interface {v2, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Ljava/lang/Long;

    .line 43
    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    iget-object v2, v0, Lu3/c;->c:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    iget-object v2, v0, Lu3/c;->d:Ljava/util/HashMap;

    .line 52
    .line 53
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    iget-object v2, v0, Lu3/c;->a:Lu1/n;

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 59
    .line 60
    .line 61
    move-result-wide v6

    .line 62
    iget-object v2, v2, Lu1/n;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v2, Lu3/e;

    .line 65
    .line 66
    new-instance v3, Lu3/h;

    .line 67
    .line 68
    invoke-direct {v3, v6, v7}, Lu3/h;-><init>(J)V

    .line 69
    .line 70
    .line 71
    const-string v6, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference"

    .line 72
    .line 73
    new-instance v7, LB2/b;

    .line 74
    .line 75
    iget-object v2, v2, Lu3/e;->a:Lh3/f;

    .line 76
    .line 77
    sget-object v8, Lu3/e;->b:Lw3/f;

    .line 78
    .line 79
    invoke-virtual {v8}, Lw3/f;->getValue()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    check-cast v8, Lh3/l;

    .line 84
    .line 85
    invoke-direct {v7, v2, v6, v8, v5}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v1}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    new-instance v2, Lio/sentry/util/b;

    .line 93
    .line 94
    invoke-direct {v2, v4, v3}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v7, v1, v2}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_1
    const-string v0, "kotlin.collections.MutableMap"

    .line 102
    .line 103
    invoke-static {v2, v0}, LK3/u;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v5

    .line 107
    :cond_2
    iget-object v1, v0, Lu3/c;->g:Landroid/os/Handler;

    .line 108
    .line 109
    iget-object v2, v0, Lu3/c;->h:LL2/b0;

    .line 110
    .line 111
    iget-wide v3, v0, Lu3/c;->k:J

    .line 112
    .line 113
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 114
    .line 115
    .line 116
    :goto_1
    return-void

    .line 117
    :pswitch_0
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v0, Lp0/c;

    .line 120
    .line 121
    invoke-virtual {v0}, Lp0/c;->y()V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :pswitch_1
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v0, Landroid/os/HandlerThread;

    .line 128
    .line 129
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :pswitch_2
    invoke-direct {p0}, LL2/b0;->c()V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :pswitch_3
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v0, Lio/sentry/metrics/MetricsBatchProcessor;

    .line 140
    .line 141
    invoke-static {v0}, Lio/sentry/metrics/MetricsBatchProcessor;->a(Lio/sentry/metrics/MetricsBatchProcessor;)V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :pswitch_4
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v0, Lio/sentry/logger/LoggerBatchProcessor;

    .line 148
    .line 149
    invoke-static {v0}, Lio/sentry/logger/LoggerBatchProcessor;->a(Lio/sentry/logger/LoggerBatchProcessor;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :pswitch_5
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v0, Lio/sentry/android/replay/screenshot/PixelCopyStrategy;

    .line 156
    .line 157
    invoke-static {v0}, Lio/sentry/android/replay/screenshot/PixelCopyStrategy;->d(Lio/sentry/android/replay/screenshot/PixelCopyStrategy;)V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :pswitch_6
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v0, Lio/sentry/android/replay/RootViewsSpy;

    .line 164
    .line 165
    invoke-static {v0}, Lio/sentry/android/replay/RootViewsSpy$Companion;->a(Lio/sentry/android/replay/RootViewsSpy;)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :pswitch_7
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 170
    .line 171
    check-cast v0, Lio/sentry/android/replay/ReplayIntegration;

    .line 172
    .line 173
    invoke-static {v0}, Lio/sentry/android/replay/ReplayIntegration;->b(Lio/sentry/android/replay/ReplayIntegration;)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :pswitch_8
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast v0, Lio/sentry/android/ndk/NdkScopeObserver;

    .line 180
    .line 181
    invoke-static {v0}, Lio/sentry/android/ndk/NdkScopeObserver;->a(Lio/sentry/android/ndk/NdkScopeObserver;)V

    .line 182
    .line 183
    .line 184
    return-void

    .line 185
    :pswitch_9
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v0, Lio/sentry/android/core/internal/modules/AssetsModulesLoader;

    .line 188
    .line 189
    invoke-static {v0}, Lio/sentry/android/core/internal/modules/AssetsModulesLoader;->a(Lio/sentry/android/core/internal/modules/AssetsModulesLoader;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :pswitch_a
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast v0, Lio/sentry/android/core/anr/AnrProfilingIntegration;

    .line 196
    .line 197
    invoke-static {v0}, Lio/sentry/android/core/anr/AnrProfilingIntegration;->a(Lio/sentry/android/core/anr/AnrProfilingIntegration;)V

    .line 198
    .line 199
    .line 200
    return-void

    .line 201
    :pswitch_b
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 202
    .line 203
    check-cast v0, Lio/flutter/plugin/platform/s;

    .line 204
    .line 205
    invoke-virtual {v0, v6}, Lio/flutter/plugin/platform/s;->d(Z)V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :pswitch_c
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v0, Lg3/n;

    .line 212
    .line 213
    invoke-virtual {v0}, Lg3/n;->y()V

    .line 214
    .line 215
    .line 216
    return-void

    .line 217
    :pswitch_d
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 218
    .line 219
    check-cast v0, Ld0/G;

    .line 220
    .line 221
    iget-wide v1, v0, Ld0/G;->a0:J

    .line 222
    .line 223
    const-wide/32 v3, 0x493e0

    .line 224
    .line 225
    .line 226
    cmp-long v1, v1, v3

    .line 227
    .line 228
    if-ltz v1, :cond_3

    .line 229
    .line 230
    iget-object v1, v0, Ld0/G;->n:La3/b;

    .line 231
    .line 232
    iget-object v1, v1, La3/b;->l:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast v1, Ld0/I;

    .line 235
    .line 236
    iput-boolean v5, v1, Ld0/I;->c1:Z

    .line 237
    .line 238
    const-wide/16 v1, 0x0

    .line 239
    .line 240
    iput-wide v1, v0, Ld0/G;->a0:J

    .line 241
    .line 242
    :cond_3
    return-void

    .line 243
    :pswitch_e
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 244
    .line 245
    check-cast v0, LX/n;

    .line 246
    .line 247
    new-instance v1, Lc0/d;

    .line 248
    .line 249
    const/16 v2, 0x8

    .line 250
    .line 251
    invoke-direct {v1, v2}, Lc0/d;-><init>(I)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0, v3, v1}, LX/n;->e(ILX/k;)V

    .line 255
    .line 256
    .line 257
    return-void

    .line 258
    :pswitch_f
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast v0, Lc0/f;

    .line 261
    .line 262
    invoke-virtual {v0}, Lc0/f;->G()Lc0/a;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    new-instance v2, Lc0/c;

    .line 267
    .line 268
    const/16 v3, 0xe

    .line 269
    .line 270
    invoke-direct {v2, v3}, Lc0/c;-><init>(I)V

    .line 271
    .line 272
    .line 273
    const/16 v3, 0x404

    .line 274
    .line 275
    invoke-virtual {v0, v1, v3, v2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 276
    .line 277
    .line 278
    iget-object v0, v0, Lc0/f;->f:LX/n;

    .line 279
    .line 280
    invoke-virtual {v0}, LX/n;->d()V

    .line 281
    .line 282
    .line 283
    return-void

    .line 284
    :pswitch_10
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 285
    .line 286
    check-cast v0, Lb3/a;

    .line 287
    .line 288
    iget-object v0, v0, Lb3/a;->b:Lb3/c;

    .line 289
    .line 290
    iget-object v0, v0, Lb3/c;->f:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast v0, Lio/flutter/embedding/engine/FlutterJNI;

    .line 293
    .line 294
    invoke-virtual {v0}, Lio/flutter/embedding/engine/FlutterJNI;->prefetchDefaultFontManager()V

    .line 295
    .line 296
    .line 297
    return-void

    .line 298
    :pswitch_11
    invoke-direct {p0}, LL2/b0;->b()V

    .line 299
    .line 300
    .line 301
    return-void

    .line 302
    :pswitch_12
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 303
    .line 304
    check-cast v0, Lb0/L;

    .line 305
    .line 306
    iget-object v0, v0, Lb0/L;->G:Lc0/f;

    .line 307
    .line 308
    invoke-virtual {v0}, Lc0/f;->G()Lc0/a;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    new-instance v2, Lc0/c;

    .line 313
    .line 314
    const/4 v3, 0x6

    .line 315
    invoke-direct {v2, v3}, Lc0/c;-><init>(I)V

    .line 316
    .line 317
    .line 318
    const/16 v3, 0x40a

    .line 319
    .line 320
    invoke-virtual {v0, v1, v3, v2}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :pswitch_13
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 325
    .line 326
    check-cast v0, Lb0/E;

    .line 327
    .line 328
    iget-object v1, v0, Lb0/E;->D:LX/c;

    .line 329
    .line 330
    iget-object v0, v0, Lb0/E;->f:Landroid/content/Context;

    .line 331
    .line 332
    sget-object v2, LX/G;->a:Ljava/lang/String;

    .line 333
    .line 334
    invoke-static {v0}, LV/i;->j(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-virtual {v0}, Landroid/media/AudioManager;->generateAudioSessionId()I

    .line 339
    .line 340
    .line 341
    move-result v0

    .line 342
    if-eq v0, v3, :cond_4

    .line 343
    .line 344
    goto :goto_2

    .line 345
    :cond_4
    move v0, v6

    .line 346
    :goto_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    iput-object v0, v1, LX/c;->f:Ljava/lang/Object;

    .line 351
    .line 352
    new-instance v2, LX/b;

    .line 353
    .line 354
    invoke-direct {v2, v1, v0, v6}, LX/b;-><init>(LX/c;Ljava/lang/Object;I)V

    .line 355
    .line 356
    .line 357
    iget-object v0, v1, LX/c;->c:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast v0, LX/D;

    .line 360
    .line 361
    iget-object v1, v0, LX/D;->a:Landroid/os/Handler;

    .line 362
    .line 363
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 372
    .line 373
    .line 374
    move-result v1

    .line 375
    if-nez v1, :cond_5

    .line 376
    .line 377
    goto :goto_3

    .line 378
    :cond_5
    invoke-virtual {v0, v2}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 379
    .line 380
    .line 381
    :goto_3
    return-void

    .line 382
    :pswitch_14
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 383
    .line 384
    check-cast v0, Landroidx/lifecycle/ProcessLifecycleOwner;

    .line 385
    .line 386
    iget-object v1, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->p:Landroidx/lifecycle/s;

    .line 387
    .line 388
    sget-object v2, Landroidx/lifecycle/ProcessLifecycleOwner;->s:Landroidx/lifecycle/ProcessLifecycleOwner;

    .line 389
    .line 390
    iget v2, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->l:I

    .line 391
    .line 392
    if-nez v2, :cond_6

    .line 393
    .line 394
    iput-boolean v5, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->m:Z

    .line 395
    .line 396
    sget-object v2, Landroidx/lifecycle/j;->ON_PAUSE:Landroidx/lifecycle/j;

    .line 397
    .line 398
    invoke-virtual {v1, v2}, Landroidx/lifecycle/s;->e(Landroidx/lifecycle/j;)V

    .line 399
    .line 400
    .line 401
    :cond_6
    iget v2, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->k:I

    .line 402
    .line 403
    if-nez v2, :cond_7

    .line 404
    .line 405
    iget-boolean v2, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->m:Z

    .line 406
    .line 407
    if-eqz v2, :cond_7

    .line 408
    .line 409
    sget-object v2, Landroidx/lifecycle/j;->ON_STOP:Landroidx/lifecycle/j;

    .line 410
    .line 411
    invoke-virtual {v1, v2}, Landroidx/lifecycle/s;->e(Landroidx/lifecycle/j;)V

    .line 412
    .line 413
    .line 414
    iput-boolean v5, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->n:Z

    .line 415
    .line 416
    :cond_7
    return-void

    .line 417
    :pswitch_15
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 418
    .line 419
    check-cast v0, LY2/h;

    .line 420
    .line 421
    iget-object v1, v0, LY2/h;->a:Ljava/util/concurrent/ExecutorService;

    .line 422
    .line 423
    iget-object v2, v0, LY2/h;->b:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 424
    .line 425
    iget-object v3, v0, LY2/h;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 426
    .line 427
    invoke-virtual {v3, v6, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 428
    .line 429
    .line 430
    move-result v5

    .line 431
    if-eqz v5, :cond_a

    .line 432
    .line 433
    :try_start_0
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v5

    .line 437
    check-cast v5, Ljava/lang/Runnable;

    .line 438
    .line 439
    if-eqz v5, :cond_8

    .line 440
    .line 441
    invoke-interface {v5}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 442
    .line 443
    .line 444
    goto :goto_4

    .line 445
    :catchall_0
    move-exception v5

    .line 446
    goto :goto_5

    .line 447
    :cond_8
    :goto_4
    invoke-virtual {v3, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    .line 451
    .line 452
    .line 453
    move-result v2

    .line 454
    if-nez v2, :cond_a

    .line 455
    .line 456
    new-instance v2, LL2/b0;

    .line 457
    .line 458
    invoke-direct {v2, v4, v0}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 459
    .line 460
    .line 461
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 462
    .line 463
    .line 464
    goto :goto_6

    .line 465
    :goto_5
    invoke-virtual {v3, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    .line 469
    .line 470
    .line 471
    move-result v2

    .line 472
    if-nez v2, :cond_9

    .line 473
    .line 474
    new-instance v2, LL2/b0;

    .line 475
    .line 476
    invoke-direct {v2, v4, v0}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 477
    .line 478
    .line 479
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 480
    .line 481
    .line 482
    :cond_9
    throw v5

    .line 483
    :cond_a
    :goto_6
    return-void

    .line 484
    :pswitch_16
    invoke-direct {p0}, LL2/b0;->a()V

    .line 485
    .line 486
    .line 487
    return-void

    .line 488
    :pswitch_17
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 489
    .line 490
    check-cast v0, LV/a;

    .line 491
    .line 492
    iget-object v1, v0, LV/a;->c:LV/b;

    .line 493
    .line 494
    iget-boolean v1, v1, LV/b;->k:Z

    .line 495
    .line 496
    if-eqz v1, :cond_b

    .line 497
    .line 498
    iget-object v0, v0, LV/a;->a:Lb0/z;

    .line 499
    .line 500
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 501
    .line 502
    invoke-virtual {v0, v2, v6}, Lb0/E;->K(IZ)V

    .line 503
    .line 504
    .line 505
    :cond_b
    return-void

    .line 506
    :pswitch_18
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 507
    .line 508
    check-cast v0, LV/b;

    .line 509
    .line 510
    iget-object v1, v0, LV/b;->l:Ljava/lang/Object;

    .line 511
    .line 512
    check-cast v1, Landroid/content/Context;

    .line 513
    .line 514
    iget-object v0, v0, LV/b;->m:Ljava/lang/Object;

    .line 515
    .line 516
    check-cast v0, LV/a;

    .line 517
    .line 518
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 519
    .line 520
    .line 521
    return-void

    .line 522
    :pswitch_19
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 523
    .line 524
    check-cast v0, LO/q;

    .line 525
    .line 526
    const-string v2, "fetchFonts result is not OK. ("

    .line 527
    .line 528
    iget-object v3, v0, LO/q;->n:Ljava/lang/Object;

    .line 529
    .line 530
    monitor-enter v3

    .line 531
    :try_start_1
    iget-object v4, v0, LO/q;->r:Ld4/a;

    .line 532
    .line 533
    if-nez v4, :cond_c

    .line 534
    .line 535
    monitor-exit v3

    .line 536
    goto/16 :goto_d

    .line 537
    .line 538
    :catchall_1
    move-exception v0

    .line 539
    goto/16 :goto_f

    .line 540
    .line 541
    :cond_c
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 542
    :try_start_2
    invoke-virtual {v0}, LO/q;->c()LB/l;

    .line 543
    .line 544
    .line 545
    move-result-object v3

    .line 546
    iget v4, v3, LB/l;->f:I

    .line 547
    .line 548
    if-ne v4, v1, :cond_d

    .line 549
    .line 550
    iget-object v1, v0, LO/q;->n:Ljava/lang/Object;

    .line 551
    .line 552
    monitor-enter v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 553
    :try_start_3
    monitor-exit v1

    .line 554
    goto :goto_7

    .line 555
    :catchall_2
    move-exception v2

    .line 556
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 557
    :try_start_4
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 558
    :catchall_3
    move-exception v1

    .line 559
    goto/16 :goto_b

    .line 560
    .line 561
    :cond_d
    :goto_7
    if-nez v4, :cond_10

    .line 562
    .line 563
    :try_start_5
    const-string v1, "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"

    .line 564
    .line 565
    sget v2, LA/f;->a:I

    .line 566
    .line 567
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 568
    .line 569
    .line 570
    iget-object v1, v0, LO/q;->m:Lb2/g;

    .line 571
    .line 572
    iget-object v2, v0, LO/q;->k:Landroid/content/Context;

    .line 573
    .line 574
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 575
    .line 576
    .line 577
    filled-new-array {v3}, [LB/l;

    .line 578
    .line 579
    .line 580
    move-result-object v1

    .line 581
    sget-object v4, Lw/c;->a:Lw/j;

    .line 582
    .line 583
    const-string v4, "TypefaceCompat.createFromFontInfo"

    .line 584
    .line 585
    invoke-static {v4}, LV/i;->M(Ljava/lang/String;)Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v4

    .line 589
    invoke-static {v4}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_6

    .line 590
    .line 591
    .line 592
    :try_start_6
    sget-object v4, Lw/c;->a:Lw/j;

    .line 593
    .line 594
    invoke-virtual {v4, v2, v1, v6}, Lw/j;->f(Landroid/content/Context;[LB/l;I)Landroid/graphics/Typeface;

    .line 595
    .line 596
    .line 597
    move-result-object v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_7

    .line 598
    :try_start_7
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 599
    .line 600
    .line 601
    iget-object v2, v0, LO/q;->k:Landroid/content/Context;

    .line 602
    .line 603
    iget-object v3, v3, LB/l;->a:Landroid/net/Uri;

    .line 604
    .line 605
    invoke-static {v2, v3}, Lw/k;->i(Landroid/content/Context;Landroid/net/Uri;)Ljava/nio/MappedByteBuffer;

    .line 606
    .line 607
    .line 608
    move-result-object v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 609
    if-eqz v2, :cond_f

    .line 610
    .line 611
    if-eqz v1, :cond_f

    .line 612
    .line 613
    :try_start_8
    const-string v3, "EmojiCompat.MetadataRepo.create"

    .line 614
    .line 615
    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 616
    .line 617
    .line 618
    new-instance v3, LB2/b;

    .line 619
    .line 620
    invoke-static {v2}, Lk2/a;->A(Ljava/nio/MappedByteBuffer;)LP/b;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    invoke-direct {v3, v1, v2}, LB2/b;-><init>(Landroid/graphics/Typeface;LP/b;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 625
    .line 626
    .line 627
    :try_start_9
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 628
    .line 629
    .line 630
    :try_start_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 631
    .line 632
    .line 633
    iget-object v1, v0, LO/q;->n:Ljava/lang/Object;

    .line 634
    .line 635
    monitor-enter v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 636
    :try_start_b
    iget-object v2, v0, LO/q;->r:Ld4/a;

    .line 637
    .line 638
    if-eqz v2, :cond_e

    .line 639
    .line 640
    invoke-virtual {v2, v3}, Ld4/a;->C(LB2/b;)V

    .line 641
    .line 642
    .line 643
    goto :goto_8

    .line 644
    :catchall_4
    move-exception v2

    .line 645
    goto :goto_9

    .line 646
    :cond_e
    :goto_8
    monitor-exit v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 647
    :try_start_c
    invoke-virtual {v0}, LO/q;->a()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 648
    .line 649
    .line 650
    goto :goto_d

    .line 651
    :goto_9
    :try_start_d
    monitor-exit v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 652
    :try_start_e
    throw v2
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    .line 653
    :catchall_5
    move-exception v1

    .line 654
    :try_start_f
    sget v2, LA/f;->a:I

    .line 655
    .line 656
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 657
    .line 658
    .line 659
    throw v1

    .line 660
    :cond_f
    new-instance v1, Ljava/lang/RuntimeException;

    .line 661
    .line 662
    const-string v2, "Unable to open file."

    .line 663
    .line 664
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 665
    .line 666
    .line 667
    throw v1

    .line 668
    :catchall_6
    move-exception v1

    .line 669
    goto :goto_a

    .line 670
    :catchall_7
    move-exception v1

    .line 671
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 672
    .line 673
    .line 674
    throw v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    .line 675
    :goto_a
    :try_start_10
    sget v2, LA/f;->a:I

    .line 676
    .line 677
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 678
    .line 679
    .line 680
    throw v1

    .line 681
    :cond_10
    new-instance v1, Ljava/lang/RuntimeException;

    .line 682
    .line 683
    new-instance v3, Ljava/lang/StringBuilder;

    .line 684
    .line 685
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 686
    .line 687
    .line 688
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 689
    .line 690
    .line 691
    const-string v2, ")"

    .line 692
    .line 693
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 694
    .line 695
    .line 696
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v2

    .line 700
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 701
    .line 702
    .line 703
    throw v1
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_3

    .line 704
    :goto_b
    iget-object v2, v0, LO/q;->n:Ljava/lang/Object;

    .line 705
    .line 706
    monitor-enter v2

    .line 707
    :try_start_11
    iget-object v3, v0, LO/q;->r:Ld4/a;

    .line 708
    .line 709
    if-eqz v3, :cond_11

    .line 710
    .line 711
    invoke-virtual {v3, v1}, Ld4/a;->B(Ljava/lang/Throwable;)V

    .line 712
    .line 713
    .line 714
    goto :goto_c

    .line 715
    :catchall_8
    move-exception v0

    .line 716
    goto :goto_e

    .line 717
    :cond_11
    :goto_c
    monitor-exit v2
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 718
    invoke-virtual {v0}, LO/q;->a()V

    .line 719
    .line 720
    .line 721
    :goto_d
    return-void

    .line 722
    :goto_e
    :try_start_12
    monitor-exit v2
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_8

    .line 723
    throw v0

    .line 724
    :goto_f
    :try_start_13
    monitor-exit v3
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_1

    .line 725
    throw v0

    .line 726
    :pswitch_1a
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 727
    .line 728
    check-cast v0, LN2/b;

    .line 729
    .line 730
    iget-object v1, v0, LN2/b;->l:Lh3/g;

    .line 731
    .line 732
    iget-object v0, v0, LN2/b;->k:LC1/l;

    .line 733
    .line 734
    iget-object v0, v0, LC1/l;->l:Ljava/lang/Object;

    .line 735
    .line 736
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 737
    .line 738
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 739
    .line 740
    .line 741
    move-result-object v2

    .line 742
    invoke-virtual {v0, v2}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 743
    .line 744
    .line 745
    move-result-object v0

    .line 746
    invoke-static {v0}, LC1/l;->j(Landroid/net/NetworkCapabilities;)Ljava/util/ArrayList;

    .line 747
    .line 748
    .line 749
    move-result-object v0

    .line 750
    invoke-virtual {v1, v0}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 751
    .line 752
    .line 753
    return-void

    .line 754
    :pswitch_1b
    const-string v0, ""

    .line 755
    .line 756
    iget-object v3, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 757
    .line 758
    check-cast v3, Ljava/lang/String;

    .line 759
    .line 760
    const-string v4, "OdinCapture"

    .line 761
    .line 762
    const-string v7, "availableBytes"

    .line 763
    .line 764
    sget-object v8, LL2/i0;->a:LL2/i0;

    .line 765
    .line 766
    const-string v8, "state"

    .line 767
    .line 768
    sget-object v9, LL2/i0;->d:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 769
    .line 770
    invoke-virtual {v9}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 771
    .line 772
    .line 773
    move-result-object v9

    .line 774
    invoke-virtual {v9}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 775
    .line 776
    .line 777
    :try_start_14
    sget-object v10, LL2/i0;->h:Ljava/lang/String;

    .line 778
    .line 779
    const-string v11, "recording"

    .line 780
    .line 781
    invoke-static {v10, v11}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 782
    .line 783
    .line 784
    move-result v10
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_9

    .line 785
    if-eqz v10, :cond_1d

    .line 786
    .line 787
    :try_start_15
    sget-object v10, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 788
    .line 789
    invoke-virtual {v10}, Lcom/example/mindcloudgo/UsbBridge;->snapshot()Ljava/util/Map;

    .line 790
    .line 791
    .line 792
    move-result-object v10

    .line 793
    const-string v11, "key"

    .line 794
    .line 795
    invoke-interface {v10, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 796
    .line 797
    .line 798
    move-result-object v10

    .line 799
    invoke-virtual {v3, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 800
    .line 801
    .line 802
    move-result v10

    .line 803
    if-eqz v10, :cond_1b

    .line 804
    .line 805
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnected()I

    .line 806
    .line 807
    .line 808
    move-result v10

    .line 809
    if-ne v10, v5, :cond_1b

    .line 810
    .line 811
    new-instance v10, Lorg/json/JSONObject;

    .line 812
    .line 813
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetOdinRecordingStatus()Ljava/lang/String;

    .line 814
    .line 815
    .line 816
    move-result-object v11

    .line 817
    if-eqz v11, :cond_1a

    .line 818
    .line 819
    invoke-direct {v10, v11}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 820
    .line 821
    .line 822
    new-instance v11, Ljava/io/File;

    .line 823
    .line 824
    sget-object v12, LL2/i0;->l:Ljava/lang/String;

    .line 825
    .line 826
    const-string v13, "preview_error.txt"

    .line 827
    .line 828
    invoke-direct {v11, v12, v13}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 829
    .line 830
    .line 831
    invoke-virtual {v11}, Ljava/io/File;->exists()Z

    .line 832
    .line 833
    .line 834
    move-result v11

    .line 835
    if-nez v11, :cond_19

    .line 836
    .line 837
    invoke-virtual {v10, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 838
    .line 839
    .line 840
    move-result v11

    .line 841
    if-ne v11, v5, :cond_12

    .line 842
    .line 843
    sput-boolean v5, LL2/i0;->q:Z

    .line 844
    .line 845
    goto :goto_10

    .line 846
    :catchall_9
    move-exception v0

    .line 847
    goto/16 :goto_15

    .line 848
    .line 849
    :catch_0
    move-exception v1

    .line 850
    goto/16 :goto_13

    .line 851
    .line 852
    :cond_12
    :goto_10
    invoke-virtual {v10, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 853
    .line 854
    .line 855
    move-result v11

    .line 856
    if-eq v11, v1, :cond_18

    .line 857
    .line 858
    invoke-virtual {v10, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 859
    .line 860
    .line 861
    move-result v1

    .line 862
    if-eq v1, v5, :cond_14

    .line 863
    .line 864
    sget-boolean v1, LL2/i0;->q:Z

    .line 865
    .line 866
    if-nez v1, :cond_13

    .line 867
    .line 868
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 869
    .line 870
    .line 871
    move-result-wide v10

    .line 872
    sget-wide v12, LL2/i0;->x:J

    .line 873
    .line 874
    sub-long/2addr v10, v12

    .line 875
    const-wide/16 v12, 0x1388

    .line 876
    .line 877
    cmp-long v1, v10, v12

    .line 878
    .line 879
    if-gez v1, :cond_13

    .line 880
    .line 881
    goto :goto_11

    .line 882
    :cond_13
    const-string v1, "\u539f\u59cb\u6570\u636e\u5f55\u5236\u672a\u542f\u52a8\u6216\u5df2\u610f\u5916\u505c\u6b62"

    .line 883
    .line 884
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 885
    .line 886
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 887
    .line 888
    .line 889
    throw v2
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_0
    .catchall {:try_start_15 .. :try_end_15} :catchall_9

    .line 890
    :cond_14
    :goto_11
    :try_start_16
    sget-object v1, LL2/i0;->l:Ljava/lang/String;

    .line 891
    .line 892
    const-string v8, "path"

    .line 893
    .line 894
    invoke-static {v1, v8}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 895
    .line 896
    .line 897
    new-instance v8, Landroid/os/StatFs;

    .line 898
    .line 899
    invoke-direct {v8, v1}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 900
    .line 901
    .line 902
    invoke-virtual {v8}, Landroid/os/StatFs;->getAvailableBytes()J

    .line 903
    .line 904
    .line 905
    move-result-wide v10

    .line 906
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 907
    .line 908
    .line 909
    move-result-object v1

    .line 910
    new-instance v10, Lw3/c;

    .line 911
    .line 912
    invoke-direct {v10, v7, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 913
    .line 914
    .line 915
    const-string v1, "totalBytes"

    .line 916
    .line 917
    invoke-virtual {v8}, Landroid/os/StatFs;->getTotalBytes()J

    .line 918
    .line 919
    .line 920
    move-result-wide v11

    .line 921
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 922
    .line 923
    .line 924
    move-result-object v8

    .line 925
    new-instance v11, Lw3/c;

    .line 926
    .line 927
    invoke-direct {v11, v1, v8}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 928
    .line 929
    .line 930
    filled-new-array {v10, v11}, [Lw3/c;

    .line 931
    .line 932
    .line 933
    move-result-object v1

    .line 934
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 935
    .line 936
    .line 937
    move-result-object v1

    .line 938
    invoke-static {v7, v1}, Lx3/r;->m(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 939
    .line 940
    .line 941
    move-result-object v1

    .line 942
    move-object v7, v1

    .line 943
    check-cast v7, Ljava/lang/Number;

    .line 944
    .line 945
    invoke-virtual {v7}, Ljava/lang/Number;->longValue()J

    .line 946
    .line 947
    .line 948
    sput v6, LL2/i0;->t:I

    .line 949
    .line 950
    check-cast v1, Ljava/lang/Number;

    .line 951
    .line 952
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 953
    .line 954
    .line 955
    move-result-wide v1
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_1
    .catchall {:try_start_16 .. :try_end_16} :catchall_9

    .line 956
    goto :goto_12

    .line 957
    :catch_1
    move-exception v1

    .line 958
    :try_start_17
    const-string v6, "Storage query failed"

    .line 959
    .line 960
    invoke-static {v4, v6, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 961
    .line 962
    .line 963
    sget v1, LL2/i0;->t:I

    .line 964
    .line 965
    add-int/2addr v1, v5

    .line 966
    sput v1, LL2/i0;->t:I

    .line 967
    .line 968
    if-ge v1, v2, :cond_17

    .line 969
    .line 970
    const-string v1, "\u65e0\u6cd5\u8bfb\u53d6\u5269\u4f59\u7a7a\u95f4\uff0c\u6b63\u5728\u91cd\u8bd5"

    .line 971
    .line 972
    sput-object v1, LL2/i0;->j:Ljava/lang/String;

    .line 973
    .line 974
    const-wide v1, 0x7fffffffffffffffL

    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    :goto_12
    const-wide/32 v6, 0x40000000

    .line 980
    .line 981
    .line 982
    cmp-long v6, v1, v6

    .line 983
    .line 984
    if-gez v6, :cond_15

    .line 985
    .line 986
    const-string v1, "\u56e0\u7a7a\u95f4\u4e0d\u8db3\u5df2\u7ed3\u675f\u626b\u63cf"

    .line 987
    .line 988
    invoke-static {v0, v1}, LL2/i0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 989
    .line 990
    .line 991
    goto :goto_14

    .line 992
    :cond_15
    const-wide/32 v6, 0x60000000

    .line 993
    .line 994
    .line 995
    cmp-long v1, v1, v6

    .line 996
    .line 997
    if-gez v1, :cond_16

    .line 998
    .line 999
    sget-boolean v1, LL2/i0;->u:Z

    .line 1000
    .line 1001
    if-nez v1, :cond_16

    .line 1002
    .line 1003
    sput-boolean v5, LL2/i0;->u:Z

    .line 1004
    .line 1005
    const-string v1, "\u5b58\u50a8\u7a7a\u95f4\u4e0d\u8db3\uff0c\u5373\u5c06\u81ea\u52a8\u7ed3\u675f\u626b\u63cf"

    .line 1006
    .line 1007
    sput-object v1, LL2/i0;->j:Ljava/lang/String;

    .line 1008
    .line 1009
    sget-object v1, Lcom/mindcloudgo/go/OdinCaptureService;->o:Ljava/lang/Object;

    .line 1010
    .line 1011
    sget-object v1, LL2/i0;->j:Ljava/lang/String;

    .line 1012
    .line 1013
    invoke-static {v1}, LL1/g;->p(Ljava/lang/String;)V

    .line 1014
    .line 1015
    .line 1016
    :cond_16
    sget-object v1, LL2/i0;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 1017
    .line 1018
    new-instance v2, LL2/b0;

    .line 1019
    .line 1020
    invoke-direct {v2, v5, v3}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 1021
    .line 1022
    .line 1023
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 1024
    .line 1025
    const-wide/16 v5, 0x1

    .line 1026
    .line 1027
    invoke-interface {v1, v2, v5, v6, v3}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 1028
    .line 1029
    .line 1030
    goto :goto_14

    .line 1031
    :cond_17
    const-string v1, "\u65e0\u6cd5\u8bfb\u53d6\u624b\u673a\u5269\u4f59\u7a7a\u95f4\uff0c\u5df2\u505c\u6b62\u91c7\u96c6"

    .line 1032
    .line 1033
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 1034
    .line 1035
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1036
    .line 1037
    .line 1038
    throw v2

    .line 1039
    :cond_18
    const-string v1, "error"

    .line 1040
    .line 1041
    const-string v2, "\u539f\u59cb\u6570\u636e\u5f55\u5236\u5931\u8d25"

    .line 1042
    .line 1043
    invoke-virtual {v10, v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v1

    .line 1047
    const-string v2, "optString(...)"

    .line 1048
    .line 1049
    invoke-static {v1, v2}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1050
    .line 1051
    .line 1052
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 1053
    .line 1054
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v1

    .line 1058
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1059
    .line 1060
    .line 1061
    throw v2

    .line 1062
    :cond_19
    const-string v1, "\u9884\u89c8\u6570\u636e\u5199\u76d8\u5931\u8d25"

    .line 1063
    .line 1064
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 1065
    .line 1066
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1067
    .line 1068
    .line 1069
    throw v2

    .line 1070
    :cond_1a
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1071
    .line 1072
    const-string v2, "\u5f55\u5236\u72b6\u6001\u4e0d\u53ef\u7528"

    .line 1073
    .line 1074
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1075
    .line 1076
    .line 1077
    throw v1

    .line 1078
    :cond_1b
    const-string v1, "\u8bbe\u5907\u8fde\u63a5\u5df2\u65ad\u5f00\uff0c\u8bf7\u91cd\u65b0\u8fde\u63a5 USB-C \u7ebf"

    .line 1079
    .line 1080
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 1081
    .line 1082
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1083
    .line 1084
    .line 1085
    throw v2
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_0
    .catchall {:try_start_17 .. :try_end_17} :catchall_9

    .line 1086
    :goto_13
    :try_start_18
    const-string v2, "Capture monitoring failed"

    .line 1087
    .line 1088
    invoke-static {v4, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1089
    .line 1090
    .line 1091
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v1

    .line 1095
    if-nez v1, :cond_1c

    .line 1096
    .line 1097
    const-string v1, "\u91c7\u96c6\u5931\u8d25"

    .line 1098
    .line 1099
    :cond_1c
    invoke-static {v1, v0}, LL2/i0;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_9

    .line 1100
    .line 1101
    .line 1102
    :cond_1d
    :goto_14
    invoke-virtual {v9}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 1103
    .line 1104
    .line 1105
    return-void

    .line 1106
    :goto_15
    invoke-virtual {v9}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 1107
    .line 1108
    .line 1109
    throw v0

    .line 1110
    :pswitch_1c
    iget-object v0, p0, LL2/b0;->l:Ljava/lang/Object;

    .line 1111
    .line 1112
    check-cast v0, Ljava/util/concurrent/CountDownLatch;

    .line 1113
    .line 1114
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 1115
    .line 1116
    .line 1117
    return-void

    .line 1118
    nop

    .line 1119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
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
        :pswitch_0
    .end packed-switch
.end method
