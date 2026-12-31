.class public final Lp3/u;
.super LB3/c;
.source "SourceFile"


# instance fields
.field public n:Ljava/util/Set;

.field public o:Ljava/util/Map;

.field public p:Ljava/util/Iterator;

.field public q:LN/e;

.field public r:I

.field public synthetic s:Ljava/lang/Object;

.field public final synthetic t:Lp3/I;

.field public u:I


# direct methods
.method public constructor <init>(Lp3/I;LB3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp3/u;->t:Lp3/I;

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
    iput-object p1, p0, Lp3/u;->s:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lp3/u;->u:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lp3/u;->u:I

    .line 9
    .line 10
    iget-object p1, p0, Lp3/u;->t:Lp3/I;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, Lp3/I;->b(Lp3/I;Ljava/util/List;LB3/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
