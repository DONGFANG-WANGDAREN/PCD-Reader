.class public final synthetic LL2/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:I

.field public final synthetic n:F

.field public final synthetic o:I

.field public final synthetic p:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic q:LM2/f;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;IFILcom/mindcloudgo/go/MainActivity;LM2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/u;->k:Ljava/lang/String;

    iput-object p2, p0, LL2/u;->l:Ljava/lang/String;

    iput p3, p0, LL2/u;->m:I

    iput p4, p0, LL2/u;->n:F

    iput p5, p0, LL2/u;->o:I

    iput-object p6, p0, LL2/u;->p:Lcom/mindcloudgo/go/MainActivity;

    iput-object p7, p0, LL2/u;->q:LM2/f;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 2
    .line 3
    iget-object v0, p0, LL2/u;->k:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, LL2/u;->l:Ljava/lang/String;

    .line 6
    .line 7
    iget v2, p0, LL2/u;->m:I

    .line 8
    .line 9
    iget v3, p0, LL2/u;->n:F

    .line 10
    .line 11
    iget v4, p0, LL2/u;->o:I

    .line 12
    .line 13
    invoke-static {v0, v1, v2, v3, v4}, Lcom/mindcloudgo/go/McgNative;->nativeExportProjectCloud(Ljava/lang/String;Ljava/lang/String;IFI)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    new-instance v1, LL2/H;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    iget-object v3, p0, LL2/u;->q:LM2/f;

    .line 21
    .line 22
    invoke-direct {v1, v3, v0, v2}, LL2/H;-><init>(LM2/f;II)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LL2/u;->p:Lcom/mindcloudgo/go/MainActivity;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
