.class public final synthetic Lio/sentry/android/core/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:J

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;JLandroid/content/res/Configuration;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lio/sentry/android/core/m;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/m;->m:Ljava/lang/Object;

    iput-wide p2, p0, Lio/sentry/android/core/m;->l:J

    iput-object p4, p0, Lio/sentry/android/core/m;->n:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;JI)V
    .locals 0

    .line 2
    iput p5, p0, Lio/sentry/android/core/m;->k:I

    iput-object p1, p0, Lio/sentry/android/core/m;->m:Ljava/lang/Object;

    iput-object p2, p0, Lio/sentry/android/core/m;->n:Ljava/lang/Object;

    iput-wide p3, p0, Lio/sentry/android/core/m;->l:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lio/sentry/android/core/m;->k:I

    .line 2
    .line 3
    iget-wide v1, p0, Lio/sentry/android/core/m;->l:J

    .line 4
    .line 5
    iget-object v3, p0, Lio/sentry/android/core/m;->n:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v4, p0, Lio/sentry/android/core/m;->m:Ljava/lang/Object;

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v4, Ld0/o;

    .line 13
    .line 14
    iget-object v0, v4, Ld0/o;->b:Lb0/z;

    .line 15
    .line 16
    sget-object v4, LX/G;->a:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 19
    .line 20
    iget-object v4, v0, Lb0/E;->t:Lc0/f;

    .line 21
    .line 22
    invoke-virtual {v4}, Lc0/f;->K()Lc0/a;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    new-instance v6, LE0/a;

    .line 27
    .line 28
    invoke-direct {v6, v5, v3, v1, v2}, LE0/a;-><init>(Lc0/a;Ljava/lang/Object;J)V

    .line 29
    .line 30
    .line 31
    const/16 v1, 0x1a

    .line 32
    .line 33
    invoke-virtual {v4, v5, v1, v6}, Lc0/f;->L(Lc0/a;ILX/k;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, v0, Lb0/E;->T:Ljava/lang/Object;

    .line 37
    .line 38
    if-ne v2, v3, :cond_0

    .line 39
    .line 40
    iget-object v0, v0, Lb0/E;->n:LX/n;

    .line 41
    .line 42
    new-instance v2, LA0/a;

    .line 43
    .line 44
    const/16 v3, 0x13

    .line 45
    .line 46
    invoke-direct {v2, v3}, LA0/a;-><init>(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1, v2}, LX/n;->e(ILX/k;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void

    .line 53
    :pswitch_0
    check-cast v4, Lio/sentry/android/replay/capture/BufferCaptureStrategy;

    .line 54
    .line 55
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 56
    .line 57
    invoke-static {v4, v3, v1, v2}, Lio/sentry/android/replay/capture/BufferCaptureStrategy;->a(Lio/sentry/android/replay/capture/BufferCaptureStrategy;Lkotlin/jvm/functions/Function2;J)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_1
    check-cast v4, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;

    .line 62
    .line 63
    check-cast v3, Landroid/content/res/Configuration;

    .line 64
    .line 65
    invoke-static {v4, v1, v2, v3}, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;->a(Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;JLandroid/content/res/Configuration;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
