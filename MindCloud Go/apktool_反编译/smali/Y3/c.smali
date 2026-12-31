.class public final LY3/c;
.super LB3/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public o:I

.field public synthetic p:Ljava/lang/Object;

.field public final synthetic q:LX3/e;

.field public final synthetic r:LY3/e;


# direct methods
.method public constructor <init>(LX3/e;LY3/e;Lz3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY3/c;->q:LX3/e;

    .line 2
    .line 3
    iput-object p2, p0, LY3/c;->r:LY3/e;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LB3/h;-><init>(ILz3/c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Lz3/c;)Lz3/c;
    .locals 3

    .line 1
    new-instance v0, LY3/c;

    .line 2
    .line 3
    iget-object v1, p0, LY3/c;->q:LX3/e;

    .line 4
    .line 5
    iget-object v2, p0, LY3/c;->r:LY3/e;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LY3/c;-><init>(LX3/e;LY3/e;Lz3/c;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LY3/c;->p:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, LA3/a;->k:LA3/a;

    .line 2
    .line 3
    iget v1, p0, LY3/c;->o:I

    .line 4
    .line 5
    sget-object v2, Lw3/h;->a:Lw3/h;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-object v2

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LY3/c;->p:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, LU3/t;

    .line 30
    .line 31
    iget-object v1, p0, LY3/c;->r:LY3/e;

    .line 32
    .line 33
    iget-object v4, v1, LY3/e;->k:Lz3/h;

    .line 34
    .line 35
    iget v5, v1, LY3/e;->l:I

    .line 36
    .line 37
    const/4 v6, -0x3

    .line 38
    if-ne v5, v6, :cond_2

    .line 39
    .line 40
    const/4 v5, -0x2

    .line 41
    :cond_2
    iget-object v6, v1, LY3/e;->m:LW3/a;

    .line 42
    .line 43
    sget-object v7, LU3/u;->l:LU3/u;

    .line 44
    .line 45
    new-instance v8, LY3/d;

    .line 46
    .line 47
    const/4 v9, 0x0

    .line 48
    invoke-direct {v8, v1, v9}, LY3/d;-><init>(LY3/e;Lz3/c;)V

    .line 49
    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    invoke-static {v5, v6, v1}, LW3/j;->a(ILW3/a;I)LW3/c;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-interface {p1}, LU3/t;->e()Lz3/h;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {p1, v4, v3}, LU3/v;->b(Lz3/h;Lz3/h;Z)Lz3/h;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    sget-object v4, LU3/B;->a:Lb4/e;

    .line 65
    .line 66
    if-eq p1, v4, :cond_3

    .line 67
    .line 68
    sget-object v5, Lz3/d;->k:Lz3/d;

    .line 69
    .line 70
    invoke-interface {p1, v5}, Lz3/h;->c(Lz3/g;)Lz3/f;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    if-nez v5, :cond_3

    .line 75
    .line 76
    invoke-interface {p1, v4}, Lz3/h;->l(Lz3/h;)Lz3/h;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    :cond_3
    new-instance v4, LW3/p;

    .line 81
    .line 82
    invoke-direct {v4, p1, v1}, LW3/p;-><init>(Lz3/h;LW3/c;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, v7, v4, v8}, LU3/a;->T(LU3/u;LU3/a;Lkotlin/jvm/functions/Function2;)V

    .line 86
    .line 87
    .line 88
    iput v3, p0, LY3/c;->o:I

    .line 89
    .line 90
    iget-object p1, p0, LY3/c;->q:LX3/e;

    .line 91
    .line 92
    invoke-static {p1, v4, v3, p0}, LX3/r;->b(LX3/e;LW3/p;ZLB3/c;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-ne p1, v0, :cond_4

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    move-object p1, v2

    .line 100
    :goto_0
    if-ne p1, v0, :cond_5

    .line 101
    .line 102
    return-object v0

    .line 103
    :cond_5
    return-object v2
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LU3/t;

    .line 2
    .line 3
    check-cast p2, Lz3/c;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LY3/c;->c(Ljava/lang/Object;Lz3/c;)Lz3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LY3/c;

    .line 10
    .line 11
    sget-object p2, Lw3/h;->a:Lw3/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LY3/c;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
