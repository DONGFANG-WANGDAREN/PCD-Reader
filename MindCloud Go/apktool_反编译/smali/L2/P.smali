.class public final synthetic LL2/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic l:I

.field public final synthetic m:F

.field public final synthetic n:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;IFLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/P;->k:Lcom/mindcloudgo/go/MainActivity;

    iput p2, p0, LL2/P;->l:I

    iput p3, p0, LL2/P;->m:F

    iput-object p4, p0, LL2/P;->n:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LL2/P;->k:Lcom/mindcloudgo/go/MainActivity;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/mindcloudgo/go/MainActivity;->h0:Lh3/g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v1, p0, LL2/P;->l:I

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
    const-string v3, "state"

    .line 16
    .line 17
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget v1, p0, LL2/P;->m:F

    .line 21
    .line 22
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v3, Lw3/c;

    .line 27
    .line 28
    const-string v4, "progress"

    .line 29
    .line 30
    invoke-direct {v3, v4, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Lw3/c;

    .line 34
    .line 35
    const-string v4, "message"

    .line 36
    .line 37
    iget-object v5, p0, LL2/P;->n:Ljava/lang/String;

    .line 38
    .line 39
    invoke-direct {v1, v4, v5}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    filled-new-array {v2, v3, v1}, [Lw3/c;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method
