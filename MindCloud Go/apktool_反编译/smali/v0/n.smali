.class public final Lv0/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv0/o;


# static fields
.field public static final n:Lh1/e;

.field public static final o:Lh1/e;

.field public static final p:Lh1/e;


# instance fields
.field public final k:Lw0/a;

.field public l:Lv0/j;

.field public m:Ljava/io/IOException;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lh1/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v2, v3, v4, v1}, Lh1/e;-><init>(IJZ)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lv0/n;->n:Lh1/e;

    .line 14
    .line 15
    new-instance v0, Lh1/e;

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-direct {v0, v1, v3, v4, v2}, Lh1/e;-><init>(IJZ)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lv0/n;->o:Lh1/e;

    .line 22
    .line 23
    new-instance v0, Lh1/e;

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    invoke-direct {v0, v1, v3, v4, v2}, Lh1/e;-><init>(IJZ)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lv0/n;->p:Lh1/e;

    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "ExoPlayer:Loader:"

    .line 2
    invoke-static {v0, p1}, LA2/j;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 4
    new-instance v0, LO/a;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LO/a;-><init>(Ljava/lang/String;I)V

    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    .line 5
    new-instance v0, Lu3/E;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Lu3/E;-><init>(I)V

    .line 6
    new-instance v1, Lw0/a;

    invoke-direct {v1, p1, v0}, Lw0/a;-><init>(Ljava/util/concurrent/ExecutorService;Lu3/E;)V

    .line 7
    invoke-direct {p0, v1}, Lv0/n;-><init>(Lw0/a;)V

    return-void
.end method

.method public constructor <init>(Lw0/a;)V
    .locals 0

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object p1, p0, Lv0/n;->k:Lw0/a;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lv0/n;->m:Ljava/io/IOException;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lv0/n;->l:Lv0/j;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget v1, v0, Lv0/j;->k:I

    .line 10
    .line 11
    iget-object v2, v0, Lv0/j;->o:Ljava/io/IOException;

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    iget v0, v0, Lv0/j;->p:I

    .line 16
    .line 17
    if-gt v0, v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    throw v2

    .line 21
    :cond_1
    :goto_0
    return-void

    .line 22
    :cond_2
    throw v0
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lv0/n;->l:Lv0/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Lv0/j;->a(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/n;->m:Ljava/io/IOException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/n;->l:Lv0/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final e(Lv0/l;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv0/n;->l:Lv0/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lv0/j;->a(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lv0/n;->k:Lw0/a;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    new-instance v1, LB/b;

    .line 14
    .line 15
    const/16 v2, 0xd

    .line 16
    .line 17
    invoke-direct {v1, v2, p1}, LB/b;-><init>(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lw0/a;->execute(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object p1, v0, Lw0/a;->l:Lu3/E;

    .line 24
    .line 25
    iget-object v0, v0, Lw0/a;->k:Ljava/util/concurrent/Executor;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lu3/E;->accept(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final f(Lv0/k;Lv0/i;I)V
    .locals 8

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lv0/n;->m:Ljava/io/IOException;

    .line 10
    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 12
    .line 13
    .line 14
    move-result-wide v6

    .line 15
    new-instance v0, Lv0/j;

    .line 16
    .line 17
    move-object v1, p0

    .line 18
    move-object v3, p1

    .line 19
    move-object v4, p2

    .line 20
    move v5, p3

    .line 21
    invoke-direct/range {v0 .. v7}, Lv0/j;-><init>(Lv0/n;Landroid/os/Looper;Lv0/k;Lv0/i;IJ)V

    .line 22
    .line 23
    .line 24
    iget-object p1, v1, Lv0/n;->l:Lv0/j;

    .line 25
    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    :goto_0
    invoke-static {p1}, La/a;->u(Z)V

    .line 32
    .line 33
    .line 34
    iput-object v0, v1, Lv0/n;->l:Lv0/j;

    .line 35
    .line 36
    invoke-virtual {v0}, Lv0/j;->b()V

    .line 37
    .line 38
    .line 39
    return-void
.end method
