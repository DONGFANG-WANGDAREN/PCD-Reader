.class public final synthetic Lg4/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/MediaPlayer$OnPreparedListener;


# instance fields
.field public final synthetic a:Lg4/m;


# direct methods
.method public synthetic constructor <init>(Lg4/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg4/b;->a:Lg4/m;

    return-void
.end method


# virtual methods
.method public final onPrepared(Landroid/media/MediaPlayer;)V
    .locals 5

    .line 1
    iget-object p1, p0, Lg4/b;->a:Lg4/m;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p1, v0}, Lg4/m;->h(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p1, Lg4/m;->a:Lf4/d;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v1, p1, Lg4/m;->b:Ld2/j;

    .line 13
    .line 14
    iget-boolean v2, p1, Lg4/m;->m:Z

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    iget-object v2, p1, Lg4/m;->e:Lg4/g;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v2}, Lg4/g;->getDuration()Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    :goto_0
    if-eqz v2, :cond_1

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v2, 0x0

    .line 36
    :goto_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    new-instance v3, Lw3/c;

    .line 41
    .line 42
    const-string v4, "value"

    .line 43
    .line 44
    invoke-direct {v3, v4, v2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    filled-new-array {v3}, [Lw3/c;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-static {v2}, Lx3/r;->n([Lw3/c;)Ljava/util/HashMap;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const-string v3, "audio.onDuration"

    .line 56
    .line 57
    invoke-virtual {v1, v3, v2}, Ld2/j;->k0(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 58
    .line 59
    .line 60
    iget-boolean v1, p1, Lg4/m;->n:Z

    .line 61
    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    invoke-virtual {p1}, Lg4/m;->f()V

    .line 65
    .line 66
    .line 67
    :cond_2
    iget v1, p1, Lg4/m;->o:I

    .line 68
    .line 69
    if-ltz v1, :cond_4

    .line 70
    .line 71
    iget-object v1, p1, Lg4/m;->e:Lg4/g;

    .line 72
    .line 73
    if-eqz v1, :cond_3

    .line 74
    .line 75
    invoke-interface {v1}, Lg4/g;->N()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-ne v1, v0, :cond_3

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_3
    iget-object v0, p1, Lg4/m;->e:Lg4/g;

    .line 83
    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    iget p1, p1, Lg4/m;->o:I

    .line 87
    .line 88
    invoke-interface {v0, p1}, Lg4/g;->Q(I)V

    .line 89
    .line 90
    .line 91
    :cond_4
    :goto_2
    return-void
.end method
