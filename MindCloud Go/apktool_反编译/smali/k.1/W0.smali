.class public final Lk/W0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/n;
.implements Lh3/h;
.implements Le3/b;


# instance fields
.field public k:Landroid/content/Context;

.field public l:Ljava/lang/Object;

.field public m:Ljava/lang/Object;

.field public n:Ljava/lang/Object;

.field public o:Ljava/lang/Object;

.field public p:Ljava/lang/Object;

.field public q:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 3

    .line 1
    packed-switch p2, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    .line 7
    new-instance p2, Landroid/view/WindowManager$LayoutParams;

    .line 8
    .line 9
    invoke-direct {p2}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lk/W0;->n:Ljava/lang/Object;

    .line 13
    .line 14
    new-instance v0, Landroid/graphics/Rect;

    .line 15
    .line 16
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lk/W0;->o:Ljava/lang/Object;

    .line 20
    .line 21
    const/4 v0, 0x2

    .line 22
    new-array v1, v0, [I

    .line 23
    .line 24
    iput-object v1, p0, Lk/W0;->p:Ljava/lang/Object;

    .line 25
    .line 26
    new-array v0, v0, [I

    .line 27
    .line 28
    iput-object v0, p0, Lk/W0;->q:Ljava/lang/Object;

    .line 29
    .line 30
    iput-object p1, p0, Lk/W0;->k:Landroid/content/Context;

    .line 31
    .line 32
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const v1, 0x7f0b001b

    .line 37
    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lk/W0;->l:Ljava/lang/Object;

    .line 45
    .line 46
    const v1, 0x7f080083

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Landroid/widget/TextView;

    .line 54
    .line 55
    iput-object v0, p0, Lk/W0;->m:Ljava/lang/Object;

    .line 56
    .line 57
    const-class v0, Lk/W0;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p2, v0}, Landroid/view/WindowManager$LayoutParams;->setTitle(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p2, Landroid/view/WindowManager$LayoutParams;->packageName:Ljava/lang/String;

    .line 71
    .line 72
    const/16 p1, 0x3ea

    .line 73
    .line 74
    iput p1, p2, Landroid/view/WindowManager$LayoutParams;->type:I

    .line 75
    .line 76
    const/4 p1, -0x2

    .line 77
    iput p1, p2, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 78
    .line 79
    iput p1, p2, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 80
    .line 81
    const/4 p1, -0x3

    .line 82
    iput p1, p2, Landroid/view/WindowManager$LayoutParams;->format:I

    .line 83
    .line 84
    const p1, 0x7f0e0004

    .line 85
    .line 86
    .line 87
    iput p1, p2, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    .line 88
    .line 89
    const/16 p1, 0x18

    .line 90
    .line 91
    iput p1, p2, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 92
    .line 93
    return-void

    .line 94
    :pswitch_0
    const-string p2, "context"

    .line 95
    .line 96
    invoke-static {p1, p2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-object p1, p0, Lk/W0;->k:Landroid/content/Context;

    .line 103
    .line 104
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 105
    .line 106
    const/4 p2, 0x0

    .line 107
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 108
    .line 109
    .line 110
    iput-object p1, p0, Lk/W0;->l:Ljava/lang/Object;

    .line 111
    .line 112
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 113
    .line 114
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 115
    .line 116
    .line 117
    iput-object p1, p0, Lk/W0;->m:Ljava/lang/Object;

    .line 118
    .line 119
    new-instance p1, Landroid/os/Handler;

    .line 120
    .line 121
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 126
    .line 127
    .line 128
    iput-object p1, p0, Lk/W0;->p:Ljava/lang/Object;

    .line 129
    .line 130
    return-void

    .line 131
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public static f(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "\r\n|\r|\n"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "compile(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "input"

    .line 13
    .line 14
    invoke-static {p0, v1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "%0D%0A"

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v0, "replaceAll(...)"

    .line 28
    .line 29
    invoke-static {p0, v0}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "\""

    .line 33
    .line 34
    const-string v1, "%22"

    .line 35
    .line 36
    invoke-static {p0, v0, v1}, LT3/o;->d0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static final h(Ljava/lang/String;)[B
    .locals 1

    .line 1
    sget-object v0, LT3/a;->a:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getBytes(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public static final i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p1}, Lk/W0;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, "--"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string p0, "\r\nContent-Disposition: form-data; name=\""

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p0, "\"\r\n\r\n"

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static final j(Ljava/lang/String;Lk/W0;Ljava/lang/String;LL2/e;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p2}, Lk/W0;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p3, LL2/e;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p2}, Lk/W0;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    iget-object p3, p3, LL2/e;->c:Ljava/lang/String;

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v1, "--"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p0, "\r\nContent-Disposition: form-data; name=\""

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p0, "\"; filename=\""

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p0, "\"\r\nContent-Type: "

    .line 40
    .line 41
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p0, "\r\n\r\n"

    .line 48
    .line 49
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static final k(Ljava/io/BufferedOutputStream;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lk/W0;->h(Ljava/lang/String;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lh3/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lk/W0;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public b(Lh3/s;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lk/W0;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public c()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lk/W0;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/net/Network;

    .line 4
    .line 5
    const-string v1, "CellularSocketHelper"

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "\u8702\u7a9d\u7f51\u7edc\u4e0d\u53ef\u7528\uff0c\u65e0\u6cd5\u7ed1\u5b9a\u8fdb\u7a0b"

    .line 10
    .line 11
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v2, p0, Lk/W0;->k:Landroid/content/Context;

    .line 17
    .line 18
    const-string v3, "connectivity"

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v3, "null cannot be cast to non-null type android.net.ConnectivityManager"

    .line 25
    .line 26
    invoke-static {v2, v3}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    check-cast v2, Landroid/net/ConnectivityManager;

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Landroid/net/ConnectivityManager;->bindProcessToNetwork(Landroid/net/Network;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    new-instance v3, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v4, "\u8fdb\u7a0b\u7ed1\u5b9a\u5230\u8702\u7a9d\u7f51\u7edc: "

    .line 38
    .line 39
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, ", \u7ed3\u679c: "

    .line 46
    .line 47
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    return v2
.end method

.method public d(I)V
    .locals 4

    .line 1
    const-string v0, "CellularSocketHelper"

    .line 2
    .line 3
    const-string v1, "Socket\u5173\u95ed: id="

    .line 4
    .line 5
    iget-object v2, p0, Lk/W0;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v2, v3}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, LL2/f;

    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    :try_start_0
    iget-object v3, v2, LL2/f;->d:La0/h;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/Thread;->interrupt()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception v1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    iget-object v2, v2, LL2/f;->a:Ljava/net/Socket;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/net/Socket;->close()V

    .line 35
    .line 36
    .line 37
    new-instance v2, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :goto_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    const-string v3, "\u5173\u95edSocket\u5f02\u5e38: id="

    .line 56
    .line 57
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {v0, p1, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public e(Z)V
    .locals 4

    .line 1
    const-string v0, "Geolocator position updates stopped"

    .line 2
    .line 3
    const-string v1, "FlutterGeolocator"

    .line 4
    .line 5
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lk/W0;->o:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lcom/baseflow/geolocator/GeolocatorLocationService;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget p1, v0, Lcom/baseflow/geolocator/GeolocatorLocationService;->n:I

    .line 19
    .line 20
    if-ne p1, v3, :cond_2

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget p1, v0, Lcom/baseflow/geolocator/GeolocatorLocationService;->m:I

    .line 24
    .line 25
    if-nez p1, :cond_2

    .line 26
    .line 27
    :goto_0
    iget p1, v0, Lcom/baseflow/geolocator/GeolocatorLocationService;->n:I

    .line 28
    .line 29
    sub-int/2addr p1, v3

    .line 30
    iput p1, v0, Lcom/baseflow/geolocator/GeolocatorLocationService;->n:I

    .line 31
    .line 32
    const-string p1, "Stopping location service."

    .line 33
    .line 34
    invoke-static {v1, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    iget-object p1, v0, Lcom/baseflow/geolocator/GeolocatorLocationService;->q:LL1/h;

    .line 38
    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget-object v0, v0, Lcom/baseflow/geolocator/GeolocatorLocationService;->p:LL1/f;

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v0, v0, LL1/f;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    invoke-interface {p1}, LL1/h;->d()V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object p1, p0, Lk/W0;->o:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, Lcom/baseflow/geolocator/GeolocatorLocationService;

    .line 56
    .line 57
    iget-boolean v0, p1, Lcom/baseflow/geolocator/GeolocatorLocationService;->l:Z

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    const-string v0, "Stop service in foreground."

    .line 62
    .line 63
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v3}, Landroid/app/Service;->stopForeground(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/baseflow/geolocator/GeolocatorLocationService;->b()V

    .line 70
    .line 71
    .line 72
    const/4 v0, 0x0

    .line 73
    iput-boolean v0, p1, Lcom/baseflow/geolocator/GeolocatorLocationService;->l:Z

    .line 74
    .line 75
    iput-object v2, p1, Lcom/baseflow/geolocator/GeolocatorLocationService;->t:LT2/d;

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    const-string p1, "There is still another flutter engine connected, not stopping location service"

    .line 79
    .line 80
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    :cond_3
    :goto_1
    iget-object p1, p0, Lk/W0;->q:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast p1, LL1/h;

    .line 86
    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    iget-object v0, p0, Lk/W0;->p:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, LL1/f;

    .line 92
    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    iget-object v0, v0, LL1/f;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 96
    .line 97
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    invoke-interface {p1}, LL1/h;->d()V

    .line 101
    .line 102
    .line 103
    iput-object v2, p0, Lk/W0;->q:Ljava/lang/Object;

    .line 104
    .line 105
    :cond_4
    return-void
.end method

.method public g(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;IZ)LL2/d;
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p5

    .line 6
    .line 7
    move/from16 v3, p6

    .line 8
    .line 9
    iget-object v4, v1, Lk/W0;->n:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v4, Landroid/net/Network;

    .line 12
    .line 13
    const-string v5, "CellularSocketHelper"

    .line 14
    .line 15
    const/4 v6, -0x1

    .line 16
    const/4 v7, 0x0

    .line 17
    const/4 v8, 0x0

    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    const-string v0, "\u8702\u7a9d\u7f51\u7edc\u4e0d\u53ef\u7528\uff0c\u65e0\u6cd5 multipart \u4e0a\u4f20"

    .line 21
    .line 22
    invoke-static {v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    new-instance v0, LL2/d;

    .line 26
    .line 27
    const-string v2, "\u8702\u7a9d\u7f51\u7edc\u4e0d\u53ef\u7528"

    .line 28
    .line 29
    invoke-direct {v0, v6, v8, v2, v7}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_0
    new-instance v9, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual/range {p2 .. p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v10

    .line 42
    :goto_0
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v11

    .line 46
    if-eqz v11, :cond_d

    .line 47
    .line 48
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v11

    .line 52
    check-cast v11, Ljava/util/Map;

    .line 53
    .line 54
    const-string v12, "path"

    .line 55
    .line 56
    invoke-interface {v11, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v12

    .line 60
    instance-of v13, v12, Ljava/lang/String;

    .line 61
    .line 62
    if-eqz v13, :cond_1

    .line 63
    .line 64
    check-cast v12, Ljava/lang/String;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    move-object v12, v8

    .line 68
    :goto_1
    if-eqz v12, :cond_c

    .line 69
    .line 70
    invoke-static {v12}, LT3/o;->a0(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v13

    .line 74
    if-eqz v13, :cond_2

    .line 75
    .line 76
    goto/16 :goto_a

    .line 77
    .line 78
    :cond_2
    new-instance v15, Ljava/io/File;

    .line 79
    .line 80
    invoke-direct {v15, v12}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v15}, Ljava/io/File;->isFile()Z

    .line 84
    .line 85
    .line 86
    move-result v13

    .line 87
    if-eqz v13, :cond_b

    .line 88
    .line 89
    invoke-virtual {v15}, Ljava/io/File;->canRead()Z

    .line 90
    .line 91
    .line 92
    move-result v13

    .line 93
    if-nez v13, :cond_3

    .line 94
    .line 95
    goto/16 :goto_9

    .line 96
    .line 97
    :cond_3
    const-string v12, "fileName"

    .line 98
    .line 99
    invoke-interface {v11, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v12

    .line 103
    instance-of v13, v12, Ljava/lang/String;

    .line 104
    .line 105
    if-eqz v13, :cond_4

    .line 106
    .line 107
    check-cast v12, Ljava/lang/String;

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_4
    move-object v12, v8

    .line 111
    :goto_2
    if-eqz v12, :cond_6

    .line 112
    .line 113
    invoke-static {v12}, LT3/o;->a0(Ljava/lang/CharSequence;)Z

    .line 114
    .line 115
    .line 116
    move-result v13

    .line 117
    if-nez v13, :cond_5

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_5
    move-object v12, v8

    .line 121
    :goto_3
    if-eqz v12, :cond_6

    .line 122
    .line 123
    :goto_4
    move-object/from16 v16, v12

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_6
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v12

    .line 130
    goto :goto_4

    .line 131
    :goto_5
    const-string v12, "contentType"

    .line 132
    .line 133
    invoke-interface {v11, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v11

    .line 137
    instance-of v12, v11, Ljava/lang/String;

    .line 138
    .line 139
    if-eqz v12, :cond_7

    .line 140
    .line 141
    check-cast v11, Ljava/lang/String;

    .line 142
    .line 143
    goto :goto_6

    .line 144
    :cond_7
    move-object v11, v8

    .line 145
    :goto_6
    if-eqz v11, :cond_a

    .line 146
    .line 147
    invoke-static {v11}, LT3/o;->a0(Ljava/lang/CharSequence;)Z

    .line 148
    .line 149
    .line 150
    move-result v12

    .line 151
    if-nez v12, :cond_8

    .line 152
    .line 153
    const/16 v12, 0xd

    .line 154
    .line 155
    invoke-static {v11, v12}, LT3/o;->S(Ljava/lang/String;C)Z

    .line 156
    .line 157
    .line 158
    move-result v12

    .line 159
    if-nez v12, :cond_8

    .line 160
    .line 161
    const/16 v12, 0xa

    .line 162
    .line 163
    invoke-static {v11, v12}, LT3/o;->S(Ljava/lang/String;C)Z

    .line 164
    .line 165
    .line 166
    move-result v12

    .line 167
    if-eqz v12, :cond_9

    .line 168
    .line 169
    :cond_8
    move-object v11, v8

    .line 170
    :cond_9
    if-eqz v11, :cond_a

    .line 171
    .line 172
    :goto_7
    move-object/from16 v17, v11

    .line 173
    .line 174
    goto :goto_8

    .line 175
    :cond_a
    const-string v11, "application/octet-stream"

    .line 176
    .line 177
    goto :goto_7

    .line 178
    :goto_8
    new-instance v14, LL2/e;

    .line 179
    .line 180
    invoke-static/range {v16 .. v16}, LK3/i;->b(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v15}, Ljava/io/File;->length()J

    .line 184
    .line 185
    .line 186
    move-result-wide v18

    .line 187
    invoke-direct/range {v14 .. v19}, LL2/e;-><init>(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;J)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v9, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    goto/16 :goto_0

    .line 194
    .line 195
    :cond_b
    :goto_9
    new-instance v0, LL2/d;

    .line 196
    .line 197
    const-string v2, "multipart \u6587\u4ef6\u4e0d\u53ef\u8bfb: "

    .line 198
    .line 199
    invoke-virtual {v2, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-direct {v0, v6, v8, v2, v7}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V

    .line 204
    .line 205
    .line 206
    return-object v0

    .line 207
    :cond_c
    :goto_a
    new-instance v0, LL2/d;

    .line 208
    .line 209
    const-string v2, "multipart \u6587\u4ef6\u8def\u5f84\u4e3a\u7a7a"

    .line 210
    .line 211
    invoke-direct {v0, v6, v8, v2, v7}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V

    .line 212
    .line 213
    .line 214
    return-object v0

    .line 215
    :cond_d
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 216
    .line 217
    .line 218
    move-result v10

    .line 219
    if-eqz v10, :cond_e

    .line 220
    .line 221
    invoke-interface/range {p4 .. p4}, Ljava/util/Map;->isEmpty()Z

    .line 222
    .line 223
    .line 224
    move-result v10

    .line 225
    if-eqz v10, :cond_e

    .line 226
    .line 227
    new-instance v0, LL2/d;

    .line 228
    .line 229
    const-string v2, "multipart \u8bf7\u6c42\u5185\u5bb9\u4e3a\u7a7a"

    .line 230
    .line 231
    invoke-direct {v0, v6, v8, v2, v7}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V

    .line 232
    .line 233
    .line 234
    return-object v0

    .line 235
    :cond_e
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 236
    .line 237
    .line 238
    move-result-object v10

    .line 239
    invoke-virtual {v10}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v10

    .line 243
    const-string v11, "toString(...)"

    .line 244
    .line 245
    invoke-static {v10, v11}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    const-string v11, "-"

    .line 249
    .line 250
    const-string v12, ""

    .line 251
    .line 252
    invoke-static {v10, v11, v12}, LT3/o;->d0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v10

    .line 256
    const-string v11, "----MCGCellularBoundary"

    .line 257
    .line 258
    invoke-virtual {v11, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v10

    .line 262
    invoke-interface/range {p4 .. p4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 263
    .line 264
    .line 265
    move-result-object v11

    .line 266
    invoke-interface {v11}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 267
    .line 268
    .line 269
    move-result-object v11

    .line 270
    const-wide/16 v14, 0x0

    .line 271
    .line 272
    :goto_b
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 273
    .line 274
    .line 275
    move-result v16

    .line 276
    const-wide/16 v17, 0x0

    .line 277
    .line 278
    const/4 v12, 0x2

    .line 279
    if-eqz v16, :cond_f

    .line 280
    .line 281
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v13

    .line 285
    check-cast v13, Ljava/util/Map$Entry;

    .line 286
    .line 287
    invoke-interface {v13}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v16

    .line 291
    move-object/from16 v8, v16

    .line 292
    .line 293
    check-cast v8, Ljava/lang/String;

    .line 294
    .line 295
    invoke-interface {v13}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v13

    .line 299
    check-cast v13, Ljava/lang/String;

    .line 300
    .line 301
    invoke-static {v10, v8}, Lk/W0;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v8

    .line 305
    invoke-static {v8}, Lk/W0;->h(Ljava/lang/String;)[B

    .line 306
    .line 307
    .line 308
    move-result-object v8

    .line 309
    array-length v8, v8

    .line 310
    int-to-long v6, v8

    .line 311
    add-long/2addr v14, v6

    .line 312
    invoke-static {v13}, Lk/W0;->h(Ljava/lang/String;)[B

    .line 313
    .line 314
    .line 315
    move-result-object v6

    .line 316
    array-length v6, v6

    .line 317
    int-to-long v6, v6

    .line 318
    add-long/2addr v14, v6

    .line 319
    int-to-long v6, v12

    .line 320
    add-long/2addr v14, v6

    .line 321
    const/4 v6, -0x1

    .line 322
    const/4 v7, 0x0

    .line 323
    const/4 v8, 0x0

    .line 324
    goto :goto_b

    .line 325
    :cond_f
    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 326
    .line 327
    .line 328
    move-result-object v6

    .line 329
    :goto_c
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 330
    .line 331
    .line 332
    move-result v7

    .line 333
    if-eqz v7, :cond_10

    .line 334
    .line 335
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v7

    .line 339
    check-cast v7, LL2/e;

    .line 340
    .line 341
    invoke-static {v10, v1, v0, v7}, Lk/W0;->j(Ljava/lang/String;Lk/W0;Ljava/lang/String;LL2/e;)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v8

    .line 345
    invoke-static {v8}, Lk/W0;->h(Ljava/lang/String;)[B

    .line 346
    .line 347
    .line 348
    move-result-object v8

    .line 349
    array-length v8, v8

    .line 350
    int-to-long v12, v8

    .line 351
    add-long/2addr v14, v12

    .line 352
    iget-wide v7, v7, LL2/e;->d:J

    .line 353
    .line 354
    add-long/2addr v14, v7

    .line 355
    const/4 v7, 0x2

    .line 356
    int-to-long v11, v7

    .line 357
    add-long/2addr v14, v11

    .line 358
    move v12, v7

    .line 359
    goto :goto_c

    .line 360
    :cond_10
    const-string v6, "--"

    .line 361
    .line 362
    const-string v7, "--\r\n"

    .line 363
    .line 364
    invoke-static {v6, v10, v7}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    invoke-static {v6}, Lk/W0;->h(Ljava/lang/String;)[B

    .line 369
    .line 370
    .line 371
    move-result-object v7

    .line 372
    array-length v7, v7

    .line 373
    int-to-long v7, v7

    .line 374
    add-long/2addr v14, v7

    .line 375
    :try_start_0
    new-instance v7, Ljava/net/URL;

    .line 376
    .line 377
    invoke-direct {v7, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v4, v7}, Landroid/net/Network;->openConnection(Ljava/net/URL;)Ljava/net/URLConnection;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    const-string v7, "null cannot be cast to non-null type java.net.HttpURLConnection"

    .line 385
    .line 386
    invoke-static {v4, v7}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    check-cast v4, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_e

    .line 390
    .line 391
    :try_start_1
    const-string v7, "POST"

    .line 392
    .line 393
    invoke-virtual {v4, v7}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    move/from16 v7, p7

    .line 397
    .line 398
    invoke-virtual {v4, v7}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v4, v3}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v4, v3}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 405
    .line 406
    .line 407
    const/4 v3, 0x1

    .line 408
    invoke-virtual {v4, v3}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v4, v3}, Ljava/net/URLConnection;->setDoInput(Z)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v4, v14, v15}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(J)V

    .line 415
    .line 416
    .line 417
    invoke-interface/range {p3 .. p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 418
    .line 419
    .line 420
    move-result-object v7

    .line 421
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 422
    .line 423
    .line 424
    move-result-object v7

    .line 425
    :goto_d
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 426
    .line 427
    .line 428
    move-result v8
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_d

    .line 429
    if-eqz v8, :cond_11

    .line 430
    .line 431
    :try_start_2
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v8

    .line 435
    check-cast v8, Ljava/util/Map$Entry;

    .line 436
    .line 437
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v11

    .line 441
    check-cast v11, Ljava/lang/String;

    .line 442
    .line 443
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v8

    .line 447
    check-cast v8, Ljava/lang/String;

    .line 448
    .line 449
    invoke-virtual {v4, v11, v8}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 450
    .line 451
    .line 452
    goto :goto_d

    .line 453
    :catchall_0
    move-exception v0

    .line 454
    move-object v8, v4

    .line 455
    goto/16 :goto_1a

    .line 456
    .line 457
    :catch_0
    move-exception v0

    .line 458
    goto/16 :goto_19

    .line 459
    .line 460
    :cond_11
    :try_start_3
    const-string v7, "Content-Type"

    .line 461
    .line 462
    new-instance v8, Ljava/lang/StringBuilder;

    .line 463
    .line 464
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 465
    .line 466
    .line 467
    const-string v11, "multipart/form-data; boundary="

    .line 468
    .line 469
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v8

    .line 479
    invoke-virtual {v4, v7, v8}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    new-instance v7, Ljava/io/BufferedOutputStream;

    .line 483
    .line 484
    invoke-virtual {v4}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 485
    .line 486
    .line 487
    move-result-object v8

    .line 488
    invoke-direct {v7, v8}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_d

    .line 489
    .line 490
    .line 491
    :try_start_4
    invoke-interface/range {p4 .. p4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 492
    .line 493
    .line 494
    move-result-object v8

    .line 495
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 496
    .line 497
    .line 498
    move-result-object v8

    .line 499
    :goto_e
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 500
    .line 501
    .line 502
    move-result v11
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    .line 503
    const-string v12, "\r\n"

    .line 504
    .line 505
    if-eqz v11, :cond_12

    .line 506
    .line 507
    :try_start_5
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v11

    .line 511
    check-cast v11, Ljava/util/Map$Entry;

    .line 512
    .line 513
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v13

    .line 517
    check-cast v13, Ljava/lang/String;

    .line 518
    .line 519
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v11

    .line 523
    check-cast v11, Ljava/lang/String;

    .line 524
    .line 525
    invoke-static {v10, v13}, Lk/W0;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v13

    .line 529
    invoke-static {v7, v13}, Lk/W0;->k(Ljava/io/BufferedOutputStream;Ljava/lang/String;)V

    .line 530
    .line 531
    .line 532
    invoke-static {v7, v11}, Lk/W0;->k(Ljava/io/BufferedOutputStream;Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    invoke-static {v7, v12}, Lk/W0;->k(Ljava/io/BufferedOutputStream;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 536
    .line 537
    .line 538
    goto :goto_e

    .line 539
    :catchall_1
    move-exception v0

    .line 540
    move-object v1, v0

    .line 541
    move-object/from16 v20, v4

    .line 542
    .line 543
    goto/16 :goto_18

    .line 544
    .line 545
    :cond_12
    const/high16 v8, 0x10000

    .line 546
    .line 547
    :try_start_6
    new-array v11, v8, [B

    .line 548
    .line 549
    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 550
    .line 551
    .line 552
    move-result-object v13

    .line 553
    :goto_f
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 554
    .line 555
    .line 556
    move-result v14

    .line 557
    if-eqz v14, :cond_15

    .line 558
    .line 559
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 560
    .line 561
    .line 562
    move-result-object v14

    .line 563
    check-cast v14, LL2/e;

    .line 564
    .line 565
    invoke-static {v10, v1, v0, v14}, Lk/W0;->j(Ljava/lang/String;Lk/W0;Ljava/lang/String;LL2/e;)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v15

    .line 569
    invoke-static {v7, v15}, Lk/W0;->k(Ljava/io/BufferedOutputStream;Ljava/lang/String;)V

    .line 570
    .line 571
    .line 572
    new-instance v15, Ljava/io/FileInputStream;

    .line 573
    .line 574
    iget-object v3, v14, LL2/e;->a:Ljava/io/File;

    .line 575
    .line 576
    invoke-direct {v15, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 577
    .line 578
    .line 579
    move-object v3, v9

    .line 580
    :try_start_7
    iget-wide v8, v14, LL2/e;->d:J
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 581
    .line 582
    :goto_10
    cmp-long v20, v8, v17

    .line 583
    .line 584
    if-lez v20, :cond_14

    .line 585
    .line 586
    move-object/from16 p3, v3

    .line 587
    .line 588
    move-object/from16 v20, v4

    .line 589
    .line 590
    const/high16 v0, 0x10000

    .line 591
    .line 592
    int-to-long v3, v0

    .line 593
    :try_start_8
    invoke-static {v3, v4, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 594
    .line 595
    .line 596
    move-result-wide v3

    .line 597
    long-to-int v3, v3

    .line 598
    const/4 v4, 0x0

    .line 599
    invoke-virtual {v15, v11, v4, v3}, Ljava/io/FileInputStream;->read([BII)I

    .line 600
    .line 601
    .line 602
    move-result v3

    .line 603
    const/4 v1, -0x1

    .line 604
    if-eq v3, v1, :cond_13

    .line 605
    .line 606
    invoke-virtual {v7, v11, v4, v3}, Ljava/io/BufferedOutputStream;->write([BII)V

    .line 607
    .line 608
    .line 609
    int-to-long v3, v3

    .line 610
    sub-long/2addr v8, v3

    .line 611
    move-object/from16 v1, p0

    .line 612
    .line 613
    move-object/from16 v3, p3

    .line 614
    .line 615
    move-object/from16 v0, p5

    .line 616
    .line 617
    move-object/from16 v4, v20

    .line 618
    .line 619
    goto :goto_10

    .line 620
    :catchall_2
    move-exception v0

    .line 621
    :goto_11
    move-object v1, v0

    .line 622
    goto :goto_13

    .line 623
    :cond_13
    new-instance v0, Ljava/io/IOException;

    .line 624
    .line 625
    iget-object v1, v14, LL2/e;->b:Ljava/lang/String;

    .line 626
    .line 627
    new-instance v3, Ljava/lang/StringBuilder;

    .line 628
    .line 629
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 630
    .line 631
    .line 632
    const-string v4, "multipart \u6587\u4ef6\u4e0a\u4f20\u8fc7\u7a0b\u4e2d\u53d8\u5c0f: "

    .line 633
    .line 634
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 635
    .line 636
    .line 637
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 638
    .line 639
    .line 640
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v1

    .line 644
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 648
    :cond_14
    move-object/from16 p3, v3

    .line 649
    .line 650
    move-object/from16 v20, v4

    .line 651
    .line 652
    const/high16 v0, 0x10000

    .line 653
    .line 654
    :try_start_9
    invoke-virtual {v15}, Ljava/io/FileInputStream;->close()V

    .line 655
    .line 656
    .line 657
    invoke-static {v7, v12}, Lk/W0;->k(Ljava/io/BufferedOutputStream;Ljava/lang/String;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 658
    .line 659
    .line 660
    move-object/from16 v1, p0

    .line 661
    .line 662
    move-object/from16 v9, p3

    .line 663
    .line 664
    move v8, v0

    .line 665
    move-object/from16 v4, v20

    .line 666
    .line 667
    const/4 v3, 0x1

    .line 668
    move-object/from16 v0, p5

    .line 669
    .line 670
    goto :goto_f

    .line 671
    :catchall_3
    move-exception v0

    .line 672
    :goto_12
    move-object v1, v0

    .line 673
    goto/16 :goto_18

    .line 674
    .line 675
    :catchall_4
    move-exception v0

    .line 676
    move-object/from16 v20, v4

    .line 677
    .line 678
    goto :goto_11

    .line 679
    :goto_13
    :try_start_a
    throw v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 680
    :catchall_5
    move-exception v0

    .line 681
    :try_start_b
    invoke-static {v15, v1}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 682
    .line 683
    .line 684
    throw v0

    .line 685
    :catchall_6
    move-exception v0

    .line 686
    move-object/from16 v20, v4

    .line 687
    .line 688
    goto :goto_12

    .line 689
    :cond_15
    move-object/from16 v20, v4

    .line 690
    .line 691
    move-object/from16 p3, v9

    .line 692
    .line 693
    invoke-static {v7, v6}, Lk/W0;->k(Ljava/io/BufferedOutputStream;Ljava/lang/String;)V

    .line 694
    .line 695
    .line 696
    invoke-virtual {v7}, Ljava/io/BufferedOutputStream;->flush()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 697
    .line 698
    .line 699
    :try_start_c
    invoke-interface {v7}, Ljava/io/Closeable;->close()V

    .line 700
    .line 701
    .line 702
    invoke-virtual/range {v20 .. v20}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 703
    .line 704
    .line 705
    move-result v0

    .line 706
    const/16 v1, 0x2000

    .line 707
    .line 708
    const/16 v3, 0x12c

    .line 709
    .line 710
    const/16 v4, 0xc8

    .line 711
    .line 712
    if-gt v4, v0, :cond_16

    .line 713
    .line 714
    if-ge v0, v3, :cond_16

    .line 715
    .line 716
    invoke-virtual/range {v20 .. v20}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 717
    .line 718
    .line 719
    move-result-object v6

    .line 720
    const-string v7, "getInputStream(...)"

    .line 721
    .line 722
    invoke-static {v6, v7}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 723
    .line 724
    .line 725
    sget-object v7, LT3/a;->a:Ljava/nio/charset/Charset;

    .line 726
    .line 727
    new-instance v8, Ljava/io/InputStreamReader;

    .line 728
    .line 729
    invoke-direct {v8, v6, v7}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 730
    .line 731
    .line 732
    new-instance v6, Ljava/io/BufferedReader;

    .line 733
    .line 734
    invoke-direct {v6, v8, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 735
    .line 736
    .line 737
    :try_start_d
    invoke-static {v6}, La/a;->W(Ljava/io/BufferedReader;)Ljava/lang/String;

    .line 738
    .line 739
    .line 740
    move-result-object v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    .line 741
    :try_start_e
    invoke-interface {v6}, Ljava/io/Closeable;->close()V
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_1
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 742
    .line 743
    .line 744
    goto :goto_15

    .line 745
    :catchall_7
    move-exception v0

    .line 746
    :goto_14
    move-object/from16 v8, v20

    .line 747
    .line 748
    goto/16 :goto_1a

    .line 749
    .line 750
    :catch_1
    move-exception v0

    .line 751
    move-object/from16 v4, v20

    .line 752
    .line 753
    goto/16 :goto_19

    .line 754
    .line 755
    :catchall_8
    move-exception v0

    .line 756
    move-object v1, v0

    .line 757
    :try_start_f
    throw v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_9

    .line 758
    :catchall_9
    move-exception v0

    .line 759
    :try_start_10
    invoke-static {v6, v1}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 760
    .line 761
    .line 762
    throw v0

    .line 763
    :cond_16
    invoke-virtual/range {v20 .. v20}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 764
    .line 765
    .line 766
    move-result-object v6

    .line 767
    if-eqz v6, :cond_17

    .line 768
    .line 769
    sget-object v7, LT3/a;->a:Ljava/nio/charset/Charset;

    .line 770
    .line 771
    new-instance v8, Ljava/io/InputStreamReader;

    .line 772
    .line 773
    invoke-direct {v8, v6, v7}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 774
    .line 775
    .line 776
    new-instance v6, Ljava/io/BufferedReader;

    .line 777
    .line 778
    invoke-direct {v6, v8, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_1
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 779
    .line 780
    .line 781
    :try_start_11
    invoke-static {v6}, La/a;->W(Ljava/io/BufferedReader;)Ljava/lang/String;

    .line 782
    .line 783
    .line 784
    move-result-object v1
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_a

    .line 785
    :try_start_12
    invoke-interface {v6}, Ljava/io/Closeable;->close()V
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_1
    .catchall {:try_start_12 .. :try_end_12} :catchall_7

    .line 786
    .line 787
    .line 788
    goto :goto_15

    .line 789
    :catchall_a
    move-exception v0

    .line 790
    move-object v1, v0

    .line 791
    :try_start_13
    throw v1
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_b

    .line 792
    :catchall_b
    move-exception v0

    .line 793
    :try_start_14
    invoke-static {v6, v1}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 794
    .line 795
    .line 796
    throw v0

    .line 797
    :cond_17
    const/4 v1, 0x0

    .line 798
    :goto_15
    invoke-virtual/range {p3 .. p3}, Ljava/util/ArrayList;->size()I

    .line 799
    .line 800
    .line 801
    move-result v6

    .line 802
    new-instance v7, Ljava/lang/StringBuilder;

    .line 803
    .line 804
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 805
    .line 806
    .line 807
    const-string v8, "\u8702\u7a9d multipart \u4e0a\u4f20\u5b8c\u6210: "

    .line 808
    .line 809
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 810
    .line 811
    .line 812
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 813
    .line 814
    .line 815
    const-string v8, ", code="

    .line 816
    .line 817
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 818
    .line 819
    .line 820
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 821
    .line 822
    .line 823
    const-string v8, ", files="

    .line 824
    .line 825
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 826
    .line 827
    .line 828
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 829
    .line 830
    .line 831
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 832
    .line 833
    .line 834
    move-result-object v6

    .line 835
    invoke-static {v5, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 836
    .line 837
    .line 838
    new-instance v6, LL2/d;

    .line 839
    .line 840
    if-gt v4, v0, :cond_18

    .line 841
    .line 842
    if-ge v0, v3, :cond_18

    .line 843
    .line 844
    const/4 v3, 0x1

    .line 845
    :goto_16
    const/4 v4, 0x0

    .line 846
    goto :goto_17

    .line 847
    :cond_18
    const/4 v3, 0x0

    .line 848
    goto :goto_16

    .line 849
    :goto_17
    invoke-direct {v6, v0, v1, v4, v3}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_1
    .catchall {:try_start_14 .. :try_end_14} :catchall_7

    .line 850
    .line 851
    .line 852
    invoke-virtual/range {v20 .. v20}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 853
    .line 854
    .line 855
    return-object v6

    .line 856
    :goto_18
    :try_start_15
    throw v1
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_c

    .line 857
    :catchall_c
    move-exception v0

    .line 858
    :try_start_16
    invoke-static {v7, v1}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 859
    .line 860
    .line 861
    throw v0
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_1
    .catchall {:try_start_16 .. :try_end_16} :catchall_7

    .line 862
    :catchall_d
    move-exception v0

    .line 863
    move-object/from16 v20, v4

    .line 864
    .line 865
    goto :goto_14

    .line 866
    :catch_2
    move-exception v0

    .line 867
    move-object/from16 v20, v4

    .line 868
    .line 869
    goto :goto_19

    .line 870
    :catchall_e
    move-exception v0

    .line 871
    const/4 v8, 0x0

    .line 872
    goto :goto_1a

    .line 873
    :catch_3
    move-exception v0

    .line 874
    const/4 v4, 0x0

    .line 875
    :goto_19
    :try_start_17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 876
    .line 877
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 878
    .line 879
    .line 880
    const-string v3, "\u8702\u7a9d multipart \u4e0a\u4f20\u5931\u8d25: "

    .line 881
    .line 882
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 883
    .line 884
    .line 885
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 886
    .line 887
    .line 888
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v1

    .line 892
    invoke-static {v5, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 893
    .line 894
    .line 895
    new-instance v1, LL2/d;

    .line 896
    .line 897
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 898
    .line 899
    .line 900
    move-result-object v0

    .line 901
    const/4 v2, -0x1

    .line 902
    const/4 v3, 0x0

    .line 903
    const/4 v5, 0x0

    .line 904
    invoke-direct {v1, v2, v5, v0, v3}, LL2/d;-><init>(ILjava/lang/String;Ljava/lang/String;Z)V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_0

    .line 905
    .line 906
    .line 907
    if-eqz v4, :cond_19

    .line 908
    .line 909
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 910
    .line 911
    .line 912
    :cond_19
    return-object v1

    .line 913
    :goto_1a
    if-eqz v8, :cond_1a

    .line 914
    .line 915
    invoke-virtual {v8}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 916
    .line 917
    .line 918
    :cond_1a
    throw v0
.end method

.method public l()V
    .locals 3

    .line 1
    iget-object v0, p0, Lk/W0;->o:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LI1/h;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    :try_start_0
    iget-object v1, p0, Lk/W0;->k:Landroid/content/Context;

    .line 8
    .line 9
    const-string v2, "connectivity"

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "null cannot be cast to non-null type android.net.ConnectivityManager"

    .line 16
    .line 17
    invoke-static {v1, v2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v1, Landroid/net/ConnectivityManager;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception v0

    .line 27
    const-string v1, "CellularSocketHelper"

    .line 28
    .line 29
    const-string v2, "\u91ca\u653e\u8702\u7a9d\u7f51\u7edc\u56de\u8c03\u5f02\u5e38"

    .line 30
    .line 31
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 32
    .line 33
    .line 34
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, Lk/W0;->o:Ljava/lang/Object;

    .line 36
    .line 37
    iput-object v0, p0, Lk/W0;->n:Ljava/lang/Object;

    .line 38
    .line 39
    return-void
.end method

.method public m(Lh3/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lk/W0;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public declared-synchronized n(J)Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lk/W0;->n:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v0, Landroid/net/Network;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return v1

    .line 11
    :cond_0
    :try_start_1
    iget-object v0, p0, Lk/W0;->k:Landroid/content/Context;

    .line 12
    .line 13
    const-string v2, "connectivity"

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v2, "null cannot be cast to non-null type android.net.ConnectivityManager"

    .line 20
    .line 21
    invoke-static {v0, v2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 25
    .line 26
    new-instance v2, Ljava/util/concurrent/CountDownLatch;

    .line 27
    .line 28
    invoke-direct {v2, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Landroid/net/NetworkRequest$Builder;

    .line 32
    .line 33
    invoke-direct {v1}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 34
    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-virtual {v1, v3}, Landroid/net/NetworkRequest$Builder;->addTransportType(I)Landroid/net/NetworkRequest$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const/16 v3, 0xc

    .line 42
    .line 43
    invoke-virtual {v1, v3}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v3, LI1/h;

    .line 52
    .line 53
    invoke-direct {v3, p0, v2}, LI1/h;-><init>(Lk/W0;Ljava/util/concurrent/CountDownLatch;)V

    .line 54
    .line 55
    .line 56
    iput-object v3, p0, Lk/W0;->o:Ljava/lang/Object;

    .line 57
    .line 58
    invoke-virtual {v0, v1, v3}, Landroid/net/ConnectivityManager;->requestNetwork(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 59
    .line 60
    .line 61
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 62
    .line 63
    invoke-virtual {v2, p1, p2, v1}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-nez p1, :cond_1

    .line 68
    .line 69
    const-string p2, "CellularSocketHelper"

    .line 70
    .line 71
    const-string v1, "\u8bf7\u6c42\u8702\u7a9d\u7f51\u7edc\u8d85\u65f6"

    .line 72
    .line 73
    invoke-static {p2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v3}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 77
    .line 78
    .line 79
    const/4 p2, 0x0

    .line 80
    iput-object p2, p0, Lk/W0;->o:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :catchall_0
    move-exception p1

    .line 84
    goto :goto_1

    .line 85
    :cond_1
    :goto_0
    monitor-exit p0

    .line 86
    return p1

    .line 87
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 88
    throw p1
.end method

.method public o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lk/W0;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LC1/i;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "FlutterGeolocator"

    .line 8
    .line 9
    const-string v1, "Tried to stop listening when no MethodChannel had been initialized."

    .line 10
    .line 11
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p0, v0}, Lk/W0;->e(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lk/W0;->m:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, LC1/i;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-virtual {v0, v1}, LC1/i;->b0(Lh3/h;)V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lk/W0;->m:Ljava/lang/Object;

    .line 28
    .line 29
    return-void
.end method

.method public onCancel()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lk/W0;->e(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public onMethodCall(Lh3/m;Lh3/o;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lk/W0;->o:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Ljava/util/HashMap;

    .line 8
    .line 9
    iget-object v3, v1, Lk/W0;->m:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v6, v3

    .line 12
    check-cast v6, LL1/f;

    .line 13
    .line 14
    iget-object v3, v1, Lk/W0;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, LM1/a;

    .line 17
    .line 18
    iget-object v4, v0, Lh3/m;->a:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v5, v0, Lh3/m;->b:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    const/4 v8, 0x7

    .line 30
    const/4 v9, 0x2

    .line 31
    const/4 v10, 0x3

    .line 32
    const/4 v11, 0x0

    .line 33
    const/4 v12, 0x1

    .line 34
    const/4 v15, -0x1

    .line 35
    sparse-switch v7, :sswitch_data_0

    .line 36
    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :sswitch_0
    const-string v7, "cancelGetCurrentPosition"

    .line 41
    .line 42
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-nez v4, :cond_0

    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :cond_0
    const/16 v15, 0x8

    .line 51
    .line 52
    goto/16 :goto_0

    .line 53
    .line 54
    :sswitch_1
    const-string v7, "getLocationAccuracy"

    .line 55
    .line 56
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-nez v4, :cond_1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    move v15, v8

    .line 64
    goto :goto_0

    .line 65
    :sswitch_2
    const-string v7, "requestPermission"

    .line 66
    .line 67
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-nez v4, :cond_2

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    const/4 v15, 0x6

    .line 75
    goto :goto_0

    .line 76
    :sswitch_3
    const-string v7, "checkPermission"

    .line 77
    .line 78
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    if-nez v4, :cond_3

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    const/4 v15, 0x5

    .line 86
    goto :goto_0

    .line 87
    :sswitch_4
    const-string v7, "isLocationServiceEnabled"

    .line 88
    .line 89
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-nez v4, :cond_4

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_4
    const/4 v15, 0x4

    .line 97
    goto :goto_0

    .line 98
    :sswitch_5
    const-string v7, "openAppSettings"

    .line 99
    .line 100
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    if-nez v4, :cond_5

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_5
    move v15, v10

    .line 108
    goto :goto_0

    .line 109
    :sswitch_6
    const-string v7, "openLocationSettings"

    .line 110
    .line 111
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-nez v4, :cond_6

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_6
    move v15, v9

    .line 119
    goto :goto_0

    .line 120
    :sswitch_7
    const-string v7, "getLastKnownPosition"

    .line 121
    .line 122
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    if-nez v4, :cond_7

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_7
    move v15, v12

    .line 130
    goto :goto_0

    .line 131
    :sswitch_8
    const-string v7, "getCurrentPosition"

    .line 132
    .line 133
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-nez v4, :cond_8

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_8
    move v15, v11

    .line 141
    :goto_0
    const-string v4, "forceLocationManager"

    .line 142
    .line 143
    const/16 v16, 0x5

    .line 144
    .line 145
    const/16 v17, 0x4

    .line 146
    .line 147
    const-string v7, "android.intent.category.DEFAULT"

    .line 148
    .line 149
    const-string v13, "requestId"

    .line 150
    .line 151
    const/4 v14, 0x0

    .line 152
    packed-switch v15, :pswitch_data_0

    .line 153
    .line 154
    .line 155
    move-object/from16 v0, p2

    .line 156
    .line 157
    check-cast v0, LM2/f;

    .line 158
    .line 159
    invoke-virtual {v0}, LM2/f;->a()V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :pswitch_0
    check-cast v5, Ljava/util/Map;

    .line 164
    .line 165
    invoke-interface {v5, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Ljava/lang/String;

    .line 170
    .line 171
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    check-cast v3, LL1/h;

    .line 176
    .line 177
    if-eqz v3, :cond_9

    .line 178
    .line 179
    invoke-interface {v3}, LL1/h;->d()V

    .line 180
    .line 181
    .line 182
    :cond_9
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-object/from16 v0, p2

    .line 186
    .line 187
    check-cast v0, LM2/f;

    .line 188
    .line 189
    invoke-virtual {v0, v14}, LM2/f;->c(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :pswitch_1
    iget-object v0, v1, Lk/W0;->k:Landroid/content/Context;

    .line 194
    .line 195
    iget-object v2, v1, Lk/W0;->n:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v2, LL1/g;

    .line 198
    .line 199
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    const-string v2, "android.permission.ACCESS_FINE_LOCATION"

    .line 203
    .line 204
    invoke-static {v0, v2}, Lk2/a;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-nez v2, :cond_a

    .line 209
    .line 210
    goto :goto_1

    .line 211
    :cond_a
    const-string v2, "android.permission.ACCESS_COARSE_LOCATION"

    .line 212
    .line 213
    invoke-static {v0, v2}, Lk2/a;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-nez v0, :cond_b

    .line 218
    .line 219
    move v9, v12

    .line 220
    goto :goto_1

    .line 221
    :cond_b
    invoke-static/range {v16 .. v16}, LA2/j;->e(I)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-static/range {v16 .. v16}, LA2/j;->d(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    move-object/from16 v3, p2

    .line 230
    .line 231
    check-cast v3, LM2/f;

    .line 232
    .line 233
    invoke-virtual {v3, v0, v2, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    move v9, v11

    .line 237
    :goto_1
    if-eqz v9, :cond_19

    .line 238
    .line 239
    invoke-static {v9}, LM/i;->a(I)I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    move-object/from16 v2, p2

    .line 248
    .line 249
    check-cast v2, LM2/f;

    .line 250
    .line 251
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :pswitch_2
    :try_start_0
    iget-object v0, v1, Lk/W0;->p:Ljava/lang/Object;

    .line 256
    .line 257
    check-cast v0, Landroid/app/Activity;

    .line 258
    .line 259
    new-instance v2, LJ1/f;

    .line 260
    .line 261
    move-object/from16 v4, p2

    .line 262
    .line 263
    check-cast v4, LM2/f;

    .line 264
    .line 265
    invoke-direct {v2, v4, v11}, LJ1/f;-><init>(LM2/f;I)V

    .line 266
    .line 267
    .line 268
    new-instance v4, LJ1/f;

    .line 269
    .line 270
    move-object/from16 v5, p2

    .line 271
    .line 272
    check-cast v5, LM2/f;

    .line 273
    .line 274
    invoke-direct {v4, v5, v12}, LJ1/f;-><init>(LM2/f;I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v3, v0, v2, v4}, LM1/a;->d(Landroid/app/Activity;LJ1/f;LJ1/f;)V
    :try_end_0
    .catch LK1/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 278
    .line 279
    .line 280
    goto/16 :goto_a

    .line 281
    .line 282
    :catch_0
    invoke-static/range {v17 .. v17}, LA2/j;->e(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-static/range {v17 .. v17}, LA2/j;->d(I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    move-object/from16 v3, p2

    .line 291
    .line 292
    check-cast v3, LM2/f;

    .line 293
    .line 294
    invoke-virtual {v3, v0, v2, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    goto/16 :goto_a

    .line 298
    .line 299
    :pswitch_3
    :try_start_1
    iget-object v0, v1, Lk/W0;->k:Landroid/content/Context;

    .line 300
    .line 301
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 302
    .line 303
    .line 304
    invoke-static {v0}, LM1/a;->a(Landroid/content/Context;)I

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    invoke-static {v0}, LM/i;->a(I)I

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    if-eqz v0, :cond_e

    .line 313
    .line 314
    if-eq v0, v12, :cond_d

    .line 315
    .line 316
    if-eq v0, v9, :cond_f

    .line 317
    .line 318
    if-ne v0, v10, :cond_c

    .line 319
    .line 320
    move v9, v10

    .line 321
    goto :goto_2

    .line 322
    :cond_c
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 323
    .line 324
    invoke-direct {v0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 325
    .line 326
    .line 327
    throw v0

    .line 328
    :cond_d
    move v9, v12

    .line 329
    goto :goto_2

    .line 330
    :cond_e
    move v9, v11

    .line 331
    :cond_f
    :goto_2
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    move-object/from16 v2, p2

    .line 336
    .line 337
    check-cast v2, LM2/f;

    .line 338
    .line 339
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch LK1/b; {:try_start_1 .. :try_end_1} :catch_1

    .line 340
    .line 341
    .line 342
    goto/16 :goto_a

    .line 343
    .line 344
    :catch_1
    invoke-static/range {v17 .. v17}, LA2/j;->e(I)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    invoke-static/range {v17 .. v17}, LA2/j;->d(I)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    move-object/from16 v3, p2

    .line 353
    .line 354
    check-cast v3, LM2/f;

    .line 355
    .line 356
    invoke-virtual {v3, v0, v2, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    goto/16 :goto_a

    .line 360
    .line 361
    :pswitch_4
    iget-object v0, v1, Lk/W0;->k:Landroid/content/Context;

    .line 362
    .line 363
    new-instance v2, LC1/l;

    .line 364
    .line 365
    invoke-direct {v2, v8, v11}, LC1/l;-><init>(IZ)V

    .line 366
    .line 367
    .line 368
    move-object/from16 v3, p2

    .line 369
    .line 370
    check-cast v3, LM2/f;

    .line 371
    .line 372
    iput-object v3, v2, LC1/l;->l:Ljava/lang/Object;

    .line 373
    .line 374
    if-nez v0, :cond_10

    .line 375
    .line 376
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 377
    .line 378
    .line 379
    iget-object v3, v2, LC1/l;->l:Ljava/lang/Object;

    .line 380
    .line 381
    check-cast v3, LM2/f;

    .line 382
    .line 383
    invoke-static {v10}, LA2/j;->e(I)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v4

    .line 387
    invoke-static {v10}, LA2/j;->d(I)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v5

    .line 391
    invoke-virtual {v3, v4, v5, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    :cond_10
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    invoke-static {v0, v11, v14}, LL1/f;->b(Landroid/content/Context;ZLL1/j;)LL1/h;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-interface {v0, v2}, LL1/h;->e(LC1/l;)V

    .line 402
    .line 403
    .line 404
    return-void

    .line 405
    :pswitch_5
    iget-object v0, v1, Lk/W0;->k:Landroid/content/Context;

    .line 406
    .line 407
    const-string v2, "package:"

    .line 408
    .line 409
    :try_start_2
    new-instance v3, Landroid/content/Intent;

    .line 410
    .line 411
    invoke-direct {v3}, Landroid/content/Intent;-><init>()V

    .line 412
    .line 413
    .line 414
    const-string v4, "android.settings.APPLICATION_DETAILS_SETTINGS"

    .line 415
    .line 416
    invoke-virtual {v3, v4}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 417
    .line 418
    .line 419
    invoke-virtual {v3, v7}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 420
    .line 421
    .line 422
    new-instance v4, Ljava/lang/StringBuilder;

    .line 423
    .line 424
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v2

    .line 431
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v2

    .line 438
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 439
    .line 440
    .line 441
    move-result-object v2

    .line 442
    invoke-virtual {v3, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 443
    .line 444
    .line 445
    const/high16 v2, 0x10000000

    .line 446
    .line 447
    invoke-virtual {v3, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 448
    .line 449
    .line 450
    const/high16 v2, 0x40000000    # 2.0f

    .line 451
    .line 452
    invoke-virtual {v3, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 453
    .line 454
    .line 455
    const/high16 v2, 0x800000

    .line 456
    .line 457
    invoke-virtual {v3, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 458
    .line 459
    .line 460
    invoke-virtual {v0, v3}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 461
    .line 462
    .line 463
    move v11, v12

    .line 464
    :catch_2
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    move-object/from16 v2, p2

    .line 469
    .line 470
    check-cast v2, LM2/f;

    .line 471
    .line 472
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 473
    .line 474
    .line 475
    goto/16 :goto_a

    .line 476
    .line 477
    :pswitch_6
    iget-object v0, v1, Lk/W0;->k:Landroid/content/Context;

    .line 478
    .line 479
    :try_start_3
    new-instance v2, Landroid/content/Intent;

    .line 480
    .line 481
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 482
    .line 483
    .line 484
    const-string v3, "android.settings.LOCATION_SOURCE_SETTINGS"

    .line 485
    .line 486
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 487
    .line 488
    .line 489
    invoke-virtual {v2, v7}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 490
    .line 491
    .line 492
    const/high16 v3, 0x10000000

    .line 493
    .line 494
    invoke-virtual {v2, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 495
    .line 496
    .line 497
    const/high16 v3, 0x40000000    # 2.0f

    .line 498
    .line 499
    invoke-virtual {v2, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 500
    .line 501
    .line 502
    const/high16 v3, 0x800000

    .line 503
    .line 504
    invoke-virtual {v2, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 505
    .line 506
    .line 507
    invoke-virtual {v0, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 508
    .line 509
    .line 510
    move v11, v12

    .line 511
    :catch_3
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    move-object/from16 v2, p2

    .line 516
    .line 517
    check-cast v2, LM2/f;

    .line 518
    .line 519
    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 520
    .line 521
    .line 522
    goto/16 :goto_a

    .line 523
    .line 524
    :pswitch_7
    :try_start_4
    iget-object v2, v1, Lk/W0;->k:Landroid/content/Context;

    .line 525
    .line 526
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 527
    .line 528
    .line 529
    invoke-static {v2}, LM1/a;->a(Landroid/content/Context;)I

    .line 530
    .line 531
    .line 532
    move-result v2

    .line 533
    if-eq v2, v10, :cond_12

    .line 534
    .line 535
    move/from16 v3, v17

    .line 536
    .line 537
    if-ne v2, v3, :cond_11

    .line 538
    .line 539
    goto :goto_3

    .line 540
    :cond_11
    move v2, v11

    .line 541
    goto :goto_4

    .line 542
    :cond_12
    :goto_3
    move v2, v12

    .line 543
    :goto_4
    if-nez v2, :cond_13

    .line 544
    .line 545
    invoke-static/range {v16 .. v16}, LA2/j;->e(I)Ljava/lang/String;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    invoke-static/range {v16 .. v16}, LA2/j;->d(I)Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v2

    .line 553
    move-object/from16 v3, p2

    .line 554
    .line 555
    check-cast v3, LM2/f;

    .line 556
    .line 557
    invoke-virtual {v3, v0, v2, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_4
    .catch LK1/b; {:try_start_4 .. :try_end_4} :catch_4

    .line 558
    .line 559
    .line 560
    goto/16 :goto_a

    .line 561
    .line 562
    :catch_4
    const/16 v17, 0x4

    .line 563
    .line 564
    goto :goto_5

    .line 565
    :cond_13
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    check-cast v0, Ljava/lang/Boolean;

    .line 570
    .line 571
    iget-object v2, v1, Lk/W0;->k:Landroid/content/Context;

    .line 572
    .line 573
    if-eqz v0, :cond_14

    .line 574
    .line 575
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 576
    .line 577
    .line 578
    move-result v0

    .line 579
    if-eqz v0, :cond_14

    .line 580
    .line 581
    move v11, v12

    .line 582
    :cond_14
    new-instance v0, LJ1/f;

    .line 583
    .line 584
    move-object/from16 v3, p2

    .line 585
    .line 586
    check-cast v3, LM2/f;

    .line 587
    .line 588
    invoke-direct {v0, v3, v9}, LJ1/f;-><init>(LM2/f;I)V

    .line 589
    .line 590
    .line 591
    new-instance v4, LJ1/f;

    .line 592
    .line 593
    invoke-direct {v4, v3, v10}, LJ1/f;-><init>(LM2/f;I)V

    .line 594
    .line 595
    .line 596
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 597
    .line 598
    .line 599
    invoke-static {v2, v11, v14}, LL1/f;->b(Landroid/content/Context;ZLL1/j;)LL1/h;

    .line 600
    .line 601
    .line 602
    move-result-object v2

    .line 603
    invoke-interface {v2, v0, v4}, LL1/h;->c(LJ1/f;LJ1/f;)V

    .line 604
    .line 605
    .line 606
    goto/16 :goto_a

    .line 607
    .line 608
    :goto_5
    invoke-static/range {v17 .. v17}, LA2/j;->e(I)Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v0

    .line 612
    invoke-static/range {v17 .. v17}, LA2/j;->d(I)Ljava/lang/String;

    .line 613
    .line 614
    .line 615
    move-result-object v2

    .line 616
    move-object/from16 v3, p2

    .line 617
    .line 618
    check-cast v3, LM2/f;

    .line 619
    .line 620
    invoke-virtual {v3, v0, v2, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 621
    .line 622
    .line 623
    goto/16 :goto_a

    .line 624
    .line 625
    :pswitch_8
    :try_start_5
    iget-object v0, v1, Lk/W0;->k:Landroid/content/Context;

    .line 626
    .line 627
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 628
    .line 629
    .line 630
    invoke-static {v0}, LM1/a;->a(Landroid/content/Context;)I

    .line 631
    .line 632
    .line 633
    move-result v0

    .line 634
    if-eq v0, v10, :cond_16

    .line 635
    .line 636
    const/4 v3, 0x4

    .line 637
    if-ne v0, v3, :cond_15

    .line 638
    .line 639
    goto :goto_6

    .line 640
    :cond_15
    move v0, v11

    .line 641
    goto :goto_7

    .line 642
    :cond_16
    :goto_6
    move v0, v12

    .line 643
    :goto_7
    if-nez v0, :cond_17

    .line 644
    .line 645
    invoke-static/range {v16 .. v16}, LA2/j;->e(I)Ljava/lang/String;

    .line 646
    .line 647
    .line 648
    move-result-object v0

    .line 649
    invoke-static/range {v16 .. v16}, LA2/j;->d(I)Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v2

    .line 653
    move-object/from16 v3, p2

    .line 654
    .line 655
    check-cast v3, LM2/f;

    .line 656
    .line 657
    invoke-virtual {v3, v0, v2, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_5
    .catch LK1/b; {:try_start_5 .. :try_end_5} :catch_5

    .line 658
    .line 659
    .line 660
    goto :goto_a

    .line 661
    :catch_5
    const/16 v17, 0x4

    .line 662
    .line 663
    goto :goto_9

    .line 664
    :cond_17
    check-cast v5, Ljava/util/Map;

    .line 665
    .line 666
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v0

    .line 670
    if-eqz v0, :cond_18

    .line 671
    .line 672
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 673
    .line 674
    .line 675
    move-result-object v0

    .line 676
    check-cast v0, Ljava/lang/Boolean;

    .line 677
    .line 678
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 679
    .line 680
    .line 681
    move-result v0

    .line 682
    goto :goto_8

    .line 683
    :cond_18
    move v0, v11

    .line 684
    :goto_8
    invoke-static {v5}, LL1/j;->a(Ljava/util/Map;)LL1/j;

    .line 685
    .line 686
    .line 687
    move-result-object v3

    .line 688
    invoke-interface {v5, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 689
    .line 690
    .line 691
    move-result-object v4

    .line 692
    check-cast v4, Ljava/lang/String;

    .line 693
    .line 694
    new-array v5, v12, [Z

    .line 695
    .line 696
    aput-boolean v11, v5, v11

    .line 697
    .line 698
    iget-object v7, v1, Lk/W0;->k:Landroid/content/Context;

    .line 699
    .line 700
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 701
    .line 702
    .line 703
    invoke-static {v7, v0, v3}, LL1/f;->b(Landroid/content/Context;ZLL1/j;)LL1/h;

    .line 704
    .line 705
    .line 706
    move-result-object v3

    .line 707
    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 708
    .line 709
    .line 710
    iget-object v0, v1, Lk/W0;->p:Ljava/lang/Object;

    .line 711
    .line 712
    move-object v7, v0

    .line 713
    check-cast v7, Landroid/app/Activity;

    .line 714
    .line 715
    new-instance v0, LJ1/e;

    .line 716
    .line 717
    move-object v2, v5

    .line 718
    move-object/from16 v5, p2

    .line 719
    .line 720
    check-cast v5, LM2/f;

    .line 721
    .line 722
    invoke-direct/range {v0 .. v5}, LJ1/e;-><init>(Lk/W0;[ZLL1/h;Ljava/lang/String;LM2/f;)V

    .line 723
    .line 724
    .line 725
    move-object v8, v0

    .line 726
    new-instance v0, LJ1/e;

    .line 727
    .line 728
    move-object/from16 v1, p0

    .line 729
    .line 730
    invoke-direct/range {v0 .. v5}, LJ1/e;-><init>(Lk/W0;[ZLL1/h;Ljava/lang/String;LM2/f;)V

    .line 731
    .line 732
    .line 733
    iget-object v1, v6, LL1/f;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 734
    .line 735
    invoke-virtual {v1, v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 736
    .line 737
    .line 738
    invoke-interface {v3, v7, v8, v0}, LL1/h;->f(Landroid/app/Activity;LL1/o;LK1/a;)V

    .line 739
    .line 740
    .line 741
    goto :goto_a

    .line 742
    :goto_9
    invoke-static/range {v17 .. v17}, LA2/j;->e(I)Ljava/lang/String;

    .line 743
    .line 744
    .line 745
    move-result-object v0

    .line 746
    invoke-static/range {v17 .. v17}, LA2/j;->d(I)Ljava/lang/String;

    .line 747
    .line 748
    .line 749
    move-result-object v1

    .line 750
    move-object/from16 v2, p2

    .line 751
    .line 752
    check-cast v2, LM2/f;

    .line 753
    .line 754
    invoke-virtual {v2, v0, v1, v14}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 755
    .line 756
    .line 757
    :cond_19
    :goto_a
    return-void

    .line 758
    nop

    .line 759
    :sswitch_data_0
    .sparse-switch
        -0x68b9fc74 -> :sswitch_8
        -0x44f2ea20 -> :sswitch_7
        -0x30f92e9e -> :sswitch_6
        0x14b278ba -> :sswitch_5
        0x1538bfab -> :sswitch_4
        0x28e6dcf7 -> :sswitch_3
        0x2c7fedbe -> :sswitch_2
        0x34469f44 -> :sswitch_1
        0x69c703a6 -> :sswitch_0
    .end sparse-switch

    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    :pswitch_data_0
    .packed-switch 0x0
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

.method public s(Ljava/lang/Object;Lh3/g;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-object v2, v0, Lk/W0;->p:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, LL1/f;

    .line 8
    .line 9
    const/4 v3, 0x4

    .line 10
    const/4 v4, 0x0

    .line 11
    :try_start_0
    iget-object v5, v0, Lk/W0;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v5, LM1/a;

    .line 14
    .line 15
    iget-object v6, v0, Lk/W0;->k:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {v6}, LM1/a;->a(Landroid/content/Context;)I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    const/4 v6, 0x3

    .line 25
    const/4 v7, 0x1

    .line 26
    const/4 v8, 0x0

    .line 27
    if-eq v5, v6, :cond_1

    .line 28
    .line 29
    if-ne v5, v3, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v5, v8

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    move v5, v7

    .line 35
    :goto_1
    if-nez v5, :cond_2

    .line 36
    .line 37
    const/4 v2, 0x5

    .line 38
    invoke-static {v2}, LA2/j;->e(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-static {v2}, LA2/j;->d(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v1, v5, v2, v4}, Lh3/g;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch LK1/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    iget-object v3, v0, Lk/W0;->o:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v3, Lcom/baseflow/geolocator/GeolocatorLocationService;

    .line 53
    .line 54
    const-string v5, "FlutterGeolocator"

    .line 55
    .line 56
    if-nez v3, :cond_3

    .line 57
    .line 58
    const-string v1, "Location background service has not started correctly"

    .line 59
    .line 60
    invoke-static {v5, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    move-object/from16 v3, p1

    .line 65
    .line 66
    check-cast v3, Ljava/util/Map;

    .line 67
    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    const-string v6, "forceLocationManager"

    .line 71
    .line 72
    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    if-eqz v9, :cond_4

    .line 77
    .line 78
    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    check-cast v6, Ljava/lang/Boolean;

    .line 83
    .line 84
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    :cond_4
    invoke-static {v3}, LL1/j;->a(Ljava/util/Map;)LL1/j;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    if-eqz v3, :cond_8

    .line 93
    .line 94
    const-string v9, "foregroundNotificationConfig"

    .line 95
    .line 96
    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    check-cast v3, Ljava/util/Map;

    .line 101
    .line 102
    if-nez v3, :cond_5

    .line 103
    .line 104
    goto/16 :goto_3

    .line 105
    .line 106
    :cond_5
    const-string v9, "notificationIcon"

    .line 107
    .line 108
    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v9

    .line 112
    check-cast v9, Ljava/util/Map;

    .line 113
    .line 114
    if-nez v9, :cond_6

    .line 115
    .line 116
    move-object/from16 v17, v4

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_6
    const-string v10, "name"

    .line 120
    .line 121
    invoke-interface {v9, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v10

    .line 125
    check-cast v10, Ljava/lang/String;

    .line 126
    .line 127
    const-string v11, "defType"

    .line 128
    .line 129
    invoke-interface {v9, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    check-cast v9, Ljava/lang/String;

    .line 134
    .line 135
    new-instance v11, LL1/a;

    .line 136
    .line 137
    const/4 v12, 0x0

    .line 138
    invoke-direct {v11, v10, v12, v9}, LL1/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 139
    .line 140
    .line 141
    move-object/from16 v17, v11

    .line 142
    .line 143
    :goto_2
    const-string v9, "notificationTitle"

    .line 144
    .line 145
    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    move-object v14, v9

    .line 150
    check-cast v14, Ljava/lang/String;

    .line 151
    .line 152
    const-string v9, "notificationChannelName"

    .line 153
    .line 154
    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v9

    .line 158
    move-object/from16 v16, v9

    .line 159
    .line 160
    check-cast v16, Ljava/lang/String;

    .line 161
    .line 162
    const-string v9, "notificationText"

    .line 163
    .line 164
    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v9

    .line 168
    move-object v15, v9

    .line 169
    check-cast v15, Ljava/lang/String;

    .line 170
    .line 171
    const-string v9, "enableWifiLock"

    .line 172
    .line 173
    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    check-cast v9, Ljava/lang/Boolean;

    .line 178
    .line 179
    const-string v10, "enableWakeLock"

    .line 180
    .line 181
    invoke-interface {v3, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    check-cast v10, Ljava/lang/Boolean;

    .line 186
    .line 187
    const-string v11, "setOngoing"

    .line 188
    .line 189
    invoke-interface {v3, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v11

    .line 193
    check-cast v11, Ljava/lang/Boolean;

    .line 194
    .line 195
    const-string v12, "color"

    .line 196
    .line 197
    invoke-interface {v3, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    if-eqz v3, :cond_7

    .line 202
    .line 203
    check-cast v3, Ljava/lang/Number;

    .line 204
    .line 205
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    :cond_7
    move-object/from16 v21, v4

    .line 214
    .line 215
    new-instance v13, LL1/b;

    .line 216
    .line 217
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 218
    .line 219
    .line 220
    move-result v18

    .line 221
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 222
    .line 223
    .line 224
    move-result v19

    .line 225
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 226
    .line 227
    .line 228
    move-result v20

    .line 229
    invoke-direct/range {v13 .. v21}, LL1/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL1/a;ZZZLjava/lang/Integer;)V

    .line 230
    .line 231
    .line 232
    move-object v4, v13

    .line 233
    :cond_8
    :goto_3
    if-eqz v4, :cond_d

    .line 234
    .line 235
    const-string v2, "Geolocator position updates started using Android foreground service"

    .line 236
    .line 237
    invoke-static {v5, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 238
    .line 239
    .line 240
    iget-object v2, v0, Lk/W0;->o:Ljava/lang/Object;

    .line 241
    .line 242
    check-cast v2, Lcom/baseflow/geolocator/GeolocatorLocationService;

    .line 243
    .line 244
    iget v3, v2, Lcom/baseflow/geolocator/GeolocatorLocationService;->n:I

    .line 245
    .line 246
    add-int/2addr v3, v7

    .line 247
    iput v3, v2, Lcom/baseflow/geolocator/GeolocatorLocationService;->n:I

    .line 248
    .line 249
    iget-object v3, v2, Lcom/baseflow/geolocator/GeolocatorLocationService;->p:LL1/f;

    .line 250
    .line 251
    if-eqz v3, :cond_9

    .line 252
    .line 253
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 258
    .line 259
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 260
    .line 261
    .line 262
    move-result-object v8

    .line 263
    invoke-virtual {v9, v8}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v8

    .line 267
    invoke-static {v3, v8, v6}, LL1/f;->b(Landroid/content/Context;ZLL1/j;)LL1/h;

    .line 268
    .line 269
    .line 270
    move-result-object v3

    .line 271
    iput-object v3, v2, Lcom/baseflow/geolocator/GeolocatorLocationService;->q:LL1/h;

    .line 272
    .line 273
    iget-object v6, v2, Lcom/baseflow/geolocator/GeolocatorLocationService;->p:LL1/f;

    .line 274
    .line 275
    iget-object v2, v2, Lcom/baseflow/geolocator/GeolocatorLocationService;->o:Landroid/app/Activity;

    .line 276
    .line 277
    new-instance v8, LJ1/a;

    .line 278
    .line 279
    const/4 v9, 0x0

    .line 280
    invoke-direct {v8, v1, v9}, LJ1/a;-><init>(Lh3/g;I)V

    .line 281
    .line 282
    .line 283
    new-instance v9, LJ1/a;

    .line 284
    .line 285
    const/4 v10, 0x1

    .line 286
    invoke-direct {v9, v1, v10}, LJ1/a;-><init>(Lh3/g;I)V

    .line 287
    .line 288
    .line 289
    iget-object v1, v6, LL1/f;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 290
    .line 291
    invoke-virtual {v1, v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    invoke-interface {v3, v2, v8, v9}, LL1/h;->f(Landroid/app/Activity;LL1/o;LK1/a;)V

    .line 295
    .line 296
    .line 297
    :cond_9
    iget-object v1, v0, Lk/W0;->o:Ljava/lang/Object;

    .line 298
    .line 299
    check-cast v1, Lcom/baseflow/geolocator/GeolocatorLocationService;

    .line 300
    .line 301
    iget-object v2, v1, Lcom/baseflow/geolocator/GeolocatorLocationService;->t:LT2/d;

    .line 302
    .line 303
    if-eqz v2, :cond_a

    .line 304
    .line 305
    const-string v2, "Service already in foreground mode."

    .line 306
    .line 307
    invoke-static {v5, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 308
    .line 309
    .line 310
    iget-object v2, v1, Lcom/baseflow/geolocator/GeolocatorLocationService;->t:LT2/d;

    .line 311
    .line 312
    if-eqz v2, :cond_c

    .line 313
    .line 314
    iget-boolean v3, v1, Lcom/baseflow/geolocator/GeolocatorLocationService;->l:Z

    .line 315
    .line 316
    invoke-virtual {v2, v4, v3}, LT2/d;->y(LL1/b;Z)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v1, v4}, Lcom/baseflow/geolocator/GeolocatorLocationService;->a(LL1/b;)V

    .line 320
    .line 321
    .line 322
    goto :goto_4

    .line 323
    :cond_a
    const-string v2, "Start service in foreground mode."

    .line 324
    .line 325
    invoke-static {v5, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 326
    .line 327
    .line 328
    new-instance v2, LT2/d;

    .line 329
    .line 330
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    invoke-direct {v2, v3, v4}, LT2/d;-><init>(Landroid/content/Context;LL1/b;)V

    .line 335
    .line 336
    .line 337
    iput-object v2, v1, Lcom/baseflow/geolocator/GeolocatorLocationService;->t:LT2/d;

    .line 338
    .line 339
    iget-object v2, v4, LL1/b;->c:Ljava/lang/String;

    .line 340
    .line 341
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 342
    .line 343
    const/16 v6, 0x1a

    .line 344
    .line 345
    if-lt v5, v6, :cond_b

    .line 346
    .line 347
    new-instance v8, Ls/j;

    .line 348
    .line 349
    invoke-direct {v8, v3}, Ls/j;-><init>(Landroid/content/Context;)V

    .line 350
    .line 351
    .line 352
    invoke-static {}, LA2/a;->k()V

    .line 353
    .line 354
    .line 355
    invoke-static {v2}, LA2/a;->c(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 356
    .line 357
    .line 358
    move-result-object v2

    .line 359
    invoke-static {v2}, LA2/a;->l(Landroid/app/NotificationChannel;)V

    .line 360
    .line 361
    .line 362
    if-lt v5, v6, :cond_b

    .line 363
    .line 364
    iget-object v3, v8, Ls/j;->a:Landroid/app/NotificationManager;

    .line 365
    .line 366
    invoke-static {v3, v2}, LE/j;->b(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    .line 367
    .line 368
    .line 369
    :cond_b
    iget-object v2, v1, Lcom/baseflow/geolocator/GeolocatorLocationService;->t:LT2/d;

    .line 370
    .line 371
    iget-object v2, v2, LT2/d;->l:Ljava/lang/Object;

    .line 372
    .line 373
    check-cast v2, Ls/c;

    .line 374
    .line 375
    invoke-virtual {v2}, Ls/c;->a()Landroid/app/Notification;

    .line 376
    .line 377
    .line 378
    move-result-object v2

    .line 379
    const v3, 0x12697

    .line 380
    .line 381
    .line 382
    invoke-virtual {v1, v3, v2}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    .line 383
    .line 384
    .line 385
    iput-boolean v7, v1, Lcom/baseflow/geolocator/GeolocatorLocationService;->l:Z

    .line 386
    .line 387
    :cond_c
    :goto_4
    invoke-virtual {v1, v4}, Lcom/baseflow/geolocator/GeolocatorLocationService;->a(LL1/b;)V

    .line 388
    .line 389
    .line 390
    return-void

    .line 391
    :cond_d
    const-string v3, "Geolocator position updates started"

    .line 392
    .line 393
    invoke-static {v5, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 394
    .line 395
    .line 396
    iget-object v3, v0, Lk/W0;->k:Landroid/content/Context;

    .line 397
    .line 398
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 399
    .line 400
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 401
    .line 402
    .line 403
    move-result-object v5

    .line 404
    invoke-virtual {v4, v5}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v4

    .line 408
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 409
    .line 410
    .line 411
    invoke-static {v3, v4, v6}, LL1/f;->b(Landroid/content/Context;ZLL1/j;)LL1/h;

    .line 412
    .line 413
    .line 414
    move-result-object v3

    .line 415
    iput-object v3, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 416
    .line 417
    iget-object v4, v0, Lk/W0;->n:Ljava/lang/Object;

    .line 418
    .line 419
    check-cast v4, Landroid/app/Activity;

    .line 420
    .line 421
    new-instance v5, LJ1/a;

    .line 422
    .line 423
    const/4 v6, 0x2

    .line 424
    invoke-direct {v5, v1, v6}, LJ1/a;-><init>(Lh3/g;I)V

    .line 425
    .line 426
    .line 427
    new-instance v6, LJ1/a;

    .line 428
    .line 429
    const/4 v7, 0x3

    .line 430
    invoke-direct {v6, v1, v7}, LJ1/a;-><init>(Lh3/g;I)V

    .line 431
    .line 432
    .line 433
    iget-object v1, v2, LL1/f;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 434
    .line 435
    invoke-virtual {v1, v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    invoke-interface {v3, v4, v5, v6}, LL1/h;->f(Landroid/app/Activity;LL1/o;LK1/a;)V

    .line 439
    .line 440
    .line 441
    return-void

    .line 442
    :catch_0
    invoke-static {v3}, LA2/j;->e(I)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v2

    .line 446
    invoke-static {v3}, LA2/j;->d(I)Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v3

    .line 450
    invoke-virtual {v1, v2, v3, v4}, Lh3/g;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    return-void
.end method
