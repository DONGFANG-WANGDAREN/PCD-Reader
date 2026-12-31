.class public LU/X;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:Z

.field public h:Z

.field public i:Lv2/I;

.field public j:Lv2/I;

.field public k:Lv2/I;

.field public l:Lv2/I;

.field public m:Lv2/I;

.field public n:I

.field public o:I

.field public p:Lv2/I;

.field public q:LU/W;

.field public r:Lv2/I;

.field public s:Z

.field public t:Lv2/I;

.field public u:Ljava/util/HashMap;

.field public v:Ljava/util/HashSet;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7fffffff

    .line 5
    .line 6
    .line 7
    iput v0, p0, LU/X;->a:I

    .line 8
    .line 9
    iput v0, p0, LU/X;->b:I

    .line 10
    .line 11
    iput v0, p0, LU/X;->c:I

    .line 12
    .line 13
    iput v0, p0, LU/X;->d:I

    .line 14
    .line 15
    iput v0, p0, LU/X;->e:I

    .line 16
    .line 17
    iput v0, p0, LU/X;->f:I

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    iput-boolean v1, p0, LU/X;->g:Z

    .line 21
    .line 22
    iput-boolean v1, p0, LU/X;->h:Z

    .line 23
    .line 24
    sget-object v2, Lv2/I;->l:Lv2/G;

    .line 25
    .line 26
    sget-object v2, Lv2/a0;->o:Lv2/a0;

    .line 27
    .line 28
    iput-object v2, p0, LU/X;->i:Lv2/I;

    .line 29
    .line 30
    iput-object v2, p0, LU/X;->j:Lv2/I;

    .line 31
    .line 32
    iput-object v2, p0, LU/X;->k:Lv2/I;

    .line 33
    .line 34
    iput-object v2, p0, LU/X;->l:Lv2/I;

    .line 35
    .line 36
    iput-object v2, p0, LU/X;->m:Lv2/I;

    .line 37
    .line 38
    iput v0, p0, LU/X;->n:I

    .line 39
    .line 40
    iput v0, p0, LU/X;->o:I

    .line 41
    .line 42
    iput-object v2, p0, LU/X;->p:Lv2/I;

    .line 43
    .line 44
    sget-object v0, LU/W;->a:LU/W;

    .line 45
    .line 46
    iput-object v0, p0, LU/X;->q:LU/W;

    .line 47
    .line 48
    iput-object v2, p0, LU/X;->r:Lv2/I;

    .line 49
    .line 50
    iput-boolean v1, p0, LU/X;->s:Z

    .line 51
    .line 52
    iput-object v2, p0, LU/X;->t:Lv2/I;

    .line 53
    .line 54
    new-instance v0, Ljava/util/HashMap;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, LU/X;->u:Ljava/util/HashMap;

    .line 60
    .line 61
    new-instance v0, Ljava/util/HashSet;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, LU/X;->v:Ljava/util/HashSet;

    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public final a(LU/Y;)V
    .locals 2

    .line 1
    iget v0, p1, LU/Y;->a:I

    .line 2
    .line 3
    iput v0, p0, LU/X;->a:I

    .line 4
    .line 5
    iget v0, p1, LU/Y;->b:I

    .line 6
    .line 7
    iput v0, p0, LU/X;->b:I

    .line 8
    .line 9
    iget v0, p1, LU/Y;->c:I

    .line 10
    .line 11
    iput v0, p0, LU/X;->c:I

    .line 12
    .line 13
    iget v0, p1, LU/Y;->d:I

    .line 14
    .line 15
    iput v0, p0, LU/X;->d:I

    .line 16
    .line 17
    iget v0, p1, LU/Y;->e:I

    .line 18
    .line 19
    iput v0, p0, LU/X;->e:I

    .line 20
    .line 21
    iget v0, p1, LU/Y;->f:I

    .line 22
    .line 23
    iput v0, p0, LU/X;->f:I

    .line 24
    .line 25
    iget-boolean v0, p1, LU/Y;->g:Z

    .line 26
    .line 27
    iput-boolean v0, p0, LU/X;->g:Z

    .line 28
    .line 29
    iget-boolean v0, p1, LU/Y;->h:Z

    .line 30
    .line 31
    iput-boolean v0, p0, LU/X;->h:Z

    .line 32
    .line 33
    iget-object v0, p1, LU/Y;->j:Lv2/I;

    .line 34
    .line 35
    iput-object v0, p0, LU/X;->j:Lv2/I;

    .line 36
    .line 37
    iget-object v0, p1, LU/Y;->i:Lv2/I;

    .line 38
    .line 39
    iput-object v0, p0, LU/X;->i:Lv2/I;

    .line 40
    .line 41
    iget-object v0, p1, LU/Y;->k:Lv2/I;

    .line 42
    .line 43
    iput-object v0, p0, LU/X;->k:Lv2/I;

    .line 44
    .line 45
    iget-object v0, p1, LU/Y;->l:Lv2/I;

    .line 46
    .line 47
    iput-object v0, p0, LU/X;->l:Lv2/I;

    .line 48
    .line 49
    iget-object v0, p1, LU/Y;->m:Lv2/I;

    .line 50
    .line 51
    iput-object v0, p0, LU/X;->m:Lv2/I;

    .line 52
    .line 53
    iget v0, p1, LU/Y;->n:I

    .line 54
    .line 55
    iput v0, p0, LU/X;->n:I

    .line 56
    .line 57
    iget v0, p1, LU/Y;->o:I

    .line 58
    .line 59
    iput v0, p0, LU/X;->o:I

    .line 60
    .line 61
    iget-object v0, p1, LU/Y;->p:Lv2/I;

    .line 62
    .line 63
    iput-object v0, p0, LU/X;->p:Lv2/I;

    .line 64
    .line 65
    iget-object v0, p1, LU/Y;->q:LU/W;

    .line 66
    .line 67
    iput-object v0, p0, LU/X;->q:LU/W;

    .line 68
    .line 69
    iget-object v0, p1, LU/Y;->r:Lv2/I;

    .line 70
    .line 71
    iput-object v0, p0, LU/X;->r:Lv2/I;

    .line 72
    .line 73
    iget-boolean v0, p1, LU/Y;->t:Z

    .line 74
    .line 75
    iput-boolean v0, p0, LU/X;->s:Z

    .line 76
    .line 77
    iget-object v0, p1, LU/Y;->s:Lv2/I;

    .line 78
    .line 79
    iput-object v0, p0, LU/X;->t:Lv2/I;

    .line 80
    .line 81
    new-instance v0, Ljava/util/HashSet;

    .line 82
    .line 83
    iget-object v1, p1, LU/Y;->v:Lv2/M;

    .line 84
    .line 85
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, LU/X;->v:Ljava/util/HashSet;

    .line 89
    .line 90
    new-instance v0, Ljava/util/HashMap;

    .line 91
    .line 92
    iget-object p1, p1, LU/Y;->u:Lv2/f0;

    .line 93
    .line 94
    invoke-direct {v0, p1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 95
    .line 96
    .line 97
    iput-object v0, p0, LU/X;->u:Ljava/util/HashMap;

    .line 98
    .line 99
    return-void
.end method
