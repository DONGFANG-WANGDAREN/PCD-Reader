.class public final Lk/y;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/widget/TextView;

.field public b:Lk/I0;

.field public c:Lk/I0;

.field public d:Lk/I0;

.field public e:Lk/I0;

.field public f:Lk/I0;

.field public g:Lk/I0;

.field public h:Lk/I0;

.field public final i:Lk/I;

.field public j:I

.field public k:I

.field public l:Landroid/graphics/Typeface;

.field public m:Z


# direct methods
.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lk/y;->j:I

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lk/y;->k:I

    .line 9
    .line 10
    iput-object p1, p0, Lk/y;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    new-instance v0, Lk/I;

    .line 13
    .line 14
    invoke-direct {v0, p1}, Lk/I;-><init>(Landroid/widget/TextView;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lk/y;->i:Lk/I;

    .line 18
    .line 19
    return-void
.end method

.method public static c(Landroid/content/Context;Lk/n;I)Lk/I0;
    .locals 1

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    iget-object v0, p1, Lk/n;->a:Lk/n0;

    .line 3
    .line 4
    invoke-virtual {v0, p0, p2}, Lk/n0;->f(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 5
    .line 6
    .line 7
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p1

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    new-instance p1, Lk/I0;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 p2, 0x1

    .line 17
    iput-boolean p2, p1, Lk/I0;->b:Z

    .line 18
    .line 19
    iput-object p0, p1, Lk/I0;->c:Ljava/lang/Object;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p0
.end method


# virtual methods
.method public final a(Landroid/graphics/drawable/Drawable;Lk/I0;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lk/y;->a:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p1, p2, v0}, Lk/n;->c(Landroid/graphics/drawable/Drawable;Lk/I0;[I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 6

    .line 1
    iget-object v0, p0, Lk/y;->b:Lk/I0;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, p0, Lk/y;->a:Landroid/widget/TextView;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lk/y;->c:Lk/I0;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lk/y;->d:Lk/I0;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lk/y;->e:Lk/I0;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    aget-object v4, v0, v2

    .line 26
    .line 27
    iget-object v5, p0, Lk/y;->b:Lk/I0;

    .line 28
    .line 29
    invoke-virtual {p0, v4, v5}, Lk/y;->a(Landroid/graphics/drawable/Drawable;Lk/I0;)V

    .line 30
    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    aget-object v4, v0, v4

    .line 34
    .line 35
    iget-object v5, p0, Lk/y;->c:Lk/I0;

    .line 36
    .line 37
    invoke-virtual {p0, v4, v5}, Lk/y;->a(Landroid/graphics/drawable/Drawable;Lk/I0;)V

    .line 38
    .line 39
    .line 40
    aget-object v4, v0, v1

    .line 41
    .line 42
    iget-object v5, p0, Lk/y;->d:Lk/I0;

    .line 43
    .line 44
    invoke-virtual {p0, v4, v5}, Lk/y;->a(Landroid/graphics/drawable/Drawable;Lk/I0;)V

    .line 45
    .line 46
    .line 47
    const/4 v4, 0x3

    .line 48
    aget-object v0, v0, v4

    .line 49
    .line 50
    iget-object v4, p0, Lk/y;->e:Lk/I0;

    .line 51
    .line 52
    invoke-virtual {p0, v0, v4}, Lk/y;->a(Landroid/graphics/drawable/Drawable;Lk/I0;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object v0, p0, Lk/y;->f:Lk/I0;

    .line 56
    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    iget-object v0, p0, Lk/y;->g:Lk/I0;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    return-void

    .line 65
    :cond_3
    :goto_0
    invoke-static {v3}, Lk/u;->a(Landroid/widget/TextView;)[Landroid/graphics/drawable/Drawable;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    aget-object v2, v0, v2

    .line 70
    .line 71
    iget-object v3, p0, Lk/y;->f:Lk/I0;

    .line 72
    .line 73
    invoke-virtual {p0, v2, v3}, Lk/y;->a(Landroid/graphics/drawable/Drawable;Lk/I0;)V

    .line 74
    .line 75
    .line 76
    aget-object v0, v0, v1

    .line 77
    .line 78
    iget-object v1, p0, Lk/y;->g:Lk/I0;

    .line 79
    .line 80
    invoke-virtual {p0, v0, v1}, Lk/y;->a(Landroid/graphics/drawable/Drawable;Lk/I0;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final d(Landroid/util/AttributeSet;I)V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    move/from16 v7, p2

    .line 6
    .line 7
    sget-object v0, Lf/a;->g:[I

    .line 8
    .line 9
    sget-object v8, Lf/a;->s:[I

    .line 10
    .line 11
    iget-object v9, v1, Lk/y;->i:Lk/I;

    .line 12
    .line 13
    iget-object v10, v1, Lk/y;->a:Landroid/widget/TextView;

    .line 14
    .line 15
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v11

    .line 19
    sget-object v2, Lk/n;->b:Landroid/graphics/PorterDuff$Mode;

    .line 20
    .line 21
    const-class v2, Lk/n;

    .line 22
    .line 23
    monitor-enter v2

    .line 24
    :try_start_0
    sget-object v3, Lk/n;->c:Lk/n;

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    invoke-static {}, Lk/n;->b()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    goto/16 :goto_26

    .line 34
    .line 35
    :cond_0
    :goto_0
    sget-object v12, Lk/n;->c:Lk/n;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    monitor-exit v2

    .line 38
    sget-object v4, Lf/a;->f:[I

    .line 39
    .line 40
    invoke-static {v11, v5, v4, v7}, LC1/i;->R(Landroid/content/Context;Landroid/util/AttributeSet;[II)LC1/i;

    .line 41
    .line 42
    .line 43
    move-result-object v13

    .line 44
    iget-object v2, v1, Lk/y;->a:Landroid/widget/TextView;

    .line 45
    .line 46
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    iget-object v6, v13, LC1/i;->m:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v6, Landroid/content/res/TypedArray;

    .line 53
    .line 54
    invoke-static/range {v2 .. v7}, LE/H;->c(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;I)V

    .line 55
    .line 56
    .line 57
    iget-object v2, v13, LC1/i;->m:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v2, Landroid/content/res/TypedArray;

    .line 60
    .line 61
    const/4 v14, 0x0

    .line 62
    const/4 v15, -0x1

    .line 63
    invoke-virtual {v2, v14, v15}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    const/4 v4, 0x3

    .line 68
    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_1

    .line 73
    .line 74
    invoke-virtual {v2, v4, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    invoke-static {v11, v12, v6}, Lk/y;->c(Landroid/content/Context;Lk/n;I)Lk/I0;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    iput-object v6, v1, Lk/y;->b:Lk/I0;

    .line 83
    .line 84
    :cond_1
    const/4 v6, 0x1

    .line 85
    invoke-virtual {v2, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 86
    .line 87
    .line 88
    move-result v16

    .line 89
    if-eqz v16, :cond_2

    .line 90
    .line 91
    invoke-virtual {v2, v6, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    invoke-static {v11, v12, v4}, Lk/y;->c(Landroid/content/Context;Lk/n;I)Lk/I0;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    iput-object v4, v1, Lk/y;->c:Lk/I0;

    .line 100
    .line 101
    :cond_2
    const/4 v4, 0x4

    .line 102
    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 103
    .line 104
    .line 105
    move-result v17

    .line 106
    if-eqz v17, :cond_3

    .line 107
    .line 108
    invoke-virtual {v2, v4, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    invoke-static {v11, v12, v6}, Lk/y;->c(Landroid/content/Context;Lk/n;I)Lk/I0;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    iput-object v6, v1, Lk/y;->d:Lk/I0;

    .line 117
    .line 118
    :cond_3
    const/4 v6, 0x2

    .line 119
    invoke-virtual {v2, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 120
    .line 121
    .line 122
    move-result v18

    .line 123
    if-eqz v18, :cond_4

    .line 124
    .line 125
    invoke-virtual {v2, v6, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    invoke-static {v11, v12, v4}, Lk/y;->c(Landroid/content/Context;Lk/n;I)Lk/I0;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    iput-object v4, v1, Lk/y;->e:Lk/I0;

    .line 134
    .line 135
    :cond_4
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 136
    .line 137
    const/4 v15, 0x5

    .line 138
    invoke-virtual {v2, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 139
    .line 140
    .line 141
    move-result v19

    .line 142
    if-eqz v19, :cond_5

    .line 143
    .line 144
    invoke-virtual {v2, v15, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    invoke-static {v11, v12, v6}, Lk/y;->c(Landroid/content/Context;Lk/n;I)Lk/I0;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    iput-object v6, v1, Lk/y;->f:Lk/I0;

    .line 153
    .line 154
    :cond_5
    const/4 v6, 0x6

    .line 155
    invoke-virtual {v2, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 156
    .line 157
    .line 158
    move-result v20

    .line 159
    if-eqz v20, :cond_6

    .line 160
    .line 161
    invoke-virtual {v2, v6, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    invoke-static {v11, v12, v2}, Lk/y;->c(Landroid/content/Context;Lk/n;I)Lk/I0;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    iput-object v2, v1, Lk/y;->g:Lk/I0;

    .line 170
    .line 171
    :cond_6
    invoke-virtual {v13}, LC1/i;->V()V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v10}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    instance-of v2, v2, Landroid/text/method/PasswordTransformationMethod;

    .line 179
    .line 180
    const/16 v6, 0xe

    .line 181
    .line 182
    const/16 v15, 0xf

    .line 183
    .line 184
    const/4 v13, -0x1

    .line 185
    if-eq v3, v13, :cond_a

    .line 186
    .line 187
    new-instance v13, LC1/i;

    .line 188
    .line 189
    invoke-virtual {v11, v3, v8}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    invoke-direct {v13, v11, v3}, LC1/i;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 194
    .line 195
    .line 196
    if-nez v2, :cond_7

    .line 197
    .line 198
    invoke-virtual {v3, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 199
    .line 200
    .line 201
    move-result v23

    .line 202
    if-eqz v23, :cond_7

    .line 203
    .line 204
    invoke-virtual {v3, v6, v14}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 205
    .line 206
    .line 207
    move-result v23

    .line 208
    const/16 v24, 0x1

    .line 209
    .line 210
    goto :goto_1

    .line 211
    :cond_7
    move/from16 v23, v14

    .line 212
    .line 213
    move/from16 v24, v23

    .line 214
    .line 215
    :goto_1
    invoke-virtual {v1, v11, v13}, Lk/y;->f(Landroid/content/Context;LC1/i;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v3, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 219
    .line 220
    .line 221
    move-result v25

    .line 222
    if-eqz v25, :cond_8

    .line 223
    .line 224
    invoke-virtual {v3, v15}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v25

    .line 228
    :goto_2
    const/16 v15, 0x1a

    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_8
    const/16 v25, 0x0

    .line 232
    .line 233
    goto :goto_2

    .line 234
    :goto_3
    if-lt v4, v15, :cond_9

    .line 235
    .line 236
    const/16 v15, 0xd

    .line 237
    .line 238
    invoke-virtual {v3, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 239
    .line 240
    .line 241
    move-result v22

    .line 242
    if-eqz v22, :cond_9

    .line 243
    .line 244
    invoke-virtual {v3, v15}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    goto :goto_4

    .line 249
    :cond_9
    const/4 v3, 0x0

    .line 250
    :goto_4
    invoke-virtual {v13}, LC1/i;->V()V

    .line 251
    .line 252
    .line 253
    goto :goto_5

    .line 254
    :cond_a
    move/from16 v23, v14

    .line 255
    .line 256
    move/from16 v24, v23

    .line 257
    .line 258
    const/4 v3, 0x0

    .line 259
    const/16 v25, 0x0

    .line 260
    .line 261
    :goto_5
    new-instance v13, LC1/i;

    .line 262
    .line 263
    invoke-virtual {v11, v5, v8, v7, v14}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 264
    .line 265
    .line 266
    move-result-object v8

    .line 267
    invoke-direct {v13, v11, v8}, LC1/i;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 268
    .line 269
    .line 270
    if-nez v2, :cond_b

    .line 271
    .line 272
    invoke-virtual {v8, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 273
    .line 274
    .line 275
    move-result v15

    .line 276
    if-eqz v15, :cond_b

    .line 277
    .line 278
    invoke-virtual {v8, v6, v14}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 279
    .line 280
    .line 281
    move-result v23

    .line 282
    const/16 v24, 0x1

    .line 283
    .line 284
    :cond_b
    move/from16 v6, v23

    .line 285
    .line 286
    const/16 v15, 0xf

    .line 287
    .line 288
    invoke-virtual {v8, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 289
    .line 290
    .line 291
    move-result v23

    .line 292
    if-eqz v23, :cond_c

    .line 293
    .line 294
    invoke-virtual {v8, v15}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v25

    .line 298
    :cond_c
    const/16 v15, 0x1a

    .line 299
    .line 300
    if-lt v4, v15, :cond_d

    .line 301
    .line 302
    const/16 v15, 0xd

    .line 303
    .line 304
    invoke-virtual {v8, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 305
    .line 306
    .line 307
    move-result v22

    .line 308
    if-eqz v22, :cond_d

    .line 309
    .line 310
    invoke-virtual {v8, v15}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    :cond_d
    const/16 v15, 0x1c

    .line 315
    .line 316
    if-lt v4, v15, :cond_e

    .line 317
    .line 318
    invoke-virtual {v8, v14}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 319
    .line 320
    .line 321
    move-result v4

    .line 322
    if-eqz v4, :cond_e

    .line 323
    .line 324
    const/4 v4, -0x1

    .line 325
    invoke-virtual {v8, v14, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 326
    .line 327
    .line 328
    move-result v8

    .line 329
    if-nez v8, :cond_e

    .line 330
    .line 331
    const/4 v4, 0x0

    .line 332
    invoke-virtual {v10, v14, v4}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 333
    .line 334
    .line 335
    :cond_e
    invoke-virtual {v1, v11, v13}, Lk/y;->f(Landroid/content/Context;LC1/i;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v13}, LC1/i;->V()V

    .line 339
    .line 340
    .line 341
    if-nez v2, :cond_f

    .line 342
    .line 343
    if-eqz v24, :cond_f

    .line 344
    .line 345
    iget-object v2, v1, Lk/y;->a:Landroid/widget/TextView;

    .line 346
    .line 347
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 348
    .line 349
    .line 350
    :cond_f
    iget-object v2, v1, Lk/y;->l:Landroid/graphics/Typeface;

    .line 351
    .line 352
    if-eqz v2, :cond_11

    .line 353
    .line 354
    iget v4, v1, Lk/y;->k:I

    .line 355
    .line 356
    const/4 v13, -0x1

    .line 357
    if-ne v4, v13, :cond_10

    .line 358
    .line 359
    iget v4, v1, Lk/y;->j:I

    .line 360
    .line 361
    invoke-virtual {v10, v2, v4}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 362
    .line 363
    .line 364
    goto :goto_6

    .line 365
    :cond_10
    invoke-virtual {v10, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 366
    .line 367
    .line 368
    :cond_11
    :goto_6
    if-eqz v3, :cond_12

    .line 369
    .line 370
    invoke-static {v10, v3}, Lk/w;->d(Landroid/widget/TextView;Ljava/lang/String;)Z

    .line 371
    .line 372
    .line 373
    :cond_12
    if-eqz v25, :cond_13

    .line 374
    .line 375
    invoke-static/range {v25 .. v25}, Lk/v;->a(Ljava/lang/String;)Landroid/os/LocaleList;

    .line 376
    .line 377
    .line 378
    move-result-object v2

    .line 379
    invoke-static {v10, v2}, Lk/v;->b(Landroid/widget/TextView;Landroid/os/LocaleList;)V

    .line 380
    .line 381
    .line 382
    :cond_13
    iget-object v8, v9, Lk/I;->j:Landroid/content/Context;

    .line 383
    .line 384
    invoke-virtual {v8, v5, v0, v7, v14}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 385
    .line 386
    .line 387
    move-result-object v6

    .line 388
    iget-object v2, v9, Lk/I;->i:Landroid/widget/TextView;

    .line 389
    .line 390
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 391
    .line 392
    .line 393
    move-result-object v3

    .line 394
    move-object v4, v0

    .line 395
    const/4 v0, 0x1

    .line 396
    const/4 v13, 0x4

    .line 397
    const/4 v15, 0x2

    .line 398
    invoke-static/range {v2 .. v7}, LE/H;->c(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;I)V

    .line 399
    .line 400
    .line 401
    const/4 v2, 0x5

    .line 402
    invoke-virtual {v6, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 403
    .line 404
    .line 405
    move-result v3

    .line 406
    if-eqz v3, :cond_14

    .line 407
    .line 408
    invoke-virtual {v6, v2, v14}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 409
    .line 410
    .line 411
    move-result v2

    .line 412
    iput v2, v9, Lk/I;->a:I

    .line 413
    .line 414
    :cond_14
    invoke-virtual {v6, v13}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 415
    .line 416
    .line 417
    move-result v2

    .line 418
    const/high16 v3, -0x40800000    # -1.0f

    .line 419
    .line 420
    if-eqz v2, :cond_15

    .line 421
    .line 422
    invoke-virtual {v6, v13, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 423
    .line 424
    .line 425
    move-result v2

    .line 426
    goto :goto_7

    .line 427
    :cond_15
    move v2, v3

    .line 428
    :goto_7
    invoke-virtual {v6, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 429
    .line 430
    .line 431
    move-result v7

    .line 432
    if-eqz v7, :cond_16

    .line 433
    .line 434
    invoke-virtual {v6, v15, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 435
    .line 436
    .line 437
    move-result v7

    .line 438
    goto :goto_8

    .line 439
    :cond_16
    move v7, v3

    .line 440
    :goto_8
    invoke-virtual {v6, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 441
    .line 442
    .line 443
    move-result v13

    .line 444
    if-eqz v13, :cond_17

    .line 445
    .line 446
    invoke-virtual {v6, v0, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 447
    .line 448
    .line 449
    move-result v13

    .line 450
    move/from16 p2, v3

    .line 451
    .line 452
    :goto_9
    const/4 v3, 0x3

    .line 453
    goto :goto_a

    .line 454
    :cond_17
    move/from16 p2, v3

    .line 455
    .line 456
    move/from16 v13, p2

    .line 457
    .line 458
    goto :goto_9

    .line 459
    :goto_a
    invoke-virtual {v6, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 460
    .line 461
    .line 462
    move-result v16

    .line 463
    if-eqz v16, :cond_1a

    .line 464
    .line 465
    invoke-virtual {v6, v3, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 466
    .line 467
    .line 468
    move-result v15

    .line 469
    if-lez v15, :cond_1a

    .line 470
    .line 471
    move/from16 v16, v3

    .line 472
    .line 473
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 474
    .line 475
    .line 476
    move-result-object v3

    .line 477
    invoke-virtual {v3, v15}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    .line 478
    .line 479
    .line 480
    move-result-object v3

    .line 481
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->length()I

    .line 482
    .line 483
    .line 484
    move-result v15

    .line 485
    new-array v14, v15, [I

    .line 486
    .line 487
    if-lez v15, :cond_19

    .line 488
    .line 489
    const/4 v0, 0x0

    .line 490
    :goto_b
    if-ge v0, v15, :cond_18

    .line 491
    .line 492
    const/4 v1, -0x1

    .line 493
    invoke-virtual {v3, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 494
    .line 495
    .line 496
    move-result v21

    .line 497
    aput v21, v14, v0

    .line 498
    .line 499
    add-int/lit8 v0, v0, 0x1

    .line 500
    .line 501
    move-object/from16 v1, p0

    .line 502
    .line 503
    goto :goto_b

    .line 504
    :cond_18
    invoke-static {v14}, Lk/I;->b([I)[I

    .line 505
    .line 506
    .line 507
    move-result-object v0

    .line 508
    iput-object v0, v9, Lk/I;->f:[I

    .line 509
    .line 510
    invoke-virtual {v9}, Lk/I;->h()Z

    .line 511
    .line 512
    .line 513
    :cond_19
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    .line 514
    .line 515
    .line 516
    goto :goto_c

    .line 517
    :cond_1a
    move/from16 v16, v3

    .line 518
    .line 519
    :goto_c
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->recycle()V

    .line 520
    .line 521
    .line 522
    iget v0, v9, Lk/I;->a:I

    .line 523
    .line 524
    const/high16 v1, 0x3f800000    # 1.0f

    .line 525
    .line 526
    const/4 v3, 0x1

    .line 527
    if-ne v0, v3, :cond_1f

    .line 528
    .line 529
    iget-boolean v0, v9, Lk/I;->g:Z

    .line 530
    .line 531
    if-nez v0, :cond_1e

    .line 532
    .line 533
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 538
    .line 539
    .line 540
    move-result-object v0

    .line 541
    cmpl-float v3, v7, p2

    .line 542
    .line 543
    if-nez v3, :cond_1b

    .line 544
    .line 545
    const/high16 v3, 0x41400000    # 12.0f

    .line 546
    .line 547
    const/4 v15, 0x2

    .line 548
    invoke-static {v15, v3, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 549
    .line 550
    .line 551
    move-result v7

    .line 552
    goto :goto_d

    .line 553
    :cond_1b
    const/4 v15, 0x2

    .line 554
    :goto_d
    cmpl-float v3, v13, p2

    .line 555
    .line 556
    if-nez v3, :cond_1c

    .line 557
    .line 558
    const/high16 v3, 0x42e00000    # 112.0f

    .line 559
    .line 560
    invoke-static {v15, v3, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 561
    .line 562
    .line 563
    move-result v13

    .line 564
    :cond_1c
    cmpl-float v0, v2, p2

    .line 565
    .line 566
    if-nez v0, :cond_1d

    .line 567
    .line 568
    move v2, v1

    .line 569
    :cond_1d
    invoke-virtual {v9, v7, v13, v2}, Lk/I;->i(FFF)V

    .line 570
    .line 571
    .line 572
    :cond_1e
    invoke-virtual {v9}, Lk/I;->g()Z

    .line 573
    .line 574
    .line 575
    :cond_1f
    sget-boolean v0, Lk/Z0;->a:Z

    .line 576
    .line 577
    if-eqz v0, :cond_21

    .line 578
    .line 579
    iget v0, v9, Lk/I;->a:I

    .line 580
    .line 581
    if-eqz v0, :cond_21

    .line 582
    .line 583
    iget-object v0, v9, Lk/I;->f:[I

    .line 584
    .line 585
    array-length v2, v0

    .line 586
    if-lez v2, :cond_21

    .line 587
    .line 588
    invoke-static {v10}, Lk/w;->a(Landroid/widget/TextView;)I

    .line 589
    .line 590
    .line 591
    move-result v2

    .line 592
    int-to-float v2, v2

    .line 593
    cmpl-float v2, v2, p2

    .line 594
    .line 595
    if-eqz v2, :cond_20

    .line 596
    .line 597
    iget v0, v9, Lk/I;->d:F

    .line 598
    .line 599
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 600
    .line 601
    .line 602
    move-result v0

    .line 603
    iget v2, v9, Lk/I;->e:F

    .line 604
    .line 605
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 606
    .line 607
    .line 608
    move-result v2

    .line 609
    iget v3, v9, Lk/I;->c:F

    .line 610
    .line 611
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 612
    .line 613
    .line 614
    move-result v3

    .line 615
    const/4 v6, 0x0

    .line 616
    invoke-static {v10, v0, v2, v3, v6}, Lk/w;->b(Landroid/widget/TextView;IIII)V

    .line 617
    .line 618
    .line 619
    goto :goto_e

    .line 620
    :cond_20
    const/4 v6, 0x0

    .line 621
    invoke-static {v10, v0, v6}, Lk/w;->c(Landroid/widget/TextView;[II)V

    .line 622
    .line 623
    .line 624
    :cond_21
    :goto_e
    invoke-virtual {v11, v5, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 625
    .line 626
    .line 627
    move-result-object v0

    .line 628
    const/16 v2, 0x8

    .line 629
    .line 630
    const/4 v13, -0x1

    .line 631
    invoke-virtual {v0, v2, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 632
    .line 633
    .line 634
    move-result v2

    .line 635
    if-eq v2, v13, :cond_22

    .line 636
    .line 637
    invoke-virtual {v12, v11, v2}, Lk/n;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 638
    .line 639
    .line 640
    move-result-object v2

    .line 641
    :goto_f
    const/16 v15, 0xd

    .line 642
    .line 643
    goto :goto_10

    .line 644
    :cond_22
    const/4 v2, 0x0

    .line 645
    goto :goto_f

    .line 646
    :goto_10
    invoke-virtual {v0, v15, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 647
    .line 648
    .line 649
    move-result v3

    .line 650
    if-eq v3, v13, :cond_23

    .line 651
    .line 652
    invoke-virtual {v12, v11, v3}, Lk/n;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 653
    .line 654
    .line 655
    move-result-object v3

    .line 656
    goto :goto_11

    .line 657
    :cond_23
    const/4 v3, 0x0

    .line 658
    :goto_11
    const/16 v4, 0x9

    .line 659
    .line 660
    invoke-virtual {v0, v4, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 661
    .line 662
    .line 663
    move-result v4

    .line 664
    if-eq v4, v13, :cond_24

    .line 665
    .line 666
    invoke-virtual {v12, v11, v4}, Lk/n;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 667
    .line 668
    .line 669
    move-result-object v4

    .line 670
    :goto_12
    const/4 v5, 0x6

    .line 671
    goto :goto_13

    .line 672
    :cond_24
    const/4 v4, 0x0

    .line 673
    goto :goto_12

    .line 674
    :goto_13
    invoke-virtual {v0, v5, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 675
    .line 676
    .line 677
    move-result v5

    .line 678
    if-eq v5, v13, :cond_25

    .line 679
    .line 680
    invoke-virtual {v12, v11, v5}, Lk/n;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 681
    .line 682
    .line 683
    move-result-object v5

    .line 684
    goto :goto_14

    .line 685
    :cond_25
    const/4 v5, 0x0

    .line 686
    :goto_14
    const/16 v6, 0xa

    .line 687
    .line 688
    invoke-virtual {v0, v6, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 689
    .line 690
    .line 691
    move-result v6

    .line 692
    if-eq v6, v13, :cond_26

    .line 693
    .line 694
    invoke-virtual {v12, v11, v6}, Lk/n;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 695
    .line 696
    .line 697
    move-result-object v6

    .line 698
    goto :goto_15

    .line 699
    :cond_26
    const/4 v6, 0x0

    .line 700
    :goto_15
    const/4 v7, 0x7

    .line 701
    invoke-virtual {v0, v7, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 702
    .line 703
    .line 704
    move-result v7

    .line 705
    if-eq v7, v13, :cond_27

    .line 706
    .line 707
    invoke-virtual {v12, v11, v7}, Lk/n;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 708
    .line 709
    .line 710
    move-result-object v7

    .line 711
    goto :goto_16

    .line 712
    :cond_27
    const/4 v7, 0x0

    .line 713
    :goto_16
    if-nez v6, :cond_32

    .line 714
    .line 715
    if-eqz v7, :cond_28

    .line 716
    .line 717
    goto :goto_1f

    .line 718
    :cond_28
    if-nez v2, :cond_29

    .line 719
    .line 720
    if-nez v3, :cond_29

    .line 721
    .line 722
    if-nez v4, :cond_29

    .line 723
    .line 724
    if-eqz v5, :cond_37

    .line 725
    .line 726
    :cond_29
    invoke-static {v10}, Lk/u;->a(Landroid/widget/TextView;)[Landroid/graphics/drawable/Drawable;

    .line 727
    .line 728
    .line 729
    move-result-object v6

    .line 730
    const/16 v17, 0x0

    .line 731
    .line 732
    aget-object v7, v6, v17

    .line 733
    .line 734
    if-nez v7, :cond_2f

    .line 735
    .line 736
    const/16 v19, 0x2

    .line 737
    .line 738
    aget-object v8, v6, v19

    .line 739
    .line 740
    if-eqz v8, :cond_2a

    .line 741
    .line 742
    goto :goto_1b

    .line 743
    :cond_2a
    invoke-virtual {v10}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 744
    .line 745
    .line 746
    move-result-object v6

    .line 747
    if-eqz v2, :cond_2b

    .line 748
    .line 749
    goto :goto_17

    .line 750
    :cond_2b
    aget-object v2, v6, v17

    .line 751
    .line 752
    :goto_17
    if-eqz v3, :cond_2c

    .line 753
    .line 754
    goto :goto_18

    .line 755
    :cond_2c
    const/16 v18, 0x1

    .line 756
    .line 757
    aget-object v3, v6, v18

    .line 758
    .line 759
    :goto_18
    if-eqz v4, :cond_2d

    .line 760
    .line 761
    goto :goto_19

    .line 762
    :cond_2d
    const/16 v19, 0x2

    .line 763
    .line 764
    aget-object v4, v6, v19

    .line 765
    .line 766
    :goto_19
    if-eqz v5, :cond_2e

    .line 767
    .line 768
    goto :goto_1a

    .line 769
    :cond_2e
    aget-object v5, v6, v16

    .line 770
    .line 771
    :goto_1a
    invoke-virtual {v10, v2, v3, v4, v5}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 772
    .line 773
    .line 774
    goto :goto_24

    .line 775
    :cond_2f
    :goto_1b
    if-eqz v3, :cond_30

    .line 776
    .line 777
    :goto_1c
    const/16 v19, 0x2

    .line 778
    .line 779
    goto :goto_1d

    .line 780
    :cond_30
    const/16 v18, 0x1

    .line 781
    .line 782
    aget-object v3, v6, v18

    .line 783
    .line 784
    goto :goto_1c

    .line 785
    :goto_1d
    aget-object v2, v6, v19

    .line 786
    .line 787
    if-eqz v5, :cond_31

    .line 788
    .line 789
    goto :goto_1e

    .line 790
    :cond_31
    aget-object v5, v6, v16

    .line 791
    .line 792
    :goto_1e
    invoke-static {v10, v7, v3, v2, v5}, Lk/u;->b(Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 793
    .line 794
    .line 795
    goto :goto_24

    .line 796
    :cond_32
    :goto_1f
    invoke-static {v10}, Lk/u;->a(Landroid/widget/TextView;)[Landroid/graphics/drawable/Drawable;

    .line 797
    .line 798
    .line 799
    move-result-object v2

    .line 800
    if-eqz v6, :cond_33

    .line 801
    .line 802
    goto :goto_20

    .line 803
    :cond_33
    const/16 v17, 0x0

    .line 804
    .line 805
    aget-object v6, v2, v17

    .line 806
    .line 807
    :goto_20
    if-eqz v3, :cond_34

    .line 808
    .line 809
    goto :goto_21

    .line 810
    :cond_34
    const/16 v18, 0x1

    .line 811
    .line 812
    aget-object v3, v2, v18

    .line 813
    .line 814
    :goto_21
    if-eqz v7, :cond_35

    .line 815
    .line 816
    goto :goto_22

    .line 817
    :cond_35
    const/16 v19, 0x2

    .line 818
    .line 819
    aget-object v7, v2, v19

    .line 820
    .line 821
    :goto_22
    if-eqz v5, :cond_36

    .line 822
    .line 823
    goto :goto_23

    .line 824
    :cond_36
    aget-object v5, v2, v16

    .line 825
    .line 826
    :goto_23
    invoke-static {v10, v6, v3, v7, v5}, Lk/u;->b(Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 827
    .line 828
    .line 829
    :cond_37
    :goto_24
    const/16 v2, 0xb

    .line 830
    .line 831
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 832
    .line 833
    .line 834
    move-result v3

    .line 835
    if-eqz v3, :cond_39

    .line 836
    .line 837
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 838
    .line 839
    .line 840
    move-result v3

    .line 841
    if-eqz v3, :cond_38

    .line 842
    .line 843
    const/4 v6, 0x0

    .line 844
    invoke-virtual {v0, v2, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 845
    .line 846
    .line 847
    move-result v3

    .line 848
    if-eqz v3, :cond_38

    .line 849
    .line 850
    invoke-static {v11, v3}, Ld4/a;->r(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 851
    .line 852
    .line 853
    move-result-object v3

    .line 854
    if-eqz v3, :cond_38

    .line 855
    .line 856
    goto :goto_25

    .line 857
    :cond_38
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 858
    .line 859
    .line 860
    move-result-object v3

    .line 861
    :goto_25
    invoke-virtual {v10, v3}, Landroid/widget/TextView;->setCompoundDrawableTintList(Landroid/content/res/ColorStateList;)V

    .line 862
    .line 863
    .line 864
    :cond_39
    const/16 v2, 0xc

    .line 865
    .line 866
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 867
    .line 868
    .line 869
    move-result v3

    .line 870
    const/4 v13, -0x1

    .line 871
    if-eqz v3, :cond_3a

    .line 872
    .line 873
    invoke-virtual {v0, v2, v13}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 874
    .line 875
    .line 876
    move-result v2

    .line 877
    const/4 v3, 0x0

    .line 878
    invoke-static {v2, v3}, Lk/N;->c(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 879
    .line 880
    .line 881
    move-result-object v2

    .line 882
    invoke-virtual {v10, v2}, Landroid/widget/TextView;->setCompoundDrawableTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 883
    .line 884
    .line 885
    :cond_3a
    const/16 v15, 0xf

    .line 886
    .line 887
    invoke-virtual {v0, v15, v13}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 888
    .line 889
    .line 890
    move-result v2

    .line 891
    const/16 v3, 0x12

    .line 892
    .line 893
    invoke-virtual {v0, v3, v13}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 894
    .line 895
    .line 896
    move-result v3

    .line 897
    const/16 v4, 0x13

    .line 898
    .line 899
    invoke-virtual {v0, v4, v13}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 900
    .line 901
    .line 902
    move-result v4

    .line 903
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 904
    .line 905
    .line 906
    if-eq v2, v13, :cond_3b

    .line 907
    .line 908
    invoke-static {v10, v2}, Lk2/a;->H(Landroid/widget/TextView;I)V

    .line 909
    .line 910
    .line 911
    :cond_3b
    if-eq v3, v13, :cond_3c

    .line 912
    .line 913
    invoke-static {v10, v3}, Lk2/a;->I(Landroid/widget/TextView;I)V

    .line 914
    .line 915
    .line 916
    :cond_3c
    if-eq v4, v13, :cond_3e

    .line 917
    .line 918
    if-ltz v4, :cond_3d

    .line 919
    .line 920
    invoke-virtual {v10}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 921
    .line 922
    .line 923
    move-result-object v0

    .line 924
    const/4 v3, 0x0

    .line 925
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->getFontMetricsInt(Landroid/graphics/Paint$FontMetricsInt;)I

    .line 926
    .line 927
    .line 928
    move-result v0

    .line 929
    if-eq v4, v0, :cond_3e

    .line 930
    .line 931
    sub-int/2addr v4, v0

    .line 932
    int-to-float v0, v4

    .line 933
    invoke-virtual {v10, v0, v1}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 934
    .line 935
    .line 936
    return-void

    .line 937
    :cond_3d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 938
    .line 939
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 940
    .line 941
    .line 942
    throw v0

    .line 943
    :cond_3e
    return-void

    .line 944
    :goto_26
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 945
    throw v0
.end method

.method public final e(Landroid/content/Context;I)V
    .locals 5

    .line 1
    new-instance v0, LC1/i;

    .line 2
    .line 3
    sget-object v1, Lf/a;->s:[I

    .line 4
    .line 5
    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-direct {v0, p1, p2}, LC1/i;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 10
    .line 11
    .line 12
    const/16 v1, 0xe

    .line 13
    .line 14
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-object v3, p0, Lk/y;->a:Landroid/widget/TextView;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2, v1, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 28
    .line 29
    .line 30
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 31
    .line 32
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    const/4 v2, -0x1

    .line 39
    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_1

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-virtual {v3, v4, v2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 47
    .line 48
    .line 49
    :cond_1
    invoke-virtual {p0, p1, v0}, Lk/y;->f(Landroid/content/Context;LC1/i;)V

    .line 50
    .line 51
    .line 52
    const/16 p1, 0x1a

    .line 53
    .line 54
    if-lt v1, p1, :cond_2

    .line 55
    .line 56
    const/16 p1, 0xd

    .line 57
    .line 58
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    invoke-static {v3, p1}, Lk/w;->d(Landroid/widget/TextView;Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    :cond_2
    invoke-virtual {v0}, LC1/i;->V()V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lk/y;->l:Landroid/graphics/Typeface;

    .line 77
    .line 78
    if-eqz p1, :cond_3

    .line 79
    .line 80
    iget p2, p0, Lk/y;->j:I

    .line 81
    .line 82
    invoke-virtual {v3, p1, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 83
    .line 84
    .line 85
    :cond_3
    return-void
.end method

.method public final f(Landroid/content/Context;LC1/i;)V
    .locals 11

    .line 1
    iget v0, p0, Lk/y;->j:I

    .line 2
    .line 3
    iget-object v1, p2, LC1/i;->m:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Landroid/content/res/TypedArray;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-virtual {v1, v2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput v0, p0, Lk/y;->j:I

    .line 13
    .line 14
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/4 v3, -0x1

    .line 17
    const/16 v4, 0x1c

    .line 18
    .line 19
    if-lt v0, v4, :cond_0

    .line 20
    .line 21
    const/16 v5, 0xb

    .line 22
    .line 23
    invoke-virtual {v1, v5, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    iput v5, p0, Lk/y;->k:I

    .line 28
    .line 29
    if-eq v5, v3, :cond_0

    .line 30
    .line 31
    iget v5, p0, Lk/y;->j:I

    .line 32
    .line 33
    and-int/2addr v5, v2

    .line 34
    iput v5, p0, Lk/y;->j:I

    .line 35
    .line 36
    :cond_0
    const/16 v5, 0xa

    .line 37
    .line 38
    invoke-virtual {v1, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    const/16 v7, 0xc

    .line 43
    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x1

    .line 46
    if-nez v6, :cond_5

    .line 47
    .line 48
    invoke-virtual {v1, v7}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-eqz v6, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-virtual {v1, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_e

    .line 60
    .line 61
    iput-boolean v8, p0, Lk/y;->m:Z

    .line 62
    .line 63
    invoke-virtual {v1, v9, v9}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eq p1, v9, :cond_4

    .line 68
    .line 69
    if-eq p1, v2, :cond_3

    .line 70
    .line 71
    const/4 p2, 0x3

    .line 72
    if-eq p1, p2, :cond_2

    .line 73
    .line 74
    goto/16 :goto_4

    .line 75
    .line 76
    :cond_2
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    .line 77
    .line 78
    iput-object p1, p0, Lk/y;->l:Landroid/graphics/Typeface;

    .line 79
    .line 80
    return-void

    .line 81
    :cond_3
    sget-object p1, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    .line 82
    .line 83
    iput-object p1, p0, Lk/y;->l:Landroid/graphics/Typeface;

    .line 84
    .line 85
    return-void

    .line 86
    :cond_4
    sget-object p1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 87
    .line 88
    iput-object p1, p0, Lk/y;->l:Landroid/graphics/Typeface;

    .line 89
    .line 90
    return-void

    .line 91
    :cond_5
    :goto_0
    const/4 v6, 0x0

    .line 92
    iput-object v6, p0, Lk/y;->l:Landroid/graphics/Typeface;

    .line 93
    .line 94
    invoke-virtual {v1, v7}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-eqz v6, :cond_6

    .line 99
    .line 100
    move v5, v7

    .line 101
    :cond_6
    iget v6, p0, Lk/y;->k:I

    .line 102
    .line 103
    iget v7, p0, Lk/y;->j:I

    .line 104
    .line 105
    invoke-virtual {p1}, Landroid/content/Context;->isRestricted()Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-nez p1, :cond_b

    .line 110
    .line 111
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 112
    .line 113
    iget-object v10, p0, Lk/y;->a:Landroid/widget/TextView;

    .line 114
    .line 115
    invoke-direct {p1, v10}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    new-instance v10, LT0/g;

    .line 119
    .line 120
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 121
    .line 122
    .line 123
    iput-object p0, v10, LT0/g;->d:Ljava/lang/Object;

    .line 124
    .line 125
    iput v6, v10, LT0/g;->a:I

    .line 126
    .line 127
    iput v7, v10, LT0/g;->b:I

    .line 128
    .line 129
    iput-object p1, v10, LT0/g;->c:Ljava/lang/Object;

    .line 130
    .line 131
    :try_start_0
    iget p1, p0, Lk/y;->j:I

    .line 132
    .line 133
    invoke-virtual {p2, v5, p1, v10}, LC1/i;->I(IILT0/g;)Landroid/graphics/Typeface;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    if-eqz p1, :cond_9

    .line 138
    .line 139
    if-lt v0, v4, :cond_8

    .line 140
    .line 141
    iget p2, p0, Lk/y;->k:I

    .line 142
    .line 143
    if-eq p2, v3, :cond_8

    .line 144
    .line 145
    invoke-static {p1, v8}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iget p2, p0, Lk/y;->k:I

    .line 150
    .line 151
    iget v0, p0, Lk/y;->j:I

    .line 152
    .line 153
    and-int/2addr v0, v2

    .line 154
    if-eqz v0, :cond_7

    .line 155
    .line 156
    move v0, v9

    .line 157
    goto :goto_1

    .line 158
    :cond_7
    move v0, v8

    .line 159
    :goto_1
    invoke-static {p1, p2, v0}, Lk/x;->a(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    iput-object p1, p0, Lk/y;->l:Landroid/graphics/Typeface;

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_8
    iput-object p1, p0, Lk/y;->l:Landroid/graphics/Typeface;

    .line 167
    .line 168
    :cond_9
    :goto_2
    iget-object p1, p0, Lk/y;->l:Landroid/graphics/Typeface;

    .line 169
    .line 170
    if-nez p1, :cond_a

    .line 171
    .line 172
    move p1, v9

    .line 173
    goto :goto_3

    .line 174
    :cond_a
    move p1, v8

    .line 175
    :goto_3
    iput-boolean p1, p0, Lk/y;->m:Z
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 176
    .line 177
    :catch_0
    :cond_b
    iget-object p1, p0, Lk/y;->l:Landroid/graphics/Typeface;

    .line 178
    .line 179
    if-nez p1, :cond_e

    .line 180
    .line 181
    invoke-virtual {v1, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    if-eqz p1, :cond_e

    .line 186
    .line 187
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 188
    .line 189
    if-lt p2, v4, :cond_d

    .line 190
    .line 191
    iget p2, p0, Lk/y;->k:I

    .line 192
    .line 193
    if-eq p2, v3, :cond_d

    .line 194
    .line 195
    invoke-static {p1, v8}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    iget p2, p0, Lk/y;->k:I

    .line 200
    .line 201
    iget v0, p0, Lk/y;->j:I

    .line 202
    .line 203
    and-int/2addr v0, v2

    .line 204
    if-eqz v0, :cond_c

    .line 205
    .line 206
    move v8, v9

    .line 207
    :cond_c
    invoke-static {p1, p2, v8}, Lk/x;->a(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    iput-object p1, p0, Lk/y;->l:Landroid/graphics/Typeface;

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_d
    iget p2, p0, Lk/y;->j:I

    .line 215
    .line 216
    invoke-static {p1, p2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    iput-object p1, p0, Lk/y;->l:Landroid/graphics/Typeface;

    .line 221
    .line 222
    :cond_e
    :goto_4
    return-void
.end method
