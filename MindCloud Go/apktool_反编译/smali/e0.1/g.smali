.class public final Le0/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv0/i;
.implements Lr0/a0;


# instance fields
.field public final synthetic k:I

.field public final l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Le0/g;->k:I

    iput-object p2, p0, Le0/g;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final b(Lv0/k;JJZ)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    .line 1
    iget-object v0, p0, Le0/g;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ln0/s;

    .line 4
    .line 5
    iget-object v1, v0, Ln0/s;->l:Landroid/os/Handler;

    .line 6
    .line 7
    new-instance v2, Ln0/p;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-direct {v2, v0, v3}, Ln0/p;-><init>(Ln0/s;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public c(LG3/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, Le0/g;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ln0/s;

    .line 4
    .line 5
    instance-of v1, p1, Ln0/u;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-boolean v1, v0, Ln0/s;->F:Z

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Ln0/s;->e(Ln0/s;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iput-object p1, v0, Ln0/s;->v:LG3/c;

    .line 18
    .line 19
    return-void
.end method

.method public final d(Lv0/k;JJLjava/io/IOException;I)Lh1/e;
    .locals 13

    .line 1
    move-object/from16 v0, p6

    .line 2
    .line 3
    iget v1, p0, Le0/g;->k:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Le0/g;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Le0/d;

    .line 11
    .line 12
    iget-object p1, p1, Le0/d;->k:Le0/h;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Le0/h;->A(Ljava/io/IOException;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Lv0/n;->o:Lh1/e;

    .line 18
    .line 19
    return-object p1

    .line 20
    :pswitch_0
    check-cast p1, Ln0/f;

    .line 21
    .line 22
    iget-object v1, p0, Le0/g;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Ln0/s;

    .line 25
    .line 26
    iget-boolean v2, v1, Ln0/s;->C:Z

    .line 27
    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    iput-object v0, v1, Ln0/s;->u:Ljava/io/IOException;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    instance-of v2, v2, Ljava/net/BindException;

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    iget p1, v1, Ln0/s;->E:I

    .line 42
    .line 43
    add-int/lit8 v0, p1, 0x1

    .line 44
    .line 45
    iput v0, v1, Ln0/s;->E:I

    .line 46
    .line 47
    const/4 v0, 0x3

    .line 48
    if-ge p1, v0, :cond_2

    .line 49
    .line 50
    sget-object p1, Lv0/n;->n:Lh1/e;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance v2, LG3/c;

    .line 54
    .line 55
    iget-object p1, p1, Ln0/f;->l:Ln0/w;

    .line 56
    .line 57
    iget-object p1, p1, Ln0/w;->b:Landroid/net/Uri;

    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {v2, p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    iput-object v2, v1, Ln0/s;->v:LG3/c;

    .line 67
    .line 68
    :cond_2
    :goto_0
    sget-object p1, Lv0/n;->o:Lh1/e;

    .line 69
    .line 70
    :goto_1
    return-object p1

    .line 71
    :pswitch_1
    check-cast p1, Lv0/q;

    .line 72
    .line 73
    iget-object v1, p0, Le0/g;->l:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, Le0/h;

    .line 76
    .line 77
    iget-object v2, v1, Le0/h;->A:Lg0/e;

    .line 78
    .line 79
    new-instance v3, Lr0/t;

    .line 80
    .line 81
    iget-wide v4, p1, Lv0/q;->k:J

    .line 82
    .line 83
    iget-object v4, p1, Lv0/q;->l:LZ/k;

    .line 84
    .line 85
    iget-object v5, p1, Lv0/q;->n:LZ/y;

    .line 86
    .line 87
    iget-object v6, v5, LZ/y;->m:Landroid/net/Uri;

    .line 88
    .line 89
    move-object v7, v6

    .line 90
    iget-object v6, v5, LZ/y;->n:Ljava/util/Map;

    .line 91
    .line 92
    iget-wide v11, v5, LZ/y;->l:J

    .line 93
    .line 94
    move-wide/from16 v9, p4

    .line 95
    .line 96
    move-object v5, v7

    .line 97
    move-wide v7, p2

    .line 98
    invoke-direct/range {v3 .. v12}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 99
    .line 100
    .line 101
    iget p1, p1, Lv0/q;->m:I

    .line 102
    .line 103
    const/4 v4, 0x1

    .line 104
    invoke-virtual {v2, v3, p1, v0, v4}, Lg0/e;->g(Lr0/t;ILjava/io/IOException;Z)V

    .line 105
    .line 106
    .line 107
    iget-object p1, v1, Le0/h;->w:Ln0/K;

    .line 108
    .line 109
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, v0}, Le0/h;->A(Ljava/io/IOException;)V

    .line 113
    .line 114
    .line 115
    sget-object p1, Lv0/n;->o:Lh1/e;

    .line 116
    .line 117
    return-object p1

    .line 118
    nop

    .line 119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f(JLv2/I;)V
    .locals 11

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p3}, Ljava/util/AbstractCollection;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    move v2, v1

    .line 12
    :goto_0
    invoke-virtual {p3}, Ljava/util/AbstractCollection;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_0

    .line 17
    .line 18
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Ln0/D;

    .line 23
    .line 24
    iget-object v3, v3, Ln0/D;->c:Landroid/net/Uri;

    .line 25
    .line 26
    invoke-virtual {v3}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v2, v1

    .line 40
    :goto_1
    iget-object v3, p0, Le0/g;->l:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v3, Ln0/s;

    .line 43
    .line 44
    iget-object v3, v3, Ln0/s;->p:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    if-ge v2, v3, :cond_2

    .line 56
    .line 57
    iget-object v3, p0, Le0/g;->l:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v3, Ln0/s;

    .line 60
    .line 61
    iget-object v3, v3, Ln0/s;->p:Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    check-cast v3, Ln0/q;

    .line 68
    .line 69
    iget-object v3, v3, Ln0/q;->b:Ln0/f;

    .line 70
    .line 71
    iget-object v3, v3, Ln0/f;->l:Ln0/w;

    .line 72
    .line 73
    iget-object v3, v3, Ln0/w;->b:Landroid/net/Uri;

    .line 74
    .line 75
    invoke-virtual {v3}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_1

    .line 84
    .line 85
    iget-object v3, p0, Le0/g;->l:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v3, Ln0/s;

    .line 88
    .line 89
    iget-object v3, v3, Ln0/s;->q:Lg3/n;

    .line 90
    .line 91
    iget-object v3, v3, Lg3/n;->l:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v3, Ln0/v;

    .line 94
    .line 95
    iput-boolean v1, v3, Ln0/v;->w:Z

    .line 96
    .line 97
    invoke-virtual {v3}, Ln0/v;->x()V

    .line 98
    .line 99
    .line 100
    iget-object v3, p0, Le0/g;->l:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v3, Ln0/s;

    .line 103
    .line 104
    invoke-virtual {v3}, Ln0/s;->f()Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_1

    .line 109
    .line 110
    iget-object v3, p0, Le0/g;->l:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v3, Ln0/s;

    .line 113
    .line 114
    const/4 v6, 0x1

    .line 115
    iput-boolean v6, v3, Ln0/s;->A:Z

    .line 116
    .line 117
    iput-wide v4, v3, Ln0/s;->x:J

    .line 118
    .line 119
    iput-wide v4, v3, Ln0/s;->w:J

    .line 120
    .line 121
    iput-wide v4, v3, Ln0/s;->y:J

    .line 122
    .line 123
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_2
    move v0, v1

    .line 127
    :goto_2
    invoke-virtual {p3}, Ljava/util/AbstractCollection;->size()I

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-ge v0, v2, :cond_9

    .line 132
    .line 133
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    check-cast v2, Ln0/D;

    .line 138
    .line 139
    iget-object v3, p0, Le0/g;->l:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v3, Ln0/s;

    .line 142
    .line 143
    iget-object v6, v2, Ln0/D;->c:Landroid/net/Uri;

    .line 144
    .line 145
    iget-object v3, v3, Ln0/s;->o:Ljava/util/ArrayList;

    .line 146
    .line 147
    move v7, v1

    .line 148
    :goto_3
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 149
    .line 150
    .line 151
    move-result v8

    .line 152
    if-ge v7, v8, :cond_4

    .line 153
    .line 154
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    check-cast v8, Ln0/r;

    .line 159
    .line 160
    iget-boolean v8, v8, Ln0/r;->d:Z

    .line 161
    .line 162
    if-nez v8, :cond_3

    .line 163
    .line 164
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    check-cast v8, Ln0/r;

    .line 169
    .line 170
    iget-object v8, v8, Ln0/r;->a:Ln0/q;

    .line 171
    .line 172
    iget-object v9, v8, Ln0/q;->b:Ln0/f;

    .line 173
    .line 174
    iget-object v9, v9, Ln0/f;->l:Ln0/w;

    .line 175
    .line 176
    iget-object v9, v9, Ln0/w;->b:Landroid/net/Uri;

    .line 177
    .line 178
    invoke-virtual {v9, v6}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v9

    .line 182
    if-eqz v9, :cond_3

    .line 183
    .line 184
    iget-object v3, v8, Ln0/q;->b:Ln0/f;

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_4
    const/4 v3, 0x0

    .line 191
    :goto_4
    if-nez v3, :cond_5

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_5
    iget-wide v6, v2, Ln0/D;->a:J

    .line 195
    .line 196
    cmp-long v8, v6, v4

    .line 197
    .line 198
    if-eqz v8, :cond_6

    .line 199
    .line 200
    iget-object v8, v3, Ln0/f;->r:Ln0/g;

    .line 201
    .line 202
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    iget-boolean v8, v8, Ln0/g;->h:Z

    .line 206
    .line 207
    if-nez v8, :cond_6

    .line 208
    .line 209
    iget-object v8, v3, Ln0/f;->r:Ln0/g;

    .line 210
    .line 211
    iput-wide v6, v8, Ln0/g;->i:J

    .line 212
    .line 213
    :cond_6
    iget v6, v2, Ln0/D;->b:I

    .line 214
    .line 215
    iget-object v7, v3, Ln0/f;->r:Ln0/g;

    .line 216
    .line 217
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    iget-boolean v7, v7, Ln0/g;->h:Z

    .line 221
    .line 222
    if-nez v7, :cond_7

    .line 223
    .line 224
    iget-object v7, v3, Ln0/f;->r:Ln0/g;

    .line 225
    .line 226
    iput v6, v7, Ln0/g;->j:I

    .line 227
    .line 228
    :cond_7
    iget-object v6, p0, Le0/g;->l:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast v6, Ln0/s;

    .line 231
    .line 232
    invoke-virtual {v6}, Ln0/s;->f()Z

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    if-eqz v6, :cond_8

    .line 237
    .line 238
    iget-object v6, p0, Le0/g;->l:Ljava/lang/Object;

    .line 239
    .line 240
    check-cast v6, Ln0/s;

    .line 241
    .line 242
    iget-wide v7, v6, Ln0/s;->x:J

    .line 243
    .line 244
    iget-wide v9, v6, Ln0/s;->w:J

    .line 245
    .line 246
    cmp-long v6, v7, v9

    .line 247
    .line 248
    if-nez v6, :cond_8

    .line 249
    .line 250
    iget-wide v6, v2, Ln0/D;->a:J

    .line 251
    .line 252
    iput-wide p1, v3, Ln0/f;->u:J

    .line 253
    .line 254
    iput-wide v6, v3, Ln0/f;->v:J

    .line 255
    .line 256
    :cond_8
    :goto_5
    add-int/lit8 v0, v0, 0x1

    .line 257
    .line 258
    goto/16 :goto_2

    .line 259
    .line 260
    :cond_9
    iget-object p1, p0, Le0/g;->l:Ljava/lang/Object;

    .line 261
    .line 262
    check-cast p1, Ln0/s;

    .line 263
    .line 264
    invoke-virtual {p1}, Ln0/s;->f()Z

    .line 265
    .line 266
    .line 267
    move-result p1

    .line 268
    if-eqz p1, :cond_b

    .line 269
    .line 270
    iget-object p1, p0, Le0/g;->l:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast p1, Ln0/s;

    .line 273
    .line 274
    iget-wide p2, p1, Ln0/s;->x:J

    .line 275
    .line 276
    iget-wide v0, p1, Ln0/s;->w:J

    .line 277
    .line 278
    cmp-long p2, p2, v0

    .line 279
    .line 280
    if-nez p2, :cond_a

    .line 281
    .line 282
    iput-wide v4, p1, Ln0/s;->x:J

    .line 283
    .line 284
    iput-wide v4, p1, Ln0/s;->w:J

    .line 285
    .line 286
    return-void

    .line 287
    :cond_a
    iput-wide v4, p1, Ln0/s;->x:J

    .line 288
    .line 289
    invoke-virtual {p1, v0, v1}, Ln0/s;->t(J)J

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :cond_b
    iget-object p1, p0, Le0/g;->l:Ljava/lang/Object;

    .line 294
    .line 295
    check-cast p1, Ln0/s;

    .line 296
    .line 297
    iget-wide p2, p1, Ln0/s;->y:J

    .line 298
    .line 299
    cmp-long v0, p2, v4

    .line 300
    .line 301
    if-eqz v0, :cond_c

    .line 302
    .line 303
    iget-boolean v0, p1, Ln0/s;->F:Z

    .line 304
    .line 305
    if-eqz v0, :cond_c

    .line 306
    .line 307
    invoke-virtual {p1, p2, p3}, Ln0/s;->t(J)J

    .line 308
    .line 309
    .line 310
    iget-object p1, p0, Le0/g;->l:Ljava/lang/Object;

    .line 311
    .line 312
    check-cast p1, Ln0/s;

    .line 313
    .line 314
    iput-wide v4, p1, Ln0/s;->y:J

    .line 315
    .line 316
    :cond_c
    return-void
.end method

.method public final g(Lv0/k;JJZ)V
    .locals 6

    .line 1
    iget p6, p0, Le0/g;->k:I

    .line 2
    .line 3
    packed-switch p6, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    check-cast p1, Ln0/f;

    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_1
    move-object v1, p1

    .line 11
    check-cast v1, Lv0/q;

    .line 12
    .line 13
    iget-object p1, p0, Le0/g;->l:Ljava/lang/Object;

    .line 14
    .line 15
    move-object v0, p1

    .line 16
    check-cast v0, Le0/h;

    .line 17
    .line 18
    move-wide v2, p2

    .line 19
    move-wide v4, p4

    .line 20
    invoke-virtual/range {v0 .. v5}, Le0/h;->z(Lv0/q;JJ)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public h(Ljava/lang/String;Ljava/io/IOException;)V
    .locals 2

    .line 1
    iget-object v0, p0, Le0/g;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ln0/s;

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    new-instance p2, Ljava/io/IOException;

    .line 8
    .line 9
    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v1, Ljava/io/IOException;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    move-object p2, v1

    .line 19
    :goto_0
    iput-object p2, v0, Ln0/s;->u:Ljava/io/IOException;

    .line 20
    .line 21
    return-void
.end method

.method public final w(Lv0/k;JJ)V
    .locals 11

    .line 1
    iget v0, p0, Le0/g;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Le0/g;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Le0/d;

    .line 9
    .line 10
    sget-object p2, Lw0/b;->b:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter p2

    .line 13
    :try_start_0
    sget-boolean p3, Lw0/b;->c:Z

    .line 14
    .line 15
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-nez p3, :cond_0

    .line 17
    .line 18
    new-instance p2, Ljava/io/IOException;

    .line 19
    .line 20
    new-instance p3, Ljava/util/ConcurrentModificationException;

    .line 21
    .line 22
    invoke-direct {p3}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-direct {p2, p3}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p1, Le0/d;->k:Le0/h;

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Le0/h;->A(Ljava/io/IOException;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {p1}, Le0/d;->b()V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    move-object p1, v0

    .line 40
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    throw p1

    .line 42
    :pswitch_0
    check-cast p1, Ln0/f;

    .line 43
    .line 44
    iget-object p2, p0, Le0/g;->l:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p2, Ln0/s;

    .line 47
    .line 48
    invoke-virtual {p2}, Ln0/s;->q()J

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    iget-object p3, p2, Ln0/s;->o:Ljava/util/ArrayList;

    .line 53
    .line 54
    const-wide/16 v2, 0x0

    .line 55
    .line 56
    cmp-long v0, v0, v2

    .line 57
    .line 58
    if-nez v0, :cond_1

    .line 59
    .line 60
    iget-boolean p1, p2, Ln0/s;->F:Z

    .line 61
    .line 62
    if-nez p1, :cond_4

    .line 63
    .line 64
    invoke-static {p2}, Ln0/s;->e(Ln0/s;)V

    .line 65
    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_1
    const/4 v0, 0x0

    .line 69
    :goto_1
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-ge v0, v1, :cond_3

    .line 74
    .line 75
    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, Ln0/r;

    .line 80
    .line 81
    iget-object v2, v1, Ln0/r;->a:Ln0/q;

    .line 82
    .line 83
    iget-object v2, v2, Ln0/q;->b:Ln0/f;

    .line 84
    .line 85
    if-ne v2, p1, :cond_2

    .line 86
    .line 87
    invoke-virtual {v1}, Ln0/r;->a()V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    :goto_2
    iget-object p1, p2, Ln0/s;->n:Ln0/m;

    .line 95
    .line 96
    const/4 p2, 0x1

    .line 97
    iput p2, p1, Ln0/m;->y:I

    .line 98
    .line 99
    :cond_4
    :goto_3
    return-void

    .line 100
    :pswitch_1
    check-cast p1, Lv0/q;

    .line 101
    .line 102
    iget-object v0, p0, Le0/g;->l:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Le0/h;

    .line 105
    .line 106
    new-instance v1, Lr0/t;

    .line 107
    .line 108
    iget-wide v2, p1, Lv0/q;->k:J

    .line 109
    .line 110
    iget-object v2, p1, Lv0/q;->l:LZ/k;

    .line 111
    .line 112
    iget-object v3, p1, Lv0/q;->n:LZ/y;

    .line 113
    .line 114
    iget-object v4, v3, LZ/y;->m:Landroid/net/Uri;

    .line 115
    .line 116
    move-object v5, v4

    .line 117
    iget-object v4, v3, LZ/y;->n:Ljava/util/Map;

    .line 118
    .line 119
    iget-wide v9, v3, LZ/y;->l:J

    .line 120
    .line 121
    move-wide v7, p4

    .line 122
    move-object v3, v5

    .line 123
    move-wide v5, p2

    .line 124
    invoke-direct/range {v1 .. v10}, Lr0/t;-><init>(LZ/k;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 125
    .line 126
    .line 127
    iget-object v2, v0, Le0/h;->w:Ln0/K;

    .line 128
    .line 129
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    iget-object v2, v0, Le0/h;->A:Lg0/e;

    .line 133
    .line 134
    iget v3, p1, Lv0/q;->m:I

    .line 135
    .line 136
    invoke-virtual {v2, v1, v3}, Lg0/e;->d(Lr0/t;I)V

    .line 137
    .line 138
    .line 139
    iget-object p1, p1, Lv0/q;->p:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast p1, Ljava/lang/Long;

    .line 142
    .line 143
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 144
    .line 145
    .line 146
    move-result-wide v1

    .line 147
    sub-long/2addr v1, p2

    .line 148
    iput-wide v1, v0, Le0/h;->U:J

    .line 149
    .line 150
    const/4 p1, 0x1

    .line 151
    invoke-virtual {v0, p1}, Le0/h;->B(Z)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
