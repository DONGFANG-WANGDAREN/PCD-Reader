.class public LM2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/n;
.implements Ld3/b;
.implements Le3/a;


# static fields
.field public static s:Ljava/lang/String; = null

.field public static t:Z = false

.field public static u:Z = false

.field public static v:I

.field public static w:Z


# instance fields
.field public k:Le3/b;

.field public l:LM2/c;

.field public m:Landroid/app/Application;

.field public n:Ld3/a;

.field public o:Landroidx/lifecycle/l;

.field public p:LM2/d;

.field public q:Landroid/app/Activity;

.field public r:Lh3/p;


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


# virtual methods
.method public final onAttachedToActivity(Le3/b;)V
    .locals 4

    .line 1
    iput-object p1, p0, LM2/g;->k:Le3/b;

    .line 2
    .line 3
    iget-object v0, p0, LM2/g;->n:Ld3/a;

    .line 4
    .line 5
    iget-object v1, v0, Ld3/a;->b:Lh3/f;

    .line 6
    .line 7
    iget-object v0, v0, Ld3/a;->a:Landroid/content/Context;

    .line 8
    .line 9
    check-cast v0, Landroid/app/Application;

    .line 10
    .line 11
    check-cast p1, Lk/W0;

    .line 12
    .line 13
    iget-object v2, p1, Lk/W0;->k:Landroid/content/Context;

    .line 14
    .line 15
    check-cast v2, Landroid/app/Activity;

    .line 16
    .line 17
    iput-object v2, p0, LM2/g;->q:Landroid/app/Activity;

    .line 18
    .line 19
    iput-object v0, p0, LM2/g;->m:Landroid/app/Application;

    .line 20
    .line 21
    new-instance v0, LM2/c;

    .line 22
    .line 23
    invoke-direct {v0, v2}, LM2/c;-><init>(Landroid/app/Activity;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, LM2/g;->l:LM2/c;

    .line 27
    .line 28
    new-instance v0, Lh3/p;

    .line 29
    .line 30
    const-string v3, "miguelruivo.flutter.plugins.filepicker"

    .line 31
    .line 32
    invoke-direct {v0, v1, v3}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, LM2/g;->r:Lh3/p;

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Lh3/p;->b(Lh3/n;)V

    .line 38
    .line 39
    .line 40
    new-instance v0, LC1/i;

    .line 41
    .line 42
    const-string v3, "miguelruivo.flutter.plugins.filepickerevent"

    .line 43
    .line 44
    invoke-direct {v0, v1, v3}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    new-instance v1, LC1/l;

    .line 48
    .line 49
    const/16 v3, 0x8

    .line 50
    .line 51
    invoke-direct {v1, v3, p0}, LC1/l;-><init>(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, LC1/i;->b0(Lh3/h;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, LM2/d;

    .line 58
    .line 59
    invoke-direct {v0, v2}, LM2/d;-><init>(Landroid/app/Activity;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, LM2/g;->p:LM2/d;

    .line 63
    .line 64
    iget-object v0, p0, LM2/g;->l:LM2/c;

    .line 65
    .line 66
    invoke-virtual {p1, v0}, Lk/W0;->a(Lh3/r;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p1, Lk/W0;->l:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p1, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;

    .line 72
    .line 73
    invoke-virtual {p1}, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;->getLifecycle()Landroidx/lifecycle/l;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iput-object p1, p0, LM2/g;->o:Landroidx/lifecycle/l;

    .line 78
    .line 79
    iget-object v0, p0, LM2/g;->p:LM2/d;

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroidx/lifecycle/l;->a(Landroidx/lifecycle/p;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM2/g;->n:Ld3/a;

    .line 2
    .line 3
    return-void
.end method

.method public final onDetachedFromActivity()V
    .locals 3

    .line 1
    iget-object v0, p0, LM2/g;->k:Le3/b;

    .line 2
    .line 3
    iget-object v1, p0, LM2/g;->l:LM2/c;

    .line 4
    .line 5
    check-cast v0, Lk/W0;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lk/W0;->m(Lh3/r;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, LM2/g;->k:Le3/b;

    .line 12
    .line 13
    iget-object v1, p0, LM2/g;->p:LM2/d;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v2, p0, LM2/g;->o:Landroidx/lifecycle/l;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Landroidx/lifecycle/l;->b(Landroidx/lifecycle/p;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, LM2/g;->m:Landroid/app/Application;

    .line 23
    .line 24
    iget-object v2, p0, LM2/g;->p:LM2/d;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    iput-object v0, p0, LM2/g;->o:Landroidx/lifecycle/l;

    .line 30
    .line 31
    iget-object v1, p0, LM2/g;->l:LM2/c;

    .line 32
    .line 33
    iput-object v0, v1, LM2/c;->s:Lh3/g;

    .line 34
    .line 35
    iput-object v0, p0, LM2/g;->l:LM2/c;

    .line 36
    .line 37
    iget-object v1, p0, LM2/g;->r:Lh3/p;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lh3/p;->b(Lh3/n;)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, LM2/g;->r:Lh3/p;

    .line 43
    .line 44
    iput-object v0, p0, LM2/g;->m:Landroid/app/Application;

    .line 45
    .line 46
    return-void
.end method

.method public final onDetachedFromActivityForConfigChanges()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM2/g;->onDetachedFromActivity()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, LM2/g;->n:Ld3/a;

    .line 3
    .line 4
    return-void
.end method

.method public final onMethodCall(Lh3/m;Lh3/o;)V
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, LM2/g;->q:Landroid/app/Activity;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    const-string v0, "file picker plugin requires a foreground activity"

    .line 11
    .line 12
    move-object/from16 v2, p2

    .line 13
    .line 14
    check-cast v2, LM2/f;

    .line 15
    .line 16
    const-string v4, "no_activity"

    .line 17
    .line 18
    invoke-virtual {v2, v4, v0, v3}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance v2, LM2/f;

    .line 23
    .line 24
    move-object/from16 v4, p2

    .line 25
    .line 26
    check-cast v4, LM2/f;

    .line 27
    .line 28
    invoke-direct {v2, v4}, LM2/f;-><init>(LM2/f;)V

    .line 29
    .line 30
    .line 31
    iget-object v4, v0, Lh3/m;->b:Ljava/lang/Object;

    .line 32
    .line 33
    iget-object v0, v0, Lh3/m;->a:Ljava/lang/String;

    .line 34
    .line 35
    check-cast v4, Ljava/util/HashMap;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    const-string v7, "clear"

    .line 40
    .line 41
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    if-eqz v7, :cond_1

    .line 46
    .line 47
    iget-object v0, v1, LM2/g;->q:Landroid/app/Activity;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :try_start_0
    new-instance v3, Ljava/io/File;

    .line 54
    .line 55
    new-instance v4, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v0, "/file_picker/"

    .line 68
    .line 69
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-direct {v3, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v3}, Ld4/a;->K(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    .line 81
    .line 82
    const/4 v5, 0x1

    .line 83
    goto :goto_0

    .line 84
    :catch_0
    move-exception v0

    .line 85
    new-instance v3, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    const-string v4, "There was an error while clearing cached files: "

    .line 88
    .line 89
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    const-string v3, "FilePickerUtils"

    .line 104
    .line 105
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    const/4 v5, 0x0

    .line 109
    :goto_0
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_1
    const-string v8, "video"

    .line 118
    .line 119
    const-string v10, "media"

    .line 120
    .line 121
    const-string v12, "image"

    .line 122
    .line 123
    const-string v14, "audio"

    .line 124
    .line 125
    const-string v5, "any"

    .line 126
    .line 127
    const/16 v16, -0x1

    .line 128
    .line 129
    const-string v7, "custom"

    .line 130
    .line 131
    const-string v9, "File picker is already active"

    .line 132
    .line 133
    const-string v11, "already_active"

    .line 134
    .line 135
    const-string v17, "audio/*"

    .line 136
    .line 137
    const-string v18, "image/*,video/*"

    .line 138
    .line 139
    const-string v19, "video/*"

    .line 140
    .line 141
    const-string v13, "*/*"

    .line 142
    .line 143
    const-string v15, "image/*"

    .line 144
    .line 145
    const-string v6, "Can\'t handle the provided file type."

    .line 146
    .line 147
    const-string v3, "invalid_format_type"

    .line 148
    .line 149
    move-object/from16 v21, v15

    .line 150
    .line 151
    const-string v15, "Can\'t find a valid activity to handle the request. Make sure you\'ve a file explorer installed."

    .line 152
    .line 153
    move-object/from16 v22, v3

    .line 154
    .line 155
    const-string v3, "FilePickerDelegate"

    .line 156
    .line 157
    move-object/from16 v23, v6

    .line 158
    .line 159
    const-string v6, "android.intent.extra.MIME_TYPES"

    .line 160
    .line 161
    move-object/from16 v24, v3

    .line 162
    .line 163
    const-string v3, ","

    .line 164
    .line 165
    move-object/from16 v25, v15

    .line 166
    .line 167
    const-string v15, "android.intent.category.OPENABLE"

    .line 168
    .line 169
    move-object/from16 v26, v6

    .line 170
    .line 171
    const-string v6, "allowedExtensions"

    .line 172
    .line 173
    move-object/from16 v27, v13

    .line 174
    .line 175
    const-string v13, "dir"

    .line 176
    .line 177
    if-eqz v0, :cond_10

    .line 178
    .line 179
    move-object/from16 v28, v3

    .line 180
    .line 181
    const-string v3, "save"

    .line 182
    .line 183
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    if-eqz v3, :cond_f

    .line 188
    .line 189
    const-string v0, "fileName"

    .line 190
    .line 191
    invoke-virtual {v4, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Ljava/lang/String;

    .line 196
    .line 197
    const-string v3, "fileType"

    .line 198
    .line 199
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    check-cast v3, Ljava/lang/String;

    .line 204
    .line 205
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 209
    .line 210
    .line 211
    move-result v29

    .line 212
    sparse-switch v29, :sswitch_data_0

    .line 213
    .line 214
    .line 215
    :goto_1
    move/from16 v5, v16

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :sswitch_0
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v3

    .line 222
    if-nez v3, :cond_2

    .line 223
    .line 224
    goto :goto_1

    .line 225
    :cond_2
    const/4 v5, 0x6

    .line 226
    goto :goto_2

    .line 227
    :sswitch_1
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    if-nez v3, :cond_3

    .line 232
    .line 233
    goto :goto_1

    .line 234
    :cond_3
    const/4 v5, 0x5

    .line 235
    goto :goto_2

    .line 236
    :sswitch_2
    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    if-nez v3, :cond_4

    .line 241
    .line 242
    goto :goto_1

    .line 243
    :cond_4
    const/4 v5, 0x4

    .line 244
    goto :goto_2

    .line 245
    :sswitch_3
    invoke-virtual {v3, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    if-nez v3, :cond_5

    .line 250
    .line 251
    goto :goto_1

    .line 252
    :cond_5
    const/4 v5, 0x3

    .line 253
    goto :goto_2

    .line 254
    :sswitch_4
    invoke-virtual {v3, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    if-nez v3, :cond_6

    .line 259
    .line 260
    goto :goto_1

    .line 261
    :cond_6
    const/4 v5, 0x2

    .line 262
    goto :goto_2

    .line 263
    :sswitch_5
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v3

    .line 267
    if-nez v3, :cond_7

    .line 268
    .line 269
    goto :goto_1

    .line 270
    :cond_7
    const/4 v5, 0x1

    .line 271
    goto :goto_2

    .line 272
    :sswitch_6
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v3

    .line 276
    if-nez v3, :cond_8

    .line 277
    .line 278
    goto :goto_1

    .line 279
    :cond_8
    const/4 v5, 0x0

    .line 280
    :goto_2
    packed-switch v5, :pswitch_data_0

    .line 281
    .line 282
    .line 283
    const/4 v3, 0x0

    .line 284
    goto :goto_3

    .line 285
    :pswitch_0
    move-object/from16 v3, v19

    .line 286
    .line 287
    goto :goto_3

    .line 288
    :pswitch_1
    move-object/from16 v3, v18

    .line 289
    .line 290
    goto :goto_3

    .line 291
    :pswitch_2
    move-object/from16 v3, v21

    .line 292
    .line 293
    goto :goto_3

    .line 294
    :pswitch_3
    move-object/from16 v3, v17

    .line 295
    .line 296
    goto :goto_3

    .line 297
    :pswitch_4
    move-object v3, v13

    .line 298
    goto :goto_3

    .line 299
    :pswitch_5
    move-object/from16 v3, v27

    .line 300
    .line 301
    :goto_3
    const-string v5, "initialDirectory"

    .line 302
    .line 303
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    check-cast v5, Ljava/lang/String;

    .line 308
    .line 309
    invoke-virtual {v4, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v6

    .line 313
    check-cast v6, Ljava/util/ArrayList;

    .line 314
    .line 315
    invoke-static {v6}, Ld4/a;->z(Ljava/util/ArrayList;)[Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v6

    .line 319
    const-string v7, "bytes"

    .line 320
    .line 321
    invoke-virtual {v4, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    check-cast v4, [B

    .line 326
    .line 327
    iget-object v7, v1, LM2/g;->l:LM2/c;

    .line 328
    .line 329
    iget-object v8, v7, LM2/c;->k:Landroid/app/Activity;

    .line 330
    .line 331
    iget-object v10, v7, LM2/c;->l:LM2/f;

    .line 332
    .line 333
    if-eqz v10, :cond_9

    .line 334
    .line 335
    const/4 v10, 0x0

    .line 336
    invoke-virtual {v2, v11, v9, v10}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    return-void

    .line 340
    :cond_9
    iput-object v2, v7, LM2/c;->l:LM2/f;

    .line 341
    .line 342
    new-instance v2, Landroid/content/Intent;

    .line 343
    .line 344
    const-string v9, "android.intent.action.CREATE_DOCUMENT"

    .line 345
    .line 346
    invoke-direct {v2, v9}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v2, v15}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 350
    .line 351
    .line 352
    if-eqz v0, :cond_a

    .line 353
    .line 354
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 355
    .line 356
    .line 357
    move-result v9

    .line 358
    if-nez v9, :cond_a

    .line 359
    .line 360
    const-string v9, "android.intent.extra.TITLE"

    .line 361
    .line 362
    invoke-virtual {v2, v9, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 363
    .line 364
    .line 365
    :cond_a
    iput-object v4, v7, LM2/c;->t:[B

    .line 366
    .line 367
    if-eqz v3, :cond_b

    .line 368
    .line 369
    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    if-nez v0, :cond_b

    .line 374
    .line 375
    move-object/from16 v0, v28

    .line 376
    .line 377
    invoke-virtual {v3, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    array-length v0, v0

    .line 382
    const/4 v4, 0x1

    .line 383
    if-ne v0, v4, :cond_b

    .line 384
    .line 385
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 386
    .line 387
    .line 388
    goto :goto_4

    .line 389
    :cond_b
    move-object/from16 v3, v27

    .line 390
    .line 391
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 392
    .line 393
    .line 394
    :goto_4
    if-eqz v5, :cond_c

    .line 395
    .line 396
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 397
    .line 398
    .line 399
    move-result v0

    .line 400
    if-nez v0, :cond_c

    .line 401
    .line 402
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 403
    .line 404
    const/16 v3, 0x1a

    .line 405
    .line 406
    if-lt v0, v3, :cond_c

    .line 407
    .line 408
    const-string v0, "android.provider.extra.INITIAL_URI"

    .line 409
    .line 410
    invoke-static {v5}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    invoke-virtual {v2, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 415
    .line 416
    .line 417
    :cond_c
    if-eqz v6, :cond_d

    .line 418
    .line 419
    array-length v0, v6

    .line 420
    if-lez v0, :cond_d

    .line 421
    .line 422
    move-object/from16 v0, v26

    .line 423
    .line 424
    invoke-virtual {v2, v0, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 425
    .line 426
    .line 427
    :cond_d
    invoke-virtual {v8}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    invoke-virtual {v2, v0}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    if-eqz v0, :cond_e

    .line 436
    .line 437
    sget v0, LM2/c;->v:I

    .line 438
    .line 439
    invoke-virtual {v8, v2, v0}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 440
    .line 441
    .line 442
    return-void

    .line 443
    :cond_e
    move-object/from16 v2, v24

    .line 444
    .line 445
    move-object/from16 v0, v25

    .line 446
    .line 447
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 448
    .line 449
    .line 450
    move-object/from16 v2, v22

    .line 451
    .line 452
    move-object/from16 v0, v23

    .line 453
    .line 454
    invoke-virtual {v7, v2, v0}, LM2/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    return-void

    .line 458
    :cond_f
    move-object/from16 v32, v28

    .line 459
    .line 460
    :goto_5
    move-object/from16 v30, v22

    .line 461
    .line 462
    move-object/from16 v3, v24

    .line 463
    .line 464
    move-object/from16 v31, v26

    .line 465
    .line 466
    const/16 v20, 0x1

    .line 467
    .line 468
    goto :goto_6

    .line 469
    :cond_10
    move-object/from16 v32, v3

    .line 470
    .line 471
    goto :goto_5

    .line 472
    :goto_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 473
    .line 474
    .line 475
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 476
    .line 477
    .line 478
    move-result v22

    .line 479
    sparse-switch v22, :sswitch_data_1

    .line 480
    .line 481
    .line 482
    :goto_7
    move/from16 v5, v16

    .line 483
    .line 484
    goto :goto_8

    .line 485
    :sswitch_7
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 486
    .line 487
    .line 488
    move-result v5

    .line 489
    if-nez v5, :cond_11

    .line 490
    .line 491
    goto :goto_7

    .line 492
    :cond_11
    const/4 v5, 0x6

    .line 493
    goto :goto_8

    .line 494
    :sswitch_8
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 495
    .line 496
    .line 497
    move-result v5

    .line 498
    if-nez v5, :cond_12

    .line 499
    .line 500
    goto :goto_7

    .line 501
    :cond_12
    const/4 v5, 0x5

    .line 502
    goto :goto_8

    .line 503
    :sswitch_9
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 504
    .line 505
    .line 506
    move-result v5

    .line 507
    if-nez v5, :cond_13

    .line 508
    .line 509
    goto :goto_7

    .line 510
    :cond_13
    const/4 v5, 0x4

    .line 511
    goto :goto_8

    .line 512
    :sswitch_a
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v5

    .line 516
    if-nez v5, :cond_14

    .line 517
    .line 518
    goto :goto_7

    .line 519
    :cond_14
    const/4 v5, 0x3

    .line 520
    goto :goto_8

    .line 521
    :sswitch_b
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    move-result v5

    .line 525
    if-nez v5, :cond_15

    .line 526
    .line 527
    goto :goto_7

    .line 528
    :cond_15
    const/4 v5, 0x2

    .line 529
    goto :goto_8

    .line 530
    :sswitch_c
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 531
    .line 532
    .line 533
    move-result v5

    .line 534
    if-nez v5, :cond_16

    .line 535
    .line 536
    goto :goto_7

    .line 537
    :cond_16
    move/from16 v5, v20

    .line 538
    .line 539
    goto :goto_8

    .line 540
    :sswitch_d
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    move-result v5

    .line 544
    if-nez v5, :cond_17

    .line 545
    .line 546
    goto :goto_7

    .line 547
    :cond_17
    const/4 v5, 0x0

    .line 548
    :goto_8
    packed-switch v5, :pswitch_data_1

    .line 549
    .line 550
    .line 551
    const/4 v5, 0x0

    .line 552
    goto :goto_9

    .line 553
    :pswitch_6
    move-object/from16 v5, v19

    .line 554
    .line 555
    goto :goto_9

    .line 556
    :pswitch_7
    move-object/from16 v5, v18

    .line 557
    .line 558
    goto :goto_9

    .line 559
    :pswitch_8
    move-object/from16 v5, v21

    .line 560
    .line 561
    goto :goto_9

    .line 562
    :pswitch_9
    move-object/from16 v5, v17

    .line 563
    .line 564
    goto :goto_9

    .line 565
    :pswitch_a
    move-object v5, v13

    .line 566
    goto :goto_9

    .line 567
    :pswitch_b
    move-object/from16 v5, v27

    .line 568
    .line 569
    :goto_9
    sput-object v5, LM2/g;->s:Ljava/lang/String;

    .line 570
    .line 571
    if-nez v5, :cond_18

    .line 572
    .line 573
    invoke-virtual {v2}, LM2/f;->a()V

    .line 574
    .line 575
    .line 576
    goto :goto_a

    .line 577
    :cond_18
    if-eq v5, v13, :cond_19

    .line 578
    .line 579
    const-string v5, "allowMultipleSelection"

    .line 580
    .line 581
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v5

    .line 585
    check-cast v5, Ljava/lang/Boolean;

    .line 586
    .line 587
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 588
    .line 589
    .line 590
    move-result v5

    .line 591
    sput-boolean v5, LM2/g;->t:Z

    .line 592
    .line 593
    const-string v5, "withData"

    .line 594
    .line 595
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 596
    .line 597
    .line 598
    move-result-object v5

    .line 599
    check-cast v5, Ljava/lang/Boolean;

    .line 600
    .line 601
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 602
    .line 603
    .line 604
    move-result v5

    .line 605
    sput-boolean v5, LM2/g;->u:Z

    .line 606
    .line 607
    const-string v5, "allowCompression"

    .line 608
    .line 609
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 610
    .line 611
    .line 612
    move-result-object v5

    .line 613
    check-cast v5, Ljava/lang/Boolean;

    .line 614
    .line 615
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 616
    .line 617
    .line 618
    move-result v5

    .line 619
    sput-boolean v5, LM2/g;->w:Z

    .line 620
    .line 621
    const-string v5, "compressionQuality"

    .line 622
    .line 623
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    move-result-object v5

    .line 627
    check-cast v5, Ljava/lang/Integer;

    .line 628
    .line 629
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 630
    .line 631
    .line 632
    move-result v5

    .line 633
    sput v5, LM2/g;->v:I

    .line 634
    .line 635
    invoke-virtual {v4, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v4

    .line 639
    check-cast v4, Ljava/util/ArrayList;

    .line 640
    .line 641
    invoke-static {v4}, Ld4/a;->z(Ljava/util/ArrayList;)[Ljava/lang/String;

    .line 642
    .line 643
    .line 644
    move-result-object v10

    .line 645
    goto :goto_b

    .line 646
    :cond_19
    :goto_a
    const/4 v10, 0x0

    .line 647
    :goto_b
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 648
    .line 649
    .line 650
    move-result v0

    .line 651
    if-eqz v0, :cond_1a

    .line 652
    .line 653
    if-eqz v10, :cond_1b

    .line 654
    .line 655
    array-length v0, v10

    .line 656
    if-nez v0, :cond_1a

    .line 657
    .line 658
    goto :goto_c

    .line 659
    :cond_1a
    const/4 v4, 0x0

    .line 660
    goto :goto_d

    .line 661
    :cond_1b
    :goto_c
    const-string v0, "FilePicker"

    .line 662
    .line 663
    const-string v3, "Unsupported filter. Make sure that you are only using the extension without the dot, (ie., jpg instead of .jpg). This could also have happened because you are using an unsupported file extension.  If the problem persists, you may want to consider using FileType.any instead."

    .line 664
    .line 665
    const/4 v4, 0x0

    .line 666
    invoke-virtual {v2, v0, v3, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 667
    .line 668
    .line 669
    return-void

    .line 670
    :goto_d
    iget-object v0, v1, LM2/g;->l:LM2/c;

    .line 671
    .line 672
    sget-object v5, LM2/g;->s:Ljava/lang/String;

    .line 673
    .line 674
    sget-boolean v6, LM2/g;->t:Z

    .line 675
    .line 676
    sget-boolean v7, LM2/g;->u:Z

    .line 677
    .line 678
    sget-boolean v8, LM2/g;->w:Z

    .line 679
    .line 680
    sget v12, LM2/g;->v:I

    .line 681
    .line 682
    iget-object v14, v0, LM2/c;->l:LM2/f;

    .line 683
    .line 684
    if-eqz v14, :cond_1c

    .line 685
    .line 686
    invoke-virtual {v2, v11, v9, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 687
    .line 688
    .line 689
    return-void

    .line 690
    :cond_1c
    iput-object v2, v0, LM2/c;->l:LM2/f;

    .line 691
    .line 692
    iput-object v5, v0, LM2/c;->o:Ljava/lang/String;

    .line 693
    .line 694
    iput-boolean v6, v0, LM2/c;->m:Z

    .line 695
    .line 696
    iput-boolean v7, v0, LM2/c;->n:Z

    .line 697
    .line 698
    iput-object v10, v0, LM2/c;->r:[Ljava/lang/String;

    .line 699
    .line 700
    iput v12, v0, LM2/c;->q:I

    .line 701
    .line 702
    iput-boolean v8, v0, LM2/c;->p:Z

    .line 703
    .line 704
    iget-object v2, v0, LM2/c;->k:Landroid/app/Activity;

    .line 705
    .line 706
    if-nez v5, :cond_1d

    .line 707
    .line 708
    return-void

    .line 709
    :cond_1d
    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 710
    .line 711
    .line 712
    move-result v4

    .line 713
    if-eqz v4, :cond_1e

    .line 714
    .line 715
    new-instance v4, Landroid/content/Intent;

    .line 716
    .line 717
    const-string v5, "android.intent.action.OPEN_DOCUMENT_TREE"

    .line 718
    .line 719
    invoke-direct {v4, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 720
    .line 721
    .line 722
    goto/16 :goto_f

    .line 723
    .line 724
    :cond_1e
    iget-object v4, v0, LM2/c;->o:Ljava/lang/String;

    .line 725
    .line 726
    move-object/from16 v5, v21

    .line 727
    .line 728
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 729
    .line 730
    .line 731
    move-result v4

    .line 732
    if-eqz v4, :cond_1f

    .line 733
    .line 734
    new-instance v4, Landroid/content/Intent;

    .line 735
    .line 736
    const-string v5, "android.intent.action.PICK"

    .line 737
    .line 738
    sget-object v6, Landroid/provider/MediaStore$Images$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 739
    .line 740
    invoke-direct {v4, v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 741
    .line 742
    .line 743
    goto :goto_e

    .line 744
    :cond_1f
    new-instance v4, Landroid/content/Intent;

    .line 745
    .line 746
    const-string v5, "android.intent.action.OPEN_DOCUMENT"

    .line 747
    .line 748
    invoke-direct {v4, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 749
    .line 750
    .line 751
    invoke-virtual {v4, v15}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 752
    .line 753
    .line 754
    :goto_e
    new-instance v5, Ljava/lang/StringBuilder;

    .line 755
    .line 756
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 757
    .line 758
    .line 759
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 760
    .line 761
    .line 762
    move-result-object v6

    .line 763
    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    move-result-object v6

    .line 767
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 768
    .line 769
    .line 770
    sget-object v6, Ljava/io/File;->separator:Ljava/lang/String;

    .line 771
    .line 772
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 773
    .line 774
    .line 775
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 776
    .line 777
    .line 778
    move-result-object v5

    .line 779
    invoke-static {v5}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 780
    .line 781
    .line 782
    move-result-object v5

    .line 783
    new-instance v6, Ljava/lang/StringBuilder;

    .line 784
    .line 785
    const-string v7, "Selected type "

    .line 786
    .line 787
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 788
    .line 789
    .line 790
    iget-object v7, v0, LM2/c;->o:Ljava/lang/String;

    .line 791
    .line 792
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 793
    .line 794
    .line 795
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v6

    .line 799
    invoke-static {v3, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 800
    .line 801
    .line 802
    iget-object v6, v0, LM2/c;->o:Ljava/lang/String;

    .line 803
    .line 804
    invoke-virtual {v4, v5, v6}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 805
    .line 806
    .line 807
    iget-object v5, v0, LM2/c;->o:Ljava/lang/String;

    .line 808
    .line 809
    invoke-virtual {v4, v5}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 810
    .line 811
    .line 812
    const-string v5, "android.intent.extra.ALLOW_MULTIPLE"

    .line 813
    .line 814
    iget-boolean v6, v0, LM2/c;->m:Z

    .line 815
    .line 816
    invoke-virtual {v4, v5, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 817
    .line 818
    .line 819
    const-string v5, "multi-pick"

    .line 820
    .line 821
    iget-boolean v6, v0, LM2/c;->m:Z

    .line 822
    .line 823
    invoke-virtual {v4, v5, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 824
    .line 825
    .line 826
    iget-object v5, v0, LM2/c;->o:Ljava/lang/String;

    .line 827
    .line 828
    move-object/from16 v6, v32

    .line 829
    .line 830
    invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 831
    .line 832
    .line 833
    move-result v5

    .line 834
    if-eqz v5, :cond_20

    .line 835
    .line 836
    iget-object v5, v0, LM2/c;->o:Ljava/lang/String;

    .line 837
    .line 838
    invoke-virtual {v5, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 839
    .line 840
    .line 841
    move-result-object v5

    .line 842
    iput-object v5, v0, LM2/c;->r:[Ljava/lang/String;

    .line 843
    .line 844
    :cond_20
    iget-object v5, v0, LM2/c;->r:[Ljava/lang/String;

    .line 845
    .line 846
    if-eqz v5, :cond_21

    .line 847
    .line 848
    move-object/from16 v6, v31

    .line 849
    .line 850
    invoke-virtual {v4, v6, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 851
    .line 852
    .line 853
    :cond_21
    :goto_f
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 854
    .line 855
    .line 856
    move-result-object v5

    .line 857
    invoke-virtual {v4, v5}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 858
    .line 859
    .line 860
    move-result-object v5

    .line 861
    if-eqz v5, :cond_22

    .line 862
    .line 863
    sget v0, LM2/c;->u:I

    .line 864
    .line 865
    invoke-virtual {v2, v4, v0}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 866
    .line 867
    .line 868
    return-void

    .line 869
    :cond_22
    move-object/from16 v2, v25

    .line 870
    .line 871
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 872
    .line 873
    .line 874
    move-object/from16 v2, v23

    .line 875
    .line 876
    move-object/from16 v3, v30

    .line 877
    .line 878
    invoke-virtual {v0, v3, v2}, LM2/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 879
    .line 880
    .line 881
    return-void

    .line 882
    nop

    .line 883
    :sswitch_data_0
    .sparse-switch
        -0x5069748f -> :sswitch_6
        0x179ec -> :sswitch_5
        0x1848d -> :sswitch_4
        0x58d9bd6 -> :sswitch_3
        0x5faa95b -> :sswitch_2
        0x62f6fe4 -> :sswitch_1
        0x6b0147b -> :sswitch_0
    .end sparse-switch

    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    :sswitch_data_1
    .sparse-switch
        -0x5069748f -> :sswitch_d
        0x179ec -> :sswitch_c
        0x1848d -> :sswitch_b
        0x58d9bd6 -> :sswitch_a
        0x5faa95b -> :sswitch_9
        0x62f6fe4 -> :sswitch_8
        0x6b0147b -> :sswitch_7
    .end sparse-switch

    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch
.end method

.method public final onReattachedToActivityForConfigChanges(Le3/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM2/g;->onAttachedToActivity(Le3/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
