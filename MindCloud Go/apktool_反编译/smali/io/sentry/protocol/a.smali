.class public final synthetic Lio/sentry/protocol/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/util/LazyEvaluator$Evaluator;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/protocol/SentryId;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/protocol/SentryId;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lio/sentry/protocol/a;->a:I

    iput-object p1, p0, Lio/sentry/protocol/a;->b:Lio/sentry/protocol/SentryId;

    iput-object p2, p0, Lio/sentry/protocol/a;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final evaluate()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lio/sentry/protocol/a;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/protocol/a;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Lio/sentry/protocol/a;->b:Lio/sentry/protocol/SentryId;

    invoke-static {v1, v0}, Lio/sentry/protocol/SentryId;->c(Lio/sentry/protocol/SentryId;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lio/sentry/protocol/a;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/UUID;

    iget-object v1, p0, Lio/sentry/protocol/a;->b:Lio/sentry/protocol/SentryId;

    invoke-static {v1, v0}, Lio/sentry/protocol/SentryId;->a(Lio/sentry/protocol/SentryId;Ljava/util/UUID;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
