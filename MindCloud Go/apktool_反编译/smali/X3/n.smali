.class public final LX3/n;
.super LB3/c;


# instance fields
.field public n:Lp3/m;

.field public synthetic o:Ljava/lang/Object;

.field public p:I

.field public final synthetic q:Lp3/m;

.field public r:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lp3/m;Lz3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX3/n;->q:Lp3/m;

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
    iput-object p1, p0, LX3/n;->o:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LX3/n;->p:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LX3/n;->p:I

    .line 9
    .line 10
    iget-object p1, p0, LX3/n;->q:Lp3/m;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lp3/m;->b(Ljava/lang/Object;Lz3/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
