.class public LE/X;
.super LE/W;
.source "SourceFile"


# instance fields
.field public s:Lw/b;

.field public t:Lw/b;

.field public u:Lw/b;


# direct methods
.method public constructor <init>(LE/h0;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LE/W;-><init>(LE/h0;Landroid/view/WindowInsets;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, LE/X;->s:Lw/b;

    .line 6
    .line 7
    iput-object p1, p0, LE/X;->t:Lw/b;

    .line 8
    .line 9
    iput-object p1, p0, LE/X;->u:Lw/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public i()Lw/b;
    .locals 1

    .line 1
    iget-object v0, p0, LE/X;->t:Lw/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LE/U;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, LE/L;->t(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lw/b;->c(Landroid/graphics/Insets;)Lw/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LE/X;->t:Lw/b;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LE/X;->t:Lw/b;

    .line 18
    .line 19
    return-object v0
.end method

.method public k()Lw/b;
    .locals 1

    .line 1
    iget-object v0, p0, LE/X;->s:Lw/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LE/U;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, LE/L;->y(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lw/b;->c(Landroid/graphics/Insets;)Lw/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LE/X;->s:Lw/b;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LE/X;->s:Lw/b;

    .line 18
    .line 19
    return-object v0
.end method

.method public m()Lw/b;
    .locals 1

    .line 1
    iget-object v0, p0, LE/X;->u:Lw/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LE/U;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, LE/L;->b(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lw/b;->c(Landroid/graphics/Insets;)Lw/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LE/X;->u:Lw/b;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LE/X;->u:Lw/b;

    .line 18
    .line 19
    return-object v0
.end method

.method public p(IIII)LE/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LE/U;->c:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3, p4}, LE/L;->j(Landroid/view/WindowInsets;IIII)Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-static {p1, p2}, LE/h0;->c(Landroid/view/WindowInsets;Landroid/view/View;)LE/h0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public w(Lw/b;)V
    .locals 0

    .line 1
    return-void
.end method
