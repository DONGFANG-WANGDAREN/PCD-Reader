.class public final synthetic Lio/sentry/android/core/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/ScopeCallback;
.implements Lu0/m;


# instance fields
.field public final synthetic k:Z

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/Session$State;ZLjava/util/concurrent/atomic/AtomicReference;Lio/sentry/SentryOptions;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/r;->l:Ljava/lang/Object;

    iput-boolean p2, p0, Lio/sentry/android/core/r;->k:Z

    iput-object p3, p0, Lio/sentry/android/core/r;->m:Ljava/lang/Object;

    iput-object p4, p0, Lio/sentry/android/core/r;->n:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lu0/p;Lu0/j;Z[I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/r;->l:Ljava/lang/Object;

    iput-object p2, p0, Lio/sentry/android/core/r;->m:Ljava/lang/Object;

    iput-boolean p3, p0, Lio/sentry/android/core/r;->k:Z

    iput-object p4, p0, Lio/sentry/android/core/r;->n:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(ILU/U;[I)Lv2/a0;
    .locals 11

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/r;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lu0/p;

    .line 4
    .line 5
    iget-object v1, p0, Lio/sentry/android/core/r;->m:Ljava/lang/Object;

    .line 6
    .line 7
    move-object v6, v1

    .line 8
    check-cast v6, Lu0/j;

    .line 9
    .line 10
    iget-object v1, p0, Lio/sentry/android/core/r;->n:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, [I

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    new-instance v9, Lu0/e;

    .line 18
    .line 19
    invoke-direct {v9, v0, v6}, Lu0/e;-><init>(Lu0/p;Lu0/j;)V

    .line 20
    .line 21
    .line 22
    aget v10, v1, p1

    .line 23
    .line 24
    invoke-static {}, Lv2/I;->i()Lv2/F;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v1, 0x0

    .line 29
    move v5, v1

    .line 30
    :goto_0
    iget v1, p2, LU/U;->a:I

    .line 31
    .line 32
    if-ge v5, v1, :cond_0

    .line 33
    .line 34
    new-instance v2, Lu0/f;

    .line 35
    .line 36
    aget v7, p3, v5

    .line 37
    .line 38
    iget-boolean v8, p0, Lio/sentry/android/core/r;->k:Z

    .line 39
    .line 40
    move v3, p1

    .line 41
    move-object v4, p2

    .line 42
    invoke-direct/range {v2 .. v10}, Lu0/f;-><init>(ILU/U;ILu0/j;IZLu0/e;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, Lv2/C;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v5, v5, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {v0}, Lv2/F;->f()Lv2/a0;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    return-object p1
.end method

.method public run(Lio/sentry/IScope;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/r;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/Session$State;

    iget-object v1, p0, Lio/sentry/android/core/r;->m:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v2, p0, Lio/sentry/android/core/r;->n:Ljava/lang/Object;

    check-cast v2, Lio/sentry/SentryOptions;

    iget-boolean v3, p0, Lio/sentry/android/core/r;->k:Z

    invoke-static {v0, v3, v1, v2, p1}, Lio/sentry/android/core/InternalSentrySdk;->a(Lio/sentry/Session$State;ZLjava/util/concurrent/atomic/AtomicReference;Lio/sentry/SentryOptions;Lio/sentry/IScope;)V

    return-void
.end method
