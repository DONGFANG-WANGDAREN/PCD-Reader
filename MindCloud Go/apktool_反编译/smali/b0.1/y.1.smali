.class public final synthetic Lb0/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX/k;
.implements Lio/sentry/ScopeCallback;
.implements Lio/sentry/util/HintUtils$SentryConsumer;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z


# direct methods
.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 1
    iput p1, p0, Lb0/y;->k:I

    iput-boolean p2, p0, Lb0/y;->l:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Lb0/y;->k:I

    packed-switch v0, :pswitch_data_0

    iget-boolean v0, p0, Lb0/y;->l:Z

    check-cast p1, Lio/sentry/hints/Retryable;

    invoke-static {v0, p1}, Lio/sentry/transport/RateLimiter;->b(ZLio/sentry/hints/Retryable;)V

    return-void

    :pswitch_0
    iget-boolean v0, p0, Lb0/y;->l:Z

    check-cast p1, Lio/sentry/hints/Retryable;

    invoke-static {v0, p1}, Lio/sentry/transport/AsyncHttpTransport;->c(ZLio/sentry/hints/Retryable;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb0/y;->l:Z

    .line 2
    .line 3
    check-cast p1, LU/L;

    .line 4
    .line 5
    invoke-interface {p1, v0}, LU/L;->k(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public run(Lio/sentry/IScope;)V
    .locals 1

    .line 1
    iget v0, p0, Lb0/y;->k:I

    packed-switch v0, :pswitch_data_0

    iget-boolean v0, p0, Lb0/y;->l:Z

    invoke-static {v0, p1}, Lio/sentry/Scopes;->e(ZLio/sentry/IScope;)V

    return-void

    :pswitch_0
    iget-boolean v0, p0, Lb0/y;->l:Z

    invoke-static {v0, p1}, Lio/sentry/Scopes;->g(ZLio/sentry/IScope;)V

    return-void

    :pswitch_1
    iget-boolean v0, p0, Lb0/y;->l:Z

    invoke-static {v0, p1}, Lio/sentry/Scopes;->a(ZLio/sentry/IScope;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
