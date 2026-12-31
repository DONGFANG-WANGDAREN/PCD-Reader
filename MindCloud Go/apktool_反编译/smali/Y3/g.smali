.class public final LY3/g;
.super LY3/e;
.source "SourceFile"


# instance fields
.field public final n:LX3/d;


# direct methods
.method public constructor <init>(LX3/d;Lz3/h;ILW3/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p3, p4}, LY3/e;-><init>(Lz3/h;ILW3/a;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY3/g;->n:LX3/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LW3/q;Lz3/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, LY3/o;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LY3/o;-><init>(LW3/q;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LY3/g;->n:LX3/d;

    .line 7
    .line 8
    invoke-interface {p1, v0, p2}, LX3/d;->o(LX3/e;Lz3/c;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget-object p2, LA3/a;->k:LA3/a;

    .line 13
    .line 14
    sget-object v0, Lw3/h;->a:Lw3/h;

    .line 15
    .line 16
    if-ne p1, p2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p1, v0

    .line 20
    :goto_0
    if-ne p1, p2, :cond_1

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    return-object v0
.end method

.method public final o(LX3/e;Lz3/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, LY3/e;->l:I

    .line 2
    .line 3
    const/4 v1, -0x3

    .line 4
    sget-object v2, Lw3/h;->a:Lw3/h;

    .line 5
    .line 6
    if-ne v0, v1, :cond_4

    .line 7
    .line 8
    invoke-interface {p2}, Lz3/c;->getContext()Lz3/h;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 13
    .line 14
    new-instance v3, LU3/p;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-direct {v3, v4}, LU3/p;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iget-object v4, p0, LY3/e;->k:Lz3/h;

    .line 21
    .line 22
    invoke-interface {v4, v1, v3}, Lz3/h;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    invoke-interface {v0, v4}, Lz3/h;->l(Lz3/h;)Lz3/h;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v1, 0x0

    .line 40
    invoke-static {v0, v4, v1}, LU3/v;->b(Lz3/h;Lz3/h;Z)Lz3/h;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    :goto_0
    invoke-static {v1, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, LY3/g;->n:LX3/d;

    .line 51
    .line 52
    invoke-interface {v0, p1, p2}, LX3/d;->o(LX3/e;Lz3/c;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    sget-object p2, LA3/a;->k:LA3/a;

    .line 57
    .line 58
    if-ne p1, p2, :cond_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    move-object p1, v2

    .line 62
    :goto_1
    if-ne p1, p2, :cond_5

    .line 63
    .line 64
    return-object p1

    .line 65
    :cond_2
    sget-object v3, Lz3/d;->k:Lz3/d;

    .line 66
    .line 67
    invoke-interface {v1, v3}, Lz3/h;->c(Lz3/g;)Lz3/f;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-interface {v0, v3}, Lz3/h;->c(Lz3/g;)Lz3/f;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v4, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    invoke-interface {p2}, Lz3/c;->getContext()Lz3/h;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    instance-of v3, p1, LY3/o;

    .line 86
    .line 87
    if-nez v3, :cond_3

    .line 88
    .line 89
    new-instance v3, LX3/l;

    .line 90
    .line 91
    invoke-direct {v3, p1, v0}, LX3/l;-><init>(LX3/e;Lz3/h;)V

    .line 92
    .line 93
    .line 94
    move-object p1, v3

    .line 95
    :cond_3
    new-instance v0, LY3/f;

    .line 96
    .line 97
    const/4 v3, 0x0

    .line 98
    invoke-direct {v0, p0, v3}, LY3/f;-><init>(LY3/g;Lz3/c;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v1}, LZ3/a;->k(Lz3/h;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-static {v1, p1, v3, v0, p2}, LY3/k;->b(Lz3/h;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lz3/c;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    sget-object p2, LA3/a;->k:LA3/a;

    .line 110
    .line 111
    if-ne p1, p2, :cond_5

    .line 112
    .line 113
    return-object p1

    .line 114
    :cond_4
    invoke-super {p0, p1, p2}, LY3/e;->o(LX3/e;Lz3/c;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    sget-object p2, LA3/a;->k:LA3/a;

    .line 119
    .line 120
    if-ne p1, p2, :cond_5

    .line 121
    .line 122
    return-object p1

    .line 123
    :cond_5
    return-object v2
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LY3/g;->n:LX3/d;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, " -> "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-super {p0}, LY3/e;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method
