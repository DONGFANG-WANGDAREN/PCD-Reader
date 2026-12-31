.class public LS/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;
.implements Landroid/content/DialogInterface$OnDismissListener;
.implements Landroid/content/ComponentCallbacks;
.implements Landroid/view/View$OnCreateContextMenuListener;
.implements Landroidx/lifecycle/q;
.implements Lo1/d;


# static fields
.field public static final y:Ljava/lang/Object;


# instance fields
.field public final k:I

.field public final l:Ljava/lang/String;

.field public final m:LS/i;

.field public final n:Z

.field public o:LB2/b;

.field public final p:Landroidx/lifecycle/k;

.field public q:Landroidx/lifecycle/s;

.field public r:Lh0/f;

.field public final s:Ljava/util/ArrayList;

.field public final t:LC1/l;

.field public final u:LS/c;

.field public v:I

.field public w:Z

.field public x:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LS/d;->y:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, LS/d;->k:I

    .line 6
    .line 7
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LS/d;->l:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v0, LS/i;

    .line 18
    .line 19
    invoke-direct {v0}, LS/i;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, LS/d;->m:LS/i;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, LS/d;->n:Z

    .line 26
    .line 27
    new-instance v0, LS/a;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-direct {v0, p0, v1}, LS/a;-><init>(LS/d;I)V

    .line 31
    .line 32
    .line 33
    sget-object v0, Landroidx/lifecycle/k;->o:Landroidx/lifecycle/k;

    .line 34
    .line 35
    iput-object v0, p0, LS/d;->p:Landroidx/lifecycle/k;

    .line 36
    .line 37
    new-instance v0, Landroidx/lifecycle/u;

    .line 38
    .line 39
    invoke-direct {v0}, Landroidx/lifecycle/u;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 45
    .line 46
    .line 47
    new-instance v0, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, LS/d;->s:Ljava/util/ArrayList;

    .line 53
    .line 54
    new-instance v0, LC1/l;

    .line 55
    .line 56
    const/16 v1, 0x10

    .line 57
    .line 58
    invoke-direct {v0, v1, p0}, LC1/l;-><init>(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, LS/d;->t:LC1/l;

    .line 62
    .line 63
    new-instance v0, Landroidx/lifecycle/s;

    .line 64
    .line 65
    invoke-direct {v0, p0}, Landroidx/lifecycle/s;-><init>(Landroidx/lifecycle/q;)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, LS/d;->q:Landroidx/lifecycle/s;

    .line 69
    .line 70
    new-instance v0, Lh0/f;

    .line 71
    .line 72
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object p0, v0, Lh0/f;->l:Ljava/lang/Object;

    .line 76
    .line 77
    new-instance v1, Lk/I0;

    .line 78
    .line 79
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 80
    .line 81
    .line 82
    new-instance v2, Lm/f;

    .line 83
    .line 84
    invoke-direct {v2}, Lm/f;-><init>()V

    .line 85
    .line 86
    .line 87
    iput-object v2, v1, Lk/I0;->c:Ljava/lang/Object;

    .line 88
    .line 89
    iput-object v1, v0, Lh0/f;->m:Ljava/lang/Object;

    .line 90
    .line 91
    iput-object v0, p0, LS/d;->r:Lh0/f;

    .line 92
    .line 93
    iget-object v0, p0, LS/d;->s:Ljava/util/ArrayList;

    .line 94
    .line 95
    iget-object v1, p0, LS/d;->t:LC1/l;

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-nez v2, :cond_d

    .line 102
    .line 103
    iget v2, p0, LS/d;->k:I

    .line 104
    .line 105
    if-ltz v2, :cond_c

    .line 106
    .line 107
    iget-object v0, v1, LC1/l;->l:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v0, LS/d;

    .line 110
    .line 111
    iget-object v1, v0, LS/d;->r:Lh0/f;

    .line 112
    .line 113
    invoke-virtual {v1}, Lh0/f;->d()V

    .line 114
    .line 115
    .line 116
    iget-object v1, v0, LS/d;->q:Landroidx/lifecycle/s;

    .line 117
    .line 118
    iget-object v1, v1, Landroidx/lifecycle/s;->c:Landroidx/lifecycle/k;

    .line 119
    .line 120
    sget-object v2, Landroidx/lifecycle/k;->l:Landroidx/lifecycle/k;

    .line 121
    .line 122
    if-eq v1, v2, :cond_1

    .line 123
    .line 124
    sget-object v2, Landroidx/lifecycle/k;->m:Landroidx/lifecycle/k;

    .line 125
    .line 126
    if-ne v1, v2, :cond_0

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 130
    .line 131
    const-string v1, "Failed requirement."

    .line 132
    .line 133
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw v0

    .line 137
    :cond_1
    :goto_0
    iget-object v1, v0, LS/d;->r:Lh0/f;

    .line 138
    .line 139
    iget-object v1, v1, Lh0/f;->m:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v1, Lk/I0;

    .line 142
    .line 143
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    iget-object v1, v1, Lk/I0;->c:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v1, Lm/f;

    .line 149
    .line 150
    invoke-virtual {v1}, Lm/f;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    :cond_2
    move-object v2, v1

    .line 155
    check-cast v2, Lm/b;

    .line 156
    .line 157
    invoke-virtual {v2}, Lm/b;->hasNext()Z

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    const/4 v4, 0x0

    .line 162
    const-string v5, "androidx.lifecycle.internal.SavedStateHandlesProvider"

    .line 163
    .line 164
    if-eqz v3, :cond_3

    .line 165
    .line 166
    invoke-virtual {v2}, Lm/b;->next()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    check-cast v2, Ljava/util/Map$Entry;

    .line 171
    .line 172
    const-string v3, "components"

    .line 173
    .line 174
    invoke-static {v2, v3}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    check-cast v3, Ljava/lang/String;

    .line 182
    .line 183
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    check-cast v2, Landroidx/lifecycle/B;

    .line 188
    .line 189
    invoke-static {v3, v5}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-eqz v3, :cond_2

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_3
    move-object v2, v4

    .line 197
    :goto_1
    if-nez v2, :cond_7

    .line 198
    .line 199
    new-instance v1, Landroidx/lifecycle/B;

    .line 200
    .line 201
    iget-object v2, v0, LS/d;->r:Lh0/f;

    .line 202
    .line 203
    iget-object v2, v2, Lh0/f;->m:Ljava/lang/Object;

    .line 204
    .line 205
    check-cast v2, Lk/I0;

    .line 206
    .line 207
    invoke-direct {v1, v2, v0}, Landroidx/lifecycle/B;-><init>(Lk/I0;LS/d;)V

    .line 208
    .line 209
    .line 210
    iget-object v2, v0, LS/d;->r:Lh0/f;

    .line 211
    .line 212
    iget-object v2, v2, Lh0/f;->m:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v2, Lk/I0;

    .line 215
    .line 216
    iget-object v2, v2, Lk/I0;->c:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast v2, Lm/f;

    .line 219
    .line 220
    invoke-virtual {v2, v5}, Lm/f;->a(Ljava/lang/Object;)Lm/c;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    if-eqz v3, :cond_4

    .line 225
    .line 226
    iget-object v4, v3, Lm/c;->l:Ljava/lang/Object;

    .line 227
    .line 228
    goto :goto_2

    .line 229
    :cond_4
    new-instance v3, Lm/c;

    .line 230
    .line 231
    invoke-direct {v3, v5, v1}, Lm/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    iget v5, v2, Lm/f;->n:I

    .line 235
    .line 236
    add-int/lit8 v5, v5, 0x1

    .line 237
    .line 238
    iput v5, v2, Lm/f;->n:I

    .line 239
    .line 240
    iget-object v5, v2, Lm/f;->l:Lm/c;

    .line 241
    .line 242
    if-nez v5, :cond_5

    .line 243
    .line 244
    iput-object v3, v2, Lm/f;->k:Lm/c;

    .line 245
    .line 246
    iput-object v3, v2, Lm/f;->l:Lm/c;

    .line 247
    .line 248
    goto :goto_2

    .line 249
    :cond_5
    iput-object v3, v5, Lm/c;->m:Lm/c;

    .line 250
    .line 251
    iput-object v5, v3, Lm/c;->n:Lm/c;

    .line 252
    .line 253
    iput-object v3, v2, Lm/f;->l:Lm/c;

    .line 254
    .line 255
    :goto_2
    check-cast v4, Landroidx/lifecycle/B;

    .line 256
    .line 257
    if-nez v4, :cond_6

    .line 258
    .line 259
    iget-object v2, v0, LS/d;->q:Landroidx/lifecycle/s;

    .line 260
    .line 261
    new-instance v3, Lo1/a;

    .line 262
    .line 263
    const/4 v4, 0x2

    .line 264
    invoke-direct {v3, v4, v1}, Lo1/a;-><init>(ILjava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v2, v3}, Landroidx/lifecycle/s;->a(Landroidx/lifecycle/p;)V

    .line 268
    .line 269
    .line 270
    goto :goto_3

    .line 271
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 272
    .line 273
    const-string v1, "SavedStateProvider with the given key is already registered"

    .line 274
    .line 275
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    throw v0

    .line 279
    :cond_7
    :goto_3
    iget-object v0, v0, LS/d;->r:Lh0/f;

    .line 280
    .line 281
    iget-boolean v1, v0, Lh0/f;->k:Z

    .line 282
    .line 283
    if-nez v1, :cond_8

    .line 284
    .line 285
    invoke-virtual {v0}, Lh0/f;->d()V

    .line 286
    .line 287
    .line 288
    :cond_8
    iget-object v1, v0, Lh0/f;->l:Ljava/lang/Object;

    .line 289
    .line 290
    invoke-interface {v1}, Landroidx/lifecycle/q;->b()Landroidx/lifecycle/s;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    iget-object v2, v1, Landroidx/lifecycle/s;->c:Landroidx/lifecycle/k;

    .line 295
    .line 296
    sget-object v3, Landroidx/lifecycle/k;->n:Landroidx/lifecycle/k;

    .line 297
    .line 298
    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 299
    .line 300
    .line 301
    move-result v2

    .line 302
    if-gez v2, :cond_b

    .line 303
    .line 304
    iget-object v0, v0, Lh0/f;->m:Ljava/lang/Object;

    .line 305
    .line 306
    check-cast v0, Lk/I0;

    .line 307
    .line 308
    iget-boolean v1, v0, Lk/I0;->a:Z

    .line 309
    .line 310
    if-eqz v1, :cond_a

    .line 311
    .line 312
    iget-boolean v1, v0, Lk/I0;->b:Z

    .line 313
    .line 314
    if-nez v1, :cond_9

    .line 315
    .line 316
    const/4 v1, 0x0

    .line 317
    iput-object v1, v0, Lk/I0;->d:Ljava/lang/Object;

    .line 318
    .line 319
    const/4 v1, 0x1

    .line 320
    iput-boolean v1, v0, Lk/I0;->b:Z

    .line 321
    .line 322
    goto :goto_4

    .line 323
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 324
    .line 325
    const-string v1, "SavedStateRegistry was already restored."

    .line 326
    .line 327
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    throw v0

    .line 331
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 332
    .line 333
    const-string v1, "You must call performAttach() before calling performRestore(Bundle)."

    .line 334
    .line 335
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    throw v0

    .line 339
    :cond_b
    new-instance v0, Ljava/lang/StringBuilder;

    .line 340
    .line 341
    const-string v2, "performRestore cannot be called when owner is "

    .line 342
    .line 343
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    iget-object v1, v1, Landroidx/lifecycle/s;->c:Landroidx/lifecycle/k;

    .line 347
    .line 348
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 356
    .line 357
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    throw v1

    .line 365
    :cond_c
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    :cond_d
    :goto_4
    new-instance v0, LS/a;

    .line 369
    .line 370
    const/4 v1, 0x0

    .line 371
    invoke-direct {v0, p0, v1}, LS/a;-><init>(LS/d;I)V

    .line 372
    .line 373
    .line 374
    new-instance v0, LS/b;

    .line 375
    .line 376
    invoke-direct {v0, p0}, LS/b;-><init>(LS/d;)V

    .line 377
    .line 378
    .line 379
    new-instance v0, LS/c;

    .line 380
    .line 381
    invoke-direct {v0, p0}, LS/c;-><init>(LS/d;)V

    .line 382
    .line 383
    .line 384
    iput-object v0, p0, LS/d;->u:LS/c;

    .line 385
    .line 386
    const/4 v0, -0x1

    .line 387
    iput v0, p0, LS/d;->v:I

    .line 388
    .line 389
    new-instance v0, Lb2/g;

    .line 390
    .line 391
    const/16 v1, 0xd

    .line 392
    .line 393
    invoke-direct {v0, v1, p0}, Lb2/g;-><init>(ILjava/lang/Object;)V

    .line 394
    .line 395
    .line 396
    return-void
.end method


# virtual methods
.method public final a()Lk/I0;
    .locals 1

    .line 1
    iget-object v0, p0, LS/d;->r:Lh0/f;

    .line 2
    .line 3
    iget-object v0, v0, Lh0/f;->m:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lk/I0;

    .line 6
    .line 7
    return-object v0
.end method

.method public final b()Landroidx/lifecycle/s;
    .locals 1

    .line 1
    iget-object v0, p0, LS/d;->q:Landroidx/lifecycle/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LF0/e;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "Fragment "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, " not attached to a context."

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public final d()LS/i;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "Fragment "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, " not associated with a fragment manager."

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public onCancel(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onCreateContextMenu(Landroid/view/ContextMenu;Landroid/view/View;Landroid/view/ContextMenu$ContextMenuInfo;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string p3, "Fragment "

    .line 6
    .line 7
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p3, " not attached to an activity."

    .line 14
    .line 15
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 11

    .line 1
    iget-boolean p1, p0, LS/d;->w:Z

    .line 2
    .line 3
    if-nez p1, :cond_b

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-static {p1}, LS/i;->h(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const-string v0, "FragmentManager"

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v2, "onDismiss called for DialogFragment "

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-boolean v0, p0, LS/d;->x:Z

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    goto/16 :goto_2

    .line 36
    .line 37
    :cond_1
    const/4 v0, 0x1

    .line 38
    iput-boolean v0, p0, LS/d;->x:Z

    .line 39
    .line 40
    iput-boolean v0, p0, LS/d;->w:Z

    .line 41
    .line 42
    iget v1, p0, LS/d;->v:I

    .line 43
    .line 44
    const/4 v2, -0x1

    .line 45
    if-ltz v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0}, LS/d;->d()LS/i;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget v0, p0, LS/d;->v:I

    .line 52
    .line 53
    if-ltz v0, :cond_2

    .line 54
    .line 55
    iget-object p1, p1, LS/i;->m:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p1, Ljava/util/ArrayList;

    .line 58
    .line 59
    monitor-enter p1

    .line 60
    :try_start_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    iput v2, p0, LS/d;->v:I

    .line 62
    .line 63
    return-void

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    throw v0

    .line 67
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 68
    .line 69
    const-string v1, "Bad id: "

    .line 70
    .line 71
    invoke-static {v0, v1}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p1

    .line 79
    :cond_3
    invoke-virtual {p0}, LS/d;->d()LS/i;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    new-instance v3, LF2/e;

    .line 84
    .line 85
    invoke-direct {v3, v1}, LF2/e;-><init>(LS/i;)V

    .line 86
    .line 87
    .line 88
    new-instance v1, LS/k;

    .line 89
    .line 90
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 91
    .line 92
    .line 93
    iput p1, v1, LS/k;->a:I

    .line 94
    .line 95
    iput-object p0, v1, LS/k;->b:LS/d;

    .line 96
    .line 97
    iget-object p1, v3, LF2/e;->d:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast p1, Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    const/4 p1, 0x0

    .line 105
    iput p1, v1, LS/k;->c:I

    .line 106
    .line 107
    iput p1, v1, LS/k;->d:I

    .line 108
    .line 109
    iput p1, v1, LS/k;->e:I

    .line 110
    .line 111
    iput p1, v1, LS/k;->f:I

    .line 112
    .line 113
    iget-object p1, v3, LF2/e;->e:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast p1, LS/i;

    .line 116
    .line 117
    const-string v1, "FragmentManager"

    .line 118
    .line 119
    iget-boolean v4, v3, LF2/e;->b:Z

    .line 120
    .line 121
    if-nez v4, :cond_a

    .line 122
    .line 123
    const/4 v4, 0x2

    .line 124
    invoke-static {v4}, LS/i;->h(I)Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-eqz v4, :cond_9

    .line 129
    .line 130
    new-instance v4, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    const-string v5, "Commit: "

    .line 133
    .line 134
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    invoke-static {v1, v4}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 145
    .line 146
    .line 147
    new-instance v1, LS/l;

    .line 148
    .line 149
    invoke-direct {v1}, LS/l;-><init>()V

    .line 150
    .line 151
    .line 152
    new-instance v4, Ljava/io/PrintWriter;

    .line 153
    .line 154
    invoke-direct {v4, v1}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 155
    .line 156
    .line 157
    const-string v1, "  "

    .line 158
    .line 159
    iget-object v5, v3, LF2/e;->d:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v5, Ljava/util/ArrayList;

    .line 162
    .line 163
    invoke-virtual {v4, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    const-string v6, "mName="

    .line 167
    .line 168
    invoke-virtual {v4, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    const/4 v6, 0x0

    .line 172
    invoke-virtual {v4, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    const-string v6, " mIndex="

    .line 176
    .line 177
    invoke-virtual {v4, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    iget v6, v3, LF2/e;->c:I

    .line 181
    .line 182
    invoke-virtual {v4, v6}, Ljava/io/PrintWriter;->print(I)V

    .line 183
    .line 184
    .line 185
    const-string v6, " mCommitted="

    .line 186
    .line 187
    invoke-virtual {v4, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    iget-boolean v6, v3, LF2/e;->b:Z

    .line 191
    .line 192
    invoke-virtual {v4, v6}, Ljava/io/PrintWriter;->println(Z)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 196
    .line 197
    .line 198
    move-result v6

    .line 199
    if-nez v6, :cond_8

    .line 200
    .line 201
    invoke-virtual {v4, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    const-string v6, "Operations:"

    .line 205
    .line 206
    invoke-virtual {v4, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 210
    .line 211
    .line 212
    move-result v6

    .line 213
    const/4 v7, 0x0

    .line 214
    :goto_0
    if-ge v7, v6, :cond_8

    .line 215
    .line 216
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v8

    .line 220
    check-cast v8, LS/k;

    .line 221
    .line 222
    iget v9, v8, LS/k;->a:I

    .line 223
    .line 224
    packed-switch v9, :pswitch_data_0

    .line 225
    .line 226
    .line 227
    new-instance v9, Ljava/lang/StringBuilder;

    .line 228
    .line 229
    const-string v10, "cmd="

    .line 230
    .line 231
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    iget v10, v8, LS/k;->a:I

    .line 235
    .line 236
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v9

    .line 243
    goto :goto_1

    .line 244
    :pswitch_0
    const-string v9, "OP_SET_MAX_LIFECYCLE"

    .line 245
    .line 246
    goto :goto_1

    .line 247
    :pswitch_1
    const-string v9, "UNSET_PRIMARY_NAV"

    .line 248
    .line 249
    goto :goto_1

    .line 250
    :pswitch_2
    const-string v9, "SET_PRIMARY_NAV"

    .line 251
    .line 252
    goto :goto_1

    .line 253
    :pswitch_3
    const-string v9, "ATTACH"

    .line 254
    .line 255
    goto :goto_1

    .line 256
    :pswitch_4
    const-string v9, "DETACH"

    .line 257
    .line 258
    goto :goto_1

    .line 259
    :pswitch_5
    const-string v9, "SHOW"

    .line 260
    .line 261
    goto :goto_1

    .line 262
    :pswitch_6
    const-string v9, "HIDE"

    .line 263
    .line 264
    goto :goto_1

    .line 265
    :pswitch_7
    const-string v9, "REMOVE"

    .line 266
    .line 267
    goto :goto_1

    .line 268
    :pswitch_8
    const-string v9, "REPLACE"

    .line 269
    .line 270
    goto :goto_1

    .line 271
    :pswitch_9
    const-string v9, "ADD"

    .line 272
    .line 273
    goto :goto_1

    .line 274
    :pswitch_a
    const-string v9, "NULL"

    .line 275
    .line 276
    :goto_1
    invoke-virtual {v4, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    const-string v10, "  Op #"

    .line 280
    .line 281
    invoke-virtual {v4, v10}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v4, v7}, Ljava/io/PrintWriter;->print(I)V

    .line 285
    .line 286
    .line 287
    const-string v10, ": "

    .line 288
    .line 289
    invoke-virtual {v4, v10}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v4, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    const-string v9, " "

    .line 296
    .line 297
    invoke-virtual {v4, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    iget-object v9, v8, LS/k;->b:LS/d;

    .line 301
    .line 302
    invoke-virtual {v4, v9}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    iget v9, v8, LS/k;->c:I

    .line 306
    .line 307
    if-nez v9, :cond_4

    .line 308
    .line 309
    iget v9, v8, LS/k;->d:I

    .line 310
    .line 311
    if-eqz v9, :cond_5

    .line 312
    .line 313
    :cond_4
    invoke-virtual {v4, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    const-string v9, "enterAnim=#"

    .line 317
    .line 318
    invoke-virtual {v4, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    iget v9, v8, LS/k;->c:I

    .line 322
    .line 323
    invoke-static {v9}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v9

    .line 327
    invoke-virtual {v4, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    const-string v9, " exitAnim=#"

    .line 331
    .line 332
    invoke-virtual {v4, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    iget v9, v8, LS/k;->d:I

    .line 336
    .line 337
    invoke-static {v9}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v9

    .line 341
    invoke-virtual {v4, v9}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    :cond_5
    iget v9, v8, LS/k;->e:I

    .line 345
    .line 346
    if-nez v9, :cond_6

    .line 347
    .line 348
    iget v9, v8, LS/k;->f:I

    .line 349
    .line 350
    if-eqz v9, :cond_7

    .line 351
    .line 352
    :cond_6
    invoke-virtual {v4, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    const-string v9, "popEnterAnim=#"

    .line 356
    .line 357
    invoke-virtual {v4, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    iget v9, v8, LS/k;->e:I

    .line 361
    .line 362
    invoke-static {v9}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v9

    .line 366
    invoke-virtual {v4, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    const-string v9, " popExitAnim=#"

    .line 370
    .line 371
    invoke-virtual {v4, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    iget v8, v8, LS/k;->f:I

    .line 375
    .line 376
    invoke-static {v8}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v8

    .line 380
    invoke-virtual {v4, v8}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    :cond_7
    add-int/lit8 v7, v7, 0x1

    .line 384
    .line 385
    goto/16 :goto_0

    .line 386
    .line 387
    :cond_8
    invoke-virtual {v4}, Ljava/io/PrintWriter;->close()V

    .line 388
    .line 389
    .line 390
    :cond_9
    iput-boolean v0, v3, LF2/e;->b:Z

    .line 391
    .line 392
    iput v2, v3, LF2/e;->c:I

    .line 393
    .line 394
    iget-object p1, p1, LS/i;->m:Ljava/lang/Object;

    .line 395
    .line 396
    check-cast p1, Ljava/util/ArrayList;

    .line 397
    .line 398
    monitor-enter p1

    .line 399
    :try_start_2
    monitor-exit p1

    .line 400
    return-void

    .line 401
    :catchall_1
    move-exception v0

    .line 402
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 403
    throw v0

    .line 404
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 405
    .line 406
    const-string v0, "commit already called"

    .line 407
    .line 408
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    throw p1

    .line 412
    :cond_b
    :goto_2
    return-void

    .line 413
    :pswitch_data_0
    .packed-switch 0x0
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

.method public final onLowMemory()V
    .locals 0

    .line 1
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v1, "{"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, "} ("

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, LS/d;->l:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v1, ")"

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0
.end method
