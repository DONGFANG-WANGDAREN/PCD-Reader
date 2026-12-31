.class public final synthetic LL2/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/Function;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/mindcloudgo/go/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, LL2/y;->k:I

    iput-object p1, p0, LL2/y;->l:Lcom/mindcloudgo/go/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Integer;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Object;)V
    .locals 11

    .line 1
    iget v0, p0, LL2/y;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    check-cast p2, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    check-cast p3, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    move-object v6, p4

    .line 23
    check-cast v6, Ljava/lang/String;

    .line 24
    .line 25
    sget-object p1, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 26
    .line 27
    iget-object v5, p0, LL2/y;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 28
    .line 29
    iget-object p1, v5, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 30
    .line 31
    new-instance v1, LL2/S;

    .line 32
    .line 33
    invoke-direct/range {v1 .. v6}, LL2/S;-><init>(IIILcom/mindcloudgo/go/MainActivity;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    check-cast p2, Ljava/lang/Double;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 47
    .line 48
    .line 49
    move-result-wide v5

    .line 50
    check-cast p3, Ljava/lang/Double;

    .line 51
    .line 52
    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    .line 53
    .line 54
    .line 55
    move-result-wide v7

    .line 56
    check-cast p4, Ljava/lang/Double;

    .line 57
    .line 58
    invoke-virtual {p4}, Ljava/lang/Double;->doubleValue()D

    .line 59
    .line 60
    .line 61
    move-result-wide v9

    .line 62
    iget-object v3, p0, LL2/y;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 63
    .line 64
    iget-object p1, v3, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 65
    .line 66
    new-instance v2, LL2/T;

    .line 67
    .line 68
    invoke-direct/range {v2 .. v10}, LL2/T;-><init>(Lcom/mindcloudgo/go/MainActivity;IDDD)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
