.class public final synthetic LX2/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX/k;


# instance fields
.field public final synthetic k:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LX2/k;->k:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Ld0/B;

    .line 2
    .line 3
    iget-object v0, p1, Ld0/B;->b:Ld0/G;

    .line 4
    .line 5
    iget-object v1, v0, Ld0/G;->j:Ld0/B;

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p1, v0, Ld0/G;->n:La3/b;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object p1, p1, La3/b;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p1, Ld0/I;

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    iput-boolean v0, p1, Ld0/I;->d1:Z

    .line 24
    .line 25
    iget-object p1, p1, Ld0/I;->S0:Ld0/o;

    .line 26
    .line 27
    iget-object v0, p1, Ld0/o;->a:Landroid/os/Handler;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    new-instance v1, Ld0/n;

    .line 32
    .line 33
    iget-wide v2, p0, LX2/k;->k:J

    .line 34
    .line 35
    invoke-direct {v1, p1, v2, v3}, Ld0/n;-><init>(Ld0/o;J)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    return-void
.end method
