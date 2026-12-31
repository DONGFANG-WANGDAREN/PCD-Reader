.class public final Lq2/i;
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
    iput p1, p0, Lq2/i;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Lq2/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    move v3, v2

    .line 13
    move-object v2, v1

    .line 14
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-ge v4, v0, :cond_3

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    int-to-char v5, v4

    .line 25
    const/4 v6, 0x1

    .line 26
    if-eq v5, v6, :cond_2

    .line 27
    .line 28
    const/4 v6, 0x2

    .line 29
    if-eq v5, v6, :cond_1

    .line 30
    .line 31
    const/4 v6, 0x3

    .line 32
    if-eq v5, v6, :cond_0

    .line 33
    .line 34
    invoke-static {p1, v4}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    sget-object v2, Le2/o;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 39
    .line 40
    invoke-static {p1, v4, v2}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Le2/o;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    sget-object v1, Lb2/a;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 48
    .line 49
    invoke-static {p1, v4, v1}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Lb2/a;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-static {p1, v4}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-static {p1, v0}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 62
    .line 63
    .line 64
    new-instance p1, Ls2/f;

    .line 65
    .line 66
    invoke-direct {p1, v3, v1, v2}, Ls2/f;-><init>(ILb2/a;Le2/o;)V

    .line 67
    .line 68
    .line 69
    return-object p1

    .line 70
    :pswitch_0
    invoke-static {p1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    const/4 v1, 0x0

    .line 75
    move-object v2, v1

    .line 76
    move-object v3, v2

    .line 77
    :goto_1
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-ge v4, v0, :cond_7

    .line 82
    .line 83
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    int-to-char v5, v4

    .line 88
    const/4 v6, 0x1

    .line 89
    if-eq v5, v6, :cond_5

    .line 90
    .line 91
    const/4 v6, 0x2

    .line 92
    if-eq v5, v6, :cond_4

    .line 93
    .line 94
    invoke-static {p1, v4}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_4
    invoke-static {p1, v4}, Ld4/a;->f(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    goto :goto_1

    .line 103
    :cond_5
    invoke-static {p1, v4}, Ld4/a;->J(Landroid/os/Parcel;I)I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-nez v2, :cond_6

    .line 112
    .line 113
    move-object v2, v1

    .line 114
    goto :goto_1

    .line 115
    :cond_6
    invoke-virtual {p1}, Landroid/os/Parcel;->createStringArrayList()Ljava/util/ArrayList;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    add-int/2addr v4, v2

    .line 120
    invoke-virtual {p1, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 121
    .line 122
    .line 123
    move-object v2, v5

    .line 124
    goto :goto_1

    .line 125
    :cond_7
    invoke-static {p1, v0}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 126
    .line 127
    .line 128
    new-instance p1, Ls2/e;

    .line 129
    .line 130
    invoke-direct {p1, v3, v2}, Ls2/e;-><init>(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 131
    .line 132
    .line 133
    return-object p1

    .line 134
    :pswitch_1
    invoke-static {p1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    const/4 v1, 0x0

    .line 139
    const/4 v2, 0x0

    .line 140
    move v3, v2

    .line 141
    :goto_2
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    if-ge v4, v0, :cond_b

    .line 146
    .line 147
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    int-to-char v5, v4

    .line 152
    const/4 v6, 0x1

    .line 153
    if-eq v5, v6, :cond_a

    .line 154
    .line 155
    const/4 v6, 0x2

    .line 156
    if-eq v5, v6, :cond_9

    .line 157
    .line 158
    const/4 v6, 0x3

    .line 159
    if-eq v5, v6, :cond_8

    .line 160
    .line 161
    invoke-static {p1, v4}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_8
    sget-object v1, Landroid/content/Intent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 166
    .line 167
    invoke-static {p1, v4, v1}, Ld4/a;->e(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    check-cast v1, Landroid/content/Intent;

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_9
    invoke-static {p1, v4}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    goto :goto_2

    .line 179
    :cond_a
    invoke-static {p1, v4}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    goto :goto_2

    .line 184
    :cond_b
    invoke-static {p1, v0}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 185
    .line 186
    .line 187
    new-instance p1, Ls2/b;

    .line 188
    .line 189
    invoke-direct {p1, v2, v3, v1}, Ls2/b;-><init>(IILandroid/content/Intent;)V

    .line 190
    .line 191
    .line 192
    return-object p1

    .line 193
    :pswitch_2
    new-instance v0, Landroidx/versionedparcelable/ParcelImpl;

    .line 194
    .line 195
    invoke-direct {v0, p1}, Landroidx/versionedparcelable/ParcelImpl;-><init>(Landroid/os/Parcel;)V

    .line 196
    .line 197
    .line 198
    return-object v0

    .line 199
    :pswitch_3
    invoke-static {p1}, Ld4/a;->V(Landroid/os/Parcel;)I

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    const-wide/16 v1, -0x1

    .line 204
    .line 205
    const/4 v3, 0x1

    .line 206
    move-wide v7, v1

    .line 207
    move-wide v9, v7

    .line 208
    move v5, v3

    .line 209
    move v6, v5

    .line 210
    :goto_3
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    if-ge v1, v0, :cond_10

    .line 215
    .line 216
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    int-to-char v2, v1

    .line 221
    if-eq v2, v3, :cond_f

    .line 222
    .line 223
    const/4 v4, 0x2

    .line 224
    if-eq v2, v4, :cond_e

    .line 225
    .line 226
    const/4 v4, 0x3

    .line 227
    if-eq v2, v4, :cond_d

    .line 228
    .line 229
    const/4 v4, 0x4

    .line 230
    if-eq v2, v4, :cond_c

    .line 231
    .line 232
    invoke-static {p1, v1}, Ld4/a;->R(Landroid/os/Parcel;I)V

    .line 233
    .line 234
    .line 235
    goto :goto_3

    .line 236
    :cond_c
    invoke-static {p1, v1}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 237
    .line 238
    .line 239
    move-result-wide v1

    .line 240
    move-wide v9, v1

    .line 241
    goto :goto_3

    .line 242
    :cond_d
    invoke-static {p1, v1}, Ld4/a;->I(Landroid/os/Parcel;I)J

    .line 243
    .line 244
    .line 245
    move-result-wide v1

    .line 246
    move-wide v7, v1

    .line 247
    goto :goto_3

    .line 248
    :cond_e
    invoke-static {p1, v1}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 249
    .line 250
    .line 251
    move-result v6

    .line 252
    goto :goto_3

    .line 253
    :cond_f
    invoke-static {p1, v1}, Ld4/a;->H(Landroid/os/Parcel;I)I

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    goto :goto_3

    .line 258
    :cond_10
    invoke-static {p1, v0}, Ld4/a;->o(Landroid/os/Parcel;I)V

    .line 259
    .line 260
    .line 261
    new-instance v4, Lq2/h;

    .line 262
    .line 263
    invoke-direct/range {v4 .. v10}, Lq2/h;-><init>(IIJJ)V

    .line 264
    .line 265
    .line 266
    return-object v4

    .line 267
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lq2/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Ls2/f;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Ls2/e;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Ls2/b;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Landroidx/versionedparcelable/ParcelImpl;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lq2/h;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
