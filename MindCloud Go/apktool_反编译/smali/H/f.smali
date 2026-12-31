.class public final LH/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LH/f;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Le2/e;Landroid/os/Parcel;I)V
    .locals 4

    .line 1
    const/16 v0, 0x4f45

    .line 2
    .line 3
    invoke-static {p1, v0}, Lk2/a;->d0(Landroid/os/Parcel;I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Le2/e;->k:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x4

    .line 11
    invoke-static {p1, v2, v3}, Lk2/a;->g0(Landroid/os/Parcel;II)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 15
    .line 16
    .line 17
    iget v1, p0, Le2/e;->l:I

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    invoke-static {p1, v2, v3}, Lk2/a;->g0(Landroid/os/Parcel;II)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    iget v1, p0, Le2/e;->m:I

    .line 27
    .line 28
    const/4 v2, 0x3

    .line 29
    invoke-static {p1, v2, v3}, Lk2/a;->g0(Landroid/os/Parcel;II)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Le2/e;->n:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {p1, v3, v1}, Lk2/a;->a0(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x5

    .line 41
    iget-object v2, p0, Le2/e;->o:Landroid/os/IBinder;

    .line 42
    .line 43
    invoke-static {p1, v1, v2}, Lk2/a;->X(Landroid/os/Parcel;ILandroid/os/IBinder;)V

    .line 44
    .line 45
    .line 46
    const/4 v1, 0x6

    .line 47
    iget-object v2, p0, Le2/e;->p:[Lcom/google/android/gms/common/api/Scope;

    .line 48
    .line 49
    invoke-static {p1, v1, v2, p2}, Lk2/a;->b0(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Le2/e;->q:Landroid/os/Bundle;

    .line 53
    .line 54
    if-nez v1, :cond_0

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const/4 v2, 0x7

    .line 58
    invoke-static {p1, v2}, Lk2/a;->d0(Landroid/os/Parcel;I)I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeBundle(Landroid/os/Bundle;)V

    .line 63
    .line 64
    .line 65
    invoke-static {p1, v2}, Lk2/a;->f0(Landroid/os/Parcel;I)V

    .line 66
    .line 67
    .line 68
    :goto_0
    const/16 v1, 0x8

    .line 69
    .line 70
    iget-object v2, p0, Le2/e;->r:Landroid/accounts/Account;

    .line 71
    .line 72
    invoke-static {p1, v1, v2, p2}, Lk2/a;->Z(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 73
    .line 74
    .line 75
    const/16 v1, 0xa

    .line 76
    .line 77
    iget-object v2, p0, Le2/e;->s:[Lb2/c;

    .line 78
    .line 79
    invoke-static {p1, v1, v2, p2}, Lk2/a;->b0(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 80
    .line 81
    .line 82
    const/16 v1, 0xb

    .line 83
    .line 84
    iget-object v2, p0, Le2/e;->t:[Lb2/c;

    .line 85
    .line 86
    invoke-static {p1, v1, v2, p2}, Lk2/a;->b0(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 87
    .line 88
    .line 89
    iget-boolean p2, p0, Le2/e;->u:Z

    .line 90
    .line 91
    const/16 v1, 0xc

    .line 92
    .line 93
    invoke-static {p1, v1, v3}, Lk2/a;->g0(Landroid/os/Parcel;II)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 97
    .line 98
    .line 99
    iget p2, p0, Le2/e;->v:I

    .line 100
    .line 101
    const/16 v1, 0xd

    .line 102
    .line 103
    invoke-static {p1, v1, v3}, Lk2/a;->g0(Landroid/os/Parcel;II)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 107
    .line 108
    .line 109
    iget-boolean p2, p0, Le2/e;->w:Z

    .line 110
    .line 111
    const/16 v1, 0xe

    .line 112
    .line 113
    invoke-static {p1, v1, v3}, Lk2/a;->g0(Landroid/os/Parcel;II)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 117
    .line 118
    .line 119
    const/16 p2, 0xf

    .line 120
    .line 121
    iget-object p0, p0, Le2/e;->x:Ljava/lang/String;

    .line 122
    .line 123
    invoke-static {p1, p2, p0}, Lk2/a;->a0(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-static {p1, v0}, Lk2/a;->f0(Landroid/os/Parcel;I)V

    .line 127
    .line 128
    .line 129
    return-void
.end method


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 41

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, LH/f;->a:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x0

    .line 15
    move v5, v3

    .line 16
    move v6, v5

    .line 17
    move v7, v6

    .line 18
    move v8, v7

    .line 19
    move v9, v8

    .line 20
    move v10, v9

    .line 21
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-ge v3, v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    int-to-char v4, v3

    .line 32
    packed-switch v4, :pswitch_data_1

    .line 33
    .line 34
    .line 35
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :pswitch_0
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 40
    .line 41
    .line 42
    move-result v10

    .line 43
    goto :goto_0

    .line 44
    :pswitch_1
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 45
    .line 46
    .line 47
    move-result v9

    .line 48
    goto :goto_0

    .line 49
    :pswitch_2
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    goto :goto_0

    .line 54
    :pswitch_3
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    goto :goto_0

    .line 59
    :pswitch_4
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    goto :goto_0

    .line 64
    :pswitch_5
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 70
    .line 71
    .line 72
    new-instance v4, Lq2/f;

    .line 73
    .line 74
    invoke-direct/range {v4 .. v10}, Lq2/f;-><init>(ZZZZZZ)V

    .line 75
    .line 76
    .line 77
    return-object v4

    .line 78
    :pswitch_6
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    const/4 v3, 0x0

    .line 83
    move-object v4, v3

    .line 84
    :goto_1
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-ge v5, v2, :cond_3

    .line 89
    .line 90
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    int-to-char v6, v5

    .line 95
    const/4 v7, 0x1

    .line 96
    if-eq v6, v7, :cond_2

    .line 97
    .line 98
    const/4 v7, 0x2

    .line 99
    if-eq v6, v7, :cond_1

    .line 100
    .line 101
    invoke-static {v1, v5}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_1
    sget-object v4, Lq2/f;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 106
    .line 107
    invoke-static {v1, v5, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Lq2/f;

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    sget-object v3, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 115
    .line 116
    invoke-static {v1, v5, v3}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    check-cast v3, Lcom/google/android/gms/common/api/Status;

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_3
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 124
    .line 125
    .line 126
    new-instance v1, Lq2/e;

    .line 127
    .line 128
    invoke-direct {v1, v3, v4}, Lq2/e;-><init>(Lcom/google/android/gms/common/api/Status;Lq2/f;)V

    .line 129
    .line 130
    .line 131
    return-object v1

    .line 132
    :pswitch_7
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    const/4 v3, 0x0

    .line 137
    const/4 v4, 0x0

    .line 138
    move-object v5, v4

    .line 139
    move v4, v3

    .line 140
    :goto_2
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 141
    .line 142
    .line 143
    move-result v6

    .line 144
    if-ge v6, v2, :cond_7

    .line 145
    .line 146
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 147
    .line 148
    .line 149
    move-result v6

    .line 150
    int-to-char v7, v6

    .line 151
    const/4 v8, 0x1

    .line 152
    if-eq v7, v8, :cond_6

    .line 153
    .line 154
    const/4 v8, 0x2

    .line 155
    if-eq v7, v8, :cond_5

    .line 156
    .line 157
    const/4 v8, 0x3

    .line 158
    if-eq v7, v8, :cond_4

    .line 159
    .line 160
    invoke-static {v1, v6}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_4
    invoke-static {v1, v6}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    goto :goto_2

    .line 169
    :cond_5
    invoke-static {v1, v6}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    goto :goto_2

    .line 174
    :cond_6
    sget-object v5, Lcom/google/android/gms/location/LocationRequest;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 175
    .line 176
    invoke-static {v1, v6, v5}, Ld4/a;->h(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    goto :goto_2

    .line 181
    :cond_7
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 182
    .line 183
    .line 184
    new-instance v1, Lq2/c;

    .line 185
    .line 186
    invoke-direct {v1, v5, v3, v4}, Lq2/c;-><init>(Ljava/util/ArrayList;ZZ)V

    .line 187
    .line 188
    .line 189
    return-object v1

    .line 190
    :pswitch_8
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    sget-object v3, Lcom/google/android/gms/location/LocationResult;->l:Ljava/util/List;

    .line 195
    .line 196
    :goto_3
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 197
    .line 198
    .line 199
    move-result v4

    .line 200
    if-ge v4, v2, :cond_9

    .line 201
    .line 202
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    int-to-char v5, v4

    .line 207
    const/4 v6, 0x1

    .line 208
    if-eq v5, v6, :cond_8

    .line 209
    .line 210
    invoke-static {v1, v4}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 211
    .line 212
    .line 213
    goto :goto_3

    .line 214
    :cond_8
    sget-object v3, Landroid/location/Location;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 215
    .line 216
    invoke-static {v1, v4, v3}, Ld4/a;->h(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    goto :goto_3

    .line 221
    :cond_9
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 222
    .line 223
    .line 224
    new-instance v1, Lcom/google/android/gms/location/LocationResult;

    .line 225
    .line 226
    invoke-direct {v1, v3}, Lcom/google/android/gms/location/LocationResult;-><init>(Ljava/util/List;)V

    .line 227
    .line 228
    .line 229
    return-object v1

    .line 230
    :pswitch_9
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 231
    .line 232
    .line 233
    move-result v2

    .line 234
    new-instance v3, Landroid/os/WorkSource;

    .line 235
    .line 236
    invoke-direct {v3}, Landroid/os/WorkSource;-><init>()V

    .line 237
    .line 238
    .line 239
    const/4 v4, 0x0

    .line 240
    const/4 v5, 0x0

    .line 241
    const-wide/16 v6, -0x1

    .line 242
    .line 243
    const/4 v8, 0x0

    .line 244
    const v9, 0x7fffffff

    .line 245
    .line 246
    .line 247
    const-wide v10, 0x7fffffffffffffffL

    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    const-wide/16 v12, 0x0

    .line 253
    .line 254
    const-wide/32 v14, 0x927c0

    .line 255
    .line 256
    .line 257
    const-wide/32 v16, 0x36ee80

    .line 258
    .line 259
    .line 260
    const/16 v18, 0x66

    .line 261
    .line 262
    move-object/from16 v39, v3

    .line 263
    .line 264
    move-object/from16 v40, v4

    .line 265
    .line 266
    move/from16 v33, v5

    .line 267
    .line 268
    move/from16 v36, v33

    .line 269
    .line 270
    move/from16 v37, v36

    .line 271
    .line 272
    move/from16 v38, v37

    .line 273
    .line 274
    move-wide/from16 v34, v6

    .line 275
    .line 276
    move/from16 v32, v8

    .line 277
    .line 278
    move/from16 v31, v9

    .line 279
    .line 280
    move-wide/from16 v27, v10

    .line 281
    .line 282
    move-wide/from16 v29, v27

    .line 283
    .line 284
    move-wide/from16 v25, v12

    .line 285
    .line 286
    move-wide/from16 v23, v14

    .line 287
    .line 288
    move-wide/from16 v21, v16

    .line 289
    .line 290
    move/from16 v20, v18

    .line 291
    .line 292
    :goto_4
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 293
    .line 294
    .line 295
    move-result v3

    .line 296
    if-ge v3, v2, :cond_a

    .line 297
    .line 298
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    int-to-char v4, v3

    .line 303
    packed-switch v4, :pswitch_data_2

    .line 304
    .line 305
    .line 306
    :pswitch_a
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 307
    .line 308
    .line 309
    goto :goto_4

    .line 310
    :pswitch_b
    sget-object v4, Lo2/i;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 311
    .line 312
    invoke-static {v1, v3, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 313
    .line 314
    .line 315
    move-result-object v3

    .line 316
    check-cast v3, Lo2/i;

    .line 317
    .line 318
    move-object/from16 v40, v3

    .line 319
    .line 320
    goto :goto_4

    .line 321
    :pswitch_c
    sget-object v4, Landroid/os/WorkSource;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 322
    .line 323
    invoke-static {v1, v3, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    check-cast v3, Landroid/os/WorkSource;

    .line 328
    .line 329
    move-object/from16 v39, v3

    .line 330
    .line 331
    goto :goto_4

    .line 332
    :pswitch_d
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 333
    .line 334
    .line 335
    move-result v3

    .line 336
    move/from16 v38, v3

    .line 337
    .line 338
    goto :goto_4

    .line 339
    :pswitch_e
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 340
    .line 341
    .line 342
    move-result v3

    .line 343
    move/from16 v37, v3

    .line 344
    .line 345
    goto :goto_4

    .line 346
    :pswitch_f
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 347
    .line 348
    .line 349
    move-result v3

    .line 350
    move/from16 v36, v3

    .line 351
    .line 352
    goto :goto_4

    .line 353
    :pswitch_10
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 354
    .line 355
    .line 356
    move-result-wide v3

    .line 357
    move-wide/from16 v34, v3

    .line 358
    .line 359
    goto :goto_4

    .line 360
    :pswitch_11
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 361
    .line 362
    .line 363
    move-result-wide v3

    .line 364
    move-wide/from16 v29, v3

    .line 365
    .line 366
    goto :goto_4

    .line 367
    :pswitch_12
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    move/from16 v33, v3

    .line 372
    .line 373
    goto :goto_4

    .line 374
    :pswitch_13
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 375
    .line 376
    .line 377
    move-result-wide v3

    .line 378
    move-wide/from16 v25, v3

    .line 379
    .line 380
    goto :goto_4

    .line 381
    :pswitch_14
    const/4 v4, 0x4

    .line 382
    invoke-static {v1, v3, v4}, Ld4/a;->Y(Landroid/os/Parcel;II)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 386
    .line 387
    .line 388
    move-result v3

    .line 389
    move/from16 v32, v3

    .line 390
    .line 391
    goto :goto_4

    .line 392
    :pswitch_15
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 393
    .line 394
    .line 395
    move-result v3

    .line 396
    move/from16 v31, v3

    .line 397
    .line 398
    goto :goto_4

    .line 399
    :pswitch_16
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 400
    .line 401
    .line 402
    move-result-wide v3

    .line 403
    move-wide/from16 v27, v3

    .line 404
    .line 405
    goto :goto_4

    .line 406
    :pswitch_17
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 407
    .line 408
    .line 409
    move-result-wide v3

    .line 410
    move-wide/from16 v23, v3

    .line 411
    .line 412
    goto :goto_4

    .line 413
    :pswitch_18
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 414
    .line 415
    .line 416
    move-result-wide v3

    .line 417
    move-wide/from16 v21, v3

    .line 418
    .line 419
    goto :goto_4

    .line 420
    :pswitch_19
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 421
    .line 422
    .line 423
    move-result v3

    .line 424
    move/from16 v20, v3

    .line 425
    .line 426
    goto/16 :goto_4

    .line 427
    .line 428
    :cond_a
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 429
    .line 430
    .line 431
    new-instance v19, Lcom/google/android/gms/location/LocationRequest;

    .line 432
    .line 433
    invoke-direct/range {v19 .. v40}, Lcom/google/android/gms/location/LocationRequest;-><init>(IJJJJJIFZJIIZLandroid/os/WorkSource;Lo2/i;)V

    .line 434
    .line 435
    .line 436
    return-object v19

    .line 437
    :pswitch_1a
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 438
    .line 439
    .line 440
    move-result v2

    .line 441
    const/4 v3, 0x0

    .line 442
    const-wide/16 v4, 0x0

    .line 443
    .line 444
    const/4 v6, 0x1

    .line 445
    const/16 v7, 0x3e8

    .line 446
    .line 447
    move-object v14, v3

    .line 448
    move-wide v12, v4

    .line 449
    move v10, v6

    .line 450
    move v11, v10

    .line 451
    move v9, v7

    .line 452
    :goto_5
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 453
    .line 454
    .line 455
    move-result v3

    .line 456
    if-ge v3, v2, :cond_b

    .line 457
    .line 458
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 459
    .line 460
    .line 461
    move-result v3

    .line 462
    int-to-char v4, v3

    .line 463
    packed-switch v4, :pswitch_data_3

    .line 464
    .line 465
    .line 466
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 467
    .line 468
    .line 469
    goto :goto_5

    .line 470
    :pswitch_1b
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 471
    .line 472
    .line 473
    goto :goto_5

    .line 474
    :pswitch_1c
    sget-object v4, Lq2/h;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 475
    .line 476
    invoke-static {v1, v3, v4}, Ld4/a;->g(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v3

    .line 480
    check-cast v3, [Lq2/h;

    .line 481
    .line 482
    move-object v14, v3

    .line 483
    goto :goto_5

    .line 484
    :pswitch_1d
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 485
    .line 486
    .line 487
    move-result v3

    .line 488
    move v9, v3

    .line 489
    goto :goto_5

    .line 490
    :pswitch_1e
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 491
    .line 492
    .line 493
    move-result-wide v3

    .line 494
    move-wide v12, v3

    .line 495
    goto :goto_5

    .line 496
    :pswitch_1f
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 497
    .line 498
    .line 499
    move-result v3

    .line 500
    move v11, v3

    .line 501
    goto :goto_5

    .line 502
    :pswitch_20
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 503
    .line 504
    .line 505
    move-result v3

    .line 506
    move v10, v3

    .line 507
    goto :goto_5

    .line 508
    :cond_b
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 509
    .line 510
    .line 511
    new-instance v8, Lcom/google/android/gms/location/LocationAvailability;

    .line 512
    .line 513
    invoke-direct/range {v8 .. v14}, Lcom/google/android/gms/location/LocationAvailability;-><init>(IIIJ[Lq2/h;)V

    .line 514
    .line 515
    .line 516
    return-object v8

    .line 517
    :pswitch_21
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 518
    .line 519
    .line 520
    move-result v2

    .line 521
    const/4 v3, 0x0

    .line 522
    const/4 v4, 0x0

    .line 523
    const-wide v5, 0x7fffffffffffffffL

    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    move-object v12, v3

    .line 529
    move v10, v4

    .line 530
    move v11, v10

    .line 531
    move-wide v8, v5

    .line 532
    :goto_6
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 533
    .line 534
    .line 535
    move-result v3

    .line 536
    if-ge v3, v2, :cond_10

    .line 537
    .line 538
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 539
    .line 540
    .line 541
    move-result v3

    .line 542
    int-to-char v4, v3

    .line 543
    const/4 v5, 0x1

    .line 544
    if-eq v4, v5, :cond_f

    .line 545
    .line 546
    const/4 v5, 0x2

    .line 547
    if-eq v4, v5, :cond_e

    .line 548
    .line 549
    const/4 v5, 0x3

    .line 550
    if-eq v4, v5, :cond_d

    .line 551
    .line 552
    const/4 v5, 0x5

    .line 553
    if-eq v4, v5, :cond_c

    .line 554
    .line 555
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 556
    .line 557
    .line 558
    goto :goto_6

    .line 559
    :cond_c
    sget-object v4, Lo2/i;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 560
    .line 561
    invoke-static {v1, v3, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 562
    .line 563
    .line 564
    move-result-object v3

    .line 565
    check-cast v3, Lo2/i;

    .line 566
    .line 567
    move-object v12, v3

    .line 568
    goto :goto_6

    .line 569
    :cond_d
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 570
    .line 571
    .line 572
    move-result v3

    .line 573
    move v11, v3

    .line 574
    goto :goto_6

    .line 575
    :cond_e
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 576
    .line 577
    .line 578
    move-result v3

    .line 579
    move v10, v3

    .line 580
    goto :goto_6

    .line 581
    :cond_f
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 582
    .line 583
    .line 584
    move-result-wide v3

    .line 585
    move-wide v8, v3

    .line 586
    goto :goto_6

    .line 587
    :cond_10
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 588
    .line 589
    .line 590
    new-instance v7, Lq2/a;

    .line 591
    .line 592
    invoke-direct/range {v7 .. v12}, Lq2/a;-><init>(JIZLo2/i;)V

    .line 593
    .line 594
    .line 595
    return-object v7

    .line 596
    :pswitch_22
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    const/4 v3, 0x0

    .line 601
    :goto_7
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 602
    .line 603
    .line 604
    move-result v4

    .line 605
    if-ge v4, v2, :cond_12

    .line 606
    .line 607
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 608
    .line 609
    .line 610
    move-result v4

    .line 611
    int-to-char v5, v4

    .line 612
    const/4 v6, 0x1

    .line 613
    if-eq v5, v6, :cond_11

    .line 614
    .line 615
    invoke-static {v1, v4}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 616
    .line 617
    .line 618
    goto :goto_7

    .line 619
    :cond_11
    sget-object v3, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 620
    .line 621
    invoke-static {v1, v4, v3}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 622
    .line 623
    .line 624
    move-result-object v3

    .line 625
    check-cast v3, Lcom/google/android/gms/common/api/Status;

    .line 626
    .line 627
    goto :goto_7

    .line 628
    :cond_12
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 629
    .line 630
    .line 631
    new-instance v1, Lo2/s;

    .line 632
    .line 633
    invoke-direct {v1, v3}, Lo2/s;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 634
    .line 635
    .line 636
    return-object v1

    .line 637
    :pswitch_23
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 638
    .line 639
    .line 640
    move-result v2

    .line 641
    const/4 v3, 0x0

    .line 642
    const/4 v4, 0x0

    .line 643
    move-object v7, v3

    .line 644
    move-object v8, v7

    .line 645
    move-object v9, v8

    .line 646
    move-object v10, v9

    .line 647
    move-object v11, v10

    .line 648
    move v6, v4

    .line 649
    :goto_8
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 650
    .line 651
    .line 652
    move-result v3

    .line 653
    if-ge v3, v2, :cond_19

    .line 654
    .line 655
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 656
    .line 657
    .line 658
    move-result v3

    .line 659
    int-to-char v4, v3

    .line 660
    const/4 v5, 0x1

    .line 661
    if-eq v4, v5, :cond_18

    .line 662
    .line 663
    const/4 v5, 0x3

    .line 664
    if-eq v4, v5, :cond_17

    .line 665
    .line 666
    const/4 v5, 0x4

    .line 667
    if-eq v4, v5, :cond_16

    .line 668
    .line 669
    const/4 v5, 0x6

    .line 670
    if-eq v4, v5, :cond_15

    .line 671
    .line 672
    const/4 v5, 0x7

    .line 673
    if-eq v4, v5, :cond_14

    .line 674
    .line 675
    const/16 v5, 0x8

    .line 676
    .line 677
    if-eq v4, v5, :cond_13

    .line 678
    .line 679
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 680
    .line 681
    .line 682
    goto :goto_8

    .line 683
    :cond_13
    sget-object v4, Lb2/c;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 684
    .line 685
    invoke-static {v1, v3, v4}, Ld4/a;->h(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 686
    .line 687
    .line 688
    move-result-object v10

    .line 689
    goto :goto_8

    .line 690
    :cond_14
    sget-object v4, Lo2/i;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 691
    .line 692
    invoke-static {v1, v3, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 693
    .line 694
    .line 695
    move-result-object v3

    .line 696
    move-object v11, v3

    .line 697
    check-cast v11, Lo2/i;

    .line 698
    .line 699
    goto :goto_8

    .line 700
    :cond_15
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 701
    .line 702
    .line 703
    move-result-object v9

    .line 704
    goto :goto_8

    .line 705
    :cond_16
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 706
    .line 707
    .line 708
    move-result-object v8

    .line 709
    goto :goto_8

    .line 710
    :cond_17
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 711
    .line 712
    .line 713
    move-result-object v7

    .line 714
    goto :goto_8

    .line 715
    :cond_18
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 716
    .line 717
    .line 718
    move-result v6

    .line 719
    goto :goto_8

    .line 720
    :cond_19
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 721
    .line 722
    .line 723
    new-instance v5, Lo2/i;

    .line 724
    .line 725
    invoke-direct/range {v5 .. v11}, Lo2/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Lo2/i;)V

    .line 726
    .line 727
    .line 728
    return-object v5

    .line 729
    :pswitch_24
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 730
    .line 731
    .line 732
    move-result v2

    .line 733
    const/4 v3, 0x0

    .line 734
    const/4 v4, 0x1

    .line 735
    move-object v7, v3

    .line 736
    move-object v8, v7

    .line 737
    move-object v9, v8

    .line 738
    move-object v10, v9

    .line 739
    move-object v11, v10

    .line 740
    move-object v12, v11

    .line 741
    move v6, v4

    .line 742
    :goto_9
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 743
    .line 744
    .line 745
    move-result v3

    .line 746
    if-ge v3, v2, :cond_1a

    .line 747
    .line 748
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 749
    .line 750
    .line 751
    move-result v3

    .line 752
    int-to-char v4, v3

    .line 753
    packed-switch v4, :pswitch_data_4

    .line 754
    .line 755
    .line 756
    :pswitch_25
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 757
    .line 758
    .line 759
    goto :goto_9

    .line 760
    :pswitch_26
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 761
    .line 762
    .line 763
    move-result-object v12

    .line 764
    goto :goto_9

    .line 765
    :pswitch_27
    invoke-static {v1, v3}, Ld4/a;->G(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 766
    .line 767
    .line 768
    move-result-object v11

    .line 769
    goto :goto_9

    .line 770
    :pswitch_28
    invoke-static {v1, v3}, Ld4/a;->G(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 771
    .line 772
    .line 773
    move-result-object v9

    .line 774
    goto :goto_9

    .line 775
    :pswitch_29
    sget-object v4, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 776
    .line 777
    invoke-static {v1, v3, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 778
    .line 779
    .line 780
    move-result-object v3

    .line 781
    move-object v10, v3

    .line 782
    check-cast v10, Landroid/app/PendingIntent;

    .line 783
    .line 784
    goto :goto_9

    .line 785
    :pswitch_2a
    invoke-static {v1, v3}, Ld4/a;->G(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 786
    .line 787
    .line 788
    move-result-object v8

    .line 789
    goto :goto_9

    .line 790
    :pswitch_2b
    sget-object v4, Lo2/k;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 791
    .line 792
    invoke-static {v1, v3, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 793
    .line 794
    .line 795
    move-result-object v3

    .line 796
    move-object v7, v3

    .line 797
    check-cast v7, Lo2/k;

    .line 798
    .line 799
    goto :goto_9

    .line 800
    :pswitch_2c
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 801
    .line 802
    .line 803
    move-result v6

    .line 804
    goto :goto_9

    .line 805
    :cond_1a
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 806
    .line 807
    .line 808
    new-instance v5, Lo2/l;

    .line 809
    .line 810
    invoke-direct/range {v5 .. v12}, Lo2/l;-><init>(ILo2/k;Landroid/os/IBinder;Landroid/os/IBinder;Landroid/app/PendingIntent;Landroid/os/IBinder;Ljava/lang/String;)V

    .line 811
    .line 812
    .line 813
    return-object v5

    .line 814
    :pswitch_2d
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 815
    .line 816
    .line 817
    move-result v2

    .line 818
    const-wide v3, 0x7fffffffffffffffL

    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    const/4 v5, 0x0

    .line 824
    const/4 v6, 0x0

    .line 825
    move-wide v14, v3

    .line 826
    move-object v8, v5

    .line 827
    move-object v9, v8

    .line 828
    move v10, v6

    .line 829
    move v11, v10

    .line 830
    move v12, v11

    .line 831
    move v13, v12

    .line 832
    :goto_a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 833
    .line 834
    .line 835
    move-result v3

    .line 836
    if-ge v3, v2, :cond_1f

    .line 837
    .line 838
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 839
    .line 840
    .line 841
    move-result v3

    .line 842
    int-to-char v4, v3

    .line 843
    const/4 v5, 0x1

    .line 844
    if-eq v4, v5, :cond_1e

    .line 845
    .line 846
    const/4 v5, 0x5

    .line 847
    if-eq v4, v5, :cond_1d

    .line 848
    .line 849
    const/16 v5, 0x8

    .line 850
    .line 851
    if-eq v4, v5, :cond_1c

    .line 852
    .line 853
    const/16 v5, 0x9

    .line 854
    .line 855
    if-eq v4, v5, :cond_1b

    .line 856
    .line 857
    packed-switch v4, :pswitch_data_5

    .line 858
    .line 859
    .line 860
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 861
    .line 862
    .line 863
    goto :goto_a

    .line 864
    :pswitch_2e
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 865
    .line 866
    .line 867
    move-result-wide v3

    .line 868
    move-wide v14, v3

    .line 869
    goto :goto_a

    .line 870
    :pswitch_2f
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 871
    .line 872
    .line 873
    goto :goto_a

    .line 874
    :pswitch_30
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 875
    .line 876
    .line 877
    move-result v3

    .line 878
    move v13, v3

    .line 879
    goto :goto_a

    .line 880
    :pswitch_31
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 881
    .line 882
    .line 883
    move-result v3

    .line 884
    move v12, v3

    .line 885
    goto :goto_a

    .line 886
    :cond_1b
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 887
    .line 888
    .line 889
    move-result v3

    .line 890
    move v11, v3

    .line 891
    goto :goto_a

    .line 892
    :cond_1c
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 893
    .line 894
    .line 895
    move-result v3

    .line 896
    move v10, v3

    .line 897
    goto :goto_a

    .line 898
    :cond_1d
    sget-object v4, Le2/c;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 899
    .line 900
    invoke-static {v1, v3, v4}, Ld4/a;->h(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 901
    .line 902
    .line 903
    move-result-object v3

    .line 904
    move-object v9, v3

    .line 905
    goto :goto_a

    .line 906
    :cond_1e
    sget-object v4, Lcom/google/android/gms/location/LocationRequest;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 907
    .line 908
    invoke-static {v1, v3, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 909
    .line 910
    .line 911
    move-result-object v3

    .line 912
    check-cast v3, Lcom/google/android/gms/location/LocationRequest;

    .line 913
    .line 914
    move-object v8, v3

    .line 915
    goto :goto_a

    .line 916
    :cond_1f
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 917
    .line 918
    .line 919
    new-instance v7, Lo2/k;

    .line 920
    .line 921
    invoke-direct/range {v7 .. v15}, Lo2/k;-><init>(Lcom/google/android/gms/location/LocationRequest;Ljava/util/ArrayList;ZZZZJ)V

    .line 922
    .line 923
    .line 924
    return-object v7

    .line 925
    :pswitch_32
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 926
    .line 927
    .line 928
    move-result v2

    .line 929
    const/4 v3, 0x0

    .line 930
    const/4 v4, 0x0

    .line 931
    move-object v7, v3

    .line 932
    move-object v8, v7

    .line 933
    move-object v9, v8

    .line 934
    move-object v10, v9

    .line 935
    move v6, v4

    .line 936
    :goto_b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 937
    .line 938
    .line 939
    move-result v3

    .line 940
    if-ge v3, v2, :cond_25

    .line 941
    .line 942
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 943
    .line 944
    .line 945
    move-result v3

    .line 946
    int-to-char v4, v3

    .line 947
    const/4 v5, 0x1

    .line 948
    if-eq v4, v5, :cond_24

    .line 949
    .line 950
    const/4 v5, 0x2

    .line 951
    if-eq v4, v5, :cond_23

    .line 952
    .line 953
    const/4 v5, 0x3

    .line 954
    if-eq v4, v5, :cond_22

    .line 955
    .line 956
    const/4 v5, 0x4

    .line 957
    if-eq v4, v5, :cond_21

    .line 958
    .line 959
    const/4 v5, 0x6

    .line 960
    if-eq v4, v5, :cond_20

    .line 961
    .line 962
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 963
    .line 964
    .line 965
    goto :goto_b

    .line 966
    :cond_20
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 967
    .line 968
    .line 969
    move-result-object v10

    .line 970
    goto :goto_b

    .line 971
    :cond_21
    sget-object v4, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 972
    .line 973
    invoke-static {v1, v3, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 974
    .line 975
    .line 976
    move-result-object v3

    .line 977
    move-object v9, v3

    .line 978
    check-cast v9, Landroid/app/PendingIntent;

    .line 979
    .line 980
    goto :goto_b

    .line 981
    :cond_22
    invoke-static {v1, v3}, Ld4/a;->G(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 982
    .line 983
    .line 984
    move-result-object v8

    .line 985
    goto :goto_b

    .line 986
    :cond_23
    invoke-static {v1, v3}, Ld4/a;->G(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 987
    .line 988
    .line 989
    move-result-object v7

    .line 990
    goto :goto_b

    .line 991
    :cond_24
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 992
    .line 993
    .line 994
    move-result v6

    .line 995
    goto :goto_b

    .line 996
    :cond_25
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 997
    .line 998
    .line 999
    new-instance v5, Lo2/j;

    .line 1000
    .line 1001
    invoke-direct/range {v5 .. v10}, Lo2/j;-><init>(ILandroid/os/IBinder;Landroid/os/IBinder;Landroid/app/PendingIntent;Ljava/lang/String;)V

    .line 1002
    .line 1003
    .line 1004
    return-object v5

    .line 1005
    :pswitch_33
    new-instance v2, Ln1/I;

    .line 1006
    .line 1007
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1008
    .line 1009
    .line 1010
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1011
    .line 1012
    .line 1013
    move-result v3

    .line 1014
    iput v3, v2, Ln1/I;->k:I

    .line 1015
    .line 1016
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1017
    .line 1018
    .line 1019
    move-result v3

    .line 1020
    iput v3, v2, Ln1/I;->l:I

    .line 1021
    .line 1022
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1023
    .line 1024
    .line 1025
    move-result v3

    .line 1026
    iput v3, v2, Ln1/I;->m:I

    .line 1027
    .line 1028
    if-lez v3, :cond_26

    .line 1029
    .line 1030
    new-array v3, v3, [I

    .line 1031
    .line 1032
    iput-object v3, v2, Ln1/I;->n:[I

    .line 1033
    .line 1034
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readIntArray([I)V

    .line 1035
    .line 1036
    .line 1037
    :cond_26
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1038
    .line 1039
    .line 1040
    move-result v3

    .line 1041
    iput v3, v2, Ln1/I;->o:I

    .line 1042
    .line 1043
    if-lez v3, :cond_27

    .line 1044
    .line 1045
    new-array v3, v3, [I

    .line 1046
    .line 1047
    iput-object v3, v2, Ln1/I;->p:[I

    .line 1048
    .line 1049
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readIntArray([I)V

    .line 1050
    .line 1051
    .line 1052
    :cond_27
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1053
    .line 1054
    .line 1055
    move-result v3

    .line 1056
    const/4 v4, 0x0

    .line 1057
    const/4 v5, 0x1

    .line 1058
    if-ne v3, v5, :cond_28

    .line 1059
    .line 1060
    move v3, v5

    .line 1061
    goto :goto_c

    .line 1062
    :cond_28
    move v3, v4

    .line 1063
    :goto_c
    iput-boolean v3, v2, Ln1/I;->r:Z

    .line 1064
    .line 1065
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1066
    .line 1067
    .line 1068
    move-result v3

    .line 1069
    if-ne v3, v5, :cond_29

    .line 1070
    .line 1071
    move v3, v5

    .line 1072
    goto :goto_d

    .line 1073
    :cond_29
    move v3, v4

    .line 1074
    :goto_d
    iput-boolean v3, v2, Ln1/I;->s:Z

    .line 1075
    .line 1076
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1077
    .line 1078
    .line 1079
    move-result v3

    .line 1080
    if-ne v3, v5, :cond_2a

    .line 1081
    .line 1082
    move v4, v5

    .line 1083
    :cond_2a
    iput-boolean v4, v2, Ln1/I;->t:Z

    .line 1084
    .line 1085
    const-class v3, Ln1/H;

    .line 1086
    .line 1087
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v3

    .line 1091
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v1

    .line 1095
    iput-object v1, v2, Ln1/I;->q:Ljava/util/ArrayList;

    .line 1096
    .line 1097
    return-object v2

    .line 1098
    :pswitch_34
    new-instance v2, Ln1/H;

    .line 1099
    .line 1100
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1101
    .line 1102
    .line 1103
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1104
    .line 1105
    .line 1106
    move-result v3

    .line 1107
    iput v3, v2, Ln1/H;->k:I

    .line 1108
    .line 1109
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1110
    .line 1111
    .line 1112
    move-result v3

    .line 1113
    iput v3, v2, Ln1/H;->l:I

    .line 1114
    .line 1115
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1116
    .line 1117
    .line 1118
    move-result v3

    .line 1119
    const/4 v4, 0x1

    .line 1120
    if-ne v3, v4, :cond_2b

    .line 1121
    .line 1122
    goto :goto_e

    .line 1123
    :cond_2b
    const/4 v4, 0x0

    .line 1124
    :goto_e
    iput-boolean v4, v2, Ln1/H;->n:Z

    .line 1125
    .line 1126
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1127
    .line 1128
    .line 1129
    move-result v3

    .line 1130
    if-lez v3, :cond_2c

    .line 1131
    .line 1132
    new-array v3, v3, [I

    .line 1133
    .line 1134
    iput-object v3, v2, Ln1/H;->m:[I

    .line 1135
    .line 1136
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readIntArray([I)V

    .line 1137
    .line 1138
    .line 1139
    :cond_2c
    return-object v2

    .line 1140
    :pswitch_35
    new-instance v2, Ln1/l;

    .line 1141
    .line 1142
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1143
    .line 1144
    .line 1145
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1146
    .line 1147
    .line 1148
    move-result v3

    .line 1149
    iput v3, v2, Ln1/l;->k:I

    .line 1150
    .line 1151
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1152
    .line 1153
    .line 1154
    move-result v3

    .line 1155
    iput v3, v2, Ln1/l;->l:I

    .line 1156
    .line 1157
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1158
    .line 1159
    .line 1160
    move-result v1

    .line 1161
    const/4 v3, 0x1

    .line 1162
    if-ne v1, v3, :cond_2d

    .line 1163
    .line 1164
    goto :goto_f

    .line 1165
    :cond_2d
    const/4 v3, 0x0

    .line 1166
    :goto_f
    iput-boolean v3, v2, Ln1/l;->m:Z

    .line 1167
    .line 1168
    return-object v2

    .line 1169
    :pswitch_36
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 1170
    .line 1171
    .line 1172
    move-result v2

    .line 1173
    new-instance v3, Landroid/os/Bundle;

    .line 1174
    .line 1175
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 1176
    .line 1177
    .line 1178
    sget-object v4, Le2/e;->y:[Lcom/google/android/gms/common/api/Scope;

    .line 1179
    .line 1180
    const/4 v5, 0x0

    .line 1181
    const/4 v6, 0x0

    .line 1182
    sget-object v7, Le2/e;->z:[Lb2/c;

    .line 1183
    .line 1184
    move-object v15, v3

    .line 1185
    move-object v14, v4

    .line 1186
    move-object v12, v5

    .line 1187
    move-object v13, v12

    .line 1188
    move-object/from16 v16, v13

    .line 1189
    .line 1190
    move-object/from16 v22, v16

    .line 1191
    .line 1192
    move v9, v6

    .line 1193
    move v10, v9

    .line 1194
    move v11, v10

    .line 1195
    move/from16 v19, v11

    .line 1196
    .line 1197
    move/from16 v20, v19

    .line 1198
    .line 1199
    move/from16 v21, v20

    .line 1200
    .line 1201
    move-object/from16 v17, v7

    .line 1202
    .line 1203
    move-object/from16 v18, v17

    .line 1204
    .line 1205
    :goto_10
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1206
    .line 1207
    .line 1208
    move-result v3

    .line 1209
    if-ge v3, v2, :cond_2f

    .line 1210
    .line 1211
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1212
    .line 1213
    .line 1214
    move-result v3

    .line 1215
    int-to-char v4, v3

    .line 1216
    packed-switch v4, :pswitch_data_6

    .line 1217
    .line 1218
    .line 1219
    :pswitch_37
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 1220
    .line 1221
    .line 1222
    goto :goto_10

    .line 1223
    :pswitch_38
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v22

    .line 1227
    goto :goto_10

    .line 1228
    :pswitch_39
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 1229
    .line 1230
    .line 1231
    move-result v21

    .line 1232
    goto :goto_10

    .line 1233
    :pswitch_3a
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1234
    .line 1235
    .line 1236
    move-result v20

    .line 1237
    goto :goto_10

    .line 1238
    :pswitch_3b
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 1239
    .line 1240
    .line 1241
    move-result v19

    .line 1242
    goto :goto_10

    .line 1243
    :pswitch_3c
    sget-object v4, Lb2/c;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1244
    .line 1245
    invoke-static {v1, v3, v4}, Ld4/a;->g(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v3

    .line 1249
    move-object/from16 v18, v3

    .line 1250
    .line 1251
    check-cast v18, [Lb2/c;

    .line 1252
    .line 1253
    goto :goto_10

    .line 1254
    :pswitch_3d
    sget-object v4, Lb2/c;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1255
    .line 1256
    invoke-static {v1, v3, v4}, Ld4/a;->g(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 1257
    .line 1258
    .line 1259
    move-result-object v3

    .line 1260
    move-object/from16 v17, v3

    .line 1261
    .line 1262
    check-cast v17, [Lb2/c;

    .line 1263
    .line 1264
    goto :goto_10

    .line 1265
    :pswitch_3e
    sget-object v4, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1266
    .line 1267
    invoke-static {v1, v3, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1268
    .line 1269
    .line 1270
    move-result-object v3

    .line 1271
    move-object/from16 v16, v3

    .line 1272
    .line 1273
    check-cast v16, Landroid/accounts/Account;

    .line 1274
    .line 1275
    goto :goto_10

    .line 1276
    :pswitch_3f
    invoke-static {v1, v3}, Ld4/a;->J(Landroid/os/Parcel;I)I

    .line 1277
    .line 1278
    .line 1279
    move-result v3

    .line 1280
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1281
    .line 1282
    .line 1283
    move-result v4

    .line 1284
    if-nez v3, :cond_2e

    .line 1285
    .line 1286
    move-object v15, v5

    .line 1287
    goto :goto_10

    .line 1288
    :cond_2e
    invoke-virtual {v1}, Landroid/os/Parcel;->readBundle()Landroid/os/Bundle;

    .line 1289
    .line 1290
    .line 1291
    move-result-object v6

    .line 1292
    add-int/2addr v4, v3

    .line 1293
    invoke-virtual {v1, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 1294
    .line 1295
    .line 1296
    move-object v15, v6

    .line 1297
    goto :goto_10

    .line 1298
    :pswitch_40
    sget-object v4, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1299
    .line 1300
    invoke-static {v1, v3, v4}, Ld4/a;->g(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v3

    .line 1304
    move-object v14, v3

    .line 1305
    check-cast v14, [Lcom/google/android/gms/common/api/Scope;

    .line 1306
    .line 1307
    goto :goto_10

    .line 1308
    :pswitch_41
    invoke-static {v1, v3}, Ld4/a;->G(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 1309
    .line 1310
    .line 1311
    move-result-object v13

    .line 1312
    goto :goto_10

    .line 1313
    :pswitch_42
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v12

    .line 1317
    goto :goto_10

    .line 1318
    :pswitch_43
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1319
    .line 1320
    .line 1321
    move-result v11

    .line 1322
    goto :goto_10

    .line 1323
    :pswitch_44
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1324
    .line 1325
    .line 1326
    move-result v10

    .line 1327
    goto :goto_10

    .line 1328
    :pswitch_45
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1329
    .line 1330
    .line 1331
    move-result v9

    .line 1332
    goto :goto_10

    .line 1333
    :cond_2f
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 1334
    .line 1335
    .line 1336
    new-instance v8, Le2/e;

    .line 1337
    .line 1338
    invoke-direct/range {v8 .. v22}, Le2/e;-><init>(IIILjava/lang/String;Landroid/os/IBinder;[Lcom/google/android/gms/common/api/Scope;Landroid/os/Bundle;Landroid/accounts/Account;[Lb2/c;[Lb2/c;ZIZLjava/lang/String;)V

    .line 1339
    .line 1340
    .line 1341
    return-object v8

    .line 1342
    :pswitch_46
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 1343
    .line 1344
    .line 1345
    move-result v2

    .line 1346
    const/4 v3, 0x0

    .line 1347
    const/4 v4, 0x0

    .line 1348
    move-object v6, v3

    .line 1349
    move-object v9, v6

    .line 1350
    move-object v11, v9

    .line 1351
    move v7, v4

    .line 1352
    move v8, v7

    .line 1353
    move v10, v8

    .line 1354
    :goto_11
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1355
    .line 1356
    .line 1357
    move-result v4

    .line 1358
    if-ge v4, v2, :cond_32

    .line 1359
    .line 1360
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1361
    .line 1362
    .line 1363
    move-result v4

    .line 1364
    int-to-char v5, v4

    .line 1365
    packed-switch v5, :pswitch_data_7

    .line 1366
    .line 1367
    .line 1368
    invoke-static {v1, v4}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 1369
    .line 1370
    .line 1371
    goto :goto_11

    .line 1372
    :pswitch_47
    invoke-static {v1, v4}, Ld4/a;->J(Landroid/os/Parcel;I)I

    .line 1373
    .line 1374
    .line 1375
    move-result v4

    .line 1376
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1377
    .line 1378
    .line 1379
    move-result v5

    .line 1380
    if-nez v4, :cond_30

    .line 1381
    .line 1382
    move-object v11, v3

    .line 1383
    goto :goto_11

    .line 1384
    :cond_30
    invoke-virtual {v1}, Landroid/os/Parcel;->createIntArray()[I

    .line 1385
    .line 1386
    .line 1387
    move-result-object v11

    .line 1388
    add-int/2addr v5, v4

    .line 1389
    invoke-virtual {v1, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 1390
    .line 1391
    .line 1392
    goto :goto_11

    .line 1393
    :pswitch_48
    invoke-static {v1, v4}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1394
    .line 1395
    .line 1396
    move-result v10

    .line 1397
    goto :goto_11

    .line 1398
    :pswitch_49
    invoke-static {v1, v4}, Ld4/a;->J(Landroid/os/Parcel;I)I

    .line 1399
    .line 1400
    .line 1401
    move-result v4

    .line 1402
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1403
    .line 1404
    .line 1405
    move-result v5

    .line 1406
    if-nez v4, :cond_31

    .line 1407
    .line 1408
    move-object v9, v3

    .line 1409
    goto :goto_11

    .line 1410
    :cond_31
    invoke-virtual {v1}, Landroid/os/Parcel;->createIntArray()[I

    .line 1411
    .line 1412
    .line 1413
    move-result-object v9

    .line 1414
    add-int/2addr v5, v4

    .line 1415
    invoke-virtual {v1, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 1416
    .line 1417
    .line 1418
    goto :goto_11

    .line 1419
    :pswitch_4a
    invoke-static {v1, v4}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 1420
    .line 1421
    .line 1422
    move-result v8

    .line 1423
    goto :goto_11

    .line 1424
    :pswitch_4b
    invoke-static {v1, v4}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 1425
    .line 1426
    .line 1427
    move-result v7

    .line 1428
    goto :goto_11

    .line 1429
    :pswitch_4c
    sget-object v5, Le2/i;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1430
    .line 1431
    invoke-static {v1, v4, v5}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1432
    .line 1433
    .line 1434
    move-result-object v4

    .line 1435
    move-object v6, v4

    .line 1436
    check-cast v6, Le2/i;

    .line 1437
    .line 1438
    goto :goto_11

    .line 1439
    :cond_32
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 1440
    .line 1441
    .line 1442
    new-instance v5, Le2/d;

    .line 1443
    .line 1444
    invoke-direct/range {v5 .. v11}, Le2/d;-><init>(Le2/i;ZZ[II[I)V

    .line 1445
    .line 1446
    .line 1447
    return-object v5

    .line 1448
    :pswitch_4d
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 1449
    .line 1450
    .line 1451
    move-result v2

    .line 1452
    const/4 v3, 0x0

    .line 1453
    const/4 v4, 0x0

    .line 1454
    move-object v5, v3

    .line 1455
    move-object v6, v5

    .line 1456
    move-object v7, v6

    .line 1457
    :goto_12
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1458
    .line 1459
    .line 1460
    move-result v8

    .line 1461
    if-ge v8, v2, :cond_38

    .line 1462
    .line 1463
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1464
    .line 1465
    .line 1466
    move-result v8

    .line 1467
    int-to-char v9, v8

    .line 1468
    const/4 v10, 0x1

    .line 1469
    if-eq v9, v10, :cond_36

    .line 1470
    .line 1471
    const/4 v10, 0x2

    .line 1472
    if-eq v9, v10, :cond_35

    .line 1473
    .line 1474
    const/4 v10, 0x3

    .line 1475
    if-eq v9, v10, :cond_34

    .line 1476
    .line 1477
    const/4 v10, 0x4

    .line 1478
    if-eq v9, v10, :cond_33

    .line 1479
    .line 1480
    invoke-static {v1, v8}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 1481
    .line 1482
    .line 1483
    goto :goto_12

    .line 1484
    :cond_33
    sget-object v7, Le2/d;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1485
    .line 1486
    invoke-static {v1, v8, v7}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1487
    .line 1488
    .line 1489
    move-result-object v7

    .line 1490
    check-cast v7, Le2/d;

    .line 1491
    .line 1492
    goto :goto_12

    .line 1493
    :cond_34
    invoke-static {v1, v8}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1494
    .line 1495
    .line 1496
    move-result v4

    .line 1497
    goto :goto_12

    .line 1498
    :cond_35
    sget-object v6, Lb2/c;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1499
    .line 1500
    invoke-static {v1, v8, v6}, Ld4/a;->g(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v6

    .line 1504
    check-cast v6, [Lb2/c;

    .line 1505
    .line 1506
    goto :goto_12

    .line 1507
    :cond_36
    invoke-static {v1, v8}, Ld4/a;->J(Landroid/os/Parcel;I)I

    .line 1508
    .line 1509
    .line 1510
    move-result v5

    .line 1511
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1512
    .line 1513
    .line 1514
    move-result v8

    .line 1515
    if-nez v5, :cond_37

    .line 1516
    .line 1517
    move-object v5, v3

    .line 1518
    goto :goto_12

    .line 1519
    :cond_37
    invoke-virtual {v1}, Landroid/os/Parcel;->readBundle()Landroid/os/Bundle;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v9

    .line 1523
    add-int/2addr v8, v5

    .line 1524
    invoke-virtual {v1, v8}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 1525
    .line 1526
    .line 1527
    move-object v5, v9

    .line 1528
    goto :goto_12

    .line 1529
    :cond_38
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 1530
    .line 1531
    .line 1532
    new-instance v1, Le2/y;

    .line 1533
    .line 1534
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 1535
    .line 1536
    .line 1537
    iput-object v5, v1, Le2/y;->k:Landroid/os/Bundle;

    .line 1538
    .line 1539
    iput-object v6, v1, Le2/y;->l:[Lb2/c;

    .line 1540
    .line 1541
    iput v4, v1, Le2/y;->m:I

    .line 1542
    .line 1543
    iput-object v7, v1, Le2/y;->n:Le2/d;

    .line 1544
    .line 1545
    return-object v1

    .line 1546
    :pswitch_4e
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 1547
    .line 1548
    .line 1549
    move-result v2

    .line 1550
    const/4 v3, 0x0

    .line 1551
    move v5, v3

    .line 1552
    move v6, v5

    .line 1553
    move v7, v6

    .line 1554
    move v8, v7

    .line 1555
    move v9, v8

    .line 1556
    :goto_13
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1557
    .line 1558
    .line 1559
    move-result v3

    .line 1560
    if-ge v3, v2, :cond_3e

    .line 1561
    .line 1562
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1563
    .line 1564
    .line 1565
    move-result v3

    .line 1566
    int-to-char v4, v3

    .line 1567
    const/4 v10, 0x1

    .line 1568
    if-eq v4, v10, :cond_3d

    .line 1569
    .line 1570
    const/4 v10, 0x2

    .line 1571
    if-eq v4, v10, :cond_3c

    .line 1572
    .line 1573
    const/4 v10, 0x3

    .line 1574
    if-eq v4, v10, :cond_3b

    .line 1575
    .line 1576
    const/4 v10, 0x4

    .line 1577
    if-eq v4, v10, :cond_3a

    .line 1578
    .line 1579
    const/4 v10, 0x5

    .line 1580
    if-eq v4, v10, :cond_39

    .line 1581
    .line 1582
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 1583
    .line 1584
    .line 1585
    goto :goto_13

    .line 1586
    :cond_39
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1587
    .line 1588
    .line 1589
    move-result v9

    .line 1590
    goto :goto_13

    .line 1591
    :cond_3a
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1592
    .line 1593
    .line 1594
    move-result v8

    .line 1595
    goto :goto_13

    .line 1596
    :cond_3b
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 1597
    .line 1598
    .line 1599
    move-result v7

    .line 1600
    goto :goto_13

    .line 1601
    :cond_3c
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 1602
    .line 1603
    .line 1604
    move-result v6

    .line 1605
    goto :goto_13

    .line 1606
    :cond_3d
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1607
    .line 1608
    .line 1609
    move-result v5

    .line 1610
    goto :goto_13

    .line 1611
    :cond_3e
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 1612
    .line 1613
    .line 1614
    new-instance v4, Le2/i;

    .line 1615
    .line 1616
    invoke-direct/range {v4 .. v9}, Le2/i;-><init>(IZZII)V

    .line 1617
    .line 1618
    .line 1619
    return-object v4

    .line 1620
    :pswitch_4f
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 1621
    .line 1622
    .line 1623
    move-result v2

    .line 1624
    const/4 v3, 0x0

    .line 1625
    const/4 v4, 0x0

    .line 1626
    move v6, v3

    .line 1627
    move v9, v6

    .line 1628
    move v10, v9

    .line 1629
    move-object v7, v4

    .line 1630
    move-object v8, v7

    .line 1631
    :goto_14
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1632
    .line 1633
    .line 1634
    move-result v3

    .line 1635
    if-ge v3, v2, :cond_44

    .line 1636
    .line 1637
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1638
    .line 1639
    .line 1640
    move-result v3

    .line 1641
    int-to-char v4, v3

    .line 1642
    const/4 v5, 0x1

    .line 1643
    if-eq v4, v5, :cond_43

    .line 1644
    .line 1645
    const/4 v5, 0x2

    .line 1646
    if-eq v4, v5, :cond_42

    .line 1647
    .line 1648
    const/4 v5, 0x3

    .line 1649
    if-eq v4, v5, :cond_41

    .line 1650
    .line 1651
    const/4 v5, 0x4

    .line 1652
    if-eq v4, v5, :cond_40

    .line 1653
    .line 1654
    const/4 v5, 0x5

    .line 1655
    if-eq v4, v5, :cond_3f

    .line 1656
    .line 1657
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 1658
    .line 1659
    .line 1660
    goto :goto_14

    .line 1661
    :cond_3f
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 1662
    .line 1663
    .line 1664
    move-result v10

    .line 1665
    goto :goto_14

    .line 1666
    :cond_40
    invoke-static {v1, v3}, Ld4/a;->F(Landroid/os/Parcel;I)Z

    .line 1667
    .line 1668
    .line 1669
    move-result v9

    .line 1670
    goto :goto_14

    .line 1671
    :cond_41
    sget-object v4, Lb2/a;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1672
    .line 1673
    invoke-static {v1, v3, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1674
    .line 1675
    .line 1676
    move-result-object v3

    .line 1677
    move-object v8, v3

    .line 1678
    check-cast v8, Lb2/a;

    .line 1679
    .line 1680
    goto :goto_14

    .line 1681
    :cond_42
    invoke-static {v1, v3}, Ld4/a;->G(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 1682
    .line 1683
    .line 1684
    move-result-object v7

    .line 1685
    goto :goto_14

    .line 1686
    :cond_43
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1687
    .line 1688
    .line 1689
    move-result v6

    .line 1690
    goto :goto_14

    .line 1691
    :cond_44
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 1692
    .line 1693
    .line 1694
    new-instance v5, Le2/o;

    .line 1695
    .line 1696
    invoke-direct/range {v5 .. v10}, Le2/o;-><init>(ILandroid/os/IBinder;Lb2/a;ZZ)V

    .line 1697
    .line 1698
    .line 1699
    return-object v5

    .line 1700
    :pswitch_50
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 1701
    .line 1702
    .line 1703
    move-result v2

    .line 1704
    const/4 v3, 0x0

    .line 1705
    const/4 v4, 0x0

    .line 1706
    move v5, v4

    .line 1707
    move v6, v5

    .line 1708
    move-object v4, v3

    .line 1709
    :goto_15
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1710
    .line 1711
    .line 1712
    move-result v7

    .line 1713
    if-ge v7, v2, :cond_49

    .line 1714
    .line 1715
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1716
    .line 1717
    .line 1718
    move-result v7

    .line 1719
    int-to-char v8, v7

    .line 1720
    const/4 v9, 0x1

    .line 1721
    if-eq v8, v9, :cond_48

    .line 1722
    .line 1723
    const/4 v9, 0x2

    .line 1724
    if-eq v8, v9, :cond_47

    .line 1725
    .line 1726
    const/4 v9, 0x3

    .line 1727
    if-eq v8, v9, :cond_46

    .line 1728
    .line 1729
    const/4 v9, 0x4

    .line 1730
    if-eq v8, v9, :cond_45

    .line 1731
    .line 1732
    invoke-static {v1, v7}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 1733
    .line 1734
    .line 1735
    goto :goto_15

    .line 1736
    :cond_45
    sget-object v4, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1737
    .line 1738
    invoke-static {v1, v7, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1739
    .line 1740
    .line 1741
    move-result-object v4

    .line 1742
    check-cast v4, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 1743
    .line 1744
    goto :goto_15

    .line 1745
    :cond_46
    invoke-static {v1, v7}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1746
    .line 1747
    .line 1748
    move-result v6

    .line 1749
    goto :goto_15

    .line 1750
    :cond_47
    sget-object v3, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1751
    .line 1752
    invoke-static {v1, v7, v3}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1753
    .line 1754
    .line 1755
    move-result-object v3

    .line 1756
    check-cast v3, Landroid/accounts/Account;

    .line 1757
    .line 1758
    goto :goto_15

    .line 1759
    :cond_48
    invoke-static {v1, v7}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1760
    .line 1761
    .line 1762
    move-result v5

    .line 1763
    goto :goto_15

    .line 1764
    :cond_49
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 1765
    .line 1766
    .line 1767
    new-instance v1, Le2/n;

    .line 1768
    .line 1769
    invoke-direct {v1, v5, v3, v6, v4}, Le2/n;-><init>(ILandroid/accounts/Account;ILcom/google/android/gms/auth/api/signin/GoogleSignInAccount;)V

    .line 1770
    .line 1771
    .line 1772
    return-object v1

    .line 1773
    :pswitch_51
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 1774
    .line 1775
    .line 1776
    move-result v2

    .line 1777
    const/4 v3, -0x1

    .line 1778
    const/4 v4, 0x0

    .line 1779
    const/4 v5, 0x0

    .line 1780
    const-wide/16 v6, 0x0

    .line 1781
    .line 1782
    move/from16 v19, v3

    .line 1783
    .line 1784
    move v9, v4

    .line 1785
    move v10, v9

    .line 1786
    move v11, v10

    .line 1787
    move/from16 v18, v11

    .line 1788
    .line 1789
    move-object/from16 v16, v5

    .line 1790
    .line 1791
    move-object/from16 v17, v16

    .line 1792
    .line 1793
    move-wide v12, v6

    .line 1794
    move-wide v14, v12

    .line 1795
    :goto_16
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1796
    .line 1797
    .line 1798
    move-result v3

    .line 1799
    if-ge v3, v2, :cond_4a

    .line 1800
    .line 1801
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1802
    .line 1803
    .line 1804
    move-result v3

    .line 1805
    int-to-char v4, v3

    .line 1806
    packed-switch v4, :pswitch_data_8

    .line 1807
    .line 1808
    .line 1809
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 1810
    .line 1811
    .line 1812
    goto :goto_16

    .line 1813
    :pswitch_52
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1814
    .line 1815
    .line 1816
    move-result v3

    .line 1817
    move/from16 v19, v3

    .line 1818
    .line 1819
    goto :goto_16

    .line 1820
    :pswitch_53
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1821
    .line 1822
    .line 1823
    move-result v3

    .line 1824
    move/from16 v18, v3

    .line 1825
    .line 1826
    goto :goto_16

    .line 1827
    :pswitch_54
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1828
    .line 1829
    .line 1830
    move-result-object v3

    .line 1831
    move-object/from16 v17, v3

    .line 1832
    .line 1833
    goto :goto_16

    .line 1834
    :pswitch_55
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1835
    .line 1836
    .line 1837
    move-result-object v3

    .line 1838
    move-object/from16 v16, v3

    .line 1839
    .line 1840
    goto :goto_16

    .line 1841
    :pswitch_56
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 1842
    .line 1843
    .line 1844
    move-result-wide v3

    .line 1845
    move-wide v14, v3

    .line 1846
    goto :goto_16

    .line 1847
    :pswitch_57
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 1848
    .line 1849
    .line 1850
    move-result-wide v3

    .line 1851
    move-wide v12, v3

    .line 1852
    goto :goto_16

    .line 1853
    :pswitch_58
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1854
    .line 1855
    .line 1856
    move-result v3

    .line 1857
    move v11, v3

    .line 1858
    goto :goto_16

    .line 1859
    :pswitch_59
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1860
    .line 1861
    .line 1862
    move-result v3

    .line 1863
    move v10, v3

    .line 1864
    goto :goto_16

    .line 1865
    :pswitch_5a
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1866
    .line 1867
    .line 1868
    move-result v3

    .line 1869
    move v9, v3

    .line 1870
    goto :goto_16

    .line 1871
    :cond_4a
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 1872
    .line 1873
    .line 1874
    new-instance v8, Le2/g;

    .line 1875
    .line 1876
    invoke-direct/range {v8 .. v19}, Le2/g;-><init>(IIIJJLjava/lang/String;Ljava/lang/String;II)V

    .line 1877
    .line 1878
    .line 1879
    return-object v8

    .line 1880
    :pswitch_5b
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 1881
    .line 1882
    .line 1883
    move-result v2

    .line 1884
    const/4 v3, 0x0

    .line 1885
    const/4 v4, 0x0

    .line 1886
    :goto_17
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1887
    .line 1888
    .line 1889
    move-result v5

    .line 1890
    if-ge v5, v2, :cond_4d

    .line 1891
    .line 1892
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1893
    .line 1894
    .line 1895
    move-result v5

    .line 1896
    int-to-char v6, v5

    .line 1897
    const/4 v7, 0x1

    .line 1898
    if-eq v6, v7, :cond_4c

    .line 1899
    .line 1900
    const/4 v7, 0x2

    .line 1901
    if-eq v6, v7, :cond_4b

    .line 1902
    .line 1903
    invoke-static {v1, v5}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 1904
    .line 1905
    .line 1906
    goto :goto_17

    .line 1907
    :cond_4b
    sget-object v3, Le2/g;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1908
    .line 1909
    invoke-static {v1, v5, v3}, Ld4/a;->h(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1910
    .line 1911
    .line 1912
    move-result-object v3

    .line 1913
    goto :goto_17

    .line 1914
    :cond_4c
    invoke-static {v1, v5}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1915
    .line 1916
    .line 1917
    move-result v4

    .line 1918
    goto :goto_17

    .line 1919
    :cond_4d
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 1920
    .line 1921
    .line 1922
    new-instance v1, Le2/j;

    .line 1923
    .line 1924
    invoke-direct {v1, v4, v3}, Le2/j;-><init>(ILjava/util/List;)V

    .line 1925
    .line 1926
    .line 1927
    return-object v1

    .line 1928
    :pswitch_5c
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 1929
    .line 1930
    .line 1931
    move-result v2

    .line 1932
    const/4 v3, 0x0

    .line 1933
    const/4 v4, 0x0

    .line 1934
    :goto_18
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1935
    .line 1936
    .line 1937
    move-result v5

    .line 1938
    if-ge v5, v2, :cond_50

    .line 1939
    .line 1940
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1941
    .line 1942
    .line 1943
    move-result v5

    .line 1944
    int-to-char v6, v5

    .line 1945
    const/4 v7, 0x1

    .line 1946
    if-eq v6, v7, :cond_4f

    .line 1947
    .line 1948
    const/4 v7, 0x2

    .line 1949
    if-eq v6, v7, :cond_4e

    .line 1950
    .line 1951
    invoke-static {v1, v5}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 1952
    .line 1953
    .line 1954
    goto :goto_18

    .line 1955
    :cond_4e
    invoke-static {v1, v5}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1956
    .line 1957
    .line 1958
    move-result-object v3

    .line 1959
    goto :goto_18

    .line 1960
    :cond_4f
    invoke-static {v1, v5}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 1961
    .line 1962
    .line 1963
    move-result v4

    .line 1964
    goto :goto_18

    .line 1965
    :cond_50
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 1966
    .line 1967
    .line 1968
    new-instance v1, Le2/c;

    .line 1969
    .line 1970
    invoke-direct {v1, v4, v3}, Le2/c;-><init>(ILjava/lang/String;)V

    .line 1971
    .line 1972
    .line 1973
    return-object v1

    .line 1974
    :pswitch_5d
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 1975
    .line 1976
    .line 1977
    move-result v2

    .line 1978
    const/4 v3, 0x0

    .line 1979
    const/4 v4, 0x0

    .line 1980
    move-object v5, v3

    .line 1981
    move v6, v4

    .line 1982
    move-object v4, v5

    .line 1983
    :goto_19
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1984
    .line 1985
    .line 1986
    move-result v7

    .line 1987
    if-ge v7, v2, :cond_55

    .line 1988
    .line 1989
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1990
    .line 1991
    .line 1992
    move-result v7

    .line 1993
    int-to-char v8, v7

    .line 1994
    const/4 v9, 0x1

    .line 1995
    if-eq v8, v9, :cond_54

    .line 1996
    .line 1997
    const/4 v9, 0x2

    .line 1998
    if-eq v8, v9, :cond_53

    .line 1999
    .line 2000
    const/4 v9, 0x3

    .line 2001
    if-eq v8, v9, :cond_52

    .line 2002
    .line 2003
    const/4 v9, 0x4

    .line 2004
    if-eq v8, v9, :cond_51

    .line 2005
    .line 2006
    invoke-static {v1, v7}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 2007
    .line 2008
    .line 2009
    goto :goto_19

    .line 2010
    :cond_51
    sget-object v5, Lb2/a;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2011
    .line 2012
    invoke-static {v1, v7, v5}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2013
    .line 2014
    .line 2015
    move-result-object v5

    .line 2016
    check-cast v5, Lb2/a;

    .line 2017
    .line 2018
    goto :goto_19

    .line 2019
    :cond_52
    sget-object v4, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2020
    .line 2021
    invoke-static {v1, v7, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2022
    .line 2023
    .line 2024
    move-result-object v4

    .line 2025
    check-cast v4, Landroid/app/PendingIntent;

    .line 2026
    .line 2027
    goto :goto_19

    .line 2028
    :cond_53
    invoke-static {v1, v7}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2029
    .line 2030
    .line 2031
    move-result-object v3

    .line 2032
    goto :goto_19

    .line 2033
    :cond_54
    invoke-static {v1, v7}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 2034
    .line 2035
    .line 2036
    move-result v6

    .line 2037
    goto :goto_19

    .line 2038
    :cond_55
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 2039
    .line 2040
    .line 2041
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 2042
    .line 2043
    invoke-direct {v1, v6, v3, v4, v5}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lb2/a;)V

    .line 2044
    .line 2045
    .line 2046
    return-object v1

    .line 2047
    :pswitch_5e
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 2048
    .line 2049
    .line 2050
    move-result v2

    .line 2051
    const/4 v3, 0x0

    .line 2052
    const/4 v4, 0x0

    .line 2053
    :goto_1a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2054
    .line 2055
    .line 2056
    move-result v5

    .line 2057
    if-ge v5, v2, :cond_58

    .line 2058
    .line 2059
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2060
    .line 2061
    .line 2062
    move-result v5

    .line 2063
    int-to-char v6, v5

    .line 2064
    const/4 v7, 0x1

    .line 2065
    if-eq v6, v7, :cond_57

    .line 2066
    .line 2067
    const/4 v7, 0x2

    .line 2068
    if-eq v6, v7, :cond_56

    .line 2069
    .line 2070
    invoke-static {v1, v5}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 2071
    .line 2072
    .line 2073
    goto :goto_1a

    .line 2074
    :cond_56
    invoke-static {v1, v5}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2075
    .line 2076
    .line 2077
    move-result-object v3

    .line 2078
    goto :goto_1a

    .line 2079
    :cond_57
    invoke-static {v1, v5}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 2080
    .line 2081
    .line 2082
    move-result v4

    .line 2083
    goto :goto_1a

    .line 2084
    :cond_58
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 2085
    .line 2086
    .line 2087
    new-instance v1, Lcom/google/android/gms/common/api/Scope;

    .line 2088
    .line 2089
    invoke-direct {v1, v4, v3}, Lcom/google/android/gms/common/api/Scope;-><init>(ILjava/lang/String;)V

    .line 2090
    .line 2091
    .line 2092
    return-object v1

    .line 2093
    :pswitch_5f
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 2094
    .line 2095
    .line 2096
    move-result v2

    .line 2097
    const-wide/16 v3, -0x1

    .line 2098
    .line 2099
    const/4 v5, 0x0

    .line 2100
    const/4 v6, 0x0

    .line 2101
    :goto_1b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2102
    .line 2103
    .line 2104
    move-result v7

    .line 2105
    if-ge v7, v2, :cond_5c

    .line 2106
    .line 2107
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2108
    .line 2109
    .line 2110
    move-result v7

    .line 2111
    int-to-char v8, v7

    .line 2112
    const/4 v9, 0x1

    .line 2113
    if-eq v8, v9, :cond_5b

    .line 2114
    .line 2115
    const/4 v9, 0x2

    .line 2116
    if-eq v8, v9, :cond_5a

    .line 2117
    .line 2118
    const/4 v9, 0x3

    .line 2119
    if-eq v8, v9, :cond_59

    .line 2120
    .line 2121
    invoke-static {v1, v7}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 2122
    .line 2123
    .line 2124
    goto :goto_1b

    .line 2125
    :cond_59
    invoke-static {v1, v7}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 2126
    .line 2127
    .line 2128
    move-result-wide v3

    .line 2129
    goto :goto_1b

    .line 2130
    :cond_5a
    invoke-static {v1, v7}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 2131
    .line 2132
    .line 2133
    move-result v5

    .line 2134
    goto :goto_1b

    .line 2135
    :cond_5b
    invoke-static {v1, v7}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2136
    .line 2137
    .line 2138
    move-result-object v6

    .line 2139
    goto :goto_1b

    .line 2140
    :cond_5c
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 2141
    .line 2142
    .line 2143
    new-instance v1, Lb2/c;

    .line 2144
    .line 2145
    invoke-direct {v1, v3, v4, v6, v5}, Lb2/c;-><init>(JLjava/lang/String;I)V

    .line 2146
    .line 2147
    .line 2148
    return-object v1

    .line 2149
    :pswitch_60
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 2150
    .line 2151
    .line 2152
    move-result v2

    .line 2153
    const/4 v3, 0x0

    .line 2154
    const/4 v4, 0x0

    .line 2155
    move v5, v4

    .line 2156
    move v6, v5

    .line 2157
    move-object v4, v3

    .line 2158
    :goto_1c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2159
    .line 2160
    .line 2161
    move-result v7

    .line 2162
    if-ge v7, v2, :cond_61

    .line 2163
    .line 2164
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2165
    .line 2166
    .line 2167
    move-result v7

    .line 2168
    int-to-char v8, v7

    .line 2169
    const/4 v9, 0x1

    .line 2170
    if-eq v8, v9, :cond_60

    .line 2171
    .line 2172
    const/4 v9, 0x2

    .line 2173
    if-eq v8, v9, :cond_5f

    .line 2174
    .line 2175
    const/4 v9, 0x3

    .line 2176
    if-eq v8, v9, :cond_5e

    .line 2177
    .line 2178
    const/4 v9, 0x4

    .line 2179
    if-eq v8, v9, :cond_5d

    .line 2180
    .line 2181
    invoke-static {v1, v7}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 2182
    .line 2183
    .line 2184
    goto :goto_1c

    .line 2185
    :cond_5d
    invoke-static {v1, v7}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2186
    .line 2187
    .line 2188
    move-result-object v4

    .line 2189
    goto :goto_1c

    .line 2190
    :cond_5e
    sget-object v3, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2191
    .line 2192
    invoke-static {v1, v7, v3}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2193
    .line 2194
    .line 2195
    move-result-object v3

    .line 2196
    check-cast v3, Landroid/app/PendingIntent;

    .line 2197
    .line 2198
    goto :goto_1c

    .line 2199
    :cond_5f
    invoke-static {v1, v7}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 2200
    .line 2201
    .line 2202
    move-result v6

    .line 2203
    goto :goto_1c

    .line 2204
    :cond_60
    invoke-static {v1, v7}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 2205
    .line 2206
    .line 2207
    move-result v5

    .line 2208
    goto :goto_1c

    .line 2209
    :cond_61
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 2210
    .line 2211
    .line 2212
    new-instance v1, Lb2/a;

    .line 2213
    .line 2214
    invoke-direct {v1, v5, v6, v3, v4}, Lb2/a;-><init>(IILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 2215
    .line 2216
    .line 2217
    return-object v1

    .line 2218
    :pswitch_61
    invoke-static {v1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 2219
    .line 2220
    .line 2221
    move-result v2

    .line 2222
    const/4 v3, 0x0

    .line 2223
    const-wide/16 v4, 0x0

    .line 2224
    .line 2225
    const/4 v6, 0x0

    .line 2226
    move-object v9, v3

    .line 2227
    move-object v10, v9

    .line 2228
    move-object v11, v10

    .line 2229
    move-object v12, v11

    .line 2230
    move-object v13, v12

    .line 2231
    move-object v14, v13

    .line 2232
    move-object/from16 v17, v14

    .line 2233
    .line 2234
    move-object/from16 v18, v17

    .line 2235
    .line 2236
    move-object/from16 v19, v18

    .line 2237
    .line 2238
    move-object/from16 v20, v19

    .line 2239
    .line 2240
    move-wide v15, v4

    .line 2241
    move v8, v6

    .line 2242
    :goto_1d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2243
    .line 2244
    .line 2245
    move-result v3

    .line 2246
    if-ge v3, v2, :cond_62

    .line 2247
    .line 2248
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2249
    .line 2250
    .line 2251
    move-result v3

    .line 2252
    int-to-char v4, v3

    .line 2253
    packed-switch v4, :pswitch_data_9

    .line 2254
    .line 2255
    .line 2256
    invoke-static {v1, v3}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 2257
    .line 2258
    .line 2259
    goto :goto_1d

    .line 2260
    :pswitch_62
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2261
    .line 2262
    .line 2263
    move-result-object v3

    .line 2264
    move-object/from16 v20, v3

    .line 2265
    .line 2266
    goto :goto_1d

    .line 2267
    :pswitch_63
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2268
    .line 2269
    .line 2270
    move-result-object v3

    .line 2271
    move-object/from16 v19, v3

    .line 2272
    .line 2273
    goto :goto_1d

    .line 2274
    :pswitch_64
    sget-object v4, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2275
    .line 2276
    invoke-static {v1, v3, v4}, Ld4/a;->h(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 2277
    .line 2278
    .line 2279
    move-result-object v3

    .line 2280
    move-object/from16 v18, v3

    .line 2281
    .line 2282
    goto :goto_1d

    .line 2283
    :pswitch_65
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2284
    .line 2285
    .line 2286
    move-result-object v3

    .line 2287
    move-object/from16 v17, v3

    .line 2288
    .line 2289
    goto :goto_1d

    .line 2290
    :pswitch_66
    invoke-static {v1, v3}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 2291
    .line 2292
    .line 2293
    move-result-wide v3

    .line 2294
    move-wide v15, v3

    .line 2295
    goto :goto_1d

    .line 2296
    :pswitch_67
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2297
    .line 2298
    .line 2299
    move-result-object v3

    .line 2300
    move-object v14, v3

    .line 2301
    goto :goto_1d

    .line 2302
    :pswitch_68
    sget-object v4, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2303
    .line 2304
    invoke-static {v1, v3, v4}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2305
    .line 2306
    .line 2307
    move-result-object v3

    .line 2308
    check-cast v3, Landroid/net/Uri;

    .line 2309
    .line 2310
    move-object v13, v3

    .line 2311
    goto :goto_1d

    .line 2312
    :pswitch_69
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2313
    .line 2314
    .line 2315
    move-result-object v3

    .line 2316
    move-object v12, v3

    .line 2317
    goto :goto_1d

    .line 2318
    :pswitch_6a
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2319
    .line 2320
    .line 2321
    move-result-object v3

    .line 2322
    move-object v11, v3

    .line 2323
    goto :goto_1d

    .line 2324
    :pswitch_6b
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2325
    .line 2326
    .line 2327
    move-result-object v3

    .line 2328
    move-object v10, v3

    .line 2329
    goto :goto_1d

    .line 2330
    :pswitch_6c
    invoke-static {v1, v3}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2331
    .line 2332
    .line 2333
    move-result-object v3

    .line 2334
    move-object v9, v3

    .line 2335
    goto :goto_1d

    .line 2336
    :pswitch_6d
    invoke-static {v1, v3}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 2337
    .line 2338
    .line 2339
    move-result v3

    .line 2340
    move v8, v3

    .line 2341
    goto :goto_1d

    .line 2342
    :cond_62
    invoke-static {v1, v2}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 2343
    .line 2344
    .line 2345
    new-instance v7, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 2346
    .line 2347
    invoke-direct/range {v7 .. v20}, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;JLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V

    .line 2348
    .line 2349
    .line 2350
    return-object v7

    .line 2351
    :pswitch_6e
    new-instance v2, LH/g;

    .line 2352
    .line 2353
    invoke-direct {v2, v1}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;)V

    .line 2354
    .line 2355
    .line 2356
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2357
    .line 2358
    .line 2359
    move-result v1

    .line 2360
    iput v1, v2, LH/g;->k:I

    .line 2361
    .line 2362
    return-object v2

    .line 2363
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6e
        :pswitch_61
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
        :pswitch_46
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_2d
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_1a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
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
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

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
    .line 2439
    .line 2440
    .line 2441
    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_a
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_a
        :pswitch_d
        :pswitch_c
        :pswitch_b
    .end packed-switch

    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    :pswitch_data_3
    .packed-switch 0x1
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
    .end packed-switch

    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    :pswitch_data_4
    .packed-switch 0x1
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_25
        :pswitch_26
    .end packed-switch

    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    :pswitch_data_5
    .packed-switch 0xb
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
    .end packed-switch

    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    :pswitch_data_6
    .packed-switch 0x1
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_37
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
    .end packed-switch

    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    :pswitch_data_7
    .packed-switch 0x1
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
    .end packed-switch

    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    :pswitch_data_8
    .packed-switch 0x1
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
    .end packed-switch

    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    :pswitch_data_9
    .packed-switch 0x1
        :pswitch_6d
        :pswitch_6c
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
        :pswitch_68
        :pswitch_67
        :pswitch_66
        :pswitch_65
        :pswitch_64
        :pswitch_63
        :pswitch_62
    .end packed-switch
.end method

.method public final newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LH/f;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Lq2/f;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Lq2/e;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Lq2/c;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Lcom/google/android/gms/location/LocationResult;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lcom/google/android/gms/location/LocationRequest;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [Lcom/google/android/gms/location/LocationAvailability;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [Lq2/a;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [Lo2/s;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [Lo2/i;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [Lo2/l;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [Lo2/k;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [Lo2/j;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [Ln1/I;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [Ln1/H;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Ln1/l;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Le2/e;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [Le2/d;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [Le2/y;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_11
    new-array p1, p1, [Le2/i;

    .line 61
    .line 62
    return-object p1

    .line 63
    :pswitch_12
    new-array p1, p1, [Le2/o;

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_13
    new-array p1, p1, [Le2/n;

    .line 67
    .line 68
    return-object p1

    .line 69
    :pswitch_14
    new-array p1, p1, [Le2/g;

    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_15
    new-array p1, p1, [Le2/j;

    .line 73
    .line 74
    return-object p1

    .line 75
    :pswitch_16
    new-array p1, p1, [Le2/c;

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_17
    new-array p1, p1, [Lcom/google/android/gms/common/api/Status;

    .line 79
    .line 80
    return-object p1

    .line 81
    :pswitch_18
    new-array p1, p1, [Lcom/google/android/gms/common/api/Scope;

    .line 82
    .line 83
    return-object p1

    .line 84
    :pswitch_19
    new-array p1, p1, [Lb2/c;

    .line 85
    .line 86
    return-object p1

    .line 87
    :pswitch_1a
    new-array p1, p1, [Lb2/a;

    .line 88
    .line 89
    return-object p1

    .line 90
    :pswitch_1b
    new-array p1, p1, [Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 91
    .line 92
    return-object p1

    .line 93
    :pswitch_1c
    new-array p1, p1, [LH/g;

    .line 94
    .line 95
    return-object p1

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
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
