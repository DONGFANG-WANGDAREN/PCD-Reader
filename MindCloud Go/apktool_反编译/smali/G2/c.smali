.class public final synthetic LG2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LG2/f;


# direct methods
.method public synthetic constructor <init>(LG2/f;I)V
    .locals 0

    .line 1
    iput p2, p0, LG2/c;->k:I

    iput-object p1, p0, LG2/c;->l:LG2/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, LG2/c;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG2/c;->l:LG2/f;

    .line 7
    .line 8
    iget v1, v0, LG2/f;->v:I

    .line 9
    .line 10
    if-ltz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, LG2/f;->e()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, LG2/c;->l:LG2/f;

    .line 17
    .line 18
    iget-object v1, v0, LG2/f;->m:Landroid/media/MediaFormat;

    .line 19
    .line 20
    const-string v2, "sample-rate"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const-string v3, "channel-count"

    .line 27
    .line 28
    invoke-virtual {v1, v3}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const/16 v4, 0x10

    .line 33
    .line 34
    int-to-float v4, v4

    .line 35
    const/high16 v5, 0x41000000    # 8.0f

    .line 36
    .line 37
    div-float/2addr v4, v5

    .line 38
    int-to-float v2, v2

    .line 39
    mul-float/2addr v4, v2

    .line 40
    int-to-float v2, v3

    .line 41
    mul-float/2addr v4, v2

    .line 42
    const v2, 0x358637bd    # 1.0E-6f

    .line 43
    .line 44
    .line 45
    mul-float/2addr v4, v2

    .line 46
    iput v4, v0, LG2/f;->t:F

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    :try_start_0
    iget-object v3, v0, LG2/f;->o:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v3}, Landroid/media/MediaCodec;->createByCodecName(Ljava/lang/String;)Landroid/media/MediaCodec;

    .line 52
    .line 53
    .line 54
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 55
    :try_start_1
    new-instance v4, LG2/d;

    .line 56
    .line 57
    invoke-direct {v4, v0}, LG2/d;-><init>(LG2/f;)V

    .line 58
    .line 59
    .line 60
    new-instance v5, Landroid/os/Handler;

    .line 61
    .line 62
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-direct {v5, v6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v4, v5}, Landroid/media/MediaCodec;->setCallback(Landroid/media/MediaCodec$Callback;Landroid/os/Handler;)V

    .line 70
    .line 71
    .line 72
    const/4 v4, 0x1

    .line 73
    invoke-virtual {v3, v1, v2, v2, v4}, Landroid/media/MediaCodec;->configure(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3}, Landroid/media/MediaCodec;->start()V

    .line 77
    .line 78
    .line 79
    iget-object v2, v0, LG2/f;->l:Ld4/a;

    .line 80
    .line 81
    iget-object v4, v0, LG2/f;->k:LI2/c;

    .line 82
    .line 83
    iget-object v4, v4, LI2/c;->a:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v2, v1, v4}, Ld4/a;->i(Landroid/media/MediaFormat;Ljava/lang/String;)LF2/c;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iput-object v3, v0, LG2/f;->q:Landroid/media/MediaCodec;

    .line 90
    .line 91
    iput-object v1, v0, LG2/f;->r:LF2/c;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :catch_0
    move-exception v1

    .line 95
    move-object v2, v3

    .line 96
    goto :goto_0

    .line 97
    :catch_1
    move-exception v1

    .line 98
    :goto_0
    if-eqz v2, :cond_1

    .line 99
    .line 100
    invoke-virtual {v2}, Landroid/media/MediaCodec;->release()V

    .line 101
    .line 102
    .line 103
    :cond_1
    invoke-virtual {v0, v1}, LG2/f;->d(Ljava/lang/Exception;)V

    .line 104
    .line 105
    .line 106
    :goto_1
    return-void

    .line 107
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
