.class public final synthetic LX/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:Z

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ZZI)V
    .locals 0

    .line 1
    iput p4, p0, LX/H;->k:I

    iput-object p1, p0, LX/H;->n:Ljava/lang/Object;

    iput-boolean p2, p0, LX/H;->l:Z

    iput-boolean p3, p0, LX/H;->m:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, LX/H;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LX/H;->n:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LR1/c;

    .line 9
    .line 10
    iget-object v0, v0, LR1/c;->d:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, LT2/d;

    .line 13
    .line 14
    iget-boolean v1, p0, LX/H;->l:Z

    .line 15
    .line 16
    iget-boolean v2, p0, LX/H;->m:Z

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2}, LT2/d;->z(ZZ)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, LX/H;->n:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, LR1/c;

    .line 25
    .line 26
    iget-object v0, v0, LR1/c;->d:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, LT2/d;

    .line 29
    .line 30
    iget-boolean v1, p0, LX/H;->l:Z

    .line 31
    .line 32
    iget-boolean v2, p0, LX/H;->m:Z

    .line 33
    .line 34
    invoke-static {v0, v1, v2}, LT2/d;->c(LT2/d;ZZ)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
