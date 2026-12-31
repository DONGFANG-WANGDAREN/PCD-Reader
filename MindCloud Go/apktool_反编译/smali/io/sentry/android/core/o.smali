.class public final synthetic Lio/sentry/android/core/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/util/LazyEvaluator$Evaluator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lio/sentry/android/core/o;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final evaluate()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lio/sentry/android/core/o;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {}, Lio/sentry/android/core/ActivityFramesTracker;->f()Landroidx/core/app/FrameMetricsAggregator;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-static {}, Lio/sentry/android/core/LifecycleWatcher;->b()Ljava/util/Timer;

    move-result-object v0

    return-object v0

    :pswitch_1
    invoke-static {}, Lio/sentry/android/core/DefaultAndroidEventProcessor;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
