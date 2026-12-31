.class public final Lio/flutter/plugin/editing/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/flutter/plugin/editing/a;


# instance fields
.field public final synthetic a:Lio/flutter/plugin/editing/k;


# direct methods
.method public synthetic constructor <init>(Lio/flutter/plugin/editing/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/flutter/plugin/editing/j;->a:Lio/flutter/plugin/editing/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ILg3/o;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/editing/j;->a:Lio/flutter/plugin/editing/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/flutter/plugin/editing/k;->d()V

    .line 4
    .line 5
    .line 6
    iput-object p2, v0, Lio/flutter/plugin/editing/k;->f:Lg3/o;

    .line 7
    .line 8
    new-instance v1, LE/n;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    const/4 v3, 0x6

    .line 12
    invoke-direct {v1, v2, p1, v3}, LE/n;-><init>(III)V

    .line 13
    .line 14
    .line 15
    iput-object v1, v0, Lio/flutter/plugin/editing/k;->e:LE/n;

    .line 16
    .line 17
    iget-object p1, v0, Lio/flutter/plugin/editing/k;->h:Lio/flutter/plugin/editing/f;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lio/flutter/plugin/editing/f;->e(Lio/flutter/plugin/editing/e;)V

    .line 20
    .line 21
    .line 22
    new-instance p1, Lio/flutter/plugin/editing/f;

    .line 23
    .line 24
    iget-object v1, p2, Lg3/o;->j:LB2/b;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    iget-object v1, v1, LB2/b;->n:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, Lg3/q;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v1, v2

    .line 35
    :goto_0
    iget-object v3, v0, Lio/flutter/plugin/editing/k;->a:Landroid/view/View;

    .line 36
    .line 37
    invoke-direct {p1, v1, v3}, Lio/flutter/plugin/editing/f;-><init>(Lg3/q;Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, v0, Lio/flutter/plugin/editing/k;->h:Lio/flutter/plugin/editing/f;

    .line 41
    .line 42
    invoke-virtual {v0, p2}, Lio/flutter/plugin/editing/k;->e(Lg3/o;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    iput-boolean p1, v0, Lio/flutter/plugin/editing/k;->i:Z

    .line 47
    .line 48
    iget-object p1, v0, Lio/flutter/plugin/editing/k;->e:LE/n;

    .line 49
    .line 50
    iget p1, p1, LE/n;->b:I

    .line 51
    .line 52
    const/4 p2, 0x3

    .line 53
    if-ne p1, p2, :cond_1

    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    iput-boolean p1, v0, Lio/flutter/plugin/editing/k;->p:Z

    .line 57
    .line 58
    :cond_1
    iput-object v2, v0, Lio/flutter/plugin/editing/k;->m:Landroid/graphics/Rect;

    .line 59
    .line 60
    iget-object p1, v0, Lio/flutter/plugin/editing/k;->h:Lio/flutter/plugin/editing/f;

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Lio/flutter/plugin/editing/f;->a(Lio/flutter/plugin/editing/e;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public b(DD[D)V
    .locals 17

    .line 1
    move-wide/from16 v0, p1

    .line 2
    .line 3
    move-wide/from16 v2, p3

    .line 4
    .line 5
    move-object/from16 v4, p5

    .line 6
    .line 7
    const/4 v5, 0x4

    .line 8
    new-array v5, v5, [D

    .line 9
    .line 10
    const/4 v6, 0x3

    .line 11
    aget-wide v7, v4, v6

    .line 12
    .line 13
    const-wide/16 v9, 0x0

    .line 14
    .line 15
    cmpl-double v7, v7, v9

    .line 16
    .line 17
    const/16 v8, 0xf

    .line 18
    .line 19
    const/4 v11, 0x0

    .line 20
    const/4 v12, 0x1

    .line 21
    if-nez v7, :cond_0

    .line 22
    .line 23
    const/4 v7, 0x7

    .line 24
    aget-wide v13, v4, v7

    .line 25
    .line 26
    cmpl-double v7, v13, v9

    .line 27
    .line 28
    if-nez v7, :cond_0

    .line 29
    .line 30
    aget-wide v13, v4, v8

    .line 31
    .line 32
    const-wide/high16 v15, 0x3ff0000000000000L    # 1.0

    .line 33
    .line 34
    cmpl-double v7, v13, v15

    .line 35
    .line 36
    if-nez v7, :cond_0

    .line 37
    .line 38
    move v7, v12

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move v7, v11

    .line 41
    :goto_0
    const/16 v13, 0xc

    .line 42
    .line 43
    aget-wide v13, v4, v13

    .line 44
    .line 45
    aget-wide v15, v4, v8

    .line 46
    .line 47
    div-double/2addr v13, v15

    .line 48
    aput-wide v13, v5, v12

    .line 49
    .line 50
    aput-wide v13, v5, v11

    .line 51
    .line 52
    const/16 v8, 0xd

    .line 53
    .line 54
    aget-wide v13, v4, v8

    .line 55
    .line 56
    div-double/2addr v13, v15

    .line 57
    aput-wide v13, v5, v6

    .line 58
    .line 59
    const/4 v8, 0x2

    .line 60
    aput-wide v13, v5, v8

    .line 61
    .line 62
    new-instance v13, Lh0/f;

    .line 63
    .line 64
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-boolean v7, v13, Lh0/f;->k:Z

    .line 68
    .line 69
    iput-object v4, v13, Lh0/f;->l:Ljava/lang/Object;

    .line 70
    .line 71
    iput-object v5, v13, Lh0/f;->m:Ljava/lang/Object;

    .line 72
    .line 73
    invoke-virtual {v13, v0, v1, v9, v10}, Lh0/f;->c(DD)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v13, v0, v1, v2, v3}, Lh0/f;->c(DD)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v13, v9, v10, v2, v3}, Lh0/f;->c(DD)V

    .line 80
    .line 81
    .line 82
    move-object/from16 v0, p0

    .line 83
    .line 84
    iget-object v1, v0, Lio/flutter/plugin/editing/j;->a:Lio/flutter/plugin/editing/k;

    .line 85
    .line 86
    iget-object v2, v1, Lio/flutter/plugin/editing/k;->a:Landroid/view/View;

    .line 87
    .line 88
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 101
    .line 102
    new-instance v3, Landroid/graphics/Rect;

    .line 103
    .line 104
    aget-wide v9, v5, v11

    .line 105
    .line 106
    float-to-double v13, v2

    .line 107
    mul-double/2addr v9, v13

    .line 108
    double-to-int v2, v9

    .line 109
    aget-wide v7, v5, v8

    .line 110
    .line 111
    mul-double/2addr v7, v13

    .line 112
    double-to-int v4, v7

    .line 113
    aget-wide v7, v5, v12

    .line 114
    .line 115
    mul-double/2addr v7, v13

    .line 116
    invoke-static {v7, v8}, Ljava/lang/Math;->ceil(D)D

    .line 117
    .line 118
    .line 119
    move-result-wide v7

    .line 120
    double-to-int v7, v7

    .line 121
    aget-wide v8, v5, v6

    .line 122
    .line 123
    mul-double/2addr v8, v13

    .line 124
    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    .line 125
    .line 126
    .line 127
    move-result-wide v5

    .line 128
    double-to-int v5, v5

    .line 129
    invoke-direct {v3, v2, v4, v7, v5}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 130
    .line 131
    .line 132
    iput-object v3, v1, Lio/flutter/plugin/editing/k;->m:Landroid/graphics/Rect;

    .line 133
    .line 134
    return-void
.end method

.method public c(Lg3/q;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/editing/j;->a:Lio/flutter/plugin/editing/k;

    .line 2
    .line 3
    iget-object v1, v0, Lio/flutter/plugin/editing/k;->a:Landroid/view/View;

    .line 4
    .line 5
    iget-boolean v2, v0, Lio/flutter/plugin/editing/k;->i:Z

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_3

    .line 9
    .line 10
    iget-object v2, v0, Lio/flutter/plugin/editing/k;->o:Lg3/q;

    .line 11
    .line 12
    if-eqz v2, :cond_3

    .line 13
    .line 14
    iget v4, v2, Lg3/q;->d:I

    .line 15
    .line 16
    if-ltz v4, :cond_3

    .line 17
    .line 18
    iget v5, v2, Lg3/q;->e:I

    .line 19
    .line 20
    if-le v5, v4, :cond_3

    .line 21
    .line 22
    sub-int/2addr v5, v4

    .line 23
    iget v6, p1, Lg3/q;->e:I

    .line 24
    .line 25
    iget v7, p1, Lg3/q;->d:I

    .line 26
    .line 27
    sub-int/2addr v6, v7

    .line 28
    const/4 v8, 0x1

    .line 29
    if-eq v5, v6, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    move v6, v3

    .line 33
    :goto_0
    if-ge v6, v5, :cond_2

    .line 34
    .line 35
    iget-object v9, v2, Lg3/q;->a:Ljava/lang/String;

    .line 36
    .line 37
    add-int v10, v6, v4

    .line 38
    .line 39
    invoke-virtual {v9, v10}, Ljava/lang/String;->charAt(I)C

    .line 40
    .line 41
    .line 42
    move-result v9

    .line 43
    iget-object v10, p1, Lg3/q;->a:Ljava/lang/String;

    .line 44
    .line 45
    add-int v11, v6, v7

    .line 46
    .line 47
    invoke-virtual {v10, v11}, Ljava/lang/String;->charAt(I)C

    .line 48
    .line 49
    .line 50
    move-result v10

    .line 51
    if-eq v9, v10, :cond_1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    move v8, v3

    .line 58
    :goto_1
    iput-boolean v8, v0, Lio/flutter/plugin/editing/k;->i:Z

    .line 59
    .line 60
    :cond_3
    iput-object p1, v0, Lio/flutter/plugin/editing/k;->o:Lg3/q;

    .line 61
    .line 62
    iget-object v2, v0, Lio/flutter/plugin/editing/k;->h:Lio/flutter/plugin/editing/f;

    .line 63
    .line 64
    invoke-virtual {v2, p1}, Lio/flutter/plugin/editing/f;->f(Lg3/q;)V

    .line 65
    .line 66
    .line 67
    iget-boolean p1, v0, Lio/flutter/plugin/editing/k;->i:Z

    .line 68
    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    iget-object p1, v0, Lio/flutter/plugin/editing/k;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 72
    .line 73
    invoke-virtual {p1, v1}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 74
    .line 75
    .line 76
    iput-boolean v3, v0, Lio/flutter/plugin/editing/k;->i:Z

    .line 77
    .line 78
    :cond_4
    return-void
.end method
