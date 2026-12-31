.class public final LD0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/o;


# instance fields
.field public final synthetic a:I

.field public final b:Lz0/o;


# direct methods
.method public constructor <init>(I)V
    .locals 3

    const/4 v0, 0x2

    iput v0, p0, LD0/a;->a:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p1, p1, 0x1

    if-eqz p1, :cond_0

    .line 6
    new-instance p1, Lz0/A;

    const/4 v0, 0x2

    const-string v1, "image/jpeg"

    const v2, 0xffd8

    invoke-direct {p1, v2, v0, v1}, Lz0/A;-><init>(IILjava/lang/String;)V

    iput-object p1, p0, LD0/a;->b:Lz0/o;

    goto :goto_0

    .line 7
    :cond_0
    new-instance p1, LH0/a;

    invoke-direct {p1}, LH0/a;-><init>()V

    iput-object p1, p0, LD0/a;->b:Lz0/o;

    :goto_0
    return-void
.end method

.method public constructor <init>(IB)V
    .locals 2

    iput p1, p0, LD0/a;->a:I

    packed-switch p1, :pswitch_data_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance p1, Lz0/A;

    const/4 p2, 0x2

    const-string v0, "image/bmp"

    const/16 v1, 0x424d

    invoke-direct {p1, v1, p2, v0}, Lz0/A;-><init>(IILjava/lang/String;)V

    iput-object p1, p0, LD0/a;->b:Lz0/o;

    return-void

    .line 3
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance p1, Lz0/A;

    const/4 p2, 0x2

    const-string v0, "image/png"

    const v1, 0x8950

    invoke-direct {p1, v1, p2, v0}, Lz0/A;-><init>(IILjava/lang/String;)V

    iput-object p1, p0, LD0/a;->b:Lz0/o;

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method private final f()V
    .locals 0

    .line 1
    return-void
.end method

.method private final g()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 1

    .line 1
    iget v0, p0, LD0/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3, p4}, Lz0/o;->a(JJ)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 13
    .line 14
    check-cast v0, Lz0/A;

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2, p3, p4}, Lz0/A;->a(JJ)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_1
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 21
    .line 22
    check-cast v0, Lz0/A;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2, p3, p4}, Lz0/A;->a(JJ)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Lz0/p;)Z
    .locals 1

    .line 1
    iget v0, p0, LD0/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lz0/o;->c(Lz0/p;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :pswitch_0
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 14
    .line 15
    check-cast v0, Lz0/A;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lz0/A;->c(Lz0/p;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :pswitch_1
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 23
    .line 24
    check-cast v0, Lz0/A;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lz0/A;->c(Lz0/p;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Lz0/p;LU/s;)I
    .locals 1

    .line 1
    iget v0, p0, LD0/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2}, Lz0/o;->d(Lz0/p;LU/s;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :pswitch_0
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 14
    .line 15
    check-cast v0, Lz0/A;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, Lz0/A;->d(Lz0/p;LU/s;)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :pswitch_1
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 23
    .line 24
    check-cast v0, Lz0/A;

    .line 25
    .line 26
    invoke-virtual {v0, p1, p2}, Lz0/A;->d(Lz0/p;LU/s;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e(Lz0/q;)V
    .locals 1

    .line 1
    iget v0, p0, LD0/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lz0/o;->e(Lz0/q;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 13
    .line 14
    check-cast v0, Lz0/A;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lz0/A;->e(Lz0/q;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_1
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 21
    .line 22
    check-cast v0, Lz0/A;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lz0/A;->e(Lz0/q;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final release()V
    .locals 1

    .line 1
    iget v0, p0, LD0/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD0/a;->b:Lz0/o;

    .line 7
    .line 8
    invoke-interface {v0}, Lz0/o;->release()V

    .line 9
    .line 10
    .line 11
    :pswitch_0
    return-void

    .line 12
    nop

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
