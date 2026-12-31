.class public final Lp3/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;
.implements Lp3/f;


# instance fields
.field public k:Landroid/content/Context;

.field public l:LC1/i;

.field public final m:Ln1/k;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ln1/k;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lp3/I;->m:Ln1/k;

    .line 10
    .line 11
    return-void
.end method

.method public static final a(Lp3/I;Ljava/lang/String;Ljava/lang/String;LB3/h;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LN/e;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LN/e;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lp3/I;->k:Landroid/content/Context;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-static {p0}, Lp3/J;->a(Landroid/content/Context;)LK/h;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    new-instance v1, Lp3/j;

    .line 16
    .line 17
    invoke-direct {v1, v0, p2, p1}, Lp3/j;-><init>(LN/e;Ljava/lang/String;Lz3/c;)V

    .line 18
    .line 19
    .line 20
    new-instance p2, LN/i;

    .line 21
    .line 22
    invoke-direct {p2, v1, p1}, LN/i;-><init>(Lkotlin/jvm/functions/Function2;Lz3/c;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p0, p2, p3}, LK/h;->a(Lkotlin/jvm/functions/Function2;LB3/h;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object p1, LA3/a;->k:LA3/a;

    .line 30
    .line 31
    if-ne p0, p1, :cond_0

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_0
    sget-object p0, Lw3/h;->a:Lw3/h;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    const-string p0, "context"

    .line 38
    .line 39
    invoke-static {p0}, LK3/i;->g(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1
.end method

.method public static final b(Lp3/I;Ljava/util/List;LB3/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p2, Lp3/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lp3/u;

    .line 7
    .line 8
    iget v1, v0, Lp3/u;->u:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lp3/u;->u:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lp3/u;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lp3/u;-><init>(Lp3/I;LB3/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lp3/u;->s:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, LA3/a;->k:LA3/a;

    .line 28
    .line 29
    iget v2, v0, Lp3/u;->u:I

    .line 30
    .line 31
    const-string v3, "context"

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    const/4 v5, 0x1

    .line 35
    const/4 v6, 0x0

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v5, :cond_2

    .line 39
    .line 40
    if-ne v2, v4, :cond_1

    .line 41
    .line 42
    iget p1, v0, Lp3/u;->r:I

    .line 43
    .line 44
    iget-object v2, v0, Lp3/u;->q:LN/e;

    .line 45
    .line 46
    iget-object v5, v0, Lp3/u;->p:Ljava/util/Iterator;

    .line 47
    .line 48
    iget-object v7, v0, Lp3/u;->o:Ljava/util/Map;

    .line 49
    .line 50
    iget-object v8, v0, Lp3/u;->n:Ljava/util/Set;

    .line 51
    .line 52
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_5

    .line 56
    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    iget-object p1, v0, Lp3/u;->o:Ljava/util/Map;

    .line 66
    .line 67
    iget-object v2, v0, Lp3/u;->n:Ljava/util/Set;

    .line 68
    .line 69
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    invoke-static {p2}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    invoke-static {p1}, Lx3/g;->D(Ljava/util/Collection;)Ljava/util/Set;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    move-object v2, p1

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    move-object v2, v6

    .line 85
    :goto_1
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 86
    .line 87
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 88
    .line 89
    .line 90
    iput-object v2, v0, Lp3/u;->n:Ljava/util/Set;

    .line 91
    .line 92
    iput-object p1, v0, Lp3/u;->o:Ljava/util/Map;

    .line 93
    .line 94
    iput v5, v0, Lp3/u;->u:I

    .line 95
    .line 96
    iget-object p2, p0, Lp3/I;->k:Landroid/content/Context;

    .line 97
    .line 98
    if-eqz p2, :cond_b

    .line 99
    .line 100
    invoke-static {p2}, Lp3/J;->a(Landroid/content/Context;)LK/h;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-interface {p2}, LK/h;->getData()LX3/d;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    new-instance v5, Lg3/n;

    .line 109
    .line 110
    const/16 v7, 0x18

    .line 111
    .line 112
    invoke-direct {v5, v7, p2}, Lg3/n;-><init>(ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-static {v5, v0}, LX3/r;->c(LX3/d;LB3/c;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    if-ne p2, v1, :cond_5

    .line 120
    .line 121
    goto :goto_4

    .line 122
    :cond_5
    :goto_2
    check-cast p2, Ljava/util/Set;

    .line 123
    .line 124
    if-eqz p2, :cond_a

    .line 125
    .line 126
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    const/4 v5, 0x0

    .line 131
    move-object v7, p1

    .line 132
    move-object v8, v2

    .line 133
    move p1, v5

    .line 134
    move-object v5, p2

    .line 135
    :cond_6
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    if-eqz p2, :cond_9

    .line 140
    .line 141
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    move-object v2, p2

    .line 146
    check-cast v2, LN/e;

    .line 147
    .line 148
    iput-object v8, v0, Lp3/u;->n:Ljava/util/Set;

    .line 149
    .line 150
    iput-object v7, v0, Lp3/u;->o:Ljava/util/Map;

    .line 151
    .line 152
    iput-object v5, v0, Lp3/u;->p:Ljava/util/Iterator;

    .line 153
    .line 154
    iput-object v2, v0, Lp3/u;->q:LN/e;

    .line 155
    .line 156
    iput p1, v0, Lp3/u;->r:I

    .line 157
    .line 158
    iput v4, v0, Lp3/u;->u:I

    .line 159
    .line 160
    iget-object p2, p0, Lp3/I;->k:Landroid/content/Context;

    .line 161
    .line 162
    if-eqz p2, :cond_8

    .line 163
    .line 164
    invoke-static {p2}, Lp3/J;->a(Landroid/content/Context;)LK/h;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    invoke-interface {p2}, LK/h;->getData()LX3/d;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    new-instance v9, Lp3/n;

    .line 173
    .line 174
    const/4 v10, 0x3

    .line 175
    invoke-direct {v9, p2, v2, v10}, Lp3/n;-><init>(LX3/d;LN/e;I)V

    .line 176
    .line 177
    .line 178
    invoke-static {v9, v0}, LX3/r;->c(LX3/d;LB3/c;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    if-ne p2, v1, :cond_7

    .line 183
    .line 184
    :goto_4
    return-object v1

    .line 185
    :cond_7
    :goto_5
    iget-object v9, v2, LN/e;->a:Ljava/lang/String;

    .line 186
    .line 187
    invoke-static {v9, p2, v8}, Lp3/J;->b(Ljava/lang/String;Ljava/lang/Object;Ljava/util/Set;)Z

    .line 188
    .line 189
    .line 190
    move-result v9

    .line 191
    if-eqz v9, :cond_6

    .line 192
    .line 193
    iget-object v9, p0, Lp3/I;->m:Ln1/k;

    .line 194
    .line 195
    invoke-static {p2, v9}, Lp3/J;->c(Ljava/lang/Object;Ln1/k;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    if-eqz p2, :cond_6

    .line 200
    .line 201
    iget-object v2, v2, LN/e;->a:Ljava/lang/String;

    .line 202
    .line 203
    invoke-interface {v7, v2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    goto :goto_3

    .line 207
    :cond_8
    invoke-static {v3}, LK3/i;->g(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    throw v6

    .line 211
    :cond_9
    return-object v7

    .line 212
    :cond_a
    return-object p1

    .line 213
    :cond_b
    invoke-static {v3}, LK3/i;->g(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw v6
.end method


# virtual methods
.method public final c(Ljava/lang/String;Lp3/g;)Ljava/lang/Double;
    .locals 2

    .line 1
    new-instance p2, LK3/r;

    .line 2
    .line 3
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lp3/q;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, p0, p2, v1}, Lp3/q;-><init>(Ljava/lang/String;Lp3/I;LK3/r;Lz3/c;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object p1, p2, LK3/r;->k:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, Ljava/lang/Double;

    .line 18
    .line 19
    return-object p1
.end method

.method public final d(Ljava/lang/String;ZLp3/g;)V
    .locals 1

    .line 1
    new-instance p3, Lp3/A;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p3, p1, p0, p2, v0}, Lp3/A;-><init>(Ljava/lang/String;Lp3/I;ZLz3/c;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p3}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final f(Ljava/lang/String;Ljava/lang/String;Lp3/g;)V
    .locals 1

    .line 1
    new-instance p3, Lp3/H;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p3, p0, p1, p2, v0}, Lp3/H;-><init>(Lp3/I;Ljava/lang/String;Ljava/lang/String;Lz3/c;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p3}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final h(Ljava/util/List;Lp3/g;)V
    .locals 1

    .line 1
    new-instance p2, Lp3/i;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p2, p0, p1, v0}, Lp3/i;-><init>(Lp3/I;Ljava/util/List;Lz3/c;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p2}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final i(Ljava/lang/String;Ljava/lang/String;Lp3/g;)V
    .locals 1

    .line 1
    new-instance p3, Lp3/E;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p3, p0, p1, p2, v0}, Lp3/E;-><init>(Lp3/I;Ljava/lang/String;Ljava/lang/String;Lz3/c;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p3}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final j(Ljava/util/List;Lp3/g;)Ljava/util/List;
    .locals 1

    .line 1
    new-instance p2, Lp3/t;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p2, p0, p1, v0}, Lp3/t;-><init>(Lp3/I;Ljava/util/List;Lz3/c;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p2}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lx3/g;->B(Ljava/lang/Iterable;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final k(Ljava/lang/String;Lp3/g;)Ljava/lang/Long;
    .locals 2

    .line 1
    new-instance p2, LK3/r;

    .line 2
    .line 3
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lp3/s;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, p0, p2, v1}, Lp3/s;-><init>(Ljava/lang/String;Lp3/I;LK3/r;Lz3/c;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object p1, p2, LK3/r;->k:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, Ljava/lang/Long;

    .line 18
    .line 19
    return-object p1
.end method

.method public final l(Ljava/lang/String;DLp3/g;)V
    .locals 6

    .line 1
    new-instance v0, Lp3/D;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v2, p0

    .line 5
    move-object v1, p1

    .line 6
    move-wide v3, p2

    .line 7
    invoke-direct/range {v0 .. v5}, Lp3/D;-><init>(Ljava/lang/String;Lp3/I;DLz3/c;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final m(Ljava/lang/String;Lp3/g;)Ljava/util/ArrayList;
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2}, Lp3/I;->q(Ljava/lang/String;Lp3/g;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    const-string p2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!"

    .line 8
    .line 9
    invoke-static {p1, p2}, LT3/o;->i0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_2

    .line 14
    .line 15
    const-string p2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu"

    .line 16
    .line 17
    invoke-static {p1, p2}, LT3/o;->i0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_2

    .line 22
    .line 23
    iget-object p2, p0, Lp3/I;->m:Ln1/k;

    .line 24
    .line 25
    invoke-static {p1, p2}, Lp3/J;->c(Ljava/lang/Object;Ln1/k;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Ljava/util/List;

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    new-instance p2, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    instance-of v1, v0, Ljava/lang/String;

    .line 53
    .line 54
    if-eqz v1, :cond_0

    .line 55
    .line 56
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    return-object p2

    .line 61
    :cond_2
    const/4 p1, 0x0

    .line 62
    return-object p1
.end method

.method public final n(Ljava/lang/String;Lp3/g;)Ljava/lang/Boolean;
    .locals 2

    .line 1
    new-instance p2, LK3/r;

    .line 2
    .line 3
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lp3/o;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, p0, p2, v1}, Lp3/o;-><init>(Ljava/lang/String;Lp3/I;LK3/r;Lz3/c;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object p1, p2, LK3/r;->k:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, Ljava/lang/Boolean;

    .line 18
    .line 19
    return-object p1
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 4

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Ld3/a;->b:Lh3/f;

    .line 7
    .line 8
    const-string v1, "getBinaryMessenger(...)"

    .line 9
    .line 10
    invoke-static {v0, v1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p1, Ld3/a;->a:Landroid/content/Context;

    .line 14
    .line 15
    const-string v2, "getApplicationContext(...)"

    .line 16
    .line 17
    invoke-static {v1, v2}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lp3/I;->k:Landroid/content/Context;

    .line 21
    .line 22
    :try_start_0
    sget-object v2, Lp3/f;->e:Lp3/e;

    .line 23
    .line 24
    const-string v3, "data_store"

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {v0, p0, v3}, Lp3/e;->b(Lh3/f;Lp3/f;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v2, LC1/i;

    .line 33
    .line 34
    iget-object v3, p0, Lp3/I;->m:Ln1/k;

    .line 35
    .line 36
    invoke-direct {v2, v0, v1, v3}, LC1/i;-><init>(Lh3/f;Landroid/content/Context;Ln1/k;)V

    .line 37
    .line 38
    .line 39
    iput-object v2, p0, Lp3/I;->l:LC1/i;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception v0

    .line 43
    const-string v1, "SharedPreferencesPlugin"

    .line 44
    .line 45
    const-string v2, "Received exception while setting up SharedPreferencesPlugin"

    .line 46
    .line 47
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    :goto_0
    new-instance v0, Lp3/a;

    .line 51
    .line 52
    invoke-direct {v0}, Lp3/a;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p1}, Lp3/a;->onAttachedToEngine(Ld3/a;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 2

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Ld3/a;->b:Lh3/f;

    .line 7
    .line 8
    const-string v0, "getBinaryMessenger(...)"

    .line 9
    .line 10
    invoke-static {p1, v0}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lp3/f;->e:Lp3/e;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    const-string v1, "data_store"

    .line 20
    .line 21
    invoke-static {p1, v0, v1}, Lp3/e;->b(Lh3/f;Lp3/f;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lp3/I;->l:LC1/i;

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    iget-object p1, p1, LC1/i;->l:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p1, Lh3/f;

    .line 31
    .line 32
    const-string v1, "shared_preferences"

    .line 33
    .line 34
    invoke-static {p1, v0, v1}, Lp3/e;->b(Lh3/f;Lp3/f;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    iput-object v0, p0, Lp3/I;->l:LC1/i;

    .line 38
    .line 39
    return-void
.end method

.method public final q(Ljava/lang/String;Lp3/g;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance p2, LK3/r;

    .line 2
    .line 3
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lp3/w;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, p0, p2, v1}, Lp3/w;-><init>(Ljava/lang/String;Lp3/I;LK3/r;Lz3/c;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object p1, p2, LK3/r;->k:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, Ljava/lang/String;

    .line 18
    .line 19
    return-object p1
.end method

.method public final t(Ljava/util/List;Lp3/g;)Ljava/util/Map;
    .locals 1

    .line 1
    new-instance p2, Lp3/k;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p2, p0, p1, v0}, Lp3/k;-><init>(Lp3/I;Ljava/util/List;Lz3/c;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p2}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/util/Map;

    .line 12
    .line 13
    return-object p1
.end method

.method public final u(Ljava/lang/String;JLp3/g;)V
    .locals 6

    .line 1
    new-instance v0, Lp3/G;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v2, p0

    .line 5
    move-object v1, p1

    .line 6
    move-wide v3, p2

    .line 7
    invoke-direct/range {v0 .. v5}, Lp3/G;-><init>(Ljava/lang/String;Lp3/I;JLz3/c;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final v(Ljava/lang/String;Lp3/g;)Lp3/M;
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Lp3/I;->q(Ljava/lang/String;Lp3/g;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 p2, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    const-string v0, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!"

    .line 9
    .line 10
    invoke-static {p1, v0}, LT3/o;->i0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    new-instance p2, Lp3/M;

    .line 17
    .line 18
    sget-object v0, Lp3/K;->n:Lp3/K;

    .line 19
    .line 20
    invoke-direct {p2, p1, v0}, Lp3/M;-><init>(Ljava/lang/String;Lp3/K;)V

    .line 21
    .line 22
    .line 23
    return-object p2

    .line 24
    :cond_0
    const-string v0, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu"

    .line 25
    .line 26
    invoke-static {p1, v0}, LT3/o;->i0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    new-instance p1, Lp3/M;

    .line 33
    .line 34
    sget-object v0, Lp3/K;->m:Lp3/K;

    .line 35
    .line 36
    invoke-direct {p1, p2, v0}, Lp3/M;-><init>(Ljava/lang/String;Lp3/K;)V

    .line 37
    .line 38
    .line 39
    return-object p1

    .line 40
    :cond_1
    new-instance p1, Lp3/M;

    .line 41
    .line 42
    sget-object v0, Lp3/K;->o:Lp3/K;

    .line 43
    .line 44
    invoke-direct {p1, p2, v0}, Lp3/M;-><init>(Ljava/lang/String;Lp3/K;)V

    .line 45
    .line 46
    .line 47
    return-object p1

    .line 48
    :cond_2
    return-object p2
.end method

.method public final w(Ljava/lang/String;Ljava/util/List;Lp3/g;)V
    .locals 1

    .line 1
    iget-object p3, p0, Lp3/I;->m:Ln1/k;

    .line 2
    .line 3
    invoke-virtual {p3, p2}, Ln1/k;->c(Ljava/util/List;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const-string p3, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu"

    .line 8
    .line 9
    invoke-virtual {p3, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    new-instance p3, Lp3/B;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-direct {p3, p0, p1, p2, v0}, Lp3/B;-><init>(Lp3/I;Ljava/lang/String;Ljava/lang/String;Lz3/c;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p3}, LU3/v;->j(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    return-void
.end method
