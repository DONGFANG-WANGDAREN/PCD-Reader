.class public final synthetic LL2/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;ILjava/lang/String;I)V
    .locals 0

    .line 1
    iput p4, p0, LL2/F;->k:I

    iput-object p1, p0, LL2/F;->l:Lcom/mindcloudgo/go/MainActivity;

    iput p2, p0, LL2/F;->m:I

    iput-object p3, p0, LL2/F;->n:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LL2/F;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL2/F;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/mindcloudgo/go/MainActivity;->b0:Lh3/g;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget v1, p0, LL2/F;->m:I

    .line 13
    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Lw3/c;

    .line 19
    .line 20
    const-string v3, "action"

    .line 21
    .line 22
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Lw3/c;

    .line 26
    .line 27
    const-string v3, "json"

    .line 28
    .line 29
    iget-object v4, p0, LL2/F;->n:Ljava/lang/String;

    .line 30
    .line 31
    invoke-direct {v1, v3, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    filled-new-array {v2, v1}, [Lw3/c;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void

    .line 46
    :pswitch_0
    iget-object v0, p0, LL2/F;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/mindcloudgo/go/MainActivity;->Z:Lh3/g;

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    iget v1, p0, LL2/F;->m:I

    .line 53
    .line 54
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    new-instance v2, Lw3/c;

    .line 59
    .line 60
    const-string v3, "action"

    .line 61
    .line 62
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    new-instance v1, Lw3/c;

    .line 66
    .line 67
    const-string v3, "json"

    .line 68
    .line 69
    iget-object v4, p0, LL2/F;->n:Ljava/lang/String;

    .line 70
    .line 71
    invoke-direct {v1, v3, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    filled-new-array {v2, v1}, [Lw3/c;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    return-void

    .line 86
    :pswitch_1
    iget-object v0, p0, LL2/F;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 87
    .line 88
    iget-object v0, v0, Lcom/mindcloudgo/go/MainActivity;->f0:Lh3/g;

    .line 89
    .line 90
    if-eqz v0, :cond_2

    .line 91
    .line 92
    iget v1, p0, LL2/F;->m:I

    .line 93
    .line 94
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    new-instance v2, Lw3/c;

    .line 99
    .line 100
    const-string v3, "progress"

    .line 101
    .line 102
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    new-instance v1, Lw3/c;

    .line 106
    .line 107
    const-string v3, "message"

    .line 108
    .line 109
    iget-object v4, p0, LL2/F;->n:Ljava/lang/String;

    .line 110
    .line 111
    invoke-direct {v1, v3, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    filled-new-array {v2, v1}, [Lw3/c;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :cond_2
    return-void

    .line 126
    :pswitch_2
    iget-object v0, p0, LL2/F;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 127
    .line 128
    iget-object v0, v0, Lcom/mindcloudgo/go/MainActivity;->W:Lh3/g;

    .line 129
    .line 130
    if-eqz v0, :cond_3

    .line 131
    .line 132
    iget v1, p0, LL2/F;->m:I

    .line 133
    .line 134
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    new-instance v2, Lw3/c;

    .line 139
    .line 140
    const-string v3, "progress"

    .line 141
    .line 142
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    new-instance v1, Lw3/c;

    .line 146
    .line 147
    const-string v3, "message"

    .line 148
    .line 149
    iget-object v4, p0, LL2/F;->n:Ljava/lang/String;

    .line 150
    .line 151
    invoke-direct {v1, v3, v4}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    filled-new-array {v2, v1}, [Lw3/c;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :cond_3
    return-void

    .line 166
    nop

    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
