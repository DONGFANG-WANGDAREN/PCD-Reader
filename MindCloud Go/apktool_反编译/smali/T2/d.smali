.class public final LT2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/h;
.implements Lh3/n;
.implements LW2/u;
.implements LX3/d;
.implements LZ/g;


# static fields
.field public static n:LT2/d;


# instance fields
.field public final synthetic k:I

.field public l:Ljava/lang/Object;

.field public m:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    iput p1, p0, LT2/d;->k:I

    sparse-switch p1, :sswitch_data_0

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    new-instance p1, Ljava/io/ByteArrayOutputStream;

    const/16 v0, 0x200

    invoke-direct {p1, v0}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    iput-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 17
    new-instance v0, Ljava/io/DataOutputStream;

    invoke-direct {v0, p1}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    iput-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    return-void

    .line 18
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 20
    sget-object p1, Lb0/b;->b:Lb0/b;

    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    return-void

    .line 21
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    return-void

    .line 23
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    new-instance p1, Landroid/util/LongSparseArray;

    invoke-direct {p1}, Landroid/util/LongSparseArray;-><init>()V

    iput-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 25
    new-instance p1, Ljava/util/PriorityQueue;

    invoke-direct {p1}, Ljava/util/PriorityQueue;-><init>()V

    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    return-void

    .line 26
    :sswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x6 -> :sswitch_3
        0x10 -> :sswitch_2
        0x17 -> :sswitch_1
        0x1a -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LT2/d;->k:I

    iput-object p2, p0, LT2/d;->l:Ljava/lang/Object;

    iput-object p3, p0, LT2/d;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 2
    iput p1, p0, LT2/d;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LB2/b;LL1/g;LO/d;)V
    .locals 0

    const/16 p2, 0x9

    iput p2, p0, LT2/d;->k:I

    .line 48
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 49
    iput-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 50
    iput-object p3, p0, LT2/d;->m:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LQ2/b;LQ2/d;)V
    .locals 1

    const/16 v0, 0xd

    iput v0, p0, LT2/d;->k:I

    const-string v0, "manager"

    invoke-static {p2, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 8
    iput-object p2, p0, LT2/d;->m:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    iput p2, p0, LT2/d;->k:I

    sparse-switch p2, :sswitch_data_0

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    .line 36
    const-string p2, "wifi"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/net/wifi/WifiManager;

    iput-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    return-void

    .line 37
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    return-void

    .line 39
    :sswitch_1
    new-instance p2, LU0/e;

    const/4 v0, 0x1

    invoke-direct {p2, v0}, LU0/e;-><init>(I)V

    invoke-direct {p0, p1, p2}, LT2/d;-><init>(Landroid/content/Context;LU0/e;)V

    return-void

    .line 40
    :sswitch_2
    const-string p2, "context"

    invoke-static {p1, p2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x3 -> :sswitch_2
        0x16 -> :sswitch_1
        0x1d -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(Landroid/content/Context;IZ)V
    .locals 0

    .line 3
    iput p2, p0, LT2/d;->k:I

    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LL1/b;)V
    .locals 2

    const/4 v0, 0x7

    iput v0, p0, LT2/d;->k:I

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    .line 30
    new-instance v0, Ls/c;

    const-string v1, "geolocator_channel_01"

    invoke-direct {v0, p1, v1}, Ls/c;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const/4 p1, 0x1

    .line 31
    iput p1, v0, Ls/c;->h:I

    .line 32
    iput-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 33
    invoke-virtual {p0, p2, p1}, LT2/d;->y(LL1/b;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LU0/e;)V
    .locals 1

    const/16 v0, 0x16

    iput v0, p0, LT2/d;->k:I

    .line 45
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 46
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    .line 47
    iput-object p2, p0, LT2/d;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lb2/g;LN1/c;LL1/g;)V
    .locals 0

    const/16 p2, 0x8

    iput p2, p0, LT2/d;->k:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    .line 11
    iput-object p3, p0, LT2/d;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/media/MediaCodec$CryptoInfo;)V
    .locals 1

    const/16 v0, 0x18

    iput v0, p0, LT2/d;->k:I

    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 52
    iput-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 53
    new-instance p1, Landroid/media/MediaCodec$CryptoInfo$Pattern;

    const/4 v0, 0x0

    invoke-direct {p1, v0, v0}, Landroid/media/MediaCodec$CryptoInfo$Pattern;-><init>(II)V

    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ld4/a;Landroidx/lifecycle/D;LF0/e;)V
    .locals 1

    const/16 v0, 0x19

    iput v0, p0, LT2/d;->k:I

    const-string v0, "store"

    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "defaultCreationExtras"

    invoke-static {p3, p1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 43
    iput-object p2, p0, LT2/d;->l:Ljava/lang/Object;

    .line 44
    iput-object p3, p0, LT2/d;->m:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lg3/b;)V
    .locals 1

    const/16 v0, 0xf

    iput v0, p0, LT2/d;->k:I

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v0, LW2/t;

    invoke-direct {v0}, LW2/t;-><init>()V

    iput-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 14
    iput-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;La/a;LL1/g;)V
    .locals 0

    const/16 p3, 0x1c

    iput p3, p0, LT2/d;->k:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    iput-object p2, p0, LT2/d;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lk/m;)V
    .locals 5

    const/16 v0, 0xb

    iput v0, p0, LT2/d;->k:I

    .line 54
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 55
    iput-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 56
    new-instance v0, LQ/i;

    invoke-direct {v0, p1}, LQ/i;-><init>(Lk/m;)V

    iput-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 57
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 58
    sget-object v0, LQ/a;->b:LQ/a;

    if-nez v0, :cond_1

    .line 59
    sget-object v0, LQ/a;->a:Ljava/lang/Object;

    monitor-enter v0

    .line 60
    :try_start_0
    sget-object v1, LQ/a;->b:LQ/a;

    if-nez v1, :cond_0

    .line 61
    new-instance v1, LQ/a;

    .line 62
    invoke-direct {v1}, Landroid/text/Editable$Factory;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 63
    :try_start_1
    const-string v2, "android.text.DynamicLayout$ChangeWatcher"

    .line 64
    const-class v3, LQ/a;

    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v2, v4, v3}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v2

    sput-object v2, LQ/a;->c:Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 65
    :catchall_0
    :try_start_2
    sput-object v1, LQ/a;->b:LQ/a;

    goto :goto_0

    :catchall_1
    move-exception p1

    goto :goto_1

    .line 66
    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1

    .line 67
    :cond_1
    :goto_2
    sget-object v0, LQ/a;->b:LQ/a;

    .line 68
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEditableFactory(Landroid/text/Editable$Factory;)V

    return-void
.end method

.method public static c(LT2/d;ZZ)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz p1, :cond_2

    .line 5
    .line 6
    :try_start_0
    iget-object v2, p0, LT2/d;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v2, Landroid/os/PowerManager$WakeLock;

    .line 9
    .line 10
    if-nez v2, :cond_2

    .line 11
    .line 12
    iget-object v2, p0, LT2/d;->m:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Landroid/content/Context;

    .line 15
    .line 16
    const-string v3, "android.permission.WAKE_LOCK"

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const-string p1, "WakeLockManager"

    .line 25
    .line 26
    const-string p2, "WAKE_LOCK permission not granted, can\'t acquire wake lock for playback"

    .line 27
    .line 28
    invoke-static {p1, p2}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    :try_start_1
    iget-object v2, p0, LT2/d;->m:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v2, Landroid/content/Context;

    .line 38
    .line 39
    const-string v3, "power"

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Landroid/os/PowerManager;

    .line 46
    .line 47
    if-nez v2, :cond_1

    .line 48
    .line 49
    const-string p1, "WakeLockManager"

    .line 50
    .line 51
    const-string p2, "PowerManager is null, therefore not creating the WakeLock."

    .line 52
    .line 53
    invoke-static {p1, p2}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    .line 55
    .line 56
    monitor-exit p0

    .line 57
    return-void

    .line 58
    :cond_1
    :try_start_2
    const-string v3, "ExoPlayer:WakeLockManager"

    .line 59
    .line 60
    invoke-virtual {v2, v1, v3}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    iput-object v2, p0, LT2/d;->l:Ljava/lang/Object;

    .line 65
    .line 66
    invoke-virtual {v2, v0}, Landroid/os/PowerManager$WakeLock;->setReferenceCounted(Z)V

    .line 67
    .line 68
    .line 69
    :cond_2
    iget-object v2, p0, LT2/d;->l:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v2, Landroid/os/PowerManager$WakeLock;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 72
    .line 73
    if-nez v2, :cond_3

    .line 74
    .line 75
    monitor-exit p0

    .line 76
    return-void

    .line 77
    :cond_3
    if-eqz p1, :cond_4

    .line 78
    .line 79
    if-eqz p2, :cond_4

    .line 80
    .line 81
    move v0, v1

    .line 82
    :cond_4
    if-eqz v0, :cond_5

    .line 83
    .line 84
    :try_start_3
    invoke-virtual {v2}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_5
    invoke-virtual {v2}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 89
    .line 90
    .line 91
    :goto_0
    monitor-exit p0

    .line 92
    return-void

    .line 93
    :goto_1
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 94
    throw p1
.end method

.method public static d(LT2/d;Lb0/b;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    iget-object v1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/util/Map$Entry;

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Ljava/util/List;

    .line 44
    .line 45
    invoke-static {p1, v1}, LT2/d;->f(Lb0/b;Ljava/util/List;)Lb0/b;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iget-object v3, p0, LT2/d;->m:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v3, Lb0/b;

    .line 52
    .line 53
    invoke-static {v3, v1}, LT2/d;->f(Lb0/b;Ljava/util/List;)Lb0/b;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v2, v1}, Lb0/b;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_0

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const/4 p0, 0x0

    .line 65
    throw p0

    .line 66
    :cond_1
    new-instance p0, Ljava/lang/ClassCastException;

    .line 67
    .line 68
    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    .line 69
    .line 70
    .line 71
    throw p0

    .line 72
    :cond_2
    iput-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    .line 73
    .line 74
    return-void
.end method

