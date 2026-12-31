.class public final Lu3/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lu3/i;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lu3/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu3/p;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lu3/p;->b:Lu3/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public postMessage(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object v0, p0, Lu3/p;->b:Lu3/i;

    .line 2
    .line 3
    iget-object v0, v0, Lu3/i;->a:LQ2/b;

    .line 4
    .line 5
    new-instance v1, Lio/sentry/android/ndk/a;

    .line 6
    .line 7
    const/16 v2, 0x15

    .line 8
    .line 9
    invoke-direct {v1, v2, p0, p1}, Lio/sentry/android/ndk/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, LQ2/b;->f(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
