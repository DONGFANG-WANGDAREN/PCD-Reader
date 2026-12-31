.class public final Lx0/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx0/C;


# instance fields
.field public final synthetic b:Lx0/k;


# direct methods
.method public constructor <init>(Lx0/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/g;->b:Lx0/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LU/e0;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b()V
    .locals 8

    .line 1
    iget-object v0, p0, Lx0/g;->b:Lx0/k;

    .line 2
    .line 3
    iget-object v3, v0, Lx0/k;->i1:Landroid/view/Surface;

    .line 4
    .line 5
    if-eqz v3, :cond_1

    .line 6
    .line 7
    iget-object v2, v0, Lx0/k;->T0:Ld0/o;

    .line 8
    .line 9
    iget-object v7, v2, Ld0/o;->a:Landroid/os/Handler;

    .line 10
    .line 11
    if-eqz v7, :cond_0

    .line 12
    .line 13
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 14
    .line 15
    .line 16
    move-result-wide v4

    .line 17
    new-instance v1, Lio/sentry/android/core/m;

    .line 18
    .line 19
    const/4 v6, 0x2

    .line 20
    invoke-direct/range {v1 .. v6}, Lio/sentry/android/core/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;JI)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v7, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    const/4 v1, 0x1

    .line 27
    iput-boolean v1, v0, Lx0/k;->l1:Z

    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lx0/g;->b:Lx0/k;

    .line 2
    .line 3
    iget-object v1, v0, Lx0/k;->i1:Landroid/view/Surface;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-virtual {v0, v1, v2}, Lx0/k;->R0(II)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lx0/g;->b:Lx0/k;

    .line 2
    .line 3
    iget-object v0, v0, Lk0/r;->S:Lb0/G;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lb0/G;->a()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
