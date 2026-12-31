.class public final LB2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;
.implements Le3/a;


# instance fields
.field public k:Lh3/p;

.field public l:LB2/b;

.field public m:LC2/a;

.field public n:Le3/b;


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
    iput-object p1, p0, LB2/c;->n:Le3/b;

    .line 7
    .line 8
    iget-object v0, p0, LB2/c;->m:LC2/a;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p1, Lk/W0;

    .line 13
    .line 14
    iget-object v1, p1, Lk/W0;->k:Landroid/content/Context;

    .line 15
    .line 16
    check-cast v1, Landroid/app/Activity;

    .line 17
    .line 18
    iput-object v1, v0, LC2/a;->l:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lk/W0;->b(Lh3/s;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 4

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC2/a;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LB2/c;->m:LC2/a;

    .line 12
    .line 13
    new-instance v1, LB2/b;

    .line 14
    .line 15
    iget-object v2, p1, Ld3/a;->b:Lh3/f;

    .line 16
    .line 17
    const-string v3, "getBinaryMessenger(...)"

    .line 18
    .line 19
    invoke-static {v2, v3}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p1, Ld3/a;->a:Landroid/content/Context;

    .line 23
    .line 24
    const-string v3, "getApplicationContext(...)"

    .line 25
    .line 26
    invoke-static {p1, v3}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {v1, v0, v2, p1}, LB2/b;-><init>(LC2/a;Lh3/f;Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, LB2/c;->l:LB2/b;

    .line 33
    .line 34
    new-instance p1, Lh3/p;

    .line 35
    .line 36
    const-string v0, "com.llfbandit.record/messages"

    .line 37
    .line 38
    invoke-direct {p1, v2, v0}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, LB2/c;->k:Lh3/p;

    .line 42
    .line 43
    iget-object v0, p0, LB2/c;->l:LB2/b;

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Lh3/p;->b(Lh3/n;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final onDetachedFromActivity()V
    .locals 3

    .line 1
    iget-object v0, p0, LB2/c;->m:LC2/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-object v1, v0, LC2/a;->l:Landroid/app/Activity;

    .line 7
    .line 8
    iget-object v2, p0, LB2/c;->n:Le3/b;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    check-cast v2, Lk/W0;

    .line 13
    .line 14
    iget-object v2, v2, Lk/W0;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Ljava/util/HashSet;

    .line 17
    .line 18
    invoke-virtual {v2, v0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    iput-object v1, p0, LB2/c;->n:Le3/b;

    .line 22
    .line 23
    return-void
.end method

.method public final onDetachedFromActivityForConfigChanges()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LB2/c;->onDetachedFromActivity()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 6

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LB2/c;->k:Lh3/p;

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
    :cond_0
    iput-object v0, p0, LB2/c;->k:Lh3/p;

    .line 15
    .line 16
    iget-object p1, p0, LB2/c;->l:LB2/b;

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    iget-object v1, p1, LB2/b;->o:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    const-string v4, "next(...)"

    .line 43
    .line 44
    invoke-static {v3, v4}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast v3, Ljava/util/Map$Entry;

    .line 48
    .line 49
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    const-string v5, "<get-value>(...)"

    .line 54
    .line 55
    invoke-static {v4, v5}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    check-cast v4, LB2/g;

    .line 59
    .line 60
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    const-string v5, "<get-key>(...)"

    .line 65
    .line 66
    invoke-static {v3, v5}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    check-cast v3, Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p1, v4, v3, v0}, LB2/b;->f(LB2/g;Ljava/lang/String;LM2/f;)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 76
    .line 77
    .line 78
    :cond_2
    iput-object v0, p0, LB2/c;->l:LB2/b;

    .line 79
    .line 80
    return-void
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
    invoke-virtual {p0}, LB2/c;->onDetachedFromActivity()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, LB2/c;->onAttachedToActivity(Le3/b;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
