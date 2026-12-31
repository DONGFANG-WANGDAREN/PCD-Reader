.class public final synthetic LB2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/a;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LB2/g;

.field public final synthetic m:LI2/c;

.field public final synthetic n:LM2/f;


# direct methods
.method public synthetic constructor <init>(LB2/g;LI2/c;LM2/f;I)V
    .locals 0

    .line 1
    iput p4, p0, LB2/e;->k:I

    iput-object p1, p0, LB2/e;->l:LB2/g;

    iput-object p2, p0, LB2/e;->m:LI2/c;

    iput-object p3, p0, LB2/e;->n:LM2/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, LB2/e;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LB2/e;->m:LI2/c;

    .line 7
    .line 8
    iget-object v1, p0, LB2/e;->n:LM2/f;

    .line 9
    .line 10
    iget-object v2, p0, LB2/e;->l:LB2/g;

    .line 11
    .line 12
    invoke-virtual {v2, v0, v1}, LB2/g;->b(LI2/c;LM2/f;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    sget-object v0, Lw3/h;->a:Lw3/h;

    .line 16
    .line 17
    return-object v0

    .line 18
    :pswitch_0
    iget-object v0, p0, LB2/e;->m:LI2/c;

    .line 19
    .line 20
    iget-object v1, p0, LB2/e;->n:LM2/f;

    .line 21
    .line 22
    iget-object v2, p0, LB2/e;->l:LB2/g;

    .line 23
    .line 24
    invoke-virtual {v2, v0, v1}, LB2/g;->b(LI2/c;LM2/f;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_1
    iget-object v0, p0, LB2/e;->l:LB2/g;

    .line 29
    .line 30
    iget-object v1, v0, LB2/g;->c:LC1/i;

    .line 31
    .line 32
    iget-object v2, v0, LB2/g;->a:Landroid/content/Context;

    .line 33
    .line 34
    iget-object v3, p0, LB2/e;->m:LI2/c;

    .line 35
    .line 36
    iget-boolean v4, v3, LI2/c;->i:Z

    .line 37
    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    new-instance v4, LJ2/d;

    .line 41
    .line 42
    invoke-direct {v4, v2, v1}, LJ2/d;-><init>(Landroid/content/Context;LC1/i;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    new-instance v4, LJ2/b;

    .line 47
    .line 48
    iget-object v5, v0, LB2/g;->e:LT2/d;

    .line 49
    .line 50
    invoke-direct {v4, v1, v5, v2}, LJ2/b;-><init>(LC1/i;LT2/d;Landroid/content/Context;)V

    .line 51
    .line 52
    .line 53
    :goto_1
    iput-object v4, v0, LB2/g;->g:LJ2/c;

    .line 54
    .line 55
    iget-object v1, p0, LB2/e;->n:LM2/f;

    .line 56
    .line 57
    invoke-virtual {v0, v3, v1}, LB2/g;->b(LI2/c;LM2/f;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
