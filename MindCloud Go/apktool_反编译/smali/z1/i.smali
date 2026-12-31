.class public final Lz1/i;
.super LK3/j;
.source "SourceFile"

# interfaces
.implements LJ3/a;


# instance fields
.field public final synthetic k:Lz1/b;

.field public final synthetic l:LW2/k;


# direct methods
.method public constructor <init>(Lz1/b;LW2/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz1/i;->k:Lz1/b;

    .line 2
    .line 3
    iput-object p2, p0, Lz1/i;->l:LW2/k;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, LK3/j;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lz1/i;->k:Lz1/b;

    .line 2
    .line 3
    iget-object v0, v0, Lz1/b;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LA1/a;

    .line 6
    .line 7
    iget-object v1, p0, Lz1/i;->l:LW2/k;

    .line 8
    .line 9
    invoke-interface {v0, v1}, LA1/a;->b(LW2/k;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lw3/h;->a:Lw3/h;

    .line 13
    .line 14
    return-object v0
.end method
