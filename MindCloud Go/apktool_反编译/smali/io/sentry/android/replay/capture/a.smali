.class public final synthetic Lio/sentry/android/replay/capture/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:J

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/lang/Object;

.field public final synthetic q:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/replay/capture/BaseCaptureStrategy;JLjava/util/Date;Lio/sentry/protocol/SentryId;Lio/sentry/android/replay/ScreenshotRecorderConfig;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    .line 1
    iput p8, p0, Lio/sentry/android/replay/capture/a;->k:I

    iput-object p1, p0, Lio/sentry/android/replay/capture/a;->q:Ljava/lang/Object;

    iput-wide p2, p0, Lio/sentry/android/replay/capture/a;->l:J

    iput-object p4, p0, Lio/sentry/android/replay/capture/a;->m:Ljava/lang/Object;

    iput-object p5, p0, Lio/sentry/android/replay/capture/a;->n:Ljava/lang/Object;

    iput-object p6, p0, Lio/sentry/android/replay/capture/a;->o:Ljava/lang/Object;

    iput-object p7, p0, Lio/sentry/android/replay/capture/a;->p:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lu3/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Lio/sentry/android/replay/capture/a;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/capture/a;->q:Ljava/lang/Object;

    iput-object p2, p0, Lio/sentry/android/replay/capture/a;->m:Ljava/lang/Object;

    iput-object p3, p0, Lio/sentry/android/replay/capture/a;->n:Ljava/lang/Object;

    iput-object p4, p0, Lio/sentry/android/replay/capture/a;->o:Ljava/lang/Object;

    iput-object p5, p0, Lio/sentry/android/replay/capture/a;->p:Ljava/lang/Object;

    iput-wide p6, p0, Lio/sentry/android/replay/capture/a;->l:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, Lio/sentry/android/replay/capture/a;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->q:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, Lu3/m;

    .line 10
    .line 11
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->m:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v2, v0

    .line 14
    check-cast v2, Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->n:Ljava/lang/Object;

    .line 17
    .line 18
    move-object v3, v0

    .line 19
    check-cast v3, Ljava/lang/String;

    .line 20
    .line 21
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->o:Ljava/lang/Object;

    .line 22
    .line 23
    move-object v4, v0

    .line 24
    check-cast v4, Ljava/lang/String;

    .line 25
    .line 26
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->p:Ljava/lang/Object;

    .line 27
    .line 28
    move-object v5, v0

    .line 29
    check-cast v5, Ljava/lang/String;

    .line 30
    .line 31
    iget-object v0, v1, Lu3/m;->a:Lu3/i;

    .line 32
    .line 33
    new-instance v7, LL2/j0;

    .line 34
    .line 35
    const/4 v6, 0x4

    .line 36
    invoke-direct {v7, v6}, LL2/j0;-><init>(I)V

    .line 37
    .line 38
    .line 39
    const-string v6, "urlArg"

    .line 40
    .line 41
    invoke-static {v2, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v6, "userAgentArg"

    .line 45
    .line 46
    invoke-static {v3, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v6, "contentDispositionArg"

    .line 50
    .line 51
    invoke-static {v4, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v6, "mimetypeArg"

    .line 55
    .line 56
    invoke-static {v5, v6}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, v0, Lu3/i;->a:LQ2/b;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    iget-object v6, v0, LQ2/b;->m:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v6, Lu3/c;

    .line 67
    .line 68
    invoke-virtual {v6, v1}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-nez v6, :cond_0

    .line 73
    .line 74
    const-string v0, "Callback to `DownloadListener.onDownloadStart` failed because native instance was not in the instance manager."

    .line 75
    .line 76
    const-string v1, ""

    .line 77
    .line 78
    const-string v2, "missing-instance-error"

    .line 79
    .line 80
    invoke-static {v2, v0, v1}, Lq/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    iget-object v6, v0, LQ2/b;->l:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v6, Lh3/f;

    .line 87
    .line 88
    invoke-virtual {v0}, LQ2/b;->b()Lh3/l;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    new-instance v8, LB2/b;

    .line 93
    .line 94
    const-string v9, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart"

    .line 95
    .line 96
    const/4 v10, 0x0

    .line 97
    invoke-direct {v8, v6, v9, v0, v10}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 98
    .line 99
    .line 100
    iget-wide v9, p0, Lio/sentry/android/replay/capture/a;->l:J

    .line 101
    .line 102
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    filled-new-array/range {v1 .. v6}, [Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    new-instance v1, Lr0/Y;

    .line 115
    .line 116
    const/4 v2, 0x7

    .line 117
    invoke-direct {v1, v2, v7}, Lr0/Y;-><init>(ILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v8, v0, v1}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 121
    .line 122
    .line 123
    :goto_0
    return-void

    .line 124
    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->q:Ljava/lang/Object;

    .line 125
    .line 126
    move-object v1, v0

    .line 127
    check-cast v1, Lio/sentry/android/replay/capture/SessionCaptureStrategy;

    .line 128
    .line 129
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->m:Ljava/lang/Object;

    .line 130
    .line 131
    move-object v4, v0

    .line 132
    check-cast v4, Ljava/util/Date;

    .line 133
    .line 134
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->n:Ljava/lang/Object;

    .line 135
    .line 136
    move-object v5, v0

    .line 137
    check-cast v5, Lio/sentry/protocol/SentryId;

    .line 138
    .line 139
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->o:Ljava/lang/Object;

    .line 140
    .line 141
    move-object v6, v0

    .line 142
    check-cast v6, Lio/sentry/android/replay/ScreenshotRecorderConfig;

    .line 143
    .line 144
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->p:Ljava/lang/Object;

    .line 145
    .line 146
    move-object v7, v0

    .line 147
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 148
    .line 149
    iget-wide v2, p0, Lio/sentry/android/replay/capture/a;->l:J

    .line 150
    .line 151
    invoke-static/range {v1 .. v7}, Lio/sentry/android/replay/capture/SessionCaptureStrategy;->b(Lio/sentry/android/replay/capture/SessionCaptureStrategy;JLjava/util/Date;Lio/sentry/protocol/SentryId;Lio/sentry/android/replay/ScreenshotRecorderConfig;Lkotlin/jvm/functions/Function1;)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->q:Ljava/lang/Object;

    .line 156
    .line 157
    move-object v1, v0

    .line 158
    check-cast v1, Lio/sentry/android/replay/capture/BufferCaptureStrategy;

    .line 159
    .line 160
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->m:Ljava/lang/Object;

    .line 161
    .line 162
    move-object v4, v0

    .line 163
    check-cast v4, Ljava/util/Date;

    .line 164
    .line 165
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->n:Ljava/lang/Object;

    .line 166
    .line 167
    move-object v5, v0

    .line 168
    check-cast v5, Lio/sentry/protocol/SentryId;

    .line 169
    .line 170
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->o:Ljava/lang/Object;

    .line 171
    .line 172
    move-object v6, v0

    .line 173
    check-cast v6, Lio/sentry/android/replay/ScreenshotRecorderConfig;

    .line 174
    .line 175
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->p:Ljava/lang/Object;

    .line 176
    .line 177
    move-object v7, v0

    .line 178
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 179
    .line 180
    iget-wide v2, p0, Lio/sentry/android/replay/capture/a;->l:J

    .line 181
    .line 182
    invoke-static/range {v1 .. v7}, Lio/sentry/android/replay/capture/BufferCaptureStrategy;->d(Lio/sentry/android/replay/capture/BufferCaptureStrategy;JLjava/util/Date;Lio/sentry/protocol/SentryId;Lio/sentry/android/replay/ScreenshotRecorderConfig;Lkotlin/jvm/functions/Function1;)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    nop

    .line 187
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
