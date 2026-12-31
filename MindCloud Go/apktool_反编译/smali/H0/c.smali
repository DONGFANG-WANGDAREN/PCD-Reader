.class public final LH0/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le0/i;
.implements Lz0/p;
.implements Lz0/q;


# instance fields
.field public final synthetic k:I

.field public l:J

.field public m:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x3

    iput v0, p0, LH0/c;->k:I

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    .line 8
    iput-wide v0, p0, LH0/c;->l:J

    return-void
.end method

.method public synthetic constructor <init>(JLjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LH0/c;->k:I

    iput-wide p1, p0, LH0/c;->l:J

    iput-object p3, p0, LH0/c;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;JI)V
    .locals 0

    .line 2
    iput p4, p0, LH0/c;->k:I

    iput-object p1, p0, LH0/c;->m:Ljava/lang/Object;

    iput-wide p2, p0, LH0/c;->l:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lz0/p;J)V
    .locals 2

    const/4 v0, 0x4

    iput v0, p0, LH0/c;->k:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LH0/c;->m:Ljava/lang/Object;

    .line 5
    invoke-interface {p1}, Lz0/p;->getPosition()J

    move-result-wide v0

    cmp-long p1, v0, p2

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, La/a;->i(Z)V

    .line 6
    iput-wide p2, p0, LH0/c;->l:J

    return-void
.end method


# virtual methods
.method public A(JJ)J
    .locals 0

    .line 1
    iget-object p1, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lz0/k;

    .line 4
    .line 5
    iget p1, p1, Lz0/k;->a:I

    .line 6
    .line 7
    int-to-long p1, p1

    .line 8
    return-wide p1
.end method

.method public B()J
    .locals 4

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/p;->B()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, LH0/c;->l:J

    .line 10
    .line 11
    sub-long/2addr v0, v2

    .line 12
    return-wide v0
.end method

