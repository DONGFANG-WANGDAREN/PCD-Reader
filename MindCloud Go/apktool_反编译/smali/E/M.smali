.class public LE/M;
.super LE/T;
.source "SourceFile"


# instance fields
.field public final e:Landroid/view/WindowInsets$Builder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LE/T;-><init>()V

    .line 2
    invoke-static {}, LE/L;->g()Landroid/view/WindowInsets$Builder;

    move-result-object v0

    iput-object v0, p0, LE/M;->e:Landroid/view/WindowInsets$Builder;

    return-void
.end method

.method public constructor <init>(LE/h0;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LE/T;-><init>(LE/h0;)V

    .line 4
    invoke-virtual {p1}, LE/h0;->b()Landroid/view/WindowInsets;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 5
    invoke-static {p1}, LE/L;->h(Landroid/view/WindowInsets;)Landroid/view/WindowInsets$Builder;

    move-result-object p1

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, LE/L;->g()Landroid/view/WindowInsets$Builder;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LE/M;->e:Landroid/view/WindowInsets$Builder;

    return-void
.end method


# virtual methods
.method public b()LE/h0;
    .locals 4

    .line 1
    invoke-virtual {p0}, LE/T;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LE/M;->e:Landroid/view/WindowInsets$Builder;

    .line 5
    .line 6
    invoke-static {v0}, LE/L;->i(Landroid/view/WindowInsets$Builder;)Landroid/view/WindowInsets;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v0, v1}, LE/h0;->c(Landroid/view/WindowInsets;Landroid/view/View;)LE/h0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v2, p0, LE/T;->b:[Lw/b;

    .line 16
    .line 17
    iget-object v3, v0, LE/h0;->a:LE/d0;

    .line 18
    .line 19
    invoke-virtual {v3, v2}, LE/d0;->u([Lw/b;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3, v1}, LE/d0;->t(LE/h;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LE/T;->c:[[Landroid/graphics/Rect;

    .line 26
    .line 27
    invoke-virtual {v3, v1}, LE/d0;->y([[Landroid/graphics/Rect;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, LE/T;->d:[[Landroid/graphics/Rect;

    .line 31
    .line 32
    invoke-virtual {v3, v1}, LE/d0;->z([[Landroid/graphics/Rect;)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method public e(Lw/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE/M;->e:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lw/b;->d()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, LE/L;->C(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f(Lw/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE/M;->e:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lw/b;->d()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, LE/L;->x(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public g(Lw/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE/M;->e:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lw/b;->d()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, LE/L;->A(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public h(Lw/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE/M;->e:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lw/b;->d()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, LE/L;->r(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public i(Lw/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE/M;->e:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lw/b;->d()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, LE/L;->D(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
