.class public abstract Lr3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LU/L;


# instance fields
.field public a:Z

.field public final b:Lb0/o;

.field public final c:Lr3/x;


# direct methods
.method public constructor <init>(Lb0/o;Lr3/x;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lr3/h;->a:Z

    .line 6
    .line 7
    iput-object p1, p0, Lr3/h;->b:Lb0/o;

    .line 8
    .line 9
    iput-object p2, p0, Lr3/h;->c:Lr3/x;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final F(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr3/h;->c:Lr3/x;

    .line 2
    .line 3
    iget-object v0, v0, Lr3/x;->a:Ln0/n;

    .line 4
    .line 5
    new-instance v1, Lr3/k;

    .line 6
    .line 7
    invoke-direct {v1, p1}, Lr3/k;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iget-object p1, v0, Ln0/n;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ln0/n;->c()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public abstract e()V
.end method

.method public final m(LU/a0;)V
    .locals 8

    .line 1
    iget-object p1, p1, LU/a0;->a:Lv2/I;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lv2/I;->l(I)Lv2/G;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    move v1, v0

    .line 9
    :goto_0
    invoke-virtual {p1}, Lv2/G;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_3

    .line 14
    .line 15
    invoke-virtual {p1}, Lv2/G;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, LU/Z;

    .line 20
    .line 21
    iget-object v3, v2, LU/Z;->b:LU/U;

    .line 22
    .line 23
    iget-object v4, v2, LU/Z;->e:[Z

    .line 24
    .line 25
    iget v3, v3, LU/U;->c:I

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    if-ne v3, v5, :cond_2

    .line 29
    .line 30
    array-length v3, v4

    .line 31
    move v6, v0

    .line 32
    :goto_1
    if-ge v6, v3, :cond_2

    .line 33
    .line 34
    aget-boolean v7, v4, v6

    .line 35
    .line 36
    if-ne v7, v5, :cond_1

    .line 37
    .line 38
    move v3, v0

    .line 39
    :goto_2
    iget v5, v2, LU/Z;->a:I

    .line 40
    .line 41
    if-ge v3, v5, :cond_2

    .line 42
    .line 43
    aget-boolean v5, v4, v3

    .line 44
    .line 45
    if-eqz v5, :cond_0

    .line 46
    .line 47
    new-instance p1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, "_"

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_3

    .line 68
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    const/4 p1, 0x0

    .line 78
    :goto_3
    iget-object v0, p0, Lr3/h;->c:Lr3/x;

    .line 79
    .line 80
    iget-object v0, v0, Lr3/x;->a:Ln0/n;

    .line 81
    .line 82
    new-instance v1, Lr3/d;

    .line 83
    .line 84
    invoke-direct {v1, p1}, Lr3/d;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, v0, Ln0/n;->l:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast p1, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ln0/n;->c()V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public final r(LU/I;)V
    .locals 4

    .line 1
    iget v0, p1, LU/I;->k:I

    .line 2
    .line 3
    const/16 v1, 0x3ea

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lr3/h;->b:Lb0/o;

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, LF0/e;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-object v1, v0

    .line 16
    check-cast v1, Lb0/E;

    .line 17
    .line 18
    invoke-virtual {v1}, Lb0/E;->o()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v2, v3, v1}, LF0/e;->i(JI)V

    .line 28
    .line 29
    .line 30
    check-cast p1, Lb0/E;

    .line 31
    .line 32
    invoke-virtual {p1}, Lb0/E;->D()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v1, "Video player had error "

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object v0, p0, Lr3/h;->c:Lr3/x;

    .line 51
    .line 52
    iget-object v0, v0, Lr3/x;->a:Ln0/n;

    .line 53
    .line 54
    new-instance v1, Lr3/u;

    .line 55
    .line 56
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, v1, Lr3/u;->a:Ljava/lang/String;

    .line 60
    .line 61
    iget-object p1, v0, Ln0/n;->l:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p1, Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ln0/n;->c()V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final u(I)V
    .locals 3

    .line 1
    sget-object v0, Lr3/o;->q:Lr3/o;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq p1, v1, :cond_3

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq p1, v2, :cond_2

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    if-eq p1, v2, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq p1, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v0, Lr3/o;->p:Lr3/o;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    sget-object v0, Lr3/o;->o:Lr3/o;

    .line 20
    .line 21
    iget-boolean p1, p0, Lr3/h;->a:Z

    .line 22
    .line 23
    if-nez p1, :cond_4

    .line 24
    .line 25
    iput-boolean v1, p0, Lr3/h;->a:Z

    .line 26
    .line 27
    invoke-virtual {p0}, Lr3/h;->e()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    sget-object v0, Lr3/o;->n:Lr3/o;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    sget-object v0, Lr3/o;->m:Lr3/o;

    .line 35
    .line 36
    :cond_4
    :goto_0
    iget-object p1, p0, Lr3/h;->c:Lr3/x;

    .line 37
    .line 38
    iget-object p1, p1, Lr3/x;->a:Ln0/n;

    .line 39
    .line 40
    new-instance v1, Lr3/t;

    .line 41
    .line 42
    invoke-direct {v1, v0}, Lr3/t;-><init>(Lr3/o;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p1, Ln0/n;->l:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ln0/n;->c()V

    .line 53
    .line 54
    .line 55
    return-void
.end method
