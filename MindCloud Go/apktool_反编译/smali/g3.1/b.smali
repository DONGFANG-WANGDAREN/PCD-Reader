.class public final Lg3/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LB2/b;


# direct methods
.method public constructor <init>(LY2/b;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LB2/b;

    sget-object v1, Lh3/j;->a:Lh3/j;

    const/4 v2, 0x0

    .line 3
    const-string v3, "flutter/system"

    invoke-direct {v0, p1, v3, v1, v2}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 4
    iput-object v0, p0, Lg3/b;->a:LB2/b;

    return-void
.end method

.method public constructor <init>(Lh3/f;)V
    .locals 4

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, LB2/b;

    sget-object v1, Lh3/j;->a:Lh3/j;

    const/4 v2, 0x0

    .line 7
    const-string v3, "flutter/keyevent"

    invoke-direct {v0, p1, v3, v1, v2}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 8
    iput-object v0, p0, Lg3/b;->a:LB2/b;

    return-void
.end method
