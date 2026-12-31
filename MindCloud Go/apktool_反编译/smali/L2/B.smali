.class public final synthetic LL2/B;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lb0/a0;Landroid/util/Pair;Lr0/t;Lo0/g;I)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LL2/B;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/B;->l:Ljava/lang/Object;

    iput-object p2, p0, LL2/B;->p:Ljava/lang/Object;

    iput-object p3, p0, LL2/B;->n:Ljava/lang/Object;

    iput-object p4, p0, LL2/B;->o:Ljava/lang/Object;

    iput p5, p0, LL2/B;->m:I

    return-void
.end method

.method public synthetic constructor <init>(Lk/W0;ILjava/io/Serializable;Lcom/mindcloudgo/go/MainActivity;LM2/f;I)V
    .locals 0

    .line 2
    iput p6, p0, LL2/B;->k:I

    iput-object p1, p0, LL2/B;->l:Ljava/lang/Object;

    iput p2, p0, LL2/B;->m:I

    iput-object p3, p0, LL2/B;->p:Ljava/lang/Object;

    iput-object p4, p0, LL2/B;->n:Ljava/lang/Object;

    iput-object p5, p0, LL2/B;->o:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    .line 1
    iget v0, p0, LL2/B;->k:I

    .line 2
    .line 3
    const-string v1, "CellularSocketHelper"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget v3, p0, LL2/B;->m:I

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    iget-object v5, p0, LL2/B;->o:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v6, p0, LL2/B;->n:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v7, p0, LL2/B;->p:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v8, p0, LL2/B;->l:Ljava/lang/Object;

    .line 16
    .line 17
    packed-switch v0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    check-cast v8, Lb0/a0;

    .line 21
    .line 22
    check-cast v7, Landroid/util/Pair;

    .line 23
    .line 24
    move-object v12, v6

    .line 25
    check-cast v12, Lr0/t;

    .line 26
    .line 27
    move-object v13, v5

    .line 28
    check-cast v13, Lo0/g;

    .line 29
    .line 30
    iget-object v0, v8, Lb0/a0;->b:Lb0/d0;

    .line 31
    .line 32
    iget-object v9, v0, Lb0/d0;->h:Lc0/f;

    .line 33
    .line 34
    iget-object v0, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result v10

    .line 42
    iget-object v0, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v11, v0

    .line 45
    check-cast v11, Lr0/B;

    .line 46
    .line 47
    iget v14, p0, LL2/B;->m:I

    .line 48
    .line 49
    invoke-virtual/range {v9 .. v14}, Lc0/f;->y(ILr0/B;Lr0/t;Lo0/g;I)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :pswitch_0
    check-cast v8, Lk/W0;

    .line 54
    .line 55
    check-cast v7, [B

    .line 56
    .line 57
    check-cast v6, Lcom/mindcloudgo/go/MainActivity;

    .line 58
    .line 59
    check-cast v5, LM2/f;

    .line 60
    .line 61
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 62
    .line 63
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    iget-object v0, v8, Lk/W0;->m:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 69
    .line 70
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    invoke-virtual {v0, v8}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, LL2/f;

    .line 79
    .line 80
    if-nez v0, :cond_0

    .line 81
    .line 82
    :goto_0
    move v2, v4

    .line 83
    goto :goto_1

    .line 84
    :cond_0
    :try_start_0
    iget-object v0, v0, LL2/f;->c:Ljava/io/OutputStream;

    .line 85
    .line 86
    invoke-virtual {v0, v7}, Ljava/io/OutputStream;->write([B)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :catch_0
    move-exception v0

    .line 94
    new-instance v2, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v7, "\u53d1\u9001\u5b57\u8282\u5931\u8d25: socketId="

    .line 97
    .line 98
    invoke-direct {v2, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :goto_1
    new-instance v0, LL2/I;

    .line 113
    .line 114
    const/4 v1, 0x4

    .line 115
    invoke-direct {v0, v5, v2, v1}, LL2/I;-><init>(Ljava/lang/Object;ZI)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v6, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :pswitch_1
    check-cast v8, Lk/W0;

    .line 123
    .line 124
    check-cast v7, Ljava/lang/String;

    .line 125
    .line 126
    check-cast v6, Lcom/mindcloudgo/go/MainActivity;

    .line 127
    .line 128
    check-cast v5, LM2/f;

    .line 129
    .line 130
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 131
    .line 132
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    iget-object v0, v8, Lk/W0;->m:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 138
    .line 139
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    invoke-virtual {v0, v8}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, LL2/f;

    .line 148
    .line 149
    if-nez v0, :cond_1

    .line 150
    .line 151
    :goto_2
    move v2, v4

    .line 152
    goto :goto_3

    .line 153
    :cond_1
    :try_start_1
    iget-object v0, v0, LL2/f;->c:Ljava/io/OutputStream;

    .line 154
    .line 155
    sget-object v8, LT3/a;->a:Ljava/nio/charset/Charset;

    .line 156
    .line 157
    invoke-virtual {v7, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    const-string v8, "getBytes(...)"

    .line 162
    .line 163
    invoke-static {v7, v8}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v7}, Ljava/io/OutputStream;->write([B)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 170
    .line 171
    .line 172
    goto :goto_3

    .line 173
    :catch_1
    move-exception v0

    .line 174
    new-instance v2, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    const-string v7, "\u53d1\u9001\u6570\u636e\u5931\u8d25: socketId="

    .line 177
    .line 178
    invoke-direct {v2, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :goto_3
    new-instance v0, LL2/I;

    .line 193
    .line 194
    invoke-direct {v0, v5, v2, v4}, LL2/I;-><init>(Ljava/lang/Object;ZI)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v6, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 198
    .line 199
    .line 200
    return-void

    .line 201
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
