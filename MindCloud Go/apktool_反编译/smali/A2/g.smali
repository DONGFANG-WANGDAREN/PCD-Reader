.class public final LA2/g;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LA2/l;


# direct methods
.method public synthetic constructor <init>(LA2/l;I)V
    .locals 0

    .line 1
    iput p2, p0, LA2/g;->a:I

    iput-object p1, p0, LA2/g;->b:LA2/l;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 10

    .line 1
    iget p1, p0, LA2/g;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LA2/g;->b:LA2/l;

    .line 7
    .line 8
    iget-object v0, p1, LA2/l;->u:Ljava/util/concurrent/ConcurrentHashMap;

    .line 9
    .line 10
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_7

    .line 15
    .line 16
    const-string v2, "android.bluetooth.device.action.BOND_STATE_CHANGED"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto/16 :goto_6

    .line 25
    .line 26
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 27
    .line 28
    const/16 v2, 0x21

    .line 29
    .line 30
    if-lt v1, v2, :cond_1

    .line 31
    .line 32
    invoke-static {p2}, LA2/b;->m(Landroid/content/Intent;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Landroid/bluetooth/BluetoothDevice;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const-string v1, "android.bluetooth.device.extra.DEVICE"

    .line 40
    .line 41
    invoke-virtual {p2, v1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Landroid/bluetooth/BluetoothDevice;

    .line 46
    .line 47
    :goto_0
    const-string v2, "android.bluetooth.device.extra.BOND_STATE"

    .line 48
    .line 49
    const/high16 v3, -0x80000000

    .line 50
    .line 51
    invoke-virtual {p2, v2, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    const-string v3, "android.bluetooth.device.extra.PREVIOUS_BOND_STATE"

    .line 56
    .line 57
    const/4 v4, -0x1

    .line 58
    invoke-virtual {p2, v3, v4}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    new-instance v3, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    const-string v4, "OnBondStateChanged: "

    .line 65
    .line 66
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string v4, "bond-none"

    .line 70
    .line 71
    const-string v5, "bonding"

    .line 72
    .line 73
    const-string v6, "bonded"

    .line 74
    .line 75
    const-string v7, ")"

    .line 76
    .line 77
    const-string v8, "UNKNOWN_BOND_STATE ("

    .line 78
    .line 79
    packed-switch v2, :pswitch_data_1

    .line 80
    .line 81
    .line 82
    invoke-static {v8, v2, v7}, LA2/j;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    goto :goto_1

    .line 87
    :pswitch_0
    move-object v9, v6

    .line 88
    goto :goto_1

    .line 89
    :pswitch_1
    move-object v9, v5

    .line 90
    goto :goto_1

    .line 91
    :pswitch_2
    move-object v9, v4

    .line 92
    :goto_1
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v9, " prev: "

    .line 96
    .line 97
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    packed-switch p2, :pswitch_data_2

    .line 101
    .line 102
    .line 103
    invoke-static {v8, p2, v7}, LA2/j;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    goto :goto_2

    .line 108
    :pswitch_3
    move-object v4, v6

    .line 109
    goto :goto_2

    .line 110
    :pswitch_4
    move-object v4, v5

    .line 111
    :goto_2
    :pswitch_5
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    const/4 v4, 0x5

    .line 119
    invoke-virtual {p1, v4, v3}, LA2/l;->v(ILjava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    const/16 v4, 0xb

    .line 127
    .line 128
    if-ne v2, v4, :cond_2

    .line 129
    .line 130
    invoke-virtual {v0, v3, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_2
    invoke-virtual {v0, v3}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    :goto_3
    new-instance v0, Ljava/util/HashMap;

    .line 138
    .line 139
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 140
    .line 141
    .line 142
    const-string v1, "remote_id"

    .line 143
    .line 144
    invoke-virtual {v0, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    const/4 v1, 0x1

    .line 148
    const/4 v3, 0x2

    .line 149
    const/4 v5, 0x0

    .line 150
    const/16 v6, 0xc

    .line 151
    .line 152
    if-eq v2, v4, :cond_4

    .line 153
    .line 154
    if-eq v2, v6, :cond_3

    .line 155
    .line 156
    move v2, v5

    .line 157
    goto :goto_4

    .line 158
    :cond_3
    move v2, v3

    .line 159
    goto :goto_4

    .line 160
    :cond_4
    move v2, v1

    .line 161
    :goto_4
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    const-string v7, "bond_state"

    .line 166
    .line 167
    invoke-virtual {v0, v7, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    if-eq p2, v4, :cond_6

    .line 171
    .line 172
    if-eq p2, v6, :cond_5

    .line 173
    .line 174
    move v1, v5

    .line 175
    goto :goto_5

    .line 176
    :cond_5
    move v1, v3

    .line 177
    :cond_6
    :goto_5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    const-string v1, "prev_state"

    .line 182
    .line 183
    invoke-virtual {v0, v1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    const-string p2, "OnBondStateChanged"

    .line 187
    .line 188
    invoke-virtual {p1, p2, v0}, LA2/l;->s(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 189
    .line 190
    .line 191
    :cond_7
    :goto_6
    return-void

    .line 192
    :pswitch_6
    iget-object p1, p0, LA2/g;->b:LA2/l;

    .line 193
    .line 194
    iget-object v0, p1, LA2/l;->v:Ljava/util/concurrent/ConcurrentHashMap;

    .line 195
    .line 196
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    if-eqz v1, :cond_b

    .line 201
    .line 202
    const-string v2, "android.bluetooth.device.action.PAIRING_REQUEST"

    .line 203
    .line 204
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    if-nez v1, :cond_8

    .line 209
    .line 210
    goto :goto_8

    .line 211
    :cond_8
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 212
    .line 213
    const/16 v2, 0x21

    .line 214
    .line 215
    if-lt v1, v2, :cond_9

    .line 216
    .line 217
    invoke-static {p2}, LA2/b;->m(Landroid/content/Intent;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    check-cast p2, Landroid/bluetooth/BluetoothDevice;

    .line 222
    .line 223
    goto :goto_7

    .line 224
    :cond_9
    const-string v1, "android.bluetooth.device.extra.DEVICE"

    .line 225
    .line 226
    invoke-virtual {p2, v1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    check-cast p2, Landroid/bluetooth/BluetoothDevice;

    .line 231
    .line 232
    :goto_7
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    if-eqz v2, :cond_b

    .line 241
    .line 242
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    check-cast v2, [B

    .line 247
    .line 248
    new-instance v3, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    const-string v4, "Setting PIN code for "

    .line 251
    .line 252
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    const-string v4, ": "

    .line 259
    .line 260
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-static {v2}, LA2/l;->c([B)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    const/4 v4, 0x5

    .line 275
    invoke-virtual {p1, v4, v3}, LA2/l;->v(ILjava/lang/String;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p2, v2}, Landroid/bluetooth/BluetoothDevice;->setPin([B)Z

    .line 279
    .line 280
    .line 281
    move-result p2

    .line 282
    if-nez p2, :cond_a

    .line 283
    .line 284
    new-instance p2, Ljava/lang/StringBuilder;

    .line 285
    .line 286
    const-string v2, "setPin() failed on "

    .line 287
    .line 288
    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object p2

    .line 298
    const/4 v2, 0x2

    .line 299
    invoke-virtual {p1, v2, p2}, LA2/l;->v(ILjava/lang/String;)V

    .line 300
    .line 301
    .line 302
    :cond_a
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    :cond_b
    :goto_8
    return-void

    .line 306
    :pswitch_7
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    if-eqz p1, :cond_f

    .line 311
    .line 312
    const-string v0, "android.bluetooth.adapter.action.STATE_CHANGED"

    .line 313
    .line 314
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result p1

    .line 318
    if-nez p1, :cond_c

    .line 319
    .line 320
    goto/16 :goto_b

    .line 321
    .line 322
    :cond_c
    const-string p1, "android.bluetooth.adapter.extra.STATE"

    .line 323
    .line 324
    const/high16 v0, -0x80000000

    .line 325
    .line 326
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 327
    .line 328
    .line 329
    move-result p1

    .line 330
    new-instance p2, Ljava/lang/StringBuilder;

    .line 331
    .line 332
    const-string v0, "OnAdapterStateChanged: "

    .line 333
    .line 334
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    packed-switch p1, :pswitch_data_3

    .line 338
    .line 339
    .line 340
    const-string v0, "UNKNOWN_ADAPTER_STATE ("

    .line 341
    .line 342
    const-string v1, ")"

    .line 343
    .line 344
    invoke-static {v0, p1, v1}, LA2/j;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    goto :goto_9

    .line 349
    :pswitch_8
    const-string v0, "turningOff"

    .line 350
    .line 351
    goto :goto_9

    .line 352
    :pswitch_9
    const-string v0, "on"

    .line 353
    .line 354
    goto :goto_9

    .line 355
    :pswitch_a
    const-string v0, "turningOn"

    .line 356
    .line 357
    goto :goto_9

    .line 358
    :pswitch_b
    const-string v0, "off"

    .line 359
    .line 360
    :goto_9
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object p2

    .line 367
    iget-object v0, p0, LA2/g;->b:LA2/l;

    .line 368
    .line 369
    const/4 v1, 0x5

    .line 370
    invoke-virtual {v0, v1, p2}, LA2/l;->v(ILjava/lang/String;)V

    .line 371
    .line 372
    .line 373
    const/16 p2, 0xc

    .line 374
    .line 375
    const/4 v2, 0x0

    .line 376
    if-ne p1, p2, :cond_d

    .line 377
    .line 378
    iget-object p2, v0, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 379
    .line 380
    if-eqz p2, :cond_d

    .line 381
    .line 382
    iget-boolean v3, v0, LA2/l;->o:Z

    .line 383
    .line 384
    if-eqz v3, :cond_d

    .line 385
    .line 386
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothAdapter;->getBluetoothLeScanner()Landroid/bluetooth/le/BluetoothLeScanner;

    .line 387
    .line 388
    .line 389
    move-result-object p2

    .line 390
    if-eqz p2, :cond_d

    .line 391
    .line 392
    const-string v3, "calling stopScan (Bluetooth Restarted)"

    .line 393
    .line 394
    invoke-virtual {v0, v1, v3}, LA2/l;->v(ILjava/lang/String;)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v0}, LA2/l;->q()Landroid/bluetooth/le/ScanCallback;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    invoke-virtual {p2, v3}, Landroid/bluetooth/le/BluetoothLeScanner;->stopScan(Landroid/bluetooth/le/ScanCallback;)V

    .line 402
    .line 403
    .line 404
    iput-boolean v2, v0, LA2/l;->o:Z

    .line 405
    .line 406
    :cond_d
    new-instance p2, Ljava/util/HashMap;

    .line 407
    .line 408
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 409
    .line 410
    .line 411
    packed-switch p1, :pswitch_data_4

    .line 412
    .line 413
    .line 414
    move v1, v2

    .line 415
    goto :goto_a

    .line 416
    :pswitch_c
    const/4 v1, 0x4

    .line 417
    goto :goto_a

    .line 418
    :pswitch_d
    const/4 v1, 0x3

    .line 419
    goto :goto_a

    .line 420
    :pswitch_e
    const/4 v1, 0x6

    .line 421
    :goto_a
    :pswitch_f
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 422
    .line 423
    .line 424
    move-result-object v1

    .line 425
    const-string v2, "adapter_state"

    .line 426
    .line 427
    invoke-virtual {p2, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    const-string v1, "OnAdapterStateChanged"

    .line 431
    .line 432
    invoke-virtual {v0, v1, p2}, LA2/l;->s(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 433
    .line 434
    .line 435
    const/16 p2, 0xd

    .line 436
    .line 437
    if-eq p1, p2, :cond_e

    .line 438
    .line 439
    const/16 p2, 0xa

    .line 440
    .line 441
    if-ne p1, p2, :cond_f

    .line 442
    .line 443
    :cond_e
    const-string p1, "adapterTurnOff"

    .line 444
    .line 445
    invoke-virtual {v0, p1}, LA2/l;->k(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    :cond_f
    :goto_b
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0xa
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0xa
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0xa
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0xa
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_f
    .end packed-switch
.end method
