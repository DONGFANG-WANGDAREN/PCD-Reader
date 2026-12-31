.class public interface abstract LW0/l;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract a([BIILW0/k;LX/g;)V
.end method

.method public b([BII)LW0/d;
    .locals 6

    .line 1
    invoke-static {}, Lv2/I;->i()Lv2/F;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v5, LE0/a;

    .line 6
    .line 7
    const/4 v0, 0x6

    .line 8
    invoke-direct {v5, v0, p2}, LE0/a;-><init>(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    sget-object v4, LW0/k;->c:LW0/k;

    .line 13
    .line 14
    move-object v0, p0

    .line 15
    move-object v1, p1

    .line 16
    move v3, p3

    .line 17
    invoke-interface/range {v0 .. v5}, LW0/l;->a([BIILW0/k;LX/g;)V

    .line 18
    .line 19
    .line 20
    new-instance p1, LW0/b;

    .line 21
    .line 22
    invoke-virtual {p2}, Lv2/F;->f()Lv2/a0;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-direct {p1, p2}, LW0/b;-><init>(Lv2/a0;)V

    .line 27
    .line 28
    .line 29
    return-object p1
.end method

.method public abstract c()I
.end method

.method public reset()V
    .locals 0

    .line 1
    return-void
.end method
