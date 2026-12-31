.class public final LD2/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final i:[Ljava/lang/Integer;


# instance fields
.field public final a:LJ2/a;

.field public final b:LB2/d;

.field public final c:Landroid/media/AudioManager;

.field public final d:Ljava/util/HashMap;

.field public e:I

.field public f:Z

.field public g:LD2/b;

.field public h:Landroid/media/AudioFocusRequest;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const/16 v0, 0x8

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const/4 v0, 0x3

    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const/4 v0, 0x5

    .line 18
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    const/4 v0, 0x2

    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    const/4 v0, 0x1

    .line 28
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    filled-new-array/range {v1 .. v7}, [Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, LD2/c;->i:[Ljava/lang/Integer;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LJ2/a;LB2/d;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, LD2/c;->a:LJ2/a;

    .line 10
    .line 11
    iput-object p3, p0, LD2/c;->b:LB2/d;

    .line 12
    .line 13
    const-string p2, "audio"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string p2, "null cannot be cast to non-null type android.media.AudioManager"

    .line 20
    .line 21
    invoke-static {p1, p2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p1, Landroid/media/AudioManager;

    .line 25
    .line 26
    iput-object p1, p0, LD2/c;->c:Landroid/media/AudioManager;

    .line 27
    .line 28
    new-instance p1, Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LD2/c;->d:Ljava/util/HashMap;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final a(LI2/c;Z)V
    .locals 5

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iget-object v1, p0, LD2/c;->c:Landroid/media/AudioManager;

    .line 8
    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    iget-object p2, p1, LI2/c;->q:LI2/b;

    .line 12
    .line 13
    sget-object v2, LI2/b;->k:LI2/b;

    .line 14
    .line 15
    if-eq p2, v2, :cond_1

    .line 16
    .line 17
    new-instance v2, LD2/b;

    .line 18
    .line 19
    invoke-direct {v2, p0, p2}, LD2/b;-><init>(LD2/c;LI2/b;)V

    .line 20
    .line 21
    .line 22
    iput-object v2, p0, LD2/c;->g:LD2/b;

    .line 23
    .line 24
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 25
    .line 26
    const/16 v3, 0x1a

    .line 27
    .line 28
    if-lt p2, v3, :cond_0

    .line 29
    .line 30
    new-instance p2, Landroid/media/AudioAttributes$Builder;

    .line 31
    .line 32
    invoke-direct {p2}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, v0}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p2, v0}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p2}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-static {}, LA2/a;->d()Landroid/media/AudioFocusRequest$Builder;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-static {v2, p2}, LL2/l;->i(Landroid/media/AudioFocusRequest$Builder;Landroid/media/AudioAttributes;)Landroid/media/AudioFocusRequest$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-static {p2}, LA2/a;->e(Landroid/media/AudioFocusRequest$Builder;)Landroid/media/AudioFocusRequest$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    iget-object v2, p0, LD2/c;->g:LD2/b;

    .line 60
    .line 61
    invoke-static {v2}, LK3/i;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance v3, Landroid/os/Handler;

    .line 65
    .line 66
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-direct {v3, v4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p2, v2, v3}, LA2/a;->f(Landroid/media/AudioFocusRequest$Builder;LD2/b;Landroid/os/Handler;)Landroid/media/AudioFocusRequest$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-static {p2}, LL2/l;->l(Landroid/media/AudioFocusRequest$Builder;)Landroid/media/AudioFocusRequest;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    iput-object p2, p0, LD2/c;->h:Landroid/media/AudioFocusRequest;

    .line 82
    .line 83
    invoke-static {p2}, LK3/i;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v1, p2}, LA2/a;->p(Landroid/media/AudioManager;Landroid/media/AudioFocusRequest;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    const/4 p2, 0x0

    .line 91
    invoke-virtual {v1, v2, p2, v0}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;II)I

    .line 92
    .line 93
    .line 94
    :cond_1
    :goto_0
    iget-boolean p2, p1, LI2/c;->j:Z

    .line 95
    .line 96
    if-eqz p2, :cond_2

    .line 97
    .line 98
    invoke-virtual {p0, v0}, LD2/c;->c(Z)V

    .line 99
    .line 100
    .line 101
    :cond_2
    iget p2, p1, LI2/c;->n:I

    .line 102
    .line 103
    if-eqz p2, :cond_3

    .line 104
    .line 105
    invoke-virtual {v1, p2}, Landroid/media/AudioManager;->setMode(I)V

    .line 106
    .line 107
    .line 108
    :cond_3
    iget-boolean p1, p1, LI2/c;->m:Z

    .line 109
    .line 110
    if-eqz p1, :cond_4

    .line 111
    .line 112
    invoke-virtual {v1, v0}, Landroid/media/AudioManager;->setSpeakerphoneOn(Z)V

    .line 113
    .line 114
    .line 115
    :cond_4
    return-void
.end method

.method public final b(LI2/c;)V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, LD2/c;->c:Landroid/media/AudioManager;

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, LD2/c;->h:Landroid/media/AudioFocusRequest;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-static {v3, v0}, LA2/a;->y(Landroid/media/AudioManager;Landroid/media/AudioFocusRequest;)V

    .line 15
    .line 16
    .line 17
    iput-object v2, p0, LD2/c;->h:Landroid/media/AudioFocusRequest;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, LD2/c;->g:LD2/b;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v3, v0}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I

    .line 25
    .line 26
    .line 27
    :cond_1
    :goto_0
    iput-object v2, p0, LD2/c;->g:LD2/b;

    .line 28
    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    iget-boolean v0, p1, LI2/c;->j:Z

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-virtual {p0, v0}, LD2/c;->c(Z)V

    .line 38
    .line 39
    .line 40
    :cond_3
    iget v0, p1, LI2/c;->n:I

    .line 41
    .line 42
    if-eqz v0, :cond_4

    .line 43
    .line 44
    iget v0, p0, LD2/c;->e:I

    .line 45
    .line 46
    invoke-virtual {v3, v0}, Landroid/media/AudioManager;->setMode(I)V

    .line 47
    .line 48
    .line 49
    :cond_4
    iget-boolean p1, p1, LI2/c;->m:Z

    .line 50
    .line 51
    if-eqz p1, :cond_5

    .line 52
    .line 53
    iget-boolean p1, p0, LD2/c;->f:Z

    .line 54
    .line 55
    invoke-virtual {v3, p1}, Landroid/media/AudioManager;->setSpeakerphoneOn(Z)V

    .line 56
    .line 57
    .line 58
    :cond_5
    :goto_1
    return-void
.end method

.method public final c(Z)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/4 v2, 0x7

    .line 4
    if-ge v1, v2, :cond_2

    .line 5
    .line 6
    sget-object v2, LD2/c;->i:[Ljava/lang/Integer;

    .line 7
    .line 8
    aget-object v2, v2, v1

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/16 v3, -0x64

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iget-object v3, p0, LD2/c;->d:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Ljava/lang/Integer;

    .line 30
    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v3, 0x64

    .line 39
    .line 40
    :goto_1
    iget-object v4, p0, LD2/c;->c:Landroid/media/AudioManager;

    .line 41
    .line 42
    invoke-virtual {v4, v2, v3, v0}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 43
    .line 44
    .line 45
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    return-void
.end method
