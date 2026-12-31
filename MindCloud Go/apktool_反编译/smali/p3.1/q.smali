.class public final Lp3/q;
.super LB3/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public o:LK3/r;

.field public p:I

.field public final synthetic q:Ljava/lang/String;

.field public final synthetic r:Lp3/I;

.field public final synthetic s:LK3/r;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lp3/I;LK3/r;Lz3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp3/q;->q:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lp3/q;->r:Lp3/I;

    .line 4
    .line 5
    iput-object p3, p0, Lp3/q;->s:LK3/r;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, LB3/h;-><init>(ILz3/c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Lz3/c;)Lz3/c;
    .locals 3

    .line 1
    new-instance p1, Lp3/q;

    .line 2
    .line 3
    iget-object v0, p0, Lp3/q;->r:Lp3/I;

    .line 4
    .line 5
    iget-object v1, p0, Lp3/q;->s:LK3/r;

    .line 6
    .line 7
    iget-object v2, p0, Lp3/q;->q:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p1, v2, v0, v1, p2}, Lp3/q;-><init>(Ljava/lang/String;Lp3/I;LK3/r;Lz3/c;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, LA3/a;->k:LA3/a;

    .line 2
    .line 3
    iget v1, p0, Lp3/q;->p:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lp3/q;->o:LK3/r;

    .line 11
    .line 12
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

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
    new-instance p1, LN/e;

    .line 28
    .line 29
    iget-object v1, p0, Lp3/q;->q:Ljava/lang/String;

    .line 30
    .line 31
    invoke-direct {p1, v1}, LN/e;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lp3/q;->r:Lp3/I;

    .line 35
    .line 36
    iget-object v3, v1, Lp3/I;->k:Landroid/content/Context;

    .line 37
    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    invoke-static {v3}, Lp3/J;->a(Landroid/content/Context;)LK/h;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-interface {v3}, LK/h;->getData()LX3/d;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    new-instance v4, LC1/i;

    .line 49
    .line 50
    const/16 v5, 0x19

    .line 51
    .line 52
    invoke-direct {v4, v3, p1, v1, v5}, LC1/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lp3/q;->s:LK3/r;

    .line 56
    .line 57
    iput-object p1, p0, Lp3/q;->o:LK3/r;

    .line 58
    .line 59
    iput v2, p0, Lp3/q;->p:I

    .line 60
    .line 61
    invoke-static {v4, p0}, LX3/r;->c(LX3/d;LB3/c;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-ne v1, v0, :cond_2

    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_2
    move-object v0, p1

    .line 69
    move-object p1, v1

    .line 70
    :goto_0
    iput-object p1, v0, LK3/r;->k:Ljava/lang/Object;

    .line 71
    .line 72
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 73
    .line 74
    return-object p1

    .line 75
    :cond_3
    const-string p1, "context"

    .line 76
    .line 77
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const/4 p1, 0x0

    .line 81
    throw p1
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
    invoke-virtual {p0, p1, p2}, Lp3/q;->c(Ljava/lang/Object;Lz3/c;)Lz3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp3/q;

    .line 10
    .line 11
    sget-object p2, Lw3/h;->a:Lw3/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp3/q;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
