.class public final LB2/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:LC1/i;

.field public final c:LC1/i;

.field public d:LC1/i;

.field public final e:LT2/d;

.field public final f:Lh3/p;

.field public g:LJ2/c;

.field public final h:LT2/d;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lh3/f;)V
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "recorderId"

    .line 7
    .line 8
    invoke-static {p2, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "messenger"

    .line 12
    .line 13
    invoke-static {p3, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LB2/g;->a:Landroid/content/Context;

    .line 20
    .line 21
    new-instance v0, LC1/i;

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    invoke-direct {v0, v1}, LC1/i;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LB2/g;->c:LC1/i;

    .line 28
    .line 29
    new-instance v1, LT2/d;

    .line 30
    .line 31
    const/4 v2, 0x6

    .line 32
    invoke-direct {v1, v2}, LT2/d;-><init>(I)V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, LB2/g;->e:LT2/d;

    .line 36
    .line 37
    new-instance v2, LT2/d;

    .line 38
    .line 39
    const/4 v3, 0x3

    .line 40
    invoke-direct {v2, p1, v3}, LT2/d;-><init>(Landroid/content/Context;I)V

    .line 41
    .line 42
    .line 43
    iput-object v2, p0, LB2/g;->h:LT2/d;

    .line 44
    .line 45
    new-instance p1, LC1/i;

    .line 46
    .line 47
    const-string v2, "com.llfbandit.record/events/"

    .line 48
    .line 49
    invoke-virtual {v2, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-direct {p1, p3, v2}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, LB2/g;->b:LC1/i;

    .line 57
    .line 58
    invoke-virtual {p1, v0}, LC1/i;->b0(Lh3/h;)V

    .line 59
    .line 60
    .line 61
    new-instance p1, LC1/i;

    .line 62
    .line 63
    const-string v0, "com.llfbandit.record/eventsRecord/"

    .line 64
    .line 65
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-direct {p1, p3, v0}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, LB2/g;->d:LC1/i;

    .line 73
    .line 74
    invoke-virtual {p1, v1}, LC1/i;->b0(Lh3/h;)V

    .line 75
    .line 76
    .line 77
    new-instance p1, Lh3/p;

    .line 78
    .line 79
    const-string v0, "com.llfbandit.record/configChanged/"

    .line 80
    .line 81
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-direct {p1, p3, p2}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iput-object p1, p0, LB2/g;->f:Lh3/p;

    .line 89
    .line 90
    return-void
.end method


# virtual methods
.method public final a(LI2/c;)V
    .locals 5

    .line 1
    iget-object v0, p1, LI2/c;->p:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    iget v1, p1, LI2/c;->c:I

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lw3/c;

    .line 10
    .line 11
    const-string v3, "sampleRate"

    .line 12
    .line 13
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget v1, p1, LI2/c;->d:I

    .line 17
    .line 18
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v3, Lw3/c;

    .line 23
    .line 24
    const-string v4, "numChannels"

    .line 25
    .line 26
    invoke-direct {v3, v4, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget p1, p1, LI2/c;->b:I

    .line 30
    .line 31
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v1, Lw3/c;

    .line 36
    .line 37
    const-string v4, "bitRate"

    .line 38
    .line 39
    invoke-direct {v1, v4, p1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    filled-new-array {v2, v3, v1}, [Lw3/c;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 51
    .line 52
    invoke-direct {v1, v0}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, p1}, Ljava/util/AbstractMap;->putAll(Ljava/util/Map;)V

    .line 56
    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    iget-object v0, p0, LB2/g;->f:Lh3/p;

    .line 60
    .line 61
    const-string v2, "onConfigChanged"

    .line 62
    .line 63
    invoke-virtual {v0, v2, v1, p1}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final b(LI2/c;LM2/f;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p1}, LI2/c;->a()LI2/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LB2/g;->g:LJ2/c;

    .line 6
    .line 7
    invoke-static {v1}, LK3/i;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v1, p1}, LJ2/c;->d(LI2/c;)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p2, v1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget v1, p1, LI2/c;->c:I

    .line 18
    .line 19
    iget v2, v0, LI2/c;->c:I

    .line 20
    .line 21
    if-ne v1, v2, :cond_1

    .line 22
    .line 23
    iget v1, p1, LI2/c;->d:I

    .line 24
    .line 25
    iget v2, v0, LI2/c;->d:I

    .line 26
    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    iget v1, p1, LI2/c;->b:I

    .line 30
    .line 31
    iget v0, v0, LI2/c;->b:I

    .line 32
    .line 33
    if-eq v1, v0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-void

    .line 37
    :cond_1
    :goto_0
    invoke-virtual {p0, p1}, LB2/g;->a(LI2/c;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catch_0
    move-exception p1

    .line 42
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const-string v1, "record"

    .line 51
    .line 52
    invoke-virtual {p2, v1, v0, p1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final c(LI2/c;LM2/f;)V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, LB2/g;->g:LJ2/c;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    iget-object v1, p0, LB2/g;->h:LT2/d;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    :try_start_1
    new-instance v0, LB2/e;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, p0, p1, p2, v2}, LB2/e;-><init>(LB2/g;LI2/c;LM2/f;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1, v0}, LT2/d;->r(LI2/c;LJ3/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catch_0
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-interface {v0}, LJ2/c;->isRecording()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, LB2/g;->g:LJ2/c;

    .line 26
    .line 27
    invoke-static {v0}, LK3/i;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, LB2/f;

    .line 31
    .line 32
    invoke-direct {v1, p0, p1, p2}, LB2/f;-><init>(LB2/g;LI2/c;LM2/f;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, v1}, LJ2/c;->f(Lkotlin/jvm/functions/Function1;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    new-instance v0, LB2/e;

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    invoke-direct {v0, p0, p1, p2, v2}, LB2/e;-><init>(LB2/g;LI2/c;LM2/f;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, p1, v0}, LT2/d;->r(LI2/c;LJ3/a;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const-string v1, "record"

    .line 58
    .line 59
    invoke-virtual {p2, v1, v0, p1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method
