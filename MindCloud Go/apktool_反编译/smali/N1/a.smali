.class public final LN1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;
.implements Le3/a;


# instance fields
.field public k:LN1/c;

.field public l:Lh3/p;

.field public m:Le3/b;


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
    .locals 3

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lk/W0;

    .line 3
    .line 4
    iget-object v1, v0, Lk/W0;->k:Landroid/content/Context;

    .line 5
    .line 6
    check-cast v1, Landroid/app/Activity;

    .line 7
    .line 8
    iget-object v2, p0, LN1/a;->k:LN1/c;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    iput-object v1, v2, LN1/c;->m:Landroid/app/Activity;

    .line 13
    .line 14
    :cond_0
    iput-object p1, p0, LN1/a;->m:Le3/b;

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Lk/W0;->a(Lh3/r;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, LN1/a;->m:Le3/b;

    .line 20
    .line 21
    iget-object v0, p0, LN1/a;->k:LN1/c;

    .line 22
    .line 23
    check-cast p1, Lk/W0;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lk/W0;->b(Lh3/s;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 5

    .line 1
    new-instance v0, LN1/c;

    .line 2
    .line 3
    iget-object v1, p1, Ld3/a;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LN1/c;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, LN1/a;->k:LN1/c;

    .line 9
    .line 10
    iget-object p1, p1, Ld3/a;->b:Lh3/f;

    .line 11
    .line 12
    new-instance v0, Lh3/p;

    .line 13
    .line 14
    const-string v2, "flutter.baseflow.com/permissions/methods"

    .line 15
    .line 16
    invoke-direct {v0, p1, v2}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LN1/a;->l:Lh3/p;

    .line 20
    .line 21
    new-instance p1, LT2/d;

    .line 22
    .line 23
    new-instance v2, Lb2/g;

    .line 24
    .line 25
    const/4 v3, 0x6

    .line 26
    invoke-direct {v2, v3}, Lb2/g;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iget-object v3, p0, LN1/a;->k:LN1/c;

    .line 30
    .line 31
    new-instance v4, LL1/g;

    .line 32
    .line 33
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-direct {p1, v1, v2, v3, v4}, LT2/d;-><init>(Landroid/content/Context;Lb2/g;LN1/c;LL1/g;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p1}, Lh3/p;->b(Lh3/n;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final onDetachedFromActivity()V
    .locals 3

    .line 1
    iget-object v0, p0, LN1/a;->k:LN1/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-object v1, v0, LN1/c;->m:Landroid/app/Activity;

    .line 7
    .line 8
    :cond_0
    iget-object v2, p0, LN1/a;->m:Le3/b;

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    check-cast v2, Lk/W0;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lk/W0;->m(Lh3/r;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LN1/a;->m:Le3/b;

    .line 18
    .line 19
    iget-object v2, p0, LN1/a;->k:LN1/c;

    .line 20
    .line 21
    check-cast v0, Lk/W0;

    .line 22
    .line 23
    iget-object v0, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Ljava/util/HashSet;

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    :cond_1
    iput-object v1, p0, LN1/a;->m:Le3/b;

    .line 31
    .line 32
    return-void
.end method

.method public final onDetachedFromActivityForConfigChanges()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LN1/a;->onDetachedFromActivity()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 1

    .line 1
    iget-object p1, p0, LN1/a;->l:Lh3/p;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lh3/p;->b(Lh3/n;)V

    .line 5
    .line 6
    .line 7
    iput-object v0, p0, LN1/a;->l:Lh3/p;

    .line 8
    .line 9
    return-void
.end method

.method public final onReattachedToActivityForConfigChanges(Le3/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN1/a;->onAttachedToActivity(Le3/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
