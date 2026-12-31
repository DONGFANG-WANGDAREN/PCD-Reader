.class public final LN1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/r;
.implements Lh3/s;


# instance fields
.field public final k:Landroid/content/Context;

.field public l:LJ1/f;

.field public m:Landroid/app/Activity;

.field public n:I

.field public o:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN1/c;->k:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(IILandroid/content/Intent;)Z
    .locals 2

    .line 1
    iget-object p2, p0, LN1/c;->m:Landroid/app/Activity;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    goto/16 :goto_2

    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LN1/c;->o:Ljava/util/HashMap;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iput p3, p0, LN1/c;->n:I

    .line 13
    .line 14
    return p3

    .line 15
    :cond_1
    const/16 v0, 0xd1

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne p1, v0, :cond_3

    .line 19
    .line 20
    iget-object p1, p0, LN1/c;->k:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    const-string v0, "power"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Landroid/os/PowerManager;

    .line 33
    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/os/PowerManager;->isIgnoringBatteryOptimizations(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    move p3, v1

    .line 43
    :cond_2
    const/16 p1, 0x10

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_3
    const/16 v0, 0xd2

    .line 47
    .line 48
    if-ne p1, v0, :cond_4

    .line 49
    .line 50
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 51
    .line 52
    const/16 p2, 0x1e

    .line 53
    .line 54
    if-lt p1, p2, :cond_a

    .line 55
    .line 56
    invoke-static {}, LN1/b;->y()Z

    .line 57
    .line 58
    .line 59
    move-result p3

    .line 60
    const/16 p1, 0x16

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_4
    const/16 v0, 0xd3

    .line 64
    .line 65
    if-ne p1, v0, :cond_5

    .line 66
    .line 67
    invoke-static {p2}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    .line 68
    .line 69
    .line 70
    move-result p3

    .line 71
    const/16 p1, 0x17

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_5
    const/16 v0, 0xd4

    .line 75
    .line 76
    if-ne p1, v0, :cond_6

    .line 77
    .line 78
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 79
    .line 80
    const/16 v0, 0x1a

    .line 81
    .line 82
    if-lt p1, v0, :cond_a

    .line 83
    .line 84
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-static {p1}, LL2/l;->z(Landroid/content/pm/PackageManager;)Z

    .line 89
    .line 90
    .line 91
    move-result p3

    .line 92
    const/16 p1, 0x18

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_6
    const/16 v0, 0xd5

    .line 96
    .line 97
    if-ne p1, v0, :cond_7

    .line 98
    .line 99
    const-string p1, "notification"

    .line 100
    .line 101
    invoke-virtual {p2, p1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    check-cast p1, Landroid/app/NotificationManager;

    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/app/NotificationManager;->isNotificationPolicyAccessGranted()Z

    .line 108
    .line 109
    .line 110
    move-result p3

    .line 111
    const/16 p1, 0x1b

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_7
    const/16 v0, 0xd6

    .line 115
    .line 116
    if-ne p1, v0, :cond_a

    .line 117
    .line 118
    const-string p1, "alarm"

    .line 119
    .line 120
    invoke-virtual {p2, p1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Landroid/app/AlarmManager;

    .line 125
    .line 126
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 127
    .line 128
    const/16 p3, 0x1f

    .line 129
    .line 130
    if-lt p2, p3, :cond_8

    .line 131
    .line 132
    invoke-static {p1}, LE/d;->s(Landroid/app/AlarmManager;)Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    move p3, p1

    .line 137
    goto :goto_0

    .line 138
    :cond_8
    move p3, v1

    .line 139
    :goto_0
    const/16 p1, 0x22

    .line 140
    .line 141
    :goto_1
    iget-object p2, p0, LN1/c;->o:Ljava/util/HashMap;

    .line 142
    .line 143
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 148
    .line 149
    .line 150
    move-result-object p3

    .line 151
    invoke-virtual {p2, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    iget p1, p0, LN1/c;->n:I

    .line 155
    .line 156
    sub-int/2addr p1, v1

    .line 157
    iput p1, p0, LN1/c;->n:I

    .line 158
    .line 159
    iget-object p2, p0, LN1/c;->l:LJ1/f;

    .line 160
    .line 161
    if-eqz p2, :cond_9

    .line 162
    .line 163
    if-nez p1, :cond_9

    .line 164
    .line 165
    iget-object p1, p0, LN1/c;->o:Ljava/util/HashMap;

    .line 166
    .line 167
    iget-object p2, p2, LJ1/f;->b:LM2/f;

    .line 168
    .line 169
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    :cond_9
    return v1

    .line 173
    :cond_a
    :goto_2
    return p3
.end method

.method public final b(I[Ljava/lang/String;[I)Z
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x5

    .line 8
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    const/16 v5, 0xe

    .line 13
    .line 14
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    const/16 v7, 0x8

    .line 19
    .line 20
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v8

    .line 24
    const/4 v9, 0x7

    .line 25
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v10

    .line 29
    const/4 v11, 0x4

    .line 30
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v12

    .line 34
    const/4 v13, 0x0

    .line 35
    const/16 v14, 0x18

    .line 36
    .line 37
    move/from16 v15, p1

    .line 38
    .line 39
    if-eq v15, v14, :cond_0

    .line 40
    .line 41
    iput v13, v0, LN1/c;->n:I

    .line 42
    .line 43
    return v13

    .line 44
    :cond_0
    iget-object v15, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 45
    .line 46
    if-nez v15, :cond_1

    .line 47
    .line 48
    return v13

    .line 49
    :cond_1
    array-length v15, v1

    .line 50
    if-nez v15, :cond_2

    .line 51
    .line 52
    array-length v15, v2

    .line 53
    if-nez v15, :cond_2

    .line 54
    .line 55
    const-string v1, "permissions_handler"

    .line 56
    .line 57
    const-string v2, "onRequestPermissionsResult is called without results. This is probably caused by interfering request codes. If you see this error, please file an issue in flutter-permission-handler, including a list of plugins used by this application: https://github.com/Baseflow/flutter-permission-handler/issues"

    .line 58
    .line 59
    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    return v13

    .line 63
    :cond_2
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v15

    .line 67
    const-string v3, "android.permission.WRITE_CALENDAR"

    .line 68
    .line 69
    invoke-interface {v15, v3}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 70
    .line 71
    .line 72
    move-result v16

    .line 73
    const/16 v17, 0x25

    .line 74
    .line 75
    const/16 v18, 0x24

    .line 76
    .line 77
    const-string v5, "android.permission.READ_CALENDAR"

    .line 78
    .line 79
    move/from16 v19, v13

    .line 80
    .line 81
    if-ltz v16, :cond_3

    .line 82
    .line 83
    aget v13, v2, v16

    .line 84
    .line 85
    iget-object v14, v0, LN1/c;->m:Landroid/app/Activity;

    .line 86
    .line 87
    invoke-static {v14, v3, v13}, LV/i;->L(Landroid/app/Activity;Ljava/lang/String;I)I

    .line 88
    .line 89
    .line 90
    move-result v13

    .line 91
    iget-object v14, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 92
    .line 93
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    invoke-virtual {v14, v11, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    invoke-interface {v15, v5}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 105
    .line 106
    .line 107
    move-result v9

    .line 108
    if-ltz v9, :cond_3

    .line 109
    .line 110
    aget v9, v2, v9

    .line 111
    .line 112
    iget-object v11, v0, LN1/c;->m:Landroid/app/Activity;

    .line 113
    .line 114
    invoke-static {v11, v5, v9}, LV/i;->L(Landroid/app/Activity;Ljava/lang/String;I)I

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v11

    .line 122
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    new-instance v13, Ljava/util/HashSet;

    .line 127
    .line 128
    invoke-direct {v13}, Ljava/util/HashSet;-><init>()V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v13, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    invoke-virtual {v13, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    invoke-static {v13}, LV/i;->I(Ljava/util/HashSet;)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    iget-object v11, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 142
    .line 143
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v13

    .line 147
    invoke-virtual {v11, v13, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    iget-object v11, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 151
    .line 152
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v13

    .line 156
    invoke-virtual {v11, v13, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    :cond_3
    move/from16 v9, v19

    .line 160
    .line 161
    :goto_0
    array-length v11, v1

    .line 162
    if-ge v9, v11, :cond_39

    .line 163
    .line 164
    aget-object v11, v1, v9

    .line 165
    .line 166
    invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v14

    .line 170
    if-nez v14, :cond_38

    .line 171
    .line 172
    invoke-virtual {v11, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v14

    .line 176
    if-eqz v14, :cond_4

    .line 177
    .line 178
    goto/16 :goto_4

    .line 179
    .line 180
    :cond_4
    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    .line 181
    .line 182
    .line 183
    move-result v14

    .line 184
    const/16 v20, 0xf

    .line 185
    .line 186
    const/16 v21, 0xd

    .line 187
    .line 188
    const/16 v22, 0xc

    .line 189
    .line 190
    const/16 v23, 0x2

    .line 191
    .line 192
    const/16 p1, 0x1

    .line 193
    .line 194
    const/4 v13, 0x3

    .line 195
    const/16 v15, 0x14

    .line 196
    .line 197
    const/16 v24, -0x1

    .line 198
    .line 199
    sparse-switch v14, :sswitch_data_0

    .line 200
    .line 201
    .line 202
    goto/16 :goto_1

    .line 203
    .line 204
    :sswitch_0
    const-string v14, "com.android.voicemail.permission.ADD_VOICEMAIL"

    .line 205
    .line 206
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v14

    .line 210
    if-nez v14, :cond_5

    .line 211
    .line 212
    goto/16 :goto_1

    .line 213
    .line 214
    :cond_5
    const/16 v24, 0x28

    .line 215
    .line 216
    goto/16 :goto_1

    .line 217
    .line 218
    :sswitch_1
    const-string v14, "android.permission.ACCESS_MEDIA_LOCATION"

    .line 219
    .line 220
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v14

    .line 224
    if-nez v14, :cond_6

    .line 225
    .line 226
    goto/16 :goto_1

    .line 227
    .line 228
    :cond_6
    const/16 v24, 0x27

    .line 229
    .line 230
    goto/16 :goto_1

    .line 231
    .line 232
    :sswitch_2
    const-string v14, "android.permission.BLUETOOTH_SCAN"

    .line 233
    .line 234
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v14

    .line 238
    if-nez v14, :cond_7

    .line 239
    .line 240
    goto/16 :goto_1

    .line 241
    .line 242
    :cond_7
    const/16 v24, 0x26

    .line 243
    .line 244
    goto/16 :goto_1

    .line 245
    .line 246
    :sswitch_3
    const-string v14, "android.permission.ACCESS_BACKGROUND_LOCATION"

    .line 247
    .line 248
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v14

    .line 252
    if-nez v14, :cond_8

    .line 253
    .line 254
    goto/16 :goto_1

    .line 255
    .line 256
    :cond_8
    move/from16 v24, v17

    .line 257
    .line 258
    goto/16 :goto_1

    .line 259
    .line 260
    :sswitch_4
    const-string v14, "android.permission.READ_CONTACTS"

    .line 261
    .line 262
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v14

    .line 266
    if-nez v14, :cond_9

    .line 267
    .line 268
    goto/16 :goto_1

    .line 269
    .line 270
    :cond_9
    move/from16 v24, v18

    .line 271
    .line 272
    goto/16 :goto_1

    .line 273
    .line 274
    :sswitch_5
    const-string v14, "android.permission.RECORD_AUDIO"

    .line 275
    .line 276
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v14

    .line 280
    if-nez v14, :cond_a

    .line 281
    .line 282
    goto/16 :goto_1

    .line 283
    .line 284
    :cond_a
    const/16 v24, 0x23

    .line 285
    .line 286
    goto/16 :goto_1

    .line 287
    .line 288
    :sswitch_6
    const-string v14, "android.permission.ACTIVITY_RECOGNITION"

    .line 289
    .line 290
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v14

    .line 294
    if-nez v14, :cond_b

    .line 295
    .line 296
    goto/16 :goto_1

    .line 297
    .line 298
    :cond_b
    const/16 v24, 0x22

    .line 299
    .line 300
    goto/16 :goto_1

    .line 301
    .line 302
    :sswitch_7
    const-string v14, "android.permission.REQUEST_INSTALL_PACKAGES"

    .line 303
    .line 304
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v14

    .line 308
    if-nez v14, :cond_c

    .line 309
    .line 310
    goto/16 :goto_1

    .line 311
    .line 312
    :cond_c
    const/16 v24, 0x21

    .line 313
    .line 314
    goto/16 :goto_1

    .line 315
    .line 316
    :sswitch_8
    const-string v14, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 317
    .line 318
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    move-result v14

    .line 322
    if-nez v14, :cond_d

    .line 323
    .line 324
    goto/16 :goto_1

    .line 325
    .line 326
    :cond_d
    const/16 v24, 0x20

    .line 327
    .line 328
    goto/16 :goto_1

    .line 329
    .line 330
    :sswitch_9
    const-string v14, "android.permission.GET_ACCOUNTS"

    .line 331
    .line 332
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v14

    .line 336
    if-nez v14, :cond_e

    .line 337
    .line 338
    goto/16 :goto_1

    .line 339
    .line 340
    :cond_e
    const/16 v24, 0x1f

    .line 341
    .line 342
    goto/16 :goto_1

    .line 343
    .line 344
    :sswitch_a
    const-string v14, "android.permission.BLUETOOTH_ADVERTISE"

    .line 345
    .line 346
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v14

    .line 350
    if-nez v14, :cond_f

    .line 351
    .line 352
    goto/16 :goto_1

    .line 353
    .line 354
    :cond_f
    const/16 v24, 0x1e

    .line 355
    .line 356
    goto/16 :goto_1

    .line 357
    .line 358
    :sswitch_b
    const-string v14, "android.permission.SCHEDULE_EXACT_ALARM"

    .line 359
    .line 360
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v14

    .line 364
    if-nez v14, :cond_10

    .line 365
    .line 366
    goto/16 :goto_1

    .line 367
    .line 368
    :cond_10
    const/16 v24, 0x1d

    .line 369
    .line 370
    goto/16 :goto_1

    .line 371
    .line 372
    :sswitch_c
    const-string v14, "android.permission.USE_SIP"

    .line 373
    .line 374
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result v14

    .line 378
    if-nez v14, :cond_11

    .line 379
    .line 380
    goto/16 :goto_1

    .line 381
    .line 382
    :cond_11
    const/16 v24, 0x1c

    .line 383
    .line 384
    goto/16 :goto_1

    .line 385
    .line 386
    :sswitch_d
    const-string v14, "android.permission.READ_MEDIA_VIDEO"

    .line 387
    .line 388
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v14

    .line 392
    if-nez v14, :cond_12

    .line 393
    .line 394
    goto/16 :goto_1

    .line 395
    .line 396
    :cond_12
    const/16 v24, 0x1b

    .line 397
    .line 398
    goto/16 :goto_1

    .line 399
    .line 400
    :sswitch_e
    const-string v14, "android.permission.READ_MEDIA_AUDIO"

    .line 401
    .line 402
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result v14

    .line 406
    if-nez v14, :cond_13

    .line 407
    .line 408
    goto/16 :goto_1

    .line 409
    .line 410
    :cond_13
    const/16 v24, 0x1a

    .line 411
    .line 412
    goto/16 :goto_1

    .line 413
    .line 414
    :sswitch_f
    const-string v14, "android.permission.WRITE_CALL_LOG"

    .line 415
    .line 416
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    move-result v14

    .line 420
    if-nez v14, :cond_14

    .line 421
    .line 422
    goto/16 :goto_1

    .line 423
    .line 424
    :cond_14
    const/16 v24, 0x19

    .line 425
    .line 426
    goto/16 :goto_1

    .line 427
    .line 428
    :sswitch_10
    invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    move-result v14

    .line 432
    if-nez v14, :cond_15

    .line 433
    .line 434
    goto/16 :goto_1

    .line 435
    .line 436
    :cond_15
    const/16 v24, 0x18

    .line 437
    .line 438
    goto/16 :goto_1

    .line 439
    .line 440
    :sswitch_11
    const-string v14, "android.permission.CAMERA"

    .line 441
    .line 442
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    move-result v14

    .line 446
    if-nez v14, :cond_16

    .line 447
    .line 448
    goto/16 :goto_1

    .line 449
    .line 450
    :cond_16
    const/16 v24, 0x17

    .line 451
    .line 452
    goto/16 :goto_1

    .line 453
    .line 454
    :sswitch_12
    const-string v14, "android.permission.BODY_SENSORS_BACKGROUND"

    .line 455
    .line 456
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v14

    .line 460
    if-nez v14, :cond_17

    .line 461
    .line 462
    goto/16 :goto_1

    .line 463
    .line 464
    :cond_17
    const/16 v24, 0x16

    .line 465
    .line 466
    goto/16 :goto_1

    .line 467
    .line 468
    :sswitch_13
    const-string v14, "android.permission.WRITE_CONTACTS"

    .line 469
    .line 470
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 471
    .line 472
    .line 473
    move-result v14

    .line 474
    if-nez v14, :cond_18

    .line 475
    .line 476
    goto/16 :goto_1

    .line 477
    .line 478
    :cond_18
    const/16 v24, 0x15

    .line 479
    .line 480
    goto/16 :goto_1

    .line 481
    .line 482
    :sswitch_14
    const-string v14, "android.permission.READ_MEDIA_IMAGES"

    .line 483
    .line 484
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    move-result v14

    .line 488
    if-nez v14, :cond_19

    .line 489
    .line 490
    goto/16 :goto_1

    .line 491
    .line 492
    :cond_19
    move/from16 v24, v15

    .line 493
    .line 494
    goto/16 :goto_1

    .line 495
    .line 496
    :sswitch_15
    const-string v14, "android.permission.CALL_PHONE"

    .line 497
    .line 498
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v14

    .line 502
    if-nez v14, :cond_1a

    .line 503
    .line 504
    goto/16 :goto_1

    .line 505
    .line 506
    :cond_1a
    const/16 v24, 0x13

    .line 507
    .line 508
    goto/16 :goto_1

    .line 509
    .line 510
    :sswitch_16
    const-string v14, "android.permission.SEND_SMS"

    .line 511
    .line 512
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v14

    .line 516
    if-nez v14, :cond_1b

    .line 517
    .line 518
    goto/16 :goto_1

    .line 519
    .line 520
    :cond_1b
    const/16 v24, 0x12

    .line 521
    .line 522
    goto/16 :goto_1

    .line 523
    .line 524
    :sswitch_17
    const-string v14, "android.permission.READ_PHONE_STATE"

    .line 525
    .line 526
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    move-result v14

    .line 530
    if-nez v14, :cond_1c

    .line 531
    .line 532
    goto/16 :goto_1

    .line 533
    .line 534
    :cond_1c
    const/16 v24, 0x11

    .line 535
    .line 536
    goto/16 :goto_1

    .line 537
    .line 538
    :sswitch_18
    const-string v14, "android.permission.ACCESS_COARSE_LOCATION"

    .line 539
    .line 540
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    move-result v14

    .line 544
    if-nez v14, :cond_1d

    .line 545
    .line 546
    goto/16 :goto_1

    .line 547
    .line 548
    :cond_1d
    const/16 v24, 0x10

    .line 549
    .line 550
    goto/16 :goto_1

    .line 551
    .line 552
    :sswitch_19
    const-string v14, "android.permission.READ_EXTERNAL_STORAGE"

    .line 553
    .line 554
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 555
    .line 556
    .line 557
    move-result v14

    .line 558
    if-nez v14, :cond_1e

    .line 559
    .line 560
    goto/16 :goto_1

    .line 561
    .line 562
    :cond_1e
    move/from16 v24, v20

    .line 563
    .line 564
    goto/16 :goto_1

    .line 565
    .line 566
    :sswitch_1a
    const-string v14, "android.permission.BLUETOOTH_CONNECT"

    .line 567
    .line 568
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    move-result v14

    .line 572
    if-nez v14, :cond_1f

    .line 573
    .line 574
    goto/16 :goto_1

    .line 575
    .line 576
    :cond_1f
    const/16 v24, 0xe

    .line 577
    .line 578
    goto/16 :goto_1

    .line 579
    .line 580
    :sswitch_1b
    const-string v14, "android.permission.RECEIVE_SMS"

    .line 581
    .line 582
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    move-result v14

    .line 586
    if-nez v14, :cond_20

    .line 587
    .line 588
    goto/16 :goto_1

    .line 589
    .line 590
    :cond_20
    move/from16 v24, v21

    .line 591
    .line 592
    goto/16 :goto_1

    .line 593
    .line 594
    :sswitch_1c
    const-string v14, "android.permission.RECEIVE_MMS"

    .line 595
    .line 596
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 597
    .line 598
    .line 599
    move-result v14

    .line 600
    if-nez v14, :cond_21

    .line 601
    .line 602
    goto/16 :goto_1

    .line 603
    .line 604
    :cond_21
    move/from16 v24, v22

    .line 605
    .line 606
    goto/16 :goto_1

    .line 607
    .line 608
    :sswitch_1d
    const-string v14, "android.permission.NEARBY_WIFI_DEVICES"

    .line 609
    .line 610
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 611
    .line 612
    .line 613
    move-result v14

    .line 614
    if-nez v14, :cond_22

    .line 615
    .line 616
    goto/16 :goto_1

    .line 617
    .line 618
    :cond_22
    const/16 v24, 0xb

    .line 619
    .line 620
    goto/16 :goto_1

    .line 621
    .line 622
    :sswitch_1e
    const-string v14, "android.permission.READ_PHONE_NUMBERS"

    .line 623
    .line 624
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    move-result v14

    .line 628
    if-nez v14, :cond_23

    .line 629
    .line 630
    goto/16 :goto_1

    .line 631
    .line 632
    :cond_23
    const/16 v24, 0xa

    .line 633
    .line 634
    goto/16 :goto_1

    .line 635
    .line 636
    :sswitch_1f
    const-string v14, "android.permission.BODY_SENSORS"

    .line 637
    .line 638
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 639
    .line 640
    .line 641
    move-result v14

    .line 642
    if-nez v14, :cond_24

    .line 643
    .line 644
    goto/16 :goto_1

    .line 645
    .line 646
    :cond_24
    const/16 v24, 0x9

    .line 647
    .line 648
    goto/16 :goto_1

    .line 649
    .line 650
    :sswitch_20
    const-string v14, "android.permission.RECEIVE_WAP_PUSH"

    .line 651
    .line 652
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 653
    .line 654
    .line 655
    move-result v14

    .line 656
    if-nez v14, :cond_25

    .line 657
    .line 658
    goto/16 :goto_1

    .line 659
    .line 660
    :cond_25
    move/from16 v24, v7

    .line 661
    .line 662
    goto/16 :goto_1

    .line 663
    .line 664
    :sswitch_21
    const-string v14, "android.permission.SYSTEM_ALERT_WINDOW"

    .line 665
    .line 666
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 667
    .line 668
    .line 669
    move-result v14

    .line 670
    if-nez v14, :cond_26

    .line 671
    .line 672
    goto :goto_1

    .line 673
    :cond_26
    const/16 v24, 0x7

    .line 674
    .line 675
    goto :goto_1

    .line 676
    :sswitch_22
    const-string v14, "android.permission.ACCESS_NOTIFICATION_POLICY"

    .line 677
    .line 678
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 679
    .line 680
    .line 681
    move-result v14

    .line 682
    if-nez v14, :cond_27

    .line 683
    .line 684
    goto :goto_1

    .line 685
    :cond_27
    const/16 v24, 0x6

    .line 686
    .line 687
    goto :goto_1

    .line 688
    :sswitch_23
    const-string v14, "android.permission.MANAGE_EXTERNAL_STORAGE"

    .line 689
    .line 690
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 691
    .line 692
    .line 693
    move-result v14

    .line 694
    if-nez v14, :cond_28

    .line 695
    .line 696
    goto :goto_1

    .line 697
    :cond_28
    const/16 v24, 0x5

    .line 698
    .line 699
    goto :goto_1

    .line 700
    :sswitch_24
    const-string v14, "android.permission.ACCESS_FINE_LOCATION"

    .line 701
    .line 702
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 703
    .line 704
    .line 705
    move-result v14

    .line 706
    if-nez v14, :cond_29

    .line 707
    .line 708
    goto :goto_1

    .line 709
    :cond_29
    const/16 v24, 0x4

    .line 710
    .line 711
    goto :goto_1

    .line 712
    :sswitch_25
    const-string v14, "android.permission.READ_CALL_LOG"

    .line 713
    .line 714
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 715
    .line 716
    .line 717
    move-result v14

    .line 718
    if-nez v14, :cond_2a

    .line 719
    .line 720
    goto :goto_1

    .line 721
    :cond_2a
    move/from16 v24, v13

    .line 722
    .line 723
    goto :goto_1

    .line 724
    :sswitch_26
    const-string v14, "android.permission.POST_NOTIFICATIONS"

    .line 725
    .line 726
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 727
    .line 728
    .line 729
    move-result v14

    .line 730
    if-nez v14, :cond_2b

    .line 731
    .line 732
    goto :goto_1

    .line 733
    :cond_2b
    move/from16 v24, v23

    .line 734
    .line 735
    goto :goto_1

    .line 736
    :sswitch_27
    invoke-virtual {v11, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 737
    .line 738
    .line 739
    move-result v14

    .line 740
    if-nez v14, :cond_2c

    .line 741
    .line 742
    goto :goto_1

    .line 743
    :cond_2c
    move/from16 v24, p1

    .line 744
    .line 745
    goto :goto_1

    .line 746
    :sswitch_28
    const-string v14, "android.permission.READ_SMS"

    .line 747
    .line 748
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 749
    .line 750
    .line 751
    move-result v14

    .line 752
    if-nez v14, :cond_2d

    .line 753
    .line 754
    goto :goto_1

    .line 755
    :cond_2d
    move/from16 v24, v19

    .line 756
    .line 757
    :goto_1
    packed-switch v24, :pswitch_data_0

    .line 758
    .line 759
    .line 760
    move v14, v15

    .line 761
    goto/16 :goto_2

    .line 762
    .line 763
    :pswitch_0
    const/16 v14, 0x12

    .line 764
    .line 765
    goto/16 :goto_2

    .line 766
    .line 767
    :pswitch_1
    const/16 v14, 0x1c

    .line 768
    .line 769
    goto :goto_2

    .line 770
    :pswitch_2
    const/4 v14, 0x4

    .line 771
    goto :goto_2

    .line 772
    :pswitch_3
    const/4 v14, 0x7

    .line 773
    goto :goto_2

    .line 774
    :pswitch_4
    const/16 v14, 0x13

    .line 775
    .line 776
    goto :goto_2

    .line 777
    :pswitch_5
    const/16 v14, 0x18

    .line 778
    .line 779
    goto :goto_2

    .line 780
    :pswitch_6
    const/16 v14, 0x1d

    .line 781
    .line 782
    goto :goto_2

    .line 783
    :pswitch_7
    const/16 v14, 0x22

    .line 784
    .line 785
    goto :goto_2

    .line 786
    :pswitch_8
    const/16 v14, 0x20

    .line 787
    .line 788
    goto :goto_2

    .line 789
    :pswitch_9
    const/16 v14, 0x21

    .line 790
    .line 791
    goto :goto_2

    .line 792
    :pswitch_a
    move/from16 v14, p1

    .line 793
    .line 794
    goto :goto_2

    .line 795
    :pswitch_b
    const/16 v14, 0x23

    .line 796
    .line 797
    goto :goto_2

    .line 798
    :pswitch_c
    move/from16 v14, v23

    .line 799
    .line 800
    goto :goto_2

    .line 801
    :pswitch_d
    const/16 v14, 0x9

    .line 802
    .line 803
    goto :goto_2

    .line 804
    :pswitch_e
    move/from16 v14, v20

    .line 805
    .line 806
    goto :goto_2

    .line 807
    :pswitch_f
    const/16 v14, 0x1e

    .line 808
    .line 809
    goto :goto_2

    .line 810
    :pswitch_10
    const/16 v14, 0x1f

    .line 811
    .line 812
    goto :goto_2

    .line 813
    :pswitch_11
    move/from16 v14, v22

    .line 814
    .line 815
    goto :goto_2

    .line 816
    :pswitch_12
    const/16 v14, 0x17

    .line 817
    .line 818
    goto :goto_2

    .line 819
    :pswitch_13
    const/16 v14, 0x1b

    .line 820
    .line 821
    goto :goto_2

    .line 822
    :pswitch_14
    const/16 v14, 0x16

    .line 823
    .line 824
    goto :goto_2

    .line 825
    :pswitch_15
    move v14, v13

    .line 826
    goto :goto_2

    .line 827
    :pswitch_16
    move v14, v7

    .line 828
    goto :goto_2

    .line 829
    :pswitch_17
    const/16 v14, 0x11

    .line 830
    .line 831
    goto :goto_2

    .line 832
    :pswitch_18
    move/from16 v14, v19

    .line 833
    .line 834
    goto :goto_2

    .line 835
    :pswitch_19
    move/from16 v14, v21

    .line 836
    .line 837
    :goto_2
    if-ne v14, v15, :cond_2e

    .line 838
    .line 839
    goto/16 :goto_4

    .line 840
    .line 841
    :cond_2e
    aget v15, v2, v9

    .line 842
    .line 843
    if-ne v14, v7, :cond_2f

    .line 844
    .line 845
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 846
    .line 847
    invoke-virtual {v13, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    move-result-object v13

    .line 851
    check-cast v13, Ljava/lang/Integer;

    .line 852
    .line 853
    iget-object v14, v0, LN1/c;->m:Landroid/app/Activity;

    .line 854
    .line 855
    invoke-static {v14, v11, v15}, LV/i;->L(Landroid/app/Activity;Ljava/lang/String;I)I

    .line 856
    .line 857
    .line 858
    move-result v11

    .line 859
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 860
    .line 861
    .line 862
    move-result-object v11

    .line 863
    new-instance v14, Ljava/util/HashSet;

    .line 864
    .line 865
    invoke-direct {v14}, Ljava/util/HashSet;-><init>()V

    .line 866
    .line 867
    .line 868
    invoke-virtual {v14, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 869
    .line 870
    .line 871
    invoke-virtual {v14, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 872
    .line 873
    .line 874
    invoke-static {v14}, LV/i;->I(Ljava/util/HashSet;)Ljava/lang/Integer;

    .line 875
    .line 876
    .line 877
    move-result-object v11

    .line 878
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 879
    .line 880
    invoke-virtual {v13, v8, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 881
    .line 882
    .line 883
    goto/16 :goto_4

    .line 884
    .line 885
    :cond_2f
    const/4 v7, 0x7

    .line 886
    if-ne v14, v7, :cond_31

    .line 887
    .line 888
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 889
    .line 890
    invoke-virtual {v13, v10}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 891
    .line 892
    .line 893
    move-result v13

    .line 894
    if-nez v13, :cond_30

    .line 895
    .line 896
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 897
    .line 898
    iget-object v14, v0, LN1/c;->m:Landroid/app/Activity;

    .line 899
    .line 900
    invoke-static {v14, v11, v15}, LV/i;->L(Landroid/app/Activity;Ljava/lang/String;I)I

    .line 901
    .line 902
    .line 903
    move-result v14

    .line 904
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 905
    .line 906
    .line 907
    move-result-object v14

    .line 908
    invoke-virtual {v13, v10, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 909
    .line 910
    .line 911
    :cond_30
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 912
    .line 913
    invoke-virtual {v13, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 914
    .line 915
    .line 916
    move-result v13

    .line 917
    if-nez v13, :cond_38

    .line 918
    .line 919
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 920
    .line 921
    iget-object v14, v0, LN1/c;->m:Landroid/app/Activity;

    .line 922
    .line 923
    invoke-static {v14, v11, v15}, LV/i;->L(Landroid/app/Activity;Ljava/lang/String;I)I

    .line 924
    .line 925
    .line 926
    move-result v11

    .line 927
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 928
    .line 929
    .line 930
    move-result-object v11

    .line 931
    invoke-virtual {v13, v6, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 932
    .line 933
    .line 934
    goto/16 :goto_4

    .line 935
    .line 936
    :cond_31
    const/4 v7, 0x4

    .line 937
    if-ne v14, v7, :cond_32

    .line 938
    .line 939
    iget-object v13, v0, LN1/c;->m:Landroid/app/Activity;

    .line 940
    .line 941
    invoke-static {v13, v11, v15}, LV/i;->L(Landroid/app/Activity;Ljava/lang/String;I)I

    .line 942
    .line 943
    .line 944
    move-result v11

    .line 945
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 946
    .line 947
    invoke-virtual {v13, v12}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 948
    .line 949
    .line 950
    move-result v13

    .line 951
    if-nez v13, :cond_38

    .line 952
    .line 953
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 954
    .line 955
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 956
    .line 957
    .line 958
    move-result-object v11

    .line 959
    invoke-virtual {v13, v12, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 960
    .line 961
    .line 962
    goto/16 :goto_4

    .line 963
    .line 964
    :cond_32
    if-ne v14, v13, :cond_35

    .line 965
    .line 966
    iget-object v13, v0, LN1/c;->m:Landroid/app/Activity;

    .line 967
    .line 968
    invoke-static {v13, v11, v15}, LV/i;->L(Landroid/app/Activity;Ljava/lang/String;I)I

    .line 969
    .line 970
    .line 971
    move-result v11

    .line 972
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 973
    .line 974
    const/16 v15, 0x1d

    .line 975
    .line 976
    if-ge v13, v15, :cond_33

    .line 977
    .line 978
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 979
    .line 980
    invoke-virtual {v13, v12}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 981
    .line 982
    .line 983
    move-result v13

    .line 984
    if-nez v13, :cond_33

    .line 985
    .line 986
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 987
    .line 988
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 989
    .line 990
    .line 991
    move-result-object v15

    .line 992
    invoke-virtual {v13, v12, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 993
    .line 994
    .line 995
    :cond_33
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 996
    .line 997
    invoke-virtual {v13, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 998
    .line 999
    .line 1000
    move-result v13

    .line 1001
    if-nez v13, :cond_34

    .line 1002
    .line 1003
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 1004
    .line 1005
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v15

    .line 1009
    invoke-virtual {v13, v4, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1010
    .line 1011
    .line 1012
    :cond_34
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 1013
    .line 1014
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v14

    .line 1018
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v11

    .line 1022
    invoke-virtual {v13, v14, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1023
    .line 1024
    .line 1025
    goto :goto_4

    .line 1026
    :cond_35
    const/16 v13, 0x9

    .line 1027
    .line 1028
    if-eq v14, v13, :cond_37

    .line 1029
    .line 1030
    const/16 v13, 0x20

    .line 1031
    .line 1032
    if-ne v14, v13, :cond_36

    .line 1033
    .line 1034
    goto :goto_3

    .line 1035
    :cond_36
    iget-object v13, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 1036
    .line 1037
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v7

    .line 1041
    invoke-virtual {v13, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 1042
    .line 1043
    .line 1044
    move-result v7

    .line 1045
    if-nez v7, :cond_38

    .line 1046
    .line 1047
    iget-object v7, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 1048
    .line 1049
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v13

    .line 1053
    iget-object v14, v0, LN1/c;->m:Landroid/app/Activity;

    .line 1054
    .line 1055
    invoke-static {v14, v11, v15}, LV/i;->L(Landroid/app/Activity;Ljava/lang/String;I)I

    .line 1056
    .line 1057
    .line 1058
    move-result v11

    .line 1059
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v11

    .line 1063
    invoke-virtual {v7, v13, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1064
    .line 1065
    .line 1066
    goto :goto_4

    .line 1067
    :cond_37
    :goto_3
    iget-object v7, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 1068
    .line 1069
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v11

    .line 1073
    invoke-virtual {v0, v14}, LN1/c;->c(I)I

    .line 1074
    .line 1075
    .line 1076
    move-result v13

    .line 1077
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v13

    .line 1081
    invoke-virtual {v7, v11, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1082
    .line 1083
    .line 1084
    :cond_38
    :goto_4
    add-int/lit8 v9, v9, 0x1

    .line 1085
    .line 1086
    const/16 v7, 0x8

    .line 1087
    .line 1088
    goto/16 :goto_0

    .line 1089
    .line 1090
    :cond_39
    const/16 p1, 0x1

    .line 1091
    .line 1092
    iget v1, v0, LN1/c;->n:I

    .line 1093
    .line 1094
    array-length v2, v2

    .line 1095
    sub-int/2addr v1, v2

    .line 1096
    iput v1, v0, LN1/c;->n:I

    .line 1097
    .line 1098
    iget-object v2, v0, LN1/c;->l:LJ1/f;

    .line 1099
    .line 1100
    if-eqz v2, :cond_3a

    .line 1101
    .line 1102
    if-nez v1, :cond_3a

    .line 1103
    .line 1104
    iget-object v1, v0, LN1/c;->o:Ljava/util/HashMap;

    .line 1105
    .line 1106
    iget-object v2, v2, LJ1/f;->b:LM2/f;

    .line 1107
    .line 1108
    invoke-virtual {v2, v1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1109
    .line 1110
    .line 1111
    :cond_3a
    return p1

    .line 1112
    nop

    .line 1113
    :sswitch_data_0
    .sparse-switch
        -0x7aed85b0 -> :sswitch_28
        -0x72f13779 -> :sswitch_27
        -0x72ca2557 -> :sswitch_26
        -0x7286b8f4 -> :sswitch_25
        -0x70918bc1 -> :sswitch_24
        -0x6c1165bf -> :sswitch_23
        -0x6a47e915 -> :sswitch_22
        -0x5d1492dd -> :sswitch_21
        -0x583351d1 -> :sswitch_20
        -0x49cb6684 -> :sswitch_1f
        -0x456a1f70 -> :sswitch_1e
        -0x363647ed -> :sswitch_1d
        -0x3562fc09 -> :sswitch_1c
        -0x3562e583 -> :sswitch_1b
        -0x2f9abb27 -> :sswitch_1a
        -0x1833add0 -> :sswitch_19
        -0x3c1ac56 -> :sswitch_18
        -0x550ba9 -> :sswitch_17
        0x322a742 -> :sswitch_16
        0x6afff6d -> :sswitch_15
        0xa7a881c -> :sswitch_14
        0xcc96c13 -> :sswitch_13
        0x158e77d1 -> :sswitch_12
        0x1b9efa65 -> :sswitch_11
        0x23fb06fe -> :sswitch_10
        0x24658583 -> :sswitch_f
        0x2933cd92 -> :sswitch_e
        0x2a564637 -> :sswitch_d
        0x2ec2d2a2 -> :sswitch_c
        0x39db9e69 -> :sswitch_b
        0x4586b056 -> :sswitch_a
        0x4bcdda0f -> :sswitch_9
        0x516a29a7 -> :sswitch_8
        0x69eee241 -> :sswitch_7
        0x6a1dc9a7 -> :sswitch_6
        0x6d24f988 -> :sswitch_5
        0x75dd2d9c -> :sswitch_4
        0x78aeb38b -> :sswitch_3
        0x7aed10ce -> :sswitch_2
        0x7e09eacb -> :sswitch_1
        0x7f2f307d -> :sswitch_0
    .end sparse-switch

    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_19
        :pswitch_11
        :pswitch_16
        :pswitch_10
        :pswitch_19
        :pswitch_19
        :pswitch_f
        :pswitch_e
        :pswitch_15
        :pswitch_16
        :pswitch_19
        :pswitch_16
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_18
        :pswitch_16
        :pswitch_9
        :pswitch_8
        :pswitch_16
        :pswitch_7
        :pswitch_6
        :pswitch_c
        :pswitch_e
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_c
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_16
    .end packed-switch
.end method

.method public final c(I)I
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    const/16 v4, 0x11

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    iget-object v6, v0, LN1/c;->k:Landroid/content/Context;

    .line 14
    .line 15
    if-ne v1, v4, :cond_3

    .line 16
    .line 17
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v3, 0x21

    .line 20
    .line 21
    if-ge v1, v3, :cond_1

    .line 22
    .line 23
    new-instance v1, Ls/j;

    .line 24
    .line 25
    invoke-direct {v1, v6}, Ls/j;-><init>(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, v1, Ls/j;->a:Landroid/app/NotificationManager;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_e

    .line 35
    .line 36
    :cond_0
    :goto_0
    move/from16 v16, v2

    .line 37
    .line 38
    goto/16 :goto_9

    .line 39
    .line 40
    :cond_1
    const-string v1, "android.permission.POST_NOTIFICATIONS"

    .line 41
    .line 42
    invoke-virtual {v6, v1}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object v2, v0, LN1/c;->m:Landroid/app/Activity;

    .line 50
    .line 51
    invoke-static {v2, v1}, LV/i;->g(Landroid/app/Activity;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    return v1

    .line 56
    :cond_3
    const-string v4, "Bluetooth permission missing in manifest"

    .line 57
    .line 58
    const/16 v7, 0x15

    .line 59
    .line 60
    const-string v8, "permissions_handler"

    .line 61
    .line 62
    if-ne v1, v7, :cond_6

    .line 63
    .line 64
    invoke-static {v6, v7}, LV/i;->n(Landroid/content/Context;I)Ljava/util/ArrayList;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    if-eqz v1, :cond_5

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_4
    return v2

    .line 78
    :cond_5
    :goto_1
    invoke-static {v8, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    return v5

    .line 82
    :cond_6
    const/16 v9, 0x1f

    .line 83
    .line 84
    const/16 v10, 0x1e

    .line 85
    .line 86
    if-eq v1, v10, :cond_7

    .line 87
    .line 88
    const/16 v11, 0x1c

    .line 89
    .line 90
    if-eq v1, v11, :cond_7

    .line 91
    .line 92
    const/16 v11, 0x1d

    .line 93
    .line 94
    if-ne v1, v11, :cond_a

    .line 95
    .line 96
    :cond_7
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 97
    .line 98
    if-ge v11, v9, :cond_a

    .line 99
    .line 100
    invoke-static {v6, v7}, LV/i;->n(Landroid/content/Context;I)Ljava/util/ArrayList;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    if-eqz v1, :cond_9

    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_8

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_8
    return v2

    .line 114
    :cond_9
    :goto_2
    invoke-static {v8, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    return v5

    .line 118
    :cond_a
    const/16 v4, 0x25

    .line 119
    .line 120
    if-eq v1, v4, :cond_b

    .line 121
    .line 122
    if-nez v1, :cond_c

    .line 123
    .line 124
    :cond_b
    invoke-virtual {v0}, LN1/c;->d()Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-nez v4, :cond_c

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_c
    invoke-static {v6, v1}, LV/i;->n(Landroid/content/Context;I)Ljava/util/ArrayList;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    if-nez v4, :cond_d

    .line 136
    .line 137
    new-instance v3, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    const-string v4, "No android specific permissions needed for: "

    .line 140
    .line 141
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-static {v8, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 152
    .line 153
    .line 154
    return v2

    .line 155
    :cond_d
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 156
    .line 157
    .line 158
    move-result v7

    .line 159
    const/4 v11, 0x2

    .line 160
    const/16 v12, 0x16

    .line 161
    .line 162
    if-nez v7, :cond_f

    .line 163
    .line 164
    new-instance v2, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    const-string v3, "No permissions found in manifest for: "

    .line 167
    .line 168
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-static {v8, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 182
    .line 183
    .line 184
    if-ne v1, v12, :cond_e

    .line 185
    .line 186
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 187
    .line 188
    if-ge v1, v10, :cond_e

    .line 189
    .line 190
    return v11

    .line 191
    :cond_e
    :goto_3
    return v5

    .line 192
    :cond_f
    invoke-virtual {v6}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    iget v7, v7, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 197
    .line 198
    const/16 v8, 0x17

    .line 199
    .line 200
    if-lt v7, v8, :cond_0

    .line 201
    .line 202
    new-instance v7, Ljava/util/HashSet;

    .line 203
    .line 204
    invoke-direct {v7}, Ljava/util/HashSet;-><init>()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 212
    .line 213
    .line 214
    move-result v13

    .line 215
    if-eqz v13, :cond_1f

    .line 216
    .line 217
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v13

    .line 221
    check-cast v13, Ljava/lang/String;

    .line 222
    .line 223
    const/16 v14, 0x10

    .line 224
    .line 225
    if-ne v1, v14, :cond_12

    .line 226
    .line 227
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v13

    .line 231
    const-string v14, "power"

    .line 232
    .line 233
    invoke-virtual {v6, v14}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v14

    .line 237
    check-cast v14, Landroid/os/PowerManager;

    .line 238
    .line 239
    if-eqz v14, :cond_10

    .line 240
    .line 241
    invoke-virtual {v14, v13}, Landroid/os/PowerManager;->isIgnoringBatteryOptimizations(Ljava/lang/String;)Z

    .line 242
    .line 243
    .line 244
    move-result v13

    .line 245
    if-eqz v13, :cond_10

    .line 246
    .line 247
    invoke-virtual {v7, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    goto :goto_5

    .line 251
    :cond_10
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 252
    .line 253
    .line 254
    move-result-object v13

    .line 255
    invoke-virtual {v7, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    :cond_11
    :goto_5
    move/from16 v16, v2

    .line 259
    .line 260
    goto/16 :goto_8

    .line 261
    .line 262
    :cond_12
    if-ne v1, v12, :cond_14

    .line 263
    .line 264
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 265
    .line 266
    if-ge v13, v10, :cond_13

    .line 267
    .line 268
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 269
    .line 270
    .line 271
    move-result-object v13

    .line 272
    invoke-virtual {v7, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    :cond_13
    invoke-static {}, LN1/b;->y()Z

    .line 276
    .line 277
    .line 278
    move-result v13

    .line 279
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 280
    .line 281
    .line 282
    move-result-object v13

    .line 283
    invoke-virtual {v7, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    goto :goto_5

    .line 287
    :cond_14
    if-ne v1, v8, :cond_15

    .line 288
    .line 289
    invoke-static {v6}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    .line 290
    .line 291
    .line 292
    move-result v13

    .line 293
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 294
    .line 295
    .line 296
    move-result-object v13

    .line 297
    invoke-virtual {v7, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    goto :goto_5

    .line 301
    :cond_15
    const/16 v14, 0x18

    .line 302
    .line 303
    if-ne v1, v14, :cond_16

    .line 304
    .line 305
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 306
    .line 307
    const/16 v14, 0x1a

    .line 308
    .line 309
    if-lt v13, v14, :cond_11

    .line 310
    .line 311
    invoke-virtual {v6}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 312
    .line 313
    .line 314
    move-result-object v13

    .line 315
    invoke-static {v13}, LL2/l;->z(Landroid/content/pm/PackageManager;)Z

    .line 316
    .line 317
    .line 318
    move-result v13

    .line 319
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 320
    .line 321
    .line 322
    move-result-object v13

    .line 323
    invoke-virtual {v7, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    goto :goto_5

    .line 327
    :cond_16
    const/16 v14, 0x1b

    .line 328
    .line 329
    if-ne v1, v14, :cond_17

    .line 330
    .line 331
    const-string v13, "notification"

    .line 332
    .line 333
    invoke-virtual {v6, v13}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v13

    .line 337
    check-cast v13, Landroid/app/NotificationManager;

    .line 338
    .line 339
    invoke-virtual {v13}, Landroid/app/NotificationManager;->isNotificationPolicyAccessGranted()Z

    .line 340
    .line 341
    .line 342
    move-result v13

    .line 343
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 344
    .line 345
    .line 346
    move-result-object v13

    .line 347
    invoke-virtual {v7, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    goto :goto_5

    .line 351
    :cond_17
    const/16 v14, 0x22

    .line 352
    .line 353
    if-ne v1, v14, :cond_19

    .line 354
    .line 355
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 356
    .line 357
    if-lt v13, v9, :cond_18

    .line 358
    .line 359
    const-string v13, "alarm"

    .line 360
    .line 361
    invoke-virtual {v6, v13}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v13

    .line 365
    check-cast v13, Landroid/app/AlarmManager;

    .line 366
    .line 367
    invoke-static {v13}, LE/d;->s(Landroid/app/AlarmManager;)Z

    .line 368
    .line 369
    .line 370
    move-result v13

    .line 371
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 372
    .line 373
    .line 374
    move-result-object v13

    .line 375
    invoke-virtual {v7, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    goto :goto_5

    .line 379
    :cond_18
    invoke-virtual {v7, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    goto :goto_5

    .line 383
    :cond_19
    const/16 v15, 0x9

    .line 384
    .line 385
    if-eq v1, v15, :cond_1b

    .line 386
    .line 387
    const/16 v15, 0x20

    .line 388
    .line 389
    if-ne v1, v15, :cond_1a

    .line 390
    .line 391
    goto :goto_6

    .line 392
    :cond_1a
    invoke-static {v6, v13}, Lk2/a;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 393
    .line 394
    .line 395
    move-result v14

    .line 396
    if-eqz v14, :cond_11

    .line 397
    .line 398
    iget-object v14, v0, LN1/c;->m:Landroid/app/Activity;

    .line 399
    .line 400
    invoke-static {v14, v13}, LV/i;->g(Landroid/app/Activity;Ljava/lang/String;)I

    .line 401
    .line 402
    .line 403
    move-result v13

    .line 404
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 405
    .line 406
    .line 407
    move-result-object v13

    .line 408
    invoke-virtual {v7, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    goto/16 :goto_5

    .line 412
    .line 413
    :cond_1b
    :goto_6
    invoke-static {v6, v13}, Lk2/a;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 414
    .line 415
    .line 416
    move-result v15

    .line 417
    move/from16 v16, v2

    .line 418
    .line 419
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 420
    .line 421
    if-lt v2, v14, :cond_1c

    .line 422
    .line 423
    const-string v2, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"

    .line 424
    .line 425
    invoke-static {v6, v2}, Lk2/a;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 426
    .line 427
    .line 428
    move-result v2

    .line 429
    goto :goto_7

    .line 430
    :cond_1c
    move v2, v15

    .line 431
    :goto_7
    if-nez v2, :cond_1d

    .line 432
    .line 433
    const/4 v2, -0x1

    .line 434
    if-ne v15, v2, :cond_1d

    .line 435
    .line 436
    const/4 v2, 0x3

    .line 437
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    invoke-virtual {v7, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    goto :goto_8

    .line 445
    :cond_1d
    if-nez v15, :cond_1e

    .line 446
    .line 447
    invoke-virtual {v7, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 448
    .line 449
    .line 450
    goto :goto_8

    .line 451
    :cond_1e
    iget-object v2, v0, LN1/c;->m:Landroid/app/Activity;

    .line 452
    .line 453
    invoke-static {v2, v13}, LV/i;->g(Landroid/app/Activity;Ljava/lang/String;)I

    .line 454
    .line 455
    .line 456
    move-result v2

    .line 457
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 458
    .line 459
    .line 460
    move-result-object v2

    .line 461
    invoke-virtual {v7, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 462
    .line 463
    .line 464
    :goto_8
    move/from16 v2, v16

    .line 465
    .line 466
    goto/16 :goto_4

    .line 467
    .line 468
    :cond_1f
    move/from16 v16, v2

    .line 469
    .line 470
    invoke-virtual {v7}, Ljava/util/HashSet;->isEmpty()Z

    .line 471
    .line 472
    .line 473
    move-result v1

    .line 474
    if-nez v1, :cond_20

    .line 475
    .line 476
    invoke-static {v7}, LV/i;->I(Ljava/util/HashSet;)Ljava/lang/Integer;

    .line 477
    .line 478
    .line 479
    move-result-object v1

    .line 480
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 481
    .line 482
    .line 483
    move-result v1

    .line 484
    return v1

    .line 485
    :cond_20
    :goto_9
    return v16
.end method

.method public final d()Z
    .locals 5

    .line 1
    iget-object v0, p0, LN1/c;->k:Landroid/content/Context;

    .line 2
    .line 3
    const/16 v1, 0x25

    .line 4
    .line 5
    invoke-static {v0, v1}, LV/i;->n(Landroid/content/Context;I)Ljava/util/ArrayList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v3, "android.permission.WRITE_CALENDAR"

    .line 14
    .line 15
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    move v3, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v3, v1

    .line 24
    :goto_0
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const-string v4, "android.permission.READ_CALENDAR"

    .line 27
    .line 28
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    move v0, v2

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v0, v1

    .line 37
    :goto_1
    if-eqz v3, :cond_2

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    return v2

    .line 42
    :cond_2
    const-string v2, "permissions_handler"

    .line 43
    .line 44
    if-nez v3, :cond_3

    .line 45
    .line 46
    const-string v3, "android.permission.WRITE_CALENDAR missing in manifest"

    .line 47
    .line 48
    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    :cond_3
    if-nez v0, :cond_4

    .line 52
    .line 53
    const-string v0, "android.permission.READ_CALENDAR missing in manifest"

    .line 54
    .line 55
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    :cond_4
    return v1
.end method

.method public final e(ILjava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, LN1/c;->m:Landroid/app/Activity;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 7
    .line 8
    invoke-direct {v0, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS"

    .line 12
    .line 13
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    iget-object p2, p0, LN1/c;->m:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-virtual {p2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v2, "package:"

    .line 28
    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {v0, p2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object p2, p0, LN1/c;->m:Landroid/app/Activity;

    .line 47
    .line 48
    invoke-virtual {p2, v0, p1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 49
    .line 50
    .line 51
    iget p1, p0, LN1/c;->n:I

    .line 52
    .line 53
    add-int/lit8 p1, p1, 0x1

    .line 54
    .line 55
    iput p1, p0, LN1/c;->n:I

    .line 56
    .line 57
    return-void
.end method
