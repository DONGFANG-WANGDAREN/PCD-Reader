.class public final synthetic Lr0/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/m;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:LZ/g;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LT2/d;I)V
    .locals 0

    .line 1
    iput p3, p0, Lr0/o;->k:I

    iput-object p1, p0, Lr0/o;->l:Ljava/lang/Object;

    iput-object p2, p0, Lr0/o;->m:LZ/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lr0/o;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lr0/o;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ld2/o;

    .line 9
    .line 10
    new-instance v1, Lr0/V;

    .line 11
    .line 12
    iget-object v0, v0, Ld2/o;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lz0/m;

    .line 15
    .line 16
    iget-object v2, p0, Lr0/o;->m:LZ/g;

    .line 17
    .line 18
    invoke-direct {v1, v2, v0}, Lr0/V;-><init>(LZ/g;Lz0/m;)V

    .line 19
    .line 20
    .line 21
    return-object v1

    .line 22
    :pswitch_0
    iget-object v0, p0, Lr0/o;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Ljava/lang/Class;

    .line 25
    .line 26
    iget-object v1, p0, Lr0/o;->m:LZ/g;

    .line 27
    .line 28
    invoke-static {v0, v1}, Lr0/p;->e(Ljava/lang/Class;LZ/g;)Lr0/A;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :pswitch_1
    iget-object v0, p0, Lr0/o;->l:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Ljava/lang/Class;

    .line 36
    .line 37
    iget-object v1, p0, Lr0/o;->m:LZ/g;

    .line 38
    .line 39
    invoke-static {v0, v1}, Lr0/p;->e(Ljava/lang/Class;LZ/g;)Lr0/A;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0

    .line 44
    :pswitch_2
    iget-object v0, p0, Lr0/o;->l:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Ljava/lang/Class;

    .line 47
    .line 48
    iget-object v1, p0, Lr0/o;->m:LZ/g;

    .line 49
    .line 50
    invoke-static {v0, v1}, Lr0/p;->e(Ljava/lang/Class;LZ/g;)Lr0/A;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
