.class public final Ld0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LE0/a;

.field public final c:Landroid/os/Handler;

.field public final d:LE2/a;

.field public final e:LS2/d;

.field public final f:Ld0/c;

.field public g:Ld0/b;

.field public h:Landroid/media/AudioDeviceInfo;

.field public i:LU/d;

.field public j:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;LE0/a;LU/d;Landroid/media/AudioDeviceInfo;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Ld0/d;->a:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p2, p0, Ld0/d;->b:LE0/a;

    .line 11
    .line 12
    iput-object p3, p0, Ld0/d;->i:LU/d;

    .line 13
    .line 14
    iput-object p4, p0, Ld0/d;->h:Landroid/media/AudioDeviceInfo;

    .line 15
    .line 16
    sget-object p2, LX/G;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    :goto_0
    new-instance p3, Landroid/os/Handler;

    .line 30
    .line 31
    const/4 p4, 0x0

    .line 32
    invoke-direct {p3, p2, p4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 33
    .line 34
    .line 35
    iput-object p3, p0, Ld0/d;->c:Landroid/os/Handler;

    .line 36
    .line 37
    new-instance p2, LE2/a;

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-direct {p2, v0, p0}, LE2/a;-><init>(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Ld0/d;->d:LE2/a;

    .line 44
    .line 45
    new-instance p2, LS2/d;

    .line 46
    .line 47
    const/4 v0, 0x2

    .line 48
    invoke-direct {p2, v0, p0}, LS2/d;-><init>(ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-object p2, p0, Ld0/d;->e:LS2/d;

    .line 52
    .line 53
    sget-object p2, Ld0/b;->c:Ld0/b;

    .line 54
    .line 55
    sget-object p2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 56
    .line 57
    const-string v0, "Amazon"

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_2

    .line 64
    .line 65
    const-string v0, "Xiaomi"

    .line 66
    .line 67
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    if-eqz p2, :cond_1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    move-object p2, p4

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    :goto_1
    const-string p2, "external_surround_sound_enabled"

    .line 77
    .line 78
    invoke-static {p2}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    :goto_2
    if-eqz p2, :cond_3

    .line 83
    .line 84
    new-instance p4, Ld0/c;

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-direct {p4, p0, p3, p1, p2}, Ld0/c;-><init>(Ld0/d;Landroid/os/Handler;Landroid/content/ContentResolver;Landroid/net/Uri;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    iput-object p4, p0, Ld0/d;->f:Ld0/c;

    .line 94
    .line 95
    return-void
.end method


# virtual methods
.method public final a(Ld0/b;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Ld0/d;->j:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ld0/d;->g:Ld0/b;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ld0/b;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iput-object p1, p0, Ld0/d;->g:Ld0/b;

    .line 14
    .line 15
    iget-object v0, p0, Ld0/d;->b:LE0/a;

    .line 16
    .line 17
    iget-object v0, v0, LE0/a;->l:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Ld0/x;

    .line 20
    .line 21
    invoke-virtual {v0}, Ld0/x;->f()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, Ld0/x;->g:Ld0/b;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Ld0/b;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    iput-object p1, v0, Ld0/x;->g:Ld0/b;

    .line 35
    .line 36
    iget-object p1, v0, Ld0/x;->e:LX/n;

    .line 37
    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    new-instance v0, Lc0/d;

    .line 41
    .line 42
    const/16 v1, 0xc

    .line 43
    .line 44
    invoke-direct {v0, v1}, Lc0/d;-><init>(I)V

    .line 45
    .line 46
    .line 47
    const/4 v1, -0x1

    .line 48
    invoke-virtual {p1, v1, v0}, LX/n;->e(ILX/k;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method
