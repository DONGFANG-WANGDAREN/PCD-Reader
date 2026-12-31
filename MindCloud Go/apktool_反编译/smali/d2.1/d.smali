.class public final Ld2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# static fields
.field public static final A:Ljava/lang/Object;

.field public static B:Ld2/d;

.field public static final y:Lcom/google/android/gms/common/api/Status;

.field public static final z:Lcom/google/android/gms/common/api/Status;


# instance fields
.field public k:J

.field public l:Z

.field public m:Le2/j;

.field public n:Lg2/c;

.field public final o:Landroid/content/Context;

.field public final p:Lb2/d;

.field public final q:Ld2/j;

.field public final r:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final s:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final t:Ljava/util/concurrent/ConcurrentHashMap;

.field public final u:Lo/f;

.field public final v:Lo/f;

.field public final w:Lm2/f;

.field public volatile x:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const-string v2, "Sign-out occurred while this API call was in progress."

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v1, v2, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lb2/a;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Ld2/d;->y:Lcom/google/android/gms/common/api/Status;

    .line 11
    .line 12
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 13
    .line 14
    const-string v2, "The user must be signed in to make this API call."

    .line 15
    .line 16
    invoke-direct {v0, v1, v2, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lb2/a;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Ld2/d;->z:Lcom/google/android/gms/common/api/Status;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/Object;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    sput-object v0, Ld2/d;->A:Ljava/lang/Object;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;)V
    .locals 6

    .line 1
    sget-object v0, Lb2/d;->c:Lb2/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v1, 0x2710

    .line 7
    .line 8
    iput-wide v1, p0, Ld2/d;->k:J

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-boolean v1, p0, Ld2/d;->l:Z

    .line 12
    .line 13
    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v2, p0, Ld2/d;->r:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    .line 21
    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    .line 23
    invoke-direct {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object v2, p0, Ld2/d;->s:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 27
    .line 28
    new-instance v2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 29
    .line 30
    const/4 v4, 0x5

    .line 31
    const/high16 v5, 0x3f400000    # 0.75f

    .line 32
    .line 33
    invoke-direct {v2, v4, v5, v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    .line 34
    .line 35
    .line 36
    iput-object v2, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 37
    .line 38
    new-instance v2, Lo/f;

    .line 39
    .line 40
    invoke-direct {v2, v1}, Lo/f;-><init>(I)V

    .line 41
    .line 42
    .line 43
    iput-object v2, p0, Ld2/d;->u:Lo/f;

    .line 44
    .line 45
    new-instance v2, Lo/f;

    .line 46
    .line 47
    invoke-direct {v2, v1}, Lo/f;-><init>(I)V

    .line 48
    .line 49
    .line 50
    iput-object v2, p0, Ld2/d;->v:Lo/f;

    .line 51
    .line 52
    iput-boolean v3, p0, Ld2/d;->x:Z

    .line 53
    .line 54
    iput-object p1, p0, Ld2/d;->o:Landroid/content/Context;

    .line 55
    .line 56
    new-instance v2, Lm2/f;

    .line 57
    .line 58
    invoke-direct {v2, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 62
    .line 63
    .line 64
    iput-object v2, p0, Ld2/d;->w:Lm2/f;

    .line 65
    .line 66
    iput-object v0, p0, Ld2/d;->p:Lb2/d;

    .line 67
    .line 68
    new-instance p2, Ld2/j;

    .line 69
    .line 70
    const/4 v0, 0x5

    .line 71
    invoke-direct {p2, v0}, Ld2/j;-><init>(I)V

    .line 72
    .line 73
    .line 74
    iput-object p2, p0, Ld2/d;->q:Ld2/j;

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    sget-object p2, Lk2/a;->g:Ljava/lang/Boolean;

    .line 81
    .line 82
    if-nez p2, :cond_1

    .line 83
    .line 84
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 85
    .line 86
    const/16 v0, 0x1a

    .line 87
    .line 88
    if-lt p2, v0, :cond_0

    .line 89
    .line 90
    const-string p2, "android.hardware.type.automotive"

    .line 91
    .line 92
    invoke-virtual {p1, p2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_0

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_0
    move v3, v1

    .line 100
    :goto_0
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    sput-object p1, Lk2/a;->g:Ljava/lang/Boolean;

    .line 105
    .line 106
    :cond_1
    sget-object p1, Lk2/a;->g:Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_2

    .line 113
    .line 114
    iput-boolean v1, p0, Ld2/d;->x:Z

    .line 115
    .line 116
    :cond_2
    const/4 p1, 0x6

    .line 117
    invoke-virtual {v2, p1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {v2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public static c(Ld2/b;Lb2/a;)Lcom/google/android/gms/common/api/Status;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    iget-object p0, p0, Ld2/b;->b:LT2/d;

    .line 4
    .line 5
    iget-object p0, p0, LT2/d;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v3, "API: "

    .line 16
    .line 17
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p0, " is not available on this device. Connection failed with: "

    .line 24
    .line 25
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const/16 v1, 0x11

    .line 36
    .line 37
    iget-object v2, p1, Lb2/a;->m:Landroid/app/PendingIntent;

    .line 38
    .line 39
    invoke-direct {v0, v1, p0, v2, p1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lb2/a;)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method

.method public static f(Landroid/content/Context;)Ld2/d;
    .locals 5

    .line 1
    sget-object v0, Ld2/d;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Ld2/d;->B:Ld2/d;

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    sget-object v1, Le2/C;->g:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    :try_start_1
    sget-object v2, Le2/C;->i:Landroid/os/HandlerThread;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    monitor-exit v1

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    new-instance v2, Landroid/os/HandlerThread;

    .line 20
    .line 21
    const-string v3, "GoogleApiHandler"

    .line 22
    .line 23
    const/16 v4, 0x9

    .line 24
    .line 25
    invoke-direct {v2, v3, v4}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    sput-object v2, Le2/C;->i:Landroid/os/HandlerThread;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 31
    .line 32
    .line 33
    sget-object v2, Le2/C;->i:Landroid/os/HandlerThread;

    .line 34
    .line 35
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    :goto_0
    :try_start_2
    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v2, Ld2/d;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    sget-object v3, Lb2/d;->b:Ljava/lang/Object;

    .line 47
    .line 48
    invoke-direct {v2, p0, v1}, Ld2/d;-><init>(Landroid/content/Context;Landroid/os/Looper;)V

    .line 49
    .line 50
    .line 51
    sput-object v2, Ld2/d;->B:Ld2/d;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catchall_1
    move-exception p0

    .line 55
    goto :goto_3

    .line 56
    :goto_1
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 57
    :try_start_4
    throw p0

    .line 58
    :cond_1
    :goto_2
    sget-object p0, Ld2/d;->B:Ld2/d;

    .line 59
    .line 60
    monitor-exit v0

    .line 61
    return-object p0

    .line 62
    :goto_3
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 63
    throw p0
.end method


# virtual methods
.method public final a()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Ld2/d;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Le2/h;->b()Le2/h;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, Le2/h;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Le2/i;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-boolean v0, v0, Le2/i;->l:Z

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    :cond_1
    iget-object v0, p0, Ld2/d;->q:Ld2/j;

    .line 21
    .line 22
    iget-object v0, v0, Ld2/j;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Landroid/util/SparseIntArray;

    .line 25
    .line 26
    const v1, 0xc1fa340

    .line 27
    .line 28
    .line 29
    const/4 v2, -0x1

    .line 30
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->get(II)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eq v0, v2, :cond_3

    .line 35
    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 40
    return v0

    .line 41
    :cond_3
    :goto_1
    const/4 v0, 0x1

    .line 42
    return v0
.end method

.method public final b(Lb2/a;I)Z
    .locals 9

    .line 1
    iget-object v0, p0, Ld2/d;->p:Lb2/d;

    .line 2
    .line 3
    iget-object v1, p0, Ld2/d;->o:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const-class v2, Lk2/a;

    .line 9
    .line 10
    monitor-enter v2

    .line 11
    :try_start_0
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    sget-object v4, Lk2/a;->a:Landroid/content/Context;

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v7, 0x0

    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    sget-object v8, Lk2/a;->b:Ljava/lang/Boolean;

    .line 23
    .line 24
    if-eqz v8, :cond_1

    .line 25
    .line 26
    if-eq v4, v3, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    monitor-exit v2

    .line 34
    goto :goto_3

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto/16 :goto_9

    .line 37
    .line 38
    :cond_1
    :goto_0
    :try_start_1
    sput-object v7, Lk2/a;->b:Ljava/lang/Boolean;

    .line 39
    .line 40
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 41
    .line 42
    const/16 v8, 0x1a

    .line 43
    .line 44
    if-lt v4, v8, :cond_2

    .line 45
    .line 46
    move v4, v5

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move v4, v6

    .line 49
    :goto_1
    if-eqz v4, :cond_3

    .line 50
    .line 51
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-static {v4}, Lio/sentry/android/replay/screenshot/d;->d(Landroid/content/pm/PackageManager;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    sput-object v4, Lk2/a;->b:Ljava/lang/Boolean;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    :try_start_2
    invoke-virtual {v1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    const-string v8, "com.google.android.instantapps.supervisor.InstantAppsRuntime"

    .line 71
    .line 72
    invoke-virtual {v4, v8}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 76
    .line 77
    sput-object v4, Lk2/a;->b:Ljava/lang/Boolean;
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :catch_0
    :try_start_3
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 81
    .line 82
    sput-object v4, Lk2/a;->b:Ljava/lang/Boolean;

    .line 83
    .line 84
    :goto_2
    sput-object v3, Lk2/a;->a:Landroid/content/Context;

    .line 85
    .line 86
    sget-object v3, Lk2/a;->b:Ljava/lang/Boolean;

    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 89
    .line 90
    .line 91
    move-result v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 92
    monitor-exit v2

    .line 93
    :goto_3
    if-eqz v3, :cond_4

    .line 94
    .line 95
    goto :goto_7

    .line 96
    :cond_4
    iget v2, p1, Lb2/a;->l:I

    .line 97
    .line 98
    if-eqz v2, :cond_5

    .line 99
    .line 100
    iget-object v3, p1, Lb2/a;->m:Landroid/app/PendingIntent;

    .line 101
    .line 102
    if-eqz v3, :cond_5

    .line 103
    .line 104
    move v3, v5

    .line 105
    goto :goto_4

    .line 106
    :cond_5
    move v3, v6

    .line 107
    :goto_4
    if-eqz v3, :cond_6

    .line 108
    .line 109
    iget-object v2, p1, Lb2/a;->m:Landroid/app/PendingIntent;

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_6
    invoke-virtual {v0, v1, v2, v7}, Lb2/e;->a(Landroid/content/Context;ILjava/lang/String;)Landroid/content/Intent;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    if-nez v2, :cond_7

    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_7
    const/high16 v3, 0xc000000

    .line 120
    .line 121
    invoke-static {v1, v6, v2, v3}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    :goto_5
    move-object v2, v7

    .line 126
    :goto_6
    if-eqz v2, :cond_8

    .line 127
    .line 128
    iget p1, p1, Lb2/a;->l:I

    .line 129
    .line 130
    sget v3, Lcom/google/android/gms/common/api/GoogleApiActivity;->l:I

    .line 131
    .line 132
    const-class v3, Lcom/google/android/gms/common/api/GoogleApiActivity;

    .line 133
    .line 134
    new-instance v4, Landroid/content/Intent;

    .line 135
    .line 136
    invoke-direct {v4, v1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 137
    .line 138
    .line 139
    const-string v3, "pending_intent"

    .line 140
    .line 141
    invoke-virtual {v4, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 142
    .line 143
    .line 144
    const-string v2, "failing_client_id"

    .line 145
    .line 146
    invoke-virtual {v4, v2, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 147
    .line 148
    .line 149
    const-string p2, "notify_manager"

    .line 150
    .line 151
    invoke-virtual {v4, p2, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 152
    .line 153
    .line 154
    sget p2, Lm2/e;->a:I

    .line 155
    .line 156
    const/high16 v2, 0x8000000

    .line 157
    .line 158
    or-int/2addr p2, v2

    .line 159
    invoke-static {v1, v6, v4, p2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    invoke-virtual {v0, v1, p1, p2}, Lb2/d;->f(Landroid/content/Context;ILandroid/app/PendingIntent;)V

    .line 164
    .line 165
    .line 166
    goto :goto_8

    .line 167
    :cond_8
    :goto_7
    move v5, v6

    .line 168
    :goto_8
    return v5

    .line 169
    :goto_9
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 170
    throw p1
.end method

.method public final d(Lc2/f;)Ld2/m;
    .locals 3

    .line 1
    iget-object v0, p1, Lc2/f;->e:Ld2/b;

    .line 2
    .line 3
    iget-object v1, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    check-cast v2, Ld2/m;

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    new-instance v2, Ld2/m;

    .line 14
    .line 15
    invoke-direct {v2, p0, p1}, Ld2/m;-><init>(Ld2/d;Lc2/f;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v0, v2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p1, v2, Ld2/m;->c:Lc2/c;

    .line 22
    .line 23
    invoke-interface {p1}, Lc2/c;->l()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Ld2/d;->v:Lo/f;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lo/f;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {v2}, Ld2/m;->m()V

    .line 35
    .line 36
    .line 37
    return-object v2
.end method

.method public final e(Lt2/d;ILc2/f;)V
    .locals 8

    .line 1
    if-eqz p2, :cond_6

    .line 2
    .line 3
    iget-object v3, p3, Lc2/f;->e:Ld2/b;

    .line 4
    .line 5
    invoke-virtual {p0}, Ld2/d;->a()Z

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Le2/h;->b()Le2/h;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    iget-object p3, p3, Le2/h;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p3, Le2/i;

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    if-eqz p3, :cond_3

    .line 22
    .line 23
    iget-boolean v1, p3, Le2/i;->l:Z

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    iget-boolean p3, p3, Le2/i;->m:Z

    .line 28
    .line 29
    iget-object v1, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 30
    .line 31
    invoke-virtual {v1, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ld2/m;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget-object v2, v1, Ld2/m;->c:Lc2/c;

    .line 40
    .line 41
    instance-of v4, v2, Lcom/google/android/gms/common/internal/a;

    .line 42
    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    check-cast v2, Lcom/google/android/gms/common/internal/a;

    .line 46
    .line 47
    iget-object v4, v2, Lcom/google/android/gms/common/internal/a;->E:Le2/y;

    .line 48
    .line 49
    if-eqz v4, :cond_1

    .line 50
    .line 51
    invoke-virtual {v2}, Lcom/google/android/gms/common/internal/a;->f()Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-nez v4, :cond_1

    .line 56
    .line 57
    invoke-static {v1, v2, p2}, Ld2/r;->e(Ld2/m;Lcom/google/android/gms/common/internal/a;I)Le2/d;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    if-eqz p3, :cond_2

    .line 62
    .line 63
    iget v2, v1, Ld2/m;->m:I

    .line 64
    .line 65
    add-int/2addr v2, v0

    .line 66
    iput v2, v1, Ld2/m;->m:I

    .line 67
    .line 68
    iget-boolean v0, p3, Le2/d;->m:Z

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    move v0, p3

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    :goto_0
    const/4 p2, 0x0

    .line 74
    move-object v1, p0

    .line 75
    goto :goto_3

    .line 76
    :cond_3
    :goto_1
    new-instance p3, Ld2/r;

    .line 77
    .line 78
    const-wide/16 v1, 0x0

    .line 79
    .line 80
    if-eqz v0, :cond_4

    .line 81
    .line 82
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 83
    .line 84
    .line 85
    move-result-wide v4

    .line 86
    goto :goto_2

    .line 87
    :cond_4
    move-wide v4, v1

    .line 88
    :goto_2
    if-eqz v0, :cond_5

    .line 89
    .line 90
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 91
    .line 92
    .line 93
    move-result-wide v1

    .line 94
    :cond_5
    move-object v0, p3

    .line 95
    move-wide v6, v1

    .line 96
    move-object v1, p0

    .line 97
    move v2, p2

    .line 98
    invoke-direct/range {v0 .. v7}, Ld2/r;-><init>(Ld2/d;ILd2/b;JJ)V

    .line 99
    .line 100
    .line 101
    move-object p2, v0

    .line 102
    :goto_3
    if-eqz p2, :cond_7

    .line 103
    .line 104
    iget-object p1, p1, Lt2/d;->a:Lt2/i;

    .line 105
    .line 106
    iget-object p3, v1, Ld2/d;->w:Lm2/f;

    .line 107
    .line 108
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    new-instance v0, LA/d;

    .line 112
    .line 113
    const/4 v2, 0x2

    .line 114
    invoke-direct {v0, p3, v2}, LA/d;-><init>(Landroid/os/Handler;I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    new-instance p3, Lt2/g;

    .line 121
    .line 122
    invoke-direct {p3, v0, p2}, Lt2/g;-><init>(Ljava/util/concurrent/Executor;Lt2/a;)V

    .line 123
    .line 124
    .line 125
    iget-object p2, p1, Lt2/i;->b:Lh0/f;

    .line 126
    .line 127
    invoke-virtual {p2, p3}, Lh0/f;->f(Lt2/h;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1}, Lt2/i;->f()V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :cond_6
    move-object v1, p0

    .line 135
    :cond_7
    return-void
.end method

.method public final g(Lb2/a;I)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1, p2}, Ld2/d;->b(Lb2/a;I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x5

    .line 8
    const/4 v1, 0x0

    .line 9
    iget-object v2, p0, Ld2/d;->w:Lm2/f;

    .line 10
    .line 11
    invoke-virtual {v2, v0, p2, v1, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 12

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/16 v2, 0xc

    .line 5
    .line 6
    const-wide/32 v3, 0x493e0

    .line 7
    .line 8
    .line 9
    const/16 v5, 0x11

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x1

    .line 14
    packed-switch v0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    new-instance p1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v1, "Unknown message id: "

    .line 20
    .line 21
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string v0, "GoogleApiManager"

    .line 32
    .line 33
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    return v6

    .line 37
    :pswitch_0
    iput-boolean v6, p0, Ld2/d;->l:Z

    .line 38
    .line 39
    return v8

    .line 40
    :pswitch_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Ld2/s;

    .line 43
    .line 44
    iget-wide v3, p1, Ld2/s;->c:J

    .line 45
    .line 46
    const-wide/16 v9, 0x0

    .line 47
    .line 48
    cmp-long v0, v3, v9

    .line 49
    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    new-instance v0, Le2/j;

    .line 53
    .line 54
    iget v3, p1, Ld2/s;->b:I

    .line 55
    .line 56
    iget-object p1, p1, Ld2/s;->a:Le2/g;

    .line 57
    .line 58
    filled-new-array {p1}, [Le2/g;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-direct {v0, v3, p1}, Le2/j;-><init>(ILjava/util/List;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Ld2/d;->n:Lg2/c;

    .line 70
    .line 71
    if-nez p1, :cond_0

    .line 72
    .line 73
    iget-object p1, p0, Ld2/d;->o:Landroid/content/Context;

    .line 74
    .line 75
    sget-object v3, Le2/k;->b:Le2/k;

    .line 76
    .line 77
    new-instance v4, Lg2/c;

    .line 78
    .line 79
    sget-object v5, Lg2/c;->i:LT2/d;

    .line 80
    .line 81
    sget-object v7, Lc2/e;->b:Lc2/e;

    .line 82
    .line 83
    invoke-direct {v4, p1, v5, v3, v7}, Lc2/f;-><init>(Landroid/content/Context;LT2/d;Lc2/b;Lc2/e;)V

    .line 84
    .line 85
    .line 86
    iput-object v4, p0, Ld2/d;->n:Lg2/c;

    .line 87
    .line 88
    :cond_0
    iget-object p1, p0, Ld2/d;->n:Lg2/c;

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    new-instance v3, LF2/e;

    .line 94
    .line 95
    invoke-direct {v3}, LF2/e;-><init>()V

    .line 96
    .line 97
    .line 98
    iput v6, v3, LF2/e;->c:I

    .line 99
    .line 100
    sget-object v4, Lm2/d;->a:Lb2/c;

    .line 101
    .line 102
    filled-new-array {v4}, [Lb2/c;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    iput-object v4, v3, LF2/e;->e:Ljava/lang/Object;

    .line 107
    .line 108
    iput-boolean v6, v3, LF2/e;->b:Z

    .line 109
    .line 110
    new-instance v4, La3/b;

    .line 111
    .line 112
    invoke-direct {v4, v2, v0}, La3/b;-><init>(ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    iput-object v4, v3, LF2/e;->d:Ljava/lang/Object;

    .line 116
    .line 117
    invoke-virtual {v3}, LF2/e;->h()LF2/e;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {p1, v1, v0}, Lc2/f;->c(ILF2/e;)Lt2/i;

    .line 122
    .line 123
    .line 124
    return v8

    .line 125
    :cond_1
    iget-object v0, p0, Ld2/d;->m:Le2/j;

    .line 126
    .line 127
    if-eqz v0, :cond_8

    .line 128
    .line 129
    iget-object v3, v0, Le2/j;->l:Ljava/util/List;

    .line 130
    .line 131
    iget v0, v0, Le2/j;->k:I

    .line 132
    .line 133
    iget v4, p1, Ld2/s;->b:I

    .line 134
    .line 135
    if-ne v0, v4, :cond_4

    .line 136
    .line 137
    if-eqz v3, :cond_2

    .line 138
    .line 139
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    iget v3, p1, Ld2/s;->d:I

    .line 144
    .line 145
    if-lt v0, v3, :cond_2

    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_2
    iget-object v0, p0, Ld2/d;->m:Le2/j;

    .line 149
    .line 150
    iget-object v1, p1, Ld2/s;->a:Le2/g;

    .line 151
    .line 152
    iget-object v2, v0, Le2/j;->l:Ljava/util/List;

    .line 153
    .line 154
    if-nez v2, :cond_3

    .line 155
    .line 156
    new-instance v2, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 159
    .line 160
    .line 161
    iput-object v2, v0, Le2/j;->l:Ljava/util/List;

    .line 162
    .line 163
    :cond_3
    iget-object v0, v0, Le2/j;->l:Ljava/util/List;

    .line 164
    .line 165
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_4
    :goto_0
    iget-object v0, p0, Ld2/d;->w:Lm2/f;

    .line 170
    .line 171
    invoke-virtual {v0, v5}, Landroid/os/Handler;->removeMessages(I)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p0, Ld2/d;->m:Le2/j;

    .line 175
    .line 176
    if-eqz v0, :cond_8

    .line 177
    .line 178
    iget v3, v0, Le2/j;->k:I

    .line 179
    .line 180
    if-gtz v3, :cond_5

    .line 181
    .line 182
    invoke-virtual {p0}, Ld2/d;->a()Z

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-eqz v3, :cond_7

    .line 187
    .line 188
    :cond_5
    iget-object v3, p0, Ld2/d;->n:Lg2/c;

    .line 189
    .line 190
    if-nez v3, :cond_6

    .line 191
    .line 192
    iget-object v3, p0, Ld2/d;->o:Landroid/content/Context;

    .line 193
    .line 194
    sget-object v4, Le2/k;->b:Le2/k;

    .line 195
    .line 196
    new-instance v9, Lg2/c;

    .line 197
    .line 198
    sget-object v10, Lg2/c;->i:LT2/d;

    .line 199
    .line 200
    sget-object v11, Lc2/e;->b:Lc2/e;

    .line 201
    .line 202
    invoke-direct {v9, v3, v10, v4, v11}, Lc2/f;-><init>(Landroid/content/Context;LT2/d;Lc2/b;Lc2/e;)V

    .line 203
    .line 204
    .line 205
    iput-object v9, p0, Ld2/d;->n:Lg2/c;

    .line 206
    .line 207
    :cond_6
    iget-object v3, p0, Ld2/d;->n:Lg2/c;

    .line 208
    .line 209
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    new-instance v4, LF2/e;

    .line 213
    .line 214
    invoke-direct {v4}, LF2/e;-><init>()V

    .line 215
    .line 216
    .line 217
    iput v6, v4, LF2/e;->c:I

    .line 218
    .line 219
    sget-object v9, Lm2/d;->a:Lb2/c;

    .line 220
    .line 221
    filled-new-array {v9}, [Lb2/c;

    .line 222
    .line 223
    .line 224
    move-result-object v9

    .line 225
    iput-object v9, v4, LF2/e;->e:Ljava/lang/Object;

    .line 226
    .line 227
    iput-boolean v6, v4, LF2/e;->b:Z

    .line 228
    .line 229
    new-instance v6, La3/b;

    .line 230
    .line 231
    invoke-direct {v6, v2, v0}, La3/b;-><init>(ILjava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    iput-object v6, v4, LF2/e;->d:Ljava/lang/Object;

    .line 235
    .line 236
    invoke-virtual {v4}, LF2/e;->h()LF2/e;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-virtual {v3, v1, v0}, Lc2/f;->c(ILF2/e;)Lt2/i;

    .line 241
    .line 242
    .line 243
    :cond_7
    iput-object v7, p0, Ld2/d;->m:Le2/j;

    .line 244
    .line 245
    :cond_8
    :goto_1
    iget-object v0, p0, Ld2/d;->m:Le2/j;

    .line 246
    .line 247
    if-nez v0, :cond_21

    .line 248
    .line 249
    new-instance v0, Ljava/util/ArrayList;

    .line 250
    .line 251
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 252
    .line 253
    .line 254
    iget-object v1, p1, Ld2/s;->a:Le2/g;

    .line 255
    .line 256
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    new-instance v1, Le2/j;

    .line 260
    .line 261
    iget v2, p1, Ld2/s;->b:I

    .line 262
    .line 263
    invoke-direct {v1, v2, v0}, Le2/j;-><init>(ILjava/util/List;)V

    .line 264
    .line 265
    .line 266
    iput-object v1, p0, Ld2/d;->m:Le2/j;

    .line 267
    .line 268
    iget-object v0, p0, Ld2/d;->w:Lm2/f;

    .line 269
    .line 270
    invoke-virtual {v0, v5}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    iget-wide v2, p1, Ld2/s;->c:J

    .line 275
    .line 276
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 277
    .line 278
    .line 279
    return v8

    .line 280
    :pswitch_2
    iget-object p1, p0, Ld2/d;->m:Le2/j;

    .line 281
    .line 282
    if-eqz p1, :cond_21

    .line 283
    .line 284
    iget v0, p1, Le2/j;->k:I

    .line 285
    .line 286
    if-gtz v0, :cond_9

    .line 287
    .line 288
    invoke-virtual {p0}, Ld2/d;->a()Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-eqz v0, :cond_b

    .line 293
    .line 294
    :cond_9
    iget-object v0, p0, Ld2/d;->n:Lg2/c;

    .line 295
    .line 296
    if-nez v0, :cond_a

    .line 297
    .line 298
    iget-object v0, p0, Ld2/d;->o:Landroid/content/Context;

    .line 299
    .line 300
    sget-object v3, Le2/k;->b:Le2/k;

    .line 301
    .line 302
    new-instance v4, Lg2/c;

    .line 303
    .line 304
    sget-object v5, Lg2/c;->i:LT2/d;

    .line 305
    .line 306
    sget-object v9, Lc2/e;->b:Lc2/e;

    .line 307
    .line 308
    invoke-direct {v4, v0, v5, v3, v9}, Lc2/f;-><init>(Landroid/content/Context;LT2/d;Lc2/b;Lc2/e;)V

    .line 309
    .line 310
    .line 311
    iput-object v4, p0, Ld2/d;->n:Lg2/c;

    .line 312
    .line 313
    :cond_a
    iget-object v0, p0, Ld2/d;->n:Lg2/c;

    .line 314
    .line 315
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 316
    .line 317
    .line 318
    new-instance v3, LF2/e;

    .line 319
    .line 320
    invoke-direct {v3}, LF2/e;-><init>()V

    .line 321
    .line 322
    .line 323
    iput v6, v3, LF2/e;->c:I

    .line 324
    .line 325
    sget-object v4, Lm2/d;->a:Lb2/c;

    .line 326
    .line 327
    filled-new-array {v4}, [Lb2/c;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    iput-object v4, v3, LF2/e;->e:Ljava/lang/Object;

    .line 332
    .line 333
    iput-boolean v6, v3, LF2/e;->b:Z

    .line 334
    .line 335
    new-instance v4, La3/b;

    .line 336
    .line 337
    invoke-direct {v4, v2, p1}, La3/b;-><init>(ILjava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    iput-object v4, v3, LF2/e;->d:Ljava/lang/Object;

    .line 341
    .line 342
    invoke-virtual {v3}, LF2/e;->h()LF2/e;

    .line 343
    .line 344
    .line 345
    move-result-object p1

    .line 346
    invoke-virtual {v0, v1, p1}, Lc2/f;->c(ILF2/e;)Lt2/i;

    .line 347
    .line 348
    .line 349
    :cond_b
    iput-object v7, p0, Ld2/d;->m:Le2/j;

    .line 350
    .line 351
    return v8

    .line 352
    :pswitch_3
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 353
    .line 354
    check-cast p1, Ld2/n;

    .line 355
    .line 356
    iget-object v0, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 357
    .line 358
    iget-object v1, p1, Ld2/n;->a:Ld2/b;

    .line 359
    .line 360
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    if-eqz v0, :cond_21

    .line 365
    .line 366
    iget-object v0, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 367
    .line 368
    iget-object v1, p1, Ld2/n;->a:Ld2/b;

    .line 369
    .line 370
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    check-cast v0, Ld2/m;

    .line 375
    .line 376
    iget-object v1, v0, Ld2/m;->k:Ljava/util/ArrayList;

    .line 377
    .line 378
    iget-object v2, v0, Ld2/m;->n:Ld2/d;

    .line 379
    .line 380
    iget-object v3, v0, Ld2/m;->b:Ljava/util/LinkedList;

    .line 381
    .line 382
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v1

    .line 386
    if-eqz v1, :cond_21

    .line 387
    .line 388
    iget-object v1, v2, Ld2/d;->w:Lm2/f;

    .line 389
    .line 390
    const/16 v4, 0xf

    .line 391
    .line 392
    invoke-virtual {v1, v4, p1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    iget-object v1, v2, Ld2/d;->w:Lm2/f;

    .line 396
    .line 397
    const/16 v2, 0x10

    .line 398
    .line 399
    invoke-virtual {v1, v2, p1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 400
    .line 401
    .line 402
    iget-object p1, p1, Ld2/n;->b:Lb2/c;

    .line 403
    .line 404
    new-instance v1, Ljava/util/ArrayList;

    .line 405
    .line 406
    invoke-virtual {v3}, Ljava/util/LinkedList;->size()I

    .line 407
    .line 408
    .line 409
    move-result v2

    .line 410
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 411
    .line 412
    .line 413
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    :cond_c
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 418
    .line 419
    .line 420
    move-result v4

    .line 421
    if-eqz v4, :cond_e

    .line 422
    .line 423
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v4

    .line 427
    check-cast v4, Ld2/q;

    .line 428
    .line 429
    if-eqz v4, :cond_c

    .line 430
    .line 431
    invoke-virtual {v4, v0}, Ld2/q;->b(Ld2/m;)[Lb2/c;

    .line 432
    .line 433
    .line 434
    move-result-object v5

    .line 435
    if-eqz v5, :cond_c

    .line 436
    .line 437
    array-length v7, v5

    .line 438
    move v9, v6

    .line 439
    :goto_3
    if-ge v9, v7, :cond_c

    .line 440
    .line 441
    aget-object v10, v5, v9

    .line 442
    .line 443
    invoke-static {v10, p1}, Le2/s;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v10

    .line 447
    if-eqz v10, :cond_d

    .line 448
    .line 449
    if-ltz v9, :cond_c

    .line 450
    .line 451
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    goto :goto_2

    .line 455
    :cond_d
    add-int/lit8 v9, v9, 0x1

    .line 456
    .line 457
    goto :goto_3

    .line 458
    :cond_e
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 459
    .line 460
    .line 461
    move-result v0

    .line 462
    :goto_4
    if-ge v6, v0, :cond_21

    .line 463
    .line 464
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v2

    .line 468
    check-cast v2, Ld2/q;

    .line 469
    .line 470
    invoke-virtual {v3, v2}, Ljava/util/LinkedList;->remove(Ljava/lang/Object;)Z

    .line 471
    .line 472
    .line 473
    new-instance v4, Lc2/k;

    .line 474
    .line 475
    invoke-direct {v4, p1}, Lc2/k;-><init>(Lb2/c;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v2, v4}, Ld2/q;->d(Ljava/lang/Exception;)V

    .line 479
    .line 480
    .line 481
    add-int/lit8 v6, v6, 0x1

    .line 482
    .line 483
    goto :goto_4

    .line 484
    :pswitch_4
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 485
    .line 486
    check-cast p1, Ld2/n;

    .line 487
    .line 488
    iget-object v0, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 489
    .line 490
    iget-object v1, p1, Ld2/n;->a:Ld2/b;

    .line 491
    .line 492
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    if-eqz v0, :cond_21

    .line 497
    .line 498
    iget-object v0, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 499
    .line 500
    iget-object v1, p1, Ld2/n;->a:Ld2/b;

    .line 501
    .line 502
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    check-cast v0, Ld2/m;

    .line 507
    .line 508
    iget-object v1, v0, Ld2/m;->k:Ljava/util/ArrayList;

    .line 509
    .line 510
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 511
    .line 512
    .line 513
    move-result p1

    .line 514
    if-nez p1, :cond_f

    .line 515
    .line 516
    goto/16 :goto_e

    .line 517
    .line 518
    :cond_f
    iget-boolean p1, v0, Ld2/m;->j:Z

    .line 519
    .line 520
    if-nez p1, :cond_21

    .line 521
    .line 522
    iget-object p1, v0, Ld2/m;->c:Lc2/c;

    .line 523
    .line 524
    invoke-interface {p1}, Lc2/c;->isConnected()Z

    .line 525
    .line 526
    .line 527
    move-result p1

    .line 528
    if-nez p1, :cond_10

    .line 529
    .line 530
    invoke-virtual {v0}, Ld2/m;->m()V

    .line 531
    .line 532
    .line 533
    return v8

    .line 534
    :cond_10
    invoke-virtual {v0}, Ld2/m;->g()V

    .line 535
    .line 536
    .line 537
    return v8

    .line 538
    :pswitch_5
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 539
    .line 540
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 541
    .line 542
    .line 543
    new-instance p1, Ljava/lang/ClassCastException;

    .line 544
    .line 545
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 546
    .line 547
    .line 548
    throw p1

    .line 549
    :pswitch_6
    iget-object v0, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 550
    .line 551
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 552
    .line 553
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 554
    .line 555
    .line 556
    move-result v0

    .line 557
    if-eqz v0, :cond_21

    .line 558
    .line 559
    iget-object v0, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 560
    .line 561
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 562
    .line 563
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object p1

    .line 567
    check-cast p1, Ld2/m;

    .line 568
    .line 569
    iget-object v0, p1, Ld2/m;->n:Ld2/d;

    .line 570
    .line 571
    iget-object v0, v0, Ld2/d;->w:Lm2/f;

    .line 572
    .line 573
    invoke-static {v0}, Le2/s;->b(Landroid/os/Handler;)V

    .line 574
    .line 575
    .line 576
    iget-object v0, p1, Ld2/m;->c:Lc2/c;

    .line 577
    .line 578
    invoke-interface {v0}, Lc2/c;->isConnected()Z

    .line 579
    .line 580
    .line 581
    move-result v1

    .line 582
    if-eqz v1, :cond_13

    .line 583
    .line 584
    iget-object v1, p1, Ld2/m;->g:Ljava/util/HashMap;

    .line 585
    .line 586
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 587
    .line 588
    .line 589
    move-result v1

    .line 590
    if-eqz v1, :cond_13

    .line 591
    .line 592
    iget-object v1, p1, Ld2/m;->e:Ld2/j;

    .line 593
    .line 594
    iget-object v2, v1, Ld2/j;->l:Ljava/lang/Object;

    .line 595
    .line 596
    check-cast v2, Ljava/util/Map;

    .line 597
    .line 598
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 599
    .line 600
    .line 601
    move-result v2

    .line 602
    if-eqz v2, :cond_12

    .line 603
    .line 604
    iget-object v1, v1, Ld2/j;->m:Ljava/lang/Object;

    .line 605
    .line 606
    check-cast v1, Ljava/util/Map;

    .line 607
    .line 608
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 609
    .line 610
    .line 611
    move-result v1

    .line 612
    if-nez v1, :cond_11

    .line 613
    .line 614
    goto :goto_5

    .line 615
    :cond_11
    const-string p1, "Timing out service connection."

    .line 616
    .line 617
    invoke-interface {v0, p1}, Lc2/c;->b(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    return v8

    .line 621
    :cond_12
    :goto_5
    invoke-virtual {p1}, Ld2/m;->j()V

    .line 622
    .line 623
    .line 624
    :cond_13
    return v8

    .line 625
    :pswitch_7
    iget-object v0, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 626
    .line 627
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 628
    .line 629
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 630
    .line 631
    .line 632
    move-result v0

    .line 633
    if-eqz v0, :cond_21

    .line 634
    .line 635
    iget-object v0, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 636
    .line 637
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 638
    .line 639
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object p1

    .line 643
    check-cast p1, Ld2/m;

    .line 644
    .line 645
    iget-object v0, p1, Ld2/m;->n:Ld2/d;

    .line 646
    .line 647
    iget-object v1, v0, Ld2/d;->w:Lm2/f;

    .line 648
    .line 649
    invoke-static {v1}, Le2/s;->b(Landroid/os/Handler;)V

    .line 650
    .line 651
    .line 652
    iget-boolean v1, p1, Ld2/m;->j:Z

    .line 653
    .line 654
    if-eqz v1, :cond_21

    .line 655
    .line 656
    iget-object v2, p1, Ld2/m;->d:Ld2/b;

    .line 657
    .line 658
    iget-object v3, p1, Ld2/m;->n:Ld2/d;

    .line 659
    .line 660
    iget-object v3, v3, Ld2/d;->w:Lm2/f;

    .line 661
    .line 662
    if-eqz v1, :cond_14

    .line 663
    .line 664
    const/16 v1, 0xb

    .line 665
    .line 666
    invoke-virtual {v3, v1, v2}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 667
    .line 668
    .line 669
    const/16 v1, 0x9

    .line 670
    .line 671
    invoke-virtual {v3, v1, v2}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 672
    .line 673
    .line 674
    iput-boolean v6, p1, Ld2/m;->j:Z

    .line 675
    .line 676
    :cond_14
    iget-object v1, v0, Ld2/d;->p:Lb2/d;

    .line 677
    .line 678
    iget-object v0, v0, Ld2/d;->o:Landroid/content/Context;

    .line 679
    .line 680
    sget v2, Lb2/e;->a:I

    .line 681
    .line 682
    invoke-virtual {v1, v0, v2}, Lb2/e;->b(Landroid/content/Context;I)I

    .line 683
    .line 684
    .line 685
    move-result v0

    .line 686
    const/16 v1, 0x12

    .line 687
    .line 688
    if-ne v0, v1, :cond_15

    .line 689
    .line 690
    const-string v0, "Connection timed out waiting for Google Play services update to complete."

    .line 691
    .line 692
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 693
    .line 694
    const/16 v2, 0x15

    .line 695
    .line 696
    invoke-direct {v1, v2, v0, v7, v7}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lb2/a;)V

    .line 697
    .line 698
    .line 699
    goto :goto_6

    .line 700
    :cond_15
    const-string v0, "API failed to connect while resuming due to an unknown error."

    .line 701
    .line 702
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 703
    .line 704
    const/16 v2, 0x16

    .line 705
    .line 706
    invoke-direct {v1, v2, v0, v7, v7}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lb2/a;)V

    .line 707
    .line 708
    .line 709
    :goto_6
    invoke-virtual {p1, v1}, Ld2/m;->e(Lcom/google/android/gms/common/api/Status;)V

    .line 710
    .line 711
    .line 712
    iget-object p1, p1, Ld2/m;->c:Lc2/c;

    .line 713
    .line 714
    const-string v0, "Timing out connection while resuming."

    .line 715
    .line 716
    invoke-interface {p1, v0}, Lc2/c;->b(Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    return v8

    .line 720
    :pswitch_8
    iget-object p1, p0, Ld2/d;->v:Lo/f;

    .line 721
    .line 722
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 723
    .line 724
    .line 725
    new-instance v0, Lo/a;

    .line 726
    .line 727
    invoke-direct {v0, p1}, Lo/a;-><init>(Lo/f;)V

    .line 728
    .line 729
    .line 730
    :cond_16
    :goto_7
    invoke-virtual {v0}, Lo/a;->hasNext()Z

    .line 731
    .line 732
    .line 733
    move-result p1

    .line 734
    if-eqz p1, :cond_17

    .line 735
    .line 736
    invoke-virtual {v0}, Lo/a;->next()Ljava/lang/Object;

    .line 737
    .line 738
    .line 739
    move-result-object p1

    .line 740
    check-cast p1, Ld2/b;

    .line 741
    .line 742
    iget-object v1, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 743
    .line 744
    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object p1

    .line 748
    check-cast p1, Ld2/m;

    .line 749
    .line 750
    if-eqz p1, :cond_16

    .line 751
    .line 752
    invoke-virtual {p1}, Ld2/m;->q()V

    .line 753
    .line 754
    .line 755
    goto :goto_7

    .line 756
    :cond_17
    iget-object p1, p0, Ld2/d;->v:Lo/f;

    .line 757
    .line 758
    invoke-virtual {p1}, Lo/f;->clear()V

    .line 759
    .line 760
    .line 761
    return v8

    .line 762
    :pswitch_9
    iget-object v0, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 763
    .line 764
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 765
    .line 766
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 767
    .line 768
    .line 769
    move-result v0

    .line 770
    if-eqz v0, :cond_21

    .line 771
    .line 772
    iget-object v0, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 773
    .line 774
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 775
    .line 776
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object p1

    .line 780
    check-cast p1, Ld2/m;

    .line 781
    .line 782
    iget-object v0, p1, Ld2/m;->n:Ld2/d;

    .line 783
    .line 784
    iget-object v0, v0, Ld2/d;->w:Lm2/f;

    .line 785
    .line 786
    invoke-static {v0}, Le2/s;->b(Landroid/os/Handler;)V

    .line 787
    .line 788
    .line 789
    iget-boolean v0, p1, Ld2/m;->j:Z

    .line 790
    .line 791
    if-eqz v0, :cond_21

    .line 792
    .line 793
    invoke-virtual {p1}, Ld2/m;->m()V

    .line 794
    .line 795
    .line 796
    return v8

    .line 797
    :pswitch_a
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 798
    .line 799
    check-cast p1, Lc2/f;

    .line 800
    .line 801
    invoke-virtual {p0, p1}, Ld2/d;->d(Lc2/f;)Ld2/m;

    .line 802
    .line 803
    .line 804
    return v8

    .line 805
    :pswitch_b
    iget-object p1, p0, Ld2/d;->o:Landroid/content/Context;

    .line 806
    .line 807
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 808
    .line 809
    .line 810
    move-result-object p1

    .line 811
    instance-of p1, p1, Landroid/app/Application;

    .line 812
    .line 813
    if-eqz p1, :cond_21

    .line 814
    .line 815
    iget-object p1, p0, Ld2/d;->o:Landroid/content/Context;

    .line 816
    .line 817
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 818
    .line 819
    .line 820
    move-result-object p1

    .line 821
    check-cast p1, Landroid/app/Application;

    .line 822
    .line 823
    sget-object v0, Ld2/c;->o:Ld2/c;

    .line 824
    .line 825
    monitor-enter v0

    .line 826
    :try_start_0
    iget-boolean v1, v0, Ld2/c;->n:Z

    .line 827
    .line 828
    if-nez v1, :cond_18

    .line 829
    .line 830
    invoke-virtual {p1, v0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 831
    .line 832
    .line 833
    invoke-virtual {p1, v0}, Landroid/app/Application;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 834
    .line 835
    .line 836
    iput-boolean v8, v0, Ld2/c;->n:Z

    .line 837
    .line 838
    goto :goto_8

    .line 839
    :catchall_0
    move-exception p1

    .line 840
    goto :goto_9

    .line 841
    :cond_18
    :goto_8
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 842
    new-instance p1, Ld2/l;

    .line 843
    .line 844
    invoke-direct {p1, p0}, Ld2/l;-><init>(Ld2/d;)V

    .line 845
    .line 846
    .line 847
    monitor-enter v0

    .line 848
    :try_start_1
    iget-object v1, v0, Ld2/c;->m:Ljava/util/ArrayList;

    .line 849
    .line 850
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 851
    .line 852
    .line 853
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 854
    iget-object p1, v0, Ld2/c;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 855
    .line 856
    iget-object v0, v0, Ld2/c;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 857
    .line 858
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 859
    .line 860
    .line 861
    move-result v1

    .line 862
    if-nez v1, :cond_19

    .line 863
    .line 864
    new-instance v1, Landroid/app/ActivityManager$RunningAppProcessInfo;

    .line 865
    .line 866
    invoke-direct {v1}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    .line 867
    .line 868
    .line 869
    invoke-static {v1}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    .line 870
    .line 871
    .line 872
    invoke-virtual {v0, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 873
    .line 874
    .line 875
    move-result v0

    .line 876
    if-nez v0, :cond_19

    .line 877
    .line 878
    iget v0, v1, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    .line 879
    .line 880
    const/16 v1, 0x64

    .line 881
    .line 882
    if-le v0, v1, :cond_19

    .line 883
    .line 884
    invoke-virtual {p1, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 885
    .line 886
    .line 887
    :cond_19
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 888
    .line 889
    .line 890
    move-result p1

    .line 891
    if-nez p1, :cond_21

    .line 892
    .line 893
    iput-wide v3, p0, Ld2/d;->k:J

    .line 894
    .line 895
    return v8

    .line 896
    :catchall_1
    move-exception p1

    .line 897
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 898
    throw p1

    .line 899
    :goto_9
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 900
    throw p1

    .line 901
    :pswitch_c
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 902
    .line 903
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 904
    .line 905
    check-cast p1, Lb2/a;

    .line 906
    .line 907
    iget-object v1, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 908
    .line 909
    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 910
    .line 911
    .line 912
    move-result-object v1

    .line 913
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 914
    .line 915
    .line 916
    move-result-object v1

    .line 917
    :cond_1a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 918
    .line 919
    .line 920
    move-result v2

    .line 921
    if-eqz v2, :cond_1b

    .line 922
    .line 923
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 924
    .line 925
    .line 926
    move-result-object v2

    .line 927
    check-cast v2, Ld2/m;

    .line 928
    .line 929
    iget v3, v2, Ld2/m;->h:I

    .line 930
    .line 931
    if-ne v3, v0, :cond_1a

    .line 932
    .line 933
    goto :goto_a

    .line 934
    :cond_1b
    move-object v2, v7

    .line 935
    :goto_a
    if-eqz v2, :cond_1d

    .line 936
    .line 937
    iget v0, p1, Lb2/a;->l:I

    .line 938
    .line 939
    const/16 v1, 0xd

    .line 940
    .line 941
    if-ne v0, v1, :cond_1c

    .line 942
    .line 943
    iget-object v1, p0, Ld2/d;->p:Lb2/d;

    .line 944
    .line 945
    new-instance v3, Lcom/google/android/gms/common/api/Status;

    .line 946
    .line 947
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 948
    .line 949
    .line 950
    sget v1, Lb2/f;->c:I

    .line 951
    .line 952
    invoke-static {v0}, Lb2/a;->a(I)Ljava/lang/String;

    .line 953
    .line 954
    .line 955
    move-result-object v0

    .line 956
    iget-object p1, p1, Lb2/a;->n:Ljava/lang/String;

    .line 957
    .line 958
    new-instance v1, Ljava/lang/StringBuilder;

    .line 959
    .line 960
    const-string v4, "Error resolution was canceled by the user, original error message: "

    .line 961
    .line 962
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 963
    .line 964
    .line 965
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 966
    .line 967
    .line 968
    const-string v0, ": "

    .line 969
    .line 970
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 971
    .line 972
    .line 973
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 974
    .line 975
    .line 976
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 977
    .line 978
    .line 979
    move-result-object p1

    .line 980
    invoke-direct {v3, v5, p1, v7, v7}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lb2/a;)V

    .line 981
    .line 982
    .line 983
    invoke-virtual {v2, v3}, Ld2/m;->e(Lcom/google/android/gms/common/api/Status;)V

    .line 984
    .line 985
    .line 986
    return v8

    .line 987
    :cond_1c
    iget-object v0, v2, Ld2/m;->d:Ld2/b;

    .line 988
    .line 989
    invoke-static {v0, p1}, Ld2/d;->c(Ld2/b;Lb2/a;)Lcom/google/android/gms/common/api/Status;

    .line 990
    .line 991
    .line 992
    move-result-object p1

    .line 993
    invoke-virtual {v2, p1}, Ld2/m;->e(Lcom/google/android/gms/common/api/Status;)V

    .line 994
    .line 995
    .line 996
    return v8

    .line 997
    :cond_1d
    const-string p1, "Could not find API instance "

    .line 998
    .line 999
    const-string v1, " while trying to fail enqueued calls."

    .line 1000
    .line 1001
    invoke-static {p1, v0, v1}, LA2/j;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 1002
    .line 1003
    .line 1004
    move-result-object p1

    .line 1005
    new-instance v0, Ljava/lang/Exception;

    .line 1006
    .line 1007
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 1008
    .line 1009
    .line 1010
    const-string v1, "GoogleApiManager"

    .line 1011
    .line 1012
    invoke-static {v1, p1, v0}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1013
    .line 1014
    .line 1015
    return v8

    .line 1016
    :pswitch_d
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1017
    .line 1018
    check-cast p1, Ld2/t;

    .line 1019
    .line 1020
    iget-object v0, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 1021
    .line 1022
    iget-object v1, p1, Ld2/t;->c:Lc2/f;

    .line 1023
    .line 1024
    iget-object v1, v1, Lc2/f;->e:Ld2/b;

    .line 1025
    .line 1026
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v0

    .line 1030
    check-cast v0, Ld2/m;

    .line 1031
    .line 1032
    if-nez v0, :cond_1e

    .line 1033
    .line 1034
    iget-object v0, p1, Ld2/t;->c:Lc2/f;

    .line 1035
    .line 1036
    invoke-virtual {p0, v0}, Ld2/d;->d(Lc2/f;)Ld2/m;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v0

    .line 1040
    :cond_1e
    iget-object v1, v0, Ld2/m;->c:Lc2/c;

    .line 1041
    .line 1042
    invoke-interface {v1}, Lc2/c;->l()Z

    .line 1043
    .line 1044
    .line 1045
    move-result v1

    .line 1046
    if-eqz v1, :cond_1f

    .line 1047
    .line 1048
    iget-object v1, p0, Ld2/d;->s:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1049
    .line 1050
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 1051
    .line 1052
    .line 1053
    move-result v1

    .line 1054
    iget v2, p1, Ld2/t;->b:I

    .line 1055
    .line 1056
    if-eq v1, v2, :cond_1f

    .line 1057
    .line 1058
    iget-object p1, p1, Ld2/t;->a:Ld2/q;

    .line 1059
    .line 1060
    sget-object v1, Ld2/d;->y:Lcom/google/android/gms/common/api/Status;

    .line 1061
    .line 1062
    invoke-virtual {p1, v1}, Ld2/q;->c(Lcom/google/android/gms/common/api/Status;)V

    .line 1063
    .line 1064
    .line 1065
    invoke-virtual {v0}, Ld2/m;->q()V

    .line 1066
    .line 1067
    .line 1068
    return v8

    .line 1069
    :cond_1f
    iget-object p1, p1, Ld2/t;->a:Ld2/q;

    .line 1070
    .line 1071
    invoke-virtual {v0, p1}, Ld2/m;->n(Ld2/q;)V

    .line 1072
    .line 1073
    .line 1074
    return v8

    .line 1075
    :pswitch_e
    iget-object p1, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 1076
    .line 1077
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 1078
    .line 1079
    .line 1080
    move-result-object p1

    .line 1081
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1082
    .line 1083
    .line 1084
    move-result-object p1

    .line 1085
    :goto_b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 1086
    .line 1087
    .line 1088
    move-result v0

    .line 1089
    if-eqz v0, :cond_21

    .line 1090
    .line 1091
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v0

    .line 1095
    check-cast v0, Ld2/m;

    .line 1096
    .line 1097
    iget-object v1, v0, Ld2/m;->n:Ld2/d;

    .line 1098
    .line 1099
    iget-object v1, v1, Ld2/d;->w:Lm2/f;

    .line 1100
    .line 1101
    invoke-static {v1}, Le2/s;->b(Landroid/os/Handler;)V

    .line 1102
    .line 1103
    .line 1104
    iput-object v7, v0, Ld2/m;->l:Lb2/a;

    .line 1105
    .line 1106
    invoke-virtual {v0}, Ld2/m;->m()V

    .line 1107
    .line 1108
    .line 1109
    goto :goto_b

    .line 1110
    :pswitch_f
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1111
    .line 1112
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1113
    .line 1114
    .line 1115
    new-instance p1, Ljava/lang/ClassCastException;

    .line 1116
    .line 1117
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 1118
    .line 1119
    .line 1120
    throw p1

    .line 1121
    :pswitch_10
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1122
    .line 1123
    check-cast p1, Ljava/lang/Boolean;

    .line 1124
    .line 1125
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1126
    .line 1127
    .line 1128
    move-result p1

    .line 1129
    if-eq v8, p1, :cond_20

    .line 1130
    .line 1131
    goto :goto_c

    .line 1132
    :cond_20
    const-wide/16 v3, 0x2710

    .line 1133
    .line 1134
    :goto_c
    iput-wide v3, p0, Ld2/d;->k:J

    .line 1135
    .line 1136
    iget-object p1, p0, Ld2/d;->w:Lm2/f;

    .line 1137
    .line 1138
    invoke-virtual {p1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 1139
    .line 1140
    .line 1141
    iget-object p1, p0, Ld2/d;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 1142
    .line 1143
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 1144
    .line 1145
    .line 1146
    move-result-object p1

    .line 1147
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 1148
    .line 1149
    .line 1150
    move-result-object p1

    .line 1151
    :goto_d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 1152
    .line 1153
    .line 1154
    move-result v0

    .line 1155
    if-eqz v0, :cond_21

    .line 1156
    .line 1157
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v0

    .line 1161
    check-cast v0, Ld2/b;

    .line 1162
    .line 1163
    iget-object v1, p0, Ld2/d;->w:Lm2/f;

    .line 1164
    .line 1165
    invoke-virtual {v1, v2, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 1166
    .line 1167
    .line 1168
    move-result-object v0

    .line 1169
    iget-wide v3, p0, Ld2/d;->k:J

    .line 1170
    .line 1171
    invoke-virtual {v1, v0, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1172
    .line 1173
    .line 1174
    goto :goto_d

    .line 1175
    :cond_21
    :goto_e
    return v8

    .line 1176
    nop

    .line 1177
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_d
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_d
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
