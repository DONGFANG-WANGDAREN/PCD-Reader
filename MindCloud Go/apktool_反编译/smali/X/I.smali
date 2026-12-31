.class public final synthetic LX/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic m:Z

.field public final synthetic n:Z

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicBoolean;ZZI)V
    .locals 0

    .line 1
    iput p5, p0, LX/I;->k:I

    iput-object p1, p0, LX/I;->o:Ljava/lang/Object;

    iput-object p2, p0, LX/I;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-boolean p3, p0, LX/I;->m:Z

    iput-boolean p4, p0, LX/I;->n:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, LX/I;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LX/I;->o:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LR1/c;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iget-object v2, p0, LX/I;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, v0, LR1/c;->d:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, LT2/d;

    .line 22
    .line 23
    iget-boolean v1, p0, LX/I;->m:Z

    .line 24
    .line 25
    iget-boolean v2, p0, LX/I;->n:Z

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, LT2/d;->z(ZZ)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_0
    iget-object v0, p0, LX/I;->o:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, LR1/c;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    iget-object v2, p0, LX/I;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v0, v0, LR1/c;->d:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, LT2/d;

    .line 47
    .line 48
    iget-boolean v1, p0, LX/I;->m:Z

    .line 49
    .line 50
    iget-boolean v2, p0, LX/I;->n:Z

    .line 51
    .line 52
    invoke-static {v0, v1, v2}, LT2/d;->c(LT2/d;ZZ)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
