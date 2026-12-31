.class public final LN/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK/h;


# instance fields
.field public final a:LK/h;


# direct methods
.method public constructor <init>(LK/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN/d;->a:LK/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function2;LB3/h;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LN/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, LN/c;-><init>(Lkotlin/jvm/functions/Function2;Lz3/c;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LN/d;->a:LK/h;

    .line 8
    .line 9
    invoke-interface {p1, v0, p2}, LK/h;->a(Lkotlin/jvm/functions/Function2;LB3/h;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final getData()LX3/d;
    .locals 1

    .line 1
    iget-object v0, p0, LN/d;->a:LK/h;

    .line 2
    .line 3
    invoke-interface {v0}, LK/h;->getData()LX3/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
