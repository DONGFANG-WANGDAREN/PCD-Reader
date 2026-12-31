.class public final synthetic LL2/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic l:I

.field public final synthetic m:D

.field public final synthetic n:D

.field public final synthetic o:D


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;IDDD)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/T;->k:Lcom/mindcloudgo/go/MainActivity;

    iput p2, p0, LL2/T;->l:I

    iput-wide p3, p0, LL2/T;->m:D

    iput-wide p5, p0, LL2/T;->n:D

    iput-wide p7, p0, LL2/T;->o:D

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LL2/T;->k:Lcom/mindcloudgo/go/MainActivity;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/mindcloudgo/go/MainActivity;->c0:Lh3/g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v1, p0, LL2/T;->l:I

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Lw3/c;

    .line 14
    .line 15
    const-string v3, "panoId"

    .line 16
    .line 17
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-wide v3, p0, LL2/T;->m:D

    .line 21
    .line 22
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v3, Lw3/c;

    .line 27
    .line 28
    const-string v4, "x"

    .line 29
    .line 30
    invoke-direct {v3, v4, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-wide v4, p0, LL2/T;->n:D

    .line 34
    .line 35
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v4, Lw3/c;

    .line 40
    .line 41
    const-string v5, "y"

    .line 42
    .line 43
    invoke-direct {v4, v5, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-wide v5, p0, LL2/T;->o:D

    .line 47
    .line 48
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v5, Lw3/c;

    .line 53
    .line 54
    const-string v6, "z"

    .line 55
    .line 56
    invoke-direct {v5, v6, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    filled-new-array {v2, v3, v4, v5}, [Lw3/c;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    return-void
.end method
