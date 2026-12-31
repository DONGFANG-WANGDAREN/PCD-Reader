.class public final LX3/p;
.super LB3/c;
.source "SourceFile"


# instance fields
.field public n:LX3/q;

.field public o:LX3/e;

.field public p:LX3/s;

.field public q:LU3/O;

.field public r:Ljava/lang/Object;

.field public synthetic s:Ljava/lang/Object;

.field public final synthetic t:LX3/q;

.field public u:I


# direct methods
.method public constructor <init>(LX3/q;Lz3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX3/p;->t:LX3/q;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LB3/c;-><init>(Lz3/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LX3/p;->s:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LX3/p;->u:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LX3/p;->u:I

    .line 9
    .line 10
    iget-object p1, p0, LX3/p;->t:LX3/q;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LX3/q;->o(LX3/e;Lz3/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    sget-object p1, LA3/a;->k:LA3/a;

    .line 17
    .line 18
    return-object p1
.end method
