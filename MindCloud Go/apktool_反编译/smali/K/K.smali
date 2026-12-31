.class public final LK/K;
.super LK3/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic k:LK/O;


# direct methods
.method public constructor <init>(LK/O;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK/K;->k:LK/O;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, LK3/j;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object v0, p0, LK/K;->k:LK/O;

    .line 4
    .line 5
    iget-object v1, v0, LK/O;->j:Lw3/f;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, LK/O;->h:LC1/l;

    .line 10
    .line 11
    new-instance v2, LK/a0;

    .line 12
    .line 13
    invoke-direct {v2, p1}, LK/a0;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v2}, LC1/l;->p(LK/k0;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {v1}, Lw3/f;->a()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Lw3/f;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, LK/X;

    .line 30
    .line 31
    invoke-virtual {p1}, LK/X;->close()V

    .line 32
    .line 33
    .line 34
    :cond_1
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 35
    .line 36
    return-object p1
.end method
