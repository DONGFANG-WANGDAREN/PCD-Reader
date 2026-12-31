.class public final synthetic LB2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LB2/d;->k:I

    iput-object p2, p0, LB2/d;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lc4/c;Lc4/b;)V
    .locals 0

    .line 2
    const/4 p2, 0x2

    iput p2, p0, LB2/d;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB2/d;->l:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LB2/d;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LB2/d;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lx3/c;

    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    const-string p1, "(this Collection)"

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :goto_0
    return-object p1

    .line 20
    :pswitch_0
    iget-object v0, p0, LB2/d;->l:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 23
    .line 24
    check-cast p1, Lw3/e;

    .line 25
    .line 26
    new-instance v1, Lu3/F;

    .line 27
    .line 28
    iget-object p1, p1, Lw3/e;->k:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-direct {v1, p1}, Lu3/F;-><init>(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    :goto_1
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_1
    iget-object v0, p0, LB2/d;->l:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, Lg4/m;

    .line 42
    .line 43
    check-cast p1, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    iget-object p1, v0, Lg4/m;->e:Lg4/g;

    .line 52
    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    invoke-interface {p1}, Lg4/g;->pause()V

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_1
    invoke-virtual {v0}, Lg4/m;->d()V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_2
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 63
    .line 64
    return-object p1

    .line 65
    :pswitch_2
    iget-object v0, p0, LB2/d;->l:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Lc4/c;

    .line 68
    .line 69
    check-cast p1, Ljava/lang/Throwable;

    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    invoke-virtual {v0, p1}, Lc4/c;->e(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :pswitch_3
    iget-object v0, p0, LB2/d;->l:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v0, LJ2/b;

    .line 79
    .line 80
    check-cast p1, LI2/b;

    .line 81
    .line 82
    const-string v1, "interruption"

    .line 83
    .line 84
    invoke-static {p1, v1}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    sget-object v1, LI2/b;->m:LI2/b;

    .line 88
    .line 89
    if-ne p1, v1, :cond_3

    .line 90
    .line 91
    iget-object p1, v0, LJ2/b;->c:LJ2/f;

    .line 92
    .line 93
    if-eqz p1, :cond_3

    .line 94
    .line 95
    iget-object v0, p1, LJ2/f;->g:Ljava/lang/Thread;

    .line 96
    .line 97
    if-eqz v0, :cond_3

    .line 98
    .line 99
    iget-object v0, p1, LJ2/f;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_3

    .line 106
    .line 107
    invoke-virtual {p1}, LJ2/f;->b()V

    .line 108
    .line 109
    .line 110
    :cond_3
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 111
    .line 112
    return-object p1

    .line 113
    :pswitch_4
    iget-object v0, p0, LB2/d;->l:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v0, LM2/f;

    .line 116
    .line 117
    check-cast p1, Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
