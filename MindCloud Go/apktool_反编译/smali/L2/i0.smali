.class public final LL2/i0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static volatile A:Ljava/lang/String;

.field public static volatile B:J

.field public static volatile C:Lcom/mindcloudgo/go/MainActivity;

.field public static volatile D:I

.field public static final a:LL2/i0;

.field public static final b:Ljava/util/concurrent/ScheduledExecutorService;

.field public static final c:Ljava/util/concurrent/ExecutorService;

.field public static final d:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field public static final e:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public static final f:Landroid/os/Handler;

.field public static volatile g:Z

.field public static volatile h:Ljava/lang/String;

.field public static volatile i:Z

.field public static volatile j:Ljava/lang/String;

.field public static volatile k:I

.field public static volatile l:Ljava/lang/String;

.field public static volatile m:Ljava/lang/String;

.field public static volatile n:Ljava/lang/String;

.field public static volatile o:Ljava/lang/String;

.field public static p:Lorg/json/JSONObject;

.field public static q:Z

.field public static volatile r:Z

.field public static volatile s:Z

.field public static t:I

.field public static u:Z

.field public static volatile v:Z

.field public static w:Z

.field public static x:J

.field public static y:J

.field public static volatile z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LL2/i0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LL2/i0;->a:LL2/i0;

    .line 7
    .line 8
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, LL2/i0;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 13
    .line 14
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, LL2/i0;->c:Ljava/util/concurrent/ExecutorService;

    .line 19
    .line 20
    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    .line 23
    .line 24
    .line 25
    sput-object v0, LL2/i0;->d:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 26
    .line 27
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 31
    .line 32
    .line 33
    sput-object v0, LL2/i0;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 34
    .line 35
    new-instance v0, Landroid/os/Handler;

    .line 36
    .line 37
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 42
    .line 43
    .line 44
    sput-object v0, LL2/i0;->f:Landroid/os/Handler;

    .line 45
    .line 46
    const-string v0, "idle"

    .line 47
    .line 48
    sput-object v0, LL2/i0;->h:Ljava/lang/String;

    .line 49
    .line 50
    const-string v0, ""

    .line 51
    .line 52
    sput-object v0, LL2/i0;->j:Ljava/lang/String;

    .line 53
    .line 54
    sput-object v0, LL2/i0;->l:Ljava/lang/String;

    .line 55
    .line 56
    sput-object v0, LL2/i0;->m:Ljava/lang/String;

    .line 57
    .line 58
    sput-object v0, LL2/i0;->n:Ljava/lang/String;

    .line 59
    .line 60
    sput-object v0, LL2/i0;->o:Ljava/lang/String;

    .line 61
    .line 62
    sput-object v0, LL2/i0;->A:Ljava/lang/String;

    .line 63
    .line 64
    return-void
.end method

.method public static a()V
    .locals 5

    .line 1
    sget-object v0, LL2/i0;->d:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getWriteHoldCount()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v2, v3

    .line 20
    :goto_0
    move v4, v3

    .line 21
    :goto_1
    if-ge v4, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    .line 34
    .line 35
    .line 36
    :try_start_0
    invoke-static {}, LL2/i0;->c()Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_4

    .line 41
    .line 42
    sget-object v4, LL2/i0;->C:Lcom/mindcloudgo/go/MainActivity;

    .line 43
    .line 44
    if-nez v4, :cond_4

    .line 45
    .line 46
    sget-boolean v4, LL2/i0;->g:Z

    .line 47
    .line 48
    if-nez v4, :cond_2

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_2
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeDestroy()V

    .line 52
    .line 53
    .line 54
    sput-boolean v3, LL2/i0;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    .line 56
    :goto_2
    if-ge v3, v2, :cond_3

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 59
    .line 60
    .line 61
    add-int/lit8 v3, v3, 0x1

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :catchall_0
    move-exception v4

    .line 69
    goto :goto_4

    .line 70
    :cond_4
    :goto_3
    if-ge v3, v2, :cond_5

    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 73
    .line 74
    .line 75
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_5
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :goto_4
    if-ge v3, v2, :cond_6

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 85
    .line 86
    .line 87
    add-int/lit8 v3, v3, 0x1

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_6
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 91
    .line 92
    .line 93
    throw v4
