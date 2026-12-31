.class public LI1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;
.implements Le3/a;
.implements Lh3/n;
.implements Lh3/h;
.implements Lh3/s;


# instance fields
.field public final A:Ljava/util/ArrayList;

.field public k:Lh3/p;

.field public l:LC1/i;

.field public m:Landroid/net/Network;

.field public n:Landroid/net/wifi/WifiManager;

.field public o:Landroid/content/Context;

.field public p:LT2/d;

.field public q:Landroid/app/Activity;

.field public r:LI1/f;

.field public s:Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;

.field public t:LT2/b;

.field public u:LI1/d;

.field public v:Ljava/util/ArrayList;

.field public final w:Ljava/util/ArrayList;

.field public final x:Ljava/util/ArrayList;

.field public y:Z

.field public z:LM2/f;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LT2/b;->l:LT2/b;

    .line 5
    .line 6
    iput-object v0, p0, LI1/j;->t:LT2/b;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LI1/j;->w:Ljava/util/ArrayList;

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LI1/j;->x:Ljava/util/ArrayList;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, LI1/j;->y:Z

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, LI1/j;->z:LM2/f;

    .line 27
    .line 28
    new-instance v0, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, LI1/j;->A:Ljava/util/ArrayList;

    .line 34
    .line 35
    return-void
.end method

