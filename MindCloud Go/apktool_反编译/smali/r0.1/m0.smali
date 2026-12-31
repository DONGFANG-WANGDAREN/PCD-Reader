.class public abstract Lr0/m0;
.super Lr0/l;
.source "SourceFile"


# instance fields
.field public final u:Lr0/a;


# direct methods
.method public constructor <init>(Lr0/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lr0/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/m0;->u:Lr0/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;Lr0/a;LU/T;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p3}, Lr0/m0;->D(LU/T;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public C(Lr0/B;)Lr0/B;
    .locals 0

    .line 1
    return-object p1
.end method

.method public abstract D(LU/T;)V
.end method

.method public final E()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lr0/m0;->u:Lr0/a;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lr0/l;->B(Ljava/lang/Object;Lr0/a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public F()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lr0/m0;->E()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final j()LU/T;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/m0;->u:Lr0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/a;->j()LU/T;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final k()LU/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/m0;->u:Lr0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/a;->k()LU/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final l()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/m0;->u:Lr0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/a;->l()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final o(LZ/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr0/l;->t:LZ/z;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-static {p1}, LX/G;->o(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lr0/l;->s:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p0}, Lr0/m0;->F()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public v(LU/A;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/m0;->u:Lr0/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lr0/a;->v(LU/A;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final x(Ljava/lang/Object;Lr0/B;)Lr0/B;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lr0/m0;->C(Lr0/B;)Lr0/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final y(JLjava/lang/Object;)J
    .locals 0

    .line 1
    check-cast p3, Ljava/lang/Void;

    .line 2
    .line 3
    return-wide p1
.end method

.method public final z(ILjava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p2, Ljava/lang/Void;

    .line 2
    .line 3
    return p1
.end method
