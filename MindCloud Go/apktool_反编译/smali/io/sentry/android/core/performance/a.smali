.class public final synthetic Lio/sentry/android/core/performance/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lio/sentry/android/core/performance/a;->k:I

    iput-object p2, p0, Lio/sentry/android/core/performance/a;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget v0, p0, Lio/sentry/android/core/performance/a;->k:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/core/performance/a;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/performance/AppStartMetrics$3;

    invoke-static {v0}, Lio/sentry/android/core/performance/AppStartMetrics$3;->a(Lio/sentry/android/core/performance/AppStartMetrics$3;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/performance/a;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/performance/AppStartMetrics;

    invoke-static {v0}, Lio/sentry/android/core/performance/AppStartMetrics;->b(Lio/sentry/android/core/performance/AppStartMetrics;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/core/performance/a;->l:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/performance/AppStartMetrics;

    invoke-static {v0}, Lio/sentry/android/core/performance/AppStartMetrics;->a(Lio/sentry/android/core/performance/AppStartMetrics;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
