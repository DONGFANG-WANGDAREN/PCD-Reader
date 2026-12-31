.class public final LU3/i0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz3/f;
.implements Lz3/g;


# static fields
.field public static final k:LU3/i0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LU3/i0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LU3/i0;->k:LU3/i0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lz3/g;)Lz3/f;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lw/j;->k(Lz3/f;Lz3/g;)Lz3/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final f(Lz3/g;)Lz3/h;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lw/j;->l(Lz3/f;Lz3/g;)Lz3/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final getKey()Lz3/g;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final l(Lz3/h;)Lz3/h;
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lz3/i;->k:Lz3/i;

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, LU3/p;

    .line 12
    .line 13
    const/16 v1, 0x8

    .line 14
    .line 15
    invoke-direct {v0, v1}, LU3/p;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, p0, v0}, Lz3/h;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lz3/h;

    .line 23
    .line 24
    return-object p1
.end method
