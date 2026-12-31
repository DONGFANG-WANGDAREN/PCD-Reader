.class public final Lo2/a;
.super Lc2/f;
.source "SourceFile"


# static fields
.field public static final i:LT2/d;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LL1/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LT2/d;

    .line 7
    .line 8
    new-instance v2, Lg2/b;

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    invoke-direct {v2, v3}, Lg2/b;-><init>(I)V

    .line 12
    .line 13
    .line 14
    const-string v3, "LocationServices.API"

    .line 15
    .line 16
    invoke-direct {v1, v3, v2, v0}, LT2/d;-><init>(Ljava/lang/String;La/a;LL1/g;)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lo2/a;->i:LT2/d;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public d(LL1/d;)Lt2/i;
    .locals 3

    .line 1
    const-class v0, LL1/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Listener must not be null"

    .line 8
    .line 9
    invoke-static {p1, v1}, Le2/s;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    new-instance v1, Ld2/g;

    .line 19
    .line 20
    invoke-direct {v1, p1, v0}, Ld2/g;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/16 p1, 0x972

    .line 24
    .line 25
    invoke-virtual {p0, v1, p1}, Lc2/f;->b(Ld2/g;I)Lt2/i;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    new-instance v0, Lt2/i;

    .line 33
    .line 34
    invoke-direct {v0}, Lt2/i;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v1, Lt2/f;

    .line 38
    .line 39
    invoke-direct {v1, v0}, Lt2/f;-><init>(Lt2/i;)V

    .line 40
    .line 41
    .line 42
    iget-object v2, p1, Lt2/i;->b:Lh0/f;

    .line 43
    .line 44
    invoke-virtual {v2, v1}, Lh0/f;->f(Lt2/h;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Lt2/i;->f()V

    .line 48
    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 52
    .line 53
    const-string v0, "Listener type must not be empty"

    .line 54
    .line 55
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1
.end method
