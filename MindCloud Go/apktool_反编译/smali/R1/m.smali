.class public final LR1/m;
.super Landroid/os/Handler;
.source "SourceFile"


# instance fields
.field public a:LR1/h;

.field public b:Landroid/graphics/RectF;

.field public c:Landroid/graphics/Rect;

.field public d:Landroid/graphics/Matrix;

.field public e:Z


# virtual methods
.method public final a(IFFLandroid/graphics/RectF;ZIZZ)V
    .locals 1

    .line 1
    new-instance v0, LR1/l;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p1, v0, LR1/l;->d:I

    .line 7
    .line 8
    iput p2, v0, LR1/l;->a:F

    .line 9
    .line 10
    iput p3, v0, LR1/l;->b:F

    .line 11
    .line 12
    iput-object p4, v0, LR1/l;->c:Landroid/graphics/RectF;

    .line 13
    .line 14
    iput-boolean p5, v0, LR1/l;->e:Z

    .line 15
    .line 16
    iput p6, v0, LR1/l;->f:I

    .line 17
    .line 18
    iput-boolean p7, v0, LR1/l;->g:Z

    .line 19
    .line 20
    iput-boolean p8, v0, LR1/l;->h:Z

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    invoke-virtual {p0, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final b(LR1/l;)LV1/b;
    .locals 14

    .line 1
    iget-object v0, p0, LR1/m;->a:LR1/h;

    .line 2
    .line 3
    iget-object v1, v0, LR1/h;->q:LR1/k;

    .line 4
    .line 5
    iget v2, p1, LR1/l;->d:I

    .line 6
    .line 7
    invoke-virtual {v1, v2}, LR1/k;->a(I)I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x0

    .line 12
    if-gez v3, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object v5, LR1/k;->s:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter v5

    .line 18
    :try_start_0
    iget-object v0, v1, LR1/k;->f:Landroid/util/SparseBooleanArray;

    .line 19
    .line 20
    invoke-virtual {v0, v3}, Landroid/util/SparseBooleanArray;->indexOfKey(I)I

    .line 21
    .line 22
    .line 23
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    if-gez v0, :cond_1

    .line 25
    .line 26
    :try_start_1
    iget-object v0, v1, LR1/k;->b:Lcom/shockwave/pdfium/PdfiumCore;

    .line 27
    .line 28
    iget-object v6, v1, LR1/k;->a:Lcom/shockwave/pdfium/PdfDocument;

    .line 29
    .line 30
    invoke-virtual {v0, v6, v3}, Lcom/shockwave/pdfium/PdfiumCore;->j(Lcom/shockwave/pdfium/PdfDocument;I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, v1, LR1/k;->f:Landroid/util/SparseBooleanArray;

    .line 34
    .line 35
    const/4 v6, 0x1

    .line 36
    invoke-virtual {v0, v3, v6}, Landroid/util/SparseBooleanArray;->put(IZ)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    .line 39
    :try_start_2
    monitor-exit v5

    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    move-object p1, v0

    .line 43
    goto/16 :goto_4

    .line 44
    .line 45
    :catch_0
    move-exception v0

    .line 46
    move-object p1, v0

    .line 47
    iget-object v0, v1, LR1/k;->f:Landroid/util/SparseBooleanArray;

    .line 48
    .line 49
    invoke-virtual {v0, v3, v4}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 50
    .line 51
    .line 52
    new-instance v0, LS1/a;

    .line 53
    .line 54
    invoke-direct {v0, v2, p1}, LS1/a;-><init>(ILjava/lang/Exception;)V

    .line 55
    .line 56
    .line 57
    throw v0

    .line 58
    :cond_1
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 59
    :goto_0
    iget v0, p1, LR1/l;->a:F

    .line 60
    .line 61
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iget v2, p1, LR1/l;->b:F

    .line 66
    .line 67
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    const/4 v3, 0x0

    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    if-eqz v2, :cond_4

    .line 75
    .line 76
    iget v5, p1, LR1/l;->d:I

    .line 77
    .line 78
    invoke-virtual {v1, v5}, LR1/k;->a(I)I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    iget-object v6, v1, LR1/k;->f:Landroid/util/SparseBooleanArray;

    .line 83
    .line 84
    invoke-virtual {v6, v5, v4}, Landroid/util/SparseBooleanArray;->get(IZ)Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-nez v4, :cond_2

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_2
    :try_start_3
    iget-boolean v4, p1, LR1/l;->g:Z

    .line 92
    .line 93
    if-eqz v4, :cond_3

    .line 94
    .line 95
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :catch_1
    move-exception v0

    .line 99
    move-object p1, v0

    .line 100
    goto :goto_2

    .line 101
    :cond_3
    sget-object v4, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 102
    .line 103
    :goto_1
    invoke-static {v0, v2, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 104
    .line 105
    .line 106
    move-result-object v7
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1

    .line 107
    iget-object v3, p1, LR1/l;->c:Landroid/graphics/RectF;

    .line 108
    .line 109
    iget-object v4, p0, LR1/m;->d:Landroid/graphics/Matrix;

    .line 110
    .line 111
    invoke-virtual {v4}, Landroid/graphics/Matrix;->reset()V

    .line 112
    .line 113
    .line 114
    iget v5, v3, Landroid/graphics/RectF;->left:F

    .line 115
    .line 116
    neg-float v5, v5

    .line 117
    int-to-float v0, v0

    .line 118
    mul-float/2addr v5, v0

    .line 119
    iget v6, v3, Landroid/graphics/RectF;->top:F

    .line 120
    .line 121
    neg-float v6, v6

    .line 122
    int-to-float v2, v2

    .line 123
    mul-float/2addr v6, v2

    .line 124
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 125
    .line 126
    .line 127
    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    const/high16 v6, 0x3f800000    # 1.0f

    .line 132
    .line 133
    div-float v5, v6, v5

    .line 134
    .line 135
    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    div-float/2addr v6, v3

    .line 140
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 141
    .line 142
    .line 143
    iget-object v3, p0, LR1/m;->b:Landroid/graphics/RectF;

    .line 144
    .line 145
    const/4 v5, 0x0

    .line 146
    invoke-virtual {v3, v5, v5, v0, v2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4, v3}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 150
    .line 151
    .line 152
    iget-object v0, p0, LR1/m;->c:Landroid/graphics/Rect;

    .line 153
    .line 154
    invoke-virtual {v3, v0}, Landroid/graphics/RectF;->round(Landroid/graphics/Rect;)V

    .line 155
    .line 156
    .line 157
    iget v0, p1, LR1/l;->d:I

    .line 158
    .line 159
    iget-object v2, p0, LR1/m;->c:Landroid/graphics/Rect;

    .line 160
    .line 161
    iget-boolean v13, p1, LR1/l;->h:Z

    .line 162
    .line 163
    invoke-virtual {v1, v0}, LR1/k;->a(I)I

    .line 164
    .line 165
    .line 166
    move-result v8

    .line 167
    iget-object v5, v1, LR1/k;->b:Lcom/shockwave/pdfium/PdfiumCore;

    .line 168
    .line 169
    iget-object v6, v1, LR1/k;->a:Lcom/shockwave/pdfium/PdfDocument;

    .line 170
    .line 171
    iget v9, v2, Landroid/graphics/Rect;->left:I

    .line 172
    .line 173
    iget v10, v2, Landroid/graphics/Rect;->top:I

    .line 174
    .line 175
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 176
    .line 177
    .line 178
    move-result v11

    .line 179
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 180
    .line 181
    .line 182
    move-result v12

    .line 183
    invoke-virtual/range {v5 .. v13}, Lcom/shockwave/pdfium/PdfiumCore;->l(Lcom/shockwave/pdfium/PdfDocument;Landroid/graphics/Bitmap;IIIIIZ)V

    .line 184
    .line 185
    .line 186
    new-instance v5, LV1/b;

    .line 187
    .line 188
    iget v6, p1, LR1/l;->d:I

    .line 189
    .line 190
    iget-object v8, p1, LR1/l;->c:Landroid/graphics/RectF;

    .line 191
    .line 192
    iget-boolean v9, p1, LR1/l;->e:Z

    .line 193
    .line 194
    iget v10, p1, LR1/l;->f:I

    .line 195
    .line 196
    invoke-direct/range {v5 .. v10}, LV1/b;-><init>(ILandroid/graphics/Bitmap;Landroid/graphics/RectF;ZI)V

    .line 197
    .line 198
    .line 199
    return-object v5

    .line 200
    :goto_2
    const-string v0, "R1.m"

    .line 201
    .line 202
    const-string v1, "Cannot create bitmap"

    .line 203
    .line 204
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 205
    .line 206
    .line 207
    :cond_4
    :goto_3
    return-object v3

    .line 208
    :goto_4
    :try_start_4
    monitor-exit v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 209
    throw p1
.end method

.method public final handleMessage(Landroid/os/Message;)V
    .locals 4

    .line 1
    iget-object v0, p0, LR1/m;->a:LR1/h;

    .line 2
    .line 3
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, LR1/l;

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p0, p1}, LR1/m;->b(LR1/l;)LV1/b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-boolean v1, p0, LR1/m;->e:Z

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    new-instance v1, LB/a;

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v1, p0, p1, v2, v3}, LB/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object p1, p1, LV1/b;->b:Landroid/graphics/Bitmap;

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V
    :try_end_0
    .catch LS1/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void

    .line 36
    :goto_0
    new-instance v1, LB/a;

    .line 37
    .line 38
    const/4 v2, 0x5

    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-direct {v1, p0, p1, v2, v3}, LB/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 44
    .line 45
    .line 46
    return-void
.end method
