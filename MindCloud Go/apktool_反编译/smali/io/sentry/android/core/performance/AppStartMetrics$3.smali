.class Lio/sentry/android/core/performance/AppStartMetrics$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lio/sentry/android/core/performance/AppStartMetrics;->registerLifecycleCallbacks(Landroid/app/Application;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lio/sentry/android/core/performance/AppStartMetrics;

.field final synthetic val$handler:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Lio/sentry/android/core/performance/AppStartMetrics;Landroid/os/Handler;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lio/sentry/android/core/performance/AppStartMetrics$3;->this$0:Lio/sentry/android/core/performance/AppStartMetrics;

    .line 2
    .line 3
    iput-object p2, p0, Lio/sentry/android/core/performance/AppStartMetrics$3;->val$handler:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lio/sentry/android/core/performance/AppStartMetrics$3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/android/core/performance/AppStartMetrics$3;->lambda$run$0()V

    return-void
.end method

.method private synthetic lambda$run$0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/performance/AppStartMetrics$3;->this$0:Lio/sentry/android/core/performance/AppStartMetrics;

    .line 2
    .line 3
    invoke-static {v0}, Lio/sentry/android/core/performance/AppStartMetrics;->access$100(Lio/sentry/android/core/performance/AppStartMetrics;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/performance/AppStartMetrics$3;->this$0:Lio/sentry/android/core/performance/AppStartMetrics;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    invoke-static {v0, v1, v2}, Lio/sentry/android/core/performance/AppStartMetrics;->access$002(Lio/sentry/android/core/performance/AppStartMetrics;J)J

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lio/sentry/android/core/performance/AppStartMetrics$3;->val$handler:Landroid/os/Handler;

    .line 11
    .line 12
    new-instance v1, Lio/sentry/android/core/performance/a;

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    invoke-direct {v1, v2, p0}, Lio/sentry/android/core/performance/a;-><init>(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method
