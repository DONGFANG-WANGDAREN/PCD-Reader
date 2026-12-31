.class public final LB2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/n;
.implements LW0/l;


# instance fields
.field public final synthetic k:I

.field public l:Ljava/lang/Object;

.field public m:Ljava/lang/Object;

.field public n:Ljava/lang/Object;

.field public o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    iput p1, p0, LB2/b;->k:I

    sparse-switch p1, :sswitch_data_0

    .line 15
    new-instance p1, LL1/g;

    .line 16
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 17
    new-instance v0, Lb2/g;

    const/16 v1, 0xc

    .line 18
    invoke-direct {v0, v1}, Lb2/g;-><init>(I)V

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iput-object v1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 21
    iput-object p1, p0, LB2/b;->m:Ljava/lang/Object;

    .line 22
    iput-object v0, p0, LB2/b;->n:Ljava/lang/Object;

    return-void

    .line 23
    :sswitch_0
    new-instance p1, Ljava/util/Random;

    invoke-direct {p1}, Ljava/util/Random;-><init>()V

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LB2/b;->n:Ljava/lang/Object;

    .line 26
    iput-object p1, p0, LB2/b;->o:Ljava/lang/Object;

    .line 27
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 28
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LB2/b;->m:Ljava/lang/Object;

    return-void

    .line 29
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    new-instance p1, LX/s;

    invoke-direct {p1}, LX/s;-><init>()V

    iput-object p1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 31
    new-instance p1, LX/s;

    invoke-direct {p1}, LX/s;-><init>()V

    iput-object p1, p0, LB2/b;->m:Ljava/lang/Object;

    .line 32
    new-instance p1, LZ0/a;

    invoke-direct {p1}, LZ0/a;-><init>()V

    iput-object p1, p0, LB2/b;->n:Ljava/lang/Object;

    return-void

    .line 33
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 34
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB2/b;->o:Ljava/lang/Object;

    .line 35
    new-instance p1, LR1/d;

    const/4 v0, 0x0

    .line 36
    invoke-direct {p1, v0}, LR1/d;-><init>(I)V

    .line 37
    new-instance v0, Ljava/util/PriorityQueue;

    const/16 v1, 0x78

    invoke-direct {v0, v1, p1}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    iput-object v0, p0, LB2/b;->m:Ljava/lang/Object;

    .line 38
    new-instance v0, Ljava/util/PriorityQueue;

    invoke-direct {v0, v1, p1}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    iput-object v0, p0, LB2/b;->l:Ljava/lang/Object;

    .line 39
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LB2/b;->n:Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x5 -> :sswitch_2
        0x8 -> :sswitch_1
        0xb -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 1
    iput p1, p0, LB2/b;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LC2/a;Lh3/f;Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LB2/b;->k:I

    const-string v0, "messenger"

    invoke-static {p2, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appContext"

    invoke-static {p3, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, LB2/b;->m:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, LB2/b;->n:Ljava/lang/Object;

    .line 6
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, LB2/b;->o:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LK/O;Ljava/util/List;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LB2/b;->k:I

    .line 112
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 113
    iput-object p1, p0, LB2/b;->o:Ljava/lang/Object;

    .line 114
    new-instance p1, Lc4/c;

    invoke-direct {p1}, Lc4/c;-><init>()V

    .line 115
    iput-object p1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 116
    new-instance p1, LU3/m;

    .line 117
    invoke-direct {p1, v0}, LU3/X;-><init>(Z)V

    const/4 v0, 0x0

    .line 118
    invoke-virtual {p1, v0}, LU3/X;->C(LU3/O;)V

    .line 119
    iput-object p1, p0, LB2/b;->m:Ljava/lang/Object;

    .line 120
    invoke-static {p2}, Lx3/g;->B(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LB2/b;->n:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LU3/t;LK/K;LK/L;)V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, LB2/b;->k:I

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 9
    iput-object p3, p0, LB2/b;->m:Ljava/lang/Object;

    const/4 p3, 0x0

    const/4 v0, 0x6

    const v1, 0x7fffffff

    .line 10
    invoke-static {v1, p3, v0}, LW3/j;->a(ILW3/a;I)LW3/c;

    move-result-object p3

    iput-object p3, p0, LB2/b;->n:Ljava/lang/Object;

    .line 11
    new-instance p3, LC1/l;

    const/4 v0, 0x4

    invoke-direct {p3, v0}, LC1/l;-><init>(I)V

    iput-object p3, p0, LB2/b;->o:Ljava/lang/Object;

    .line 12
    invoke-interface {p1}, LU3/t;->e()Lz3/h;

    move-result-object p1

    sget-object p3, LU3/s;->l:LU3/s;

    invoke-interface {p1, p3}, Lz3/h;->c(Lz3/g;)Lz3/f;

    move-result-object p1

    check-cast p1, LU3/O;

    if-eqz p1, :cond_0

    new-instance p3, LK/e0;

    invoke-direct {p3, p2, p0}, LK/e0;-><init>(LK/K;LB2/b;)V

    check-cast p1, LU3/X;

    .line 13
    new-instance p2, LU3/i;

    const/4 v0, 0x1

    invoke-direct {p2, v0, p3}, LU3/i;-><init>(ILjava/lang/Object;)V

    const/4 p3, 0x1

    .line 14
    invoke-virtual {p1, p3, p2}, LU3/X;->D(ZLU3/T;)LU3/C;

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, LB2/b;->k:I

    .line 101
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 102
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, LB2/b;->n:Ljava/lang/Object;

    .line 103
    sget-object v0, Ld0/H;->a:Ld0/H;

    iput-object v0, p0, LB2/b;->m:Ljava/lang/Object;

    if-nez p1, :cond_1

    .line 104
    sget-object p1, Ld0/b;->c:Ld0/b;

    iput-object p1, p0, LB2/b;->o:Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public constructor <init>(Landroid/graphics/Typeface;LP/b;)V
    .locals 7

    const/4 v0, 0x3

    iput v0, p0, LB2/b;->k:I

    .line 71
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 72
    iput-object p1, p0, LB2/b;->o:Ljava/lang/Object;

    .line 73
    iput-object p2, p0, LB2/b;->l:Ljava/lang/Object;

    .line 74
    new-instance p1, LO/s;

    const/16 v0, 0x400

    invoke-direct {p1, v0}, LO/s;-><init>(I)V

    iput-object p1, p0, LB2/b;->n:Ljava/lang/Object;

    const/4 p1, 0x6

    .line 75
    invoke-virtual {p2, p1}, LE/y;->a(I)I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 76
    iget v2, p2, LE/y;->a:I

    add-int/2addr v0, v2

    .line 77
    iget-object v2, p2, LE/y;->d:Ljava/lang/Object;

    check-cast v2, Ljava/nio/ByteBuffer;

    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v2

    add-int/2addr v2, v0

    .line 78
    iget-object v0, p2, LE/y;->d:Ljava/lang/Object;

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    mul-int/lit8 v0, v0, 0x2

    .line 79
    new-array v0, v0, [C

    iput-object v0, p0, LB2/b;->m:Ljava/lang/Object;

    .line 80
    invoke-virtual {p2, p1}, LE/y;->a(I)I

    move-result p1

    if-eqz p1, :cond_1

    .line 81
    iget v0, p2, LE/y;->a:I

    add-int/2addr p1, v0

    .line 82
    iget-object v0, p2, LE/y;->d:Ljava/lang/Object;

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    add-int/2addr v0, p1

    .line 83
    iget-object p1, p2, LE/y;->d:Ljava/lang/Object;

    check-cast p1, Ljava/nio/ByteBuffer;

    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result p1

    goto :goto_1

    :cond_1
    move p1, v1

    :goto_1
    move p2, v1

    :goto_2
    if-ge p2, p1, :cond_7

    .line 84
    new-instance v0, LO/o;

    invoke-direct {v0, p0, p2}, LO/o;-><init>(LB2/b;I)V

    .line 85
    invoke-virtual {v0}, LO/o;->b()LP/a;

    move-result-object v2

    const/4 v3, 0x4

    .line 86
    invoke-virtual {v2, v3}, LE/y;->a(I)I

    move-result v3

    if-eqz v3, :cond_2

    iget-object v4, v2, LE/y;->d:Ljava/lang/Object;

    check-cast v4, Ljava/nio/ByteBuffer;

    iget v2, v2, LE/y;->a:I

    add-int/2addr v3, v2

    invoke-virtual {v4, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v2

    goto :goto_3

    :cond_2
    move v2, v1

    .line 87
    :goto_3
    iget-object v3, p0, LB2/b;->m:Ljava/lang/Object;

    check-cast v3, [C

    mul-int/lit8 v4, p2, 0x2

    invoke-static {v2, v3, v4}, Ljava/lang/Character;->toChars(I[CI)I

    .line 88
    invoke-virtual {v0}, LO/o;->b()LP/a;

    move-result-object v2

    const/16 v3, 0x10

    .line 89
    invoke-virtual {v2, v3}, LE/y;->a(I)I

    move-result v4

    if-eqz v4, :cond_3

    .line 90
    iget v5, v2, LE/y;->a:I

    add-int/2addr v4, v5

    .line 91
    iget-object v5, v2, LE/y;->d:Ljava/lang/Object;

    check-cast v5, Ljava/nio/ByteBuffer;

    invoke-virtual {v5, v4}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v5

    add-int/2addr v5, v4

    .line 92
    iget-object v2, v2, LE/y;->d:Ljava/lang/Object;

    check-cast v2, Ljava/nio/ByteBuffer;

    invoke-virtual {v2, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v2

    goto :goto_4

    :cond_3
    move v2, v1

    :goto_4
    const/4 v4, 0x1

    if-lez v2, :cond_4

    move v2, v4

    goto :goto_5

    :cond_4
    move v2, v1

    :goto_5
    if-eqz v2, :cond_6

    .line 93
    iget-object v2, p0, LB2/b;->n:Ljava/lang/Object;

    check-cast v2, LO/s;

    .line 94
    invoke-virtual {v0}, LO/o;->b()LP/a;

    move-result-object v5

    .line 95
    invoke-virtual {v5, v3}, LE/y;->a(I)I

    move-result v3

    if-eqz v3, :cond_5

    .line 96
    iget v6, v5, LE/y;->a:I

    add-int/2addr v3, v6

    .line 97
    iget-object v6, v5, LE/y;->d:Ljava/lang/Object;

    check-cast v6, Ljava/nio/ByteBuffer;

    invoke-virtual {v6, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v6

    add-int/2addr v6, v3

    .line 98
    iget-object v3, v5, LE/y;->d:Ljava/lang/Object;

    check-cast v3, Ljava/nio/ByteBuffer;

    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v3

    goto :goto_6

    :cond_5
    move v3, v1

    :goto_6
    sub-int/2addr v3, v4

    .line 99
    invoke-virtual {v2, v0, v1, v3}, LO/s;->a(LO/o;II)V

    add-int/lit8 p2, p2, 0x1

    goto :goto_2

    .line 100
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "invalid metadata codepoint length"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    return-void
.end method

.method public constructor <init>(Landroid/media/AudioTrack;La3/b;)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, LB2/b;->k:I

    .line 121
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 122
    iput-object p1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 123
    iput-object p2, p0, LB2/b;->m:Ljava/lang/Object;

    const/4 p2, 0x0

    .line 124
    invoke-static {p2}, LX/G;->o(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    move-result-object p2

    .line 125
    iput-object p2, p0, LB2/b;->n:Ljava/lang/Object;

    .line 126
    new-instance v0, Ld0/u;

    invoke-direct {v0, p0}, Ld0/u;-><init>(LB2/b;)V

    iput-object v0, p0, LB2/b;->o:Ljava/lang/Object;

    .line 127
    invoke-virtual {p1, v0, p2}, Landroid/media/AudioTrack;->addOnRoutingChangedListener(Landroid/media/AudioRouting$OnRoutingChangedListener;Landroid/os/Handler;)V

    return-void
.end method

.method public constructor <init>(Lh3/f;Ljava/lang/String;Lh3/l;LL1/g;)V
    .locals 1

    const/16 v0, 0xe

    iput v0, p0, LB2/b;->k:I

    .line 66
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 67
    iput-object p1, p0, LB2/b;->m:Ljava/lang/Object;

    .line 68
    iput-object p2, p0, LB2/b;->l:Ljava/lang/Object;

    .line 69
    iput-object p3, p0, LB2/b;->n:Ljava/lang/Object;

    .line 70
    iput-object p4, p0, LB2/b;->o:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Lg3/q;)V
    .locals 1

    const/16 v0, 0xd

    iput v0, p0, LB2/b;->k:I

    .line 128
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 129
    iput-object p1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 130
    iput-object p2, p0, LB2/b;->m:Ljava/lang/Object;

    .line 131
    iput-object p3, p0, LB2/b;->o:Ljava/lang/Object;

    .line 132
    iput-object p4, p0, LB2/b;->n:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 11

    const/16 v0, 0xc

    iput v0, p0, LB2/b;->k:I

    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    new-instance v0, LX/s;

    invoke-direct {v0}, LX/s;-><init>()V

    iput-object v0, p0, LB2/b;->l:Ljava/lang/Object;

    .line 42
    new-instance v0, LX/s;

    invoke-direct {v0}, LX/s;-><init>()V

    iput-object v0, p0, LB2/b;->m:Ljava/lang/Object;

    .line 43
    new-instance v0, Le1/a;

    invoke-direct {v0}, Le1/a;-><init>()V

    iput-object v0, p0, LB2/b;->n:Ljava/lang/Object;

    .line 44
    new-instance v1, Ljava/lang/String;

    const/4 v2, 0x0

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v1, p1, v3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 45
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 46
    const-string v1, "\\r?\\n"

    const/4 v3, -0x1

    invoke-virtual {p1, v1, v3}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p1

    .line 47
    array-length v1, p1

    move v4, v2

    :goto_0
    if-ge v4, v1, :cond_3

    aget-object v5, p1, v4

    .line 48
    const-string v6, "palette: "

    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v6

    const-string v7, "VobsubParser"

    if-eqz v6, :cond_0

    const/16 v6, 0x9

    .line 49
    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v5

    const-string v6, ","

    .line 50
    invoke-virtual {v5, v6, v3}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v5

    .line 51
    array-length v6, v5

    new-array v6, v6, [I

    iput-object v6, v0, Le1/a;->d:[I

    move v6, v2

    .line 52
    :goto_1
    array-length v8, v5

    if-ge v6, v8, :cond_2

    .line 53
    iget-object v8, v0, Le1/a;->d:[I

    aget-object v9, v5, v6

    invoke-virtual {v9}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v9

    const/16 v10, 0x10

    .line 54
    :try_start_0
    invoke-static {v9, v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    move-result v9
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v9

    .line 55
    const-string v10, "Parsing color failed"

    invoke-static {v7, v10, v9}, LX/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    move v9, v2

    .line 56
    :goto_2
    aput v9, v8, v6

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    .line 57
    :cond_0
    const-string v6, "size: "

    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_2

    const/4 v6, 0x6

    .line 58
    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    const-string v8, "x"

    .line 59
    invoke-virtual {v6, v8, v3}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v6

    .line 60
    array-length v8, v6

    const/4 v9, 0x2

    if-eq v8, v9, :cond_1

    .line 61
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "Ignoring malformed IDX size line: \'"

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\'"

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v7, v5}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    .line 62
    :cond_1
    :try_start_1
    aget-object v5, v6, v2

    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v5

    iput v5, v0, Le1/a;->e:I

    const/4 v5, 0x1

    .line 63
    aget-object v6, v6, v5

    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v6

    iput v6, v0, Le1/a;->f:I

    .line 64
    iput-boolean v5, v0, Le1/a;->b:Z
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    move-exception v5

    .line 65
    const-string v6, "Parsing IDX failed"

    invoke-static {v7, v6, v5}, LX/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_2
    :goto_3
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_0

    :cond_3
    return-void
.end method

.method public constructor <init>(Lr0/k0;[Z)V
    .locals 1

    const/16 v0, 0x10

    iput v0, p0, LB2/b;->k:I

    .line 133
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 134
    iput-object p1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 135
    iput-object p2, p0, LB2/b;->m:Ljava/lang/Object;

    .line 136
    iget p1, p1, Lr0/k0;->a:I

    new-array p2, p1, [Z

    iput-object p2, p0, LB2/b;->n:Ljava/lang/Object;

    .line 137
    new-array p1, p1, [Z

    iput-object p1, p0, LB2/b;->o:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lv2/a0;LY/k;LY/k;LY/k;)V
    .locals 1

    const/4 v0, 0x7

    iput v0, p0, LB2/b;->k:I

    .line 105
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 106
    invoke-static {p1}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    move-result-object p1

    goto :goto_0

    :cond_0
    sget-object p1, Lv2/I;->l:Lv2/G;

    .line 107
    sget-object p1, Lv2/a0;->o:Lv2/a0;

    .line 108
    :goto_0
    iput-object p1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 109
    iput-object p2, p0, LB2/b;->m:Ljava/lang/Object;

    .line 110
    iput-object p3, p0, LB2/b;->n:Ljava/lang/Object;

    .line 111
    iput-object p4, p0, LB2/b;->o:Ljava/lang/Object;

    return-void
.end method

.method public static k(JLjava/util/HashMap;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/util/Map$Entry;

    .line 25
    .line 26
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Ljava/lang/Long;

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    cmp-long v3, v3, p0

    .line 37
    .line 38
    if-gtz v3, :cond_0

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 p0, 0x0

    .line 49
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-ge p0, p1, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    add-int/lit8 p0, p0, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    return-void
.end method


# virtual methods
.method public a([BIILW0/k;LX/g;)V
    .locals 40

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p2

    move-object/from16 v3, p5

    iget v4, v0, LB2/b;->k:I

    const/16 v5, 0xff

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x2

    const/4 v11, 0x1

    packed-switch v4, :pswitch_data_0

    .line 1
    iget-object v4, v0, LB2/b;->l:Ljava/lang/Object;

    check-cast v4, LX/s;

    add-int v12, v2, p3

    invoke-virtual {v4, v1, v12}, LX/s;->K([BI)V

    .line 2
    invoke-virtual {v4, v2}, LX/s;->M(I)V

    .line 3
    iget-object v1, v0, LB2/b;->m:Ljava/lang/Object;

    check-cast v1, LX/s;

    iget-object v2, v0, LB2/b;->n:Ljava/lang/Object;

    check-cast v2, Le1/a;

    iget-object v12, v0, LB2/b;->o:Ljava/lang/Object;

    check-cast v12, Ljava/util/zip/Inflater;

    if-nez v12, :cond_0

    .line 4
    new-instance v12, Ljava/util/zip/Inflater;

    invoke-direct {v12}, Ljava/util/zip/Inflater;-><init>()V

    iput-object v12, v0, LB2/b;->o:Ljava/lang/Object;

    .line 5
    :cond_0
    iget-object v12, v0, LB2/b;->o:Ljava/lang/Object;

    check-cast v12, Ljava/util/zip/Inflater;

    invoke-static {v4, v1, v12}, LX/G;->L(LX/s;LX/s;Ljava/util/zip/Inflater;)Z

    move-result v12

    if-eqz v12, :cond_1

    .line 6
    iget-object v12, v1, LX/s;->a:[B

    .line 7
    iget v1, v1, LX/s;->c:I

    .line 8
    invoke-virtual {v4, v12, v1}, LX/s;->K([BI)V

    .line 9
    :cond_1
    iput-boolean v8, v2, Le1/a;->c:Z

    .line 10
    iput-object v9, v2, Le1/a;->g:Landroid/graphics/Rect;

    const/4 v1, -0x1

    .line 11
    iput v1, v2, Le1/a;->h:I

    .line 12
    iput v1, v2, Le1/a;->i:I

    .line 13
    invoke-virtual {v4}, LX/s;->a()I

    move-result v12

    if-lt v12, v10, :cond_11

    .line 14
    invoke-virtual {v4}, LX/s;->G()I

    move-result v13

    if-eq v13, v12, :cond_2

    goto/16 :goto_a

    .line 15
    :cond_2
    iget-object v12, v2, Le1/a;->d:[I

    .line 16
    const-string v13, "VobsubParser"

    if-nez v12, :cond_3

    .line 17
    const-string v5, "Skipping SPU (no palette)"

    invoke-static {v13, v5}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    move/from16 v16, v8

    goto/16 :goto_9

    .line 18
    :cond_3
    iget-boolean v12, v2, Le1/a;->b:Z

    if-nez v12, :cond_4

    .line 19
    const-string v5, "Skipping SPU (no plane)"

    invoke-static {v13, v5}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 20
    :cond_4
    iget v12, v4, LX/s;->b:I

    sub-int/2addr v12, v10

    .line 21
    invoke-virtual {v4}, LX/s;->G()I

    move-result v14

    add-int/2addr v14, v12

    .line 22
    invoke-virtual {v4, v14}, LX/s;->M(I)V

    .line 23
    :goto_1
    invoke-virtual {v4}, LX/s;->a()I

    move-result v14

    if-ge v14, v7, :cond_5

    move v14, v8

    move/from16 v16, v14

    const/16 v17, 0x3

    goto/16 :goto_8

    .line 24
    :cond_5
    iget v14, v4, LX/s;->b:I

    .line 25
    invoke-virtual {v4, v10}, LX/s;->N(I)V

    .line 26
    invoke-virtual {v4}, LX/s;->G()I

    move-result v15

    add-int/2addr v15, v12

    if-eq v15, v14, :cond_6

    .line 27
    iget v14, v4, LX/s;->c:I

    if-ge v15, v14, :cond_6

    move v14, v11

    goto :goto_2

    :cond_6
    move v14, v8

    :goto_2
    if-eqz v14, :cond_7

    move v9, v15

    goto :goto_3

    .line 28
    :cond_7
    iget v9, v4, LX/s;->c:I

    :goto_3
    move/from16 v16, v11

    const/16 v17, 0x3

    .line 29
    :goto_4
    iget v6, v4, LX/s;->b:I

    if-ge v6, v9, :cond_e

    if-eqz v16, :cond_e

    .line 30
    iget-object v6, v2, Le1/a;->a:[I

    move/from16 v16, v8

    invoke-virtual {v4}, LX/s;->z()I

    move-result v8

    if-eq v8, v5, :cond_8

    packed-switch v8, :pswitch_data_1

    .line 31
    const-string v6, "Unrecognized command: "

    .line 32
    invoke-static {v6, v8, v13}, LA2/j;->s(Ljava/lang/String;ILjava/lang/String;)V

    :cond_8
    :goto_5
    move/from16 v1, v16

    goto/16 :goto_7

    .line 33
    :pswitch_0
    invoke-virtual {v4}, LX/s;->a()I

    move-result v6

    if-ge v6, v7, :cond_9

    .line 34
    const-string v6, "Incomplete offsets command"

    invoke-static {v13, v6}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    .line 35
    :cond_9
    invoke-virtual {v4}, LX/s;->G()I

    move-result v6

    iput v6, v2, Le1/a;->h:I

    .line 36
    invoke-virtual {v4}, LX/s;->G()I

    move-result v6

    iput v6, v2, Le1/a;->i:I

    :goto_6
    :pswitch_1
    move v1, v11

    goto/16 :goto_7

    .line 37
    :pswitch_2
    invoke-virtual {v4}, LX/s;->a()I

    move-result v6

    const/4 v8, 0x6

    if-ge v6, v8, :cond_a

    .line 38
    const-string v6, "Incomplete area command"

    invoke-static {v13, v6}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    .line 39
    :cond_a
    invoke-virtual {v4}, LX/s;->z()I

    move-result v6

    .line 40
    invoke-virtual {v4}, LX/s;->z()I

    move-result v8

    .line 41
    invoke-virtual {v4}, LX/s;->z()I

    move-result v18

    shl-int/2addr v6, v7

    shr-int/lit8 v19, v8, 0x4

    or-int v6, v6, v19

    and-int/lit8 v8, v8, 0xf

    shl-int/lit8 v8, v8, 0x8

    or-int v8, v8, v18

    .line 42
    invoke-virtual {v4}, LX/s;->z()I

    move-result v18

    .line 43
    invoke-virtual {v4}, LX/s;->z()I

    move-result v19

    .line 44
    invoke-virtual {v4}, LX/s;->z()I

    move-result v20

    shl-int/lit8 v18, v18, 0x4

    shr-int/lit8 v21, v19, 0x4

    or-int v5, v18, v21

    and-int/lit8 v18, v19, 0xf

    shl-int/lit8 v18, v18, 0x8

    or-int v18, v18, v20

    .line 45
    new-instance v7, Landroid/graphics/Rect;

    add-int/2addr v8, v11

    add-int/lit8 v1, v18, 0x1

    invoke-direct {v7, v6, v5, v8, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-object v7, v2, Le1/a;->g:Landroid/graphics/Rect;

    goto :goto_6

    .line 46
    :pswitch_3
    invoke-virtual {v4}, LX/s;->a()I

    move-result v1

    if-ge v1, v10, :cond_b

    .line 47
    const-string v1, "Incomplete alpha command"

    invoke-static {v13, v1}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    .line 48
    :cond_b
    iget-boolean v1, v2, Le1/a;->c:Z

    if-nez v1, :cond_c

    .line 49
    const-string v1, "Ignoring alpha command before color command"

    invoke-static {v13, v1}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    .line 50
    :cond_c
    invoke-virtual {v4}, LX/s;->z()I

    move-result v1

    .line 51
    invoke-virtual {v4}, LX/s;->z()I

    move-result v5

    .line 52
    aget v7, v6, v17

    shr-int/lit8 v8, v1, 0x4

    invoke-static {v7, v8}, Le1/a;->c(II)I

    move-result v7

    aput v7, v6, v17

    .line 53
    aget v7, v6, v10

    and-int/lit8 v1, v1, 0xf

    invoke-static {v7, v1}, Le1/a;->c(II)I

    move-result v1

    aput v1, v6, v10

    .line 54
    aget v1, v6, v11

    shr-int/lit8 v7, v5, 0x4

    invoke-static {v1, v7}, Le1/a;->c(II)I

    move-result v1

    aput v1, v6, v11

    .line 55
    aget v1, v6, v16

    and-int/lit8 v5, v5, 0xf

    invoke-static {v1, v5}, Le1/a;->c(II)I

    move-result v1

    aput v1, v6, v16

    goto/16 :goto_6

    .line 56
    :pswitch_4
    invoke-virtual {v4}, LX/s;->a()I

    move-result v1

    if-ge v1, v10, :cond_d

    .line 57
    const-string v1, "Incomplete color command"

    invoke-static {v13, v1}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_5

    .line 58
    :cond_d
    invoke-virtual {v4}, LX/s;->z()I

    move-result v1

    .line 59
    invoke-virtual {v4}, LX/s;->z()I

    move-result v5

    .line 60
    iget-object v7, v2, Le1/a;->d:[I

    shr-int/lit8 v8, v1, 0x4

    invoke-static {v7, v8}, Le1/a;->a([II)I

    move-result v7

    aput v7, v6, v17

    .line 61
    iget-object v7, v2, Le1/a;->d:[I

    and-int/lit8 v1, v1, 0xf

    invoke-static {v7, v1}, Le1/a;->a([II)I

    move-result v1

    aput v1, v6, v10

    .line 62
    iget-object v1, v2, Le1/a;->d:[I

    shr-int/lit8 v7, v5, 0x4

    invoke-static {v1, v7}, Le1/a;->a([II)I

    move-result v1

    aput v1, v6, v11

    .line 63
    iget-object v1, v2, Le1/a;->d:[I

    and-int/lit8 v5, v5, 0xf

    invoke-static {v1, v5}, Le1/a;->a([II)I

    move-result v1

    aput v1, v6, v16

    .line 64
    iput-boolean v11, v2, Le1/a;->c:Z

    goto/16 :goto_6

    :goto_7
    move/from16 v8, v16

    const/16 v5, 0xff

    const/4 v7, 0x4

    move/from16 v16, v1

    const/4 v1, -0x1

    goto/16 :goto_4

    :cond_e
    move/from16 v16, v8

    if-eqz v14, :cond_f

    .line 65
    invoke-virtual {v4, v15}, LX/s;->M(I)V

    :cond_f
    :goto_8
    if-nez v14, :cond_12

    .line 66
    :goto_9
    iget-object v1, v2, Le1/a;->d:[I

    if-eqz v1, :cond_11

    .line 67
    iget-boolean v1, v2, Le1/a;->b:Z

    if-eqz v1, :cond_11

    iget-boolean v1, v2, Le1/a;->c:Z

    if-eqz v1, :cond_11

    iget-object v1, v2, Le1/a;->g:Landroid/graphics/Rect;

    if-eqz v1, :cond_11

    iget v5, v2, Le1/a;->h:I

    const/4 v6, -0x1

    if-eq v5, v6, :cond_11

    iget v5, v2, Le1/a;->i:I

    if-eq v5, v6, :cond_11

    .line 68
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    move-result v1

    if-lt v1, v10, :cond_11

    iget-object v1, v2, Le1/a;->g:Landroid/graphics/Rect;

    .line 69
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    move-result v1

    if-ge v1, v10, :cond_10

    goto/16 :goto_a

    .line 70
    :cond_10
    iget-object v1, v2, Le1/a;->g:Landroid/graphics/Rect;

    .line 71
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    move-result v5

    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    move-result v6

    mul-int/2addr v6, v5

    new-array v5, v6, [I

    .line 72
    new-instance v6, LX/r;

    invoke-direct {v6}, LX/r;-><init>()V

    .line 73
    iget v7, v2, Le1/a;->h:I

    invoke-virtual {v4, v7}, LX/s;->M(I)V

    .line 74
    invoke-virtual {v6, v4}, LX/r;->o(LX/s;)V

    .line 75
    invoke-virtual {v2, v6, v11, v1, v5}, Le1/a;->b(LX/r;ZLandroid/graphics/Rect;[I)V

    .line 76
    iget v7, v2, Le1/a;->i:I

    invoke-virtual {v4, v7}, LX/s;->M(I)V

    .line 77
    invoke-virtual {v6, v4}, LX/r;->o(LX/s;)V

    move/from16 v4, v16

    .line 78
    invoke-virtual {v2, v6, v4, v1, v5}, Le1/a;->b(LX/r;ZLandroid/graphics/Rect;[I)V

    .line 79
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    move-result v4

    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    move-result v6

    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 80
    invoke-static {v5, v4, v6, v7}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v12

    .line 81
    iget v4, v1, Landroid/graphics/Rect;->left:I

    int-to-float v4, v4

    iget v5, v2, Le1/a;->e:I

    int-to-float v5, v5

    div-float v16, v4, v5

    .line 82
    iget v4, v1, Landroid/graphics/Rect;->top:I

    int-to-float v4, v4

    iget v5, v2, Le1/a;->f:I

    int-to-float v5, v5

    div-float v13, v4, v5

    .line 83
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    move-result v4

    int-to-float v4, v4

    iget v5, v2, Le1/a;->e:I

    int-to-float v5, v5

    div-float v20, v4, v5

    .line 84
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    move-result v1

    int-to-float v1, v1

    iget v2, v2, Le1/a;->f:I

    int-to-float v2, v2

    div-float v21, v1, v2

    .line 85
    new-instance v8, LW/b;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/high16 v18, -0x80000000

    const v19, -0x800001

    const/16 v22, 0x0

    const/high16 v23, -0x1000000

    const/16 v25, 0x0

    const/16 v26, 0x0

    move-object v11, v10

    move/from16 v24, v18

    invoke-direct/range {v8 .. v26}, LW/b;-><init>(Ljava/lang/CharSequence;Landroid/text/Layout$Alignment;Landroid/text/Layout$Alignment;Landroid/graphics/Bitmap;FIIFIIFFFZIIFI)V

    move-object v9, v8

    goto :goto_b

    :cond_11
    :goto_a
    const/4 v9, 0x0

    goto :goto_b

    :cond_12
    const/4 v1, -0x1

    const/16 v5, 0xff

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v9, 0x0

    goto/16 :goto_1

    .line 86
    :goto_b
    new-instance v10, LW0/a;

    if-eqz v9, :cond_13

    .line 87
    invoke-static {v9}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v1

    :goto_c
    move-object v15, v1

    goto :goto_d

    :cond_13
    sget-object v1, Lv2/I;->l:Lv2/G;

    .line 88
    sget-object v1, Lv2/a0;->o:Lv2/a0;

    goto :goto_c

    :goto_d
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    const-wide/32 v13, 0x4c4b40

    .line 89
    invoke-direct/range {v10 .. v15}, LW0/a;-><init>(JJLjava/util/List;)V

    .line 90
    invoke-interface {v3, v10}, LX/g;->accept(Ljava/lang/Object;)V

    return-void

    :pswitch_5
    const/16 v17, 0x3

    .line 91
    iget-object v4, v0, LB2/b;->n:Ljava/lang/Object;

    check-cast v4, LZ0/a;

    iget-object v5, v0, LB2/b;->m:Ljava/lang/Object;

    check-cast v5, LX/s;

    iget-object v6, v0, LB2/b;->l:Ljava/lang/Object;

    check-cast v6, LX/s;

    add-int v7, v2, p3

    invoke-virtual {v6, v1, v7}, LX/s;->K([BI)V

    .line 92
    invoke-virtual {v6, v2}, LX/s;->M(I)V

    .line 93
    iget-object v1, v0, LB2/b;->o:Ljava/lang/Object;

    check-cast v1, Ljava/util/zip/Inflater;

    if-nez v1, :cond_14

    .line 94
    new-instance v1, Ljava/util/zip/Inflater;

    invoke-direct {v1}, Ljava/util/zip/Inflater;-><init>()V

    iput-object v1, v0, LB2/b;->o:Ljava/lang/Object;

    .line 95
    :cond_14
    iget-object v1, v0, LB2/b;->o:Ljava/lang/Object;

    check-cast v1, Ljava/util/zip/Inflater;

    invoke-static {v6, v5, v1}, LX/G;->L(LX/s;LX/s;Ljava/util/zip/Inflater;)Z

    move-result v1

    if-eqz v1, :cond_15

    .line 96
    iget-object v1, v5, LX/s;->a:[B

    .line 97
    iget v2, v5, LX/s;->c:I

    .line 98
    invoke-virtual {v6, v1, v2}, LX/s;->K([BI)V

    :cond_15
    const/4 v1, 0x0

    .line 99
    iput v1, v4, LZ0/a;->d:I

    iget-object v2, v4, LZ0/a;->b:[I

    iget-object v5, v4, LZ0/a;->a:LX/s;

    .line 100
    iput v1, v4, LZ0/a;->e:I

    .line 101
    iput v1, v4, LZ0/a;->f:I

    .line 102
    iput v1, v4, LZ0/a;->g:I

    .line 103
    iput v1, v4, LZ0/a;->h:I

    .line 104
    iput v1, v4, LZ0/a;->i:I

    .line 105
    invoke-virtual {v5, v1}, LX/s;->J(I)V

    .line 106
    iput-boolean v1, v4, LZ0/a;->c:Z

    .line 107
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 108
    :goto_e
    invoke-virtual {v6}, LX/s;->a()I

    move-result v7

    move/from16 v8, v17

    if-lt v7, v8, :cond_29

    .line 109
    iget v7, v6, LX/s;->c:I

    .line 110
    invoke-virtual {v6}, LX/s;->z()I

    move-result v8

    .line 111
    invoke-virtual {v6}, LX/s;->G()I

    move-result v9

    .line 112
    iget v12, v6, LX/s;->b:I

    add-int/2addr v12, v9

    if-le v12, v7, :cond_16

    .line 113
    invoke-virtual {v6, v7}, LX/s;->M(I)V

    move v7, v11

    const/4 v8, 0x0

    const/4 v13, 0x0

    const/16 v14, 0xff

    goto/16 :goto_1c

    :cond_16
    const/16 v7, 0x80

    if-eq v8, v7, :cond_20

    packed-switch v8, :pswitch_data_2

    :cond_17
    :goto_f
    move v7, v11

    const/16 v14, 0xff

    goto/16 :goto_13

    :pswitch_6
    const/16 v7, 0x13

    if-ge v9, v7, :cond_18

    goto :goto_f

    .line 114
    :cond_18
    invoke-virtual {v6}, LX/s;->G()I

    move-result v7

    iput v7, v4, LZ0/a;->d:I

    .line 115
    invoke-virtual {v6}, LX/s;->G()I

    move-result v7

    iput v7, v4, LZ0/a;->e:I

    const/16 v7, 0xb

    .line 116
    invoke-virtual {v6, v7}, LX/s;->N(I)V

    .line 117
    invoke-virtual {v6}, LX/s;->G()I

    move-result v7

    iput v7, v4, LZ0/a;->f:I

    .line 118
    invoke-virtual {v6}, LX/s;->G()I

    move-result v7

    iput v7, v4, LZ0/a;->g:I

    goto :goto_f

    :pswitch_7
    const/4 v8, 0x4

    if-ge v9, v8, :cond_19

    move v14, v8

    const/4 v8, 0x3

    goto :goto_f

    :cond_19
    const/4 v8, 0x3

    .line 119
    invoke-virtual {v6, v8}, LX/s;->N(I)V

    .line 120
    invoke-virtual {v6}, LX/s;->z()I

    move-result v13

    and-int/2addr v7, v13

    if-eqz v7, :cond_1a

    move v7, v11

    goto :goto_10

    :cond_1a
    const/4 v7, 0x0

    :goto_10
    add-int/lit8 v13, v9, -0x4

    if-eqz v7, :cond_1d

    const/4 v7, 0x7

    if-ge v13, v7, :cond_1b

    const/4 v14, 0x4

    goto :goto_f

    .line 121
    :cond_1b
    invoke-virtual {v6}, LX/s;->C()I

    move-result v7

    const/4 v14, 0x4

    if-ge v7, v14, :cond_1c

    goto :goto_f

    .line 122
    :cond_1c
    invoke-virtual {v6}, LX/s;->G()I

    move-result v13

    iput v13, v4, LZ0/a;->h:I

    .line 123
    invoke-virtual {v6}, LX/s;->G()I

    move-result v13

    iput v13, v4, LZ0/a;->i:I

    add-int/lit8 v7, v7, -0x4

    .line 124
    invoke-virtual {v5, v7}, LX/s;->J(I)V

    add-int/lit8 v13, v9, -0xb

    goto :goto_11

    :cond_1d
    const/4 v14, 0x4

    .line 125
    :goto_11
    iget v7, v5, LX/s;->b:I

    .line 126
    iget v9, v5, LX/s;->c:I

    if-ge v7, v9, :cond_17

    if-lez v13, :cond_17

    sub-int/2addr v9, v7

    .line 127
    invoke-static {v13, v9}, Ljava/lang/Math;->min(II)I

    move-result v9

    .line 128
    iget-object v13, v5, LX/s;->a:[B

    .line 129
    invoke-virtual {v6, v13, v7, v9}, LX/s;->k([BII)V

    add-int/2addr v7, v9

    .line 130
    invoke-virtual {v5, v7}, LX/s;->M(I)V

    goto :goto_f

    :pswitch_8
    const/4 v8, 0x3

    const/4 v14, 0x4

    .line 131
    rem-int/lit8 v13, v9, 0x5

    if-eq v13, v10, :cond_1e

    goto :goto_f

    .line 132
    :cond_1e
    invoke-virtual {v6, v10}, LX/s;->N(I)V

    const/4 v13, 0x0

    .line 133
    invoke-static {v2, v13}, Ljava/util/Arrays;->fill([II)V

    .line 134
    div-int/lit8 v9, v9, 0x5

    const/4 v13, 0x0

    :goto_12
    if-ge v13, v9, :cond_1f

    .line 135
    invoke-virtual {v6}, LX/s;->z()I

    move-result v15

    move/from16 p1, v7

    .line 136
    invoke-virtual {v6}, LX/s;->z()I

    move-result v7

    .line 137
    invoke-virtual {v6}, LX/s;->z()I

    move-result v17

    .line 138
    invoke-virtual {v6}, LX/s;->z()I

    move-result v18

    .line 139
    invoke-virtual {v6}, LX/s;->z()I

    move-result v19

    move/from16 p2, v9

    int-to-double v8, v7

    add-int/lit8 v7, v17, -0x80

    move/from16 p3, v15

    int-to-double v14, v7

    const-wide v23, 0x3ff66e978d4fdf3bL    # 1.402

    mul-double v23, v23, v14

    add-double v10, v23, v8

    double-to-int v10, v10

    add-int/lit8 v11, v18, -0x80

    move-wide/from16 v23, v8

    int-to-double v7, v11

    const-wide v25, 0x3fd60663c74fb54aL    # 0.34414

    mul-double v25, v25, v7

    sub-double v25, v23, v25

    const-wide v27, 0x3fe6da3c21187e7cL    # 0.71414

    mul-double v14, v14, v27

    sub-double v14, v25, v14

    double-to-int v11, v14

    const-wide v14, 0x3ffc5a1cac083127L    # 1.772

    mul-double/2addr v7, v14

    add-double v7, v7, v23

    double-to-int v7, v7

    shl-int/lit8 v8, v19, 0x18

    const/16 v14, 0xff

    const/4 v15, 0x0

    .line 140
    invoke-static {v10, v15, v14}, LX/G;->j(III)I

    move-result v10

    shl-int/lit8 v10, v10, 0x10

    or-int/2addr v8, v10

    .line 141
    invoke-static {v11, v15, v14}, LX/G;->j(III)I

    move-result v10

    shl-int/lit8 v10, v10, 0x8

    or-int/2addr v8, v10

    .line 142
    invoke-static {v7, v15, v14}, LX/G;->j(III)I

    move-result v7

    or-int/2addr v7, v8

    aput v7, v2, p3

    add-int/lit8 v13, v13, 0x1

    move/from16 v7, p1

    move/from16 v9, p2

    const/4 v8, 0x3

    const/4 v10, 0x2

    const/4 v11, 0x1

    const/4 v14, 0x4

    goto :goto_12

    :cond_1f
    move v7, v11

    const/16 v14, 0xff

    .line 143
    iput-boolean v7, v4, LZ0/a;->c:Z

    :goto_13
    const/4 v13, 0x0

    const/16 v21, 0x0

    goto/16 :goto_1b

    :cond_20
    move v7, v11

    const/16 v14, 0xff

    .line 144
    iget v8, v4, LZ0/a;->d:I

    if-eqz v8, :cond_27

    iget v8, v4, LZ0/a;->e:I

    if-eqz v8, :cond_27

    iget v8, v4, LZ0/a;->h:I

    if-eqz v8, :cond_27

    iget v8, v4, LZ0/a;->i:I

    if-eqz v8, :cond_27

    .line 145
    iget v8, v5, LX/s;->c:I

    if-eqz v8, :cond_27

    .line 146
    iget v10, v5, LX/s;->b:I

    if-ne v10, v8, :cond_27

    .line 147
    iget-boolean v8, v4, LZ0/a;->c:Z

    if-nez v8, :cond_21

    goto/16 :goto_19

    :cond_21
    const/4 v13, 0x0

    .line 148
    invoke-virtual {v5, v13}, LX/s;->M(I)V

    .line 149
    iget v8, v4, LZ0/a;->h:I

    iget v10, v4, LZ0/a;->i:I

    mul-int/2addr v8, v10

    new-array v10, v8, [I

    const/4 v11, 0x0

    :cond_22
    :goto_14
    if-ge v11, v8, :cond_26

    .line 150
    invoke-virtual {v5}, LX/s;->z()I

    move-result v13

    if-eqz v13, :cond_23

    add-int/lit8 v15, v11, 0x1

    .line 151
    aget v13, v2, v13

    aput v13, v10, v11

    :goto_15
    move v11, v15

    goto :goto_14

    .line 152
    :cond_23
    invoke-virtual {v5}, LX/s;->z()I

    move-result v13

    if-eqz v13, :cond_22

    and-int/lit8 v15, v13, 0x40

    if-nez v15, :cond_24

    and-int/lit8 v15, v13, 0x3f

    goto :goto_16

    :cond_24
    and-int/lit8 v15, v13, 0x3f

    shl-int/lit8 v15, v15, 0x8

    .line 153
    invoke-virtual {v5}, LX/s;->z()I

    move-result v18

    or-int v15, v15, v18

    :goto_16
    and-int/lit16 v13, v13, 0x80

    if-nez v13, :cond_25

    const/16 v16, 0x0

    .line 154
    aget v13, v2, v16

    goto :goto_17

    :cond_25
    invoke-virtual {v5}, LX/s;->z()I

    move-result v13

    aget v13, v2, v13

    :goto_17
    add-int/2addr v15, v11

    .line 155
    invoke-static {v10, v11, v15, v13}, Ljava/util/Arrays;->fill([IIII)V

    goto :goto_15

    .line 156
    :cond_26
    iget v8, v4, LZ0/a;->h:I

    iget v11, v4, LZ0/a;->i:I

    sget-object v13, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 157
    invoke-static {v10, v8, v11, v13}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v25

    .line 158
    iget v8, v4, LZ0/a;->f:I

    int-to-float v8, v8

    iget v10, v4, LZ0/a;->d:I

    int-to-float v10, v10

    div-float v29, v8, v10

    .line 159
    iget v8, v4, LZ0/a;->g:I

    int-to-float v8, v8

    iget v11, v4, LZ0/a;->e:I

    int-to-float v11, v11

    div-float v26, v8, v11

    .line 160
    iget v8, v4, LZ0/a;->h:I

    int-to-float v8, v8

    div-float v33, v8, v10

    .line 161
    iget v8, v4, LZ0/a;->i:I

    int-to-float v8, v8

    div-float v34, v8, v11

    .line 162
    new-instance v21, LW/b;

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v30, 0x0

    const/high16 v31, -0x80000000

    const v32, -0x800001

    const/16 v35, 0x0

    const/high16 v36, -0x1000000

    const/16 v38, 0x0

    const/16 v39, 0x0

    move-object/from16 v24, v23

    move/from16 v37, v31

    invoke-direct/range {v21 .. v39}, LW/b;-><init>(Ljava/lang/CharSequence;Landroid/text/Layout$Alignment;Landroid/text/Layout$Alignment;Landroid/graphics/Bitmap;FIIFIIFFFZIIFI)V

    :goto_18
    const/4 v13, 0x0

    goto :goto_1a

    :cond_27
    :goto_19
    const/16 v21, 0x0

    goto :goto_18

    .line 163
    :goto_1a
    iput v13, v4, LZ0/a;->d:I

    .line 164
    iput v13, v4, LZ0/a;->e:I

    .line 165
    iput v13, v4, LZ0/a;->f:I

    .line 166
    iput v13, v4, LZ0/a;->g:I

    .line 167
    iput v13, v4, LZ0/a;->h:I

    .line 168
    iput v13, v4, LZ0/a;->i:I

    .line 169
    invoke-virtual {v5, v13}, LX/s;->J(I)V

    .line 170
    iput-boolean v13, v4, LZ0/a;->c:Z

    .line 171
    :goto_1b
    invoke-virtual {v6, v12}, LX/s;->M(I)V

    move-object/from16 v8, v21

    :goto_1c
    if-eqz v8, :cond_28

    .line 172
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_28
    move v11, v7

    const/4 v10, 0x2

    const/16 v17, 0x3

    goto/16 :goto_e

    .line 173
    :cond_29
    new-instance v23, LW0/a;

    const-wide v24, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v26, -0x7fffffffffffffffL    # -4.9E-324

    move-object/from16 v28, v1

    invoke-direct/range {v23 .. v28}, LW0/a;-><init>(JJLjava/util/List;)V

    move-object/from16 v1, v23

    invoke-interface {v3, v1}, LX/g;->accept(Ljava/lang/Object;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_5
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x14
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, LB2/b;->k:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x2

    return v0

    :pswitch_0
    const/4 v0, 0x2

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch
.end method

.method public d(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 6

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, LB2/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-static {v0, v1, v2}, LB2/b;->k(JLjava/util/HashMap;)V

    .line 10
    .line 11
    .line 12
    iget-object v3, p0, LB2/b;->m:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v3, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-static {v0, v1, v3}, LB2/b;->k(JLjava/util/HashMap;)V

    .line 17
    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-ge v1, v4, :cond_1

    .line 30
    .line 31
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Lf0/b;

    .line 36
    .line 37
    iget-object v5, v4, Lf0/b;->b:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-nez v5, :cond_0

    .line 44
    .line 45
    iget v5, v4, Lf0/b;->c:I

    .line 46
    .line 47
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v3, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-nez v5, :cond_0

    .line 56
    .line 57
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    return-object v0
.end method

.method public e()Landroid/text/SpannableString;
    .locals 6

    .line 1
    iget-object v0, p0, LB2/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    new-instance v0, Landroid/text/SpannableString;

    .line 10
    .line 11
    iget-object v1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Ljava/lang/String;

    .line 14
    .line 15
    invoke-direct {v0, v1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LB2/b;->m:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Ljava/util/List;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_3

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Lio/flutter/view/r;

    .line 40
    .line 41
    iget v4, v3, Lio/flutter/view/r;->c:I

    .line 42
    .line 43
    invoke-static {v4}, LM/i;->a(I)I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    const/4 v5, 0x1

    .line 50
    if-eq v4, v5, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move-object v4, v3

    .line 54
    check-cast v4, Lio/flutter/view/p;

    .line 55
    .line 56
    iget-object v4, v4, Lio/flutter/view/p;->d:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v4}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    new-instance v5, Landroid/text/style/LocaleSpan;

    .line 63
    .line 64
    invoke-direct {v5, v4}, Landroid/text/style/LocaleSpan;-><init>(Ljava/util/Locale;)V

    .line 65
    .line 66
    .line 67
    iget v4, v3, Lio/flutter/view/r;->a:I

    .line 68
    .line 69
    iget v3, v3, Lio/flutter/view/r;->b:I

    .line 70
    .line 71
    invoke-virtual {v0, v5, v4, v3, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    new-instance v4, Landroid/text/style/TtsSpan$Builder;

    .line 76
    .line 77
    const-string v5, "android.type.verbatim"

    .line 78
    .line 79
    invoke-direct {v4, v5}, Landroid/text/style/TtsSpan$Builder;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4}, Landroid/text/style/TtsSpan$Builder;->build()Landroid/text/style/TtsSpan;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    iget v5, v3, Lio/flutter/view/r;->a:I

    .line 87
    .line 88
    iget v3, v3, Lio/flutter/view/r;->b:I

    .line 89
    .line 90
    invoke-virtual {v0, v4, v5, v3, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    iget-object v1, p0, LB2/b;->o:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v1, Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v1, :cond_4

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-nez v1, :cond_4

    .line 105
    .line 106
    new-instance v1, Landroid/text/style/URLSpan;

    .line 107
    .line 108
    iget-object v3, p0, LB2/b;->o:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v3, Ljava/lang/String;

    .line 111
    .line 112
    invoke-direct {v1, v3}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object v3, p0, LB2/b;->l:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v3, Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    invoke-virtual {v0, v1, v2, v3, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 124
    .line 125
    .line 126
    :cond_4
    iget-object v1, p0, LB2/b;->n:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v1, Ljava/lang/String;

    .line 129
    .line 130
    if-eqz v1, :cond_5

    .line 131
    .line 132
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_5

    .line 137
    .line 138
    iget-object v1, p0, LB2/b;->n:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v1, Ljava/lang/String;

    .line 141
    .line 142
    invoke-static {v1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    new-instance v3, Landroid/text/style/LocaleSpan;

    .line 147
    .line 148
    invoke-direct {v3, v1}, Landroid/text/style/LocaleSpan;-><init>(Ljava/util/Locale;)V

    .line 149
    .line 150
    .line 151
    iget-object v1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v1, Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    invoke-virtual {v0, v3, v2, v1, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 160
    .line 161
    .line 162
    :cond_5
    return-object v0
.end method

.method public f(LB2/g;Ljava/lang/String;LM2/f;)V
    .locals 3

    .line 1
    iget-object v0, p1, LB2/g;->h:LT2/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    iget-object v2, p1, LB2/g;->g:LJ2/c;

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    invoke-interface {v2}, LJ2/c;->b()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p2

    .line 13
    goto :goto_1

    .line 14
    :catch_0
    :cond_0
    :goto_0
    invoke-virtual {v0}, LT2/d;->x()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p1, LB2/g;->g:LJ2/c;

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :goto_1
    invoke-virtual {v0}, LT2/d;->x()V

    .line 21
    .line 22
    .line 23
    iput-object v1, p1, LB2/g;->g:LJ2/c;

    .line 24
    .line 25
    throw p2

    .line 26
    :goto_2
    iget-object v0, p1, LB2/g;->b:LC1/i;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, v1}, LC1/i;->b0(Lh3/h;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iput-object v1, p1, LB2/g;->b:LC1/i;

    .line 34
    .line 35
    iget-object v0, p1, LB2/g;->d:LC1/i;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0, v1}, LC1/i;->b0(Lh3/h;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iput-object v1, p1, LB2/g;->d:LC1/i;

    .line 43
    .line 44
    iget-object p1, p0, LB2/b;->o:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    if-eqz p3, :cond_3

    .line 52
    .line 53
    invoke-virtual {p3, v1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_3
    return-void
.end method

.method public g(LB3/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LB2/b;->o:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LK/O;

    .line 4
    .line 5
    instance-of v1, p1, LK/i;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    check-cast v1, LK/i;

    .line 11
    .line 12
    iget v2, v1, LK/i;->q:I

    .line 13
    .line 14
    const/high16 v3, -0x80000000

    .line 15
    .line 16
    and-int v4, v2, v3

    .line 17
    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    sub-int/2addr v2, v3

    .line 21
    iput v2, v1, LK/i;->q:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v1, LK/i;

    .line 25
    .line 26
    invoke-direct {v1, p0, p1}, LK/i;-><init>(LB2/b;LB3/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object p1, v1, LK/i;->o:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v2, LA3/a;->k:LA3/a;

    .line 32
    .line 33
    iget v3, v1, LK/i;->q:I

    .line 34
    .line 35
    const/4 v4, 0x2

    .line 36
    const/4 v5, 0x1

    .line 37
    if-eqz v3, :cond_3

    .line 38
    .line 39
    if-eq v3, v5, :cond_2

    .line 40
    .line 41
    if-ne v3, v4, :cond_1

    .line 42
    .line 43
    iget-object v0, v1, LK/i;->n:LB2/b;

    .line 44
    .line 45
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_2
    iget-object v0, v1, LK/i;->n:LB2/b;

    .line 58
    .line 59
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_3
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, LB2/b;->n:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p1, Ljava/util/List;

    .line 69
    .line 70
    if-eqz p1, :cond_6

    .line 71
    .line 72
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_4
    invoke-virtual {v0}, LK/O;->g()LK/j0;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    new-instance v3, LK/l;

    .line 84
    .line 85
    const/4 v5, 0x0

    .line 86
    invoke-direct {v3, v0, p0, v5}, LK/l;-><init>(LK/O;LB2/b;Lz3/c;)V

    .line 87
    .line 88
    .line 89
    iput-object p0, v1, LK/i;->n:LB2/b;

    .line 90
    .line 91
    iput v4, v1, LK/i;->q:I

    .line 92
    .line 93
    invoke-virtual {p1, v3, v1}, LK/j0;->b(Lkotlin/jvm/functions/Function1;LB3/c;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v2, :cond_5

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_5
    move-object v0, p0

    .line 101
    :goto_1
    check-cast p1, LK/c;

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_6
    :goto_2
    iput-object p0, v1, LK/i;->n:LB2/b;

    .line 105
    .line 106
    iput v5, v1, LK/i;->q:I

    .line 107
    .line 108
    const/4 p1, 0x0

    .line 109
    invoke-static {v0, p1, v1}, LK/O;->f(LK/O;ZLB3/c;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-ne p1, v2, :cond_7

    .line 114
    .line 115
    :goto_3
    return-object v2

    .line 116
    :cond_7
    move-object v0, p0

    .line 117
    :goto_4
    check-cast p1, LK/c;

    .line 118
    .line 119
    :goto_5
    iget-object v0, v0, LB2/b;->o:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v0, LK/O;

    .line 122
    .line 123
    iget-object v0, v0, LK/O;->h:LC1/l;

    .line 124
    .line 125
    invoke-virtual {v0, p1}, LC1/l;->p(LK/k0;)V

    .line 126
    .line 127
    .line 128
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 129
    .line 130
    return-object p1
.end method

.method public h(Landroid/content/Context;)Ljava/io/File;
    .locals 4

    .line 1
    iget-object v0, p0, LB2/b;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LL1/g;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const-string v0, "flutter"

    .line 9
    .line 10
    invoke-static {v0}, Ljava/lang/System;->mapLibraryName(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/io/File;

    .line 15
    .line 16
    const-string v2, "lib"

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {p1, v2, v3}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {v1, p1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object v1
.end method

.method public varargs i(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, LB2/b;->o:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p2, LA0/a;

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lio/flutter/embedding/engine/FlutterJNI;->a(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public j()V
    .locals 4

    .line 1
    iget-object v0, p0, LB2/b;->o:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :goto_0
    :try_start_0
    iget-object v1, p0, LB2/b;->m:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v1, Ljava/util/PriorityQueue;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/PriorityQueue;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v2, p0, LB2/b;->l:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Ljava/util/PriorityQueue;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    add-int/2addr v1, v2

    .line 21
    const/16 v2, 0x78

    .line 22
    .line 23
    if-lt v1, v2, :cond_0

    .line 24
    .line 25
    iget-object v1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Ljava/util/PriorityQueue;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    iget-object v1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Ljava/util/PriorityQueue;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, LV1/b;

    .line 44
    .line 45
    iget-object v1, v1, LV1/b;->b:Landroid/graphics/Bitmap;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception v1

    .line 52
    goto :goto_2

    .line 53
    :cond_0
    :goto_1
    iget-object v1, p0, LB2/b;->m:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v1, Ljava/util/PriorityQueue;

    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/util/PriorityQueue;->size()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    iget-object v3, p0, LB2/b;->l:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v3, Ljava/util/PriorityQueue;

    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/util/PriorityQueue;->size()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    add-int/2addr v1, v3

    .line 70
    if-lt v1, v2, :cond_1

    .line 71
    .line 72
    iget-object v1, p0, LB2/b;->m:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v1, Ljava/util/PriorityQueue;

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-nez v1, :cond_1

    .line 81
    .line 82
    iget-object v1, p0, LB2/b;->m:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v1, Ljava/util/PriorityQueue;

    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    check-cast v1, LV1/b;

    .line 91
    .line 92
    iget-object v1, v1, LV1/b;->b:Landroid/graphics/Bitmap;

    .line 93
    .line 94
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    monitor-exit v0

    .line 99
    return-void

    .line 100
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    throw v1
.end method

.method public l(LB3/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p1, LK/d0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LK/d0;

    .line 7
    .line 8
    iget v1, v0, LK/d0;->r:I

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
    iput v1, v0, LK/d0;->r:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LK/d0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LK/d0;-><init>(LB2/b;LB3/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LK/d0;->p:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, LA3/a;->k:LA3/a;

    .line 28
    .line 29
    iget v2, v0, LK/d0;->r:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    sget-object v5, Lw3/h;->a:Lw3/h;

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object v1, v0, LK/d0;->o:Lc4/a;

    .line 43
    .line 44
    iget-object v0, v0, LK/d0;->n:LB2/b;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto/16 :goto_4

    .line 52
    .line 53
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p1

    .line 61
    :cond_2
    iget-object v2, v0, LK/d0;->o:Lc4/a;

    .line 62
    .line 63
    iget-object v4, v0, LK/d0;->n:LB2/b;

    .line 64
    .line 65
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    move-object p1, v2

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, LB2/b;->m:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p1, LU3/m;

    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    sget-object v2, LU3/X;->k:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 81
    .line 82
    invoke-virtual {v2, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    instance-of p1, p1, LU3/L;

    .line 87
    .line 88
    if-nez p1, :cond_4

    .line 89
    .line 90
    return-object v5

    .line 91
    :cond_4
    iget-object p1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast p1, Lc4/c;

    .line 94
    .line 95
    iput-object p0, v0, LK/d0;->n:LB2/b;

    .line 96
    .line 97
    iput-object p1, v0, LK/d0;->o:Lc4/a;

    .line 98
    .line 99
    iput v4, v0, LK/d0;->r:I

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Lc4/c;->c(LB3/c;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    if-ne v2, v1, :cond_5

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_5
    move-object v4, p0

    .line 109
    :goto_1
    :try_start_1
    iget-object v2, v4, LB2/b;->m:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v2, LU3/m;

    .line 112
    .line 113
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    sget-object v7, LU3/X;->k:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 117
    .line 118
    invoke-virtual {v7, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    instance-of v2, v2, LU3/L;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 123
    .line 124
    if-nez v2, :cond_6

    .line 125
    .line 126
    check-cast p1, Lc4/c;

    .line 127
    .line 128
    invoke-virtual {p1, v6}, Lc4/c;->e(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    return-object v5

    .line 132
    :cond_6
    :try_start_2
    iput-object v4, v0, LK/d0;->n:LB2/b;

    .line 133
    .line 134
    iput-object p1, v0, LK/d0;->o:Lc4/a;

    .line 135
    .line 136
    iput v3, v0, LK/d0;->r:I

    .line 137
    .line 138
    invoke-virtual {v4, v0}, LB2/b;->g(LB3/c;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 142
    if-ne v0, v1, :cond_7

    .line 143
    .line 144
    :goto_2
    return-object v1

    .line 145
    :cond_7
    move-object v1, p1

    .line 146
    move-object v0, v4

    .line 147
    :goto_3
    :try_start_3
    iget-object p1, v0, LB2/b;->m:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast p1, LU3/m;

    .line 150
    .line 151
    invoke-virtual {p1, v5}, LU3/X;->F(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 152
    .line 153
    .line 154
    check-cast v1, Lc4/c;

    .line 155
    .line 156
    invoke-virtual {v1, v6}, Lc4/c;->e(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    return-object v5

    .line 160
    :catchall_1
    move-exception v0

    .line 161
    move-object v1, p1

    .line 162
    move-object p1, v0

    .line 163
    :goto_4
    check-cast v1, Lc4/c;

    .line 164
    .line 165
    invoke-virtual {v1, v6}, Lc4/c;->e(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    throw p1
.end method

.method public m(Ljava/util/List;)Lf0/b;
    .locals 8

    .line 1
    iget-object v0, p0, LB2/b;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LB2/b;->d(Ljava/util/List;)Ljava/util/ArrayList;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x2

    .line 14
    if-ge v1, v2, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {p1, v0}, Lv2/r;->i(Ljava/util/AbstractCollection;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lf0/b;

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    new-instance v1, LB/c;

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    invoke-direct {v1, v2}, LB/c;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Lf0/b;

    .line 44
    .line 45
    iget v3, v3, Lf0/b;->c:I

    .line 46
    .line 47
    move v4, v2

    .line 48
    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-ge v4, v5, :cond_2

    .line 53
    .line 54
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    check-cast v5, Lf0/b;

    .line 59
    .line 60
    iget v6, v5, Lf0/b;->c:I

    .line 61
    .line 62
    if-eq v3, v6, :cond_1

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    const/4 v4, 0x1

    .line 69
    if-ne v3, v4, :cond_2

    .line 70
    .line 71
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Lf0/b;

    .line 76
    .line 77
    return-object p1

    .line 78
    :cond_1
    new-instance v6, Landroid/util/Pair;

    .line 79
    .line 80
    iget-object v7, v5, Lf0/b;->b:Ljava/lang/String;

    .line 81
    .line 82
    iget v5, v5, Lf0/b;->d:I

    .line 83
    .line 84
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    invoke-direct {v6, v7, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    add-int/lit8 v4, v4, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    check-cast v3, Lf0/b;

    .line 102
    .line 103
    if-nez v3, :cond_6

    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    invoke-virtual {p1, v2, v3}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    move v3, v2

    .line 114
    move v4, v3

    .line 115
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-ge v3, v5, :cond_3

    .line 120
    .line 121
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    check-cast v5, Lf0/b;

    .line 126
    .line 127
    iget v5, v5, Lf0/b;->d:I

    .line 128
    .line 129
    add-int/2addr v4, v5

    .line 130
    add-int/lit8 v3, v3, 0x1

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_3
    iget-object v3, p0, LB2/b;->o:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v3, Ljava/util/Random;

    .line 136
    .line 137
    invoke-virtual {v3, v4}, Ljava/util/Random;->nextInt(I)I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    move v4, v2

    .line 142
    :goto_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    if-ge v2, v5, :cond_5

    .line 147
    .line 148
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    check-cast v5, Lf0/b;

    .line 153
    .line 154
    iget v6, v5, Lf0/b;->d:I

    .line 155
    .line 156
    add-int/2addr v4, v6

    .line 157
    if-ge v3, v4, :cond_4

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_5
    invoke-static {p1}, Lv2/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    move-object v5, p1

    .line 168
    check-cast v5, Lf0/b;

    .line 169
    .line 170
    :goto_3
    invoke-virtual {v0, v1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    return-object v5

    .line 174
    :cond_6
    return-object v3
.end method

.method public n(Ljava/lang/Object;Lh3/c;)V
    .locals 4

    .line 1
    iget-object v0, p0, LB2/b;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lh3/f;

    .line 4
    .line 5
    iget-object v1, p0, LB2/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, LB2/b;->n:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lh3/l;

    .line 12
    .line 13
    invoke-interface {v2, p1}, Lh3/l;->a(Ljava/lang/Object;)Ljava/nio/ByteBuffer;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    const/4 p2, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v2, Lh3/a;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-direct {v2, v3, p0, p2}, Lh3/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    move-object p2, v2

    .line 28
    :goto_0
    invoke-interface {v0, v1, p1, p2}, Lh3/f;->f(Ljava/lang/String;Ljava/nio/ByteBuffer;Lh3/e;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public o(Lh3/b;)V
    .locals 5

    .line 1
    iget-object v0, p0, LB2/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, LB2/b;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lh3/f;

    .line 8
    .line 9
    iget-object v2, p0, LB2/b;->o:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, LL1/g;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v3, Ld2/j;

    .line 20
    .line 21
    const/16 v4, 0x14

    .line 22
    .line 23
    invoke-direct {v3, v4, p0, p1}, Ld2/j;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    invoke-interface {v1, v0, v3, v2}, Lh3/f;->e(Ljava/lang/String;Lh3/d;LL1/g;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    if-nez p1, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    new-instance v3, Ld2/j;

    .line 34
    .line 35
    const/16 v2, 0x14

    .line 36
    .line 37
    invoke-direct {v3, v2, p0, p1}, Ld2/j;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :goto_1
    invoke-interface {v1, v0, v3}, Lh3/f;->b(Ljava/lang/String;Lh3/d;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public onMethodCall(Lh3/m;Lh3/o;)V
    .locals 9

    .line 1
    iget-object v0, p0, LB2/b;->o:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 4
    .line 5
    iget-object v1, p0, LB2/b;->n:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/content/Context;

    .line 8
    .line 9
    const-string v2, "call"

    .line 10
    .line 11
    invoke-static {p1, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, p1, Lh3/m;->a:Ljava/lang/String;

    .line 15
    .line 16
    const-string v3, "recorderId"

    .line 17
    .line 18
    invoke-virtual {p1, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Ljava/lang/String;

    .line 23
    .line 24
    const-string v4, "record"

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    if-eqz v3, :cond_33

    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-nez v6, :cond_0

    .line 34
    .line 35
    goto/16 :goto_14

    .line 36
    .line 37
    :cond_0
    const-string v6, "create"

    .line 38
    .line 39
    invoke-static {v2, v6}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_1

    .line 44
    .line 45
    :try_start_0
    new-instance p1, LB2/g;

    .line 46
    .line 47
    iget-object v2, p0, LB2/b;->m:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v2, Lh3/f;

    .line 50
    .line 51
    invoke-direct {p1, v1, v3, v2}, LB2/g;-><init>(Landroid/content/Context;Ljava/lang/String;Lh3/f;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v3, p1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-object p1, p2

    .line 58
    check-cast p1, LM2/f;

    .line 59
    .line 60
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :catch_0
    move-exception p1

    .line 65
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p2, LM2/f;

    .line 70
    .line 71
    const-string v0, "Cannot create recorder."

    .line 72
    .line 73
    invoke-virtual {p2, v4, v0, p1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_1
    invoke-virtual {v0, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, LB2/g;

    .line 82
    .line 83
    if-nez v0, :cond_2

    .line 84
    .line 85
    const-string p1, "Recorder has not yet been created or has already been disposed."

    .line 86
    .line 87
    check-cast p2, LM2/f;

    .line 88
    .line 89
    invoke-virtual {p2, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_2
    if-eqz v2, :cond_32

    .line 94
    .line 95
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    const/4 v7, 0x1

    .line 100
    const/4 v8, 0x0

    .line 101
    sparse-switch v6, :sswitch_data_0

    .line 102
    .line 103
    .line 104
    goto/16 :goto_13

    .line 105
    .line 106
    :sswitch_0
    const-string p1, "dispose"

    .line 107
    .line 108
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-nez p1, :cond_3

    .line 113
    .line 114
    goto/16 :goto_13

    .line 115
    .line 116
    :cond_3
    check-cast p2, LM2/f;

    .line 117
    .line 118
    invoke-virtual {p0, v0, v3, p2}, LB2/b;->f(LB2/g;Ljava/lang/String;LM2/f;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :sswitch_1
    const-string p1, "getAmplitude"

    .line 123
    .line 124
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    if-nez p1, :cond_4

    .line 129
    .line 130
    goto/16 :goto_13

    .line 131
    .line 132
    :cond_4
    iget-object p1, v0, LB2/g;->g:LJ2/c;

    .line 133
    .line 134
    if-eqz p1, :cond_5

    .line 135
    .line 136
    invoke-interface {p1}, LJ2/c;->c()Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    new-instance v0, Ljava/util/HashMap;

    .line 141
    .line 142
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 143
    .line 144
    .line 145
    const-string v1, "current"

    .line 146
    .line 147
    invoke-interface {p1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    const-string v1, "max"

    .line 155
    .line 156
    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    check-cast p2, LM2/f;

    .line 164
    .line 165
    invoke-virtual {p2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :cond_5
    check-cast p2, LM2/f;

    .line 170
    .line 171
    invoke-virtual {p2, v5}, LM2/f;->c(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :sswitch_2
    const-string p1, "listInputDevices"

    .line 176
    .line 177
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    if-nez p1, :cond_6

    .line 182
    .line 183
    goto/16 :goto_13

    .line 184
    .line 185
    :cond_6
    const-string p1, "context"

    .line 186
    .line 187
    invoke-static {v1, p1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    const-string p1, "audio"

    .line 191
    .line 192
    invoke-virtual {v1, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    const-string v0, "null cannot be cast to non-null type android.media.AudioManager"

    .line 197
    .line 198
    invoke-static {p1, v0}, LK3/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    check-cast p1, Landroid/media/AudioManager;

    .line 202
    .line 203
    invoke-virtual {p1, v7}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-static {p1}, LK3/i;->b(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    invoke-static {p1}, Lx3/f;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    new-instance v0, Ljava/util/ArrayList;

    .line 215
    .line 216
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 217
    .line 218
    .line 219
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    :cond_7
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    if-eqz v1, :cond_8

    .line 228
    .line 229
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    move-object v2, v1

    .line 234
    check-cast v2, Landroid/media/AudioDeviceInfo;

    .line 235
    .line 236
    invoke-virtual {v2}, Landroid/media/AudioDeviceInfo;->isSource()Z

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    if-eqz v3, :cond_7

    .line 241
    .line 242
    invoke-virtual {v2}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    const/16 v4, 0x12

    .line 247
    .line 248
    if-eq v3, v4, :cond_7

    .line 249
    .line 250
    invoke-virtual {v2}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    const/16 v4, 0x19

    .line 255
    .line 256
    if-eq v3, v4, :cond_7

    .line 257
    .line 258
    invoke-virtual {v2}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    const/16 v3, 0x1c

    .line 263
    .line 264
    if-eq v2, v3, :cond_7

    .line 265
    .line 266
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    goto :goto_0

    .line 270
    :cond_8
    new-instance p1, Ljava/util/ArrayList;

    .line 271
    .line 272
    invoke-static {v0}, Lx3/i;->p(Ljava/lang/Iterable;)I

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    if-eqz v1, :cond_f

    .line 288
    .line 289
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    check-cast v1, Landroid/media/AudioDeviceInfo;

    .line 294
    .line 295
    invoke-virtual {v1}, Landroid/media/AudioDeviceInfo;->getId()I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v2

    .line 303
    new-instance v3, Lw3/c;

    .line 304
    .line 305
    const-string v4, "id"

    .line 306
    .line 307
    invoke-direct {v3, v4, v2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v1}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    new-instance v4, Lw3/c;

    .line 315
    .line 316
    const-string v5, "label"

    .line 317
    .line 318
    invoke-direct {v4, v5, v2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v1}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 322
    .line 323
    .line 324
    move-result v2

    .line 325
    const/4 v5, 0x3

    .line 326
    if-eq v2, v5, :cond_e

    .line 327
    .line 328
    const/16 v5, 0xf

    .line 329
    .line 330
    if-eq v2, v5, :cond_d

    .line 331
    .line 332
    const/16 v5, 0x13

    .line 333
    .line 334
    if-eq v2, v5, :cond_c

    .line 335
    .line 336
    const/16 v5, 0x16

    .line 337
    .line 338
    if-eq v2, v5, :cond_b

    .line 339
    .line 340
    const/16 v5, 0x1a

    .line 341
    .line 342
    if-eq v2, v5, :cond_a

    .line 343
    .line 344
    const/16 v5, 0x1b

    .line 345
    .line 346
    if-eq v2, v5, :cond_a

    .line 347
    .line 348
    const/16 v5, 0x1d

    .line 349
    .line 350
    if-eq v2, v5, :cond_9

    .line 351
    .line 352
    const/16 v5, 0x1e

    .line 353
    .line 354
    if-eq v2, v5, :cond_a

    .line 355
    .line 356
    packed-switch v2, :pswitch_data_0

    .line 357
    .line 358
    .line 359
    const-string v2, "unknown"

    .line 360
    .line 361
    goto :goto_2

    .line 362
    :pswitch_0
    const-string v2, "bluetoothA2dp"

    .line 363
    .line 364
    goto :goto_2

    .line 365
    :pswitch_1
    const-string v2, "bluetoothSco"

    .line 366
    .line 367
    goto :goto_2

    .line 368
    :cond_9
    :pswitch_2
    const-string v2, "hdmi"

    .line 369
    .line 370
    goto :goto_2

    .line 371
    :cond_a
    const-string v2, "bluetoothLe"

    .line 372
    .line 373
    goto :goto_2

    .line 374
    :cond_b
    :pswitch_3
    const-string v2, "usb"

    .line 375
    .line 376
    goto :goto_2

    .line 377
    :cond_c
    :pswitch_4
    const-string v2, "lineIn"

    .line 378
    .line 379
    goto :goto_2

    .line 380
    :cond_d
    const-string v2, "builtIn"

    .line 381
    .line 382
    goto :goto_2

    .line 383
    :cond_e
    const-string v2, "wiredHeadset"

    .line 384
    .line 385
    :goto_2
    new-instance v5, Lw3/c;

    .line 386
    .line 387
    const-string v6, "type"

    .line 388
    .line 389
    invoke-direct {v5, v6, v2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v1}, Landroid/media/AudioDeviceInfo;->getSampleRates()[I

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    const-string v2, "getSampleRates(...)"

    .line 397
    .line 398
    invoke-static {v1, v2}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    invoke-static {v1}, Lx3/f;->y([I)Ljava/util/List;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    new-instance v2, Lw3/c;

    .line 406
    .line 407
    const-string v6, "sampleRates"

    .line 408
    .line 409
    invoke-direct {v2, v6, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    filled-new-array {v3, v4, v5, v2}, [Lw3/c;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    goto/16 :goto_1

    .line 424
    .line 425
    :cond_f
    check-cast p2, LM2/f;

    .line 426
    .line 427
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    return-void

    .line 431
    :sswitch_3
    const-string v0, "hasPermission"

    .line 432
    .line 433
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-result v0

    .line 437
    if-nez v0, :cond_10

    .line 438
    .line 439
    goto/16 :goto_13

    .line 440
    .line 441
    :cond_10
    const-string v0, "request"

    .line 442
    .line 443
    invoke-virtual {p1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object p1

    .line 447
    check-cast p1, Ljava/lang/Boolean;

    .line 448
    .line 449
    if-eqz p1, :cond_11

    .line 450
    .line 451
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 452
    .line 453
    .line 454
    move-result p1

    .line 455
    goto :goto_3

    .line 456
    :cond_11
    move p1, v7

    .line 457
    :goto_3
    iget-object v0, p0, LB2/b;->l:Ljava/lang/Object;

    .line 458
    .line 459
    check-cast v0, LC2/a;

    .line 460
    .line 461
    new-instance v1, LB2/a;

    .line 462
    .line 463
    check-cast p2, LM2/f;

    .line 464
    .line 465
    invoke-direct {v1, p2}, LB2/a;-><init>(LM2/f;)V

    .line 466
    .line 467
    .line 468
    iget-object v2, v0, LC2/a;->l:Landroid/app/Activity;

    .line 469
    .line 470
    if-nez v2, :cond_12

    .line 471
    .line 472
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 473
    .line 474
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 475
    .line 476
    .line 477
    return-void

    .line 478
    :cond_12
    const-string v3, "android.permission.RECORD_AUDIO"

    .line 479
    .line 480
    invoke-static {v2, v3}, Lk2/a;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 481
    .line 482
    .line 483
    move-result v2

    .line 484
    if-nez v2, :cond_13

    .line 485
    .line 486
    goto :goto_4

    .line 487
    :cond_13
    move v7, v8

    .line 488
    :goto_4
    if-nez v7, :cond_14

    .line 489
    .line 490
    if-eqz p1, :cond_14

    .line 491
    .line 492
    iput-object v1, v0, LC2/a;->k:LB2/a;

    .line 493
    .line 494
    iget-object p1, v0, LC2/a;->l:Landroid/app/Activity;

    .line 495
    .line 496
    invoke-static {p1}, LK3/i;->b(Ljava/lang/Object;)V

    .line 497
    .line 498
    .line 499
    filled-new-array {v3}, [Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object p2

    .line 503
    const/16 v0, 0x3e9

    .line 504
    .line 505
    invoke-static {p1, p2, v0}, Lk2/a;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 506
    .line 507
    .line 508
    return-void

    .line 509
    :cond_14
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 510
    .line 511
    .line 512
    move-result-object p1

    .line 513
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 514
    .line 515
    .line 516
    return-void

    .line 517
    :sswitch_4
    const-string v0, "isEncoderSupported"

    .line 518
    .line 519
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 520
    .line 521
    .line 522
    move-result v0

    .line 523
    if-nez v0, :cond_15

    .line 524
    .line 525
    goto/16 :goto_13

    .line 526
    .line 527
    :cond_15
    const-string v0, "encoder"

    .line 528
    .line 529
    invoke-virtual {p1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object p1

    .line 533
    check-cast p1, Ljava/lang/String;

    .line 534
    .line 535
    sget-object v0, LI2/a;->l:LL1/g;

    .line 536
    .line 537
    const-string v0, "aacLc"

    .line 538
    .line 539
    invoke-static {p1, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    move-result v0

    .line 543
    const-string v1, "audio/raw"

    .line 544
    .line 545
    if-nez v0, :cond_1c

    .line 546
    .line 547
    const-string v0, "aacEld"

    .line 548
    .line 549
    invoke-static {p1, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 550
    .line 551
    .line 552
    move-result v0

    .line 553
    if-nez v0, :cond_1c

    .line 554
    .line 555
    const-string v0, "aacHe"

    .line 556
    .line 557
    invoke-static {p1, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 558
    .line 559
    .line 560
    move-result v0

    .line 561
    if-eqz v0, :cond_16

    .line 562
    .line 563
    goto :goto_6

    .line 564
    :cond_16
    const-string v0, "amrNb"

    .line 565
    .line 566
    invoke-static {p1, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 567
    .line 568
    .line 569
    move-result v0

    .line 570
    if-eqz v0, :cond_17

    .line 571
    .line 572
    const-string v5, "audio/3gpp"

    .line 573
    .line 574
    goto :goto_7

    .line 575
    :cond_17
    const-string v0, "amrWb"

    .line 576
    .line 577
    invoke-static {p1, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    move-result v0

    .line 581
    if-eqz v0, :cond_18

    .line 582
    .line 583
    const-string v5, "audio/amr-wb"

    .line 584
    .line 585
    goto :goto_7

    .line 586
    :cond_18
    const-string v0, "wav"

    .line 587
    .line 588
    invoke-static {p1, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 589
    .line 590
    .line 591
    move-result v0

    .line 592
    if-nez v0, :cond_1b

    .line 593
    .line 594
    const-string v0, "pcm16bits"

    .line 595
    .line 596
    invoke-static {p1, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 597
    .line 598
    .line 599
    move-result v0

    .line 600
    if-eqz v0, :cond_19

    .line 601
    .line 602
    goto :goto_5

    .line 603
    :cond_19
    const-string v0, "opus"

    .line 604
    .line 605
    invoke-static {p1, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 606
    .line 607
    .line 608
    move-result v0

    .line 609
    if-eqz v0, :cond_1a

    .line 610
    .line 611
    const-string v5, "audio/opus"

    .line 612
    .line 613
    goto :goto_7

    .line 614
    :cond_1a
    const-string v0, "flac"

    .line 615
    .line 616
    invoke-static {p1, v0}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 617
    .line 618
    .line 619
    move-result p1

    .line 620
    if-eqz p1, :cond_1d

    .line 621
    .line 622
    const-string v5, "audio/flac"

    .line 623
    .line 624
    goto :goto_7

    .line 625
    :cond_1b
    :goto_5
    move-object v5, v1

    .line 626
    goto :goto_7

    .line 627
    :cond_1c
    :goto_6
    const-string v5, "audio/mp4a-latm"

    .line 628
    .line 629
    :cond_1d
    :goto_7
    if-nez v5, :cond_1f

    .line 630
    .line 631
    :cond_1e
    move v7, v8

    .line 632
    goto :goto_a

    .line 633
    :cond_1f
    invoke-virtual {v5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 634
    .line 635
    .line 636
    move-result p1

    .line 637
    if-eqz p1, :cond_20

    .line 638
    .line 639
    goto :goto_a

    .line 640
    :cond_20
    new-instance p1, Landroid/media/MediaCodecList;

    .line 641
    .line 642
    invoke-direct {p1, v8}, Landroid/media/MediaCodecList;-><init>(I)V

    .line 643
    .line 644
    .line 645
    invoke-virtual {p1}, Landroid/media/MediaCodecList;->getCodecInfos()[Landroid/media/MediaCodecInfo;

    .line 646
    .line 647
    .line 648
    move-result-object p1

    .line 649
    const-string v0, "getCodecInfos(...)"

    .line 650
    .line 651
    invoke-static {p1, v0}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 652
    .line 653
    .line 654
    array-length v0, p1

    .line 655
    move v1, v8

    .line 656
    :goto_8
    if-ge v1, v0, :cond_1e

    .line 657
    .line 658
    aget-object v2, p1, v1

    .line 659
    .line 660
    invoke-virtual {v2}, Landroid/media/MediaCodecInfo;->isEncoder()Z

    .line 661
    .line 662
    .line 663
    move-result v3

    .line 664
    if-eqz v3, :cond_22

    .line 665
    .line 666
    invoke-virtual {v2}, Landroid/media/MediaCodecInfo;->getSupportedTypes()[Ljava/lang/String;

    .line 667
    .line 668
    .line 669
    move-result-object v2

    .line 670
    const-string v3, "getSupportedTypes(...)"

    .line 671
    .line 672
    invoke-static {v2, v3}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 673
    .line 674
    .line 675
    array-length v3, v2

    .line 676
    move v4, v8

    .line 677
    :goto_9
    if-ge v4, v3, :cond_22

    .line 678
    .line 679
    aget-object v6, v2, v4

    .line 680
    .line 681
    invoke-static {v6, v5}, LT3/o;->U(Ljava/lang/String;Ljava/lang/String;)Z

    .line 682
    .line 683
    .line 684
    move-result v6

    .line 685
    if-eqz v6, :cond_21

    .line 686
    .line 687
    goto :goto_a

    .line 688
    :cond_21
    add-int/lit8 v4, v4, 0x1

    .line 689
    .line 690
    goto :goto_9

    .line 691
    :cond_22
    add-int/lit8 v1, v1, 0x1

    .line 692
    .line 693
    goto :goto_8

    .line 694
    :goto_a
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 695
    .line 696
    .line 697
    move-result-object p1

    .line 698
    check-cast p2, LM2/f;

    .line 699
    .line 700
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 701
    .line 702
    .line 703
    return-void

    .line 704
    :sswitch_5
    const-string v3, "start"

    .line 705
    .line 706
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 707
    .line 708
    .line 709
    move-result v2

    .line 710
    if-nez v2, :cond_23

    .line 711
    .line 712
    goto/16 :goto_13

    .line 713
    .line 714
    :cond_23
    invoke-static {p1, v1}, Lk2/a;->s(Lh3/m;Landroid/content/Context;)LI2/c;

    .line 715
    .line 716
    .line 717
    move-result-object p1

    .line 718
    check-cast p2, LM2/f;

    .line 719
    .line 720
    invoke-virtual {v0, p1, p2}, LB2/g;->c(LI2/c;LM2/f;)V

    .line 721
    .line 722
    .line 723
    return-void

    .line 724
    :sswitch_6
    const-string p1, "pause"

    .line 725
    .line 726
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 727
    .line 728
    .line 729
    move-result p1

    .line 730
    if-nez p1, :cond_24

    .line 731
    .line 732
    goto/16 :goto_13

    .line 733
    .line 734
    :cond_24
    :try_start_1
    iget-object p1, v0, LB2/g;->g:LJ2/c;

    .line 735
    .line 736
    if-eqz p1, :cond_25

    .line 737
    .line 738
    invoke-interface {p1}, LJ2/c;->pause()V

    .line 739
    .line 740
    .line 741
    goto :goto_b

    .line 742
    :catch_1
    move-exception p1

    .line 743
    goto :goto_c

    .line 744
    :cond_25
    :goto_b
    move-object p1, p2

    .line 745
    check-cast p1, LM2/f;

    .line 746
    .line 747
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 748
    .line 749
    .line 750
    goto/16 :goto_12

    .line 751
    .line 752
    :goto_c
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 753
    .line 754
    .line 755
    move-result-object v0

    .line 756
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 757
    .line 758
    .line 759
    move-result-object p1

    .line 760
    check-cast p2, LM2/f;

    .line 761
    .line 762
    invoke-virtual {p2, v4, v0, p1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 763
    .line 764
    .line 765
    goto/16 :goto_12

    .line 766
    .line 767
    :sswitch_7
    const-string p1, "stop"

    .line 768
    .line 769
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 770
    .line 771
    .line 772
    move-result p1

    .line 773
    if-nez p1, :cond_26

    .line 774
    .line 775
    goto/16 :goto_13

    .line 776
    .line 777
    :cond_26
    :try_start_2
    iget-object p1, v0, LB2/g;->g:LJ2/c;

    .line 778
    .line 779
    if-nez p1, :cond_27

    .line 780
    .line 781
    move-object p1, p2

    .line 782
    check-cast p1, LM2/f;

    .line 783
    .line 784
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V

    .line 785
    .line 786
    .line 787
    goto/16 :goto_12

    .line 788
    .line 789
    :cond_27
    new-instance v0, LB2/d;

    .line 790
    .line 791
    move-object v1, p2

    .line 792
    check-cast v1, LM2/f;

    .line 793
    .line 794
    invoke-direct {v0, v8, v1}, LB2/d;-><init>(ILjava/lang/Object;)V

    .line 795
    .line 796
    .line 797
    invoke-interface {p1, v0}, LJ2/c;->f(Lkotlin/jvm/functions/Function1;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 798
    .line 799
    .line 800
    goto/16 :goto_12

    .line 801
    .line 802
    :catch_2
    move-exception p1

    .line 803
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 804
    .line 805
    .line 806
    move-result-object v0

    .line 807
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 808
    .line 809
    .line 810
    move-result-object p1

    .line 811
    check-cast p2, LM2/f;

    .line 812
    .line 813
    invoke-virtual {p2, v4, v0, p1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 814
    .line 815
    .line 816
    goto/16 :goto_12

    .line 817
    .line 818
    :sswitch_8
    const-string p1, "isPaused"

    .line 819
    .line 820
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 821
    .line 822
    .line 823
    move-result p1

    .line 824
    if-nez p1, :cond_28

    .line 825
    .line 826
    goto/16 :goto_13

    .line 827
    .line 828
    :cond_28
    iget-object p1, v0, LB2/g;->g:LJ2/c;

    .line 829
    .line 830
    if-eqz p1, :cond_29

    .line 831
    .line 832
    invoke-interface {p1}, LJ2/c;->e()Z

    .line 833
    .line 834
    .line 835
    move-result v8

    .line 836
    :cond_29
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 837
    .line 838
    .line 839
    move-result-object p1

    .line 840
    check-cast p2, LM2/f;

    .line 841
    .line 842
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 843
    .line 844
    .line 845
    return-void

    .line 846
    :sswitch_9
    const-string p1, "resume"

    .line 847
    .line 848
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 849
    .line 850
    .line 851
    move-result p1

    .line 852
    if-nez p1, :cond_2a

    .line 853
    .line 854
    goto/16 :goto_13

    .line 855
    .line 856
    :cond_2a
    :try_start_3
    iget-object p1, v0, LB2/g;->g:LJ2/c;

    .line 857
    .line 858
    if-eqz p1, :cond_2b

    .line 859
    .line 860
    invoke-interface {p1}, LJ2/c;->resume()V

    .line 861
    .line 862
    .line 863
    goto :goto_d

    .line 864
    :catch_3
    move-exception p1

    .line 865
    goto :goto_e

    .line 866
    :cond_2b
    :goto_d
    move-object p1, p2

    .line 867
    check-cast p1, LM2/f;

    .line 868
    .line 869
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 870
    .line 871
    .line 872
    goto :goto_12

    .line 873
    :goto_e
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 874
    .line 875
    .line 876
    move-result-object v0

    .line 877
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 878
    .line 879
    .line 880
    move-result-object p1

    .line 881
    check-cast p2, LM2/f;

    .line 882
    .line 883
    invoke-virtual {p2, v4, v0, p1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 884
    .line 885
    .line 886
    goto :goto_12

    .line 887
    :sswitch_a
    const-string p1, "cancel"

    .line 888
    .line 889
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 890
    .line 891
    .line 892
    move-result p1

    .line 893
    if-nez p1, :cond_2c

    .line 894
    .line 895
    goto :goto_13

    .line 896
    :cond_2c
    :try_start_4
    iget-object p1, v0, LB2/g;->g:LJ2/c;

    .line 897
    .line 898
    if-eqz p1, :cond_2d

    .line 899
    .line 900
    invoke-interface {p1}, LJ2/c;->cancel()V

    .line 901
    .line 902
    .line 903
    goto :goto_f

    .line 904
    :catch_4
    move-exception p1

    .line 905
    goto :goto_10

    .line 906
    :cond_2d
    :goto_f
    move-object p1, p2

    .line 907
    check-cast p1, LM2/f;

    .line 908
    .line 909
    invoke-virtual {p1, v5}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 910
    .line 911
    .line 912
    goto :goto_11

    .line 913
    :goto_10
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 914
    .line 915
    .line 916
    move-result-object v1

    .line 917
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 918
    .line 919
    .line 920
    move-result-object p1

    .line 921
    check-cast p2, LM2/f;

    .line 922
    .line 923
    invoke-virtual {p2, v4, v1, p1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 924
    .line 925
    .line 926
    :goto_11
    iget-object p1, v0, LB2/g;->h:LT2/d;

    .line 927
    .line 928
    invoke-virtual {p1}, LT2/d;->x()V

    .line 929
    .line 930
    .line 931
    :goto_12
    return-void

    .line 932
    :sswitch_b
    const-string v3, "startStream"

    .line 933
    .line 934
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 935
    .line 936
    .line 937
    move-result v2

    .line 938
    if-nez v2, :cond_2e

    .line 939
    .line 940
    goto :goto_13

    .line 941
    :cond_2e
    invoke-static {p1, v1}, Lk2/a;->s(Lh3/m;Landroid/content/Context;)LI2/c;

    .line 942
    .line 943
    .line 944
    move-result-object p1

    .line 945
    iget-boolean v1, p1, LI2/c;->i:Z

    .line 946
    .line 947
    if-nez v1, :cond_2f

    .line 948
    .line 949
    check-cast p2, LM2/f;

    .line 950
    .line 951
    invoke-virtual {v0, p1, p2}, LB2/g;->c(LI2/c;LM2/f;)V

    .line 952
    .line 953
    .line 954
    return-void

    .line 955
    :cond_2f
    new-instance p1, Ljava/lang/Exception;

    .line 956
    .line 957
    const-string p2, "Cannot stream audio while using the legacy recorder"

    .line 958
    .line 959
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 960
    .line 961
    .line 962
    throw p1

    .line 963
    :sswitch_c
    const-string p1, "isRecording"

    .line 964
    .line 965
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 966
    .line 967
    .line 968
    move-result p1

    .line 969
    if-nez p1, :cond_30

    .line 970
    .line 971
    goto :goto_13

    .line 972
    :cond_30
    iget-object p1, v0, LB2/g;->g:LJ2/c;

    .line 973
    .line 974
    if-eqz p1, :cond_31

    .line 975
    .line 976
    invoke-interface {p1}, LJ2/c;->isRecording()Z

    .line 977
    .line 978
    .line 979
    move-result v8

    .line 980
    :cond_31
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 981
    .line 982
    .line 983
    move-result-object p1

    .line 984
    check-cast p2, LM2/f;

    .line 985
    .line 986
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 987
    .line 988
    .line 989
    return-void

    .line 990
    :cond_32
    :goto_13
    check-cast p2, LM2/f;

    .line 991
    .line 992
    invoke-virtual {p2}, LM2/f;->a()V

    .line 993
    .line 994
    .line 995
    return-void

    .line 996
    :cond_33
    :goto_14
    const-string p1, "Call missing mandatory parameter recorderId."

    .line 997
    .line 998
    check-cast p2, LM2/f;

    .line 999
    .line 1000
    invoke-virtual {p2, v4, p1, v5}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1001
    .line 1002
    .line 1003
    return-void

    .line 1004
    nop

    .line 1005
    :sswitch_data_0
    .sparse-switch
        -0x7e8a4019 -> :sswitch_c
        -0x6f3b517e -> :sswitch_b
        -0x5185d186 -> :sswitch_a
        -0x37b237d3 -> :sswitch_9
        -0x13267508 -> :sswitch_8
        0x360802 -> :sswitch_7
        0x65825f6 -> :sswitch_6
        0x68ac462 -> :sswitch_5
        0x6e92c3c -> :sswitch_4
        0xa3e3c09 -> :sswitch_3
        0x30177d71 -> :sswitch_2
        0x4b3f0dcd -> :sswitch_1
        0x63a5261f -> :sswitch_0
    .end sparse-switch

    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_4
        :pswitch_4
        :pswitch_1
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_3
        :pswitch_3
    .end packed-switch
.end method
