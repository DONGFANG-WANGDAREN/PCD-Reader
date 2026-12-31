.class public final LT3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements LL3/a;


# instance fields
.field public k:I

.field public l:I

.field public m:I

.field public n:LQ3/c;

.field public o:I

.field public final synthetic p:LT3/c;


# direct methods
.method public constructor <init>(LT3/c;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT3/b;->p:LT3/c;

    .line 5
    .line 6
    const/4 v0, -0x1

    .line 7
    iput v0, p0, LT3/b;->k:I

    .line 8
    .line 9
    iget-object p1, p1, LT3/c;->a:Ljava/lang/CharSequence;

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-ltz p1, :cond_1

    .line 16
    .line 17
    if-gez p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput p1, p0, LT3/b;->l:I

    .line 22
    .line 23
    iput p1, p0, LT3/b;->m:I

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    const-string v1, "Cannot coerce value to an empty range: maximum "

    .line 29
    .line 30
    const-string v2, " is less than minimum 0."

    .line 31
    .line 32
    invoke-static {v1, p1, v2}, LA2/j;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0
.end method


# virtual methods
.method public final a()V
    .locals 8

    .line 1
    iget-object v0, p0, LT3/b;->p:LT3/c;

    .line 2
    .line 3
    iget-object v1, v0, LT3/c;->a:Ljava/lang/CharSequence;

    .line 4
    .line 5
    iget v2, p0, LT3/b;->m:I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-gez v2, :cond_0

    .line 9
    .line 10
    iput v3, p0, LT3/b;->k:I

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, LT3/b;->n:LQ3/c;

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget v4, v0, LT3/c;->b:I

    .line 17
    .line 18
    const/4 v5, -0x1

    .line 19
    const/4 v6, 0x1

    .line 20
    if-lez v4, :cond_1

    .line 21
    .line 22
    iget v7, p0, LT3/b;->o:I

    .line 23
    .line 24
    add-int/2addr v7, v6

    .line 25
    iput v7, p0, LT3/b;->o:I

    .line 26
    .line 27
    if-ge v7, v4, :cond_2

    .line 28
    .line 29
    :cond_1
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-le v2, v4, :cond_3

    .line 34
    .line 35
    :cond_2
    new-instance v0, LQ3/c;

    .line 36
    .line 37
    iget v2, p0, LT3/b;->l:I

    .line 38
    .line 39
    invoke-static {v1}, LT3/o;->V(Ljava/lang/CharSequence;)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-direct {v0, v2, v1, v6}, LQ3/a;-><init>(III)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, LT3/b;->n:LQ3/c;

    .line 47
    .line 48
    iput v5, p0, LT3/b;->m:I

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iget-object v0, v0, LT3/c;->c:Lkotlin/jvm/functions/Function2;

    .line 52
    .line 53
    iget v2, p0, LT3/b;->m:I

    .line 54
    .line 55
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-interface {v0, v1, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lw3/c;

    .line 64
    .line 65
    if-nez v0, :cond_4

    .line 66
    .line 67
    new-instance v0, LQ3/c;

    .line 68
    .line 69
    iget v2, p0, LT3/b;->l:I

    .line 70
    .line 71
    invoke-static {v1}, LT3/o;->V(Ljava/lang/CharSequence;)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-direct {v0, v2, v1, v6}, LQ3/a;-><init>(III)V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, LT3/b;->n:LQ3/c;

    .line 79
    .line 80
    iput v5, p0, LT3/b;->m:I

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    iget-object v1, v0, Lw3/c;->k:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v1, Ljava/lang/Number;

    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    iget-object v0, v0, Lw3/c;->l:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v0, Ljava/lang/Number;

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    iget v2, p0, LT3/b;->l:I

    .line 100
    .line 101
    const/high16 v4, -0x80000000

    .line 102
    .line 103
    if-gt v1, v4, :cond_5

    .line 104
    .line 105
    sget-object v2, LQ3/c;->n:LQ3/c;

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_5
    new-instance v4, LQ3/c;

    .line 109
    .line 110
    add-int/lit8 v5, v1, -0x1

    .line 111
    .line 112
    invoke-direct {v4, v2, v5, v6}, LQ3/a;-><init>(III)V

    .line 113
    .line 114
    .line 115
    move-object v2, v4

    .line 116
    :goto_0
    iput-object v2, p0, LT3/b;->n:LQ3/c;

    .line 117
    .line 118
    add-int/2addr v1, v0

    .line 119
    iput v1, p0, LT3/b;->l:I

    .line 120
    .line 121
    if-nez v0, :cond_6

    .line 122
    .line 123
    move v3, v6

    .line 124
    :cond_6
    add-int/2addr v1, v3

    .line 125
    iput v1, p0, LT3/b;->m:I

    .line 126
    .line 127
    :goto_1
    iput v6, p0, LT3/b;->k:I

    .line 128
    .line 129
    return-void
.end method

.method public final hasNext()Z
    .locals 2

    .line 1
    iget v0, p0, LT3/b;->k:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, LT3/b;->a()V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget v0, p0, LT3/b;->k:I

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    return v1

    .line 15
    :cond_1
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LT3/b;->k:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, LT3/b;->a()V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget v0, p0, LT3/b;->k:I

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, LT3/b;->n:LQ3/c;

    .line 14
    .line 15
    const-string v2, "null cannot be cast to non-null type kotlin.ranges.IntRange"

    .line 16
    .line 17
    invoke-static {v0, v2}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    iput-object v2, p0, LT3/b;->n:LQ3/c;

    .line 22
    .line 23
    iput v1, p0, LT3/b;->k:I

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 29
    .line 30
    .line 31
    throw v0
.end method

.method public final remove()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Operation is not supported for read-only collection"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
