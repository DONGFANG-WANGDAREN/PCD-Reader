.class public final LR1/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LC1/l;

.field public b:Z

.field public c:LU2/a;

.field public d:LU2/a;

.field public e:LU2/a;

.field public f:LU2/a;

.field public g:LT1/b;

.field public h:I

.field public i:Z

.field public j:Z

.field public k:Ljava/lang/String;

.field public l:Z

.field public m:Z

.field public n:LY1/a;

.field public o:Z

.field public p:Z

.field public q:Z

.field public final synthetic r:LR1/h;


# direct methods
.method public constructor <init>(LR1/h;LC1/l;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR1/g;->r:LR1/h;

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LR1/g;->b:Z

    .line 8
    .line 9
    new-instance v1, LT1/a;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, v1, LT1/a;->a:LR1/h;

    .line 15
    .line 16
    iput-object v1, p0, LR1/g;->g:LT1/b;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    iput p1, p0, LR1/g;->h:I

    .line 20
    .line 21
    iput-boolean p1, p0, LR1/g;->i:Z

    .line 22
    .line 23
    iput-boolean p1, p0, LR1/g;->j:Z

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    iput-object v1, p0, LR1/g;->k:Ljava/lang/String;

    .line 27
    .line 28
    iput-boolean v0, p0, LR1/g;->l:Z

    .line 29
    .line 30
    iput-boolean p1, p0, LR1/g;->m:Z

    .line 31
    .line 32
    sget-object v0, LY1/a;->k:LY1/a;

    .line 33
    .line 34
    iput-object v0, p0, LR1/g;->n:LY1/a;

    .line 35
    .line 36
    iput-boolean p1, p0, LR1/g;->o:Z

    .line 37
    .line 38
    iput-boolean p1, p0, LR1/g;->p:Z

    .line 39
    .line 40
    iput-boolean p1, p0, LR1/g;->q:Z

    .line 41
    .line 42
    iput-object p2, p0, LR1/g;->a:LC1/l;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .line 1
    iget-object v0, p0, LR1/g;->r:LR1/h;

    .line 2
    .line 3
    iget-boolean v1, v0, LR1/h;->U:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iput-object p0, v0, LR1/h;->V:LR1/g;

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, LR1/h;->p()V

    .line 11
    .line 12
    .line 13
    iget-object v1, v0, LR1/h;->A:LQ2/b;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    iget-object v1, v0, LR1/h;->A:LQ2/b;

    .line 19
    .line 20
    iget-object v2, p0, LR1/g;->c:LU2/a;

    .line 21
    .line 22
    iput-object v2, v1, LQ2/b;->k:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object v1, v0, LR1/h;->A:LQ2/b;

    .line 28
    .line 29
    iget-object v2, p0, LR1/g;->d:LU2/a;

    .line 30
    .line 31
    iput-object v2, v1, LQ2/b;->n:Ljava/lang/Object;

    .line 32
    .line 33
    iget-object v2, p0, LR1/g;->e:LU2/a;

    .line 34
    .line 35
    iput-object v2, v1, LQ2/b;->m:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    iget-object v1, v0, LR1/h;->A:LQ2/b;

    .line 41
    .line 42
    iget-object v2, p0, LR1/g;->f:LU2/a;

    .line 43
    .line 44
    iput-object v2, v1, LQ2/b;->l:Ljava/lang/Object;

    .line 45
    .line 46
    iget-object v2, p0, LR1/g;->g:LT1/b;

    .line 47
    .line 48
    iput-object v2, v1, LQ2/b;->o:Ljava/lang/Object;

    .line 49
    .line 50
    iget-boolean v1, p0, LR1/g;->b:Z

    .line 51
    .line 52
    invoke-virtual {v0, v1}, LR1/h;->setSwipeEnabled(Z)V

    .line 53
    .line 54
    .line 55
    iget-boolean v1, p0, LR1/g;->q:Z

    .line 56
    .line 57
    invoke-virtual {v0, v1}, LR1/h;->setNightMode(Z)V

    .line 58
    .line 59
    .line 60
    const/4 v1, 0x1

    .line 61
    iput-boolean v1, v0, LR1/h;->H:Z

    .line 62
    .line 63
    iget v2, p0, LR1/g;->h:I

    .line 64
    .line 65
    invoke-static {v0, v2}, LR1/h;->b(LR1/h;I)V

    .line 66
    .line 67
    .line 68
    iget-boolean v2, p0, LR1/g;->i:Z

    .line 69
    .line 70
    xor-int/2addr v1, v2

    .line 71
    invoke-static {v0, v1}, LR1/h;->c(LR1/h;Z)V

    .line 72
    .line 73
    .line 74
    iget-boolean v1, p0, LR1/g;->j:Z

    .line 75
    .line 76
    iput-boolean v1, v0, LR1/h;->M:Z

    .line 77
    .line 78
    invoke-static {v0}, LR1/h;->d(LR1/h;)V

    .line 79
    .line 80
    .line 81
    iget-boolean v1, p0, LR1/g;->l:Z

    .line 82
    .line 83
    iput-boolean v1, v0, LR1/h;->O:Z

    .line 84
    .line 85
    invoke-static {v0}, LR1/h;->e(LR1/h;)V

    .line 86
    .line 87
    .line 88
    iget-boolean v1, p0, LR1/g;->m:Z

    .line 89
    .line 90
    invoke-static {v0, v1}, LR1/h;->f(LR1/h;Z)V

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, LR1/g;->n:LY1/a;

    .line 94
    .line 95
    invoke-static {v0, v1}, LR1/h;->g(LR1/h;LY1/a;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v0}, LR1/h;->a(LR1/h;)V

    .line 99
    .line 100
    .line 101
    iget-boolean v1, p0, LR1/g;->p:Z

    .line 102
    .line 103
    invoke-virtual {v0, v1}, LR1/h;->setPageSnap(Z)V

    .line 104
    .line 105
    .line 106
    iget-boolean v1, p0, LR1/g;->o:Z

    .line 107
    .line 108
    invoke-virtual {v0, v1}, LR1/h;->setPageFling(Z)V

    .line 109
    .line 110
    .line 111
    iget-object v1, p0, LR1/g;->k:Ljava/lang/String;

    .line 112
    .line 113
    iget-boolean v2, v0, LR1/h;->v:Z

    .line 114
    .line 115
    if-eqz v2, :cond_1

    .line 116
    .line 117
    const/4 v2, 0x0

    .line 118
    iput-boolean v2, v0, LR1/h;->v:Z

    .line 119
    .line 120
    new-instance v3, LR1/e;

    .line 121
    .line 122
    iget-object v4, v0, LR1/h;->K:Lcom/shockwave/pdfium/PdfiumCore;

    .line 123
    .line 124
    invoke-direct {v3}, Landroid/os/AsyncTask;-><init>()V

    .line 125
    .line 126
    .line 127
    iget-object v5, p0, LR1/g;->a:LC1/l;

    .line 128
    .line 129
    iput-object v5, v3, LR1/e;->e:LC1/l;

    .line 130
    .line 131
    iput-boolean v2, v3, LR1/e;->a:Z

    .line 132
    .line 133
    new-instance v5, Ljava/lang/ref/WeakReference;

    .line 134
    .line 135
    invoke-direct {v5, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    iput-object v5, v3, LR1/e;->b:Ljava/lang/ref/WeakReference;

    .line 139
    .line 140
    iput-object v1, v3, LR1/e;->d:Ljava/lang/String;

    .line 141
    .line 142
    iput-object v4, v3, LR1/e;->c:Lcom/shockwave/pdfium/PdfiumCore;

    .line 143
    .line 144
    iput-object v3, v0, LR1/h;->w:LR1/e;

    .line 145
    .line 146
    sget-object v0, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    .line 147
    .line 148
    new-array v1, v2, [Ljava/lang/Void;

    .line 149
    .line 150
    invoke-virtual {v3, v0, v1}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 155
    .line 156
    const-string v1, "Don\'t call load on a PDF View without recycling it first."

    .line 157
    .line 158
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    throw v0
.end method
