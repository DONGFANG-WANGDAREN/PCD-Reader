.class public final synthetic LA2/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA2/k;


# instance fields
.field public final synthetic a:LA2/l;

.field public final synthetic b:LM2/f;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(LA2/l;LM2/f;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA2/f;->a:LA2/l;

    iput-object p2, p0, LA2/f;->b:LM2/f;

    iput-object p3, p0, LA2/f;->c:Ljava/lang/String;

    iput-boolean p4, p0, LA2/f;->d:Z

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Z)V
    .locals 9

    .line 1
    iget-object v0, p0, LA2/f;->a:LA2/l;

    .line 2
    .line 3
    iget-object v1, v0, LA2/l;->x:Ljava/util/concurrent/ConcurrentHashMap;

    .line 4
    .line 5
    iget-object v2, v0, LA2/l;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    .line 7
    iget-object v3, p0, LA2/f;->b:LM2/f;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const-string v5, "connect"

    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    const-string p2, "Permission "

    .line 15
    .line 16
    const-string v0, " required for new connection"

    .line 17
    .line 18
    invoke-static {p2, p1, v0}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v3, v5, p1, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    :try_start_0
    iget-object p1, v0, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->getState()I

    .line 29
    .line 30
    .line 31
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    const/16 p2, 0xc

    .line 33
    .line 34
    if-ne p1, p2, :cond_5

    .line 35
    .line 36
    iget-object p1, p0, LA2/f;->c:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const/4 v6, 0x5

    .line 43
    if-eqz p2, :cond_1

    .line 44
    .line 45
    const-string p1, "already connecting"

    .line 46
    .line 47
    invoke-virtual {v0, v6, p1}, LA2/l;->v(ILjava/lang/String;)V

    .line 48
    .line 49
    .line 50
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {v3, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    iget-object p2, v0, LA2/l;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 57
    .line 58
    invoke-virtual {p2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    if-eqz p2, :cond_2

    .line 63
    .line 64
    const-string p1, "already connected"

    .line 65
    .line 66
    invoke-virtual {v0, v6, p1}, LA2/l;->v(ILjava/lang/String;)V

    .line 67
    .line 68
    .line 69
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-virtual {v3, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_2
    iget-object p2, v0, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 76
    .line 77
    invoke-virtual {p2, p1}, Landroid/bluetooth/BluetoothAdapter;->getRemoteDevice(Ljava/lang/String;)Landroid/bluetooth/BluetoothDevice;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    iget-object v6, v0, LA2/l;->k:Landroid/app/Application;

    .line 82
    .line 83
    iget-object v0, v0, LA2/l;->J:LA2/i;

    .line 84
    .line 85
    const/4 v7, 0x2

    .line 86
    iget-boolean v8, p0, LA2/f;->d:Z

    .line 87
    .line 88
    invoke-virtual {p2, v6, v8, v0, v7}, Landroid/bluetooth/BluetoothDevice;->connectGatt(Landroid/content/Context;ZLandroid/bluetooth/BluetoothGattCallback;I)Landroid/bluetooth/BluetoothGatt;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    if-nez p2, :cond_3

    .line 93
    .line 94
    const-string p1, "device.connectGatt returned null"

    .line 95
    .line 96
    invoke-virtual {v3, v5, p1, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_3
    invoke-virtual {v2, p1, p2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    if-eqz v8, :cond_4

    .line 104
    .line 105
    invoke-virtual {v1, p1, p2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_4
    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    :goto_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 113
    .line 114
    invoke-virtual {v3, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :catch_0
    :cond_5
    const-string p1, "Bluetooth must be turned on"

    .line 119
    .line 120
    invoke-virtual {v3, v5, p1, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method
