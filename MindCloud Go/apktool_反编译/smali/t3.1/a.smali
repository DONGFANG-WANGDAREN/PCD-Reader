.class public final Lt3/a;
.super Lr3/h;
.source "SourceFile"


# instance fields
.field public final d:Z


# direct methods
.method public constructor <init>(Lb0/o;Lr3/x;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lr3/h;-><init>(Lb0/o;Lr3/x;)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lt3/a;->d:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final e()V
    .locals 13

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
    iget-object v1, v0, Lb0/E;->g0:LU/e0;

    .line 9
    .line 10
    iget v2, v1, LU/e0;->a:I

    .line 11
    .line 12
    iget v1, v1, LU/e0;->b:I

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-boolean v4, p0, Lt3/a;->d:Z

    .line 20
    .line 21
    if-nez v4, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lb0/E;->N()V

    .line 24
    .line 25
    .line 26
    iget-object v4, v0, Lb0/E;->S:LU/p;

    .line 27
    .line 28
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    iget v4, v4, LU/p;->z:I

    .line 32
    .line 33
    :try_start_0
    invoke-static {v4}, Lq/a;->a(I)I

    .line 34
    .line 35
    .line 36
    move-result v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    :catch_0
    :cond_0
    invoke-virtual {v0}, Lb0/E;->u()J

    .line 38
    .line 39
    .line 40
    move-result-wide v5

    .line 41
    invoke-static {v3}, Lq/a;->b(I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-object v3, p0, Lr3/h;->c:Lr3/x;

    .line 46
    .line 47
    iget-object v3, v3, Lr3/x;->a:Ln0/n;

    .line 48
    .line 49
    new-instance v4, Lr3/j;

    .line 50
    .line 51
    int-to-long v7, v2

    .line 52
    int-to-long v9, v1

    .line 53
    int-to-long v11, v0

    .line 54
    invoke-direct/range {v4 .. v12}, Lr3/j;-><init>(JJJJ)V

    .line 55
    .line 56
    .line 57
    iget-object v0, v3, Ln0/n;->l:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3}, Ln0/n;->c()V

    .line 65
    .line 66
    .line 67
    return-void
.end method
