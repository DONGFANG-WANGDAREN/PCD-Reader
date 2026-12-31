.class public final synthetic Lb0/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX/k;
.implements Lu2/d;
.implements LE/o;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, Lb0/u;->k:I

    iput p1, p0, Lb0/u;->l:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lc0/a;ILU/M;LU/M;)V
    .locals 0

    .line 2
    const/4 p1, 0x3

    iput p1, p0, Lb0/u;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, Lb0/u;->l:I

    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    iget p1, p0, Lb0/u;->l:I

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public b(LE/h0;)LE/h0;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x24

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, LE/S;

    .line 8
    .line 9
    invoke-direct {v0, p1}, LE/S;-><init>(LE/h0;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/16 v1, 0x23

    .line 14
    .line 15
    if-lt v0, v1, :cond_1

    .line 16
    .line 17
    new-instance v0, LE/Q;

    .line 18
    .line 19
    invoke-direct {v0, p1}, LE/Q;-><init>(LE/h0;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/16 v1, 0x22

    .line 24
    .line 25
    if-lt v0, v1, :cond_2

    .line 26
    .line 27
    new-instance v0, LE/P;

    .line 28
    .line 29
    invoke-direct {v0, p1}, LE/P;-><init>(LE/h0;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/16 v1, 0x1f

    .line 34
    .line 35
    if-lt v0, v1, :cond_3

    .line 36
    .line 37
    new-instance v0, LE/O;

    .line 38
    .line 39
    invoke-direct {v0, p1}, LE/O;-><init>(LE/h0;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    const/16 v1, 0x1e

    .line 44
    .line 45
    if-lt v0, v1, :cond_4

    .line 46
    .line 47
    new-instance v0, LE/N;

    .line 48
    .line 49
    invoke-direct {v0, p1}, LE/N;-><init>(LE/h0;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_4
    const/16 v1, 0x1d

    .line 54
    .line 55
    if-lt v0, v1, :cond_5

    .line 56
    .line 57
    new-instance v0, LE/M;

    .line 58
    .line 59
    invoke-direct {v0, p1}, LE/M;-><init>(LE/h0;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_5
    new-instance v0, LE/K;

    .line 64
    .line 65
    invoke-direct {v0, p1}, LE/K;-><init>(LE/h0;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    sget-object p1, Lw/b;->e:Lw/b;

    .line 69
    .line 70
    iget v1, p0, Lb0/u;->l:I

    .line 71
    .line 72
    invoke-virtual {v0, v1, p1}, LE/T;->d(ILw/b;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, LE/T;->b()LE/h0;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lb0/u;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lc0/l;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lb0/u;->l:I

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    iput-boolean v1, p1, Lc0/l;->v:Z

    .line 17
    .line 18
    :cond_0
    iput v0, p1, Lc0/l;->l:I

    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget v0, p0, Lb0/u;->l:I

    .line 22
    .line 23
    check-cast p1, LU/L;

    .line 24
    .line 25
    invoke-interface {p1, v0}, LU/L;->t(I)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_1
    iget v0, p0, Lb0/u;->l:I

    .line 30
    .line 31
    check-cast p1, LU/L;

    .line 32
    .line 33
    invoke-interface {p1, v0}, LU/L;->g(I)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
