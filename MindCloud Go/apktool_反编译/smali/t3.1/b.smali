.class public final Lt3/b;
.super Lr3/w;
.source "SourceFile"

# interfaces
.implements Lio/flutter/view/z;


# instance fields
.field public g:Z


# virtual methods
.method public final a(Lb0/o;Lio/flutter/view/TextureRegistry$SurfaceProducer;)Lr3/h;
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-interface {p2}, Lio/flutter/view/TextureRegistry$SurfaceProducer;->handlesCropAndRotation()Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    new-instance v0, Lt3/a;

    .line 8
    .line 9
    iget-object v1, p0, Lr3/w;->b:Lr3/x;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1, p2}, Lt3/a;-><init>(Lb0/o;Lr3/x;Z)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 16
    .line 17
    const-string p2, "surfaceProducer cannot be null to create an ExoPlayerEventListener for TextureVideoPlayer."

    .line 18
    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public final b()V
    .locals 1

    .line 1
    invoke-super {p0}, Lr3/w;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lr3/w;->c:Lio/flutter/view/TextureRegistry$SurfaceProducer;

    .line 5
    .line 6
    invoke-interface {v0}, Lio/flutter/view/TextureRegistry$SurfaceProducer;->release()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
