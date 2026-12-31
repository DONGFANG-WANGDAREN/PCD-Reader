.class public final Lg4/i;
.super LB3/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:Lg4/k;

.field public final synthetic q:Ljava/lang/String;

.field public final synthetic r:Lg4/k;

.field public final synthetic s:Lh4/d;

.field public final synthetic t:J


# direct methods
.method public constructor <init>(Lg4/k;Ljava/lang/String;Lg4/k;Lh4/d;JLz3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg4/i;->p:Lg4/k;

    .line 2
    .line 3
    iput-object p2, p0, Lg4/i;->q:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lg4/i;->r:Lg4/k;

    .line 6
    .line 7
    iput-object p4, p0, Lg4/i;->s:Lh4/d;

    .line 8
    .line 9
    iput-wide p5, p0, Lg4/i;->t:J

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p7}, LB3/h;-><init>(ILz3/c;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Lz3/c;)Lz3/c;
    .locals 8

    .line 1
    new-instance v0, Lg4/i;

    .line 2
    .line 3
    iget-object v4, p0, Lg4/i;->s:Lh4/d;

    .line 4
    .line 5
    iget-wide v5, p0, Lg4/i;->t:J

    .line 6
    .line 7
    iget-object v1, p0, Lg4/i;->p:Lg4/k;

    .line 8
    .line 9
    iget-object v2, p0, Lg4/i;->q:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lg4/i;->r:Lg4/k;

    .line 12
    .line 13
    move-object v7, p2

    .line 14
    invoke-direct/range {v0 .. v7}, Lg4/i;-><init>(Lg4/k;Ljava/lang/String;Lg4/k;Lh4/d;JLz3/c;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, Lg4/i;->o:Ljava/lang/Object;

    .line 18
    .line 19
    return-object v0
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Lg4/i;->o:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LU3/t;

    .line 4
    .line 5
    sget-object v1, LA3/a;->k:LA3/a;

    .line 6
    .line 7
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lg4/i;->p:Lg4/k;

    .line 11
    .line 12
    iget-object v1, p1, Lg4/k;->k:Lg4/m;

    .line 13
    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v3, "Now loading "

    .line 17
    .line 18
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v3, p0, Lg4/i;->q:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Lg4/m;->c(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p1, Lg4/k;->q:Lg4/l;

    .line 34
    .line 35
    iget-object v1, v1, Lg4/l;->a:Landroid/media/SoundPool;

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    invoke-virtual {v1, v3, v2}, Landroid/media/SoundPool;->load(Ljava/lang/String;I)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    iget-object v2, p1, Lg4/k;->q:Lg4/l;

    .line 43
    .line 44
    iget-object v2, v2, Lg4/l;->b:Ljava/util/Map;

    .line 45
    .line 46
    new-instance v3, Ljava/lang/Integer;

    .line 47
    .line 48
    invoke-direct {v3, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 49
    .line 50
    .line 51
    iget-object v4, p0, Lg4/i;->r:Lg4/k;

    .line 52
    .line 53
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    new-instance v2, Ljava/lang/Integer;

    .line 57
    .line 58
    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 59
    .line 60
    .line 61
    iput-object v2, p1, Lg4/k;->n:Ljava/lang/Integer;

    .line 62
    .line 63
    iget-object p1, p1, Lg4/k;->k:Lg4/m;

    .line 64
    .line 65
    new-instance v1, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    const-string v2, "time to call load() for "

    .line 68
    .line 69
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, Lg4/i;->s:Lh4/d;

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v2, ": "

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 83
    .line 84
    .line 85
    move-result-wide v2

    .line 86
    iget-wide v4, p0, Lg4/i;->t:J

    .line 87
    .line 88
    sub-long/2addr v2, v4

    .line 89
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v2, " player="

    .line 93
    .line 94
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {p1, v0}, Lg4/m;->c(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 108
    .line 109
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LU3/t;

    .line 2
    .line 3
    check-cast p2, Lz3/c;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lg4/i;->c(Ljava/lang/Object;Lz3/c;)Lz3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lg4/i;

    .line 10
    .line 11
    sget-object p2, Lw3/h;->a:Lw3/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lg4/i;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method
