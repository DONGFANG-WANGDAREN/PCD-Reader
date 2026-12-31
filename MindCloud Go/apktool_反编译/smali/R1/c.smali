.class public final LR1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public b:Z

.field public c:Z

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LR1/c;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;LX/B;I)V
    .locals 2

    iput p4, p0, LR1/c;->a:I

    packed-switch p4, :pswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p4, LT2/d;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const/16 v0, 0x11

    const/4 v1, 0x0

    invoke-direct {p4, p1, v0, v1}, LT2/d;-><init>(Landroid/content/Context;IZ)V

    iput-object p4, p0, LR1/c;->d:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 4
    invoke-virtual {p3, p2, p1}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    move-result-object p2

    iput-object p2, p0, LR1/c;->e:Ljava/lang/Object;

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-virtual {p3, p2, p1}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    move-result-object p1

    iput-object p1, p0, LR1/c;->f:Ljava/lang/Object;

    return-void

    .line 6
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance p4, LT2/d;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const/16 v0, 0x12

    const/4 v1, 0x0

    invoke-direct {p4, p1, v0, v1}, LT2/d;-><init>(Landroid/content/Context;IZ)V

    iput-object p4, p0, LR1/c;->d:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 8
    invoke-virtual {p3, p2, p1}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    move-result-object p2

    iput-object p2, p0, LR1/c;->e:Ljava/lang/Object;

    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-virtual {p3, p2, p1}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    move-result-object p1

    iput-object p1, p0, LR1/c;->f:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, LR1/c;->d:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LR1/h;

    .line 4
    .line 5
    invoke-virtual {v0}, LR1/h;->getScrollHandle()LW1/a;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public b(ZZ)V
    .locals 9

    .line 1
    iget-object v0, p0, LR1/c;->e:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LX/D;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    new-instance v1, LX/H;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, p1, p2, v2}, LX/H;-><init>(Ljava/lang/Object;ZZI)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v5, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-direct {v5, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LR1/c;->f:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, LX/D;

    .line 28
    .line 29
    new-instance v2, LG2/b;

    .line 30
    .line 31
    const/16 v3, 0xc

    .line 32
    .line 33
    invoke-direct {v2, v3, p0, v5}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const-wide/16 v3, 0x3e8

    .line 37
    .line 38
    iget-object v1, v1, LX/D;->a:Landroid/os/Handler;

    .line 39
    .line 40
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 41
    .line 42
    .line 43
    new-instance v3, LX/I;

    .line 44
    .line 45
    const/4 v8, 0x0

    .line 46
    move-object v4, p0

    .line 47
    move v6, p1

    .line 48
    move v7, p2

    .line 49
    invoke-direct/range {v3 .. v8}, LX/I;-><init>(Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicBoolean;ZZI)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v3}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public c(ZZ)V
    .locals 9

    .line 1
    iget-object v0, p0, LR1/c;->e:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LX/D;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    new-instance v1, LX/H;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-direct {v1, p0, p1, p2, v2}, LX/H;-><init>(Ljava/lang/Object;ZZI)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v5, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-direct {v5, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LR1/c;->f:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, LX/D;

    .line 28
    .line 29
    new-instance v2, LG2/b;

    .line 30
    .line 31
    const/16 v3, 0xe

    .line 32
    .line 33
    invoke-direct {v2, v3, p0, v5}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const-wide/16 v3, 0x3e8

    .line 37
    .line 38
    iget-object v1, v1, LX/D;->a:Landroid/os/Handler;

    .line 39
    .line 40
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 41
    .line 42
    .line 43
    new-instance v3, LX/I;

    .line 44
    .line 45
    const/4 v8, 0x1

    .line 46
    move-object v4, p0

    .line 47
    move v6, p1

    .line 48
    move v7, p2

    .line 49
    invoke-direct/range {v3 .. v8}, LX/I;-><init>(Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicBoolean;ZZI)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v3}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public d(Z)V
    .locals 1

    .line 1
    iget v0, p0, LR1/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, LR1/c;->c:Z

    .line 7
    .line 8
    if-ne v0, p1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iput-boolean p1, p0, LR1/c;->c:Z

    .line 12
    .line 13
    iget-boolean v0, p0, LR1/c;->b:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p0, v0, p1}, LR1/c;->c(ZZ)V

    .line 19
    .line 20
    .line 21
    :cond_1
    :goto_0
    return-void

    .line 22
    :pswitch_0
    iget-boolean v0, p0, LR1/c;->c:Z

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iput-boolean p1, p0, LR1/c;->c:Z

    .line 28
    .line 29
    iget-boolean v0, p0, LR1/c;->b:Z

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-virtual {p0, v0, p1}, LR1/c;->b(ZZ)V

    .line 35
    .line 36
    .line 37
    :cond_3
    :goto_1
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public e(FF)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LR1/c;->h()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v0, v0, [F

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    aput p1, v0, v1

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    aput p2, v0, p1

    .line 12
    .line 13
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 18
    .line 19
    new-instance p1, LR1/a;

    .line 20
    .line 21
    invoke-direct {p1, p0, v1}, LR1/a;-><init>(LR1/c;I)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, LR1/c;->e:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p2, Landroid/animation/ValueAnimator;

    .line 27
    .line 28
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 29
    .line 30
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, LR1/c;->e:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p2, Landroid/animation/ValueAnimator;

    .line 39
    .line 40
    invoke-virtual {p2, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 41
    .line 42
    .line 43
    iget-object p2, p0, LR1/c;->e:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p2, Landroid/animation/ValueAnimator;

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 53
    .line 54
    const-wide/16 v0, 0x190

    .line 55
    .line 56
    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public f(FF)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LR1/c;->h()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v0, v0, [F

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    aput p1, v0, v1

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    aput p2, v0, p1

    .line 12
    .line 13
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    iput-object p2, p0, LR1/c;->e:Ljava/lang/Object;

    .line 18
    .line 19
    new-instance p2, LR1/a;

    .line 20
    .line 21
    invoke-direct {p2, p0, p1}, LR1/a;-><init>(LR1/c;I)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 27
    .line 28
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 29
    .line 30
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 53
    .line 54
    const-wide/16 v0, 0x190

    .line 55
    .line 56
    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public g(FFFF)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LR1/c;->h()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v0, v0, [F

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    aput p3, v0, v1

    .line 9
    .line 10
    const/4 p3, 0x1

    .line 11
    aput p4, v0, p3

    .line 12
    .line 13
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    iput-object p3, p0, LR1/c;->e:Ljava/lang/Object;

    .line 18
    .line 19
    new-instance p4, Landroid/view/animation/DecelerateInterpolator;

    .line 20
    .line 21
    invoke-direct {p4}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p3, p4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 25
    .line 26
    .line 27
    new-instance p3, LR1/b;

    .line 28
    .line 29
    invoke-direct {p3, p0, p1, p2}, LR1/b;-><init>(LR1/c;FF)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 35
    .line 36
    invoke-virtual {p1, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 42
    .line 43
    invoke-virtual {p1, p3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 49
    .line 50
    const-wide/16 p2, 0x190

    .line 51
    .line 52
    invoke-virtual {p1, p2, p3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, LR1/c;->e:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public h()V
    .locals 2

    .line 1
    iget-object v0, p0, LR1/c;->e:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/animation/ValueAnimator;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, LR1/c;->e:Ljava/lang/Object;

    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, LR1/c;->b:Z

    .line 15
    .line 16
    iget-object v0, p0, LR1/c;->f:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Landroid/widget/OverScroller;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {v0, v1}, Landroid/widget/OverScroller;->forceFinished(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
