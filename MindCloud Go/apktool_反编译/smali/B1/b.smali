.class public final synthetic LB1/b;
.super LK3/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Landroidx/window/extensions/layout/WindowLayoutInfo;

    .line 2
    .line 3
    const-string v0, "p0"

    .line 4
    .line 5
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LK3/c;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, LB1/f;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LB1/f;->a(Landroidx/window/extensions/layout/WindowLayoutInfo;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 16
    .line 17
    return-object p1
.end method
