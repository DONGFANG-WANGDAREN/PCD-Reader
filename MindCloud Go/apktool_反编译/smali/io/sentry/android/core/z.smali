.class public final synthetic Lio/sentry/android/core/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Landroid/view/View;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Landroid/view/View;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p6, p0, Lio/sentry/android/core/z;->k:I

    iput-object p1, p0, Lio/sentry/android/core/z;->l:Ljava/lang/Object;

    iput-object p2, p0, Lio/sentry/android/core/z;->m:Landroid/view/View;

    iput-object p3, p0, Lio/sentry/android/core/z;->n:Ljava/lang/Object;

    iput-object p4, p0, Lio/sentry/android/core/z;->o:Ljava/lang/Object;

    iput-object p5, p0, Lio/sentry/android/core/z;->p:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, Lio/sentry/android/core/z;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lio/sentry/android/core/z;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lu3/N;

    .line 9
    .line 10
    iget-object v1, p0, Lio/sentry/android/core/z;->m:Landroid/view/View;

    .line 11
    .line 12
    check-cast v1, Landroid/webkit/WebView;

    .line 13
    .line 14
    iget-object v2, p0, Lio/sentry/android/core/z;->n:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Landroid/webkit/HttpAuthHandler;

    .line 17
    .line 18
    iget-object v3, p0, Lio/sentry/android/core/z;->o:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v3, Ljava/lang/String;

    .line 21
    .line 22
    iget-object v4, p0, Lio/sentry/android/core/z;->p:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v4, Ljava/lang/String;

    .line 25
    .line 26
    iget-object v5, v0, Lu3/N;->a:Lu3/i;

    .line 27
    .line 28
    new-instance v6, LL2/j0;

    .line 29
    .line 30
    const/4 v7, 0x6

    .line 31
    invoke-direct {v6, v7}, LL2/j0;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    const-string v7, "webViewArg"

    .line 38
    .line 39
    invoke-static {v1, v7}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v7, "handlerArg"

    .line 43
    .line 44
    invoke-static {v2, v7}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string v7, "hostArg"

    .line 48
    .line 49
    invoke-static {v3, v7}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string v7, "realmArg"

    .line 53
    .line 54
    invoke-static {v4, v7}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object v5, v5, Lu3/i;->a:LQ2/b;

    .line 58
    .line 59
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    iget-object v7, v5, LQ2/b;->m:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v7, Lu3/c;

    .line 65
    .line 66
    invoke-virtual {v7, v0}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-nez v7, :cond_0

    .line 71
    .line 72
    const-string v0, "Callback to `WebViewClient.onReceivedHttpAuthRequest` failed because native instance was not in the instance manager."

    .line 73
    .line 74
    const-string v1, ""

    .line 75
    .line 76
    const-string v2, "missing-instance-error"

    .line 77
    .line 78
    invoke-static {v2, v0, v1}, Lq/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_0
    iget-object v7, v5, LQ2/b;->l:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v7, Lh3/f;

    .line 85
    .line 86
    invoke-virtual {v5}, LQ2/b;->b()Lh3/l;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    new-instance v8, LB2/b;

    .line 91
    .line 92
    const-string v9, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest"

    .line 93
    .line 94
    const/4 v10, 0x0

    .line 95
    invoke-direct {v8, v7, v9, v5, v10}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 96
    .line 97
    .line 98
    filled-new-array {v0, v1, v2, v3, v4}, [Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    new-instance v1, Lu3/E;

    .line 107
    .line 108
    const/4 v2, 0x4

    .line 109
    invoke-direct {v1, v2, v6}, Lu3/E;-><init>(ILjava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v8, v0, v1}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 113
    .line 114
    .line 115
    :goto_0
    return-void

    .line 116
    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/z;->l:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v0, Lu3/N;

    .line 119
    .line 120
    iget-object v1, p0, Lio/sentry/android/core/z;->m:Landroid/view/View;

    .line 121
    .line 122
    check-cast v1, Landroid/webkit/WebView;

    .line 123
    .line 124
    iget-object v2, p0, Lio/sentry/android/core/z;->n:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v2, Ljava/lang/String;

    .line 127
    .line 128
    iget-object v3, p0, Lio/sentry/android/core/z;->o:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v3, Ljava/lang/String;

    .line 131
    .line 132
    iget-object v4, p0, Lio/sentry/android/core/z;->p:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v4, Ljava/lang/String;

    .line 135
    .line 136
    iget-object v5, v0, Lu3/N;->a:Lu3/i;

    .line 137
    .line 138
    new-instance v6, LL2/j0;

    .line 139
    .line 140
    const/4 v7, 0x6

    .line 141
    invoke-direct {v6, v7}, LL2/j0;-><init>(I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    const-string v7, "viewArg"

    .line 148
    .line 149
    invoke-static {v1, v7}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    const-string v7, "realmArg"

    .line 153
    .line 154
    invoke-static {v2, v7}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    const-string v7, "argsArg"

    .line 158
    .line 159
    invoke-static {v4, v7}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    iget-object v5, v5, Lu3/i;->a:LQ2/b;

    .line 163
    .line 164
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    iget-object v7, v5, LQ2/b;->m:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v7, Lu3/c;

    .line 170
    .line 171
    invoke-virtual {v7, v0}, Lu3/c;->d(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-nez v7, :cond_1

    .line 176
    .line 177
    const-string v0, "Callback to `WebViewClient.onReceivedLoginRequest` failed because native instance was not in the instance manager."

    .line 178
    .line 179
    const-string v1, ""

    .line 180
    .line 181
    const-string v2, "missing-instance-error"

    .line 182
    .line 183
    invoke-static {v2, v0, v1}, Lq/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_1
    iget-object v7, v5, LQ2/b;->l:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast v7, Lh3/f;

    .line 190
    .line 191
    invoke-virtual {v5}, LQ2/b;->b()Lh3/l;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    new-instance v8, LB2/b;

    .line 196
    .line 197
    const-string v9, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest"

    .line 198
    .line 199
    const/4 v10, 0x0

    .line 200
    invoke-direct {v8, v7, v9, v5, v10}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 201
    .line 202
    .line 203
    filled-new-array {v0, v1, v2, v3, v4}, [Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    new-instance v1, Lr0/Y;

    .line 212
    .line 213
    const/16 v2, 0x1b

    .line 214
    .line 215
    invoke-direct {v1, v2, v6}, Lr0/Y;-><init>(ILjava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v8, v0, v1}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 219
    .line 220
    .line 221
    :goto_1
    return-void

    .line 222
    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/core/z;->l:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 225
    .line 226
    iget-object v1, p0, Lio/sentry/android/core/z;->n:Ljava/lang/Object;

    .line 227
    .line 228
    check-cast v1, Ljava/util/List;

    .line 229
    .line 230
    iget-object v2, p0, Lio/sentry/android/core/z;->o:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v2, Ljava/util/concurrent/CountDownLatch;

    .line 233
    .line 234
    iget-object v3, p0, Lio/sentry/android/core/z;->p:Ljava/lang/Object;

    .line 235
    .line 236
    check-cast v3, Lio/sentry/ILogger;

    .line 237
    .line 238
    iget-object v4, p0, Lio/sentry/android/core/z;->m:Landroid/view/View;

    .line 239
    .line 240
    invoke-static {v0, v4, v1, v2, v3}, Lio/sentry/android/core/ViewHierarchyEventProcessor;->a(Ljava/util/concurrent/atomic/AtomicReference;Landroid/view/View;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;Lio/sentry/ILogger;)V

    .line 241
    .line 242
    .line 243
    return-void

    .line 244
    nop

    .line 245
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
