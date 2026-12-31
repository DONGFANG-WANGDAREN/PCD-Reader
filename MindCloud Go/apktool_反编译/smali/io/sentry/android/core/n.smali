.class public final synthetic Lio/sentry/android/core/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;

.field public final synthetic l:J

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;JI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/n;->k:Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;

    iput-wide p2, p0, Lio/sentry/android/core/n;->l:J

    iput p4, p0, Lio/sentry/android/core/n;->m:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-wide v0, p0, Lio/sentry/android/core/n;->l:J

    iget v2, p0, Lio/sentry/android/core/n;->m:I

    iget-object v3, p0, Lio/sentry/android/core/n;->k:Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;

    invoke-static {v3, v0, v1, v2}, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;->b(Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;JI)V

    return-void
.end method
