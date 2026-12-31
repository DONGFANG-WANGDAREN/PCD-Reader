.class public Lg3/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/n;
.implements Lr0/d0;
.implements Lk/g0;
.implements Lj/o;
.implements Lk/z;
.implements Lk0/l;
.implements Ll1/c;
.implements Ld2/i;
.implements LX3/d;
.implements Lv0/p;
.implements Lh3/h;
.implements Lt0/d;


# instance fields
.field public final synthetic k:I

.field public final l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 3

    iput p1, p0, Lg3/n;->k:I

    sparse-switch p1, :sswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, Lh0/d;

    const/high16 v0, 0x3f800000    # 1.0f

    const/4 v1, 0x0

    const/4 v2, 0x5

    .line 4
    invoke-direct {p1, v2, v0, v1}, Ljava/util/LinkedHashMap;-><init>(IFZ)V

    .line 5
    iput-object p1, p0, Lg3/n;->l:Ljava/lang/Object;

    return-void

    .line 6
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance p1, LL1/g;

    .line 8
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lg3/n;->l:Ljava/lang/Object;

    return-void

    .line 10
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    :try_start_0
    invoke-static {}, Lorg/xmlpull/v1/XmlPullParserFactory;->newInstance()Lorg/xmlpull/v1/XmlPullParserFactory;

    move-result-object p1

    iput-object p1, p0, Lg3/n;->l:Ljava/lang/Object;
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Couldn\'t create XmlPullParserFactory instance"

    invoke-direct {v0, v1, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    .line 13
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance p1, Landroid/util/SparseIntArray;

    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p1, p0, Lg3/n;->l:Ljava/lang/Object;

    return-void

    .line 15
    :sswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    new-instance p1, Lu1/n;

    .line 17
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, Lg3/n;->l:Ljava/lang/Object;

    return-void

    .line 19
    :sswitch_4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lg3/n;->l:Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x4 -> :sswitch_4
        0x10 -> :sswitch_3
        0x12 -> :sswitch_2
        0x19 -> :sswitch_1
        0x1c -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lg3/n;->k:I

    iput-object p2, p0, Lg3/n;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 1

    const/16 v0, 0x10

    iput v0, p0, Lg3/n;->k:I

    .line 23
    invoke-direct {p0, v0}, Lg3/n;-><init>(I)V

    .line 24
    const-string v0, "User-Agent"

    invoke-virtual {p0, v0, p1}, Lg3/n;->r(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    const-string p1, "CSeq"

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lg3/n;->r(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p3, :cond_0

    .line 26
    const-string p1, "Session"

    invoke-virtual {p0, p1, p3}, Lg3/n;->r(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public constructor <init>(Lk/m;)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, Lg3/n;->k:I

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    new-instance v0, LC1/l;

    invoke-direct {v0, p1}, LC1/l;-><init>(Lk/m;)V

    iput-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    return-void
.end method

.method public static v(II)I
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    move v3, v2

    .line 5
    :goto_0
    const/4 v4, 0x1

    .line 6
    if-ge v1, p0, :cond_2

    .line 7
    .line 8
    add-int/lit8 v2, v2, 0x1

    .line 9
    .line 10
    if-ne v2, p1, :cond_0

    .line 11
    .line 12
    add-int/lit8 v3, v3, 0x1

    .line 13
    .line 14
    move v2, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    if-le v2, p1, :cond_1

    .line 17
    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 19
    .line 20
    move v2, v4

    .line 21
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    add-int/2addr v2, v4

    .line 25
    if-le v2, p1, :cond_3

    .line 26
    .line 27
    add-int/2addr v3, v4

    .line 28
    :cond_3
    return v3
.end method

.method public static x(I)Z
    .locals 1

    .line 1
    const/16 v0, 0x30

    .line 2
    .line 3
    if-gt v0, p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x39

    .line 6
    .line 7
    if-le p0, v0, :cond_2

    .line 8
    .line 9
    :cond_0
    const/16 v0, 0x23

    .line 10
    .line 11
    if-eq p0, v0, :cond_2

    .line 12
    .line 13
    const/16 v0, 0x2a

    .line 14
    .line 15
    if-ne p0, v0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method


# virtual methods
.method public A(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lorg/chromium/support_lib_boundary/WebSettingsBoundaryInterface;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lorg/chromium/support_lib_boundary/WebSettingsBoundaryInterface;->setPaymentRequestEnabled(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public a(Lj/i;Z)V
    .locals 2

    .line 1
    instance-of v0, p1, Lj/t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lj/t;

    .line 7
    .line 8
    iget-object v0, v0, Lj/t;->w:Lj/i;

    .line 9
    .line 10
    invoke-virtual {v0}, Lj/i;->j()Lj/i;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Lj/i;->c(Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lk/i;

    .line 21
    .line 22
    iget-object v0, v0, Lk/i;->o:Lj/o;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {v0, p1, p2}, Lj/o;->a(Lj/i;Z)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lt2/d;

    .line 2
    .line 3
    check-cast p1, Lo2/h;

    .line 4
    .line 5
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lq2/c;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/google/android/gms/common/internal/a;->p()Landroid/os/IInterface;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lo2/w;

    .line 14
    .line 15
    new-instance v1, Lo2/d;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, v2, p2}, Lo2/d;-><init>(ILt2/d;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lm2/a;->a()Landroid/os/Parcel;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-static {p2, v0}, Lo2/b;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, v1}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p2, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/16 v0, 0x3f

    .line 36
    .line 37
    invoke-virtual {p1, p2, v0}, Lm2/a;->b(Landroid/os/Parcel;I)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public b(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public c(ILa0/b;JI)V
    .locals 8

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Landroid/media/MediaCodec;

    .line 5
    .line 6
    iget-object v4, p2, La0/b;->i:Landroid/media/MediaCodec$CryptoInfo;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    move v2, p1

    .line 10
    move-wide v5, p3

    .line 11
    move v7, p5

    .line 12
    invoke-virtual/range {v1 .. v7}, Landroid/media/MediaCodec;->queueSecureInputBuffer(IILandroid/media/MediaCodec$CryptoInfo;JI)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public d(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/MediaCodec;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/media/MediaCodec;->setParameters(Landroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public f(IIJI)V
    .locals 8

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Landroid/media/MediaCodec;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    move v2, p1

    .line 8
    move v4, p2

    .line 9
    move-wide v5, p3

    .line 10
    move v7, p5

    .line 11
    invoke-virtual/range {v1 .. v7}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public flush()V
    .locals 0

    .line 1
    return-void
.end method

.method public g(Lj/i;Landroid/view/MenuItem;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, Lj/f;

    .line 4
    .line 5
    iget-object p2, p2, Lj/f;->p:Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {p2, p1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public h()V
    .locals 0

    .line 1
    return-void
.end method

.method public i(Lj/i;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lk/i;

    .line 4
    .line 5
    iget-object v1, v0, Lk/i;->m:Lj/i;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne p1, v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    move-object v1, p1

    .line 12
    check-cast v1, Lj/t;

    .line 13
    .line 14
    iget-object v1, v1, Lj/t;->x:Lj/j;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, Lk/i;->o:Lj/o;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {v0, p1}, Lj/o;->i(Lj/i;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :cond_1
    return v2
.end method

.method public j(Lj/i;Lj/j;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lj/f;

    .line 4
    .line 5
    iget-object v1, v0, Lj/f;->p:Landroid/os/Handler;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, Lj/f;->r:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    const/4 v5, -0x1

    .line 19
    if-ge v4, v3, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    check-cast v6, Lj/e;

    .line 26
    .line 27
    iget-object v6, v6, Lj/e;->b:Lj/i;

    .line 28
    .line 29
    if-ne p1, v6, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move v4, v5

    .line 36
    :goto_1
    if-ne v4, v5, :cond_2

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-ge v4, v3, :cond_3

    .line 46
    .line 47
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    move-object v2, v0

    .line 52
    check-cast v2, Lj/e;

    .line 53
    .line 54
    :cond_3
    move-object v5, v2

    .line 55
    new-instance v3, LM2/e;

    .line 56
    .line 57
    const/4 v8, 0x1

    .line 58
    move-object v4, p0

    .line 59
    move-object v7, p1

    .line 60
    move-object v6, p2

    .line 61
    invoke-direct/range {v3 .. v8}, LM2/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 65
    .line 66
    .line 67
    move-result-wide p1

    .line 68
    const-wide/16 v4, 0xc8

    .line 69
    .line 70
    add-long/2addr p1, v4

    .line 71
    invoke-virtual {v1, v3, v7, p1, p2}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;Ljava/lang/Object;J)Z

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public k()V
    .locals 2

    .line 1
    const-string v0, "DIAGNOSTIC_PROFILE_IS_COMPRESSED"

    .line 2
    .line 3
    const-string v1, "ProfileInstaller"

    .line 4
    .line 5
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public l(ILjava/lang/Object;)V
    .locals 3

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const-string v0, ""

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :pswitch_1
    const-string v0, "RESULT_DELETE_SKIP_FILE_SUCCESS"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :pswitch_2
    const-string v0, "RESULT_INSTALL_SKIP_FILE_SUCCESS"

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :pswitch_3
    const-string v0, "RESULT_PARSE_EXCEPTION"

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_4
    const-string v0, "RESULT_IO_EXCEPTION"

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :pswitch_5
    const-string v0, "RESULT_BASELINE_PROFILE_NOT_FOUND"

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :pswitch_6
    const-string v0, "RESULT_DESIRED_FORMAT_UNSUPPORTED"

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_7
    const-string v0, "RESULT_NOT_WRITABLE"

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_8
    const-string v0, "RESULT_UNSUPPORTED_ART_VERSION"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_9
    const-string v0, "RESULT_ALREADY_INSTALLED"

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :pswitch_a
    const-string v0, "RESULT_INSTALL_SUCCESS"

    .line 35
    .line 36
    :goto_0
    const/4 v1, 0x6

    .line 37
    const-string v2, "ProfileInstaller"

    .line 38
    .line 39
    if-eq p1, v1, :cond_0

    .line 40
    .line 41
    const/4 v1, 0x7

    .line 42
    if-eq p1, v1, :cond_0

    .line 43
    .line 44
    const/16 v1, 0x8

    .line 45
    .line 46
    if-eq p1, v1, :cond_0

    .line 47
    .line 48
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    check-cast p2, Ljava/lang/Throwable;

    .line 53
    .line 54
    invoke-static {v2, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    .line 57
    :goto_1
    iget-object p2, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p2, Landroidx/profileinstaller/ProfileInstallReceiver;

    .line 60
    .line 61
    invoke-virtual {p2, p1}, Landroid/content/BroadcastReceiver;->setResultCode(I)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public m(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public n(Ljava/lang/String;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ld2/j;

    .line 4
    .line 5
    iget-object v0, v0, Ld2/j;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lj3/a;

    .line 8
    .line 9
    const/16 v1, 0x3e8

    .line 10
    .line 11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Ld2/j;->n:LW2/w;

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    new-instance v2, LW2/w;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 22
    .line 23
    .line 24
    const/16 v3, 0x3f2

    .line 25
    .line 26
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    const-string v4, "alias"

    .line 31
    .line 32
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    const/16 v3, 0x3f5

    .line 36
    .line 37
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const-string v4, "allScroll"

    .line 42
    .line 43
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    const-string v4, "basic"

    .line 47
    .line 48
    invoke-virtual {v2, v4, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    const/16 v4, 0x3ee

    .line 52
    .line 53
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    const-string v5, "cell"

    .line 58
    .line 59
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    const/16 v4, 0x3ea

    .line 63
    .line 64
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    const-string v5, "click"

    .line 69
    .line 70
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    const/16 v4, 0x3e9

    .line 74
    .line 75
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    const-string v5, "contextMenu"

    .line 80
    .line 81
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    const/16 v4, 0x3f3

    .line 85
    .line 86
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    const-string v5, "copy"

    .line 91
    .line 92
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    const/16 v4, 0x3f4

    .line 96
    .line 97
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    const-string v5, "forbidden"

    .line 102
    .line 103
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    const/16 v5, 0x3fc

    .line 107
    .line 108
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    const-string v6, "grab"

    .line 113
    .line 114
    invoke-virtual {v2, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    const/16 v5, 0x3fd

    .line 118
    .line 119
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    const-string v6, "grabbing"

    .line 124
    .line 125
    invoke-virtual {v2, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    const/16 v5, 0x3eb

    .line 129
    .line 130
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    const-string v6, "help"

    .line 135
    .line 136
    invoke-virtual {v2, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    const-string v5, "move"

    .line 140
    .line 141
    invoke-virtual {v2, v5, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    const/4 v3, 0x0

    .line 145
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    const-string v5, "none"

    .line 150
    .line 151
    invoke-virtual {v2, v5, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    const-string v3, "noDrop"

    .line 155
    .line 156
    invoke-virtual {v2, v3, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    const/16 v3, 0x3ef

    .line 160
    .line 161
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    const-string v4, "precise"

    .line 166
    .line 167
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    const/16 v3, 0x3f0

    .line 171
    .line 172
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    const-string v4, "text"

    .line 177
    .line 178
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    const/16 v3, 0x3f6

    .line 182
    .line 183
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    const-string v4, "resizeColumn"

    .line 188
    .line 189
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    const/16 v4, 0x3f7

    .line 193
    .line 194
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    const-string v5, "resizeDown"

    .line 199
    .line 200
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    const/16 v5, 0x3f8

    .line 204
    .line 205
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    const-string v6, "resizeUpLeft"

    .line 210
    .line 211
    invoke-virtual {v2, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    const/16 v7, 0x3f9

    .line 215
    .line 216
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 217
    .line 218
    .line 219
    move-result-object v7

    .line 220
    const-string v8, "resizeDownRight"

    .line 221
    .line 222
    invoke-virtual {v2, v8, v7}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    const-string v8, "resizeLeft"

    .line 226
    .line 227
    invoke-virtual {v2, v8, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    const-string v8, "resizeLeftRight"

    .line 231
    .line 232
    invoke-virtual {v2, v8, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    const-string v8, "resizeRight"

    .line 236
    .line 237
    invoke-virtual {v2, v8, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    const-string v3, "resizeRow"

    .line 241
    .line 242
    invoke-virtual {v2, v3, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    const-string v3, "resizeUp"

    .line 246
    .line 247
    invoke-virtual {v2, v3, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    const-string v3, "resizeUpDown"

    .line 251
    .line 252
    invoke-virtual {v2, v3, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v2, v6, v7}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    const-string v3, "resizeUpRight"

    .line 259
    .line 260
    invoke-virtual {v2, v3, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    const-string v3, "resizeUpLeftDownRight"

    .line 264
    .line 265
    invoke-virtual {v2, v3, v7}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    const-string v3, "resizeUpRightDownLeft"

    .line 269
    .line 270
    invoke-virtual {v2, v3, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    const/16 v3, 0x3f1

    .line 274
    .line 275
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 276
    .line 277
    .line 278
    move-result-object v3

    .line 279
    const-string v4, "verticalText"

    .line 280
    .line 281
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    const/16 v3, 0x3ec

    .line 285
    .line 286
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    const-string v4, "wait"

    .line 291
    .line 292
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    const/16 v3, 0x3fa

    .line 296
    .line 297
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    const-string v4, "zoomIn"

    .line 302
    .line 303
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    const/16 v3, 0x3fb

    .line 307
    .line 308
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 309
    .line 310
    .line 311
    move-result-object v3

    .line 312
    const-string v4, "zoomOut"

    .line 313
    .line 314
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    sput-object v2, Ld2/j;->n:LW2/w;

    .line 318
    .line 319
    :cond_0
    sget-object v2, Ld2/j;->n:LW2/w;

    .line 320
    .line 321
    invoke-virtual {v2, p1, v1}, Ljava/util/HashMap;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    check-cast p1, Ljava/lang/Integer;

    .line 326
    .line 327
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 328
    .line 329
    .line 330
    move-result p1

    .line 331
    move-object v1, v0

    .line 332
    check-cast v1, LW2/n;

    .line 333
    .line 334
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-static {v1, p1}, Landroid/view/PointerIcon;->getSystemIcon(Landroid/content/Context;I)Landroid/view/PointerIcon;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    invoke-interface {v0, p1}, Lj3/a;->setPointerIcon(Landroid/view/PointerIcon;)V

    .line 343
    .line 344
    .line 345
    return-void
.end method

.method public o(LX3/e;Lz3/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LX3/d;

    .line 4
    .line 5
    new-instance v1, LK/s;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v1, p1, v2}, LK/s;-><init>(LX3/e;I)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1, p2}, LX3/d;->o(LX3/e;Lz3/c;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object p2, LA3/a;->k:LA3/a;

    .line 16
    .line 17
    if-ne p1, p2, :cond_0

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 21
    .line 22
    return-object p1
.end method

.method public onCancel()V
    .locals 2

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lr3/x;

    .line 4
    .line 5
    iget-object v0, v0, Lr3/x;->a:Ln0/n;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, v0, Ln0/n;->k:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-virtual {v0}, Ln0/n;->c()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onMethodCall(Lh3/m;Lh3/o;)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "data"

    .line 4
    .line 5
    move-object/from16 v2, p0

    .line 6
    .line 7
    iget-object v3, v2, Lg3/n;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v3, Ld2/j;

    .line 10
    .line 11
    iget-object v4, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v4, Lio/flutter/plugin/editing/j;

    .line 14
    .line 15
    if-nez v4, :cond_0

    .line 16
    .line 17
    goto/16 :goto_c

    .line 18
    .line 19
    :cond_0
    iget-object v4, v0, Lh3/m;->a:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v0, v0, Lh3/m;->b:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    const/16 v6, 0x8

    .line 31
    .line 32
    const/4 v7, 0x2

    .line 33
    const/4 v8, 0x6

    .line 34
    const/4 v9, 0x4

    .line 35
    const/4 v10, 0x3

    .line 36
    const/4 v11, 0x1

    .line 37
    const/4 v12, 0x0

    .line 38
    const/4 v13, -0x1

    .line 39
    sparse-switch v5, :sswitch_data_0

    .line 40
    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :sswitch_0
    const-string v5, "TextInput.requestAutofill"

    .line 45
    .line 46
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_1

    .line 51
    .line 52
    goto/16 :goto_0

    .line 53
    .line 54
    :cond_1
    const/16 v13, 0x9

    .line 55
    .line 56
    goto/16 :goto_0

    .line 57
    .line 58
    :sswitch_1
    const-string v5, "TextInput.clearClient"

    .line 59
    .line 60
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-nez v4, :cond_2

    .line 65
    .line 66
    goto/16 :goto_0

    .line 67
    .line 68
    :cond_2
    move v13, v6

    .line 69
    goto/16 :goto_0

    .line 70
    .line 71
    :sswitch_2
    const-string v5, "TextInput.finishAutofillContext"

    .line 72
    .line 73
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-nez v4, :cond_3

    .line 78
    .line 79
    goto/16 :goto_0

    .line 80
    .line 81
    :cond_3
    const/4 v13, 0x7

    .line 82
    goto :goto_0

    .line 83
    :sswitch_3
    const-string v5, "TextInput.setEditableSizeAndTransform"

    .line 84
    .line 85
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-nez v4, :cond_4

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_4
    move v13, v8

    .line 93
    goto :goto_0

    .line 94
    :sswitch_4
    const-string v5, "TextInput.sendAppPrivateCommand"

    .line 95
    .line 96
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    if-nez v4, :cond_5

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_5
    const/4 v13, 0x5

    .line 104
    goto :goto_0

    .line 105
    :sswitch_5
    const-string v5, "TextInput.show"

    .line 106
    .line 107
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-nez v4, :cond_6

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_6
    move v13, v9

    .line 115
    goto :goto_0

    .line 116
    :sswitch_6
    const-string v5, "TextInput.hide"

    .line 117
    .line 118
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-nez v4, :cond_7

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_7
    move v13, v10

    .line 126
    goto :goto_0

    .line 127
    :sswitch_7
    const-string v5, "TextInput.setClient"

    .line 128
    .line 129
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-nez v4, :cond_8

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_8
    move v13, v7

    .line 137
    goto :goto_0

    .line 138
    :sswitch_8
    const-string v5, "TextInput.setEditingState"

    .line 139
    .line 140
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    if-nez v4, :cond_9

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_9
    move v13, v11

    .line 148
    goto :goto_0

    .line 149
    :sswitch_9
    const-string v5, "TextInput.setPlatformViewClient"

    .line 150
    .line 151
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    if-nez v4, :cond_a

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_a
    move v13, v12

    .line 159
    :goto_0
    const/16 v4, 0x1a

    .line 160
    .line 161
    const-string v5, "error"

    .line 162
    .line 163
    const/4 v14, 0x0

    .line 164
    packed-switch v13, :pswitch_data_0

    .line 165
    .line 166
    .line 167
    move-object/from16 v0, p2

    .line 168
    .line 169
    check-cast v0, LM2/f;

    .line 170
    .line 171
    invoke-virtual {v0}, LM2/f;->a()V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :pswitch_0
    iget-object v0, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v0, Lio/flutter/plugin/editing/j;

    .line 178
    .line 179
    iget-object v0, v0, Lio/flutter/plugin/editing/j;->a:Lio/flutter/plugin/editing/k;

    .line 180
    .line 181
    iget-object v1, v0, Lio/flutter/plugin/editing/k;->a:Landroid/view/View;

    .line 182
    .line 183
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 184
    .line 185
    if-lt v3, v4, :cond_b

    .line 186
    .line 187
    iget-object v3, v0, Lio/flutter/plugin/editing/k;->c:Landroid/view/autofill/AutofillManager;

    .line 188
    .line 189
    if-eqz v3, :cond_b

    .line 190
    .line 191
    iget-object v3, v0, Lio/flutter/plugin/editing/k;->g:Landroid/util/SparseArray;

    .line 192
    .line 193
    if-eqz v3, :cond_b

    .line 194
    .line 195
    iget-object v3, v0, Lio/flutter/plugin/editing/k;->f:Lg3/o;

    .line 196
    .line 197
    iget-object v3, v3, Lg3/o;->j:LB2/b;

    .line 198
    .line 199
    iget-object v3, v3, LB2/b;->l:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast v3, Ljava/lang/String;

    .line 202
    .line 203
    new-array v4, v7, [I

    .line 204
    .line 205
    invoke-virtual {v1, v4}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 206
    .line 207
    .line 208
    new-instance v5, Landroid/graphics/Rect;

    .line 209
    .line 210
    iget-object v6, v0, Lio/flutter/plugin/editing/k;->m:Landroid/graphics/Rect;

    .line 211
    .line 212
    invoke-direct {v5, v6}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 213
    .line 214
    .line 215
    aget v6, v4, v12

    .line 216
    .line 217
    aget v4, v4, v11

    .line 218
    .line 219
    invoke-virtual {v5, v6, v4}, Landroid/graphics/Rect;->offset(II)V

    .line 220
    .line 221
    .line 222
    iget-object v0, v0, Lio/flutter/plugin/editing/k;->c:Landroid/view/autofill/AutofillManager;

    .line 223
    .line 224
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    invoke-static {v0, v1, v3, v5}, Lio/flutter/plugin/editing/i;->y(Landroid/view/autofill/AutofillManager;Landroid/view/View;ILandroid/graphics/Rect;)V

    .line 229
    .line 230
    .line 231
    :cond_b
    move-object/from16 v0, p2

    .line 232
    .line 233
    check-cast v0, LM2/f;

    .line 234
    .line 235
    invoke-virtual {v0, v14}, LM2/f;->c(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    return-void

    .line 239
    :pswitch_1
    iget-object v0, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 240
    .line 241
    check-cast v0, Lio/flutter/plugin/editing/j;

    .line 242
    .line 243
    iget-object v0, v0, Lio/flutter/plugin/editing/j;->a:Lio/flutter/plugin/editing/k;

    .line 244
    .line 245
    iget-object v1, v0, Lio/flutter/plugin/editing/k;->a:Landroid/view/View;

    .line 246
    .line 247
    iget-object v3, v0, Lio/flutter/plugin/editing/k;->e:LE/n;

    .line 248
    .line 249
    iget v3, v3, LE/n;->b:I

    .line 250
    .line 251
    if-ne v3, v10, :cond_c

    .line 252
    .line 253
    goto :goto_1

    .line 254
    :cond_c
    iget-object v3, v0, Lio/flutter/plugin/editing/k;->h:Lio/flutter/plugin/editing/f;

    .line 255
    .line 256
    invoke-virtual {v3, v0}, Lio/flutter/plugin/editing/f;->e(Lio/flutter/plugin/editing/e;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0}, Lio/flutter/plugin/editing/k;->d()V

    .line 260
    .line 261
    .line 262
    iput-object v14, v0, Lio/flutter/plugin/editing/k;->f:Lg3/o;

    .line 263
    .line 264
    invoke-virtual {v0, v14}, Lio/flutter/plugin/editing/k;->e(Lg3/o;)V

    .line 265
    .line 266
    .line 267
    new-instance v3, LE/n;

    .line 268
    .line 269
    invoke-direct {v3, v11, v12, v8}, LE/n;-><init>(III)V

    .line 270
    .line 271
    .line 272
    iput-object v3, v0, Lio/flutter/plugin/editing/k;->e:LE/n;

    .line 273
    .line 274
    iput-object v14, v0, Lio/flutter/plugin/editing/k;->m:Landroid/graphics/Rect;

    .line 275
    .line 276
    sget-object v3, LE/H;->a:Ljava/lang/reflect/Field;

    .line 277
    .line 278
    invoke-static {v1}, LE/C;->a(Landroid/view/View;)LE/h0;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    if-eqz v3, :cond_d

    .line 283
    .line 284
    iget-object v3, v3, LE/h0;->a:LE/d0;

    .line 285
    .line 286
    invoke-virtual {v3, v6}, LE/d0;->s(I)Z

    .line 287
    .line 288
    .line 289
    move-result v3

    .line 290
    if-nez v3, :cond_d

    .line 291
    .line 292
    iget-object v0, v0, Lio/flutter/plugin/editing/k;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 293
    .line 294
    invoke-virtual {v0, v1}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 295
    .line 296
    .line 297
    :cond_d
    :goto_1
    move-object/from16 v0, p2

    .line 298
    .line 299
    check-cast v0, LM2/f;

    .line 300
    .line 301
    invoke-virtual {v0, v14}, LM2/f;->c(Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    return-void

    .line 305
    :pswitch_2
    iget-object v1, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 306
    .line 307
    check-cast v1, Lio/flutter/plugin/editing/j;

    .line 308
    .line 309
    check-cast v0, Ljava/lang/Boolean;

    .line 310
    .line 311
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 316
    .line 317
    if-lt v3, v4, :cond_10

    .line 318
    .line 319
    iget-object v1, v1, Lio/flutter/plugin/editing/j;->a:Lio/flutter/plugin/editing/k;

    .line 320
    .line 321
    iget-object v1, v1, Lio/flutter/plugin/editing/k;->c:Landroid/view/autofill/AutofillManager;

    .line 322
    .line 323
    if-nez v1, :cond_e

    .line 324
    .line 325
    goto :goto_2

    .line 326
    :cond_e
    if-eqz v0, :cond_f

    .line 327
    .line 328
    invoke-static {v1}, Lio/flutter/plugin/editing/i;->x(Landroid/view/autofill/AutofillManager;)V

    .line 329
    .line 330
    .line 331
    goto :goto_2

    .line 332
    :cond_f
    invoke-static {v1}, Lio/flutter/plugin/editing/i;->D(Landroid/view/autofill/AutofillManager;)V

    .line 333
    .line 334
    .line 335
    goto :goto_2

    .line 336
    :cond_10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 337
    .line 338
    .line 339
    :goto_2
    move-object/from16 v0, p2

    .line 340
    .line 341
    check-cast v0, LM2/f;

    .line 342
    .line 343
    invoke-virtual {v0, v14}, LM2/f;->c(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    return-void

    .line 347
    :pswitch_3
    :try_start_0
    check-cast v0, Lorg/json/JSONObject;

    .line 348
    .line 349
    const-string v1, "width"

    .line 350
    .line 351
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 352
    .line 353
    .line 354
    move-result-wide v7

    .line 355
    const-string v1, "height"

    .line 356
    .line 357
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 358
    .line 359
    .line 360
    move-result-wide v9

    .line 361
    const-string v1, "transform"

    .line 362
    .line 363
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    const/16 v1, 0x10

    .line 368
    .line 369
    new-array v11, v1, [D

    .line 370
    .line 371
    :goto_3
    if-ge v12, v1, :cond_11

    .line 372
    .line 373
    invoke-virtual {v0, v12}, Lorg/json/JSONArray;->getDouble(I)D

    .line 374
    .line 375
    .line 376
    move-result-wide v15

    .line 377
    aput-wide v15, v11, v12

    .line 378
    .line 379
    add-int/lit8 v12, v12, 0x1

    .line 380
    .line 381
    goto :goto_3

    .line 382
    :catch_0
    move-exception v0

    .line 383
    goto :goto_4

    .line 384
    :cond_11
    iget-object v0, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 385
    .line 386
    move-object v6, v0

    .line 387
    check-cast v6, Lio/flutter/plugin/editing/j;

    .line 388
    .line 389
    invoke-virtual/range {v6 .. v11}, Lio/flutter/plugin/editing/j;->b(DD[D)V

    .line 390
    .line 391
    .line 392
    move-object/from16 v0, p2

    .line 393
    .line 394
    check-cast v0, LM2/f;

    .line 395
    .line 396
    invoke-virtual {v0, v14}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 397
    .line 398
    .line 399
    return-void

    .line 400
    :goto_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    move-object/from16 v1, p2

    .line 405
    .line 406
    check-cast v1, LM2/f;

    .line 407
    .line 408
    invoke-virtual {v1, v5, v0, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 409
    .line 410
    .line 411
    goto/16 :goto_c

    .line 412
    .line 413
    :pswitch_4
    :try_start_1
    check-cast v0, Lorg/json/JSONObject;

    .line 414
    .line 415
    const-string v4, "action"

    .line 416
    .line 417
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v4

    .line 421
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    if-eqz v0, :cond_12

    .line 426
    .line 427
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 428
    .line 429
    .line 430
    move-result v6

    .line 431
    if-nez v6, :cond_12

    .line 432
    .line 433
    new-instance v6, Landroid/os/Bundle;

    .line 434
    .line 435
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v6, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    goto :goto_5

    .line 442
    :catch_1
    move-exception v0

    .line 443
    goto :goto_6

    .line 444
    :cond_12
    move-object v6, v14

    .line 445
    :goto_5
    iget-object v0, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 446
    .line 447
    check-cast v0, Lio/flutter/plugin/editing/j;

    .line 448
    .line 449
    iget-object v0, v0, Lio/flutter/plugin/editing/j;->a:Lio/flutter/plugin/editing/k;

    .line 450
    .line 451
    iget-object v1, v0, Lio/flutter/plugin/editing/k;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 452
    .line 453
    iget-object v0, v0, Lio/flutter/plugin/editing/k;->a:Landroid/view/View;

    .line 454
    .line 455
    invoke-virtual {v1, v0, v4, v6}, Landroid/view/inputmethod/InputMethodManager;->sendAppPrivateCommand(Landroid/view/View;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 456
    .line 457
    .line 458
    move-object/from16 v0, p2

    .line 459
    .line 460
    check-cast v0, LM2/f;

    .line 461
    .line 462
    invoke-virtual {v0, v14}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 463
    .line 464
    .line 465
    return-void

    .line 466
    :goto_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    move-object/from16 v1, p2

    .line 471
    .line 472
    check-cast v1, LM2/f;

    .line 473
    .line 474
    invoke-virtual {v1, v5, v0, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 475
    .line 476
    .line 477
    goto/16 :goto_c

    .line 478
    .line 479
    :pswitch_5
    iget-object v0, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 480
    .line 481
    check-cast v0, Lio/flutter/plugin/editing/j;

    .line 482
    .line 483
    iget-object v0, v0, Lio/flutter/plugin/editing/j;->a:Lio/flutter/plugin/editing/k;

    .line 484
    .line 485
    iget-object v1, v0, Lio/flutter/plugin/editing/k;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 486
    .line 487
    iget-object v3, v0, Lio/flutter/plugin/editing/k;->a:Landroid/view/View;

    .line 488
    .line 489
    iget-object v4, v0, Lio/flutter/plugin/editing/k;->f:Lg3/o;

    .line 490
    .line 491
    if-eqz v4, :cond_14

    .line 492
    .line 493
    iget-object v4, v4, Lg3/o;->g:Lg3/p;

    .line 494
    .line 495
    iget v4, v4, Lg3/p;->a:I

    .line 496
    .line 497
    const/16 v5, 0xb

    .line 498
    .line 499
    if-eq v4, v5, :cond_13

    .line 500
    .line 501
    goto :goto_7

    .line 502
    :cond_13
    invoke-virtual {v0}, Lio/flutter/plugin/editing/k;->d()V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v3}, Landroid/view/View;->getApplicationWindowToken()Landroid/os/IBinder;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    invoke-virtual {v1, v0, v12}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 510
    .line 511
    .line 512
    goto :goto_8

    .line 513
    :cond_14
    :goto_7
    invoke-virtual {v3}, Landroid/view/View;->requestFocus()Z

    .line 514
    .line 515
    .line 516
    invoke-virtual {v1, v3, v12}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 517
    .line 518
    .line 519
    :goto_8
    move-object/from16 v0, p2

    .line 520
    .line 521
    check-cast v0, LM2/f;

    .line 522
    .line 523
    invoke-virtual {v0, v14}, LM2/f;->c(Ljava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    return-void

    .line 527
    :pswitch_6
    iget-object v0, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 528
    .line 529
    check-cast v0, Lio/flutter/plugin/editing/j;

    .line 530
    .line 531
    iget-object v0, v0, Lio/flutter/plugin/editing/j;->a:Lio/flutter/plugin/editing/k;

    .line 532
    .line 533
    iget-object v1, v0, Lio/flutter/plugin/editing/k;->e:LE/n;

    .line 534
    .line 535
    iget v1, v1, LE/n;->b:I

    .line 536
    .line 537
    if-ne v1, v9, :cond_15

    .line 538
    .line 539
    invoke-virtual {v0}, Lio/flutter/plugin/editing/k;->d()V

    .line 540
    .line 541
    .line 542
    goto :goto_9

    .line 543
    :cond_15
    iget-object v1, v0, Lio/flutter/plugin/editing/k;->a:Landroid/view/View;

    .line 544
    .line 545
    invoke-virtual {v0}, Lio/flutter/plugin/editing/k;->d()V

    .line 546
    .line 547
    .line 548
    iget-object v0, v0, Lio/flutter/plugin/editing/k;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 549
    .line 550
    invoke-virtual {v1}, Landroid/view/View;->getApplicationWindowToken()Landroid/os/IBinder;

    .line 551
    .line 552
    .line 553
    move-result-object v1

    .line 554
    invoke-virtual {v0, v1, v12}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 555
    .line 556
    .line 557
    :goto_9
    move-object/from16 v0, p2

    .line 558
    .line 559
    check-cast v0, LM2/f;

    .line 560
    .line 561
    invoke-virtual {v0, v14}, LM2/f;->c(Ljava/lang/Object;)V

    .line 562
    .line 563
    .line 564
    return-void

    .line 565
    :pswitch_7
    :try_start_2
    check-cast v0, Lorg/json/JSONArray;

    .line 566
    .line 567
    invoke-virtual {v0, v12}, Lorg/json/JSONArray;->getInt(I)I

    .line 568
    .line 569
    .line 570
    move-result v1

    .line 571
    invoke-virtual {v0, v11}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    iget-object v3, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 576
    .line 577
    check-cast v3, Lio/flutter/plugin/editing/j;

    .line 578
    .line 579
    invoke-static {v0}, Lg3/o;->a(Lorg/json/JSONObject;)Lg3/o;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    invoke-virtual {v3, v1, v0}, Lio/flutter/plugin/editing/j;->a(ILg3/o;)V

    .line 584
    .line 585
    .line 586
    move-object/from16 v0, p2

    .line 587
    .line 588
    check-cast v0, LM2/f;

    .line 589
    .line 590
    invoke-virtual {v0, v14}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/NoSuchFieldException; {:try_start_2 .. :try_end_2} :catch_2

    .line 591
    .line 592
    .line 593
    return-void

    .line 594
    :catch_2
    move-exception v0

    .line 595
    goto :goto_a

    .line 596
    :catch_3
    move-exception v0

    .line 597
    :goto_a
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    move-object/from16 v1, p2

    .line 602
    .line 603
    check-cast v1, LM2/f;

    .line 604
    .line 605
    invoke-virtual {v1, v5, v0, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 606
    .line 607
    .line 608
    goto :goto_c

    .line 609
    :pswitch_8
    :try_start_3
    check-cast v0, Lorg/json/JSONObject;

    .line 610
    .line 611
    iget-object v1, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 612
    .line 613
    check-cast v1, Lio/flutter/plugin/editing/j;

    .line 614
    .line 615
    invoke-static {v0}, Lg3/q;->a(Lorg/json/JSONObject;)Lg3/q;

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    invoke-virtual {v1, v0}, Lio/flutter/plugin/editing/j;->c(Lg3/q;)V

    .line 620
    .line 621
    .line 622
    move-object/from16 v0, p2

    .line 623
    .line 624
    check-cast v0, LM2/f;

    .line 625
    .line 626
    invoke-virtual {v0, v14}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_4

    .line 627
    .line 628
    .line 629
    return-void

    .line 630
    :catch_4
    move-exception v0

    .line 631
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v0

    .line 635
    move-object/from16 v1, p2

    .line 636
    .line 637
    check-cast v1, LM2/f;

    .line 638
    .line 639
    invoke-virtual {v1, v5, v0, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 640
    .line 641
    .line 642
    goto :goto_c

    .line 643
    :pswitch_9
    :try_start_4
    check-cast v0, Lorg/json/JSONObject;

    .line 644
    .line 645
    const-string v1, "platformViewId"

    .line 646
    .line 647
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 648
    .line 649
    .line 650
    move-result v1

    .line 651
    const-string v4, "usesVirtualDisplay"

    .line 652
    .line 653
    invoke-virtual {v0, v4, v12}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 654
    .line 655
    .line 656
    move-result v0

    .line 657
    iget-object v3, v3, Ld2/j;->m:Ljava/lang/Object;

    .line 658
    .line 659
    check-cast v3, Lio/flutter/plugin/editing/j;

    .line 660
    .line 661
    iget-object v3, v3, Lio/flutter/plugin/editing/j;->a:Lio/flutter/plugin/editing/k;

    .line 662
    .line 663
    iget-object v4, v3, Lio/flutter/plugin/editing/k;->a:Landroid/view/View;

    .line 664
    .line 665
    if-eqz v0, :cond_16

    .line 666
    .line 667
    invoke-virtual {v4}, Landroid/view/View;->requestFocus()Z

    .line 668
    .line 669
    .line 670
    new-instance v0, LE/n;

    .line 671
    .line 672
    invoke-direct {v0, v10, v1, v8}, LE/n;-><init>(III)V

    .line 673
    .line 674
    .line 675
    iput-object v0, v3, Lio/flutter/plugin/editing/k;->e:LE/n;

    .line 676
    .line 677
    iget-object v0, v3, Lio/flutter/plugin/editing/k;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 678
    .line 679
    invoke-virtual {v0, v4}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 680
    .line 681
    .line 682
    iput-boolean v12, v3, Lio/flutter/plugin/editing/k;->i:Z

    .line 683
    .line 684
    goto :goto_b

    .line 685
    :cond_16
    new-instance v0, LE/n;

    .line 686
    .line 687
    invoke-direct {v0, v9, v1, v8}, LE/n;-><init>(III)V

    .line 688
    .line 689
    .line 690
    iput-object v0, v3, Lio/flutter/plugin/editing/k;->e:LE/n;

    .line 691
    .line 692
    iput-object v14, v3, Lio/flutter/plugin/editing/k;->j:Landroid/view/inputmethod/InputConnection;

    .line 693
    .line 694
    :goto_b
    move-object/from16 v0, p2

    .line 695
    .line 696
    check-cast v0, LM2/f;

    .line 697
    .line 698
    invoke-virtual {v0, v14}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_5

    .line 699
    .line 700
    .line 701
    return-void

    .line 702
    :catch_5
    move-exception v0

    .line 703
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 704
    .line 705
    .line 706
    move-result-object v0

    .line 707
    move-object/from16 v1, p2

    .line 708
    .line 709
    check-cast v1, LM2/f;

    .line 710
    .line 711
    invoke-virtual {v1, v5, v0, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 712
    .line 713
    .line 714
    :goto_c
    return-void

    .line 715
    :sswitch_data_0
    .sparse-switch
        -0x6a0a6d0c -> :sswitch_9
        -0x3c861a16 -> :sswitch_8
        -0x23d2364 -> :sswitch_7
        0x101f2613 -> :sswitch_6
        0x102423ce -> :sswitch_5
        0x26b1e570 -> :sswitch_4
        0x47cf0f0b -> :sswitch_3
        0x66f8a3d9 -> :sswitch_2
        0x71834287 -> :sswitch_1
        0x7df775f0 -> :sswitch_0
    .end sparse-switch

    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public p(Lr0/e0;)V
    .locals 1

    .line 1
    check-cast p1, Lh0/r;

    .line 2
    .line 3
    iget-object p1, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Lh0/l;

    .line 6
    .line 7
    iget-object v0, p1, Lh0/l;->A:Lr0/y;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lr0/d0;->p(Lr0/e0;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public q(Landroid/net/Uri;LZ/j;)Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v1, Lorg/xmlpull/v1/XmlPullParserFactory;

    .line 5
    .line 6
    invoke-virtual {v1}, Lorg/xmlpull/v1/XmlPullParserFactory;->newPullParser()Lorg/xmlpull/v1/XmlPullParser;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1, p2, v0}, Lorg/xmlpull/v1/XmlPullParser;->setInput(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance p2, Lq0/g;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p2, p1}, Lq0/g;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, v1}, Lq0/d;->e(Lorg/xmlpull/v1/XmlPullParser;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lq0/c;
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    return-object p1

    .line 29
    :catch_0
    move-exception p1

    .line 30
    invoke-virtual {p1}, Lorg/xmlpull/v1/XmlPullParserException;->getDetail()Ljava/lang/Throwable;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    instance-of p2, p2, Ljava/io/IOException;

    .line 35
    .line 36
    if-eqz p2, :cond_0

    .line 37
    .line 38
    invoke-virtual {p1}, Lorg/xmlpull/v1/XmlPullParserException;->getDetail()Ljava/lang/Throwable;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Ljava/io/IOException;

    .line 43
    .line 44
    throw p1

    .line 45
    :cond_0
    invoke-static {v0, p1}, LU/H;->b(Ljava/lang/String;Ljava/lang/Exception;)LU/H;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    throw p1
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lu1/n;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Ln0/o;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {p1, p2}, Lv2/r;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Lu1/n;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, Lv2/v;

    .line 26
    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    invoke-static {}, Lv2/v;->a()Lv2/v;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, v0, Lu1/n;->a:Ljava/lang/Object;

    .line 34
    .line 35
    :cond_0
    invoke-virtual {v1, p1}, Lv2/v;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lv2/C;

    .line 40
    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    sget-object v1, Lv2/I;->l:Lv2/G;

    .line 44
    .line 45
    const-string v1, "expectedSize"

    .line 46
    .line 47
    const/4 v2, 0x4

    .line 48
    invoke-static {v2, v1}, Lv2/r;->d(ILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance v1, Lv2/F;

    .line 52
    .line 53
    invoke-direct {v1, v2}, Lv2/C;-><init>(I)V

    .line 54
    .line 55
    .line 56
    iget-object v2, v0, Lu1/n;->a:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v2, Lv2/v;

    .line 59
    .line 60
    if-nez v2, :cond_1

    .line 61
    .line 62
    invoke-static {}, Lv2/v;->a()Lv2/v;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iput-object v2, v0, Lu1/n;->a:Ljava/lang/Object;

    .line 67
    .line 68
    :cond_1
    invoke-virtual {v2, p1, v1}, Lv2/v;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    :cond_2
    invoke-virtual {v1, p2}, Lv2/C;->a(Ljava/lang/Object;)Lv2/C;

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public s(Ljava/lang/Object;Lh3/g;)V
    .locals 1

    .line 1
    new-instance p1, Lg3/n;

    .line 2
    .line 3
    const/16 v0, 0x1b

    .line 4
    .line 5
    invoke-direct {p1, v0, p2}, Lg3/n;-><init>(ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p2, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p2, Lr3/x;

    .line 11
    .line 12
    iget-object p2, p2, Lr3/x;->a:Ln0/n;

    .line 13
    .line 14
    iput-object p1, p2, Ln0/n;->k:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {p2}, Ln0/n;->c()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public shutdown()V
    .locals 0

    .line 1
    return-void
.end method

.method public start()V
    .locals 0

    .line 1
    return-void
.end method

.method public t(Ljava/util/List;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Ljava/lang/String;

    .line 14
    .line 15
    sget-object v3, LX/G;->a:Ljava/lang/String;

    .line 16
    .line 17
    const-string v3, ":\\s?"

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    array-length v3, v2

    .line 25
    if-ne v3, v4, :cond_0

    .line 26
    .line 27
    aget-object v3, v2, v0

    .line 28
    .line 29
    const/4 v4, 0x1

    .line 30
    aget-object v2, v2, v4

    .line 31
    .line 32
    invoke-virtual {p0, v3, v2}, Lg3/n;->r(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-void
.end method

.method public u(Landroid/text/method/KeyListener;)Landroid/text/method/KeyListener;
    .locals 1

    .line 1
    instance-of v0, p1, Landroid/text/method/NumberKeyListener;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, LC1/l;

    .line 8
    .line 9
    iget-object v0, v0, LC1/l;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, LT2/d;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    instance-of v0, p1, LQ/e;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    if-nez p1, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    return-object p1

    .line 25
    :cond_1
    instance-of v0, p1, Landroid/text/method/NumberKeyListener;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_2
    new-instance v0, LQ/e;

    .line 31
    .line 32
    invoke-direct {v0, p1}, LQ/e;-><init>(Landroid/text/method/KeyListener;)V

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_3
    return-object p1
.end method

.method public w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Li3/a;

    .line 4
    .line 5
    iget-object v1, v0, Li3/a;->b:Landroid/content/Context;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-static {p2}, Li3/a;->a(Ljava/lang/String;)Ljava/util/Locale;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    new-instance v1, Landroid/content/res/Configuration;

    .line 14
    .line 15
    iget-object v2, v0, Li3/a;->b:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-direct {v1, v2}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p2}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, v0, Li3/a;->b:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {p2, v1}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :cond_0
    iget-object p2, v0, Li3/a;->b:Landroid/content/Context;

    .line 38
    .line 39
    invoke-virtual {p2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v2, "string"

    .line 48
    .line 49
    invoke-virtual {v0, p1, v2, p2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :cond_1
    const/4 p1, 0x0

    .line 65
    return-object p1
.end method

.method public y()V
    .locals 12

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lh0/l;

    .line 4
    .line 5
    iget v1, v0, Lh0/l;->B:I

    .line 6
    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    iput v1, v0, Lh0/l;->B:I

    .line 10
    .line 11
    if-lez v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v1, v0, Lh0/l;->D:[Lh0/r;

    .line 15
    .line 16
    array-length v2, v1

    .line 17
    const/4 v3, 0x0

    .line 18
    move v4, v3

    .line 19
    move v5, v4

    .line 20
    :goto_0
    if-ge v4, v2, :cond_1

    .line 21
    .line 22
    aget-object v6, v1, v4

    .line 23
    .line 24
    invoke-virtual {v6}, Lh0/r;->k()V

    .line 25
    .line 26
    .line 27
    iget-object v6, v6, Lh0/r;->S:Lr0/k0;

    .line 28
    .line 29
    iget v6, v6, Lr0/k0;->a:I

    .line 30
    .line 31
    add-int/2addr v5, v6

    .line 32
    add-int/lit8 v4, v4, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    new-array v1, v5, [LU/U;

    .line 36
    .line 37
    iget-object v2, v0, Lh0/l;->D:[Lh0/r;

    .line 38
    .line 39
    array-length v4, v2

    .line 40
    move v5, v3

    .line 41
    move v6, v5

    .line 42
    :goto_1
    if-ge v5, v4, :cond_3

    .line 43
    .line 44
    aget-object v7, v2, v5

    .line 45
    .line 46
    invoke-virtual {v7}, Lh0/r;->k()V

    .line 47
    .line 48
    .line 49
    iget-object v8, v7, Lh0/r;->S:Lr0/k0;

    .line 50
    .line 51
    iget v8, v8, Lr0/k0;->a:I

    .line 52
    .line 53
    move v9, v3

    .line 54
    :goto_2
    if-ge v9, v8, :cond_2

    .line 55
    .line 56
    add-int/lit8 v10, v6, 0x1

    .line 57
    .line 58
    invoke-virtual {v7}, Lh0/r;->k()V

    .line 59
    .line 60
    .line 61
    iget-object v11, v7, Lh0/r;->S:Lr0/k0;

    .line 62
    .line 63
    invoke-virtual {v11, v9}, Lr0/k0;->a(I)LU/U;

    .line 64
    .line 65
    .line 66
    move-result-object v11

    .line 67
    aput-object v11, v1, v6

    .line 68
    .line 69
    add-int/lit8 v9, v9, 0x1

    .line 70
    .line 71
    move v6, v10

    .line 72
    goto :goto_2

    .line 73
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    new-instance v2, Lr0/k0;

    .line 77
    .line 78
    invoke-direct {v2, v1}, Lr0/k0;-><init>([LU/U;)V

    .line 79
    .line 80
    .line 81
    iput-object v2, v0, Lh0/l;->C:Lr0/k0;

    .line 82
    .line 83
    iget-object v1, v0, Lh0/l;->A:Lr0/y;

    .line 84
    .line 85
    invoke-interface {v1, v0}, Lr0/y;->e(Lr0/z;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public z(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lg3/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LC1/l;

    .line 4
    .line 5
    iget-object v0, v0, LC1/l;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, LT2/d;

    .line 8
    .line 9
    iget-object v0, v0, LT2/d;->m:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, LQ/i;

    .line 12
    .line 13
    iget-boolean v1, v0, LQ/i;->m:Z

    .line 14
    .line 15
    if-eq v1, p1, :cond_1

    .line 16
    .line 17
    iget-object v1, v0, LQ/i;->l:LQ/h;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-static {}, LO/j;->a()LO/j;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, v0, LQ/i;->l:LQ/h;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    const-string v3, "initCallback cannot be null"

    .line 31
    .line 32
    invoke-static {v2, v3}, LD/c;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v3, v1, LO/j;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-interface {v4}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 42
    .line 43
    .line 44
    :try_start_0
    iget-object v1, v1, LO/j;->b:Lo/f;

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Lo/f;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 63
    .line 64
    .line 65
    throw p1

    .line 66
    :cond_0
    :goto_0
    iput-boolean p1, v0, LQ/i;->m:Z

    .line 67
    .line 68
    if-eqz p1, :cond_1

    .line 69
    .line 70
    iget-object p1, v0, LQ/i;->k:Lk/m;

    .line 71
    .line 72
    invoke-static {}, LO/j;->a()LO/j;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, LO/j;->b()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    invoke-static {p1, v0}, LQ/i;->a(Landroid/widget/EditText;I)V

    .line 81
    .line 82
    .line 83
    :cond_1
    return-void
.end method
