.class public final synthetic Lio/sentry/android/core/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:Lio/sentry/android/core/SentryUserFeedbackDialog;

.field public final synthetic l:Landroid/widget/EditText;

.field public final synthetic m:Landroid/widget/EditText;

.field public final synthetic n:Landroid/widget/EditText;

.field public final synthetic o:Lio/sentry/SentryFeedbackOptions;

.field public final synthetic p:Landroid/widget/TextView;

.field public final synthetic q:Landroid/widget/TextView;

.field public final synthetic r:Landroid/widget/TextView;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/SentryUserFeedbackDialog;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Lio/sentry/SentryFeedbackOptions;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/w;->k:Lio/sentry/android/core/SentryUserFeedbackDialog;

    iput-object p2, p0, Lio/sentry/android/core/w;->l:Landroid/widget/EditText;

    iput-object p3, p0, Lio/sentry/android/core/w;->m:Landroid/widget/EditText;

    iput-object p4, p0, Lio/sentry/android/core/w;->n:Landroid/widget/EditText;

    iput-object p5, p0, Lio/sentry/android/core/w;->o:Lio/sentry/SentryFeedbackOptions;

    iput-object p6, p0, Lio/sentry/android/core/w;->p:Landroid/widget/TextView;

    iput-object p7, p0, Lio/sentry/android/core/w;->q:Landroid/widget/TextView;

    iput-object p8, p0, Lio/sentry/android/core/w;->r:Landroid/widget/TextView;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 9

    .line 1
    iget-object v6, p0, Lio/sentry/android/core/w;->q:Landroid/widget/TextView;

    iget-object v7, p0, Lio/sentry/android/core/w;->r:Landroid/widget/TextView;

    iget-object v0, p0, Lio/sentry/android/core/w;->k:Lio/sentry/android/core/SentryUserFeedbackDialog;

    iget-object v1, p0, Lio/sentry/android/core/w;->l:Landroid/widget/EditText;

    iget-object v2, p0, Lio/sentry/android/core/w;->m:Landroid/widget/EditText;

    iget-object v3, p0, Lio/sentry/android/core/w;->n:Landroid/widget/EditText;

    iget-object v4, p0, Lio/sentry/android/core/w;->o:Lio/sentry/SentryFeedbackOptions;

    iget-object v5, p0, Lio/sentry/android/core/w;->p:Landroid/widget/TextView;

    move-object v8, p1

    invoke-static/range {v0 .. v8}, Lio/sentry/android/core/SentryUserFeedbackDialog;->c(Lio/sentry/android/core/SentryUserFeedbackDialog;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Lio/sentry/SentryFeedbackOptions;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;)V

    return-void
.end method
