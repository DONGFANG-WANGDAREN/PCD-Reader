.class public final synthetic LL2/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:I

.field public final synthetic p:I

.field public final synthetic q:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic r:LM2/f;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;IIIILcom/mindcloudgo/go/MainActivity;LM2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/s;->k:Ljava/lang/String;

    iput-object p2, p0, LL2/s;->l:Ljava/lang/String;

    iput p3, p0, LL2/s;->m:I

    iput p4, p0, LL2/s;->n:I

    iput p5, p0, LL2/s;->o:I

    iput p6, p0, LL2/s;->p:I

    iput-object p7, p0, LL2/s;->q:Lcom/mindcloudgo/go/MainActivity;

    iput-object p8, p0, LL2/s;->r:LM2/f;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 2
    .line 3
    iget-object v1, p0, LL2/s;->k:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LL2/s;->l:Ljava/lang/String;

    .line 6
    .line 7
    iget v3, p0, LL2/s;->m:I

    .line 8
    .line 9
    iget v4, p0, LL2/s;->n:I

    .line 10
    .line 11
    iget v5, p0, LL2/s;->o:I

    .line 12
    .line 13
    iget v6, p0, LL2/s;->p:I

    .line 14
    .line 15
    invoke-static/range {v1 .. v6}, Lcom/mindcloudgo/go/McgNative;->nativeConnectDeviceTyped(Ljava/lang/String;Ljava/lang/String;IIII)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    new-instance v1, LL2/H;

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    iget-object v3, p0, LL2/s;->r:LM2/f;

    .line 23
    .line 24
    invoke-direct {v1, v3, v0, v2}, LL2/H;-><init>(LM2/f;II)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LL2/s;->q:Lcom/mindcloudgo/go/MainActivity;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
