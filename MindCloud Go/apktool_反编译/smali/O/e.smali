.class public final LO/e;
.super Ld4/a;
.source "SourceFile"


# instance fields
.field public final synthetic b:LO/f;


# direct methods
.method public constructor <init>(LO/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/e;->b:LO/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO/e;->b:LO/f;

    .line 2
    .line 3
    iget-object v0, v0, LO/f;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LO/j;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LO/j;->d(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final C(LB2/b;)V
    .locals 4

    .line 1
    iget-object v0, p0, LO/e;->b:LO/f;

    .line 2
    .line 3
    iput-object p1, v0, LO/f;->c:Ljava/lang/Object;

    .line 4
    .line 5
    new-instance p1, LT2/d;

    .line 6
    .line 7
    iget-object v1, v0, LO/f;->c:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, LB2/b;

    .line 10
    .line 11
    new-instance v2, LL1/g;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v3, v0, LO/f;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v3, LO/j;

    .line 19
    .line 20
    iget-object v3, v3, LO/j;->h:LO/d;

    .line 21
    .line 22
    invoke-direct {p1, v1, v2, v3}, LT2/d;-><init>(LB2/b;LL1/g;LO/d;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, v0, LO/f;->b:Ljava/lang/Object;

    .line 26
    .line 27
    iget-object p1, v0, LO/f;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, LO/j;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    new-instance v0, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    iget-object v1, p1, LO/j;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 46
    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    :try_start_0
    iput v1, p1, LO/j;->c:I

    .line 50
    .line 51
    iget-object v1, p1, LO/j;->b:Lo/f;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 54
    .line 55
    .line 56
    iget-object v1, p1, LO/j;->b:Lo/f;

    .line 57
    .line 58
    invoke-virtual {v1}, Lo/f;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    iget-object v1, p1, LO/j;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 68
    .line 69
    .line 70
    iget-object v1, p1, LO/j;->d:Landroid/os/Handler;

    .line 71
    .line 72
    new-instance v2, LI1/c;

    .line 73
    .line 74
    iget p1, p1, LO/j;->c:I

    .line 75
    .line 76
    const/4 v3, 0x0

    .line 77
    invoke-direct {v2, v0, p1, v3}, LI1/c;-><init>(Ljava/util/List;ILjava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :catchall_0
    move-exception v0

    .line 85
    iget-object p1, p1, LO/j;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 92
    .line 93
    .line 94
    throw v0
.end method
