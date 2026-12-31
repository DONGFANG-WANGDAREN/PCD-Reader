.class public final synthetic LL2/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/o;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/mindcloudgo/go/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, LL2/v;->k:I

    iput-object p1, p0, LL2/v;->l:Lcom/mindcloudgo/go/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, LL2/v;->k:I

    .line 2
    .line 3
    const-string v1, "message"

    .line 4
    .line 5
    sget-object v2, Lw3/h;->a:Lw3/h;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/lang/Double;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 13
    .line 14
    .line 15
    move-result-wide v5

    .line 16
    check-cast p2, Ljava/lang/Double;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 19
    .line 20
    .line 21
    move-result-wide v7

    .line 22
    check-cast p3, Ljava/lang/Double;

    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    .line 25
    .line 26
    .line 27
    move-result-wide v9

    .line 28
    iget-object v4, p0, LL2/v;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 29
    .line 30
    iget-object p1, v4, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 31
    .line 32
    new-instance v3, LL2/U;

    .line 33
    .line 34
    invoke-direct/range {v3 .. v10}, LL2/U;-><init>(Lcom/mindcloudgo/go/MainActivity;DDD)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 38
    .line 39
    .line 40
    return-object v2

    .line 41
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    check-cast p2, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    move-object v8, p3

    .line 54
    check-cast v8, Ljava/lang/String;

    .line 55
    .line 56
    sget-object p1, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 57
    .line 58
    invoke-static {v8, v1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget-object v7, p0, LL2/v;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 62
    .line 63
    iget-object p1, v7, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 64
    .line 65
    new-instance v3, LL2/O;

    .line 66
    .line 67
    const/4 v6, 0x0

    .line 68
    invoke-direct/range {v3 .. v8}, LL2/O;-><init>(IIILcom/mindcloudgo/go/MainActivity;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 72
    .line 73
    .line 74
    return-object v2

    .line 75
    :pswitch_1
    check-cast p1, Ljava/lang/Integer;

    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    check-cast p2, Ljava/lang/Float;

    .line 82
    .line 83
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    check-cast p3, Ljava/lang/String;

    .line 88
    .line 89
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 90
    .line 91
    invoke-static {p3, v1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, LL2/v;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 95
    .line 96
    iget-object v1, v0, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 97
    .line 98
    new-instance v3, LL2/P;

    .line 99
    .line 100
    invoke-direct {v3, v0, p1, p2, p3}, LL2/P;-><init>(Lcom/mindcloudgo/go/MainActivity;IFLjava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 104
    .line 105
    .line 106
    return-object v2

    .line 107
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 108
    .line 109
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    check-cast p2, Ljava/lang/Integer;

    .line 114
    .line 115
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    move-object v8, p3

    .line 120
    check-cast v8, Ljava/lang/String;

    .line 121
    .line 122
    sget-object p1, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 123
    .line 124
    invoke-static {v8, v1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget-object v7, p0, LL2/v;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 128
    .line 129
    iget-object p1, v7, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 130
    .line 131
    new-instance v3, LL2/O;

    .line 132
    .line 133
    const/4 v6, 0x1

    .line 134
    invoke-direct/range {v3 .. v8}, LL2/O;-><init>(IIILcom/mindcloudgo/go/MainActivity;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 138
    .line 139
    .line 140
    return-object v2

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
