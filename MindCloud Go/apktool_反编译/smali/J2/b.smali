.class public final LJ2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ2/c;


# instance fields
.field public final a:LC1/i;

.field public final b:LT2/d;

.field public c:LJ2/f;

.field public d:D

.field public e:LI2/c;

.field public f:Lkotlin/jvm/functions/Function1;

.field public final g:LD2/c;


# direct methods
.method public constructor <init>(LC1/i;LT2/d;Landroid/content/Context;)V
    .locals 3

    .line 1
    const-string v0, "recorderStateStreamHandler"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "recorderRecordStreamHandler"

    .line 7
    .line 8
    invoke-static {p2, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "appContext"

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
    iput-object p1, p0, LJ2/b;->a:LC1/i;

    .line 20
    .line 21
    iput-object p2, p0, LJ2/b;->b:LT2/d;

    .line 22
    .line 23
    const-wide/high16 p1, -0x3f9c000000000000L    # -160.0

    .line 24
    .line 25
    iput-wide p1, p0, LJ2/b;->d:D

    .line 26
    .line 27
    new-instance p1, LD2/c;

    .line 28
    .line 29
    new-instance p2, LJ2/a;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-direct {p2, v0, p0}, LJ2/a;-><init>(ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, LB2/d;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-direct {v0, v1, p0}, LB2/d;-><init>(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p1, p3, p2, v0}, LD2/c;-><init>(Landroid/content/Context;LJ2/a;LB2/d;)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LJ2/b;->g:LD2/c;

    .line 45
    .line 46
    iget-object p2, p1, LD2/c;->d:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-virtual {p2}, Ljava/util/HashMap;->clear()V

    .line 49
    .line 50
    .line 51
    const/4 p3, 0x0

    .line 52
    :goto_0
    iget-object v0, p1, LD2/c;->c:Landroid/media/AudioManager;

    .line 53
    .line 54
    const/4 v1, 0x7

    .line 55
    if-ge p3, v1, :cond_0

    .line 56
    .line 57
    sget-object v1, LD2/c;->i:[Ljava/lang/Integer;

    .line 58
    .line 59
    aget-object v1, v1, p3

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p2, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    add-int/lit8 p3, p3, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    invoke-virtual {v0}, Landroid/media/AudioManager;->getMode()I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    iput p2, p1, LD2/c;->e:I

    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/media/AudioManager;->isSpeakerphoneOn()Z

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    iput-boolean p2, p1, LD2/c;->f:Z

    .line 94
    .line 95
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    const-string v0, "ex"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "b"

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LJ2/b;->a:LC1/i;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v1, v0, LC1/i;->n:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Landroid/os/Handler;

    .line 23
    .line 24
    new-instance v2, LG2/b;

    .line 25
    .line 26
    const/4 v3, 0x5

    .line 27
    invoke-direct {v2, v3, v0, p1}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LJ2/b;->b:LT2/d;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    iget-object v1, v0, LT2/d;->m:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, Landroid/os/Handler;

    .line 41
    .line 42
    new-instance v2, LG2/b;

    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    invoke-direct {v2, v3, v0, p1}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LJ2/b;->f(Lkotlin/jvm/functions/Function1;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final c()Ljava/util/List;
    .locals 5

    .line 1
    iget-object v0, p0, LJ2/b;->c:LJ2/f;

    .line 2
    .line 3
    const-wide/high16 v1, -0x3f9c000000000000L    # -160.0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, LJ2/f;->h:LJ2/e;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-wide v1, v0, LJ2/e;->n:D

    .line 12
    .line 13
    :cond_0
    iget-wide v3, p0, LJ2/b;->d:D

    .line 14
    .line 15
    cmpl-double v0, v1, v3

    .line 16
    .line 17
    if-lez v0, :cond_1

    .line 18
    .line 19
    iput-wide v1, p0, LJ2/b;->d:D

    .line 20
    .line 21
    :cond_1
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-wide v1, p0, LJ2/b;->d:D

    .line 26
    .line 27
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    filled-new-array {v0, v1}, [Ljava/lang/Double;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lx3/h;->o([Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method

.method public final cancel()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ2/b;->c:LJ2/f;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    iput-boolean v1, v0, LJ2/f;->f:Z

    .line 7
    .line 8
    invoke-virtual {v0}, LJ2/f;->a()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, LJ2/f;->d()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, v0, LJ2/f;->g:Ljava/lang/Thread;

    .line 19
    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    iget-object v0, v0, LJ2/f;->a:LI2/c;

    .line 23
    .line 24
    iget-object v0, v0, LI2/c;->a:Ljava/lang/String;

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :try_start_0
    new-instance v1, Ljava/io/File;

    .line 30
    .line 31
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/io/File;->delete()Z
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    :catch_0
    :cond_2
    :goto_0
    return-void
.end method

.method public final d(LI2/c;)V
    .locals 7

    .line 1
    iput-object p1, p0, LJ2/b;->e:LI2/c;

    .line 2
    .line 3
    new-instance v0, LJ2/f;

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, LJ2/f;-><init>(LI2/c;LJ2/b;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, LJ2/b;->c:LJ2/f;

    .line 9
    .line 10
    iget-object v1, p1, LI2/c;->r:LI2/a;

    .line 11
    .line 12
    iget-object v2, p1, LI2/c;->a:Ljava/lang/String;

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    packed-switch v3, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    new-instance p1, LQ1/a;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :pswitch_0
    new-instance v3, LH2/a;

    .line 30
    .line 31
    const/4 v4, 0x2

    .line 32
    invoke-direct {v3, v4}, LH2/a;-><init>(I)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :pswitch_1
    new-instance v3, LH2/b;

    .line 37
    .line 38
    const/4 v4, 0x3

    .line 39
    invoke-direct {v3, v4}, LH2/b;-><init>(I)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :pswitch_2
    new-instance v3, LH2/a;

    .line 44
    .line 45
    const/4 v4, 0x1

    .line 46
    invoke-direct {v3, v4}, LH2/a;-><init>(I)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :pswitch_3
    new-instance v3, LH2/b;

    .line 51
    .line 52
    const/4 v4, 0x2

    .line 53
    invoke-direct {v3, v4}, LH2/b;-><init>(I)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :pswitch_4
    new-instance v3, LH2/b;

    .line 58
    .line 59
    const/4 v4, 0x1

    .line 60
    invoke-direct {v3, v4}, LH2/b;-><init>(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :pswitch_5
    new-instance v3, LH2/b;

    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    invoke-direct {v3, v4}, LH2/b;-><init>(I)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :pswitch_6
    new-instance v3, LH2/a;

    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    invoke-direct {v3, v4}, LH2/a;-><init>(I)V

    .line 75
    .line 76
    .line 77
    :goto_0
    invoke-virtual {v3, p1}, Ld4/a;->T(LI2/c;)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_0

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 85
    .line 86
    iget-object v0, v1, LI2/a;->k:Ljava/lang/String;

    .line 87
    .line 88
    const-string v1, "Streaming is not supported for encoder \'"

    .line 89
    .line 90
    const-string v2, "\'"

    .line 91
    .line 92
    invoke-static {v1, v0, v2}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw p1

    .line 100
    :cond_1
    :goto_1
    new-instance v1, Ljava/util/concurrent/CountDownLatch;

    .line 101
    .line 102
    const/4 v3, 0x1

    .line 103
    invoke-direct {v1, v3}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 104
    .line 105
    .line 106
    new-instance v4, Ljava/lang/Thread;

    .line 107
    .line 108
    new-instance v5, LG2/b;

    .line 109
    .line 110
    const/4 v6, 0x1

    .line 111
    invoke-direct {v5, v6, v0, v1}, LG2/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-direct {v4, v5}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 115
    .line 116
    .line 117
    new-instance v5, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    const-string v6, "RecordThread-"

    .line 120
    .line 121
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v4, v2}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, v3}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v4}, Ljava/lang/Thread;->start()V

    .line 138
    .line 139
    .line 140
    iput-object v4, v0, LJ2/f;->g:Ljava/lang/Thread;

    .line 141
    .line 142
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->await()V

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, LJ2/b;->g:LD2/c;

    .line 146
    .line 147
    invoke-virtual {v0, p1, v3}, LD2/c;->a(LI2/c;Z)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e()Z
    .locals 3

    .line 1
    iget-object v0, p0, LJ2/b;->c:LJ2/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, v0, LJ2/f;->g:Ljava/lang/Thread;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    iget-object v0, v0, LJ2/f;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :cond_0
    return v1
.end method

.method public final f(Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    iput-object p1, p0, LJ2/b;->f:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iget-object p1, p0, LJ2/b;->c:LJ2/f;

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, LJ2/f;->a()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/4 v0, 0x1

    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, LJ2/b;->c:LJ2/f;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, LJ2/f;->d()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :cond_1
    invoke-virtual {p0}, LJ2/b;->g()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final g()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LJ2/b;->c:LJ2/f;

    .line 3
    .line 4
    iget-object v1, p0, LJ2/b;->g:LD2/c;

    .line 5
    .line 6
    iget-object v2, p0, LJ2/b;->e:LI2/c;

    .line 7
    .line 8
    invoke-virtual {v1, v2}, LD2/c;->b(LI2/c;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LJ2/b;->f:Lkotlin/jvm/functions/Function1;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v2, p0, LJ2/b;->e:LI2/c;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    iget-object v2, v2, LI2/c;->a:Ljava/lang/String;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v2, v0

    .line 23
    :goto_0
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    :cond_1
    iput-object v0, p0, LJ2/b;->f:Lkotlin/jvm/functions/Function1;

    .line 27
    .line 28
    iget-object v0, p0, LJ2/b;->a:LC1/i;

    .line 29
    .line 30
    sget-object v1, LI2/d;->n:LI2/d;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, LC1/i;->Z(LI2/d;)V

    .line 33
    .line 34
    .line 35
    const-wide/high16 v0, -0x3f9c000000000000L    # -160.0

    .line 36
    .line 37
    iput-wide v0, p0, LJ2/b;->d:D

    .line 38
    .line 39
    return-void
.end method

.method public final isRecording()Z
    .locals 3

    .line 1
    iget-object v0, p0, LJ2/b;->c:LJ2/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, LJ2/f;->a()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    return v2

    .line 14
    :cond_0
    return v1
.end method

.method public final pause()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LJ2/b;->isRecording()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LJ2/b;->g:LD2/c;

    .line 8
    .line 9
    iget-object v1, p0, LJ2/b;->e:LI2/c;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LD2/c;->b(LI2/c;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, LJ2/b;->c:LJ2/f;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, LJ2/f;->a()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    iget-object v1, v0, LJ2/f;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 28
    .line 29
    .line 30
    iget-object v0, v0, LJ2/f;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public final resume()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LJ2/b;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LJ2/b;->e:LI2/c;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, LJ2/b;->g:LD2/c;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v1, v0, v2}, LD2/c;->a(LI2/c;Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LJ2/b;->c:LJ2/f;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v1, v0, LJ2/f;->g:Ljava/lang/Thread;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iget-object v1, v0, LJ2/f;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0}, LJ2/f;->b()V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method
