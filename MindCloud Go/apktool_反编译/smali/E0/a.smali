.class public final synthetic LE0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/h;
.implements Lt2/a;
.implements Lt2/b;
.implements LX/g;
.implements LX/k;
.implements LY/v;
.implements Lh3/c;
.implements Lio/sentry/ScopeCallback;
.implements Lio/sentry/util/HintUtils$SentryHintFallback;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LE0/a;->k:I

    iput-object p2, p0, LE0/a;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lc0/a;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, LE0/a;->k:I

    iput-object p2, p0, LE0/a;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lc0/a;Ljava/lang/Object;J)V
    .locals 0

    .line 3
    const/16 p1, 0x13

    iput p1, p0, LE0/a;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LE0/a;->l:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lc0/a;Lr0/t;Lo0/g;Ljava/io/IOException;Z)V
    .locals 0

    .line 4
    const/16 p1, 0x12

    iput p1, p0, LE0/a;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LE0/a;->l:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public K(Lt2/i;)V
    .locals 6

    .line 1
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LC1/l;

    .line 4
    .line 5
    invoke-virtual {p1}, Lt2/i;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x3

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget-object v1, v0, LC1/l;->l:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, LM2/f;

    .line 16
    .line 17
    invoke-static {v3}, LA2/j;->e(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-static {v3}, LA2/j;->d(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-virtual {v1, v4, v5, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-virtual {p1}, Lt2/i;->a()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lq2/d;

    .line 33
    .line 34
    if-eqz p1, :cond_5

    .line 35
    .line 36
    iget-object p1, p1, Lq2/d;->a:Lq2/e;

    .line 37
    .line 38
    iget-object p1, p1, Lq2/e;->l:Lq2/f;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    const/4 v2, 0x1

    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    iget-boolean v3, p1, Lq2/f;->k:Z

    .line 45
    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    move v3, v2

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move v3, v1

    .line 51
    :goto_0
    if-eqz p1, :cond_2

    .line 52
    .line 53
    iget-boolean p1, p1, Lq2/f;->l:Z

    .line 54
    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    move p1, v2

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move p1, v1

    .line 60
    :goto_1
    if-nez v3, :cond_3

    .line 61
    .line 62
    if-eqz p1, :cond_4

    .line 63
    .line 64
    :cond_3
    move v1, v2

    .line 65
    :cond_4
    iget-object p1, v0, LC1/l;->l:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p1, LM2/f;

    .line 68
    .line 69
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_5
    iget-object p1, v0, LC1/l;->l:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p1, LM2/f;

    .line 80
    .line 81
    invoke-static {v3}, LA2/j;->e(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v3}, LA2/j;->d(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {p1, v0, v1, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public V(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LE0/a;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    :try_start_0
    check-cast p1, Lorg/json/JSONObject;

    .line 9
    .line 10
    const-string v2, "handled"

    .line 11
    .line 12
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception p1

    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v3, "Unable to unpack JSON message: "

    .line 21
    .line 22
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v2, "KeyEventChannel"

    .line 33
    .line 34
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    :cond_0
    :goto_0
    iget-object p1, v0, LE0/a;->l:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, LU/m;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, LU/m;->c(Z)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public a(JLX/s;)V
    .locals 1

    .line 1
    iget v0, p0, LE0/a;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lg1/B;

    .line 9
    .line 10
    iget-object v0, v0, Lg1/B;->c:[Lz0/F;

    .line 11
    .line 12
    invoke-static {p1, p2, p3, v0}, Lz0/b;->g(JLX/s;[Lz0/F;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lg1/B;

    .line 19
    .line 20
    iget-object v0, v0, Lg1/B;->c:[Lz0/F;

    .line 21
    .line 22
    invoke-static {p1, p2, p3, v0}, Lz0/b;->f(JLX/s;[Lz0/F;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_0
    .end packed-switch
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 7

    iget v0, p0, LE0/a;->k:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    check-cast v0, Lv2/F;

    check-cast p1, LW0/a;

    .line 2
    invoke-virtual {v0, p1}, Lv2/C;->b(Ljava/lang/Object;)V

    return-void

    .line 3
    :pswitch_0
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    check-cast v0, LW0/h;

    check-cast p1, LW0/a;

    .line 4
    new-instance v1, LW0/g;

    iget-wide v2, p1, LW0/a;->b:J

    iget-object v4, p1, LW0/a;->a:Lv2/I;

    iget-wide v5, p1, LW0/a;->c:J

    .line 5
    invoke-static {v5, v6, v4}, Lb2/g;->q(JLv2/I;)[B

    move-result-object v4

    invoke-direct {v1, v2, v3, v4}, LW0/g;-><init>(J[B)V

    .line 6
    iget-object v2, v0, LW0/h;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    iget-wide v2, v0, LW0/h;->j:J

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v4, v2, v4

    if-eqz v4, :cond_0

    iget-wide v4, p1, LW0/a;->d:J

    cmp-long p1, v4, v2

    if-ltz p1, :cond_1

    .line 8
    :cond_0
    invoke-virtual {v0, v1}, LW0/h;->f(LW0/g;)V

    :cond_1
    return-void

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Class;)V
    .locals 1

    .line 1
    iget v0, p0, LE0/a;->k:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/util/HintUtils$SentryNullableConsumer;

    invoke-static {v0, p1, p2}, Lio/sentry/util/HintUtils;->b(Lio/sentry/util/HintUtils$SentryNullableConsumer;Ljava/lang/Object;Ljava/lang/Class;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/ILogger;

    invoke-static {v0, p1, p2}, Lio/sentry/util/HintUtils;->a(Lio/sentry/ILogger;Ljava/lang/Object;Ljava/lang/Class;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1c
        :pswitch_0
    .end packed-switch
.end method

.method public b(J)J
    .locals 9

    .line 1
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/s;

    .line 4
    .line 5
    iget v1, v0, Lz0/s;->e:I

    .line 6
    .line 7
    int-to-long v1, v1

    .line 8
    mul-long/2addr p1, v1

    .line 9
    const-wide/32 v1, 0xf4240

    .line 10
    .line 11
    .line 12
    div-long v3, p1, v1

    .line 13
    .line 14
    iget-wide p1, v0, Lz0/s;->j:J

    .line 15
    .line 16
    const-wide/16 v0, 0x1

    .line 17
    .line 18
    sub-long v7, p1, v0

    .line 19
    .line 20
    const-wide/16 v5, 0x0

    .line 21
    .line 22
    invoke-static/range {v3 .. v8}, LX/G;->k(JJJ)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    return-wide p1
.end method

.method public c(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object p1, p0, LE0/a;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LJ1/f;

    .line 4
    .line 5
    const-string v0, "Geolocator"

    .line 6
    .line 7
    const-string v1, "Error trying to get last the last known GPS location"

    .line 8
    .line 9
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    invoke-virtual {p1, v0}, LJ1/f;->onError(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, LE0/a;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    check-cast p1, Lc0/l;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_1
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lo0/g;

    .line 15
    .line 16
    check-cast p1, Lc0/l;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget v0, v0, Lo0/g;->k:I

    .line 22
    .line 23
    iput v0, p1, Lc0/l;->w:I

    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_2
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lb0/c;

    .line 29
    .line 30
    check-cast p1, Lc0/l;

    .line 31
    .line 32
    iget v1, p1, Lc0/l;->y:I

    .line 33
    .line 34
    iget v2, v0, Lb0/c;->g:I

    .line 35
    .line 36
    add-int/2addr v1, v2

    .line 37
    iput v1, p1, Lc0/l;->y:I

    .line 38
    .line 39
    iget v1, p1, Lc0/l;->z:I

    .line 40
    .line 41
    iget v0, v0, Lb0/c;->e:I

    .line 42
    .line 43
    add-int/2addr v1, v0

    .line 44
    iput v1, p1, Lc0/l;->z:I

    .line 45
    .line 46
    return-void

    .line 47
    :pswitch_3
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, LU/I;

    .line 50
    .line 51
    check-cast p1, Lc0/l;

    .line 52
    .line 53
    iput-object v0, p1, Lc0/l;->o:LU/I;

    .line 54
    .line 55
    return-void

    .line 56
    :pswitch_4
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Ljava/util/List;

    .line 59
    .line 60
    check-cast p1, LU/L;

    .line 61
    .line 62
    invoke-interface {p1, v0}, LU/L;->l(Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :pswitch_5
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, LU/F;

    .line 69
    .line 70
    check-cast p1, LU/L;

    .line 71
    .line 72
    invoke-interface {p1, v0}, LU/L;->x(LU/F;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :pswitch_6
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v0, Lb0/z;

    .line 79
    .line 80
    check-cast p1, LU/L;

    .line 81
    .line 82
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 83
    .line 84
    iget-object v0, v0, Lb0/E;->R:LU/D;

    .line 85
    .line 86
    invoke-interface {p1, v0}, LU/L;->D(LU/D;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :pswitch_7
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v0, LW/c;

    .line 93
    .line 94
    check-cast p1, LU/L;

    .line 95
    .line 96
    invoke-interface {p1, v0}, LU/L;->v(LW/c;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :pswitch_8
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v0, LU/d;

    .line 103
    .line 104
    check-cast p1, LU/L;

    .line 105
    .line 106
    invoke-interface {p1, v0}, LU/L;->z(LU/d;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :pswitch_9
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v0, LU/D;

    .line 113
    .line 114
    check-cast p1, LU/L;

    .line 115
    .line 116
    invoke-interface {p1, v0}, LU/L;->D(LU/D;)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    nop

    .line 121
    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public run(Lio/sentry/IScope;)V
    .locals 1

    .line 1
    iget v0, p0, LE0/a;->k:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    check-cast v0, LK3/o;

    invoke-static {v0, p1}, Lio/sentry/flutter/SentryFlutterReplayRecorder;->a(LK3/o;Lio/sentry/IScope;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/capture/SessionCaptureStrategy;

    invoke-static {v0, p1}, Lio/sentry/android/replay/capture/SessionCaptureStrategy;->d(Lio/sentry/android/replay/capture/SessionCaptureStrategy;Lio/sentry/IScope;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/capture/BufferCaptureStrategy;

    invoke-static {v0, p1}, Lio/sentry/android/replay/capture/BufferCaptureStrategy;->c(Lio/sentry/android/replay/capture/BufferCaptureStrategy;Lio/sentry/IScope;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LE0/a;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/gestures/SentryGestureListener;

    invoke-static {v0, p1}, Lio/sentry/android/core/internal/gestures/SentryGestureListener;->c(Lio/sentry/android/core/internal/gestures/SentryGestureListener;Lio/sentry/IScope;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x18
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
