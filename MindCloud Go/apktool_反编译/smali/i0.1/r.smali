.class public final Li0/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv0/p;


# static fields
.field public static final A:Ljava/util/regex/Pattern;

.field public static final A0:Ljava/util/regex/Pattern;

.field public static final B:Ljava/util/regex/Pattern;

.field public static final B0:Ljava/util/regex/Pattern;

.field public static final C:Ljava/util/regex/Pattern;

.field public static final C0:Ljava/util/regex/Pattern;

.field public static final D:Ljava/util/regex/Pattern;

.field public static final D0:Ljava/util/regex/Pattern;

.field public static final E:Ljava/util/regex/Pattern;

.field public static final E0:Ljava/util/regex/Pattern;

.field public static final F:Ljava/util/regex/Pattern;

.field public static final F0:Ljava/util/regex/Pattern;

.field public static final G:Ljava/util/regex/Pattern;

.field public static final G0:Ljava/util/regex/Pattern;

.field public static final H:Ljava/util/regex/Pattern;

.field public static final H0:Ljava/util/regex/Pattern;

.field public static final I:Ljava/util/regex/Pattern;

.field public static final I0:Ljava/util/regex/Pattern;

.field public static final J:Ljava/util/regex/Pattern;

.field public static final K:Ljava/util/regex/Pattern;

.field public static final L:Ljava/util/regex/Pattern;

.field public static final M:Ljava/util/regex/Pattern;

.field public static final N:Ljava/util/regex/Pattern;

.field public static final O:Ljava/util/regex/Pattern;

.field public static final P:Ljava/util/regex/Pattern;

.field public static final Q:Ljava/util/regex/Pattern;

.field public static final R:Ljava/util/regex/Pattern;

.field public static final S:Ljava/util/regex/Pattern;

.field public static final T:Ljava/util/regex/Pattern;

.field public static final U:Ljava/util/regex/Pattern;

.field public static final V:Ljava/util/regex/Pattern;

.field public static final W:Ljava/util/regex/Pattern;

.field public static final X:Ljava/util/regex/Pattern;

.field public static final Y:Ljava/util/regex/Pattern;

.field public static final Z:Ljava/util/regex/Pattern;

.field public static final a0:Ljava/util/regex/Pattern;

.field public static final b0:Ljava/util/regex/Pattern;

.field public static final c0:Ljava/util/regex/Pattern;

.field public static final d0:Ljava/util/regex/Pattern;

.field public static final e0:Ljava/util/regex/Pattern;

.field public static final f0:Ljava/util/regex/Pattern;

.field public static final g0:Ljava/util/regex/Pattern;

.field public static final h0:Ljava/util/regex/Pattern;

.field public static final i0:Ljava/util/regex/Pattern;

.field public static final j0:Ljava/util/regex/Pattern;

.field public static final k0:Ljava/util/regex/Pattern;

.field public static final l0:Ljava/util/regex/Pattern;

.field public static final m:Ljava/util/regex/Pattern;

.field public static final m0:Ljava/util/regex/Pattern;

.field public static final n:Ljava/util/regex/Pattern;

.field public static final n0:Ljava/util/regex/Pattern;

.field public static final o:Ljava/util/regex/Pattern;

.field public static final o0:Ljava/util/regex/Pattern;

.field public static final p:Ljava/util/regex/Pattern;

.field public static final p0:Ljava/util/regex/Pattern;

.field public static final q:Ljava/util/regex/Pattern;

.field public static final q0:Ljava/util/regex/Pattern;

.field public static final r:Ljava/util/regex/Pattern;

.field public static final r0:Ljava/util/regex/Pattern;

.field public static final s:Ljava/util/regex/Pattern;

.field public static final s0:Ljava/util/regex/Pattern;

.field public static final t:Ljava/util/regex/Pattern;

.field public static final t0:Ljava/util/regex/Pattern;

.field public static final u:Ljava/util/regex/Pattern;

.field public static final u0:Ljava/util/regex/Pattern;

.field public static final v:Ljava/util/regex/Pattern;

.field public static final v0:Ljava/util/regex/Pattern;

.field public static final w:Ljava/util/regex/Pattern;

.field public static final w0:Ljava/util/regex/Pattern;

.field public static final x:Ljava/util/regex/Pattern;

.field public static final x0:Ljava/util/regex/Pattern;

.field public static final y:Ljava/util/regex/Pattern;

.field public static final y0:Ljava/util/regex/Pattern;

.field public static final z:Ljava/util/regex/Pattern;

.field public static final z0:Ljava/util/regex/Pattern;


# instance fields
.field public final k:Li0/o;

