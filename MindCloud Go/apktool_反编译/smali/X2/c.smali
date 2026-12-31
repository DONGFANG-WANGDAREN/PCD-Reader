.class public final LX2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv3/b;


# static fields
.field public static y:J = 0x1L

.field public static final z:Ljava/util/HashMap;


# instance fields
.field public final a:Lio/flutter/embedding/engine/FlutterJNI;

.field public final b:Lio/flutter/embedding/engine/renderer/j;

.field public final c:LY2/b;

.field public final d:LX2/d;

.field public final e:Li3/a;

.field public final f:LC1/i;

.field public final g:Lg3/c;

.field public final h:La3/b;

.field public final i:Lg3/a;

.field public final j:Lg3/a;

.field public final k:Lg3/k;

.field public final l:Ld2/j;

.field public final m:La3/b;

.field public final n:La3/b;

.field public final o:Lg3/m;

.field public final p:La3/b;

.field public final q:Lg3/b;

.field public final r:Ld2/j;

.field public final s:Lio/flutter/plugin/platform/s;

.field public final t:Lio/flutter/plugin/platform/r;

.field public final u:Ld2/j;

.field public final v:Ljava/util/HashSet;

.field public final w:J

.field public final x:LX2/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LX2/c;->z:Ljava/util/HashMap;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/flutter/embedding/engine/FlutterJNI;Lio/flutter/plugin/platform/s;ZZ)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LX2/c;->v:Ljava/util/HashSet;

    .line 10
    .line 11
    new-instance v0, LX2/a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LX2/a;-><init>(LX2/c;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LX2/c;->x:LX2/a;

    .line 17
    .line 18
    sget-wide v0, LX2/c;->y:J

    .line 19
    .line 20
    const-wide/16 v2, 0x1

    .line 21
    .line 22
    add-long/2addr v2, v0

    .line 23
    sput-wide v2, LX2/c;->y:J

    .line 24
    .line 25
    iput-wide v0, p0, LX2/c;->w:J

    .line 26
    .line 27
    sget-object v2, LX2/c;->z:Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v2, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 46
    .line 47
    .line 48
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    goto :goto_0

    .line 50
    :catch_0
    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :goto_0
    invoke-static {}, LC1/i;->O()LC1/i;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-nez p2, :cond_0

    .line 59
    .line 60
    iget-object p2, v1, LC1/i;->m:Ljava/lang/Object;

    .line 61
    .line 62
    new-instance p2, Lio/flutter/embedding/engine/FlutterJNI;

    .line 63
    .line 64
    invoke-direct {p2}, Lio/flutter/embedding/engine/FlutterJNI;-><init>()V

    .line 65
    .line 66
    .line 67
    :cond_0
    iput-object p2, p0, LX2/c;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 68
    .line 69
    new-instance v2, LY2/b;

    .line 70
    .line 71
    iget-wide v3, p0, LX2/c;->w:J

    .line 72
    .line 73
    invoke-direct {v2, p2, v0, v3, v4}, LY2/b;-><init>(Lio/flutter/embedding/engine/FlutterJNI;Landroid/content/res/AssetManager;J)V

    .line 74
    .line 75
    .line 76
    iput-object v2, p0, LX2/c;->c:LY2/b;

    .line 77
    .line 78
    iget-object v0, v2, LY2/b;->n:LY2/i;

    .line 79
    .line 80
    invoke-virtual {p2, v0}, Lio/flutter/embedding/engine/FlutterJNI;->setPlatformMessageHandler(LY2/j;)V

    .line 81
    .line 82
    .line 83
    invoke-static {}, LC1/i;->O()LC1/i;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    new-instance v0, LC1/i;

    .line 91
    .line 92
    invoke-direct {v0, v2, p2}, LC1/i;-><init>(LY2/b;Lio/flutter/embedding/engine/FlutterJNI;)V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, LX2/c;->f:LC1/i;

    .line 96
    .line 97
    new-instance v0, LL1/g;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 100
    .line 101
    .line 102
    new-instance v3, La3/b;

    .line 103
    .line 104
    const/16 v4, 0xe

    .line 105
    .line 106
    invoke-direct {v3, v4, v0}, La3/b;-><init>(ILjava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    new-instance v0, Lh3/p;

    .line 110
    .line 111
    const-string v4, "flutter/deferredcomponent"

    .line 112
    .line 113
    sget-object v5, Lh3/v;->b:Lh3/v;

    .line 114
    .line 115
    invoke-direct {v0, v2, v4, v5}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;Lh3/q;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v3}, Lh3/p;->b(Lh3/n;)V

    .line 119
    .line 120
    .line 121
    invoke-static {}, LC1/i;->O()LC1/i;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    new-instance v0, Ljava/util/HashMap;

    .line 129
    .line 130
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 131
    .line 132
    .line 133
    new-instance v0, Lg3/c;

    .line 134
    .line 135
    invoke-direct {v0, v2}, Lg3/c;-><init>(LY2/b;)V

    .line 136
    .line 137
    .line 138
    iput-object v0, p0, LX2/c;->g:Lg3/c;

    .line 139
    .line 140
    new-instance v0, Ld2/j;

    .line 141
    .line 142
    const/16 v3, 0xa

    .line 143
    .line 144
    invoke-direct {v0, v2, v3}, Ld2/j;-><init>(LY2/b;I)V

    .line 145
    .line 146
    .line 147
    new-instance v3, La3/b;

    .line 148
    .line 149
    const/16 v4, 0x12

    .line 150
    .line 151
    invoke-direct {v3, v2, v4}, La3/b;-><init>(LY2/b;I)V

    .line 152
    .line 153
    .line 154
    iput-object v3, p0, LX2/c;->h:La3/b;

    .line 155
    .line 156
    new-instance v3, Lg3/a;

    .line 157
    .line 158
    const/4 v4, 0x1

    .line 159
    invoke-direct {v3, v2, v4}, Lg3/a;-><init>(LY2/b;I)V

    .line 160
    .line 161
    .line 162
    iput-object v3, p0, LX2/c;->i:Lg3/a;

    .line 163
    .line 164
    new-instance v3, Lg3/a;

    .line 165
    .line 166
    const/4 v4, 0x0

    .line 167
    invoke-direct {v3, v2, v4}, Lg3/a;-><init>(LY2/b;I)V

    .line 168
    .line 169
    .line 170
    iput-object v3, p0, LX2/c;->j:Lg3/a;

    .line 171
    .line 172
    new-instance v3, Ld2/j;

    .line 173
    .line 174
    const/16 v4, 0xb

    .line 175
    .line 176
    invoke-direct {v3, v2, v4}, Ld2/j;-><init>(LY2/b;I)V

    .line 177
    .line 178
    .line 179
    iput-object v3, p0, LX2/c;->l:Ld2/j;

    .line 180
    .line 181
    new-instance v3, Ld2/j;

    .line 182
    .line 183
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    invoke-direct {v3, v2, v4}, Ld2/j;-><init>(LY2/b;Landroid/content/pm/PackageManager;)V

    .line 188
    .line 189
    .line 190
    new-instance v4, Lg3/k;

    .line 191
    .line 192
    invoke-direct {v4, v2, p5}, Lg3/k;-><init>(LY2/b;Z)V

    .line 193
    .line 194
    .line 195
    iput-object v4, p0, LX2/c;->k:Lg3/k;

    .line 196
    .line 197
    new-instance p5, La3/b;

    .line 198
    .line 199
    const/16 v4, 0x19

    .line 200
    .line 201
    invoke-direct {p5, v2, v4}, La3/b;-><init>(LY2/b;I)V

    .line 202
    .line 203
    .line 204
    iput-object p5, p0, LX2/c;->m:La3/b;

    .line 205
    .line 206
    new-instance p5, La3/b;

    .line 207
    .line 208
    const/16 v4, 0x1b

    .line 209
    .line 210
    invoke-direct {p5, v2, v4}, La3/b;-><init>(LY2/b;I)V

    .line 211
    .line 212
    .line 213
    iput-object p5, p0, LX2/c;->n:La3/b;

    .line 214
    .line 215
    new-instance p5, Lg3/m;

    .line 216
    .line 217
    invoke-direct {p5, v2}, Lg3/m;-><init>(LY2/b;)V

    .line 218
    .line 219
    .line 220
    iput-object p5, p0, LX2/c;->o:Lg3/m;

    .line 221
    .line 222
    new-instance v4, La3/b;

    .line 223
    .line 224
    const/16 v5, 0x1d

    .line 225
    .line 226
    invoke-direct {v4, v2, v5}, La3/b;-><init>(LY2/b;I)V

    .line 227
    .line 228
    .line 229
    iput-object v4, p0, LX2/c;->p:La3/b;

    .line 230
    .line 231
    new-instance v4, Lg3/b;

    .line 232
    .line 233
    invoke-direct {v4, v2}, Lg3/b;-><init>(LY2/b;)V

    .line 234
    .line 235
    .line 236
    iput-object v4, p0, LX2/c;->q:Lg3/b;

    .line 237
    .line 238
    new-instance v4, Ld2/j;

    .line 239
    .line 240
    const/16 v5, 0x10

    .line 241
    .line 242
    invoke-direct {v4, v2, v5}, Ld2/j;-><init>(LY2/b;I)V

    .line 243
    .line 244
    .line 245
    iput-object v4, p0, LX2/c;->r:Ld2/j;

    .line 246
    .line 247
    new-instance v2, Li3/a;

    .line 248
    .line 249
    invoke-direct {v2, p1, v0}, Li3/a;-><init>(Landroid/content/Context;Ld2/j;)V

    .line 250
    .line 251
    .line 252
    iput-object v2, p0, LX2/c;->e:Li3/a;

    .line 253
    .line 254
    iget-object v0, v1, LC1/i;->l:Ljava/lang/Object;

    .line 255
    .line 256
    check-cast v0, Lb3/c;

    .line 257
    .line 258
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 259
    .line 260
    .line 261
    move-result v4

    .line 262
    const/4 v5, 0x0

    .line 263
    if-nez v4, :cond_1

    .line 264
    .line 265
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    invoke-virtual {v0, v4}, Lb3/c;->e(Landroid/content/Context;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v0, p1, v5}, Lb3/c;->a(Landroid/content/Context;[Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    :cond_1
    new-instance v4, Lio/flutter/plugin/platform/r;

    .line 276
    .line 277
    invoke-direct {v4}, Lio/flutter/plugin/platform/r;-><init>()V

    .line 278
    .line 279
    .line 280
    iget-object v6, p3, Lio/flutter/plugin/platform/s;->k:Lio/flutter/plugin/platform/o;

    .line 281
    .line 282
    iput-object v6, v4, Lio/flutter/plugin/platform/r;->k:Lio/flutter/plugin/platform/o;

    .line 283
    .line 284
    iput-object p2, v4, Lio/flutter/plugin/platform/r;->o:Lio/flutter/embedding/engine/FlutterJNI;

    .line 285
    .line 286
    iput-object p2, p3, Lio/flutter/plugin/platform/s;->o:Lio/flutter/embedding/engine/FlutterJNI;

    .line 287
    .line 288
    iget-object v6, p0, LX2/c;->x:LX2/a;

    .line 289
    .line 290
    invoke-virtual {p2, v6}, Lio/flutter/embedding/engine/FlutterJNI;->addEngineLifecycleListener(LX2/b;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {p2, p3}, Lio/flutter/embedding/engine/FlutterJNI;->setPlatformViewsController(Lio/flutter/plugin/platform/s;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {p2, v4}, Lio/flutter/embedding/engine/FlutterJNI;->setPlatformViewsController2(Lio/flutter/plugin/platform/r;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {p2, v2}, Lio/flutter/embedding/engine/FlutterJNI;->setLocalizationPlugin(Li3/a;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 303
    .line 304
    .line 305
    invoke-virtual {p2, v5}, Lio/flutter/embedding/engine/FlutterJNI;->setDeferredComponentManager(LZ2/a;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {p2, p5}, Lio/flutter/embedding/engine/FlutterJNI;->setSettingsChannel(Lg3/m;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 312
    .line 313
    .line 314
    move-result p5

    .line 315
    if-nez p5, :cond_3

    .line 316
    .line 317
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->attachToNative()V

    .line 318
    .line 319
    .line 320
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 321
    .line 322
    .line 323
    move-result p5

    .line 324
    if-eqz p5, :cond_2

    .line 325
    .line 326
    goto :goto_1

    .line 327
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 328
    .line 329
    const-string p2, "FlutterEngine failed to attach to its native Object reference."

    .line 330
    .line 331
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    throw p1

    .line 335
    :cond_3
    :goto_1
    new-instance p5, Lio/flutter/embedding/engine/renderer/j;

    .line 336
    .line 337
    invoke-direct {p5, p2}, Lio/flutter/embedding/engine/renderer/j;-><init>(Lio/flutter/embedding/engine/FlutterJNI;)V

    .line 338
    .line 339
    .line 340
    iput-object p5, p0, LX2/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 341
    .line 342
    iput-object p3, p0, LX2/c;->s:Lio/flutter/plugin/platform/s;

    .line 343
    .line 344
    iput-object v4, p0, LX2/c;->t:Lio/flutter/plugin/platform/r;

    .line 345
    .line 346
    new-instance p2, Ld2/j;

    .line 347
    .line 348
    const/16 p5, 0x18

    .line 349
    .line 350
    const/4 v1, 0x0

    .line 351
    invoke-direct {p2, p5, v1}, Ld2/j;-><init>(IZ)V

    .line 352
    .line 353
    .line 354
    iput-object p3, p2, Ld2/j;->l:Ljava/lang/Object;

    .line 355
    .line 356
    iput-object v4, p2, Ld2/j;->m:Ljava/lang/Object;

    .line 357
    .line 358
    iput-object p2, p0, LX2/c;->u:Ld2/j;

    .line 359
    .line 360
    new-instance p2, LX2/d;

    .line 361
    .line 362
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 363
    .line 364
    .line 365
    move-result-object p3

    .line 366
    invoke-direct {p2, p3, p0, v0}, LX2/d;-><init>(Landroid/content/Context;LX2/c;Lb3/c;)V

    .line 367
    .line 368
    .line 369
    iput-object p2, p0, LX2/c;->d:LX2/d;

    .line 370
    .line 371
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 372
    .line 373
    .line 374
    move-result-object p3

    .line 375
    invoke-virtual {p3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 376
    .line 377
    .line 378
    move-result-object p3

    .line 379
    invoke-virtual {v2, p3}, Li3/a;->b(Landroid/content/res/Configuration;)V

    .line 380
    .line 381
    .line 382
    if-eqz p4, :cond_4

    .line 383
    .line 384
    iget-object p3, v0, Lb3/c;->e:Ljava/lang/Object;

    .line 385
    .line 386
    check-cast p3, LC1/i;

    .line 387
    .line 388
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    invoke-static {p0}, LV/i;->A(LX2/c;)V

    .line 392
    .line 393
    .line 394
    :cond_4
    invoke-static {p1, p0}, Lv3/d;->a(Landroid/content/Context;Lv3/b;)V

    .line 395
    .line 396
    .line 397
    new-instance p1, Lk3/a;

    .line 398
    .line 399
    invoke-direct {p1, v3}, Lk3/a;-><init>(Ld2/j;)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {p2, p1}, LX2/d;->a(Ld3/b;)V

    .line 403
    .line 404
    .line 405
    return-void
.end method
