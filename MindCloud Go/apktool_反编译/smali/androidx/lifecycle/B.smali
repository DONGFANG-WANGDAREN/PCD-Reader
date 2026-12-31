.class public final Landroidx/lifecycle/B;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lk/I0;

.field public b:Z

.field public c:Landroid/os/Bundle;

.field public final d:Lw3/f;


# direct methods
.method public constructor <init>(Lk/I0;LS/d;)V
    .locals 1

    .line 1
    const-string v0, "savedStateRegistry"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Landroidx/lifecycle/B;->a:Lk/I0;

    .line 10
    .line 11
    new-instance p1, LK/T;

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    invoke-direct {p1, v0, p2}, LK/T;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, Lw/k;->h(LJ3/a;)Lw3/f;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Landroidx/lifecycle/B;->d:Lw3/f;

    .line 22
    .line 23
    return-void
.end method
