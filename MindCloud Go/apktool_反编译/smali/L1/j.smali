.class public final LL1/j;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:J

.field public final c:J

.field public final d:Z


# direct methods
.method public constructor <init>(IJJZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LL1/j;->a:I

    .line 5
    .line 6
    iput-wide p2, p0, LL1/j;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, LL1/j;->c:J

    .line 9
    .line 10
    iput-boolean p6, p0, LL1/j;->d:Z

    .line 11
    .line 12
    return-void
.end method

.method public static a(Ljava/util/Map;)LL1/j;
    .locals 12

    .line 1
    const/4 v1, 0x5

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    new-instance v0, LL1/j;

    .line 5
    .line 6
    const-wide/16 v4, 0x1388

    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    invoke-direct/range {v0 .. v6}, LL1/j;-><init>(IJJZ)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    const-string v0, "accuracy"

    .line 16
    .line 17
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/Integer;

    .line 22
    .line 23
    const-string v2, "distanceFilter"

    .line 24
    .line 25
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Ljava/lang/Integer;

    .line 30
    .line 31
    const-string v3, "timeInterval"

    .line 32
    .line 33
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/lang/Integer;

    .line 38
    .line 39
    const-string v4, "useMSLAltitude"

    .line 40
    .line 41
    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Ljava/lang/Boolean;

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_5

    .line 55
    .line 56
    const/4 v5, 0x2

    .line 57
    if-eq v0, v4, :cond_4

    .line 58
    .line 59
    const/4 v6, 0x3

    .line 60
    if-eq v0, v5, :cond_6

    .line 61
    .line 62
    if-eq v0, v6, :cond_3

    .line 63
    .line 64
    const/4 v5, 0x5

    .line 65
    if-eq v0, v5, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const/4 v1, 0x6

    .line 69
    :cond_2
    :goto_0
    move v6, v1

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    const/4 v1, 0x4

    .line 72
    goto :goto_0

    .line 73
    :cond_4
    move v6, v5

    .line 74
    goto :goto_1

    .line 75
    :cond_5
    move v6, v4

    .line 76
    :cond_6
    :goto_1
    new-instance v5, LL1/j;

    .line 77
    .line 78
    if-eqz v2, :cond_7

    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    int-to-long v0, v0

    .line 85
    :goto_2
    move-wide v7, v0

    .line 86
    goto :goto_3

    .line 87
    :cond_7
    const-wide/16 v0, 0x0

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :goto_3
    if-eqz v3, :cond_8

    .line 91
    .line 92
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    int-to-long v0, v0

    .line 97
    :goto_4
    move-wide v9, v0

    .line 98
    goto :goto_5

    .line 99
    :cond_8
    const-wide/16 v0, 0x1388

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :goto_5
    if-eqz p0, :cond_9

    .line 103
    .line 104
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    if-eqz p0, :cond_9

    .line 109
    .line 110
    :goto_6
    move v11, v4

    .line 111
    goto :goto_7

    .line 112
    :cond_9
    const/4 v4, 0x0

    .line 113
    goto :goto_6

    .line 114
    :goto_7
    invoke-direct/range {v5 .. v11}, LL1/j;-><init>(IJJZ)V

    .line 115
    .line 116
    .line 117
    return-object v5
.end method
