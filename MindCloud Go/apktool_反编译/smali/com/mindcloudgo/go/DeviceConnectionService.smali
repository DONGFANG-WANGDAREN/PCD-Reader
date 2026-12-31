.class public final Lcom/mindcloudgo/go/DeviceConnectionService;
.super Landroid/app/Service;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public final onCreate()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x1a

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    invoke-static {}, LA2/a;->k()V

    .line 11
    .line 12
    .line 13
    invoke-static {}, LA2/a;->b()Landroid/app/NotificationChannel;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, LA2/a;->x(Landroid/app/NotificationChannel;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, LA2/a;->C(Landroid/app/NotificationChannel;)V

    .line 21
    .line 22
    .line 23
    const-class v1, Landroid/app/NotificationManager;

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Landroid/app/NotificationManager;

    .line 30
    .line 31
    invoke-static {v1, v0}, LL2/l;->u(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1, p2}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/high16 p2, 0xc000000

    .line 14
    .line 15
    const/4 p3, 0x0

    .line 16
    invoke-static {p0, p3, p1, p2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Ls/c;

    .line 21
    .line 22
    const-string p3, "device_connection_channel"

    .line 23
    .line 24
    invoke-direct {p2, p0, p3}, Ls/c;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string p3, "\u8bbe\u5907\u8fde\u63a5\u4e2d"

    .line 28
    .line 29
    invoke-static {p3}, Ls/c;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    iput-object p3, p2, Ls/c;->e:Ljava/lang/CharSequence;

    .line 34
    .line 35
    const-string p3, "\u6b63\u5728\u4e0e\u626b\u63cf\u8bbe\u5907\u4fdd\u6301\u8fde\u63a5..."

    .line 36
    .line 37
    invoke-static {p3}, Ls/c;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    iput-object p3, p2, Ls/c;->f:Ljava/lang/CharSequence;

    .line 42
    .line 43
    const p3, 0x1080042

    .line 44
    .line 45
    .line 46
    iget-object v0, p2, Ls/c;->p:Landroid/app/Notification;

    .line 47
    .line 48
    iput p3, v0, Landroid/app/Notification;->icon:I

    .line 49
    .line 50
    const/4 p3, 0x2

    .line 51
    const/4 v0, 0x1

    .line 52
    invoke-virtual {p2, p3, v0}, Ls/c;->c(IZ)V

    .line 53
    .line 54
    .line 55
    iput-object p1, p2, Ls/c;->g:Landroid/app/PendingIntent;

    .line 56
    .line 57
    invoke-virtual {p2}, Ls/c;->a()Landroid/app/Notification;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-string p2, "build(...)"

    .line 62
    .line 63
    invoke-static {p1, p2}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const/16 p2, 0x3e9

    .line 67
    .line 68
    invoke-virtual {p0, p2, p1}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    .line 69
    .line 70
    .line 71
    return v0
.end method