.method public static d(LI1/j;Lh3/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)V
    .locals 5

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v2, 0x1d

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    const/4 v4, 0x0

    .line 16
    if-ge v1, v2, :cond_7

    .line 17
    .line 18
    invoke-static {p2, p3, p4, p5, p8}, LI1/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Landroid/net/wifi/WifiConfiguration;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p0, p2}, LI1/j;->h(Landroid/net/wifi/WifiConfiguration;)I

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    const/4 p4, -0x1

    .line 27
    if-ne p3, p4, :cond_0

    .line 28
    .line 29
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_0
    if-eqz p6, :cond_1

    .line 33
    .line 34
    invoke-virtual {p6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 35
    .line 36
    .line 37
    move-result p5

    .line 38
    if-eqz p5, :cond_1

    .line 39
    .line 40
    iget-object p5, p0, LI1/j;->w:Ljava/util/ArrayList;

    .line 41
    .line 42
    iget-object p2, p2, Landroid/net/wifi/WifiConfiguration;->SSID:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p5, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object p2, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/net/wifi/WifiManager;->disconnect()Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-nez p2, :cond_2

    .line 54
    .line 55
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_2
    iget-object p2, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 59
    .line 60
    invoke-virtual {p2, p3, v3}, Landroid/net/wifi/WifiManager;->enableNetwork(IZ)Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-nez p2, :cond_3

    .line 65
    .line 66
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_3
    move p2, v4

    .line 70
    :goto_0
    const/16 p5, 0x14

    .line 71
    .line 72
    if-ge p2, p5, :cond_6

    .line 73
    .line 74
    iget-object p5, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 75
    .line 76
    invoke-virtual {p5}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    .line 77
    .line 78
    .line 79
    move-result-object p5

    .line 80
    invoke-virtual {p5}, Landroid/net/wifi/WifiInfo;->getNetworkId()I

    .line 81
    .line 82
    .line 83
    move-result p6

    .line 84
    invoke-virtual {p5}, Landroid/net/wifi/WifiInfo;->getSupplicantState()Landroid/net/wifi/SupplicantState;

    .line 85
    .line 86
    .line 87
    move-result-object p5

    .line 88
    if-eq p6, p4, :cond_5

    .line 89
    .line 90
    sget-object p7, Landroid/net/wifi/SupplicantState;->COMPLETED:Landroid/net/wifi/SupplicantState;

    .line 91
    .line 92
    if-ne p5, p7, :cond_5

    .line 93
    .line 94
    if-ne p6, p3, :cond_4

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_4
    move v3, v4

    .line 98
    :goto_1
    move v4, v3

    .line 99
    goto :goto_2

    .line 100
    :cond_5
    const-wide/16 p5, 0x1f4

    .line 101
    .line 102
    :try_start_0
    invoke-static {p5, p6}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    add-int/lit8 p2, p2, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :catch_0
    :cond_6
    :goto_2
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    new-instance p2, LI1/g;

    .line 117
    .line 118
    const/4 p3, 0x1

    .line 119
    invoke-direct {p2, p1, p0, p3}, LI1/g;-><init>(Lh3/o;ZI)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_7
    if-eqz p5, :cond_8

    .line 127
    .line 128
    invoke-virtual {p5}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    const-string v2, "WEP"

    .line 133
    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-eqz v1, :cond_8

    .line 139
    .line 140
    new-instance p0, LI1/b;

    .line 141
    .line 142
    const/4 p2, 0x2

    .line 143
    invoke-direct {p0, p1, p2}, LI1/b;-><init>(Lh3/o;I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :cond_8
    const-string v1, "WPA"

    .line 151
    .line 152
    if-eqz p7, :cond_f

    .line 153
    .line 154
    invoke-virtual {p7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 155
    .line 156
    .line 157
    move-result p7

    .line 158
    if-eqz p7, :cond_f

    .line 159
    .line 160
    invoke-static {}, LE/L;->e()Landroid/net/wifi/WifiNetworkSuggestion$Builder;

    .line 161
    .line 162
    .line 163
    move-result-object p7

    .line 164
    invoke-static {p7, p2}, LE/L;->p(Landroid/net/wifi/WifiNetworkSuggestion$Builder;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    if-eqz p8, :cond_9

    .line 168
    .line 169
    invoke-virtual {p8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    :cond_9
    invoke-static {p7, v4}, LE/L;->q(Landroid/net/wifi/WifiNetworkSuggestion$Builder;Z)V

    .line 174
    .line 175
    .line 176
    if-eqz p3, :cond_b

    .line 177
    .line 178
    invoke-static {p3}, LI1/j;->g(Ljava/lang/String;)Landroid/net/MacAddress;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    if-nez p2, :cond_a

    .line 183
    .line 184
    new-instance p0, LI1/b;

    .line 185
    .line 186
    const/4 p2, 0x0

    .line 187
    invoke-direct {p0, p1, p2}, LI1/b;-><init>(Lh3/o;I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :cond_a
    invoke-static {p7, p2}, LE/L;->o(Landroid/net/wifi/WifiNetworkSuggestion$Builder;Landroid/net/MacAddress;)V

    .line 195
    .line 196
    .line 197
    :cond_b
    if-eqz p5, :cond_c

    .line 198
    .line 199
    invoke-virtual {p5}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result p2

    .line 207
    if-eqz p2, :cond_c

    .line 208
    .line 209
    invoke-static {p7, p4}, LE/L;->w(Landroid/net/wifi/WifiNetworkSuggestion$Builder;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    :cond_c
    iget-object p2, p0, LI1/j;->v:Ljava/util/ArrayList;

    .line 213
    .line 214
    if-eqz p2, :cond_d

    .line 215
    .line 216
    iget-object p3, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 217
    .line 218
    invoke-static {p3, p2}, LI1/a;->q(Landroid/net/wifi/WifiManager;Ljava/util/ArrayList;)V

    .line 219
    .line 220
    .line 221
    :cond_d
    invoke-static {p7}, LI1/a;->f(Landroid/net/wifi/WifiNetworkSuggestion$Builder;)Landroid/net/wifi/WifiNetworkSuggestion;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    new-instance p3, Ljava/util/ArrayList;

    .line 226
    .line 227
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 228
    .line 229
    .line 230
    iput-object p3, p0, LI1/j;->v:Ljava/util/ArrayList;

    .line 231
    .line 232
    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    if-eqz p6, :cond_e

    .line 236
    .line 237
    invoke-virtual {p6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 238
    .line 239
    .line 240
    move-result p3

    .line 241
    if-eqz p3, :cond_e

    .line 242
    .line 243
    iget-object p3, p0, LI1/j;->x:Ljava/util/ArrayList;

    .line 244
    .line 245
    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    :cond_e
    iget-object p2, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 249
    .line 250
    iget-object p0, p0, LI1/j;->v:Ljava/util/ArrayList;

    .line 251
    .line 252
    invoke-static {p2, p0}, LE/L;->a(Landroid/net/wifi/WifiManager;Ljava/util/ArrayList;)I

    .line 253
    .line 254
    .line 255
    move-result p0

    .line 256
    const-class p2, LI1/j;

    .line 257
    .line 258
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p2

    .line 262
    new-instance p3, Ljava/lang/StringBuilder;

    .line 263
    .line 264
    const-string p4, "status: "

    .line 265
    .line 266
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p3

    .line 276
    invoke-static {p2, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 277
    .line 278
    .line 279
    new-instance p2, LI1/c;

    .line 280
    .line 281
    const/4 p3, 0x0

    .line 282
    invoke-direct {p2, p0, p3, p1}, LI1/c;-><init>(IILjava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :cond_f
    invoke-static {}, LE/L;->c()Landroid/net/wifi/WifiNetworkSpecifier$Builder;

    .line 290
    .line 291
    .line 292
    move-result-object p6

    .line 293
    invoke-static {p6, p2}, LE/L;->m(Landroid/net/wifi/WifiNetworkSpecifier$Builder;Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    if-eqz p8, :cond_10

    .line 297
    .line 298
    invoke-virtual {p8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 299
    .line 300
    .line 301
    move-result v4

    .line 302
    :cond_10
    invoke-static {p6, v4}, LE/L;->n(Landroid/net/wifi/WifiNetworkSpecifier$Builder;Z)V

    .line 303
    .line 304
    .line 305
    if-eqz p3, :cond_12

    .line 306
    .line 307
    invoke-static {p3}, LI1/j;->g(Ljava/lang/String;)Landroid/net/MacAddress;

    .line 308
    .line 309
    .line 310
    move-result-object p2

    .line 311
    if-nez p2, :cond_11

    .line 312
    .line 313
    new-instance p0, LI1/b;

    .line 314
    .line 315
    const/4 p2, 0x1

    .line 316
    invoke-direct {p0, p1, p2}, LI1/b;-><init>(Lh3/o;I)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 320
    .line 321
    .line 322
    return-void

    .line 323
    :cond_11
    invoke-static {p6, p2}, LE/L;->l(Landroid/net/wifi/WifiNetworkSpecifier$Builder;Landroid/net/MacAddress;)V

    .line 324
    .line 325
    .line 326
    :cond_12
    if-eqz p5, :cond_13

    .line 327
    .line 328
    invoke-virtual {p5}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object p2

    .line 332
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result p2

    .line 336
    if-eqz p2, :cond_13

    .line 337
    .line 338
    invoke-static {p6, p4}, LE/L;->v(Landroid/net/wifi/WifiNetworkSpecifier$Builder;Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    :cond_13
    new-instance p2, Landroid/net/NetworkRequest$Builder;

    .line 342
    .line 343
    invoke-direct {p2}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 344
    .line 345
    .line 346
    invoke-virtual {p2, v3}, Landroid/net/NetworkRequest$Builder;->addTransportType(I)Landroid/net/NetworkRequest$Builder;

    .line 347
    .line 348
    .line 349
    move-result-object p2

    .line 350
    const/16 p3, 0xc

    .line 351
    .line 352
    invoke-virtual {p2, p3}, Landroid/net/NetworkRequest$Builder;->removeCapability(I)Landroid/net/NetworkRequest$Builder;

    .line 353
    .line 354
    .line 355
    move-result-object p2

    .line 356
    invoke-static {p6}, LE/L;->d(Landroid/net/wifi/WifiNetworkSpecifier$Builder;)Landroid/net/wifi/WifiNetworkSpecifier;

    .line 357
    .line 358
    .line 359
    move-result-object p3

    .line 360
    invoke-static {p2, p3}, LA2/a;->g(Landroid/net/NetworkRequest$Builder;Landroid/net/NetworkSpecifier;)Landroid/net/NetworkRequest$Builder;

    .line 361
    .line 362
    .line 363
    move-result-object p2

    .line 364
    invoke-virtual {p2}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    .line 365
    .line 366
    .line 367
    move-result-object p2

    .line 368
    iget-object p3, p0, LI1/j;->o:Landroid/content/Context;

    .line 369
    .line 370
    const-string p4, "connectivity"

    .line 371
    .line 372
    invoke-virtual {p3, p4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object p3

    .line 376
    check-cast p3, Landroid/net/ConnectivityManager;

    .line 377
    .line 378
    iget-object p4, p0, LI1/j;->u:LI1/d;

    .line 379
    .line 380
    if-eqz p4, :cond_14

    .line 381
    .line 382
    invoke-virtual {p3, p4}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 383
    .line 384
    .line 385
    :cond_14
    new-instance p4, LI1/d;

    .line 386
    .line 387
    invoke-direct {p4, p0, p1, p3}, LI1/d;-><init>(LI1/j;Lh3/o;Landroid/net/ConnectivityManager;)V

    .line 388
    .line 389
    .line 390
    iput-object p4, p0, LI1/j;->u:LI1/d;

    .line 391
    .line 392
    invoke-virtual {p9}, Ljava/lang/Integer;->intValue()I

    .line 393
    .line 394
    .line 395
    move-result p0

    .line 396
    mul-int/lit16 p0, p0, 0x3e8

    .line 397
    .line 398
    invoke-static {p3, p2, p4, v0, p0}, LA2/a;->q(Landroid/net/ConnectivityManager;Landroid/net/NetworkRequest;LI1/d;Landroid/os/Handler;I)V

    .line 399
    .line 400
    .line 401
    return-void
.end method

.method public static e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Landroid/net/wifi/WifiConfiguration;
    .locals 2

    .line 1
    new-instance v0, Landroid/net/wifi/WifiConfiguration;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/net/wifi/WifiConfiguration;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "\""

    .line 7
    .line 8
    invoke-static {v1, p0, v1}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    iput-object p0, v0, Landroid/net/wifi/WifiConfiguration;->SSID:Ljava/lang/String;

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    if-eqz p4, :cond_0

    .line 16
    .line 17
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move p4, p0

    .line 23
    :goto_0
    iput-boolean p4, v0, Landroid/net/wifi/WifiConfiguration;->hiddenSSID:Z

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    iput-object p1, v0, Landroid/net/wifi/WifiConfiguration;->BSSID:Ljava/lang/String;

    .line 28
    .line 29
    :cond_1
    if-eqz p3, :cond_2

    .line 30
    .line 31
    invoke-virtual {p3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    const-string p1, "NONE"

    .line 37
    .line 38
    :goto_1
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    const-string p4, "WPA"

    .line 43
    .line 44
    invoke-virtual {p3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    if-eqz p3, :cond_3

    .line 49
    .line 50
    invoke-static {v1, p2, v1}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, v0, Landroid/net/wifi/WifiConfiguration;->preSharedKey:Ljava/lang/String;

    .line 55
    .line 56
    iget-object p1, v0, Landroid/net/wifi/WifiConfiguration;->allowedProtocols:Ljava/util/BitSet;

    .line 57
    .line 58
    const/4 p2, 0x1

    .line 59
    invoke-virtual {p1, p2}, Ljava/util/BitSet;->set(I)V

    .line 60
    .line 61
    .line 62
    iget-object p1, v0, Landroid/net/wifi/WifiConfiguration;->allowedKeyManagement:Ljava/util/BitSet;

    .line 63
    .line 64
    invoke-virtual {p1, p2}, Ljava/util/BitSet;->set(I)V

    .line 65
    .line 66
    .line 67
    const/4 p1, 0x2

    .line 68
    iput p1, v0, Landroid/net/wifi/WifiConfiguration;->status:I

    .line 69
    .line 70
    iget-object p3, v0, Landroid/net/wifi/WifiConfiguration;->allowedGroupCiphers:Ljava/util/BitSet;

    .line 71
    .line 72
    invoke-virtual {p3, p1}, Ljava/util/BitSet;->set(I)V

    .line 73
    .line 74
    .line 75
    iget-object p3, v0, Landroid/net/wifi/WifiConfiguration;->allowedGroupCiphers:Ljava/util/BitSet;

    .line 76
    .line 77
    const/4 p4, 0x3

    .line 78
    invoke-virtual {p3, p4}, Ljava/util/BitSet;->set(I)V

    .line 79
    .line 80
    .line 81
    iget-object p3, v0, Landroid/net/wifi/WifiConfiguration;->allowedKeyManagement:Ljava/util/BitSet;

    .line 82
    .line 83
    invoke-virtual {p3, p2}, Ljava/util/BitSet;->set(I)V

    .line 84
    .line 85
    .line 86
    iget-object p3, v0, Landroid/net/wifi/WifiConfiguration;->allowedPairwiseCiphers:Ljava/util/BitSet;

    .line 87
    .line 88
    invoke-virtual {p3, p2}, Ljava/util/BitSet;->set(I)V

    .line 89
    .line 90
    .line 91
    iget-object p3, v0, Landroid/net/wifi/WifiConfiguration;->allowedPairwiseCiphers:Ljava/util/BitSet;

    .line 92
    .line 93
    invoke-virtual {p3, p1}, Ljava/util/BitSet;->set(I)V

    .line 94
    .line 95
    .line 96
    iget-object p1, v0, Landroid/net/wifi/WifiConfiguration;->allowedProtocols:Ljava/util/BitSet;

    .line 97
    .line 98
    invoke-virtual {p1, p2}, Ljava/util/BitSet;->set(I)V

    .line 99
    .line 100
    .line 101
    iget-object p1, v0, Landroid/net/wifi/WifiConfiguration;->allowedProtocols:Ljava/util/BitSet;

    .line 102
    .line 103
    invoke-virtual {p1, p0}, Ljava/util/BitSet;->set(I)V

    .line 104
    .line 105
    .line 106
    return-object v0

    .line 107
    :cond_3
    const-string p3, "WEP"

    .line 108
    .line 109
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_4

    .line 114
    .line 115
    iget-object p1, v0, Landroid/net/wifi/WifiConfiguration;->wepKeys:[Ljava/lang/String;

    .line 116
    .line 117
    invoke-static {v1, p2, v1}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    aput-object p2, p1, p0

    .line 122
    .line 123
    iput p0, v0, Landroid/net/wifi/WifiConfiguration;->wepTxKeyIndex:I

    .line 124
    .line 125
    iget-object p1, v0, Landroid/net/wifi/WifiConfiguration;->allowedKeyManagement:Ljava/util/BitSet;

    .line 126
    .line 127
    invoke-virtual {p1, p0}, Ljava/util/BitSet;->set(I)V

    .line 128
    .line 129
    .line 130
    iget-object p1, v0, Landroid/net/wifi/WifiConfiguration;->allowedGroupCiphers:Ljava/util/BitSet;

    .line 131
    .line 132
    invoke-virtual {p1, p0}, Ljava/util/BitSet;->set(I)V

    .line 133
    .line 134
    .line 135
    return-object v0

    .line 136
    :cond_4
    iget-object p1, v0, Landroid/net/wifi/WifiConfiguration;->allowedKeyManagement:Ljava/util/BitSet;

    .line 137
    .line 138
    invoke-virtual {p1, p0}, Ljava/util/BitSet;->set(I)V

    .line 139
    .line 140
    .line 141
    return-object v0
.end method

.method public static g(Ljava/lang/String;)Landroid/net/MacAddress;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    :try_start_0
    invoke-static {p0}, LC/a;->e(Ljava/lang/String;)Landroid/net/MacAddress;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p0

    .line 10
    :catch_0
    move-exception v1

    .line 11
    const-class v2, LI1/j;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-string v3, "Mac address parsing failed for bssid: "

    .line 18
    .line 19
    invoke-virtual {v3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {v2, p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 24
    .line 25
    .line 26
    return-object v0
.end method


# virtual methods
.method public final a(LM2/f;)V
    .locals 7

    .line 1
    iget-object v0, p0, LI1/j;->o:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "connectivity"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getAllNetworks()[Landroid/net/Network;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    array-length v3, v2

    .line 19
    move v4, v1

    .line 20
    :goto_0
    if-ge v4, v3, :cond_2

    .line 21
    .line 22
    aget-object v5, v2, v4

    .line 23
    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0, v5}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    const/4 v5, 0x0

    .line 32
    :goto_1
    if-eqz v5, :cond_1

    .line 33
    .line 34
    const/4 v6, 0x1

    .line 35
    invoke-virtual {v5, v6}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-eqz v5, :cond_1

    .line 40
    .line 41
    move v1, v6

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    :goto_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final b(I[Ljava/lang/String;[I)Z
    .locals 5

    .line 1
    array-length p2, p3

    .line 2
    const/4 v0, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    if-lez p2, :cond_0

    .line 5
    .line 6
    aget p2, p3, v1

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    move p2, v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move p2, v1

    .line 13
    :goto_0
    const-string p3, "Fine location permission denied"

    .line 14
    .line 15
    iget-object v2, p0, LI1/j;->A:Ljava/util/ArrayList;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const-string v4, "WifiIotPlugin.Permission"

    .line 19
    .line 20
    packed-switch p1, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    iput-boolean v1, p0, LI1/j;->y:Z

    .line 24
    .line 25
    return v1

    .line 26
    :pswitch_0
    if-eqz p2, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, LI1/j;->z:LM2/f;

    .line 29
    .line 30
    invoke-virtual {p0, p1}, LI1/j;->a(LM2/f;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object p1, p0, LI1/j;->z:LM2/f;

    .line 35
    .line 36
    const-string p2, "Network state permission denied"

    .line 37
    .line 38
    invoke-virtual {p1, v4, p2, v3}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :goto_1
    iput-boolean v1, p0, LI1/j;->y:Z

    .line 42
    .line 43
    return v0

    .line 44
    :pswitch_1
    if-eqz p2, :cond_2

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Lh3/m;

    .line 51
    .line 52
    iget-object p2, p0, LI1/j;->z:LM2/f;

    .line 53
    .line 54
    new-instance p3, LI1/i;

    .line 55
    .line 56
    const/4 v2, 0x1

    .line 57
    invoke-direct {p3, p0, p1, p2, v2}, LI1/i;-><init>(LI1/j;Lh3/m;Lh3/o;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p3}, Ljava/lang/Thread;->start()V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    iget-object p1, p0, LI1/j;->z:LM2/f;

    .line 65
    .line 66
    invoke-virtual {p1, v4, p3, v3}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :goto_2
    iput-boolean v1, p0, LI1/j;->y:Z

    .line 70
    .line 71
    return v0

    .line 72
    :pswitch_2
    if-eqz p2, :cond_3

    .line 73
    .line 74
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Lh3/g;

    .line 79
    .line 80
    new-instance p2, LI1/f;

    .line 81
    .line 82
    invoke-direct {p2, p0, p1}, LI1/f;-><init>(LI1/j;Lh3/g;)V

    .line 83
    .line 84
    .line 85
    iput-object p2, p0, LI1/j;->r:LI1/f;

    .line 86
    .line 87
    iget-object p1, p0, LI1/j;->o:Landroid/content/Context;

    .line 88
    .line 89
    new-instance p3, Landroid/content/IntentFilter;

    .line 90
    .line 91
    const-string v2, "android.net.wifi.SCAN_RESULTS"

    .line 92
    .line 93
    invoke-direct {p3, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 97
    .line 98
    .line 99
    :cond_3
    iput-boolean v1, p0, LI1/j;->y:Z

    .line 100
    .line 101
    return v0

    .line 102
    :pswitch_3
    if-eqz p2, :cond_4

    .line 103
    .line 104
    iget-object p1, p0, LI1/j;->z:LM2/f;

    .line 105
    .line 106
    invoke-virtual {p0, p1}, LI1/j;->c(LM2/f;)V

    .line 107
    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_4
    iget-object p1, p0, LI1/j;->z:LM2/f;

    .line 111
    .line 112
    invoke-virtual {p1, v4, p3, v3}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :goto_3
    iput-boolean v1, p0, LI1/j;->y:Z

    .line 116
    .line 117
    return v0

    .line 118
    nop

    .line 119
    :pswitch_data_0
    .packed-switch 0x3e9d28b
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c(LM2/f;)V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->startScan()Z

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI1/j;->f()Lorg/json/JSONArray;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x0

    .line 24
    const-string v2, "Exception"

    .line 25
    .line 26
    invoke-virtual {p1, v2, v0, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final f()Lorg/json/JSONArray;
    .locals 7

    .line 1
    iget-object v0, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->getScanResults()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lorg/json/JSONArray;

    .line 8
    .line 9
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroid/net/wifi/ScanResult;

    .line 27
    .line 28
    new-instance v3, Lorg/json/JSONObject;

    .line 29
    .line 30
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 31
    .line 32
    .line 33
    iget-object v4, v2, Landroid/net/wifi/ScanResult;->SSID:Ljava/lang/String;

    .line 34
    .line 35
    const-string v5, ""

    .line 36
    .line 37
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_0

    .line 42
    .line 43
    const-string v4, "SSID"

    .line 44
    .line 45
    iget-object v5, v2, Landroid/net/wifi/ScanResult;->SSID:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 48
    .line 49
    .line 50
    const-string v4, "BSSID"

    .line 51
    .line 52
    iget-object v5, v2, Landroid/net/wifi/ScanResult;->BSSID:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 55
    .line 56
    .line 57
    const-string v4, "capabilities"

    .line 58
    .line 59
    iget-object v5, v2, Landroid/net/wifi/ScanResult;->capabilities:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 62
    .line 63
    .line 64
    const-string v4, "frequency"

    .line 65
    .line 66
    iget v5, v2, Landroid/net/wifi/ScanResult;->frequency:I

    .line 67
    .line 68
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 69
    .line 70
    .line 71
    const-string v4, "level"

    .line 72
    .line 73
    iget v5, v2, Landroid/net/wifi/ScanResult;->level:I

    .line 74
    .line 75
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 76
    .line 77
    .line 78
    const-string v4, "timestamp"

    .line 79
    .line 80
    iget-wide v5, v2, Landroid/net/wifi/ScanResult;->timestamp:J

    .line 81
    .line 82
    invoke-virtual {v3, v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catch_0
    move-exception v0

    .line 90
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    .line 92
    .line 93
    :catchall_0
    :cond_1
    return-object v1
.end method

.method public final h(Landroid/net/wifi/WifiConfiguration;)I
    .locals 7

    .line 1
    iget-object v0, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->getConfiguredNetworks()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    move v2, v1

    .line 15
    move v3, v2

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_3

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Landroid/net/wifi/WifiConfiguration;

    .line 27
    .line 28
    iget-object v5, v4, Landroid/net/wifi/WifiConfiguration;->SSID:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v6, p1, Landroid/net/wifi/WifiConfiguration;->SSID:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_0

    .line 37
    .line 38
    iget-object v5, v4, Landroid/net/wifi/WifiConfiguration;->BSSID:Ljava/lang/String;

    .line 39
    .line 40
    if-eqz v5, :cond_1

    .line 41
    .line 42
    iget-object v6, p1, Landroid/net/wifi/WifiConfiguration;->BSSID:Ljava/lang/String;

    .line 43
    .line 44
    if-eqz v6, :cond_1

    .line 45
    .line 46
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_0

    .line 51
    .line 52
    :cond_1
    iget v2, v4, Landroid/net/wifi/WifiConfiguration;->networkId:I

    .line 53
    .line 54
    iput v2, p1, Landroid/net/wifi/WifiConfiguration;->networkId:I

    .line 55
    .line 56
    iget v3, v4, Landroid/net/wifi/WifiConfiguration;->networkId:I

    .line 57
    .line 58
    iget-object v2, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 59
    .line 60
    invoke-virtual {v2, p1}, Landroid/net/wifi/WifiManager;->updateNetwork(Landroid/net/wifi/WifiConfiguration;)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    move v2, v1

    .line 66
    move v3, v2

    .line 67
    :cond_3
    if-ne v2, v1, :cond_4

    .line 68
    .line 69
    iget-object v0, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 70
    .line 71
    invoke-virtual {v0, p1}, Landroid/net/wifi/WifiManager;->addNetwork(Landroid/net/wifi/WifiConfiguration;)I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    iget-object p1, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/net/wifi/WifiManager;->saveConfiguration()Z

    .line 78
    .line 79
    .line 80
    :cond_4
    if-ne v2, v1, :cond_5

    .line 81
    .line 82
    return v3

    .line 83
    :cond_5
    return v2
.end method

.method public final onAttachedToActivity(Le3/b;)V
    .locals 1

    .line 1
    check-cast p1, Lk/W0;

    .line 2
    .line 3
    iget-object v0, p1, Lk/W0;->k:Landroid/content/Context;

    .line 4
    .line 5
    check-cast v0, Landroid/app/Activity;

    .line 6
    .line 7
    iput-object v0, p0, LI1/j;->q:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-virtual {p1, p0}, Lk/W0;->b(Lh3/s;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 3

    .line 1
    new-instance v0, Lh3/p;

    .line 2
    .line 3
    iget-object v1, p1, Ld3/a;->b:Lh3/f;

    .line 4
    .line 5
    const-string v2, "wifi_iot"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LI1/j;->k:Lh3/p;

    .line 11
    .line 12
    new-instance v0, LC1/i;

    .line 13
    .line 14
    iget-object v1, p1, Ld3/a;->b:Lh3/f;

    .line 15
    .line 16
    const-string v2, "plugins.wififlutter.io/wifi_scan"

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LI1/j;->l:LC1/i;

    .line 22
    .line 23
    iget-object v0, p0, LI1/j;->k:Lh3/p;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Lh3/p;->b(Lh3/n;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, LI1/j;->l:LC1/i;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, LC1/i;->b0(Lh3/h;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p1, Ld3/a;->a:Landroid/content/Context;

    .line 34
    .line 35
    iput-object p1, p0, LI1/j;->o:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const-string v0, "wifi"

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Landroid/net/wifi/WifiManager;

    .line 48
    .line 49
    iput-object p1, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 50
    .line 51
    new-instance p1, LT2/d;

    .line 52
    .line 53
    iget-object v0, p0, LI1/j;->o:Landroid/content/Context;

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-direct {p1, v0, v1}, LT2/d;-><init>(Landroid/content/Context;I)V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, LI1/j;->p:LT2/d;

    .line 64
    .line 65
    return-void
.end method

.method public final onCancel()V
    .locals 2

    .line 1
    iget-object v0, p0, LI1/j;->r:LI1/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, LI1/j;->o:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, LI1/j;->r:LI1/f;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onDetachedFromActivity()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LI1/j;->q:Landroid/app/Activity;

    .line 3
    .line 4
    return-void
.end method

.method public final onDetachedFromActivityForConfigChanges()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LI1/j;->q:Landroid/app/Activity;

    .line 3
    .line 4
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 6

    .line 1
    iget-object p1, p0, LI1/j;->k:Lh3/p;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lh3/p;->b(Lh3/n;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LI1/j;->l:LC1/i;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LC1/i;->b0(Lh3/h;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LI1/j;->w:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    iget-object v1, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/net/wifi/WifiManager;->getConfiguredNetworks()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Ljava/lang/String;

    .line 41
    .line 42
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_0

    .line 51
    .line 52
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    check-cast v4, Landroid/net/wifi/WifiConfiguration;

    .line 57
    .line 58
    iget-object v5, v4, Landroid/net/wifi/WifiConfiguration;->SSID:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_1

    .line 65
    .line 66
    iget-object v5, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 67
    .line 68
    iget v4, v4, Landroid/net/wifi/WifiConfiguration;->networkId:I

    .line 69
    .line 70
    invoke-virtual {v5, v4}, Landroid/net/wifi/WifiManager;->removeNetwork(I)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 75
    .line 76
    const/16 v1, 0x1d

    .line 77
    .line 78
    if-lt p1, v1, :cond_3

    .line 79
    .line 80
    iget-object p1, p0, LI1/j;->x:Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-nez v1, :cond_3

    .line 87
    .line 88
    iget-object v1, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 89
    .line 90
    invoke-static {v1, p1}, LI1/a;->q(Landroid/net/wifi/WifiManager;Ljava/util/ArrayList;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    iput-object v0, p0, LI1/j;->k:Lh3/p;

    .line 94
    .line 95
    iput-object v0, p0, LI1/j;->l:LC1/i;

    .line 96
    .line 97
    iput-object v0, p0, LI1/j;->q:Landroid/app/Activity;

    .line 98
    .line 99
    iput-object v0, p0, LI1/j;->o:Landroid/content/Context;

    .line 100
    .line 101
    iput-object v0, p0, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 102
    .line 103
    iput-object v0, p0, LI1/j;->p:LT2/d;

    .line 104
    .line 105
    return-void
.end method

.method public final onMethodCall(Lh3/m;Lh3/o;)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v0, Lh3/m;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    sparse-switch v3, :sswitch_data_0

    .line 15
    .line 16
    .line 17
    :goto_0
    const/4 v2, -0x1

    .line 18
    goto/16 :goto_1

    .line 19
    .line 20
    :sswitch_0
    const-string v3, "isSSIDHidden"

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/16 v2, 0x1a

    .line 30
    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :sswitch_1
    const-string v3, "isEnabled"

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/16 v2, 0x19

    .line 43
    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :sswitch_2
    const-string v3, "getBSSID"

    .line 47
    .line 48
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const/16 v2, 0x18

    .line 56
    .line 57
    goto/16 :goto_1

    .line 58
    .line 59
    :sswitch_3
    const-string v3, "getWiFiAPState"

    .line 60
    .line 61
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_3

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    const/16 v2, 0x17

    .line 69
    .line 70
    goto/16 :goto_1

    .line 71
    .line 72
    :sswitch_4
    const-string v3, "removeWifiNetwork"

    .line 73
    .line 74
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-nez v2, :cond_4

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_4
    const/16 v2, 0x16

    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :sswitch_5
    const-string v3, "setWiFiAPEnabled"

    .line 86
    .line 87
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-nez v2, :cond_5

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_5
    const/16 v2, 0x15

    .line 95
    .line 96
    goto/16 :goto_1

    .line 97
    .line 98
    :sswitch_6
    const-string v3, "setEnabled"

    .line 99
    .line 100
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-nez v2, :cond_6

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_6
    const/16 v2, 0x14

    .line 108
    .line 109
    goto/16 :goto_1

    .line 110
    .line 111
    :sswitch_7
    const-string v3, "connect"

    .line 112
    .line 113
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_7

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_7
    const/16 v2, 0x13

    .line 121
    .line 122
    goto/16 :goto_1

    .line 123
    .line 124
    :sswitch_8
    const-string v3, "findAndConnect"

    .line 125
    .line 126
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-nez v2, :cond_8

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_8
    const/16 v2, 0x12

    .line 134
    .line 135
    goto/16 :goto_1

    .line 136
    .line 137
    :sswitch_9
    const-string v3, "getClientList"

    .line 138
    .line 139
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    if-nez v2, :cond_9

    .line 144
    .line 145
    goto/16 :goto_0

    .line 146
    .line 147
    :cond_9
    const/16 v2, 0x11

    .line 148
    .line 149
    goto/16 :goto_1

    .line 150
    .line 151
    :sswitch_a
    const-string v3, "isConnected"

    .line 152
    .line 153
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    if-nez v2, :cond_a

    .line 158
    .line 159
    goto/16 :goto_0

    .line 160
    .line 161
    :cond_a
    const/16 v2, 0x10

    .line 162
    .line 163
    goto/16 :goto_1

    .line 164
    .line 165
    :sswitch_b
    const-string v3, "getWiFiAPPreSharedKey"

    .line 166
    .line 167
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    if-nez v2, :cond_b

    .line 172
    .line 173
    goto/16 :goto_0

    .line 174
    .line 175
    :cond_b
    const/16 v2, 0xf

    .line 176
    .line 177
    goto/16 :goto_1

    .line 178
    .line 179
    :sswitch_c
    const-string v3, "disconnect"

    .line 180
    .line 181
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-nez v2, :cond_c

    .line 186
    .line 187
    goto/16 :goto_0

    .line 188
    .line 189
    :cond_c
    const/16 v2, 0xe

    .line 190
    .line 191
    goto/16 :goto_1

    .line 192
    .line 193
    :sswitch_d
    const-string v3, "setSSIDHidden"

    .line 194
    .line 195
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    if-nez v2, :cond_d

    .line 200
    .line 201
    goto/16 :goto_0

    .line 202
    .line 203
    :cond_d
    const/16 v2, 0xd

    .line 204
    .line 205
    goto/16 :goto_1

    .line 206
    .line 207
    :sswitch_e
    const-string v3, "getCurrentSignalStrength"

    .line 208
    .line 209
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v2

    .line 213
    if-nez v2, :cond_e

    .line 214
    .line 215
    goto/16 :goto_0

    .line 216
    .line 217
    :cond_e
    const/16 v2, 0xc

    .line 218
    .line 219
    goto/16 :goto_1

    .line 220
    .line 221
    :sswitch_f
    const-string v3, "setWiFiAPSSID"

    .line 222
    .line 223
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    if-nez v2, :cond_f

    .line 228
    .line 229
    goto/16 :goto_0

    .line 230
    .line 231
    :cond_f
    const/16 v2, 0xb

    .line 232
    .line 233
    goto/16 :goto_1

    .line 234
    .line 235
    :sswitch_10
    const-string v3, "getIP"

    .line 236
    .line 237
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-nez v2, :cond_10

    .line 242
    .line 243
    goto/16 :goto_0

    .line 244
    .line 245
    :cond_10
    const/16 v2, 0xa

    .line 246
    .line 247
    goto/16 :goto_1

    .line 248
    .line 249
    :sswitch_11
    const-string v3, "loadWifiList"

    .line 250
    .line 251
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    if-nez v2, :cond_11

    .line 256
    .line 257
    goto/16 :goto_0

    .line 258
    .line 259
    :cond_11
    const/16 v2, 0x9

    .line 260
    .line 261
    goto/16 :goto_1

    .line 262
    .line 263
    :sswitch_12
    const-string v3, "getSSID"

    .line 264
    .line 265
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    if-nez v2, :cond_12

    .line 270
    .line 271
    goto/16 :goto_0

    .line 272
    .line 273
    :cond_12
    const/16 v2, 0x8

    .line 274
    .line 275
    goto/16 :goto_1

    .line 276
    .line 277
    :sswitch_13
    const-string v3, "getFrequency"

    .line 278
    .line 279
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    if-nez v2, :cond_13

    .line 284
    .line 285
    goto/16 :goto_0

    .line 286
    .line 287
    :cond_13
    const/4 v2, 0x7

    .line 288
    goto :goto_1

    .line 289
    :sswitch_14
    const-string v3, "getWiFiAPSSID"

    .line 290
    .line 291
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v2

    .line 295
    if-nez v2, :cond_14

    .line 296
    .line 297
    goto/16 :goto_0

    .line 298
    .line 299
    :cond_14
    const/4 v2, 0x6

    .line 300
    goto :goto_1

    .line 301
    :sswitch_15
    const-string v3, "setWiFiAPPreSharedKey"

    .line 302
    .line 303
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v2

    .line 307
    if-nez v2, :cond_15

    .line 308
    .line 309
    goto/16 :goto_0

    .line 310
    .line 311
    :cond_15
    const/4 v2, 0x5

    .line 312
    goto :goto_1

    .line 313
    :sswitch_16
    const-string v3, "registerWifiNetwork"

    .line 314
    .line 315
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    if-nez v2, :cond_16

    .line 320
    .line 321
    goto/16 :goto_0

    .line 322
    .line 323
    :cond_16
    const/4 v2, 0x4

    .line 324
    goto :goto_1

    .line 325
    :sswitch_17
    const-string v3, "showWritePermissionSettings"

    .line 326
    .line 327
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v2

    .line 331
    if-nez v2, :cond_17

    .line 332
    .line 333
    goto/16 :goto_0

    .line 334
    .line 335
    :cond_17
    const/4 v2, 0x3

    .line 336
    goto :goto_1

    .line 337
    :sswitch_18
    const-string v3, "forceWifiUsage"

    .line 338
    .line 339
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result v2

    .line 343
    if-nez v2, :cond_18

    .line 344
    .line 345
    goto/16 :goto_0

    .line 346
    .line 347
    :cond_18
    const/4 v2, 0x2

    .line 348
    goto :goto_1

    .line 349
    :sswitch_19
    const-string v3, "isWiFiAPEnabled"

    .line 350
    .line 351
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    if-nez v2, :cond_19

    .line 356
    .line 357
    goto/16 :goto_0

    .line 358
    .line 359
    :cond_19
    const/4 v2, 0x1

    .line 360
    goto :goto_1

    .line 361
    :sswitch_1a
    const-string v3, "isRegisteredWifiNetwork"

    .line 362
    .line 363
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    if-nez v2, :cond_1a

    .line 368
    .line 369
    goto/16 :goto_0

    .line 370
    .line 371
    :cond_1a
    const/4 v2, 0x0

    .line 372
    :goto_1
    const-string v3, "connectivity"

    .line 373
    .line 374
    const-string v13, "android.permission.ACCESS_FINE_LOCATION"

    .line 375
    .line 376
    const-string v15, "state"

    .line 377
    .line 378
    const/16 v16, 0x10

    .line 379
    .line 380
    const-string v4, "Exception"

    .line 381
    .line 382
    const/16 v17, 0x8

    .line 383
    .line 384
    const-string v5, "Wifi AP not Supported"

    .line 385
    .line 386
    const/16 v18, 0x3

    .line 387
    .line 388
    const-string v6, "Only one permission can be requested at a time"

    .line 389
    .line 390
    const/16 v19, 0x2

    .line 391
    .line 392
    const-string v7, "WifiIotPlugin.Permission"

    .line 393
    .line 394
    const-string v12, "\""

    .line 395
    .line 396
    const-string v8, "Error"

    .line 397
    .line 398
    const-string v11, "Hotspot is not enabled."

    .line 399
    .line 400
    const-string v14, "Security type is not WifiConfiguration.KeyMgmt.None or WifiConfiguration.KeyMgmt.WPA2_PSK"

    .line 401
    .line 402
    const-class v21, LI1/j;

    .line 403
    .line 404
    const-string v10, ""

    .line 405
    .line 406
    const-string v9, "ssid"

    .line 407
    .line 408
    move/from16 v23, v2

    .line 409
    .line 410
    const/4 v2, 0x0

    .line 411
    packed-switch v23, :pswitch_data_0

    .line 412
    .line 413
    .line 414
    move-object/from16 v0, p2

    .line 415
    .line 416
    check-cast v0, LM2/f;

    .line 417
    .line 418
    invoke-virtual {v0}, LM2/f;->a()V

    .line 419
    .line 420
    .line 421
    return-void

    .line 422
    :pswitch_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 423
    .line 424
    const-string v3, "Exception [isSSIDHidden]"

    .line 425
    .line 426
    const/16 v4, 0x1a

    .line 427
    .line 428
    if-ge v0, v4, :cond_1c

    .line 429
    .line 430
    iget-object v0, v1, LI1/j;->p:LT2/d;

    .line 431
    .line 432
    invoke-virtual {v0}, LT2/d;->m()Landroid/net/wifi/WifiConfiguration;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    if-eqz v0, :cond_1b

    .line 437
    .line 438
    iget-boolean v0, v0, Landroid/net/wifi/WifiConfiguration;->hiddenSSID:Z

    .line 439
    .line 440
    if-eqz v0, :cond_1b

    .line 441
    .line 442
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    move-object/from16 v2, p2

    .line 447
    .line 448
    check-cast v2, LM2/f;

    .line 449
    .line 450
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    return-void

    .line 454
    :cond_1b
    move-object/from16 v0, p2

    .line 455
    .line 456
    check-cast v0, LM2/f;

    .line 457
    .line 458
    invoke-virtual {v0, v3, v5, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 459
    .line 460
    .line 461
    return-void

    .line 462
    :cond_1c
    iget-object v4, v1, LI1/j;->s:Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;

    .line 463
    .line 464
    if-eqz v4, :cond_1f

    .line 465
    .line 466
    const/16 v5, 0x1e

    .line 467
    .line 468
    if-lt v0, v5, :cond_1d

    .line 469
    .line 470
    invoke-static {v4}, LD1/a;->d(Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;)Landroid/net/wifi/SoftApConfiguration;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    invoke-static {v0}, LD1/a;->p(Landroid/net/wifi/SoftApConfiguration;)Z

    .line 475
    .line 476
    .line 477
    move-result v0

    .line 478
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    move-object/from16 v2, p2

    .line 483
    .line 484
    check-cast v2, LM2/f;

    .line 485
    .line 486
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 487
    .line 488
    .line 489
    return-void

    .line 490
    :cond_1d
    invoke-static {v4}, LA2/a;->h(Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;)Landroid/net/wifi/WifiConfiguration;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    if-eqz v0, :cond_1e

    .line 495
    .line 496
    iget-boolean v0, v0, Landroid/net/wifi/WifiConfiguration;->hiddenSSID:Z

    .line 497
    .line 498
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    move-object/from16 v2, p2

    .line 503
    .line 504
    check-cast v2, LM2/f;

    .line 505
    .line 506
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 507
    .line 508
    .line 509
    return-void

    .line 510
    :cond_1e
    move-object/from16 v0, p2

    .line 511
    .line 512
    check-cast v0, LM2/f;

    .line 513
    .line 514
    invoke-virtual {v0, v3, v14, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 515
    .line 516
    .line 517
    return-void

    .line 518
    :cond_1f
    move-object/from16 v0, p2

    .line 519
    .line 520
    check-cast v0, LM2/f;

    .line 521
    .line 522
    invoke-virtual {v0, v3, v11, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    return-void

    .line 526
    :pswitch_1
    iget-object v0, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 527
    .line 528
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->isWifiEnabled()Z

    .line 529
    .line 530
    .line 531
    move-result v0

    .line 532
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 533
    .line 534
    .line 535
    move-result-object v0

    .line 536
    move-object/from16 v2, p2

    .line 537
    .line 538
    check-cast v2, LM2/f;

    .line 539
    .line 540
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    return-void

    .line 544
    :pswitch_2
    iget-object v0, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 545
    .line 546
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    invoke-virtual {v0}, Landroid/net/wifi/WifiInfo;->getBSSID()Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v0

    .line 554
    :try_start_0
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v0

    .line 558
    move-object/from16 v3, p2

    .line 559
    .line 560
    check-cast v3, LM2/f;

    .line 561
    .line 562
    invoke-virtual {v3, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 563
    .line 564
    .line 565
    goto/16 :goto_11

    .line 566
    .line 567
    :catch_0
    move-exception v0

    .line 568
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v0

    .line 572
    move-object/from16 v3, p2

    .line 573
    .line 574
    check-cast v3, LM2/f;

    .line 575
    .line 576
    invoke-virtual {v3, v4, v0, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 577
    .line 578
    .line 579
    goto/16 :goto_11

    .line 580
    .line 581
    :pswitch_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 582
    .line 583
    const/16 v2, 0x1d

    .line 584
    .line 585
    if-ge v0, v2, :cond_20

    .line 586
    .line 587
    iget-object v0, v1, LI1/j;->p:LT2/d;

    .line 588
    .line 589
    invoke-virtual {v0}, LT2/d;->n()LT2/b;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 594
    .line 595
    .line 596
    move-result v0

    .line 597
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    move-object/from16 v2, p2

    .line 602
    .line 603
    check-cast v2, LM2/f;

    .line 604
    .line 605
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 606
    .line 607
    .line 608
    return-void

    .line 609
    :cond_20
    iget-object v0, v1, LI1/j;->t:LT2/b;

    .line 610
    .line 611
    move-object/from16 v2, p2

    .line 612
    .line 613
    check-cast v2, LM2/f;

    .line 614
    .line 615
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 616
    .line 617
    .line 618
    return-void

    .line 619
    :pswitch_4
    invoke-virtual {v0, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object v0

    .line 623
    check-cast v0, Ljava/lang/String;

    .line 624
    .line 625
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 626
    .line 627
    .line 628
    move-result v3

    .line 629
    if-eqz v3, :cond_21

    .line 630
    .line 631
    const-string v3, "No prefix SSID was given!"

    .line 632
    .line 633
    move-object/from16 v4, p2

    .line 634
    .line 635
    check-cast v4, LM2/f;

    .line 636
    .line 637
    invoke-virtual {v4, v8, v3, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 638
    .line 639
    .line 640
    :cond_21
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 641
    .line 642
    const/16 v3, 0x1d

    .line 643
    .line 644
    if-ge v2, v3, :cond_23

    .line 645
    .line 646
    iget-object v2, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 647
    .line 648
    invoke-virtual {v2}, Landroid/net/wifi/WifiManager;->getConfiguredNetworks()Ljava/util/List;

    .line 649
    .line 650
    .line 651
    move-result-object v2

    .line 652
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 653
    .line 654
    .line 655
    move-result-object v2

    .line 656
    :cond_22
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 657
    .line 658
    .line 659
    move-result v3

    .line 660
    if-eqz v3, :cond_23

    .line 661
    .line 662
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 663
    .line 664
    .line 665
    move-result-object v3

    .line 666
    check-cast v3, Landroid/net/wifi/WifiConfiguration;

    .line 667
    .line 668
    invoke-virtual {v12, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 669
    .line 670
    .line 671
    move-result-object v4

    .line 672
    iget-object v5, v3, Landroid/net/wifi/WifiConfiguration;->SSID:Ljava/lang/String;

    .line 673
    .line 674
    invoke-virtual {v5, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 675
    .line 676
    .line 677
    move-result v4

    .line 678
    if-eqz v4, :cond_22

    .line 679
    .line 680
    iget-object v2, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 681
    .line 682
    iget v3, v3, Landroid/net/wifi/WifiConfiguration;->networkId:I

    .line 683
    .line 684
    invoke-virtual {v2, v3}, Landroid/net/wifi/WifiManager;->removeNetwork(I)Z

    .line 685
    .line 686
    .line 687
    iget-object v2, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 688
    .line 689
    invoke-virtual {v2}, Landroid/net/wifi/WifiManager;->saveConfiguration()Z

    .line 690
    .line 691
    .line 692
    const/4 v2, 0x1

    .line 693
    goto :goto_2

    .line 694
    :cond_23
    const/4 v2, 0x0

    .line 695
    :goto_2
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 696
    .line 697
    const/16 v5, 0x1e

    .line 698
    .line 699
    if-lt v3, v5, :cond_27

    .line 700
    .line 701
    iget-object v2, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 702
    .line 703
    invoke-static {v2}, LD1/a;->l(Landroid/net/wifi/WifiManager;)Ljava/util/List;

    .line 704
    .line 705
    .line 706
    move-result-object v2

    .line 707
    new-instance v3, Ljava/util/ArrayList;

    .line 708
    .line 709
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 710
    .line 711
    .line 712
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 713
    .line 714
    .line 715
    move-result v4

    .line 716
    const/4 v5, 0x0

    .line 717
    :goto_3
    if-ge v5, v4, :cond_25

    .line 718
    .line 719
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 720
    .line 721
    .line 722
    move-result-object v6

    .line 723
    invoke-static {v6}, LE/L;->f(Ljava/lang/Object;)Landroid/net/wifi/WifiNetworkSuggestion;

    .line 724
    .line 725
    .line 726
    move-result-object v6

    .line 727
    invoke-static {v6}, LD1/a;->k(Landroid/net/wifi/WifiNetworkSuggestion;)Ljava/lang/String;

    .line 728
    .line 729
    .line 730
    move-result-object v7

    .line 731
    invoke-virtual {v7, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 732
    .line 733
    .line 734
    move-result v7

    .line 735
    if-eqz v7, :cond_24

    .line 736
    .line 737
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 738
    .line 739
    .line 740
    :cond_24
    add-int/lit8 v5, v5, 0x1

    .line 741
    .line 742
    goto :goto_3

    .line 743
    :cond_25
    iget-object v0, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 744
    .line 745
    invoke-static {v0, v3}, LE/L;->s(Landroid/net/wifi/WifiManager;Ljava/util/ArrayList;)I

    .line 746
    .line 747
    .line 748
    move-result v0

    .line 749
    if-nez v0, :cond_26

    .line 750
    .line 751
    const/4 v10, 0x1

    .line 752
    goto :goto_4

    .line 753
    :cond_26
    const/4 v10, 0x0

    .line 754
    :goto_4
    move v2, v10

    .line 755
    :cond_27
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 756
    .line 757
    .line 758
    move-result-object v0

    .line 759
    move-object/from16 v2, p2

    .line 760
    .line 761
    check-cast v2, LM2/f;

    .line 762
    .line 763
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 764
    .line 765
    .line 766
    return-void

    .line 767
    :pswitch_5
    invoke-virtual {v0, v15}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 768
    .line 769
    .line 770
    move-result-object v0

    .line 771
    check-cast v0, Ljava/lang/Boolean;

    .line 772
    .line 773
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 774
    .line 775
    .line 776
    move-result v3

    .line 777
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 778
    .line 779
    const/16 v5, 0x1d

    .line 780
    .line 781
    if-ge v4, v5, :cond_29

    .line 782
    .line 783
    iget-object v4, v1, LI1/j;->p:LT2/d;

    .line 784
    .line 785
    iget-object v5, v4, LT2/d;->l:Ljava/lang/Object;

    .line 786
    .line 787
    check-cast v5, Landroid/net/wifi/WifiManager;

    .line 788
    .line 789
    const/4 v6, 0x0

    .line 790
    :try_start_1
    invoke-virtual {v4, v6}, LT2/d;->w(Z)V

    .line 791
    .line 792
    .line 793
    if-eqz v3, :cond_28

    .line 794
    .line 795
    invoke-virtual {v5, v6}, Landroid/net/wifi/WifiManager;->setWifiEnabled(Z)Z

    .line 796
    .line 797
    .line 798
    goto :goto_5

    .line 799
    :catch_1
    move-exception v0

    .line 800
    goto :goto_6

    .line 801
    :cond_28
    :goto_5
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 802
    .line 803
    .line 804
    move-result-object v3

    .line 805
    const-string v4, "setWifiApEnabled"

    .line 806
    .line 807
    const-class v6, Landroid/net/wifi/WifiConfiguration;

    .line 808
    .line 809
    sget-object v7, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 810
    .line 811
    filled-new-array {v6, v7}, [Ljava/lang/Class;

    .line 812
    .line 813
    .line 814
    move-result-object v6

    .line 815
    invoke-virtual {v3, v4, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 816
    .line 817
    .line 818
    move-result-object v3

    .line 819
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    move-result-object v0

    .line 823
    invoke-virtual {v3, v5, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 824
    .line 825
    .line 826
    move-result-object v0

    .line 827
    check-cast v0, Ljava/lang/Boolean;

    .line 828
    .line 829
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 830
    .line 831
    .line 832
    move-result v10
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 833
    goto :goto_7

    .line 834
    :goto_6
    const-class v2, LT2/d;

    .line 835
    .line 836
    invoke-virtual {v2}, Ljava/lang/Class;->toString()Ljava/lang/String;

    .line 837
    .line 838
    .line 839
    move-result-object v2

    .line 840
    invoke-static {v2, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 841
    .line 842
    .line 843
    const/4 v10, 0x0

    .line 844
    :goto_7
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 845
    .line 846
    .line 847
    move-result-object v0

    .line 848
    move-object/from16 v2, p2

    .line 849
    .line 850
    check-cast v2, LM2/f;

    .line 851
    .line 852
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 853
    .line 854
    .line 855
    goto/16 :goto_11

    .line 856
    .line 857
    :cond_29
    if-eqz v3, :cond_2a

    .line 858
    .line 859
    sget-object v0, LT2/b;->m:LT2/b;

    .line 860
    .line 861
    iput-object v0, v1, LI1/j;->t:LT2/b;

    .line 862
    .line 863
    iget-object v0, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 864
    .line 865
    new-instance v2, LI1/e;

    .line 866
    .line 867
    move-object/from16 v3, p2

    .line 868
    .line 869
    check-cast v3, LM2/f;

    .line 870
    .line 871
    invoke-direct {v2, v1, v3}, LI1/e;-><init>(LI1/j;LM2/f;)V

    .line 872
    .line 873
    .line 874
    new-instance v3, Landroid/os/Handler;

    .line 875
    .line 876
    invoke-direct {v3}, Landroid/os/Handler;-><init>()V

    .line 877
    .line 878
    .line 879
    invoke-static {v0, v2, v3}, LA2/a;->s(Landroid/net/wifi/WifiManager;LI1/e;Landroid/os/Handler;)V

    .line 880
    .line 881
    .line 882
    goto/16 :goto_11

    .line 883
    .line 884
    :cond_2a
    sget-object v0, LT2/b;->k:LT2/b;

    .line 885
    .line 886
    iput-object v0, v1, LI1/j;->t:LT2/b;

    .line 887
    .line 888
    iget-object v0, v1, LI1/j;->s:Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;

    .line 889
    .line 890
    if-eqz v0, :cond_2b

    .line 891
    .line 892
    invoke-static {v0}, LA2/a;->r(Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;)V

    .line 893
    .line 894
    .line 895
    iput-object v2, v1, LI1/j;->s:Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;

    .line 896
    .line 897
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 898
    .line 899
    move-object/from16 v2, p2

    .line 900
    .line 901
    check-cast v2, LM2/f;

    .line 902
    .line 903
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 904
    .line 905
    .line 906
    goto :goto_8

    .line 907
    :cond_2b
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 908
    .line 909
    .line 910
    move-result-object v0

    .line 911
    const-string v2, "Can\'t disable WiFi AP, apReservation is null."

    .line 912
    .line 913
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 914
    .line 915
    .line 916
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 917
    .line 918
    move-object/from16 v2, p2

    .line 919
    .line 920
    check-cast v2, LM2/f;

    .line 921
    .line 922
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 923
    .line 924
    .line 925
    :goto_8
    sget-object v0, LT2/b;->l:LT2/b;

    .line 926
    .line 927
    iput-object v0, v1, LI1/j;->t:LT2/b;

    .line 928
    .line 929
    goto/16 :goto_11

    .line 930
    .line 931
    :pswitch_6
    invoke-virtual {v0, v15}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 932
    .line 933
    .line 934
    move-result-object v3

    .line 935
    check-cast v3, Ljava/lang/Boolean;

    .line 936
    .line 937
    const-string v4, "shouldOpenSettings"

    .line 938
    .line 939
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 940
    .line 941
    .line 942
    move-result-object v0

    .line 943
    check-cast v0, Ljava/lang/Boolean;

    .line 944
    .line 945
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 946
    .line 947
    const/16 v5, 0x1d

    .line 948
    .line 949
    if-ge v4, v5, :cond_2c

    .line 950
    .line 951
    iget-object v0, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 952
    .line 953
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 954
    .line 955
    .line 956
    move-result v3

    .line 957
    invoke-virtual {v0, v3}, Landroid/net/wifi/WifiManager;->setWifiEnabled(Z)Z

    .line 958
    .line 959
    .line 960
    goto :goto_9

    .line 961
    :cond_2c
    if-eqz v0, :cond_2e

    .line 962
    .line 963
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 964
    .line 965
    .line 966
    move-result v0

    .line 967
    if-eqz v0, :cond_2d

    .line 968
    .line 969
    new-instance v0, Landroid/content/Intent;

    .line 970
    .line 971
    const-string v3, "android.settings.WIFI_SETTINGS"

    .line 972
    .line 973
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 974
    .line 975
    .line 976
    const/high16 v3, 0x10000000

    .line 977
    .line 978
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 979
    .line 980
    .line 981
    iget-object v3, v1, LI1/j;->o:Landroid/content/Context;

    .line 982
    .line 983
    invoke-virtual {v3, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 984
    .line 985
    .line 986
    goto :goto_9

    .line 987
    :cond_2d
    iget-object v0, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 988
    .line 989
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 990
    .line 991
    .line 992
    move-result v3

    .line 993
    invoke-virtual {v0, v3}, Landroid/net/wifi/WifiManager;->setWifiEnabled(Z)Z

    .line 994
    .line 995
    .line 996
    goto :goto_9

    .line 997
    :cond_2e
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object v0

    .line 1001
    const-string v3, "Error `setEnabled`: shouldOpenSettings is null."

    .line 1002
    .line 1003
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1004
    .line 1005
    .line 1006
    :goto_9
    move-object/from16 v0, p2

    .line 1007
    .line 1008
    check-cast v0, LM2/f;

    .line 1009
    .line 1010
    invoke-virtual {v0, v2}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1011
    .line 1012
    .line 1013
    return-void

    .line 1014
    :pswitch_7
    new-instance v2, LI1/i;

    .line 1015
    .line 1016
    move-object/from16 v3, p2

    .line 1017
    .line 1018
    check-cast v3, LM2/f;

    .line 1019
    .line 1020
    const/4 v6, 0x0

    .line 1021
    invoke-direct {v2, v1, v0, v3, v6}, LI1/i;-><init>(LI1/j;Lh3/m;Lh3/o;I)V

    .line 1022
    .line 1023
    .line 1024
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 1025
    .line 1026
    .line 1027
    return-void

    .line 1028
    :pswitch_8
    iget-object v3, v1, LI1/j;->o:Landroid/content/Context;

    .line 1029
    .line 1030
    invoke-virtual {v3, v13}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 1031
    .line 1032
    .line 1033
    move-result v3

    .line 1034
    if-eqz v3, :cond_30

    .line 1035
    .line 1036
    iget-boolean v3, v1, LI1/j;->y:Z

    .line 1037
    .line 1038
    if-eqz v3, :cond_2f

    .line 1039
    .line 1040
    move-object/from16 v0, p2

    .line 1041
    .line 1042
    check-cast v0, LM2/f;

    .line 1043
    .line 1044
    invoke-virtual {v0, v7, v6, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1045
    .line 1046
    .line 1047
    return-void

    .line 1048
    :cond_2f
    const/4 v2, 0x1

    .line 1049
    iput-boolean v2, v1, LI1/j;->y:Z

    .line 1050
    .line 1051
    move-object/from16 v2, p2

    .line 1052
    .line 1053
    check-cast v2, LM2/f;

    .line 1054
    .line 1055
    iput-object v2, v1, LI1/j;->z:LM2/f;

    .line 1056
    .line 1057
    iget-object v2, v1, LI1/j;->A:Ljava/util/ArrayList;

    .line 1058
    .line 1059
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 1060
    .line 1061
    .line 1062
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1063
    .line 1064
    .line 1065
    iget-object v0, v1, LI1/j;->q:Landroid/app/Activity;

    .line 1066
    .line 1067
    filled-new-array {v13}, [Ljava/lang/String;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v2

    .line 1071
    const v3, 0x3e9d28d

    .line 1072
    .line 1073
    .line 1074
    invoke-virtual {v0, v2, v3}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 1075
    .line 1076
    .line 1077
    return-void

    .line 1078
    :cond_30
    move-object/from16 v2, p2

    .line 1079
    .line 1080
    check-cast v2, LM2/f;

    .line 1081
    .line 1082
    new-instance v3, LI1/i;

    .line 1083
    .line 1084
    const/4 v4, 0x1

    .line 1085
    invoke-direct {v3, v1, v0, v2, v4}, LI1/i;-><init>(LI1/j;Lh3/m;Lh3/o;I)V

    .line 1086
    .line 1087
    .line 1088
    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    .line 1089
    .line 1090
    .line 1091
    return-void

    .line 1092
    :pswitch_9
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1093
    .line 1094
    const-string v3, "onlyReachables"

    .line 1095
    .line 1096
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v4

    .line 1100
    if-eqz v4, :cond_31

    .line 1101
    .line 1102
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1103
    .line 1104
    .line 1105
    move-result-object v2

    .line 1106
    check-cast v2, Ljava/lang/Boolean;

    .line 1107
    .line 1108
    :cond_31
    const/16 v3, 0x12c

    .line 1109
    .line 1110
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v4

    .line 1114
    const-string v5, "reachableTimeout"

    .line 1115
    .line 1116
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v6

    .line 1120
    if-eqz v6, :cond_32

    .line 1121
    .line 1122
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v0

    .line 1126
    move-object v4, v0

    .line 1127
    check-cast v4, Ljava/lang/Integer;

    .line 1128
    .line 1129
    :cond_32
    new-instance v0, LT2/d;

    .line 1130
    .line 1131
    move-object/from16 v5, p2

    .line 1132
    .line 1133
    check-cast v5, LM2/f;

    .line 1134
    .line 1135
    const/4 v6, 0x4

    .line 1136
    invoke-direct {v0, v6, v2, v5}, LT2/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 1137
    .line 1138
    .line 1139
    if-eqz v4, :cond_33

    .line 1140
    .line 1141
    iget-object v3, v1, LI1/j;->p:LT2/d;

    .line 1142
    .line 1143
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1144
    .line 1145
    .line 1146
    move-result v2

    .line 1147
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 1148
    .line 1149
    .line 1150
    move-result v4

    .line 1151
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1152
    .line 1153
    .line 1154
    new-instance v5, LT2/c;

    .line 1155
    .line 1156
    invoke-direct {v5, v3, v4, v2, v0}, LT2/c;-><init>(LT2/d;IZLT2/d;)V

    .line 1157
    .line 1158
    .line 1159
    new-instance v0, Ljava/lang/Thread;

    .line 1160
    .line 1161
    invoke-direct {v0, v5}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 1162
    .line 1163
    .line 1164
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 1165
    .line 1166
    .line 1167
    return-void

    .line 1168
    :cond_33
    iget-object v4, v1, LI1/j;->p:LT2/d;

    .line 1169
    .line 1170
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1171
    .line 1172
    .line 1173
    move-result v2

    .line 1174
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1175
    .line 1176
    .line 1177
    new-instance v5, LT2/c;

    .line 1178
    .line 1179
    invoke-direct {v5, v4, v3, v2, v0}, LT2/c;-><init>(LT2/d;IZLT2/d;)V

    .line 1180
    .line 1181
    .line 1182
    new-instance v0, Ljava/lang/Thread;

    .line 1183
    .line 1184
    invoke-direct {v0, v5}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 1185
    .line 1186
    .line 1187
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 1188
    .line 1189
    .line 1190
    return-void

    .line 1191
    :pswitch_a
    iget-object v0, v1, LI1/j;->o:Landroid/content/Context;

    .line 1192
    .line 1193
    const-string v3, "android.permission.ACCESS_NETWORK_STATE"

    .line 1194
    .line 1195
    invoke-virtual {v0, v3}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 1196
    .line 1197
    .line 1198
    move-result v0

    .line 1199
    if-eqz v0, :cond_35

    .line 1200
    .line 1201
    iget-boolean v0, v1, LI1/j;->y:Z

    .line 1202
    .line 1203
    if-eqz v0, :cond_34

    .line 1204
    .line 1205
    move-object/from16 v0, p2

    .line 1206
    .line 1207
    check-cast v0, LM2/f;

    .line 1208
    .line 1209
    invoke-virtual {v0, v7, v6, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1210
    .line 1211
    .line 1212
    return-void

    .line 1213
    :cond_34
    const/4 v2, 0x1

    .line 1214
    iput-boolean v2, v1, LI1/j;->y:Z

    .line 1215
    .line 1216
    move-object/from16 v0, p2

    .line 1217
    .line 1218
    check-cast v0, LM2/f;

    .line 1219
    .line 1220
    iput-object v0, v1, LI1/j;->z:LM2/f;

    .line 1221
    .line 1222
    iget-object v0, v1, LI1/j;->q:Landroid/app/Activity;

    .line 1223
    .line 1224
    filled-new-array {v3}, [Ljava/lang/String;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v2

    .line 1228
    const v3, 0x3e9d28e

    .line 1229
    .line 1230
    .line 1231
    invoke-virtual {v0, v2, v3}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 1232
    .line 1233
    .line 1234
    return-void

    .line 1235
    :cond_35
    move-object/from16 v0, p2

    .line 1236
    .line 1237
    check-cast v0, LM2/f;

    .line 1238
    .line 1239
    invoke-virtual {v1, v0}, LI1/j;->a(LM2/f;)V

    .line 1240
    .line 1241
    .line 1242
    return-void

    .line 1243
    :pswitch_b
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1244
    .line 1245
    const/16 v3, 0x1a

    .line 1246
    .line 1247
    if-ge v0, v3, :cond_37

    .line 1248
    .line 1249
    iget-object v0, v1, LI1/j;->p:LT2/d;

    .line 1250
    .line 1251
    invoke-virtual {v0}, LT2/d;->m()Landroid/net/wifi/WifiConfiguration;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v0

    .line 1255
    if-eqz v0, :cond_36

    .line 1256
    .line 1257
    iget-object v0, v0, Landroid/net/wifi/WifiConfiguration;->preSharedKey:Ljava/lang/String;

    .line 1258
    .line 1259
    if-eqz v0, :cond_36

    .line 1260
    .line 1261
    move-object/from16 v2, p2

    .line 1262
    .line 1263
    check-cast v2, LM2/f;

    .line 1264
    .line 1265
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1266
    .line 1267
    .line 1268
    return-void

    .line 1269
    :cond_36
    move-object/from16 v0, p2

    .line 1270
    .line 1271
    check-cast v0, LM2/f;

    .line 1272
    .line 1273
    invoke-virtual {v0, v4, v5, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1274
    .line 1275
    .line 1276
    return-void

    .line 1277
    :cond_37
    iget-object v3, v1, LI1/j;->s:Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;

    .line 1278
    .line 1279
    const-string v4, "Exception [getWiFiAPPreSharedKey]"

    .line 1280
    .line 1281
    if-eqz v3, :cond_3a

    .line 1282
    .line 1283
    const/16 v5, 0x1e

    .line 1284
    .line 1285
    if-ge v0, v5, :cond_39

    .line 1286
    .line 1287
    invoke-static {v3}, LA2/a;->h(Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;)Landroid/net/wifi/WifiConfiguration;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v0

    .line 1291
    if-eqz v0, :cond_38

    .line 1292
    .line 1293
    iget-object v0, v0, Landroid/net/wifi/WifiConfiguration;->preSharedKey:Ljava/lang/String;

    .line 1294
    .line 1295
    move-object/from16 v2, p2

    .line 1296
    .line 1297
    check-cast v2, LM2/f;

    .line 1298
    .line 1299
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1300
    .line 1301
    .line 1302
    return-void

    .line 1303
    :cond_38
    move-object/from16 v0, p2

    .line 1304
    .line 1305
    check-cast v0, LM2/f;

    .line 1306
    .line 1307
    invoke-virtual {v0, v4, v14, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1308
    .line 1309
    .line 1310
    return-void

    .line 1311
    :cond_39
    invoke-static {v3}, LD1/a;->d(Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;)Landroid/net/wifi/SoftApConfiguration;

    .line 1312
    .line 1313
    .line 1314
    move-result-object v0

    .line 1315
    invoke-static {v0}, LD1/a;->v(Landroid/net/wifi/SoftApConfiguration;)Ljava/lang/String;

    .line 1316
    .line 1317
    .line 1318
    move-result-object v0

    .line 1319
    move-object/from16 v2, p2

    .line 1320
    .line 1321
    check-cast v2, LM2/f;

    .line 1322
    .line 1323
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1324
    .line 1325
    .line 1326
    return-void

    .line 1327
    :cond_3a
    move-object/from16 v0, p2

    .line 1328
    .line 1329
    check-cast v0, LM2/f;

    .line 1330
    .line 1331
    invoke-virtual {v0, v4, v11, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1332
    .line 1333
    .line 1334
    return-void

    .line 1335
    :pswitch_c
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1336
    .line 1337
    const/16 v5, 0x1d

    .line 1338
    .line 1339
    if-ge v0, v5, :cond_3b

    .line 1340
    .line 1341
    iget-object v0, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 1342
    .line 1343
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->disconnect()Z

    .line 1344
    .line 1345
    .line 1346
    move-result v10

    .line 1347
    goto :goto_b

    .line 1348
    :cond_3b
    iget-object v0, v1, LI1/j;->u:LI1/d;

    .line 1349
    .line 1350
    if-eqz v0, :cond_3c

    .line 1351
    .line 1352
    iget-object v0, v1, LI1/j;->o:Landroid/content/Context;

    .line 1353
    .line 1354
    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v0

    .line 1358
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 1359
    .line 1360
    iget-object v3, v1, LI1/j;->u:LI1/d;

    .line 1361
    .line 1362
    invoke-virtual {v0, v3}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 1363
    .line 1364
    .line 1365
    iput-object v2, v1, LI1/j;->u:LI1/d;

    .line 1366
    .line 1367
    iput-object v2, v1, LI1/j;->m:Landroid/net/Network;

    .line 1368
    .line 1369
    :goto_a
    const/4 v10, 0x1

    .line 1370
    goto :goto_b

    .line 1371
    :cond_3c
    iget-object v0, v1, LI1/j;->v:Ljava/util/ArrayList;

    .line 1372
    .line 1373
    if-eqz v0, :cond_3d

    .line 1374
    .line 1375
    iget-object v2, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 1376
    .line 1377
    invoke-static {v2, v0}, LE/L;->s(Landroid/net/wifi/WifiManager;Ljava/util/ArrayList;)I

    .line 1378
    .line 1379
    .line 1380
    move-result v0

    .line 1381
    if-nez v0, :cond_3e

    .line 1382
    .line 1383
    goto :goto_a

    .line 1384
    :cond_3d
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1385
    .line 1386
    .line 1387
    move-result-object v0

    .line 1388
    const-string v2, "Can\'t disconnect from WiFi, networkCallback and networkSuggestions is null."

    .line 1389
    .line 1390
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1391
    .line 1392
    .line 1393
    :cond_3e
    const/4 v10, 0x0

    .line 1394
    :goto_b
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1395
    .line 1396
    .line 1397
    move-result-object v0

    .line 1398
    move-object/from16 v2, p2

    .line 1399
    .line 1400
    check-cast v2, LM2/f;

    .line 1401
    .line 1402
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1403
    .line 1404
    .line 1405
    return-void

    .line 1406
    :pswitch_d
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1407
    .line 1408
    const/16 v4, 0x1a

    .line 1409
    .line 1410
    if-ge v3, v4, :cond_3f

    .line 1411
    .line 1412
    const-string v3, "hidden"

    .line 1413
    .line 1414
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1415
    .line 1416
    .line 1417
    move-result-object v0

    .line 1418
    check-cast v0, Ljava/lang/Boolean;

    .line 1419
    .line 1420
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1421
    .line 1422
    .line 1423
    move-result v0

    .line 1424
    iget-object v3, v1, LI1/j;->p:LT2/d;

    .line 1425
    .line 1426
    invoke-virtual {v3}, LT2/d;->m()Landroid/net/wifi/WifiConfiguration;

    .line 1427
    .line 1428
    .line 1429
    move-result-object v3

    .line 1430
    iput-boolean v0, v3, Landroid/net/wifi/WifiConfiguration;->hiddenSSID:Z

    .line 1431
    .line 1432
    iget-object v0, v1, LI1/j;->p:LT2/d;

    .line 1433
    .line 1434
    invoke-virtual {v0, v3}, LT2/d;->v(Landroid/net/wifi/WifiConfiguration;)V

    .line 1435
    .line 1436
    .line 1437
    move-object/from16 v0, p2

    .line 1438
    .line 1439
    check-cast v0, LM2/f;

    .line 1440
    .line 1441
    invoke-virtual {v0, v2}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1442
    .line 1443
    .line 1444
    return-void

    .line 1445
    :cond_3f
    const-string v0, "Setting SSID visibility is not supported on API level >= 26"

    .line 1446
    .line 1447
    move-object/from16 v3, p2

    .line 1448
    .line 1449
    check-cast v3, LM2/f;

    .line 1450
    .line 1451
    const-string v4, "Exception [setSSIDHidden]"

    .line 1452
    .line 1453
    invoke-virtual {v3, v4, v0, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1454
    .line 1455
    .line 1456
    return-void

    .line 1457
    :pswitch_e
    iget-object v0, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 1458
    .line 1459
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    .line 1460
    .line 1461
    .line 1462
    move-result-object v0

    .line 1463
    invoke-virtual {v0}, Landroid/net/wifi/WifiInfo;->getRssi()I

    .line 1464
    .line 1465
    .line 1466
    move-result v0

    .line 1467
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1468
    .line 1469
    .line 1470
    move-result-object v0

    .line 1471
    move-object/from16 v2, p2

    .line 1472
    .line 1473
    check-cast v2, LM2/f;

    .line 1474
    .line 1475
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1476
    .line 1477
    .line 1478
    return-void

    .line 1479
    :pswitch_f
    invoke-virtual {v0, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1480
    .line 1481
    .line 1482
    move-result-object v0

    .line 1483
    check-cast v0, Ljava/lang/String;

    .line 1484
    .line 1485
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1486
    .line 1487
    const/16 v4, 0x1a

    .line 1488
    .line 1489
    if-ge v3, v4, :cond_40

    .line 1490
    .line 1491
    iget-object v3, v1, LI1/j;->p:LT2/d;

    .line 1492
    .line 1493
    invoke-virtual {v3}, LT2/d;->m()Landroid/net/wifi/WifiConfiguration;

    .line 1494
    .line 1495
    .line 1496
    move-result-object v3

    .line 1497
    iput-object v0, v3, Landroid/net/wifi/WifiConfiguration;->SSID:Ljava/lang/String;

    .line 1498
    .line 1499
    iget-object v0, v1, LI1/j;->p:LT2/d;

    .line 1500
    .line 1501
    invoke-virtual {v0, v3}, LT2/d;->v(Landroid/net/wifi/WifiConfiguration;)V

    .line 1502
    .line 1503
    .line 1504
    move-object/from16 v0, p2

    .line 1505
    .line 1506
    check-cast v0, LM2/f;

    .line 1507
    .line 1508
    invoke-virtual {v0, v2}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1509
    .line 1510
    .line 1511
    return-void

    .line 1512
    :cond_40
    const-string v0, "Setting SSID name is not supported on API level >= 26"

    .line 1513
    .line 1514
    move-object/from16 v3, p2

    .line 1515
    .line 1516
    check-cast v3, LM2/f;

    .line 1517
    .line 1518
    const-string v4, "Exception [setWiFiAPSSID]"

    .line 1519
    .line 1520
    invoke-virtual {v3, v4, v0, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1521
    .line 1522
    .line 1523
    return-void

    .line 1524
    :pswitch_10
    iget-object v0, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 1525
    .line 1526
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    .line 1527
    .line 1528
    .line 1529
    move-result-object v0

    .line 1530
    invoke-virtual {v0}, Landroid/net/wifi/WifiInfo;->getIpAddress()I

    .line 1531
    .line 1532
    .line 1533
    move-result v0

    .line 1534
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1535
    .line 1536
    invoke-direct {v2, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1537
    .line 1538
    .line 1539
    const/4 v6, 0x4

    .line 1540
    new-array v3, v6, [Ljava/lang/String;

    .line 1541
    .line 1542
    ushr-int/lit8 v4, v0, 0x18

    .line 1543
    .line 1544
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v4

    .line 1548
    aput-object v4, v3, v18

    .line 1549
    .line 1550
    const v4, 0xffffff

    .line 1551
    .line 1552
    .line 1553
    and-int/2addr v4, v0

    .line 1554
    ushr-int/lit8 v4, v4, 0x10

    .line 1555
    .line 1556
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v4

    .line 1560
    aput-object v4, v3, v19

    .line 1561
    .line 1562
    const v4, 0xffff

    .line 1563
    .line 1564
    .line 1565
    and-int/2addr v4, v0

    .line 1566
    ushr-int/lit8 v4, v4, 0x8

    .line 1567
    .line 1568
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1569
    .line 1570
    .line 1571
    move-result-object v4

    .line 1572
    const/16 v20, 0x1

    .line 1573
    .line 1574
    aput-object v4, v3, v20

    .line 1575
    .line 1576
    and-int/lit16 v0, v0, 0xff

    .line 1577
    .line 1578
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1579
    .line 1580
    .line 1581
    move-result-object v0

    .line 1582
    const/16 v22, 0x0

    .line 1583
    .line 1584
    aput-object v0, v3, v22

    .line 1585
    .line 1586
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1587
    .line 1588
    .line 1589
    const-string v0, "."

    .line 1590
    .line 1591
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1592
    .line 1593
    .line 1594
    aget-object v4, v3, v20

    .line 1595
    .line 1596
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1597
    .line 1598
    .line 1599
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1600
    .line 1601
    .line 1602
    aget-object v4, v3, v19

    .line 1603
    .line 1604
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1605
    .line 1606
    .line 1607
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1608
    .line 1609
    .line 1610
    aget-object v0, v3, v18

    .line 1611
    .line 1612
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1613
    .line 1614
    .line 1615
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1616
    .line 1617
    .line 1618
    move-result-object v0

    .line 1619
    move-object/from16 v2, p2

    .line 1620
    .line 1621
    check-cast v2, LM2/f;

    .line 1622
    .line 1623
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1624
    .line 1625
    .line 1626
    return-void

    .line 1627
    :pswitch_11
    iget-object v0, v1, LI1/j;->o:Landroid/content/Context;

    .line 1628
    .line 1629
    invoke-virtual {v0, v13}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 1630
    .line 1631
    .line 1632
    move-result v0

    .line 1633
    if-eqz v0, :cond_42

    .line 1634
    .line 1635
    iget-boolean v0, v1, LI1/j;->y:Z

    .line 1636
    .line 1637
    if-eqz v0, :cond_41

    .line 1638
    .line 1639
    move-object/from16 v0, p2

    .line 1640
    .line 1641
    check-cast v0, LM2/f;

    .line 1642
    .line 1643
    invoke-virtual {v0, v7, v6, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1644
    .line 1645
    .line 1646
    return-void

    .line 1647
    :cond_41
    const/4 v2, 0x1

    .line 1648
    iput-boolean v2, v1, LI1/j;->y:Z

    .line 1649
    .line 1650
    move-object/from16 v0, p2

    .line 1651
    .line 1652
    check-cast v0, LM2/f;

    .line 1653
    .line 1654
    iput-object v0, v1, LI1/j;->z:LM2/f;

    .line 1655
    .line 1656
    iget-object v0, v1, LI1/j;->q:Landroid/app/Activity;

    .line 1657
    .line 1658
    filled-new-array {v13}, [Ljava/lang/String;

    .line 1659
    .line 1660
    .line 1661
    move-result-object v2

    .line 1662
    const v3, 0x3e9d28b

    .line 1663
    .line 1664
    .line 1665
    invoke-virtual {v0, v2, v3}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 1666
    .line 1667
    .line 1668
    return-void

    .line 1669
    :cond_42
    move-object/from16 v0, p2

    .line 1670
    .line 1671
    check-cast v0, LM2/f;

    .line 1672
    .line 1673
    invoke-virtual {v1, v0}, LI1/j;->c(LM2/f;)V

    .line 1674
    .line 1675
    .line 1676
    return-void

    .line 1677
    :pswitch_12
    iget-object v0, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 1678
    .line 1679
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    .line 1680
    .line 1681
    .line 1682
    move-result-object v0

    .line 1683
    invoke-virtual {v0}, Landroid/net/wifi/WifiInfo;->getSSID()Ljava/lang/String;

    .line 1684
    .line 1685
    .line 1686
    move-result-object v0

    .line 1687
    invoke-virtual {v0, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1688
    .line 1689
    .line 1690
    move-result v2

    .line 1691
    if-eqz v2, :cond_43

    .line 1692
    .line 1693
    invoke-virtual {v0, v12}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1694
    .line 1695
    .line 1696
    move-result v2

    .line 1697
    if-eqz v2, :cond_43

    .line 1698
    .line 1699
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1700
    .line 1701
    .line 1702
    move-result v2

    .line 1703
    const/4 v4, 0x1

    .line 1704
    sub-int/2addr v2, v4

    .line 1705
    invoke-virtual {v0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1706
    .line 1707
    .line 1708
    move-result-object v0

    .line 1709
    :cond_43
    move-object/from16 v2, p2

    .line 1710
    .line 1711
    check-cast v2, LM2/f;

    .line 1712
    .line 1713
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1714
    .line 1715
    .line 1716
    return-void

    .line 1717
    :pswitch_13
    iget-object v0, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 1718
    .line 1719
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    .line 1720
    .line 1721
    .line 1722
    move-result-object v0

    .line 1723
    invoke-virtual {v0}, Landroid/net/wifi/WifiInfo;->getFrequency()I

    .line 1724
    .line 1725
    .line 1726
    move-result v0

    .line 1727
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1728
    .line 1729
    .line 1730
    move-result-object v0

    .line 1731
    move-object/from16 v2, p2

    .line 1732
    .line 1733
    check-cast v2, LM2/f;

    .line 1734
    .line 1735
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1736
    .line 1737
    .line 1738
    return-void

    .line 1739
    :pswitch_14
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1740
    .line 1741
    const-string v3, "Exception [getWiFiAPSSID]"

    .line 1742
    .line 1743
    const/16 v4, 0x1a

    .line 1744
    .line 1745
    if-ge v0, v4, :cond_45

    .line 1746
    .line 1747
    iget-object v0, v1, LI1/j;->p:LT2/d;

    .line 1748
    .line 1749
    invoke-virtual {v0}, LT2/d;->m()Landroid/net/wifi/WifiConfiguration;

    .line 1750
    .line 1751
    .line 1752
    move-result-object v0

    .line 1753
    if-eqz v0, :cond_44

    .line 1754
    .line 1755
    iget-object v0, v0, Landroid/net/wifi/WifiConfiguration;->SSID:Ljava/lang/String;

    .line 1756
    .line 1757
    if-eqz v0, :cond_44

    .line 1758
    .line 1759
    move-object/from16 v2, p2

    .line 1760
    .line 1761
    check-cast v2, LM2/f;

    .line 1762
    .line 1763
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1764
    .line 1765
    .line 1766
    return-void

    .line 1767
    :cond_44
    const-string v0, "SSID not found"

    .line 1768
    .line 1769
    move-object/from16 v4, p2

    .line 1770
    .line 1771
    check-cast v4, LM2/f;

    .line 1772
    .line 1773
    invoke-virtual {v4, v3, v0, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1774
    .line 1775
    .line 1776
    return-void

    .line 1777
    :cond_45
    iget-object v4, v1, LI1/j;->s:Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;

    .line 1778
    .line 1779
    if-eqz v4, :cond_48

    .line 1780
    .line 1781
    const/16 v5, 0x1e

    .line 1782
    .line 1783
    if-ge v0, v5, :cond_47

    .line 1784
    .line 1785
    invoke-static {v4}, LA2/a;->h(Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;)Landroid/net/wifi/WifiConfiguration;

    .line 1786
    .line 1787
    .line 1788
    move-result-object v0

    .line 1789
    if-eqz v0, :cond_46

    .line 1790
    .line 1791
    iget-object v0, v0, Landroid/net/wifi/WifiConfiguration;->SSID:Ljava/lang/String;

    .line 1792
    .line 1793
    move-object/from16 v2, p2

    .line 1794
    .line 1795
    check-cast v2, LM2/f;

    .line 1796
    .line 1797
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1798
    .line 1799
    .line 1800
    return-void

    .line 1801
    :cond_46
    move-object/from16 v0, p2

    .line 1802
    .line 1803
    check-cast v0, LM2/f;

    .line 1804
    .line 1805
    invoke-virtual {v0, v3, v14, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1806
    .line 1807
    .line 1808
    return-void

    .line 1809
    :cond_47
    invoke-static {v4}, LD1/a;->d(Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;)Landroid/net/wifi/SoftApConfiguration;

    .line 1810
    .line 1811
    .line 1812
    move-result-object v0

    .line 1813
    invoke-static {v0}, LD1/a;->j(Landroid/net/wifi/SoftApConfiguration;)Ljava/lang/String;

    .line 1814
    .line 1815
    .line 1816
    move-result-object v0

    .line 1817
    move-object/from16 v2, p2

    .line 1818
    .line 1819
    check-cast v2, LM2/f;

    .line 1820
    .line 1821
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1822
    .line 1823
    .line 1824
    return-void

    .line 1825
    :cond_48
    move-object/from16 v0, p2

    .line 1826
    .line 1827
    check-cast v0, LM2/f;

    .line 1828
    .line 1829
    invoke-virtual {v0, v3, v11, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1830
    .line 1831
    .line 1832
    return-void

    .line 1833
    :pswitch_15
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1834
    .line 1835
    const/16 v4, 0x1a

    .line 1836
    .line 1837
    if-ge v3, v4, :cond_49

    .line 1838
    .line 1839
    const-string v3, "preSharedKey"

    .line 1840
    .line 1841
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1842
    .line 1843
    .line 1844
    move-result-object v0

    .line 1845
    check-cast v0, Ljava/lang/String;

    .line 1846
    .line 1847
    iget-object v3, v1, LI1/j;->p:LT2/d;

    .line 1848
    .line 1849
    invoke-virtual {v3}, LT2/d;->m()Landroid/net/wifi/WifiConfiguration;

    .line 1850
    .line 1851
    .line 1852
    move-result-object v3

    .line 1853
    iput-object v0, v3, Landroid/net/wifi/WifiConfiguration;->preSharedKey:Ljava/lang/String;

    .line 1854
    .line 1855
    iget-object v0, v1, LI1/j;->p:LT2/d;

    .line 1856
    .line 1857
    invoke-virtual {v0, v3}, LT2/d;->v(Landroid/net/wifi/WifiConfiguration;)V

    .line 1858
    .line 1859
    .line 1860
    move-object/from16 v0, p2

    .line 1861
    .line 1862
    check-cast v0, LM2/f;

    .line 1863
    .line 1864
    invoke-virtual {v0, v2}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1865
    .line 1866
    .line 1867
    return-void

    .line 1868
    :cond_49
    const-string v0, "Setting WiFi password is not supported on API level >= 26"

    .line 1869
    .line 1870
    move-object/from16 v3, p2

    .line 1871
    .line 1872
    check-cast v3, LM2/f;

    .line 1873
    .line 1874
    const-string v4, "Exception [setWiFiAPPreSharedKey]"

    .line 1875
    .line 1876
    invoke-virtual {v3, v4, v0, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1877
    .line 1878
    .line 1879
    return-void

    .line 1880
    :pswitch_16
    const/16 v22, 0x0

    .line 1881
    .line 1882
    invoke-virtual {v0, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1883
    .line 1884
    .line 1885
    move-result-object v3

    .line 1886
    check-cast v3, Ljava/lang/String;

    .line 1887
    .line 1888
    const-string v4, "bssid"

    .line 1889
    .line 1890
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1891
    .line 1892
    .line 1893
    move-result-object v4

    .line 1894
    check-cast v4, Ljava/lang/String;

    .line 1895
    .line 1896
    const-string v5, "password"

    .line 1897
    .line 1898
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1899
    .line 1900
    .line 1901
    move-result-object v5

    .line 1902
    check-cast v5, Ljava/lang/String;

    .line 1903
    .line 1904
    const-string v6, "security"

    .line 1905
    .line 1906
    invoke-virtual {v0, v6}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1907
    .line 1908
    .line 1909
    move-result-object v6

    .line 1910
    check-cast v6, Ljava/lang/String;

    .line 1911
    .line 1912
    const-string v7, "is_hidden"

    .line 1913
    .line 1914
    invoke-virtual {v0, v7}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 1915
    .line 1916
    .line 1917
    move-result-object v0

    .line 1918
    check-cast v0, Ljava/lang/Boolean;

    .line 1919
    .line 1920
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1921
    .line 1922
    const/16 v9, 0x1e

    .line 1923
    .line 1924
    if-lt v7, v9, :cond_4f

    .line 1925
    .line 1926
    invoke-static {}, LE/L;->e()Landroid/net/wifi/WifiNetworkSuggestion$Builder;

    .line 1927
    .line 1928
    .line 1929
    move-result-object v9

    .line 1930
    invoke-static {v9, v3}, LE/L;->p(Landroid/net/wifi/WifiNetworkSuggestion$Builder;Ljava/lang/String;)V

    .line 1931
    .line 1932
    .line 1933
    if-eqz v0, :cond_4a

    .line 1934
    .line 1935
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1936
    .line 1937
    .line 1938
    move-result v0

    .line 1939
    goto :goto_c

    .line 1940
    :cond_4a
    move/from16 v0, v22

    .line 1941
    .line 1942
    :goto_c
    invoke-static {v9, v0}, LE/L;->q(Landroid/net/wifi/WifiNetworkSuggestion$Builder;Z)V

    .line 1943
    .line 1944
    .line 1945
    if-eqz v4, :cond_4c

    .line 1946
    .line 1947
    invoke-static {v4}, LI1/j;->g(Ljava/lang/String;)Landroid/net/MacAddress;

    .line 1948
    .line 1949
    .line 1950
    move-result-object v0

    .line 1951
    if-nez v0, :cond_4b

    .line 1952
    .line 1953
    const-string v0, "Invalid BSSID representation"

    .line 1954
    .line 1955
    move-object/from16 v2, p2

    .line 1956
    .line 1957
    check-cast v2, LM2/f;

    .line 1958
    .line 1959
    invoke-virtual {v2, v8, v0, v10}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1960
    .line 1961
    .line 1962
    return-void

    .line 1963
    :cond_4b
    invoke-static {v9, v0}, LE/L;->o(Landroid/net/wifi/WifiNetworkSuggestion$Builder;Landroid/net/MacAddress;)V

    .line 1964
    .line 1965
    .line 1966
    :cond_4c
    if-eqz v6, :cond_4d

    .line 1967
    .line 1968
    invoke-virtual {v6}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 1969
    .line 1970
    .line 1971
    move-result-object v0

    .line 1972
    const-string v3, "WPA"

    .line 1973
    .line 1974
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1975
    .line 1976
    .line 1977
    move-result v0

    .line 1978
    if-eqz v0, :cond_4d

    .line 1979
    .line 1980
    invoke-static {v9, v5}, LE/L;->w(Landroid/net/wifi/WifiNetworkSuggestion$Builder;Ljava/lang/String;)V

    .line 1981
    .line 1982
    .line 1983
    goto :goto_d

    .line 1984
    :cond_4d
    if-eqz v6, :cond_4e

    .line 1985
    .line 1986
    invoke-virtual {v6}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 1987
    .line 1988
    .line 1989
    move-result-object v0

    .line 1990
    const-string v3, "WEP"

    .line 1991
    .line 1992
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1993
    .line 1994
    .line 1995
    move-result v0

    .line 1996
    if-eqz v0, :cond_4e

    .line 1997
    .line 1998
    const-string v0, "WEP is not supported for Android SDK "

    .line 1999
    .line 2000
    invoke-static {v7, v0}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    .line 2001
    .line 2002
    .line 2003
    move-result-object v0

    .line 2004
    move-object/from16 v2, p2

    .line 2005
    .line 2006
    check-cast v2, LM2/f;

    .line 2007
    .line 2008
    invoke-virtual {v2, v8, v0, v10}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2009
    .line 2010
    .line 2011
    return-void

    .line 2012
    :cond_4e
    :goto_d
    new-instance v0, Ljava/util/ArrayList;

    .line 2013
    .line 2014
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2015
    .line 2016
    .line 2017
    invoke-static {v9}, LI1/a;->f(Landroid/net/wifi/WifiNetworkSuggestion$Builder;)Landroid/net/wifi/WifiNetworkSuggestion;

    .line 2018
    .line 2019
    .line 2020
    move-result-object v3

    .line 2021
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2022
    .line 2023
    .line 2024
    new-instance v3, Landroid/os/Bundle;

    .line 2025
    .line 2026
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 2027
    .line 2028
    .line 2029
    const-string v4, "android.provider.extra.WIFI_NETWORK_LIST"

    .line 2030
    .line 2031
    invoke-virtual {v3, v4, v0}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 2032
    .line 2033
    .line 2034
    new-instance v0, Landroid/content/Intent;

    .line 2035
    .line 2036
    const-string v4, "android.settings.WIFI_ADD_NETWORKS"

    .line 2037
    .line 2038
    invoke-direct {v0, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 2039
    .line 2040
    .line 2041
    invoke-virtual {v0, v3}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 2042
    .line 2043
    .line 2044
    const/high16 v3, 0x10000000

    .line 2045
    .line 2046
    invoke-virtual {v0, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 2047
    .line 2048
    .line 2049
    iget-object v3, v1, LI1/j;->o:Landroid/content/Context;

    .line 2050
    .line 2051
    invoke-virtual {v3, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 2052
    .line 2053
    .line 2054
    move-object/from16 v0, p2

    .line 2055
    .line 2056
    check-cast v0, LM2/f;

    .line 2057
    .line 2058
    invoke-virtual {v0, v2}, LM2/f;->c(Ljava/lang/Object;)V

    .line 2059
    .line 2060
    .line 2061
    return-void

    .line 2062
    :cond_4f
    invoke-static {v3, v4, v5, v6, v0}, LI1/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Landroid/net/wifi/WifiConfiguration;

    .line 2063
    .line 2064
    .line 2065
    move-result-object v0

    .line 2066
    invoke-virtual {v1, v0}, LI1/j;->h(Landroid/net/wifi/WifiConfiguration;)I

    .line 2067
    .line 2068
    .line 2069
    move-result v0

    .line 2070
    const/4 v3, -0x1

    .line 2071
    if-ne v0, v3, :cond_50

    .line 2072
    .line 2073
    const-string v0, "Error updating network configuration"

    .line 2074
    .line 2075
    move-object/from16 v2, p2

    .line 2076
    .line 2077
    check-cast v2, LM2/f;

    .line 2078
    .line 2079
    invoke-virtual {v2, v8, v0, v10}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2080
    .line 2081
    .line 2082
    return-void

    .line 2083
    :cond_50
    move-object/from16 v0, p2

    .line 2084
    .line 2085
    check-cast v0, LM2/f;

    .line 2086
    .line 2087
    invoke-virtual {v0, v2}, LM2/f;->c(Ljava/lang/Object;)V

    .line 2088
    .line 2089
    .line 2090
    return-void

    .line 2091
    :pswitch_17
    const-string v3, "force"

    .line 2092
    .line 2093
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 2094
    .line 2095
    .line 2096
    move-result-object v0

    .line 2097
    check-cast v0, Ljava/lang/Boolean;

    .line 2098
    .line 2099
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2100
    .line 2101
    .line 2102
    move-result v0

    .line 2103
    iget-object v3, v1, LI1/j;->p:LT2/d;

    .line 2104
    .line 2105
    invoke-virtual {v3, v0}, LT2/d;->w(Z)V

    .line 2106
    .line 2107
    .line 2108
    move-object/from16 v0, p2

    .line 2109
    .line 2110
    check-cast v0, LM2/f;

    .line 2111
    .line 2112
    invoke-virtual {v0, v2}, LM2/f;->c(Ljava/lang/Object;)V

    .line 2113
    .line 2114
    .line 2115
    return-void

    .line 2116
    :pswitch_18
    const/16 v22, 0x0

    .line 2117
    .line 2118
    const-string v4, "useWifi"

    .line 2119
    .line 2120
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 2121
    .line 2122
    .line 2123
    move-result-object v0

    .line 2124
    check-cast v0, Ljava/lang/Boolean;

    .line 2125
    .line 2126
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2127
    .line 2128
    .line 2129
    move-result v0

    .line 2130
    iget-object v4, v1, LI1/j;->o:Landroid/content/Context;

    .line 2131
    .line 2132
    invoke-virtual {v4, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 2133
    .line 2134
    .line 2135
    move-result-object v3

    .line 2136
    check-cast v3, Landroid/net/ConnectivityManager;

    .line 2137
    .line 2138
    if-eqz v3, :cond_53

    .line 2139
    .line 2140
    if-eqz v0, :cond_52

    .line 2141
    .line 2142
    iget-object v0, v1, LI1/j;->m:Landroid/net/Network;

    .line 2143
    .line 2144
    if-eqz v0, :cond_51

    .line 2145
    .line 2146
    invoke-virtual {v3, v0}, Landroid/net/ConnectivityManager;->bindProcessToNetwork(Landroid/net/Network;)Z

    .line 2147
    .line 2148
    .line 2149
    move-result v0

    .line 2150
    move v11, v0

    .line 2151
    const/4 v10, 0x1

    .line 2152
    goto :goto_e

    .line 2153
    :cond_51
    new-instance v0, Landroid/net/NetworkRequest$Builder;

    .line 2154
    .line 2155
    invoke-direct {v0}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 2156
    .line 2157
    .line 2158
    const/4 v4, 0x1

    .line 2159
    invoke-virtual {v0, v4}, Landroid/net/NetworkRequest$Builder;->addTransportType(I)Landroid/net/NetworkRequest$Builder;

    .line 2160
    .line 2161
    .line 2162
    invoke-virtual {v0}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    .line 2163
    .line 2164
    .line 2165
    move-result-object v0

    .line 2166
    new-instance v2, LI1/h;

    .line 2167
    .line 2168
    move-object/from16 v5, p2

    .line 2169
    .line 2170
    check-cast v5, LM2/f;

    .line 2171
    .line 2172
    invoke-direct {v2, v1, v3, v5}, LI1/h;-><init>(LI1/j;Landroid/net/ConnectivityManager;LM2/f;)V

    .line 2173
    .line 2174
    .line 2175
    invoke-virtual {v3, v0, v2}, Landroid/net/ConnectivityManager;->requestNetwork(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 2176
    .line 2177
    .line 2178
    move v11, v4

    .line 2179
    move/from16 v10, v22

    .line 2180
    .line 2181
    goto :goto_e

    .line 2182
    :cond_52
    const/4 v4, 0x1

    .line 2183
    invoke-virtual {v3, v2}, Landroid/net/ConnectivityManager;->bindProcessToNetwork(Landroid/net/Network;)Z

    .line 2184
    .line 2185
    .line 2186
    move-result v0

    .line 2187
    move v11, v0

    .line 2188
    move v10, v4

    .line 2189
    goto :goto_e

    .line 2190
    :cond_53
    const/4 v4, 0x1

    .line 2191
    move v10, v4

    .line 2192
    move v11, v10

    .line 2193
    :goto_e
    if-eqz v10, :cond_57

    .line 2194
    .line 2195
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2196
    .line 2197
    .line 2198
    move-result-object v0

    .line 2199
    move-object/from16 v2, p2

    .line 2200
    .line 2201
    check-cast v2, LM2/f;

    .line 2202
    .line 2203
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 2204
    .line 2205
    .line 2206
    return-void

    .line 2207
    :pswitch_19
    const/4 v4, 0x1

    .line 2208
    const/16 v22, 0x0

    .line 2209
    .line 2210
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2211
    .line 2212
    const/16 v5, 0x1d

    .line 2213
    .line 2214
    if-ge v0, v5, :cond_55

    .line 2215
    .line 2216
    :try_start_2
    iget-object v0, v1, LI1/j;->p:LT2/d;

    .line 2217
    .line 2218
    invoke-virtual {v0}, LT2/d;->n()LT2/b;

    .line 2219
    .line 2220
    .line 2221
    move-result-object v0

    .line 2222
    sget-object v3, LT2/b;->n:LT2/b;

    .line 2223
    .line 2224
    if-ne v0, v3, :cond_54

    .line 2225
    .line 2226
    move v10, v4

    .line 2227
    goto :goto_f

    .line 2228
    :cond_54
    move/from16 v10, v22

    .line 2229
    .line 2230
    :goto_f
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2231
    .line 2232
    .line 2233
    move-result-object v0

    .line 2234
    move-object/from16 v3, p2

    .line 2235
    .line 2236
    check-cast v3, LM2/f;

    .line 2237
    .line 2238
    invoke-virtual {v3, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_2

    .line 2239
    .line 2240
    .line 2241
    goto :goto_11

    .line 2242
    :catch_2
    move-exception v0

    .line 2243
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 2244
    .line 2245
    .line 2246
    move-result-object v3

    .line 2247
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2248
    .line 2249
    .line 2250
    move-result-object v4

    .line 2251
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2252
    .line 2253
    .line 2254
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2255
    .line 2256
    .line 2257
    move-result-object v0

    .line 2258
    move-object/from16 v3, p2

    .line 2259
    .line 2260
    check-cast v3, LM2/f;

    .line 2261
    .line 2262
    const-string v4, "Exception [isWiFiAPEnabled]"

    .line 2263
    .line 2264
    invoke-virtual {v3, v4, v0, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2265
    .line 2266
    .line 2267
    goto :goto_11

    .line 2268
    :cond_55
    iget-object v0, v1, LI1/j;->s:Landroid/net/wifi/WifiManager$LocalOnlyHotspotReservation;

    .line 2269
    .line 2270
    if-eqz v0, :cond_56

    .line 2271
    .line 2272
    move v10, v4

    .line 2273
    goto :goto_10

    .line 2274
    :cond_56
    move/from16 v10, v22

    .line 2275
    .line 2276
    :goto_10
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2277
    .line 2278
    .line 2279
    move-result-object v0

    .line 2280
    move-object/from16 v2, p2

    .line 2281
    .line 2282
    check-cast v2, LM2/f;

    .line 2283
    .line 2284
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 2285
    .line 2286
    .line 2287
    :cond_57
    :goto_11
    return-void

    .line 2288
    :pswitch_1a
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2289
    .line 2290
    const/16 v5, 0x1d

    .line 2291
    .line 2292
    if-ge v3, v5, :cond_5a

    .line 2293
    .line 2294
    invoke-virtual {v0, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 2295
    .line 2296
    .line 2297
    move-result-object v0

    .line 2298
    check-cast v0, Ljava/lang/String;

    .line 2299
    .line 2300
    iget-object v2, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 2301
    .line 2302
    invoke-virtual {v2}, Landroid/net/wifi/WifiManager;->getConfiguredNetworks()Ljava/util/List;

    .line 2303
    .line 2304
    .line 2305
    move-result-object v2

    .line 2306
    new-instance v3, Ljava/lang/StringBuilder;

    .line 2307
    .line 2308
    invoke-direct {v3, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2309
    .line 2310
    .line 2311
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2312
    .line 2313
    .line 2314
    const/16 v0, 0x22

    .line 2315
    .line 2316
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2317
    .line 2318
    .line 2319
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2320
    .line 2321
    .line 2322
    move-result-object v0

    .line 2323
    if-eqz v2, :cond_59

    .line 2324
    .line 2325
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2326
    .line 2327
    .line 2328
    move-result-object v2

    .line 2329
    :cond_58
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 2330
    .line 2331
    .line 2332
    move-result v3

    .line 2333
    if-eqz v3, :cond_59

    .line 2334
    .line 2335
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2336
    .line 2337
    .line 2338
    move-result-object v3

    .line 2339
    check-cast v3, Landroid/net/wifi/WifiConfiguration;

    .line 2340
    .line 2341
    iget-object v3, v3, Landroid/net/wifi/WifiConfiguration;->SSID:Ljava/lang/String;

    .line 2342
    .line 2343
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2344
    .line 2345
    .line 2346
    move-result v3

    .line 2347
    if-eqz v3, :cond_58

    .line 2348
    .line 2349
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2350
    .line 2351
    move-object/from16 v2, p2

    .line 2352
    .line 2353
    check-cast v2, LM2/f;

    .line 2354
    .line 2355
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 2356
    .line 2357
    .line 2358
    return-void

    .line 2359
    :cond_59
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2360
    .line 2361
    move-object/from16 v2, p2

    .line 2362
    .line 2363
    check-cast v2, LM2/f;

    .line 2364
    .line 2365
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 2366
    .line 2367
    .line 2368
    return-void

    .line 2369
    :cond_5a
    const-string v0, "isRegisteredWifiNetwork not supported for Android SDK "

    .line 2370
    .line 2371
    invoke-static {v3, v0}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    .line 2372
    .line 2373
    .line 2374
    move-result-object v0

    .line 2375
    move-object/from16 v3, p2

    .line 2376
    .line 2377
    check-cast v3, LM2/f;

    .line 2378
    .line 2379
    invoke-virtual {v3, v8, v0, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2380
    .line 2381
    .line 2382
    return-void

    .line 2383
    :sswitch_data_0
    .sparse-switch
        -0x76f62993 -> :sswitch_1a
        -0x704d308d -> :sswitch_19
        -0x69e24f1f -> :sswitch_18
        -0x67e6ee6c -> :sswitch_17
        -0x5af6e94a -> :sswitch_16
        -0x45568b63 -> :sswitch_15
        -0x2610446b -> :sswitch_14
        -0x4bf095a -> :sswitch_13
        -0x47b102f -> :sswitch_12
        -0x366dba7 -> :sswitch_11
        0x5db1afd -> :sswitch_10
        0x81409a1 -> :sswitch_f
        0xa74cf2c -> :sswitch_e
        0x18c3e6e7 -> :sswitch_d
        0x1f9d589c -> :sswitch_c
        0x237df291 -> :sswitch_b
        0x23b734ff -> :sswitch_a
        0x2ff2f2ff -> :sswitch_9
        0x35b6e5ac -> :sswitch_8
        0x38b478ea -> :sswitch_7
        0x514e147f -> :sswitch_6
        0x5ea99b3b -> :sswitch_5
        0x60d50635 -> :sswitch_4
        0x64171797 -> :sswitch_3
        0x7429a127 -> :sswitch_2
        0x7d80d2b7 -> :sswitch_1
        0x7dc9ddaf -> :sswitch_0
    .end sparse-switch

    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onReattachedToActivityForConfigChanges(Le3/b;)V
    .locals 1

    .line 1
    check-cast p1, Lk/W0;

    .line 2
    .line 3
    iget-object v0, p1, Lk/W0;->k:Landroid/content/Context;

    .line 4
    .line 5
    check-cast v0, Landroid/app/Activity;

    .line 6
    .line 7
    iput-object v0, p0, LI1/j;->q:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-virtual {p1, p0}, Lk/W0;->b(Lh3/s;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final s(Ljava/lang/Object;Lh3/g;)V
    .locals 2

    .line 1
    iget-object p1, p0, LI1/j;->o:Landroid/content/Context;

    .line 2
    .line 3
    const-string v0, "android.permission.ACCESS_FINE_LOCATION"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    iget-boolean p1, p0, LI1/j;->y:Z

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, LI1/j;->y:Z

    .line 18
    .line 19
    iget-object p1, p0, LI1/j;->A:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LI1/j;->q:Landroid/app/Activity;

    .line 28
    .line 29
    filled-new-array {v0}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    const v0, 0x3e9d28c

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p2, v0}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    new-instance p1, LI1/f;

    .line 41
    .line 42
    invoke-direct {p1, p0, p2}, LI1/f;-><init>(LI1/j;Lh3/g;)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, LI1/j;->r:LI1/f;

    .line 46
    .line 47
    iget-object p2, p0, LI1/j;->o:Landroid/content/Context;

    .line 48
    .line 49
    new-instance v0, Landroid/content/IntentFilter;

    .line 50
    .line 51
    const-string v1, "android.net.wifi.SCAN_RESULTS"

    .line 52
    .line 53
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, p1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 57
    .line 58
    .line 59
    return-void
.end method
