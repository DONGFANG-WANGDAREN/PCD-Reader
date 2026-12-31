.class public final Lb0/h;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LO/m;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/h;->a:Landroid/content/Context;

    .line 5
    .line 6
    new-instance v0, LO/m;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, v1}, LO/m;-><init>(Landroid/content/Context;B)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lb0/h;->b:LO/m;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Landroid/os/Handler;Lb0/z;Lb0/z;Lb0/z;Lb0/z;)[Lb0/a;
    .locals 10

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lx0/i;

    .line 7
    .line 8
    iget-object v2, p0, Lb0/h;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-direct {v1, v2}, Lx0/i;-><init>(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    iget-object v5, p0, Lb0/h;->b:LO/m;

    .line 14
    .line 15
    iput-object v5, v1, Lx0/i;->c:Lk0/j;

    .line 16
    .line 17
    const-wide/16 v3, 0x1388

    .line 18
    .line 19
    iput-wide v3, v1, Lx0/i;->d:J

    .line 20
    .line 21
    iput-object p1, v1, Lx0/i;->e:Landroid/os/Handler;

    .line 22
    .line 23
    iput-object p2, v1, Lx0/i;->f:Lb0/z;

    .line 24
    .line 25
    const/16 p2, 0x32

    .line 26
    .line 27
    iput p2, v1, Lx0/i;->g:I

    .line 28
    .line 29
    iget-boolean p2, v1, Lx0/i;->b:Z

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    xor-int/2addr p2, v3

    .line 33
    invoke-static {p2}, La/a;->u(Z)V

    .line 34
    .line 35
    .line 36
    iget-object p2, v1, Lx0/i;->e:Landroid/os/Handler;

    .line 37
    .line 38
    const/4 v9, 0x0

    .line 39
    if-nez p2, :cond_0

    .line 40
    .line 41
    iget-object v4, v1, Lx0/i;->f:Lb0/z;

    .line 42
    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    :cond_0
    if-eqz p2, :cond_2

    .line 46
    .line 47
    iget-object p2, v1, Lx0/i;->f:Lb0/z;

    .line 48
    .line 49
    if-eqz p2, :cond_2

    .line 50
    .line 51
    :cond_1
    move p2, v3

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    move p2, v9

    .line 54
    :goto_0
    invoke-static {p2}, La/a;->u(Z)V

    .line 55
    .line 56
    .line 57
    iput-boolean v3, v1, Lx0/i;->b:Z

    .line 58
    .line 59
    new-instance p2, Lx0/k;

    .line 60
    .line 61
    invoke-direct {p2, v1}, Lx0/k;-><init>(Lx0/i;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    new-instance p2, Ld0/C;

    .line 68
    .line 69
    invoke-direct {p2, v2}, Ld0/C;-><init>(Landroid/content/Context;)V

    .line 70
    .line 71
    .line 72
    iget-boolean v1, p2, Ld0/C;->d:Z

    .line 73
    .line 74
    xor-int/2addr v1, v3

    .line 75
    invoke-static {v1}, La/a;->u(Z)V

    .line 76
    .line 77
    .line 78
    iput-boolean v3, p2, Ld0/C;->d:Z

    .line 79
    .line 80
    iget-object v1, p2, Ld0/C;->c:LC1/i;

    .line 81
    .line 82
    if-nez v1, :cond_3

    .line 83
    .line 84
    new-instance v1, LC1/i;

    .line 85
    .line 86
    new-array v4, v9, [LV/n;

    .line 87
    .line 88
    invoke-direct {v1, v4}, LC1/i;-><init>([LV/n;)V

    .line 89
    .line 90
    .line 91
    iput-object v1, p2, Ld0/C;->c:LC1/i;

    .line 92
    .line 93
    :cond_3
    iget-object v1, p2, Ld0/C;->f:Ld0/x;

    .line 94
    .line 95
    if-nez v1, :cond_9

    .line 96
    .line 97
    iget-object v1, p2, Ld0/C;->g:LT2/d;

    .line 98
    .line 99
    if-nez v1, :cond_4

    .line 100
    .line 101
    new-instance v1, LT2/d;

    .line 102
    .line 103
    const/16 v3, 0x1d

    .line 104
    .line 105
    invoke-direct {v1, v2, v3}, LT2/d;-><init>(Landroid/content/Context;I)V

    .line 106
    .line 107
    .line 108
    iput-object v1, p2, Ld0/C;->g:LT2/d;

    .line 109
    .line 110
    :cond_4
    iget-object v1, p2, Ld0/C;->e:Ld0/H;

    .line 111
    .line 112
    if-nez v1, :cond_5

    .line 113
    .line 114
    sget-object v1, Ld0/H;->a:Ld0/H;

    .line 115
    .line 116
    iput-object v1, p2, Ld0/C;->e:Ld0/H;

    .line 117
    .line 118
    :cond_5
    new-instance v1, LB2/b;

    .line 119
    .line 120
    invoke-direct {v1, v2}, LB2/b;-><init>(Landroid/content/Context;)V

    .line 121
    .line 122
    .line 123
    if-eqz v2, :cond_6

    .line 124
    .line 125
    const/4 v3, 0x0

    .line 126
    goto :goto_1

    .line 127
    :cond_6
    iget-object v3, p2, Ld0/C;->b:Ld0/b;

    .line 128
    .line 129
    :goto_1
    iget-object v4, v1, LB2/b;->n:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v4, Landroid/content/Context;

    .line 132
    .line 133
    if-nez v4, :cond_7

    .line 134
    .line 135
    iput-object v3, v1, LB2/b;->o:Ljava/lang/Object;

    .line 136
    .line 137
    :cond_7
    iget-object v3, p2, Ld0/C;->g:LT2/d;

    .line 138
    .line 139
    iput-object v3, v1, LB2/b;->l:Ljava/lang/Object;

    .line 140
    .line 141
    iget-object v6, p2, Ld0/C;->e:Ld0/H;

    .line 142
    .line 143
    iput-object v6, v1, LB2/b;->m:Ljava/lang/Object;

    .line 144
    .line 145
    if-nez v3, :cond_8

    .line 146
    .line 147
    new-instance v3, LT2/d;

    .line 148
    .line 149
    const/16 v6, 0x1d

    .line 150
    .line 151
    invoke-direct {v3, v4, v6}, LT2/d;-><init>(Landroid/content/Context;I)V

    .line 152
    .line 153
    .line 154
    iput-object v3, v1, LB2/b;->l:Ljava/lang/Object;

    .line 155
    .line 156
    :cond_8
    new-instance v3, Ld0/x;

    .line 157
    .line 158
    invoke-direct {v3, v1}, Ld0/x;-><init>(LB2/b;)V

    .line 159
    .line 160
    .line 161
    iput-object v3, p2, Ld0/C;->f:Ld0/x;

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_9
    iget-object v1, p2, Ld0/C;->g:LT2/d;

    .line 165
    .line 166
    if-nez v1, :cond_a

    .line 167
    .line 168
    move v1, v3

    .line 169
    goto :goto_2

    .line 170
    :cond_a
    move v1, v9

    .line 171
    :goto_2
    invoke-static {v1}, La/a;->u(Z)V

    .line 172
    .line 173
    .line 174
    iget-object v1, p2, Ld0/C;->e:Ld0/H;

    .line 175
    .line 176
    if-nez v1, :cond_b

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_b
    move v3, v9

    .line 180
    :goto_3
    invoke-static {v3}, La/a;->u(Z)V

    .line 181
    .line 182
    .line 183
    :goto_4
    new-instance v8, Ld0/G;

    .line 184
    .line 185
    invoke-direct {v8, p2}, Ld0/G;-><init>(Ld0/C;)V

    .line 186
    .line 187
    .line 188
    new-instance v3, Ld0/I;

    .line 189
    .line 190
    iget-object v4, p0, Lb0/h;->a:Landroid/content/Context;

    .line 191
    .line 192
    move-object v6, p1

    .line 193
    move-object v7, p3

    .line 194
    invoke-direct/range {v3 .. v8}, Ld0/I;-><init>(Landroid/content/Context;Lk0/j;Landroid/os/Handler;Lb0/z;Ld0/G;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    invoke-virtual {v6}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    new-instance p2, Lt0/e;

    .line 205
    .line 206
    invoke-direct {p2, p4, p1}, Lt0/e;-><init>(Lb0/z;Landroid/os/Looper;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    invoke-virtual {v6}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    new-instance p2, Ll0/b;

    .line 217
    .line 218
    invoke-direct {p2, p5, p1}, Ll0/b;-><init>(Lb0/z;Landroid/os/Looper;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    new-instance p2, Ll0/b;

    .line 225
    .line 226
    invoke-direct {p2, p5, p1}, Ll0/b;-><init>(Lb0/z;Landroid/os/Looper;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    new-instance p1, Ly0/a;

    .line 233
    .line 234
    invoke-direct {p1}, Ly0/a;-><init>()V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    new-instance p1, Lj0/g;

    .line 241
    .line 242
    new-instance p2, LO/m;

    .line 243
    .line 244
    const/4 p3, 0x1

    .line 245
    invoke-direct {p2, v2, p3}, LO/m;-><init>(Landroid/content/Context;I)V

    .line 246
    .line 247
    .line 248
    invoke-direct {p1, p2}, Lj0/g;-><init>(LO/m;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    new-array p1, v9, [Lb0/a;

    .line 255
    .line 256
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    check-cast p1, [Lb0/a;

    .line 261
    .line 262
    return-object p1
.end method
