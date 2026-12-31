.class public abstract Lz0/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/y;


# instance fields
.field public final a:Lz0/y;


# direct methods
.method public constructor <init>(Lz0/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/t;->a:Lz0/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/t;->a:Lz0/y;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/y;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/t;->a:Lz0/y;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/y;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e(J)Lz0/x;
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/t;->a:Lz0/y;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lz0/y;->e(J)Lz0/x;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public g()J
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/t;->a:Lz0/y;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/y;->g()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
