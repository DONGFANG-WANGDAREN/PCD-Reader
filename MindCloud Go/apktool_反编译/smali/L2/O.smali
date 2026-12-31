.class public final synthetic LL2/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(IIILcom/mindcloudgo/go/MainActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput p3, p0, LL2/O;->k:I

    iput-object p4, p0, LL2/O;->l:Lcom/mindcloudgo/go/MainActivity;

    iput p1, p0, LL2/O;->m:I

    iput p2, p0, LL2/O;->n:I

    iput-object p5, p0, LL2/O;->o:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, LL2/O;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL2/O;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/mindcloudgo/go/MainActivity;->T:Lh3/g;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget v1, p0, LL2/O;->m:I

    .line 13
    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Lw3/c;

    .line 19
    .line 20
    const-string v3, "state"

    .line 21
    .line 22
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget v1, p0, LL2/O;->n:I

    .line 26
    .line 27
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v3, Lw3/c;

    .line 32
    .line 33
    const-string v4, "errorCode"

    .line 34
    .line 35
    invoke-direct {v3, v4, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lw3/c;

    .line 39
    .line 40
    const-string v4, "message"

    .line 41
    .line 42
    iget-object v5, p0, LL2/O;->o:Ljava/lang/String;

    .line 43
    .line 44
    invoke-direct {v1, v4, v5}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    filled-new-array {v2, v3, v1}, [Lw3/c;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_0
    return-void

    .line 59
    :pswitch_0
    iget-object v0, p0, LL2/O;->l:Lcom/mindcloudgo/go/MainActivity;

    .line 60
    .line 61
    iget-object v0, v0, Lcom/mindcloudgo/go/MainActivity;->V:Lh3/g;

    .line 62
    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    iget v1, p0, LL2/O;->m:I

    .line 66
    .line 67
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    new-instance v2, Lw3/c;

    .line 72
    .line 73
    const-string v3, "state"

    .line 74
    .line 75
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget v1, p0, LL2/O;->n:I

    .line 79
    .line 80
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    new-instance v3, Lw3/c;

    .line 85
    .line 86
    const-string v4, "progress"

    .line 87
    .line 88
    invoke-direct {v3, v4, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    new-instance v1, Lw3/c;

    .line 92
    .line 93
    const-string v4, "message"

    .line 94
    .line 95
    iget-object v5, p0, LL2/O;->o:Ljava/lang/String;

    .line 96
    .line 97
    invoke-direct {v1, v4, v5}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    filled-new-array {v2, v3, v1}, [Lw3/c;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :cond_1
    return-void

    .line 112
    nop

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
