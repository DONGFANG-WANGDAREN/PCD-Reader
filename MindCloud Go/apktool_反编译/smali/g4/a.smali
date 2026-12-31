.class public final Lg4/a;
.super La/a;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Lg4/m;

.field public final c:LJ2/a;

.field public final d:LB2/d;

.field public e:Lf4/a;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lg4/m;LJ2/a;LB2/d;I)V
    .locals 0

    .line 1
    iput p4, p0, Lg4/a;->a:I

    .line 2
    .line 3
    packed-switch p4, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lg4/a;->b:Lg4/m;

    .line 10
    .line 11
    iput-object p2, p0, Lg4/a;->c:LJ2/a;

    .line 12
    .line 13
    iput-object p3, p0, Lg4/a;->d:LB2/d;

    .line 14
    .line 15
    iget-object p1, p1, Lg4/m;->c:Lf4/a;

    .line 16
    .line 17
    iput-object p1, p0, Lg4/a;->e:Lf4/a;

    .line 18
    .line 19
    invoke-virtual {p0}, Lg4/a;->h0()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lg4/a;->b:Lg4/m;

    .line 27
    .line 28
    iput-object p2, p0, Lg4/a;->c:LJ2/a;

    .line 29
    .line 30
    iput-object p3, p0, Lg4/a;->d:LB2/d;

    .line 31
    .line 32
    iget-object p1, p1, Lg4/m;->c:Lf4/a;

    .line 33
    .line 34
    iput-object p1, p0, Lg4/a;->e:Lf4/a;

    .line 35
    .line 36
    invoke-virtual {p0}, Lg4/a;->h0()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final J()Lf4/a;
    .locals 1

    .line 1
    iget v0, p0, Lg4/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lg4/a;->e:Lf4/a;

    .line 7
    .line 8
    return-object v0

    .line 9
    :pswitch_0
    iget-object v0, p0, Lg4/a;->e:Lf4/a;

    .line 10
    .line 11
    return-object v0

    .line 12
    nop

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final K()LJ3/a;
    .locals 1

    .line 1
    iget v0, p0, Lg4/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lg4/a;->c:LJ2/a;

    .line 7
    .line 8
    return-object v0

    .line 9
    :pswitch_0
    iget-object v0, p0, Lg4/a;->c:LJ2/a;

    .line 10
    .line 11
    return-object v0

    .line 12
    nop

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final L()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget v0, p0, Lg4/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lg4/a;->d:LB2/d;

    .line 7
    .line 8
    return-object v0

    .line 9
    :pswitch_0
    iget-object v0, p0, Lg4/a;->d:LB2/d;

    .line 10
    .line 11
    return-object v0

    .line 12
    nop

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final M()Lg4/m;
    .locals 1

    .line 1
    iget v0, p0, Lg4/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lg4/a;->b:Lg4/m;

    .line 7
    .line 8
    return-object v0

    .line 9
    :pswitch_0
    iget-object v0, p0, Lg4/a;->b:Lg4/m;

    .line 10
    .line 11
    return-object v0

    .line 12
    nop

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final O()V
    .locals 2

    .line 1
    iget v0, p0, Lg4/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lg4/a;->P()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lg4/a;->f:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Landroid/media/AudioFocusRequest;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lg4/a;->M()Lg4/m;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v1, v1, Lg4/m;->a:Lf4/d;

    .line 23
    .line 24
    invoke-virtual {v1}, Lf4/d;->a()Landroid/media/AudioManager;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1, v0}, LA2/a;->y(Landroid/media/AudioManager;Landroid/media/AudioFocusRequest;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void

    .line 32
    :pswitch_0
    invoke-virtual {p0}, Lg4/a;->P()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Lg4/a;->M()Lg4/m;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v0, v0, Lg4/m;->a:Lf4/d;

    .line 43
    .line 44
    invoke-virtual {v0}, Lf4/d;->a()Landroid/media/AudioManager;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, Lg4/a;->f:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v1, LV/c;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final P()Z
    .locals 1

    .line 1
    iget v0, p0, Lg4/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lg4/a;->f:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroid/media/AudioFocusRequest;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    return v0

    .line 16
    :pswitch_0
    iget-object v0, p0, Lg4/a;->f:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, LV/c;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    :goto_1
    return v0

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final X()V
    .locals 4

    .line 1
    iget v0, p0, Lg4/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lg4/a;->M()Lg4/m;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, Lg4/m;->a:Lf4/d;

    .line 11
    .line 12
    invoke-virtual {v0}, Lf4/d;->a()Landroid/media/AudioManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lg4/a;->f:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Landroid/media/AudioFocusRequest;

    .line 19
    .line 20
    invoke-static {v1}, LK3/i;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0, v1}, LL2/l;->B(Landroid/media/AudioManager;Landroid/media/AudioFocusRequest;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0, v0}, La/a;->N(I)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_0
    invoke-virtual {p0}, Lg4/a;->M()Lg4/m;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v0, v0, Lg4/m;->a:Lf4/d;

    .line 36
    .line 37
    invoke-virtual {v0}, Lf4/d;->a()Landroid/media/AudioManager;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Lg4/a;->f:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, LV/c;

    .line 44
    .line 45
    iget-object v2, p0, Lg4/a;->e:Lf4/a;

    .line 46
    .line 47
    iget v2, v2, Lf4/a;->e:I

    .line 48
    .line 49
    const/4 v3, 0x3

    .line 50
    invoke-virtual {v0, v1, v3, v2}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;II)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-virtual {p0, v0}, La/a;->N(I)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final Y(Lf4/a;)V
    .locals 1

    .line 1
    iget v0, p0, Lg4/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lg4/a;->e:Lf4/a;

    .line 7
    .line 8
    return-void

    .line 9
    :pswitch_0
    iput-object p1, p0, Lg4/a;->e:Lf4/a;

    .line 10
    .line 11
    return-void

    .line 12
    nop

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final h0()V
    .locals 3

    .line 1
    iget v0, p0, Lg4/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lg4/a;->e:Lf4/a;

    .line 7
    .line 8
    iget v0, v0, Lf4/a;->e:I

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, LL2/l;->r()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lg4/a;->e:Lf4/a;

    .line 18
    .line 19
    iget v0, v0, Lf4/a;->e:I

    .line 20
    .line 21
    invoke-static {v0}, LL2/l;->g(I)Landroid/media/AudioFocusRequest$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lg4/a;->e:Lf4/a;

    .line 26
    .line 27
    invoke-virtual {v1}, Lf4/a;->a()Landroid/media/AudioAttributes;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0, v1}, LL2/l;->i(Landroid/media/AudioFocusRequest$Builder;Landroid/media/AudioAttributes;)Landroid/media/AudioFocusRequest$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, LV/c;

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    invoke-direct {v1, v2, p0}, LV/c;-><init>(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0, v1}, LL2/l;->h(Landroid/media/AudioFocusRequest$Builder;LV/c;)Landroid/media/AudioFocusRequest$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, LL2/l;->l(Landroid/media/AudioFocusRequest$Builder;)Landroid/media/AudioFocusRequest;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :goto_0
    iput-object v0, p0, Lg4/a;->f:Ljava/lang/Object;

    .line 50
    .line 51
    return-void

    .line 52
    :pswitch_0
    iget-object v0, p0, Lg4/a;->e:Lf4/a;

    .line 53
    .line 54
    iget v0, v0, Lf4/a;->e:I

    .line 55
    .line 56
    if-nez v0, :cond_1

    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    new-instance v0, LV/c;

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    invoke-direct {v0, v1, p0}, LV/c;-><init>(ILjava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :goto_1
    iput-object v0, p0, Lg4/a;->f:Ljava/lang/Object;

    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
