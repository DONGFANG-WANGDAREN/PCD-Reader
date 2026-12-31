.class public final LX2/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/Q;


# instance fields
.field public k:Z

.field public l:Z

.field public final m:Ljava/lang/Object;

.field public n:Ljava/lang/Object;

.field public o:Ljava/lang/Object;

.field public p:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LW2/d;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LX2/h;->k:Z

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, LX2/h;->l:Z

    .line 8
    iput-object p1, p0, LX2/h;->m:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lb0/L;LX/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LX2/h;->n:Ljava/lang/Object;

    .line 3
    new-instance p1, Lb0/p0;

    invoke-direct {p1, p2}, Lb0/p0;-><init>(LX/B;)V

    iput-object p1, p0, LX2/h;->m:Ljava/lang/Object;

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, LX2/h;->k:Z

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LX2/h;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LX2/h;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lb0/p0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_0
    iget-object v0, p0, LX2/h;->p:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lb0/Q;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-interface {v0}, Lb0/Q;->a()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    return v0
.end method

.method public b(Lb0/a;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lb0/a;->j()Lb0/Q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, LX2/h;->p:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lb0/Q;

    .line 10
    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    iput-object v0, p0, LX2/h;->p:Ljava/lang/Object;

    .line 16
    .line 17
    iput-object p1, p0, LX2/h;->o:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object p1, p0, LX2/h;->m:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Lb0/p0;

    .line 22
    .line 23
    iget-object p1, p1, Lb0/p0;->o:LU/J;

    .line 24
    .line 25
    check-cast v0, Ld0/I;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ld0/I;->c(LU/J;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string v0, "Multiple renderer media clocks enabled."

    .line 34
    .line 35
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, Lb0/j;

    .line 39
    .line 40
    const/4 v1, 0x2

    .line 41
    const/16 v2, 0x3e8

    .line 42
    .line 43
    invoke-direct {v0, v1, p1, v2}, Lb0/j;-><init>(ILjava/lang/Exception;I)V

    .line 44
    .line 45
    .line 46
    throw v0

    .line 47
    :cond_1
    return-void
.end method

.method public c(LU/J;)V
    .locals 1

    .line 1
    iget-object v0, p0, LX2/h;->p:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb0/Q;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lb0/Q;->c(LU/J;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LX2/h;->p:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Lb0/Q;

    .line 13
    .line 14
    invoke-interface {p1}, Lb0/Q;->d()LU/J;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :cond_0
    iget-object v0, p0, LX2/h;->m:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lb0/p0;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lb0/p0;->c(LU/J;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public d()LU/J;
    .locals 1

    .line 1
    iget-object v0, p0, LX2/h;->p:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb0/Q;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Lb0/Q;->d()LU/J;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, LX2/h;->m:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lb0/p0;

    .line 15
    .line 16
    iget-object v0, v0, Lb0/p0;->o:LU/J;

    .line 17
    .line 18
    return-object v0
.end method

.method public e()J
    .locals 2

    .line 1
    iget-boolean v0, p0, LX2/h;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LX2/h;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lb0/p0;

    .line 8
    .line 9
    invoke-virtual {v0}, Lb0/p0;->e()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0

    .line 14
    :cond_0
    iget-object v0, p0, LX2/h;->p:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lb0/Q;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-interface {v0}, Lb0/Q;->e()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    return-wide v0
.end method
