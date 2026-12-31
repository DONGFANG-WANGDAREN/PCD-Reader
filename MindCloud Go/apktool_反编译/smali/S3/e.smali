.class public final LS3/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;
.implements LL3/a;


# instance fields
.field public final synthetic k:LT3/c;


# direct methods
.method public constructor <init>(LT3/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS3/e;->k:LT3/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    new-instance v0, LT3/b;

    .line 2
    .line 3
    iget-object v1, p0, LS3/e;->k:LT3/c;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LT3/b;-><init>(LT3/c;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
