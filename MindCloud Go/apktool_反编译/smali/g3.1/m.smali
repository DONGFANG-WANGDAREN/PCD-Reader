.class public final Lg3/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LC1/i;

.field public final b:LB2/b;


# direct methods
.method public constructor <init>(LY2/b;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC1/i;

    .line 5
    .line 6
    const/16 v1, 0xf

    .line 7
    .line 8
    invoke-direct {v0, v1}, LC1/i;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lg3/m;->a:LC1/i;

    .line 12
    .line 13
    new-instance v0, LB2/b;

    .line 14
    .line 15
    sget-object v1, Lh3/j;->a:Lh3/j;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const-string v3, "flutter/settings"

    .line 19
    .line 20
    invoke-direct {v0, p1, v3, v1, v2}, LB2/b;-><init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lg3/m;->b:LB2/b;

    .line 24
    .line 25
    return-void
.end method
