.class public final synthetic Lio/sentry/android/core/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/ScopeCallback;
.implements Lio/sentry/android/core/SentryShakeDetector$Listener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lio/sentry/android/core/s;->k:I

    iput-object p2, p0, Lio/sentry/android/core/s;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onShake()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/s;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/FeedbackShakeIntegration;

    invoke-static {v0}, Lio/sentry/android/core/FeedbackShakeIntegration;->b(Lio/sentry/android/core/FeedbackShakeIntegration;)V

    return-void
.end method

.method public run(Lio/sentry/IScope;)V
    .locals 1

    .line 1
    iget v0, p0, Lio/sentry/android/core/s;->k:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/s;->l:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-static {v0, p1}, Lio/sentry/android/core/SentryAndroid;->b(Ljava/util/concurrent/atomic/AtomicBoolean;Lio/sentry/IScope;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/core/s;->l:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-static {v0, p1}, Lio/sentry/android/core/InternalSentrySdk;->c(Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/IScope;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lio/sentry/android/core/s;->l:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-static {v0, p1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->j(Ljava/lang/String;Lio/sentry/IScope;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lio/sentry/android/core/s;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/LifecycleWatcher;

    invoke-static {v0, p1}, Lio/sentry/android/core/LifecycleWatcher;->a(Lio/sentry/android/core/LifecycleWatcher;Lio/sentry/IScope;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
