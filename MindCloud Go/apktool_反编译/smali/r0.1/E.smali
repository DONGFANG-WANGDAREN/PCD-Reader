.class public final synthetic Lr0/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX/g;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lg0/e;

.field public final synthetic m:Lr0/t;

.field public final synthetic n:Lo0/g;


# direct methods
.method public synthetic constructor <init>(Lg0/e;Lr0/t;Lo0/g;I)V
    .locals 0

    .line 1
    iput p4, p0, Lr0/E;->k:I

    iput-object p1, p0, Lr0/E;->l:Lg0/e;

    iput-object p2, p0, Lr0/E;->m:Lr0/t;

    iput-object p3, p0, Lr0/E;->n:Lo0/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget v0, p0, Lr0/E;->k:I

    .line 2
    .line 3
    check-cast p1, Lr0/H;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lr0/E;->l:Lg0/e;

    .line 9
    .line 10
    iget v1, v0, Lg0/e;->a:I

    .line 11
    .line 12
    iget-object v0, v0, Lg0/e;->b:Lr0/B;

    .line 13
    .line 14
    iget-object v2, p0, Lr0/E;->m:Lr0/t;

    .line 15
    .line 16
    iget-object v3, p0, Lr0/E;->n:Lo0/g;

    .line 17
    .line 18
    invoke-interface {p1, v1, v0, v2, v3}, Lr0/H;->o(ILr0/B;Lr0/t;Lo0/g;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Lr0/E;->l:Lg0/e;

    .line 23
    .line 24
    iget v1, v0, Lg0/e;->a:I

    .line 25
    .line 26
    iget-object v0, v0, Lg0/e;->b:Lr0/B;

    .line 27
    .line 28
    iget-object v2, p0, Lr0/E;->m:Lr0/t;

    .line 29
    .line 30
    iget-object v3, p0, Lr0/E;->n:Lo0/g;

    .line 31
    .line 32
    invoke-interface {p1, v1, v0, v2, v3}, Lr0/H;->f(ILr0/B;Lr0/t;Lo0/g;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
