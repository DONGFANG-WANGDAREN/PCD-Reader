.class public final LQ2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;
.implements Le3/a;


# instance fields
.field public k:LQ2/b;

.field public l:LQ2/d;

.field public m:Lh3/p;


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
.method public final onAttachedToActivity(Le3/b;)V
    .locals 2

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LQ2/c;->l:LQ2/d;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    check-cast p1, Lk/W0;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lk/W0;->a(Lh3/r;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LQ2/c;->k:LQ2/b;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object p1, p1, Lk/W0;->k:Landroid/content/Context;

    .line 21
    .line 22
    check-cast p1, Landroid/app/Activity;

    .line 23
    .line 24
    iput-object p1, v0, LQ2/b;->l:Ljava/lang/Object;

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    const-string p1, "share"

    .line 28
    .line 29
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v1

    .line 33
    :cond_1
    const-string p1, "manager"

    .line 34
    .line 35
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v1
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 3

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lh3/p;

    .line 7
    .line 8
    iget-object v1, p1, Ld3/a;->b:Lh3/f;

    .line 9
    .line 10
    const-string v2, "dev.fluttercommunity.plus/share"

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LQ2/c;->m:Lh3/p;

    .line 16
    .line 17
    new-instance v0, LQ2/d;

    .line 18
    .line 19
    iget-object p1, p1, Ld3/a;->a:Landroid/content/Context;

    .line 20
    .line 21
    const-string v1, "getApplicationContext(...)"

    .line 22
    .line 23
    invoke-static {p1, v1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 33
    .line 34
    .line 35
    iput-object v1, v0, LQ2/d;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 36
    .line 37
    iput-object v0, p0, LQ2/c;->l:LQ2/d;

    .line 38
    .line 39
    new-instance v1, LQ2/b;

    .line 40
    .line 41
    const-string v2, "context"

    .line 42
    .line 43
    invoke-static {p1, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v2, "manager"

    .line 47
    .line 48
    invoke-static {v0, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p1, v1, LQ2/b;->k:Ljava/lang/Object;

    .line 55
    .line 56
    const/4 p1, 0x0

    .line 57
    iput-object p1, v1, LQ2/b;->l:Ljava/lang/Object;

    .line 58
    .line 59
    iput-object v0, v1, LQ2/b;->m:Ljava/lang/Object;

    .line 60
    .line 61
    new-instance p1, LJ2/a;

    .line 62
    .line 63
    const/4 v0, 0x3

    .line 64
    invoke-direct {p1, v0, v1}, LJ2/a;-><init>(ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p1}, Lw/k;->h(LJ3/a;)Lw3/f;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, v1, LQ2/b;->n:Ljava/lang/Object;

    .line 72
    .line 73
    new-instance p1, LQ2/a;

    .line 74
    .line 75
    const/4 v0, 0x0

    .line 76
    invoke-direct {p1, v0}, LQ2/a;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-static {p1}, Lw/k;->h(LJ3/a;)Lw3/f;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iput-object p1, v1, LQ2/b;->o:Ljava/lang/Object;

    .line 84
    .line 85
    iput-object v1, p0, LQ2/c;->k:LQ2/b;

    .line 86
    .line 87
    new-instance p1, LT2/d;

    .line 88
    .line 89
    iget-object v0, p0, LQ2/c;->l:LQ2/d;

    .line 90
    .line 91
    const/4 v2, 0x0

    .line 92
    if-eqz v0, :cond_1

    .line 93
    .line 94
    invoke-direct {p1, v1, v0}, LT2/d;-><init>(LQ2/b;LQ2/d;)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, LQ2/c;->m:Lh3/p;

    .line 98
    .line 99
    if-eqz v0, :cond_0

    .line 100
    .line 101
    invoke-virtual {v0, p1}, Lh3/p;->b(Lh3/n;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_0
    const-string p1, "methodChannel"

    .line 106
    .line 107
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw v2

    .line 111
    :cond_1
    const-string p1, "manager"

    .line 112
    .line 113
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw v2
.end method

.method public final onDetachedFromActivity()V
    .locals 2

    .line 1
    iget-object v0, p0, LQ2/c;->k:LQ2/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-object v1, v0, LQ2/b;->l:Ljava/lang/Object;

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const-string v0, "share"

    .line 10
    .line 11
    invoke-static {v0}, LK3/i;->g(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public final onDetachedFromActivityForConfigChanges()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LQ2/c;->onDetachedFromActivity()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 1

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LQ2/c;->m:Lh3/p;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lh3/p;->b(Lh3/n;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const-string p1, "methodChannel"

    .line 16
    .line 17
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public final onReattachedToActivityForConfigChanges(Le3/b;)V
    .locals 1

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LQ2/c;->onAttachedToActivity(Le3/b;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
