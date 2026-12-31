.class public final LJ2/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LI2/c;

.field public final b:LJ2/b;

.field public final c:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final d:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final e:Ljava/util/concurrent/Semaphore;

.field public volatile f:Z

.field public g:Ljava/lang/Thread;

.field public volatile h:LJ2/e;


# direct methods
.method public constructor <init>(LI2/c;LJ2/b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ2/f;->a:LI2/c;

    .line 5
    .line 6
    iput-object p2, p0, LJ2/f;->b:LJ2/b;

    .line 7
    .line 8
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LJ2/f;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    .line 16
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LJ2/f;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 22
    .line 23
    new-instance p1, Ljava/util/concurrent/Semaphore;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-direct {p1, p2, v0}, Ljava/util/concurrent/Semaphore;-><init>(IZ)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LJ2/f;->e:Ljava/util/concurrent/Semaphore;

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ2/f;->g:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LJ2/f;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ2/f;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LJ2/f;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, LJ2/f;->e:Ljava/util/concurrent/Semaphore;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->release()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, LJ2/f;->b:LJ2/b;

    .line 22
    .line 23
    iget-object v0, v0, LJ2/b;->a:LC1/i;

    .line 24
    .line 25
    sget-object v1, LI2/d;->m:LI2/d;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, LC1/i;->Z(LI2/d;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final c(LJ2/e;LG2/a;)V
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    :try_start_0
    iget-object v2, p1, LJ2/e;->l:Landroid/media/AudioRecord;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-ne v3, v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/media/AudioRecord;->stop()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    if-eqz p1, :cond_5

    .line 20
    .line 21
    iget-object v2, p1, LJ2/e;->l:Landroid/media/AudioRecord;

    .line 22
    .line 23
    invoke-virtual {v2}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-ne v3, v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/media/AudioRecord;->stop()V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object p1, p1, LJ2/e;->m:LD2/a;

    .line 33
    .line 34
    iget-object v0, p1, LD2/a;->k:Landroid/media/audiofx/AutomaticGainControl;

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-object v0, p1, LD2/a;->l:Landroid/media/audiofx/AcousticEchoCanceler;

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 46
    .line 47
    .line 48
    :cond_3
    iget-object p1, p1, LD2/a;->m:Landroid/media/audiofx/NoiseSuppressor;

    .line 49
    .line 50
    if-eqz p1, :cond_4

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 53
    .line 54
    .line 55
    :cond_4
    invoke-virtual {v2}, Landroid/media/AudioRecord;->release()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :goto_1
    :try_start_1
    iget-object v0, p0, LJ2/f;->b:LJ2/b;

    .line 60
    .line 61
    invoke-virtual {v0, p1}, LJ2/b;->a(Ljava/lang/Exception;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :catchall_0
    move-exception p1

    .line 66
    goto :goto_7

    .line 67
    :catch_1
    move-exception p1

    .line 68
    goto :goto_5

    .line 69
    :cond_5
    :goto_2
    if-eqz p2, :cond_6

    .line 70
    .line 71
    :try_start_2
    invoke-interface {p2}, LG2/a;->a()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 72
    .line 73
    .line 74
    goto :goto_3

    .line 75
    :catch_2
    move-exception p1

    .line 76
    :try_start_3
    iget-object p2, p0, LJ2/f;->b:LJ2/b;

    .line 77
    .line 78
    invoke-virtual {p2, p1}, LJ2/b;->a(Ljava/lang/Exception;)V

    .line 79
    .line 80
    .line 81
    :cond_6
    :goto_3
    iget-boolean p1, p0, LJ2/f;->f:Z

    .line 82
    .line 83
    if-eqz p1, :cond_8

    .line 84
    .line 85
    iget-object p1, p0, LJ2/f;->a:LI2/c;

    .line 86
    .line 87
    iget-object p1, p1, LI2/c;->a:Ljava/lang/String;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 88
    .line 89
    if-nez p1, :cond_7

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_7
    :try_start_4
    new-instance p2, Ljava/io/File;

    .line 93
    .line 94
    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-eqz p1, :cond_8

    .line 102
    .line 103
    invoke-virtual {p2}, Ljava/io/File;->delete()Z
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 104
    .line 105
    .line 106
    :catch_3
    :cond_8
    :goto_4
    iput-object v1, p0, LJ2/f;->g:Ljava/lang/Thread;

    .line 107
    .line 108
    iget-object p1, p0, LJ2/f;->b:LJ2/b;

    .line 109
    .line 110
    invoke-virtual {p1}, LJ2/b;->g()V

    .line 111
    .line 112
    .line 113
    goto :goto_6

    .line 114
    :goto_5
    :try_start_5
    iget-object p2, p0, LJ2/f;->b:LJ2/b;

    .line 115
    .line 116
    invoke-virtual {p2, p1}, LJ2/b;->a(Ljava/lang/Exception;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 117
    .line 118
    .line 119
    goto :goto_4

    .line 120
    :goto_6
    return-void

    .line 121
    :goto_7
    iput-object v1, p0, LJ2/f;->g:Ljava/lang/Thread;

    .line 122
    .line 123
    iget-object p2, p0, LJ2/f;->b:LJ2/b;

    .line 124
    .line 125
    invoke-virtual {p2}, LJ2/b;->g()V

    .line 126
    .line 127
    .line 128
    throw p1
.end method

.method public final d()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ2/f;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LJ2/f;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LJ2/f;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ2/f;->e:Ljava/util/concurrent/Semaphore;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->release()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