.method public D([BII)V
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lz0/p;->D([BII)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public E(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lz0/p;->E(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public F(I)I
    .locals 6

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LH0/c;

    .line 4
    .line 5
    const/16 v1, 0x40

    .line 6
    .line 7
    const-wide/16 v2, 0x1

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    if-lt p1, v1, :cond_0

    .line 12
    .line 13
    iget-wide v0, p0, LH0/c;->l:J

    .line 14
    .line 15
    invoke-static {v0, v1}, Ljava/lang/Long;->bitCount(J)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    iget-wide v0, p0, LH0/c;->l:J

    .line 21
    .line 22
    shl-long v4, v2, p1

    .line 23
    .line 24
    sub-long/2addr v4, v2

    .line 25
    and-long/2addr v0, v4

    .line 26
    invoke-static {v0, v1}, Ljava/lang/Long;->bitCount(J)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :cond_1
    if-ge p1, v1, :cond_2

    .line 32
    .line 33
    iget-wide v0, p0, LH0/c;->l:J

    .line 34
    .line 35
    shl-long v4, v2, p1

    .line 36
    .line 37
    sub-long/2addr v4, v2

    .line 38
    and-long/2addr v0, v4

    .line 39
    invoke-static {v0, v1}, Ljava/lang/Long;->bitCount(J)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    return p1

    .line 44
    :cond_2
    sub-int/2addr p1, v1

    .line 45
    invoke-virtual {v0, p1}, LH0/c;->F(I)I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iget-wide v0, p0, LH0/c;->l:J

    .line 50
    .line 51
    invoke-static {v0, v1}, Ljava/lang/Long;->bitCount(J)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    add-int/2addr v0, p1

    .line 56
    return v0
.end method

.method public G(I)Z
    .locals 4

    .line 1
    const/16 v0, 0x40

    .line 2
    .line 3
    if-lt p1, v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, LH0/c;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LH0/c;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, LH0/c;

    .line 12
    .line 13
    invoke-direct {v1}, LH0/c;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, LH0/c;->m:Ljava/lang/Object;

    .line 17
    .line 18
    :cond_0
    iget-object v1, p0, LH0/c;->m:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, LH0/c;

    .line 21
    .line 22
    sub-int/2addr p1, v0

    .line 23
    invoke-virtual {v1, p1}, LH0/c;->G(I)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_1
    iget-wide v0, p0, LH0/c;->l:J

    .line 29
    .line 30
    const-wide/16 v2, 0x1

    .line 31
    .line 32
    shl-long/2addr v2, p1

    .line 33
    and-long/2addr v0, v2

    .line 34
    const-wide/16 v2, 0x0

    .line 35
    .line 36
    cmp-long p1, v0, v2

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    :cond_2
    const/4 p1, 0x0

    .line 43
    return p1
.end method

.method public H()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, LH0/c;->l:J

    .line 4
    .line 5
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, LH0/c;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, LH0/c;->H()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public a(J)J
    .locals 2

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/k;

    .line 4
    .line 5
    iget-object v0, v0, Lz0/k;->e:[J

    .line 6
    .line 7
    long-to-int p1, p1

    .line 8
    aget-wide p1, v0, p1

    .line 9
    .line 10
    iget-wide v0, p0, LH0/c;->l:J

    .line 11
    .line 12
    sub-long/2addr p1, v0

    .line 13
    return-wide p1
.end method

.method public b(JJ)J
    .locals 2

    .line 1
    iget-object p3, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p3, Lz0/k;

    .line 4
    .line 5
    iget-wide v0, p0, LH0/c;->l:J

    .line 6
    .line 7
    add-long/2addr p1, v0

    .line 8
    iget-object p3, p3, Lz0/k;->e:[J

    .line 9
    .line 10
    const/4 p4, 0x1

    .line 11
    invoke-static {p3, p1, p2, p4}, LX/G;->f([JJZ)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    int-to-long p1, p1

    .line 16
    return-wide p1
.end method

.method public d(I)I
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lz0/p;->d(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public e(JJ)J
    .locals 0

    .line 1
    iget-object p3, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p3, Lz0/k;

    .line 4
    .line 5
    iget-object p3, p3, Lz0/k;->d:[J

    .line 6
    .line 7
    long-to-int p1, p1

    .line 8
    aget-wide p1, p3, p1

    .line 9
    .line 10
    return-wide p1
.end method

.method public f()V
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/q;

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/q;->f()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getLength()J
    .locals 4

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/p;->getLength()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, LH0/c;->l:J

    .line 10
    .line 11
    sub-long/2addr v0, v2

    .line 12
    return-wide v0
.end method

.method public getPosition()J
    .locals 4

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/p;->getPosition()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, LH0/c;->l:J

    .line 10
    .line 11
    sub-long/2addr v0, v2

    .line 12
    return-wide v0
.end method

.method public h([BIIZ)Z
    .locals 1

    .line 1
    iget-object p2, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, Lz0/p;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-interface {p2, p1, v0, p3, p4}, Lz0/p;->h([BIIZ)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public j(JJ)J
    .locals 0

    .line 1
    const-wide/16 p1, 0x0

    .line 2
    .line 3
    return-wide p1
.end method

.method public k([BII)I
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lz0/p;->k([BII)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public m(JJ)J
    .locals 0

    .line 1
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide p1
.end method

.method public n(J)Lf0/j;
    .locals 6

    .line 1
    new-instance v0, Lf0/j;

    .line 2
    .line 3
    iget-object v1, p0, LH0/c;->m:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lz0/k;

    .line 6
    .line 7
    iget-object v2, v1, Lz0/k;->c:[J

    .line 8
    .line 9
    long-to-int p1, p1

    .line 10
    aget-wide v3, v2, p1

    .line 11
    .line 12
    iget-object p2, v1, Lz0/k;->b:[I

    .line 13
    .line 14
    aget p1, p2, p1

    .line 15
    .line 16
    int-to-long p1, p1

    .line 17
    const/4 v5, 0x0

    .line 18
    move-wide v1, v3

    .line 19
    move-wide v3, p1

    .line 20
    invoke-direct/range {v0 .. v5}, Lf0/j;-><init>(JJLjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public o(Lz0/y;)V
    .locals 2

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/q;

    .line 4
    .line 5
    new-instance v1, Lz0/D;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p1}, Lz0/D;-><init>(LH0/c;Lz0/y;Lz0/y;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lz0/q;->o(Lz0/y;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public p()V
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/p;->p()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public q(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lz0/p;->q(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public read([BII)I
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, LU/h;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public readFully([BII)V
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lz0/p;->readFully([BII)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public s()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget v0, p0, LH0/c;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, LH0/c;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-wide v0, p0, LH0/c;->l:J

    .line 18
    .line 19
    invoke-static {v0, v1}, Ljava/lang/Long;->toBinaryString(J)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, LH0/c;->m:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, LH0/c;

    .line 32
    .line 33
    invoke-virtual {v1}, LH0/c;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, "xx"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-wide v1, p0, LH0/c;->l:J

    .line 46
    .line 47
    invoke-static {v1, v2}, Ljava/lang/Long;->toBinaryString(J)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_0
    return-object v0

    .line 59
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public u(II)Lz0/F;
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/q;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lz0/q;->u(II)Lz0/F;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public v()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public w(IZ)Z
    .locals 1

    .line 1
    iget-object p2, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, Lz0/p;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-interface {p2, p1, v0}, Lz0/p;->w(IZ)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public y([BIIZ)Z
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/p;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3, p4}, Lz0/p;->y([BIIZ)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public z(J)J
    .locals 0

    .line 1
    iget-object p1, p0, LH0/c;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lz0/k;

    .line 4
    .line 5
    iget p1, p1, Lz0/k;->a:I

    .line 6
    .line 7
    int-to-long p1, p1

    .line 8
    return-wide p1
.end method
