.class public final synthetic LB2/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:LM2/f;


# direct methods
.method public constructor <init>(LM2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB2/a;->a:LM2/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LK3/h;
    .locals 8

    .line 1
    new-instance v0, LK3/h;

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v7, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    iget-object v2, p0, LB2/a;->a:LM2/f;

    .line 7
    .line 8
    const-class v3, Lh3/o;

    .line 9
    .line 10
    const-string v4, "success"

    .line 11
    .line 12
    const-string v5, "success(Ljava/lang/Object;)V"

    .line 13
    .line 14
    invoke-direct/range {v0 .. v7}, LK3/h;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LB2/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LB2/a;->a()LK3/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast p1, LB2/a;

    .line 12
    .line 13
    invoke-virtual {p1}, LB2/a;->a()LK3/h;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, LK3/h;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LB2/a;->a()LK3/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LK3/h;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method
