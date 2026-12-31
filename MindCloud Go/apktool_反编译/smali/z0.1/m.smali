.class public final Lz0/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/r;


# static fields
.field public static final p:[I

.field public static final q:Ln0/n;

.field public static final r:Ln0/n;


# instance fields
.field public k:Lv2/a0;

.field public l:Z

.field public m:LL1/g;

.field public n:I

.field public o:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0x15

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lz0/m;->p:[I

    .line 9
    .line 10
    new-instance v0, Ln0/n;

    .line 11
    .line 12
    new-instance v1, Lu3/E;

    .line 13
    .line 14
    const/16 v2, 0xe

    .line 15
    .line 16
    invoke-direct {v1, v2}, Lu3/E;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, v1}, Ln0/n;-><init>(Lu3/E;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lz0/m;->q:Ln0/n;

    .line 23
    .line 24
    new-instance v0, Ln0/n;

    .line 25
    .line 26
    new-instance v1, Lu3/E;

    .line 27
    .line 28
    const/16 v2, 0xf

    .line 29
    .line 30
    invoke-direct {v1, v2}, Lu3/E;-><init>(I)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v0, v1}, Ln0/n;-><init>(Lu3/E;)V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lz0/m;->r:Ln0/n;

    .line 37
    .line 38
    return-void

    :array_0
    .array-data 4
        0x5
        0x4
        0xc
        0x8
        0x3
        0xa
        0x9
        0xb
        0x6
        0x2
        0x0
        0x1
        0x7
        0x10
        0xf
        0xe
        0x11
        0x12
        0x13
        0x14
        0x15
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LL1/g;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lz0/m;->m:LL1/g;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lz0/m;->l:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(ILjava/util/ArrayList;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    goto :goto_0

    .line 7
    :pswitch_1
    new-instance p1, LC0/a;

    .line 8
    .line 9
    invoke-direct {p1, v1}, LC0/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_2
    new-instance p1, LG0/b;

    .line 17
    .line 18
    iget v0, p0, Lz0/m;->o:I

    .line 19
    .line 20
    invoke-direct {p1, v0}, LG0/b;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_3
    new-instance p1, LD0/a;

    .line 28
    .line 29
    invoke-direct {p1, v1, v1}, LD0/a;-><init>(IB)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_4
    new-instance p1, LC0/a;

    .line 37
    .line 38
    invoke-direct {p1, v0}, LC0/a;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_5
    new-instance p1, LD0/a;

    .line 46
    .line 47
    invoke-direct {p1, v0, v1}, LD0/a;-><init>(IB)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_6
    new-instance p1, LB0/d;

    .line 55
    .line 56
    iget-boolean v1, p0, Lz0/m;->l:Z

    .line 57
    .line 58
    xor-int/2addr v0, v1

    .line 59
    iget-object v1, p0, Lz0/m;->m:LL1/g;

    .line 60
    .line 61
    invoke-direct {p1, v0, v1}, LB0/d;-><init>(ILL1/g;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :pswitch_7
    sget-object p1, Lz0/m;->r:Ln0/n;

    .line 69
    .line 70
    new-array v0, v1, [Ljava/lang/Object;

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ln0/n;->b([Ljava/lang/Object;)Lz0/o;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-eqz p1, :cond_0

    .line 77
    .line 78
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    :cond_0
    :goto_0
    return-void

    .line 82
    :pswitch_8
    new-instance p1, LD0/a;

    .line 83
    .line 84
    iget v0, p0, Lz0/m;->n:I

    .line 85
    .line 86
    invoke-direct {p1, v0}, LD0/a;-><init>(I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :pswitch_9
    new-instance p1, Lh1/d;

    .line 94
    .line 95
    invoke-direct {p1}, Lh1/d;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :pswitch_a
    iget-object p1, p0, Lz0/m;->k:Lv2/a0;

    .line 103
    .line 104
    if-nez p1, :cond_1

    .line 105
    .line 106
    sget-object p1, Lv2/I;->l:Lv2/G;

    .line 107
    .line 108
    sget-object p1, Lv2/a0;->o:Lv2/a0;

    .line 109
    .line 110
    iput-object p1, p0, Lz0/m;->k:Lv2/a0;

    .line 111
    .line 112
    :cond_1
    new-instance v2, Lg1/C;

    .line 113
    .line 114
    iget-boolean p1, p0, Lz0/m;->l:Z

    .line 115
    .line 116
    xor-int/lit8 v4, p1, 0x1

    .line 117
    .line 118
    iget-object v5, p0, Lz0/m;->m:LL1/g;

    .line 119
    .line 120
    new-instance v6, LX/E;

    .line 121
    .line 122
    const-wide/16 v7, 0x0

    .line 123
    .line 124
    invoke-direct {v6, v7, v8}, LX/E;-><init>(J)V

    .line 125
    .line 126
    .line 127
    new-instance v7, LB/k;

    .line 128
    .line 129
    iget-object p1, p0, Lz0/m;->k:Lv2/a0;

    .line 130
    .line 131
    invoke-direct {v7, v1, p1}, LB/k;-><init>(ILjava/util/List;)V

    .line 132
    .line 133
    .line 134
    const/4 v3, 0x1

    .line 135
    invoke-direct/range {v2 .. v7}, Lg1/C;-><init>(IILW0/j;LX/E;LB/k;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :pswitch_b
    new-instance p1, Lg1/y;

    .line 143
    .line 144
    invoke-direct {p1}, Lg1/y;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :pswitch_c
    new-instance p1, LU0/d;

    .line 152
    .line 153
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :pswitch_d
    new-instance v2, LT0/o;

    .line 161
    .line 162
    iget-object v3, p0, Lz0/m;->m:LL1/g;

    .line 163
    .line 164
    iget-boolean p1, p0, Lz0/m;->l:Z

    .line 165
    .line 166
    if-eqz p1, :cond_2

    .line 167
    .line 168
    move v4, v1

    .line 169
    goto :goto_1

    .line 170
    :cond_2
    const/16 p1, 0x20

    .line 171
    .line 172
    move v4, p1

    .line 173
    :goto_1
    sget-object p1, Lv2/I;->l:Lv2/G;

    .line 174
    .line 175
    sget-object v7, Lv2/a0;->o:Lv2/a0;

    .line 176
    .line 177
    const/4 v8, 0x0

    .line 178
    const/4 v5, 0x0

    .line 179
    const/4 v6, 0x0

    .line 180
    invoke-direct/range {v2 .. v8}, LT0/o;-><init>(LW0/j;ILX/E;LT0/x;Ljava/util/List;Le0/o;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    new-instance p1, LT0/s;

    .line 187
    .line 188
    iget-object v0, p0, Lz0/m;->m:LL1/g;

    .line 189
    .line 190
    iget-boolean v2, p0, Lz0/m;->l:Z

    .line 191
    .line 192
    if-eqz v2, :cond_3

    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_3
    const/16 v1, 0x10

    .line 196
    .line 197
    :goto_2
    invoke-direct {p1, v0, v1}, LT0/s;-><init>(LW0/j;I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :pswitch_e
    new-instance p1, LS0/d;

    .line 205
    .line 206
    invoke-direct {p1, v1}, LS0/d;-><init>(I)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :pswitch_f
    new-instance p1, LR0/f;

    .line 214
    .line 215
    iget-object v0, p0, Lz0/m;->m:LL1/g;

    .line 216
    .line 217
    iget-boolean v2, p0, Lz0/m;->l:Z

    .line 218
    .line 219
    if-eqz v2, :cond_4

    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_4
    const/4 v1, 0x2

    .line 223
    :goto_3
    invoke-direct {p1, v0, v1}, LR0/f;-><init>(LW0/j;I)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :pswitch_10
    new-instance p1, LF0/b;

    .line 231
    .line 232
    invoke-direct {p1}, LF0/b;-><init>()V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    return-void

    .line 239
    :pswitch_11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    sget-object v0, Lz0/m;->q:Ln0/n;

    .line 248
    .line 249
    invoke-virtual {v0, p1}, Ln0/n;->b([Ljava/lang/Object;)Lz0/o;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    if-eqz p1, :cond_5

    .line 254
    .line 255
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :cond_5
    new-instance p1, LE0/d;

    .line 260
    .line 261
    invoke-direct {p1}, LE0/d;-><init>()V

    .line 262
    .line 263
    .line 264
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :pswitch_12
    new-instance p1, LA0/b;

    .line 269
    .line 270
    invoke-direct {p1}, LA0/b;-><init>()V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    return-void

    .line 277
    :pswitch_13
    new-instance p1, Lg1/d;

    .line 278
    .line 279
    invoke-direct {p1, v1}, Lg1/d;-><init>(I)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    return-void

    .line 286
    :pswitch_14
    new-instance p1, Lg1/c;

    .line 287
    .line 288
    invoke-direct {p1}, Lg1/c;-><init>()V

    .line 289
    .line 290
    .line 291
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    return-void

    .line 295
    :pswitch_15
    new-instance p1, Lg1/a;

    .line 296
    .line 297
    invoke-direct {p1}, Lg1/a;-><init>()V

    .line 298
    .line 299
    .line 300
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    return-void

    .line 304
    nop

    .line 305
    :pswitch_data_0
    .packed-switch 0x0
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
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final declared-synchronized b()[Lz0/o;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 3
    .line 4
    new-instance v1, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lz0/m;->c(Landroid/net/Uri;Ljava/util/Map;)[Lz0/o;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    monitor-exit p0

    .line 14
    return-object v0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw v0
.end method

.method public final declared-synchronized c(Landroid/net/Uri;Ljava/util/Map;)[Lz0/o;
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    .line 4
    sget-object v1, Lz0/m;->p:[I

    .line 5
    .line 6
    const/16 v2, 0x15

    .line 7
    .line 8
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const-string v3, "Content-Type"

    .line 12
    .line 13
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Ljava/util/List;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    const/4 p2, 0x0

    .line 37
    :goto_1
    invoke-static {p2}, La/a;->S(Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    const/4 v4, -0x1

    .line 42
    if-eq p2, v4, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0, p2, v0}, Lz0/m;->a(ILjava/util/ArrayList;)V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_4

    .line 50
    :cond_2
    :goto_2
    invoke-static {p1}, La/a;->T(Landroid/net/Uri;)I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eq p1, v4, :cond_3

    .line 55
    .line 56
    if-eq p1, p2, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0, p1, v0}, Lz0/m;->a(ILjava/util/ArrayList;)V

    .line 59
    .line 60
    .line 61
    :cond_3
    move v4, v3

    .line 62
    :goto_3
    if-ge v4, v2, :cond_5

    .line 63
    .line 64
    aget v5, v1, v4

    .line 65
    .line 66
    if-eq v5, p2, :cond_4

    .line 67
    .line 68
    if-eq v5, p1, :cond_4

    .line 69
    .line 70
    invoke-virtual {p0, v5, v0}, Lz0/m;->a(ILjava/util/ArrayList;)V

    .line 71
    .line 72
    .line 73
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_5
    new-array p1, v3, [Lz0/o;

    .line 77
    .line 78
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    check-cast p1, [Lz0/o;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    .line 84
    monitor-exit p0

    .line 85
    return-object p1

    .line 86
    :goto_4
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    throw p1
.end method
