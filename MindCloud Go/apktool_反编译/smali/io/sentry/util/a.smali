.class public final synthetic Lio/sentry/util/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/util/LazyEvaluator$Evaluator;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/util/LoadClass;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/util/LoadClass;Ljava/lang/String;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lio/sentry/util/a;->a:I

    iput-object p1, p0, Lio/sentry/util/a;->b:Lio/sentry/util/LoadClass;

    iput-object p2, p0, Lio/sentry/util/a;->c:Ljava/lang/String;

    iput-object p3, p0, Lio/sentry/util/a;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final evaluate()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lio/sentry/util/a;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/util/a;->d:Ljava/lang/Object;

    check-cast v0, Lio/sentry/SentryOptions;

    iget-object v1, p0, Lio/sentry/util/a;->b:Lio/sentry/util/LoadClass;

    iget-object v2, p0, Lio/sentry/util/a;->c:Ljava/lang/String;

    invoke-static {v1, v2, v0}, Lio/sentry/util/LoadClass;->a(Lio/sentry/util/LoadClass;Ljava/lang/String;Lio/sentry/SentryOptions;)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lio/sentry/util/a;->d:Ljava/lang/Object;

    check-cast v0, Lio/sentry/ILogger;

    iget-object v1, p0, Lio/sentry/util/a;->b:Lio/sentry/util/LoadClass;

    iget-object v2, p0, Lio/sentry/util/a;->c:Ljava/lang/String;

    invoke-static {v1, v2, v0}, Lio/sentry/util/LoadClass;->b(Lio/sentry/util/LoadClass;Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
