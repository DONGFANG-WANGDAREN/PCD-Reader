.class public final synthetic LL2/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic l:J

.field public final synthetic m:J


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/W;->k:Lcom/mindcloudgo/go/MainActivity;

    iput-wide p2, p0, LL2/W;->l:J

    iput-wide p4, p0, LL2/W;->m:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LL2/W;->k:Lcom/mindcloudgo/go/MainActivity;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/mindcloudgo/go/MainActivity;->g0:Lh3/g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-wide v1, p0, LL2/W;->l:J

    .line 8
    .line 9
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Lw3/c;

    .line 14
    .line 15
    const-string v3, "processedBytes"

    .line 16
    .line 17
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-wide v3, p0, LL2/W;->m:J

    .line 21
    .line 22
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v3, Lw3/c;

    .line 27
    .line 28
    const-string v4, "totalBytes"

    .line 29
    .line 30
    invoke-direct {v3, v4, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    filled-new-array {v2, v3}, [Lw3/c;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method
