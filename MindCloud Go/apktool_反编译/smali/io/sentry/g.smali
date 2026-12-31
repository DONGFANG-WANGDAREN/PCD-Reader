.class public final synthetic Lio/sentry/g;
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
    iput p1, p0, Lio/sentry/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final evaluate()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lio/sentry/g;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {}, Lio/sentry/SentryUUID;->generateSpanId()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-static {}, Lio/sentry/SentryOptions;->b()Lio/sentry/SentryDateProvider;

    move-result-object v0

    return-object v0

    :pswitch_1
    invoke-static {}, Lio/sentry/NoOpScopes;->a()Lio/sentry/SentryOptions;

    move-result-object v0

    return-object v0

    :pswitch_2
    invoke-static {}, Lio/sentry/NoOpScope;->a()Lio/sentry/SentryOptions;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
