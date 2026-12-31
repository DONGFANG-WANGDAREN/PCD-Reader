.class public final Lg4/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lf4/d;

.field public final b:Ld2/j;

.field public c:Lf4/a;

.field public final d:Ld2/j;

.field public e:Lg4/g;

.field public f:Lh4/c;

.field public g:F

.field public h:F

.field public i:F

.field public j:Lf4/f;

.field public k:Lf4/e;

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:I

.field public final p:La/a;


# direct methods
.method public constructor <init>(Lf4/d;Ld2/j;Lf4/a;Ld2/j;)V
    .locals 1

    .line 1
    const-string v0, "ref"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "soundPoolManager"

    .line 7
    .line 8
    invoke-static {p4, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lg4/m;->a:Lf4/d;

    .line 15
    .line 16
    iput-object p2, p0, Lg4/m;->b:Ld2/j;

    .line 17
    .line 18
    iput-object p3, p0, Lg4/m;->c:Lf4/a;

    .line 19
    .line 20
    iput-object p4, p0, Lg4/m;->d:Ld2/j;

    .line 21
    .line 22
    const/high16 p1, 0x3f800000    # 1.0f

    .line 23
    .line 24
    iput p1, p0, Lg4/m;->g:F

    .line 25
    .line 26
    iput p1, p0, Lg4/m;->i:F

    .line 27
    .line 28
    sget-object p1, Lf4/f;->k:Lf4/f;

    .line 29
    .line 30
    iput-object p1, p0, Lg4/m;->j:Lf4/f;

    .line 31
    .line 32
    sget-object p1, Lf4/e;->k:Lf4/e;

    .line 33
    .line 34
    iput-object p1, p0, Lg4/m;->k:Lf4/e;

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    iput-boolean p1, p0, Lg4/m;->l:Z

    .line 38
    .line 39
    const/4 p1, -0x1

    .line 40
    iput p1, p0, Lg4/m;->o:I

    .line 41
    .line 42
    new-instance p1, LJ2/a;

    .line 43
    .line 44
    const/4 p2, 0x4

    .line 45
    invoke-direct {p1, p2, p0}, LJ2/a;-><init>(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    new-instance p2, LB2/d;

    .line 49
    .line 50
    const/4 p3, 0x3

    .line 51
    invoke-direct {p2, p3, p0}, LB2/d;-><init>(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 55
    .line 56
    const/16 p4, 0x1a

    .line 57
    .line 58
    if-lt p3, p4, :cond_0

    .line 59
    .line 60
    new-instance p3, Lg4/a;

    .line 61
    .line 62
    const/4 p4, 0x1

    .line 63
    invoke-direct {p3, p0, p1, p2, p4}, Lg4/a;-><init>(Lg4/m;LJ2/a;LB2/d;I)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    new-instance p3, Lg4/a;

    .line 68
    .line 69
    const/4 p4, 0x0

    .line 70
    invoke-direct {p3, p0, p1, p2, p4}, Lg4/a;-><init>(Lg4/m;LJ2/a;LB2/d;I)V

    .line 71
    .line 72
    .line 73
    :goto_0
    iput-object p3, p0, Lg4/m;->p:La/a;

    .line 74
    .line 75
    return-void
.end method

.method public static j(Lg4/g;FF)V
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    sub-float v1, v0, p2

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    mul-float/2addr v1, p1

    .line 10
    add-float/2addr p2, v0

    .line 11
    invoke-static {v0, p2}, Ljava/lang/Math;->min(FF)F

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    mul-float/2addr p2, p1

    .line 16
    invoke-interface {p0, v1, p2}, Lg4/g;->W(FF)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(Lg4/g;)V
    .locals 2

    .line 1
    iget v0, p0, Lg4/m;->g:F

    .line 2
    .line 3
    iget v1, p0, Lg4/m;->h:F

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, Lg4/m;->j(Lg4/g;FF)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lg4/m;->j:Lf4/f;

    .line 9
    .line 10
    sget-object v1, Lf4/f;->l:Lf4/f;

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-interface {p1, v0}, Lg4/g;->h(Z)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1}, Lg4/g;->a()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final b()Lg4/g;
    .locals 2

    .line 1
    iget-object v0, p0, Lg4/m;->k:Lf4/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    new-instance v0, Lg4/k;

    .line 13
    .line 14
    iget-object v1, p0, Lg4/m;->d:Ld2/j;

    .line 15
    .line 16
    invoke-direct {v0, p0, v1}, Lg4/k;-><init>(Lg4/m;Ld2/j;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    new-instance v0, LQ1/a;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 23
    .line 24
    .line 25
    throw v0

    .line 26
    :cond_1
    new-instance v0, Ld2/j;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Ld2/j;-><init>(Lg4/m;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method public final c(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "message"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lg4/m;->a:Lf4/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lw3/c;

    .line 12
    .line 13
    const-string v1, "value"

    .line 14
    .line 15
    invoke-direct {v0, v1, p1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    filled-new-array {v0}, [Lw3/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {p1}, Lx3/r;->n([Lw3/c;)Ljava/util/HashMap;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, Lg4/m;->b:Ld2/j;

    .line 27
    .line 28
    const-string v1, "audio.onLog"

    .line 29
    .line 30
    invoke-virtual {v0, v1, p1}, Ld2/j;->k0(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg4/m;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lg4/m;->n:Z

    .line 7
    .line 8
    iget-boolean v0, p0, Lg4/m;->m:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lg4/m;->e:Lg4/g;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, Lg4/g;->pause()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 1

    .line 1
    iget-object v0, p0, Lg4/m;->p:La/a;

    .line 2
    .line 3
    invoke-virtual {v0}, La/a;->O()V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lg4/m;->l:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-boolean v0, p0, Lg4/m;->n:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lg4/m;->e:Lg4/g;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Lg4/g;->stop()V

    .line 20
    .line 21
    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, v0}, Lg4/m;->i(Lh4/c;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lg4/m;->e:Lg4/g;

    .line 27
    .line 28
    return-void
.end method

.method public final f()V
    .locals 3

    .line 1
    iget-object v0, p0, Lg4/m;->p:La/a;

    .line 2
    .line 3
    invoke-virtual {v0}, La/a;->J()Lf4/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, La/a;->M()Lg4/m;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v2, v2, Lg4/m;->c:Lf4/a;

    .line 12
    .line 13
    invoke-static {v1, v2}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, La/a;->M()Lg4/m;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v1, v1, Lg4/m;->c:Lf4/a;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, La/a;->Y(Lf4/a;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, La/a;->h0()V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {v0}, La/a;->P()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, La/a;->X()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-virtual {v0}, La/a;->K()LJ3/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0}, LJ3/a;->invoke()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final g(Lf4/e;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lg4/m;->k:Lf4/e;

    .line 2
    .line 3
    if-eq v0, p1, :cond_5

    .line 4
    .line 5
    iput-object p1, p0, Lg4/m;->k:Lf4/e;

    .line 6
    .line 7
    iget-object p1, p0, Lg4/m;->e:Lg4/g;

    .line 8
    .line 9
    if-eqz p1, :cond_4

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    :try_start_0
    invoke-interface {p1}, Lg4/g;->X()Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    move-object v1, v0

    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception v1

    .line 28
    invoke-static {v1}, Lw1/g;->e(Ljava/lang/Throwable;)Lw3/d;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :cond_1
    :goto_0
    instance-of v2, v1, Lw3/d;

    .line 33
    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    move-object v0, v1

    .line 38
    :goto_1
    check-cast v0, Ljava/lang/Integer;

    .line 39
    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    const/4 v0, -0x1

    .line 48
    :goto_2
    iput v0, p0, Lg4/m;->o:I

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-virtual {p0, v0}, Lg4/m;->h(Z)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p1}, Lg4/g;->release()V

    .line 55
    .line 56
    .line 57
    :cond_4
    invoke-virtual {p0}, Lg4/m;->b()Lg4/g;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, Lg4/m;->e:Lg4/g;

    .line 62
    .line 63
    iget-object v0, p0, Lg4/m;->f:Lh4/c;

    .line 64
    .line 65
    if-eqz v0, :cond_5

    .line 66
    .line 67
    invoke-interface {p1, v0}, Lg4/g;->C(Lh4/c;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1}, Lg4/m;->a(Lg4/g;)V

    .line 71
    .line 72
    .line 73
    :cond_5
    return-void
.end method

.method public final h(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg4/m;->m:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lg4/m;->m:Z

    .line 6
    .line 7
    iget-object v0, p0, Lg4/m;->a:Lf4/d;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {p0, p1}, Lf4/d;->c(Lg4/m;Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final i(Lh4/c;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lg4/m;->f:Lh4/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_5

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p1, :cond_3

    .line 12
    .line 13
    iget-object v1, p0, Lg4/m;->e:Lg4/g;

    .line 14
    .line 15
    iget-boolean v2, p0, Lg4/m;->l:Z

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-boolean v2, p0, Lg4/m;->m:Z

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-interface {v1}, Lg4/g;->reset()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lg4/m;->h(Z)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lg4/m;->b()Lg4/g;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, p0, Lg4/m;->e:Lg4/g;

    .line 38
    .line 39
    iput-boolean v0, p0, Lg4/m;->l:Z

    .line 40
    .line 41
    :cond_2
    :goto_1
    invoke-interface {v1, p1}, Lg4/g;->C(Lh4/c;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lg4/m;->a(Lg4/g;)V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    iput-boolean v1, p0, Lg4/m;->l:Z

    .line 49
    .line 50
    invoke-virtual {p0, v0}, Lg4/m;->h(Z)V

    .line 51
    .line 52
    .line 53
    iput-boolean v0, p0, Lg4/m;->n:Z

    .line 54
    .line 55
    iget-object v0, p0, Lg4/m;->e:Lg4/g;

    .line 56
    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    invoke-interface {v0}, Lg4/g;->release()V

    .line 60
    .line 61
    .line 62
    :cond_4
    :goto_2
    iput-object p1, p0, Lg4/m;->f:Lh4/c;

    .line 63
    .line 64
    return-void

    .line 65
    :cond_5
    iget-object p1, p0, Lg4/m;->a:Lf4/d;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v1}, Lf4/d;->c(Lg4/m;Z)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final k()V
    .locals 3

    .line 1
    iget-object v0, p0, Lg4/m;->p:La/a;

    .line 2
    .line 3
    invoke-virtual {v0}, La/a;->O()V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lg4/m;->l:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object v0, p0, Lg4/m;->j:Lf4/f;

    .line 12
    .line 13
    sget-object v1, Lf4/f;->k:Lf4/f;

    .line 14
    .line 15
    if-eq v0, v1, :cond_7

    .line 16
    .line 17
    invoke-virtual {p0}, Lg4/m;->d()V

    .line 18
    .line 19
    .line 20
    iget-boolean v0, p0, Lg4/m;->m:Z

    .line 21
    .line 22
    if-eqz v0, :cond_6

    .line 23
    .line 24
    iget-object v0, p0, Lg4/m;->e:Lg4/g;

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-interface {v0}, Lg4/g;->N()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-ne v0, v1, :cond_2

    .line 35
    .line 36
    iget-object v0, p0, Lg4/m;->e:Lg4/g;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-interface {v0}, Lg4/g;->stop()V

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-virtual {p0, v2}, Lg4/m;->h(Z)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lg4/m;->e:Lg4/g;

    .line 47
    .line 48
    if-eqz v0, :cond_6

    .line 49
    .line 50
    invoke-interface {v0}, Lg4/g;->a()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    iget-boolean v0, p0, Lg4/m;->m:Z

    .line 55
    .line 56
    if-eqz v0, :cond_5

    .line 57
    .line 58
    iget-object v0, p0, Lg4/m;->e:Lg4/g;

    .line 59
    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    invoke-interface {v0}, Lg4/g;->N()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-ne v0, v1, :cond_3

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    iget-object v0, p0, Lg4/m;->e:Lg4/g;

    .line 70
    .line 71
    if-eqz v0, :cond_4

    .line 72
    .line 73
    invoke-interface {v0, v2}, Lg4/g;->Q(I)V

    .line 74
    .line 75
    .line 76
    :cond_4
    const/4 v2, -0x1

    .line 77
    :cond_5
    :goto_0
    iput v2, p0, Lg4/m;->o:I

    .line 78
    .line 79
    :cond_6
    :goto_1
    return-void

    .line 80
    :cond_7
    invoke-virtual {p0}, Lg4/m;->e()V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final l(Lf4/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lg4/m;->c:Lf4/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lf4/a;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lg4/m;->c:Lf4/a;

    .line 11
    .line 12
    iget v0, v0, Lf4/a;->e:I

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget v0, p1, Lf4/a;->e:I

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lg4/m;->p:La/a;

    .line 21
    .line 22
    invoke-virtual {v0}, La/a;->O()V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-static {p1}, Lf4/a;->b(Lf4/a;)Lf4/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lg4/m;->c:Lf4/a;

    .line 30
    .line 31
    iget-object p1, p0, Lg4/m;->a:Lf4/d;

    .line 32
    .line 33
    invoke-virtual {p1}, Lf4/d;->a()Landroid/media/AudioManager;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lg4/m;->c:Lf4/a;

    .line 38
    .line 39
    iget v1, v1, Lf4/a;->f:I

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->setMode(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Lf4/d;->a()Landroid/media/AudioManager;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object v0, p0, Lg4/m;->c:Lf4/a;

    .line 49
    .line 50
    iget-boolean v0, v0, Lf4/a;->a:Z

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->setSpeakerphoneOn(Z)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lg4/m;->e:Lg4/g;

    .line 56
    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    invoke-interface {p1}, Lg4/g;->stop()V

    .line 60
    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    invoke-virtual {p0, v0}, Lg4/m;->h(Z)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lg4/m;->c:Lf4/a;

    .line 67
    .line 68
    invoke-interface {p1, v0}, Lg4/g;->v(Lf4/a;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lg4/m;->f:Lh4/c;

    .line 72
    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    invoke-interface {p1, v0}, Lg4/g;->C(Lh4/c;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, p1}, Lg4/m;->a(Lg4/g;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    :goto_0
    return-void
.end method
