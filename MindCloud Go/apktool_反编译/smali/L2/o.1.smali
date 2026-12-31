.class public final synthetic LL2/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/a;


# instance fields
.field public final synthetic k:Lcom/mindcloudgo/go/MainActivity;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Ljava/util/ArrayList;

.field public final synthetic n:Ljava/util/Map;

.field public final synthetic o:Ljava/util/Map;

.field public final synthetic p:Ljava/lang/String;

.field public final synthetic q:I

.field public final synthetic r:Z

.field public final synthetic s:LM2/f;


# direct methods
.method public synthetic constructor <init>(Lcom/mindcloudgo/go/MainActivity;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;IZLM2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/o;->k:Lcom/mindcloudgo/go/MainActivity;

    iput-object p2, p0, LL2/o;->l:Ljava/lang/String;

    iput-object p3, p0, LL2/o;->m:Ljava/util/ArrayList;

    iput-object p4, p0, LL2/o;->n:Ljava/util/Map;

    iput-object p5, p0, LL2/o;->o:Ljava/util/Map;

    iput-object p6, p0, LL2/o;->p:Ljava/lang/String;

    iput p7, p0, LL2/o;->q:I

    iput-boolean p8, p0, LL2/o;->r:Z

    iput-object p9, p0, LL2/o;->s:LM2/f;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    .line 1
    iget-object v1, p0, LL2/o;->k:Lcom/mindcloudgo/go/MainActivity;

    .line 2
    .line 3
    iget-object v3, p0, LL2/o;->l:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v4, p0, LL2/o;->m:Ljava/util/ArrayList;

    .line 6
    .line 7
    iget-object v5, p0, LL2/o;->n:Ljava/util/Map;

    .line 8
    .line 9
    iget-object v6, p0, LL2/o;->o:Ljava/util/Map;

    .line 10
    .line 11
    iget-object v7, p0, LL2/o;->p:Ljava/lang/String;

    .line 12
    .line 13
    iget v8, p0, LL2/o;->q:I

    .line 14
    .line 15
    iget-boolean v9, p0, LL2/o;->r:Z

    .line 16
    .line 17
    iget-object v10, p0, LL2/o;->s:LM2/f;

    .line 18
    .line 19
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 20
    .line 21
    const/4 v11, 0x0

    .line 22
    :try_start_0
    iget-object v0, v1, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    iget-object v12, v1, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    :try_start_1
    new-instance v0, Lk/W0;

    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    invoke-direct {v0, v1, v2}, Lk/W0;-><init>(Landroid/content/Context;I)V

    .line 32
    .line 33
    .line 34
    iput-object v0, v1, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 35
    .line 36
    :cond_0
    move-object v2, v0

    .line 37
    goto :goto_0

    .line 38
    :catch_0
    move-exception v0

    .line 39
    goto :goto_1

    .line 40
    :goto_0
    const-wide/16 v13, 0x1388

    .line 41
    .line 42
    invoke-virtual {v2, v13, v14}, Lk/W0;->n(J)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-virtual/range {v2 .. v9}, Lk/W0;->g(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;IZ)LL2/d;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    new-instance v2, LL2/M;

    .line 53
    .line 54
    invoke-direct {v2, v10, v0, v11}, LL2/M;-><init>(LM2/f;LL2/d;I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v12, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_1
    new-instance v0, LL2/K;

    .line 62
    .line 63
    const/4 v2, 0x2

    .line 64
    invoke-direct {v0, v10, v2}, LL2/K;-><init>(LM2/f;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v12, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :goto_1
    const-string v2, "MCG_MainActivity"

    .line 72
    .line 73
    const-string v3, "\u8702\u7a9d multipart \u4e0a\u4f20\u8c03\u5ea6\u5f02\u5e38"

    .line 74
    .line 75
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 76
    .line 77
    .line 78
    iget-object v1, v1, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 79
    .line 80
    new-instance v2, LL2/N;

    .line 81
    .line 82
    invoke-direct {v2, v10, v0, v11}, LL2/N;-><init>(LM2/f;Ljava/lang/Exception;I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 86
    .line 87
    .line 88
    :goto_2
    sget-object v0, Lw3/h;->a:Lw3/h;

    .line 89
    .line 90
    return-object v0
.end method
