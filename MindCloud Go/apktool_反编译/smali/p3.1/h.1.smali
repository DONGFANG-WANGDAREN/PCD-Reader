.class public final Lp3/h;
.super LB3/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;Lz3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp3/h;->p:Ljava/util/List;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LB3/h;-><init>(ILz3/c;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Lz3/c;)Lz3/c;
    .locals 2

    .line 1
    new-instance v0, Lp3/h;

    .line 2
    .line 3
    iget-object v1, p0, Lp3/h;->p:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lp3/h;-><init>(Ljava/util/List;Lz3/c;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lp3/h;->o:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lp3/h;->o:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LN/b;

    .line 4
    .line 5
    sget-object v1, LA3/a;->k:LA3/a;

    .line 6
    .line 7
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lp3/h;->p:Ljava/util/List;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/String;

    .line 29
    .line 30
    const-string v2, "name"

    .line 31
    .line 32
    invoke-static {v1, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v2, LN/e;

    .line 36
    .line 37
    invoke-direct {v2, v1}, LN/e;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, LN/b;->b()V

    .line 41
    .line 42
    .line 43
    iget-object v1, v0, LN/b;->a:Ljava/util/LinkedHashMap;

    .line 44
    .line 45
    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-virtual {v0}, LN/b;->b()V

    .line 50
    .line 51
    .line 52
    iget-object p1, v0, LN/b;->a:Ljava/util/LinkedHashMap;

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/util/LinkedHashMap;->clear()V

    .line 55
    .line 56
    .line 57
    :cond_1
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 58
    .line 59
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN/b;

    .line 2
    .line 3
    check-cast p2, Lz3/c;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp3/h;->c(Ljava/lang/Object;Lz3/c;)Lz3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp3/h;

    .line 10
    .line 11
    sget-object p2, Lw3/h;->a:Lw3/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp3/h;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method
