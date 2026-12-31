.class public final synthetic Lio/sentry/android/core/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/util/LazyEvaluator$Evaluator;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/SentryExecutorService;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/SentryExecutorService;I)V
    .locals 0

    .line 1
    iput p2, p0, Lio/sentry/android/core/u;->a:I

    iput-object p1, p0, Lio/sentry/android/core/u;->b:Lio/sentry/SentryExecutorService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final evaluate()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lio/sentry/android/core/u;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/core/u;->b:Lio/sentry/SentryExecutorService;

    invoke-static {v0}, Lio/sentry/android/core/SentryPerformanceProvider;->b(Lio/sentry/SentryExecutorService;)Lio/sentry/ISentryExecutorService;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/u;->b:Lio/sentry/SentryExecutorService;

    invoke-static {v0}, Lio/sentry/android/core/SentryPerformanceProvider;->a(Lio/sentry/SentryExecutorService;)Lio/sentry/ISentryExecutorService;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
