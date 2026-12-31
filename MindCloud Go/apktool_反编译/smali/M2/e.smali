.class public final LM2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, LM2/e;->k:I

    iput-object p1, p0, LM2/e;->o:Ljava/lang/Object;

    iput-object p2, p0, LM2/e;->l:Ljava/lang/Object;

    iput-object p3, p0, LM2/e;->m:Ljava/lang/Object;

    iput-object p4, p0, LM2/e;->n:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LM2/e;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/e;->o:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lg3/n;

    .line 9
    .line 10
    iget-object v0, v0, Lg3/n;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lj/f;

    .line 13
    .line 14
    iget-object v1, p0, LM2/e;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lj/j;

    .line 17
    .line 18
    iget-object v2, p0, LM2/e;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Lj/e;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    iput-boolean v3, v0, Lj/f;->J:Z

    .line 26
    .line 27
    iget-object v2, v2, Lj/e;->b:Lj/i;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-virtual {v2, v3}, Lj/i;->c(Z)V

    .line 31
    .line 32
    .line 33
    iput-boolean v3, v0, Lj/f;->J:Z

    .line 34
    .line 35
    :cond_0
    invoke-virtual {v1}, Lj/j;->isEnabled()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1}, Lj/j;->hasSubMenu()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    iget-object v0, p0, LM2/e;->n:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, Lj/i;

    .line 50
    .line 51
    const/4 v2, 0x4

    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-virtual {v0, v1, v3, v2}, Lj/i;->p(Landroid/view/MenuItem;Lj/k;I)Z

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void

    .line 57
    :pswitch_0
    iget-object v0, p0, LM2/e;->o:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, LM2/f;

    .line 60
    .line 61
    iget-object v0, v0, LM2/f;->b:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, LM2/f;

    .line 64
    .line 65
    iget-object v1, p0, LM2/e;->l:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v1, Ljava/lang/String;

    .line 68
    .line 69
    iget-object v2, p0, LM2/e;->m:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v2, Ljava/lang/String;

    .line 72
    .line 73
    iget-object v3, p0, LM2/e;->n:Ljava/lang/Object;

    .line 74
    .line 75
    invoke-virtual {v0, v1, v2, v3}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
