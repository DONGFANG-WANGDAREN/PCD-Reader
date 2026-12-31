.class public final synthetic LL2/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:J


# direct methods
.method public synthetic constructor <init>(JI)V
    .locals 0

    .line 1
    iput p3, p0, LL2/g0;->k:I

    iput-wide p1, p0, LL2/g0;->l:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, LL2/g0;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, LL2/g0;->l:J

    .line 7
    .line 8
    sget-object v2, LL2/i0;->a:LL2/i0;

    .line 9
    .line 10
    monitor-enter v2

    .line 11
    :try_start_0
    sget-wide v3, LL2/i0;->y:J

    .line 12
    .line 13
    cmp-long v0, v0, v3

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    sget-object v0, LL2/i0;->h:Ljava/lang/String;

    .line 18
    .line 19
    const-string v1, "starting"

    .line 20
    .line 21
    invoke-static {v0, v1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    sget-boolean v0, LL2/i0;->s:Z

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    sput-boolean v0, LL2/i0;->z:Z

    .line 33
    .line 34
    const-string v0, ""

    .line 35
    .line 36
    invoke-virtual {v2, v0}, LL2/i0;->h(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v0, "\u521d\u59cb\u5316\u8d85\u65f6\uff0c\u6b63\u5728\u6e05\u7406\u8fde\u63a5\uff0c\u8bf7\u7a0d\u5019"

    .line 40
    .line 41
    sput-object v0, LL2/i0;->j:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    :goto_0
    monitor-exit v2

    .line 47
    return-void

    .line 48
    :goto_1
    monitor-exit v2

    .line 49
    throw v0

    .line 50
    :pswitch_0
    const-string v0, ""

    .line 51
    .line 52
    iget-wide v1, p0, LL2/g0;->l:J

    .line 53
    .line 54
    sget-object v3, LL2/i0;->d:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 55
    .line 56
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 61
    .line 62
    .line 63
    :try_start_1
    sget-wide v4, LL2/i0;->y:J

    .line 64
    .line 65
    cmp-long v1, v1, v4

    .line 66
    .line 67
    if-nez v1, :cond_1

    .line 68
    .line 69
    sget-object v1, LL2/i0;->a:LL2/i0;

    .line 70
    .line 71
    invoke-static {}, LL2/i0;->c()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    invoke-static {v0, v0}, LL2/i0;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :catchall_1
    move-exception v0

    .line 82
    goto :goto_3

    .line 83
    :cond_1
    :goto_2
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :goto_3
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 88
    .line 89
    .line 90
    throw v0

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
