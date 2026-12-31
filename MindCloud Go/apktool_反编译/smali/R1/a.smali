.class public final LR1/a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LR1/c;


# direct methods
.method public synthetic constructor <init>(LR1/c;I)V
    .locals 0

    .line 1
    iput p2, p0, LR1/a;->a:I

    iput-object p1, p0, LR1/a;->b:LR1/c;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget p1, p0, LR1/a;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LR1/a;->b:LR1/c;

    .line 7
    .line 8
    iget-object v0, p1, LR1/c;->d:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, LR1/h;

    .line 11
    .line 12
    invoke-virtual {v0}, LR1/h;->m()V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p1, LR1/c;->c:Z

    .line 17
    .line 18
    invoke-virtual {p1}, LR1/c;->a()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object p1, p0, LR1/a;->b:LR1/c;

    .line 23
    .line 24
    iget-object v0, p1, LR1/c;->d:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, LR1/h;

    .line 27
    .line 28
    invoke-virtual {v0}, LR1/h;->m()V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p1, LR1/c;->c:Z

    .line 33
    .line 34
    invoke-virtual {p1}, LR1/c;->a()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget p1, p0, LR1/a;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LR1/a;->b:LR1/c;

    .line 7
    .line 8
    iget-object v0, p1, LR1/c;->d:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, LR1/h;

    .line 11
    .line 12
    invoke-virtual {v0}, LR1/h;->m()V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p1, LR1/c;->c:Z

    .line 17
    .line 18
    invoke-virtual {p1}, LR1/c;->a()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object p1, p0, LR1/a;->b:LR1/c;

    .line 23
    .line 24
    iget-object v0, p1, LR1/c;->d:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, LR1/h;

    .line 27
    .line 28
    invoke-virtual {v0}, LR1/h;->m()V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p1, LR1/c;->c:Z

    .line 33
    .line 34
    invoke-virtual {p1}, LR1/c;->a()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 3

    .line 1
    iget v0, p0, LR1/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Float;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iget-object v0, p0, LR1/a;->b:LR1/c;

    .line 17
    .line 18
    iget-object v1, v0, LR1/c;->d:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, LR1/h;

    .line 21
    .line 22
    invoke-virtual {v1}, LR1/h;->getCurrentXOffset()F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-virtual {v1, v2, p1}, LR1/h;->n(FF)V

    .line 27
    .line 28
    .line 29
    iget-object p1, v0, LR1/c;->d:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, LR1/h;

    .line 32
    .line 33
    invoke-virtual {p1}, LR1/h;->l()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_0
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Ljava/lang/Float;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    iget-object v0, p0, LR1/a;->b:LR1/c;

    .line 48
    .line 49
    iget-object v1, v0, LR1/c;->d:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, LR1/h;

    .line 52
    .line 53
    invoke-virtual {v1}, LR1/h;->getCurrentYOffset()F

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-virtual {v1, p1, v2}, LR1/h;->n(FF)V

    .line 58
    .line 59
    .line 60
    iget-object p1, v0, LR1/c;->d:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p1, LR1/h;

    .line 63
    .line 64
    invoke-virtual {p1}, LR1/h;->l()V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
