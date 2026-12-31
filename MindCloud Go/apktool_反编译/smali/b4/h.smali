.class public abstract Lb4/h;
.super LU3/I;
.source "SourceFile"


# instance fields
.field public m:Lb4/c;


# virtual methods
.method public final d(Lz3/h;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lb4/h;->m:Lb4/c;

    .line 2
    .line 3
    sget-object v0, Lb4/c;->r:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, p2, v0}, Lb4/c;->b(Ljava/lang/Runnable;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
