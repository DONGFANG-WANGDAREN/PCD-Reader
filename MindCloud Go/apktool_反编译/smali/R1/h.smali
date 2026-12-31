.class public final LR1/h;
.super Landroid/widget/RelativeLayout;
.source "SourceFile"


# instance fields
.field public A:LQ2/b;

.field public B:Landroid/graphics/Paint;

.field public C:LY1/a;

.field public D:Z

.field public E:I

.field public F:Z

.field public G:Z

.field public H:Z

.field public I:Z

.field public J:Z

.field public K:Lcom/shockwave/pdfium/PdfiumCore;

.field public L:Z

.field public M:Z

.field public N:Z

.field public O:Z

.field public P:Landroid/graphics/PaintFlagsDrawFilter;

.field public Q:I

.field public R:Z

.field public S:Z

.field public T:Ljava/util/ArrayList;

.field public U:Z

.field public V:LR1/g;

.field public W:I

.field public k:F

.field public l:F

.field public m:F

.field public n:LB2/b;

.field public o:LR1/c;

.field public p:LR1/f;

.field public q:LR1/k;

.field public r:I

.field public s:F

.field public t:F

.field public u:F

.field public v:Z

.field public w:LR1/e;

.field public x:Landroid/os/HandlerThread;

.field public y:LR1/m;

.field public z:LR1/j;


