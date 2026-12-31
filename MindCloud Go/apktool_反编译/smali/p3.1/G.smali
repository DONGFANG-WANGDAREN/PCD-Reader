.class public final Lp3/G;
.super LB3/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public o:I

.field public final synthetic p:Ljava/lang/String;

.field public final synthetic q:Lp3/I;

.field public final synthetic r:J


# direct methods
.method public constructor <init>(Ljava/lang/String;Lp3/I;JLz3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp3/G;->p:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lp3/G;->q:Lp3/I;

    .line 4
    .line 5
    iput-wide p3, p0, Lp3/G;->r:J

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, LB3/h;-><init>(ILz3/c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Lz3/c;)Lz3/c;
    .locals 6

    .line 1
    new-instance v0, Lp3/G;

    .line 2
    .line 3
    iget-object v2, p0, Lp3/G;->q:Lp3/I;

    .line 4
    .line 5
    iget-wide v3, p0, Lp3/G;->r:J

    .line 6
    .line 7
    iget-object v1, p0, Lp3/G;->p:Ljava/lang/String;

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Lp3/G;-><init>(Ljava/lang/String;Lp3/I;JLz3/c;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, LA3/a;->k:LA3/a;

    .line 2
    .line 3
    iget v1, p0, Lp3/G;->o:I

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
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, LN/e;

    .line 26
    .line 27
    iget-object v1, p0, Lp3/G;->p:Ljava/lang/String;

    .line 28
    .line 29
    invoke-direct {p1, v1}, LN/e;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lp3/G;->q:Lp3/I;

    .line 33
    .line 34
    iget-object v1, v1, Lp3/I;->k:Landroid/content/Context;

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    invoke-static {v1}, Lp3/J;->a(Landroid/content/Context;)LK/h;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    new-instance v4, Lp3/F;

    .line 44
    .line 45
    iget-wide v5, p0, Lp3/G;->r:J

    .line 46
    .line 47
    invoke-direct {v4, p1, v5, v6, v3}, Lp3/F;-><init>(LN/e;JLz3/c;)V

    .line 48
    .line 49
    .line 50
    iput v2, p0, Lp3/G;->o:I

    .line 51
    .line 52
    new-instance p1, LN/i;

    .line 53
    .line 54
    invoke-direct {p1, v4, v3}, LN/i;-><init>(Lkotlin/jvm/functions/Function2;Lz3/c;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v1, p1, p0}, LK/h;->a(Lkotlin/jvm/functions/Function2;LB3/h;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v0, :cond_2

    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_2
    :goto_0
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 65
    .line 66
    return-object p1

    .line 67
    :cond_3
    const-string p1, "context"

    .line 68
    .line 69
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v3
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
    invoke-virtual {p0, p1, p2}, Lp3/G;->c(Ljava/lang/Object;Lz3/c;)Lz3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp3/G;

    .line 10
    .line 11
    sget-object p2, Lw3/h;->a:Lw3/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp3/G;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
