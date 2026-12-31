.class public final synthetic LL2/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LL2/k;


# direct methods
.method public synthetic constructor <init>(LL2/k;I)V
    .locals 0

    .line 1
    iput p2, p0, LL2/i;->k:I

    iput-object p1, p0, LL2/i;->l:LL2/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget v0, p0, LL2/i;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL2/i;->l:LL2/k;

    .line 7
    .line 8
    iget-object v1, v0, LL2/k;->t:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 9
    .line 10
    iget-object v2, v0, LL2/k;->n:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    :cond_0
    :goto_0
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-nez v3, :cond_1

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-nez v3, :cond_5

    .line 23
    .line 24
    :cond_1
    :try_start_0
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 25
    .line 26
    const-wide/16 v4, 0x1f4

    .line 27
    .line 28
    invoke-virtual {v1, v4, v5, v3}, Ljava/util/concurrent/ArrayBlockingQueue;->poll(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, [B

    .line 33
    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    array-length v4, v3

    .line 38
    iget-object v5, v0, LL2/k;->u:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    add-int/2addr v6, v4

    .line 45
    const/high16 v7, 0x200000

    .line 46
    .line 47
    if-le v6, v7, :cond_3

    .line 48
    .line 49
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 50
    .line 51
    .line 52
    :cond_3
    const/4 v6, 0x0

    .line 53
    :goto_1
    if-ge v6, v4, :cond_4

    .line 54
    .line 55
    aget-byte v7, v3, v6

    .line 56
    .line 57
    invoke-static {v7}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    add-int/lit8 v6, v6, 0x1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_4
    array-length v3, v3

    .line 68
    const/16 v4, 0x400

    .line 69
    .line 70
    if-ge v3, v4, :cond_0

    .line 71
    .line 72
    invoke-virtual {v0}, LL2/k;->b()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :catch_0
    move-exception v3

    .line 77
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-eqz v4, :cond_0

    .line 82
    .line 83
    const-string v4, "FrontUsbPreview"

    .line 84
    .line 85
    const-string v5, "decode loop error"

    .line 86
    .line 87
    invoke-static {v4, v5, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :catch_1
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-nez v3, :cond_0

    .line 96
    .line 97
    :cond_5
    return-void

    .line 98
    :pswitch_0
    iget-object v0, p0, LL2/i;->l:LL2/k;

    .line 99
    .line 100
    iget-object v1, v0, LL2/k;->t:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 101
    .line 102
    iget-object v2, v0, LL2/k;->n:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 103
    .line 104
    const-string v3, "FrontUsbPreview"

    .line 105
    .line 106
    const v4, 0xffff

    .line 107
    .line 108
    .line 109
    new-array v5, v4, [B

    .line 110
    .line 111
    :cond_6
    :goto_2
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    if-eqz v6, :cond_a

    .line 116
    .line 117
    :try_start_1
    new-instance v6, Ljava/net/DatagramPacket;

    .line 118
    .line 119
    invoke-direct {v6, v5, v4}, Ljava/net/DatagramPacket;-><init>([BI)V

    .line 120
    .line 121
    .line 122
    iget-object v7, v0, LL2/k;->o:Ljava/net/DatagramSocket;

    .line 123
    .line 124
    if-eqz v7, :cond_7

    .line 125
    .line 126
    invoke-virtual {v7, v6}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V

    .line 127
    .line 128
    .line 129
    goto :goto_3

    .line 130
    :catch_2
    move-exception v6

    .line 131
    goto :goto_5

    .line 132
    :catch_3
    move-exception v6

    .line 133
    goto/16 :goto_6

    .line 134
    .line 135
    :cond_7
    :goto_3
    invoke-virtual {v6}, Ljava/net/DatagramPacket;->getLength()I

    .line 136
    .line 137
    .line 138
    move-result v7

    .line 139
    if-lez v7, :cond_6

    .line 140
    .line 141
    invoke-virtual {v6}, Ljava/net/DatagramPacket;->getLength()I

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    invoke-virtual {v0, v7}, LL2/k;->d(I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v6}, Ljava/net/DatagramPacket;->getData()[B

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    const-string v8, "getData(...)"

    .line 153
    .line 154
    invoke-static {v7, v8}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v6}, Ljava/net/DatagramPacket;->getLength()I

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    invoke-static {v7, v6}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    const-string v7, "copyOf(...)"

    .line 166
    .line 167
    invoke-static {v6, v7}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, v6}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v7

    .line 174
    if-eqz v7, :cond_8

    .line 175
    .line 176
    goto :goto_4

    .line 177
    :cond_8
    invoke-virtual {v1}, Ljava/util/concurrent/ArrayBlockingQueue;->poll()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1, v6}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v6

    .line 184
    if-nez v6, :cond_9

    .line 185
    .line 186
    const-string v6, "drop udp packet: queue full"

    .line 187
    .line 188
    invoke-static {v3, v6}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 189
    .line 190
    .line 191
    :cond_9
    :goto_4
    iget-wide v6, v0, LL2/k;->w:J

    .line 192
    .line 193
    const-wide/16 v8, 0x1

    .line 194
    .line 195
    add-long/2addr v6, v8

    .line 196
    iput-wide v6, v0, LL2/k;->w:J

    .line 197
    .line 198
    const-wide/16 v8, 0x12c

    .line 199
    .line 200
    rem-long v8, v6, v8

    .line 201
    .line 202
    const-wide/16 v10, 0x0

    .line 203
    .line 204
    cmp-long v8, v8, v10

    .line 205
    .line 206
    if-nez v8, :cond_6

    .line 207
    .line 208
    invoke-virtual {v1}, Ljava/util/concurrent/ArrayBlockingQueue;->size()I

    .line 209
    .line 210
    .line 211
    move-result v8

    .line 212
    new-instance v9, Ljava/lang/StringBuilder;

    .line 213
    .line 214
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 215
    .line 216
    .line 217
    const-string v10, "udp packets="

    .line 218
    .line 219
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v9, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    const-string v6, " queue="

    .line 226
    .line 227
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v6

    .line 237
    invoke-static {v3, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/net/SocketException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 238
    .line 239
    .line 240
    goto/16 :goto_2

    .line 241
    .line 242
    :goto_5
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 243
    .line 244
    .line 245
    move-result v7

    .line 246
    if-eqz v7, :cond_6

    .line 247
    .line 248
    const-string v7, "udp receive error"

    .line 249
    .line 250
    invoke-static {v3, v7, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 251
    .line 252
    .line 253
    goto/16 :goto_2

    .line 254
    .line 255
    :goto_6
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 256
    .line 257
    .line 258
    move-result v7

    .line 259
    if-eqz v7, :cond_6

    .line 260
    .line 261
    const-string v7, "udp socket error"

    .line 262
    .line 263
    invoke-static {v3, v7, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 264
    .line 265
    .line 266
    goto/16 :goto_2

    .line 267
    .line 268
    :cond_a
    return-void

    .line 269
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
