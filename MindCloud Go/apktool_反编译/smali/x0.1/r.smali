.class public final Lx0/r;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final r:Ll1/b;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lx0/p;

.field public final c:Landroid/util/SparseArray;

.field public final d:Z

.field public final e:Lx0/c;

.field public final f:LX/B;

.field public final g:Ljava/util/concurrent/CopyOnWriteArraySet;

.field public final h:J

.field public final i:Lx0/u;

.field public j:LT0/g;

.field public k:LX/D;

.field public l:Landroid/util/Pair;

.field public m:I

.field public n:I

.field public o:J

.field public p:Z

.field public q:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ll1/b;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ll1/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lx0/r;->r:Ll1/b;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lb3/c;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lb3/c;->d:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v0, Landroid/content/Context;

    .line 7
    .line 8
    iput-object v0, p0, Lx0/r;->a:Landroid/content/Context;

    .line 9
    .line 10
    new-instance v0, LT0/g;

    .line 11
    .line 12
    invoke-direct {v0}, LT0/g;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lx0/r;->j:LT0/g;

    .line 16
    .line 17
    iget-object v0, p1, Lb3/c;->f:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lx0/p;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lx0/r;->b:Lx0/p;

    .line 25
    .line 26
    new-instance v0, Landroid/util/SparseArray;

    .line 27
    .line 28
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lx0/r;->c:Landroid/util/SparseArray;

    .line 32
    .line 33
    sget-object v0, Lv2/I;->l:Lv2/G;

    .line 34
    .line 35
    sget-object v0, Lv2/a0;->o:Lv2/a0;

    .line 36
    .line 37
    iget-boolean v0, p1, Lb3/c;->a:Z

    .line 38
    .line 39
    iput-boolean v0, p0, Lx0/r;->d:Z

    .line 40
    .line 41
    iget-object v0, p1, Lb3/c;->g:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, LX/B;

    .line 44
    .line 45
    iput-object v0, p0, Lx0/r;->f:LX/B;

    .line 46
    .line 47
    iget-wide v1, p1, Lb3/c;->c:J

    .line 48
    .line 49
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    cmp-long v5, v1, v3

    .line 55
    .line 56
    if-eqz v5, :cond_0

    .line 57
    .line 58
    neg-long v1, v1

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    move-wide v1, v3

    .line 61
    :goto_0
    iput-wide v1, p0, Lx0/r;->h:J

    .line 62
    .line 63
    iget-object v1, p1, Lb3/c;->h:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v1, Lx0/u;

    .line 66
    .line 67
    iput-object v1, p0, Lx0/r;->i:Lx0/u;

    .line 68
    .line 69
    new-instance v2, Lx0/c;

    .line 70
    .line 71
    iget-object p1, p1, Lb3/c;->e:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p1, Lx0/t;

    .line 74
    .line 75
    invoke-direct {v2, p1, v1, v0}, Lx0/c;-><init>(Lx0/t;Lx0/u;LX/B;)V

    .line 76
    .line 77
    .line 78
    iput-object v2, p0, Lx0/r;->e:Lx0/c;

    .line 79
    .line 80
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 81
    .line 82
    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object p1, p0, Lx0/r;->g:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 86
    .line 87
    new-instance p1, LU/o;

    .line 88
    .line 89
    invoke-direct {p1}, LU/o;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1}, LU/o;->a()LU/p;

    .line 93
    .line 94
    .line 95
    iput-wide v3, p0, Lx0/r;->o:J

    .line 96
    .line 97
    const/4 p1, -0x1

    .line 98
    iput p1, p0, Lx0/r;->q:I

    .line 99
    .line 100
    const/4 p1, 0x0

    .line 101
    iput p1, p0, Lx0/r;->n:I

    .line 102
    .line 103
    return-void
.end method
