.class public final LQ2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/r;


# instance fields
.field public k:LM2/f;

.field public l:Ljava/util/concurrent/atomic/AtomicBoolean;


# virtual methods
.method public final a(IILandroid/content/Intent;)Z
    .locals 1

    .line 1
    const/16 p2, 0x5873

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    if-ne p1, p2, :cond_1

    .line 5
    .line 6
    sget-object p1, Ldev/fluttercommunity/plus/share/SharePlusPendingIntent;->a:Ljava/lang/String;

    .line 7
    .line 8
    iget-object p2, p0, LQ2/d;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p2, p3, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, LQ2/d;->k:LM2/f;

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    iput-object p1, p0, LQ2/d;->k:LM2/f;

    .line 26
    .line 27
    :cond_0
    return v0

    .line 28
    :cond_1
    return p3
.end method

.method public final b(LM2/f;)Z
    .locals 4

    .line 1
    iget-object v0, p0, LQ2/d;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v3

    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    const-string v3, ""

    .line 12
    .line 13
    sput-object v3, Ldev/fluttercommunity/plus/share/SharePlusPendingIntent;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LQ2/d;->k:LM2/f;

    .line 19
    .line 20
    return v1

    .line 21
    :cond_0
    const-string v0, "prior share-sheet did not call back, did you await it? Maybe use non-result variant"

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    const-string v3, "Share callback error"

    .line 25
    .line 26
    invoke-virtual {p1, v3, v0, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return v2
.end method
