.class public final LK/i0;
.super LB3/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# virtual methods
.method public final c(Ljava/lang/Object;Lz3/c;)Lz3/c;
    .locals 1

    .line 1
    new-instance p1, LK/i0;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-direct {p1, v0, p2}, LB3/h;-><init>(ILz3/c;)V

    .line 5
    .line 6
    .line 7
    return-object p1
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, LA3/a;->k:LA3/a;

    .line 2
    .line 3
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LX3/e;

    .line 2
    .line 3
    check-cast p2, Lz3/c;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LK/i0;->c(Ljava/lang/Object;Lz3/c;)Lz3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LK/i0;

    .line 10
    .line 11
    sget-object p2, Lw3/h;->a:Lw3/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LK/i0;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method
