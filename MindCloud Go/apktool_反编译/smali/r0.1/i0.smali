.class public final Lr0/i0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/z;
.implements Lr0/y;


# instance fields
.field public final k:Lr0/z;

.field public final l:J

.field public m:Lr0/y;


# direct methods
.method public constructor <init>(Lr0/z;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/i0;->k:Lr0/z;

    .line 5
    .line 6
    iput-wide p2, p0, Lr0/i0;->l:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(JLb0/o0;)J
    .locals 3

    .line 1
    iget-wide v0, p0, Lr0/i0;->l:J

    .line 2
    .line 3
    sub-long/2addr p1, v0

    .line 4
    iget-object v2, p0, Lr0/i0;->k:Lr0/z;

    .line 5
    .line 6
    invoke-interface {v2, p1, p2, p3}, Lr0/z;->b(JLb0/o0;)J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    add-long/2addr p1, v0

    .line 11
    return-wide p1
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/i0;->k:Lr0/z;

    .line 2
    .line 3
    invoke-interface {v0}, Lr0/e0;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final e(Lr0/z;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lr0/i0;->m:Lr0/y;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lr0/y;->e(Lr0/z;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final i()J
    .locals 5

    .line 1
    iget-object v0, p0, Lr0/i0;->k:Lr0/z;

    .line 2
    .line 3
    invoke-interface {v0}, Lr0/e0;->i()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/high16 v2, -0x8000000000000000L

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    return-wide v2

    .line 14
    :cond_0
    iget-wide v2, p0, Lr0/i0;->l:J

    .line 15
    .line 16
    add-long/2addr v0, v2

    .line 17
    return-wide v0
.end method

.method public final j()J
    .locals 5

    .line 1
    iget-object v0, p0, Lr0/i0;->k:Lr0/z;

    .line 2
    .line 3
    invoke-interface {v0}, Lr0/z;->j()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    cmp-long v4, v0, v2

    .line 13
    .line 14
    if-nez v4, :cond_0

    .line 15
    .line 16
    return-wide v2

    .line 17
    :cond_0
    iget-wide v2, p0, Lr0/i0;->l:J

    .line 18
    .line 19
    add-long/2addr v0, v2

    .line 20
    return-wide v0
.end method

.method public final l()Lr0/k0;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/i0;->k:Lr0/z;

    .line 2
    .line 3
    invoke-interface {v0}, Lr0/z;->l()Lr0/k0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final m(Lr0/y;J)V
    .locals 2

    .line 1
    iput-object p1, p0, Lr0/i0;->m:Lr0/y;

    .line 2
    .line 3
    iget-wide v0, p0, Lr0/i0;->l:J

    .line 4
    .line 5
    sub-long/2addr p2, v0

    .line 6
    iget-object p1, p0, Lr0/i0;->k:Lr0/z;

    .line 7
    .line 8
    invoke-interface {p1, p0, p2, p3}, Lr0/z;->m(Lr0/y;J)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final n([Lu0/r;[Z[Lr0/c0;[ZJ)J
    .locals 11

    .line 1
    array-length v0, p3

    .line 2
    new-array v4, v0, [Lr0/c0;

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    move v1, v0

    .line 6
    :goto_0
    array-length v2, p3

    .line 7
    const/4 v8, 0x0

    .line 8
    if-ge v1, v2, :cond_1

    .line 9
    .line 10
    aget-object v2, p3, v1

    .line 11
    .line 12
    check-cast v2, Lr0/h0;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-object v8, v2, Lr0/h0;->k:Lr0/c0;

    .line 17
    .line 18
    :cond_0
    aput-object v8, v4, v1

    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object v1, p0, Lr0/i0;->k:Lr0/z;

    .line 24
    .line 25
    iget-wide v9, p0, Lr0/i0;->l:J

    .line 26
    .line 27
    sub-long v6, p5, v9

    .line 28
    .line 29
    move-object v2, p1

    .line 30
    move-object v3, p2

    .line 31
    move-object v5, p4

    .line 32
    invoke-interface/range {v1 .. v7}, Lr0/z;->n([Lu0/r;[Z[Lr0/c0;[ZJ)J

    .line 33
    .line 34
    .line 35
    move-result-wide p1

    .line 36
    :goto_1
    array-length v1, p3

    .line 37
    if-ge v0, v1, :cond_5

    .line 38
    .line 39
    aget-object v1, v4, v0

    .line 40
    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    aput-object v8, p3, v0

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    aget-object v2, p3, v0

    .line 47
    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    check-cast v2, Lr0/h0;

    .line 51
    .line 52
    iget-object v2, v2, Lr0/h0;->k:Lr0/c0;

    .line 53
    .line 54
    if-eq v2, v1, :cond_4

    .line 55
    .line 56
    :cond_3
    new-instance v2, Lr0/h0;

    .line 57
    .line 58
    invoke-direct {v2, v1, v9, v10}, Lr0/h0;-><init>(Lr0/c0;J)V

    .line 59
    .line 60
    .line 61
    aput-object v2, p3, v0

    .line 62
    .line 63
    :cond_4
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_5
    add-long/2addr p1, v9

    .line 67
    return-wide p1
.end method

.method public final p(Lr0/e0;)V
    .locals 0

    .line 1
    check-cast p1, Lr0/z;

    .line 2
    .line 3
    iget-object p1, p0, Lr0/i0;->m:Lr0/y;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, p0}, Lr0/d0;->p(Lr0/e0;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final q()J
    .locals 5

    .line 1
    iget-object v0, p0, Lr0/i0;->k:Lr0/z;

    .line 2
    .line 3
    invoke-interface {v0}, Lr0/e0;->q()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/high16 v2, -0x8000000000000000L

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    return-wide v2

    .line 14
    :cond_0
    iget-wide v2, p0, Lr0/i0;->l:J

    .line 15
    .line 16
    add-long/2addr v0, v2

    .line 17
    return-wide v0
.end method

.method public final r()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/i0;->k:Lr0/z;

    .line 2
    .line 3
    invoke-interface {v0}, Lr0/z;->r()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(Lb0/P;)Z
    .locals 5

    .line 1
    new-instance v0, Lb0/O;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-wide v1, p1, Lb0/P;->a:J

    .line 7
    .line 8
    iget v3, p1, Lb0/P;->b:F

    .line 9
    .line 10
    iput v3, v0, Lb0/O;->b:F

    .line 11
    .line 12
    iget-wide v3, p1, Lb0/P;->c:J

    .line 13
    .line 14
    iput-wide v3, v0, Lb0/O;->c:J

    .line 15
    .line 16
    iget-wide v3, p0, Lr0/i0;->l:J

    .line 17
    .line 18
    sub-long/2addr v1, v3

    .line 19
    iput-wide v1, v0, Lb0/O;->a:J

    .line 20
    .line 21
    new-instance p1, Lb0/P;

    .line 22
    .line 23
    invoke-direct {p1, v0}, Lb0/P;-><init>(Lb0/O;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lr0/i0;->k:Lr0/z;

    .line 27
    .line 28
    invoke-interface {v0, p1}, Lr0/e0;->s(Lb0/P;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1
.end method

.method public final t(J)J
    .locals 3

    .line 1
    iget-wide v0, p0, Lr0/i0;->l:J

    .line 2
    .line 3
    sub-long/2addr p1, v0

    .line 4
    iget-object v2, p0, Lr0/i0;->k:Lr0/z;

    .line 5
    .line 6
    invoke-interface {v2, p1, p2}, Lr0/z;->t(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    add-long/2addr p1, v0

    .line 11
    return-wide p1
.end method

.method public final v(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lr0/i0;->l:J

    .line 2
    .line 3
    sub-long/2addr p1, v0

    .line 4
    iget-object v0, p0, Lr0/i0;->k:Lr0/z;

    .line 5
    .line 6
    invoke-interface {v0, p1, p2}, Lr0/z;->v(J)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final x(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lr0/i0;->l:J

    .line 2
    .line 3
    sub-long/2addr p1, v0

    .line 4
    iget-object v0, p0, Lr0/i0;->k:Lr0/z;

    .line 5
    .line 6
    invoke-interface {v0, p1, p2}, Lr0/e0;->x(J)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
