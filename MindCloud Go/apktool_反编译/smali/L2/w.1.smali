.class public final synthetic LL2/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/mindcloudgo/go/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, LL2/w;->k:I

    iput-object p1, p0, LL2/w;->l:Lcom/mindcloudgo/go/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LL2/w;->k:I

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LL2/w;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 15
    .line 16
    new-instance v2, LL2/E;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-direct {v2, v0, p1, v3}, LL2/E;-><init>(Lcom/mindcloudgo/go/MainActivity;II)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 23
    .line 24
    .line 25
    :goto_0
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 26
    .line 27
    return-object p1

    .line 28
    :pswitch_0
    iget-object v0, p0, LL2/w;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 29
    .line 30
    iget-object v1, v0, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 31
    .line 32
    new-instance v2, LL2/E;

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    invoke-direct {v2, v0, p1, v3}, LL2/E;-><init>(Lcom/mindcloudgo/go/MainActivity;II)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
