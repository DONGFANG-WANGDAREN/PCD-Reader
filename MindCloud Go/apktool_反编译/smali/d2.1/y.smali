.class public final Ld2/y;
.super Ld2/q;
.source "SourceFile"


# instance fields
.field public final b:LF2/e;

.field public final c:Lt2/d;

.field public final d:Ld2/a;


# direct methods
.method public constructor <init>(ILF2/e;Lt2/d;Ld2/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ld2/q;-><init>(I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Ld2/y;->c:Lt2/d;

    .line 5
    .line 6
    iput-object p2, p0, Ld2/y;->b:LF2/e;

    .line 7
    .line 8
    iput-object p4, p0, Ld2/y;->d:Ld2/a;

    .line 9
    .line 10
    const/4 p3, 0x2

    .line 11
    if-ne p1, p3, :cond_1

    .line 12
    .line 13
    iget-boolean p1, p2, LF2/e;->b:Z

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string p2, "Best-effort write calls cannot pass methods that should auto-resolve missing features."

    .line 21
    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public final a(Ld2/m;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Ld2/y;->b:LF2/e;

    .line 2
    .line 3
    iget-boolean p1, p1, LF2/e;->b:Z

    .line 4
    .line 5
    return p1
.end method

.method public final b(Ld2/m;)[Lb2/c;
    .locals 0

    .line 1
    iget-object p1, p0, Ld2/y;->b:LF2/e;

    .line 2
    .line 3
    iget-object p1, p1, LF2/e;->d:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, [Lb2/c;

    .line 6
    .line 7
    return-object p1
.end method

.method public final c(Lcom/google/android/gms/common/api/Status;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ld2/y;->d:Ld2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lcom/google/android/gms/common/api/Status;->m:Landroid/app/PendingIntent;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lc2/j;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lc2/d;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Lc2/d;

    .line 17
    .line 18
    invoke-direct {v0, p1}, Lc2/d;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    iget-object p1, p0, Ld2/y;->c:Lt2/d;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lt2/d;->b(Ljava/lang/Exception;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final d(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ld2/y;->c:Lt2/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lt2/d;->b(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(Ld2/m;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ld2/y;->c:Lt2/d;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Ld2/y;->b:LF2/e;

    .line 4
    .line 5
    iget-object p1, p1, Ld2/m;->c:Lc2/c;

    .line 6
    .line 7
    iget-object v1, v1, LF2/e;->e:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, LF2/e;

    .line 10
    .line 11
    iget-object v1, v1, LF2/e;->d:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Ld2/i;

    .line 14
    .line 15
    invoke-interface {v1, p1, v0}, Ld2/i;->accept(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :catch_2
    move-exception p1

    .line 24
    goto :goto_2

    .line 25
    :goto_0
    invoke-virtual {v0, p1}, Lt2/d;->b(Ljava/lang/Exception;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :goto_1
    invoke-static {p1}, Ld2/q;->g(Landroid/os/RemoteException;)Lcom/google/android/gms/common/api/Status;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1}, Ld2/y;->c(Lcom/google/android/gms/common/api/Status;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :goto_2
    throw p1
.end method

.method public final f(Ld2/j;Z)V
    .locals 3

    .line 1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p1, Ld2/j;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ljava/util/Map;

    .line 8
    .line 9
    iget-object v1, p0, Ld2/y;->c:Lt2/d;

    .line 10
    .line 11
    invoke-interface {v0, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    iget-object p2, v1, Lt2/d;->a:Lt2/i;

    .line 15
    .line 16
    new-instance v0, Ld2/j;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v0, v2, p1, v1}, Ld2/j;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    sget-object p1, Lt2/e;->a:Lj2/a;

    .line 26
    .line 27
    new-instance v1, Lt2/g;

    .line 28
    .line 29
    invoke-direct {v1, p1, v0}, Lt2/g;-><init>(Ljava/util/concurrent/Executor;Lt2/a;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p2, Lt2/i;->b:Lh0/f;

    .line 33
    .line 34
    invoke-virtual {p1, v1}, Lh0/f;->f(Lt2/h;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2}, Lt2/i;->f()V

    .line 38
    .line 39
    .line 40
    return-void
.end method
