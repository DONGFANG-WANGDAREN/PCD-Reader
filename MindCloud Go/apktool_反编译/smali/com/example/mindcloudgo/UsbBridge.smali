.class public final Lcom/example/mindcloudgo/UsbBridge;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# static fields
.field private static final ACTION_USB_PERMISSION:Ljava/lang/String; = "com.example.mindcloudgo.USB_PERMISSION"

.field public static final INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

.field private static final LOCK:Ljava/lang/Object;

.field private static final TAG:Ljava/lang/String; = "OdinUsb"

.field private static sActivity:Landroid/app/Activity;

.field private static sConnection:Landroid/hardware/usb/UsbDeviceConnection;

.field private static sContext:Landroid/content/Context;

.field private static sDenied:Z

.field private static sGeneration:J

.field private static sNativeReady:Z

.field private static sOpenDevice:Landroid/hardware/usb/UsbDevice;

.field private static sPendingConnection:Landroid/hardware/usb/UsbDeviceConnection;

.field private static sPendingDevice:Landroid/hardware/usb/UsbDevice;

.field private static final sReceiver:LP1/a;

.field private static sReceiverRegistered:Z

.field private static sRequestingPermission:Z

.field private static sUsbManager:Landroid/hardware/usb/UsbManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/example/mindcloudgo/UsbBridge;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/example/mindcloudgo/UsbBridge;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 14
    .line 15
    new-instance v0, LP1/a;

    .line 16
    .line 17
    invoke-direct {v0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/example/mindcloudgo/UsbBridge;->sReceiver:LP1/a;

    .line 21
    .line 22
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(LK3/r;Landroid/hardware/usb/UsbDevice;Landroid/app/PendingIntent;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/example/mindcloudgo/UsbBridge;->requestPermission$lambda$2(LK3/r;Landroid/hardware/usb/UsbDevice;Landroid/app/PendingIntent;)V

    return-void
.end method

.method public static final synthetic access$getLOCK$p()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getSOpenDevice$p()Landroid/hardware/usb/UsbDevice;
    .locals 1

    .line 1
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->sOpenDevice:Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getSPendingDevice$p()Landroid/hardware/usb/UsbDevice;
    .locals 1

    .line 1
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->sPendingDevice:Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$handleDetachLocked(Lcom/example/mindcloudgo/UsbBridge;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/example/mindcloudgo/UsbBridge;->handleDetachLocked()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$nativeOnUsbPermissionDenied()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/example/mindcloudgo/UsbBridge;->nativeOnUsbPermissionDenied()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$openDeviceLocked(Lcom/example/mindcloudgo/UsbBridge;Landroid/hardware/usb/UsbDevice;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/example/mindcloudgo/UsbBridge;->openDeviceLocked(Landroid/hardware/usb/UsbDevice;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$scanAndOpen(Lcom/example/mindcloudgo/UsbBridge;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/example/mindcloudgo/UsbBridge;->scanAndOpen()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setSDenied$p(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/example/mindcloudgo/UsbBridge;->sDenied:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setSRequestingPermission$p(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/example/mindcloudgo/UsbBridge;->sRequestingPermission:Z

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic b()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/example/mindcloudgo/UsbBridge;->requestPermissionFromNative$lambda$2()V

    return-void
.end method

.method private final findUsbDeviceLocked()Landroid/hardware/usb/UsbDevice;
    .locals 2

    .line 1
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->sUsbManager:Landroid/hardware/usb/UsbManager;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "<get-values>(...)"

    .line 17
    .line 18
    invoke-static {v0, v1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lx3/g;->s(Ljava/util/Collection;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/hardware/usb/UsbDevice;

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 29
    return-object v0
.end method

.method private final handleDetachLocked()V
    .locals 4

    .line 1
    sget-wide v0, Lcom/example/mindcloudgo/UsbBridge;->sGeneration:J

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    add-long/2addr v0, v2

    .line 6
    sput-wide v0, Lcom/example/mindcloudgo/UsbBridge;->sGeneration:J

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    sput-boolean v0, Lcom/example/mindcloudgo/UsbBridge;->sDenied:Z

    .line 10
    .line 11
    sput-boolean v0, Lcom/example/mindcloudgo/UsbBridge;->sRequestingPermission:Z

    .line 12
    .line 13
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->sPendingConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    :try_start_0
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDeviceConnection;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    :catch_0
    sput-object v1, Lcom/example/mindcloudgo/UsbBridge;->sPendingConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 22
    .line 23
    sput-object v1, Lcom/example/mindcloudgo/UsbBridge;->sPendingDevice:Landroid/hardware/usb/UsbDevice;

    .line 24
    .line 25
    :cond_0
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->sConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-static {}, Lcom/example/mindcloudgo/UsbBridge;->nativeOnUsbDeviceDetached()V

    .line 30
    .line 31
    .line 32
    :try_start_1
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDeviceConnection;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 33
    .line 34
    .line 35
    :catch_1
    sput-object v1, Lcom/example/mindcloudgo/UsbBridge;->sConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 36
    .line 37
    sput-object v1, Lcom/example/mindcloudgo/UsbBridge;->sOpenDevice:Landroid/hardware/usb/UsbDevice;

    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public static final init()V
    .locals 7

    .line 1
    const-string v0, "native ready, delivering pending fd="

    .line 2
    .line 3
    sget-object v1, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    const/4 v2, 0x1

    .line 7
    :try_start_0
    sput-boolean v2, Lcom/example/mindcloudgo/UsbBridge;->sNativeReady:Z

    .line 8
    .line 9
    sget-object v2, Lcom/example/mindcloudgo/UsbBridge;->sPendingConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 10
    .line 11
    sget-object v3, Lcom/example/mindcloudgo/UsbBridge;->sPendingDevice:Landroid/hardware/usb/UsbDevice;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    sput-object v2, Lcom/example/mindcloudgo/UsbBridge;->sConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 18
    .line 19
    sput-object v3, Lcom/example/mindcloudgo/UsbBridge;->sOpenDevice:Landroid/hardware/usb/UsbDevice;

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    sput-object v4, Lcom/example/mindcloudgo/UsbBridge;->sPendingConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 23
    .line 24
    sput-object v4, Lcom/example/mindcloudgo/UsbBridge;->sPendingDevice:Landroid/hardware/usb/UsbDevice;

    .line 25
    .line 26
    const-string v4, "OdinUsb"

    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDeviceConnection;->getFileDescriptor()I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    new-instance v6, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v4, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDeviceConnection;->getFileDescriptor()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-virtual {v3}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    invoke-virtual {v3}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    invoke-static {v0, v2, v3}, Lcom/example/mindcloudgo/UsbBridge;->nativeOnUsbDeviceReady(III)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    :goto_0
    monitor-exit v1

    .line 66
    return-void

    .line 67
    :goto_1
    monitor-exit v1

    .line 68
    throw v0
.end method

.method private static final native nativeOnUsbDeviceDetached()V
.end method

.method private static final native nativeOnUsbDeviceReady(III)V
.end method

.method private static final native nativeOnUsbPermissionDenied()V
.end method

.method public static final onActivityCreated(Landroid/app/Activity;)V
    .locals 3

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p0, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sput-object p0, Lcom/example/mindcloudgo/UsbBridge;->sActivity:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sput-object v1, Lcom/example/mindcloudgo/UsbBridge;->sContext:Landroid/content/Context;

    .line 16
    .line 17
    const-string v1, "usb"

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "null cannot be cast to non-null type android.hardware.usb.UsbManager"

    .line 24
    .line 25
    invoke-static {v1, v2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast v1, Landroid/hardware/usb/UsbManager;

    .line 29
    .line 30
    sput-object v1, Lcom/example/mindcloudgo/UsbBridge;->sUsbManager:Landroid/hardware/usb/UsbManager;

    .line 31
    .line 32
    sget-object v1, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Lcom/example/mindcloudgo/UsbBridge;->registerReceiverLocked(Landroid/app/Activity;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit v0

    .line 38
    invoke-direct {v1}, Lcom/example/mindcloudgo/UsbBridge;->scanAndOpen()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    monitor-exit v0

    .line 44
    throw p0
.end method

.method public static final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 2

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p0, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sget-object v1, Lcom/example/mindcloudgo/UsbBridge;->sActivity:Landroid/app/Activity;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    if-eq v1, p0, :cond_0

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :try_start_1
    sput-object p0, Lcom/example/mindcloudgo/UsbBridge;->sActivity:Landroid/app/Activity;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    .line 18
    monitor-exit v0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    monitor-exit v0

    .line 22
    throw p0
.end method

.method public static final onNewIntent(Landroid/app/Activity;)V
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p0, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sput-object p0, Lcom/example/mindcloudgo/UsbBridge;->sActivity:Landroid/app/Activity;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    sget-object p0, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/example/mindcloudgo/UsbBridge;->scanAndOpen()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    monitor-exit v0

    .line 20
    throw p0
.end method

.method public static final onResume(Landroid/app/Activity;)V
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p0, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sput-object p0, Lcom/example/mindcloudgo/UsbBridge;->sActivity:Landroid/app/Activity;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    sget-object p0, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/example/mindcloudgo/UsbBridge;->scanAndOpen()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    monitor-exit v0

    .line 20
    throw p0
.end method

.method private final openDeviceLocked(Landroid/hardware/usb/UsbDevice;)V
    .locals 7

    .line 1
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->sConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->sPendingConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_0
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->sUsbManager:Landroid/hardware/usb/UsbManager;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :cond_1
    invoke-virtual {v0, p1}, Landroid/hardware/usb/UsbManager;->openDevice(Landroid/hardware/usb/UsbDevice;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "OdinUsb"

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v2, "openDevice failed for "

    .line 32
    .line 33
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p1, "\uff08\u63a5\u53e3\u53ef\u80fd\u88ab\u5360\u7528\uff09"

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lcom/example/mindcloudgo/UsbBridge;->nativeOnUsbPermissionDenied()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    const/4 v2, 0x0

    .line 56
    sput-boolean v2, Lcom/example/mindcloudgo/UsbBridge;->sRequestingPermission:Z

    .line 57
    .line 58
    sput-boolean v2, Lcom/example/mindcloudgo/UsbBridge;->sDenied:Z

    .line 59
    .line 60
    sget-wide v2, Lcom/example/mindcloudgo/UsbBridge;->sGeneration:J

    .line 61
    .line 62
    const-wide/16 v4, 0x1

    .line 63
    .line 64
    add-long/2addr v2, v4

    .line 65
    sput-wide v2, Lcom/example/mindcloudgo/UsbBridge;->sGeneration:J

    .line 66
    .line 67
    sget-boolean v2, Lcom/example/mindcloudgo/UsbBridge;->sNativeReady:Z

    .line 68
    .line 69
    if-eqz v2, :cond_3

    .line 70
    .line 71
    sput-object v0, Lcom/example/mindcloudgo/UsbBridge;->sConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 72
    .line 73
    sput-object p1, Lcom/example/mindcloudgo/UsbBridge;->sOpenDevice:Landroid/hardware/usb/UsbDevice;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDeviceConnection;->getFileDescriptor()I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    new-instance v5, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    const-string v6, "device ready: fd="

    .line 98
    .line 99
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string v2, " vid=0x"

    .line 106
    .line 107
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v2, " pid=0x"

    .line 114
    .line 115
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDeviceConnection;->getFileDescriptor()I

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    invoke-static {v0, v1, p1}, Lcom/example/mindcloudgo/UsbBridge;->nativeOnUsbDeviceReady(III)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :cond_3
    sput-object v0, Lcom/example/mindcloudgo/UsbBridge;->sPendingConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 145
    .line 146
    sput-object p1, Lcom/example/mindcloudgo/UsbBridge;->sPendingDevice:Landroid/hardware/usb/UsbDevice;

    .line 147
    .line 148
    const-string p1, "device opened before native ready; pending delivery"

    .line 149
    .line 150
    invoke-static {v1, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    :cond_4
    :goto_0
    return-void
.end method

.method private final registerReceiverLocked(Landroid/app/Activity;)V
    .locals 3

    .line 1
    sget-boolean v0, Lcom/example/mindcloudgo/UsbBridge;->sReceiverRegistered:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 7
    .line 8
    const-string v1, "com.example.mindcloudgo.USB_PERMISSION"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "android.hardware.usb.action.USB_DEVICE_DETACHED"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "android.hardware.usb.action.USB_DEVICE_ATTACHED"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v2, 0x21

    .line 26
    .line 27
    if-lt v1, v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    sget-object v1, Lcom/example/mindcloudgo/UsbBridge;->sReceiver:LP1/a;

    .line 34
    .line 35
    invoke-static {p1, v1, v0}, LL2/l;->v(Landroid/content/Context;LP1/a;Landroid/content/IntentFilter;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sget-object v1, Lcom/example/mindcloudgo/UsbBridge;->sReceiver:LP1/a;

    .line 44
    .line 45
    invoke-virtual {p1, v1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    :goto_0
    const/4 p1, 0x1

    .line 49
    sput-boolean p1, Lcom/example/mindcloudgo/UsbBridge;->sReceiverRegistered:Z

    .line 50
    .line 51
    return-void
.end method

.method private final requestPermission(Landroid/hardware/usb/UsbDevice;)V
    .locals 7

    .line 1
    new-instance v0, LK3/r;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v1

    .line 9
    :try_start_0
    sget-object v2, Lcom/example/mindcloudgo/UsbBridge;->sActivity:Landroid/app/Activity;

    .line 10
    .line 11
    sget-object v3, Lcom/example/mindcloudgo/UsbBridge;->sUsbManager:Landroid/hardware/usb/UsbManager;

    .line 12
    .line 13
    iput-object v3, v0, LK3/r;->k:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    .line 15
    monitor-exit v1

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    if-eqz v2, :cond_2

    .line 20
    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    new-instance v1, Landroid/content/Intent;

    .line 25
    .line 26
    const-string v3, "com.example.mindcloudgo.USB_PERMISSION"

    .line 27
    .line 28
    invoke-direct {v1, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v1, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v3, "setPackage(...)"

    .line 40
    .line 41
    invoke-static {v1, v3}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 45
    .line 46
    const/16 v5, 0x1f

    .line 47
    .line 48
    if-lt v3, v5, :cond_1

    .line 49
    .line 50
    const/high16 v3, 0xa000000

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/high16 v3, 0x8000000

    .line 54
    .line 55
    :goto_0
    invoke-static {v2, v4, v1, v3}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const-string v3, "OdinUsb"

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    new-instance v5, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    const-string v6, "requesting USB permission for "

    .line 68
    .line 69
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    new-instance v3, LA2/c;

    .line 83
    .line 84
    const/4 v4, 0x2

    .line 85
    invoke-direct {v3, v0, p1, v1, v4}, LA2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_2
    :goto_1
    monitor-enter v1

    .line 93
    :try_start_1
    sput-boolean v4, Lcom/example/mindcloudgo/UsbBridge;->sRequestingPermission:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    .line 95
    monitor-exit v1

    .line 96
    return-void

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    monitor-exit v1

    .line 99
    throw p1

    .line 100
    :catchall_1
    move-exception p1

    .line 101
    monitor-exit v1

    .line 102
    throw p1
.end method

.method private static final requestPermission$lambda$2(LK3/r;Landroid/hardware/usb/UsbDevice;Landroid/app/PendingIntent;)V
    .locals 0

    .line 1
    iget-object p0, p0, LK3/r;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Landroid/hardware/usb/UsbManager;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroid/hardware/usb/UsbManager;->requestPermission(Landroid/hardware/usb/UsbDevice;Landroid/app/PendingIntent;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static final requestPermissionFromNative()V
    .locals 3

    .line 1
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/example/mindcloudgo/UsbBridge;->sActivity:Landroid/app/Activity;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    monitor-enter v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :try_start_1
    sput-boolean v2, Lcom/example/mindcloudgo/UsbBridge;->sRequestingPermission:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    new-instance v0, LL2/D;

    .line 16
    .line 17
    const/4 v2, 0x3

    .line 18
    invoke-direct {v0, v2}, LL2/D;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    monitor-exit v0

    .line 27
    throw v1

    .line 28
    :catchall_1
    move-exception v1

    .line 29
    monitor-exit v0

    .line 30
    throw v1
.end method

.method private static final requestPermissionFromNative$lambda$2()V
    .locals 1

    .line 1
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/example/mindcloudgo/UsbBridge;->scanAndOpen()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final scanAndOpen()V
    .locals 4

    .line 1
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/example/mindcloudgo/UsbBridge;->sUsbManager:Landroid/hardware/usb/UsbManager;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    sget-object v2, Lcom/example/mindcloudgo/UsbBridge;->sConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 11
    .line 12
    if-nez v2, :cond_5

    .line 13
    .line 14
    sget-object v2, Lcom/example/mindcloudgo/UsbBridge;->sPendingConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    sget-object v2, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 20
    .line 21
    invoke-direct {v2}, Lcom/example/mindcloudgo/UsbBridge;->findUsbDeviceLocked()Landroid/hardware/usb/UsbDevice;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    if-nez v3, :cond_2

    .line 26
    .line 27
    const-string v1, "OdinUsb"

    .line 28
    .line 29
    const-string v2, "No USB device found"

    .line 30
    .line 31
    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    .line 34
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception v1

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    :try_start_2
    invoke-virtual {v1, v3}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    invoke-direct {v2, v3}, Lcom/example/mindcloudgo/UsbBridge;->openDeviceLocked(Landroid/hardware/usb/UsbDevice;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    .line 46
    .line 47
    monitor-exit v0

    .line 48
    return-void

    .line 49
    :cond_3
    :try_start_3
    sget-boolean v1, Lcom/example/mindcloudgo/UsbBridge;->sRequestingPermission:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 50
    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    monitor-exit v0

    .line 54
    return-void

    .line 55
    :cond_4
    const/4 v1, 0x1

    .line 56
    :try_start_4
    sput-boolean v1, Lcom/example/mindcloudgo/UsbBridge;->sRequestingPermission:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 57
    .line 58
    monitor-exit v0

    .line 59
    invoke-direct {p0, v3}, Lcom/example/mindcloudgo/UsbBridge;->requestPermission(Landroid/hardware/usb/UsbDevice;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_5
    :goto_0
    monitor-exit v0

    .line 64
    return-void

    .line 65
    :goto_1
    monitor-exit v0

    .line 66
    throw v1
.end method


# virtual methods
.method public final release()V
    .locals 4

    .line 1
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 5
    .line 6
    invoke-direct {v1}, Lcom/example/mindcloudgo/UsbBridge;->handleDetachLocked()V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    sput-boolean v1, Lcom/example/mindcloudgo/UsbBridge;->sNativeReady:Z

    .line 11
    .line 12
    sget-boolean v2, Lcom/example/mindcloudgo/UsbBridge;->sReceiverRegistered:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    :try_start_1
    sget-object v2, Lcom/example/mindcloudgo/UsbBridge;->sContext:Landroid/content/Context;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    sget-object v3, Lcom/example/mindcloudgo/UsbBridge;->sReceiver:LP1/a;

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    goto :goto_1

    .line 28
    :catch_0
    :cond_0
    :goto_0
    :try_start_2
    sput-boolean v1, Lcom/example/mindcloudgo/UsbBridge;->sReceiverRegistered:Z

    .line 29
    .line 30
    :cond_1
    const/4 v1, 0x0

    .line 31
    sput-object v1, Lcom/example/mindcloudgo/UsbBridge;->sActivity:Landroid/app/Activity;

    .line 32
    .line 33
    sput-object v1, Lcom/example/mindcloudgo/UsbBridge;->sUsbManager:Landroid/hardware/usb/UsbManager;

    .line 34
    .line 35
    sput-object v1, Lcom/example/mindcloudgo/UsbBridge;->sContext:Landroid/content/Context;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    .line 37
    monitor-exit v0

    .line 38
    return-void

    .line 39
    :goto_1
    monitor-exit v0

    .line 40
    throw v1
.end method

.method public final snapshot()Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->LOCK:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/example/mindcloudgo/UsbBridge;->sOpenDevice:Landroid/hardware/usb/UsbDevice;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    sget-object v1, Lcom/example/mindcloudgo/UsbBridge;->sPendingDevice:Landroid/hardware/usb/UsbDevice;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    goto :goto_2

    .line 13
    :cond_0
    :goto_0
    const-string v2, "key"

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget-wide v3, Lcom/example/mindcloudgo/UsbBridge;->sGeneration:J

    .line 22
    .line 23
    new-instance v5, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, ":"

    .line 32
    .line 33
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    :cond_1
    const-string v1, ""

    .line 46
    .line 47
    :cond_2
    new-instance v3, Lw3/c;

    .line 48
    .line 49
    invoke-direct {v3, v2, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const-string v1, "present"

    .line 53
    .line 54
    sget-object v2, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 55
    .line 56
    invoke-direct {v2}, Lcom/example/mindcloudgo/UsbBridge;->findUsbDeviceLocked()Landroid/hardware/usb/UsbDevice;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-eqz v2, :cond_3

    .line 61
    .line 62
    const/4 v2, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    const/4 v2, 0x0

    .line 65
    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    new-instance v4, Lw3/c;

    .line 70
    .line 71
    invoke-direct {v4, v1, v2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const-string v1, "permissionDenied"

    .line 75
    .line 76
    sget-boolean v2, Lcom/example/mindcloudgo/UsbBridge;->sDenied:Z

    .line 77
    .line 78
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    new-instance v5, Lw3/c;

    .line 83
    .line 84
    invoke-direct {v5, v1, v2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    filled-new-array {v3, v4, v5}, [Lw3/c;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 92
    .line 93
    .line 94
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    monitor-exit v0

    .line 96
    return-object v1

    .line 97
    :goto_2
    monitor-exit v0

    .line 98
    throw v1
.end method
