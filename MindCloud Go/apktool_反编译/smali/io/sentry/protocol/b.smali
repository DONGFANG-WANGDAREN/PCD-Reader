.class public final synthetic Lio/sentry/protocol/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/util/LazyEvaluator$Evaluator;


# virtual methods
.method public final evaluate()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/SentryUUID;->generateSentryId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
