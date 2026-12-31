.class public final Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/A;


# instance fields
.field public final a:Lc0/k;

.field public final b:LZ/g;

.field public final c:La3/b;

.field public final d:Ln1/k;

.field public final e:Ln0/K;

.field public final f:J

.field public final g:J


# direct methods
.method public constructor <init>(LZ/g;)V
    .locals 3

    .line 1
    new-instance v0, Lc0/k;

    .line 2
    .line 3
    new-instance v1, LU/m;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, LL1/g;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v2, v1, LU/m;->b:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lc0/k;->m:Ljava/lang/Object;

    .line 19
    .line 20
    iput-object p1, v0, Lc0/k;->l:Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    iput v1, v0, Lc0/k;->k:I

    .line 24
    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->a:Lc0/k;

    .line 29
    .line 30
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->b:LZ/g;

    .line 31
    .line 32
    new-instance p1, La3/b;

    .line 33
    .line 34
    invoke-direct {p1}, La3/b;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->c:La3/b;

    .line 38
    .line 39
    new-instance p1, Ln0/K;

    .line 40
    .line 41
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->e:Ln0/K;

    .line 45
    .line 46
    const-wide/16 v1, 0x7530

    .line 47
    .line 48
    iput-wide v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->f:J

    .line 49
    .line 50
    const-wide/32 v1, 0x4c4b40

    .line 51
    .line 52
    .line 53
    iput-wide v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->g:J

    .line 54
    .line 55
    new-instance p1, Ln1/k;

    .line 56
    .line 57
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->d:Ln1/k;

    .line 61
    .line 62
    iget-object p1, v0, Lc0/k;->m:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p1, LU/m;

    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    iput-boolean v0, p1, LU/m;->a:Z

    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->a:Lc0/k;

    .line 2
    .line 3
    iget-object v0, v0, Lc0/k;->m:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LU/m;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final b(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->a:Lc0/k;

    .line 2
    .line 3
    iget-object v0, v0, Lc0/k;->m:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LU/m;

    .line 6
    .line 7
    iput-boolean p1, v0, LU/m;->a:Z

    .line 8
    .line 9
    return-void
.end method

.method public final c(LL1/g;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->a:Lc0/k;

    .line 2
    .line 3
    iget-object v0, v0, Lc0/k;->m:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LU/m;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LU/m;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-void
.end method

.method public final d(LU/A;)Lr0/a;
    .locals 12

    .line 1
    iget-object v0, p1, LU/A;->b:LU/x;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lf0/e;

    .line 7
    .line 8
    invoke-direct {v0}, Lf0/e;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p1, LU/A;->b:LU/x;

    .line 12
    .line 13
    iget-object v2, v2, LU/x;->c:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    new-instance v3, Ld2/j;

    .line 22
    .line 23
    const/16 v4, 0x1c

    .line 24
    .line 25
    invoke-direct {v3, v0, v2, v4}, Ld2/j;-><init>(Ljava/lang/Object;Ljava/util/List;I)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v3, v0

    .line 30
    :goto_0
    new-instance v0, Le0/h;

    .line 31
    .line 32
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->c:La3/b;

    .line 33
    .line 34
    invoke-virtual {v2, p1}, La3/b;->h(LU/A;)Lg0/i;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    iget-wide v8, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->f:J

    .line 39
    .line 40
    iget-wide v10, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->g:J

    .line 41
    .line 42
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->b:LZ/g;

    .line 43
    .line 44
    iget-object v4, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->a:Lc0/k;

    .line 45
    .line 46
    iget-object v5, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->d:Ln1/k;

    .line 47
    .line 48
    iget-object v7, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->e:Ln0/K;

    .line 49
    .line 50
    move-object v1, p1

    .line 51
    invoke-direct/range {v0 .. v11}, Le0/h;-><init>(LU/A;LZ/g;Lv0/p;Lc0/k;Ln1/k;Lg0/i;Ln0/K;JJ)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method
