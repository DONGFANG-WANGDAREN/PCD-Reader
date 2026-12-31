.class public final Lg3/k;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Z

.field public b:[B

.field public final c:Lh3/p;

.field public d:LM2/f;

.field public e:Z

.field public f:Z


# direct methods
.method public constructor <init>(LY2/b;Z)V
    .locals 3

    .line 1
    new-instance v0, Lh3/p;

    .line 2
    .line 3
    const-string v1, "flutter/restoration"

    .line 4
    .line 5
    sget-object v2, Lh3/v;->b:Lh3/v;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;Lh3/q;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Lg3/k;->e:Z

    .line 15
    .line 16
    iput-boolean p1, p0, Lg3/k;->f:Z

    .line 17
    .line 18
    new-instance p1, La3/b;

    .line 19
    .line 20
    const/16 v1, 0x17

    .line 21
    .line 22
    invoke-direct {p1, v1, p0}, La3/b;-><init>(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lg3/k;->c:Lh3/p;

    .line 26
    .line 27
    iput-boolean p2, p0, Lg3/k;->a:Z

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Lh3/p;->b(Lh3/n;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public static a([B)Ljava/util/HashMap;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "enabled"

    .line 7
    .line 8
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    const-string v1, "data"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
