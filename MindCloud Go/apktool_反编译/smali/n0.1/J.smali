.class public final Ln0/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln0/e;


# instance fields
.field public final k:LZ/B;

.field public l:Ln0/J;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LZ/B;

    .line 5
    .line 6
    const-wide/16 v1, 0x1f40

    .line 7
    .line 8
    invoke-static {v1, v2}, Lw1/g;->c(J)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-direct {v0, v1}, LZ/B;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Ln0/J;->k:LZ/B;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final C()Ln0/H;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ln0/J;->i()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-static {v1}, La/a;->u(Z)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v1, v0, 0x1

    .line 15
    .line 16
    sget-object v2, LX/G;->a:Ljava/lang/String;

    .line 17
    .line 18
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 19
    .line 20
    const-string v2, "RTP/AVP;unicast;client_port="

    .line 21
    .line 22
    const-string v3, "-"

    .line 23
    .line 24
    invoke-static {v0, v1, v2, v3}, LA2/j;->h(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method

.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Ln0/J;->k:LZ/B;

    .line 2
    .line 3
    invoke-virtual {v0}, LZ/B;->close()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ln0/J;->l:Ln0/J;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Ln0/J;->close()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final g(LZ/k;)J
    .locals 2

    .line 1
    iget-object v0, p0, Ln0/J;->k:LZ/B;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LZ/B;->g(LZ/k;)J

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    return-wide v0
.end method

.method public final i()I
    .locals 2

    .line 1
    iget-object v0, p0, Ln0/J;->k:LZ/B;

    .line 2
    .line 3
    iget-object v0, v0, LZ/B;->s:Ljava/net/DatagramSocket;

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    move v0, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->getLocalPort()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    :goto_0
    if-ne v0, v1, :cond_1

    .line 15
    .line 16
    return v1

    .line 17
    :cond_1
    return v0
.end method

.method public final r(LZ/z;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ln0/J;->k:LZ/B;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LZ/c;->r(LZ/z;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final read([BII)I
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Ln0/J;->k:LZ/B;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LZ/B;->read([BII)I

    .line 4
    .line 5
    .line 6
    move-result p1
    :try_end_0
    .catch LZ/A; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return p1

    .line 8
    :catch_0
    move-exception p1

    .line 9
    iget p2, p1, LZ/i;->k:I

    .line 10
    .line 11
    const/16 p3, 0x7d2

    .line 12
    .line 13
    if-ne p2, p3, :cond_0

    .line 14
    .line 15
    const/4 p1, -0x1

    .line 16
    return p1

    .line 17
    :cond_0
    throw p1
.end method

.method public final t()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final x()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Ln0/J;->k:LZ/B;

    .line 2
    .line 3
    iget-object v0, v0, LZ/B;->r:Landroid/net/Uri;

    .line 4
    .line 5
    return-object v0
.end method
