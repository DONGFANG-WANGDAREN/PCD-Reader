.class public final synthetic LL1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt2/b;
.implements Lio/sentry/Scope$IWithTransaction;
.implements LX/g;
.implements Lu0/m;


# instance fields
.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL1/c;->k:Ljava/lang/Object;

    iput-object p2, p0, LL1/c;->l:Ljava/lang/Object;

    iput-object p3, p0, LL1/c;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ILU/U;[I)Lv2/a0;
    .locals 9

    .line 1
    iget-object v0, p0, LL1/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v5, v0

    .line 4
    check-cast v5, Lu0/j;

    .line 5
    .line 6
    iget-object v0, p0, LL1/c;->l:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v7, v0

    .line 9
    check-cast v7, Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, p0, LL1/c;->m:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v8, v0

    .line 14
    check-cast v8, Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {}, Lv2/I;->i()Lv2/F;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    move v4, v1

    .line 22
    :goto_0
    iget v1, p2, LU/U;->a:I

    .line 23
    .line 24
    if-ge v4, v1, :cond_0

    .line 25
    .line 26
    new-instance v1, Lu0/l;

    .line 27
    .line 28
    aget v6, p3, v4

    .line 29
    .line 30
    move v2, p1

    .line 31
    move-object v3, p2

    .line 32
    invoke-direct/range {v1 .. v8}, Lu0/l;-><init>(ILU/U;ILu0/j;ILjava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v4, v4, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v0}, Lv2/F;->f()Lv2/a0;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public accept(Lio/sentry/ITransaction;)V
    .locals 3

    .line 1
    iget-object v0, p0, LL1/c;->k:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/gestures/SentryGestureListener;

    iget-object v1, p0, LL1/c;->l:Ljava/lang/Object;

    check-cast v1, Lio/sentry/IScope;

    iget-object v2, p0, LL1/c;->m:Ljava/lang/Object;

    check-cast v2, Lio/sentry/ITransaction;

    invoke-static {v0, v1, v2, p1}, Lio/sentry/android/core/internal/gestures/SentryGestureListener;->b(Lio/sentry/android/core/internal/gestures/SentryGestureListener;Lio/sentry/IScope;Lio/sentry/ITransaction;Lio/sentry/ITransaction;)V

    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, LL1/c;->k:Ljava/lang/Object;

    check-cast v0, Lg0/e;

    iget-object v1, p0, LL1/c;->l:Ljava/lang/Object;

    check-cast v1, Lr0/B;

    iget-object v2, p0, LL1/c;->m:Ljava/lang/Object;

    check-cast v2, Lo0/g;

    check-cast p1, Lr0/H;

    .line 2
    iget v0, v0, Lg0/e;->a:I

    invoke-interface {p1, v0, v1, v2}, Lr0/H;->h(ILr0/B;Lo0/g;)V

    return-void
.end method

.method public c(Ljava/lang/Exception;)V
    .locals 10

    .line 1
    iget-object v0, p0, LL1/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LL1/e;

    .line 4
    .line 5
    iget-object v1, p0, LL1/c;->l:Ljava/lang/Object;

    .line 6
    .line 7
    move-object v2, v1

    .line 8
    check-cast v2, Landroid/app/Activity;

    .line 9
    .line 10
    iget-object v1, p0, LL1/c;->m:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, LK1/a;

    .line 13
    .line 14
    instance-of v3, p1, Lc2/j;

    .line 15
    .line 16
    const/4 v9, 0x3

    .line 17
    if-eqz v3, :cond_4

    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    invoke-interface {v1, v9}, LK1/a;->onError(I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    check-cast p1, Lc2/j;

    .line 26
    .line 27
    iget-object p1, p1, Lc2/d;->k:Lcom/google/android/gms/common/api/Status;

    .line 28
    .line 29
    iget v3, p1, Lcom/google/android/gms/common/api/Status;->k:I

    .line 30
    .line 31
    const/4 v4, 0x6

    .line 32
    if-ne v3, v4, :cond_3

    .line 33
    .line 34
    :try_start_0
    iget v4, v0, LL1/e;->e:I

    .line 35
    .line 36
    iget-object p1, p1, Lcom/google/android/gms/common/api/Status;->m:Landroid/app/PendingIntent;

    .line 37
    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v0, 0x0

    .line 43
    :goto_0
    if-nez v0, :cond_2

    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    invoke-static {p1}, Le2/s;->d(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/app/PendingIntent;->getIntentSender()Landroid/content/IntentSender;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    const/4 v7, 0x0

    .line 54
    const/4 v8, 0x0

    .line 55
    const/4 v5, 0x0

    .line 56
    const/4 v6, 0x0

    .line 57
    invoke-virtual/range {v2 .. v8}, Landroid/app/Activity;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;III)V
    :try_end_0
    .catch Landroid/content/IntentSender$SendIntentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :catch_0
    invoke-interface {v1, v9}, LK1/a;->onError(I)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_3
    invoke-interface {v1, v9}, LK1/a;->onError(I)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_4
    check-cast p1, Lc2/d;

    .line 70
    .line 71
    iget-object p1, p1, Lc2/d;->k:Lcom/google/android/gms/common/api/Status;

    .line 72
    .line 73
    iget p1, p1, Lcom/google/android/gms/common/api/Status;->k:I

    .line 74
    .line 75
    const/16 v2, 0x2136

    .line 76
    .line 77
    if-ne p1, v2, :cond_5

    .line 78
    .line 79
    iget-object p1, v0, LL1/e;->f:LL1/j;

    .line 80
    .line 81
    invoke-virtual {v0, p1}, LL1/e;->h(LL1/j;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_5
    invoke-interface {v1, v9}, LK1/a;->onError(I)V

    .line 86
    .line 87
    .line 88
    return-void
.end method
