.class public final Ls3/b;
.super Lr3/h;
.source "SourceFile"


# virtual methods
.method public final e()V
    .locals 14

    .line 1
    iget-object v0, p0, Lr3/h;->b:Lb0/o;

    .line 2
    .line 3
    check-cast v0, Lb0/E;

    .line 4
    .line 5
    invoke-virtual {v0}, Lb0/E;->N()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lb0/E;->S:LU/p;

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    iget v2, v1, LU/p;->z:I

    .line 14
    .line 15
    invoke-static {v2}, Lq/a;->a(I)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget v3, v1, LU/p;->u:I

    .line 20
    .line 21
    iget v1, v1, LU/p;->v:I

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    if-eq v2, v4, :cond_0

    .line 25
    .line 26
    const/4 v4, 0x4

    .line 27
    if-ne v2, v4, :cond_1

    .line 28
    .line 29
    :cond_0
    const/4 v2, 0x0

    .line 30
    invoke-static {v2}, Lq/a;->a(I)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    move v13, v3

    .line 35
    move v3, v1

    .line 36
    move v1, v13

    .line 37
    :cond_1
    invoke-virtual {v0}, Lb0/E;->u()J

    .line 38
    .line 39
    .line 40
    move-result-wide v5

    .line 41
    invoke-static {v2}, Lq/a;->b(I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-object v2, p0, Lr3/h;->c:Lr3/x;

    .line 46
    .line 47
    iget-object v2, v2, Lr3/x;->a:Ln0/n;

    .line 48
    .line 49
    new-instance v4, Lr3/j;

    .line 50
    .line 51
    int-to-long v7, v3

    .line 52
    int-to-long v9, v1

    .line 53
    int-to-long v11, v0

    .line 54
    invoke-direct/range {v4 .. v12}, Lr3/j;-><init>(JJJJ)V

    .line 55
    .line 56
    .line 57
    iget-object v0, v2, Ln0/n;->l:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2}, Ln0/n;->c()V

    .line 65
    .line 66
    .line 67
    return-void
.end method
