.class public final LX/z;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lb0/E;

.field public final b:LX/u;

.field public final c:Lb0/z;

.field public final d:LX/B;

.field public final e:LU/Q;

.field public final f:LX/D;

.field public final g:LX/v;

.field public final h:LX/w;

.field public final i:LX/x;

.field public final j:LX/y;


# direct methods
.method public constructor <init>(Lb0/E;Lb0/z;LX/B;IIII)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/z;->a:Lb0/E;

    .line 5
    .line 6
    iput-object p2, p0, LX/z;->c:Lb0/z;

    .line 7
    .line 8
    iput-object p3, p0, LX/z;->d:LX/B;

    .line 9
    .line 10
    new-instance p2, LU/Q;

    .line 11
    .line 12
    invoke-direct {p2}, LU/Q;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p2, p0, LX/z;->e:LU/Q;

    .line 16
    .line 17
    iget-object p2, p1, Lb0/E;->u:Landroid/os/Looper;

    .line 18
    .line 19
    new-instance v0, LX/j;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-direct {v0, v1, p0}, LX/j;-><init>(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p3, p2, v0}, LX/B;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)LX/D;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iput-object p2, p0, LX/z;->f:LX/D;

    .line 30
    .line 31
    new-instance p2, LX/v;

    .line 32
    .line 33
    invoke-direct {p2, p0, p4}, LX/v;-><init>(LX/z;I)V

    .line 34
    .line 35
    .line 36
    iput-object p2, p0, LX/z;->g:LX/v;

    .line 37
    .line 38
    new-instance p2, LX/w;

    .line 39
    .line 40
    invoke-direct {p2, p0, p5}, LX/w;-><init>(LX/z;I)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, LX/z;->h:LX/w;

    .line 44
    .line 45
    new-instance p2, LX/x;

    .line 46
    .line 47
    invoke-direct {p2, p0, p6}, LX/x;-><init>(LX/z;I)V

    .line 48
    .line 49
    .line 50
    iput-object p2, p0, LX/z;->i:LX/x;

    .line 51
    .line 52
    new-instance p2, LX/y;

    .line 53
    .line 54
    invoke-direct {p2, p0, p7}, LX/y;-><init>(LX/z;I)V

    .line 55
    .line 56
    .line 57
    iput-object p2, p0, LX/z;->j:LX/y;

    .line 58
    .line 59
    new-instance p2, LX/u;

    .line 60
    .line 61
    invoke-direct {p2, p0}, LX/u;-><init>(LX/z;)V

    .line 62
    .line 63
    .line 64
    iput-object p2, p0, LX/z;->b:LX/u;

    .line 65
    .line 66
    iget-object p1, p1, Lb0/E;->n:LX/n;

    .line 67
    .line 68
    invoke-virtual {p1, p2}, LX/n;->a(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method