.method public static f(Lb0/b;Ljava/util/List;)Lb0/b;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    iget-object p0, p0, Lb0/b;->a:Ljava/util/Map;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/util/HashSet;

    .line 12
    .line 13
    invoke-direct {v1, p1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_0

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance p0, Lb0/b;

    .line 47
    .line 48
    invoke-direct {p0, v0}, Lb0/b;-><init>(Ljava/util/HashMap;)V

    .line 49
    .line 50
    .line 51
    return-object p0
.end method

.method public static g(Landroid/text/Editable;Landroid/view/KeyEvent;Z)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getMetaState()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Landroid/view/KeyEvent;->metaStateHasNoModifiers(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-static {p0}, Landroid/text/Selection;->getSelectionStart(Ljava/lang/CharSequence;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p0}, Landroid/text/Selection;->getSelectionEnd(Ljava/lang/CharSequence;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, -0x1

    .line 22
    if-eq p1, v2, :cond_6

    .line 23
    .line 24
    if-eq v1, v2, :cond_6

    .line 25
    .line 26
    if-eq p1, v1, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const-class v2, LO/v;

    .line 30
    .line 31
    invoke-interface {p0, p1, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, [LO/v;

    .line 36
    .line 37
    if-eqz v1, :cond_6

    .line 38
    .line 39
    array-length v2, v1

    .line 40
    if-lez v2, :cond_6

    .line 41
    .line 42
    array-length v2, v1

    .line 43
    move v3, v0

    .line 44
    :goto_0
    if-ge v3, v2, :cond_6

    .line 45
    .line 46
    aget-object v4, v1, v3

    .line 47
    .line 48
    invoke-interface {p0, v4}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    invoke-interface {p0, v4}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    if-eq v5, p1, :cond_4

    .line 59
    .line 60
    :cond_2
    if-nez p2, :cond_3

    .line 61
    .line 62
    if-eq v4, p1, :cond_4

    .line 63
    .line 64
    :cond_3
    if-le p1, v5, :cond_5

    .line 65
    .line 66
    if-ge p1, v4, :cond_5

    .line 67
    .line 68
    :cond_4
    invoke-interface {p0, v5, v4}, Landroid/text/Editable;->delete(II)Landroid/text/Editable;

    .line 69
    .line 70
    .line 71
    const/4 p0, 0x1

    .line 72
    return p0

    .line 73
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_6
    :goto_1
    return v0
.end method

.method public static i(I)Ljava/lang/String;
    .locals 3

    .line 1
    and-int/lit16 v0, p0, 0xff

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    shr-int/lit8 v1, p0, 0x8

    .line 8
    .line 9
    and-int/lit16 v1, v1, 0xff

    .line 10
    .line 11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    shr-int/lit8 v2, p0, 0x10

    .line 16
    .line 17
    and-int/lit16 v2, v2, 0xff

    .line 18
    .line 19
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    shr-int/lit8 p0, p0, 0x18

    .line 24
    .line 25
    and-int/lit16 p0, p0, 0xff

    .line 26
    .line 27
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    filled-new-array {v0, v1, v2, p0}, [Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const/4 v0, 0x4

    .line 36
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string v0, "%d.%d.%d.%d"

    .line 41
    .line 42
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method


# virtual methods
.method public a(Landroid/view/KeyEvent;LU/m;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2, v2}, LU/m;->c(Z)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v3, p0, LT2/d;->m:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v3, LW2/t;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getUnicodeChar()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    invoke-virtual {v3, v4}, LW2/t;->a(I)Ljava/lang/Character;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move v1, v2

    .line 31
    :goto_0
    iget-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lg3/b;

    .line 34
    .line 35
    new-instance v4, LE0/a;

    .line 36
    .line 37
    const/4 v5, 0x7

    .line 38
    invoke-direct {v4, v5, p2}, LE0/a;-><init>(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object p2, v0, Lg3/b;->a:LB2/b;

    .line 42
    .line 43
    new-instance v0, Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 46
    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    const-string v1, "keyup"

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    const-string v1, "keydown"

    .line 54
    .line 55
    :goto_1
    const-string v5, "type"

    .line 56
    .line 57
    invoke-virtual {v0, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    const-string v1, "keymap"

    .line 61
    .line 62
    const-string v5, "android"

    .line 63
    .line 64
    invoke-virtual {v0, v1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getFlags()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v5, "flags"

    .line 76
    .line 77
    invoke-virtual {v0, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v2}, Landroid/view/KeyEvent;->getUnicodeChar(I)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const-string v2, "plainCodePoint"

    .line 89
    .line 90
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getUnicodeChar()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const-string v2, "codePoint"

    .line 102
    .line 103
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    const-string v2, "keyCode"

    .line 115
    .line 116
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getScanCode()I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    const-string v2, "scanCode"

    .line 128
    .line 129
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getMetaState()I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    const-string v2, "metaState"

    .line 141
    .line 142
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    const-string v1, "character"

    .line 146
    .line 147
    invoke-virtual {v3}, Ljava/lang/Character;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getSource()I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    const-string v2, "source"

    .line 163
    .line 164
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getDeviceId()I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    const-string v2, "deviceId"

    .line 176
    .line 177
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    const-string v1, "repeatCount"

    .line 189
    .line 190
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    new-instance p1, LE0/a;

    .line 194
    .line 195
    const/16 v1, 0x17

    .line 196
    .line 197
    invoke-direct {p1, v1, v4}, LE0/a;-><init>(ILjava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p2, v0, p1}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 201
    .line 202
    .line 203
    return-void
.end method

.method public b()LZ/h;
    .locals 3

    .line 1
    new-instance v0, LZ/l;

    .line 2
    .line 3
    iget-object v1, p0, LT2/d;->m:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Landroid/content/Context;

    .line 6
    .line 7
    iget-object v2, p0, LT2/d;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, LU0/e;

    .line 10
    .line 11
    invoke-virtual {v2}, LU0/e;->b()LZ/h;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v0, v1, v2}, LZ/l;-><init>(Landroid/content/Context;LZ/h;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public e()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    .line 3
    .line 4
    iput-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method

.method public h(LK0/a;)[B
    .locals 4

    .line 1
    iget-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/io/DataOutputStream;

    .line 4
    .line 5
    iget-object v1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/io/ByteArrayOutputStream;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->reset()V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v2, p1, LK0/a;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v2}, Ljava/io/DataOutputStream;->writeByte(I)V

    .line 19
    .line 20
    .line 21
    iget-object v3, p1, LK0/a;->b:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/io/DataOutputStream;->writeByte(I)V

    .line 27
    .line 28
    .line 29
    iget-wide v2, p1, LK0/a;->c:J

    .line 30
    .line 31
    invoke-virtual {v0, v2, v3}, Ljava/io/DataOutputStream;->writeLong(J)V

    .line 32
    .line 33
    .line 34
    iget-wide v2, p1, LK0/a;->d:J

    .line 35
    .line 36
    invoke-virtual {v0, v2, v3}, Ljava/io/DataOutputStream;->writeLong(J)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p1, LK0/a;->e:[B

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/io/DataOutputStream;->flush()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 48
    .line 49
    .line 50
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    return-object p1

    .line 52
    :catch_0
    move-exception p1

    .line 53
    new-instance v0, Ljava/lang/RuntimeException;

    .line 54
    .line 55
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    throw v0
.end method

.method public j(Ljava/lang/Class;Ljava/lang/String;)Landroidx/lifecycle/C;
    .locals 0

    .line 1
    const-string p1, "key"

    .line 2
    .line 3
    invoke-static {p2, p1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    throw p1
.end method

.method public k(LU/p;LU/d;)Ld0/e;
    .locals 7

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p1, LU/p;->G:I

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v2, 0x1d

    .line 12
    .line 13
    if-lt v1, v2, :cond_b

    .line 14
    .line 15
    const/4 v2, -0x1

    .line 16
    if-ne v0, v2, :cond_0

    .line 17
    .line 18
    goto/16 :goto_4

    .line 19
    .line 20
    :cond_0
    iget-object v2, p0, LT2/d;->m:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v2, Landroid/content/Context;

    .line 23
    .line 24
    iget-object v3, p0, LT2/d;->l:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v3, Ljava/lang/Boolean;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x1

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    if-eqz v2, :cond_3

    .line 38
    .line 39
    invoke-static {v2}, LV/i;->j(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const-string v3, "offloadVariableRateSupported"

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Landroid/media/AudioManager;->getParameters(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    const-string v3, "offloadVariableRateSupported=1"

    .line 52
    .line 53
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_2

    .line 58
    .line 59
    move v2, v5

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    move v2, v4

    .line 62
    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iput-object v2, p0, LT2/d;->l:Ljava/lang/Object;

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 70
    .line 71
    iput-object v2, p0, LT2/d;->l:Ljava/lang/Object;

    .line 72
    .line 73
    :goto_1
    iget-object v2, p0, LT2/d;->l:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v2, Ljava/lang/Boolean;

    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    :goto_2
    iget-object v3, p1, LU/p;->n:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    iget-object v6, p1, LU/p;->k:Ljava/lang/String;

    .line 87
    .line 88
    invoke-static {v3, v6}, LU/G;->c(Ljava/lang/String;Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_a

    .line 93
    .line 94
    invoke-static {v3}, LX/G;->q(I)I

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-ge v1, v6, :cond_4

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_4
    iget p1, p1, LU/p;->F:I

    .line 102
    .line 103
    invoke-static {p1}, LX/G;->r(I)I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-nez p1, :cond_5

    .line 108
    .line 109
    sget-object p1, Ld0/e;->d:Ld0/e;

    .line 110
    .line 111
    return-object p1

    .line 112
    :cond_5
    :try_start_0
    new-instance v6, Landroid/media/AudioFormat$Builder;

    .line 113
    .line 114
    invoke-direct {v6}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v6, v0}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v0, p1}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1, v3}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 130
    .line 131
    .line 132
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 133
    const/16 v0, 0x1f

    .line 134
    .line 135
    if-lt v1, v0, :cond_8

    .line 136
    .line 137
    invoke-virtual {p2}, LU/d;->a()Landroid/media/AudioAttributes;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    invoke-static {p1, p2}, Lc0/j;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-nez p1, :cond_6

    .line 146
    .line 147
    sget-object p1, Ld0/e;->d:Ld0/e;

    .line 148
    .line 149
    return-object p1

    .line 150
    :cond_6
    new-instance p2, LT0/f;

    .line 151
    .line 152
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 153
    .line 154
    .line 155
    const/16 v0, 0x20

    .line 156
    .line 157
    if-le v1, v0, :cond_7

    .line 158
    .line 159
    const/4 v0, 0x2

    .line 160
    if-ne p1, v0, :cond_7

    .line 161
    .line 162
    move v4, v5

    .line 163
    :cond_7
    iput-boolean v5, p2, LT0/f;->a:Z

    .line 164
    .line 165
    iput-boolean v4, p2, LT0/f;->b:Z

    .line 166
    .line 167
    iput-boolean v2, p2, LT0/f;->c:Z

    .line 168
    .line 169
    invoke-virtual {p2}, LT0/f;->a()Ld0/e;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    return-object p1

    .line 174
    :cond_8
    invoke-virtual {p2}, LU/d;->a()Landroid/media/AudioAttributes;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    invoke-static {p1, p2}, LI1/a;->C(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-nez p1, :cond_9

    .line 183
    .line 184
    sget-object p1, Ld0/e;->d:Ld0/e;

    .line 185
    .line 186
    return-object p1

    .line 187
    :cond_9
    new-instance p1, LT0/f;

    .line 188
    .line 189
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 190
    .line 191
    .line 192
    iput-boolean v5, p1, LT0/f;->a:Z

    .line 193
    .line 194
    iput-boolean v2, p1, LT0/f;->c:Z

    .line 195
    .line 196
    invoke-virtual {p1}, LT0/f;->a()Ld0/e;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    return-object p1

    .line 201
    :catch_0
    sget-object p1, Ld0/e;->d:Ld0/e;

    .line 202
    .line 203
    return-object p1

    .line 204
    :cond_a
    :goto_3
    sget-object p1, Ld0/e;->d:Ld0/e;

    .line 205
    .line 206
    return-object p1

    .line 207
    :cond_b
    :goto_4
    sget-object p1, Ld0/e;->d:Ld0/e;

    .line 208
    .line 209
    return-object p1
.end method

.method public declared-synchronized l()Ljava/util/Map;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v0, Ljava/util/Map;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    iget-object v1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    iget-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Ljava/util/Map;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return-object v0

    .line 32
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw v0
.end method

.method public m()Landroid/net/wifi/WifiConfiguration;
    .locals 4

    .line 1
    iget-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/net/wifi/WifiManager;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const-string v3, "getWifiApConfiguration"

    .line 11
    .line 12
    invoke-virtual {v2, v3, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/net/wifi/WifiConfiguration;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    return-object v0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    const-class v2, LT2/d;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/Class;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-string v3, ""

    .line 31
    .line 32
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 33
    .line 34
    .line 35
    return-object v1
.end method

.method public n()LT2/b;
    .locals 4

    .line 1
    iget-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/net/wifi/WifiManager;

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "getWifiApState"

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/16 v1, 0xa

    .line 27
    .line 28
    if-lt v0, v1, :cond_0

    .line 29
    .line 30
    add-int/lit8 v0, v0, -0xa

    .line 31
    .line 32
    :cond_0
    const-class v1, LT2/b;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, [LT2/b;

    .line 39
    .line 40
    aget-object v0, v1, v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    return-object v0

    .line 43
    :catch_0
    move-exception v0

    .line 44
    const-class v1, LT2/d;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Class;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const-string v2, ""

    .line 51
    .line 52
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 53
    .line 54
    .line 55
    sget-object v0, LT2/b;->o:LT2/b;

    .line 56
    .line 57
    return-object v0
.end method

.method public o(LX3/e;Lz3/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, LT2/d;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    instance-of v0, p2, LX3/m;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p2

    .line 11
    check-cast v0, LX3/m;

    .line 12
    .line 13
    iget v1, v0, LX3/m;->o:I

    .line 14
    .line 15
    const/high16 v2, -0x80000000

    .line 16
    .line 17
    and-int v3, v1, v2

    .line 18
    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    sub-int/2addr v1, v2

    .line 22
    iput v1, v0, LX3/m;->o:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, LX3/m;

    .line 26
    .line 27
    invoke-direct {v0, p0, p2}, LX3/m;-><init>(LT2/d;Lz3/c;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object p2, v0, LX3/m;->n:Ljava/lang/Object;

    .line 31
    .line 32
    sget-object v1, LA3/a;->k:LA3/a;

    .line 33
    .line 34
    iget v2, v0, LX3/m;->o:I

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget-object p1, v0, LX3/m;->q:Lp3/m;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch LY3/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :catch_0
    move-exception p2

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_2
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object p2, p0, LT2/d;->l:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p2, LT2/d;

    .line 63
    .line 64
    new-instance v2, Lp3/m;

    .line 65
    .line 66
    iget-object v4, p0, LT2/d;->m:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v4, LK/o;

    .line 69
    .line 70
    invoke-direct {v2, v4, p1}, Lp3/m;-><init>(LK/o;LX3/e;)V

    .line 71
    .line 72
    .line 73
    :try_start_1
    iput-object v2, v0, LX3/m;->q:Lp3/m;

    .line 74
    .line 75
    iput v3, v0, LX3/m;->o:I

    .line 76
    .line 77
    invoke-virtual {p2, v2, v0}, LT2/d;->o(LX3/e;Lz3/c;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1
    :try_end_1
    .catch LY3/a; {:try_start_1 .. :try_end_1} :catch_1

    .line 81
    if-ne p1, v1, :cond_3

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :catch_1
    move-exception p2

    .line 85
    move-object p1, v2

    .line 86
    :goto_1
    iget-object v0, p2, LY3/a;->k:Ljava/lang/Object;

    .line 87
    .line 88
    if-ne v0, p1, :cond_4

    .line 89
    .line 90
    :cond_3
    :goto_2
    sget-object v1, Lw3/h;->a:Lw3/h;

    .line 91
    .line 92
    :goto_3
    return-object v1

    .line 93
    :cond_4
    throw p2

    .line 94
    :pswitch_0
    new-instance v0, LK3/o;

    .line 95
    .line 96
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 97
    .line 98
    .line 99
    iget-object v1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v1, LT2/d;

    .line 102
    .line 103
    new-instance v2, LX3/l;

    .line 104
    .line 105
    iget-object v3, p0, LT2/d;->m:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v3, LK/p;

    .line 108
    .line 109
    invoke-direct {v2, v0, p1, v3}, LX3/l;-><init>(LK3/o;LX3/e;LK/p;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, v2, p2}, LT2/d;->o(LX3/e;Lz3/c;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    sget-object p2, LA3/a;->k:LA3/a;

    .line 117
    .line 118
    if-ne p1, p2, :cond_5

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_5
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 122
    .line 123
    :goto_4
    return-object p1

    .line 124
    :pswitch_1
    instance-of v0, p2, LX3/j;

    .line 125
    .line 126
    if-eqz v0, :cond_6

    .line 127
    .line 128
    move-object v0, p2

    .line 129
    check-cast v0, LX3/j;

    .line 130
    .line 131
    iget v1, v0, LX3/j;->o:I

    .line 132
    .line 133
    const/high16 v2, -0x80000000

    .line 134
    .line 135
    and-int v3, v1, v2

    .line 136
    .line 137
    if-eqz v3, :cond_6

    .line 138
    .line 139
    sub-int/2addr v1, v2

    .line 140
    iput v1, v0, LX3/j;->o:I

    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_6
    new-instance v0, LX3/j;

    .line 144
    .line 145
    invoke-direct {v0, p0, p2}, LX3/j;-><init>(LT2/d;Lz3/c;)V

    .line 146
    .line 147
    .line 148
    :goto_5
    iget-object p2, v0, LX3/j;->n:Ljava/lang/Object;

    .line 149
    .line 150
    sget-object v1, LA3/a;->k:LA3/a;

    .line 151
    .line 152
    iget v2, v0, LX3/j;->o:I

    .line 153
    .line 154
    const/4 v3, 0x2

    .line 155
    const/4 v4, 0x1

    .line 156
    if-eqz v2, :cond_9

    .line 157
    .line 158
    if-eq v2, v4, :cond_8

    .line 159
    .line 160
    if-ne v2, v3, :cond_7

    .line 161
    .line 162
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    goto :goto_7

    .line 166
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 167
    .line 168
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 169
    .line 170
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw p1

    .line 174
    :cond_8
    iget-object p1, v0, LX3/j;->s:LY3/l;

    .line 175
    .line 176
    iget-object v2, v0, LX3/j;->r:LX3/e;

    .line 177
    .line 178
    iget-object v4, v0, LX3/j;->q:LT2/d;

    .line 179
    .line 180
    :try_start_2
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 181
    .line 182
    .line 183
    goto :goto_6

    .line 184
    :catchall_0
    move-exception p2

    .line 185
    goto :goto_9

    .line 186
    :cond_9
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    new-instance p2, LY3/l;

    .line 190
    .line 191
    iget-object v2, v0, LB3/c;->l:Lz3/h;

    .line 192
    .line 193
    invoke-static {v2}, LK3/i;->b(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    invoke-direct {p2, p1, v2}, LY3/l;-><init>(LX3/e;Lz3/h;)V

    .line 197
    .line 198
    .line 199
    :try_start_3
    iget-object v2, p0, LT2/d;->l:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast v2, LK/n;

    .line 202
    .line 203
    iput-object p0, v0, LX3/j;->q:LT2/d;

    .line 204
    .line 205
    iput-object p1, v0, LX3/j;->r:LX3/e;

    .line 206
    .line 207
    iput-object p2, v0, LX3/j;->s:LY3/l;

    .line 208
    .line 209
    iput v4, v0, LX3/j;->o:I

    .line 210
    .line 211
    invoke-virtual {v2, p2, v0}, LK/n;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 215
    if-ne v2, v1, :cond_a

    .line 216
    .line 217
    goto :goto_8

    .line 218
    :cond_a
    move-object v4, p0

    .line 219
    move-object v2, p1

    .line 220
    move-object p1, p2

    .line 221
    :goto_6
    invoke-virtual {p1}, LB3/c;->g()V

    .line 222
    .line 223
    .line 224
    iget-object p1, v4, LT2/d;->m:Ljava/lang/Object;

    .line 225
    .line 226
    check-cast p1, LX3/d;

    .line 227
    .line 228
    const/4 p2, 0x0

    .line 229
    iput-object p2, v0, LX3/j;->q:LT2/d;

    .line 230
    .line 231
    iput-object p2, v0, LX3/j;->r:LX3/e;

    .line 232
    .line 233
    iput-object p2, v0, LX3/j;->s:LY3/l;

    .line 234
    .line 235
    iput v3, v0, LX3/j;->o:I

    .line 236
    .line 237
    invoke-interface {p1, v2, v0}, LX3/d;->o(LX3/e;Lz3/c;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    if-ne p1, v1, :cond_b

    .line 242
    .line 243
    goto :goto_8

    .line 244
    :cond_b
    :goto_7
    sget-object v1, Lw3/h;->a:Lw3/h;

    .line 245
    .line 246
    :goto_8
    return-object v1

    .line 247
    :catchall_1
    move-exception p1

    .line 248
    move-object v5, p2

    .line 249
    move-object p2, p1

    .line 250
    move-object p1, v5

    .line 251
    :goto_9
    invoke-virtual {p1}, LB3/c;->g()V

    .line 252
    .line 253
    .line 254
    throw p2

    .line 255
    :pswitch_data_0
    .packed-switch 0x13
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCancel()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    .line 3
    .line 4
    return-void
.end method

.method public onMethodCall(Lh3/m;Lh3/o;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget v2, v1, LT2/d;->k:I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    packed-switch v2, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v2, v1, LT2/d;->m:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, LQ2/d;

    .line 15
    .line 16
    iget-object v5, v1, LT2/d;->l:Ljava/lang/Object;

    .line 17
    .line 18
    move-object v6, v5

    .line 19
    check-cast v6, LQ2/b;

    .line 20
    .line 21
    const-string v5, "call"

    .line 22
    .line 23
    invoke-static {v0, v5}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v5, v0, Lh3/m;->b:Ljava/lang/Object;

    .line 27
    .line 28
    iget-object v7, v0, Lh3/m;->a:Ljava/lang/String;

    .line 29
    .line 30
    const-string v8, "method"

    .line 31
    .line 32
    invoke-static {v7, v8}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v8, "WithResult"

    .line 36
    .line 37
    invoke-virtual {v7, v8}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v11

    .line 41
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    const-string v9, "Map arguments expected"

    .line 46
    .line 47
    const-string v12, "dev.fluttercommunity.plus/share/unavailable"

    .line 48
    .line 49
    const-string v10, "subject"

    .line 50
    .line 51
    const-string v13, "text"

    .line 52
    .line 53
    const-string v14, "null cannot be cast to non-null type kotlin.String"

    .line 54
    .line 55
    sparse-switch v8, :sswitch_data_0

    .line 56
    .line 57
    .line 58
    goto/16 :goto_0

    .line 59
    .line 60
    :sswitch_0
    const-string v4, "share"

    .line 61
    .line 62
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-nez v4, :cond_2

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :sswitch_1
    const-string v2, "shareUri"

    .line 71
    .line 72
    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_0

    .line 77
    .line 78
    goto/16 :goto_0

    .line 79
    .line 80
    :cond_0
    instance-of v2, v5, Ljava/util/Map;

    .line 81
    .line 82
    if-eqz v2, :cond_1

    .line 83
    .line 84
    const-string v2, "uri"

    .line 85
    .line 86
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {v0, v14}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    check-cast v0, Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v6, v0, v3, v4}, LQ2/b;->h(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 96
    .line 97
    .line 98
    if-nez v11, :cond_9

    .line 99
    .line 100
    move-object/from16 v0, p2

    .line 101
    .line 102
    check-cast v0, LM2/f;

    .line 103
    .line 104
    invoke-virtual {v0, v3}, LM2/f;->c(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_1

    .line 108
    .line 109
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 110
    .line 111
    invoke-direct {v0, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw v0

    .line 115
    :sswitch_2
    const-string v4, "shareFilesWithResult"

    .line 116
    .line 117
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-nez v4, :cond_6

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :sswitch_3
    const-string v4, "shareWithResult"

    .line 125
    .line 126
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-nez v4, :cond_2

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_2
    instance-of v4, v5, Ljava/util/Map;

    .line 134
    .line 135
    if-eqz v4, :cond_5

    .line 136
    .line 137
    if-eqz v11, :cond_3

    .line 138
    .line 139
    move-object/from16 v4, p2

    .line 140
    .line 141
    check-cast v4, LM2/f;

    .line 142
    .line 143
    invoke-virtual {v2, v4}, LQ2/d;->b(LM2/f;)Z

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    if-nez v2, :cond_3

    .line 148
    .line 149
    goto/16 :goto_1

    .line 150
    .line 151
    :cond_3
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-static {v2, v14}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    check-cast v2, Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v0, v10}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    check-cast v0, Ljava/lang/String;

    .line 165
    .line 166
    invoke-virtual {v6, v2, v0, v11}, LQ2/b;->h(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 167
    .line 168
    .line 169
    if-nez v11, :cond_9

    .line 170
    .line 171
    if-eqz v11, :cond_4

    .line 172
    .line 173
    move-object/from16 v0, p2

    .line 174
    .line 175
    check-cast v0, LM2/f;

    .line 176
    .line 177
    invoke-virtual {v0, v12}, LM2/f;->c(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    goto/16 :goto_1

    .line 181
    .line 182
    :cond_4
    move-object/from16 v0, p2

    .line 183
    .line 184
    check-cast v0, LM2/f;

    .line 185
    .line 186
    invoke-virtual {v0, v3}, LM2/f;->c(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    goto/16 :goto_1

    .line 190
    .line 191
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 192
    .line 193
    invoke-direct {v0, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    throw v0

    .line 197
    :sswitch_4
    const-string v4, "shareFiles"

    .line 198
    .line 199
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    if-nez v4, :cond_6

    .line 204
    .line 205
    :goto_0
    move-object/from16 v0, p2

    .line 206
    .line 207
    check-cast v0, LM2/f;

    .line 208
    .line 209
    invoke-virtual {v0}, LM2/f;->a()V

    .line 210
    .line 211
    .line 212
    goto :goto_1

    .line 213
    :cond_6
    instance-of v4, v5, Ljava/util/Map;

    .line 214
    .line 215
    if-eqz v4, :cond_a

    .line 216
    .line 217
    if-eqz v11, :cond_7

    .line 218
    .line 219
    move-object/from16 v4, p2

    .line 220
    .line 221
    check-cast v4, LM2/f;

    .line 222
    .line 223
    invoke-virtual {v2, v4}, LQ2/d;->b(LM2/f;)Z

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    if-nez v2, :cond_7

    .line 228
    .line 229
    goto :goto_1

    .line 230
    :cond_7
    :try_start_0
    const-string v2, "paths"

    .line 231
    .line 232
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    invoke-static {v2}, LK3/i;->b(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    move-object v7, v2

    .line 240
    check-cast v7, Ljava/util/List;

    .line 241
    .line 242
    const-string v2, "mimeTypes"

    .line 243
    .line 244
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    move-object v8, v2

    .line 249
    check-cast v8, Ljava/util/List;

    .line 250
    .line 251
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    move-object v9, v2

    .line 256
    check-cast v9, Ljava/lang/String;

    .line 257
    .line 258
    invoke-virtual {v0, v10}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    move-object v10, v0

    .line 263
    check-cast v10, Ljava/lang/String;

    .line 264
    .line 265
    invoke-virtual/range {v6 .. v11}, LQ2/b;->i(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 266
    .line 267
    .line 268
    if-nez v11, :cond_9

    .line 269
    .line 270
    if-eqz v11, :cond_8

    .line 271
    .line 272
    move-object/from16 v0, p2

    .line 273
    .line 274
    check-cast v0, LM2/f;

    .line 275
    .line 276
    invoke-virtual {v0, v12}, LM2/f;->c(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    goto :goto_1

    .line 280
    :cond_8
    move-object/from16 v0, p2

    .line 281
    .line 282
    check-cast v0, LM2/f;

    .line 283
    .line 284
    invoke-virtual {v0, v3}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 285
    .line 286
    .line 287
    goto :goto_1

    .line 288
    :catch_0
    move-exception v0

    .line 289
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    move-object/from16 v2, p2

    .line 294
    .line 295
    check-cast v2, LM2/f;

    .line 296
    .line 297
    const-string v4, "Share failed"

    .line 298
    .line 299
    invoke-virtual {v2, v4, v0, v3}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    :cond_9
    :goto_1
    return-void

    .line 303
    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 304
    .line 305
    invoke-direct {v0, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    throw v0

    .line 309
    :pswitch_0
    iget-object v2, v1, LT2/d;->m:Ljava/lang/Object;

    .line 310
    .line 311
    check-cast v2, Landroid/content/Context;

    .line 312
    .line 313
    const/4 v5, 0x2

    .line 314
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 315
    .line 316
    .line 317
    move-result-object v6

    .line 318
    const/4 v7, 0x1

    .line 319
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    iget-object v9, v1, LT2/d;->l:Ljava/lang/Object;

    .line 324
    .line 325
    check-cast v9, LN1/c;

    .line 326
    .line 327
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 328
    .line 329
    .line 330
    move-result-object v10

    .line 331
    iget-object v11, v0, Lh3/m;->a:Ljava/lang/String;

    .line 332
    .line 333
    iget-object v0, v0, Lh3/m;->b:Ljava/lang/Object;

    .line 334
    .line 335
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    .line 339
    .line 340
    .line 341
    move-result v12

    .line 342
    const/4 v14, 0x4

    .line 343
    const/4 v15, -0x1

    .line 344
    sparse-switch v12, :sswitch_data_1

    .line 345
    .line 346
    .line 347
    goto :goto_2

    .line 348
    :sswitch_5
    const-string v12, "requestPermissions"

    .line 349
    .line 350
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v11

    .line 354
    if-nez v11, :cond_b

    .line 355
    .line 356
    goto :goto_2

    .line 357
    :cond_b
    move v15, v14

    .line 358
    goto :goto_2

    .line 359
    :sswitch_6
    const-string v12, "openAppSettings"

    .line 360
    .line 361
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v11

    .line 365
    if-nez v11, :cond_c

    .line 366
    .line 367
    goto :goto_2

    .line 368
    :cond_c
    const/4 v15, 0x3

    .line 369
    goto :goto_2

    .line 370
    :sswitch_7
    const-string v12, "checkPermissionStatus"

    .line 371
    .line 372
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v11

    .line 376
    if-nez v11, :cond_d

    .line 377
    .line 378
    goto :goto_2

    .line 379
    :cond_d
    move v15, v5

    .line 380
    goto :goto_2

    .line 381
    :sswitch_8
    const-string v12, "shouldShowRequestPermissionRationale"

    .line 382
    .line 383
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v11

    .line 387
    if-nez v11, :cond_e

    .line 388
    .line 389
    goto :goto_2

    .line 390
    :cond_e
    move v15, v7

    .line 391
    goto :goto_2

    .line 392
    :sswitch_9
    const-string v12, "checkServiceStatus"

    .line 393
    .line 394
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 395
    .line 396
    .line 397
    move-result v11

    .line 398
    if-nez v11, :cond_f

    .line 399
    .line 400
    goto :goto_2

    .line 401
    :cond_f
    move v15, v4

    .line 402
    :goto_2
    const-string v11, "Android context cannot be null."

    .line 403
    .line 404
    const-string v12, "Context cannot be null."

    .line 405
    .line 406
    move/from16 v16, v5

    .line 407
    .line 408
    const-string v13, "Unable to detect current Android Activity."

    .line 409
    .line 410
    const-string v5, "Unable to detect current Activity."

    .line 411
    .line 412
    const-string v7, "PermissionHandler.PermissionManager"

    .line 413
    .line 414
    const-string v4, "permissions_handler"

    .line 415
    .line 416
    packed-switch v15, :pswitch_data_1

    .line 417
    .line 418
    .line 419
    move-object/from16 v0, p2

    .line 420
    .line 421
    check-cast v0, LM2/f;

    .line 422
    .line 423
    invoke-virtual {v0}, LM2/f;->a()V

    .line 424
    .line 425
    .line 426
    goto/16 :goto_b

    .line 427
    .line 428
    :pswitch_1
    check-cast v0, Ljava/util/List;

    .line 429
    .line 430
    new-instance v2, LJ1/f;

    .line 431
    .line 432
    move-object/from16 v11, p2

    .line 433
    .line 434
    check-cast v11, LM2/f;

    .line 435
    .line 436
    invoke-direct {v2, v11, v14}, LJ1/f;-><init>(LM2/f;I)V

    .line 437
    .line 438
    .line 439
    iget v12, v9, LN1/c;->n:I

    .line 440
    .line 441
    if-lez v12, :cond_10

    .line 442
    .line 443
    const-string v0, "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time)."

    .line 444
    .line 445
    invoke-virtual {v11, v7, v0, v3}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 446
    .line 447
    .line 448
    goto/16 :goto_b

    .line 449
    .line 450
    :cond_10
    iget-object v12, v9, LN1/c;->m:Landroid/app/Activity;

    .line 451
    .line 452
    if-nez v12, :cond_11

    .line 453
    .line 454
    invoke-static {v4, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 455
    .line 456
    .line 457
    invoke-virtual {v11, v7, v13, v3}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    goto/16 :goto_b

    .line 461
    .line 462
    :cond_11
    iput-object v2, v9, LN1/c;->l:LJ1/f;

    .line 463
    .line 464
    new-instance v2, Ljava/util/HashMap;

    .line 465
    .line 466
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 467
    .line 468
    .line 469
    iput-object v2, v9, LN1/c;->o:Ljava/util/HashMap;

    .line 470
    .line 471
    const/4 v2, 0x0

    .line 472
    iput v2, v9, LN1/c;->n:I

    .line 473
    .line 474
    new-instance v2, Ljava/util/ArrayList;

    .line 475
    .line 476
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 477
    .line 478
    .line 479
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    :cond_12
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 484
    .line 485
    .line 486
    move-result v3

    .line 487
    const/16 v4, 0x18

    .line 488
    .line 489
    if-eqz v3, :cond_20

    .line 490
    .line 491
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v3

    .line 495
    check-cast v3, Ljava/lang/Integer;

    .line 496
    .line 497
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 498
    .line 499
    .line 500
    move-result v5

    .line 501
    invoke-virtual {v9, v5}, LN1/c;->c(I)I

    .line 502
    .line 503
    .line 504
    move-result v5

    .line 505
    const/4 v7, 0x1

    .line 506
    if-ne v5, v7, :cond_13

    .line 507
    .line 508
    iget-object v4, v9, LN1/c;->o:Ljava/util/HashMap;

    .line 509
    .line 510
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 511
    .line 512
    .line 513
    move-result v4

    .line 514
    if-nez v4, :cond_12

    .line 515
    .line 516
    iget-object v4, v9, LN1/c;->o:Ljava/util/HashMap;

    .line 517
    .line 518
    invoke-virtual {v4, v3, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    goto :goto_3

    .line 522
    :cond_13
    iget-object v5, v9, LN1/c;->m:Landroid/app/Activity;

    .line 523
    .line 524
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 525
    .line 526
    .line 527
    move-result v11

    .line 528
    invoke-static {v5, v11}, LV/i;->n(Landroid/content/Context;I)Ljava/util/ArrayList;

    .line 529
    .line 530
    .line 531
    move-result-object v5

    .line 532
    const/16 v11, 0x16

    .line 533
    .line 534
    const/16 v12, 0x1e

    .line 535
    .line 536
    if-eqz v5, :cond_1e

    .line 537
    .line 538
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 539
    .line 540
    .line 541
    move-result v13

    .line 542
    if-eqz v13, :cond_14

    .line 543
    .line 544
    goto/16 :goto_5

    .line 545
    .line 546
    :cond_14
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 547
    .line 548
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 549
    .line 550
    .line 551
    move-result v14

    .line 552
    const/16 v15, 0x10

    .line 553
    .line 554
    if-ne v14, v15, :cond_15

    .line 555
    .line 556
    const-string v3, "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"

    .line 557
    .line 558
    const/16 v4, 0xd1

    .line 559
    .line 560
    invoke-virtual {v9, v4, v3}, LN1/c;->e(ILjava/lang/String;)V

    .line 561
    .line 562
    .line 563
    goto :goto_3

    .line 564
    :cond_15
    if-lt v13, v12, :cond_16

    .line 565
    .line 566
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 567
    .line 568
    .line 569
    move-result v12

    .line 570
    if-ne v12, v11, :cond_16

    .line 571
    .line 572
    const-string v3, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION"

    .line 573
    .line 574
    const/16 v4, 0xd2

    .line 575
    .line 576
    invoke-virtual {v9, v4, v3}, LN1/c;->e(ILjava/lang/String;)V

    .line 577
    .line 578
    .line 579
    goto :goto_3

    .line 580
    :cond_16
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 581
    .line 582
    .line 583
    move-result v11

    .line 584
    const/16 v12, 0x17

    .line 585
    .line 586
    if-ne v11, v12, :cond_17

    .line 587
    .line 588
    const-string v3, "android.settings.action.MANAGE_OVERLAY_PERMISSION"

    .line 589
    .line 590
    const/16 v4, 0xd3

    .line 591
    .line 592
    invoke-virtual {v9, v4, v3}, LN1/c;->e(ILjava/lang/String;)V

    .line 593
    .line 594
    .line 595
    goto :goto_3

    .line 596
    :cond_17
    const/16 v11, 0x1a

    .line 597
    .line 598
    if-lt v13, v11, :cond_18

    .line 599
    .line 600
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 601
    .line 602
    .line 603
    move-result v11

    .line 604
    if-ne v11, v4, :cond_18

    .line 605
    .line 606
    const-string v3, "android.settings.MANAGE_UNKNOWN_APP_SOURCES"

    .line 607
    .line 608
    const/16 v4, 0xd4

    .line 609
    .line 610
    invoke-virtual {v9, v4, v3}, LN1/c;->e(ILjava/lang/String;)V

    .line 611
    .line 612
    .line 613
    goto/16 :goto_3

    .line 614
    .line 615
    :cond_18
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 616
    .line 617
    .line 618
    move-result v4

    .line 619
    const/16 v11, 0x1b

    .line 620
    .line 621
    if-ne v4, v11, :cond_19

    .line 622
    .line 623
    const-string v3, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS"

    .line 624
    .line 625
    const/16 v4, 0xd5

    .line 626
    .line 627
    invoke-virtual {v9, v4, v3}, LN1/c;->e(ILjava/lang/String;)V

    .line 628
    .line 629
    .line 630
    goto/16 :goto_3

    .line 631
    .line 632
    :cond_19
    const/16 v4, 0x1f

    .line 633
    .line 634
    if-lt v13, v4, :cond_1a

    .line 635
    .line 636
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 637
    .line 638
    .line 639
    move-result v4

    .line 640
    const/16 v11, 0x22

    .line 641
    .line 642
    if-ne v4, v11, :cond_1a

    .line 643
    .line 644
    const-string v3, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM"

    .line 645
    .line 646
    const/16 v4, 0xd6

    .line 647
    .line 648
    invoke-virtual {v9, v4, v3}, LN1/c;->e(ILjava/lang/String;)V

    .line 649
    .line 650
    .line 651
    goto/16 :goto_3

    .line 652
    .line 653
    :cond_1a
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 654
    .line 655
    .line 656
    move-result v4

    .line 657
    const/16 v11, 0x25

    .line 658
    .line 659
    if-eq v4, v11, :cond_1c

    .line 660
    .line 661
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 662
    .line 663
    .line 664
    move-result v4

    .line 665
    if-nez v4, :cond_1b

    .line 666
    .line 667
    goto :goto_4

    .line 668
    :cond_1b
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 669
    .line 670
    .line 671
    iget v3, v9, LN1/c;->n:I

    .line 672
    .line 673
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 674
    .line 675
    .line 676
    move-result v4

    .line 677
    add-int/2addr v4, v3

    .line 678
    iput v4, v9, LN1/c;->n:I

    .line 679
    .line 680
    goto/16 :goto_3

    .line 681
    .line 682
    :cond_1c
    :goto_4
    invoke-virtual {v9}, LN1/c;->d()Z

    .line 683
    .line 684
    .line 685
    move-result v4

    .line 686
    if-eqz v4, :cond_1d

    .line 687
    .line 688
    const-string v3, "android.permission.WRITE_CALENDAR"

    .line 689
    .line 690
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 691
    .line 692
    .line 693
    const-string v3, "android.permission.READ_CALENDAR"

    .line 694
    .line 695
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 696
    .line 697
    .line 698
    iget v3, v9, LN1/c;->n:I

    .line 699
    .line 700
    add-int/lit8 v3, v3, 0x2

    .line 701
    .line 702
    iput v3, v9, LN1/c;->n:I

    .line 703
    .line 704
    goto/16 :goto_3

    .line 705
    .line 706
    :cond_1d
    iget-object v4, v9, LN1/c;->o:Ljava/util/HashMap;

    .line 707
    .line 708
    invoke-virtual {v4, v3, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    goto/16 :goto_3

    .line 712
    .line 713
    :cond_1e
    :goto_5
    iget-object v4, v9, LN1/c;->o:Ljava/util/HashMap;

    .line 714
    .line 715
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 716
    .line 717
    .line 718
    move-result v4

    .line 719
    if-nez v4, :cond_12

    .line 720
    .line 721
    iget-object v4, v9, LN1/c;->o:Ljava/util/HashMap;

    .line 722
    .line 723
    invoke-virtual {v4, v3, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 727
    .line 728
    .line 729
    move-result v4

    .line 730
    if-ne v4, v11, :cond_1f

    .line 731
    .line 732
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 733
    .line 734
    if-ge v4, v12, :cond_1f

    .line 735
    .line 736
    iget-object v4, v9, LN1/c;->o:Ljava/util/HashMap;

    .line 737
    .line 738
    invoke-virtual {v4, v3, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    goto/16 :goto_3

    .line 742
    .line 743
    :cond_1f
    iget-object v4, v9, LN1/c;->o:Ljava/util/HashMap;

    .line 744
    .line 745
    invoke-virtual {v4, v3, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    goto/16 :goto_3

    .line 749
    .line 750
    :cond_20
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 751
    .line 752
    .line 753
    move-result v0

    .line 754
    if-lez v0, :cond_21

    .line 755
    .line 756
    const/4 v3, 0x0

    .line 757
    new-array v0, v3, [Ljava/lang/String;

    .line 758
    .line 759
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 760
    .line 761
    .line 762
    move-result-object v0

    .line 763
    check-cast v0, [Ljava/lang/String;

    .line 764
    .line 765
    iget-object v2, v9, LN1/c;->m:Landroid/app/Activity;

    .line 766
    .line 767
    invoke-static {v2, v0, v4}, Lk2/a;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 768
    .line 769
    .line 770
    :cond_21
    iget-object v0, v9, LN1/c;->l:LJ1/f;

    .line 771
    .line 772
    if-eqz v0, :cond_35

    .line 773
    .line 774
    iget v2, v9, LN1/c;->n:I

    .line 775
    .line 776
    if-nez v2, :cond_35

    .line 777
    .line 778
    iget-object v2, v9, LN1/c;->o:Ljava/util/HashMap;

    .line 779
    .line 780
    iget-object v0, v0, LJ1/f;->b:LM2/f;

    .line 781
    .line 782
    invoke-virtual {v0, v2}, LM2/f;->c(Ljava/lang/Object;)V

    .line 783
    .line 784
    .line 785
    goto/16 :goto_b

    .line 786
    .line 787
    :pswitch_2
    const-string v0, "package:"

    .line 788
    .line 789
    if-nez v2, :cond_22

    .line 790
    .line 791
    invoke-static {v4, v12}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 792
    .line 793
    .line 794
    const-string v0, "PermissionHandler.AppSettingsManager"

    .line 795
    .line 796
    move-object/from16 v2, p2

    .line 797
    .line 798
    check-cast v2, LM2/f;

    .line 799
    .line 800
    invoke-virtual {v2, v0, v11, v3}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 801
    .line 802
    .line 803
    goto/16 :goto_b

    .line 804
    .line 805
    :cond_22
    :try_start_1
    new-instance v3, Landroid/content/Intent;

    .line 806
    .line 807
    invoke-direct {v3}, Landroid/content/Intent;-><init>()V

    .line 808
    .line 809
    .line 810
    const-string v4, "android.settings.APPLICATION_DETAILS_SETTINGS"

    .line 811
    .line 812
    invoke-virtual {v3, v4}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 813
    .line 814
    .line 815
    const-string v4, "android.intent.category.DEFAULT"

    .line 816
    .line 817
    invoke-virtual {v3, v4}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 818
    .line 819
    .line 820
    new-instance v4, Ljava/lang/StringBuilder;

    .line 821
    .line 822
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 823
    .line 824
    .line 825
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object v0

    .line 829
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 830
    .line 831
    .line 832
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 833
    .line 834
    .line 835
    move-result-object v0

    .line 836
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 837
    .line 838
    .line 839
    move-result-object v0

    .line 840
    invoke-virtual {v3, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 841
    .line 842
    .line 843
    const/high16 v0, 0x10000000

    .line 844
    .line 845
    invoke-virtual {v3, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 846
    .line 847
    .line 848
    const/high16 v0, 0x40000000    # 2.0f

    .line 849
    .line 850
    invoke-virtual {v3, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 851
    .line 852
    .line 853
    const/high16 v0, 0x800000

    .line 854
    .line 855
    invoke-virtual {v3, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 856
    .line 857
    .line 858
    invoke-virtual {v2, v3}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 859
    .line 860
    .line 861
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 862
    .line 863
    move-object/from16 v2, p2

    .line 864
    .line 865
    check-cast v2, LM2/f;

    .line 866
    .line 867
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 868
    .line 869
    .line 870
    goto/16 :goto_b

    .line 871
    .line 872
    :catch_1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 873
    .line 874
    move-object/from16 v2, p2

    .line 875
    .line 876
    check-cast v2, LM2/f;

    .line 877
    .line 878
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 879
    .line 880
    .line 881
    goto/16 :goto_b

    .line 882
    .line 883
    :pswitch_3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 884
    .line 885
    .line 886
    move-result-object v0

    .line 887
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 888
    .line 889
    .line 890
    move-result v0

    .line 891
    invoke-virtual {v9, v0}, LN1/c;->c(I)I

    .line 892
    .line 893
    .line 894
    move-result v0

    .line 895
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 896
    .line 897
    .line 898
    move-result-object v0

    .line 899
    move-object/from16 v2, p2

    .line 900
    .line 901
    check-cast v2, LM2/f;

    .line 902
    .line 903
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 904
    .line 905
    .line 906
    goto/16 :goto_b

    .line 907
    .line 908
    :pswitch_4
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 909
    .line 910
    .line 911
    move-result-object v0

    .line 912
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 913
    .line 914
    .line 915
    move-result v0

    .line 916
    iget-object v2, v9, LN1/c;->m:Landroid/app/Activity;

    .line 917
    .line 918
    if-nez v2, :cond_23

    .line 919
    .line 920
    invoke-static {v4, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 921
    .line 922
    .line 923
    move-object/from16 v0, p2

    .line 924
    .line 925
    check-cast v0, LM2/f;

    .line 926
    .line 927
    invoke-virtual {v0, v7, v13, v3}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 928
    .line 929
    .line 930
    goto/16 :goto_b

    .line 931
    .line 932
    :cond_23
    invoke-static {v2, v0}, LV/i;->n(Landroid/content/Context;I)Ljava/util/ArrayList;

    .line 933
    .line 934
    .line 935
    move-result-object v2

    .line 936
    if-nez v2, :cond_24

    .line 937
    .line 938
    new-instance v2, Ljava/lang/StringBuilder;

    .line 939
    .line 940
    const-string v3, "No android specific permissions needed for: "

    .line 941
    .line 942
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 943
    .line 944
    .line 945
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 946
    .line 947
    .line 948
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 949
    .line 950
    .line 951
    move-result-object v0

    .line 952
    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 953
    .line 954
    .line 955
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 956
    .line 957
    move-object/from16 v2, p2

    .line 958
    .line 959
    check-cast v2, LM2/f;

    .line 960
    .line 961
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 962
    .line 963
    .line 964
    goto/16 :goto_b

    .line 965
    .line 966
    :cond_24
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 967
    .line 968
    .line 969
    move-result v3

    .line 970
    if-eqz v3, :cond_25

    .line 971
    .line 972
    new-instance v2, Ljava/lang/StringBuilder;

    .line 973
    .line 974
    const-string v3, "No permissions found in manifest for: "

    .line 975
    .line 976
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 977
    .line 978
    .line 979
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 980
    .line 981
    .line 982
    const-string v0, " no need to show request rationale"

    .line 983
    .line 984
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 985
    .line 986
    .line 987
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 988
    .line 989
    .line 990
    move-result-object v0

    .line 991
    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 992
    .line 993
    .line 994
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 995
    .line 996
    move-object/from16 v2, p2

    .line 997
    .line 998
    check-cast v2, LM2/f;

    .line 999
    .line 1000
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1001
    .line 1002
    .line 1003
    goto/16 :goto_b

    .line 1004
    .line 1005
    :cond_25
    iget-object v0, v9, LN1/c;->m:Landroid/app/Activity;

    .line 1006
    .line 1007
    const/4 v3, 0x0

    .line 1008
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v2

    .line 1012
    check-cast v2, Ljava/lang/String;

    .line 1013
    .line 1014
    invoke-static {v0, v2}, Lk2/a;->M(Landroid/app/Activity;Ljava/lang/String;)Z

    .line 1015
    .line 1016
    .line 1017
    move-result v0

    .line 1018
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v0

    .line 1022
    move-object/from16 v2, p2

    .line 1023
    .line 1024
    check-cast v2, LM2/f;

    .line 1025
    .line 1026
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1027
    .line 1028
    .line 1029
    goto/16 :goto_b

    .line 1030
    .line 1031
    :pswitch_5
    const/4 v7, 0x1

    .line 1032
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v0

    .line 1036
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1037
    .line 1038
    .line 1039
    move-result v0

    .line 1040
    if-nez v2, :cond_26

    .line 1041
    .line 1042
    invoke-static {v4, v12}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 1043
    .line 1044
    .line 1045
    const-string v0, "PermissionHandler.ServiceManager"

    .line 1046
    .line 1047
    move-object/from16 v2, p2

    .line 1048
    .line 1049
    check-cast v2, LM2/f;

    .line 1050
    .line 1051
    invoke-virtual {v2, v0, v11, v3}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1052
    .line 1053
    .line 1054
    goto/16 :goto_b

    .line 1055
    .line 1056
    :cond_26
    const/4 v3, 0x3

    .line 1057
    if-eq v0, v3, :cond_27

    .line 1058
    .line 1059
    if-eq v0, v14, :cond_27

    .line 1060
    .line 1061
    const/4 v3, 0x5

    .line 1062
    if-ne v0, v3, :cond_28

    .line 1063
    .line 1064
    :cond_27
    const/4 v5, 0x0

    .line 1065
    goto/16 :goto_8

    .line 1066
    .line 1067
    :cond_28
    const/16 v4, 0x15

    .line 1068
    .line 1069
    if-ne v0, v4, :cond_29

    .line 1070
    .line 1071
    const-string v0, "bluetooth"

    .line 1072
    .line 1073
    invoke-virtual {v2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v0

    .line 1077
    check-cast v0, Landroid/bluetooth/BluetoothManager;

    .line 1078
    .line 1079
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothManager;->getAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v0

    .line 1083
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 1084
    .line 1085
    .line 1086
    move-result v0

    .line 1087
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v0

    .line 1091
    move-object/from16 v2, p2

    .line 1092
    .line 1093
    check-cast v2, LM2/f;

    .line 1094
    .line 1095
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1096
    .line 1097
    .line 1098
    goto/16 :goto_b

    .line 1099
    .line 1100
    :cond_29
    const/16 v4, 0x8

    .line 1101
    .line 1102
    if-ne v0, v4, :cond_30

    .line 1103
    .line 1104
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v0

    .line 1108
    const-string v4, "android.hardware.telephony"

    .line 1109
    .line 1110
    invoke-virtual {v0, v4}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 1111
    .line 1112
    .line 1113
    move-result v4

    .line 1114
    if-nez v4, :cond_2a

    .line 1115
    .line 1116
    move-object/from16 v0, p2

    .line 1117
    .line 1118
    check-cast v0, LM2/f;

    .line 1119
    .line 1120
    invoke-virtual {v0, v6}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1121
    .line 1122
    .line 1123
    goto/16 :goto_b

    .line 1124
    .line 1125
    :cond_2a
    const-string v4, "phone"

    .line 1126
    .line 1127
    invoke-virtual {v2, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1128
    .line 1129
    .line 1130
    move-result-object v2

    .line 1131
    check-cast v2, Landroid/telephony/TelephonyManager;

    .line 1132
    .line 1133
    if-eqz v2, :cond_2f

    .line 1134
    .line 1135
    invoke-virtual {v2}, Landroid/telephony/TelephonyManager;->getPhoneType()I

    .line 1136
    .line 1137
    .line 1138
    move-result v4

    .line 1139
    if-nez v4, :cond_2b

    .line 1140
    .line 1141
    goto :goto_7

    .line 1142
    :cond_2b
    new-instance v4, Landroid/content/Intent;

    .line 1143
    .line 1144
    const-string v5, "android.intent.action.CALL"

    .line 1145
    .line 1146
    invoke-direct {v4, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1147
    .line 1148
    .line 1149
    const-string v5, "tel:123123"

    .line 1150
    .line 1151
    invoke-static {v5}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v5

    .line 1155
    invoke-virtual {v4, v5}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 1156
    .line 1157
    .line 1158
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1159
    .line 1160
    const/16 v7, 0x21

    .line 1161
    .line 1162
    if-lt v5, v7, :cond_2c

    .line 1163
    .line 1164
    invoke-static {}, LA2/b;->g()Landroid/content/pm/PackageManager$ResolveInfoFlags;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v5

    .line 1168
    invoke-static {v0, v4, v5}, LA2/b;->o(Landroid/content/pm/PackageManager;Landroid/content/Intent;Landroid/content/pm/PackageManager$ResolveInfoFlags;)Ljava/util/List;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v0

    .line 1172
    goto :goto_6

    .line 1173
    :cond_2c
    const/4 v5, 0x0

    .line 1174
    invoke-virtual {v0, v4, v5}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v0

    .line 1178
    :goto_6
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 1179
    .line 1180
    .line 1181
    move-result v0

    .line 1182
    if-eqz v0, :cond_2d

    .line 1183
    .line 1184
    move-object/from16 v0, p2

    .line 1185
    .line 1186
    check-cast v0, LM2/f;

    .line 1187
    .line 1188
    invoke-virtual {v0, v6}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1189
    .line 1190
    .line 1191
    goto/16 :goto_b

    .line 1192
    .line 1193
    :cond_2d
    invoke-virtual {v2}, Landroid/telephony/TelephonyManager;->getSimState()I

    .line 1194
    .line 1195
    .line 1196
    move-result v0

    .line 1197
    if-eq v0, v3, :cond_2e

    .line 1198
    .line 1199
    move-object/from16 v0, p2

    .line 1200
    .line 1201
    check-cast v0, LM2/f;

    .line 1202
    .line 1203
    invoke-virtual {v0, v10}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1204
    .line 1205
    .line 1206
    goto :goto_b

    .line 1207
    :cond_2e
    move-object/from16 v0, p2

    .line 1208
    .line 1209
    check-cast v0, LM2/f;

    .line 1210
    .line 1211
    invoke-virtual {v0, v8}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1212
    .line 1213
    .line 1214
    goto :goto_b

    .line 1215
    :cond_2f
    :goto_7
    move-object/from16 v0, p2

    .line 1216
    .line 1217
    check-cast v0, LM2/f;

    .line 1218
    .line 1219
    invoke-virtual {v0, v6}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1220
    .line 1221
    .line 1222
    goto :goto_b

    .line 1223
    :cond_30
    const/16 v15, 0x10

    .line 1224
    .line 1225
    if-ne v0, v15, :cond_31

    .line 1226
    .line 1227
    move-object/from16 v0, p2

    .line 1228
    .line 1229
    check-cast v0, LM2/f;

    .line 1230
    .line 1231
    invoke-virtual {v0, v8}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1232
    .line 1233
    .line 1234
    goto :goto_b

    .line 1235
    :cond_31
    move-object/from16 v0, p2

    .line 1236
    .line 1237
    check-cast v0, LM2/f;

    .line 1238
    .line 1239
    invoke-virtual {v0, v6}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1240
    .line 1241
    .line 1242
    goto :goto_b

    .line 1243
    :goto_8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1244
    .line 1245
    const/16 v3, 0x1c

    .line 1246
    .line 1247
    if-lt v0, v3, :cond_34

    .line 1248
    .line 1249
    const-class v0, Landroid/location/LocationManager;

    .line 1250
    .line 1251
    invoke-virtual {v2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v0

    .line 1255
    check-cast v0, Landroid/location/LocationManager;

    .line 1256
    .line 1257
    if-nez v0, :cond_33

    .line 1258
    .line 1259
    :cond_32
    :goto_9
    move v4, v5

    .line 1260
    goto :goto_a

    .line 1261
    :cond_33
    invoke-static {v0}, LC/a;->t(Landroid/location/LocationManager;)Z

    .line 1262
    .line 1263
    .line 1264
    move-result v4

    .line 1265
    goto :goto_a

    .line 1266
    :cond_34
    :try_start_2
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v0

    .line 1270
    const-string v2, "location_mode"

    .line 1271
    .line 1272
    invoke-static {v0, v2}, Landroid/provider/Settings$Secure;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;)I

    .line 1273
    .line 1274
    .line 1275
    move-result v0
    :try_end_2
    .catch Landroid/provider/Settings$SettingNotFoundException; {:try_start_2 .. :try_end_2} :catch_2

    .line 1276
    if-eqz v0, :cond_32

    .line 1277
    .line 1278
    move v4, v7

    .line 1279
    goto :goto_a

    .line 1280
    :catch_2
    move-exception v0

    .line 1281
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 1282
    .line 1283
    .line 1284
    goto :goto_9

    .line 1285
    :goto_a
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v0

    .line 1289
    move-object/from16 v2, p2

    .line 1290
    .line 1291
    check-cast v2, LM2/f;

    .line 1292
    .line 1293
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1294
    .line 1295
    .line 1296
    :cond_35
    :goto_b
    return-void

    .line 1297
    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch

    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    :sswitch_data_0
    .sparse-switch
        -0x6bf77228 -> :sswitch_4
        -0x5f0fa63e -> :sswitch_3
        -0x4842cb85 -> :sswitch_2
        -0x2c5502f3 -> :sswitch_1
        0x6854fdf -> :sswitch_0
    .end sparse-switch

    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    :sswitch_data_1
    .sparse-switch
        -0x5c086121 -> :sswitch_9
        -0x3ca2ffb7 -> :sswitch_8
        -0x22583c37 -> :sswitch_7
        0x14b278ba -> :sswitch_6
        0x637dca75 -> :sswitch_5
    .end sparse-switch

    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public p()Ljava/lang/String;
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_4

    .line 7
    .line 8
    iget-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->getLinkProperties(Landroid/net/Network;)Landroid/net/LinkProperties;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/net/LinkProperties;->getLinkAddresses()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v0, v2

    .line 30
    :goto_0
    if-eqz v0, :cond_5

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    move-object v3, v1

    .line 47
    check-cast v3, Landroid/net/LinkAddress;

    .line 48
    .line 49
    invoke-virtual {v3}, Landroid/net/LinkAddress;->getAddress()Ljava/net/InetAddress;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v3}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    const/16 v4, 0x2e

    .line 60
    .line 61
    invoke-static {v3, v4}, LT3/o;->S(Ljava/lang/String;C)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const/4 v3, 0x0

    .line 67
    :goto_1
    if-eqz v3, :cond_1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    move-object v1, v2

    .line 71
    :goto_2
    check-cast v1, Landroid/net/LinkAddress;

    .line 72
    .line 73
    if-eqz v1, :cond_5

    .line 74
    .line 75
    invoke-virtual {v1}, Landroid/net/LinkAddress;->getAddress()Ljava/net/InetAddress;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-eqz v0, :cond_5

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    return-object v0

    .line 86
    :cond_4
    iget-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v0, Landroid/net/wifi/WifiManager;

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const-string v1, "getConnectionInfo(...)"

    .line 95
    .line 96
    invoke-static {v0, v1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/net/wifi/WifiInfo;->getIpAddress()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_5

    .line 104
    .line 105
    invoke-static {v0}, LT2/d;->i(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    return-object v0

    .line 110
    :cond_5
    return-object v2
.end method

.method public q(Ljava/lang/CharSequence;IILO/o;)Z
    .locals 7

    .line 1
    iget v0, p4, LO/o;->c:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-nez v0, :cond_4

    .line 7
    .line 8
    iget-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, LO/g;

    .line 11
    .line 12
    invoke-virtual {p4}, LO/o;->b()LP/a;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    const/16 v5, 0x8

    .line 17
    .line 18
    invoke-virtual {v4, v5}, LE/y;->a(I)I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    if-eqz v5, :cond_0

    .line 23
    .line 24
    iget-object v6, v4, LE/y;->d:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v6, Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    iget v4, v4, LE/y;->a:I

    .line 29
    .line 30
    add-int/2addr v5, v4

    .line 31
    invoke-virtual {v6, v5}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 32
    .line 33
    .line 34
    :cond_0
    check-cast v0, LO/d;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    sget-object v4, LO/d;->b:Ljava/lang/ThreadLocal;

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    if-nez v5, :cond_1

    .line 46
    .line 47
    new-instance v5, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4, v5}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    check-cast v4, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 62
    .line 63
    .line 64
    :goto_0
    if-ge p2, p3, :cond_2

    .line 65
    .line 66
    invoke-interface {p1, p2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    add-int/lit8 p2, p2, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    iget-object p1, v0, LO/d;->a:Landroid/text/TextPaint;

    .line 77
    .line 78
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->hasGlyph(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    move p1, v1

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    move p1, v3

    .line 91
    :goto_1
    iput p1, p4, LO/o;->c:I

    .line 92
    .line 93
    :cond_4
    iget p1, p4, LO/o;->c:I

    .line 94
    .line 95
    if-ne p1, v1, :cond_5

    .line 96
    .line 97
    return v3

    .line 98
    :cond_5
    return v2
.end method

.method public r(LI2/c;LJ3/a;)V
    .locals 9

    .line 1
    iget-boolean v0, p1, LI2/c;->k:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p2}, LJ3/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object p1, p1, LI2/c;->e:Landroid/media/AudioDeviceInfo;

    .line 10
    .line 11
    const/4 v0, 0x7

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, LT2/d;->x()V

    .line 21
    .line 22
    .line 23
    invoke-interface {p2}, LJ3/a;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, LE2/b;

    .line 30
    .line 31
    if-nez p1, :cond_c

    .line 32
    .line 33
    new-instance p1, LE2/b;

    .line 34
    .line 35
    iget-object v1, p0, LT2/d;->m:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Landroid/content/Context;

    .line 38
    .line 39
    invoke-direct {p1, v1}, LE2/b;-><init>(Landroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 43
    .line 44
    new-instance v1, LC1/l;

    .line 45
    .line 46
    const/4 v2, 0x1

    .line 47
    invoke-direct {v1, v2, p2}, LC1/l;-><init>(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object p2, v1, LC1/l;->l:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p2, LJ3/a;

    .line 53
    .line 54
    iget-object v2, p1, LE2/b;->a:Landroid/content/Context;

    .line 55
    .line 56
    iget-object v3, p1, LE2/b;->b:Landroid/content/IntentFilter;

    .line 57
    .line 58
    invoke-virtual {v2, p1, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    const/4 v2, 0x1

    .line 62
    iput-boolean v2, p1, LE2/b;->g:Z

    .line 63
    .line 64
    iput-object v1, p1, LE2/b;->d:LC1/l;

    .line 65
    .line 66
    new-instance v1, LE2/a;

    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    invoke-direct {v1, v3, p1}, LE2/a;-><init>(ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iput-object v1, p1, LE2/b;->f:LE2/a;

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    iget-object v4, p1, LE2/b;->c:Landroid/media/AudioManager;

    .line 76
    .line 77
    invoke-virtual {v4, v1, v3}, Landroid/media/AudioManager;->registerAudioDeviceCallback(Landroid/media/AudioDeviceCallback;Landroid/os/Handler;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, v2}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const-string v3, "getDevices(...)"

    .line 85
    .line 86
    invoke-static {v1, v3}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    new-instance v3, Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-eqz v5, :cond_3

    .line 107
    .line 108
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    move-object v6, v5

    .line 113
    check-cast v6, Landroid/media/AudioDeviceInfo;

    .line 114
    .line 115
    invoke-virtual {v6}, Landroid/media/AudioDeviceInfo;->isSource()Z

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    if-eqz v7, :cond_2

    .line 120
    .line 121
    invoke-virtual {v6}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    const/16 v8, 0x12

    .line 126
    .line 127
    if-eq v7, v8, :cond_2

    .line 128
    .line 129
    invoke-virtual {v6}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    const/16 v8, 0x19

    .line 134
    .line 135
    if-eq v7, v8, :cond_2

    .line 136
    .line 137
    invoke-virtual {v6}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    const/16 v7, 0x1c

    .line 142
    .line 143
    if-eq v6, v7, :cond_2

    .line 144
    .line 145
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_3
    iget-object v1, p1, LE2/b;->e:Ljava/util/HashSet;

    .line 150
    .line 151
    invoke-virtual {v1, v3}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-eqz v3, :cond_4

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_4
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    :cond_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    if-eqz v3, :cond_b

    .line 170
    .line 171
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    check-cast v3, Landroid/media/AudioDeviceInfo;

    .line 176
    .line 177
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    if-ne v3, v0, :cond_5

    .line 182
    .line 183
    invoke-virtual {v4}, Landroid/media/AudioManager;->isBluetoothScoAvailableOffCall()Z

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    if-eqz v1, :cond_b

    .line 188
    .line 189
    invoke-virtual {v4}, Landroid/media/AudioManager;->isBluetoothScoAvailableOffCall()Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-nez v1, :cond_6

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_6
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 197
    .line 198
    const/16 v3, 0x1f

    .line 199
    .line 200
    if-lt v1, v3, :cond_9

    .line 201
    .line 202
    invoke-static {v4}, LE/d;->i(Landroid/media/AudioManager;)Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    :cond_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    if-eqz v3, :cond_8

    .line 215
    .line 216
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    check-cast v3, Landroid/media/AudioDeviceInfo;

    .line 221
    .line 222
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 223
    .line 224
    .line 225
    move-result v5

    .line 226
    if-ne v5, v0, :cond_7

    .line 227
    .line 228
    invoke-static {v4, v3}, LE/d;->l(Landroid/media/AudioManager;Landroid/media/AudioDeviceInfo;)V

    .line 229
    .line 230
    .line 231
    iput-boolean v2, p1, LE2/b;->h:Z

    .line 232
    .line 233
    invoke-interface {p2}, LJ3/a;->invoke()Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :cond_8
    iput-boolean v2, p1, LE2/b;->h:Z

    .line 238
    .line 239
    invoke-interface {p2}, LJ3/a;->invoke()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :cond_9
    invoke-virtual {v4}, Landroid/media/AudioManager;->isBluetoothScoOn()Z

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    if-nez p1, :cond_a

    .line 248
    .line 249
    invoke-virtual {v4}, Landroid/media/AudioManager;->startBluetoothSco()V

    .line 250
    .line 251
    .line 252
    :cond_a
    :goto_1
    return-void

    .line 253
    :cond_b
    :goto_2
    invoke-interface {p2}, LJ3/a;->invoke()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    return-void

    .line 257
    :cond_c
    invoke-interface {p2}, LJ3/a;->invoke()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    return-void
.end method

.method public s(Ljava/lang/Object;Lh3/g;)V
    .locals 0

    .line 1
    iput-object p2, p0, LT2/d;->l:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public t(LB/i;)V
    .locals 4

    .line 1
    iget-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LA/d;

    .line 4
    .line 5
    iget-object v1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lu1/n;

    .line 8
    .line 9
    iget v2, p1, LB/i;->b:I

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    iget-object p1, p1, LB/i;->a:Landroid/graphics/Typeface;

    .line 14
    .line 15
    new-instance v2, LB/a;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, v3, v1, p1}, LB/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, LA/d;->execute(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance p1, LB/b;

    .line 26
    .line 27
    invoke-direct {p1, v1, v2}, LB/b;-><init>(Lu1/n;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, LA/d;->execute(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public u(LW2/z;)Landroid/view/MotionEvent;
    .locals 5

    .line 1
    iget-wide v0, p1, LW2/z;->a:J

    .line 2
    .line 3
    iget-object p1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Landroid/util/LongSparseArray;

    .line 6
    .line 7
    iget-object v2, p0, LT2/d;->m:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Ljava/util/PriorityQueue;

    .line 10
    .line 11
    :goto_0
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-nez v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Ljava/lang/Long;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 24
    .line 25
    .line 26
    move-result-wide v3

    .line 27
    cmp-long v3, v3, v0

    .line 28
    .line 29
    if-gez v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Ljava/lang/Long;

    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 38
    .line 39
    .line 40
    move-result-wide v3

    .line 41
    invoke-virtual {p1, v3, v4}, Landroid/util/LongSparseArray;->remove(J)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_1

    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Ljava/lang/Long;

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 58
    .line 59
    .line 60
    move-result-wide v3

    .line 61
    cmp-long v3, v3, v0

    .line 62
    .line 63
    if-nez v3, :cond_1

    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    :cond_1
    invoke-virtual {p1, v0, v1}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Landroid/view/MotionEvent;

    .line 73
    .line 74
    invoke-virtual {p1, v0, v1}, Landroid/util/LongSparseArray;->remove(J)V

    .line 75
    .line 76
    .line 77
    return-object v2
.end method

.method public v(Landroid/net/wifi/WifiConfiguration;)V
    .locals 4

    .line 1
    iget-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/net/wifi/WifiManager;

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "setWifiApConfiguration"

    .line 10
    .line 11
    const-class v3, Landroid/net/wifi/WifiConfiguration;

    .line 12
    .line 13
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v1, v0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catch_0
    move-exception p1

    .line 36
    const-class v0, LT2/d;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Class;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v1, ""

    .line 43
    .line 44
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public w(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/Context;

    .line 4
    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    invoke-static {v0}, Landroid/provider/Settings$System;->canWrite(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    new-instance p1, Landroid/content/Intent;

    .line 16
    .line 17
    const-string v1, "android.settings.action.MANAGE_WRITE_SETTINGS"

    .line 18
    .line 19
    invoke-direct {p1, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v2, "package:"

    .line 25
    .line 26
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p1, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    const/high16 v1, 0x10000000

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public x()V
    .locals 5

    .line 1
    iget-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LE2/b;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    iget-object v2, v0, LE2/b;->c:Landroid/media/AudioManager;

    .line 9
    .line 10
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v4, 0x1f

    .line 13
    .line 14
    if-lt v3, v4, :cond_0

    .line 15
    .line 16
    invoke-static {v2}, LE/d;->k(Landroid/media/AudioManager;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v2}, Landroid/media/AudioManager;->isBluetoothScoOn()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/media/AudioManager;->stopBluetoothSco()V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    iget-object v3, v0, LE2/b;->f:LE2/a;

    .line 30
    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Landroid/media/AudioManager;->unregisterAudioDeviceCallback(Landroid/media/AudioDeviceCallback;)V

    .line 34
    .line 35
    .line 36
    iput-object v1, v0, LE2/b;->f:LE2/a;

    .line 37
    .line 38
    :cond_2
    iput-object v1, v0, LE2/b;->d:LC1/l;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    iput-boolean v2, v0, LE2/b;->h:Z

    .line 42
    .line 43
    iget-boolean v3, v0, LE2/b;->g:Z

    .line 44
    .line 45
    if-eqz v3, :cond_3

    .line 46
    .line 47
    iget-object v3, v0, LE2/b;->a:Landroid/content/Context;

    .line 48
    .line 49
    invoke-virtual {v3, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 50
    .line 51
    .line 52
    iput-boolean v2, v0, LE2/b;->g:Z

    .line 53
    .line 54
    :cond_3
    iput-object v1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 55
    .line 56
    return-void
.end method

.method public y(LL1/b;Z)V
    .locals 6

    .line 1
    iget-object v0, p1, LL1/b;->d:LL1/a;

    .line 2
    .line 3
    iget-object v1, v0, LL1/a;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, v0, LL1/a;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, LT2/d;->m:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v3, v1, v0, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const-string v1, "ic_launcher.png"

    .line 26
    .line 27
    const-string v2, "mipmap"

    .line 28
    .line 29
    iget-object v3, p0, LT2/d;->m:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v3, Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v4, v1, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object v1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Ls/c;

    .line 47
    .line 48
    iget-object v2, p1, LL1/b;->a:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-static {v2}, Ls/c;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iput-object v2, v1, Ls/c;->e:Ljava/lang/CharSequence;

    .line 58
    .line 59
    iget-object v2, v1, Ls/c;->p:Landroid/app/Notification;

    .line 60
    .line 61
    iput v0, v2, Landroid/app/Notification;->icon:I

    .line 62
    .line 63
    iget-object v0, p1, LL1/b;->b:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {v0}, Ls/c;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iput-object v0, v1, Ls/c;->f:Ljava/lang/CharSequence;

    .line 70
    .line 71
    iget-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v0, Landroid/content/Context;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {v2, v3}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    const/4 v3, 0x0

    .line 88
    const/4 v4, 0x0

    .line 89
    if-eqz v2, :cond_1

    .line 90
    .line 91
    invoke-virtual {v2, v4}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 92
    .line 93
    .line 94
    const/high16 v5, 0x10200000

    .line 95
    .line 96
    invoke-virtual {v2, v5}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 97
    .line 98
    .line 99
    const/high16 v5, 0xc000000

    .line 100
    .line 101
    invoke-static {v0, v3, v2, v5}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    goto :goto_0

    .line 106
    :cond_1
    move-object v0, v4

    .line 107
    :goto_0
    iput-object v0, v1, Ls/c;->g:Landroid/app/PendingIntent;

    .line 108
    .line 109
    iget-boolean v0, p1, LL1/b;->g:Z

    .line 110
    .line 111
    const/4 v2, 0x2

    .line 112
    invoke-virtual {v1, v2, v0}, Ls/c;->c(IZ)V

    .line 113
    .line 114
    .line 115
    iput-object v1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 116
    .line 117
    iget-object p1, p1, LL1/b;->h:Ljava/lang/Integer;

    .line 118
    .line 119
    if-eqz p1, :cond_2

    .line 120
    .line 121
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    iput p1, v1, Ls/c;->m:I

    .line 126
    .line 127
    iput-object v1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 128
    .line 129
    :cond_2
    if-eqz p2, :cond_5

    .line 130
    .line 131
    iget-object p1, p0, LT2/d;->m:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast p1, Landroid/content/Context;

    .line 134
    .line 135
    new-instance p2, Ls/j;

    .line 136
    .line 137
    invoke-direct {p2, p1}, Ls/j;-><init>(Landroid/content/Context;)V

    .line 138
    .line 139
    .line 140
    iget-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v0, Ls/c;

    .line 143
    .line 144
    invoke-virtual {v0}, Ls/c;->a()Landroid/app/Notification;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    iget-object v1, v0, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 149
    .line 150
    const v2, 0x12697

    .line 151
    .line 152
    .line 153
    if-eqz v1, :cond_4

    .line 154
    .line 155
    const-string v5, "android.support.useSideChannel"

    .line 156
    .line 157
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_4

    .line 162
    .line 163
    new-instance v1, Ls/f;

    .line 164
    .line 165
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    invoke-direct {v1, v5, v2, v0}, Ls/f;-><init>(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 170
    .line 171
    .line 172
    sget-object v5, Ls/j;->e:Ljava/lang/Object;

    .line 173
    .line 174
    monitor-enter v5

    .line 175
    :try_start_0
    sget-object v0, Ls/j;->f:Ls/i;

    .line 176
    .line 177
    if-nez v0, :cond_3

    .line 178
    .line 179
    new-instance v0, Ls/i;

    .line 180
    .line 181
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-direct {v0, p1}, Ls/i;-><init>(Landroid/content/Context;)V

    .line 186
    .line 187
    .line 188
    sput-object v0, Ls/j;->f:Ls/i;

    .line 189
    .line 190
    goto :goto_1

    .line 191
    :catchall_0
    move-exception p1

    .line 192
    goto :goto_2

    .line 193
    :cond_3
    :goto_1
    sget-object p1, Ls/j;->f:Ls/i;

    .line 194
    .line 195
    iget-object p1, p1, Ls/i;->l:Landroid/os/Handler;

    .line 196
    .line 197
    invoke-virtual {p1, v3, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 202
    .line 203
    .line 204
    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 205
    iget-object p1, p2, Ls/j;->a:Landroid/app/NotificationManager;

    .line 206
    .line 207
    invoke-virtual {p1, v4, v2}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :goto_2
    :try_start_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 212
    throw p1

    .line 213
    :cond_4
    iget-object p1, p2, Ls/j;->a:Landroid/app/NotificationManager;

    .line 214
    .line 215
    invoke-virtual {p1, v4, v2, v0}, Landroid/app/NotificationManager;->notify(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 216
    .line 217
    .line 218
    :cond_5
    return-void
.end method

.method public z(ZZ)V
    .locals 3

    .line 1
    iget-object v0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/Context;

    .line 4
    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    iget-object v1, p0, LT2/d;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Landroid/net/wifi/WifiManager$WifiLock;

    .line 10
    .line 11
    if-nez v1, :cond_2

    .line 12
    .line 13
    const-string v1, "android.permission.WAKE_LOCK"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const-string v2, "WifiLockManager"

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    const-string p1, "WAKE_LOCK permission not granted, can\'t acquire wake lock for playback"

    .line 24
    .line 25
    invoke-static {v2, p1}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "wifi"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroid/net/wifi/WifiManager;

    .line 40
    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    const-string p1, "WifiManager is null, therefore not creating the WifiLock."

    .line 44
    .line 45
    invoke-static {v2, p1}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    const/4 v1, 0x3

    .line 50
    const-string v2, "ExoPlayer:WifiLockManager"

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Landroid/net/wifi/WifiManager;->createWifiLock(ILjava/lang/String;)Landroid/net/wifi/WifiManager$WifiLock;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-virtual {v0, v1}, Landroid/net/wifi/WifiManager$WifiLock;->setReferenceCounted(Z)V

    .line 60
    .line 61
    .line 62
    :cond_2
    iget-object v0, p0, LT2/d;->l:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Landroid/net/wifi/WifiManager$WifiLock;

    .line 65
    .line 66
    if-nez v0, :cond_3

    .line 67
    .line 68
    return-void

    .line 69
    :cond_3
    if-eqz p1, :cond_4

    .line 70
    .line 71
    if-eqz p2, :cond_4

    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->acquire()V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_4
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->release()V

    .line 78
    .line 79
    .line 80
    return-void
.end method
