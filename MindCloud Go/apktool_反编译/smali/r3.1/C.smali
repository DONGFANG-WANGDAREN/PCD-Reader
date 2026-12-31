.class public Lr3/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;
.implements Lr3/c;


# instance fields
.field public final k:Landroid/util/LongSparseArray;

.field public l:LQ2/b;

.field public final m:LY/r;

.field public n:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/LongSparseArray;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/LongSparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lr3/C;->k:Landroid/util/LongSparseArray;

    .line 10
    .line 11
    new-instance v0, LY/r;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lr3/C;->m:LY/r;

    .line 17
    .line 18
    const-wide/16 v0, 0x1

    .line 19
    .line 20
    iput-wide v0, p0, Lr3/C;->n:J

    .line 21
    .line 22
    return-void
.end method

.method public static e(Lr3/f;)LF0/e;
    .locals 5

    .line 1
    iget-object v0, p0, Lr3/f;->a:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "asset:"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    const-string p0, "asset:///"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    new-instance p0, Lr3/l;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {p0, v0, v1}, Lr3/l;-><init>(Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    const-string v0, "assetUrl must start with \'asset:///\'"

    .line 29
    .line 30
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    const-string v1, "rtsp:"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    const-string p0, "rtsp://"

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    new-instance p0, Lr3/l;

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    invoke-direct {p0, v0, v1}, Lr3/l;-><init>(Ljava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    const-string v0, "rtspUrl must start with \'rtsp://\'"

    .line 60
    .line 61
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_3
    iget-object v1, p0, Lr3/f;->b:Lr3/q;

    .line 66
    .line 67
    const/4 v2, 0x1

    .line 68
    if-eqz v1, :cond_7

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_6

    .line 75
    .line 76
    if-eq v1, v2, :cond_5

    .line 77
    .line 78
    const/4 v3, 0x2

    .line 79
    if-eq v1, v3, :cond_4

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    move v2, v3

    .line 83
    goto :goto_0

    .line 84
    :cond_5
    const/4 v2, 0x4

    .line 85
    goto :goto_0

    .line 86
    :cond_6
    const/4 v2, 0x3

    .line 87
    :cond_7
    :goto_0
    iget-object v1, p0, Lr3/f;->c:Ljava/util/Map;

    .line 88
    .line 89
    iget-object p0, p0, Lr3/f;->d:Ljava/lang/String;

    .line 90
    .line 91
    new-instance v3, Lr3/i;

    .line 92
    .line 93
    new-instance v4, Ljava/util/HashMap;

    .line 94
    .line 95
    invoke-direct {v4, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 96
    .line 97
    .line 98
    invoke-direct {v3, v0, v2, v4, p0}, Lr3/i;-><init>(Ljava/lang/String;ILjava/util/HashMap;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-object v3
.end method


# virtual methods
.method public final a(Lr3/f;)J
    .locals 11

    .line 1
    invoke-static {p1}, Lr3/C;->e(Lr3/f;)LF0/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-wide v0, p0, Lr3/C;->n:J

    .line 6
    .line 7
    const-wide/16 v2, 0x1

    .line 8
    .line 9
    add-long/2addr v2, v0

    .line 10
    iput-wide v2, p0, Lr3/C;->n:J

    .line 11
    .line 12
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object v3, p0, Lr3/C;->l:LQ2/b;

    .line 17
    .line 18
    iget-object v4, v3, LQ2/b;->k:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v4, Landroid/content/Context;

    .line 21
    .line 22
    iget-object v3, v3, LQ2/b;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v3, Lh3/f;

    .line 25
    .line 26
    invoke-static {v3, v2}, Lr3/x;->a(Lh3/f;Ljava/lang/String;)Lr3/x;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    new-instance v5, Ls3/d;

    .line 31
    .line 32
    invoke-virtual {p1}, LF0/e;->e()LU/A;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    new-instance v10, Ls3/c;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-direct {v10, v4, p1, v2}, Ls3/c;-><init>(Landroid/content/Context;LF0/e;I)V

    .line 40
    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    iget-object v8, p0, Lr3/C;->m:LY/r;

    .line 44
    .line 45
    invoke-direct/range {v5 .. v10}, Lr3/w;-><init>(Lr3/x;LU/A;LY/r;Lio/flutter/view/TextureRegistry$SurfaceProducer;Ls3/c;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lr3/C;->l:LQ2/b;

    .line 49
    .line 50
    iget-object p1, p1, LQ2/b;->l:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, Lh3/f;

    .line 53
    .line 54
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    sget-object v3, Lr3/A;->a:Lr3/z;

    .line 59
    .line 60
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    invoke-static {p1, v5, v2}, Lr3/z;->b(Lh3/f;Lr3/w;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    new-instance v3, Lc0/b;

    .line 67
    .line 68
    invoke-direct {v3, p1, v2}, Lc0/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iput-object v3, v5, Lr3/w;->d:Lc0/b;

    .line 72
    .line 73
    iget-object p1, p0, Lr3/C;->k:Landroid/util/LongSparseArray;

    .line 74
    .line 75
    invoke-virtual {p1, v0, v1, v5}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    return-wide v0
.end method

.method public final b(Lr3/f;)Lr3/v;
    .locals 11

    .line 1
    invoke-static {p1}, Lr3/C;->e(Lr3/f;)LF0/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-wide v0, p0, Lr3/C;->n:J

    .line 6
    .line 7
    const-wide/16 v2, 0x1

    .line 8
    .line 9
    add-long/2addr v2, v0

    .line 10
    iput-wide v2, p0, Lr3/C;->n:J

    .line 11
    .line 12
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object v3, p0, Lr3/C;->l:LQ2/b;

    .line 17
    .line 18
    iget-object v3, v3, LQ2/b;->o:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v3, Lio/flutter/embedding/engine/renderer/j;

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    invoke-virtual {v3, v4}, Lio/flutter/embedding/engine/renderer/j;->d(I)Lio/flutter/view/TextureRegistry$SurfaceProducer;

    .line 27
    .line 28
    .line 29
    move-result-object v9

    .line 30
    iget-object v3, p0, Lr3/C;->l:LQ2/b;

    .line 31
    .line 32
    iget-object v5, v3, LQ2/b;->k:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v5, Landroid/content/Context;

    .line 35
    .line 36
    iget-object v3, v3, LQ2/b;->l:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v3, Lh3/f;

    .line 39
    .line 40
    invoke-static {v3, v2}, Lr3/x;->a(Lh3/f;Ljava/lang/String;)Lr3/x;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    move-object v2, v5

    .line 45
    new-instance v5, Lt3/b;

    .line 46
    .line 47
    invoke-virtual {p1}, LF0/e;->e()LU/A;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    new-instance v10, Ls3/c;

    .line 52
    .line 53
    const/4 v3, 0x1

    .line 54
    invoke-direct {v10, v2, p1, v3}, Ls3/c;-><init>(Landroid/content/Context;LF0/e;I)V

    .line 55
    .line 56
    .line 57
    iget-object v8, p0, Lr3/C;->m:LY/r;

    .line 58
    .line 59
    invoke-direct/range {v5 .. v10}, Lr3/w;-><init>(Lr3/x;LU/A;LY/r;Lio/flutter/view/TextureRegistry$SurfaceProducer;Ls3/c;)V

    .line 60
    .line 61
    .line 62
    iput-boolean v4, v5, Lt3/b;->g:Z

    .line 63
    .line 64
    invoke-interface {v9, v5}, Lio/flutter/view/TextureRegistry$SurfaceProducer;->setCallback(Lio/flutter/view/z;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v9}, Lio/flutter/view/TextureRegistry$SurfaceProducer;->getSurface()Landroid/view/Surface;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-object v2, v5, Lr3/w;->e:Lb0/o;

    .line 72
    .line 73
    check-cast v2, Lb0/E;

    .line 74
    .line 75
    invoke-virtual {v2, p1}, Lb0/E;->H(Landroid/view/Surface;)V

    .line 76
    .line 77
    .line 78
    if-nez p1, :cond_0

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    const/4 v4, 0x0

    .line 82
    :goto_0
    iput-boolean v4, v5, Lt3/b;->g:Z

    .line 83
    .line 84
    iget-object p1, p0, Lr3/C;->l:LQ2/b;

    .line 85
    .line 86
    iget-object p1, p1, LQ2/b;->l:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast p1, Lh3/f;

    .line 89
    .line 90
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    sget-object v3, Lr3/A;->a:Lr3/z;

    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    invoke-static {p1, v5, v2}, Lr3/z;->b(Lh3/f;Lr3/w;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    new-instance v3, Lc0/b;

    .line 103
    .line 104
    invoke-direct {v3, p1, v2}, Lc0/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    iput-object v3, v5, Lr3/w;->d:Lc0/b;

    .line 108
    .line 109
    iget-object p1, p0, Lr3/C;->k:Landroid/util/LongSparseArray;

    .line 110
    .line 111
    invoke-virtual {p1, v0, v1, v5}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    new-instance p1, Lr3/v;

    .line 115
    .line 116
    invoke-interface {v9}, Lio/flutter/view/TextureRegistry$SurfaceProducer;->id()J

    .line 117
    .line 118
    .line 119
    move-result-wide v2

    .line 120
    invoke-direct {p1, v0, v1, v2, v3}, Lr3/v;-><init>(JJ)V

    .line 121
    .line 122
    .line 123
    return-object p1
.end method

.method public final c(J)V
    .locals 3

    .line 1
    iget-object v0, p0, Lr3/C;->k:Landroid/util/LongSparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lr3/w;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v2, "No player found with playerId <"

    .line 14
    .line 15
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p1, ">"

    .line 22
    .line 23
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0}, Landroid/util/LongSparseArray;->size()I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-nez p2, :cond_0

    .line 35
    .line 36
    const-string p2, " and no active players created by the plugin."

    .line 37
    .line 38
    invoke-static {p1, p2}, Lq/a;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :cond_0
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p2

    .line 48
    :cond_1
    invoke-virtual {v1}, Lr3/w;->b()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p1, p2}, Landroid/util/LongSparseArray;->remove(J)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lr3/C;->l:LQ2/b;

    .line 4
    .line 5
    iget-object p2, p2, LQ2/b;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p2, Lr3/B;

    .line 8
    .line 9
    iget-object p2, p2, Lr3/B;->a:Lb3/c;

    .line 10
    .line 11
    invoke-virtual {p2, p1}, Lb3/c;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object v0, p0, Lr3/C;->l:LQ2/b;

    .line 17
    .line 18
    iget-object v0, v0, LQ2/b;->n:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lr3/B;

    .line 21
    .line 22
    iget-object v0, v0, Lr3/B;->a:Lb3/c;

    .line 23
    .line 24
    new-instance v1, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string v2, "packages"

    .line 27
    .line 28
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v0, p1}, Lb3/c;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 6

    .line 1
    invoke-static {}, LC1/i;->O()LC1/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LQ2/b;

    .line 6
    .line 7
    iget-object v2, p1, Ld3/a;->a:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v3, p1, Ld3/a;->b:Lh3/f;

    .line 10
    .line 11
    iget-object v0, v0, LC1/i;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lb3/c;

    .line 14
    .line 15
    new-instance v4, Lr3/B;

    .line 16
    .line 17
    invoke-direct {v4, v0}, Lr3/B;-><init>(Lb3/c;)V

    .line 18
    .line 19
    .line 20
    new-instance v5, Lr3/B;

    .line 21
    .line 22
    invoke-direct {v5, v0}, Lr3/B;-><init>(Lb3/c;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p1, Ld3/a;->c:Lio/flutter/embedding/engine/renderer/j;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v2, v1, LQ2/b;->k:Ljava/lang/Object;

    .line 31
    .line 32
    iput-object v3, v1, LQ2/b;->l:Ljava/lang/Object;

    .line 33
    .line 34
    iput-object v4, v1, LQ2/b;->m:Ljava/lang/Object;

    .line 35
    .line 36
    iput-object v5, v1, LQ2/b;->n:Ljava/lang/Object;

    .line 37
    .line 38
    iput-object v0, v1, LQ2/b;->o:Ljava/lang/Object;

    .line 39
    .line 40
    iput-object v1, p0, Lr3/C;->l:LQ2/b;

    .line 41
    .line 42
    sget-object v0, Lr3/c;->f:Lr3/b;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    invoke-static {v3, p0}, Lr3/b;->b(Lh3/f;Lr3/C;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p1, Ld3/a;->d:Lio/flutter/plugin/platform/o;

    .line 51
    .line 52
    new-instance v0, LL2/h;

    .line 53
    .line 54
    iget-object v1, p0, Lr3/C;->k:Landroid/util/LongSparseArray;

    .line 55
    .line 56
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    new-instance v2, Lio/sentry/util/b;

    .line 60
    .line 61
    const/4 v3, 0x5

    .line 62
    invoke-direct {v2, v3, v1}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-direct {v0, v2}, LL2/h;-><init>(Lio/sentry/util/b;)V

    .line 66
    .line 67
    .line 68
    const-string v1, "plugins.flutter.dev/video_player_android"

    .line 69
    .line 70
    invoke-virtual {p1, v1, v0}, Lio/flutter/plugin/platform/o;->c(Ljava/lang/String;Lio/flutter/plugin/platform/h;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr3/C;->l:LQ2/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "VideoPlayerPlugin"

    .line 6
    .line 7
    const-string v1, "Detached from the engine before registering to it."

    .line 8
    .line 9
    invoke-static {v0, v1}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lr3/C;->l:LQ2/b;

    .line 13
    .line 14
    iget-object p1, p1, Ld3/a;->b:Lh3/f;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    sget-object v0, Lr3/c;->f:Lr3/b;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-static {p1, v0}, Lr3/b;->b(Lh3/f;Lr3/C;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lr3/C;->l:LQ2/b;

    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    :goto_0
    iget-object v0, p0, Lr3/C;->k:Landroid/util/LongSparseArray;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/util/LongSparseArray;->size()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-ge p1, v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Landroid/util/LongSparseArray;->valueAt(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lr3/w;

    .line 44
    .line 45
    invoke-virtual {v0}, Lr3/w;->b()V

    .line 46
    .line 47
    .line 48
    add-int/lit8 p1, p1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {v0}, Landroid/util/LongSparseArray;->clear()V

    .line 52
    .line 53
    .line 54
    return-void
.end method
