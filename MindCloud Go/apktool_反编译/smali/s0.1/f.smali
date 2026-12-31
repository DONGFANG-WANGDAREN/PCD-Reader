.class public abstract Ls0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv0/k;


# instance fields
.field public final k:J

.field public final l:LZ/k;

.field public final m:I

.field public final n:LU/p;

.field public final o:I

.field public final p:Ljava/lang/Object;

.field public final q:J

.field public final r:J

.field public final s:LZ/y;


# direct methods
.method public constructor <init>(LZ/h;LZ/k;ILU/p;ILjava/lang/Object;JJ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LZ/y;

    .line 5
    .line 6
    invoke-direct {v0, p1}, LZ/y;-><init>(LZ/h;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ls0/f;->s:LZ/y;

    .line 10
    .line 11
    iput-object p2, p0, Ls0/f;->l:LZ/k;

    .line 12
    .line 13
    iput p3, p0, Ls0/f;->m:I

    .line 14
    .line 15
    iput-object p4, p0, Ls0/f;->n:LU/p;

    .line 16
    .line 17
    iput p5, p0, Ls0/f;->o:I

    .line 18
    .line 19
    iput-object p6, p0, Ls0/f;->p:Ljava/lang/Object;

    .line 20
    .line 21
    iput-wide p7, p0, Ls0/f;->q:J

    .line 22
    .line 23
    iput-wide p9, p0, Ls0/f;->r:J

    .line 24
    .line 25
    sget-object p1, Lr0/t;->b:Ljava/util/concurrent/atomic/AtomicLong;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 28
    .line 29
    .line 30
    move-result-wide p1

    .line 31
    iput-wide p1, p0, Ls0/f;->k:J

    .line 32
    .line 33
    return-void
.end method
