.class public final LR1/e;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:Ljava/lang/ref/WeakReference;

.field public c:Lcom/shockwave/pdfium/PdfiumCore;

.field public d:Ljava/lang/String;

.field public e:LC1/l;

.field public f:LR1/k;


# virtual methods
.method public final doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, [Ljava/lang/Void;

    .line 2
    .line 3
    :try_start_0
    iget-object p1, p0, LR1/e;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LR1/h;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LR1/e;->e:LC1/l;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, LR1/e;->c:Lcom/shockwave/pdfium/PdfiumCore;

    .line 20
    .line 21
    iget-object v3, p0, LR1/e;->d:Ljava/lang/String;

    .line 22
    .line 23
    iget v4, v0, LC1/l;->k:I

    .line 24
    .line 25
    packed-switch v4, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v0, v0, LC1/l;->l:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Landroid/net/Uri;

    .line 35
    .line 36
    const-string v4, "r"

    .line 37
    .line 38
    invoke-virtual {v1, v0, v4}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v2, v0, v3}, Lcom/shockwave/pdfium/PdfiumCore;->h(Landroid/os/ParcelFileDescriptor;Ljava/lang/String;)Lcom/shockwave/pdfium/PdfDocument;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :goto_0
    move-object v3, v0

    .line 47
    goto :goto_1

    .line 48
    :pswitch_0
    iget-object v0, v0, LC1/l;->l:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, [B

    .line 51
    .line 52
    invoke-virtual {v2, v0, v3}, Lcom/shockwave/pdfium/PdfiumCore;->i([BLjava/lang/String;)Lcom/shockwave/pdfium/PdfDocument;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    goto :goto_0

    .line 57
    :goto_1
    new-instance v1, LR1/k;

    .line 58
    .line 59
    iget-object v2, p0, LR1/e;->c:Lcom/shockwave/pdfium/PdfiumCore;

    .line 60
    .line 61
    invoke-virtual {p1}, LR1/h;->getPageFitPolicy()LY1/a;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    new-instance v5, Lcom/shockwave/pdfium/util/Size;

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    invoke-direct {v5, v0, v6}, Lcom/shockwave/pdfium/util/Size;-><init>(II)V

    .line 76
    .line 77
    .line 78
    iget-boolean v6, p1, LR1/h;->F:Z

    .line 79
    .line 80
    invoke-virtual {p1}, LR1/h;->getSpacingPx()I

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    iget-boolean v8, p1, LR1/h;->R:Z

    .line 85
    .line 86
    iget-boolean v9, p1, LR1/h;->D:Z

    .line 87
    .line 88
    invoke-direct/range {v1 .. v9}, LR1/k;-><init>(Lcom/shockwave/pdfium/PdfiumCore;Lcom/shockwave/pdfium/PdfDocument;LY1/a;Lcom/shockwave/pdfium/util/Size;ZIZZ)V

    .line 89
    .line 90
    .line 91
    iput-object v1, p0, LR1/e;->f:LR1/k;

    .line 92
    .line 93
    const/4 p1, 0x0

    .line 94
    return-object p1

    .line 95
    :catchall_0
    move-exception v0

    .line 96
    move-object p1, v0

    .line 97
    goto :goto_2

    .line 98
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 99
    .line 100
    const-string v0, "pdfView == null"

    .line 101
    .line 102
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    .line 104
    .line 105
    :goto_2
    return-object p1

    .line 106
    nop

    .line 107
    :pswitch_data_0
    .packed-switch 0x18
        :pswitch_0
    .end packed-switch
.end method

.method public final onCancelled()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LR1/e;->a:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onPostExecute(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object v0, p0, LR1/e;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LR1/h;

    .line 10
    .line 11
    if-eqz v0, :cond_4

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    iput v1, v0, LR1/h;->W:I

    .line 17
    .line 18
    iget-object v1, v0, LR1/h;->A:LQ2/b;

    .line 19
    .line 20
    iget-object v1, v1, LQ2/b;->k:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, LU2/a;

    .line 23
    .line 24
    invoke-virtual {v0}, LR1/h;->p()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 28
    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    new-instance v0, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v2, "error"

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {v0, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    iget-object p1, v1, LU2/a;->a:LU2/b;

    .line 47
    .line 48
    iget-object p1, p1, LU2/b;->l:Lh3/p;

    .line 49
    .line 50
    const-string v1, "onError"

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-virtual {p1, v1, v0, v2}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_0
    const-string v0, "PDFView"

    .line 58
    .line 59
    const-string v1, "load pdf error"

    .line 60
    .line 61
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    iget-boolean p1, p0, LR1/e;->a:Z

    .line 66
    .line 67
    if-nez p1, :cond_4

    .line 68
    .line 69
    iget-object p1, p0, LR1/e;->f:LR1/k;

    .line 70
    .line 71
    const/4 v1, 0x2

    .line 72
    iput v1, v0, LR1/h;->W:I

    .line 73
    .line 74
    iput-object p1, v0, LR1/h;->q:LR1/k;

    .line 75
    .line 76
    iget-object v1, v0, LR1/h;->x:Landroid/os/HandlerThread;

    .line 77
    .line 78
    if-nez v1, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-nez v1, :cond_3

    .line 86
    .line 87
    iget-object v1, v0, LR1/h;->x:Landroid/os/HandlerThread;

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 90
    .line 91
    .line 92
    :cond_3
    new-instance v1, LR1/m;

    .line 93
    .line 94
    iget-object v2, v0, LR1/h;->x:Landroid/os/HandlerThread;

    .line 95
    .line 96
    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 101
    .line 102
    .line 103
    new-instance v2, Landroid/graphics/RectF;

    .line 104
    .line 105
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 106
    .line 107
    .line 108
    iput-object v2, v1, LR1/m;->b:Landroid/graphics/RectF;

    .line 109
    .line 110
    new-instance v2, Landroid/graphics/Rect;

    .line 111
    .line 112
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 113
    .line 114
    .line 115
    iput-object v2, v1, LR1/m;->c:Landroid/graphics/Rect;

    .line 116
    .line 117
    new-instance v2, Landroid/graphics/Matrix;

    .line 118
    .line 119
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 120
    .line 121
    .line 122
    iput-object v2, v1, LR1/m;->d:Landroid/graphics/Matrix;

    .line 123
    .line 124
    iput-object v0, v1, LR1/m;->a:LR1/h;

    .line 125
    .line 126
    iput-object v1, v0, LR1/h;->y:LR1/m;

    .line 127
    .line 128
    const/4 v2, 0x1

    .line 129
    iput-boolean v2, v1, LR1/m;->e:Z

    .line 130
    .line 131
    iget-object v1, v0, LR1/h;->p:LR1/f;

    .line 132
    .line 133
    iput-boolean v2, v1, LR1/f;->q:Z

    .line 134
    .line 135
    iget-object v1, v0, LR1/h;->A:LQ2/b;

    .line 136
    .line 137
    iget p1, p1, LR1/k;->c:I

    .line 138
    .line 139
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    iget p1, v0, LR1/h;->E:I

    .line 143
    .line 144
    invoke-virtual {v0, p1}, LR1/h;->k(I)V

    .line 145
    .line 146
    .line 147
    :cond_4
    :goto_0
    return-void
.end method
