.class public final Lo2/c;
.super Lo2/u;
.source "SourceFile"


# instance fields
.field public final synthetic c:Lt2/d;

.field public final synthetic d:Lo2/g;


# direct methods
.method public constructor <init>(Lt2/d;Lo2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/c;->c:Lt2/d;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/c;->d:Lo2/g;

    .line 4
    .line 5
    invoke-direct {p0}, Lo2/u;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lo2/s;)V
    .locals 2

    .line 1
    iget-object p1, p1, Lo2/s;->k:Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    iget-object v0, p0, Lo2/c;->c:Lt2/d;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p1, v1, v0}, Ld4/a;->N(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lt2/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final e()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo2/c;->d:Lo2/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo2/g;->i()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
