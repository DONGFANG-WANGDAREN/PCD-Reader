.class public final Lt2/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt2/h;


# instance fields
.field public final a:Lt2/i;


# direct methods
.method public constructor <init>(Lt2/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt2/f;->a:Lt2/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lt2/i;)V
    .locals 3

    .line 1
    new-instance v0, LB/a;

    .line 2
    .line 3
    const/16 v1, 0xc

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, p0, p1, v1, v2}, LB/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, LB/a;->run()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
