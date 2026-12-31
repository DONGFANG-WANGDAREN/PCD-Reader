.class public final Lf4/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;


# instance fields
.field public k:Ld2/j;

.field public l:Landroid/content/Context;

.field public m:Lh3/f;

.field public n:Ld2/j;

.field public final o:Ljava/util/concurrent/ConcurrentHashMap;

.field public p:Lf4/a;


# direct methods
.method public constructor <init>()V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lf4/d;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    new-instance v1, Lf4/a;

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x2

    .line 18
    const/4 v5, 0x1

    .line 19
    invoke-direct/range {v1 .. v7}, Lf4/a;-><init>(ZZIIII)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lf4/d;->p:Lf4/a;

    .line 23
    .line 24
    return-void
.end method

.method public static c(Lg4/m;Z)V
    .locals 2

    .line 1
    iget-object p0, p0, Lg4/m;->b:Ld2/j;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lw3/c;

    .line 8
    .line 9
    const-string v1, "value"

    .line 10
    .line 11
    invoke-direct {v0, v1, p1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    filled-new-array {v0}, [Lw3/c;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lx3/r;->n([Lw3/c;)Ljava/util/HashMap;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, "audio.onPrepared"

    .line 23
    .line 24
    invoke-virtual {p0, v0, p1}, Ld2/j;->k0(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a()Landroid/media/AudioManager;
    .locals 2

    .line 1
    iget-object v0, p0, Lf4/d;->l:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "audio"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "null cannot be cast to non-null type android.media.AudioManager"

    .line 16
    .line 17
    invoke-static {v0, v1}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v0, Landroid/media/AudioManager;

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    const-string v0, "context"

    .line 24
    .line 25
    invoke-static {v0}, LK3/i;->g(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    throw v0
.end method

.method public final b(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "message"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lf4/d;->k:Ld2/j;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v1, Lw3/c;

    .line 11
    .line 12
    const-string v2, "value"

    .line 13
    .line 14
    invoke-direct {v1, v2, p1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    filled-new-array {v1}, [Lw3/c;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Lx3/r;->n([Lw3/c;)Ljava/util/HashMap;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v1, "audio.onLog"

    .line 26
    .line 27
    invoke-virtual {v0, v1, p1}, Ld2/j;->k0(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    const-string p1, "globalEvents"

    .line 32
    .line 33
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    throw p1
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 3

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Ld3/a;->a:Landroid/content/Context;

    .line 7
    .line 8
    const-string v1, "getApplicationContext(...)"

    .line 9
    .line 10
    invoke-static {v0, v1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lf4/d;->l:Landroid/content/Context;

    .line 14
    .line 15
    iget-object p1, p1, Ld3/a;->b:Lh3/f;

    .line 16
    .line 17
    const-string v0, "getBinaryMessenger(...)"

    .line 18
    .line 19
    invoke-static {p1, v0}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lf4/d;->m:Lh3/f;

    .line 23
    .line 24
    new-instance v0, Ld2/j;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Ld2/j;-><init>(Lf4/d;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lf4/d;->n:Ld2/j;

    .line 30
    .line 31
    new-instance v0, Lh3/p;

    .line 32
    .line 33
    const-string v1, "xyz.luan/audioplayers"

    .line 34
    .line 35
    invoke-direct {v0, p1, v1}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lf4/b;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-direct {v1, p0, v2}, Lf4/b;-><init>(Lf4/d;I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lh3/p;->b(Lh3/n;)V

    .line 45
    .line 46
    .line 47
    new-instance v0, Lh3/p;

    .line 48
    .line 49
    const-string v1, "xyz.luan/audioplayers.global"

    .line 50
    .line 51
    invoke-direct {v0, p1, v1}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v1, Lf4/b;

    .line 55
    .line 56
    const/4 v2, 0x1

    .line 57
    invoke-direct {v1, p0, v2}, Lf4/b;-><init>(Lf4/d;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lh3/p;->b(Lh3/n;)V

    .line 61
    .line 62
    .line 63
    new-instance v0, Ld2/j;

    .line 64
    .line 65
    new-instance v1, LC1/i;

    .line 66
    .line 67
    const-string v2, "xyz.luan/audioplayers.global/events"

    .line 68
    .line 69
    invoke-direct {v1, p1, v2}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-direct {v0, v1}, Ld2/j;-><init>(LC1/i;)V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, Lf4/d;->k:Ld2/j;

    .line 76
    .line 77
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 4

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lf4/d;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "<get-values>(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x0

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lg4/m;

    .line 33
    .line 34
    invoke-virtual {v1}, Lg4/m;->e()V

    .line 35
    .line 36
    .line 37
    iget-object v1, v1, Lg4/m;->b:Ld2/j;

    .line 38
    .line 39
    iget-object v3, v1, Ld2/j;->m:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v3, Lh3/g;

    .line 42
    .line 43
    if-eqz v3, :cond_0

    .line 44
    .line 45
    invoke-virtual {v3}, Lh3/g;->a()V

    .line 46
    .line 47
    .line 48
    iput-object v2, v1, Ld2/j;->m:Ljava/lang/Object;

    .line 49
    .line 50
    :cond_0
    iget-object v1, v1, Ld2/j;->l:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, LC1/i;

    .line 53
    .line 54
    invoke-virtual {v1, v2}, LC1/i;->b0(Lh3/h;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lf4/d;->n:Ld2/j;

    .line 62
    .line 63
    if-eqz p1, :cond_5

    .line 64
    .line 65
    iget-object p1, p1, Ld2/j;->m:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p1, Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_2

    .line 82
    .line 83
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Ljava/util/Map$Entry;

    .line 88
    .line 89
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, Lg4/l;

    .line 94
    .line 95
    iget-object v3, v1, Lg4/l;->a:Landroid/media/SoundPool;

    .line 96
    .line 97
    invoke-virtual {v3}, Landroid/media/SoundPool;->release()V

    .line 98
    .line 99
    .line 100
    iget-object v3, v1, Lg4/l;->b:Ljava/util/Map;

    .line 101
    .line 102
    invoke-interface {v3}, Ljava/util/Map;->clear()V

    .line 103
    .line 104
    .line 105
    iget-object v1, v1, Lg4/l;->c:Ljava/util/Map;

    .line 106
    .line 107
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_2
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, Lf4/d;->k:Ld2/j;

    .line 115
    .line 116
    if-eqz p1, :cond_4

    .line 117
    .line 118
    iget-object v0, p1, Ld2/j;->m:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, Lh3/g;

    .line 121
    .line 122
    if-eqz v0, :cond_3

    .line 123
    .line 124
    invoke-virtual {v0}, Lh3/g;->a()V

    .line 125
    .line 126
    .line 127
    iput-object v2, p1, Ld2/j;->m:Ljava/lang/Object;

    .line 128
    .line 129
    :cond_3
    iget-object p1, p1, Ld2/j;->l:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast p1, LC1/i;

    .line 132
    .line 133
    invoke-virtual {p1, v2}, LC1/i;->b0(Lh3/h;)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_4
    const-string p1, "globalEvents"

    .line 138
    .line 139
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v2

    .line 143
    :cond_5
    const-string p1, "soundPoolManager"

    .line 144
    .line 145
    invoke-static {p1}, LK3/i;->g(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw v2
.end method
