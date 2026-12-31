.class public final synthetic Lio/sentry/android/core/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lio/sentry/android/core/b;->k:I

    iput-object p2, p0, Lio/sentry/android/core/b;->l:Ljava/lang/Object;

    iput-object p3, p0, Lio/sentry/android/core/b;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lio/sentry/android/core/b;->k:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/core/b;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/FeedbackShakeIntegration;

    iget-object v1, p0, Lio/sentry/android/core/b;->m:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    invoke-static {v0, v1}, Lio/sentry/android/core/FeedbackShakeIntegration;->c(Lio/sentry/android/core/FeedbackShakeIntegration;Landroid/app/Activity;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/b;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/FeedbackShakeIntegration;

    iget-object v1, p0, Lio/sentry/android/core/b;->m:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    invoke-static {v0, v1}, Lio/sentry/android/core/FeedbackShakeIntegration;->a(Lio/sentry/android/core/FeedbackShakeIntegration;Ljava/lang/Runnable;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/core/b;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/AppState;

    iget-object v1, p0, Lio/sentry/android/core/b;->m:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/core/AppState$LifecycleObserver;

    invoke-static {v0, v1}, Lio/sentry/android/core/AppState;->b(Lio/sentry/android/core/AppState;Lio/sentry/android/core/AppState$LifecycleObserver;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lio/sentry/android/core/b;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/AppState;

    iget-object v1, p0, Lio/sentry/android/core/b;->m:Ljava/lang/Object;

    check-cast v1, Lio/sentry/ILogger;

    invoke-static {v0, v1}, Lio/sentry/android/core/AppState;->a(Lio/sentry/android/core/AppState;Lio/sentry/ILogger;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lio/sentry/android/core/b;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/ANRWatchDog;

    iget-object v1, p0, Lio/sentry/android/core/b;->m:Ljava/lang/Object;

    check-cast v1, Lio/sentry/transport/ICurrentDateProvider;

    invoke-static {v0, v1}, Lio/sentry/android/core/ANRWatchDog;->a(Lio/sentry/android/core/ANRWatchDog;Lio/sentry/transport/ICurrentDateProvider;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
