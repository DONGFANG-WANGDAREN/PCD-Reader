.class public final Lr0/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/e0;


# instance fields
.field public final k:Lr0/e0;

.field public final l:Lv2/I;


# direct methods
.method public constructor <init>(Lr0/e0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/m;->k:Lr0/e0;

    .line 5
    .line 6
    invoke-static {p2}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lr0/m;->l:Lv2/I;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/m;->k:Lr0/e0;

    .line 2
    .line 3
    invoke-interface {v0}, Lr0/e0;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final i()J
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/m;->k:Lr0/e0;

    .line 2
    .line 3
    invoke-interface {v0}, Lr0/e0;->i()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final q()J
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/m;->k:Lr0/e0;

    .line 2
    .line 3
    invoke-interface {v0}, Lr0/e0;->q()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final s(Lb0/P;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/m;->k:Lr0/e0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lr0/e0;->s(Lb0/P;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final x(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/m;->k:Lr0/e0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lr0/e0;->x(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
