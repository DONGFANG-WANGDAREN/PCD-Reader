.class public final LL2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/flutter/plugin/platform/g;


# instance fields
.field public final synthetic k:I

.field public final l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LL2/g;->k:I

    const-string v0, "context"

    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LL2/e0;

    invoke-direct {v0, p1}, LL2/e0;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LL2/g;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILjava/lang/String;Lh3/p;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LL2/g;->k:I

    const-string v0, "context"

    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "statsChannel"

    invoke-static {p4, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    new-instance v0, LL2/k;

    invoke-direct {v0, p1, p2, p3, p4}, LL2/k;-><init>(Landroid/content/Context;ILjava/lang/String;Lh3/p;)V

    iput-object v0, p0, LL2/g;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lb0/o;)V
    .locals 4

    const/4 v0, 0x2

    iput v0, p0, LL2/g;->k:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroid/view/SurfaceView;

    invoke-direct {v0, p1}, Landroid/view/SurfaceView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LL2/g;->l:Ljava/lang/Object;

    .line 5
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-ne p1, v1, :cond_0

    .line 6
    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object p1

    new-instance v0, Ls3/a;

    invoke-direct {v0, p2}, Ls3/a;-><init>(Lb0/o;)V

    .line 7
    invoke-interface {p1, v0}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    goto :goto_0

    :cond_0
    const/16 v1, 0x19

    const/4 v2, 0x1

    if-gt p1, v1, :cond_1

    .line 8
    invoke-virtual {v0, v2}, Landroid/view/SurfaceView;->setZOrderMediaOverlay(Z)V

    .line 9
    :cond_1
    check-cast p2, Lb0/E;

    .line 10
    invoke-virtual {p2}, Lb0/E;->N()V

    .line 11
    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object p1

    .line 12
    invoke-virtual {p2}, Lb0/E;->N()V

    const/4 v0, 0x0

    const/4 v1, 0x0

    if-nez p1, :cond_2

    .line 13
    invoke-virtual {p2}, Lb0/E;->N()V

    .line 14
    invoke-virtual {p2}, Lb0/E;->E()V

    .line 15
    invoke-virtual {p2, v0}, Lb0/E;->G(Landroid/view/Surface;)V

    .line 16
    invoke-virtual {p2, v1, v1}, Lb0/E;->C(II)V

    goto :goto_0

    .line 17
    :cond_2
    invoke-virtual {p2}, Lb0/E;->E()V

    .line 18
    iput-boolean v2, p2, Lb0/E;->W:Z

    .line 19
    iput-object p1, p2, Lb0/E;->V:Landroid/view/SurfaceHolder;

    .line 20
    iget-object v2, p2, Lb0/E;->x:Lb0/z;

    invoke-interface {p1, v2}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 21
    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v2

    if-eqz v2, :cond_3

    .line 22
    invoke-virtual {v2}, Landroid/view/Surface;->isValid()Z

    move-result v3

    if-eqz v3, :cond_3

    .line 23
    invoke-virtual {p2, v2}, Lb0/E;->G(Landroid/view/Surface;)V

    .line 24
    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurfaceFrame()Landroid/graphics/Rect;

    move-result-object p1

    .line 25
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    move-result v0

    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    move-result p1

    invoke-virtual {p2, v0, p1}, Lb0/E;->C(II)V

    goto :goto_0

    .line 26
    :cond_3
    invoke-virtual {p2, v0}, Lb0/E;->G(Landroid/view/Surface;)V

    .line 27
    invoke-virtual {p2, v1, v1}, Lb0/E;->C(II)V

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LL2/g;->k:I

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/g;->l:Ljava/lang/Object;

    return-void
.end method

.method private final b()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget v0, p0, LL2/g;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, LL2/g;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Landroid/view/SurfaceView;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/view/Surface;->release()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_1
    iget-object v0, p0, LL2/g;->l:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, LL2/e0;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/opengl/GLSurfaceView;->onPause()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_2
    iget-object v0, p0, LL2/g;->l:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, LL2/k;

    .line 34
    .line 35
    invoke-virtual {v0}, LL2/k;->c()V

    .line 36
    .line 37
    .line 38
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final getView()Landroid/view/View;
    .locals 1

    .line 1
    iget v0, p0, LL2/g;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL2/g;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroid/view/View;

    .line 9
    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, LL2/g;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Landroid/view/SurfaceView;

    .line 14
    .line 15
    return-object v0

    .line 16
    :pswitch_1
    iget-object v0, p0, LL2/g;->l:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, LL2/e0;

    .line 19
    .line 20
    return-object v0

    .line 21
    :pswitch_2
    iget-object v0, p0, LL2/g;->l:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, LL2/k;

    .line 24
    .line 25
    return-object v0

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
