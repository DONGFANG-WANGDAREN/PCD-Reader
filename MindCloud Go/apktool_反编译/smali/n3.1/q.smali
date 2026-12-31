.class public Ln3/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;
.implements Le3/a;
.implements Ln3/i;


# instance fields
.field public k:Ld3/a;

.field public l:Lk/W0;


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
.method public final a()Ln3/b;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Ln3/q;->l:Lk/W0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    iget-object v3, v1, Lk/W0;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v3, Landroid/app/Activity;

    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, v1, Lk/W0;->m:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, Ln3/o;

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    move-object v1, v2

    .line 21
    :goto_1
    if-eqz v1, :cond_e

    .line 22
    .line 23
    iget-object v3, v1, Ln3/o;->n:LO/m;

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    new-instance v4, Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    iget-object v5, v3, LO/m;->k:Landroid/content/Context;

    .line 34
    .line 35
    const-string v6, "flutter_image_picker_shared_preference"

    .line 36
    .line 37
    const/4 v7, 0x0

    .line 38
    invoke-virtual {v5, v6, v7}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    const-string v6, "flutter_image_picker_image_path"

    .line 43
    .line 44
    invoke-interface {v5, v6}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    const-string v9, "pathList"

    .line 49
    .line 50
    const/4 v10, 0x1

    .line 51
    if-eqz v8, :cond_2

    .line 52
    .line 53
    invoke-interface {v5, v6, v2}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    new-instance v7, Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-direct {v7, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move v7, v10

    .line 68
    :cond_2
    const-string v6, "flutter_image_picker_error_code"

    .line 69
    .line 70
    invoke-interface {v5, v6}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    const-string v11, "error"

    .line 75
    .line 76
    const-string v12, ""

    .line 77
    .line 78
    if-eqz v8, :cond_3

    .line 79
    .line 80
    new-instance v7, Ln3/a;

    .line 81
    .line 82
    invoke-interface {v5, v6, v12}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    const-string v8, "flutter_image_picker_error_message"

    .line 87
    .line 88
    invoke-interface {v5, v8, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    invoke-direct {v7, v6, v8}, Ln3/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4, v11, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    move v10, v7

    .line 100
    :goto_2
    const-string v6, "imageQuality"

    .line 101
    .line 102
    const/16 v7, 0x64

    .line 103
    .line 104
    const-string v8, "maxHeight"

    .line 105
    .line 106
    const-string v13, "maxWidth"

    .line 107
    .line 108
    const-string v14, "type"

    .line 109
    .line 110
    if-eqz v10, :cond_8

    .line 111
    .line 112
    const-string v10, "flutter_image_picker_type"

    .line 113
    .line 114
    invoke-interface {v5, v10}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 115
    .line 116
    .line 117
    move-result v15

    .line 118
    if-eqz v15, :cond_5

    .line 119
    .line 120
    invoke-interface {v5, v10, v12}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v10

    .line 124
    const-string v12, "video"

    .line 125
    .line 126
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    if-eqz v10, :cond_4

    .line 131
    .line 132
    sget-object v10, Ln3/c;->n:Ln3/c;

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_4
    sget-object v10, Ln3/c;->m:Ln3/c;

    .line 136
    .line 137
    :goto_3
    invoke-virtual {v4, v14, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    :cond_5
    const-string v10, "flutter_image_picker_max_width"

    .line 141
    .line 142
    invoke-interface {v5, v10}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result v12

    .line 146
    move-object v15, v2

    .line 147
    move-object/from16 v16, v3

    .line 148
    .line 149
    const-wide/16 v2, 0x0

    .line 150
    .line 151
    if-eqz v12, :cond_6

    .line 152
    .line 153
    invoke-interface {v5, v10, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 154
    .line 155
    .line 156
    move-result-wide v17

    .line 157
    invoke-static/range {v17 .. v18}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 158
    .line 159
    .line 160
    move-result-wide v17

    .line 161
    invoke-static/range {v17 .. v18}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 162
    .line 163
    .line 164
    move-result-object v10

    .line 165
    invoke-virtual {v4, v13, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    :cond_6
    const-string v10, "flutter_image_picker_max_height"

    .line 169
    .line 170
    invoke-interface {v5, v10}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 171
    .line 172
    .line 173
    move-result v12

    .line 174
    if-eqz v12, :cond_7

    .line 175
    .line 176
    invoke-interface {v5, v10, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 177
    .line 178
    .line 179
    move-result-wide v2

    .line 180
    invoke-static {v2, v3}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 181
    .line 182
    .line 183
    move-result-wide v2

    .line 184
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {v4, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    :cond_7
    const-string v2, "flutter_image_picker_image_quality"

    .line 192
    .line 193
    invoke-interface {v5, v2, v7}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    invoke-virtual {v4, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    goto :goto_4

    .line 205
    :cond_8
    move-object v15, v2

    .line 206
    move-object/from16 v16, v3

    .line 207
    .line 208
    :goto_4
    invoke-virtual {v4}, Ljava/util/HashMap;->isEmpty()Z

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    if-eqz v2, :cond_9

    .line 213
    .line 214
    return-object v15

    .line 215
    :cond_9
    invoke-virtual {v4, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    check-cast v2, Ln3/c;

    .line 220
    .line 221
    invoke-virtual {v4, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    check-cast v3, Ljava/util/ArrayList;

    .line 226
    .line 227
    if-eqz v2, :cond_d

    .line 228
    .line 229
    if-nez v3, :cond_a

    .line 230
    .line 231
    goto :goto_7

    .line 232
    :cond_a
    new-instance v5, Ljava/util/ArrayList;

    .line 233
    .line 234
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 242
    .line 243
    .line 244
    move-result v9

    .line 245
    if-eqz v9, :cond_c

    .line 246
    .line 247
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v9

    .line 251
    check-cast v9, Ljava/lang/String;

    .line 252
    .line 253
    invoke-virtual {v4, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v10

    .line 257
    check-cast v10, Ljava/lang/Double;

    .line 258
    .line 259
    invoke-virtual {v4, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v12

    .line 263
    check-cast v12, Ljava/lang/Double;

    .line 264
    .line 265
    invoke-virtual {v4, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v14

    .line 269
    check-cast v14, Ljava/lang/Integer;

    .line 270
    .line 271
    if-nez v14, :cond_b

    .line 272
    .line 273
    move v14, v7

    .line 274
    goto :goto_6

    .line 275
    :cond_b
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 276
    .line 277
    .line 278
    move-result v14

    .line 279
    :goto_6
    iget-object v15, v1, Ln3/o;->m:LO/m;

    .line 280
    .line 281
    invoke-virtual {v15, v9, v10, v12, v14}, LO/m;->d(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    goto :goto_5

    .line 289
    :cond_c
    invoke-virtual/range {v16 .. v16}, LO/m;->c()V

    .line 290
    .line 291
    .line 292
    new-instance v1, Ln3/b;

    .line 293
    .line 294
    invoke-virtual {v4, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    check-cast v3, Ln3/a;

    .line 299
    .line 300
    invoke-direct {v1, v2, v3, v5}, Ln3/b;-><init>(Ln3/c;Ln3/a;Ljava/util/List;)V

    .line 301
    .line 302
    .line 303
    return-object v1

    .line 304
    :cond_d
    :goto_7
    invoke-virtual/range {v16 .. v16}, LO/m;->c()V

    .line 305
    .line 306
    .line 307
    return-object v15

    .line 308
    :cond_e
    new-instance v1, Ln3/d;

    .line 309
    .line 310
    const-string v2, "no_activity"

    .line 311
    .line 312
    const-string v3, "image_picker plugin requires a foreground activity."

    .line 313
    .line 314
    invoke-direct {v1, v2, v3}, Ln3/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    throw v1
.end method

.method public final onAttachedToActivity(Le3/b;)V
    .locals 6

    .line 1
    iget-object v0, p0, Ln3/q;->k:Ld3/a;

    .line 2
    .line 3
    iget-object v1, v0, Ld3/a;->b:Lh3/f;

    .line 4
    .line 5
    iget-object v0, v0, Ld3/a;->a:Landroid/content/Context;

    .line 6
    .line 7
    check-cast v0, Landroid/app/Application;

    .line 8
    .line 9
    move-object v2, p1

    .line 10
    check-cast v2, Lk/W0;

    .line 11
    .line 12
    iget-object v3, v2, Lk/W0;->k:Landroid/content/Context;

    .line 13
    .line 14
    check-cast v3, Landroid/app/Activity;

    .line 15
    .line 16
    new-instance v4, Lk/W0;

    .line 17
    .line 18
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, v4, Lk/W0;->k:Landroid/content/Context;

    .line 22
    .line 23
    iput-object v3, v4, Lk/W0;->l:Ljava/lang/Object;

    .line 24
    .line 25
    iput-object p1, v4, Lk/W0;->o:Ljava/lang/Object;

    .line 26
    .line 27
    iput-object v1, v4, Lk/W0;->p:Ljava/lang/Object;

    .line 28
    .line 29
    new-instance p1, LO/m;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-direct {p1, v3, v0}, LO/m;-><init>(Landroid/content/Context;B)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Ln0/K;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v5, LO/m;

    .line 41
    .line 42
    invoke-direct {v5, v3, v0}, LO/m;-><init>(Landroid/app/Activity;Ln0/K;)V

    .line 43
    .line 44
    .line 45
    new-instance v0, Ln3/o;

    .line 46
    .line 47
    invoke-direct {v0, v3, v5, p1}, Ln3/o;-><init>(Landroid/app/Activity;LO/m;LO/m;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, v4, Lk/W0;->m:Ljava/lang/Object;

    .line 51
    .line 52
    sget-object p1, Ln3/i;->d:Ln3/h;

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    invoke-static {v1, p0}, Ln3/h;->a(Lh3/f;Ln3/q;)V

    .line 58
    .line 59
    .line 60
    new-instance p1, Ln3/p;

    .line 61
    .line 62
    invoke-direct {p1, p0, v3}, Ln3/p;-><init>(Ln3/q;Landroid/app/Activity;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, v4, Lk/W0;->n:Ljava/lang/Object;

    .line 66
    .line 67
    iget-object p1, v4, Lk/W0;->m:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p1, Ln3/o;

    .line 70
    .line 71
    invoke-virtual {v2, p1}, Lk/W0;->a(Lh3/r;)V

    .line 72
    .line 73
    .line 74
    iget-object p1, v4, Lk/W0;->m:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p1, Ln3/o;

    .line 77
    .line 78
    invoke-virtual {v2, p1}, Lk/W0;->b(Lh3/s;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, v2, Lk/W0;->l:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast p1, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;

    .line 84
    .line 85
    invoke-virtual {p1}, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;->getLifecycle()Landroidx/lifecycle/l;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p1, v4, Lk/W0;->q:Ljava/lang/Object;

    .line 90
    .line 91
    iget-object v0, v4, Lk/W0;->n:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v0, Ln3/p;

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroidx/lifecycle/l;->a(Landroidx/lifecycle/p;)V

    .line 96
    .line 97
    .line 98
    iput-object v4, p0, Ln3/q;->l:Lk/W0;

    .line 99
    .line 100
    return-void
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln3/q;->k:Ld3/a;

    .line 2
    .line 3
    return-void
.end method

.method public final onDetachedFromActivity()V
    .locals 4

    .line 1
    iget-object v0, p0, Ln3/q;->l:Lk/W0;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v1, v0, Lk/W0;->o:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Le3/b;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v3, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v3, Ln3/o;

    .line 15
    .line 16
    check-cast v1, Lk/W0;

    .line 17
    .line 18
    invoke-virtual {v1, v3}, Lk/W0;->m(Lh3/r;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, Lk/W0;->o:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, Le3/b;

    .line 24
    .line 25
    iget-object v3, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v3, Ln3/o;

    .line 28
    .line 29
    check-cast v1, Lk/W0;

    .line 30
    .line 31
    iget-object v1, v1, Lk/W0;->m:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, Ljava/util/HashSet;

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    iput-object v2, v0, Lk/W0;->o:Ljava/lang/Object;

    .line 39
    .line 40
    :cond_0
    iget-object v1, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, Landroidx/lifecycle/l;

    .line 43
    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    iget-object v3, v0, Lk/W0;->n:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v3, Ln3/p;

    .line 49
    .line 50
    invoke-virtual {v1, v3}, Landroidx/lifecycle/l;->b(Landroidx/lifecycle/p;)V

    .line 51
    .line 52
    .line 53
    iput-object v2, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 54
    .line 55
    :cond_1
    iget-object v1, v0, Lk/W0;->p:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v1, Lh3/f;

    .line 58
    .line 59
    sget-object v3, Ln3/i;->d:Ln3/h;

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {v1, v2}, Ln3/h;->a(Lh3/f;Ln3/q;)V

    .line 65
    .line 66
    .line 67
    iget-object v1, v0, Lk/W0;->k:Landroid/content/Context;

    .line 68
    .line 69
    check-cast v1, Landroid/app/Application;

    .line 70
    .line 71
    if-eqz v1, :cond_2

    .line 72
    .line 73
    iget-object v3, v0, Lk/W0;->n:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v3, Ln3/p;

    .line 76
    .line 77
    invoke-virtual {v1, v3}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 78
    .line 79
    .line 80
    iput-object v2, v0, Lk/W0;->k:Landroid/content/Context;

    .line 81
    .line 82
    :cond_2
    iput-object v2, v0, Lk/W0;->l:Ljava/lang/Object;

    .line 83
    .line 84
    iput-object v2, v0, Lk/W0;->n:Ljava/lang/Object;

    .line 85
    .line 86
    iput-object v2, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 87
    .line 88
    iput-object v2, p0, Ln3/q;->l:Lk/W0;

    .line 89
    .line 90
    :cond_3
    return-void
.end method

.method public final onDetachedFromActivityForConfigChanges()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ln3/q;->onDetachedFromActivity()V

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
    iput-object p1, p0, Ln3/q;->k:Ld3/a;

    .line 3
    .line 4
    return-void
.end method

.method public final onReattachedToActivityForConfigChanges(Le3/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ln3/q;->onAttachedToActivity(Le3/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
