.class public final Lo2/f;
.super Lo2/u;
.source "SourceFile"


# instance fields
.field public final synthetic c:Lt2/d;


# direct methods
.method public constructor <init>(Lt2/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/f;->c:Lt2/d;

    .line 2
    .line 3
    invoke-direct {p0}, Lo2/u;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lo2/s;)V
    .locals 2

    .line 1
    iget-object p1, p1, Lo2/s;->k:Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-object v1, p0, Lo2/f;->c:Lt2/d;

    .line 6
    .line 7
    invoke-static {p1, v0, v1}, Ld4/a;->N(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lt2/d;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final e()V
    .locals 0

    .line 1
    return-void
.end method
