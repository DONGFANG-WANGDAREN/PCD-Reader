.class public final LL2/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/opengl/GLSurfaceView$Renderer;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/opengl/GLSurfaceView;


# direct methods
.method public synthetic constructor <init>(Landroid/opengl/GLSurfaceView;I)V
    .locals 0

    .line 1
    iput p2, p0, LL2/c0;->a:I

    iput-object p1, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onDrawFrame(Ljavax/microedition/khronos/opengles/GL10;)V
    .locals 2

    .line 1
    iget p1, p0, LL2/c0;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    .line 7
    .line 8
    check-cast p1, LL2/e0;

    .line 9
    .line 10
    iget-boolean p1, p1, LL2/e0;->m:Z

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeRenderVideoFrame()I

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :pswitch_0
    iget-object p1, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    .line 19
    .line 20
    check-cast p1, LL2/d0;

    .line 21
    .line 22
    iget-boolean p1, p1, LL2/d0;->m:Z

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    .line 27
    .line 28
    check-cast p1, LL2/d0;

    .line 29
    .line 30
    iget-boolean p1, p1, LL2/d0;->n:Z

    .line 31
    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeRenderFrame()I

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object p1, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    .line 38
    .line 39
    check-cast p1, LL2/d0;

    .line 40
    .line 41
    iget-object v0, p1, LL2/d0;->D:Ljava/lang/Object;

    .line 42
    .line 43
    monitor-enter v0

    .line 44
    :try_start_0
    iget-boolean v1, p1, LL2/d0;->o:Z

    .line 45
    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    iget-boolean v1, p1, LL2/d0;->q:Z

    .line 49
    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    iget-boolean v1, p1, LL2/d0;->C:Z

    .line 53
    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    :goto_0
    invoke-static {p1}, LL2/d0;->a(LL2/d0;)V

    .line 60
    .line 61
    .line 62
    iget-boolean v1, p1, LL2/d0;->q:Z

    .line 63
    .line 64
    if-nez v1, :cond_3

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    iput-boolean v1, p1, LL2/d0;->C:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    :cond_3
    monitor-exit v0

    .line 70
    return-void

    .line 71
    :goto_1
    monitor-exit v0

    .line 72
    throw p1

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSurfaceChanged(Ljavax/microedition/khronos/opengles/GL10;II)V
    .locals 1

    .line 1
    iget p1, p0, LL2/c0;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    .line 7
    .line 8
    check-cast p1, LL2/e0;

    .line 9
    .line 10
    iput p2, p1, LL2/e0;->k:I

    .line 11
    .line 12
    iput p3, p1, LL2/e0;->l:I

    .line 13
    .line 14
    iget-boolean v0, p1, LL2/e0;->m:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-static {p2, p3}, Lcom/mindcloudgo/go/McgNative;->nativeResizeVideoViewer(II)I

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {p2, p3}, Lcom/mindcloudgo/go/McgNative;->nativeInitVideoViewer(II)I

    .line 23
    .line 24
    .line 25
    const/4 p2, 0x1

    .line 26
    iput-boolean p2, p1, LL2/e0;->m:Z

    .line 27
    .line 28
    :goto_0
    return-void

    .line 29
    :pswitch_0
    if-lez p2, :cond_3

    .line 30
    .line 31
    if-gtz p3, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object p1, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    .line 35
    .line 36
    check-cast p1, LL2/d0;

    .line 37
    .line 38
    iput p2, p1, LL2/d0;->k:I

    .line 39
    .line 40
    iput p3, p1, LL2/d0;->l:I

    .line 41
    .line 42
    iget-boolean p1, p1, LL2/d0;->m:Z

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-static {p2, p3}, Lcom/mindcloudgo/go/McgNative;->nativeResize(II)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-static {p2, p3}, Lcom/mindcloudgo/go/McgNative;->nativeInitRenderer(II)I

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    .line 54
    .line 55
    check-cast p1, LL2/d0;

    .line 56
    .line 57
    const/4 p2, 0x1

    .line 58
    iput-boolean p2, p1, LL2/d0;->m:Z

    .line 59
    .line 60
    :cond_3
    :goto_1
    return-void

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSurfaceCreated(Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/khronos/egl/EGLConfig;)V
    .locals 1

    .line 1
    iget p1, p0, LL2/c0;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    .line 7
    .line 8
    check-cast p1, LL2/e0;

    .line 9
    .line 10
    iget p2, p1, LL2/e0;->k:I

    .line 11
    .line 12
    if-lez p2, :cond_0

    .line 13
    .line 14
    iget v0, p1, LL2/e0;->l:I

    .line 15
    .line 16
    if-lez v0, :cond_0

    .line 17
    .line 18
    invoke-static {p2, v0}, Lcom/mindcloudgo/go/McgNative;->nativeInitVideoViewer(II)I

    .line 19
    .line 20
    .line 21
    const/4 p2, 0x1

    .line 22
    iput-boolean p2, p1, LL2/e0;->m:Z

    .line 23
    .line 24
    :cond_0
    return-void

    .line 25
    :pswitch_0
    iget-object p1, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    .line 26
    .line 27
    check-cast p1, LL2/d0;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 p2, 0x1

    .line 34
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iget-object v0, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    .line 39
    .line 40
    check-cast v0, LL2/d0;

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-static {p1, v0}, Lcom/mindcloudgo/go/McgNative;->nativeInitRenderer(II)I

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, LL2/c0;->b:Landroid/opengl/GLSurfaceView;

    .line 54
    .line 55
    check-cast p1, LL2/d0;

    .line 56
    .line 57
    iput-boolean p2, p1, LL2/d0;->m:Z

    .line 58
    .line 59
    return-void

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
