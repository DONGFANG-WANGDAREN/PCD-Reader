.class public final synthetic LL2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LL2/b;->k:I

    iput-object p1, p0, LL2/b;->l:Ljava/lang/Object;

    iput p2, p0, LL2/b;->m:I

    iput-object p3, p0, LL2/b;->n:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LL2/b;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL2/b;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LX2/d;

    .line 9
    .line 10
    iget-object v0, v0, LX2/d;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ll1/c;

    .line 13
    .line 14
    iget v1, p0, LL2/b;->m:I

    .line 15
    .line 16
    iget-object v2, p0, LL2/b;->n:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-interface {v0, v1, v2}, Ll1/c;->l(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, LL2/b;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 25
    .line 26
    iget-object v1, p0, LL2/b;->n:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, LX/k;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, LX/m;

    .line 45
    .line 46
    iget-boolean v3, v2, LX/m;->d:Z

    .line 47
    .line 48
    if-nez v3, :cond_0

    .line 49
    .line 50
    const/4 v3, -0x1

    .line 51
    iget v4, p0, LL2/b;->m:I

    .line 52
    .line 53
    if-eq v4, v3, :cond_1

    .line 54
    .line 55
    iget-object v3, v2, LX/m;->b:LU/m;

    .line 56
    .line 57
    invoke-virtual {v3, v4}, LU/m;->a(I)V

    .line 58
    .line 59
    .line 60
    :cond_1
    const/4 v3, 0x1

    .line 61
    iput-boolean v3, v2, LX/m;->c:Z

    .line 62
    .line 63
    iget-object v2, v2, LX/m;->a:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-interface {v1, v2}, LX/k;->invoke(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    return-void

    .line 70
    :pswitch_1
    iget-object v0, p0, LL2/b;->l:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v0, Lk/W0;

    .line 73
    .line 74
    iget-object v1, p0, LL2/b;->n:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v1, Ljava/lang/Exception;

    .line 77
    .line 78
    iget-object v0, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Lh3/g;

    .line 81
    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    iget v2, p0, LL2/b;->m:I

    .line 85
    .line 86
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    new-instance v3, Lw3/c;

    .line 91
    .line 92
    const-string v4, "socketId"

    .line 93
    .line 94
    invoke-direct {v3, v4, v2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    new-instance v2, Lw3/c;

    .line 102
    .line 103
    const-string v4, "error"

    .line 104
    .line 105
    invoke-direct {v2, v4, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    filled-new-array {v3, v2}, [Lw3/c;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_3
    return-void

    .line 120
    :pswitch_2
    iget-object v0, p0, LL2/b;->l:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v0, Lk/W0;

    .line 123
    .line 124
    iget-object v1, p0, LL2/b;->n:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v1, [B

    .line 127
    .line 128
    iget-object v0, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v0, Lh3/g;

    .line 131
    .line 132
    if-eqz v0, :cond_4

    .line 133
    .line 134
    iget v2, p0, LL2/b;->m:I

    .line 135
    .line 136
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    new-instance v3, Lw3/c;

    .line 141
    .line 142
    const-string v4, "socketId"

    .line 143
    .line 144
    invoke-direct {v3, v4, v2}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    new-instance v2, Lw3/c;

    .line 148
    .line 149
    const-string v4, "data"

    .line 150
    .line 151
    invoke-direct {v2, v4, v1}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    filled-new-array {v3, v2}, [Lw3/c;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-static {v1}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v0, v1}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :cond_4
    return-void

    .line 166
    nop

    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
