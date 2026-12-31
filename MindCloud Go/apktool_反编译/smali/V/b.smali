.class public final LV/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/q;


# instance fields
.field public k:Z

.field public final l:Ljava/lang/Object;

.field public final m:Ljava/lang/Object;

.field public final n:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Landroid/os/Looper;Lb0/z;LX/B;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LV/b;->l:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 7
    invoke-virtual {p5, p2, p1}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    move-result-object p2

    iput-object p2, p0, LV/b;->n:Ljava/lang/Object;

    .line 8
    new-instance p2, LV/a;

    .line 9
    invoke-virtual {p5, p3, p1}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    move-result-object p1

    invoke-direct {p2, p0, p1, p4}, LV/a;-><init>(LV/b;LX/D;Lb0/z;)V

    iput-object p2, p0, LV/b;->m:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lu0/p;Ljava/lang/Boolean;)V
    .locals 2

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object p1, v0

    goto :goto_0

    .line 11
    :cond_0
    invoke-static {p1}, LV/i;->j(Landroid/content/Context;)Landroid/media/AudioManager;

    move-result-object p1

    :goto_0
    const/4 v1, 0x0

    if-eqz p1, :cond_3

    if-eqz p3, :cond_1

    .line 12
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_1

    goto :goto_1

    .line 13
    :cond_1
    invoke-static {p1}, LF/b;->b(Landroid/media/AudioManager;)Landroid/media/Spatializer;

    move-result-object p1

    iput-object p1, p0, LV/b;->l:Ljava/lang/Object;

    .line 14
    invoke-static {p1}, LF/b;->a(Landroid/media/Spatializer;)I

    move-result p3

    if-eqz p3, :cond_2

    const/4 v1, 0x1

    :cond_2
    iput-boolean v1, p0, LV/b;->k:Z

    .line 15
    new-instance p3, Lu0/k;

    invoke-direct {p3, p2}, Lu0/k;-><init>(Lu0/p;)V

    iput-object p3, p0, LV/b;->n:Ljava/lang/Object;

    .line 16
    new-instance p2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-direct {p2, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p2, p0, LV/b;->m:Ljava/lang/Object;

    .line 19
    new-instance v0, Lb0/D;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lb0/D;-><init>(ILjava/lang/Object;)V

    invoke-static {p1, v0, p3}, LF/b;->f(Landroid/media/Spatializer;Lb0/D;Lu0/k;)V

    return-void

    .line 20
    :cond_3
    :goto_1
    iput-object v0, p0, LV/b;->l:Ljava/lang/Object;

    .line 21
    iput-boolean v1, p0, LV/b;->k:Z

    .line 22
    iput-object v0, p0, LV/b;->m:Ljava/lang/Object;

    .line 23
    iput-object v0, p0, LV/b;->n:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lz0/q;LW0/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LV/b;->l:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, LV/b;->m:Ljava/lang/Object;

    .line 4
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LV/b;->n:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .line 1
    iget-object v0, p0, LV/b;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LX/D;

    .line 4
    .line 5
    iget-boolean v1, p0, LV/b;->k:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v1, LL2/b0;

    .line 11
    .line 12
    const/4 v2, 0x4

    .line 13
    invoke-direct {v1, v2, p0}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LX/D;->c(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, LV/b;->k:Z

    .line 21
    .line 22
    return-void
.end method

.method public f()V
    .locals 4

    .line 1
    iget-object v0, p0, LV/b;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/util/SparseArray;

    .line 4
    .line 5
    iget-object v1, p0, LV/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lz0/q;

    .line 8
    .line 9
    invoke-interface {v1}, Lz0/q;->f()V

    .line 10
    .line 11
    .line 12
    iget-boolean v1, p0, LV/b;->k:Z

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-ge v1, v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, LW0/n;

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    iput-boolean v3, v2, LW0/n;->i:Z

    .line 31
    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method

.method public o(Lz0/y;)V
    .locals 1

    .line 1
    iget-object v0, p0, LV/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/q;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lz0/q;->o(Lz0/y;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public u(II)Lz0/F;
    .locals 3

    .line 1
    iget-object v0, p0, LV/b;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/util/SparseArray;

    .line 4
    .line 5
    iget-object v1, p0, LV/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lz0/q;

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    if-eq p2, v2, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, LV/b;->k:Z

    .line 14
    .line 15
    invoke-interface {v1, p1, p2}, Lz0/q;->u(II)Lz0/F;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, LW0/n;

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    return-object v2

    .line 29
    :cond_1
    new-instance v2, LW0/n;

    .line 30
    .line 31
    invoke-interface {v1, p1, p2}, Lz0/q;->u(II)Lz0/F;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-object v1, p0, LV/b;->m:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, LW0/j;

    .line 38
    .line 39
    invoke-direct {v2, p2, v1}, LW0/n;-><init>(Lz0/F;LW0/j;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p1, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-object v2
.end method
