.class public final synthetic LL2/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/a;


# instance fields
.field public final synthetic k:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic l:Lk/W0;

.field public final synthetic m:LM2/f;

.field public final synthetic n:LL2/X;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;Lk/W0;LM2/f;LL2/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/m;->k:Lcom/mindcloudgo/go/MainActivity;

    iput-object p2, p0, LL2/m;->l:Lk/W0;

    iput-object p3, p0, LL2/m;->m:LM2/f;

    iput-object p4, p0, LL2/m;->n:LL2/X;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v5, p0, LL2/m;->l:Lk/W0;

    .line 2
    .line 3
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 4
    .line 5
    const-wide/16 v0, 0x1388

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {v5, v0, v1}, Lk/W0;->n(J)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    invoke-static {v0}, Lw1/g;->e(Ljava/lang/Throwable;)Lw3/d;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 22
    .line 23
    instance-of v2, v0, Lw3/d;

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    move-object v0, v1

    .line 28
    :cond_0
    check-cast v0, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    iget-object v2, p0, LL2/m;->k:Lcom/mindcloudgo/go/MainActivity;

    .line 35
    .line 36
    iget-object v6, v2, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 37
    .line 38
    new-instance v0, LL2/L;

    .line 39
    .line 40
    iget-object v1, p0, LL2/m;->m:LM2/f;

    .line 41
    .line 42
    iget-object v3, p0, LL2/m;->n:LL2/X;

    .line 43
    .line 44
    invoke-direct/range {v0 .. v5}, LL2/L;-><init>(LM2/f;Lcom/mindcloudgo/go/MainActivity;LL2/X;ZLk/W0;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v6, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 48
    .line 49
    .line 50
    sget-object v0, Lw3/h;->a:Lw3/h;

    .line 51
    .line 52
    return-object v0
.end method
