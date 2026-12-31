.class public abstract LY3/k;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LY/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LY/a;

    .line 2
    .line 3
    const-string v1, "NULL"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v0, v1, v2}, LY/a;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LY3/k;->a:LY/a;

    .line 10
    .line 11
    return-void
.end method

.method public static a(LX3/c;LV3/c;ILW3/a;I)LX3/d;
    .locals 4

    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lz3/i;->k:Lz3/i;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 v0, p4, 0x2

    .line 8
    .line 9
    const/4 v1, -0x3

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move p2, v1

    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    sget-object p3, LW3/a;->k:LW3/a;

    .line 18
    .line 19
    :cond_2
    iget-object p4, p0, LY3/e;->m:LW3/a;

    .line 20
    .line 21
    iget v0, p0, LY3/e;->l:I

    .line 22
    .line 23
    iget-object v2, p0, LY3/e;->k:Lz3/h;

    .line 24
    .line 25
    invoke-interface {p1, v2}, Lz3/h;->l(Lz3/h;)Lz3/h;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    sget-object v3, LW3/a;->k:LW3/a;

    .line 30
    .line 31
    if-eq p3, v3, :cond_3

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_3
    if-ne v0, v1, :cond_4

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_4
    if-ne p2, v1, :cond_5

    .line 38
    .line 39
    :goto_0
    move p2, v0

    .line 40
    goto :goto_1

    .line 41
    :cond_5
    const/4 p3, -0x2

    .line 42
    if-ne v0, p3, :cond_6

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_6
    if-ne p2, p3, :cond_7

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_7
    add-int/2addr p2, v0

    .line 49
    if-ltz p2, :cond_8

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_8
    const p2, 0x7fffffff

    .line 53
    .line 54
    .line 55
    :goto_1
    move-object p3, p4

    .line 56
    :goto_2
    invoke-static {p1, v2}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_9

    .line 61
    .line 62
    if-ne p2, v0, :cond_9

    .line 63
    .line 64
    if-ne p3, p4, :cond_9

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_9
    new-instance p4, LX3/c;

    .line 68
    .line 69
    iget-object p0, p0, LX3/c;->o:Lz1/j;

    .line 70
    .line 71
    invoke-direct {p4, p0, p1, p2, p3}, LX3/c;-><init>(Lz1/j;Lz3/h;ILW3/a;)V

    .line 72
    .line 73
    .line 74
    return-object p4
.end method

.method public static final b(Lz3/h;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lz3/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {p0, p2}, LZ3/a;->l(Lz3/h;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    :try_start_0
    new-instance v0, LY3/p;

    .line 6
    .line 7
    invoke-direct {v0, p4, p0}, LY3/p;-><init>(Lz3/c;Lz3/h;)V

    .line 8
    .line 9
    .line 10
    if-nez p3, :cond_0

    .line 11
    .line 12
    invoke-static {p3, p1, v0}, La/a;->k0(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lz3/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v1, 0x2

    .line 20
    invoke-static {v1, p3}, LK3/u;->a(ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p3, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    :goto_0
    invoke-static {p0, p2}, LZ3/a;->g(Lz3/h;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget-object p0, LA3/a;->k:LA3/a;

    .line 31
    .line 32
    if-ne p1, p0, :cond_1

    .line 33
    .line 34
    const-string p0, "frame"

    .line 35
    .line 36
    invoke-static {p4, p0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-object p1

    .line 40
    :goto_1
    invoke-static {p0, p2}, LZ3/a;->g(Lz3/h;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    throw p1
.end method
