.class public final synthetic Lio/sentry/android/ndk/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lio/sentry/android/ndk/NdkScopeObserver;

.field public final synthetic m:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/ndk/NdkScopeObserver;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p3, p0, Lio/sentry/android/ndk/c;->k:I

    iput-object p1, p0, Lio/sentry/android/ndk/c;->l:Lio/sentry/android/ndk/NdkScopeObserver;

    iput-object p2, p0, Lio/sentry/android/ndk/c;->m:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lio/sentry/android/ndk/c;->k:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/ndk/c;->l:Lio/sentry/android/ndk/NdkScopeObserver;

    iget-object v1, p0, Lio/sentry/android/ndk/c;->m:Ljava/lang/String;

    invoke-static {v0, v1}, Lio/sentry/android/ndk/NdkScopeObserver;->g(Lio/sentry/android/ndk/NdkScopeObserver;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/ndk/c;->l:Lio/sentry/android/ndk/NdkScopeObserver;

    iget-object v1, p0, Lio/sentry/android/ndk/c;->m:Ljava/lang/String;

    invoke-static {v0, v1}, Lio/sentry/android/ndk/NdkScopeObserver;->d(Lio/sentry/android/ndk/NdkScopeObserver;Ljava/lang/String;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/ndk/c;->l:Lio/sentry/android/ndk/NdkScopeObserver;

    iget-object v1, p0, Lio/sentry/android/ndk/c;->m:Ljava/lang/String;

    invoke-static {v0, v1}, Lio/sentry/android/ndk/NdkScopeObserver;->j(Lio/sentry/android/ndk/NdkScopeObserver;Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
