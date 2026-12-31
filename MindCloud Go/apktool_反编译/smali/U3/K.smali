.class public final LU3/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LU3/L;


# instance fields
.field public final a:LU3/Y;


# direct methods
.method public constructor <init>(LU3/Y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU3/K;->a:LU3/Y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final d()LU3/Y;
    .locals 1

    .line 1
    iget-object v0, p0, LU3/K;->a:LU3/Y;

    .line 2
    .line 3
    return-object v0
.end method
