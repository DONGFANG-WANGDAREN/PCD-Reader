.class public final LL2/k;
.super Landroid/view/TextureView;
.source "SourceFile"

# interfaces
.implements Landroid/view/TextureView$SurfaceTextureListener;


# instance fields
.field public final A:Landroid/content/Context;

.field public final k:I

.field public final l:Ljava/lang/String;

.field public final m:Lh3/p;

.field public final n:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public o:Ljava/net/DatagramSocket;

.field public p:Ljava/lang/Thread;

.field public q:Ljava/lang/Thread;

.field public r:Landroid/media/MediaCodec;

.field public s:Landroid/view/Surface;

.field public final t:Ljava/util/concurrent/ArrayBlockingQueue;

.field public final u:Ljava/util/ArrayList;

.field public v:J

.field public w:J

.field public final x:Landroid/os/Handler;

.field public y:J

.field public z:J


# direct methods
.method public constructor <init>(Landroid/content/Context;ILjava/lang/String;Lh3/p;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "statsChannel"

    .line 7
    .line 8
    invoke-static {p4, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Landroid/view/TextureView;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iput p2, p0, LL2/k;->k:I

    .line 15
    .line 16
    iput-object p3, p0, LL2/k;->l:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p4, p0, LL2/k;->m:Lh3/p;

    .line 19
    .line 20
    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 21
    .line 22
    const/4 p3, 0x0

    .line 23
    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, LL2/k;->n:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 27
    .line 28
    new-instance p2, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 29
    .line 30
    const/16 p3, 0x200

    .line 31
    .line 32
    invoke-direct {p2, p3}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    .line 33
    .line 34
    .line 35
    iput-object p2, p0, LL2/k;->t:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 36
    .line 37
    new-instance p2, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p2, p0, LL2/k;->u:Ljava/util/ArrayList;

    .line 43
    .line 44
    new-instance p2, Landroid/os/Handler;

    .line 45
    .line 46
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 51
    .line 52
    .line 53
    iput-object p2, p0, LL2/k;->x:Landroid/os/Handler;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, LL2/k;->A:Landroid/content/Context;

    .line 60
    .line 61
    invoke-virtual {p0, p0}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final a(Ljava/net/DatagramSocket;)V
    .locals 8

    .line 1
    const-string v0, "FrontUsbPreview"

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, LL2/k;->A:Landroid/content/Context;

    .line 4
    .line 5
    const-string v2, "connectivity"

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "null cannot be cast to non-null type android.net.ConnectivityManager"

    .line 12
    .line 13
    invoke-static {v1, v2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v1, Landroid/net/ConnectivityManager;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/net/ConnectivityManager;->getAllNetworks()[Landroid/net/Network;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-string v3, "getAllNetworks(...)"

    .line 23
    .line 24
    invoke-static {v2, v3}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    array-length v3, v2

    .line 28
    const/4 v4, 0x0

    .line 29
    :goto_0
    if-ge v4, v3, :cond_1

    .line 30
    .line 31
    aget-object v5, v2, v4

    .line 32
    .line 33
    invoke-virtual {v1, v5}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    if-eqz v6, :cond_0

    .line 38
    .line 39
    const/4 v7, 0x1

    .line 40
    invoke-virtual {v6, v7}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-eqz v6, :cond_0

    .line 45
    .line 46
    invoke-virtual {v5, p1}, Landroid/net/Network;->bindSocket(Ljava/net/DatagramSocket;)V

    .line 47
    .line 48
    .line 49
    new-instance p1, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    const-string v1, "udp socket bound to WiFi network: "

    .line 55
    .line 56
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :catch_0
    move-exception p1

    .line 71
    goto :goto_1

    .line 72
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    const-string p1, "WiFi network unavailable, udp socket not bound"

    .line 76
    .line 77
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :goto_1
    const-string v1, "bind udp socket to WiFi failed"

    .line 82
    .line 83
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public final b()V
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, LL2/k;->u:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v3

    .line 9
    add-int/lit8 v3, v3, -0x4

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    if-gt v1, v3, :cond_2

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Number;->byteValue()B

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_1

    .line 25
    .line 26
    add-int/lit8 v3, v1, 0x1

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/lang/Number;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/Number;->byteValue()B

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    add-int/lit8 v3, v1, 0x2

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    check-cast v5, Ljava/lang/Number;

    .line 47
    .line 48
    invoke-virtual {v5}, Ljava/lang/Number;->byteValue()B

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-ne v5, v4, :cond_0

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_0
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Ljava/lang/Number;

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Number;->byteValue()B

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-nez v3, :cond_1

    .line 66
    .line 67
    add-int/lit8 v3, v1, 0x3

    .line 68
    .line 69
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Ljava/lang/Number;

    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/lang/Number;->byteValue()B

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-ne v3, v4, :cond_1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    const/4 v1, -0x1

    .line 86
    :goto_1
    if-gez v1, :cond_3

    .line 87
    .line 88
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_3
    if-lez v1, :cond_4

    .line 93
    .line 94
    invoke-virtual {v2, v0, v1}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 99
    .line 100
    .line 101
    :cond_4
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_5

    .line 106
    .line 107
    goto/16 :goto_4

    .line 108
    .line 109
    :cond_5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    new-array v1, v8, [B

    .line 114
    .line 115
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    :goto_2
    if-ge v0, v3, :cond_6

    .line 120
    .line 121
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    const-string v6, "get(...)"

    .line 126
    .line 127
    invoke-static {v5, v6}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    check-cast v5, Ljava/lang/Number;

    .line 131
    .line 132
    invoke-virtual {v5}, Ljava/lang/Number;->byteValue()B

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    aput-byte v5, v1, v0

    .line 137
    .line 138
    add-int/lit8 v0, v0, 0x1

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_6
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 142
    .line 143
    .line 144
    const-string v2, "FrontUsbPreview"

    .line 145
    .line 146
    const-string v0, "access unit too large: "

    .line 147
    .line 148
    iget-object v5, p0, LL2/k;->r:Landroid/media/MediaCodec;

    .line 149
    .line 150
    if-nez v5, :cond_7

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_7
    const-wide/16 v6, 0x1388

    .line 154
    .line 155
    :try_start_0
    invoke-virtual {v5, v6, v7}, Landroid/media/MediaCodec;->dequeueInputBuffer(J)I

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    if-ltz v6, :cond_a

    .line 160
    .line 161
    invoke-virtual {v5, v6}, Landroid/media/MediaCodec;->getInputBuffer(I)Ljava/nio/ByteBuffer;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    if-nez v3, :cond_8

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_8
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v3}, Ljava/nio/Buffer;->capacity()I

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-le v8, v7, :cond_9

    .line 176
    .line 177
    invoke-virtual {v3}, Ljava/nio/Buffer;->capacity()I

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    new-instance v3, Ljava/lang/StringBuilder;

    .line 182
    .line 183
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    const-string v0, ", input="

    .line 190
    .line 191
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :catch_0
    move-exception v0

    .line 206
    goto :goto_5

    .line 207
    :cond_9
    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 208
    .line 209
    .line 210
    iget-wide v0, p0, LL2/k;->v:J

    .line 211
    .line 212
    const-wide/32 v9, 0x8235

    .line 213
    .line 214
    .line 215
    mul-long/2addr v9, v0

    .line 216
    const/4 v11, 0x0

    .line 217
    const/4 v7, 0x0

    .line 218
    invoke-virtual/range {v5 .. v11}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    .line 219
    .line 220
    .line 221
    iget-wide v0, p0, LL2/k;->v:J

    .line 222
    .line 223
    const-wide/16 v6, 0x1

    .line 224
    .line 225
    add-long/2addr v0, v6

    .line 226
    iput-wide v0, p0, LL2/k;->v:J

    .line 227
    .line 228
    :cond_a
    new-instance v0, Landroid/media/MediaCodec$BufferInfo;

    .line 229
    .line 230
    invoke-direct {v0}, Landroid/media/MediaCodec$BufferInfo;-><init>()V

    .line 231
    .line 232
    .line 233
    :goto_3
    const-wide/16 v6, 0x0

    .line 234
    .line 235
    invoke-virtual {v5, v0, v6, v7}, Landroid/media/MediaCodec;->dequeueOutputBuffer(Landroid/media/MediaCodec$BufferInfo;J)I

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    if-ltz v1, :cond_b

    .line 240
    .line 241
    invoke-virtual {v5, v1, v4}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 242
    .line 243
    .line 244
    goto :goto_3

    .line 245
    :cond_b
    :goto_4
    return-void

    .line 246
    :goto_5
    const-string v1, "queue frame failed"

    .line 247
    .line 248
    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 249
    .line 250
    .line 251
    return-void
.end method

.method public final c()V
    .locals 4

    .line 1
    iget-object v0, p0, LL2/k;->n:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    :try_start_0
    iget-object v0, p0, LL2/k;->o:Ljava/net/DatagramSocket;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    :catch_0
    :cond_1
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, LL2/k;->o:Ljava/net/DatagramSocket;

    .line 20
    .line 21
    const-wide/16 v1, 0x320

    .line 22
    .line 23
    :try_start_1
    iget-object v3, p0, LL2/k;->p:Ljava/lang/Thread;

    .line 24
    .line 25
    if-eqz v3, :cond_2

    .line 26
    .line 27
    invoke-virtual {v3, v1, v2}, Ljava/lang/Thread;->join(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 28
    .line 29
    .line 30
    :catch_1
    :cond_2
    iput-object v0, p0, LL2/k;->p:Ljava/lang/Thread;

    .line 31
    .line 32
    iget-object v3, p0, LL2/k;->q:Ljava/lang/Thread;

    .line 33
    .line 34
    if-eqz v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/Thread;->interrupt()V

    .line 37
    .line 38
    .line 39
    :cond_3
    :try_start_2
    iget-object v3, p0, LL2/k;->q:Ljava/lang/Thread;

    .line 40
    .line 41
    if-eqz v3, :cond_4

    .line 42
    .line 43
    invoke-virtual {v3, v1, v2}, Ljava/lang/Thread;->join(J)V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_2

    .line 44
    .line 45
    .line 46
    :catch_2
    :cond_4
    iput-object v0, p0, LL2/k;->q:Ljava/lang/Thread;

    .line 47
    .line 48
    :try_start_3
    iget-object v1, p0, LL2/k;->r:Landroid/media/MediaCodec;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    invoke-virtual {v1}, Landroid/media/MediaCodec;->stop()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 53
    .line 54
    .line 55
    :catch_3
    :cond_5
    :try_start_4
    iget-object v1, p0, LL2/k;->r:Landroid/media/MediaCodec;

    .line 56
    .line 57
    if-eqz v1, :cond_6

    .line 58
    .line 59
    invoke-virtual {v1}, Landroid/media/MediaCodec;->release()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 60
    .line 61
    .line 62
    :catch_4
    :cond_6
    iput-object v0, p0, LL2/k;->r:Landroid/media/MediaCodec;

    .line 63
    .line 64
    :try_start_5
    iget-object v1, p0, LL2/k;->s:Landroid/view/Surface;

    .line 65
    .line 66
    if-eqz v1, :cond_7

    .line 67
    .line 68
    invoke-virtual {v1}, Landroid/view/Surface;->release()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    .line 69
    .line 70
    .line 71
    :catch_5
    :cond_7
    iput-object v0, p0, LL2/k;->s:Landroid/view/Surface;

    .line 72
    .line 73
    iget-object v0, p0, LL2/k;->t:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->clear()V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, LL2/k;->u:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 81
    .line 82
    .line 83
    const-string v0, "FrontUsbPreview"

    .line 84
    .line 85
    const-string v1, "preview stopped"

    .line 86
    .line 87
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final d(I)V
    .locals 8

    .line 1
    iget-wide v0, p0, LL2/k;->y:J

    .line 2
    .line 3
    int-to-long v2, p1

    .line 4
    add-long/2addr v0, v2

    .line 5
    iput-wide v0, p0, LL2/k;->y:J

    .line 6
    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iget-wide v2, p0, LL2/k;->z:J

    .line 12
    .line 13
    sub-long v2, v0, v2

    .line 14
    .line 15
    const-wide/16 v4, 0x3e8

    .line 16
    .line 17
    cmp-long p1, v2, v4

    .line 18
    .line 19
    if-gez p1, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-wide v6, p0, LL2/k;->y:J

    .line 23
    .line 24
    mul-long/2addr v6, v4

    .line 25
    div-long/2addr v6, v2

    .line 26
    const-wide/16 v2, 0x0

    .line 27
    .line 28
    iput-wide v2, p0, LL2/k;->y:J

    .line 29
    .line 30
    iput-wide v0, p0, LL2/k;->z:J

    .line 31
    .line 32
    new-instance p1, LL2/j;

    .line 33
    .line 34
    invoke-direct {p1, p0, v6, v7}, LL2/j;-><init>(LL2/k;J)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LL2/k;->x:Landroid/os/Handler;

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V
    .locals 7

    .line 1
    const-string p2, "surfaceTexture"

    .line 2
    .line 3
    invoke-static {p1, p2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p2, Landroid/view/Surface;

    .line 7
    .line 8
    invoke-direct {p2, p1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "FrontUsbPreview"

    .line 12
    .line 13
    iget p3, p0, LL2/k;->k:I

    .line 14
    .line 15
    const-string v0, "preview started: udp="

    .line 16
    .line 17
    iget-object v1, p0, LL2/k;->n:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iput-object p2, p0, LL2/k;->s:Landroid/view/Surface;

    .line 28
    .line 29
    :try_start_0
    iget-object v1, p0, LL2/k;->l:Ljava/lang/String;

    .line 30
    .line 31
    const-string v3, "h264"

    .line 32
    .line 33
    invoke-static {v1, v3}, LT3/o;->U(Ljava/lang/String;Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    const-string v1, "video/avc"

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p2

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const-string v1, "video/hevc"

    .line 45
    .line 46
    :goto_0
    const/16 v3, 0x500

    .line 47
    .line 48
    const/16 v4, 0x2d0

    .line 49
    .line 50
    invoke-static {v1, v3, v4}, Landroid/media/MediaFormat;->createVideoFormat(Ljava/lang/String;II)Landroid/media/MediaFormat;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    const-string v4, "createVideoFormat(...)"

    .line 55
    .line 56
    invoke-static {v3, v4}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v1}, Landroid/media/MediaCodec;->createDecoderByType(Ljava/lang/String;)Landroid/media/MediaCodec;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    const/4 v5, 0x0

    .line 64
    const/4 v6, 0x0

    .line 65
    invoke-virtual {v4, v3, p2, v5, v6}, Landroid/media/MediaCodec;->configure(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4}, Landroid/media/MediaCodec;->start()V

    .line 69
    .line 70
    .line 71
    iput-object v4, p0, LL2/k;->r:Landroid/media/MediaCodec;

    .line 72
    .line 73
    new-instance p2, Ljava/net/DatagramSocket;

    .line 74
    .line 75
    invoke-direct {p2, p3}, Ljava/net/DatagramSocket;-><init>(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2, v2}, Ljava/net/DatagramSocket;->setReuseAddress(Z)V

    .line 79
    .line 80
    .line 81
    const/16 v2, 0x1f4

    .line 82
    .line 83
    invoke-virtual {p2, v2}, Ljava/net/DatagramSocket;->setSoTimeout(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, p2}, LL2/k;->a(Ljava/net/DatagramSocket;)V

    .line 87
    .line 88
    .line 89
    iput-object p2, p0, LL2/k;->o:Ljava/net/DatagramSocket;

    .line 90
    .line 91
    const-wide/16 v2, 0x0

    .line 92
    .line 93
    iput-wide v2, p0, LL2/k;->y:J

    .line 94
    .line 95
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 96
    .line 97
    .line 98
    move-result-wide v2

    .line 99
    iput-wide v2, p0, LL2/k;->z:J

    .line 100
    .line 101
    new-instance p2, Ljava/lang/Thread;

    .line 102
    .line 103
    new-instance v2, LL2/i;

    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    invoke-direct {v2, p0, v3}, LL2/i;-><init>(LL2/k;I)V

    .line 107
    .line 108
    .line 109
    const-string v3, "front-usb-preview-udp"

    .line 110
    .line 111
    invoke-direct {p2, v2, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    .line 115
    .line 116
    .line 117
    iput-object p2, p0, LL2/k;->p:Ljava/lang/Thread;

    .line 118
    .line 119
    new-instance p2, Ljava/lang/Thread;

    .line 120
    .line 121
    new-instance v2, LL2/i;

    .line 122
    .line 123
    const/4 v3, 0x1

    .line 124
    invoke-direct {v2, p0, v3}, LL2/i;-><init>(LL2/k;I)V

    .line 125
    .line 126
    .line 127
    const-string v3, "front-usb-preview-decode"

    .line 128
    .line 129
    invoke-direct {p2, v2, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    .line 133
    .line 134
    .line 135
    iput-object p2, p0, LL2/k;->q:Ljava/lang/Thread;

    .line 136
    .line 137
    new-instance p2, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string p3, " codec="

    .line 146
    .line 147
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    invoke-static {p1, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :goto_1
    const-string p3, "start preview failed"

    .line 162
    .line 163
    invoke-static {p1, p3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, LL2/k;->c()V

    .line 167
    .line 168
    .line 169
    return-void
.end method

.method public final onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z
    .locals 1

    .line 1
    const-string v0, "surfaceTexture"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LL2/k;->c()V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1
.end method

.method public final onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V
    .locals 0

    .line 1
    const-string p2, "surfaceTexture"

    invoke-static {p1, p2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V
    .locals 1

    .line 1
    const-string v0, "surfaceTexture"

    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
