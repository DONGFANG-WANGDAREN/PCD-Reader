.class public final synthetic LL2/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic l:LL2/Z;

.field public final synthetic m:Landroid/net/ConnectivityManager;

.field public final synthetic n:Landroid/net/NetworkRequest;

.field public final synthetic o:LK3/o;

.field public final synthetic p:LM2/f;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;LL2/Z;Landroid/net/ConnectivityManager;Landroid/net/NetworkRequest;LK3/o;LM2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/Q;->k:Lcom/mindcloudgo/go/MainActivity;

    iput-object p2, p0, LL2/Q;->l:LL2/Z;

    iput-object p3, p0, LL2/Q;->m:Landroid/net/ConnectivityManager;

    iput-object p4, p0, LL2/Q;->n:Landroid/net/NetworkRequest;

    iput-object p5, p0, LL2/Q;->o:LK3/o;

    iput-object p6, p0, LL2/Q;->p:LM2/f;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LL2/Q;->m:Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    iget-object v1, p0, LL2/Q;->n:Landroid/net/NetworkRequest;

    .line 4
    .line 5
    iget-object v2, p0, LL2/Q;->k:Lcom/mindcloudgo/go/MainActivity;

    .line 6
    .line 7
    iget-object v3, v2, Lcom/mindcloudgo/go/MainActivity;->N:LL2/Z;

    .line 8
    .line 9
    iget-object v4, p0, LL2/Q;->l:LL2/Z;

    .line 10
    .line 11
    if-eq v3, v4, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    :try_start_0
    invoke-virtual {v0, v1, v4}, Landroid/net/ConnectivityManager;->requestNetwork(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception v0

    .line 19
    const/4 v1, 0x0

    .line 20
    iput-object v1, v2, Lcom/mindcloudgo/go/MainActivity;->N:LL2/Z;

    .line 21
    .line 22
    iput-object v1, v2, Lcom/mindcloudgo/go/MainActivity;->O:Landroid/net/Network;

    .line 23
    .line 24
    iput-object v1, v2, Lcom/mindcloudgo/go/MainActivity;->P:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v2, p0, LL2/Q;->o:LK3/o;

    .line 27
    .line 28
    iget-boolean v3, v2, LK3/o;->k:Z

    .line 29
    .line 30
    if-nez v3, :cond_1

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    iput-boolean v3, v2, LK3/o;->k:Z

    .line 34
    .line 35
    const-string v2, "WIFI_REQUEST_FAILED"

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v3, p0, LL2/Q;->p:LM2/f;

    .line 42
    .line 43
    invoke-virtual {v3, v2, v0, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_0
    return-void
.end method
