.class public final synthetic LX/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LX/j;->k:I

    iput-object p2, p0, LX/j;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 6

    .line 1
    iget v0, p0, LX/j;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LX/j;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LX/z;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget p1, p1, Landroid/os/Message;->what:I

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq p1, v1, :cond_3

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    if-eq p1, v2, :cond_2

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    if-eq p1, v2, :cond_1

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    if-eq p1, v2, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p1, v0, LX/z;->j:LX/y;

    .line 30
    .line 31
    invoke-virtual {p1}, LX/y;->a()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object p1, v0, LX/z;->i:LX/x;

    .line 36
    .line 37
    invoke-virtual {p1}, LX/x;->a()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    iget-object p1, v0, LX/z;->h:LX/w;

    .line 42
    .line 43
    invoke-virtual {p1}, LX/w;->a()V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    iget-object p1, v0, LX/z;->g:LX/v;

    .line 48
    .line 49
    invoke-virtual {p1}, LX/v;->a()V

    .line 50
    .line 51
    .line 52
    :goto_0
    return v1

    .line 53
    :pswitch_0
    iget-object p1, p0, LX/j;->l:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, LX/n;

    .line 56
    .line 57
    iget-object v0, p1, LX/n;->c:LX/l;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    iget-object v1, p1, LX/n;->d:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    const/4 v3, 0x1

    .line 73
    if-eqz v2, :cond_6

    .line 74
    .line 75
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, LX/m;

    .line 80
    .line 81
    iget-boolean v4, v2, LX/m;->d:Z

    .line 82
    .line 83
    if-nez v4, :cond_5

    .line 84
    .line 85
    iget-boolean v4, v2, LX/m;->c:Z

    .line 86
    .line 87
    if-eqz v4, :cond_5

    .line 88
    .line 89
    iget-object v4, v2, LX/m;->b:LU/m;

    .line 90
    .line 91
    invoke-virtual {v4}, LU/m;->b()LU/n;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    new-instance v5, LU/m;

    .line 96
    .line 97
    invoke-direct {v5}, LU/m;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v5, v2, LX/m;->b:LU/m;

    .line 101
    .line 102
    const/4 v5, 0x0

    .line 103
    iput-boolean v5, v2, LX/m;->c:Z

    .line 104
    .line 105
    iget-object v2, v2, LX/m;->a:Ljava/lang/Object;

    .line 106
    .line 107
    invoke-interface {v0, v2, v4}, LX/l;->a(Ljava/lang/Object;LU/n;)V

    .line 108
    .line 109
    .line 110
    :cond_5
    iget-object v2, p1, LX/n;->b:LX/D;

    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    iget-object v2, v2, LX/D;->a:Landroid/os/Handler;

    .line 116
    .line 117
    invoke-virtual {v2, v3}, Landroid/os/Handler;->hasMessages(I)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_4

    .line 122
    .line 123
    :cond_6
    return v3

    .line 124
    nop

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
