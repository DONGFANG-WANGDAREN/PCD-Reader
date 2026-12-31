.class public final synthetic LL2/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/mindcloudgo/go/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, LL2/x;->k:I

    iput-object p1, p0, LL2/x;->l:Lcom/mindcloudgo/go/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LL2/x;->k:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "message"

    .line 6
    .line 7
    const-string v4, "json"

    .line 8
    .line 9
    iget-object v5, p0, LL2/x;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 10
    .line 11
    sget-object v6, Lw3/h;->a:Lw3/h;

    .line 12
    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    check-cast p1, Ljava/lang/Long;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    check-cast p2, Ljava/lang/Long;

    .line 23
    .line 24
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    sget-object p1, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 29
    .line 30
    new-instance v0, LL2/W;

    .line 31
    .line 32
    iget-object v1, p0, LL2/x;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 33
    .line 34
    invoke-direct/range {v0 .. v5}, LL2/W;-><init>(Lcom/mindcloudgo/go/MainActivity;JJ)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    return-object v6

    .line 41
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    check-cast p2, Ljava/lang/String;

    .line 48
    .line 49
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 50
    .line 51
    invoke-static {p2, v4}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, v5, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 55
    .line 56
    new-instance v1, LL2/F;

    .line 57
    .line 58
    const/4 v2, 0x2

    .line 59
    invoke-direct {v1, v5, p1, p2, v2}, LL2/F;-><init>(Lcom/mindcloudgo/go/MainActivity;ILjava/lang/String;I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 63
    .line 64
    .line 65
    return-object v6

    .line 66
    :pswitch_1
    check-cast p1, Ljava/lang/Integer;

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    check-cast p2, Ljava/lang/String;

    .line 73
    .line 74
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 75
    .line 76
    invoke-static {p2, v3}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, v5, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 80
    .line 81
    new-instance v1, LL2/F;

    .line 82
    .line 83
    invoke-direct {v1, v5, p1, p2, v2}, LL2/F;-><init>(Lcom/mindcloudgo/go/MainActivity;ILjava/lang/String;I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 87
    .line 88
    .line 89
    return-object v6

    .line 90
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    check-cast p2, Ljava/lang/String;

    .line 97
    .line 98
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 99
    .line 100
    invoke-static {p2, v3}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, v5, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 104
    .line 105
    new-instance v2, LL2/F;

    .line 106
    .line 107
    invoke-direct {v2, v5, p1, p2, v1}, LL2/F;-><init>(Lcom/mindcloudgo/go/MainActivity;ILjava/lang/String;I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 111
    .line 112
    .line 113
    return-object v6

    .line 114
    :pswitch_3
    check-cast p1, Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    check-cast p2, Ljava/lang/Integer;

    .line 121
    .line 122
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    iget-object v0, v5, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 127
    .line 128
    new-instance v2, LL2/G;

    .line 129
    .line 130
    invoke-direct {v2, v5, p1, p2, v1}, LL2/G;-><init>(Lcom/mindcloudgo/go/MainActivity;III)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 134
    .line 135
    .line 136
    return-object v6

    .line 137
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    check-cast p2, Ljava/lang/Integer;

    .line 144
    .line 145
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 146
    .line 147
    .line 148
    move-result p2

    .line 149
    iget-object v0, v5, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 150
    .line 151
    new-instance v1, LL2/G;

    .line 152
    .line 153
    invoke-direct {v1, v5, p1, p2, v2}, LL2/G;-><init>(Lcom/mindcloudgo/go/MainActivity;III)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 157
    .line 158
    .line 159
    return-object v6

    .line 160
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    check-cast p2, Ljava/lang/String;

    .line 167
    .line 168
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 169
    .line 170
    invoke-static {p2, v4}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    iget-object v0, v5, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 174
    .line 175
    new-instance v1, LL2/F;

    .line 176
    .line 177
    const/4 v2, 0x3

    .line 178
    invoke-direct {v1, v5, p1, p2, v2}, LL2/F;-><init>(Lcom/mindcloudgo/go/MainActivity;ILjava/lang/String;I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 182
    .line 183
    .line 184
    return-object v6

    .line 185
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
