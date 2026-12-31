.class public final synthetic LL2/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LM2/f;

.field public final synthetic m:Ljava/lang/Exception;


# direct methods
.method public synthetic constructor <init>(LM2/f;Ljava/lang/Exception;I)V
    .locals 0

    .line 1
    iput p3, p0, LL2/N;->k:I

    iput-object p1, p0, LL2/N;->l:LM2/f;

    iput-object p2, p0, LL2/N;->m:Ljava/lang/Exception;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, LL2/N;->k:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, LL2/N;->m:Ljava/lang/Exception;

    .line 5
    .line 6
    iget-object v3, p0, LL2/N;->l:LM2/f;

    .line 7
    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    const-string v0, "ODIN_QUERY_FAILED"

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v3, v0, v2, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 22
    .line 23
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 24
    .line 25
    new-instance v4, Lw3/c;

    .line 26
    .line 27
    const-string v5, "success"

    .line 28
    .line 29
    invoke-direct {v4, v5, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const/4 v0, -0x1

    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v5, Lw3/c;

    .line 38
    .line 39
    const-string v6, "statusCode"

    .line 40
    .line 41
    invoke-direct {v5, v6, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    new-instance v0, Lw3/c;

    .line 45
    .line 46
    const-string v6, "body"

    .line 47
    .line 48
    invoke-direct {v0, v6, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-nez v1, :cond_0

    .line 56
    .line 57
    const-string v1, "\u8702\u7a9d multipart \u4e0a\u4f20\u5f02\u5e38"

    .line 58
    .line 59
    :cond_0
    new-instance v2, Lw3/c;

    .line 60
    .line 61
    const-string v6, "error"

    .line 62
    .line 63
    invoke-direct {v2, v6, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    filled-new-array {v4, v5, v0, v2}, [Lw3/c;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v3, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    nop

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
