.class public final LM/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN3/a;


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public final b:LU3/t;

.field public final c:Ljava/lang/Object;

.field public volatile d:LN/d;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;LU3/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM/b;->a:Lkotlin/jvm/functions/Function1;

    .line 5
    .line 6
    iput-object p2, p0, LM/b;->b:LU3/t;

    .line 7
    .line 8
    new-instance p1, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LM/b;->c:Ljava/lang/Object;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final getValue(Ljava/lang/Object;LR3/d;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Landroid/content/Context;

    .line 2
    .line 3
    const-string v0, "thisRef"

    .line 4
    .line 5
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "property"

    .line 9
    .line 10
    invoke-static {p2, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p0, LM/b;->d:LN/d;

    .line 14
    .line 15
    if-nez p2, :cond_1

    .line 16
    .line 17
    iget-object p2, p0, LM/b;->c:Ljava/lang/Object;

    .line 18
    .line 19
    monitor-enter p2

    .line 20
    :try_start_0
    iget-object v0, p0, LM/b;->d:LN/d;

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object v0, p0, LM/b;->a:Lkotlin/jvm/functions/Function1;

    .line 29
    .line 30
    const-string v1, "applicationContext"

    .line 31
    .line 32
    invoke-static {p1, v1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Ljava/util/List;

    .line 40
    .line 41
    iget-object v1, p0, LM/b;->b:LU3/t;

    .line 42
    .line 43
    new-instance v2, LK/T;

    .line 44
    .line 45
    invoke-direct {v2, p1, p0}, LK/T;-><init>(Landroid/content/Context;LM/b;)V

    .line 46
    .line 47
    .line 48
    const-string p1, "migrations"

    .line 49
    .line 50
    invoke-static {v0, p1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance p1, LK/U;

    .line 54
    .line 55
    new-instance v3, LK/T;

    .line 56
    .line 57
    const/4 v4, 0x2

    .line 58
    invoke-direct {v3, v4, v2}, LK/T;-><init>(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-direct {p1, v3}, LK/U;-><init>(LK/T;)V

    .line 62
    .line 63
    .line 64
    new-instance v2, LN/d;

    .line 65
    .line 66
    new-instance v3, Lb2/g;

    .line 67
    .line 68
    const/4 v4, 0x5

    .line 69
    invoke-direct {v3, v4}, Lb2/g;-><init>(I)V

    .line 70
    .line 71
    .line 72
    new-instance v4, LK/d;

    .line 73
    .line 74
    const/4 v5, 0x0

    .line 75
    invoke-direct {v4, v0, v5}, LK/d;-><init>(Ljava/util/List;Lz3/c;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v4}, Lv3/d;->h(Ljava/lang/Object;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v4, LK/O;

    .line 83
    .line 84
    invoke-direct {v4, p1, v0, v3, v1}, LK/O;-><init>(LK/U;Ljava/util/List;Lb2/g;LU3/t;)V

    .line 85
    .line 86
    .line 87
    invoke-direct {v2, v4}, LN/d;-><init>(LK/h;)V

    .line 88
    .line 89
    .line 90
    new-instance p1, LN/d;

    .line 91
    .line 92
    invoke-direct {p1, v2}, LN/d;-><init>(LK/h;)V

    .line 93
    .line 94
    .line 95
    iput-object p1, p0, LM/b;->d:LN/d;

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :catchall_0
    move-exception p1

    .line 99
    goto :goto_1

    .line 100
    :cond_0
    :goto_0
    iget-object p1, p0, LM/b;->d:LN/d;

    .line 101
    .line 102
    invoke-static {p1}, LK3/i;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    .line 104
    .line 105
    monitor-exit p2

    .line 106
    return-object p1

    .line 107
    :goto_1
    monitor-exit p2

    .line 108
    throw p1

    .line 109
    :cond_1
    return-object p2
.end method
