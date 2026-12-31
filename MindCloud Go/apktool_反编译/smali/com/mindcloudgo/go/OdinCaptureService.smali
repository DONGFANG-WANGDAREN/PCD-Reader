.class public final Lcom/mindcloudgo/go/OdinCaptureService;
.super Landroid/app/Service;
.source "SourceFile"


# static fields
.field public static final o:Ljava/lang/Object;

.field public static volatile p:Lcom/mindcloudgo/go/OdinCaptureService;

.field public static final q:Landroid/os/Handler;


# instance fields
.field public k:Landroid/os/PowerManager$WakeLock;

.field public l:Ljava/lang/String;

.field public m:Z

.field public n:I


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    new-instance v0, Lw3/c;

    .line 2
    .line 3
    const-string v1, "title"

    .line 4
    .line 5
    const-string v2, "Odin capture"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lw3/c;

    .line 11
    .line 12
    const-string v2, "starting"

    .line 13
    .line 14
    const-string v3, "Initialising the device. Please wait."

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lw3/c;

    .line 20
    .line 21
    const-string v3, "recording"

    .line 22
    .line 23
    const-string v4, "Recording. Keep USB-C connected."

    .line 24
    .line 25
    invoke-direct {v2, v3, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    new-instance v3, Lw3/c;

    .line 29
    .line 30
    const-string v4, "stopping"

    .line 31
    .line 32
    const-string v5, "Saving. Do not disconnect the cable."

    .line 33
    .line 34
    invoke-direct {v3, v4, v5}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance v4, Lw3/c;

    .line 38
    .line 39
    const-string v5, "saved"

    .line 40
    .line 41
    const-string v6, "Saved"

    .line 42
    .line 43
    invoke-direct {v4, v5, v6}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    new-instance v5, Lw3/c;

    .line 47
    .line 48
    const-string v6, "incomplete"

    .line 49
    .line 50
    const-string v7, "Project data is incomplete"

    .line 51
    .line 52
    invoke-direct {v5, v6, v7}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance v6, Lw3/c;

    .line 56
    .line 57
    const-string v7, "openFailed"

    .line 58
    .line 59
    const-string v8, "Device initialisation failed. Check USB-C and try again."

    .line 60
    .line 61
    invoke-direct {v6, v7, v8}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance v7, Lw3/c;

    .line 65
    .line 66
    const-string v8, "streamStartFailed"

    .line 67
    .line 68
    const-string v9, "Unable to start the Odin data stream. Check USB-C and try again."

    .line 69
    .line 70
    invoke-direct {v7, v8, v9}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance v8, Lw3/c;

    .line 74
    .line 75
    const-string v9, "streamStalled"

    .line 76
    .line 77
    const-string v10, "Odin point cloud data stopped. Scanning has ended; project data may be incomplete."

    .line 78
    .line 79
    invoke-direct {v8, v9, v10}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    new-instance v9, Lw3/c;

    .line 83
    .line 84
    const-string v10, "detached"

    .line 85
    .line 86
    const-string v11, "USB disconnected"

    .line 87
    .line 88
    invoke-direct {v9, v10, v11}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    new-instance v10, Lw3/c;

    .line 92
    .line 93
    const-string v11, "lowStorage"

    .line 94
    .line 95
    const-string v12, "Phone storage is low. Scanning will stop automatically soon."

    .line 96
    .line 97
    invoke-direct {v10, v11, v12}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    new-instance v11, Lw3/c;

    .line 101
    .line 102
    const-string v12, "storageRetry"

    .line 103
    .line 104
    const-string v13, "Unable to read free storage. Retrying."

    .line 105
    .line 106
    invoke-direct {v11, v12, v13}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    new-instance v12, Lw3/c;

    .line 110
    .line 111
    const-string v13, "lowStorageSaved"

    .line 112
    .line 113
    const-string v14, "Scanning stopped and saved due to low storage"

    .line 114
    .line 115
    invoke-direct {v12, v13, v14}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    new-instance v13, Lw3/c;

    .line 119
    .line 120
    const-string v14, "serviceStopped"

    .line 121
    .line 122
    const-string v15, "Background capture stopped. Open the app to check the saved result."

    .line 123
    .line 124
    invoke-direct {v13, v14, v15}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    new-instance v14, Lw3/c;

    .line 128
    .line 129
    const-string v15, "idle"

    .line 130
    .line 131
    move-object/from16 v16, v0

    .line 132
    .line 133
    const-string v0, "Capture stopped"

    .line 134
    .line 135
    invoke-direct {v14, v15, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    move-object/from16 v0, v16

    .line 139
    .line 140
    filled-new-array/range {v0 .. v14}, [Lw3/c;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-static {v0}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    sput-object v0, Lcom/mindcloudgo/go/OdinCaptureService;->o:Ljava/lang/Object;

    .line 149
    .line 150
    new-instance v0, Landroid/os/Handler;

    .line 151
    .line 152
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 157
    .line 158
    .line 159
    sput-object v0, Lcom/mindcloudgo/go/OdinCaptureService;->q:Landroid/os/Handler;

    .line 160
    .line 161
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "starting"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/mindcloudgo/go/OdinCaptureService;->l:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {p1}, LL1/g;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "odin_notifications"

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v2, "resultKey"

    .line 17
    .line 18
    invoke-interface {v0, v2, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 23
    .line 24
    .line 25
    const-class v0, Landroid/app/NotificationManager;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/app/NotificationManager;

    .line 32
    .line 33
    const/16 v2, 0x3eb

    .line 34
    .line 35
    invoke-static {p0, p1, v1}, LL1/g;->o(Landroid/content/Context;Ljava/lang/String;Z)Landroid/app/Notification;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, v2, p1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/mindcloudgo/go/OdinCaptureService;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    sget-object v0, LL2/i0;->a:LL2/i0;

    .line 6
    .line 7
    invoke-static {}, LL2/i0;->c()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    invoke-static {}, LL2/i0;->f()Ljava/util/Map;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "message"

    .line 18
    .line 19
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    instance-of v1, v0, Ljava/lang/String;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :goto_0
    if-nez v0, :cond_1

    .line 32
    .line 33
    const-string v0, "\u91c7\u96c6\u5df2\u505c\u6b62"

    .line 34
    .line 35
    :cond_1
    invoke-virtual {p0, v0}, Lcom/mindcloudgo/go/OdinCaptureService;->a(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget v0, p0, Lcom/mindcloudgo/go/OdinCaptureService;->n:I

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroid/app/Service;->stopSelfResult(I)Z

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public final onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    sput-object p0, Lcom/mindcloudgo/go/OdinCaptureService;->p:Lcom/mindcloudgo/go/OdinCaptureService;

    .line 5
    .line 6
    const-class v0, Landroid/app/NotificationManager;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/app/NotificationManager;

    .line 13
    .line 14
    const/16 v1, 0x3eb

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->cancel(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, LL1/g;->g(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "power"

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "null cannot be cast to non-null type android.os.PowerManager"

    .line 29
    .line 30
    invoke-static {v0, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    check-cast v0, Landroid/os/PowerManager;

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v1, ":odinCapture"

    .line 48
    .line 49
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const/4 v2, 0x1

    .line 57
    invoke-virtual {v0, v2, v1}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, Lcom/mindcloudgo/go/OdinCaptureService;->k:Landroid/os/PowerManager$WakeLock;

    .line 65
    .line 66
    return-void
.end method

.method public final onDestroy()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/mindcloudgo/go/OdinCaptureService;->m:Z

    .line 3
    .line 4
    sget-object v0, LL2/i0;->a:LL2/i0;

    .line 5
    .line 6
    invoke-static {}, LL2/i0;->c()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const-string v2, "stopping"

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    sget-object v1, LL2/i0;->h:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v1, v2}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    const-string v1, "\u540e\u53f0\u91c7\u96c6\u670d\u52a1\u5df2\u505c\u6b62\uff0c\u8bf7\u6253\u5f00\u5e94\u7528\u67e5\u770b\u4fdd\u5b58\u7ed3\u679c"

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lcom/mindcloudgo/go/OdinCaptureService;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    sput-object v1, Lcom/mindcloudgo/go/OdinCaptureService;->p:Lcom/mindcloudgo/go/OdinCaptureService;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/mindcloudgo/go/OdinCaptureService;->k:Landroid/os/PowerManager$WakeLock;

    .line 31
    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {v3}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    invoke-virtual {v3}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 41
    .line 42
    .line 43
    :cond_1
    iput-object v1, p0, Lcom/mindcloudgo/go/OdinCaptureService;->k:Landroid/os/PowerManager$WakeLock;

    .line 44
    .line 45
    invoke-static {}, LL2/i0;->c()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    sget-object v1, LL2/i0;->h:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v1, v2}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    const-string v1, ""

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const-string v1, "\u540e\u53f0\u91c7\u96c6\u670d\u52a1\u5df2\u505c\u6b62\uff0c\u6570\u636e\u53ef\u80fd\u4e0d\u5b8c\u6574"

    .line 63
    .line 64
    :goto_0
    invoke-virtual {v0, v1}, LL2/i0;->h(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {}, LL2/i0;->e()V

    .line 69
    .line 70
    .line 71
    :goto_1
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 1

    .line 1
    sget-object p1, LL2/i0;->a:LL2/i0;

    .line 2
    .line 3
    invoke-static {}, LL2/i0;->f()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string p2, "message"

    .line 8
    .line 9
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    instance-of p2, p1, Ljava/lang/String;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    check-cast p1, Ljava/lang/String;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    if-nez p1, :cond_1

    .line 22
    .line 23
    const-string p1, ""

    .line 24
    .line 25
    :cond_1
    invoke-static {p1}, LL1/g;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/mindcloudgo/go/OdinCaptureService;->l:Ljava/lang/String;

    .line 30
    .line 31
    const/16 p2, 0x3ea

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-static {p0, p1, v0}, LL1/g;->o(Landroid/content/Context;Ljava/lang/String;Z)Landroid/app/Notification;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0, p2, p1}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    .line 39
    .line 40
    .line 41
    iput-boolean v0, p0, Lcom/mindcloudgo/go/OdinCaptureService;->m:Z

    .line 42
    .line 43
    iput p3, p0, Lcom/mindcloudgo/go/OdinCaptureService;->n:I

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/mindcloudgo/go/OdinCaptureService;->b()V

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x2

    .line 49
    return p1
.end method