# direct methods
.method public static synthetic a(LR1/h;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LR1/h;->setFitEachPage(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static synthetic b(LR1/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LR1/h;->setDefaultPage(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LR1/h;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LR1/h;->setSwipeVertical(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LR1/h;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LR1/h;->setScrollHandle(LW1/a;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static synthetic e(LR1/h;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LR1/h;->setSpacing(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static synthetic f(LR1/h;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LR1/h;->setAutoSpacing(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(LR1/h;LY1/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LR1/h;->setPageFitPolicy(LY1/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private setAutoSpacing(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LR1/h;->R:Z

    .line 2
    .line 3
    return-void
.end method

.method private setDefaultPage(I)V
    .locals 0

    .line 1
    iput p1, p0, LR1/h;->E:I

    .line 2
    .line 3
    return-void
.end method

.method private setFitEachPage(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LR1/h;->D:Z

    .line 2
    .line 3
    return-void
.end method

.method private setPageFitPolicy(LY1/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR1/h;->C:LY1/a;

    .line 2
    .line 3
    return-void
.end method

.method private setScrollHandle(LW1/a;)V
    .locals 0

    .line 1
    return-void
.end method

.method private setSpacing(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    int-to-float p1, p1

    .line 6
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {v1, p1, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    float-to-int p1, p1

    .line 20
    iput p1, p0, LR1/h;->Q:I

    .line 21
    .line 22
    return-void
.end method

.method private setSwipeVertical(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LR1/h;->F:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final canScrollHorizontally(I)Z
    .locals 4

    .line 1
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-boolean v2, p0, LR1/h;->F:Z

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    if-gez p1, :cond_1

    .line 13
    .line 14
    iget v2, p0, LR1/h;->s:F

    .line 15
    .line 16
    cmpg-float v2, v2, v3

    .line 17
    .line 18
    if-gez v2, :cond_1

    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    if-lez p1, :cond_4

    .line 22
    .line 23
    iget p1, p0, LR1/h;->s:F

    .line 24
    .line 25
    invoke-virtual {v0}, LR1/k;->b()Lcom/shockwave/pdfium/util/SizeF;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget v0, v0, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 30
    .line 31
    iget v2, p0, LR1/h;->u:F

    .line 32
    .line 33
    mul-float/2addr v0, v2

    .line 34
    add-float/2addr v0, p1

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    int-to-float p1, p1

    .line 40
    cmpl-float p1, v0, p1

    .line 41
    .line 42
    if-lez p1, :cond_4

    .line 43
    .line 44
    return v1

    .line 45
    :cond_2
    if-gez p1, :cond_3

    .line 46
    .line 47
    iget v2, p0, LR1/h;->s:F

    .line 48
    .line 49
    cmpg-float v2, v2, v3

    .line 50
    .line 51
    if-gez v2, :cond_3

    .line 52
    .line 53
    return v1

    .line 54
    :cond_3
    if-lez p1, :cond_4

    .line 55
    .line 56
    iget p1, p0, LR1/h;->s:F

    .line 57
    .line 58
    iget v2, p0, LR1/h;->u:F

    .line 59
    .line 60
    iget v0, v0, LR1/k;->p:F

    .line 61
    .line 62
    mul-float/2addr v0, v2

    .line 63
    add-float/2addr v0, p1

    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    int-to-float p1, p1

    .line 69
    cmpl-float p1, v0, p1

    .line 70
    .line 71
    if-lez p1, :cond_4

    .line 72
    .line 73
    return v1

    .line 74
    :cond_4
    const/4 p1, 0x0

    .line 75
    return p1
.end method

.method public final canScrollVertically(I)Z
    .locals 4

    .line 1
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-boolean v2, p0, LR1/h;->F:Z

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    if-gez p1, :cond_1

    .line 13
    .line 14
    iget v2, p0, LR1/h;->t:F

    .line 15
    .line 16
    cmpg-float v2, v2, v3

    .line 17
    .line 18
    if-gez v2, :cond_1

    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    if-lez p1, :cond_4

    .line 22
    .line 23
    iget p1, p0, LR1/h;->t:F

    .line 24
    .line 25
    iget v2, p0, LR1/h;->u:F

    .line 26
    .line 27
    iget v0, v0, LR1/k;->p:F

    .line 28
    .line 29
    mul-float/2addr v0, v2

    .line 30
    add-float/2addr v0, p1

    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    int-to-float p1, p1

    .line 36
    cmpl-float p1, v0, p1

    .line 37
    .line 38
    if-lez p1, :cond_4

    .line 39
    .line 40
    return v1

    .line 41
    :cond_2
    if-gez p1, :cond_3

    .line 42
    .line 43
    iget v2, p0, LR1/h;->t:F

    .line 44
    .line 45
    cmpg-float v2, v2, v3

    .line 46
    .line 47
    if-gez v2, :cond_3

    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    if-lez p1, :cond_4

    .line 51
    .line 52
    iget p1, p0, LR1/h;->t:F

    .line 53
    .line 54
    invoke-virtual {v0}, LR1/k;->b()Lcom/shockwave/pdfium/util/SizeF;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget v0, v0, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 59
    .line 60
    iget v2, p0, LR1/h;->u:F

    .line 61
    .line 62
    mul-float/2addr v0, v2

    .line 63
    add-float/2addr v0, p1

    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    int-to-float p1, p1

    .line 69
    cmpl-float p1, v0, p1

    .line 70
    .line 71
    if-lez p1, :cond_4

    .line 72
    .line 73
    return v1

    .line 74
    :cond_4
    const/4 p1, 0x0

    .line 75
    return p1
.end method

.method public final computeScroll()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/view/View;->computeScroll()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, LR1/h;->o:LR1/c;

    .line 12
    .line 13
    iget-object v1, v0, LR1/c;->d:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, LR1/h;

    .line 16
    .line 17
    iget-object v2, v0, LR1/c;->f:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, Landroid/widget/OverScroller;

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/widget/OverScroller;->computeScrollOffset()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    invoke-virtual {v2}, Landroid/widget/OverScroller;->getCurrX()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    int-to-float v0, v0

    .line 32
    invoke-virtual {v2}, Landroid/widget/OverScroller;->getCurrY()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    int-to-float v2, v2

    .line 37
    invoke-virtual {v1, v0, v2}, LR1/h;->n(FF)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, LR1/h;->l()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    iget-boolean v2, v0, LR1/c;->b:Z

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    iput-boolean v2, v0, LR1/c;->b:Z

    .line 50
    .line 51
    invoke-virtual {v1}, LR1/h;->m()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, LR1/c;->a()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, LR1/h;->o()V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_0
    return-void
.end method

.method public getCurrentPage()I
    .locals 1

    .line 1
    iget v0, p0, LR1/h;->r:I

    .line 2
    .line 3
    return v0
.end method

.method public getCurrentXOffset()F
    .locals 1

    .line 1
    iget v0, p0, LR1/h;->s:F

    .line 2
    .line 3
    return v0
.end method

.method public getCurrentYOffset()F
    .locals 1

    .line 1
    iget v0, p0, LR1/h;->t:F

    .line 2
    .line 3
    return v0
.end method

.method public getDocumentMeta()Lcom/shockwave/pdfium/PdfDocument$Meta;
    .locals 2

    .line 1
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, v0, LR1/k;->a:Lcom/shockwave/pdfium/PdfDocument;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    :goto_0
    const/4 v0, 0x0

    .line 11
    return-object v0

    .line 12
    :cond_1
    iget-object v0, v0, LR1/k;->b:Lcom/shockwave/pdfium/PdfiumCore;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/shockwave/pdfium/PdfiumCore;->b(Lcom/shockwave/pdfium/PdfDocument;)Lcom/shockwave/pdfium/PdfDocument$Meta;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public getMaxZoom()F
    .locals 1

    .line 1
    iget v0, p0, LR1/h;->m:F

    .line 2
    .line 3
    return v0
.end method

.method public getMidZoom()F
    .locals 1

    .line 1
    iget v0, p0, LR1/h;->l:F

    .line 2
    .line 3
    return v0
.end method

.method public getMinZoom()F
    .locals 1

    .line 1
    iget v0, p0, LR1/h;->k:F

    .line 2
    .line 3
    return v0
.end method

.method public getPageCount()I
    .locals 1

    .line 1
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, v0, LR1/k;->c:I

    .line 8
    .line 9
    return v0
.end method

.method public getPageFitPolicy()LY1/a;
    .locals 1

    .line 1
    iget-object v0, p0, LR1/h;->C:LY1/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPositionOffset()F
    .locals 3

    .line 1
    iget-boolean v0, p0, LR1/h;->F:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, LR1/h;->t:F

    .line 6
    .line 7
    neg-float v0, v0

    .line 8
    iget-object v1, p0, LR1/h;->q:LR1/k;

    .line 9
    .line 10
    iget v2, p0, LR1/h;->u:F

    .line 11
    .line 12
    iget v1, v1, LR1/k;->p:F

    .line 13
    .line 14
    mul-float/2addr v1, v2

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    :goto_0
    int-to-float v2, v2

    .line 20
    sub-float/2addr v1, v2

    .line 21
    div-float/2addr v0, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    iget v0, p0, LR1/h;->s:F

    .line 24
    .line 25
    neg-float v0, v0

    .line 26
    iget-object v1, p0, LR1/h;->q:LR1/k;

    .line 27
    .line 28
    iget v2, p0, LR1/h;->u:F

    .line 29
    .line 30
    iget v1, v1, LR1/k;->p:F

    .line 31
    .line 32
    mul-float/2addr v1, v2

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    goto :goto_0

    .line 38
    :goto_1
    const/4 v1, 0x0

    .line 39
    cmpg-float v2, v0, v1

    .line 40
    .line 41
    if-gtz v2, :cond_1

    .line 42
    .line 43
    return v1

    .line 44
    :cond_1
    const/high16 v1, 0x3f800000    # 1.0f

    .line 45
    .line 46
    cmpl-float v2, v0, v1

    .line 47
    .line 48
    if-ltz v2, :cond_2

    .line 49
    .line 50
    return v1

    .line 51
    :cond_2
    return v0
.end method

.method public getScrollHandle()LW1/a;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getSpacingPx()I
    .locals 1

    .line 1
    iget v0, p0, LR1/h;->Q:I

    .line 2
    .line 3
    return v0
.end method

.method public getTableOfContents()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/shockwave/pdfium/PdfDocument$Bookmark;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v1, v0, LR1/k;->a:Lcom/shockwave/pdfium/PdfDocument;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    iget-object v0, v0, LR1/k;->b:Lcom/shockwave/pdfium/PdfiumCore;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/shockwave/pdfium/PdfiumCore;->f(Lcom/shockwave/pdfium/PdfDocument;)Ljava/util/ArrayList;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public getZoom()F
    .locals 1

    .line 1
    iget v0, p0, LR1/h;->u:F

    .line 2
    .line 3
    return v0
.end method

.method public final h(Landroid/graphics/Canvas;LV1/b;)V
    .locals 10

    .line 1
    iget-object v0, p2, LV1/b;->c:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget v1, p2, LV1/b;->a:I

    .line 4
    .line 5
    iget-object p2, p2, LV1/b;->b:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v2, p0, LR1/h;->q:LR1/k;

    .line 15
    .line 16
    invoke-virtual {v2, v1}, LR1/k;->f(I)Lcom/shockwave/pdfium/util/SizeF;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget-boolean v3, p0, LR1/h;->F:Z

    .line 21
    .line 22
    const/high16 v4, 0x40000000    # 2.0f

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    iget-object v3, p0, LR1/h;->q:LR1/k;

    .line 27
    .line 28
    iget v5, p0, LR1/h;->u:F

    .line 29
    .line 30
    invoke-virtual {v3, v5, v1}, LR1/k;->e(FI)F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iget-object v3, p0, LR1/h;->q:LR1/k;

    .line 35
    .line 36
    invoke-virtual {v3}, LR1/k;->b()Lcom/shockwave/pdfium/util/SizeF;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iget v3, v3, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 41
    .line 42
    iget v5, v2, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 43
    .line 44
    sub-float/2addr v3, v5

    .line 45
    iget v5, p0, LR1/h;->u:F

    .line 46
    .line 47
    mul-float/2addr v3, v5

    .line 48
    div-float/2addr v3, v4

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object v3, p0, LR1/h;->q:LR1/k;

    .line 51
    .line 52
    iget v5, p0, LR1/h;->u:F

    .line 53
    .line 54
    invoke-virtual {v3, v5, v1}, LR1/k;->e(FI)F

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    iget-object v1, p0, LR1/h;->q:LR1/k;

    .line 59
    .line 60
    invoke-virtual {v1}, LR1/k;->b()Lcom/shockwave/pdfium/util/SizeF;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iget v1, v1, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 65
    .line 66
    iget v5, v2, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 67
    .line 68
    sub-float/2addr v1, v5

    .line 69
    iget v5, p0, LR1/h;->u:F

    .line 70
    .line 71
    mul-float/2addr v1, v5

    .line 72
    div-float/2addr v1, v4

    .line 73
    :goto_0
    invoke-virtual {p1, v3, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 74
    .line 75
    .line 76
    new-instance v4, Landroid/graphics/Rect;

    .line 77
    .line 78
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    const/4 v7, 0x0

    .line 87
    invoke-direct {v4, v7, v7, v5, v6}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 88
    .line 89
    .line 90
    iget v5, v0, Landroid/graphics/RectF;->left:F

    .line 91
    .line 92
    iget v6, v2, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 93
    .line 94
    iget v7, v2, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 95
    .line 96
    mul-float/2addr v5, v6

    .line 97
    iget v6, p0, LR1/h;->u:F

    .line 98
    .line 99
    mul-float/2addr v5, v6

    .line 100
    iget v8, v0, Landroid/graphics/RectF;->top:F

    .line 101
    .line 102
    mul-float/2addr v8, v7

    .line 103
    mul-float/2addr v8, v6

    .line 104
    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    iget v2, v2, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 109
    .line 110
    mul-float/2addr v6, v2

    .line 111
    iget v2, p0, LR1/h;->u:F

    .line 112
    .line 113
    mul-float/2addr v6, v2

    .line 114
    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    mul-float/2addr v0, v7

    .line 119
    iget v2, p0, LR1/h;->u:F

    .line 120
    .line 121
    mul-float/2addr v0, v2

    .line 122
    new-instance v2, Landroid/graphics/RectF;

    .line 123
    .line 124
    float-to-int v7, v5

    .line 125
    int-to-float v7, v7

    .line 126
    float-to-int v9, v8

    .line 127
    int-to-float v9, v9

    .line 128
    add-float/2addr v5, v6

    .line 129
    float-to-int v5, v5

    .line 130
    int-to-float v5, v5

    .line 131
    add-float/2addr v8, v0

    .line 132
    float-to-int v0, v8

    .line 133
    int-to-float v0, v0

    .line 134
    invoke-direct {v2, v7, v9, v5, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 135
    .line 136
    .line 137
    iget v0, p0, LR1/h;->s:F

    .line 138
    .line 139
    add-float/2addr v0, v3

    .line 140
    iget v5, p0, LR1/h;->t:F

    .line 141
    .line 142
    add-float/2addr v5, v1

    .line 143
    iget v6, v2, Landroid/graphics/RectF;->left:F

    .line 144
    .line 145
    add-float/2addr v6, v0

    .line 146
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    int-to-float v7, v7

    .line 151
    cmpl-float v6, v6, v7

    .line 152
    .line 153
    if-gez v6, :cond_3

    .line 154
    .line 155
    iget v6, v2, Landroid/graphics/RectF;->right:F

    .line 156
    .line 157
    add-float/2addr v0, v6

    .line 158
    const/4 v6, 0x0

    .line 159
    cmpg-float v0, v0, v6

    .line 160
    .line 161
    if-lez v0, :cond_3

    .line 162
    .line 163
    iget v0, v2, Landroid/graphics/RectF;->top:F

    .line 164
    .line 165
    add-float/2addr v0, v5

    .line 166
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 167
    .line 168
    .line 169
    move-result v7

    .line 170
    int-to-float v7, v7

    .line 171
    cmpl-float v0, v0, v7

    .line 172
    .line 173
    if-gez v0, :cond_3

    .line 174
    .line 175
    iget v0, v2, Landroid/graphics/RectF;->bottom:F

    .line 176
    .line 177
    add-float/2addr v5, v0

    .line 178
    cmpg-float v0, v5, v6

    .line 179
    .line 180
    if-gtz v0, :cond_2

    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_2
    iget-object v0, p0, LR1/h;->B:Landroid/graphics/Paint;

    .line 184
    .line 185
    invoke-virtual {p1, p2, v4, v2, v0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 186
    .line 187
    .line 188
    neg-float p2, v3

    .line 189
    neg-float v0, v1

    .line 190
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :cond_3
    :goto_1
    neg-float p2, v3

    .line 195
    neg-float v0, v1

    .line 196
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 197
    .line 198
    .line 199
    return-void
.end method

.method public final i(FF)I
    .locals 4

    .line 1
    iget-boolean v0, p0, LR1/h;->F:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move p1, p2

    .line 6
    :cond_0
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    :goto_0
    int-to-float p2, p2

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    goto :goto_0

    .line 19
    :goto_1
    const/high16 v0, -0x40800000    # -1.0f

    .line 20
    .line 21
    cmpl-float v0, p1, v0

    .line 22
    .line 23
    if-lez v0, :cond_2

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    return p1

    .line 27
    :cond_2
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 28
    .line 29
    iget v1, p0, LR1/h;->u:F

    .line 30
    .line 31
    iget v2, v0, LR1/k;->p:F

    .line 32
    .line 33
    mul-float/2addr v2, v1

    .line 34
    neg-float v2, v2

    .line 35
    add-float/2addr v2, p2

    .line 36
    const/high16 v3, 0x3f800000    # 1.0f

    .line 37
    .line 38
    add-float/2addr v2, v3

    .line 39
    cmpg-float v2, p1, v2

    .line 40
    .line 41
    if-gez v2, :cond_3

    .line 42
    .line 43
    iget p1, v0, LR1/k;->c:I

    .line 44
    .line 45
    add-int/lit8 p1, p1, -0x1

    .line 46
    .line 47
    return p1

    .line 48
    :cond_3
    const/high16 v2, 0x40000000    # 2.0f

    .line 49
    .line 50
    div-float/2addr p2, v2

    .line 51
    sub-float/2addr p1, p2

    .line 52
    neg-float p1, p1

    .line 53
    invoke-virtual {v0, p1, v1}, LR1/k;->c(FF)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    return p1
.end method

.method public final j(I)I
    .locals 5

    .line 1
    iget-boolean v0, p0, LR1/h;->J:Z

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    if-gez p1, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    iget-boolean v0, p0, LR1/h;->F:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget v0, p0, LR1/h;->t:F

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget v0, p0, LR1/h;->s:F

    .line 16
    .line 17
    :goto_0
    iget-object v1, p0, LR1/h;->q:LR1/k;

    .line 18
    .line 19
    iget v2, p0, LR1/h;->u:F

    .line 20
    .line 21
    invoke-virtual {v1, v2, p1}, LR1/k;->e(FI)F

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    neg-float v1, v1

    .line 26
    iget-boolean v2, p0, LR1/h;->F:Z

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    :goto_1
    iget-object v3, p0, LR1/h;->q:LR1/k;

    .line 40
    .line 41
    iget v4, p0, LR1/h;->u:F

    .line 42
    .line 43
    invoke-virtual {v3, v4, p1}, LR1/k;->d(FI)F

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    int-to-float v2, v2

    .line 48
    cmpl-float v3, v2, p1

    .line 49
    .line 50
    if-ltz v3, :cond_3

    .line 51
    .line 52
    const/4 p1, 0x2

    .line 53
    return p1

    .line 54
    :cond_3
    cmpl-float v3, v0, v1

    .line 55
    .line 56
    if-ltz v3, :cond_4

    .line 57
    .line 58
    const/4 p1, 0x1

    .line 59
    return p1

    .line 60
    :cond_4
    sub-float/2addr v1, p1

    .line 61
    sub-float/2addr v0, v2

    .line 62
    cmpl-float p1, v1, v0

    .line 63
    .line 64
    if-lez p1, :cond_5

    .line 65
    .line 66
    const/4 p1, 0x3

    .line 67
    return p1

    .line 68
    :cond_5
    :goto_2
    const/4 p1, 0x4

    .line 69
    return p1
.end method

.method public final k(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-gtz p1, :cond_1

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_1
    iget v1, v0, LR1/k;->c:I

    .line 11
    .line 12
    if-lt p1, v1, :cond_2

    .line 13
    .line 14
    add-int/lit8 p1, v1, -0x1

    .line 15
    .line 16
    :cond_2
    :goto_0
    if-nez p1, :cond_3

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_3
    iget v1, p0, LR1/h;->u:F

    .line 21
    .line 22
    invoke-virtual {v0, v1, p1}, LR1/k;->e(FI)F

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    neg-float v0, v0

    .line 27
    :goto_1
    iget-boolean v1, p0, LR1/h;->F:Z

    .line 28
    .line 29
    if-eqz v1, :cond_4

    .line 30
    .line 31
    iget v1, p0, LR1/h;->s:F

    .line 32
    .line 33
    invoke-virtual {p0, v1, v0}, LR1/h;->n(FF)V

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_4
    iget v1, p0, LR1/h;->t:F

    .line 38
    .line 39
    invoke-virtual {p0, v0, v1}, LR1/h;->n(FF)V

    .line 40
    .line 41
    .line 42
    :goto_2
    invoke-virtual {p0, p1}, LR1/h;->q(I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final l()V
    .locals 3

    .line 1
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 2
    .line 3
    iget v0, v0, LR1/k;->c:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-boolean v0, p0, LR1/h;->F:Z

    .line 9
    .line 10
    const/high16 v1, 0x40000000    # 2.0f

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget v0, p0, LR1/h;->t:F

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    :goto_0
    int-to-float v2, v2

    .line 21
    div-float/2addr v2, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget v0, p0, LR1/h;->s:F

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    iget-object v1, p0, LR1/h;->q:LR1/k;

    .line 31
    .line 32
    sub-float/2addr v0, v2

    .line 33
    neg-float v0, v0

    .line 34
    iget v2, p0, LR1/h;->u:F

    .line 35
    .line 36
    invoke-virtual {v1, v0, v2}, LR1/k;->c(FF)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-ltz v0, :cond_2

    .line 41
    .line 42
    iget-object v1, p0, LR1/h;->q:LR1/k;

    .line 43
    .line 44
    iget v1, v1, LR1/k;->c:I

    .line 45
    .line 46
    add-int/lit8 v1, v1, -0x1

    .line 47
    .line 48
    if-gt v0, v1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0}, LR1/h;->getCurrentPage()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eq v0, v1, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0, v0}, LR1/h;->q(I)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    invoke-virtual {p0}, LR1/h;->m()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final m()V
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, LR1/h;->q:LR1/k;

    .line 4
    .line 5
    if-eqz v0, :cond_28

    .line 6
    .line 7
    iget-object v0, v1, LR1/h;->y:LR1/m;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_16

    .line 12
    .line 13
    :cond_0
    const/4 v2, 0x1

    .line 14
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, v1, LR1/h;->n:LB2/b;

    .line 18
    .line 19
    iget-object v3, v0, LB2/b;->o:Ljava/lang/Object;

    .line 20
    .line 21
    monitor-enter v3

    .line 22
    :try_start_0
    iget-object v4, v0, LB2/b;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v4, Ljava/util/PriorityQueue;

    .line 25
    .line 26
    iget-object v5, v0, LB2/b;->m:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v5, Ljava/util/PriorityQueue;

    .line 29
    .line 30
    invoke-virtual {v4, v5}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 31
    .line 32
    .line 33
    iget-object v0, v0, LB2/b;->m:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Ljava/util/PriorityQueue;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->clear()V

    .line 38
    .line 39
    .line 40
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 41
    iget-object v0, v1, LR1/h;->z:LR1/j;

    .line 42
    .line 43
    iput v2, v0, LR1/j;->b:I

    .line 44
    .line 45
    iget-object v3, v0, LR1/j;->a:LR1/h;

    .line 46
    .line 47
    invoke-virtual {v3}, LR1/h;->getCurrentXOffset()F

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    const/4 v4, 0x0

    .line 52
    cmpl-float v5, v3, v4

    .line 53
    .line 54
    if-lez v5, :cond_1

    .line 55
    .line 56
    move v3, v4

    .line 57
    :cond_1
    neg-float v3, v3

    .line 58
    iput v3, v0, LR1/j;->c:F

    .line 59
    .line 60
    iget-object v3, v0, LR1/j;->a:LR1/h;

    .line 61
    .line 62
    invoke-virtual {v3}, LR1/h;->getCurrentYOffset()F

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    cmpl-float v5, v3, v4

    .line 67
    .line 68
    if-lez v5, :cond_2

    .line 69
    .line 70
    move v3, v4

    .line 71
    :cond_2
    neg-float v3, v3

    .line 72
    iput v3, v0, LR1/j;->d:F

    .line 73
    .line 74
    iget v3, v0, LR1/j;->j:I

    .line 75
    .line 76
    int-to-float v3, v3

    .line 77
    iget v5, v0, LR1/j;->c:F

    .line 78
    .line 79
    neg-float v5, v5

    .line 80
    add-float v6, v5, v3

    .line 81
    .line 82
    iget-object v7, v0, LR1/j;->a:LR1/h;

    .line 83
    .line 84
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    int-to-float v7, v7

    .line 89
    sub-float/2addr v5, v7

    .line 90
    sub-float/2addr v5, v3

    .line 91
    iget v7, v0, LR1/j;->d:F

    .line 92
    .line 93
    neg-float v7, v7

    .line 94
    add-float v8, v7, v3

    .line 95
    .line 96
    iget-object v9, v0, LR1/j;->a:LR1/h;

    .line 97
    .line 98
    invoke-virtual {v9}, Landroid/view/View;->getHeight()I

    .line 99
    .line 100
    .line 101
    move-result v9

    .line 102
    int-to-float v9, v9

    .line 103
    sub-float/2addr v7, v9

    .line 104
    sub-float/2addr v7, v3

    .line 105
    iget-object v3, v0, LR1/j;->a:LR1/h;

    .line 106
    .line 107
    cmpl-float v9, v6, v4

    .line 108
    .line 109
    if-lez v9, :cond_3

    .line 110
    .line 111
    move v6, v4

    .line 112
    :cond_3
    neg-float v6, v6

    .line 113
    cmpl-float v9, v8, v4

    .line 114
    .line 115
    if-lez v9, :cond_4

    .line 116
    .line 117
    move v8, v4

    .line 118
    :cond_4
    neg-float v8, v8

    .line 119
    cmpl-float v9, v5, v4

    .line 120
    .line 121
    if-lez v9, :cond_5

    .line 122
    .line 123
    move v5, v4

    .line 124
    :cond_5
    neg-float v5, v5

    .line 125
    cmpl-float v9, v7, v4

    .line 126
    .line 127
    if-lez v9, :cond_6

    .line 128
    .line 129
    move v7, v4

    .line 130
    :cond_6
    neg-float v7, v7

    .line 131
    iget-boolean v9, v3, LR1/h;->F:Z

    .line 132
    .line 133
    if-eqz v9, :cond_7

    .line 134
    .line 135
    move v10, v8

    .line 136
    goto :goto_0

    .line 137
    :cond_7
    move v10, v6

    .line 138
    :goto_0
    if-eqz v9, :cond_8

    .line 139
    .line 140
    move v9, v7

    .line 141
    goto :goto_1

    .line 142
    :cond_8
    move v9, v5

    .line 143
    :goto_1
    iget-object v11, v3, LR1/h;->q:LR1/k;

    .line 144
    .line 145
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 146
    .line 147
    .line 148
    move-result v12

    .line 149
    invoke-virtual {v11, v10, v12}, LR1/k;->c(FF)I

    .line 150
    .line 151
    .line 152
    move-result v10

    .line 153
    iget-object v11, v3, LR1/h;->q:LR1/k;

    .line 154
    .line 155
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 156
    .line 157
    .line 158
    move-result v12

    .line 159
    invoke-virtual {v11, v9, v12}, LR1/k;->c(FF)I

    .line 160
    .line 161
    .line 162
    move-result v9

    .line 163
    sub-int v11, v9, v10

    .line 164
    .line 165
    add-int/2addr v11, v2

    .line 166
    new-instance v12, Ljava/util/LinkedList;

    .line 167
    .line 168
    invoke-direct {v12}, Ljava/util/LinkedList;-><init>()V

    .line 169
    .line 170
    .line 171
    move v13, v10

    .line 172
    :goto_2
    if-gt v13, v9, :cond_14

    .line 173
    .line 174
    move/from16 v16, v4

    .line 175
    .line 176
    new-instance v4, LR1/i;

    .line 177
    .line 178
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 179
    .line 180
    .line 181
    const/high16 v17, 0x43800000    # 256.0f

    .line 182
    .line 183
    new-instance v14, LE/n;

    .line 184
    .line 185
    const/high16 v18, 0x3f800000    # 1.0f

    .line 186
    .line 187
    const/4 v15, 0x1

    .line 188
    invoke-direct {v14, v15}, LE/n;-><init>(I)V

    .line 189
    .line 190
    .line 191
    iput-object v14, v4, LR1/i;->b:LE/n;

    .line 192
    .line 193
    new-instance v15, LE/n;

    .line 194
    .line 195
    const/4 v2, 0x2

    .line 196
    invoke-direct {v15, v2}, LE/n;-><init>(I)V

    .line 197
    .line 198
    .line 199
    iput-object v15, v4, LR1/i;->c:LE/n;

    .line 200
    .line 201
    new-instance v2, LE/n;

    .line 202
    .line 203
    const/4 v1, 0x2

    .line 204
    invoke-direct {v2, v1}, LE/n;-><init>(I)V

    .line 205
    .line 206
    .line 207
    iput-object v2, v4, LR1/i;->d:LE/n;

    .line 208
    .line 209
    iput v13, v4, LR1/i;->a:I

    .line 210
    .line 211
    if-ne v13, v10, :cond_b

    .line 212
    .line 213
    const/4 v1, 0x1

    .line 214
    if-ne v11, v1, :cond_9

    .line 215
    .line 216
    move/from16 v20, v5

    .line 217
    .line 218
    move/from16 v23, v6

    .line 219
    .line 220
    move/from16 v22, v7

    .line 221
    .line 222
    :goto_3
    move/from16 v21, v8

    .line 223
    .line 224
    goto/16 :goto_7

    .line 225
    .line 226
    :cond_9
    iget-object v1, v3, LR1/h;->q:LR1/k;

    .line 227
    .line 228
    move/from16 v20, v5

    .line 229
    .line 230
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 231
    .line 232
    .line 233
    move-result v5

    .line 234
    invoke-virtual {v1, v5, v13}, LR1/k;->e(FI)F

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    iget-object v5, v3, LR1/h;->q:LR1/k;

    .line 239
    .line 240
    move/from16 v21, v1

    .line 241
    .line 242
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    invoke-virtual {v5, v1, v13}, LR1/k;->g(FI)Lcom/shockwave/pdfium/util/SizeF;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    iget-boolean v5, v3, LR1/h;->F:Z

    .line 251
    .line 252
    if-eqz v5, :cond_a

    .line 253
    .line 254
    iget v1, v1, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 255
    .line 256
    add-float v1, v21, v1

    .line 257
    .line 258
    move v5, v1

    .line 259
    move/from16 v1, v20

    .line 260
    .line 261
    goto :goto_4

    .line 262
    :cond_a
    iget v1, v1, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 263
    .line 264
    add-float v1, v21, v1

    .line 265
    .line 266
    move v5, v7

    .line 267
    :goto_4
    move/from16 v22, v5

    .line 268
    .line 269
    move/from16 v23, v6

    .line 270
    .line 271
    move/from16 v21, v8

    .line 272
    .line 273
    move v5, v1

    .line 274
    goto :goto_7

    .line 275
    :cond_b
    move/from16 v20, v5

    .line 276
    .line 277
    if-ne v13, v9, :cond_d

    .line 278
    .line 279
    iget-object v1, v3, LR1/h;->q:LR1/k;

    .line 280
    .line 281
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 282
    .line 283
    .line 284
    move-result v5

    .line 285
    invoke-virtual {v1, v5, v13}, LR1/k;->e(FI)F

    .line 286
    .line 287
    .line 288
    move-result v1

    .line 289
    iget-boolean v5, v3, LR1/h;->F:Z

    .line 290
    .line 291
    if-eqz v5, :cond_c

    .line 292
    .line 293
    move v5, v1

    .line 294
    move v1, v6

    .line 295
    goto :goto_5

    .line 296
    :cond_c
    move v5, v8

    .line 297
    :goto_5
    move/from16 v23, v1

    .line 298
    .line 299
    move/from16 v21, v5

    .line 300
    .line 301
    move/from16 v22, v7

    .line 302
    .line 303
    :goto_6
    move/from16 v5, v20

    .line 304
    .line 305
    goto :goto_7

    .line 306
    :cond_d
    iget-object v1, v3, LR1/h;->q:LR1/k;

    .line 307
    .line 308
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 309
    .line 310
    .line 311
    move-result v5

    .line 312
    invoke-virtual {v1, v5, v13}, LR1/k;->e(FI)F

    .line 313
    .line 314
    .line 315
    move-result v1

    .line 316
    iget-object v5, v3, LR1/h;->q:LR1/k;

    .line 317
    .line 318
    move/from16 v21, v1

    .line 319
    .line 320
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    invoke-virtual {v5, v1, v13}, LR1/k;->g(FI)Lcom/shockwave/pdfium/util/SizeF;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    iget-boolean v5, v3, LR1/h;->F:Z

    .line 329
    .line 330
    if-eqz v5, :cond_e

    .line 331
    .line 332
    iget v1, v1, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 333
    .line 334
    add-float v5, v21, v1

    .line 335
    .line 336
    move/from16 v22, v5

    .line 337
    .line 338
    move/from16 v23, v6

    .line 339
    .line 340
    goto :goto_6

    .line 341
    :cond_e
    iget v1, v1, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 342
    .line 343
    add-float v1, v21, v1

    .line 344
    .line 345
    move v5, v1

    .line 346
    move/from16 v22, v7

    .line 347
    .line 348
    move/from16 v23, v21

    .line 349
    .line 350
    goto/16 :goto_3

    .line 351
    .line 352
    :goto_7
    iget v1, v4, LR1/i;->a:I

    .line 353
    .line 354
    move/from16 v24, v5

    .line 355
    .line 356
    iget-object v5, v3, LR1/h;->q:LR1/k;

    .line 357
    .line 358
    invoke-virtual {v5, v1}, LR1/k;->f(I)Lcom/shockwave/pdfium/util/SizeF;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    iget v5, v1, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 363
    .line 364
    div-float v5, v18, v5

    .line 365
    .line 366
    iget v1, v1, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 367
    .line 368
    div-float v1, v18, v1

    .line 369
    .line 370
    mul-float v1, v1, v17

    .line 371
    .line 372
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 373
    .line 374
    .line 375
    move-result v25

    .line 376
    div-float v1, v1, v25

    .line 377
    .line 378
    mul-float v5, v5, v17

    .line 379
    .line 380
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 381
    .line 382
    .line 383
    move-result v17

    .line 384
    div-float v5, v5, v17

    .line 385
    .line 386
    div-float v1, v18, v1

    .line 387
    .line 388
    move/from16 v17, v5

    .line 389
    .line 390
    move/from16 v25, v6

    .line 391
    .line 392
    float-to-double v5, v1

    .line 393
    const-wide v26, 0x40d0003fffffffffL    # 16384.999999999996

    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    add-double v5, v5, v26

    .line 399
    .line 400
    double-to-int v1, v5

    .line 401
    add-int/lit16 v1, v1, -0x4000

    .line 402
    .line 403
    iput v1, v14, LE/n;->b:I

    .line 404
    .line 405
    div-float v1, v18, v17

    .line 406
    .line 407
    float-to-double v5, v1

    .line 408
    add-double v5, v5, v26

    .line 409
    .line 410
    double-to-int v1, v5

    .line 411
    add-int/lit16 v1, v1, -0x4000

    .line 412
    .line 413
    iput v1, v14, LE/n;->c:I

    .line 414
    .line 415
    iget-object v1, v3, LR1/h;->q:LR1/k;

    .line 416
    .line 417
    iget v5, v4, LR1/i;->a:I

    .line 418
    .line 419
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 420
    .line 421
    .line 422
    move-result v6

    .line 423
    invoke-virtual {v1, v6, v5}, LR1/k;->g(FI)Lcom/shockwave/pdfium/util/SizeF;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    iget v5, v1, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 428
    .line 429
    iget v6, v14, LE/n;->b:I

    .line 430
    .line 431
    int-to-float v6, v6

    .line 432
    div-float/2addr v5, v6

    .line 433
    iget v1, v1, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 434
    .line 435
    iget v6, v14, LE/n;->c:I

    .line 436
    .line 437
    int-to-float v6, v6

    .line 438
    div-float/2addr v1, v6

    .line 439
    iget-object v6, v3, LR1/h;->q:LR1/k;

    .line 440
    .line 441
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 442
    .line 443
    .line 444
    move-result v14

    .line 445
    invoke-virtual {v6, v14, v13}, LR1/k;->h(FI)F

    .line 446
    .line 447
    .line 448
    move-result v6

    .line 449
    iget-boolean v14, v3, LR1/h;->F:Z

    .line 450
    .line 451
    if-eqz v14, :cond_11

    .line 452
    .line 453
    iget-object v14, v3, LR1/h;->q:LR1/k;

    .line 454
    .line 455
    move/from16 v17, v1

    .line 456
    .line 457
    iget v1, v4, LR1/i;->a:I

    .line 458
    .line 459
    move/from16 v18, v5

    .line 460
    .line 461
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 462
    .line 463
    .line 464
    move-result v5

    .line 465
    invoke-virtual {v14, v5, v1}, LR1/k;->e(FI)F

    .line 466
    .line 467
    .line 468
    move-result v1

    .line 469
    sub-float v21, v21, v1

    .line 470
    .line 471
    invoke-static/range {v21 .. v21}, Ljava/lang/Math;->abs(F)F

    .line 472
    .line 473
    .line 474
    move-result v1

    .line 475
    div-float v1, v1, v18

    .line 476
    .line 477
    invoke-static {v1}, LV/i;->i(F)I

    .line 478
    .line 479
    .line 480
    move-result v1

    .line 481
    iput v1, v15, LE/n;->b:I

    .line 482
    .line 483
    sub-float v23, v23, v6

    .line 484
    .line 485
    cmpg-float v1, v23, v16

    .line 486
    .line 487
    if-gez v1, :cond_f

    .line 488
    .line 489
    move/from16 v23, v16

    .line 490
    .line 491
    :cond_f
    div-float v23, v23, v17

    .line 492
    .line 493
    invoke-static/range {v23 .. v23}, LV/i;->i(F)I

    .line 494
    .line 495
    .line 496
    move-result v1

    .line 497
    iput v1, v15, LE/n;->c:I

    .line 498
    .line 499
    iget-object v1, v3, LR1/h;->q:LR1/k;

    .line 500
    .line 501
    iget v5, v4, LR1/i;->a:I

    .line 502
    .line 503
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 504
    .line 505
    .line 506
    move-result v14

    .line 507
    invoke-virtual {v1, v14, v5}, LR1/k;->e(FI)F

    .line 508
    .line 509
    .line 510
    move-result v1

    .line 511
    sub-float v22, v22, v1

    .line 512
    .line 513
    invoke-static/range {v22 .. v22}, Ljava/lang/Math;->abs(F)F

    .line 514
    .line 515
    .line 516
    move-result v1

    .line 517
    div-float v1, v1, v18

    .line 518
    .line 519
    float-to-double v14, v1

    .line 520
    add-double v14, v14, v26

    .line 521
    .line 522
    double-to-int v1, v14

    .line 523
    add-int/lit16 v1, v1, -0x4000

    .line 524
    .line 525
    iput v1, v2, LE/n;->b:I

    .line 526
    .line 527
    sub-float v5, v24, v6

    .line 528
    .line 529
    cmpg-float v1, v5, v16

    .line 530
    .line 531
    if-gez v1, :cond_10

    .line 532
    .line 533
    move/from16 v5, v16

    .line 534
    .line 535
    :cond_10
    div-float v5, v5, v17

    .line 536
    .line 537
    invoke-static {v5}, LV/i;->i(F)I

    .line 538
    .line 539
    .line 540
    move-result v1

    .line 541
    iput v1, v2, LE/n;->c:I

    .line 542
    .line 543
    goto :goto_8

    .line 544
    :cond_11
    move/from16 v17, v1

    .line 545
    .line 546
    move/from16 v18, v5

    .line 547
    .line 548
    iget-object v1, v3, LR1/h;->q:LR1/k;

    .line 549
    .line 550
    iget v5, v4, LR1/i;->a:I

    .line 551
    .line 552
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 553
    .line 554
    .line 555
    move-result v14

    .line 556
    invoke-virtual {v1, v14, v5}, LR1/k;->e(FI)F

    .line 557
    .line 558
    .line 559
    move-result v1

    .line 560
    sub-float v23, v23, v1

    .line 561
    .line 562
    invoke-static/range {v23 .. v23}, Ljava/lang/Math;->abs(F)F

    .line 563
    .line 564
    .line 565
    move-result v1

    .line 566
    div-float v1, v1, v17

    .line 567
    .line 568
    invoke-static {v1}, LV/i;->i(F)I

    .line 569
    .line 570
    .line 571
    move-result v1

    .line 572
    iput v1, v15, LE/n;->c:I

    .line 573
    .line 574
    sub-float v21, v21, v6

    .line 575
    .line 576
    cmpg-float v1, v21, v16

    .line 577
    .line 578
    if-gez v1, :cond_12

    .line 579
    .line 580
    move/from16 v21, v16

    .line 581
    .line 582
    :cond_12
    div-float v21, v21, v18

    .line 583
    .line 584
    invoke-static/range {v21 .. v21}, LV/i;->i(F)I

    .line 585
    .line 586
    .line 587
    move-result v1

    .line 588
    iput v1, v15, LE/n;->b:I

    .line 589
    .line 590
    iget-object v1, v3, LR1/h;->q:LR1/k;

    .line 591
    .line 592
    iget v5, v4, LR1/i;->a:I

    .line 593
    .line 594
    invoke-virtual {v3}, LR1/h;->getZoom()F

    .line 595
    .line 596
    .line 597
    move-result v14

    .line 598
    invoke-virtual {v1, v14, v5}, LR1/k;->e(FI)F

    .line 599
    .line 600
    .line 601
    move-result v1

    .line 602
    sub-float v5, v24, v1

    .line 603
    .line 604
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 605
    .line 606
    .line 607
    move-result v1

    .line 608
    div-float v1, v1, v17

    .line 609
    .line 610
    invoke-static {v1}, LV/i;->i(F)I

    .line 611
    .line 612
    .line 613
    move-result v1

    .line 614
    iput v1, v2, LE/n;->c:I

    .line 615
    .line 616
    sub-float v22, v22, v6

    .line 617
    .line 618
    cmpg-float v1, v22, v16

    .line 619
    .line 620
    if-gez v1, :cond_13

    .line 621
    .line 622
    move/from16 v22, v16

    .line 623
    .line 624
    :cond_13
    div-float v22, v22, v18

    .line 625
    .line 626
    invoke-static/range {v22 .. v22}, LV/i;->i(F)I

    .line 627
    .line 628
    .line 629
    move-result v1

    .line 630
    iput v1, v2, LE/n;->b:I

    .line 631
    .line 632
    :goto_8
    invoke-virtual {v12, v4}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 633
    .line 634
    .line 635
    add-int/lit8 v13, v13, 0x1

    .line 636
    .line 637
    const/4 v2, 0x1

    .line 638
    move-object/from16 v1, p0

    .line 639
    .line 640
    move/from16 v4, v16

    .line 641
    .line 642
    move/from16 v5, v20

    .line 643
    .line 644
    move/from16 v6, v25

    .line 645
    .line 646
    goto/16 :goto_2

    .line 647
    .line 648
    :cond_14
    move/from16 v16, v4

    .line 649
    .line 650
    const/high16 v17, 0x43800000    # 256.0f

    .line 651
    .line 652
    const/high16 v18, 0x3f800000    # 1.0f

    .line 653
    .line 654
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 655
    .line 656
    .line 657
    move-result-object v1

    .line 658
    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 659
    .line 660
    .line 661
    move-result v2

    .line 662
    if-eqz v2, :cond_17

    .line 663
    .line 664
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 665
    .line 666
    .line 667
    move-result-object v2

    .line 668
    check-cast v2, LR1/i;

    .line 669
    .line 670
    iget v4, v2, LR1/i;->a:I

    .line 671
    .line 672
    iget-object v2, v0, LR1/j;->a:LR1/h;

    .line 673
    .line 674
    iget-object v2, v2, LR1/h;->q:LR1/k;

    .line 675
    .line 676
    invoke-virtual {v2, v4}, LR1/k;->f(I)Lcom/shockwave/pdfium/util/SizeF;

    .line 677
    .line 678
    .line 679
    move-result-object v2

    .line 680
    iget v3, v2, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 681
    .line 682
    sget v5, Lk2/a;->c:F

    .line 683
    .line 684
    mul-float v9, v3, v5

    .line 685
    .line 686
    iget v2, v2, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 687
    .line 688
    mul-float/2addr v2, v5

    .line 689
    iget-object v3, v0, LR1/j;->a:LR1/h;

    .line 690
    .line 691
    iget-object v10, v3, LR1/h;->n:LB2/b;

    .line 692
    .line 693
    iget-object v6, v0, LR1/j;->i:Landroid/graphics/RectF;

    .line 694
    .line 695
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 696
    .line 697
    .line 698
    new-instance v3, LV1/b;

    .line 699
    .line 700
    const/4 v7, 0x1

    .line 701
    const/4 v8, 0x0

    .line 702
    const/4 v5, 0x0

    .line 703
    invoke-direct/range {v3 .. v8}, LV1/b;-><init>(ILandroid/graphics/Bitmap;Landroid/graphics/RectF;ZI)V

    .line 704
    .line 705
    .line 706
    iget-object v5, v10, LB2/b;->n:Ljava/lang/Object;

    .line 707
    .line 708
    check-cast v5, Ljava/util/ArrayList;

    .line 709
    .line 710
    monitor-enter v5

    .line 711
    :try_start_1
    iget-object v6, v10, LB2/b;->n:Ljava/lang/Object;

    .line 712
    .line 713
    check-cast v6, Ljava/util/ArrayList;

    .line 714
    .line 715
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 716
    .line 717
    .line 718
    move-result-object v6

    .line 719
    :cond_15
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 720
    .line 721
    .line 722
    move-result v7

    .line 723
    if-eqz v7, :cond_16

    .line 724
    .line 725
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 726
    .line 727
    .line 728
    move-result-object v7

    .line 729
    check-cast v7, LV1/b;

    .line 730
    .line 731
    invoke-virtual {v7, v3}, LV1/b;->equals(Ljava/lang/Object;)Z

    .line 732
    .line 733
    .line 734
    move-result v7

    .line 735
    if-eqz v7, :cond_15

    .line 736
    .line 737
    monitor-exit v5

    .line 738
    goto :goto_9

    .line 739
    :catchall_0
    move-exception v0

    .line 740
    goto :goto_a

    .line 741
    :cond_16
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 742
    iget-object v3, v0, LR1/j;->a:LR1/h;

    .line 743
    .line 744
    iget-object v5, v3, LR1/h;->y:LR1/m;

    .line 745
    .line 746
    iget-object v7, v0, LR1/j;->i:Landroid/graphics/RectF;

    .line 747
    .line 748
    iget-boolean v10, v3, LR1/h;->L:Z

    .line 749
    .line 750
    iget-boolean v11, v3, LR1/h;->M:Z

    .line 751
    .line 752
    const/4 v8, 0x1

    .line 753
    move v3, v9

    .line 754
    const/4 v9, 0x0

    .line 755
    move-object v6, v5

    .line 756
    move v5, v3

    .line 757
    move-object v3, v6

    .line 758
    move v6, v2

    .line 759
    invoke-virtual/range {v3 .. v11}, LR1/m;->a(IFFLandroid/graphics/RectF;ZIZZ)V

    .line 760
    .line 761
    .line 762
    goto :goto_9

    .line 763
    :goto_a
    :try_start_2
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 764
    throw v0

    .line 765
    :cond_17
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 766
    .line 767
    .line 768
    move-result-object v1

    .line 769
    const/4 v3, 0x0

    .line 770
    :goto_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 771
    .line 772
    .line 773
    move-result v4

    .line 774
    if-eqz v4, :cond_27

    .line 775
    .line 776
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object v4

    .line 780
    check-cast v4, LR1/i;

    .line 781
    .line 782
    iget-object v5, v4, LR1/i;->b:LE/n;

    .line 783
    .line 784
    iget v6, v5, LE/n;->c:I

    .line 785
    .line 786
    int-to-float v6, v6

    .line 787
    div-float v15, v18, v6

    .line 788
    .line 789
    iput v15, v0, LR1/j;->e:F

    .line 790
    .line 791
    iget v5, v5, LE/n;->b:I

    .line 792
    .line 793
    int-to-float v5, v5

    .line 794
    div-float v5, v18, v5

    .line 795
    .line 796
    iput v5, v0, LR1/j;->f:F

    .line 797
    .line 798
    div-float v14, v17, v15

    .line 799
    .line 800
    iput v14, v0, LR1/j;->g:F

    .line 801
    .line 802
    div-float v14, v17, v5

    .line 803
    .line 804
    iput v14, v0, LR1/j;->h:F

    .line 805
    .line 806
    iget v6, v4, LR1/i;->a:I

    .line 807
    .line 808
    iget-object v5, v4, LR1/i;->c:LE/n;

    .line 809
    .line 810
    iget v7, v5, LE/n;->b:I

    .line 811
    .line 812
    iget-object v4, v4, LR1/i;->d:LE/n;

    .line 813
    .line 814
    iget v14, v4, LE/n;->b:I

    .line 815
    .line 816
    iget v15, v5, LE/n;->c:I

    .line 817
    .line 818
    iget v4, v4, LE/n;->c:I

    .line 819
    .line 820
    rsub-int/lit8 v11, v3, 0x78

    .line 821
    .line 822
    move v12, v7

    .line 823
    const/4 v5, 0x0

    .line 824
    :goto_c
    if-gt v12, v14, :cond_25

    .line 825
    .line 826
    move v13, v15

    .line 827
    :goto_d
    move/from16 v20, v5

    .line 828
    .line 829
    if-gt v13, v4, :cond_24

    .line 830
    .line 831
    iget v5, v0, LR1/j;->e:F

    .line 832
    .line 833
    iget v7, v0, LR1/j;->f:F

    .line 834
    .line 835
    int-to-float v8, v13

    .line 836
    mul-float/2addr v8, v5

    .line 837
    int-to-float v9, v12

    .line 838
    mul-float/2addr v9, v7

    .line 839
    iget v10, v0, LR1/j;->g:F

    .line 840
    .line 841
    iget v2, v0, LR1/j;->h:F

    .line 842
    .line 843
    add-float v22, v8, v5

    .line 844
    .line 845
    cmpl-float v22, v22, v18

    .line 846
    .line 847
    if-lez v22, :cond_18

    .line 848
    .line 849
    sub-float v5, v18, v8

    .line 850
    .line 851
    :cond_18
    add-float v22, v9, v7

    .line 852
    .line 853
    cmpl-float v22, v22, v18

    .line 854
    .line 855
    if-lez v22, :cond_19

    .line 856
    .line 857
    sub-float v7, v18, v9

    .line 858
    .line 859
    :cond_19
    mul-float v22, v10, v5

    .line 860
    .line 861
    mul-float/2addr v2, v7

    .line 862
    new-instance v10, Landroid/graphics/RectF;

    .line 863
    .line 864
    add-float/2addr v5, v8

    .line 865
    add-float/2addr v7, v9

    .line 866
    invoke-direct {v10, v8, v9, v5, v7}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 867
    .line 868
    .line 869
    cmpl-float v5, v22, v16

    .line 870
    .line 871
    if-lez v5, :cond_21

    .line 872
    .line 873
    cmpl-float v5, v2, v16

    .line 874
    .line 875
    if-lez v5, :cond_21

    .line 876
    .line 877
    iget-object v5, v0, LR1/j;->a:LR1/h;

    .line 878
    .line 879
    iget-object v5, v5, LR1/h;->n:LB2/b;

    .line 880
    .line 881
    iget v7, v0, LR1/j;->b:I

    .line 882
    .line 883
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 884
    .line 885
    .line 886
    move-object v8, v5

    .line 887
    new-instance v5, LV1/b;

    .line 888
    .line 889
    const/4 v9, 0x0

    .line 890
    move-object/from16 v23, v8

    .line 891
    .line 892
    move-object v8, v10

    .line 893
    const/4 v10, 0x0

    .line 894
    move/from16 v24, v7

    .line 895
    .line 896
    const/4 v7, 0x0

    .line 897
    move-object/from16 v25, v1

    .line 898
    .line 899
    move-object/from16 v1, v23

    .line 900
    .line 901
    move/from16 v23, v2

    .line 902
    .line 903
    move/from16 v2, v24

    .line 904
    .line 905
    invoke-direct/range {v5 .. v10}, LV1/b;-><init>(ILandroid/graphics/Bitmap;Landroid/graphics/RectF;ZI)V

    .line 906
    .line 907
    .line 908
    iget-object v7, v1, LB2/b;->o:Ljava/lang/Object;

    .line 909
    .line 910
    monitor-enter v7

    .line 911
    :try_start_3
    iget-object v9, v1, LB2/b;->l:Ljava/lang/Object;

    .line 912
    .line 913
    check-cast v9, Ljava/util/PriorityQueue;

    .line 914
    .line 915
    invoke-virtual {v9}, Ljava/util/PriorityQueue;->iterator()Ljava/util/Iterator;

    .line 916
    .line 917
    .line 918
    move-result-object v9

    .line 919
    :cond_1a
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 920
    .line 921
    .line 922
    move-result v10

    .line 923
    const/16 v24, 0x0

    .line 924
    .line 925
    if-eqz v10, :cond_1b

    .line 926
    .line 927
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 928
    .line 929
    .line 930
    move-result-object v10

    .line 931
    check-cast v10, LV1/b;

    .line 932
    .line 933
    invoke-virtual {v10, v5}, LV1/b;->equals(Ljava/lang/Object;)Z

    .line 934
    .line 935
    .line 936
    move-result v26

    .line 937
    if-eqz v26, :cond_1a

    .line 938
    .line 939
    goto :goto_e

    .line 940
    :cond_1b
    move-object/from16 v10, v24

    .line 941
    .line 942
    :goto_e
    if-eqz v10, :cond_1c

    .line 943
    .line 944
    iget-object v5, v1, LB2/b;->l:Ljava/lang/Object;

    .line 945
    .line 946
    check-cast v5, Ljava/util/PriorityQueue;

    .line 947
    .line 948
    invoke-virtual {v5, v10}, Ljava/util/PriorityQueue;->remove(Ljava/lang/Object;)Z

    .line 949
    .line 950
    .line 951
    iput v2, v10, LV1/b;->e:I

    .line 952
    .line 953
    iget-object v1, v1, LB2/b;->m:Ljava/lang/Object;

    .line 954
    .line 955
    check-cast v1, Ljava/util/PriorityQueue;

    .line 956
    .line 957
    invoke-virtual {v1, v10}, Ljava/util/PriorityQueue;->offer(Ljava/lang/Object;)Z

    .line 958
    .line 959
    .line 960
    monitor-exit v7

    .line 961
    const/4 v1, 0x1

    .line 962
    goto :goto_10

    .line 963
    :catchall_1
    move-exception v0

    .line 964
    goto :goto_12

    .line 965
    :cond_1c
    iget-object v1, v1, LB2/b;->m:Ljava/lang/Object;

    .line 966
    .line 967
    check-cast v1, Ljava/util/PriorityQueue;

    .line 968
    .line 969
    invoke-virtual {v1}, Ljava/util/PriorityQueue;->iterator()Ljava/util/Iterator;

    .line 970
    .line 971
    .line 972
    move-result-object v1

    .line 973
    :cond_1d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 974
    .line 975
    .line 976
    move-result v2

    .line 977
    if-eqz v2, :cond_1e

    .line 978
    .line 979
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 980
    .line 981
    .line 982
    move-result-object v2

    .line 983
    check-cast v2, LV1/b;

    .line 984
    .line 985
    invoke-virtual {v2, v5}, LV1/b;->equals(Ljava/lang/Object;)Z

    .line 986
    .line 987
    .line 988
    move-result v9

    .line 989
    if-eqz v9, :cond_1d

    .line 990
    .line 991
    move-object/from16 v24, v2

    .line 992
    .line 993
    :cond_1e
    if-eqz v24, :cond_1f

    .line 994
    .line 995
    const/4 v1, 0x1

    .line 996
    goto :goto_f

    .line 997
    :cond_1f
    const/4 v1, 0x0

    .line 998
    :goto_f
    monitor-exit v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 999
    :goto_10
    if-nez v1, :cond_20

    .line 1000
    .line 1001
    iget-object v1, v0, LR1/j;->a:LR1/h;

    .line 1002
    .line 1003
    iget-object v5, v1, LR1/h;->y:LR1/m;

    .line 1004
    .line 1005
    move v2, v11

    .line 1006
    iget v11, v0, LR1/j;->b:I

    .line 1007
    .line 1008
    move v7, v12

    .line 1009
    iget-boolean v12, v1, LR1/h;->L:Z

    .line 1010
    .line 1011
    iget-boolean v1, v1, LR1/h;->M:Z

    .line 1012
    .line 1013
    const/4 v10, 0x0

    .line 1014
    move v9, v13

    .line 1015
    move v13, v1

    .line 1016
    move v1, v7

    .line 1017
    move/from16 v7, v22

    .line 1018
    .line 1019
    move/from16 v22, v9

    .line 1020
    .line 1021
    move-object v9, v8

    .line 1022
    move/from16 v8, v23

    .line 1023
    .line 1024
    invoke-virtual/range {v5 .. v13}, LR1/m;->a(IFFLandroid/graphics/RectF;ZIZZ)V

    .line 1025
    .line 1026
    .line 1027
    goto :goto_11

    .line 1028
    :cond_20
    move v2, v11

    .line 1029
    move v1, v12

    .line 1030
    move/from16 v22, v13

    .line 1031
    .line 1032
    :goto_11
    iget v5, v0, LR1/j;->b:I

    .line 1033
    .line 1034
    const/16 v19, 0x1

    .line 1035
    .line 1036
    add-int/lit8 v5, v5, 0x1

    .line 1037
    .line 1038
    iput v5, v0, LR1/j;->b:I

    .line 1039
    .line 1040
    move/from16 v5, v19

    .line 1041
    .line 1042
    goto :goto_13

    .line 1043
    :goto_12
    :try_start_4
    monitor-exit v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 1044
    throw v0

    .line 1045
    :cond_21
    move-object/from16 v25, v1

    .line 1046
    .line 1047
    move v2, v11

    .line 1048
    move v1, v12

    .line 1049
    move/from16 v22, v13

    .line 1050
    .line 1051
    const/16 v19, 0x1

    .line 1052
    .line 1053
    const/4 v5, 0x0

    .line 1054
    :goto_13
    if-eqz v5, :cond_22

    .line 1055
    .line 1056
    add-int/lit8 v20, v20, 0x1

    .line 1057
    .line 1058
    :cond_22
    move/from16 v5, v20

    .line 1059
    .line 1060
    if-lt v5, v2, :cond_23

    .line 1061
    .line 1062
    goto :goto_14

    .line 1063
    :cond_23
    add-int/lit8 v13, v22, 0x1

    .line 1064
    .line 1065
    move v12, v1

    .line 1066
    move v11, v2

    .line 1067
    move-object/from16 v1, v25

    .line 1068
    .line 1069
    goto/16 :goto_d

    .line 1070
    .line 1071
    :cond_24
    move-object/from16 v25, v1

    .line 1072
    .line 1073
    move v2, v11

    .line 1074
    move v1, v12

    .line 1075
    const/16 v19, 0x1

    .line 1076
    .line 1077
    add-int/lit8 v12, v1, 0x1

    .line 1078
    .line 1079
    move/from16 v5, v20

    .line 1080
    .line 1081
    move-object/from16 v1, v25

    .line 1082
    .line 1083
    goto/16 :goto_c

    .line 1084
    .line 1085
    :cond_25
    move-object/from16 v25, v1

    .line 1086
    .line 1087
    const/16 v19, 0x1

    .line 1088
    .line 1089
    :goto_14
    add-int/2addr v3, v5

    .line 1090
    const/16 v1, 0x78

    .line 1091
    .line 1092
    if-lt v3, v1, :cond_26

    .line 1093
    .line 1094
    goto :goto_15

    .line 1095
    :cond_26
    move-object/from16 v1, v25

    .line 1096
    .line 1097
    goto/16 :goto_b

    .line 1098
    .line 1099
    :cond_27
    :goto_15
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 1100
    .line 1101
    .line 1102
    return-void

    .line 1103
    :catchall_2
    move-exception v0

    .line 1104
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 1105
    throw v0

    .line 1106
    :cond_28
    :goto_16
    return-void
.end method

.method public final n(FF)V
    .locals 5

    .line 1
    iget-boolean v0, p0, LR1/h;->F:Z

    .line 2
    .line 3
    const/high16 v1, 0x40000000    # 2.0f

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 9
    .line 10
    invoke-virtual {v0}, LR1/k;->b()Lcom/shockwave/pdfium/util/SizeF;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget v0, v0, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 15
    .line 16
    iget v3, p0, LR1/h;->u:F

    .line 17
    .line 18
    mul-float/2addr v0, v3

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    int-to-float v3, v3

    .line 24
    cmpg-float v3, v0, v3

    .line 25
    .line 26
    if-gez v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    div-int/lit8 p1, p1, 0x2

    .line 33
    .line 34
    int-to-float p1, p1

    .line 35
    div-float/2addr v0, v1

    .line 36
    :goto_0
    sub-float/2addr p1, v0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    cmpl-float v3, p1, v2

    .line 39
    .line 40
    if-lez v3, :cond_1

    .line 41
    .line 42
    move p1, v2

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    add-float v3, p1, v0

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    int-to-float v4, v4

    .line 51
    cmpg-float v3, v3, v4

    .line 52
    .line 53
    if-gez v3, :cond_2

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    int-to-float p1, p1

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    :goto_1
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 62
    .line 63
    iget v3, p0, LR1/h;->u:F

    .line 64
    .line 65
    iget v0, v0, LR1/k;->p:F

    .line 66
    .line 67
    mul-float/2addr v0, v3

    .line 68
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    int-to-float v3, v3

    .line 73
    cmpg-float v3, v0, v3

    .line 74
    .line 75
    if-gez v3, :cond_3

    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    int-to-float p2, p2

    .line 82
    sub-float/2addr p2, v0

    .line 83
    div-float/2addr p2, v1

    .line 84
    goto/16 :goto_4

    .line 85
    .line 86
    :cond_3
    cmpl-float v1, p2, v2

    .line 87
    .line 88
    if-lez v1, :cond_4

    .line 89
    .line 90
    move p2, v2

    .line 91
    goto/16 :goto_4

    .line 92
    .line 93
    :cond_4
    add-float v1, p2, v0

    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    int-to-float v2, v2

    .line 100
    cmpg-float v1, v1, v2

    .line 101
    .line 102
    if-gez v1, :cond_b

    .line 103
    .line 104
    neg-float p2, v0

    .line 105
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    int-to-float v0, v0

    .line 110
    add-float/2addr p2, v0

    .line 111
    goto :goto_4

    .line 112
    :cond_5
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 113
    .line 114
    invoke-virtual {v0}, LR1/k;->b()Lcom/shockwave/pdfium/util/SizeF;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    iget v0, v0, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 119
    .line 120
    iget v3, p0, LR1/h;->u:F

    .line 121
    .line 122
    mul-float/2addr v0, v3

    .line 123
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    int-to-float v3, v3

    .line 128
    cmpg-float v3, v0, v3

    .line 129
    .line 130
    if-gez v3, :cond_6

    .line 131
    .line 132
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 133
    .line 134
    .line 135
    move-result p2

    .line 136
    div-int/lit8 p2, p2, 0x2

    .line 137
    .line 138
    int-to-float p2, p2

    .line 139
    div-float/2addr v0, v1

    .line 140
    :goto_2
    sub-float/2addr p2, v0

    .line 141
    goto :goto_3

    .line 142
    :cond_6
    cmpl-float v3, p2, v2

    .line 143
    .line 144
    if-lez v3, :cond_7

    .line 145
    .line 146
    move p2, v2

    .line 147
    goto :goto_3

    .line 148
    :cond_7
    add-float v3, p2, v0

    .line 149
    .line 150
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    int-to-float v4, v4

    .line 155
    cmpg-float v3, v3, v4

    .line 156
    .line 157
    if-gez v3, :cond_8

    .line 158
    .line 159
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 160
    .line 161
    .line 162
    move-result p2

    .line 163
    int-to-float p2, p2

    .line 164
    goto :goto_2

    .line 165
    :cond_8
    :goto_3
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 166
    .line 167
    iget v3, p0, LR1/h;->u:F

    .line 168
    .line 169
    iget v0, v0, LR1/k;->p:F

    .line 170
    .line 171
    mul-float/2addr v0, v3

    .line 172
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    int-to-float v3, v3

    .line 177
    cmpg-float v3, v0, v3

    .line 178
    .line 179
    if-gez v3, :cond_9

    .line 180
    .line 181
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    int-to-float p1, p1

    .line 186
    sub-float/2addr p1, v0

    .line 187
    div-float/2addr p1, v1

    .line 188
    goto :goto_4

    .line 189
    :cond_9
    cmpl-float v1, p1, v2

    .line 190
    .line 191
    if-lez v1, :cond_a

    .line 192
    .line 193
    move p1, v2

    .line 194
    goto :goto_4

    .line 195
    :cond_a
    add-float v1, p1, v0

    .line 196
    .line 197
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    int-to-float v2, v2

    .line 202
    cmpg-float v1, v1, v2

    .line 203
    .line 204
    if-gez v1, :cond_b

    .line 205
    .line 206
    neg-float p1, v0

    .line 207
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    int-to-float v0, v0

    .line 212
    add-float/2addr p1, v0

    .line 213
    :cond_b
    :goto_4
    iput p1, p0, LR1/h;->s:F

    .line 214
    .line 215
    iput p2, p0, LR1/h;->t:F

    .line 216
    .line 217
    invoke-virtual {p0}, LR1/h;->getPositionOffset()F

    .line 218
    .line 219
    .line 220
    iget-object p1, p0, LR1/h;->A:LQ2/b;

    .line 221
    .line 222
    invoke-virtual {p0}, LR1/h;->getCurrentPage()I

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 229
    .line 230
    .line 231
    return-void
.end method

.method public final o()V
    .locals 4

    .line 1
    iget-object v0, p0, LR1/h;->o:LR1/c;

    .line 2
    .line 3
    iget-boolean v1, p0, LR1/h;->J:Z

    .line 4
    .line 5
    if-eqz v1, :cond_3

    .line 6
    .line 7
    iget-object v1, p0, LR1/h;->q:LR1/k;

    .line 8
    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    iget v1, v1, LR1/k;->c:I

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget v1, p0, LR1/h;->s:F

    .line 17
    .line 18
    iget v2, p0, LR1/h;->t:F

    .line 19
    .line 20
    invoke-virtual {p0, v1, v2}, LR1/h;->i(FF)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {p0, v1}, LR1/h;->j(I)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x4

    .line 29
    if-ne v2, v3, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {p0, v1, v2}, LR1/h;->r(II)F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iget-boolean v2, p0, LR1/h;->F:Z

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    iget v2, p0, LR1/h;->t:F

    .line 41
    .line 42
    neg-float v1, v1

    .line 43
    invoke-virtual {v0, v2, v1}, LR1/c;->f(FF)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    iget v2, p0, LR1/h;->s:F

    .line 48
    .line 49
    neg-float v1, v1

    .line 50
    invoke-virtual {v0, v2, v1}, LR1/c;->e(FF)V

    .line 51
    .line 52
    .line 53
    :cond_3
    :goto_0
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LR1/h;->x:Landroid/os/HandlerThread;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Landroid/os/HandlerThread;

    .line 9
    .line 10
    const-string v1, "PDF renderer"

    .line 11
    .line 12
    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LR1/h;->x:Landroid/os/HandlerThread;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LR1/h;->p()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LR1/h;->x:Landroid/os/HandlerThread;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quitSafely()Z

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, LR1/h;->x:Landroid/os/HandlerThread;

    .line 13
    .line 14
    :cond_0
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    iget-boolean v0, p0, LR1/h;->O:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, LR1/h;->P:Landroid/graphics/PaintFlagsDrawFilter;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->setDrawFilter(Landroid/graphics/DrawFilter;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_3

    .line 22
    .line 23
    iget-boolean v0, p0, LR1/h;->I:Z

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    const/high16 v0, -0x1000000

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    const/4 v0, -0x1

    .line 31
    :goto_0
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_3
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 36
    .line 37
    .line 38
    :goto_1
    iget-boolean v0, p0, LR1/h;->v:Z

    .line 39
    .line 40
    if-eqz v0, :cond_4

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_4
    iget v0, p0, LR1/h;->W:I

    .line 44
    .line 45
    const/4 v1, 0x3

    .line 46
    if-eq v0, v1, :cond_5

    .line 47
    .line 48
    :goto_2
    return-void

    .line 49
    :cond_5
    iget v0, p0, LR1/h;->s:F

    .line 50
    .line 51
    iget v1, p0, LR1/h;->t:F

    .line 52
    .line 53
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 54
    .line 55
    .line 56
    iget-object v2, p0, LR1/h;->n:LB2/b;

    .line 57
    .line 58
    iget-object v3, v2, LB2/b;->n:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v3, Ljava/util/ArrayList;

    .line 61
    .line 62
    monitor-enter v3

    .line 63
    :try_start_0
    iget-object v2, v2, LB2/b;->n:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v2, Ljava/util/ArrayList;

    .line 66
    .line 67
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 68
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_6

    .line 77
    .line 78
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, LV1/b;

    .line 83
    .line 84
    invoke-virtual {p0, p1, v3}, LR1/h;->h(Landroid/graphics/Canvas;LV1/b;)V

    .line 85
    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_6
    iget-object v2, p0, LR1/h;->n:LB2/b;

    .line 89
    .line 90
    iget-object v4, v2, LB2/b;->o:Ljava/lang/Object;

    .line 91
    .line 92
    monitor-enter v4

    .line 93
    :try_start_1
    new-instance v3, Ljava/util/ArrayList;

    .line 94
    .line 95
    iget-object v5, v2, LB2/b;->l:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v5, Ljava/util/PriorityQueue;

    .line 98
    .line 99
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 100
    .line 101
    .line 102
    iget-object v2, v2, LB2/b;->m:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v2, Ljava/util/PriorityQueue;

    .line 105
    .line 106
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 110
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-eqz v3, :cond_7

    .line 119
    .line 120
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    check-cast v3, LV1/b;

    .line 125
    .line 126
    invoke-virtual {p0, p1, v3}, LR1/h;->h(Landroid/graphics/Canvas;LV1/b;)V

    .line 127
    .line 128
    .line 129
    iget-object v3, p0, LR1/h;->A:LQ2/b;

    .line 130
    .line 131
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_7
    iget-object v2, p0, LR1/h;->T:Ljava/util/ArrayList;

    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_8

    .line 146
    .line 147
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Ljava/lang/Integer;

    .line 152
    .line 153
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    iget-object v3, p0, LR1/h;->A:LQ2/b;

    .line 157
    .line 158
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    goto :goto_5

    .line 162
    :cond_8
    iget-object v2, p0, LR1/h;->T:Ljava/util/ArrayList;

    .line 163
    .line 164
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 165
    .line 166
    .line 167
    iget-object v2, p0, LR1/h;->A:LQ2/b;

    .line 168
    .line 169
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    neg-float v0, v0

    .line 173
    neg-float v1, v1

    .line 174
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :catchall_0
    move-exception p1

    .line 179
    :try_start_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 180
    throw p1

    .line 181
    :catchall_1
    move-exception p1

    .line 182
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 183
    throw p1
.end method

.method public final onSizeChanged(IIII)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LR1/h;->U:Z

    .line 3
    .line 4
    iget-object v0, p0, LR1/h;->V:LR1/g;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LR1/g;->a()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_4

    .line 16
    .line 17
    iget v0, p0, LR1/h;->W:I

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq v0, v1, :cond_1

    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_1
    iget v0, p0, LR1/h;->s:F

    .line 25
    .line 26
    neg-float v0, v0

    .line 27
    int-to-float p3, p3

    .line 28
    const/high16 v1, 0x3f000000    # 0.5f

    .line 29
    .line 30
    mul-float/2addr p3, v1

    .line 31
    add-float/2addr p3, v0

    .line 32
    iget v0, p0, LR1/h;->t:F

    .line 33
    .line 34
    neg-float v0, v0

    .line 35
    int-to-float p4, p4

    .line 36
    mul-float/2addr p4, v1

    .line 37
    add-float/2addr p4, v0

    .line 38
    iget-boolean v0, p0, LR1/h;->F:Z

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 43
    .line 44
    invoke-virtual {v0}, LR1/k;->b()Lcom/shockwave/pdfium/util/SizeF;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget v0, v0, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 49
    .line 50
    div-float/2addr p3, v0

    .line 51
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 52
    .line 53
    iget v2, p0, LR1/h;->u:F

    .line 54
    .line 55
    iget v0, v0, LR1/k;->p:F

    .line 56
    .line 57
    mul-float/2addr v0, v2

    .line 58
    :goto_0
    div-float/2addr p4, v0

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 61
    .line 62
    iget v2, p0, LR1/h;->u:F

    .line 63
    .line 64
    iget v3, v0, LR1/k;->p:F

    .line 65
    .line 66
    mul-float/2addr v3, v2

    .line 67
    div-float/2addr p3, v3

    .line 68
    invoke-virtual {v0}, LR1/k;->b()Lcom/shockwave/pdfium/util/SizeF;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget v0, v0, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :goto_1
    iget-object v0, p0, LR1/h;->o:LR1/c;

    .line 76
    .line 77
    invoke-virtual {v0}, LR1/c;->h()V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 81
    .line 82
    new-instance v2, Lcom/shockwave/pdfium/util/Size;

    .line 83
    .line 84
    invoke-direct {v2, p1, p2}, Lcom/shockwave/pdfium/util/Size;-><init>(II)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v2}, LR1/k;->i(Lcom/shockwave/pdfium/util/Size;)V

    .line 88
    .line 89
    .line 90
    iget-boolean v0, p0, LR1/h;->F:Z

    .line 91
    .line 92
    if-eqz v0, :cond_3

    .line 93
    .line 94
    neg-float p3, p3

    .line 95
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 96
    .line 97
    invoke-virtual {v0}, LR1/k;->b()Lcom/shockwave/pdfium/util/SizeF;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget v0, v0, Lcom/shockwave/pdfium/util/SizeF;->a:F

    .line 102
    .line 103
    mul-float/2addr p3, v0

    .line 104
    int-to-float p1, p1

    .line 105
    mul-float/2addr p1, v1

    .line 106
    add-float/2addr p1, p3

    .line 107
    iput p1, p0, LR1/h;->s:F

    .line 108
    .line 109
    neg-float p1, p4

    .line 110
    iget-object p3, p0, LR1/h;->q:LR1/k;

    .line 111
    .line 112
    iget p4, p0, LR1/h;->u:F

    .line 113
    .line 114
    iget p3, p3, LR1/k;->p:F

    .line 115
    .line 116
    mul-float/2addr p3, p4

    .line 117
    mul-float/2addr p3, p1

    .line 118
    int-to-float p1, p2

    .line 119
    mul-float/2addr p1, v1

    .line 120
    add-float/2addr p1, p3

    .line 121
    iput p1, p0, LR1/h;->t:F

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_3
    neg-float p3, p3

    .line 125
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 126
    .line 127
    iget v2, p0, LR1/h;->u:F

    .line 128
    .line 129
    iget v3, v0, LR1/k;->p:F

    .line 130
    .line 131
    mul-float/2addr v3, v2

    .line 132
    mul-float/2addr v3, p3

    .line 133
    int-to-float p1, p1

    .line 134
    mul-float/2addr p1, v1

    .line 135
    add-float/2addr p1, v3

    .line 136
    iput p1, p0, LR1/h;->s:F

    .line 137
    .line 138
    neg-float p1, p4

    .line 139
    invoke-virtual {v0}, LR1/k;->b()Lcom/shockwave/pdfium/util/SizeF;

    .line 140
    .line 141
    .line 142
    move-result-object p3

    .line 143
    iget p3, p3, Lcom/shockwave/pdfium/util/SizeF;->b:F

    .line 144
    .line 145
    mul-float/2addr p1, p3

    .line 146
    int-to-float p2, p2

    .line 147
    mul-float/2addr p2, v1

    .line 148
    add-float/2addr p2, p1

    .line 149
    iput p2, p0, LR1/h;->t:F

    .line 150
    .line 151
    :goto_2
    iget p1, p0, LR1/h;->s:F

    .line 152
    .line 153
    iget p2, p0, LR1/h;->t:F

    .line 154
    .line 155
    invoke-virtual {p0, p1, p2}, LR1/h;->n(FF)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0}, LR1/h;->l()V

    .line 159
    .line 160
    .line 161
    :cond_4
    :goto_3
    return-void
.end method

.method public final p()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LR1/h;->V:LR1/g;

    .line 3
    .line 4
    iget-object v1, p0, LR1/h;->o:LR1/c;

    .line 5
    .line 6
    invoke-virtual {v1}, LR1/c;->h()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LR1/h;->p:LR1/f;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    iput-boolean v2, v1, LR1/f;->q:Z

    .line 13
    .line 14
    iget-object v1, p0, LR1/h;->y:LR1/m;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iput-boolean v2, v1, LR1/m;->e:Z

    .line 20
    .line 21
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v1, p0, LR1/h;->w:LR1/e;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v1, v3}, Landroid/os/AsyncTask;->cancel(Z)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v1, p0, LR1/h;->n:LB2/b;

    .line 32
    .line 33
    iget-object v2, v1, LB2/b;->o:Ljava/lang/Object;

    .line 34
    .line 35
    monitor-enter v2

    .line 36
    :try_start_0
    iget-object v4, v1, LB2/b;->l:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v4, Ljava/util/PriorityQueue;

    .line 39
    .line 40
    invoke-virtual {v4}, Ljava/util/PriorityQueue;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, LV1/b;

    .line 55
    .line 56
    iget-object v5, v5, LV1/b;->b:Landroid/graphics/Bitmap;

    .line 57
    .line 58
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    goto/16 :goto_4

    .line 64
    .line 65
    :cond_2
    iget-object v4, v1, LB2/b;->l:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v4, Ljava/util/PriorityQueue;

    .line 68
    .line 69
    invoke-virtual {v4}, Ljava/util/PriorityQueue;->clear()V

    .line 70
    .line 71
    .line 72
    iget-object v4, v1, LB2/b;->m:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v4, Ljava/util/PriorityQueue;

    .line 75
    .line 76
    invoke-virtual {v4}, Ljava/util/PriorityQueue;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_3

    .line 85
    .line 86
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    check-cast v5, LV1/b;

    .line 91
    .line 92
    iget-object v5, v5, LV1/b;->b:Landroid/graphics/Bitmap;

    .line 93
    .line 94
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    iget-object v4, v1, LB2/b;->m:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v4, Ljava/util/PriorityQueue;

    .line 101
    .line 102
    invoke-virtual {v4}, Ljava/util/PriorityQueue;->clear()V

    .line 103
    .line 104
    .line 105
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    iget-object v2, v1, LB2/b;->n:Ljava/lang/Object;

    .line 107
    .line 108
    move-object v4, v2

    .line 109
    check-cast v4, Ljava/util/ArrayList;

    .line 110
    .line 111
    monitor-enter v4

    .line 112
    :try_start_1
    iget-object v2, v1, LB2/b;->n:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v2, Ljava/util/ArrayList;

    .line 115
    .line 116
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-eqz v5, :cond_4

    .line 125
    .line 126
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    check-cast v5, LV1/b;

    .line 131
    .line 132
    iget-object v5, v5, LV1/b;->b:Landroid/graphics/Bitmap;

    .line 133
    .line 134
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    .line 135
    .line 136
    .line 137
    goto :goto_2

    .line 138
    :catchall_1
    move-exception v0

    .line 139
    goto :goto_3

    .line 140
    :cond_4
    iget-object v1, v1, LB2/b;->n:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v1, Ljava/util/ArrayList;

    .line 143
    .line 144
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 145
    .line 146
    .line 147
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 148
    iget-object v1, p0, LR1/h;->q:LR1/k;

    .line 149
    .line 150
    if-eqz v1, :cond_6

    .line 151
    .line 152
    iget-object v2, v1, LR1/k;->b:Lcom/shockwave/pdfium/PdfiumCore;

    .line 153
    .line 154
    if-eqz v2, :cond_5

    .line 155
    .line 156
    iget-object v4, v1, LR1/k;->a:Lcom/shockwave/pdfium/PdfDocument;

    .line 157
    .line 158
    if-eqz v4, :cond_5

    .line 159
    .line 160
    invoke-virtual {v2, v4}, Lcom/shockwave/pdfium/PdfiumCore;->a(Lcom/shockwave/pdfium/PdfDocument;)V

    .line 161
    .line 162
    .line 163
    :cond_5
    iput-object v0, v1, LR1/k;->a:Lcom/shockwave/pdfium/PdfDocument;

    .line 164
    .line 165
    iput-object v0, p0, LR1/h;->q:LR1/k;

    .line 166
    .line 167
    :cond_6
    iput-object v0, p0, LR1/h;->y:LR1/m;

    .line 168
    .line 169
    const/4 v0, 0x0

    .line 170
    iput v0, p0, LR1/h;->t:F

    .line 171
    .line 172
    iput v0, p0, LR1/h;->s:F

    .line 173
    .line 174
    const/high16 v0, 0x3f800000    # 1.0f

    .line 175
    .line 176
    iput v0, p0, LR1/h;->u:F

    .line 177
    .line 178
    iput-boolean v3, p0, LR1/h;->v:Z

    .line 179
    .line 180
    new-instance v0, LQ2/b;

    .line 181
    .line 182
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 183
    .line 184
    .line 185
    iput-object v0, p0, LR1/h;->A:LQ2/b;

    .line 186
    .line 187
    iput v3, p0, LR1/h;->W:I

    .line 188
    .line 189
    return-void

    .line 190
    :goto_3
    :try_start_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 191
    throw v0

    .line 192
    :goto_4
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 193
    throw v0
.end method

.method public final q(I)V
    .locals 5

    .line 1
    iget-boolean v0, p0, LR1/h;->v:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 7
    .line 8
    if-gtz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget v0, v0, LR1/k;->c:I

    .line 16
    .line 17
    if-lt p1, v0, :cond_2

    .line 18
    .line 19
    add-int/lit8 p1, v0, -0x1

    .line 20
    .line 21
    :cond_2
    :goto_0
    iput p1, p0, LR1/h;->r:I

    .line 22
    .line 23
    invoke-virtual {p0}, LR1/h;->m()V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, LR1/h;->A:LQ2/b;

    .line 27
    .line 28
    iget v0, p0, LR1/h;->r:I

    .line 29
    .line 30
    iget-object v1, p0, LR1/h;->q:LR1/k;

    .line 31
    .line 32
    iget v1, v1, LR1/k;->c:I

    .line 33
    .line 34
    iget-object p1, p1, LQ2/b;->n:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, LU2/a;

    .line 37
    .line 38
    if-eqz p1, :cond_3

    .line 39
    .line 40
    new-instance v2, Ljava/util/HashMap;

    .line 41
    .line 42
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v3, "page"

    .line 46
    .line 47
    const-string v4, "total"

    .line 48
    .line 49
    invoke-static {v0, v2, v3, v1, v4}, LA2/j;->o(ILjava/util/HashMap;Ljava/lang/String;ILjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p1, LU2/a;->a:LU2/b;

    .line 53
    .line 54
    iget-object p1, p1, LU2/b;->l:Lh3/p;

    .line 55
    .line 56
    const-string v0, "onPageChanged"

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-virtual {p1, v0, v2, v1}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    :goto_1
    return-void
.end method

.method public final r(II)F
    .locals 4

    .line 1
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 2
    .line 3
    iget v1, p0, LR1/h;->u:F

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, LR1/k;->e(FI)F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-boolean v1, p0, LR1/h;->F:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    :goto_0
    int-to-float v1, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    goto :goto_0

    .line 24
    :goto_1
    iget-object v2, p0, LR1/h;->q:LR1/k;

    .line 25
    .line 26
    iget v3, p0, LR1/h;->u:F

    .line 27
    .line 28
    invoke-virtual {v2, v3, p1}, LR1/k;->d(FI)F

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/4 v2, 0x2

    .line 33
    if-ne p2, v2, :cond_1

    .line 34
    .line 35
    const/high16 p2, 0x40000000    # 2.0f

    .line 36
    .line 37
    div-float/2addr v1, p2

    .line 38
    sub-float/2addr v0, v1

    .line 39
    div-float/2addr p1, p2

    .line 40
    add-float/2addr p1, v0

    .line 41
    return p1

    .line 42
    :cond_1
    const/4 v2, 0x3

    .line 43
    if-ne p2, v2, :cond_2

    .line 44
    .line 45
    sub-float/2addr v0, v1

    .line 46
    add-float/2addr v0, p1

    .line 47
    :cond_2
    return v0
.end method

.method public final s(FLandroid/graphics/PointF;)V
    .locals 4

    .line 1
    iget v0, p0, LR1/h;->u:F

    .line 2
    .line 3
    div-float v0, p1, v0

    .line 4
    .line 5
    iput p1, p0, LR1/h;->u:F

    .line 6
    .line 7
    iget p1, p0, LR1/h;->s:F

    .line 8
    .line 9
    mul-float/2addr p1, v0

    .line 10
    iget v1, p0, LR1/h;->t:F

    .line 11
    .line 12
    mul-float/2addr v1, v0

    .line 13
    iget v2, p2, Landroid/graphics/PointF;->x:F

    .line 14
    .line 15
    mul-float v3, v2, v0

    .line 16
    .line 17
    sub-float/2addr v2, v3

    .line 18
    add-float/2addr v2, p1

    .line 19
    iget p1, p2, Landroid/graphics/PointF;->y:F

    .line 20
    .line 21
    mul-float/2addr v0, p1

    .line 22
    sub-float/2addr p1, v0

    .line 23
    add-float/2addr p1, v1

    .line 24
    invoke-virtual {p0, v2, p1}, LR1/h;->n(FF)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public setMaxZoom(F)V
    .locals 0

    .line 1
    iput p1, p0, LR1/h;->m:F

    .line 2
    .line 3
    return-void
.end method

.method public setMidZoom(F)V
    .locals 0

    .line 1
    iput p1, p0, LR1/h;->l:F

    .line 2
    .line 3
    return-void
.end method

.method public setMinZoom(F)V
    .locals 0

    .line 1
    iput p1, p0, LR1/h;->k:F

    .line 2
    .line 3
    return-void
.end method

.method public setNightMode(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LR1/h;->B:Landroid/graphics/Paint;

    .line 2
    .line 3
    iput-boolean p1, p0, LR1/h;->I:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    new-instance p1, Landroid/graphics/ColorMatrix;

    .line 8
    .line 9
    const/16 v1, 0x14

    .line 10
    .line 11
    new-array v1, v1, [F

    .line 12
    .line 13
    fill-array-data v1, :array_0

    .line 14
    .line 15
    .line 16
    invoke-direct {p1, v1}, Landroid/graphics/ColorMatrix;-><init>([F)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Landroid/graphics/ColorMatrixColorFilter;

    .line 20
    .line 21
    invoke-direct {v1, p1}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :array_0
    .array-data 4
        -0x40800000    # -1.0f
        0x0
        0x0
        0x0
        0x437f0000    # 255.0f
        0x0
        -0x40800000    # -1.0f
        0x0
        0x0
        0x437f0000    # 255.0f
        0x0
        0x0
        -0x40800000    # -1.0f
        0x0
        0x437f0000    # 255.0f
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method public setPageFling(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LR1/h;->S:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPageSnap(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LR1/h;->J:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPositionOffset(F)V
    .locals 3

    .line 1
    iget-boolean v0, p0, LR1/h;->F:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, LR1/h;->s:F

    .line 6
    .line 7
    iget-object v1, p0, LR1/h;->q:LR1/k;

    .line 8
    .line 9
    iget v2, p0, LR1/h;->u:F

    .line 10
    .line 11
    iget v1, v1, LR1/k;->p:F

    .line 12
    .line 13
    mul-float/2addr v1, v2

    .line 14
    neg-float v1, v1

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    int-to-float v2, v2

    .line 20
    add-float/2addr v1, v2

    .line 21
    mul-float/2addr v1, p1

    .line 22
    invoke-virtual {p0, v0, v1}, LR1/h;->n(FF)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, LR1/h;->q:LR1/k;

    .line 27
    .line 28
    iget v1, p0, LR1/h;->u:F

    .line 29
    .line 30
    iget v0, v0, LR1/k;->p:F

    .line 31
    .line 32
    mul-float/2addr v0, v1

    .line 33
    neg-float v0, v0

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    int-to-float v1, v1

    .line 39
    add-float/2addr v0, v1

    .line 40
    mul-float/2addr v0, p1

    .line 41
    iget p1, p0, LR1/h;->t:F

    .line 42
    .line 43
    invoke-virtual {p0, v0, p1}, LR1/h;->n(FF)V

    .line 44
    .line 45
    .line 46
    :goto_0
    invoke-virtual {p0}, LR1/h;->l()V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public setSwipeEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LR1/h;->G:Z

    .line 2
    .line 3
    return-void
.end method
