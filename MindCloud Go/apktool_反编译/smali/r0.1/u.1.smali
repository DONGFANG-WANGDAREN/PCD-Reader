.class public final Lr0/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/z;
.implements Lr0/y;


# instance fields
.field public final k:Lr0/B;

.field public final l:J

.field public final m:LC1/i;

.field public n:Lr0/a;

.field public o:Lr0/z;

.field public p:Lr0/y;

.field public q:J


# direct methods
.method public constructor <init>(Lr0/B;LC1/i;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/u;->k:Lr0/B;

    .line 5
    .line 6
    iput-object p2, p0, Lr0/u;->m:LC1/i;

    .line 7
    .line 8
    iput-wide p3, p0, Lr0/u;->l:J

    .line 9
    .line 10
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    iput-wide p1, p0, Lr0/u;->q:J

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(Lr0/B;)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lr0/u;->q:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v2, v0, v2

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-wide v0, p0, Lr0/u;->l:J

    .line 14
    .line 15
    :goto_0
    iget-object v2, p0, Lr0/u;->n:Lr0/a;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v3, p0, Lr0/u;->m:LC1/i;

    .line 21
    .line 22
    invoke-virtual {v2, p1, v3, v0, v1}, Lr0/a;->b(Lr0/B;LC1/i;J)Lr0/z;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lr0/u;->o:Lr0/z;

    .line 27
    .line 28
    iget-object v2, p0, Lr0/u;->p:Lr0/y;

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-interface {p1, p0, v0, v1}, Lr0/z;->m(Lr0/y;J)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public final b(JLb0/o0;)J
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/u;->o:Lr0/z;

    .line 2
    .line 3
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lr0/z;->b(JLb0/o0;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/u;->o:Lr0/z;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lr0/e0;->c()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final e(Lr0/z;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lr0/u;->p:Lr0/y;

    .line 2
    .line 3
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {p1, p0}, Lr0/y;->e(Lr0/z;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final i()J
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/u;->o:Lr0/z;

    .line 2
    .line 3
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0}, Lr0/e0;->i()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final j()J
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/u;->o:Lr0/z;

    .line 2
    .line 3
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0}, Lr0/z;->j()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final l()Lr0/k0;
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/u;->o:Lr0/z;

    .line 2
    .line 3
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0}, Lr0/z;->l()Lr0/k0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final m(Lr0/y;J)V
    .locals 2

    .line 1
    iput-object p1, p0, Lr0/u;->p:Lr0/y;

    .line 2
    .line 3
    iget-object p1, p0, Lr0/u;->o:Lr0/z;

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-wide p2, p0, Lr0/u;->q:J

    .line 8
    .line 9
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v0, p2, v0

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-wide p2, p0, Lr0/u;->l:J

    .line 20
    .line 21
    :goto_0
    invoke-interface {p1, p0, p2, p3}, Lr0/z;->m(Lr0/y;J)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final n([Lu0/r;[Z[Lr0/c0;[ZJ)J
    .locals 12

    .line 1
    iget-wide v0, p0, Lr0/u;->q:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    iget-wide v4, p0, Lr0/u;->l:J

    .line 13
    .line 14
    cmp-long v4, p5, v4

    .line 15
    .line 16
    if-nez v4, :cond_0

    .line 17
    .line 18
    move-wide v10, v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-wide/from16 v10, p5

    .line 21
    .line 22
    :goto_0
    iput-wide v2, p0, Lr0/u;->q:J

    .line 23
    .line 24
    iget-object v5, p0, Lr0/u;->o:Lr0/z;

    .line 25
    .line 26
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 27
    .line 28
    move-object v6, p1

    .line 29
    move-object v7, p2

    .line 30
    move-object v8, p3

    .line 31
    move-object/from16 v9, p4

    .line 32
    .line 33
    invoke-interface/range {v5 .. v11}, Lr0/z;->n([Lu0/r;[Z[Lr0/c0;[ZJ)J

    .line 34
    .line 35
    .line 36
    move-result-wide p1

    .line 37
    return-wide p1
.end method

.method public final p(Lr0/e0;)V
    .locals 1

    .line 1
    check-cast p1, Lr0/z;

    .line 2
    .line 3
    iget-object p1, p0, Lr0/u;->p:Lr0/y;

    .line 4
    .line 5
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {p1, p0}, Lr0/d0;->p(Lr0/e0;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final q()J
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/u;->o:Lr0/z;

    .line 2
    .line 3
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0}, Lr0/e0;->q()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final r()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/u;->o:Lr0/z;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lr0/z;->r()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lr0/u;->n:Lr0/a;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Lr0/a;->m()V

    .line 14
    .line 15
    .line 16
    :cond_1
    return-void
.end method

.method public final s(Lb0/P;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/u;->o:Lr0/z;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lr0/e0;->s(Lb0/P;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public final t(J)J
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/u;->o:Lr0/z;

    .line 2
    .line 3
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lr0/z;->t(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public final v(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/u;->o:Lr0/z;

    .line 2
    .line 3
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lr0/z;->v(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final x(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/u;->o:Lr0/z;

    .line 2
    .line 3
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lr0/e0;->x(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
