.class public final synthetic Lio/sentry/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lio/sentry/SendCachedEnvelopeFireAndForgetIntegration;

.field public final synthetic l:Lio/sentry/SentryOptions;

.field public final synthetic m:Lio/sentry/IScopes;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/SendCachedEnvelopeFireAndForgetIntegration;Lio/sentry/SentryOptions;Lio/sentry/IScopes;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/i;->k:Lio/sentry/SendCachedEnvelopeFireAndForgetIntegration;

    iput-object p2, p0, Lio/sentry/i;->l:Lio/sentry/SentryOptions;

    iput-object p3, p0, Lio/sentry/i;->m:Lio/sentry/IScopes;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/i;->l:Lio/sentry/SentryOptions;

    iget-object v1, p0, Lio/sentry/i;->m:Lio/sentry/IScopes;

    iget-object v2, p0, Lio/sentry/i;->k:Lio/sentry/SendCachedEnvelopeFireAndForgetIntegration;

    invoke-static {v2, v0, v1}, Lio/sentry/SendCachedEnvelopeFireAndForgetIntegration;->a(Lio/sentry/SendCachedEnvelopeFireAndForgetIntegration;Lio/sentry/SentryOptions;Lio/sentry/IScopes;)V

    return-void
.end method
