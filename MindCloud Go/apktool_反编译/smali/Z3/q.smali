.class public LZ3/q;
.super LU3/a;
.source "SourceFile"

# interfaces
.implements LB3/d;


# instance fields
.field public final n:Lz3/c;


# direct methods
.method public constructor <init>(Lz3/c;Lz3/h;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p2, v0}, LU3/a;-><init>(Lz3/h;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LZ3/q;->n:Lz3/c;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final E()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final d()LB3/d;
    .locals 2

    .line 1
    iget-object v0, p0, LZ3/q;->n:Lz3/c;

    .line 2
    .line 3
    instance-of v1, v0, LB3/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LB3/d;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public m(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/q;->n:Lz3/c;

    .line 2
    .line 3
    invoke-static {v0}, La/a;->U(Lz3/c;)Lz3/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1}, LU3/v;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1, v0}, LZ3/a;->h(Ljava/lang/Object;Lz3/c;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public n(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/q;->n:Lz3/c;

    .line 2
    .line 3
    invoke-static {p1}, LU3/v;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lz3/c;->resumeWith(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
