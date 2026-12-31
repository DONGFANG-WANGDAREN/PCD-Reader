.class public final Li0/l;
.super Li0/p;
.source "SourceFile"


# instance fields
.field public final d:I

.field public final e:J

.field public final f:Z

.field public final g:Z

.field public final h:J

.field public final i:Z

.field public final j:I

.field public final k:J

.field public final l:I

.field public final m:J

.field public final n:J

.field public final o:Z

.field public final p:Z

.field public final q:LU/l;

.field public final r:Lv2/I;

.field public final s:Lv2/I;

.field public final t:Lv2/f0;

.field public final u:J

.field public final v:Li0/k;

.field public final w:Lv2/I;


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/util/List;JZJZIJIJJZZZLU/l;Ljava/util/List;Ljava/util/List;Li0/k;Ljava/util/Map;Ljava/util/List;)V
    .locals 4

    move/from16 v0, p18

    .line 1
    invoke-direct {p0, p2, p3, v0}, Li0/p;-><init>(Ljava/lang/String;Ljava/util/List;Z)V

    .line 2
    iput p1, p0, Li0/l;->d:I

    .line 3
    iput-wide p7, p0, Li0/l;->h:J

    .line 4
    iput-boolean p6, p0, Li0/l;->g:Z

    .line 5
    iput-boolean p9, p0, Li0/l;->i:Z

    .line 6
    iput p10, p0, Li0/l;->j:I

    move-wide p1, p11

    .line 7
    iput-wide p1, p0, Li0/l;->k:J

    move/from16 p1, p13

    .line 8
    iput p1, p0, Li0/l;->l:I

    move-wide/from16 p1, p14

    .line 9
    iput-wide p1, p0, Li0/l;->m:J

    move-wide/from16 p1, p16

    .line 10
    iput-wide p1, p0, Li0/l;->n:J

    move/from16 p1, p19

    .line 11
    iput-boolean p1, p0, Li0/l;->o:Z

    move/from16 p1, p20

    .line 12
    iput-boolean p1, p0, Li0/l;->p:Z

    move-object/from16 p1, p21

    .line 13
    iput-object p1, p0, Li0/l;->q:LU/l;

    .line 14
    invoke-static/range {p22 .. p22}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    move-result-object p1

    iput-object p1, p0, Li0/l;->r:Lv2/I;

    .line 15
    invoke-static/range {p23 .. p23}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    move-result-object p1

    iput-object p1, p0, Li0/l;->s:Lv2/I;

    .line 16
    invoke-static/range {p25 .. p25}, Lv2/f0;->a(Ljava/util/Map;)Lv2/f0;

    move-result-object p1

    iput-object p1, p0, Li0/l;->t:Lv2/f0;

    .line 17
    invoke-static/range {p26 .. p26}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    move-result-object p1

    iput-object p1, p0, Li0/l;->w:Lv2/I;

    .line 18
    invoke-interface/range {p23 .. p23}, Ljava/util/List;->isEmpty()Z

    move-result p1

    const-wide/16 p2, 0x0

    if-nez p1, :cond_0

    .line 19
    invoke-static/range {p23 .. p23}, Lv2/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Li0/g;

    .line 20
    iget-wide v0, p1, Li0/j;->o:J

    iget-wide v2, p1, Li0/j;->m:J

    add-long/2addr v0, v2

    iput-wide v0, p0, Li0/l;->u:J

    goto :goto_0

    .line 21
    :cond_0
    invoke-interface/range {p22 .. p22}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    .line 22
    invoke-static/range {p22 .. p22}, Lv2/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Li0/i;

    .line 23
    iget-wide v0, p1, Li0/j;->o:J

    iget-wide v2, p1, Li0/j;->m:J

    add-long/2addr v0, v2

    iput-wide v0, p0, Li0/l;->u:J

    goto :goto_0

    .line 24
    :cond_1
    iput-wide p2, p0, Li0/l;->u:J

    :goto_0
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, p4, v0

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    cmp-long p1, p4, p2

    if-ltz p1, :cond_3

    .line 25
    iget-wide v0, p0, Li0/l;->u:J

    invoke-static {v0, v1, p4, p5}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    goto :goto_1

    .line 26
    :cond_3
    iget-wide v0, p0, Li0/l;->u:J

    add-long/2addr v0, p4

    invoke-static {p2, p3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    :goto_1
    iput-wide v0, p0, Li0/l;->e:J

    cmp-long p1, p4, p2

    if-ltz p1, :cond_4

    const/4 p1, 0x1

    goto :goto_2

    :cond_4
    const/4 p1, 0x0

    .line 27
    :goto_2
    iput-boolean p1, p0, Li0/l;->f:Z

    move-object/from16 p1, p24

    .line 28
    iput-object p1, p0, Li0/l;->v:Li0/k;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)Ljava/lang/Object;
    .locals 0

    .line 1
    return-object p0
.end method