.field public final l:Li0/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "AVERAGE-BANDWIDTH=(\\d+)\\b"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Li0/r;->m:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    const-string v0, "VIDEO=\"((?:.|\u000c)+?)\""

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Li0/r;->n:Ljava/util/regex/Pattern;

    .line 16
    .line 17
    const-string v0, "AUDIO=\"((?:.|\u000c)+?)\""

    .line 18
    .line 19
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Li0/r;->o:Ljava/util/regex/Pattern;

    .line 24
    .line 25
    const-string v0, "SUBTITLES=\"((?:.|\u000c)+?)\""

    .line 26
    .line 27
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Li0/r;->p:Ljava/util/regex/Pattern;

    .line 32
    .line 33
    const-string v0, "CLOSED-CAPTIONS=\"((?:.|\u000c)+?)\""

    .line 34
    .line 35
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Li0/r;->q:Ljava/util/regex/Pattern;

    .line 40
    .line 41
    const-string v0, "[^-]BANDWIDTH=(\\d+)\\b"

    .line 42
    .line 43
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Li0/r;->r:Ljava/util/regex/Pattern;

    .line 48
    .line 49
    const-string v0, "CHANNELS=\"((?:.|\u000c)+?)\""

    .line 50
    .line 51
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Li0/r;->s:Ljava/util/regex/Pattern;

    .line 56
    .line 57
    const-string v0, "VIDEO-RANGE=(SDR|PQ|HLG)"

    .line 58
    .line 59
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sput-object v0, Li0/r;->t:Ljava/util/regex/Pattern;

    .line 64
    .line 65
    const-string v0, "CODECS=\"((?:.|\u000c)+?)\""

    .line 66
    .line 67
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Li0/r;->u:Ljava/util/regex/Pattern;

    .line 72
    .line 73
    const-string v0, "SUPPLEMENTAL-CODECS=\"((?:.|\u000c)+?)\""

    .line 74
    .line 75
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sput-object v0, Li0/r;->v:Ljava/util/regex/Pattern;

    .line 80
    .line 81
    const-string v0, "RESOLUTION=(\\d+x\\d+)"

    .line 82
    .line 83
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Li0/r;->w:Ljava/util/regex/Pattern;

    .line 88
    .line 89
    const-string v0, "FRAME-RATE=([\\d\\.]+)\\b"

    .line 90
    .line 91
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sput-object v0, Li0/r;->x:Ljava/util/regex/Pattern;

    .line 96
    .line 97
    const-string v0, "#EXT-X-TARGETDURATION:(\\d+)\\b"

    .line 98
    .line 99
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    sput-object v0, Li0/r;->y:Ljava/util/regex/Pattern;

    .line 104
    .line 105
    const-string v0, "DURATION=([\\d\\.]+)\\b"

    .line 106
    .line 107
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    sput-object v0, Li0/r;->z:Ljava/util/regex/Pattern;

    .line 112
    .line 113
    const-string v0, "[:,]DURATION=([\\d\\.]+)\\b"

    .line 114
    .line 115
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    sput-object v0, Li0/r;->A:Ljava/util/regex/Pattern;

    .line 120
    .line 121
    const-string v0, "PART-TARGET=([\\d\\.]+)\\b"

    .line 122
    .line 123
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    sput-object v0, Li0/r;->B:Ljava/util/regex/Pattern;

    .line 128
    .line 129
    const-string v0, "#EXT-X-VERSION:(\\d+)\\b"

    .line 130
    .line 131
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    sput-object v0, Li0/r;->C:Ljava/util/regex/Pattern;

    .line 136
    .line 137
    const-string v0, "#EXT-X-PLAYLIST-TYPE:(.+)\\b"

    .line 138
    .line 139
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    sput-object v0, Li0/r;->D:Ljava/util/regex/Pattern;

    .line 144
    .line 145
    const-string v0, "CAN-SKIP-UNTIL=([\\d\\.]+)\\b"

    .line 146
    .line 147
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    sput-object v0, Li0/r;->E:Ljava/util/regex/Pattern;

    .line 152
    .line 153
    const-string v0, "CAN-SKIP-DATERANGES"

    .line 154
    .line 155
    invoke-static {v0}, Li0/r;->a(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    sput-object v0, Li0/r;->F:Ljava/util/regex/Pattern;

    .line 160
    .line 161
    const-string v0, "SKIPPED-SEGMENTS=(\\d+)\\b"

    .line 162
    .line 163
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    sput-object v0, Li0/r;->G:Ljava/util/regex/Pattern;

    .line 168
    .line 169
    const-string v0, "[:|,]HOLD-BACK=([\\d\\.]+)\\b"

    .line 170
    .line 171
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    sput-object v0, Li0/r;->H:Ljava/util/regex/Pattern;

    .line 176
    .line 177
    const-string v0, "PART-HOLD-BACK=([\\d\\.]+)\\b"

    .line 178
    .line 179
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    sput-object v0, Li0/r;->I:Ljava/util/regex/Pattern;

    .line 184
    .line 185
    const-string v0, "CAN-BLOCK-RELOAD"

    .line 186
    .line 187
    invoke-static {v0}, Li0/r;->a(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    sput-object v0, Li0/r;->J:Ljava/util/regex/Pattern;

    .line 192
    .line 193
    const-string v0, "#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b"

    .line 194
    .line 195
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    sput-object v0, Li0/r;->K:Ljava/util/regex/Pattern;

    .line 200
    .line 201
    const-string v0, "#EXTINF:([\\d\\.]+)\\b"

    .line 202
    .line 203
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    sput-object v0, Li0/r;->L:Ljava/util/regex/Pattern;

    .line 208
    .line 209
    const-string v0, "#EXTINF:[\\d\\.]+\\b,(.+)"

    .line 210
    .line 211
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    sput-object v0, Li0/r;->M:Ljava/util/regex/Pattern;

    .line 216
    .line 217
    const-string v0, "LAST-MSN=(\\d+)\\b"

    .line 218
    .line 219
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    sput-object v0, Li0/r;->N:Ljava/util/regex/Pattern;

    .line 224
    .line 225
    const-string v0, "LAST-PART=(\\d+)\\b"

    .line 226
    .line 227
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    sput-object v0, Li0/r;->O:Ljava/util/regex/Pattern;

    .line 232
    .line 233
    const-string v0, "TIME-OFFSET=(-?[\\d\\.]+)\\b"

    .line 234
    .line 235
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    sput-object v0, Li0/r;->P:Ljava/util/regex/Pattern;

    .line 240
    .line 241
    const-string v0, "#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b"

    .line 242
    .line 243
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    sput-object v0, Li0/r;->Q:Ljava/util/regex/Pattern;

    .line 248
    .line 249
    const-string v0, "BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\""

    .line 250
    .line 251
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    sput-object v0, Li0/r;->R:Ljava/util/regex/Pattern;

    .line 256
    .line 257
    const-string v0, "BYTERANGE-START=(\\d+)\\b"

    .line 258
    .line 259
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    sput-object v0, Li0/r;->S:Ljava/util/regex/Pattern;

    .line 264
    .line 265
    const-string v0, "BYTERANGE-LENGTH=(\\d+)\\b"

    .line 266
    .line 267
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    sput-object v0, Li0/r;->T:Ljava/util/regex/Pattern;

    .line 272
    .line 273
    const-string v0, "METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)"

    .line 274
    .line 275
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    sput-object v0, Li0/r;->U:Ljava/util/regex/Pattern;

    .line 280
    .line 281
    const-string v0, "KEYFORMAT=\"((?:.|\u000c)+?)\""

    .line 282
    .line 283
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    sput-object v0, Li0/r;->V:Ljava/util/regex/Pattern;

    .line 288
    .line 289
    const-string v0, "KEYFORMATVERSIONS=\"((?:.|\u000c)+?)\""

    .line 290
    .line 291
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    sput-object v0, Li0/r;->W:Ljava/util/regex/Pattern;

    .line 296
    .line 297
    const-string v0, "URI=\"((?:.|\u000c)+?)\""

    .line 298
    .line 299
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    sput-object v0, Li0/r;->X:Ljava/util/regex/Pattern;

    .line 304
    .line 305
    const-string v0, "IV=([^,.*]+)"

    .line 306
    .line 307
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    sput-object v0, Li0/r;->Y:Ljava/util/regex/Pattern;

    .line 312
    .line 313
    const-string v0, "TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)"

    .line 314
    .line 315
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    sput-object v0, Li0/r;->Z:Ljava/util/regex/Pattern;

    .line 320
    .line 321
    const-string v0, "TYPE=(PART|MAP)"

    .line 322
    .line 323
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    sput-object v0, Li0/r;->a0:Ljava/util/regex/Pattern;

    .line 328
    .line 329
    const-string v0, "LANGUAGE=\"((?:.|\u000c)+?)\""

    .line 330
    .line 331
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    sput-object v0, Li0/r;->b0:Ljava/util/regex/Pattern;

    .line 336
    .line 337
    const-string v0, "NAME=\"((?:.|\u000c)+?)\""

    .line 338
    .line 339
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    sput-object v0, Li0/r;->c0:Ljava/util/regex/Pattern;

    .line 344
    .line 345
    const-string v0, "GROUP-ID=\"((?:.|\u000c)+?)\""

    .line 346
    .line 347
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    sput-object v0, Li0/r;->d0:Ljava/util/regex/Pattern;

    .line 352
    .line 353
    const-string v0, "CHARACTERISTICS=\"((?:.|\u000c)+?)\""

    .line 354
    .line 355
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    sput-object v0, Li0/r;->e0:Ljava/util/regex/Pattern;

    .line 360
    .line 361
    const-string v0, "INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\""

    .line 362
    .line 363
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    sput-object v0, Li0/r;->f0:Ljava/util/regex/Pattern;

    .line 368
    .line 369
    const-string v0, "AUTOSELECT"

    .line 370
    .line 371
    invoke-static {v0}, Li0/r;->a(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    sput-object v0, Li0/r;->g0:Ljava/util/regex/Pattern;

    .line 376
    .line 377
    const-string v0, "DEFAULT"

    .line 378
    .line 379
    invoke-static {v0}, Li0/r;->a(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    sput-object v0, Li0/r;->h0:Ljava/util/regex/Pattern;

    .line 384
    .line 385
    const-string v0, "FORCED"

    .line 386
    .line 387
    invoke-static {v0}, Li0/r;->a(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    sput-object v0, Li0/r;->i0:Ljava/util/regex/Pattern;

    .line 392
    .line 393
    const-string v0, "INDEPENDENT"

    .line 394
    .line 395
    invoke-static {v0}, Li0/r;->a(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    sput-object v0, Li0/r;->j0:Ljava/util/regex/Pattern;

    .line 400
    .line 401
    const-string v0, "GAP"

    .line 402
    .line 403
    invoke-static {v0}, Li0/r;->a(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    sput-object v0, Li0/r;->k0:Ljava/util/regex/Pattern;

    .line 408
    .line 409
    const-string v0, "PRECISE"

    .line 410
    .line 411
    invoke-static {v0}, Li0/r;->a(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    sput-object v0, Li0/r;->l0:Ljava/util/regex/Pattern;

    .line 416
    .line 417
    const-string v0, "VALUE=\"((?:.|\u000c)+?)\""

    .line 418
    .line 419
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    sput-object v0, Li0/r;->m0:Ljava/util/regex/Pattern;

    .line 424
    .line 425
    const-string v0, "IMPORT=\"((?:.|\u000c)+?)\""

    .line 426
    .line 427
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    sput-object v0, Li0/r;->n0:Ljava/util/regex/Pattern;

    .line 432
    .line 433
    const-string v0, "[:,]ID=\"((?:.|\u000c)+?)\""

    .line 434
    .line 435
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    sput-object v0, Li0/r;->o0:Ljava/util/regex/Pattern;

    .line 440
    .line 441
    const-string v0, "CLASS=\"((?:.|\u000c)+?)\""

    .line 442
    .line 443
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    sput-object v0, Li0/r;->p0:Ljava/util/regex/Pattern;

    .line 448
    .line 449
    const-string v0, "START-DATE=\"((?:.|\u000c)+?)\""

    .line 450
    .line 451
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    sput-object v0, Li0/r;->q0:Ljava/util/regex/Pattern;

    .line 456
    .line 457
    const-string v0, "CUE=\"((?:.|\u000c)+?)\""

    .line 458
    .line 459
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 460
    .line 461
    .line 462
    move-result-object v0

    .line 463
    sput-object v0, Li0/r;->r0:Ljava/util/regex/Pattern;

    .line 464
    .line 465
    const-string v0, "END-DATE=\"((?:.|\u000c)+?)\""

    .line 466
    .line 467
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    sput-object v0, Li0/r;->s0:Ljava/util/regex/Pattern;

    .line 472
    .line 473
    const-string v0, "PLANNED-DURATION=([\\d\\.]+)\\b"

    .line 474
    .line 475
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    sput-object v0, Li0/r;->t0:Ljava/util/regex/Pattern;

    .line 480
    .line 481
    const-string v0, "END-ON-NEXT"

    .line 482
    .line 483
    invoke-static {v0}, Li0/r;->a(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    sput-object v0, Li0/r;->u0:Ljava/util/regex/Pattern;

    .line 488
    .line 489
    const-string v0, "X-ASSET-URI=\"((?:.|\u000c)+?)\""

    .line 490
    .line 491
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    sput-object v0, Li0/r;->v0:Ljava/util/regex/Pattern;

    .line 496
    .line 497
    const-string v0, "X-ASSET-LIST=\"((?:.|\u000c)+?)\""

    .line 498
    .line 499
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    sput-object v0, Li0/r;->w0:Ljava/util/regex/Pattern;

    .line 504
    .line 505
    const-string v0, "X-RESUME-OFFSET=(-?[\\d\\.]+)\\b"

    .line 506
    .line 507
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    sput-object v0, Li0/r;->x0:Ljava/util/regex/Pattern;

    .line 512
    .line 513
    const-string v0, "X-PLAYOUT-LIMIT=([\\d\\.]+)\\b"

    .line 514
    .line 515
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    sput-object v0, Li0/r;->y0:Ljava/util/regex/Pattern;

    .line 520
    .line 521
    const-string v0, "X-SNAP=\"((?:.|\u000c)+?)\""

    .line 522
    .line 523
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    sput-object v0, Li0/r;->z0:Ljava/util/regex/Pattern;

    .line 528
    .line 529
    const-string v0, "X-RESTRICT=\"((?:.|\u000c)+?)\""

    .line 530
    .line 531
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    sput-object v0, Li0/r;->A0:Ljava/util/regex/Pattern;

    .line 536
    .line 537
    const-string v0, "X-CONTENT-MAY-VARY=\"((?:.|\u000c)+?)\""

    .line 538
    .line 539
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 540
    .line 541
    .line 542
    move-result-object v0

    .line 543
    sput-object v0, Li0/r;->B0:Ljava/util/regex/Pattern;

    .line 544
    .line 545
    const-string v0, "X-TIMELINE-OCCUPIES=\"((?:.|\u000c)+?)\""

    .line 546
    .line 547
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    sput-object v0, Li0/r;->C0:Ljava/util/regex/Pattern;

    .line 552
    .line 553
    const-string v0, "X-TIMELINE-STYLE=\"((?:.|\u000c)+?)\""

    .line 554
    .line 555
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    sput-object v0, Li0/r;->D0:Ljava/util/regex/Pattern;

    .line 560
    .line 561
    const-string v0, "X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b"

    .line 562
    .line 563
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    sput-object v0, Li0/r;->E0:Ljava/util/regex/Pattern;

    .line 568
    .line 569
    const-string v0, "X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b"

    .line 570
    .line 571
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    sput-object v0, Li0/r;->F0:Ljava/util/regex/Pattern;

    .line 576
    .line 577
    const-string v0, "X-SKIP-CONTROL-LABEL-ID=\"((?:.|\u000c)+?)\""

    .line 578
    .line 579
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    sput-object v0, Li0/r;->G0:Ljava/util/regex/Pattern;

    .line 584
    .line 585
    const-string v0, "\\{\\$([a-zA-Z0-9\\-_]+)\\}"

    .line 586
    .line 587
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    sput-object v0, Li0/r;->H0:Ljava/util/regex/Pattern;

    .line 592
    .line 593
    const-string v0, "\\b(X-[A-Z0-9-]+)="

    .line 594
    .line 595
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 596
    .line 597
    .line 598
    move-result-object v0

    .line 599
    sput-object v0, Li0/r;->I0:Ljava/util/regex/Pattern;

    .line 600
    .line 601
    return-void
.end method

.method public constructor <init>(Li0/o;Li0/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li0/r;->k:Li0/o;

    .line 5
    .line 6
    iput-object p2, p0, Li0/r;->l:Li0/l;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Ljava/lang/String;)Ljava/util/regex/Pattern;
    .locals 1

    .line 1
    const-string v0, "=(NO|YES)"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static b(Ljava/lang/String;[LU/k;)LU/l;
    .locals 7

    .line 1
    array-length v0, p1

    .line 2
    new-array v0, v0, [LU/k;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    array-length v2, p1

    .line 6
    if-ge v1, v2, :cond_0

    .line 7
    .line 8
    aget-object v2, p1, v1

    .line 9
    .line 10
    new-instance v3, LU/k;

    .line 11
    .line 12
    iget-object v4, v2, LU/k;->l:Ljava/util/UUID;

    .line 13
    .line 14
    iget-object v5, v2, LU/k;->m:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v2, v2, LU/k;->n:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    invoke-direct {v3, v4, v5, v2, v6}, LU/k;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 20
    .line 21
    .line 22
    aput-object v3, v0, v1

    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, LU/l;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-direct {p1, p0, v1, v0}, LU/l;-><init>(Ljava/lang/String;Z[LU/k;)V

    .line 31
    .line 32
    .line 33
    return-object p1
.end method

.method public static c(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)LU/k;
    .locals 8

    .line 1
    sget-object v0, Li0/r;->W:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    const-string v1, "1"

    .line 4
    .line 5
    invoke-static {p0, v0, v1, p2}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v2, "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed"

    .line 10
    .line 11
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    const/16 v4, 0x2c

    .line 17
    .line 18
    const-string v5, "video/mp4"

    .line 19
    .line 20
    sget-object v6, Li0/r;->X:Ljava/util/regex/Pattern;

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-static {p0, v6, p2}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    new-instance p1, LU/k;

    .line 30
    .line 31
    sget-object p2, LU/f;->d:Ljava/util/UUID;

    .line 32
    .line 33
    invoke-virtual {p0, v4}, Ljava/lang/String;->indexOf(I)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0, v3}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-direct {p1, p2, v7, v5, p0}, LU/k;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 46
    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_0
    const-string v2, "com.widevine"

    .line 50
    .line 51
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    new-instance p1, LU/k;

    .line 58
    .line 59
    sget-object p2, LU/f;->d:Ljava/util/UUID;

    .line 60
    .line 61
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 62
    .line 63
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    const-string v0, "hls"

    .line 70
    .line 71
    invoke-direct {p1, p2, v7, v0, p0}, LU/k;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 72
    .line 73
    .line 74
    return-object p1

    .line 75
    :cond_1
    const-string v2, "com.microsoft.playready"

    .line 76
    .line 77
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_2

    .line 82
    .line 83
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_2

    .line 88
    .line 89
    invoke-static {p0, v6, p2}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {p0, v4}, Ljava/lang/String;->indexOf(I)I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-static {p0, v3}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    sget-object p1, LU/f;->e:Ljava/util/UUID;

    .line 106
    .line 107
    invoke-static {p1, v7, p0}, LT0/w;->a(Ljava/util/UUID;[Ljava/util/UUID;[B)[B

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    new-instance p2, LU/k;

    .line 112
    .line 113
    invoke-direct {p2, p1, v7, v5, p0}, LU/k;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 114
    .line 115
    .line 116
    return-object p2

    .line 117
    :cond_2
    return-object v7
.end method

.method public static d(Li0/o;Li0/l;LC1/i;Ljava/lang/String;)Li0/l;
    .locals 131

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    iget-boolean v2, v0, Li0/p;->c:Z

    .line 2
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 3
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 4
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 5
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 6
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 7
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 8
    new-instance v9, Ljava/util/LinkedHashMap;

    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 9
    new-instance v10, Li0/k;

    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    const/16 v18, 0x0

    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v13, 0x0

    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct/range {v10 .. v18}, Li0/k;-><init>(JZJJZ)V

    .line 10
    new-instance v11, Ljava/util/TreeMap;

    invoke-direct {v11}, Ljava/util/TreeMap;-><init>()V

    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    const-wide/16 v19, 0x0

    .line 11
    const-string v15, ""

    const-wide/16 v21, -0x1

    move/from16 v23, v2

    move-object/from16 v74, v15

    move-wide/from16 v45, v17

    move-wide/from16 v77, v45

    move-wide/from16 v24, v19

    move-wide/from16 v35, v24

    move-wide/from16 v40, v35

    move-wide/from16 v42, v40

    move-wide/from16 v57, v42

    move-wide/from16 v72, v57

    move-wide/from16 v75, v72

    move-wide/from16 v79, v75

    move-wide/from16 v38, v21

    move-wide/from16 v81, v38

    const/4 v2, 0x0

    const/4 v12, 0x0

    const/16 v26, 0x0

    const/16 v34, 0x0

    const/16 v37, 0x0

    const/16 v44, 0x0

    const/16 v47, 0x1

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v53, 0x0

    const/16 v56, 0x0

    const/16 v60, 0x0

    const/16 v69, 0x0

    const/16 v70, 0x0

    const/16 v71, 0x0

    move-wide/from16 v19, v77

    move-wide/from16 v21, v19

    move-wide/from16 v16, v79

    const/16 v18, 0x0

    .line 12
    :goto_0
    invoke-virtual/range {p2 .. p2}, LC1/i;->M()Z

    move-result v27

    const-string v13, "HIGHLIGHT"

    const-string v14, "POINT"

    move-object/from16 v85, v10

    if-eqz v27, :cond_b1

    .line 13
    invoke-virtual/range {p2 .. p2}, LC1/i;->Q()Ljava/lang/String;

    move-result-object v10

    move-object/from16 v86, v2

    .line 14
    const-string v2, "#EXT"

    invoke-virtual {v10, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 15
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    :cond_0
    const-string v2, "#EXT-X-PLAYLIST-TYPE"

    invoke-virtual {v10, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    const/16 v28, 0x2

    if-eqz v2, :cond_3

    .line 17
    sget-object v2, Li0/r;->D:Ljava/util/regex/Pattern;

    invoke-static {v10, v2, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    .line 18
    const-string v10, "VOD"

    invoke-virtual {v10, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1

    const/16 v44, 0x1

    goto :goto_1

    .line 19
    :cond_1
    const-string v10, "EVENT"

    invoke-virtual {v10, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move/from16 v44, v28

    :cond_2
    :goto_1
    move-object/from16 v10, v85

    :goto_2
    move-object/from16 v2, v86

    goto :goto_0

    .line 20
    :cond_3
    const-string v2, "#EXT-X-I-FRAMES-ONLY"

    invoke-virtual {v10, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    move-object/from16 v10, v85

    move-object/from16 v2, v86

    const/16 v70, 0x1

    goto :goto_0

    .line 21
    :cond_4
    const-string v2, "#EXT-X-START"

    invoke-virtual {v10, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    const-wide v29, 0x412e848000000000L    # 1000000.0

    if-eqz v2, :cond_5

    .line 22
    sget-object v2, Li0/r;->P:Ljava/util/regex/Pattern;

    .line 23
    sget-object v13, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static {v10, v2, v13}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v13

    mul-double v13, v13, v29

    double-to-long v13, v13

    .line 24
    sget-object v2, Li0/r;->l0:Ljava/util/regex/Pattern;

    .line 25
    invoke-static {v10, v2}, Li0/r;->f(Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v18

    move-wide/from16 v45, v13

    goto :goto_1

    .line 26
    :cond_5
    const-string v2, "#EXT-X-SERVER-CONTROL"

    invoke-virtual {v10, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_9

    .line 27
    sget-object v2, Li0/r;->E:Ljava/util/regex/Pattern;

    const-wide/high16 v13, -0x3c20000000000000L    # -9.223372036854776E18

    invoke-static {v10, v2, v13, v14}, Li0/r;->g(Ljava/lang/String;Ljava/util/regex/Pattern;D)D

    move-result-wide v27

    cmpl-double v2, v27, v13

    if-nez v2, :cond_6

    move-wide/from16 v88, v77

    goto :goto_3

    :cond_6
    mul-double v13, v27, v29

    double-to-long v13, v13

    move-wide/from16 v88, v13

    .line 28
    :goto_3
    sget-object v2, Li0/r;->F:Ljava/util/regex/Pattern;

    .line 29
    invoke-static {v10, v2}, Li0/r;->f(Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v90

    .line 30
    sget-object v2, Li0/r;->H:Ljava/util/regex/Pattern;

    const-wide/high16 v13, -0x3c20000000000000L    # -9.223372036854776E18

    .line 31
    invoke-static {v10, v2, v13, v14}, Li0/r;->g(Ljava/lang/String;Ljava/util/regex/Pattern;D)D

    move-result-wide v27

    cmpl-double v2, v27, v13

    if-nez v2, :cond_7

    move-wide/from16 v91, v77

    goto :goto_4

    :cond_7
    mul-double v13, v27, v29

    double-to-long v13, v13

    move-wide/from16 v91, v13

    .line 32
    :goto_4
    sget-object v2, Li0/r;->I:Ljava/util/regex/Pattern;

    const-wide/high16 v13, -0x3c20000000000000L    # -9.223372036854776E18

    invoke-static {v10, v2, v13, v14}, Li0/r;->g(Ljava/lang/String;Ljava/util/regex/Pattern;D)D

    move-result-wide v27

    cmpl-double v2, v27, v13

    if-nez v2, :cond_8

    move-wide/from16 v93, v77

    goto :goto_5

    :cond_8
    mul-double v13, v27, v29

    double-to-long v13, v13

    move-wide/from16 v93, v13

    .line 33
    :goto_5
    sget-object v2, Li0/r;->J:Ljava/util/regex/Pattern;

    .line 34
    invoke-static {v10, v2}, Li0/r;->f(Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v95

    .line 35
    new-instance v87, Li0/k;

    invoke-direct/range {v87 .. v95}, Li0/k;-><init>(JZJJZ)V

    move-object/from16 v2, v86

    move-object/from16 v10, v87

    goto/16 :goto_0

    .line 36
    :cond_9
    const-string v2, "#EXT-X-PART-INF"

    invoke-virtual {v10, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_a

    .line 37
    sget-object v2, Li0/r;->B:Ljava/util/regex/Pattern;

    .line 38
    sget-object v13, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static {v10, v2, v13}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v13

    mul-double v13, v13, v29

    double-to-long v13, v13

    move-wide/from16 v21, v13

    goto/16 :goto_1

    .line 39
    :cond_a
    const-string v2, "#EXT-X-MAP"

    invoke-virtual {v10, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    move/from16 v31, v2

    sget-object v2, Li0/r;->R:Ljava/util/regex/Pattern;

    move-object/from16 v87, v8

    const-string v8, "@"

    move-object/from16 v88, v4

    sget-object v4, Li0/r;->X:Ljava/util/regex/Pattern;

    if-eqz v31, :cond_10

    .line 40
    invoke-static {v10, v4, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v28

    const/4 v4, 0x0

    .line 41
    invoke-static {v10, v2, v4, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_b

    .line 42
    sget-object v4, LX/G;->a:Ljava/lang/String;

    const/4 v4, -0x1

    .line 43
    invoke-virtual {v2, v8, v4}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v2

    .line 44
    aget-object v4, v2, v69

    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v38

    .line 45
    array-length v4, v2

    const/4 v8, 0x1

    if-le v4, v8, :cond_b

    .line 46
    aget-object v2, v2, v8

    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v24

    :cond_b
    move-wide/from16 v31, v38

    cmp-long v2, v31, v81

    if-nez v2, :cond_c

    move-wide/from16 v29, v79

    goto :goto_6

    :cond_c
    move-wide/from16 v29, v24

    :goto_6
    if-eqz v60, :cond_e

    if-eqz v34, :cond_d

    goto :goto_7

    .line 47
    :cond_d
    const-string v0, "The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128."

    const/4 v4, 0x0

    invoke-static {v0, v4}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    move-result-object v0

    throw v0

    .line 48
    :cond_e
    :goto_7
    new-instance v27, Li0/i;

    move-object/from16 v33, v60

    invoke-direct/range {v27 .. v34}, Li0/i;-><init>(Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)V

    move-object/from16 v89, v34

    if-eqz v2, :cond_f

    add-long v29, v29, v31

    :cond_f
    move-wide/from16 v24, v29

    move-object/from16 v53, v27

    move-wide/from16 v38, v81

    move-object/from16 v10, v85

    move-object/from16 v2, v86

    move-object/from16 v8, v87

    move-object/from16 v4, v88

    move-object/from16 v34, v89

    goto/16 :goto_0

    :cond_10
    move-object/from16 v90, v9

    move-object/from16 v89, v34

    .line 49
    const-string v9, "#EXT-X-TARGETDURATION"

    invoke-virtual {v10, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    move-object/from16 v31, v13

    move-object/from16 v32, v14

    const-wide/32 v13, 0xf4240

    if-eqz v9, :cond_11

    .line 50
    sget-object v2, Li0/r;->y:Ljava/util/regex/Pattern;

    .line 51
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static {v10, v2, v4}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    int-to-long v8, v2

    mul-long v19, v8, v13

    :goto_8
    move-object/from16 v10, v85

    move-object/from16 v2, v86

    move-object/from16 v8, v87

    move-object/from16 v4, v88

    move-object/from16 v34, v89

    :goto_9
    move-object/from16 v9, v90

    goto/16 :goto_0

    .line 52
    :cond_11
    const-string v9, "#EXT-X-MEDIA-SEQUENCE"

    invoke-virtual {v10, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_12

    .line 53
    sget-object v2, Li0/r;->K:Ljava/util/regex/Pattern;

    .line 54
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static {v10, v2, v4}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v40

    move-wide/from16 v16, v40

    goto :goto_8

    .line 55
    :cond_12
    const-string v9, "#EXT-X-VERSION"

    invoke-virtual {v10, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_13

    .line 56
    sget-object v2, Li0/r;->C:Ljava/util/regex/Pattern;

    .line 57
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static {v10, v2, v4}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v47

    goto :goto_8

    .line 58
    :cond_13
    const-string v9, "#EXT-X-DEFINE"

    invoke-virtual {v10, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_16

    .line 59
    sget-object v2, Li0/r;->n0:Ljava/util/regex/Pattern;

    const/4 v4, 0x0

    .line 60
    invoke-static {v10, v2, v4, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_14

    .line 61
    iget-object v4, v0, Li0/o;->j:Ljava/util/Map;

    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_15

    .line 62
    invoke-virtual {v3, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    .line 63
    :cond_14
    sget-object v2, Li0/r;->c0:Ljava/util/regex/Pattern;

    .line 64
    invoke-static {v10, v2, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    sget-object v4, Li0/r;->m0:Ljava/util/regex/Pattern;

    .line 65
    invoke-static {v10, v4, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v4

    .line 66
    invoke-virtual {v3, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_15
    :goto_a
    move-object v2, v5

    move-object/from16 v115, v7

    move-object/from16 v116, v11

    move-object/from16 v68, v15

    move-wide/from16 v31, v35

    move-object/from16 v67, v53

    move/from16 v30, v56

    move/from16 v8, v69

    move-wide/from16 v28, v72

    move-object/from16 v27, v74

    move-object/from16 v4, v88

    move-object/from16 v5, v90

    move-wide/from16 v55, v24

    goto/16 :goto_6d

    .line 67
    :cond_16
    const-string v9, "#EXTINF"

    invoke-virtual {v10, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_17

    .line 68
    sget-object v2, Li0/r;->L:Ljava/util/regex/Pattern;

    .line 69
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static {v10, v2, v4}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    .line 70
    new-instance v4, Ljava/math/BigDecimal;

    invoke-direct {v4, v2}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V

    .line 71
    new-instance v2, Ljava/math/BigDecimal;

    invoke-direct {v2, v13, v14}, Ljava/math/BigDecimal;-><init>(J)V

    invoke-virtual {v4, v2}, Ljava/math/BigDecimal;->multiply(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    move-result-object v2

    invoke-virtual {v2}, Ljava/math/BigDecimal;->longValue()J

    move-result-wide v72

    .line 72
    sget-object v2, Li0/r;->M:Ljava/util/regex/Pattern;

    invoke-static {v10, v2, v15, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v74

    goto/16 :goto_8

    .line 73
    :cond_17
    const-string v9, "#EXT-X-SKIP"

    invoke-virtual {v10, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_20

    .line 74
    sget-object v2, Li0/r;->G:Ljava/util/regex/Pattern;

    .line 75
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static {v10, v2, v4}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    if-eqz v1, :cond_18

    .line 76
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_18

    const/4 v4, 0x1

    goto :goto_b

    :cond_18
    move/from16 v4, v69

    :goto_b
    invoke-static {v4}, La/a;->u(Z)V

    .line 77
    sget-object v4, LX/G;->a:Ljava/lang/String;

    iget-wide v8, v1, Li0/l;->k:J

    iget-object v4, v1, Li0/l;->r:Lv2/I;

    sub-long v8, v16, v8

    long-to-int v8, v8

    add-int/2addr v2, v8

    if-ltz v8, :cond_1f

    .line 78
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v9

    if-gt v2, v9, :cond_1f

    move-wide/from16 v9, v57

    move-object/from16 v34, v89

    move-wide/from16 v58, v35

    :goto_c
    if-ge v8, v2, :cond_1e

    .line 79
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Li0/i;

    const-wide/16 v91, 0x1

    .line 80
    iget-wide v13, v1, Li0/l;->k:J

    cmp-long v10, v16, v13

    if-eqz v10, :cond_1a

    .line 81
    iget v10, v1, Li0/l;->j:I

    sub-int v10, v10, v50

    iget v13, v9, Li0/j;->n:I

    add-int v98, v10, v13

    .line 82
    iget-object v10, v9, Li0/i;->w:Lv2/I;

    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    move-wide/from16 v99, v58

    move/from16 v14, v69

    .line 83
    :goto_d
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v0

    if-ge v14, v0, :cond_19

    .line 84
    invoke-interface {v10, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li0/g;

    .line 85
    new-instance v93, Li0/g;

    move/from16 v27, v2

    .line 86
    iget-object v2, v0, Li0/j;->k:Ljava/lang/String;

    move-object/from16 v94, v2

    .line 87
    iget-object v2, v0, Li0/j;->l:Li0/i;

    move-object/from16 v95, v2

    iget-wide v1, v0, Li0/j;->m:J

    move-wide/from16 v96, v1

    iget-object v1, v0, Li0/j;->p:LU/l;

    iget-object v2, v0, Li0/j;->q:Ljava/lang/String;

    move-object/from16 v101, v1

    iget-object v1, v0, Li0/j;->r:Ljava/lang/String;

    move-object/from16 v103, v1

    move-object/from16 v102, v2

    iget-wide v1, v0, Li0/j;->s:J

    move-wide/from16 v104, v1

    iget-wide v1, v0, Li0/j;->t:J

    move-wide/from16 v106, v1

    iget-boolean v1, v0, Li0/j;->u:Z

    iget-boolean v2, v0, Li0/g;->v:Z

    move/from16 v108, v1

    iget-boolean v1, v0, Li0/g;->w:Z

    move/from16 v110, v1

    move/from16 v109, v2

    invoke-direct/range {v93 .. v110}, Li0/g;-><init>(Ljava/lang/String;Li0/i;JIJLU/l;Ljava/lang/String;Ljava/lang/String;JJZZZ)V

    move-object/from16 v1, v93

    .line 88
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    iget-wide v0, v0, Li0/j;->m:J

    add-long v99, v99, v0

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v1, p1

    move/from16 v2, v27

    goto :goto_d

    :cond_19
    move/from16 v27, v2

    .line 90
    new-instance v51, Li0/i;

    iget-object v0, v9, Li0/j;->k:Ljava/lang/String;

    iget-object v1, v9, Li0/j;->l:Li0/i;

    iget-object v2, v9, Li0/i;->v:Ljava/lang/String;

    move-object/from16 v52, v0

    move-object/from16 v53, v1

    iget-wide v0, v9, Li0/j;->m:J

    iget-object v10, v9, Li0/j;->p:LU/l;

    iget-object v14, v9, Li0/j;->q:Ljava/lang/String;

    move-wide/from16 v55, v0

    iget-object v0, v9, Li0/j;->r:Ljava/lang/String;

    move-object/from16 v62, v0

    iget-wide v0, v9, Li0/j;->s:J

    move-wide/from16 v63, v0

    iget-wide v0, v9, Li0/j;->t:J

    iget-boolean v9, v9, Li0/j;->u:Z

    move-wide/from16 v65, v0

    move-object/from16 v54, v2

    move/from16 v67, v9

    move-object/from16 v60, v10

    move-object/from16 v68, v13

    move-object/from16 v61, v14

    move/from16 v57, v98

    invoke-direct/range {v51 .. v68}, Li0/i;-><init>(Ljava/lang/String;Li0/i;Ljava/lang/String;JIJLU/l;Ljava/lang/String;Ljava/lang/String;JJZLjava/util/List;)V

    move-object/from16 v9, v51

    goto :goto_e

    :cond_1a
    move/from16 v27, v2

    .line 91
    :goto_e
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    iget-wide v0, v9, Li0/j;->m:J

    iget-object v2, v9, Li0/j;->r:Ljava/lang/String;

    add-long v0, v58, v0

    .line 93
    iget-wide v13, v9, Li0/j;->t:J

    cmp-long v10, v13, v81

    move-wide/from16 v28, v0

    if-eqz v10, :cond_1b

    .line 94
    iget-wide v0, v9, Li0/j;->s:J

    add-long v24, v0, v13

    .line 95
    :cond_1b
    iget v0, v9, Li0/j;->n:I

    .line 96
    iget-object v1, v9, Li0/j;->l:Li0/i;

    .line 97
    iget-object v10, v9, Li0/j;->p:LU/l;

    .line 98
    iget-object v9, v9, Li0/j;->q:Ljava/lang/String;

    if-eqz v2, :cond_1c

    .line 99
    invoke-static/range {v40 .. v41}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_1d

    :cond_1c
    move-object/from16 v34, v2

    :cond_1d
    add-long v40, v40, v91

    add-int/lit8 v8, v8, 0x1

    move/from16 v56, v0

    move-object/from16 v53, v1

    move-object/from16 v60, v9

    move-object/from16 v37, v10

    move/from16 v2, v27

    move-wide/from16 v9, v28

    move-wide/from16 v58, v9

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    goto/16 :goto_c

    :cond_1e
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-wide/from16 v35, v58

    move-object/from16 v2, v86

    move-object/from16 v8, v87

    move-object/from16 v4, v88

    move-wide/from16 v57, v9

    move-object/from16 v10, v85

    goto/16 :goto_9

    .line 100
    :cond_1f
    new-instance v0, Li0/q;

    .line 101
    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    .line 102
    throw v0

    :cond_20
    const-wide/16 v91, 0x1

    .line 103
    const-string v0, "#EXT-X-KEY"

    invoke-virtual {v10, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_27

    .line 104
    sget-object v0, Li0/r;->U:Ljava/util/regex/Pattern;

    invoke-static {v10, v0, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    .line 105
    sget-object v1, Li0/r;->V:Ljava/util/regex/Pattern;

    .line 106
    const-string v2, "identity"

    invoke-static {v10, v1, v2, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1

    .line 107
    const-string v8, "NONE"

    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_21

    .line 108
    invoke-virtual {v11}, Ljava/util/TreeMap;->clear()V

    const/16 v34, 0x0

    :goto_f
    const/16 v37, 0x0

    :goto_10
    const/16 v60, 0x0

    goto :goto_14

    .line 109
    :cond_21
    sget-object v8, Li0/r;->Y:Ljava/util/regex/Pattern;

    const/4 v9, 0x0

    .line 110
    invoke-static {v10, v8, v9, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v8

    .line 111
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_23

    .line 112
    const-string v1, "AES-128"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_22

    .line 113
    invoke-static {v10, v4, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v60, v0

    move-object/from16 v34, v8

    goto :goto_14

    :cond_22
    move-object/from16 v34, v8

    goto :goto_10

    :cond_23
    if-nez v12, :cond_26

    .line 114
    const-string v2, "SAMPLE-AES-CENC"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_25

    const-string v2, "SAMPLE-AES-CTR"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_24

    goto :goto_12

    :cond_24
    const-string v0, "cbcs"

    :goto_11
    move-object v12, v0

    goto :goto_13

    :cond_25
    :goto_12
    const-string v0, "cenc"

    goto :goto_11

    .line 115
    :cond_26
    :goto_13
    invoke-static {v10, v1, v3}, Li0/r;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)LU/k;

    move-result-object v0

    if-eqz v0, :cond_22

    .line 116
    invoke-virtual {v11, v1, v0}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v34, v8

    goto :goto_f

    :goto_14
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v10, v85

    move-object/from16 v2, v86

    move-object/from16 v8, v87

    move-object/from16 v4, v88

    goto/16 :goto_9

    .line 117
    :cond_27
    const-string v0, "#EXT-X-BYTERANGE"

    invoke-virtual {v10, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_29

    .line 118
    sget-object v0, Li0/r;->Q:Ljava/util/regex/Pattern;

    invoke-static {v10, v0, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    .line 119
    sget-object v1, LX/G;->a:Ljava/lang/String;

    const/4 v4, -0x1

    .line 120
    invoke-virtual {v0, v8, v4}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v0

    .line 121
    aget-object v1, v0, v69

    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v38

    .line 122
    array-length v1, v0

    const/4 v9, 0x1

    if-le v1, v9, :cond_28

    .line 123
    aget-object v0, v0, v9

    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    move-wide/from16 v24, v0

    :cond_28
    :goto_15
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    goto/16 :goto_8

    :cond_29
    const/4 v9, 0x1

    .line 124
    const-string v0, "#EXT-X-DISCONTINUITY-SEQUENCE"

    invoke-virtual {v10, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    const/16 v1, 0x3a

    if-eqz v0, :cond_2a

    .line 125
    invoke-virtual {v10, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    add-int/2addr v0, v9

    invoke-virtual {v10, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v50

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v10, v85

    move-object/from16 v2, v86

    move-object/from16 v8, v87

    move-object/from16 v4, v88

    move-object/from16 v34, v89

    move-object/from16 v9, v90

    const/16 v49, 0x1

    goto/16 :goto_0

    .line 126
    :cond_2a
    const-string v0, "#EXT-X-DISCONTINUITY"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2b

    add-int/lit8 v56, v56, 0x1

    goto :goto_15

    .line 127
    :cond_2b
    const-string v0, "#EXT-X-PROGRAM-DATE-TIME"

    invoke-virtual {v10, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2c

    cmp-long v0, v42, v79

    if-nez v0, :cond_15

    .line 128
    invoke-virtual {v10, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    const/16 v83, 0x1

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {v10, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LX/G;->P(Ljava/lang/String;)J

    move-result-wide v0

    invoke-static {v0, v1}, LX/G;->M(J)J

    move-result-wide v0

    sub-long v42, v0, v35

    goto :goto_15

    .line 129
    :cond_2c
    const-string v0, "#EXT-X-GAP"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2d

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v10, v85

    move-object/from16 v2, v86

    move-object/from16 v8, v87

    move-object/from16 v4, v88

    move-object/from16 v34, v89

    move-object/from16 v9, v90

    const/16 v71, 0x1

    goto/16 :goto_0

    .line 130
    :cond_2d
    const-string v0, "#EXT-X-INDEPENDENT-SEGMENTS"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2e

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v10, v85

    move-object/from16 v2, v86

    move-object/from16 v8, v87

    move-object/from16 v4, v88

    move-object/from16 v34, v89

    move-object/from16 v9, v90

    const/16 v23, 0x1

    goto/16 :goto_0

    .line 131
    :cond_2e
    const-string v0, "#EXT-X-ENDLIST"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v10, v85

    move-object/from16 v2, v86

    move-object/from16 v8, v87

    move-object/from16 v4, v88

    move-object/from16 v34, v89

    move-object/from16 v9, v90

    const/16 v48, 0x1

    goto/16 :goto_0

    .line 132
    :cond_2f
    const-string v0, "#EXT-X-RENDITION-REPORT"

    invoke-virtual {v10, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_31

    .line 133
    sget-object v0, Li0/r;->N:Ljava/util/regex/Pattern;

    invoke-static {v10, v0}, Li0/r;->h(Ljava/lang/String;Ljava/util/regex/Pattern;)J

    move-result-wide v0

    .line 134
    sget-object v2, Li0/r;->O:Ljava/util/regex/Pattern;

    .line 135
    invoke-virtual {v2, v10}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2

    .line 136
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    move-result v8

    if-eqz v8, :cond_30

    const/4 v8, 0x1

    .line 137
    invoke-virtual {v2, v8}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v2

    .line 138
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    goto :goto_16

    :cond_30
    const/4 v2, -0x1

    .line 140
    :goto_16
    invoke-static {v10, v4, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v9, p3

    .line 141
    invoke-static {v9, v4}, LX/a;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    .line 142
    new-instance v8, Li0/h;

    invoke-direct {v8, v2, v0, v1, v4}, Li0/h;-><init>(IJLandroid/net/Uri;)V

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_a

    :cond_31
    move-object/from16 v9, p3

    .line 143
    const-string v0, "#EXT-X-PRELOAD-HINT"

    invoke-virtual {v10, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3b

    if-eqz v86, :cond_32

    goto/16 :goto_a

    .line 144
    :cond_32
    sget-object v0, Li0/r;->a0:Ljava/util/regex/Pattern;

    invoke-static {v10, v0, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    .line 145
    const-string v1, "PART"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_33

    goto/16 :goto_a

    .line 146
    :cond_33
    invoke-static {v10, v4, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v52

    .line 147
    sget-object v0, Li0/r;->S:Ljava/util/regex/Pattern;

    .line 148
    invoke-static {v10, v0}, Li0/r;->h(Ljava/lang/String;Ljava/util/regex/Pattern;)J

    move-result-wide v0

    .line 149
    sget-object v2, Li0/r;->T:Ljava/util/regex/Pattern;

    .line 150
    invoke-static {v10, v2}, Li0/r;->h(Ljava/lang/String;Ljava/util/regex/Pattern;)J

    move-result-wide v64

    if-nez v60, :cond_34

    const/16 v61, 0x0

    goto :goto_17

    :cond_34
    if-eqz v89, :cond_35

    move-object/from16 v61, v89

    goto :goto_17

    .line 151
    :cond_35
    invoke-static/range {v40 .. v41}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v34

    move-object/from16 v61, v34

    :goto_17
    if-nez v37, :cond_37

    .line 152
    invoke-virtual {v11}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_37

    .line 153
    invoke-virtual {v11}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    move-result-object v2

    move/from16 v4, v69

    new-array v8, v4, [LU/k;

    invoke-interface {v2, v8}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [LU/k;

    .line 154
    new-instance v4, LU/l;

    const/4 v8, 0x1

    .line 155
    invoke-direct {v4, v12, v8, v2}, LU/l;-><init>(Ljava/lang/String;Z[LU/k;)V

    if-nez v26, :cond_36

    .line 156
    invoke-static {v12, v2}, Li0/r;->b(Ljava/lang/String;[LU/k;)LU/l;

    move-result-object v2

    move-object/from16 v26, v2

    :cond_36
    move-object/from16 v59, v4

    goto :goto_18

    :cond_37
    move-object/from16 v59, v37

    :goto_18
    cmp-long v2, v0, v81

    if-eqz v2, :cond_39

    cmp-long v4, v64, v81

    if-eqz v4, :cond_38

    goto :goto_19

    :cond_38
    move-object/from16 v2, v86

    goto :goto_1b

    .line 157
    :cond_39
    :goto_19
    new-instance v51, Li0/g;

    if-eqz v2, :cond_3a

    move-wide/from16 v62, v0

    goto :goto_1a

    :cond_3a
    move-wide/from16 v62, v79

    :goto_1a
    const/16 v67, 0x0

    const/16 v68, 0x1

    const-wide/16 v54, 0x0

    const/16 v66, 0x0

    .line 158
    invoke-direct/range {v51 .. v68}, Li0/g;-><init>(Ljava/lang/String;Li0/i;JIJLU/l;Ljava/lang/String;Ljava/lang/String;JJZZZ)V

    move-object/from16 v2, v51

    :goto_1b
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v37, v59

    move-object/from16 v10, v85

    move-object/from16 v8, v87

    move-object/from16 v4, v88

    move-object/from16 v34, v89

    move-object/from16 v9, v90

    const/16 v69, 0x0

    goto/16 :goto_0

    .line 159
    :cond_3b
    const-string v0, "#EXT-X-PART"

    invoke-virtual {v10, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_45

    if-nez v60, :cond_3c

    const/16 v61, 0x0

    goto :goto_1c

    :cond_3c
    if-eqz v89, :cond_3d

    move-object/from16 v61, v89

    goto :goto_1c

    .line 160
    :cond_3d
    invoke-static/range {v40 .. v41}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v34

    move-object/from16 v61, v34

    .line 161
    :goto_1c
    invoke-static {v10, v4, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v52

    .line 162
    sget-object v0, Li0/r;->z:Ljava/util/regex/Pattern;

    .line 163
    sget-object v1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static {v10, v0, v1}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    mul-double v0, v0, v29

    double-to-long v0, v0

    .line 164
    sget-object v4, Li0/r;->j0:Ljava/util/regex/Pattern;

    .line 165
    invoke-static {v10, v4}, Li0/r;->f(Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v4

    if-eqz v23, :cond_3e

    .line 166
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_3e

    const/4 v13, 0x1

    goto :goto_1d

    :cond_3e
    const/4 v13, 0x0

    :goto_1d
    or-int v67, v4, v13

    .line 167
    sget-object v4, Li0/r;->k0:Ljava/util/regex/Pattern;

    invoke-static {v10, v4}, Li0/r;->f(Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v66

    const/4 v4, 0x0

    .line 168
    invoke-static {v10, v2, v4, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_40

    .line 169
    sget-object v4, LX/G;->a:Ljava/lang/String;

    const/4 v4, -0x1

    .line 170
    invoke-virtual {v2, v8, v4}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v2

    const/16 v69, 0x0

    .line 171
    aget-object v4, v2, v69

    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v13

    .line 172
    array-length v4, v2

    const/4 v8, 0x1

    if-le v4, v8, :cond_3f

    .line 173
    aget-object v2, v2, v8

    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v75

    :cond_3f
    move-wide/from16 v64, v13

    goto :goto_1e

    :cond_40
    move-wide/from16 v64, v81

    :goto_1e
    cmp-long v2, v64, v81

    if-nez v2, :cond_41

    move-wide/from16 v62, v79

    goto :goto_1f

    :cond_41
    move-wide/from16 v62, v75

    :goto_1f
    if-nez v37, :cond_43

    .line 174
    invoke-virtual {v11}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_43

    .line 175
    invoke-virtual {v11}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    move-result-object v4

    const/4 v8, 0x0

    new-array v10, v8, [LU/k;

    invoke-interface {v4, v10}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [LU/k;

    .line 176
    new-instance v8, LU/l;

    const/4 v10, 0x1

    .line 177
    invoke-direct {v8, v12, v10, v4}, LU/l;-><init>(Ljava/lang/String;Z[LU/k;)V

    if-nez v26, :cond_42

    .line 178
    invoke-static {v12, v4}, Li0/r;->b(Ljava/lang/String;[LU/k;)LU/l;

    move-result-object v4

    move-object/from16 v26, v4

    :cond_42
    move-object/from16 v59, v8

    goto :goto_20

    :cond_43
    move-object/from16 v59, v37

    .line 179
    :goto_20
    new-instance v51, Li0/g;

    const/16 v68, 0x0

    move-wide/from16 v54, v0

    invoke-direct/range {v51 .. v68}, Li0/g;-><init>(Ljava/lang/String;Li0/i;JIJLU/l;Ljava/lang/String;Ljava/lang/String;JJZZZ)V

    move-object/from16 v1, v51

    move-object/from16 v14, v53

    move/from16 v0, v56

    invoke-interface {v6, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-long v57, v57, v54

    if-eqz v2, :cond_44

    add-long v62, v62, v64

    :cond_44
    move-wide/from16 v75, v62

    move-object/from16 v1, p1

    move/from16 v56, v0

    move-object/from16 v53, v14

    move-object/from16 v37, v59

    move-object/from16 v10, v85

    move-object/from16 v2, v86

    move-object/from16 v8, v87

    move-object/from16 v4, v88

    move-object/from16 v34, v89

    move-object/from16 v9, v90

    const/16 v69, 0x0

    move-object/from16 v0, p0

    goto/16 :goto_0

    :cond_45
    move-object/from16 v14, v53

    move/from16 v0, v56

    .line 180
    const-string v1, "#EXT-X-DATERANGE"

    invoke-virtual {v10, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_a8

    sget-object v1, Li0/r;->p0:Ljava/util/regex/Pattern;

    .line 181
    invoke-static {v10, v1, v15, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "com.apple.hls.interstitial"

    .line 182
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a8

    .line 183
    sget-object v1, Li0/r;->o0:Ljava/util/regex/Pattern;

    invoke-static {v10, v1, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1

    .line 184
    sget-object v2, Li0/r;->v0:Ljava/util/regex/Pattern;

    const/4 v4, 0x0

    .line 185
    invoke-static {v10, v2, v4, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_46

    .line 186
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v84

    move-object/from16 v2, v84

    goto :goto_21

    :cond_46
    move-object v2, v4

    .line 187
    :goto_21
    sget-object v8, Li0/r;->w0:Ljava/util/regex/Pattern;

    .line 188
    invoke-static {v10, v8, v4, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_47

    .line 189
    invoke-static {v8}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v84

    move-object/from16 v8, v84

    goto :goto_22

    :cond_47
    move-object v8, v4

    .line 190
    :goto_22
    sget-object v13, Li0/r;->q0:Ljava/util/regex/Pattern;

    .line 191
    invoke-static {v10, v13, v4, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_48

    .line 192
    invoke-static {v13}, LX/G;->P(Ljava/lang/String;)J

    move-result-wide v33

    invoke-static/range {v33 .. v34}, LX/G;->M(J)J

    move-result-wide v33

    move-wide/from16 v55, v33

    goto :goto_23

    :cond_48
    move-wide/from16 v55, v77

    .line 193
    :goto_23
    sget-object v13, Li0/r;->s0:Ljava/util/regex/Pattern;

    .line 194
    invoke-static {v10, v13, v4, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_49

    .line 195
    invoke-static {v13}, LX/G;->P(Ljava/lang/String;)J

    move-result-wide v33

    invoke-static/range {v33 .. v34}, LX/G;->M(J)J

    move-result-wide v33

    move-wide/from16 v65, v33

    goto :goto_24

    :cond_49
    move-wide/from16 v65, v77

    .line 196
    :goto_24
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    move/from16 v33, v0

    .line 197
    sget-object v0, Li0/r;->r0:Ljava/util/regex/Pattern;

    .line 198
    invoke-static {v10, v0, v4, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    .line 199
    const-string v4, ","

    if-eqz v0, :cond_4d

    .line 200
    sget-object v34, LX/G;->a:Ljava/lang/String;

    move-object/from16 v59, v6

    const/4 v6, -0x1

    .line 201
    invoke-virtual {v0, v4, v6}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v0

    .line 202
    array-length v6, v0

    move-object/from16 v34, v0

    const/4 v0, 0x0

    :goto_25
    if-ge v0, v6, :cond_4e

    aget-object v51, v34, v0

    move/from16 v52, v0

    .line 203
    invoke-virtual/range {v51 .. v51}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 204
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v51

    sparse-switch v51, :sswitch_data_0

    move/from16 v51, v6

    :goto_26
    const/4 v6, -0x1

    goto :goto_28

    :sswitch_0
    move/from16 v51, v6

    const-string v6, "POST"

    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4a

    goto :goto_27

    :cond_4a
    move/from16 v6, v28

    goto :goto_28

    :sswitch_1
    move/from16 v51, v6

    const-string v6, "ONCE"

    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4b

    goto :goto_27

    :cond_4b
    const/4 v6, 0x1

    goto :goto_28

    :sswitch_2
    move/from16 v51, v6

    const-string v6, "PRE"

    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4c

    :goto_27
    goto :goto_26

    :cond_4c
    const/4 v6, 0x0

    :goto_28
    packed-switch v6, :pswitch_data_0

    goto :goto_29

    .line 205
    :pswitch_0
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_29
    add-int/lit8 v0, v52, 0x1

    move/from16 v6, v51

    goto :goto_25

    :cond_4d
    move-object/from16 v59, v6

    .line 206
    :cond_4e
    sget-object v0, Li0/r;->A:Ljava/util/regex/Pattern;

    move-object/from16 v67, v14

    move-object v6, v15

    const-wide/high16 v14, -0x4010000000000000L    # -1.0

    invoke-static {v10, v0, v14, v15}, Li0/r;->g(Ljava/lang/String;Ljava/util/regex/Pattern;D)D

    move-result-wide v51

    const-wide/16 v53, 0x0

    cmpl-double v0, v51, v53

    if-ltz v0, :cond_4f

    mul-double v14, v51, v29

    double-to-long v14, v14

    move-wide/from16 v95, v14

    goto :goto_2a

    :cond_4f
    move-wide/from16 v95, v77

    .line 207
    :goto_2a
    sget-object v0, Li0/r;->t0:Ljava/util/regex/Pattern;

    const-wide/high16 v14, -0x4010000000000000L    # -1.0

    invoke-static {v10, v0, v14, v15}, Li0/r;->g(Ljava/lang/String;Ljava/util/regex/Pattern;D)D

    move-result-wide v51

    cmpl-double v0, v51, v53

    if-ltz v0, :cond_50

    mul-double v14, v51, v29

    double-to-long v14, v14

    move-wide/from16 v101, v14

    goto :goto_2b

    :cond_50
    move-wide/from16 v101, v77

    .line 208
    :goto_2b
    sget-object v0, Li0/r;->u0:Ljava/util/regex/Pattern;

    invoke-static {v10, v0}, Li0/r;->f(Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v0

    .line 209
    sget-object v14, Li0/r;->x0:Ljava/util/regex/Pattern;

    move-object/from16 v68, v6

    move-object v15, v7

    const-wide/16 v6, 0x1

    .line 210
    invoke-static {v10, v14, v6, v7}, Li0/r;->g(Ljava/lang/String;Ljava/util/regex/Pattern;D)D

    move-result-wide v51

    cmpl-double v6, v51, v6

    if-eqz v6, :cond_51

    mul-double v6, v51, v29

    double-to-long v6, v6

    move-wide/from16 v107, v6

    goto :goto_2c

    :cond_51
    move-wide/from16 v107, v77

    .line 211
    :goto_2c
    sget-object v6, Li0/r;->y0:Ljava/util/regex/Pattern;

    move-object v7, v15

    const-wide/high16 v14, -0x4010000000000000L    # -1.0

    invoke-static {v10, v6, v14, v15}, Li0/r;->g(Ljava/lang/String;Ljava/util/regex/Pattern;D)D

    move-result-wide v51

    cmpl-double v6, v51, v53

    if-ltz v6, :cond_52

    mul-double v14, v51, v29

    double-to-long v14, v14

    move-wide/from16 v113, v14

    goto :goto_2d

    :cond_52
    move-wide/from16 v113, v77

    .line 212
    :goto_2d
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 213
    sget-object v14, Li0/r;->z0:Ljava/util/regex/Pattern;

    const/4 v15, 0x0

    .line 214
    invoke-static {v10, v14, v15, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v14

    if-eqz v14, :cond_55

    .line 215
    sget-object v15, LX/G;->a:Ljava/lang/String;

    const/4 v15, -0x1

    .line 216
    invoke-virtual {v14, v4, v15}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v14

    .line 217
    array-length v15, v14

    move/from16 v34, v0

    const/4 v0, 0x0

    :goto_2e
    if-ge v0, v15, :cond_54

    aget-object v51, v14, v0

    move/from16 v52, v0

    .line 218
    invoke-virtual/range {v51 .. v51}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 219
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v115, v7

    const-string v7, "IN"

    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_53

    const-string v7, "OUT"

    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_53

    goto :goto_2f

    .line 220
    :cond_53
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_2f
    add-int/lit8 v0, v52, 0x1

    move-object/from16 v7, v115

    goto :goto_2e

    :cond_54
    :goto_30
    move-object/from16 v115, v7

    goto :goto_31

    :cond_55
    move/from16 v34, v0

    goto :goto_30

    .line 221
    :goto_31
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 222
    sget-object v7, Li0/r;->A0:Ljava/util/regex/Pattern;

    const/4 v15, 0x0

    .line 223
    invoke-static {v10, v7, v15, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_57

    .line 224
    sget-object v14, LX/G;->a:Ljava/lang/String;

    const/4 v15, -0x1

    .line 225
    invoke-virtual {v7, v4, v15}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v4

    .line 226
    array-length v7, v4

    const/4 v14, 0x0

    :goto_32
    if-ge v14, v7, :cond_57

    aget-object v15, v4, v14

    .line 227
    invoke-virtual {v15}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v15

    .line 228
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v51, v4

    const-string v4, "JUMP"

    invoke-virtual {v15, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_56

    const-string v4, "SKIP"

    invoke-virtual {v15, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_56

    goto :goto_33

    .line 229
    :cond_56
    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_33
    add-int/lit8 v14, v14, 0x1

    move-object/from16 v4, v51

    goto :goto_32

    .line 230
    :cond_57
    sget-object v4, Li0/r;->B0:Ljava/util/regex/Pattern;

    const/4 v15, 0x0

    .line 231
    invoke-static {v10, v4, v15, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_58

    .line 232
    const-string v7, "NO"

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    const/16 v83, 0x1

    xor-int/lit8 v4, v4, 0x1

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v84

    move-object/from16 v4, v84

    goto :goto_34

    :cond_58
    move-object v4, v15

    .line 233
    :goto_34
    sget-object v7, Li0/r;->C0:Ljava/util/regex/Pattern;

    .line 234
    invoke-static {v10, v7, v15, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_5a

    .line 235
    const-string v14, "RANGE"

    invoke-virtual {v7, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_59

    goto :goto_35

    :cond_59
    move-object/from16 v14, v32

    .line 236
    invoke-virtual {v7, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5a

    goto :goto_35

    :cond_5a
    const/4 v14, 0x0

    .line 237
    :goto_35
    sget-object v7, Li0/r;->D0:Ljava/util/regex/Pattern;

    const/4 v15, 0x0

    .line 238
    invoke-static {v10, v7, v15, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_5c

    .line 239
    const-string v15, "PRIMARY"

    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v32

    if-eqz v32, :cond_5b

    goto :goto_36

    :cond_5b
    move-object/from16 v15, v31

    .line 240
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5c

    goto :goto_36

    :cond_5c
    const/4 v15, 0x0

    .line 241
    :goto_36
    sget-object v7, Li0/r;->E0:Ljava/util/regex/Pattern;

    move-object/from16 v116, v11

    move-object/from16 v117, v12

    const-wide/high16 v11, -0x4010000000000000L    # -1.0

    .line 242
    invoke-static {v10, v7, v11, v12}, Li0/r;->g(Ljava/lang/String;Ljava/util/regex/Pattern;D)D

    move-result-wide v31

    cmpl-double v7, v31, v53

    if-ltz v7, :cond_5d

    mul-double v11, v31, v29

    double-to-long v11, v11

    move-wide/from16 v122, v11

    goto :goto_37

    :cond_5d
    move-wide/from16 v122, v77

    .line 243
    :goto_37
    sget-object v7, Li0/r;->F0:Ljava/util/regex/Pattern;

    const-wide/high16 v11, -0x4010000000000000L    # -1.0

    .line 244
    invoke-static {v10, v7, v11, v12}, Li0/r;->g(Ljava/lang/String;Ljava/util/regex/Pattern;D)D

    move-result-wide v11

    cmpl-double v7, v11, v53

    if-ltz v7, :cond_5e

    mul-double v11, v11, v29

    double-to-long v11, v11

    move-wide/from16 v128, v11

    goto :goto_38

    :cond_5e
    move-wide/from16 v128, v77

    .line 245
    :goto_38
    sget-object v7, Li0/r;->G0:Ljava/util/regex/Pattern;

    const/4 v11, 0x0

    .line 246
    invoke-static {v10, v7, v11, v3}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v7

    .line 247
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    const/16 v11, 0x11

    .line 248
    invoke-virtual {v10, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v10

    .line 249
    sget-object v11, Li0/r;->I0:Ljava/util/regex/Pattern;

    invoke-virtual {v11, v10}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v11

    .line 250
    :goto_39
    invoke-virtual {v11}, Ljava/util/regex/Matcher;->find()Z

    move-result v29

    if-eqz v29, :cond_6f

    .line 251
    invoke-virtual {v11}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    move-result-object v9

    .line 252
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    move-result v29

    sparse-switch v29, :sswitch_data_1

    move-object/from16 v29, v11

    :goto_3a
    const/4 v11, -0x1

    goto/16 :goto_3c

    :sswitch_3
    move-object/from16 v29, v11

    const-string v11, "X-SKIP-CONTROL-LABEL-ID="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_5f

    goto/16 :goto_3b

    :cond_5f
    const/16 v11, 0xb

    goto/16 :goto_3c

    :sswitch_4
    move-object/from16 v29, v11

    const-string v11, "X-ASSET-URI="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_60

    goto/16 :goto_3b

    :cond_60
    const/16 v11, 0xa

    goto/16 :goto_3c

    :sswitch_5
    move-object/from16 v29, v11

    const-string v11, "X-RESUME-OFFSET="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_61

    goto/16 :goto_3b

    :cond_61
    const/16 v11, 0x9

    goto/16 :goto_3c

    :sswitch_6
    move-object/from16 v29, v11

    const-string v11, "X-RESTRICT="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_62

    goto/16 :goto_3b

    :cond_62
    const/16 v11, 0x8

    goto/16 :goto_3c

    :sswitch_7
    move-object/from16 v29, v11

    const-string v11, "X-SKIP-CONTROL-OFFSET="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_63

    goto/16 :goto_3b

    :cond_63
    const/4 v11, 0x7

    goto/16 :goto_3c

    :sswitch_8
    move-object/from16 v29, v11

    const-string v11, "X-SKIP-CONTROL-DURATION="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_64

    goto :goto_3b

    :cond_64
    const/4 v11, 0x6

    goto :goto_3c

    :sswitch_9
    move-object/from16 v29, v11

    const-string v11, "X-TIMELINE-OCCUPIES="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_65

    goto :goto_3b

    :cond_65
    const/4 v11, 0x5

    goto :goto_3c

    :sswitch_a
    move-object/from16 v29, v11

    const-string v11, "X-ASSET-LIST="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_66

    goto :goto_3b

    :cond_66
    const/4 v11, 0x4

    goto :goto_3c

    :sswitch_b
    move-object/from16 v29, v11

    const-string v11, "X-TIMELINE-STYLE="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_67

    goto :goto_3b

    :cond_67
    const/4 v11, 0x3

    goto :goto_3c

    :sswitch_c
    move-object/from16 v29, v11

    const-string v11, "X-PLAYOUT-LIMIT="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_68

    goto :goto_3b

    :cond_68
    move/from16 v11, v28

    goto :goto_3c

    :sswitch_d
    move-object/from16 v29, v11

    const-string v11, "X-CONTENT-MAY-VARY="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_69

    goto :goto_3b

    :cond_69
    const/4 v11, 0x1

    goto :goto_3c

    :sswitch_e
    move-object/from16 v29, v11

    const-string v11, "X-SNAP="

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_6a

    :goto_3b
    goto/16 :goto_3a

    :cond_6a
    const/4 v11, 0x0

    :goto_3c
    packed-switch v11, :pswitch_data_1

    .line 253
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v11

    const/16 v83, 0x1

    add-int/lit8 v11, v11, -0x1

    move-object/from16 v130, v5

    const/4 v5, 0x0

    invoke-virtual {v9, v5, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v9

    .line 254
    const-string v5, "="

    .line 255
    invoke-static {v9, v5}, Lq/a;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 256
    invoke-virtual {v10, v5}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v11

    .line 257
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    add-int/2addr v5, v11

    .line 258
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v11

    move-object/from16 v30, v7

    add-int/lit8 v7, v5, 0x1

    if-ne v11, v7, :cond_6b

    const/4 v7, 0x1

    goto :goto_3d

    :cond_6b
    move/from16 v7, v28

    :goto_3d
    add-int/2addr v7, v5

    .line 259
    invoke-virtual {v10, v5, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v5

    .line 260
    const-string v7, "\""

    invoke-virtual {v5, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_6c

    .line 261
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "=\"((?:.|\u000c)+?)\""

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v5

    .line 262
    invoke-static {v10, v5, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v5

    .line 263
    new-instance v7, Li0/d;

    const/4 v11, 0x0

    invoke-direct {v7, v9, v11, v5}, Li0/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    move-object v11, v14

    move-object/from16 v31, v15

    goto :goto_3f

    .line 264
    :cond_6c
    const-string v7, "0x"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_6d

    const-string v7, "0X"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6e

    :cond_6d
    move-object v11, v14

    move-object/from16 v31, v15

    goto :goto_3e

    .line 265
    :cond_6e
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "=([\\d\\.]+)\\b"

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v5

    .line 266
    new-instance v7, Li0/d;

    .line 267
    sget-object v11, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static {v10, v5, v11}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v5

    move-object v11, v14

    move-object/from16 v31, v15

    invoke-static {v5}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v14

    .line 268
    invoke-direct {v7, v9, v14, v15}, Li0/d;-><init>(Ljava/lang/String;D)V

    goto :goto_3f

    .line 269
    :goto_3e
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "=(0[xX][A-F0-9]+)"

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v5

    .line 270
    invoke-static {v10, v5, v3}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v5

    .line 271
    new-instance v7, Li0/d;

    const/4 v14, 0x1

    invoke-direct {v7, v9, v14, v5}, Li0/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 272
    :goto_3f
    invoke-virtual {v12, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_40

    :pswitch_1
    move-object/from16 v130, v5

    move-object/from16 v30, v7

    move-object v11, v14

    move-object/from16 v31, v15

    :goto_40
    move-object/from16 v9, p3

    move-object v14, v11

    move-object/from16 v11, v29

    move-object/from16 v7, v30

    move-object/from16 v15, v31

    move-object/from16 v5, v130

    goto/16 :goto_39

    :cond_6f
    move-object/from16 v130, v5

    move-object/from16 v30, v7

    move-object v11, v14

    move-object/from16 v31, v15

    move-object/from16 v5, v90

    .line 273
    invoke-virtual {v5, v1}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_70

    .line 274
    invoke-virtual {v5, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Li0/e;

    goto :goto_41

    .line 275
    :cond_70
    new-instance v7, Li0/e;

    invoke-direct {v7, v1}, Li0/e;-><init>(Ljava/lang/String;)V

    :goto_41
    if-nez v2, :cond_71

    .line 276
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_42

    .line 277
    :cond_71
    iget-object v9, v7, Li0/e;->c:Landroid/net/Uri;

    if-eqz v9, :cond_72

    .line 278
    invoke-virtual {v9, v2}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v9

    const-string v10, "Can\'t change assetUri from %s to %s"

    iget-object v14, v7, Li0/e;->c:Landroid/net/Uri;

    .line 279
    invoke-static {v9, v10, v14, v2}, La/a;->n(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 280
    :cond_72
    iput-object v2, v7, Li0/e;->c:Landroid/net/Uri;

    :goto_42
    if-nez v8, :cond_73

    goto :goto_43

    .line 281
    :cond_73
    iget-object v2, v7, Li0/e;->d:Landroid/net/Uri;

    if-eqz v2, :cond_74

    .line 282
    invoke-virtual {v2, v8}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v2

    const-string v9, "Can\'t change assetListUri from %s to %s"

    iget-object v10, v7, Li0/e;->d:Landroid/net/Uri;

    .line 283
    invoke-static {v2, v9, v10, v8}, La/a;->n(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 284
    :cond_74
    iput-object v8, v7, Li0/e;->d:Landroid/net/Uri;

    :goto_43
    cmp-long v2, v55, v77

    if-nez v2, :cond_75

    goto :goto_45

    .line 285
    :cond_75
    iget-wide v8, v7, Li0/e;->e:J

    cmp-long v2, v8, v77

    if-eqz v2, :cond_77

    cmp-long v2, v8, v55

    if-nez v2, :cond_76

    const/16 v51, 0x1

    goto :goto_44

    :cond_76
    const/16 v51, 0x0

    .line 286
    :goto_44
    const-string v52, "Can\'t change startDateUnixUs from %s to %s"

    move-wide/from16 v53, v8

    invoke-static/range {v51 .. v56}, La/a;->l(ZLjava/lang/String;JJ)V

    :cond_77
    move-wide/from16 v8, v55

    .line 287
    iput-wide v8, v7, Li0/e;->e:J

    :goto_45
    cmp-long v2, v65, v77

    if-nez v2, :cond_78

    goto :goto_47

    .line 288
    :cond_78
    iget-wide v8, v7, Li0/e;->f:J

    cmp-long v2, v8, v77

    if-eqz v2, :cond_7a

    cmp-long v2, v8, v65

    if-nez v2, :cond_79

    const/16 v61, 0x1

    goto :goto_46

    :cond_79
    const/16 v61, 0x0

    .line 289
    :goto_46
    const-string v62, "Can\'t change endDateUnixUs from %s to %s"

    move-wide/from16 v63, v8

    invoke-static/range {v61 .. v66}, La/a;->l(ZLjava/lang/String;JJ)V

    :cond_7a
    move-wide/from16 v8, v65

    .line 290
    iput-wide v8, v7, Li0/e;->f:J

    :goto_47
    cmp-long v2, v95, v77

    if-nez v2, :cond_7b

    goto :goto_49

    .line 291
    :cond_7b
    iget-wide v8, v7, Li0/e;->g:J

    cmp-long v2, v8, v77

    if-eqz v2, :cond_7d

    cmp-long v2, v8, v95

    if-nez v2, :cond_7c

    const/16 v91, 0x1

    goto :goto_48

    :cond_7c
    const/16 v91, 0x0

    .line 292
    :goto_48
    const-string v92, "Can\'t change durationUs from %s to %s"

    move-wide/from16 v93, v8

    invoke-static/range {v91 .. v96}, La/a;->l(ZLjava/lang/String;JJ)V

    :cond_7d
    move-wide/from16 v14, v95

    .line 293
    iput-wide v14, v7, Li0/e;->g:J

    :goto_49
    cmp-long v2, v101, v77

    if-nez v2, :cond_7e

    goto :goto_4b

    .line 294
    :cond_7e
    iget-wide v8, v7, Li0/e;->h:J

    cmp-long v2, v8, v77

    if-eqz v2, :cond_80

    cmp-long v2, v8, v101

    if-nez v2, :cond_7f

    const/16 v97, 0x1

    goto :goto_4a

    :cond_7f
    const/16 v97, 0x0

    .line 295
    :goto_4a
    const-string v98, "Can\'t change plannedDurationUs from %s to %s"

    move-wide/from16 v99, v8

    invoke-static/range {v97 .. v102}, La/a;->l(ZLjava/lang/String;JJ)V

    :cond_80
    move-wide/from16 v14, v101

    .line 296
    iput-wide v14, v7, Li0/e;->h:J

    .line 297
    :goto_4b
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    const-string v8, " to "

    const-string v9, ", "

    if-eqz v2, :cond_81

    move-object/from16 v28, v11

    goto/16 :goto_4f

    .line 298
    :cond_81
    iget-object v2, v7, Li0/e;->i:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_85

    .line 299
    iget-object v2, v7, Li0/e;->i:Ljava/util/ArrayList;

    .line 300
    invoke-virtual {v2, v13}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    move-result v2

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v14, "Can\'t change cue from "

    invoke-direct {v10, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v14, v7, Li0/e;->i:Ljava/util/ArrayList;

    .line 301
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v14

    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v27

    if-eqz v27, :cond_82

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v27

    move-object/from16 v28, v11

    move-object/from16 v11, v27

    check-cast v11, Ljava/lang/CharSequence;

    :goto_4c
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_83

    invoke-virtual {v15, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/CharSequence;

    goto :goto_4c

    :cond_82
    move-object/from16 v28, v11

    :cond_83
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 302
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v14

    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_84

    :goto_4d
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/CharSequence;

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_84

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    goto :goto_4d

    :cond_84
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 304
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    .line 305
    invoke-static {v10, v2}, La/a;->h(Ljava/lang/String;Z)V

    goto :goto_4e

    :cond_85
    move-object/from16 v28, v11

    .line 306
    :goto_4e
    iput-object v13, v7, Li0/e;->i:Ljava/util/ArrayList;

    :goto_4f
    if-nez v34, :cond_86

    goto :goto_50

    :cond_86
    const/4 v14, 0x1

    .line 307
    iput-boolean v14, v7, Li0/e;->j:Z

    :goto_50
    cmp-long v2, v107, v77

    if-nez v2, :cond_87

    goto :goto_52

    .line 308
    :cond_87
    iget-wide v10, v7, Li0/e;->k:J

    cmp-long v2, v10, v77

    if-eqz v2, :cond_89

    cmp-long v2, v10, v107

    if-nez v2, :cond_88

    const/16 v103, 0x1

    goto :goto_51

    :cond_88
    const/16 v103, 0x0

    .line 309
    :goto_51
    const-string v104, "Can\'t change resumeOffsetUs from %s to %s"

    move-wide/from16 v105, v10

    invoke-static/range {v103 .. v108}, La/a;->l(ZLjava/lang/String;JJ)V

    :cond_89
    move-wide/from16 v10, v107

    .line 310
    iput-wide v10, v7, Li0/e;->k:J

    :goto_52
    cmp-long v2, v113, v77

    if-nez v2, :cond_8a

    goto :goto_54

    .line 311
    :cond_8a
    iget-wide v10, v7, Li0/e;->l:J

    cmp-long v2, v10, v77

    if-eqz v2, :cond_8c

    cmp-long v2, v10, v113

    if-nez v2, :cond_8b

    const/16 v109, 0x1

    goto :goto_53

    :cond_8b
    const/16 v109, 0x0

    .line 312
    :goto_53
    const-string v110, "Can\'t change playoutLimitUs from %s to %s"

    move-wide/from16 v111, v10

    invoke-static/range {v109 .. v114}, La/a;->l(ZLjava/lang/String;JJ)V

    :cond_8c
    move-wide/from16 v14, v113

    .line 313
    iput-wide v14, v7, Li0/e;->l:J

    .line 314
    :goto_54
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_8d

    goto/16 :goto_57

    .line 315
    :cond_8d
    iget-object v2, v7, Li0/e;->m:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_90

    .line 316
    iget-object v2, v7, Li0/e;->m:Ljava/util/ArrayList;

    .line 317
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    move-result v2

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "Can\'t change snapTypes from "

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v11, v7, Li0/e;->m:Ljava/util/ArrayList;

    .line 318
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v11

    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_8e

    :goto_55
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/CharSequence;

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_8e

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    goto :goto_55

    :cond_8e
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 319
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v13

    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_8f

    :goto_56
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/CharSequence;

    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_8f

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    goto :goto_56

    :cond_8f
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 321
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    .line 322
    invoke-static {v10, v2}, La/a;->h(Ljava/lang/String;Z)V

    .line 323
    :cond_90
    iput-object v6, v7, Li0/e;->m:Ljava/util/ArrayList;

    .line 324
    :goto_57
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 325
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_91

    goto/16 :goto_5a

    .line 326
    :cond_91
    iget-object v2, v7, Li0/e;->n:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_94

    .line 327
    iget-object v2, v7, Li0/e;->n:Ljava/util/ArrayList;

    .line 328
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    move-result v2

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v10, "Can\'t change restrictions from "

    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v10, v7, Li0/e;->n:Ljava/util/ArrayList;

    .line 329
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_92

    :goto_58
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/CharSequence;

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_92

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    goto :goto_58

    :cond_92
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    .line 330
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_93

    :goto_59
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/CharSequence;

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_93

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    goto :goto_59

    :cond_93
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 332
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 333
    invoke-static {v6, v2}, La/a;->h(Ljava/lang/String;Z)V

    .line 334
    :cond_94
    iput-object v0, v7, Li0/e;->n:Ljava/util/ArrayList;

    .line 335
    :goto_5a
    iget-object v0, v7, Li0/e;->b:Ljava/util/HashMap;

    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_95

    goto :goto_5d

    :cond_95
    const/4 v2, 0x0

    .line 336
    :goto_5b
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-ge v2, v6, :cond_98

    .line 337
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Li0/d;

    .line 338
    iget-object v8, v6, Li0/d;->a:Ljava/lang/String;

    .line 339
    invoke-virtual {v0, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Li0/d;

    if-eqz v9, :cond_97

    .line 340
    invoke-virtual {v9, v6}, Li0/d;->equals(Ljava/lang/Object;)Z

    move-result v10

    .line 341
    iget-object v11, v9, Li0/d;->d:Ljava/lang/String;

    .line 342
    iget-wide v13, v9, Li0/d;->c:D

    .line 343
    invoke-static {v13, v14}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v9

    .line 344
    iget-object v13, v6, Li0/d;->d:Ljava/lang/String;

    .line 345
    iget-wide v14, v6, Li0/d;->c:D

    .line 346
    invoke-static {v14, v15}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v14

    filled-new-array {v8, v11, v9, v13, v14}, [Ljava/lang/Object;

    move-result-object v9

    if-eqz v10, :cond_96

    goto :goto_5c

    .line 347
    :cond_96
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t change %s from %s %s to %s %s"

    invoke-static {v1, v9}, Ld4/a;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 348
    :cond_97
    :goto_5c
    invoke-virtual {v0, v8, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto :goto_5b

    :cond_98
    :goto_5d
    if-nez v4, :cond_99

    goto :goto_5e

    .line 349
    :cond_99
    iget-object v0, v7, Li0/e;->o:Ljava/lang/Boolean;

    if-eqz v0, :cond_9a

    .line 350
    invoke-virtual {v0, v4}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v2, "Can\'t change contentMayVary from %s to %s"

    iget-object v6, v7, Li0/e;->o:Ljava/lang/Boolean;

    .line 351
    invoke-static {v0, v2, v6, v4}, La/a;->n(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 352
    :cond_9a
    iput-object v4, v7, Li0/e;->o:Ljava/lang/Boolean;

    :goto_5e
    if-nez v28, :cond_9b

    goto :goto_5f

    .line 353
    :cond_9b
    iget-object v0, v7, Li0/e;->p:Ljava/lang/String;

    move-object/from16 v11, v28

    if-eqz v0, :cond_9c

    .line 354
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v2, "Can\'t change timelineOccupies from %s to %s"

    iget-object v4, v7, Li0/e;->p:Ljava/lang/String;

    .line 355
    invoke-static {v0, v2, v4, v11}, La/a;->n(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 356
    :cond_9c
    iput-object v11, v7, Li0/e;->p:Ljava/lang/String;

    :goto_5f
    if-nez v31, :cond_9d

    goto :goto_60

    .line 357
    :cond_9d
    iget-object v0, v7, Li0/e;->q:Ljava/lang/String;

    move-object/from16 v15, v31

    if-eqz v0, :cond_9e

    .line 358
    invoke-virtual {v0, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v2, "Can\'t change timelineStyle from %s to %s"

    iget-object v4, v7, Li0/e;->q:Ljava/lang/String;

    .line 359
    invoke-static {v0, v2, v4, v15}, La/a;->n(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 360
    :cond_9e
    iput-object v15, v7, Li0/e;->q:Ljava/lang/String;

    :goto_60
    cmp-long v0, v122, v77

    if-nez v0, :cond_9f

    goto :goto_62

    .line 361
    :cond_9f
    iget-wide v8, v7, Li0/e;->r:J

    cmp-long v0, v8, v77

    if-eqz v0, :cond_a1

    cmp-long v0, v8, v122

    if-nez v0, :cond_a0

    const/16 v118, 0x1

    goto :goto_61

    :cond_a0
    const/16 v118, 0x0

    .line 362
    :goto_61
    const-string v119, "Can\'t change skipControlOffsetUs from %s to %s"

    move-wide/from16 v120, v8

    invoke-static/range {v118 .. v123}, La/a;->l(ZLjava/lang/String;JJ)V

    :cond_a1
    move-wide/from16 v11, v122

    .line 363
    iput-wide v11, v7, Li0/e;->r:J

    :goto_62
    cmp-long v0, v128, v77

    if-nez v0, :cond_a2

    goto :goto_64

    .line 364
    :cond_a2
    iget-wide v8, v7, Li0/e;->s:J

    cmp-long v0, v8, v77

    if-eqz v0, :cond_a4

    cmp-long v0, v8, v128

    if-nez v0, :cond_a3

    const/16 v124, 0x1

    goto :goto_63

    :cond_a3
    const/16 v124, 0x0

    .line 365
    :goto_63
    const-string v125, "Can\'t change skipControlDurationUs from %s to %s"

    move-wide/from16 v126, v8

    invoke-static/range {v124 .. v129}, La/a;->l(ZLjava/lang/String;JJ)V

    :cond_a4
    move-wide/from16 v11, v128

    .line 366
    iput-wide v11, v7, Li0/e;->s:J

    :goto_64
    if-nez v30, :cond_a5

    goto :goto_65

    .line 367
    :cond_a5
    iget-object v0, v7, Li0/e;->t:Ljava/lang/String;

    move-object/from16 v2, v30

    if-eqz v0, :cond_a6

    .line 368
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v4, "Can\'t change skipControlLabelId from %s to %s"

    iget-object v6, v7, Li0/e;->t:Ljava/lang/String;

    .line 369
    invoke-static {v0, v4, v6, v2}, La/a;->n(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 370
    :cond_a6
    iput-object v2, v7, Li0/e;->t:Ljava/lang/String;

    .line 371
    :goto_65
    invoke-virtual {v5, v1, v7}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a7
    move-wide/from16 v55, v24

    move/from16 v30, v33

    move-wide/from16 v31, v35

    move-object/from16 v6, v59

    move-wide/from16 v28, v72

    move-object/from16 v27, v74

    move-object/from16 v4, v88

    move-object/from16 v12, v117

    move-object/from16 v2, v130

    const/4 v8, 0x0

    goto/16 :goto_6d

    :cond_a8
    move/from16 v33, v0

    move-object/from16 v130, v5

    move-object/from16 v59, v6

    move-object/from16 v115, v7

    move-object/from16 v116, v11

    move-object/from16 v117, v12

    move-object/from16 v67, v14

    move-object/from16 v68, v15

    move-object/from16 v5, v90

    .line 372
    const-string v0, "#"

    invoke-virtual {v10, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_a7

    if-nez v60, :cond_a9

    const/16 v34, 0x0

    goto :goto_66

    :cond_a9
    if-eqz v89, :cond_aa

    move-object/from16 v34, v89

    goto :goto_66

    .line 373
    :cond_aa
    invoke-static/range {v40 .. v41}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v34

    :goto_66
    add-long v0, v40, v91

    .line 374
    invoke-static {v10, v3}, Li0/r;->k(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v4, v88

    .line 375
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Li0/i;

    cmp-long v7, v38, v81

    if-nez v7, :cond_ab

    move-object/from16 v53, v6

    move-wide/from16 v24, v79

    goto :goto_67

    :cond_ab
    if-eqz v70, :cond_ac

    if-nez v67, :cond_ac

    if-nez v6, :cond_ac

    .line 376
    new-instance v51, Li0/i;

    const/16 v57, 0x0

    const/16 v58, 0x0

    const-wide/16 v53, 0x0

    move-object/from16 v52, v2

    move-wide/from16 v55, v24

    invoke-direct/range {v51 .. v58}, Li0/i;-><init>(Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)V

    move-object/from16 v6, v51

    .line 377
    invoke-virtual {v4, v2, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v53, v6

    goto :goto_67

    :cond_ac
    move-wide/from16 v55, v24

    move-object/from16 v53, v6

    move-wide/from16 v24, v55

    :goto_67
    if-nez v37, :cond_ae

    .line 378
    invoke-virtual/range {v116 .. v116}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_ae

    .line 379
    invoke-virtual/range {v116 .. v116}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    move-result-object v6

    const/4 v8, 0x0

    new-array v9, v8, [LU/k;

    invoke-interface {v6, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [LU/k;

    .line 380
    new-instance v9, LU/l;

    move-object/from16 v12, v117

    const/4 v14, 0x1

    .line 381
    invoke-direct {v9, v12, v14, v6}, LU/l;-><init>(Ljava/lang/String;Z[LU/k;)V

    if-nez v26, :cond_ad

    .line 382
    invoke-static {v12, v6}, Li0/r;->b(Ljava/lang/String;[LU/k;)LU/l;

    move-result-object v6

    move-object/from16 v37, v9

    move-wide/from16 v55, v24

    goto :goto_69

    :cond_ad
    move-object/from16 v37, v9

    :goto_68
    move-wide/from16 v55, v24

    move-object/from16 v6, v26

    goto :goto_69

    :cond_ae
    move-object/from16 v12, v117

    const/4 v8, 0x0

    goto :goto_68

    .line 383
    :goto_69
    new-instance v24, Li0/i;

    if-eqz v67, :cond_af

    move-object/from16 v26, v67

    :goto_6a
    move-object/from16 v25, v2

    move/from16 v30, v33

    move-wide/from16 v31, v35

    move-object/from16 v33, v37

    move-wide/from16 v36, v55

    move-object/from16 v41, v59

    move/from16 v40, v71

    move-wide/from16 v28, v72

    move-object/from16 v27, v74

    move-object/from16 v35, v34

    move-object/from16 v34, v60

    goto :goto_6b

    :cond_af
    move-object/from16 v26, v53

    goto :goto_6a

    .line 384
    :goto_6b
    invoke-direct/range {v24 .. v41}, Li0/i;-><init>(Ljava/lang/String;Li0/i;Ljava/lang/String;JIJLU/l;Ljava/lang/String;Ljava/lang/String;JJZLjava/util/List;)V

    move-object/from16 v9, v24

    move-object/from16 v60, v34

    move-object/from16 v2, v130

    .line 385
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-long v57, v31, v28

    .line 386
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    if-eqz v7, :cond_b0

    add-long v24, v36, v38

    goto :goto_6c

    :cond_b0
    move-wide/from16 v24, v36

    :goto_6c
    move-wide/from16 v40, v0

    move-object/from16 v26, v6

    move/from16 v69, v8

    move/from16 v71, v69

    move-object v6, v9

    move/from16 v56, v30

    move-object/from16 v37, v33

    move-wide/from16 v35, v57

    move-object/from16 v53, v67

    move-object/from16 v15, v68

    move-object/from16 v74, v15

    move-wide/from16 v72, v79

    move-wide/from16 v38, v81

    move-object/from16 v10, v85

    move-object/from16 v8, v87

    move-object/from16 v34, v89

    move-object/from16 v7, v115

    move-object/from16 v11, v116

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object v9, v5

    move-object v5, v2

    goto/16 :goto_2

    :goto_6d
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object v9, v5

    move/from16 v69, v8

    move-object/from16 v74, v27

    move-wide/from16 v72, v28

    move-wide/from16 v35, v31

    move-wide/from16 v24, v55

    move-object/from16 v53, v67

    move-object/from16 v15, v68

    move-object/from16 v10, v85

    move-object/from16 v8, v87

    move-object/from16 v34, v89

    move-object/from16 v7, v115

    move-object/from16 v11, v116

    move-object v5, v2

    move/from16 v56, v30

    goto/16 :goto_2

    :cond_b1
    move-object/from16 v86, v2

    move-object v2, v5

    move-object/from16 v115, v7

    move-object/from16 v87, v8

    move-object v5, v9

    move-object v15, v13

    move/from16 v8, v69

    .line 387
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    move v4, v8

    .line 388
    :goto_6e
    invoke-virtual/range {v115 .. v115}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v4, v1, :cond_b5

    move-object/from16 v7, v115

    .line 389
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Li0/h;

    .line 390
    iget-wide v9, v1, Li0/h;->b:J

    cmp-long v3, v9, v81

    if-nez v3, :cond_b2

    .line 391
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    int-to-long v9, v3

    add-long v9, v16, v9

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v3

    int-to-long v11, v3

    sub-long/2addr v9, v11

    .line 392
    :cond_b2
    iget v3, v1, Li0/h;->c:I

    const/4 v11, -0x1

    if-ne v3, v11, :cond_b4

    cmp-long v12, v21, v77

    if-eqz v12, :cond_b4

    .line 393
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_b3

    invoke-static {v2}, Lv2/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Li0/i;

    iget-object v3, v3, Li0/i;->w:Lv2/I;

    goto :goto_6f

    :cond_b3
    move-object v3, v6

    .line 394
    :goto_6f
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    const/16 v83, 0x1

    add-int/lit8 v3, v3, -0x1

    goto :goto_70

    :cond_b4
    const/16 v83, 0x1

    .line 395
    :goto_70
    iget-object v1, v1, Li0/h;->a:Landroid/net/Uri;

    new-instance v12, Li0/h;

    invoke-direct {v12, v3, v9, v10, v1}, Li0/h;-><init>(IJLandroid/net/Uri;)V

    invoke-virtual {v0, v1, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v4, v4, 0x1

    move-object/from16 v115, v7

    goto :goto_6e

    :cond_b5
    const/16 v83, 0x1

    if-eqz v86, :cond_b6

    move-object/from16 v1, v86

    .line 396
    invoke-interface {v6, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 397
    :cond_b6
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 398
    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_71
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_bf

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Li0/e;

    .line 399
    iget-object v5, v4, Li0/e;->d:Landroid/net/Uri;

    if-nez v5, :cond_b7

    .line 400
    iget-object v7, v4, Li0/e;->c:Landroid/net/Uri;

    if-nez v7, :cond_b8

    :cond_b7
    if-eqz v5, :cond_bd

    iget-object v7, v4, Li0/e;->c:Landroid/net/Uri;

    if-nez v7, :cond_bd

    :cond_b8
    iget-wide v9, v4, Li0/e;->e:J

    cmp-long v7, v9, v77

    if-eqz v7, :cond_bd

    .line 401
    new-instance v88, Li0/f;

    iget-object v7, v4, Li0/e;->a:Ljava/lang/String;

    iget-object v11, v4, Li0/e;->c:Landroid/net/Uri;

    iget-wide v12, v4, Li0/e;->f:J

    move-wide/from16 v92, v9

    iget-wide v8, v4, Li0/e;->g:J

    move-object/from16 v130, v2

    move-object/from16 p0, v3

    iget-wide v2, v4, Li0/e;->h:J

    iget-object v10, v4, Li0/e;->i:Ljava/util/ArrayList;

    move-object/from16 v30, v0

    iget-boolean v0, v4, Li0/e;->j:Z

    move-wide/from16 v98, v2

    iget-wide v2, v4, Li0/e;->k:J

    move-wide/from16 v102, v2

    iget-wide v2, v4, Li0/e;->l:J

    move/from16 v101, v0

    iget-object v0, v4, Li0/e;->m:Ljava/util/ArrayList;

    move-object/from16 v106, v0

    iget-object v0, v4, Li0/e;->n:Ljava/util/ArrayList;

    move-object/from16 v107, v0

    new-instance v0, Ljava/util/ArrayList;

    move-wide/from16 v104, v2

    iget-object v2, v4, Li0/e;->b:Ljava/util/HashMap;

    .line 402
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object v2, v4, Li0/e;->o:Ljava/lang/Boolean;

    if-eqz v2, :cond_ba

    .line 403
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_b9

    goto :goto_72

    :cond_b9
    const/16 v109, 0x0

    goto :goto_73

    :cond_ba
    :goto_72
    move/from16 v109, v83

    .line 404
    :goto_73
    iget-object v2, v4, Li0/e;->p:Ljava/lang/String;

    if-eqz v2, :cond_bb

    move-object/from16 v110, v2

    goto :goto_74

    :cond_bb
    move-object/from16 v110, v14

    .line 405
    :goto_74
    iget-object v2, v4, Li0/e;->q:Ljava/lang/String;

    if-eqz v2, :cond_bc

    move-object/from16 v111, v2

    goto :goto_75

    :cond_bc
    move-object/from16 v111, v15

    :goto_75
    iget-wide v2, v4, Li0/e;->r:J

    move-wide/from16 v112, v2

    iget-wide v2, v4, Li0/e;->s:J

    iget-object v4, v4, Li0/e;->t:Ljava/lang/String;

    move-object/from16 v108, v0

    move-wide/from16 v114, v2

    move-object/from16 v116, v4

    move-object/from16 v91, v5

    move-object/from16 v89, v7

    move-wide/from16 v96, v8

    move-object/from16 v100, v10

    move-object/from16 v90, v11

    move-wide/from16 v94, v12

    invoke-direct/range {v88 .. v116}, Li0/f;-><init>(Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;JJJJLjava/util/ArrayList;ZJJLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;ZLjava/lang/String;Ljava/lang/String;JJLjava/lang/String;)V

    move-object/from16 v4, v88

    goto :goto_76

    :cond_bd
    move-object/from16 v30, v0

    move-object/from16 v130, v2

    move-object/from16 p0, v3

    const/4 v4, 0x0

    :goto_76
    if-eqz v4, :cond_be

    .line 406
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_be
    move-object/from16 v3, p0

    move-object/from16 v0, v30

    move-object/from16 v2, v130

    const/4 v8, 0x0

    goto/16 :goto_71

    :cond_bf
    move-object/from16 v30, v0

    move-object/from16 v130, v2

    cmp-long v0, v42, v79

    if-nez v0, :cond_c0

    if-eqz p1, :cond_c0

    move-object/from16 v0, p1

    .line 407
    iget-boolean v2, v0, Li0/l;->p:Z

    if-eqz v2, :cond_c0

    .line 408
    iget-wide v2, v0, Li0/l;->h:J

    move-wide v12, v2

    goto :goto_77

    :cond_c0
    move-wide/from16 v12, v42

    .line 409
    :goto_77
    new-instance v5, Li0/l;

    cmp-long v0, v12, v79

    if-eqz v0, :cond_c1

    move/from16 v25, v83

    :goto_78
    move-object/from16 v7, p3

    move-object/from16 v31, v1

    move-object/from16 v28, v6

    move/from16 v11, v18

    move/from16 v6, v44

    move-wide/from16 v9, v45

    move/from16 v18, v47

    move/from16 v24, v48

    move/from16 v14, v49

    move/from16 v15, v50

    move-object/from16 v29, v85

    move-object/from16 v8, v87

    move-object/from16 v27, v130

    goto :goto_79

    :cond_c1
    const/16 v25, 0x0

    goto :goto_78

    :goto_79
    invoke-direct/range {v5 .. v31}, Li0/l;-><init>(ILjava/lang/String;Ljava/util/List;JZJZIJIJJZZZLU/l;Ljava/util/List;Ljava/util/List;Li0/k;Ljava/util/Map;Ljava/util/List;)V

    return-object v5

    :sswitch_data_0
    .sparse-switch
        0x13683 -> :sswitch_2
        0x251681 -> :sswitch_1
        0x2590a0 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x7f5b7c02 -> :sswitch_e
        -0x6ddab8e6 -> :sswitch_d
        -0x8e0f436 -> :sswitch_c
        -0x22a979d -> :sswitch_b
        0x17ad642d -> :sswitch_a
        0x32acec39 -> :sswitch_9
        0x3f8488e0 -> :sswitch_8
        0x4bf74f81 -> :sswitch_7
        0x57c501cc -> :sswitch_6
        0x6837ce7f -> :sswitch_5
        0x6c2295e3 -> :sswitch_4
        0x7c029fc0 -> :sswitch_3
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public static e(LC1/i;Ljava/lang/String;)Li0/o;
    .locals 43

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    new-instance v0, Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v11, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v2, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v4, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v5, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v6, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    new-instance v7, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v3, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v12, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    new-instance v8, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    const/4 v10, 0x0

    .line 54
    const/4 v13, 0x0

    .line 55
    :goto_0
    invoke-virtual/range {p0 .. p0}, LC1/i;->M()Z

    .line 56
    .line 57
    .line 58
    move-result v14

    .line 59
    const-string v15, "application/x-mpegURL"

    .line 60
    .line 61
    const/16 v16, 0x0

    .line 62
    .line 63
    sget-object v9, Li0/r;->X:Ljava/util/regex/Pattern;

    .line 64
    .line 65
    move-object/from16 v17, v7

    .line 66
    .line 67
    const-string v7, "/"

    .line 68
    .line 69
    move/from16 v18, v10

    .line 70
    .line 71
    sget-object v10, Li0/r;->c0:Ljava/util/regex/Pattern;

    .line 72
    .line 73
    move/from16 v19, v13

    .line 74
    .line 75
    const-string v13, ","

    .line 76
    .line 77
    move/from16 v20, v14

    .line 78
    .line 79
    if-eqz v20, :cond_21

    .line 80
    .line 81
    invoke-virtual/range {p0 .. p0}, LC1/i;->Q()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v14

    .line 85
    move-object/from16 v22, v15

    .line 86
    .line 87
    const-string v15, "#EXT"

    .line 88
    .line 89
    invoke-virtual {v14, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    move-result v15

    .line 93
    if-eqz v15, :cond_0

    .line 94
    .line 95
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    :cond_0
    const-string v15, "#EXT-X-I-FRAME-STREAM-INF"

    .line 99
    .line 100
    invoke-virtual {v14, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v15

    .line 104
    move-object/from16 v23, v8

    .line 105
    .line 106
    const-string v8, "#EXT-X-DEFINE"

    .line 107
    .line 108
    invoke-virtual {v14, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    if-eqz v8, :cond_1

    .line 113
    .line 114
    invoke-static {v14, v10, v11}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    sget-object v8, Li0/r;->m0:Ljava/util/regex/Pattern;

    .line 119
    .line 120
    invoke-static {v14, v8, v11}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    invoke-virtual {v11, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    goto/16 :goto_3

    .line 128
    .line 129
    :cond_1
    const-string v8, "#EXT-X-INDEPENDENT-SEGMENTS"

    .line 130
    .line 131
    invoke-virtual {v14, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-eqz v8, :cond_2

    .line 136
    .line 137
    move-object/from16 v35, v3

    .line 138
    .line 139
    move-object/from16 v34, v4

    .line 140
    .line 141
    move-object/from16 v33, v5

    .line 142
    .line 143
    move-object/from16 v32, v6

    .line 144
    .line 145
    move-object/from16 v24, v12

    .line 146
    .line 147
    move/from16 v10, v18

    .line 148
    .line 149
    const/4 v13, 0x1

    .line 150
    goto/16 :goto_13

    .line 151
    .line 152
    :cond_2
    const-string v8, "#EXT-X-MEDIA"

    .line 153
    .line 154
    invoke-virtual {v14, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 155
    .line 156
    .line 157
    move-result v8

    .line 158
    if-eqz v8, :cond_3

    .line 159
    .line 160
    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_3
    const-string v8, "#EXT-X-SESSION-KEY"

    .line 165
    .line 166
    invoke-virtual {v14, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 167
    .line 168
    .line 169
    move-result v8

    .line 170
    if-eqz v8, :cond_6

    .line 171
    .line 172
    sget-object v7, Li0/r;->V:Ljava/util/regex/Pattern;

    .line 173
    .line 174
    const-string v8, "identity"

    .line 175
    .line 176
    invoke-static {v14, v7, v8, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v7

    .line 180
    invoke-static {v14, v7, v11}, Li0/r;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)LU/k;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    if-eqz v7, :cond_7

    .line 185
    .line 186
    sget-object v8, Li0/r;->U:Ljava/util/regex/Pattern;

    .line 187
    .line 188
    invoke-static {v14, v8, v11}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    const-string v9, "SAMPLE-AES-CENC"

    .line 193
    .line 194
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v9

    .line 198
    if-nez v9, :cond_5

    .line 199
    .line 200
    const-string v9, "SAMPLE-AES-CTR"

    .line 201
    .line 202
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v8

    .line 206
    if-eqz v8, :cond_4

    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_4
    const-string v8, "cbcs"

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_5
    :goto_1
    const-string v8, "cenc"

    .line 213
    .line 214
    :goto_2
    new-instance v9, LU/l;

    .line 215
    .line 216
    filled-new-array {v7}, [LU/k;

    .line 217
    .line 218
    .line 219
    move-result-object v7

    .line 220
    const/4 v10, 0x1

    .line 221
    invoke-direct {v9, v8, v10, v7}, LU/l;-><init>(Ljava/lang/String;Z[LU/k;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v12, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_6
    const-string v8, "#EXT-X-STREAM-INF"

    .line 229
    .line 230
    invoke-virtual {v14, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 231
    .line 232
    .line 233
    move-result v8

    .line 234
    if-nez v8, :cond_8

    .line 235
    .line 236
    if-eqz v15, :cond_7

    .line 237
    .line 238
    goto :goto_5

    .line 239
    :cond_7
    :goto_3
    move-object/from16 v35, v3

    .line 240
    .line 241
    move-object/from16 v34, v4

    .line 242
    .line 243
    move-object/from16 v33, v5

    .line 244
    .line 245
    move-object/from16 v32, v6

    .line 246
    .line 247
    move-object/from16 v24, v12

    .line 248
    .line 249
    :goto_4
    move/from16 v10, v18

    .line 250
    .line 251
    move/from16 v13, v19

    .line 252
    .line 253
    goto/16 :goto_13

    .line 254
    .line 255
    :cond_8
    :goto_5
    const-string v8, "CLOSED-CAPTIONS=NONE"

    .line 256
    .line 257
    invoke-virtual {v14, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 258
    .line 259
    .line 260
    move-result v8

    .line 261
    or-int v10, v18, v8

    .line 262
    .line 263
    if-eqz v15, :cond_9

    .line 264
    .line 265
    const/16 v8, 0x4000

    .line 266
    .line 267
    :goto_6
    move/from16 v18, v10

    .line 268
    .line 269
    goto :goto_7

    .line 270
    :cond_9
    move/from16 v8, v16

    .line 271
    .line 272
    goto :goto_6

    .line 273
    :goto_7
    sget-object v10, Li0/r;->r:Ljava/util/regex/Pattern;

    .line 274
    .line 275
    move-object/from16 v24, v12

    .line 276
    .line 277
    sget-object v12, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 278
    .line 279
    invoke-static {v14, v10, v12}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v10

    .line 283
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 284
    .line 285
    .line 286
    move-result v10

    .line 287
    sget-object v12, Li0/r;->m:Ljava/util/regex/Pattern;

    .line 288
    .line 289
    invoke-virtual {v12, v14}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 290
    .line 291
    .line 292
    move-result-object v12

    .line 293
    invoke-virtual {v12}, Ljava/util/regex/Matcher;->find()Z

    .line 294
    .line 295
    .line 296
    move-result v25

    .line 297
    if-eqz v25, :cond_a

    .line 298
    .line 299
    move/from16 v25, v15

    .line 300
    .line 301
    const/4 v15, 0x1

    .line 302
    invoke-virtual {v12, v15}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v12

    .line 306
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 307
    .line 308
    .line 309
    invoke-static {v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 310
    .line 311
    .line 312
    move-result v12

    .line 313
    goto :goto_8

    .line 314
    :cond_a
    move/from16 v25, v15

    .line 315
    .line 316
    const/4 v12, -0x1

    .line 317
    :goto_8
    sget-object v15, Li0/r;->t:Ljava/util/regex/Pattern;

    .line 318
    .line 319
    move-object/from16 v32, v6

    .line 320
    .line 321
    const/4 v6, 0x0

    .line 322
    invoke-static {v14, v15, v6, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v15

    .line 326
    move-object/from16 v33, v5

    .line 327
    .line 328
    sget-object v5, Li0/r;->u:Ljava/util/regex/Pattern;

    .line 329
    .line 330
    invoke-static {v14, v5, v6, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v5

    .line 334
    move-object/from16 v34, v4

    .line 335
    .line 336
    sget-object v4, Li0/r;->v:Ljava/util/regex/Pattern;

    .line 337
    .line 338
    invoke-static {v14, v4, v6, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    if-eqz v4, :cond_c

    .line 343
    .line 344
    sget-object v6, LX/G;->a:Ljava/lang/String;

    .line 345
    .line 346
    const/4 v6, 0x2

    .line 347
    invoke-virtual {v4, v13, v6}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    aget-object v4, v4, v16

    .line 352
    .line 353
    const/4 v6, -0x1

    .line 354
    invoke-virtual {v4, v7, v6}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    aget-object v6, v4, v16

    .line 359
    .line 360
    array-length v7, v4

    .line 361
    move-object/from16 v26, v4

    .line 362
    .line 363
    const/4 v4, 0x1

    .line 364
    if-le v7, v4, :cond_b

    .line 365
    .line 366
    aget-object v7, v26, v4

    .line 367
    .line 368
    move-object/from16 v35, v3

    .line 369
    .line 370
    const/4 v4, 0x2

    .line 371
    goto :goto_a

    .line 372
    :cond_b
    move-object/from16 v35, v3

    .line 373
    .line 374
    const/4 v4, 0x2

    .line 375
    :goto_9
    const/4 v7, 0x0

    .line 376
    goto :goto_a

    .line 377
    :cond_c
    move-object/from16 v35, v3

    .line 378
    .line 379
    const/4 v4, 0x2

    .line 380
    const/4 v6, 0x0

    .line 381
    goto :goto_9

    .line 382
    :goto_a
    invoke-static {v4, v5}, LX/G;->v(ILjava/lang/String;)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    invoke-static {v3, v6}, LU/G;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 387
    .line 388
    .line 389
    move-result v4

    .line 390
    if-nez v4, :cond_d

    .line 391
    .line 392
    goto/16 :goto_f

    .line 393
    .line 394
    :cond_d
    if-nez v6, :cond_e

    .line 395
    .line 396
    goto :goto_b

    .line 397
    :cond_e
    if-eqz v15, :cond_1a

    .line 398
    .line 399
    if-nez v7, :cond_f

    .line 400
    .line 401
    goto/16 :goto_f

    .line 402
    .line 403
    :cond_f
    const-string v4, "PQ"

    .line 404
    .line 405
    invoke-virtual {v15, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v4

    .line 409
    if-eqz v4, :cond_10

    .line 410
    .line 411
    const-string v4, "db1p"

    .line 412
    .line 413
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result v4

    .line 417
    if-eqz v4, :cond_1a

    .line 418
    .line 419
    :cond_10
    const-string v4, "SDR"

    .line 420
    .line 421
    invoke-virtual {v15, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v4

    .line 425
    if-eqz v4, :cond_11

    .line 426
    .line 427
    const-string v4, "db2g"

    .line 428
    .line 429
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    move-result v4

    .line 433
    if-eqz v4, :cond_1a

    .line 434
    .line 435
    :cond_11
    const-string v4, "HLG"

    .line 436
    .line 437
    invoke-virtual {v15, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result v4

    .line 441
    if-eqz v4, :cond_12

    .line 442
    .line 443
    const-string v4, "db4"

    .line 444
    .line 445
    invoke-virtual {v7, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 446
    .line 447
    .line 448
    move-result v4

    .line 449
    if-nez v4, :cond_12

    .line 450
    .line 451
    goto :goto_f

    .line 452
    :cond_12
    :goto_b
    if-eqz v6, :cond_13

    .line 453
    .line 454
    goto :goto_c

    .line 455
    :cond_13
    move-object v6, v3

    .line 456
    :goto_c
    invoke-static {v5}, LX/G;->W(Ljava/lang/String;)[Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v3

    .line 460
    array-length v4, v3

    .line 461
    if-nez v4, :cond_15

    .line 462
    .line 463
    :cond_14
    const/4 v3, 0x0

    .line 464
    goto :goto_e

    .line 465
    :cond_15
    new-instance v4, Ljava/lang/StringBuilder;

    .line 466
    .line 467
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 468
    .line 469
    .line 470
    array-length v5, v3

    .line 471
    move/from16 v7, v16

    .line 472
    .line 473
    :goto_d
    if-ge v7, v5, :cond_18

    .line 474
    .line 475
    aget-object v15, v3, v7

    .line 476
    .line 477
    invoke-static {v15}, LU/G;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v26

    .line 481
    move-object/from16 v27, v3

    .line 482
    .line 483
    invoke-static/range {v26 .. v26}, LU/G;->h(Ljava/lang/String;)I

    .line 484
    .line 485
    .line 486
    move-result v3

    .line 487
    move/from16 v26, v5

    .line 488
    .line 489
    const/4 v5, 0x2

    .line 490
    if-eq v5, v3, :cond_17

    .line 491
    .line 492
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 493
    .line 494
    .line 495
    move-result v3

    .line 496
    if-lez v3, :cond_16

    .line 497
    .line 498
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 499
    .line 500
    .line 501
    :cond_16
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 502
    .line 503
    .line 504
    :cond_17
    add-int/lit8 v7, v7, 0x1

    .line 505
    .line 506
    move/from16 v5, v26

    .line 507
    .line 508
    move-object/from16 v3, v27

    .line 509
    .line 510
    goto :goto_d

    .line 511
    :cond_18
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 512
    .line 513
    .line 514
    move-result v3

    .line 515
    if-lez v3, :cond_14

    .line 516
    .line 517
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v3

    .line 521
    :goto_e
    if-eqz v3, :cond_19

    .line 522
    .line 523
    new-instance v4, Ljava/lang/StringBuilder;

    .line 524
    .line 525
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 526
    .line 527
    .line 528
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 535
    .line 536
    .line 537
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v3

    .line 541
    move-object v5, v3

    .line 542
    goto :goto_f

    .line 543
    :cond_19
    move-object v5, v6

    .line 544
    :cond_1a
    :goto_f
    sget-object v3, Li0/r;->w:Ljava/util/regex/Pattern;

    .line 545
    .line 546
    const/4 v6, 0x0

    .line 547
    invoke-static {v14, v3, v6, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v3

    .line 551
    if-eqz v3, :cond_1b

    .line 552
    .line 553
    const-string v4, "x"

    .line 554
    .line 555
    const/4 v6, -0x1

    .line 556
    invoke-virtual {v3, v4, v6}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v3

    .line 560
    aget-object v4, v3, v16

    .line 561
    .line 562
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 563
    .line 564
    .line 565
    move-result v4

    .line 566
    const/16 v21, 0x1

    .line 567
    .line 568
    aget-object v3, v3, v21

    .line 569
    .line 570
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 571
    .line 572
    .line 573
    move-result v3

    .line 574
    if-lez v4, :cond_1b

    .line 575
    .line 576
    if-gtz v3, :cond_1c

    .line 577
    .line 578
    :cond_1b
    const/4 v3, -0x1

    .line 579
    const/4 v4, -0x1

    .line 580
    :cond_1c
    sget-object v6, Li0/r;->x:Ljava/util/regex/Pattern;

    .line 581
    .line 582
    const/4 v7, 0x0

    .line 583
    invoke-static {v14, v6, v7, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v6

    .line 587
    if-eqz v6, :cond_1d

    .line 588
    .line 589
    invoke-static {v6}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 590
    .line 591
    .line 592
    move-result v6

    .line 593
    goto :goto_10

    .line 594
    :cond_1d
    const/high16 v6, -0x40800000    # -1.0f

    .line 595
    .line 596
    :goto_10
    sget-object v13, Li0/r;->n:Ljava/util/regex/Pattern;

    .line 597
    .line 598
    invoke-static {v14, v13, v7, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v28

    .line 602
    sget-object v13, Li0/r;->o:Ljava/util/regex/Pattern;

    .line 603
    .line 604
    invoke-static {v14, v13, v7, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v29

    .line 608
    sget-object v13, Li0/r;->p:Ljava/util/regex/Pattern;

    .line 609
    .line 610
    invoke-static {v14, v13, v7, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v30

    .line 614
    sget-object v13, Li0/r;->q:Ljava/util/regex/Pattern;

    .line 615
    .line 616
    invoke-static {v14, v13, v7, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v31

    .line 620
    if-eqz v25, :cond_1e

    .line 621
    .line 622
    invoke-static {v14, v9, v11}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v7

    .line 626
    invoke-static {v1, v7}, LX/a;->q(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 627
    .line 628
    .line 629
    move-result-object v7

    .line 630
    :goto_11
    move-object/from16 v37, v7

    .line 631
    .line 632
    goto :goto_12

    .line 633
    :cond_1e
    invoke-virtual/range {p0 .. p0}, LC1/i;->M()Z

    .line 634
    .line 635
    .line 636
    move-result v7

    .line 637
    if-eqz v7, :cond_20

    .line 638
    .line 639
    invoke-virtual/range {p0 .. p0}, LC1/i;->Q()Ljava/lang/String;

    .line 640
    .line 641
    .line 642
    move-result-object v7

    .line 643
    invoke-static {v7, v11}, Li0/r;->k(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v7

    .line 647
    invoke-static {v1, v7}, LX/a;->q(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 648
    .line 649
    .line 650
    move-result-object v7

    .line 651
    goto :goto_11

    .line 652
    :goto_12
    new-instance v7, LU/o;

    .line 653
    .line 654
    invoke-direct {v7}, LU/o;-><init>()V

    .line 655
    .line 656
    .line 657
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 658
    .line 659
    .line 660
    move-result v9

    .line 661
    invoke-static {v9}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 662
    .line 663
    .line 664
    move-result-object v9

    .line 665
    iput-object v9, v7, LU/o;->a:Ljava/lang/String;

    .line 666
    .line 667
    invoke-static/range {v22 .. v22}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v9

    .line 671
    iput-object v9, v7, LU/o;->l:Ljava/lang/String;

    .line 672
    .line 673
    iput-object v5, v7, LU/o;->j:Ljava/lang/String;

    .line 674
    .line 675
    iput v12, v7, LU/o;->h:I

    .line 676
    .line 677
    iput v10, v7, LU/o;->i:I

    .line 678
    .line 679
    iput v4, v7, LU/o;->t:I

    .line 680
    .line 681
    iput v3, v7, LU/o;->u:I

    .line 682
    .line 683
    iput v6, v7, LU/o;->x:F

    .line 684
    .line 685
    iput v8, v7, LU/o;->f:I

    .line 686
    .line 687
    new-instance v3, LU/p;

    .line 688
    .line 689
    invoke-direct {v3, v7}, LU/p;-><init>(LU/o;)V

    .line 690
    .line 691
    .line 692
    new-instance v36, Li0/n;

    .line 693
    .line 694
    move-object/from16 v38, v3

    .line 695
    .line 696
    move-object/from16 v39, v28

    .line 697
    .line 698
    move-object/from16 v40, v29

    .line 699
    .line 700
    move-object/from16 v41, v30

    .line 701
    .line 702
    move-object/from16 v42, v31

    .line 703
    .line 704
    invoke-direct/range {v36 .. v42}, Li0/n;-><init>(Landroid/net/Uri;LU/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 705
    .line 706
    .line 707
    move-object/from16 v3, v36

    .line 708
    .line 709
    move-object/from16 v7, v37

    .line 710
    .line 711
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 712
    .line 713
    .line 714
    invoke-virtual {v0, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 715
    .line 716
    .line 717
    move-result-object v3

    .line 718
    check-cast v3, Ljava/util/ArrayList;

    .line 719
    .line 720
    if-nez v3, :cond_1f

    .line 721
    .line 722
    new-instance v3, Ljava/util/ArrayList;

    .line 723
    .line 724
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 725
    .line 726
    .line 727
    invoke-virtual {v0, v7, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    :cond_1f
    new-instance v25, Lh0/s;

    .line 731
    .line 732
    move/from16 v27, v10

    .line 733
    .line 734
    move/from16 v26, v12

    .line 735
    .line 736
    invoke-direct/range {v25 .. v31}, Lh0/s;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 737
    .line 738
    .line 739
    move-object/from16 v4, v25

    .line 740
    .line 741
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 742
    .line 743
    .line 744
    goto/16 :goto_4

    .line 745
    .line 746
    :goto_13
    move-object/from16 v7, v17

    .line 747
    .line 748
    move-object/from16 v8, v23

    .line 749
    .line 750
    move-object/from16 v12, v24

    .line 751
    .line 752
    move-object/from16 v6, v32

    .line 753
    .line 754
    move-object/from16 v5, v33

    .line 755
    .line 756
    move-object/from16 v4, v34

    .line 757
    .line 758
    move-object/from16 v3, v35

    .line 759
    .line 760
    goto/16 :goto_0

    .line 761
    .line 762
    :cond_20
    const-string v0, "#EXT-X-STREAM-INF must be followed by another line"

    .line 763
    .line 764
    const/4 v6, 0x0

    .line 765
    invoke-static {v0, v6}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 766
    .line 767
    .line 768
    move-result-object v0

    .line 769
    throw v0

    .line 770
    :cond_21
    move-object/from16 v35, v3

    .line 771
    .line 772
    move-object/from16 v34, v4

    .line 773
    .line 774
    move-object/from16 v33, v5

    .line 775
    .line 776
    move-object/from16 v32, v6

    .line 777
    .line 778
    move-object/from16 v23, v8

    .line 779
    .line 780
    move-object/from16 v24, v12

    .line 781
    .line 782
    move-object/from16 v22, v15

    .line 783
    .line 784
    new-instance v3, Ljava/util/ArrayList;

    .line 785
    .line 786
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 787
    .line 788
    .line 789
    new-instance v4, Ljava/util/HashSet;

    .line 790
    .line 791
    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 792
    .line 793
    .line 794
    move/from16 v5, v16

    .line 795
    .line 796
    :goto_14
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 797
    .line 798
    .line 799
    move-result v6

    .line 800
    if-ge v5, v6, :cond_24

    .line 801
    .line 802
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 803
    .line 804
    .line 805
    move-result-object v6

    .line 806
    check-cast v6, Li0/n;

    .line 807
    .line 808
    iget-object v8, v6, Li0/n;->a:Landroid/net/Uri;

    .line 809
    .line 810
    iget-object v12, v6, Li0/n;->b:LU/p;

    .line 811
    .line 812
    invoke-virtual {v4, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 813
    .line 814
    .line 815
    move-result v8

    .line 816
    if-eqz v8, :cond_23

    .line 817
    .line 818
    iget-object v8, v12, LU/p;->l:LU/F;

    .line 819
    .line 820
    if-nez v8, :cond_22

    .line 821
    .line 822
    const/4 v8, 0x1

    .line 823
    goto :goto_15

    .line 824
    :cond_22
    move/from16 v8, v16

    .line 825
    .line 826
    :goto_15
    invoke-static {v8}, La/a;->u(Z)V

    .line 827
    .line 828
    .line 829
    new-instance v8, Lh0/t;

    .line 830
    .line 831
    iget-object v14, v6, Li0/n;->a:Landroid/net/Uri;

    .line 832
    .line 833
    invoke-virtual {v0, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 834
    .line 835
    .line 836
    move-result-object v14

    .line 837
    check-cast v14, Ljava/util/ArrayList;

    .line 838
    .line 839
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 840
    .line 841
    .line 842
    const/4 v15, 0x0

    .line 843
    invoke-direct {v8, v15, v15, v14}, Lh0/t;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 844
    .line 845
    .line 846
    new-instance v14, LU/F;

    .line 847
    .line 848
    move-object/from16 v25, v0

    .line 849
    .line 850
    const/4 v15, 0x1

    .line 851
    new-array v0, v15, [LU/E;

    .line 852
    .line 853
    aput-object v8, v0, v16

    .line 854
    .line 855
    invoke-direct {v14, v0}, LU/F;-><init>([LU/E;)V

    .line 856
    .line 857
    .line 858
    invoke-virtual {v12}, LU/p;->a()LU/o;

    .line 859
    .line 860
    .line 861
    move-result-object v0

    .line 862
    iput-object v14, v0, LU/o;->k:LU/F;

    .line 863
    .line 864
    new-instance v8, LU/p;

    .line 865
    .line 866
    invoke-direct {v8, v0}, LU/p;-><init>(LU/o;)V

    .line 867
    .line 868
    .line 869
    new-instance v36, Li0/n;

    .line 870
    .line 871
    iget-object v0, v6, Li0/n;->a:Landroid/net/Uri;

    .line 872
    .line 873
    iget-object v12, v6, Li0/n;->c:Ljava/lang/String;

    .line 874
    .line 875
    iget-object v14, v6, Li0/n;->d:Ljava/lang/String;

    .line 876
    .line 877
    iget-object v15, v6, Li0/n;->e:Ljava/lang/String;

    .line 878
    .line 879
    iget-object v6, v6, Li0/n;->f:Ljava/lang/String;

    .line 880
    .line 881
    move-object/from16 v37, v0

    .line 882
    .line 883
    move-object/from16 v42, v6

    .line 884
    .line 885
    move-object/from16 v38, v8

    .line 886
    .line 887
    move-object/from16 v39, v12

    .line 888
    .line 889
    move-object/from16 v40, v14

    .line 890
    .line 891
    move-object/from16 v41, v15

    .line 892
    .line 893
    invoke-direct/range {v36 .. v42}, Li0/n;-><init>(Landroid/net/Uri;LU/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 894
    .line 895
    .line 896
    move-object/from16 v0, v36

    .line 897
    .line 898
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 899
    .line 900
    .line 901
    goto :goto_16

    .line 902
    :cond_23
    move-object/from16 v25, v0

    .line 903
    .line 904
    :goto_16
    add-int/lit8 v5, v5, 0x1

    .line 905
    .line 906
    move-object/from16 v0, v25

    .line 907
    .line 908
    goto :goto_14

    .line 909
    :cond_24
    move/from16 v0, v16

    .line 910
    .line 911
    const/4 v6, 0x0

    .line 912
    const/4 v8, 0x0

    .line 913
    :goto_17
    invoke-virtual/range {v35 .. v35}, Ljava/util/ArrayList;->size()I

    .line 914
    .line 915
    .line 916
    move-result v4

    .line 917
    if-ge v0, v4, :cond_42

    .line 918
    .line 919
    move-object/from16 v4, v35

    .line 920
    .line 921
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 922
    .line 923
    .line 924
    move-result-object v5

    .line 925
    check-cast v5, Ljava/lang/String;

    .line 926
    .line 927
    sget-object v12, Li0/r;->d0:Ljava/util/regex/Pattern;

    .line 928
    .line 929
    invoke-static {v5, v12, v11}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 930
    .line 931
    .line 932
    move-result-object v12

    .line 933
    invoke-static {v5, v10, v11}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 934
    .line 935
    .line 936
    move-result-object v14

    .line 937
    new-instance v15, LU/o;

    .line 938
    .line 939
    invoke-direct {v15}, LU/o;-><init>()V

    .line 940
    .line 941
    .line 942
    move/from16 v25, v0

    .line 943
    .line 944
    new-instance v0, Ljava/lang/StringBuilder;

    .line 945
    .line 946
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 947
    .line 948
    .line 949
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 950
    .line 951
    .line 952
    move-object/from16 p0, v3

    .line 953
    .line 954
    const-string v3, ":"

    .line 955
    .line 956
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 957
    .line 958
    .line 959
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 960
    .line 961
    .line 962
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v0

    .line 966
    iput-object v0, v15, LU/o;->a:Ljava/lang/String;

    .line 967
    .line 968
    iput-object v14, v15, LU/o;->b:Ljava/lang/String;

    .line 969
    .line 970
    invoke-static/range {v22 .. v22}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 971
    .line 972
    .line 973
    move-result-object v0

    .line 974
    iput-object v0, v15, LU/o;->l:Ljava/lang/String;

    .line 975
    .line 976
    sget-object v0, Li0/r;->h0:Ljava/util/regex/Pattern;

    .line 977
    .line 978
    invoke-static {v5, v0}, Li0/r;->f(Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    .line 979
    .line 980
    .line 981
    move-result v0

    .line 982
    sget-object v3, Li0/r;->i0:Ljava/util/regex/Pattern;

    .line 983
    .line 984
    invoke-static {v5, v3}, Li0/r;->f(Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    .line 985
    .line 986
    .line 987
    move-result v3

    .line 988
    if-eqz v3, :cond_25

    .line 989
    .line 990
    or-int/lit8 v0, v0, 0x2

    .line 991
    .line 992
    :cond_25
    sget-object v3, Li0/r;->g0:Ljava/util/regex/Pattern;

    .line 993
    .line 994
    invoke-static {v5, v3}, Li0/r;->f(Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    .line 995
    .line 996
    .line 997
    move-result v3

    .line 998
    if-eqz v3, :cond_26

    .line 999
    .line 1000
    or-int/lit8 v0, v0, 0x4

    .line 1001
    .line 1002
    :cond_26
    iput v0, v15, LU/o;->e:I

    .line 1003
    .line 1004
    sget-object v0, Li0/r;->e0:Ljava/util/regex/Pattern;

    .line 1005
    .line 1006
    const/4 v3, 0x0

    .line 1007
    invoke-static {v5, v0, v3, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v0

    .line 1011
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1012
    .line 1013
    .line 1014
    move-result v3

    .line 1015
    if-eqz v3, :cond_27

    .line 1016
    .line 1017
    move-object/from16 v35, v4

    .line 1018
    .line 1019
    move/from16 v3, v16

    .line 1020
    .line 1021
    goto :goto_1a

    .line 1022
    :cond_27
    sget-object v3, LX/G;->a:Ljava/lang/String;

    .line 1023
    .line 1024
    const/4 v3, -0x1

    .line 1025
    invoke-virtual {v0, v13, v3}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v0

    .line 1029
    const-string v3, "public.accessibility.describes-video"

    .line 1030
    .line 1031
    invoke-static {v0, v3}, LX/G;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1032
    .line 1033
    .line 1034
    move-result v3

    .line 1035
    if-eqz v3, :cond_28

    .line 1036
    .line 1037
    const/16 v3, 0x200

    .line 1038
    .line 1039
    :goto_18
    move-object/from16 v35, v4

    .line 1040
    .line 1041
    goto :goto_19

    .line 1042
    :cond_28
    move/from16 v3, v16

    .line 1043
    .line 1044
    goto :goto_18

    .line 1045
    :goto_19
    const-string v4, "public.accessibility.transcribes-spoken-dialog"

    .line 1046
    .line 1047
    invoke-static {v0, v4}, LX/G;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1048
    .line 1049
    .line 1050
    move-result v4

    .line 1051
    if-eqz v4, :cond_29

    .line 1052
    .line 1053
    or-int/lit16 v3, v3, 0x1000

    .line 1054
    .line 1055
    :cond_29
    const-string v4, "public.accessibility.describes-music-and-sound"

    .line 1056
    .line 1057
    invoke-static {v0, v4}, LX/G;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1058
    .line 1059
    .line 1060
    move-result v4

    .line 1061
    if-eqz v4, :cond_2a

    .line 1062
    .line 1063
    or-int/lit16 v3, v3, 0x400

    .line 1064
    .line 1065
    :cond_2a
    const-string v4, "public.easy-to-read"

    .line 1066
    .line 1067
    invoke-static {v0, v4}, LX/G;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1068
    .line 1069
    .line 1070
    move-result v0

    .line 1071
    if-eqz v0, :cond_2b

    .line 1072
    .line 1073
    or-int/lit16 v3, v3, 0x2000

    .line 1074
    .line 1075
    :cond_2b
    :goto_1a
    iput v3, v15, LU/o;->f:I

    .line 1076
    .line 1077
    sget-object v0, Li0/r;->b0:Ljava/util/regex/Pattern;

    .line 1078
    .line 1079
    const/4 v3, 0x0

    .line 1080
    invoke-static {v5, v0, v3, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v0

    .line 1084
    iput-object v0, v15, LU/o;->d:Ljava/lang/String;

    .line 1085
    .line 1086
    invoke-static {v5, v9, v3, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v0

    .line 1090
    if-nez v0, :cond_2c

    .line 1091
    .line 1092
    const/4 v0, 0x0

    .line 1093
    goto :goto_1b

    .line 1094
    :cond_2c
    invoke-static {v1, v0}, LX/a;->q(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v0

    .line 1098
    :goto_1b
    new-instance v3, LU/F;

    .line 1099
    .line 1100
    new-instance v4, Lh0/t;

    .line 1101
    .line 1102
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 1103
    .line 1104
    invoke-direct {v4, v12, v14, v1}, Lh0/t;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 1105
    .line 1106
    .line 1107
    move-object/from16 v26, v4

    .line 1108
    .line 1109
    const/4 v1, 0x1

    .line 1110
    new-array v4, v1, [LU/E;

    .line 1111
    .line 1112
    aput-object v26, v4, v16

    .line 1113
    .line 1114
    invoke-direct {v3, v4}, LU/F;-><init>([LU/E;)V

    .line 1115
    .line 1116
    .line 1117
    sget-object v1, Li0/r;->Z:Ljava/util/regex/Pattern;

    .line 1118
    .line 1119
    invoke-static {v5, v1, v11}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v1

    .line 1123
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1124
    .line 1125
    .line 1126
    move-result v4

    .line 1127
    move/from16 v26, v4

    .line 1128
    .line 1129
    sparse-switch v26, :sswitch_data_0

    .line 1130
    .line 1131
    .line 1132
    :goto_1c
    const/4 v1, -0x1

    .line 1133
    goto :goto_1d

    .line 1134
    :sswitch_0
    const-string v4, "VIDEO"

    .line 1135
    .line 1136
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1137
    .line 1138
    .line 1139
    move-result v1

    .line 1140
    if-nez v1, :cond_2d

    .line 1141
    .line 1142
    goto :goto_1c

    .line 1143
    :cond_2d
    const/4 v1, 0x3

    .line 1144
    goto :goto_1d

    .line 1145
    :sswitch_1
    const-string v4, "AUDIO"

    .line 1146
    .line 1147
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1148
    .line 1149
    .line 1150
    move-result v1

    .line 1151
    if-nez v1, :cond_2e

    .line 1152
    .line 1153
    goto :goto_1c

    .line 1154
    :cond_2e
    const/4 v1, 0x2

    .line 1155
    goto :goto_1d

    .line 1156
    :sswitch_2
    const-string v4, "CLOSED-CAPTIONS"

    .line 1157
    .line 1158
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1159
    .line 1160
    .line 1161
    move-result v1

    .line 1162
    if-nez v1, :cond_2f

    .line 1163
    .line 1164
    goto :goto_1c

    .line 1165
    :cond_2f
    const/4 v1, 0x1

    .line 1166
    goto :goto_1d

    .line 1167
    :sswitch_3
    const-string v4, "SUBTITLES"

    .line 1168
    .line 1169
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1170
    .line 1171
    .line 1172
    move-result v1

    .line 1173
    if-nez v1, :cond_30

    .line 1174
    .line 1175
    goto :goto_1c

    .line 1176
    :cond_30
    move/from16 v1, v16

    .line 1177
    .line 1178
    :goto_1d
    packed-switch v1, :pswitch_data_0

    .line 1179
    .line 1180
    .line 1181
    :goto_1e
    goto/16 :goto_24

    .line 1182
    .line 1183
    :pswitch_0
    move/from16 v1, v16

    .line 1184
    .line 1185
    :goto_1f
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1186
    .line 1187
    .line 1188
    move-result v4

    .line 1189
    if-ge v1, v4, :cond_32

    .line 1190
    .line 1191
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v4

    .line 1195
    check-cast v4, Li0/n;

    .line 1196
    .line 1197
    iget-object v5, v4, Li0/n;->c:Ljava/lang/String;

    .line 1198
    .line 1199
    invoke-virtual {v12, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1200
    .line 1201
    .line 1202
    move-result v5

    .line 1203
    if-eqz v5, :cond_31

    .line 1204
    .line 1205
    goto :goto_20

    .line 1206
    :cond_31
    add-int/lit8 v1, v1, 0x1

    .line 1207
    .line 1208
    goto :goto_1f

    .line 1209
    :cond_32
    const/4 v4, 0x0

    .line 1210
    :goto_20
    if-eqz v4, :cond_33

    .line 1211
    .line 1212
    iget-object v1, v4, Li0/n;->b:LU/p;

    .line 1213
    .line 1214
    iget-object v4, v1, LU/p;->k:Ljava/lang/String;

    .line 1215
    .line 1216
    const/4 v5, 0x2

    .line 1217
    invoke-static {v5, v4}, LX/G;->v(ILjava/lang/String;)Ljava/lang/String;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v4

    .line 1221
    iput-object v4, v15, LU/o;->j:Ljava/lang/String;

    .line 1222
    .line 1223
    invoke-static {v4}, LU/G;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v4

    .line 1227
    invoke-static {v4}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v4

    .line 1231
    iput-object v4, v15, LU/o;->m:Ljava/lang/String;

    .line 1232
    .line 1233
    iget v4, v1, LU/p;->u:I

    .line 1234
    .line 1235
    iput v4, v15, LU/o;->t:I

    .line 1236
    .line 1237
    iget v4, v1, LU/p;->v:I

    .line 1238
    .line 1239
    iput v4, v15, LU/o;->u:I

    .line 1240
    .line 1241
    iget v1, v1, LU/p;->y:F

    .line 1242
    .line 1243
    iput v1, v15, LU/o;->x:F

    .line 1244
    .line 1245
    :cond_33
    if-nez v0, :cond_34

    .line 1246
    .line 1247
    goto :goto_1e

    .line 1248
    :cond_34
    iput-object v3, v15, LU/o;->k:LU/F;

    .line 1249
    .line 1250
    new-instance v1, Li0/m;

    .line 1251
    .line 1252
    new-instance v3, LU/p;

    .line 1253
    .line 1254
    invoke-direct {v3, v15}, LU/p;-><init>(LU/o;)V

    .line 1255
    .line 1256
    .line 1257
    invoke-direct {v1, v0, v3, v14}, Li0/m;-><init>(Landroid/net/Uri;LU/p;Ljava/lang/String;)V

    .line 1258
    .line 1259
    .line 1260
    move-object/from16 v4, v34

    .line 1261
    .line 1262
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1263
    .line 1264
    .line 1265
    goto/16 :goto_24

    .line 1266
    .line 1267
    :pswitch_1
    move/from16 v1, v16

    .line 1268
    .line 1269
    :goto_21
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1270
    .line 1271
    .line 1272
    move-result v4

    .line 1273
    if-ge v1, v4, :cond_36

    .line 1274
    .line 1275
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1276
    .line 1277
    .line 1278
    move-result-object v4

    .line 1279
    check-cast v4, Li0/n;

    .line 1280
    .line 1281
    move/from16 v26, v1

    .line 1282
    .line 1283
    iget-object v1, v4, Li0/n;->d:Ljava/lang/String;

    .line 1284
    .line 1285
    invoke-virtual {v12, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1286
    .line 1287
    .line 1288
    move-result v1

    .line 1289
    if-eqz v1, :cond_35

    .line 1290
    .line 1291
    goto :goto_22

    .line 1292
    :cond_35
    add-int/lit8 v1, v26, 0x1

    .line 1293
    .line 1294
    goto :goto_21

    .line 1295
    :cond_36
    const/4 v4, 0x0

    .line 1296
    :goto_22
    if-eqz v4, :cond_37

    .line 1297
    .line 1298
    iget-object v1, v4, Li0/n;->b:LU/p;

    .line 1299
    .line 1300
    iget-object v1, v1, LU/p;->k:Ljava/lang/String;

    .line 1301
    .line 1302
    const/4 v12, 0x1

    .line 1303
    invoke-static {v12, v1}, LX/G;->v(ILjava/lang/String;)Ljava/lang/String;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v1

    .line 1307
    iput-object v1, v15, LU/o;->j:Ljava/lang/String;

    .line 1308
    .line 1309
    invoke-static {v1}, LU/G;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1310
    .line 1311
    .line 1312
    move-result-object v1

    .line 1313
    goto :goto_23

    .line 1314
    :cond_37
    const/4 v1, 0x0

    .line 1315
    :goto_23
    sget-object v12, Li0/r;->s:Ljava/util/regex/Pattern;

    .line 1316
    .line 1317
    move-object/from16 v26, v4

    .line 1318
    .line 1319
    const/4 v4, 0x0

    .line 1320
    invoke-static {v5, v12, v4, v11}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 1321
    .line 1322
    .line 1323
    move-result-object v5

    .line 1324
    if-eqz v5, :cond_38

    .line 1325
    .line 1326
    sget-object v12, LX/G;->a:Ljava/lang/String;

    .line 1327
    .line 1328
    const/4 v12, 0x2

    .line 1329
    invoke-virtual {v5, v7, v12}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 1330
    .line 1331
    .line 1332
    move-result-object v20

    .line 1333
    aget-object v12, v20, v16

    .line 1334
    .line 1335
    invoke-static {v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1336
    .line 1337
    .line 1338
    move-result v12

    .line 1339
    iput v12, v15, LU/o;->E:I

    .line 1340
    .line 1341
    const-string v12, "audio/eac3"

    .line 1342
    .line 1343
    invoke-virtual {v12, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1344
    .line 1345
    .line 1346
    move-result v12

    .line 1347
    if-eqz v12, :cond_38

    .line 1348
    .line 1349
    const-string v12, "/JOC"

    .line 1350
    .line 1351
    invoke-virtual {v5, v12}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1352
    .line 1353
    .line 1354
    move-result v5

    .line 1355
    if-eqz v5, :cond_38

    .line 1356
    .line 1357
    const-string v1, "ec+3"

    .line 1358
    .line 1359
    iput-object v1, v15, LU/o;->j:Ljava/lang/String;

    .line 1360
    .line 1361
    const-string v1, "audio/eac3-joc"

    .line 1362
    .line 1363
    :cond_38
    invoke-static {v1}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1364
    .line 1365
    .line 1366
    move-result-object v1

    .line 1367
    iput-object v1, v15, LU/o;->m:Ljava/lang/String;

    .line 1368
    .line 1369
    if-eqz v0, :cond_39

    .line 1370
    .line 1371
    iput-object v3, v15, LU/o;->k:LU/F;

    .line 1372
    .line 1373
    new-instance v1, Li0/m;

    .line 1374
    .line 1375
    new-instance v3, LU/p;

    .line 1376
    .line 1377
    invoke-direct {v3, v15}, LU/p;-><init>(LU/o;)V

    .line 1378
    .line 1379
    .line 1380
    invoke-direct {v1, v0, v3, v14}, Li0/m;-><init>(Landroid/net/Uri;LU/p;Ljava/lang/String;)V

    .line 1381
    .line 1382
    .line 1383
    move-object/from16 v0, v33

    .line 1384
    .line 1385
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1386
    .line 1387
    .line 1388
    goto :goto_24

    .line 1389
    :cond_39
    move-object/from16 v0, v33

    .line 1390
    .line 1391
    if-eqz v26, :cond_3c

    .line 1392
    .line 1393
    new-instance v1, LU/p;

    .line 1394
    .line 1395
    invoke-direct {v1, v15}, LU/p;-><init>(LU/o;)V

    .line 1396
    .line 1397
    .line 1398
    move-object/from16 v33, v0

    .line 1399
    .line 1400
    move-object v8, v1

    .line 1401
    :goto_24
    move-object/from16 v0, v32

    .line 1402
    .line 1403
    const/16 v21, 0x1

    .line 1404
    .line 1405
    goto/16 :goto_29

    .line 1406
    .line 1407
    :pswitch_2
    move-object/from16 v0, v33

    .line 1408
    .line 1409
    const/4 v4, 0x0

    .line 1410
    sget-object v1, Li0/r;->f0:Ljava/util/regex/Pattern;

    .line 1411
    .line 1412
    invoke-static {v5, v1, v11}, Li0/r;->j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 1413
    .line 1414
    .line 1415
    move-result-object v1

    .line 1416
    const-string v3, "CC"

    .line 1417
    .line 1418
    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1419
    .line 1420
    .line 1421
    move-result v3

    .line 1422
    if-eqz v3, :cond_3a

    .line 1423
    .line 1424
    const/4 v5, 0x2

    .line 1425
    invoke-virtual {v1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v1

    .line 1429
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1430
    .line 1431
    .line 1432
    move-result v1

    .line 1433
    const-string v3, "application/cea-608"

    .line 1434
    .line 1435
    goto :goto_25

    .line 1436
    :cond_3a
    const/4 v5, 0x2

    .line 1437
    const/4 v3, 0x7

    .line 1438
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 1439
    .line 1440
    .line 1441
    move-result-object v1

    .line 1442
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1443
    .line 1444
    .line 1445
    move-result v1

    .line 1446
    const-string v3, "application/cea-708"

    .line 1447
    .line 1448
    :goto_25
    if-nez v6, :cond_3b

    .line 1449
    .line 1450
    new-instance v6, Ljava/util/ArrayList;

    .line 1451
    .line 1452
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 1453
    .line 1454
    .line 1455
    :cond_3b
    invoke-static {v3}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v3

    .line 1459
    iput-object v3, v15, LU/o;->m:Ljava/lang/String;

    .line 1460
    .line 1461
    iput v1, v15, LU/o;->J:I

    .line 1462
    .line 1463
    new-instance v1, LU/p;

    .line 1464
    .line 1465
    invoke-direct {v1, v15}, LU/p;-><init>(LU/o;)V

    .line 1466
    .line 1467
    .line 1468
    invoke-interface {v6, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1469
    .line 1470
    .line 1471
    :cond_3c
    move-object/from16 v33, v0

    .line 1472
    .line 1473
    goto :goto_24

    .line 1474
    :pswitch_3
    const/16 v21, 0x1

    .line 1475
    .line 1476
    move/from16 v1, v16

    .line 1477
    .line 1478
    :goto_26
    const/4 v5, 0x2

    .line 1479
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1480
    .line 1481
    .line 1482
    move-result v4

    .line 1483
    if-ge v1, v4, :cond_3e

    .line 1484
    .line 1485
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1486
    .line 1487
    .line 1488
    move-result-object v4

    .line 1489
    check-cast v4, Li0/n;

    .line 1490
    .line 1491
    iget-object v5, v4, Li0/n;->e:Ljava/lang/String;

    .line 1492
    .line 1493
    invoke-virtual {v12, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1494
    .line 1495
    .line 1496
    move-result v5

    .line 1497
    if-eqz v5, :cond_3d

    .line 1498
    .line 1499
    goto :goto_27

    .line 1500
    :cond_3d
    add-int/lit8 v1, v1, 0x1

    .line 1501
    .line 1502
    goto :goto_26

    .line 1503
    :cond_3e
    const/4 v4, 0x0

    .line 1504
    :goto_27
    if-eqz v4, :cond_3f

    .line 1505
    .line 1506
    iget-object v1, v4, Li0/n;->b:LU/p;

    .line 1507
    .line 1508
    iget-object v1, v1, LU/p;->k:Ljava/lang/String;

    .line 1509
    .line 1510
    const/4 v4, 0x3

    .line 1511
    invoke-static {v4, v1}, LX/G;->v(ILjava/lang/String;)Ljava/lang/String;

    .line 1512
    .line 1513
    .line 1514
    move-result-object v1

    .line 1515
    iput-object v1, v15, LU/o;->j:Ljava/lang/String;

    .line 1516
    .line 1517
    invoke-static {v1}, LU/G;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1518
    .line 1519
    .line 1520
    move-result-object v1

    .line 1521
    goto :goto_28

    .line 1522
    :cond_3f
    const/4 v1, 0x0

    .line 1523
    :goto_28
    if-nez v1, :cond_40

    .line 1524
    .line 1525
    const-string v1, "text/vtt"

    .line 1526
    .line 1527
    :cond_40
    invoke-static {v1}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1528
    .line 1529
    .line 1530
    move-result-object v1

    .line 1531
    iput-object v1, v15, LU/o;->m:Ljava/lang/String;

    .line 1532
    .line 1533
    iput-object v3, v15, LU/o;->k:LU/F;

    .line 1534
    .line 1535
    if-eqz v0, :cond_41

    .line 1536
    .line 1537
    new-instance v1, Li0/m;

    .line 1538
    .line 1539
    new-instance v3, LU/p;

    .line 1540
    .line 1541
    invoke-direct {v3, v15}, LU/p;-><init>(LU/o;)V

    .line 1542
    .line 1543
    .line 1544
    invoke-direct {v1, v0, v3, v14}, Li0/m;-><init>(Landroid/net/Uri;LU/p;Ljava/lang/String;)V

    .line 1545
    .line 1546
    .line 1547
    move-object/from16 v0, v32

    .line 1548
    .line 1549
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1550
    .line 1551
    .line 1552
    goto :goto_29

    .line 1553
    :cond_41
    move-object/from16 v0, v32

    .line 1554
    .line 1555
    const-string v1, "HlsPlaylistParser"

    .line 1556
    .line 1557
    const-string v3, "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping"

    .line 1558
    .line 1559
    invoke-static {v1, v3}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 1560
    .line 1561
    .line 1562
    :goto_29
    add-int/lit8 v1, v25, 0x1

    .line 1563
    .line 1564
    move-object/from16 v3, p0

    .line 1565
    .line 1566
    move-object/from16 v32, v0

    .line 1567
    .line 1568
    move v0, v1

    .line 1569
    move-object/from16 v1, p1

    .line 1570
    .line 1571
    goto/16 :goto_17

    .line 1572
    .line 1573
    :cond_42
    move-object/from16 p0, v3

    .line 1574
    .line 1575
    move-object/from16 v0, v32

    .line 1576
    .line 1577
    if-eqz v18, :cond_43

    .line 1578
    .line 1579
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 1580
    .line 1581
    :cond_43
    move-object/from16 v32, v0

    .line 1582
    .line 1583
    move-object v9, v6

    .line 1584
    new-instance v0, Li0/o;

    .line 1585
    .line 1586
    move-object/from16 v3, p0

    .line 1587
    .line 1588
    move-object/from16 v1, p1

    .line 1589
    .line 1590
    move-object/from16 v7, v17

    .line 1591
    .line 1592
    move/from16 v10, v19

    .line 1593
    .line 1594
    move-object/from16 v2, v23

    .line 1595
    .line 1596
    move-object/from16 v12, v24

    .line 1597
    .line 1598
    move-object/from16 v6, v32

    .line 1599
    .line 1600
    move-object/from16 v5, v33

    .line 1601
    .line 1602
    move-object/from16 v4, v34

    .line 1603
    .line 1604
    invoke-direct/range {v0 .. v12}, Li0/o;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LU/p;Ljava/util/List;ZLjava/util/Map;Ljava/util/List;)V

    .line 1605
    .line 1606
    .line 1607
    return-object v0

    .line 1608
    nop

    .line 1609
    :sswitch_data_0
    .sparse-switch
        -0x392db8c5 -> :sswitch_3
        -0x13dc6572 -> :sswitch_2
        0x3bba3b6 -> :sswitch_1
        0x4de1c5b -> :sswitch_0
    .end sparse-switch

    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static f(Ljava/lang/String;Ljava/util/regex/Pattern;)Z
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string p1, "YES"

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public static g(Ljava/lang/String;Ljava/util/regex/Pattern;D)D
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    return-wide p0

    .line 24
    :cond_0
    return-wide p2
.end method

.method public static h(Ljava/lang/String;Ljava/util/regex/Pattern;)J
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    return-wide p0

    .line 24
    :cond_0
    const-wide/16 p0, -0x1

    .line 25
    .line 26
    return-wide p0
.end method

.method public static i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-interface {p3}, Ljava/util/Map;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_2

    .line 24
    .line 25
    if-nez p2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {p2, p3}, Li0/r;->k(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_2
    :goto_0
    return-object p2
.end method

.method public static j(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0, p2}, Li0/r;->i(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p2

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    return-object p2

    .line 9
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v1, "Couldn\'t match "

    .line 12
    .line 13
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/util/regex/Pattern;->pattern()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p1, " in "

    .line 24
    .line 25
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0, v0}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    throw p0
.end method

.method public static k(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Li0/r;->H0:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 10
    .line 11
    .line 12
    :cond_0
    :goto_0
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {p0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v1}, Ljava/util/regex/Matcher;->quoteReplacement(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p0, v0, v1}, Ljava/util/regex/Matcher;->appendReplacement(Ljava/lang/StringBuffer;Ljava/lang/String;)Ljava/util/regex/Matcher;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->appendTail(Ljava/lang/StringBuffer;)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method


# virtual methods
.method public final q(Landroid/net/Uri;LZ/j;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, Ljava/io/BufferedReader;

    .line 2
    .line 3
    new-instance v1, Ljava/io/InputStreamReader;

    .line 4
    .line 5
    invoke-direct {v1, p2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 9
    .line 10
    .line 11
    new-instance p2, Ljava/util/ArrayDeque;

    .line 12
    .line 13
    invoke-direct {p2}, Ljava/util/ArrayDeque;-><init>()V

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/16 v2, 0xef

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/16 v2, 0xbb

    .line 30
    .line 31
    if-ne v1, v2, :cond_6

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/16 v2, 0xbf

    .line 38
    .line 39
    if-eq v1, v2, :cond_0

    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_0
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    :cond_1
    :goto_0
    const/4 v2, -0x1

    .line 47
    if-eq v1, v2, :cond_2

    .line 48
    .line 49
    invoke-static {v1}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move v4, v3

    .line 61
    :goto_1
    const/4 v5, 0x7

    .line 62
    if-ge v4, v5, :cond_4

    .line 63
    .line 64
    const-string v5, "#EXTM3U"

    .line 65
    .line 66
    invoke-virtual {v5, v4}, Ljava/lang/String;->charAt(I)C

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    if-eq v1, v5, :cond_3

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    add-int/lit8 v4, v4, 0x1

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_4
    :goto_2
    if-eq v1, v2, :cond_5

    .line 81
    .line 82
    invoke-static {v1}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_5

    .line 87
    .line 88
    invoke-static {v1}, LX/G;->J(I)Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-nez v3, :cond_5

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    goto :goto_2

    .line 99
    :cond_5
    invoke-static {v1}, LX/G;->J(I)Z

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    :cond_6
    :goto_3
    const/4 v1, 0x0

    .line 104
    if-eqz v3, :cond_c

    .line 105
    .line 106
    :goto_4
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    if-eqz v2, :cond_b

    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-eqz v3, :cond_7

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_7
    const-string v3, "#EXT-X-STREAM-INF"

    .line 124
    .line 125
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-eqz v3, :cond_8

    .line 130
    .line 131
    invoke-virtual {p2, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    new-instance v1, LC1/i;

    .line 135
    .line 136
    invoke-direct {v1, p2, v0}, LC1/i;-><init>(Ljava/util/ArrayDeque;Ljava/io/BufferedReader;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-static {v1, p1}, Li0/r;->e(LC1/i;Ljava/lang/String;)Li0/o;

    .line 144
    .line 145
    .line 146
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 147
    invoke-static {v0}, LX/G;->h(Ljava/io/Closeable;)V

    .line 148
    .line 149
    .line 150
    return-object p1

    .line 151
    :catchall_0
    move-exception p1

    .line 152
    goto :goto_6

    .line 153
    :cond_8
    :try_start_1
    const-string v3, "#EXT-X-TARGETDURATION"

    .line 154
    .line 155
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-nez v3, :cond_a

    .line 160
    .line 161
    const-string v3, "#EXT-X-MEDIA-SEQUENCE"

    .line 162
    .line 163
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 164
    .line 165
    .line 166
    move-result v3

    .line 167
    if-nez v3, :cond_a

    .line 168
    .line 169
    const-string v3, "#EXTINF"

    .line 170
    .line 171
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    if-nez v3, :cond_a

    .line 176
    .line 177
    const-string v3, "#EXT-X-KEY"

    .line 178
    .line 179
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    if-nez v3, :cond_a

    .line 184
    .line 185
    const-string v3, "#EXT-X-BYTERANGE"

    .line 186
    .line 187
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    if-nez v3, :cond_a

    .line 192
    .line 193
    const-string v3, "#EXT-X-DISCONTINUITY"

    .line 194
    .line 195
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    if-nez v3, :cond_a

    .line 200
    .line 201
    const-string v3, "#EXT-X-DISCONTINUITY-SEQUENCE"

    .line 202
    .line 203
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v3

    .line 207
    if-nez v3, :cond_a

    .line 208
    .line 209
    const-string v3, "#EXT-X-ENDLIST"

    .line 210
    .line 211
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    if-eqz v3, :cond_9

    .line 216
    .line 217
    goto :goto_5

    .line 218
    :cond_9
    invoke-virtual {p2, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    goto :goto_4

    .line 222
    :cond_a
    :goto_5
    invoke-virtual {p2, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    iget-object v1, p0, Li0/r;->k:Li0/o;

    .line 226
    .line 227
    iget-object v2, p0, Li0/r;->l:Li0/l;

    .line 228
    .line 229
    new-instance v3, LC1/i;

    .line 230
    .line 231
    invoke-direct {v3, p2, v0}, LC1/i;-><init>(Ljava/util/ArrayDeque;Ljava/io/BufferedReader;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-static {v1, v2, v3, p1}, Li0/r;->d(Li0/o;Li0/l;LC1/i;Ljava/lang/String;)Li0/l;

    .line 239
    .line 240
    .line 241
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 242
    invoke-static {v0}, LX/G;->h(Ljava/io/Closeable;)V

    .line 243
    .line 244
    .line 245
    return-object p1

    .line 246
    :cond_b
    invoke-static {v0}, LX/G;->h(Ljava/io/Closeable;)V

    .line 247
    .line 248
    .line 249
    const-string p1, "Failed to parse the playlist, could not identify any tags."

    .line 250
    .line 251
    invoke-static {p1, v1}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    throw p1

    .line 256
    :cond_c
    :try_start_2
    const-string p1, "Input does not start with the #EXTM3U header."

    .line 257
    .line 258
    invoke-static {p1, v1}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 263
    :goto_6
    invoke-static {v0}, LX/G;->h(Ljava/io/Closeable;)V

    .line 264
    .line 265
    .line 266
    throw p1
.end method