.end method

.method public static b(Ljava/lang/String;Ljava/lang/String;)V
    .locals 18

    .line 1
    const-string v1, "saved"

    .line 2
    .line 3
    const-string v2, "\uff0c\u5df2\u4fdd\u5b58"

    .line 4
    .line 5
    const-string v3, "\u626b\u63cf\u7ed3\u675f"

    .line 6
    .line 7
    const-string v4, "incomplete"

    .line 8
    .line 9
    invoke-static {}, LL2/i0;->c()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const-string v0, "stopping"

    .line 17
    .line 18
    sput-object v0, LL2/i0;->h:Ljava/lang/String;

    .line 19
    .line 20
    const-string v0, "\u6b63\u5728\u4fdd\u5b58\uff0c\u8bf7\u52ff\u62d4\u7ebf"

    .line 21
    .line 22
    sput-object v0, LL2/i0;->j:Ljava/lang/String;

    .line 23
    .line 24
    sget-object v0, Lcom/mindcloudgo/go/OdinCaptureService;->o:Ljava/lang/Object;

    .line 25
    .line 26
    sget-object v0, LL2/i0;->j:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v0}, LL1/g;->p(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object v0, LL2/i0;->A:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-nez v5, :cond_1

    .line 38
    .line 39
    move-object/from16 v5, p0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-object v5, v0

    .line 43
    :goto_0
    const/4 v6, 0x2

    .line 44
    :try_start_0
    sget-boolean v0, LL2/i0;->v:Z

    .line 45
    .line 46
    const/4 v9, 0x1

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnected()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eq v0, v9, :cond_2

    .line 54
    .line 55
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnecting()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-ne v0, v9, :cond_3

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    const/16 p0, 0x0

    .line 64
    .line 65
    :goto_1
    const/16 v16, 0x0

    .line 66
    .line 67
    goto/16 :goto_14

    .line 68
    .line 69
    :catch_0
    move-exception v0

    .line 70
    const/16 p0, 0x0

    .line 71
    .line 72
    :goto_2
    const/16 v16, 0x0

    .line 73
    .line 74
    goto/16 :goto_10

    .line 75
    .line 76
    :cond_2
    :goto_3
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeDisconnectDevice()V

    .line 77
    .line 78
    .line 79
    :cond_3
    new-instance v0, Lorg/json/JSONObject;

    .line 80
    .line 81
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetOdinRecordingStatus()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    if-nez v10, :cond_4

    .line 86
    .line 87
    const-string v10, "{}"

    .line 88
    .line 89
    :cond_4
    invoke-direct {v0, v10}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    sget v10, LL2/i0;->k:I

    .line 93
    .line 94
    if-eqz v10, :cond_5

    .line 95
    .line 96
    sget-object v5, LL2/i0;->A:Ljava/lang/String;

    .line 97
    .line 98
    :cond_5
    const-string v10, "state"

    .line 99
    .line 100
    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    if-ne v10, v6, :cond_6

    .line 105
    .line 106
    sget v10, LL2/i0;->k:I

    .line 107
    .line 108
    if-nez v10, :cond_6

    .line 109
    .line 110
    const-string v10, "error"

    .line 111
    .line 112
    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    const-string v10, "optString(...)"

    .line 117
    .line 118
    invoke-static {v0, v10}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    move-object v5, v0

    .line 122
    :cond_6
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPointCloudCounts()[J

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    sget-boolean v10, LL2/i0;->w:Z

    .line 127
    .line 128
    if-eqz v10, :cond_8

    .line 129
    .line 130
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeCloseProject()I

    .line 131
    .line 132
    .line 133
    move-result v10

    .line 134
    if-nez v10, :cond_7

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_7
    const-string v0, "\u5de5\u7a0b\u6536\u5c3e\u5931\u8d25"

    .line 138
    .line 139
    new-instance v9, Ljava/lang/IllegalStateException;

    .line 140
    .line 141
    invoke-direct {v9, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw v9

    .line 145
    :cond_8
    :goto_4
    sget-object v10, LL2/i0;->p:Lorg/json/JSONObject;

    .line 146
    .line 147
    if-eqz v10, :cond_15

    .line 148
    .line 149
    sget-boolean v10, LL2/i0;->q:Z

    .line 150
    .line 151
    if-nez v10, :cond_9

    .line 152
    .line 153
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    if-nez v10, :cond_9

    .line 158
    .line 159
    const-string v5, "\u672a\u786e\u8ba4\u539f\u59cb\u6570\u636e\u5f55\u5236"

    .line 160
    .line 161
    :cond_9
    new-instance v10, Ljava/io/File;

    .line 162
    .line 163
    sget-object v11, LL2/i0;->l:Ljava/lang/String;

    .line 164
    .line 165
    invoke-direct {v10, v11}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    sget-boolean v11, LL2/i0;->r:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 169
    .line 170
    const-string v12, "saveError"

    .line 171
    .line 172
    const-string v13, "saveState"

    .line 173
    .line 174
    if-nez v11, :cond_13

    .line 175
    .line 176
    :try_start_1
    sget-boolean v11, LL2/i0;->q:Z

    .line 177
    .line 178
    const-wide/16 v14, 0x0

    .line 179
    .line 180
    if-nez v11, :cond_b

    .line 181
    .line 182
    array-length v11, v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 183
    const/16 p0, 0x0

    .line 184
    .line 185
    const/4 v7, 0x0

    .line 186
    :goto_5
    if-ge v7, v11, :cond_a

    .line 187
    .line 188
    :try_start_2
    aget-wide v16, v0, v7

    .line 189
    .line 190
    cmp-long v16, v16, v14

    .line 191
    .line 192
    if-gtz v16, :cond_c

    .line 193
    .line 194
    add-int/lit8 v7, v7, 0x1

    .line 195
    .line 196
    goto :goto_5

    .line 197
    :catchall_1
    move-exception v0

    .line 198
    goto/16 :goto_1

    .line 199
    .line 200
    :catch_1
    move-exception v0

    .line 201
    goto/16 :goto_2

    .line 202
    .line 203
    :cond_a
    :goto_6
    const/16 v16, 0x0

    .line 204
    .line 205
    goto/16 :goto_a

    .line 206
    .line 207
    :cond_b
    const/16 p0, 0x0

    .line 208
    .line 209
    :cond_c
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 210
    .line 211
    .line 212
    move-result v7

    .line 213
    if-nez v7, :cond_e

    .line 214
    .line 215
    invoke-static {v10}, Lk2/a;->j(Ljava/io/File;)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v7

    .line 219
    if-nez v7, :cond_d

    .line 220
    .line 221
    const-string v7, ""

    .line 222
    .line 223
    :cond_d
    move-object v5, v7

    .line 224
    :cond_e
    invoke-static {v10}, Lk2/a;->Y(Ljava/io/File;)V

    .line 225
    .line 226
    .line 227
    sget-object v7, LL2/i0;->p:Lorg/json/JSONObject;

    .line 228
    .line 229
    invoke-static {v7}, LK3/i;->b(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    const-string v11, "endTime"
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 233
    .line 234
    const/16 v16, 0x0

    .line 235
    .line 236
    :try_start_3
    invoke-static {}, Lk2/a;->Q()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v8

    .line 240
    invoke-virtual {v7, v11, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 241
    .line 242
    .line 243
    move-result-object v7

    .line 244
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 245
    .line 246
    .line 247
    move-result v8

    .line 248
    if-nez v8, :cond_f

    .line 249
    .line 250
    const-string v8, "complete"

    .line 251
    .line 252
    goto :goto_7

    .line 253
    :catchall_2
    move-exception v0

    .line 254
    goto/16 :goto_14

    .line 255
    .line 256
    :catch_2
    move-exception v0

    .line 257
    goto/16 :goto_10

    .line 258
    .line 259
    :cond_f
    move-object v8, v4

    .line 260
    :goto_7
    invoke-virtual {v7, v13, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 261
    .line 262
    .line 263
    move-result-object v7

    .line 264
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    const-string v8, "tempCount"

    .line 269
    .line 270
    array-length v11, v0

    .line 271
    if-lez v11, :cond_10

    .line 272
    .line 273
    aget-wide v11, v0, v16

    .line 274
    .line 275
    goto :goto_8

    .line 276
    :cond_10
    move-wide v11, v14

    .line 277
    :goto_8
    invoke-virtual {v7, v8, v11, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 278
    .line 279
    .line 280
    move-result-object v7

    .line 281
    const-string v8, "octreeCount"

    .line 282
    .line 283
    array-length v11, v0

    .line 284
    if-ge v9, v11, :cond_11

    .line 285
    .line 286
    aget-wide v11, v0, v9

    .line 287
    .line 288
    goto :goto_9

    .line 289
    :cond_11
    move-wide v11, v14

    .line 290
    :goto_9
    invoke-virtual {v7, v8, v11, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 291
    .line 292
    .line 293
    move-result-object v7

    .line 294
    const-string v8, "renderingCount"

    .line 295
    .line 296
    array-length v9, v0

    .line 297
    if-ge v6, v9, :cond_12

    .line 298
    .line 299
    aget-wide v14, v0, v6

    .line 300
    .line 301
    :cond_12
    invoke-virtual {v7, v8, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 302
    .line 303
    .line 304
    sget-object v0, LL2/i0;->p:Lorg/json/JSONObject;

    .line 305
    .line 306
    invoke-static {v0}, LK3/i;->b(Ljava/lang/Object;)V

    .line 307
    .line 308
    .line 309
    invoke-static {v10, v0}, Lk2/a;->W(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 310
    .line 311
    .line 312
    goto :goto_b

    .line 313
    :cond_13
    const/16 p0, 0x0

    .line 314
    .line 315
    goto :goto_6

    .line 316
    :goto_a
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    if-nez v0, :cond_14

    .line 321
    .line 322
    const-string v0, "\u5df2\u53d6\u6d88"

    .line 323
    .line 324
    move-object v5, v0

    .line 325
    :cond_14
    sget-object v0, LL2/i0;->p:Lorg/json/JSONObject;

    .line 326
    .line 327
    invoke-static {v0}, LK3/i;->b(Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    const-string v7, "discarded"

    .line 331
    .line 332
    invoke-virtual {v0, v13, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    invoke-virtual {v0, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 337
    .line 338
    .line 339
    sget-object v0, LL2/i0;->p:Lorg/json/JSONObject;

    .line 340
    .line 341
    invoke-static {v0}, LK3/i;->b(Ljava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    invoke-static {v10, v0}, Lk2/a;->W(Ljava/io/File;Lorg/json/JSONObject;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 345
    .line 346
    .line 347
    goto :goto_b

    .line 348
    :cond_15
    const/16 p0, 0x0

    .line 349
    .line 350
    const/16 v16, 0x0

    .line 351
    .line 352
    :goto_b
    sput-object p0, LL2/i0;->p:Lorg/json/JSONObject;

    .line 353
    .line 354
    sput-boolean v16, LL2/i0;->v:Z

    .line 355
    .line 356
    sput-boolean v16, LL2/i0;->w:Z

    .line 357
    .line 358
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    if-nez v0, :cond_17

    .line 363
    .line 364
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    if-nez v0, :cond_16

    .line 369
    .line 370
    goto :goto_c

    .line 371
    :cond_16
    move-object/from16 v3, p1

    .line 372
    .line 373
    :goto_c
    new-instance v0, Ljava/lang/StringBuilder;

    .line 374
    .line 375
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    goto :goto_d

    .line 389
    :cond_17
    move-object v0, v5

    .line 390
    :goto_d
    sput-object v0, LL2/i0;->j:Ljava/lang/String;

    .line 391
    .line 392
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    if-nez v0, :cond_18

    .line 397
    .line 398
    goto :goto_e

    .line 399
    :cond_18
    move-object v1, v4

    .line 400
    :goto_e
    sput-object v1, LL2/i0;->h:Ljava/lang/String;

    .line 401
    .line 402
    sget-object v0, Lcom/mindcloudgo/go/OdinCaptureService;->o:Ljava/lang/Object;

    .line 403
    .line 404
    sget-object v0, Lcom/mindcloudgo/go/OdinCaptureService;->q:Landroid/os/Handler;

    .line 405
    .line 406
    new-instance v1, LL2/D;

    .line 407
    .line 408
    invoke-direct {v1, v6}, LL2/D;-><init>(I)V

    .line 409
    .line 410
    .line 411
    :goto_f
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 412
    .line 413
    .line 414
    invoke-static {}, LL2/i0;->e()V

    .line 415
    .line 416
    .line 417
    return-void

    .line 418
    :goto_10
    :try_start_4
    const-string v7, "OdinCapture"

    .line 419
    .line 420
    const-string v8, "Finalization failed"

    .line 421
    .line 422
    invoke-static {v7, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 423
    .line 424
    .line 425
    sput v16, LL2/i0;->k:I

    .line 426
    .line 427
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    new-instance v7, Ljava/lang/StringBuilder;

    .line 432
    .line 433
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 434
    .line 435
    .line 436
    const-string v8, "\u4fdd\u5b58\u5931\u8d25\uff1a"

    .line 437
    .line 438
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 439
    .line 440
    .line 441
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 448
    sput-object p0, LL2/i0;->p:Lorg/json/JSONObject;

    .line 449
    .line 450
    sput-boolean v16, LL2/i0;->v:Z

    .line 451
    .line 452
    sput-boolean v16, LL2/i0;->w:Z

    .line 453
    .line 454
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 455
    .line 456
    .line 457
    move-result v5

    .line 458
    if-nez v5, :cond_1a

    .line 459
    .line 460
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 461
    .line 462
    .line 463
    move-result v5

    .line 464
    if-nez v5, :cond_19

    .line 465
    .line 466
    goto :goto_11

    .line 467
    :cond_19
    move-object/from16 v3, p1

    .line 468
    .line 469
    :goto_11
    new-instance v5, Ljava/lang/StringBuilder;

    .line 470
    .line 471
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 472
    .line 473
    .line 474
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v2

    .line 484
    goto :goto_12

    .line 485
    :cond_1a
    move-object v2, v0

    .line 486
    :goto_12
    sput-object v2, LL2/i0;->j:Ljava/lang/String;

    .line 487
    .line 488
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 489
    .line 490
    .line 491
    move-result v0

    .line 492
    if-nez v0, :cond_1b

    .line 493
    .line 494
    goto :goto_13

    .line 495
    :cond_1b
    move-object v1, v4

    .line 496
    :goto_13
    sput-object v1, LL2/i0;->h:Ljava/lang/String;

    .line 497
    .line 498
    sget-object v0, Lcom/mindcloudgo/go/OdinCaptureService;->o:Ljava/lang/Object;

    .line 499
    .line 500
    sget-object v0, Lcom/mindcloudgo/go/OdinCaptureService;->q:Landroid/os/Handler;

    .line 501
    .line 502
    new-instance v1, LL2/D;

    .line 503
    .line 504
    invoke-direct {v1, v6}, LL2/D;-><init>(I)V

    .line 505
    .line 506
    .line 507
    goto :goto_f

    .line 508
    :goto_14
    sput-object p0, LL2/i0;->p:Lorg/json/JSONObject;

    .line 509
    .line 510
    sput-boolean v16, LL2/i0;->v:Z

    .line 511
    .line 512
    sput-boolean v16, LL2/i0;->w:Z

    .line 513
    .line 514
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 515
    .line 516
    .line 517
    move-result v7

    .line 518
    if-nez v7, :cond_1d

    .line 519
    .line 520
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 521
    .line 522
    .line 523
    move-result v7

    .line 524
    if-nez v7, :cond_1c

    .line 525
    .line 526
    goto :goto_15

    .line 527
    :cond_1c
    move-object/from16 v3, p1

    .line 528
    .line 529
    :goto_15
    new-instance v7, Ljava/lang/StringBuilder;

    .line 530
    .line 531
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 532
    .line 533
    .line 534
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 535
    .line 536
    .line 537
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 538
    .line 539
    .line 540
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v2

    .line 544
    goto :goto_16

    .line 545
    :cond_1d
    move-object v2, v5

    .line 546
    :goto_16
    sput-object v2, LL2/i0;->j:Ljava/lang/String;

    .line 547
    .line 548
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 549
    .line 550
    .line 551
    move-result v2

    .line 552
    if-nez v2, :cond_1e

    .line 553
    .line 554
    goto :goto_17

    .line 555
    :cond_1e
    move-object v1, v4

    .line 556
    :goto_17
    sput-object v1, LL2/i0;->h:Ljava/lang/String;

    .line 557
    .line 558
    sget-object v1, Lcom/mindcloudgo/go/OdinCaptureService;->o:Ljava/lang/Object;

    .line 559
    .line 560
    sget-object v1, Lcom/mindcloudgo/go/OdinCaptureService;->q:Landroid/os/Handler;

    .line 561
    .line 562
    new-instance v2, LL2/D;

    .line 563
    .line 564
    invoke-direct {v2, v6}, LL2/D;-><init>(I)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 568
    .line 569
    .line 570
    invoke-static {}, LL2/i0;->e()V

    .line 571
    .line 572
    .line 573
    throw v0
.end method

.method public static c()Z
    .locals 3

    .line 1
    const-string v0, "recording"

    .line 2
    .line 3
    const-string v1, "stopping"

    .line 4
    .line 5
    const-string v2, "starting"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, LL2/i0;->h:Ljava/lang/String;

    .line 16
    .line 17
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public static e()V
    .locals 3

    .line 1
    sget-object v0, LL2/i0;->C:Lcom/mindcloudgo/go/MainActivity;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LL2/i0;->c()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/example/mindcloudgo/UsbBridge;->release()V

    .line 14
    .line 15
    .line 16
    sget-object v0, LL2/i0;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 17
    .line 18
    new-instance v1, LL2/D;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-direct {v1, v2}, LL2/D;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public static f()Ljava/util/Map;
    .locals 10

    .line 1
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/example/mindcloudgo/UsbBridge;->snapshot()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LL2/i0;->h:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v2, Lw3/c;

    .line 10
    .line 11
    const-string v3, "state"

    .line 12
    .line 13
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, LL2/i0;->j:Ljava/lang/String;

    .line 17
    .line 18
    new-instance v3, Lw3/c;

    .line 19
    .line 20
    const-string v4, "message"

    .line 21
    .line 22
    invoke-direct {v3, v4, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    sget v1, LL2/i0;->k:I

    .line 26
    .line 27
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v4, Lw3/c;

    .line 32
    .line 33
    const-string v5, "errorCode"

    .line 34
    .line 35
    invoke-direct {v4, v5, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    sget-object v1, LL2/i0;->l:Ljava/lang/String;

    .line 39
    .line 40
    new-instance v5, Lw3/c;

    .line 41
    .line 42
    const-string v6, "projectPath"

    .line 43
    .line 44
    invoke-direct {v5, v6, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    sget-object v1, LL2/i0;->m:Ljava/lang/String;

    .line 48
    .line 49
    new-instance v6, Lw3/c;

    .line 50
    .line 51
    const-string v7, "projectName"

    .line 52
    .line 53
    invoke-direct {v6, v7, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    new-instance v7, Lw3/c;

    .line 57
    .line 58
    const-string v1, "usb"

    .line 59
    .line 60
    invoke-direct {v7, v1, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    sget-wide v8, LL2/i0;->B:J

    .line 64
    .line 65
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-instance v8, Lw3/c;

    .line 70
    .line 71
    const-string v9, "startedAtMs"

    .line 72
    .line 73
    invoke-direct {v8, v9, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    sget-object v1, LL2/i0;->o:Ljava/lang/String;

    .line 77
    .line 78
    const-string v9, "key"

    .line 79
    .line 80
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {v1, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_0

    .line 89
    .line 90
    sget-object v0, LL2/i0;->n:Ljava/lang/String;

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_0
    const-string v0, ""

    .line 94
    .line 95
    :goto_0
    new-instance v9, Lw3/c;

    .line 96
    .line 97
    const-string v1, "identity"

    .line 98
    .line 99
    invoke-direct {v9, v1, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    filled-new-array/range {v2 .. v9}, [Lw3/c;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    return-object v0
.end method

.method public static g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;
    .locals 13

    .line 1
    sget-object v0, LL2/i0;->d:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 8
    .line 9
    .line 10
    :try_start_0
    sget-object v2, LL2/i0;->a:LL2/i0;

    .line 11
    .line 12
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    :try_start_1
    invoke-static {}, LL2/i0;->c()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_3

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_2

    .line 24
    .line 25
    sget-object v0, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/example/mindcloudgo/UsbBridge;->snapshot()Ljava/util/Map;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v3, "key"

    .line 32
    .line 33
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    sget-object v0, LL2/i0;->o:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    const-string v0, "[A-Za-z0-9_-]{1,100}"

    .line 52
    .line 53
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v3, "compile(...)"

    .line 58
    .line 59
    invoke-static {v0, v3}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_0

    .line 71
    .line 72
    const-string v0, "starting"

    .line 73
    .line 74
    sput-object v0, LL2/i0;->h:Ljava/lang/String;

    .line 75
    .line 76
    const-string v0, "\u6b63\u5728\u521d\u59cb\u5316\u8bbe\u5907"

    .line 77
    .line 78
    sput-object v0, LL2/i0;->j:Ljava/lang/String;

    .line 79
    .line 80
    const/4 v0, 0x0

    .line 81
    sput-boolean v0, LL2/i0;->i:Z

    .line 82
    .line 83
    sput-boolean v0, LL2/i0;->z:Z

    .line 84
    .line 85
    const-string v3, ""

    .line 86
    .line 87
    sput-object v3, LL2/i0;->A:Ljava/lang/String;

    .line 88
    .line 89
    sput v0, LL2/i0;->k:I

    .line 90
    .line 91
    sput-boolean v0, LL2/i0;->q:Z

    .line 92
    .line 93
    sput-boolean v0, LL2/i0;->r:Z

    .line 94
    .line 95
    sput-boolean v0, LL2/i0;->s:Z

    .line 96
    .line 97
    sput-boolean v0, LL2/i0;->u:Z

    .line 98
    .line 99
    sput v0, LL2/i0;->t:I

    .line 100
    .line 101
    sput-object p1, LL2/i0;->m:Ljava/lang/String;

    .line 102
    .line 103
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 104
    .line 105
    .line 106
    move-result-wide v3

    .line 107
    sput-wide v3, LL2/i0;->B:J

    .line 108
    .line 109
    const-string v3, ""

    .line 110
    .line 111
    sput-object v3, LL2/i0;->l:Ljava/lang/String;

    .line 112
    .line 113
    const/4 v3, 0x0

    .line 114
    sput-object v3, LL2/i0;->p:Lorg/json/JSONObject;

    .line 115
    .line 116
    sput-boolean v0, LL2/i0;->v:Z

    .line 117
    .line 118
    sput-boolean v0, LL2/i0;->w:Z

    .line 119
    .line 120
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 121
    .line 122
    .line 123
    move-result-wide v3

    .line 124
    const-wide/16 v5, 0x7530

    .line 125
    .line 126
    add-long v11, v3, v5

    .line 127
    .line 128
    sget-wide v3, LL2/i0;->y:J

    .line 129
    .line 130
    const-wide/16 v7, 0x1

    .line 131
    .line 132
    add-long/2addr v3, v7

    .line 133
    sput-wide v3, LL2/i0;->y:J

    .line 134
    .line 135
    sget-object v0, LL2/i0;->f:Landroid/os/Handler;

    .line 136
    .line 137
    new-instance v7, LL2/g0;

    .line 138
    .line 139
    const/4 v8, 0x1

    .line 140
    invoke-direct {v7, v3, v4, v8}, LL2/g0;-><init>(JI)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v7, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 144
    .line 145
    .line 146
    sget-object v0, LL2/i0;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 147
    .line 148
    new-instance v7, LL2/z;

    .line 149
    .line 150
    move-object v8, p0

    .line 151
    move-object v10, p1

    .line 152
    move-object v9, p2

    .line 153
    invoke-direct/range {v7 .. v12}, LL2/z;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 154
    .line 155
    .line 156
    invoke-interface {v0, v7}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 157
    .line 158
    .line 159
    invoke-static {}, LL2/i0;->f()Ljava/util/Map;

    .line 160
    .line 161
    .line 162
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 163
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 164
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 165
    .line 166
    .line 167
    return-object p0

    .line 168
    :catchall_0
    move-exception v0

    .line 169
    move-object p0, v0

    .line 170
    goto :goto_1

    .line 171
    :catchall_1
    move-exception v0

    .line 172
    move-object p0, v0

    .line 173
    goto :goto_0

    .line 174
    :cond_0
    :try_start_3
    const-string p0, "\u5de5\u7a0b\u540d\u79f0\u4e0d\u5408\u6cd5"

    .line 175
    .line 176
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 177
    .line 178
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p1

    .line 182
    :cond_1
    const-string p0, "\u8bf7\u5148\u786e\u8ba4\u5f53\u524d\u8bbe\u5907\u8eab\u4efd"

    .line 183
    .line 184
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 185
    .line 186
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw p1

    .line 190
    :cond_2
    const-string p0, "\u8bbe\u5907\u5df2\u66f4\u6362\u6216\u65ad\u5f00"

    .line 191
    .line 192
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 193
    .line 194
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw p1

    .line 198
    :cond_3
    const-string p0, "\u6b63\u5728\u91c7\u96c6\u6216\u6536\u5c3e\uff0c\u8bf7\u7a0d\u5019"

    .line 199
    .line 200
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 201
    .line 202
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 206
    :goto_0
    :try_start_4
    monitor-exit v2

    .line 207
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 208
    :goto_1
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 209
    .line 210
    .line 211
    throw p0
.end method


# virtual methods
.method public final declared-synchronized d(J)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, LL2/i0;->h:Ljava/lang/String;

    .line 3
    .line 4
    const-string v1, "starting"

    .line 5
    .line 6
    invoke-static {v0, v1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-boolean v0, LL2/i0;->i:Z

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    cmp-long p1, v0, p1

    .line 21
    .line 22
    if-gez p1, :cond_0

    .line 23
    .line 24
    const-string p1, "recording"

    .line 25
    .line 26
    sput-object p1, LL2/i0;->h:Ljava/lang/String;

    .line 27
    .line 28
    const-string p1, "\u6b63\u5728\u91c7\u96c6\uff0c\u652f\u6301\u540e\u53f0\u548c\u9501\u5c4f\u5f55\u5236"

    .line 29
    .line 30
    sput-object p1, LL2/i0;->j:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    :try_start_1
    const-string p1, "\u521d\u59cb\u5316\u5df2\u53d6\u6d88\u6216\u8d85\u65f6"

    .line 37
    .line 38
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p2

    .line 44
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    throw p1
.end method

.method public final declared-synchronized h(Ljava/lang/String;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "failure"

    .line 3
    .line 4
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, LL2/i0;->c()Z

    .line 8
    .line 9
    .line 10
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    monitor-exit p0

    .line 14
    return-void

    .line 15
    :cond_0
    :try_start_1
    sget-object v0, LL2/i0;->h:Ljava/lang/String;

    .line 16
    .line 17
    const-string v1, "starting"

    .line 18
    .line 19
    invoke-static {v0, v1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x1

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    sput-boolean v1, LL2/i0;->r:Z

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-lez v0, :cond_2

    .line 36
    .line 37
    sput-object p1, LL2/i0;->A:Ljava/lang/String;

    .line 38
    .line 39
    :cond_2
    sput-boolean v1, LL2/i0;->i:Z

    .line 40
    .line 41
    const-string p1, "stopping"

    .line 42
    .line 43
    sput-object p1, LL2/i0;->h:Ljava/lang/String;

    .line 44
    .line 45
    const-string p1, "\u6b63\u5728\u4fdd\u5b58\uff0c\u8bf7\u52ff\u62d4\u7ebf"

    .line 46
    .line 47
    sput-object p1, LL2/i0;->j:Ljava/lang/String;

    .line 48
    .line 49
    sget-object p1, Lcom/mindcloudgo/go/OdinCaptureService;->o:Ljava/lang/Object;

    .line 50
    .line 51
    sget-object p1, LL2/i0;->j:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {p1}, LL1/g;->p(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sget-wide v0, LL2/i0;->y:J

    .line 57
    .line 58
    sget-object p1, LL2/i0;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 59
    .line 60
    new-instance v2, LL2/g0;

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    invoke-direct {v2, v0, v1, v3}, LL2/g0;-><init>(JI)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    .line 68
    .line 69
    monitor-exit p0

    .line 70
    return-void

    .line 71
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 72
    throw p1
.end method
