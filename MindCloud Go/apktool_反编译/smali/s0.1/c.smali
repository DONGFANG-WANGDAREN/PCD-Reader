.class public final Ls0/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/F;


# instance fields
.field public final a:I

.field public final b:LU/p;

.field public final c:Lz0/n;

.field public final d:Ls0/d;

.field public e:LU/p;

.field public f:Lz0/F;

.field public g:J


# direct methods
.method public constructor <init>(IILU/p;Ls0/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Ls0/c;->a:I

    .line 5
    .line 6
    iput-object p3, p0, Ls0/c;->b:LU/p;

    .line 7
    .line 8
    new-instance p1, Lz0/n;

    .line 9
    .line 10
    invoke-direct {p1}, Lz0/n;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Ls0/c;->c:Lz0/n;

    .line 14
    .line 15
    iput-object p4, p0, Ls0/c;->d:Ls0/d;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(LU/p;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls0/c;->d:Ls0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls0/c;->b:LU/p;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v0}, LU/p;->d(LU/p;)LU/p;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :cond_0
    iput-object p1, p0, Ls0/c;->e:LU/p;

    .line 15
    .line 16
    iget-object v0, p0, Ls0/c;->f:Lz0/F;

    .line 17
    .line 18
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 19
    .line 20
    invoke-interface {v0, p1}, Lz0/F;->a(LU/p;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final c(LX/s;II)V
    .locals 1

    .line 1
    iget-object p3, p0, Ls0/c;->f:Lz0/F;

    .line 2
    .line 3
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {p3, p2, p1}, Lz0/F;->e(ILX/s;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final d(LU/h;IZ)I
    .locals 2

    .line 1
    iget-object v0, p0, Ls0/c;->f:Lz0/F;

    .line 2
    .line 3
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lz0/F;->b(LU/h;IZ)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final g(JIIILz0/E;)V
    .locals 8

    .line 1
    iget-wide v0, p0, Ls0/c;->g:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v2, v0, v2

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    cmp-long v0, p1, v0

    .line 13
    .line 14
    if-ltz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Ls0/c;->c:Lz0/n;

    .line 17
    .line 18
    iput-object v0, p0, Ls0/c;->f:Lz0/F;

    .line 19
    .line 20
    :cond_0
    iget-object v1, p0, Ls0/c;->f:Lz0/F;

    .line 21
    .line 22
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 23
    .line 24
    move-wide v2, p1

    .line 25
    move v4, p3

    .line 26
    move v5, p4

    .line 27
    move v6, p5

    .line 28
    move-object v7, p6

    .line 29
    invoke-interface/range {v1 .. v7}, Lz0/F;->g(JIIILz0/E;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
