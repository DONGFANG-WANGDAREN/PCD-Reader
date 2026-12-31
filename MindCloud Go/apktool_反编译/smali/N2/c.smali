.class public LN2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;


# instance fields
.field public k:Lh3/p;

.field public l:LC1/i;

.field public m:LN2/b;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onAttachedToEngine(Ld3/a;)V
    .locals 3

    .line 1
    iget-object v0, p1, Ld3/a;->b:Lh3/f;

    .line 2
    .line 3
    iget-object p1, p1, Ld3/a;->a:Landroid/content/Context;

    .line 4
    .line 5
    new-instance v1, Lh3/p;

    .line 6
    .line 7
    const-string v2, "dev.fluttercommunity.plus/connectivity"

    .line 8
    .line 9
    invoke-direct {v1, v0, v2}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, LN2/c;->k:Lh3/p;

    .line 13
    .line 14
    new-instance v1, LC1/i;

    .line 15
    .line 16
    const-string v2, "dev.fluttercommunity.plus/connectivity_status"

    .line 17
    .line 18
    invoke-direct {v1, v0, v2}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, LN2/c;->l:LC1/i;

    .line 22
    .line 23
    const-string v0, "connectivity"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 30
    .line 31
    new-instance v1, LC1/l;

    .line 32
    .line 33
    const/16 v2, 0xa

    .line 34
    .line 35
    invoke-direct {v1, v2, v0}, LC1/l;-><init>(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, LC1/l;

    .line 39
    .line 40
    const/16 v2, 0xb

    .line 41
    .line 42
    invoke-direct {v0, v2, v1}, LC1/l;-><init>(ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    new-instance v2, LN2/b;

    .line 46
    .line 47
    invoke-direct {v2, p1, v1}, LN2/b;-><init>(Landroid/content/Context;LC1/l;)V

    .line 48
    .line 49
    .line 50
    iput-object v2, p0, LN2/c;->m:LN2/b;

    .line 51
    .line 52
    iget-object p1, p0, LN2/c;->k:Lh3/p;

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Lh3/p;->b(Lh3/n;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, LN2/c;->l:LC1/i;

    .line 58
    .line 59
    iget-object v0, p0, LN2/c;->m:LN2/b;

    .line 60
    .line 61
    invoke-virtual {p1, v0}, LC1/i;->b0(Lh3/h;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 1

    .line 1
    iget-object p1, p0, LN2/c;->k:Lh3/p;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lh3/p;->b(Lh3/n;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LN2/c;->l:LC1/i;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LC1/i;->b0(Lh3/h;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LN2/c;->m:LN2/b;

    .line 13
    .line 14
    invoke-virtual {p1}, LN2/b;->onCancel()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LN2/c;->k:Lh3/p;

    .line 18
    .line 19
    iput-object v0, p0, LN2/c;->l:LC1/i;

    .line 20
    .line 21
    iput-object v0, p0, LN2/c;->m:LN2/b;

    .line 22
    .line 23
    return-void
.end method
