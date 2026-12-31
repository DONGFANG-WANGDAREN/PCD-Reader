.class public final synthetic LL2/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:LL2/k;

.field public final synthetic l:J


# direct methods
.method public synthetic constructor <init>(LL2/k;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/j;->k:LL2/k;

    iput-wide p2, p0, LL2/j;->l:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LL2/j;->k:LL2/k;

    .line 2
    .line 3
    iget-object v0, v0, LL2/k;->m:Lh3/p;

    .line 4
    .line 5
    iget-wide v1, p0, LL2/j;->l:J

    .line 6
    .line 7
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Lw3/c;

    .line 12
    .line 13
    const-string v3, "bytesPerSecond"

    .line 14
    .line 15
    invoke-direct {v2, v3, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v2}, Lx3/r;->p(Lw3/c;)Ljava/util/Map;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x0

    .line 23
    const-string v3, "videoBandwidth"

    .line 24
    .line 25
    invoke-virtual {v0, v3, v1, v2}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
