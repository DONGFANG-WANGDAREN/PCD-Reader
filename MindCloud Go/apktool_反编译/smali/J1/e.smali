.class public final synthetic LJ1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL1/o;
.implements LK1/a;


# instance fields
.field public final synthetic a:Lk/W0;

.field public final synthetic b:[Z

.field public final synthetic c:LL1/h;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LM2/f;


# direct methods
.method public synthetic constructor <init>(Lk/W0;[ZLL1/h;Ljava/lang/String;LM2/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ1/e;->a:Lk/W0;

    iput-object p2, p0, LJ1/e;->b:[Z

    iput-object p3, p0, LJ1/e;->c:LL1/h;

    iput-object p4, p0, LJ1/e;->d:Ljava/lang/String;

    iput-object p5, p0, LJ1/e;->e:LM2/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/location/Location;)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ1/e;->b:[Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-boolean v2, v0, v1

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v2, 0x1

    .line 10
    aput-boolean v2, v0, v1

    .line 11
    .line 12
    iget-object v0, p0, LJ1/e;->a:Lk/W0;

    .line 13
    .line 14
    iget-object v1, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, LL1/f;

    .line 17
    .line 18
    iget-object v1, v1, LL1/f;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 19
    .line 20
    iget-object v2, p0, LJ1/e;->c:LL1/h;

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-interface {v2}, LL1/h;->d()V

    .line 26
    .line 27
    .line 28
    iget-object v0, v0, Lk/W0;->o:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Ljava/util/HashMap;

    .line 31
    .line 32
    iget-object v1, p0, LJ1/e;->d:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    invoke-static {p1}, Ld4/a;->U(Landroid/location/Location;)Ljava/util/HashMap;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object v0, p0, LJ1/e;->e:LM2/f;

    .line 42
    .line 43
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public onError(I)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ1/e;->b:[Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-boolean v2, v0, v1

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v2, 0x1

    .line 10
    aput-boolean v2, v0, v1

    .line 11
    .line 12
    iget-object v0, p0, LJ1/e;->a:Lk/W0;

    .line 13
    .line 14
    iget-object v1, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, LL1/f;

    .line 17
    .line 18
    iget-object v1, v1, LL1/f;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 19
    .line 20
    iget-object v2, p0, LJ1/e;->c:LL1/h;

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-interface {v2}, LL1/h;->d()V

    .line 26
    .line 27
    .line 28
    iget-object v0, v0, Lk/W0;->o:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Ljava/util/HashMap;

    .line 31
    .line 32
    iget-object v1, p0, LJ1/e;->d:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    invoke-static {p1}, LA2/j;->e(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {p1}, LA2/j;->d(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/4 v1, 0x0

    .line 46
    iget-object v2, p0, LJ1/e;->e:LM2/f;

    .line 47
    .line 48
    invoke-virtual {v2, v0, p1, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
