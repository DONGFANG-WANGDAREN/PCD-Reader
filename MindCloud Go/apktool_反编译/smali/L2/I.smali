.class public final synthetic LL2/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Z


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ZI)V
    .locals 0

    .line 1
    iput p3, p0, LL2/I;->k:I

    iput-object p1, p0, LL2/I;->l:Ljava/lang/Object;

    iput-boolean p2, p0, LL2/I;->m:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LL2/I;->k:I

    .line 2
    .line 3
    iget-boolean v1, p0, LL2/I;->m:Z

    .line 4
    .line 5
    iget-object v2, p0, LL2/I;->l:Ljava/lang/Object;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Ld0/o;

    .line 11
    .line 12
    iget-object v0, v2, Ld0/o;->b:Lb0/z;

    .line 13
    .line 14
    sget-object v2, LX/G;->a:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, v0, Lb0/z;->k:Lb0/E;

    .line 17
    .line 18
    iget-boolean v2, v0, Lb0/E;->b0:Z

    .line 19
    .line 20
    if-ne v2, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iput-boolean v1, v0, Lb0/E;->b0:Z

    .line 24
    .line 25
    iget-object v0, v0, Lb0/E;->n:LX/n;

    .line 26
    .line 27
    new-instance v2, Lb0/y;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-direct {v2, v3, v1}, Lb0/y;-><init>(IZ)V

    .line 31
    .line 32
    .line 33
    const/16 v1, 0x17

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, LX/n;->e(ILX/k;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void

    .line 39
    :pswitch_0
    check-cast v2, LM2/f;

    .line 40
    .line 41
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 42
    .line 43
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_1
    check-cast v2, LM2/f;

    .line 52
    .line 53
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 54
    .line 55
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :pswitch_2
    check-cast v2, LM2/f;

    .line 64
    .line 65
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 66
    .line 67
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :pswitch_3
    check-cast v2, LM2/f;

    .line 76
    .line 77
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 78
    .line 79
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :pswitch_4
    check-cast v2, LM2/f;

    .line 88
    .line 89
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 90
    .line 91
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :pswitch_5
    check-cast v2, LM2/f;

    .line 100
    .line 101
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 102
    .line 103
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
