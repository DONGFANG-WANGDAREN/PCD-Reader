.class public final Lp3/C;
.super LB3/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:LN/e;

.field public final synthetic q:D


# direct methods
.method public constructor <init>(LN/e;DLz3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp3/C;->p:LN/e;

    .line 2
    .line 3
    iput-wide p2, p0, Lp3/C;->q:D

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p4}, LB3/h;-><init>(ILz3/c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Lz3/c;)Lz3/c;
    .locals 4

    .line 1
    new-instance v0, Lp3/C;

    .line 2
    .line 3
    iget-object v1, p0, Lp3/C;->p:LN/e;

    .line 4
    .line 5
    iget-wide v2, p0, Lp3/C;->q:D

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, v3, p2}, Lp3/C;-><init>(LN/e;DLz3/c;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lp3/C;->o:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lp3/C;->o:Ljava/lang/Object;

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
    new-instance p1, Ljava/lang/Double;

    .line 11
    .line 12
    iget-wide v1, p0, Lp3/C;->q:D

    .line 13
    .line 14
    invoke-direct {p1, v1, v2}, Ljava/lang/Double;-><init>(D)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lp3/C;->p:LN/e;

    .line 18
    .line 19
    invoke-virtual {v0, v1, p1}, LN/b;->d(LN/e;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 23
    .line 24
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
    invoke-virtual {p0, p1, p2}, Lp3/C;->c(Ljava/lang/Object;Lz3/c;)Lz3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp3/C;

    .line 10
    .line 11
    sget-object p2, Lw3/h;->a:Lw3/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp3/C;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method
