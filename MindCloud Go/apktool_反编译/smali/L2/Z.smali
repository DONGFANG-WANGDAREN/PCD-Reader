.class public final LL2/Z;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:Landroid/net/Network;

.field public final synthetic b:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Landroid/net/ConnectivityManager;

.field public final synthetic e:LK3/o;

.field public final synthetic f:LM2/f;


# direct methods
.method public constructor <init>(Landroid/net/Network;Lcom/mindcloudgo/go/MainActivity;Ljava/lang/String;Landroid/net/ConnectivityManager;LK3/o;LM2/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/Z;->a:Landroid/net/Network;

    .line 2
    .line 3
    iput-object p2, p0, LL2/Z;->b:Lcom/mindcloudgo/go/MainActivity;

    .line 4
    .line 5
    iput-object p3, p0, LL2/Z;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LL2/Z;->d:Landroid/net/ConnectivityManager;

    .line 8
    .line 9
    iput-object p5, p0, LL2/Z;->e:LK3/o;

    .line 10
    .line 11
    iput-object p6, p0, LL2/Z;->f:LM2/f;

    .line 12
    .line 13
    invoke-direct {p0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onAvailable(Landroid/net/Network;)V
    .locals 4

    .line 1
    const-string v0, "network"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL2/Z;->a:Landroid/net/Network;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object v0, p0, LL2/Z;->b:Lcom/mindcloudgo/go/MainActivity;

    .line 18
    .line 19
    iput-object p1, v0, Lcom/mindcloudgo/go/MainActivity;->O:Landroid/net/Network;

    .line 20
    .line 21
    iget-object v1, p0, LL2/Z;->c:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v1, v0, Lcom/mindcloudgo/go/MainActivity;->P:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v1, p0, LL2/Z;->d:Landroid/net/ConnectivityManager;

    .line 26
    .line 27
    monitor-enter v0

    .line 28
    :try_start_0
    invoke-virtual {v1, p1}, Landroid/net/ConnectivityManager;->bindProcessToNetwork(Landroid/net/Network;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    iput-object p1, v0, Lcom/mindcloudgo/go/MainActivity;->R:LL2/X;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_2

    .line 40
    :cond_1
    :goto_0
    monitor-exit v0

    .line 41
    iget-object p1, p0, LL2/Z;->e:LK3/o;

    .line 42
    .line 43
    iget-object v0, p0, LL2/Z;->b:Lcom/mindcloudgo/go/MainActivity;

    .line 44
    .line 45
    iget-object v1, p0, LL2/Z;->f:LM2/f;

    .line 46
    .line 47
    iget-boolean v2, p1, LK3/o;->k:Z

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    :goto_1
    return-void

    .line 52
    :cond_2
    const/4 v2, 0x1

    .line 53
    iput-boolean v2, p1, LK3/o;->k:Z

    .line 54
    .line 55
    new-instance p1, LL2/I;

    .line 56
    .line 57
    const/4 v3, 0x5

    .line 58
    invoke-direct {p1, v1, v2, v3}, LL2/I;-><init>(Ljava/lang/Object;ZI)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    throw p1
.end method

.method public final onLost(Landroid/net/Network;)V
    .locals 4

    .line 1
    const-string v0, "network"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL2/Z;->b:Lcom/mindcloudgo/go/MainActivity;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/mindcloudgo/go/MainActivity;->O:Landroid/net/Network;

    .line 9
    .line 10
    invoke-static {v0, p1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LL2/Z;->b:Lcom/mindcloudgo/go/MainActivity;

    .line 18
    .line 19
    iput-object v1, v0, Lcom/mindcloudgo/go/MainActivity;->O:Landroid/net/Network;

    .line 20
    .line 21
    iput-object v1, v0, Lcom/mindcloudgo/go/MainActivity;->P:Ljava/lang/String;

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, LL2/Z;->b:Lcom/mindcloudgo/go/MainActivity;

    .line 24
    .line 25
    iget-object v2, p0, LL2/Z;->d:Landroid/net/ConnectivityManager;

    .line 26
    .line 27
    monitor-enter v0

    .line 28
    :try_start_0
    invoke-virtual {v2}, Landroid/net/ConnectivityManager;->getBoundNetworkForProcess()Landroid/net/Network;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-static {v3, p1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {v2, v1}, Landroid/net/ConnectivityManager;->bindProcessToNetwork(Landroid/net/Network;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 p1, 0x0

    .line 47
    :goto_0
    if-eqz p1, :cond_2

    .line 48
    .line 49
    iput-object v1, v0, Lcom/mindcloudgo/go/MainActivity;->R:LL2/X;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    :goto_1
    monitor-exit v0

    .line 55
    return-void

    .line 56
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    throw p1
.end method

.method public final onUnavailable()V
    .locals 5

    .line 1
    iget-object v0, p0, LL2/Z;->d:Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {v0, p0}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    invoke-static {v0}, Lw1/g;->e(Ljava/lang/Throwable;)Lw3/d;

    .line 9
    .line 10
    .line 11
    :goto_0
    iget-object v0, p0, LL2/Z;->b:Lcom/mindcloudgo/go/MainActivity;

    .line 12
    .line 13
    iget-object v1, v0, Lcom/mindcloudgo/go/MainActivity;->N:LL2/Z;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-ne v1, p0, :cond_0

    .line 17
    .line 18
    iput-object v2, v0, Lcom/mindcloudgo/go/MainActivity;->N:LL2/Z;

    .line 19
    .line 20
    :cond_0
    iput-object v2, v0, Lcom/mindcloudgo/go/MainActivity;->O:Landroid/net/Network;

    .line 21
    .line 22
    iput-object v2, v0, Lcom/mindcloudgo/go/MainActivity;->P:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v1, p0, LL2/Z;->e:LK3/o;

    .line 25
    .line 26
    iget-boolean v2, v1, LK3/o;->k:Z

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/4 v2, 0x1

    .line 32
    iput-boolean v2, v1, LK3/o;->k:Z

    .line 33
    .line 34
    new-instance v1, LL2/I;

    .line 35
    .line 36
    const/4 v2, 0x5

    .line 37
    iget-object v3, p0, LL2/Z;->f:LM2/f;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-direct {v1, v3, v4, v2}, LL2/I;-><init>(Ljava/lang/Object;ZI)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 44
    .line 45
    .line 46
    :goto_1
    return-void
.end method
