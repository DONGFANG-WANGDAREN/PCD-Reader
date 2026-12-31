.class public final Lr3/z;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:Lr3/z;

.field public static final b:Lw3/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lr3/z;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lr3/z;->a:Lr3/z;

    .line 7
    .line 8
    new-instance v0, LQ2/a;

    .line 9
    .line 10
    const/4 v1, 0x5

    .line 11
    invoke-direct {v0, v1}, LQ2/a;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lw/k;->h(LJ3/a;)Lw3/f;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lr3/z;->b:Lw3/f;

    .line 19
    .line 20
    return-void
.end method

.method public static a()Lh3/l;
    .locals 1

    .line 1
    sget-object v0, Lr3/z;->b:Lw3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw3/f;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lh3/l;

    .line 8
    .line 9
    return-object v0
.end method

.method public static b(Lh3/f;Lr3/w;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "binaryMessenger"

    .line 2
    .line 3
    invoke-static {p0, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "messageChannelSuffix"

    .line 7
    .line 8
    invoke-static {p2, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-lez v0, :cond_0

    .line 16
    .line 17
    const-string v0, "."

    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string p2, ""

    .line 25
    .line 26
    :goto_0
    new-instance v0, LB2/b;

    .line 27
    .line 28
    const-string v1, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setLooping"

    .line 29
    .line 30
    invoke-static {v1, p2}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {}, Lr3/z;->a()Lh3/l;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-direct {v0, p0, v1, v2, v3}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 40
    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    new-instance v1, Lr3/y;

    .line 45
    .line 46
    const/4 v2, 0x1

    .line 47
    invoke-direct {v1, p1, v2}, Lr3/y;-><init>(Lr3/A;I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, LB2/b;->o(Lh3/b;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    invoke-virtual {v0, v3}, LB2/b;->o(Lh3/b;)V

    .line 55
    .line 56
    .line 57
    :goto_1
    new-instance v0, LB2/b;

    .line 58
    .line 59
    const-string v1, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setVolume"

    .line 60
    .line 61
    invoke-static {v1, p2}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {}, Lr3/z;->a()Lh3/l;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-direct {v0, p0, v1, v2, v3}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 70
    .line 71
    .line 72
    if-eqz p1, :cond_2

    .line 73
    .line 74
    new-instance v1, Lr3/y;

    .line 75
    .line 76
    const/4 v2, 0x2

    .line 77
    invoke-direct {v1, p1, v2}, Lr3/y;-><init>(Lr3/A;I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, LB2/b;->o(Lh3/b;)V

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_2
    invoke-virtual {v0, v3}, LB2/b;->o(Lh3/b;)V

    .line 85
    .line 86
    .line 87
    :goto_2
    new-instance v0, LB2/b;

    .line 88
    .line 89
    const-string v1, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setPlaybackSpeed"

    .line 90
    .line 91
    invoke-static {v1, p2}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-static {}, Lr3/z;->a()Lh3/l;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-direct {v0, p0, v1, v2, v3}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 100
    .line 101
    .line 102
    if-eqz p1, :cond_3

    .line 103
    .line 104
    new-instance v1, Lr3/y;

    .line 105
    .line 106
    const/4 v2, 0x3

    .line 107
    invoke-direct {v1, p1, v2}, Lr3/y;-><init>(Lr3/A;I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v1}, LB2/b;->o(Lh3/b;)V

    .line 111
    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_3
    invoke-virtual {v0, v3}, LB2/b;->o(Lh3/b;)V

    .line 115
    .line 116
    .line 117
    :goto_3
    new-instance v0, LB2/b;

    .line 118
    .line 119
    const-string v1, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.play"

    .line 120
    .line 121
    invoke-static {v1, p2}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-static {}, Lr3/z;->a()Lh3/l;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-direct {v0, p0, v1, v2, v3}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 130
    .line 131
    .line 132
    if-eqz p1, :cond_4

    .line 133
    .line 134
    new-instance v1, Lr3/y;

    .line 135
    .line 136
    const/4 v2, 0x4

    .line 137
    invoke-direct {v1, p1, v2}, Lr3/y;-><init>(Lr3/A;I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v1}, LB2/b;->o(Lh3/b;)V

    .line 141
    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_4
    invoke-virtual {v0, v3}, LB2/b;->o(Lh3/b;)V

    .line 145
    .line 146
    .line 147
    :goto_4
    new-instance v0, LB2/b;

    .line 148
    .line 149
    const-string v1, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.pause"

    .line 150
    .line 151
    invoke-static {v1, p2}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-static {}, Lr3/z;->a()Lh3/l;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-direct {v0, p0, v1, v2, v3}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 160
    .line 161
    .line 162
    if-eqz p1, :cond_5

    .line 163
    .line 164
    new-instance v1, Lr3/y;

    .line 165
    .line 166
    const/4 v2, 0x5

    .line 167
    invoke-direct {v1, p1, v2}, Lr3/y;-><init>(Lr3/A;I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v1}, LB2/b;->o(Lh3/b;)V

    .line 171
    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_5
    invoke-virtual {v0, v3}, LB2/b;->o(Lh3/b;)V

    .line 175
    .line 176
    .line 177
    :goto_5
    new-instance v0, LB2/b;

    .line 178
    .line 179
    const-string v1, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.seekTo"

    .line 180
    .line 181
    invoke-static {v1, p2}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-static {}, Lr3/z;->a()Lh3/l;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-direct {v0, p0, v1, v2, v3}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 190
    .line 191
    .line 192
    if-eqz p1, :cond_6

    .line 193
    .line 194
    new-instance v1, Lr3/y;

    .line 195
    .line 196
    const/4 v2, 0x6

    .line 197
    invoke-direct {v1, p1, v2}, Lr3/y;-><init>(Lr3/A;I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, v1}, LB2/b;->o(Lh3/b;)V

    .line 201
    .line 202
    .line 203
    goto :goto_6

    .line 204
    :cond_6
    invoke-virtual {v0, v3}, LB2/b;->o(Lh3/b;)V

    .line 205
    .line 206
    .line 207
    :goto_6
    new-instance v0, LB2/b;

    .line 208
    .line 209
    const-string v1, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getCurrentPosition"

    .line 210
    .line 211
    invoke-static {v1, p2}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-static {}, Lr3/z;->a()Lh3/l;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-direct {v0, p0, v1, v2, v3}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 220
    .line 221
    .line 222
    if-eqz p1, :cond_7

    .line 223
    .line 224
    new-instance v1, Lr3/y;

    .line 225
    .line 226
    const/4 v2, 0x7

    .line 227
    invoke-direct {v1, p1, v2}, Lr3/y;-><init>(Lr3/A;I)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0, v1}, LB2/b;->o(Lh3/b;)V

    .line 231
    .line 232
    .line 233
    goto :goto_7

    .line 234
    :cond_7
    invoke-virtual {v0, v3}, LB2/b;->o(Lh3/b;)V

    .line 235
    .line 236
    .line 237
    :goto_7
    new-instance v0, LB2/b;

    .line 238
    .line 239
    const-string v1, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getBufferedPosition"

    .line 240
    .line 241
    invoke-static {v1, p2}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    invoke-static {}, Lr3/z;->a()Lh3/l;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-direct {v0, p0, v1, v2, v3}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 250
    .line 251
    .line 252
    if-eqz p1, :cond_8

    .line 253
    .line 254
    new-instance v1, Lr3/y;

    .line 255
    .line 256
    const/16 v2, 0x8

    .line 257
    .line 258
    invoke-direct {v1, p1, v2}, Lr3/y;-><init>(Lr3/A;I)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v0, v1}, LB2/b;->o(Lh3/b;)V

    .line 262
    .line 263
    .line 264
    goto :goto_8

    .line 265
    :cond_8
    invoke-virtual {v0, v3}, LB2/b;->o(Lh3/b;)V

    .line 266
    .line 267
    .line 268
    :goto_8
    new-instance v0, LB2/b;

    .line 269
    .line 270
    const-string v1, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getAudioTracks"

    .line 271
    .line 272
    invoke-static {v1, p2}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-static {}, Lr3/z;->a()Lh3/l;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    invoke-direct {v0, p0, v1, v2, v3}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 281
    .line 282
    .line 283
    if-eqz p1, :cond_9

    .line 284
    .line 285
    new-instance v1, Lr3/y;

    .line 286
    .line 287
    const/16 v2, 0x9

    .line 288
    .line 289
    invoke-direct {v1, p1, v2}, Lr3/y;-><init>(Lr3/A;I)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, v1}, LB2/b;->o(Lh3/b;)V

    .line 293
    .line 294
    .line 295
    goto :goto_9

    .line 296
    :cond_9
    invoke-virtual {v0, v3}, LB2/b;->o(Lh3/b;)V

    .line 297
    .line 298
    .line 299
    :goto_9
    new-instance v0, LB2/b;

    .line 300
    .line 301
    const-string v1, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.selectAudioTrack"

    .line 302
    .line 303
    invoke-static {v1, p2}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object p2

    .line 307
    invoke-static {}, Lr3/z;->a()Lh3/l;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    invoke-direct {v0, p0, p2, v1, v3}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 312
    .line 313
    .line 314
    if-eqz p1, :cond_a

    .line 315
    .line 316
    new-instance p0, Lr3/y;

    .line 317
    .line 318
    const/4 p2, 0x0

    .line 319
    invoke-direct {p0, p1, p2}, Lr3/y;-><init>(Lr3/A;I)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v0, p0}, LB2/b;->o(Lh3/b;)V

    .line 323
    .line 324
    .line 325
    return-void

    .line 326
    :cond_a
    invoke-virtual {v0, v3}, LB2/b;->o(Lh3/b;)V

    .line 327
    .line 328
    .line 329
    return-void
.end method
