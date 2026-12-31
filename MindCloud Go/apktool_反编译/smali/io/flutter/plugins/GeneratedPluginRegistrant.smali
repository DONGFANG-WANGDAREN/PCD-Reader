.class public final Lio/flutter/plugins/GeneratedPluginRegistrant;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "GeneratedPluginRegistrant"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static registerWith(LX2/c;)V
    .locals 3

    .line 1
    const-string v0, "GeneratedPluginRegistrant"

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 4
    .line 5
    new-instance v2, Lf4/d;

    .line 6
    .line 7
    invoke-direct {v2}, Lf4/d;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception v1

    .line 15
    const-string v2, "Error registering plugin audioplayers_android, xyz.luan.audioplayers.AudioplayersPlugin"

    .line 16
    .line 17
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 18
    .line 19
    .line 20
    :goto_0
    :try_start_1
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 21
    .line 22
    new-instance v2, Le4/a;

    .line 23
    .line 24
    invoke-direct {v2}, Le4/a;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :catch_1
    move-exception v1

    .line 32
    const-string v2, "Error registering plugin charset_converter, pl.pr0gramista.charset_converter.CharsetConverterPlugin"

    .line 33
    .line 34
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 35
    .line 36
    .line 37
    :goto_1
    :try_start_2
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 38
    .line 39
    new-instance v2, LN2/c;

    .line 40
    .line 41
    invoke-direct {v2}, LN2/c;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :catch_2
    move-exception v1

    .line 49
    const-string v2, "Error registering plugin connectivity_plus, dev.fluttercommunity.plus.connectivity.ConnectivityPlugin"

    .line 50
    .line 51
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    :goto_2
    :try_start_3
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 55
    .line 56
    new-instance v2, LM2/g;

    .line 57
    .line 58
    invoke-direct {v2}, LM2/g;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :catch_3
    move-exception v1

    .line 66
    const-string v2, "Error registering plugin file_picker, com.mr.flutter.plugin.filepicker.FilePickerPlugin"

    .line 67
    .line 68
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 69
    .line 70
    .line 71
    :goto_3
    :try_start_4
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 72
    .line 73
    new-instance v2, LA2/l;

    .line 74
    .line 75
    invoke-direct {v2}, LA2/l;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 79
    .line 80
    .line 81
    goto :goto_4

    .line 82
    :catch_4
    move-exception v1

    .line 83
    const-string v2, "Error registering plugin flutter_blue_plus_android, com.lib.flutter_blue_plus.FlutterBluePlusPlugin"

    .line 84
    .line 85
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 86
    .line 87
    .line 88
    :goto_4
    :try_start_5
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 89
    .line 90
    new-instance v2, LU2/d;

    .line 91
    .line 92
    invoke-direct {v2}, LU2/d;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    .line 96
    .line 97
    .line 98
    goto :goto_5

    .line 99
    :catch_5
    move-exception v1

    .line 100
    const-string v2, "Error registering plugin flutter_pdfview, io.endigo.plugins.pdfviewflutter.PDFViewFlutterPlugin"

    .line 101
    .line 102
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 103
    .line 104
    .line 105
    :goto_5
    :try_start_6
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 106
    .line 107
    new-instance v2, Lm3/a;

    .line 108
    .line 109
    invoke-direct {v2}, Lm3/a;-><init>()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_6

    .line 113
    .line 114
    .line 115
    goto :goto_6

    .line 116
    :catch_6
    move-exception v1

    .line 117
    const-string v2, "Error registering plugin flutter_plugin_android_lifecycle, io.flutter.plugins.flutter_plugin_android_lifecycle.FlutterAndroidLifecyclePlugin"

    .line 118
    .line 119
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 120
    .line 121
    .line 122
    :goto_6
    :try_start_7
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 123
    .line 124
    new-instance v2, LJ1/d;

    .line 125
    .line 126
    invoke-direct {v2}, LJ1/d;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_7

    .line 130
    .line 131
    .line 132
    goto :goto_7

    .line 133
    :catch_7
    move-exception v1

    .line 134
    const-string v2, "Error registering plugin geolocator_android, com.baseflow.geolocator.GeolocatorPlugin"

    .line 135
    .line 136
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 137
    .line 138
    .line 139
    :goto_7
    :try_start_8
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 140
    .line 141
    new-instance v2, Ln3/q;

    .line 142
    .line 143
    invoke-direct {v2}, Ln3/q;-><init>()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_8

    .line 147
    .line 148
    .line 149
    goto :goto_8

    .line 150
    :catch_8
    move-exception v1

    .line 151
    const-string v2, "Error registering plugin image_picker_android, io.flutter.plugins.imagepicker.ImagePickerPlugin"

    .line 152
    .line 153
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 154
    .line 155
    .line 156
    :goto_8
    :try_start_9
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 157
    .line 158
    new-instance v2, Lcom/github/dart_lang/jni/JniPlugin;

    .line 159
    .line 160
    invoke-direct {v2}, Lcom/github/dart_lang/jni/JniPlugin;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_9

    .line 164
    .line 165
    .line 166
    goto :goto_9

    .line 167
    :catch_9
    move-exception v1

    .line 168
    const-string v2, "Error registering plugin jni, com.github.dart_lang.jni.JniPlugin"

    .line 169
    .line 170
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 171
    .line 172
    .line 173
    :goto_9
    :try_start_a
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 174
    .line 175
    new-instance v2, LO2/a;

    .line 176
    .line 177
    invoke-direct {v2}, LO2/a;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_a

    .line 181
    .line 182
    .line 183
    goto :goto_a

    .line 184
    :catch_a
    move-exception v1

    .line 185
    const-string v2, "Error registering plugin network_info_plus, dev.fluttercommunity.plus.network_info.NetworkInfoPlusPlugin"

    .line 186
    .line 187
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 188
    .line 189
    .line 190
    :goto_a
    :try_start_b
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 191
    .line 192
    new-instance v2, LO1/a;

    .line 193
    .line 194
    invoke-direct {v2}, LO1/a;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_b

    .line 198
    .line 199
    .line 200
    goto :goto_b

    .line 201
    :catch_b
    move-exception v1

    .line 202
    const-string v2, "Error registering plugin open_filex, com.crazecoder.openfile.OpenFilePlugin"

    .line 203
    .line 204
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 205
    .line 206
    .line 207
    :goto_b
    :try_start_c
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 208
    .line 209
    new-instance v2, LP2/b;

    .line 210
    .line 211
    invoke-direct {v2}, LP2/b;-><init>()V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_c

    .line 215
    .line 216
    .line 217
    goto :goto_c

    .line 218
    :catch_c
    move-exception v1

    .line 219
    const-string v2, "Error registering plugin package_info_plus, dev.fluttercommunity.plus.packageinfo.PackageInfoPlugin"

    .line 220
    .line 221
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 222
    .line 223
    .line 224
    :goto_c
    :try_start_d
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 225
    .line 226
    new-instance v2, Lo3/d;

    .line 227
    .line 228
    invoke-direct {v2}, Lo3/d;-><init>()V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_d

    .line 232
    .line 233
    .line 234
    goto :goto_d

    .line 235
    :catch_d
    move-exception v1

    .line 236
    const-string v2, "Error registering plugin path_provider_android, io.flutter.plugins.pathprovider.PathProviderPlugin"

    .line 237
    .line 238
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 239
    .line 240
    .line 241
    :goto_d
    :try_start_e
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 242
    .line 243
    new-instance v2, LN1/a;

    .line 244
    .line 245
    invoke-direct {v2}, LN1/a;-><init>()V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_e

    .line 249
    .line 250
    .line 251
    goto :goto_e

    .line 252
    :catch_e
    move-exception v1

    .line 253
    const-string v2, "Error registering plugin permission_handler_android, com.baseflow.permissionhandler.PermissionHandlerPlugin"

    .line 254
    .line 255
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 256
    .line 257
    .line 258
    :goto_e
    :try_start_f
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 259
    .line 260
    new-instance v2, LB2/c;

    .line 261
    .line 262
    invoke-direct {v2}, LB2/c;-><init>()V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_f

    .line 266
    .line 267
    .line 268
    goto :goto_f

    .line 269
    :catch_f
    move-exception v1

    .line 270
    const-string v2, "Error registering plugin record_android, com.llfbandit.record.RecordPlugin"

    .line 271
    .line 272
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 273
    .line 274
    .line 275
    :goto_f
    :try_start_10
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 276
    .line 277
    new-instance v2, Lio/sentry/flutter/SentryFlutterPlugin;

    .line 278
    .line 279
    invoke-direct {v2}, Lio/sentry/flutter/SentryFlutterPlugin;-><init>()V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_10

    .line 283
    .line 284
    .line 285
    goto :goto_10

    .line 286
    :catch_10
    move-exception v1

    .line 287
    const-string v2, "Error registering plugin sentry_flutter, io.sentry.flutter.SentryFlutterPlugin"

    .line 288
    .line 289
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 290
    .line 291
    .line 292
    :goto_10
    :try_start_11
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 293
    .line 294
    new-instance v2, LQ2/c;

    .line 295
    .line 296
    invoke-direct {v2}, LQ2/c;-><init>()V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_11

    .line 300
    .line 301
    .line 302
    goto :goto_11

    .line 303
    :catch_11
    move-exception v1

    .line 304
    const-string v2, "Error registering plugin share_plus, dev.fluttercommunity.plus.share.SharePlusPlugin"

    .line 305
    .line 306
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 307
    .line 308
    .line 309
    :goto_11
    :try_start_12
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 310
    .line 311
    new-instance v2, Lp3/I;

    .line 312
    .line 313
    invoke-direct {v2}, Lp3/I;-><init>()V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_12

    .line 317
    .line 318
    .line 319
    goto :goto_12

    .line 320
    :catch_12
    move-exception v1

    .line 321
    const-string v2, "Error registering plugin shared_preferences_android, io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin"

    .line 322
    .line 323
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 324
    .line 325
    .line 326
    :goto_12
    :try_start_13
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 327
    .line 328
    new-instance v2, Lq3/f;

    .line 329
    .line 330
    invoke-direct {v2}, Lq3/f;-><init>()V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_13

    .line 334
    .line 335
    .line 336
    goto :goto_13

    .line 337
    :catch_13
    move-exception v1

    .line 338
    const-string v2, "Error registering plugin url_launcher_android, io.flutter.plugins.urllauncher.UrlLauncherPlugin"

    .line 339
    .line 340
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 341
    .line 342
    .line 343
    :goto_13
    :try_start_14
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 344
    .line 345
    new-instance v2, Lr3/C;

    .line 346
    .line 347
    invoke-direct {v2}, Lr3/C;-><init>()V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_14

    .line 351
    .line 352
    .line 353
    goto :goto_14

    .line 354
    :catch_14
    move-exception v1

    .line 355
    const-string v2, "Error registering plugin video_player_android, io.flutter.plugins.videoplayer.VideoPlayerPlugin"

    .line 356
    .line 357
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 358
    .line 359
    .line 360
    :goto_14
    :try_start_15
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 361
    .line 362
    new-instance v2, LR2/c;

    .line 363
    .line 364
    invoke-direct {v2}, LR2/c;-><init>()V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_15

    .line 368
    .line 369
    .line 370
    goto :goto_15

    .line 371
    :catch_15
    move-exception v1

    .line 372
    const-string v2, "Error registering plugin wakelock_plus, dev.fluttercommunity.plus.wakelock.WakelockPlusPlugin"

    .line 373
    .line 374
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 375
    .line 376
    .line 377
    :goto_15
    :try_start_16
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 378
    .line 379
    new-instance v2, Lu3/O;

    .line 380
    .line 381
    invoke-direct {v2}, Lu3/O;-><init>()V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_16

    .line 385
    .line 386
    .line 387
    goto :goto_16

    .line 388
    :catch_16
    move-exception v1

    .line 389
    const-string v2, "Error registering plugin webview_flutter_android, io.flutter.plugins.webviewflutter.WebViewFlutterPlugin"

    .line 390
    .line 391
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 392
    .line 393
    .line 394
    :goto_16
    :try_start_17
    iget-object v1, p0, LX2/c;->d:LX2/d;

    .line 395
    .line 396
    new-instance v2, LI1/j;

    .line 397
    .line 398
    invoke-direct {v2}, LI1/j;-><init>()V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v1, v2}, LX2/d;->a(Ld3/b;)V
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_17

    .line 402
    .line 403
    .line 404
    goto :goto_17

    .line 405
    :catch_17
    move-exception v1

    .line 406
    const-string v2, "Error registering plugin wifi_iot, com.alternadom.wifiiot.WifiIotPlugin"

    .line 407
    .line 408
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 409
    .line 410
    .line 411
    :goto_17
    :try_start_18
    iget-object p0, p0, LX2/c;->d:LX2/d;

    .line 412
    .line 413
    new-instance v1, LS2/e;

    .line 414
    .line 415
    invoke-direct {v1}, LS2/e;-><init>()V

    .line 416
    .line 417
    .line 418
    invoke-virtual {p0, v1}, LX2/d;->a(Ld3/b;)V
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_18

    .line 419
    .line 420
    .line 421
    goto :goto_18

    .line 422
    :catch_18
    move-exception p0

    .line 423
    const-string v1, "Error registering plugin wifi_scan, dev.flutternetwork.wifi.wifi_scan.WifiScanPlugin"

    .line 424
    .line 425
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 426
    .line 427
    .line 428
    :goto_18
    return-void
.end method
