.class public final synthetic LL2/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic m:LM2/f;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;LM2/f;I)V
    .locals 0

    .line 1
    iput p3, p0, LL2/t;->k:I

    iput-object p1, p0, LL2/t;->l:Lcom/mindcloudgo/go/MainActivity;

    iput-object p2, p0, LL2/t;->m:LM2/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LL2/t;->k:I

    .line 2
    .line 3
    iget-object v1, p0, LL2/t;->m:LM2/f;

    .line 4
    .line 5
    iget-object v2, p0, LL2/t;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 11
    .line 12
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeCloseProject()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, v2, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 17
    .line 18
    new-instance v3, LL2/H;

    .line 19
    .line 20
    const/4 v4, 0x3

    .line 21
    invoke-direct {v3, v1, v0, v4}, LL2/H;-><init>(LM2/f;II)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_0
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 29
    .line 30
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeDisconnectDevice()V

    .line 31
    .line 32
    .line 33
    new-instance v0, LL2/K;

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    invoke-direct {v0, v1, v3}, LL2/K;-><init>(LM2/f;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
