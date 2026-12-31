.class public final Ls3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/SurfaceHolder$Callback;


# instance fields
.field public final synthetic k:Lb0/o;


# direct methods
.method public constructor <init>(Lb0/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls3/a;->k:Lb0/o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public final surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Ls3/a;->k:Lb0/o;

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lb0/E;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Lb0/E;->H(Landroid/view/Surface;)V

    .line 11
    .line 12
    .line 13
    check-cast v0, LF0/e;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-object p1, v0

    .line 19
    check-cast p1, Lb0/E;

    .line 20
    .line 21
    invoke-virtual {p1}, Lb0/E;->o()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const-wide/16 v1, 0x1

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, p1}, LF0/e;->i(JI)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    iget-object v0, p0, Ls3/a;->k:Lb0/o;

    .line 3
    .line 4
    check-cast v0, Lb0/E;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lb0/E;->H(Landroid/view/Surface;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
