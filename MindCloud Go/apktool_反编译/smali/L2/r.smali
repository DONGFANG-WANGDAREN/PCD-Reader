.class public final synthetic LL2/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/a;


# instance fields
.field public final synthetic k:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic l:LM2/f;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;LM2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/r;->k:Lcom/mindcloudgo/go/MainActivity;

    iput-object p2, p0, LL2/r;->l:LM2/f;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LL2/r;->k:Lcom/mindcloudgo/go/MainActivity;

    .line 2
    .line 3
    iget-object v1, p0, LL2/r;->l:LM2/f;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 8
    .line 9
    const/4 v4, 0x3

    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    new-instance v2, Lk/W0;

    .line 13
    .line 14
    invoke-direct {v2, v0, v4}, Lk/W0;-><init>(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    iput-object v2, v0, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 18
    .line 19
    :cond_0
    const-wide/16 v5, 0x1388

    .line 20
    .line 21
    invoke-virtual {v2, v5, v6}, Lk/W0;->n(J)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_2

    .line 26
    .line 27
    monitor-enter v0

    .line 28
    :try_start_0
    sget-object v5, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 29
    .line 30
    invoke-virtual {v2}, Lk/W0;->c()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    iput-object v5, v0, Lcom/mindcloudgo/go/MainActivity;->R:LL2/X;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :goto_0
    monitor-exit v0

    .line 43
    new-instance v0, LL2/I;

    .line 44
    .line 45
    invoke-direct {v0, v1, v2, v4}, LL2/I;-><init>(Ljava/lang/Object;ZI)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw v1

    .line 54
    :cond_2
    new-instance v0, LL2/K;

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-direct {v0, v1, v2}, LL2/K;-><init>(LM2/f;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 61
    .line 62
    .line 63
    :goto_2
    sget-object v0, Lw3/h;->a:Lw3/h;

    .line 64
    .line 65
    return-object v0
.end method
