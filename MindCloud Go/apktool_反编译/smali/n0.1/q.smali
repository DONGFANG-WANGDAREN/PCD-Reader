.class public final Ln0/q;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ln0/w;

.field public final b:Ln0/f;

.field public c:Ljava/lang/String;

.field public final synthetic d:Ln0/s;


# direct methods
.method public constructor <init>(Ln0/s;Ln0/w;ILr0/b0;Ln0/d;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln0/q;->d:Ln0/s;

    .line 5
    .line 6
    iput-object p2, p0, Ln0/q;->a:Ln0/w;

    .line 7
    .line 8
    new-instance v3, Lio/sentry/util/b;

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    invoke-direct {v3, v0, p0}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Ln0/f;

    .line 15
    .line 16
    new-instance v4, Ln0/n;

    .line 17
    .line 18
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, v4, Ln0/n;->l:Ljava/lang/Object;

    .line 22
    .line 23
    iput-object p4, v4, Ln0/n;->k:Ljava/lang/Object;

    .line 24
    .line 25
    move-object v2, p2

    .line 26
    move v1, p3

    .line 27
    move-object v5, p5

    .line 28
    invoke-direct/range {v0 .. v5}, Ln0/f;-><init>(ILn0/w;Lio/sentry/util/b;Ln0/n;Ln0/d;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Ln0/q;->b:Ln0/f;

    .line 32
    .line 33
    return-void
.end method
