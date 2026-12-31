.class public final Lr0/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu0/r;


# instance fields
.field public final a:Lu0/r;

.field public final b:LU/U;


# direct methods
.method public constructor <init>(Lu0/r;LU/U;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/I;->a:Lu0/r;

    .line 5
    .line 6
    iput-object p2, p0, Lr0/I;->b:LU/U;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lu0/r;->a(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(JJJLjava/util/List;[Ls0/n;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    move-wide v1, p1

    .line 4
    move-wide v3, p3

    .line 5
    move-wide v5, p5

    .line 6
    move-object/from16 v7, p7

    .line 7
    .line 8
    move-object/from16 v8, p8

    .line 9
    .line 10
    invoke-interface/range {v0 .. v8}, Lu0/r;->b(JJJLjava/util/List;[Ls0/n;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final c(I)LU/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lu0/r;->e(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lr0/I;->b:LU/U;

    .line 8
    .line 9
    iget-object v0, v0, LU/U;->d:[LU/p;

    .line 10
    .line 11
    aget-object p1, v0, p1

    .line 12
    .line 13
    return-object p1
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lu0/r;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lu0/r;->e(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lr0/I;->v(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    instance-of v0, p1, Lr0/I;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    check-cast p1, Lr0/I;

    .line 13
    .line 14
    iget-object v0, p0, Lr0/I;->b:LU/U;

    .line 15
    .line 16
    iget-object p1, p1, Lr0/I;->b:LU/U;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LU/U;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public final f(JI)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lu0/r;->f(JI)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final g()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lu0/r;->g()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final h(JLs0/f;Ljava/util/List;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Lu0/r;->h(JLs0/f;Ljava/util/List;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lr0/I;->b:LU/U;

    .line 10
    .line 11
    invoke-virtual {v1}, LU/U;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    return v1
.end method

.method public final i()I
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lu0/r;->i()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final j()LU/U;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->b:LU/U;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()LU/p;
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lu0/r;->i()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lr0/I;->b:LU/U;

    .line 8
    .line 9
    iget-object v1, v1, LU/U;->d:[LU/p;

    .line 10
    .line 11
    aget-object v0, v1, v0

    .line 12
    .line 13
    return-object v0
.end method

.method public final l()I
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lu0/r;->l()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final length()I
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lu0/r;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final m()I
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lu0/r;->m()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final n(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lu0/r;->n(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lu0/r;->o()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final p()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lu0/r;->p()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final q(JI)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lu0/r;->q(JI)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final r(LU/p;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->b:LU/U;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LU/U;->a(LU/p;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lu0/r;->u(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final s()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lu0/r;->s()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final t(Ljava/util/List;J)I
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lu0/r;->t(Ljava/util/List;J)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final u(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lu0/r;->u(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final v(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Lr0/I;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Lr0/I;

    .line 12
    .line 13
    iget-object v0, p0, Lr0/I;->a:Lu0/r;

    .line 14
    .line 15
    iget-object p1, p1, Lr0/I;->a:Lu0/r;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method
