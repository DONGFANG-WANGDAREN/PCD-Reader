.class public final Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/A;


# instance fields
.field public final a:Lh0/f;

.field public final b:LZ/g;

.field public final c:Ln1/k;

.field public final d:La3/b;

.field public final e:Ln0/K;

.field public final f:J


# direct methods
.method public constructor <init>(LZ/g;)V
    .locals 3

    .line 1
    new-instance v0, Lh0/f;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lh0/f;->l:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v1, LL1/g;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v1, v0, Lh0/f;->m:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->a:Lh0/f;

    .line 19
    .line 20
    iput-object p1, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->b:LZ/g;

    .line 21
    .line 22
    new-instance p1, La3/b;

    .line 23
    .line 24
    invoke-direct {p1}, La3/b;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->d:La3/b;

    .line 28
    .line 29
    new-instance p1, Ln0/K;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->e:Ln0/K;

    .line 35
    .line 36
    const-wide/16 v1, 0x7530

    .line 37
    .line 38
    iput-wide v1, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->f:J

    .line 39
    .line 40
    new-instance p1, Ln1/k;

    .line 41
    .line 42
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->c:Ln1/k;

    .line 46
    .line 47
    const/4 p1, 0x1

    .line 48
    iput-boolean p1, v0, Lh0/f;->k:Z

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final b(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->a:Lh0/f;

    .line 2
    .line 3
    iput-boolean p1, v0, Lh0/f;->k:Z

    .line 4
    .line 5
    return-void
.end method

.method public final c(LL1/g;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->a:Lh0/f;

    .line 2
    .line 3
    iput-object p1, v0, Lh0/f;->m:Ljava/lang/Object;

    .line 4
    .line 5
    return-void
.end method

.method public final d(LU/A;)Lr0/a;
    .locals 14

    .line 1
    iget-object v0, p1, LU/A;->b:LU/x;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lg3/n;

    .line 7
    .line 8
    const/16 v1, 0x19

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lg3/n;-><init>(I)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p1, LU/A;->b:LU/x;

    .line 14
    .line 15
    iget-object v1, v1, LU/x;->c:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    new-instance v2, Ld2/j;

    .line 24
    .line 25
    const/16 v3, 0x1c

    .line 26
    .line 27
    invoke-direct {v2, v0, v1, v3}, Ld2/j;-><init>(Ljava/lang/Object;Ljava/util/List;I)V

    .line 28
    .line 29
    .line 30
    move-object v7, v2

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v7, v0

    .line 33
    :goto_0
    new-instance v4, Lp0/c;

    .line 34
    .line 35
    iget-object v0, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->d:La3/b;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, La3/b;->h(LU/A;)Lg0/i;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    iget-object v11, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->e:Ln0/K;

    .line 42
    .line 43
    iget-wide v12, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->f:J

    .line 44
    .line 45
    iget-object v6, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->b:LZ/g;

    .line 46
    .line 47
    iget-object v8, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->a:Lh0/f;

    .line 48
    .line 49
    iget-object v9, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->c:Ln1/k;

    .line 50
    .line 51
    move-object v5, p1

    .line 52
    invoke-direct/range {v4 .. v13}, Lp0/c;-><init>(LU/A;LZ/g;Lv0/p;Lh0/f;Ln1/k;Lg0/i;Ln0/K;J)V

    .line 53
    .line 54
    .line 55
    return-object v4
.end method
