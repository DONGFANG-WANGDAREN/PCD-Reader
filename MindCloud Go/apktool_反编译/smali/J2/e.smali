.class public final LJ2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final k:[S

.field public final l:Landroid/media/AudioRecord;

.field public final m:LD2/a;

.field public n:D


# direct methods
.method public constructor <init>(LI2/c;Landroid/media/MediaFormat;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, LI2/c;->e:Landroid/media/AudioDeviceInfo;

    .line 8
    .line 9
    const-string v4, "mediaFormat"

    .line 10
    .line 11
    invoke-static {v2, v4}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v4, "sample-rate"

    .line 18
    .line 19
    invoke-virtual {v2, v4}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    const-string v6, "channel-count"

    .line 24
    .line 25
    invoke-virtual {v2, v6}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    const/16 v8, 0xc

    .line 30
    .line 31
    const/16 v9, 0x10

    .line 32
    .line 33
    const/4 v10, 0x1

    .line 34
    if-ne v7, v10, :cond_0

    .line 35
    .line 36
    move v7, v9

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v7, v8

    .line 39
    :goto_0
    iget-object v11, v0, LI2/c;->o:Ljava/lang/Integer;

    .line 40
    .line 41
    if-eqz v11, :cond_1

    .line 42
    .line 43
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    :goto_1
    move/from16 v16, v5

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_1
    const/4 v11, 0x2

    .line 51
    invoke-static {v5, v7, v11}, Landroid/media/AudioRecord;->getMinBufferSize(III)I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    const/4 v7, -0x2

    .line 56
    if-eq v5, v7, :cond_b

    .line 57
    .line 58
    const/4 v7, -0x1

    .line 59
    if-eq v5, v7, :cond_b

    .line 60
    .line 61
    mul-int/2addr v5, v11

    .line 62
    goto :goto_1

    .line 63
    :goto_2
    div-int/lit8 v5, v16, 0x2

    .line 64
    .line 65
    new-array v5, v5, [S

    .line 66
    .line 67
    iput-object v5, v1, LJ2/e;->k:[S

    .line 68
    .line 69
    invoke-virtual {v2, v4}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result v13

    .line 73
    invoke-virtual {v2, v6}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-ne v2, v10, :cond_2

    .line 78
    .line 79
    move v14, v9

    .line 80
    goto :goto_3

    .line 81
    :cond_2
    move v14, v8

    .line 82
    :goto_3
    :try_start_0
    new-instance v11, Landroid/media/AudioRecord;

    .line 83
    .line 84
    iget v12, v0, LI2/c;->l:I

    .line 85
    .line 86
    const/4 v15, 0x2

    .line 87
    invoke-direct/range {v11 .. v16}, Landroid/media/AudioRecord;-><init>(IIIII)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    .line 89
    .line 90
    invoke-virtual {v11}, Landroid/media/AudioRecord;->getState()I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-ne v2, v10, :cond_a

    .line 95
    .line 96
    if-eqz v3, :cond_3

    .line 97
    .line 98
    invoke-virtual {v11, v3}, Landroid/media/AudioRecord;->setPreferredDevice(Landroid/media/AudioDeviceInfo;)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-nez v2, :cond_3

    .line 103
    .line 104
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    new-instance v3, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    const-string v4, "Unable to set device: "

    .line 111
    .line 112
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    const-string v3, "e"

    .line 123
    .line 124
    invoke-static {v3, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    :cond_3
    iput-object v11, v1, LJ2/e;->l:Landroid/media/AudioRecord;

    .line 128
    .line 129
    new-instance v2, LD2/a;

    .line 130
    .line 131
    invoke-virtual {v11}, Landroid/media/AudioRecord;->getAudioSessionId()I

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 136
    .line 137
    .line 138
    iget-boolean v4, v0, LI2/c;->h:Z

    .line 139
    .line 140
    iget-boolean v5, v0, LI2/c;->g:Z

    .line 141
    .line 142
    iget-boolean v0, v0, LI2/c;->f:Z

    .line 143
    .line 144
    invoke-static {}, Landroid/media/audiofx/AutomaticGainControl;->isAvailable()Z

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    const-string v7, "a"

    .line 149
    .line 150
    if-eqz v6, :cond_4

    .line 151
    .line 152
    invoke-static {v3}, Landroid/media/audiofx/AutomaticGainControl;->create(I)Landroid/media/audiofx/AutomaticGainControl;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    iput-object v6, v2, LD2/a;->k:Landroid/media/audiofx/AutomaticGainControl;

    .line 157
    .line 158
    if-eqz v6, :cond_5

    .line 159
    .line 160
    invoke-virtual {v6, v0}, Landroid/media/audiofx/AudioEffect;->setEnabled(Z)I

    .line 161
    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_4
    if-eqz v0, :cond_5

    .line 165
    .line 166
    const-string v0, "Auto gain effect is not available."

    .line 167
    .line 168
    invoke-static {v7, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 169
    .line 170
    .line 171
    :cond_5
    :goto_4
    invoke-static {}, Landroid/media/audiofx/AcousticEchoCanceler;->isAvailable()Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-eqz v0, :cond_6

    .line 176
    .line 177
    invoke-static {v3}, Landroid/media/audiofx/AcousticEchoCanceler;->create(I)Landroid/media/audiofx/AcousticEchoCanceler;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    iput-object v0, v2, LD2/a;->l:Landroid/media/audiofx/AcousticEchoCanceler;

    .line 182
    .line 183
    if-eqz v0, :cond_7

    .line 184
    .line 185
    invoke-virtual {v0, v5}, Landroid/media/audiofx/AudioEffect;->setEnabled(Z)I

    .line 186
    .line 187
    .line 188
    goto :goto_5

    .line 189
    :cond_6
    if-eqz v5, :cond_7

    .line 190
    .line 191
    const-string v0, "Echo canceler effect is not available."

    .line 192
    .line 193
    invoke-static {v7, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 194
    .line 195
    .line 196
    :cond_7
    :goto_5
    invoke-static {}, Landroid/media/audiofx/NoiseSuppressor;->isAvailable()Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-eqz v0, :cond_8

    .line 201
    .line 202
    invoke-static {v3}, Landroid/media/audiofx/NoiseSuppressor;->create(I)Landroid/media/audiofx/NoiseSuppressor;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    iput-object v0, v2, LD2/a;->m:Landroid/media/audiofx/NoiseSuppressor;

    .line 207
    .line 208
    if-eqz v0, :cond_9

    .line 209
    .line 210
    invoke-virtual {v0, v4}, Landroid/media/audiofx/AudioEffect;->setEnabled(Z)I

    .line 211
    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_8
    if-eqz v4, :cond_9

    .line 215
    .line 216
    const-string v0, "Noise suppressor effect is not available."

    .line 217
    .line 218
    invoke-static {v7, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 219
    .line 220
    .line 221
    :cond_9
    :goto_6
    iput-object v2, v1, LJ2/e;->m:LD2/a;

    .line 222
    .line 223
    const-wide/high16 v2, -0x3f9c000000000000L    # -160.0

    .line 224
    .line 225
    iput-wide v2, v1, LJ2/e;->n:D

    .line 226
    .line 227
    return-void

    .line 228
    :cond_a
    invoke-virtual {v11}, Landroid/media/AudioRecord;->release()V

    .line 229
    .line 230
    .line 231
    new-instance v0, Ljava/lang/Exception;

    .line 232
    .line 233
    const-string v2, "PCM reader failed to initialize."

    .line 234
    .line 235
    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    throw v0

    .line 239
    :catch_0
    move-exception v0

    .line 240
    new-instance v2, Ljava/lang/Exception;

    .line 241
    .line 242
    const-string v3, "Unable to instantiate PCM reader."

    .line 243
    .line 244
    invoke-direct {v2, v3, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 245
    .line 246
    .line 247
    throw v2

    .line 248
    :cond_b
    new-instance v0, Ljava/lang/Exception;

    .line 249
    .line 250
    const-string v2, "Recording config is not supported by the hardware, or an invalid config was provided."

    .line 251
    .line 252
    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw v0
.end method


# virtual methods
.method public final a()[B
    .locals 11

    .line 1
    iget-object v0, p0, LJ2/e;->k:[S

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    iget-object v2, p0, LJ2/e;->l:Landroid/media/AudioRecord;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-virtual {v2, v0, v3, v1}, Landroid/media/AudioRecord;->read([SII)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-gez v1, :cond_4

    .line 12
    .line 13
    new-instance v0, Ljava/lang/Exception;

    .line 14
    .line 15
    const/4 v2, -0x6

    .line 16
    if-eq v1, v2, :cond_3

    .line 17
    .line 18
    const/4 v2, -0x3

    .line 19
    if-eq v1, v2, :cond_2

    .line 20
    .line 21
    const/4 v2, -0x2

    .line 22
    if-eq v1, v2, :cond_1

    .line 23
    .line 24
    const/4 v2, -0x1

    .line 25
    if-eq v1, v2, :cond_0

    .line 26
    .line 27
    const-string v2, "Unknown error code: "

    .line 28
    .line 29
    invoke-static {v1, v2}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-string v1, "ERROR: Generic operation failure"

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const-string v1, "ERROR_BAD_VALUE: Invalid value used"

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const-string v1, "ERROR_INVALID_OPERATION: Failure due to improper method use"

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    const-string v1, "ERROR_DEAD_OBJECT: Object no longer valid, needs recreation"

    .line 44
    .line 45
    :goto_0
    const-string v2, "Error when reading audio data: "

    .line 46
    .line 47
    invoke-static {v2, v1}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_4
    if-lez v1, :cond_11

    .line 56
    .line 57
    const-string v2, "<this>"

    .line 58
    .line 59
    invoke-static {v0, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    if-ltz v1, :cond_10

    .line 63
    .line 64
    sget-object v2, Lx3/o;->k:Lx3/o;

    .line 65
    .line 66
    if-nez v1, :cond_5

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_5
    array-length v4, v0

    .line 70
    const/4 v5, 0x1

    .line 71
    if-lt v1, v4, :cond_7

    .line 72
    .line 73
    array-length v4, v0

    .line 74
    if-eqz v4, :cond_a

    .line 75
    .line 76
    if-eq v4, v5, :cond_6

    .line 77
    .line 78
    new-instance v2, Ljava/util/ArrayList;

    .line 79
    .line 80
    array-length v4, v0

    .line 81
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 82
    .line 83
    .line 84
    array-length v4, v0

    .line 85
    move v5, v3

    .line 86
    :goto_1
    if-ge v5, v4, :cond_a

    .line 87
    .line 88
    aget-short v6, v0, v5

    .line 89
    .line 90
    invoke-static {v6}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    add-int/lit8 v5, v5, 0x1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_6
    aget-short v2, v0, v3

    .line 101
    .line 102
    invoke-static {v2}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-static {v2}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    goto :goto_3

    .line 111
    :cond_7
    if-ne v1, v5, :cond_8

    .line 112
    .line 113
    aget-short v2, v0, v3

    .line 114
    .line 115
    invoke-static {v2}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-static {v2}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    goto :goto_3

    .line 124
    :cond_8
    new-instance v2, Ljava/util/ArrayList;

    .line 125
    .line 126
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 127
    .line 128
    .line 129
    array-length v4, v0

    .line 130
    move v6, v3

    .line 131
    move v7, v6

    .line 132
    :goto_2
    if-ge v6, v4, :cond_a

    .line 133
    .line 134
    aget-short v8, v0, v6

    .line 135
    .line 136
    invoke-static {v8}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    add-int/2addr v7, v5

    .line 144
    if-ne v7, v1, :cond_9

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_9
    add-int/lit8 v6, v6, 0x1

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_a
    :goto_3
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    if-eqz v4, :cond_f

    .line 159
    .line 160
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    check-cast v4, Ljava/lang/Number;

    .line 165
    .line 166
    invoke-virtual {v4}, Ljava/lang/Number;->shortValue()S

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    :cond_b
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    if-eqz v5, :cond_c

    .line 179
    .line 180
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    check-cast v5, Ljava/lang/Number;

    .line 185
    .line 186
    invoke-virtual {v5}, Ljava/lang/Number;->shortValue()S

    .line 187
    .line 188
    .line 189
    move-result v5

    .line 190
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    if-ge v4, v5, :cond_b

    .line 195
    .line 196
    move v4, v5

    .line 197
    goto :goto_4

    .line 198
    :cond_c
    if-nez v4, :cond_d

    .line 199
    .line 200
    const-wide/high16 v4, -0x3f9c000000000000L    # -160.0

    .line 201
    .line 202
    goto :goto_5

    .line 203
    :cond_d
    const/16 v2, 0x14

    .line 204
    .line 205
    int-to-double v5, v2

    .line 206
    int-to-double v7, v4

    .line 207
    const-wide v9, 0x40dfffc000000000L    # 32767.0

    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    div-double/2addr v7, v9

    .line 213
    invoke-static {v7, v8}, Ljava/lang/Math;->log10(D)D

    .line 214
    .line 215
    .line 216
    move-result-wide v7

    .line 217
    mul-double v4, v7, v5

    .line 218
    .line 219
    const-wide/16 v6, 0x0

    .line 220
    .line 221
    cmpl-double v2, v6, v4

    .line 222
    .line 223
    if-lez v2, :cond_e

    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_e
    move-wide v4, v6

    .line 227
    :goto_5
    iput-wide v4, p0, LJ2/e;->n:D

    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_f
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 231
    .line 232
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 233
    .line 234
    .line 235
    throw v0

    .line 236
    :cond_10
    const-string v0, "Requested element count "

    .line 237
    .line 238
    const-string v2, " is less than zero."

    .line 239
    .line 240
    invoke-static {v0, v1, v2}, LA2/j;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 245
    .line 246
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    throw v1

    .line 254
    :cond_11
    :goto_6
    mul-int/lit8 v2, v1, 0x2

    .line 255
    .line 256
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 261
    .line 262
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    :goto_7
    if-ge v3, v1, :cond_12

    .line 267
    .line 268
    aget-short v4, v0, v3

    .line 269
    .line 270
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 271
    .line 272
    .line 273
    add-int/lit8 v3, v3, 0x1

    .line 274
    .line 275
    goto :goto_7

    .line 276
    :cond_12
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    const-string v1, "array(...)"

    .line 281
    .line 282
    invoke-static {v0, v1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    return-object v0
.end method

.method public final close()V
    .locals 3

    .line 1
    iget-object v0, p0, LJ2/e;->l:Landroid/media/AudioRecord;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x3

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/media/AudioRecord;->stop()V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, LJ2/e;->m:LD2/a;

    .line 14
    .line 15
    iget-object v2, v1, LD2/a;->k:Landroid/media/audiofx/AutomaticGainControl;

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v2, v1, LD2/a;->l:Landroid/media/audiofx/AcousticEchoCanceler;

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 27
    .line 28
    .line 29
    :cond_2
    iget-object v1, v1, LD2/a;->m:Landroid/media/audiofx/NoiseSuppressor;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 34
    .line 35
    .line 36
    :cond_3
    invoke-virtual {v0}, Landroid/media/AudioRecord;->release()V

    .line 37
    .line 38
    .line 39
    return-void
.end method
